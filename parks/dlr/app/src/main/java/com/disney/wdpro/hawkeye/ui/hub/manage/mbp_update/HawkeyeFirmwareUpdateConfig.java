package com.disney.wdpro.hawkeye.ui.hub.manage.mbp_update;

import android.os.Parcel;
import android.os.Parcelable;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\r\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\u001d\u0010\u000e\u001a\u00020\r2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\f\u001a\u00020\u0007¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0010\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0012\u001a\u00020\u0007HÖ\u0001¢\u0006\u0004\b\u0012\u0010\tJ\u001a\u0010\u0016\u001a\u00020\u00152\b\u0010\u0014\u001a\u0004\u0018\u00010\u0013HÖ\u0003¢\u0006\u0004\b\u0016\u0010\u0017R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0018\u001a\u0004\b\u0019\u0010\u0011R\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0004\u0010\u0018\u001a\u0004\b\u001a\u0010\u0011¨\u0006\u001b"}, d2 = {"Lcom/disney/wdpro/hawkeye/ui/hub/manage/mbp_update/HawkeyeFirmwareUpdateConfig;", "Landroid/os/Parcelable;", "", "firmwareVersion", "firmwareFileUrl", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "", "describeContents", "()I", "Landroid/os/Parcel;", "dest", "flags", "", "writeToParcel", "(Landroid/os/Parcel;I)V", "toString", "()Ljava/lang/String;", "hashCode", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "b", "a", "hawkeye-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class HawkeyeFirmwareUpdateConfig implements Parcelable {

    @NotNull
    private final String firmwareFileUrl;

    @NotNull
    private final String firmwareVersion;

    @NotNull
    public static final Parcelable.Creator<HawkeyeFirmwareUpdateConfig> CREATOR = new a();
    public static final int $stable = 8;

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final class a implements Parcelable.Creator<HawkeyeFirmwareUpdateConfig> {
        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final HawkeyeFirmwareUpdateConfig createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new HawkeyeFirmwareUpdateConfig(parcel.readString(), parcel.readString());
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public final HawkeyeFirmwareUpdateConfig[] newArray(int i) {
            return new HawkeyeFirmwareUpdateConfig[i];
        }
    }

    public HawkeyeFirmwareUpdateConfig(@NotNull String str, @NotNull String str2) {
        Intrinsics.checkNotNullParameter(str, "firmwareVersion");
        Intrinsics.checkNotNullParameter(str2, "firmwareFileUrl");
        this.firmwareVersion = str;
        this.firmwareFileUrl = str2;
    }

    @NotNull
    /* JADX INFO: renamed from: a, reason: from getter */
    public final String getFirmwareFileUrl() {
        return this.firmwareFileUrl;
    }

    @NotNull
    /* JADX INFO: renamed from: b, reason: from getter */
    public final String getFirmwareVersion() {
        return this.firmwareVersion;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(@Nullable Object other) {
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

    @NotNull
    public String toString() {
        return "HawkeyeFirmwareUpdateConfig(firmwareVersion=" + this.firmwareVersion + ", firmwareFileUrl=" + this.firmwareFileUrl + ")";
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(@NotNull Parcel dest, int flags) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeString(this.firmwareVersion);
        dest.writeString(this.firmwareFileUrl);
    }
}
