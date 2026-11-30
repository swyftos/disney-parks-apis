package com.disney.wdpro.facilityui.activities;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import android.util.DisplayMetrics;
import android.util.Property;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.appcompat.widget.Toolbar;
import androidx.lifecycle.s0;
import androidx.lifecycle.u1;
import androidx.lifecycle.v1;
import androidx.viewpager.widget.ViewPager;
import au.q;
import au.v;
import bp.l;
import com.disney.wdpro.aligator.NavigationEntry;
import com.disney.wdpro.facility.model.CategoryListItem;
import com.disney.wdpro.facilityui.activities.ParkHoursActivity;
import com.disney.wdpro.facilityui.fragments.y0;
import com.disney.wdpro.facilityui.model.finderfilter.FilterState;
import com.disney.wdpro.support.activities.d;
import com.disney.wdpro.support.radial_spinner.VistaRadialLoader;
import com.google.android.material.appbar.AppBarLayout;
import com.google.android.material.tabs.TabLayout;
import ht.g;
import iu.p2;
import java.util.Collections;
import java.util.Iterator;
import javax.inject.Inject;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import ls.e2;
import ls.f2;
import ls.h2;
import ls.j2;
import ls.l2;
import ls.n2;
import ls.o2;
import ms.u;
import ot.f;
import ot.k;
import ot.t;
import qm.r;
import qt.g0;
import r80.h;
import r80.i;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
public class ParkHoursActivity extends d implements g.a {
    private Runnable displayViewPagerRunnable;

    @Inject
    y0 facilityConfig;
    private FilterState filterState;
    private ImageView filterToggleView;

    @Inject
    l glueTextUtil;
    private final Handler handler = new Handler();
    private boolean isFilterButtonVisible;
    private VistaRadialLoader loader;
    private View loaderContainer;
    private o70.d pagerAdapter;
    g0 parkHoursConfig;
    private p2 parkHoursViewModel;
    private int selectedTab;
    private ObjectAnimator slideDownButtonsAnimator;

    @Inject
    u1.c viewModelFactory;

    class a implements ViewPager.j {
        a() {
        }

        public void a(int i, float f, int i2) {
        }

        public void b(int i) {
        }

        public void c(int i) {
            ParkHoursActivity.this.selectedTab = i;
            ParkHoursActivity.this.B2();
            ParkHoursActivity.this.C2(i);
        }
    }

