package com.disney.wdpro.lambdareportinglib;

import android.content.Context;
import androidx.lifecycle.e0;
import androidx.lifecycle.s0;
import androidx.work.b0;
import androidx.work.d0;
import androidx.work.m;
import androidx.work.t0;
import com.disney.wdpro.itinerary_cache.analytics.ItineraryCacheAnalyticsUtils;
import com.disney.wdpro.lambdareportinglib.work.AnalyticEnqueueWorker;
import com.disney.wdpro.photopass.services.model.lambdareporting.AnalyticsResponse;
import gn.e;
import javax.inject.Inject;
import javax.inject.Named;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import kotlinx.coroutines.f2;
import kotlinx.coroutines.i;
import kotlinx.coroutines.p0;
import kotlinx.coroutines.r0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import sy.c;

/* JADX INFO: loaded from: dlr-dex\classes4.dex */
@Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u0000 \u001e2\u00020\u0001:\u0001\u001fB#\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0001\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ7\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u000b\u001a\u00020\n2\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\f2\u0012\b\u0002\u0010\u0010\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u000f\u0018\u00010\u000eH\u0002¢\u0006\u0004\b\u0012\u0010\u0013J5\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0015\u001a\u00020\u00142\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\f2\u0012\b\u0002\u0010\u0010\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u000f\u0018\u00010\u000e¢\u0006\u0004\b\u0017\u0010\u0018R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0019R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\u001aR\u0014\u0010\u001c\u001a\u00020\u001b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001c\u0010\u001d¨\u0006 "}, d2 = {"Lcom/disney/wdpro/lambdareportinglib/a;", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "Landroid/content/Context;", "context", "Lry/a;", "analyticsRepository", "Lkotlinx/coroutines/p0;", "coroutineScope", "<init>", "(Landroid/content/Context;Lry/a;Lkotlinx/coroutines/p0;)V", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "insertedId", "Landroidx/lifecycle/e0;", "lifecycleOwner", "Landroidx/lifecycle/s0;", "Landroidx/work/s0;", "observer", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "c", "(JLandroidx/lifecycle/e0;Landroidx/lifecycle/s0;)V", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "payload", "Lkotlinx/coroutines/f2;", "d", "(Ljava/lang/String;Landroidx/lifecycle/e0;Landroidx/lifecycle/s0;)Lkotlinx/coroutines/f2;", "Lry/a;", "Lkotlinx/coroutines/p0;", "Landroidx/work/t0;", "workManager", "Landroidx/work/t0;", "Companion", "a", "lambdareporting_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nLambdaReportingManager.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LambdaReportingManager.kt\ncom/disney/wdpro/lambdareportinglib/LambdaReportingManager\n+ 2 OneTimeWorkRequest.kt\nandroidx/work/OneTimeWorkRequestKt\n*L\n1#1,82:1\n105#2:83\n*S KotlinDebug\n*F\n+ 1 LambdaReportingManager.kt\ncom/disney/wdpro/lambdareportinglib/LambdaReportingManager\n*L\n66#1:83\n*E\n"})
public final class a {

    @NotNull
    private static final String ENQUEUE_WORK_NAME = "AnalyticEnqueueWorker";

    @NotNull
    private final ry.a analyticsRepository;

    @NotNull
    private final p0 coroutineScope;

    @NotNull
    private final t0 workManager;

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.wdpro.lambdareportinglib.LambdaReportingManager$sendAnalytics$1", f = "LambdaReportingManager.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class b extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
        final /* synthetic */ e0 $lifecycleOwner;
        final /* synthetic */ s0<androidx.work.s0> $observer;
        final /* synthetic */ String $payload;
        int label;
        final /* synthetic */ a this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        b(String str, a aVar, e0 e0Var, s0<androidx.work.s0> s0Var, Continuation<? super b> continuation) {
            super(2, continuation);
            this.$payload = str;
            this.this$0 = aVar;
            this.$lifecycleOwner = e0Var;
            this.$observer = s0Var;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new b(this.$payload, this.this$0, this.$lifecycleOwner, this.$observer, continuation);
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
        public final Object invokeSuspend(Object obj) throws NoWhenBranchMatchedException {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            try {
                if (StringsKt.isBlank(this.$payload)) {
                    return Unit.INSTANCE;
                }
                long jD = this.this$0.analyticsRepository.d(this.$payload);
                AnalyticsResponse.ServiceError serviceErrorE = this.this$0.analyticsRepository.e(CollectionsKt.listOf(this.$payload));
                if ((serviceErrorE instanceof AnalyticsResponse.Success) || Intrinsics.areEqual(serviceErrorE, AnalyticsResponse.BadRequest.INSTANCE)) {
                    this.this$0.analyticsRepository.b(jD);
                } else {
                    if (!(serviceErrorE instanceof AnalyticsResponse.ServiceError)) {
                        throw new NoWhenBranchMatchedException();
                    }
                    Exception exception = serviceErrorE.getException();
                    if (exception != null) {
                        Boxing.boxInt(e.d(exception.getMessage(), new Object[0]));
                    }
                    this.this$0.c(jD, this.$lifecycleOwner, this.$observer);
                }
                return Unit.INSTANCE;
            } catch (Exception e) {
                e.getMessage();
            }
        }

        public final Object invoke(p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    @Inject
    public a(@NotNull Context context, @NotNull ry.a aVar, @Named("LambdaCoroutineScope") @NotNull p0 p0Var) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(aVar, "analyticsRepository");
        Intrinsics.checkNotNullParameter(p0Var, "coroutineScope");
        this.analyticsRepository = aVar;
        this.coroutineScope = p0Var;
        this.workManager = t0.a.a(context);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void c(long insertedId, e0 lifecycleOwner, s0<androidx.work.s0> observer) {
        this.analyticsRepository.h(insertedId, c.FAILED);
        d0 d0VarB = new d0.a(AnalyticEnqueueWorker.class).j(new androidx.work.e.a().b(b0.CONNECTED).a()).b();
        this.workManager.h(ENQUEUE_WORK_NAME, m.REPLACE, d0VarB);
        if (lifecycleOwner == null || observer == null) {
            return;
        }
        this.workManager.l(d0VarB.a()).observe(lifecycleOwner, observer);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ f2 e(a aVar, String str, e0 e0Var, s0 s0Var, int i, Object obj) {
        if ((i & 2) != 0) {
            e0Var = null;
        }
        if ((i & 4) != 0) {
            s0Var = null;
        }
        return aVar.d(str, e0Var, s0Var);
    }

    @NotNull
    public final f2 d(@NotNull String payload, @Nullable e0 lifecycleOwner, @Nullable s0<androidx.work.s0> observer) {
        Intrinsics.checkNotNullParameter(payload, "payload");
        return i.d(this.coroutineScope, (CoroutineContext) null, (r0) null, new b(payload, this, lifecycleOwner, observer, null), 3, (Object) null);
    }
}
