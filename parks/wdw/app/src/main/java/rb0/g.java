package rb0;

import com.google.common.base.c0;
import com.google.common.base.s;
import java.io.Closeable;
import java.io.IOException;
import java.util.ArrayDeque;
import java.util.Deque;
import java.util.logging.Level;

/* JADX INFO: loaded from: classes34.dex */
public final class g implements Closeable {
    private static final a d = new a() { // from class: rb0.f
        @Override // rb0.g.a
        public final void a(Closeable closeable, Throwable th, Throwable th2) {
            g.a(closeable, th, th2);
        }
    };
    final a a;
    private final Deque<Closeable> b = new ArrayDeque(4);
    private Throwable c;

    interface a {
        void a(Closeable closeable, Throwable th, Throwable th2);
    }

    g(a aVar) {
        this.a = (a) s.s(aVar);
    }

    public static /* synthetic */ void a(Closeable closeable, Throwable th, Throwable th2) {
        if (th == th2) {
            return;
        }
        try {
            th.addSuppressed(th2);
        } catch (Throwable unused) {
            e.a.log(Level.WARNING, "Suppressing exception thrown when closing " + closeable, th2);
        }
    }

    public static g b() {
        return new g(d);
    }

    public <C extends Closeable> C c(C c) {
        if (c != null) {
            this.b.addFirst(c);
        }
        return c;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() throws Throwable {
        Throwable th = this.c;
        while (!this.b.isEmpty()) {
            Closeable closeableRemoveFirst = this.b.removeFirst();
            try {
                closeableRemoveFirst.close();
            } catch (Throwable th2) {
                if (th == null) {
                    th = th2;
                } else {
                    this.a.a(closeableRemoveFirst, th, th2);
                }
            }
        }
        if (this.c != null || th == null) {
            return;
        }
        c0.j(th, IOException.class);
        c0.k(th);
        throw new AssertionError(th);
    }

    public RuntimeException l(Throwable th) throws Throwable {
        s.s(th);
        this.c = th;
        c0.j(th, IOException.class);
        c0.k(th);
        throw new RuntimeException(th);
    }
}
