import java.util.*;
import java.io.FileWriter;
import java.io.FileReader;
import java.io.BufferedReader;
import java.io.IOException;
class Add_Views {
      int id;
      String title;
      String Author;
      int ISBN; 
      int number_of_copies;
      ArrayList<Books> books = new ArrayList();
      Books[] m = new Books[10];
      public void AcceptValue() { 
             int count = 0;
             Scanner input = new Scanner(System.in);
             while (true) {
             int c;
             int n;
             
             System.out.print("Enter an Id of books: ");
             id = input.nextInt();
             input.nextLine();
             System.out.print("Enter an title of the book: ");
             title = input.nextLine();
             System.out.print("\nEnter the name of Authors: ");
             Author = input.nextLine(); 
             System.out.print("Enter ISBN of Book: ");
             ISBN = input.nextInt(); 
             System.out.print("Enter Number_of_copies: ");
             number_of_copies = input.nextInt();
             Books b = new Books(id, title, Author, ISBN, number_of_copies);
             books.add(b);
             Books book = books.get(0);
             System.out.println(book.id);
            
             System.out.print("Save(1) / Cancel(0): ");
             c = input.nextInt();
             if (c == 1) {
    try {
        FileWriter save_file = new FileWriter("book.txt", true);

        save_file.write(
            b.id + "," +
            b.title + "," +
            b.Author + "," +
            b.ISBN + "," +
            b.number_of_copies
        );

        save_file.write("\n");

        save_file.close();

    } catch (IOException e) {
        System.out.println(e.getMessage());
    }
}
              System.out.print("Would you like to continue(1/0): ");
              n = input.nextInt();
              if (n == 1) {;
                  count++;
                  continue;
              } else if (n == 0) {
                  return;
              }
                  
        }
      
   }
   public void view() {
       try {
          FileReader file = new FileReader("book.txt");
          BufferedReader reader = new BufferedReader(file);

          String line;
          
          int i = 0;
          while ((line = reader.readLine()) != null) {
                 System.out.println(line); 
                 String data[] = line.split(","); 
                 for(int y = 0; y< data.length; y++) {
                     if (y == 0) {
                         id = Integer.parseInt(data[y]); 
                     }
                     else if (y == 1) { 
                           title = data[y];
                     }else if (y == 2) {
                           Author = data[y];
                     }else if (y == 3) {
                          ISBN = Integer.parseInt(data[y]);
                     }else if (y == 4) {
                          number_of_copies = Integer.parseInt(data[y]);
                     }
                 }

                 m[i] = new Books(id,title, Author,ISBN,number_of_copies); 
                 books.add(m[i]);
                 i++;
                                       
           }
       
          } catch (IOException e) {
               System.out.println("Here you are son of a bitch where did you think go huh" + e.getMessage());
          } catch (NumberFormatException e) {
               System.out.println("Invalid numberic value: " + e.getMessage());   
          }
          for (int i=0;i<books.size();i++) {
               Books obj = books.get(i);
               System.out.println(obj.id);
               System.out.println(obj.title);
               System.out.println(obj.Author);
               System.out.println(obj.ISBN);
               System.out.println(obj.number_of_copies);
     }
   } 
  public void update() {

    
    books.clear();

    try {
        FileReader file = new FileReader("book.txt");
        BufferedReader reader = new BufferedReader(file);

        String line;

        while ((line = reader.readLine()) != null) {

            String[] data = line.split(",");

            int id = Integer.parseInt(data[0].trim());
            String title = data[1].trim();
            String Author = data[2].trim();
            int ISBN = Integer.parseInt(data[3].trim());
            int number_of_copies = Integer.parseInt(data[4].trim());

            Books book = new Books(id, title, Author, ISBN, number_of_copies);

            books.add(book);
        }

        reader.close();

    } catch (IOException e) {
        System.out.println(e.getMessage());
        return;
    } catch (NumberFormatException e) {
        System.out.println("Invalid numeric value: " + e.getMessage());
        return;
    }

   
    System.out.println("_____________ UPDATE DATA _____________________");

    Scanner update_item = new Scanner(System.in);

    System.out.print("Enter the ID of the book you want to update: ");
    int book_id = update_item.nextInt();
    update_item.nextLine();

    Books selectedBook = null;

    for (int i = 0; i < books.size(); i++) {

        if (books.get(i).id == book_id) {
            selectedBook = books.get(i);
            break;
        }
    }

    if (selectedBook == null) {
        System.out.println("Book not found!");
        return;
    }
    System.out.println("\nBook Found!");
    System.out.println("Title: " + selectedBook.title);
    System.out.println("Author: " + selectedBook.Author);
    System.out.println("ISBN: " + selectedBook.ISBN);
    System.out.println("Copies: " + selectedBook.number_of_copies);
    System.out.print("Enter New title: ");
    selectedBook.title = update_item.nextLine();
    System.out.print("Enter New Author: ");
    selectedBook.Author = update_item.nextLine();
    System.out.print("Enter New ISBN: "); 
    selectedBook.ISBN = Integer.parseInt(update_item.nextLine());
    System.out.print("Enter New Copies: ");
    selectedBook.number_of_copies = Integer.parseInt(update_item.nextLine());
    try {
        FileWriter file = new FileWriter("book.txt", false);

        for (int i = 0; i < books.size(); i++) {

            Books b = books.get(i);

            file.write(
                b.id + "," +
                b.title + "," +
                b.Author + "," +
                b.ISBN + "," +
                b.number_of_copies
            );

            file.write(System.lineSeparator());
        }

        file.close();

        System.out.println("Book updated successfully!");

    } catch (IOException e) {
        System.out.println("Error saving file: " + e.getMessage());
    }
}
}
class Librian {
    public void displayMenu(){
      System.out.println();
      System.out.println("=============================================================");
      System.out.println("\n\t\t LIBIRIAN DASHBOARD\n");
      System.out.println("=============================================================");
     // System.out.println(" \t1. Add Books\n \t2'. Views Books \t2. Update Books\n \t3. Delete Books\n \t4. Borrowing Management\n \t5. Returning Management\n \t6. Reservation management\n \t7. Exit");
      while(true) {
            System.out.println();
            System.out.println("=============================================================");
            System.out.println("\n\t\t LIBIRIAN DASHBOARD\n");
            System.out.println("=============================================================");
            System.out.println(" \t1. Add Books\n \t2. Views Books \t3. Update Books\n \t4. Delete Books\n \t5. Borrowing Management\n \t6. Returning Management\n \t7. Reservation management\n \t8. Exit");
       
       try {   
                
                Add_Views  av = new Add_Views();
       		Scanner ip = new Scanner(System.in);
                System.out.println("\n__ ___ ___ __ ___ ____ ____ ____ ____ ____ ___ __ __ ___ ___ __ _ __ __ ___\n");
                System.out.print("Choose a service(1-6): ");
       		int num = ip.nextInt();   
      	 	switch(num) {
             	     case 1:
                         av.AcceptValue();
                         break;
             	     case 2:
                  	av.view();
                  	break;
             	     case 3:
                  	av.update();
                  	break;
             	     case 4:
                  	System.out.println("up coming. " + num);
                        break;
                     case 5:
                        System.out.println("up coming. " + num);
                        break;
                     case 6:
                        System.out.println("up coming. " + num);
                        break;
                     case 7: 
                        System.exit(0);
          }  
     } 
      catch (InputMismatchException e){
           System.out.println("Here you son of a bitch ?|?|?|?|? where do you think are going to do.");
     } 
}             
  }    
  public static void main(String arg[]) {
    Librian l = new Librian();
    l.displayMenu();
  }
   
} 

class Books {       
     int id;
     String title;
     String Author;
     int ISBN;
     int number_of_copies;
     
     public Books() {
        this(0,"none","none",0,0);
     }
     public Books (int id, String title, String Author, int ISBN, int number_of_copies)  {
             this.id = id;
             this.title = title;
             this.Author = Author;
             this.ISBN = ISBN;
             this.number_of_copies = number_of_copies;
     }

}



