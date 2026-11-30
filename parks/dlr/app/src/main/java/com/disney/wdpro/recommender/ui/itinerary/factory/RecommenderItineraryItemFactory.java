package com.disney.wdpro.recommender.ui.itinerary.factory;

import android.content.SharedPreferences;
import com.disney.wdpro.commons.x;
import com.disney.wdpro.dinecheckin.service.manager.DineWalkUpListDataStorageManager;
import com.disney.wdpro.dinecheckin.services.walkup.model.Reservation;
import com.disney.wdpro.eservices_ui.commons.ui.model.ResortCardViewModel;
import com.disney.wdpro.httpclient.authentication.f;
import com.disney.wdpro.itinerary_cache.model.contract.DashboardContract;
import com.disney.wdpro.opp.dine.service.manager.OppDataStorageManager;
import com.disney.wdpro.opp.dine.service.model.OppOrderWrapper;
import com.disney.wdpro.recommender.core.utils.DateTimeUtils;
import com.disney.wdpro.recommender.core.utils.GsonInterfaceAdapter;
import com.disney.wdpro.recommender.core.utils.RecommenderItineraryUtils;
import com.disney.wdpro.recommender.services.RecommenderServiceConstants;
import com.disney.wdpro.recommender.services.model.ItineraryItem;
import com.disney.wdpro.recommender.services.model.V1ItineraryResponse;
import com.disney.wdpro.recommender.services.model.V3Itinerary;
import com.disney.wdpro.recommender.services.utils.IDateTimeUtils;
import com.disney.wdpro.recommender.ui.itinerary.ItinerarySummaryParkAdapter;
import com.disney.wdpro.sag.bag.adapter.MyBagItemDelegateAdapter;
import com.disney.wdpro.sag.util.ScanAndGoConstantsKt;
import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.JsonSyntaxException;
import com.newrelic.agent.android.instrumentation.GsonInstrumentation;
import com.newrelic.agent.android.instrumentation.Instrumented;
import gn.e;
import java.util.ArrayList;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import kotlinx.coroutines.i;
import kotlinx.coroutines.p0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes25.dex */
@Metadata(d1 = {"\u0000j\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\b\r\b\u0007\u0018\u00002\u00020\u0001BC\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\f\u0012\b\b\u0001\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b\u0010\u0010\u0011J\u001d\u0010\u0016\u001a\u00020\u00152\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00130\u0012H\u0002¢\u0006\u0004\b\u0016\u0010\u0017J\u001f\u0010\u001d\u001a\u00020\u001c2\u0006\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u001b\u001a\u00020\u001aH\u0002¢\u0006\u0004\b\u001d\u0010\u001eJ/\u0010#\u001a\u00020\u001c2\u0006\u0010\u001f\u001a\u00020\u00182\u0006\u0010 \u001a\u00020\u00182\u0006\u0010\u0019\u001a\u00020\u00182\u0006\u0010\"\u001a\u00020!H\u0002¢\u0006\u0004\b#\u0010$J\u001d\u0010&\u001a\u00020\u00152\f\u0010%\u001a\b\u0012\u0004\u0012\u00020\u00130\u0012H\u0002¢\u0006\u0004\b&\u0010\u0017J-\u0010)\u001a\b\u0012\u0004\u0012\u00020\u00130\u00122\u000e\u0010\u0014\u001a\n\u0012\u0004\u0012\u00020\u001a\u0018\u00010'2\b\u0010(\u001a\u0004\u0018\u00010!¢\u0006\u0004\b)\u0010*R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010+R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010,R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010-R\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010.R\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010/R\u0014\u0010\r\u001a\u00020\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u00100R\u0017\u0010\u000f\u001a\u00020\u000e8\u0006¢\u0006\f\n\u0004\b\u000f\u00101\u001a\u0004\b2\u00103¨\u00064"}, d2 = {"Lcom/disney/wdpro/recommender/ui/itinerary/factory/RecommenderItineraryItemFactory;", "", "Lcom/disney/wdpro/recommender/core/utils/DateTimeUtils;", "dateTimeUtils", "Lcom/disney/wdpro/commons/x;", "time", "Lcom/disney/wdpro/recommender/ui/itinerary/factory/RecommenderItineraryEntitiesToItemsFactory;", "itineraryEntitiesToItemsFactory", "Lcom/disney/wdpro/opp/dine/service/manager/OppDataStorageManager;", "oppDataStorageManager", "Lcom/disney/wdpro/dinecheckin/service/manager/DineWalkUpListDataStorageManager;", "walkUpListDataStorageManager", "Lcom/disney/wdpro/httpclient/authentication/f;", "authenticationManager", "Landroid/content/SharedPreferences;", "sharedPreferences", "<init>", "(Lcom/disney/wdpro/recommender/core/utils/DateTimeUtils;Lcom/disney/wdpro/commons/x;Lcom/disney/wdpro/recommender/ui/itinerary/factory/RecommenderItineraryEntitiesToItemsFactory;Lcom/disney/wdpro/opp/dine/service/manager/OppDataStorageManager;Lcom/disney/wdpro/dinecheckin/service/manager/DineWalkUpListDataStorageManager;Lcom/disney/wdpro/httpclient/authentication/f;Landroid/content/SharedPreferences;)V", "", "Lcom/disney/wdpro/recommender/services/model/ItineraryItem;", "itineraryItems", "", "addExtraItineraryItems", "(Ljava/util/List;)V", "Ljava/util/Date;", "selectedDate", "Lcom/disney/wdpro/service/model/itinerary/ItineraryItem;", "itineraryItem", "", "isTodayPlan", "(Ljava/util/Date;Lcom/disney/wdpro/service/model/itinerary/ItineraryItem;)Z", RecommenderServiceConstants.START_DATE_TIME, RecommenderServiceConstants.END_DATE_TIME, "", "itineraryItemType", "isNotOneDayEvent", "(Ljava/util/Date;Ljava/util/Date;Ljava/util/Date;Ljava/lang/String;)Z", "items", "updateTimeRangesWithPrimeCache", "", "itineraryDate", "transformItineraryCacheItems", "(Ljava/util/List;Ljava/lang/String;)Ljava/util/List;", "Lcom/disney/wdpro/recommender/core/utils/DateTimeUtils;", "Lcom/disney/wdpro/commons/x;", "Lcom/disney/wdpro/recommender/ui/itinerary/factory/RecommenderItineraryEntitiesToItemsFactory;", "Lcom/disney/wdpro/opp/dine/service/manager/OppDataStorageManager;", "Lcom/disney/wdpro/dinecheckin/service/manager/DineWalkUpListDataStorageManager;", "Lcom/disney/wdpro/httpclient/authentication/f;", "Landroid/content/SharedPreferences;", "getSharedPreferences", "()Landroid/content/SharedPreferences;", "recommender-lib_release"}, k = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
@Instrumented
@SourceDebugExtension({"SMAP\nRecommenderItineraryItemFactory.kt\nKotlin\n*S Kotlin\n*F\n+ 1 RecommenderItineraryItemFactory.kt\ncom/disney/wdpro/recommender/ui/itinerary/factory/RecommenderItineraryItemFactory\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,137:1\n774#2:138\n865#2,2:139\n1869#2,2:141\n1869#2:143\n360#2,7:144\n1870#2:152\n1#3:151\n*S KotlinDebug\n*F\n+ 1 RecommenderItineraryItemFactory.kt\ncom/disney/wdpro/recommender/ui/itinerary/factory/RecommenderItineraryItemFactory\n*L\n46#1:138\n46#1:139,2\n79#1:141,2\n123#1:143\n125#1:144,7\n123#1:152\n*E\n"})
public final class RecommenderItineraryItemFactory {
    public static final int $stable = 8;

    @NotNull
    private final f authenticationManager;

    @NotNull
    private final DateTimeUtils dateTimeUtils;

    @NotNull
    private final RecommenderItineraryEntitiesToItemsFactory itineraryEntitiesToItemsFactory;

    @NotNull
    private final OppDataStorageManager oppDataStorageManager;

    @NotNull
    private final SharedPreferences sharedPreferences;

    @NotNull
    private final x time;

    @NotNull
    private final DineWalkUpListDataStorageManager walkUpListDataStorageManager;

    /* JADX INFO: renamed from: com.disney.wdpro.recommender.ui.itinerary.factory.RecommenderItineraryItemFactory$addExtraItineraryItems$2, reason: invalid class name */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)Ljava/lang/Object;"}, k = 3, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0})
    @DebugMetadata(c = "com.disney.wdpro.recommender.ui.itinerary.factory.RecommenderItineraryItemFactory$addExtraItineraryItems$2", f = "RecommenderItineraryItemFactory.kt", i = {0, 0, 0}, l = {71}, m = "invokeSuspend", n = {"$this$runBlocking", com.disney.wdpro.ref_unify_messaging.model.b.EXTRA_SWID, "$i$a$-let-RecommenderItineraryItemFactory$addExtraItineraryItems$2$1"}, s = {"L$0", "L$1", "I$0"}, v = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX)
    static final class AnonymousClass2 extends SuspendLambda implements Function2<p0, Continuation<? super Object>, Object> {
        final /* synthetic */ Ref.ObjectRef<List<Reservation>> $walkUps;
        int I$0;
        private /* synthetic */ Object L$0;
        Object L$1;
        Object L$2;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass2(Ref.ObjectRef<List<Reservation>> objectRef, Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
            this.$walkUps = objectRef;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            AnonymousClass2 anonymousClass2 = RecommenderItineraryItemFactory.this.new AnonymousClass2(this.$walkUps, continuation);
            anonymousClass2.L$0 = obj;
            return anonymousClass2;
        }

        public final Object invokeSuspend(Object obj) {
            Ref.ObjectRef<List<Reservation>> objectRef;
            p0 p0Var = (p0) this.L$0;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            try {
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    String userSwid = RecommenderItineraryItemFactory.this.authenticationManager.getUserSwid();
                    if (userSwid == null) {
                        return Boxing.boxInt(e.l("Reading walk-ups failed: userSwid is null", new Object[0]));
                    }
                    Ref.ObjectRef<List<Reservation>> objectRef2 = this.$walkUps;
                    DineWalkUpListDataStorageManager dineWalkUpListDataStorageManager = RecommenderItineraryItemFactory.this.walkUpListDataStorageManager;
                    this.L$0 = p0Var;
                    this.L$1 = SpillingKt.nullOutSpilledVariable(userSwid);
                    this.L$2 = objectRef2;
                    this.I$0 = 0;
                    this.label = 1;
                    obj = dineWalkUpListDataStorageManager.readList(userSwid, this);
                    if (obj == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    objectRef = objectRef2;
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    objectRef = (Ref.ObjectRef) this.L$2;
                    ResultKt.throwOnFailure(obj);
                }
                objectRef.element = obj;
                return Unit.INSTANCE;
            } catch (Exception e) {
                return Boxing.boxInt(e.l("Reading walk-ups failed: " + e, new Object[0]));
            }
        }

        public final Object invoke(p0 p0Var, Continuation<Object> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    @Inject
    public RecommenderItineraryItemFactory(@NotNull DateTimeUtils dateTimeUtils, @NotNull x xVar, @NotNull RecommenderItineraryEntitiesToItemsFactory recommenderItineraryEntitiesToItemsFactory, @NotNull OppDataStorageManager oppDataStorageManager, @NotNull DineWalkUpListDataStorageManager dineWalkUpListDataStorageManager, @NotNull f fVar, @NotNull SharedPreferences sharedPreferences) {
        Intrinsics.checkNotNullParameter(dateTimeUtils, "dateTimeUtils");
        Intrinsics.checkNotNullParameter(xVar, "time");
        Intrinsics.checkNotNullParameter(recommenderItineraryEntitiesToItemsFactory, "itineraryEntitiesToItemsFactory");
        Intrinsics.checkNotNullParameter(oppDataStorageManager, "oppDataStorageManager");
        Intrinsics.checkNotNullParameter(dineWalkUpListDataStorageManager, "walkUpListDataStorageManager");
        Intrinsics.checkNotNullParameter(fVar, "authenticationManager");
        Intrinsics.checkNotNullParameter(sharedPreferences, "sharedPreferences");
        this.dateTimeUtils = dateTimeUtils;
        this.time = xVar;
        this.itineraryEntitiesToItemsFactory = recommenderItineraryEntitiesToItemsFactory;
        this.oppDataStorageManager = oppDataStorageManager;
        this.walkUpListDataStorageManager = dineWalkUpListDataStorageManager;
        this.authenticationManager = fVar;
        this.sharedPreferences = sharedPreferences;
    }

    private final void addExtraItineraryItems(List<ItineraryItem> itineraryItems) {
        OppOrderWrapper latestOrderSynchronously = this.oppDataStorageManager.readLatestOrderSynchronously();
        if (latestOrderSynchronously.getId() != null) {
            RecommenderItineraryUtils.Companion companion = RecommenderItineraryUtils.Companion;
            Intrinsics.checkNotNull(latestOrderSynchronously);
            ItineraryItem itineraryItemTransformOppOrderWrapperToItineraryItem = companion.transformOppOrderWrapperToItineraryItem(latestOrderSynchronously);
            if (itineraryItemTransformOppOrderWrapperToItineraryItem != null) {
                itineraryItems.add(itineraryItemTransformOppOrderWrapperToItineraryItem);
            }
        }
        Ref.ObjectRef objectRef = new Ref.ObjectRef();
        i.f((CoroutineContext) null, new AnonymousClass2(objectRef, null), 1, (Object) null);
        List list = (List) objectRef.element;
        if (list != null) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                ItineraryItem itineraryItemTransformReservationToItineraryItem = RecommenderItineraryUtils.Companion.transformReservationToItineraryItem((Reservation) it.next(), this.time);
                if (itineraryItemTransformReservationToItineraryItem != null) {
                    itineraryItems.add(itineraryItemTransformReservationToItineraryItem);
                }
            }
        }
    }

    private final boolean isNotOneDayEvent(Date startDateTime, Date endDateTime, Date selectedDate, String itineraryItemType) {
        if (StringsKt.equals(itineraryItemType, ItineraryItem.ItemType.RESORT.getValue(), true)) {
            return true;
        }
        return (this.time.f(startDateTime, endDateTime) == 1 && this.time.f(selectedDate, endDateTime) == 0) ? false : true;
    }

    private final boolean isTodayPlan(Date selectedDate, com.disney.wdpro.service.model.itinerary.ItineraryItem itineraryItem) {
        if (itineraryItem.getStartDateTime() == null) {
            return false;
        }
        DateTimeUtils dateTimeUtils = this.dateTimeUtils;
        Date startDateTime = itineraryItem.getStartDateTime();
        Intrinsics.checkNotNullExpressionValue(startDateTime, "getStartDateTime(...)");
        if (dateTimeUtils.serverDayStart(startDateTime).compareTo(selectedDate) > 0) {
            return false;
        }
        if (itineraryItem.getEndDateTime() == null) {
            DateTimeUtils dateTimeUtils2 = this.dateTimeUtils;
            Date startDateTime2 = itineraryItem.getStartDateTime();
            Intrinsics.checkNotNullExpressionValue(startDateTime2, "getStartDateTime(...)");
            if (Intrinsics.areEqual(dateTimeUtils2.serverDayStart(startDateTime2), selectedDate)) {
                return true;
            }
        }
        if (itineraryItem.getEndDateTime() == null) {
            return false;
        }
        DateTimeUtils dateTimeUtils3 = this.dateTimeUtils;
        Date endDateTime = itineraryItem.getEndDateTime();
        Intrinsics.checkNotNullExpressionValue(endDateTime, "getEndDateTime(...)");
        if (dateTimeUtils3.serverDayStart(endDateTime).compareTo(selectedDate) < 0) {
            return false;
        }
        Date startDateTime3 = itineraryItem.getStartDateTime();
        Intrinsics.checkNotNullExpressionValue(startDateTime3, "getStartDateTime(...)");
        Date endDateTime2 = itineraryItem.getEndDateTime();
        Intrinsics.checkNotNullExpressionValue(endDateTime2, "getEndDateTime(...)");
        String type = itineraryItem.getType();
        Intrinsics.checkNotNullExpressionValue(type, "getType(...)");
        return isNotOneDayEvent(startDateTime3, endDateTime2, selectedDate, type);
    }

    private final void updateTimeRangesWithPrimeCache(List<ItineraryItem> items) {
        List<ItineraryItem> listEmptyList;
        V3Itinerary itinerary;
        String string = this.sharedPreferences.getString("recommenderGetItineraryCache", null);
        String string2 = this.sharedPreferences.getString("recommenderGetHomeTileCache", null);
        if (string == null) {
            string = string2;
        }
        if (string != null) {
            try {
                Gson gsonCreate = new GsonBuilder().registerTypeAdapter(ResortCardViewModel.class, new GsonInterfaceAdapter()).registerTypeAdapter(DashboardContract.class, new GsonInterfaceAdapter()).create();
                V1ItineraryResponse v1ItineraryResponse = (V1ItineraryResponse) (gsonCreate == null ? gsonCreate.fromJson(string, V1ItineraryResponse.class) : GsonInstrumentation.fromJson(gsonCreate, string, V1ItineraryResponse.class));
                listEmptyList = (v1ItineraryResponse == null || (itinerary = v1ItineraryResponse.getItinerary()) == null) ? null : itinerary.getItems();
            } catch (JsonSyntaxException unused) {
                listEmptyList = CollectionsKt.emptyList();
            }
            if (listEmptyList != null) {
                for (ItineraryItem itineraryItem : listEmptyList) {
                    if (itineraryItem.getItemType() == ItineraryItem.ItemType.NON_STANDARD) {
                        Iterator<ItineraryItem> it = items.iterator();
                        int i = 0;
                        while (true) {
                            if (!it.hasNext()) {
                                i = -1;
                                break;
                            } else if (Intrinsics.areEqual(it.next().getSourceId(), itineraryItem.getSourceId())) {
                                break;
                            } else {
                                i++;
                            }
                        }
                        Integer numValueOf = Integer.valueOf(i);
                        if (numValueOf.intValue() < 0) {
                            numValueOf = null;
                        }
                        if (numValueOf != null) {
                            int iIntValue = numValueOf.intValue();
                            ItineraryItem itineraryItem2 = items.get(iIntValue);
                            items.set(iIntValue, itineraryItem2.copy((Integer.MAX_VALUE & 1) != 0 ? itineraryItem2.id : null, (Integer.MAX_VALUE & 2) != 0 ? itineraryItem2.isExistingPlanItem : false, (Integer.MAX_VALUE & 4) != 0 ? itineraryItem2.sourceId : null, (Integer.MAX_VALUE & 8) != 0 ? itineraryItem2.experienceId : null, (Integer.MAX_VALUE & 16) != 0 ? itineraryItem2.experienceName : null, (Integer.MAX_VALUE & 32) != 0 ? itineraryItem2.isFamilyAndFriendsPlan : null, (Integer.MAX_VALUE & 64) != 0 ? itineraryItem2.itemType : null, (Integer.MAX_VALUE & 128) != 0 ? itineraryItem2.itemSubType : null, (Integer.MAX_VALUE & 256) != 0 ? itineraryItem2.multipleParks : null, (Integer.MAX_VALUE & 512) != 0 ? itineraryItem2.multipleExperiences : null, (Integer.MAX_VALUE & ItinerarySummaryParkAdapter.ITINERARY_SUMMARY_PARK_VIEW_TYPE) != 0 ? itineraryItem2.arrivalTimeRange : itineraryItem.getArrivalTimeRange(), (Integer.MAX_VALUE & 2048) != 0 ? itineraryItem2.experienceTimeRange : itineraryItem.getExperienceTimeRange(), (Integer.MAX_VALUE & 4096) != 0 ? itineraryItem2.validDateRange : itineraryItem.getValidDateRange(), (Integer.MAX_VALUE & 8192) != 0 ? itineraryItem2.guestIds : null, (Integer.MAX_VALUE & 16384) != 0 ? itineraryItem2.resort : null, (Integer.MAX_VALUE & 32768) != 0 ? itineraryItem2.conflict : null, (Integer.MAX_VALUE & 65536) != 0 ? itineraryItem2.vqPosition : null, (Integer.MAX_VALUE & 131072) != 0 ? itineraryItem2.waitTime : null, (Integer.MAX_VALUE & 262144) != 0 ? itineraryItem2.forecastedWaitTime : null, (Integer.MAX_VALUE & 524288) != 0 ? itineraryItem2.upsell : null, (Integer.MAX_VALUE & 1048576) != 0 ? itineraryItem2.nextAvailEA : null, (Integer.MAX_VALUE & 2097152) != 0 ? itineraryItem2.queue : null, (Integer.MAX_VALUE & 4194304) != 0 ? itineraryItem2.multipleQueuesOpen : null, (Integer.MAX_VALUE & 8388608) != 0 ? itineraryItem2.multipleQueuesUpcoming : null, (Integer.MAX_VALUE & 16777216) != 0 ? itineraryItem2.noteDetails : null, (Integer.MAX_VALUE & 33554432) != 0 ? itineraryItem2.dineWalkUp : null, (Integer.MAX_VALUE & 67108864) != 0 ? itineraryItem2.mobileOrder : null, (Integer.MAX_VALUE & 134217728) != 0 ? itineraryItem2.isCheckInEnabled : null, (Integer.MAX_VALUE & 268435456) != 0 ? itineraryItem2.hasCheckedIn : null, (Integer.MAX_VALUE & 536870912) != 0 ? itineraryItem2.whyThis : null, (Integer.MAX_VALUE & 1073741824) != 0 ? itineraryItem2.startingAtPrice : null, (Integer.MAX_VALUE & Integer.MIN_VALUE) != 0 ? itineraryItem2.parkPassTicketCount : null, (2047 & 1) != 0 ? itineraryItem2.partyMix : null, (2047 & 2) != 0 ? itineraryItem2.isBookable : null, (2047 & 4) != 0 ? itineraryItem2.hasAvailability : null, (2047 & 8) != 0 ? itineraryItem2.urlFriendlyId : null, (2047 & 16) != 0 ? itineraryItem2.score : null, (2047 & 32) != 0 ? itineraryItem2.isSwappable : null, (2047 & 64) != 0 ? itineraryItem2.canRedeem : null, (2047 & 128) != 0 ? itineraryItem2.canModify : null, (2047 & 256) != 0 ? itineraryItem2.link : null, (2047 & 512) != 0 ? itineraryItem2.slot : null, (2047 & ItinerarySummaryParkAdapter.ITINERARY_SUMMARY_PARK_VIEW_TYPE) != 0 ? itineraryItem2.parks : null));
                        }
                    }
                }
            }
        }
    }

    @NotNull
    public final SharedPreferences getSharedPreferences() {
        return this.sharedPreferences;
    }

    @NotNull
    public final List<ItineraryItem> transformItineraryCacheItems(@Nullable List<? extends com.disney.wdpro.service.model.itinerary.ItineraryItem> itineraryItems, @Nullable String itineraryDate) {
        if (itineraryItems == null) {
            ArrayList arrayList = new ArrayList();
            addExtraItineraryItems(arrayList);
            return arrayList;
        }
        Ref.ObjectRef objectRef = new Ref.ObjectRef();
        objectRef.element = itineraryItems;
        if (itineraryDate != null) {
            Date dateServerDayStart = this.dateTimeUtils.serverDayStart(new Date(IDateTimeUtils.parseServerDate$default(this.dateTimeUtils, itineraryDate, null, 2, null).getTime()));
            ArrayList arrayList2 = new ArrayList();
            for (Object obj : itineraryItems) {
                com.disney.wdpro.service.model.itinerary.ItineraryItem itineraryItem = (com.disney.wdpro.service.model.itinerary.ItineraryItem) obj;
                if (itineraryItem.getStartDateTime() != null && isTodayPlan(dateServerDayStart, itineraryItem)) {
                    arrayList2.add(obj);
                }
            }
            objectRef.element = CollectionsKt.toMutableList(arrayList2);
        }
        List<ItineraryItem> listTransformItineraryEntitiesToItems$default = RecommenderItineraryEntitiesToItemsFactory.transformItineraryEntitiesToItems$default(this.itineraryEntitiesToItemsFactory, (List) objectRef.element, false, 2, null);
        updateTimeRangesWithPrimeCache(listTransformItineraryEntitiesToItems$default);
        addExtraItineraryItems(listTransformItineraryEntitiesToItems$default);
        return listTransformItineraryEntitiesToItems$default;
    }
}
