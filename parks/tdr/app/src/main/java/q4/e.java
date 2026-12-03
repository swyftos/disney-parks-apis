package Q4;

import com.google.android.gms.common.internal.C0819m;
import com.google.android.gms.internal.identity.I;

/* JADX INFO: compiled from: com.google.android.gms:play-services-location@@21.2.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public interface e {

    /* JADX INFO: compiled from: com.google.android.gms:play-services-location@@21.2.0 */
    public static final class a {
        private double e;
        private double f;
        private float g;
        private String a = null;
        private int b = 3;
        private long c = -1;
        private short d = -1;
        private int h = 0;
        private int i = -1;

        public e a() {
            if (this.a == null) {
                throw new IllegalArgumentException("Request ID not set.");
            }
            int i = this.b;
            if (i == 0) {
                throw new IllegalArgumentException("Transitions types not set.");
            }
            if ((i & 4) != 0 && this.i < 0) {
                throw new IllegalArgumentException("Non-negative loitering delay needs to be set when transition types include GEOFENCE_TRANSITION_DWELL.");
            }
            if (this.c == Long.MIN_VALUE) {
                throw new IllegalArgumentException("Expiration not set.");
            }
            if (this.d == -1) {
                throw new IllegalArgumentException("Geofence region not set.");
            }
            if (this.h >= 0) {
                return new I(this.a, this.b, (short) 1, this.e, this.f, this.g, this.c, this.h, this.i);
            }
            throw new IllegalArgumentException("Notification responsiveness should be nonnegative.");
        }

        public a b(double d, double d2, float f) {
            boolean z = d >= -90.0d && d <= 90.0d;
            StringBuilder sb = new StringBuilder(String.valueOf(d).length() + 18);
            sb.append("Invalid latitude: ");
            sb.append(d);
            C0819m.b(z, sb.toString());
            boolean z2 = d2 >= -180.0d && d2 <= 180.0d;
            StringBuilder sb2 = new StringBuilder(String.valueOf(d2).length() + 19);
            sb2.append("Invalid longitude: ");
            sb2.append(d2);
            C0819m.b(z2, sb2.toString());
            boolean z3 = f > 0.0f;
            StringBuilder sb3 = new StringBuilder(String.valueOf(f).length() + 16);
            sb3.append("Invalid radius: ");
            sb3.append(f);
            C0819m.b(z3, sb3.toString());
            this.d = (short) 1;
            this.e = d;
            this.f = d2;
            this.g = f;
            return this;
        }

        public a c(long j) {
            if (j < 0) {
                this.c = -1L;
                return this;
            }
            this.c = B4.h.d().c() + j;
            return this;
        }

        public a d(int i) {
            this.h = i;
            return this;
        }

        public a e(String str) {
            this.a = (String) C0819m.m(str, "Request ID can't be set to null");
            return this;
        }

        public a f(int i) {
            this.b = i;
            return this;
        }
    }

    String d();
}
