package com.disney.id.android.core.configuration;

import com.disney.id.android.core.logging.Stumper;
import dagger.MembersInjector;
import dagger.internal.Provider;

/* JADX INFO: loaded from: aulani-dex\classes4.dex */
public final class IdentityOptions_IdentityOptionsBuilder_MembersInjector implements MembersInjector<IdentityOptions.IdentityOptionsBuilder> {
    private final Provider<Stumper> stumperProvider;

    private IdentityOptions_IdentityOptionsBuilder_MembersInjector(Provider<Stumper> stumperProvider) {
        this.stumperProvider = stumperProvider;
    }

    public static MembersInjector<IdentityOptions.IdentityOptionsBuilder> create(Provider<Stumper> stumperProvider) {
        return new IdentityOptions_IdentityOptionsBuilder_MembersInjector(stumperProvider);
    }

    public void injectMembers(IdentityOptions.IdentityOptionsBuilder instance) {
        injectStumper(instance, (Stumper) this.stumperProvider.get());
    }

    public static void injectStumper(IdentityOptions.IdentityOptionsBuilder instance, Stumper stumper) {
        instance.stumper = stumper;
    }
}
