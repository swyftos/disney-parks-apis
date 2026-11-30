package com.disney.wdpro.photopasslib.ar_plus.lens.presentation.ui.models;

import android.os.Parcel;
import android.os.Parcelable;
import com.disney.wdpro.photopass.services.dto.CBAffiliationTag;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes22.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B#\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\u0007\u0010\bJ\u000b\u0010\u000e\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010\u000f\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u0010\u001a\u0004\u0018\u00010\u0006HÆ\u0003J+\u0010\u0011\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006HÆ\u0001J\u0006\u0010\u0012\u001a\u00020\u0013J\u0013\u0010\u0014\u001a\u00020\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u0017HÖ\u0003J\t\u0010\u0018\u001a\u00020\u0013HÖ\u0001J\t\u0010\u0019\u001a\u00020\u0003HÖ\u0001J\u0016\u0010\u001a\u001a\u00020\u001b2\u0006\u0010\u001c\u001a\u00020\u001d2\u0006\u0010\u001e\u001a\u00020\u0013R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\nR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\r¨\u0006\u001f"}, d2 = {"Lcom/disney/wdpro/photopasslib/ar_plus/lens/presentation/ui/models/ShowUnderAgeView;", "Lcom/disney/wdpro/photopasslib/ar_plus/lens/presentation/ui/models/ARPlusLensInfoDrawerState;", "title", "", "image", "affiliationTag", "Lcom/disney/wdpro/photopass/services/dto/CBAffiliationTag;", "<init>", "(Ljava/lang/String;Ljava/lang/String;Lcom/disney/wdpro/photopass/services/dto/CBAffiliationTag;)V", "getTitle", "()Ljava/lang/String;", "getImage", "getAffiliationTag", "()Lcom/disney/wdpro/photopass/services/dto/CBAffiliationTag;", "component1", "component2", "component3", "copy", "describeContents", "", "equals", "", "other", "", "hashCode", "toString", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "photopass_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class ShowUnderAgeView implements ARPlusLensInfoDrawerState {

    @Nullable
    private final CBAffiliationTag affiliationTag;

    @NotNull
    private final String image;

    @Nullable
    private final String title;

    @NotNull
    public static final Parcelable.Creator<ShowUnderAgeView> CREATOR = new Creator();
    public static final int $stable = 8;

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final class Creator implements Parcelable.Creator<ShowUnderAgeView> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final ShowUnderAgeView createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new ShowUnderAgeView(parcel.readString(), parcel.readString(), parcel.readSerializable());
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final ShowUnderAgeView[] newArray(int i) {
            return new ShowUnderAgeView[i];
        }
    }

    public ShowUnderAgeView(@Nullable String str, @NotNull String str2, @Nullable CBAffiliationTag cBAffiliationTag) {
        Intrinsics.checkNotNullParameter(str2, "image");
        this.title = str;
        this.image = str2;
        this.affiliationTag = cBAffiliationTag;
    }

    public static /* synthetic */ ShowUnderAgeView copy$default(ShowUnderAgeView showUnderAgeView, String str, String str2, CBAffiliationTag cBAffiliationTag, int i, Object obj) {
        if ((i & 1) != 0) {
            str = showUnderAgeView.title;
        }
        if ((i & 2) != 0) {
            str2 = showUnderAgeView.image;
        }
        if ((i & 4) != 0) {
            cBAffiliationTag = showUnderAgeView.affiliationTag;
        }
        return showUnderAgeView.copy(str, str2, cBAffiliationTag);
    }

    @Nullable
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getTitle() {
        return this.title;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getImage() {
        return this.image;
    }

    @Nullable
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final CBAffiliationTag getAffiliationTag() {
        return this.affiliationTag;
    }

    @NotNull
    public final ShowUnderAgeView copy(@Nullable String title, @NotNull String image, @Nullable CBAffiliationTag affiliationTag) {
        Intrinsics.checkNotNullParameter(image, "image");
        return new ShowUnderAgeView(title, image, affiliationTag);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ShowUnderAgeView)) {
            return false;
        }
        ShowUnderAgeView showUnderAgeView = (ShowUnderAgeView) other;
        return Intrinsics.areEqual(this.title, showUnderAgeView.title) && Intrinsics.areEqual(this.image, showUnderAgeView.image) && Intrinsics.areEqual(this.affiliationTag, showUnderAgeView.affiliationTag);
    }

    @Nullable
    public final CBAffiliationTag getAffiliationTag() {
        return this.affiliationTag;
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
        int iHashCode = (((str == null ? 0 : str.hashCode()) * 31) + this.image.hashCode()) * 31;
        CBAffiliationTag cBAffiliationTag = this.affiliationTag;
        return iHashCode + (cBAffiliationTag != null ? cBAffiliationTag.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "ShowUnderAgeView(title=" + this.title + ", image=" + this.image + ", affiliationTag=" + this.affiliationTag + ")";
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(@NotNull Parcel dest, int flags) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeString(this.title);
        dest.writeString(this.image);
        dest.writeSerializable(this.affiliationTag);
    }
}
