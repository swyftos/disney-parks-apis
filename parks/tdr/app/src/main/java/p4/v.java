package p4;

import java.util.Iterator;
import java.util.concurrent.Executor;
import q4.InterfaceC1360d;

/* JADX INFO: compiled from: WorkInitializer.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public class v {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Executor f19382a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final InterfaceC1360d f19383b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final x f19384c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final r4.a f19385d;

    @o7.a
    v(Executor executor, InterfaceC1360d interfaceC1360d, x xVar, r4.a aVar) {
        this.f19382a = executor;
        this.f19383b = interfaceC1360d;
        this.f19384c = xVar;
        this.f19385d = aVar;
    }

    public static /* synthetic */ Object a(v vVar) {
        Iterator<i4.o> it = vVar.f19383b.y().iterator();
        while (it.hasNext()) {
            vVar.f19384c.b(it.next(), 1);
        }
        return null;
    }

    public void c() {
        this.f19382a.execute(new Runnable() { // from class: p4.t
            @Override // java.lang.Runnable
            public final void run() {
                v vVar = this.f19380a;
                vVar.f19385d.a(new r4.a.InterfaceC0206a() { // from class: p4.u
                    @Override // r4.a.InterfaceC0206a
                    public final Object execute() {
                        return v.a(vVar);
                    }
                });
            }
        });
    }
}
