public class SavingAccoun3 {
    public  String name;

    public double balance, rate;

    public int term, monthsRmaining;

    public void setTermAndRate(int t) {
       

        if (t>=0 && t<12) {
            this.rate = 0.005; 
        } else if (t>=12 && t<24) {
            this.rate = 0.010; 
        } else if (t>=24 && t<36) {
            this.rate = 0.015; 
        } else if (t>=36 && t<48) {
            this.rate = 0.020;
        } else if  (t>=48 && t<60)
            this.rate = 0.25;
          else{
            System.out.println("Invalid Term ");
            t = 0;
        }
        term = t;
        monthsRmaining = t;
    }
    public void earnInterest(){
        if(monthsRmaining > 0){
            balance += balance * rate  / 12;
            monthsRmaining--;
            System.out.println("balance: $" + balance);
            System.out.println("rate" + rate);
            System.out.println("Months Remaining"+ monthsRmaining);
        }
        else{
            System.out.println("Bond Matured");
        }
    }
}
