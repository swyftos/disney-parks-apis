package com.disney.wdpro.opp.dine.menu_list.ui.fragments;

import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.r;
import androidx.viewpager.widget.ViewPager;
import com.disney.wdpro.commons.f;
import com.disney.wdpro.commons.monitor.v;
import com.disney.wdpro.commons.utils.l;
import com.disney.wdpro.ma.orion.ui.common.analytics.OrionCommonAnalyticsConstants;
import com.disney.wdpro.opp.dine.R;
import com.disney.wdpro.opp.dine.menu_list.adapters.MenuPagerAdapter;
import com.disney.wdpro.opp.dine.menu_list.manager.MenuManager;
import com.disney.wdpro.opp.dine.menu_list.model.Menu;
import com.disney.wdpro.opp.dine.menu_list.model.Menus;
import com.disney.wdpro.opp.dine.menu_list.ui.fragments.di.MenuListFragmentSubcomponent;
import com.disney.wdpro.support.adapter.d;
import com.disney.wdpro.support.util.b;
import com.disney.wdpro.support.widget.SnowballHeader;
import com.google.android.material.tabs.TabLayout;
import com.google.common.base.s;
import com.google.common.collect.q1;
import com.squareup.otto.Subscribe;
import java.util.List;
import java.util.Map;
import javax.inject.Inject;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
public class MenuListFragmentLanding extends f {
    public static final String ERROR_CODE_KEY = "error.code";
    public static final String ERROR_CODE_MESSAGE = "error.message";
    public static final String ERROR_INTERNET_DISCONNECTED = "ERROR_INTERNET_DISCONNECTED";
    public static final String FACILITY_ID = "facility_id";
    public static final String FACILITY_NAME = "facility_name";
    public static final String MENU_TIME = "menu.time";
    public static final String SHOW_HEADER_FLAG = "header_flag";
    public static final String TRACK_STATE_STEM = "content/dining/menu";
    public static final String TRACK_STATE_STEM_ERROR = String.format("%s/error", TRACK_STATE_STEM);
    private String errorDetails;
    private String errorTitle;
    private String facilityId;
    private String facilityName;

