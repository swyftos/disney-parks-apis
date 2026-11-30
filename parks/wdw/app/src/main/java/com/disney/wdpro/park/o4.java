package com.disney.wdpro.park;

import com.disney.wdpro.profile_ui.manager.ProfileManager;

/* JADX INFO: loaded from: classes22.dex */
public final class o4 implements jm0.e<com.disney.wdpro.commons.adapter.c<?, ?>> {
    private final jm0.j<com.disney.wdpro.analytics.k> analyticsHelperProvider;
    private final jm0.j<oo.o> featureMenuRepositoryProvider;
    private final m4 module;
    private final jm0.j<ProfileManager> profileManagerProvider;

    public static com.disney.wdpro.commons.adapter.c<?, ?> b(m4 m4Var, ProfileManager profileManager, com.disney.wdpro.analytics.k kVar, oo.o oVar) {
        return (com.disney.wdpro.commons.adapter.c) jm0.i.e(m4Var.c(profileManager, kVar, oVar));
    }

    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public com.disney.wdpro.commons.adapter.c<?, ?> get() {
        return b(this.module, (ProfileManager) this.profileManagerProvider.get(), (com.disney.wdpro.analytics.k) this.analyticsHelperProvider.get(), (oo.o) this.featureMenuRepositoryProvider.get());
    }
}
