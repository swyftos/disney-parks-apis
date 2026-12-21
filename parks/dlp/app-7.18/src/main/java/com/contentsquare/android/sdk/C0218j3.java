package com.contentsquare.android.sdk;

import android.view.View;
import com.amazonaws.services.s3.internal.Constants;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: renamed from: com.contentsquare.android.sdk.j3, reason: case insensitive filesystem */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dlp-7.18\dex\classes2.dex */
public final class C0218j3 implements Y6 {

    @NotNull
    public static final I3 c = new I3(new J3());

    @Nullable
    public final String a;

    @NotNull
    public final String b;

    public C0218j3(@NotNull View view) {
        String strA;
        Intrinsics.checkNotNullParameter(view, "view");
        if (view.getId() != 0) {
            strA = I4.a(view, Constants.NULL_VERSION_ID);
        } else {
            Object parent = view.getParent();
            View view2 = parent instanceof View ? (View) parent : null;
            strA = view2 != null ? I4.a(view2, null) : null;
        }
        this.a = strA;
        this.b = c.a(view);
    }

    @Override // com.contentsquare.android.sdk.Y6
    @NotNull
    public final String a() {
        return this.b;
    }

    @Override // com.contentsquare.android.sdk.Y6
    @Nullable
    public final String b() {
        return this.a;
    }
}
