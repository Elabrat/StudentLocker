public class LockerRoom {
    private Locker[] lockers;
    private int count;
    public LockerRoom(int capacity) {
        if (capacity < 1) {
            throw new IllegalArgumentException("Error: capacity must be at least 1");
        }
        this.lockers = new Locker[capacity];
        this.count = 0;
    }
    public int getCount() {
        return count;
    }
    public int getCapacity() {
        return lockers.length;
    }
    public void addLocker(int size) {
        if (count >= lockers.length) {
            throw new IllegalArgumentException("Error: locker room is full");
        }
        lockers[count] = new Locker(count + 1, size);
        count++;
    }
    public Locker findLocker(String name) {
        if (name == null || name.trim().equals("")) {
            return null;
        }
        for (int i = 0; i < count; i++) {
            if (!lockers[i].isFree() && lockers[i].getOwner().getName().equals(name)) {
                return lockers[i];
            }
        }
        return null;
    }
    public Locker put(Student student) {
        if (student == null) {
            throw new IllegalArgumentException("Error: student cannot be empty");
        }
        if (findLocker(student.getName()) != null) {
            throw new IllegalArgumentException("Error: " + student.getName() + " already has a locker");
        }
        Locker best = null;
        for (int i = 0; i < count; i++) {
            Locker cur = lockers[i];
            if (cur.isFree() && cur.getSize() >= student.getBagSize()) {
                if (best == null || cur.getSize() < best.getSize()) {
                    best = cur;
                }
            }
        }
        if (best == null) {
            throw new IllegalArgumentException("Error: no free locker for " + student.getName());
        }
        best.put(student);
        return best;
    }
    public Locker take(String name) {
        Locker locker = findLocker(name);
        if (locker == null) {
            throw new IllegalArgumentException("Error: " + name + " has no locker");
        }
        locker.take();
        return locker;
    }
    public String where(String name) {
        Locker locker = findLocker(name);
        if (locker == null) {
            return "Error: " + name + " has no locker";
        }
        return name + ": locker " + locker.getNumber();
    }
    public String getStatus() {
        String text = "";
        for (int i = 0; i < count; i++) {
            text = text + lockers[i].toString() + "\n";
        }
        return text;
    }
    public String getReport() {
        String text = "";
        int occ = 0, fvol = 0, occVol = 0, bagsVol = 0, emp = 0;
        for (int i = 0; i < count; i++) {
            Locker cur = lockers[i];
            if (cur.isFree()) {
                text += cur.toString() + "\n";
                fvol += cur.getSize();
            } else {
                text += cur.toString() + ", empty " + cur.getEmptySpace() + " l\n";
                occ++;
                occVol += cur.getSize();
                bagsVol += cur.getOwner().getBagSize();
                emp += cur.getEmptySpace();
            }
        }
        text = text + "occ lockers: " + occ + " of " + count + "\n";
        text = text + "Free volume: " + fvol + " l\n";
        text = text + "occ volume: " + occVol + " l (bags " + bagsVol + " l, empty " + emp + " l)\n";
        return text;
    }
}