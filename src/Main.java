import java.util.*;//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        ArrayList<String> ms = new ArrayList<>();
        do{
            System.out.println("********************** MENU *******************");
            System.out.println("1.Thêm tên sinh viên");
            System.out.println("2. Hiển thị danh sách");
            System.out.println("3. Tìm tên sinh viên chứa từ khóa");
            System.out.println("4. Đếm số sinh viên có tên bắt đầu bằng chữ cái nhập vào");
            System.out.println("5. Sắp xếp danh sách theo thứ tự từ A-Z");
            System.out.println("6. Thoát");
            System.out.print("Chọn: ");
            int choice = Integer.parseInt(sc.nextLine());
            switch(choice){
                case 1:
                    String AddNameRegex = "(\\p{L}+ )+\\p{L}+";
                    System.out.print("Nhập tên sinh viên: ");
                    String AddName = sc.nextLine();
                    if(AddName.matches(AddNameRegex)){
                        System.out.println(AddName);
                    }else {
                        System.out.println("Sai");
                    }
                    if (AddName.trim().isEmpty()) {
                        System.out.println("Tên không được để trống!");
                    } else {
                        ms.add(AddName);
                        System.out.println("Đã thêm: " + AddName);
                    }
                    break;
                case 2:
                    if(ms.isEmpty()){
                        System.out.println("Danh sách trống");
                    }else {
                        System.out.println("Danh sách sinh viên: ");
                        for(int i = 0; i < ms.size(); i++){
                            System.out.println((i+1) +". " +  ms.get(i) );
                        }
                    }
                    break;
                case 3:
                    System.out.print("Nhập từ khóa: ");
                    String KeyWord = sc.nextLine();
                    boolean found = false;
                    System.out.println("\nKết quả tìm kiếm: ");
                    for(String s : ms)
                        if(s.contains(KeyWord)){
                            System.out.println(s);
                            found = true;
                        }
                    if(!found){
                        System.out.println("Không tìm thấy");
                    }

                    break;
                case 4:
                    System.out.print("Nhập chữ cái: ");
                    char c = sc.nextLine().charAt(0);
                    int count = 0;

                    for(String s : ms)
                        if(Character.toLowerCase(c) == Character.toLowerCase(s.charAt(0))){
                            count++;
                        }
                    System.out.println("Số sinh viên có tên bắt đầu bằng " + c + ": " + count );
                    break;
                case 5:
                    System.out.println("Danh sách đã được sắp xếp A-Z");
                    Collections.sort(ms);
                    break;
                case 6:
                    System.out.println("Tạm biệt!");
                    System.exit(0);
                    break;
            }
        }while(true);
    }
}