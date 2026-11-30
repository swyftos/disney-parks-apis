package com.disney.wdpro.profile_ui.avatar_selector.presentation.view;

import com.disney.wdpro.aligator.c;
import com.disney.wdpro.analytics.k;
import com.disney.wdpro.analytics.o;
import com.disney.wdpro.commons.g;
import com.disney.wdpro.profile_ui.avatar_selector.presentation.presenter.AvatarSelectorPresenter;
import com.squareup.otto.StickyEventBus;
import dagger.android.f;
import java.util.Optional;
import sk0.b;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes22.dex */
public final class AvatarSelectorFragment_MembersInjector implements b<AvatarSelectorFragment> {
    private final j<k> analyticsHelperProvider;
    private final j<f<Object>> androidInjectorProvider;
    private final j<com.disney.wdpro.httpclient.authentication.f> authenticationManagerProvider;
    private final j<StickyEventBus> busProvider;
    private final j<o> crashHelperProvider;
    private final j<c.b> navigationListenerProvider;
    private final j<AvatarSelectorPresenter> presenterProvider;
    private final j<km.c> screenReporterLifecycleObserverProvider;
    private final j<Optional<km.b>> screenReporterProvider;

    private AvatarSelectorFragment_MembersInjector(j<StickyEventBus> jVar, j<k> jVar2, j<com.disney.wdpro.httpclient.authentication.f> jVar3, j<o> jVar4, j<c.b> jVar5, j<Optional<km.b>> jVar6, j<km.c> jVar7, j<f<Object>> jVar8, j<AvatarSelectorPresenter> jVar9) {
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

    public static b<AvatarSelectorFragment> create(j<StickyEventBus> jVar, j<k> jVar2, j<com.disney.wdpro.httpclient.authentication.f> jVar3, j<o> jVar4, j<c.b> jVar5, j<Optional<km.b>> jVar6, j<km.c> jVar7, j<f<Object>> jVar8, j<AvatarSelectorPresenter> jVar9) {
        return new AvatarSelectorFragment_MembersInjector(jVar, jVar2, jVar3, jVar4, jVar5, jVar6, jVar7, jVar8, jVar9);
    }

    public static void injectPresenter(AvatarSelectorFragment avatarSelectorFragment, AvatarSelectorPresenter avatarSelectorPresenter) {
        avatarSelectorFragment.presenter = avatarSelectorPresenter;
    }

    public void injectMembers(AvatarSelectorFragment avatarSelectorFragment) {
        g.d(avatarSelectorFragment, (StickyEventBus) this.busProvider.get());
        g.a(avatarSelectorFragment, (k) this.analyticsHelperProvider.get());
        g.c(avatarSelectorFragment, (com.disney.wdpro.httpclient.authentication.f) this.authenticationManagerProvider.get());
        g.e(avatarSelectorFragment, (o) this.crashHelperProvider.get());
        g.f(avatarSelectorFragment, (c.b) this.navigationListenerProvider.get());
        g.g(avatarSelectorFragment, (Optional) this.screenReporterProvider.get());
        g.h(avatarSelectorFragment, (km.c) this.screenReporterLifecycleObserverProvider.get());
        g.b(avatarSelectorFragment, (f) this.androidInjectorProvider.get());
        injectPresenter(avatarSelectorFragment, (AvatarSelectorPresenter) this.presenterProvider.get());
    }
}
