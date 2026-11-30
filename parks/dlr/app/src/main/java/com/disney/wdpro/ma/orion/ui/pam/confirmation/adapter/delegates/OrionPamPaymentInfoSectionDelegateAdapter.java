package com.disney.wdpro.ma.orion.ui.pam.confirmation.adapter.delegates;

import android.content.res.Resources;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.commons.adapter.c;
import com.disney.wdpro.commons.adapter.g;
import com.disney.wdpro.ma.orion.ui.R;
import com.disney.wdpro.ma.orion.ui.databinding.OrionPamPaymentInfoSectionBinding;
import com.disney.wdpro.ma.orion.ui.pam.confirmation.views.OrionPamPaymentInfoDetailsView;
import com.disney.wdpro.ma.support.core.common.ViewMargins;
import com.disney.wdpro.ma.support.core.extensions.ResourcesExtensionsKt;
import com.disney.wdpro.ma.support.list_ui.adapter.model.MADiffUtilAdapterItem;
import java.util.List;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0006\b\u0007\u0018\u0000 \u000f2\u0012\u0012\b\u0012\u00060\u0002R\u00020\u0000\u0012\u0004\u0012\u00020\u00030\u0001:\u0003\u0010\u0011\u000fB\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u001b\u0010\b\u001a\u00060\u0002R\u00020\u00002\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\b\u0010\tJ#\u0010\r\u001a\u00020\f2\n\u0010\n\u001a\u00060\u0002R\u00020\u00002\u0006\u0010\u000b\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\r\u0010\u000e¨\u0006\u0012"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/pam/confirmation/adapter/delegates/OrionPamPaymentInfoSectionDelegateAdapter;", "Lcom/disney/wdpro/commons/adapter/c;", "Lcom/disney/wdpro/ma/orion/ui/pam/confirmation/adapter/delegates/OrionPamPaymentInfoSectionDelegateAdapter$PaymentInfoSectionViewHolder;", "Lcom/disney/wdpro/ma/orion/ui/pam/confirmation/adapter/delegates/OrionPamPaymentInfoSectionDelegateAdapter$PaymentInfoSectionViewType;", "<init>", "()V", "Landroid/view/ViewGroup;", "parent", "onCreateViewHolder", "(Landroid/view/ViewGroup;)Lcom/disney/wdpro/ma/orion/ui/pam/confirmation/adapter/delegates/OrionPamPaymentInfoSectionDelegateAdapter$PaymentInfoSectionViewHolder;", "holder", "item", "", "onBindViewHolder", "(Lcom/disney/wdpro/ma/orion/ui/pam/confirmation/adapter/delegates/OrionPamPaymentInfoSectionDelegateAdapter$PaymentInfoSectionViewHolder;Lcom/disney/wdpro/ma/orion/ui/pam/confirmation/adapter/delegates/OrionPamPaymentInfoSectionDelegateAdapter$PaymentInfoSectionViewType;)V", "Companion", "PaymentInfoSectionViewHolder", "PaymentInfoSectionViewType", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class OrionPamPaymentInfoSectionDelegateAdapter implements c<PaymentInfoSectionViewHolder, PaymentInfoSectionViewType> {
    public static final int $stable = 0;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);
    private static final int VIEW_TYPE = R.id.orion_payment_info_section_view_type;

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/pam/confirmation/adapter/delegates/OrionPamPaymentInfoSectionDelegateAdapter$Companion;", "", "<init>", "()V", "VIEW_TYPE", "", "getVIEW_TYPE", "()I", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final int getVIEW_TYPE() {
            return OrionPamPaymentInfoSectionDelegateAdapter.VIEW_TYPE;
        }

        private Companion() {
        }
    }

    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0015\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\nR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u000b\u001a\u0004\b\f\u0010\rR\u0014\u0010\u000f\u001a\u00020\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010¨\u0006\u0011"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/pam/confirmation/adapter/delegates/OrionPamPaymentInfoSectionDelegateAdapter$PaymentInfoSectionViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$g0;", "Lcom/disney/wdpro/ma/orion/ui/databinding/OrionPamPaymentInfoSectionBinding;", "binding", "<init>", "(Lcom/disney/wdpro/ma/orion/ui/pam/confirmation/adapter/delegates/OrionPamPaymentInfoSectionDelegateAdapter;Lcom/disney/wdpro/ma/orion/ui/databinding/OrionPamPaymentInfoSectionBinding;)V", "Lcom/disney/wdpro/ma/orion/ui/pam/confirmation/adapter/delegates/OrionPamPaymentInfoSectionDelegateAdapter$PaymentInfoSectionViewType;", "item", "", "bind", "(Lcom/disney/wdpro/ma/orion/ui/pam/confirmation/adapter/delegates/OrionPamPaymentInfoSectionDelegateAdapter$PaymentInfoSectionViewType;)V", "Lcom/disney/wdpro/ma/orion/ui/databinding/OrionPamPaymentInfoSectionBinding;", "getBinding", "()Lcom/disney/wdpro/ma/orion/ui/databinding/OrionPamPaymentInfoSectionBinding;", "Lcom/disney/wdpro/ma/orion/ui/pam/confirmation/views/OrionPamPaymentInfoDetailsView;", "detailsView", "Lcom/disney/wdpro/ma/orion/ui/pam/confirmation/views/OrionPamPaymentInfoDetailsView;", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public final class PaymentInfoSectionViewHolder extends RecyclerView.g0 {

        @NotNull
        private final OrionPamPaymentInfoSectionBinding binding;

        @NotNull
        private final OrionPamPaymentInfoDetailsView detailsView;
        final /* synthetic */ OrionPamPaymentInfoSectionDelegateAdapter this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public PaymentInfoSectionViewHolder(@NotNull OrionPamPaymentInfoSectionDelegateAdapter orionPamPaymentInfoSectionDelegateAdapter, OrionPamPaymentInfoSectionBinding orionPamPaymentInfoSectionBinding) {
            super(orionPamPaymentInfoSectionBinding.getRoot());
            Intrinsics.checkNotNullParameter(orionPamPaymentInfoSectionBinding, "binding");
            this.this$0 = orionPamPaymentInfoSectionDelegateAdapter;
            this.binding = orionPamPaymentInfoSectionBinding;
            OrionPamPaymentInfoDetailsView orionPamPaymentInfoDetailsView = orionPamPaymentInfoSectionBinding.paymentInfoDetailsView;
            Intrinsics.checkNotNullExpressionValue(orionPamPaymentInfoDetailsView, "paymentInfoDetailsView");
            this.detailsView = orionPamPaymentInfoDetailsView;
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
        public final void bind(@NotNull PaymentInfoSectionViewType item) throws NoWhenBranchMatchedException {
            Intrinsics.checkNotNullParameter(item, "item");
            ViewGroup.MarginLayoutParams marginLayoutParams = new ViewGroup.MarginLayoutParams(-1, -2);
            Resources resources = ((RecyclerView.g0) this).itemView.getResources();
            ViewMargins viewMargins = item.getViewMargins();
            if (viewMargins != null) {
                Intrinsics.checkNotNull(resources);
                marginLayoutParams.setMargins(ResourcesExtensionsKt.px(resources, viewMargins.getLeftMargin()), ResourcesExtensionsKt.px(resources, viewMargins.getTopMargin()), ResourcesExtensionsKt.px(resources, viewMargins.getRightMargin()), ResourcesExtensionsKt.px(resources, viewMargins.getBottomMargin()));
            }
            ((RecyclerView.g0) this).itemView.setLayoutParams(marginLayoutParams);
            this.detailsView.setUpView(item.getPriceDetails(), item.getTransactionDetails());
        }

        @NotNull
        public final OrionPamPaymentInfoSectionBinding getBinding() {
            return this.binding;
        }
    }

    public /* bridge */ /* synthetic */ void onBindViewHolder(RecyclerView.g0 g0Var, g gVar, List list) {
        super.onBindViewHolder(g0Var, gVar, list);
    }

    @NotNull
    public PaymentInfoSectionViewHolder onCreateViewHolder(@NotNull ViewGroup parent) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        OrionPamPaymentInfoSectionBinding orionPamPaymentInfoSectionBindingInflate = OrionPamPaymentInfoSectionBinding.inflate(LayoutInflater.from(parent.getContext()), parent, false);
        Intrinsics.checkNotNullExpressionValue(orionPamPaymentInfoSectionBindingInflate, "inflate(...)");
        return new PaymentInfoSectionViewHolder(this, orionPamPaymentInfoSectionBindingInflate);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public void onBindViewHolder(@NotNull PaymentInfoSectionViewHolder holder, @NotNull PaymentInfoSectionViewType item) throws NoWhenBranchMatchedException {
        Intrinsics.checkNotNullParameter(holder, "holder");
        Intrinsics.checkNotNullParameter(item, "item");
        holder.bind(item);
    }

    @Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B#\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u0001H\u0016J\b\u0010\u0013\u001a\u00020\u0014H\u0016J\u0010\u0010\u0015\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u0001H\u0016J\t\u0010\u0016\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0017\u001a\u00020\u0005HÆ\u0003J\u000b\u0010\u0018\u001a\u0004\u0018\u00010\u0007HÆ\u0003J)\u0010\u0019\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÆ\u0001J\u0013\u0010\u001a\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u001bHÖ\u0003J\t\u0010\u001c\u001a\u00020\u0014HÖ\u0001J\t\u0010\u001d\u001a\u00020\u001eHÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u001f"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/pam/confirmation/adapter/delegates/OrionPamPaymentInfoSectionDelegateAdapter$PaymentInfoSectionViewType;", "Lcom/disney/wdpro/ma/support/list_ui/adapter/model/MADiffUtilAdapterItem;", "priceDetails", "Lcom/disney/wdpro/ma/orion/ui/pam/confirmation/views/OrionPamPaymentInfoDetailsView$PricePaidDetails;", "transactionDetails", "Lcom/disney/wdpro/ma/orion/ui/pam/confirmation/views/OrionPamPaymentInfoDetailsView$PaymentTransactionDetails;", "viewMargins", "Lcom/disney/wdpro/ma/support/core/common/ViewMargins;", "<init>", "(Lcom/disney/wdpro/ma/orion/ui/pam/confirmation/views/OrionPamPaymentInfoDetailsView$PricePaidDetails;Lcom/disney/wdpro/ma/orion/ui/pam/confirmation/views/OrionPamPaymentInfoDetailsView$PaymentTransactionDetails;Lcom/disney/wdpro/ma/support/core/common/ViewMargins;)V", "getPriceDetails", "()Lcom/disney/wdpro/ma/orion/ui/pam/confirmation/views/OrionPamPaymentInfoDetailsView$PricePaidDetails;", "getTransactionDetails", "()Lcom/disney/wdpro/ma/orion/ui/pam/confirmation/views/OrionPamPaymentInfoDetailsView$PaymentTransactionDetails;", "getViewMargins", "()Lcom/disney/wdpro/ma/support/core/common/ViewMargins;", "compareContentTo", "", "other", "getViewType", "", "isTheSameAs", "component1", "component2", "component3", "copy", "equals", "", "hashCode", "toString", "", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class PaymentInfoSectionViewType implements MADiffUtilAdapterItem {
        public static final int $stable = 8;

        @NotNull
        private final OrionPamPaymentInfoDetailsView.PricePaidDetails priceDetails;

        @NotNull
        private final OrionPamPaymentInfoDetailsView.PaymentTransactionDetails transactionDetails;

        @Nullable
        private final ViewMargins viewMargins;

        public PaymentInfoSectionViewType(@NotNull OrionPamPaymentInfoDetailsView.PricePaidDetails pricePaidDetails, @NotNull OrionPamPaymentInfoDetailsView.PaymentTransactionDetails paymentTransactionDetails, @Nullable ViewMargins viewMargins) {
            Intrinsics.checkNotNullParameter(pricePaidDetails, "priceDetails");
            Intrinsics.checkNotNullParameter(paymentTransactionDetails, "transactionDetails");
            this.priceDetails = pricePaidDetails;
            this.transactionDetails = paymentTransactionDetails;
            this.viewMargins = viewMargins;
        }

        public static /* synthetic */ PaymentInfoSectionViewType copy$default(PaymentInfoSectionViewType paymentInfoSectionViewType, OrionPamPaymentInfoDetailsView.PricePaidDetails pricePaidDetails, OrionPamPaymentInfoDetailsView.PaymentTransactionDetails paymentTransactionDetails, ViewMargins viewMargins, int i, Object obj) {
            if ((i & 1) != 0) {
                pricePaidDetails = paymentInfoSectionViewType.priceDetails;
            }
            if ((i & 2) != 0) {
                paymentTransactionDetails = paymentInfoSectionViewType.transactionDetails;
            }
            if ((i & 4) != 0) {
                viewMargins = paymentInfoSectionViewType.viewMargins;
            }
            return paymentInfoSectionViewType.copy(pricePaidDetails, paymentTransactionDetails, viewMargins);
        }

        public boolean compareContentTo(@NotNull MADiffUtilAdapterItem other) {
            Intrinsics.checkNotNullParameter(other, "other");
            return Intrinsics.areEqual(this, other);
        }

        @NotNull
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final OrionPamPaymentInfoDetailsView.PricePaidDetails getPriceDetails() {
            return this.priceDetails;
        }

        @NotNull
        /* JADX INFO: renamed from: component2, reason: from getter */
        public final OrionPamPaymentInfoDetailsView.PaymentTransactionDetails getTransactionDetails() {
            return this.transactionDetails;
        }

        @Nullable
        /* JADX INFO: renamed from: component3, reason: from getter */
        public final ViewMargins getViewMargins() {
            return this.viewMargins;
        }

        @NotNull
        public final PaymentInfoSectionViewType copy(@NotNull OrionPamPaymentInfoDetailsView.PricePaidDetails priceDetails, @NotNull OrionPamPaymentInfoDetailsView.PaymentTransactionDetails transactionDetails, @Nullable ViewMargins viewMargins) {
            Intrinsics.checkNotNullParameter(priceDetails, "priceDetails");
            Intrinsics.checkNotNullParameter(transactionDetails, "transactionDetails");
            return new PaymentInfoSectionViewType(priceDetails, transactionDetails, viewMargins);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof PaymentInfoSectionViewType)) {
                return false;
            }
            PaymentInfoSectionViewType paymentInfoSectionViewType = (PaymentInfoSectionViewType) other;
            return Intrinsics.areEqual(this.priceDetails, paymentInfoSectionViewType.priceDetails) && Intrinsics.areEqual(this.transactionDetails, paymentInfoSectionViewType.transactionDetails) && Intrinsics.areEqual(this.viewMargins, paymentInfoSectionViewType.viewMargins);
        }

        @NotNull
        public final OrionPamPaymentInfoDetailsView.PricePaidDetails getPriceDetails() {
            return this.priceDetails;
        }

        @NotNull
        public final OrionPamPaymentInfoDetailsView.PaymentTransactionDetails getTransactionDetails() {
            return this.transactionDetails;
        }

        @Nullable
        public final ViewMargins getViewMargins() {
            return this.viewMargins;
        }

        public int getViewType() {
            return OrionPamPaymentInfoSectionDelegateAdapter.INSTANCE.getVIEW_TYPE();
        }

        public int hashCode() {
            int iHashCode = ((this.priceDetails.hashCode() * 31) + this.transactionDetails.hashCode()) * 31;
            ViewMargins viewMargins = this.viewMargins;
            return iHashCode + (viewMargins == null ? 0 : viewMargins.hashCode());
        }

        public boolean isTheSameAs(@NotNull MADiffUtilAdapterItem other) {
            Intrinsics.checkNotNullParameter(other, "other");
            if (!(other instanceof PaymentInfoSectionViewType)) {
                return false;
            }
            PaymentInfoSectionViewType paymentInfoSectionViewType = (PaymentInfoSectionViewType) other;
            return Intrinsics.areEqual(this.priceDetails, paymentInfoSectionViewType.priceDetails) && Intrinsics.areEqual(this.transactionDetails, paymentInfoSectionViewType.transactionDetails);
        }

        @NotNull
        public String toString() {
            return "PaymentInfoSectionViewType(priceDetails=" + this.priceDetails + ", transactionDetails=" + this.transactionDetails + ", viewMargins=" + this.viewMargins + ")";
        }

        public /* synthetic */ PaymentInfoSectionViewType(OrionPamPaymentInfoDetailsView.PricePaidDetails pricePaidDetails, OrionPamPaymentInfoDetailsView.PaymentTransactionDetails paymentTransactionDetails, ViewMargins viewMargins, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this(pricePaidDetails, paymentTransactionDetails, (i & 4) != 0 ? null : viewMargins);
        }
    }
}
