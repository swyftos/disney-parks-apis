package com.go.disney.disneycruise.onboard.data.magicband.model;

import com.go.disney.disneycruise.athome.adapter.delegate.DelegateType;
import java.io.Serializable;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: MagicBandConfiguration.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0013\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B+\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\b\u0010\tJ\u000b\u0010\u0016\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0017\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\u0018\u001a\u0004\u0018\u00010\u0007HÆ\u0003J-\u0010\u0019\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÆ\u0001J\u0013\u0010\u001a\u001a\u00020\u001b2\b\u0010\u001c\u001a\u0004\u0018\u00010\u001dHÖ\u0003J\t\u0010\u001e\u001a\u00020\u001fHÖ\u0001J\t\u0010 \u001a\u00020!HÖ\u0001R\u001c\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\n\u0010\u000b\"\u0004\b\f\u0010\rR\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\u0011R\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u0007X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0012\u0010\u0013\"\u0004\b\u0014\u0010\u0015¨\u0006\""}, d2 = {"Lcom/go/disney/disneycruise/onboard/data/magicband/model/MagicBandConfiguration;", "Ljava/io/Serializable;", "longerThanExpectedInSeconds", "Lcom/go/disney/disneycruise/onboard/data/magicband/model/LongerThanExpectedInSeconds;", "updateEstimatedTimes", "Lcom/go/disney/disneycruise/onboard/data/magicband/model/UpdateEstimatedTimes;", "processTimeoutInSeconds", "Lcom/go/disney/disneycruise/onboard/data/magicband/model/ProcessTimeoutInSeconds;", "<init>", "(Lcom/go/disney/disneycruise/onboard/data/magicband/model/LongerThanExpectedInSeconds;Lcom/go/disney/disneycruise/onboard/data/magicband/model/UpdateEstimatedTimes;Lcom/go/disney/disneycruise/onboard/data/magicband/model/ProcessTimeoutInSeconds;)V", "getLongerThanExpectedInSeconds", "()Lcom/go/disney/disneycruise/onboard/data/magicband/model/LongerThanExpectedInSeconds;", "setLongerThanExpectedInSeconds", "(Lcom/go/disney/disneycruise/onboard/data/magicband/model/LongerThanExpectedInSeconds;)V", "getUpdateEstimatedTimes", "()Lcom/go/disney/disneycruise/onboard/data/magicband/model/UpdateEstimatedTimes;", "setUpdateEstimatedTimes", "(Lcom/go/disney/disneycruise/onboard/data/magicband/model/UpdateEstimatedTimes;)V", "getProcessTimeoutInSeconds", "()Lcom/go/disney/disneycruise/onboard/data/magicband/model/ProcessTimeoutInSeconds;", "setProcessTimeoutInSeconds", "(Lcom/go/disney/disneycruise/onboard/data/magicband/model/ProcessTimeoutInSeconds;)V", "component1", "component2", "component3", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "dcl-onboard-commons_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
public final /* data */ class MagicBandConfiguration implements Serializable {
    private LongerThanExpectedInSeconds longerThanExpectedInSeconds;
    private ProcessTimeoutInSeconds processTimeoutInSeconds;
    private UpdateEstimatedTimes updateEstimatedTimes;

    public MagicBandConfiguration() {
        this(null, null, null, 7, null);
    }

    public static /* synthetic */ MagicBandConfiguration copy$default(MagicBandConfiguration magicBandConfiguration, LongerThanExpectedInSeconds longerThanExpectedInSeconds, UpdateEstimatedTimes updateEstimatedTimes, ProcessTimeoutInSeconds processTimeoutInSeconds, int i, Object obj) {
        if ((i & 1) != 0) {
            longerThanExpectedInSeconds = magicBandConfiguration.longerThanExpectedInSeconds;
        }
        if ((i & 2) != 0) {
            updateEstimatedTimes = magicBandConfiguration.updateEstimatedTimes;
        }
        if ((i & 4) != 0) {
            processTimeoutInSeconds = magicBandConfiguration.processTimeoutInSeconds;
        }
        return magicBandConfiguration.copy(longerThanExpectedInSeconds, updateEstimatedTimes, processTimeoutInSeconds);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final LongerThanExpectedInSeconds getLongerThanExpectedInSeconds() {
        return this.longerThanExpectedInSeconds;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final UpdateEstimatedTimes getUpdateEstimatedTimes() {
        return this.updateEstimatedTimes;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final ProcessTimeoutInSeconds getProcessTimeoutInSeconds() {
        return this.processTimeoutInSeconds;
    }

    public final MagicBandConfiguration copy(LongerThanExpectedInSeconds longerThanExpectedInSeconds, UpdateEstimatedTimes updateEstimatedTimes, ProcessTimeoutInSeconds processTimeoutInSeconds) {
        return new MagicBandConfiguration(longerThanExpectedInSeconds, updateEstimatedTimes, processTimeoutInSeconds);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof MagicBandConfiguration)) {
            return false;
        }
        MagicBandConfiguration magicBandConfiguration = (MagicBandConfiguration) other;
        return Intrinsics.areEqual(this.longerThanExpectedInSeconds, magicBandConfiguration.longerThanExpectedInSeconds) && Intrinsics.areEqual(this.updateEstimatedTimes, magicBandConfiguration.updateEstimatedTimes) && Intrinsics.areEqual(this.processTimeoutInSeconds, magicBandConfiguration.processTimeoutInSeconds);
    }

    public int hashCode() {
        LongerThanExpectedInSeconds longerThanExpectedInSeconds = this.longerThanExpectedInSeconds;
        int iHashCode = (longerThanExpectedInSeconds == null ? 0 : longerThanExpectedInSeconds.hashCode()) * 31;
        UpdateEstimatedTimes updateEstimatedTimes = this.updateEstimatedTimes;
        int iHashCode2 = (iHashCode + (updateEstimatedTimes == null ? 0 : updateEstimatedTimes.hashCode())) * 31;
        ProcessTimeoutInSeconds processTimeoutInSeconds = this.processTimeoutInSeconds;
        return iHashCode2 + (processTimeoutInSeconds != null ? processTimeoutInSeconds.hashCode() : 0);
    }

    public String toString() {
        return "MagicBandConfiguration(longerThanExpectedInSeconds=" + this.longerThanExpectedInSeconds + ", updateEstimatedTimes=" + this.updateEstimatedTimes + ", processTimeoutInSeconds=" + this.processTimeoutInSeconds + ")";
    }

    public MagicBandConfiguration(LongerThanExpectedInSeconds longerThanExpectedInSeconds, UpdateEstimatedTimes updateEstimatedTimes, ProcessTimeoutInSeconds processTimeoutInSeconds) {
        this.longerThanExpectedInSeconds = longerThanExpectedInSeconds;
        this.updateEstimatedTimes = updateEstimatedTimes;
        this.processTimeoutInSeconds = processTimeoutInSeconds;
    }

    public /* synthetic */ MagicBandConfiguration(LongerThanExpectedInSeconds longerThanExpectedInSeconds, UpdateEstimatedTimes updateEstimatedTimes, ProcessTimeoutInSeconds processTimeoutInSeconds, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? new LongerThanExpectedInSeconds(null, null, null, 7, null) : longerThanExpectedInSeconds, (i & 2) != 0 ? new UpdateEstimatedTimes(null, null, null, 7, null) : updateEstimatedTimes, (i & 4) != 0 ? new ProcessTimeoutInSeconds(null, null, null, 7, null) : processTimeoutInSeconds);
    }

    public final LongerThanExpectedInSeconds getLongerThanExpectedInSeconds() {
        return this.longerThanExpectedInSeconds;
    }

    public final void setLongerThanExpectedInSeconds(LongerThanExpectedInSeconds longerThanExpectedInSeconds) {
        this.longerThanExpectedInSeconds = longerThanExpectedInSeconds;
    }

    public final UpdateEstimatedTimes getUpdateEstimatedTimes() {
        return this.updateEstimatedTimes;
    }

    public final void setUpdateEstimatedTimes(UpdateEstimatedTimes updateEstimatedTimes) {
        this.updateEstimatedTimes = updateEstimatedTimes;
    }

    public final ProcessTimeoutInSeconds getProcessTimeoutInSeconds() {
        return this.processTimeoutInSeconds;
    }

    public final void setProcessTimeoutInSeconds(ProcessTimeoutInSeconds processTimeoutInSeconds) {
        this.processTimeoutInSeconds = processTimeoutInSeconds;
    }
}
