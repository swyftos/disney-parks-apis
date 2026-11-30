package com.disney.wdpro.profile_ui.wallet;

import cl0.f;
import com.disney.wdpro.aligator.c;
import com.disney.wdpro.commons.g;
import com.disney.wdpro.httpclient.authentication.AuthenticationManager;
import com.disney.wdpro.profile_ui.ProfileConfiguration;
import com.disney.wdpro.profile_ui.wallet.web.WalletUIWebManager;
import com.squareup.otto.StickyEventBus;
import dl0.j;
import java.util.Optional;
import qm.n;

/* JADX INFO: loaded from: hkdl-dex\classes9.dex */
public final class ProfileWalletIdFragment_MembersInjector implements bl0.b<ProfileWalletIdFragment> {
    private final j<qm.j> analyticsHelperProvider;
    private final j<f<Object>> androidInjectorProvider;
    private final j<AuthenticationManager> authenticationManagerProvider;
    private final j<StickyEventBus> busProvider;
    private final j<n> crashHelperProvider;
    private final j<c.b> navigationListenerProvider;
    private final j<ProfileConfiguration> profileConfigurationProvider;
    private final j<zo.c> screenReporterLifecycleObserverProvider;
    private final j<Optional<zo.b>> screenReporterProvider;
    private final j<WalletUIWebManager> walletUIManagerProvider;

    private ProfileWalletIdFragment_MembersInjector(j<StickyEventBus> jVar, j<qm.j> jVar2, j<AuthenticationManager> jVar3, j<n> jVar4, j<c.b> jVar5, j<Optional<zo.b>> jVar6, j<zo.c> jVar7, j<f<Object>> jVar8, j<WalletUIWebManager> jVar9, j<ProfileConfiguration> jVar10) {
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

    public static bl0.b<ProfileWalletIdFragment> create(j<StickyEventBus> jVar, j<qm.j> jVar2, j<AuthenticationManager> jVar3, j<n> jVar4, j<c.b> jVar5, j<Optional<zo.b>> jVar6, j<zo.c> jVar7, j<f<Object>> jVar8, j<WalletUIWebManager> jVar9, j<ProfileConfiguration> jVar10) {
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
        g.a(profileWalletIdFragment, (qm.j) this.analyticsHelperProvider.get());
        g.c(profileWalletIdFragment, (AuthenticationManager) this.authenticationManagerProvider.get());
        g.e(profileWalletIdFragment, (n) this.crashHelperProvider.get());
        g.f(profileWalletIdFragment, (c.b) this.navigationListenerProvider.get());
        g.g(profileWalletIdFragment, (Optional) this.screenReporterProvider.get());
        g.h(profileWalletIdFragment, (zo.c) this.screenReporterLifecycleObserverProvider.get());
        g.b(profileWalletIdFragment, (f) this.androidInjectorProvider.get());
        injectWalletUIManager(profileWalletIdFragment, (WalletUIWebManager) this.walletUIManagerProvider.get());
        injectProfileConfiguration(profileWalletIdFragment, (ProfileConfiguration) this.profileConfigurationProvider.get());
    }
}
