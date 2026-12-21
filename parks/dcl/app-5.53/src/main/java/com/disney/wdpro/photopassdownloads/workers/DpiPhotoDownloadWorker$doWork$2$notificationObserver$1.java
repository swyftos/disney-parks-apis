package com.disney.wdpro.photopassdownloads.workers;

import com.disney.wdpro.photopassdownloads.models.ProgressState;
import com.disney.wdpro.photopassdownloads.notifications.NotificationManager;
import kotlin.Function;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.io.encoding.Base64;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AdaptedFunctionReference;
import kotlin.jvm.internal.FunctionAdapter;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;

/* JADX INFO: compiled from: DpiPhotoDownloadWorker.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes4.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.disney.wdpro.photopassdownloads.workers.DpiPhotoDownloadWorker$doWork$2$notificationObserver$1", f = "DpiPhotoDownloadWorker.kt", i = {}, l = {Base64.mimeLineLength}, m = "invokeSuspend", n = {}, s = {})
final class DpiPhotoDownloadWorker$doWork$2$notificationObserver$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    int label;
    final /* synthetic */ DpiPhotoDownloadWorker this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    DpiPhotoDownloadWorker$doWork$2$notificationObserver$1(DpiPhotoDownloadWorker dpiPhotoDownloadWorker, Continuation<? super DpiPhotoDownloadWorker$doWork$2$notificationObserver$1> continuation) {
        super(2, continuation);
        this.this$0 = dpiPhotoDownloadWorker;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new DpiPhotoDownloadWorker$doWork$2$notificationObserver$1(this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((DpiPhotoDownloadWorker$doWork$2$notificationObserver$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX INFO: renamed from: com.disney.wdpro.photopassdownloads.workers.DpiPhotoDownloadWorker$doWork$2$notificationObserver$1$1, reason: invalid class name */
    /* JADX INFO: compiled from: DpiPhotoDownloadWorker.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    /* synthetic */ class AnonymousClass1 implements FlowCollector, FunctionAdapter {
        final /* synthetic */ NotificationManager $tmp0;

        AnonymousClass1(NotificationManager notificationManager) {
            this.$tmp0 = notificationManager;
        }

        public final boolean equals(Object obj) {
            if ((obj instanceof FlowCollector) && (obj instanceof FunctionAdapter)) {
                return Intrinsics.areEqual(getFunctionDelegate(), ((FunctionAdapter) obj).getFunctionDelegate());
            }
            return false;
        }

        @Override // kotlin.jvm.internal.FunctionAdapter
        public final Function<?> getFunctionDelegate() {
            return new AdaptedFunctionReference(2, this.$tmp0, NotificationManager.class, "updateNotification", "updateNotification(Lcom/disney/wdpro/photopassdownloads/models/ProgressState;)V", 4);
        }

        public final int hashCode() {
            return getFunctionDelegate().hashCode();
        }

        public final Object emit(ProgressState progressState, Continuation<? super Unit> continuation) {
            Object objInvokeSuspend$updateNotification = DpiPhotoDownloadWorker$doWork$2$notificationObserver$1.invokeSuspend$updateNotification(this.$tmp0, progressState, continuation);
            return objInvokeSuspend$updateNotification == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objInvokeSuspend$updateNotification : Unit.INSTANCE;
        }

        public /* bridge */ /* synthetic */ Object emit(Object obj, Continuation continuation) {
            return emit((ProgressState) obj, (Continuation<? super Unit>) continuation);
        }
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            Flow flowProgressFlow = this.this$0.progressFlow();
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.this$0.notificationManager);
            this.label = 1;
            if (flowProgressFlow.collect(anonymousClass1, this) == coroutine_suspended) {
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

    /* JADX INFO: Access modifiers changed from: private */
    public static final /* synthetic */ Object invokeSuspend$updateNotification(NotificationManager notificationManager, ProgressState progressState, Continuation continuation) {
        notificationManager.updateNotification(progressState);
        return Unit.INSTANCE;
    }
}
