package com.disney.wdpro.facilityui.fragments;

import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStub;
import android.widget.Button;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import androidx.activity.ComponentActivity;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentTransaction;
import androidx.lifecycle.LifecycleOwnerKt;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProvider;
import androidx.lifecycle.ViewModelProviders;
import androidx.lifecycle.viewmodel.CreationExtras;
import com.disney.wdpro.aligator.IntentNavigationEntry;
import com.disney.wdpro.analytics.AnalyticsHelper;
import com.disney.wdpro.commons.BaseFragment;
import com.disney.wdpro.commons.LanguageChangeManager;
import com.disney.wdpro.commons.navigation.BackPressHandler;
import com.disney.wdpro.commons.navigation.NavigationExecutor;
import com.disney.wdpro.commons.utils.SharedPreferenceUtility;
import com.disney.wdpro.facilityui.FacilityUIComponentProvider;
import com.disney.wdpro.facilityui.R;
import com.disney.wdpro.facilityui.activities.FinderDetailsActivity;
import com.disney.wdpro.facilityui.analytics.FinderAnalyticsConstants;
import com.disney.wdpro.facilityui.databinding.FragmentFinderBinding;
import com.disney.wdpro.facilityui.fragments.finders.FinderReminderReceiver;
import com.disney.wdpro.facilityui.manager.FacilitySearchManager;
import com.disney.wdpro.facilityui.model.FinderItem;
import com.disney.wdpro.facilityui.model.FinderMapType;
import com.disney.wdpro.facilityui.model.SearchHotWordBean;
import com.disney.wdpro.facilityui.util.FinderUtils;
import com.disney.wdpro.facilityui.util.SearchShowState;
import com.disney.wdpro.facilityui.viewmodels.FinderViewModel;
import com.disney.wdpro.facilityui.views.FinderBottomSheetBehavior;
import com.disney.wdpro.facilityui.views.search.MapSearchLayout;
import com.disney.wdpro.profile_ui.ui.anim.SlidingFromRightAnimation;
import com.disney.wdpro.support.util.AccessibilityUtil;
import com.disney.wdpro.support.util.DensityUtils;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import com.google.common.collect.ImmutableListMultimap;
import com.google.common.collect.Maps;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSFragmentSession;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.sensorsdata.analytics.android.autotrack.aop.SensorsDataAutoTrackHelper;
import com.sensorsdata.analytics.android.sdk.SensorsDataInstrumented;
import java.util.Iterator;
import java.util.List;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.DelayKt;
import kotlinx.coroutines.Dispatchers;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
@NBSInstrumented
@Metadata(d1 = {"\u0000¬\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b$\u0018\u0000 o2\u00020\u00012\u00020\u0002:\u0001oB\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0010\u0010@\u001a\u00020A2\u0006\u0010B\u001a\u00020CH\u0016J\u0012\u0010D\u001a\u00020A2\b\u0010E\u001a\u0004\u0018\u00010FH\u0016J&\u0010G\u001a\u0004\u0018\u00010H2\u0006\u0010I\u001a\u00020J2\b\u0010K\u001a\u0004\u0018\u00010L2\b\u0010E\u001a\u0004\u0018\u00010FH\u0016J\u001a\u0010M\u001a\u00020A2\u0006\u0010N\u001a\u00020H2\b\u0010E\u001a\u0004\u0018\u00010FH\u0016J\b\u0010O\u001a\u00020AH\u0016J\b\u0010P\u001a\u00020AH\u0002J\b\u0010Q\u001a\u00020AH\u0002J\u0012\u0010R\u001a\u00020A2\b\u0010E\u001a\u0004\u0018\u00010FH\u0002J\b\u0010S\u001a\u00020AH\u0002J\b\u0010T\u001a\u00020AH\u0002J\b\u0010U\u001a\u00020AH\u0002J\b\u0010V\u001a\u00020AH\u0002J\b\u0010W\u001a\u00020AH\u0016J\b\u0010X\u001a\u00020AH\u0002J\b\u0010Y\u001a\u00020AH\u0016J\u0010\u0010Z\u001a\u00020A2\u0006\u0010[\u001a\u00020,H\u0016J\b\u0010\\\u001a\u00020AH\u0002J\b\u0010]\u001a\u000203H\u0016J\u000e\u0010^\u001a\u00020A2\u0006\u0010%\u001a\u00020&J\u000e\u0010_\u001a\u00020A2\u0006\u0010`\u001a\u00020,J\u0006\u0010a\u001a\u00020&J\"\u0010b\u001a\u00020A2\n\b\u0002\u0010c\u001a\u0004\u0018\u0001032\u0006\u0010d\u001a\u00020&2\u0006\u0010e\u001a\u000203J\b\u0010f\u001a\u00020,H\u0016J\u0010\u0010g\u001a\u00020A2\u0006\u0010h\u001a\u00020;H\u0002J\b\u0010i\u001a\u00020AH\u0002J\u001a\u0010j\u001a\u00020A2\u0006\u0010k\u001a\u0002092\b\u0010l\u001a\u0004\u0018\u000103H\u0002J\b\u0010m\u001a\u00020AH\u0002J\b\u0010n\u001a\u00020AH\u0002R\u001e\u0010\u0005\u001a\u00020\u00068\u0006@\u0006X\u0087.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\nR\u001e\u0010\u000b\u001a\u00020\f8\u0006@\u0006X\u0087.¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0010R\u001e\u0010\u0011\u001a\u00020\u00128\u0006@\u0006X\u0087.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0013\u0010\u0014\"\u0004\b\u0015\u0010\u0016R\u001e\u0010\u0017\u001a\u00020\u00188\u0006@\u0006X\u0087.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0019\u0010\u001a\"\u0004\b\u001b\u0010\u001cR\u000e\u0010\u001d\u001a\u00020\u001eX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u001f\u001a\u00020 X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010!\u001a\u00020\"X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010#\u001a\u00020$X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010%\u001a\u00020&X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010'\u001a\u0004\u0018\u00010&X\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010(\u001a\b\u0012\u0002\b\u0003\u0018\u00010)X\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010*\u001a\b\u0012\u0002\b\u0003\u0018\u00010)X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010+\u001a\u00020,X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010-\u001a\u00020,X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010.\u001a\u00020,X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010/\u001a\u00020,X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u00100\u001a\u00020,X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u00101\u001a\u00020,X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u00102\u001a\u0004\u0018\u000103X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u00104\u001a\u000203X\u0082D¢\u0006\u0002\n\u0000R\u000e\u00105\u001a\u000206X\u0082D¢\u0006\u0002\n\u0000R\u000e\u00107\u001a\u000203X\u0082D¢\u0006\u0002\n\u0000R\u000e\u00108\u001a\u000209X\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010:\u001a\u00020;8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b<\u0010=R\u000e\u0010>\u001a\u00020?X\u0082.¢\u0006\u0002\n\u0000¨\u0006p"}, d2 = {"Lcom/disney/wdpro/facilityui/fragments/FinderFragment;", "Lcom/disney/wdpro/commons/BaseFragment;", "Lcom/disney/wdpro/commons/navigation/BackPressHandler;", "<init>", "()V", "viewModelFactory", "Landroidx/lifecycle/ViewModelProvider$Factory;", "getViewModelFactory", "()Landroidx/lifecycle/ViewModelProvider$Factory;", "setViewModelFactory", "(Landroidx/lifecycle/ViewModelProvider$Factory;)V", "facilityConfig", "Lcom/disney/wdpro/facilityui/fragments/FacilityConfig;", "getFacilityConfig", "()Lcom/disney/wdpro/facilityui/fragments/FacilityConfig;", "setFacilityConfig", "(Lcom/disney/wdpro/facilityui/fragments/FacilityConfig;)V", "analyticsHelper", "Lcom/disney/wdpro/analytics/AnalyticsHelper;", "getAnalyticsHelper", "()Lcom/disney/wdpro/analytics/AnalyticsHelper;", "setAnalyticsHelper", "(Lcom/disney/wdpro/analytics/AnalyticsHelper;)V", "facilitySearchManager", "Lcom/disney/wdpro/facilityui/manager/FacilitySearchManager;", "getFacilitySearchManager", "()Lcom/disney/wdpro/facilityui/manager/FacilitySearchManager;", "setFacilitySearchManager", "(Lcom/disney/wdpro/facilityui/manager/FacilitySearchManager;)V", "finderViewModel", "Lcom/disney/wdpro/facilityui/viewmodels/FinderViewModel;", "listFragment", "Lcom/disney/wdpro/facilityui/fragments/BaymaxFinderListFragment;", "mapFragment", "Lcom/disney/wdpro/facilityui/fragments/BaymaxMapFragment;", "finderListener", "Lcom/disney/wdpro/facilityui/fragments/BaymaxFinderListener;", "mapType", "Lcom/disney/wdpro/facilityui/model/FinderMapType;", "deepLinkFinderMapType", "listBottomSheetBehavior", "Lcom/disney/wdpro/facilityui/views/FinderBottomSheetBehavior;", "filterBottomSheetBehavior", "previewSearchDirect", "", "isLocateButtonShow", "firstLoad", "isSearchViewOnBack", "isShowMapCard", "isShowFinderFromDeepLink", "currentSearchContent", "", "firstListUplift", "marginBottomStatusCollapsed", "", "searchHotWordCategory", "currentSearchShowState", "Lcom/disney/wdpro/facilityui/util/SearchShowState;", "listViewTopMarginPx", "", "getListViewTopMarginPx", "()I", "viewBinding", "Lcom/disney/wdpro/facilityui/databinding/FragmentFinderBinding;", "onAttach", "", "context", "Landroid/content/Context;", "onCreate", "savedInstanceState", "Landroid/os/Bundle;", "onCreateView", "Landroid/view/View;", "inflater", "Landroid/view/LayoutInflater;", "container", "Landroid/view/ViewGroup;", "onViewCreated", "view", "onDestroy", "initViewAccessibility", "observeLiveDataObjects", "initializeUIComponents", "configureUIListeners", "dismissCardInfoDetailDialog", "hiddenBottomCard", "resetFinderMapState", "onResume", "initLocationPermissionDialog", "onPause", "onHiddenChanged", "hidden", "animateBottomSheetSlideIn", "getAnalyticsPageName", "showFinderMapType", "resetLocateMargin", "listCollapsed", "getFinderMapType", "showFinderFromDeepLink", "facilityId", "finderMapType", "category", "onBackPressed", "setListUpliftLottieViewMargin", "sheetState", "showListUpliftLottieView", "initSearchView", "searchShowState", "searchContent", "trackUpliftLottieViewEvent", "trackPageViewEvent", "Companion", "facility-ui_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class FinderFragment extends BaseFragment implements BackPressHandler {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final int DELAY_MILLIS = 200;
    public static final long MULTI_TAP_PROTECTION = 1000;
    private static boolean isShowFinderEntry;

    @Inject
    public AnalyticsHelper analyticsHelper;
    private FinderMapType deepLinkFinderMapType;

    @Inject
    public FacilityConfig facilityConfig;

    @Inject
    public FacilitySearchManager facilitySearchManager;
    private FinderBottomSheetBehavior<?> filterBottomSheetBehavior;
    private BaymaxFinderListener finderListener;
    private FinderViewModel finderViewModel;
    private boolean isLocateButtonShow;
    private boolean isSearchViewOnBack;
    private boolean isShowFinderFromDeepLink;
    private boolean isShowMapCard;
    private FinderBottomSheetBehavior<?> listBottomSheetBehavior;
    private BaymaxFinderListFragment listFragment;
    private BaymaxMapFragment mapFragment;
    private boolean previewSearchDirect;
    private FragmentFinderBinding viewBinding;

    @Inject
    public ViewModelProvider.Factory viewModelFactory;
    private FinderMapType mapType = FinderMapType.IMMERSE;
    private boolean firstLoad = true;
    private String currentSearchContent = "";
    private final String firstListUplift = "first_list_uplift";
    private final float marginBottomStatusCollapsed = 105.0f;
    private final String searchHotWordCategory = "FINDER";
    private SearchShowState currentSearchShowState = SearchShowState.DEFAULT_SEARCH_STATE;

    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0006\u0010\r\u001a\u00020\u000eR\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u001a\u0010\u0006\u001a\u00020\u0007X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\b\"\u0004\b\t\u0010\nR\u000e\u0010\u000b\u001a\u00020\fX\u0082T¢\u0006\u0002\n\u0000¨\u0006\u000f"}, d2 = {"Lcom/disney/wdpro/facilityui/fragments/FinderFragment$Companion;", "", "<init>", "()V", "MULTI_TAP_PROTECTION", "", "isShowFinderEntry", "", "()Z", "setShowFinderEntry", "(Z)V", "DELAY_MILLIS", "", "newInstance", "Lcom/disney/wdpro/facilityui/fragments/FinderFragment;", "facility-ui_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final boolean isShowFinderEntry() {
            return FinderFragment.isShowFinderEntry;
        }

        public final FinderFragment newInstance() {
            return new FinderFragment();
        }

        public final void setShowFinderEntry(boolean z) {
            FinderFragment.isShowFinderEntry = z;
        }
    }

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;
        public static final /* synthetic */ int[] $EnumSwitchMapping$1;

        static {
            int[] iArr = new int[FinderMapType.values().length];
            try {
                iArr[FinderMapType.PREVIEW.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[FinderMapType.MAP_CARD.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[FinderMapType.LIST.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[FinderMapType.SEARCH.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[FinderMapType.IMMERSE.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            $EnumSwitchMapping$0 = iArr;
            int[] iArr2 = new int[SearchShowState.values().length];
            try {
                iArr2[SearchShowState.DEFAULT_SEARCH_STATE.ordinal()] = 1;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr2[SearchShowState.POPULAR_RECOMMEND_SEARCH_STATE.ordinal()] = 2;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                iArr2[SearchShowState.SEARCH_BAR_STATE.ordinal()] = 3;
            } catch (NoSuchFieldError unused8) {
            }
            $EnumSwitchMapping$1 = iArr2;
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.facilityui.fragments.FinderFragment$resetFinderMapState$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 0, 0}, xi = 48)
    @DebugMetadata(c = "com.disney.wdpro.facilityui.fragments.FinderFragment$resetFinderMapState$1", f = "FinderFragment.kt", l = {419}, m = "invokeSuspend")
    static final class C03491 extends SuspendLambda implements Function2 {
        int label;

        C03491(Continuation continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return FinderFragment.this.new C03491(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
            return ((C03491) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) throws Throwable {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                this.label = 1;
                if (DelayKt.delay(500L, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            BaymaxFinderListFragment baymaxFinderListFragment = FinderFragment.this.listFragment;
            if (baymaxFinderListFragment == null) {
                Intrinsics.throwUninitializedPropertyAccessException("listFragment");
                baymaxFinderListFragment = null;
            }
            baymaxFinderListFragment.reloadListAndPin();
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.facilityui.fragments.FinderFragment$setListUpliftLottieViewMargin$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 0, 0}, xi = 48)
    @DebugMetadata(c = "com.disney.wdpro.facilityui.fragments.FinderFragment$setListUpliftLottieViewMargin$1", f = "FinderFragment.kt", l = {579}, m = "invokeSuspend")
    static final class C03501 extends SuspendLambda implements Function2 {
        int label;

        C03501(Continuation continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return FinderFragment.this.new C03501(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
            return ((C03501) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) throws Throwable {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                this.label = 1;
                if (DelayKt.delay(200L, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            FinderFragment.this.showListUpliftLottieView();
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.facilityui.fragments.FinderFragment$showFinderFromDeepLink$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 0, 0}, xi = 48)
    @DebugMetadata(c = "com.disney.wdpro.facilityui.fragments.FinderFragment$showFinderFromDeepLink$1", f = "FinderFragment.kt", l = {537}, m = "invokeSuspend")
    static final class C03511 extends SuspendLambda implements Function2 {
        final /* synthetic */ String $category;
        final /* synthetic */ String $facilityId;
        final /* synthetic */ FinderMapType $finderMapType;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C03511(FinderMapType finderMapType, String str, String str2, Continuation continuation) {
            super(2, continuation);
            this.$finderMapType = finderMapType;
            this.$facilityId = str;
            this.$category = str2;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return FinderFragment.this.new C03511(this.$finderMapType, this.$facilityId, this.$category, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
            return ((C03511) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) throws Throwable {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                this.label = 1;
                if (DelayKt.delay(300L, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            FinderFragment.this.showFinderMapType(this.$finderMapType);
            FinderViewModel finderViewModel = FinderFragment.this.finderViewModel;
            if (finderViewModel == null) {
                Intrinsics.throwUninitializedPropertyAccessException("finderViewModel");
                finderViewModel = null;
            }
            finderViewModel.showFinderCategoryFromDeepLink(this.$facilityId, this.$finderMapType, this.$category);
            FinderFragment.this.isShowFinderFromDeepLink = false;
            return Unit.INSTANCE;
        }
    }

    private final void animateBottomSheetSlideIn() {
        FinderViewModel finderViewModel = this.finderViewModel;
        FragmentFinderBinding fragmentFinderBinding = null;
        if (finderViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("finderViewModel");
            finderViewModel = null;
        }
        finderViewModel.onBottomListSheetStateChanged(5);
        FragmentFinderBinding fragmentFinderBinding2 = this.viewBinding;
        if (fragmentFinderBinding2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewBinding");
        } else {
            fragmentFinderBinding = fragmentFinderBinding2;
        }
        fragmentFinderBinding.listContainer.post(new Runnable() { // from class: com.disney.wdpro.facilityui.fragments.FinderFragment$$ExternalSyntheticLambda13
            @Override // java.lang.Runnable
            public final void run() {
                FinderFragment.animateBottomSheetSlideIn$lambda$23(this.f$0);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void animateBottomSheetSlideIn$lambda$23(FinderFragment finderFragment) {
        FinderViewModel finderViewModel = finderFragment.finderViewModel;
        if (finderViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("finderViewModel");
            finderViewModel = null;
        }
        finderViewModel.onBottomListSheetStateChanged(4);
    }

    private final void configureUIListeners() {
        FinderBottomSheetBehavior<?> finderBottomSheetBehavior = this.listBottomSheetBehavior;
        if (finderBottomSheetBehavior != null) {
            finderBottomSheetBehavior.setBottomSheetCallback(new BottomSheetBehavior.BottomSheetCallback() { // from class: com.disney.wdpro.facilityui.fragments.FinderFragment.configureUIListeners.1
                @Override // com.google.android.material.bottomsheet.BottomSheetBehavior.BottomSheetCallback
                public void onSlide(View bottomSheet, float slideOffset) {
                    Intrinsics.checkNotNullParameter(bottomSheet, "bottomSheet");
                }

                @Override // com.google.android.material.bottomsheet.BottomSheetBehavior.BottomSheetCallback
                public void onStateChanged(View bottomSheet, int newState) {
                    Intrinsics.checkNotNullParameter(bottomSheet, "bottomSheet");
                    FinderViewModel finderViewModel = FinderFragment.this.finderViewModel;
                    if (finderViewModel == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("finderViewModel");
                        finderViewModel = null;
                    }
                    finderViewModel.onBottomListSheetStateChanged(newState);
                    FinderFragment.this.setListUpliftLottieViewMargin(newState);
                }
            });
        }
        FinderBottomSheetBehavior<?> finderBottomSheetBehavior2 = this.filterBottomSheetBehavior;
        if (finderBottomSheetBehavior2 != null) {
            finderBottomSheetBehavior2.setBottomSheetCallback(new BottomSheetBehavior.BottomSheetCallback() { // from class: com.disney.wdpro.facilityui.fragments.FinderFragment.configureUIListeners.2
                @Override // com.google.android.material.bottomsheet.BottomSheetBehavior.BottomSheetCallback
                public void onSlide(View bottomSheet, float slideOffset) {
                    Intrinsics.checkNotNullParameter(bottomSheet, "bottomSheet");
                }

                @Override // com.google.android.material.bottomsheet.BottomSheetBehavior.BottomSheetCallback
                public void onStateChanged(View bottomSheet, int newState) {
                    Intrinsics.checkNotNullParameter(bottomSheet, "bottomSheet");
                    FinderViewModel finderViewModel = FinderFragment.this.finderViewModel;
                    if (finderViewModel == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("finderViewModel");
                        finderViewModel = null;
                    }
                    finderViewModel.onBottomFilterSheetStateChanged(newState);
                }
            });
        }
        final FragmentFinderBinding fragmentFinderBinding = this.viewBinding;
        if (fragmentFinderBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewBinding");
            fragmentFinderBinding = null;
        }
        FinderBottomSheetBehavior<?> finderBottomSheetBehavior3 = this.listBottomSheetBehavior;
        if (finderBottomSheetBehavior3 != null) {
            finderBottomSheetBehavior3.setOnOutsideOfCollapseListClickListener(new Function0() { // from class: com.disney.wdpro.facilityui.fragments.FinderFragment$$ExternalSyntheticLambda14
                @Override // kotlin.jvm.functions.Function0
                /* JADX INFO: renamed from: invoke */
                public final Object mo3339invoke() {
                    return FinderFragment.configureUIListeners$lambda$22$lambda$17(this.f$0, fragmentFinderBinding);
                }
            });
        }
        fragmentFinderBinding.mapSearchLayout.setAnalyticsHelper(getAnalyticsHelper());
        MapSearchLayout mapSearchLayout = fragmentFinderBinding.mapSearchLayout;
        if (mapSearchLayout != null) {
            mapSearchLayout.setOnSearchSubmitListener(new MapSearchLayout.OnSearchSubmitListener() { // from class: com.disney.wdpro.facilityui.fragments.FinderFragment$configureUIListeners$3$2
                @Override // com.disney.wdpro.facilityui.views.search.MapSearchLayout.OnSearchSubmitListener
                public void onSearchSubmit(String query) {
                    if (query != null) {
                        FinderFragment finderFragment = this.this$0;
                        finderFragment.initSearchView(SearchShowState.SEARCH_BAR_STATE, query);
                        FinderViewModel finderViewModel = finderFragment.finderViewModel;
                        BaymaxFinderListener baymaxFinderListener = null;
                        if (finderViewModel == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("finderViewModel");
                            finderViewModel = null;
                        }
                        finderViewModel.searchData(query);
                        BuildersKt__Builders_commonKt.launch$default(LifecycleOwnerKt.getLifecycleScope(finderFragment), null, null, new FinderFragment$configureUIListeners$3$2$onSearchSubmit$1$1(finderFragment, null), 3, null);
                        FinderMapType finderMapType = finderFragment.mapType;
                        FinderMapType finderMapType2 = FinderMapType.PREVIEW;
                        finderFragment.previewSearchDirect = finderMapType == finderMapType2;
                        if (finderFragment.mapType == finderMapType2) {
                            BaymaxFinderListener baymaxFinderListener2 = finderFragment.finderListener;
                            if (baymaxFinderListener2 == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("finderListener");
                            } else {
                                baymaxFinderListener = baymaxFinderListener2;
                            }
                            baymaxFinderListener.showTab(false);
                        }
                    }
                }
            });
        }
        fragmentFinderBinding.searchBarLL.setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.facilityui.fragments.FinderFragment$$ExternalSyntheticLambda15
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                FinderFragment.configureUIListeners$lambda$22$lambda$18(this.f$0, view);
            }
        });
        MapSearchLayout mapSearchLayout2 = fragmentFinderBinding.mapSearchLayout;
        if (mapSearchLayout2 != null) {
            mapSearchLayout2.setOnSearchStatusChangeListener(new MapSearchLayout.OnSearchStatusChangeListener() { // from class: com.disney.wdpro.facilityui.fragments.FinderFragment$configureUIListeners$3$4
                @Override // com.disney.wdpro.facilityui.views.search.MapSearchLayout.OnSearchStatusChangeListener
                public void onCancelSearchClick() {
                    this.this$0.initSearchView(SearchShowState.DEFAULT_SEARCH_STATE, "");
                    this.this$0.resetFinderMapState();
                }
            });
        }
        fragmentFinderBinding.exitTitle.setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.facilityui.fragments.FinderFragment$$ExternalSyntheticLambda16
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                FinderFragment.configureUIListeners$lambda$22$lambda$19(this.f$0, view);
            }
        });
        fragmentFinderBinding.searchIcon.setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.facilityui.fragments.FinderFragment$$ExternalSyntheticLambda17
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                FinderFragment.configureUIListeners$lambda$22$lambda$20(this.f$0, view);
            }
        });
        fragmentFinderBinding.viewMapButtons.setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.facilityui.fragments.FinderFragment$$ExternalSyntheticLambda18
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                FinderFragment.configureUIListeners$lambda$22$lambda$21(this.f$0, view);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit configureUIListeners$lambda$22$lambda$17(FinderFragment finderFragment, FragmentFinderBinding fragmentFinderBinding) {
        FinderBottomSheetBehavior.Companion companion = FinderBottomSheetBehavior.INSTANCE;
        FrameLayout listContainer = fragmentFinderBinding.listContainer;
        Intrinsics.checkNotNullExpressionValue(listContainer, "listContainer");
        DensityUtils densityUtils = DensityUtils.INSTANCE;
        Context contextRequireContext = finderFragment.requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
        finderFragment.listBottomSheetBehavior = companion.from((View) listContainer, densityUtils.dipToPx(contextRequireContext, finderFragment.marginBottomStatusCollapsed));
        FinderViewModel finderViewModel = finderFragment.finderViewModel;
        if (finderViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("finderViewModel");
            finderViewModel = null;
        }
        finderViewModel.onOutsideOfCollapseListClicked();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    @SensorsDataInstrumented
    public static final void configureUIListeners$lambda$22$lambda$18(FinderFragment finderFragment, View view) {
        NBSActionInstrumentation.onClickEventEnter(view);
        finderFragment.initSearchView(SearchShowState.POPULAR_RECOMMEND_SEARCH_STATE, finderFragment.currentSearchContent);
        SensorsDataAutoTrackHelper.trackViewOnClick(view);
        NBSActionInstrumentation.onClickEventExit();
    }

    /* JADX INFO: Access modifiers changed from: private */
    @SensorsDataInstrumented
    public static final void configureUIListeners$lambda$22$lambda$19(FinderFragment finderFragment, View view) {
        NBSActionInstrumentation.onClickEventEnter(view);
        finderFragment.onBackPressed();
        SensorsDataAutoTrackHelper.trackViewOnClick(view);
        NBSActionInstrumentation.onClickEventExit();
    }

    /* JADX INFO: Access modifiers changed from: private */
    @SensorsDataInstrumented
    public static final void configureUIListeners$lambda$22$lambda$20(FinderFragment finderFragment, View view) {
        NBSActionInstrumentation.onClickEventEnter(view);
        FinderBottomSheetBehavior<?> finderBottomSheetBehavior = finderFragment.listBottomSheetBehavior;
        if (finderBottomSheetBehavior != null) {
            finderBottomSheetBehavior.setState(5);
        }
        finderFragment.initSearchView(SearchShowState.POPULAR_RECOMMEND_SEARCH_STATE, "");
        finderFragment.getAnalyticsHelper().trackEvent(FinderAnalyticsConstants.SEARCH_ICON_CLICK_ACTION, Maps.immutableEntry("screen_type", "map"), Maps.immutableEntry("page_name", "content/map"));
        SensorsDataAutoTrackHelper.trackViewOnClick(view);
        NBSActionInstrumentation.onClickEventExit();
    }

    /* JADX INFO: Access modifiers changed from: private */
    @SensorsDataInstrumented
    public static final void configureUIListeners$lambda$22$lambda$21(FinderFragment finderFragment, View view) {
        NBSActionInstrumentation.onClickEventEnter(view);
        FinderViewModel finderViewModel = finderFragment.finderViewModel;
        if (finderViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("finderViewModel");
            finderViewModel = null;
        }
        finderViewModel.onLocateMeClicked();
        SensorsDataAutoTrackHelper.trackViewOnClick(view);
        NBSActionInstrumentation.onClickEventExit();
    }

    private final void dismissCardInfoDetailDialog() {
        this.isShowMapCard = false;
        BaymaxMapFragment baymaxMapFragment = this.mapFragment;
        BaymaxMapFragment baymaxMapFragment2 = null;
        if (baymaxMapFragment == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mapFragment");
            baymaxMapFragment = null;
        }
        baymaxMapFragment.refreshPinSelectedStatus();
        BaymaxMapFragment baymaxMapFragment3 = this.mapFragment;
        if (baymaxMapFragment3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mapFragment");
        } else {
            baymaxMapFragment2 = baymaxMapFragment3;
        }
        baymaxMapFragment2.hiddenBottomCard();
    }

    private final int getListViewTopMarginPx() {
        return (int) getResources().getDimension(R.dimen.margin_xmedium);
    }

    private final void hiddenBottomCard() {
        BaymaxMapFragment baymaxMapFragment = this.mapFragment;
        if (baymaxMapFragment == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mapFragment");
            baymaxMapFragment = null;
        }
        baymaxMapFragment.hiddenBottomCard();
    }

    private final void initLocationPermissionDialog() {
        FinderUtils finderUtils = FinderUtils.INSTANCE;
        Context contextRequireContext = requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
        finderUtils.showLocationPermissionDialog(contextRequireContext, getAnalyticsHelper());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void initSearchView(SearchShowState searchShowState, String searchContent) {
        dismissCardInfoDetailDialog();
        this.currentSearchShowState = searchShowState;
        FragmentFinderBinding fragmentFinderBinding = this.viewBinding;
        FinderViewModel finderViewModel = null;
        if (fragmentFinderBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewBinding");
            fragmentFinderBinding = null;
        }
        int i = WhenMappings.$EnumSwitchMapping$1[searchShowState.ordinal()];
        if (i == 1) {
            fragmentFinderBinding.exitTitle.setVisibility(0);
            fragmentFinderBinding.searchIcon.setVisibility(0);
            fragmentFinderBinding.mapSearchLayout.setVisibility(8);
            fragmentFinderBinding.searchBarLL.setVisibility(8);
            this.isSearchViewOnBack = false;
            FinderViewModel finderViewModel2 = this.finderViewModel;
            if (finderViewModel2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("finderViewModel");
            } else {
                finderViewModel = finderViewModel2;
            }
            finderViewModel.getShowSearchTitleTipsText().setValue(new Pair("", Boolean.FALSE));
            return;
        }
        if (i != 2) {
            if (i != 3) {
                throw new NoWhenBranchMatchedException();
            }
            fragmentFinderBinding.exitTitle.setVisibility(8);
            fragmentFinderBinding.searchIcon.setVisibility(8);
            fragmentFinderBinding.mapSearchLayout.setVisibility(8);
            fragmentFinderBinding.searchBarLL.setVisibility(0);
            this.isSearchViewOnBack = true;
            this.currentSearchContent = searchContent;
            fragmentFinderBinding.searchBarTextTv.setText(searchContent);
            return;
        }
        fragmentFinderBinding.exitTitle.setVisibility(8);
        fragmentFinderBinding.searchIcon.setVisibility(8);
        fragmentFinderBinding.mapSearchLayout.setVisibility(0);
        fragmentFinderBinding.searchBarLL.setVisibility(8);
        fragmentFinderBinding.mapSearchLayout.setSearchEditTextFocus(true);
        this.isSearchViewOnBack = true;
        FinderViewModel finderViewModel3 = this.finderViewModel;
        if (finderViewModel3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("finderViewModel");
        } else {
            finderViewModel = finderViewModel3;
        }
        finderViewModel.quireSearchHotWord();
    }

    private final void initViewAccessibility() {
        FragmentFinderBinding fragmentFinderBinding = this.viewBinding;
        if (fragmentFinderBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewBinding");
            fragmentFinderBinding = null;
        }
        AccessibilityUtil.setAccessibilityDelegate(fragmentFinderBinding.exitTitle, Button.class.getName());
        LinearLayout linearLayout = fragmentFinderBinding.viewMapButtons;
        Context context = getContext();
        AccessibilityUtil.setAccessibilityDelegate(linearLayout, context != null ? context.getString(R.string.accessibility_location_me_button_content_description) : null, Button.class.getName());
        ImageView imageView = fragmentFinderBinding.searchIcon;
        Context context2 = getContext();
        AccessibilityUtil.setAccessibilityDelegate(imageView, context2 != null ? context2.getString(R.string.finder_search_text) : null, Button.class.getName());
    }

    private final void initializeUIComponents(Bundle savedInstanceState) {
        FinderBottomSheetBehavior.Companion companion = FinderBottomSheetBehavior.INSTANCE;
        FragmentFinderBinding fragmentFinderBinding = this.viewBinding;
        BaymaxFinderListFragment baymaxFinderListFragment = null;
        if (fragmentFinderBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewBinding");
            fragmentFinderBinding = null;
        }
        FrameLayout listContainer = fragmentFinderBinding.listContainer;
        Intrinsics.checkNotNullExpressionValue(listContainer, "listContainer");
        DensityUtils densityUtils = DensityUtils.INSTANCE;
        Context contextRequireContext = requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
        this.listBottomSheetBehavior = companion.from((View) listContainer, densityUtils.dipToPx(contextRequireContext, this.marginBottomStatusCollapsed));
        FragmentFinderBinding fragmentFinderBinding2 = this.viewBinding;
        if (fragmentFinderBinding2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewBinding");
            fragmentFinderBinding2 = null;
        }
        FrameLayout filterContainer = fragmentFinderBinding2.filterContainer;
        Intrinsics.checkNotNullExpressionValue(filterContainer, "filterContainer");
        this.filterBottomSheetBehavior = companion.from((View) filterContainer, 0.65d);
        FragmentTransaction fragmentTransactionBeginTransaction = getChildFragmentManager().beginTransaction();
        Intrinsics.checkNotNullExpressionValue(fragmentTransactionBeginTransaction, "beginTransaction(...)");
        Fragment fragmentFindFragmentById = getChildFragmentManager().findFragmentById(R.id.finderContent);
        if (fragmentFindFragmentById == null) {
            BaymaxMapFragment baymaxMapFragmentNewInstance$default = BaymaxMapFragment.Companion.newInstance$default(BaymaxMapFragment.INSTANCE, false, 1, null);
            this.mapFragment = baymaxMapFragmentNewInstance$default;
            int i = R.id.finderContent;
            if (baymaxMapFragmentNewInstance$default == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mapFragment");
                baymaxMapFragmentNewInstance$default = null;
            }
            fragmentTransactionBeginTransaction.add(i, baymaxMapFragmentNewInstance$default);
            AnalyticsHelper analyticsHelper = getAnalyticsHelper();
            if (analyticsHelper != null) {
                analyticsHelper.trackEvent("map_view", Maps.immutableEntry("entry_point", FinderAnalyticsConstants.FINDER_MAP_ENTRY_BOTTOM_NAVIGATION), Maps.immutableEntry("screen_type", "map"), Maps.immutableEntry("page_name", "content/map"));
            }
        } else {
            this.mapFragment = (BaymaxMapFragment) fragmentFindFragmentById;
        }
        Fragment fragmentFindFragmentById2 = getChildFragmentManager().findFragmentById(R.id.listContainer);
        if (fragmentFindFragmentById2 == null) {
            BaymaxFinderListFragment baymaxFinderListFragmentNewInstance = BaymaxFinderListFragment.INSTANCE.newInstance(FinderViewModel.class);
            this.listFragment = baymaxFinderListFragmentNewInstance;
            int i2 = R.id.listContainer;
            if (baymaxFinderListFragmentNewInstance == null) {
                Intrinsics.throwUninitializedPropertyAccessException("listFragment");
            } else {
                baymaxFinderListFragment = baymaxFinderListFragmentNewInstance;
            }
            Intrinsics.checkNotNull(fragmentTransactionBeginTransaction.add(i2, baymaxFinderListFragment));
        } else {
            this.listFragment = (BaymaxFinderListFragment) fragmentFindFragmentById2;
        }
        fragmentTransactionBeginTransaction.commit();
        configureUIListeners();
    }

    private final void observeLiveDataObjects() {
        final FragmentFinderBinding fragmentFinderBinding = this.viewBinding;
        FinderViewModel finderViewModel = null;
        if (fragmentFinderBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewBinding");
            fragmentFinderBinding = null;
        }
        FinderViewModel finderViewModel2 = this.finderViewModel;
        if (finderViewModel2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("finderViewModel");
            finderViewModel2 = null;
        }
        manage(finderViewModel2.groupedFacilities()).observe(getViewLifecycleOwner(), new Observer() { // from class: com.disney.wdpro.facilityui.fragments.FinderFragment$$ExternalSyntheticLambda0
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                FinderFragment.observeLiveDataObjects$lambda$15$lambda$1(fragmentFinderBinding, (ImmutableListMultimap) obj);
            }
        });
        FinderViewModel finderViewModel3 = this.finderViewModel;
        if (finderViewModel3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("finderViewModel");
            finderViewModel3 = null;
        }
        manage(finderViewModel3.bottomListSheetState()).observe(getViewLifecycleOwner(), new Observer() { // from class: com.disney.wdpro.facilityui.fragments.FinderFragment$$ExternalSyntheticLambda4
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                FinderFragment.observeLiveDataObjects$lambda$15$lambda$2(this.f$0, fragmentFinderBinding, ((Integer) obj).intValue());
            }
        });
        FinderViewModel finderViewModel4 = this.finderViewModel;
        if (finderViewModel4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("finderViewModel");
            finderViewModel4 = null;
        }
        manage(finderViewModel4.bottomFilterSheetState()).observe(getViewLifecycleOwner(), new Observer() { // from class: com.disney.wdpro.facilityui.fragments.FinderFragment$$ExternalSyntheticLambda5
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                FinderFragment.observeLiveDataObjects$lambda$15$lambda$3(this.f$0, ((Integer) obj).intValue());
            }
        });
        FinderViewModel finderViewModel5 = this.finderViewModel;
        if (finderViewModel5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("finderViewModel");
            finderViewModel5 = null;
        }
        manage(finderViewModel5.facilitySelected()).observe(getViewLifecycleOwner(), new Observer() { // from class: com.disney.wdpro.facilityui.fragments.FinderFragment$$ExternalSyntheticLambda6
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                FinderFragment.observeLiveDataObjects$lambda$15$lambda$4(this.f$0, (Pair) obj);
            }
        });
        FinderViewModel finderViewModel6 = this.finderViewModel;
        if (finderViewModel6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("finderViewModel");
            finderViewModel6 = null;
        }
        manage(finderViewModel6.isGuestOnProperty()).observe(getViewLifecycleOwner(), new Observer() { // from class: com.disney.wdpro.facilityui.fragments.FinderFragment$$ExternalSyntheticLambda7
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                FinderFragment.observeLiveDataObjects$lambda$15$lambda$5(this.f$0, ((Boolean) obj).booleanValue());
            }
        });
        FinderViewModel finderViewModel7 = this.finderViewModel;
        if (finderViewModel7 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("finderViewModel");
            finderViewModel7 = null;
        }
        manage(finderViewModel7.mapBottomCardHeight()).observe(getViewLifecycleOwner(), new Observer() { // from class: com.disney.wdpro.facilityui.fragments.FinderFragment$$ExternalSyntheticLambda8
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                FinderFragment.observeLiveDataObjects$lambda$15$lambda$6(this.f$0, fragmentFinderBinding, ((Integer) obj).intValue());
            }
        });
        FinderViewModel finderViewModel8 = this.finderViewModel;
        if (finderViewModel8 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("finderViewModel");
            finderViewModel8 = null;
        }
        manage(finderViewModel8.getLocateMeShowStatus()).observe(getViewLifecycleOwner(), new Observer() { // from class: com.disney.wdpro.facilityui.fragments.FinderFragment$$ExternalSyntheticLambda9
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                FinderFragment.observeLiveDataObjects$lambda$15$lambda$7(this.f$0, fragmentFinderBinding, ((Boolean) obj).booleanValue());
            }
        });
        FinderViewModel finderViewModel9 = this.finderViewModel;
        if (finderViewModel9 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("finderViewModel");
            finderViewModel9 = null;
        }
        manage(finderViewModel9.mapStatusChanged()).observe(getViewLifecycleOwner(), new Observer() { // from class: com.disney.wdpro.facilityui.fragments.FinderFragment$$ExternalSyntheticLambda10
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                FinderFragment.observeLiveDataObjects$lambda$15$lambda$8(this.f$0, (Unit) obj);
            }
        });
        FinderViewModel finderViewModel10 = this.finderViewModel;
        if (finderViewModel10 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("finderViewModel");
            finderViewModel10 = null;
        }
        manage(finderViewModel10.mapOnClickEvent()).observe(getViewLifecycleOwner(), new Observer() { // from class: com.disney.wdpro.facilityui.fragments.FinderFragment$$ExternalSyntheticLambda11
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                FinderFragment.observeLiveDataObjects$lambda$15$lambda$9(this.f$0, (Unit) obj);
            }
        });
        FinderViewModel finderViewModel11 = this.finderViewModel;
        if (finderViewModel11 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("finderViewModel");
            finderViewModel11 = null;
        }
        manage(finderViewModel11.mapPhysicalBackClickEvent()).observe(getViewLifecycleOwner(), new Observer() { // from class: com.disney.wdpro.facilityui.fragments.FinderFragment$$ExternalSyntheticLambda12
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                FinderFragment.observeLiveDataObjects$lambda$15$lambda$10(this.f$0, (Unit) obj);
            }
        });
        FinderViewModel finderViewModel12 = this.finderViewModel;
        if (finderViewModel12 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("finderViewModel");
            finderViewModel12 = null;
        }
        manage(finderViewModel12.distanceRefreshEvent()).observe(getViewLifecycleOwner(), new Observer() { // from class: com.disney.wdpro.facilityui.fragments.FinderFragment$$ExternalSyntheticLambda1
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                FinderFragment.observeLiveDataObjects$lambda$15$lambda$11(this.f$0, (Unit) obj);
            }
        });
        FinderViewModel finderViewModel13 = this.finderViewModel;
        if (finderViewModel13 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("finderViewModel");
            finderViewModel13 = null;
        }
        manage(finderViewModel13.getSearchHotWordBean()).observe(getViewLifecycleOwner(), new FinderFragment$sam$androidx_lifecycle_Observer$0(new Function1() { // from class: com.disney.wdpro.facilityui.fragments.FinderFragment$$ExternalSyntheticLambda2
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return FinderFragment.observeLiveDataObjects$lambda$15$lambda$14(fragmentFinderBinding, this, (List) obj);
            }
        }));
        FinderViewModel finderViewModel14 = this.finderViewModel;
        if (finderViewModel14 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("finderViewModel");
        } else {
            finderViewModel = finderViewModel14;
        }
        manage(finderViewModel.trackPageViewEvent()).observe(getViewLifecycleOwner(), new FinderFragment$sam$androidx_lifecycle_Observer$0(new Function1() { // from class: com.disney.wdpro.facilityui.fragments.FinderFragment$$ExternalSyntheticLambda3
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return FinderFragment.observeLiveDataObjects$lambda$16(this.f$0, (Unit) obj);
            }
        }));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void observeLiveDataObjects$lambda$15$lambda$1(FragmentFinderBinding fragmentFinderBinding, ImmutableListMultimap groupedFacilities) {
        Intrinsics.checkNotNullParameter(groupedFacilities, "groupedFacilities");
        ViewStub viewStub = fragmentFinderBinding.staticMapStub;
        if (viewStub != null) {
            viewStub.setVisibility(8);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void observeLiveDataObjects$lambda$15$lambda$10(FinderFragment finderFragment, Unit it) {
        Intrinsics.checkNotNullParameter(it, "it");
        if (finderFragment.isSearchViewOnBack) {
            finderFragment.onBackPressed();
            return;
        }
        finderFragment.dismissCardInfoDetailDialog();
        if (finderFragment.mapType == FinderMapType.IMMERSE) {
            BuildersKt__Builders_commonKt.launch$default(LifecycleOwnerKt.getLifecycleScope(finderFragment), null, null, new FinderFragment$observeLiveDataObjects$1$10$1(finderFragment, null), 3, null);
        } else {
            BuildersKt__Builders_commonKt.launch$default(LifecycleOwnerKt.getLifecycleScope(finderFragment), null, null, new FinderFragment$observeLiveDataObjects$1$10$2(finderFragment, null), 3, null);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void observeLiveDataObjects$lambda$15$lambda$11(FinderFragment finderFragment, Unit it) {
        Intrinsics.checkNotNullParameter(it, "it");
        BaymaxFinderListFragment baymaxFinderListFragment = finderFragment.listFragment;
        if (baymaxFinderListFragment == null) {
            Intrinsics.throwUninitializedPropertyAccessException("listFragment");
            baymaxFinderListFragment = null;
        }
        baymaxFinderListFragment.refreshDistanceInfo();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit observeLiveDataObjects$lambda$15$lambda$14(FragmentFinderBinding fragmentFinderBinding, FinderFragment finderFragment, List list) {
        Object next;
        Object next2;
        if (list != null && !list.isEmpty()) {
            List list2 = list;
            Iterator it = list2.iterator();
            do {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
            } while (!StringsKt.equals(finderFragment.searchHotWordCategory, ((SearchHotWordBean) next).getCategory(), true));
            SearchHotWordBean searchHotWordBean = (SearchHotWordBean) next;
            List<String> word = searchHotWordBean != null ? searchHotWordBean.getWord() : null;
            Iterator it2 = list2.iterator();
            do {
                if (!it2.hasNext()) {
                    next2 = null;
                    break;
                }
                next2 = it2.next();
            } while (!StringsKt.equals(finderFragment.searchHotWordCategory, ((SearchHotWordBean) next2).getCategory(), true));
            SearchHotWordBean searchHotWordBean2 = (SearchHotWordBean) next2;
            fragmentFinderBinding.mapSearchLayout.loadSearchView(searchHotWordBean2 != null ? searchHotWordBean2.getSearchBarWords() : null, word);
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void observeLiveDataObjects$lambda$15$lambda$2(FinderFragment finderFragment, FragmentFinderBinding fragmentFinderBinding, int i) {
        FinderBottomSheetBehavior<?> finderBottomSheetBehavior;
        FinderBottomSheetBehavior<?> finderBottomSheetBehavior2 = finderFragment.listBottomSheetBehavior;
        if (finderBottomSheetBehavior2 != null) {
            finderBottomSheetBehavior2.setState(i);
        }
        FinderViewModel finderViewModel = finderFragment.finderViewModel;
        BaymaxFinderListFragment baymaxFinderListFragment = null;
        if (finderViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("finderViewModel");
            finderViewModel = null;
        }
        FinderBottomSheetBehavior<?> finderBottomSheetBehavior3 = finderFragment.listBottomSheetBehavior;
        finderViewModel.setList(!(finderBottomSheetBehavior3 != null && finderBottomSheetBehavior3.getState() == 5));
        if (i == 4) {
            finderFragment.resetLocateMargin(true);
            finderFragment.initSearchView(finderFragment.currentSearchShowState, finderFragment.currentSearchContent);
            fragmentFinderBinding.exitTitle.setVisibility(0);
            BaymaxFinderListFragment baymaxFinderListFragment2 = finderFragment.listFragment;
            if (baymaxFinderListFragment2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("listFragment");
            } else {
                baymaxFinderListFragment = baymaxFinderListFragment2;
            }
            baymaxFinderListFragment.changeViewMask(true);
            return;
        }
        if (i != 3) {
            if (fragmentFinderBinding.exitTitle.getVisibility() != 0 || i != 5 || finderFragment.isShowMapCard || (finderBottomSheetBehavior = finderFragment.listBottomSheetBehavior) == null) {
                return;
            }
            finderBottomSheetBehavior.setState(4);
            return;
        }
        FinderViewModel finderViewModel2 = finderFragment.finderViewModel;
        if (finderViewModel2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("finderViewModel");
            finderViewModel2 = null;
        }
        if (finderViewModel2.getIsFinderList()) {
            finderFragment.initSearchView(finderFragment.currentSearchShowState, finderFragment.currentSearchContent);
            fragmentFinderBinding.exitTitle.setVisibility(8);
        }
        BaymaxFinderListFragment baymaxFinderListFragment3 = finderFragment.listFragment;
        if (baymaxFinderListFragment3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("listFragment");
        } else {
            baymaxFinderListFragment = baymaxFinderListFragment3;
        }
        baymaxFinderListFragment.changeViewMask(false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void observeLiveDataObjects$lambda$15$lambda$3(FinderFragment finderFragment, int i) {
        FinderBottomSheetBehavior<?> finderBottomSheetBehavior = finderFragment.filterBottomSheetBehavior;
        if (finderBottomSheetBehavior != null) {
            finderBottomSheetBehavior.setState(i);
        }
        FinderViewModel finderViewModel = finderFragment.finderViewModel;
        if (finderViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("finderViewModel");
            finderViewModel = null;
        }
        FinderBottomSheetBehavior<?> finderBottomSheetBehavior2 = finderFragment.filterBottomSheetBehavior;
        boolean z = false;
        if (finderBottomSheetBehavior2 != null && finderBottomSheetBehavior2.getState() == 5) {
            z = true;
        }
        finderViewModel.setFilter(!z);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void observeLiveDataObjects$lambda$15$lambda$4(FinderFragment finderFragment, Pair detailState) {
        Intrinsics.checkNotNullParameter(detailState, "detailState");
        IntentNavigationEntry intentNavigationEntryBuild = ((IntentNavigationEntry.Builder) new IntentNavigationEntry.Builder(FinderDetailsActivity.createDummyTypeIntentForFacility(finderFragment.requireContext(), (FinderItem) detailState.getFirst(), null, "", "", false)).withAnimations(new SlidingFromRightAnimation())).build();
        ComponentActivity parentFragment = finderFragment.getParentFragment() != null ? finderFragment.getParentFragment() : finderFragment.getActivity();
        if (parentFragment instanceof NavigationExecutor) {
            ((NavigationExecutor) parentFragment).navigate(null, intentNavigationEntryBuild);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void observeLiveDataObjects$lambda$15$lambda$5(FinderFragment finderFragment, boolean z) {
        BaymaxFinderListener baymaxFinderListener = finderFragment.finderListener;
        if (baymaxFinderListener == null) {
            Intrinsics.throwUninitializedPropertyAccessException("finderListener");
            baymaxFinderListener = null;
        }
        baymaxFinderListener.onGuestOnProperty(z);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void observeLiveDataObjects$lambda$15$lambda$6(FinderFragment finderFragment, FragmentFinderBinding fragmentFinderBinding, int i) {
        finderFragment.resetLocateMargin(false);
        finderFragment.isShowMapCard = i != 0;
        if (i <= 0) {
            fragmentFinderBinding.viewMapButtons.setVisibility(0);
            return;
        }
        fragmentFinderBinding.exitTitle.setVisibility(0);
        fragmentFinderBinding.viewMapButtons.setVisibility(8);
        FinderBottomSheetBehavior<?> finderBottomSheetBehavior = finderFragment.listBottomSheetBehavior;
        if (finderBottomSheetBehavior != null) {
            finderBottomSheetBehavior.setState(5);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void observeLiveDataObjects$lambda$15$lambda$7(FinderFragment finderFragment, FragmentFinderBinding fragmentFinderBinding, boolean z) {
        if (finderFragment.isLocateButtonShow) {
            fragmentFinderBinding.viewMapButtons.setVisibility(z ? 0 : 8);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void observeLiveDataObjects$lambda$15$lambda$8(FinderFragment finderFragment, Unit it) {
        Intrinsics.checkNotNullParameter(it, "it");
        if (finderFragment.isShowFinderFromDeepLink) {
            return;
        }
        FinderMapType finderMapType = finderFragment.mapType;
        if (finderMapType == FinderMapType.PREVIEW || finderMapType == FinderMapType.LIST) {
            if (finderFragment.firstLoad || finderFragment.isShowMapCard) {
                finderFragment.firstLoad = false;
                return;
            }
            if (!finderFragment.isSearchViewOnBack) {
                finderFragment.showFinderMapType(FinderMapType.IMMERSE);
                return;
            }
            FinderBottomSheetBehavior<?> finderBottomSheetBehavior = finderFragment.listBottomSheetBehavior;
            if (finderBottomSheetBehavior != null) {
                finderBottomSheetBehavior.setState(4);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void observeLiveDataObjects$lambda$15$lambda$9(FinderFragment finderFragment, Unit it) {
        Intrinsics.checkNotNullParameter(it, "it");
        if (AccessibilityUtil.getInstance(finderFragment.requireContext()).isAccessibilityService()) {
            return;
        }
        finderFragment.dismissCardInfoDetailDialog();
        BuildersKt__Builders_commonKt.launch$default(LifecycleOwnerKt.getLifecycleScope(finderFragment), null, null, new FinderFragment$observeLiveDataObjects$1$9$1(finderFragment, null), 3, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit observeLiveDataObjects$lambda$16(FinderFragment finderFragment, Unit unit) {
        finderFragment.trackPageViewEvent();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void resetFinderMapState() {
        FinderViewModel finderViewModel = null;
        if (this.mapType == FinderMapType.IMMERSE) {
            FragmentFinderBinding fragmentFinderBinding = this.viewBinding;
            if (fragmentFinderBinding == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewBinding");
                fragmentFinderBinding = null;
            }
            fragmentFinderBinding.exitTitle.setVisibility(0);
        }
        hiddenBottomCard();
        FinderViewModel finderViewModel2 = this.finderViewModel;
        if (finderViewModel2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("finderViewModel");
            finderViewModel2 = null;
        }
        finderViewModel2.setFinderList(true);
        BaymaxFinderListFragment baymaxFinderListFragment = this.listFragment;
        if (baymaxFinderListFragment == null) {
            Intrinsics.throwUninitializedPropertyAccessException("listFragment");
            baymaxFinderListFragment = null;
        }
        baymaxFinderListFragment.changeCategoryAndSortStatus(true);
        BuildersKt__Builders_commonKt.launch$default(LifecycleOwnerKt.getLifecycleScope(this), null, null, new C03491(null), 3, null);
        if (this.previewSearchDirect) {
            BaymaxFinderListener baymaxFinderListener = this.finderListener;
            if (baymaxFinderListener == null) {
                Intrinsics.throwUninitializedPropertyAccessException("finderListener");
                baymaxFinderListener = null;
            }
            baymaxFinderListener.showTab(true);
            this.previewSearchDirect = false;
        }
        FinderViewModel finderViewModel3 = this.finderViewModel;
        if (finderViewModel3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("finderViewModel");
            finderViewModel3 = null;
        }
        if (finderViewModel3.getSelectedItem() == null) {
            FinderBottomSheetBehavior<?> finderBottomSheetBehavior = this.listBottomSheetBehavior;
            if (finderBottomSheetBehavior != null) {
                finderBottomSheetBehavior.setState(4);
                return;
            }
            return;
        }
        FinderViewModel finderViewModel4 = this.finderViewModel;
        if (finderViewModel4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("finderViewModel");
        } else {
            finderViewModel = finderViewModel4;
        }
        finderViewModel.recoverPinStackDialog();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void setListUpliftLottieViewMargin(int sheetState) {
        FragmentFinderBinding fragmentFinderBinding;
        if (isAdded()) {
            boolean z = SharedPreferenceUtility.getBoolean(requireContext(), this.firstListUplift, false);
            FragmentFinderBinding fragmentFinderBinding2 = null;
            if (sheetState != 3) {
                if (sheetState == 4) {
                    if (z) {
                        return;
                    }
                    BuildersKt__Builders_commonKt.launch$default(LifecycleOwnerKt.getLifecycleScope(this), Dispatchers.getMain(), null, new C03501(null), 2, null);
                    return;
                } else {
                    FragmentFinderBinding fragmentFinderBinding3 = this.viewBinding;
                    if (fragmentFinderBinding3 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("viewBinding");
                    } else {
                        fragmentFinderBinding2 = fragmentFinderBinding3;
                    }
                    fragmentFinderBinding2.listUpliftLottieView.setVisibility(8);
                    return;
                }
            }
            if (this.deepLinkFinderMapType == FinderMapType.LIST) {
                this.deepLinkFinderMapType = null;
            } else if (!z) {
                SharedPreferenceUtility.putBoolean(requireContext(), this.firstListUplift, true);
            }
            FragmentFinderBinding fragmentFinderBinding4 = this.viewBinding;
            if (fragmentFinderBinding4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewBinding");
                fragmentFinderBinding = null;
            } else {
                fragmentFinderBinding = fragmentFinderBinding4;
            }
            fragmentFinderBinding.listUpliftLottieView.setVisibility(8);
        }
    }

    public static /* synthetic */ void showFinderFromDeepLink$default(FinderFragment finderFragment, String str, FinderMapType finderMapType, String str2, int i, Object obj) {
        if ((i & 1) != 0) {
            str = null;
        }
        finderFragment.showFinderFromDeepLink(str, finderMapType, str2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void showListUpliftLottieView() {
        FragmentFinderBinding fragmentFinderBinding = this.viewBinding;
        if (fragmentFinderBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewBinding");
            fragmentFinderBinding = null;
        }
        DensityUtils densityUtils = DensityUtils.INSTANCE;
        Context contextRequireContext = requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
        int iDipToPx = densityUtils.dipToPx(contextRequireContext, this.marginBottomStatusCollapsed) + getListViewTopMarginPx();
        ViewGroup.LayoutParams layoutParams = fragmentFinderBinding.listUpliftLottieView.getLayoutParams();
        Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type android.widget.RelativeLayout.LayoutParams");
        RelativeLayout.LayoutParams layoutParams2 = (RelativeLayout.LayoutParams) layoutParams;
        layoutParams2.bottomMargin = iDipToPx;
        fragmentFinderBinding.listUpliftLottieView.setLayoutParams(layoutParams2);
        fragmentFinderBinding.listUpliftLottieView.setVisibility(0);
        LanguageChangeManager languageChangeManager = LanguageChangeManager.INSTANCE;
        Context contextRequireContext2 = requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext2, "requireContext(...)");
        fragmentFinderBinding.listUpliftLottieView.setAnimation(languageChangeManager.isSimpleChinese(contextRequireContext2) ? "finder_map_list_uplift_animation_zh.json" : "finder_map_list_uplift_animation_en.json");
        fragmentFinderBinding.listUpliftLottieView.playAnimation();
        trackUpliftLottieViewEvent();
    }

    private final void trackPageViewEvent() {
        getAnalyticsHelper().trackEvent("page_view", Maps.immutableEntry("screen_type", "map"), Maps.immutableEntry("page_name", "content/map"));
    }

    private final void trackUpliftLottieViewEvent() {
        AnalyticsHelper analyticsHelper = getAnalyticsHelper();
        if (analyticsHelper != null) {
            analyticsHelper.trackEvent("user_alert_view", Maps.immutableEntry("screen_type", "map"), Maps.immutableEntry("page_name", "content/map"), Maps.immutableEntry(FinderAnalyticsConstants.FINDER_MAP_USER_ALERT_TEXT, FinderAnalyticsConstants.FINDER_MAP_TRY_SWIPING_UP_VALUE));
        }
    }

    public final AnalyticsHelper getAnalyticsHelper() {
        AnalyticsHelper analyticsHelper = this.analyticsHelper;
        if (analyticsHelper != null) {
            return analyticsHelper;
        }
        Intrinsics.throwUninitializedPropertyAccessException("analyticsHelper");
        return null;
    }

    @Override // com.disney.wdpro.commons.BaseFragment
    public String getAnalyticsPageName() {
        return "ignore";
    }

    @Override // com.disney.wdpro.commons.BaseFragment, androidx.fragment.app.Fragment
    public /* bridge */ /* synthetic */ CreationExtras getDefaultViewModelCreationExtras() {
        return super.getDefaultViewModelCreationExtras();
    }

    public final FacilityConfig getFacilityConfig() {
        FacilityConfig facilityConfig = this.facilityConfig;
        if (facilityConfig != null) {
            return facilityConfig;
        }
        Intrinsics.throwUninitializedPropertyAccessException("facilityConfig");
        return null;
    }

    public final FacilitySearchManager getFacilitySearchManager() {
        FacilitySearchManager facilitySearchManager = this.facilitySearchManager;
        if (facilitySearchManager != null) {
            return facilitySearchManager;
        }
        Intrinsics.throwUninitializedPropertyAccessException("facilitySearchManager");
        return null;
    }

    /* JADX INFO: renamed from: getFinderMapType, reason: from getter */
    public final FinderMapType getMapType() {
        return this.mapType;
    }

    public final ViewModelProvider.Factory getViewModelFactory() {
        ViewModelProvider.Factory factory = this.viewModelFactory;
        if (factory != null) {
            return factory;
        }
        Intrinsics.throwUninitializedPropertyAccessException("viewModelFactory");
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.disney.wdpro.commons.BaseFragment, androidx.fragment.app.Fragment
    public void onAttach(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        super.onAttach(context);
        Object applicationContext = context.getApplicationContext();
        Intrinsics.checkNotNull(applicationContext, "null cannot be cast to non-null type com.disney.wdpro.facilityui.FacilityUIComponentProvider");
        ((FacilityUIComponentProvider) applicationContext).getFacilityUiComponent().inject(this);
        this.finderListener = (BaymaxFinderListener) context;
    }

    @Override // com.disney.wdpro.commons.navigation.BackPressHandler
    public boolean onBackPressed() {
        boolean z = this.isSearchViewOnBack;
        if (z && this.currentSearchShowState == SearchShowState.SEARCH_BAR_STATE) {
            initSearchView(SearchShowState.POPULAR_RECOMMEND_SEARCH_STATE, this.currentSearchContent);
            return true;
        }
        if (z && this.currentSearchShowState == SearchShowState.POPULAR_RECOMMEND_SEARCH_STATE) {
            initSearchView(SearchShowState.DEFAULT_SEARCH_STATE, "");
            resetFinderMapState();
            return true;
        }
        BaymaxMapFragment baymaxMapFragment = this.mapFragment;
        BaymaxFinderListFragment baymaxFinderListFragment = null;
        FinderViewModel finderViewModel = null;
        if (baymaxMapFragment == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mapFragment");
            baymaxMapFragment = null;
        }
        if (!baymaxMapFragment.onBackPressed()) {
            FinderViewModel finderViewModel2 = this.finderViewModel;
            if (finderViewModel2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("finderViewModel");
                finderViewModel2 = null;
            }
            if (!Intrinsics.areEqual(finderViewModel2.isListFullExpanded(), Boolean.TRUE) || AccessibilityUtil.getInstance(requireContext()).isAccessibilityService()) {
                showFinderMapType(FinderMapType.IMMERSE);
                BaymaxFinderListener baymaxFinderListener = this.finderListener;
                if (baymaxFinderListener == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("finderListener");
                    baymaxFinderListener = null;
                }
                baymaxFinderListener.showTab(true);
                BaymaxFinderListener baymaxFinderListener2 = this.finderListener;
                if (baymaxFinderListener2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("finderListener");
                    baymaxFinderListener2 = null;
                }
                baymaxFinderListener2.showHomePage();
                FinderViewModel finderViewModel3 = this.finderViewModel;
                if (finderViewModel3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("finderViewModel");
                    finderViewModel3 = null;
                }
                if (!finderViewModel3.getIsFinderList()) {
                    BaymaxFinderListFragment baymaxFinderListFragment2 = this.listFragment;
                    if (baymaxFinderListFragment2 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("listFragment");
                    } else {
                        baymaxFinderListFragment = baymaxFinderListFragment2;
                    }
                    baymaxFinderListFragment.reloadListAndPin();
                }
            } else {
                FinderViewModel finderViewModel4 = this.finderViewModel;
                if (finderViewModel4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("finderViewModel");
                } else {
                    finderViewModel = finderViewModel4;
                }
                finderViewModel.onBottomListSheetStateChanged(4);
            }
        }
        dismissCardInfoDetailDialog();
        return true;
    }

    @Override // com.disney.wdpro.commons.BaseFragment, androidx.fragment.app.Fragment
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        this.finderViewModel = (FinderViewModel) ViewModelProviders.of(requireActivity(), getViewModelFactory()).get(FinderViewModel.class);
        FinderReminderReceiver.INSTANCE.newInstance().registerReceiver(requireActivity());
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        NBSFragmentSession.fragmentOnCreateViewBegin(this, container);
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        FragmentFinderBinding fragmentFinderBindingInflate = FragmentFinderBinding.inflate(inflater);
        this.viewBinding = fragmentFinderBindingInflate;
        if (fragmentFinderBindingInflate == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewBinding");
            fragmentFinderBindingInflate = null;
        }
        RelativeLayout root = fragmentFinderBindingInflate.getRoot();
        NBSFragmentSession.fragmentOnCreateViewEnd(this);
        return root;
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroy() {
        super.onDestroy();
        FinderReminderReceiver.INSTANCE.newInstance().unregisterReceiver(requireActivity());
    }

    @Override // com.disney.wdpro.commons.BaseFragment, androidx.fragment.app.Fragment
    public void onHiddenChanged(boolean hidden) {
        super.onHiddenChanged(hidden);
        BaymaxMapFragment baymaxMapFragment = this.mapFragment;
        FinderViewModel finderViewModel = null;
        if (baymaxMapFragment == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mapFragment");
            baymaxMapFragment = null;
        }
        baymaxMapFragment.onHiddenChanged(hidden);
        isShowFinderEntry = !hidden;
        if (hidden) {
            FinderViewModel finderViewModel2 = this.finderViewModel;
            if (finderViewModel2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("finderViewModel");
                finderViewModel2 = null;
            }
            if (finderViewModel2.getIsFinderList()) {
                FinderViewModel finderViewModel3 = this.finderViewModel;
                if (finderViewModel3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("finderViewModel");
                } else {
                    finderViewModel = finderViewModel3;
                }
                finderViewModel.pause();
                return;
            }
        }
        FinderViewModel finderViewModel4 = this.finderViewModel;
        if (finderViewModel4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("finderViewModel");
        } else {
            finderViewModel = finderViewModel4;
        }
        finderViewModel.resume();
        if (hidden || this.mapType != FinderMapType.IMMERSE) {
            return;
        }
        animateBottomSheetSlideIn();
    }

    @Override // com.disney.wdpro.commons.BaseFragment, androidx.fragment.app.Fragment
    public void onPause() {
        super.onPause();
        if (SharedPreferenceUtility.getBoolean(getContext(), FinderUtils.FIRST_DISPLAY_FINDER_PERMISSION, false)) {
            FinderViewModel finderViewModel = this.finderViewModel;
            FinderViewModel finderViewModel2 = null;
            if (finderViewModel == null) {
                Intrinsics.throwUninitializedPropertyAccessException("finderViewModel");
                finderViewModel = null;
            }
            if (finderViewModel.getIsFinderList()) {
                FinderViewModel finderViewModel3 = this.finderViewModel;
                if (finderViewModel3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("finderViewModel");
                } else {
                    finderViewModel2 = finderViewModel3;
                }
                finderViewModel2.pause();
            }
        }
    }

    @Override // com.disney.wdpro.commons.BaseFragment, androidx.fragment.app.Fragment
    public void onResume() {
        NBSFragmentSession.fragmentResumeBegin(this);
        super.onResume();
        if (!isHidden()) {
            initLocationPermissionDialog();
            isShowFinderEntry = true;
            FinderViewModel finderViewModel = this.finderViewModel;
            if (finderViewModel == null) {
                Intrinsics.throwUninitializedPropertyAccessException("finderViewModel");
                finderViewModel = null;
            }
            finderViewModel.resume();
        }
        NBSFragmentSession.fragmentResumeEnd(this);
    }

    @Override // androidx.fragment.app.Fragment
    public void onStart() {
        NBSFragmentSession.fragmentStartBegin(this);
        super.onStart();
        NBSFragmentSession.fragmentStartEnd(this);
    }

    @Override // com.disney.wdpro.commons.BaseFragment, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, savedInstanceState);
        initializeUIComponents(savedInstanceState);
        setListUpliftLottieViewMargin(4);
        observeLiveDataObjects();
        initViewAccessibility();
    }

    public final void resetLocateMargin(boolean listCollapsed) {
        int listViewTopMarginPx = getListViewTopMarginPx();
        if (listCollapsed) {
            DensityUtils densityUtils = DensityUtils.INSTANCE;
            Context contextRequireContext = requireContext();
            Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
            listViewTopMarginPx += densityUtils.dipToPx(contextRequireContext, this.marginBottomStatusCollapsed);
        }
        FragmentFinderBinding fragmentFinderBinding = this.viewBinding;
        FragmentFinderBinding fragmentFinderBinding2 = null;
        if (fragmentFinderBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewBinding");
            fragmentFinderBinding = null;
        }
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(fragmentFinderBinding.viewMapButtons.getLayoutParams());
        layoutParams.setMargins(getListViewTopMarginPx(), 0, 0, listViewTopMarginPx);
        layoutParams.addRule(12);
        FragmentFinderBinding fragmentFinderBinding3 = this.viewBinding;
        if (fragmentFinderBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewBinding");
        } else {
            fragmentFinderBinding2 = fragmentFinderBinding3;
        }
        fragmentFinderBinding2.viewMapButtons.setLayoutParams(layoutParams);
    }

    public final void setAnalyticsHelper(AnalyticsHelper analyticsHelper) {
        Intrinsics.checkNotNullParameter(analyticsHelper, "<set-?>");
        this.analyticsHelper = analyticsHelper;
    }

    public final void setFacilityConfig(FacilityConfig facilityConfig) {
        Intrinsics.checkNotNullParameter(facilityConfig, "<set-?>");
        this.facilityConfig = facilityConfig;
    }

    public final void setFacilitySearchManager(FacilitySearchManager facilitySearchManager) {
        Intrinsics.checkNotNullParameter(facilitySearchManager, "<set-?>");
        this.facilitySearchManager = facilitySearchManager;
    }

    public final void setViewModelFactory(ViewModelProvider.Factory factory) {
        Intrinsics.checkNotNullParameter(factory, "<set-?>");
        this.viewModelFactory = factory;
    }

    public final void showFinderFromDeepLink(String facilityId, FinderMapType finderMapType, String category) {
        Intrinsics.checkNotNullParameter(finderMapType, "finderMapType");
        Intrinsics.checkNotNullParameter(category, "category");
        this.deepLinkFinderMapType = finderMapType;
        this.isShowFinderFromDeepLink = true;
        if (this.finderViewModel == null) {
            BuildersKt__Builders_commonKt.launch$default(LifecycleOwnerKt.getLifecycleScope(this), Dispatchers.getMain(), null, new C03511(finderMapType, facilityId, category, null), 2, null);
            return;
        }
        showFinderMapType(finderMapType);
        FinderViewModel finderViewModel = this.finderViewModel;
        if (finderViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("finderViewModel");
            finderViewModel = null;
        }
        finderViewModel.showFinderCategoryFromDeepLink(facilityId, finderMapType, category);
        this.isShowFinderFromDeepLink = false;
    }

    public final void showFinderMapType(FinderMapType mapType) {
        Intrinsics.checkNotNullParameter(mapType, "mapType");
        this.mapType = mapType;
        FragmentFinderBinding fragmentFinderBinding = this.viewBinding;
        FinderViewModel finderViewModel = null;
        FinderViewModel finderViewModel2 = null;
        BaymaxFinderListFragment baymaxFinderListFragment = null;
        if (fragmentFinderBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewBinding");
            fragmentFinderBinding = null;
        }
        if (fragmentFinderBinding.exitTitle == null || fragmentFinderBinding.mapSearchLayout == null) {
            return;
        }
        if (AccessibilityUtil.getInstance(requireContext()).isAccessibilityService()) {
            fragmentFinderBinding.exitTitle.setVisibility(8);
            FinderViewModel finderViewModel3 = this.finderViewModel;
            if (finderViewModel3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("finderViewModel");
            } else {
                finderViewModel2 = finderViewModel3;
            }
            finderViewModel2.onBottomListSheetStateChanged(3);
            return;
        }
        int i = WhenMappings.$EnumSwitchMapping$0[mapType.ordinal()];
        if (i == 1) {
            fragmentFinderBinding.exitTitle.setVisibility(8);
            FinderBottomSheetBehavior<?> finderBottomSheetBehavior = this.listBottomSheetBehavior;
            if (finderBottomSheetBehavior != null) {
                finderBottomSheetBehavior.setState(5);
            }
            resetLocateMargin(false);
            return;
        }
        if (i == 3) {
            fragmentFinderBinding.exitTitle.setVisibility(8);
            FinderViewModel finderViewModel4 = this.finderViewModel;
            if (finderViewModel4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("finderViewModel");
            } else {
                finderViewModel = finderViewModel4;
            }
            finderViewModel.onBottomListSheetStateChanged(3);
            return;
        }
        if (i != 5) {
            return;
        }
        initSearchView(SearchShowState.DEFAULT_SEARCH_STATE, "");
        fragmentFinderBinding.exitTitle.setVisibility(0);
        FinderBottomSheetBehavior.Companion companion = FinderBottomSheetBehavior.INSTANCE;
        FrameLayout listContainer = fragmentFinderBinding.listContainer;
        Intrinsics.checkNotNullExpressionValue(listContainer, "listContainer");
        DensityUtils densityUtils = DensityUtils.INSTANCE;
        Context contextRequireContext = requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
        this.listBottomSheetBehavior = companion.from((View) listContainer, densityUtils.dipToPx(contextRequireContext, this.marginBottomStatusCollapsed));
        FinderViewModel finderViewModel5 = this.finderViewModel;
        if (finderViewModel5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("finderViewModel");
            finderViewModel5 = null;
        }
        finderViewModel5.selectList();
        BaymaxFinderListFragment baymaxFinderListFragment2 = this.listFragment;
        if (baymaxFinderListFragment2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("listFragment");
        } else {
            baymaxFinderListFragment = baymaxFinderListFragment2;
        }
        baymaxFinderListFragment.changeCategoryAndSortStatus(true);
    }
}
