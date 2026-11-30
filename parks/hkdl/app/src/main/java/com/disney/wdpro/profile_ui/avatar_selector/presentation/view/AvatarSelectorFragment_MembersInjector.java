package com.disney.wdpro.profile_ui.avatar_selector.presentation.view;

import bl0.b;
import cl0.f;
import com.disney.wdpro.aligator.c;
import com.disney.wdpro.commons.g;
import com.disney.wdpro.httpclient.authentication.AuthenticationManager;
import com.disney.wdpro.profile_ui.avatar_selector.presentation.presenter.AvatarSelectorPresenter;
import com.squareup.otto.StickyEventBus;
import dl0.j;
import java.util.Optional;
import qm.n;

/* JADX INFO: loaded from: hkdl-dex\classes9.dex */
public final class AvatarSelectorFragment_MembersInjector implements b<AvatarSelectorFragment> {
    private final j<qm.j> analyticsHelperProvider;
    private final j<f<Object>> androidInjectorProvider;
    private final j<AuthenticationManager> authenticationManagerProvider;
    private final j<StickyEventBus> busProvider;
    private final j<n> crashHelperProvider;
    private final j<c.b> navigationListenerProvider;
    private final j<AvatarSelectorPresenter> presenterProvider;
    private final j<zo.c> screenReporterLifecycleObserverProvider;
    private final j<Optional<zo.b>> screenReporterProvider;

    private AvatarSelectorFragment_MembersInjector(j<StickyEventBus> jVar, j<qm.j> jVar2, j<AuthenticationManager> jVar3, j<n> jVar4, j<c.b> jVar5, j<Optional<zo.b>> jVar6, j<zo.c> jVar7, j<f<Object>> jVar8, j<AvatarSelectorPresenter> jVar9) {
        this.busProvider = jVar;
        this.analyticsHelperProvider = jVar2;
        this.authenticationManagerProvider = jVar3;
        this.crashHelperProvider = jVar4;
        this.navigationListenerProvider = jVar5;
        this.screenReporterProvider = jVar6;
        this.screenReporterLifecycleObserverProvider = jVar7;
        this.androidInjectorProvider = jVar8;
        this.presenterProvider = jVar9;
    }

    public static b<AvatarSelectorFragment> create(j<StickyEventBus> jVar, j<qm.j> jVar2, j<AuthenticationManager> jVar3, j<n> jVar4, j<c.b> jVar5, j<Optional<zo.b>> jVar6, j<zo.c> jVar7, j<f<Object>> jVar8, j<AvatarSelectorPresenter> jVar9) {
        return new AvatarSelectorFragment_MembersInjector(jVar, jVar2, jVar3, jVar4, jVar5, jVar6, jVar7, jVar8, jVar9);
    }

    public static void injectPresenter(AvatarSelectorFragment avatarSelectorFragment, AvatarSelectorPresenter avatarSelectorPresenter) {
        avatarSelectorFragment.presenter = avatarSelectorPresenter;
    }

    public void injectMembers(AvatarSelectorFragment avatarSelectorFragment) {
        g.d(avatarSelectorFragment, (StickyEventBus) this.busProvider.get());
        g.a(avatarSelectorFragment, (qm.j) this.analyticsHelperProvider.get());
        g.c(avatarSelectorFragment, (AuthenticationManager) this.authenticationManagerProvider.get());
        g.e(avatarSelectorFragment, (n) this.crashHelperProvider.get());
        g.f(avatarSelectorFragment, (c.b) this.navigationListenerProvider.get());
        g.g(avatarSelectorFragment, (Optional) this.screenReporterProvider.get());
        g.h(avatarSelectorFragment, (zo.c) this.screenReporterLifecycleObserverProvider.get());
        g.b(avatarSelectorFragment, (f) this.androidInjectorProvider.get());
        injectPresenter(avatarSelectorFragment, (AvatarSelectorPresenter) this.presenterProvider.get());
    }
}
