package com.disney.wdpro.photopassdownloads.viewmodels;

import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelKt;
import com.disney.wdpro.photopassdownloads.data.repository.DownloadRepository;
import com.disney.wdpro.photopassdownloads.domain.model.DownloadsScreenState;
import com.disney.wdpro.photopassdownloads.domain.usecase.ObserveDownloadsScreenStateUseCase;
import com.disney.wdpro.photopassdownloads.interfaces.MediaListSource;
import com.disney.wdpro.photopassdownloads.notifications.NotificationManager;
import com.disney.wdpro.photopassdownloads.utils.Logger;
import com.disney.wdpro.photopassdownloads.workers.DownloadScheduler;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.IntCompanionObject;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.SharingStarted;
import kotlinx.coroutines.flow.StateFlow;

/* JADX INFO: compiled from: DpiMediaDownloadViewModel.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes4.dex */
@Metadata(d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\b\u0018\u0000 #2\u00020\u0001:\u0001#BC\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u000b\u0012\u0006\u0010\f\u001a\u00020\r\u0012\b\b\u0003\u0010\u000e\u001a\u00020\u000f¢\u0006\u0004\b\u0010\u0010\u0011J\u000e\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u0019\u001a\u00020\u001aJ\u000e\u0010\u001b\u001a\u00020\u001cH\u0082@¢\u0006\u0002\u0010\u001dJ\u0006\u0010\u001e\u001a\u00020\u0018J\u0006\u0010\u001f\u001a\u00020\u001cJ\u0006\u0010 \u001a\u00020\u0018J\u0006\u0010!\u001a\u00020\u0018J\u0006\u0010\"\u001a\u00020\u0018R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u000fX\u0082\u0004¢\u0006\u0002\n\u0000R\u0017\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00140\u0013¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016¨\u0006$"}, d2 = {"Lcom/disney/wdpro/photopassdownloads/viewmodels/DpiMediaDownloadViewModel;", "Landroidx/lifecycle/ViewModel;", "observeDownloadsScreenState", "Lcom/disney/wdpro/photopassdownloads/domain/usecase/ObserveDownloadsScreenStateUseCase;", "repository", "Lcom/disney/wdpro/photopassdownloads/data/repository/DownloadRepository;", "mediaListSource", "Lcom/disney/wdpro/photopassdownloads/interfaces/MediaListSource;", "notificationManager", "Lcom/disney/wdpro/photopassdownloads/notifications/NotificationManager;", "downloadScheduler", "Lcom/disney/wdpro/photopassdownloads/workers/DownloadScheduler;", "logger", "Lcom/disney/wdpro/photopassdownloads/utils/Logger;", "dispatcher", "Lkotlinx/coroutines/CoroutineDispatcher;", "<init>", "(Lcom/disney/wdpro/photopassdownloads/domain/usecase/ObserveDownloadsScreenStateUseCase;Lcom/disney/wdpro/photopassdownloads/data/repository/DownloadRepository;Lcom/disney/wdpro/photopassdownloads/interfaces/MediaListSource;Lcom/disney/wdpro/photopassdownloads/notifications/NotificationManager;Lcom/disney/wdpro/photopassdownloads/workers/DownloadScheduler;Lcom/disney/wdpro/photopassdownloads/utils/Logger;Lkotlinx/coroutines/CoroutineDispatcher;)V", "uiState", "Lkotlinx/coroutines/flow/StateFlow;", "Lcom/disney/wdpro/photopassdownloads/domain/model/DownloadsScreenState;", "getUiState", "()Lkotlinx/coroutines/flow/StateFlow;", "startDownload", "Lkotlinx/coroutines/Job;", "shouldDownloadAll", "", "beginNewDownloadSession", "", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "retryFailedDownloads", "stopDownload", "clearDownloads", "onErrorDismissed", "notificationDisplayed", "Companion", "photopass-downloads_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class DpiMediaDownloadViewModel extends ViewModel {
    private final CoroutineDispatcher dispatcher;
    private final DownloadScheduler downloadScheduler;
    private final Logger logger;
    private final MediaListSource mediaListSource;
    private final NotificationManager notificationManager;
    private final DownloadRepository repository;
    private final StateFlow<DownloadsScreenState> uiState;

    /* JADX INFO: renamed from: com.disney.wdpro.photopassdownloads.viewmodels.DpiMediaDownloadViewModel$beginNewDownloadSession$1, reason: invalid class name */
    /* JADX INFO: compiled from: DpiMediaDownloadViewModel.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.disney.wdpro.photopassdownloads.viewmodels.DpiMediaDownloadViewModel", f = "DpiMediaDownloadViewModel.kt", i = {0, 1}, l = {60, 61}, m = "beginNewDownloadSession", n = {"this", "this"}, s = {"L$0", "L$0"})
    static final class AnonymousClass1 extends ContinuationImpl {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= IntCompanionObject.MIN_VALUE;
            return DpiMediaDownloadViewModel.this.beginNewDownloadSession(this);
        }
    }

    @Inject
    public DpiMediaDownloadViewModel(ObserveDownloadsScreenStateUseCase observeDownloadsScreenState, DownloadRepository repository, MediaListSource mediaListSource, NotificationManager notificationManager, DownloadScheduler downloadScheduler, Logger logger, CoroutineDispatcher dispatcher) {
        Intrinsics.checkNotNullParameter(observeDownloadsScreenState, "observeDownloadsScreenState");
        Intrinsics.checkNotNullParameter(repository, "repository");
        Intrinsics.checkNotNullParameter(mediaListSource, "mediaListSource");
        Intrinsics.checkNotNullParameter(notificationManager, "notificationManager");
        Intrinsics.checkNotNullParameter(downloadScheduler, "downloadScheduler");
        Intrinsics.checkNotNullParameter(logger, "logger");
        Intrinsics.checkNotNullParameter(dispatcher, "dispatcher");
        this.repository = repository;
        this.mediaListSource = mediaListSource;
        this.notificationManager = notificationManager;
        this.downloadScheduler = downloadScheduler;
        this.logger = logger;
        this.dispatcher = dispatcher;
        this.uiState = FlowKt.stateIn(observeDownloadsScreenState.invoke(), ViewModelKt.getViewModelScope(this), SharingStarted.Companion.WhileSubscribed$default(SharingStarted.Companion, 3000L, 0L, 2, (Object) null), new DownloadsScreenState(null, null, null, false, 0L, 31, null));
    }

    public final StateFlow<DownloadsScreenState> getUiState() {
        return this.uiState;
    }

    /* JADX INFO: renamed from: com.disney.wdpro.photopassdownloads.viewmodels.DpiMediaDownloadViewModel$startDownload$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: DpiMediaDownloadViewModel.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.disney.wdpro.photopassdownloads.viewmodels.DpiMediaDownloadViewModel$startDownload$1", f = "DpiMediaDownloadViewModel.kt", i = {}, l = {54}, m = "invokeSuspend", n = {}, s = {})
    static final class C00851 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ boolean $shouldDownloadAll;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C00851(boolean z, Continuation<? super C00851> continuation) {
            super(2, continuation);
            this.$shouldDownloadAll = z;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return DpiMediaDownloadViewModel.this.new C00851(this.$shouldDownloadAll, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((C00851) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                if (DpiMediaDownloadViewModel.this.downloadScheduler.isRunning()) {
                    return Unit.INSTANCE;
                }
                if (this.$shouldDownloadAll) {
                    DpiMediaDownloadViewModel.this.stopDownload();
                    DpiMediaDownloadViewModel.this.clearDownloads();
                }
                DpiMediaDownloadViewModel dpiMediaDownloadViewModel = DpiMediaDownloadViewModel.this;
                this.label = 1;
                if (dpiMediaDownloadViewModel.beginNewDownloadSession(this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            return Unit.INSTANCE;
        }
    }

    public final Job startDownload(boolean shouldDownloadAll) {
        return BuildersKt.launch$default(ViewModelKt.getViewModelScope(this), this.dispatcher, (CoroutineStart) null, new C00851(shouldDownloadAll, null), 2, (Object) null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x0063, code lost:
    
        if (r2.startNewDownloadSession((java.util.List) r6, r0) == r1) goto L28;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object beginNewDownloadSession(Continuation<? super Unit> continuation) {
        AnonymousClass1 anonymousClass1;
        if (continuation instanceof AnonymousClass1) {
            anonymousClass1 = (AnonymousClass1) continuation;
            int i = anonymousClass1.label;
            if ((i & IntCompanionObject.MIN_VALUE) != 0) {
                anonymousClass1.label = i - IntCompanionObject.MIN_VALUE;
            } else {
                anonymousClass1 = new AnonymousClass1(continuation);
            }
        } else {
            anonymousClass1 = new AnonymousClass1(continuation);
        }
        Object mediaDownloadInfoList = anonymousClass1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = anonymousClass1.label;
        try {
            if (i2 == 0) {
                ResultKt.throwOnFailure(mediaDownloadInfoList);
                this.repository.startTiming();
                MediaListSource mediaListSource = this.mediaListSource;
                anonymousClass1.L$0 = this;
                anonymousClass1.label = 1;
                mediaDownloadInfoList = mediaListSource.getMediaDownloadInfoList(anonymousClass1);
                if (mediaDownloadInfoList == coroutine_suspended) {
                }
                return coroutine_suspended;
            }
            if (i2 == 1) {
                this = (DpiMediaDownloadViewModel) anonymousClass1.L$0;
                ResultKt.throwOnFailure(mediaDownloadInfoList);
            } else {
                if (i2 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                this = (DpiMediaDownloadViewModel) anonymousClass1.L$0;
                ResultKt.throwOnFailure(mediaDownloadInfoList);
            }
            this.downloadScheduler.enqueue();
            return Unit.INSTANCE;
            DownloadRepository downloadRepository = this.repository;
            anonymousClass1.L$0 = this;
            anonymousClass1.label = 2;
        } catch (Exception e) {
            Logger.DefaultImpls.log$default(this.logger, "Failed to start download: " + e.getMessage(), null, 2, null);
            this.repository.clearTiming();
            this.repository.reportStartupFailure();
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.photopassdownloads.viewmodels.DpiMediaDownloadViewModel$retryFailedDownloads$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: DpiMediaDownloadViewModel.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.disney.wdpro.photopassdownloads.viewmodels.DpiMediaDownloadViewModel$retryFailedDownloads$1", f = "DpiMediaDownloadViewModel.kt", i = {}, l = {75}, m = "invokeSuspend", n = {}, s = {})
    static final class C00841 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;

        C00841(Continuation<? super C00841> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return DpiMediaDownloadViewModel.this.new C00841(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((C00841) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                if (!DpiMediaDownloadViewModel.this.downloadScheduler.isRunning()) {
                    DpiMediaDownloadViewModel.this.repository.startTiming();
                    DownloadRepository downloadRepository = DpiMediaDownloadViewModel.this.repository;
                    this.label = 1;
                    if (downloadRepository.startRetryDownloadSession(this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    return Unit.INSTANCE;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            DpiMediaDownloadViewModel.this.downloadScheduler.enqueue();
            return Unit.INSTANCE;
        }
    }

    public final Job retryFailedDownloads() {
        return BuildersKt.launch$default(ViewModelKt.getViewModelScope(this), this.dispatcher, (CoroutineStart) null, new C00841(null), 2, (Object) null);
    }

    public final void stopDownload() {
        this.downloadScheduler.cancel();
        this.notificationManager.cancelNotification();
    }

    /* JADX INFO: renamed from: com.disney.wdpro.photopassdownloads.viewmodels.DpiMediaDownloadViewModel$clearDownloads$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: DpiMediaDownloadViewModel.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.disney.wdpro.photopassdownloads.viewmodels.DpiMediaDownloadViewModel$clearDownloads$1", f = "DpiMediaDownloadViewModel.kt", i = {}, l = {85}, m = "invokeSuspend", n = {}, s = {})
    static final class C00811 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;

        C00811(Continuation<? super C00811> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return DpiMediaDownloadViewModel.this.new C00811(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((C00811) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                DownloadRepository downloadRepository = DpiMediaDownloadViewModel.this.repository;
                this.label = 1;
                if (downloadRepository.clearDownloads(this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            return Unit.INSTANCE;
        }
    }

    public final Job clearDownloads() {
        return BuildersKt.launch$default(ViewModelKt.getViewModelScope(this), this.dispatcher, (CoroutineStart) null, new C00811(null), 2, (Object) null);
    }

    /* JADX INFO: renamed from: com.disney.wdpro.photopassdownloads.viewmodels.DpiMediaDownloadViewModel$onErrorDismissed$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: DpiMediaDownloadViewModel.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.disney.wdpro.photopassdownloads.viewmodels.DpiMediaDownloadViewModel$onErrorDismissed$1", f = "DpiMediaDownloadViewModel.kt", i = {}, l = {93}, m = "invokeSuspend", n = {}, s = {})
    static final class C00831 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;

        C00831(Continuation<? super C00831> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return DpiMediaDownloadViewModel.this.new C00831(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((C00831) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                DpiMediaDownloadViewModel.this.repository.clearTerminalError();
                DownloadRepository downloadRepository = DpiMediaDownloadViewModel.this.repository;
                this.label = 1;
                if (downloadRepository.markNotificationDisplayed(this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            return Unit.INSTANCE;
        }
    }

    public final Job onErrorDismissed() {
        return BuildersKt.launch$default(ViewModelKt.getViewModelScope(this), this.dispatcher, (CoroutineStart) null, new C00831(null), 2, (Object) null);
    }

    /* JADX INFO: renamed from: com.disney.wdpro.photopassdownloads.viewmodels.DpiMediaDownloadViewModel$notificationDisplayed$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: DpiMediaDownloadViewModel.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.disney.wdpro.photopassdownloads.viewmodels.DpiMediaDownloadViewModel$notificationDisplayed$1", f = "DpiMediaDownloadViewModel.kt", i = {}, l = {100}, m = "invokeSuspend", n = {}, s = {})
    static final class C00821 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;

        C00821(Continuation<? super C00821> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return DpiMediaDownloadViewModel.this.new C00821(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((C00821) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                DownloadRepository downloadRepository = DpiMediaDownloadViewModel.this.repository;
                this.label = 1;
                if (downloadRepository.markNotificationDisplayed(this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            return Unit.INSTANCE;
        }
    }

    public final Job notificationDisplayed() {
        return BuildersKt.launch$default(ViewModelKt.getViewModelScope(this), this.dispatcher, (CoroutineStart) null, new C00821(null), 2, (Object) null);
    }
}
