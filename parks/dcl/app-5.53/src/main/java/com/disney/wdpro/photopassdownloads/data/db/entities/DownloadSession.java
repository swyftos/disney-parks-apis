package com.disney.wdpro.photopassdownloads.data.db.entities;

import com.disney.wdpro.photopassdownloads.data.db.models.OverallState;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: DownloadSession.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes4.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0011\b\u0087\b\u0018\u00002\u00020\u0001B1\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006\u0012\b\b\u0002\u0010\b\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000e\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u001a\u0010\u0011\u001a\u00020\u00062\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R\u001a\u0010\u0003\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0013\u001a\u0004\b\u0014\u0010\u000fR\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017R\u001a\u0010\u0007\u001a\u00020\u00068\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010\u0018\u001a\u0004\b\u0019\u0010\u001aR\u001a\u0010\b\u001a\u00020\u00068\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010\u0018\u001a\u0004\b\u001b\u0010\u001a¨\u0006\u001c"}, d2 = {"Lcom/disney/wdpro/photopassdownloads/data/db/entities/DownloadSession;", "", "", "id", "Lcom/disney/wdpro/photopassdownloads/data/db/models/OverallState;", "state", "", "notificationDisplayed", "retried", "<init>", "(ILcom/disney/wdpro/photopassdownloads/data/db/models/OverallState;ZZ)V", "", "toString", "()Ljava/lang/String;", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", "I", "getId", "Lcom/disney/wdpro/photopassdownloads/data/db/models/OverallState;", "getState", "()Lcom/disney/wdpro/photopassdownloads/data/db/models/OverallState;", "Z", "getNotificationDisplayed", "()Z", "getRetried", "photopass-downloads_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class DownloadSession {
    private final int id;
    private final boolean notificationDisplayed;
    private final boolean retried;
    private final OverallState state;

    public DownloadSession() {
        this(0, null, false, false, 15, null);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof DownloadSession)) {
            return false;
        }
        DownloadSession downloadSession = (DownloadSession) other;
        return this.id == downloadSession.id && this.state == downloadSession.state && this.notificationDisplayed == downloadSession.notificationDisplayed && this.retried == downloadSession.retried;
    }

    public int hashCode() {
        int iHashCode = Integer.hashCode(this.id) * 31;
        OverallState overallState = this.state;
        return ((((iHashCode + (overallState == null ? 0 : overallState.hashCode())) * 31) + Boolean.hashCode(this.notificationDisplayed)) * 31) + Boolean.hashCode(this.retried);
    }

    public String toString() {
        return "DownloadSession(id=" + this.id + ", state=" + this.state + ", notificationDisplayed=" + this.notificationDisplayed + ", retried=" + this.retried + ")";
    }

    public DownloadSession(int i, OverallState overallState, boolean z, boolean z2) {
        this.id = i;
        this.state = overallState;
        this.notificationDisplayed = z;
        this.retried = z2;
    }

    public /* synthetic */ DownloadSession(int i, OverallState overallState, boolean z, boolean z2, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? 0 : i, (i2 & 2) != 0 ? null : overallState, (i2 & 4) != 0 ? true : z, (i2 & 8) != 0 ? false : z2);
    }

    public final OverallState getState() {
        return this.state;
    }

    public final boolean getNotificationDisplayed() {
        return this.notificationDisplayed;
    }

    public final boolean getRetried() {
        return this.retried;
    }
}
