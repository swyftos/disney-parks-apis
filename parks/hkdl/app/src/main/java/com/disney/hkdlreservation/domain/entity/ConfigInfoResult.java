package com.disney.hkdlreservation.domain.entity;

import com.disney.hkdlcore.couchbase.HKDLConfigInfo;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\u000b\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\f\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u001f\u0010\r\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005HÆ\u0001J\u0013\u0010\u000e\u001a\u00020\u00032\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0002\u0010\bR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\n¨\u0006\u0014"}, d2 = {"Lcom/disney/hkdlreservation/domain/entity/ConfigInfoResult;", "", "isSuccess", "", "configInfo", "Lcom/disney/hkdlcore/couchbase/HKDLConfigInfo;", "<init>", "(ZLcom/disney/hkdlcore/couchbase/HKDLConfigInfo;)V", "()Z", "getConfigInfo", "()Lcom/disney/hkdlcore/couchbase/HKDLConfigInfo;", "component1", "component2", "copy", "equals", "other", "hashCode", "", "toString", "", "hkdl-reservation-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class ConfigInfoResult {
    public static final int $stable = HKDLConfigInfo.$stable;
    private final HKDLConfigInfo configInfo;
    private final boolean isSuccess;

    public ConfigInfoResult(boolean z, HKDLConfigInfo hKDLConfigInfo) {
        this.isSuccess = z;
        this.configInfo = hKDLConfigInfo;
    }

    public static /* synthetic */ ConfigInfoResult copy$default(ConfigInfoResult configInfoResult, boolean z, HKDLConfigInfo hKDLConfigInfo, int i, Object obj) {
        if ((i & 1) != 0) {
            z = configInfoResult.isSuccess;
        }
        if ((i & 2) != 0) {
            hKDLConfigInfo = configInfoResult.configInfo;
        }
        return configInfoResult.copy(z, hKDLConfigInfo);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final boolean getIsSuccess() {
        return this.isSuccess;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final HKDLConfigInfo getConfigInfo() {
        return this.configInfo;
    }

    public final ConfigInfoResult copy(boolean isSuccess, HKDLConfigInfo configInfo) {
        return new ConfigInfoResult(isSuccess, configInfo);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ConfigInfoResult)) {
            return false;
        }
        ConfigInfoResult configInfoResult = (ConfigInfoResult) other;
        return this.isSuccess == configInfoResult.isSuccess && Intrinsics.areEqual(this.configInfo, configInfoResult.configInfo);
    }

    public final HKDLConfigInfo getConfigInfo() {
        return this.configInfo;
    }

    public int hashCode() {
        int iHashCode = Boolean.hashCode(this.isSuccess) * 31;
        HKDLConfigInfo hKDLConfigInfo = this.configInfo;
        return iHashCode + (hKDLConfigInfo == null ? 0 : hKDLConfigInfo.hashCode());
    }

    public final boolean isSuccess() {
        return this.isSuccess;
    }

    public String toString() {
        return "ConfigInfoResult(isSuccess=" + this.isSuccess + ", configInfo=" + this.configInfo + ")";
    }
}
