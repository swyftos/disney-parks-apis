package com.contentsquare.android.sdk;

import com.contentsquare.android.core.features.preferences.PreferencesKey;
import kotlin.Unit;
import kotlin.io.FilesKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: renamed from: com.contentsquare.android.sdk.p6, reason: case insensitive filesystem */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dlp-7.18\dex\classes2.dex */
public final class C0281p6 extends Lambda implements Function1<Boolean, Unit> {
    public final /* synthetic */ C0231k6 a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0281p6(C0231k6 c0231k6) {
        super(1);
        this.a = c0231k6;
    }

    public final Object invoke(Object obj) {
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        Y5 y5 = this.a.a;
        if (y5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("settingsViewModel");
            y5 = null;
        }
        y5.a.putBoolean(PreferencesKey.DEVELOPER_SESSION_REPLAY_LOG_VIEWLIGHT_TREE, zBooleanValue);
        if (!zBooleanValue) {
            Y5 y6 = this.a.a;
            if (y6 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("settingsViewModel");
                y6 = null;
            }
            K5 k5 = y6.f;
            k5.d = null;
            k5.c = null;
            k5.e = 0;
            if (k5.f.exists()) {
                FilesKt.deleteRecursively(k5.f);
            }
        }
        return Unit.INSTANCE;
    }
}
