package com.disney.wdpro.photopasslib.ar_plus.lens.presentation.ui.models;

import android.os.Parcel;
import android.os.Parcelable;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes22.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\r\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B#\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\u000b\u0010\f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\r\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J+\u0010\u000f\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0003HÆ\u0001J\u0006\u0010\u0010\u001a\u00020\u0011J\u0013\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0015HÖ\u0003J\t\u0010\u0016\u001a\u00020\u0011HÖ\u0001J\t\u0010\u0017\u001a\u00020\u0003HÖ\u0001J\u0016\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u001b2\u0006\u0010\u001c\u001a\u00020\u0011R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\tR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\t¨\u0006\u001d"}, d2 = {"Lcom/disney/wdpro/photopasslib/ar_plus/lens/presentation/ui/models/ShowBipaJurisdictionRestrictionView;", "Lcom/disney/wdpro/photopasslib/ar_plus/lens/presentation/ui/models/ARPlusLensInfoDrawerState;", "title", "", "description", "image", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getTitle", "()Ljava/lang/String;", "getDescription", "getImage", "component1", "component2", "component3", "copy", "describeContents", "", "equals", "", "other", "", "hashCode", "toString", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "photopass_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class ShowBipaJurisdictionRestrictionView implements ARPlusLensInfoDrawerState {

    @Nullable
    private final String description;

    @NotNull
    private final String image;

    @Nullable
    private final String title;

    @NotNull
    public static final Parcelable.Creator<ShowBipaJurisdictionRestrictionView> CREATOR = new Creator();
    public static final int $stable = 8;

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final class Creator implements Parcelable.Creator<ShowBipaJurisdictionRestrictionView> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final ShowBipaJurisdictionRestrictionView createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new ShowBipaJurisdictionRestrictionView(parcel.readString(), parcel.readString(), parcel.readString());
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final ShowBipaJurisdictionRestrictionView[] newArray(int i) {
            return new ShowBipaJurisdictionRestrictionView[i];
        }
    }

    public ShowBipaJurisdictionRestrictionView(@Nullable String str, @Nullable String str2, @NotNull String str3) {
        Intrinsics.checkNotNullParameter(str3, "image");
        this.title = str;
        this.description = str2;
        this.image = str3;
    }

    public static /* synthetic */ ShowBipaJurisdictionRestrictionView copy$default(ShowBipaJurisdictionRestrictionView showBipaJurisdictionRestrictionView, String str, String str2, String str3, int i, Object obj) {
        if ((i & 1) != 0) {
            str = showBipaJurisdictionRestrictionView.title;
        }
        if ((i & 2) != 0) {
            str2 = showBipaJurisdictionRestrictionView.description;
        }
        if ((i & 4) != 0) {
            str3 = showBipaJurisdictionRestrictionView.image;
        }
        return showBipaJurisdictionRestrictionView.copy(str, str2, str3);
    }

    @Nullable
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getTitle() {
        return this.title;
    }

    @Nullable
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getDescription() {
        return this.description;
    }

    @NotNull
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getImage() {
        return this.image;
    }

    @NotNull
    public final ShowBipaJurisdictionRestrictionView copy(@Nullable String title, @Nullable String description, @NotNull String image) {
        Intrinsics.checkNotNullParameter(image, "image");
        return new ShowBipaJurisdictionRestrictionView(title, description, image);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ShowBipaJurisdictionRestrictionView)) {
            return false;
        }
        ShowBipaJurisdictionRestrictionView showBipaJurisdictionRestrictionView = (ShowBipaJurisdictionRestrictionView) other;
        return Intrinsics.areEqual(this.title, showBipaJurisdictionRestrictionView.title) && Intrinsics.areEqual(this.description, showBipaJurisdictionRestrictionView.description) && Intrinsics.areEqual(this.image, showBipaJurisdictionRestrictionView.image);
    }

    @Nullable
    public final String getDescription() {
        return this.description;
    }

    @NotNull
    public final String getImage() {
        return this.image;
    }

    @Nullable
    public final String getTitle() {
        return this.title;
    }

    public int hashCode() {
        String str = this.title;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.description;
        return ((iHashCode + (str2 != null ? str2.hashCode() : 0)) * 31) + this.image.hashCode();
    }

    @NotNull
    public String toString() {
        return "ShowBipaJurisdictionRestrictionView(title=" + this.title + ", description=" + this.description + ", image=" + this.image + ")";
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(@NotNull Parcel dest, int flags) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeString(this.title);
        dest.writeString(this.description);
        dest.writeString(this.image);
    }
}
