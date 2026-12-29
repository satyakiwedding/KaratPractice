package gymMember;

public class Solution {

	 public static void main(String[] args) {

	        Membership membership = new Membership();

	        Member m1 = new Member(1, "John", MembershipStatus.BRONZE);
	        Member m2 = new Member(2, "Alice", MembershipStatus.SILVER);

	        membership.addMember(m1);
	        membership.addMember(m2);

	        membership.addWorkout(1, new Workout(1, 0, 60));
	        membership.addWorkout(1, new Workout(2, 60, 120));
	        membership.addWorkout(2, new Workout(3, 0, 90));

	        System.out.println(membership.getMembershipStatistics().conversionRate);
	        System.out.println(membership.getAverageWorkoutDurations());
	        System.out.println(membership.getDuePayments());
	    }
	
}
