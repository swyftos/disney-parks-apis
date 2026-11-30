package com.disney.wdpro.facilityui.search;

import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.gms.actions.SearchIntents;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import org.apache.tika.mime.MimeTypesReaderMetKeys;
import org.jetbrains.annotations.NotNull;
import uo.SAYTCell;
import uo.SuggestedSearchCellModel;

/* JADX INFO: loaded from: dlr-dex\classes35.dex */
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010!\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001\u001dB\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u001f\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\f\u0010\rJ\u001f\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u000e\u001a\u00020\u000b2\u0006\u0010\u000f\u001a\u00020\tH\u0016¢\u0006\u0004\b\u0011\u0010\u0012J-\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u000e\u001a\u00020\u000b2\u0006\u0010\u000f\u001a\u00020\t2\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00140\u0013H\u0016¢\u0006\u0004\b\u0011\u0010\u0016J\u001b\u0010\u0019\u001a\u00020\u00102\f\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00020\u0017¢\u0006\u0004\b\u0019\u0010\u001aJ\u001b\u0010\u001b\u001a\u00020\u00102\f\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00020\u0017¢\u0006\u0004\b\u001b\u0010\u001aR\u0016\u0010\u001c\u001a\u00020\t8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001c\u0010\u001b¨\u0006\u001e"}, d2 = {"Lcom/disney/wdpro/facilityui/search/p0;", "Lcom/disney/wdpro/commons/adapter/e;", "Lcom/disney/wdpro/commons/adapter/g;", "Lcom/disney/wdpro/facilityui/search/p0$a;", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, "<init>", "(Lcom/disney/wdpro/facilityui/search/p0$a;)V", "Landroid/view/ViewGroup;", "parent", "", "viewType", "Landroidx/recyclerview/widget/RecyclerView$g0;", "onCreateViewHolder", "(Landroid/view/ViewGroup;I)Landroidx/recyclerview/widget/RecyclerView$g0;", "holder", "position", "", "onBindViewHolder", "(Landroidx/recyclerview/widget/RecyclerView$g0;I)V", "", "", "payloads", "(Landroidx/recyclerview/widget/RecyclerView$g0;ILjava/util/List;)V", "", "items", "J", "(Ljava/util/List;)V", "I", MimeTypesReaderMetKeys.MATCH_OFFSET_ATTR, "a", "facility-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class p0 extends com.disney.wdpro.commons.adapter.e<com.disney.wdpro.commons.adapter.g> {
    private int offset;

    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J\u001f\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H&¢\u0006\u0004\b\u0007\u0010\b¨\u0006\tÀ\u0006\u0003"}, d2 = {"Lcom/disney/wdpro/facilityui/search/p0$a;", "", "Luo/c;", SearchIntents.EXTRA_QUERY, "", "position", "", "B", "(Luo/c;I)V", "facility-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public interface a {
        void B(@NotNull uo.c query, int position);
    }

    public p0(@NotNull a aVar) {
        Intrinsics.checkNotNullParameter(aVar, ServiceSpecificExtraArgs.CastExtraArgs.LISTENER);
        ((com.disney.wdpro.commons.adapter.e) this).delegateAdapters.k(SuggestedSearchCellModel.VIEW_TYPE, new s0(aVar));
        ((com.disney.wdpro.commons.adapter.e) this).delegateAdapters.k(SAYTCell.VIEW_TYPE, new r0(aVar));
    }

    public final void I(@NotNull List<? extends com.disney.wdpro.commons.adapter.g> items) {
        Intrinsics.checkNotNullParameter(items, "items");
        this.offset = 0;
        super.setItemsAndNotify(items);
    }

    public final void J(@NotNull List<? extends com.disney.wdpro.commons.adapter.g> items) {
        Intrinsics.checkNotNullParameter(items, "items");
        Object objFirstOrNull = CollectionsKt.firstOrNull(items);
        SAYTCell sAYTCell = objFirstOrNull instanceof SAYTCell ? (SAYTCell) objFirstOrNull : null;
        int i = 0;
        if (sAYTCell != null && sAYTCell.getIsSearchButton()) {
            i = 1;
        }
        this.offset = i;
        super.setItemsAndNotify(items);
    }

    public void onBindViewHolder(@NotNull RecyclerView.g0 holder, int position) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        int i = position - this.offset;
        int itemCount = getItemCount() - this.offset;
        Object objE = ((com.disney.wdpro.commons.adapter.e) this).delegateAdapters.e(getItemViewType(position));
        Intrinsics.checkNotNull(objE, "null cannot be cast to non-null type com.disney.wdpro.facilityui.search.SearchDelegateAdapter<@[FlexibleNullability] androidx.recyclerview.widget.RecyclerView.ViewHolder?, @[FlexibleNullability] com.disney.wdpro.commons.adapter.RecyclerViewType?>");
        ((g) objE).c(holder, (com.disney.wdpro.commons.adapter.g) ((com.disney.wdpro.commons.adapter.e) this).items.get(position), i, itemCount);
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

    public void onBindViewHolder(@NotNull RecyclerView.g0 holder, int position, @NotNull List<Object> payloads) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        Intrinsics.checkNotNullParameter(payloads, "payloads");
        onBindViewHolder(holder, position);
    }
}
