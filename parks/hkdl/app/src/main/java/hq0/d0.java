package hq0;

/* JADX INFO: loaded from: hkdl-dex\classes16.dex */
public class d0 {
    private static final d0 f = new d0();
    private a a;

    /* JADX INFO: Incorrect field signature: Llong; */
    private int b;
    private float c;
    private String d = "";
    private final Object e = new Object();

    public interface a {
        void a();

        void b(float f);
    }

    class b implements m0.b {
        b() {
        }

        @Override // hq0.m0.b
        public void a() {
            try {
                d0.h(d0.this);
                throw null;
            } catch (Exception e) {
                f0.b(e);
            }
        }

        @Override // hq0.m0.b
        public void b() {
            try {
                d0.h(d0.this);
                throw null;
            } catch (Exception e) {
                f0.b(e);
            }
        }

        @Override // hq0.m0.b
        public void c(String str) {
            try {
                d0.h(d0.this);
                throw null;
            } catch (Exception e) {
                f0.b(e);
            }
        }

        @Override // hq0.m0.b
        public void d(float f) {
            try {
                d0.this.c = f;
                if (d0.this.a != null) {
                    d0.this.a.b(d0.this.c);
                }
            } catch (Exception e) {
                f0.b(e);
            }
        }

        @Override // hq0.m0.b
        public void onFinish() {
            try {
                if (d0.this.b == 0) {
                    return;
                }
                if (d0.this.a != null) {
                    d0.this.a.a();
                }
                synchronized (d0.this.e) {
                    d0.this.b = 0;
                    d0.this.c = 0.0f;
                }
            } catch (Exception e) {
                f0.b(e);
            }
        }
    }

    private void a() {
        try {
            m0.B().A(new b(), this.d);
            a aVar = this.a;
            if (aVar != null) {
                aVar.b(this.c);
            }
        } catch (Exception e) {
            f0.b(e);
        }
    }

    static /* synthetic */ ke.a.a h(d0 d0Var) {
        d0Var.getClass();
        return null;
    }

    public static d0 k() {
        return f;
    }

    public void i() {
        try {
            m0.B().D();
        } catch (Exception e) {
            f0.b(e);
        }
    }

    public void j() {
        this.a = null;
    }

    public void l(a aVar) {
        this.a = aVar;
        a();
    }
}
