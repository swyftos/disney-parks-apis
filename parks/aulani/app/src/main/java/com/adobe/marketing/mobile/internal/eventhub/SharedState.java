package com.adobe.marketing.mobile.internal.eventhub;

import com.adobe.marketing.mobile.SharedStateResult;
import com.adobe.marketing.mobile.SharedStateStatus;
import com.adobe.marketing.mobile.aepcomposeui.AepUIConstants;
import com.adobe.marketing.mobile.assurance.internal.AssuranceConstants;
import com.disney.id.android.Guest;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: SharedStateManager.kt */
/* JADX INFO: loaded from: aulani-dex\classes4.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0082\b\u0018\u00002\u00020\u0001B-\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0016\u0010\u0006\u001a\u0012\u0012\u0004\u0012\u00020\b\u0012\u0006\u0012\u0004\u0018\u00010\u0001\u0018\u00010\u0007¢\u0006\u0002\u0010\tJ\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0005HÆ\u0003J\u0019\u0010\u0012\u001a\u0012\u0012\u0004\u0012\u00020\b\u0012\u0006\u0012\u0004\u0018\u00010\u0001\u0018\u00010\u0007HÆ\u0003J7\u0010\u0013\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\u0018\b\u0002\u0010\u0006\u001a\u0012\u0012\u0004\u0012\u00020\b\u0012\u0006\u0012\u0004\u0018\u00010\u0001\u0018\u00010\u0007HÆ\u0001J\u0013\u0010\u0014\u001a\u00020\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\u0006\u0010\u0017\u001a\u00020\u0018J\t\u0010\u0019\u001a\u00020\u0003HÖ\u0001J\t\u0010\u001a\u001a\u00020\bHÖ\u0001R!\u0010\u0006\u001a\u0012\u0012\u0004\u0012\u00020\b\u0012\u0006\u0012\u0004\u0018\u00010\u0001\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u001b"}, d2 = {"Lcom/adobe/marketing/mobile/internal/eventhub/SharedState;", "", "version", "", AssuranceConstants.QuickConnect.DEVICE_API_PATH_STATUS, "Lcom/adobe/marketing/mobile/SharedStateStatus;", Guest.DATA, "", "", "(ILcom/adobe/marketing/mobile/SharedStateStatus;Ljava/util/Map;)V", "getData", "()Ljava/util/Map;", "getStatus", "()Lcom/adobe/marketing/mobile/SharedStateStatus;", "getVersion", "()I", "component1", "component2", "component3", "copy", "equals", "", "other", "getResult", "Lcom/adobe/marketing/mobile/SharedStateResult;", "hashCode", "toString", "core_phoneRelease"}, k = 1, mv = {1, 5, 1}, xi = AepUIConstants.DefaultAepUIStyle.IMAGE_PROGRESS_SPINNER_SIZE)
final /* data */ class SharedState {
    private final Map<String, Object> data;
    private final SharedStateStatus status;
    private final int version;

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ SharedState copy$default(SharedState sharedState, int i, SharedStateStatus sharedStateStatus, Map map, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            i = sharedState.version;
        }
        if ((i2 & 2) != 0) {
            sharedStateStatus = sharedState.status;
        }
        if ((i2 & 4) != 0) {
            map = sharedState.data;
        }
        return sharedState.copy(i, sharedStateStatus, map);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final int getVersion() {
        return this.version;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final SharedStateStatus getStatus() {
        return this.status;
    }

    public final Map<String, Object> component3() {
        return this.data;
    }

    public final SharedState copy(int version, SharedStateStatus status, Map<String, ? extends Object> data) {
        Intrinsics.checkNotNullParameter(status, AssuranceConstants.QuickConnect.DEVICE_API_PATH_STATUS);
        return new SharedState(version, status, data);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SharedState)) {
            return false;
        }
        SharedState sharedState = (SharedState) other;
        return this.version == sharedState.version && this.status == sharedState.status && Intrinsics.areEqual(this.data, sharedState.data);
    }

    public int hashCode() {
        int iHashCode = ((Integer.hashCode(this.version) * 31) + this.status.hashCode()) * 31;
        Map<String, Object> map = this.data;
        return iHashCode + (map == null ? 0 : map.hashCode());
    }

    public String toString() {
        return "SharedState(version=" + this.version + ", status=" + this.status + ", data=" + this.data + ')';
    }

    public SharedState(int i, SharedStateStatus sharedStateStatus, Map<String, ? extends Object> map) {
        Intrinsics.checkNotNullParameter(sharedStateStatus, AssuranceConstants.QuickConnect.DEVICE_API_PATH_STATUS);
        this.version = i;
        this.status = sharedStateStatus;
        this.data = map;
    }

    public final Map<String, Object> getData() {
        return this.data;
    }

    public final SharedStateStatus getStatus() {
        return this.status;
    }

    public final int getVersion() {
        return this.version;
    }

    public final SharedStateResult getResult() {
        return new SharedStateResult(this.status, this.data);
    }
}
