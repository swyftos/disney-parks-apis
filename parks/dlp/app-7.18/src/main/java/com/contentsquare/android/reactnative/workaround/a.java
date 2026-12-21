package com.contentsquare.android.reactnative.workaround;

import androidx.lifecycle.LifecycleOwner;
import com.contentsquare.android.internal.features.initialize.CsRuntimeModule;
import com.contentsquare.android.sdk.C0150c5;
import com.contentsquare.android.sdk.C0200h5;
import com.contentsquare.android.sdk.J0;
import com.contentsquare.android.sdk.L2;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dlp-7.18\dex\classes2.dex */
public final class a implements ReactNativeProcessLifecycle.c {
    public a(@NotNull ReactNativeProcessLifecycle.a aVar, @NotNull LifecycleOwner lifecycleOwner) {
        Intrinsics.checkNotNullParameter(aVar, "lifecycleProvider");
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        Intrinsics.checkNotNullParameter(this, "listener");
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        new ReactNativeProcessLifecycle(aVar.a, lifecycleOwner, this, new ReactNativeProcessLifecycle.b());
    }

    @Override // com.contentsquare.android.reactnative.workaround.ReactNativeProcessLifecycle.c
    public final void a() {
        C0200h5 c0200h5;
        C0150c5.a aVar;
        L2 legacyComponentsHolder;
        CsRuntimeModule csRuntimeModule = CsRuntimeModule.getInstance();
        J0 j0 = (csRuntimeModule == null || (legacyComponentsHolder = csRuntimeModule.getLegacyComponentsHolder()) == null) ? null : legacyComponentsHolder.j;
        if (j0 == null || (aVar = (c0200h5 = j0.h).e) == null) {
            return;
        }
        c0200h5.a.a(aVar);
    }
}
