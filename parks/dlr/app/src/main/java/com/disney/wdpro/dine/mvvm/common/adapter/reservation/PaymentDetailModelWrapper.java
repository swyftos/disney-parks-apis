package com.disney.wdpro.dine.mvvm.common.adapter.reservation;

import com.disney.wdpro.dine.mvvm.common.adapter.HeaderWithDescriptionModel;
import com.disney.wdpro.dine.mvvm.common.adapter.ReceiptEntryModel;
import com.disney.wdpro.dine.mvvm.common.adapter.TotalPaymentModel;
import com.disney.wdpro.dine.mvvm.common.adapter.VisaLabelModel;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0015\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001BO\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u000e\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005\u0012\u000e\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005\u0012\b\u0010\b\u001a\u0004\u0018\u00010\t\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u000b\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\r¢\u0006\u0004\b\u000e\u0010\u000fJ\t\u0010\u001b\u001a\u00020\u0003HÆ\u0003J\u0011\u0010\u001c\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005HÆ\u0003J\u0011\u0010\u001d\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\u001e\u001a\u0004\u0018\u00010\tHÆ\u0003J\u000b\u0010\u001f\u001a\u0004\u0018\u00010\u000bHÆ\u0003J\u000b\u0010 \u001a\u0004\u0018\u00010\rHÆ\u0003J[\u0010!\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u0010\b\u0002\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u00052\u0010\b\u0002\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u00052\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u000b2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\rHÆ\u0001J\u0013\u0010\"\u001a\u00020#2\b\u0010$\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010%\u001a\u00020&HÖ\u0001J\t\u0010'\u001a\u00020(HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0019\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0019\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0013R\u0013\u0010\b\u001a\u0004\u0018\u00010\t¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u0013\u0010\n\u001a\u0004\u0018\u00010\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018R\u0013\u0010\f\u001a\u0004\u0018\u00010\r¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u001a¨\u0006)"}, d2 = {"Lcom/disney/wdpro/dine/mvvm/common/adapter/reservation/PaymentDetailModelWrapper;", "", "headerWithDescriptionModel", "Lcom/disney/wdpro/dine/mvvm/common/adapter/HeaderWithDescriptionModel;", "purchaseEntryModels", "", "Lcom/disney/wdpro/dine/mvvm/common/adapter/ReceiptEntryModel;", "calculationEntryModels", "creditCardRecyclerModel", "Lcom/disney/wdpro/dine/mvvm/common/adapter/reservation/CreditCardRecyclerModel;", "totalPaymentModel", "Lcom/disney/wdpro/dine/mvvm/common/adapter/TotalPaymentModel;", "visaLabelModel", "Lcom/disney/wdpro/dine/mvvm/common/adapter/VisaLabelModel;", "<init>", "(Lcom/disney/wdpro/dine/mvvm/common/adapter/HeaderWithDescriptionModel;Ljava/util/List;Ljava/util/List;Lcom/disney/wdpro/dine/mvvm/common/adapter/reservation/CreditCardRecyclerModel;Lcom/disney/wdpro/dine/mvvm/common/adapter/TotalPaymentModel;Lcom/disney/wdpro/dine/mvvm/common/adapter/VisaLabelModel;)V", "getHeaderWithDescriptionModel", "()Lcom/disney/wdpro/dine/mvvm/common/adapter/HeaderWithDescriptionModel;", "getPurchaseEntryModels", "()Ljava/util/List;", "getCalculationEntryModels", "getCreditCardRecyclerModel", "()Lcom/disney/wdpro/dine/mvvm/common/adapter/reservation/CreditCardRecyclerModel;", "getTotalPaymentModel", "()Lcom/disney/wdpro/dine/mvvm/common/adapter/TotalPaymentModel;", "getVisaLabelModel", "()Lcom/disney/wdpro/dine/mvvm/common/adapter/VisaLabelModel;", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "equals", "", "other", "hashCode", "", "toString", "", "dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class PaymentDetailModelWrapper {

    @Nullable
    private final List<ReceiptEntryModel> calculationEntryModels;

    @Nullable
    private final CreditCardRecyclerModel creditCardRecyclerModel;

    @NotNull
    private final HeaderWithDescriptionModel headerWithDescriptionModel;

    @Nullable
    private final List<ReceiptEntryModel> purchaseEntryModels;

    @Nullable
    private final TotalPaymentModel totalPaymentModel;

    @Nullable
    private final VisaLabelModel visaLabelModel;

    public PaymentDetailModelWrapper(@NotNull HeaderWithDescriptionModel headerWithDescriptionModel, @Nullable List<ReceiptEntryModel> list, @Nullable List<ReceiptEntryModel> list2, @Nullable CreditCardRecyclerModel creditCardRecyclerModel, @Nullable TotalPaymentModel totalPaymentModel, @Nullable VisaLabelModel visaLabelModel) {
        Intrinsics.checkNotNullParameter(headerWithDescriptionModel, "headerWithDescriptionModel");
        this.headerWithDescriptionModel = headerWithDescriptionModel;
        this.purchaseEntryModels = list;
        this.calculationEntryModels = list2;
        this.creditCardRecyclerModel = creditCardRecyclerModel;
        this.totalPaymentModel = totalPaymentModel;
        this.visaLabelModel = visaLabelModel;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ PaymentDetailModelWrapper copy$default(PaymentDetailModelWrapper paymentDetailModelWrapper, HeaderWithDescriptionModel headerWithDescriptionModel, List list, List list2, CreditCardRecyclerModel creditCardRecyclerModel, TotalPaymentModel totalPaymentModel, VisaLabelModel visaLabelModel, int i, Object obj) {
        if ((i & 1) != 0) {
            headerWithDescriptionModel = paymentDetailModelWrapper.headerWithDescriptionModel;
        }
        if ((i & 2) != 0) {
            list = paymentDetailModelWrapper.purchaseEntryModels;
        }
        if ((i & 4) != 0) {
            list2 = paymentDetailModelWrapper.calculationEntryModels;
        }
        if ((i & 8) != 0) {
            creditCardRecyclerModel = paymentDetailModelWrapper.creditCardRecyclerModel;
        }
        if ((i & 16) != 0) {
            totalPaymentModel = paymentDetailModelWrapper.totalPaymentModel;
        }
        if ((i & 32) != 0) {
            visaLabelModel = paymentDetailModelWrapper.visaLabelModel;
        }
        TotalPaymentModel totalPaymentModel2 = totalPaymentModel;
        VisaLabelModel visaLabelModel2 = visaLabelModel;
        return paymentDetailModelWrapper.copy(headerWithDescriptionModel, list, list2, creditCardRecyclerModel, totalPaymentModel2, visaLabelModel2);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final HeaderWithDescriptionModel getHeaderWithDescriptionModel() {
        return this.headerWithDescriptionModel;
    }

    @Nullable
    public final List<ReceiptEntryModel> component2() {
        return this.purchaseEntryModels;
    }

    @Nullable
    public final List<ReceiptEntryModel> component3() {
        return this.calculationEntryModels;
    }

    @Nullable
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final CreditCardRecyclerModel getCreditCardRecyclerModel() {
        return this.creditCardRecyclerModel;
    }

    @Nullable
    /* JADX INFO: renamed from: component5, reason: from getter */
    public final TotalPaymentModel getTotalPaymentModel() {
        return this.totalPaymentModel;
    }

    @Nullable
    /* JADX INFO: renamed from: component6, reason: from getter */
    public final VisaLabelModel getVisaLabelModel() {
        return this.visaLabelModel;
    }

    @NotNull
    public final PaymentDetailModelWrapper copy(@NotNull HeaderWithDescriptionModel headerWithDescriptionModel, @Nullable List<ReceiptEntryModel> purchaseEntryModels, @Nullable List<ReceiptEntryModel> calculationEntryModels, @Nullable CreditCardRecyclerModel creditCardRecyclerModel, @Nullable TotalPaymentModel totalPaymentModel, @Nullable VisaLabelModel visaLabelModel) {
        Intrinsics.checkNotNullParameter(headerWithDescriptionModel, "headerWithDescriptionModel");
        return new PaymentDetailModelWrapper(headerWithDescriptionModel, purchaseEntryModels, calculationEntryModels, creditCardRecyclerModel, totalPaymentModel, visaLabelModel);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PaymentDetailModelWrapper)) {
            return false;
        }
        PaymentDetailModelWrapper paymentDetailModelWrapper = (PaymentDetailModelWrapper) other;
        return Intrinsics.areEqual(this.headerWithDescriptionModel, paymentDetailModelWrapper.headerWithDescriptionModel) && Intrinsics.areEqual(this.purchaseEntryModels, paymentDetailModelWrapper.purchaseEntryModels) && Intrinsics.areEqual(this.calculationEntryModels, paymentDetailModelWrapper.calculationEntryModels) && Intrinsics.areEqual(this.creditCardRecyclerModel, paymentDetailModelWrapper.creditCardRecyclerModel) && Intrinsics.areEqual(this.totalPaymentModel, paymentDetailModelWrapper.totalPaymentModel) && Intrinsics.areEqual(this.visaLabelModel, paymentDetailModelWrapper.visaLabelModel);
    }

    @Nullable
    public final List<ReceiptEntryModel> getCalculationEntryModels() {
        return this.calculationEntryModels;
    }

    @Nullable
    public final CreditCardRecyclerModel getCreditCardRecyclerModel() {
        return this.creditCardRecyclerModel;
    }

    @NotNull
    public final HeaderWithDescriptionModel getHeaderWithDescriptionModel() {
        return this.headerWithDescriptionModel;
    }

    @Nullable
    public final List<ReceiptEntryModel> getPurchaseEntryModels() {
        return this.purchaseEntryModels;
    }

    @Nullable
    public final TotalPaymentModel getTotalPaymentModel() {
        return this.totalPaymentModel;
    }

    @Nullable
    public final VisaLabelModel getVisaLabelModel() {
        return this.visaLabelModel;
    }

    public int hashCode() {
        int iHashCode = this.headerWithDescriptionModel.hashCode() * 31;
        List<ReceiptEntryModel> list = this.purchaseEntryModels;
        int iHashCode2 = (iHashCode + (list == null ? 0 : list.hashCode())) * 31;
        List<ReceiptEntryModel> list2 = this.calculationEntryModels;
        int iHashCode3 = (iHashCode2 + (list2 == null ? 0 : list2.hashCode())) * 31;
        CreditCardRecyclerModel creditCardRecyclerModel = this.creditCardRecyclerModel;
        int iHashCode4 = (iHashCode3 + (creditCardRecyclerModel == null ? 0 : creditCardRecyclerModel.hashCode())) * 31;
        TotalPaymentModel totalPaymentModel = this.totalPaymentModel;
        int iHashCode5 = (iHashCode4 + (totalPaymentModel == null ? 0 : totalPaymentModel.hashCode())) * 31;
        VisaLabelModel visaLabelModel = this.visaLabelModel;
        return iHashCode5 + (visaLabelModel != null ? visaLabelModel.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "PaymentDetailModelWrapper(headerWithDescriptionModel=" + this.headerWithDescriptionModel + ", purchaseEntryModels=" + this.purchaseEntryModels + ", calculationEntryModels=" + this.calculationEntryModels + ", creditCardRecyclerModel=" + this.creditCardRecyclerModel + ", totalPaymentModel=" + this.totalPaymentModel + ", visaLabelModel=" + this.visaLabelModel + ")";
    }

    public /* synthetic */ PaymentDetailModelWrapper(HeaderWithDescriptionModel headerWithDescriptionModel, List list, List list2, CreditCardRecyclerModel creditCardRecyclerModel, TotalPaymentModel totalPaymentModel, VisaLabelModel visaLabelModel, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(headerWithDescriptionModel, list, list2, creditCardRecyclerModel, totalPaymentModel, (i & 32) != 0 ? null : visaLabelModel);
    }
}
