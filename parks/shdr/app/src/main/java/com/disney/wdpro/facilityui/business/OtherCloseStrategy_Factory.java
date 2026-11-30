package com.disney.wdpro.facilityui.business;

import android.content.Context;
import com.disney.wdpro.support.acp.ACPUtils;
import dagger.internal.Factory;
import javax.inject.Provider;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
public final class OtherCloseStrategy_Factory implements Factory {
    private final Provider<ACPUtils> acpUtilsProvider;
    private final Provider<Context> contextProvider;

    public OtherCloseStrategy_Factory(Provider<Context> provider, Provider<ACPUtils> provider2) {
        this.contextProvider = provider;
        this.acpUtilsProvider = provider2;
    }

    public static OtherCloseStrategy_Factory create(Provider<Context> provider, Provider<ACPUtils> provider2) {
        return new OtherCloseStrategy_Factory(provider, provider2);
    }

    public static OtherCloseStrategy newOtherCloseStrategy(Context context, ACPUtils aCPUtils) {
        return new OtherCloseStrategy(context, aCPUtils);
    }

    public static OtherCloseStrategy provideInstance(Provider<Context> provider, Provider<ACPUtils> provider2) {
        return new OtherCloseStrategy(provider.get(), provider2.get());
    }

    @Override // javax.inject.Provider
    public OtherCloseStrategy get() {
        return provideInstance(this.contextProvider, this.acpUtilsProvider);
    }
}
