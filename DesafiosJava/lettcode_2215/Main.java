package DesafiosJava.lettcode_2215;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

public class Main {
    public static void main(String[] args) {

        Integer[] matri1 ={1,1,6,0};
        Integer[] matri2 ={3,1,8,0};
        List<List<Integer>> listareult = new ArrayList<>();

        Set<Integer>dif1 = new HashSet<>();
        Set<Integer>dif2 = new HashSet<>();

        int size =0;

        if(matri2.length > matri1.length){
            size=matri2.length;
        }else{
            size = matri1.length;
        }

        for(int i =0; i < size;i++){

            if(i < matri2.length){
                dif2.add(matri2[i]);
            }

            if(i < matri1.length){
                dif1.add(matri1[i]);
            }
        }

        for(int i =0;i<size;i++){
            if(i<matri2.length){
                dif2.remove(matri1[i]);
            }
            if(i<matri1.length){
                dif1.remove(matri2[i]);
            }
        }

        System.out.println("matrix 1 dif:"+ dif1.toString());
        System.out.println("matrix 2 dif:"+ dif2.toString());



    }
}
