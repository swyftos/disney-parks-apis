package com.contentsquare.android.sdk;

import android.view.View;
import android.view.ViewGroup;
import com.contentsquare.android.core.communication.compose.ComposeInterface;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: renamed from: com.contentsquare.android.sdk.t, reason: case insensitive filesystem */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\dlp-dex\classes2.dex */
public final class C0283t implements K3 {

    @Nullable
    public final ComposeInterface a;

    public C0283t(@Nullable ComposeInterface composeInterface) {
        this.a = composeInterface;
    }

    @Override // com.contentsquare.android.sdk.K3
    public final boolean a(@NotNull View view, @NotNull ViewGroup viewGroup) {
        Intrinsics.checkNotNullParameter(view, "thisView");
        Intrinsics.checkNotNullParameter(viewGroup, "withThisParent");
        ComposeInterface composeInterface = this.a;
        if (composeInterface != null) {
            return composeInterface.isComposeRootView(viewGroup);
        }
        return false;
    }
}
