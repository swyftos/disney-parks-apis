package org.pgpainless.provider;

import java.security.Provider;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
public abstract class ProviderFactory {
    private static ProviderFactory FACTORY = new BouncyCastleProviderFactory();

    protected abstract Provider _getProvider();

    public static Provider getProvider() {
        return FACTORY._getProvider();
    }
}
