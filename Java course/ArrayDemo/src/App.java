public class App {
    public static void main(String[] args) throws Exception {
        int nums[][] = new int[3][4];      // Multi-dimensional Array

        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 4; j++) {
                nums[i][j] = (int) (Math.random() * 100);
                //System.out.println("Value assigned: " + nums[i][j]);
            }
        }

        for (int n[] : nums) {
            for (int m : n) {
                System.out.println(m + " ");
            }
            System.out.println();
        }

        System.out.println();

        // Jagged Array example
        int jaggedNums[][] = new int[3][];      // Jagged Array

        jaggedNums[0] = new int[3];
        jaggedNums[1] = new int[4];
        jaggedNums[2] = new int[2];

        for (int i = 0; i < jaggedNums.length; i++) {
            for (int j = 0; j < jaggedNums[i].length; j++) {
                jaggedNums[i][j] = (int) (Math.random() * 100);
            }
        }

        for (int i = 0; i < jaggedNums.length; i++) {
            for (int j = 0; j < jaggedNums[i].length; j++) {
                System.out.println(jaggedNums[i][j]);
            }
            System.out.println();
        }

        System.out.println();

        // Array of Object example
        Student s1 = new Student();
        s1.rollNo = 1;
        s1.name = "Vaibhav";
        s1.marks = 90;

        Student s2 = new Student();
        s2.rollNo = 2;
        s2.name = "Siri";
        s2.marks = 95;

        Student s3 = new Student();
        s3.rollNo = 3;
        s3.name = "Akshay";
        s3.marks = 10;

        System.out.println(s1);

        Student students[] = new Student[3];        // Array of Objects
        students[0] = s1;
        students[1] = s2;
        students[2] = s3;
        
        for (int i = 0 ; i < students.length; i++) {
            System.out.println(students[i].name + " : " + students[i].marks);
        }

        System.out.println();

        // For Each/Enhanced For loop example
        int nums1[] = new int[4];
        nums1[0] = 4;
        nums1[1] = 8;
        nums1[2] = 3;
        nums1[3] = 9;

        for (int n : nums1) {
            System.out.println(n);
        }

        for (Student stud : students) {
            System.out.println(stud.name + "(" + stud.rollNo + ") : " + stud.marks);
        }

        System.out.println();

        int[] numbers = {45, 22, 89, 16, 90, 33};
        int min = numbers[0];
        int max = numbers[0];
        
        for (int num : numbers) {
            if (num < min) {
                min = num;
            }
            if (num > max) {
                max = num;
            }
        }
        
        System.out.println("Smallest: " + min + "\nLargest: " + max);
    }
}

class Student {
    int rollNo;
    String name;
    int marks;
}