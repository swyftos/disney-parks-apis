package p082g2;

import android.content.Context;
import java.util.ArrayList;
import java.util.List;
import p030c2.l;
import p095h2.b;
import p095h2.c;
import p095h2.e;
import p095h2.f;
import p095h2.g;
import p095h2.h;
import p134k2.p;
import p161m2.a;

/* JADX INFO: compiled from: WorkConstraintsTracker.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public class d implements c.a {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final String f33452d = l.f("WorkConstraintsTracker");

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final c f33453a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final c<?>[] f33454b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Object f33455c;

    public d(Context context, a aVar, c cVar) {
        Context applicationContext = context.getApplicationContext();
        this.f33453a = cVar;
        this.f33454b = new c[]{new p095h2.a(applicationContext, aVar), new b(applicationContext, aVar), new h(applicationContext, aVar), new p095h2.d(applicationContext, aVar), new g(applicationContext, aVar), new f(applicationContext, aVar), new e(applicationContext, aVar)};
        this.f33455c = new Object();
    }

    @Override // h2.c.a
    public void a(List<String> list) {
        synchronized (this.f33455c) {
            try {
                ArrayList arrayList = new ArrayList();
                for (String str : list) {
                    if (c(str)) {
                        l.c().a(f33452d, String.format("Constraints met for %s", str), new Throwable[0]);
                        arrayList.add(str);
                    }
                }
                c cVar = this.f33453a;
                if (cVar != null) {
                    cVar.f(arrayList);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // h2.c.a
    public void b(List<String> list) {
        synchronized (this.f33455c) {
            try {
                c cVar = this.f33453a;
                if (cVar != null) {
                    cVar.b(list);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public boolean c(String str) {
        synchronized (this.f33455c) {
            try {
                for (c<?> cVar : this.f33454b) {
                    if (cVar.d(str)) {
                        l.c().a(f33452d, String.format("Work %s constrained by %s", str, cVar.getClass().getSimpleName()), new Throwable[0]);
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
        synchronized (this.f33455c) {
            try {
                for (c<?> cVar : this.f33454b) {
                    cVar.g(null);
                }
                for (c<?> cVar2 : this.f33454b) {
                    cVar2.e(iterable);
                }
                for (c<?> cVar3 : this.f33454b) {
                    cVar3.g(this);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void e() {
        synchronized (this.f33455c) {
            try {
                for (c<?> cVar : this.f33454b) {
                    cVar.f();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
