package com.disney.wdpro.ma.orion.domain.repositories.tipboard.model;

import android.os.Parcel;
import android.os.Parcelable;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes9.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\n\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0006\u0010\u000f\u001a\u00020\u0010J\u0013\u0010\u0011\u001a\u00020\u00052\b\u0010\u0012\u001a\u0004\u0018\u00010\u0013HÖ\u0003J\t\u0010\u0014\u001a\u00020\u0010HÖ\u0001J\t\u0010\u0015\u001a\u00020\u0003HÖ\u0001J\u0016\u0010\u0016\u001a\u00020\u00172\u0006\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u0010R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u001b"}, d2 = {"Lcom/disney/wdpro/ma/orion/domain/repositories/tipboard/model/ProductStatusInfoDomainModel;", "Landroid/os/Parcelable;", "status", "", "appendNextAvailableTime", "", "<init>", "(Ljava/lang/String;Z)V", "getStatus", "()Ljava/lang/String;", "getAppendNextAvailableTime", "()Z", "component1", "component2", "copy", "describeContents", "", "equals", "other", "", "hashCode", "toString", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "orion-domain_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class ProductStatusInfoDomainModel implements Parcelable {

    @NotNull
    public static final Parcelable.Creator<ProductStatusInfoDomainModel> CREATOR = new Creator();
    private final boolean appendNextAvailableTime;

    @NotNull
    private final String status;

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final class Creator implements Parcelable.Creator<ProductStatusInfoDomainModel> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final ProductStatusInfoDomainModel createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new ProductStatusInfoDomainModel(parcel.readString(), parcel.readInt() != 0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final ProductStatusInfoDomainModel[] newArray(int i) {
            return new ProductStatusInfoDomainModel[i];
        }
    }

    public ProductStatusInfoDomainModel(@NotNull String str, boolean z) {
        Intrinsics.checkNotNullParameter(str, "status");
        this.status = str;
        this.appendNextAvailableTime = z;
    }

    public static /* synthetic */ ProductStatusInfoDomainModel copy$default(ProductStatusInfoDomainModel productStatusInfoDomainModel, String str, boolean z, int i, Object obj) {
        if ((i & 1) != 0) {
            str = productStatusInfoDomainModel.status;
        }
        if ((i & 2) != 0) {
            z = productStatusInfoDomainModel.appendNextAvailableTime;
        }
        return productStatusInfoDomainModel.copy(str, z);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getStatus() {
        return this.status;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final boolean getAppendNextAvailableTime() {
        return this.appendNextAvailableTime;
    }

    @NotNull
    public final ProductStatusInfoDomainModel copy(@NotNull String status, boolean appendNextAvailableTime) {
        Intrinsics.checkNotNullParameter(status, "status");
        return new ProductStatusInfoDomainModel(status, appendNextAvailableTime);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ProductStatusInfoDomainModel)) {
            return false;
        }
        ProductStatusInfoDomainModel productStatusInfoDomainModel = (ProductStatusInfoDomainModel) other;
        return Intrinsics.areEqual(this.status, productStatusInfoDomainModel.status) && this.appendNextAvailableTime == productStatusInfoDomainModel.appendNextAvailableTime;
    }

    public final boolean getAppendNextAvailableTime() {
        return this.appendNextAvailableTime;
    }

    @NotNull
    public final String getStatus() {
        return this.status;
    }

    public int hashCode() {
        return (this.status.hashCode() * 31) + Boolean.hashCode(this.appendNextAvailableTime);
    }

    @NotNull
    public String toString() {
        return "ProductStatusInfoDomainModel(status=" + this.status + ", appendNextAvailableTime=" + this.appendNextAvailableTime + ")";
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(@NotNull Parcel dest, int flags) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeString(this.status);
        dest.writeInt(this.appendNextAvailableTime ? 1 : 0);
    }
}
