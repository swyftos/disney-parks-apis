package com.disney.cruise.disneycruise.fragments;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import androidx.viewpager.widget.ViewPager;
import com.disney.cruise.disneycruise.DclApplication;
import com.disney.cruise.disneycruise.R$id;
import com.disney.cruise.disneycruise.R$layout;
import com.disney.cruise.disneycruise.R$string;
import com.disney.cruise.disneycruise.adapters.CategoryAdapter;
import com.disney.cruise.disneycruise.analytics.FinderAnalytics;
import com.disney.cruise.disneycruise.analytics.FinderMetricsAnalytics;
import com.disney.cruise.disneycruise.model.FinderListItemInfo;
import com.disney.cruise.disneycruise.model.TabInfo;
import com.go.disney.disneycruise.onboard.di.DclOnBoardCommonsComponent;
import com.google.android.material.tabs.TabLayout;
import com.newrelic.agent.android.api.v2.TraceFieldInterface;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.tracing.Trace;
import com.newrelic.agent.android.tracing.TraceMachine;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
@Instrumented
public class FinderDetailsTabsFragment extends Fragment implements TraceFieldInterface {
    private static final String TAG = "FinderDetailsTabsFragment";
    public Trace _nr_trace;
    private FinderAnalytics finderAnalytics;
    private FinderListItemInfo finderListItemInfo;
    private FinderMetricsAnalytics finderMetricsAnalytics;
    private String source;
    private TabLayout tabLayout;

    protected void onStart() {
        super.onStart();
    }

    protected void onStop() {
        super.onStop();
    }

    public static FinderDetailsTabsFragment newInstance(FinderListItemInfo finderListItemInfo, String source) {
        Bundle bundle = new Bundle();
        bundle.putSerializable("finderListItemInfo", finderListItemInfo);
        bundle.putString("source", source);
        FinderDetailsTabsFragment finderDetailsTabsFragment = new FinderDetailsTabsFragment();
        finderDetailsTabsFragment.setArguments(bundle);
        return finderDetailsTabsFragment;
    }

    public void onCreate(Bundle savedInstanceState) {
        TraceMachine.startTracing("FinderDetailsTabsFragment");
        try {
            TraceMachine.enterMethod(this._nr_trace, "FinderDetailsTabsFragment#onCreate", (ArrayList) null);
        } catch (NoSuchFieldError unused) {
            TraceMachine.enterMethod((Trace) null, "FinderDetailsTabsFragment#onCreate", (ArrayList) null);
        }
        super.onCreate(savedInstanceState);
        DclOnBoardCommonsComponent dclOnBoardCommonsComponent = ((DclApplication) getActivity().getApplication()).getDclOnBoardCommonsComponent();
        this.finderAnalytics = new FinderAnalytics(dclOnBoardCommonsComponent.provideDclOnBoardAnalyticsHelper());
        this.finderMetricsAnalytics = new FinderMetricsAnalytics(dclOnBoardCommonsComponent.provideOnBoardMetricsAnalyticsHelper());
        this.finderListItemInfo = (FinderListItemInfo) getArguments().getSerializable("finderListItemInfo");
        this.source = getArguments().getString("source", "");
        TraceMachine.exitMethod();
    }

    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        try {
            TraceMachine.enterMethod(this._nr_trace, "FinderDetailsTabsFragment#onCreateView", (ArrayList) null);
        } catch (NoSuchFieldError unused) {
            TraceMachine.enterMethod((Trace) null, "FinderDetailsTabsFragment#onCreateView", (ArrayList) null);
        }
        View viewInflate = inflater.inflate(R$layout.fragment_finder_details_tabs, container, false);
        TraceMachine.exitMethod();
        return viewInflate;
    }

    public void onViewCreated(View view, Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);
        ViewPager viewPagerFindViewById = view.findViewById(R$id.viewpager);
        viewPagerFindViewById.setAdapter(new CategoryAdapter(getChildFragmentManager(), setFinderDetailsTabs()));
        viewPagerFindViewById.addOnPageChangeListener(new ViewPager.OnPageChangeListener() { // from class: com.disney.cruise.disneycruise.fragments.FinderDetailsTabsFragment.1
            public void onPageScrollStateChanged(int state) {
            }

            public void onPageScrolled(int position, float positionOffset, int positionOffsetPixels) {
            }

            public void onPageSelected(int position) {
                FinderDetailsTabsFragment.this.trackOnPageSelected(position);
            }
        });
        TabLayout tabLayoutFindViewById = view.findViewById(R$id.sliding_tabs);
        this.tabLayout = tabLayoutFindViewById;
        tabLayoutFindViewById.setupWithViewPager(viewPagerFindViewById);
        setAccessibilityTabContent(this.tabLayout);
        trackOnPageSelected(0);
    }

    private List<TabInfo> setFinderDetailsTabs() {
        ArrayList arrayList = new ArrayList(2);
        arrayList.add(createNewTab(FinderDetailsOverviewFragment.newInstance(this.finderListItemInfo, "Overview", this.source), getString(R$string.finder_details_overview_tab_title)));
        arrayList.add(createNewTab(FinderDetailsScheduleFragment.newInstance(this.finderListItemInfo), getString(R$string.finder_details_schedule_tab_title)));
        return arrayList;
    }

    private TabInfo createNewTab(Fragment fragment, String tabName) {
        return new TabInfo(fragment, tabName);
    }

    private void setAccessibilityTabContent(TabLayout tabLayout) {
        int tabCount = tabLayout.getTabCount();
        int i = 0;
        while (i < tabCount) {
            TabLayout.Tab tabAt = tabLayout.getTabAt(i);
            i++;
            tabAt.setContentDescription(getString(R$string.accessibility_tabs_content_description, new Object[]{tabAt.getText(), Integer.valueOf(i), Integer.valueOf(tabCount)}));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void trackOnPageSelected(int position) {
        this.finderAnalytics.trackFinderDetailsTabState(this.finderListItemInfo, this.tabLayout.getTabAt(position).getText().toString());
        this.finderMetricsAnalytics.trackFinderDetailsTabState(TAG, this.finderListItemInfo, this.tabLayout.getTabAt(position).getText().toString());
    }
}
