package com.disney.wdpro.eservices_ui.olci.data.dto.checkin;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes34.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0097\b\u0018\u00002\u00020\u0001B\u001b\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u000b\u0010\n\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u000b\u001a\u0004\u0018\u00010\u0003HÆ\u0003J!\u0010\f\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001J\t\u0010\u0012\u001a\u00020\u0003HÖ\u0001R\u0016\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0016\u0010\u0004\u001a\u0004\u0018\u00010\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\b¨\u0006\u0013"}, d2 = {"Lcom/disney/wdpro/eservices_ui/olci/data/dto/checkin/Amount;", "", "amountValue", "", "currency", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "getAmountValue", "()Ljava/lang/String;", "getCurrency", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "resort-olci_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public /* data */ class Amount {
    public static final int $stable = 0;

    @Nullable
    private final String amountValue;

    @Nullable
    private final String currency;

    public Amount(@Nullable String str, @Nullable String str2) {
        this.amountValue = str;
        this.currency = str2;
    }

    public static /* synthetic */ Amount copy$default(Amount amount, String str, String str2, int i, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: copy");
        }
        if ((i & 1) != 0) {
            str = amount.getAmountValue();
        }
        if ((i & 2) != 0) {
            str2 = amount.getCurrency();
        }
        return amount.copy(str, str2);
    }

    @Nullable
    public final String component1() {
        return getAmountValue();
    }

    @Nullable
    public final String component2() {
        return getCurrency();
    }

    @NotNull
    public final Amount copy(@Nullable String amountValue, @Nullable String currency) {
        return new Amount(amountValue, currency);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof Amount)) {
            return false;
        }
        Amount amount = (Amount) other;
        return Intrinsics.areEqual(getAmountValue(), amount.getAmountValue()) && Intrinsics.areEqual(getCurrency(), amount.getCurrency());
    }

    @Nullable
    public String getAmountValue() {
        return this.amountValue;
    }

    @Nullable
    public String getCurrency() {
        return this.currency;
    }

    public int hashCode() {
        return ((getAmountValue() == null ? 0 : getAmountValue().hashCode()) * 31) + (getCurrency() != null ? getCurrency().hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "Amount(amountValue=" + getAmountValue() + ", currency=" + getCurrency() + ")";
    }
}
