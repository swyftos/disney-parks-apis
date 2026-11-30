package com.disney.wdpro.support.bottombar;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProvider;
import androidx.lifecycle.ViewModelProviders;
import com.airbnb.lottie.LottieAnimationView;
import com.disney.wdpro.aligator.IntentNavigationEntry;
import com.disney.wdpro.commons.BaseFragment;
import com.disney.wdpro.commons.di.CommonsComponentProvider;
import com.disney.wdpro.commons.navigation.NavigationExecutor;
import com.disney.wdpro.commons.utils.GlueTextUtil;
import com.disney.wdpro.support.R;
import com.disney.wdpro.support.SupportComponentProvider;
import com.disney.wdpro.support.badging.BadgeCounterRepositoryImpl;
import com.disney.wdpro.support.views.BottomBarImageView;
import com.disney.wdpro.support.views.DebouncedOnClickListener;
import com.google.android.exoplayer2.text.ttml.TtmlNode;
import com.google.android.material.tabs.TabLayout;
import java.util.Arrays;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.StringCompanionObject;

/* JADX INFO: compiled from: BottomNavigationFragment.kt */
/* JADX INFO: loaded from: aulani-dex\classes5.dex */
@Metadata(d1 = {"\u0000p\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\u0018\u0000 62\u00020\u0001:\u0003678B\u0005¢\u0006\u0002\u0010\u0002J\b\u0010\u0016\u001a\u00020\u0017H\u0016J\b\u0010\u0018\u001a\u00020\u0017H\u0002J\u0010\u0010\u0019\u001a\u0004\u0018\u00010\u001a2\u0006\u0010\u001b\u001a\u00020\u001cJ \u0010\u001d\u001a\u00020\u001a2\u0006\u0010\u001e\u001a\u00020\u001c2\u0006\u0010\u001f\u001a\u00020 2\u0006\u0010!\u001a\u00020\u001cH\u0002J(\u0010\"\u001a\u00020\u001a2\u0006\u0010\u001f\u001a\u00020 2\u0006\u0010#\u001a\u00020$2\u0006\u0010\u001e\u001a\u00020\u001c2\u0006\u0010!\u001a\u00020\u001cH\u0003J\b\u0010%\u001a\u00020&H\u0002J\u0010\u0010'\u001a\u00020&2\u0006\u0010#\u001a\u00020$H\u0016J&\u0010(\u001a\u0004\u0018\u00010\u001a2\u0006\u0010)\u001a\u00020*2\b\u0010+\u001a\u0004\u0018\u00010,2\b\u0010-\u001a\u0004\u0018\u00010.H\u0016J\u0010\u0010/\u001a\u00020&2\u0006\u00100\u001a\u00020.H\u0016J\u001a\u00101\u001a\u00020&2\u0006\u00102\u001a\u00020\u001a2\b\u0010-\u001a\u0004\u0018\u00010.H\u0016J\b\u00103\u001a\u00020&H\u0002J\u000e\u00104\u001a\u00020&2\u0006\u0010\t\u001a\u00020\nJ\u000e\u00105\u001a\u00020&2\u0006\u0010\u001b\u001a\u00020\u001cR\u001e\u0010\u0003\u001a\u00020\u00048\u0006@\u0006X\u0087.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR\u000e\u0010\t\u001a\u00020\nX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u000fX\u0082.¢\u0006\u0002\n\u0000R\u001a\u0010\u0010\u001a\u00020\u0011X\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0012\u0010\u0013\"\u0004\b\u0014\u0010\u0015¨\u00069"}, d2 = {"Lcom/disney/wdpro/support/bottombar/BottomNavigationFragment;", "Lcom/disney/wdpro/commons/BaseFragment;", "()V", "glueTextUtil", "Lcom/disney/wdpro/commons/utils/GlueTextUtil;", "getGlueTextUtil", "()Lcom/disney/wdpro/commons/utils/GlueTextUtil;", "setGlueTextUtil", "(Lcom/disney/wdpro/commons/utils/GlueTextUtil;)V", "navigator", "Lcom/disney/wdpro/support/bottombar/BottomNavigationFragment$Navigator;", "shouldAnimateItems", "", "suppressBadgeIfSelected", "viewModel", "Lcom/disney/wdpro/support/bottombar/BottomBarViewModel;", "viewModelFactory", "Landroidx/lifecycle/ViewModelProvider$Factory;", "getViewModelFactory", "()Landroidx/lifecycle/ViewModelProvider$Factory;", "setViewModelFactory", "(Landroidx/lifecycle/ViewModelProvider$Factory;)V", "getAnalyticsPageName", "", "getBadgeMessageForAccessibility", "getTab", "Landroid/view/View;", "position", "", "getTabView", "index", "item", "Lcom/disney/wdpro/support/bottombar/BottomTabBarItem;", "itemCount", "getView", "context", "Landroid/content/Context;", "init", "", "onAttach", "onCreateView", "inflater", "Landroid/view/LayoutInflater;", TtmlNode.RUBY_CONTAINER, "Landroid/view/ViewGroup;", "savedInstanceState", "Landroid/os/Bundle;", "onSaveInstanceState", "outState", "onViewCreated", "view", "resetTabStates", "setNavigator", "setSelected", "Companion", "DefaultNavigator", "Navigator", "disney-support-lib_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class BottomNavigationFragment extends BaseFragment {
    public static final String ANIMATE_ITEMS = "ANIMATE_ITEMS";

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final long DOUBLE_TAP_PROTECTION = 700;
    private static final String STATE_VIEWMODEL = "BottomBarViewModelState";
    public static final String SUPPRESS_BADGE_IF_SELECTED = "SUPPRESS_BADGE_IF_SELECTED";
    public static final int TAB_ACTION_SHEET = 2;
    public static final int TAB_FINDER = 1;
    public static final int TAB_HOME = 0;
    public static final int TAB_MORE = 4;
    public static final String TAB_POSITION = "TAB_POSITION";
    public static final int TAB_SEARCH = 3;
    private static int currentTabPosition;

    @Inject
    public GlueTextUtil glueTextUtil;
    private boolean shouldAnimateItems;
    private boolean suppressBadgeIfSelected;
    private BottomBarViewModel viewModel;
    public ViewModelProvider.Factory viewModelFactory;
    public Map<Integer, View> _$_findViewCache = new LinkedHashMap();
    private Navigator navigator = new DefaultNavigator();

    /* JADX INFO: compiled from: BottomNavigationFragment.kt */
    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\u001c\u0010\u0002\u001a\u00020\u00032\u0012\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u0005H&¨\u0006\b"}, d2 = {"Lcom/disney/wdpro/support/bottombar/BottomNavigationFragment$Navigator;", "", "navigateToTab", "", "item", "Lkotlin/Pair;", "", "Lcom/disney/wdpro/support/bottombar/BottomTabBarItem;", "disney-support-lib_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
    public interface Navigator {
        void navigateToTab(Pair<Integer, BottomTabBarItem> item);
    }

    public static final int getCurrentTabPosition() {
        return INSTANCE.getCurrentTabPosition();
    }

    public static final void setCurrentTabPosition(int i) {
        INSTANCE.setCurrentTabPosition(i);
    }

    public void _$_clearFindViewByIdCache() {
        this._$_findViewCache.clear();
    }

    public View _$_findCachedViewById(int i) {
        View viewFindViewById;
        Map<Integer, View> map = this._$_findViewCache;
        View view = map.get(Integer.valueOf(i));
        if (view != null) {
            return view;
        }
        View view2 = getView();
        if (view2 == null || (viewFindViewById = view2.findViewById(i)) == null) {
            return null;
        }
        map.put(Integer.valueOf(i), viewFindViewById);
        return viewFindViewById;
    }

    public /* synthetic */ void onDestroyView() {
        super.onDestroyView();
        _$_clearFindViewByIdCache();
    }

    /* JADX INFO: compiled from: BottomNavigationFragment.kt */
    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0000\b\u0086\u0004\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u001c\u0010\u0003\u001a\u00020\u00042\u0012\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u0006H\u0016¨\u0006\t"}, d2 = {"Lcom/disney/wdpro/support/bottombar/BottomNavigationFragment$DefaultNavigator;", "Lcom/disney/wdpro/support/bottombar/BottomNavigationFragment$Navigator;", "(Lcom/disney/wdpro/support/bottombar/BottomNavigationFragment;)V", "navigateToTab", "", "item", "Lkotlin/Pair;", "", "Lcom/disney/wdpro/support/bottombar/BottomTabBarItem;", "disney-support-lib_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
    public final class DefaultNavigator implements Navigator {
        public DefaultNavigator() {
        }

        @Override // com.disney.wdpro.support.bottombar.BottomNavigationFragment.Navigator
        public void navigateToTab(Pair<Integer, BottomTabBarItem> item) {
            Intrinsics.checkNotNullParameter(item, "item");
            int iIntValue = ((Number) item.getFirst()).intValue();
            IntentNavigationEntry navigationEntry = ((BottomTabBarItem) item.getSecond()).getNavigationEntry();
            if (navigationEntry instanceof IntentNavigationEntry) {
                Object target = navigationEntry.getTarget();
                Intrinsics.checkNotNull(target, "null cannot be cast to non-null type android.content.Intent");
                ((Intent) target).putExtra(BottomNavigationFragment.TAB_POSITION, iIntValue);
            }
            NavigationExecutor activity = BottomNavigationFragment.this.getActivity();
            NavigationExecutor navigationExecutor = activity instanceof NavigationExecutor ? activity : null;
            if (navigationExecutor != null) {
                navigationExecutor.navigate((String) null, navigationEntry);
            }
        }
    }

    /* JADX INFO: compiled from: BottomNavigationFragment.kt */
    @Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J&\u0010\u0016\u001a\u00020\u00172\b\b\u0002\u0010\u0018\u001a\u00020\n2\b\b\u0002\u0010\u0019\u001a\u00020\u001a2\b\b\u0002\u0010\u001b\u001a\u00020\u001aH\u0007R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\nX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\nX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\nX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\nX\u0086T¢\u0006\u0002\n\u0000R$\u0010\u0010\u001a\u00020\n8\u0006@\u0006X\u0087\u000e¢\u0006\u0014\n\u0000\u0012\u0004\b\u0011\u0010\u0002\u001a\u0004\b\u0012\u0010\u0013\"\u0004\b\u0014\u0010\u0015¨\u0006\u001c"}, d2 = {"Lcom/disney/wdpro/support/bottombar/BottomNavigationFragment$Companion;", "", "()V", BottomNavigationFragment.ANIMATE_ITEMS, "", "DOUBLE_TAP_PROTECTION", "", "STATE_VIEWMODEL", BottomNavigationFragment.SUPPRESS_BADGE_IF_SELECTED, "TAB_ACTION_SHEET", "", "TAB_FINDER", "TAB_HOME", "TAB_MORE", BottomNavigationFragment.TAB_POSITION, "TAB_SEARCH", "currentTabPosition", "getCurrentTabPosition$annotations", "getCurrentTabPosition", "()I", "setCurrentTabPosition", "(I)V", "newInstance", "Lcom/disney/wdpro/support/bottombar/BottomNavigationFragment;", "position", "animateItems", "", "suppressBadgeIfSelected", "disney-support-lib_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @JvmStatic
        public static /* synthetic */ void getCurrentTabPosition$annotations() {
        }

        public final BottomNavigationFragment newInstance() {
            return newInstance$default(this, 0, false, false, 7, null);
        }

        public final BottomNavigationFragment newInstance(int i) {
            return newInstance$default(this, i, false, false, 6, null);
        }

        public final BottomNavigationFragment newInstance(int i, boolean z) {
            return newInstance$default(this, i, z, false, 4, null);
        }

        private Companion() {
        }

        public final int getCurrentTabPosition() {
            return BottomNavigationFragment.currentTabPosition;
        }

        public final void setCurrentTabPosition(int i) {
            BottomNavigationFragment.currentTabPosition = i;
        }

        public static /* synthetic */ BottomNavigationFragment newInstance$default(Companion companion, int i, boolean z, boolean z2, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                i = companion.getCurrentTabPosition();
            }
            if ((i2 & 2) != 0) {
                z = false;
            }
            if ((i2 & 4) != 0) {
                z2 = false;
            }
            return companion.newInstance(i, z, z2);
        }

        public final BottomNavigationFragment newInstance(int position, boolean animateItems, boolean suppressBadgeIfSelected) {
            BottomNavigationFragment bottomNavigationFragment = new BottomNavigationFragment();
            Bundle bundle = new Bundle();
            bundle.putInt(BottomNavigationFragment.TAB_POSITION, position);
            bundle.putBoolean(BottomNavigationFragment.ANIMATE_ITEMS, animateItems);
            bundle.putBoolean(BottomNavigationFragment.SUPPRESS_BADGE_IF_SELECTED, suppressBadgeIfSelected);
            bottomNavigationFragment.setArguments(bundle);
            return bottomNavigationFragment;
        }
    }

    public final ViewModelProvider.Factory getViewModelFactory() {
        ViewModelProvider.Factory factory = this.viewModelFactory;
        if (factory != null) {
            return factory;
        }
        Intrinsics.throwUninitializedPropertyAccessException("viewModelFactory");
        return null;
    }

    public final void setViewModelFactory(ViewModelProvider.Factory factory) {
        Intrinsics.checkNotNullParameter(factory, "<set-?>");
        this.viewModelFactory = factory;
    }

    public final GlueTextUtil getGlueTextUtil() {
        GlueTextUtil glueTextUtil = this.glueTextUtil;
        if (glueTextUtil != null) {
            return glueTextUtil;
        }
        Intrinsics.throwUninitializedPropertyAccessException("glueTextUtil");
        return null;
    }

    public final void setGlueTextUtil(GlueTextUtil glueTextUtil) {
        Intrinsics.checkNotNullParameter(glueTextUtil, "<set-?>");
        this.glueTextUtil = glueTextUtil;
    }

    private final void init() {
        if (getActivity() != null) {
            Context context = getContext();
            Object applicationContext = context != null ? context.getApplicationContext() : null;
            Intrinsics.checkNotNull(applicationContext, "null cannot be cast to non-null type com.disney.wdpro.support.SupportComponentProvider");
            ((SupportComponentProvider) applicationContext).getSupportComponent().inject(this);
        }
    }

    public void onAttach(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        super.onAttach(context);
        CommonsComponentProvider applicationContext = context.getApplicationContext();
        Intrinsics.checkNotNull(applicationContext, "null cannot be cast to non-null type com.disney.wdpro.commons.di.CommonsComponentProvider");
        ViewModelProvider.Factory viewModelFactory = applicationContext.getCommonsComponent().getViewModelFactory();
        Intrinsics.checkNotNullExpressionValue(viewModelFactory, "context.applicationConte…omponent.viewModelFactory");
        setViewModelFactory(viewModelFactory);
        FragmentActivity activity = getActivity();
        Intrinsics.checkNotNull(activity);
        this.viewModel = (BottomBarViewModel) ViewModelProviders.of(activity, getViewModelFactory()).get(BottomBarViewModel.class);
        init();
    }

    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        return inflater.inflate(R.layout.bottom_navigation_layout, container, false);
    }

    public void onViewCreated(View view, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, savedInstanceState);
        BottomBarViewModel bottomBarViewModel = this.viewModel;
        BottomBarViewModel bottomBarViewModel2 = null;
        if (bottomBarViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            bottomBarViewModel = null;
        }
        LiveData liveDataManage = manage((LiveData) bottomBarViewModel.items());
        LifecycleOwner lifecycleOwner = (LifecycleOwner) this;
        final Function1<List<? extends BottomTabBarItem>, Unit> function1 = new Function1<List<? extends BottomTabBarItem>, Unit>() { // from class: com.disney.wdpro.support.bottombar.BottomNavigationFragment.onViewCreated.1
            {
                super(1);
            }

            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((List<BottomTabBarItem>) obj);
                return Unit.INSTANCE;
            }

            public final void invoke(List<BottomTabBarItem> list) {
                int selectedTabPosition = BottomNavigationFragment.this._$_findCachedViewById(R.id.bottomTabBar).getSelectedTabPosition();
                BottomNavigationFragment.this._$_findCachedViewById(R.id.bottomTabBar).removeAllTabs();
                if (list != null) {
                    BottomNavigationFragment bottomNavigationFragment = BottomNavigationFragment.this;
                    int i = 0;
                    for (Object obj : list) {
                        int i2 = i + 1;
                        if (i < 0) {
                            CollectionsKt.throwIndexOverflow();
                        }
                        BottomTabBarItem bottomTabBarItem = (BottomTabBarItem) obj;
                        bottomNavigationFragment._$_findCachedViewById(R.id.bottomTabBar).addTab(bottomNavigationFragment._$_findCachedViewById(R.id.bottomTabBar).newTab(), selectedTabPosition == i);
                        TabLayout.Tab tabAt = bottomNavigationFragment._$_findCachedViewById(R.id.bottomTabBar).getTabAt(i);
                        if (tabAt != null) {
                            tabAt.setCustomView(bottomNavigationFragment.getTabView(i, bottomTabBarItem, list.size()));
                        }
                        i = i2;
                    }
                }
            }
        };
        liveDataManage.observe(lifecycleOwner, new Observer() { // from class: com.disney.wdpro.support.bottombar.BottomNavigationFragment$$ExternalSyntheticLambda1
            public final void onChanged(Object obj) {
                BottomNavigationFragment.onViewCreated$lambda$1(function1, obj);
            }
        });
        BottomBarViewModel bottomBarViewModel3 = this.viewModel;
        if (bottomBarViewModel3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            bottomBarViewModel3 = null;
        }
        LiveData liveDataManage2 = manage((LiveData) bottomBarViewModel3.tabBarItemSelected());
        final Function1<Pair<? extends Integer, ? extends BottomTabBarItem>, Unit> function2 = new Function1<Pair<? extends Integer, ? extends BottomTabBarItem>, Unit>() { // from class: com.disney.wdpro.support.bottombar.BottomNavigationFragment.onViewCreated.2
            {
                super(1);
            }

            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((Pair<Integer, BottomTabBarItem>) obj);
                return Unit.INSTANCE;
            }

            public final void invoke(Pair<Integer, BottomTabBarItem> pair) {
                TabLayout.Tab tabAt = BottomNavigationFragment.this._$_findCachedViewById(R.id.bottomTabBar).getTabAt(BottomNavigationFragment.INSTANCE.getCurrentTabPosition());
                View customView = tabAt != null ? tabAt.getCustomView() : null;
                if (customView != null) {
                    customView.setSelected(false);
                }
                Companion companion = BottomNavigationFragment.INSTANCE;
                Intrinsics.checkNotNull(pair);
                companion.setCurrentTabPosition(((Number) pair.getFirst()).intValue());
                TabLayout.Tab tabAt2 = BottomNavigationFragment.this._$_findCachedViewById(R.id.bottomTabBar).getTabAt(BottomNavigationFragment.INSTANCE.getCurrentTabPosition());
                View customView2 = tabAt2 != null ? tabAt2.getCustomView() : null;
                if (customView2 == null) {
                    return;
                }
                customView2.setSelected(true);
            }
        };
        liveDataManage2.observe(lifecycleOwner, new Observer() { // from class: com.disney.wdpro.support.bottombar.BottomNavigationFragment$$ExternalSyntheticLambda2
            public final void onChanged(Object obj) {
                BottomNavigationFragment.onViewCreated$lambda$2(function2, obj);
            }
        });
        BottomBarViewModel bottomBarViewModel4 = this.viewModel;
        if (bottomBarViewModel4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            bottomBarViewModel4 = null;
        }
        LiveData liveDataManage3 = manage((LiveData) bottomBarViewModel4.navigateToSelectedItem());
        final Function1<Pair<? extends Integer, ? extends BottomTabBarItem>, Unit> function3 = new Function1<Pair<? extends Integer, ? extends BottomTabBarItem>, Unit>() { // from class: com.disney.wdpro.support.bottombar.BottomNavigationFragment.onViewCreated.3
            {
                super(1);
            }

            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((Pair<Integer, BottomTabBarItem>) obj);
                return Unit.INSTANCE;
            }

            public final void invoke(Pair<Integer, BottomTabBarItem> pair) {
                Intrinsics.checkNotNull(pair);
                if (((Number) pair.getFirst()).intValue() != 2) {
                    BottomNavigationFragment.this.navigator.navigateToTab(pair);
                } else {
                    BottomNavigationFragment.this.new DefaultNavigator().navigateToTab(pair);
                }
            }
        };
        liveDataManage3.observe(lifecycleOwner, new Observer() { // from class: com.disney.wdpro.support.bottombar.BottomNavigationFragment$$ExternalSyntheticLambda3
            public final void onChanged(Object obj) {
                BottomNavigationFragment.onViewCreated$lambda$3(function3, obj);
            }
        });
        BottomBarViewModel bottomBarViewModel5 = this.viewModel;
        if (bottomBarViewModel5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            bottomBarViewModel5 = null;
        }
        LiveData liveDataManage4 = manage(bottomBarViewModel5.badgeInBottomBar());
        final Function1<Boolean, Unit> function4 = new Function1<Boolean, Unit>() { // from class: com.disney.wdpro.support.bottombar.BottomNavigationFragment.onViewCreated.4
            {
                super(1);
            }

            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((Boolean) obj);
                return Unit.INSTANCE;
            }

            public final void invoke(Boolean bool) {
                TabLayout.Tab tabAt = BottomNavigationFragment.this._$_findCachedViewById(R.id.bottomTabBar).getTabAt(4);
                Object customView = tabAt != null ? tabAt.getCustomView() : null;
                boolean zAreEqual = Intrinsics.areEqual(bool, true);
                if (customView != null) {
                    BottomNavigationFragment bottomNavigationFragment = BottomNavigationFragment.this;
                    if (customView instanceof BottomBarImageView) {
                        BottomBarImageView bottomBarImageView = (BottomBarImageView) customView;
                        bottomBarImageView.setBadged(zAreEqual);
                        if (!zAreEqual || bottomBarImageView.isSelected()) {
                            return;
                        }
                        bottomBarImageView.announceForAccessibility(bottomNavigationFragment.getBadgeMessageForAccessibility());
                    }
                }
            }
        };
        liveDataManage4.observe(lifecycleOwner, new Observer() { // from class: com.disney.wdpro.support.bottombar.BottomNavigationFragment$$ExternalSyntheticLambda4
            public final void onChanged(Object obj) {
                BottomNavigationFragment.onViewCreated$lambda$4(function4, obj);
            }
        });
        Bundle arguments = getArguments();
        this.shouldAnimateItems = arguments != null ? arguments.getBoolean(ANIMATE_ITEMS, false) : false;
        Bundle arguments2 = getArguments();
        this.suppressBadgeIfSelected = arguments2 != null ? arguments2.getBoolean(SUPPRESS_BADGE_IF_SELECTED, false) : false;
        if (savedInstanceState == null) {
            BottomBarViewModel bottomBarViewModel6 = this.viewModel;
            if (bottomBarViewModel6 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            } else {
                bottomBarViewModel2 = bottomBarViewModel6;
            }
            Bundle arguments3 = getArguments();
            bottomBarViewModel2.setSelectedTabPosition(arguments3 != null ? arguments3.getInt(TAB_POSITION, 0) : currentTabPosition, false);
            return;
        }
        Bundle bundle = savedInstanceState.getBundle(STATE_VIEWMODEL);
        if (bundle != null) {
            BottomBarViewModel bottomBarViewModel7 = this.viewModel;
            if (bottomBarViewModel7 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            } else {
                bottomBarViewModel2 = bottomBarViewModel7;
            }
            bottomBarViewModel2.restoreState(bundle);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onViewCreated$lambda$1(Function1 function1, Object obj) {
        Intrinsics.checkNotNullParameter(function1, "$tmp0");
        function1.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onViewCreated$lambda$2(Function1 function1, Object obj) {
        Intrinsics.checkNotNullParameter(function1, "$tmp0");
        function1.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onViewCreated$lambda$3(Function1 function1, Object obj) {
        Intrinsics.checkNotNullParameter(function1, "$tmp0");
        function1.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onViewCreated$lambda$4(Function1 function1, Object obj) {
        Intrinsics.checkNotNullParameter(function1, "$tmp0");
        function1.invoke(obj);
    }

    public void onSaveInstanceState(Bundle outState) {
        Intrinsics.checkNotNullParameter(outState, "outState");
        super.onSaveInstanceState(outState);
        BottomBarViewModel bottomBarViewModel = this.viewModel;
        if (bottomBarViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            bottomBarViewModel = null;
        }
        outState.putBundle(STATE_VIEWMODEL, bottomBarViewModel.saveState());
    }

    public final View getTab(int position) {
        TabLayout.Tab tabAt = _$_findCachedViewById(R.id.bottomTabBar).getTabAt(position);
        if (tabAt != null) {
            return tabAt.getCustomView();
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final View getTabView(final int index, final BottomTabBarItem item, int itemCount) {
        Context context = getContext();
        Intrinsics.checkNotNull(context);
        View view = getView(item, context, index, itemCount);
        view.setOnClickListener(new DebouncedOnClickListener() { // from class: com.disney.wdpro.support.bottombar.BottomNavigationFragment.getTabView.1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(700L);
            }

            @Override // com.disney.wdpro.support.views.DebouncedOnClickListener
            public void onDebouncedClick(View view2) {
                Intrinsics.checkNotNullParameter(view2, "view");
                String animationAsset = item.getAnimationAsset();
                if (animationAsset != null && animationAsset.length() != 0 && (view2 instanceof LottieAnimationView)) {
                    ((LottieAnimationView) view2).cancelAnimation();
                }
                BottomBarViewModel bottomBarViewModel = this.viewModel;
                if (bottomBarViewModel == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                    bottomBarViewModel = null;
                }
                bottomBarViewModel.setSelectedTabPosition(index, true);
            }
        });
        return view;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final View getView(BottomTabBarItem item, Context context, int index, int itemCount) {
        String animationAsset = item.getAnimationAsset();
        if (animationAsset != null && animationAsset.length() != 0) {
            View viewInflate = LayoutInflater.from(context).inflate(R.layout.tab_animated_item_bottom, (ViewGroup) null);
            final LottieAnimationView lottieAnimationViewFindViewById = viewInflate.findViewById(R.id.tab_animated_icon);
            lottieAnimationViewFindViewById.setAnimation(item.getAnimationAsset());
            lottieAnimationViewFindViewById.setScaleType(ImageView.ScaleType.FIT_CENTER);
            if (this.shouldAnimateItems) {
                lottieAnimationViewFindViewById.postDelayed(new Runnable() { // from class: com.disney.wdpro.support.bottombar.BottomNavigationFragment$$ExternalSyntheticLambda0
                    @Override // java.lang.Runnable
                    public final void run() {
                        lottieAnimationViewFindViewById.playAnimation();
                    }
                }, item.getAnimationDelay());
            }
            StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
            String string = viewInflate.getContext().getString(R.string.accessibility_bottombar_format);
            Intrinsics.checkNotNullExpressionValue(string, "view.context.getString(R…ibility_bottombar_format)");
            GlueTextUtil glueTextUtil = getGlueTextUtil();
            String string2 = viewInflate.getContext().getString(item.getTxt());
            Intrinsics.checkNotNullExpressionValue(string2, "view.context.getString(item.textResource())");
            String str = String.format(string, Arrays.copyOf(new Object[]{glueTextUtil.getString(string2), viewInflate.getContext().getString(R.string.accessibility_tab_suffix), Integer.valueOf(index + 1), viewInflate.getContext().getString(R.string.accessibility_of_suffix), Integer.valueOf(itemCount)}, 5));
            Intrinsics.checkNotNullExpressionValue(str, "format(format, *args)");
            if (item.getAccessibilityHint() != -1) {
                str = str + ", " + viewInflate.getContext().getString(item.getAccessibilityHint());
            }
            viewInflate.setContentDescription(str);
            Intrinsics.checkNotNullExpressionValue(viewInflate, "{\n                val vi…       view\n            }");
            return viewInflate;
        }
        BottomBarImageView bottomBarImageView = new BottomBarImageView(context);
        bottomBarImageView.setSuppressBadgeIfSelected(this.suppressBadgeIfSelected);
        bottomBarImageView.setId(R.id.tab_icon);
        bottomBarImageView.setImageResource(item.getIcon());
        if (index == 4) {
            bottomBarImageView.setContentDescription(index, item, itemCount, getBadgeMessageForAccessibility());
        } else {
            BottomBarImageView.setContentDescription$default(bottomBarImageView, index, item, itemCount, null, 8, null);
        }
        return (View) bottomBarImageView;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final String getBadgeMessageForAccessibility() {
        BottomBarViewModel bottomBarViewModel = this.viewModel;
        BottomBarViewModel bottomBarViewModel2 = null;
        if (bottomBarViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            bottomBarViewModel = null;
        }
        int messages = bottomBarViewModel.getMessages(BadgeCounterRepositoryImpl.BADGE_IN_ASYNC_MESSAGES);
        BottomBarViewModel bottomBarViewModel3 = this.viewModel;
        if (bottomBarViewModel3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
        } else {
            bottomBarViewModel2 = bottomBarViewModel3;
        }
        int messages2 = messages + bottomBarViewModel2.getMessages(BadgeCounterRepositoryImpl.BADGE_IN_VPW);
        if (messages2 > 0) {
            StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
            String string = getResources().getString(R.string.badge_accessibility_text);
            Intrinsics.checkNotNullExpressionValue(string, "resources.getString(R.st…badge_accessibility_text)");
            String str = String.format(string, Arrays.copyOf(new Object[]{Integer.valueOf(messages2), getResources().getQuantityString(R.plurals.new_notification, messages2)}, 2));
            Intrinsics.checkNotNullExpressionValue(str, "format(format, *args)");
            return str;
        }
        return "";
    }

    public String getAnalyticsPageName() {
        return "ignore";
    }

    public final void setNavigator(Navigator navigator) {
        Intrinsics.checkNotNullParameter(navigator, "navigator");
        this.navigator = navigator;
    }

    public final void setSelected(int position) {
        resetTabStates();
        TabLayout.Tab tabAt = _$_findCachedViewById(R.id.bottomTabBar).getTabAt(position);
        BottomBarViewModel bottomBarViewModel = null;
        View customView = tabAt != null ? tabAt.getCustomView() : null;
        if (customView != null) {
            customView.setSelected(true);
        }
        BottomBarViewModel bottomBarViewModel2 = this.viewModel;
        if (bottomBarViewModel2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
        } else {
            bottomBarViewModel = bottomBarViewModel2;
        }
        bottomBarViewModel.setSelectedTabPosition(position, false);
    }

    private final void resetTabStates() {
        int i = 0;
        while (true) {
            if (i >= 2) {
                break;
            }
            TabLayout.Tab tabAt = _$_findCachedViewById(R.id.bottomTabBar).getTabAt(i);
            View customView = tabAt != null ? tabAt.getCustomView() : null;
            if (customView != null) {
                customView.setSelected(false);
            }
            i++;
        }
        for (int i2 = 3; i2 < 5; i2++) {
            TabLayout.Tab tabAt2 = _$_findCachedViewById(R.id.bottomTabBar).getTabAt(i2);
            View customView2 = tabAt2 != null ? tabAt2.getCustomView() : null;
            if (customView2 != null) {
                customView2.setSelected(false);
            }
        }
    }
}
