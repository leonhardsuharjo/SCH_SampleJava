public class CommissionEmployee {
    class Person {
        private final String firstName;
        private final String lastName;
        private final String SSN;
        private final char gender;
        private final BirthInfo Bi;
        private final Address a;//this is a reference type, therefore it is a type of reuse (composition)

        public Person(String firstName, String lastName, String SSN, char gender, BirthInfo bi, Address a){
            this.firstName=firstName;
            this.lastName=lastName;
            this.SSN = SSN;
            if ((gender=='m')| (gender=='f')) this.gender=gender; else this.gender='f';
            this.bi = bi;
            this.a=a;

            
        }
    }

    class BirthInfo {
        private final int day;
        private final int month;
        private final int year;
        private final Address a;

        public BirthInfo(){
            day=1;
            month=1;
            year= 2000;
            a=new Address("unknown");
        }
        public int getDay(){return day;}
            // if duplicated, will be error but not because of overloading or overriding, but due to get function has already existed with previous return type

        public int getMonth(){return month;}
        public int getYear(){return year;}
        public int getA(){return a;}
    }

    class Address {
        private String city;
        private String street;
        private int no;
        private int zip;

        public String getCity(){return city;}
        public void setCity(String name){city=name;}
        public String getStreet(){return street;}
        public void setStreet(String name){street=name;}
        public int getNo(){return no;}

        public void setNo(int no {
            if (no > 0) this.no = no;
        }
    }





}
