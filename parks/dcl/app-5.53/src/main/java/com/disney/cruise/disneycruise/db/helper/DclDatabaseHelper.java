package com.disney.cruise.disneycruise.db.helper;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.MediatorLiveData;
import androidx.lifecycle.MutableLiveData;
import com.couchbase.lite.internal.core.C4Constants;
import com.disney.cruise.disneycruise.db.DCLDatabase;
import com.disney.cruise.disneycruise.db.DCLDatabaseManager;
import com.disney.cruise.disneycruise.model.ItineraryItem;
import com.disney.cruise.disneycruise.model.Plan;
import com.disney.cruise.disneycruise.myplans.domain.MyPlansFlutterBuilder;
import com.disney.cruise.disneycruise.notifications.RemindersManager;
import com.go.disney.disneycruise.onboard.content.feature.spotlight.vo.SpotlightItem;
import com.go.disney.disneycruise.onboard.remote.RemoteConfig;
import com.go.disney.disneycruise.onboard.util.OnBoardDateUtils;
import com.go.disney.disneycruise.util.DateUtils;
import com.go.disney.flutter.data.model.MyPlansFlutterData;
import com.go.disney.flutter.helpers.DatabaseHelper;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.TimeUnit;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: DclDatabaseHelper.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
@Metadata(d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0005\u0010\u0003J\u0017\u0010\b\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\b\u0010\tJ\u0019\u0010\r\u001a\u00020\f2\b\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u0019\u0010\u0010\u001a\u00020\f2\b\u0010\u000f\u001a\u0004\u0018\u00010\nH\u0016¢\u0006\u0004\b\u0010\u0010\u000eJ\u001b\u0010\u0014\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00130\u00120\u0011H\u0016¢\u0006\u0004\b\u0014\u0010\u0015J\u001b\u0010\u0017\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00160\u00120\u0011H\u0016¢\u0006\u0004\b\u0017\u0010\u0015R\"\u0010\u0018\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00130\u00120\u00118\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0018\u0010\u0019R\"\u0010\u001b\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00130\u00120\u001a8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001b\u0010\u001cR.\u0010\u001d\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00160\u00120\u001a8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001d\u0010\u001c\u001a\u0004\b\u001e\u0010\u001f\"\u0004\b \u0010!R$\u0010%\u001a\u0012\u0012\u0004\u0012\u00020#0\"j\b\u0012\u0004\u0012\u00020#`$8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b%\u0010&R \u0010'\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020#0\u00120\u001a8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b'\u0010\u001c¨\u0006("}, d2 = {"Lcom/disney/cruise/disneycruise/db/helper/DclDatabaseHelper;", "Lcom/go/disney/flutter/helpers/DatabaseHelper;", "<init>", "()V", "", "getSpotLightItems", "Lcom/go/disney/disneycruise/onboard/remote/RemoteConfig;", "remoteConfig", "getItineraryItems", "(Lcom/go/disney/disneycruise/onboard/remote/RemoteConfig;)V", "", "deletedPlanFlutterId", "", "removeFavoritePlan", "(Ljava/lang/String;)Z", "favoritePlanFlutterId", "addFavoritePlan", "Landroidx/lifecycle/LiveData;", "", "Lcom/go/disney/disneycruise/onboard/content/feature/spotlight/vo/SpotlightItem;", "getSpotlightItemsList", "()Landroidx/lifecycle/LiveData;", "Lcom/go/disney/flutter/data/model/MyPlansFlutterData;", "getItineraryItemsList", "spotlightItemListRepoResult", "Landroidx/lifecycle/LiveData;", "Landroidx/lifecycle/MediatorLiveData;", "spotlightItemList", "Landroidx/lifecycle/MediatorLiveData;", "myPlansItemList", "getMyPlansItemList", "()Landroidx/lifecycle/MediatorLiveData;", "setMyPlansItemList", "(Landroidx/lifecycle/MediatorLiveData;)V", "Ljava/util/ArrayList;", "Lcom/disney/cruise/disneycruise/model/Plan;", "Lkotlin/collections/ArrayList;", "myPlansList", "Ljava/util/ArrayList;", "combinedPlans", "disney-dcl_release"}, k = 1, mv = {2, 1, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
@SourceDebugExtension({"SMAP\nDclDatabaseHelper.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DclDatabaseHelper.kt\ncom/disney/cruise/disneycruise/db/helper/DclDatabaseHelper\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,96:1\n1#2:97\n1557#3:98\n1628#3,3:99\n*S KotlinDebug\n*F\n+ 1 DclDatabaseHelper.kt\ncom/disney/cruise/disneycruise/db/helper/DclDatabaseHelper\n*L\n58#1:98\n58#1:99,3\n*E\n"})
public final class DclDatabaseHelper implements DatabaseHelper {
    private final MediatorLiveData<List<Plan>> combinedPlans;
    private MediatorLiveData<List<MyPlansFlutterData>> myPlansItemList;
    private final ArrayList<Plan> myPlansList;
    private MediatorLiveData<List<SpotlightItem>> spotlightItemList;
    private LiveData<List<SpotlightItem>> spotlightItemListRepoResult;

    public DclDatabaseHelper() {
        MutableLiveData mutableLiveData = new MutableLiveData();
        mutableLiveData.setValue(new ArrayList());
        this.spotlightItemListRepoResult = mutableLiveData;
        this.spotlightItemList = new MediatorLiveData<>();
        this.myPlansItemList = new MediatorLiveData<>();
        this.myPlansList = new ArrayList<>();
        this.combinedPlans = new MediatorLiveData<>();
    }

    public void getSpotLightItems() {
        DCLDatabase frontDB = DCLDatabaseManager.getInstance().getFrontDB();
        this.spotlightItemList.removeSource(this.spotlightItemListRepoResult);
        LiveData<List<SpotlightItem>> observableSpotlightItems = frontDB.voyageDaySpotlightDao().getObservableSpotlightItems(OnBoardDateUtils.formatCurrentLocalDate());
        this.spotlightItemListRepoResult = observableSpotlightItems;
        this.spotlightItemList.addSource(observableSpotlightItems, new DclDatabaseHelper$sam$androidx_lifecycle_Observer$0(new Function1() { // from class: com.disney.cruise.disneycruise.db.helper.DclDatabaseHelper$$ExternalSyntheticLambda3
            public final Object invoke(Object obj) {
                return DclDatabaseHelper.getSpotLightItems$lambda$1(this.f$0, (List) obj);
            }
        }));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit getSpotLightItems$lambda$1(DclDatabaseHelper dclDatabaseHelper, List list) {
        Intrinsics.checkNotNullParameter(list, "spotlightItems");
        dclDatabaseHelper.spotlightItemList.setValue(list);
        return Unit.INSTANCE;
    }

    public void getItineraryItems(final RemoteConfig remoteConfig) {
        Intrinsics.checkNotNullParameter(remoteConfig, "remoteConfig");
        DCLDatabase frontDB = DCLDatabaseManager.getInstance().getFrontDB();
        this.myPlansItemList.removeSource(this.combinedPlans);
        String localDateTime = DateUtils.formatLocalDateTime(OnBoardDateUtils.addTimeToCurrentDate(-TimeUnit.MINUTES.toMillis(5L)));
        String localDateTime2 = DateUtils.formatLocalDateTime(OnBoardDateUtils.getCurrentDate());
        LiveData<Plan> nextActivityLiveData = frontDB.itineraryDao().getNextActivityLiveData(localDateTime);
        LiveData<Plan> diningRotationLiveData = frontDB.itineraryDao().getDiningRotationLiveData(localDateTime2);
        final MediatorLiveData<List<Plan>> mediatorLiveData = this.combinedPlans;
        mediatorLiveData.addSource(nextActivityLiveData, new DclDatabaseHelper$sam$androidx_lifecycle_Observer$0(new Function1() { // from class: com.disney.cruise.disneycruise.db.helper.DclDatabaseHelper$$ExternalSyntheticLambda0
            public final Object invoke(Object obj) {
                return DclDatabaseHelper.getItineraryItems$lambda$6$lambda$3(this.f$0, (Plan) obj);
            }
        }));
        mediatorLiveData.addSource(diningRotationLiveData, new DclDatabaseHelper$sam$androidx_lifecycle_Observer$0(new Function1() { // from class: com.disney.cruise.disneycruise.db.helper.DclDatabaseHelper$$ExternalSyntheticLambda1
            public final Object invoke(Object obj) {
                return DclDatabaseHelper.getItineraryItems$lambda$6$lambda$5(mediatorLiveData, this, (Plan) obj);
            }
        }));
        this.myPlansItemList.addSource(this.combinedPlans, new DclDatabaseHelper$sam$androidx_lifecycle_Observer$0(new Function1() { // from class: com.disney.cruise.disneycruise.db.helper.DclDatabaseHelper$$ExternalSyntheticLambda2
            public final Object invoke(Object obj) {
                return DclDatabaseHelper.getItineraryItems$lambda$8(this.f$0, remoteConfig, (List) obj);
            }
        }));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit getItineraryItems$lambda$6$lambda$3(DclDatabaseHelper dclDatabaseHelper, Plan plan) {
        dclDatabaseHelper.myPlansList.clear();
        if (plan != null) {
            dclDatabaseHelper.myPlansList.add(plan);
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit getItineraryItems$lambda$6$lambda$5(MediatorLiveData mediatorLiveData, DclDatabaseHelper dclDatabaseHelper, Plan plan) {
        if (plan != null) {
            dclDatabaseHelper.myPlansList.add(plan);
        }
        mediatorLiveData.setValue(dclDatabaseHelper.myPlansList);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit getItineraryItems$lambda$8(DclDatabaseHelper dclDatabaseHelper, RemoteConfig remoteConfig, List list) {
        Intrinsics.checkNotNullParameter(list, "myPlansItems");
        MediatorLiveData<List<MyPlansFlutterData>> mediatorLiveData = dclDatabaseHelper.myPlansItemList;
        List list2 = list;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list2, 10));
        Iterator it = list2.iterator();
        while (it.hasNext()) {
            RemoteConfig remoteConfig2 = remoteConfig;
            arrayList.add(new MyPlansFlutterBuilder((Plan) it.next(), remoteConfig2, null, null, null, 28, null).build());
            remoteConfig = remoteConfig2;
        }
        mediatorLiveData.setValue(arrayList);
        return Unit.INSTANCE;
    }

    public boolean removeFavoritePlan(String deletedPlanFlutterId) {
        DCLDatabase frontDB = DCLDatabaseManager.getInstance().getFrontDB();
        RemindersManager.getInstance().removeReminder(frontDB.itineraryDao().getByScheduleId(deletedPlanFlutterId));
        frontDB.scheduleTimeDao().updateAsFavorite(deletedPlanFlutterId, false);
        frontDB.itineraryDao().deleteByScheduleId(deletedPlanFlutterId);
        return true;
    }

    public boolean addFavoritePlan(String favoritePlanFlutterId) {
        DCLDatabase frontDB = DCLDatabaseManager.getInstance().getFrontDB();
        Plan byScheduleId = frontDB.itineraryDao().getByScheduleId(favoritePlanFlutterId);
        if (frontDB.scheduleTimeDao().getScheduleTimeIdById(byScheduleId.getScheduleId()) == null || frontDB.itineraryDao().getByScheduleId(byScheduleId.getScheduleId()) != null) {
            return false;
        }
        frontDB.itineraryDao().insert(new ItineraryItem[]{byScheduleId});
        frontDB.scheduleTimeDao().updateAsFavorite(byScheduleId.getScheduleId(), true);
        RemindersManager.getInstance().addReminder(byScheduleId);
        return true;
    }

    public LiveData<List<SpotlightItem>> getSpotlightItemsList() {
        return this.spotlightItemList;
    }

    public LiveData<List<MyPlansFlutterData>> getItineraryItemsList() {
        return this.myPlansItemList;
    }
}
