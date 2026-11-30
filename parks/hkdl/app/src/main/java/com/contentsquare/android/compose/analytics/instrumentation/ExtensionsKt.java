package com.contentsquare.android.compose.analytics.instrumentation;

import androidx.compose.foundation.v2;
import androidx.compose.ui.Modifier;
import c0.w0;
import hi.b;
import kotlin.Metadata;
import kotlin.jvm.JvmName;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\u001a;\u0010\b\u001a\u00020\u0000*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\b\b\u0002\u0010\u0004\u001a\u00020\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00052\b\b\u0002\u0010\u0007\u001a\u00020\u0003H\u0001¢\u0006\u0004\b\b\u0010\t¨\u0006\n"}, d2 = {"Landroidx/compose/ui/Modifier;", "Landroidx/compose/foundation/v2;", "state", "", "enabled", "Lc0/w0;", "flingBehavior", "reverseScrolling", "instrumentModifierVerticalScroll", "(Landroidx/compose/ui/Modifier;Landroidx/compose/foundation/v2;ZLc0/w0;Z)Landroidx/compose/ui/Modifier;", "compose_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class ExtensionsKt {
    @JvmName(name = "instrumentModifierVerticalScroll")
    public static final Modifier instrumentModifierVerticalScroll(Modifier modifier, v2 v2Var, boolean z, w0 w0Var, boolean z2) {
        Intrinsics.checkNotNullParameter(modifier, "<this>");
        Intrinsics.checkNotNullParameter(v2Var, "state");
        return b.a.c(modifier, v2Var, z, w0Var, z2);
    }

    public static /* synthetic */ Modifier instrumentModifierVerticalScroll$default(Modifier modifier, v2 v2Var, boolean z, w0 w0Var, boolean z2, int i, Object obj) {
        if ((i & 2) != 0) {
            z = true;
        }
        if ((i & 4) != 0) {
            w0Var = null;
        }
        if ((i & 8) != 0) {
            z2 = false;
        }
        return instrumentModifierVerticalScroll(modifier, v2Var, z, w0Var, z2);
    }
}
