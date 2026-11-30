package com.disney.wdpro.tangram_ui.tabGroup;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.FrameLayout;
import androidx.viewpager2.widget.ViewPager2;
import com.disney.wdpro.tangram_ui.R;
import com.disney.wdpro.tangram_ui.notification.CustomizeMarqueeView;
import com.google.android.material.tabs.TabLayout;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes4.dex */
@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\u0018\u00002\u00020\u0001B'\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\b\u0010(\u001a\u00020)H\u0002R\u001a\u0010\n\u001a\u00020\u000bX\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000fR\u001a\u0010\u0010\u001a\u00020\u0011X\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0012\u0010\u0013\"\u0004\b\u0014\u0010\u0015R\u001a\u0010\u0016\u001a\u00020\u0017X\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0018\u0010\u0019\"\u0004\b\u001a\u0010\u001bR\u001a\u0010\u001c\u001a\u00020\u001dX\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b\u001e\u0010\u001f\"\u0004\b \u0010!R\u001a\u0010\"\u001a\u00020#X\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b$\u0010%\"\u0004\b&\u0010'¨\u0006*"}, d2 = {"Lcom/disney/wdpro/tangram_ui/tabGroup/TabGroupCellWrapperView;", "Landroid/widget/FrameLayout;", "context", "Landroid/content/Context;", "attrs", "Landroid/util/AttributeSet;", "defStyleAttr", "", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "tabGroupTabLayout", "Lcom/google/android/material/tabs/TabLayout;", "getTabGroupTabLayout", "()Lcom/google/android/material/tabs/TabLayout;", "setTabGroupTabLayout", "(Lcom/google/android/material/tabs/TabLayout;)V", "tabGroupViewPager2", "Landroidx/viewpager2/widget/ViewPager2;", "getTabGroupViewPager2", "()Landroidx/viewpager2/widget/ViewPager2;", "setTabGroupViewPager2", "(Landroidx/viewpager2/widget/ViewPager2;)V", "tabGroupViewDividerView", "Landroid/view/View;", "getTabGroupViewDividerView", "()Landroid/view/View;", "setTabGroupViewDividerView", "(Landroid/view/View;)V", "tabGroupMarqueeView", "Lcom/disney/wdpro/tangram_ui/notification/CustomizeMarqueeView;", "getTabGroupMarqueeView", "()Lcom/disney/wdpro/tangram_ui/notification/CustomizeMarqueeView;", "setTabGroupMarqueeView", "(Lcom/disney/wdpro/tangram_ui/notification/CustomizeMarqueeView;)V", "tabGroupCalendarView", "Lcom/disney/wdpro/tangram_ui/tabGroup/TabGroupCalendarView;", "getTabGroupCalendarView", "()Lcom/disney/wdpro/tangram_ui/tabGroup/TabGroupCalendarView;", "setTabGroupCalendarView", "(Lcom/disney/wdpro/tangram_ui/tabGroup/TabGroupCalendarView;)V", "init", "", "tangram-ui_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class TabGroupCellWrapperView extends FrameLayout {
    public TabGroupCalendarView tabGroupCalendarView;
    public CustomizeMarqueeView tabGroupMarqueeView;
    public TabLayout tabGroupTabLayout;
    public View tabGroupViewDividerView;
    public ViewPager2 tabGroupViewPager2;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public TabGroupCellWrapperView(Context context) {
        this(context, null, 0, 6, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public TabGroupCellWrapperView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TabGroupCellWrapperView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        init();
    }

    public /* synthetic */ TabGroupCellWrapperView(Context context, AttributeSet attributeSet, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i2 & 2) != 0 ? null : attributeSet, (i2 & 4) != 0 ? 0 : i);
    }

    private final void init() {
        View viewInflate = View.inflate(getContext(), R.layout.view_tab_group_wrapper, this);
        View viewFindViewById = viewInflate.findViewById(R.id.tabGroupTabLayout);
        Intrinsics.checkNotNull(viewFindViewById, "null cannot be cast to non-null type com.google.android.material.tabs.TabLayout");
        setTabGroupTabLayout((TabLayout) viewFindViewById);
        View viewFindViewById2 = viewInflate.findViewById(R.id.tabGroupViewPager2);
        Intrinsics.checkNotNull(viewFindViewById2, "null cannot be cast to non-null type androidx.viewpager2.widget.ViewPager2");
        setTabGroupViewPager2((ViewPager2) viewFindViewById2);
        View viewFindViewById3 = viewInflate.findViewById(R.id.tabGroupViewDividerView);
        Intrinsics.checkNotNull(viewFindViewById3, "null cannot be cast to non-null type android.view.View");
        setTabGroupViewDividerView(viewFindViewById3);
        View viewFindViewById4 = viewInflate.findViewById(R.id.tabGroupMarqueeView);
        Intrinsics.checkNotNull(viewFindViewById4, "null cannot be cast to non-null type com.disney.wdpro.tangram_ui.notification.CustomizeMarqueeView");
        setTabGroupMarqueeView((CustomizeMarqueeView) viewFindViewById4);
        View viewFindViewById5 = viewInflate.findViewById(R.id.tabGroupCalendarView);
        Intrinsics.checkNotNull(viewFindViewById5, "null cannot be cast to non-null type com.disney.wdpro.tangram_ui.tabGroup.TabGroupCalendarView");
        setTabGroupCalendarView((TabGroupCalendarView) viewFindViewById5);
    }

    public final TabGroupCalendarView getTabGroupCalendarView() {
        TabGroupCalendarView tabGroupCalendarView = this.tabGroupCalendarView;
        if (tabGroupCalendarView != null) {
            return tabGroupCalendarView;
        }
        Intrinsics.throwUninitializedPropertyAccessException("tabGroupCalendarView");
        return null;
    }

    public final CustomizeMarqueeView getTabGroupMarqueeView() {
        CustomizeMarqueeView customizeMarqueeView = this.tabGroupMarqueeView;
        if (customizeMarqueeView != null) {
            return customizeMarqueeView;
        }
        Intrinsics.throwUninitializedPropertyAccessException("tabGroupMarqueeView");
        return null;
    }

    public final TabLayout getTabGroupTabLayout() {
        TabLayout tabLayout = this.tabGroupTabLayout;
        if (tabLayout != null) {
            return tabLayout;
        }
        Intrinsics.throwUninitializedPropertyAccessException("tabGroupTabLayout");
        return null;
    }

    public final View getTabGroupViewDividerView() {
        View view = this.tabGroupViewDividerView;
        if (view != null) {
            return view;
        }
        Intrinsics.throwUninitializedPropertyAccessException("tabGroupViewDividerView");
        return null;
    }

    public final ViewPager2 getTabGroupViewPager2() {
        ViewPager2 viewPager2 = this.tabGroupViewPager2;
        if (viewPager2 != null) {
            return viewPager2;
        }
        Intrinsics.throwUninitializedPropertyAccessException("tabGroupViewPager2");
        return null;
    }

    public final void setTabGroupCalendarView(TabGroupCalendarView tabGroupCalendarView) {
        Intrinsics.checkNotNullParameter(tabGroupCalendarView, "<set-?>");
        this.tabGroupCalendarView = tabGroupCalendarView;
    }

    public final void setTabGroupMarqueeView(CustomizeMarqueeView customizeMarqueeView) {
        Intrinsics.checkNotNullParameter(customizeMarqueeView, "<set-?>");
        this.tabGroupMarqueeView = customizeMarqueeView;
    }

    public final void setTabGroupTabLayout(TabLayout tabLayout) {
        Intrinsics.checkNotNullParameter(tabLayout, "<set-?>");
        this.tabGroupTabLayout = tabLayout;
    }

    public final void setTabGroupViewDividerView(View view) {
        Intrinsics.checkNotNullParameter(view, "<set-?>");
        this.tabGroupViewDividerView = view;
    }

    public final void setTabGroupViewPager2(ViewPager2 viewPager2) {
        Intrinsics.checkNotNullParameter(viewPager2, "<set-?>");
        this.tabGroupViewPager2 = viewPager2;
    }
}
