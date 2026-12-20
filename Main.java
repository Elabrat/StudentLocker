import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = 0;
        LockerRoom room = null;
        while (room == null && sc.hasNextLine()) {
            String line = sc.nextLine().trim();
            if (line.equals("")) {
                continue;
            }
            try {
                n = Integer.parseInt(line);
                room = new LockerRoom(n);
            }
            catch (NumberFormatException e) {
                System.out.println("Error: enter a valid number of lockers");
            }
            catch (IllegalArgumentException e) {
                System.out.println(e.getMessage());
            }
        }
        if (room == null) {
            sc.close();
            return;
        }
        int entered = 0;
        while (entered < n && sc.hasNextLine()) {
            String line = sc.nextLine().trim();
            if (line.equals("")) {
                continue;
            }
            String[] parts = line.split("\\s+");
            for (int i = 0; i < parts.length && entered < n; i++) {
                entered++;
                try {
                    int size = Integer.parseInt(parts[i]);
                    room.addLocker(size);
                }
                catch (NumberFormatException e) {
                    System.out.println("Error: locker size must be a number");
                }
                catch (IllegalArgumentException e) {
                    System.out.println(e.getMessage());
                }
            }
        }
        if (room.getCount() == n) {
            System.out.print(room.getStatus());
        }
        while (sc.hasNextLine()) {
            String line = sc.nextLine().trim();
            if (line.equals("")) {
                continue;
            }
            String[] words = line.split("\\s+");
            String cmd = words[0].toLowerCase();
            try {
                if (cmd.equals("put")) {
                    if (words.length != 3) {
                        System.out.println("Error: use: put <name> <size>");
                        continue;
                    }
                    int size = Integer.parseInt(words[2]);
                    Student s = new Student(words[1], size);
                    Locker l = room.put(s);
                    System.out.println(s.getName() + " -> locker " + l.getNumber() + " (" + l.getSize() + " l)");

                }
                else if (cmd.equals("take")) {
                    if (words.length != 2) {
                        System.out.println("Error: use: take <name>");
                        continue;
                    }
                    Locker l = room.take(words[1]);
                    System.out.println(words[1] + " took the bag from locker " + l.getNumber());

                }
                else if (cmd.equals("where")) {
                    if (words.length != 2) {
                        System.out.println("Error: use: where <name>");
                        continue;
                    }
                    System.out.println(room.where(words[1]));

                }
                else if (cmd.equals("status")) {
                    if (words.length != 1) {
                        System.out.println("Error: use: status");
                        continue;
                    }
                    System.out.print(room.getStatus());

                }
                else if (cmd.equals("report")) {
                    if (words.length != 1) {
                        System.out.println("Error: use: report");
                        continue;
                    }
                    System.out.print(room.getReport());

                }
                else if (cmd.equals("exit")) {
                    break;

                }
                else {
                    System.out.println("Error: unknown command");
                }
            }
            catch (NumberFormatException e) {
                System.out.println("Error: bag size must be a number");
            }
            catch (IllegalArgumentException e) {
                System.out.println(e.getMessage());
            }
        }
        sc.close();
    }
}