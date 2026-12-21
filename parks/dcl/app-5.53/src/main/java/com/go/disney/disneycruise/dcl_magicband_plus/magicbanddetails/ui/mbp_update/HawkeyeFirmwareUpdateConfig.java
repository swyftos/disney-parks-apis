package com.go.disney.disneycruise.dcl_magicband_plus.magicbanddetails.ui.mbp_update;

import android.os.Parcel;
import android.os.Parcelable;
import com.go.disney.disneycruise.athome.adapter.delegate.DelegateType;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ScreenInputModels.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u001d\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\f\u0010\rJ\r\u0010\u000e\u001a\u00020\t¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0010\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0012\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\u0012\u0010\u000fJ\u001a\u0010\u0016\u001a\u00020\u00152\b\u0010\u0014\u001a\u0004\u0018\u00010\u0013HÖ\u0003¢\u0006\u0004\b\u0016\u0010\u0017R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0018\u001a\u0004\b\u0019\u0010\u0011R\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0004\u0010\u0018\u001a\u0004\b\u001a\u0010\u0011¨\u0006\u001b"}, d2 = {"Lcom/go/disney/disneycruise/dcl_magicband_plus/magicbanddetails/ui/mbp_update/HawkeyeFirmwareUpdateConfig;", "Landroid/os/Parcelable;", "", "firmwareVersion", "firmwareFileUrl", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "Landroid/os/Parcel;", "dest", "", "flags", "", "writeToParcel", "(Landroid/os/Parcel;I)V", "describeContents", "()I", "toString", "()Ljava/lang/String;", "hashCode", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getFirmwareVersion", "getFirmwareFileUrl", "dcl-magicband-plus_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
public final /* data */ class HawkeyeFirmwareUpdateConfig implements Parcelable {
    public static final Parcelable.Creator<HawkeyeFirmwareUpdateConfig> CREATOR = new Creator();
    private final String firmwareFileUrl;
    private final String firmwareVersion;

    /* JADX INFO: compiled from: ScreenInputModels.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
    public static final class Creator implements Parcelable.Creator<HawkeyeFirmwareUpdateConfig> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final HawkeyeFirmwareUpdateConfig createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new HawkeyeFirmwareUpdateConfig(parcel.readString(), parcel.readString());
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final HawkeyeFirmwareUpdateConfig[] newArray(int i) {
            return new HawkeyeFirmwareUpdateConfig[i];
        }
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof HawkeyeFirmwareUpdateConfig)) {
            return false;
        }
        HawkeyeFirmwareUpdateConfig hawkeyeFirmwareUpdateConfig = (HawkeyeFirmwareUpdateConfig) other;
        return Intrinsics.areEqual(this.firmwareVersion, hawkeyeFirmwareUpdateConfig.firmwareVersion) && Intrinsics.areEqual(this.firmwareFileUrl, hawkeyeFirmwareUpdateConfig.firmwareFileUrl);
    }

    public int hashCode() {
        return (this.firmwareVersion.hashCode() * 31) + this.firmwareFileUrl.hashCode();
    }

    public String toString() {
        return "HawkeyeFirmwareUpdateConfig(firmwareVersion=" + this.firmwareVersion + ", firmwareFileUrl=" + this.firmwareFileUrl + ")";
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int flags) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeString(this.firmwareVersion);
        dest.writeString(this.firmwareFileUrl);
    }

    public HawkeyeFirmwareUpdateConfig(String str, String str2) {
        Intrinsics.checkNotNullParameter(str, "firmwareVersion");
        Intrinsics.checkNotNullParameter(str2, "firmwareFileUrl");
        this.firmwareVersion = str;
        this.firmwareFileUrl = str2;
    }

    public final String getFirmwareVersion() {
        return this.firmwareVersion;
    }

    public final String getFirmwareFileUrl() {
        return this.firmwareFileUrl;
    }
}
