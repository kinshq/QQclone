package com.ks.model;

import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.net.Socket;

import com.ks.common.Message;

public class SerConClientThread extends Thread{
	Socket s;
	public SerConClientThread(Socket s)
	{//把服务器和该客户端的连接赋给s
		this.s=s;
	}
	public void run()
	{
		while(true)
		{
			//这里该线程可以接收客户端的信息
			try {
				
				ObjectInputStream ois=new ObjectInputStream(s.getInputStream());
				Message m=(Message)ois.readObject();
				
				System.out.println(m.getSender()+" 给 "+m.getGetter()+" 说 "+m.getCon());
				//转发
				//取得接收人的通信线程
				SerConClientThread sc=ManageClientThread.getClientThread(m.getGetter());
				ObjectOutputStream oos=new ObjectOutputStream(sc.s.getOutputStream());
				oos.writeObject(m);
			}
			catch(Exception e)
			{
				e.printStackTrace();
			}
		}
		
	}

}
