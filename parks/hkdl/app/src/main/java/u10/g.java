package u10;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.constraintlayout.motion.widget.MotionLayout;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.support.dashboard.HeroImageView;
import com.disney.wdpro.support.views.loading.LoadingView;
import com.disney.wdpro.support.widget.tabs.HyperionTabLayout;
import w00.k6;
import w00.m6;

/* JADX INFO: loaded from: hkdl-dex\classes8.dex */
public final class g implements s9.a {
    public final View backgroundView;
    public final HeroImageView headerImage;
    public final TextView headerSubtitle;
    public final TextView headerTitle;
    public final ConstraintLayout headerVw;
    public final LoadingView loadingVw;
    public final RecyclerView mainListRv;
    public final MotionLayout motionContainer;
    public final ConstraintLayout placeholderContainer;
    public final HeroImageView placeholderImage;
    public final TextView placeholderSubtitle;
    public final TextView placeholderTitle;
    private final MotionLayout rootView;
    public final HyperionTabLayout tabsVw;

    private g(MotionLayout motionLayout, View view, HeroImageView heroImageView, TextView textView, TextView textView2, ConstraintLayout constraintLayout, LoadingView loadingView, RecyclerView recyclerView, MotionLayout motionLayout2, ConstraintLayout constraintLayout2, HeroImageView heroImageView2, TextView textView3, TextView textView4, HyperionTabLayout hyperionTabLayout) {
        this.rootView = motionLayout;
        this.backgroundView = view;
        this.headerImage = heroImageView;
        this.headerSubtitle = textView;
        this.headerTitle = textView2;
        this.headerVw = constraintLayout;
        this.loadingVw = loadingView;
        this.mainListRv = recyclerView;
        this.motionContainer = motionLayout2;
        this.placeholderContainer = constraintLayout2;
        this.placeholderImage = heroImageView2;
        this.placeholderSubtitle = textView3;
        this.placeholderTitle = textView4;
        this.tabsVw = hyperionTabLayout;
    }

    public static g a(View view) {
        HeroImageView heroImageViewA;
        ConstraintLayout constraintLayoutA;
        LoadingView loadingViewA;
        RecyclerView recyclerViewA;
        HeroImageView heroImageViewA2;
        HyperionTabLayout hyperionTabLayoutA;
        int i = k6.backgroundView;
        View viewA = s9.b.a(view, i);
        if (viewA != null && (heroImageViewA = s9.b.a(view, (i = k6.header_image))) != null) {
            i = k6.headerSubtitle;
            TextView textView = (TextView) s9.b.a(view, i);
            if (textView != null) {
                i = k6.headerTitle;
                TextView textView2 = (TextView) s9.b.a(view, i);
                if (textView2 != null && (constraintLayoutA = s9.b.a(view, (i = k6.header_vw))) != null && (loadingViewA = s9.b.a(view, (i = k6.loading_vw))) != null && (recyclerViewA = s9.b.a(view, (i = k6.main_list_rv))) != null) {
                    MotionLayout motionLayout = (MotionLayout) view;
                    i = k6.placeholder_container;
                    ConstraintLayout constraintLayoutA2 = s9.b.a(view, i);
                    if (constraintLayoutA2 != null && (heroImageViewA2 = s9.b.a(view, (i = k6.placeholderImage))) != null) {
                        i = k6.placeholderSubtitle;
                        TextView textView3 = (TextView) s9.b.a(view, i);
                        if (textView3 != null) {
                            i = k6.placeholderTitle;
                            TextView textView4 = (TextView) s9.b.a(view, i);
                            if (textView4 != null && (hyperionTabLayoutA = s9.b.a(view, (i = k6.tabs_vw))) != null) {
                                return new g(motionLayout, viewA, heroImageViewA, textView, textView2, constraintLayoutA, loadingViewA, recyclerViewA, motionLayout, constraintLayoutA2, heroImageViewA2, textView3, textView4, hyperionTabLayoutA);
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static g c(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(m6.fragment_checklist, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return a(viewInflate);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public MotionLayout getRoot() {
        return this.rootView;
    }
}
