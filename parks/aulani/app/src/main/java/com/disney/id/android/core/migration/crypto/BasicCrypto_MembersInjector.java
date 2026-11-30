package com.disney.id.android.core.migration.crypto;

import com.disney.id.android.core.logging.Stumper;
import dagger.MembersInjector;
import dagger.internal.Provider;

/* JADX INFO: loaded from: aulani-dex\classes4.dex */
public final class BasicCrypto_MembersInjector implements MembersInjector<BasicCrypto> {
    private final Provider<Stumper> stumperProvider;

    private BasicCrypto_MembersInjector(Provider<Stumper> stumperProvider) {
        this.stumperProvider = stumperProvider;
    }

    public static MembersInjector<BasicCrypto> create(Provider<Stumper> stumperProvider) {
        return new BasicCrypto_MembersInjector(stumperProvider);
    }

    public void injectMembers(BasicCrypto instance) {
        injectStumper(instance, (Stumper) this.stumperProvider.get());
    }

    public static void injectStumper(BasicCrypto instance, Stumper stumper) {
        instance.stumper = stumper;
    }
}
