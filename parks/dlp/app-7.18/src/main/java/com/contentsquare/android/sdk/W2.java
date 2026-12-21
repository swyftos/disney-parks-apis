package com.contentsquare.android.sdk;

import com.contentsquare.android.core.features.preferences.PreferencesStore;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dlp-7.18\dex\classes2.dex */
public final class W2 implements InterfaceC0166e1 {

    @NotNull
    public final M2 a;

    @NotNull
    public final PreferencesStore b;

    @NotNull
    public final Function0<Unit> c;

    @Nullable
    public DialogFragmentC0146c1 d;

    @Nullable
    public Function1<? super C0156d1, Unit> e;

    public W2(@NotNull M2 m2, @NotNull PreferencesStore preferencesStore, @NotNull com.contentsquare.android.analytics.internal.features.clientmode.ui.overlay.a.f fVar) {
        Intrinsics.checkNotNullParameter(m2, "liveActivityProvider");
        Intrinsics.checkNotNullParameter(preferencesStore, "preferenceStore");
        Intrinsics.checkNotNullParameter(fVar, "onExplanationDismissed");
        this.a = m2;
        this.b = preferencesStore;
        this.c = fVar;
    }

    @Override // com.contentsquare.android.sdk.InterfaceC0166e1
    public final void a() {
        this.c.invoke();
        this.d = null;
        this.e = null;
    }

    @Override // com.contentsquare.android.sdk.InterfaceC0166e1
    public final void a(@NotNull DialogFragmentC0146c1.a aVar) {
        Intrinsics.checkNotNullParameter(aVar, "callback");
        this.e = aVar;
    }
}
