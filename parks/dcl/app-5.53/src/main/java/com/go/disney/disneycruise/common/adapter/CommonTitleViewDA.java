package com.go.disney.disneycruise.common.adapter;

import android.view.View;
import android.view.ViewGroup;
import androidx.core.content.ContextCompat;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.commons.adapter.DelegateAdapter;
import com.go.disney.disneycruise.R$id;
import com.go.disney.disneycruise.R$layout;
import com.go.disney.disneycruise.athome.adapter.delegate.DelegateType;
import com.go.disney.disneycruise.common.view.CommonTitleView;
import com.go.disney.disneycruise.common.view.LayoutViewHolder;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: CommonTitleViewDA.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u0012\u0012\b\u0012\u00060\u0002R\u00020\u0000\u0012\u0004\u0012\u00020\u00030\u0001:\u0001\rB\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u0014\u0010\u0006\u001a\u00060\u0002R\u00020\u00002\u0006\u0010\u0007\u001a\u00020\bH\u0016J\u001c\u0010\t\u001a\u00020\n2\n\u0010\u000b\u001a\u00060\u0002R\u00020\u00002\u0006\u0010\f\u001a\u00020\u0003H\u0016¨\u0006\u000e"}, d2 = {"Lcom/go/disney/disneycruise/common/adapter/CommonTitleViewDA;", "Lcom/disney/wdpro/commons/adapter/DelegateAdapter;", "Lcom/go/disney/disneycruise/common/adapter/CommonTitleViewDA$ViewHolder;", "Lcom/go/disney/disneycruise/common/adapter/CommonTitleViewRM;", "<init>", "()V", "onCreateViewHolder", "parent", "Landroid/view/ViewGroup;", "onBindViewHolder", "", "holder", "item", "ViewHolder", "dcl-commons_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
public final class CommonTitleViewDA implements DelegateAdapter<ViewHolder, CommonTitleViewRM> {
    public ViewHolder onCreateViewHolder(ViewGroup parent) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        return new ViewHolder(this, parent);
    }

    public void onBindViewHolder(ViewHolder holder, CommonTitleViewRM item) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        Intrinsics.checkNotNullParameter(item, "item");
        holder.bind$dcl_commons_release(item);
    }

    /* JADX INFO: compiled from: CommonTitleViewDA.kt */
    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0003\b\u0086\u0004\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006J\u0015\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\u0002H\u0010¢\u0006\u0002\b\n¨\u0006\u000b"}, d2 = {"Lcom/go/disney/disneycruise/common/adapter/CommonTitleViewDA$ViewHolder;", "Lcom/go/disney/disneycruise/common/view/LayoutViewHolder;", "Lcom/go/disney/disneycruise/common/adapter/CommonTitleViewRM;", "parent", "Landroid/view/ViewGroup;", "<init>", "(Lcom/go/disney/disneycruise/common/adapter/CommonTitleViewDA;Landroid/view/ViewGroup;)V", "bind", "", "item", "bind$dcl_commons_release", "dcl-commons_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
    public final class ViewHolder extends LayoutViewHolder<CommonTitleViewRM> {
        final /* synthetic */ CommonTitleViewDA this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ViewHolder(CommonTitleViewDA commonTitleViewDA, ViewGroup viewGroup) {
            super(viewGroup, R$layout.layout_common_title_view);
            Intrinsics.checkNotNullParameter(viewGroup, "parent");
            this.this$0 = commonTitleViewDA;
        }

        public void bind$dcl_commons_release(CommonTitleViewRM item) {
            int iIntValue;
            int iIntValue2;
            int iIntValue3;
            int iIntValue4;
            Intrinsics.checkNotNullParameter(item, "item");
            CommonTitleView commonTitleView = (CommonTitleView) ((RecyclerView.ViewHolder) this).itemView.findViewById(R$id.commonViewTitle);
            commonTitleView.setTitle(item.getTitle());
            String contentDescription = item.getContentDescription();
            if (contentDescription != null) {
                commonTitleView.setContentDescription(contentDescription);
            }
            commonTitleView.setCommonTitleViewId(item.getCommonTitleViewId());
            Integer marginTop = item.getMarginTop();
            if (marginTop != null) {
                int iIntValue5 = marginTop.intValue();
                View view = ((RecyclerView.ViewHolder) this).itemView;
                ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
                Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
                ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
                marginLayoutParams.topMargin = ((RecyclerView.ViewHolder) this).itemView.getContext().getResources().getDimensionPixelSize(iIntValue5);
                view.setLayoutParams(marginLayoutParams);
            }
            Integer marginBottom = item.getMarginBottom();
            if (marginBottom != null) {
                int iIntValue6 = marginBottom.intValue();
                View view2 = ((RecyclerView.ViewHolder) this).itemView;
                ViewGroup.LayoutParams layoutParams2 = view2.getLayoutParams();
                Intrinsics.checkNotNull(layoutParams2, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
                ViewGroup.MarginLayoutParams marginLayoutParams2 = (ViewGroup.MarginLayoutParams) layoutParams2;
                marginLayoutParams2.bottomMargin = ((RecyclerView.ViewHolder) this).itemView.getContext().getResources().getDimensionPixelSize(iIntValue6);
                view2.setLayoutParams(marginLayoutParams2);
            }
            Integer bgColor = item.getBgColor();
            if (bgColor != null) {
                int iIntValue7 = bgColor.intValue();
                View view3 = ((RecyclerView.ViewHolder) this).itemView;
                view3.setBackgroundColor(ContextCompat.getColor(view3.getContext(), iIntValue7));
            }
            Integer startPadding = item.getStartPadding();
            int dimensionPixelSize = 0;
            int dimensionPixelSize2 = (startPadding == null || (iIntValue4 = startPadding.intValue()) <= 0) ? 0 : ((RecyclerView.ViewHolder) this).itemView.getResources().getDimensionPixelSize(iIntValue4);
            Integer endPadding = item.getEndPadding();
            int dimensionPixelSize3 = (endPadding == null || (iIntValue3 = endPadding.intValue()) <= 0) ? 0 : ((RecyclerView.ViewHolder) this).itemView.getResources().getDimensionPixelSize(iIntValue3);
            Integer topPadding = item.getTopPadding();
            int dimensionPixelSize4 = (topPadding == null || (iIntValue2 = topPadding.intValue()) <= 0) ? 0 : ((RecyclerView.ViewHolder) this).itemView.getResources().getDimensionPixelSize(iIntValue2);
            Integer bottomPadding = item.getBottomPadding();
            if (bottomPadding != null && (iIntValue = bottomPadding.intValue()) > 0) {
                dimensionPixelSize = ((RecyclerView.ViewHolder) this).itemView.getResources().getDimensionPixelSize(iIntValue);
            }
            ((RecyclerView.ViewHolder) this).itemView.setPadding(dimensionPixelSize2, dimensionPixelSize4, dimensionPixelSize3, dimensionPixelSize);
        }
    }
}
