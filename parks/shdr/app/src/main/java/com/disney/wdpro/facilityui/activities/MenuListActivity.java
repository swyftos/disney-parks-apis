package com.disney.wdpro.facilityui.activities;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.appcompat.widget.Toolbar;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.viewmodel.CreationExtras;
import androidx.viewpager.widget.ViewPager;
import com.disney.wdpro.commons.BaseActivity;
import com.disney.wdpro.commons.BaseFragment;
import com.disney.wdpro.commons.monitor.ReachabilityMonitor;
import com.disney.wdpro.facility.business.MenuApiClient;
import com.disney.wdpro.facility.model.Menu;
import com.disney.wdpro.facility.model.Menus;
import com.disney.wdpro.facilityui.FacilityUIComponent;
import com.disney.wdpro.facilityui.FacilityUIComponentProvider;
import com.disney.wdpro.facilityui.R;
import com.disney.wdpro.facilityui.fragments.MenuListFragment;
import com.disney.wdpro.facilityui.manager.FacilityUIManager;
import com.disney.wdpro.profile_ui.AnalyticsConstants;
import com.disney.wdpro.profile_ui.utils.Constants;
import com.disney.wdpro.support.activities.SecondLevelActivity;
import com.disney.wdpro.support.adapter.TabViewPagerAdapter;
import com.disney.wdpro.support.util.AccessibilityUtil;
import com.google.android.material.tabs.TabLayout;
import com.google.common.base.Predicate;
import com.google.common.collect.Collections2;
import com.google.common.collect.Maps;
import com.networkbench.agent.impl.instrumentation.NBSFragmentSession;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.squareup.otto.Subscribe;
import java.util.LinkedList;
import java.util.List;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
public class MenuListActivity extends SecondLevelActivity {
    public static final String FACILITY_ID = "facility_id";
    public static final String FACILITY_NAME = "facility_name";
    private String facilityId;
    private FacilityUIManager facilityManager;
    private boolean isLoading = true;
    private LoadingFragment loadingFragment;
    private List<Menu> menus;
    private TabViewPagerAdapter pagerAdapter;
    private ReachabilityMonitor reachabilityMonitor;
    private TabLayout tabLayout;
    private ViewPager viewPager;

