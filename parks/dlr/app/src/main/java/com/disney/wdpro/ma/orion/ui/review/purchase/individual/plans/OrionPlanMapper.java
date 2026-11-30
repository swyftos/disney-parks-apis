package com.disney.wdpro.ma.orion.ui.review.purchase.individual.plans;

import com.disney.wdpro.analytics.o;
import com.disney.wdpro.facility.model.Facility;
import com.disney.wdpro.ma.orion.cms.dynamicdata.plans.OrionPlanDescriptionTemplate;
import com.disney.wdpro.ma.orion.cms.dynamicdata.plans.OrionPlanDescriptionTemplatesRepository;
import com.disney.wdpro.ma.orion.domain.repositories.plans.OrionPlan;
import com.disney.wdpro.ma.orion.domain.repositories.plans.OrionPlanType;
import com.disney.wdpro.ma.support.core.result.Result;
import com.disney.wdpro.ma.support.facility.FacilityRepositoryExtensionsKt;
import com.disney.wdpro.ma.support.time.DateTimeFormatterPatterns;
import com.disney.wdpro.opp.dine.common.DinePlanGuestStatus;
import com.disney.wdpro.opp.dine.data.services.order.model.OppOrderState;
import com.disney.wdpro.opp.dine.data.services.util.ServicesConstants;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import yn.l;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B!\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ)\u0010\u000f\u001a\u0004\u0018\u00010\f2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000e\u001a\u00020\fH\u0002¢\u0006\u0004\b\u000f\u0010\u0010J3\u0010\u0012\u001a\u0004\u0018\u00010\f2\b\u0010\u0011\u001a\u0004\u0018\u00010\f2\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\u000e\u001a\u00020\fH\u0002¢\u0006\u0004\b\u0012\u0010\u0013J:\u0010\u0019\u001a\u001e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\f0\u00140\u0017j\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\f0\u0014`\u00182\f\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00150\u0014H\u0086\u0002¢\u0006\u0004\b\u0019\u0010\u001aR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u001bR \u0010\u001e\u001a\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\u001d0\u001c8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001e\u0010\u001f¨\u0006 "}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/review/purchase/individual/plans/OrionPlanMapper;", "", "Lyn/l;", "facilityRepository", "Lcom/disney/wdpro/analytics/o;", "crashHelper", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/plans/OrionPlanDescriptionTemplatesRepository;", "planDescriptionTemplatesRepository", "<init>", "(Lyn/l;Lcom/disney/wdpro/analytics/o;Lcom/disney/wdpro/ma/orion/cms/dynamicdata/plans/OrionPlanDescriptionTemplatesRepository;)V", "Lcom/disney/wdpro/facility/model/Facility;", "facility", "", ServicesConstants.URL_PARAM_MENU_START_TIME, "facilityName", "mapDining", "(Lcom/disney/wdpro/facility/model/Facility;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;", ServicesConstants.URL_PARAM_MENU_END_TIME, "mapExperiencePlan", "(Ljava/lang/String;Ljava/lang/String;Lcom/disney/wdpro/facility/model/Facility;Ljava/lang/String;)Ljava/lang/String;", "", "Lcom/disney/wdpro/ma/orion/domain/repositories/plans/OrionPlan;", "plans", "Lcom/disney/wdpro/ma/support/core/result/Result;", "Lcom/disney/wdpro/ma/support/core/result/MAResult;", "invoke", "(Ljava/util/List;)Lcom/disney/wdpro/ma/support/core/result/Result;", "Lyn/l;", "", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/plans/OrionPlanDescriptionTemplate;", "planDescriptionTemplates", "Ljava/util/Map;", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nOrionPlanMapper.kt\nKotlin\n*S Kotlin\n*F\n+ 1 OrionPlanMapper.kt\ncom/disney/wdpro/ma/orion/ui/review/purchase/individual/plans/OrionPlanMapper\n+ 2 Result.kt\ncom/disney/wdpro/ma/support/core/result/ResultKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 4 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,149:1\n138#2,2:150\n140#2,2:166\n1617#3,9:152\n1869#3:161\n1870#3:164\n1626#3:165\n1#4:162\n1#4:163\n*S KotlinDebug\n*F\n+ 1 OrionPlanMapper.kt\ncom/disney/wdpro/ma/orion/ui/review/purchase/individual/plans/OrionPlanMapper\n*L\n49#1:150,2\n49#1:166,2\n52#1:152,9\n52#1:161\n52#1:164\n52#1:165\n52#1:163\n*E\n"})
public final class OrionPlanMapper {
    public static final int $stable = 8;

    @NotNull
    private final l facilityRepository;

    @NotNull
    private final Map<String, OrionPlanDescriptionTemplate> planDescriptionTemplates;

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;
        public static final /* synthetic */ int[] $EnumSwitchMapping$1;

        static {
            int[] iArr = new int[OrionPlanType.values().length];
            try {
                iArr[OrionPlanType.DINE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[OrionPlanType.INDIVIDUAL.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[OrionPlanType.FLEX.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[OrionPlanType.ACTIVITY.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[OrionPlanType.NON_BOOKABLE.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[OrionPlanType.GUEST_NOTE.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr[OrionPlanType.VQ.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                iArr[OrionPlanType.MOBILE_ORDER.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                iArr[OrionPlanType.OTHER.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                iArr[OrionPlanType.UNKNOWN.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
            $EnumSwitchMapping$0 = iArr;
            int[] iArr2 = new int[Facility.FacilityDataType.values().length];
            try {
                iArr2[Facility.FacilityDataType.ATTRACTIONS.ordinal()] = 1;
            } catch (NoSuchFieldError unused11) {
            }
            $EnumSwitchMapping$1 = iArr2;
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    @Inject
    public OrionPlanMapper(@NotNull l lVar, @NotNull o oVar, @NotNull OrionPlanDescriptionTemplatesRepository orionPlanDescriptionTemplatesRepository) throws NoWhenBranchMatchedException {
        Map<String, OrionPlanDescriptionTemplate> mapEmptyMap;
        Intrinsics.checkNotNullParameter(lVar, "facilityRepository");
        Intrinsics.checkNotNullParameter(oVar, "crashHelper");
        Intrinsics.checkNotNullParameter(orionPlanDescriptionTemplatesRepository, "planDescriptionTemplatesRepository");
        this.facilityRepository = lVar;
        Result.Success planTemplates = orionPlanDescriptionTemplatesRepository.getPlanTemplates();
        if (planTemplates instanceof Result.Success) {
            mapEmptyMap = (Map) planTemplates.getData();
        } else {
            if (!(planTemplates instanceof Result.Failure)) {
                throw new NoWhenBranchMatchedException();
            }
            oVar.recordHandledException(((Result.Failure) planTemplates).getException());
            mapEmptyMap = MapsKt.emptyMap();
        }
        this.planDescriptionTemplates = mapEmptyMap;
    }

    private final String mapDining(Facility facility, String startTime, String facilityName) {
        String detailsFromList = facility.getLocations().getDetailsFromList();
        if (detailsFromList != null) {
            OrionPlanDescriptionTemplate orionPlanDescriptionTemplate = this.planDescriptionTemplates.get("DINING");
            if (orionPlanDescriptionTemplate != null) {
                return OrionPlanDescriptionTemplate.createPlanDescription$default(orionPlanDescriptionTemplate, startTime, (String) null, facilityName, detailsFromList, 2, (Object) null);
            }
            return null;
        }
        OrionPlanDescriptionTemplate orionPlanDescriptionTemplate2 = this.planDescriptionTemplates.get("OTHER");
        if (orionPlanDescriptionTemplate2 != null) {
            return OrionPlanDescriptionTemplate.createPlanDescription$default(orionPlanDescriptionTemplate2, startTime, (String) null, facilityName, (String) null, 10, (Object) null);
        }
        return null;
    }

    private final String mapExperiencePlan(String endTime, String startTime, Facility facility, String facilityName) {
        Facility.FacilityDataType type = facility.getType();
        if ((type == null ? -1 : WhenMappings.$EnumSwitchMapping$1[type.ordinal()]) == 1) {
            OrionPlanDescriptionTemplate orionPlanDescriptionTemplate = this.planDescriptionTemplates.get("ATTRACTION");
            if (orionPlanDescriptionTemplate != null) {
                return OrionPlanDescriptionTemplate.createPlanDescription$default(orionPlanDescriptionTemplate, startTime, endTime, facilityName, (String) null, 8, (Object) null);
            }
            return null;
        }
        OrionPlanDescriptionTemplate orionPlanDescriptionTemplate2 = this.planDescriptionTemplates.get("SHOW");
        if (orionPlanDescriptionTemplate2 != null) {
            return OrionPlanDescriptionTemplate.createPlanDescription$default(orionPlanDescriptionTemplate2, startTime, endTime, facilityName, (String) null, 8, (Object) null);
        }
        return null;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    @NotNull
    public final Result<List<String>> invoke(@NotNull List<OrionPlan> plans) throws NoWhenBranchMatchedException {
        String strCreatePlanDescription$default;
        String name;
        Intrinsics.checkNotNullParameter(plans, "plans");
        try {
            List listListOf = CollectionsKt.listOf(new Facility.FacilityDataType[]{Facility.FacilityDataType.ATTRACTIONS, Facility.FacilityDataType.ENTERTAINMENT, Facility.FacilityDataType.DINING, Facility.FacilityDataType.DINING_EVENT});
            ArrayList arrayList = new ArrayList();
            for (OrionPlan orionPlan : plans) {
                LocalDateTime startDateTime = orionPlan.getStartDateTime();
                String strMapDining = null;
                if (startDateTime != null) {
                    OrionPlanType type = orionPlan.getType();
                    if (type == null) {
                        type = OrionPlanType.UNKNOWN;
                    }
                    LocalDateTime endDateTime = orionPlan.getEndDateTime();
                    DateTimeFormatterPatterns dateTimeFormatterPatterns = DateTimeFormatterPatterns.INSTANCE;
                    String str = startDateTime.format(dateTimeFormatterPatterns.getHourMinsAMPMPattern());
                    if (str != null) {
                        String str2 = endDateTime != null ? endDateTime.format(dateTimeFormatterPatterns.getHourMinsAMPMPattern()) : null;
                        OrionPlanDescriptionTemplate orionPlanDescriptionTemplate = this.planDescriptionTemplates.get("UNKNOWN");
                        if (orionPlanDescriptionTemplate == null || (strCreatePlanDescription$default = OrionPlanDescriptionTemplate.createPlanDescription$default(orionPlanDescriptionTemplate, str, (String) null, (String) null, (String) null, 14, (Object) null)) == null) {
                            strCreatePlanDescription$default = str + ": Confirmed Plan";
                        }
                        String facilityId = orionPlan.getFacilityId();
                        if (facilityId == null || facilityId.length() == 0) {
                            facilityId = null;
                        }
                        if (facilityId != null) {
                            Facility facilityExhaustiveFindWithIdForDataTypes = FacilityRepositoryExtensionsKt.exhaustiveFindWithIdForDataTypes(this.facilityRepository, facilityId, CollectionsKt.plus(listListOf, CollectionsKt.minus(ArraysKt.toList(Facility.FacilityDataType.values()), listListOf)));
                            if (facilityExhaustiveFindWithIdForDataTypes != null && (name = facilityExhaustiveFindWithIdForDataTypes.getName()) != null) {
                                switch (WhenMappings.$EnumSwitchMapping$0[type.ordinal()]) {
                                    case 1:
                                        strMapDining = mapDining(facilityExhaustiveFindWithIdForDataTypes, str, name);
                                        if (strMapDining == null) {
                                        }
                                        break;
                                    case 2:
                                    case 3:
                                        strMapDining = mapExperiencePlan(str2, str, facilityExhaustiveFindWithIdForDataTypes, name);
                                        break;
                                    case 4:
                                        String str3 = str2;
                                        OrionPlanDescriptionTemplate orionPlanDescriptionTemplate2 = this.planDescriptionTemplates.get("ACTIVITY");
                                        if (orionPlanDescriptionTemplate2 != null) {
                                            strMapDining = OrionPlanDescriptionTemplate.createPlanDescription$default(orionPlanDescriptionTemplate2, str, str3, name, (String) null, 8, (Object) null);
                                        }
                                        break;
                                    case DinePlanGuestStatus.MULTIPLE_RESERVATIONS /* 5 */:
                                    case OppOrderState.CANCELLED /* 6 */:
                                    case OppOrderState.REFUNDED /* 7 */:
                                    case 8:
                                    case OppOrderState.REFUND_FAILED /* 9 */:
                                        String str4 = str2;
                                        OrionPlanDescriptionTemplate orionPlanDescriptionTemplate3 = this.planDescriptionTemplates.get("OTHER");
                                        if (orionPlanDescriptionTemplate3 != null) {
                                            strMapDining = OrionPlanDescriptionTemplate.createPlanDescription$default(orionPlanDescriptionTemplate3, str, str4, name, (String) null, 8, (Object) null);
                                        }
                                        break;
                                    case OppOrderState.SETTLEMENT_FAILED /* 10 */:
                                        OrionPlanDescriptionTemplate orionPlanDescriptionTemplate4 = this.planDescriptionTemplates.get("UNKNOWN");
                                        if (orionPlanDescriptionTemplate4 != null) {
                                            strMapDining = OrionPlanDescriptionTemplate.createPlanDescription$default(orionPlanDescriptionTemplate4, str, str2, name, (String) null, 8, (Object) null);
                                        }
                                        break;
                                    default:
                                        throw new NoWhenBranchMatchedException();
                                }
                            }
                        }
                        strMapDining = strCreatePlanDescription$default;
                    }
                }
                if (strMapDining != null) {
                    arrayList.add(strMapDining);
                }
            }
            return new Result.Success(arrayList);
        } catch (Exception e) {
            return new Result.Failure(e);
        }
    }
}
