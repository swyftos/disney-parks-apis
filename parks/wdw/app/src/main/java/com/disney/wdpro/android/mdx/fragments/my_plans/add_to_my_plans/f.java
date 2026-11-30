package com.disney.wdpro.android.mdx.fragments.my_plans.add_to_my_plans;

import com.disney.wdpro.analytics.k;
import com.disney.wdpro.analytics.o;
import com.disney.wdpro.commons.config.LiveConfigurations;
import com.disney.wdpro.facilityui.viewmodels.s2;
import com.disney.wdpro.httpclient.authentication.AuthenticationManager;
import com.squareup.otto.StickyEventBus;
import java.util.Optional;
import jm0.j;

/* JADX INFO: loaded from: classes33.dex */
public final class f implements im0.b<e> {
    private final j<k> analyticsHelperProvider;
    private final j<dagger.android.f<Object>> androidInjectorProvider;
    private final j<AuthenticationManager> authenticationManagerProvider;
    private final j<StickyEventBus> busProvider;
    private final j<o> crashHelperProvider;
    private final j<LiveConfigurations> liveConfigurationsProvider;
    private final j<com.disney.wdpro.aligator.c.b> navigationListenerProvider;
    private final j<dn.c> screenReporterLifecycleObserverProvider;
    private final j<Optional<dn.b>> screenReporterProvider;
    private final j<s2> selectDateAndTimeViewModelProvider;

    public static void a(e eVar, LiveConfigurations liveConfigurations) {
        eVar.liveConfigurations = liveConfigurations;
    }

    public static void b(e eVar, s2 s2Var) {
        eVar.selectDateAndTimeViewModel = s2Var;
    }
}
