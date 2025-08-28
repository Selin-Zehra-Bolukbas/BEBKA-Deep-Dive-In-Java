package com.selin;

import java.util.Objects;

public class GirisDogrulama {
    public String username="selin";
    public String password="753";

    public void dogrulama(String username1,String password1){

        if(Objects.equals(username1, username) && Objects.equals(password1, password)) {
            System.out.println("Giriş başarılı");
        }
        else{
            System.out.println("Hatalı giriş!");
            }
    }


}
