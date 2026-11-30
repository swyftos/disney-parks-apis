package com.baidu.mshield.x6.e;

import android.content.Context;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
public class h {
    public static h a = null;
    public static volatile boolean b = false;
    public static volatile boolean c = false;
    public static int d;
    public Context e;

    public class a extends com.baidu.mshield.x6.f.m.a {
        public final /* synthetic */ int b;

        public a(int i) {
            this.b = i;
        }

        @Override // com.baidu.mshield.x6.f.m.a
        public void a() {
            new com.baidu.mshield.x6.e.c(h.this.e, this.b).b();
        }
    }

    public class b extends com.baidu.mshield.x6.f.m.a {
        public b() {
        }

        @Override // com.baidu.mshield.x6.f.m.a
        public void a() {
            new com.baidu.mshield.x6.e.d(h.this.e).a();
        }
    }

    public class c extends com.baidu.mshield.x6.f.m.a {
        public final /* synthetic */ int b;

        public c(int i) {
            this.b = i;
        }

        @Override // com.baidu.mshield.x6.f.m.a
        public void a() {
            new com.baidu.mshield.x6.e.e(h.this.e, this.b).a();
        }
    }

    public class d extends com.baidu.mshield.x6.f.m.a {
        public final /* synthetic */ int b;
        public final /* synthetic */ int c;

        public d(int i, int i2) {
            this.b = i;
            this.c = i2;
        }

        @Override // com.baidu.mshield.x6.f.m.a
        public void a() {
            new com.baidu.mshield.x6.e.e(h.this.e, this.b, this.c).a();
        }
    }

    public class e extends com.baidu.mshield.x6.f.m.a {
        public e() {
        }

        @Override // com.baidu.mshield.x6.f.m.a
        public void a() {
            new com.baidu.mshield.x6.e.b(h.this.e).a();
        }
    }

    public h(Context context) {
        this.e = context;
    }

    public void b() {
        try {
            com.baidu.mshield.x6.f.m.c.b().a(new b());
        } catch (Throwable th2) {
            com.baidu.mshield.x6.f.f.b(th2);
        }
    }

    public static synchronized h a(Context context) {
        try {
            if (a == null) {
                a = new h(context);
            }
        } catch (Throwable th2) {
            throw th2;
        }
        return a;
    }

    public void a(int i, boolean z) {
        try {
            if (c) {
                return;
            }
            c = true;
            com.baidu.mshield.x6.b.b bVar = new com.baidu.mshield.x6.b.b(this.e);
            if (!z && com.baidu.mshield.x6.f.f.c().equals(bVar.c())) {
                c = false;
            } else {
                com.baidu.mshield.x6.f.m.c.b().a(new a(i));
            }
        } catch (Throwable th2) {
            c = false;
            com.baidu.mshield.x6.f.f.b(th2);
        }
    }

    public void a(int i) {
        try {
            com.baidu.mshield.x6.f.m.c.b().a(new c(i));
            a(5, false);
        } catch (Throwable th2) {
            com.baidu.mshield.x6.f.f.b(th2);
        }
    }

    public void a(int i, int i2) {
        try {
            com.baidu.mshield.x6.f.m.c.b().a(new d(i, i2));
            a(5, false);
        } catch (Throwable th2) {
            com.baidu.mshield.x6.f.f.b(th2);
        }
    }

    public void a() {
        try {
            com.baidu.mshield.x6.f.m.c.b().a(new e());
        } catch (Throwable th2) {
            com.baidu.mshield.x6.f.f.b(th2);
        }
    }
}
