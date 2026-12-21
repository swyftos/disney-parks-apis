package androidx.media3.exoplayer;

import M0.C1466a;

/* JADX INFO: compiled from: LoadingInfo.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public final class T {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f19568a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final float f19569b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final long f19570c;

    /* JADX INFO: compiled from: LoadingInfo.java */
    public static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private long f19571a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private float f19572b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private long f19573c;

        public T d() {
            return new T(this);
        }

        public b e(long j10) {
            C1466a.a(j10 >= 0 || j10 == -9223372036854775807L);
            this.f19573c = j10;
            return this;
        }

        public b f(long j10) {
            this.f19571a = j10;
            return this;
        }

        public b g(float f10) {
            C1466a.a(f10 > 0.0f || f10 == -3.4028235E38f);
            this.f19572b = f10;
            return this;
        }

        public b() {
            this.f19571a = -9223372036854775807L;
            this.f19572b = -3.4028235E38f;
            this.f19573c = -9223372036854775807L;
        }

        private b(T t10) {
            this.f19571a = t10.f19568a;
            this.f19572b = t10.f19569b;
            this.f19573c = t10.f19570c;
        }
    }

    public b a() {
        return new b();
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof T)) {
            return false;
        }
        T t10 = (T) obj;
        return this.f19568a == t10.f19568a && this.f19569b == t10.f19569b && this.f19570c == t10.f19570c;
    }

    public int hashCode() {
        return p254t5.k.b(Long.valueOf(this.f19568a), Float.valueOf(this.f19569b), Long.valueOf(this.f19570c));
    }

    private T(b bVar) {
        this.f19568a = bVar.f19571a;
        this.f19569b = bVar.f19572b;
        this.f19570c = bVar.f19573c;
    }
}
