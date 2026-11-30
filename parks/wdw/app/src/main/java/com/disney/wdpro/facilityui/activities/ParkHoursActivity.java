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
import com.disney.wdpro.aligator.NavigationEntry;
import com.disney.wdpro.facility.model.CategoryListItem;
import com.disney.wdpro.facilityui.f2;
import com.disney.wdpro.facilityui.fragments.y0;
import com.disney.wdpro.facilityui.g2;
import com.disney.wdpro.facilityui.i2;
import com.disney.wdpro.facilityui.k2;
import com.disney.wdpro.facilityui.m2;
import com.disney.wdpro.facilityui.manager.n0;
import com.disney.wdpro.facilityui.model.finderfilter.FilterState;
import com.disney.wdpro.facilityui.o2;
import com.disney.wdpro.facilityui.viewmodels.p2;
import com.disney.wdpro.support.radial_spinner.VistaRadialLoader;
import com.google.android.material.appbar.AppBarLayout;
import com.google.android.material.tabs.TabLayout;
import java.util.Collections;
import java.util.Iterator;
import javax.inject.Inject;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: classes3.dex */
public class ParkHoursActivity extends com.disney.wdpro.support.activities.d implements com.disney.wdpro.facilityui.fragments.filters.g.a {
    private static final int DURATION = 400;
    private static final String FILTER_VIEW_TYPE_ANALYTICS = "ParkHours";
    public static final String LAND_PAGE = "landPage";
    private static final int LOAD_DURATION = 600;
    private static final float SLIDE_UP_DISTANCE = 500.0f;
    public static final String TIMES_GUIDE = "TimesGuide";
    public static final String TODAY_EVENT_DETAILS = "TodayEventDetails";
    private Runnable displayViewPagerRunnable;

    @Inject
    y0 facilityConfig;
    private FilterState filterState;
    private ImageView filterToggleView;

    @Inject
    com.disney.wdpro.commons.utils.l glueTextUtil;
    private final Handler handler = new Handler();
    private boolean isFilterButtonVisible;
    private VistaRadialLoader loader;
    private View loaderContainer;
    private com.disney.wdpro.support.adapter.d pagerAdapter;
    n0 parkHoursConfig;
    private p2 parkHoursViewModel;
    private int selectedTab;
    private ObjectAnimator slideDownButtonsAnimator;

    @Inject
    u1.c viewModelFactory;

    class a implements ViewPager.j {
        a() {
        }

        public void onPageScrollStateChanged(int i) {
        }

        public void onPageScrolled(int i, float f, int i2) {
        }

