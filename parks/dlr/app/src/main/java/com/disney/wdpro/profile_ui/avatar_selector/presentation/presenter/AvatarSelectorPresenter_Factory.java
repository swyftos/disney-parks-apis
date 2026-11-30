package com.disney.wdpro.profile_ui.avatar_selector.presentation.presenter;

import com.disney.wdpro.analytics.k;
import com.disney.wdpro.httpclient.authentication.f;
import com.disney.wdpro.profile_ui.manager.ProfileManager;
import com.squareup.otto.Bus;
import kotlinx.coroutines.l0;
import tk0.e;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes22.dex */
public final class AvatarSelectorPresenter_Factory implements e<AvatarSelectorPresenter> {
    private final j<k> analyticsHelperProvider;
    private final j<f> authenticationManagerProvider;
    private final j<Bus> busProvider;
    private final j<l0> ioDispatcherProvider;
    private final j<l0> mainDispatcherProvider;
    private final j<ProfileManager> profileManagerProvider;

    private AvatarSelectorPresenter_Factory(j<Bus> jVar, j<f> jVar2, j<ProfileManager> jVar3, j<k> jVar4, j<l0> jVar5, j<l0> jVar6) {
        this.busProvider = jVar;
        this.authenticationManagerProvider = jVar2;
        this.profileManagerProvider = jVar3;
        this.analyticsHelperProvider = jVar4;
        this.ioDispatcherProvider = jVar5;
        this.mainDispatcherProvider = jVar6;
    }

    public static AvatarSelectorPresenter_Factory create(j<Bus> jVar, j<f> jVar2, j<ProfileManager> jVar3, j<k> jVar4, j<l0> jVar5, j<l0> jVar6) {
        return new AvatarSelectorPresenter_Factory(jVar, jVar2, jVar3, jVar4, jVar5, jVar6);
    }

    public static AvatarSelectorPresenter newInstance(Bus bus, f fVar, ProfileManager profileManager, k kVar, l0 l0Var, l0 l0Var2) {
        return new AvatarSelectorPresenter(bus, fVar, profileManager, kVar, l0Var, l0Var2);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public AvatarSelectorPresenter m500get() {
        return newInstance((Bus) this.busProvider.get(), (f) this.authenticationManagerProvider.get(), (ProfileManager) this.profileManagerProvider.get(), (k) this.analyticsHelperProvider.get(), (l0) this.ioDispatcherProvider.get(), (l0) this.mainDispatcherProvider.get());
    }
}
