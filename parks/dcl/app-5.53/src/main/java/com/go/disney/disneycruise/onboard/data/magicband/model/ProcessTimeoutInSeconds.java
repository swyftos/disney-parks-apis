package com.go.disney.disneycruise.onboard.data.magicband.model;

import com.go.disney.disneycruise.athome.adapter.delegate.DelegateType;
import java.io.Serializable;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ProcessTimeoutInSeconds.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0013\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B+\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\u0011\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\tJ\u0010\u0010\u0012\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\tJ\u0010\u0010\u0013\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\tJ2\u0010\u0014\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003HÆ\u0001¢\u0006\u0002\u0010\u0015J\u0013\u0010\u0016\u001a\u00020\u00172\b\u0010\u0018\u001a\u0004\u0018\u00010\u0019HÖ\u0003J\t\u0010\u001a\u001a\u00020\u0003HÖ\u0001J\t\u0010\u001b\u001a\u00020\u001cHÖ\u0001R\u001e\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u0010\n\u0002\u0010\f\u001a\u0004\b\b\u0010\t\"\u0004\b\n\u0010\u000bR\u001e\u0010\u0004\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u0010\n\u0002\u0010\f\u001a\u0004\b\r\u0010\t\"\u0004\b\u000e\u0010\u000bR\u001e\u0010\u0005\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u0010\n\u0002\u0010\f\u001a\u0004\b\u000f\u0010\t\"\u0004\b\u0010\u0010\u000b¨\u0006\u001d"}, d2 = {"Lcom/go/disney/disneycruise/onboard/data/magicband/model/ProcessTimeoutInSeconds;", "Ljava/io/Serializable;", "asset", "", "assetAndFirmware", "firmware", "<init>", "(Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;)V", "getAsset", "()Ljava/lang/Integer;", "setAsset", "(Ljava/lang/Integer;)V", "Ljava/lang/Integer;", "getAssetAndFirmware", "setAssetAndFirmware", "getFirmware", "setFirmware", "component1", "component2", "component3", "copy", "(Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;)Lcom/go/disney/disneycruise/onboard/data/magicband/model/ProcessTimeoutInSeconds;", "equals", "", "other", "", "hashCode", "toString", "", "dcl-onboard-commons_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
public final /* data */ class ProcessTimeoutInSeconds implements Serializable {
    private Integer asset;
    private Integer assetAndFirmware;
    private Integer firmware;

    public ProcessTimeoutInSeconds() {
        this(null, null, null, 7, null);
    }

    public static /* synthetic */ ProcessTimeoutInSeconds copy$default(ProcessTimeoutInSeconds processTimeoutInSeconds, Integer num, Integer num2, Integer num3, int i, Object obj) {
        if ((i & 1) != 0) {
            num = processTimeoutInSeconds.asset;
        }
        if ((i & 2) != 0) {
            num2 = processTimeoutInSeconds.assetAndFirmware;
        }
        if ((i & 4) != 0) {
            num3 = processTimeoutInSeconds.firmware;
        }
        return processTimeoutInSeconds.copy(num, num2, num3);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final Integer getAsset() {
        return this.asset;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final Integer getAssetAndFirmware() {
        return this.assetAndFirmware;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final Integer getFirmware() {
        return this.firmware;
    }

    public final ProcessTimeoutInSeconds copy(Integer asset, Integer assetAndFirmware, Integer firmware) {
        return new ProcessTimeoutInSeconds(asset, assetAndFirmware, firmware);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ProcessTimeoutInSeconds)) {
            return false;
        }
        ProcessTimeoutInSeconds processTimeoutInSeconds = (ProcessTimeoutInSeconds) other;
        return Intrinsics.areEqual(this.asset, processTimeoutInSeconds.asset) && Intrinsics.areEqual(this.assetAndFirmware, processTimeoutInSeconds.assetAndFirmware) && Intrinsics.areEqual(this.firmware, processTimeoutInSeconds.firmware);
    }

    public int hashCode() {
        Integer num = this.asset;
        int iHashCode = (num == null ? 0 : num.hashCode()) * 31;
        Integer num2 = this.assetAndFirmware;
        int iHashCode2 = (iHashCode + (num2 == null ? 0 : num2.hashCode())) * 31;
        Integer num3 = this.firmware;
        return iHashCode2 + (num3 != null ? num3.hashCode() : 0);
    }

    public String toString() {
        return "ProcessTimeoutInSeconds(asset=" + this.asset + ", assetAndFirmware=" + this.assetAndFirmware + ", firmware=" + this.firmware + ")";
    }

    public ProcessTimeoutInSeconds(Integer num, Integer num2, Integer num3) {
        this.asset = num;
        this.assetAndFirmware = num2;
        this.firmware = num3;
    }

    public /* synthetic */ ProcessTimeoutInSeconds(Integer num, Integer num2, Integer num3, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : num, (i & 2) != 0 ? null : num2, (i & 4) != 0 ? null : num3);
    }

    public final Integer getAsset() {
        return this.asset;
    }

    public final void setAsset(Integer num) {
        this.asset = num;
    }

    public final Integer getAssetAndFirmware() {
        return this.assetAndFirmware;
    }

    public final void setAssetAndFirmware(Integer num) {
        this.assetAndFirmware = num;
    }

    public final Integer getFirmware() {
        return this.firmware;
    }

    public final void setFirmware(Integer num) {
        this.firmware = num;
    }
}
