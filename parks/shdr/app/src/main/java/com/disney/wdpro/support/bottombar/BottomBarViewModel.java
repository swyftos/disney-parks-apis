package com.disney.wdpro.support.bottombar;

import android.os.Bundle;
import androidx.core.os.BundleKt;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;
import com.disney.wdpro.analytics.AnalyticsHelper;
import com.disney.wdpro.commons.livedata.SingleLiveEvent;
import com.disney.wdpro.facilityui.fragments.FacilityTypeSelectorFragment;
import com.disney.wdpro.support.acp.ACPUtils;
import com.disney.wdpro.support.acp.model.GreyscaleModeSetting;
import com.disney.wdpro.support.badging.BadgeCounterViewModel;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes4.dex */
@Metadata(d1 = {"\u0000h\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0002\b\u0005\u0018\u0000 -2\u00020\u0001:\u0001-B!\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\u000e\u0010\u001a\u001a\u00020\u001b2\u0006\u0010\u001c\u001a\u00020\u0010J\u0016\u0010\u001a\u001a\u00020\u001b2\u0006\u0010\u001c\u001a\u00020\u00102\u0006\u0010\u001d\u001a\u00020\u0014J\f\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00140\u000bJ\u0006\u0010\u001e\u001a\u00020\u001bJ\u0006\u0010\u001f\u001a\u00020\u001bJ\u0006\u0010 \u001a\u00020!J\u000e\u0010\"\u001a\u00020\u001b2\u0006\u0010#\u001a\u00020!J\u0018\u0010$\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\r0\u000f0\u0013J\u0018\u0010%\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\r0\u000f0\u0013J\u0018\u0010&\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\r0\u000f0\u0013J\u0012\u0010\n\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\r0\f0\u000bJ\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00140\u0013J\u000e\u0010'\u001a\u00020\u00102\u0006\u0010(\u001a\u00020)J\u000e\u0010*\u001a\u00020\u001b2\u0006\u0010\u001c\u001a\u00020\u0010J\r\u0010+\u001a\u0004\u0018\u00010\u0014¢\u0006\u0002\u0010,R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\n\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\r0\f0\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R \u0010\u000e\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\r0\u000f0\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R \u0010\u0011\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\r0\u000f0\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00140\u0013X\u0082\u0004¢\u0006\u0002\n\u0000R \u0010\u0015\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\r0\u000f0\u0016X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0017\u001a\u00020\u0018X\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00140\u000bX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006."}, d2 = {"Lcom/disney/wdpro/support/bottombar/BottomBarViewModel;", "Landroidx/lifecycle/ViewModel;", "analyticsHelper", "Lcom/disney/wdpro/analytics/AnalyticsHelper;", "acpUtils", "Lcom/disney/wdpro/support/acp/ACPUtils;", "badgeCounterViewModel", "Lcom/disney/wdpro/support/badging/BadgeCounterViewModel;", "<init>", "(Lcom/disney/wdpro/analytics/AnalyticsHelper;Lcom/disney/wdpro/support/acp/ACPUtils;Lcom/disney/wdpro/support/badging/BadgeCounterViewModel;)V", FacilityTypeSelectorFragment.ITEMS_ARGS, "Landroidx/lifecycle/MutableLiveData;", "", "Lcom/disney/wdpro/support/bottombar/BottomTabBarItem;", "selectedTabBarItem", "Lkotlin/Pair;", "", "reselectedTabBarItem", "badgeInBottomBar", "Landroidx/lifecycle/LiveData;", "", "navigateTo", "Lcom/disney/wdpro/commons/livedata/SingleLiveEvent;", "updatingTabs", "Ljava/util/concurrent/atomic/AtomicBoolean;", "showStated", "setSelectedTabPosition", "", "position", "navigate", "hide", "show", "saveState", "Landroid/os/Bundle;", "restoreState", "state", "tabBarItemSelected", "tabBarItemReSelected", "navigateToSelectedItem", "getMessages", "subscriber", "", "reselectedTab", "tabBarShowGrey", "()Ljava/lang/Boolean;", "Companion", "disney-support-lib_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class BottomBarViewModel extends ViewModel {
    private static final String BOTTOM_BAR_LINK_CATEGORY_VALUE = "GlobalNav";
    private static final String LINK_CATEGORY = "link.category";
    private static final String STATE_POSITION = "position";
    public static final int TAB_DEFAULT = 0;
    private final ACPUtils acpUtils;
    private final AnalyticsHelper analyticsHelper;
    private final BadgeCounterViewModel badgeCounterViewModel;
    private final LiveData badgeInBottomBar;
    private final MutableLiveData items;
    private final SingleLiveEvent<Pair> navigateTo;
    private final MutableLiveData reselectedTabBarItem;
    private final MutableLiveData selectedTabBarItem;
    private final MutableLiveData showStated;
    private AtomicBoolean updatingTabs;

    @Inject
    public BottomBarViewModel(AnalyticsHelper analyticsHelper, ACPUtils acpUtils, BadgeCounterViewModel badgeCounterViewModel) {
        Intrinsics.checkNotNullParameter(analyticsHelper, "analyticsHelper");
        Intrinsics.checkNotNullParameter(acpUtils, "acpUtils");
        Intrinsics.checkNotNullParameter(badgeCounterViewModel, "badgeCounterViewModel");
        this.analyticsHelper = analyticsHelper;
        this.acpUtils = acpUtils;
        this.badgeCounterViewModel = badgeCounterViewModel;
        this.items = new MutableLiveData();
        this.selectedTabBarItem = new MutableLiveData();
        this.reselectedTabBarItem = new MutableLiveData();
        this.badgeInBottomBar = badgeCounterViewModel.getBadgeInBottomBar();
        this.navigateTo = new SingleLiveEvent<>();
        this.updatingTabs = new AtomicBoolean(false);
        this.showStated = new MutableLiveData();
    }

    /* JADX INFO: renamed from: badgeInBottomBar, reason: from getter */
    public final LiveData getBadgeInBottomBar() {
        return this.badgeInBottomBar;
    }

    public final int getMessages(String subscriber) {
        Intrinsics.checkNotNullParameter(subscriber, "subscriber");
        return this.badgeCounterViewModel.getMessages(subscriber);
    }

    public final void hide() {
        this.showStated.setValue(Boolean.FALSE);
    }

    /* JADX INFO: renamed from: items, reason: from getter */
    public final MutableLiveData getItems() {
        return this.items;
    }

    public final LiveData navigateToSelectedItem() {
        return this.navigateTo;
    }

    public final void reselectedTab(int position) {
        List list = (List) this.items.getValue();
        if (list == null) {
            return;
        }
        this.reselectedTabBarItem.setValue(new Pair(Integer.valueOf(position), list.get(position)));
    }

    public final void restoreState(Bundle state) {
        Intrinsics.checkNotNullParameter(state, "state");
        setSelectedTabPosition(state.getInt("position"), false);
    }

    public final Bundle saveState() {
        Pair pair = (Pair) this.selectedTabBarItem.getValue();
        return BundleKt.bundleOf(TuplesKt.to("position", Integer.valueOf(pair != null ? ((Number) pair.getFirst()).intValue() : 0)));
    }

    public final void setSelectedTabPosition(int position) {
        setSelectedTabPosition(position, true);
    }

    public final void setSelectedTabPosition(int position, boolean navigate) {
        Pair pair;
        List list = (List) this.items.getValue();
        if (list == null || this.updatingTabs.getAndSet(true) || list.isEmpty()) {
            return;
        }
        if (!((BottomTabBarItem) list.get(position)).getIsSelectable() || ((pair = (Pair) this.selectedTabBarItem.getValue()) != null && position == ((Number) pair.getFirst()).intValue())) {
            MutableLiveData mutableLiveData = this.selectedTabBarItem;
            mutableLiveData.setValue(mutableLiveData.getValue());
        } else {
            this.selectedTabBarItem.setValue(new Pair(Integer.valueOf(position), list.get(position)));
        }
        if (navigate) {
            this.navigateTo.setValue(new Pair(Integer.valueOf(position), list.get(position)));
        }
        this.updatingTabs.set(false);
    }

    public final void show() {
        this.showStated.setValue(Boolean.TRUE);
    }

    /* JADX INFO: renamed from: showStated, reason: from getter */
    public final MutableLiveData getShowStated() {
        return this.showStated;
    }

    public final LiveData tabBarItemReSelected() {
        return this.reselectedTabBarItem;
    }

    public final LiveData tabBarItemSelected() {
        return this.selectedTabBarItem;
    }

    public final Boolean tabBarShowGrey() {
        GreyscaleModeSetting greyscaleModeSetting = this.acpUtils.getGreyscaleModeSetting();
        if (greyscaleModeSetting != null) {
            return Boolean.valueOf(greyscaleModeSetting.globalShowGrey());
        }
        return null;
    }
}
