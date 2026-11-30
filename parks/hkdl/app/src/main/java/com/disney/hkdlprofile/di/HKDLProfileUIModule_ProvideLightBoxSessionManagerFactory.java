package com.disney.hkdlprofile.di;

import android.content.Context;
import com.disney.hkdlprofile.hkdlauthentication.HKDLOAuthNotifier;
import com.disney.hkdlprofile.lightbox.LightBoxSession;
import com.disney.hkdlprofile.lightbox.LightBoxSessionManager;
import com.squareup.otto.StickyEventBus;
import dl0.e;
import dl0.i;
import dl0.j;
import javax.inject.Provider;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
public final class HKDLProfileUIModule_ProvideLightBoxSessionManagerFactory implements e<LightBoxSessionManager> {
    private final j<StickyEventBus> busProvider;
    private final j<Context> contextProvider;
    private final j<HKDLOAuthNotifier> hkdlOAuthNotifierProvider;
    private final j<LightBoxSession> lightBoxSessionProvider;
    private final HKDLProfileUIModule module;

    private HKDLProfileUIModule_ProvideLightBoxSessionManagerFactory(HKDLProfileUIModule hKDLProfileUIModule, j<LightBoxSession> jVar, j<StickyEventBus> jVar2, j<Context> jVar3, j<HKDLOAuthNotifier> jVar4) {
        this.module = hKDLProfileUIModule;
        this.lightBoxSessionProvider = jVar;
        this.busProvider = jVar2;
        this.contextProvider = jVar3;
        this.hkdlOAuthNotifierProvider = jVar4;
    }

    public static HKDLProfileUIModule_ProvideLightBoxSessionManagerFactory create(HKDLProfileUIModule hKDLProfileUIModule, j<LightBoxSession> jVar, j<StickyEventBus> jVar2, j<Context> jVar3, j<HKDLOAuthNotifier> jVar4) {
        return new HKDLProfileUIModule_ProvideLightBoxSessionManagerFactory(hKDLProfileUIModule, jVar, jVar2, jVar3, jVar4);
    }

    public static LightBoxSessionManager provideLightBoxSessionManager(HKDLProfileUIModule hKDLProfileUIModule, LightBoxSession lightBoxSession, StickyEventBus stickyEventBus, Context context, Provider<HKDLOAuthNotifier> provider) {
        return (LightBoxSessionManager) i.e(hKDLProfileUIModule.provideLightBoxSessionManager(lightBoxSession, stickyEventBus, context, provider));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public LightBoxSessionManager m31get() {
        return provideLightBoxSessionManager(this.module, (LightBoxSession) this.lightBoxSessionProvider.get(), (StickyEventBus) this.busProvider.get(), (Context) this.contextProvider.get(), this.hkdlOAuthNotifierProvider);
    }
}
