package p126z3;

/* JADX INFO: compiled from: DiskCacheStrategy.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public abstract class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final a f21894a = new C0238a();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final a f21895b = new b();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final a f21896c = new c();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final a f21897d = new d();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final a f21898e = new e();

    /* JADX INFO: renamed from: z3.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: DiskCacheStrategy.java */
    class C0238a extends a {
        C0238a() {
        }

        @Override // p126z3.a
        public boolean a() {
            return true;
        }

        @Override // p126z3.a
        public boolean b() {
            return true;
        }

        @Override // p126z3.a
        public boolean c(p116x3.a aVar) {
            return aVar == p116x3.a.REMOTE;
        }

        @Override // p126z3.a
        public boolean d(boolean z4, p116x3.a aVar, p116x3.c cVar) {
            return (aVar == p116x3.a.RESOURCE_DISK_CACHE || aVar == p116x3.a.MEMORY_CACHE) ? false : true;
        }
    }

    /* JADX INFO: compiled from: DiskCacheStrategy.java */
    class b extends a {
        b() {
        }

        @Override // p126z3.a
        public boolean a() {
            return false;
        }

        @Override // p126z3.a
        public boolean b() {
            return false;
        }

        @Override // p126z3.a
        public boolean c(p116x3.a aVar) {
            return false;
        }

        @Override // p126z3.a
        public boolean d(boolean z4, p116x3.a aVar, p116x3.c cVar) {
            return false;
        }
    }

    /* JADX INFO: compiled from: DiskCacheStrategy.java */
    class c extends a {
        c() {
        }

        @Override // p126z3.a
        public boolean a() {
            return true;
        }

        @Override // p126z3.a
        public boolean b() {
            return false;
        }

        @Override // p126z3.a
        public boolean c(p116x3.a aVar) {
            return (aVar == p116x3.a.DATA_DISK_CACHE || aVar == p116x3.a.MEMORY_CACHE) ? false : true;
        }

        @Override // p126z3.a
        public boolean d(boolean z4, p116x3.a aVar, p116x3.c cVar) {
            return false;
        }
    }

    /* JADX INFO: compiled from: DiskCacheStrategy.java */
    class d extends a {
        d() {
        }

        @Override // p126z3.a
        public boolean a() {
            return false;
        }

        @Override // p126z3.a
        public boolean b() {
            return true;
        }

        @Override // p126z3.a
        public boolean c(p116x3.a aVar) {
            return false;
        }

        @Override // p126z3.a
        public boolean d(boolean z4, p116x3.a aVar, p116x3.c cVar) {
            return (aVar == p116x3.a.RESOURCE_DISK_CACHE || aVar == p116x3.a.MEMORY_CACHE) ? false : true;
        }
    }

    /* JADX INFO: compiled from: DiskCacheStrategy.java */
    class e extends a {
        e() {
        }

        @Override // p126z3.a
        public boolean a() {
            return true;
        }

        @Override // p126z3.a
        public boolean b() {
            return true;
        }

        @Override // p126z3.a
        public boolean c(p116x3.a aVar) {
            return aVar == p116x3.a.REMOTE;
        }

        @Override // p126z3.a
        public boolean d(boolean z4, p116x3.a aVar, p116x3.c cVar) {
            return ((z4 && aVar == p116x3.a.DATA_DISK_CACHE) || aVar == p116x3.a.LOCAL) && cVar == p116x3.c.TRANSFORMED;
        }
    }

    public abstract boolean a();

    public abstract boolean b();

    public abstract boolean c(p116x3.a aVar);

    public abstract boolean d(boolean z4, p116x3.a aVar, p116x3.c cVar);
}
