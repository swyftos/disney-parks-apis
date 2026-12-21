package com.go.disney.disneycruise.common.adapter;

import android.graphics.Color;
import android.view.View;
import android.view.ViewGroup;
import androidx.core.content.ContextCompat;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.commons.adapter.DelegateAdapter;
import com.go.disney.disneycruise.R$color;
import com.go.disney.disneycruise.R$id;
import com.go.disney.disneycruise.R$layout;
import com.go.disney.disneycruise.athome.adapter.delegate.DelegateType;
import com.go.disney.disneycruise.common.view.LayoutViewHolder;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: CommonHorizontalSeparatorDA.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u0012\u0012\b\u0012\u00060\u0002R\u00020\u0000\u0012\u0004\u0012\u00020\u00030\u0001:\u0001\rB\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u0014\u0010\u0007\u001a\u00060\u0002R\u00020\u00002\u0006\u0010\b\u001a\u00020\tH\u0016J\u001c\u0010\n\u001a\u00020\u000b2\n\u0010\u0006\u001a\u00060\u0002R\u00020\u00002\u0006\u0010\f\u001a\u00020\u0003H\u0016R\u0014\u0010\u0006\u001a\b\u0018\u00010\u0002R\u00020\u0000X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u000e"}, d2 = {"Lcom/go/disney/disneycruise/common/adapter/CommonHorizontalSeparatorDA;", "Lcom/disney/wdpro/commons/adapter/DelegateAdapter;", "Lcom/go/disney/disneycruise/common/adapter/CommonHorizontalSeparatorDA$ViewHolder;", "Lcom/go/disney/disneycruise/common/adapter/CommonHorizontalSeparatorRM;", "<init>", "()V", "holder", "onCreateViewHolder", "parent", "Landroid/view/ViewGroup;", "onBindViewHolder", "", "item", "ViewHolder", "dcl-commons_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
public final class CommonHorizontalSeparatorDA implements DelegateAdapter<ViewHolder, CommonHorizontalSeparatorRM> {
    private ViewHolder holder;

    public ViewHolder onCreateViewHolder(ViewGroup parent) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        return new ViewHolder(this, parent);
    }

    public void onBindViewHolder(ViewHolder holder, CommonHorizontalSeparatorRM item) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        Intrinsics.checkNotNullParameter(item, "item");
        holder.bind$dcl_commons_release(item);
        this.holder = holder;
    }

    /* JADX INFO: compiled from: CommonHorizontalSeparatorDA.kt */
    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0003\b\u0086\u0004\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006J\u0015\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\u0002H\u0010¢\u0006\u0002\b\n¨\u0006\u000b"}, d2 = {"Lcom/go/disney/disneycruise/common/adapter/CommonHorizontalSeparatorDA$ViewHolder;", "Lcom/go/disney/disneycruise/common/view/LayoutViewHolder;", "Lcom/go/disney/disneycruise/common/adapter/CommonHorizontalSeparatorRM;", "parent", "Landroid/view/ViewGroup;", "<init>", "(Lcom/go/disney/disneycruise/common/adapter/CommonHorizontalSeparatorDA;Landroid/view/ViewGroup;)V", "bind", "", "item", "bind$dcl_commons_release", "dcl-commons_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
    public final class ViewHolder extends LayoutViewHolder<CommonHorizontalSeparatorRM> {
        final /* synthetic */ CommonHorizontalSeparatorDA this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ViewHolder(CommonHorizontalSeparatorDA commonHorizontalSeparatorDA, ViewGroup viewGroup) {
            super(viewGroup, R$layout.list_item_separator);
            Intrinsics.checkNotNullParameter(viewGroup, "parent");
            this.this$0 = commonHorizontalSeparatorDA;
        }

        public void bind$dcl_commons_release(CommonHorizontalSeparatorRM item) {
            Intrinsics.checkNotNullParameter(item, "item");
            View viewFindViewById = ((RecyclerView.ViewHolder) this).itemView.findViewById(R$id.separator);
            if (item.getColorRes() != null) {
                viewFindViewById.setBackgroundColor(ContextCompat.getColor(((RecyclerView.ViewHolder) this).itemView.getContext(), item.getColorRes().intValue()));
                return;
            }
            if (item.getBackgroundColor() != null) {
                try {
                    viewFindViewById.setBackgroundColor(Color.parseColor(item.getBackgroundColor()));
                    return;
                } catch (Exception e) {
                    viewFindViewById.setBackgroundColor(-7829368);
                    e.printStackTrace();
                    return;
                }
            }
            viewFindViewById.setBackgroundColor(ContextCompat.getColor(((RecyclerView.ViewHolder) this).itemView.getContext(), R$color.view_separator));
        }
    }
}
