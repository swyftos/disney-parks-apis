package com.disney.id.android.core.migration.crypto;

import bl0.b;
import com.disney.id.android.core.logging.Stumper;
import dl0.j;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
public final class BasicCrypto_MembersInjector implements b<BasicCrypto> {
    private final j<Stumper> stumperProvider;

    private BasicCrypto_MembersInjector(j<Stumper> jVar) {
        this.stumperProvider = jVar;
    }

    public static b<BasicCrypto> create(j<Stumper> jVar) {
        return new BasicCrypto_MembersInjector(jVar);
    }

    public static void injectStumper(BasicCrypto basicCrypto, Stumper stumper) {
        basicCrypto.stumper = stumper;
    }

    public void injectMembers(BasicCrypto basicCrypto) {
        injectStumper(basicCrypto, (Stumper) this.stumperProvider.get());
    }
}
