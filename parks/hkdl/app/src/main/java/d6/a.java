package d6;

import java.io.File;
import java.io.IOException;

/* JADX INFO: loaded from: hkdl-dex\classes.dex */
public interface a {

    /* JADX INFO: renamed from: d6.a$a, reason: collision with other inner class name */
    public static class C0167a extends IOException {
        public C0167a(String str) {
            super(str);
        }

        public C0167a(Throwable th) {
            super(th);
        }

        public C0167a(String str, Throwable th) {
            super(str, th);
        }
    }

    public interface b {
        void b(a aVar, i iVar);

        void e(a aVar, i iVar, i iVar2);

        void f(a aVar, i iVar);
    }

    m a(String str);

    i b(String str, long j6, long j7) throws C0167a, InterruptedException;

    void c(String str);

    File d(String str, long j6, long j7) throws C0167a;

    long e(String str, long j6, long j7);

    i f(String str, long j6, long j7) throws C0167a;

    long g(String str, long j6, long j7);

    void h(i iVar);

    void i(String str, n nVar) throws C0167a;

    void j(File file, long j6) throws C0167a;
}
