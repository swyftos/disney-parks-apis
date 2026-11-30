package com.disney.wdpro.lambdareportinglib.work;

import android.content.Context;
import androidx.work.CoroutineWorker;
import androidx.work.WorkerParameters;
import androidx.work.z;
import com.disney.wdpro.httpclient.authentication.f;
import com.disney.wdpro.itinerary_cache.analytics.ItineraryCacheAnalyticsUtils;
import com.disney.wdpro.photopass.services.model.lambdareporting.AnalyticsResponse;
import java.time.Instant;
import java.time.LocalDateTime;
import java.time.ZoneId;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.i;
import kotlinx.coroutines.p0;
import kotlinx.coroutines.q0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import sy.AnalyticEvent;

/* JADX INFO: loaded from: dlr-dex\classes4.dex */
@Metadata(d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0010\u000e\n\u0002\b\u0005\u0018\u0000 &2\u00020\u0001:\u0001'B/\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\f\u0010\rJ\u0017\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u000f\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\u001d\u0010\u0016\u001a\u00020\u00152\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u000e0\u0013H\u0002¢\u0006\u0004\b\u0016\u0010\u0017J\u001f\u0010\u001b\u001a\u00020\u001a2\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0019\u001a\u00020\u0018H\u0002¢\u0006\u0004\b\u001b\u0010\u001cJ\u0010\u0010\u001d\u001a\u00020\u0015H\u0096@¢\u0006\u0004\b\u001d\u0010\u001eJ\u0010\u0010\u001f\u001a\u00020\u0015H\u0087@¢\u0006\u0004\b\u001f\u0010\u001eR\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010 R\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010!R\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\"R\u0014\u0010$\u001a\u00020#8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b$\u0010%¨\u0006("}, d2 = {"Lcom/disney/wdpro/lambdareportinglib/work/AnalyticsUploadWorker;", "Landroidx/work/CoroutineWorker;", "Landroid/content/Context;", "context", "Landroidx/work/WorkerParameters;", "params", "Lry/a;", "analyticsRepository", "Lkotlin/coroutines/CoroutineContext;", "workerCoroutineContext", "Lcom/disney/wdpro/httpclient/authentication/f;", "authenticationManager", "<init>", "(Landroid/content/Context;Landroidx/work/WorkerParameters;Lry/a;Lkotlin/coroutines/CoroutineContext;Lcom/disney/wdpro/httpclient/authentication/f;)V", "Lsy/a;", "analyticEvent", "Lcom/disney/wdpro/photopass/services/model/lambdareporting/AnalyticsResponse;", "j", "(Lsy/a;)Lcom/disney/wdpro/photopass/services/model/lambdareporting/AnalyticsResponse;", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "analyticEvents", "Landroidx/work/z$a;", "i", "(Ljava/util/List;)Landroidx/work/z$a;", "Ljava/time/LocalDateTime;", "localTimeThreshold", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "k", "(Lsy/a;Ljava/time/LocalDateTime;)Z", "doWork", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "h", "Lry/a;", "Lkotlin/coroutines/CoroutineContext;", "Lcom/disney/wdpro/httpclient/authentication/f;", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "batchId", "Ljava/lang/String;", "Companion", "a", "lambdareporting_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nAnalyticsUploadWorker.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AnalyticsUploadWorker.kt\ncom/disney/wdpro/lambdareportinglib/work/AnalyticsUploadWorker\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,159:1\n1563#2:160\n1634#2,3:161\n*S KotlinDebug\n*F\n+ 1 AnalyticsUploadWorker.kt\ncom/disney/wdpro/lambdareportinglib/work/AnalyticsUploadWorker\n*L\n120#1:160\n120#1:161,3\n*E\n"})
public final class AnalyticsUploadWorker extends CoroutineWorker {

    @NotNull
    public static final String INPUT_DATA_BATCH_ID = "input_data_batch_id";
    public static final long OLD_RECORD_THRESHOLD_IN_DAYS = 2;

    @NotNull
    private final ry.a analyticsRepository;

    @NotNull
    private final f authenticationManager;

    @NotNull
    private final String batchId;

    @NotNull
    private final CoroutineContext workerCoroutineContext;

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    @DebugMetadata(c = "com.disney.wdpro.lambdareportinglib.work.AnalyticsUploadWorker", f = "AnalyticsUploadWorker.kt", i = {}, l = {44}, m = "doWork", n = {}, s = {}, v = 1)
    static final class b extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        b(Continuation<? super b> continuation) {
            super(continuation);
        }

        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return AnalyticsUploadWorker.this.doWork(this);
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    @DebugMetadata(c = "com.disney.wdpro.lambdareportinglib.work.AnalyticsUploadWorker", f = "AnalyticsUploadWorker.kt", i = {}, l = {52}, m = "executeUpload", n = {}, s = {}, v = 1)
    static final class c extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        c(Continuation<? super c> continuation) {
            super(continuation);
        }

        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return AnalyticsUploadWorker.this.h(this);
        }
    }

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00070\u0001¢\u0006\u0002\b\u0002*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lkotlinx/coroutines/p0;", "Landroidx/work/z$a;", "Lkotlin/jvm/internal/EnhancedNullability;", "<anonymous>", "(Lkotlinx/coroutines/p0;)Landroidx/work/z$a;"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.wdpro.lambdareportinglib.work.AnalyticsUploadWorker$executeUpload$2", f = "AnalyticsUploadWorker.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    @SourceDebugExtension({"SMAP\nAnalyticsUploadWorker.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AnalyticsUploadWorker.kt\ncom/disney/wdpro/lambdareportinglib/work/AnalyticsUploadWorker$executeUpload$2\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,159:1\n774#2:160\n865#2,2:161\n1761#2,3:164\n1869#2,2:167\n1#3:163\n*S KotlinDebug\n*F\n+ 1 AnalyticsUploadWorker.kt\ncom/disney/wdpro/lambdareportinglib/work/AnalyticsUploadWorker$executeUpload$2\n*L\n60#1:160\n60#1:161,2\n69#1:164,3\n74#1:167,2\n*E\n"})
    static final class d extends SuspendLambda implements Function2<p0, Continuation<? super z.a>, Object> {
        private /* synthetic */ Object L$0;
        int label;

        d(Continuation<? super d> continuation) {
            super(2, continuation);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            d dVar = AnalyticsUploadWorker.this.new d(continuation);
            dVar.L$0 = obj;
            return dVar;
        }

        /* JADX WARN: Code duplicated, block: B:44:0x00cf  */
        public final Object invokeSuspend(Object obj) {
            p0 p0Var = (p0) this.L$0;
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            if (AnalyticsUploadWorker.this.batchId.length() == 0) {
                return z.a.a();
            }
            LocalDateTime localDateTimeMinusDays = LocalDateTime.now().minusDays(2L);
            List<AnalyticEvent> listC = AnalyticsUploadWorker.this.analyticsRepository.c(AnalyticsUploadWorker.this.batchId);
            AnalyticsUploadWorker analyticsUploadWorker = AnalyticsUploadWorker.this;
            ArrayList<AnalyticEvent> arrayList = new ArrayList();
            for (Object obj2 : listC) {
                Intrinsics.checkNotNull(localDateTimeMinusDays);
                if (analyticsUploadWorker.k((AnalyticEvent) obj2, localDateTimeMinusDays)) {
                    arrayList.add(obj2);
                }
            }
            if (arrayList.isEmpty()) {
                return z.a.d();
            }
            if (!AnalyticsUploadWorker.this.authenticationManager.isUserAuthenticated()) {
                return z.a.c();
            }
            if (!arrayList.isEmpty()) {
                Iterator it = arrayList.iterator();
                while (true) {
                    if (it.hasNext()) {
                        if (((AnalyticEvent) it.next()).getUploadState() == sy.c.SERVICE_BAD_REQUEST) {
                        }
                    } else if (arrayList.size() != 1) {
                        q0.h(p0Var);
                        return AnalyticsUploadWorker.this.i(arrayList);
                    }
                }
            } else if (arrayList.size() != 1) {
                q0.h(p0Var);
                return AnalyticsUploadWorker.this.i(arrayList);
            }
            AnalyticsUploadWorker analyticsUploadWorker2 = AnalyticsUploadWorker.this;
            boolean z = false;
            for (AnalyticEvent analyticEvent : arrayList) {
                q0.h(p0Var);
                if (analyticsUploadWorker2.j(analyticEvent) instanceof AnalyticsResponse.ServiceError) {
                    z = true;
                }
            }
            return z ? z.a.c() : z.a.d();
        }

        public final Object invoke(p0 p0Var, Continuation<? super z.a> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AnalyticsUploadWorker(@NotNull Context context, @NotNull WorkerParameters workerParameters, @NotNull ry.a aVar, @NotNull CoroutineContext coroutineContext, @NotNull f fVar) {
        super(context, workerParameters);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(workerParameters, "params");
        Intrinsics.checkNotNullParameter(aVar, "analyticsRepository");
        Intrinsics.checkNotNullParameter(coroutineContext, "workerCoroutineContext");
        Intrinsics.checkNotNullParameter(fVar, "authenticationManager");
        this.analyticsRepository = aVar;
        this.workerCoroutineContext = coroutineContext;
        this.authenticationManager = fVar;
        String strG = getInputData().g(INPUT_DATA_BATCH_ID);
        this.batchId = strG == null ? ItineraryCacheAnalyticsUtils.EMPTY_FIELD : strG;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final z.a i(List<AnalyticEvent> analyticEvents) throws NoWhenBranchMatchedException {
        List<AnalyticEvent> list = analyticEvents;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(((AnalyticEvent) it.next()).getPayload());
        }
        AnalyticsResponse.ServiceError serviceErrorE = this.analyticsRepository.e(arrayList);
        if (serviceErrorE instanceof AnalyticsResponse.Success) {
            this.analyticsRepository.a(this.batchId);
            z.a aVarD = z.a.d();
            Intrinsics.checkNotNull(aVarD);
            return aVarD;
        }
        if (serviceErrorE instanceof AnalyticsResponse.BadRequest) {
            this.analyticsRepository.f(this.batchId, sy.c.SERVICE_BAD_REQUEST);
            z.a aVarC = z.a.c();
            Intrinsics.checkNotNull(aVarC);
            return aVarC;
        }
        if (!(serviceErrorE instanceof AnalyticsResponse.ServiceError)) {
            throw new NoWhenBranchMatchedException();
        }
        Exception exception = serviceErrorE.getException();
        if (exception != null) {
            exception.getMessage();
        }
        z.a aVarC2 = z.a.c();
        Intrinsics.checkNotNull(aVarC2);
        return aVarC2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final AnalyticsResponse j(AnalyticEvent analyticEvent) throws NoWhenBranchMatchedException {
        AnalyticsResponse.ServiceError serviceErrorE = this.analyticsRepository.e(CollectionsKt.listOf(analyticEvent.getPayload()));
        if ((serviceErrorE instanceof AnalyticsResponse.Success) || Intrinsics.areEqual(serviceErrorE, AnalyticsResponse.BadRequest.INSTANCE)) {
            this.analyticsRepository.b(analyticEvent.getEventId());
            return serviceErrorE;
        }
        if (!(serviceErrorE instanceof AnalyticsResponse.ServiceError)) {
            throw new NoWhenBranchMatchedException();
        }
        Exception exception = serviceErrorE.getException();
        if (exception != null) {
            exception.getMessage();
        }
        return serviceErrorE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean k(AnalyticEvent analyticEvent, LocalDateTime localTimeThreshold) {
        boolean zIsAfter = LocalDateTime.ofInstant(Instant.ofEpochMilli(analyticEvent.getEventTime()), ZoneId.systemDefault()).isAfter(localTimeThreshold);
        if (!zIsAfter) {
            this.analyticsRepository.b(analyticEvent.getEventId());
        }
        return zIsAfter;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Nullable
    public Object doWork(@NotNull Continuation<? super z.a> continuation) {
        b bVar;
        if (continuation instanceof b) {
            bVar = (b) continuation;
            int i = bVar.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                bVar.label = i - Integer.MIN_VALUE;
            } else {
                bVar = new b(continuation);
            }
        } else {
            bVar = new b(continuation);
        }
        Object objH = bVar.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = bVar.label;
        try {
            if (i2 == 0) {
                ResultKt.throwOnFailure(objH);
                bVar.label = 1;
                objH = h(bVar);
                if (objH == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i2 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(objH);
            }
            return (z.a) objH;
        } catch (CancellationException unused) {
            z.a aVarC = z.a.c();
            Intrinsics.checkNotNull(aVarC);
            return aVarC;
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Nullable
    public final Object h(@NotNull Continuation<? super z.a> continuation) {
        c cVar;
        if (continuation instanceof c) {
            cVar = (c) continuation;
            int i = cVar.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                cVar.label = i - Integer.MIN_VALUE;
            } else {
                cVar = new c(continuation);
            }
        } else {
            cVar = new c(continuation);
        }
        Object objG = cVar.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = cVar.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(objG);
            CoroutineContext coroutineContext = this.workerCoroutineContext;
            d dVar = new d(null);
            cVar.label = 1;
            objG = i.g(coroutineContext, dVar, cVar);
            if (objG == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(objG);
        }
        Intrinsics.checkNotNullExpressionValue(objG, "withContext(...)");
        return objG;
    }
}
