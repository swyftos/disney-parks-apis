package com.disney.wdpro.photopassdownloads.data.datasource;

import com.disney.wdpro.photopassdownloads.domain.model.TerminalError;
import com.disney.wdpro.photopassdownloads.utils.DownloadTimeEstimator;
import javax.inject.Inject;
import javax.inject.Singleton;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.flow.StateFlowKt;

/* JADX INFO: compiled from: DownloadStatusDataSource.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes4.dex */
@Singleton
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\t\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\t\b\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u0006J\u0006\u0010\u0014\u001a\u00020\u0012J\u0006\u0010\u0015\u001a\u00020\u0012J\u0006\u0010\u0016\u001a\u00020\u0012J\u0006\u0010\u0017\u001a\u00020\u0012J\u0016\u0010\u0018\u001a\u00020\u00122\u0006\u0010\u0019\u001a\u00020\u001a2\u0006\u0010\u001b\u001a\u00020\u001aJ\u0006\u0010\u001c\u001a\u00020\u0012J\u0006\u0010\u001d\u001a\u00020\u001eR\u0016\u0010\u0004\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00060\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u0019\u0010\u0007\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00060\b¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0014\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\f0\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u0017\u0010\r\u001a\b\u0012\u0004\u0012\u00020\f0\b¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\nR\u000e\u0010\u000f\u001a\u00020\u0010X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u001f"}, d2 = {"Lcom/disney/wdpro/photopassdownloads/data/datasource/DownloadStatusDataSource;", "", "<init>", "()V", "_terminalError", "Lkotlinx/coroutines/flow/MutableStateFlow;", "Lcom/disney/wdpro/photopassdownloads/domain/model/TerminalError;", "terminalError", "Lkotlinx/coroutines/flow/StateFlow;", "getTerminalError", "()Lkotlinx/coroutines/flow/StateFlow;", "_startupFailed", "", "startupFailed", "getStartupFailed", "timeEstimator", "Lcom/disney/wdpro/photopassdownloads/utils/DownloadTimeEstimator;", "reportTerminalError", "", "error", "clearTerminalError", "reportStartupFailure", "clearStartupFailure", "startTiming", "updateTiming", "completed", "", "total", "clearTiming", "estimatedRemainingMinutes", "", "photopass-downloads_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class DownloadStatusDataSource {
    private final MutableStateFlow<Boolean> _startupFailed;
    private final MutableStateFlow<TerminalError> _terminalError;
    private final StateFlow<Boolean> startupFailed;
    private final StateFlow<TerminalError> terminalError;
    private final DownloadTimeEstimator timeEstimator;

    @Inject
    public DownloadStatusDataSource() {
        MutableStateFlow<TerminalError> MutableStateFlow = StateFlowKt.MutableStateFlow((Object) null);
        this._terminalError = MutableStateFlow;
        this.terminalError = FlowKt.asStateFlow(MutableStateFlow);
        MutableStateFlow<Boolean> MutableStateFlow2 = StateFlowKt.MutableStateFlow(Boolean.FALSE);
        this._startupFailed = MutableStateFlow2;
        this.startupFailed = FlowKt.asStateFlow(MutableStateFlow2);
        this.timeEstimator = new DownloadTimeEstimator();
    }

    public final StateFlow<TerminalError> getTerminalError() {
        return this.terminalError;
    }

    public final StateFlow<Boolean> getStartupFailed() {
        return this.startupFailed;
    }

    public final void reportTerminalError(TerminalError error) {
        Intrinsics.checkNotNullParameter(error, "error");
        this._terminalError.setValue(error);
    }

    public final void clearTerminalError() {
        this._terminalError.setValue((Object) null);
    }

    public final void reportStartupFailure() {
        this._startupFailed.setValue(Boolean.TRUE);
    }

    public final void clearStartupFailure() {
        this._startupFailed.setValue(Boolean.FALSE);
    }

    public final void startTiming() {
        this.timeEstimator.start();
    }

    public final void updateTiming(int completed, int total) {
        this.timeEstimator.update(completed, total);
    }

    public final void clearTiming() {
        this.timeEstimator.clear();
    }

    public final long estimatedRemainingMinutes() {
        return this.timeEstimator.estimateRemainingMinutes();
    }
}
