package com.disney.wdpro.sag.store_list_uplift.presentation;

import com.disney.wdpro.httpclient.authentication.AuthenticationManager;
import com.disney.wdpro.profile_ui.identity.IdentityManager;
import com.disney.wdpro.sag.ScanAndGoSession;
import com.disney.wdpro.sag.base.ScanAndGoBaseFragment_MembersInjector;
import com.disney.wdpro.service.model.ProfileEnvironment;

/* JADX INFO: loaded from: classes27.dex */
public final class StoreListUpliftFragment_MembersInjector implements im0.b<StoreListUpliftFragment> {
    private final jm0.j<AuthenticationManager> authenticationManagerProvider;
    private final jm0.j<IdentityManager> identityManagerProvider;
    private final jm0.j<ProfileEnvironment> profileEnvironmentProvider;
    private final jm0.j<ScanAndGoSession> sessionProvider;
    private final jm0.j<StoreListUpliftViewModel> viewModelProvider;

    private StoreListUpliftFragment_MembersInjector(jm0.j<IdentityManager> jVar, jm0.j<AuthenticationManager> jVar2, jm0.j<ProfileEnvironment> jVar3, jm0.j<ScanAndGoSession> jVar4, jm0.j<StoreListUpliftViewModel> jVar5) {
        this.identityManagerProvider = jVar;
        this.authenticationManagerProvider = jVar2;
        this.profileEnvironmentProvider = jVar3;
        this.sessionProvider = jVar4;
        this.viewModelProvider = jVar5;
    }

    public static im0.b<StoreListUpliftFragment> create(jm0.j<IdentityManager> jVar, jm0.j<AuthenticationManager> jVar2, jm0.j<ProfileEnvironment> jVar3, jm0.j<ScanAndGoSession> jVar4, jm0.j<StoreListUpliftViewModel> jVar5) {
        return new StoreListUpliftFragment_MembersInjector(jVar, jVar2, jVar3, jVar4, jVar5);
    }

    public static void injectViewModel(StoreListUpliftFragment storeListUpliftFragment, StoreListUpliftViewModel storeListUpliftViewModel) {
        storeListUpliftFragment.viewModel = storeListUpliftViewModel;
    }

    public void injectMembers(StoreListUpliftFragment storeListUpliftFragment) {
        ScanAndGoBaseFragment_MembersInjector.injectIdentityManager(storeListUpliftFragment, (IdentityManager) this.identityManagerProvider.get());
        ScanAndGoBaseFragment_MembersInjector.injectAuthenticationManager(storeListUpliftFragment, (AuthenticationManager) this.authenticationManagerProvider.get());
        ScanAndGoBaseFragment_MembersInjector.injectProfileEnvironment(storeListUpliftFragment, (ProfileEnvironment) this.profileEnvironmentProvider.get());
        ScanAndGoBaseFragment_MembersInjector.injectSession(storeListUpliftFragment, (ScanAndGoSession) this.sessionProvider.get());
        injectViewModel(storeListUpliftFragment, (StoreListUpliftViewModel) this.viewModelProvider.get());
    }
}
