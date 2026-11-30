package com.disney.wdpro.dine.mvvm.common.adapter;

import com.disney.wdpro.commons.adapter.g;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0010\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\f\b\u0086\b\u0018\u00002\u00020\u0001B-\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\n\b\u0003\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0005¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\n\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000e\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u000e\u0010\rJ\u0012\u0010\u000f\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0011\u001a\u00020\u0005HÆ\u0003¢\u0006\u0004\b\u0011\u0010\u000bJ:\u0010\u0012\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u00022\n\b\u0003\u0010\u0006\u001a\u0004\u0018\u00010\u00052\b\b\u0002\u0010\u0007\u001a\u00020\u0005HÆ\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u0010\u0010\u0014\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0014\u0010\rJ\u0010\u0010\u0015\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b\u0015\u0010\u000bJ\u001a\u0010\u0019\u001a\u00020\u00182\b\u0010\u0017\u001a\u0004\u0018\u00010\u0016HÖ\u0003¢\u0006\u0004\b\u0019\u0010\u001aR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u001b\u001a\u0004\b\u001c\u0010\rR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0004\u0010\u001b\u001a\u0004\b\u001d\u0010\rR$\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0006\u0010\u001e\u001a\u0004\b\u001f\u0010\u0010\"\u0004\b \u0010!R\u0017\u0010\u0007\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u0007\u0010\"\u001a\u0004\b#\u0010\u000b¨\u0006$"}, d2 = {"Lcom/disney/wdpro/dine/mvvm/common/adapter/ReceiptEntryModel;", "Lcom/disney/wdpro/commons/adapter/g;", "", "description", "amount", "", "marginTop", "quantity", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;I)V", "getViewType", "()I", "component1", "()Ljava/lang/String;", "component2", "component3", "()Ljava/lang/Integer;", "component4", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;I)Lcom/disney/wdpro/dine/mvvm/common/adapter/ReceiptEntryModel;", "toString", "hashCode", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getDescription", "getAmount", "Ljava/lang/Integer;", "getMarginTop", "setMarginTop", "(Ljava/lang/Integer;)V", "I", "getQuantity", "dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class ReceiptEntryModel implements g {

    @NotNull
    private final String amount;

    @NotNull
    private final String description;

    @Nullable
    private Integer marginTop;
    private final int quantity;

    public ReceiptEntryModel(@NotNull String str, @NotNull String str2, @Nullable Integer num, int i) {
        Intrinsics.checkNotNullParameter(str, "description");
        Intrinsics.checkNotNullParameter(str2, "amount");
        this.description = str;
        this.amount = str2;
        this.marginTop = num;
        this.quantity = i;
    }

    public static /* synthetic */ ReceiptEntryModel copy$default(ReceiptEntryModel receiptEntryModel, String str, String str2, Integer num, int i, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = receiptEntryModel.description;
        }
        if ((i2 & 2) != 0) {
            str2 = receiptEntryModel.amount;
        }
        if ((i2 & 4) != 0) {
            num = receiptEntryModel.marginTop;
        }
        if ((i2 & 8) != 0) {
            i = receiptEntryModel.quantity;
        }
        return receiptEntryModel.copy(str, str2, num, i);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getDescription() {
        return this.description;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getAmount() {
        return this.amount;
    }

    @Nullable
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final Integer getMarginTop() {
        return this.marginTop;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final int getQuantity() {
        return this.quantity;
    }

    @NotNull
    public final ReceiptEntryModel copy(@NotNull String description, @NotNull String amount, @Nullable Integer marginTop, int quantity) {
        Intrinsics.checkNotNullParameter(description, "description");
        Intrinsics.checkNotNullParameter(amount, "amount");
        return new ReceiptEntryModel(description, amount, marginTop, quantity);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ReceiptEntryModel)) {
            return false;
        }
        ReceiptEntryModel receiptEntryModel = (ReceiptEntryModel) other;
        return Intrinsics.areEqual(this.description, receiptEntryModel.description) && Intrinsics.areEqual(this.amount, receiptEntryModel.amount) && Intrinsics.areEqual(this.marginTop, receiptEntryModel.marginTop) && this.quantity == receiptEntryModel.quantity;
    }

    @NotNull
    public final String getAmount() {
        return this.amount;
    }

    @NotNull
    public final String getDescription() {
        return this.description;
    }

    @Nullable
    public final Integer getMarginTop() {
        return this.marginTop;
    }

    public final int getQuantity() {
        return this.quantity;
    }

    @Override // com.disney.wdpro.commons.adapter.g
    public int getViewType() {
        return 116;
    }

    public int hashCode() {
        int iHashCode = ((this.description.hashCode() * 31) + this.amount.hashCode()) * 31;
        Integer num = this.marginTop;
        return ((iHashCode + (num == null ? 0 : num.hashCode())) * 31) + Integer.hashCode(this.quantity);
    }

    public final void setMarginTop(@Nullable Integer num) {
        this.marginTop = num;
    }

    @NotNull
    public String toString() {
        return "ReceiptEntryModel(description=" + this.description + ", amount=" + this.amount + ", marginTop=" + this.marginTop + ", quantity=" + this.quantity + ")";
    }

    public /* synthetic */ ReceiptEntryModel(String str, String str2, Integer num, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, (i2 & 4) != 0 ? null : num, (i2 & 8) != 0 ? 0 : i);
    }
}
