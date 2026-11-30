package com.disney.wdpro.park;

import com.disney.wdpro.profile_ui.manager.ProfileManager;

/* JADX INFO: loaded from: dlr-dex\classes21.dex */
public final class r6 implements tk0.e<q6> {
    private final tk0.j<ProfileManager> profileManagerProvider;

    private r6(tk0.j<ProfileManager> jVar) {
        this.profileManagerProvider = jVar;
    }

    public static r6 a(tk0.j<ProfileManager> jVar) {
        return new r6(jVar);
    }

    public static q6 c(ProfileManager profileManager) {
        return new q6(profileManager);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public q6 get() {
        return c((ProfileManager) this.profileManagerProvider.get());
    }
}
