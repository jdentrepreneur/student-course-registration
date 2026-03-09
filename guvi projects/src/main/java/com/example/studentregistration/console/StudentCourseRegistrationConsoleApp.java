package com.example.studentregistration.console;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;
import java.util.stream.Collectors;

class ConsoleCourse {
    private static int idCounter = 1;

    private final int id;
    private String name;
    private int durationWeeks;
    private String instructorName;
    private double fee;
    private int availableSeats;

    ConsoleCourse(String name, int durationWeeks, String instructorName, double fee, int availableSeats) {
        this.id = idCounter++;
        this.name = name;
        this.durationWeeks = durationWeeks;
        this.instructorName = instructorName;
        this.fee = fee;
        this.availableSeats = availableSeats;
    }

    int getId() {
        return id;
    }

    String getName() {
        return name;
    }

    int getDurationWeeks() {
        return durationWeeks;
    }

    String getInstructorName() {
        return instructorName;
    }

    double getFee() {
        return fee;
    }

    int getAvailableSeats() {
        return availableSeats;
    }

    void setName(String name) {
        this.name = name;
    }

    void setDurationWeeks(int durationWeeks) {
        this.durationWeeks = durationWeeks;
    }

    void setInstructorName(String instructorName) {
        this.instructorName = instructorName;
    }

    void setFee(double fee) {
        this.fee = fee;
    }

    void setAvailableSeats(int availableSeats) {
        this.availableSeats = availableSeats;
    }

    void decreaseSeat() {
        if (availableSeats > 0) {
            availableSeats--;
        }
    }

    void increaseSeat() {
        availableSeats++;
    }

    @Override
    public String toString() {
        return "Course{" +
                "id=" + id +
                ", name='" + name + '\'' +
                ", durationWeeks=" + durationWeeks +
                ", instructorName='" + instructorName + '\'' +
                ", fee=" + fee +
                ", availableSeats=" + availableSeats +
                '}';
    }
}

class ConsoleStudent {
    private static int idCounter = 1;

    private final int id;
    private String name;
    private String email;
    private String phone;
    private ConsoleCourse registeredCourse;
    private LocalDate enrollmentDate;
    private boolean active;

    ConsoleStudent(String name, String email, String phone,
                   ConsoleCourse registeredCourse, LocalDate enrollmentDate, boolean active) {
        this.id = idCounter++;
        this.name = name;
        this.email = email;
        this.phone = phone;
        this.registeredCourse = registeredCourse;
        this.enrollmentDate = enrollmentDate;
        this.active = active;
    }

    int getId() {
        return id;
    }

    String getName() {
        return name;
    }

    String getEmail() {
        return email;
    }

    String getPhone() {
        return phone;
    }

    ConsoleCourse getRegisteredCourse() {
        return registeredCourse;
    }

    LocalDate getEnrollmentDate() {
        return enrollmentDate;
    }

    boolean isActive() {
        return active;
    }

    void setName(String name) {
        this.name = name;
    }

    void setEmail(String email) {
        this.email = email;
    }

    void setPhone(String phone) {
        this.phone = phone;
    }

    void setRegisteredCourse(ConsoleCourse registeredCourse) {
        this.registeredCourse = registeredCourse;
    }

    void setEnrollmentDate(LocalDate enrollmentDate) {
        this.enrollmentDate = enrollmentDate;
    }

    void setActive(boolean active) {
        this.active = active;
    }

    @Override
    public String toString() {
        return "Student{" +
                "id=" + id +
                ", name='" + name + '\'' +
                ", email='" + email + '\'' +
                ", phone='" + phone + '\'' +
                ", course=" + (registeredCourse != null ? registeredCourse.getName() : "None") +
                ", enrollmentDate=" + enrollmentDate +
                ", status=" + (active ? "Active" : "Inactive") +
                '}';
    }
}

public class StudentCourseRegistrationConsoleApp {

