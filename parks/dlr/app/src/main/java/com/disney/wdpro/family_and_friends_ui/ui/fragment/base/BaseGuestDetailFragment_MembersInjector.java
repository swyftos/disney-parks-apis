package com.disney.wdpro.family_and_friends_ui.ui.fragment.base;

import com.disney.wdpro.aligator.c;
import com.disney.wdpro.analytics.k;
import com.disney.wdpro.analytics.o;
import com.disney.wdpro.commons.g;
import com.disney.wdpro.family_and_friends_ui.manager.FriendManager;
import com.squareup.otto.StickyEventBus;
import dagger.android.f;
import java.util.Optional;
import sk0.b;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes35.dex */
public final class BaseGuestDetailFragment_MembersInjector implements b<BaseGuestDetailFragment> {
    private final j<k> analyticsHelperProvider;
    private final j<f<Object>> androidInjectorProvider;
    private final j<com.disney.wdpro.httpclient.authentication.f> authenticationManagerProvider;
    private final j<StickyEventBus> busProvider;
    private final j<o> crashHelperProvider;
    private final j<FriendManager> friendManagerProvider;
    private final j<c.b> navigationListenerProvider;
    private final j<km.c> screenReporterLifecycleObserverProvider;
    private final j<Optional<km.b>> screenReporterProvider;

    private BaseGuestDetailFragment_MembersInjector(j<StickyEventBus> jVar, j<k> jVar2, j<com.disney.wdpro.httpclient.authentication.f> jVar3, j<o> jVar4, j<c.b> jVar5, j<Optional<km.b>> jVar6, j<km.c> jVar7, j<f<Object>> jVar8, j<FriendManager> jVar9) {
        this.busProvider = jVar;
        this.analyticsHelperProvider = jVar2;
        this.authenticationManagerProvider = jVar3;
        this.crashHelperProvider = jVar4;
        this.navigationListenerProvider = jVar5;
        this.screenReporterProvider = jVar6;
        this.screenReporterLifecycleObserverProvider = jVar7;
        this.androidInjectorProvider = jVar8;
        this.friendManagerProvider = jVar9;
    }

    public static b<BaseGuestDetailFragment> create(j<StickyEventBus> jVar, j<k> jVar2, j<com.disney.wdpro.httpclient.authentication.f> jVar3, j<o> jVar4, j<c.b> jVar5, j<Optional<km.b>> jVar6, j<km.c> jVar7, j<f<Object>> jVar8, j<FriendManager> jVar9) {
        return new BaseGuestDetailFragment_MembersInjector(jVar, jVar2, jVar3, jVar4, jVar5, jVar6, jVar7, jVar8, jVar9);
    }

    public static void injectFriendManager(BaseGuestDetailFragment baseGuestDetailFragment, FriendManager friendManager) {
        baseGuestDetailFragment.friendManager = friendManager;
    }

    public void injectMembers(BaseGuestDetailFragment baseGuestDetailFragment) {
        g.d(baseGuestDetailFragment, (StickyEventBus) this.busProvider.get());
        g.a(baseGuestDetailFragment, (k) this.analyticsHelperProvider.get());
        g.c(baseGuestDetailFragment, (com.disney.wdpro.httpclient.authentication.f) this.authenticationManagerProvider.get());
        g.e(baseGuestDetailFragment, (o) this.crashHelperProvider.get());
        g.f(baseGuestDetailFragment, (c.b) this.navigationListenerProvider.get());
        g.g(baseGuestDetailFragment, (Optional) this.screenReporterProvider.get());
        g.h(baseGuestDetailFragment, (km.c) this.screenReporterLifecycleObserverProvider.get());
        g.b(baseGuestDetailFragment, (f) this.androidInjectorProvider.get());
        injectFriendManager(baseGuestDetailFragment, (FriendManager) this.friendManagerProvider.get());
    }
}
