package com.disney.wdpro.qr_core.display.data;

import android.os.Parcel;
import android.os.Parcelable;
import com.disney.wdpro.qr_core.display.rest.AgeBand;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes22.dex */
@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0011\b\u0087\b\u0018\u0000 +2\u00020\u0001:\u0001,B?\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\b\u001a\u00020\u0002\u0012\u0006\u0010\t\u001a\u00020\u0002\u0012\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\f\u0010\rJ\r\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b\u000f\u0010\u0010J\u001d\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0013\u001a\u00020\u000e¢\u0006\u0004\b\u0015\u0010\u0016J\u0010\u0010\u0017\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0017\u0010\u0018J\u0010\u0010\u0019\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b\u0019\u0010\u0010J\u001a\u0010\u001d\u001a\u00020\u001c2\b\u0010\u001b\u001a\u0004\u0018\u00010\u001aHÖ\u0003¢\u0006\u0004\b\u001d\u0010\u001eR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u001f\u001a\u0004\b \u0010\u0018R\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0004\u0010\u001f\u001a\u0004\b!\u0010\u0018R\u0017\u0010\u0005\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u001f\u001a\u0004\b\"\u0010\u0018R\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0007\u0010#\u001a\u0004\b$\u0010%R\u0017\u0010\b\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\b\u0010\u001f\u001a\u0004\b&\u0010\u0018R\u0017\u0010\t\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\t\u0010\u001f\u001a\u0004\b'\u0010\u0018R\u0017\u0010\u000b\u001a\u00020\n8\u0006¢\u0006\f\n\u0004\b\u000b\u0010(\u001a\u0004\b)\u0010*¨\u0006-"}, d2 = {"Lcom/disney/wdpro/qr_core/display/data/QRCodeData;", "Landroid/os/Parcelable;", "", "qrCode", "otp", "expiresInSec", "Lcom/disney/wdpro/qr_core/display/rest/AgeBand;", "ageBand", "name", "deepLink", "Lcom/disney/wdpro/qr_core/display/data/Avatar;", "guestAvatar", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/disney/wdpro/qr_core/display/rest/AgeBand;Ljava/lang/String;Ljava/lang/String;Lcom/disney/wdpro/qr_core/display/data/Avatar;)V", "", "describeContents", "()I", "Landroid/os/Parcel;", "dest", "flags", "", "writeToParcel", "(Landroid/os/Parcel;I)V", "toString", "()Ljava/lang/String;", "hashCode", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getQrCode", "g", "d", "Lcom/disney/wdpro/qr_core/display/rest/AgeBand;", "b", "()Lcom/disney/wdpro/qr_core/display/rest/AgeBand;", "f", "c", "Lcom/disney/wdpro/qr_core/display/data/Avatar;", "e", "()Lcom/disney/wdpro/qr_core/display/data/Avatar;", "Companion", "a", "profile-qr-core_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class QRCodeData implements Parcelable {

    @NotNull
    private final AgeBand ageBand;

    @NotNull
    private final String deepLink;

    @NotNull
    private final String expiresInSec;

    @NotNull
    private final Avatar guestAvatar;

    @NotNull
    private final String name;

    @NotNull
    private final String otp;

    @NotNull
    private final String qrCode;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @NotNull
    public static final Parcelable.Creator<QRCodeData> CREATOR = new b();

    @NotNull
    private static final String QR_CODE_ID_PARAM = "id";

    /* JADX INFO: renamed from: com.disney.wdpro.qr_core.display.data.QRCodeData$a, reason: from kotlin metadata */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\u0005\u001a\u00020\u00048\u0006X\u0086D¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Lcom/disney/wdpro/qr_core/display/data/QRCodeData$a;", "", "<init>", "()V", "", "QR_CODE_ID_PARAM", "Ljava/lang/String;", "a", "()Ljava/lang/String;", "profile-qr-core_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final String a() {
            return QRCodeData.QR_CODE_ID_PARAM;
        }

        private Companion() {
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final class b implements Parcelable.Creator<QRCodeData> {
        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final QRCodeData createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new QRCodeData(parcel.readString(), parcel.readString(), parcel.readString(), AgeBand.valueOf(parcel.readString()), parcel.readString(), parcel.readString(), Avatar.CREATOR.createFromParcel(parcel));
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public final QRCodeData[] newArray(int i) {
            return new QRCodeData[i];
        }
    }

    public QRCodeData(@NotNull String str, @NotNull String str2, @NotNull String str3, @NotNull AgeBand ageBand, @NotNull String str4, @NotNull String str5, @NotNull Avatar avatar) {
        Intrinsics.checkNotNullParameter(str, "qrCode");
        Intrinsics.checkNotNullParameter(str2, "otp");
        Intrinsics.checkNotNullParameter(str3, "expiresInSec");
        Intrinsics.checkNotNullParameter(ageBand, "ageBand");
        Intrinsics.checkNotNullParameter(str4, "name");
        Intrinsics.checkNotNullParameter(str5, "deepLink");
        Intrinsics.checkNotNullParameter(avatar, "guestAvatar");
        this.qrCode = str;
        this.otp = str2;
        this.expiresInSec = str3;
        this.ageBand = ageBand;
        this.name = str4;
        this.deepLink = str5;
        this.guestAvatar = avatar;
    }

    @NotNull
    /* JADX INFO: renamed from: b, reason: from getter */
    public final AgeBand getAgeBand() {
        return this.ageBand;
    }

    @NotNull
    /* JADX INFO: renamed from: c, reason: from getter */
    public final String getDeepLink() {
        return this.deepLink;
    }

    @NotNull
    /* JADX INFO: renamed from: d, reason: from getter */
    public final String getExpiresInSec() {
        return this.expiresInSec;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @NotNull
    /* JADX INFO: renamed from: e, reason: from getter */
    public final Avatar getGuestAvatar() {
        return this.guestAvatar;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof QRCodeData)) {
            return false;
        }
        QRCodeData qRCodeData = (QRCodeData) other;
        return Intrinsics.areEqual(this.qrCode, qRCodeData.qrCode) && Intrinsics.areEqual(this.otp, qRCodeData.otp) && Intrinsics.areEqual(this.expiresInSec, qRCodeData.expiresInSec) && this.ageBand == qRCodeData.ageBand && Intrinsics.areEqual(this.name, qRCodeData.name) && Intrinsics.areEqual(this.deepLink, qRCodeData.deepLink) && Intrinsics.areEqual(this.guestAvatar, qRCodeData.guestAvatar);
    }

    @NotNull
    /* JADX INFO: renamed from: f, reason: from getter */
    public final String getName() {
        return this.name;
    }

    @NotNull
    /* JADX INFO: renamed from: g, reason: from getter */
    public final String getOtp() {
        return this.otp;
    }

    public int hashCode() {
        return (((((((((((this.qrCode.hashCode() * 31) + this.otp.hashCode()) * 31) + this.expiresInSec.hashCode()) * 31) + this.ageBand.hashCode()) * 31) + this.name.hashCode()) * 31) + this.deepLink.hashCode()) * 31) + this.guestAvatar.hashCode();
    }

    @NotNull
    public String toString() {
        return "QRCodeData(qrCode=" + this.qrCode + ", otp=" + this.otp + ", expiresInSec=" + this.expiresInSec + ", ageBand=" + this.ageBand + ", name=" + this.name + ", deepLink=" + this.deepLink + ", guestAvatar=" + this.guestAvatar + ")";
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(@NotNull Parcel dest, int flags) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeString(this.qrCode);
        dest.writeString(this.otp);
        dest.writeString(this.expiresInSec);
        dest.writeString(this.ageBand.name());
        dest.writeString(this.name);
        dest.writeString(this.deepLink);
        this.guestAvatar.writeToParcel(dest, flags);
    }
}
