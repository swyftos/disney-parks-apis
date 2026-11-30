package com.disney.wdpro.ma.orion.payments.ui.navigation;

import android.os.Parcel;
import android.os.Parcelable;
import com.disney.wdpro.ma.support.analytics.slist.MAAnalyticsSList;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes10.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\t\u0010\n\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000b\u001a\u00020\u0003HÆ\u0003J\u001d\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0003HÆ\u0001J\u0006\u0010\r\u001a\u00020\u000eJ\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0012HÖ\u0003J\t\u0010\u0013\u001a\u00020\u000eHÖ\u0001J\t\u0010\u0014\u001a\u00020\u0003HÖ\u0001J\u0016\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u0019\u001a\u00020\u000eR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\b¨\u0006\u001a"}, d2 = {"Lcom/disney/wdpro/ma/orion/payments/ui/navigation/GuestContactInformation;", "Landroid/os/Parcelable;", "email", MAAnalyticsSList.EMPTY, "phoneNumber", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "getEmail", "()Ljava/lang/String;", "getPhoneNumber", "component1", "component2", "copy", "describeContents", MAAnalyticsSList.EMPTY, "equals", MAAnalyticsSList.EMPTY, "other", MAAnalyticsSList.EMPTY, "hashCode", "toString", "writeToParcel", MAAnalyticsSList.EMPTY, "dest", "Landroid/os/Parcel;", "flags", "orion-payments_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class GuestContactInformation implements Parcelable {

    @NotNull
    public static final Parcelable.Creator<GuestContactInformation> CREATOR = new Creator();

    @NotNull
    private final String email;

    @NotNull
    private final String phoneNumber;

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final class Creator implements Parcelable.Creator<GuestContactInformation> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final GuestContactInformation createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new GuestContactInformation(parcel.readString(), parcel.readString());
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final GuestContactInformation[] newArray(int i) {
            return new GuestContactInformation[i];
        }
    }

    public GuestContactInformation(@NotNull String str, @NotNull String str2) {
        Intrinsics.checkNotNullParameter(str, "email");
        Intrinsics.checkNotNullParameter(str2, "phoneNumber");
        this.email = str;
        this.phoneNumber = str2;
    }

    public static /* synthetic */ GuestContactInformation copy$default(GuestContactInformation guestContactInformation, String str, String str2, int i, Object obj) {
        if ((i & 1) != 0) {
            str = guestContactInformation.email;
        }
        if ((i & 2) != 0) {
            str2 = guestContactInformation.phoneNumber;
        }
        return guestContactInformation.copy(str, str2);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getEmail() {
        return this.email;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getPhoneNumber() {
        return this.phoneNumber;
    }

    @NotNull
    public final GuestContactInformation copy(@NotNull String email, @NotNull String phoneNumber) {
        Intrinsics.checkNotNullParameter(email, "email");
        Intrinsics.checkNotNullParameter(phoneNumber, "phoneNumber");
        return new GuestContactInformation(email, phoneNumber);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof GuestContactInformation)) {
            return false;
        }
        GuestContactInformation guestContactInformation = (GuestContactInformation) other;
        return Intrinsics.areEqual(this.email, guestContactInformation.email) && Intrinsics.areEqual(this.phoneNumber, guestContactInformation.phoneNumber);
    }

    @NotNull
    public final String getEmail() {
        return this.email;
    }

    @NotNull
    public final String getPhoneNumber() {
        return this.phoneNumber;
    }

    public int hashCode() {
        return (this.email.hashCode() * 31) + this.phoneNumber.hashCode();
    }

    @NotNull
    public String toString() {
        return "GuestContactInformation(email=" + this.email + ", phoneNumber=" + this.phoneNumber + ")";
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(@NotNull Parcel dest, int flags) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeString(this.email);
        dest.writeString(this.phoneNumber);
    }
}
