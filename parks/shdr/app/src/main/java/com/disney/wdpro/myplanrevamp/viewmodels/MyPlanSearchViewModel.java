package com.disney.wdpro.myplanrevamp.viewmodels;

import android.app.Application;
import android.content.Context;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleObserver;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MediatorLiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.OnLifecycleEvent;
import androidx.lifecycle.ViewModelKt;
import com.disney.wdpro.facility.dao.ScheduleDAO;
import com.disney.wdpro.facilityui.manager.FacilitySearchManager;
import com.disney.wdpro.facilityui.manager.FacilityUIManager;
import com.disney.wdpro.facilityui.maps.FinderInfoWindowDialogFragment;
import com.disney.wdpro.facilityui.model.FacilitySearchBean;
import com.disney.wdpro.facilityui.model.FacilitySearchHotWordResponse;
import com.disney.wdpro.facilityui.model.FacilitySearchListResponse;
import com.disney.wdpro.facilityui.model.SearchFacilityInfo;
import com.disney.wdpro.facilityui.util.FinderUtils;
import com.disney.wdpro.myplanrevamp.page_param.MyPlanSearchPageParam;
import com.disney.wdpro.myplanrevamp.tracking.MyPlanTrackingHelper;
import com.disney.wdpro.park.fragments.MyFavoriteFragment;
import com.disney.wdpro.support.acp.ACPUtils;
import com.disney.wdpro.support.acp.model.AddListPageConfig;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.squareup.otto.StickyEventBus;
import com.squareup.otto.Subscribe;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.Pair;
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
@Metadata(d1 = {"\u0000ä\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0010!\n\u0002\b\u0004\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u00002\u00020\u00012\u00020\u0002BI\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u0006\u0010\t\u001a\u00020\n\u0012\u0006\u0010\u000b\u001a\u00020\f\u0012\u0006\u0010\r\u001a\u00020\u000e\u0012\u0006\u0010\u000f\u001a\u00020\u0010\u0012\u0006\u0010\u0011\u001a\u00020\u0012¢\u0006\u0004\b\u0013\u0010\u0014J\b\u0010P\u001a\u00020QH\u0014J\b\u0010R\u001a\u00020QH\u0007J&\u0010S\u001a\u00020Q2\u000e\u0010T\u001a\n\u0012\u0004\u0012\u00020\u0016\u0018\u00010\u001c2\u000e\u0010U\u001a\n\u0012\u0004\u0012\u00020\u0016\u0018\u00010\u001cJ\u000e\u0010V\u001a\u00020Q2\u0006\u0010W\u001a\u00020\"J\u0012\u0010X\u001a\u00020Q2\b\u0010Y\u001a\u0004\u0018\u00010ZH\u0007J\u0010\u0010[\u001a\u00020Q2\u0006\u0010\\\u001a\u00020]H\u0007J\u0012\u0010^\u001a\u00020Q2\b\u0010_\u001a\u0004\u0018\u00010`H\u0007J\u000e\u0010a\u001a\u00020Q2\u0006\u0010b\u001a\u00020cJ\u0010\u0010d\u001a\u00020Q2\b\u0010e\u001a\u0004\u0018\u00010\u0016J\u0016\u0010f\u001a\u00020Q2\u0006\u0010g\u001a\u00020*2\u0006\u0010h\u001a\u00020=J\u0018\u0010i\u001a\u00020Q2\u000e\u0010j\u001a\n\u0012\u0004\u0012\u00020*\u0018\u00010\u001cH\u0002J\u0016\u0010k\u001a\u00020Q2\f\u0010l\u001a\b\u0012\u0004\u0012\u00020m0\u001cH\u0002J$\u0010n\u001a\b\u0012\u0004\u0012\u0002090\u001c2\u000e\u0010o\u001a\n\u0012\u0004\u0012\u00020\u0016\u0018\u00010\u001cH\u0082@¢\u0006\u0002\u0010pJ\u0010\u0010q\u001a\u00020\"2\u0006\u0010r\u001a\u00020\u0016H\u0002J\u0010\u0010s\u001a\u00020\"2\u0006\u0010r\u001a\u00020\u0016H\u0002J\u0018\u0010t\u001a\u00020Q2\u0006\u0010g\u001a\u00020*2\u0006\u0010h\u001a\u00020=H\u0002R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\fX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u000eX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0010X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0012X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0015\u001a\u00020\u0016X\u0086D¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018R0\u0010\u0019\u001a$\u0012 \u0012\u001e\u0012\f\u0012\n\u0012\u0004\u0012\u00020\u0016\u0018\u00010\u001c\u0012\f\u0012\n\u0012\u0004\u0012\u00020\u0016\u0018\u00010\u001c0\u001b0\u001aX\u0082\u0004¢\u0006\u0002\n\u0000R3\u0010\u001d\u001a$\u0012 \u0012\u001e\u0012\f\u0012\n\u0012\u0004\u0012\u00020\u0016\u0018\u00010\u001c\u0012\f\u0012\n\u0012\u0004\u0012\u00020\u0016\u0018\u00010\u001c0\u001b0\u001e¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010 R\u0014\u0010!\u001a\b\u0012\u0004\u0012\u00020\"0\u001aX\u0082\u0004¢\u0006\u0002\n\u0000R\u0017\u0010#\u001a\b\u0012\u0004\u0012\u00020\"0\u001e¢\u0006\b\n\u0000\u001a\u0004\b$\u0010 R\u001a\u0010%\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020&0\u001c0\u001aX\u0082\u0004¢\u0006\u0002\n\u0000R\u001d\u0010'\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020&0\u001c0\u001e¢\u0006\b\n\u0000\u001a\u0004\b(\u0010 R\u001c\u0010)\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020*\u0018\u00010\u001c0\u001aX\u0082\u0004¢\u0006\u0002\n\u0000R\u001f\u0010+\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020*\u0018\u00010\u001c0\u001e¢\u0006\b\n\u0000\u001a\u0004\b,\u0010 R\u0014\u0010-\u001a\b\u0012\u0004\u0012\u00020\"0\u001aX\u0082\u0004¢\u0006\u0002\n\u0000R\u0017\u0010.\u001a\b\u0012\u0004\u0012\u00020\"0\u001e¢\u0006\b\n\u0000\u001a\u0004\b/\u0010 R \u00100\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0016\u0012\u0004\u0012\u0002030201X\u0082\u0004¢\u0006\u0002\n\u0000R,\u00104\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0016\u0012\u0004\u0012\u000203020\u001eX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b5\u0010 \"\u0004\b6\u00107R\u0014\u00108\u001a\b\u0012\u0004\u0012\u0002090\u001aX\u0082\u0004¢\u0006\u0002\n\u0000R\u0017\u0010:\u001a\b\u0012\u0004\u0012\u0002090\u001e¢\u0006\b\n\u0000\u001a\u0004\b;\u0010 R\u0014\u0010<\u001a\b\u0012\u0004\u0012\u00020=0\u001aX\u0082\u0004¢\u0006\u0002\n\u0000R\u0017\u0010>\u001a\b\u0012\u0004\u0012\u00020=0\u001e¢\u0006\b\n\u0000\u001a\u0004\b?\u0010 R\u000e\u0010@\u001a\u00020AX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010B\u001a\u00020=8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\bC\u0010DR\u0014\u0010E\u001a\u00020F8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\bG\u0010HR\u0014\u0010I\u001a\b\u0012\u0004\u0012\u00020\u00160JX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010K\u001a\b\u0012\u0004\u0012\u00020\u00160JX\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010L\u001a\u0004\u0018\u00010\u0016X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010M\u001a\u0004\u0018\u00010\u0016X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010N\u001a\u00020OX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006u"}, d2 = {"Lcom/disney/wdpro/myplanrevamp/viewmodels/MyPlanSearchViewModel;", "Landroidx/lifecycle/AndroidViewModel;", "Landroidx/lifecycle/LifecycleObserver;", "context", "Landroid/content/Context;", "acpUtils", "Lcom/disney/wdpro/support/acp/ACPUtils;", "facilityUIManager", "Lcom/disney/wdpro/facilityui/manager/FacilityUIManager;", "facilitySearchManager", "Lcom/disney/wdpro/facilityui/manager/FacilitySearchManager;", "eventBus", "Lcom/squareup/otto/StickyEventBus;", "scheduleDAO", "Lcom/disney/wdpro/facility/dao/ScheduleDAO;", "sharedViewModel", "Lcom/disney/wdpro/myplanrevamp/viewmodels/MyPlanSharedViewModel;", "myPlanTrackingHelper", "Lcom/disney/wdpro/myplanrevamp/tracking/MyPlanTrackingHelper;", "<init>", "(Landroid/content/Context;Lcom/disney/wdpro/support/acp/ACPUtils;Lcom/disney/wdpro/facilityui/manager/FacilityUIManager;Lcom/disney/wdpro/facilityui/manager/FacilitySearchManager;Lcom/squareup/otto/StickyEventBus;Lcom/disney/wdpro/facility/dao/ScheduleDAO;Lcom/disney/wdpro/myplanrevamp/viewmodels/MyPlanSharedViewModel;Lcom/disney/wdpro/myplanrevamp/tracking/MyPlanTrackingHelper;)V", "searchBusinessType", "", "getSearchBusinessType", "()Ljava/lang/String;", "_showSearchFragment", "Landroidx/lifecycle/MutableLiveData;", "Lkotlin/Pair;", "", "showSearchFragment", "Landroidx/lifecycle/LiveData;", "getShowSearchFragment", "()Landroidx/lifecycle/LiveData;", "_needHideSearchFragment", "", "needHideSearchFragment", "getNeedHideSearchFragment", "_searchHotWordBean", "Lcom/disney/wdpro/facilityui/model/SearchHotWordBean;", "searchHotWordBean", "getSearchHotWordBean", "_searchFacilityList", "Lcom/disney/wdpro/myplanrevamp/viewmodels/MyPlanSearchFinderItemModel;", "searchFacilityList", "getSearchFacilityList", "_maximumAddLimitToast", "maximumAddLimitToast", "getMaximumAddLimitToast", "_facilityFacets", "Landroidx/lifecycle/MediatorLiveData;", "Lcom/google/common/collect/ArrayListMultimap;", "Lcom/disney/wdpro/facility/model/FacilityFacet;", FinderInfoWindowDialogFragment.FACILITY_FACETS, "getFacilityFacets", "setFacilityFacets", "(Landroidx/lifecycle/LiveData;)V", "_updateAddListItemCheckedStatus", "Lcom/disney/wdpro/facilityui/model/FinderItem;", "updateAddListItemCheckedStatus", "getUpdateAddListItemCheckedStatus", "_updateCheckTotal", "", "updateCheckTotal", "getUpdateCheckTotal", "appContext", "Landroid/app/Application;", "maximumAddLimit", "getMaximumAddLimit", "()I", "searchResultsTime", "", "getSearchResultsTime", "()F", "selectedFacilityIds", "", "addedFacilityIds", "planDate", "currentSearchContent", "searchStartTime", "", "onCleared", "", "onCreate", "setShowSearchFragment", "checkedFacilityIds", "addedIds", "setHideSearchFragment", "isHideSearchFragment", "onFacilitySearchHotWordResponseEvent", "searchHotWordResponseEvent", "Lcom/disney/wdpro/facilityui/manager/FacilitySearchManager$FacilitySearchHotWordResponseEvent;", "onFacilitySearchListResponseEvent", "searchListResponseEvent", "Lcom/disney/wdpro/facilityui/manager/FacilitySearchManager$FacilitySearchListResponseEvent;", "onGroupedFacilityFacet", "event", "Lcom/disney/wdpro/facilityui/manager/FacilityUIManager$GroupedFacilityFacetQueryEvent;", "initData", "param", "Lcom/disney/wdpro/myplanrevamp/page_param/MyPlanSearchPageParam;", "callSearchService", "query", "setSelectedInterestedFacility", "selectedFinderItem", MyFavoriteFragment.MY_FAVORITE_FRAGMENT_POSITION, "updateSearchFacilityList", "updatedList", "handleSearchData", "searchList", "Lcom/disney/wdpro/facilityui/model/SearchFacilityInfo;", "fetchFinderItems", "facilityIds", "(Ljava/util/List;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "isSelected", "facilityId", "isAddedPlan", "trackSearchResultCheckEvent", "shdr-myplan-revamp-lib_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class MyPlanSearchViewModel extends AndroidViewModel implements LifecycleObserver {
    private final MediatorLiveData _facilityFacets;
    private final MutableLiveData _maximumAddLimitToast;
    private final MutableLiveData _needHideSearchFragment;
    private final MutableLiveData _searchFacilityList;
    private final MutableLiveData _searchHotWordBean;
    private final MutableLiveData _showSearchFragment;
    private final MutableLiveData _updateAddListItemCheckedStatus;
    private final MutableLiveData _updateCheckTotal;
    private final ACPUtils acpUtils;
    private final List<String> addedFacilityIds;
    private final Application appContext;
    private String currentSearchContent;
    private final StickyEventBus eventBus;
    private LiveData facilityFacets;
    private final FacilitySearchManager facilitySearchManager;
    private final FacilityUIManager facilityUIManager;
    private final LiveData maximumAddLimitToast;
    private final MyPlanTrackingHelper myPlanTrackingHelper;
    private final LiveData needHideSearchFragment;
    private String planDate;
    private final ScheduleDAO scheduleDAO;
    private final String searchBusinessType;
    private final LiveData searchFacilityList;
    private final LiveData searchHotWordBean;
    private long searchStartTime;
    private final List<String> selectedFacilityIds;
    private final MyPlanSharedViewModel sharedViewModel;
    private final LiveData showSearchFragment;
    private final LiveData updateAddListItemCheckedStatus;
    private final LiveData updateCheckTotal;

    /* JADX INFO: renamed from: com.disney.wdpro.myplanrevamp.viewmodels.MyPlanSearchViewModel$fetchFinderItems$2, reason: invalid class name */
    @Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001*\u00020\u0003H\n"}, d2 = {"<anonymous>", "", "Lcom/disney/wdpro/facilityui/model/FinderItem;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 0, 0}, xi = 48)
    @DebugMetadata(c = "com.disney.wdpro.myplanrevamp.viewmodels.MyPlanSearchViewModel$fetchFinderItems$2", f = "MyPlanSearchViewModel.kt", l = {}, m = "invokeSuspend")
    static final class AnonymousClass2 extends SuspendLambda implements Function2 {
        final /* synthetic */ List<String> $facilityIds;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass2(List<String> list, Continuation continuation) {
            super(2, continuation);
            this.$facilityIds = list;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return MyPlanSearchViewModel.this.new AnonymousClass2(this.$facilityIds, continuation);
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
            return FinderUtils.INSTANCE.filterFacilitiesWithRemoteConfig(MyPlanSearchViewModel.this.appContext, MyPlanSearchViewModel.this.facilityUIManager.getFinderItemsByIds(this.$facilityIds));
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.myplanrevamp.viewmodels.MyPlanSearchViewModel$handleSearchData$1, reason: invalid class name */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 0, 0}, xi = 48)
    @DebugMetadata(c = "com.disney.wdpro.myplanrevamp.viewmodels.MyPlanSearchViewModel$handleSearchData$1", f = "MyPlanSearchViewModel.kt", l = {193, 194}, m = "invokeSuspend")
    static final class AnonymousClass1 extends SuspendLambda implements Function2 {
        final /* synthetic */ List<SearchFacilityInfo> $searchList;
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        int label;
        final /* synthetic */ MyPlanSearchViewModel this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass1(List<SearchFacilityInfo> list, MyPlanSearchViewModel myPlanSearchViewModel, Continuation continuation) {
            super(2, continuation);
            this.$searchList = list;
            this.this$0 = myPlanSearchViewModel;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return new AnonymousClass1(this.$searchList, this.this$0, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
            return ((AnonymousClass1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Code duplicated, block: B:30:0x00ab  */
        /* JADX WARN: Code duplicated, block: B:38:0x00fc  */
        /* JADX WARN: Code duplicated, block: B:40:0x010f  */
        /* JADX WARN: Code restructure failed: missing block: B:25:0x0098, code lost:
        
            if (r1 == r0) goto L32;
         */
        /* JADX WARN: Code restructure failed: missing block: B:31:0x00d9, code lost:
        
            if (r8 == r0) goto L32;
         */
        /* JADX WARN: Code restructure failed: missing block: B:32:0x00db, code lost:
        
            return r0;
         */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:31:0x00d9 -> B:33:0x00dc). Please report as a decompilation issue!!! */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r16) throws java.lang.Throwable {
            /*
                Method dump skipped, instruction units count: 308
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: com.disney.wdpro.myplanrevamp.viewmodels.MyPlanSearchViewModel.AnonymousClass1.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    @Inject
    public MyPlanSearchViewModel(Context context, ACPUtils acpUtils, FacilityUIManager facilityUIManager, FacilitySearchManager facilitySearchManager, StickyEventBus eventBus, ScheduleDAO scheduleDAO, MyPlanSharedViewModel sharedViewModel, MyPlanTrackingHelper myPlanTrackingHelper) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(acpUtils, "acpUtils");
        Intrinsics.checkNotNullParameter(facilityUIManager, "facilityUIManager");
        Intrinsics.checkNotNullParameter(facilitySearchManager, "facilitySearchManager");
        Intrinsics.checkNotNullParameter(eventBus, "eventBus");
        Intrinsics.checkNotNullParameter(scheduleDAO, "scheduleDAO");
        Intrinsics.checkNotNullParameter(sharedViewModel, "sharedViewModel");
        Intrinsics.checkNotNullParameter(myPlanTrackingHelper, "myPlanTrackingHelper");
        Context applicationContext = context.getApplicationContext();
        Intrinsics.checkNotNull(applicationContext, "null cannot be cast to non-null type android.app.Application");
        super((Application) applicationContext);
        this.acpUtils = acpUtils;
        this.facilityUIManager = facilityUIManager;
        this.facilitySearchManager = facilitySearchManager;
        this.eventBus = eventBus;
        this.scheduleDAO = scheduleDAO;
        this.sharedViewModel = sharedViewModel;
        this.myPlanTrackingHelper = myPlanTrackingHelper;
        this.searchBusinessType = "MYPLAN";
        MutableLiveData mutableLiveData = new MutableLiveData();
        this._showSearchFragment = mutableLiveData;
        this.showSearchFragment = mutableLiveData;
        MutableLiveData mutableLiveData2 = new MutableLiveData();
        this._needHideSearchFragment = mutableLiveData2;
        this.needHideSearchFragment = mutableLiveData2;
        MutableLiveData mutableLiveData3 = new MutableLiveData();
        this._searchHotWordBean = mutableLiveData3;
        this.searchHotWordBean = mutableLiveData3;
        MutableLiveData mutableLiveData4 = new MutableLiveData();
        this._searchFacilityList = mutableLiveData4;
        this.searchFacilityList = mutableLiveData4;
        MutableLiveData mutableLiveData5 = new MutableLiveData();
        this._maximumAddLimitToast = mutableLiveData5;
        this.maximumAddLimitToast = mutableLiveData5;
        MediatorLiveData mediatorLiveData = new MediatorLiveData();
        this._facilityFacets = mediatorLiveData;
        this.facilityFacets = mediatorLiveData;
        MutableLiveData mutableLiveData6 = new MutableLiveData();
        this._updateAddListItemCheckedStatus = mutableLiveData6;
        this.updateAddListItemCheckedStatus = mutableLiveData6;
        MutableLiveData mutableLiveData7 = new MutableLiveData();
        this._updateCheckTotal = mutableLiveData7;
        this.updateCheckTotal = mutableLiveData7;
        this.appContext = getApplication();
        this.selectedFacilityIds = new ArrayList();
        this.addedFacilityIds = new ArrayList();
        eventBus.register(this);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object fetchFinderItems(List<String> list, Continuation continuation) {
        List<String> list2 = list;
        return (list2 == null || list2.isEmpty()) ? CollectionsKt.emptyList() : BuildersKt.withContext(Dispatchers.getIO(), new AnonymousClass2(list, null), continuation);
    }

    private final int getMaximumAddLimit() {
        Integer itemCountLimit;
        AddListPageConfig addListPageConfig = this.acpUtils.getAddListPageConfig();
        if (addListPageConfig == null || (itemCountLimit = addListPageConfig.getItemCountLimit()) == null) {
            return 30;
        }
        return itemCountLimit.intValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final float getSearchResultsTime() {
        return (float) ((System.currentTimeMillis() - this.searchStartTime) / 1000.0d);
    }

    private final void handleSearchData(List<SearchFacilityInfo> searchList) {
        BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), null, null, new AnonymousClass1(searchList, this, null), 3, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean isAddedPlan(String facilityId) {
        List<String> list = this.addedFacilityIds;
        if ((list instanceof Collection) && list.isEmpty()) {
            return false;
        }
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            if (StringsKt.equals((String) it.next(), facilityId, true)) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean isSelected(String facilityId) {
        List<String> list = this.selectedFacilityIds;
        if ((list instanceof Collection) && list.isEmpty()) {
            return false;
        }
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            if (StringsKt.equals((String) it.next(), facilityId, true)) {
                return true;
            }
        }
        return false;
    }

    private final void trackSearchResultCheckEvent(MyPlanSearchFinderItemModel selectedFinderItem, int position) {
        List list = (List) this._searchFacilityList.getValue();
        int size = list != null ? list.size() : 0;
        MyPlanTrackingHelper myPlanTrackingHelper = this.myPlanTrackingHelper;
        String str = this.currentSearchContent;
        String id = selectedFinderItem.getFinderItem().getId();
        Intrinsics.checkNotNullExpressionValue(id, "getId(...)");
        myPlanTrackingHelper.trackSearchResultCheckEvent(str, position, size, id, selectedFinderItem.getFinderItem().getType().getType(), selectedFinderItem.isSelected());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void updateSearchFacilityList(List<MyPlanSearchFinderItemModel> updatedList) {
        this._searchFacilityList.setValue(updatedList);
        this._updateCheckTotal.setValue(Integer.valueOf(CollectionsKt.distinct(this.selectedFacilityIds).size()));
    }

    public final void callSearchService(String query) {
        String str;
        if (query == null || query.length() == 0 || (str = this.planDate) == null || str.length() == 0) {
            return;
        }
        this.sharedViewModel.getShowLoadingDialog().setValue(Boolean.TRUE);
        this.searchStartTime = System.currentTimeMillis();
        this.currentSearchContent = query;
        FacilitySearchManager facilitySearchManager = this.facilitySearchManager;
        String str2 = this.searchBusinessType;
        String str3 = this.planDate;
        Intrinsics.checkNotNull(str3);
        facilitySearchManager.getSearchList(str2, query, str3);
    }

    public final LiveData getFacilityFacets() {
        return this.facilityFacets;
    }

    public final LiveData getMaximumAddLimitToast() {
        return this.maximumAddLimitToast;
    }

    public final LiveData getNeedHideSearchFragment() {
        return this.needHideSearchFragment;
    }

    public final String getSearchBusinessType() {
        return this.searchBusinessType;
    }

    public final LiveData getSearchFacilityList() {
        return this.searchFacilityList;
    }

    public final LiveData getSearchHotWordBean() {
        return this.searchHotWordBean;
    }

    public final LiveData getShowSearchFragment() {
        return this.showSearchFragment;
    }

    public final LiveData getUpdateAddListItemCheckedStatus() {
        return this.updateAddListItemCheckedStatus;
    }

    public final LiveData getUpdateCheckTotal() {
        return this.updateCheckTotal;
    }

    public final void initData(MyPlanSearchPageParam param) {
        Intrinsics.checkNotNullParameter(param, "param");
        this.selectedFacilityIds.clear();
        this.addedFacilityIds.clear();
        this.planDate = param.getPlanDate();
        List<String> selectedFacilityIds = param.getSelectedFacilityIds();
        if (selectedFacilityIds != null && !selectedFacilityIds.isEmpty()) {
            List<String> list = this.selectedFacilityIds;
            List<String> selectedFacilityIds2 = param.getSelectedFacilityIds();
            Intrinsics.checkNotNull(selectedFacilityIds2);
            list.addAll(selectedFacilityIds2);
        }
        List<String> addedFacilityIds = param.getAddedFacilityIds();
        if (addedFacilityIds == null || addedFacilityIds.isEmpty()) {
            return;
        }
        List<String> list2 = this.addedFacilityIds;
        List<String> addedFacilityIds2 = param.getAddedFacilityIds();
        Intrinsics.checkNotNull(addedFacilityIds2);
        list2.addAll(addedFacilityIds2);
    }

    @Override // androidx.lifecycle.ViewModel
    protected void onCleared() {
        super.onCleared();
        this.eventBus.unregister(this);
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_CREATE)
    public void onCreate() {
        this._maximumAddLimitToast.setValue(Boolean.FALSE);
        updateSearchFacilityList(null);
        this.facilitySearchManager.getSearchHotWord(this.searchBusinessType);
    }

    @Subscribe
    public final void onFacilitySearchHotWordResponseEvent(FacilitySearchManager.FacilitySearchHotWordResponseEvent searchHotWordResponseEvent) {
        FacilitySearchHotWordResponse payload;
        this._searchHotWordBean.setValue((searchHotWordResponseEvent == null || (payload = searchHotWordResponseEvent.getPayload()) == null) ? null : payload.getData());
    }

    @Subscribe
    public final void onFacilitySearchListResponseEvent(FacilitySearchManager.FacilitySearchListResponseEvent searchListResponseEvent) {
        FacilitySearchBean data;
        Intrinsics.checkNotNullParameter(searchListResponseEvent, "searchListResponseEvent");
        this.sharedViewModel.getShowLoadingDialog().setValue(Boolean.FALSE);
        if (!searchListResponseEvent.isSuccess() || searchListResponseEvent.getPayload() == null) {
            updateSearchFacilityList(CollectionsKt.emptyList());
            this.myPlanTrackingHelper.trackSearchResultEvent(this.currentSearchContent, Float.valueOf(getSearchResultsTime()), 0);
            return;
        }
        FacilitySearchListResponse payload = searchListResponseEvent.getPayload();
        List<SearchFacilityInfo> result = (payload == null || (data = payload.getData()) == null) ? null : data.getResult();
        List<SearchFacilityInfo> list = result;
        if (list == null || list.isEmpty()) {
            updateSearchFacilityList(CollectionsKt.emptyList());
        } else {
            this.facilityUIManager.lookupGroupedFacets();
            handleSearchData(result);
        }
    }

    @Subscribe
    public final void onGroupedFacilityFacet(FacilityUIManager.GroupedFacilityFacetQueryEvent event) {
        if (event == null || !event.isSuccess()) {
            return;
        }
        this._facilityFacets.setValue(event.getPayload());
    }

    public final void setFacilityFacets(LiveData liveData) {
        Intrinsics.checkNotNullParameter(liveData, "<set-?>");
        this.facilityFacets = liveData;
    }

    public final void setHideSearchFragment(boolean isHideSearchFragment) {
        this._needHideSearchFragment.setValue(Boolean.valueOf(isHideSearchFragment));
    }

    public final void setSelectedInterestedFacility(MyPlanSearchFinderItemModel selectedFinderItem, int position) {
        ArrayList arrayList;
        Intrinsics.checkNotNullParameter(selectedFinderItem, "selectedFinderItem");
        int size = this.addedFacilityIds.size() + CollectionsKt.distinct(this.selectedFacilityIds).size();
        if (selectedFinderItem.isSelected() && size >= getMaximumAddLimit()) {
            selectedFinderItem.setSelected(false);
            this._maximumAddLimitToast.setValue(Boolean.TRUE);
            return;
        }
        if (selectedFinderItem.isSelected()) {
            List<String> list = this.selectedFacilityIds;
            String id = selectedFinderItem.getFinderItem().getId();
            Intrinsics.checkNotNullExpressionValue(id, "getId(...)");
            list.add(id);
        } else {
            this.selectedFacilityIds.remove(selectedFinderItem.getFinderItem().getId());
        }
        List list2 = (List) this._searchFacilityList.getValue();
        if (list2 != null) {
            List<MyPlanSearchFinderItemModel> list3 = list2;
            arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list3, 10));
            for (MyPlanSearchFinderItemModel myPlanSearchFinderItemModelCopy$default : list3) {
                if (StringsKt.equals(myPlanSearchFinderItemModelCopy$default.getFinderItem().getId(), selectedFinderItem.getFinderItem().getId(), true)) {
                    myPlanSearchFinderItemModelCopy$default = MyPlanSearchFinderItemModel.copy$default(myPlanSearchFinderItemModelCopy$default, selectedFinderItem.isSelected(), false, null, null, 14, null);
                }
                arrayList.add(myPlanSearchFinderItemModelCopy$default);
            }
        } else {
            arrayList = null;
        }
        this._updateAddListItemCheckedStatus.setValue(selectedFinderItem.getFinderItem());
        updateSearchFacilityList(arrayList);
        trackSearchResultCheckEvent(selectedFinderItem, position);
    }

    public final void setShowSearchFragment(List<String> checkedFacilityIds, List<String> addedIds) {
        this._showSearchFragment.setValue(new Pair(checkedFacilityIds, addedIds));
    }
}
