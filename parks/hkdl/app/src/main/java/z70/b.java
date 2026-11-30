package z70;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import com.google.android.material.tabs.TabLayout;
import j70.i;

/* JADX INFO: loaded from: hkdl-dex\classes9.dex */
public final class b implements s9.a {
    public final TabLayout bottomTabBar;
    private final LinearLayout rootView;

    private b(LinearLayout linearLayout, TabLayout tabLayout) {
        this.rootView = linearLayout;
        this.bottomTabBar = tabLayout;
    }

    public static b a(View view) {
        int i = j70.g.bottomTabBar;
        TabLayout tabLayoutA = s9.b.a(view, i);
        if (tabLayoutA != null) {
            return new b((LinearLayout) view, tabLayoutA);
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static b c(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(i.bottom_navigation_layout, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return a(viewInflate);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public LinearLayout getRoot() {
        return this.rootView;
    }
}
