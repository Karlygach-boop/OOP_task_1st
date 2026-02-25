//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
 void main(String[] args) {

    Scanner scan = new Scanner(System.in);
    Programmer pr = new Programmer();
    System.out.println("Enter name: ");
    String name = scan.nextLine();
    System.out.println("Enter surname: ");
    String surname = scan.nextLine();
    System.out.println("Enter age: ");
    int age = scan.nextInt();

    pr.name = name;
    pr.surname = surname;
    pr.age = age;

    System.out.println("Name: " + pr.name + "\n Surname: " + pr.surname + "\n Age: " + pr.age);

    System.out.println("Birth Year: " + pr.birthYear());

}
