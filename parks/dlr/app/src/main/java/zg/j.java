package zg;

/* JADX INFO: loaded from: dlr-dex\classes13.dex */
public abstract class j {
    public static final j a = new a();
    public static final j b = new b();
    public static final j c = new c();
    public static final j d = new d();
    public static final j e = new e();

    class a extends j {
        a() {
        }

        @Override // zg.j
        public boolean a() {
            return true;
        }

        @Override // zg.j
        public boolean b() {
            return true;
        }

        @Override // zg.j
        public boolean c(xg.a aVar) {
            return aVar == xg.a.REMOTE;
        }

        @Override // zg.j
        public boolean d(boolean z, xg.a aVar, xg.c cVar) {
            return (aVar == xg.a.RESOURCE_DISK_CACHE || aVar == xg.a.MEMORY_CACHE) ? false : true;
        }
    }

    class b extends j {
        b() {
        }

        @Override // zg.j
        public boolean a() {
            return false;
        }

        @Override // zg.j
        public boolean b() {
            return false;
        }

        @Override // zg.j
        public boolean c(xg.a aVar) {
            return false;
        }

        @Override // zg.j
        public boolean d(boolean z, xg.a aVar, xg.c cVar) {
            return false;
        }
    }

    class c extends j {
        c() {
        }

        @Override // zg.j
        public boolean a() {
            return true;
        }

        @Override // zg.j
        public boolean b() {
            return false;
        }

        @Override // zg.j
        public boolean c(xg.a aVar) {
            return (aVar == xg.a.DATA_DISK_CACHE || aVar == xg.a.MEMORY_CACHE) ? false : true;
        }

        @Override // zg.j
        public boolean d(boolean z, xg.a aVar, xg.c cVar) {
            return false;
        }
    }

    class d extends j {
        d() {
        }

        @Override // zg.j
        public boolean a() {
            return false;
        }

        @Override // zg.j
        public boolean b() {
            return true;
        }

        @Override // zg.j
        public boolean c(xg.a aVar) {
            return false;
        }

        @Override // zg.j
        public boolean d(boolean z, xg.a aVar, xg.c cVar) {
            return (aVar == xg.a.RESOURCE_DISK_CACHE || aVar == xg.a.MEMORY_CACHE) ? false : true;
        }
    }

    class e extends j {
        e() {
        }

        @Override // zg.j
        public boolean a() {
            return true;
        }

        @Override // zg.j
        public boolean b() {
            return true;
        }

        @Override // zg.j
        public boolean c(xg.a aVar) {
            return aVar == xg.a.REMOTE;
        }

        @Override // zg.j
        public boolean d(boolean z, xg.a aVar, xg.c cVar) {
            return ((z && aVar == xg.a.DATA_DISK_CACHE) || aVar == xg.a.LOCAL) && cVar == xg.c.TRANSFORMED;
        }
    }

    public abstract boolean a();

    public abstract boolean b();

    public abstract boolean c(xg.a aVar);

    public abstract boolean d(boolean z, xg.a aVar, xg.c cVar);
}
