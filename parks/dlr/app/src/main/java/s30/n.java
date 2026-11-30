package s30;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.disney.wdpro.park.w6;
import com.disney.wdpro.park.y6;
import com.google.android.material.tabs.TabLayout;

/* JADX INFO: loaded from: dlr-dex\classes21.dex */
public final class n implements z9.a {
    public final FrameLayout fragmentContainer;
    private final ConstraintLayout rootView;
    public final TabLayout tabLayoutLinkingHub;

    private n(ConstraintLayout constraintLayout, FrameLayout frameLayout, TabLayout tabLayout) {
        this.rootView = constraintLayout;
        this.fragmentContainer = frameLayout;
        this.tabLayoutLinkingHub = tabLayout;
    }

    public static n a(View view) {
        TabLayout tabLayoutA;
        int i = w6.fragment_container;
        FrameLayout frameLayout = (FrameLayout) z9.b.a(view, i);
        if (frameLayout == null || (tabLayoutA = z9.b.a(view, (i = w6.tab_layout_linking_hub))) == null) {
            throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
        }
        return new n((ConstraintLayout) view, frameLayout, tabLayoutA);
    }

    public static n c(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(y6.fragment_linking_hub_tab, viewGroup, false);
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
