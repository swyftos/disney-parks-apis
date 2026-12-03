package N5;

/* JADX INFO: compiled from: StaticSessionData.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public abstract class C {

    /* JADX INFO: compiled from: StaticSessionData.java */
    public static abstract class a {
        public static a b(String str, String str2, String str3, String str4, int i, I5.e eVar) {
            return new x(str, str2, str3, str4, i, eVar);
        }

        public abstract String a();

        public abstract int c();

        public abstract I5.e d();

        public abstract String e();

        public abstract String f();

        public abstract String g();
    }

    /* JADX INFO: compiled from: StaticSessionData.java */
    public static abstract class b {
        public static b c(int i, String str, int i2, long j, long j2, boolean z, int i3, String str2, String str3) {
            return new y(i, str, i2, j, j2, z, i3, str2, str3);
        }

        public abstract int a();

        public abstract int b();

        public abstract long d();

        public abstract boolean e();

        public abstract String f();

        public abstract String g();

        public abstract String h();

        public abstract int i();

        public abstract long j();
    }

    /* JADX INFO: compiled from: StaticSessionData.java */
    public static abstract class c {
        public static c a(String str, String str2, boolean z) {
            return new z(str, str2, z);
        }

        public abstract boolean b();

        public abstract String c();

        public abstract String d();
    }

    public static C b(a aVar, c cVar, b bVar) {
        return new w(aVar, cVar, bVar);
    }

    public abstract a a();

    public abstract b c();

    public abstract c d();
}
