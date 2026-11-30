package com.disney.wdpro.ma.orion.domain.repositories.payment;

import android.os.Parcel;
import android.os.Parcelable;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes9.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\r\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J'\u0010\u000f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0003HÆ\u0001J\u0006\u0010\u0010\u001a\u00020\u0011J\u0013\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0015HÖ\u0003J\t\u0010\u0016\u001a\u00020\u0011HÖ\u0001J\t\u0010\u0017\u001a\u00020\u0003HÖ\u0001J\u0016\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u001b2\u0006\u0010\u001c\u001a\u00020\u0011R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\tR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\t¨\u0006\u001d"}, d2 = {"Lcom/disney/wdpro/ma/orion/domain/repositories/payment/OrionBusinessContext;", "Landroid/os/Parcelable;", "destinationID", "", "storeID", "salesFlow", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getDestinationID", "()Ljava/lang/String;", "getStoreID", "getSalesFlow", "component1", "component2", "component3", "copy", "describeContents", "", "equals", "", "other", "", "hashCode", "toString", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "orion-domain_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class OrionBusinessContext implements Parcelable {

    @NotNull
    public static final Parcelable.Creator<OrionBusinessContext> CREATOR = new Creator();

    @NotNull
    private final String destinationID;

    @NotNull
    private final String salesFlow;

    @NotNull
    private final String storeID;

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final class Creator implements Parcelable.Creator<OrionBusinessContext> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final OrionBusinessContext createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new OrionBusinessContext(parcel.readString(), parcel.readString(), parcel.readString());
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final OrionBusinessContext[] newArray(int i) {
            return new OrionBusinessContext[i];
        }
    }

    public OrionBusinessContext(@NotNull String str, @NotNull String str2, @NotNull String str3) {
        Intrinsics.checkNotNullParameter(str, "destinationID");
        Intrinsics.checkNotNullParameter(str2, "storeID");
        Intrinsics.checkNotNullParameter(str3, "salesFlow");
        this.destinationID = str;
        this.storeID = str2;
        this.salesFlow = str3;
    }

    public static /* synthetic */ OrionBusinessContext copy$default(OrionBusinessContext orionBusinessContext, String str, String str2, String str3, int i, Object obj) {
        if ((i & 1) != 0) {
            str = orionBusinessContext.destinationID;
        }
        if ((i & 2) != 0) {
            str2 = orionBusinessContext.storeID;
        }
        if ((i & 4) != 0) {
            str3 = orionBusinessContext.salesFlow;
        }
        return orionBusinessContext.copy(str, str2, str3);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getDestinationID() {
        return this.destinationID;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getStoreID() {
        return this.storeID;
    }

    @NotNull
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getSalesFlow() {
        return this.salesFlow;
    }

    @NotNull
    public final OrionBusinessContext copy(@NotNull String destinationID, @NotNull String storeID, @NotNull String salesFlow) {
        Intrinsics.checkNotNullParameter(destinationID, "destinationID");
        Intrinsics.checkNotNullParameter(storeID, "storeID");
        Intrinsics.checkNotNullParameter(salesFlow, "salesFlow");
        return new OrionBusinessContext(destinationID, storeID, salesFlow);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof OrionBusinessContext)) {
            return false;
        }
        OrionBusinessContext orionBusinessContext = (OrionBusinessContext) other;
        return Intrinsics.areEqual(this.destinationID, orionBusinessContext.destinationID) && Intrinsics.areEqual(this.storeID, orionBusinessContext.storeID) && Intrinsics.areEqual(this.salesFlow, orionBusinessContext.salesFlow);
    }

    @NotNull
    public final String getDestinationID() {
        return this.destinationID;
    }

    @NotNull
    public final String getSalesFlow() {
        return this.salesFlow;
    }

    @NotNull
    public final String getStoreID() {
        return this.storeID;
    }

    public int hashCode() {
        return (((this.destinationID.hashCode() * 31) + this.storeID.hashCode()) * 31) + this.salesFlow.hashCode();
    }

    @NotNull
    public String toString() {
        return "OrionBusinessContext(destinationID=" + this.destinationID + ", storeID=" + this.storeID + ", salesFlow=" + this.salesFlow + ")";
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(@NotNull Parcel dest, int flags) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeString(this.destinationID);
        dest.writeString(this.storeID);
        dest.writeString(this.salesFlow);
    }
}
