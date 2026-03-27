//package br.com.danilopereira.basics.exerciciopedido;
//
//import java.text.ParseException;
//import java.text.SimpleDateFormat;
//import java.util.Date;
//import java.util.Locale;
//import java.util.Scanner;
//
//public class br.com.danilopereira.basics.vetores.Main {
//    public static void main(String[] args) throws ParseException {
//
//        SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy");
//
//        Locale.setDefault(Locale.US);
//        Scanner sc = new Scanner(System.in);
//
//        System.out.println("Entre com os dados do cliente:");
//        System.out.println("Nome: ");
//        String name = sc.nextLine();
//        System.out.println("Email:");
//        String email = sc.next();
//        System.out.println("Birth date (DD/MM/YYYY): ");
//        Date birthDate = sdf.parse(sc.next());
//
//        Client client = new Client(name,email,birthDate);
//
//        System.out.println("Enter your data");
//        System.out.println("Status: ");
//        OrderStatus status = OrderStatus.valueOf(sc.next());
//        System.out.println("How many items to this order?");
//        int n = sc.nextInt();
//
//        Order order = new Order(new Date(),status,client);
//
//        for (int i = 0; i < n; i++) {
//            System.out.println("Enter #"+ (i+1)+" item data:");
//            System.out.println("Product name: ");
//            sc.nextLine();
//            String productname = sc.nextLine();
//            System.out.println("Product price: ");
//            double productPrice = sc.nextDouble();
//            System.out.println("Quatity: ");
//            int quantity = sc.nextInt();
//
//            Product product = new Product(productname,productPrice);
//            OrderItem it = new OrderItem(quantity,productPrice,product);
//
//            order.addItem(it);
//        }
//        System.out.println();
//        System.out.println(order);
//
//
//        sc.close();
//    }
//}

