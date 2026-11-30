package com.disney.wdpro.recommender.domain.genie_day;

import com.disney.wdpro.recommender.core.RecommenderConstants;
import com.disney.wdpro.recommender.core.extensions.BookingServicesItineraryItemExtensionsKt;
import com.disney.wdpro.recommender.core.extensions.RecommenderItineraryItemExtensionsKt;
import com.disney.wdpro.recommender.core.manager.RecommenderItinerarySource;
import com.disney.wdpro.recommender.domain.genie_day.cache.RecommenderBuildItineraryCache;
import com.disney.wdpro.recommender.domain.genie_day.mapper.RecommenderItineraryResponseToRecommenderGenieDayMapper;
import com.disney.wdpro.recommender.services.model.PriorityOrderConstantsGenieCards;
import com.disney.wdpro.recommender.services.model.V1ItineraryResponse;
import com.disney.wdpro.recommender.services.model.V3Itinerary;
import com.disney.wdpro.recommender.ui.itinerary.temp.RecommenderTempItineraryResponsePublisher;
import com.disney.wdpro.service.model.itinerary.ItineraryItem;
import com.disney.wdpro.service.model.line_entitlement.LineEntitlementItem;
import java.util.List;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.i;
import kotlinx.coroutines.p0;
import kotlinx.coroutines.r0;
import kotlinx.coroutines.w0;

