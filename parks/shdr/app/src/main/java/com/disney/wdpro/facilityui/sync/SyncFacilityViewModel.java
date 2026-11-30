package com.disney.wdpro.facilityui.sync;

import android.app.Application;
import android.os.Handler;
import android.os.Looper;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.ViewModelKt;
import com.disney.wdpro.facility.business.AssembleFacilityApiClientImpl;
import com.disney.wdpro.facility.business.ScheduleApiClient;
import com.disney.wdpro.facility.dao.FacilityDAO;
import com.disney.wdpro.facilityui.util.FinderUtils;
import com.disney.wdpro.support.AppConfiguration;
import com.disney.wdpro.support.acp.ACPUtils;
import com.disney.wdpro.support.exception.ExceptionHandler;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import org.bouncycastle.asn1.eac.EACTags;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
@Metadata(d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0003\u0018\u00002\u00020\u0001B9\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u000b\u0012\u0006\u0010\f\u001a\u00020\r¢\u0006\u0004\b\u000e\u0010\u000fJ\b\u0010\u0018\u001a\u00020\u0019H\u0014J\u0006\u0010\u001a\u001a\u00020\u0019J\b\u0010\u001b\u001a\u00020\u0019H\u0002J\b\u0010\u001c\u001a\u00020\u0019H\u0002J\b\u0010\u001d\u001a\u00020\u0019H\u0002J\u0018\u0010\u001e\u001a\u00020\u00192\b\b\u0002\u0010\u001f\u001a\u00020 H\u0082@¢\u0006\u0002\u0010!J\u0016\u0010\"\u001a\u00020\u00192\u0006\u0010\u001f\u001a\u00020 H\u0082@¢\u0006\u0002\u0010!R\u000e\u0010\f\u001a\u00020\rX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0011X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0013X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\u0015X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0016\u001a\u00020\u0017X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006#"}, d2 = {"Lcom/disney/wdpro/facilityui/sync/SyncFacilityViewModel;", "Landroidx/lifecycle/AndroidViewModel;", "application", "Landroid/app/Application;", "scheduleApiClient", "Lcom/disney/wdpro/facility/business/ScheduleApiClient;", "assembleFacilityApiClient", "Lcom/disney/wdpro/facility/business/AssembleFacilityApiClientImpl;", "facilityDao", "Lcom/disney/wdpro/facility/dao/FacilityDAO;", "appConfiguration", "Lcom/disney/wdpro/support/AppConfiguration;", "acpUtils", "Lcom/disney/wdpro/support/acp/ACPUtils;", "<init>", "(Landroid/app/Application;Lcom/disney/wdpro/facility/business/ScheduleApiClient;Lcom/disney/wdpro/facility/business/AssembleFacilityApiClientImpl;Lcom/disney/wdpro/facility/dao/FacilityDAO;Lcom/disney/wdpro/support/AppConfiguration;Lcom/disney/wdpro/support/acp/ACPUtils;)V", "delayTimeMillis", "", "handler", "Landroid/os/Handler;", "isStarted", "", "periodicRunnable", "Ljava/lang/Runnable;", "onCleared", "", "startSyncFacilityWork", "startSyncPeriodicFacilityTask", "stopSyncPeriodicFacilityTask", "doSyncPeriodicWork", "syncPeriodicFacilityWork", "days", "", "(ILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "doSyncSchedulesWork", "facility-ui_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class SyncFacilityViewModel extends AndroidViewModel {
    private final ACPUtils acpUtils;
    private long delayTimeMillis;
    private final Handler handler;
    private boolean isStarted;
    private final Runnable periodicRunnable;

    /* JADX INFO: renamed from: com.disney.wdpro.facilityui.sync.SyncFacilityViewModel$doSyncPeriodicWork$1, reason: invalid class name */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 0, 0}, xi = 48)
    @DebugMetadata(c = "com.disney.wdpro.facilityui.sync.SyncFacilityViewModel$doSyncPeriodicWork$1", f = "SyncFacilityViewModel.kt", l = {78}, m = "invokeSuspend")
    static final class AnonymousClass1 extends SuspendLambda implements Function2 {
        int label;

        AnonymousClass1(Continuation continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return SyncFacilityViewModel.this.new AnonymousClass1(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
            return ((AnonymousClass1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) throws Throwable {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            try {
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    int acpConfigScheduleDaysNumber = FinderUtils.INSTANCE.getAcpConfigScheduleDaysNumber(SyncFacilityViewModel.this.acpUtils);
                    SyncFacilityViewModel syncFacilityViewModel = SyncFacilityViewModel.this;
                    this.label = 1;
                    if (syncFacilityViewModel.syncPeriodicFacilityWork(acpConfigScheduleDaysNumber, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                }
            } catch (Exception e) {
                ExceptionHandler.normal(e).handleException();
            } finally {
                SyncFacilityViewModel.this.handler.postDelayed(SyncFacilityViewModel.this.periodicRunnable, SyncFacilityViewModel.this.delayTimeMillis);
            }
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.facilityui.sync.SyncFacilityViewModel$doSyncSchedulesWork$2, reason: invalid class name */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 0, 0}, xi = 48)
    @DebugMetadata(c = "com.disney.wdpro.facilityui.sync.SyncFacilityViewModel$doSyncSchedulesWork$2", f = "SyncFacilityViewModel.kt", l = {}, m = "invokeSuspend")
    static final class AnonymousClass2 extends SuspendLambda implements Function2 {
        final /* synthetic */ int $days;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass2(int i, Continuation continuation) {
            super(2, continuation);
            this.$days = i;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return new AnonymousClass2(this.$days, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
            return ((AnonymousClass2) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) throws Throwable {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            ScheduleClientUtil.INSTANCE.retrieveSchedulesAPI(Boxing.boxInt(this.$days));
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.facilityui.sync.SyncFacilityViewModel$startSyncFacilityWork$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 0, 0}, xi = 48)
    @DebugMetadata(c = "com.disney.wdpro.facilityui.sync.SyncFacilityViewModel$startSyncFacilityWork$1", f = "SyncFacilityViewModel.kt", l = {EACTags.CARD_SEQUENCE_NUMBER}, m = "invokeSuspend")
    static final class C03571 extends SuspendLambda implements Function2 {
        int label;

        C03571(Continuation continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return SyncFacilityViewModel.this.new C03571(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
            return ((C03571) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) throws Throwable {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            try {
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    SyncFacilityViewModel syncFacilityViewModel = SyncFacilityViewModel.this;
                    this.label = 1;
                    if (SyncFacilityViewModel.syncPeriodicFacilityWork$default(syncFacilityViewModel, 0, this, 1, null) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                }
                SyncFacilityViewModel.this.startSyncPeriodicFacilityTask();
            } catch (Exception e) {
                ExceptionHandler.normal(e).handleException();
            }
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.facilityui.sync.SyncFacilityViewModel$syncPeriodicFacilityWork$2, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 0, 0}, xi = 48)
    @DebugMetadata(c = "com.disney.wdpro.facilityui.sync.SyncFacilityViewModel$syncPeriodicFacilityWork$2", f = "SyncFacilityViewModel.kt", l = {}, m = "invokeSuspend")
    static final class C03582 extends SuspendLambda implements Function2 {
        final /* synthetic */ int $days;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C03582(int i, Continuation continuation) {
            super(2, continuation);
            this.$days = i;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return new C03582(this.$days, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
            return ((C03582) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) throws Throwable {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            ScheduleClientUtil scheduleClientUtil = ScheduleClientUtil.INSTANCE;
            scheduleClientUtil.retrieveCompareAPI();
            scheduleClientUtil.retrieveSchedulesAPI(Boxing.boxInt(this.$days));
            return Unit.INSTANCE;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @Inject
    public SyncFacilityViewModel(Application application, ScheduleApiClient scheduleApiClient, AssembleFacilityApiClientImpl assembleFacilityApiClient, FacilityDAO facilityDao, AppConfiguration appConfiguration, ACPUtils acpUtils) {
        super(application);
        Intrinsics.checkNotNullParameter(application, "application");
        Intrinsics.checkNotNullParameter(scheduleApiClient, "scheduleApiClient");
        Intrinsics.checkNotNullParameter(assembleFacilityApiClient, "assembleFacilityApiClient");
        Intrinsics.checkNotNullParameter(facilityDao, "facilityDao");
        Intrinsics.checkNotNullParameter(appConfiguration, "appConfiguration");
        Intrinsics.checkNotNullParameter(acpUtils, "acpUtils");
        this.acpUtils = acpUtils;
        this.delayTimeMillis = 900000L;
        this.handler = new Handler(Looper.getMainLooper());
        this.periodicRunnable = new Runnable() { // from class: com.disney.wdpro.facilityui.sync.SyncFacilityViewModel$$ExternalSyntheticLambda0
            @Override // java.lang.Runnable
            public final void run() {
                this.f$0.doSyncPeriodicWork();
            }
        };
        ScheduleClientUtil.INSTANCE.setScheduleApiClient(scheduleApiClient, facilityDao, appConfiguration, assembleFacilityApiClient);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void doSyncPeriodicWork() {
        BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), null, null, new AnonymousClass1(null), 3, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object doSyncSchedulesWork(int i, Continuation continuation) {
        Object objWithContext = BuildersKt.withContext(Dispatchers.getIO(), new AnonymousClass2(i, null), continuation);
        return objWithContext == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objWithContext : Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void startSyncPeriodicFacilityTask() {
        if (this.isStarted) {
            return;
        }
        this.handler.post(this.periodicRunnable);
        this.isStarted = true;
    }

    private final void stopSyncPeriodicFacilityTask() {
        if (this.isStarted) {
            this.handler.removeCallbacks(this.periodicRunnable);
            this.isStarted = false;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object syncPeriodicFacilityWork(int i, Continuation continuation) {
        Object objWithContext = BuildersKt.withContext(Dispatchers.getIO(), new C03582(i, null), continuation);
        return objWithContext == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objWithContext : Unit.INSTANCE;
    }

    static /* synthetic */ Object syncPeriodicFacilityWork$default(SyncFacilityViewModel syncFacilityViewModel, int i, Continuation continuation, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            i = 0;
        }
        return syncFacilityViewModel.syncPeriodicFacilityWork(i, continuation);
    }

    @Override // androidx.lifecycle.ViewModel
    protected void onCleared() {
        super.onCleared();
        stopSyncPeriodicFacilityTask();
    }

    public final void startSyncFacilityWork() {
        BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), null, null, new C03571(null), 3, null);
    }
}
