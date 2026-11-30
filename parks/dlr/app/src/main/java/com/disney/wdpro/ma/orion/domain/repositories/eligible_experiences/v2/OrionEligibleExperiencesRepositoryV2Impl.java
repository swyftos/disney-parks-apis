package com.disney.wdpro.ma.orion.domain.repositories.eligible_experiences.v2;

import com.disney.wdpro.analytics.o;
import com.disney.wdpro.facility.model.Facility;
import com.disney.wdpro.facility.model.Schedule;
import com.disney.wdpro.ma.orion.domain.repositories.common.OrionDestination;
import com.disney.wdpro.ma.support.core.extensions.StringExtensionsKt;
import com.disney.wdpro.ma.support.core.result.Result;
import com.disney.wdpro.ma.support.facility.FacilityExtensionsKt;
import com.disney.wdpro.ma.support.facility.model.MAFacility;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import yn.c0;
import yn.l;

/* JADX INFO: loaded from: dlr-dex\classes9.dex */
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u0000 \u001b2\u00020\u0001:\u0001\u001bB)\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ\u0013\u0010\u000e\u001a\u00020\r*\u00020\fH\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ:\u0010\u0015\u001a\u001e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\r0\u00100\u0013j\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\r0\u0010`\u00142\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00110\u0010H\u0096@¢\u0006\u0004\b\u0015\u0010\u0016R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0017R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0018R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\u0019R\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u001a¨\u0006\u001c"}, d2 = {"Lcom/disney/wdpro/ma/orion/domain/repositories/eligible_experiences/v2/OrionEligibleExperiencesRepositoryV2Impl;", "Lcom/disney/wdpro/ma/orion/domain/repositories/eligible_experiences/v2/OrionEligibleExperiencesRepositoryV2;", "Lyn/l;", "facilityRepository", "Lyn/c0;", "facilitySchedulesRepository", "Lcom/disney/wdpro/ma/orion/domain/repositories/common/OrionDestination;", "orionDestination", "Lcom/disney/wdpro/analytics/o;", "crashHelper", "<init>", "(Lyn/l;Lyn/c0;Lcom/disney/wdpro/ma/orion/domain/repositories/common/OrionDestination;Lcom/disney/wdpro/analytics/o;)V", "Lcom/disney/wdpro/facility/model/Facility;", "Lcom/disney/wdpro/ma/support/facility/model/MAFacility;", "toMAFacilityForEligibleExperiences", "(Lcom/disney/wdpro/facility/model/Facility;)Lcom/disney/wdpro/ma/support/facility/model/MAFacility;", "", "", "parkIds", "Lcom/disney/wdpro/ma/support/core/result/Result;", "Lcom/disney/wdpro/ma/support/core/result/MAResult;", "getEligibleExperiences", "(Ljava/util/List;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lyn/l;", "Lyn/c0;", "Lcom/disney/wdpro/ma/orion/domain/repositories/common/OrionDestination;", "Lcom/disney/wdpro/analytics/o;", "Companion", "orion-domain_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nOrionEligibleExperiencesRepositoryV2.kt\nKotlin\n*S Kotlin\n*F\n+ 1 OrionEligibleExperiencesRepositoryV2.kt\ncom/disney/wdpro/ma/orion/domain/repositories/eligible_experiences/v2/OrionEligibleExperiencesRepositoryV2Impl\n+ 2 MAResultExtensions.kt\ncom/disney/wdpro/ma/support/core/result/MAResultExtensionsKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 4 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,117:1\n27#2,2:118\n29#2,3:146\n1563#3:120\n1634#3,3:121\n774#3:124\n865#3,2:125\n1617#3,9:127\n1869#3:136\n1870#3:138\n1626#3:139\n774#3:140\n865#3:141\n1761#3,3:142\n866#3:145\n1#4:137\n1#4:149\n*S KotlinDebug\n*F\n+ 1 OrionEligibleExperiencesRepositoryV2.kt\ncom/disney/wdpro/ma/orion/domain/repositories/eligible_experiences/v2/OrionEligibleExperiencesRepositoryV2Impl\n*L\n41#1:118,2\n41#1:146,3\n47#1:120\n47#1:121,3\n56#1:124\n56#1:125,2\n58#1:127,9\n58#1:136\n58#1:138\n58#1:139\n71#1:140\n71#1:141\n72#1:142,3\n71#1:145\n58#1:137\n*E\n"})
public final class OrionEligibleExperiencesRepositoryV2Impl implements OrionEligibleExperiencesRepositoryV2 {

    @NotNull
    private static final String DLR_FLEX_FACET_ID = "19630488";

    @NotNull
    private static final String THEME_PARK_ENTITY_SUFFIX = ";entityType=theme-park";

    @NotNull
    private static final String WDW_FLEX_FACET_ID = "19630487";

    @NotNull
    private final o crashHelper;

    @NotNull
    private final l facilityRepository;

    @NotNull
    private final c0 facilitySchedulesRepository;

    @NotNull
    private final OrionDestination orionDestination;

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;
        public static final /* synthetic */ int[] $EnumSwitchMapping$1;

        static {
            int[] iArr = new int[OrionDestination.values().length];
            try {
                iArr[OrionDestination.DLR.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[OrionDestination.WDW.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[OrionDestination.UNKNOWN.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            $EnumSwitchMapping$0 = iArr;
            int[] iArr2 = new int[Facility.FacilityDataType.values().length];
            try {
                iArr2[Facility.FacilityDataType.ATTRACTIONS.ordinal()] = 1;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr2[Facility.FacilityDataType.ENTERTAINMENT.ordinal()] = 2;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr2[Facility.FacilityDataType.THEME_PARK.ordinal()] = 3;
            } catch (NoSuchFieldError unused6) {
            }
            $EnumSwitchMapping$1 = iArr2;
        }
    }

    @Inject
    public OrionEligibleExperiencesRepositoryV2Impl(@NotNull l lVar, @NotNull c0 c0Var, @NotNull OrionDestination orionDestination, @NotNull o oVar) {
        Intrinsics.checkNotNullParameter(lVar, "facilityRepository");
        Intrinsics.checkNotNullParameter(c0Var, "facilitySchedulesRepository");
        Intrinsics.checkNotNullParameter(orionDestination, "orionDestination");
        Intrinsics.checkNotNullParameter(oVar, "crashHelper");
        this.facilityRepository = lVar;
        this.facilitySchedulesRepository = c0Var;
        this.orionDestination = orionDestination;
        this.crashHelper = oVar;
    }

    private final MAFacility toMAFacilityForEligibleExperiences(Facility facility) {
        String id = facility.getId();
        String str = (id == null || id.length() <= 0) ? null : id;
        if (str == null) {
            throw new IllegalArgumentException("Required value was null.");
        }
        String name = facility.getName();
        String str2 = (name == null || name.length() <= 0) ? null : name;
        if (str2 == null) {
            throw new IllegalArgumentException("Required value was null.");
        }
        String id2 = facility.getId();
        Intrinsics.checkNotNullExpressionValue(id2, "getId(...)");
        String str3 = (String) CollectionsKt.first(StringsKt.split$default(id2, new String[]{";"}, false, 0, 6, (Object) null));
        Facility.FacilityDataType type = facility.getType();
        int i = type == null ? -1 : WhenMappings.$EnumSwitchMapping$1[type.ordinal()];
        if (i == 1) {
            String ancestorThemeParkId = facility.getAncestorThemeParkId();
            Intrinsics.checkNotNullExpressionValue(ancestorThemeParkId, "getAncestorThemeParkId(...)");
            String ancestorThemePark = facility.getAncestorThemePark();
            Intrinsics.checkNotNullExpressionValue(ancestorThemePark, "getAncestorThemePark(...)");
            return new MAFacility.MAAttraction(str, str2, str3, ancestorThemeParkId, ancestorThemePark, facility.getListImageUrl(), FacilityExtensionsKt.getHeightInInches(facility));
        }
        if (i == 2) {
            String ancestorThemeParkId2 = facility.getAncestorThemeParkId();
            Intrinsics.checkNotNullExpressionValue(ancestorThemeParkId2, "getAncestorThemeParkId(...)");
            String ancestorThemePark2 = facility.getAncestorThemePark();
            Intrinsics.checkNotNullExpressionValue(ancestorThemePark2, "getAncestorThemePark(...)");
            return new MAFacility.MAEntertainment(str, str2, str3, ancestorThemeParkId2, ancestorThemePark2, facility.getListImageUrl());
        }
        if (i == 3) {
            return new MAFacility.MAThemePark(str, str2, str3);
        }
        throw new IllegalStateException("Unrecognized facility type: " + facility.getType());
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    @Override // com.disney.wdpro.ma.orion.domain.repositories.eligible_experiences.v2.OrionEligibleExperiencesRepositoryV2
    @Nullable
    public Object getEligibleExperiences(@NotNull List<String> list, @NotNull Continuation<? super Result<? extends List<? extends MAFacility>>> continuation) throws NoWhenBranchMatchedException {
        String str;
        MAFacility mAFacilityForEligibleExperiences;
        o oVar = this.crashHelper;
        try {
            int i = WhenMappings.$EnumSwitchMapping$0[this.orionDestination.ordinal()];
            if (i == 1) {
                str = DLR_FLEX_FACET_ID;
            } else {
                if (i != 2) {
                    if (i != 3) {
                        throw new NoWhenBranchMatchedException();
                    }
                    throw new IllegalStateException("Destination not supported");
                }
                str = WDW_FLEX_FACET_ID;
            }
            List<String> list2 = list;
            ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list2, 10));
            Iterator<T> it = list2.iterator();
            while (it.hasNext()) {
                arrayList.add(StringExtensionsKt.appendIfNotPresent((String) it.next(), THEME_PARK_ENTITY_SUFFIX));
            }
            List<Facility> listL = this.facilityRepository.l(new String[]{str});
            if (!arrayList.isEmpty()) {
                Intrinsics.checkNotNull(listL);
                ArrayList arrayList2 = new ArrayList();
                for (Object obj : listL) {
                    Facility facility = (Facility) obj;
                    if (CollectionsKt.contains(arrayList, facility != null ? facility.getAncestorThemeParkId() : null)) {
                        arrayList2.add(obj);
                    }
                }
                listL = arrayList2;
            }
            Intrinsics.checkNotNull(listL);
            ArrayList arrayList3 = new ArrayList();
            for (Facility facility2 : listL) {
                if (facility2 == null) {
                    mAFacilityForEligibleExperiences = null;
                } else {
                    try {
                        mAFacilityForEligibleExperiences = toMAFacilityForEligibleExperiences(facility2);
                    } catch (Exception e) {
                        this.crashHelper.recordHandledException(e);
                        mAFacilityForEligibleExperiences = null;
                    }
                }
                if (mAFacilityForEligibleExperiences != null) {
                    arrayList3.add(mAFacilityForEligibleExperiences);
                }
            }
            List listA = this.facilitySchedulesRepository.a();
            ArrayList arrayList4 = new ArrayList();
            for (Object obj2 : arrayList3) {
                MAFacility mAFacility = (MAFacility) obj2;
                Intrinsics.checkNotNull(listA);
                List<Schedule> list3 = listA;
                if (!(list3 instanceof Collection) || !list3.isEmpty()) {
                    for (Schedule schedule : list3) {
                        if (Intrinsics.areEqual(schedule.getFacilityId(), mAFacility.getDbId()) && schedule.getType() == Schedule.ScheduleType.OPERATING) {
                            arrayList4.add(obj2);
                            break;
                        }
                    }
                }
            }
            return new Result.Success(arrayList4);
        } catch (Exception e2) {
            oVar.recordHandledException(e2);
            return new Result.Failure(e2);
        }
    }
}
