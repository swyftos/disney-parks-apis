package com.go.disney.disneycruise.common.adapter;

import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.commons.adapter.DelegateAdapter;
import com.go.disney.disneycruise.R$id;
import com.go.disney.disneycruise.R$layout;
import com.go.disney.disneycruise.athome.adapter.delegate.DelegateType;
import com.go.disney.disneycruise.common.view.LayoutViewHolder;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: ListItemDividerDA.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u0012\u0012\b\u0012\u00060\u0002R\u00020\u0000\u0012\u0004\u0012\u00020\u00030\u0001:\u0001\rB\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u0014\u0010\u0006\u001a\u00060\u0002R\u00020\u00002\u0006\u0010\u0007\u001a\u00020\bH\u0016J\u001c\u0010\t\u001a\u00020\n2\n\u0010\u000b\u001a\u00060\u0002R\u00020\u00002\u0006\u0010\f\u001a\u00020\u0003H\u0016¨\u0006\u000e"}, d2 = {"Lcom/go/disney/disneycruise/common/adapter/ListItemDividerDA;", "Lcom/disney/wdpro/commons/adapter/DelegateAdapter;", "Lcom/go/disney/disneycruise/common/adapter/ListItemDividerDA$ViewHolder;", "Lcom/go/disney/disneycruise/common/adapter/ListItemDividerRM;", "<init>", "()V", "onCreateViewHolder", "parent", "Landroid/view/ViewGroup;", "onBindViewHolder", "", "holder", "item", "ViewHolder", "dcl-commons_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
public final class ListItemDividerDA implements DelegateAdapter<ViewHolder, ListItemDividerRM> {
    public ViewHolder onCreateViewHolder(ViewGroup parent) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        return new ViewHolder(this, parent);
    }

    public void onBindViewHolder(ViewHolder holder, ListItemDividerRM item) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        Intrinsics.checkNotNullParameter(item, "item");
        holder.bind$dcl_commons_release(item);
    }

    /* JADX INFO: compiled from: ListItemDividerDA.kt */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0003\b\u0086\u0004\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006J\u0015\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u0002H\u0010¢\u0006\u0002\b\u000fR\u0018\u0010\u0007\u001a\n \t*\u0004\u0018\u00010\b0\bX\u0082\u0004¢\u0006\u0004\n\u0002\u0010\nR\u0018\u0010\u000b\u001a\n \t*\u0004\u0018\u00010\b0\bX\u0082\u0004¢\u0006\u0004\n\u0002\u0010\n¨\u0006\u0010"}, d2 = {"Lcom/go/disney/disneycruise/common/adapter/ListItemDividerDA$ViewHolder;", "Lcom/go/disney/disneycruise/common/view/LayoutViewHolder;", "Lcom/go/disney/disneycruise/common/adapter/ListItemDividerRM;", "parent", "Landroid/view/ViewGroup;", "<init>", "(Lcom/go/disney/disneycruise/common/adapter/ListItemDividerDA;Landroid/view/ViewGroup;)V", "lineWithMargin", "Landroid/view/View;", "kotlin.jvm.PlatformType", "Landroid/view/View;", "lineWithoutMargin", "bind", "", "item", "bind$dcl_commons_release", "dcl-commons_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
    @SourceDebugExtension({"SMAP\nListItemDividerDA.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ListItemDividerDA.kt\ncom/go/disney/disneycruise/common/adapter/ListItemDividerDA$ViewHolder\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,54:1\n1#2:55\n*E\n"})
    public final class ViewHolder extends LayoutViewHolder<ListItemDividerRM> {
        private final View lineWithMargin;
        private final View lineWithoutMargin;
        final /* synthetic */ ListItemDividerDA this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ViewHolder(ListItemDividerDA listItemDividerDA, ViewGroup viewGroup) {
            super(viewGroup, R$layout.list_items_cta_view_divider);
            Intrinsics.checkNotNullParameter(viewGroup, "parent");
            this.this$0 = listItemDividerDA;
            this.lineWithMargin = ((RecyclerView.ViewHolder) this).itemView.findViewById(R$id.lineWithMargin);
            this.lineWithoutMargin = ((RecyclerView.ViewHolder) this).itemView.findViewById(R$id.lineWithoutMargin);
        }

        public void bind$dcl_commons_release(ListItemDividerRM item) {
            Intrinsics.checkNotNullParameter(item, "item");
            if (item.getWithoutMargins()) {
                this.lineWithMargin.setVisibility(8);
                this.lineWithoutMargin.setVisibility(0);
            } else {
                this.lineWithMargin.setVisibility(0);
                this.lineWithoutMargin.setVisibility(8);
            }
            Integer dividerColor = item.getDividerColor();
            if (dividerColor != null) {
                int iIntValue = dividerColor.intValue();
                View view = this.lineWithMargin;
                if (view.getVisibility() == 0) {
                    view.setBackgroundResource(iIntValue);
                }
                View view2 = this.lineWithoutMargin;
                if (view2.getVisibility() == 0) {
                    view2.setBackgroundResource(iIntValue);
                }
            }
            Integer marginTop = item.getMarginTop();
            if (marginTop != null) {
                int iIntValue2 = marginTop.intValue();
                View view3 = this.lineWithMargin;
                ViewGroup.LayoutParams layoutParams = view3.getLayoutParams();
                Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
                ((ViewGroup.MarginLayoutParams) layoutParams).topMargin = view3.getContext().getResources().getDimensionPixelSize(iIntValue2);
                View view4 = this.lineWithoutMargin;
                ViewGroup.LayoutParams layoutParams2 = view4.getLayoutParams();
                Intrinsics.checkNotNull(layoutParams2, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
                ((ViewGroup.MarginLayoutParams) layoutParams2).topMargin = view4.getContext().getResources().getDimensionPixelSize(iIntValue2);
            }
            Integer marginBottom = item.getMarginBottom();
            if (marginBottom != null) {
                int iIntValue3 = marginBottom.intValue();
                View view5 = this.lineWithMargin;
                ViewGroup.LayoutParams layoutParams3 = view5.getLayoutParams();
                Intrinsics.checkNotNull(layoutParams3, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
                ((ViewGroup.MarginLayoutParams) layoutParams3).bottomMargin = view5.getContext().getResources().getDimensionPixelSize(iIntValue3);
                View view6 = this.lineWithoutMargin;
                ViewGroup.LayoutParams layoutParams4 = view6.getLayoutParams();
                Intrinsics.checkNotNull(layoutParams4, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
                ((ViewGroup.MarginLayoutParams) layoutParams4).bottomMargin = view6.getContext().getResources().getDimensionPixelSize(iIntValue3);
            }
            Integer dividerHeight = item.getDividerHeight();
            if (dividerHeight != null) {
                int iIntValue4 = dividerHeight.intValue();
                View view7 = this.lineWithMargin;
                ViewGroup.LayoutParams layoutParams5 = view7.getLayoutParams();
                Intrinsics.checkNotNull(layoutParams5, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
                ((ViewGroup.MarginLayoutParams) layoutParams5).height = view7.getContext().getResources().getDimensionPixelSize(iIntValue4);
                View view8 = this.lineWithoutMargin;
                ViewGroup.LayoutParams layoutParams6 = view8.getLayoutParams();
                Intrinsics.checkNotNull(layoutParams6, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
                ((ViewGroup.MarginLayoutParams) layoutParams6).height = view8.getContext().getResources().getDimensionPixelSize(iIntValue4);
            }
        }
    }
}
