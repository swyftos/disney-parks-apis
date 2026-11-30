package com.disney.wdpro.ma.das.domain.repositories.facility;

import com.disney.wdpro.commons.x;
import com.disney.wdpro.facility.model.Facility;
import com.disney.wdpro.facility.model.FacilityFacet;
import com.disney.wdpro.facility.model.Schedule;
import com.disney.wdpro.itinerary_cache.analytics.ItineraryCacheAnalyticsUtils;
import com.disney.wdpro.itinerary_cache.analytics.new_relic.ItineraryCacheNewRelicUtils;
import com.disney.wdpro.ma.support.core.extensions.StringExtensionsKt;
import com.disney.wdpro.ma.support.core.result.Result;
import java.time.Instant;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.concurrent.CancellationException;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import kotlinx.coroutines.g1;
import kotlinx.coroutines.i;
import kotlinx.coroutines.l0;
import kotlinx.coroutines.p0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import yn.c0;
import yn.l;

/* JADX INFO: loaded from: dlr-dex\classes4.dex */
@Metadata(d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u0001B!\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ'\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u000e0\n*\b\u0012\u0004\u0012\u00020\u000b0\n2\u0006\u0010\r\u001a\u00020\fH\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u0013\u0010\u0013\u001a\u00020\u0012*\u00020\u0011H\u0002¢\u0006\u0004\b\u0013\u0010\u0014J0\u0010\u001b\u001a\u0012\u0012\u0004\u0012\u00020\u00190\u0018j\b\u0012\u0004\u0012\u00020\u0019`\u001a2\u0006\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0017\u001a\u00020\u0015H\u0096@¢\u0006\u0004\b\u001b\u0010\u001cR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u001dR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u001eR\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\u001f¨\u0006 "}, d2 = {"Lcom/disney/wdpro/ma/das/domain/repositories/facility/DasFacilityDetailRepositoryImpl;", "Lcom/disney/wdpro/ma/das/domain/repositories/facility/DasFacilityDetailRepository;", "Lyn/l;", "facilityRepository", "Lyn/c0;", "schedulesRepository", "Lcom/disney/wdpro/commons/x;", "time", "<init>", "(Lyn/l;Lyn/c0;Lcom/disney/wdpro/commons/x;)V", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "Lcom/disney/wdpro/facility/model/Schedule;", "Lcom/disney/wdpro/facility/model/Schedule$ScheduleType;", "type", "Lcom/disney/wdpro/ma/das/domain/repositories/facility/DasScheduleWindow;", "toWindows", "(Ljava/util/List;Lcom/disney/wdpro/facility/model/Schedule$ScheduleType;)Ljava/util/List;", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "Ljava/time/LocalDateTime;", "toParkLocalDateTime", "(J)Ljava/time/LocalDateTime;", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, ItineraryCacheNewRelicUtils.ATTRIBUTE_FACILITY_ID, "facilityType", "Lcom/disney/wdpro/ma/support/core/result/Result;", "Lcom/disney/wdpro/ma/das/domain/repositories/facility/DasFacilityDetail;", "Lcom/disney/wdpro/ma/support/core/result/MAResult;", "getFacilityDetail", "(Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lyn/l;", "Lyn/c0;", "Lcom/disney/wdpro/commons/x;", "ma-das-domain_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nDasFacilityDetailRepository.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DasFacilityDetailRepository.kt\ncom/disney/wdpro/ma/das/domain/repositories/facility/DasFacilityDetailRepositoryImpl\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,94:1\n774#2:95\n865#2,2:96\n1563#2:98\n1634#2,3:99\n*S KotlinDebug\n*F\n+ 1 DasFacilityDetailRepository.kt\ncom/disney/wdpro/ma/das/domain/repositories/facility/DasFacilityDetailRepositoryImpl\n*L\n83#1:95\n83#1:96,2\n84#1:98\n84#1:99,3\n*E\n"})
public final class DasFacilityDetailRepositoryImpl implements DasFacilityDetailRepository {

    @NotNull
    private final l facilityRepository;

    @NotNull
    private final c0 schedulesRepository;

    @NotNull
    private final x time;

    /* JADX INFO: renamed from: com.disney.wdpro.ma.das.domain.repositories.facility.DasFacilityDetailRepositoryImpl$getFacilityDetail$1, reason: invalid class name */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    @DebugMetadata(c = "com.disney.wdpro.ma.das.domain.repositories.facility.DasFacilityDetailRepositoryImpl", f = "DasFacilityDetailRepository.kt", i = {0, 0}, l = {44}, m = "getFacilityDetail", n = {ItineraryCacheNewRelicUtils.ATTRIBUTE_FACILITY_ID, "facilityType"}, s = {"L$0", "L$1"}, v = 1)
    static final class AnonymousClass1 extends ContinuationImpl {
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
            return DasFacilityDetailRepositoryImpl.this.getFacilityDetail(null, null, this);
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.ma.das.domain.repositories.facility.DasFacilityDetailRepositoryImpl$getFacilityDetail$2, reason: invalid class name */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lkotlinx/coroutines/p0;", "Lcom/disney/wdpro/ma/support/core/result/Result;", "Lcom/disney/wdpro/ma/das/domain/repositories/facility/DasFacilityDetail;", "<anonymous>", "(Lkotlinx/coroutines/p0;)Lcom/disney/wdpro/ma/support/core/result/Result;"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.wdpro.ma.das.domain.repositories.facility.DasFacilityDetailRepositoryImpl$getFacilityDetail$2", f = "DasFacilityDetailRepository.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    @SourceDebugExtension({"SMAP\nDasFacilityDetailRepository.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DasFacilityDetailRepository.kt\ncom/disney/wdpro/ma/das/domain/repositories/facility/DasFacilityDetailRepositoryImpl$getFacilityDetail$2\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 Maps.kt\nkotlin/collections/MapsKt__MapsKt\n+ 4 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,94:1\n1#2:95\n463#3:96\n413#3:97\n1252#4,2:98\n1563#4:100\n1634#4,3:101\n1255#4:104\n*S KotlinDebug\n*F\n+ 1 DasFacilityDetailRepository.kt\ncom/disney/wdpro/ma/das/domain/repositories/facility/DasFacilityDetailRepositoryImpl$getFacilityDetail$2\n*L\n65#1:96\n65#1:97\n65#1:98,2\n66#1:100\n66#1:101,3\n65#1:104\n*E\n"})
    static final class AnonymousClass2 extends SuspendLambda implements Function2<p0, Continuation<? super Result<? extends DasFacilityDetail>>, Object> {
        final /* synthetic */ String $facilityId;
        final /* synthetic */ String $facilityType;
        int label;
        final /* synthetic */ DasFacilityDetailRepositoryImpl this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass2(String str, String str2, DasFacilityDetailRepositoryImpl dasFacilityDetailRepositoryImpl, Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
            this.$facilityId = str;
            this.$facilityType = str2;
            this.this$0 = dasFacilityDetailRepositoryImpl;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass2(this.$facilityId, this.$facilityType, this.this$0, continuation);
        }

        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            String strAppendIfNotPresent = StringExtensionsKt.appendIfNotPresent(this.$facilityId, HkdlDasFacilityLookup.ENTITY_TYPE_KEY + this.$facilityType);
            Facility facilityFindWithId = this.this$0.facilityRepository.findWithId(strAppendIfNotPresent);
            if (facilityFindWithId == null) {
                return new Result.Failure(new NoSuchElementException("Facility not found for id=" + strAppendIfNotPresent));
            }
            Map mapK = this.this$0.facilityRepository.k(strAppendIfNotPresent);
            List listG = this.this$0.schedulesRepository.g(strAppendIfNotPresent);
            String str = this.$facilityId;
            DasFacilityDetailRepositoryImpl dasFacilityDetailRepositoryImpl = this.this$0;
            if (listG.isEmpty()) {
                listG = !Intrinsics.areEqual(str, strAppendIfNotPresent) ? dasFacilityDetailRepositoryImpl.schedulesRepository.g(str) : CollectionsKt.emptyList();
            }
            List list = listG;
            String strStrip = DasSummaryStripper.INSTANCE.strip(facilityFindWithId.getDescription());
            String ancestorLand = facilityFindWithId.getAncestorLand();
            String str2 = (ancestorLand == null || StringsKt.isBlank(ancestorLand)) ? null : ancestorLand;
            Intrinsics.checkNotNull(mapK);
            LinkedHashMap linkedHashMap = new LinkedHashMap(MapsKt.mapCapacity(mapK.size()));
            for (Map.Entry entry : mapK.entrySet()) {
                Object key = entry.getKey();
                List list2 = (List) entry.getValue();
                Intrinsics.checkNotNull(list2);
                List<FacilityFacet> list3 = list2;
                ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list3, 10));
                for (FacilityFacet facilityFacet : list3) {
                    String facetId = facilityFacet.getFacetId();
                    Intrinsics.checkNotNullExpressionValue(facetId, "getFacetId(...)");
                    String value = facilityFacet.getValue();
                    Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
                    arrayList.add(new DasFacilityFacet(facetId, value));
                }
                linkedHashMap.put(key, arrayList);
            }
            DasFacilityDetailRepositoryImpl dasFacilityDetailRepositoryImpl2 = this.this$0;
            Intrinsics.checkNotNull(list);
            return new Result.Success(new DasFacilityDetail(strStrip, str2, linkedHashMap, dasFacilityDetailRepositoryImpl2.toWindows(list, Schedule.ScheduleType.OPERATING), this.this$0.toWindows(list, Schedule.ScheduleType.PERFORMANCE_TIME)));
        }

        public final Object invoke(p0 p0Var, Continuation<? super Result<DasFacilityDetail>> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    @Inject
    public DasFacilityDetailRepositoryImpl(@NotNull l lVar, @NotNull c0 c0Var, @NotNull x xVar) {
        Intrinsics.checkNotNullParameter(lVar, "facilityRepository");
        Intrinsics.checkNotNullParameter(c0Var, "schedulesRepository");
        Intrinsics.checkNotNullParameter(xVar, "time");
        this.facilityRepository = lVar;
        this.schedulesRepository = c0Var;
        this.time = xVar;
    }

    /* JADX WARN: Type inference failed for: r0v5, types: [java.lang.Object, java.time.LocalDateTime] */
    private final LocalDateTime toParkLocalDateTime(long j) {
        ?? localDateTime = Instant.ofEpochMilli(j).atZone(this.time.F().toZoneId()).toLocalDateTime();
        Intrinsics.checkNotNullExpressionValue((Object) localDateTime, "toLocalDateTime(...)");
        return localDateTime;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final List<DasScheduleWindow> toWindows(List<Schedule> list, Schedule.ScheduleType scheduleType) {
        ArrayList<Schedule> arrayList = new ArrayList();
        for (Object obj : list) {
            if (((Schedule) obj).getType() == scheduleType) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(arrayList, 10));
        for (Schedule schedule : arrayList) {
            arrayList2.add(new DasScheduleWindow(toParkLocalDateTime(schedule.getStartDate()), toParkLocalDateTime(schedule.getEndDate())));
        }
        return arrayList2;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // com.disney.wdpro.ma.das.domain.repositories.facility.DasFacilityDetailRepository
    @Nullable
    public Object getFacilityDetail(@NotNull String str, @NotNull String str2, @NotNull Continuation<? super Result<DasFacilityDetail>> continuation) {
        AnonymousClass1 anonymousClass1;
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
        Object objG = anonymousClass1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = anonymousClass1.label;
        try {
            if (i2 == 0) {
                ResultKt.throwOnFailure(objG);
                l0 l0VarB = g1.b();
                AnonymousClass2 anonymousClass2 = new AnonymousClass2(str, str2, this, null);
                anonymousClass1.L$0 = SpillingKt.nullOutSpilledVariable(str);
                anonymousClass1.L$1 = SpillingKt.nullOutSpilledVariable(str2);
                anonymousClass1.label = 1;
                objG = i.g(l0VarB, anonymousClass2, anonymousClass1);
                if (objG == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i2 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(objG);
            }
            return (Result) objG;
        } catch (CancellationException e) {
            throw e;
        } catch (Exception e2) {
            return new Result.Failure(e2);
        }
    }
}
