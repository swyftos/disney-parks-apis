package J5;

import java.io.File;

/* JADX INFO: compiled from: LogFileManager.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public class c {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final b f4228c = new b();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final N5.f f4229a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private J5.a f4230b;

    public c(N5.f fVar) {
        this.f4229a = fVar;
        this.f4230b = f4228c;
    }

    private File d(String str) {
        return this.f4229a.o(str, "userlog");
    }

    public void a() {
        this.f4230b.d();
    }

    public byte[] b() {
        return this.f4230b.c();
    }

    public String c() {
        return this.f4230b.b();
    }

    public final void e(String str) {
        this.f4230b.a();
        this.f4230b = f4228c;
        if (str == null) {
            return;
        }
        f(d(str), 65536);
    }

    void f(File file, int i10) {
        this.f4230b = new f(file, i10);
    }

    public void g(long j10, String str) {
        this.f4230b.e(j10, str);
    }

    public c(N5.f fVar, String str) {
        this(fVar);
        e(str);
    }

    /* JADX INFO: compiled from: LogFileManager.java */
    private static final class b implements J5.a {
        private b() {
        }

        @Override // J5.a
        public String b() {
            return null;
        }

        @Override // J5.a
        public byte[] c() {
            return null;
        }

        @Override // J5.a
        public void a() {
        }

        @Override // J5.a
        public void d() {
        }

        @Override // J5.a
        public void e(long j10, String str) {
        }
    }
}
