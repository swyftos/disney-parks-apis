package P4;

import com.google.android.gms.common.internal.C2608m;
import com.google.android.gms.internal.identity.I;

/* JADX INFO: compiled from: com.google.android.gms:play-services-location@@21.2.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public interface e {

    /* JADX INFO: compiled from: com.google.android.gms:play-services-location@@21.2.0 */
    public static final class a {

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private double f9745e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private double f9746f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private float f9747g;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private String f9741a = null;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private int f9742b = 3;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private long f9743c = -1;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private short f9744d = -1;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private int f9748h = 0;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private int f9749i = -1;

        public e a() {
            if (this.f9741a == null) {
                throw new IllegalArgumentException("Request ID not set.");
            }
            int i10 = this.f9742b;
            if (i10 == 0) {
                throw new IllegalArgumentException("Transitions types not set.");
            }
            if ((i10 & 4) != 0 && this.f9749i < 0) {
                throw new IllegalArgumentException("Non-negative loitering delay needs to be set when transition types include GEOFENCE_TRANSITION_DWELL.");
            }
            if (this.f9743c == Long.MIN_VALUE) {
                throw new IllegalArgumentException("Expiration not set.");
            }
            if (this.f9744d == -1) {
                throw new IllegalArgumentException("Geofence region not set.");
            }
            if (this.f9748h >= 0) {
                return new I(this.f9741a, this.f9742b, (short) 1, this.f9745e, this.f9746f, this.f9747g, this.f9743c, this.f9748h, this.f9749i);
            }
            throw new IllegalArgumentException("Notification responsiveness should be nonnegative.");
        }

        public a b(double d10, double d11, float f10) {
            boolean z10 = d10 >= -90.0d && d10 <= 90.0d;
            StringBuilder sb2 = new StringBuilder(String.valueOf(d10).length() + 18);
            sb2.append("Invalid latitude: ");
            sb2.append(d10);
            C2608m.b(z10, sb2.toString());
            boolean z11 = d11 >= -180.0d && d11 <= 180.0d;
            StringBuilder sb3 = new StringBuilder(String.valueOf(d11).length() + 19);
            sb3.append("Invalid longitude: ");
            sb3.append(d11);
            C2608m.b(z11, sb3.toString());
            boolean z12 = f10 > 0.0f;
            StringBuilder sb4 = new StringBuilder(String.valueOf(f10).length() + 16);
            sb4.append("Invalid radius: ");
            sb4.append(f10);
            C2608m.b(z12, sb4.toString());
            this.f9744d = (short) 1;
            this.f9745e = d10;
            this.f9746f = d11;
            this.f9747g = f10;
            return this;
        }

        public a c(long j10) {
            if (j10 < 0) {
                this.f9743c = -1L;
                return this;
            }
            this.f9743c = A4.g.d().c() + j10;
            return this;
        }

        public a d(int i10) {
            this.f9748h = i10;
            return this;
        }

        public a e(String str) {
            this.f9741a = (String) C2608m.m(str, "Request ID can't be set to null");
            return this;
        }

        public a f(int i10) {
            this.f9742b = i10;
            return this;
        }
    }

    String d();
}
