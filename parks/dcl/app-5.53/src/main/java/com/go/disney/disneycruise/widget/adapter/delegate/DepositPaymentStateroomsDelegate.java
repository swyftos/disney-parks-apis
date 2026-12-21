package com.go.disney.disneycruise.widget.adapter.delegate;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.go.disney.disneycruise.R$id;
import com.go.disney.disneycruise.R$layout;
import com.go.disney.disneycruise.athome.adapter.delegate.DelegateType;
import com.go.disney.disneycruise.onboard.analytics.OnBoardMetricsAnalyticsConstants;
import com.go.disney.disneycruise.widget.DepositPaymentStateroomItemView;
import com.go.disney.disneycruise.widget.adapter.Delegate;
import com.go.disney.disneycruise.widget.adapter.delegate.model.DepositPaymentStateroomItem;
import com.go.disney.disneycruise.widget.adapter.delegate.model.DepositPaymentStateroomSectionItem;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: DepositPaymentStateroomsDelegate.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u0012\u0012\b\u0012\u00060\u0002R\u00020\u0000\u0012\u0004\u0012\u00020\u00030\u0001:\u0001\rB\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u0014\u0010\u0006\u001a\u00060\u0002R\u00020\u00002\u0006\u0010\u0007\u001a\u00020\bH\u0016J\u001c\u0010\t\u001a\u00020\n2\n\u0010\u000b\u001a\u00060\u0002R\u00020\u00002\u0006\u0010\f\u001a\u00020\u0003H\u0016¨\u0006\u000e"}, d2 = {"Lcom/go/disney/disneycruise/widget/adapter/delegate/DepositPaymentStateroomsDelegate;", "Lcom/go/disney/disneycruise/widget/adapter/Delegate;", "Lcom/go/disney/disneycruise/widget/adapter/delegate/DepositPaymentStateroomsDelegate$ViewHolder;", "Lcom/go/disney/disneycruise/widget/adapter/delegate/model/DepositPaymentStateroomSectionItem;", "<init>", "()V", "onCreateViewHolder", "parent", "Landroid/view/ViewGroup;", "onBindViewHolder", "", "holder", "item", "ViewHolder", "dcl-commons_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
public final class DepositPaymentStateroomsDelegate implements Delegate<ViewHolder, DepositPaymentStateroomSectionItem> {
    @Override // com.go.disney.disneycruise.widget.adapter.Delegate
    public ViewHolder onCreateViewHolder(ViewGroup parent) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        return new ViewHolder(this, parent);
    }

    @Override // com.go.disney.disneycruise.widget.adapter.Delegate
    public void onBindViewHolder(ViewHolder holder, DepositPaymentStateroomSectionItem item) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        Intrinsics.checkNotNullParameter(item, "item");
        holder.bind$dcl_commons_release(item);
    }

    /* JADX INFO: compiled from: DepositPaymentStateroomsDelegate.kt */
    @Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\b\u0086\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0015\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000bH\u0000¢\u0006\u0002\b\fJ\u0018\u0010\r\u001a\u00020\t2\u000e\u0010\u000e\u001a\n\u0012\u0004\u0012\u00020\u0010\u0018\u00010\u000fH\u0002R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0011"}, d2 = {"Lcom/go/disney/disneycruise/widget/adapter/delegate/DepositPaymentStateroomsDelegate$ViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "parent", "Landroid/view/ViewGroup;", "<init>", "(Lcom/go/disney/disneycruise/widget/adapter/delegate/DepositPaymentStateroomsDelegate;Landroid/view/ViewGroup;)V", "itemContainer", "Landroid/widget/LinearLayout;", "bind", "", "item", "Lcom/go/disney/disneycruise/widget/adapter/delegate/model/DepositPaymentStateroomSectionItem;", "bind$dcl_commons_release", "createItems", OnBoardMetricsAnalyticsConstants.ITEMS, "", "Lcom/go/disney/disneycruise/widget/adapter/delegate/model/DepositPaymentStateroomItem;", "dcl-commons_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
    @SourceDebugExtension({"SMAP\nDepositPaymentStateroomsDelegate.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DepositPaymentStateroomsDelegate.kt\ncom/go/disney/disneycruise/widget/adapter/delegate/DepositPaymentStateroomsDelegate$ViewHolder\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,55:1\n1557#2:56\n1628#2,3:57\n*S KotlinDebug\n*F\n+ 1 DepositPaymentStateroomsDelegate.kt\ncom/go/disney/disneycruise/widget/adapter/delegate/DepositPaymentStateroomsDelegate$ViewHolder\n*L\n41#1:56\n41#1:57,3\n*E\n"})
    public final class ViewHolder extends RecyclerView.ViewHolder {
        private final LinearLayout itemContainer;
        final /* synthetic */ DepositPaymentStateroomsDelegate this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ViewHolder(DepositPaymentStateroomsDelegate depositPaymentStateroomsDelegate, ViewGroup viewGroup) {
            super(LayoutInflater.from(viewGroup.getContext()).inflate(R$layout.view_deposit_payment_staterooms, viewGroup, false));
            Intrinsics.checkNotNullParameter(viewGroup, "parent");
            this.this$0 = depositPaymentStateroomsDelegate;
            View viewFindViewById = ((RecyclerView.ViewHolder) this).itemView.findViewById(R$id.stateroom_container);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
            this.itemContainer = (LinearLayout) viewFindViewById;
        }

        public final void bind$dcl_commons_release(DepositPaymentStateroomSectionItem item) {
            Intrinsics.checkNotNullParameter(item, "item");
            createItems(item.getItems());
        }

        private final void createItems(List<DepositPaymentStateroomItem> items) {
            if (items != null) {
                this.itemContainer.removeAllViews();
                List<DepositPaymentStateroomItem> list = items;
                ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
                for (DepositPaymentStateroomItem depositPaymentStateroomItem : list) {
                    if (depositPaymentStateroomItem.getVisible()) {
                        DepositPaymentStateroomItemView depositPaymentStateroomItemView = new DepositPaymentStateroomItemView(((RecyclerView.ViewHolder) this).itemView.getContext());
                        depositPaymentStateroomItemView.setTitle(depositPaymentStateroomItem.getTitle());
                        depositPaymentStateroomItemView.setPrice(depositPaymentStateroomItem.getPrice());
                        this.itemContainer.addView(depositPaymentStateroomItemView);
                    }
                    arrayList.add(Unit.INSTANCE);
                }
            }
        }
    }
}
