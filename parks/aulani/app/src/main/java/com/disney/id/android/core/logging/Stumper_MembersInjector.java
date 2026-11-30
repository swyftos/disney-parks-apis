package com.disney.id.android.core.logging;

import dagger.MembersInjector;
import dagger.internal.Provider;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: loaded from: aulani-dex\classes4.dex */
public final class Stumper_MembersInjector implements MembersInjector<Stumper> {
    private final Provider<CoroutineScope> defaultScopeProvider;

    private Stumper_MembersInjector(Provider<CoroutineScope> defaultScopeProvider) {
        this.defaultScopeProvider = defaultScopeProvider;
    }

    public static MembersInjector<Stumper> create(Provider<CoroutineScope> defaultScopeProvider) {
        return new Stumper_MembersInjector(defaultScopeProvider);
    }

    public void injectMembers(Stumper instance) {
        injectDefaultScope(instance, (CoroutineScope) this.defaultScopeProvider.get());
    }

    public static void injectDefaultScope(Stumper instance, CoroutineScope defaultScope) {
        instance.defaultScope = defaultScope;
    }
}