        public void onPageSelected(int i) {
            ParkHoursActivity.this.selectedTab = i;
            ParkHoursActivity.this.G1();
            ParkHoursActivity.this.H1(i);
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
            int[] iArr = new int[n0.b.values().length];
            $SwitchMap$com$disney$wdpro$facilityui$manager$ParkHoursConfig$ParkHourTabType = iArr;
            try {
                iArr[n0.b.BLOCKOUT_TAB.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$com$disney$wdpro$facilityui$manager$ParkHoursConfig$ParkHourTabType[n0.b.PARK_HOURS_TAB.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                $SwitchMap$com$disney$wdpro$facilityui$manager$ParkHoursConfig$ParkHourTabType[n0.b.TODAY_TAB.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void A1(gp.q qVar) {
        ImageView imageView = this.filterToggleView;
        if (imageView != null) {
            imageView.setImageResource(!qVar.b() ? i2.blue_filter : i2.white_filter);
        }
    }

    private void C1() {
        com.disney.wdpro.facilityui.fragments.filters.k.INSTANCE.a(r1()).show(getSupportFragmentManager(), com.disney.wdpro.facilityui.fragments.filters.k.TAG);
    }

    private void D1(final TabLayout tabLayout) {
        tabLayout.post(new Runnable() { // from class: com.disney.wdpro.facilityui.activities.p
            @Override // java.lang.Runnable
            public final void run() {
                this.a.x1(tabLayout);
            }
        });
    }

    private void E1() {
        this.filterToggleView.setVisibility(0);
        this.isFilterButtonVisible = true;
        ObjectAnimator objectAnimatorS1 = s1();
        this.slideDownButtonsAnimator = objectAnimatorS1;
        objectAnimatorS1.addListener(new b());
        this.filterToggleView.setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.facilityui.activities.t
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.a.y1(view);
            }
        });
    }

    private void F1(n0.b bVar) {
        ViewPager viewPagerFindViewById = findViewById(k2.viewPager);
        TabLayout tabLayout = (TabLayout) findViewById(k2.tabLayout);
        tabLayout.setVisibility(0);
        p1(this.pagerAdapter, tabLayout);
        viewPagerFindViewById.setAdapter(this.pagerAdapter);
        viewPagerFindViewById.addOnPageChangeListener(new a());
        if (bVar == null) {
            bVar = n0.b.PARK_HOURS_TAB;
        }
        int iT1 = t1(bVar);
        viewPagerFindViewById.setCurrentItem(iT1);
        if (iT1 == 0) {
            H1(iT1);
        }
        tabLayout.setupWithViewPager(viewPagerFindViewById);
        com.disney.wdpro.support.util.b.D(tabLayout);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void G1() {
        if (u1()) {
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
    public void H1(int i) {
        if (this.pagerAdapter.getItem(i) instanceof v) {
            v item = this.pagerAdapter.getItem(i);
            ((com.disney.wdpro.commons.d) this).analyticsHelper.d(item.X(), item.getClass().getSimpleName(), ((com.disney.wdpro.commons.d) this).analyticsHelper.r());
        }
    }

    public static /* synthetic */ Unit h1() {
        return null;
    }

    public static /* synthetic */ Unit i1() {
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private void p1(com.disney.wdpro.support.adapter.d dVar, TabLayout tabLayout) {
        Iterator<n0.b> it = this.parkHoursConfig.e().iterator();
        while (it.hasNext()) {
            int i = c.$SwitchMap$com$disney$wdpro$facilityui$manager$ParkHoursConfig$ParkHourTabType[it.next().ordinal()];
            if (i == 1) {
                dVar.add(new com.disney.wdpro.facilityui.fragments.parkhours.f(), this.glueTextUtil.c(getString(o2.cb_annual_passholders_tab)));
            } else if (i == 2) {
                dVar.add(new com.disney.wdpro.facilityui.fragments.parkhours.k(), this.glueTextUtil.c(getString(o2.cb_park_hours_tab)));
            } else if (i == 3) {
                dVar.add(new com.disney.wdpro.facilityui.fragments.parkhours.t(), this.glueTextUtil.c(getString(o2.cb_today_tab)));
            }
        }
        if (this.pagerAdapter.getCount() <= 1) {
            tabLayout.setVisibility(8);
        } else {
            tabLayout.setVisibility(0);
        }
        D1(tabLayout);
    }

    public static Intent q1(Context context, n0.b bVar) {
        Intent intent = new Intent(context, (Class<?>) ParkHoursActivity.class);
        intent.putExtra(LAND_PAGE, bVar);
        return intent;
    }

    private FilterState r1() {
        if (this.filterState == null) {
            CategoryListItem.Builder builder = new CategoryListItem.Builder();
            com.disney.wdpro.facilityui.model.finderfilter.b bVar = com.disney.wdpro.facilityui.model.finderfilter.b.TODAY;
            this.filterState = new FilterState(builder.id(bVar.getId()).name(bVar.getId()).build(), null, null, null, FILTER_VIEW_TYPE_ANALYTICS, true);
        }
        return this.filterState;
    }

    private ObjectAnimator s1() {
        ImageView imageView = this.filterToggleView;
        return ObjectAnimator.ofFloat(imageView, (Property<ImageView, Float>) View.TRANSLATION_Y, imageView.getY(), this.filterToggleView.getY() + SLIDE_UP_DISTANCE).setDuration(400L);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private void setupToolbar() {
        Toolbar toolbarFindViewById = findViewById(k2.toolbar);
        toolbarFindViewById.setTitle("");
        TextView textView = (TextView) toolbarFindViewById.findViewById(k2.toolbar_title);
        textView.setText(this.glueTextUtil.c(getResources().getString(o2.cb_park_hours_and_calendar)));
        textView.setTextAppearance(com.disney.wdpro.facilityui.p2.TWDCFont_Roman_H2_D_Bold_ExtraBold);
        textView.setTypeface(com.disney.wdpro.support.font.a.d(this), 1);
        setSupportActionBar(toolbarFindViewById);
    }

    private int t1(n0.b bVar) {
        for (int i = 0; i < this.parkHoursConfig.e().size(); i++) {
            if (bVar == this.parkHoursConfig.e().get(i)) {
                return i;
            }
        }
        return 0;
    }

    private boolean u1() {
        return this.pagerAdapter.getItem(this.selectedTab) instanceof com.disney.wdpro.facilityui.fragments.parkhours.t;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ void v1(gp.v vVar) {
        ((com.disney.wdpro.commons.d) this).navigator.o(com.disney.wdpro.support.activities.d.getFoundationNavigation(this, FinderDetailsActivity.createIntentForFacility(this, vVar)).m());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ void w1() {
        if (isFinishing() || isDestroyed()) {
            return;
        }
        this.loaderContainer.setVisibility(8);
        this.loader.stop();
        E1();
        F1(getIntent().getExtras() != null ? (n0.b) getIntent().getExtras().getSerializable(LAND_PAGE) : null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ void x1(TabLayout tabLayout) {
        DisplayMetrics displayMetrics = new DisplayMetrics();
        getWindowManager().getDefaultDisplay().getMetrics(displayMetrics);
        int i = displayMetrics.widthPixels;
        tabLayout.measure(0, 0);
        if (i > tabLayout.getMeasuredWidth()) {
            tabLayout.setTabMode(1);
            tabLayout.setLayoutParams(new AppBarLayout.e(-1, -2));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void y1(View view) {
        C1();
    }

    private void z1() {
        this.parkHoursViewModel.J().observe(this, new s0() { // from class: com.disney.wdpro.facilityui.activities.q
            public final void onChanged(Object obj) {
                this.a.A1((gp.q) obj);
            }
        });
        this.parkHoursViewModel.K().observe(this, new s0() { // from class: com.disney.wdpro.facilityui.activities.r
            public final void onChanged(Object obj) {
                this.a.v1((gp.v) obj);
            }
        });
        this.parkHoursViewModel.L().observe(this, new s0() { // from class: com.disney.wdpro.facilityui.activities.s
            public final void onChanged(Object obj) {
                this.a.B1((NavigationEntry) obj);
            }
        });
    }

    public void B1(NavigationEntry navigationEntry) {
        ((com.disney.wdpro.commons.d) this).navigator.o(navigationEntry);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void finish() {
        super/*android.app.Activity*/.finish();
        overridePendingTransition(f2.slide_in_from_left, f2.slide_out_to_right);
    }

    protected int getContentContainerId() {
        return k2.viewPager;
    }

    public int getLayoutResourceId() {
        return m2.activity_park_hours;
    }

    public void onApplyFilter(Object obj) {
    }

    public void onApplyLiveFilter(Object obj) {
    }

    public void onClearFilter() {
    }

    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        com.disney.wdpro.support.radial_spinner.g gVar = new com.disney.wdpro.support.radial_spinner.g("genie_loader.json", new com.disney.wdpro.support.radial_spinner.i("", this.glueTextUtil.c(getResources().getString(o2.just_loading)), Integer.valueOf(g2.black)), com.disney.wdpro.support.radial_spinner.h.LARGE, com.disney.wdpro.support.radial_spinner.f.STACKED, com.disney.wdpro.support.radial_spinner.d.LOTTIE, new Function0() { // from class: com.disney.wdpro.facilityui.activities.m
            public final Object invoke() {
                return ParkHoursActivity.h1();
            }
        }, new Function0() { // from class: com.disney.wdpro.facilityui.activities.n
            public final Object invoke() {
                return ParkHoursActivity.i1();
            }
        });
        com.disney.wdpro.support.radial_spinner.a aVar = new com.disney.wdpro.support.radial_spinner.a("ParkHoursScreen", getClass().getSimpleName(), com.disney.wdpro.analytics.t.c.SHIELD, com.disney.wdpro.analytics.t.b.FULL, Collections.EMPTY_MAP);
        this.parkHoursViewModel = (p2) v1.f(this, this.viewModelFactory).a(p2.class);
        this.parkHoursConfig = this.facilityConfig.d();
        setupToolbar();
        this.loaderContainer = findViewById(k2.park_hours_loader_container);
        VistaRadialLoader vistaRadialLoaderFindViewById = findViewById(k2.park_hours_activity_loader);
        this.loader = vistaRadialLoaderFindViewById;
        vistaRadialLoaderFindViewById.i(gVar, aVar);
        this.loader.u();
        this.filterToggleView = (ImageView) findViewById(k2.img_filter);
        this.pagerAdapter = new com.disney.wdpro.support.adapter.d(getSupportFragmentManager());
        Runnable runnable = new Runnable() { // from class: com.disney.wdpro.facilityui.activities.o
            @Override // java.lang.Runnable
            public final void run() {
                this.a.w1();
            }
        };
        this.displayViewPagerRunnable = runnable;
        this.handler.postDelayed(runnable, 600L);
        z1();
    }

    protected void onDestroy() {
        this.handler.removeCallbacks(this.displayViewPagerRunnable);
        super/*androidx.appcompat.app.d*/.onDestroy();
    }

    @Override // com.disney.wdpro.facilityui.fragments.filters.g.a
    public void onFiltersClose(FilterState filterState) {
        if (filterState != null) {
            this.filterState = filterState;
        }
        this.parkHoursViewModel.E();
    }

    protected void onNewIntent(Intent intent) {
        n0.b bVar;
        int iIndexOf;
        super/*com.disney.wdpro.commons.d*/.onNewIntent(intent);
        if (intent.getExtras() == null || !intent.hasExtra(LAND_PAGE) || (bVar = (n0.b) intent.getExtras().getSerializable(LAND_PAGE)) == null || (iIndexOf = this.parkHoursConfig.e().indexOf(bVar)) < 0 || iIndexOf >= this.parkHoursConfig.e().size()) {
            return;
        }
        findViewById(k2.viewPager).setCurrentItem(iIndexOf);
    }

    /* JADX WARN: Multi-variable type inference failed */
    protected void onRestoreInstanceState(Bundle bundle) {
        super/*android.app.Activity*/.onRestoreInstanceState(bundle);
        this.pagerAdapter.restoreState(bundle, (ClassLoader) null);
    }

    public void onSaveInstanceState(Bundle bundle) {
        super/*com.disney.wdpro.commons.d*/.onSaveInstanceState(bundle);
        this.pagerAdapter.saveState();
    }

    public void onShouldDismissFilter() {
    }
}
