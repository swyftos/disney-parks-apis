package com.disney.wdpro.ma.das.ui.booking.review_confirm.config;

import android.os.Parcel;
import android.os.Parcelable;
import com.disney.wdpro.ma.support.assets.MAAssetType;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.internal.url._UrlKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0003¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000f\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J'\u0010\u0011\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0003HÆ\u0001J\u0006\u0010\u0012\u001a\u00020\u0013J\u0013\u0010\u0014\u001a\u00020\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u0017HÖ\u0003J\t\u0010\u0018\u001a\u00020\u0013HÖ\u0001J\t\u0010\u0019\u001a\u00020\u0003HÖ\u0001J\u0016\u0010\u001a\u001a\u00020\u001b2\u0006\u0010\u001c\u001a\u00020\u001d2\u0006\u0010\u001e\u001a\u00020\u0013R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\n¨\u0006\u001f"}, d2 = {"Lcom/disney/wdpro/ma/das/ui/booking/review_confirm/config/DasReviewAndConfirmGuest;", "Landroid/os/Parcelable;", "id", _UrlKt.FRAGMENT_ENCODE_SET, "avatar", "Lcom/disney/wdpro/ma/support/assets/MAAssetType;", "name", "<init>", "(Ljava/lang/String;Lcom/disney/wdpro/ma/support/assets/MAAssetType;Ljava/lang/String;)V", "getId", "()Ljava/lang/String;", "getAvatar", "()Lcom/disney/wdpro/ma/support/assets/MAAssetType;", "getName", "component1", "component2", "component3", "copy", "describeContents", _UrlKt.FRAGMENT_ENCODE_SET, "equals", _UrlKt.FRAGMENT_ENCODE_SET, "other", _UrlKt.FRAGMENT_ENCODE_SET, "hashCode", "toString", "writeToParcel", _UrlKt.FRAGMENT_ENCODE_SET, "dest", "Landroid/os/Parcel;", "flags", "ma-das-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class DasReviewAndConfirmGuest implements Parcelable {

    @NotNull
    private final MAAssetType avatar;

    @NotNull
    private final String id;

    @NotNull
    private final String name;

    @NotNull
    public static final Parcelable.Creator<DasReviewAndConfirmGuest> CREATOR = new Creator();
    public static final int $stable = 8;

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final class Creator implements Parcelable.Creator<DasReviewAndConfirmGuest> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final DasReviewAndConfirmGuest createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new DasReviewAndConfirmGuest(parcel.readString(), parcel.readParcelable(DasReviewAndConfirmGuest.class.getClassLoader()), parcel.readString());
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final DasReviewAndConfirmGuest[] newArray(int i) {
            return new DasReviewAndConfirmGuest[i];
        }
    }

    public DasReviewAndConfirmGuest(@NotNull String str, @NotNull MAAssetType mAAssetType, @NotNull String str2) {
        Intrinsics.checkNotNullParameter(str, "id");
        Intrinsics.checkNotNullParameter(mAAssetType, "avatar");
        Intrinsics.checkNotNullParameter(str2, "name");
        this.id = str;
        this.avatar = mAAssetType;
        this.name = str2;
    }

    public static /* synthetic */ DasReviewAndConfirmGuest copy$default(DasReviewAndConfirmGuest dasReviewAndConfirmGuest, String str, MAAssetType mAAssetType, String str2, int i, Object obj) {
        if ((i & 1) != 0) {
            str = dasReviewAndConfirmGuest.id;
        }
        if ((i & 2) != 0) {
            mAAssetType = dasReviewAndConfirmGuest.avatar;
        }
        if ((i & 4) != 0) {
            str2 = dasReviewAndConfirmGuest.name;
        }
        return dasReviewAndConfirmGuest.copy(str, mAAssetType, str2);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getId() {
        return this.id;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final MAAssetType getAvatar() {
        return this.avatar;
    }

    @NotNull
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getName() {
        return this.name;
    }

    @NotNull
    public final DasReviewAndConfirmGuest copy(@NotNull String id, @NotNull MAAssetType avatar, @NotNull String name) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(avatar, "avatar");
        Intrinsics.checkNotNullParameter(name, "name");
        return new DasReviewAndConfirmGuest(id, avatar, name);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof DasReviewAndConfirmGuest)) {
            return false;
        }
        DasReviewAndConfirmGuest dasReviewAndConfirmGuest = (DasReviewAndConfirmGuest) other;
        return Intrinsics.areEqual(this.id, dasReviewAndConfirmGuest.id) && Intrinsics.areEqual(this.avatar, dasReviewAndConfirmGuest.avatar) && Intrinsics.areEqual(this.name, dasReviewAndConfirmGuest.name);
    }

    @NotNull
    public final MAAssetType getAvatar() {
        return this.avatar;
    }

    @NotNull
    public final String getId() {
        return this.id;
    }

    @NotNull
    public final String getName() {
        return this.name;
    }

    public int hashCode() {
        return (((this.id.hashCode() * 31) + this.avatar.hashCode()) * 31) + this.name.hashCode();
    }

    @NotNull
    public String toString() {
        return "DasReviewAndConfirmGuest(id=" + this.id + ", avatar=" + this.avatar + ", name=" + this.name + ")";
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(@NotNull Parcel dest, int flags) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeString(this.id);
        dest.writeParcelable(this.avatar, flags);
        dest.writeString(this.name);
    }
}
