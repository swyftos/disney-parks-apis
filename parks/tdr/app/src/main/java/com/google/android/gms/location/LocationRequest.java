package com.google.android.gms.location;

import B4.q;
import Q4.D;
import Q4.y;
import Q4.z;
import android.os.Parcel;
import android.os.Parcelable;
import android.os.SystemClock;
import android.os.WorkSource;
import com.google.android.gms.common.internal.C0818l;
import com.google.android.gms.common.internal.C0819m;
import com.google.android.gms.common.internal.ReflectedParcelable;
import com.google.android.gms.internal.identity.ClientIdentity;
import com.google.android.gms.internal.identity.M;
import org.checkerframework.dataflow.qual.Pure;

/* JADX INFO: compiled from: com.google.android.gms:play-services-location@@21.2.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public final class LocationRequest extends p074y4.a implements ReflectedParcelable {
    public static final Parcelable.Creator<LocationRequest> CREATOR = new b();
    private int a;
    private long b;
    private long c;
    private long d;
    private long e;
    private int f;
    private float g;
    private boolean h;
    private long i;
    private final int j;
    private final int k;
    private final boolean l;
    private final WorkSource m;
    private final ClientIdentity n;

    @Deprecated
    public LocationRequest() {
        this(102, 3600000L, 600000L, 0L, Long.MAX_VALUE, Long.MAX_VALUE, Integer.MAX_VALUE, 0.0f, true, 3600000L, 0, 0, false, new WorkSource(), null);
    }

    @Deprecated
    public static LocationRequest h() {
        return new LocationRequest(102, 3600000L, 600000L, 0L, Long.MAX_VALUE, Long.MAX_VALUE, Integer.MAX_VALUE, 0.0f, true, 3600000L, 0, 0, false, new WorkSource(), null);
    }

    private static String q0(long j) {
        return j == Long.MAX_VALUE ? "∞" : M.b(j);
    }

    @Pure
    public long X() {
        return this.e;
    }

    @Pure
    public int Y() {
        return this.j;
    }

    @Pure
    public long Z() {
        return this.b;
    }

    @Pure
    public long a0() {
        return this.i;
    }

    @Pure
    public long b0() {
        return this.d;
    }

    @Pure
    public int c0() {
        return this.f;
    }

    @Pure
    public float d0() {
        return this.g;
    }

    @Pure
    public long e0() {
        return this.c;
    }

    public boolean equals(Object obj) {
        if (obj instanceof LocationRequest) {
            LocationRequest locationRequest = (LocationRequest) obj;
            if (this.a == locationRequest.a && ((h0() || this.b == locationRequest.b) && this.c == locationRequest.c && g0() == locationRequest.g0() && ((!g0() || this.d == locationRequest.d) && this.e == locationRequest.e && this.f == locationRequest.f && this.g == locationRequest.g && this.h == locationRequest.h && this.j == locationRequest.j && this.k == locationRequest.k && this.l == locationRequest.l && this.m.equals(locationRequest.m) && C0818l.a(this.n, locationRequest.n)))) {
                return true;
            }
        }
        return false;
    }

    @Pure
    public int f0() {
        return this.a;
    }

    @Pure
    public boolean g0() {
        long j = this.d;
        return j > 0 && (j >> 1) >= this.b;
    }

    @Pure
    public boolean h0() {
        return this.a == 105;
    }

    public int hashCode() {
        return C0818l.b(Integer.valueOf(this.a), Long.valueOf(this.b), Long.valueOf(this.c), this.m);
    }

    public boolean i0() {
        return this.h;
    }

    @Deprecated
    public LocationRequest j0(long j) {
        C0819m.c(j >= 0, "illegal fastest interval: %d", Long.valueOf(j));
        this.c = j;
        return this;
    }

    @Deprecated
    public LocationRequest k0(long j) {
        C0819m.b(j >= 0, "intervalMillis must be greater than or equal to 0");
        long j2 = this.c;
        long j3 = this.b;
        if (j2 == j3 / 6) {
            this.c = j / 6;
        }
        if (this.i == j3) {
            this.i = j;
        }
        this.b = j;
        return this;
    }

    @Deprecated
    public LocationRequest l0(int i) {
        y.a(i);
        this.a = i;
        return this;
    }

    @Pure
    public final int m0() {
        return this.k;
    }

    @Pure
    public final boolean n0() {
        return this.l;
    }

    @Pure
    public final WorkSource o0() {
        return this.m;
    }

    @Pure
    public final ClientIdentity p0() {
        return this.n;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("Request[");
        if (h0()) {
            sb.append(y.b(this.a));
            if (this.d > 0) {
                sb.append("/");
                M.c(this.d, sb);
            }
        } else {
            sb.append("@");
            if (g0()) {
                M.c(this.b, sb);
                sb.append("/");
                M.c(this.d, sb);
            } else {
                M.c(this.b, sb);
            }
            sb.append(" ");
            sb.append(y.b(this.a));
        }
        if (h0() || this.c != this.b) {
            sb.append(", minUpdateInterval=");
            sb.append(q0(this.c));
        }
        if (this.g > 0.0d) {
            sb.append(", minUpdateDistance=");
            sb.append(this.g);
        }
        if (!h0() ? this.i != this.b : this.i != Long.MAX_VALUE) {
            sb.append(", maxUpdateAge=");
            sb.append(q0(this.i));
        }
        if (this.e != Long.MAX_VALUE) {
            sb.append(", duration=");
            M.c(this.e, sb);
        }
        if (this.f != Integer.MAX_VALUE) {
            sb.append(", maxUpdates=");
            sb.append(this.f);
        }
        if (this.k != 0) {
            sb.append(", ");
            sb.append(z.b(this.k));
        }
        if (this.j != 0) {
            sb.append(", ");
            sb.append(D.b(this.j));
        }
        if (this.h) {
            sb.append(", waitForAccurateLocation");
        }
        if (this.l) {
            sb.append(", bypass");
        }
        if (!q.d(this.m)) {
            sb.append(", ");
            sb.append(this.m);
        }
        if (this.n != null) {
            sb.append(", impersonation=");
            sb.append(this.n);
        }
        sb.append(']');
        return sb.toString();
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        int iA = p074y4.b.a(parcel);
        p074y4.b.n(parcel, 1, f0());
        p074y4.b.q(parcel, 2, Z());
        p074y4.b.q(parcel, 3, e0());
        p074y4.b.n(parcel, 6, c0());
        p074y4.b.j(parcel, 7, d0());
        p074y4.b.q(parcel, 8, b0());
        p074y4.b.c(parcel, 9, i0());
        p074y4.b.q(parcel, 10, X());
        p074y4.b.q(parcel, 11, a0());
        p074y4.b.n(parcel, 12, Y());
        p074y4.b.n(parcel, 13, this.k);
        p074y4.b.c(parcel, 15, this.l);
        p074y4.b.s(parcel, 16, this.m, i, false);
        p074y4.b.s(parcel, 17, this.n, i, false);
        p074y4.b.b(parcel, iA);
    }

    /* JADX INFO: compiled from: com.google.android.gms:play-services-location@@21.2.0 */
    public static final class a {
        private int a;
        private long b;
        private long c;
        private long d;
        private long e;
        private int f;
        private float g;
        private boolean h;
        private long i;
        private int j;
        private int k;
        private boolean l;
        private WorkSource m;
        private ClientIdentity n;

        public a(int i, long j) {
            this(j);
            j(i);
        }

        public LocationRequest a() {
            int i = this.a;
            long j = this.b;
            long jMin = this.c;
            if (jMin == -1) {
                jMin = j;
            } else if (i != 105) {
                jMin = Math.min(jMin, j);
            }
            long jMax = Math.max(this.d, this.b);
            long j2 = jMin;
            long j3 = this.e;
            int i2 = this.f;
            float f = this.g;
            boolean z = this.h;
            long j4 = this.i;
            if (j4 == -1) {
                j4 = this.b;
            }
            return new LocationRequest(i, j, j2, jMax, Long.MAX_VALUE, j3, i2, f, z, j4, this.j, this.k, this.l, new WorkSource(this.m), this.n);
        }

        public a b(long j) {
            C0819m.b(j > 0, "durationMillis must be greater than 0");
            this.e = j;
            return this;
        }

        public a c(int i) {
            D.a(i);
            this.j = i;
            return this;
        }

        public a d(long j) {
            C0819m.b(j >= 0, "intervalMillis must be greater than or equal to 0");
            this.b = j;
            return this;
        }

        public a e(long j) {
            boolean z = true;
            if (j != -1 && j < 0) {
                z = false;
            }
            C0819m.b(z, "maxUpdateAgeMillis must be greater than or equal to 0, or IMPLICIT_MAX_UPDATE_AGE");
            this.i = j;
            return this;
        }

        public a f(long j) {
            C0819m.b(j >= 0, "maxUpdateDelayMillis must be greater than or equal to 0");
            this.d = j;
            return this;
        }

        public a g(int i) {
            C0819m.b(i > 0, "maxUpdates must be greater than 0");
            this.f = i;
            return this;
        }

        public a h(float f) {
            C0819m.b(f >= 0.0f, "minUpdateDistanceMeters must be greater than or equal to 0");
            this.g = f;
            return this;
        }

        public a i(long j) {
            boolean z = true;
            if (j != -1 && j < 0) {
                z = false;
            }
            C0819m.b(z, "minUpdateIntervalMillis must be greater than or equal to 0, or IMPLICIT_MIN_UPDATE_INTERVAL");
            this.c = j;
            return this;
        }

        public a j(int i) {
            y.a(i);
            this.a = i;
            return this;
        }

        public a k(boolean z) {
            this.h = z;
            return this;
        }

        public final a l(int i) {
            z.a(i);
            this.k = i;
            return this;
        }

        public final a m(boolean z) {
            this.l = z;
            return this;
        }

        public final a n(WorkSource workSource) {
            this.m = workSource;
            return this;
        }

        public a(long j) {
            this.a = 102;
            this.c = -1L;
            this.d = 0L;
            this.e = Long.MAX_VALUE;
            this.f = Integer.MAX_VALUE;
            this.g = 0.0f;
            this.h = true;
            this.i = -1L;
            this.j = 0;
            this.k = 0;
            this.l = false;
            this.m = null;
            this.n = null;
            d(j);
        }

        public a(LocationRequest locationRequest) {
            this(locationRequest.f0(), locationRequest.Z());
            i(locationRequest.e0());
            f(locationRequest.b0());
            b(locationRequest.X());
            g(locationRequest.c0());
            h(locationRequest.d0());
            k(locationRequest.i0());
            e(locationRequest.a0());
            c(locationRequest.Y());
            int iM0 = locationRequest.m0();
            z.a(iM0);
            this.k = iM0;
            this.l = locationRequest.n0();
            this.m = locationRequest.o0();
            ClientIdentity clientIdentityP0 = locationRequest.p0();
            boolean z = true;
            if (clientIdentityP0 != null && clientIdentityP0.h()) {
                z = false;
            }
            C0819m.a(z);
            this.n = clientIdentityP0;
        }
    }

    LocationRequest(int i, long j, long j2, long j3, long j4, long j9, int i2, float f, boolean z, long j10, int i3, int i4, boolean z2, WorkSource workSource, ClientIdentity clientIdentity) {
        this.a = i;
        if (i == 105) {
            this.b = Long.MAX_VALUE;
        } else {
            this.b = j;
        }
        this.c = j2;
        this.d = j3;
        this.e = j4 == Long.MAX_VALUE ? j9 : Math.min(Math.max(1L, j4 - SystemClock.elapsedRealtime()), j9);
        this.f = i2;
        this.g = f;
        this.h = z;
        this.i = j10 != -1 ? j10 : j;
        this.j = i3;
        this.k = i4;
        this.l = z2;
        this.m = workSource;
        this.n = clientIdentity;
    }
}
