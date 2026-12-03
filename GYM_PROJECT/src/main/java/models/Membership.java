package models;

public class Membership {
    private int membershipId;
    private int memberId;
    private int planId;
    private String memberName;
    private String planName;
    private String startDate;
    private String endDate;
    private double amountPaid;
    private String paymentDate;
    private String status;

    public Membership(int membershipId, int memberId, int planId,
                      String memberName, String planName,
                      String startDate, String endDate,
                      double amountPaid, String paymentDate, String status) {
        this.membershipId = membershipId;
        this.memberId = memberId;
        this.planId = planId;
        this.memberName = memberName;
        this.planName = planName;
        this.startDate = startDate;
        this.endDate = endDate;
        this.amountPaid = amountPaid;
        this.paymentDate = paymentDate;
        this.status = status;
    }

    public int getMembershipId()  { return membershipId; }
    public int getMemberId()      { return memberId; }
    public int getPlanId()        { return planId; }
    public String getMemberName() { return memberName; }
    public String getPlanName()   { return planName; }
    public String getStartDate()  { return startDate; }
    public String getEndDate()    { return endDate; }
    public double getAmountPaid() { return amountPaid; }
    public String getPaymentDate(){ return paymentDate; }
    public String getStatus()     { return status; }
}
