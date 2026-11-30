package ro;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.facilityui.k2;
import com.disney.wdpro.facilityui.m2;
import com.disney.wdpro.support.widget.SnowballHeader;
import com.google.android.material.appbar.AppBarLayout;

/* JADX INFO: loaded from: classes3.dex */
public final class f implements z9.a {
    public final AppBarLayout detailAppBarLayout;
    public final RecyclerView detailRecyclerView;
    public final SnowballHeader detailSnowballHeader;
    private final FrameLayout rootView;

    private f(FrameLayout frameLayout, AppBarLayout appBarLayout, RecyclerView recyclerView, SnowballHeader snowballHeader) {
        this.rootView = frameLayout;
        this.detailAppBarLayout = appBarLayout;
        this.detailRecyclerView = recyclerView;
        this.detailSnowballHeader = snowballHeader;
    }

    public static f a(View view) {
        RecyclerView recyclerViewA;
        SnowballHeader snowballHeaderA;
        int i = k2.detailAppBarLayout;
        AppBarLayout appBarLayoutA = z9.b.a(view, i);
        if (appBarLayoutA == null || (recyclerViewA = z9.b.a(view, (i = k2.detailRecyclerView))) == null || (snowballHeaderA = z9.b.a(view, (i = k2.detailSnowballHeader))) == null) {
            throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
        }
        return new f((FrameLayout) view, appBarLayoutA, recyclerViewA, snowballHeaderA);
    }

    public static f c(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(m2.fragment_facility_detail, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return a(viewInflate);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public FrameLayout getRoot() {
        return this.rootView;
    }
}
