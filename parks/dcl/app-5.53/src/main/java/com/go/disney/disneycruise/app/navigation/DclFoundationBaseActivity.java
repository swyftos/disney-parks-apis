package com.go.disney.disneycruise.app.navigation;

import android.R;
import android.content.ComponentCallbacks2;
import android.content.res.ColorStateList;
import android.os.Build;
import android.os.Bundle;
import android.transition.Slide;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import androidx.core.graphics.Insets;
import androidx.core.view.MenuItemCompat;
import androidx.core.view.OnApplyWindowInsetsListener;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentTransaction;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProviders;
import com.go.disney.disneycruise.R$id;
import com.go.disney.disneycruise.R$layout;
import com.go.disney.disneycruise.R$menu;
import com.go.disney.disneycruise.app.FragmentUtils;
import com.go.disney.disneycruise.app.navigation.viewmodels.DclFoundationBaseViewModel;
import com.go.disney.disneycruise.athome.adapter.delegate.DelegateType;
import com.go.disney.disneycruise.deeplink.config.DeepLinkData;
import com.go.disney.disneycruise.di.DclCommonsComponentProvider;
import com.go.disney.disneycruise.util.badge.BadgeModel;
import com.google.android.material.badge.BadgeDrawable;
import com.google.android.material.bottomnavigation.BottomNavigationView;
import com.google.android.material.navigation.NavigationBarView;
import kotlin.Metadata;
import kotlin.collections.IntIterator;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;

