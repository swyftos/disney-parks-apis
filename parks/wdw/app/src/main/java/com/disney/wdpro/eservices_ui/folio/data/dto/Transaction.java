package com.disney.wdpro.eservices_ui.folio.data.dto;

import com.disney.wdpro.eservices_ui.key.utils.KeyNewRelicUtils;
import java.util.Date;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes37.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u000f\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0006\n\u0002\b\u0011\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u000b\n\u0002\u0010\u0000\n\u0002\b\u0004\b\u0097\b\u0018\u0000 -2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001-BW\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\f\u0010\rJ\u0011\u0010\u001d\u001a\u00020\u001e2\u0006\u0010\u001f\u001a\u00020\u0000H\u0096\u0002J\u000b\u0010 \u001a\u0004\u0018\u00010\u0003HÂ\u0003J\u000b\u0010!\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u0010\u0010\"\u001a\u0004\u0018\u00010\u0007HÆ\u0003¢\u0006\u0002\u0010\u0011J\u000b\u0010#\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010$\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010%\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010&\u001a\u0004\u0018\u00010\u0003HÆ\u0003Jb\u0010'\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u0003HÆ\u0001¢\u0006\u0002\u0010(J\u0013\u0010)\u001a\u00020\u00192\b\u0010\u001f\u001a\u0004\u0018\u00010*HÖ\u0003J\t\u0010+\u001a\u00020\u001eHÖ\u0001J\t\u0010,\u001a\u00020\u0003HÖ\u0001R\u0010\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0092\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0018\u0010\u0006\u001a\u0004\u0018\u00010\u0007X\u0096\u0004¢\u0006\n\n\u0002\u0010\u0012\u001a\u0004\b\u0010\u0010\u0011R\u0016\u0010\b\u001a\u0004\u0018\u00010\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0016\u0010\t\u001a\u0004\u0018\u00010\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0014R\u0016\u0010\n\u001a\u0004\u0018\u00010\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0014R\u0016\u0010\u000b\u001a\u0004\u0018\u00010\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0014R\u0014\u0010\u0018\u001a\u00020\u00198VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0018\u0010\u001aR\u0014\u0010\u001b\u001a\u00020\u00198VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u001b\u0010\u001aR\u0014\u0010\u001c\u001a\u00020\u00198VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u001c\u0010\u001a¨\u0006."}, d2 = {"Lcom/disney/wdpro/eservices_ui/folio/data/dto/Transaction;", "", "transactionType", "", "fulfillmentDate", "Ljava/util/Date;", "amount", "", "description", "transactionBy", "accountingCenterName", KeyNewRelicUtils.DK_ROOM_NUMBER_KEY, "<init>", "(Ljava/lang/String;Ljava/util/Date;Ljava/lang/Double;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getFulfillmentDate", "()Ljava/util/Date;", "getAmount", "()Ljava/lang/Double;", "Ljava/lang/Double;", "getDescription", "()Ljava/lang/String;", "getTransactionBy", "getAccountingCenterName", "getRoomNumber", "isChargeTransaction", "", "()Z", "isDescriptionValid", "isAccountingCenterNameValid", "compareTo", "", "other", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "copy", "(Ljava/lang/String;Ljava/util/Date;Ljava/lang/Double;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lcom/disney/wdpro/eservices_ui/folio/data/dto/Transaction;", "equals", "", "hashCode", "toString", "Companion", "resort-folio_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nFolioDetails.kt\nKotlin\n*S Kotlin\n*F\n+ 1 FolioDetails.kt\ncom/disney/wdpro/eservices_ui/folio/data/dto/Transaction\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,85:1\n1#2:86\n*E\n"})
public /* data */ class Transaction implements Comparable<Transaction> {

    @NotNull
    public static final String TRANSACTION_CHARGE_TYPE_STRING = "charge";

    @Nullable
    private final String accountingCenterName;

    @Nullable
    private final Double amount;

    @Nullable
    private final String description;

    @Nullable
    private final Date fulfillmentDate;

    @Nullable
    private final String roomNumber;

    @Nullable
    private final String transactionBy;

    @Nullable
    private final String transactionType;

    public Transaction(@Nullable String str, @Nullable Date date, @Nullable Double d, @Nullable String str2, @Nullable String str3, @Nullable String str4, @Nullable String str5) {
        this.transactionType = str;
        this.fulfillmentDate = date;
        this.amount = d;
        this.description = str2;
        this.transactionBy = str3;
        this.accountingCenterName = str4;
        this.roomNumber = str5;
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    private final String getTransactionType() {
        return this.transactionType;
    }

    public static /* synthetic */ Transaction copy$default(Transaction transaction, String str, Date date, Double d, String str2, String str3, String str4, String str5, int i, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: copy");
        }
        if ((i & 1) != 0) {
            str = transaction.transactionType;
        }
        if ((i & 2) != 0) {
            date = transaction.getFulfillmentDate();
        }
        if ((i & 4) != 0) {
            d = transaction.getAmount();
        }
        if ((i & 8) != 0) {
            str2 = transaction.getDescription();
        }
        if ((i & 16) != 0) {
            str3 = transaction.getTransactionBy();
        }
        if ((i & 32) != 0) {
            str4 = transaction.getAccountingCenterName();
        }
        if ((i & 64) != 0) {
            str5 = transaction.getRoomNumber();
        }
        String str6 = str4;
        String str7 = str5;
        String str8 = str3;
        Double d2 = d;
        return transaction.copy(str, date, d2, str2, str8, str6, str7);
    }

    @Nullable
    public final Date component2() {
        return getFulfillmentDate();
    }

    @Nullable
    public final Double component3() {
        return getAmount();
    }

    @Nullable
    public final String component4() {
        return getDescription();
    }

    @Nullable
    public final String component5() {
        return getTransactionBy();
    }

    @Nullable
    public final String component6() {
        return getAccountingCenterName();
    }

    @Nullable
    public final String component7() {
        return getRoomNumber();
    }

    @NotNull
    public final Transaction copy(@Nullable String transactionType, @Nullable Date fulfillmentDate, @Nullable Double amount, @Nullable String description, @Nullable String transactionBy, @Nullable String accountingCenterName, @Nullable String roomNumber) {
        return new Transaction(transactionType, fulfillmentDate, amount, description, transactionBy, accountingCenterName, roomNumber);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof Transaction)) {
            return false;
        }
        Transaction transaction = (Transaction) other;
        return Intrinsics.areEqual(this.transactionType, transaction.transactionType) && Intrinsics.areEqual(getFulfillmentDate(), transaction.getFulfillmentDate()) && Intrinsics.areEqual(getAmount(), transaction.getAmount()) && Intrinsics.areEqual(getDescription(), transaction.getDescription()) && Intrinsics.areEqual(getTransactionBy(), transaction.getTransactionBy()) && Intrinsics.areEqual(getAccountingCenterName(), transaction.getAccountingCenterName()) && Intrinsics.areEqual(getRoomNumber(), transaction.getRoomNumber());
    }

    @Nullable
    public String getAccountingCenterName() {
        return this.accountingCenterName;
    }

    @Nullable
    public Double getAmount() {
        return this.amount;
    }

    @Nullable
    public String getDescription() {
        return this.description;
    }

    @Nullable
    public Date getFulfillmentDate() {
        return this.fulfillmentDate;
    }

    @Nullable
    public String getRoomNumber() {
        return this.roomNumber;
    }

    @Nullable
    public String getTransactionBy() {
        return this.transactionBy;
    }

    public int hashCode() {
        String str = this.transactionType;
        return ((((((((((((str == null ? 0 : str.hashCode()) * 31) + (getFulfillmentDate() == null ? 0 : getFulfillmentDate().hashCode())) * 31) + (getAmount() == null ? 0 : getAmount().hashCode())) * 31) + (getDescription() == null ? 0 : getDescription().hashCode())) * 31) + (getTransactionBy() == null ? 0 : getTransactionBy().hashCode())) * 31) + (getAccountingCenterName() == null ? 0 : getAccountingCenterName().hashCode())) * 31) + (getRoomNumber() != null ? getRoomNumber().hashCode() : 0);
    }

    public boolean isAccountingCenterNameValid() {
        String accountingCenterName = getAccountingCenterName();
        return accountingCenterName != null && accountingCenterName.length() > 0;
    }

    public boolean isChargeTransaction() {
        return StringsKt.equals(TRANSACTION_CHARGE_TYPE_STRING, this.transactionType, true);
    }

    public boolean isDescriptionValid() {
        String description = getDescription();
        return description != null && description.length() > 0;
    }

    @NotNull
    public String toString() {
        return "Transaction(transactionType=" + this.transactionType + ", fulfillmentDate=" + getFulfillmentDate() + ", amount=" + getAmount() + ", description=" + getDescription() + ", transactionBy=" + getTransactionBy() + ", accountingCenterName=" + getAccountingCenterName() + ", roomNumber=" + getRoomNumber() + ")";
    }

    /* JADX WARN: Code restructure failed: missing block: B:38:0x009d, code lost:
    
        if (java.lang.Double.compare(r3, r0.doubleValue()) == 0) goto L42;
     */
    @Override // java.lang.Comparable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public int compareTo(@NotNull Transaction other) {
        Intrinsics.checkNotNullParameter(other, "other");
        if (!Intrinsics.areEqual(getFulfillmentDate(), other.getFulfillmentDate())) {
            Date fulfillmentDate = getFulfillmentDate();
            if (fulfillmentDate != null) {
                return fulfillmentDate.compareTo(other.getFulfillmentDate());
            }
            return -1;
        }
        if (isDescriptionValid() && other.isDescriptionValid() && !Intrinsics.areEqual(getDescription(), other.getDescription())) {
            String description = getDescription();
            Intrinsics.checkNotNull(description);
            String description2 = other.getDescription();
            Intrinsics.checkNotNull(description2);
            return description.compareTo(description2);
        }
        if ((!isDescriptionValid() || !other.isDescriptionValid()) && getDescription() != null) {
            return -1;
        }
        if (!(isDescriptionValid() && other.isDescriptionValid()) && getDescription() == null) {
            return 1;
        }
        if (getAmount() != null && other.getAmount() != null) {
            Double amount = getAmount();
            if (amount != null) {
                double dDoubleValue = amount.doubleValue();
                Double amount2 = other.getAmount();
                Intrinsics.checkNotNull(amount2);
            }
            Double amount3 = getAmount();
            Intrinsics.checkNotNull(amount3);
            double dDoubleValue2 = amount3.doubleValue();
            Double amount4 = other.getAmount();
            Intrinsics.checkNotNull(amount4);
            return Double.compare(dDoubleValue2, amount4.doubleValue());
        }
        if (getRoomNumber() == null) {
            return -1;
        }
        String roomNumber = other.getRoomNumber();
        if (roomNumber == null) {
            return 1;
        }
        String roomNumber2 = getRoomNumber();
        Intrinsics.checkNotNull(roomNumber2);
        return roomNumber2.compareTo(roomNumber);
    }

    public /* synthetic */ Transaction(String str, Date date, Double d, String str2, String str3, String str4, String str5, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, date, (i & 4) != 0 ? Double.valueOf(0.0d) : d, (i & 8) != 0 ? null : str2, (i & 16) != 0 ? null : str3, (i & 32) != 0 ? null : str4, (i & 64) != 0 ? null : str5);
    }
}
