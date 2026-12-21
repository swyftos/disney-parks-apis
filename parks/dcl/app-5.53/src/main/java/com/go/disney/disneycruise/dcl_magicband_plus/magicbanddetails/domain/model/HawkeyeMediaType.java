package com.go.disney.disneycruise.dcl_magicband_plus.magicbanddetails.domain.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.disney.wdpro.ma.support.assets.MAAssetType;
import com.go.disney.disneycruise.athome.adapter.delegate.DelegateType;
import com.go.disney.disneycruise.athome.utils.AnalyticsConstants;
import com.google.android.gms.measurement.api.AppMeasurementSdk;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: HawkeyeMediaType.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0002\u0013\u0014B!\b\u0004\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tR\u001a\u0010\u0003\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0003\u0010\n\u001a\u0004\b\u000b\u0010\fR\u001a\u0010\u0005\u001a\u00020\u00048\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0005\u0010\r\u001a\u0004\b\u000e\u0010\u000fR\u001a\u0010\u0007\u001a\u00020\u00068\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0007\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012\u0082\u0001\u0001\u0015¨\u0006\u0016"}, d2 = {"Lcom/go/disney/disneycruise/dcl_magicband_plus/magicbanddetails/domain/model/HawkeyeMediaType;", "Landroid/os/Parcelable;", "", AnalyticsConstants.EVENT_ID, "Lcom/disney/wdpro/ma/support/assets/MAAssetType;", "asset", "Lcom/go/disney/disneycruise/dcl_magicband_plus/magicbanddetails/domain/model/HawkeyeMediaType$HawkeyeMediaTypeStatus;", "status", "<init>", "(Ljava/lang/String;Lcom/disney/wdpro/ma/support/assets/MAAssetType;Lcom/go/disney/disneycruise/dcl_magicband_plus/magicbanddetails/domain/model/HawkeyeMediaType$HawkeyeMediaTypeStatus;)V", "Ljava/lang/String;", "getId", "()Ljava/lang/String;", "Lcom/disney/wdpro/ma/support/assets/MAAssetType;", "getAsset", "()Lcom/disney/wdpro/ma/support/assets/MAAssetType;", "Lcom/go/disney/disneycruise/dcl_magicband_plus/magicbanddetails/domain/model/HawkeyeMediaType$HawkeyeMediaTypeStatus;", "getStatus", "()Lcom/go/disney/disneycruise/dcl_magicband_plus/magicbanddetails/domain/model/HawkeyeMediaType$HawkeyeMediaTypeStatus;", "HawkeyeMagicBandPlus", "HawkeyeMediaTypeStatus", "Lcom/go/disney/disneycruise/dcl_magicband_plus/magicbanddetails/domain/model/HawkeyeMediaType$HawkeyeMagicBandPlus;", "dcl-magicband-plus_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
public abstract class HawkeyeMediaType implements Parcelable {
    private final MAAssetType asset;
    private final String id;
    private final HawkeyeMediaTypeStatus status;

