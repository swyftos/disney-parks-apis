package com.disney.wdpro.ma.orion.ui.purchased_entitlement_modal.config;

import android.os.Parcel;
import android.os.Parcelable;
import com.disney.wdpro.ma.support.assets.MAAssetType;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0010\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\u0005¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0005HÆ\u0003J1\u0010\u0014\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\u0007\u001a\u00020\u0005HÆ\u0001J\u0006\u0010\u0015\u001a\u00020\u0016J\u0013\u0010\u0017\u001a\u00020\u00182\b\u0010\u0019\u001a\u0004\u0018\u00010\u001aHÖ\u0003J\t\u0010\u001b\u001a\u00020\u0016HÖ\u0001J\t\u0010\u001c\u001a\u00020\u0005HÖ\u0001J\u0016\u0010\u001d\u001a\u00020\u001e2\u0006\u0010\u001f\u001a\u00020 2\u0006\u0010!\u001a\u00020\u0016R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\rR\u0011\u0010\u0007\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\r¨\u0006\""}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/purchased_entitlement_modal/config/HalfStackCTARowData;", "Landroid/os/Parcelable;", "asset", "Lcom/disney/wdpro/ma/support/assets/MAAssetType;", "text", "", "textAccessibility", "deepLink", "<init>", "(Lcom/disney/wdpro/ma/support/assets/MAAssetType;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getAsset", "()Lcom/disney/wdpro/ma/support/assets/MAAssetType;", "getText", "()Ljava/lang/String;", "getTextAccessibility", "getDeepLink", "component1", "component2", "component3", "component4", "copy", "describeContents", "", "equals", "", "other", "", "hashCode", "toString", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class HalfStackCTARowData implements Parcelable {
    public static final int $stable = 8;

    @NotNull
    public static final Parcelable.Creator<HalfStackCTARowData> CREATOR = new Creator();

    @NotNull
    private final MAAssetType asset;

    @NotNull
    private final String deepLink;

    @NotNull
    private final String text;

    @NotNull
    private final String textAccessibility;

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final class Creator implements Parcelable.Creator<HalfStackCTARowData> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final HalfStackCTARowData createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new HalfStackCTARowData(parcel.readParcelable(HalfStackCTARowData.class.getClassLoader()), parcel.readString(), parcel.readString(), parcel.readString());
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final HalfStackCTARowData[] newArray(int i) {
            return new HalfStackCTARowData[i];
        }
    }

    public HalfStackCTARowData(@NotNull MAAssetType mAAssetType, @NotNull String str, @NotNull String str2, @NotNull String str3) {
        Intrinsics.checkNotNullParameter(mAAssetType, "asset");
        Intrinsics.checkNotNullParameter(str, "text");
        Intrinsics.checkNotNullParameter(str2, "textAccessibility");
        Intrinsics.checkNotNullParameter(str3, "deepLink");
        this.asset = mAAssetType;
        this.text = str;
        this.textAccessibility = str2;
        this.deepLink = str3;
    }

    public static /* synthetic */ HalfStackCTARowData copy$default(HalfStackCTARowData halfStackCTARowData, MAAssetType mAAssetType, String str, String str2, String str3, int i, Object obj) {
        if ((i & 1) != 0) {
            mAAssetType = halfStackCTARowData.asset;
        }
        if ((i & 2) != 0) {
            str = halfStackCTARowData.text;
        }
        if ((i & 4) != 0) {
            str2 = halfStackCTARowData.textAccessibility;
        }
        if ((i & 8) != 0) {
            str3 = halfStackCTARowData.deepLink;
        }
        return halfStackCTARowData.copy(mAAssetType, str, str2, str3);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final MAAssetType getAsset() {
        return this.asset;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getText() {
        return this.text;
    }

    @NotNull
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getTextAccessibility() {
        return this.textAccessibility;
    }

    @NotNull
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getDeepLink() {
        return this.deepLink;
    }

    @NotNull
    public final HalfStackCTARowData copy(@NotNull MAAssetType asset, @NotNull String text, @NotNull String textAccessibility, @NotNull String deepLink) {
        Intrinsics.checkNotNullParameter(asset, "asset");
        Intrinsics.checkNotNullParameter(text, "text");
        Intrinsics.checkNotNullParameter(textAccessibility, "textAccessibility");
        Intrinsics.checkNotNullParameter(deepLink, "deepLink");
        return new HalfStackCTARowData(asset, text, textAccessibility, deepLink);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof HalfStackCTARowData)) {
            return false;
        }
        HalfStackCTARowData halfStackCTARowData = (HalfStackCTARowData) other;
        return Intrinsics.areEqual(this.asset, halfStackCTARowData.asset) && Intrinsics.areEqual(this.text, halfStackCTARowData.text) && Intrinsics.areEqual(this.textAccessibility, halfStackCTARowData.textAccessibility) && Intrinsics.areEqual(this.deepLink, halfStackCTARowData.deepLink);
    }

    @NotNull
    public final MAAssetType getAsset() {
        return this.asset;
    }

    @NotNull
    public final String getDeepLink() {
        return this.deepLink;
    }

    @NotNull
    public final String getText() {
        return this.text;
    }

    @NotNull
    public final String getTextAccessibility() {
        return this.textAccessibility;
    }

    public int hashCode() {
        return (((((this.asset.hashCode() * 31) + this.text.hashCode()) * 31) + this.textAccessibility.hashCode()) * 31) + this.deepLink.hashCode();
    }

    @NotNull
    public String toString() {
        return "HalfStackCTARowData(asset=" + this.asset + ", text=" + this.text + ", textAccessibility=" + this.textAccessibility + ", deepLink=" + this.deepLink + ")";
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(@NotNull Parcel dest, int flags) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeParcelable(this.asset, flags);
        dest.writeString(this.text);
        dest.writeString(this.textAccessibility);
        dest.writeString(this.deepLink);
    }
}
