class Date{
    private int year;
    private int month;
    private int day;
    
    public static void main(String[] args){
        Date birthday = new Date(2008, 9, 7);
    }
    
    public Date(){
        year = 2000;
        month = 1;
        day = 1;
    }
    
    public Date(int year, int month, int day){
        this.year = year;
        this.month = month;
        this.day = day;
    }
}