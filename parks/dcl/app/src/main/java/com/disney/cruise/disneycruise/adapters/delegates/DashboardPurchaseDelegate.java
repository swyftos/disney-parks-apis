package com.disney.cruise.disneycruise.adapters.delegates;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.adobe.marketing.mobile.messaging.MessagingConstants;
import com.disney.cruise.disneycruise.R$id;
import com.disney.cruise.disneycruise.R$layout;
import com.disney.cruise.disneycruise.model.DashboardPurchaseHeader;
import com.disney.wdpro.commons.adapter.DelegateAdapter;
import com.google.android.gms.analytics.ecommerce.ProductAction;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jivesoftware.smack.packet.Bind;
import org.jivesoftware.smack.packet.Message;

/* JADX INFO: compiled from: DashboardPurchaseDelegate.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\u0018\u00002\u0012\u0012\b\u0012\u00060\u0002R\u00020\u0000\u0012\u0004\u0012\u00020\u00030\u0001:\u0002\u000f\u0010B\u0011\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u0014\u0010\b\u001a\u00060\u0002R\u00020\u00002\u0006\u0010\t\u001a\u00020\nH\u0016J\u001c\u0010\u000b\u001a\u00020\f2\n\u0010\r\u001a\u00060\u0002R\u00020\u00002\u0006\u0010\u000e\u001a\u00020\u0003H\u0016R\u0010\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0011"}, d2 = {"Lcom/disney/cruise/disneycruise/adapters/delegates/DashboardPurchaseDelegate;", "Lcom/disney/wdpro/commons/adapter/DelegateAdapter;", "Lcom/disney/cruise/disneycruise/adapters/delegates/DashboardPurchaseDelegate$ViewHolder;", "Lcom/disney/cruise/disneycruise/model/DashboardPurchaseHeader;", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, "Lcom/disney/cruise/disneycruise/adapters/delegates/DashboardPurchaseDelegate$PurchaseClickListener;", "<init>", "(Lcom/disney/cruise/disneycruise/adapters/delegates/DashboardPurchaseDelegate$PurchaseClickListener;)V", "onCreateViewHolder", Message.Thread.PARENT_ATTRIBUTE_NAME, "Landroid/view/ViewGroup;", "onBindViewHolder", "", "holder", ProductAction.ACTION_PURCHASE, "PurchaseClickListener", "ViewHolder", "disney-dcl_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class DashboardPurchaseDelegate implements DelegateAdapter<ViewHolder, DashboardPurchaseHeader> {
    private final PurchaseClickListener listener;

    /* JADX INFO: compiled from: DashboardPurchaseDelegate.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u0006À\u0006\u0001"}, d2 = {"Lcom/disney/cruise/disneycruise/adapters/delegates/DashboardPurchaseDelegate$PurchaseClickListener;", "", "onViewAllClicked", "", MessagingConstants.ContentCard.UIKeys.ACTION_URL, "", "disney-dcl_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public interface PurchaseClickListener {
        void onViewAllClicked(String actionUrl);
    }

    public DashboardPurchaseDelegate(PurchaseClickListener purchaseClickListener) {
        this.listener = purchaseClickListener;
    }

    @Override // com.disney.wdpro.commons.adapter.DelegateAdapter
    public ViewHolder onCreateViewHolder(ViewGroup parent) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        return new ViewHolder(this, parent);
    }

    @Override // com.disney.wdpro.commons.adapter.DelegateAdapter
    public void onBindViewHolder(ViewHolder holder, DashboardPurchaseHeader purchase) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        Intrinsics.checkNotNullParameter(purchase, "purchase");
        holder.bind(purchase);
    }

    /* JADX INFO: compiled from: DashboardPurchaseDelegate.kt */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u000e\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\rR\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u000e"}, d2 = {"Lcom/disney/cruise/disneycruise/adapters/delegates/DashboardPurchaseDelegate$ViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", Message.Thread.PARENT_ATTRIBUTE_NAME, "Landroid/view/ViewGroup;", "<init>", "(Lcom/disney/cruise/disneycruise/adapters/delegates/DashboardPurchaseDelegate;Landroid/view/ViewGroup;)V", "dashboardTitleTextView", "Landroid/widget/TextView;", "dashboardSubtitleTextView", "dashboardDescriptionTextView", Bind.ELEMENT, "", ProductAction.ACTION_PURCHASE, "Lcom/disney/cruise/disneycruise/model/DashboardPurchaseHeader;", "disney-dcl_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public final class ViewHolder extends RecyclerView.ViewHolder {
        private final TextView dashboardDescriptionTextView;
        private final TextView dashboardSubtitleTextView;
        private final TextView dashboardTitleTextView;
        final /* synthetic */ DashboardPurchaseDelegate this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ViewHolder(DashboardPurchaseDelegate dashboardPurchaseDelegate, ViewGroup parent) {
            super(LayoutInflater.from(parent.getContext()).inflate(R$layout.dashboard_purchase_header, parent, false));
            Intrinsics.checkNotNullParameter(parent, "parent");
            this.this$0 = dashboardPurchaseDelegate;
            View viewFindViewById = this.itemView.findViewById(R$id.dashboard_title);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
            this.dashboardTitleTextView = (TextView) viewFindViewById;
            View viewFindViewById2 = this.itemView.findViewById(R$id.dashboard_subtitle);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById2, "findViewById(...)");
            this.dashboardSubtitleTextView = (TextView) viewFindViewById2;
            View viewFindViewById3 = this.itemView.findViewById(R$id.dashboard_description);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById3, "findViewById(...)");
            this.dashboardDescriptionTextView = (TextView) viewFindViewById3;
        }

        public final void bind(final DashboardPurchaseHeader purchase) {
            Intrinsics.checkNotNullParameter(purchase, "purchase");
            this.dashboardTitleTextView.setText(purchase.getText());
            this.dashboardTitleTextView.setContentDescription(purchase.getTextAccessibility());
            this.dashboardSubtitleTextView.setText(purchase.getSubtitle());
            this.dashboardSubtitleTextView.setContentDescription(purchase.getSubTitleAccessibility());
            this.dashboardDescriptionTextView.setText(purchase.getDescriptionText());
            this.dashboardDescriptionTextView.setContentDescription(purchase.getDescriptionTextAccessibility());
            TextView textView = this.dashboardSubtitleTextView;
            final DashboardPurchaseDelegate dashboardPurchaseDelegate = this.this$0;
            textView.setOnClickListener(new View.OnClickListener() { // from class: com.disney.cruise.disneycruise.adapters.delegates.DashboardPurchaseDelegate$ViewHolder$$ExternalSyntheticLambda0
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    DashboardPurchaseDelegate.ViewHolder.bind$lambda$1(purchase, dashboardPurchaseDelegate, view);
                }
            });
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void bind$lambda$1(DashboardPurchaseHeader dashboardPurchaseHeader, DashboardPurchaseDelegate dashboardPurchaseDelegate, View view) {
            PurchaseClickListener purchaseClickListener;
            String ctaLabelAction = dashboardPurchaseHeader.getCtaLabelAction();
            if (ctaLabelAction == null || (purchaseClickListener = dashboardPurchaseDelegate.listener) == null) {
                return;
            }
            purchaseClickListener.onViewAllClicked(ctaLabelAction);
        }
    }
}
