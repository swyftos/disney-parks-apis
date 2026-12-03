package p039h2;

import android.content.Context;
import java.util.ArrayList;
import java.util.List;
import p019d2.l;
import p044i2.b;
import p044i2.c;
import p044i2.e;
import p044i2.f;
import p044i2.g;
import p044i2.h;
import p059l2.p;
import p068n2.a;

/* JADX INFO: compiled from: WorkConstraintsTracker.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public class d implements c.a {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final String f17490d = l.f("WorkConstraintsTracker");

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final c f17491a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final c<?>[] f17492b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Object f17493c;

    public d(Context context, a aVar, c cVar) {
        Context applicationContext = context.getApplicationContext();
        this.f17491a = cVar;
        this.f17492b = new c[]{new p044i2.a(applicationContext, aVar), new b(applicationContext, aVar), new h(applicationContext, aVar), new p044i2.d(applicationContext, aVar), new g(applicationContext, aVar), new f(applicationContext, aVar), new e(applicationContext, aVar)};
        this.f17493c = new Object();
    }

    @Override // i2.c.a
    public void a(List<String> list) {
        synchronized (this.f17493c) {
            try {
                ArrayList arrayList = new ArrayList();
                for (String str : list) {
                    if (c(str)) {
                        l.c().a(f17490d, String.format("Constraints met for %s", str), new Throwable[0]);
                        arrayList.add(str);
                    }
                }
                c cVar = this.f17491a;
                if (cVar != null) {
                    cVar.f(arrayList);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // i2.c.a
    public void b(List<String> list) {
        synchronized (this.f17493c) {
            try {
                c cVar = this.f17491a;
                if (cVar != null) {
                    cVar.b(list);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public boolean c(String str) {
        synchronized (this.f17493c) {
            try {
                for (c<?> cVar : this.f17492b) {
                    if (cVar.d(str)) {
                        l.c().a(f17490d, String.format("Work %s constrained by %s", str, cVar.getClass().getSimpleName()), new Throwable[0]);
                        return false;
                    }
                }
                return true;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void d(Iterable<p> iterable) {
        synchronized (this.f17493c) {
            try {
                for (c<?> cVar : this.f17492b) {
                    cVar.g(null);
                }
                for (c<?> cVar2 : this.f17492b) {
                    cVar2.e(iterable);
                }
                for (c<?> cVar3 : this.f17492b) {
                    cVar3.g(this);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void e() {
        synchronized (this.f17493c) {
            try {
                for (c<?> cVar : this.f17492b) {
                    cVar.f();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
