package com.disney.wdpro.photopassdownloads.ui;

import com.disney.wdpro.photopassdownloads.domain.model.DownloadsScreenState;
import com.disney.wdpro.photopassdownloads.models.ProgressState;
import com.disney.wdpro.photopassdownloads.models.UiState;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: DownloadsUiMapper.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes4.dex */
@Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u001a\n\u0010\u0000\u001a\u00020\u0001*\u00020\u0002¨\u0006\u0003"}, d2 = {"toUiState", "Lcom/disney/wdpro/photopassdownloads/models/UiState;", "Lcom/disney/wdpro/photopassdownloads/domain/model/DownloadsScreenState;", "photopass-downloads_release"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class DownloadsUiMapperKt {
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final UiState toUiState(DownloadsScreenState downloadsScreenState) throws NoWhenBranchMatchedException {
        Intrinsics.checkNotNullParameter(downloadsScreenState, "<this>");
        if (downloadsScreenState.getIsLowStorageFailure() && (downloadsScreenState.getProgressState() instanceof ProgressState.AllFailed)) {
            return UiState.LowStorage.INSTANCE;
        }
        ProgressState progressState = downloadsScreenState.getProgressState();
        if (progressState instanceof ProgressState.Idle) {
            return UiState.InProgress.INSTANCE;
        }
        if (progressState instanceof ProgressState.InProgress) {
            ProgressState.InProgress inProgress = (ProgressState.InProgress) progressState;
            return inProgress.getRetried() ? new UiState.InProgressRetried(inProgress.getTotal()) : UiState.InProgress.INSTANCE;
        }
        if (progressState instanceof ProgressState.AllCompleted) {
            return UiState.AllCompleted.INSTANCE;
        }
        if (progressState instanceof ProgressState.PartialFailed) {
            return new UiState.PartialFailed(((ProgressState.PartialFailed) progressState).getFailedCount());
        }
        if (progressState instanceof ProgressState.AllFailed) {
            return UiState.AllFailed.INSTANCE;
        }
        throw new NoWhenBranchMatchedException();
    }
}
