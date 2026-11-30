package xv;

import android.content.Context;
import com.disney.wdpro.commons.config.Vendomatic;
import com.disney.wdpro.commons.config.api.RemoteConfigProvider;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
public final class a4 implements dl0.e<Vendomatic> {
    private final dl0.j<bp.a> appVersionUtilsProvider;
    private final dl0.j<Context> contextProvider;
    private final dl0.j<ap.a> decryptionHandlerProvider;
    private final c2 module;
    private final dl0.j<com.disney.wdpro.commons.n> parkAppConfigurationProvider;
    private final dl0.j<y20.t> parkLibEnvironmentProvider;
    private final dl0.j<RemoteConfigProvider> remoteConfigProvider;

    private a4(c2 c2Var, dl0.j<Context> jVar, dl0.j<com.disney.wdpro.commons.n> jVar2, dl0.j<y20.t> jVar3, dl0.j<bp.a> jVar4, dl0.j<ap.a> jVar5, dl0.j<RemoteConfigProvider> jVar6) {
        this.module = c2Var;
        this.contextProvider = jVar;
        this.parkAppConfigurationProvider = jVar2;
        this.parkLibEnvironmentProvider = jVar3;
        this.appVersionUtilsProvider = jVar4;
        this.decryptionHandlerProvider = jVar5;
        this.remoteConfigProvider = jVar6;
    }

    public static a4 a(c2 c2Var, dl0.j<Context> jVar, dl0.j<com.disney.wdpro.commons.n> jVar2, dl0.j<y20.t> jVar3, dl0.j<bp.a> jVar4, dl0.j<ap.a> jVar5, dl0.j<RemoteConfigProvider> jVar6) {
        return new a4(c2Var, jVar, jVar2, jVar3, jVar4, jVar5, jVar6);
    }

    public static Vendomatic c(c2 c2Var, Context context, com.disney.wdpro.commons.n nVar, y20.t tVar, bp.a aVar, ap.a aVar2, RemoteConfigProvider remoteConfigProvider) {
        return (Vendomatic) dl0.i.e(c2Var.X(context, nVar, tVar, aVar, aVar2, remoteConfigProvider));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public Vendomatic get() {
        return c(this.module, (Context) this.contextProvider.get(), (com.disney.wdpro.commons.n) this.parkAppConfigurationProvider.get(), (y20.t) this.parkLibEnvironmentProvider.get(), (bp.a) this.appVersionUtilsProvider.get(), (ap.a) this.decryptionHandlerProvider.get(), (RemoteConfigProvider) this.remoteConfigProvider.get());
    }
}
