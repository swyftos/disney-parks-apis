package com.disney.wdpro.ma.orion.domain.repositories.booking.genie_plus.mods;

import com.disney.wdpro.facility.model.WaitTimeInfo;
import com.disney.wdpro.ma.orion.domain.repositories.tipboard.model.OrionFlex;
import com.disney.wdpro.ma.orion.domain.repositories.tipboard.model.OrionModificationExperience;
import com.disney.wdpro.ma.orion.domain.repositories.tipboard.model.OrionModificationExperiences;
import com.disney.wdpro.ma.orion.domain.repositories.tipboard.model.OrionModificationUnavailableReason;
import com.disney.wdpro.ma.orion.domain.repositories.tipboard.model.OrionStandbyUnavailableReason;
import com.disney.wdpro.ma.orion.domain.repositories.tipboard.model.OrionStandbyWait;
import com.disney.wdpro.ma.orion.domain.repositories.tipboard.model.ProductStatusInfoDomainModel;
import com.disney.wdpro.ma.orion.domain.repositories.tipboard.model.Showtimes;
import com.disney.wdpro.ma.orion.domain.repositories.tipboard.wait_time.OrionWaitTimeProvider;
import com.disney.wdpro.ma.orion.services.tipboard.models.response.ExperienceFlexProduct;
import com.disney.wdpro.ma.orion.services.tipboard.models.response.ExperienceStandby;
import com.disney.wdpro.ma.orion.services.tipboard.models.response.ModificationExperience;
import com.disney.wdpro.ma.orion.services.tipboard.models.response.ModificationExperienceResponse;
import com.disney.wdpro.ma.orion.services.tipboard.models.response.ProductStatusInfo;
import com.disney.wdpro.ma.support.core.result.Result;
import com.disney.wdpro.ma.support.facility.MAFacilityRepository;
import com.disney.wdpro.ma.support.facility.model.MAFacility;
import com.disney.wdpro.ma.support.itinerary.cache.MAItinerary;
import com.disney.wdpro.my_plans_ui.manager.EADetailsManagerImpl;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes9.dex */
@Metadata(d1 = {"\u0000|\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0011\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0019\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J&\u0010\u000b\u001a\u0012\u0012\u0004\u0012\u00020\r0\fj\b\u0012\u0004\u0012\u00020\r`\u000e2\u0006\u0010\u000f\u001a\u00020\u0010H\u0086B¢\u0006\u0002\u0010\u0011J^\u0010\u0012\u001a\u0012\u0012\u0004\u0012\u00020\r0\fj\b\u0012\u0004\u0012\u00020\r`\u000e2\b\u0010\u0013\u001a\u0004\u0018\u00010\u00142\u0010\u0010\u0015\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0014\u0018\u00010\u00162\u0010\u0010\u0017\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0014\u0018\u00010\u00162\u0010\u0010\u0018\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0014\u0018\u00010\u0016H\u0082@¢\u0006\u0002\u0010\u0019Jd\u0010\u001a\u001a\u001e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001b0\u00160\fj\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001b0\u0016`\u000e2\u0010\u0010\u0018\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0014\u0018\u00010\u00162&\u0010\u001c\u001a\u0014\u0012\u0010\b\u0001\u0012\f\u0012\u0006\u0012\u0004\u0018\u00010\u0014\u0018\u00010\u00160\u001d\"\f\u0012\u0006\u0012\u0004\u0018\u00010\u0014\u0018\u00010\u0016H\u0082@¢\u0006\u0002\u0010\u001eJ\u0012\u0010\u001f\u001a\u00020 2\b\u0010!\u001a\u0004\u0018\u00010\"H\u0002JD\u0010#\u001a\b\u0012\u0004\u0012\u00020$0\u00162\u0010\u0010\u001c\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0014\u0018\u00010\u00162\f\u0010%\u001a\b\u0012\u0004\u0012\u00020\u001b0\u00162\u0014\b\u0002\u0010&\u001a\u000e\u0012\u0004\u0012\u00020 \u0012\u0004\u0012\u00020(0'H\u0002J\u0010\u0010)\u001a\u0004\u0018\u00010**\u0004\u0018\u00010+H\u0002J\u0012\u0010,\u001a\u00020 2\b\u0010-\u001a\u0004\u0018\u00010(H\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\b\u001a\n \n*\u0004\u0018\u00010\t0\tX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006."}, d2 = {"Lcom/disney/wdpro/ma/orion/domain/repositories/booking/genie_plus/mods/OrionFlexModsExperienceAvailabilityResponseToOrionModificationExperiencesMapper;", "", "facilityRepository", "Lcom/disney/wdpro/ma/support/facility/MAFacilityRepository;", "orionWaitTimeProvider", "Lcom/disney/wdpro/ma/orion/domain/repositories/tipboard/wait_time/OrionWaitTimeProvider;", "<init>", "(Lcom/disney/wdpro/ma/support/facility/MAFacilityRepository;Lcom/disney/wdpro/ma/orion/domain/repositories/tipboard/wait_time/OrionWaitTimeProvider;)V", "timeFormatter", "Ljava/time/format/DateTimeFormatter;", "kotlin.jvm.PlatformType", "invoke", "Lcom/disney/wdpro/ma/support/core/result/Result;", "Lcom/disney/wdpro/ma/orion/domain/repositories/tipboard/model/OrionModificationExperiences;", "Lcom/disney/wdpro/ma/support/core/result/MAResult;", "response", "Lcom/disney/wdpro/ma/orion/services/tipboard/models/response/ModificationExperienceResponse;", "(Lcom/disney/wdpro/ma/orion/services/tipboard/models/response/ModificationExperienceResponse;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "createOrionModificationExperiences", "currentExperience", "Lcom/disney/wdpro/ma/orion/services/tipboard/models/response/ModificationExperience;", "preferredExperiences", "", "availableExperiences", "closedExperiences", "(Lcom/disney/wdpro/ma/orion/services/tipboard/models/response/ModificationExperience;Ljava/util/List;Ljava/util/List;Ljava/util/List;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getFacilities", "Lcom/disney/wdpro/ma/support/facility/model/MAFacility;", "experiences", "", "(Ljava/util/List;[Ljava/util/List;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getDatabaseId", "", "facilityType", "Lcom/disney/wdpro/ma/orion/services/tipboard/models/response/ModificationExperience$Type;", "mapExperienceToOrionModificationExperience", "Lcom/disney/wdpro/ma/orion/domain/repositories/tipboard/model/OrionModificationExperience;", "facilityList", "itineraryMap", "", "Lcom/disney/wdpro/ma/support/itinerary/cache/MAItinerary$MAPlans;", "toOrionModificationUnavailableReason", "Lcom/disney/wdpro/ma/orion/domain/repositories/tipboard/model/OrionModificationUnavailableReason;", "Lcom/disney/wdpro/ma/orion/services/tipboard/models/response/ModificationExperience$Reason;", "getBookedFlexDisplayNextAvailableTime", "plans", "orion-domain_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nOrionFlexModsExperienceAvailabilityResponseToOrionExperienceMapper.kt\nKotlin\n*S Kotlin\n*F\n+ 1 OrionFlexModsExperienceAvailabilityResponseToOrionExperienceMapper.kt\ncom/disney/wdpro/ma/orion/domain/repositories/booking/genie_plus/mods/OrionFlexModsExperienceAvailabilityResponseToOrionModificationExperiencesMapper\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,247:1\n1617#2,9:248\n1869#2:257\n1870#2:259\n1626#2:260\n1617#2,9:261\n1869#2:270\n1870#2:272\n1626#2:273\n1563#2:274\n1634#2,3:275\n1617#2,9:278\n1869#2:287\n295#2,2:288\n1870#2:292\n1626#2:293\n1#3:258\n1#3:271\n1#3:290\n1#3:291\n*S KotlinDebug\n*F\n+ 1 OrionFlexModsExperienceAvailabilityResponseToOrionExperienceMapper.kt\ncom/disney/wdpro/ma/orion/domain/repositories/booking/genie_plus/mods/OrionFlexModsExperienceAvailabilityResponseToOrionModificationExperiencesMapper\n*L\n83#1:248,9\n83#1:257\n83#1:259\n83#1:260\n88#1:261,9\n88#1:270\n88#1:272\n88#1:273\n105#1:274\n105#1:275,3\n106#1:278,9\n106#1:287\n110#1:288,2\n106#1:292\n106#1:293\n83#1:258\n88#1:271\n106#1:291\n*E\n"})
public final class OrionFlexModsExperienceAvailabilityResponseToOrionModificationExperiencesMapper {

    @NotNull
    private final MAFacilityRepository facilityRepository;

    @NotNull
    private final OrionWaitTimeProvider orionWaitTimeProvider;
    private final DateTimeFormatter timeFormatter;

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;
        public static final /* synthetic */ int[] $EnumSwitchMapping$1;
        public static final /* synthetic */ int[] $EnumSwitchMapping$2;

        static {
            int[] iArr = new int[ModificationExperience.Type.values().length];
            try {
                iArr[ModificationExperience.Type.ATTRACTION.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[ModificationExperience.Type.ENTERTAINMENT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            $EnumSwitchMapping$0 = iArr;
            int[] iArr2 = new int[ExperienceStandby.UnavailableReason.values().length];
            try {
                iArr2[ExperienceStandby.UnavailableReason.NOT_STANDBY_ENABLED.ordinal()] = 1;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr2[ExperienceStandby.UnavailableReason.TEMPORARILY_DOWN.ordinal()] = 2;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr2[ExperienceStandby.UnavailableReason.NO_MORE_SHOWS.ordinal()] = 3;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr2[ExperienceStandby.UnavailableReason.INVALID_FACILITY_TYPE.ordinal()] = 4;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr2[ExperienceStandby.UnavailableReason.NO_OPERATING_STATUS.ordinal()] = 5;
            } catch (NoSuchFieldError unused7) {
            }
            $EnumSwitchMapping$1 = iArr2;
            int[] iArr3 = new int[ModificationExperience.Reason.values().length];
            try {
                iArr3[ModificationExperience.Reason.CLOSED.ordinal()] = 1;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                iArr3[ModificationExperience.Reason.REFURBISHMENT.ordinal()] = 2;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                iArr3[ModificationExperience.Reason.NO_OPERATING_STATUS.ordinal()] = 3;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                iArr3[ModificationExperience.Reason.SCHEDULE_UNAVAILABLE.ordinal()] = 4;
            } catch (NoSuchFieldError unused11) {
            }
            $EnumSwitchMapping$2 = iArr3;
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.ma.orion.domain.repositories.booking.genie_plus.mods.OrionFlexModsExperienceAvailabilityResponseToOrionModificationExperiencesMapper$createOrionModificationExperiences$1, reason: invalid class name */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    @DebugMetadata(c = "com.disney.wdpro.ma.orion.domain.repositories.booking.genie_plus.mods.OrionFlexModsExperienceAvailabilityResponseToOrionModificationExperiencesMapper", f = "OrionFlexModsExperienceAvailabilityResponseToOrionExperienceMapper.kt", i = {0, 0, 0, 0}, l = {58}, m = "createOrionModificationExperiences", n = {"currentExperience", "preferredExperiences", "availableExperiences", "closedExperiences"}, s = {"L$0", "L$1", "L$2", "L$3"}, v = 1)
    static final class AnonymousClass1 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        int label;
        /* synthetic */ Object result;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(continuation);
        }

        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return OrionFlexModsExperienceAvailabilityResponseToOrionModificationExperiencesMapper.this.createOrionModificationExperiences(null, null, null, null, this);
        }
    }

    @Inject
    public OrionFlexModsExperienceAvailabilityResponseToOrionModificationExperiencesMapper(@NotNull MAFacilityRepository mAFacilityRepository, @NotNull OrionWaitTimeProvider orionWaitTimeProvider) {
        Intrinsics.checkNotNullParameter(mAFacilityRepository, "facilityRepository");
        Intrinsics.checkNotNullParameter(orionWaitTimeProvider, "orionWaitTimeProvider");
        this.facilityRepository = mAFacilityRepository;
        this.orionWaitTimeProvider = orionWaitTimeProvider;
        this.timeFormatter = DateTimeFormatter.ofPattern("h:mm a");
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object createOrionModificationExperiences(ModificationExperience modificationExperience, List<ModificationExperience> list, List<ModificationExperience> list2, List<ModificationExperience> list3, Continuation<? super Result<OrionModificationExperiences>> continuation) throws NoWhenBranchMatchedException {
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
        Object facilities = anonymousClass1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = anonymousClass1.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(facilities);
            List<ModificationExperience>[] listArr = {CollectionsKt.listOf(modificationExperience), list, list2};
            anonymousClass1.L$0 = modificationExperience;
            anonymousClass1.L$1 = list;
            anonymousClass1.L$2 = list2;
            anonymousClass1.L$3 = list3;
            anonymousClass1.label = 1;
            facilities = getFacilities(list3, listArr, anonymousClass1);
            if (facilities == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            list3 = (List) anonymousClass1.L$3;
            list2 = (List) anonymousClass1.L$2;
            list = (List) anonymousClass1.L$1;
            modificationExperience = (ModificationExperience) anonymousClass1.L$0;
            ResultKt.throwOnFailure(facilities);
        }
        List<ModificationExperience> list4 = list;
        Result.Success success = (Result) facilities;
        if (success instanceof Result.Success) {
            Result.Success success2 = success;
            return new Result.Success(new OrionModificationExperiences((OrionModificationExperience) CollectionsKt.firstOrNull(mapExperienceToOrionModificationExperience$default(this, CollectionsKt.listOf(modificationExperience), (List) success2.getData(), null, 4, null)), mapExperienceToOrionModificationExperience$default(this, list4, (List) success2.getData(), null, 4, null), mapExperienceToOrionModificationExperience$default(this, list2, (List) success2.getData(), null, 4, null), mapExperienceToOrionModificationExperience$default(this, list3, (List) success2.getData(), null, 4, null)));
        }
        if (success instanceof Result.Failure) {
            return new Result.Failure(((Result.Failure) success).getException());
        }
        throw new NoWhenBranchMatchedException();
    }

    private final String getBookedFlexDisplayNextAvailableTime(MAItinerary.MAPlans plans) {
        List flexPlans;
        MAItinerary.MAEntitlementPlan.MALineEntitlementPlan mALineEntitlementPlan;
        String str = "";
        if (plans != null && (flexPlans = plans.getFlexPlans()) != null && (mALineEntitlementPlan = (MAItinerary.MAEntitlementPlan.MALineEntitlementPlan) CollectionsKt.firstOrNull(flexPlans)) != null) {
            str = ((Object) "") + this.timeFormatter.format(mALineEntitlementPlan.getStartDateTime());
            LocalDateTime endDateTime = mALineEntitlementPlan.getEndDateTime();
            if (endDateTime != null) {
                String str2 = ((Object) str) + EADetailsManagerImpl.TIME_APPENDER;
                return ((Object) str2) + this.timeFormatter.format(endDateTime);
            }
        }
        return str;
    }

    private final String getDatabaseId(ModificationExperience.Type facilityType) {
        int i = facilityType == null ? -1 : WhenMappings.$EnumSwitchMapping$0[facilityType.ordinal()];
        if (i != 1) {
            return i != 2 ? "" : ";entityType=Entertainment";
        }
        return ";entityType=Attraction";
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:16:0x0046  */
    public final Object getFacilities(List<ModificationExperience> list, List<ModificationExperience>[] listArr, Continuation<? super Result<? extends List<? extends MAFacility>>> continuation) {
        Collection collectionEmptyList;
        String id;
        String str;
        String id2;
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        for (List<ModificationExperience> list2 : listArr) {
            if (list2 != null) {
                ArrayList arrayList = new ArrayList();
                for (ModificationExperience modificationExperience : list2) {
                    if (modificationExperience == null || (id2 = modificationExperience.getId()) == null) {
                        str = null;
                    } else {
                        str = id2 + getDatabaseId(modificationExperience.getType());
                        if (str == null) {
                            str = null;
                        }
                    }
                    if (str != null) {
                        arrayList.add(str);
                    }
                }
                linkedHashSet.addAll(arrayList);
            }
        }
        if (list != null) {
            collectionEmptyList = new ArrayList();
            for (ModificationExperience modificationExperience2 : list) {
                String str2 = (modificationExperience2 == null || (id = modificationExperience2.getId()) == null) ? null : id + getDatabaseId(modificationExperience2.getType());
                if (str2 != null) {
                    collectionEmptyList.add(str2);
                }
            }
        } else {
            collectionEmptyList = CollectionsKt.emptyList();
        }
        linkedHashSet.addAll(collectionEmptyList);
        return this.facilityRepository.findWithIdListSuspend(CollectionsKt.toList(linkedHashSet), continuation);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    /* JADX WARN: Code duplicated, block: B:148:0x0269  */
    /* JADX WARN: Code duplicated, block: B:149:0x026e  */
    /* JADX WARN: Code duplicated, block: B:152:0x027b  */
    /* JADX WARN: Code duplicated, block: B:153:0x0286  */
    /* JADX WARN: Code duplicated, block: B:156:0x028e  */
    /* JADX WARN: Code duplicated, block: B:157:0x0291  */
    /* JADX WARN: Code duplicated, block: B:159:0x0295  */
    /* JADX WARN: Code duplicated, block: B:160:0x02a0  */
    /* JADX WARN: Code duplicated, block: B:162:0x02a4  */
    /* JADX WARN: Code duplicated, block: B:163:0x02af  */
    /* JADX WARN: Code duplicated, block: B:166:0x02b7  */
    /* JADX WARN: Code duplicated, block: B:175:0x02f1  */
    /* JADX WARN: Code duplicated, block: B:74:0x0150  */
    /* JADX WARN: Code duplicated, block: B:75:0x0155  */
    /* JADX WARN: Code duplicated, block: B:77:0x0158  */
    /* JADX WARN: Code duplicated, block: B:83:0x0168  */
    /* JADX WARN: Code duplicated, block: B:86:0x016c  */
    /* JADX WARN: Code duplicated, block: B:87:0x016f  */
    /* JADX WARN: Code duplicated, block: B:93:0x018e  */
    private final List<OrionModificationExperience> mapExperienceToOrionModificationExperience(List<ModificationExperience> experiences, List<? extends MAFacility> facilityList, Map<String, MAItinerary.MAPlans> itineraryMap) throws NoWhenBranchMatchedException {
        OrionModificationExperience orionModificationExperience;
        String id;
        Object next;
        Pair pair;
        OrionStandbyWait orionStandbyWait;
        Showtimes showtimes;
        OrionFlex orionFlex;
        String strName;
        String id2;
        LocalTime nextAvailableTime;
        LocalTime localTime;
        Boolean available;
        boolean zBooleanValue;
        OrionFlex.OrionFlexPreexistingPlanData orionFlexPreexistingPlanData;
        LocalDateTime startDateTime;
        OrionFlex.OrionFlexPreexistingPlanData orionFlexPreexistingPlanData2;
        Boolean boolValueOf;
        Boolean boolValueOf2;
        String[] segments;
        LocalDateTime startDateTime2;
        List flexPlans;
        List flexPlans2;
        ProductStatusInfo.Status status;
        OrionStandbyUnavailableReason orionStandbyUnavailableReason;
        OrionStandbyUnavailableReason orionStandbyUnavailableReason2;
        WaitTimeInfo status2;
        Boolean available2;
        boolean zBooleanValue2;
        boolean z;
        OrionWaitTimeProvider.OrionWaitTimeInfo orionWaitTimeInfo;
        String strValueOf;
        Integer waitTime;
        boolean z2;
        WaitTimeInfo status3;
        OrionWaitTimeProvider orionWaitTimeProvider = this.orionWaitTimeProvider;
        List<? extends MAFacility> list = facilityList;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(((MAFacility) it.next()).getDbId());
        }
        OrionModificationExperience orionModificationExperience2 = null;
        Map waitTimes$default = OrionWaitTimeProvider.getWaitTimes$default(orionWaitTimeProvider, arrayList, null, 2, null);
        if (experiences == null) {
            return CollectionsKt.emptyList();
        }
        ArrayList arrayList2 = new ArrayList();
        for (ModificationExperience modificationExperience : experiences) {
            if (modificationExperience == null || (id = modificationExperience.getId()) == null) {
                waitTimes$default = waitTimes$default;
                list = list;
                orionModificationExperience = null;
            } else {
                getDatabaseId(modificationExperience.getType());
                Iterator<T> it2 = list.iterator();
                do {
                    if (!it2.hasNext()) {
                        next = orionModificationExperience2;
                        break;
                    }
                    next = it2.next();
                } while (!Intrinsics.areEqual(((MAFacility) next).getDbId(), id + getDatabaseId(modificationExperience.getType())));
                MAFacility.MAAttraction mAAttraction = (MAFacility) next;
                if (mAAttraction == null) {
                    waitTimes$default = waitTimes$default;
                    list = list;
                    orionModificationExperience = orionModificationExperience2;
                } else {
                    if (mAAttraction instanceof MAFacility.MAAttraction) {
                        MAFacility.MAAttraction mAAttraction2 = mAAttraction;
                        String height = mAAttraction2.getHeight();
                        String imageUrl = mAAttraction2.getImageUrl();
                        if (imageUrl == null) {
                            imageUrl = "";
                        }
                        pair = new Pair(height, imageUrl);
                    } else if (mAAttraction instanceof MAFacility.MAEntertainment) {
                        String imageUrl2 = ((MAFacility.MAEntertainment) mAAttraction).getImageUrl();
                        if (imageUrl2 == null) {
                            imageUrl2 = "";
                        }
                        pair = new Pair("", imageUrl2);
                    } else {
                        waitTimes$default = waitTimes$default;
                        list = list;
                        orionModificationExperience = null;
                    }
                    String str = (String) pair.component1();
                    String str2 = (String) pair.component2();
                    ExperienceStandby standby = modificationExperience.getStandby();
                    if (standby != null) {
                        OrionWaitTimeProvider.OrionWaitTimeInfo orionWaitTimeInfo2 = (OrionWaitTimeProvider.OrionWaitTimeInfo) waitTimes$default.get(mAAttraction.getDbId());
                        ExperienceStandby.UnavailableReason unavailableReason = standby.getUnavailableReason();
                        int i = unavailableReason == null ? -1 : WhenMappings.$EnumSwitchMapping$1[unavailableReason.ordinal()];
                        if (i == -1) {
                            if (Intrinsics.areEqual(standby.getAvailable(), Boolean.FALSE) || !(orionWaitTimeInfo2 == null || (status2 = orionWaitTimeInfo2.getStatus()) == null || !(!status2.isOperating()))) {
                                orionStandbyUnavailableReason = OrionStandbyUnavailableReason.UNKNOWN;
                            } else {
                                orionStandbyUnavailableReason2 = null;
                            }
                            available2 = standby.getAvailable();
                            if (available2 != null) {
                                zBooleanValue2 = available2.booleanValue();
                            } else {
                                zBooleanValue2 = false;
                            }
                            if (zBooleanValue2) {
                                z = true;
                            } else {
                                if (orionWaitTimeInfo2 == null && (status3 = orionWaitTimeInfo2.getStatus()) != null && status3.isOperating()) {
                                    z2 = true;
                                } else {
                                    z2 = false;
                                }
                                if (z2) {
                                    z = true;
                                } else {
                                    z = false;
                                }
                            }
                            orionWaitTimeInfo = (OrionWaitTimeProvider.OrionWaitTimeInfo) waitTimes$default.get(mAAttraction.getDbId());
                            if (orionWaitTimeInfo != null || (waitTime = orionWaitTimeInfo.getWaitTime()) == null) {
                                strValueOf = null;
                            } else {
                                strValueOf = String.valueOf(waitTime.intValue());
                            }
                            orionStandbyWait = new OrionStandbyWait(z, strValueOf, standby.getNextShowTime(), standby.getDisplayNextShowTime(), orionStandbyUnavailableReason2);
                        } else if (i == 1) {
                            orionStandbyUnavailableReason = OrionStandbyUnavailableReason.NOT_STANDBY_ENABLED;
                        } else if (i == 2) {
                            orionStandbyUnavailableReason = OrionStandbyUnavailableReason.TEMPORARILY_DOWN;
                        } else if (i == 3) {
                            orionStandbyUnavailableReason = OrionStandbyUnavailableReason.NO_MORE_SHOWS;
                        } else if (i == 4) {
                            orionStandbyUnavailableReason = OrionStandbyUnavailableReason.INVALID_FACILITY_TYPE;
                        } else {
                            if (i != 5) {
                                throw new NoWhenBranchMatchedException();
                            }
                            orionStandbyUnavailableReason = OrionStandbyUnavailableReason.NO_OPERATING_STATUS;
                        }
                        orionStandbyUnavailableReason2 = orionStandbyUnavailableReason;
                        available2 = standby.getAvailable();
                        if (available2 != null) {
                            zBooleanValue2 = available2.booleanValue();
                        } else {
                            zBooleanValue2 = false;
                        }
                        if (zBooleanValue2) {
                            z = true;
                        } else {
                            if (orionWaitTimeInfo2 == null) {
                                z2 = false;
                            } else {
                                z2 = false;
                            }
                            if (z2) {
                                z = true;
                            } else {
                                z = false;
                            }
                        }
                        orionWaitTimeInfo = (OrionWaitTimeProvider.OrionWaitTimeInfo) waitTimes$default.get(mAAttraction.getDbId());
                        if (orionWaitTimeInfo != null) {
                            strValueOf = null;
                        } else {
                            strValueOf = null;
                        }
                        orionStandbyWait = new OrionStandbyWait(z, strValueOf, standby.getNextShowTime(), standby.getDisplayNextShowTime(), orionStandbyUnavailableReason2);
                    } else {
                        list = list;
                        orionStandbyWait = null;
                    }
                    LocalTime nextShowTime = orionStandbyWait != null ? orionStandbyWait.getNextShowTime() : null;
                    if (nextShowTime != null) {
                        List additionalShowTimes = modificationExperience.getAdditionalShowTimes();
                        if (additionalShowTimes == null) {
                            additionalShowTimes = CollectionsKt.emptyList();
                        }
                        showtimes = new Showtimes(nextShowTime, additionalShowTimes);
                    } else {
                        showtimes = null;
                    }
                    ExperienceFlexProduct flex = modificationExperience.getFlex();
                    if (flex != null) {
                        ProductStatusInfo statusInfo = flex.getStatusInfo();
                        if (statusInfo == null || (status = statusInfo.getStatus()) == null || (strName = status.name()) == null) {
                            strName = "";
                        }
                        ProductStatusInfo statusInfo2 = flex.getStatusInfo();
                        ProductStatusInfoDomainModel productStatusInfoDomainModel = new ProductStatusInfoDomainModel(strName, Intrinsics.areEqual(statusInfo2 != null ? statusInfo2.getAppendNextAvailableTime() : null, Boolean.TRUE));
                        MAItinerary.MAPlans mAPlans = itineraryMap.get(mAAttraction.getDbId());
                        boolean z3 = (mAPlans == null || (flexPlans2 = mAPlans.getFlexPlans()) == null) ? false : !flexPlans2.isEmpty();
                        MAItinerary.MAEntitlementPlan.MALineEntitlementPlan mALineEntitlementPlan = (mAPlans == null || (flexPlans = mAPlans.getFlexPlans()) == null) ? null : (MAItinerary.MAEntitlementPlan.MALineEntitlementPlan) CollectionsKt.firstOrNull(flexPlans);
                        if (mALineEntitlementPlan == null || (id2 = mALineEntitlementPlan.getId()) == null) {
                            id2 = "";
                        }
                        String bookedFlexDisplayNextAvailableTime = z3 ? getBookedFlexDisplayNextAvailableTime(itineraryMap.get(mAAttraction.getDbId())) : flex.getDisplayNextAvailableTime();
                        if (z3) {
                            if (mALineEntitlementPlan == 0 || (startDateTime2 = mALineEntitlementPlan.getStartDateTime()) == null) {
                                localTime = null;
                            } else {
                                nextAvailableTime = startDateTime2.toLocalTime();
                            }
                            available = flex.getAvailable();
                            if (available != null) {
                                zBooleanValue = available.booleanValue();
                            } else {
                                zBooleanValue = false;
                            }
                            LocalTime enrollmentStartTime = flex.getEnrollmentStartTime();
                            String displayEnrollmentStartTime = flex.getDisplayEnrollmentStartTime();
                            if (mALineEntitlementPlan != 0) {
                                startDateTime = mALineEntitlementPlan.getStartDateTime();
                            } else {
                                startDateTime = null;
                            }
                            orionFlexPreexistingPlanData = new OrionFlex.OrionFlexPreexistingPlanData(id2, startDateTime);
                            if (z3) {
                                orionFlexPreexistingPlanData2 = orionFlexPreexistingPlanData;
                            } else {
                                orionFlexPreexistingPlanData2 = null;
                            }
                            if (mALineEntitlementPlan != 0) {
                                boolValueOf = Boolean.valueOf(mALineEntitlementPlan.getModifiable());
                            } else {
                                boolValueOf = null;
                            }
                            if (mALineEntitlementPlan != 0) {
                                boolValueOf2 = Boolean.valueOf(mALineEntitlementPlan.getCanRedeem());
                            } else {
                                boolValueOf2 = null;
                            }
                            segments = flex.getSegments();
                            if (segments == null) {
                                segments = new String[0];
                            }
                            orionFlex = new OrionFlex(Boolean.valueOf(zBooleanValue), segments, Boolean.valueOf(z3), localTime, bookedFlexDisplayNextAvailableTime, enrollmentStartTime, displayEnrollmentStartTime, productStatusInfoDomainModel, orionFlexPreexistingPlanData2, boolValueOf, boolValueOf2);
                        } else {
                            nextAvailableTime = flex.getNextAvailableTime();
                        }
                        localTime = nextAvailableTime;
                        available = flex.getAvailable();
                        if (available != null) {
                            zBooleanValue = available.booleanValue();
                        } else {
                            zBooleanValue = false;
                        }
                        LocalTime enrollmentStartTime2 = flex.getEnrollmentStartTime();
                        String displayEnrollmentStartTime2 = flex.getDisplayEnrollmentStartTime();
                        if (mALineEntitlementPlan != 0) {
                            startDateTime = mALineEntitlementPlan.getStartDateTime();
                        } else {
                            startDateTime = null;
                        }
                        orionFlexPreexistingPlanData = new OrionFlex.OrionFlexPreexistingPlanData(id2, startDateTime);
                        if (z3) {
                            orionFlexPreexistingPlanData2 = orionFlexPreexistingPlanData;
                        } else {
                            orionFlexPreexistingPlanData2 = null;
                        }
                        if (mALineEntitlementPlan != 0) {
                            boolValueOf = Boolean.valueOf(mALineEntitlementPlan.getModifiable());
                        } else {
                            boolValueOf = null;
                        }
                        if (mALineEntitlementPlan != 0) {
                            boolValueOf2 = Boolean.valueOf(mALineEntitlementPlan.getCanRedeem());
                        } else {
                            boolValueOf2 = null;
                        }
                        segments = flex.getSegments();
                        if (segments == null) {
                            segments = new String[0];
                        }
                        orionFlex = new OrionFlex(Boolean.valueOf(zBooleanValue), segments, Boolean.valueOf(z3), localTime, bookedFlexDisplayNextAvailableTime, enrollmentStartTime2, displayEnrollmentStartTime2, productStatusInfoDomainModel, orionFlexPreexistingPlanData2, boolValueOf, boolValueOf2);
                    } else {
                        orionFlex = null;
                    }
                    orionModificationExperience = new OrionModificationExperience(id, mAAttraction.getType(), mAAttraction.getName(), str, str2 == null ? "" : str2, showtimes, orionStandbyWait, orionFlex, toOrionModificationUnavailableReason(modificationExperience.getReason()));
                }
            }
            if (orionModificationExperience != null) {
                arrayList2.add(orionModificationExperience);
            }
            list = list;
            waitTimes$default = waitTimes$default;
            orionModificationExperience2 = null;
        }
        return arrayList2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    static /* synthetic */ List mapExperienceToOrionModificationExperience$default(OrionFlexModsExperienceAvailabilityResponseToOrionModificationExperiencesMapper orionFlexModsExperienceAvailabilityResponseToOrionModificationExperiencesMapper, List list, List list2, Map map, int i, Object obj) {
        if ((i & 4) != 0) {
            map = MapsKt.emptyMap();
        }
        return orionFlexModsExperienceAvailabilityResponseToOrionModificationExperiencesMapper.mapExperienceToOrionModificationExperience(list, list2, map);
    }

    private final OrionModificationUnavailableReason toOrionModificationUnavailableReason(ModificationExperience.Reason reason) {
        int i = reason == null ? -1 : WhenMappings.$EnumSwitchMapping$2[reason.ordinal()];
        if (i == 1) {
            return OrionModificationUnavailableReason.CLOSED;
        }
        if (i == 2) {
            return OrionModificationUnavailableReason.REFURBISHMENT;
        }
        if (i == 3) {
            return OrionModificationUnavailableReason.NO_OPERATING_STATUS;
        }
        if (i != 4) {
            return null;
        }
        return OrionModificationUnavailableReason.SCHEDULE_UNAVAILABLE;
    }

    @Nullable
    public final Object invoke(@NotNull ModificationExperienceResponse modificationExperienceResponse, @NotNull Continuation<? super Result<OrionModificationExperiences>> continuation) {
        return createOrionModificationExperiences(modificationExperienceResponse.getCurrentExperience(), modificationExperienceResponse.getPreferredExperiences(), modificationExperienceResponse.getAvailableExperiences(), modificationExperienceResponse.getClosedExperiences(), continuation);
    }
}
