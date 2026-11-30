package com.disney.wdpro.myplanrevamp.viewmodels;

import android.content.Context;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleObserver;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.OnLifecycleEvent;
import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelKt;
import com.baidu.mapapi.model.LatLng;
import com.disney.wdpro.facilityui.manager.FacilityUIManager;
import com.disney.wdpro.facilityui.maps.provider.MyPlanMapMarkerBean;
import com.disney.wdpro.facilityui.model.FinderItem;
import com.disney.wdpro.myplanrevamp.manager.MyPlanViewAssemble;
import com.disney.wdpro.myplanrevamp.model.MyPlanEditResponse;
import com.disney.wdpro.myplanrevamp.model.Plan;
import com.disney.wdpro.myplanrevamp.model.PlanItem;
import com.disney.wdpro.myplanrevamp.tracking.MyPlanTrackingConstants;
import com.disney.wdpro.myplanrevamp.tracking.MyPlanTrackingHelper;
import com.disney.wdpro.myplanrevamp.utlis.MyPlanListUtil;
import com.disney.wdpro.support.acp.ACPUtils;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.squareup.otto.StickyEventBus;
import com.squareup.otto.Subscribe;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
@NBSInstrumented
@Metadata(d1 = {"\u0000\u0096\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010!\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0003\u0018\u00002\u00020\u00012\u00020\u0002BA\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u0006\u0010\t\u001a\u00020\n\u0012\u0006\u0010\u000b\u001a\u00020\f\u0012\u0006\u0010\r\u001a\u00020\u000e\u0012\u0006\u0010\u000f\u001a\u00020\u0010¢\u0006\u0004\b\u0011\u0010\u0012J\b\u0010'\u001a\u00020 H\u0014J\u0010\u0010(\u001a\u00020 2\b\u0010)\u001a\u0004\u0018\u00010$J\u0016\u0010*\u001a\u00020 2\u0006\u0010+\u001a\u00020,2\u0006\u0010-\u001a\u00020,J\u0006\u0010.\u001a\u00020 J\b\u0010/\u001a\u00020 H\u0007J\b\u00100\u001a\u00020 H\u0007J\u0010\u00101\u001a\u00020 2\u0006\u00102\u001a\u000203H\u0007J\u0018\u00104\u001a\u00020 2\u000e\u00105\u001a\n\u0012\u0004\u0012\u000206\u0018\u00010\u0015H\u0002J\u0016\u00107\u001a\u00020 2\f\u00108\u001a\b\u0012\u0004\u0012\u00020\u00160\u0015H\u0002J$\u00109\u001a\b\u0012\u0004\u0012\u00020:0\u00152\u000e\u0010;\u001a\n\u0012\u0004\u0012\u000206\u0018\u00010\u0015H\u0082@¢\u0006\u0002\u0010<J\u001e\u0010=\u001a\b\u0012\u0004\u0012\u00020\u001c0\u00152\u000e\u0010>\u001a\n\u0012\u0004\u0012\u00020\u0016\u0018\u00010\u0015H\u0002J.\u0010?\u001a\b\u0012\u0004\u0012\u00020\u00160\u00152\u000e\u00108\u001a\n\u0012\u0004\u0012\u00020\u0016\u0018\u00010\u00152\u000e\u0010@\u001a\n\u0012\u0004\u0012\u00020:\u0018\u00010\u0015H\u0002J(\u0010A\u001a\u00020B2\u000e\u0010C\u001a\n\u0012\u0004\u0012\u00020\u0016\u0018\u00010\u00152\u000e\u0010D\u001a\n\u0012\u0004\u0012\u00020\u0016\u0018\u00010\u0015H\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\fX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u000eX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0010X\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\u0013\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00160\u00150\u0014X\u0082\u0004¢\u0006\u0002\n\u0000R\u001d\u0010\u0017\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00160\u00150\u00188F¢\u0006\u0006\u001a\u0004\b\u0019\u0010\u001aR\u001a\u0010\u001b\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001c0\u00150\u0014X\u0082\u0004¢\u0006\u0002\n\u0000R\u001d\u0010\u001d\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001c0\u00150\u00188F¢\u0006\u0006\u001a\u0004\b\u001e\u0010\u001aR\u0014\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020 0\u0014X\u0082\u0004¢\u0006\u0002\n\u0000R\u0017\u0010!\u001a\b\u0012\u0004\u0012\u00020 0\u0018¢\u0006\b\n\u0000\u001a\u0004\b\"\u0010\u001aR\u0010\u0010#\u001a\u0004\u0018\u00010$X\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010%\u001a\b\u0012\u0004\u0012\u00020\u00160&X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006E"}, d2 = {"Lcom/disney/wdpro/myplanrevamp/viewmodels/MyPlanMapListViewModel;", "Landroidx/lifecycle/ViewModel;", "Landroidx/lifecycle/LifecycleObserver;", "context", "Landroid/content/Context;", "eventBus", "Lcom/squareup/otto/StickyEventBus;", "facilityUIManager", "Lcom/disney/wdpro/facilityui/manager/FacilityUIManager;", "myPlanViewAssemble", "Lcom/disney/wdpro/myplanrevamp/manager/MyPlanViewAssemble;", "myPlanSharedViewModel", "Lcom/disney/wdpro/myplanrevamp/viewmodels/MyPlanSharedViewModel;", "acpUtils", "Lcom/disney/wdpro/support/acp/ACPUtils;", "myPlanTrackingHelper", "Lcom/disney/wdpro/myplanrevamp/tracking/MyPlanTrackingHelper;", "<init>", "(Landroid/content/Context;Lcom/squareup/otto/StickyEventBus;Lcom/disney/wdpro/facilityui/manager/FacilityUIManager;Lcom/disney/wdpro/myplanrevamp/manager/MyPlanViewAssemble;Lcom/disney/wdpro/myplanrevamp/viewmodels/MyPlanSharedViewModel;Lcom/disney/wdpro/support/acp/ACPUtils;Lcom/disney/wdpro/myplanrevamp/tracking/MyPlanTrackingHelper;)V", "_planItemList", "Landroidx/lifecycle/MutableLiveData;", "", "Lcom/disney/wdpro/myplanrevamp/model/PlanItem;", "planItemList", "Landroidx/lifecycle/LiveData;", "getPlanItemList", "()Landroidx/lifecycle/LiveData;", "_mapMarkerList", "Lcom/disney/wdpro/facilityui/maps/provider/MyPlanMapMarkerBean;", "mapMarkerList", "getMapMarkerList", "_needFinish", "", "needFinish", "getNeedFinish", "initialPlanInfo", "Lcom/disney/wdpro/myplanrevamp/model/Plan;", "initialPlanItems", "", "onCleared", "initPlanInfo", "plan", "moveItemDone", "startPosition", "", "toPosition", "onBackPressed", "onCreate", "onDestroy", "onMyPlanEditEvent", "event", "Lcom/disney/wdpro/myplanrevamp/manager/MyPlanViewAssemble$MyPlanEditPlanEvent;", "sortEditPlanServiceCall", "sortedPlanIds", "", "updateMapAndListData", "planItems", "fetchFinderItems", "Lcom/disney/wdpro/facilityui/model/FinderItem;", "facilityIds", "(Ljava/util/List;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "buildMapMarkerList", "planList", "buildPlanItemList", "facilityList", "checkIfListsAreEqual", "", "list1", "list2", "shdr-myplan-revamp-lib_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class MyPlanMapListViewModel extends ViewModel implements LifecycleObserver {
    private final MutableLiveData _mapMarkerList;
    private final MutableLiveData _needFinish;
    private final MutableLiveData _planItemList;
    private final ACPUtils acpUtils;
    private final Context context;
    private final StickyEventBus eventBus;
    private final FacilityUIManager facilityUIManager;
    private Plan initialPlanInfo;
    private final List<PlanItem> initialPlanItems;
    private final MyPlanSharedViewModel myPlanSharedViewModel;
    private final MyPlanTrackingHelper myPlanTrackingHelper;
    private final MyPlanViewAssemble myPlanViewAssemble;
    private final LiveData needFinish;

    /* JADX INFO: renamed from: com.disney.wdpro.myplanrevamp.viewmodels.MyPlanMapListViewModel$fetchFinderItems$2, reason: invalid class name */
    @Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001*\u00020\u0003H\n"}, d2 = {"<anonymous>", "", "Lcom/disney/wdpro/facilityui/model/FinderItem;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 0, 0}, xi = 48)
    @DebugMetadata(c = "com.disney.wdpro.myplanrevamp.viewmodels.MyPlanMapListViewModel$fetchFinderItems$2", f = "MyPlanMapListViewModel.kt", l = {}, m = "invokeSuspend")
    static final class AnonymousClass2 extends SuspendLambda implements Function2 {
        final /* synthetic */ List<String> $facilityIds;
        int label;
        final /* synthetic */ MyPlanMapListViewModel this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass2(List<String> list, MyPlanMapListViewModel myPlanMapListViewModel, Continuation continuation) {
            super(2, continuation);
            this.$facilityIds = list;
            this.this$0 = myPlanMapListViewModel;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return new AnonymousClass2(this.$facilityIds, this.this$0, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
            return ((AnonymousClass2) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) throws Throwable {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            List<String> list = this.$facilityIds;
            MyPlanMapListViewModel myPlanMapListViewModel = this.this$0;
            ArrayList arrayList = new ArrayList();
            for (String str : list) {
                FinderItem finderItemBuildFacilityForVirtualAAPId = Intrinsics.areEqual(str, MyPlanListUtil.VIRTUAL_MULTIPLE_AAP) ? MyPlanListUtil.INSTANCE.buildFacilityForVirtualAAPId(myPlanMapListViewModel.acpUtils) : myPlanMapListViewModel.facilityUIManager.getFinderItem(str);
                if (finderItemBuildFacilityForVirtualAAPId != null) {
                    arrayList.add(finderItemBuildFacilityForVirtualAAPId);
                }
            }
            return arrayList;
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.myplanrevamp.viewmodels.MyPlanMapListViewModel$updateMapAndListData$1, reason: invalid class name */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 0, 0}, xi = 48)
    @DebugMetadata(c = "com.disney.wdpro.myplanrevamp.viewmodels.MyPlanMapListViewModel$updateMapAndListData$1", f = "MyPlanMapListViewModel.kt", l = {116}, m = "invokeSuspend")
    static final class AnonymousClass1 extends SuspendLambda implements Function2 {
        final /* synthetic */ List<PlanItem> $planItems;
        int label;
        final /* synthetic */ MyPlanMapListViewModel this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass1(List<PlanItem> list, MyPlanMapListViewModel myPlanMapListViewModel, Continuation continuation) {
            super(2, continuation);
            this.$planItems = list;
            this.this$0 = myPlanMapListViewModel;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return new AnonymousClass1(this.$planItems, this.this$0, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
            return ((AnonymousClass1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) throws Throwable {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                List<PlanItem> list = this.$planItems;
                ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
                Iterator<T> it = list.iterator();
                while (it.hasNext()) {
                    arrayList.add(((PlanItem) it.next()).getFacilityId());
                }
                List listDistinct = CollectionsKt.distinct(arrayList);
                MyPlanMapListViewModel myPlanMapListViewModel = this.this$0;
                this.label = 1;
                obj = myPlanMapListViewModel.fetchFinderItems(listDistinct, this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            List listBuildPlanItemList = this.this$0.buildPlanItemList(this.$planItems, (List) obj);
            this.this$0._mapMarkerList.setValue(this.this$0.buildMapMarkerList(listBuildPlanItemList));
            this.this$0._planItemList.setValue(listBuildPlanItemList);
            return Unit.INSTANCE;
        }
    }

    @Inject
    public MyPlanMapListViewModel(Context context, StickyEventBus eventBus, FacilityUIManager facilityUIManager, MyPlanViewAssemble myPlanViewAssemble, MyPlanSharedViewModel myPlanSharedViewModel, ACPUtils acpUtils, MyPlanTrackingHelper myPlanTrackingHelper) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(eventBus, "eventBus");
        Intrinsics.checkNotNullParameter(facilityUIManager, "facilityUIManager");
        Intrinsics.checkNotNullParameter(myPlanViewAssemble, "myPlanViewAssemble");
        Intrinsics.checkNotNullParameter(myPlanSharedViewModel, "myPlanSharedViewModel");
        Intrinsics.checkNotNullParameter(acpUtils, "acpUtils");
        Intrinsics.checkNotNullParameter(myPlanTrackingHelper, "myPlanTrackingHelper");
        this.context = context;
        this.eventBus = eventBus;
        this.facilityUIManager = facilityUIManager;
        this.myPlanViewAssemble = myPlanViewAssemble;
        this.myPlanSharedViewModel = myPlanSharedViewModel;
        this.acpUtils = acpUtils;
        this.myPlanTrackingHelper = myPlanTrackingHelper;
        this._planItemList = new MutableLiveData();
        this._mapMarkerList = new MutableLiveData();
        MutableLiveData mutableLiveData = new MutableLiveData();
        this._needFinish = mutableLiveData;
        this.needFinish = mutableLiveData;
        this.initialPlanItems = new ArrayList();
        eventBus.register(this);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final List<MyPlanMapMarkerBean> buildMapMarkerList(List<PlanItem> planList) {
        if (planList == null) {
            return CollectionsKt.emptyList();
        }
        ArrayList arrayList = new ArrayList();
        for (PlanItem planItem : planList) {
            FinderItem finderItem = planItem.getFinderItem();
            MyPlanMapMarkerBean myPlanMapMarkerBean = finderItem != null ? new MyPlanMapMarkerBean(String.valueOf(planItem.getIndex()), new LatLng(finderItem.getLatitude(), finderItem.getLongitude()), finderItem) : null;
            if (myPlanMapMarkerBean != null) {
                arrayList.add(myPlanMapMarkerBean);
            }
        }
        return arrayList;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final List<PlanItem> buildPlanItemList(List<PlanItem> planItems, List<? extends FinderItem> facilityList) {
        ArrayList arrayList = new ArrayList();
        if (planItems != null) {
            int i = 0;
            for (PlanItem planItem : planItems) {
                if (facilityList != null) {
                    for (FinderItem finderItem : facilityList) {
                        if (StringsKt.equals(planItem.getFacilityId(), finderItem.getId(), true)) {
                            i++;
                            planItem.setFinderItem(finderItem);
                            planItem.setIndex(i);
                            arrayList.add(planItem);
                        }
                    }
                }
            }
        }
        return arrayList;
    }

    private final boolean checkIfListsAreEqual(List<PlanItem> list1, List<PlanItem> list2) {
        List<PlanItem> list;
        List<PlanItem> list3 = list1;
        if (list3 == null || list3.isEmpty() || (list = list2) == null || list.isEmpty()) {
            return false;
        }
        ArrayList arrayList = new ArrayList();
        arrayList.clear();
        int size = list3.size();
        for (int i = 0; i < size; i++) {
            if (i <= list2.size() - 1) {
                arrayList.add(Boolean.valueOf(Intrinsics.areEqual(list1.get(i).getCardId(), list2.get(i).getCardId())));
            }
        }
        return arrayList.contains(Boolean.FALSE);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object fetchFinderItems(List<String> list, Continuation continuation) {
        List<String> list2 = list;
        return (list2 == null || list2.isEmpty()) ? CollectionsKt.emptyList() : BuildersKt.withContext(Dispatchers.getIO(), new AnonymousClass2(list, this, null), continuation);
    }

    private final void sortEditPlanServiceCall(List<String> sortedPlanIds) {
        Plan plan;
        List<String> list = sortedPlanIds;
        if (list == null || list.isEmpty() || (plan = this.initialPlanInfo) == null) {
            return;
        }
        MyPlanViewAssemble myPlanViewAssemble = this.myPlanViewAssemble;
        String id = plan.getId();
        if (id == null) {
            id = "";
        }
        String planVersion = plan.getPlanVersion();
        if (planVersion == null) {
            planVersion = "";
        }
        String planDate = plan.getPlanDate();
        myPlanViewAssemble.postEditPlan(id, planVersion, planDate == null ? "" : planDate, sortedPlanIds, CollectionsKt.emptyList());
    }

    private final void updateMapAndListData(List<PlanItem> planItems) {
        BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), Dispatchers.getMain(), null, new AnonymousClass1(planItems, this, null), 2, null);
    }

    public final LiveData getMapMarkerList() {
        return this._mapMarkerList;
    }

    public final LiveData getNeedFinish() {
        return this.needFinish;
    }

    public final LiveData getPlanItemList() {
        return this._planItemList;
    }

    public final void initPlanInfo(Plan plan) {
        List<PlanItem> planItems;
        if (plan == null || (planItems = plan.getPlanItems()) == null || planItems.isEmpty()) {
            return;
        }
        this.initialPlanInfo = plan;
        this.initialPlanItems.clear();
        this.initialPlanItems.addAll(plan.getPlanItems());
        updateMapAndListData(this.initialPlanItems);
    }

    public final void moveItemDone(int startPosition, int toPosition) {
        List<PlanItem> arrayList;
        if (startPosition < 0 || toPosition < 0) {
            return;
        }
        List list = (List) this._planItemList.getValue();
        if (list == null || (arrayList = CollectionsKt.toMutableList((Collection) list)) == null) {
            arrayList = new ArrayList<>();
        }
        arrayList.add(toPosition, arrayList.remove(startPosition));
        updateMapAndListData(arrayList);
        this.myPlanTrackingHelper.trackingCTAClickEvent(MyPlanTrackingConstants.LIST_ITEM_MOVE_CAT_NAME, "map");
    }

    public final void onBackPressed() {
        ArrayList arrayList;
        if (!checkIfListsAreEqual(this.initialPlanItems, (List) this._planItemList.getValue())) {
            this._needFinish.setValue(Unit.INSTANCE);
            return;
        }
        List list = (List) this._planItemList.getValue();
        if (list != null) {
            arrayList = new ArrayList();
            Iterator it = list.iterator();
            while (it.hasNext()) {
                String cardId = ((PlanItem) it.next()).getCardId();
                if (cardId != null) {
                    arrayList.add(cardId);
                }
            }
        } else {
            arrayList = null;
        }
        sortEditPlanServiceCall(arrayList);
    }

    @Override // androidx.lifecycle.ViewModel
    protected void onCleared() {
        super.onCleared();
        this.eventBus.unregister(this);
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_CREATE)
    public void onCreate() {
        this.myPlanTrackingHelper.trackingMyPlanMapListPageViewEvent();
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_DESTROY)
    public final void onDestroy() {
    }

    @Subscribe
    public final void onMyPlanEditEvent(MyPlanViewAssemble.MyPlanEditPlanEvent event) {
        Intrinsics.checkNotNullParameter(event, "event");
        this._needFinish.setValue(Unit.INSTANCE);
        this.myPlanSharedViewModel.getEditPlanListSortEvent().setValue(event.isSuccess() ? event.getPayload() : new MyPlanEditResponse(null));
    }
}
