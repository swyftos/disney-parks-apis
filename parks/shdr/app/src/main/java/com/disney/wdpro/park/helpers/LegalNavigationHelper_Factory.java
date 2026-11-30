package com.disney.wdpro.park.helpers;

import android.content.Context;
import com.disney.wdpro.analytics.AnalyticsHelper;
import dagger.internal.Factory;
import javax.inject.Provider;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
public final class LegalNavigationHelper_Factory implements Factory {
    private final Provider<AnalyticsHelper> analyticsHelperProvider;
    private final Provider<Context> contextProvider;

    public LegalNavigationHelper_Factory(Provider<Context> provider, Provider<AnalyticsHelper> provider2) {
        this.contextProvider = provider;
        this.analyticsHelperProvider = provider2;
    }

    public static LegalNavigationHelper_Factory create(Provider<Context> provider, Provider<AnalyticsHelper> provider2) {
        return new LegalNavigationHelper_Factory(provider, provider2);
    }

    public static LegalNavigationHelper newLegalNavigationHelper(Context context, AnalyticsHelper analyticsHelper) {
        return new LegalNavigationHelper(context, analyticsHelper);
    }

    public static LegalNavigationHelper provideInstance(Provider<Context> provider, Provider<AnalyticsHelper> provider2) {
        return new LegalNavigationHelper(provider.get(), provider2.get());
    }

    @Override // javax.inject.Provider
    public LegalNavigationHelper get() {
        return provideInstance(this.contextProvider, this.analyticsHelperProvider);
    }
}
