package com.disney.wdpro.photopassdownloads.data.db.models;

import com.disney.wdpro.photopassdownloads.data.db.entities.DownloadState;
import kotlin.Metadata;

/* JADX INFO: compiled from: StateCount.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes4.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u0019\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u000b\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0014\u001a\u0004\b\u0015\u0010\f¨\u0006\u0016"}, d2 = {"Lcom/disney/wdpro/photopassdownloads/data/db/models/StateCount;", "", "Lcom/disney/wdpro/photopassdownloads/data/db/entities/DownloadState;", "state", "", "count", "<init>", "(Lcom/disney/wdpro/photopassdownloads/data/db/entities/DownloadState;I)V", "", "toString", "()Ljava/lang/String;", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Lcom/disney/wdpro/photopassdownloads/data/db/entities/DownloadState;", "getState", "()Lcom/disney/wdpro/photopassdownloads/data/db/entities/DownloadState;", "I", "getCount", "photopass-downloads_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class StateCount {
    private final int count;
    private final DownloadState state;

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof StateCount)) {
            return false;
        }
        StateCount stateCount = (StateCount) other;
        return this.state == stateCount.state && this.count == stateCount.count;
    }

    public int hashCode() {
        DownloadState downloadState = this.state;
        return ((downloadState == null ? 0 : downloadState.hashCode()) * 31) + Integer.hashCode(this.count);
    }

    public String toString() {
        return "StateCount(state=" + this.state + ", count=" + this.count + ")";
    }

    public StateCount(DownloadState downloadState, int i) {
        this.state = downloadState;
        this.count = i;
    }

    public final DownloadState getState() {
        return this.state;
    }

    public final int getCount() {
        return this.count;
    }
}
