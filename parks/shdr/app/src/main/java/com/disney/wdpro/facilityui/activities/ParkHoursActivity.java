package com.disney.wdpro.facilityui.activities;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.widget.TextView;
import androidx.appcompat.widget.Toolbar;
import androidx.viewpager.widget.ViewPager;
import com.disney.wdpro.aligator.IntentNavigationEntry;
import com.disney.wdpro.commons.BaseActivity;
import com.disney.wdpro.facilityui.FacilityUIComponentProvider;
import com.disney.wdpro.facilityui.fragments.BlockoutCalendarFragment;
import com.disney.wdpro.facilityui.fragments.ParkHoursFragment;
import com.disney.wdpro.facilityui.fragments.ParkInfoTodayFragment;
import com.disney.wdpro.facilityui.manager.FacilityUIManager;
import com.disney.wdpro.facilityui.manager.ParkHoursConfig;
import com.disney.wdpro.profile_ui.ui.anim.SlidingFromRightAnimation;
import com.disney.wdpro.profile_ui.ui.anim.SlidingUpAnimation;
import com.disney.wdpro.support.R;
import com.disney.wdpro.support.activities.SecondLevelActivity;
import com.disney.wdpro.support.adapter.TabViewPagerAdapter;
import com.disney.wdpro.support.font.DisneyFonts;
import com.disney.wdpro.support.util.AccessibilityUtil;
import com.google.android.material.tabs.TabLayout;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSAppInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSGestureInstrument;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.squareup.otto.Subscribe;
import java.util.Iterator;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
@NBSInstrumented
public class ParkHoursActivity extends BaseActivity implements ParkHoursFragment.ParkHoursActions {
    public static final String KEY_DEEP_LINK = "isFromDeepLink";
    public static final String LAND_PAGE = "landPage";
    public static final String TIMES_GUIDE = "TimesGuide";
    public static final String TODAY_EVENT_DETAILS = "TodayEventDetails";
    private int finishEnterAnimation = R.anim.slide_in_from_left;
    private int finishExitAnimation = R.anim.slide_out_to_right;
    private TabViewPagerAdapter pagerAdapter;
    private ParkHoursConfig parkHoursConfig;