    /* JADX INFO: compiled from: HawkeyeMediaType.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\b\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\b¨\u0006\t"}, d2 = {"Lcom/go/disney/disneycruise/dcl_magicband_plus/magicbanddetails/domain/model/HawkeyeMediaType$HawkeyeMediaTypeStatus;", "", "<init>", "(Ljava/lang/String;I)V", "ACTIVATED", "NOT_ACTIVE_ONBOARD", "DEACTIVATED", "LOST", "UNKNOWN", "dcl-magicband-plus_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
    public enum HawkeyeMediaTypeStatus {
        ACTIVATED,
        NOT_ACTIVE_ONBOARD,
        DEACTIVATED,
        LOST,
        UNKNOWN;

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());
    }

    public /* synthetic */ HawkeyeMediaType(String str, MAAssetType mAAssetType, HawkeyeMediaTypeStatus hawkeyeMediaTypeStatus, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, mAAssetType, hawkeyeMediaTypeStatus);
    }

    private HawkeyeMediaType(String str, MAAssetType mAAssetType, HawkeyeMediaTypeStatus hawkeyeMediaTypeStatus) {
        this.id = str;
        this.asset = mAAssetType;
        this.status = hawkeyeMediaTypeStatus;
    }

    /* JADX INFO: compiled from: HawkeyeMediaType.kt */
    @Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0012\b\u0007\u0018\u00002\u00020\u0001B/\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\b\u001a\u00020\u0002\u0012\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u000b\u0010\fJ\u001d\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\u000f¢\u0006\u0004\b\u0012\u0010\u0013J\r\u0010\u0014\u001a\u00020\u000f¢\u0006\u0004\b\u0014\u0010\u0015R\u001a\u0010\u0003\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018R\u001a\u0010\u0005\u001a\u00020\u00048\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u0019\u001a\u0004\b\u001a\u0010\u001bR\u001a\u0010\u0007\u001a\u00020\u00068\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0007\u0010\u001c\u001a\u0004\b\u001d\u0010\u001eR\u0017\u0010\b\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\b\u0010\u0016\u001a\u0004\b\u001f\u0010\u0018R\u0017\u0010\n\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b\n\u0010 \u001a\u0004\b!\u0010\"¨\u0006#"}, d2 = {"Lcom/go/disney/disneycruise/dcl_magicband_plus/magicbanddetails/domain/model/HawkeyeMediaType$HawkeyeMagicBandPlus;", "Lcom/go/disney/disneycruise/dcl_magicband_plus/magicbanddetails/domain/model/HawkeyeMediaType;", "", AnalyticsConstants.EVENT_ID, "Lcom/disney/wdpro/ma/support/assets/MAAssetType;", "asset", "Lcom/go/disney/disneycruise/dcl_magicband_plus/magicbanddetails/domain/model/HawkeyeMediaType$HawkeyeMediaTypeStatus;", "status", AppMeasurementSdk.ConditionalUserProperty.NAME, "", "paired", "<init>", "(Ljava/lang/String;Lcom/disney/wdpro/ma/support/assets/MAAssetType;Lcom/go/disney/disneycruise/dcl_magicband_plus/magicbanddetails/domain/model/HawkeyeMediaType$HawkeyeMediaTypeStatus;Ljava/lang/String;Z)V", "Landroid/os/Parcel;", "dest", "", "flags", "", "writeToParcel", "(Landroid/os/Parcel;I)V", "describeContents", "()I", "Ljava/lang/String;", "getId", "()Ljava/lang/String;", "Lcom/disney/wdpro/ma/support/assets/MAAssetType;", "getAsset", "()Lcom/disney/wdpro/ma/support/assets/MAAssetType;", "Lcom/go/disney/disneycruise/dcl_magicband_plus/magicbanddetails/domain/model/HawkeyeMediaType$HawkeyeMediaTypeStatus;", "getStatus", "()Lcom/go/disney/disneycruise/dcl_magicband_plus/magicbanddetails/domain/model/HawkeyeMediaType$HawkeyeMediaTypeStatus;", "getName", "Z", "getPaired", "()Z", "dcl-magicband-plus_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
    public static final class HawkeyeMagicBandPlus extends HawkeyeMediaType {
        public static final Parcelable.Creator<HawkeyeMagicBandPlus> CREATOR = new Creator();
        private final MAAssetType asset;
        private final String id;
        private final String name;
        private final boolean paired;
        private final HawkeyeMediaTypeStatus status;

        /* JADX INFO: compiled from: HawkeyeMediaType.kt */
        @Metadata(k = 3, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
        public static final class Creator implements Parcelable.Creator<HawkeyeMagicBandPlus> {
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public final HawkeyeMagicBandPlus createFromParcel(Parcel parcel) {
                Intrinsics.checkNotNullParameter(parcel, "parcel");
                return new HawkeyeMagicBandPlus(parcel.readString(), parcel.readParcelable(HawkeyeMagicBandPlus.class.getClassLoader()), HawkeyeMediaTypeStatus.valueOf(parcel.readString()), parcel.readString(), parcel.readInt() != 0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public final HawkeyeMagicBandPlus[] newArray(int i) {
                return new HawkeyeMagicBandPlus[i];
            }
        }

        @Override // android.os.Parcelable
        public final int describeContents() {
            return 0;
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(Parcel dest, int flags) {
            Intrinsics.checkNotNullParameter(dest, "dest");
            dest.writeString(this.id);
            dest.writeParcelable(this.asset, flags);
            dest.writeString(this.status.name());
            dest.writeString(this.name);
            dest.writeInt(this.paired ? 1 : 0);
        }

        public String getId() {
            return this.id;
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public HawkeyeMagicBandPlus(String str, MAAssetType mAAssetType, HawkeyeMediaTypeStatus hawkeyeMediaTypeStatus, String str2, boolean z) {
            super(str, mAAssetType, hawkeyeMediaTypeStatus, null);
            Intrinsics.checkNotNullParameter(str, AnalyticsConstants.EVENT_ID);
            Intrinsics.checkNotNullParameter(mAAssetType, "asset");
            Intrinsics.checkNotNullParameter(hawkeyeMediaTypeStatus, "status");
            Intrinsics.checkNotNullParameter(str2, AppMeasurementSdk.ConditionalUserProperty.NAME);
            this.id = str;
            this.asset = mAAssetType;
            this.status = hawkeyeMediaTypeStatus;
            this.name = str2;
            this.paired = z;
        }
    }
}
