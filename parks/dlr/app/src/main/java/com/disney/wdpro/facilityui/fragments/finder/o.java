package com.disney.wdpro.facilityui.fragments.finder;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import androidx.collection.m1;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.facilityui.n2;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes35.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0007\u0018\u00002\u00020\u0001B\u0015\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u001f\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\f\u0010\rJ\u001f\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u000e\u001a\u00020\u000b2\u0006\u0010\u000f\u001a\u00020\tH\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u0015\u0010\u0014\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\t¢\u0006\u0004\b\u0014\u0010\u0015R\u0016\u0010\u0016\u001a\u00020\t8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0016\u0010\u0014¨\u0006\u0017"}, d2 = {"Lcom/disney/wdpro/facilityui/fragments/finder/o;", "Lcom/disney/wdpro/commons/adapter/b;", "", "Lcom/disney/wdpro/facilityui/fragments/finder/x;", "facilityTypes", "<init>", "(Ljava/util/List;)V", "Landroid/view/ViewGroup;", "parent", "", "viewType", "Landroidx/recyclerview/widget/RecyclerView$g0;", "onCreateViewHolder", "(Landroid/view/ViewGroup;I)Landroidx/recyclerview/widget/RecyclerView$g0;", "holder", "position", "", "onBindViewHolder", "(Landroidx/recyclerview/widget/RecyclerView$g0;I)V", "pos", "I", "(I)V", "selectedItemPos", "facility-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class o extends com.disney.wdpro.commons.adapter.b {
    private int selectedItemPos;

    public o(@NotNull List<GenericFacilityTypeUIModel> list) {
        Intrinsics.checkNotNullParameter(list, "facilityTypes");
        ((com.disney.wdpro.commons.adapter.e) this).delegateAdapters = new m1(0, 1, (DefaultConstructorMarker) null);
        ((com.disney.wdpro.commons.adapter.e) this).items.addAll(list);
        ((com.disney.wdpro.commons.adapter.e) this).delegateAdapters.k(9000, new p());
    }

    public final void I(int pos) {
        if (this.selectedItemPos != pos) {
            this.selectedItemPos = pos;
            notifyItemChanged(pos);
        }
    }

    public void onBindViewHolder(@NotNull RecyclerView.g0 holder, int position) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        com.disney.wdpro.commons.adapter.c cVar = (com.disney.wdpro.commons.adapter.c) ((com.disney.wdpro.commons.adapter.e) this).delegateAdapters.e(getItemViewType(position));
        if (cVar != null) {
            cVar.onBindViewHolder(holder, (com.disney.wdpro.commons.adapter.g) ((com.disney.wdpro.commons.adapter.e) this).items.get(position));
        }
        holder.itemView.setSelected(position == this.selectedItemPos);
        Context context = holder.itemView.getContext();
        View view = holder.itemView;
        Object obj = ((com.disney.wdpro.commons.adapter.e) this).items.get(position);
        Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type com.disney.wdpro.facilityui.fragments.finder.GenericFacilityTypeUIModel");
        com.disney.wdpro.support.util.b.z(view, new String[]{((GenericFacilityTypeUIModel) obj).getCategory().getName(), com.disney.wdpro.commons.utils.m.a(context.getString(n2.accessibility_category_text)), (position + 1) + com.disney.wdpro.commons.utils.m.a(context.getString(n2.cb_accessibility_of_suffix)) + ((com.disney.wdpro.commons.adapter.e) this).items.size(), com.disney.wdpro.commons.utils.m.a(context.getString(n2.cb_accessibility_button_suffix))});
    }

    @NotNull
    public RecyclerView.g0 onCreateViewHolder(@NotNull ViewGroup parent, int viewType) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        Object objE = ((com.disney.wdpro.commons.adapter.e) this).delegateAdapters.e(viewType);
        Intrinsics.checkNotNull(objE);
        RecyclerView.g0 g0VarOnCreateViewHolder = ((com.disney.wdpro.commons.adapter.c) objE).onCreateViewHolder(parent);
        Intrinsics.checkNotNullExpressionValue(g0VarOnCreateViewHolder, "onCreateViewHolder(...)");
        return g0VarOnCreateViewHolder;
    }
}
