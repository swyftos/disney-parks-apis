package com.disney.wdpro.park.helpers;

import com.disney.wdpro.httpclient.authentication.AuthenticationManager;
import com.disney.wdpro.profile_ui.manager.ProfileManager;

/* JADX INFO: loaded from: classes22.dex */
public final class q implements jm0.e<p> {
    private final jm0.j<AuthenticationManager> authenticationManagerProvider;
    private final jm0.j<com.disney.wdpro.park.braze.c> brazeHelperProvider;
    private final jm0.j<ProfileManager> profileManagerProvider;

    private q(jm0.j<com.disney.wdpro.park.braze.c> jVar, jm0.j<AuthenticationManager> jVar2, jm0.j<ProfileManager> jVar3) {
        this.brazeHelperProvider = jVar;
        this.authenticationManagerProvider = jVar2;
        this.profileManagerProvider = jVar3;
    }

    public static q a(jm0.j<com.disney.wdpro.park.braze.c> jVar, jm0.j<AuthenticationManager> jVar2, jm0.j<ProfileManager> jVar3) {
        return new q(jVar, jVar2, jVar3);
    }

    public static p c(com.disney.wdpro.park.braze.c cVar, AuthenticationManager authenticationManager, ProfileManager profileManager) {
        return new p(cVar, authenticationManager, profileManager);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public p get() {
        return c((com.disney.wdpro.park.braze.c) this.brazeHelperProvider.get(), (AuthenticationManager) this.authenticationManagerProvider.get(), (ProfileManager) this.profileManagerProvider.get());
    }
}
