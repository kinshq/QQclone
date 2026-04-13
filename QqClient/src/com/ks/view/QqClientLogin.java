package com.ks.view;

import java.awt.Color;
import java.awt.GridLayout;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.JCheckBox;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JPasswordField;
import javax.swing.JTabbedPane;
import javax.swing.JTextField;

import com.ks.common.User;
import com.ks.model.QqClientLoginCheck;
	
/*QQ登录布局*/
public class QqClientLogin extends JFrame implements ActionListener{
	//定义北部需要的组件
	JLabel jbl1;
	//定义中部需要的组件
	//.中部有三个JPanel 有一个叫做选项卡的窗口
	JTabbedPane jtp;
	JPanel jp2,jp3,jp4;
	JLabel jp2_jbl1,jp2_jbl2,jp2_jbl3,jp2_jbl4;
	JButton jp2_jb1;
	JTextField jp2_jtf;
	JPasswordField jp2_jpf;
	JCheckBox jp2_jcb1,jp2_jcb2;
	
	//定义南部需要的组件
	JPanel jp1;
	JButton jp1_jb1,jp1_jb2,jp1_jb3;
	
	public static void main(String[] args)
	{
		QqClientLogin qqClientLogin=new QqClientLogin();
	}
	public QqClientLogin()
	{
		//处理北部
		jbl1=new JLabel(new ImageIcon("images/head.jpg"));
		//处理中部
		jp2=new JPanel(new GridLayout(3,3));
		jp2_jbl1=new JLabel("QQ号码",JLabel.CENTER);
		jp2_jbl2=new JLabel("QQ密码",JLabel.CENTER);
		jp2_jbl3=new JLabel("忘记密码");
		jp2_jbl3.setForeground(Color.blue);
		jp2_jbl4=new JLabel("申请密码保护");
		jp2_jb1=new JButton(new ImageIcon("images/清除号码.png"));
		jp2_jtf=new JTextField();
		jp2_jpf=new JPasswordField();
		jp2_jcb1=new JCheckBox("隐身登录");
		jp2_jcb2=new JCheckBox("记住密码");
		//把控件加如jp2中
		jp2.add(jp2_jbl1);
		jp2.add(jp2_jtf);
		jp2.add(jp2_jb1);
		jp2.add(jp2_jbl2);
		jp2.add(jp2_jpf);
		jp2.add(jp2_jbl3);
		jp2.add(jp2_jcb1);
		jp2.add(jp2_jcb2);
		jp2.add(jp2_jbl4);
		//创建选项卡窗口
		jtp=new JTabbedPane();
		jtp.add("QQ号码",jp2);
		jp3=new JPanel();
		jtp.add("手机号码",jp3);
		jp4=new JPanel();
		jtp.add("电子邮箱",jp4);
		//处理南部
		jp1=new JPanel();
		jp1_jb1=new JButton(new ImageIcon("images/登录(1).png"));
		//响应用户点击登路
		jp1_jb1.addActionListener(this);
		jp2_jb1.addActionListener(this);
		jp1_jb2=new JButton(new ImageIcon("images/304错误、关闭、取消-圆框.png"));
		jp1_jb3=new JButton(new ImageIcon("images/向导,指导,方向,面包屑_jurassic.png"));
		jp1.add(jp1_jb1);
		jp1.add(jp1_jb2);
		jp1.add(jp1_jb3);
		
		this.add(jp1,"South");
		this.add(jbl1,"North");
		this.add(jtp,"Center");
		this.setSize(241,300);
		this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		this.setVisible(true);
		
	}
	@Override
	public void actionPerformed(ActionEvent e) {
		// TODO 自动生成的方法存根
		//如果点击的是jp1_jb1
		if(e.getSource()==jp1_jb1)
		{
			QqClientLoginCheck qqClientUser=new QqClientLoginCheck();
			User u=new User();
			u.setUserId(jp2_jtf.getText().trim());
			u.setPasswd(new String(jp2_jpf.getPassword()));
			if(qqClientUser.checkUser(u))
			{
			new	QqFriendList(u.getUserId());
			//关闭登陆界面
			this.dispose();
			}
			else
			{
				JOptionPane.showMessageDialog(this,"用户名密码错误");
			}
		}
		//自己编写的部分
		if(e.getSource()==jp2_jb1)
		{
			jp2_jtf.setText("");
		}
	}
}
