package com.disney.wdpro.sag.manual_enter_barcode;

import com.disney.wdpro.fnb.commons.k;
import com.disney.wdpro.profile_ui.identity.IdentityManager;
import com.disney.wdpro.sag.ScanAndGoSession;
import com.disney.wdpro.sag.base.ScanAndGoBaseFragment_MembersInjector;
import com.disney.wdpro.service.model.ProfileEnvironment;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes25.dex */
public final class ManualEnterCodeFragment_MembersInjector implements sk0.b<ManualEnterCodeFragment> {
    private final j<com.disney.wdpro.httpclient.authentication.f> authenticationManagerProvider;
    private final j<IdentityManager> identityManagerProvider;
    private final j<ProfileEnvironment> profileEnvironmentProvider;
    private final j<ScanAndGoSession> sessionProvider;
    private final j<k<ManualEnterCodeViewModel>> viewModelFactoryProvider;

    private ManualEnterCodeFragment_MembersInjector(j<IdentityManager> jVar, j<com.disney.wdpro.httpclient.authentication.f> jVar2, j<ProfileEnvironment> jVar3, j<ScanAndGoSession> jVar4, j<k<ManualEnterCodeViewModel>> jVar5) {
        this.identityManagerProvider = jVar;
        this.authenticationManagerProvider = jVar2;
        this.profileEnvironmentProvider = jVar3;
        this.sessionProvider = jVar4;
        this.viewModelFactoryProvider = jVar5;
    }

    public static sk0.b<ManualEnterCodeFragment> create(j<IdentityManager> jVar, j<com.disney.wdpro.httpclient.authentication.f> jVar2, j<ProfileEnvironment> jVar3, j<ScanAndGoSession> jVar4, j<k<ManualEnterCodeViewModel>> jVar5) {
        return new ManualEnterCodeFragment_MembersInjector(jVar, jVar2, jVar3, jVar4, jVar5);
    }

    public static void injectViewModelFactory(ManualEnterCodeFragment manualEnterCodeFragment, k<ManualEnterCodeViewModel> kVar) {
        manualEnterCodeFragment.viewModelFactory = kVar;
    }

    public void injectMembers(ManualEnterCodeFragment manualEnterCodeFragment) {
        ScanAndGoBaseFragment_MembersInjector.injectIdentityManager(manualEnterCodeFragment, (IdentityManager) this.identityManagerProvider.get());
        ScanAndGoBaseFragment_MembersInjector.injectAuthenticationManager(manualEnterCodeFragment, (com.disney.wdpro.httpclient.authentication.f) this.authenticationManagerProvider.get());
        ScanAndGoBaseFragment_MembersInjector.injectProfileEnvironment(manualEnterCodeFragment, (ProfileEnvironment) this.profileEnvironmentProvider.get());
        ScanAndGoBaseFragment_MembersInjector.injectSession(manualEnterCodeFragment, (ScanAndGoSession) this.sessionProvider.get());
        injectViewModelFactory(manualEnterCodeFragment, (k) this.viewModelFactoryProvider.get());
    }
}
