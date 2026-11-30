package com.disney.wdpro.eservices_ui.folio.data.dto;

import com.google.gson.annotations.SerializedName;
import java.util.Collection;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes37.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0006\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u000b\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0097\b\u0018\u00002\u00020\u0001BK\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0005\u0012\u0012\b\u0002\u0010\b\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\n\u0018\u00010\t¢\u0006\u0004\b\u000b\u0010\fJ\b\u0010\u0016\u001a\u00020\u0017H\u0016J\b\u0010\u0018\u001a\u00020\u0017H\u0016J\u000b\u0010\u0019\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0010\u0010\u001a\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0002\u0010\u0010J\u0010\u0010\u001b\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0002\u0010\u0010J\u0010\u0010\u001c\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0002\u0010\u0010J\u0013\u0010\u001d\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\n\u0018\u00010\tHÆ\u0003JR\u0010\u001e\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00052\u0012\b\u0002\u0010\b\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\n\u0018\u00010\tHÆ\u0001¢\u0006\u0002\u0010\u001fJ\u0013\u0010 \u001a\u00020\u00172\b\u0010!\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\"\u001a\u00020#HÖ\u0001J\t\u0010$\u001a\u00020%HÖ\u0001R\u0016\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0018\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0096\u0004¢\u0006\n\n\u0002\u0010\u0011\u001a\u0004\b\u000f\u0010\u0010R\u0018\u0010\u0006\u001a\u0004\u0018\u00010\u0005X\u0096\u0004¢\u0006\n\n\u0002\u0010\u0011\u001a\u0004\b\u0012\u0010\u0010R\u001a\u0010\u0007\u001a\u0004\u0018\u00010\u00058\u0016X\u0097\u0004¢\u0006\n\n\u0002\u0010\u0011\u001a\u0004\b\u0013\u0010\u0010R\u001e\u0010\b\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\n\u0018\u00010\tX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015¨\u0006&"}, d2 = {"Lcom/disney/wdpro/eservices_ui/folio/data/dto/FolioDetails;", "", "generalInfo", "Lcom/disney/wdpro/eservices_ui/folio/data/dto/GeneralInfo;", "totalChargeAmount", "", "totalPaymentAmount", "currentBalance", "transactions", "", "Lcom/disney/wdpro/eservices_ui/folio/data/dto/Transaction;", "<init>", "(Lcom/disney/wdpro/eservices_ui/folio/data/dto/GeneralInfo;Ljava/lang/Double;Ljava/lang/Double;Ljava/lang/Double;Ljava/util/List;)V", "getGeneralInfo", "()Lcom/disney/wdpro/eservices_ui/folio/data/dto/GeneralInfo;", "getTotalChargeAmount", "()Ljava/lang/Double;", "Ljava/lang/Double;", "getTotalPaymentAmount", "getCurrentBalance", "getTransactions", "()Ljava/util/List;", "hasTransactions", "", "hasValidInformation", "component1", "component2", "component3", "component4", "component5", "copy", "(Lcom/disney/wdpro/eservices_ui/folio/data/dto/GeneralInfo;Ljava/lang/Double;Ljava/lang/Double;Ljava/lang/Double;Ljava/util/List;)Lcom/disney/wdpro/eservices_ui/folio/data/dto/FolioDetails;", "equals", "other", "hashCode", "", "toString", "", "resort-folio_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nFolioDetails.kt\nKotlin\n*S Kotlin\n*F\n+ 1 FolioDetails.kt\ncom/disney/wdpro/eservices_ui/folio/data/dto/FolioDetails\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,85:1\n1761#2,3:86\n*S KotlinDebug\n*F\n+ 1 FolioDetails.kt\ncom/disney/wdpro/eservices_ui/folio/data/dto/FolioDetails\n*L\n26#1:86,3\n*E\n"})
public /* data */ class FolioDetails {

    @SerializedName("balanceDueAmount")
    @Nullable
    private final Double currentBalance;

    @Nullable
    private final GeneralInfo generalInfo;

    @Nullable
    private final Double totalChargeAmount;

    @Nullable
    private final Double totalPaymentAmount;

    @Nullable
    private final List<Transaction> transactions;

    public FolioDetails() {
        this(null, null, null, null, null, 31, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ FolioDetails copy$default(FolioDetails folioDetails, GeneralInfo generalInfo, Double d, Double d2, Double d3, List list, int i, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: copy");
        }
        if ((i & 1) != 0) {
            generalInfo = folioDetails.getGeneralInfo();
        }
        if ((i & 2) != 0) {
            d = folioDetails.getTotalChargeAmount();
        }
        if ((i & 4) != 0) {
            d2 = folioDetails.getTotalPaymentAmount();
        }
        if ((i & 8) != 0) {
            d3 = folioDetails.getCurrentBalance();
        }
        if ((i & 16) != 0) {
            list = folioDetails.getTransactions();
        }
        List list2 = list;
        Double d4 = d2;
        return folioDetails.copy(generalInfo, d, d4, d3, list2);
    }

    @Nullable
    public final GeneralInfo component1() {
        return getGeneralInfo();
    }

    @Nullable
    public final Double component2() {
        return getTotalChargeAmount();
    }

    @Nullable
    public final Double component3() {
        return getTotalPaymentAmount();
    }

    @Nullable
    public final Double component4() {
        return getCurrentBalance();
    }

    @Nullable
    public final List<Transaction> component5() {
        return getTransactions();
    }

    @NotNull
    public final FolioDetails copy(@Nullable GeneralInfo generalInfo, @Nullable Double totalChargeAmount, @Nullable Double totalPaymentAmount, @Nullable Double currentBalance, @Nullable List<? extends Transaction> transactions) {
        return new FolioDetails(generalInfo, totalChargeAmount, totalPaymentAmount, currentBalance, transactions);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof FolioDetails)) {
            return false;
        }
        FolioDetails folioDetails = (FolioDetails) other;
        return Intrinsics.areEqual(getGeneralInfo(), folioDetails.getGeneralInfo()) && Intrinsics.areEqual(getTotalChargeAmount(), folioDetails.getTotalChargeAmount()) && Intrinsics.areEqual(getTotalPaymentAmount(), folioDetails.getTotalPaymentAmount()) && Intrinsics.areEqual(getCurrentBalance(), folioDetails.getCurrentBalance()) && Intrinsics.areEqual(getTransactions(), folioDetails.getTransactions());
    }

    @Nullable
    public Double getCurrentBalance() {
        return this.currentBalance;
    }

    @Nullable
    public GeneralInfo getGeneralInfo() {
        return this.generalInfo;
    }

    @Nullable
    public Double getTotalChargeAmount() {
        return this.totalChargeAmount;
    }

    @Nullable
    public Double getTotalPaymentAmount() {
        return this.totalPaymentAmount;
    }

    @Nullable
    public List<Transaction> getTransactions() {
        return this.transactions;
    }

    public boolean hasTransactions() {
        List<Transaction> transactions = getTransactions();
        return !(transactions == null || transactions.isEmpty());
    }

    public boolean hasValidInformation() {
        List<Transaction> transactions = getTransactions();
        if (transactions == null) {
            return true;
        }
        List<Transaction> list = transactions;
        boolean z = false;
        if (!(list instanceof Collection) || !list.isEmpty()) {
            for (Transaction transaction : list) {
                if (transaction == null || transaction.getFulfillmentDate() == null || (!transaction.isDescriptionValid() && !transaction.isAccountingCenterNameValid())) {
                    z = true;
                    break;
                }
            }
        }
        return !z;
    }

    public int hashCode() {
        return ((((((((getGeneralInfo() == null ? 0 : getGeneralInfo().hashCode()) * 31) + (getTotalChargeAmount() == null ? 0 : getTotalChargeAmount().hashCode())) * 31) + (getTotalPaymentAmount() == null ? 0 : getTotalPaymentAmount().hashCode())) * 31) + (getCurrentBalance() == null ? 0 : getCurrentBalance().hashCode())) * 31) + (getTransactions() != null ? getTransactions().hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "FolioDetails(generalInfo=" + getGeneralInfo() + ", totalChargeAmount=" + getTotalChargeAmount() + ", totalPaymentAmount=" + getTotalPaymentAmount() + ", currentBalance=" + getCurrentBalance() + ", transactions=" + getTransactions() + ")";
    }

    /* JADX WARN: Multi-variable type inference failed */
    public FolioDetails(@Nullable GeneralInfo generalInfo, @Nullable Double d, @Nullable Double d2, @Nullable Double d3, @Nullable List<? extends Transaction> list) {
        this.generalInfo = generalInfo;
        this.totalChargeAmount = d;
        this.totalPaymentAmount = d2;
        this.currentBalance = d3;
        this.transactions = list;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ FolioDetails(GeneralInfo generalInfo, Double d, Double d2, Double d3, List list, int i, DefaultConstructorMarker defaultConstructorMarker) {
        Double dValueOf = Double.valueOf(0.0d);
        this((i & 1) != 0 ? null : generalInfo, (i & 2) != 0 ? dValueOf : d, (i & 4) != 0 ? dValueOf : d2, (i & 8) != 0 ? dValueOf : d3, (i & 16) != 0 ? null : list);
    }
}
