package wg;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
public abstract class j {
    public static final j a = new a();
    public static final j b = new b();
    public static final j c = new c();
    public static final j d = new d();
    public static final j e = new e();

    class a extends j {
        a() {
        }

        @Override // wg.j
        public boolean a() {
            return true;
        }

        @Override // wg.j
        public boolean b() {
            return true;
        }

        @Override // wg.j
        public boolean c(ug.a aVar) {
            return aVar == ug.a.REMOTE;
        }

        @Override // wg.j
        public boolean d(boolean z, ug.a aVar, ug.c cVar) {
            return (aVar == ug.a.RESOURCE_DISK_CACHE || aVar == ug.a.MEMORY_CACHE) ? false : true;
        }
    }

    class b extends j {
        b() {
        }

        @Override // wg.j
        public boolean a() {
            return false;
        }

        @Override // wg.j
        public boolean b() {
            return false;
        }

        @Override // wg.j
        public boolean c(ug.a aVar) {
            return false;
        }

        @Override // wg.j
        public boolean d(boolean z, ug.a aVar, ug.c cVar) {
            return false;
        }
    }

    class c extends j {
        c() {
        }

        @Override // wg.j
        public boolean a() {
            return true;
        }

        @Override // wg.j
        public boolean b() {
            return false;
        }

        @Override // wg.j
        public boolean c(ug.a aVar) {
            return (aVar == ug.a.DATA_DISK_CACHE || aVar == ug.a.MEMORY_CACHE) ? false : true;
        }

        @Override // wg.j
        public boolean d(boolean z, ug.a aVar, ug.c cVar) {
            return false;
        }
    }

    class d extends j {
        d() {
        }

        @Override // wg.j
        public boolean a() {
            return false;
        }

        @Override // wg.j
        public boolean b() {
            return true;
        }

        @Override // wg.j
        public boolean c(ug.a aVar) {
            return false;
        }

        @Override // wg.j
        public boolean d(boolean z, ug.a aVar, ug.c cVar) {
            return (aVar == ug.a.RESOURCE_DISK_CACHE || aVar == ug.a.MEMORY_CACHE) ? false : true;
        }
    }

    class e extends j {
        e() {
        }

        @Override // wg.j
        public boolean a() {
            return true;
        }

        @Override // wg.j
        public boolean b() {
            return true;
        }

        @Override // wg.j
        public boolean c(ug.a aVar) {
            return aVar == ug.a.REMOTE;
        }

        @Override // wg.j
        public boolean d(boolean z, ug.a aVar, ug.c cVar) {
            return ((z && aVar == ug.a.DATA_DISK_CACHE) || aVar == ug.a.LOCAL) && cVar == ug.c.TRANSFORMED;
        }
    }

    public abstract boolean a();

    public abstract boolean b();

    public abstract boolean c(ug.a aVar);

    public abstract boolean d(boolean z, ug.a aVar, ug.c cVar);
}
