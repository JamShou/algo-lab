class Solution {
    public int countStudents(int[] students, int[] sandwiches) {
        ArrayDeque<Integer> studentQueue = new ArrayDeque<>();

        for (int student : students) {
            studentQueue.add(student);
        }

        int sandwichIndex = 0;
        int rotations = 0;

        while (!studentQueue.isEmpty() && rotations < studentQueue.size()) {
            if (studentQueue.peek() == sandwiches[sandwichIndex]) {
                studentQueue.poll();
                sandwichIndex++;
                rotations = 0;
            } else {
                studentQueue.add(studentQueue.poll());
                rotations++;
            }
        }

        return studentQueue.size();
        
    }
}