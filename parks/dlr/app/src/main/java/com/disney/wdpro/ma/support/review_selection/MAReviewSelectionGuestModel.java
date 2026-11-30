package com.disney.wdpro.ma.support.review_selection;

import android.os.Parcel;
import android.os.Parcelable;
import com.disney.wdpro.ma.support.assets.MAAssetType;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes18.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\r\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B!\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000f\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0005HÆ\u0003J'\u0010\u0011\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0005HÆ\u0001J\u0006\u0010\u0012\u001a\u00020\u0013J\u0013\u0010\u0014\u001a\u00020\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u0017HÖ\u0003J\t\u0010\u0018\u001a\u00020\u0013HÖ\u0001J\t\u0010\u0019\u001a\u00020\u0005HÖ\u0001J\u0016\u0010\u001a\u001a\u00020\u001b2\u0006\u0010\u001c\u001a\u00020\u001d2\u0006\u0010\u001e\u001a\u00020\u0013R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\f¨\u0006\u001f"}, d2 = {"Lcom/disney/wdpro/ma/support/review_selection/MAReviewSelectionGuestModel;", "Landroid/os/Parcelable;", "guestImage", "Lcom/disney/wdpro/ma/support/assets/MAAssetType;", "displayedText", "", "accessibilityText", "<init>", "(Lcom/disney/wdpro/ma/support/assets/MAAssetType;Ljava/lang/String;Ljava/lang/String;)V", "getGuestImage", "()Lcom/disney/wdpro/ma/support/assets/MAAssetType;", "getDisplayedText", "()Ljava/lang/String;", "getAccessibilityText", "component1", "component2", "component3", "copy", "describeContents", "", "equals", "", "other", "", "hashCode", "toString", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "ma-review-selection_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class MAReviewSelectionGuestModel implements Parcelable {

    @NotNull
    public static final Parcelable.Creator<MAReviewSelectionGuestModel> CREATOR = new Creator();

    @NotNull
    private final String accessibilityText;

    @NotNull
    private final String displayedText;

    @NotNull
    private final MAAssetType guestImage;

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final class Creator implements Parcelable.Creator<MAReviewSelectionGuestModel> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final MAReviewSelectionGuestModel createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new MAReviewSelectionGuestModel(parcel.readParcelable(MAReviewSelectionGuestModel.class.getClassLoader()), parcel.readString(), parcel.readString());
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final MAReviewSelectionGuestModel[] newArray(int i) {
            return new MAReviewSelectionGuestModel[i];
        }
    }

    public MAReviewSelectionGuestModel(@NotNull MAAssetType mAAssetType, @NotNull String str, @NotNull String str2) {
        Intrinsics.checkNotNullParameter(mAAssetType, "guestImage");
        Intrinsics.checkNotNullParameter(str, "displayedText");
        Intrinsics.checkNotNullParameter(str2, "accessibilityText");
        this.guestImage = mAAssetType;
        this.displayedText = str;
        this.accessibilityText = str2;
    }

    public static /* synthetic */ MAReviewSelectionGuestModel copy$default(MAReviewSelectionGuestModel mAReviewSelectionGuestModel, MAAssetType mAAssetType, String str, String str2, int i, Object obj) {
        if ((i & 1) != 0) {
            mAAssetType = mAReviewSelectionGuestModel.guestImage;
        }
        if ((i & 2) != 0) {
            str = mAReviewSelectionGuestModel.displayedText;
        }
        if ((i & 4) != 0) {
            str2 = mAReviewSelectionGuestModel.accessibilityText;
        }
        return mAReviewSelectionGuestModel.copy(mAAssetType, str, str2);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final MAAssetType getGuestImage() {
        return this.guestImage;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getDisplayedText() {
        return this.displayedText;
    }

    @NotNull
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getAccessibilityText() {
        return this.accessibilityText;
    }

    @NotNull
    public final MAReviewSelectionGuestModel copy(@NotNull MAAssetType guestImage, @NotNull String displayedText, @NotNull String accessibilityText) {
        Intrinsics.checkNotNullParameter(guestImage, "guestImage");
        Intrinsics.checkNotNullParameter(displayedText, "displayedText");
        Intrinsics.checkNotNullParameter(accessibilityText, "accessibilityText");
        return new MAReviewSelectionGuestModel(guestImage, displayedText, accessibilityText);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof MAReviewSelectionGuestModel)) {
            return false;
        }
        MAReviewSelectionGuestModel mAReviewSelectionGuestModel = (MAReviewSelectionGuestModel) other;
        return Intrinsics.areEqual(this.guestImage, mAReviewSelectionGuestModel.guestImage) && Intrinsics.areEqual(this.displayedText, mAReviewSelectionGuestModel.displayedText) && Intrinsics.areEqual(this.accessibilityText, mAReviewSelectionGuestModel.accessibilityText);
    }

    @NotNull
    public final String getAccessibilityText() {
        return this.accessibilityText;
    }

    @NotNull
    public final String getDisplayedText() {
        return this.displayedText;
    }

    @NotNull
    public final MAAssetType getGuestImage() {
        return this.guestImage;
    }

    public int hashCode() {
        return (((this.guestImage.hashCode() * 31) + this.displayedText.hashCode()) * 31) + this.accessibilityText.hashCode();
    }

    @NotNull
    public String toString() {
        return "MAReviewSelectionGuestModel(guestImage=" + this.guestImage + ", displayedText=" + this.displayedText + ", accessibilityText=" + this.accessibilityText + ")";
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(@NotNull Parcel dest, int flags) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeParcelable(this.guestImage, flags);
        dest.writeString(this.displayedText);
        dest.writeString(this.accessibilityText);
    }

    public /* synthetic */ MAReviewSelectionGuestModel(MAAssetType mAAssetType, String str, String str2, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(mAAssetType, str, (i & 4) != 0 ? "" : str2);
    }
}
