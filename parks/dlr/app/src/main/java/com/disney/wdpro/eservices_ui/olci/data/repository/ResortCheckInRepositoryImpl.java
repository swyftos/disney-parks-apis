package com.disney.wdpro.eservices_ui.olci.data.repository;

import com.disney.wdpro.commons.monitor.v;
import com.disney.wdpro.eservices_ui.commons.business.RoomDetailsApiClientImpl;
import com.disney.wdpro.eservices_ui.commons.manager.ResortManager;
import com.disney.wdpro.eservices_ui.commons.utils.CommonPreferencesUtils;
import com.disney.wdpro.eservices_ui.commons.utils.Executor;
import com.disney.wdpro.eservices_ui.commons.utils.Result;
import com.disney.wdpro.eservices_ui.commons.utils.adapters.DisneyResortItem;
import com.disney.wdpro.eservices_ui.key.domain.BluetoothController;
import com.disney.wdpro.eservices_ui.olci.data.datasource.local.checkin.CheckInLocalDataSource;
import com.disney.wdpro.eservices_ui.olci.domain.repository.ResortCheckInRepository;
import com.disney.wdpro.service.model.resort.ResortItem;
import java.util.Date;
import java.util.List;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes34.dex */
@Metadata(d1 = {"\u0000`\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\b\b\u0007\u0018\u00002\u00020\u0001B1\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\f\u0010\rJ\u001c\u0010\u0011\u001a\u0004\u0018\u00010\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u000eH\u0082@¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u0014\u001a\u00020\u0013H\u0002¢\u0006\u0004\b\u0014\u0010\u0015J\"\u0010\u0018\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00100\u00162\b\u0010\u000f\u001a\u0004\u0018\u00010\u000eH\u0096@¢\u0006\u0004\b\u0017\u0010\u0012J\u001c\u0010\u001d\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001a0\u00190\u0016H\u0096@¢\u0006\u0004\b\u001b\u0010\u001cJ\u0018\u0010!\u001a\u00020 2\u0006\u0010\u001f\u001a\u00020\u001eH\u0096@¢\u0006\u0004\b!\u0010\"R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010#R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010$R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010%R\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010&R\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010'¨\u0006("}, d2 = {"Lcom/disney/wdpro/eservices_ui/olci/data/repository/ResortCheckInRepositoryImpl;", "Lcom/disney/wdpro/eservices_ui/olci/domain/repository/ResortCheckInRepository;", "Lcom/disney/wdpro/commons/monitor/v;", "reachabilityMonitor", "Lcom/disney/wdpro/eservices_ui/commons/manager/ResortManager;", "resortManager", "Lcom/disney/wdpro/eservices_ui/olci/data/datasource/local/checkin/CheckInLocalDataSource;", "checkInLocalDataSource", "Lcom/disney/wdpro/eservices_ui/commons/utils/CommonPreferencesUtils;", "preferenceUtils", "Lcom/disney/wdpro/eservices_ui/commons/utils/Executor;", "executor", "<init>", "(Lcom/disney/wdpro/commons/monitor/v;Lcom/disney/wdpro/eservices_ui/commons/manager/ResortManager;Lcom/disney/wdpro/eservices_ui/olci/data/datasource/local/checkin/CheckInLocalDataSource;Lcom/disney/wdpro/eservices_ui/commons/utils/CommonPreferencesUtils;Lcom/disney/wdpro/eservices_ui/commons/utils/Executor;)V", "", RoomDetailsApiClientImpl.QUERY_PARAM_RESERVATION_NUMBER, "Lcom/disney/wdpro/service/model/resort/ResortItem;", "getResortItem", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "hasNetworkConnection", "()Z", "Lkotlin/Result;", "fetchResortItem-gIAlu-s", "fetchResortItem", "", "Lcom/disney/wdpro/eservices_ui/commons/utils/adapters/DisneyResortItem;", "fetchResortItemList-IoAF18A", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "fetchResortItemList", "Ljava/util/Date;", "time", "", "saveTimeQRScanned", "(Ljava/util/Date;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/disney/wdpro/commons/monitor/v;", "Lcom/disney/wdpro/eservices_ui/commons/manager/ResortManager;", "Lcom/disney/wdpro/eservices_ui/olci/data/datasource/local/checkin/CheckInLocalDataSource;", "Lcom/disney/wdpro/eservices_ui/commons/utils/CommonPreferencesUtils;", "Lcom/disney/wdpro/eservices_ui/commons/utils/Executor;", "resort-olci_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class ResortCheckInRepositoryImpl implements ResortCheckInRepository {
    public static final int $stable = 8;

    @NotNull
    private final CheckInLocalDataSource checkInLocalDataSource;

    @NotNull
    private final Executor executor;

    @NotNull
    private final CommonPreferencesUtils preferenceUtils;

    @NotNull
    private final v reachabilityMonitor;

    @NotNull
    private final ResortManager resortManager;

    /* JADX INFO: renamed from: com.disney.wdpro.eservices_ui.olci.data.repository.ResortCheckInRepositoryImpl$getResortItem$1, reason: invalid class name */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    @DebugMetadata(c = "com.disney.wdpro.eservices_ui.olci.data.repository.ResortCheckInRepositoryImpl", f = "ResortCheckInRepositoryImpl.kt", i = {0}, l = {53}, m = "getResortItem", n = {RoomDetailsApiClientImpl.QUERY_PARAM_RESERVATION_NUMBER}, s = {"L$0"}, v = 1)
    static final class AnonymousClass1 extends ContinuationImpl {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(continuation);
        }

        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= BluetoothController.ERROR;
            return ResortCheckInRepositoryImpl.this.getResortItem(null, this);
        }
    }

    @Inject
    public ResortCheckInRepositoryImpl(@NotNull v vVar, @NotNull ResortManager resortManager, @NotNull CheckInLocalDataSource checkInLocalDataSource, @NotNull CommonPreferencesUtils commonPreferencesUtils, @NotNull Executor executor) {
        Intrinsics.checkNotNullParameter(vVar, "reachabilityMonitor");
        Intrinsics.checkNotNullParameter(resortManager, "resortManager");
        Intrinsics.checkNotNullParameter(checkInLocalDataSource, "checkInLocalDataSource");
        Intrinsics.checkNotNullParameter(commonPreferencesUtils, "preferenceUtils");
        Intrinsics.checkNotNullParameter(executor, "executor");
        this.reachabilityMonitor = vVar;
        this.resortManager = resortManager;
        this.checkInLocalDataSource = checkInLocalDataSource;
        this.preferenceUtils = commonPreferencesUtils;
        this.executor = executor;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object getResortItem(String str, Continuation<? super ResortItem> continuation) {
        AnonymousClass1 anonymousClass1;
        if (continuation instanceof AnonymousClass1) {
            anonymousClass1 = (AnonymousClass1) continuation;
            int i = anonymousClass1.label;
            if ((i & BluetoothController.ERROR) != 0) {
                anonymousClass1.label = i - BluetoothController.ERROR;
            } else {
                anonymousClass1 = new AnonymousClass1(continuation);
            }
        } else {
            anonymousClass1 = new AnonymousClass1(continuation);
        }
        Object reservationWithCoroutines = anonymousClass1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = anonymousClass1.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(reservationWithCoroutines);
            ResortManager resortManager = this.resortManager;
            anonymousClass1.L$0 = SpillingKt.nullOutSpilledVariable(str);
            anonymousClass1.label = 1;
            reservationWithCoroutines = resortManager.getReservationWithCoroutines(1, str, anonymousClass1);
            if (reservationWithCoroutines == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(reservationWithCoroutines);
        }
        Result result = (Result) reservationWithCoroutines;
        if (result instanceof Result.Success) {
            return ((DisneyResortItem) ((Result.Success) result).getData()).getResortItem();
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean hasNetworkConnection() {
        return this.reachabilityMonitor.r() != null && this.reachabilityMonitor.r().b();
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // com.disney.wdpro.eservices_ui.olci.domain.repository.ResortCheckInRepository
    @Nullable
    /* JADX INFO: renamed from: fetchResortItem-gIAlu-s, reason: not valid java name */
    public Object mo182fetchResortItemgIAlus(@Nullable String str, @NotNull Continuation<? super kotlin.Result<? extends ResortItem>> continuation) {
        ResortCheckInRepositoryImpl$fetchResortItem$1 resortCheckInRepositoryImpl$fetchResortItem$1;
        if (continuation instanceof ResortCheckInRepositoryImpl$fetchResortItem$1) {
            resortCheckInRepositoryImpl$fetchResortItem$1 = (ResortCheckInRepositoryImpl$fetchResortItem$1) continuation;
            int i = resortCheckInRepositoryImpl$fetchResortItem$1.label;
            if ((i & BluetoothController.ERROR) != 0) {
                resortCheckInRepositoryImpl$fetchResortItem$1.label = i - BluetoothController.ERROR;
            } else {
                resortCheckInRepositoryImpl$fetchResortItem$1 = new ResortCheckInRepositoryImpl$fetchResortItem$1(this, continuation);
            }
        } else {
            resortCheckInRepositoryImpl$fetchResortItem$1 = new ResortCheckInRepositoryImpl$fetchResortItem$1(this, continuation);
        }
        Object objLaunchInNetWorkThread = resortCheckInRepositoryImpl$fetchResortItem$1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = resortCheckInRepositoryImpl$fetchResortItem$1.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(objLaunchInNetWorkThread);
            Executor executor = this.executor;
            ResortCheckInRepositoryImpl$fetchResortItem$2 resortCheckInRepositoryImpl$fetchResortItem$2 = new ResortCheckInRepositoryImpl$fetchResortItem$2(this, str, null);
            resortCheckInRepositoryImpl$fetchResortItem$1.L$0 = SpillingKt.nullOutSpilledVariable(str);
            resortCheckInRepositoryImpl$fetchResortItem$1.label = 1;
            objLaunchInNetWorkThread = executor.launchInNetWorkThread(resortCheckInRepositoryImpl$fetchResortItem$2, resortCheckInRepositoryImpl$fetchResortItem$1);
            if (objLaunchInNetWorkThread == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(objLaunchInNetWorkThread);
        }
        return ((kotlin.Result) objLaunchInNetWorkThread).unbox-impl();
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // com.disney.wdpro.eservices_ui.olci.domain.repository.ResortCheckInRepository
    @Nullable
    /* JADX INFO: renamed from: fetchResortItemList-IoAF18A, reason: not valid java name */
    public Object mo183fetchResortItemListIoAF18A(@NotNull Continuation<? super kotlin.Result<? extends List<? extends DisneyResortItem>>> continuation) {
        ResortCheckInRepositoryImpl$fetchResortItemList$1 resortCheckInRepositoryImpl$fetchResortItemList$1;
        if (continuation instanceof ResortCheckInRepositoryImpl$fetchResortItemList$1) {
            resortCheckInRepositoryImpl$fetchResortItemList$1 = (ResortCheckInRepositoryImpl$fetchResortItemList$1) continuation;
            int i = resortCheckInRepositoryImpl$fetchResortItemList$1.label;
            if ((i & BluetoothController.ERROR) != 0) {
                resortCheckInRepositoryImpl$fetchResortItemList$1.label = i - BluetoothController.ERROR;
            } else {
                resortCheckInRepositoryImpl$fetchResortItemList$1 = new ResortCheckInRepositoryImpl$fetchResortItemList$1(this, continuation);
            }
        } else {
            resortCheckInRepositoryImpl$fetchResortItemList$1 = new ResortCheckInRepositoryImpl$fetchResortItemList$1(this, continuation);
        }
        Object objLaunchInNetWorkThread = resortCheckInRepositoryImpl$fetchResortItemList$1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = resortCheckInRepositoryImpl$fetchResortItemList$1.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(objLaunchInNetWorkThread);
            Executor executor = this.executor;
            ResortCheckInRepositoryImpl$fetchResortItemList$2 resortCheckInRepositoryImpl$fetchResortItemList$2 = new ResortCheckInRepositoryImpl$fetchResortItemList$2(this, null);
            resortCheckInRepositoryImpl$fetchResortItemList$1.label = 1;
            objLaunchInNetWorkThread = executor.launchInNetWorkThread(resortCheckInRepositoryImpl$fetchResortItemList$2, resortCheckInRepositoryImpl$fetchResortItemList$1);
            if (objLaunchInNetWorkThread == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(objLaunchInNetWorkThread);
        }
        return ((kotlin.Result) objLaunchInNetWorkThread).unbox-impl();
    }

    @Override // com.disney.wdpro.eservices_ui.olci.domain.repository.ResortCheckInRepository
    @Nullable
    public Object saveTimeQRScanned(@NotNull Date date, @NotNull Continuation<? super Unit> continuation) {
        this.preferenceUtils.saveTimeQRScanned(date.getTime());
        return Unit.INSTANCE;
    }
}
