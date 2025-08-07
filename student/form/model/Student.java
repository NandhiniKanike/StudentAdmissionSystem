
// Student.java
package student.form.model;

public class Student {
    public String name, gender, dob, email, course, state;
    public String[] hobbies;
    public String tenthMarks, twelfthMarks;

    public String toString() {
        return "Name: " + name + "\nGender: " + gender + "\nDOB: " + dob +
               "\nEmail: " + email + "\n10th Marks: " + tenthMarks +
               "\n12th Marks: " + twelfthMarks + "\nCourse: " + course +
               "\nState: " + state + "\nHobbies: " + String.join(", ", hobbies);
    }
}
