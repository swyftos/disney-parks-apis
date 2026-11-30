package net.zetetic.database.sqlcipher;

/* JADX INFO: loaded from: hkdl-dex\classes10.dex */
public final class CloseGuard {
    private static final CloseGuard b = new CloseGuard();
    private static volatile boolean c = true;
    private static volatile Reporter d = new DefaultReporter();
    private Throwable a;

    private static final class DefaultReporter implements Reporter {
        @Override // net.zetetic.database.sqlcipher.CloseGuard.Reporter
        public void a(String str, Throwable th) {
        }

        private DefaultReporter() {
        }
    }

    public interface Reporter {
        void a(String str, Throwable th);
    }

    private CloseGuard() {
    }

    public static CloseGuard b() {
        return !c ? b : new CloseGuard();
    }

    public void a() {
        this.a = null;
    }

    public void c(String str) {
        if (str == null) {
            throw new NullPointerException("closer == null");
        }
        if (this == b || !c) {
            return;
        }
        this.a = new Throwable("Explicit termination method '" + str + "' not called");
    }

    public void d() {
        if (this.a == null || !c) {
            return;
        }
        d.a("A resource was acquired at attached stack trace but never released. See java.io.Closeable for information on avoiding resource leaks.", this.a);
    }
}
