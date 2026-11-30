package com.snap.camerakit.internal;

import java.io.IOException;
import java.util.Map;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class xx4 implements cs1 {
    public final /* synthetic */ ua0 a;
    public final /* synthetic */ nj1 b;
    public final /* synthetic */ Map c;
    public final /* synthetic */ Class d;
    public final /* synthetic */ l2 e;
    public final /* synthetic */ gy f;

    public xx4(ua0 ua0Var, nj1 nj1Var, Map map, Class cls, l2 l2Var, gy gyVar) {
        this.a = ua0Var;
        this.b = nj1Var;
        this.c = map;
        this.d = cls;
        this.e = l2Var;
        this.f = gyVar;
    }

    public static final void b(gy gyVar, Class cls) {
        vc0.j(gyVar, "$eventReporterTrigger");
        vc0.j(cls, "$clazz");
        gyVar.a(cls);
    }

    public static final void c(Map map, Class cls, l2 l2Var, Object obj) throws InterruptedException, IOException {
        vc0.j(map, "$objectQueueLeasers");
        vc0.j(cls, "$clazz");
        vc0.j(l2Var, "$callsite");
        an2 an2Var = (an2) map.get(cls);
        if (an2Var == null) {
            throw new IllegalStateException("Missing queue for type [" + cls + "], use EventAggregator.Builder#handleEventsOf to register a handler");
        }
        e32 e32VarA = an2Var.a(l2Var);
        try {
            try {
                e32VarA.a.a(obj);
            } catch (IOException e) {
                fu0.a.b("EventAggregator", e, "Failure while reporting event", new Object[0]);
            }
            e32VarA.c.close();
        } catch (Throwable th) {
            e32VarA.c.close();
            throw th;
        }
    }

    @Override // com.snap.camerakit.internal.cs1
    public final void a(final Object obj) {
        final Map map = this.c;
        final Class cls = this.d;
        final l2 l2Var = this.e;
        kj5 kj5VarK = ep4.f(new Runnable() { // from class: com.snap.camerakit.internal.vx4
            @Override // java.lang.Runnable
            public final void run() throws InterruptedException, IOException {
                xx4.c(map, cls, l2Var, obj);
            }
        }).k(this.a);
        nj1 nj1Var = this.b;
        final gy gyVar = this.f;
        final Class cls2 = this.d;
        v.a(kj5VarK, nj1Var, new jz4() { // from class: com.snap.camerakit.internal.wx4
            @Override // com.snap.camerakit.internal.jz4
            public final void run() {
                xx4.b(gyVar, cls2);
            }
        });
    }
}