    @Inject
    l glueTextUtil;
    private Listener listener;
    private FrameLayout loadingView;
    private MenuManager menuManager;
    private List<Menu> menus;
    private boolean mustShowHeader;
    private d pagerAdapter;
    private v reachabilityMonitor;
    private TabLayout tabLayout;
    private ViewPager viewPager;
    private boolean isLoading = true;
    private final View.OnClickListener toolbarNavigationClickListener = new View.OnClickListener() { // from class: com.disney.wdpro.opp.dine.menu_list.ui.fragments.a
        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            this.a.lambda$new$0(view);
        }
    };

    /* JADX INFO: renamed from: com.disney.wdpro.opp.dine.menu_list.ui.fragments.MenuListFragmentLanding$2, reason: invalid class name */
    static /* synthetic */ class AnonymousClass2 {
        static final /* synthetic */ int[] $SwitchMap$com$disney$wdpro$opp$dine$menu_list$ui$fragments$MenuListFragmentLanding$LoadingViewError;

        static {
            int[] iArr = new int[LoadingViewError.values().length];
            $SwitchMap$com$disney$wdpro$opp$dine$menu_list$ui$fragments$MenuListFragmentLanding$LoadingViewError = iArr;
            try {
                iArr[LoadingViewError.NO_INTERNET.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$com$disney$wdpro$opp$dine$menu_list$ui$fragments$MenuListFragmentLanding$LoadingViewError[LoadingViewError.NO_MENUS.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                $SwitchMap$com$disney$wdpro$opp$dine$menu_list$ui$fragments$MenuListFragmentLanding$LoadingViewError[LoadingViewError.UNKNOWN.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    public interface Listener {
        MenuListFragmentSubcomponent getMenuListFragmentSubComponent();
    }

    public enum LoadingViewError {
        NO_INTERNET,
        NO_MENUS,
        UNKNOWN
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$new$0(View view) {
        r activity = getActivity();
        if (activity != null) {
            activity.finish();
        }
    }

    public static Fragment newInstance(String str, String str2) {
        return newInstance(str, str2, Boolean.TRUE);
    }

    private void sendErrorTrackEvent(String str) {
        ((f) this).analyticsHelper.i(TRACK_STATE_STEM_ERROR, requireActivity().getClass().getSimpleName(), new Map.Entry[]{q1.m(ERROR_CODE_KEY, str), q1.m(ERROR_CODE_MESSAGE, String.format("%s. %s", this.errorTitle, this.errorDetails)), q1.m(OrionCommonAnalyticsConstants.KEY_PAGE_DETAIL_NAME, this.facilityName), q1.m(OrionCommonAnalyticsConstants.KEY_ONE_SOURCE_ID, this.facilityId)});
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void sendTrackStateEvent(int i) {
        if (this.isLoading) {
            return;
        }
        ((f) this).analyticsHelper.i(TRACK_STATE_STEM, getClass().getSimpleName(), new Map.Entry[]{q1.m(OrionCommonAnalyticsConstants.KEY_PAGE_DETAIL_NAME, this.facilityName), q1.m(OrionCommonAnalyticsConstants.KEY_ONE_SOURCE_ID, this.facilityId), q1.m(MENU_TIME, this.pagerAdapter.getPageTitle(i).toString())});
    }

    private void setErrorMessage(LoadingViewError loadingViewError) {
        setErrorMessage(loadingViewError, getView());
    }

    public String getAnalyticsPageName() {
        return "ignore";
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void onAttach(Context context) {
        super.onAttach(context);
        s.z(context instanceof Listener, "activity must implement " + Listener.class.getName());
        Listener listener = (Listener) context;
        this.listener = listener;
        MenuListFragmentSubcomponent menuListFragmentSubComponent = listener.getMenuListFragmentSubComponent();
        if (menuListFragmentSubComponent != null) {
            this.reachabilityMonitor = menuListFragmentSubComponent.getReachabilityMonitor();
            this.menuManager = menuListFragmentSubComponent.getMenuManager();
            menuListFragmentSubComponent.inject(this);
        }
    }

    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        if (getArguments() != null) {
            this.facilityId = getArguments().getString(FACILITY_ID);
            this.facilityName = getArguments().getString(FACILITY_NAME);
            this.mustShowHeader = getArguments().getBoolean(SHOW_HEADER_FLAG, true);
        }
        s.e(this.facilityId != null, "FACILITY_ID can not be null");
        this.pagerAdapter = new MenuPagerAdapter(getChildFragmentManager());
    }

    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        ViewGroup viewGroup2 = (ViewGroup) layoutInflater.inflate(R.layout.view_menu_pager_layout, viewGroup, false);
        this.viewPager = viewGroup2.findViewById(R.id.viewPager);
        this.tabLayout = viewGroup2.findViewById(R.id.tabLayout);
        this.loadingView = (FrameLayout) viewGroup2.findViewById(R.id.loadingView);
        SnowballHeader snowballHeaderFindViewById = viewGroup2.findViewById(R.id.viewMenuHeader);
        snowballHeaderFindViewById.setHeaderTitle(this.glueTextUtil.c(getString(R.string.cb_dining_menu_title)));
        cp.a.c(snowballHeaderFindViewById);
        snowballHeaderFindViewById.setNavigationIcon(R.drawable.mobile_order_back_arrow);
        snowballHeaderFindViewById.getToolbar().setNavigationOnClickListener(this.toolbarNavigationClickListener);
        if (!this.mustShowHeader) {
            snowballHeaderFindViewById.setVisibility(8);
        }
        this.viewPager.addOnPageChangeListener(new ViewPager.j() { // from class: com.disney.wdpro.opp.dine.menu_list.ui.fragments.MenuListFragmentLanding.1
            public void onPageScrollStateChanged(int i) {
            }

            public void onPageScrolled(int i, float f, int i2) {
            }

            public void onPageSelected(int i) {
                MenuListFragmentLanding.this.sendTrackStateEvent(i);
            }
        });
        this.viewPager.setAdapter(this.pagerAdapter);
        this.tabLayout.setupWithViewPager(this.viewPager);
        return viewGroup2;
    }

    @Subscribe
    public void onMenusLookup(MenuManager.ReturnDiningMenuEvent returnDiningMenuEvent) {
        if (!returnDiningMenuEvent.isSuccess()) {
            setErrorMessage(LoadingViewError.UNKNOWN);
            sendErrorTrackEvent(returnDiningMenuEvent.getThrowable().getMessage());
            return;
        }
        this.isLoading = false;
        this.menus = ((Menus) returnDiningMenuEvent.getPayload()).getMenus();
        if (this.facilityName == null) {
            this.facilityName = ((Menus) returnDiningMenuEvent.getPayload()).getFacilityName();
        }
        if (this.menus.isEmpty()) {
            setErrorMessage(LoadingViewError.NO_MENUS);
            return;
        }
        this.pagerAdapter.clear();
        for (Menu menu : this.menus) {
            if (menu.getMenuType() != null) {
                this.pagerAdapter.add(MenuListFragment.newInstance(menu, menu.getMenuType()), menu.getMenuType());
            } else {
                setErrorMessage(LoadingViewError.NO_MENUS);
            }
        }
        this.tabLayout.removeAllTabs();
        this.pagerAdapter.notifyDataSetChanged();
        this.tabLayout.setupWithViewPager(this.viewPager);
        b.A(this.tabLayout);
        if (this.pagerAdapter.getCount() <= 1) {
            this.tabLayout.setVisibility(8);
        } else {
            this.tabLayout.setVisibility(0);
        }
        sendTrackStateEvent(this.tabLayout.getSelectedTabPosition());
        this.loadingView.setVisibility(8);
    }

    @Subscribe
    public void onReachabilityStatusUpdated(v.c cVar) {
        boolean z = cVar != null && cVar.b();
        if (this.menus == null) {
            if (z) {
                this.menuManager.lookupMenusForFacility(this.facilityId, null);
            } else {
                setErrorMessage(LoadingViewError.NO_INTERNET);
                sendErrorTrackEvent(ERROR_INTERNET_DISCONNECTED);
            }
        }
    }

    public void onResume() {
        super.onResume();
        this.reachabilityMonitor.q();
    }

    public static Fragment newInstance(String str, String str2, Boolean bool) {
        Bundle bundle = new Bundle();
        bundle.putString(FACILITY_ID, str);
        bundle.putString(FACILITY_NAME, str2);
        bundle.putBoolean(SHOW_HEADER_FLAG, bool.booleanValue());
        MenuListFragmentLanding menuListFragmentLanding = new MenuListFragmentLanding();
        menuListFragmentLanding.setArguments(bundle);
        return menuListFragmentLanding;
    }

    private void setErrorMessage(LoadingViewError loadingViewError, View view) {
        if (view != null) {
            this.loadingView.findViewById(R.id.menu_loader).setVisibility(8);
            this.loadingView.findViewById(R.id.view_internet_problems).setVisibility(0);
            TextView textView = (TextView) view.findViewById(R.id.view_no_results_title);
            TextView textView2 = (TextView) view.findViewById(R.id.view_no_results_subtitle);
            int i = AnonymousClass2.$SwitchMap$com$disney$wdpro$opp$dine$menu_list$ui$fragments$MenuListFragmentLanding$LoadingViewError[loadingViewError.ordinal()];
            if (i == 1) {
                this.errorTitle = this.glueTextUtil.c(getResources().getString(R.string.cb_finder_list_internet_required));
                this.errorDetails = this.glueTextUtil.c(getResources().getString(R.string.cb_finder_list_please_check_connection));
            } else if (i == 2) {
                this.errorTitle = this.glueTextUtil.c(getResources().getString(R.string.cb_finder_menu_no_menus));
                this.errorDetails = "";
            } else if (i != 3) {
                this.errorTitle = "";
                this.errorDetails = "";
            } else {
                this.errorTitle = this.glueTextUtil.c(getResources().getString(R.string.cb_finder_menu_error_something_not_right));
                this.errorDetails = this.glueTextUtil.c(getResources().getString(R.string.cb_finder_menu_error_sorry_inconvenience));
            }
            textView.setText(this.errorTitle);
            textView2.setText(this.errorDetails);
        }
    }
}
