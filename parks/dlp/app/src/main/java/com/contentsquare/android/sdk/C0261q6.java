package com.contentsquare.android.sdk;

import com.contentsquare.android.core.features.preferences.PreferencesKey;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: renamed from: com.contentsquare.android.sdk.q6, reason: case insensitive filesystem */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\dlp-dex\classes2.dex */
public final class C0261q6 extends Lambda implements Function1<Integer, Unit> {
    public final /* synthetic */ C0201k6 a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0261q6(C0201k6 c0201k6) {
        super(1);
        this.a = c0201k6;
    }

    public final Object invoke(Object obj) {
        int iIntValue = ((Number) obj).intValue();
        Y5 y5 = this.a.a;
        if (y5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("settingsViewModel");
            y5 = null;
        }
        y5.a.putInt(PreferencesKey.DEVELOPER_SESSION_REPLAY_MAXIMUM_USAGE_ON_UI_THREAD_IN_MILLI_SEC, iIntValue);
        return Unit.INSTANCE;
    }
}
