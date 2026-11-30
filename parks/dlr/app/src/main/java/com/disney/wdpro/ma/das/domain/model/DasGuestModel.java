package com.disney.wdpro.ma.das.domain.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.disney.wdpro.itinerary_cache.analytics.ItineraryCacheAnalyticsUtils;
import com.disney.wdpro.ma.support.assets.MAAssetType;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes4.dex */
@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0012\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0087\b\u0018\u00002\u00020\u0001:\u0001)B9\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u0006\u0010\t\u001a\u00020\b\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u000b¢\u0006\u0004\b\f\u0010\rJ\t\u0010\u0016\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0017\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0018\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0019\u001a\u00020\bHÆ\u0003J\t\u0010\u001a\u001a\u00020\bHÆ\u0003J\u000b\u0010\u001b\u001a\u0004\u0018\u00010\u000bHÆ\u0003JG\u0010\u001c\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\b2\b\b\u0002\u0010\t\u001a\u00020\b2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u000bHÆ\u0001J\u0006\u0010\u001d\u001a\u00020\u001eJ\u0013\u0010\u001f\u001a\u00020\b2\b\u0010 \u001a\u0004\u0018\u00010!HÖ\u0003J\t\u0010\"\u001a\u00020\u001eHÖ\u0001J\t\u0010#\u001a\u00020\u0003HÖ\u0001J\u0016\u0010$\u001a\u00020%2\u0006\u0010&\u001a\u00020'2\u0006\u0010(\u001a\u00020\u001eR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u000fR\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\u0013R\u0011\u0010\t\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\u0013R\u0013\u0010\n\u001a\u0004\u0018\u00010\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015¨\u0006*"}, d2 = {"Lcom/disney/wdpro/ma/das/domain/model/DasGuestModel;", "Landroid/os/Parcelable;", "guestId", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "guestImage", "Lcom/disney/wdpro/ma/support/assets/MAAssetType;", "displayedText", "isDasPrimary", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "isAccountHolder", "admissionType", "Lcom/disney/wdpro/ma/das/domain/model/DasGuestModel$AdmissionType;", "<init>", "(Ljava/lang/String;Lcom/disney/wdpro/ma/support/assets/MAAssetType;Ljava/lang/String;ZZLcom/disney/wdpro/ma/das/domain/model/DasGuestModel$AdmissionType;)V", "getGuestId", "()Ljava/lang/String;", "getGuestImage", "()Lcom/disney/wdpro/ma/support/assets/MAAssetType;", "getDisplayedText", "()Z", "getAdmissionType", "()Lcom/disney/wdpro/ma/das/domain/model/DasGuestModel$AdmissionType;", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "describeContents", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "equals", "other", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "hashCode", "toString", "writeToParcel", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "dest", "Landroid/os/Parcel;", "flags", "AdmissionType", "ma-das-domain_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class DasGuestModel implements Parcelable {

    @NotNull
    public static final Parcelable.Creator<DasGuestModel> CREATOR = new Creator();

    @Nullable
    private final AdmissionType admissionType;

    @NotNull
    private final String displayedText;

    @NotNull
    private final String guestId;

    @NotNull
    private final MAAssetType guestImage;
    private final boolean isAccountHolder;
    private final boolean isDasPrimary;

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, d2 = {"Lcom/disney/wdpro/ma/das/domain/model/DasGuestModel$AdmissionType;", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "<init>", "(Ljava/lang/String;I)V", "TICKET", "PASS", "SPECIAL_EVENT", "ma-das-domain_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public enum AdmissionType {
        TICKET,
        PASS,
        SPECIAL_EVENT;

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

        @NotNull
        public static EnumEntries<AdmissionType> getEntries() {
            return $ENTRIES;
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final class Creator implements Parcelable.Creator<DasGuestModel> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final DasGuestModel createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            String string = parcel.readString();
            MAAssetType parcelable = parcel.readParcelable(DasGuestModel.class.getClassLoader());
            String string2 = parcel.readString();
            boolean z = false;
            if (parcel.readInt() != 0) {
                z = true;
            }
            return new DasGuestModel(string, parcelable, string2, z, parcel.readInt() != 0, parcel.readInt() == 0 ? null : AdmissionType.valueOf(parcel.readString()));
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final DasGuestModel[] newArray(int i) {
            return new DasGuestModel[i];
        }
    }

    public DasGuestModel(@NotNull String str, @NotNull MAAssetType mAAssetType, @NotNull String str2, boolean z, boolean z2, @Nullable AdmissionType admissionType) {
        Intrinsics.checkNotNullParameter(str, "guestId");
        Intrinsics.checkNotNullParameter(mAAssetType, "guestImage");
        Intrinsics.checkNotNullParameter(str2, "displayedText");
        this.guestId = str;
        this.guestImage = mAAssetType;
        this.displayedText = str2;
        this.isDasPrimary = z;
        this.isAccountHolder = z2;
        this.admissionType = admissionType;
    }

    public static /* synthetic */ DasGuestModel copy$default(DasGuestModel dasGuestModel, String str, MAAssetType mAAssetType, String str2, boolean z, boolean z2, AdmissionType admissionType, int i, Object obj) {
        if ((i & 1) != 0) {
            str = dasGuestModel.guestId;
        }
        if ((i & 2) != 0) {
            mAAssetType = dasGuestModel.guestImage;
        }
        if ((i & 4) != 0) {
            str2 = dasGuestModel.displayedText;
        }
        if ((i & 8) != 0) {
            z = dasGuestModel.isDasPrimary;
        }
        if ((i & 16) != 0) {
            z2 = dasGuestModel.isAccountHolder;
        }
        if ((i & 32) != 0) {
            admissionType = dasGuestModel.admissionType;
        }
        boolean z3 = z2;
        AdmissionType admissionType2 = admissionType;
        return dasGuestModel.copy(str, mAAssetType, str2, z, z3, admissionType2);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getGuestId() {
        return this.guestId;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final MAAssetType getGuestImage() {
        return this.guestImage;
    }

    @NotNull
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getDisplayedText() {
        return this.displayedText;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final boolean getIsDasPrimary() {
        return this.isDasPrimary;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final boolean getIsAccountHolder() {
        return this.isAccountHolder;
    }

    @Nullable
    /* JADX INFO: renamed from: component6, reason: from getter */
    public final AdmissionType getAdmissionType() {
        return this.admissionType;
    }

    @NotNull
    public final DasGuestModel copy(@NotNull String guestId, @NotNull MAAssetType guestImage, @NotNull String displayedText, boolean isDasPrimary, boolean isAccountHolder, @Nullable AdmissionType admissionType) {
        Intrinsics.checkNotNullParameter(guestId, "guestId");
        Intrinsics.checkNotNullParameter(guestImage, "guestImage");
        Intrinsics.checkNotNullParameter(displayedText, "displayedText");
        return new DasGuestModel(guestId, guestImage, displayedText, isDasPrimary, isAccountHolder, admissionType);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof DasGuestModel)) {
            return false;
        }
        DasGuestModel dasGuestModel = (DasGuestModel) other;
        return Intrinsics.areEqual(this.guestId, dasGuestModel.guestId) && Intrinsics.areEqual(this.guestImage, dasGuestModel.guestImage) && Intrinsics.areEqual(this.displayedText, dasGuestModel.displayedText) && this.isDasPrimary == dasGuestModel.isDasPrimary && this.isAccountHolder == dasGuestModel.isAccountHolder && this.admissionType == dasGuestModel.admissionType;
    }

    @Nullable
    public final AdmissionType getAdmissionType() {
        return this.admissionType;
    }

    @NotNull
    public final String getDisplayedText() {
        return this.displayedText;
    }

    @NotNull
    public final String getGuestId() {
        return this.guestId;
    }

    @NotNull
    public final MAAssetType getGuestImage() {
        return this.guestImage;
    }

    public int hashCode() {
        int iHashCode = ((((((((this.guestId.hashCode() * 31) + this.guestImage.hashCode()) * 31) + this.displayedText.hashCode()) * 31) + Boolean.hashCode(this.isDasPrimary)) * 31) + Boolean.hashCode(this.isAccountHolder)) * 31;
        AdmissionType admissionType = this.admissionType;
        return iHashCode + (admissionType == null ? 0 : admissionType.hashCode());
    }

    public final boolean isAccountHolder() {
        return this.isAccountHolder;
    }

    public final boolean isDasPrimary() {
        return this.isDasPrimary;
    }

    @NotNull
    public String toString() {
        return "DasGuestModel(guestId=" + this.guestId + ", guestImage=" + this.guestImage + ", displayedText=" + this.displayedText + ", isDasPrimary=" + this.isDasPrimary + ", isAccountHolder=" + this.isAccountHolder + ", admissionType=" + this.admissionType + ")";
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(@NotNull Parcel dest, int flags) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeString(this.guestId);
        dest.writeParcelable(this.guestImage, flags);
        dest.writeString(this.displayedText);
        dest.writeInt(this.isDasPrimary ? 1 : 0);
        dest.writeInt(this.isAccountHolder ? 1 : 0);
        AdmissionType admissionType = this.admissionType;
        if (admissionType == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeString(admissionType.name());
        }
    }
}
