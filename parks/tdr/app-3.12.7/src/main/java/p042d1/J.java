package p042d1;

import M0.C1466a;

/* JADX INFO: compiled from: SeekMap.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public interface J {

    /* JADX INFO: compiled from: SeekMap.java */
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final K f32502a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final K f32503b;

        public a(K k10) {
            this(k10, k10);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj != null && a.class == obj.getClass()) {
                a aVar = (a) obj;
                if (this.f32502a.equals(aVar.f32502a) && this.f32503b.equals(aVar.f32503b)) {
                    return true;
                }
            }
            return false;
        }

        public int hashCode() {
            return (this.f32502a.hashCode() * 31) + this.f32503b.hashCode();
        }

        public String toString() {
            String str;
            StringBuilder sb2 = new StringBuilder();
            sb2.append("[");
            sb2.append(this.f32502a);
            if (this.f32502a.equals(this.f32503b)) {
                str = "";
            } else {
                str = ", " + this.f32503b;
            }
            sb2.append(str);
            sb2.append("]");
            return sb2.toString();
        }

        public a(K k10, K k11) {
            this.f32502a = (K) C1466a.e(k10);
            this.f32503b = (K) C1466a.e(k11);
        }
    }

    /* JADX INFO: compiled from: SeekMap.java */
    public static class b implements J {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final long f32504a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final a f32505b;

        public b(long j10) {
            this(j10, 0L);
        }

        @Override // p042d1.J
        public a d(long j10) {
            return this.f32505b;
        }

        @Override // p042d1.J
        public boolean g() {
            return false;
        }

        @Override // p042d1.J
        public long m() {
            return this.f32504a;
        }

        public b(long j10, long j11) {
            this.f32504a = j10;
            this.f32505b = new a(j11 == 0 ? K.f32506c : new K(0L, j11));
        }
    }

    a d(long j10);

    boolean g();

    long m();
}
