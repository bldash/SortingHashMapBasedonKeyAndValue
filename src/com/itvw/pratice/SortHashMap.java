package com.itvw.pratice;

import java.util.*;

public class SortHashMap {

    public static void main (String [] args){
        Map<Integer,String> map=new HashMap<Integer,String>();
        map.put(61,"dfbhadrak1");
        map.put(28,"qwbhadrak1");
        map.put(83,"yubhadrak1");
        map.put(47,"zsbhadrak1");
        map.put(95,"wfbhadrak1");
        map.put(76,"xcbhadrak1");


        //sort hash map based on key

          Map<Integer,String> treemap=new TreeMap<>(map);

        for(Map.Entry<Integer,String> entry:treemap.entrySet()){
           System .out .println(entry.getKey()+"...."+entry.getValue());
          }




      Set<Map.Entry<Integer,String>> set   = map.entrySet();
      List<Map.Entry<Integer,String>>list=new ArrayList<>(set);
//sort hash map based on key

        Collections.sort(list,new Comparator<Map.Entry<Integer,String>>(){

            @Override
            public int compare(Map.Entry<Integer, String> o1, Map.Entry<Integer, String> o2) {
                return o1.getKey().compareTo(o2.getKey());
            }
        });
        for(Map.Entry<Integer,String> entry:map.entrySet()){
            System.out.println(entry.getKey()+"..."+entry.getValue());
        }
//sort hashmapbasedon value
        Collections.sort(list,new Comparator<Map.Entry<Integer,String>>(){
            @Override
            public int compare(Map.Entry<Integer, String> o1, Map.Entry<Integer, String> o2) {
                return o1.getValue().compareTo(o2.getValue());
            }
        });





    }
}
