package xv;

import android.content.Context;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
public final class p2 implements dl0.e<c10.c> {
    private final dl0.j<Context> contextProvider;
    private final dl0.j<c10.b> environmentProvider;
    private final dl0.j<b30.k> geofencePolygonVerticesProvider;
    private final c2 module;

    private p2(c2 c2Var, dl0.j<c10.b> jVar, dl0.j<Context> jVar2, dl0.j<b30.k> jVar3) {
        this.module = c2Var;
        this.environmentProvider = jVar;
        this.contextProvider = jVar2;
        this.geofencePolygonVerticesProvider = jVar3;
    }

    public static p2 a(c2 c2Var, dl0.j<c10.b> jVar, dl0.j<Context> jVar2, dl0.j<b30.k> jVar3) {
        return new p2(c2Var, jVar, jVar2, jVar3);
    }

    public static c10.c c(c2 c2Var, c10.b bVar, Context context, b30.k kVar) {
        return (c10.c) dl0.i.e(c2Var.m(bVar, context, kVar));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public c10.c get() {
        return c(this.module, (c10.b) this.environmentProvider.get(), (Context) this.contextProvider.get(), (b30.k) this.geofencePolygonVerticesProvider.get());
    }
}
