package com.disney.wdpro.ma.orion.ui.purchased_entitlement_modal.config;

import android.os.Parcel;
import android.os.Parcelable;
import com.disney.wdpro.ma.support.assets.MAAssetType;
import com.disney.wdpro.opp.dine.data.services.order.model.GuestMetadata;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B/\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\b\u0010\tJ\u000b\u0010\u0010\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0011\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0012\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0013\u001a\u0004\u0018\u00010\u0007HÆ\u0003J9\u0010\u0014\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÆ\u0001J\u0006\u0010\u0015\u001a\u00020\u0016J\u0013\u0010\u0017\u001a\u00020\u00182\b\u0010\u0019\u001a\u0004\u0018\u00010\u001aHÖ\u0003J\t\u0010\u001b\u001a\u00020\u0016HÖ\u0001J\t\u0010\u001c\u001a\u00020\u0003HÖ\u0001J\u0016\u0010\u001d\u001a\u00020\u001e2\u0006\u0010\u001f\u001a\u00020 2\u0006\u0010!\u001a\u00020\u0016R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u000bR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000bR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000f¨\u0006\""}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/purchased_entitlement_modal/config/JamModifiableGuests;", "Landroid/os/Parcelable;", GuestMetadata.FIRST_NAME, "", GuestMetadata.LAST_NAME, "displayName", "guestAvatars", "Lcom/disney/wdpro/ma/support/assets/MAAssetType;", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/disney/wdpro/ma/support/assets/MAAssetType;)V", "getFirstName", "()Ljava/lang/String;", "getLastName", "getDisplayName", "getGuestAvatars", "()Lcom/disney/wdpro/ma/support/assets/MAAssetType;", "component1", "component2", "component3", "component4", "copy", "describeContents", "", "equals", "", "other", "", "hashCode", "toString", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class JamModifiableGuests implements Parcelable {
    public static final int $stable = 8;

    @NotNull
    public static final Parcelable.Creator<JamModifiableGuests> CREATOR = new Creator();

    @Nullable
    private final String displayName;

    @Nullable
    private final String firstName;

    @Nullable
    private final MAAssetType guestAvatars;

    @Nullable
    private final String lastName;

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final class Creator implements Parcelable.Creator<JamModifiableGuests> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final JamModifiableGuests createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new JamModifiableGuests(parcel.readString(), parcel.readString(), parcel.readString(), parcel.readParcelable(JamModifiableGuests.class.getClassLoader()));
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final JamModifiableGuests[] newArray(int i) {
            return new JamModifiableGuests[i];
        }
    }

    public JamModifiableGuests(@Nullable String str, @Nullable String str2, @Nullable String str3, @Nullable MAAssetType mAAssetType) {
        this.firstName = str;
        this.lastName = str2;
        this.displayName = str3;
        this.guestAvatars = mAAssetType;
    }

    public static /* synthetic */ JamModifiableGuests copy$default(JamModifiableGuests jamModifiableGuests, String str, String str2, String str3, MAAssetType mAAssetType, int i, Object obj) {
        if ((i & 1) != 0) {
            str = jamModifiableGuests.firstName;
        }
        if ((i & 2) != 0) {
            str2 = jamModifiableGuests.lastName;
        }
        if ((i & 4) != 0) {
            str3 = jamModifiableGuests.displayName;
        }
        if ((i & 8) != 0) {
            mAAssetType = jamModifiableGuests.guestAvatars;
        }
        return jamModifiableGuests.copy(str, str2, str3, mAAssetType);
    }

    @Nullable
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getFirstName() {
        return this.firstName;
    }

    @Nullable
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getLastName() {
        return this.lastName;
    }

    @Nullable
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getDisplayName() {
        return this.displayName;
    }

    @Nullable
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final MAAssetType getGuestAvatars() {
        return this.guestAvatars;
    }

    @NotNull
    public final JamModifiableGuests copy(@Nullable String firstName, @Nullable String lastName, @Nullable String displayName, @Nullable MAAssetType guestAvatars) {
        return new JamModifiableGuests(firstName, lastName, displayName, guestAvatars);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof JamModifiableGuests)) {
            return false;
        }
        JamModifiableGuests jamModifiableGuests = (JamModifiableGuests) other;
        return Intrinsics.areEqual(this.firstName, jamModifiableGuests.firstName) && Intrinsics.areEqual(this.lastName, jamModifiableGuests.lastName) && Intrinsics.areEqual(this.displayName, jamModifiableGuests.displayName) && Intrinsics.areEqual(this.guestAvatars, jamModifiableGuests.guestAvatars);
    }

    @Nullable
    public final String getDisplayName() {
        return this.displayName;
    }

    @Nullable
    public final String getFirstName() {
        return this.firstName;
    }

    @Nullable
    public final MAAssetType getGuestAvatars() {
        return this.guestAvatars;
    }

    @Nullable
    public final String getLastName() {
        return this.lastName;
    }

    public int hashCode() {
        String str = this.firstName;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.lastName;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.displayName;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        MAAssetType mAAssetType = this.guestAvatars;
        return iHashCode3 + (mAAssetType != null ? mAAssetType.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "JamModifiableGuests(firstName=" + this.firstName + ", lastName=" + this.lastName + ", displayName=" + this.displayName + ", guestAvatars=" + this.guestAvatars + ")";
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(@NotNull Parcel dest, int flags) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeString(this.firstName);
        dest.writeString(this.lastName);
        dest.writeString(this.displayName);
        dest.writeParcelable(this.guestAvatars, flags);
    }
}
