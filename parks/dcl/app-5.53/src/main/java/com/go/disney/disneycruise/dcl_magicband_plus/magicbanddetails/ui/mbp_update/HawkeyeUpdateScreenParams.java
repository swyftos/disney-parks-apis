package com.go.disney.disneycruise.dcl_magicband_plus.magicbanddetails.ui.mbp_update;

import android.os.Parcel;
import android.os.Parcelable;
import com.go.disney.disneycruise.athome.adapter.delegate.DelegateType;
import com.go.disney.disneycruise.onboard.data.magicband.model.Assets;
import com.go.disney.disneycruise.onboard.data.magicband.model.MagicBandConfiguration;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ScreenInputModels.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0013\b\u0087\b\u0018\u00002\u00020\u0001B3\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\n\u001a\u0004\u0018\u00010\t¢\u0006\u0004\b\u000b\u0010\fJ\u001d\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\u000f¢\u0006\u0004\b\u0012\u0010\u0013J\r\u0010\u0014\u001a\u00020\u000f¢\u0006\u0004\b\u0014\u0010\u0015J\u0010\u0010\u0016\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0016\u0010\u0017J\u0010\u0010\u0018\u001a\u00020\u000fHÖ\u0001¢\u0006\u0004\b\u0018\u0010\u0015J\u001a\u0010\u001c\u001a\u00020\u001b2\b\u0010\u001a\u001a\u0004\u0018\u00010\u0019HÖ\u0003¢\u0006\u0004\b\u001c\u0010\u001dR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u001e\u001a\u0004\b\u001f\u0010\u0017R\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0004\u0010\u001e\u001a\u0004\b \u0010\u0017R\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u0006\u0010!\u001a\u0004\b\"\u0010#R$\u0010\b\u001a\u0004\u0018\u00010\u00078\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\b\u0010$\u001a\u0004\b%\u0010&\"\u0004\b'\u0010(R$\u0010\n\u001a\u0004\u0018\u00010\t8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\n\u0010)\u001a\u0004\b*\u0010+\"\u0004\b,\u0010-¨\u0006."}, d2 = {"Lcom/go/disney/disneycruise/dcl_magicband_plus/magicbanddetails/ui/mbp_update/HawkeyeUpdateScreenParams;", "Landroid/os/Parcelable;", "", "vid", "displayId", "Lcom/go/disney/disneycruise/dcl_magicband_plus/magicbanddetails/ui/mbp_update/HawkeyeUpdateType;", "updateType", "Lcom/go/disney/disneycruise/onboard/data/magicband/model/Assets;", "assets", "Lcom/go/disney/disneycruise/onboard/data/magicband/model/MagicBandConfiguration;", "configuration", "<init>", "(Ljava/lang/String;Ljava/lang/String;Lcom/go/disney/disneycruise/dcl_magicband_plus/magicbanddetails/ui/mbp_update/HawkeyeUpdateType;Lcom/go/disney/disneycruise/onboard/data/magicband/model/Assets;Lcom/go/disney/disneycruise/onboard/data/magicband/model/MagicBandConfiguration;)V", "Landroid/os/Parcel;", "dest", "", "flags", "", "writeToParcel", "(Landroid/os/Parcel;I)V", "describeContents", "()I", "toString", "()Ljava/lang/String;", "hashCode", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getVid", "getDisplayId", "Lcom/go/disney/disneycruise/dcl_magicband_plus/magicbanddetails/ui/mbp_update/HawkeyeUpdateType;", "getUpdateType", "()Lcom/go/disney/disneycruise/dcl_magicband_plus/magicbanddetails/ui/mbp_update/HawkeyeUpdateType;", "Lcom/go/disney/disneycruise/onboard/data/magicband/model/Assets;", "getAssets", "()Lcom/go/disney/disneycruise/onboard/data/magicband/model/Assets;", "setAssets", "(Lcom/go/disney/disneycruise/onboard/data/magicband/model/Assets;)V", "Lcom/go/disney/disneycruise/onboard/data/magicband/model/MagicBandConfiguration;", "getConfiguration", "()Lcom/go/disney/disneycruise/onboard/data/magicband/model/MagicBandConfiguration;", "setConfiguration", "(Lcom/go/disney/disneycruise/onboard/data/magicband/model/MagicBandConfiguration;)V", "dcl-magicband-plus_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
public final /* data */ class HawkeyeUpdateScreenParams implements Parcelable {
    public static final Parcelable.Creator<HawkeyeUpdateScreenParams> CREATOR = new Creator();
    private Assets assets;
    private MagicBandConfiguration configuration;
    private final String displayId;
    private final HawkeyeUpdateType updateType;
    private final String vid;

    /* JADX INFO: compiled from: ScreenInputModels.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
    public static final class Creator implements Parcelable.Creator<HawkeyeUpdateScreenParams> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final HawkeyeUpdateScreenParams createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new HawkeyeUpdateScreenParams(parcel.readString(), parcel.readString(), (HawkeyeUpdateType) parcel.readParcelable(HawkeyeUpdateScreenParams.class.getClassLoader()), (Assets) parcel.readSerializable(), (MagicBandConfiguration) parcel.readSerializable());
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final HawkeyeUpdateScreenParams[] newArray(int i) {
            return new HawkeyeUpdateScreenParams[i];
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
        if (!(other instanceof HawkeyeUpdateScreenParams)) {
            return false;
        }
        HawkeyeUpdateScreenParams hawkeyeUpdateScreenParams = (HawkeyeUpdateScreenParams) other;
        return Intrinsics.areEqual(this.vid, hawkeyeUpdateScreenParams.vid) && Intrinsics.areEqual(this.displayId, hawkeyeUpdateScreenParams.displayId) && Intrinsics.areEqual(this.updateType, hawkeyeUpdateScreenParams.updateType) && Intrinsics.areEqual(this.assets, hawkeyeUpdateScreenParams.assets) && Intrinsics.areEqual(this.configuration, hawkeyeUpdateScreenParams.configuration);
    }

    public int hashCode() {
        int iHashCode = ((((this.vid.hashCode() * 31) + this.displayId.hashCode()) * 31) + this.updateType.hashCode()) * 31;
        Assets assets = this.assets;
        int iHashCode2 = (iHashCode + (assets == null ? 0 : assets.hashCode())) * 31;
        MagicBandConfiguration magicBandConfiguration = this.configuration;
        return iHashCode2 + (magicBandConfiguration != null ? magicBandConfiguration.hashCode() : 0);
    }

    public String toString() {
        return "HawkeyeUpdateScreenParams(vid=" + this.vid + ", displayId=" + this.displayId + ", updateType=" + this.updateType + ", assets=" + this.assets + ", configuration=" + this.configuration + ")";
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int flags) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeString(this.vid);
        dest.writeString(this.displayId);
        dest.writeParcelable(this.updateType, flags);
        dest.writeSerializable(this.assets);
        dest.writeSerializable(this.configuration);
    }

    public HawkeyeUpdateScreenParams(String str, String str2, HawkeyeUpdateType hawkeyeUpdateType, Assets assets, MagicBandConfiguration magicBandConfiguration) {
        Intrinsics.checkNotNullParameter(str, "vid");
        Intrinsics.checkNotNullParameter(str2, "displayId");
        Intrinsics.checkNotNullParameter(hawkeyeUpdateType, "updateType");
        this.vid = str;
        this.displayId = str2;
        this.updateType = hawkeyeUpdateType;
        this.assets = assets;
        this.configuration = magicBandConfiguration;
    }

    public final String getVid() {
        return this.vid;
    }

    public final String getDisplayId() {
        return this.displayId;
    }

    public final HawkeyeUpdateType getUpdateType() {
        return this.updateType;
    }

    public final Assets getAssets() {
        return this.assets;
    }

    public final void setAssets(Assets assets) {
        this.assets = assets;
    }

    public final MagicBandConfiguration getConfiguration() {
        return this.configuration;
    }

    public final void setConfiguration(MagicBandConfiguration magicBandConfiguration) {
        this.configuration = magicBandConfiguration;
    }
}
