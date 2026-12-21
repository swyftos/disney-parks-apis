package com.threatmetrix.TrustDefender;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes6.dex */
public class Profile {

    public interface Handle {
        void cancel();

        String getSessionID();
    }

    public class Result {

        /* JADX INFO: renamed from: b0442044204420442т0442, reason: contains not printable characters */
        public static int f956b04420442044204420442 = 0;

        /* JADX INFO: renamed from: b0442т04420442т0442, reason: contains not printable characters */
        public static int f957b0442044204420442 = 1;

        /* JADX INFO: renamed from: bт044204420442т0442, reason: contains not printable characters */
        public static int f958b0442044204420442 = 2;

        /* JADX INFO: renamed from: bтт04420442т0442, reason: contains not printable characters */
        public static int f959b044204420442 = 72;

        /* JADX INFO: renamed from: b0442тт0442т0442, reason: contains not printable characters */
        private final String f961b044204420442;

        /* JADX INFO: renamed from: bт0442т0442т0442, reason: contains not printable characters */
        private final THMStatusCode f962b044204420442;

        public Result(String str, THMStatusCode tHMStatusCode) {
            this.f961b044204420442 = str;
            this.f962b044204420442 = tHMStatusCode;
        }

        /* JADX INFO: renamed from: b041FП041F041F041FП, reason: contains not printable characters */
        public static int m1107b041F041F041F041F() {
            return 70;
        }

        public String getSessionID() {
            int i = f959b044204420442;
            int i2 = f957b0442044204420442;
            if (((i + i2) * i) % f958b0442044204420442 != f956b04420442044204420442) {
                f959b044204420442 = m1107b041F041F041F041F();
                f956b04420442044204420442 = m1107b041F041F041F041F();
            }
            if ((i * (i2 + i)) % f958b0442044204420442 != 0) {
                f959b044204420442 = 9;
                f957b0442044204420442 = 21;
            }
            return this.f961b044204420442;
        }

        public THMStatusCode getStatus() {
            THMStatusCode tHMStatusCode = this.f962b044204420442;
            int i = f959b044204420442;
            int i2 = f957b0442044204420442;
            int i3 = f958b0442044204420442;
            if (((i + i2) * i) % i3 != 0) {
                if (((i2 + i) * i) % i3 != f956b04420442044204420442) {
                    f959b044204420442 = 23;
                    f956b04420442044204420442 = m1107b041F041F041F041F();
                }
                f959b044204420442 = m1107b041F041F041F041F();
                f956b04420442044204420442 = m1107b041F041F041F041F();
            }
            return tHMStatusCode;
        }
    }
}
