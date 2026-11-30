package com.disney.wdpro.mmdp.changetheme.custom.selection;

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.commons.adapter.e;
import com.disney.wdpro.commons.adapter.g;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes20.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a5\u0010\u0007\u001a\u0004\u0018\u00010\u0006\"\b\b\u0000\u0010\u0001*\u00020\u0000*\u00020\u00022\u000e\u0010\u0004\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\u00032\u0006\u0010\u0005\u001a\u00028\u0000¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Lcom/disney/wdpro/commons/adapter/g;", "VT", "Landroidx/recyclerview/widget/RecyclerView$q;", "Lcom/disney/wdpro/commons/adapter/e;", "adapter", "item", "Landroid/view/View;", "findViewWithBaseAdapter", "(Landroidx/recyclerview/widget/RecyclerView$q;Lcom/disney/wdpro/commons/adapter/e;Lcom/disney/wdpro/commons/adapter/g;)Landroid/view/View;", "mmdp-lib_release"}, k = 2, mv = {2, 2, 0}, xi = 48)
public final class SelectionBehaviorsKt {
    @Nullable
    public static final <VT extends g> View findViewWithBaseAdapter(@NotNull RecyclerView.q qVar, @Nullable e<VT> eVar, @NotNull VT vt) {
        Intrinsics.checkNotNullParameter(qVar, "<this>");
        Intrinsics.checkNotNullParameter(vt, "item");
        if (eVar != null) {
            return qVar.findViewByPosition(eVar.getViewTypePosition(vt));
        }
        return null;
    }
}
