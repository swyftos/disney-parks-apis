package com.go.disney.disneycruise.dcl_magicband_plus.magicbanddetails.domain.guest_products.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.disney.wdpro.ma.support.assets.MAAssetType;
import com.go.disney.disneycruise.athome.adapter.delegate.DelegateType;
import com.go.disney.disneycruise.athome.utils.AnalyticsConstants;
import com.go.disney.disneycruise.dcl_magicband_plus.magicbanddetails.domain.model.HawkeyeMediaType;
import com.google.android.gms.measurement.api.AppMeasurementSdk;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: HawkeyeMagicBandPlusDetails.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0014\b\u0087\b\u0018\u00002\u00020\u0001:\u0003./0BE\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0004\u0012\u0006\u0010\t\u001a\u00020\b\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\n\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\r\u0010\u000eJ\u001d\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\u0011¢\u0006\u0004\b\u0014\u0010\u0015J\r\u0010\u0016\u001a\u00020\u0011¢\u0006\u0004\b\u0016\u0010\u0017J\u0010\u0010\u0018\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u0018\u0010\u0019J\u0010\u0010\u001a\u001a\u00020\u0011HÖ\u0001¢\u0006\u0004\b\u001a\u0010\u0017J\u001a\u0010\u001e\u001a\u00020\u001d2\b\u0010\u001c\u001a\u0004\u0018\u00010\u001bHÖ\u0003¢\u0006\u0004\b\u001e\u0010\u001fR\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010 \u001a\u0004\b!\u0010\"R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010#\u001a\u0004\b$\u0010\u0019R\u0017\u0010\u0006\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0006\u0010#\u001a\u0004\b%\u0010\u0019R\u0017\u0010\u0007\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0007\u0010#\u001a\u0004\b&\u0010\u0019R\u0017\u0010\t\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b\t\u0010'\u001a\u0004\b(\u0010)R\u0019\u0010\u000b\u001a\u0004\u0018\u00010\n8\u0006¢\u0006\f\n\u0004\b\u000b\u0010*\u001a\u0004\b+\u0010,R\u0019\u0010\f\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\f\u0010#\u001a\u0004\b-\u0010\u0019¨\u00061"}, d2 = {"Lcom/go/disney/disneycruise/dcl_magicband_plus/magicbanddetails/domain/guest_products/model/HawkeyeMagicBandPlusDetails;", "Landroid/os/Parcelable;", "Lcom/disney/wdpro/ma/support/assets/MAAssetType;", "asset", "", AppMeasurementSdk.ConditionalUserProperty.NAME, AnalyticsConstants.EVENT_ID, "publicId", "Lcom/go/disney/disneycruise/dcl_magicband_plus/magicbanddetails/domain/guest_products/model/HawkeyeMagicBandPlusDetails$HawkeyeMbpSoftwareInfo;", "update", "Lcom/go/disney/disneycruise/dcl_magicband_plus/magicbanddetails/domain/model/HawkeyeMediaType$HawkeyeMediaTypeStatus;", "activationState", "xbandId", "<init>", "(Lcom/disney/wdpro/ma/support/assets/MAAssetType;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/go/disney/disneycruise/dcl_magicband_plus/magicbanddetails/domain/guest_products/model/HawkeyeMagicBandPlusDetails$HawkeyeMbpSoftwareInfo;Lcom/go/disney/disneycruise/dcl_magicband_plus/magicbanddetails/domain/model/HawkeyeMediaType$HawkeyeMediaTypeStatus;Ljava/lang/String;)V", "Landroid/os/Parcel;", "dest", "", "flags", "", "writeToParcel", "(Landroid/os/Parcel;I)V", "describeContents", "()I", "toString", "()Ljava/lang/String;", "hashCode", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Lcom/disney/wdpro/ma/support/assets/MAAssetType;", "getAsset", "()Lcom/disney/wdpro/ma/support/assets/MAAssetType;", "Ljava/lang/String;", "getName", "getId", "getPublicId", "Lcom/go/disney/disneycruise/dcl_magicband_plus/magicbanddetails/domain/guest_products/model/HawkeyeMagicBandPlusDetails$HawkeyeMbpSoftwareInfo;", "getUpdate", "()Lcom/go/disney/disneycruise/dcl_magicband_plus/magicbanddetails/domain/guest_products/model/HawkeyeMagicBandPlusDetails$HawkeyeMbpSoftwareInfo;", "Lcom/go/disney/disneycruise/dcl_magicband_plus/magicbanddetails/domain/model/HawkeyeMediaType$HawkeyeMediaTypeStatus;", "getActivationState", "()Lcom/go/disney/disneycruise/dcl_magicband_plus/magicbanddetails/domain/model/HawkeyeMediaType$HawkeyeMediaTypeStatus;", "getXbandId", "HawkeyeMbpSoftwareInfo", "HawkeyeMbpFirmwareData", "HawkeyeMbpAssetsData", "dcl-magicband-plus_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
public final /* data */ class HawkeyeMagicBandPlusDetails implements Parcelable {
    public static final Parcelable.Creator<HawkeyeMagicBandPlusDetails> CREATOR = new Creator();
    private final HawkeyeMediaType.HawkeyeMediaTypeStatus activationState;
    private final MAAssetType asset;
    private final String id;
    private final String name;
    private final String publicId;
    private final HawkeyeMbpSoftwareInfo update;
    private final String xbandId;

    /* JADX INFO: compiled from: HawkeyeMagicBandPlusDetails.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
    public static final class Creator implements Parcelable.Creator<HawkeyeMagicBandPlusDetails> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final HawkeyeMagicBandPlusDetails createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new HawkeyeMagicBandPlusDetails(parcel.readParcelable(HawkeyeMagicBandPlusDetails.class.getClassLoader()), parcel.readString(), parcel.readString(), parcel.readString(), HawkeyeMbpSoftwareInfo.CREATOR.createFromParcel(parcel), parcel.readInt() == 0 ? null : HawkeyeMediaType.HawkeyeMediaTypeStatus.valueOf(parcel.readString()), parcel.readString());
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final HawkeyeMagicBandPlusDetails[] newArray(int i) {
            return new HawkeyeMagicBandPlusDetails[i];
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
        if (!(other instanceof HawkeyeMagicBandPlusDetails)) {
            return false;
        }
        HawkeyeMagicBandPlusDetails hawkeyeMagicBandPlusDetails = (HawkeyeMagicBandPlusDetails) other;
        return Intrinsics.areEqual(this.asset, hawkeyeMagicBandPlusDetails.asset) && Intrinsics.areEqual(this.name, hawkeyeMagicBandPlusDetails.name) && Intrinsics.areEqual(this.id, hawkeyeMagicBandPlusDetails.id) && Intrinsics.areEqual(this.publicId, hawkeyeMagicBandPlusDetails.publicId) && Intrinsics.areEqual(this.update, hawkeyeMagicBandPlusDetails.update) && this.activationState == hawkeyeMagicBandPlusDetails.activationState && Intrinsics.areEqual(this.xbandId, hawkeyeMagicBandPlusDetails.xbandId);
    }

    public int hashCode() {
        MAAssetType mAAssetType = this.asset;
        int iHashCode = (((((((((mAAssetType == null ? 0 : mAAssetType.hashCode()) * 31) + this.name.hashCode()) * 31) + this.id.hashCode()) * 31) + this.publicId.hashCode()) * 31) + this.update.hashCode()) * 31;
        HawkeyeMediaType.HawkeyeMediaTypeStatus hawkeyeMediaTypeStatus = this.activationState;
        int iHashCode2 = (iHashCode + (hawkeyeMediaTypeStatus == null ? 0 : hawkeyeMediaTypeStatus.hashCode())) * 31;
        String str = this.xbandId;
        return iHashCode2 + (str != null ? str.hashCode() : 0);
    }

    public String toString() {
        return "HawkeyeMagicBandPlusDetails(asset=" + this.asset + ", name=" + this.name + ", id=" + this.id + ", publicId=" + this.publicId + ", update=" + this.update + ", activationState=" + this.activationState + ", xbandId=" + this.xbandId + ")";
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int flags) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeParcelable(this.asset, flags);
        dest.writeString(this.name);
        dest.writeString(this.id);
        dest.writeString(this.publicId);
        this.update.writeToParcel(dest, flags);
        HawkeyeMediaType.HawkeyeMediaTypeStatus hawkeyeMediaTypeStatus = this.activationState;
        if (hawkeyeMediaTypeStatus == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeString(hawkeyeMediaTypeStatus.name());
        }
        dest.writeString(this.xbandId);
    }

    public HawkeyeMagicBandPlusDetails(MAAssetType mAAssetType, String str, String str2, String str3, HawkeyeMbpSoftwareInfo hawkeyeMbpSoftwareInfo, HawkeyeMediaType.HawkeyeMediaTypeStatus hawkeyeMediaTypeStatus, String str4) {
        Intrinsics.checkNotNullParameter(str, AppMeasurementSdk.ConditionalUserProperty.NAME);
        Intrinsics.checkNotNullParameter(str2, AnalyticsConstants.EVENT_ID);
        Intrinsics.checkNotNullParameter(str3, "publicId");
        Intrinsics.checkNotNullParameter(hawkeyeMbpSoftwareInfo, "update");
        this.asset = mAAssetType;
        this.name = str;
        this.id = str2;
        this.publicId = str3;
        this.update = hawkeyeMbpSoftwareInfo;
        this.activationState = hawkeyeMediaTypeStatus;
        this.xbandId = str4;
    }

    public final String getPublicId() {
        return this.publicId;
    }

    public final HawkeyeMbpSoftwareInfo getUpdate() {
        return this.update;
    }

    public final String getXbandId() {
        return this.xbandId;
    }

    /* JADX INFO: compiled from: HawkeyeMagicBandPlusDetails.kt */
    @Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\t\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u001d\u0010\r\u001a\u00020\f2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\r\u0010\u000eJ\r\u0010\u000f\u001a\u00020\n¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0012\u001a\u00020\u0011HÖ\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u0010\u0010\u0014\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u0014\u0010\u0010J\u001a\u0010\u0018\u001a\u00020\u00172\b\u0010\u0016\u001a\u0004\u0018\u00010\u0015HÖ\u0003¢\u0006\u0004\b\u0018\u0010\u0019R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u001a\u001a\u0004\b\u001b\u0010\u001cR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u001d\u001a\u0004\b\u001e\u0010\u001f¨\u0006 "}, d2 = {"Lcom/go/disney/disneycruise/dcl_magicband_plus/magicbanddetails/domain/guest_products/model/HawkeyeMagicBandPlusDetails$HawkeyeMbpSoftwareInfo;", "Landroid/os/Parcelable;", "Lcom/go/disney/disneycruise/dcl_magicband_plus/magicbanddetails/domain/guest_products/model/HawkeyeMagicBandPlusDetails$HawkeyeMbpFirmwareData;", "firmwareData", "Lcom/go/disney/disneycruise/dcl_magicband_plus/magicbanddetails/domain/guest_products/model/HawkeyeMagicBandPlusDetails$HawkeyeMbpAssetsData;", "assetData", "<init>", "(Lcom/go/disney/disneycruise/dcl_magicband_plus/magicbanddetails/domain/guest_products/model/HawkeyeMagicBandPlusDetails$HawkeyeMbpFirmwareData;Lcom/go/disney/disneycruise/dcl_magicband_plus/magicbanddetails/domain/guest_products/model/HawkeyeMagicBandPlusDetails$HawkeyeMbpAssetsData;)V", "Landroid/os/Parcel;", "dest", "", "flags", "", "writeToParcel", "(Landroid/os/Parcel;I)V", "describeContents", "()I", "", "toString", "()Ljava/lang/String;", "hashCode", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Lcom/go/disney/disneycruise/dcl_magicband_plus/magicbanddetails/domain/guest_products/model/HawkeyeMagicBandPlusDetails$HawkeyeMbpFirmwareData;", "getFirmwareData", "()Lcom/go/disney/disneycruise/dcl_magicband_plus/magicbanddetails/domain/guest_products/model/HawkeyeMagicBandPlusDetails$HawkeyeMbpFirmwareData;", "Lcom/go/disney/disneycruise/dcl_magicband_plus/magicbanddetails/domain/guest_products/model/HawkeyeMagicBandPlusDetails$HawkeyeMbpAssetsData;", "getAssetData", "()Lcom/go/disney/disneycruise/dcl_magicband_plus/magicbanddetails/domain/guest_products/model/HawkeyeMagicBandPlusDetails$HawkeyeMbpAssetsData;", "dcl-magicband-plus_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
    public static final /* data */ class HawkeyeMbpSoftwareInfo implements Parcelable {
        public static final Parcelable.Creator<HawkeyeMbpSoftwareInfo> CREATOR = new Creator();
        private final HawkeyeMbpAssetsData assetData;
        private final HawkeyeMbpFirmwareData firmwareData;

        /* JADX INFO: compiled from: HawkeyeMagicBandPlusDetails.kt */
        @Metadata(k = 3, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
        public static final class Creator implements Parcelable.Creator<HawkeyeMbpSoftwareInfo> {
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public final HawkeyeMbpSoftwareInfo createFromParcel(Parcel parcel) {
                Intrinsics.checkNotNullParameter(parcel, "parcel");
                return new HawkeyeMbpSoftwareInfo(HawkeyeMbpFirmwareData.CREATOR.createFromParcel(parcel), HawkeyeMbpAssetsData.CREATOR.createFromParcel(parcel));
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public final HawkeyeMbpSoftwareInfo[] newArray(int i) {
                return new HawkeyeMbpSoftwareInfo[i];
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
            if (!(other instanceof HawkeyeMbpSoftwareInfo)) {
                return false;
            }
            HawkeyeMbpSoftwareInfo hawkeyeMbpSoftwareInfo = (HawkeyeMbpSoftwareInfo) other;
            return Intrinsics.areEqual(this.firmwareData, hawkeyeMbpSoftwareInfo.firmwareData) && Intrinsics.areEqual(this.assetData, hawkeyeMbpSoftwareInfo.assetData);
        }

        public int hashCode() {
            return (this.firmwareData.hashCode() * 31) + this.assetData.hashCode();
        }

        public String toString() {
            return "HawkeyeMbpSoftwareInfo(firmwareData=" + this.firmwareData + ", assetData=" + this.assetData + ")";
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(Parcel dest, int flags) {
            Intrinsics.checkNotNullParameter(dest, "dest");
            this.firmwareData.writeToParcel(dest, flags);
            this.assetData.writeToParcel(dest, flags);
        }

        public HawkeyeMbpSoftwareInfo(HawkeyeMbpFirmwareData hawkeyeMbpFirmwareData, HawkeyeMbpAssetsData hawkeyeMbpAssetsData) {
            Intrinsics.checkNotNullParameter(hawkeyeMbpFirmwareData, "firmwareData");
            Intrinsics.checkNotNullParameter(hawkeyeMbpAssetsData, "assetData");
            this.firmwareData = hawkeyeMbpFirmwareData;
            this.assetData = hawkeyeMbpAssetsData;
        }

        public final HawkeyeMbpFirmwareData getFirmwareData() {
            return this.firmwareData;
        }

        public final HawkeyeMbpAssetsData getAssetData() {
            return this.assetData;
        }
    }

    /* JADX INFO: compiled from: HawkeyeMagicBandPlusDetails.kt */
    @Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0087\b\u0018\u00002\u00020\u0001B\u001b\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u001d\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\f\u0010\rJ\r\u0010\u000e\u001a\u00020\t¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0010\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0012\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\u0012\u0010\u000fJ\u001a\u0010\u0016\u001a\u00020\u00152\b\u0010\u0014\u001a\u0004\u0018\u00010\u0013HÖ\u0003¢\u0006\u0004\b\u0016\u0010\u0017R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0018\u001a\u0004\b\u0019\u0010\u0011R\u0019\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0004\u0010\u0018\u001a\u0004\b\u001a\u0010\u0011¨\u0006\u001b"}, d2 = {"Lcom/go/disney/disneycruise/dcl_magicband_plus/magicbanddetails/domain/guest_products/model/HawkeyeMagicBandPlusDetails$HawkeyeMbpFirmwareData;", "Landroid/os/Parcelable;", "", "mostRecentVersion", "downloadLink", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "Landroid/os/Parcel;", "dest", "", "flags", "", "writeToParcel", "(Landroid/os/Parcel;I)V", "describeContents", "()I", "toString", "()Ljava/lang/String;", "hashCode", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getMostRecentVersion", "getDownloadLink", "dcl-magicband-plus_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
    public static final /* data */ class HawkeyeMbpFirmwareData implements Parcelable {
        public static final Parcelable.Creator<HawkeyeMbpFirmwareData> CREATOR = new Creator();
        private final String downloadLink;
        private final String mostRecentVersion;

        /* JADX INFO: compiled from: HawkeyeMagicBandPlusDetails.kt */
        @Metadata(k = 3, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
        public static final class Creator implements Parcelable.Creator<HawkeyeMbpFirmwareData> {
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public final HawkeyeMbpFirmwareData createFromParcel(Parcel parcel) {
                Intrinsics.checkNotNullParameter(parcel, "parcel");
                return new HawkeyeMbpFirmwareData(parcel.readString(), parcel.readString());
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public final HawkeyeMbpFirmwareData[] newArray(int i) {
                return new HawkeyeMbpFirmwareData[i];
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
            if (!(other instanceof HawkeyeMbpFirmwareData)) {
                return false;
            }
            HawkeyeMbpFirmwareData hawkeyeMbpFirmwareData = (HawkeyeMbpFirmwareData) other;
            return Intrinsics.areEqual(this.mostRecentVersion, hawkeyeMbpFirmwareData.mostRecentVersion) && Intrinsics.areEqual(this.downloadLink, hawkeyeMbpFirmwareData.downloadLink);
        }

        public int hashCode() {
            String str = this.mostRecentVersion;
            int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
            String str2 = this.downloadLink;
            return iHashCode + (str2 != null ? str2.hashCode() : 0);
        }

        public String toString() {
            return "HawkeyeMbpFirmwareData(mostRecentVersion=" + this.mostRecentVersion + ", downloadLink=" + this.downloadLink + ")";
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(Parcel dest, int flags) {
            Intrinsics.checkNotNullParameter(dest, "dest");
            dest.writeString(this.mostRecentVersion);
            dest.writeString(this.downloadLink);
        }

        public HawkeyeMbpFirmwareData(String str, String str2) {
            this.mostRecentVersion = str;
            this.downloadLink = str2;
        }

        public final String getMostRecentVersion() {
            return this.mostRecentVersion;
        }
    }

    /* JADX INFO: compiled from: HawkeyeMagicBandPlusDetails.kt */
    @Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010$\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B%\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0014\u0010\u0006\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u0005\u0012\u0004\u0012\u00020\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u001d\u0010\r\u001a\u00020\f2\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\u0005¢\u0006\u0004\b\r\u0010\u000eJ\r\u0010\u000f\u001a\u00020\u0005¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0011\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0013\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b\u0013\u0010\u0010J\u001a\u0010\u0017\u001a\u00020\u00162\b\u0010\u0015\u001a\u0004\u0018\u00010\u0014HÖ\u0003¢\u0006\u0004\b\u0017\u0010\u0018R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0019\u001a\u0004\b\u001a\u0010\u0012R%\u0010\u0006\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u0005\u0012\u0004\u0012\u00020\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u001b\u001a\u0004\b\u001c\u0010\u001d¨\u0006\u001e"}, d2 = {"Lcom/go/disney/disneycruise/dcl_magicband_plus/magicbanddetails/domain/guest_products/model/HawkeyeMagicBandPlusDetails$HawkeyeMbpAssetsData;", "Landroid/os/Parcelable;", "", "mostRecentVersion", "", "", "mostRecentLightSequences", "<init>", "(Ljava/lang/String;Ljava/util/Map;)V", "Landroid/os/Parcel;", "dest", "flags", "", "writeToParcel", "(Landroid/os/Parcel;I)V", "describeContents", "()I", "toString", "()Ljava/lang/String;", "hashCode", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getMostRecentVersion", "Ljava/util/Map;", "getMostRecentLightSequences", "()Ljava/util/Map;", "dcl-magicband-plus_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
    public static final /* data */ class HawkeyeMbpAssetsData implements Parcelable {
        public static final Parcelable.Creator<HawkeyeMbpAssetsData> CREATOR = new Creator();
        private final Map<Integer, String> mostRecentLightSequences;
        private final String mostRecentVersion;

        /* JADX INFO: compiled from: HawkeyeMagicBandPlusDetails.kt */
        @Metadata(k = 3, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
        public static final class Creator implements Parcelable.Creator<HawkeyeMbpAssetsData> {
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public final HawkeyeMbpAssetsData createFromParcel(Parcel parcel) {
                Intrinsics.checkNotNullParameter(parcel, "parcel");
                String string = parcel.readString();
                int i = parcel.readInt();
                LinkedHashMap linkedHashMap = new LinkedHashMap(i);
                for (int i2 = 0; i2 != i; i2++) {
                    linkedHashMap.put(parcel.readInt() == 0 ? null : Integer.valueOf(parcel.readInt()), parcel.readString());
                }
                return new HawkeyeMbpAssetsData(string, linkedHashMap);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public final HawkeyeMbpAssetsData[] newArray(int i) {
                return new HawkeyeMbpAssetsData[i];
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
            if (!(other instanceof HawkeyeMbpAssetsData)) {
                return false;
            }
            HawkeyeMbpAssetsData hawkeyeMbpAssetsData = (HawkeyeMbpAssetsData) other;
            return Intrinsics.areEqual(this.mostRecentVersion, hawkeyeMbpAssetsData.mostRecentVersion) && Intrinsics.areEqual(this.mostRecentLightSequences, hawkeyeMbpAssetsData.mostRecentLightSequences);
        }

        public int hashCode() {
            return (this.mostRecentVersion.hashCode() * 31) + this.mostRecentLightSequences.hashCode();
        }

        public String toString() {
            return "HawkeyeMbpAssetsData(mostRecentVersion=" + this.mostRecentVersion + ", mostRecentLightSequences=" + this.mostRecentLightSequences + ")";
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(Parcel dest, int flags) {
            int iIntValue;
            Intrinsics.checkNotNullParameter(dest, "dest");
            dest.writeString(this.mostRecentVersion);
            Map<Integer, String> map = this.mostRecentLightSequences;
            dest.writeInt(map.size());
            for (Map.Entry<Integer, String> entry : map.entrySet()) {
                Integer key = entry.getKey();
                if (key == null) {
                    iIntValue = 0;
                } else {
                    dest.writeInt(1);
                    iIntValue = key.intValue();
                }
                dest.writeInt(iIntValue);
                dest.writeString(entry.getValue());
            }
        }

        public HawkeyeMbpAssetsData(String str, Map<Integer, String> map) {
            Intrinsics.checkNotNullParameter(str, "mostRecentVersion");
            Intrinsics.checkNotNullParameter(map, "mostRecentLightSequences");
            this.mostRecentVersion = str;
            this.mostRecentLightSequences = map;
        }

        public final String getMostRecentVersion() {
            return this.mostRecentVersion;
        }
    }
}
