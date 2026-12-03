package androidx.media3.exoplayer;

import N0.C0574a;

/* JADX INFO: compiled from: LoadingInfo.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public final class T {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f10216a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final float f10217b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final long f10218c;

    /* JADX INFO: compiled from: LoadingInfo.java */
    public static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private long f10219a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private float f10220b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private long f10221c;

        public T d() {
            return new T(this);
        }

        public b e(long j5) {
            C0574a.a(j5 >= 0 || j5 == -9223372036854775807L);
            this.f10221c = j5;
            return this;
        }

        public b f(long j5) {
            this.f10219a = j5;
            return this;
        }

        public b g(float f5) {
            C0574a.a(f5 > 0.0f || f5 == -3.4028235E38f);
            this.f10220b = f5;
            return this;
        }

        public b() {
            this.f10219a = -9223372036854775807L;
            this.f10220b = -3.4028235E38f;
            this.f10221c = -9223372036854775807L;
        }

        private b(T t5) {
            this.f10219a = t5.f10216a;
            this.f10220b = t5.f10217b;
            this.f10221c = t5.f10218c;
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
        T t5 = (T) obj;
        return this.f10216a == t5.f10216a && this.f10217b == t5.f10217b && this.f10218c == t5.f10218c;
    }

    public int hashCode() {
        return u5.k.b(new Object[]{Long.valueOf(this.f10216a), Float.valueOf(this.f10217b), Long.valueOf(this.f10218c)});
    }

    private T(b bVar) {
        this.f10216a = bVar.f10219a;
        this.f10217b = bVar.f10220b;
        this.f10218c = bVar.f10221c;
    }
}
