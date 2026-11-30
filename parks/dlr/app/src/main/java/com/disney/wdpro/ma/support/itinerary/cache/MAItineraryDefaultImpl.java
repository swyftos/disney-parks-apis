package com.disney.wdpro.ma.support.itinerary.cache;

import com.disney.wdpro.analytics.o;
import com.disney.wdpro.commons.n;
import com.disney.wdpro.commons.x;
import com.disney.wdpro.itinerary_cache.domain.interactor.ItineraryCacheApiClient;
import com.disney.wdpro.itinerary_cache.domain.interactor.params.ItineraryCacheParams;
import com.disney.wdpro.itinerary_cache.predicates.MyPlansPlansPredicate;
import com.disney.wdpro.ma.support.core.result.Result;
import com.disney.wdpro.ma.support.itinerary.cache.model.MAAbbreviatedEntitlementInfo;
import com.disney.wdpro.ma.support.itinerary.cache.provider.MAEntitlementGuestDetailsProvider;
import com.disney.wdpro.service.business.DestinationCode;
import com.disney.wdpro.service.business.GuestRole;
import com.disney.wdpro.service.business.ItineraryServiceCallSource;
import com.disney.wdpro.service.business.ItineraryType;
import com.disney.wdpro.service.model.commons.ItineraryResponse;
import com.disney.wdpro.service.model.itinerary.Guest;
import com.disney.wdpro.service.model.itinerary.ItineraryFacilityItem;
import com.disney.wdpro.service.model.itinerary.ItineraryItem;
import com.disney.wdpro.service.model.line_entitlement.LineEntitlementItem;
import com.disney.wdpro.service.model.line_entitlement.LineEntitlementKind;
import com.disney.wdpro.service.model.virtual_queue.BoardingGroup;
import com.disney.wdpro.service.model.virtual_queue.VirtualQueueItem;
import com.disney.wdpro.service.model.virtual_queue.VirtualQueueStatus;
import com.google.common.base.t;
import java.time.Instant;
import java.time.ZonedDateTime;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Comparator;
import java.util.Date;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.comparisons.ComparisonsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import kotlinx.coroutines.g1;
import kotlinx.coroutines.i;
import kotlinx.coroutines.p0;
import kotlinx.coroutines.q0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes17.dex */
@Metadata(d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\"\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u00002\u00020\u0001B1\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\f\u0010\rJD\u0010\u0019\u001a\u0012\u0012\u0004\u0012\u00020\u00170\u0016j\b\u0012\u0004\u0012\u00020\u0017`\u00182\u0006\u0010\u000f\u001a\u00020\u000e2\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00110\u00102\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00140\u0013H\u0096@¢\u0006\u0004\b\u0019\u0010\u001aR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u001bR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u001cR\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\u001dR\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u001eR\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\u001f¨\u0006 "}, d2 = {"Lcom/disney/wdpro/ma/support/itinerary/cache/MAItineraryDefaultImpl;", "Lcom/disney/wdpro/ma/support/itinerary/cache/MAItinerary;", "Lcom/disney/wdpro/itinerary_cache/domain/interactor/ItineraryCacheApiClient;", "itineraryCacheApiClient", "Lcom/disney/wdpro/commons/n;", "parkAppConfiguration", "Lcom/disney/wdpro/analytics/o;", "crashHelper", "Lcom/disney/wdpro/commons/x;", "time", "Lcom/disney/wdpro/ma/support/itinerary/cache/provider/MAEntitlementGuestDetailsProvider;", "entitlementGuestDetailsProvider", "<init>", "(Lcom/disney/wdpro/itinerary_cache/domain/interactor/ItineraryCacheApiClient;Lcom/disney/wdpro/commons/n;Lcom/disney/wdpro/analytics/o;Lcom/disney/wdpro/commons/x;Lcom/disney/wdpro/ma/support/itinerary/cache/provider/MAEntitlementGuestDetailsProvider;)V", "", "forceRefresh", "", "Lcom/disney/wdpro/ma/support/itinerary/cache/MAItinerary$MAItinerarySupportedTypes;", "planTypes", "Lcom/google/common/base/t;", "Lcom/disney/wdpro/service/model/itinerary/ItineraryItem;", "customPredicate", "Lcom/disney/wdpro/ma/support/core/result/Result;", "Lcom/disney/wdpro/ma/support/itinerary/cache/MAItinerary$MAItineraryResponse;", "Lcom/disney/wdpro/ma/support/core/result/MAResult;", "getPlansByFacilityIds", "(ZLjava/util/Set;Lcom/google/common/base/t;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/disney/wdpro/itinerary_cache/domain/interactor/ItineraryCacheApiClient;", "Lcom/disney/wdpro/commons/n;", "Lcom/disney/wdpro/analytics/o;", "Lcom/disney/wdpro/commons/x;", "Lcom/disney/wdpro/ma/support/itinerary/cache/provider/MAEntitlementGuestDetailsProvider;", "ma-itinerary_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class MAItineraryDefaultImpl implements MAItinerary {

    @NotNull
    private final o crashHelper;

    @NotNull
    private final MAEntitlementGuestDetailsProvider entitlementGuestDetailsProvider;

    @NotNull
    private final ItineraryCacheApiClient itineraryCacheApiClient;

    @NotNull
    private final n parkAppConfiguration;

    @NotNull
    private final x time;

    /* JADX INFO: renamed from: com.disney.wdpro.ma.support.itinerary.cache.MAItineraryDefaultImpl$getPlansByFacilityIds$2, reason: invalid class name */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lkotlinx/coroutines/p0;", "Lcom/disney/wdpro/ma/support/core/result/Result;", "Lcom/disney/wdpro/ma/support/itinerary/cache/MAItinerary$MAItineraryResponse;", "<anonymous>", "(Lkotlinx/coroutines/p0;)Lcom/disney/wdpro/ma/support/core/result/Result;"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.wdpro.ma.support.itinerary.cache.MAItineraryDefaultImpl$getPlansByFacilityIds$2", f = "MAItineraryDefaultImpl.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    @SourceDebugExtension({"SMAP\nMAItineraryDefaultImpl.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MAItineraryDefaultImpl.kt\ncom/disney/wdpro/ma/support/itinerary/cache/MAItineraryDefaultImpl$getPlansByFacilityIds$2\n+ 2 MAResultExtensions.kt\ncom/disney/wdpro/ma/support/core/result/MAResultExtensionsKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 4 Result.kt\ncom/disney/wdpro/ma/support/core/result/ResultKt\n+ 5 Maps.kt\nkotlin/collections/MapsKt__MapsKt\n+ 6 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,259:1\n27#2,2:260\n29#2,3:266\n1563#3:262\n1634#3,3:263\n808#3,11:271\n774#3:282\n865#3,2:283\n1491#3:285\n1516#3,3:286\n1519#3,3:296\n1252#3,2:301\n774#3:303\n865#3,2:304\n1617#3,9:306\n1869#3:315\n1761#3,3:316\n1761#3,3:319\n1761#3,3:322\n1870#3:326\n1626#3:327\n1056#3:328\n1056#3:329\n1056#3:330\n1056#3:331\n1255#3:332\n92#4,2:269\n94#4:333\n382#5,7:289\n463#5:299\n413#5:300\n1#6:325\n*S KotlinDebug\n*F\n+ 1 MAItineraryDefaultImpl.kt\ncom/disney/wdpro/ma/support/itinerary/cache/MAItineraryDefaultImpl$getPlansByFacilityIds$2\n*L\n60#1:260,2\n60#1:266,3\n61#1:262\n61#1:263,3\n88#1:271,11\n89#1:282\n89#1:283,2\n90#1:285\n90#1:286,3\n90#1:296,3\n92#1:301,2\n98#1:303\n98#1:304,2\n101#1:306,9\n101#1:315\n130#1:316,3\n147#1:319,3\n161#1:322,3\n101#1:326\n101#1:327\n245#1:328\n246#1:329\n247#1:330\n248#1:331\n92#1:332\n83#1:269,2\n83#1:333\n90#1:289,7\n92#1:299\n92#1:300\n101#1:325\n*E\n"})
    static final class AnonymousClass2 extends SuspendLambda implements Function2<p0, Continuation<? super Result<? extends MAItinerary.MAItineraryResponse>>, Object> {
        final /* synthetic */ t<ItineraryItem> $customPredicate;
        final /* synthetic */ boolean $forceRefresh;
        final /* synthetic */ Set<MAItinerary.MAItinerarySupportedTypes> $planTypes;
        private /* synthetic */ Object L$0;
        int label;

        /* JADX INFO: renamed from: com.disney.wdpro.ma.support.itinerary.cache.MAItineraryDefaultImpl$getPlansByFacilityIds$2$WhenMappings */
        @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
        public static final /* synthetic */ class WhenMappings {
            public static final /* synthetic */ int[] $EnumSwitchMapping$0;

            static {
                int[] iArr = new int[MAItinerary.MAItinerarySupportedTypes.values().length];
                try {
                    iArr[MAItinerary.MAItinerarySupportedTypes.FLEX.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[MAItinerary.MAItinerarySupportedTypes.INDIVIDUAL.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                try {
                    iArr[MAItinerary.MAItinerarySupportedTypes.VIRTUAL_QUEUE.ordinal()] = 3;
                } catch (NoSuchFieldError unused3) {
                }
                try {
                    iArr[MAItinerary.MAItinerarySupportedTypes.PREMIUM_ENTITLEMENT.ordinal()] = 4;
                } catch (NoSuchFieldError unused4) {
                }
                $EnumSwitchMapping$0 = iArr;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        AnonymousClass2(Set<? extends MAItinerary.MAItinerarySupportedTypes> set, boolean z, t<ItineraryItem> tVar, Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
            this.$planTypes = set;
            this.$forceRefresh = z;
            this.$customPredicate = tVar;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            AnonymousClass2 anonymousClass2 = MAItineraryDefaultImpl.this.new AnonymousClass2(this.$planTypes, this.$forceRefresh, this.$customPredicate, continuation);
            anonymousClass2.L$0 = obj;
            return anonymousClass2;
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
        /* JADX WARN: Code duplicated, block: B:175:0x0612  */
        /* JADX WARN: Code duplicated, block: B:236:0x0615 A[SYNTHETIC] */
        /* JADX WARN: Type inference failed for: r2v19, types: [java.lang.Object, java.time.LocalDateTime] */
        /* JADX WARN: Type inference failed for: r2v27, types: [java.lang.Object, java.time.LocalDateTime] */
        /* JADX WARN: Type inference failed for: r2v35, types: [java.lang.Object, java.time.LocalDateTime] */
        /* JADX WARN: Type inference failed for: r32v3, types: [java.time.LocalDateTime] */
        /* JADX WARN: Type inference failed for: r33v0, types: [java.time.LocalDateTime] */
        /* JADX WARN: Type inference failed for: r33v1, types: [java.time.LocalDateTime] */
        /* JADX WARN: Type inference failed for: r33v2, types: [java.time.LocalDateTime] */
        /* JADX WARN: Type inference failed for: r33v3, types: [java.time.LocalDateTime] */
        public final Object invokeSuspend(Object obj) throws NoWhenBranchMatchedException {
            Result.Success failure;
            MAItinerary.MAItineraryResponse mAItineraryResponse;
            Map.Entry entry;
            Object obj2;
            Iterator it;
            String str;
            Unit unit;
            ArrayList arrayList;
            String str2;
            String str3;
            boolean z;
            boolean z2;
            boolean z3;
            Date startDateTime;
            Instant instant;
            ZonedDateTime zonedDateTimeAtZone;
            ?? localDateTime;
            ItineraryType itineraryType;
            String str4 = "\n                                        ";
            String str5 = "\n                                            Plan Entitlement Type: ";
            p0 p0Var = (p0) this.L$0;
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            o oVar = MAItineraryDefaultImpl.this.crashHelper;
            Set<MAItinerary.MAItinerarySupportedTypes> set = this.$planTypes;
            MAItineraryDefaultImpl mAItineraryDefaultImpl = MAItineraryDefaultImpl.this;
            boolean z4 = this.$forceRefresh;
            t<ItineraryItem> tVar = this.$customPredicate;
            try {
                Set<MAItinerary.MAItinerarySupportedTypes> set2 = set;
                ArrayList arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(set2, 10));
                Iterator<T> it2 = set2.iterator();
                while (it2.hasNext()) {
                    int i = WhenMappings.$EnumSwitchMapping$0[((MAItinerary.MAItinerarySupportedTypes) it2.next()).ordinal()];
                    if (i == 1) {
                        itineraryType = ItineraryType.FLEX_ENTITLEMENT;
                    } else if (i == 2) {
                        itineraryType = ItineraryType.LINE_ENTITLEMENT_ITINERARY_TYPE;
                    } else if (i == 3) {
                        itineraryType = ItineraryType.VIRTUAL_QUEUE_POSITION;
                    } else {
                        if (i != 4) {
                            throw new NoWhenBranchMatchedException();
                        }
                        itineraryType = ItineraryType.PREMIUM_ENTITLEMENT;
                    }
                    arrayList2.add(itineraryType);
                }
                ItineraryCacheParams.Builder builder = new ItineraryCacheParams.Builder();
                String strH = mAItineraryDefaultImpl.parkAppConfiguration.h();
                Intrinsics.checkNotNullExpressionValue(strH, "getDestinationCode(...)");
                failure = new Result.Success(mAItineraryDefaultImpl.itineraryCacheApiClient.retrieveMyPlans(builder.destinationCode(DestinationCode.valueOf(strH)).invalidateCache(z4).withServiceCallSource(ItineraryServiceCallSource.FASTPASS).guestRoles(new GuestRole[]{GuestRole.PARTICIPANT_GUEST_ROLE, GuestRole.OWNER_GUEST_ROLE}).withParticipantValidation(true).withPlansRequestType(MyPlansPlansPredicate.Type.FULL_PLANS).itineraryTypes(arrayList2).withCustomPredicate(tVar).build()));
            } catch (Exception e) {
                oVar.recordHandledException(e);
                failure = new Result.Failure(e);
            }
            MAItineraryDefaultImpl mAItineraryDefaultImpl2 = MAItineraryDefaultImpl.this;
            Set<MAItinerary.MAItinerarySupportedTypes> set3 = this.$planTypes;
            if (!(failure instanceof Result.Success)) {
                if (failure instanceof Result.Failure) {
                    return new Result.Failure(((Result.Failure) failure).getException());
                }
                throw new NoWhenBranchMatchedException();
            }
            ItineraryResponse itineraryResponse = (ItineraryResponse) failure.getData();
            if (q0.i(p0Var)) {
                List itineraryItems = itineraryResponse.getItineraryItems();
                Intrinsics.checkNotNullExpressionValue(itineraryItems, "getItineraryItems(...)");
                ArrayList arrayList3 = new ArrayList();
                for (Object obj3 : itineraryItems) {
                    if (obj3 instanceof ItineraryFacilityItem) {
                        arrayList3.add(obj3);
                    }
                }
                ArrayList arrayList4 = new ArrayList();
                for (Object obj4 : arrayList3) {
                    if (((ItineraryFacilityItem) obj4).getFacilityId() != null) {
                        arrayList4.add(obj4);
                    }
                }
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                for (Object obj5 : arrayList4) {
                    String facilityId = ((ItineraryFacilityItem) obj5).getFacilityId();
                    Object arrayList5 = linkedHashMap.get(facilityId);
                    if (arrayList5 == null) {
                        arrayList5 = new ArrayList();
                        linkedHashMap.put(facilityId, arrayList5);
                    }
                    ((List) arrayList5).add(obj5);
                }
                LinkedHashMap linkedHashMap2 = new LinkedHashMap(MapsKt.mapCapacity(linkedHashMap.size()));
                Iterator it3 = linkedHashMap.entrySet().iterator();
                while (it3.hasNext()) {
                    Map.Entry entry2 = (Map.Entry) it3.next();
                    Object key = entry2.getKey();
                    ArrayList arrayList6 = new ArrayList();
                    ArrayList arrayList7 = new ArrayList();
                    ArrayList arrayList8 = new ArrayList();
                    ArrayList arrayList9 = new ArrayList();
                    Iterable iterable = (Iterable) entry2.getValue();
                    ArrayList arrayList10 = new ArrayList();
                    for (Object obj6 : iterable) {
                        MAItineraryDefaultImpl mAItineraryDefaultImpl3 = mAItineraryDefaultImpl2;
                        ItineraryFacilityItem itineraryFacilityItem = (ItineraryFacilityItem) obj6;
                        if (itineraryFacilityItem.getId() != null && itineraryFacilityItem.getType() != null) {
                            arrayList10.add(obj6);
                        }
                        mAItineraryDefaultImpl2 = mAItineraryDefaultImpl3;
                    }
                    MAItineraryDefaultImpl mAItineraryDefaultImpl4 = mAItineraryDefaultImpl2;
                    ArrayList arrayList11 = new ArrayList();
                    Iterator it4 = arrayList10.iterator();
                    while (it4.hasNext()) {
                        ItineraryResponse itineraryResponse2 = itineraryResponse;
                        VirtualQueueItem virtualQueueItem = (ItineraryFacilityItem) it4.next();
                        Unit unit2 = null;
                        Iterator it5 = it3;
                        try {
                            entry = entry2;
                            if (virtualQueueItem instanceof LineEntitlementItem) {
                                try {
                                    if (((LineEntitlementItem) virtualQueueItem).getStartDateTime() == null || ((LineEntitlementItem) virtualQueueItem).getEndDateTime() == null || ((LineEntitlementItem) virtualQueueItem).getKind() == null) {
                                        arrayList11 = arrayList11;
                                        str2 = str4;
                                        str3 = str5;
                                        linkedHashMap2 = linkedHashMap2;
                                        obj2 = key;
                                        it = it4;
                                        unit = null;
                                        str = str2;
                                        str5 = str3;
                                    } else {
                                        it = it4;
                                        try {
                                            MAEntitlementGuestDetailsProvider mAEntitlementGuestDetailsProvider = mAItineraryDefaultImpl4.entitlementGuestDetailsProvider;
                                            linkedHashMap2 = linkedHashMap2;
                                            try {
                                                obj2 = key;
                                                try {
                                                    arrayList11 = arrayList11;
                                                    try {
                                                        str2 = str4;
                                                        try {
                                                            str3 = str5;
                                                            try {
                                                                MAAbbreviatedEntitlementInfo mAAbbreviatedEntitlementInfo = new MAAbbreviatedEntitlementInfo(itineraryResponse2.getLoggedInGuestId(), ((LineEntitlementItem) virtualQueueItem).getOwnerId(), ((LineEntitlementItem) virtualQueueItem).isModifiable(), ((LineEntitlementItem) virtualQueueItem).isCancellable());
                                                                List<? extends Guest> guests = ((LineEntitlementItem) virtualQueueItem).getGuests();
                                                                Intrinsics.checkNotNullExpressionValue(guests, "getGuests(...)");
                                                                List<MAEntitlementGuestDetails> entitlementGuestDetails = mAEntitlementGuestDetailsProvider.getEntitlementGuestDetails(mAAbbreviatedEntitlementInfo, guests);
                                                                if (((LineEntitlementItem) virtualQueueItem).getKind() == LineEntitlementKind.FLEX) {
                                                                    String id = ((LineEntitlementItem) virtualQueueItem).getId();
                                                                    Intrinsics.checkNotNullExpressionValue(id, "getId(...)");
                                                                    String ownerId = ((LineEntitlementItem) virtualQueueItem).getOwnerId();
                                                                    MAItinerary.MAEntitlementPlan.PlanType planType = MAItinerary.MAEntitlementPlan.PlanType.FLEX;
                                                                    ?? localDateTime2 = ((LineEntitlementItem) virtualQueueItem).getStartDateTime().toInstant().atZone(mAItineraryDefaultImpl4.time.F().toZoneId()).toLocalDateTime();
                                                                    Intrinsics.checkNotNullExpressionValue((Object) localDateTime2, "toLocalDateTime(...)");
                                                                    ?? localDateTime3 = ((LineEntitlementItem) virtualQueueItem).getEndDateTime().toInstant().atZone(mAItineraryDefaultImpl4.time.F().toZoneId()).toLocalDateTime();
                                                                    boolean zIsModifiable = ((LineEntitlementItem) virtualQueueItem).isModifiable();
                                                                    List guests2 = ((LineEntitlementItem) virtualQueueItem).getGuests();
                                                                    Intrinsics.checkNotNullExpressionValue(guests2, "getGuests(...)");
                                                                    List list = guests2;
                                                                    if (!(list instanceof Collection) || !list.isEmpty()) {
                                                                        Iterator it6 = list.iterator();
                                                                        while (true) {
                                                                            if (!it6.hasNext()) {
                                                                                z3 = false;
                                                                                break;
                                                                            }
                                                                            if (((Guest) it6.next()).isRedeemable()) {
                                                                                z3 = true;
                                                                                break;
                                                                            }
                                                                        }
                                                                    } else {
                                                                        z3 = false;
                                                                        break;
                                                                    }
                                                                    arrayList6.add(new MAItinerary.MAEntitlementPlan.MALineEntitlementPlan(id, ownerId, planType, entitlementGuestDetails, localDateTime2, localDateTime3, zIsModifiable, z3));
                                                                } else if (((LineEntitlementItem) virtualQueueItem).getKind() == LineEntitlementKind.ULT) {
                                                                    String id2 = ((LineEntitlementItem) virtualQueueItem).getId();
                                                                    Intrinsics.checkNotNullExpressionValue(id2, "getId(...)");
                                                                    String ownerId2 = ((LineEntitlementItem) virtualQueueItem).getOwnerId();
                                                                    MAItinerary.MAEntitlementPlan.PlanType planType2 = MAItinerary.MAEntitlementPlan.PlanType.PREMIER;
                                                                    ?? localDateTime4 = ((LineEntitlementItem) virtualQueueItem).getStartDateTime().toInstant().atZone(mAItineraryDefaultImpl4.time.F().toZoneId()).toLocalDateTime();
                                                                    Intrinsics.checkNotNullExpressionValue((Object) localDateTime4, "toLocalDateTime(...)");
                                                                    ?? localDateTime5 = ((LineEntitlementItem) virtualQueueItem).getEndDateTime().toInstant().atZone(mAItineraryDefaultImpl4.time.F().toZoneId()).toLocalDateTime();
                                                                    boolean zIsModifiable2 = ((LineEntitlementItem) virtualQueueItem).isModifiable();
                                                                    List guests3 = ((LineEntitlementItem) virtualQueueItem).getGuests();
                                                                    Intrinsics.checkNotNullExpressionValue(guests3, "getGuests(...)");
                                                                    List list2 = guests3;
                                                                    if (!(list2 instanceof Collection) || !list2.isEmpty()) {
                                                                        Iterator it7 = list2.iterator();
                                                                        while (true) {
                                                                            if (!it7.hasNext()) {
                                                                                z2 = false;
                                                                                break;
                                                                            }
                                                                            if (((Guest) it7.next()).isRedeemable()) {
                                                                                z2 = true;
                                                                                break;
                                                                            }
                                                                        }
                                                                    } else {
                                                                        z2 = false;
                                                                        break;
                                                                    }
                                                                    arrayList8.add(new MAItinerary.MAEntitlementPlan.MALineEntitlementPlan(id2, ownerId2, planType2, entitlementGuestDetails, localDateTime4, localDateTime5, zIsModifiable2, z2));
                                                                } else {
                                                                    String id3 = ((LineEntitlementItem) virtualQueueItem).getId();
                                                                    Intrinsics.checkNotNullExpressionValue(id3, "getId(...)");
                                                                    String ownerId3 = ((LineEntitlementItem) virtualQueueItem).getOwnerId();
                                                                    MAItinerary.MAEntitlementPlan.PlanType planType3 = MAItinerary.MAEntitlementPlan.PlanType.INDIVIDUAL;
                                                                    ?? localDateTime6 = ((LineEntitlementItem) virtualQueueItem).getStartDateTime().toInstant().atZone(mAItineraryDefaultImpl4.time.F().toZoneId()).toLocalDateTime();
                                                                    Intrinsics.checkNotNullExpressionValue((Object) localDateTime6, "toLocalDateTime(...)");
                                                                    ?? localDateTime7 = ((LineEntitlementItem) virtualQueueItem).getEndDateTime().toInstant().atZone(mAItineraryDefaultImpl4.time.F().toZoneId()).toLocalDateTime();
                                                                    boolean zIsModifiable3 = ((LineEntitlementItem) virtualQueueItem).isModifiable();
                                                                    List guests4 = ((LineEntitlementItem) virtualQueueItem).getGuests();
                                                                    Intrinsics.checkNotNullExpressionValue(guests4, "getGuests(...)");
                                                                    List list3 = guests4;
                                                                    if (!(list3 instanceof Collection) || !list3.isEmpty()) {
                                                                        Iterator it8 = list3.iterator();
                                                                        while (true) {
                                                                            if (!it8.hasNext()) {
                                                                                z = false;
                                                                                break;
                                                                            }
                                                                            if (((Guest) it8.next()).isRedeemable()) {
                                                                                z = true;
                                                                                break;
                                                                            }
                                                                        }
                                                                    } else {
                                                                        z = false;
                                                                        break;
                                                                    }
                                                                    arrayList7.add(new MAItinerary.MAEntitlementPlan.MALineEntitlementPlan(id3, ownerId3, planType3, entitlementGuestDetails, localDateTime6, localDateTime7, zIsModifiable3, z));
                                                                }
                                                                unit2 = Unit.INSTANCE;
                                                                str = str2;
                                                                str5 = str3;
                                                            } catch (Exception unused) {
                                                                str = str2;
                                                                str5 = str3;
                                                                mAItineraryDefaultImpl4.crashHelper.recordHandledException(new IllegalStateException(StringsKt.trimIndent("\n                                            Plan type returned that was not queried for. \n                                            Plan types requested: " + set3 + "\n                                            Plan Entitlement ID: " + virtualQueueItem.getId() + str5 + virtualQueueItem.getType() + str)));
                                                            }
                                                        } catch (Exception unused2) {
                                                            str = str2;
                                                        }
                                                    } catch (Exception unused3) {
                                                        str = str4;
                                                        mAItineraryDefaultImpl4.crashHelper.recordHandledException(new IllegalStateException(StringsKt.trimIndent("\n                                            Plan type returned that was not queried for. \n                                            Plan types requested: " + set3 + "\n                                            Plan Entitlement ID: " + virtualQueueItem.getId() + str5 + virtualQueueItem.getType() + str)));
                                                        unit = unit2;
                                                        arrayList = arrayList11;
                                                        if (unit != null) {
                                                            arrayList.add(unit);
                                                        }
                                                        itineraryResponse = itineraryResponse2;
                                                        arrayList11 = arrayList;
                                                        str4 = str;
                                                        it3 = it5;
                                                        it4 = it;
                                                        entry2 = entry;
                                                        linkedHashMap2 = linkedHashMap2;
                                                        key = obj2;
                                                    }
                                                } catch (Exception unused4) {
                                                    arrayList11 = arrayList11;
                                                }
                                            } catch (Exception unused5) {
                                                obj2 = key;
                                                str = str4;
                                                mAItineraryDefaultImpl4.crashHelper.recordHandledException(new IllegalStateException(StringsKt.trimIndent("\n                                            Plan type returned that was not queried for. \n                                            Plan types requested: " + set3 + "\n                                            Plan Entitlement ID: " + virtualQueueItem.getId() + str5 + virtualQueueItem.getType() + str)));
                                                unit = unit2;
                                                arrayList = arrayList11;
                                                if (unit != null) {
                                                    arrayList.add(unit);
                                                }
                                                itineraryResponse = itineraryResponse2;
                                                arrayList11 = arrayList;
                                                str4 = str;
                                                it3 = it5;
                                                it4 = it;
                                                entry2 = entry;
                                                linkedHashMap2 = linkedHashMap2;
                                                key = obj2;
                                            }
                                        } catch (Exception unused6) {
                                            linkedHashMap2 = linkedHashMap2;
                                        }
                                        unit = unit2;
                                    }
                                } catch (Exception unused7) {
                                    obj2 = key;
                                    it = it4;
                                    str = str4;
                                    mAItineraryDefaultImpl4.crashHelper.recordHandledException(new IllegalStateException(StringsKt.trimIndent("\n                                            Plan type returned that was not queried for. \n                                            Plan types requested: " + set3 + "\n                                            Plan Entitlement ID: " + virtualQueueItem.getId() + str5 + virtualQueueItem.getType() + str)));
                                    unit = unit2;
                                    arrayList = arrayList11;
                                    if (unit != null) {
                                        arrayList.add(unit);
                                    }
                                    itineraryResponse = itineraryResponse2;
                                    arrayList11 = arrayList;
                                    str4 = str;
                                    it3 = it5;
                                    it4 = it;
                                    entry2 = entry;
                                    linkedHashMap2 = linkedHashMap2;
                                    key = obj2;
                                }
                            } else {
                                arrayList11 = arrayList11;
                                str2 = str4;
                                str3 = str5;
                                linkedHashMap2 = linkedHashMap2;
                                obj2 = key;
                                it = it4;
                                if (!(virtualQueueItem instanceof VirtualQueueItem)) {
                                    o oVar2 = mAItineraryDefaultImpl4.crashHelper;
                                    String id4 = virtualQueueItem.getId();
                                    String type = virtualQueueItem.getType();
                                    StringBuilder sb = new StringBuilder();
                                    sb.append("\n                                            Plan type returned that was not queried for. \n                                            Plan types requested: ");
                                    sb.append(set3);
                                    sb.append("\n                                            Plan Entitlement ID: ");
                                    sb.append(id4);
                                    str5 = str3;
                                    sb.append(str5);
                                    sb.append(type);
                                    str = str2;
                                    try {
                                        sb.append(str);
                                        oVar2.recordHandledException(new IllegalStateException(StringsKt.trimIndent(sb.toString())));
                                    } catch (Exception unused8) {
                                        mAItineraryDefaultImpl4.crashHelper.recordHandledException(new IllegalStateException(StringsKt.trimIndent("\n                                            Plan type returned that was not queried for. \n                                            Plan types requested: " + set3 + "\n                                            Plan Entitlement ID: " + virtualQueueItem.getId() + str5 + virtualQueueItem.getType() + str)));
                                    }
                                } else if (virtualQueueItem.getStartDateTime() == null || virtualQueueItem.getEndDateTime() == null || virtualQueueItem.getGuests() == null || (startDateTime = virtualQueueItem.getStartDateTime()) == null || (instant = startDateTime.toInstant()) == null || (zonedDateTimeAtZone = instant.atZone(mAItineraryDefaultImpl4.time.F().toZoneId())) == null || (localDateTime = zonedDateTimeAtZone.toLocalDateTime()) == 0) {
                                    unit = null;
                                    str = str2;
                                    str5 = str3;
                                } else {
                                    ?? localDateTime8 = virtualQueueItem.getEndDateTime().toInstant().atZone(mAItineraryDefaultImpl4.time.F().toZoneId()).toLocalDateTime();
                                    MAItinerary.MAEntitlementPlan.MAVirtualQueueEntitlementPlan.VirtualQueueStatus.Companion companion = MAItinerary.MAEntitlementPlan.MAVirtualQueueEntitlementPlan.VirtualQueueStatus.INSTANCE;
                                    VirtualQueueStatus status = virtualQueueItem.getStatus();
                                    MAItinerary.MAEntitlementPlan.MAVirtualQueueEntitlementPlan.VirtualQueueStatus virtualQueueStatusFind = companion.find(status != null ? status.getValue() : null);
                                    MAEntitlementGuestDetailsProvider mAEntitlementGuestDetailsProvider2 = mAItineraryDefaultImpl4.entitlementGuestDetailsProvider;
                                    MAAbbreviatedEntitlementInfo mAAbbreviatedEntitlementInfo2 = new MAAbbreviatedEntitlementInfo(itineraryResponse2.getLoggedInGuestId(), virtualQueueItem.getOwnerId(), virtualQueueItem.isManageable(), virtualQueueItem.isManageable());
                                    List<? extends Guest> guests5 = virtualQueueItem.getGuests();
                                    Intrinsics.checkNotNullExpressionValue(guests5, "getGuests(...)");
                                    List<MAEntitlementGuestDetails> entitlementGuestDetails2 = mAEntitlementGuestDetailsProvider2.getEntitlementGuestDetails(mAAbbreviatedEntitlementInfo2, guests5);
                                    BoardingGroup boardingGroup = virtualQueueItem.getBoardingGroup();
                                    MAItinerary.MAEntitlementPlan.MAVirtualQueueEntitlementPlan.BoardingGroup boardingGroup2 = new MAItinerary.MAEntitlementPlan.MAVirtualQueueEntitlementPlan.BoardingGroup(boardingGroup.getId(), MAItinerary.MAEntitlementPlan.MAVirtualQueueEntitlementPlan.BoardingGroup.BoardingGroupType.INSTANCE.find(boardingGroup.getType().name()), boardingGroup.getName(), virtualQueueItem.getContentId());
                                    String id5 = virtualQueueItem.getId();
                                    Intrinsics.checkNotNullExpressionValue(id5, "getId(...)");
                                    String ownerId4 = virtualQueueItem.getOwnerId();
                                    MAItinerary.MAEntitlementPlan.PlanType planType4 = MAItinerary.MAEntitlementPlan.PlanType.VIRTUAL_QUEUE;
                                    String queueId = virtualQueueItem.getQueueId();
                                    Intrinsics.checkNotNullExpressionValue(queueId, "getQueueId(...)");
                                    arrayList9.add(new MAItinerary.MAEntitlementPlan.MAVirtualQueueEntitlementPlan(id5, ownerId4, planType4, entitlementGuestDetails2, localDateTime, localDateTime8, boardingGroup2, virtualQueueStatusFind, queueId));
                                    unit2 = Unit.INSTANCE;
                                    str = str2;
                                    str5 = str3;
                                }
                                unit = unit2;
                            }
                        } catch (Exception unused9) {
                            entry = entry2;
                        }
                        arrayList = arrayList11;
                        if (unit != null) {
                            arrayList.add(unit);
                        }
                        itineraryResponse = itineraryResponse2;
                        arrayList11 = arrayList;
                        str4 = str;
                        it3 = it5;
                        it4 = it;
                        entry2 = entry;
                        linkedHashMap2 = linkedHashMap2;
                        key = obj2;
                    }
                    LinkedHashMap linkedHashMap3 = linkedHashMap2;
                    Object key2 = entry2.getKey();
                    Intrinsics.checkNotNullExpressionValue(key2, "<get-key>(...)");
                    linkedHashMap3.put(key, new MAItinerary.MAPlans((String) key2, CollectionsKt.sortedWith(arrayList6, new Comparator() { // from class: com.disney.wdpro.ma.support.itinerary.cache.MAItineraryDefaultImpl$getPlansByFacilityIds$2$invokeSuspend$lambda$1$2$$inlined$sortedBy$1
                        /* JADX WARN: Multi-variable type inference failed */
                        @Override // java.util.Comparator
                        public final int compare(T t, T t2) {
                            return ComparisonsKt.compareValues(((MAItinerary.MAEntitlementPlan.MALineEntitlementPlan) t).getStartDateTime(), ((MAItinerary.MAEntitlementPlan.MALineEntitlementPlan) t2).getStartDateTime());
                        }
                    }), CollectionsKt.sortedWith(arrayList7, new Comparator() { // from class: com.disney.wdpro.ma.support.itinerary.cache.MAItineraryDefaultImpl$getPlansByFacilityIds$2$invokeSuspend$lambda$1$2$$inlined$sortedBy$2
                        /* JADX WARN: Multi-variable type inference failed */
                        @Override // java.util.Comparator
                        public final int compare(T t, T t2) {
                            return ComparisonsKt.compareValues(((MAItinerary.MAEntitlementPlan.MALineEntitlementPlan) t).getStartDateTime(), ((MAItinerary.MAEntitlementPlan.MALineEntitlementPlan) t2).getStartDateTime());
                        }
                    }), CollectionsKt.sortedWith(arrayList8, new Comparator() { // from class: com.disney.wdpro.ma.support.itinerary.cache.MAItineraryDefaultImpl$getPlansByFacilityIds$2$invokeSuspend$lambda$1$2$$inlined$sortedBy$3
                        /* JADX WARN: Multi-variable type inference failed */
                        @Override // java.util.Comparator
                        public final int compare(T t, T t2) {
                            return ComparisonsKt.compareValues(((MAItinerary.MAEntitlementPlan.MALineEntitlementPlan) t).getStartDateTime(), ((MAItinerary.MAEntitlementPlan.MALineEntitlementPlan) t2).getStartDateTime());
                        }
                    }), CollectionsKt.sortedWith(arrayList9, new Comparator() { // from class: com.disney.wdpro.ma.support.itinerary.cache.MAItineraryDefaultImpl$getPlansByFacilityIds$2$invokeSuspend$lambda$1$2$$inlined$sortedBy$4
                        /* JADX WARN: Multi-variable type inference failed */
                        @Override // java.util.Comparator
                        public final int compare(T t, T t2) {
                            return ComparisonsKt.compareValues(((MAItinerary.MAEntitlementPlan.MAVirtualQueueEntitlementPlan) t).getStartDateTime(), ((MAItinerary.MAEntitlementPlan.MAVirtualQueueEntitlementPlan) t2).getStartDateTime());
                        }
                    })));
                    itineraryResponse = itineraryResponse;
                    str4 = str4;
                    linkedHashMap2 = linkedHashMap3;
                    mAItineraryDefaultImpl2 = mAItineraryDefaultImpl4;
                }
                mAItineraryResponse = new MAItinerary.MAItineraryResponse(linkedHashMap2);
            } else {
                mAItineraryResponse = new MAItinerary.MAItineraryResponse(MapsKt.emptyMap());
            }
            return new Result.Success(mAItineraryResponse);
        }

        public final Object invoke(p0 p0Var, Continuation<? super Result<MAItinerary.MAItineraryResponse>> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    @Inject
    public MAItineraryDefaultImpl(@NotNull ItineraryCacheApiClient itineraryCacheApiClient, @NotNull n nVar, @NotNull o oVar, @NotNull x xVar, @NotNull MAEntitlementGuestDetailsProvider mAEntitlementGuestDetailsProvider) {
        Intrinsics.checkNotNullParameter(itineraryCacheApiClient, "itineraryCacheApiClient");
        Intrinsics.checkNotNullParameter(nVar, "parkAppConfiguration");
        Intrinsics.checkNotNullParameter(oVar, "crashHelper");
        Intrinsics.checkNotNullParameter(xVar, "time");
        Intrinsics.checkNotNullParameter(mAEntitlementGuestDetailsProvider, "entitlementGuestDetailsProvider");
        this.itineraryCacheApiClient = itineraryCacheApiClient;
        this.parkAppConfiguration = nVar;
        this.crashHelper = oVar;
        this.time = xVar;
        this.entitlementGuestDetailsProvider = mAEntitlementGuestDetailsProvider;
    }

    @Override // com.disney.wdpro.ma.support.itinerary.cache.MAItinerary
    @Nullable
    public Object getPlansByFacilityIds(boolean z, @NotNull Set<? extends MAItinerary.MAItinerarySupportedTypes> set, @NotNull t<ItineraryItem> tVar, @NotNull Continuation<? super Result<MAItinerary.MAItineraryResponse>> continuation) {
        return i.g(g1.b(), new AnonymousClass2(set, z, tVar, null), continuation);
    }
}
