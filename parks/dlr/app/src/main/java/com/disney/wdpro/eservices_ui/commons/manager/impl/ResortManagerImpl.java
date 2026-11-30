package com.disney.wdpro.eservices_ui.commons.manager.impl;

import android.text.TextUtils;
import com.disney.wdpro.eservices_ui.commons.business.RoomDetailsApiClientImpl;
import com.disney.wdpro.eservices_ui.commons.manager.ReservationRetriever;
import com.disney.wdpro.eservices_ui.commons.manager.ResortManager;
import com.disney.wdpro.eservices_ui.commons.utils.CommonNewRelicUtils;
import com.disney.wdpro.eservices_ui.commons.utils.Executor;
import com.disney.wdpro.eservices_ui.commons.utils.Result;
import com.disney.wdpro.eservices_ui.commons.utils.adapters.DisneyResortItem;
import com.disney.wdpro.eservices_ui.key.domain.BluetoothController;
import java.io.IOException;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.util.List;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.annotation.AnnotationRetention;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.w0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes34.dex */
@Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\b\u0007\u0018\u0000 \u001e2\u00020\u0001:\u0002\u001d\u001eB!\b\u0001\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\u001a\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u000fH\u0016J\b\u0010\u0010\u001a\u00020\u0011H\u0016J&\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00140\u00132\u0006\u0010\f\u001a\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u000fH\u0096@¢\u0006\u0002\u0010\u0015J\u001c\u0010\u0016\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00140\u00180\u0017H\u0096@¢\u0006\u0004\b\u0019\u0010\u001aJ&\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u00140\u00132\b\u0010\u000e\u001a\u0004\u0018\u00010\u000f2\u0006\u0010\f\u001a\u00020\rH\u0082@¢\u0006\u0002\u0010\u001cR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u001f"}, d2 = {"Lcom/disney/wdpro/eservices_ui/commons/manager/impl/ResortManagerImpl;", "Lcom/disney/wdpro/eservices_ui/commons/manager/ResortManager;", "reservationRetriever", "Lcom/disney/wdpro/eservices_ui/commons/manager/ReservationRetriever;", "commonNewRelicUtils", "Lcom/disney/wdpro/eservices_ui/commons/utils/CommonNewRelicUtils;", "executor", "Lcom/disney/wdpro/eservices_ui/commons/utils/Executor;", "<init>", "(Lcom/disney/wdpro/eservices_ui/commons/manager/ReservationRetriever;Lcom/disney/wdpro/eservices_ui/commons/utils/CommonNewRelicUtils;Lcom/disney/wdpro/eservices_ui/commons/utils/Executor;)V", "getResortReservation", "Lcom/disney/wdpro/eservices_ui/commons/manager/ResortManager$ResortEvent;", "feature", "", RoomDetailsApiClientImpl.QUERY_PARAM_RESERVATION_NUMBER, "", "getResortReservationList", "Lcom/disney/wdpro/eservices_ui/commons/manager/ResortManager$ResortListEvent;", "getReservationWithCoroutines", "Lcom/disney/wdpro/eservices_ui/commons/utils/Result;", "Lcom/disney/wdpro/eservices_ui/commons/utils/adapters/DisneyResortItem;", "(ILjava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getReservationListAsync", "Lkotlin/Result;", "", "getReservationListAsync-IoAF18A", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getResortItemWithId", "(Ljava/lang/String;ILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Feature", "Companion", "resort-commons_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nResortManagerImpl.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ResortManagerImpl.kt\ncom/disney/wdpro/eservices_ui/commons/manager/impl/ResortManagerImpl\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,123:1\n1#2:124\n*E\n"})
public final class ResortManagerImpl implements ResortManager {
    public static final int FEATURE_KEY = 0;
    public static final int FEATURE_MY_RESORT = 2;
    public static final int FEATURE_OLCI = 1;

    @NotNull
    public static final String RESORT_ITEM_NULL = "resort_item_null";

    @NotNull
    private final CommonNewRelicUtils commonNewRelicUtils;

    @NotNull
    private final Executor executor;

    @NotNull
    private final ReservationRetriever reservationRetriever;

    @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u001b\n\u0000\b\u0087\u0002\u0018\u00002\u00020\u0001B\u0000¨\u0006\u0002"}, d2 = {"Lcom/disney/wdpro/eservices_ui/commons/manager/impl/ResortManagerImpl$Feature;", "", "resort-commons_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    @Retention(RetentionPolicy.SOURCE)
    @kotlin.annotation.Retention(AnnotationRetention.SOURCE)
    public @interface Feature {
    }

