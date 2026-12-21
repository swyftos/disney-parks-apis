package org.jose4j.jwe;

import org.jose4j.jca.ProviderContext;
import org.jose4j.jwx.Headers;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes7.dex */
class ContentEncryptionHelp {
    ContentEncryptionHelp() {
    }

    static String getCipherProvider(Headers headers, ProviderContext providerContext) {
        return choseContext(headers, providerContext).getCipherProvider();
    }

    static String getMacProvider(Headers headers, ProviderContext providerContext) {
        return choseContext(headers, providerContext).getMacProvider();
    }

    private static ProviderContext.Context choseContext(Headers headers, ProviderContext providerContext) {
        return (headers == null || !"dir".equals(headers.getStringHeaderValue("alg"))) ? providerContext.getGeneralProviderContext() : providerContext.getSuppliedKeyProviderContext();
    }
}
