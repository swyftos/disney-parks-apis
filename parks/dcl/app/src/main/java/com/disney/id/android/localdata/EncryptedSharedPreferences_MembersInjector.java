package com.disney.id.android.localdata;

import com.disney.id.android.logging.Logger;
import dagger.MembersInjector;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\dcl-dex\classes3.dex */
public final class EncryptedSharedPreferences_MembersInjector implements MembersInjector<EncryptedSharedPreferences> {
    public static void injectLogger(EncryptedSharedPreferences encryptedSharedPreferences, Logger logger) {
        encryptedSharedPreferences.logger = logger;
    }
}
