package com.disney.wdpro.support.bottombar;

import android.os.Bundle;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;
import com.disney.wdpro.analytics.AnalyticsHelper;
import com.disney.wdpro.commons.Mockable;
import com.disney.wdpro.commons.livedata.SingleLiveEvent;
import com.disney.wdpro.support.badging.BadgeCounterViewModel;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.Maps;
import java.util.List;
import java.util.Map;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: BottomBarViewModel.kt */
/* JADX INFO: loaded from: aulani-dex\classes5.dex */
@Mockable
@Metadata(d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0017\u0018\u0000 #2\u00020\u0001:\u0001#B%\b\u0007\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\b¢\u0006\u0002\u0010\tJ\u000e\u0010\n\u001a\b\u0012\u0004\u0012\u00020\f0\u000bH\u0016J\u0010\u0010\u0016\u001a\u00020\u00132\u0006\u0010\u0017\u001a\u00020\u0018H\u0016J\u0014\u0010\r\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u000f0\u000eH\u0016J\u001a\u0010\u0019\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0013\u0012\u0004\u0012\u00020\u00040\u00120\u0011H\u0016J\u0010\u0010\u001a\u001a\u00020\u001b2\u0006\u0010\u001c\u001a\u00020\u001dH\u0016J\b\u0010\u001e\u001a\u00020\u001dH\u0016J\u0010\u0010\u001f\u001a\u00020\u001b2\u0006\u0010 \u001a\u00020\u0013H\u0016J\u0018\u0010\u001f\u001a\u00020\u001b2\u0006\u0010 \u001a\u00020\u00132\u0006\u0010!\u001a\u00020\fH\u0016J\u001a\u0010\"\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0013\u0012\u0004\u0012\u00020\u00040\u00120\u000eH\u0016R\u000e\u0010\u0005\u001a\u00020\u0006X\u0092\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0092\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\n\u001a\b\u0012\u0004\u0012\u00020\f0\u000bX\u0092\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\r\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u000f0\u000eX\u0092\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003X\u0092\u0004¢\u0006\u0002\n\u0000R \u0010\u0010\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0013\u0012\u0004\u0012\u00020\u00040\u00120\u0011X\u0092\u0004¢\u0006\u0002\n\u0000R \u0010\u0014\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0013\u0012\u0004\u0012\u00020\u00040\u00120\u000eX\u0092\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0015\u001a\u00020\fX\u0092\u000e¢\u0006\u0002\n\u0000¨\u0006$"}, d2 = {"Lcom/disney/wdpro/support/bottombar/BottomBarViewModel;", "Landroidx/lifecycle/ViewModel;", "itms", "Lcom/google/common/collect/ImmutableList;", "Lcom/disney/wdpro/support/bottombar/BottomTabBarItem;", "analyticsHelper", "Lcom/disney/wdpro/analytics/AnalyticsHelper;", "badgeCounterViewModel", "Lcom/disney/wdpro/support/badging/BadgeCounterViewModel;", "(Lcom/google/common/collect/ImmutableList;Lcom/disney/wdpro/analytics/AnalyticsHelper;Lcom/disney/wdpro/support/badging/BadgeCounterViewModel;)V", "badgeInBottomBar", "Landroidx/lifecycle/LiveData;", "", "items", "Landroidx/lifecycle/MutableLiveData;", "", "navigateTo", "Lcom/disney/wdpro/commons/livedata/SingleLiveEvent;", "Lkotlin/Pair;", "", "selectedTabBarItem", "updatingTabs", "getMessages", "subscriber", "", "navigateToSelectedItem", "restoreState", "", "state", "Landroid/os/Bundle;", "saveState", "setSelectedTabPosition", BottomBarViewModel.STATE_POSITION, "navigate", "tabBarItemSelected", "Companion", "disney-support-lib_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public class BottomBarViewModel extends ViewModel {
    private static final String BOTTOM_BAR_LINK_CATEGORY_VALUE = "GlobalNav";
    private static final String LINK_CATEGORY = "link.category";
    private static final String STATE_POSITION = "position";
    public static final int TAB_ACTION_SHEET = 2;
    public static final int TAB_FINDER = 1;
    public static final int TAB_HOME = 0;
    public static final int TAB_MORE = 4;
    public static final int TAB_SEARCH = 3;
    private final AnalyticsHelper analyticsHelper;
    private final BadgeCounterViewModel badgeCounterViewModel;
    private final LiveData<Boolean> badgeInBottomBar;
    private final MutableLiveData<List<BottomTabBarItem>> items;
    private final ImmutableList<BottomTabBarItem> itms;
    private final SingleLiveEvent<Pair<Integer, BottomTabBarItem>> navigateTo;
    private final MutableLiveData<Pair<Integer, BottomTabBarItem>> selectedTabBarItem;
    private boolean updatingTabs;

    @Inject
    public BottomBarViewModel(ImmutableList<BottomTabBarItem> immutableList, AnalyticsHelper analyticsHelper, BadgeCounterViewModel badgeCounterViewModel) {
        Intrinsics.checkNotNullParameter(immutableList, "itms");
        Intrinsics.checkNotNullParameter(analyticsHelper, "analyticsHelper");
        Intrinsics.checkNotNullParameter(badgeCounterViewModel, "badgeCounterViewModel");
        this.itms = immutableList;
        this.analyticsHelper = analyticsHelper;
        this.badgeCounterViewModel = badgeCounterViewModel;
        MutableLiveData<List<BottomTabBarItem>> mutableLiveData = new MutableLiveData<>();
        this.items = mutableLiveData;
        this.selectedTabBarItem = new MutableLiveData<>();
        this.navigateTo = new SingleLiveEvent<>();
        mutableLiveData.setValue(immutableList);
        this.badgeInBottomBar = badgeCounterViewModel.getBadgeInBottomBar();
    }

    public void setSelectedTabPosition(int position) {
        setSelectedTabPosition(position, true);
    }

    public void setSelectedTabPosition(int position, boolean navigate) {
        Pair pair;
        if (this.updatingTabs) {
            return;
        }
        List list = (List) this.items.getValue();
        Integer numValueOf = list != null ? Integer.valueOf(list.size()) : null;
        Intrinsics.checkNotNull(numValueOf);
        if (numValueOf.intValue() > 0) {
            this.updatingTabs = true;
            if (((BottomTabBarItem) this.itms.get(position)).getIsSelectable() && ((pair = (Pair) this.selectedTabBarItem.getValue()) == null || position != ((Number) pair.getFirst()).intValue())) {
                this.selectedTabBarItem.setValue(new Pair(Integer.valueOf(position), this.itms.get(position)));
            } else {
                MutableLiveData<Pair<Integer, BottomTabBarItem>> mutableLiveData = this.selectedTabBarItem;
                mutableLiveData.setValue(mutableLiveData.getValue());
            }
            if (navigate) {
                this.navigateTo.setValue(new Pair(Integer.valueOf(position), this.itms.get(position)));
                this.analyticsHelper.trackAction(((BottomTabBarItem) this.itms.get(position)).getAnalyticsText(), new Map.Entry[]{Maps.immutableEntry("link.category", BOTTOM_BAR_LINK_CATEGORY_VALUE)});
            }
            this.updatingTabs = false;
        }
    }

    public Bundle saveState() {
        Bundle bundle = new Bundle();
        Pair pair = (Pair) this.selectedTabBarItem.getValue();
        bundle.putInt(STATE_POSITION, pair != null ? ((Number) pair.getFirst()).intValue() : 0);
        return bundle;
    }

    public void restoreState(Bundle state) {
        Intrinsics.checkNotNullParameter(state, "state");
        setSelectedTabPosition(state.getInt(STATE_POSITION), false);
    }

    public MutableLiveData<Pair<Integer, BottomTabBarItem>> tabBarItemSelected() {
        return this.selectedTabBarItem;
    }

    public SingleLiveEvent<Pair<Integer, BottomTabBarItem>> navigateToSelectedItem() {
        return this.navigateTo;
    }

    public MutableLiveData<List<BottomTabBarItem>> items() {
        return this.items;
    }

    public LiveData<Boolean> badgeInBottomBar() {
        return this.badgeInBottomBar;
    }

    public int getMessages(String subscriber) {
        Intrinsics.checkNotNullParameter(subscriber, "subscriber");
        return this.badgeCounterViewModel.getMessages(subscriber);
    }
}