    private static final List<ConsoleCourse> courses = new ArrayList<>();
    private static final List<ConsoleStudent> students = new ArrayList<>();
    private static final Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {
        while (true) {
            System.out.println("\n=== Student Course Registration (Console) ===");
            System.out.println("1. Add Course");
            System.out.println("2. View All Courses");
            System.out.println("3. Update Course");
            System.out.println("4. Delete Course");
            System.out.println("5. Add Student");
            System.out.println("6. View All Students");
            System.out.println("7. Update Student");
            System.out.println("8. Delete Student");
            System.out.println("9. Search Students by Name");
            System.out.println("10. Filter Students by Course");
            System.out.println("0. Exit");
            System.out.print("Choose an option: ");

            String line = sc.nextLine().trim();
            int choice;
            try {
                choice = Integer.parseInt(line);
            } catch (NumberFormatException e) {
                System.out.println("Invalid option.");
                continue;
            }

            switch (choice) {
                case 1 -> addCourse();
                case 2 -> viewCourses();
                case 3 -> updateCourse();
                case 4 -> deleteCourse();
                case 5 -> addStudent();
                case 6 -> viewStudents();
                case 7 -> updateStudent();
                case 8 -> deleteStudent();
                case 9 -> searchStudentsByName();
                case 10 -> filterStudentsByCourse();
                case 0 -> {
                    System.out.println("Goodbye!");
                    return;
                }
                default -> System.out.println("Invalid option.");
            }
        }
    }

    private static void addCourse() {
        System.out.print("Course name: ");
        String name = sc.nextLine().trim();
        System.out.print("Duration (weeks): ");
        int duration = Integer.parseInt(sc.nextLine().trim());
        System.out.print("Instructor name: ");
        String instructor = sc.nextLine().trim();
        System.out.print("Course fee: ");
        double fee = Double.parseDouble(sc.nextLine().trim());
        System.out.print("Available seats: ");
        int seats = Integer.parseInt(sc.nextLine().trim());

        if (name.isEmpty() || duration <= 0) {
            System.out.println("Name and duration are mandatory.");
            return;
        }

        ConsoleCourse course = new ConsoleCourse(name, duration, instructor, fee, seats);
        courses.add(course);
        System.out.println("Course added: " + course);
    }

    private static void viewCourses() {
        if (courses.isEmpty()) {
            System.out.println("No courses found.");
        } else {
            courses.forEach(System.out::println);
        }
    }

    private static ConsoleCourse findCourseById(int id) {
        return courses.stream().filter(c -> c.getId() == id).findFirst().orElse(null);
    }

    private static void updateCourse() {
        System.out.print("Enter Course ID to update: ");
        int id = Integer.parseInt(sc.nextLine().trim());
        ConsoleCourse course = findCourseById(id);
        if (course == null) {
            System.out.println("Course not found.");
            return;
        }

        System.out.print("New name (blank to keep " + course.getName() + "): ");
        String name = sc.nextLine().trim();
        if (!name.isEmpty()) {
            course.setName(name);
        }

        System.out.print("New duration (blank to keep " + course.getDurationWeeks() + "): ");
        String durationStr = sc.nextLine().trim();
        if (!durationStr.isEmpty()) {
            course.setDurationWeeks(Integer.parseInt(durationStr));
        }

        System.out.print("New instructor (blank to keep " + course.getInstructorName() + "): ");
        String instructor = sc.nextLine().trim();
        if (!instructor.isEmpty()) {
            course.setInstructorName(instructor);
        }

        System.out.print("New fee (blank to keep " + course.getFee() + "): ");
        String feeStr = sc.nextLine().trim();
        if (!feeStr.isEmpty()) {
            course.setFee(Double.parseDouble(feeStr));
        }

        System.out.print("New available seats (blank to keep " + course.getAvailableSeats() + "): ");
        String seatsStr = sc.nextLine().trim();
        if (!seatsStr.isEmpty()) {
            course.setAvailableSeats(Integer.parseInt(seatsStr));
        }

        System.out.println("Course updated: " + course);
    }

    private static void deleteCourse() {
        System.out.print("Enter Course ID to delete: ");
        int id = Integer.parseInt(sc.nextLine().trim());
        ConsoleCourse course = findCourseById(id);
        if (course == null) {
            System.out.println("Course not found.");
            return;
        }
        courses.remove(course);
        System.out.println("Course deleted.");
    }

