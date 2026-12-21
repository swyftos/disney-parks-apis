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

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes3.dex */
public final class CompositeException extends RuntimeException {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final List<Throwable> f51248a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f51249b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private Throwable f51250c;

    static final class b extends RuntimeException {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static String f51251a = "Chain of Causes for CompositeException In Order Received =>";

        b() {
        }

        @Override // java.lang.Throwable
        public String getMessage() {
            return f51251a;
        }
    }

    private static abstract class c {
        private c() {
        }

        abstract Object a();

        abstract void b(Object obj);
    }

    private static class d extends c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final PrintStream f51252a;

        d(PrintStream printStream) {
            super();
            this.f51252a = printStream;
        }

        @Override // rx.exceptions.CompositeException.c
        Object a() {
            return this.f51252a;
        }

        @Override // rx.exceptions.CompositeException.c
        void b(Object obj) {
            this.f51252a.println(obj);
        }
    }

    private static class e extends c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final PrintWriter f51253a;

        e(PrintWriter printWriter) {
            super();
            this.f51253a = printWriter;
        }

        @Override // rx.exceptions.CompositeException.c
        Object a() {
            return this.f51253a;
        }

        @Override // rx.exceptions.CompositeException.c
        void b(Object obj) {
            this.f51253a.println(obj);
        }
    }

    @Deprecated
    public CompositeException(String str, Collection<? extends Throwable> collection) {
        this.f51250c = null;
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
        this.f51248a = listUnmodifiableList;
        this.f51249b = listUnmodifiableList.size() + " exceptions occurred. ";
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
        int i10 = 1;
        for (Throwable th : this.f51248a) {
            sb2.append("  ComposedException ");
            sb2.append(i10);
            sb2.append(" :");
            sb2.append("\n");
            a(sb2, th, "\t");
            i10++;
        }
        synchronized (cVar.a()) {
            cVar.b(sb2.toString());
        }
    }

    public List<Throwable> b() {
        return this.f51248a;
    }

    @Override // java.lang.Throwable
    public synchronized Throwable getCause() {
        try {
            if (this.f51250c == null) {
                b bVar = new b();
                HashSet hashSet = new HashSet();
                Iterator<Throwable> it = this.f51248a.iterator();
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
                this.f51250c = bVar;
            }
        } catch (Throwable th2) {
            throw th2;
        }
        return this.f51250c;
    }

    @Override // java.lang.Throwable
    public String getMessage() {
        return this.f51249b;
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
