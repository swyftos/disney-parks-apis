package com.disney.wdpro.ma.orion.domain.repositories.eligible_experiences;

import com.disney.wdpro.analytics.o;
import com.disney.wdpro.facility.model.Facility;
import com.disney.wdpro.facility.model.Schedule;
import com.disney.wdpro.ma.orion.domain.repositories.common.OrionDestination;
import com.disney.wdpro.ma.support.core.result.Result;
import com.disney.wdpro.ma.support.facility.model.MAFacility;
import com.disney.wdpro.ma.support.facility.transformer.FacilityToMAFacilityTransformer;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import yn.c0;
import yn.l;

/* JADX INFO: loaded from: dlr-dex\classes9.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\t\u0018\u0000 \u00192\u00020\u0001:\u0001\u0019B1\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\f\u0010\rJ,\u0010\u0012\u001a\u001e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00100\u000f0\u000ej\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00100\u000f`\u0011H\u0096@¢\u0006\u0004\b\u0012\u0010\u0013R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0014R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0015R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\u0016R\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u0017R\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\u0018¨\u0006\u001a"}, d2 = {"Lcom/disney/wdpro/ma/orion/domain/repositories/eligible_experiences/OrionEligibleExperiencesRepositoryImpl;", "Lcom/disney/wdpro/ma/orion/domain/repositories/eligible_experiences/OrionEligibleExperiencesRepository;", "Lyn/l;", "facilityRepository", "Lyn/c0;", "facilitySchedulesRepository", "Lcom/disney/wdpro/ma/support/facility/transformer/FacilityToMAFacilityTransformer;", "facilityToMAFacilityTransformer", "Lcom/disney/wdpro/ma/orion/domain/repositories/common/OrionDestination;", "orionDestination", "Lcom/disney/wdpro/analytics/o;", "crashHelper", "<init>", "(Lyn/l;Lyn/c0;Lcom/disney/wdpro/ma/support/facility/transformer/FacilityToMAFacilityTransformer;Lcom/disney/wdpro/ma/orion/domain/repositories/common/OrionDestination;Lcom/disney/wdpro/analytics/o;)V", "Lcom/disney/wdpro/ma/support/core/result/Result;", "", "Lcom/disney/wdpro/ma/support/facility/model/MAFacility;", "Lcom/disney/wdpro/ma/support/core/result/MAResult;", "getEligibleExperiences", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lyn/l;", "Lyn/c0;", "Lcom/disney/wdpro/ma/support/facility/transformer/FacilityToMAFacilityTransformer;", "Lcom/disney/wdpro/ma/orion/domain/repositories/common/OrionDestination;", "Lcom/disney/wdpro/analytics/o;", "Companion", "orion-domain_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nOrionEligibleExperiencesRepository.kt\nKotlin\n*S Kotlin\n*F\n+ 1 OrionEligibleExperiencesRepository.kt\ncom/disney/wdpro/ma/orion/domain/repositories/eligible_experiences/OrionEligibleExperiencesRepositoryImpl\n+ 2 MAResultExtensions.kt\ncom/disney/wdpro/ma/support/core/result/MAResultExtensionsKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 4 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,71:1\n27#2,2:72\n29#2,3:96\n1617#3,9:74\n1869#3:83\n1870#3:85\n1626#3:86\n774#3:87\n865#3:88\n774#3:89\n865#3,2:90\n1761#3,3:92\n866#3:95\n1#4:84\n*S KotlinDebug\n*F\n+ 1 OrionEligibleExperiencesRepository.kt\ncom/disney/wdpro/ma/orion/domain/repositories/eligible_experiences/OrionEligibleExperiencesRepositoryImpl\n*L\n33#1:72,2\n33#1:96,3\n42#1:74,9\n42#1:83\n42#1:85\n42#1:86\n55#1:87\n55#1:88\n56#1:89\n56#1:90,2\n59#1:92,3\n55#1:95\n42#1:84\n*E\n"})
public final class OrionEligibleExperiencesRepositoryImpl implements OrionEligibleExperiencesRepository {

    @NotNull
    private static final String DLR_FLEX_FACET_ID = "19630488";

    @NotNull
    private static final String WDW_FLEX_FACET_ID = "19630487";

    @NotNull
    private final o crashHelper;

    @NotNull
    private final l facilityRepository;

    @NotNull
    private final c0 facilitySchedulesRepository;

    @NotNull
    private final FacilityToMAFacilityTransformer facilityToMAFacilityTransformer;

    @NotNull
    private final OrionDestination orionDestination;

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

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
        }
    }

    @Inject
    public OrionEligibleExperiencesRepositoryImpl(@NotNull l lVar, @NotNull c0 c0Var, @NotNull FacilityToMAFacilityTransformer facilityToMAFacilityTransformer, @NotNull OrionDestination orionDestination, @NotNull o oVar) {
        Intrinsics.checkNotNullParameter(lVar, "facilityRepository");
        Intrinsics.checkNotNullParameter(c0Var, "facilitySchedulesRepository");
        Intrinsics.checkNotNullParameter(facilityToMAFacilityTransformer, "facilityToMAFacilityTransformer");
        Intrinsics.checkNotNullParameter(orionDestination, "orionDestination");
        Intrinsics.checkNotNullParameter(oVar, "crashHelper");
        this.facilityRepository = lVar;
        this.facilitySchedulesRepository = c0Var;
        this.facilityToMAFacilityTransformer = facilityToMAFacilityTransformer;
        this.orionDestination = orionDestination;
        this.crashHelper = oVar;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    @Override // com.disney.wdpro.ma.orion.domain.repositories.eligible_experiences.OrionEligibleExperiencesRepository
    @Nullable
    public Object getEligibleExperiences(@NotNull Continuation<? super Result<? extends List<? extends MAFacility>>> continuation) throws NoWhenBranchMatchedException {
        o oVar = this.crashHelper;
        try {
            int i = WhenMappings.$EnumSwitchMapping$0[this.orionDestination.ordinal()];
            if (i != 1) {
                if (i == 2) {
                    throw new IllegalStateException("WDW not supported");
                }
                if (i != 3) {
                    throw new NoWhenBranchMatchedException();
                }
                throw new IllegalStateException("Destination not supported");
            }
            List<Facility> listL = this.facilityRepository.l(new String[]{DLR_FLEX_FACET_ID});
            Intrinsics.checkNotNull(listL);
            ArrayList arrayList = new ArrayList();
            for (Facility facility : listL) {
                MAFacility mAFacilityInvoke = null;
                if (facility != null) {
                    try {
                        mAFacilityInvoke = this.facilityToMAFacilityTransformer.invoke(facility);
                    } catch (Exception e) {
                        this.crashHelper.recordHandledException(e);
                    }
                }
                if (mAFacilityInvoke != null) {
                    arrayList.add(mAFacilityInvoke);
                }
            }
            List listA = this.facilitySchedulesRepository.a();
            ArrayList arrayList2 = new ArrayList();
            for (Object obj : arrayList) {
                MAFacility mAFacility = (MAFacility) obj;
                Intrinsics.checkNotNull(listA);
                ArrayList arrayList3 = new ArrayList();
                for (Object obj2 : listA) {
                    if (Intrinsics.areEqual(((Schedule) obj2).getFacilityId(), mAFacility.getDbId())) {
                        arrayList3.add(obj2);
                    }
                }
                if (!arrayList3.isEmpty()) {
                    Iterator it = arrayList3.iterator();
                    while (it.hasNext()) {
                        if (((Schedule) it.next()).getType() == Schedule.ScheduleType.OPERATING) {
                            arrayList2.add(obj);
                            break;
                        }
                    }
                }
            }
            return new Result.Success(arrayList2);
        } catch (Exception e2) {
            oVar.recordHandledException(e2);
            return new Result.Failure(e2);
        }
    }
}
