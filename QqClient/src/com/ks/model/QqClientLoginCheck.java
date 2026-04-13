package com.ks.model;

import com.ks.common.User;

public class QqClientLoginCheck {
public boolean checkUser(User u)
{
	
	return new MyQqClient().sendLoginInfoTOServer(u);
}
}