package com.go.disney.disneycruise.chat.feature.guestmessaging.ui;

import android.os.Bundle;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityManager;
import android.widget.FrameLayout;
import androidx.activity.OnBackPressedCallback;
import androidx.fragment.app.Fragment;
import androidx.viewpager.widget.ViewPager;
import com.disney.wdpro.R;
import com.go.disney.disneycruise.chat.R$id;
import com.go.disney.disneycruise.chat.R$layout;
import com.go.disney.disneycruise.chat.R$string;
import com.go.disney.disneycruise.chat.feature.guestmessaging.analytics.PreferenceCenterAnalytics;
import com.go.disney.disneycruise.chat.feature.guestmessaging.di.DclOnBoardGuestMessagingComponentProvider;
import com.go.disney.disneycruise.chat.feature.guestmessaging.ui.adapter.GuestPreferencesTutorialPagerAdapter;
import com.go.disney.disneycruise.onboard.app.DclOnBoardActivity;
import com.go.disney.disneycruise.onboard.di.DclOnBoardCommonsComponentProvider;
import com.go.disney.disneycruise.util.ShipConnectivityLiveData;
import javax.inject.Inject;
import ru.tinkoff.scrollingpagerindicator.ScrollingPagerIndicator;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
public class PreferenceCenterTutorialActivity extends DclOnBoardActivity implements ChangePreferencesLaterFragment.OnInteractionListener {
    private AccessibilityManager accessibilityManager;

    @Inject
    PreferenceCenterAnalytics analytics;
    private GuestPreferencesTutorialPagerAdapter pagerAdapter;
    private ScrollingPagerIndicator pagerIndicator;
    private ShipConnectivityLiveData shipConnectivityLiveData;
    private ViewPager viewPager;

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.go.disney.disneycruise.onboard.app.DclOnBoardActivity, com.go.disney.disneycruise.app.DclActivity, com.go.disney.disneycruise.app.navigation.DclBaseActivity
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        getOnBackPressedDispatcher().addCallback(this, new OnBackPressedCallback(true) { // from class: com.go.disney.disneycruise.chat.feature.guestmessaging.ui.PreferenceCenterTutorialActivity.1
            public void handleOnBackPressed() {
            }
        });
        ((DclOnBoardGuestMessagingComponentProvider) getApplication()).getDclOnBoardGuestMessagingComponent().inject(this);
        this.shipConnectivityLiveData = ((DclOnBoardCommonsComponentProvider) getApplication()).getDclOnBoardCommonsComponent().provideShipConnectivityLiveData();
        setContentView(R$layout.activity_guest_preferences_tutorial);
        this.accessibilityManager = (AccessibilityManager) getApplicationContext().getSystemService("accessibility");
        this.pagerAdapter = new GuestPreferencesTutorialPagerAdapter(getSupportFragmentManager());
        ViewPager viewPager = new ViewPager(this);
        this.viewPager = viewPager;
        viewPager.setId(R.id.view_pager);
        this.viewPager.setAdapter(this.pagerAdapter);
        this.viewPager.setImportantForAccessibility(2);
        this.viewPager.addOnPageChangeListener(new ViewPager.SimpleOnPageChangeListener() { // from class: com.go.disney.disneycruise.chat.feature.guestmessaging.ui.PreferenceCenterTutorialActivity.2
            public void onPageSelected(int position) {
                super.onPageSelected(position);
                PreferenceCenterTutorialActivity.this.updateSystemBarsForTutorialPage(position);
                PreferenceCenterTutorialActivity.this.viewPager.sendAccessibilityEvent(65536);
                PreferenceCenterTutorialActivity.this.pagerCircleIndicatorAccessibilitySetup();
                PreferenceCenterTutorialActivity.this.cardPositionAccessibilitySetup();
                if (position == 1) {
                    if (PreferenceCenterTutorialActivity.this.shipConnectivityLiveData.isConnected()) {
                        PreferenceCenterTutorialActivity.this.fetchPreferencesCenterFragmentData();
                    } else {
                        PreferenceCenterTutorialActivity.this.showNetworkErrorBanner();
                    }
                }
                PreferenceCenterTutorialActivity.this.analytics.trackPreferenceTutorialPageState(position);
            }
        });
        this.analytics.trackPreferenceTutorialPageState(0);
        ScrollingPagerIndicator scrollingPagerIndicator = (ScrollingPagerIndicator) findViewById(R$id.guest_messaging_tutorial_pager_indicator);
        this.pagerIndicator = scrollingPagerIndicator;
        scrollingPagerIndicator.attachToPager(this.viewPager);
        ((FrameLayout) findViewById(R$id.container)).addView(this.viewPager);
        updateSystemBarsForTutorialPage(0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void updateSystemBarsForTutorialPage(int position) {
        applyWhiteStatusBar();
    }

    @Override // com.go.disney.disneycruise.onboard.app.DclOnBoardActivity, com.go.disney.disneycruise.app.navigation.DclBaseActivity
    protected void onResume() {
        super.onResume();
        updateSystemBarsForTutorialPage(this.viewPager.getCurrentItem());
        if (this.viewPager.getCurrentItem() == 1) {
            if (this.shipConnectivityLiveData.isConnected()) {
                fetchPreferencesCenterFragmentData();
            } else {
                showNetworkErrorBanner();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void fetchPreferencesCenterFragmentData() {
        for (Fragment fragment : getSupportFragmentManager().getFragments()) {
            if (fragment instanceof PreferenceCenterTutorialFragment) {
                ((PreferenceCenterTutorialFragment) fragment).fetchDataIfNecessary();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public void pagerCircleIndicatorAccessibilitySetup() {
        this.pagerIndicator.setContentDescription(getString(R$string.accessibility_indicator_pages_list, Integer.valueOf(this.viewPager.getCurrentItem() + 1), Integer.valueOf(this.pagerAdapter.getCount())));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public void cardPositionAccessibilitySetup() {
        String string = getString(R$string.accessibility_indicator_pages_list, Integer.valueOf(this.viewPager.getCurrentItem() + 1), Integer.valueOf(this.pagerAdapter.getCount()));
        if (this.accessibilityManager.isEnabled()) {
            AccessibilityEvent accessibilityEventObtain = AccessibilityEvent.obtain();
            accessibilityEventObtain.setEventType(16384);
            accessibilityEventObtain.setClassName(getClass().getName());
            accessibilityEventObtain.setPackageName(getApplicationContext().getPackageName());
            accessibilityEventObtain.getText().add(string);
            this.accessibilityManager.sendAccessibilityEvent(accessibilityEventObtain);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.go.disney.disneycruise.chat.feature.guestmessaging.ui.ChangePreferencesLaterFragment.OnInteractionListener
    public void onBeginChattingButtonClicked() {
        this.analytics.trackPreferenceBeginChattingButtonAction();
        setResult(25);
        finish();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.go.disney.disneycruise.app.DclActivity
    public void finish() {
        super.finish();
        overridePendingTransition(R.anim.do_nothing, R.anim.pull_down_to_bottom);
    }
}
