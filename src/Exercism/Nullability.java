package Exercism;

public class Nullability {
    // => "[734] - Ernest Johnny Payne - STRATEGIC COMMUNICATION"
    public static String print(Integer id, String name, String department) {
        StringBuilder s = new StringBuilder();

        if (id != null) {
            s.append("[").append(id).append("] - ");
        }

        s.append(name)
                .append(" - ");

        if(department==null){
            s.append("OWNER");
            return s.toString();

        }

            s.append(department.toUpperCase());




        return s.toString();
    }

    public static void main(String[] args) {
        System.out.println(Nullability.print(734, "Ernest Johnny Payne", "Strategic Communication"));
        System.out.println(Nullability.print(null, "Ernest Johnny Payne", "Strategic Communication"));
        System.out.println(Nullability.print(null, "Ernest Johnny Payne", null));
    }
}

