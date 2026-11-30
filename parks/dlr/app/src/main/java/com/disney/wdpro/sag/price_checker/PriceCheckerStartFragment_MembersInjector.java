package com.disney.wdpro.sag.price_checker;

import com.disney.wdpro.fnb.commons.k;
import com.disney.wdpro.profile_ui.identity.IdentityManager;
import com.disney.wdpro.sag.ScanAndGoSession;
import com.disney.wdpro.sag.base.ScanAndGoBaseFragment_MembersInjector;
import com.disney.wdpro.service.model.ProfileEnvironment;
import javax.inject.Named;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes25.dex */
public final class PriceCheckerStartFragment_MembersInjector implements sk0.b<PriceCheckerStartFragment> {
    private final j<com.disney.wdpro.httpclient.authentication.f> authenticationManagerProvider;
    private final j<IdentityManager> identityManagerProvider;
    private final j<k70.g> launcherRegistrationProvider;
    private final j<ProfileEnvironment> profileEnvironmentProvider;
    private final j<ScanAndGoSession> sessionProvider;
    private final j<k<PriceCheckerStartViewModel>> viewModelFactoryProvider;

    private PriceCheckerStartFragment_MembersInjector(j<IdentityManager> jVar, j<com.disney.wdpro.httpclient.authentication.f> jVar2, j<ProfileEnvironment> jVar3, j<ScanAndGoSession> jVar4, j<k70.g> jVar5, j<k<PriceCheckerStartViewModel>> jVar6) {
        this.identityManagerProvider = jVar;
        this.authenticationManagerProvider = jVar2;
        this.profileEnvironmentProvider = jVar3;
        this.sessionProvider = jVar4;
        this.launcherRegistrationProvider = jVar5;
        this.viewModelFactoryProvider = jVar6;
    }

    public static sk0.b<PriceCheckerStartFragment> create(j<IdentityManager> jVar, j<com.disney.wdpro.httpclient.authentication.f> jVar2, j<ProfileEnvironment> jVar3, j<ScanAndGoSession> jVar4, j<k70.g> jVar5, j<k<PriceCheckerStartViewModel>> jVar6) {
        return new PriceCheckerStartFragment_MembersInjector(jVar, jVar2, jVar3, jVar4, jVar5, jVar6);
    }

    @Named("launcherRegistration")
    public static void injectLauncherRegistration(PriceCheckerStartFragment priceCheckerStartFragment, k70.g gVar) {
        priceCheckerStartFragment.launcherRegistration = gVar;
    }

    public static void injectViewModelFactory(PriceCheckerStartFragment priceCheckerStartFragment, k<PriceCheckerStartViewModel> kVar) {
        priceCheckerStartFragment.viewModelFactory = kVar;
    }

    public void injectMembers(PriceCheckerStartFragment priceCheckerStartFragment) {
        ScanAndGoBaseFragment_MembersInjector.injectIdentityManager(priceCheckerStartFragment, (IdentityManager) this.identityManagerProvider.get());
        ScanAndGoBaseFragment_MembersInjector.injectAuthenticationManager(priceCheckerStartFragment, (com.disney.wdpro.httpclient.authentication.f) this.authenticationManagerProvider.get());
        ScanAndGoBaseFragment_MembersInjector.injectProfileEnvironment(priceCheckerStartFragment, (ProfileEnvironment) this.profileEnvironmentProvider.get());
        ScanAndGoBaseFragment_MembersInjector.injectSession(priceCheckerStartFragment, (ScanAndGoSession) this.sessionProvider.get());
        injectLauncherRegistration(priceCheckerStartFragment, (k70.g) this.launcherRegistrationProvider.get());
        injectViewModelFactory(priceCheckerStartFragment, (k) this.viewModelFactoryProvider.get());
    }
}
