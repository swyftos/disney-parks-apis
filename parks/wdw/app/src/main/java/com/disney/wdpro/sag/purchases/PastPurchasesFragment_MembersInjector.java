package com.disney.wdpro.sag.purchases;

import com.disney.wdpro.fnb.commons.k;
import com.disney.wdpro.httpclient.authentication.AuthenticationManager;
import com.disney.wdpro.profile_ui.identity.IdentityManager;
import com.disney.wdpro.sag.ScanAndGoSession;
import com.disney.wdpro.sag.base.ScanAndGoBaseFragment_MembersInjector;
import com.disney.wdpro.sag.purchases.adapter.ScanAndGoPastOrderAdapter;
import com.disney.wdpro.service.model.ProfileEnvironment;
import jm0.j;

/* JADX INFO: loaded from: classes27.dex */
public final class PastPurchasesFragment_MembersInjector implements im0.b<PastPurchasesFragment> {
    private final j<AuthenticationManager> authenticationManagerProvider;
    private final j<IdentityManager> identityManagerProvider;
    private final j<ScanAndGoPastOrderAdapter> ordersAdapterProvider;
    private final j<ProfileEnvironment> profileEnvironmentProvider;
    private final j<ScanAndGoSession> sessionProvider;
    private final j<k<PastPurchasesViewModel>> viewModelFactoryProvider;

    private PastPurchasesFragment_MembersInjector(j<IdentityManager> jVar, j<AuthenticationManager> jVar2, j<ProfileEnvironment> jVar3, j<ScanAndGoSession> jVar4, j<k<PastPurchasesViewModel>> jVar5, j<ScanAndGoPastOrderAdapter> jVar6) {
        this.identityManagerProvider = jVar;
        this.authenticationManagerProvider = jVar2;
        this.profileEnvironmentProvider = jVar3;
        this.sessionProvider = jVar4;
        this.viewModelFactoryProvider = jVar5;
        this.ordersAdapterProvider = jVar6;
    }

    public static im0.b<PastPurchasesFragment> create(j<IdentityManager> jVar, j<AuthenticationManager> jVar2, j<ProfileEnvironment> jVar3, j<ScanAndGoSession> jVar4, j<k<PastPurchasesViewModel>> jVar5, j<ScanAndGoPastOrderAdapter> jVar6) {
        return new PastPurchasesFragment_MembersInjector(jVar, jVar2, jVar3, jVar4, jVar5, jVar6);
    }

    public static void injectOrdersAdapter(PastPurchasesFragment pastPurchasesFragment, ScanAndGoPastOrderAdapter scanAndGoPastOrderAdapter) {
        pastPurchasesFragment.ordersAdapter = scanAndGoPastOrderAdapter;
    }

    public static void injectViewModelFactory(PastPurchasesFragment pastPurchasesFragment, k<PastPurchasesViewModel> kVar) {
        pastPurchasesFragment.viewModelFactory = kVar;
    }

    public void injectMembers(PastPurchasesFragment pastPurchasesFragment) {
        ScanAndGoBaseFragment_MembersInjector.injectIdentityManager(pastPurchasesFragment, (IdentityManager) this.identityManagerProvider.get());
        ScanAndGoBaseFragment_MembersInjector.injectAuthenticationManager(pastPurchasesFragment, (AuthenticationManager) this.authenticationManagerProvider.get());
        ScanAndGoBaseFragment_MembersInjector.injectProfileEnvironment(pastPurchasesFragment, (ProfileEnvironment) this.profileEnvironmentProvider.get());
        ScanAndGoBaseFragment_MembersInjector.injectSession(pastPurchasesFragment, (ScanAndGoSession) this.sessionProvider.get());
        injectViewModelFactory(pastPurchasesFragment, (k) this.viewModelFactoryProvider.get());
        injectOrdersAdapter(pastPurchasesFragment, (ScanAndGoPastOrderAdapter) this.ordersAdapterProvider.get());
    }
}
