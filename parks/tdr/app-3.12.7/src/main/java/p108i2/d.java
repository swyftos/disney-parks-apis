package p108i2;

import android.content.Context;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import p030c2.l;

/* JADX INFO: compiled from: ConstraintTracker.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public abstract class d<T> {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final String f34373f = l.f("ConstraintTracker");

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected final p161m2.a f34374a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    protected final Context f34375b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Object f34376c = new Object();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Set<p082g2.a<T>> f34377d = new LinkedHashSet();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    T f34378e;

    /* JADX INFO: compiled from: ConstraintTracker.java */
    class a implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ List f34379a;

        a(List list) {
            this.f34379a = list;
        }

        @Override // java.lang.Runnable
        public void run() {
            Iterator it = this.f34379a.iterator();
            while (it.hasNext()) {
                ((p082g2.a) it.next()).a(d.this.f34378e);
            }
        }
    }

    d(Context context, p161m2.a aVar) {
        this.f34375b = context.getApplicationContext();
        this.f34374a = aVar;
    }

    public void a(p082g2.a<T> aVar) {
        synchronized (this.f34376c) {
            try {
                if (this.f34377d.add(aVar)) {
                    if (this.f34377d.size() == 1) {
                        this.f34378e = b();
                        l.c().a(f34373f, String.format("%s: initial state = %s", getClass().getSimpleName(), this.f34378e), new Throwable[0]);
                        e();
                    }
                    aVar.a(this.f34378e);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public abstract T b();

    public void c(p082g2.a<T> aVar) {
        synchronized (this.f34376c) {
            try {
                if (this.f34377d.remove(aVar) && this.f34377d.isEmpty()) {
                    f();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void d(T t10) {
        synchronized (this.f34376c) {
            try {
                T t11 = this.f34378e;
                if (t11 != t10 && (t11 == null || !t11.equals(t10))) {
                    this.f34378e = t10;
                    this.f34374a.a().execute(new a(new ArrayList(this.f34377d)));
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public abstract void e();

    public abstract void f();
}
