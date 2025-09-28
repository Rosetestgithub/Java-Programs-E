package Programs;

public class WeekDays{
String[] week={"sun","mon","tue","wed","thur","fri","sat"};
String[] month=new String[12];
public void assignData(){
month[0]="jan";
month[1]="feb";
month[2]="mar";
month[3]="april";
month[4]="may";
month[5]="june";
month[6]="july";
month[7]="aug";
month[8]="sep";
month[9]="oct";
month[10]="nov";
month[11]="dec";
}

public void displayWeek(){
for(int i=0; i<week.length; i++){
System.out.println(week[i]);
}
}

public void displayMonth(){
for(int i=0; i<month.length; i++){
System.out.println(month[i]);
}
}

public static void main(String[] args){
WeekDays days=new WeekDays();
days.assignData();
System.out.println("Days of the week");
days.displayWeek();
System.out.println("Months of the year");
days.displayMonth();
}
}