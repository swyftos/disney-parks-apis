package com.disney.wdpro.sag.base;

import com.disney.wdpro.profile_ui.identity.IdentityManager;
import com.disney.wdpro.sag.ScanAndGoSession;
import com.disney.wdpro.service.model.ProfileEnvironment;

/* JADX INFO: loaded from: dlr-dex\classes25.dex */
public final class ScanAndGoBaseFragment_MembersInjector implements sk0.b<ScanAndGoBaseFragment> {
    private final tk0.j<com.disney.wdpro.httpclient.authentication.f> authenticationManagerProvider;
    private final tk0.j<IdentityManager> identityManagerProvider;
    private final tk0.j<ProfileEnvironment> profileEnvironmentProvider;
    private final tk0.j<ScanAndGoSession> sessionProvider;

    private ScanAndGoBaseFragment_MembersInjector(tk0.j<IdentityManager> jVar, tk0.j<com.disney.wdpro.httpclient.authentication.f> jVar2, tk0.j<ProfileEnvironment> jVar3, tk0.j<ScanAndGoSession> jVar4) {
        this.identityManagerProvider = jVar;
        this.authenticationManagerProvider = jVar2;
        this.profileEnvironmentProvider = jVar3;
        this.sessionProvider = jVar4;
    }

    public static sk0.b<ScanAndGoBaseFragment> create(tk0.j<IdentityManager> jVar, tk0.j<com.disney.wdpro.httpclient.authentication.f> jVar2, tk0.j<ProfileEnvironment> jVar3, tk0.j<ScanAndGoSession> jVar4) {
        return new ScanAndGoBaseFragment_MembersInjector(jVar, jVar2, jVar3, jVar4);
    }

    public static void injectAuthenticationManager(ScanAndGoBaseFragment scanAndGoBaseFragment, com.disney.wdpro.httpclient.authentication.f fVar) {
        scanAndGoBaseFragment.authenticationManager = fVar;
    }

    public static void injectIdentityManager(ScanAndGoBaseFragment scanAndGoBaseFragment, IdentityManager identityManager) {
        scanAndGoBaseFragment.identityManager = identityManager;
    }

    public static void injectProfileEnvironment(ScanAndGoBaseFragment scanAndGoBaseFragment, ProfileEnvironment profileEnvironment) {
        scanAndGoBaseFragment.profileEnvironment = profileEnvironment;
    }

    public static void injectSession(ScanAndGoBaseFragment scanAndGoBaseFragment, ScanAndGoSession scanAndGoSession) {
        scanAndGoBaseFragment.session = scanAndGoSession;
    }

    public void injectMembers(ScanAndGoBaseFragment scanAndGoBaseFragment) {
        injectIdentityManager(scanAndGoBaseFragment, (IdentityManager) this.identityManagerProvider.get());
        injectAuthenticationManager(scanAndGoBaseFragment, (com.disney.wdpro.httpclient.authentication.f) this.authenticationManagerProvider.get());
        injectProfileEnvironment(scanAndGoBaseFragment, (ProfileEnvironment) this.profileEnvironmentProvider.get());
        injectSession(scanAndGoBaseFragment, (ScanAndGoSession) this.sessionProvider.get());
    }
}
