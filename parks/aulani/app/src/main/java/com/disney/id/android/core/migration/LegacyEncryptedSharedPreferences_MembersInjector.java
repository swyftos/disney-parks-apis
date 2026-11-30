package com.disney.id.android.core.migration;

import com.disney.id.android.core.logging.Stumper;
import dagger.MembersInjector;
import dagger.internal.Provider;

/* JADX INFO: loaded from: aulani-dex\classes4.dex */
public final class LegacyEncryptedSharedPreferences_MembersInjector implements MembersInjector<LegacyEncryptedSharedPreferences> {
    private final Provider<Stumper> stumperProvider;

    private LegacyEncryptedSharedPreferences_MembersInjector(Provider<Stumper> stumperProvider) {
        this.stumperProvider = stumperProvider;
    }

    public static MembersInjector<LegacyEncryptedSharedPreferences> create(Provider<Stumper> stumperProvider) {
        return new LegacyEncryptedSharedPreferences_MembersInjector(stumperProvider);
    }

    public void injectMembers(LegacyEncryptedSharedPreferences instance) {
        injectStumper(instance, (Stumper) this.stumperProvider.get());
    }

    public static void injectStumper(LegacyEncryptedSharedPreferences instance, Stumper stumper) {
        instance.stumper = stumper;
    }
}
