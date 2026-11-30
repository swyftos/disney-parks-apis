package com.threatmetrix.TrustDefender;

/* JADX INFO: loaded from: classes6.dex */
public class Profile {

    public interface Handle {
        void cancel();

        String getSessionID();
    }

    public class Result {

        /* JADX INFO: renamed from: b0442044204420442т0442, reason: contains not printable characters */
        public static int f997b04420442044204420442 = 0;

        /* JADX INFO: renamed from: b0442т04420442т0442, reason: contains not printable characters */
        public static int f998b0442044204420442 = 1;

        /* JADX INFO: renamed from: bт044204420442т0442, reason: contains not printable characters */
        public static int f999b0442044204420442 = 2;

        /* JADX INFO: renamed from: bтт04420442т0442, reason: contains not printable characters */
        public static int f1000b044204420442 = 72;

        /* JADX INFO: renamed from: b0442тт0442т0442, reason: contains not printable characters */
        private final String f1002b044204420442;

        /* JADX INFO: renamed from: bт0442т0442т0442, reason: contains not printable characters */
        private final THMStatusCode f1003b044204420442;

        public Result(String str, THMStatusCode tHMStatusCode) {
            this.f1002b044204420442 = str;
            this.f1003b044204420442 = tHMStatusCode;
        }

        /* JADX INFO: renamed from: b041FП041F041F041FП, reason: contains not printable characters */
        public static int m5948b041F041F041F041F() {
            return 70;
        }

        public String getSessionID() {
            int i = f1000b044204420442;
            int i2 = f998b0442044204420442;
            if (((i + i2) * i) % f999b0442044204420442 != f997b04420442044204420442) {
                f1000b044204420442 = m5948b041F041F041F041F();
                f997b04420442044204420442 = m5948b041F041F041F041F();
            }
            if ((i * (i2 + i)) % f999b0442044204420442 != 0) {
                f1000b044204420442 = 9;
                f998b0442044204420442 = 21;
            }
            return this.f1002b044204420442;
        }

        public THMStatusCode getStatus() {
            THMStatusCode tHMStatusCode = this.f1003b044204420442;
            int i = f1000b044204420442;
            int i2 = f998b0442044204420442;
            int i3 = f999b0442044204420442;
            if (((i + i2) * i) % i3 != 0) {
                if (((i2 + i) * i) % i3 != f997b04420442044204420442) {
                    f1000b044204420442 = 23;
                    f997b04420442044204420442 = m5948b041F041F041F041F();
                }
                f1000b044204420442 = m5948b041F041F041F041F();
                f997b04420442044204420442 = m5948b041F041F041F041F();
            }
            return tHMStatusCode;
        }
    }
}
