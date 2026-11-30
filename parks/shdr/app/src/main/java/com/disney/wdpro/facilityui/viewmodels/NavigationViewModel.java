package com.disney.wdpro.facilityui.viewmodels;

import android.content.Context;
import android.text.TextUtils;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelKt;
import com.bumptech.glide.Glide;
import com.disney.wdpro.facility.dao.FacilityDAO;
import com.disney.wdpro.facility.model.Facility;
import com.disney.wdpro.facilityui.manager.FacilityNavigationManager;
import com.disney.wdpro.facilityui.manager.FacilityTypeContainer;
import com.disney.wdpro.facilityui.manager.FacilityUIManagerImpl;
import com.disney.wdpro.facilityui.model.FacilityFinderItem;
import com.disney.wdpro.facilityui.model.FacilityType;
import com.disney.wdpro.facilityui.model.FinderItem;
import com.disney.wdpro.facilityui.model.NavigationRecycleViewData;
import com.disney.wdpro.facilityui.util.FacilityConstantsKt;
import com.disney.wdpro.facilityui.util.NavigationSelectTypeEnum;
import com.disney.wdpro.support.R;
import com.disney.wdpro.support.acp.model.navigation.NavigationLocationItem;
import com.disney.wdpro.support.views.FontTextView;
import com.sensorsdata.sf.ui.view.UIProperty;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.comparisons.ComparisonsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
@Metadata(d1 = {"\u0000°\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\b\u0016\u0018\u00002\u00020\u0001B)\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t¢\u0006\u0004\b\n\u0010\u000bJ,\u0010<\u001a\u00020=2\u0006\u0010>\u001a\u00020\u00152\b\b\u0002\u0010?\u001a\u0002082\b\b\u0002\u0010@\u001a\u0002082\b\b\u0002\u0010A\u001a\u000208J\u0006\u0010B\u001a\u00020=J\u0006\u0010C\u001a\u00020=J\u000e\u0010D\u001a\u00020=2\u0006\u0010>\u001a\u00020\u0015J\u000e\u0010E\u001a\u00020=2\u0006\u0010>\u001a\u00020\u0015J\u000e\u0010F\u001a\u00020=2\u0006\u0010>\u001a\u00020\u0015J\u0006\u0010G\u001a\u00020=J\u001c\u0010H\u001a\b\u0012\u0004\u0012\u0002040!2\u0006\u0010>\u001a\u00020\u0015H\u0082@¢\u0006\u0002\u0010IJ\u0014\u0010J\u001a\u000200*\u00020K2\u0006\u0010>\u001a\u00020\u0015H\u0002J\u0014\u0010J\u001a\u000204*\u00020M2\u0006\u0010>\u001a\u00020\u0015H\u0002J\u000e\u0010P\u001a\u00020=2\u0006\u0010Q\u001a\u00020&J\b\u0010R\u001a\u00020=H\u0002J\u000e\u0010S\u001a\u00020=2\u0006\u0010\u001c\u001a\u00020\u001bJ(\u0010T\u001a\u00020=2\u0006\u0010U\u001a\u00020V2\u0006\u0010W\u001a\u00020X2\u0006\u0010Y\u001a\u00020Z2\b\u0010[\u001a\u0004\u0018\u00010MJ(\u0010\\\u001a\u00020=2\u0006\u0010U\u001a\u00020V2\u0006\u0010W\u001a\u00020X2\u0006\u0010Y\u001a\u00020Z2\u0006\u0010]\u001a\u00020^H\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\f\u001a\u0004\u0018\u00010\rX\u0082\u000e¢\u0006\u0002\n\u0000R\u001a\u0010\u000e\u001a\u00020\u000fX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0010\u0010\u0011\"\u0004\b\u0012\u0010\u0013R\u001e\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0014\u001a\u00020\u0015@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018R\u0014\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u001b0\u001aX\u0082\u0004¢\u0006\u0002\n\u0000R\u0017\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u001b0\u001d8F¢\u0006\u0006\u001a\u0004\b\u001e\u0010\u001fR\u001a\u0010 \u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\"0!0\u001aX\u0082\u0004¢\u0006\u0002\n\u0000R\u001d\u0010#\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\"0!0\u001d8F¢\u0006\u0006\u001a\u0004\b$\u0010\u001fR\u0014\u0010%\u001a\b\u0012\u0004\u0012\u00020&0\u001aX\u0082\u0004¢\u0006\u0002\n\u0000R\u0017\u0010'\u001a\b\u0012\u0004\u0012\u00020&0\u001d8F¢\u0006\u0006\u001a\u0004\b(\u0010\u001fR \u0010)\u001a\b\u0012\u0004\u0012\u00020*0!X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b+\u0010,\"\u0004\b-\u0010.R \u0010/\u001a\b\u0012\u0004\u0012\u0002000!X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b1\u0010,\"\u0004\b2\u0010.R \u00103\u001a\b\u0012\u0004\u0012\u0002040!X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b5\u0010,\"\u0004\b6\u0010.R\u000e\u00107\u001a\u000208X\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u00109\u001a\u00020*8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b:\u0010;R\u0018\u0010L\u001a\u00020\u0015*\u00020M8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\bN\u0010O¨\u0006_"}, d2 = {"Lcom/disney/wdpro/facilityui/viewmodels/NavigationViewModel;", "Landroidx/lifecycle/ViewModel;", "facilityNavigationManager", "Lcom/disney/wdpro/facilityui/manager/FacilityNavigationManager;", "facilityDAO", "Lcom/disney/wdpro/facility/dao/FacilityDAO;", "facilityTypeContainer", "Lcom/disney/wdpro/facilityui/manager/FacilityTypeContainer;", "facilityUIManager", "Lcom/disney/wdpro/facilityui/manager/FacilityUIManagerImpl;", "<init>", "(Lcom/disney/wdpro/facilityui/manager/FacilityNavigationManager;Lcom/disney/wdpro/facility/dao/FacilityDAO;Lcom/disney/wdpro/facilityui/manager/FacilityTypeContainer;Lcom/disney/wdpro/facilityui/manager/FacilityUIManagerImpl;)V", "searchJob", "Lkotlinx/coroutines/Job;", "selectType", "Lcom/disney/wdpro/facilityui/util/NavigationSelectTypeEnum;", "getSelectType", "()Lcom/disney/wdpro/facilityui/util/NavigationSelectTypeEnum;", "setSelectType", "(Lcom/disney/wdpro/facilityui/util/NavigationSelectTypeEnum;)V", UIProperty.action_value, "", "currentKeyword", "getCurrentKeyword", "()Ljava/lang/String;", "_inputState", "Landroidx/lifecycle/MutableLiveData;", "Lcom/disney/wdpro/facilityui/viewmodels/NavigationInputState;", "inputState", "Landroidx/lifecycle/LiveData;", "getInputState", "()Landroidx/lifecycle/LiveData;", "_recycleViewDataList", "", "Lcom/disney/wdpro/facilityui/model/NavigationRecycleViewData;", "recycleViewData", "getRecycleViewData", "_currentNavigationPage", "Lcom/disney/wdpro/facilityui/viewmodels/NavigationPage;", "currentNavigationPage", "getCurrentNavigationPage", "myLocation", "Lcom/disney/wdpro/facilityui/model/NavigationRecycleViewData$MyLocationData;", "getMyLocation", "()Ljava/util/List;", "setMyLocation", "(Ljava/util/List;)V", "suggestionList", "Lcom/disney/wdpro/facilityui/model/NavigationRecycleViewData$SuggestionData;", "getSuggestionList", "setSuggestionList", "facilityList", "Lcom/disney/wdpro/facilityui/model/NavigationRecycleViewData$FacilityData;", "getFacilityList", "setFacilityList", "isInPark", "", "myLeastLocation", "getMyLeastLocation", "()Lcom/disney/wdpro/facilityui/model/NavigationRecycleViewData$MyLocationData;", "onKeywordChange", "", "keyword", "shouldSearchMyLocation", "shouldSearchSuggestion", "shouldSearchFacility", "onStartInit", "onEndInit", "onStartKeywordChange", "onSearchStart", "onEndKeywordChange", "onMyPositionRefresh", "queryFacility", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "toViewData", "Lcom/disney/wdpro/support/acp/model/navigation/NavigationLocationItem;", "uniqueId", "Lcom/disney/wdpro/facilityui/model/FinderItem;", "getUniqueId", "(Lcom/disney/wdpro/facilityui/model/FinderItem;)Ljava/lang/String;", "navigateTo", "target", "clearUiState", "onNewInputNavigationSelect", "setNavigateListItemImage", "context", "Landroid/content/Context;", "imageView", "Landroidx/appcompat/widget/AppCompatImageView;", "fontImage", "Lcom/disney/wdpro/support/views/FontTextView;", "finderItem", "setDefaultMapIcon", "icon", "", "facility-ui_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public class NavigationViewModel extends ViewModel {
    private final MutableLiveData _currentNavigationPage;
    private final MutableLiveData _inputState;
    private final MutableLiveData _recycleViewDataList;
    private String currentKeyword;
    private final FacilityDAO facilityDAO;
    private List<NavigationRecycleViewData.FacilityData> facilityList;
    private final FacilityNavigationManager facilityNavigationManager;
    private final FacilityTypeContainer facilityTypeContainer;
    private final FacilityUIManagerImpl facilityUIManager;
    private boolean isInPark;
    private List<NavigationRecycleViewData.MyLocationData> myLocation;
    private Job searchJob;
    private NavigationSelectTypeEnum selectType;
    private List<NavigationRecycleViewData.SuggestionData> suggestionList;

    /* JADX INFO: renamed from: com.disney.wdpro.facilityui.viewmodels.NavigationViewModel$onKeywordChange$1, reason: invalid class name */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 0, 0}, xi = 48)
    @DebugMetadata(c = "com.disney.wdpro.facilityui.viewmodels.NavigationViewModel$onKeywordChange$1", f = "NavigationViewModel.kt", l = {106}, m = "invokeSuspend")
    static final class AnonymousClass1 extends SuspendLambda implements Function2 {
        final /* synthetic */ String $keyword;
        final /* synthetic */ boolean $shouldSearchFacility;
        final /* synthetic */ boolean $shouldSearchMyLocation;
        final /* synthetic */ boolean $shouldSearchSuggestion;
        Object L$0;
        Object L$1;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass1(String str, boolean z, boolean z2, boolean z3, Continuation continuation) {
            super(2, continuation);
            this.$keyword = str;
            this.$shouldSearchMyLocation = z;
            this.$shouldSearchSuggestion = z2;
            this.$shouldSearchFacility = z3;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return NavigationViewModel.this.new AnonymousClass1(this.$keyword, this.$shouldSearchMyLocation, this.$shouldSearchSuggestion, this.$shouldSearchFacility, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
            return ((AnonymousClass1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) throws Throwable {
            List<NavigationRecycleViewData.MyLocationData> myLocation;
            List<NavigationRecycleViewData.SuggestionData> listEmptyList;
            NavigationViewModel navigationViewModel;
            List<NavigationRecycleViewData.FacilityData> listEmptyList2;
            NavigationViewModel navigationViewModel2;
            List<NavigationLocationItem> fuzzySuggestionList;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            try {
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    NavigationViewModel.this.currentKeyword = this.$keyword;
                    myLocation = this.$shouldSearchMyLocation ? NavigationViewModel.this.getMyLocation() : CollectionsKt.emptyList();
                    NavigationViewModel navigationViewModel3 = NavigationViewModel.this;
                    if (!this.$shouldSearchSuggestion || (fuzzySuggestionList = navigationViewModel3.facilityNavigationManager.getFuzzySuggestionList(this.$keyword)) == null) {
                        listEmptyList = CollectionsKt.emptyList();
                    } else {
                        List<NavigationLocationItem> list = fuzzySuggestionList;
                        NavigationViewModel navigationViewModel4 = NavigationViewModel.this;
                        String str = this.$keyword;
                        listEmptyList = new ArrayList<>(CollectionsKt.collectionSizeOrDefault(list, 10));
                        Iterator<T> it = list.iterator();
                        while (it.hasNext()) {
                            listEmptyList.add(navigationViewModel4.toViewData((NavigationLocationItem) it.next(), str));
                        }
                    }
                    navigationViewModel3.setSuggestionList(listEmptyList);
                    navigationViewModel = NavigationViewModel.this;
                    if (this.$shouldSearchFacility) {
                        String str2 = this.$keyword;
                        this.L$0 = myLocation;
                        this.L$1 = navigationViewModel;
                        this.label = 1;
                        Object objQueryFacility = navigationViewModel.queryFacility(str2, this);
                        if (objQueryFacility == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        navigationViewModel2 = navigationViewModel;
                        obj = objQueryFacility;
                    } else {
                        listEmptyList2 = CollectionsKt.emptyList();
                    }
                    navigationViewModel.setFacilityList(listEmptyList2);
                    NavigationViewModel.this._recycleViewDataList.setValue(CollectionsKt.plus((Collection) CollectionsKt.plus((Collection) myLocation, (Iterable) NavigationViewModel.this.getSuggestionList()), (Iterable) NavigationViewModel.this.getFacilityList()));
                    return Unit.INSTANCE;
                }
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                navigationViewModel2 = (NavigationViewModel) this.L$1;
                myLocation = (List) this.L$0;
                ResultKt.throwOnFailure(obj);
                NavigationViewModel navigationViewModel5 = navigationViewModel2;
                listEmptyList2 = (List) obj;
                navigationViewModel = navigationViewModel5;
                navigationViewModel.setFacilityList(listEmptyList2);
                NavigationViewModel.this._recycleViewDataList.setValue(CollectionsKt.plus((Collection) CollectionsKt.plus((Collection) myLocation, (Iterable) NavigationViewModel.this.getSuggestionList()), (Iterable) NavigationViewModel.this.getFacilityList()));
            } catch (Exception e) {
                e.printStackTrace();
            }
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.facilityui.viewmodels.NavigationViewModel$queryFacility$2, reason: invalid class name */
    @Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001*\u00020\u0003H\n"}, d2 = {"<anonymous>", "", "Lcom/disney/wdpro/facilityui/model/NavigationRecycleViewData$FacilityData;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 0, 0}, xi = 48)
    @DebugMetadata(c = "com.disney.wdpro.facilityui.viewmodels.NavigationViewModel$queryFacility$2", f = "NavigationViewModel.kt", l = {}, m = "invokeSuspend")
    static final class AnonymousClass2 extends SuspendLambda implements Function2 {
        final /* synthetic */ String $keyword;
        int label;
        final /* synthetic */ NavigationViewModel this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass2(String str, NavigationViewModel navigationViewModel, Continuation continuation) {
            super(2, continuation);
            this.$keyword = str;
            this.this$0 = navigationViewModel;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return new AnonymousClass2(this.$keyword, this.this$0, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
            return ((AnonymousClass2) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) throws Throwable {
            List<Facility> listFuzzyFindByText;
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            if (this.$keyword.length() != 0 && (listFuzzyFindByText = this.this$0.facilityDAO.fuzzyFindByText(this.$keyword)) != null) {
                NavigationViewModel navigationViewModel = this.this$0;
                ArrayList arrayList = new ArrayList();
                for (Facility facility : listFuzzyFindByText) {
                    FacilityType facilityTypeLookupByFacility = navigationViewModel.facilityTypeContainer.lookupByFacility(facility);
                    FacilityFinderItem facilityFinderItem = facilityTypeLookupByFacility != null ? new FacilityFinderItem(facility, facilityTypeLookupByFacility) : null;
                    if (facilityFinderItem != null) {
                        arrayList.add(facilityFinderItem);
                    }
                }
                List<FinderItem> listFilterFacilitiesWithRemoteConfig = this.this$0.facilityUIManager.filterFacilitiesWithRemoteConfig(arrayList);
                Intrinsics.checkNotNull(listFilterFacilitiesWithRemoteConfig);
                List<FinderItem> list = listFilterFacilitiesWithRemoteConfig;
                NavigationViewModel navigationViewModel2 = this.this$0;
                String str = this.$keyword;
                ArrayList arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
                for (FinderItem finderItem : list) {
                    Intrinsics.checkNotNull(finderItem);
                    arrayList2.add(navigationViewModel2.toViewData(finderItem, str));
                }
                return CollectionsKt.sortedWith(arrayList2, new Comparator() { // from class: com.disney.wdpro.facilityui.viewmodels.NavigationViewModel$queryFacility$2$invokeSuspend$$inlined$sortedBy$1
                    /* JADX WARN: Multi-variable type inference failed */
                    @Override // java.util.Comparator
                    public final int compare(T t, T t2) {
                        FinderItem finderItem2 = ((NavigationRecycleViewData.FacilityData) t).getFinderItem();
                        Double lineDistance = finderItem2 != null ? finderItem2.getLineDistance() : null;
                        FinderItem finderItem3 = ((NavigationRecycleViewData.FacilityData) t2).getFinderItem();
                        return ComparisonsKt.compareValues(lineDistance, finderItem3 != null ? finderItem3.getLineDistance() : null);
                    }
                });
            }
            return CollectionsKt.emptyList();
        }
    }

    @Inject
    public NavigationViewModel(FacilityNavigationManager facilityNavigationManager, FacilityDAO facilityDAO, FacilityTypeContainer facilityTypeContainer, FacilityUIManagerImpl facilityUIManager) {
        Intrinsics.checkNotNullParameter(facilityNavigationManager, "facilityNavigationManager");
        Intrinsics.checkNotNullParameter(facilityDAO, "facilityDAO");
        Intrinsics.checkNotNullParameter(facilityTypeContainer, "facilityTypeContainer");
        Intrinsics.checkNotNullParameter(facilityUIManager, "facilityUIManager");
        this.facilityNavigationManager = facilityNavigationManager;
        this.facilityDAO = facilityDAO;
        this.facilityTypeContainer = facilityTypeContainer;
        this.facilityUIManager = facilityUIManager;
        this.selectType = NavigationSelectTypeEnum.START;
        this.currentKeyword = "";
        this._inputState = new MutableLiveData(new NavigationInputState(null, null, 3, null));
        this._recycleViewDataList = new MutableLiveData();
        this._currentNavigationPage = new MutableLiveData(NavigationPage.Map);
        this.myLocation = CollectionsKt.emptyList();
        this.suggestionList = CollectionsKt.emptyList();
        this.facilityList = CollectionsKt.emptyList();
        this.myLocation = CollectionsKt.listOf(getMyLeastLocation());
    }

    private final void clearUiState() {
        this._recycleViewDataList.setValue(CollectionsKt.emptyList());
        this.currentKeyword = "";
    }

    private final NavigationRecycleViewData.MyLocationData getMyLeastLocation() {
        boolean zIsInPark = this.facilityNavigationManager.isInPark();
        this.isInPark = zIsInPark;
        if (!zIsInPark) {
            return new NavigationRecycleViewData.MyLocationData(null, zIsInPark, null, 1, null);
        }
        return new NavigationRecycleViewData.MyLocationData(null, this.isInPark, this.facilityNavigationManager.getCurrentLocation(), 1, null);
    }

    private final String getUniqueId(FinderItem finderItem) {
        return finderItem.getId() + finderItem.getAlternativeId() + finderItem.getAncestorEntertainmentVenueId() + finderItem.getAncestorResortId() + finderItem.getAncestorResortAreaId() + finderItem.getAncestorEntertainmentVenueId() + finderItem.getAncestorThemeParkId() + finderItem.getAncestorFacilityId();
    }

    public static /* synthetic */ void onKeywordChange$default(NavigationViewModel navigationViewModel, String str, boolean z, boolean z2, boolean z3, int i, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: onKeywordChange");
        }
        if ((i & 2) != 0) {
            z = false;
        }
        if ((i & 4) != 0) {
            z2 = false;
        }
        if ((i & 8) != 0) {
            z3 = false;
        }
        navigationViewModel.onKeywordChange(str, z, z2, z3);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object queryFacility(String str, Continuation continuation) {
        return BuildersKt.withContext(Dispatchers.getIO(), new AnonymousClass2(str, this, null), continuation);
    }

    private final void setDefaultMapIcon(Context context, AppCompatImageView imageView, FontTextView fontImage, int icon) {
        imageView.setVisibility(8);
        fontImage.setVisibility(0);
        fontImage.setTextColor(context.getResources().getColor(R.color.shdr_mulan_gray));
        fontImage.setTextFont(icon);
        fontImage.setPadding(icon == R.string.icon_standby_pass ? 5 : 0, 0, 0, 0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final NavigationRecycleViewData.FacilityData toViewData(FinderItem finderItem, String str) {
        return new NavigationRecycleViewData.FacilityData(getUniqueId(finderItem), str, finderItem, this.isInPark);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final NavigationRecycleViewData.SuggestionData toViewData(NavigationLocationItem navigationLocationItem, String str) {
        return new NavigationRecycleViewData.SuggestionData(navigationLocationItem.toString(), str, navigationLocationItem);
    }

    public final String getCurrentKeyword() {
        return this.currentKeyword;
    }

    public final LiveData getCurrentNavigationPage() {
        return this._currentNavigationPage;
    }

    public final List<NavigationRecycleViewData.FacilityData> getFacilityList() {
        return this.facilityList;
    }

    public final LiveData getInputState() {
        return this._inputState;
    }

    public final List<NavigationRecycleViewData.MyLocationData> getMyLocation() {
        return this.myLocation;
    }

    public final LiveData getRecycleViewData() {
        return this._recycleViewDataList;
    }

    public final NavigationSelectTypeEnum getSelectType() {
        return this.selectType;
    }

    public final List<NavigationRecycleViewData.SuggestionData> getSuggestionList() {
        return this.suggestionList;
    }

    public final void navigateTo(NavigationPage target) {
        Intrinsics.checkNotNullParameter(target, "target");
        this._currentNavigationPage.setValue(target);
        if (target == NavigationPage.Map || target == NavigationPage.Select) {
            clearUiState();
        }
    }

    public final void onEndInit() {
        onKeywordChange$default(this, "", false, false, false, 14, null);
    }

    public final void onEndKeywordChange(String keyword) {
        Intrinsics.checkNotNullParameter(keyword, "keyword");
        onKeywordChange$default(this, keyword, false, false, true, 6, null);
    }

    public final void onKeywordChange(String keyword, boolean shouldSearchMyLocation, boolean shouldSearchSuggestion, boolean shouldSearchFacility) {
        Intrinsics.checkNotNullParameter(keyword, "keyword");
        Job job = this.searchJob;
        if (job != null) {
            Job.DefaultImpls.cancel$default(job, null, 1, null);
        }
        this.searchJob = BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), null, null, new AnonymousClass1(keyword, shouldSearchMyLocation, shouldSearchSuggestion, shouldSearchFacility, null), 3, null);
    }

    public final void onMyPositionRefresh() {
        List<NavigationRecycleViewData.MyLocationData> listListOf = CollectionsKt.listOf(getMyLeastLocation());
        this.myLocation = listListOf;
        this._recycleViewDataList.setValue(CollectionsKt.plus((Collection) CollectionsKt.plus((Collection) listListOf, (Iterable) this.suggestionList), (Iterable) this.facilityList));
    }

    public final void onNewInputNavigationSelect(NavigationInputState inputState) {
        Intrinsics.checkNotNullParameter(inputState, "inputState");
        this._inputState.setValue(inputState);
    }

    public final void onSearchStart(String keyword) {
        Intrinsics.checkNotNullParameter(keyword, "keyword");
        if (this.isInPark) {
            onKeywordChange$default(this, keyword, false, false, true, 6, null);
        } else {
            onKeywordChange$default(this, keyword, false, true, true, 2, null);
        }
    }

    public final void onStartInit() {
        if (this.isInPark) {
            onKeywordChange$default(this, "", true, false, false, 12, null);
        } else {
            onKeywordChange$default(this, "", true, true, false, 8, null);
        }
    }

    public final void onStartKeywordChange(String keyword) {
        Intrinsics.checkNotNullParameter(keyword, "keyword");
        if (this.isInPark) {
            onKeywordChange$default(this, keyword, true, false, true, 4, null);
        } else {
            onKeywordChange(keyword, true, true, true);
        }
    }

    public final void setFacilityList(List<NavigationRecycleViewData.FacilityData> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.facilityList = list;
    }

    public final void setMyLocation(List<NavigationRecycleViewData.MyLocationData> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.myLocation = list;
    }

    public final void setNavigateListItemImage(Context context, AppCompatImageView imageView, FontTextView fontImage, FinderItem finderItem) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(imageView, "imageView");
        Intrinsics.checkNotNullParameter(fontImage, "fontImage");
        if (finderItem == null) {
            return;
        }
        imageView.setVisibility(0);
        fontImage.setVisibility(8);
        String id = finderItem.getId();
        FacilityType facilityType = finderItem.getFacilityType();
        String subType = finderItem.getSubType();
        String mapDisableIcon = finderItem.getMapDisableIcon();
        int finderIcon = facilityType.getFinderIcon();
        if (!TextUtils.isEmpty(mapDisableIcon)) {
            Intrinsics.checkNotNull(Glide.with(context).load(mapDisableIcon).into(imageView));
            return;
        }
        if (facilityType.getType() == FacilityType.FacilityTypes.SHOPPING) {
            imageView.setImageResource(com.disney.wdpro.facilityui.R.drawable.shop);
            return;
        }
        if (facilityType.getType() == FacilityType.FacilityTypes.DINING) {
            imageView.setImageResource(com.disney.wdpro.facilityui.R.drawable.restaurant);
            return;
        }
        if (facilityType.getType() == FacilityType.FacilityTypes.TOURS) {
            imageView.setImageResource(com.disney.wdpro.facilityui.R.drawable.ic_disney_tours_unselect);
            return;
        }
        if (Intrinsics.areEqual(subType, FacilityConstantsKt.CHARACTRES)) {
            imageView.setImageResource(com.disney.wdpro.facilityui.R.drawable.ic_characters_unselect);
            return;
        }
        if (Intrinsics.areEqual(subType, FacilityConstantsKt.FACIAL_SCAN)) {
            imageView.setImageResource(com.disney.wdpro.facilityui.R.drawable.ic_facial_scan_unselect);
            return;
        }
        if (Intrinsics.areEqual(subType, FacilityConstantsKt.ACCESSIBILITY_RIDES)) {
            imageView.setImageResource(com.disney.wdpro.facilityui.R.drawable.rides_entertainment_unselect);
            return;
        }
        if (Intrinsics.areEqual(subType, FacilityConstantsKt.DISABILITY_ACCESS) || Intrinsics.areEqual(subType, FacilityConstantsKt.HOTEL_DISABILITIES_SERVICES) || Intrinsics.areEqual(subType, FacilityConstantsKt.SERVICES_FOR_DISABILITIES)) {
            imageView.setImageResource(com.disney.wdpro.facilityui.R.drawable.disability_access_service_unselect);
            return;
        }
        if (Intrinsics.areEqual(subType, FacilityConstantsKt.GUIDE_DOG)) {
            imageView.setImageResource(com.disney.wdpro.facilityui.R.drawable.guide_dog_unselect);
            return;
        }
        if (Intrinsics.areEqual(subType, FacilityConstantsKt.DIETARY_REQUESTS)) {
            imageView.setImageResource(com.disney.wdpro.facilityui.R.drawable.dietary_requests_unselect);
            return;
        }
        if (Intrinsics.areEqual(subType, FacilityConstantsKt.HOTEL_SHUTTLE)) {
            imageView.setImageResource(com.disney.wdpro.facilityui.R.drawable.hotel_shuttle_unselect);
            return;
        }
        if (Intrinsics.areEqual(subType, FacilityConstantsKt.SIGN_LANGUAGE)) {
            imageView.setImageResource(com.disney.wdpro.facilityui.R.drawable.sign_language_unselect);
            return;
        }
        if (Intrinsics.areEqual(subType, FacilityConstantsKt.STROLLER_PARKING)) {
            imageView.setImageResource(com.disney.wdpro.facilityui.R.drawable.stroller_parking_unselect);
            return;
        }
        if (Intrinsics.areEqual(subType, FacilityConstantsKt.TACTILE_MAPS)) {
            imageView.setImageResource(com.disney.wdpro.facilityui.R.drawable.tactile_maps_unselect);
            return;
        }
        if (Intrinsics.areEqual(subType, FacilityConstantsKt.ASSISTED_LISTENING)) {
            imageView.setImageResource(com.disney.wdpro.facilityui.R.drawable.assisted_listening_unselect);
            return;
        }
        if (Intrinsics.areEqual(subType, FacilityConstantsKt.PRE_ARRIVAL_NOTICE)) {
            imageView.setImageResource(com.disney.wdpro.facilityui.R.drawable.pre_arrival_notice_unselect);
            return;
        }
        if (Intrinsics.areEqual(subType, FacilityConstantsKt.DRINKING_FOUNTAINS)) {
            imageView.setImageResource(com.disney.wdpro.facilityui.R.drawable.drinking_fountains_unselect);
            return;
        }
        if (Intrinsics.areEqual(id, FacilityConstantsKt.DISNEY_HOTEL)) {
            imageView.setImageResource(com.disney.wdpro.facilityui.R.drawable.hotel_unselect);
            return;
        }
        if (Intrinsics.areEqual(id, FacilityConstantsKt.TOY_STORY_HOTEL)) {
            imageView.setImageResource(com.disney.wdpro.facilityui.R.drawable.hotel_unselect);
            return;
        }
        if (Intrinsics.areEqual(subType, FacilityConstantsKt.STANDBY_PASS)) {
            setDefaultMapIcon(context, imageView, fontImage, finderIcon);
        } else if (facilityType.getType() == FacilityType.FacilityTypes.GUEST_SERVICES) {
            setDefaultMapIcon(context, imageView, fontImage, finderIcon);
        } else {
            setDefaultMapIcon(context, imageView, fontImage, finderIcon);
        }
    }

    public final void setSelectType(NavigationSelectTypeEnum navigationSelectTypeEnum) {
        Intrinsics.checkNotNullParameter(navigationSelectTypeEnum, "<set-?>");
        this.selectType = navigationSelectTypeEnum;
    }

    public final void setSuggestionList(List<NavigationRecycleViewData.SuggestionData> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.suggestionList = list;
    }
}
