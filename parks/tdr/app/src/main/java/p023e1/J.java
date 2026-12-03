package p023e1;

import N0.C0574a;

/* JADX INFO: compiled from: SeekMap.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public interface J {

    /* JADX INFO: compiled from: SeekMap.java */
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final K f16995a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final K f16996b;

        public a(K k5) {
            this(k5, k5);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj != null && a.class == obj.getClass()) {
                a aVar = (a) obj;
                if (this.f16995a.equals(aVar.f16995a) && this.f16996b.equals(aVar.f16996b)) {
                    return true;
                }
            }
            return false;
        }

        public int hashCode() {
            return (this.f16995a.hashCode() * 31) + this.f16996b.hashCode();
        }

        public String toString() {
            String str;
            StringBuilder sb = new StringBuilder();
            sb.append("[");
            sb.append(this.f16995a);
            if (this.f16995a.equals(this.f16996b)) {
                str = "";
            } else {
                str = ", " + this.f16996b;
            }
            sb.append(str);
            sb.append("]");
            return sb.toString();
        }

        public a(K k5, K k6) {
            this.f16995a = (K) C0574a.e(k5);
            this.f16996b = (K) C0574a.e(k6);
        }
    }

    /* JADX INFO: compiled from: SeekMap.java */
    public static class b implements J {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final long f16997a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final a f16998b;

        public b(long j5) {
            this(j5, 0L);
        }

        @Override // p023e1.J
        public a d(long j5) {
            return this.f16998b;
        }

        @Override // p023e1.J
        public boolean i() {
            return false;
        }

        @Override // p023e1.J
        public long m() {
            return this.f16997a;
        }

        public b(long j5, long j6) {
            this.f16997a = j5;
            this.f16998b = new a(j6 == 0 ? K.f16999c : new K(0L, j6));
        }
    }

    a d(long j5);

    boolean i();

    long m();
}