    /* JADX INFO: renamed from: com.disney.wdpro.facilityui.activities.ParkHoursActivity$2, reason: invalid class name */
    static /* synthetic */ class AnonymousClass2 {
        static final /* synthetic */ int[] $SwitchMap$com$disney$wdpro$facilityui$manager$ParkHoursConfig$ParkHourTabType;

        static {
            int[] iArr = new int[ParkHoursConfig.ParkHourTabType.values().length];
            $SwitchMap$com$disney$wdpro$facilityui$manager$ParkHoursConfig$ParkHourTabType = iArr;
            try {
                iArr[ParkHoursConfig.ParkHourTabType.BLOCKOUT_TAB.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$com$disney$wdpro$facilityui$manager$ParkHoursConfig$ParkHourTabType[ParkHoursConfig.ParkHourTabType.PARK_HOURS_TAB.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                $SwitchMap$com$disney$wdpro$facilityui$manager$ParkHoursConfig$ParkHourTabType[ParkHoursConfig.ParkHourTabType.TODAY_TAB.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    private void configureParkHoursTabs(TabViewPagerAdapter tabViewPagerAdapter, TabLayout tabLayout) {
        Iterator<ParkHoursConfig.ParkHourTabType> it = this.parkHoursConfig.getParkHoursTabs().iterator();
        while (it.hasNext()) {
            int i = AnonymousClass2.$SwitchMap$com$disney$wdpro$facilityui$manager$ParkHoursConfig$ParkHourTabType[it.next().ordinal()];
            if (i == 1) {
                tabViewPagerAdapter.add(new BlockoutCalendarFragment(), getString(com.disney.wdpro.facilityui.R.string.annual_passholders_tab));
            } else if (i == 2) {
                tabViewPagerAdapter.add(new ParkHoursFragment(), getString(com.disney.wdpro.facilityui.R.string.park_hours_tab));
            } else if (i == 3) {
                tabViewPagerAdapter.add(new ParkInfoTodayFragment(), getString(com.disney.wdpro.facilityui.R.string.today_tab));
            }
        }
        if (this.pagerAdapter.getMonthCount() <= 1) {
            tabLayout.setVisibility(8);
        } else {
            tabLayout.setVisibility(0);
        }
    }

    public static Intent createIntent(Context context, ParkHoursConfig.ParkHourTabType parkHourTabType) {
        Intent intent = new Intent(context, (Class<?>) ParkHoursActivity.class);
        intent.putExtra(LAND_PAGE, parkHourTabType);
        return intent;
    }

    public static Intent createIntent(Context context, ParkHoursConfig.ParkHourTabType parkHourTabType, boolean z) {
        Intent intent = new Intent(context, (Class<?>) ParkHoursActivity.class);
        intent.putExtra(LAND_PAGE, parkHourTabType);
        intent.putExtra(KEY_DEEP_LINK, z);
        return intent;
    }

    private int getTabPosition(ParkHoursConfig.ParkHourTabType parkHourTabType) {
        for (int i = 0; i < this.parkHoursConfig.getParkHoursTabs().size(); i++) {
            if (parkHourTabType == this.parkHoursConfig.getParkHoursTabs().get(i)) {
                return i;
            }
        }
        return 0;
    }

    private void setFinishSlideDownAnimation() {
        this.finishEnterAnimation = R.anim.do_nothing;
        this.finishExitAnimation = R.anim.pull_down_to_bottom;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private void setupToolbar() {
        Toolbar toolbar = (Toolbar) findViewById(com.disney.wdpro.facilityui.R.id.toolbar);
        toolbar.setTitle("");
        TextView textView = (TextView) findViewById(com.disney.wdpro.facilityui.R.id.toolbar_title);
        textView.setText(com.disney.wdpro.facilityui.R.string.park_hours_tab);
        textView.setTextAppearance(this, R.style.Avenir_Black_H2_D_Bold_ExtraBold);
        textView.setTypeface(DisneyFonts.getAvenirHeavyTypeface(this), 1);
        setSupportActionBar(toolbar);
    }

    private void setupViewpager(ParkHoursConfig.ParkHourTabType parkHourTabType) {
        ViewPager viewPager = (ViewPager) findViewById(com.disney.wdpro.facilityui.R.id.viewPager);
        TabLayout tabLayout = (TabLayout) findViewById(com.disney.wdpro.facilityui.R.id.tabLayout);
        TabViewPagerAdapter tabViewPagerAdapter = new TabViewPagerAdapter(getSupportFragmentManager());
        this.pagerAdapter = tabViewPagerAdapter;
        configureParkHoursTabs(tabViewPagerAdapter, tabLayout);
        viewPager.setAdapter(this.pagerAdapter);
        viewPager.addOnPageChangeListener(new ViewPager.OnPageChangeListener() { // from class: com.disney.wdpro.facilityui.activities.ParkHoursActivity.1
            @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
            public void onPageScrollStateChanged(int i) {
            }

            @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
            public void onPageScrolled(int i, float f, int i2) {
            }

            @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
            public void onPageSelected(int i) {
                ParkHoursActivity.this.trackAnalyticsPage(i);
            }
        });
        if (parkHourTabType == null) {
            parkHourTabType = ParkHoursConfig.ParkHourTabType.PARK_HOURS_TAB;
        }
        viewPager.setCurrentItem(getTabPosition(parkHourTabType));
        tabLayout.setupWithViewPager(viewPager);
        AccessibilityUtil.setTabsSuffix(tabLayout);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void trackAnalyticsPage(int i) {
        if (this.pagerAdapter.getItem(i) instanceof ParkHoursAnalyticsPage) {
            ParkHoursAnalyticsPage parkHoursAnalyticsPage = (ParkHoursAnalyticsPage) this.pagerAdapter.getItem(i);
            this.analyticsHelper.trackStateWithSTEM(parkHoursAnalyticsPage.getPageName(), parkHoursAnalyticsPage.getClass().getSimpleName(), this.analyticsHelper.getDefaultContext());
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        NBSGestureInstrument.dispatchTouchEvent(motionEvent);
        return super/*android.app.Activity*/.dispatchTouchEvent(motionEvent);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void finish() {
        super/*android.app.Activity*/.finish();
        overridePendingTransition(this.finishEnterAnimation, this.finishExitAnimation);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.disney.wdpro.commons.BaseActivity, androidx.fragment.app.FragmentActivity
    protected void onCreate(Bundle bundle) {
        NBSAppInstrumentation.activityCreateBeginIns(this);
        super.onCreate(bundle);
        setContentView(com.disney.wdpro.facilityui.R.layout.activity_tabs);
        this.parkHoursConfig = ((FacilityUIComponentProvider) getApplication()).getFacilityUiComponent().getFacilityConfig().getParkHoursConfig();
        setupToolbar();
        setupViewpager(getIntent().getExtras() != null ? (ParkHoursConfig.ParkHourTabType) getIntent().getExtras().getSerializable(LAND_PAGE) : null);
        if (getIntent().getExtras() != null && getIntent().getExtras().getBoolean(KEY_DEEP_LINK, false)) {
            setFinishSlideDownAnimation();
        }
        NBSAppInstrumentation.activityCreateEndIns();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Subscribe
    public void onFinderItemRetrived(FacilityUIManager.FindFacilityByIdEvent findFacilityByIdEvent) {
        if (findFacilityByIdEvent.isSuccess()) {
            ((IntentNavigationEntry.Builder) this.navigator.to(FinderDetailsActivity.createDummyTypeIntentForFacility(this, findFacilityByIdEvent.getPayload(), null, "", "", false)).withAnimations(new SlidingFromRightAnimation())).navigate();
        }
    }

    @Override // androidx.appcompat.app.AppCompatActivity
    public boolean onKeyDown(int i, KeyEvent keyEvent) {
        NBSActionInstrumentation.onKeyDownAction(i);
        return super.onKeyDown(i, keyEvent);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.disney.wdpro.facilityui.fragments.ParkHoursFragment.ParkHoursActions
    public void onParkAdmissionClick() {
        ((IntentNavigationEntry.Builder) this.navigator.to(SecondLevelActivity.newIntent(this, this.parkHoursConfig.getParkHoursNavigationEntries().getEarlyAdmissionOptionsNavigationEntry(), getString(com.disney.wdpro.facilityui.R.string.accessibility_early_admission_title))).withAnimations(new SlidingUpAnimation())).navigate();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void onRestart() {
        NBSAppInstrumentation.activityRestartBeginIns(this);
        super/*android.app.Activity*/.onRestart();
        NBSAppInstrumentation.activityRestartEndIns();
    }

    /* JADX WARN: Multi-variable type inference failed */
    protected void onRestoreInstanceState(Bundle bundle) {
        super/*android.app.Activity*/.onRestoreInstanceState(bundle);
        this.pagerAdapter.restoreState(bundle, null);
    }

    @Override // com.disney.wdpro.commons.BaseActivity, androidx.fragment.app.FragmentActivity
    public void onResume() {
        NBSAppInstrumentation.activityResumeBeginIns(this);
        super.onResume();
        NBSAppInstrumentation.activityResumeEndIns();
    }

    @Override // com.disney.wdpro.commons.BaseActivity
    public void onSaveInstanceState(Bundle bundle) {
        super.onSaveInstanceState(bundle);
        this.pagerAdapter.saveState();
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity
    public void onStart() {
        NBSAppInstrumentation.activityStartBeginIns(this);
        super.onStart();
        NBSAppInstrumentation.activityStartEndIns();
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity
    public void onStop() {
        NBSAppInstrumentation.activityStop(this);
        super.onStop();
    }
}
