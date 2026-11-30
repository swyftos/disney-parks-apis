package com.disney.wdpro.ma.orion.compose.models.confirm;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes8.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\t\u0010\n\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000b\u001a\u00020\u0003HÆ\u0003J\u001d\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001J\t\u0010\u0012\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\b¨\u0006\u0013"}, d2 = {"Lcom/disney/wdpro/ma/orion/compose/models/confirm/MAConfirmationNumberDateModel;", "", "confirmationNumber", "", "orderDate", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "getConfirmationNumber", "()Ljava/lang/String;", "getOrderDate", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "orion-compose-models_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class MAConfirmationNumberDateModel {
    public static final int $stable = 0;

    @NotNull
    private final String confirmationNumber;

    @NotNull
    private final String orderDate;

    public MAConfirmationNumberDateModel(@NotNull String str, @NotNull String str2) {
        Intrinsics.checkNotNullParameter(str, "confirmationNumber");
        Intrinsics.checkNotNullParameter(str2, "orderDate");
        this.confirmationNumber = str;
        this.orderDate = str2;
    }

    public static /* synthetic */ MAConfirmationNumberDateModel copy$default(MAConfirmationNumberDateModel mAConfirmationNumberDateModel, String str, String str2, int i, Object obj) {
        if ((i & 1) != 0) {
            str = mAConfirmationNumberDateModel.confirmationNumber;
        }
        if ((i & 2) != 0) {
            str2 = mAConfirmationNumberDateModel.orderDate;
        }
        return mAConfirmationNumberDateModel.copy(str, str2);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getConfirmationNumber() {
        return this.confirmationNumber;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getOrderDate() {
        return this.orderDate;
    }

    @NotNull
    public final MAConfirmationNumberDateModel copy(@NotNull String confirmationNumber, @NotNull String orderDate) {
        Intrinsics.checkNotNullParameter(confirmationNumber, "confirmationNumber");
        Intrinsics.checkNotNullParameter(orderDate, "orderDate");
        return new MAConfirmationNumberDateModel(confirmationNumber, orderDate);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof MAConfirmationNumberDateModel)) {
            return false;
        }
        MAConfirmationNumberDateModel mAConfirmationNumberDateModel = (MAConfirmationNumberDateModel) other;
        return Intrinsics.areEqual(this.confirmationNumber, mAConfirmationNumberDateModel.confirmationNumber) && Intrinsics.areEqual(this.orderDate, mAConfirmationNumberDateModel.orderDate);
    }

    @NotNull
    public final String getConfirmationNumber() {
        return this.confirmationNumber;
    }

    @NotNull
    public final String getOrderDate() {
        return this.orderDate;
    }

    public int hashCode() {
        return (this.confirmationNumber.hashCode() * 31) + this.orderDate.hashCode();
    }

    @NotNull
    public String toString() {
        return "MAConfirmationNumberDateModel(confirmationNumber=" + this.confirmationNumber + ", orderDate=" + this.orderDate + ")";
    }
}
