package com.google.android.gms.location;

import A4.p;
import P4.D;
import P4.y;
import P4.z;
import android.os.Parcel;
import android.os.Parcelable;
import android.os.SystemClock;
import android.os.WorkSource;
import com.google.android.gms.common.internal.C2607l;
import com.google.android.gms.common.internal.C2608m;
import com.google.android.gms.common.internal.ReflectedParcelable;
import com.google.android.gms.internal.identity.ClientIdentity;
import com.google.android.gms.internal.identity.M;
import org.checkerframework.dataflow.qual.Pure;

/* JADX INFO: compiled from: com.google.android.gms:play-services-location@@21.2.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public final class LocationRequest extends p305x4.a implements ReflectedParcelable {
    public static final Parcelable.Creator<LocationRequest> CREATOR = new b();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f29301a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private long f29302b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private long f29303c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private long f29304d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private long f29305e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f29306f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private float f29307g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private boolean f29308h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private long f29309i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final int f29310j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final int f29311k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final boolean f29312l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private final WorkSource f29313m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private final ClientIdentity f29314n;

    @Deprecated
    public LocationRequest() {
        this(102, 3600000L, 600000L, 0L, Long.MAX_VALUE, Long.MAX_VALUE, Integer.MAX_VALUE, 0.0f, true, 3600000L, 0, 0, false, new WorkSource(), null);
    }

    @Deprecated
    public static LocationRequest h() {
        return new LocationRequest(102, 3600000L, 600000L, 0L, Long.MAX_VALUE, Long.MAX_VALUE, Integer.MAX_VALUE, 0.0f, true, 3600000L, 0, 0, false, new WorkSource(), null);
    }

    private static String q0(long j10) {
        return j10 == Long.MAX_VALUE ? "∞" : M.b(j10);
    }

    @Pure
    public long X() {
        return this.f29305e;
    }

    @Pure
    public int Y() {
        return this.f29310j;
    }

    @Pure
    public long Z() {
        return this.f29302b;
    }

    @Pure
    public long a0() {
        return this.f29309i;
    }

    @Pure
    public long b0() {
        return this.f29304d;
    }

    @Pure
    public int c0() {
        return this.f29306f;
    }

    @Pure
    public float d0() {
        return this.f29307g;
    }

    @Pure
    public long e0() {
        return this.f29303c;
    }

    public boolean equals(Object obj) {
        if (obj instanceof LocationRequest) {
            LocationRequest locationRequest = (LocationRequest) obj;
            if (this.f29301a == locationRequest.f29301a && ((h0() || this.f29302b == locationRequest.f29302b) && this.f29303c == locationRequest.f29303c && g0() == locationRequest.g0() && ((!g0() || this.f29304d == locationRequest.f29304d) && this.f29305e == locationRequest.f29305e && this.f29306f == locationRequest.f29306f && this.f29307g == locationRequest.f29307g && this.f29308h == locationRequest.f29308h && this.f29310j == locationRequest.f29310j && this.f29311k == locationRequest.f29311k && this.f29312l == locationRequest.f29312l && this.f29313m.equals(locationRequest.f29313m) && C2607l.a(this.f29314n, locationRequest.f29314n)))) {
                return true;
            }
        }
        return false;
    }

    @Pure
    public int f0() {
        return this.f29301a;
    }

    @Pure
    public boolean g0() {
        long j10 = this.f29304d;
        return j10 > 0 && (j10 >> 1) >= this.f29302b;
    }

    @Pure
    public boolean h0() {
        return this.f29301a == 105;
    }

    public int hashCode() {
        return C2607l.b(Integer.valueOf(this.f29301a), Long.valueOf(this.f29302b), Long.valueOf(this.f29303c), this.f29313m);
    }

    public boolean i0() {
        return this.f29308h;
    }

    @Deprecated
    public LocationRequest j0(long j10) {
        C2608m.c(j10 >= 0, "illegal fastest interval: %d", Long.valueOf(j10));
        this.f29303c = j10;
        return this;
    }

    @Deprecated
    public LocationRequest k0(long j10) {
        C2608m.b(j10 >= 0, "intervalMillis must be greater than or equal to 0");
        long j11 = this.f29303c;
        long j12 = this.f29302b;
        if (j11 == j12 / 6) {
            this.f29303c = j10 / 6;
        }
        if (this.f29309i == j12) {
            this.f29309i = j10;
        }
        this.f29302b = j10;
        return this;
    }

    @Deprecated
    public LocationRequest l0(int i10) {
        y.a(i10);
        this.f29301a = i10;
        return this;
    }

    @Pure
    public final int m0() {
        return this.f29311k;
    }

    @Pure
    public final boolean n0() {
        return this.f29312l;
    }

    @Pure
    public final WorkSource o0() {
        return this.f29313m;
    }

    @Pure
    public final ClientIdentity p0() {
        return this.f29314n;
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder();
        sb2.append("Request[");
        if (h0()) {
            sb2.append(y.b(this.f29301a));
            if (this.f29304d > 0) {
                sb2.append("/");
                M.c(this.f29304d, sb2);
            }
        } else {
            sb2.append("@");
            if (g0()) {
                M.c(this.f29302b, sb2);
                sb2.append("/");
                M.c(this.f29304d, sb2);
            } else {
                M.c(this.f29302b, sb2);
            }
            sb2.append(" ");
            sb2.append(y.b(this.f29301a));
        }
        if (h0() || this.f29303c != this.f29302b) {
            sb2.append(", minUpdateInterval=");
            sb2.append(q0(this.f29303c));
        }
        if (this.f29307g > 0.0d) {
            sb2.append(", minUpdateDistance=");
            sb2.append(this.f29307g);
        }
        if (!h0() ? this.f29309i != this.f29302b : this.f29309i != Long.MAX_VALUE) {
            sb2.append(", maxUpdateAge=");
            sb2.append(q0(this.f29309i));
        }
        if (this.f29305e != Long.MAX_VALUE) {
            sb2.append(", duration=");
            M.c(this.f29305e, sb2);
        }
        if (this.f29306f != Integer.MAX_VALUE) {
            sb2.append(", maxUpdates=");
            sb2.append(this.f29306f);
        }
        if (this.f29311k != 0) {
            sb2.append(", ");
            sb2.append(z.b(this.f29311k));
        }
        if (this.f29310j != 0) {
            sb2.append(", ");
            sb2.append(D.b(this.f29310j));
        }
        if (this.f29308h) {
            sb2.append(", waitForAccurateLocation");
        }
        if (this.f29312l) {
            sb2.append(", bypass");
        }
        if (!p.d(this.f29313m)) {
            sb2.append(", ");
            sb2.append(this.f29313m);
        }
        if (this.f29314n != null) {
            sb2.append(", impersonation=");
            sb2.append(this.f29314n);
        }
        sb2.append(']');
        return sb2.toString();
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i10) {
        int iA = p305x4.b.a(parcel);
        p305x4.b.n(parcel, 1, f0());
        p305x4.b.q(parcel, 2, Z());
        p305x4.b.q(parcel, 3, e0());
        p305x4.b.n(parcel, 6, c0());
        p305x4.b.j(parcel, 7, d0());
        p305x4.b.q(parcel, 8, b0());
        p305x4.b.c(parcel, 9, i0());
        p305x4.b.q(parcel, 10, X());
        p305x4.b.q(parcel, 11, a0());
        p305x4.b.n(parcel, 12, Y());
        p305x4.b.n(parcel, 13, this.f29311k);
        p305x4.b.c(parcel, 15, this.f29312l);
        p305x4.b.s(parcel, 16, this.f29313m, i10, false);
        p305x4.b.s(parcel, 17, this.f29314n, i10, false);
        p305x4.b.b(parcel, iA);
    }

    /* JADX INFO: compiled from: com.google.android.gms:play-services-location@@21.2.0 */
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private int f29315a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private long f29316b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private long f29317c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private long f29318d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private long f29319e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private int f29320f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private float f29321g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private boolean f29322h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private long f29323i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        private int f29324j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        private int f29325k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        private boolean f29326l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        private WorkSource f29327m;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        private ClientIdentity f29328n;

        public a(int i10, long j10) {
            this(j10);
            j(i10);
        }

        public LocationRequest a() {
            int i10 = this.f29315a;
            long j10 = this.f29316b;
            long jMin = this.f29317c;
            if (jMin == -1) {
                jMin = j10;
            } else if (i10 != 105) {
                jMin = Math.min(jMin, j10);
            }
            long jMax = Math.max(this.f29318d, this.f29316b);
            long j11 = jMin;
            long j12 = this.f29319e;
            int i11 = this.f29320f;
            float f10 = this.f29321g;
            boolean z10 = this.f29322h;
            long j13 = this.f29323i;
            if (j13 == -1) {
                j13 = this.f29316b;
            }
            return new LocationRequest(i10, j10, j11, jMax, Long.MAX_VALUE, j12, i11, f10, z10, j13, this.f29324j, this.f29325k, this.f29326l, new WorkSource(this.f29327m), this.f29328n);
        }

        public a b(long j10) {
            C2608m.b(j10 > 0, "durationMillis must be greater than 0");
            this.f29319e = j10;
            return this;
        }

        public a c(int i10) {
            D.a(i10);
            this.f29324j = i10;
            return this;
        }

        public a d(long j10) {
            C2608m.b(j10 >= 0, "intervalMillis must be greater than or equal to 0");
            this.f29316b = j10;
            return this;
        }

        public a e(long j10) {
            boolean z10 = true;
            if (j10 != -1 && j10 < 0) {
                z10 = false;
            }
            C2608m.b(z10, "maxUpdateAgeMillis must be greater than or equal to 0, or IMPLICIT_MAX_UPDATE_AGE");
            this.f29323i = j10;
            return this;
        }

        public a f(long j10) {
            C2608m.b(j10 >= 0, "maxUpdateDelayMillis must be greater than or equal to 0");
            this.f29318d = j10;
            return this;
        }

        public a g(int i10) {
            C2608m.b(i10 > 0, "maxUpdates must be greater than 0");
            this.f29320f = i10;
            return this;
        }

        public a h(float f10) {
            C2608m.b(f10 >= 0.0f, "minUpdateDistanceMeters must be greater than or equal to 0");
            this.f29321g = f10;
            return this;
        }

        public a i(long j10) {
            boolean z10 = true;
            if (j10 != -1 && j10 < 0) {
                z10 = false;
            }
            C2608m.b(z10, "minUpdateIntervalMillis must be greater than or equal to 0, or IMPLICIT_MIN_UPDATE_INTERVAL");
            this.f29317c = j10;
            return this;
        }

        public a j(int i10) {
            y.a(i10);
            this.f29315a = i10;
            return this;
        }

        public a k(boolean z10) {
            this.f29322h = z10;
            return this;
        }

        public final a l(int i10) {
            z.a(i10);
            this.f29325k = i10;
            return this;
        }

        public final a m(boolean z10) {
            this.f29326l = z10;
            return this;
        }

        public final a n(WorkSource workSource) {
            this.f29327m = workSource;
            return this;
        }

        public a(long j10) {
            this.f29315a = 102;
            this.f29317c = -1L;
            this.f29318d = 0L;
            this.f29319e = Long.MAX_VALUE;
            this.f29320f = Integer.MAX_VALUE;
            this.f29321g = 0.0f;
            this.f29322h = true;
            this.f29323i = -1L;
            this.f29324j = 0;
            this.f29325k = 0;
            this.f29326l = false;
            this.f29327m = null;
            this.f29328n = null;
            d(j10);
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
            this.f29325k = iM0;
            this.f29326l = locationRequest.n0();
            this.f29327m = locationRequest.o0();
            ClientIdentity clientIdentityP0 = locationRequest.p0();
            boolean z10 = true;
            if (clientIdentityP0 != null && clientIdentityP0.h()) {
                z10 = false;
            }
            C2608m.a(z10);
            this.f29328n = clientIdentityP0;
        }
    }

    LocationRequest(int i10, long j10, long j11, long j12, long j13, long j14, int i11, float f10, boolean z10, long j15, int i12, int i13, boolean z11, WorkSource workSource, ClientIdentity clientIdentity) {
        this.f29301a = i10;
        if (i10 == 105) {
            this.f29302b = Long.MAX_VALUE;
        } else {
            this.f29302b = j10;
        }
        this.f29303c = j11;
        this.f29304d = j12;
        this.f29305e = j13 == Long.MAX_VALUE ? j14 : Math.min(Math.max(1L, j13 - SystemClock.elapsedRealtime()), j14);
        this.f29306f = i11;
        this.f29307g = f10;
        this.f29308h = z10;
        this.f29309i = j15 != -1 ? j15 : j10;
        this.f29310j = i12;
        this.f29311k = i13;
        this.f29312l = z11;
        this.f29313m = workSource;
        this.f29314n = clientIdentity;
    }
}
