package wu;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.viewpager2.widget.ViewPager2;
import com.google.android.material.tabs.TabLayout;

/* JADX INFO: loaded from: dlr-dex\classes31.dex */
public final class f implements z9.a {
    public final ViewPager2 guestListPager;
    public final TabLayout guestTabs;
    private final ConstraintLayout rootView;

    private f(ConstraintLayout constraintLayout, ViewPager2 viewPager2, TabLayout tabLayout) {
        this.rootView = constraintLayout;
        this.guestListPager = viewPager2;
        this.guestTabs = tabLayout;
    }

    public static f a(View view) {
        TabLayout tabLayoutA;
        int i = gu.l.guestListPager;
        ViewPager2 viewPager2A = z9.b.a(view, i);
        if (viewPager2A == null || (tabLayoutA = z9.b.a(view, (i = gu.l.guestTabs))) == null) {
            throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
        }
        return new f((ConstraintLayout) view, viewPager2A, tabLayoutA);
    }

    public static f c(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(gu.n.hawkeye_fragment_manage_guest_selector, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return a(viewInflate);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public ConstraintLayout getRoot() {
        return this.rootView;
    }
}
