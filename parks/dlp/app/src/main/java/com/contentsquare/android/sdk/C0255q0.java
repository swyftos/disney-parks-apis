package com.contentsquare.android.sdk;

import android.app.Application;
import com.contentsquare.android.core.CoreModule;
import com.contentsquare.android.core.features.preferences.PreferencesStore;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: renamed from: com.contentsquare.android.sdk.q0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\dlp-dex\classes2.dex */
public final class C0255q0 {

    @NotNull
    public final PreferencesStore a;

    public C0255q0(@NotNull Application application) {
        Intrinsics.checkNotNullParameter(application, "applicationContext");
        this.a = CoreModule.INSTANCE.safeInstance(application).getPreferencesStore();
    }
}
