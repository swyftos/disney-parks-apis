package xv;

import android.content.Context;
import com.disney.hkdlprofile.HKDLProfileConfiguration;
import com.squareup.otto.StickyEventBus;
import java.util.Optional;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
public final class o5 implements dl0.e<ew.d> {
    private final dl0.j<pv.c> adobeAJOAuthListenerProvider;
    private final dl0.j<pv.a> brazeOAuthListenerProvider;
    private final dl0.j<StickyEventBus> busProvider;
    private final dl0.j<Context> contextProvider;
    private final dl0.j<Optional<com.disney.wdpro.dash.dash_secure.h>> dashSecureManagerProvider;
    private final dl0.j<HKDLProfileConfiguration> hKDLProfileConfigurationProvider;
    private final e5 module;
    private final dl0.j<h10.l> screenReporterOAuthListenerProvider;

    private o5(e5 e5Var, dl0.j<Context> jVar, dl0.j<StickyEventBus> jVar2, dl0.j<HKDLProfileConfiguration> jVar3, dl0.j<pv.c> jVar4, dl0.j<pv.a> jVar5, dl0.j<Optional<com.disney.wdpro.dash.dash_secure.h>> jVar6, dl0.j<h10.l> jVar7) {
        this.module = e5Var;
        this.contextProvider = jVar;
        this.busProvider = jVar2;
        this.hKDLProfileConfigurationProvider = jVar3;
        this.adobeAJOAuthListenerProvider = jVar4;
        this.brazeOAuthListenerProvider = jVar5;
        this.dashSecureManagerProvider = jVar6;
        this.screenReporterOAuthListenerProvider = jVar7;
    }

    public static o5 a(e5 e5Var, dl0.j<Context> jVar, dl0.j<StickyEventBus> jVar2, dl0.j<HKDLProfileConfiguration> jVar3, dl0.j<pv.c> jVar4, dl0.j<pv.a> jVar5, dl0.j<Optional<com.disney.wdpro.dash.dash_secure.h>> jVar6, dl0.j<h10.l> jVar7) {
        return new o5(e5Var, jVar, jVar2, jVar3, jVar4, jVar5, jVar6, jVar7);
    }

    public static ew.d c(e5 e5Var, Context context, StickyEventBus stickyEventBus, HKDLProfileConfiguration hKDLProfileConfiguration, pv.c cVar, pv.a aVar, Optional<com.disney.wdpro.dash.dash_secure.h> optional, h10.l lVar) {
        return (ew.d) dl0.i.e(e5Var.j(context, stickyEventBus, hKDLProfileConfiguration, cVar, aVar, optional, lVar));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public ew.d get() {
        return c(this.module, (Context) this.contextProvider.get(), (StickyEventBus) this.busProvider.get(), (HKDLProfileConfiguration) this.hKDLProfileConfigurationProvider.get(), (pv.c) this.adobeAJOAuthListenerProvider.get(), (pv.a) this.brazeOAuthListenerProvider.get(), (Optional) this.dashSecureManagerProvider.get(), (h10.l) this.screenReporterOAuthListenerProvider.get());
    }
}
