package com.disney.wdpro.photopassdownloads.domain.model;

import com.disney.wdpro.photopassdownloads.models.ProgressState;
import com.disney.wdpro.photopassdownloads.models.SnackBarState;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: DownloadsScreenState.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes4.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0014\b\u0086\b\u0018\u00002\u00020\u0001B;\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\b\b\u0002\u0010\t\u001a\u00020\b\u0012\b\b\u0002\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000f\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0012\u001a\u00020\u0011HÖ\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u001a\u0010\u0015\u001a\u00020\b2\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0015\u0010\u0016R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u001a\u001a\u0004\b\u001b\u0010\u001cR\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u0007\u0010\u001d\u001a\u0004\b\u001e\u0010\u001fR\u0017\u0010\t\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b\t\u0010 \u001a\u0004\b\t\u0010!R\u0017\u0010\u000b\u001a\u00020\n8\u0006¢\u0006\f\n\u0004\b\u000b\u0010\"\u001a\u0004\b#\u0010$¨\u0006%"}, d2 = {"Lcom/disney/wdpro/photopassdownloads/domain/model/DownloadsScreenState;", "", "Lcom/disney/wdpro/photopassdownloads/models/ProgressState;", "progressState", "Lcom/disney/wdpro/photopassdownloads/models/SnackBarState;", "snackBar", "Lcom/disney/wdpro/photopassdownloads/domain/model/TerminalError;", "terminalError", "", "isLowStorageFailure", "", "estimatedRemainingMinutes", "<init>", "(Lcom/disney/wdpro/photopassdownloads/models/ProgressState;Lcom/disney/wdpro/photopassdownloads/models/SnackBarState;Lcom/disney/wdpro/photopassdownloads/domain/model/TerminalError;ZJ)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", "Lcom/disney/wdpro/photopassdownloads/models/ProgressState;", "getProgressState", "()Lcom/disney/wdpro/photopassdownloads/models/ProgressState;", "Lcom/disney/wdpro/photopassdownloads/models/SnackBarState;", "getSnackBar", "()Lcom/disney/wdpro/photopassdownloads/models/SnackBarState;", "Lcom/disney/wdpro/photopassdownloads/domain/model/TerminalError;", "getTerminalError", "()Lcom/disney/wdpro/photopassdownloads/domain/model/TerminalError;", "Z", "()Z", "J", "getEstimatedRemainingMinutes", "()J", "photopass-downloads_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class DownloadsScreenState {
    private final long estimatedRemainingMinutes;
    private final boolean isLowStorageFailure;
    private final ProgressState progressState;
    private final SnackBarState snackBar;
    private final TerminalError terminalError;

    public DownloadsScreenState() {
        this(null, null, null, false, 0L, 31, null);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof DownloadsScreenState)) {
            return false;
        }
        DownloadsScreenState downloadsScreenState = (DownloadsScreenState) other;
        return Intrinsics.areEqual(this.progressState, downloadsScreenState.progressState) && Intrinsics.areEqual(this.snackBar, downloadsScreenState.snackBar) && Intrinsics.areEqual(this.terminalError, downloadsScreenState.terminalError) && this.isLowStorageFailure == downloadsScreenState.isLowStorageFailure && this.estimatedRemainingMinutes == downloadsScreenState.estimatedRemainingMinutes;
    }

    public int hashCode() {
        int iHashCode = ((this.progressState.hashCode() * 31) + this.snackBar.hashCode()) * 31;
        TerminalError terminalError = this.terminalError;
        return ((((iHashCode + (terminalError == null ? 0 : terminalError.hashCode())) * 31) + Boolean.hashCode(this.isLowStorageFailure)) * 31) + Long.hashCode(this.estimatedRemainingMinutes);
    }

    public String toString() {
        return "DownloadsScreenState(progressState=" + this.progressState + ", snackBar=" + this.snackBar + ", terminalError=" + this.terminalError + ", isLowStorageFailure=" + this.isLowStorageFailure + ", estimatedRemainingMinutes=" + this.estimatedRemainingMinutes + ")";
    }

    public DownloadsScreenState(ProgressState progressState, SnackBarState snackBar, TerminalError terminalError, boolean z, long j) {
        Intrinsics.checkNotNullParameter(progressState, "progressState");
        Intrinsics.checkNotNullParameter(snackBar, "snackBar");
        this.progressState = progressState;
        this.snackBar = snackBar;
        this.terminalError = terminalError;
        this.isLowStorageFailure = z;
        this.estimatedRemainingMinutes = j;
    }

    public /* synthetic */ DownloadsScreenState(ProgressState progressState, SnackBarState snackBarState, TerminalError terminalError, boolean z, long j, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? ProgressState.Idle.INSTANCE : progressState, (i & 2) != 0 ? SnackBarState.None.INSTANCE : snackBarState, (i & 4) != 0 ? null : terminalError, (i & 8) != 0 ? false : z, (i & 16) != 0 ? 0L : j);
    }

    public final ProgressState getProgressState() {
        return this.progressState;
    }

    public final SnackBarState getSnackBar() {
        return this.snackBar;
    }

    public final TerminalError getTerminalError() {
        return this.terminalError;
    }

    /* JADX INFO: renamed from: isLowStorageFailure, reason: from getter */
    public final boolean getIsLowStorageFailure() {
        return this.isLowStorageFailure;
    }

    public final long getEstimatedRemainingMinutes() {
        return this.estimatedRemainingMinutes;
    }
}
