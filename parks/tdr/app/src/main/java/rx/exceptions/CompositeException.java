package rx.exceptions;

import java.io.PrintStream;
import java.io.PrintWriter;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
public final class CompositeException extends RuntimeException {
    private final List<Throwable> a;
    private final String b;
    private Throwable c;

    static final class b extends RuntimeException {
        static String a = "Chain of Causes for CompositeException In Order Received =>";

        b() {
        }

        @Override // java.lang.Throwable
        public String getMessage() {
            return a;
        }
    }

    private static abstract class c {
        private c() {
        }

        abstract Object a();

        abstract void b(Object obj);
    }

    private static class d extends c {
        private final PrintStream a;

        d(PrintStream printStream) {
            super();
            this.a = printStream;
        }

        @Override // rx.exceptions.CompositeException.c
        Object a() {
            return this.a;
        }

        @Override // rx.exceptions.CompositeException.c
        void b(Object obj) {
            this.a.println(obj);
        }
    }

    private static class e extends c {
        private final PrintWriter a;

        e(PrintWriter printWriter) {
            super();
            this.a = printWriter;
        }

        @Override // rx.exceptions.CompositeException.c
        Object a() {
            return this.a;
        }

        @Override // rx.exceptions.CompositeException.c
        void b(Object obj) {
            this.a.println(obj);
        }
    }

    @Deprecated
    public CompositeException(String str, Collection<? extends Throwable> collection) {
        this.c = null;
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        ArrayList arrayList = new ArrayList();
        if (collection != null) {
            for (Throwable th : collection) {
                if (th instanceof CompositeException) {
                    linkedHashSet.addAll(((CompositeException) th).b());
                } else if (th != null) {
                    linkedHashSet.add(th);
                } else {
                    linkedHashSet.add(new NullPointerException());
                }
            }
        } else {
            linkedHashSet.add(new NullPointerException());
        }
        arrayList.addAll(linkedHashSet);
        List<Throwable> listUnmodifiableList = Collections.unmodifiableList(arrayList);
        this.a = listUnmodifiableList;
        this.b = listUnmodifiableList.size() + " exceptions occurred. ";
    }

    private void a(StringBuilder sb2, Throwable th, String str) {
        sb2.append(str);
        sb2.append(th);
        sb2.append("\n");
        for (StackTraceElement stackTraceElement : th.getStackTrace()) {
            sb2.append("\t\tat ");
            sb2.append(stackTraceElement);
            sb2.append("\n");
        }
        if (th.getCause() != null) {
            sb2.append("\tCaused by: ");
            a(sb2, th.getCause(), "");
        }
    }

    private List<Throwable> c(Throwable th) {
        ArrayList arrayList = new ArrayList();
        Throwable cause = th.getCause();
        if (cause != null && cause != th) {
            while (true) {
                arrayList.add(cause);
                Throwable cause2 = cause.getCause();
                if (cause2 == null || cause2 == cause) {
                    break;
                }
                cause = cause.getCause();
            }
        }
        return arrayList;
    }

    private Throwable d(Throwable th) {
        Throwable cause = th.getCause();
        if (cause == null || cause == th) {
            return th;
        }
        while (true) {
            Throwable cause2 = cause.getCause();
            if (cause2 == null || cause2 == cause) {
                break;
            }
            cause = cause.getCause();
        }
        return cause;
    }

    private void e(c cVar) {
        StringBuilder sb2 = new StringBuilder();
        sb2.append(this);
        sb2.append("\n");
        for (StackTraceElement stackTraceElement : getStackTrace()) {
            sb2.append("\tat ");
            sb2.append(stackTraceElement);
            sb2.append("\n");
        }
        int i = 1;
        for (Throwable th : this.a) {
            sb2.append("  ComposedException ");
            sb2.append(i);
            sb2.append(" :");
            sb2.append("\n");
            a(sb2, th, "\t");
            i++;
        }
        synchronized (cVar.a()) {
            cVar.b(sb2.toString());
        }
    }

    public List<Throwable> b() {
        return this.a;
    }

    @Override // java.lang.Throwable
    public synchronized Throwable getCause() {
        try {
            if (this.c == null) {
                b bVar = new b();
                HashSet hashSet = new HashSet();
                Iterator<Throwable> it = this.a.iterator();
                Throwable thD = bVar;
                while (it.hasNext()) {
                    Throwable next = it.next();
                    if (!hashSet.contains(next)) {
                        hashSet.add(next);
                        for (Throwable th : c(next)) {
                            if (hashSet.contains(th)) {
                                next = new RuntimeException("Duplicate found in causal chain so cropping to prevent loop ...");
                            } else {
                                hashSet.add(th);
                            }
                        }
                        try {
                            thD.initCause(next);
                        } catch (Throwable unused) {
                        }
                        thD = d(thD);
                    }
                }
                this.c = bVar;
            }
        } catch (Throwable th2) {
            throw th2;
        }
        return this.c;
    }

    @Override // java.lang.Throwable
    public String getMessage() {
        return this.b;
    }

    @Override // java.lang.Throwable
    public void printStackTrace() {
        printStackTrace(System.err);
    }

    @Override // java.lang.Throwable
    public void printStackTrace(PrintStream printStream) {
        e(new d(printStream));
    }

    @Override // java.lang.Throwable
    public void printStackTrace(PrintWriter printWriter) {
        e(new e(printWriter));
    }

    public CompositeException(Collection<? extends Throwable> collection) {
        this(null, collection);
    }
}
