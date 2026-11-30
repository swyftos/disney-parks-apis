package com.disney.wdpro.ma.orion.ui.party.confirm.v2.navigation;

import android.os.Parcel;
import android.os.Parcelable;
import com.disney.wdpro.ma.support.assets.MAAssetType;
import java.time.LocalDate;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0007HÆ\u0003J'\u0010\u0013\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0007HÆ\u0001J\u0006\u0010\u0014\u001a\u00020\u0015J\u0013\u0010\u0016\u001a\u00020\u00172\b\u0010\u0018\u001a\u0004\u0018\u00010\u0019HÖ\u0003J\t\u0010\u001a\u001a\u00020\u0015HÖ\u0001J\t\u0010\u001b\u001a\u00020\u0005HÖ\u0001J\u0016\u0010\u001c\u001a\u00020\u001d2\u0006\u0010\u001e\u001a\u00020\u001f2\u0006\u0010 \u001a\u00020\u0015R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000f¨\u0006!"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/party/confirm/v2/navigation/ProductHeaderDataRaw;", "Landroid/os/Parcelable;", "asset", "Lcom/disney/wdpro/ma/support/assets/MAAssetType;", "title", "", "date", "Ljava/time/LocalDate;", "<init>", "(Lcom/disney/wdpro/ma/support/assets/MAAssetType;Ljava/lang/String;Ljava/time/LocalDate;)V", "getAsset", "()Lcom/disney/wdpro/ma/support/assets/MAAssetType;", "getTitle", "()Ljava/lang/String;", "getDate", "()Ljava/time/LocalDate;", "component1", "component2", "component3", "copy", "describeContents", "", "equals", "", "other", "", "hashCode", "toString", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class ProductHeaderDataRaw implements Parcelable {
    public static final int $stable = 8;

    @NotNull
    public static final Parcelable.Creator<ProductHeaderDataRaw> CREATOR = new Creator();

    @NotNull
    private final MAAssetType asset;

    @NotNull
    private final LocalDate date;

    @NotNull
    private final String title;

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final class Creator implements Parcelable.Creator<ProductHeaderDataRaw> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final ProductHeaderDataRaw createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new ProductHeaderDataRaw(parcel.readParcelable(ProductHeaderDataRaw.class.getClassLoader()), parcel.readString(), (LocalDate) parcel.readSerializable());
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final ProductHeaderDataRaw[] newArray(int i) {
            return new ProductHeaderDataRaw[i];
        }
    }

    public ProductHeaderDataRaw(@NotNull MAAssetType mAAssetType, @NotNull String str, @NotNull LocalDate localDate) {
        Intrinsics.checkNotNullParameter(mAAssetType, "asset");
        Intrinsics.checkNotNullParameter(str, "title");
        Intrinsics.checkNotNullParameter(localDate, "date");
        this.asset = mAAssetType;
        this.title = str;
        this.date = localDate;
    }

    public static /* synthetic */ ProductHeaderDataRaw copy$default(ProductHeaderDataRaw productHeaderDataRaw, MAAssetType mAAssetType, String str, LocalDate localDate, int i, Object obj) {
        if ((i & 1) != 0) {
            mAAssetType = productHeaderDataRaw.asset;
        }
        if ((i & 2) != 0) {
            str = productHeaderDataRaw.title;
        }
        if ((i & 4) != 0) {
            localDate = productHeaderDataRaw.date;
        }
        return productHeaderDataRaw.copy(mAAssetType, str, localDate);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final MAAssetType getAsset() {
        return this.asset;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getTitle() {
        return this.title;
    }

    @NotNull
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final LocalDate getDate() {
        return this.date;
    }

    @NotNull
    public final ProductHeaderDataRaw copy(@NotNull MAAssetType asset, @NotNull String title, @NotNull LocalDate date) {
        Intrinsics.checkNotNullParameter(asset, "asset");
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(date, "date");
        return new ProductHeaderDataRaw(asset, title, date);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ProductHeaderDataRaw)) {
            return false;
        }
        ProductHeaderDataRaw productHeaderDataRaw = (ProductHeaderDataRaw) other;
        return Intrinsics.areEqual(this.asset, productHeaderDataRaw.asset) && Intrinsics.areEqual(this.title, productHeaderDataRaw.title) && Intrinsics.areEqual(this.date, productHeaderDataRaw.date);
    }

    @NotNull
    public final MAAssetType getAsset() {
        return this.asset;
    }

    @NotNull
    public final LocalDate getDate() {
        return this.date;
    }

    @NotNull
    public final String getTitle() {
        return this.title;
    }

    public int hashCode() {
        return (((this.asset.hashCode() * 31) + this.title.hashCode()) * 31) + this.date.hashCode();
    }

    @NotNull
    public String toString() {
        return "ProductHeaderDataRaw(asset=" + this.asset + ", title=" + this.title + ", date=" + this.date + ")";
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(@NotNull Parcel dest, int flags) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeParcelable(this.asset, flags);
        dest.writeString(this.title);
        dest.writeSerializable(this.date);
    }
}
