package com.disney.wdpro.hawkeye.ui.link;

import android.os.Parcel;
import android.os.Parcelable;
import com.disney.wdpro.ma.support.assets.MAAssetType;
import hy.c;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010\u0000\n\u0002\b\r\b\u0087\b\u0018\u00002\u00020\u0001B)\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\t\u0010\nJ\r\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\f\u0010\rJ\u001d\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0010\u001a\u00020\u000b¢\u0006\u0004\b\u0012\u0010\u0013J\u0010\u0010\u0014\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b\u0014\u0010\u0015J\u0010\u0010\u0016\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\u0016\u0010\rJ\u001a\u0010\u0019\u001a\u00020\u00022\b\u0010\u0018\u001a\u0004\u0018\u00010\u0017HÖ\u0003¢\u0006\u0004\b\u0019\u0010\u001aR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u001b\u001a\u0004\b\u001c\u0010\u001dR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0004\u0010\u001b\u001a\u0004\b\u001e\u0010\u001dR\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u001f\u001a\u0004\b \u0010\u0015R\u0019\u0010\b\u001a\u0004\u0018\u00010\u00078\u0006¢\u0006\f\n\u0004\b\b\u0010!\u001a\u0004\b\"\u0010#¨\u0006$"}, d2 = {"Lcom/disney/wdpro/hawkeye/ui/link/HawkeyeLinkingFlowPassThroughInformation;", "Landroid/os/Parcelable;", "", "launchedFromManageMedia", "isPrimaryGuest", "", c.PRODUCT_ID, "Lcom/disney/wdpro/ma/support/assets/MAAssetType;", "bandAsset", "<init>", "(ZZLjava/lang/String;Lcom/disney/wdpro/ma/support/assets/MAAssetType;)V", "", "describeContents", "()I", "Landroid/os/Parcel;", "dest", "flags", "", "writeToParcel", "(Landroid/os/Parcel;I)V", "toString", "()Ljava/lang/String;", "hashCode", "", "other", "equals", "(Ljava/lang/Object;)Z", "Z", "b", "()Z", "d", "Ljava/lang/String;", "c", "Lcom/disney/wdpro/ma/support/assets/MAAssetType;", "a", "()Lcom/disney/wdpro/ma/support/assets/MAAssetType;", "hawkeye-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class HawkeyeLinkingFlowPassThroughInformation implements Parcelable {

    @Nullable
    private final MAAssetType bandAsset;
    private final boolean isPrimaryGuest;
    private final boolean launchedFromManageMedia;

    @NotNull
    private final String productId;

    @NotNull
    public static final Parcelable.Creator<HawkeyeLinkingFlowPassThroughInformation> CREATOR = new a();
    public static final int $stable = 8;

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final class a implements Parcelable.Creator<HawkeyeLinkingFlowPassThroughInformation> {
        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final HawkeyeLinkingFlowPassThroughInformation createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new HawkeyeLinkingFlowPassThroughInformation(parcel.readInt() != 0, parcel.readInt() != 0, parcel.readString(), parcel.readParcelable(HawkeyeLinkingFlowPassThroughInformation.class.getClassLoader()));
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public final HawkeyeLinkingFlowPassThroughInformation[] newArray(int i) {
            return new HawkeyeLinkingFlowPassThroughInformation[i];
        }
    }

    public HawkeyeLinkingFlowPassThroughInformation(boolean z, boolean z2, @NotNull String str, @Nullable MAAssetType mAAssetType) {
        Intrinsics.checkNotNullParameter(str, c.PRODUCT_ID);
        this.launchedFromManageMedia = z;
        this.isPrimaryGuest = z2;
        this.productId = str;
        this.bandAsset = mAAssetType;
    }

    @Nullable
    /* JADX INFO: renamed from: a, reason: from getter */
    public final MAAssetType getBandAsset() {
        return this.bandAsset;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final boolean getLaunchedFromManageMedia() {
        return this.launchedFromManageMedia;
    }

    @NotNull
    /* JADX INFO: renamed from: c, reason: from getter */
    public final String getProductId() {
        return this.productId;
    }

    /* JADX INFO: renamed from: d, reason: from getter */
    public final boolean getIsPrimaryGuest() {
        return this.isPrimaryGuest;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof HawkeyeLinkingFlowPassThroughInformation)) {
            return false;
        }
        HawkeyeLinkingFlowPassThroughInformation hawkeyeLinkingFlowPassThroughInformation = (HawkeyeLinkingFlowPassThroughInformation) other;
        return this.launchedFromManageMedia == hawkeyeLinkingFlowPassThroughInformation.launchedFromManageMedia && this.isPrimaryGuest == hawkeyeLinkingFlowPassThroughInformation.isPrimaryGuest && Intrinsics.areEqual(this.productId, hawkeyeLinkingFlowPassThroughInformation.productId) && Intrinsics.areEqual(this.bandAsset, hawkeyeLinkingFlowPassThroughInformation.bandAsset);
    }

    public int hashCode() {
        int iHashCode = ((((Boolean.hashCode(this.launchedFromManageMedia) * 31) + Boolean.hashCode(this.isPrimaryGuest)) * 31) + this.productId.hashCode()) * 31;
        MAAssetType mAAssetType = this.bandAsset;
        return iHashCode + (mAAssetType == null ? 0 : mAAssetType.hashCode());
    }

    @NotNull
    public String toString() {
        return "HawkeyeLinkingFlowPassThroughInformation(launchedFromManageMedia=" + this.launchedFromManageMedia + ", isPrimaryGuest=" + this.isPrimaryGuest + ", productId=" + this.productId + ", bandAsset=" + this.bandAsset + ")";
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(@NotNull Parcel dest, int flags) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeInt(this.launchedFromManageMedia ? 1 : 0);
        dest.writeInt(this.isPrimaryGuest ? 1 : 0);
        dest.writeString(this.productId);
        dest.writeParcelable(this.bandAsset, flags);
    }
}
