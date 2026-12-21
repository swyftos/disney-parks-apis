package com.go.disney.disneycruise.onboard.data.magicband.updateinformation;

import com.go.disney.disneycruise.athome.adapter.delegate.DelegateType;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Assets.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u0013\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u000b\u0010\t\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0015\u0010\n\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\u000b\u001a\u00020\f2\b\u0010\r\u001a\u0004\u0018\u00010\u000eHÖ\u0003J\t\u0010\u000f\u001a\u00020\u0010HÖ\u0001J\t\u0010\u0011\u001a\u00020\u0012HÖ\u0001R \u0010\u0002\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\u0005¨\u0006\u0013"}, d2 = {"Lcom/go/disney/disneycruise/onboard/data/magicband/updateinformation/Assets;", "Ljava/io/Serializable;", "imipBandPlusDefaults", "Lcom/go/disney/disneycruise/onboard/data/magicband/updateinformation/ImipBandPlusDefaults;", "<init>", "(Lcom/go/disney/disneycruise/onboard/data/magicband/updateinformation/ImipBandPlusDefaults;)V", "getImipBandPlusDefaults", "()Lcom/go/disney/disneycruise/onboard/data/magicband/updateinformation/ImipBandPlusDefaults;", "setImipBandPlusDefaults", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "dcl-onboard-commons_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
public final /* data */ class Assets implements Serializable {

    @SerializedName("IMIP_BAND_PLUS_DEFAULTS")
    private ImipBandPlusDefaults imipBandPlusDefaults;

    /* JADX WARN: Illegal instructions before constructor call */
    public Assets() {
        ImipBandPlusDefaults imipBandPlusDefaults = null;
        this(imipBandPlusDefaults, 1, imipBandPlusDefaults);
    }

    public static /* synthetic */ Assets copy$default(Assets assets, ImipBandPlusDefaults imipBandPlusDefaults, int i, Object obj) {
        if ((i & 1) != 0) {
            imipBandPlusDefaults = assets.imipBandPlusDefaults;
        }
        return assets.copy(imipBandPlusDefaults);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final ImipBandPlusDefaults getImipBandPlusDefaults() {
        return this.imipBandPlusDefaults;
    }

    public final Assets copy(ImipBandPlusDefaults imipBandPlusDefaults) {
        return new Assets(imipBandPlusDefaults);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof Assets) && Intrinsics.areEqual(this.imipBandPlusDefaults, ((Assets) other).imipBandPlusDefaults);
    }

    public int hashCode() {
        ImipBandPlusDefaults imipBandPlusDefaults = this.imipBandPlusDefaults;
        if (imipBandPlusDefaults == null) {
            return 0;
        }
        return imipBandPlusDefaults.hashCode();
    }

    public String toString() {
        return "Assets(imipBandPlusDefaults=" + this.imipBandPlusDefaults + ")";
    }

    public Assets(ImipBandPlusDefaults imipBandPlusDefaults) {
        this.imipBandPlusDefaults = imipBandPlusDefaults;
    }

    public /* synthetic */ Assets(ImipBandPlusDefaults imipBandPlusDefaults, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? new ImipBandPlusDefaults(null, null, 3, null) : imipBandPlusDefaults);
    }

    public final ImipBandPlusDefaults getImipBandPlusDefaults() {
        return this.imipBandPlusDefaults;
    }

    public final void setImipBandPlusDefaults(ImipBandPlusDefaults imipBandPlusDefaults) {
        this.imipBandPlusDefaults = imipBandPlusDefaults;
    }
}
