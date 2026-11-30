package com.disney.wdpro.park;

import com.disney.wdpro.profile_ui.manager.ProfileManager;

/* JADX INFO: loaded from: dlr-dex\classes21.dex */
public final class p4 implements tk0.e<com.disney.wdpro.commons.adapter.c<?, ?>> {
    private final tk0.j<com.disney.wdpro.analytics.k> analyticsHelperProvider;
    private final tk0.j<yn.n> featureMenuRepositoryProvider;
    private final n4 module;
    private final tk0.j<ProfileManager> profileManagerProvider;

    public static com.disney.wdpro.commons.adapter.c<?, ?> b(n4 n4Var, ProfileManager profileManager, com.disney.wdpro.analytics.k kVar, yn.n nVar) {
        return (com.disney.wdpro.commons.adapter.c) tk0.i.e(n4Var.c(profileManager, kVar, nVar));
    }

    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public com.disney.wdpro.commons.adapter.c<?, ?> get() {
        return b(this.module, (ProfileManager) this.profileManagerProvider.get(), (com.disney.wdpro.analytics.k) this.analyticsHelperProvider.get(), (yn.n) this.featureMenuRepositoryProvider.get());
    }
}
