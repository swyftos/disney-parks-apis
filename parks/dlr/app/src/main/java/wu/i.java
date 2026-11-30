package wu;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.core.widget.NestedScrollView;
import androidx.viewpager2.widget.ViewPager2;
import com.google.android.material.tabs.TabLayout;

/* JADX INFO: loaded from: dlr-dex\classes31.dex */
public final class i implements z9.a {
    public final TabLayout guestMediaTabs;
    public final ViewPager2 guestMediaViewPager;
    public final FrameLayout guestSelectorFragment;
    private final NestedScrollView rootView;
    public final FrameLayout tabContainerLayout;
    public final View tabShadowTopView;
    public final View tabShadowView;

    private i(NestedScrollView nestedScrollView, TabLayout tabLayout, ViewPager2 viewPager2, FrameLayout frameLayout, FrameLayout frameLayout2, View view, View view2) {
        this.rootView = nestedScrollView;
        this.guestMediaTabs = tabLayout;
        this.guestMediaViewPager = viewPager2;
        this.guestSelectorFragment = frameLayout;
        this.tabContainerLayout = frameLayout2;
        this.tabShadowTopView = view;
        this.tabShadowView = view2;
    }

    public static i a(View view) {
        ViewPager2 viewPager2A;
        View viewA;
        View viewA2;
        int i = gu.l.guestMediaTabs;
        TabLayout tabLayoutA = z9.b.a(view, i);
        if (tabLayoutA != null && (viewPager2A = z9.b.a(view, (i = gu.l.guestMediaViewPager))) != null) {
            i = gu.l.guestSelectorFragment;
            FrameLayout frameLayout = (FrameLayout) z9.b.a(view, i);
            if (frameLayout != null) {
                i = gu.l.tabContainerLayout;
                FrameLayout frameLayout2 = (FrameLayout) z9.b.a(view, i);
                if (frameLayout2 != null && (viewA = z9.b.a(view, (i = gu.l.tabShadowTopView))) != null && (viewA2 = z9.b.a(view, (i = gu.l.tabShadowView))) != null) {
                    return new i((NestedScrollView) view, tabLayoutA, viewPager2A, frameLayout, frameLayout2, viewA, viewA2);
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static i c(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(gu.n.hawkeye_fragment_manage_screen, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return a(viewInflate);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public NestedScrollView getRoot() {
        return this.rootView;
    }
}
