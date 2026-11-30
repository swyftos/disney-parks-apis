package ls;

import android.content.Context;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
public final class i implements dl0.e<com.disney.wdpro.commons.deeplink.x> {
    private final dl0.j<Context> contextProvider;
    private final dl0.j<js.m> facilityRepositoryProvider;
    private final d module;

    private i(d dVar, dl0.j<Context> jVar, dl0.j<js.m> jVar2) {
        this.module = dVar;
        this.contextProvider = jVar;
        this.facilityRepositoryProvider = jVar2;
    }

    public static i a(d dVar, dl0.j<Context> jVar, dl0.j<js.m> jVar2) {
        return new i(dVar, jVar, jVar2);
    }

    public static com.disney.wdpro.commons.deeplink.x c(d dVar, Context context, bl0.a<js.m> aVar) {
        return (com.disney.wdpro.commons.deeplink.x) dl0.i.e(dVar.f(context, aVar));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public com.disney.wdpro.commons.deeplink.x get() {
        return c(this.module, (Context) this.contextProvider.get(), dl0.d.b(this.facilityRepositoryProvider));
    }
}