    /* JADX INFO: renamed from: com.disney.wdpro.eservices_ui.commons.manager.impl.ResortManagerImpl$getReservationWithCoroutines$2, reason: invalid class name */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001H\n"}, d2 = {"<anonymous>", "Lcom/disney/wdpro/eservices_ui/commons/utils/Result;", "Lcom/disney/wdpro/eservices_ui/commons/utils/adapters/DisneyResortItem;"}, k = 3, mv = {2, 2, 0}, xi = 48)
    @DebugMetadata(c = "com.disney.wdpro.eservices_ui.commons.manager.impl.ResortManagerImpl$getReservationWithCoroutines$2", f = "ResortManagerImpl.kt", i = {}, l = {80, 89}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class AnonymousClass2 extends SuspendLambda implements Function1<Continuation<? super Result<? extends DisneyResortItem>>, Object> {
        final /* synthetic */ int $feature;
        final /* synthetic */ String $reservationNumber;
        int label;
        final /* synthetic */ ResortManagerImpl this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass2(int i, ResortManagerImpl resortManagerImpl, String str, Continuation<? super AnonymousClass2> continuation) {
            super(1, continuation);
            this.$feature = i;
            this.this$0 = resortManagerImpl;
            this.$reservationNumber = str;
        }

        public final Continuation<Unit> create(Continuation<?> continuation) {
            return new AnonymousClass2(this.$feature, this.this$0, this.$reservationNumber, continuation);
        }

        /* JADX WARN: Code duplicated, block: B:23:0x0052 A[Catch: IOException -> 0x001f, TryCatch #0 {IOException -> 0x001f, blocks: (B:9:0x001b, B:21:0x004e, B:23:0x0052, B:24:0x0058, B:18:0x0039), top: B:33:0x0008 }] */
        /* JADX WARN: Code duplicated, block: B:24:0x0058 A[Catch: IOException -> 0x001f, TRY_LEAVE, TryCatch #0 {IOException -> 0x001f, blocks: (B:9:0x001b, B:21:0x004e, B:23:0x0052, B:24:0x0058, B:18:0x0039), top: B:33:0x0008 }] */
        /* JADX WARN: Code restructure failed: missing block: B:29:0x0080, code lost:
        
            if (r5 == r0) goto L30;
         */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            try {
                if (i != 0) {
                    if (i == 1) {
                        ResultKt.throwOnFailure(obj);
                        DisneyResortItem disneyResortItem = (DisneyResortItem) obj;
                        return disneyResortItem != null ? new Result.Success(disneyResortItem) : new Result.Failure(new IOException(ResortManagerImpl.RESORT_ITEM_NULL));
                    }
                    if (i != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                    return (Result) obj;
                }
                ResultKt.throwOnFailure(obj);
                if (this.$feature == 0) {
                    this.this$0.reservationRetriever.invalidateCache();
                }
                if (TextUtils.isEmpty(this.$reservationNumber)) {
                    w0<DisneyResortItem> earliestReservationAsync = this.this$0.reservationRetriever.getEarliestReservationAsync(this.$feature);
                    this.label = 1;
                    obj = earliestReservationAsync.await(this);
                    if (obj == coroutine_suspended) {
                    }
                    DisneyResortItem disneyResortItem2 = (DisneyResortItem) obj;
                    if (disneyResortItem2 != null) {
                    }
                }
                ResortManagerImpl resortManagerImpl = this.this$0;
                String str = this.$reservationNumber;
                int i2 = this.$feature;
                this.label = 2;
                obj = resortManagerImpl.getResortItemWithId(str, i2, this);
                return coroutine_suspended;
            } catch (IOException e) {
                this.this$0.commonNewRelicUtils.trackItineraryException(e);
                return new Result.Failure(e);
            }
        }

        public final Object invoke(Continuation<? super Result<? extends DisneyResortItem>> continuation) {
            return create(continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.eservices_ui.commons.manager.impl.ResortManagerImpl$getResortItemWithId$1, reason: invalid class name */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    @DebugMetadata(c = "com.disney.wdpro.eservices_ui.commons.manager.impl.ResortManagerImpl", f = "ResortManagerImpl.kt", i = {0, 0}, l = {106}, m = "getResortItemWithId", n = {RoomDetailsApiClientImpl.QUERY_PARAM_RESERVATION_NUMBER, "feature"}, s = {"L$0", "I$0"}, v = 1)
    static final class AnonymousClass1 extends ContinuationImpl {
        int I$0;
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
            return ResortManagerImpl.this.getResortItemWithId(null, 0, this);
        }
    }

    @Inject
    public ResortManagerImpl(@NotNull ReservationRetriever reservationRetriever, @NotNull CommonNewRelicUtils commonNewRelicUtils, @NotNull Executor executor) {
        Intrinsics.checkNotNullParameter(reservationRetriever, "reservationRetriever");
        Intrinsics.checkNotNullParameter(commonNewRelicUtils, "commonNewRelicUtils");
        Intrinsics.checkNotNullParameter(executor, "executor");
        this.reservationRetriever = reservationRetriever;
        this.commonNewRelicUtils = commonNewRelicUtils;
        this.executor = executor;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object getResortItemWithId(String str, int i, Continuation<? super Result<? extends DisneyResortItem>> continuation) {
        AnonymousClass1 anonymousClass1;
        if (continuation instanceof AnonymousClass1) {
            anonymousClass1 = (AnonymousClass1) continuation;
            int i2 = anonymousClass1.label;
            if ((i2 & BluetoothController.ERROR) != 0) {
                anonymousClass1.label = i2 - BluetoothController.ERROR;
            } else {
                anonymousClass1 = new AnonymousClass1(continuation);
            }
        } else {
            anonymousClass1 = new AnonymousClass1(continuation);
        }
        Object objAwait = anonymousClass1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i3 = anonymousClass1.label;
        try {
            if (i3 == 0) {
                ResultKt.throwOnFailure(objAwait);
                w0<DisneyResortItem> w0VarFetchResortItemFromItineraryAsync = this.reservationRetriever.fetchResortItemFromItineraryAsync(str, i);
                anonymousClass1.L$0 = SpillingKt.nullOutSpilledVariable(str);
                anonymousClass1.I$0 = i;
                anonymousClass1.label = 1;
                objAwait = w0VarFetchResortItemFromItineraryAsync.await(anonymousClass1);
                if (objAwait == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i3 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(objAwait);
            }
            DisneyResortItem disneyResortItem = (DisneyResortItem) objAwait;
            return disneyResortItem != null ? new Result.Success(disneyResortItem) : new Result.Failure(new IOException(RESORT_ITEM_NULL));
        } catch (IOException e) {
            this.commonNewRelicUtils.trackItineraryException(e);
            return new Result.Failure(e);
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // com.disney.wdpro.eservices_ui.commons.manager.ResortManager
    @Nullable
    /* JADX INFO: renamed from: getReservationListAsync-IoAF18A */
    public Object mo36getReservationListAsyncIoAF18A(@NotNull Continuation<? super kotlin.Result<? extends List<? extends DisneyResortItem>>> continuation) {
        ResortManagerImpl$getReservationListAsync$1 resortManagerImpl$getReservationListAsync$1;
        if (continuation instanceof ResortManagerImpl$getReservationListAsync$1) {
            resortManagerImpl$getReservationListAsync$1 = (ResortManagerImpl$getReservationListAsync$1) continuation;
            int i = resortManagerImpl$getReservationListAsync$1.label;
            if ((i & BluetoothController.ERROR) != 0) {
                resortManagerImpl$getReservationListAsync$1.label = i - BluetoothController.ERROR;
            } else {
                resortManagerImpl$getReservationListAsync$1 = new ResortManagerImpl$getReservationListAsync$1(this, continuation);
            }
        } else {
            resortManagerImpl$getReservationListAsync$1 = new ResortManagerImpl$getReservationListAsync$1(this, continuation);
        }
        Object objAwait = resortManagerImpl$getReservationListAsync$1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = resortManagerImpl$getReservationListAsync$1.label;
        try {
            if (i2 == 0) {
                ResultKt.throwOnFailure(objAwait);
                this.reservationRetriever.invalidateCache();
                kotlin.Result.Companion companion = kotlin.Result.Companion;
                w0<List<DisneyResortItem>> reservationListAsync = this.reservationRetriever.getReservationListAsync(1);
                resortManagerImpl$getReservationListAsync$1.label = 1;
                objAwait = reservationListAsync.await(resortManagerImpl$getReservationListAsync$1);
                if (objAwait == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i2 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(objAwait);
            }
            return kotlin.Result.constructor-impl(objAwait);
        } catch (IOException e) {
            kotlin.Result.Companion companion2 = kotlin.Result.Companion;
            return kotlin.Result.constructor-impl(ResultKt.createFailure(e));
        }
    }

    @Override // com.disney.wdpro.eservices_ui.commons.manager.ResortManager
    @Nullable
    public Object getReservationWithCoroutines(int i, @Nullable String str, @NotNull Continuation<? super Result<? extends DisneyResortItem>> continuation) {
        return this.executor.launchInNetWorkThread(new AnonymousClass2(i, this, str, null), continuation);
    }

    /* JADX WARN: Code duplicated, block: B:13:0x0020  */
    /* JADX WARN: Code duplicated, block: B:18:0x0028 A[Catch: IOException -> 0x001c, TryCatch #0 {IOException -> 0x001c, blocks: (B:6:0x000e, B:9:0x0015, B:21:0x0037, B:18:0x0028, B:19:0x002f), top: B:25:0x000e }] */
    /* JADX WARN: Code duplicated, block: B:19:0x002f A[Catch: IOException -> 0x001c, TryCatch #0 {IOException -> 0x001c, blocks: (B:6:0x000e, B:9:0x0015, B:21:0x0037, B:18:0x0028, B:19:0x002f), top: B:25:0x000e }] */
    /* JADX WARN: Code duplicated, block: B:21:0x0037 A[Catch: IOException -> 0x001c, TRY_LEAVE, TryCatch #0 {IOException -> 0x001c, blocks: (B:6:0x000e, B:9:0x0015, B:21:0x0037, B:18:0x0028, B:19:0x002f), top: B:25:0x000e }] */
    @Override // com.disney.wdpro.eservices_ui.commons.manager.ResortManager
    @NotNull
    public ResortManager.ResortEvent getResortReservation(int feature, @Nullable String reservationNumber) {
        DisneyResortItem disneyResortItemFetchResortItemFromItinerary;
        ResortManager.ResortEvent resortEvent = new ResortManager.ResortEvent();
        if (feature == 0) {
            this.reservationRetriever.invalidateCache();
        }
        if (reservationNumber != null) {
            try {
                if (reservationNumber.length() != 0) {
                    disneyResortItemFetchResortItemFromItinerary = this.reservationRetriever.fetchResortItemFromItinerary(reservationNumber, feature);
                } else if (feature != 0) {
                    disneyResortItemFetchResortItemFromItinerary = this.reservationRetriever.getReservationsSorted(feature);
                } else if (feature != 1 || feature == 2) {
                    disneyResortItemFetchResortItemFromItinerary = this.reservationRetriever.getEarliestReservation(feature);
                } else {
                    disneyResortItemFetchResortItemFromItinerary = null;
                }
                if (disneyResortItemFetchResortItemFromItinerary != null) {
                    resortEvent.setResult(disneyResortItemFetchResortItemFromItinerary);
                    return resortEvent;
                }
            } catch (IOException e) {
                resortEvent.setException(e);
                this.commonNewRelicUtils.trackItineraryException(e);
            }
        } else {
            if (feature != 0) {
                disneyResortItemFetchResortItemFromItinerary = this.reservationRetriever.getReservationsSorted(feature);
            } else if (feature != 1) {
                disneyResortItemFetchResortItemFromItinerary = this.reservationRetriever.getEarliestReservation(feature);
            } else {
                disneyResortItemFetchResortItemFromItinerary = this.reservationRetriever.getEarliestReservation(feature);
            }
            if (disneyResortItemFetchResortItemFromItinerary != null) {
                resortEvent.setResult(disneyResortItemFetchResortItemFromItinerary);
                return resortEvent;
            }
        }
        return resortEvent;
    }

    @Override // com.disney.wdpro.eservices_ui.commons.manager.ResortManager
    @NotNull
    public ResortManager.ResortListEvent getResortReservationList() {
        ResortManager.ResortListEvent resortListEvent = new ResortManager.ResortListEvent();
        try {
            this.reservationRetriever.invalidateCache();
            resortListEvent.setResult(this.reservationRetriever.getReservationListInternal(1));
            return resortListEvent;
        } catch (IOException e) {
            resortListEvent.setException(e);
            this.commonNewRelicUtils.trackItineraryException(e);
            return resortListEvent;
        }
    }
}
