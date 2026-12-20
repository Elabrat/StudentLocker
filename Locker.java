public class Locker {
    private int number;
    private int size;
    private Student owner;
    public Locker(int number, int size) {
        if (number < 1) {
            throw new IllegalArgumentException("Error: locker number must be >= 1");
        }
        if (size < 1 || size > 100) {
            throw new IllegalArgumentException("Error: a locker size must be 1-100");
        }
        this.number = number;
        this.size = size;
        this.owner = null;
    }
    public int getNumber() {
        return number;
    }
    public int getSize() {
        return size;
    }
    public Student getOwner() {
        return owner;
    }
    public boolean isFree() {
        return owner == null;
    }
    public void put(Student student) {
        if (student == null) {
            throw new IllegalArgumentException("Error: student cannot be empty");
        }
        if (!isFree()) {
            throw new IllegalArgumentException("Error: locker " + number + " is occupied");
        }
        if (student.getBagSize() > size) {
            throw new IllegalArgumentException("Error: bag is too big for locker " + number);
        }
        this.owner = student;
    }
    public Student take() {
        if (isFree()) {
            throw new IllegalArgumentException("Error: locker " + number + " is free");
        }
        Student oldOwner = owner;
        owner = null;
        return oldOwner;
    }
    public int getEmptySpace() {
        if (isFree()) {
            return size;
        }
        return size - owner.getBagSize();
    }
    public String toString() {
        if (isFree()) {
            return "Locker " + number + " (" + size + " l): free";
        }
        return "Locker " + number + " (" + size + " l): " + owner.getName() + ", bag " + owner.getBagSize() + " l";
    }
}