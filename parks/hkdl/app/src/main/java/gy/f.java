package gy;

/* JADX INFO: loaded from: hkdl-dex\classes8.dex */
public final class f {
    private final String addressLine1;
    private final String addressLine2;
    private final String city;
    private final String country;
    private final String dayPhone;
    private final String firstName;
    private final String lastName;
    private final String middleName;
    private final String province;
    private final String state;
    private final String zip;

    public static class a {
        private String addressLine1;
        private String addressLine2;
        private String city;
        private String country;
        private String dayPhone;
        private String firstName;
        private String lastName;
        private String middleName;
        private String province;
        private String state;
        private String zip;

        public f a() {
            return new f(this.firstName, this.middleName, this.lastName, this.addressLine1, this.addressLine2, this.city, this.country, this.province, this.state, this.zip, this.dayPhone);
        }

        public a b(String str) {
            this.addressLine1 = str;
            return this;
        }

        public a c(String str) {
            this.addressLine2 = str;
            return this;
        }

        public a d(String str) {
            this.city = str;
            return this;
        }

        public a e(String str) {
            this.country = str;
            return this;
        }

        public a f(String str) {
            this.dayPhone = str;
            return this;
        }

        public a g(String str) {
            this.firstName = str;
            return this;
        }

        public a h(String str) {
            this.lastName = str;
            return this;
        }

        public a i(String str) {
            this.middleName = str;
            return this;
        }

        public a j(String str) {
            this.state = str;
            return this;
        }

        public a k(String str) {
            this.zip = str;
            return this;
        }
    }

    private f(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10, String str11) {
        this.firstName = str;
        this.middleName = str2;
        this.lastName = str3;
        this.addressLine1 = str4;
        this.addressLine2 = str5;
        this.city = str6;
        this.country = str7;
        this.province = str8;
        this.state = str9;
        this.zip = str10;
        this.dayPhone = str11;
    }
}
