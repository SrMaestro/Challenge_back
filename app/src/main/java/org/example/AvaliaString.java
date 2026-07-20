package org.example;

public class AvaliaString {

    public AvaliaString() {
    }

    public void avalia(String e){
        if (e.equals("ganhou")){
            System.out.println("Fraude");
        }else{
            System.out.println("Seguro");
        }
    }
}
