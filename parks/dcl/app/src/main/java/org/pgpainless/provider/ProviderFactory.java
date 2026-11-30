package org.pgpainless.provider;

import java.security.Provider;

/* JADX INFO: loaded from: classes3.dex */
public abstract class ProviderFactory {
    private static ProviderFactory FACTORY = new BouncyCastleProviderFactory();

    protected abstract Provider _getProvider();

    public static Provider getProvider() {
        return FACTORY._getProvider();
    }
}
