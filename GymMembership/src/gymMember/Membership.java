package gymMember;

import java.util.*;
import java.util.stream.Collector;
import java.util.stream.Collectors;

public class Membership {
	
	/*
    Data for managing a gym membership, and methods which staff can
    use to perform any queries or updates.
    */

   public List<Member> members;
   public Map<Member, List<Workout>> workOutMap;
   public Map<Integer, List<Workout>> workoutSessions;

   public Membership() {
       members = new ArrayList<>();
       workOutMap = new HashMap<>();
       workoutSessions = new HashMap<>();
   }

   public void addMember(Member member) {
       members.add(member);
   }

   public void updateMembership(int memberId, MembershipStatus membershipStatus) {
       for (Member member : members) {
           if (member.memberId == memberId) {
               member.membershipStatus = membershipStatus;
               break;
           }
       }
   }

   public MembershipStatistics getMembershipStatistics() {
       int totalMembers = members.size();

       if (totalMembers == 0) {
           return new MembershipStatistics(0, 0, 0.0);
       }

       int totalPaidMembers = 0;

       for (Member member : members) {
           if (member.membershipStatus == MembershipStatus.GOLD ||
               member.membershipStatus == MembershipStatus.SILVER) {
               totalPaidMembers++;
           }
       }

       double conversionRate = (double) (totalPaidMembers * 100) / totalMembers;

       return new MembershipStatistics(totalMembers, totalPaidMembers, conversionRate);
   }
//this below functoin has to be implemented
   public void addWorkout(int memberID, Workout workout) {
//       for (Member member : members) {
//           if (memberID == member.memberId) {
//
//               workOutMap
//                       .computeIfAbsent(member, k -> new ArrayList<>())
//                       .add(workout);
//
//               workoutSessions
//                       .computeIfAbsent(member.memberId, k -> new ArrayList<>())
//                       .add(workout);
//           }
//       }
	   
	for(Member member:members)
	{
		if(member.memberId==memberID)
		{
			workOutMap.computeIfAbsent(member, k-> new ArrayList<Workout>()).add(workout);
			workoutSessions.computeIfAbsent(member.memberId, k-> new ArrayList<Workout>()).add(workout);
			
		}
	}
   }

   public Map<Integer, Double> getAverageWorkoutDurations() {
//       return workOutMap.entrySet()
//               .stream()
//               .collect(Collectors.toMap(
//                       entry -> entry.getKey().memberId,
//                       entry -> entry.getValue()
//                               .stream()
//                               .mapToDouble(Workout::getDuration)
//                               .average()
//                               .orElse(0.0)
//               ));
	   Map<Integer, Double> result= new HashMap<Integer, Double>();
	   for(Map.Entry<Member, List<Workout>> entry: workOutMap.entrySet())
	   {
		   result.put(entry.getKey().memberId, entry.getValue().stream().mapToInt(Workout::getDuration).average().orElse(0.0));
	   }
	   return result;
   }

   public Map<Integer, Integer> getDuePayments() {

//       Map<Integer, Integer> result = new HashMap<>();
//
//       for (int memberId : workoutSessions.keySet()) {
//
//           Member member = null;
//
//           for (Member m : members) {
//               if (m.memberId == memberId) {
//                   member = m;
//                   break;
//               }
//           }
//
//           if (member == null) continue;
//
//           List<Workout> workouts = workoutSessions.get(memberId);
//           workouts.sort(Comparator.comparingInt(Workout::getId));
//
//           int freeLimit;
//           int hourlyRate;
//
//           switch (member.membershipStatus) {
//               case BRONZE:
//                   freeLimit = 1;
//                   hourlyRate = 10;
//                   break;
//               case SILVER:
//                   freeLimit = 3;
//                   hourlyRate = 8;
//                   break;
//               case GOLD:
//                   freeLimit = 5;
//                   hourlyRate = 6;
//                   break;
//               default:
//                   continue;
//           }
//
//           int cost = 0;
//
//           for (int i = 0; i < workouts.size(); i++) {
//               if (i < freeLimit) continue;
//
//               int minutes = workouts.get(i).getDuration();
//               int hours = (int) Math.ceil(minutes / 60.0);
//               cost += hours * hourlyRate;
//           }
//
//           result.put(memberId, cost);
//       }
//
//       return result;
	   Map<Integer, Integer> result= new HashMap<Integer, Integer>();
	   for(Member member:members)
	   {
		   List<Workout> listofWorkouts_memberid= workoutSessions.get(member.memberId);
		   if(listofWorkouts_memberid==null)
		   {
			   continue;
		   }
		   int freesessions=0;
		   int hourlyrate=0;
		  if( member.membershipStatus== MembershipStatus.BRONZE)
		  {
			  freesessions=1;
			  hourlyrate=10;
		  }
		  
		  else if(member.membershipStatus== MembershipStatus.SILVER)
		  {
			  
		  freesessions=3;
		  hourlyrate=8;
		  }
		  else if(member.membershipStatus== MembershipStatus.GOLD)
		  {
			  
		  freesessions=5;
		  hourlyrate=6;
		  }
		  int sum=0;
		  for(int i=0;i<listofWorkouts_memberid.size();i++)
		  {
			  if(i+1<=freesessions)
			  {
				  continue;
			  }
			  int workout_mins=listofWorkouts_memberid.get(i).getDuration();
			  int hours = (int)Math.ceil(workout_mins / 60.0);
			  sum+=(hours*hourlyrate);
		  }
		  result.put(member.memberId, sum);
		  
	   }
	   return result;
   }

}
