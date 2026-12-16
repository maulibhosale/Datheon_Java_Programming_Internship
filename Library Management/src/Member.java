public class Member {

    private int memberId;
    private String name;

    public Member(int memberId, String name) {
        this.memberId = memberId;
        this.name = name;
    }

    public int getMemberId() {
        return memberId;
    }

    public String getName() {
        return name;
    }

    // Display member details
    public void displayMember() {

        System.out.println("Member ID: " + memberId);
        System.out.println("Member Name: " + name);
        System.out.println("------------------------");
    }
}
