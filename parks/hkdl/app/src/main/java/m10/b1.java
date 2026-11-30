package m10;

import android.content.Context;

/* JADX INFO: loaded from: hkdl-dex\classes8.dex */
public final class b1 implements dl0.e<a1> {
    private final dl0.j<Context> contextProvider;
    private final dl0.j<com.disney.wdpro.commons.n> parkAppConfigurationProvider;

    private b1(dl0.j<Context> jVar, dl0.j<com.disney.wdpro.commons.n> jVar2) {
        this.contextProvider = jVar;
        this.parkAppConfigurationProvider = jVar2;
    }

    public static b1 a(dl0.j<Context> jVar, dl0.j<com.disney.wdpro.commons.n> jVar2) {
        return new b1(jVar, jVar2);
    }

    public static a1 c(Context context, com.disney.wdpro.commons.n nVar) {
        return new a1(context, nVar);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public a1 get() {
        return c((Context) this.contextProvider.get(), (com.disney.wdpro.commons.n) this.parkAppConfigurationProvider.get());
    }
}
