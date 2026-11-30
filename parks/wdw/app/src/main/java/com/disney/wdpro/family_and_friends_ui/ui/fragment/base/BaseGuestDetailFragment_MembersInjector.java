package com.disney.wdpro.family_and_friends_ui.ui.fragment.base;

import com.disney.wdpro.aligator.c;
import com.disney.wdpro.analytics.k;
import com.disney.wdpro.analytics.o;
import com.disney.wdpro.commons.g;
import com.disney.wdpro.family_and_friends_ui.manager.FriendManager;
import com.disney.wdpro.httpclient.authentication.AuthenticationManager;
import com.squareup.otto.StickyEventBus;
import dagger.android.f;
import im0.b;
import java.util.Optional;
import jm0.j;

/* JADX INFO: loaded from: classes4.dex */
public final class BaseGuestDetailFragment_MembersInjector implements b<BaseGuestDetailFragment> {
    private final j<k> analyticsHelperProvider;
    private final j<f<Object>> androidInjectorProvider;
    private final j<AuthenticationManager> authenticationManagerProvider;
    private final j<StickyEventBus> busProvider;
    private final j<o> crashHelperProvider;
    private final j<FriendManager> friendManagerProvider;
    private final j<c.b> navigationListenerProvider;
    private final j<dn.c> screenReporterLifecycleObserverProvider;
    private final j<Optional<dn.b>> screenReporterProvider;

    private BaseGuestDetailFragment_MembersInjector(j<StickyEventBus> jVar, j<k> jVar2, j<AuthenticationManager> jVar3, j<o> jVar4, j<c.b> jVar5, j<Optional<dn.b>> jVar6, j<dn.c> jVar7, j<f<Object>> jVar8, j<FriendManager> jVar9) {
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

    public static b<BaseGuestDetailFragment> create(j<StickyEventBus> jVar, j<k> jVar2, j<AuthenticationManager> jVar3, j<o> jVar4, j<c.b> jVar5, j<Optional<dn.b>> jVar6, j<dn.c> jVar7, j<f<Object>> jVar8, j<FriendManager> jVar9) {
        return new BaseGuestDetailFragment_MembersInjector(jVar, jVar2, jVar3, jVar4, jVar5, jVar6, jVar7, jVar8, jVar9);
    }

    public static void injectFriendManager(BaseGuestDetailFragment baseGuestDetailFragment, FriendManager friendManager) {
        baseGuestDetailFragment.friendManager = friendManager;
    }

    public void injectMembers(BaseGuestDetailFragment baseGuestDetailFragment) {
        g.d(baseGuestDetailFragment, (StickyEventBus) this.busProvider.get());
        g.a(baseGuestDetailFragment, (k) this.analyticsHelperProvider.get());
        g.c(baseGuestDetailFragment, (AuthenticationManager) this.authenticationManagerProvider.get());
        g.e(baseGuestDetailFragment, (o) this.crashHelperProvider.get());
        g.f(baseGuestDetailFragment, (c.b) this.navigationListenerProvider.get());
        g.g(baseGuestDetailFragment, (Optional) this.screenReporterProvider.get());
        g.h(baseGuestDetailFragment, (dn.c) this.screenReporterLifecycleObserverProvider.get());
        g.b(baseGuestDetailFragment, (f) this.androidInjectorProvider.get());
        injectFriendManager(baseGuestDetailFragment, (FriendManager) this.friendManagerProvider.get());
    }
}
