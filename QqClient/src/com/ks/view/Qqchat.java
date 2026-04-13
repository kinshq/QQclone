/*
 * 这是与好友聊天的界面因为为客户端要出于一个读取的状态，因此我们把它做成一个线程
 * */
package com.ks.view;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;

import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.JTextArea;
import javax.swing.JTextField;

import com.ks.common.Message;
import com.ks.model.MyQqClient;

public class Qqchat extends JFrame implements ActionListener,Runnable {

	JTextArea jta;
	JTextField jtf;
	JButton jb;
	JPanel jp;
	String ownerId;
	String friendId;
	public static void main(String[] args) {
		// TODO 自动生成的方法存根
		//Qqchat qqchat =new Qqchat("1");
	}
	public Qqchat(String ownerId,String friend)
{
		this.ownerId=ownerId;
		this.friendId=friend;
	jta=new JTextArea();
	jtf=new JTextField(15);
	jb=new JButton("发送");
	jb.addActionListener(this);
	jp=new JPanel();
	jp.add(jb);
	jp.add(jtf);
	this.add(jta,"Center");
	this.add(jp,"South");
	this.setTitle(ownerId+"你正在和"+friend+"聊天");
	this.setIconImage(new ImageIcon("images/QQ.png").getImage());
	this.setSize(300, 200);
	this.setVisible(true);
	
	
}
	@Override
	public void actionPerformed(ActionEvent e) {
		// TODO 自动生成的方法存根
		if(e.getSource()==jb)
		{
			//如果用户点击了发送
			Message m=new Message();
			m.setSender(this.ownerId);
			m.setGetter(this.friendId);
			m.setCon(jtf.getText());
			m.setSendTime(new java.util.Date().toString());
			//发送给服务器
			try {
			ObjectOutputStream oos=new ObjectOutputStream(MyQqClient.s.getOutputStream());
			oos.writeObject(m);
			}
			catch(Exception a)
			{
				a.printStackTrace();
			}
		}
	}
	@Override
	public void run() {
		// TODO 自动生成的方法存根
		while(true)
		{
			
			try {//读取
			ObjectInputStream ois=new ObjectInputStream(MyQqClient.s.getInputStream());
			Message m=(Message)ois.readObject();
			//显示
			String info =m.getSender()+" 对 "+m.getGetter()+" 说 "+m.getCon()+"\r\n";
			
			this.jta.append(info);
			
				//jta=new JTextArea();
			}
			catch(Exception e)
			{
				e.printStackTrace();
			}
		}
	}
}
