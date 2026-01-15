package app;

import dao.BookDao;
import dao.LoanDao;
import dao.StudentDao;
import entity.*;

import java.time.LocalDate;
import java.util.List;
import java.util.Scanner;

public class Main {

    private static final BookDao bookDao = new BookDao();
    private static final StudentDao studentDao = new StudentDao();
    private static final LoanDao loanDao = new LoanDao();

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        while (true) {
            System.out.println("\n=== SmartLibraryPlus ===");
            System.out.println("1 - Kitap Ekle");
            System.out.println("2 - Kitapları Listele");
            System.out.println("3 - Öğrenci Ekle");
            System.out.println("4 - Öğrencileri Listele");
            System.out.println("5 - Kitap Ödünç Ver");
            System.out.println("6 - Ödünç Listesini Görüntüle");
            System.out.println("7 - Kitap Geri Teslim Al");
            System.out.println("8 - Kitap Sil");
            System.out.println("9 - Öğrenci Sil");
            System.out.println("0 - Çıkış");
            System.out.print("Seçiminiz: ");

            String choice = sc.nextLine().trim();

            switch (choice) {
                case "1" -> addBook(sc);
                case "2" -> listBooks();
                case "3" -> addStudent(sc);
                case "4" -> listStudents();
                case "5" -> borrowBook(sc);
                case "6" -> listLoans();
                case "7" -> returnBook(sc);
                case "8" -> deleteBook(sc);
                case "9" -> deleteStudent(sc);
                case "0" -> {
                    System.out.println("Program sonlandırıldı.");
                    sc.close();
                    System.exit(0);
                }
                default -> System.out.println("Geçersiz seçim. Lütfen tekrar deneyiniz.");
            }
        }
    }

    private static void addBook(Scanner sc) {
        System.out.print("Kitap adı: ");
        String title = sc.nextLine();

        System.out.print("Yazar: ");
        String author = sc.nextLine();

        System.out.print("Yıl: ");
        int year = Integer.parseInt(sc.nextLine());

        Book book = new Book(title, author, year, BookStatus.AVAILABLE);
        bookDao.save(book);

        System.out.println("Kitap başarıyla eklendi.");
    }

    private static void listBooks() {
        List<Book> books = bookDao.getAll();
        System.out.println("\n--- Kitaplar ---");

        for (Book b : books) {
            System.out.println(
                    b.getId() + " | " +
                    b.getTitle() + " | " +
                    b.getAuthor() + " | " +
                    b.getYear() + " | " +
                    b.getStatus()
            );
        }
    }

    private static void addStudent(Scanner sc) {
        System.out.print("Öğrenci adı: ");
        String name = sc.nextLine();

        System.out.print("Bölüm: ");
        String dept = sc.nextLine();

        Student student = new Student(name, dept);
        studentDao.save(student);

        System.out.println("Öğrenci başarıyla eklendi.");
    }

    private static void listStudents() {
        List<Student> students = studentDao.getAll();
        System.out.println("\n--- Öğrenciler ---");

        for (Student s : students) {
            System.out.println(s.getId() + " | " + s.getName() + " | " + s.getDepartment());
        }
    }

    private static void borrowBook(Scanner sc) {
        System.out.print("Öğrenci ID: ");
        int studentId = Integer.parseInt(sc.nextLine());

        System.out.print("Kitap ID: ");
        int bookId = Integer.parseInt(sc.nextLine());

        Student student = studentDao.getById(studentId);
        Book book = bookDao.getById(bookId);

        if (student == null) {
            System.out.println("Öğrenci bulunamadı.");
            return;
        }

        if (book == null) {
            System.out.println("Kitap bulunamadı.");
            return;
        }

        if (book.getStatus() == BookStatus.BORROWED) {
            System.out.println("Bu kitap şu anda ödünç verilmiş durumdadır.");
            return;
        }

        Loan loan = new Loan(student, book, LocalDate.now());
        loanDao.save(loan);

        book.setStatus(BookStatus.BORROWED);
        bookDao.update(book);

        System.out.println("Kitap başarıyla ödünç verildi.");
    }

    private static void listLoans() {
        List<Loan> loans = loanDao.getAll();
        System.out.println("\n--- Ödünç Kayıtları ---");

        for (Loan l : loans) {
            String studentName = (l.getStudent() != null) ? l.getStudent().getName() : "N/A";
            String bookTitle = (l.getBook() != null) ? l.getBook().getTitle() : "N/A";

            System.out.println(
                    "Loan ID: " + l.getId() +
                    " | Öğrenci: " + studentName +
                    " | Kitap: " + bookTitle +
                    " | Alış Tarihi: " + l.getBorrowDate() +
                    " | İade Tarihi: " + l.getReturnDate()
            );
        }
    }

    private static void returnBook(Scanner sc) {
        System.out.print("İade edilecek Loan ID: ");
        int loanId = Integer.parseInt(sc.nextLine());

        Loan loan = loanDao.getById(loanId);

        if (loan == null) {
            System.out.println("Kayıt bulunamadı.");
            return;
        }

        if (loan.getReturnDate() != null) {
            System.out.println("Bu kitap zaten iade edilmiştir.");
            return;
        }

        loan.setReturnDate(LocalDate.now());
        loanDao.update(loan);

        Book book = loan.getBook();
        if (book != null) {
            book.setStatus(BookStatus.AVAILABLE);
            bookDao.update(book);
        }

        System.out.println("Kitap başarıyla teslim alındı.");
    }

    private static void deleteBook(Scanner sc) {
        System.out.print("Silinecek Kitap ID: ");
        int id = Integer.parseInt(sc.nextLine());

        Book book = bookDao.getById(id);

        if (book == null) {
            System.out.println("Kitap bulunamadı.");
            return;
        }

        if (book.getStatus() == BookStatus.BORROWED) {
            System.out.println("Ödünçte olan kitap silinemez.");
            return;
        }

        bookDao.delete(book);
        System.out.println("Kitap başarıyla silindi.");
    }

   private static void deleteStudent(Scanner sc) {
    System.out.print("Silinecek Öğrenci ID: ");
    int id = Integer.parseInt(sc.nextLine());

    Student student = studentDao.getById(id);

    if (student == null) {
        System.out.println("Öğrenci bulunamadı.");
        return;
    }

    if (studentDao.hasActiveLoan(id)) {
        System.out.println("Öğrencinin aktif ödünç aldığı kitap var, silinemez.");
        return;
    }

    studentDao.delete(student);
    System.out.println("Öğrenci başarıyla silindi.");
}


}
