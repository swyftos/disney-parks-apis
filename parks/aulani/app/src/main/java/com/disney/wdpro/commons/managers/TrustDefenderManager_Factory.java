package com.disney.wdpro.commons.managers;

import android.content.Context;
import com.threatmetrix.TrustDefenderMobile.TrustDefenderMobile;
import dagger.internal.Factory;
import javax.inject.Provider;

/* JADX INFO: loaded from: aulani-dex\classes4.dex */
public final class TrustDefenderManager_Factory implements Factory<TrustDefenderManager> {
    private final Provider<Context> contextProvider;
    private final Provider<TrustDefenderMobile> trustDefenderMobileProvider;

    public TrustDefenderManager_Factory(Provider<Context> provider, Provider<TrustDefenderMobile> provider2) {
        this.contextProvider = provider;
        this.trustDefenderMobileProvider = provider2;
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public TrustDefenderManager m452get() {
        return provideInstance(this.contextProvider, this.trustDefenderMobileProvider);
    }

    public static TrustDefenderManager provideInstance(Provider<Context> provider, Provider<TrustDefenderMobile> provider2) {
        return new TrustDefenderManager((Context) provider.get(), (TrustDefenderMobile) provider2.get());
    }

    public static TrustDefenderManager_Factory create(Provider<Context> provider, Provider<TrustDefenderMobile> provider2) {
        return new TrustDefenderManager_Factory(provider, provider2);
    }

    public static TrustDefenderManager newTrustDefenderManager(Context context, TrustDefenderMobile trustDefenderMobile) {
        return new TrustDefenderManager(context, trustDefenderMobile);
    }
}
