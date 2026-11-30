package com.disney.wdpro.sag.confirmation;

import com.disney.wdpro.commons.x;
import com.disney.wdpro.fnb.commons.k;
import com.disney.wdpro.httpclient.authentication.AuthenticationManager;
import com.disney.wdpro.profile_ui.identity.IdentityManager;
import com.disney.wdpro.sag.ScanAndGoSession;
import com.disney.wdpro.sag.base.ScanAndGoBaseFragment_MembersInjector;
import com.disney.wdpro.service.model.ProfileEnvironment;
import jm0.j;

/* JADX INFO: loaded from: classes27.dex */
public final class OrderConfirmationFragment_MembersInjector implements im0.b<OrderConfirmationFragment> {
    private final j<AuthenticationManager> authenticationManagerProvider;
    private final j<IdentityManager> identityManagerProvider;
    private final j<ProfileEnvironment> profileEnvironmentProvider;
    private final j<ScanAndGoSession> sessionProvider;
    private final j<x> timeProvider;
    private final j<k<OrderConfirmationViewModel>> viewModelFactoryProvider;

    private OrderConfirmationFragment_MembersInjector(j<IdentityManager> jVar, j<AuthenticationManager> jVar2, j<ProfileEnvironment> jVar3, j<ScanAndGoSession> jVar4, j<k<OrderConfirmationViewModel>> jVar5, j<x> jVar6) {
        this.identityManagerProvider = jVar;
        this.authenticationManagerProvider = jVar2;
        this.profileEnvironmentProvider = jVar3;
        this.sessionProvider = jVar4;
        this.viewModelFactoryProvider = jVar5;
        this.timeProvider = jVar6;
    }

    public static im0.b<OrderConfirmationFragment> create(j<IdentityManager> jVar, j<AuthenticationManager> jVar2, j<ProfileEnvironment> jVar3, j<ScanAndGoSession> jVar4, j<k<OrderConfirmationViewModel>> jVar5, j<x> jVar6) {
        return new OrderConfirmationFragment_MembersInjector(jVar, jVar2, jVar3, jVar4, jVar5, jVar6);
    }

    public static void injectTime(OrderConfirmationFragment orderConfirmationFragment, x xVar) {
        orderConfirmationFragment.time = xVar;
    }

    public static void injectViewModelFactory(OrderConfirmationFragment orderConfirmationFragment, k<OrderConfirmationViewModel> kVar) {
        orderConfirmationFragment.viewModelFactory = kVar;
    }

    public void injectMembers(OrderConfirmationFragment orderConfirmationFragment) {
        ScanAndGoBaseFragment_MembersInjector.injectIdentityManager(orderConfirmationFragment, (IdentityManager) this.identityManagerProvider.get());
        ScanAndGoBaseFragment_MembersInjector.injectAuthenticationManager(orderConfirmationFragment, (AuthenticationManager) this.authenticationManagerProvider.get());
        ScanAndGoBaseFragment_MembersInjector.injectProfileEnvironment(orderConfirmationFragment, (ProfileEnvironment) this.profileEnvironmentProvider.get());
        ScanAndGoBaseFragment_MembersInjector.injectSession(orderConfirmationFragment, (ScanAndGoSession) this.sessionProvider.get());
        injectViewModelFactory(orderConfirmationFragment, (k) this.viewModelFactoryProvider.get());
        injectTime(orderConfirmationFragment, (x) this.timeProvider.get());
    }
}
