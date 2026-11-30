package com.disney.wdpro.hawkeye.domain.media.mbp.usecase;

import com.disney.wdpro.analytics.o;
import com.disney.wdpro.hawkeye.domain.guest_products.model.HawkeyeMagicBandPlusDetails;
import com.disney.wdpro.ma.coroutines.MADispatchers;
import com.disney.wdpro.ma.support.core.result.Result;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.b3;
import kotlinx.coroutines.f2;
import kotlinx.coroutines.p0;
import kotlinx.coroutines.r0;
import org.apache.tika.utils.StringUtils;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes3.dex */
@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJn\u0010\u0016\u001aJ\u0012 \u0012\u001e\u0012\u0004\u0012\u00020\u0013\u0012\u0014\u0012\u0012\u0012\u0004\u0012\u00020\u00140\u0011j\b\u0012\u0004\u0012\u00020\u0014`\u00150\u00120\u0011j$\u0012 \u0012\u001e\u0012\u0004\u0012\u00020\u0013\u0012\u0014\u0012\u0012\u0012\u0004\u0012\u00020\u00140\u0011j\b\u0012\u0004\u0012\u00020\u0014`\u00150\u0012`\u00152\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\r0\f2\u0006\u0010\u0010\u001a\u00020\u000fH\u0096B¢\u0006\u0004\b\u0016\u0010\u0017R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0018R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0019R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\u001aR\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u001b¨\u0006\u001c"}, d2 = {"Lcom/disney/wdpro/hawkeye/domain/media/mbp/usecase/e;", "Lcom/disney/wdpro/hawkeye/domain/media/mbp/usecase/d;", "Lcom/disney/wdpro/ma/coroutines/MADispatchers;", "dispatchers", "Lcom/disney/wdpro/hawkeye/domain/guest_products/repository/g;", "productRepository", "Lcom/disney/wdpro/analytics/o;", "crashHelper", "Los/a;", "reporter", "<init>", "(Lcom/disney/wdpro/ma/coroutines/MADispatchers;Lcom/disney/wdpro/hawkeye/domain/guest_products/repository/g;Lcom/disney/wdpro/analytics/o;Los/a;)V", StringUtils.EMPTY, "Lcom/disney/wdpro/hawkeye/domain/media/mbp/usecase/c;", "input", StringUtils.EMPTY, "forceUpdate", "Lcom/disney/wdpro/ma/support/core/result/Result;", StringUtils.EMPTY, StringUtils.EMPTY, "Lcom/disney/wdpro/hawkeye/domain/guest_products/model/HawkeyeMagicBandPlusDetails;", "Lcom/disney/wdpro/ma/support/core/result/MAResult;", "a", "(Ljava/util/List;ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/disney/wdpro/ma/coroutines/MADispatchers;", "Lcom/disney/wdpro/hawkeye/domain/guest_products/repository/g;", "Lcom/disney/wdpro/analytics/o;", "Los/a;", "hawkeye-domain_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nHawkeyeGetMagicBandPlusDetailsUseCase.kt\nKotlin\n*S Kotlin\n*F\n+ 1 HawkeyeGetMagicBandPlusDetailsUseCase.kt\ncom/disney/wdpro/hawkeye/domain/media/mbp/usecase/HawkeyeGetMagicBandPlusDetailsUseCaseImpl\n+ 2 MAResultExtensions.kt\ncom/disney/wdpro/ma/support/core/result/MAResultExtensionsKt\n*L\n1#1,78:1\n27#2,5:79\n*S KotlinDebug\n*F\n+ 1 HawkeyeGetMagicBandPlusDetailsUseCase.kt\ncom/disney/wdpro/hawkeye/domain/media/mbp/usecase/HawkeyeGetMagicBandPlusDetailsUseCaseImpl\n*L\n43#1:79,5\n*E\n"})
public final class e implements d {

    @NotNull
    private final o crashHelper;

    @NotNull
    private final MADispatchers dispatchers;

    @NotNull
    private final com.disney.wdpro.hawkeye.domain.guest_products.repository.g productRepository;

    @NotNull
    private final os.a reporter;

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    @DebugMetadata(c = "com.disney.wdpro.hawkeye.domain.media.mbp.usecase.HawkeyeGetMagicBandPlusDetailsUseCaseImpl", f = "HawkeyeGetMagicBandPlusDetailsUseCase.kt", i = {0, 0, 0, 0, 0, 0}, l = {ut.a.MULC_PAGE_COUNT}, m = "invoke", n = {"input", "supervisorContext", "crashHelper$iv", "forceUpdate", "$i$f$runCatchingWith", "$i$a$-runCatchingWith-HawkeyeGetMagicBandPlusDetailsUseCaseImpl$invoke$2"}, s = {"L$0", "L$1", "L$2", "Z$0", "I$0", "I$1"}, v = 1)
    static final class a extends ContinuationImpl {
        int I$0;
        int I$1;
        Object L$0;
        Object L$1;
        Object L$2;
        boolean Z$0;
        int label;
        /* synthetic */ Object result;

        a(Continuation<? super a> continuation) {
            super(continuation);
        }

        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return e.this.a(null, false, this);
        }
    }

    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0006\u001a\u001e\u0012\u0004\u0012\u00020\u0002\u0012\u0014\u0012\u0012\u0012\u0004\u0012\u00020\u00040\u0003j\b\u0012\u0004\u0012\u00020\u0004`\u00050\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0006\u0010\u0007"}, d2 = {"Lkotlinx/coroutines/p0;", StringUtils.EMPTY, StringUtils.EMPTY, "Lcom/disney/wdpro/ma/support/core/result/Result;", "Lcom/disney/wdpro/hawkeye/domain/guest_products/model/HawkeyeMagicBandPlusDetails;", "Lcom/disney/wdpro/ma/support/core/result/MAResult;", "<anonymous>", "(Lkotlinx/coroutines/p0;)Ljava/util/Map;"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.wdpro.hawkeye.domain.media.mbp.usecase.HawkeyeGetMagicBandPlusDetailsUseCaseImpl$invoke$2$1", f = "HawkeyeGetMagicBandPlusDetailsUseCase.kt", i = {0}, l = {72}, m = "invokeSuspend", n = {"$this$withContext"}, s = {"L$0"}, v = 1)
    @SourceDebugExtension({"SMAP\nHawkeyeGetMagicBandPlusDetailsUseCase.kt\nKotlin\n*S Kotlin\n*F\n+ 1 HawkeyeGetMagicBandPlusDetailsUseCase.kt\ncom/disney/wdpro/hawkeye/domain/media/mbp/usecase/HawkeyeGetMagicBandPlusDetailsUseCaseImpl$invoke$2$1\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,78:1\n1563#2:79\n1634#2,3:80\n*S KotlinDebug\n*F\n+ 1 HawkeyeGetMagicBandPlusDetailsUseCase.kt\ncom/disney/wdpro/hawkeye/domain/media/mbp/usecase/HawkeyeGetMagicBandPlusDetailsUseCaseImpl$invoke$2$1\n*L\n45#1:79\n45#1:80,3\n*E\n"})
    static final class b extends SuspendLambda implements Function2<p0, Continuation<? super Map<String, ? extends Result<? extends HawkeyeMagicBandPlusDetails>>>, Object> {
        final /* synthetic */ boolean $forceUpdate;
        final /* synthetic */ List<HawkeyeGetMagicBandPlusDetailsRequest> $input;
        private /* synthetic */ Object L$0;
        int label;
        final /* synthetic */ e this$0;

        @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0005\u001a\u0014\u0012\u0004\u0012\u00020\u0002\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u00030\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"Lkotlinx/coroutines/p0;", "Lkotlin/Pair;", StringUtils.EMPTY, "Lcom/disney/wdpro/ma/support/core/result/Result;", "Lcom/disney/wdpro/hawkeye/domain/guest_products/model/HawkeyeMagicBandPlusDetails;", "<anonymous>", "(Lkotlinx/coroutines/p0;)Lkotlin/Pair;"}, k = 3, mv = {2, 2, 0})
        @DebugMetadata(c = "com.disney.wdpro.hawkeye.domain.media.mbp.usecase.HawkeyeGetMagicBandPlusDetailsUseCaseImpl$invoke$2$1$1$1", f = "HawkeyeGetMagicBandPlusDetailsUseCase.kt", i = {}, l = {52}, m = "invokeSuspend", n = {}, s = {}, v = 1)
        static final class a extends SuspendLambda implements Function2<p0, Continuation<? super Pair<? extends String, ? extends Result<? extends HawkeyeMagicBandPlusDetails>>>, Object> {
            final /* synthetic */ boolean $forceUpdate;
            final /* synthetic */ HawkeyeGetMagicBandPlusDetailsRequest $request;
            int label;
            final /* synthetic */ e this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            a(e eVar, HawkeyeGetMagicBandPlusDetailsRequest hawkeyeGetMagicBandPlusDetailsRequest, boolean z, Continuation<? super a> continuation) {
                super(2, continuation);
                this.this$0 = eVar;
                this.$request = hawkeyeGetMagicBandPlusDetailsRequest;
                this.$forceUpdate = z;
            }

            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new a(this.this$0, this.$request, this.$forceUpdate, continuation);
            }

            /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
            public final Object invokeSuspend(Object obj) throws NoWhenBranchMatchedException {
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i = this.label;
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    this.this$0.reporter.b(this.$request.getGuestId(), this.$request.getExternalNumber(), this.$request.getBandPaired());
                    com.disney.wdpro.hawkeye.domain.guest_products.repository.g gVar = this.this$0.productRepository;
                    String externalNumber = this.$request.getExternalNumber();
                    boolean z = this.$forceUpdate;
                    this.label = 1;
                    obj = gVar.a(externalNumber, z, this);
                    if (obj == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                }
                Result.Success success = (Result) obj;
                if (success instanceof Result.Success) {
                    this.this$0.reporter.c(this.$request.getGuestId(), this.$request.getExternalNumber(), this.$request.getBandPaired());
                    return TuplesKt.to(this.$request.getExternalNumber(), new Result.Success(success.getData()));
                }
                if (!(success instanceof Result.Failure)) {
                    throw new NoWhenBranchMatchedException();
                }
                os.a aVar = this.this$0.reporter;
                String guestId = this.$request.getGuestId();
                String externalNumber2 = this.$request.getExternalNumber();
                boolean bandPaired = this.$request.getBandPaired();
                String message = ((Result.Failure) success).getException().getMessage();
                if (message == null) {
                    message = StringUtils.EMPTY;
                }
                aVar.e(guestId, externalNumber2, bandPaired, message);
                return TuplesKt.to(this.$request.getExternalNumber(), success);
            }

            public final Object invoke(p0 p0Var, Continuation<? super Pair<String, ? extends Result<HawkeyeMagicBandPlusDetails>>> continuation) {
                return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        b(List<HawkeyeGetMagicBandPlusDetailsRequest> list, e eVar, boolean z, Continuation<? super b> continuation) {
            super(2, continuation);
            this.$input = list;
            this.this$0 = eVar;
            this.$forceUpdate = z;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            b bVar = new b(this.$input, this.this$0, this.$forceUpdate, continuation);
            bVar.L$0 = obj;
            return bVar;
        }

        public final Object invokeSuspend(Object obj) {
            p0 p0Var = (p0) this.L$0;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                List<HawkeyeGetMagicBandPlusDetailsRequest> list = this.$input;
                e eVar = this.this$0;
                boolean z = this.$forceUpdate;
                ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
                Iterator<T> it = list.iterator();
                while (it.hasNext()) {
                    arrayList.add(kotlinx.coroutines.i.b(p0Var, (CoroutineContext) null, (r0) null, new a(eVar, (HawkeyeGetMagicBandPlusDetailsRequest) it.next(), z, null), 3, (Object) null));
                }
                this.L$0 = SpillingKt.nullOutSpilledVariable(p0Var);
                this.label = 1;
                obj = kotlinx.coroutines.f.a(arrayList, this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            return MapsKt.toMap((Iterable) obj);
        }

        public final Object invoke(p0 p0Var, Continuation<? super Map<String, ? extends Result<HawkeyeMagicBandPlusDetails>>> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    public e(@NotNull MADispatchers mADispatchers, @NotNull com.disney.wdpro.hawkeye.domain.guest_products.repository.g gVar, @NotNull o oVar, @NotNull os.a aVar) {
        Intrinsics.checkNotNullParameter(mADispatchers, "dispatchers");
        Intrinsics.checkNotNullParameter(gVar, "productRepository");
        Intrinsics.checkNotNullParameter(oVar, "crashHelper");
        Intrinsics.checkNotNullParameter(aVar, "reporter");
        this.dispatchers = mADispatchers;
        this.productRepository = gVar;
        this.crashHelper = oVar;
        this.reporter = aVar;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // com.disney.wdpro.hawkeye.domain.media.mbp.usecase.d
    @Nullable
    public Object a(@NotNull List<HawkeyeGetMagicBandPlusDetailsRequest> list, boolean z, @NotNull Continuation<? super Result<? extends Map<String, ? extends Result<HawkeyeMagicBandPlusDetails>>>> continuation) {
        a aVar;
        o oVar;
        if (continuation instanceof a) {
            aVar = (a) continuation;
            int i = aVar.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                aVar.label = i - Integer.MIN_VALUE;
            } else {
                aVar = new a(continuation);
            }
        } else {
            aVar = new a(continuation);
        }
        Object objG = aVar.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = aVar.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(objG);
            CoroutineContext coroutineContextPlus = this.dispatchers.getIoDispatcher().plus(b3.b((f2) null, 1, (Object) null));
            o oVar2 = this.crashHelper;
            try {
                b bVar = new b(list, this, z, null);
                aVar.L$0 = SpillingKt.nullOutSpilledVariable(list);
                aVar.L$1 = SpillingKt.nullOutSpilledVariable(coroutineContextPlus);
                aVar.L$2 = oVar2;
                aVar.Z$0 = z;
                aVar.I$0 = 0;
                aVar.I$1 = 0;
                aVar.label = 1;
                objG = kotlinx.coroutines.i.g(coroutineContextPlus, bVar, aVar);
                if (objG == coroutine_suspended) {
                    return coroutine_suspended;
                }
                oVar = oVar2;
            } catch (Exception e) {
                e = e;
                oVar = oVar2;
                oVar.recordHandledException(e);
                return new Result.Failure(e);
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            oVar = (o) aVar.L$2;
            try {
                ResultKt.throwOnFailure(objG);
            } catch (Exception e2) {
                e = e2;
                oVar.recordHandledException(e);
                return new Result.Failure(e);
            }
        }
        return new Result.Success((Map) objG);
    }
}
