package com.go.disney.disneycruise.common.adapter;

import android.graphics.Color;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.collection.SparseArrayCompat;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.commons.adapter.DelegateAdapter;
import com.go.disney.disneycruise.R$id;
import com.go.disney.disneycruise.R$layout;
import com.go.disney.disneycruise.athome.adapter.delegate.DelegateType;
import com.go.disney.disneycruise.common.ext.IntUtils;
import com.go.disney.disneycruise.common.view.LayoutViewHolder;
import com.go.disney.disneycruise.sdui.view.GenericServiceDrivenAdapter;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: CommonGridDA.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u0012\u0012\b\u0012\u00060\u0002R\u00020\u0000\u0012\u0004\u0012\u00020\u00030\u0001:\u0001\u0011B\u001d\u0012\u0014\u0010\u0004\u001a\u0010\u0012\f\u0012\n\u0012\u0002\b\u0003\u0012\u0002\b\u00030\u00010\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u0014\u0010\u000b\u001a\u00060\u0002R\u00020\u00002\u0006\u0010\f\u001a\u00020\rH\u0016J\u001c\u0010\u000e\u001a\u00020\u000f2\n\u0010\n\u001a\u00060\u0002R\u00020\u00002\u0006\u0010\u0010\u001a\u00020\u0003H\u0016R\u001f\u0010\u0004\u001a\u0010\u0012\f\u0012\n\u0012\u0002\b\u0003\u0012\u0002\b\u00030\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0014\u0010\n\u001a\b\u0018\u00010\u0002R\u00020\u0000X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0012"}, d2 = {"Lcom/go/disney/disneycruise/common/adapter/CommonGridDA;", "Lcom/disney/wdpro/commons/adapter/DelegateAdapter;", "Lcom/go/disney/disneycruise/common/adapter/CommonGridDA$ViewHolder;", "Lcom/go/disney/disneycruise/common/adapter/CommonGridRM;", "delegates", "Landroidx/collection/SparseArrayCompat;", "<init>", "(Landroidx/collection/SparseArrayCompat;)V", "getDelegates", "()Landroidx/collection/SparseArrayCompat;", "holder", "onCreateViewHolder", "parent", "Landroid/view/ViewGroup;", "onBindViewHolder", "", "item", "ViewHolder", "dcl-commons_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
public final class CommonGridDA implements DelegateAdapter<ViewHolder, CommonGridRM> {
    private final SparseArrayCompat<DelegateAdapter<?, ?>> delegates;
    private ViewHolder holder;

    public CommonGridDA(SparseArrayCompat<DelegateAdapter<?, ?>> sparseArrayCompat) {
        Intrinsics.checkNotNullParameter(sparseArrayCompat, "delegates");
        this.delegates = sparseArrayCompat;
    }

    public final SparseArrayCompat<DelegateAdapter<?, ?>> getDelegates() {
        return this.delegates;
    }

    public ViewHolder onCreateViewHolder(ViewGroup parent) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        return new ViewHolder(this, parent);
    }

    public void onBindViewHolder(ViewHolder holder, CommonGridRM item) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        Intrinsics.checkNotNullParameter(item, "item");
        holder.bind$dcl_commons_release(item);
        this.holder = holder;
    }

    /* JADX INFO: compiled from: CommonGridDA.kt */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\b\u0086\u0004\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006J\u0015\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\u0002H\u0010¢\u0006\u0002\b\fR\u000e\u0010\u0007\u001a\u00020\bX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\r"}, d2 = {"Lcom/go/disney/disneycruise/common/adapter/CommonGridDA$ViewHolder;", "Lcom/go/disney/disneycruise/common/view/LayoutViewHolder;", "Lcom/go/disney/disneycruise/common/adapter/CommonGridRM;", "parent", "Landroid/view/ViewGroup;", "<init>", "(Lcom/go/disney/disneycruise/common/adapter/CommonGridDA;Landroid/view/ViewGroup;)V", "contentAdapter", "Lcom/go/disney/disneycruise/sdui/view/GenericServiceDrivenAdapter;", "bind", "", "item", "bind$dcl_commons_release", "dcl-commons_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
    public final class ViewHolder extends LayoutViewHolder<CommonGridRM> {
        private final GenericServiceDrivenAdapter contentAdapter;
        final /* synthetic */ CommonGridDA this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ViewHolder(CommonGridDA commonGridDA, ViewGroup viewGroup) {
            super(viewGroup, R$layout.list_item_grid);
            Intrinsics.checkNotNullParameter(viewGroup, "parent");
            this.this$0 = commonGridDA;
            GenericServiceDrivenAdapter genericServiceDrivenAdapter = new GenericServiceDrivenAdapter();
            this.contentAdapter = genericServiceDrivenAdapter;
            genericServiceDrivenAdapter.registerDelegates(commonGridDA.getDelegates());
        }

        public void bind$dcl_commons_release(CommonGridRM item) {
            Intrinsics.checkNotNullParameter(item, "item");
            RecyclerView recyclerViewFindViewById = ((RecyclerView.ViewHolder) this).itemView.findViewById(R$id.gridContent);
            recyclerViewFindViewById.setNestedScrollingEnabled(false);
            recyclerViewFindViewById.setImportantForAccessibility(2);
            recyclerViewFindViewById.setLayoutManager(new GridLayoutManager(((RecyclerView.ViewHolder) this).itemView.getContext(), item.getColumns()));
            recyclerViewFindViewById.setAdapter(this.contentAdapter);
            String backgroundColor = item.getBackgroundColor();
            if (backgroundColor != null) {
                recyclerViewFindViewById.setBackgroundColor(Color.parseColor(backgroundColor));
            }
            if (recyclerViewFindViewById.getItemDecorationCount() == 0 && item.getColumns() > 1 && item.getSpacing() > 0) {
                recyclerViewFindViewById.addItemDecoration(new CommonGridSpacingItemDecoration(item.getColumns(), item.getSpacing()));
            }
            Integer horizontalPadding = item.getHorizontalPadding();
            int iIntValue = horizontalPadding != null ? horizontalPadding.intValue() : 0;
            Integer verticalPadding = item.getVerticalPadding();
            int iIntValue2 = verticalPadding != null ? verticalPadding.intValue() : 0;
            ViewGroup.LayoutParams layoutParams = recyclerViewFindViewById.getLayoutParams();
            Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type android.widget.FrameLayout.LayoutParams");
            FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) layoutParams;
            layoutParams2.topMargin = IntUtils.convertPxToDp(iIntValue2);
            layoutParams2.bottomMargin = IntUtils.convertPxToDp(iIntValue2);
            layoutParams2.setMarginStart(IntUtils.convertPxToDp(iIntValue));
            layoutParams2.setMarginEnd(IntUtils.convertPxToDp(iIntValue));
            recyclerViewFindViewById.setLayoutParams(layoutParams2);
            this.contentAdapter.setData(item.getItems());
        }
    }
}
