package com.go.disney.disneycruise.dcl_magicband_plus.magicbanddetails.domain.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.disney.wdpro.hawkeye.headless.api.model.HawkeyeDevice;
import com.disney.wdpro.ma.support.assets.MAAssetType;
import com.go.disney.disneycruise.athome.adapter.delegate.DelegateType;
import com.go.disney.disneycruise.dcl_magicband_plus.magicbanddetails.domain.guest_products.model.HawkeyeMagicBandPlusDetails;
import com.google.android.gms.measurement.api.AppMeasurementSdk;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: HawkeyeMbpWithPhysicalDevice.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u000b\b\u0086\b\u0018\u00002\u00020\u0001:\u0002\u0018\u0019B\u0019\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014R\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017¨\u0006\u001a"}, d2 = {"Lcom/go/disney/disneycruise/dcl_magicband_plus/magicbanddetails/domain/model/HawkeyeMbpBaseInfoWithPhysicalDevice;", "", "Lcom/go/disney/disneycruise/dcl_magicband_plus/magicbanddetails/domain/model/HawkeyeMbpBaseInfoWithPhysicalDevice$HawkeyeMagicBandPlusBaseInfo;", "baseInfo", "Lcom/disney/wdpro/hawkeye/headless/api/model/HawkeyeDevice;", "physicalDevice", "<init>", "(Lcom/go/disney/disneycruise/dcl_magicband_plus/magicbanddetails/domain/model/HawkeyeMbpBaseInfoWithPhysicalDevice$HawkeyeMagicBandPlusBaseInfo;Lcom/disney/wdpro/hawkeye/headless/api/model/HawkeyeDevice;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Lcom/go/disney/disneycruise/dcl_magicband_plus/magicbanddetails/domain/model/HawkeyeMbpBaseInfoWithPhysicalDevice$HawkeyeMagicBandPlusBaseInfo;", "getBaseInfo", "()Lcom/go/disney/disneycruise/dcl_magicband_plus/magicbanddetails/domain/model/HawkeyeMbpBaseInfoWithPhysicalDevice$HawkeyeMagicBandPlusBaseInfo;", "Lcom/disney/wdpro/hawkeye/headless/api/model/HawkeyeDevice;", "getPhysicalDevice", "()Lcom/disney/wdpro/hawkeye/headless/api/model/HawkeyeDevice;", "HawkeyeMagicBandPlusBaseInfo", "HawkeyeMBPDetailsInfo", "dcl-magicband-plus_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
public final /* data */ class HawkeyeMbpBaseInfoWithPhysicalDevice {
    private final HawkeyeMagicBandPlusBaseInfo baseInfo;
    private final HawkeyeDevice physicalDevice;

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof HawkeyeMbpBaseInfoWithPhysicalDevice)) {
            return false;
        }
        HawkeyeMbpBaseInfoWithPhysicalDevice hawkeyeMbpBaseInfoWithPhysicalDevice = (HawkeyeMbpBaseInfoWithPhysicalDevice) other;
        return Intrinsics.areEqual(this.baseInfo, hawkeyeMbpBaseInfoWithPhysicalDevice.baseInfo) && Intrinsics.areEqual(this.physicalDevice, hawkeyeMbpBaseInfoWithPhysicalDevice.physicalDevice);
    }

    public int hashCode() {
        int iHashCode = this.baseInfo.hashCode() * 31;
        HawkeyeDevice hawkeyeDevice = this.physicalDevice;
        return iHashCode + (hawkeyeDevice == null ? 0 : hawkeyeDevice.hashCode());
    }

    public String toString() {
        return "HawkeyeMbpBaseInfoWithPhysicalDevice(baseInfo=" + this.baseInfo + ", physicalDevice=" + this.physicalDevice + ")";
    }

    public HawkeyeMbpBaseInfoWithPhysicalDevice(HawkeyeMagicBandPlusBaseInfo hawkeyeMagicBandPlusBaseInfo, HawkeyeDevice hawkeyeDevice) {
        Intrinsics.checkNotNullParameter(hawkeyeMagicBandPlusBaseInfo, "baseInfo");
        this.baseInfo = hawkeyeMagicBandPlusBaseInfo;
        this.physicalDevice = hawkeyeDevice;
    }

    public final HawkeyeMagicBandPlusBaseInfo getBaseInfo() {
        return this.baseInfo;
    }

    public final HawkeyeDevice getPhysicalDevice() {
        return this.physicalDevice;
    }

    /* JADX INFO: compiled from: HawkeyeMbpWithPhysicalDevice.kt */
    @Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000e\b\u0087\b\u0018\u00002\u00020\u0001B=\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\u0006\u0010\b\u001a\u00020\u0002\u0012\b\u0010\n\u001a\u0004\u0018\u00010\t¢\u0006\u0004\b\u000b\u0010\fJ\u001d\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\u000f¢\u0006\u0004\b\u0012\u0010\u0013J\r\u0010\u0014\u001a\u00020\u000f¢\u0006\u0004\b\u0014\u0010\u0015J\u0010\u0010\u0016\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0016\u0010\u0017J\u0010\u0010\u0018\u001a\u00020\u000fHÖ\u0001¢\u0006\u0004\b\u0018\u0010\u0015J\u001a\u0010\u001c\u001a\u00020\u001b2\b\u0010\u001a\u001a\u0004\u0018\u00010\u0019HÖ\u0003¢\u0006\u0004\b\u001c\u0010\u001dR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u001e\u001a\u0004\b\u001f\u0010\u0017R\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0004\u0010\u001e\u001a\u0004\b \u0010\u0017R\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u001e\u001a\u0004\b!\u0010\u0017R\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u0007\u0010\"\u001a\u0004\b#\u0010$R\u0017\u0010\b\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\b\u0010\u001e\u001a\u0004\b%\u0010\u0017R\u0019\u0010\n\u001a\u0004\u0018\u00010\t8\u0006¢\u0006\f\n\u0004\b\n\u0010&\u001a\u0004\b'\u0010(¨\u0006)"}, d2 = {"Lcom/go/disney/disneycruise/dcl_magicband_plus/magicbanddetails/domain/model/HawkeyeMbpBaseInfoWithPhysicalDevice$HawkeyeMagicBandPlusBaseInfo;", "Landroid/os/Parcelable;", "", "vid", "displayVid", "xbandId", "Lcom/disney/wdpro/ma/support/assets/MAAssetType;", "asset", AppMeasurementSdk.ConditionalUserProperty.NAME, "Lcom/go/disney/disneycruise/dcl_magicband_plus/magicbanddetails/domain/model/HawkeyeMediaType$HawkeyeMediaTypeStatus;", "activationStatus", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/disney/wdpro/ma/support/assets/MAAssetType;Ljava/lang/String;Lcom/go/disney/disneycruise/dcl_magicband_plus/magicbanddetails/domain/model/HawkeyeMediaType$HawkeyeMediaTypeStatus;)V", "Landroid/os/Parcel;", "dest", "", "flags", "", "writeToParcel", "(Landroid/os/Parcel;I)V", "describeContents", "()I", "toString", "()Ljava/lang/String;", "hashCode", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getVid", "getDisplayVid", "getXbandId", "Lcom/disney/wdpro/ma/support/assets/MAAssetType;", "getAsset", "()Lcom/disney/wdpro/ma/support/assets/MAAssetType;", "getName", "Lcom/go/disney/disneycruise/dcl_magicband_plus/magicbanddetails/domain/model/HawkeyeMediaType$HawkeyeMediaTypeStatus;", "getActivationStatus", "()Lcom/go/disney/disneycruise/dcl_magicband_plus/magicbanddetails/domain/model/HawkeyeMediaType$HawkeyeMediaTypeStatus;", "dcl-magicband-plus_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
    public static final /* data */ class HawkeyeMagicBandPlusBaseInfo implements Parcelable {
        public static final Parcelable.Creator<HawkeyeMagicBandPlusBaseInfo> CREATOR = new Creator();
        private final HawkeyeMediaType.HawkeyeMediaTypeStatus activationStatus;
        private final MAAssetType asset;
        private final String displayVid;
        private final String name;
        private final String vid;
        private final String xbandId;

        /* JADX INFO: compiled from: HawkeyeMbpWithPhysicalDevice.kt */
        @Metadata(k = 3, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
        public static final class Creator implements Parcelable.Creator<HawkeyeMagicBandPlusBaseInfo> {
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public final HawkeyeMagicBandPlusBaseInfo createFromParcel(Parcel parcel) {
                Intrinsics.checkNotNullParameter(parcel, "parcel");
                return new HawkeyeMagicBandPlusBaseInfo(parcel.readString(), parcel.readString(), parcel.readString(), parcel.readParcelable(HawkeyeMagicBandPlusBaseInfo.class.getClassLoader()), parcel.readString(), parcel.readInt() == 0 ? null : HawkeyeMediaType.HawkeyeMediaTypeStatus.valueOf(parcel.readString()));
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public final HawkeyeMagicBandPlusBaseInfo[] newArray(int i) {
                return new HawkeyeMagicBandPlusBaseInfo[i];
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
            if (!(other instanceof HawkeyeMagicBandPlusBaseInfo)) {
                return false;
            }
            HawkeyeMagicBandPlusBaseInfo hawkeyeMagicBandPlusBaseInfo = (HawkeyeMagicBandPlusBaseInfo) other;
            return Intrinsics.areEqual(this.vid, hawkeyeMagicBandPlusBaseInfo.vid) && Intrinsics.areEqual(this.displayVid, hawkeyeMagicBandPlusBaseInfo.displayVid) && Intrinsics.areEqual(this.xbandId, hawkeyeMagicBandPlusBaseInfo.xbandId) && Intrinsics.areEqual(this.asset, hawkeyeMagicBandPlusBaseInfo.asset) && Intrinsics.areEqual(this.name, hawkeyeMagicBandPlusBaseInfo.name) && this.activationStatus == hawkeyeMagicBandPlusBaseInfo.activationStatus;
        }

        public int hashCode() {
            int iHashCode = ((this.vid.hashCode() * 31) + this.displayVid.hashCode()) * 31;
            String str = this.xbandId;
            int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
            MAAssetType mAAssetType = this.asset;
            int iHashCode3 = (((iHashCode2 + (mAAssetType == null ? 0 : mAAssetType.hashCode())) * 31) + this.name.hashCode()) * 31;
            HawkeyeMediaType.HawkeyeMediaTypeStatus hawkeyeMediaTypeStatus = this.activationStatus;
            return iHashCode3 + (hawkeyeMediaTypeStatus != null ? hawkeyeMediaTypeStatus.hashCode() : 0);
        }

        public String toString() {
            return "HawkeyeMagicBandPlusBaseInfo(vid=" + this.vid + ", displayVid=" + this.displayVid + ", xbandId=" + this.xbandId + ", asset=" + this.asset + ", name=" + this.name + ", activationStatus=" + this.activationStatus + ")";
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(Parcel dest, int flags) {
            Intrinsics.checkNotNullParameter(dest, "dest");
            dest.writeString(this.vid);
            dest.writeString(this.displayVid);
            dest.writeString(this.xbandId);
            dest.writeParcelable(this.asset, flags);
            dest.writeString(this.name);
            HawkeyeMediaType.HawkeyeMediaTypeStatus hawkeyeMediaTypeStatus = this.activationStatus;
            if (hawkeyeMediaTypeStatus == null) {
                dest.writeInt(0);
            } else {
                dest.writeInt(1);
                dest.writeString(hawkeyeMediaTypeStatus.name());
            }
        }

        public HawkeyeMagicBandPlusBaseInfo(String str, String str2, String str3, MAAssetType mAAssetType, String str4, HawkeyeMediaType.HawkeyeMediaTypeStatus hawkeyeMediaTypeStatus) {
            Intrinsics.checkNotNullParameter(str, "vid");
            Intrinsics.checkNotNullParameter(str2, "displayVid");
            Intrinsics.checkNotNullParameter(str4, AppMeasurementSdk.ConditionalUserProperty.NAME);
            this.vid = str;
            this.displayVid = str2;
            this.xbandId = str3;
            this.asset = mAAssetType;
            this.name = str4;
            this.activationStatus = hawkeyeMediaTypeStatus;
        }

        public final String getVid() {
            return this.vid;
        }

        public final String getDisplayVid() {
            return this.displayVid;
        }

        public final String getXbandId() {
            return this.xbandId;
        }

        public final MAAssetType getAsset() {
            return this.asset;
        }

        public final String getName() {
            return this.name;
        }

        public final HawkeyeMediaType.HawkeyeMediaTypeStatus getActivationStatus() {
            return this.activationStatus;
        }
    }

    /* JADX INFO: compiled from: HawkeyeMbpWithPhysicalDevice.kt */
    @Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0010\u0000\n\u0002\b\u000e\b\u0087\b\u0018\u00002\u00020\u0001:\u0001$B)\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\t\u0010\nJ\u001d\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\r¢\u0006\u0004\b\u0010\u0010\u0011J\r\u0010\u0012\u001a\u00020\r¢\u0006\u0004\b\u0012\u0010\u0013J\u0010\u0010\u0014\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0014\u0010\u0015J\u0010\u0010\u0016\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u0016\u0010\u0013J\u001a\u0010\u0019\u001a\u00020\u00042\b\u0010\u0018\u001a\u0004\u0018\u00010\u0017HÖ\u0003¢\u0006\u0004\b\u0019\u0010\u001aR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u001b\u001a\u0004\b\u001c\u0010\u0015R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u001d\u001a\u0004\b\u001e\u0010\u001fR\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0007\u0010 \u001a\u0004\b!\u0010\"R\u0019\u0010\b\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\b\u0010\u001b\u001a\u0004\b#\u0010\u0015¨\u0006%"}, d2 = {"Lcom/go/disney/disneycruise/dcl_magicband_plus/magicbanddetails/domain/model/HawkeyeMbpBaseInfoWithPhysicalDevice$HawkeyeMBPDetailsInfo;", "Landroid/os/Parcelable;", "", "publicId", "", "paired", "Lcom/go/disney/disneycruise/dcl_magicband_plus/magicbanddetails/domain/model/HawkeyeMbpBaseInfoWithPhysicalDevice$HawkeyeMBPDetailsInfo$HawkeyeUpdateDetail;", "updateDetail", "xbandId", "<init>", "(Ljava/lang/String;ZLcom/go/disney/disneycruise/dcl_magicband_plus/magicbanddetails/domain/model/HawkeyeMbpBaseInfoWithPhysicalDevice$HawkeyeMBPDetailsInfo$HawkeyeUpdateDetail;Ljava/lang/String;)V", "Landroid/os/Parcel;", "dest", "", "flags", "", "writeToParcel", "(Landroid/os/Parcel;I)V", "describeContents", "()I", "toString", "()Ljava/lang/String;", "hashCode", "", "other", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getPublicId", "Z", "getPaired", "()Z", "Lcom/go/disney/disneycruise/dcl_magicband_plus/magicbanddetails/domain/model/HawkeyeMbpBaseInfoWithPhysicalDevice$HawkeyeMBPDetailsInfo$HawkeyeUpdateDetail;", "getUpdateDetail", "()Lcom/go/disney/disneycruise/dcl_magicband_plus/magicbanddetails/domain/model/HawkeyeMbpBaseInfoWithPhysicalDevice$HawkeyeMBPDetailsInfo$HawkeyeUpdateDetail;", "getXbandId", "HawkeyeUpdateDetail", "dcl-magicband-plus_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
    public static final /* data */ class HawkeyeMBPDetailsInfo implements Parcelable {
        public static final Parcelable.Creator<HawkeyeMBPDetailsInfo> CREATOR = new Creator();
        private final boolean paired;
        private final String publicId;
        private final HawkeyeUpdateDetail updateDetail;
        private final String xbandId;

        /* JADX INFO: compiled from: HawkeyeMbpWithPhysicalDevice.kt */
        @Metadata(k = 3, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
        public static final class Creator implements Parcelable.Creator<HawkeyeMBPDetailsInfo> {
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public final HawkeyeMBPDetailsInfo createFromParcel(Parcel parcel) {
                Intrinsics.checkNotNullParameter(parcel, "parcel");
                return new HawkeyeMBPDetailsInfo(parcel.readString(), parcel.readInt() != 0, HawkeyeUpdateDetail.CREATOR.createFromParcel(parcel), parcel.readString());
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public final HawkeyeMBPDetailsInfo[] newArray(int i) {
                return new HawkeyeMBPDetailsInfo[i];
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
            if (!(other instanceof HawkeyeMBPDetailsInfo)) {
                return false;
            }
            HawkeyeMBPDetailsInfo hawkeyeMBPDetailsInfo = (HawkeyeMBPDetailsInfo) other;
            return Intrinsics.areEqual(this.publicId, hawkeyeMBPDetailsInfo.publicId) && this.paired == hawkeyeMBPDetailsInfo.paired && Intrinsics.areEqual(this.updateDetail, hawkeyeMBPDetailsInfo.updateDetail) && Intrinsics.areEqual(this.xbandId, hawkeyeMBPDetailsInfo.xbandId);
        }

        public int hashCode() {
            int iHashCode = ((((this.publicId.hashCode() * 31) + Boolean.hashCode(this.paired)) * 31) + this.updateDetail.hashCode()) * 31;
            String str = this.xbandId;
            return iHashCode + (str == null ? 0 : str.hashCode());
        }

        public String toString() {
            return "HawkeyeMBPDetailsInfo(publicId=" + this.publicId + ", paired=" + this.paired + ", updateDetail=" + this.updateDetail + ", xbandId=" + this.xbandId + ")";
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(Parcel dest, int flags) {
            Intrinsics.checkNotNullParameter(dest, "dest");
            dest.writeString(this.publicId);
            dest.writeInt(this.paired ? 1 : 0);
            this.updateDetail.writeToParcel(dest, flags);
            dest.writeString(this.xbandId);
        }

        public HawkeyeMBPDetailsInfo(String str, boolean z, HawkeyeUpdateDetail hawkeyeUpdateDetail, String str2) {
            Intrinsics.checkNotNullParameter(str, "publicId");
            Intrinsics.checkNotNullParameter(hawkeyeUpdateDetail, "updateDetail");
            this.publicId = str;
            this.paired = z;
            this.updateDetail = hawkeyeUpdateDetail;
            this.xbandId = str2;
        }

        public final boolean getPaired() {
            return this.paired;
        }

        public final HawkeyeUpdateDetail getUpdateDetail() {
            return this.updateDetail;
        }

        /* JADX INFO: compiled from: HawkeyeMbpWithPhysicalDevice.kt */
        @Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\t\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u001d\u0010\r\u001a\u00020\f2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\r\u0010\u000eJ\r\u0010\u000f\u001a\u00020\n¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0012\u001a\u00020\u0011HÖ\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u0010\u0010\u0014\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u0014\u0010\u0010J\u001a\u0010\u0018\u001a\u00020\u00172\b\u0010\u0016\u001a\u0004\u0018\u00010\u0015HÖ\u0003¢\u0006\u0004\b\u0018\u0010\u0019R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u001a\u001a\u0004\b\u001b\u0010\u001cR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u001d\u001a\u0004\b\u001e\u0010\u001f¨\u0006 "}, d2 = {"Lcom/go/disney/disneycruise/dcl_magicband_plus/magicbanddetails/domain/model/HawkeyeMbpBaseInfoWithPhysicalDevice$HawkeyeMBPDetailsInfo$HawkeyeUpdateDetail;", "Landroid/os/Parcelable;", "Lcom/go/disney/disneycruise/dcl_magicband_plus/magicbanddetails/domain/model/HawkeyeMBPlusUpdateStatus;", "quickUpdateStatus", "Lcom/go/disney/disneycruise/dcl_magicband_plus/magicbanddetails/domain/guest_products/model/HawkeyeMagicBandPlusDetails$HawkeyeMbpSoftwareInfo;", "detailedUpdateInformation", "<init>", "(Lcom/go/disney/disneycruise/dcl_magicband_plus/magicbanddetails/domain/model/HawkeyeMBPlusUpdateStatus;Lcom/go/disney/disneycruise/dcl_magicband_plus/magicbanddetails/domain/guest_products/model/HawkeyeMagicBandPlusDetails$HawkeyeMbpSoftwareInfo;)V", "Landroid/os/Parcel;", "dest", "", "flags", "", "writeToParcel", "(Landroid/os/Parcel;I)V", "describeContents", "()I", "", "toString", "()Ljava/lang/String;", "hashCode", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Lcom/go/disney/disneycruise/dcl_magicband_plus/magicbanddetails/domain/model/HawkeyeMBPlusUpdateStatus;", "getQuickUpdateStatus", "()Lcom/go/disney/disneycruise/dcl_magicband_plus/magicbanddetails/domain/model/HawkeyeMBPlusUpdateStatus;", "Lcom/go/disney/disneycruise/dcl_magicband_plus/magicbanddetails/domain/guest_products/model/HawkeyeMagicBandPlusDetails$HawkeyeMbpSoftwareInfo;", "getDetailedUpdateInformation", "()Lcom/go/disney/disneycruise/dcl_magicband_plus/magicbanddetails/domain/guest_products/model/HawkeyeMagicBandPlusDetails$HawkeyeMbpSoftwareInfo;", "dcl-magicband-plus_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
        public static final /* data */ class HawkeyeUpdateDetail implements Parcelable {
            public static final Parcelable.Creator<HawkeyeUpdateDetail> CREATOR = new Creator();
            private final HawkeyeMagicBandPlusDetails.HawkeyeMbpSoftwareInfo detailedUpdateInformation;
            private final HawkeyeMBPlusUpdateStatus quickUpdateStatus;

            /* JADX INFO: compiled from: HawkeyeMbpWithPhysicalDevice.kt */
            @Metadata(k = 3, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
            public static final class Creator implements Parcelable.Creator<HawkeyeUpdateDetail> {
                /* JADX WARN: Can't rename method to resolve collision */
                @Override // android.os.Parcelable.Creator
                public final HawkeyeUpdateDetail createFromParcel(Parcel parcel) {
                    Intrinsics.checkNotNullParameter(parcel, "parcel");
                    return new HawkeyeUpdateDetail(HawkeyeMBPlusUpdateStatus.valueOf(parcel.readString()), HawkeyeMagicBandPlusDetails.HawkeyeMbpSoftwareInfo.CREATOR.createFromParcel(parcel));
                }

                /* JADX WARN: Can't rename method to resolve collision */
                @Override // android.os.Parcelable.Creator
                public final HawkeyeUpdateDetail[] newArray(int i) {
                    return new HawkeyeUpdateDetail[i];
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
                if (!(other instanceof HawkeyeUpdateDetail)) {
                    return false;
                }
                HawkeyeUpdateDetail hawkeyeUpdateDetail = (HawkeyeUpdateDetail) other;
                return this.quickUpdateStatus == hawkeyeUpdateDetail.quickUpdateStatus && Intrinsics.areEqual(this.detailedUpdateInformation, hawkeyeUpdateDetail.detailedUpdateInformation);
            }

            public int hashCode() {
                return (this.quickUpdateStatus.hashCode() * 31) + this.detailedUpdateInformation.hashCode();
            }

            public String toString() {
                return "HawkeyeUpdateDetail(quickUpdateStatus=" + this.quickUpdateStatus + ", detailedUpdateInformation=" + this.detailedUpdateInformation + ")";
            }

            @Override // android.os.Parcelable
            public final void writeToParcel(Parcel dest, int flags) {
                Intrinsics.checkNotNullParameter(dest, "dest");
                dest.writeString(this.quickUpdateStatus.name());
                this.detailedUpdateInformation.writeToParcel(dest, flags);
            }

            public HawkeyeUpdateDetail(HawkeyeMBPlusUpdateStatus hawkeyeMBPlusUpdateStatus, HawkeyeMagicBandPlusDetails.HawkeyeMbpSoftwareInfo hawkeyeMbpSoftwareInfo) {
                Intrinsics.checkNotNullParameter(hawkeyeMBPlusUpdateStatus, "quickUpdateStatus");
                Intrinsics.checkNotNullParameter(hawkeyeMbpSoftwareInfo, "detailedUpdateInformation");
                this.quickUpdateStatus = hawkeyeMBPlusUpdateStatus;
                this.detailedUpdateInformation = hawkeyeMbpSoftwareInfo;
            }

            public final HawkeyeMBPlusUpdateStatus getQuickUpdateStatus() {
                return this.quickUpdateStatus;
            }

            public final HawkeyeMagicBandPlusDetails.HawkeyeMbpSoftwareInfo getDetailedUpdateInformation() {
                return this.detailedUpdateInformation;
            }
        }
    }
}
