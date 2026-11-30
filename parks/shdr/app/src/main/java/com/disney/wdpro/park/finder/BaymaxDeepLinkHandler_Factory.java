package com.disney.wdpro.park.finder;

import dagger.internal.Factory;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
public final class BaymaxDeepLinkHandler_Factory implements Factory {
    private static final BaymaxDeepLinkHandler_Factory INSTANCE = new BaymaxDeepLinkHandler_Factory();

    public static BaymaxDeepLinkHandler_Factory create() {
        return INSTANCE;
    }

    public static BaymaxDeepLinkHandler newBaymaxDeepLinkHandler() {
        return new BaymaxDeepLinkHandler();
    }

    public static BaymaxDeepLinkHandler provideInstance() {
        return new BaymaxDeepLinkHandler();
    }

    @Override // javax.inject.Provider
    public BaymaxDeepLinkHandler get() {
        return provideInstance();
    }
}
