public class MultipleArrays  {
    public static void main(String[] args) {
        int[] marks = {85, 90, 78};
        int[] rollNo = {101, 102, 103};
        String[] names = {"Harish", "Dilip", "Deepak"};

        for (int i = 0; i < marks.length; i++) {
            System.out.println(
                "Roll No: " + rollNo[i] +
                ", Name: " + names[i] +
                ", Marks: " + marks[i]
            );
        }
    }
}
    

