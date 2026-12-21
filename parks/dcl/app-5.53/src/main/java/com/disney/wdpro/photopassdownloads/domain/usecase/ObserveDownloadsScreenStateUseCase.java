package com.disney.wdpro.photopassdownloads.domain.usecase;

import com.disney.wdpro.photopassdownloads.data.db.entities.DownloadSession;
import com.disney.wdpro.photopassdownloads.data.db.models.OverallState;
import com.disney.wdpro.photopassdownloads.data.db.models.StateCount;
import com.disney.wdpro.photopassdownloads.data.repository.DownloadRepository;
import com.disney.wdpro.photopassdownloads.domain.model.DownloadsScreenState;
import com.disney.wdpro.photopassdownloads.domain.model.TerminalError;
import com.disney.wdpro.photopassdownloads.models.ModelExtKt;
import com.disney.wdpro.photopassdownloads.models.ProgressState;
import com.disney.wdpro.photopassdownloads.models.SnackBarState;
import java.util.List;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function5;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;

/* JADX INFO: compiled from: ObserveDownloadsScreenStateUseCase.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes4.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007H\u0086\u0002J\u0010\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\fH\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\r"}, d2 = {"Lcom/disney/wdpro/photopassdownloads/domain/usecase/ObserveDownloadsScreenStateUseCase;", "", "repository", "Lcom/disney/wdpro/photopassdownloads/data/repository/DownloadRepository;", "<init>", "(Lcom/disney/wdpro/photopassdownloads/data/repository/DownloadRepository;)V", "invoke", "Lkotlinx/coroutines/flow/Flow;", "Lcom/disney/wdpro/photopassdownloads/domain/model/DownloadsScreenState;", "estimateRemaining", "", "progressState", "Lcom/disney/wdpro/photopassdownloads/models/ProgressState;", "photopass-downloads_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class ObserveDownloadsScreenStateUseCase {
    private final DownloadRepository repository;

    @Inject
    public ObserveDownloadsScreenStateUseCase(DownloadRepository repository) {
        Intrinsics.checkNotNullParameter(repository, "repository");
        this.repository = repository;
    }

    public final Flow<DownloadsScreenState> invoke() {
        return FlowKt.distinctUntilChanged(FlowKt.combine(this.repository.getDownloadCounts(), this.repository.getDownloadSession(), this.repository.getTerminalError(), this.repository.getStartupFailed(), new AnonymousClass1(null)));
    }

    /* JADX INFO: renamed from: com.disney.wdpro.photopassdownloads.domain.usecase.ObserveDownloadsScreenStateUseCase$invoke$1, reason: invalid class name */
    /* JADX INFO: compiled from: ObserveDownloadsScreenStateUseCase.kt */
    @Metadata(d1 = {"\u0000\"\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\u0010\u0000\u001a\u00020\u00012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\b\u0010\u0005\u001a\u0004\u0018\u00010\u00062\b\u0010\u0007\u001a\u0004\u0018\u00010\b2\u0006\u0010\t\u001a\u00020\nH\n"}, d2 = {"<anonymous>", "Lcom/disney/wdpro/photopassdownloads/domain/model/DownloadsScreenState;", "counts", "", "Lcom/disney/wdpro/photopassdownloads/data/db/models/StateCount;", "session", "Lcom/disney/wdpro/photopassdownloads/data/db/entities/DownloadSession;", "terminalError", "Lcom/disney/wdpro/photopassdownloads/domain/model/TerminalError;", "startupFailed", ""}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.disney.wdpro.photopassdownloads.domain.usecase.ObserveDownloadsScreenStateUseCase$invoke$1", f = "ObserveDownloadsScreenStateUseCase.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass1 extends SuspendLambda implements Function5<List<? extends StateCount>, DownloadSession, TerminalError, Boolean, Continuation<? super DownloadsScreenState>, Object> {
        /* synthetic */ Object L$0;
        /* synthetic */ Object L$1;
        /* synthetic */ Object L$2;
        /* synthetic */ boolean Z$0;
        int label;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(5, continuation);
        }

        @Override // kotlin.jvm.functions.Function5
        public /* bridge */ /* synthetic */ Object invoke(List<? extends StateCount> list, DownloadSession downloadSession, TerminalError terminalError, Boolean bool, Continuation<? super DownloadsScreenState> continuation) {
            return invoke((List<StateCount>) list, downloadSession, terminalError, bool.booleanValue(), continuation);
        }

        public final Object invoke(List<StateCount> list, DownloadSession downloadSession, TerminalError terminalError, boolean z, Continuation<? super DownloadsScreenState> continuation) {
            AnonymousClass1 anonymousClass1 = ObserveDownloadsScreenStateUseCase.this.new AnonymousClass1(continuation);
            anonymousClass1.L$0 = list;
            anonymousClass1.L$1 = downloadSession;
            anonymousClass1.L$2 = terminalError;
            anonymousClass1.Z$0 = z;
            return anonymousClass1.invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            ProgressState progressState;
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            List list = (List) this.L$0;
            DownloadSession downloadSession = (DownloadSession) this.L$1;
            TerminalError terminalError = (TerminalError) this.L$2;
            if (this.Z$0) {
                progressState = new ProgressState.AllFailed(0, 0);
            } else {
                progressState = ModelExtKt.toProgressState(list, downloadSession != null ? downloadSession.getRetried() : false);
            }
            ProgressState progressState2 = progressState;
            boolean z = false;
            SnackBarState snackBarState = ModelExtKt.toSnackBarState(downloadSession);
            if ((downloadSession != null ? downloadSession.getState() : null) == OverallState.LOW_STORAGE) {
                z = true;
            }
            return new DownloadsScreenState(progressState2, snackBarState, terminalError, z, ObserveDownloadsScreenStateUseCase.this.estimateRemaining(progressState2));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final long estimateRemaining(ProgressState progressState) {
        if (progressState instanceof ProgressState.InProgress) {
            ProgressState.InProgress inProgress = (ProgressState.InProgress) progressState;
            if (inProgress.getCompleted() > 0) {
                this.repository.updateTiming(inProgress.getCompleted(), inProgress.getTotal());
                return this.repository.estimatedRemainingMinutes();
            }
        }
        this.repository.clearTiming();
        return 0L;
    }
}
