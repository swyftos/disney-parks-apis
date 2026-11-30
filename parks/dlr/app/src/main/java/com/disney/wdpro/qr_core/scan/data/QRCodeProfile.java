package com.disney.wdpro.qr_core.scan.data;

import android.os.Parcel;
import android.os.Parcelable;
import com.disney.wdpro.qr_core.display.data.Avatar;
import com.disney.wdpro.qr_core.display.rest.AgeBand;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes22.dex */
@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\r\b\u0087\b\u0018\u00002\u00020\u0001B/\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\u0002\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ\r\u0010\r\u001a\u00020\f¢\u0006\u0004\b\r\u0010\u000eJ\u001d\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0011\u001a\u00020\f¢\u0006\u0004\b\u0013\u0010\u0014J\u0010\u0010\u0015\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0015\u0010\u0016J\u0010\u0010\u0017\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\u0017\u0010\u000eJ\u001a\u0010\u001b\u001a\u00020\u001a2\b\u0010\u0019\u001a\u0004\u0018\u00010\u0018HÖ\u0003¢\u0006\u0004\b\u001b\u0010\u001cR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u001d\u001a\u0004\b\u001e\u0010\u0016R\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0004\u0010\u001d\u001a\u0004\b\u001f\u0010\u0016R\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u0006\u0010 \u001a\u0004\b!\u0010\"R\u0017\u0010\u0007\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0007\u0010\u001d\u001a\u0004\b#\u0010\u0016R\u0017\u0010\t\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b\t\u0010$\u001a\u0004\b%\u0010&¨\u0006'"}, d2 = {"Lcom/disney/wdpro/qr_core/scan/data/QRCodeProfile;", "Landroid/os/Parcelable;", "", "firstName", "name", "Lcom/disney/wdpro/qr_core/display/rest/AgeBand;", "ageBand", "swid", "Lcom/disney/wdpro/qr_core/display/data/Avatar;", "guestAvatar", "<init>", "(Ljava/lang/String;Ljava/lang/String;Lcom/disney/wdpro/qr_core/display/rest/AgeBand;Ljava/lang/String;Lcom/disney/wdpro/qr_core/display/data/Avatar;)V", "", "describeContents", "()I", "Landroid/os/Parcel;", "dest", "flags", "", "writeToParcel", "(Landroid/os/Parcel;I)V", "toString", "()Ljava/lang/String;", "hashCode", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "b", "d", "Lcom/disney/wdpro/qr_core/display/rest/AgeBand;", "a", "()Lcom/disney/wdpro/qr_core/display/rest/AgeBand;", "e", "Lcom/disney/wdpro/qr_core/display/data/Avatar;", "c", "()Lcom/disney/wdpro/qr_core/display/data/Avatar;", "profile-qr-core_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class QRCodeProfile implements Parcelable {

    @NotNull
    public static final Parcelable.Creator<QRCodeProfile> CREATOR = new a();

    @NotNull
    private final AgeBand ageBand;

    @NotNull
    private final String firstName;

    @NotNull
    private final Avatar guestAvatar;

    @NotNull
    private final String name;

    @NotNull
    private final String swid;

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final class a implements Parcelable.Creator<QRCodeProfile> {
        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final QRCodeProfile createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new QRCodeProfile(parcel.readString(), parcel.readString(), AgeBand.valueOf(parcel.readString()), parcel.readString(), Avatar.CREATOR.createFromParcel(parcel));
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public final QRCodeProfile[] newArray(int i) {
            return new QRCodeProfile[i];
        }
    }

    public QRCodeProfile(@NotNull String str, @NotNull String str2, @NotNull AgeBand ageBand, @NotNull String str3, @NotNull Avatar avatar) {
        Intrinsics.checkNotNullParameter(str, "firstName");
        Intrinsics.checkNotNullParameter(str2, "name");
        Intrinsics.checkNotNullParameter(ageBand, "ageBand");
        Intrinsics.checkNotNullParameter(str3, "swid");
        Intrinsics.checkNotNullParameter(avatar, "guestAvatar");
        this.firstName = str;
        this.name = str2;
        this.ageBand = ageBand;
        this.swid = str3;
        this.guestAvatar = avatar;
    }

    @NotNull
    /* JADX INFO: renamed from: a, reason: from getter */
    public final AgeBand getAgeBand() {
        return this.ageBand;
    }

    @NotNull
    /* JADX INFO: renamed from: b, reason: from getter */
    public final String getFirstName() {
        return this.firstName;
    }

    @NotNull
    /* JADX INFO: renamed from: c, reason: from getter */
    public final Avatar getGuestAvatar() {
        return this.guestAvatar;
    }

    @NotNull
    /* JADX INFO: renamed from: d, reason: from getter */
    public final String getName() {
        return this.name;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @NotNull
    /* JADX INFO: renamed from: e, reason: from getter */
    public final String getSwid() {
        return this.swid;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof QRCodeProfile)) {
            return false;
        }
        QRCodeProfile qRCodeProfile = (QRCodeProfile) other;
        return Intrinsics.areEqual(this.firstName, qRCodeProfile.firstName) && Intrinsics.areEqual(this.name, qRCodeProfile.name) && this.ageBand == qRCodeProfile.ageBand && Intrinsics.areEqual(this.swid, qRCodeProfile.swid) && Intrinsics.areEqual(this.guestAvatar, qRCodeProfile.guestAvatar);
    }

    public int hashCode() {
        return (((((((this.firstName.hashCode() * 31) + this.name.hashCode()) * 31) + this.ageBand.hashCode()) * 31) + this.swid.hashCode()) * 31) + this.guestAvatar.hashCode();
    }

    @NotNull
    public String toString() {
        return "QRCodeProfile(firstName=" + this.firstName + ", name=" + this.name + ", ageBand=" + this.ageBand + ", swid=" + this.swid + ", guestAvatar=" + this.guestAvatar + ")";
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(@NotNull Parcel dest, int flags) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeString(this.firstName);
        dest.writeString(this.name);
        dest.writeString(this.ageBand.name());
        dest.writeString(this.swid);
        this.guestAvatar.writeToParcel(dest, flags);
    }
}