    class b extends AnimatorListenerAdapter {
        b() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
        }
    }

    static /* synthetic */ class c {
        static final /* synthetic */ int[] $SwitchMap$com$disney$wdpro$facilityui$manager$ParkHoursConfig$ParkHourTabType;

        static {
            int[] iArr = new int[g0.b.values().length];
            $SwitchMap$com$disney$wdpro$facilityui$manager$ParkHoursConfig$ParkHourTabType = iArr;
            try {
                iArr[g0.b.BLOCKOUT_TAB.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$com$disney$wdpro$facilityui$manager$ParkHoursConfig$ParkHourTabType[g0.b.PARK_HOURS_TAB.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                $SwitchMap$com$disney$wdpro$facilityui$manager$ParkHoursConfig$ParkHourTabType[g0.b.TODAY_TAB.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    private void A2(g0.b bVar) {
        ViewPager viewPagerFindViewById = findViewById(j2.viewPager);
        TabLayout tabLayout = (TabLayout) findViewById(j2.tabLayout);
        tabLayout.setVisibility(0);
        i2(this.pagerAdapter, tabLayout);
        viewPagerFindViewById.setAdapter(this.pagerAdapter);
        viewPagerFindViewById.c(new a());
        if (bVar == null) {
            bVar = g0.b.PARK_HOURS_TAB;
        }
        int iO2 = o2(bVar);
        viewPagerFindViewById.setCurrentItem(iO2);
        if (iO2 == 0) {
            C2(iO2);
        }
        tabLayout.setupWithViewPager(viewPagerFindViewById);
        v80.b.s(tabLayout);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void B2() {
        if (p2()) {
            this.filterToggleView.setVisibility(0);
            this.slideDownButtonsAnimator.reverse();
            this.isFilterButtonVisible = true;
        } else {
            this.slideDownButtonsAnimator.start();
            this.isFilterButtonVisible = false;
            this.filterToggleView.setVisibility(8);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public void C2(int i) {
        if (this.pagerAdapter.p(i) instanceof u) {
            u uVarP = this.pagerAdapter.p(i);
            this.analyticsHelper.d(uVarP.L1(), uVarP.getClass().getSimpleName(), this.analyticsHelper.o());
        }
    }

    public static /* synthetic */ Unit T1() {
        return null;
    }

    public static /* synthetic */ Unit U1() {
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private void i2(o70.d dVar, TabLayout tabLayout) {
        Iterator<g0.b> it = this.parkHoursConfig.e().iterator();
        while (it.hasNext()) {
            int i = c.$SwitchMap$com$disney$wdpro$facilityui$manager$ParkHoursConfig$ParkHourTabType[it.next().ordinal()];
            if (i == 1) {
                dVar.q(new f(), this.glueTextUtil.c(getString(n2.cb_annual_passholders_tab)));
            } else if (i == 2) {
                dVar.q(new k(), this.glueTextUtil.c(getString(n2.cb_park_hours_tab)));
            } else if (i == 3) {
                dVar.q(new t(), this.glueTextUtil.c(getString(n2.cb_today_tab)));
            }
        }
        if (this.pagerAdapter.c() <= 1) {
            tabLayout.setVisibility(8);
        } else {
            tabLayout.setVisibility(0);
        }
        y2(tabLayout);
    }

    public static Intent j2(Context context, g0.b bVar) {
        Intent intent = new Intent(context, (Class<?>) ParkHoursActivity.class);
        intent.putExtra("landPage", bVar);
        return intent;
    }

    private FilterState l2() {
        if (this.filterState == null) {
            CategoryListItem.Builder builder = new CategoryListItem.Builder();
            com.disney.wdpro.facilityui.model.finderfilter.b bVar = com.disney.wdpro.facilityui.model.finderfilter.b.TODAY;
            this.filterState = new FilterState(builder.id(bVar.getId()).name(bVar.getId()).build(), null, null, null, "ParkHours", true);
        }
        return this.filterState;
    }

    private ObjectAnimator n2() {
        ImageView imageView = this.filterToggleView;
        return ObjectAnimator.ofFloat(imageView, (Property<ImageView, Float>) View.TRANSLATION_Y, imageView.getY(), this.filterToggleView.getY() + 500.0f).setDuration(400L);
    }

    private int o2(g0.b bVar) {
        for (int i = 0; i < this.parkHoursConfig.e().size(); i++) {
            if (bVar == this.parkHoursConfig.e().get(i)) {
                return i;
            }
        }
        return 0;
    }

    private boolean p2() {
        return this.pagerAdapter.p(this.selectedTab) instanceof t;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ void q2(v vVar) {
        this.navigator.o(d.getFoundationNavigation(this, FinderDetailsActivity.S1(this, vVar)).build());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ void r2() {
        if (isFinishing() || isDestroyed()) {
            return;
        }
        this.loaderContainer.setVisibility(8);
        this.loader.stop();
        z2();
        A2(getIntent().getExtras() != null ? (g0.b) getIntent().getExtras().getSerializable("landPage") : null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ void s2(TabLayout tabLayout) {
        DisplayMetrics displayMetrics = new DisplayMetrics();
        getWindowManager().getDefaultDisplay().getMetrics(displayMetrics);
        int i = displayMetrics.widthPixels;
        tabLayout.measure(0, 0);
        if (i > tabLayout.getMeasuredWidth()) {
            tabLayout.setTabMode(1);
            tabLayout.setLayoutParams(new AppBarLayout.e(-1, -2));
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    private void setupToolbar() {
        Toolbar toolbarFindViewById = findViewById(j2.toolbar);
        toolbarFindViewById.setTitle("");
        TextView textView = (TextView) toolbarFindViewById.findViewById(j2.toolbar_title);
        textView.setText(this.glueTextUtil.c(getResources().getString(n2.cb_park_hours_and_calendar)));
        textView.setTextAppearance(o2.TWDCFont_Roman_H2_D_Bold_ExtraBold);
        textView.setTypeface(com.disney.wdpro.support.font.a.c(this), 1);
        setSupportActionBar(toolbarFindViewById);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void t2(View view) {
        x2();
    }

    private void u2() {
        this.parkHoursViewModel.W().observe(this, new s0() { // from class: ms.q
            public final void onChanged(Object obj) {
                this.a.v2((au.q) obj);
            }
        });
        this.parkHoursViewModel.X().observe(this, new s0() { // from class: ms.r
            public final void onChanged(Object obj) {
                this.a.q2((v) obj);
            }
        });
        this.parkHoursViewModel.Y().observe(this, new s0() { // from class: ms.s
            public final void onChanged(Object obj) {
                this.a.w2((NavigationEntry) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void v2(q qVar) {
        ImageView imageView = this.filterToggleView;
        if (imageView != null) {
            imageView.setImageResource(!qVar.a() ? h2.blue_filter : h2.white_filter);
        }
    }

    private void x2() {
        ht.k.INSTANCE.a(l2()).show(getSupportFragmentManager(), "FinderFiltersBottomSheetFragment");
    }

    private void y2(final TabLayout tabLayout) {
        tabLayout.post(new Runnable() { // from class: ms.p
            @Override // java.lang.Runnable
            public final void run() {
                this.a.s2(tabLayout);
            }
        });
    }

    private void z2() {
        this.filterToggleView.setVisibility(0);
        this.isFilterButtonVisible = true;
        ObjectAnimator objectAnimatorN2 = n2();
        this.slideDownButtonsAnimator = objectAnimatorN2;
        objectAnimatorN2.addListener(new b());
        this.filterToggleView.setOnClickListener(new View.OnClickListener() { // from class: ms.t
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.a.t2(view);
            }
        });
    }

    public void I0(Object obj) {
    }

    public void J() {
    }

    public void R0(Object obj) {
    }

    public void d0() {
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void finish() {
        super/*android.app.Activity*/.finish();
        overridePendingTransition(e2.slide_in_from_left, e2.slide_out_to_right);
    }

    @Override // ht.g.a
    public void g1(FilterState filterState) {
        if (filterState != null) {
            this.filterState = filterState;
        }
        this.parkHoursViewModel.R();
    }

    protected int getContentContainerId() {
        return j2.viewPager;
    }

    public int getLayoutResourceId() {
        return l2.activity_park_hours;
    }

    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        r80.g gVar = new r80.g("genie_loader.json", new i("", this.glueTextUtil.c(getResources().getString(n2.just_loading)), Integer.valueOf(f2.black)), h.LARGE, r80.f.STACKED, r80.d.LOTTIE, new Function0() { // from class: ms.m
            public final Object invoke() {
                return ParkHoursActivity.T1();
            }
        }, new Function0() { // from class: ms.n
            public final Object invoke() {
                return ParkHoursActivity.U1();
            }
        });
        r80.a aVar = new r80.a("ParkHoursScreen", getClass().getSimpleName(), r.c.SHIELD, r.b.FULL, Collections.EMPTY_MAP);
        this.parkHoursViewModel = (p2) v1.d(this, this.viewModelFactory).a(p2.class);
        this.parkHoursConfig = this.facilityConfig.g();
        setupToolbar();
        this.loaderContainer = findViewById(j2.park_hours_loader_container);
        VistaRadialLoader vistaRadialLoaderFindViewById = findViewById(j2.park_hours_activity_loader);
        this.loader = vistaRadialLoaderFindViewById;
        vistaRadialLoaderFindViewById.q(gVar, aVar);
        this.loader.B();
        this.filterToggleView = (ImageView) findViewById(j2.img_filter);
        this.pagerAdapter = new o70.d(getSupportFragmentManager());
        Runnable runnable = new Runnable() { // from class: ms.o
            @Override // java.lang.Runnable
            public final void run() {
                this.a.r2();
            }
        };
        this.displayViewPagerRunnable = runnable;
        this.handler.postDelayed(runnable, 600L);
        u2();
    }

    protected void onDestroy() {
        this.handler.removeCallbacks(this.displayViewPagerRunnable);
        super/*androidx.appcompat.app.d*/.onDestroy();
    }

    /* JADX WARN: Multi-variable type inference failed */
    protected void onNewIntent(Intent intent) {
        g0.b bVar;
        int iIndexOf;
        super/*com.disney.wdpro.commons.d*/.onNewIntent(intent);
        if (intent.getExtras() == null || !intent.hasExtra("landPage") || (bVar = (g0.b) intent.getExtras().getSerializable("landPage")) == null || (iIndexOf = this.parkHoursConfig.e().indexOf(bVar)) < 0 || iIndexOf >= this.parkHoursConfig.e().size()) {
            return;
        }
        findViewById(j2.viewPager).setCurrentItem(iIndexOf);
    }

    /* JADX WARN: Multi-variable type inference failed */
    protected void onRestoreInstanceState(Bundle bundle) {
        super/*android.app.Activity*/.onRestoreInstanceState(bundle);
        this.pagerAdapter.j(bundle, (ClassLoader) null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void onSaveInstanceState(Bundle bundle) {
        super/*com.disney.wdpro.commons.d*/.onSaveInstanceState(bundle);
        this.pagerAdapter.k();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void w2(NavigationEntry navigationEntry) {
        this.navigator.o(navigationEntry);
    }
}
