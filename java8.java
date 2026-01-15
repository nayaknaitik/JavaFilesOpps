
import java.util.LinkedHashMap;
import java.util.Map;

public class java8 {
    class Student implements Comparable<Student> {
        String name;
        int rollNo;
        int marks;

        Student(String name, int rollNo, int marks) {
            this.name = name;
            this.rollNo = rollNo;
            this.marks = marks;
        }

        @Override
        public int compareTo(Student other) {
            return Integer.compare(this.marks, other.marks);
        }

        @Override
        public String toString() {
            return this.name + " " + this.rollNo + " " + this.marks;
        }
    }

    class Book {
        String title;
        int id;
        String author;

        Book(String title, int id, String author) {
            this.title = title;
            this.id = id;
            this.author = author;
        }

        @Override
        public boolean equals(Object obj) {
            if (this == obj)
                return true;
            if (obj == null || getClass() != obj.getClass())
                return false;
            Book other = (Book) obj;
            return this.id == other.id;

        }

        @Override
        public int hashCode() {
            return Integer.hashCode(id);
        }

        @Override
        public String toString() {
            return "Book{" +
                    "title='" + title + '\'' +
                    ", id=" + id +
                    ", author='" + author + '\'' +
                    '}';
        }

    }

    class LRUcache<K, V> extends LinkedHashMap<K, V> {
        private int capacity;

        public LRUcache(int capacity) {
            super(capacity, 0.75f, true);
            this.capacity = capacity;
        }

        @Override
        public boolean removeEldestEntry(Map.Entry<K, V> eldest) {
            return size() > capacity;
        }

        public void display() {
            System.out.println(this);
        }
    }

    public static void main(String[] args) {

        // 1
        // ArrayList<String> list = new ArrayList<>();
        // list.add("Apple");
        // list.add("Banana");
        // list.add("Cherry");
        // list.add("Date");
        // list.add("Elderberry");
        // for(String f : list){
        // System.out.println(f);
        // }

        // 2
        // HashSet<String> set = new HashSet<>();
        // set.add("Zara");
        // set.add("Mango");
        // set.add("Apple");
        // set.add("Banana");
        // set.add("Cherry");
        // set.add("Date");
        // for (String f : set) {
        // System.out.println(f);
        // }
        // LinkedHashSet<String> linkedSet = new LinkedHashSet<>();
        // linkedSet.add("Zara");
        // linkedSet.add("Mango");
        // linkedSet.add("Apple");
        // linkedSet.add("Banana");
        // linkedSet.add("Cherry");
        // for (String f : linkedSet) {
        // System.out.println(f);
        // }

        // //3
        // Queue<String> queue = new LinkedList<>();
        // queue.add("Apple");
        // queue.add("Banana");
        // queue.add("Cherry");
        // queue.add("Date");
        // queue.add("Elderberry");
        // System.out.println("Serving Customers");
        // while(!queue.isEmpty()) {
        // String customer = queue.poll();
        // System.out.println("Serving: " + customer);
        // }

        // //4
        // Stack<Character> stack = new Stack<>();
        // stack.push('N');
        // stack.push('A');
        // stack.push('I');
        // stack.push('T');
        // stack.push('I');
        // stack.push('K');
        // System.out.println("Stack contents:");
        // while (!stack.isEmpty()) {
        // char c = stack.pop();
        // System.out.println(c);
        // }

        // 5
        // List<Student> students = new ArrayList<>();
        // students.add(new java8().new Student("Naitik", 1, 85));
        // students.add(new java8().new Student("Amit", 2, 90));
        // students.add(new java8().new Student("Ravi", 3, 75));
        // students.add(new java8().new Student("Sita", 4, 95));
        // students.add(new java8().new Student("Gita", 5, 80));
        // System.out.println("Before sorting:");
        // for(Student s:students){
        // System.out.println(s);
        // }
        // Collections.sort(students);
        // System.out.println("After sorting by marks:");
        // for(Student s: students){
        // System.out.println(s);
        // }

        // 6
        // String n = "Naitik";
        // HashMap<String, Integer> map = new HashMap<>();
        // for(char c : n.toCharArray()) {
        // map.put(String.valueOf(c), map.getOrDefault(String.valueOf(c), 0) + 1);
        // }
        // for(String c: map.keySet()) {
        // System.out.println(c + " : " + map.get(c));
        // }

        // 7
        // TreeMap<Integer,String> treeMap = new TreeMap<>();
        // treeMap.put(109, "Naitik");
        // treeMap.put(102, "Amit");
        // treeMap.put(103, "Ravi");
        // treeMap.put(104, "Sita");
        // treeMap.put(105, "Gita");
        // System.out.println("TreeMap contents:");
        // for (Integer key : treeMap.keySet()) {
        // System.out.println("Key: " + key + ", Value: " + treeMap.get(key));
        // }

        // 8
        // List<Integer> list = new ArrayList<>(Arrays.asList(1, 2, 3, 4,
        // 5,6,5,3,1,5,8,10));
        // Set<Integer> set = new HashSet<>(list);
        // for(int num : set){
        // System.out.println(num);
        // }

        // 9
        // java8 outer = new java8();
        // java8.LRUcache<Integer, String> cache = outer.new LRUcache<>(3);

        // cache.put(1, "A");
        // cache.put(2, "B");
        // cache.put(3, "C");
        // cache.display(); // Output: {1=A, 2=B, 3=C}

        // cache.put(4, "D"); // 1 should be removed (Least Recently Used)
        // cache.display(); // Output: {2=B, 3=C, 4=D}

        // cache.get(2); // Now 2 becomes most recently used
        // cache.put(5, "E"); // 3 should be removed now
        // cache.display(); // Output: {4=D, 2=B, 5=E}


        
        //10
        // String filePath = "input.txt";

        // // TreeSet to store words in sorted order without duplicates
        // Set<String> words = new TreeSet<>();

        // try (BufferedReader br = new BufferedReader(new FileReader(filePath))) {
        //     String line;

        //     while ((line = br.readLine()) != null) {
        //         // Split line into words using regex to handle punctuation
        //         String[] wordArray = line.split("\\W+");  // \W+ splits on non-word characters

        //         for (String word : wordArray) {
        //             if (!word.isEmpty()) {
        //                 words.add(word.toLowerCase()); // optional: convert to lowercase for uniformity
        //             }
        //         }
        //     }

        //     // Print sorted words
        //     System.out.println("Words in alphabetical order:");
        //     for (String word : words) {
        //         System.out.println(word);
        //     }

        // } catch (IOException e) {
        //     System.out.println("Error reading file: " + e.getMessage());
        // }
    }

}
