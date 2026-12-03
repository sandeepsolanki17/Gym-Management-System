package models;

public class Member {
    private int memberId;
    private String name;
    private String phone;
    private String email;
    private int age;
    private String gender;
    private String address;
    private String joinDate;

    public Member(int memberId, String name, String phone, String email,
                  int age, String gender, String address, String joinDate) {
        this.memberId = memberId;
        this.name = name;
        this.phone = phone;
        this.email = email;
        this.age = age;
        this.gender = gender;
        this.address = address;
        this.joinDate = joinDate;
    }

    public int getMemberId()    { return memberId; }
    public String getName()     { return name; }
    public String getPhone()    { return phone; }
    public String getEmail()    { return email; }
    public int getAge()         { return age; }
    public String getGender()   { return gender; }
    public String getAddress()  { return address; }
    public String getJoinDate() { return joinDate; }

    public void setMemberId(int memberId)    { this.memberId = memberId; }
    public void setName(String name)         { this.name = name; }
    public void setPhone(String phone)       { this.phone = phone; }
    public void setEmail(String email)       { this.email = email; }
    public void setAge(int age)              { this.age = age; }
    public void setGender(String gender)     { this.gender = gender; }
    public void setAddress(String address)   { this.address = address; }
    public void setJoinDate(String joinDate) { this.joinDate = joinDate; }

    @Override
    public String toString() { return memberId + " - " + name; }
}