    private static void addStudent() {
        System.out.print("Student name: ");
        String name = sc.nextLine().trim();
        System.out.print("Email: ");
        String email = sc.nextLine().trim();
        System.out.print("Phone: ");
        String phone = sc.nextLine().trim();

        if (name.isEmpty() || email.isEmpty()) {
            System.out.println("Name and email are mandatory.");
            return;
        }
        if (!email.matches("^[A-Za-z0-9+_.-]+@(.+)$")) {
            System.out.println("Invalid email format.");
            return;
        }

        if (courses.isEmpty()) {
            System.out.println("No courses available. Please add a course first.");
            return;
        }

        viewCourses();
        System.out.print("Enter Course ID to register: ");
        int courseId = Integer.parseInt(sc.nextLine().trim());
        ConsoleCourse course = findCourseById(courseId);
        if (course == null) {
            System.out.println("Course not found.");
            return;
        }
        if (course.getAvailableSeats() <= 0) {
            System.out.println("No seats available for this course.");
            return;
        }

        boolean duplicate = students.stream().anyMatch(s ->
                s.getEmail().equalsIgnoreCase(email) &&
                        s.getRegisteredCourse() != null &&
                        s.getRegisteredCourse().getId() == course.getId()
        );
        if (duplicate) {
            System.out.println("Student already registered for this course.");
            return;
        }

        course.decreaseSeat();
        ConsoleStudent student = new ConsoleStudent(name, email, phone, course, LocalDate.now(), true);
        students.add(student);
        System.out.println("Student added: " + student);
    }

    private static ConsoleStudent findStudentById(int id) {
        return students.stream().filter(s -> s.getId() == id).findFirst().orElse(null);
    }

    private static void viewStudents() {
        if (students.isEmpty()) {
            System.out.println("No students found.");
        } else {
            students.forEach(System.out::println);
        }
    }

    private static void updateStudent() {
        System.out.print("Enter Student ID to update: ");
        int id = Integer.parseInt(sc.nextLine().trim());
        ConsoleStudent student = findStudentById(id);
        if (student == null) {
            System.out.println("Student not found.");
            return;
        }

        System.out.print("New name (blank to keep " + student.getName() + "): ");
        String name = sc.nextLine().trim();
        if (!name.isEmpty()) {
            student.setName(name);
        }

        System.out.print("New email (blank to keep " + student.getEmail() + "): ");
        String email = sc.nextLine().trim();
        if (!email.isEmpty()) {
            if (!email.matches("^[A-Za-z0-9+_.-]+@(.+)$")) {
                System.out.println("Invalid email. Skipping email update.");
            } else {
                student.setEmail(email);
            }
        }

        System.out.print("New phone (blank to keep " + student.getPhone() + "): ");
        String phone = sc.nextLine().trim();
        if (!phone.isEmpty()) {
            student.setPhone(phone);
        }

        System.out.print("Change status? (A=Active, I=Inactive, blank=skip): ");
        String status = sc.nextLine().trim();
        if (status.equalsIgnoreCase("A")) {
            student.setActive(true);
        } else if (status.equalsIgnoreCase("I")) {
            student.setActive(false);
        }

        System.out.println("Student updated: " + student);
    }

    private static void deleteStudent() {
        System.out.print("Enter Student ID to delete: ");
        int id = Integer.parseInt(sc.nextLine().trim());
        ConsoleStudent student = findStudentById(id);
        if (student == null) {
            System.out.println("Student not found.");
            return;
        }
        ConsoleCourse course = student.getRegisteredCourse();
        if (course != null) {
            course.increaseSeat();
        }
        students.remove(student);
        System.out.println("Student deleted.");
    }

    private static void searchStudentsByName() {
        System.out.print("Enter name to search: ");
        String q = sc.nextLine().trim().toLowerCase();
        List<ConsoleStudent> result = students.stream()
                .filter(s -> s.getName().toLowerCase().contains(q))
                .collect(Collectors.toList());
        if (result.isEmpty()) {
            System.out.println("No students found.");
        } else {
            result.forEach(System.out::println);
        }
    }

    private static void filterStudentsByCourse() {
        viewCourses();
        System.out.print("Enter Course ID to filter: ");
        int id = Integer.parseInt(sc.nextLine().trim());
        List<ConsoleStudent> result = students.stream()
                .filter(s -> s.getRegisteredCourse() != null && s.getRegisteredCourse().getId() == id)
                .collect(Collectors.toList());
        if (result.isEmpty()) {
            System.out.println("No students found for this course.");
        } else {
            result.forEach(System.out::println);
        }
    }
}

