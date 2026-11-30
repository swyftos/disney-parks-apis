package jt;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import androidx.collection.m1;
import androidx.recyclerview.widget.RecyclerView;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import ls.n2;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0007\u0018\u00002\u00020\u0001B\u0015\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u001f\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\f\u0010\rJ\u001f\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u000e\u001a\u00020\u000b2\u0006\u0010\u000f\u001a\u00020\tH\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u0015\u0010\u0014\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\t¢\u0006\u0004\b\u0014\u0010\u0015R\u0016\u0010\u0016\u001a\u00020\t8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0016\u0010\u0014¨\u0006\u0017"}, d2 = {"Ljt/o;", "Lcom/disney/wdpro/commons/adapter/b;", "", "Ljt/x;", "facilityTypes", "<init>", "(Ljava/util/List;)V", "Landroid/view/ViewGroup;", "parent", "", "viewType", "Landroidx/recyclerview/widget/RecyclerView$f0;", "onCreateViewHolder", "(Landroid/view/ViewGroup;I)Landroidx/recyclerview/widget/RecyclerView$f0;", "holder", "position", "", "onBindViewHolder", "(Landroidx/recyclerview/widget/RecyclerView$f0;I)V", "pos", "I", "(I)V", "selectedItemPos", "facility-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class o extends com.disney.wdpro.commons.adapter.b {
    private int selectedItemPos;

    /* JADX WARN: Type inference incomplete: some casts might be missing */
    public o(List<GenericFacilityTypeUIModel> list) {
        Intrinsics.checkNotNullParameter(list, "facilityTypes");
        this.delegateAdapters = new m1<>(0, 1, (DefaultConstructorMarker) null);
        this.items.addAll(list);
        this.delegateAdapters.m(9000, new p());
    }

    public final void I(int pos) {
        if (this.selectedItemPos != pos) {
            this.selectedItemPos = pos;
            notifyItemChanged(pos);
        }
    }

    @Override // com.disney.wdpro.commons.adapter.b, com.disney.wdpro.commons.adapter.e
    public void onBindViewHolder(RecyclerView.f0 holder, int position) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        com.disney.wdpro.commons.adapter.c cVar = (com.disney.wdpro.commons.adapter.c) this.delegateAdapters.e(getItemViewType(position));
        if (cVar != null) {
            cVar.onBindViewHolder(holder, (com.disney.wdpro.commons.adapter.g) this.items.get(position));
        }
        holder.itemView.setSelected(position == this.selectedItemPos);
        Context context = holder.itemView.getContext();
        View view = holder.itemView;
        Object obj = this.items.get(position);
        Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type com.disney.wdpro.facilityui.fragments.finder.GenericFacilityTypeUIModel");
        v80.b.r(view, new String[]{((GenericFacilityTypeUIModel) obj).getCategory().getName(), bp.m.a(context.getString(n2.accessibility_category_text)), (position + 1) + bp.m.a(context.getString(n2.cb_accessibility_of_suffix)) + this.items.size(), bp.m.a(context.getString(n2.cb_accessibility_button_suffix))});
    }

    @Override // com.disney.wdpro.commons.adapter.e
    public RecyclerView.f0 onCreateViewHolder(ViewGroup parent, int viewType) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        Object objE = this.delegateAdapters.e(viewType);
        Intrinsics.checkNotNull(objE);
        RecyclerView.f0 f0VarOnCreateViewHolder = ((com.disney.wdpro.commons.adapter.c) objE).onCreateViewHolder(parent);
        Intrinsics.checkNotNullExpressionValue(f0VarOnCreateViewHolder, "onCreateViewHolder(...)");
        return f0VarOnCreateViewHolder;
    }
}
