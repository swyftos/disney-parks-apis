package com.disney.wdpro.eservices_ui.olci.data.dto.checkin;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes34.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u000f\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0097\b\u0018\u00002\u00020\u0001B\u001f\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\u000e\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\bJ\u0010\u0010\u000f\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\bJ&\u0010\u0010\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003HÆ\u0001¢\u0006\u0002\u0010\u0011J\u0013\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0015\u001a\u00020\u0003HÖ\u0001J\t\u0010\u0016\u001a\u00020\u0017HÖ\u0001R\u001e\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0096\u000e¢\u0006\u0010\n\u0002\u0010\u000b\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\nR\u001e\u0010\u0004\u001a\u0004\u0018\u00010\u0003X\u0096\u000e¢\u0006\u0010\n\u0002\u0010\u000b\u001a\u0004\b\f\u0010\b\"\u0004\b\r\u0010\n¨\u0006\u0018"}, d2 = {"Lcom/disney/wdpro/eservices_ui/olci/data/dto/checkin/SettlementMethodsCardExpiration;", "", "month", "", "year", "<init>", "(Ljava/lang/Integer;Ljava/lang/Integer;)V", "getMonth", "()Ljava/lang/Integer;", "setMonth", "(Ljava/lang/Integer;)V", "Ljava/lang/Integer;", "getYear", "setYear", "component1", "component2", "copy", "(Ljava/lang/Integer;Ljava/lang/Integer;)Lcom/disney/wdpro/eservices_ui/olci/data/dto/checkin/SettlementMethodsCardExpiration;", "equals", "", "other", "hashCode", "toString", "", "resort-olci_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public /* data */ class SettlementMethodsCardExpiration {
    public static final int $stable = 8;

    @Nullable
    private Integer month;

    @Nullable
    private Integer year;

    /* JADX WARN: Illegal instructions before constructor call */
    public SettlementMethodsCardExpiration() {
        Integer num = null;
        this(num, num, 3, num);
    }

    public static /* synthetic */ SettlementMethodsCardExpiration copy$default(SettlementMethodsCardExpiration settlementMethodsCardExpiration, Integer num, Integer num2, int i, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: copy");
        }
        if ((i & 1) != 0) {
            num = settlementMethodsCardExpiration.getMonth();
        }
        if ((i & 2) != 0) {
            num2 = settlementMethodsCardExpiration.getYear();
        }
        return settlementMethodsCardExpiration.copy(num, num2);
    }

    @Nullable
    public final Integer component1() {
        return getMonth();
    }

    @Nullable
    public final Integer component2() {
        return getYear();
    }

    @NotNull
    public final SettlementMethodsCardExpiration copy(@Nullable Integer month, @Nullable Integer year) {
        return new SettlementMethodsCardExpiration(month, year);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SettlementMethodsCardExpiration)) {
            return false;
        }
        SettlementMethodsCardExpiration settlementMethodsCardExpiration = (SettlementMethodsCardExpiration) other;
        return Intrinsics.areEqual(getMonth(), settlementMethodsCardExpiration.getMonth()) && Intrinsics.areEqual(getYear(), settlementMethodsCardExpiration.getYear());
    }

    @Nullable
    public Integer getMonth() {
        return this.month;
    }

    @Nullable
    public Integer getYear() {
        return this.year;
    }

    public int hashCode() {
        return ((getMonth() == null ? 0 : getMonth().hashCode()) * 31) + (getYear() != null ? getYear().hashCode() : 0);
    }

    public void setMonth(@Nullable Integer num) {
        this.month = num;
    }

    public void setYear(@Nullable Integer num) {
        this.year = num;
    }

    @NotNull
    public String toString() {
        return "SettlementMethodsCardExpiration(month=" + getMonth() + ", year=" + getYear() + ")";
    }

    public SettlementMethodsCardExpiration(@Nullable Integer num, @Nullable Integer num2) {
        this.month = num;
        this.year = num2;
    }

    public /* synthetic */ SettlementMethodsCardExpiration(Integer num, Integer num2, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : num, (i & 2) != 0 ? null : num2);
    }
}
