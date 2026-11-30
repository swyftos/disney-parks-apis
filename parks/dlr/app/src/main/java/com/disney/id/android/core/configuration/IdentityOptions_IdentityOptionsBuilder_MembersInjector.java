package com.disney.id.android.core.configuration;

import com.disney.id.android.core.logging.Stumper;
import sk0.b;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes30.dex */
public final class IdentityOptions_IdentityOptionsBuilder_MembersInjector implements b<IdentityOptions.IdentityOptionsBuilder> {
    private final j<Stumper> stumperProvider;

    private IdentityOptions_IdentityOptionsBuilder_MembersInjector(j<Stumper> jVar) {
        this.stumperProvider = jVar;
    }

    public static b<IdentityOptions.IdentityOptionsBuilder> create(j<Stumper> jVar) {
        return new IdentityOptions_IdentityOptionsBuilder_MembersInjector(jVar);
    }

    public static void injectStumper(IdentityOptions.IdentityOptionsBuilder identityOptionsBuilder, Stumper stumper) {
        identityOptionsBuilder.stumper = stumper;
    }

    public void injectMembers(IdentityOptions.IdentityOptionsBuilder identityOptionsBuilder) {
        injectStumper(identityOptionsBuilder, (Stumper) this.stumperProvider.get());
    }
}
