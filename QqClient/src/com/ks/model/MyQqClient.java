/*
 * 这是客户俩姐服务器的后台
 * 
 * */
package com.ks.model;

import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.net.Socket;

import com.ks.common.Message;

public class MyQqClient {

	/*public MyQqClient()
	{
		try {
			Socket s=new Socket("127.0.0.1",9999);
		}catch(Exception e){
			e.printStackTrace();
		}finally {
			
		}
		
		
	}*/
	public static Socket s;
	public boolean sendLoginInfoTOServer(Object o)
	{
		boolean b=false;
		try {
			 s=new Socket("127.0.0.1",9999);
			ObjectOutputStream oos=new ObjectOutputStream(s.getOutputStream());
			oos.writeObject(o);
			
			ObjectInputStream ois=new ObjectInputStream(s.getInputStream());
			Message ms=(Message)ois.readObject();
			if(ms.getMesType().equals("1"))
			{
				b= true;
			}
			
		}catch(Exception e){
			e.printStackTrace();
		}finally {
			
		}
		return b;
	}
	public void SendInfoToServer(Object o)
	{
		/*try {
			Socket s=new Socket("127.0.0.1",9999);
		}catch(Exception e){
			e.printStackTrace();
		}finally {
			
		}*/
	}
}
