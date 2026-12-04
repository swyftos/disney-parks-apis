package M5;

import java.io.File;

/* JADX INFO: compiled from: LogFileManager.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public class c {
    private static final b c = new b();
    private final Q5.f a;
    private M5.a b;

    public c(Q5.f fVar) {
        this.a = fVar;
        this.b = c;
    }

    private File d(String str) {
        return this.a.o(str, "userlog");
    }

    public void a() {
        this.b.d();
    }

    public byte[] b() {
        return this.b.c();
    }

    public String c() {
        return this.b.b();
    }

    public final void e(String str) {
        this.b.a();
        this.b = c;
        if (str == null) {
            return;
        }
        f(d(str), 65536);
    }

    void f(File file, int i) {
        this.b = new f(file, i);
    }

    public void g(long j, String str) {
        this.b.e(j, str);
    }

    public c(Q5.f fVar, String str) {
        this(fVar);
        e(str);
    }

    /* JADX INFO: compiled from: LogFileManager.java */
    private static final class b implements M5.a {
        private b() {
        }

        @Override // M5.a
        public String b() {
            return null;
        }

        @Override // M5.a
        public byte[] c() {
            return null;
        }

        @Override // M5.a
        public void a() {
        }

        @Override // M5.a
        public void d() {
        }

        @Override // M5.a
        public void e(long j, String str) {
        }
    }
}
