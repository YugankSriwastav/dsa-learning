//package hasing;
//
//import java.util.ArrayList;
//import java.util.List;
//
//public class GroupsAnagrams {
//    public List<List<String>> groupAnagrams(String [] values){
//        List<List<String>> result = new ArrayList<>();
//        boolean [] isVisited = new boolean[values.length];
//        for (int i = 0; i < values.length; i++) {
//            if(isVisited[i]) continue;
//
//            List<String> group = new ArrayList<>();
//
//            // second loop
//            for (int j = i + 1; j < values.length; j++) {
//                if (isVisited[j]) continue;
//
//                // now the most important to check this string is Anagrams or not
//                     // step 1 check the length of both string, if both are same than Anagrams is possible
//                if(values[i].length() == values[j].length()){
//                    // step 2 : Check the Anagrams
//
//
//
//                }
//
//
//            }
//
//
//        }
//    }
//    /*
//    eat
//     */
//
////    public boolean isAnagram(String first, String second){
////        int [] count = new int [26];
////        for (int i = 0; i < first.length(); i++) {
////            count[first.charAt(i) - 'first'] ++;
////
////        }
//   }
//
