package xv;

import com.disney.hkdlprofile.HKDLProfileConfiguration;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
public final class g2 implements dl0.e<qm.i> {
    private final dl0.j<com.disney.wdpro.park.analytics.i> appInstanceIdProvider;
    private final dl0.j<HKDLProfileConfiguration> hKDLProfileConfigurationProvider;
    private final c2 module;
    private final dl0.j<com.disney.wdpro.commons.n> parkAppConfigurationProvider;

    private g2(c2 c2Var, dl0.j<com.disney.wdpro.park.analytics.i> jVar, dl0.j<HKDLProfileConfiguration> jVar2, dl0.j<com.disney.wdpro.commons.n> jVar3) {
        this.module = c2Var;
        this.appInstanceIdProvider = jVar;
        this.hKDLProfileConfigurationProvider = jVar2;
        this.parkAppConfigurationProvider = jVar3;
    }

    public static g2 a(c2 c2Var, dl0.j<com.disney.wdpro.park.analytics.i> jVar, dl0.j<HKDLProfileConfiguration> jVar2, dl0.j<com.disney.wdpro.commons.n> jVar3) {
        return new g2(c2Var, jVar, jVar2, jVar3);
    }

    public static qm.i c(c2 c2Var, com.disney.wdpro.park.analytics.i iVar, HKDLProfileConfiguration hKDLProfileConfiguration, com.disney.wdpro.commons.n nVar) {
        return (qm.i) dl0.i.e(c2Var.d(iVar, hKDLProfileConfiguration, nVar));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public qm.i get() {
        return c(this.module, (com.disney.wdpro.park.analytics.i) this.appInstanceIdProvider.get(), (HKDLProfileConfiguration) this.hKDLProfileConfigurationProvider.get(), (com.disney.wdpro.commons.n) this.parkAppConfigurationProvider.get());
    }
}
