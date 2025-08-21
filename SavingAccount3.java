public class SavingAccount3 {
    public String name;
    public double balance;
    public double interestRate  = 0.02;

    public void displayCustomer(){
        System.out.println("nasabah : " + name);
        System.out.println("saldo : " + balance);
        System.out.println("bunga :" + interestRate);
    }
    public void deposit(int x){
        if (x <= 0) {
            System.out.println("peringatan : setoran harus lebih dari 0.");
            return;
        }
        balance  += x;
        System.out.println("menabung ; "+x+" | "+"saldo terkini; "+balance);
    }
    public void withdraw(double y){
        if ( y < 0) {
            System.out.println("peringatan : nominal penarikan tidak boleh nol atau negatif.");
            return;
        }
        if (y > balance){
            System.out.println("penarikan gagal! saldo tidak cukup");
            return;
        }
        balance -= y;
        System.out.println("penarikan : -" + y + " | saldo terkini : " + balance);
    }
    // hitung bunga bulanan (dari bunga taahunan dibagi 12)
    public double calcInterest(){
        double bunga = balance * interestRate / 12;
        balance +=  bunga; 
     //  langsung masuk ke saldo
     return bunga;
    }

    }



    