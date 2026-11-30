package com.disney.wdpro.tangram_ui.site_map.helpter;

import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.recyclerview.widget.LinearLayoutManager;
import com.disney.wdpro.park.fragments.MyFavoriteFragment;
import com.disney.wdpro.tangram.config.model.BaseData;
import com.disney.wdpro.tangram.config.model.RouteData;
import com.disney.wdpro.tangram.config.model.SegmentBean;
import com.disney.wdpro.tangram.support.TrackEventsSupport;
import com.disney.wdpro.tangram_ui.R;
import com.google.android.material.tabs.TabLayout;
import com.sensorsdata.analytics.android.autotrack.aop.SensorsDataAutoTrackHelper;
import com.sensorsdata.analytics.android.sdk.SensorsDataInstrumented;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.IntRange;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes4.dex */
@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\n\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J&\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u0010J\u001e\u0010\u0011\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u0012\u001a\u00020\u0013J\u0016\u0010\u0014\u001a\u00020\n2\u000e\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005J\u0010\u0010\u0015\u001a\u00020\u00132\u0006\u0010\u0016\u001a\u00020\u0013H\u0002J\u0010\u0010\u0017\u001a\u00020\u00132\u0006\u0010\u0018\u001a\u00020\u0013H\u0002J\u0016\u0010\u0019\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u001a\u001a\u00020\u0013J\u0018\u0010\u001b\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\u001a\u001a\u00020\u0013H\u0002J\u001a\u0010\u001c\u001a\u00020\n2\b\u0010\u001d\u001a\u0004\u0018\u00010\u001e2\u0006\u0010\u001f\u001a\u00020 H\u0002R\u0016\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0007\u001a\u0004\u0018\u00010\bX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006!"}, d2 = {"Lcom/disney/wdpro/tangram_ui/site_map/helpter/SiteMapPageHelper;", "", "<init>", "()V", "sectionList", "", "Lcom/disney/wdpro/tangram/config/model/BaseData;", "segmentBean", "Lcom/disney/wdpro/tangram/config/model/SegmentBean;", "initTabLayout", "", "tabLayout", "Lcom/google/android/material/tabs/TabLayout;", "linearLayoutManager", "Landroidx/recyclerview/widget/LinearLayoutManager;", "trackEventsSupport", "Lcom/disney/wdpro/tangram/support/TrackEventsSupport;", "associateScrollRecyclerViewWithTab", "dy", "", "setSectionListData", "getSectionPositionByTab", "tabPosition", "getTabPositionBySection", "sectionPosition", "setSectionPositionByTab", MyFavoriteFragment.MY_FAVORITE_FRAGMENT_POSITION, "setTabScrollPosition", "changeTabStatus", "tab", "Lcom/google/android/material/tabs/TabLayout$Tab;", "selected", "", "tangram-ui_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class SiteMapPageHelper {
    public static final SiteMapPageHelper INSTANCE = new SiteMapPageHelper();
    private static List<? extends BaseData> sectionList;
    private static SegmentBean segmentBean;

    private SiteMapPageHelper() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void changeTabStatus(TabLayout.Tab tab, boolean selected) {
        View customView;
        View customView2;
        ImageView imageView = null;
        TextView textView = (tab == null || (customView2 = tab.getCustomView()) == null) ? null : (TextView) customView2.findViewById(R.id.tab_bar_text_view);
        if (tab != null && (customView = tab.getCustomView()) != null) {
            imageView = (ImageView) customView.findViewById(R.id.tab_bar_indicator);
        }
        if (selected) {
            if (textView != null) {
                textView.setTextAppearance(com.disney.wdpro.support.R.style.TabLayoutTextSelect);
            }
            if (imageView != null) {
                imageView.setBackgroundResource(R.drawable.site_map_indicator_bg);
                return;
            }
            return;
        }
        if (textView != null) {
            textView.setTextAppearance(com.disney.wdpro.support.R.style.TabLayoutTextUnSelect);
        }
        if (imageView != null) {
            imageView.setBackgroundResource(0);
        }
    }

    private final int getSectionPositionByTab(int tabPosition) {
        List<BaseData> items;
        String strSubstring;
        SegmentBean segmentBean2 = segmentBean;
        if (segmentBean2 == null || (items = segmentBean2.getItems()) == null) {
            return -1;
        }
        RouteData router = items.get(tabPosition).getRouter();
        String path = router != null ? router.getPath() : null;
        List<? extends BaseData> list = sectionList;
        if (list == null) {
            return -1;
        }
        int size = list.size();
        for (int i = 0; i < size; i++) {
            if (path != null) {
                strSubstring = path.substring(StringsKt.indexOf$default((CharSequence) path, "#", 0, false, 6, (Object) null) + 1, path.length());
                Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
            } else {
                strSubstring = null;
            }
            if (Intrinsics.areEqual(strSubstring, list.get(i).getComponentName())) {
                return i;
            }
        }
        return -1;
    }

    private final int getTabPositionBySection(int sectionPosition) {
        List<BaseData> items;
        String strSubstring;
        BaseData baseData;
        List<? extends BaseData> list = sectionList;
        String componentName = (list == null || (baseData = list.get(sectionPosition)) == null) ? null : baseData.getComponentName();
        SegmentBean segmentBean2 = segmentBean;
        if (segmentBean2 == null || (items = segmentBean2.getItems()) == null) {
            return -1;
        }
        int size = items.size();
        for (int i = 0; i < size; i++) {
            RouteData router = items.get(i).getRouter();
            String path = router != null ? router.getPath() : null;
            if (path != null) {
                strSubstring = path.substring(StringsKt.indexOf$default((CharSequence) path, "#", 0, false, 6, (Object) null) + 1, path.length());
                Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
            } else {
                strSubstring = null;
            }
            if (Intrinsics.areEqual(strSubstring, componentName)) {
                return i;
            }
        }
        return -1;
    }

    private final void setTabScrollPosition(TabLayout tabLayout, int position) {
        tabLayout.setScrollPosition(position, 0.0f, true);
        int tabCount = tabLayout.getTabCount();
        for (int i = 0; i < tabCount; i++) {
            changeTabStatus(tabLayout.getTabAt(i), false);
        }
        changeTabStatus(tabLayout.getTabAt(position), true);
    }

    public final void associateScrollRecyclerViewWithTab(TabLayout tabLayout, LinearLayoutManager linearLayoutManager, int dy) {
        int tabPositionBySection;
        int tabPositionBySection2;
        Intrinsics.checkNotNullParameter(tabLayout, "tabLayout");
        Intrinsics.checkNotNullParameter(linearLayoutManager, "linearLayoutManager");
        int iFindFirstVisibleItemPosition = linearLayoutManager.findFirstVisibleItemPosition();
        int iFindFirstCompletelyVisibleItemPosition = linearLayoutManager.findFirstCompletelyVisibleItemPosition();
        if (dy >= 0) {
            if (dy <= 0 || (tabPositionBySection = getTabPositionBySection(iFindFirstVisibleItemPosition - 1)) == -1) {
                return;
            }
            setTabScrollPosition(tabLayout, tabPositionBySection);
            return;
        }
        int i = iFindFirstCompletelyVisibleItemPosition - 1;
        if (iFindFirstCompletelyVisibleItemPosition == 0) {
            i = 0;
        }
        if (iFindFirstCompletelyVisibleItemPosition < 0 || (tabPositionBySection2 = getTabPositionBySection(i)) == -1) {
            return;
        }
        setTabScrollPosition(tabLayout, tabPositionBySection2);
    }

    public final void initTabLayout(final TabLayout tabLayout, final SegmentBean segmentBean2, final LinearLayoutManager linearLayoutManager, final TrackEventsSupport trackEventsSupport) {
        IntRange indices;
        int first;
        int last;
        Intrinsics.checkNotNullParameter(tabLayout, "tabLayout");
        Intrinsics.checkNotNullParameter(segmentBean2, "segmentBean");
        Intrinsics.checkNotNullParameter(linearLayoutManager, "linearLayoutManager");
        Intrinsics.checkNotNullParameter(trackEventsSupport, "trackEventsSupport");
        tabLayout.setVisibility(0);
        tabLayout.removeAllTabs();
        segmentBean = segmentBean2;
        List<BaseData> items = segmentBean2.getItems();
        if (items != null && (indices = CollectionsKt.getIndices(items)) != null && (first = indices.getFirst()) <= (last = indices.getLast())) {
            while (true) {
                TabLayout.Tab tabNewTab = tabLayout.newTab();
                Intrinsics.checkNotNullExpressionValue(tabNewTab, "newTab(...)");
                tabNewTab.setCustomView(R.layout.site_map_tab_layout);
                View customView = tabNewTab.getCustomView();
                TextView textView = customView != null ? (TextView) customView.findViewById(R.id.tab_bar_text_view) : null;
                List<BaseData> items2 = segmentBean2.getItems();
                if (items2 != null && textView != null) {
                    textView.setText(items2.get(first).getTitle());
                }
                if (first == 0) {
                    INSTANCE.changeTabStatus(tabNewTab, true);
                } else {
                    INSTANCE.changeTabStatus(tabNewTab, false);
                }
                tabLayout.addTab(tabNewTab);
                if (first == last) {
                    break;
                } else {
                    first++;
                }
            }
        }
        tabLayout.clearOnTabSelectedListeners();
        tabLayout.addOnTabSelectedListener(new TabLayout.OnTabSelectedListener() { // from class: com.disney.wdpro.tangram_ui.site_map.helpter.SiteMapPageHelper$initTabLayout$1$2
            @Override // com.google.android.material.tabs.TabLayout.BaseOnTabSelectedListener
            public void onTabReselected(TabLayout.Tab tab) {
                onTabSelected(tab);
            }

            @Override // com.google.android.material.tabs.TabLayout.BaseOnTabSelectedListener
            @SensorsDataInstrumented
            public void onTabSelected(TabLayout.Tab tab) {
                int tabCount = tabLayout.getTabCount();
                for (int i = 0; i < tabCount; i++) {
                    SiteMapPageHelper.INSTANCE.changeTabStatus(tabLayout.getTabAt(i), false);
                }
                SiteMapPageHelper siteMapPageHelper = SiteMapPageHelper.INSTANCE;
                siteMapPageHelper.changeTabStatus(tab, true);
                if (tab != null) {
                    int position = tab.getPosition();
                    SegmentBean segmentBean3 = segmentBean2;
                    LinearLayoutManager linearLayoutManager2 = linearLayoutManager;
                    TrackEventsSupport trackEventsSupport2 = trackEventsSupport;
                    List<BaseData> items3 = segmentBean3.getItems();
                    if (items3 != null) {
                        trackEventsSupport2.onTracking(tab.view, items3.get(position), TrackEventsSupport.TrackType.ACTION);
                    }
                    siteMapPageHelper.setSectionPositionByTab(linearLayoutManager2, position);
                }
                SensorsDataAutoTrackHelper.trackTabLayoutSelected(this, tab);
            }

            @Override // com.google.android.material.tabs.TabLayout.BaseOnTabSelectedListener
            public void onTabUnselected(TabLayout.Tab tab) {
            }
        });
    }

    public final void setSectionListData(List<? extends BaseData> sectionList2) {
        sectionList = sectionList2;
    }

    public final void setSectionPositionByTab(LinearLayoutManager linearLayoutManager, int position) {
        Intrinsics.checkNotNullParameter(linearLayoutManager, "linearLayoutManager");
        int sectionPositionByTab = getSectionPositionByTab(position);
        if (sectionPositionByTab != -1) {
            linearLayoutManager.scrollToPositionWithOffset(sectionPositionByTab + 1, 0);
        }
    }
}
