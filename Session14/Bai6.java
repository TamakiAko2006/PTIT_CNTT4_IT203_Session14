package Session14;

import java.util.*;

class Patient {
    String name;
    int age;
    String department;

    public Patient(String name, int age, String department) {
        this.name = name;
        this.age = age;
        this.department = department;
    }

    @Override
    public String toString() {
        return name + " (" + age + " tuổi)";
    }
}

public class Bai6 {
    public static void main(String[] args) {

        List<Patient> patients = Arrays.asList(
                new Patient("Lan", 45, "Tim mạch"),
                new Patient("Hùng", 50, "Nội tiết"),
                new Patient("Mai", 30, "Tim mạch")
        );

        Map<String, List<Patient>> hospitalMap = new HashMap<>();

        for (Patient p : patients) {
            if (!hospitalMap.containsKey(p.department)) {
                hospitalMap.put(p.department, new ArrayList<>());
            }
            hospitalMap.get(p.department).add(p);
        }

        System.out.println("=== DANH SÁCH THEO KHOA ===");
        for (Map.Entry<String, List<Patient>> entry : hospitalMap.entrySet()) {
            System.out.println("Khoa " + entry.getKey() + " -> " + entry.getValue());
        }

        String khoaDongNhat = "";
        int max = 0;

        for (Map.Entry<String, List<Patient>> entry : hospitalMap.entrySet()) {
            if (entry.getValue().size() > max) {
                max = entry.getValue().size();
                khoaDongNhat = entry.getKey();
            }
        }

        System.out.println("\nKhoa " + khoaDongNhat +
                " đang đông nhất (" + max + " bệnh nhân).");
    }
}