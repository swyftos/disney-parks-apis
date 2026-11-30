package eo0;

import java.lang.ref.PhantomReference;
import java.lang.ref.ReferenceQueue;
import java.util.Collections;
import java.util.HashSet;
import java.util.Set;
import org.chromium.base.task.PostTask;

/* JADX INFO: loaded from: hkdl-dex\classes10.dex */
public class a {
    public static final /* synthetic */ int c = 0;
    final c a;
    private final Object b;

    /* JADX INFO: renamed from: eo0.a$a, reason: collision with other inner class name */
    private static class C0020a extends RuntimeException {
        C0020a() {
            super("vvv This is where object was created. vvv");
        }
    }

    static class b extends RuntimeException {
        b(String str, Throwable th) {
            super(str, th);
        }
    }

    static class c extends PhantomReference<Object> {
        private static final ReferenceQueue<Object> d = new ReferenceQueue<>();
        private static final Set<c> e = Collections.synchronizedSet(new HashSet());
        boolean a;
        final Class<?> b;
        final C0020a c;

        /* JADX INFO: renamed from: eo0.a$c$a, reason: collision with other inner class name */
        class C0021a extends Thread {
            C0021a(String str) {
                super(str);
                setDaemon(true);
                start();
            }

            @Override // java.lang.Thread, java.lang.Runnable
            public void run() {
                while (true) {
                    try {
                        c cVar = (c) c.d.remove();
                        if (c.e.remove(cVar)) {
                            if (!cVar.a) {
                                String str = String.format("Object of type %s was GC'ed without cleanup. Refer to \"Caused by\" for where object was created.", cVar.b.getName());
                                int i = a.c;
                                throw new b(str, cVar.c);
                            }
                            int i2 = a.c;
                        }
                    } catch (InterruptedException e) {
                        throw new RuntimeException(e);
                    }
                }
            }
        }

        static {
            new C0021a("GcStateAssertQueue");
        }

        private c(Object obj, C0020a c0020a, boolean z) {
            super(obj, d);
            this.c = (C0020a) PostTask.h(c0020a);
            this.a = z;
            this.b = obj.getClass();
            e.add(this);
        }
    }

    private a(c cVar, Object obj) {
        this.a = cVar;
        this.b = obj;
    }

    public static void a(a aVar) {
        boolean z = ll0.a.a;
    }

    public static a b(Object obj) {
        if (ll0.a.a) {
            return new a(new c(obj, new C0020a(), false), obj);
        }
        return null;
    }

    public static void c(a aVar) {
        a(aVar);
        d(aVar, true);
    }

    public static void d(a aVar, boolean z) {
        if (ll0.a.a) {
            synchronized (aVar.b) {
                aVar.a.a = z;
            }
        }
    }
}
