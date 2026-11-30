package com.disney.wdpro.opp.dine.ui.util;

import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.opp.dine.common.OppStringUtils;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes15.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\b\u0003\u001a\u0011\u0010\u0002\u001a\u00020\u0001*\u00020\u0000¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Landroidx/recyclerview/widget/RecyclerView$g0;", OppStringUtils.EMPTY_STRING, "getViewY", "(Landroidx/recyclerview/widget/RecyclerView$g0;)F", "opp-dine-ui_release"}, k = 2, mv = {2, 2, 0}, xi = 48)
public final class ViewHolderExtensionKt {
    public static final float getViewY(@NotNull RecyclerView.g0 g0Var) {
        Intrinsics.checkNotNullParameter(g0Var, "<this>");
        return g0Var.itemView.getY();
    }
}
