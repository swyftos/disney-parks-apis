package com.disney.wdpro.ma.orion.ui.pam_party_model.config;

import android.os.Parcel;
import android.os.Parcelable;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0006\u0010\n\u001a\u00020\u000bJ\u0013\u0010\f\u001a\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u000fHÖ\u0003J\t\u0010\u0010\u001a\u00020\u000bHÖ\u0001J\t\u0010\u0011\u001a\u00020\u0012HÖ\u0001J\u0016\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u000bR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0018"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/pam_party_model/config/PamPurchasedPartyModalNavData;", "Landroid/os/Parcelable;", "experienceType", "Lcom/disney/wdpro/ma/orion/ui/pam_party_model/config/PamPurchasedPartyType;", "<init>", "(Lcom/disney/wdpro/ma/orion/ui/pam_party_model/config/PamPurchasedPartyType;)V", "getExperienceType", "()Lcom/disney/wdpro/ma/orion/ui/pam_party_model/config/PamPurchasedPartyType;", "component1", "copy", "describeContents", "", "equals", "", "other", "", "hashCode", "toString", "", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class PamPurchasedPartyModalNavData implements Parcelable {
    public static final int $stable = 8;

    @NotNull
    public static final Parcelable.Creator<PamPurchasedPartyModalNavData> CREATOR = new Creator();

    @NotNull
    private final PamPurchasedPartyType experienceType;

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final class Creator implements Parcelable.Creator<PamPurchasedPartyModalNavData> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final PamPurchasedPartyModalNavData createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new PamPurchasedPartyModalNavData((PamPurchasedPartyType) parcel.readParcelable(PamPurchasedPartyModalNavData.class.getClassLoader()));
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final PamPurchasedPartyModalNavData[] newArray(int i) {
            return new PamPurchasedPartyModalNavData[i];
        }
    }

    public PamPurchasedPartyModalNavData(@NotNull PamPurchasedPartyType pamPurchasedPartyType) {
        Intrinsics.checkNotNullParameter(pamPurchasedPartyType, "experienceType");
        this.experienceType = pamPurchasedPartyType;
    }

    public static /* synthetic */ PamPurchasedPartyModalNavData copy$default(PamPurchasedPartyModalNavData pamPurchasedPartyModalNavData, PamPurchasedPartyType pamPurchasedPartyType, int i, Object obj) {
        if ((i & 1) != 0) {
            pamPurchasedPartyType = pamPurchasedPartyModalNavData.experienceType;
        }
        return pamPurchasedPartyModalNavData.copy(pamPurchasedPartyType);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final PamPurchasedPartyType getExperienceType() {
        return this.experienceType;
    }

    @NotNull
    public final PamPurchasedPartyModalNavData copy(@NotNull PamPurchasedPartyType experienceType) {
        Intrinsics.checkNotNullParameter(experienceType, "experienceType");
        return new PamPurchasedPartyModalNavData(experienceType);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof PamPurchasedPartyModalNavData) && Intrinsics.areEqual(this.experienceType, ((PamPurchasedPartyModalNavData) other).experienceType);
    }

    @NotNull
    public final PamPurchasedPartyType getExperienceType() {
        return this.experienceType;
    }

    public int hashCode() {
        return this.experienceType.hashCode();
    }

    @NotNull
    public String toString() {
        return "PamPurchasedPartyModalNavData(experienceType=" + this.experienceType + ")";
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(@NotNull Parcel dest, int flags) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeParcelable(this.experienceType, flags);
    }
}
