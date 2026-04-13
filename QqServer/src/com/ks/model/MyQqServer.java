/*
 * 这是QQ服务器，他在监听，等待某个QQ客户端，来连接
 * */
package com.ks.model;

import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.net.ServerSocket;
import java.net.Socket;

import com.ks.common.Message;
import com.ks.common.User;

public class MyQqServer {
	
public MyQqServer()
{

	try {
		//在9999监听
		System.out.println("我是服务器，在9999监听！");
		ServerSocket ss=new ServerSocket(9999);
		//阻塞,等待连接
		while(true)//连续连接数据库
		{
		Socket s=ss.accept();
		
		//接受客户端发来的信息
		
		/*BufferedReader br=new BufferedReader(new InputStreamReader(s.getInputStream()));
		
		String info=br.readLine();*/
		ObjectInputStream ois =new ObjectInputStream(s.getInputStream());
		User u=(User)ois.readObject();
		Message m=new Message();
		/*if(u.getPasswd().equals("123456"))
		{
			m.setMesType("1");
		}
		else
		{
			m.setMesType("2");
		}
		ObjectOutputStream oos=new ObjectOutputStream(s.getOutputStream());
		oos.writeObject(m);*///单次连接
		ObjectOutputStream oos=new ObjectOutputStream(s.getOutputStream());
		if(u.getPasswd().equals("123456"))
		{
			//返回连接成功包
			m.setMesType("1");
			oos.writeObject(m);
			//单开一个线程
			SerConClientThread scct=new SerConClientThread(s);
			ManageClientThread.addClientThread(u.getUserId(), scct);
			//启动
			scct.start();
			
		}
		else
		{
			m.setMesType("2");
			oos.writeObject(m);
			//关闭连接
			s.close();
		}
		
		}
	}catch(Exception e)
	{
		e.printStackTrace();
	}finally {
		
		
	}
	
}
}
