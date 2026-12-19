// Online Java Compiler (Editor)
// Write and run Java online using this editor.
// Highest:h Lowest:l Pass:p Fail:f Grade:g
class Main {
    public static String atios(int[] marks){
         int Highest=marks[0];
         int Lowest=marks[0];
        int sum=0;
        char Grade='A';
        int passCount=0;
        int failCount=0;
        int n=marks.length;
        for(int i=0;i<marks.length;i++){
            if(marks[i]>Highest){
                Highest=marks[i];
            }
            else if(marks[i]<Lowest){
                Lowest=marks[i];
            }
            else if(marks[i]>=33){
                passCount++;
            }
            else if(marks[i]<33){
                failCount++;
            }
             sum+=marks[i];
        }
        int avg=sum/marks.length;
        if (avg >= 75) {
    // Distinction
} else if (avg >= 70 && avg < 75) {
    Grade ='A';
} else if (avg >= 60 && avg <= 69) {
     Grade ='B';
} else if (avg >= 33 && avg <= 59) {
     Grade= 'C';
} else {
    Grade='F';
}

        String res="Highest:"+Highest+" "+"Lowest:"+Lowest+" "+"Pass:"+ passCount +" "+"Fail:"+failCount+" "+"Grade:"+Grade;
        return res;
            
    }
    public static void main(String[] args) {
         int[] marks={40,32,23,96,78,69};
        System.out.print(atios(marks));
    }
}
