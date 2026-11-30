package w00;

import android.content.Context;
import java.util.List;

/* JADX INFO: loaded from: hkdl-dex\classes8.dex */
public final class w2 implements dl0.e<com.disney.wdpro.httpclient.l.b> {
    private final dl0.j<List<com.disney.wdpro.httpclient.w>> appSpecificInterceptorsProvider;
    private final dl0.j<com.disney.wdpro.httpclient.e> connectivityInterceptorProvider;
    private final dl0.j<Context> contextProvider;
    private final dl0.j<qm.n> crashHelperProvider;
    private final dl0.j<so.a> localeProvider;
    private final k1 module;
    private final dl0.j<com.disney.wdpro.commons.n> parkAppConfigurationProvider;
    private final dl0.j<y20.u> secretConfigProvider;
    private final dl0.j<h20.d> speedInterceptorProvider;

    private w2(k1 k1Var, dl0.j<y20.u> jVar, dl0.j<so.a> jVar2, dl0.j<h20.d> jVar3, dl0.j<com.disney.wdpro.commons.n> jVar4, dl0.j<Context> jVar5, dl0.j<com.disney.wdpro.httpclient.e> jVar6, dl0.j<List<com.disney.wdpro.httpclient.w>> jVar7, dl0.j<qm.n> jVar8) {
        this.module = k1Var;
        this.secretConfigProvider = jVar;
        this.localeProvider = jVar2;
        this.speedInterceptorProvider = jVar3;
        this.parkAppConfigurationProvider = jVar4;
        this.contextProvider = jVar5;
        this.connectivityInterceptorProvider = jVar6;
        this.appSpecificInterceptorsProvider = jVar7;
        this.crashHelperProvider = jVar8;
    }

    public static w2 a(k1 k1Var, dl0.j<y20.u> jVar, dl0.j<so.a> jVar2, dl0.j<h20.d> jVar3, dl0.j<com.disney.wdpro.commons.n> jVar4, dl0.j<Context> jVar5, dl0.j<com.disney.wdpro.httpclient.e> jVar6, dl0.j<List<com.disney.wdpro.httpclient.w>> jVar7, dl0.j<qm.n> jVar8) {
        return new w2(k1Var, jVar, jVar2, jVar3, jVar4, jVar5, jVar6, jVar7, jVar8);
    }

    public static com.disney.wdpro.httpclient.l.b c(k1 k1Var, y20.u uVar, so.a aVar, h20.d dVar, com.disney.wdpro.commons.n nVar, Context context, com.disney.wdpro.httpclient.e eVar, List<com.disney.wdpro.httpclient.w> list, qm.n nVar2) {
        return (com.disney.wdpro.httpclient.l.b) dl0.i.e(k1Var.k0(uVar, aVar, dVar, nVar, context, eVar, list, nVar2));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public com.disney.wdpro.httpclient.l.b get() {
        return c(this.module, (y20.u) this.secretConfigProvider.get(), (so.a) this.localeProvider.get(), (h20.d) this.speedInterceptorProvider.get(), (com.disney.wdpro.commons.n) this.parkAppConfigurationProvider.get(), (Context) this.contextProvider.get(), (com.disney.wdpro.httpclient.e) this.connectivityInterceptorProvider.get(), (List) this.appSpecificInterceptorsProvider.get(), (qm.n) this.crashHelperProvider.get());
    }
}
