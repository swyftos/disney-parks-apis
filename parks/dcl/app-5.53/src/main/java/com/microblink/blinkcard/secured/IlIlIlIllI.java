package com.microblink.blinkcard.secured;

import android.content.Context;
import android.content.SharedPreferences;

/* JADX INFO: compiled from: line */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes6.dex */
public abstract class IlIlIlIllI {
    public final SharedPreferences llIIlIlIIl;

    public IlIlIlIllI(String str, Context context) {
        this.llIIlIlIIl = context.getSharedPreferences(str, 0);
    }

    public final void llIIlIlIIl(String str, String str2) {
        this.llIIlIlIIl.edit().putString(str, str2).apply();
    }

    public final void llIIlIlIIl(long j) {
        this.llIIlIlIIl.edit().putLong("com.microblink.blinkcard.baltazar.preferences.lease", j).apply();
    }

    public final void llIIlIlIIl(Boolean bool) {
        this.llIIlIlIIl.edit().putBoolean("com.microblink.blinkcard.baltazar.preferences.licenceUnlocked", bool.booleanValue()).apply();
    }
}
