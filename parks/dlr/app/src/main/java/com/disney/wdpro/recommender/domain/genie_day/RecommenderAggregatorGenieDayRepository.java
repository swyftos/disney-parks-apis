package com.disney.wdpro.recommender.domain.genie_day;

import com.disney.wdpro.analytics.o;
import com.disney.wdpro.ma.support.core.mappers.ModelMapper;
import com.disney.wdpro.recommender.core.RecommenderConstants;
import com.disney.wdpro.recommender.core.di.coroutines.RecommenderIoCoroutineContext;
import com.disney.wdpro.recommender.core.di.coroutines.RecommenderMainCoroutineContext;
import com.disney.wdpro.recommender.core.di.genie_day.RecommenderItineraryCacheTTLInSeconds;
import com.disney.wdpro.recommender.core.extensions.ThrowableExtensionsKt;
import com.disney.wdpro.recommender.core.manager.RecommenderManager;
import com.disney.wdpro.recommender.domain.genie_day.cache.RecommenderBuildItineraryCache;
import com.disney.wdpro.recommender.domain.genie_day.cache.RecommenderMyDayCacheData;
import com.disney.wdpro.recommender.domain.genie_day.mapper.RecommenderItineraryResponseToRecommenderGenieDayMapper;
import com.disney.wdpro.recommender.services.model.MalformedFlexItemsLogger;
import com.disney.wdpro.recommender.ui.itinerary.temp.RecommenderTempItineraryResponsePublisher;
import java.time.Duration;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.i;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes23.dex */
@Metadata(d1 = {"\u0000b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\f\b\u0007\u0018\u00002\u00020\u0001Bc\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0012\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u0006\u0012\b\b\u0001\u0010\u000b\u001a\u00020\n\u0012\b\b\u0001\u0010\f\u001a\u00020\n\u0012\b\b\u0001\u0010\u000e\u001a\u00020\r\u0012\u0006\u0010\u0010\u001a\u00020\u000f\u0012\u0006\u0010\u0012\u001a\u00020\u0011\u0012\u0006\u0010\u0014\u001a\u00020\u0013¢\u0006\u0004\b\u0015\u0010\u0016J\u0012\u0010\u0017\u001a\u0004\u0018\u00010\bH\u0082@¢\u0006\u0004\b\u0017\u0010\u0018J\u0017\u0010\u001c\u001a\u00020\u001b2\u0006\u0010\u001a\u001a\u00020\u0019H\u0002¢\u0006\u0004\b\u001c\u0010\u001dJ&\u0010$\u001a\b\u0012\u0004\u0012\u00020\b0!2\u0006\u0010\u001f\u001a\u00020\u001e2\u0006\u0010 \u001a\u00020\u001bH\u0096@¢\u0006\u0004\b\"\u0010#R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010%R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010&R \u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010'R\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010(R\u0014\u0010\f\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010(R\u0014\u0010\u000e\u001a\u00020\r8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010)R\u0014\u0010\u0010\u001a\u00020\u000f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010*R\u0014\u0010\u0012\u001a\u00020\u00118\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010+R\u0014\u0010\u0014\u001a\u00020\u00138\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010,¨\u0006-"}, d2 = {"Lcom/disney/wdpro/recommender/domain/genie_day/RecommenderAggregatorGenieDayRepository;", "Lcom/disney/wdpro/recommender/domain/genie_day/RecommenderGenieDayRepository;", "Lcom/disney/wdpro/recommender/core/manager/RecommenderManager;", "recommenderManager", "Lcom/disney/wdpro/recommender/domain/genie_day/cache/RecommenderBuildItineraryCache;", "genieDayCache", "Lcom/disney/wdpro/ma/support/core/mappers/ModelMapper;", "Lcom/disney/wdpro/recommender/domain/genie_day/mapper/RecommenderItineraryResponseToRecommenderGenieDayMapper$GenieDayInput;", "Lcom/disney/wdpro/recommender/domain/genie_day/RecommenderGenieDay;", "mapper", "Lkotlin/coroutines/CoroutineContext;", "ioContext", "mainContext", "", "cacheTTLInSeconds", "Lcom/disney/wdpro/recommender/ui/itinerary/temp/RecommenderTempItineraryResponsePublisher;", "responsePublisher", "Lcom/disney/wdpro/recommender/core/utils/MalformedFlexItemsLogger;", "flexItemsLogger", "Lcom/disney/wdpro/analytics/o;", "crashHelper", "<init>", "(Lcom/disney/wdpro/recommender/core/manager/RecommenderManager;Lcom/disney/wdpro/recommender/domain/genie_day/cache/RecommenderBuildItineraryCache;Lcom/disney/wdpro/ma/support/core/mappers/ModelMapper;Lkotlin/coroutines/CoroutineContext;Lkotlin/coroutines/CoroutineContext;ILcom/disney/wdpro/recommender/ui/itinerary/temp/RecommenderTempItineraryResponsePublisher;Lcom/disney/wdpro/recommender/core/utils/MalformedFlexItemsLogger;Lcom/disney/wdpro/analytics/o;)V", "getCacheIfValid", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "cacheTimestamp", "", "isItineraryCacheValid", "(Ljava/lang/String;)Z", "Lcom/disney/wdpro/recommender/domain/genie_day/RecommenderMyDayDataParams;", "params", "useCache", "Lkotlin/Result;", "get-0E7RQCE", "(Lcom/disney/wdpro/recommender/domain/genie_day/RecommenderMyDayDataParams;ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "get", "Lcom/disney/wdpro/recommender/core/manager/RecommenderManager;", "Lcom/disney/wdpro/recommender/domain/genie_day/cache/RecommenderBuildItineraryCache;", "Lcom/disney/wdpro/ma/support/core/mappers/ModelMapper;", "Lkotlin/coroutines/CoroutineContext;", "I", "Lcom/disney/wdpro/recommender/ui/itinerary/temp/RecommenderTempItineraryResponsePublisher;", "Lcom/disney/wdpro/recommender/core/utils/MalformedFlexItemsLogger;", "Lcom/disney/wdpro/analytics/o;", "recommender-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nRecommenderGenieDayRepository.kt\nKotlin\n*S Kotlin\n*F\n+ 1 RecommenderGenieDayRepository.kt\ncom/disney/wdpro/recommender/domain/genie_day/RecommenderAggregatorGenieDayRepository\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,177:1\n1#2:178\n*E\n"})
public final class RecommenderAggregatorGenieDayRepository implements RecommenderGenieDayRepository {
    public static final int $stable = 8;
    private final int cacheTTLInSeconds;

    @NotNull
    private final o crashHelper;

    @NotNull
    private final MalformedFlexItemsLogger flexItemsLogger;

    @NotNull
    private final RecommenderBuildItineraryCache genieDayCache;

    @NotNull
    private final CoroutineContext ioContext;

    @NotNull
    private final CoroutineContext mainContext;

    @NotNull
    private final ModelMapper<RecommenderItineraryResponseToRecommenderGenieDayMapper.GenieDayInput, RecommenderGenieDay> mapper;

    @NotNull
    private final RecommenderManager recommenderManager;

    @NotNull
    private final RecommenderTempItineraryResponsePublisher responsePublisher;

    /* JADX INFO: renamed from: com.disney.wdpro.recommender.domain.genie_day.RecommenderAggregatorGenieDayRepository$getCacheIfValid$1, reason: invalid class name */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    @DebugMetadata(c = "com.disney.wdpro.recommender.domain.genie_day.RecommenderAggregatorGenieDayRepository", f = "RecommenderGenieDayRepository.kt", i = {1, 1, 1}, l = {149, 157}, m = "getCacheIfValid", n = {"cachedGenieDay", "cacheData", "$i$a$-onSuccess-RecommenderAggregatorGenieDayRepository$getCacheIfValid$3"}, s = {"L$0", "L$1", "I$0"}, v = 1)
    static final class AnonymousClass1 extends ContinuationImpl {
        int I$0;
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(continuation);
        }

        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return RecommenderAggregatorGenieDayRepository.this.getCacheIfValid(this);
        }
    }

    @Inject
    public RecommenderAggregatorGenieDayRepository(@NotNull RecommenderManager recommenderManager, @NotNull RecommenderBuildItineraryCache recommenderBuildItineraryCache, @NotNull ModelMapper<RecommenderItineraryResponseToRecommenderGenieDayMapper.GenieDayInput, RecommenderGenieDay> modelMapper, @RecommenderIoCoroutineContext @NotNull CoroutineContext coroutineContext, @RecommenderMainCoroutineContext @NotNull CoroutineContext coroutineContext2, @RecommenderItineraryCacheTTLInSeconds int i, @NotNull RecommenderTempItineraryResponsePublisher recommenderTempItineraryResponsePublisher, @NotNull MalformedFlexItemsLogger malformedFlexItemsLogger, @NotNull o oVar) {
        Intrinsics.checkNotNullParameter(recommenderManager, "recommenderManager");
        Intrinsics.checkNotNullParameter(recommenderBuildItineraryCache, "genieDayCache");
        Intrinsics.checkNotNullParameter(modelMapper, "mapper");
        Intrinsics.checkNotNullParameter(coroutineContext, "ioContext");
        Intrinsics.checkNotNullParameter(coroutineContext2, "mainContext");
        Intrinsics.checkNotNullParameter(recommenderTempItineraryResponsePublisher, "responsePublisher");
        Intrinsics.checkNotNullParameter(malformedFlexItemsLogger, "flexItemsLogger");
        Intrinsics.checkNotNullParameter(oVar, "crashHelper");
        this.recommenderManager = recommenderManager;
        this.genieDayCache = recommenderBuildItineraryCache;
        this.mapper = modelMapper;
        this.ioContext = coroutineContext;
        this.mainContext = coroutineContext2;
        this.cacheTTLInSeconds = i;
        this.responsePublisher = recommenderTempItineraryResponsePublisher;
        this.flexItemsLogger = malformedFlexItemsLogger;
        this.crashHelper = oVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object getCacheIfValid(Continuation<? super RecommenderGenieDay> continuation) {
        AnonymousClass1 anonymousClass1;
        Object objMo264getIoAF18A;
        String cacheTimestamp;
        if (continuation instanceof AnonymousClass1) {
            anonymousClass1 = (AnonymousClass1) continuation;
            int i = anonymousClass1.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                anonymousClass1.label = i - Integer.MIN_VALUE;
            } else {
                anonymousClass1 = new AnonymousClass1(continuation);
            }
        } else {
            anonymousClass1 = new AnonymousClass1(continuation);
        }
        Object obj = anonymousClass1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = anonymousClass1.label;
        try {
            if (i2 == 0) {
                ResultKt.throwOnFailure(obj);
                RecommenderBuildItineraryCache recommenderBuildItineraryCache = this.genieDayCache;
                anonymousClass1.label = 1;
                objMo264getIoAF18A = recommenderBuildItineraryCache.mo264getIoAF18A(anonymousClass1);
                if (objMo264getIoAF18A == coroutine_suspended) {
                }
                return coroutine_suspended;
            }
            if (i2 == 1) {
                ResultKt.throwOnFailure(obj);
                objMo264getIoAF18A = ((Result) obj).unbox-impl();
            } else {
                if (i2 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            return null;
            Throwable th = Result.exceptionOrNull-impl(objMo264getIoAF18A);
            if (th != null) {
                this.crashHelper.recordHandledException(ThrowableExtensionsKt.asException(th));
            }
            if (Result.isSuccess-impl(objMo264getIoAF18A)) {
                RecommenderMyDayCacheData recommenderMyDayCacheData = (RecommenderMyDayCacheData) objMo264getIoAF18A;
                RecommenderGenieDay genieDay = recommenderMyDayCacheData != null ? recommenderMyDayCacheData.getGenieDay() : null;
                if (recommenderMyDayCacheData != null && (cacheTimestamp = recommenderMyDayCacheData.getCacheTimestamp()) != null && isItineraryCacheValid(cacheTimestamp)) {
                    return genieDay;
                }
                RecommenderBuildItineraryCache recommenderBuildItineraryCache2 = this.genieDayCache;
                anonymousClass1.L$0 = SpillingKt.nullOutSpilledVariable(recommenderMyDayCacheData);
                anonymousClass1.L$1 = SpillingKt.nullOutSpilledVariable(genieDay);
                anonymousClass1.I$0 = 0;
                anonymousClass1.label = 2;
                if (recommenderBuildItineraryCache2.clear(anonymousClass1) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            return null;
        } catch (Exception e) {
            this.crashHelper.recordHandledException(e);
            return null;
        }
    }

    private final boolean isItineraryCacheValid(String cacheTimestamp) {
        DateTimeFormatter dateTimeFormatterOfPattern = DateTimeFormatter.ofPattern(RecommenderConstants.DATE_TIME_SERVER_WITHOUT_TIMEZONE_FORMAT);
        return Duration.between(LocalDateTime.parse(cacheTimestamp, dateTimeFormatterOfPattern), LocalDateTime.parse(LocalDateTime.now().format(dateTimeFormatterOfPattern), dateTimeFormatterOfPattern)).getSeconds() < ((long) this.cacheTTLInSeconds);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // com.disney.wdpro.recommender.domain.genie_day.RecommenderGenieDayRepository
    @Nullable
    /* JADX INFO: renamed from: get-0E7RQCE, reason: not valid java name */
    public Object mo260get0E7RQCE(@NotNull RecommenderMyDayDataParams recommenderMyDayDataParams, boolean z, @NotNull Continuation<? super Result<RecommenderGenieDay>> continuation) {
        RecommenderAggregatorGenieDayRepository$get$1 recommenderAggregatorGenieDayRepository$get$1;
        if (continuation instanceof RecommenderAggregatorGenieDayRepository$get$1) {
            recommenderAggregatorGenieDayRepository$get$1 = (RecommenderAggregatorGenieDayRepository$get$1) continuation;
            int i = recommenderAggregatorGenieDayRepository$get$1.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                recommenderAggregatorGenieDayRepository$get$1.label = i - Integer.MIN_VALUE;
            } else {
                recommenderAggregatorGenieDayRepository$get$1 = new RecommenderAggregatorGenieDayRepository$get$1(this, continuation);
            }
        } else {
            recommenderAggregatorGenieDayRepository$get$1 = new RecommenderAggregatorGenieDayRepository$get$1(this, continuation);
        }
        Object objG = recommenderAggregatorGenieDayRepository$get$1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = recommenderAggregatorGenieDayRepository$get$1.label;
        try {
            if (i2 == 0) {
                ResultKt.throwOnFailure(objG);
                Result.Companion companion = Result.Companion;
                CoroutineContext coroutineContext = this.ioContext;
                RecommenderAggregatorGenieDayRepository$get$2$1 recommenderAggregatorGenieDayRepository$get$2$1 = new RecommenderAggregatorGenieDayRepository$get$2$1(z, this, recommenderMyDayDataParams, null);
                recommenderAggregatorGenieDayRepository$get$1.L$0 = SpillingKt.nullOutSpilledVariable(recommenderMyDayDataParams);
                recommenderAggregatorGenieDayRepository$get$1.Z$0 = z;
                recommenderAggregatorGenieDayRepository$get$1.I$0 = 0;
                recommenderAggregatorGenieDayRepository$get$1.label = 1;
                objG = i.g(coroutineContext, recommenderAggregatorGenieDayRepository$get$2$1, recommenderAggregatorGenieDayRepository$get$1);
                if (objG == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i2 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(objG);
            }
            return Result.constructor-impl((RecommenderGenieDay) objG);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            return Result.constructor-impl(ResultKt.createFailure(th));
        }
    }
}
