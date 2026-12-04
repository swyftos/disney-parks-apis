package com.contentsquare.android.sdk;

import ch.qos.logback.core.CoreConstants;
import com.contentsquare.android.core.communication.compose.ViewNode;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: renamed from: com.contentsquare.android.sdk.r0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\dlp-dex\classes2.dex */
public final class C0264r0 implements C0167h2.b {

    @NotNull
    public final ViewNode a;

    public C0264r0(@NotNull ViewNode viewNode) {
        Intrinsics.checkNotNullParameter(viewNode, "node");
        this.a = viewNode;
    }

    public final boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C0264r0) && Intrinsics.areEqual(this.a, ((C0264r0) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    @NotNull
    public final String toString() {
        return "ComposeGestureTargetPayload(node=" + this.a + CoreConstants.RIGHT_PARENTHESIS_CHAR;
    }
}
