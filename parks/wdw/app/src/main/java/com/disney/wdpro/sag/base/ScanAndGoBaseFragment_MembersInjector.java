package com.disney.wdpro.sag.base;

import com.disney.wdpro.httpclient.authentication.AuthenticationManager;
import com.disney.wdpro.profile_ui.identity.IdentityManager;
import com.disney.wdpro.sag.ScanAndGoSession;
import com.disney.wdpro.service.model.ProfileEnvironment;

/* JADX INFO: loaded from: classes27.dex */
public final class ScanAndGoBaseFragment_MembersInjector implements im0.b<ScanAndGoBaseFragment> {
    private final jm0.j<AuthenticationManager> authenticationManagerProvider;
    private final jm0.j<IdentityManager> identityManagerProvider;
    private final jm0.j<ProfileEnvironment> profileEnvironmentProvider;
    private final jm0.j<ScanAndGoSession> sessionProvider;

    private ScanAndGoBaseFragment_MembersInjector(jm0.j<IdentityManager> jVar, jm0.j<AuthenticationManager> jVar2, jm0.j<ProfileEnvironment> jVar3, jm0.j<ScanAndGoSession> jVar4) {
        this.identityManagerProvider = jVar;
        this.authenticationManagerProvider = jVar2;
        this.profileEnvironmentProvider = jVar3;
        this.sessionProvider = jVar4;
    }

    public static im0.b<ScanAndGoBaseFragment> create(jm0.j<IdentityManager> jVar, jm0.j<AuthenticationManager> jVar2, jm0.j<ProfileEnvironment> jVar3, jm0.j<ScanAndGoSession> jVar4) {
        return new ScanAndGoBaseFragment_MembersInjector(jVar, jVar2, jVar3, jVar4);
    }

    public static void injectAuthenticationManager(ScanAndGoBaseFragment scanAndGoBaseFragment, AuthenticationManager authenticationManager) {
        scanAndGoBaseFragment.authenticationManager = authenticationManager;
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
        injectAuthenticationManager(scanAndGoBaseFragment, (AuthenticationManager) this.authenticationManagerProvider.get());
        injectProfileEnvironment(scanAndGoBaseFragment, (ProfileEnvironment) this.profileEnvironmentProvider.get());
        injectSession(scanAndGoBaseFragment, (ScanAndGoSession) this.sessionProvider.get());
    }
}
