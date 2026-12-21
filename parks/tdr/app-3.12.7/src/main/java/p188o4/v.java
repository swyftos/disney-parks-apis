package p188o4;

import java.util.Iterator;
import java.util.concurrent.Executor;
import p097h4.o;
import p201p4.InterfaceC4787d;
import p214q4.a;

/* JADX INFO: compiled from: WorkInitializer.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public class v {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Executor f49321a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final InterfaceC4787d f49322b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final x f49323c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final a f49324d;

    @p139k7.a
    v(Executor executor, InterfaceC4787d interfaceC4787d, x xVar, a aVar) {
        this.f49321a = executor;
        this.f49322b = interfaceC4787d;
        this.f49323c = xVar;
        this.f49324d = aVar;
    }

    public static /* synthetic */ Object a(v vVar) {
        Iterator<o> it = vVar.f49322b.A().iterator();
        while (it.hasNext()) {
            vVar.f49323c.b(it.next(), 1);
        }
        return null;
    }

    public void c() {
        this.f49321a.execute(new Runnable() { // from class: o4.t
            @Override // java.lang.Runnable
            public final void run() {
                v vVar = this.f49319a;
                vVar.f49324d.h(new a.InterfaceC0472a() { // from class: o4.u
                    @Override // p214q4.a.InterfaceC0472a
                    public final Object execute() {
                        return v.a(vVar);
                    }
                });
            }
        });
    }
}