    /* JADX INFO: renamed from: com.disney.wdpro.facilityui.activities.MenuListActivity$3, reason: invalid class name */
    static /* synthetic */ class AnonymousClass3 {
        static final /* synthetic */ int[] $SwitchMap$com$disney$wdpro$facilityui$activities$MenuListActivity$LoadingFragment$LoadingFragmentError;

        static {
            int[] iArr = new int[LoadingFragment.LoadingFragmentError.values().length];
            $SwitchMap$com$disney$wdpro$facilityui$activities$MenuListActivity$LoadingFragment$LoadingFragmentError = iArr;
            try {
                iArr[LoadingFragment.LoadingFragmentError.NO_INTERNET.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$com$disney$wdpro$facilityui$activities$MenuListActivity$LoadingFragment$LoadingFragmentError[LoadingFragment.LoadingFragmentError.NO_MENUS.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                $SwitchMap$com$disney$wdpro$facilityui$activities$MenuListActivity$LoadingFragment$LoadingFragmentError[LoadingFragment.LoadingFragmentError.UNKNOWN.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    @NBSInstrumented
    public static class LoadingFragment extends BaseFragment {

        enum LoadingFragmentError {
            NO_INTERNET,
            NO_MENUS,
            UNKNOWN
        }

        @Override // com.disney.wdpro.commons.BaseFragment
        public String getAnalyticsPageName() {
            return "ignore";
        }

        @Override // com.disney.wdpro.commons.BaseFragment, androidx.fragment.app.Fragment
        public /* bridge */ /* synthetic */ CreationExtras getDefaultViewModelCreationExtras() {
            return super.getDefaultViewModelCreationExtras();
        }

        @Override // androidx.fragment.app.Fragment
        public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
            NBSFragmentSession.fragmentOnCreateViewBegin(this, viewGroup);
            View viewInflate = layoutInflater.inflate(R.layout.fragment_loading, viewGroup, false);
            ReachabilityMonitor.NetworkReachabilityEvent previousEvent = ((FacilityUIComponentProvider) getActivity().getApplication()).getFacilityUiComponent().getReachabilityMonitor().getPreviousEvent();
            if (previousEvent != null && !previousEvent.isReachable()) {
                setErrorMessage(LoadingFragmentError.NO_INTERNET, viewInflate);
            }
            NBSFragmentSession.fragmentOnCreateViewEnd(this);
            return viewInflate;
        }

        @Override // com.disney.wdpro.commons.BaseFragment, androidx.fragment.app.Fragment
        public void onResume() {
            NBSFragmentSession.fragmentResumeBegin(this);
            super.onResume();
            NBSFragmentSession.fragmentResumeEnd(this);
        }

        @Override // androidx.fragment.app.Fragment
        public void onStart() {
            NBSFragmentSession.fragmentStartBegin(this);
            super.onStart();
            NBSFragmentSession.fragmentStartEnd(this);
        }

        void setErrorMessage(LoadingFragmentError loadingFragmentError) {
            setErrorMessage(loadingFragmentError, getView());
        }

        void setErrorMessage(LoadingFragmentError loadingFragmentError, View view) {
            if (view != null) {
                view.findViewById(R.id.menu_loader).setVisibility(8);
                view.findViewById(R.id.view_internet_problems).setVisibility(0);
                TextView textView = (TextView) view.findViewById(R.id.view_no_results_title);
                TextView textView2 = (TextView) view.findViewById(R.id.view_no_results_subtitle);
                int i = AnonymousClass3.$SwitchMap$com$disney$wdpro$facilityui$activities$MenuListActivity$LoadingFragment$LoadingFragmentError[loadingFragmentError.ordinal()];
                if (i != 1) {
                    if (i == 2) {
                        textView.setText(R.string.finder_menu_no_menus);
                        textView2.setText("");
                        return;
                    } else {
                        if (i != 3) {
                            return;
                        }
                        textView.setText(R.string.finder_menu_error_message);
                        textView2.setText("");
                        return;
                    }
                }
                textView.setText(R.string.finder_list_internet_required);
                textView2.setText(R.string.finder_list_please_check_connection);
                this.analyticsHelper.trackStateWithSTEM("context/dining/menu/error", getActivity().getClass().getSimpleName(), Maps.immutableEntry("error.message", getResources().getString(R.string.finder_list_internet_required) + ". " + getResources().getString(R.string.finder_list_please_check_connection)));
            }
        }
    }

    private class MenuPagerAdapter extends TabViewPagerAdapter {
        public MenuPagerAdapter(FragmentManager fragmentManager) {
            super(fragmentManager);
        }

        @Override // androidx.viewpager.widget.PagerAdapter
        public int getItemPosition(Object obj) {
            if (getMonthCount() != 1) {
                return -2;
            }
            return super.getItemPosition(obj);
        }
    }

    private List<Menu> getListMenus(Menus menus) {
        LinkedList linkedList = new LinkedList();
        linkedList.addAll(Collections2.filter(menus.getMenus(), new Predicate<Menu>() { // from class: com.disney.wdpro.facilityui.activities.MenuListActivity.2
            @Override // com.google.common.base.Predicate
            public boolean apply(Menu menu) {
                return menu.getMenuType().equalsIgnoreCase(MenuApiClient.MealType.BREAKFAST.name()) || menu.getMenuType().equalsIgnoreCase(MenuApiClient.MealType.BRUNCH.name()) || menu.getMenuType().equalsIgnoreCase(MenuApiClient.MealType.DINNER.name()) || menu.getMenuType().equalsIgnoreCase(MenuApiClient.MealType.LOUNGE.name()) || menu.getMenuType().equalsIgnoreCase(MenuApiClient.MealType.LUNCH.name()) || menu.getMenuType().equalsIgnoreCase(MenuApiClient.MealType.SNACK.name()) || menu.getMenuType().equalsIgnoreCase(MenuApiClient.MealType.SPECIAL.name()) || menu.getMenuType().equalsIgnoreCase(MenuApiClient.MealType.POOL_BAR.toString()) || menu.getMenuType().equalsIgnoreCase(MenuApiClient.MealType.LATE_NIGHT_DINING.toString());
            }
        }));
        return linkedList;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.disney.wdpro.support.activities.SecondLevelActivity, com.disney.wdpro.commons.BaseActivity, androidx.fragment.app.FragmentActivity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        Toolbar toolbar = (Toolbar) findViewById(R.id.toolbar);
        toolbar.setTitle("");
        ((TextView) findViewById(R.id.toolbar_title)).setText(R.string.dining_menu_title);
        setSupportActionBar(toolbar);
        this.viewPager = (ViewPager) findViewById(R.id.viewPager);
        this.pagerAdapter = new MenuPagerAdapter(getSupportFragmentManager());
        LoadingFragment loadingFragment = new LoadingFragment();
        this.loadingFragment = loadingFragment;
        this.pagerAdapter.add(loadingFragment, "");
        TabLayout tabLayout = (TabLayout) findViewById(R.id.tabLayout);
        this.tabLayout = tabLayout;
        tabLayout.setVisibility(8);
        FacilityUIComponent facilityUiComponent = ((FacilityUIComponentProvider) getApplication()).getFacilityUiComponent();
        this.reachabilityMonitor = facilityUiComponent.getReachabilityMonitor();
        this.facilityManager = facilityUiComponent.getFacilityUIManager();
        this.facilityId = getIntent().getExtras().getString("facility_id");
        final String stringExtra = getIntent().getStringExtra(FACILITY_NAME);
        this.viewPager.addOnPageChangeListener(new ViewPager.OnPageChangeListener() { // from class: com.disney.wdpro.facilityui.activities.MenuListActivity.1
            @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
            public void onPageScrollStateChanged(int i) {
            }

            @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
            public void onPageScrolled(int i, float f, int i2) {
            }

            @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
            public void onPageSelected(int i) {
                if (MenuListActivity.this.isLoading) {
                    return;
                }
                ((BaseActivity) MenuListActivity.this).analyticsHelper.trackStateWithSTEM("content/dining/menu", getClass().getSimpleName(), Maps.immutableEntry(AnalyticsConstants.PAGE_DETAIL_NAME, stringExtra), Maps.immutableEntry(AnalyticsConstants.ONE_SOURCE_ID, MenuListActivity.this.facilityId.split(Constants.SEMICOLON_STRING)[0]), Maps.immutableEntry("menu.time", MenuListActivity.this.pagerAdapter.getPageTitle(i).toString()));
            }
        });
        this.viewPager.setAdapter(this.pagerAdapter);
        this.tabLayout.setupWithViewPager(this.viewPager);
    }

    @Subscribe
    public void onMenusLookup(FacilityUIManager.ReturnDiningMenuEvent returnDiningMenuEvent) {
        if (!returnDiningMenuEvent.isSuccess()) {
            this.loadingFragment.setErrorMessage(LoadingFragment.LoadingFragmentError.UNKNOWN);
            return;
        }
        this.isLoading = false;
        List<Menu> listMenus = getListMenus(returnDiningMenuEvent.getPayload());
        this.menus = listMenus;
        if (listMenus.isEmpty()) {
            this.loadingFragment.setErrorMessage(LoadingFragment.LoadingFragmentError.NO_MENUS);
            return;
        }
        this.pagerAdapter.clear();
        for (Menu menu : this.menus) {
            this.pagerAdapter.add(MenuListFragment.newInstance(menu, menu.getMenuType()), menu.getMenuType());
        }
        this.tabLayout.removeAllTabs();
        this.pagerAdapter.notifyDataSetChanged();
        this.tabLayout.setupWithViewPager(this.viewPager);
        AccessibilityUtil.setTabsSuffix(this.tabLayout);
        if (this.pagerAdapter.getMonthCount() <= 1) {
            this.tabLayout.setVisibility(8);
        } else {
            this.tabLayout.setVisibility(0);
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.disney.wdpro.support.activities.SecondLevelActivity, com.disney.wdpro.commons.BaseActivity, androidx.fragment.app.FragmentActivity
    public void onResume() {
        super.onResume();
        ReachabilityMonitor.NetworkReachabilityEvent previousEvent = this.reachabilityMonitor.getPreviousEvent();
        if (previousEvent != null && previousEvent.isReachable() && this.menus == null) {
            this.facilityManager.lookupMenusForFacility(this.facilityId, null, null);
        }
    }

    @Override // androidx.appcompat.app.AppCompatActivity
    public void setContentView(int i) {
        super.setContentView(R.layout.activity_second_level_tabs);
    }
}
