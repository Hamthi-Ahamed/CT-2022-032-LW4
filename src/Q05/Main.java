package Q5;

import Q05.Course;
import Q05.Lecturer;

public class Main {
    public void main(String[] args) {
        Lecturer lec = new Lecturer();
        lec.setLecturerName("Dr.Silva");
        lec.setCourseTeaching("OOP");

        Course course = new Course();
        course.setCourseName("Object oriented Programming");
        course.setCourseCode("CTECH22043");
        course.setLecturer(lec);

        Q5.Student student = new Q5.Student();
        student.setStudentName("Kumar");
        student.setDegreeName("BICT");
        student.setCourseFollowing(course.getCourseName());

        System.out.println("student:"+student.getStudentName());
        System.out.println("Degree:"+student.getDegreeName());
        System.out.println("Course:"+student.getCourseFollowing());
        System.out.println("Lecturer:"+course.getLecturer().getLecturerName());

    }
}