package com.disney.wdpro.profile_ui.wallet;

import com.disney.wdpro.aligator.c;
import com.disney.wdpro.analytics.k;
import com.disney.wdpro.analytics.o;
import com.disney.wdpro.commons.g;
import com.disney.wdpro.profile_ui.ProfileConfiguration;
import com.disney.wdpro.profile_ui.wallet.web.WalletUIWebManager;
import com.squareup.otto.StickyEventBus;
import dagger.android.f;
import java.util.Optional;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes22.dex */
public final class ProfileWalletIdFragment_MembersInjector implements sk0.b<ProfileWalletIdFragment> {
    private final j<k> analyticsHelperProvider;
    private final j<f<Object>> androidInjectorProvider;
    private final j<com.disney.wdpro.httpclient.authentication.f> authenticationManagerProvider;
    private final j<StickyEventBus> busProvider;
    private final j<o> crashHelperProvider;
    private final j<c.b> navigationListenerProvider;
    private final j<ProfileConfiguration> profileConfigurationProvider;
    private final j<km.c> screenReporterLifecycleObserverProvider;
    private final j<Optional<km.b>> screenReporterProvider;
    private final j<WalletUIWebManager> walletUIManagerProvider;

    private ProfileWalletIdFragment_MembersInjector(j<StickyEventBus> jVar, j<k> jVar2, j<com.disney.wdpro.httpclient.authentication.f> jVar3, j<o> jVar4, j<c.b> jVar5, j<Optional<km.b>> jVar6, j<km.c> jVar7, j<f<Object>> jVar8, j<WalletUIWebManager> jVar9, j<ProfileConfiguration> jVar10) {
        this.busProvider = jVar;
        this.analyticsHelperProvider = jVar2;
        this.authenticationManagerProvider = jVar3;
        this.crashHelperProvider = jVar4;
        this.navigationListenerProvider = jVar5;
        this.screenReporterProvider = jVar6;
        this.screenReporterLifecycleObserverProvider = jVar7;
        this.androidInjectorProvider = jVar8;
        this.walletUIManagerProvider = jVar9;
        this.profileConfigurationProvider = jVar10;
    }

    public static sk0.b<ProfileWalletIdFragment> create(j<StickyEventBus> jVar, j<k> jVar2, j<com.disney.wdpro.httpclient.authentication.f> jVar3, j<o> jVar4, j<c.b> jVar5, j<Optional<km.b>> jVar6, j<km.c> jVar7, j<f<Object>> jVar8, j<WalletUIWebManager> jVar9, j<ProfileConfiguration> jVar10) {
        return new ProfileWalletIdFragment_MembersInjector(jVar, jVar2, jVar3, jVar4, jVar5, jVar6, jVar7, jVar8, jVar9, jVar10);
    }

    public static void injectProfileConfiguration(ProfileWalletIdFragment profileWalletIdFragment, ProfileConfiguration profileConfiguration) {
        profileWalletIdFragment.profileConfiguration = profileConfiguration;
    }

    public static void injectWalletUIManager(ProfileWalletIdFragment profileWalletIdFragment, WalletUIWebManager walletUIWebManager) {
        profileWalletIdFragment.walletUIManager = walletUIWebManager;
    }

    public void injectMembers(ProfileWalletIdFragment profileWalletIdFragment) {
        g.d(profileWalletIdFragment, (StickyEventBus) this.busProvider.get());
        g.a(profileWalletIdFragment, (k) this.analyticsHelperProvider.get());
        g.c(profileWalletIdFragment, (com.disney.wdpro.httpclient.authentication.f) this.authenticationManagerProvider.get());
        g.e(profileWalletIdFragment, (o) this.crashHelperProvider.get());
        g.f(profileWalletIdFragment, (c.b) this.navigationListenerProvider.get());
        g.g(profileWalletIdFragment, (Optional) this.screenReporterProvider.get());
        g.h(profileWalletIdFragment, (km.c) this.screenReporterLifecycleObserverProvider.get());
        g.b(profileWalletIdFragment, (f) this.androidInjectorProvider.get());
        injectWalletUIManager(profileWalletIdFragment, (WalletUIWebManager) this.walletUIManagerProvider.get());
        injectProfileConfiguration(profileWalletIdFragment, (ProfileConfiguration) this.profileConfigurationProvider.get());
    }
}
