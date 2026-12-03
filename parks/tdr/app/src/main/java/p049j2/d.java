package p049j2;

import android.content.Context;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import p019d2.l;

/* JADX INFO: compiled from: ConstraintTracker.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public abstract class d<T> {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final String f17875f = l.f("ConstraintTracker");

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected final p068n2.a f17876a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    protected final Context f17877b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Object f17878c = new Object();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Set<p039h2.a<T>> f17879d = new LinkedHashSet();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    T f17880e;

    /* JADX INFO: compiled from: ConstraintTracker.java */
    class a implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ List f17881a;

        a(List list) {
            this.f17881a = list;
        }

        @Override // java.lang.Runnable
        public void run() {
            Iterator it = this.f17881a.iterator();
            while (it.hasNext()) {
                ((p039h2.a) it.next()).a(d.this.f17880e);
            }
        }
    }

    d(Context context, p068n2.a aVar) {
        this.f17877b = context.getApplicationContext();
        this.f17876a = aVar;
    }

    public void a(p039h2.a<T> aVar) {
        synchronized (this.f17878c) {
            try {
                if (this.f17879d.add(aVar)) {
                    if (this.f17879d.size() == 1) {
                        this.f17880e = b();
                        l.c().a(f17875f, String.format("%s: initial state = %s", getClass().getSimpleName(), this.f17880e), new Throwable[0]);
                        e();
                    }
                    aVar.a(this.f17880e);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public abstract T b();

    public void c(p039h2.a<T> aVar) {
        synchronized (this.f17878c) {
            try {
                if (this.f17879d.remove(aVar) && this.f17879d.isEmpty()) {
                    f();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void d(T t5) {
        synchronized (this.f17878c) {
            try {
                T t6 = this.f17880e;
                if (t6 != t5 && (t6 == null || !t6.equals(t5))) {
                    this.f17880e = t5;
                    this.f17876a.a().execute(new a(new ArrayList(this.f17879d)));
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public abstract void e();

    public abstract void f();
}
