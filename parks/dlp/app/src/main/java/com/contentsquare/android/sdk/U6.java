package com.contentsquare.android.sdk;

import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import com.contentsquare.android.core.utils.ExtensionsKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\dlp-dex\classes2.dex */
public final class U6 implements K3 {
    @Override // com.contentsquare.android.sdk.K3
    public final boolean a(@NotNull View view, @NotNull ViewGroup viewGroup) {
        Intrinsics.checkNotNullParameter(view, "thisView");
        Intrinsics.checkNotNullParameter(viewGroup, "withThisParent");
        return (view instanceof ImageView) && (ExtensionsKt.isDerivedInstanceOf(viewGroup, "SwipeRefreshLayout") || ExtensionsKt.isDerivedInstanceOf(viewGroup, "SwipeToRefreshLayout"));
    }
}
