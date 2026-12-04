package com.contentsquare.android.sdk;

import com.contentsquare.android.core.features.preferences.PreferencesKey;
import com.contentsquare.android.core.features.preferences.PreferencesStore;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: renamed from: com.contentsquare.android.sdk.o2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\dlp-dex\classes2.dex */
public final class C0237o2 extends Lambda implements Function0<L4> {
    public final /* synthetic */ PreferencesStore a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0237o2(PreferencesStore preferencesStore) {
        super(0);
        this.a = preferencesStore;
    }

    public final Object invoke() {
        return this.a.getBoolean(PreferencesKey.LOCAL_SESSION_REPLAY_MODE, false) ? L4.PROPAGATE_START : L4.EVALUATE;
    }
}
