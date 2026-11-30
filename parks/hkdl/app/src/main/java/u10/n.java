package u10;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.google.android.material.tabs.TabLayout;
import w00.k6;
import w00.m6;

/* JADX INFO: loaded from: hkdl-dex\classes8.dex */
public final class n implements s9.a {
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
        int i = k6.fragment_container;
        FrameLayout frameLayout = (FrameLayout) s9.b.a(view, i);
        if (frameLayout == null || (tabLayoutA = s9.b.a(view, (i = k6.tab_layout_linking_hub))) == null) {
            throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
        }
        return new n((ConstraintLayout) view, frameLayout, tabLayoutA);
    }

    public static n c(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(m6.fragment_linking_hub_tab, viewGroup, false);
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
