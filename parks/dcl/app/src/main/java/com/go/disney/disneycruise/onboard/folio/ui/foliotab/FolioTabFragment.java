package com.go.disney.disneycruise.onboard.folio.ui.foliotab;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProvider;
import androidx.viewpager.widget.ViewPager;
import com.go.disney.disneycruise.app.DclFragment;
import com.go.disney.disneycruise.onboard.folio.R;
import com.go.disney.disneycruise.onboard.folio.data.model.TabInfo;
import com.go.disney.disneycruise.onboard.folio.di.DclOnBoardFolioComponentProvider;
import com.go.disney.disneycruise.onboard.folio.ui.adapter.FolioPagerAdapter;
import com.go.disney.disneycruise.onboard.folio.ui.overview.FolioOverviewFragment;
import com.go.disney.disneycruise.onboard.folio.ui.recent.RecentPurchasesFragment;
import com.go.disney.disneycruise.onboard.folio.ui.viewmodels.FolioActivityViewModel;
import com.google.android.material.tabs.TabLayout;
import java.util.List;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: FolioTabFragment.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\u0086\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0007\n\u0002\b\b\u0018\u0000 ;2\u00020\u00012\u00020\u0002:\u0001;B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0012\u0010\u0018\u001a\u00020\u00192\b\u0010\u001a\u001a\u0004\u0018\u00010\u001bH\u0016J&\u0010\u001c\u001a\u0004\u0018\u00010\u001d2\u0006\u0010\u001e\u001a\u00020\u001f2\b\u0010 \u001a\u0004\u0018\u00010!2\b\u0010\u001a\u001a\u0004\u0018\u00010\u001bH\u0016J\u001a\u0010\"\u001a\u00020\u00192\u0006\u0010#\u001a\u00020\u001d2\b\u0010\u001a\u001a\u0004\u0018\u00010\u001bH\u0016J\b\u0010$\u001a\u00020\u0019H\u0016J\b\u0010%\u001a\u00020\u0019H\u0002J\b\u0010&\u001a\u00020\u0019H\u0002J\b\u0010'\u001a\u00020\u0019H\u0002J\u000e\u0010(\u001a\b\u0012\u0004\u0012\u00020*0)H\u0002J\u0018\u0010+\u001a\u00020*2\u0006\u0010,\u001a\u00020-2\u0006\u0010.\u001a\u00020/H\u0002J \u00100\u001a\u00020\u00192\u0006\u00101\u001a\u0002022\u0006\u00103\u001a\u0002042\u0006\u00105\u001a\u000202H\u0016J\u0010\u00106\u001a\u00020\u00192\u0006\u00101\u001a\u000202H\u0016J\u0010\u00107\u001a\u00020\u00192\u0006\u00108\u001a\u000202H\u0016J\u0010\u00109\u001a\u00020\u00192\u0006\u0010:\u001a\u000202H\u0002R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0082.¢\u0006\u0002\n\u0000R\u0010\u0010\u000b\u001a\u0004\u0018\u00010\fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u000eX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u000eX\u0082\u000e¢\u0006\u0002\n\u0000R\u001e\u0010\u0010\u001a\u00020\u00118\u0006@\u0006X\u0087.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0012\u0010\u0013\"\u0004\b\u0014\u0010\u0015R\u000e\u0010\u0016\u001a\u00020\u0017X\u0082.¢\u0006\u0002\n\u0000¨\u0006<"}, d2 = {"Lcom/go/disney/disneycruise/onboard/folio/ui/foliotab/FolioTabFragment;", "Lcom/go/disney/disneycruise/app/DclFragment;", "Landroidx/viewpager/widget/ViewPager$OnPageChangeListener;", "<init>", "()V", "viewPager", "Landroidx/viewpager/widget/ViewPager;", "folioTabViewModel", "Lcom/go/disney/disneycruise/onboard/folio/ui/foliotab/FolioTabViewModel;", "folioActivityViewModel", "Lcom/go/disney/disneycruise/onboard/folio/ui/viewmodels/FolioActivityViewModel;", "folioPagerAdapter", "Lcom/go/disney/disneycruise/onboard/folio/ui/adapter/FolioPagerAdapter;", "isTabAccessibilityIdsAssigned", "", "isOpenOrdersDisplayed", "viewModelFactory", "Landroidx/lifecycle/ViewModelProvider$Factory;", "getViewModelFactory", "()Landroidx/lifecycle/ViewModelProvider$Factory;", "setViewModelFactory", "(Landroidx/lifecycle/ViewModelProvider$Factory;)V", "tabLayout", "Lcom/google/android/material/tabs/TabLayout;", "onCreate", "", "savedInstanceState", "Landroid/os/Bundle;", "onCreateView", "Landroid/view/View;", "inflater", "Landroid/view/LayoutInflater;", "container", "Landroid/view/ViewGroup;", "onViewCreated", "view", "onDestroyView", "setUpViewPagerAdapter", "setTabAccessibilityIds", "observeSelectedTabIndex", "getFolioTabs", "", "Lcom/go/disney/disneycruise/onboard/folio/data/model/TabInfo;", "createNewTab", "fragment", "Landroidx/fragment/app/Fragment;", "tabName", "", "onPageScrolled", "position", "", "positionOffset", "", "positionOffsetPixels", "onPageSelected", "onPageScrollStateChanged", "state", "setAccessibilityTabContent", "selectedIndex", "Companion", "dcl-onboard-folio_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nFolioTabFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 FolioTabFragment.kt\ncom/go/disney/disneycruise/onboard/folio/ui/foliotab/FolioTabFragment\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,198:1\n1#2:199\n*E\n"})
public final class FolioTabFragment extends DclFragment implements ViewPager.OnPageChangeListener {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final int OPEN_TAB_INDEX = 0;
    private static final int OVERVIEW_SINGLE_TAB_INDEX = 0;
    private static final int OVERVIEW_TAB_INDEX = 1;
    private static final String TAB_POSITION = "TAB_POSITION";
    private FolioActivityViewModel folioActivityViewModel;
    private FolioPagerAdapter folioPagerAdapter;
    private FolioTabViewModel folioTabViewModel;
    private boolean isOpenOrdersDisplayed;
    private boolean isTabAccessibilityIdsAssigned;
    private TabLayout tabLayout;

