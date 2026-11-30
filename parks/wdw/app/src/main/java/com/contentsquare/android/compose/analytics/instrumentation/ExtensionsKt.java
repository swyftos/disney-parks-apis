package com.contentsquare.android.compose.analytics.instrumentation;

import androidx.compose.foundation.w2;
import androidx.compose.ui.e;
import com.disney.wdpro.analytics.f;
import com.disney.wdpro.ticket_sales_managers.ResidentOffersDataFactory;
import d0.w0;
import ji.b;
import kotlin.Metadata;
import kotlin.jvm.JvmName;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes13.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\u001a;\u0010\b\u001a\u00020\u0000*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\b\b\u0002\u0010\u0004\u001a\u00020\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00052\b\b\u0002\u0010\u0007\u001a\u00020\u0003H\u0001¢\u0006\u0004\b\b\u0010\t¨\u0006\n"}, d2 = {"Landroidx/compose/ui/e;", "Landroidx/compose/foundation/w2;", f.KEY_TRACK_STATE, ResidentOffersDataFactory.EMPTY_STRING, "enabled", "Ld0/w0;", "flingBehavior", "reverseScrolling", "instrumentModifierVerticalScroll", "(Landroidx/compose/ui/e;Landroidx/compose/foundation/w2;ZLd0/w0;Z)Landroidx/compose/ui/e;", "compose_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class ExtensionsKt {
    @JvmName(name = "instrumentModifierVerticalScroll")
    @NotNull
    public static final e instrumentModifierVerticalScroll(e eVar, w2 w2Var, boolean z, w0 w0Var, boolean z2) {
        Intrinsics.checkNotNullParameter(eVar, "<this>");
        Intrinsics.checkNotNullParameter(w2Var, f.KEY_TRACK_STATE);
        return b.a.c(eVar, w2Var, z, w0Var, z2);
    }

    public static /* synthetic */ e instrumentModifierVerticalScroll$default(e eVar, w2 w2Var, boolean z, w0 w0Var, boolean z2, int i, Object obj) {
        if ((i & 2) != 0) {
            z = true;
        }
        if ((i & 4) != 0) {
            w0Var = null;
        }
        if ((i & 8) != 0) {
            z2 = false;
        }
        return instrumentModifierVerticalScroll(eVar, w2Var, z, w0Var, z2);
    }
}
