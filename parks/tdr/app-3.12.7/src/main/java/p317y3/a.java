package p317y3;

/* JADX INFO: compiled from: DiskCacheStrategy.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public abstract class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final a f60913a = new C0582a();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final a f60914b = new b();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final a f60915c = new c();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final a f60916d = new d();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final a f60917e = new e();

    /* JADX INFO: renamed from: y3.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: DiskCacheStrategy.java */
    class C0582a extends a {
        C0582a() {
        }

        @Override // p317y3.a
        public boolean a() {
            return true;
        }

        @Override // p317y3.a
        public boolean b() {
            return true;
        }

        @Override // p317y3.a
        public boolean c(p291w3.a aVar) {
            return aVar == p291w3.a.REMOTE;
        }

        @Override // p317y3.a
        public boolean d(boolean z10, p291w3.a aVar, p291w3.c cVar) {
            return (aVar == p291w3.a.RESOURCE_DISK_CACHE || aVar == p291w3.a.MEMORY_CACHE) ? false : true;
        }
    }

    /* JADX INFO: compiled from: DiskCacheStrategy.java */
    class b extends a {
        b() {
        }

        @Override // p317y3.a
        public boolean a() {
            return false;
        }

        @Override // p317y3.a
        public boolean b() {
            return false;
        }

        @Override // p317y3.a
        public boolean c(p291w3.a aVar) {
            return false;
        }

        @Override // p317y3.a
        public boolean d(boolean z10, p291w3.a aVar, p291w3.c cVar) {
            return false;
        }
    }

    /* JADX INFO: compiled from: DiskCacheStrategy.java */
    class c extends a {
        c() {
        }

        @Override // p317y3.a
        public boolean a() {
            return true;
        }

        @Override // p317y3.a
        public boolean b() {
            return false;
        }

        @Override // p317y3.a
        public boolean c(p291w3.a aVar) {
            return (aVar == p291w3.a.DATA_DISK_CACHE || aVar == p291w3.a.MEMORY_CACHE) ? false : true;
        }

        @Override // p317y3.a
        public boolean d(boolean z10, p291w3.a aVar, p291w3.c cVar) {
            return false;
        }
    }

    /* JADX INFO: compiled from: DiskCacheStrategy.java */
    class d extends a {
        d() {
        }

        @Override // p317y3.a
        public boolean a() {
            return false;
        }

        @Override // p317y3.a
        public boolean b() {
            return true;
        }

        @Override // p317y3.a
        public boolean c(p291w3.a aVar) {
            return false;
        }

        @Override // p317y3.a
        public boolean d(boolean z10, p291w3.a aVar, p291w3.c cVar) {
            return (aVar == p291w3.a.RESOURCE_DISK_CACHE || aVar == p291w3.a.MEMORY_CACHE) ? false : true;
        }
    }

    /* JADX INFO: compiled from: DiskCacheStrategy.java */
    class e extends a {
        e() {
        }

        @Override // p317y3.a
        public boolean a() {
            return true;
        }

        @Override // p317y3.a
        public boolean b() {
            return true;
        }

        @Override // p317y3.a
        public boolean c(p291w3.a aVar) {
            return aVar == p291w3.a.REMOTE;
        }

        @Override // p317y3.a
        public boolean d(boolean z10, p291w3.a aVar, p291w3.c cVar) {
            return ((z10 && aVar == p291w3.a.DATA_DISK_CACHE) || aVar == p291w3.a.LOCAL) && cVar == p291w3.c.TRANSFORMED;
        }
    }

    public abstract boolean a();

    public abstract boolean b();

    public abstract boolean c(p291w3.a aVar);

    public abstract boolean d(boolean z10, p291w3.a aVar, p291w3.c cVar);
}