    @Inject
    public ViewModelProvider.Factory viewModelFactory;
    private ViewPager viewPager;

    @Override // com.disney.wdpro.commons.navigation.NavigationExecutor
    public /* bridge */ /* synthetic */ void navigate(String str) {
        super.navigate(str);
    }

    @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
    public void onPageScrolled(int position, float positionOffset, int positionOffsetPixels) {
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

    @Override // com.go.disney.disneycruise.app.DclFragment, androidx.fragment.app.Fragment
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        FragmentActivity activity = getActivity();
        Object application = activity != null ? activity.getApplication() : null;
        Intrinsics.checkNotNull(application, "null cannot be cast to non-null type com.go.disney.disneycruise.onboard.folio.di.DclOnBoardFolioComponentProvider");
        ((DclOnBoardFolioComponentProvider) application).getDclOnBoardFolioComponent().inject(this);
        this.folioTabViewModel = (FolioTabViewModel) new ViewModelProvider(this, getViewModelFactory()).get(FolioTabViewModel.class);
        FragmentActivity activity2 = getActivity();
        if (activity2 != null) {
            this.folioActivityViewModel = (FolioActivityViewModel) new ViewModelProvider(activity2, getViewModelFactory()).get(FolioActivityViewModel.class);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        return inflater.inflate(R.layout.fragment_folio_tabs, container, false);
    }

    @Override // com.go.disney.disneycruise.app.DclFragment, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, savedInstanceState);
        ViewPager viewPager = (ViewPager) view.findViewById(R.id.viewpager);
        this.viewPager = viewPager;
        FolioTabViewModel folioTabViewModel = null;
        if (viewPager == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewPager");
            viewPager = null;
        }
        viewPager.addOnPageChangeListener(this);
        TabLayout tabLayout = (TabLayout) view.findViewById(R.id.sliding_tabs);
        this.tabLayout = tabLayout;
        if (tabLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tabLayout");
            tabLayout = null;
        }
        ViewPager viewPager2 = this.viewPager;
        if (viewPager2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewPager");
            viewPager2 = null;
        }
        tabLayout.setupWithViewPager(viewPager2);
        FolioTabViewModel folioTabViewModel2 = this.folioTabViewModel;
        if (folioTabViewModel2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("folioTabViewModel");
            folioTabViewModel2 = null;
        }
        folioTabViewModel2.getDisplayOpenOrders().observe(getViewLifecycleOwner(), new FolioTabFragment$sam$androidx_lifecycle_Observer$0(new Function1() { // from class: com.go.disney.disneycruise.onboard.folio.ui.foliotab.FolioTabFragment$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return FolioTabFragment.onViewCreated$lambda$1(this.f$0, (Boolean) obj);
            }
        }));
        FolioTabViewModel folioTabViewModel3 = this.folioTabViewModel;
        if (folioTabViewModel3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("folioTabViewModel");
            folioTabViewModel3 = null;
        }
        folioTabViewModel3.getHasCachedFolioData().observe(getViewLifecycleOwner(), new FolioTabFragment$sam$androidx_lifecycle_Observer$0(new Function1() { // from class: com.go.disney.disneycruise.onboard.folio.ui.foliotab.FolioTabFragment$$ExternalSyntheticLambda2
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return FolioTabFragment.onViewCreated$lambda$2(this.f$0, (Boolean) obj);
            }
        }));
        Bundle arguments = getArguments();
        if (arguments != null) {
            if (!arguments.containsKey(TAB_POSITION)) {
                arguments = null;
            }
            if (arguments != null) {
                FolioTabViewModel folioTabViewModel4 = this.folioTabViewModel;
                if (folioTabViewModel4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("folioTabViewModel");
                    folioTabViewModel4 = null;
                }
                folioTabViewModel4.setSelectedTabIndex(arguments.getInt(TAB_POSITION));
                FolioTabViewModel folioTabViewModel5 = this.folioTabViewModel;
                if (folioTabViewModel5 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("folioTabViewModel");
                } else {
                    folioTabViewModel = folioTabViewModel5;
                }
                folioTabViewModel.setUserInteractedWithTabs(true);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onViewCreated$lambda$1(FolioTabFragment folioTabFragment, Boolean bool) {
        folioTabFragment.isOpenOrdersDisplayed = bool.booleanValue();
        FolioTabViewModel folioTabViewModel = folioTabFragment.folioTabViewModel;
        FolioTabViewModel folioTabViewModel2 = null;
        if (folioTabViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("folioTabViewModel");
            folioTabViewModel = null;
        }
        folioTabViewModel.setSelectedTabIndex(1);
        FolioTabViewModel folioTabViewModel3 = folioTabFragment.folioTabViewModel;
        if (folioTabViewModel3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("folioTabViewModel");
        } else {
            folioTabViewModel2 = folioTabViewModel3;
        }
        folioTabViewModel2.getRecentOrdersCount$dcl_onboard_folio_release();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onViewCreated$lambda$2(FolioTabFragment folioTabFragment, Boolean bool) {
        if (Intrinsics.areEqual(bool, Boolean.TRUE)) {
            folioTabFragment.setUpViewPagerAdapter();
        }
        return Unit.INSTANCE;
    }

    @Override // com.go.disney.disneycruise.app.DclFragment, androidx.fragment.app.Fragment
    public void onDestroyView() {
        this.folioPagerAdapter = null;
        super.onDestroyView();
    }

    private final void setUpViewPagerAdapter() {
        if (this.folioPagerAdapter == null) {
            this.folioPagerAdapter = new FolioPagerAdapter(getChildFragmentManager(), getFolioTabs());
            ViewPager viewPager = this.viewPager;
            if (viewPager == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewPager");
                viewPager = null;
            }
            viewPager.setAdapter(this.folioPagerAdapter);
            observeSelectedTabIndex();
            if (this.isTabAccessibilityIdsAssigned) {
                return;
            }
            setTabAccessibilityIds();
        }
    }

    private final void setTabAccessibilityIds() {
        TabLayout tabLayout = null;
        if (this.isOpenOrdersDisplayed) {
            TabLayout tabLayout2 = this.tabLayout;
            if (tabLayout2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("tabLayout");
                tabLayout2 = null;
            }
            TabLayout.Tab tabAt = tabLayout2.getTabAt(0);
            if (tabAt != null) {
                tabAt.view.setId(R.id.tab_open);
            }
            TabLayout tabLayout3 = this.tabLayout;
            if (tabLayout3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("tabLayout");
            } else {
                tabLayout = tabLayout3;
            }
            TabLayout.Tab tabAt2 = tabLayout.getTabAt(1);
            if (tabAt2 != null) {
                tabAt2.view.setId(R.id.tab_overview);
            }
        } else {
            TabLayout tabLayout4 = this.tabLayout;
            if (tabLayout4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("tabLayout");
            } else {
                tabLayout = tabLayout4;
            }
            TabLayout.Tab tabAt3 = tabLayout.getTabAt(0);
            if (tabAt3 != null) {
                tabAt3.view.setId(R.id.tab_overview);
            }
        }
        this.isTabAccessibilityIdsAssigned = true;
    }

    private final void observeSelectedTabIndex() {
        FolioTabViewModel folioTabViewModel = this.folioTabViewModel;
        if (folioTabViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("folioTabViewModel");
            folioTabViewModel = null;
        }
        folioTabViewModel.getSelectedTabIndex().observe(getViewLifecycleOwner(), new Observer() { // from class: com.go.disney.disneycruise.onboard.folio.ui.foliotab.FolioTabFragment$$ExternalSyntheticLambda0
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                FolioTabFragment.observeSelectedTabIndex$lambda$8(this.f$0, (Integer) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void observeSelectedTabIndex$lambda$8(FolioTabFragment folioTabFragment, Integer num) {
        ViewPager viewPager = folioTabFragment.viewPager;
        if (viewPager == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewPager");
            viewPager = null;
        }
        viewPager.setCurrentItem(num.intValue());
        Intrinsics.checkNotNull(num);
        folioTabFragment.setAccessibilityTabContent(num.intValue());
    }

    private final List<TabInfo> getFolioTabs() {
        if (this.isOpenOrdersDisplayed) {
            RecentPurchasesFragment recentPurchasesFragment = new RecentPurchasesFragment();
            String string = getString(R.string.cruise_folio_recent_tab_title);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            TabInfo tabInfoCreateNewTab = createNewTab(recentPurchasesFragment, string);
            FolioOverviewFragment folioOverviewFragmentNewInstance = FolioOverviewFragment.INSTANCE.newInstance();
            String string2 = getString(R.string.cruise_folio_overview_tab_title);
            Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
            return CollectionsKt.listOf((Object[]) new TabInfo[]{tabInfoCreateNewTab, createNewTab(folioOverviewFragmentNewInstance, string2)});
        }
        FolioOverviewFragment folioOverviewFragmentNewInstance2 = FolioOverviewFragment.INSTANCE.newInstance();
        String string3 = getString(R.string.cruise_folio_overview_tab_title);
        Intrinsics.checkNotNullExpressionValue(string3, "getString(...)");
        return CollectionsKt.listOf(createNewTab(folioOverviewFragmentNewInstance2, string3));
    }

    private final TabInfo createNewTab(Fragment fragment, String tabName) {
        return new TabInfo(fragment, tabName);
    }

    @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
    public void onPageSelected(int position) {
        FolioTabViewModel folioTabViewModel = this.folioTabViewModel;
        FolioTabViewModel folioTabViewModel2 = null;
        if (folioTabViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("folioTabViewModel");
            folioTabViewModel = null;
        }
        folioTabViewModel.setSelectedTabIndex(position);
        if (!this.isOpenOrdersDisplayed) {
            FolioTabViewModel folioTabViewModel3 = this.folioTabViewModel;
            if (folioTabViewModel3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("folioTabViewModel");
                folioTabViewModel3 = null;
            }
            folioTabViewModel3.trackStateOverviewTab();
            FolioTabViewModel folioTabViewModel4 = this.folioTabViewModel;
            if (folioTabViewModel4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("folioTabViewModel");
            } else {
                folioTabViewModel2 = folioTabViewModel4;
            }
            folioTabViewModel2.trackTapOverviewAction();
            return;
        }
        if (position != 0) {
            if (1 == position) {
                FolioTabViewModel folioTabViewModel5 = this.folioTabViewModel;
                if (folioTabViewModel5 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("folioTabViewModel");
                    folioTabViewModel5 = null;
                }
                folioTabViewModel5.trackStateOverviewTab();
                FolioTabViewModel folioTabViewModel6 = this.folioTabViewModel;
                if (folioTabViewModel6 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("folioTabViewModel");
                } else {
                    folioTabViewModel2 = folioTabViewModel6;
                }
                folioTabViewModel2.trackTapOverviewAction();
                return;
            }
            return;
        }
        FolioTabViewModel folioTabViewModel7 = this.folioTabViewModel;
        if (folioTabViewModel7 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("folioTabViewModel");
            folioTabViewModel7 = null;
        }
        folioTabViewModel7.trackStateOpenTab();
        FolioTabViewModel folioTabViewModel8 = this.folioTabViewModel;
        if (folioTabViewModel8 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("folioTabViewModel");
            folioTabViewModel8 = null;
        }
        folioTabViewModel8.trackTapOpenAction();
        FolioTabViewModel folioTabViewModel9 = this.folioTabViewModel;
        if (folioTabViewModel9 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("folioTabViewModel");
        } else {
            folioTabViewModel2 = folioTabViewModel9;
        }
        folioTabViewModel2.trackActionIfNoOpenReceipts();
    }

    @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
    public void onPageScrollStateChanged(int state) {
        FolioTabViewModel folioTabViewModel = this.folioTabViewModel;
        if (folioTabViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("folioTabViewModel");
            folioTabViewModel = null;
        }
        folioTabViewModel.setUserInteractedWithTabs(true);
    }

    private final void setAccessibilityTabContent(int selectedIndex) {
        TabLayout tabLayout = this.tabLayout;
        if (tabLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tabLayout");
            tabLayout = null;
        }
        int tabCount = tabLayout.getTabCount();
        for (int i = 0; i < tabCount; i++) {
            TabLayout tabLayout2 = this.tabLayout;
            if (tabLayout2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("tabLayout");
                tabLayout2 = null;
            }
            TabLayout.Tab tabAt = tabLayout2.getTabAt(i);
            String string = getString(Intrinsics.areEqual(tabAt != null ? tabAt.getText() : null, getString(R.string.cruise_folio_recent_tab_title)) ? R.string.accessibility_folio_tab_recent_title : R.string.accessibility_folio_tab_overview_title);
            Intrinsics.checkNotNull(string);
            int i2 = R.string.accessibility_folio_tabs_content_description;
            if (selectedIndex == i) {
                i2 = R.string.accessibility_folio_tabs_content_description_selected;
            }
            if (tabAt != null) {
                tabAt.setContentDescription(getString(i2, string, Integer.valueOf(i + 1), Integer.valueOf(tabCount)));
            }
        }
    }

    /* JADX INFO: compiled from: FolioTabFragment.kt */
    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\n\u001a\u00020\u000b2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u0007¢\u0006\u0002\u0010\rR\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0007X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0007X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u000e"}, d2 = {"Lcom/go/disney/disneycruise/onboard/folio/ui/foliotab/FolioTabFragment$Companion;", "", "<init>", "()V", FolioTabFragment.TAB_POSITION, "", "OPEN_TAB_INDEX", "", "OVERVIEW_TAB_INDEX", "OVERVIEW_SINGLE_TAB_INDEX", "newInstance", "Lcom/go/disney/disneycruise/onboard/folio/ui/foliotab/FolioTabFragment;", "selectedTabIndex", "(Ljava/lang/Integer;)Lcom/go/disney/disneycruise/onboard/folio/ui/foliotab/FolioTabFragment;", "dcl-onboard-folio_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public static /* synthetic */ FolioTabFragment newInstance$default(Companion companion, Integer num, int i, Object obj) {
            if ((i & 1) != 0) {
                num = null;
            }
            return companion.newInstance(num);
        }

        public final FolioTabFragment newInstance(Integer selectedTabIndex) {
            FolioTabFragment folioTabFragment = new FolioTabFragment();
            Bundle bundle = new Bundle();
            if (selectedTabIndex != null) {
                bundle.putInt(FolioTabFragment.TAB_POSITION, selectedTabIndex.intValue());
            }
            folioTabFragment.setArguments(bundle);
            return folioTabFragment;
        }
    }
}
