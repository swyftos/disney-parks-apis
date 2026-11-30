package com.disney.wdpro.park;

import com.disney.wdpro.profile_ui.manager.ProfileManager;

/* JADX INFO: loaded from: classes22.dex */
public final class q6 implements jm0.e<p6> {
    private final jm0.j<ProfileManager> profileManagerProvider;

    private q6(jm0.j<ProfileManager> jVar) {
        this.profileManagerProvider = jVar;
    }

    public static q6 a(jm0.j<ProfileManager> jVar) {
        return new q6(jVar);
    }

    public static p6 c(ProfileManager profileManager) {
        return new p6(profileManager);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public p6 get() {
        return c((ProfileManager) this.profileManagerProvider.get());
    }
}
