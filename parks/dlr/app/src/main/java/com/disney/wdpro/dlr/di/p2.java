package com.disney.wdpro.dlr.di;

import com.disney.wdpro.profile_ui.manager.ProfileManager;

/* JADX INFO: loaded from: dlr-dex\classes33.dex */
public final class p2 implements tk0.e<com.disney.wdpro.park.helpers.p> {
    private final tk0.j<com.disney.wdpro.httpclient.authentication.f> authenticationManagerProvider;
    private final tk0.j<com.disney.wdpro.park.braze.c> brazeHelperProvider;
    private final a1 module;
    private final tk0.j<ProfileManager> profileManagerProvider;

    private p2(a1 a1Var, tk0.j<com.disney.wdpro.park.braze.c> jVar, tk0.j<com.disney.wdpro.httpclient.authentication.f> jVar2, tk0.j<ProfileManager> jVar3) {
        this.module = a1Var;
        this.brazeHelperProvider = jVar;
        this.authenticationManagerProvider = jVar2;
        this.profileManagerProvider = jVar3;
    }

    public static p2 a(a1 a1Var, tk0.j<com.disney.wdpro.park.braze.c> jVar, tk0.j<com.disney.wdpro.httpclient.authentication.f> jVar2, tk0.j<ProfileManager> jVar3) {
        return new p2(a1Var, jVar, jVar2, jVar3);
    }

    public static com.disney.wdpro.park.helpers.p c(a1 a1Var, com.disney.wdpro.park.braze.c cVar, com.disney.wdpro.httpclient.authentication.f fVar, ProfileManager profileManager) {
        return (com.disney.wdpro.park.helpers.p) tk0.i.e(a1Var.Q(cVar, fVar, profileManager));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public com.disney.wdpro.park.helpers.p get() {
        return c(this.module, (com.disney.wdpro.park.braze.c) this.brazeHelperProvider.get(), (com.disney.wdpro.httpclient.authentication.f) this.authenticationManagerProvider.get(), (ProfileManager) this.profileManagerProvider.get());
    }
}
