package com.disney.wdpro.ma.detail.domain.repositories.details.mappers;

import com.disney.wdpro.facility.model.Facility;
import com.disney.wdpro.facility.model.FacilityFacet;
import com.disney.wdpro.facility.model.Schedule;
import com.disney.wdpro.ma.support.core.extensions.StringExtensionsKt;
import com.disney.wdpro.ma.support.core.result.Result;
import com.disney.wdpro.ma.support.core.result.ResultKt;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.comparisons.ComparisonsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.sequences.SequencesKt;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import ya0.o0;
import yn.c0;
import yn.l;

/* JADX INFO: loaded from: dlr-dex\classes7.dex */
@Metadata(d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u0000 $2\u00020\u0001:\u0001$B\u0019\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J'\u0010\u000e\u001a\u0004\u0018\u00010\r2\u0006\u0010\t\u001a\u00020\b2\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\nH\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u001b\u0010\u0010\u001a\u00020\b*\u00020\u000b2\u0006\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\u0017\u0010\u0012\u001a\u0004\u0018\u00010\r2\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\u0012\u0010\u0013J)\u0010\u0017\u001a\u0014\u0012\u0004\u0012\u00020\b\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00160\n0\u00152\b\u0010\u0014\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\u0017\u0010\u0018J3\u0010\u001c\u001a\u001e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001a0\n0\u0019j\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001a0\n`\u001b2\b\u0010\u0014\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\u001c\u0010\u001dJK\u0010\u001f\u001a6\u0012\u0016\u0012\u0014\u0012\u0004\u0012\u00020\u001e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001a0\n0\u00150\u0019j\u001a\u0012\u0016\u0012\u0014\u0012\u0004\u0012\u00020\u001e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001a0\n0\u0015`\u001b2\b\u0010\u0014\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\u001f\u0010\u001dJ\u0017\u0010!\u001a\u0004\u0018\u00010\r2\u0006\u0010 \u001a\u00020\b¢\u0006\u0004\b!\u0010\u0013R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\"R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010#¨\u0006%"}, d2 = {"Lcom/disney/wdpro/ma/detail/domain/repositories/details/mappers/EntitlementFacilityHelper;", "", "Lyn/l;", "facilityRepository", "Lyn/c0;", "schedulesRepository", "<init>", "(Lyn/l;Lyn/c0;)V", "", "id", "", "Lcom/disney/wdpro/facility/model/Facility$FacilityDataType;", "facilityDataType", "Lcom/disney/wdpro/facility/model/Facility;", "exhaustiveFindWithIdForDataTypes", "(Ljava/lang/String;Ljava/util/List;)Lcom/disney/wdpro/facility/model/Facility;", "getDatabaseId", "(Lcom/disney/wdpro/facility/model/Facility$FacilityDataType;Ljava/lang/String;)Ljava/lang/String;", "exhaustiveSearchAttractionsAndEntertainmentForId", "(Ljava/lang/String;)Lcom/disney/wdpro/facility/model/Facility;", "facilityId", "", "Lcom/disney/wdpro/facility/model/FacilityFacet;", "getFacetsMapById", "(Ljava/lang/String;)Ljava/util/Map;", "Lcom/disney/wdpro/ma/support/core/result/Result;", "Lcom/disney/wdpro/facility/model/Schedule;", "Lcom/disney/wdpro/ma/support/core/result/MAResult;", "getFacilityOperatingSchedule", "(Ljava/lang/String;)Lcom/disney/wdpro/ma/support/core/result/Result;", "Lcom/disney/wdpro/facility/model/Schedule$ScheduleType;", "getGroupedFacilitySchedule", "it", "getParkFacility", "Lyn/l;", "Lyn/c0;", "DatabaseConstants", "ma-detail-domain_release"}, k = 1, mv = {2, 2, o0.UNKNOWN_PREFIX_VALUE}, xi = 48)
@SourceDebugExtension({"SMAP\nEntitlementFacilityHelper.kt\nKotlin\n*S Kotlin\n*F\n+ 1 EntitlementFacilityHelper.kt\ncom/disney/wdpro/ma/detail/domain/repositories/details/mappers/EntitlementFacilityHelper\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 Result.kt\ncom/disney/wdpro/ma/support/core/result/ResultKt\n+ 4 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 5 Maps.kt\nkotlin/collections/MapsKt__MapsKt\n*L\n1#1,109:1\n1#2:110\n138#3,4:111\n138#3,2:115\n140#3,2:144\n1491#4:117\n1516#4,3:118\n1519#4,3:128\n1252#4,2:140\n1056#4:142\n1255#4:143\n382#5,7:121\n536#5:131\n521#5,6:132\n463#5:138\n413#5:139\n*S KotlinDebug\n*F\n+ 1 EntitlementFacilityHelper.kt\ncom/disney/wdpro/ma/detail/domain/repositories/details/mappers/EntitlementFacilityHelper\n*L\n46#1:111,4\n55#1:115,2\n55#1:144,2\n57#1:117\n57#1:118,3\n57#1:128,3\n59#1:140,2\n59#1:142\n59#1:143\n57#1:121,7\n58#1:131\n58#1:132,6\n59#1:138\n59#1:139\n*E\n"})
public final class EntitlementFacilityHelper {

    @NotNull
    private static final String ENTITY_TYPE = ";entityType=%s";

    @NotNull
    private final l facilityRepository;

    @NotNull
    private final c0 schedulesRepository;

    @Inject
    public EntitlementFacilityHelper(@NotNull l lVar, @NotNull c0 c0Var) {
        Intrinsics.checkNotNullParameter(lVar, "facilityRepository");
        Intrinsics.checkNotNullParameter(c0Var, "schedulesRepository");
        this.facilityRepository = lVar;
        this.schedulesRepository = c0Var;
    }

    private final Facility exhaustiveFindWithIdForDataTypes(final String id, List<? extends Facility.FacilityDataType> facilityDataType) throws IllegalArgumentException {
        if (id.length() != 0) {
            return (Facility) SequencesKt.firstOrNull(SequencesKt.mapNotNull(CollectionsKt.asSequence(facilityDataType), new Function1() { // from class: com.disney.wdpro.ma.detail.domain.repositories.details.mappers.a
                public final Object invoke(Object obj) {
                    return EntitlementFacilityHelper.exhaustiveFindWithIdForDataTypes$lambda$0(this.a, id, (Facility.FacilityDataType) obj);
                }
            }));
        }
        throw new IllegalArgumentException("Facility ID cannot be empty");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Facility exhaustiveFindWithIdForDataTypes$lambda$0(EntitlementFacilityHelper entitlementFacilityHelper, String str, Facility.FacilityDataType facilityDataType) {
        Intrinsics.checkNotNullParameter(facilityDataType, "it");
        return entitlementFacilityHelper.facilityRepository.findWithId(entitlementFacilityHelper.getDatabaseId(facilityDataType, str));
    }

    private final String getDatabaseId(Facility.FacilityDataType facilityDataType, String str) {
        if (StringsKt.contains$default(str, ENTITY_TYPE, false, 2, (Object) null)) {
            return str;
        }
        String str2 = String.format(ENTITY_TYPE, Arrays.copyOf(new Object[]{facilityDataType.getType()}, 1));
        Intrinsics.checkNotNullExpressionValue(str2, "format(...)");
        return StringExtensionsKt.appendIfNotPresent(str, str2);
    }

    @Nullable
    public final Facility exhaustiveSearchAttractionsAndEntertainmentForId(@NotNull String id) throws IllegalArgumentException {
        Intrinsics.checkNotNullParameter(id, "id");
        return exhaustiveFindWithIdForDataTypes(id, CollectionsKt.listOf(new Facility.FacilityDataType[]{Facility.FacilityDataType.ATTRACTIONS, Facility.FacilityDataType.ENTERTAINMENT}));
    }

    @NotNull
    public final Map<String, List<FacilityFacet>> getFacetsMapById(@Nullable String facilityId) {
        Map<String, List<FacilityFacet>> mapK;
        return (facilityId == null || (mapK = this.facilityRepository.k(facilityId)) == null) ? MapsKt.emptyMap() : mapK;
    }

    @NotNull
    public final Result<List<Schedule>> getFacilityOperatingSchedule(@Nullable String facilityId) {
        try {
            Map map = (Map) ResultKt.successOr(getGroupedFacilitySchedule(facilityId), (Object) null);
            List listEmptyList = map != null ? (List) map.get(Schedule.ScheduleType.OPERATING) : null;
            if (listEmptyList == null) {
                listEmptyList = CollectionsKt.emptyList();
            }
            return new Result.Success(listEmptyList);
        } catch (Exception e) {
            return new Result.Failure(e);
        }
    }

    @NotNull
    public final Result<Map<Schedule.ScheduleType, List<Schedule>>> getGroupedFacilitySchedule(@Nullable String facilityId) {
        try {
            List listG = this.schedulesRepository.g(facilityId);
            Intrinsics.checkNotNullExpressionValue(listG, "findTodayScheduleByFacilityId(...)");
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            for (Object obj : listG) {
                Schedule.ScheduleType type = ((Schedule) obj).getType();
                Object arrayList = linkedHashMap.get(type);
                if (arrayList == null) {
                    arrayList = new ArrayList();
                    linkedHashMap.put(type, arrayList);
                }
                ((List) arrayList).add(obj);
            }
            LinkedHashMap linkedHashMap2 = new LinkedHashMap();
            for (Map.Entry entry : linkedHashMap.entrySet()) {
                if (entry.getKey() != null) {
                    linkedHashMap2.put(entry.getKey(), entry.getValue());
                }
            }
            LinkedHashMap linkedHashMap3 = new LinkedHashMap(MapsKt.mapCapacity(linkedHashMap2.size()));
            for (Object obj2 : linkedHashMap2.entrySet()) {
                linkedHashMap3.put(((Map.Entry) obj2).getKey(), CollectionsKt.sortedWith(CollectionsKt.filterNotNull((Iterable) ((Map.Entry) obj2).getValue()), new Comparator() { // from class: com.disney.wdpro.ma.detail.domain.repositories.details.mappers.EntitlementFacilityHelper$getGroupedFacilitySchedule$lambda$0$2$$inlined$sortedBy$1
                    @Override // java.util.Comparator
                    public final int compare(T t, T t2) {
                        return ComparisonsKt.compareValues(Long.valueOf(((Schedule) t).getStartDate()), Long.valueOf(((Schedule) t2).getStartDate()));
                    }
                }));
            }
            return new Result.Success(linkedHashMap3);
        } catch (Exception e) {
            return new Result.Failure(e);
        }
    }

    @Nullable
    public final Facility getParkFacility(@NotNull String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return this.facilityRepository.findWithId(getDatabaseId(Facility.FacilityDataType.THEME_PARK, it));
    }
}
