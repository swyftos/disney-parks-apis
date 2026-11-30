package s30;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.widget.NestedScrollView;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewpager2.widget.ViewPager2;
import com.disney.wdpro.park.w6;
import com.disney.wdpro.park.y6;
import com.disney.wdpro.support.dashboard.HeroImageView;
import com.disney.wdpro.support.views.loading.LoadingView;
import com.disney.wdpro.support.widget.tabs.HyperionTabLayout;
import com.google.android.material.appbar.AppBarLayout;

/* JADX INFO: loaded from: dlr-dex\classes21.dex */
public final class l implements z9.a {
    public final AppBarLayout appBarLayout;
    public final ConstraintLayout errorPage;
    public final TextView errorPageIcon;
    public final TextView errorPageSubtitle;
    public final TextView errorPageTitle;
    public final HeroImageView headerVw;
    public final LoadingView loadingVw;
    public final RecyclerView moduleListvw;
    private final NestedScrollView rootView;
    public final ViewPager2 tabContentPagerVw;
    public final HyperionTabLayout tabsVw;

    private l(NestedScrollView nestedScrollView, AppBarLayout appBarLayout, ConstraintLayout constraintLayout, TextView textView, TextView textView2, TextView textView3, HeroImageView heroImageView, LoadingView loadingView, RecyclerView recyclerView, ViewPager2 viewPager2, HyperionTabLayout hyperionTabLayout) {
        this.rootView = nestedScrollView;
        this.appBarLayout = appBarLayout;
        this.errorPage = constraintLayout;
        this.errorPageIcon = textView;
        this.errorPageSubtitle = textView2;
        this.errorPageTitle = textView3;
        this.headerVw = heroImageView;
        this.loadingVw = loadingView;
        this.moduleListvw = recyclerView;
        this.tabContentPagerVw = viewPager2;
        this.tabsVw = hyperionTabLayout;
    }

    public static l a(View view) {
        ConstraintLayout constraintLayoutA;
        HeroImageView heroImageViewA;
        LoadingView loadingViewA;
        RecyclerView recyclerViewA;
        ViewPager2 viewPager2A;
        HyperionTabLayout hyperionTabLayoutA;
        int i = w6.appBarLayout;
        AppBarLayout appBarLayoutA = z9.b.a(view, i);
        if (appBarLayoutA != null && (constraintLayoutA = z9.b.a(view, (i = w6.error_page))) != null) {
            i = w6.error_page_icon;
            TextView textView = (TextView) z9.b.a(view, i);
            if (textView != null) {
                i = w6.error_page_subtitle;
                TextView textView2 = (TextView) z9.b.a(view, i);
                if (textView2 != null) {
                    i = w6.error_page_title;
                    TextView textView3 = (TextView) z9.b.a(view, i);
                    if (textView3 != null && (heroImageViewA = z9.b.a(view, (i = w6.header_vw))) != null && (loadingViewA = z9.b.a(view, (i = w6.loading_vw))) != null && (recyclerViewA = z9.b.a(view, (i = w6.module_listvw))) != null && (viewPager2A = z9.b.a(view, (i = w6.tab_content_pager_vw))) != null && (hyperionTabLayoutA = z9.b.a(view, (i = w6.tabs_vw))) != null) {
                        return new l((NestedScrollView) view, appBarLayoutA, constraintLayoutA, textView, textView2, textView3, heroImageViewA, loadingViewA, recyclerViewA, viewPager2A, hyperionTabLayoutA);
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static l c(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(y6.fragment_hub_campaign, viewGroup, false);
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
