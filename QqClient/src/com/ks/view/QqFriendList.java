/*
 * 我的好友列表
 * */
package com.ks.view;

import java.awt.BorderLayout;
import java.awt.CardLayout;
import java.awt.Color;
import java.awt.GridLayout;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.MouseEvent;
import java.awt.event.MouseListener;

import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JScrollPane;

public class QqFriendList extends JFrame implements ActionListener,MouseListener{
	String owner;
//处理第一张卡片
	JPanel jphy1,jphy2,jphy3;
	JButton jphy_jb1,jphy_jb2,jphy_jb3;
	JScrollPane jsp1;//滑轮
	//处理第二张卡片（陌生人）
		JPanel jpmsr1,jpmsr2,jpmsr3;
		JButton jpmsr_jb1,jpmsr_jb2,jpmsr_jb3;
		JScrollPane jsp2;//滑轮
		
		CardLayout cl;
	public static void main(String[] args) {
		// TODO 自动生成的方法存根
		//QqFriendList qqFriendList=new QqFriendList();
	}
	public QqFriendList(String ownerId)
	{
		this.owner=ownerId;
		//处理第一张卡片（显示好友）
		jphy1=new JPanel(new BorderLayout());
		//假定50个
		jphy2=new JPanel(new GridLayout(50,1,4,4));
		//给jphy2初始化50个好友
		JLabel [] jbls=new JLabel[50];
		for(int i=0;i<jbls.length;i++)
		{
			jbls[i]=new JLabel(i+1+"",new ImageIcon("images/邀请好友.png"),JLabel.LEFT);
			jbls[i].addMouseListener(this);
			jphy2.add(jbls[i]);
		}
		jphy3=new JPanel(new GridLayout(2,1));
		
		jphy_jb1=new JButton("我的好友");
		jphy_jb2=new JButton("陌生人");
		jphy_jb2.addActionListener(this);
		jphy_jb3=new JButton("黑名单");
		//把两个按钮加入到jphy3
		jphy3.add(jphy_jb2);
		jphy3.add(jphy_jb3);
		
		jsp1=new JScrollPane(jphy2);
		//对jphy1初始化
		jphy1.add(jphy_jb1,"North");
		jphy1.add(jsp1,"Center");
		jphy1.add(jphy3,"South");
		
		
		//处理第二张卡片
		jpmsr1=new JPanel(new BorderLayout());
		//假定20个
		jpmsr2=new JPanel(new GridLayout(20,1,4,4));
		//给jphy2初始化20个好友
		JLabel [] jbls2=new JLabel[20];
		for(int i=0;i<jbls2.length;i++)
		{
			jbls2[i]=new JLabel(i+1+"",new ImageIcon("images/邀请好友.png"),JLabel.LEFT);
			//添加
			jbls2[i].addMouseListener(this);
			jpmsr2.add(jbls2[i]);
		}
		jpmsr3=new JPanel(new GridLayout(2,1));
		
		jpmsr_jb1=new JButton("我的好友");
		jpmsr_jb1.addActionListener(this);
		jpmsr_jb2=new JButton("陌生人");
		jpmsr_jb3=new JButton("黑名单");
		//把两个按钮加入到jphy3
		jpmsr3.add(jpmsr_jb1);
		jpmsr3.add(jpmsr_jb2);
		
		jsp2=new JScrollPane(jpmsr2);
		//对jpmsr1初始化
		jpmsr1.add(jpmsr3,"North");
		jpmsr1.add(jsp2,"Center");
		jpmsr1.add(jpmsr_jb3,"South");
		
		
		cl=new CardLayout();
		this.setLayout(cl);
		//this.add(jphy1,"Center");
		this.add(jphy1,"1");
		this.add(jpmsr1,"2");
		//在窗口栏显示自己的编号
		this.setTitle(ownerId);
		this.setSize(240,600);
		this.setVisible(true);
		
	}
	@Override
	public void actionPerformed(ActionEvent e) {
		// TODO 自动生成的方法存根
		//如果点击了陌生人就显示第二张卡片
		if(e.getSource()==jphy_jb2)
		{
			cl.show(this.getContentPane(),"2");
			
		}
		if(e.getSource()==jpmsr_jb1)
		{
			cl.show(this.getContentPane(),"1");
			
		}
	}
	@Override
	public void mouseClicked(MouseEvent e) {
		// TODO 自动生成的方法存根
		//相应用户双击的时间，并得到好友的编号
		if(e.getClickCount()==2)
		{
			//得到好友的编号
			String friendNo=((JLabel)e.getSource()).getText();
			//System.out.println("你希望和"+friendNo+"聊天");
			Qqchat qqchat=new Qqchat(this.owner,friendNo);
			Thread t=new Thread(qqchat);
			t.start();
		}
	}
	@Override
	public void mousePressed(MouseEvent e) {
		// TODO 自动生成的方法存根
		
	}
	@Override
	public void mouseReleased(MouseEvent e) {
		// TODO 自动生成的方法存根
		
	}
	@Override
	public void mouseEntered(MouseEvent e) {
		// TODO 自动生成的方法存根
		JLabel jl=(JLabel)e.getSource();
		jl.setForeground(Color.red);
	}
	@Override
	public void mouseExited(MouseEvent e) {
		// TODO 自动生成的方法存根
		JLabel jl=(JLabel)e.getSource();
		jl.setForeground(Color.black);
	}
}
