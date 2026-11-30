package com.disney.wdpro.ma.orion.domain.repositories.offer;

import android.os.Parcel;
import android.os.Parcelable;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes9.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u000b\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0006\u0010\u000f\u001a\u00020\u0005J\u0013\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0013HÖ\u0003J\t\u0010\u0014\u001a\u00020\u0005HÖ\u0001J\t\u0010\u0015\u001a\u00020\u0003HÖ\u0001J\u0016\u0010\u0016\u001a\u00020\u00172\u0006\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u001b"}, d2 = {"Lcom/disney/wdpro/ma/orion/domain/repositories/offer/PartyMix;", "Landroid/os/Parcelable;", "ageGroup", "", "quantity", "", "<init>", "(Ljava/lang/String;I)V", "getAgeGroup", "()Ljava/lang/String;", "getQuantity", "()I", "component1", "component2", "copy", "describeContents", "equals", "", "other", "", "hashCode", "toString", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "orion-domain_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class PartyMix implements Parcelable {

    @NotNull
    public static final Parcelable.Creator<PartyMix> CREATOR = new Creator();

    @NotNull
    private final String ageGroup;
    private final int quantity;

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final class Creator implements Parcelable.Creator<PartyMix> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final PartyMix createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new PartyMix(parcel.readString(), parcel.readInt());
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final PartyMix[] newArray(int i) {
            return new PartyMix[i];
        }
    }

    public PartyMix(@NotNull String str, int i) {
        Intrinsics.checkNotNullParameter(str, "ageGroup");
        this.ageGroup = str;
        this.quantity = i;
    }

    public static /* synthetic */ PartyMix copy$default(PartyMix partyMix, String str, int i, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = partyMix.ageGroup;
        }
        if ((i2 & 2) != 0) {
            i = partyMix.quantity;
        }
        return partyMix.copy(str, i);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getAgeGroup() {
        return this.ageGroup;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final int getQuantity() {
        return this.quantity;
    }

    @NotNull
    public final PartyMix copy(@NotNull String ageGroup, int quantity) {
        Intrinsics.checkNotNullParameter(ageGroup, "ageGroup");
        return new PartyMix(ageGroup, quantity);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PartyMix)) {
            return false;
        }
        PartyMix partyMix = (PartyMix) other;
        return Intrinsics.areEqual(this.ageGroup, partyMix.ageGroup) && this.quantity == partyMix.quantity;
    }

    @NotNull
    public final String getAgeGroup() {
        return this.ageGroup;
    }

    public final int getQuantity() {
        return this.quantity;
    }

    public int hashCode() {
        return (this.ageGroup.hashCode() * 31) + Integer.hashCode(this.quantity);
    }

    @NotNull
    public String toString() {
        return "PartyMix(ageGroup=" + this.ageGroup + ", quantity=" + this.quantity + ")";
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(@NotNull Parcel dest, int flags) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeString(this.ageGroup);
        dest.writeInt(this.quantity);
    }
}
