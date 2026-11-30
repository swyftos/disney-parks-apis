package com.disney.id.android.core.migration.crypto;

import com.disney.id.android.core.logging.Stumper;
import sk0.b;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes30.dex */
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
