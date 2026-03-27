//package br.com.danilopereira.basics.exerciciopost;
//
//import java.text.ParseException;
//
//public class br.com.danilopereira.basics.vetores.Main{
//
//public static void main(String[] args) throws ParseException {
//
//      SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy HH:mm:ss");
//
//        Comment c1 = new Comment("Have a nice trip!");
//        Comment c2 = new Comment("Wow that's awesome!");
//        Post p1 = new Post(sdf.parse("21/06/2023 13:40:44"),
//                "Traveling to santiago",
//                "I'm going to visit this country!",
//                33);
//
//        p1.addComments(c1);
//        p1.addComments(c2);
//
//        Comment c3 = new Comment("Good night");
//        Comment c4 = new Comment("May the force be with you");
//
//        Post p2 = new Post(sdf.parse("27/12/2003 16:45:21"),
//                "Good night guys",
//                "See you tomorrow",5);
//
//        p2.addComments(c3);
//        p2.addComments(c4);
//
//        System.out.println(p2);
//
//    }
//}