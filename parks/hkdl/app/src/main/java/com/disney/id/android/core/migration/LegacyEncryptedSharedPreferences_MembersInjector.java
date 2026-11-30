package com.disney.id.android.core.migration;

import bl0.b;
import com.disney.id.android.core.logging.Stumper;
import dl0.j;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
public final class LegacyEncryptedSharedPreferences_MembersInjector implements b<LegacyEncryptedSharedPreferences> {
    private final j<Stumper> stumperProvider;

    private LegacyEncryptedSharedPreferences_MembersInjector(j<Stumper> jVar) {
        this.stumperProvider = jVar;
    }

    public static b<LegacyEncryptedSharedPreferences> create(j<Stumper> jVar) {
        return new LegacyEncryptedSharedPreferences_MembersInjector(jVar);
    }

    public static void injectStumper(LegacyEncryptedSharedPreferences legacyEncryptedSharedPreferences, Stumper stumper) {
        legacyEncryptedSharedPreferences.stumper = stumper;
    }

    public void injectMembers(LegacyEncryptedSharedPreferences legacyEncryptedSharedPreferences) {
        injectStumper(legacyEncryptedSharedPreferences, (Stumper) this.stumperProvider.get());
    }
}
