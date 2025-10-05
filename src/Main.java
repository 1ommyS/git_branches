//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    /*
    Дана строка со списком имён параметров через запятую и пробелы: " name , age, isActive ".
     Нужно сформировать сигнатуру Java-метода String buildSignature(String methodName, String[] paramNames),
      которая возвращает строку вида: public void methodName(String name, int age, boolean isActive) При этом:
Типы параметров угадать по названию: is* → boolean, *age* → int, остальное → String.
Пробелы нормализовать, пустые имена игнорировать.
     */
    static String buildSignature(String methodName, String[] paramNames) {
        StringBuilder signature = new StringBuilder(String.format("public void %s(", methodName));

        for (var param : paramNames) {
            int size = signature.length();

            if (param.startsWith("is")) signature.append("boolean ").append(param).append(", ");

            if (param.contains("age")) signature.append("int ").append(param).append(", ");

            int size2 = signature.length();

            if (size2 == size) {
                signature.append("String ").append(param).append(", ");
            }
        }

        signature.delete(signature.length() - 2, signature.length());

        signature.append(")");
        return signature.toString();
    }

    public static void main(String[] args) {
        System.out.println(buildSignature
                ("createUser", new String[]{"name", "age", "isActive"})
        );

        System.out.println("б дерево говно");
    }
}