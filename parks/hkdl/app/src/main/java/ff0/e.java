package ff0;

import java.io.PrintWriter;
import java.io.StringWriter;

/* JADX INFO: loaded from: hkdl-dex\classes4.dex */
public abstract class e {

    static class a implements c {
        final /* synthetic */ Throwable a;

        a(Throwable th) {
            this.a = th;
        }

        @Override // ff0.e.c
        public String get() {
            StringWriter stringWriter = new StringWriter();
            this.a.printStackTrace(new PrintWriter(stringWriter));
            return stringWriter.toString();
        }
    }

    private static final class b {
        private final c a;

        b(c cVar) {
            this.a = cVar;
        }

        public String toString() {
            return this.a.get();
        }
    }

    public interface c {
        String get();
    }

    public static Object a(c cVar) {
        return new b(cVar);
    }

    public static Object b(Throwable th) {
        return th;
    }

    public static Object c(Throwable th) {
        if (th == null) {
            return null;
        }
        return a(new a(th));
    }
}