/* JADX INFO: loaded from: dlr-dex\classes23.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "Lcom/disney/wdpro/recommender/domain/genie_day/RecommenderGenieDay;", "<anonymous>", "(Lkotlinx/coroutines/p0;)Lcom/disney/wdpro/recommender/domain/genie_day/RecommenderGenieDay;"}, k = 3, mv = {2, 2, 0})
@DebugMetadata(c = "com.disney.wdpro.recommender.domain.genie_day.RecommenderAggregatorGenieDayRepository$get$2$1", f = "RecommenderGenieDayRepository.kt", i = {0, 1, 1, 1, 1, 2, 2, 2, 2, 2, 2, 3, 3, 3, 3, 3, 4, 4, 4, 4, 4, 4, 5, 5, 5, 5, 5, 5, 5, 5, 6, 6, 6}, l = {PriorityOrderConstantsGenieCards.NON_STANDARD_ADR_AGSR_MULTIPLE_EXP_ORDER_LEVEL, 97, PriorityOrderConstantsGenieCards.NON_STANDARD_MULTIPLE_DAY_SINGLE_EXP_ORDER_LEVEL, 112, 121, 131, 138}, m = "invokeSuspend", n = {"$this$withContext", "$this$withContext", "cachedGenieDay", "getItineraryDeferred", "existingItineraryItemsDeferred", "$this$withContext", "cachedGenieDay", "getItineraryDeferred", "existingItineraryItemsDeferred", "genieVasResponse", "$i$a$-also-RecommenderAggregatorGenieDayRepository$get$2$1$getItineraryResponse$1", "$this$withContext", "cachedGenieDay", "getItineraryDeferred", "existingItineraryItemsDeferred", "getItineraryResponse", "$this$withContext", "cachedGenieDay", "getItineraryDeferred", "existingItineraryItemsDeferred", "getItineraryResponse", "existingItineraryItemsResponse", "$this$withContext", "cachedGenieDay", "getItineraryDeferred", "existingItineraryItemsDeferred", "getItineraryResponse", "existingItineraryItemsResponse", "mappedGenieDay", "$i$a$-also-RecommenderAggregatorGenieDayRepository$get$2$1$3", "$this$withContext", "cachedGenieDay", "error"}, s = {"L$0", "L$0", "L$1", "L$2", "L$3", "L$0", "L$1", "L$2", "L$3", "L$6", "I$0", "L$0", "L$1", "L$2", "L$3", "L$4", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$7", "I$0", "L$0", "L$1", "L$2"}, v = 1)
final class RecommenderAggregatorGenieDayRepository$get$2$1 extends SuspendLambda implements Function2<p0, Continuation<? super RecommenderGenieDay>, Object> {
    final /* synthetic */ RecommenderMyDayDataParams $params;
    final /* synthetic */ boolean $useCache;
    int I$0;
    private /* synthetic */ Object L$0;
    Object L$1;
    Object L$2;
    Object L$3;
    Object L$4;
    Object L$5;
    Object L$6;
    Object L$7;
    int label;
    final /* synthetic */ RecommenderAggregatorGenieDayRepository this$0;

    /* JADX INFO: renamed from: com.disney.wdpro.recommender.domain.genie_day.RecommenderAggregatorGenieDayRepository$get$2$1$2, reason: invalid class name */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "Lcom/disney/wdpro/recommender/ui/itinerary/temp/RecommenderTempItineraryResponsePublisher$RecommenderTempItineraryResponseEvent;", "<anonymous>", "(Lkotlinx/coroutines/p0;)Lcom/disney/wdpro/recommender/ui/itinerary/temp/RecommenderTempItineraryResponsePublisher$RecommenderTempItineraryResponseEvent;"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.wdpro.recommender.domain.genie_day.RecommenderAggregatorGenieDayRepository$get$2$1$2", f = "RecommenderGenieDayRepository.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class AnonymousClass2 extends SuspendLambda implements Function2<p0, Continuation<? super RecommenderTempItineraryResponsePublisher.RecommenderTempItineraryResponseEvent>, Object> {
        final /* synthetic */ List<ItineraryItem> $existingItineraryItemsResponse;
        final /* synthetic */ V1ItineraryResponse $getItineraryResponse;
        int label;
        final /* synthetic */ RecommenderAggregatorGenieDayRepository this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass2(RecommenderAggregatorGenieDayRepository recommenderAggregatorGenieDayRepository, V1ItineraryResponse v1ItineraryResponse, List<? extends ItineraryItem> list, Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
            this.this$0 = recommenderAggregatorGenieDayRepository;
            this.$getItineraryResponse = v1ItineraryResponse;
            this.$existingItineraryItemsResponse = list;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass2(this.this$0, this.$getItineraryResponse, this.$existingItineraryItemsResponse, continuation);
        }

        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            return this.this$0.responsePublisher.publishItineraryResponse(this.$getItineraryResponse, this.$existingItineraryItemsResponse);
        }

        public final Object invoke(p0 p0Var, Continuation<? super RecommenderTempItineraryResponsePublisher.RecommenderTempItineraryResponseEvent> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    RecommenderAggregatorGenieDayRepository$get$2$1(boolean z, RecommenderAggregatorGenieDayRepository recommenderAggregatorGenieDayRepository, RecommenderMyDayDataParams recommenderMyDayDataParams, Continuation<? super RecommenderAggregatorGenieDayRepository$get$2$1> continuation) {
        super(2, continuation);
        this.$useCache = z;
        this.this$0 = recommenderAggregatorGenieDayRepository;
        this.$params = recommenderMyDayDataParams;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invokeSuspend$lambda$0(RecommenderAggregatorGenieDayRepository recommenderAggregatorGenieDayRepository, com.disney.wdpro.recommender.services.model.ItineraryItem itineraryItem) {
        recommenderAggregatorGenieDayRepository.flexItemsLogger.logMalformedFlexItem(RecommenderItinerarySource.SHARED_PREFS, itineraryItem);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invokeSuspend$lambda$1$0(RecommenderAggregatorGenieDayRepository recommenderAggregatorGenieDayRepository, com.disney.wdpro.recommender.services.model.ItineraryItem itineraryItem) {
        recommenderAggregatorGenieDayRepository.flexItemsLogger.logMalformedFlexItem(RecommenderItinerarySource.ITINERARY_CACHE, itineraryItem);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invokeSuspend$lambda$2$0(RecommenderAggregatorGenieDayRepository recommenderAggregatorGenieDayRepository, LineEntitlementItem lineEntitlementItem) {
        recommenderAggregatorGenieDayRepository.flexItemsLogger.logMalformedFlexItem(RecommenderItinerarySource.ITINERARY_CACHE, lineEntitlementItem);
        return Unit.INSTANCE;
    }

    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        RecommenderAggregatorGenieDayRepository$get$2$1 recommenderAggregatorGenieDayRepository$get$2$1 = new RecommenderAggregatorGenieDayRepository$get$2$1(this.$useCache, this.this$0, this.$params, continuation);
        recommenderAggregatorGenieDayRepository$get$2$1.L$0 = obj;
        return recommenderAggregatorGenieDayRepository$get$2$1;
    }

    /* JADX WARN: Code duplicated, block: B:110:0x0118 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:45:0x00fc  */
    /* JADX WARN: Code duplicated, block: B:48:0x0101  */
    /* JADX WARN: Code duplicated, block: B:57:0x0159  */
    /* JADX WARN: Code duplicated, block: B:60:0x0170 A[Catch: all -> 0x0049, TryCatch #3 {all -> 0x0049, blocks: (B:8:0x0044, B:88:0x02c9, B:72:0x01dc, B:74:0x01e2, B:76:0x01e8, B:77:0x01f0, B:58:0x015c, B:60:0x0170, B:63:0x0180), top: B:106:0x0010 }] */
    /* JADX WARN: Code duplicated, block: B:61:0x017d  */
    /* JADX WARN: Code duplicated, block: B:63:0x0180 A[Catch: all -> 0x0049, TRY_LEAVE, TryCatch #3 {all -> 0x0049, blocks: (B:8:0x0044, B:88:0x02c9, B:72:0x01dc, B:74:0x01e2, B:76:0x01e8, B:77:0x01f0, B:58:0x015c, B:60:0x0170, B:63:0x0180), top: B:106:0x0010 }] */
    /* JADX WARN: Code duplicated, block: B:66:0x01a7  */
    /* JADX WARN: Code duplicated, block: B:69:0x01b2 A[Catch: all -> 0x00a9, TRY_LEAVE, TryCatch #2 {all -> 0x00a9, blocks: (B:23:0x00a2, B:67:0x01ad, B:69:0x01b2), top: B:104:0x00a2 }] */
    /* JADX WARN: Code duplicated, block: B:71:0x01d6  */
    /* JADX WARN: Code duplicated, block: B:72:0x01dc A[Catch: all -> 0x0049, PHI: r0 r3 r4 r5 r6 r7
  0x01dc: PHI (r0v23 com.disney.wdpro.recommender.domain.genie_day.RecommenderAggregatorGenieDayRepository) = 
  (r0v17 com.disney.wdpro.recommender.domain.genie_day.RecommenderAggregatorGenieDayRepository)
  (r0v31 com.disney.wdpro.recommender.domain.genie_day.RecommenderAggregatorGenieDayRepository)
 binds: [B:62:0x017e, B:71:0x01d6] A[DONT_GENERATE, DONT_INLINE]
  0x01dc: PHI (r3v22 com.disney.wdpro.recommender.domain.genie_day.RecommenderGenieDay) = 
  (r3v15 com.disney.wdpro.recommender.domain.genie_day.RecommenderGenieDay)
  (r3v25 com.disney.wdpro.recommender.domain.genie_day.RecommenderGenieDay)
 binds: [B:62:0x017e, B:71:0x01d6] A[DONT_GENERATE, DONT_INLINE]
  0x01dc: PHI (r4v17 java.lang.Object) = (r4v13 java.lang.Object), (r4v20 java.lang.Object) binds: [B:62:0x017e, B:71:0x01d6] A[DONT_GENERATE, DONT_INLINE]
  0x01dc: PHI (r5v6 kotlinx.coroutines.w0) = (r5v4 kotlinx.coroutines.w0), (r5v8 kotlinx.coroutines.w0) binds: [B:62:0x017e, B:71:0x01d6] A[DONT_GENERATE, DONT_INLINE]
  0x01dc: PHI (r6v6 kotlinx.coroutines.w0) = (r6v4 kotlinx.coroutines.w0), (r6v7 kotlinx.coroutines.w0) binds: [B:62:0x017e, B:71:0x01d6] A[DONT_GENERATE, DONT_INLINE]
  0x01dc: PHI (r7v7 com.disney.wdpro.recommender.services.model.V1ItineraryResponse) = 
  (r7v4 com.disney.wdpro.recommender.services.model.V1ItineraryResponse)
  (r7v11 com.disney.wdpro.recommender.services.model.V1ItineraryResponse)
 binds: [B:62:0x017e, B:71:0x01d6] A[DONT_GENERATE, DONT_INLINE], TRY_ENTER, TryCatch #3 {all -> 0x0049, blocks: (B:8:0x0044, B:88:0x02c9, B:72:0x01dc, B:74:0x01e2, B:76:0x01e8, B:77:0x01f0, B:58:0x015c, B:60:0x0170, B:63:0x0180), top: B:106:0x0010 }] */
    /* JADX WARN: Code duplicated, block: B:74:0x01e2 A[Catch: all -> 0x0049, TryCatch #3 {all -> 0x0049, blocks: (B:8:0x0044, B:88:0x02c9, B:72:0x01dc, B:74:0x01e2, B:76:0x01e8, B:77:0x01f0, B:58:0x015c, B:60:0x0170, B:63:0x0180), top: B:106:0x0010 }] */
    /* JADX WARN: Code duplicated, block: B:80:0x021b  */
    /* JADX WARN: Code duplicated, block: B:83:0x026b  */
    /* JADX WARN: Code duplicated, block: B:84:0x026d A[Catch: all -> 0x0088, PHI: r0 r3 r4 r5 r6
  0x026d: PHI (r0v43 java.util.List) = (r0v38 java.util.List), (r0v50 java.util.List) binds: [B:82:0x0269, B:14:0x0063] A[DONT_GENERATE, DONT_INLINE]
  0x026d: PHI (r3v33 com.disney.wdpro.recommender.services.model.V1ItineraryResponse) = 
  (r3v28 com.disney.wdpro.recommender.services.model.V1ItineraryResponse)
  (r3v37 com.disney.wdpro.recommender.services.model.V1ItineraryResponse)
 binds: [B:82:0x0269, B:14:0x0063] A[DONT_GENERATE, DONT_INLINE]
  0x026d: PHI (r4v26 kotlinx.coroutines.w0) = (r4v22 kotlinx.coroutines.w0), (r4v29 kotlinx.coroutines.w0) binds: [B:82:0x0269, B:14:0x0063] A[DONT_GENERATE, DONT_INLINE]
  0x026d: PHI (r5v15 com.disney.wdpro.recommender.domain.genie_day.RecommenderGenieDay) = 
  (r5v11 com.disney.wdpro.recommender.domain.genie_day.RecommenderGenieDay)
  (r5v18 com.disney.wdpro.recommender.domain.genie_day.RecommenderGenieDay)
 binds: [B:82:0x0269, B:14:0x0063] A[DONT_GENERATE, DONT_INLINE]
  0x026d: PHI (r6v12 kotlinx.coroutines.w0) = (r6v10 kotlinx.coroutines.w0), (r6v16 kotlinx.coroutines.w0) binds: [B:82:0x0269, B:14:0x0063] A[DONT_GENERATE, DONT_INLINE], TRY_LEAVE, TryCatch #1 {all -> 0x0088, blocks: (B:84:0x026d, B:18:0x007e, B:81:0x0221), top: B:102:0x007e }] */
    /* JADX WARN: Code duplicated, block: B:87:0x02c7  */
    /* JADX WARN: Code restructure failed: missing block: B:36:0x00de, code lost:
    
        if (r0 == r8) goto L94;
     */
    /* JADX WARN: Code restructure failed: missing block: B:93:0x02ef, code lost:
    
        if (r1 == r8) goto L94;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) throws Throwable {
        RecommenderGenieDay recommenderGenieDay;
        Object cacheIfValid;
        Object cacheIfValid2;
        RecommenderGenieDay recommenderGenieDay2;
        w0 w0VarB;
        w0 w0VarB2;
        Object objAwait;
        w0 w0Var;
        w0 w0Var2;
        RecommenderGenieDay recommenderGenieDay3;
        RecommenderItinerary itinerary;
        List<com.disney.wdpro.recommender.services.model.ItineraryItem> items;
        RecommenderItinerary itinerary2;
        Object obj2;
        final RecommenderAggregatorGenieDayRepository recommenderAggregatorGenieDayRepository;
        V1ItineraryResponse v1ItineraryResponse;
        V3Itinerary itinerary3;
        boolean zAreEqual;
        Object cacheIfValid3;
        RecommenderAggregatorGenieDayRepository recommenderAggregatorGenieDayRepository2;
        V1ItineraryResponse v1ItineraryResponse2;
        RecommenderGenieDay recommenderGenieDay4;
        V3Itinerary itinerary4;
        V1ItineraryResponse v1ItineraryResponse3;
        Object objAwait2;
        RecommenderGenieDay recommenderGenieDay5;
        V1ItineraryResponse v1ItineraryResponse4;
        w0 w0Var3;
        List items2;
        RecommenderGenieDay recommenderGenieDay6;
        List list;
        CoroutineContext coroutineContext;
        AnonymousClass2 anonymousClass2;
        Object map;
        RecommenderGenieDay recommenderGenieDay7;
        RecommenderBuildItineraryCache recommenderBuildItineraryCache;
        String swid;
        String itineraryDate;
        Object obj3;
        p0 p0Var = (p0) this.L$0;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        try {
            switch (this.label) {
                case 0:
                    ResultKt.throwOnFailure(obj);
                    if (this.$useCache) {
                        RecommenderAggregatorGenieDayRepository recommenderAggregatorGenieDayRepository3 = this.this$0;
                        this.L$0 = p0Var;
                        this.label = 1;
                        cacheIfValid2 = recommenderAggregatorGenieDayRepository3.getCacheIfValid(this);
                        break;
                    } else {
                        recommenderGenieDay2 = null;
                        if (recommenderGenieDay2 != null) {
                            itinerary = recommenderGenieDay2.getItinerary();
                            if (itinerary != null && (items = itinerary.getItems()) != null) {
                                final RecommenderAggregatorGenieDayRepository recommenderAggregatorGenieDayRepository4 = this.this$0;
                                RecommenderItineraryItemExtensionsKt.onEachLogNullFlexEntitlementIds(items, new Function1() { // from class: com.disney.wdpro.recommender.domain.genie_day.a
                                    public final Object invoke(Object obj4) {
                                        return RecommenderAggregatorGenieDayRepository$get$2$1.invokeSuspend$lambda$0(recommenderAggregatorGenieDayRepository4, (com.disney.wdpro.recommender.services.model.ItineraryItem) obj4);
                                    }
                                });
                            }
                            return recommenderGenieDay2;
                        }
                        try {
                            w0VarB = i.b(p0Var, (CoroutineContext) null, (r0) null, new RecommenderAggregatorGenieDayRepository$get$2$1$getItineraryDeferred$1(this.this$0, this.$params, null), 3, (Object) null);
                            w0VarB2 = i.b(p0Var, (CoroutineContext) null, (r0) null, new RecommenderAggregatorGenieDayRepository$get$2$1$existingItineraryItemsDeferred$1(this.this$0, this.$useCache, null), 3, (Object) null);
                            this.L$0 = SpillingKt.nullOutSpilledVariable(p0Var);
                            this.L$1 = SpillingKt.nullOutSpilledVariable(recommenderGenieDay2);
                            this.L$2 = SpillingKt.nullOutSpilledVariable(w0VarB);
                            this.L$3 = w0VarB2;
                            this.label = 2;
                            objAwait = w0VarB.await(this);
                            if (objAwait != coroutine_suspended) {
                                w0Var = w0VarB;
                                w0Var2 = w0VarB2;
                                recommenderGenieDay3 = recommenderGenieDay2;
                                obj2 = ((Result) objAwait).unbox-impl();
                                ResultKt.throwOnFailure(obj2);
                                recommenderAggregatorGenieDayRepository = this.this$0;
                                v1ItineraryResponse = (V1ItineraryResponse) obj2;
                                itinerary3 = v1ItineraryResponse.getItinerary();
                                if (itinerary3 != null) {
                                    zAreEqual = Intrinsics.areEqual(itinerary3.getFailureToLoadItinerary(), Boxing.boxBoolean(true));
                                } else {
                                    zAreEqual = false;
                                }
                                if (zAreEqual) {
                                    this.L$0 = SpillingKt.nullOutSpilledVariable(p0Var);
                                    this.L$1 = SpillingKt.nullOutSpilledVariable(recommenderGenieDay3);
                                    this.L$2 = SpillingKt.nullOutSpilledVariable(w0Var);
                                    this.L$3 = w0Var2;
                                    this.L$4 = obj2;
                                    this.L$5 = recommenderAggregatorGenieDayRepository;
                                    this.L$6 = v1ItineraryResponse;
                                    this.I$0 = 0;
                                    this.label = 3;
                                    cacheIfValid3 = recommenderAggregatorGenieDayRepository.getCacheIfValid(this);
                                    if (cacheIfValid3 != coroutine_suspended) {
                                        RecommenderGenieDay recommenderGenieDay8 = recommenderGenieDay3;
                                        recommenderAggregatorGenieDayRepository2 = recommenderAggregatorGenieDayRepository;
                                        v1ItineraryResponse2 = v1ItineraryResponse;
                                        recommenderGenieDay4 = recommenderGenieDay8;
                                        recommenderGenieDay6 = (RecommenderGenieDay) cacheIfValid3;
                                        if (recommenderGenieDay6 != null) {
                                            return recommenderGenieDay6.copy((30719 & 1) != 0 ? recommenderGenieDay6.itinerary : null, (30719 & 2) != 0 ? recommenderGenieDay6.geniePlusReminder : null, (30719 & 4) != 0 ? recommenderGenieDay6.onboardedPartyData : null, (30719 & 8) != 0 ? recommenderGenieDay6.dynamicData : null, (30719 & 16) != 0 ? recommenderGenieDay6.recommendedActivities : null, (30719 & 32) != 0 ? recommenderGenieDay6.bundleBanners : null, (30719 & 64) != 0 ? recommenderGenieDay6.premierPassBanners : null, (30719 & 128) != 0 ? recommenderGenieDay6.itineraryAlerts : null, (30719 & 256) != 0 ? recommenderGenieDay6.multivariateData : null, (30719 & 512) != 0 ? recommenderGenieDay6.geniePlusData : null, (30719 & RecommenderConstants.ITINERARY_SUMMARY_PARK_VIEW_TYPE) != 0 ? recommenderGenieDay6.existingItineraryItems : null, (30719 & 2048) != 0 ? recommenderGenieDay6.vasCallFailed : true, (30719 & 4096) != 0 ? recommenderGenieDay6.guests : null, (30719 & 8192) != 0 ? recommenderGenieDay6.bookingFlow : null, (30719 & 16384) != 0 ? recommenderGenieDay6.isParkHopEligible : false);
                                        }
                                        RecommenderGenieDay recommenderGenieDay9 = recommenderGenieDay4;
                                        v1ItineraryResponse = v1ItineraryResponse2;
                                        recommenderAggregatorGenieDayRepository = recommenderAggregatorGenieDayRepository2;
                                        recommenderGenieDay3 = recommenderGenieDay9;
                                        itinerary4 = v1ItineraryResponse.getItinerary();
                                        if (itinerary4 != null && (items2 = itinerary4.getItems()) != null) {
                                            RecommenderItineraryItemExtensionsKt.onEachLogNullFlexEntitlementIds(items2, new Function1() { // from class: com.disney.wdpro.recommender.domain.genie_day.b
                                                public final Object invoke(Object obj4) {
                                                    return RecommenderAggregatorGenieDayRepository$get$2$1.invokeSuspend$lambda$1$0(recommenderAggregatorGenieDayRepository, (com.disney.wdpro.recommender.services.model.ItineraryItem) obj4);
                                                }
                                            });
                                        }
                                        v1ItineraryResponse3 = (V1ItineraryResponse) obj2;
                                        this.L$0 = SpillingKt.nullOutSpilledVariable(p0Var);
                                        this.L$1 = SpillingKt.nullOutSpilledVariable(recommenderGenieDay3);
                                        this.L$2 = SpillingKt.nullOutSpilledVariable(w0Var);
                                        this.L$3 = SpillingKt.nullOutSpilledVariable(w0Var2);
                                        this.L$4 = v1ItineraryResponse3;
                                        this.L$5 = null;
                                        this.L$6 = null;
                                        this.label = 4;
                                        objAwait2 = w0Var2.await(this);
                                        if (objAwait2 != coroutine_suspended) {
                                            w0 w0Var4 = w0Var2;
                                            recommenderGenieDay5 = recommenderGenieDay3;
                                            v1ItineraryResponse4 = v1ItineraryResponse3;
                                            w0Var3 = w0Var4;
                                            Object obj4 = ((Result) objAwait2).unbox-impl();
                                            ResultKt.throwOnFailure(obj4);
                                            final RecommenderAggregatorGenieDayRepository recommenderAggregatorGenieDayRepository5 = this.this$0;
                                            BookingServicesItineraryItemExtensionsKt.onEachLogNullFlexEntitlementIds((List) obj4, new Function1() { // from class: com.disney.wdpro.recommender.domain.genie_day.c
                                                public final Object invoke(Object obj5) {
                                                    return RecommenderAggregatorGenieDayRepository$get$2$1.invokeSuspend$lambda$2$0(recommenderAggregatorGenieDayRepository5, (LineEntitlementItem) obj5);
                                                }
                                            });
                                            list = (List) obj4;
                                            coroutineContext = this.this$0.mainContext;
                                            anonymousClass2 = new AnonymousClass2(this.this$0, v1ItineraryResponse4, list, null);
                                            this.L$0 = SpillingKt.nullOutSpilledVariable(p0Var);
                                            this.L$1 = SpillingKt.nullOutSpilledVariable(recommenderGenieDay5);
                                            this.L$2 = SpillingKt.nullOutSpilledVariable(w0Var);
                                            this.L$3 = SpillingKt.nullOutSpilledVariable(w0Var3);
                                            this.L$4 = v1ItineraryResponse4;
                                            this.L$5 = list;
                                            this.label = 5;
                                            if (i.g(coroutineContext, anonymousClass2, this) == coroutine_suspended) {
                                                map = this.this$0.mapper.map(new RecommenderItineraryResponseToRecommenderGenieDayMapper.GenieDayInput(v1ItineraryResponse4, list));
                                                RecommenderAggregatorGenieDayRepository recommenderAggregatorGenieDayRepository6 = this.this$0;
                                                RecommenderMyDayDataParams recommenderMyDayDataParams = this.$params;
                                                recommenderGenieDay7 = (RecommenderGenieDay) map;
                                                recommenderBuildItineraryCache = recommenderAggregatorGenieDayRepository6.genieDayCache;
                                                swid = recommenderMyDayDataParams.getSwid();
                                                itineraryDate = recommenderMyDayDataParams.getItineraryDate();
                                                this.L$0 = SpillingKt.nullOutSpilledVariable(p0Var);
                                                this.L$1 = SpillingKt.nullOutSpilledVariable(recommenderGenieDay5);
                                                this.L$2 = SpillingKt.nullOutSpilledVariable(w0Var);
                                                this.L$3 = SpillingKt.nullOutSpilledVariable(w0Var3);
                                                this.L$4 = SpillingKt.nullOutSpilledVariable(v1ItineraryResponse4);
                                                this.L$5 = SpillingKt.nullOutSpilledVariable(list);
                                                this.L$6 = map;
                                                this.L$7 = SpillingKt.nullOutSpilledVariable(recommenderGenieDay7);
                                                this.I$0 = 0;
                                                this.label = 6;
                                                if (recommenderBuildItineraryCache.save(swid, itineraryDate, recommenderGenieDay7, this) != coroutine_suspended) {
                                                    recommenderGenieDay = recommenderGenieDay5;
                                                    obj3 = map;
                                                    return (RecommenderGenieDay) obj3;
                                                }
                                            }
                                        }
                                    }
                                } else {
                                    itinerary4 = v1ItineraryResponse.getItinerary();
                                    if (itinerary4 != null) {
                                        RecommenderItineraryItemExtensionsKt.onEachLogNullFlexEntitlementIds(items2, new Function1() { // from class: com.disney.wdpro.recommender.domain.genie_day.b
                                            public final Object invoke(Object obj5) {
                                                return RecommenderAggregatorGenieDayRepository$get$2$1.invokeSuspend$lambda$1$0(recommenderAggregatorGenieDayRepository, (com.disney.wdpro.recommender.services.model.ItineraryItem) obj5);
                                            }
                                        });
                                    }
                                    v1ItineraryResponse3 = (V1ItineraryResponse) obj2;
                                    this.L$0 = SpillingKt.nullOutSpilledVariable(p0Var);
                                    this.L$1 = SpillingKt.nullOutSpilledVariable(recommenderGenieDay3);
                                    this.L$2 = SpillingKt.nullOutSpilledVariable(w0Var);
                                    this.L$3 = SpillingKt.nullOutSpilledVariable(w0Var2);
                                    this.L$4 = v1ItineraryResponse3;
                                    this.L$5 = null;
                                    this.L$6 = null;
                                    this.label = 4;
                                    objAwait2 = w0Var2.await(this);
                                    if (objAwait2 != coroutine_suspended) {
                                        w0 w0Var5 = w0Var2;
                                        recommenderGenieDay5 = recommenderGenieDay3;
                                        v1ItineraryResponse4 = v1ItineraryResponse3;
                                        w0Var3 = w0Var5;
                                        Object obj5 = ((Result) objAwait2).unbox-impl();
                                        ResultKt.throwOnFailure(obj5);
                                        final RecommenderAggregatorGenieDayRepository recommenderAggregatorGenieDayRepository7 = this.this$0;
                                        BookingServicesItineraryItemExtensionsKt.onEachLogNullFlexEntitlementIds((List) obj5, new Function1() { // from class: com.disney.wdpro.recommender.domain.genie_day.c
                                            public final Object invoke(Object obj6) {
                                                return RecommenderAggregatorGenieDayRepository$get$2$1.invokeSuspend$lambda$2$0(recommenderAggregatorGenieDayRepository7, (LineEntitlementItem) obj6);
                                            }
                                        });
                                        list = (List) obj5;
                                        coroutineContext = this.this$0.mainContext;
                                        anonymousClass2 = new AnonymousClass2(this.this$0, v1ItineraryResponse4, list, null);
                                        this.L$0 = SpillingKt.nullOutSpilledVariable(p0Var);
                                        this.L$1 = SpillingKt.nullOutSpilledVariable(recommenderGenieDay5);
                                        this.L$2 = SpillingKt.nullOutSpilledVariable(w0Var);
                                        this.L$3 = SpillingKt.nullOutSpilledVariable(w0Var3);
                                        this.L$4 = v1ItineraryResponse4;
                                        this.L$5 = list;
                                        this.label = 5;
                                        if (i.g(coroutineContext, anonymousClass2, this) == coroutine_suspended) {
                                            map = this.this$0.mapper.map(new RecommenderItineraryResponseToRecommenderGenieDayMapper.GenieDayInput(v1ItineraryResponse4, list));
                                            RecommenderAggregatorGenieDayRepository recommenderAggregatorGenieDayRepository8 = this.this$0;
                                            RecommenderMyDayDataParams recommenderMyDayDataParams2 = this.$params;
                                            recommenderGenieDay7 = (RecommenderGenieDay) map;
                                            recommenderBuildItineraryCache = recommenderAggregatorGenieDayRepository8.genieDayCache;
                                            swid = recommenderMyDayDataParams2.getSwid();
                                            itineraryDate = recommenderMyDayDataParams2.getItineraryDate();
                                            this.L$0 = SpillingKt.nullOutSpilledVariable(p0Var);
                                            this.L$1 = SpillingKt.nullOutSpilledVariable(recommenderGenieDay5);
                                            this.L$2 = SpillingKt.nullOutSpilledVariable(w0Var);
                                            this.L$3 = SpillingKt.nullOutSpilledVariable(w0Var3);
                                            this.L$4 = SpillingKt.nullOutSpilledVariable(v1ItineraryResponse4);
                                            this.L$5 = SpillingKt.nullOutSpilledVariable(list);
                                            this.L$6 = map;
                                            this.L$7 = SpillingKt.nullOutSpilledVariable(recommenderGenieDay7);
                                            this.I$0 = 0;
                                            this.label = 6;
                                            if (recommenderBuildItineraryCache.save(swid, itineraryDate, recommenderGenieDay7, this) != coroutine_suspended) {
                                                recommenderGenieDay = recommenderGenieDay5;
                                                obj3 = map;
                                                return (RecommenderGenieDay) obj3;
                                            }
                                        }
                                    }
                                }
                            }
                        } catch (Throwable th) {
                            th = th;
                            recommenderGenieDay = recommenderGenieDay2;
                            RecommenderAggregatorGenieDayRepository recommenderAggregatorGenieDayRepository9 = this.this$0;
                            this.L$0 = SpillingKt.nullOutSpilledVariable(p0Var);
                            this.L$1 = SpillingKt.nullOutSpilledVariable(recommenderGenieDay);
                            this.L$2 = th;
                            this.L$3 = null;
                            this.L$4 = null;
                            this.L$5 = null;
                            this.L$6 = null;
                            this.L$7 = null;
                            this.label = 7;
                            cacheIfValid = recommenderAggregatorGenieDayRepository9.getCacheIfValid(this);
                            break;
                        }
                    }
                    return coroutine_suspended;
                case 1:
                    ResultKt.throwOnFailure(obj);
                    cacheIfValid2 = obj;
                    RecommenderGenieDay recommenderGenieDay10 = (RecommenderGenieDay) cacheIfValid2;
                    if ((recommenderGenieDay10 == null || (itinerary2 = recommenderGenieDay10.getItinerary()) == null) ? false : Intrinsics.areEqual(itinerary2.getFailureToLoadItinerary(), Boxing.boxBoolean(true))) {
                        recommenderGenieDay2 = null;
                    } else {
                        recommenderGenieDay2 = recommenderGenieDay10;
                    }
                    if (recommenderGenieDay2 != null) {
                        itinerary = recommenderGenieDay2.getItinerary();
                        if (itinerary != null) {
                            final RecommenderAggregatorGenieDayRepository recommenderAggregatorGenieDayRepository10 = this.this$0;
                            RecommenderItineraryItemExtensionsKt.onEachLogNullFlexEntitlementIds(items, new Function1() { // from class: com.disney.wdpro.recommender.domain.genie_day.a
                                public final Object invoke(Object obj6) {
                                    return RecommenderAggregatorGenieDayRepository$get$2$1.invokeSuspend$lambda$0(recommenderAggregatorGenieDayRepository10, (com.disney.wdpro.recommender.services.model.ItineraryItem) obj6);
                                }
                            });
                        }
                        return recommenderGenieDay2;
                    }
                    w0VarB = i.b(p0Var, (CoroutineContext) null, (r0) null, new RecommenderAggregatorGenieDayRepository$get$2$1$getItineraryDeferred$1(this.this$0, this.$params, null), 3, (Object) null);
                    w0VarB2 = i.b(p0Var, (CoroutineContext) null, (r0) null, new RecommenderAggregatorGenieDayRepository$get$2$1$existingItineraryItemsDeferred$1(this.this$0, this.$useCache, null), 3, (Object) null);
                    this.L$0 = SpillingKt.nullOutSpilledVariable(p0Var);
                    this.L$1 = SpillingKt.nullOutSpilledVariable(recommenderGenieDay2);
                    this.L$2 = SpillingKt.nullOutSpilledVariable(w0VarB);
                    this.L$3 = w0VarB2;
                    this.label = 2;
                    objAwait = w0VarB.await(this);
                    if (objAwait != coroutine_suspended) {
                        w0Var = w0VarB;
                        w0Var2 = w0VarB2;
                        recommenderGenieDay3 = recommenderGenieDay2;
                        obj2 = ((Result) objAwait).unbox-impl();
                        ResultKt.throwOnFailure(obj2);
                        recommenderAggregatorGenieDayRepository = this.this$0;
                        v1ItineraryResponse = (V1ItineraryResponse) obj2;
                        itinerary3 = v1ItineraryResponse.getItinerary();
                        if (itinerary3 != null) {
                            zAreEqual = Intrinsics.areEqual(itinerary3.getFailureToLoadItinerary(), Boxing.boxBoolean(true));
                        } else {
                            zAreEqual = false;
                        }
                        if (zAreEqual) {
                            this.L$0 = SpillingKt.nullOutSpilledVariable(p0Var);
                            this.L$1 = SpillingKt.nullOutSpilledVariable(recommenderGenieDay3);
                            this.L$2 = SpillingKt.nullOutSpilledVariable(w0Var);
                            this.L$3 = w0Var2;
                            this.L$4 = obj2;
                            this.L$5 = recommenderAggregatorGenieDayRepository;
                            this.L$6 = v1ItineraryResponse;
                            this.I$0 = 0;
                            this.label = 3;
                            cacheIfValid3 = recommenderAggregatorGenieDayRepository.getCacheIfValid(this);
                            if (cacheIfValid3 != coroutine_suspended) {
                                RecommenderGenieDay recommenderGenieDay11 = recommenderGenieDay3;
                                recommenderAggregatorGenieDayRepository2 = recommenderAggregatorGenieDayRepository;
                                v1ItineraryResponse2 = v1ItineraryResponse;
                                recommenderGenieDay4 = recommenderGenieDay11;
                                recommenderGenieDay6 = (RecommenderGenieDay) cacheIfValid3;
                                if (recommenderGenieDay6 != null) {
                                    return recommenderGenieDay6.copy((30719 & 1) != 0 ? recommenderGenieDay6.itinerary : null, (30719 & 2) != 0 ? recommenderGenieDay6.geniePlusReminder : null, (30719 & 4) != 0 ? recommenderGenieDay6.onboardedPartyData : null, (30719 & 8) != 0 ? recommenderGenieDay6.dynamicData : null, (30719 & 16) != 0 ? recommenderGenieDay6.recommendedActivities : null, (30719 & 32) != 0 ? recommenderGenieDay6.bundleBanners : null, (30719 & 64) != 0 ? recommenderGenieDay6.premierPassBanners : null, (30719 & 128) != 0 ? recommenderGenieDay6.itineraryAlerts : null, (30719 & 256) != 0 ? recommenderGenieDay6.multivariateData : null, (30719 & 512) != 0 ? recommenderGenieDay6.geniePlusData : null, (30719 & RecommenderConstants.ITINERARY_SUMMARY_PARK_VIEW_TYPE) != 0 ? recommenderGenieDay6.existingItineraryItems : null, (30719 & 2048) != 0 ? recommenderGenieDay6.vasCallFailed : true, (30719 & 4096) != 0 ? recommenderGenieDay6.guests : null, (30719 & 8192) != 0 ? recommenderGenieDay6.bookingFlow : null, (30719 & 16384) != 0 ? recommenderGenieDay6.isParkHopEligible : false);
                                }
                                RecommenderGenieDay recommenderGenieDay12 = recommenderGenieDay4;
                                v1ItineraryResponse = v1ItineraryResponse2;
                                recommenderAggregatorGenieDayRepository = recommenderAggregatorGenieDayRepository2;
                                recommenderGenieDay3 = recommenderGenieDay12;
                                itinerary4 = v1ItineraryResponse.getItinerary();
                                if (itinerary4 != null) {
                                    RecommenderItineraryItemExtensionsKt.onEachLogNullFlexEntitlementIds(items2, new Function1() { // from class: com.disney.wdpro.recommender.domain.genie_day.b
                                        public final Object invoke(Object obj6) {
                                            return RecommenderAggregatorGenieDayRepository$get$2$1.invokeSuspend$lambda$1$0(recommenderAggregatorGenieDayRepository, (com.disney.wdpro.recommender.services.model.ItineraryItem) obj6);
                                        }
                                    });
                                }
                                v1ItineraryResponse3 = (V1ItineraryResponse) obj2;
                                this.L$0 = SpillingKt.nullOutSpilledVariable(p0Var);
                                this.L$1 = SpillingKt.nullOutSpilledVariable(recommenderGenieDay3);
                                this.L$2 = SpillingKt.nullOutSpilledVariable(w0Var);
                                this.L$3 = SpillingKt.nullOutSpilledVariable(w0Var2);
                                this.L$4 = v1ItineraryResponse3;
                                this.L$5 = null;
                                this.L$6 = null;
                                this.label = 4;
                                objAwait2 = w0Var2.await(this);
                                if (objAwait2 != coroutine_suspended) {
                                    w0 w0Var6 = w0Var2;
                                    recommenderGenieDay5 = recommenderGenieDay3;
                                    v1ItineraryResponse4 = v1ItineraryResponse3;
                                    w0Var3 = w0Var6;
                                    Object obj6 = ((Result) objAwait2).unbox-impl();
                                    ResultKt.throwOnFailure(obj6);
                                    final RecommenderAggregatorGenieDayRepository recommenderAggregatorGenieDayRepository11 = this.this$0;
                                    BookingServicesItineraryItemExtensionsKt.onEachLogNullFlexEntitlementIds((List) obj6, new Function1() { // from class: com.disney.wdpro.recommender.domain.genie_day.c
                                        public final Object invoke(Object obj7) {
                                            return RecommenderAggregatorGenieDayRepository$get$2$1.invokeSuspend$lambda$2$0(recommenderAggregatorGenieDayRepository11, (LineEntitlementItem) obj7);
                                        }
                                    });
                                    list = (List) obj6;
                                    coroutineContext = this.this$0.mainContext;
                                    anonymousClass2 = new AnonymousClass2(this.this$0, v1ItineraryResponse4, list, null);
                                    this.L$0 = SpillingKt.nullOutSpilledVariable(p0Var);
                                    this.L$1 = SpillingKt.nullOutSpilledVariable(recommenderGenieDay5);
                                    this.L$2 = SpillingKt.nullOutSpilledVariable(w0Var);
                                    this.L$3 = SpillingKt.nullOutSpilledVariable(w0Var3);
                                    this.L$4 = v1ItineraryResponse4;
                                    this.L$5 = list;
                                    this.label = 5;
                                    if (i.g(coroutineContext, anonymousClass2, this) == coroutine_suspended) {
                                        map = this.this$0.mapper.map(new RecommenderItineraryResponseToRecommenderGenieDayMapper.GenieDayInput(v1ItineraryResponse4, list));
                                        RecommenderAggregatorGenieDayRepository recommenderAggregatorGenieDayRepository12 = this.this$0;
                                        RecommenderMyDayDataParams recommenderMyDayDataParams3 = this.$params;
                                        recommenderGenieDay7 = (RecommenderGenieDay) map;
                                        recommenderBuildItineraryCache = recommenderAggregatorGenieDayRepository12.genieDayCache;
                                        swid = recommenderMyDayDataParams3.getSwid();
                                        itineraryDate = recommenderMyDayDataParams3.getItineraryDate();
                                        this.L$0 = SpillingKt.nullOutSpilledVariable(p0Var);
                                        this.L$1 = SpillingKt.nullOutSpilledVariable(recommenderGenieDay5);
                                        this.L$2 = SpillingKt.nullOutSpilledVariable(w0Var);
                                        this.L$3 = SpillingKt.nullOutSpilledVariable(w0Var3);
                                        this.L$4 = SpillingKt.nullOutSpilledVariable(v1ItineraryResponse4);
                                        this.L$5 = SpillingKt.nullOutSpilledVariable(list);
                                        this.L$6 = map;
                                        this.L$7 = SpillingKt.nullOutSpilledVariable(recommenderGenieDay7);
                                        this.I$0 = 0;
                                        this.label = 6;
                                        if (recommenderBuildItineraryCache.save(swid, itineraryDate, recommenderGenieDay7, this) != coroutine_suspended) {
                                            recommenderGenieDay = recommenderGenieDay5;
                                            obj3 = map;
                                            return (RecommenderGenieDay) obj3;
                                        }
                                    }
                                }
                            }
                        } else {
                            itinerary4 = v1ItineraryResponse.getItinerary();
                            if (itinerary4 != null) {
                                RecommenderItineraryItemExtensionsKt.onEachLogNullFlexEntitlementIds(items2, new Function1() { // from class: com.disney.wdpro.recommender.domain.genie_day.b
                                    public final Object invoke(Object obj7) {
                                        return RecommenderAggregatorGenieDayRepository$get$2$1.invokeSuspend$lambda$1$0(recommenderAggregatorGenieDayRepository, (com.disney.wdpro.recommender.services.model.ItineraryItem) obj7);
                                    }
                                });
                            }
                            v1ItineraryResponse3 = (V1ItineraryResponse) obj2;
                            this.L$0 = SpillingKt.nullOutSpilledVariable(p0Var);
                            this.L$1 = SpillingKt.nullOutSpilledVariable(recommenderGenieDay3);
                            this.L$2 = SpillingKt.nullOutSpilledVariable(w0Var);
                            this.L$3 = SpillingKt.nullOutSpilledVariable(w0Var2);
                            this.L$4 = v1ItineraryResponse3;
                            this.L$5 = null;
                            this.L$6 = null;
                            this.label = 4;
                            objAwait2 = w0Var2.await(this);
                            if (objAwait2 != coroutine_suspended) {
                                w0 w0Var7 = w0Var2;
                                recommenderGenieDay5 = recommenderGenieDay3;
                                v1ItineraryResponse4 = v1ItineraryResponse3;
                                w0Var3 = w0Var7;
                                Object obj7 = ((Result) objAwait2).unbox-impl();
                                ResultKt.throwOnFailure(obj7);
                                final RecommenderAggregatorGenieDayRepository recommenderAggregatorGenieDayRepository13 = this.this$0;
                                BookingServicesItineraryItemExtensionsKt.onEachLogNullFlexEntitlementIds((List) obj7, new Function1() { // from class: com.disney.wdpro.recommender.domain.genie_day.c
                                    public final Object invoke(Object obj8) {
                                        return RecommenderAggregatorGenieDayRepository$get$2$1.invokeSuspend$lambda$2$0(recommenderAggregatorGenieDayRepository13, (LineEntitlementItem) obj8);
                                    }
                                });
                                list = (List) obj7;
                                coroutineContext = this.this$0.mainContext;
                                anonymousClass2 = new AnonymousClass2(this.this$0, v1ItineraryResponse4, list, null);
                                this.L$0 = SpillingKt.nullOutSpilledVariable(p0Var);
                                this.L$1 = SpillingKt.nullOutSpilledVariable(recommenderGenieDay5);
                                this.L$2 = SpillingKt.nullOutSpilledVariable(w0Var);
                                this.L$3 = SpillingKt.nullOutSpilledVariable(w0Var3);
                                this.L$4 = v1ItineraryResponse4;
                                this.L$5 = list;
                                this.label = 5;
                                if (i.g(coroutineContext, anonymousClass2, this) == coroutine_suspended) {
                                    map = this.this$0.mapper.map(new RecommenderItineraryResponseToRecommenderGenieDayMapper.GenieDayInput(v1ItineraryResponse4, list));
                                    RecommenderAggregatorGenieDayRepository recommenderAggregatorGenieDayRepository14 = this.this$0;
                                    RecommenderMyDayDataParams recommenderMyDayDataParams4 = this.$params;
                                    recommenderGenieDay7 = (RecommenderGenieDay) map;
                                    recommenderBuildItineraryCache = recommenderAggregatorGenieDayRepository14.genieDayCache;
                                    swid = recommenderMyDayDataParams4.getSwid();
                                    itineraryDate = recommenderMyDayDataParams4.getItineraryDate();
                                    this.L$0 = SpillingKt.nullOutSpilledVariable(p0Var);
                                    this.L$1 = SpillingKt.nullOutSpilledVariable(recommenderGenieDay5);
                                    this.L$2 = SpillingKt.nullOutSpilledVariable(w0Var);
                                    this.L$3 = SpillingKt.nullOutSpilledVariable(w0Var3);
                                    this.L$4 = SpillingKt.nullOutSpilledVariable(v1ItineraryResponse4);
                                    this.L$5 = SpillingKt.nullOutSpilledVariable(list);
                                    this.L$6 = map;
                                    this.L$7 = SpillingKt.nullOutSpilledVariable(recommenderGenieDay7);
                                    this.I$0 = 0;
                                    this.label = 6;
                                    if (recommenderBuildItineraryCache.save(swid, itineraryDate, recommenderGenieDay7, this) != coroutine_suspended) {
                                        recommenderGenieDay = recommenderGenieDay5;
                                        obj3 = map;
                                        return (RecommenderGenieDay) obj3;
                                    }
                                }
                            }
                        }
                    }
                    return coroutine_suspended;
                case 2:
                    w0 w0Var8 = (w0) this.L$3;
                    w0 w0Var9 = (w0) this.L$2;
                    RecommenderGenieDay recommenderGenieDay13 = (RecommenderGenieDay) this.L$1;
                    try {
                        ResultKt.throwOnFailure(obj);
                        w0Var2 = w0Var8;
                        w0Var = w0Var9;
                        recommenderGenieDay3 = recommenderGenieDay13;
                        objAwait = obj;
                        obj2 = ((Result) objAwait).unbox-impl();
                        ResultKt.throwOnFailure(obj2);
                        recommenderAggregatorGenieDayRepository = this.this$0;
                        v1ItineraryResponse = (V1ItineraryResponse) obj2;
                        itinerary3 = v1ItineraryResponse.getItinerary();
                        if (itinerary3 != null) {
                            zAreEqual = Intrinsics.areEqual(itinerary3.getFailureToLoadItinerary(), Boxing.boxBoolean(true));
                        } else {
                            zAreEqual = false;
                        }
                        if (zAreEqual) {
                            this.L$0 = SpillingKt.nullOutSpilledVariable(p0Var);
                            this.L$1 = SpillingKt.nullOutSpilledVariable(recommenderGenieDay3);
                            this.L$2 = SpillingKt.nullOutSpilledVariable(w0Var);
                            this.L$3 = w0Var2;
                            this.L$4 = obj2;
                            this.L$5 = recommenderAggregatorGenieDayRepository;
                            this.L$6 = v1ItineraryResponse;
                            this.I$0 = 0;
                            this.label = 3;
                            cacheIfValid3 = recommenderAggregatorGenieDayRepository.getCacheIfValid(this);
                            if (cacheIfValid3 != coroutine_suspended) {
                                RecommenderGenieDay recommenderGenieDay14 = recommenderGenieDay3;
                                recommenderAggregatorGenieDayRepository2 = recommenderAggregatorGenieDayRepository;
                                v1ItineraryResponse2 = v1ItineraryResponse;
                                recommenderGenieDay4 = recommenderGenieDay14;
                                recommenderGenieDay6 = (RecommenderGenieDay) cacheIfValid3;
                                if (recommenderGenieDay6 != null) {
                                    return recommenderGenieDay6.copy((30719 & 1) != 0 ? recommenderGenieDay6.itinerary : null, (30719 & 2) != 0 ? recommenderGenieDay6.geniePlusReminder : null, (30719 & 4) != 0 ? recommenderGenieDay6.onboardedPartyData : null, (30719 & 8) != 0 ? recommenderGenieDay6.dynamicData : null, (30719 & 16) != 0 ? recommenderGenieDay6.recommendedActivities : null, (30719 & 32) != 0 ? recommenderGenieDay6.bundleBanners : null, (30719 & 64) != 0 ? recommenderGenieDay6.premierPassBanners : null, (30719 & 128) != 0 ? recommenderGenieDay6.itineraryAlerts : null, (30719 & 256) != 0 ? recommenderGenieDay6.multivariateData : null, (30719 & 512) != 0 ? recommenderGenieDay6.geniePlusData : null, (30719 & RecommenderConstants.ITINERARY_SUMMARY_PARK_VIEW_TYPE) != 0 ? recommenderGenieDay6.existingItineraryItems : null, (30719 & 2048) != 0 ? recommenderGenieDay6.vasCallFailed : true, (30719 & 4096) != 0 ? recommenderGenieDay6.guests : null, (30719 & 8192) != 0 ? recommenderGenieDay6.bookingFlow : null, (30719 & 16384) != 0 ? recommenderGenieDay6.isParkHopEligible : false);
                                }
                                RecommenderGenieDay recommenderGenieDay15 = recommenderGenieDay4;
                                v1ItineraryResponse = v1ItineraryResponse2;
                                recommenderAggregatorGenieDayRepository = recommenderAggregatorGenieDayRepository2;
                                recommenderGenieDay3 = recommenderGenieDay15;
                                itinerary4 = v1ItineraryResponse.getItinerary();
                                if (itinerary4 != null) {
                                    RecommenderItineraryItemExtensionsKt.onEachLogNullFlexEntitlementIds(items2, new Function1() { // from class: com.disney.wdpro.recommender.domain.genie_day.b
                                        public final Object invoke(Object obj8) {
                                            return RecommenderAggregatorGenieDayRepository$get$2$1.invokeSuspend$lambda$1$0(recommenderAggregatorGenieDayRepository, (com.disney.wdpro.recommender.services.model.ItineraryItem) obj8);
                                        }
                                    });
                                }
                                v1ItineraryResponse3 = (V1ItineraryResponse) obj2;
                                this.L$0 = SpillingKt.nullOutSpilledVariable(p0Var);
                                this.L$1 = SpillingKt.nullOutSpilledVariable(recommenderGenieDay3);
                                this.L$2 = SpillingKt.nullOutSpilledVariable(w0Var);
                                this.L$3 = SpillingKt.nullOutSpilledVariable(w0Var2);
                                this.L$4 = v1ItineraryResponse3;
                                this.L$5 = null;
                                this.L$6 = null;
                                this.label = 4;
                                objAwait2 = w0Var2.await(this);
                                if (objAwait2 != coroutine_suspended) {
                                    w0 w0Var10 = w0Var2;
                                    recommenderGenieDay5 = recommenderGenieDay3;
                                    v1ItineraryResponse4 = v1ItineraryResponse3;
                                    w0Var3 = w0Var10;
                                    Object obj8 = ((Result) objAwait2).unbox-impl();
                                    ResultKt.throwOnFailure(obj8);
                                    final RecommenderAggregatorGenieDayRepository recommenderAggregatorGenieDayRepository15 = this.this$0;
                                    BookingServicesItineraryItemExtensionsKt.onEachLogNullFlexEntitlementIds((List) obj8, new Function1() { // from class: com.disney.wdpro.recommender.domain.genie_day.c
                                        public final Object invoke(Object obj9) {
                                            return RecommenderAggregatorGenieDayRepository$get$2$1.invokeSuspend$lambda$2$0(recommenderAggregatorGenieDayRepository15, (LineEntitlementItem) obj9);
                                        }
                                    });
                                    list = (List) obj8;
                                    coroutineContext = this.this$0.mainContext;
                                    anonymousClass2 = new AnonymousClass2(this.this$0, v1ItineraryResponse4, list, null);
                                    this.L$0 = SpillingKt.nullOutSpilledVariable(p0Var);
                                    this.L$1 = SpillingKt.nullOutSpilledVariable(recommenderGenieDay5);
                                    this.L$2 = SpillingKt.nullOutSpilledVariable(w0Var);
                                    this.L$3 = SpillingKt.nullOutSpilledVariable(w0Var3);
                                    this.L$4 = v1ItineraryResponse4;
                                    this.L$5 = list;
                                    this.label = 5;
                                    if (i.g(coroutineContext, anonymousClass2, this) == coroutine_suspended) {
                                        map = this.this$0.mapper.map(new RecommenderItineraryResponseToRecommenderGenieDayMapper.GenieDayInput(v1ItineraryResponse4, list));
                                        RecommenderAggregatorGenieDayRepository recommenderAggregatorGenieDayRepository16 = this.this$0;
                                        RecommenderMyDayDataParams recommenderMyDayDataParams5 = this.$params;
                                        recommenderGenieDay7 = (RecommenderGenieDay) map;
                                        recommenderBuildItineraryCache = recommenderAggregatorGenieDayRepository16.genieDayCache;
                                        swid = recommenderMyDayDataParams5.getSwid();
                                        itineraryDate = recommenderMyDayDataParams5.getItineraryDate();
                                        this.L$0 = SpillingKt.nullOutSpilledVariable(p0Var);
                                        this.L$1 = SpillingKt.nullOutSpilledVariable(recommenderGenieDay5);
                                        this.L$2 = SpillingKt.nullOutSpilledVariable(w0Var);
                                        this.L$3 = SpillingKt.nullOutSpilledVariable(w0Var3);
                                        this.L$4 = SpillingKt.nullOutSpilledVariable(v1ItineraryResponse4);
                                        this.L$5 = SpillingKt.nullOutSpilledVariable(list);
                                        this.L$6 = map;
                                        this.L$7 = SpillingKt.nullOutSpilledVariable(recommenderGenieDay7);
                                        this.I$0 = 0;
                                        this.label = 6;
                                        if (recommenderBuildItineraryCache.save(swid, itineraryDate, recommenderGenieDay7, this) != coroutine_suspended) {
                                            recommenderGenieDay = recommenderGenieDay5;
                                            obj3 = map;
                                            return (RecommenderGenieDay) obj3;
                                        }
                                    }
                                }
                            }
                        } else {
                            itinerary4 = v1ItineraryResponse.getItinerary();
                            if (itinerary4 != null) {
                                RecommenderItineraryItemExtensionsKt.onEachLogNullFlexEntitlementIds(items2, new Function1() { // from class: com.disney.wdpro.recommender.domain.genie_day.b
                                    public final Object invoke(Object obj9) {
                                        return RecommenderAggregatorGenieDayRepository$get$2$1.invokeSuspend$lambda$1$0(recommenderAggregatorGenieDayRepository, (com.disney.wdpro.recommender.services.model.ItineraryItem) obj9);
                                    }
                                });
                            }
                            v1ItineraryResponse3 = (V1ItineraryResponse) obj2;
                            this.L$0 = SpillingKt.nullOutSpilledVariable(p0Var);
                            this.L$1 = SpillingKt.nullOutSpilledVariable(recommenderGenieDay3);
                            this.L$2 = SpillingKt.nullOutSpilledVariable(w0Var);
                            this.L$3 = SpillingKt.nullOutSpilledVariable(w0Var2);
                            this.L$4 = v1ItineraryResponse3;
                            this.L$5 = null;
                            this.L$6 = null;
                            this.label = 4;
                            objAwait2 = w0Var2.await(this);
                            if (objAwait2 != coroutine_suspended) {
                                w0 w0Var11 = w0Var2;
                                recommenderGenieDay5 = recommenderGenieDay3;
                                v1ItineraryResponse4 = v1ItineraryResponse3;
                                w0Var3 = w0Var11;
                                Object obj9 = ((Result) objAwait2).unbox-impl();
                                ResultKt.throwOnFailure(obj9);
                                final RecommenderAggregatorGenieDayRepository recommenderAggregatorGenieDayRepository17 = this.this$0;
                                BookingServicesItineraryItemExtensionsKt.onEachLogNullFlexEntitlementIds((List) obj9, new Function1() { // from class: com.disney.wdpro.recommender.domain.genie_day.c
                                    public final Object invoke(Object obj10) {
                                        return RecommenderAggregatorGenieDayRepository$get$2$1.invokeSuspend$lambda$2$0(recommenderAggregatorGenieDayRepository17, (LineEntitlementItem) obj10);
                                    }
                                });
                                list = (List) obj9;
                                coroutineContext = this.this$0.mainContext;
                                anonymousClass2 = new AnonymousClass2(this.this$0, v1ItineraryResponse4, list, null);
                                this.L$0 = SpillingKt.nullOutSpilledVariable(p0Var);
                                this.L$1 = SpillingKt.nullOutSpilledVariable(recommenderGenieDay5);
                                this.L$2 = SpillingKt.nullOutSpilledVariable(w0Var);
                                this.L$3 = SpillingKt.nullOutSpilledVariable(w0Var3);
                                this.L$4 = v1ItineraryResponse4;
                                this.L$5 = list;
                                this.label = 5;
                                if (i.g(coroutineContext, anonymousClass2, this) == coroutine_suspended) {
                                    map = this.this$0.mapper.map(new RecommenderItineraryResponseToRecommenderGenieDayMapper.GenieDayInput(v1ItineraryResponse4, list));
                                    RecommenderAggregatorGenieDayRepository recommenderAggregatorGenieDayRepository18 = this.this$0;
                                    RecommenderMyDayDataParams recommenderMyDayDataParams6 = this.$params;
                                    recommenderGenieDay7 = (RecommenderGenieDay) map;
                                    recommenderBuildItineraryCache = recommenderAggregatorGenieDayRepository18.genieDayCache;
                                    swid = recommenderMyDayDataParams6.getSwid();
                                    itineraryDate = recommenderMyDayDataParams6.getItineraryDate();
                                    this.L$0 = SpillingKt.nullOutSpilledVariable(p0Var);
                                    this.L$1 = SpillingKt.nullOutSpilledVariable(recommenderGenieDay5);
                                    this.L$2 = SpillingKt.nullOutSpilledVariable(w0Var);
                                    this.L$3 = SpillingKt.nullOutSpilledVariable(w0Var3);
                                    this.L$4 = SpillingKt.nullOutSpilledVariable(v1ItineraryResponse4);
                                    this.L$5 = SpillingKt.nullOutSpilledVariable(list);
                                    this.L$6 = map;
                                    this.L$7 = SpillingKt.nullOutSpilledVariable(recommenderGenieDay7);
                                    this.I$0 = 0;
                                    this.label = 6;
                                    if (recommenderBuildItineraryCache.save(swid, itineraryDate, recommenderGenieDay7, this) != coroutine_suspended) {
                                        recommenderGenieDay = recommenderGenieDay5;
                                        obj3 = map;
                                        return (RecommenderGenieDay) obj3;
                                    }
                                }
                            }
                        }
                    } catch (Throwable th2) {
                        th = th2;
                        recommenderGenieDay = recommenderGenieDay13;
                        RecommenderAggregatorGenieDayRepository recommenderAggregatorGenieDayRepository19 = this.this$0;
                        this.L$0 = SpillingKt.nullOutSpilledVariable(p0Var);
                        this.L$1 = SpillingKt.nullOutSpilledVariable(recommenderGenieDay);
                        this.L$2 = th;
                        this.L$3 = null;
                        this.L$4 = null;
                        this.L$5 = null;
                        this.L$6 = null;
                        this.L$7 = null;
                        this.label = 7;
                        cacheIfValid = recommenderAggregatorGenieDayRepository19.getCacheIfValid(this);
                        break;
                    }
                    return coroutine_suspended;
                case 3:
                    v1ItineraryResponse2 = (V1ItineraryResponse) this.L$6;
                    recommenderAggregatorGenieDayRepository2 = (RecommenderAggregatorGenieDayRepository) this.L$5;
                    obj2 = this.L$4;
                    w0Var2 = (w0) this.L$3;
                    w0Var = (w0) this.L$2;
                    recommenderGenieDay4 = (RecommenderGenieDay) this.L$1;
                    try {
                        ResultKt.throwOnFailure(obj);
                        cacheIfValid3 = obj;
                        recommenderGenieDay6 = (RecommenderGenieDay) cacheIfValid3;
                        if (recommenderGenieDay6 != null) {
                            return recommenderGenieDay6.copy((30719 & 1) != 0 ? recommenderGenieDay6.itinerary : null, (30719 & 2) != 0 ? recommenderGenieDay6.geniePlusReminder : null, (30719 & 4) != 0 ? recommenderGenieDay6.onboardedPartyData : null, (30719 & 8) != 0 ? recommenderGenieDay6.dynamicData : null, (30719 & 16) != 0 ? recommenderGenieDay6.recommendedActivities : null, (30719 & 32) != 0 ? recommenderGenieDay6.bundleBanners : null, (30719 & 64) != 0 ? recommenderGenieDay6.premierPassBanners : null, (30719 & 128) != 0 ? recommenderGenieDay6.itineraryAlerts : null, (30719 & 256) != 0 ? recommenderGenieDay6.multivariateData : null, (30719 & 512) != 0 ? recommenderGenieDay6.geniePlusData : null, (30719 & RecommenderConstants.ITINERARY_SUMMARY_PARK_VIEW_TYPE) != 0 ? recommenderGenieDay6.existingItineraryItems : null, (30719 & 2048) != 0 ? recommenderGenieDay6.vasCallFailed : true, (30719 & 4096) != 0 ? recommenderGenieDay6.guests : null, (30719 & 8192) != 0 ? recommenderGenieDay6.bookingFlow : null, (30719 & 16384) != 0 ? recommenderGenieDay6.isParkHopEligible : false);
                        }
                        RecommenderGenieDay recommenderGenieDay16 = recommenderGenieDay4;
                        v1ItineraryResponse = v1ItineraryResponse2;
                        recommenderAggregatorGenieDayRepository = recommenderAggregatorGenieDayRepository2;
                        recommenderGenieDay3 = recommenderGenieDay16;
                        itinerary4 = v1ItineraryResponse.getItinerary();
                        if (itinerary4 != null) {
                            RecommenderItineraryItemExtensionsKt.onEachLogNullFlexEntitlementIds(items2, new Function1() { // from class: com.disney.wdpro.recommender.domain.genie_day.b
                                public final Object invoke(Object obj10) {
                                    return RecommenderAggregatorGenieDayRepository$get$2$1.invokeSuspend$lambda$1$0(recommenderAggregatorGenieDayRepository, (com.disney.wdpro.recommender.services.model.ItineraryItem) obj10);
                                }
                            });
                        }
                        v1ItineraryResponse3 = (V1ItineraryResponse) obj2;
                        this.L$0 = SpillingKt.nullOutSpilledVariable(p0Var);
                        this.L$1 = SpillingKt.nullOutSpilledVariable(recommenderGenieDay3);
                        this.L$2 = SpillingKt.nullOutSpilledVariable(w0Var);
                        this.L$3 = SpillingKt.nullOutSpilledVariable(w0Var2);
                        this.L$4 = v1ItineraryResponse3;
                        this.L$5 = null;
                        this.L$6 = null;
                        this.label = 4;
                        objAwait2 = w0Var2.await(this);
                        if (objAwait2 != coroutine_suspended) {
                            w0 w0Var12 = w0Var2;
                            recommenderGenieDay5 = recommenderGenieDay3;
                            v1ItineraryResponse4 = v1ItineraryResponse3;
                            w0Var3 = w0Var12;
                            Object obj10 = ((Result) objAwait2).unbox-impl();
                            ResultKt.throwOnFailure(obj10);
                            final RecommenderAggregatorGenieDayRepository recommenderAggregatorGenieDayRepository110 = this.this$0;
                            BookingServicesItineraryItemExtensionsKt.onEachLogNullFlexEntitlementIds((List) obj10, new Function1() { // from class: com.disney.wdpro.recommender.domain.genie_day.c
                                public final Object invoke(Object obj11) {
                                    return RecommenderAggregatorGenieDayRepository$get$2$1.invokeSuspend$lambda$2$0(recommenderAggregatorGenieDayRepository110, (LineEntitlementItem) obj11);
                                }
                            });
                            list = (List) obj10;
                            coroutineContext = this.this$0.mainContext;
                            anonymousClass2 = new AnonymousClass2(this.this$0, v1ItineraryResponse4, list, null);
                            this.L$0 = SpillingKt.nullOutSpilledVariable(p0Var);
                            this.L$1 = SpillingKt.nullOutSpilledVariable(recommenderGenieDay5);
                            this.L$2 = SpillingKt.nullOutSpilledVariable(w0Var);
                            this.L$3 = SpillingKt.nullOutSpilledVariable(w0Var3);
                            this.L$4 = v1ItineraryResponse4;
                            this.L$5 = list;
                            this.label = 5;
                            if (i.g(coroutineContext, anonymousClass2, this) == coroutine_suspended) {
                                map = this.this$0.mapper.map(new RecommenderItineraryResponseToRecommenderGenieDayMapper.GenieDayInput(v1ItineraryResponse4, list));
                                RecommenderAggregatorGenieDayRepository recommenderAggregatorGenieDayRepository111 = this.this$0;
                                RecommenderMyDayDataParams recommenderMyDayDataParams7 = this.$params;
                                recommenderGenieDay7 = (RecommenderGenieDay) map;
                                recommenderBuildItineraryCache = recommenderAggregatorGenieDayRepository111.genieDayCache;
                                swid = recommenderMyDayDataParams7.getSwid();
                                itineraryDate = recommenderMyDayDataParams7.getItineraryDate();
                                this.L$0 = SpillingKt.nullOutSpilledVariable(p0Var);
                                this.L$1 = SpillingKt.nullOutSpilledVariable(recommenderGenieDay5);
                                this.L$2 = SpillingKt.nullOutSpilledVariable(w0Var);
                                this.L$3 = SpillingKt.nullOutSpilledVariable(w0Var3);
                                this.L$4 = SpillingKt.nullOutSpilledVariable(v1ItineraryResponse4);
                                this.L$5 = SpillingKt.nullOutSpilledVariable(list);
                                this.L$6 = map;
                                this.L$7 = SpillingKt.nullOutSpilledVariable(recommenderGenieDay7);
                                this.I$0 = 0;
                                this.label = 6;
                                if (recommenderBuildItineraryCache.save(swid, itineraryDate, recommenderGenieDay7, this) != coroutine_suspended) {
                                    recommenderGenieDay = recommenderGenieDay5;
                                    obj3 = map;
                                    return (RecommenderGenieDay) obj3;
                                }
                            }
                        }
                        return coroutine_suspended;
                    } catch (Throwable th3) {
                        th = th3;
                        recommenderGenieDay = recommenderGenieDay4;
                        RecommenderAggregatorGenieDayRepository recommenderAggregatorGenieDayRepository112 = this.this$0;
                        this.L$0 = SpillingKt.nullOutSpilledVariable(p0Var);
                        this.L$1 = SpillingKt.nullOutSpilledVariable(recommenderGenieDay);
                        this.L$2 = th;
                        this.L$3 = null;
                        this.L$4 = null;
                        this.L$5 = null;
                        this.L$6 = null;
                        this.L$7 = null;
                        this.label = 7;
                        cacheIfValid = recommenderAggregatorGenieDayRepository112.getCacheIfValid(this);
                    }
                    break;
                case 4:
                    V1ItineraryResponse v1ItineraryResponse5 = (V1ItineraryResponse) this.L$4;
                    w0 w0Var13 = (w0) this.L$3;
                    w0 w0Var14 = (w0) this.L$2;
                    recommenderGenieDay5 = (RecommenderGenieDay) this.L$1;
                    try {
                        ResultKt.throwOnFailure(obj);
                        w0Var = w0Var14;
                        w0Var3 = w0Var13;
                        v1ItineraryResponse4 = v1ItineraryResponse5;
                        objAwait2 = obj;
                        Object obj11 = ((Result) objAwait2).unbox-impl();
                        ResultKt.throwOnFailure(obj11);
                        final RecommenderAggregatorGenieDayRepository recommenderAggregatorGenieDayRepository113 = this.this$0;
                        BookingServicesItineraryItemExtensionsKt.onEachLogNullFlexEntitlementIds((List) obj11, new Function1() { // from class: com.disney.wdpro.recommender.domain.genie_day.c
                            public final Object invoke(Object obj12) {
                                return RecommenderAggregatorGenieDayRepository$get$2$1.invokeSuspend$lambda$2$0(recommenderAggregatorGenieDayRepository113, (LineEntitlementItem) obj12);
                            }
                        });
                        list = (List) obj11;
                        coroutineContext = this.this$0.mainContext;
                        anonymousClass2 = new AnonymousClass2(this.this$0, v1ItineraryResponse4, list, null);
                        this.L$0 = SpillingKt.nullOutSpilledVariable(p0Var);
                        this.L$1 = SpillingKt.nullOutSpilledVariable(recommenderGenieDay5);
                        this.L$2 = SpillingKt.nullOutSpilledVariable(w0Var);
                        this.L$3 = SpillingKt.nullOutSpilledVariable(w0Var3);
                        this.L$4 = v1ItineraryResponse4;
                        this.L$5 = list;
                        this.label = 5;
                        if (i.g(coroutineContext, anonymousClass2, this) == coroutine_suspended) {
                            map = this.this$0.mapper.map(new RecommenderItineraryResponseToRecommenderGenieDayMapper.GenieDayInput(v1ItineraryResponse4, list));
                            RecommenderAggregatorGenieDayRepository recommenderAggregatorGenieDayRepository114 = this.this$0;
                            RecommenderMyDayDataParams recommenderMyDayDataParams8 = this.$params;
                            recommenderGenieDay7 = (RecommenderGenieDay) map;
                            recommenderBuildItineraryCache = recommenderAggregatorGenieDayRepository114.genieDayCache;
                            swid = recommenderMyDayDataParams8.getSwid();
                            itineraryDate = recommenderMyDayDataParams8.getItineraryDate();
                            this.L$0 = SpillingKt.nullOutSpilledVariable(p0Var);
                            this.L$1 = SpillingKt.nullOutSpilledVariable(recommenderGenieDay5);
                            this.L$2 = SpillingKt.nullOutSpilledVariable(w0Var);
                            this.L$3 = SpillingKt.nullOutSpilledVariable(w0Var3);
                            this.L$4 = SpillingKt.nullOutSpilledVariable(v1ItineraryResponse4);
                            this.L$5 = SpillingKt.nullOutSpilledVariable(list);
                            this.L$6 = map;
                            this.L$7 = SpillingKt.nullOutSpilledVariable(recommenderGenieDay7);
                            this.I$0 = 0;
                            this.label = 6;
                            if (recommenderBuildItineraryCache.save(swid, itineraryDate, recommenderGenieDay7, this) != coroutine_suspended) {
                                recommenderGenieDay = recommenderGenieDay5;
                                obj3 = map;
                                return (RecommenderGenieDay) obj3;
                            }
                        }
                    } catch (Throwable th4) {
                        th = th4;
                        recommenderGenieDay = recommenderGenieDay5;
                        RecommenderAggregatorGenieDayRepository recommenderAggregatorGenieDayRepository115 = this.this$0;
                        this.L$0 = SpillingKt.nullOutSpilledVariable(p0Var);
                        this.L$1 = SpillingKt.nullOutSpilledVariable(recommenderGenieDay);
                        this.L$2 = th;
                        this.L$3 = null;
                        this.L$4 = null;
                        this.L$5 = null;
                        this.L$6 = null;
                        this.L$7 = null;
                        this.label = 7;
                        cacheIfValid = recommenderAggregatorGenieDayRepository115.getCacheIfValid(this);
                        break;
                    }
                    return coroutine_suspended;
                case 5:
                    list = (List) this.L$5;
                    v1ItineraryResponse4 = (V1ItineraryResponse) this.L$4;
                    w0Var3 = (w0) this.L$3;
                    w0 w0Var15 = (w0) this.L$2;
                    RecommenderGenieDay recommenderGenieDay17 = (RecommenderGenieDay) this.L$1;
                    try {
                        ResultKt.throwOnFailure(obj);
                        w0Var = w0Var15;
                        recommenderGenieDay5 = recommenderGenieDay17;
                        map = this.this$0.mapper.map(new RecommenderItineraryResponseToRecommenderGenieDayMapper.GenieDayInput(v1ItineraryResponse4, list));
                        RecommenderAggregatorGenieDayRepository recommenderAggregatorGenieDayRepository116 = this.this$0;
                        RecommenderMyDayDataParams recommenderMyDayDataParams9 = this.$params;
                        recommenderGenieDay7 = (RecommenderGenieDay) map;
                        recommenderBuildItineraryCache = recommenderAggregatorGenieDayRepository116.genieDayCache;
                        swid = recommenderMyDayDataParams9.getSwid();
                        itineraryDate = recommenderMyDayDataParams9.getItineraryDate();
                        this.L$0 = SpillingKt.nullOutSpilledVariable(p0Var);
                        this.L$1 = SpillingKt.nullOutSpilledVariable(recommenderGenieDay5);
                        this.L$2 = SpillingKt.nullOutSpilledVariable(w0Var);
                        this.L$3 = SpillingKt.nullOutSpilledVariable(w0Var3);
                        this.L$4 = SpillingKt.nullOutSpilledVariable(v1ItineraryResponse4);
                        this.L$5 = SpillingKt.nullOutSpilledVariable(list);
                        this.L$6 = map;
                        this.L$7 = SpillingKt.nullOutSpilledVariable(recommenderGenieDay7);
                        this.I$0 = 0;
                        this.label = 6;
                        if (recommenderBuildItineraryCache.save(swid, itineraryDate, recommenderGenieDay7, this) != coroutine_suspended) {
                            recommenderGenieDay = recommenderGenieDay5;
                            obj3 = map;
                            return (RecommenderGenieDay) obj3;
                        }
                    } catch (Throwable th5) {
                        th = th5;
                        recommenderGenieDay = recommenderGenieDay17;
                        RecommenderAggregatorGenieDayRepository recommenderAggregatorGenieDayRepository117 = this.this$0;
                        this.L$0 = SpillingKt.nullOutSpilledVariable(p0Var);
                        this.L$1 = SpillingKt.nullOutSpilledVariable(recommenderGenieDay);
                        this.L$2 = th;
                        this.L$3 = null;
                        this.L$4 = null;
                        this.L$5 = null;
                        this.L$6 = null;
                        this.L$7 = null;
                        this.label = 7;
                        cacheIfValid = recommenderAggregatorGenieDayRepository117.getCacheIfValid(this);
                        break;
                    }
                    return coroutine_suspended;
                case 6:
                    obj3 = this.L$6;
                    recommenderGenieDay = (RecommenderGenieDay) this.L$1;
                    ResultKt.throwOnFailure(obj);
                    return (RecommenderGenieDay) obj3;
                case 7:
                    th = (Throwable) this.L$2;
                    ResultKt.throwOnFailure(obj);
                    cacheIfValid = obj;
                    RecommenderGenieDay recommenderGenieDay18 = (RecommenderGenieDay) cacheIfValid;
                    if (recommenderGenieDay18 != null) {
                        return recommenderGenieDay18.copy((30719 & 1) != 0 ? recommenderGenieDay18.itinerary : null, (30719 & 2) != 0 ? recommenderGenieDay18.geniePlusReminder : null, (30719 & 4) != 0 ? recommenderGenieDay18.onboardedPartyData : null, (30719 & 8) != 0 ? recommenderGenieDay18.dynamicData : null, (30719 & 16) != 0 ? recommenderGenieDay18.recommendedActivities : null, (30719 & 32) != 0 ? recommenderGenieDay18.bundleBanners : null, (30719 & 64) != 0 ? recommenderGenieDay18.premierPassBanners : null, (30719 & 128) != 0 ? recommenderGenieDay18.itineraryAlerts : null, (30719 & 256) != 0 ? recommenderGenieDay18.multivariateData : null, (30719 & 512) != 0 ? recommenderGenieDay18.geniePlusData : null, (30719 & RecommenderConstants.ITINERARY_SUMMARY_PARK_VIEW_TYPE) != 0 ? recommenderGenieDay18.existingItineraryItems : null, (30719 & 2048) != 0 ? recommenderGenieDay18.vasCallFailed : true, (30719 & 4096) != 0 ? recommenderGenieDay18.guests : null, (30719 & 8192) != 0 ? recommenderGenieDay18.bookingFlow : null, (30719 & 16384) != 0 ? recommenderGenieDay18.isParkHopEligible : false);
                    }
                    throw th;
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        } catch (Throwable th6) {
            th = th6;
        }
    }

    public final Object invoke(p0 p0Var, Continuation<? super RecommenderGenieDay> continuation) {
        return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
    }
}
