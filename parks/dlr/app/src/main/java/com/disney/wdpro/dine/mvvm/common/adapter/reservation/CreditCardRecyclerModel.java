package com.disney.wdpro.dine.mvvm.common.adapter.reservation;

import com.disney.wdpro.commons.adapter.g;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\n\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0086\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u000b\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\r\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\r\u0010\fJ\u0010\u0010\u000e\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u000e\u0010\fJ.\u0010\u000f\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0011\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0011\u0010\fJ\u0010\u0010\u0012\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\u0012\u0010\nJ\u001a\u0010\u0016\u001a\u00020\u00152\b\u0010\u0014\u001a\u0004\u0018\u00010\u0013HÖ\u0003¢\u0006\u0004\b\u0016\u0010\u0017R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0018\u001a\u0004\b\u0019\u0010\fR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0004\u0010\u0018\u001a\u0004\b\u001a\u0010\fR\u0017\u0010\u0005\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0018\u001a\u0004\b\u001b\u0010\f¨\u0006\u001c"}, d2 = {"Lcom/disney/wdpro/dine/mvvm/common/adapter/reservation/CreditCardRecyclerModel;", "Lcom/disney/wdpro/commons/adapter/g;", "", "cardName", "cardNumberHint", "deductions", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "", "getViewType", "()I", "component1", "()Ljava/lang/String;", "component2", "component3", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lcom/disney/wdpro/dine/mvvm/common/adapter/reservation/CreditCardRecyclerModel;", "toString", "hashCode", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getCardName", "getCardNumberHint", "getDeductions", "dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class CreditCardRecyclerModel implements g {

    @NotNull
    private final String cardName;

    @NotNull
    private final String cardNumberHint;

    @NotNull
    private final String deductions;

    public CreditCardRecyclerModel(@NotNull String str, @NotNull String str2, @NotNull String str3) {
        Intrinsics.checkNotNullParameter(str, "cardName");
        Intrinsics.checkNotNullParameter(str2, "cardNumberHint");
        Intrinsics.checkNotNullParameter(str3, "deductions");
        this.cardName = str;
        this.cardNumberHint = str2;
        this.deductions = str3;
    }

    public static /* synthetic */ CreditCardRecyclerModel copy$default(CreditCardRecyclerModel creditCardRecyclerModel, String str, String str2, String str3, int i, Object obj) {
        if ((i & 1) != 0) {
            str = creditCardRecyclerModel.cardName;
        }
        if ((i & 2) != 0) {
            str2 = creditCardRecyclerModel.cardNumberHint;
        }
        if ((i & 4) != 0) {
            str3 = creditCardRecyclerModel.deductions;
        }
        return creditCardRecyclerModel.copy(str, str2, str3);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getCardName() {
        return this.cardName;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getCardNumberHint() {
        return this.cardNumberHint;
    }

    @NotNull
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getDeductions() {
        return this.deductions;
    }

    @NotNull
    public final CreditCardRecyclerModel copy(@NotNull String cardName, @NotNull String cardNumberHint, @NotNull String deductions) {
        Intrinsics.checkNotNullParameter(cardName, "cardName");
        Intrinsics.checkNotNullParameter(cardNumberHint, "cardNumberHint");
        Intrinsics.checkNotNullParameter(deductions, "deductions");
        return new CreditCardRecyclerModel(cardName, cardNumberHint, deductions);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CreditCardRecyclerModel)) {
            return false;
        }
        CreditCardRecyclerModel creditCardRecyclerModel = (CreditCardRecyclerModel) other;
        return Intrinsics.areEqual(this.cardName, creditCardRecyclerModel.cardName) && Intrinsics.areEqual(this.cardNumberHint, creditCardRecyclerModel.cardNumberHint) && Intrinsics.areEqual(this.deductions, creditCardRecyclerModel.deductions);
    }

    @NotNull
    public final String getCardName() {
        return this.cardName;
    }

    @NotNull
    public final String getCardNumberHint() {
        return this.cardNumberHint;
    }

    @NotNull
    public final String getDeductions() {
        return this.deductions;
    }

    @Override // com.disney.wdpro.commons.adapter.g
    public int getViewType() {
        return 119;
    }

    public int hashCode() {
        return (((this.cardName.hashCode() * 31) + this.cardNumberHint.hashCode()) * 31) + this.deductions.hashCode();
    }

    @NotNull
    public String toString() {
        return "CreditCardRecyclerModel(cardName=" + this.cardName + ", cardNumberHint=" + this.cardNumberHint + ", deductions=" + this.deductions + ")";
    }
}
