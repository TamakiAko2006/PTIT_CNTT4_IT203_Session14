package Session14;
import java.util.*;
public class Bai1 {
        public static void main(String[] args) {

            List<String> input = Arrays.asList(
                    "Nguyễn Văn A – Yên Bái",
                    "Trần Thị B – Thái Bình",
                    "Nguyễn Văn A – Yên Bái",
                    "Lê Văn C – Hưng Yên"
            );

            Set<String> danhSach = new LinkedHashSet<>(input);

            System.out.println("Danh sách gọi khám:");
            for (String ten : danhSach) {
                System.out.print(ten + ", ");
            }
        }
    }
