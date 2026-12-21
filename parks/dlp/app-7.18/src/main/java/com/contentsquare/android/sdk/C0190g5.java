package com.contentsquare.android.sdk;

import com.contentsquare.android.api.model.CustomVar;
import com.contentsquare.android.core.CoreModule;
import com.contentsquare.android.core.features.logging.Logger;
import com.contentsquare.android.core.features.preferences.PreferencesKey;
import com.contentsquare.android.core.utils.JsonConfigFeatureFlagNames;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: renamed from: com.contentsquare.android.sdk.g5, reason: case insensitive filesystem */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dlp-7.18\dex\classes2.dex */
public final class C0190g5 extends AbstractC0124a {
    public final /* synthetic */ E1 f;
    public final /* synthetic */ C0200h5 g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0190g5(L3 l3, InterfaceC0336v2 interfaceC0336v2, E1 e1, C0200h5 c0200h5, Logger logger) {
        super(l3, logger, interfaceC0336v2);
        this.f = e1;
        this.g = c0200h5;
    }

    @Override // com.contentsquare.android.sdk.AbstractC0124a
    public final void a(int i, @Nullable String str, @Nullable String str2, @NotNull CustomVar[] customVarArr, boolean z, @Nullable Long l, @Nullable String str3) {
        Intrinsics.checkNotNullParameter(customVarArr, "customVars");
        C0150c5.a aVar = (C0150c5.a) this.f.a(4, str2);
        aVar.k = i;
        aVar.l = str;
        aVar.m = customVarArr;
        aVar.n = z;
        if (l != null) {
            aVar.i = l.longValue();
        }
        C0200h5 c0200h5 = this.g;
        c0200h5.e = aVar;
        c0200h5.c.putLong(PreferencesKey.SCREEN_TIMESTAMP, aVar.i);
        if (C0352x0.a(CoreModule.INSTANCE.getInstance(), JsonConfigFeatureFlagNames.END_OF_SCREEN_VIEW) && aVar.c != 0) {
            C0200h5 c0200h6 = this.g;
            c0200h6.a.a(this.f.a(24, str3));
        }
        this.g.a.a(aVar);
    }
}