/* JADX INFO: compiled from: DclFoundationBaseActivity.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
@Metadata(d1 = {"\u0000p\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0017\u0018\u0000 D2\u00020\u00012\u00020\u0002:\u0001DB\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0012\u0010 \u001a\u00020!2\b\u0010\"\u001a\u0004\u0018\u00010#H\u0014J\u0010\u0010$\u001a\u00020!2\u0006\u0010%\u001a\u00020#H\u0014J\u0015\u0010&\u001a\u00020!2\b\u0010'\u001a\u0004\u0018\u00010(¢\u0006\u0002\u0010)J\b\u0010*\u001a\u00020!H\u0002J\u0017\u0010+\u001a\u00020!2\b\u0010'\u001a\u0004\u0018\u00010(H\u0002¢\u0006\u0002\u0010)J\u0012\u0010,\u001a\u00020!2\b\u0010-\u001a\u0004\u0018\u00010.H\u0002J\u0012\u0010\u0015\u001a\u0004\u0018\u00010/2\u0006\u00100\u001a\u00020(H\u0002J\b\u00101\u001a\u00020!H\u0004J\u0006\u00102\u001a\u00020\fJ\u0010\u00103\u001a\u00020\u000e2\u0006\u00104\u001a\u00020\u001aH\u0002J\b\u00105\u001a\u00020!H\u0002J\u001a\u00106\u001a\u00020!2\u0006\u00107\u001a\u0002082\b\b\u0001\u00109\u001a\u00020(H\u0016J\b\u0010:\u001a\u00020!H\u0002J\u0010\u0010;\u001a\u00020!2\u0006\u00107\u001a\u000208H\u0016J\u0018\u0010<\u001a\u00020!2\u0006\u0010=\u001a\u00020>2\u0006\u0010\r\u001a\u00020\u000eH\u0016J\b\u0010\u001f\u001a\u00020\u000eH\u0016J\b\u0010?\u001a\u00020(H\u0015J\b\u0010@\u001a\u00020(H\u0015J\u0010\u0010A\u001a\u00020!2\u0006\u0010B\u001a\u00020CH\u0016R\u001a\u0010\u0005\u001a\u00020\u0006X\u0084.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\nR\u000e\u0010\u000b\u001a\u00020\fX\u0082.¢\u0006\u0002\n\u0000R\u001a\u0010\r\u001a\u00020\u000eX\u0084\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000f\u0010\u0010\"\u0004\b\u0011\u0010\u0012R\u001a\u0010\u0013\u001a\u00020\u0014X\u0084.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0015\u0010\u0016\"\u0004\b\u0017\u0010\u0018R\u001a\u0010\u0019\u001a\u00020\u001aX\u0084.¢\u0006\u000e\n\u0000\u001a\u0004\b\u001b\u0010\u001c\"\u0004\b\u001d\u0010\u001eR\u000e\u0010\u001f\u001a\u00020\u000eX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006E"}, d2 = {"Lcom/go/disney/disneycruise/app/navigation/DclFoundationBaseActivity;", "Lcom/go/disney/disneycruise/app/navigation/DclBaseActivity;", "Lcom/go/disney/disneycruise/app/navigation/DclFoundationActivityType;", "<init>", "()V", "viewModel", "Lcom/go/disney/disneycruise/app/navigation/viewmodels/DclFoundationBaseViewModel;", "getViewModel", "()Lcom/go/disney/disneycruise/app/navigation/viewmodels/DclFoundationBaseViewModel;", "setViewModel", "(Lcom/go/disney/disneycruise/app/navigation/viewmodels/DclFoundationBaseViewModel;)V", "bottomBar", "Lcom/google/android/material/bottomnavigation/BottomNavigationView;", "navButtonTapped", "", "getNavButtonTapped", "()Z", "setNavButtonTapped", "(Z)V", "menu", "Landroid/view/Menu;", "getMenu", "()Landroid/view/Menu;", "setMenu", "(Landroid/view/Menu;)V", "currentMenuItem", "Landroid/view/MenuItem;", "getCurrentMenuItem", "()Landroid/view/MenuItem;", "setCurrentMenuItem", "(Landroid/view/MenuItem;)V", "isClearingBackStack", "onCreate", "", "savedInstanceState", "Landroid/os/Bundle;", "onSaveInstanceState", "outState", "setFoundationContentView", "currentMenuItemId", "", "(Ljava/lang/Integer;)V", "applyFoundationSystemBarInsets", "initBottomNavigationComponent", "setBadge", "badgeModel", "Lcom/go/disney/disneycruise/util/badge/BadgeModel;", "Lcom/google/android/material/badge/BadgeDrawable;", "viewId", "setBottomBarItemsAccessibility", "getBottomBar", "onItemSelected", "item", "onItemReselected", "addFragment", "fragment", "Landroidx/fragment/app/Fragment;", "containerId", "clearBackStack", "stepToTheRight", "selectTabById", "tabValue", "Lcom/go/disney/disneycruise/app/navigation/TabValue;", "getContentViewResId", "getMenuResId", "validatePreDeepLink", "deepLinkData", "Lcom/go/disney/disneycruise/deeplink/config/DeepLinkData;", "Companion", "dcl-commons_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
@SourceDebugExtension({"SMAP\nDclFoundationBaseActivity.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DclFoundationBaseActivity.kt\ncom/go/disney/disneycruise/app/navigation/DclFoundationBaseActivity\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,228:1\n1863#2,2:229\n*S KotlinDebug\n*F\n+ 1 DclFoundationBaseActivity.kt\ncom/go/disney/disneycruise/app/navigation/DclFoundationBaseActivity\n*L\n155#1:229,2\n*E\n"})
public class DclFoundationBaseActivity extends DclBaseActivity implements DclFoundationActivityType {
    public static final String CURRENT_MENU_ITEM_ID = "CURRENT_MENU_ITEM";
    private BottomNavigationView bottomBar;
    protected MenuItem currentMenuItem;
    private boolean isClearingBackStack;
    protected Menu menu;
    private boolean navButtonTapped = true;
    protected DclFoundationBaseViewModel viewModel;
    public static final int $stable = 8;

    public void validatePreDeepLink(DeepLinkData deepLinkData) {
        Intrinsics.checkNotNullParameter(deepLinkData, "deepLinkData");
    }

    protected final DclFoundationBaseViewModel getViewModel() {
        DclFoundationBaseViewModel dclFoundationBaseViewModel = this.viewModel;
        if (dclFoundationBaseViewModel != null) {
            return dclFoundationBaseViewModel;
        }
        Intrinsics.throwUninitializedPropertyAccessException("viewModel");
        return null;
    }

    protected final void setViewModel(DclFoundationBaseViewModel dclFoundationBaseViewModel) {
        Intrinsics.checkNotNullParameter(dclFoundationBaseViewModel, "<set-?>");
        this.viewModel = dclFoundationBaseViewModel;
    }

    protected final boolean getNavButtonTapped() {
        return this.navButtonTapped;
    }

    protected final void setNavButtonTapped(boolean z) {
        this.navButtonTapped = z;
    }

    protected final Menu getMenu() {
        Menu menu = this.menu;
        if (menu != null) {
            return menu;
        }
        Intrinsics.throwUninitializedPropertyAccessException("menu");
        return null;
    }

    protected final void setMenu(Menu menu) {
        Intrinsics.checkNotNullParameter(menu, "<set-?>");
        this.menu = menu;
    }

    protected final MenuItem getCurrentMenuItem() {
        MenuItem menuItem = this.currentMenuItem;
        if (menuItem != null) {
            return menuItem;
        }
        Intrinsics.throwUninitializedPropertyAccessException("currentMenuItem");
        return null;
    }

    protected final void setCurrentMenuItem(MenuItem menuItem) {
        Intrinsics.checkNotNullParameter(menuItem, "<set-?>");
        this.currentMenuItem = menuItem;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.go.disney.disneycruise.app.navigation.DclBaseActivity
    protected void onCreate(Bundle savedInstanceState) {
        getWindow().requestFeature(12);
        super.onCreate(savedInstanceState);
        setFoundationContentView(savedInstanceState != null ? Integer.valueOf(savedInstanceState.getInt(CURRENT_MENU_ITEM_ID)) : null);
    }

    protected void onSaveInstanceState(Bundle outState) {
        Intrinsics.checkNotNullParameter(outState, "outState");
        super/*androidx.activity.ComponentActivity*/.onSaveInstanceState(outState);
        outState.putInt(CURRENT_MENU_ITEM_ID, getCurrentMenuItem().getItemId());
    }

    public final void setFoundationContentView(Integer currentMenuItemId) {
        setContentView(getContentViewResId());
        applyFoundationSystemBarInsets();
        initBottomNavigationComponent(currentMenuItemId);
    }

    private final void applyFoundationSystemBarInsets() {
        View childAt;
        if (Build.VERSION.SDK_INT < 36) {
            return;
        }
        View viewFindViewById = findViewById(R.id.content);
        ViewGroup viewGroup = viewFindViewById instanceof ViewGroup ? (ViewGroup) viewFindViewById : null;
        if (viewGroup == null || (childAt = viewGroup.getChildAt(0)) == null) {
            return;
        }
        ViewCompat.setOnApplyWindowInsetsListener(childAt, new OnApplyWindowInsetsListener() { // from class: com.go.disney.disneycruise.app.navigation.DclFoundationBaseActivity$$ExternalSyntheticLambda3
            public final WindowInsetsCompat onApplyWindowInsets(View view, WindowInsetsCompat windowInsetsCompat) {
                return DclFoundationBaseActivity.applyFoundationSystemBarInsets$lambda$0(view, windowInsetsCompat);
            }
        });
        ViewCompat.requestApplyInsets(childAt);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final WindowInsetsCompat applyFoundationSystemBarInsets$lambda$0(View view, WindowInsetsCompat windowInsetsCompat) {
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(windowInsetsCompat, "insets");
        Insets insets = windowInsetsCompat.getInsets(WindowInsetsCompat.Type.statusBars());
        Intrinsics.checkNotNullExpressionValue(insets, "getInsets(...)");
        Insets insets2 = windowInsetsCompat.getInsets(WindowInsetsCompat.Type.navigationBars());
        Intrinsics.checkNotNullExpressionValue(insets2, "getInsets(...)");
        view.setPadding(insets.left, insets.top, insets.right, insets2.bottom);
        return WindowInsetsCompat.CONSUMED;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void initBottomNavigationComponent(Integer currentMenuItemId) {
        MenuItem item;
        NavigationBarView navigationBarView = (BottomNavigationView) findViewById(R$id.tabContainer);
        this.bottomBar = navigationBarView;
        View view = null;
        if (navigationBarView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("bottomBar");
            navigationBarView = null;
        }
        navigationBarView.getMenu().clear();
        NavigationBarView navigationBarView2 = this.bottomBar;
        if (navigationBarView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("bottomBar");
            navigationBarView2 = null;
        }
        navigationBarView2.inflateMenu(getMenuResId());
        NavigationBarView navigationBarView3 = this.bottomBar;
        if (navigationBarView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("bottomBar");
            navigationBarView3 = null;
        }
        setMenu(navigationBarView3.getMenu());
        ComponentCallbacks2 application = getApplication();
        Intrinsics.checkNotNull(application, "null cannot be cast to non-null type com.go.disney.disneycruise.di.DclCommonsComponentProvider");
        setViewModel((DclFoundationBaseViewModel) ViewModelProviders.of(this, ((DclCommonsComponentProvider) application).getDclCommonsComponent().provideViewModelFactory()).get(DclFoundationBaseViewModel.class));
        if (currentMenuItemId != null) {
            item = getMenu().findItem(currentMenuItemId.intValue());
        } else {
            item = null;
        }
        if (item == null) {
            item = getMenu().getItem(0);
        }
        Intrinsics.checkNotNull(item);
        setCurrentMenuItem(item);
        getViewModel().getCurrentItem().setValue(getCurrentMenuItem());
        NavigationBarView navigationBarView4 = this.bottomBar;
        if (navigationBarView4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("bottomBar");
            navigationBarView4 = null;
        }
        navigationBarView4.setItemIconTintList((ColorStateList) null);
        BottomNavigationView bottomNavigationView = this.bottomBar;
        if (bottomNavigationView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("bottomBar");
            bottomNavigationView = null;
        }
        bottomNavigationView.setOnNavigationItemSelectedListener(new BottomNavigationView.OnNavigationItemSelectedListener() { // from class: com.go.disney.disneycruise.app.navigation.DclFoundationBaseActivity$$ExternalSyntheticLambda0
            public final boolean onNavigationItemSelected(MenuItem menuItem) {
                return DclFoundationBaseActivity.initBottomNavigationComponent$lambda$2(this.f$0, menuItem);
            }
        });
        BottomNavigationView bottomNavigationView2 = this.bottomBar;
        if (bottomNavigationView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("bottomBar");
            bottomNavigationView2 = null;
        }
        bottomNavigationView2.setOnNavigationItemReselectedListener(new BottomNavigationView.OnNavigationItemReselectedListener() { // from class: com.go.disney.disneycruise.app.navigation.DclFoundationBaseActivity$$ExternalSyntheticLambda1
            public final void onNavigationItemReselected(MenuItem menuItem) {
                DclFoundationBaseActivity.initBottomNavigationComponent$lambda$3(this.f$0, menuItem);
            }
        });
        View view2 = this.bottomBar;
        if (view2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("bottomBar");
        } else {
            view = view2;
        }
        ViewCompat.setTransitionName(view, getString(com.disney.wdpro.R.string.foundationTransitionName));
        Slide slide = new Slide();
        slide.setSlideEdge(8388613);
        getWindow().setEnterTransition(slide);
        getWindow().setAllowEnterTransitionOverlap(true);
        getViewModel().getBadgeHelperListener().observe(this, new Observer() { // from class: com.go.disney.disneycruise.app.navigation.DclFoundationBaseActivity$$ExternalSyntheticLambda2
            public final void onChanged(Object obj) {
                this.f$0.setBadge((BadgeModel) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean initBottomNavigationComponent$lambda$2(DclFoundationBaseActivity dclFoundationBaseActivity, MenuItem menuItem) {
        Intrinsics.checkNotNullParameter(menuItem, "item");
        return dclFoundationBaseActivity.onItemSelected(menuItem);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void initBottomNavigationComponent$lambda$3(DclFoundationBaseActivity dclFoundationBaseActivity, MenuItem menuItem) {
        Intrinsics.checkNotNullParameter(menuItem, "item");
        dclFoundationBaseActivity.onItemReselected();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void setBadge(BadgeModel badgeModel) {
        if (badgeModel != null) {
            try {
                BadgeDrawable menu = getMenu(badgeModel.getViewId());
                if (menu != null) {
                    menu.setVisible(badgeModel.getNumber() != null);
                }
            } catch (Exception e) {
                e.printStackTrace();
                getViewModel().recordHandledException(e);
            }
        }
    }

    private final BadgeDrawable getMenu(int viewId) {
        NavigationBarView navigationBarView = null;
        if (viewId != 100) {
            return null;
        }
        NavigationBarView navigationBarView2 = this.bottomBar;
        if (navigationBarView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("bottomBar");
        } else {
            navigationBarView = navigationBarView2;
        }
        return navigationBarView.getOrCreateBadge(R$id.more_menu);
    }

    protected final void setBottomBarItemsAccessibility() {
        int size = getMenu().size();
        if (size > 0) {
            IntIterator it = RangesKt.until(0, size).iterator();
            while (it.hasNext()) {
                int iNextInt = it.nextInt();
                MenuItem item = getMenu().getItem(iNextInt);
                MenuItemCompat.setContentDescription(item, ((Object) item.getTitle()) + ", Tab, " + (iNextInt + 1) + " of " + size);
            }
        }
    }

    public final BottomNavigationView getBottomBar() {
        BottomNavigationView bottomNavigationView = this.bottomBar;
        if (bottomNavigationView != null) {
            return bottomNavigationView;
        }
        Intrinsics.throwUninitializedPropertyAccessException("bottomBar");
        return null;
    }

    private final boolean onItemSelected(MenuItem item) {
        hideServiceErrorBanner();
        getViewModel().getCurrentItem().setValue(item);
        this.navButtonTapped = true;
        return true;
    }

    private final void onItemReselected() {
        getSupportFragmentManager().popBackStackImmediate((String) null, 1);
    }

    @Override // com.go.disney.disneycruise.app.navigation.DclBaseActivity
    public void addFragment(Fragment fragment, int containerId) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        clearBackStack();
        FragmentTransaction fragmentTransactionBeginTransaction = getSupportFragmentManager().beginTransaction();
        Intrinsics.checkNotNullExpressionValue(fragmentTransactionBeginTransaction, "beginTransaction(...)");
        fragmentTransactionBeginTransaction.replace(containerId, fragment);
        int i = com.disney.wdpro.R.anim.do_nothing;
        fragmentTransactionBeginTransaction.setCustomAnimations(i, i);
        fragmentTransactionBeginTransaction.commit();
    }

    private final void clearBackStack() {
        this.isClearingBackStack = true;
        FragmentUtils fragmentUtils = FragmentUtils.INSTANCE;
        fragmentUtils.setDisableFragmentAnimations(true);
        getSupportFragmentManager().popBackStackImmediate((String) null, 1);
        fragmentUtils.setDisableFragmentAnimations(false);
        this.isClearingBackStack = false;
    }

    @Override // com.go.disney.disneycruise.app.navigation.DclFoundationActivityType
    public void stepToTheRight(Fragment fragment) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        hideServiceErrorBanner();
        replaceFragment(fragment);
    }

    @Override // com.go.disney.disneycruise.app.navigation.DclFoundationActivityType
    public void selectTabById(TabValue tabValue, boolean navButtonTapped) {
        Intrinsics.checkNotNullParameter(tabValue, "tabValue");
        MenuItem menuItemFindItem = getMenu().findItem(tabValue.getTabId());
        if (menuItemFindItem != null) {
            this.navButtonTapped = navButtonTapped;
            NavigationBarView navigationBarView = this.bottomBar;
            if (navigationBarView == null) {
                Intrinsics.throwUninitializedPropertyAccessException("bottomBar");
                navigationBarView = null;
            }
            navigationBarView.setSelectedItemId(menuItemFindItem.getItemId());
        }
    }

    @Override // com.go.disney.disneycruise.app.navigation.DclFoundationActivityType
    /* JADX INFO: renamed from: isClearingBackStack, reason: from getter */
    public boolean getIsClearingBackStack() {
        return this.isClearingBackStack;
    }

    protected int getContentViewResId() {
        return R$layout.activity_dcl_foundation_base;
    }

    protected int getMenuResId() {
        return R$menu.dcl_onboard_bottom_menu;
    }
}
