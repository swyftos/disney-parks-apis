package com.disney.wdpro.support.activities;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.os.Parcelable;
import android.text.TextUtils;
import android.util.TypedValue;
import android.view.MotionEvent;
import android.view.View;
import com.disney.wdpro.aligator.FragmentNavigationEntry;
import com.disney.wdpro.commons.BaseActivity;
import com.disney.wdpro.dlog.DLog;
import com.disney.wdpro.support.R;
import com.disney.wdpro.support.util.AccessibilityUtil;
import com.disney.wdpro.support.util.AnalyticsConstants;
import com.disney.wdpro.support.util.KeyboardUtil;
import com.disney.wdpro.support.views.DisneySlidingUpPanelLayout;
import com.sothree.slidinguppanel.SlidingUpPanelLayout;
import java.util.Map;

/* JADX INFO: loaded from: aulani-dex\classes5.dex */
@Deprecated
public class SwipeToDismissActivity extends BaseActivity implements SlidingUpPanelLayout.PanelSlideListener, TouchSlidingPanelConfig {
    private static final int ACCESSIBILITY_DISMISS_BAR_FOCUS_DELAY = 1000;
    protected static final String ACTIVITY_TITLE = "SwipeToDismissActivity.ActivityTitle";
    protected static final String DISABLE_DRAGGING = "SwipeToDismissActivity.DisableDragging";
    protected static final String PENDING_NAVIGATION_KEY = "SwipeToDismissActivity.PendingNavigation";
    protected boolean disableSlidingPanel;
    private Class<?> parentClass;
    protected View pullDownBar;
    protected boolean shouldAnimateOnDismiss;
    protected DisneySlidingUpPanelLayout slidingUpPanelLayout;
    protected boolean thirdLevelNavigationEnabled;
    private int finishExitAnimation = R.anim.pull_down_to_bottom;
    private int finishEnterAnimation = R.anim.do_nothing;

    @Override // com.sothree.slidinguppanel.SlidingUpPanelLayout.PanelSlideListener
    public void onPanelSlide(View panel, float slideOffset) {
    }

    public static Intent newIntent(Context context, FragmentNavigationEntry navigationEntry) {
        Intent intent = new Intent(context, (Class<?>) SwipeToDismissActivity.class);
        if (navigationEntry != null) {
            intent.putExtra(PENDING_NAVIGATION_KEY, (Parcelable) navigationEntry);
        }
        return intent;
    }

    public static Intent newIntent(Context context, FragmentNavigationEntry navigationEntry, boolean disableDragging) {
        Intent intentNewIntent = newIntent(context, navigationEntry);
        intentNewIntent.putExtra(DISABLE_DRAGGING, disableDragging);
        return intentNewIntent;
    }

    public static Intent newIntent(Context context, FragmentNavigationEntry navigationEntry, String activityTitle) {
        Intent intentNewIntent = newIntent(context, navigationEntry);
        intentNewIntent.putExtra(ACTIVITY_TITLE, activityTitle);
        return intentNewIntent;
    }

    public static Intent newIntent(Context context, FragmentNavigationEntry navigationEntry, String activityTitle, boolean disableDragging) {
        Intent intentNewIntent = newIntent(context, navigationEntry, disableDragging);
        intentNewIntent.putExtra(ACTIVITY_TITLE, activityTitle);
        return intentNewIntent;
    }

    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(getLayoutResourceId());
        KeyboardUtil.setSoftInputStateHidden(getWindow());
        checkActivityTheme();
        if (savedInstanceState == null && getIntent().hasExtra(PENDING_NAVIGATION_KEY)) {
            this.navigator.navigateTo(getIntent().getParcelableExtra(PENDING_NAVIGATION_KEY));
        }
        if (getIntent().hasExtra(ACTIVITY_TITLE)) {
            announceScreenName(getIntent().getStringExtra(ACTIVITY_TITLE));
        }
        this.slidingUpPanelLayout = (DisneySlidingUpPanelLayout) findViewById(R.id.sliding_layout);
        this.pullDownBar = findViewById(R.id.img_pulldown_button);
        this.slidingUpPanelLayout.setTouchEnabled(!getIntent().getBooleanExtra(DISABLE_DRAGGING, false));
        this.slidingUpPanelLayout.setDragView(this.pullDownBar);
        this.slidingUpPanelLayout.setPanelHeight(0);
        this.slidingUpPanelLayout.addPanelSlideListener(this);
        this.pullDownBar.setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.support.activities.SwipeToDismissActivity$$ExternalSyntheticLambda0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f$0.m21xe55fc4cc(view);
            }
        });
    }

    /* JADX INFO: renamed from: lambda$onCreate$0$com-disney-wdpro-support-activities-SwipeToDismissActivity, reason: not valid java name */
    /* synthetic */ void m21xe55fc4cc(View view) {
        onPullDownBarClick();
    }

    protected void onResume() {
        super.onResume();
        focusDismissBarForAccessibility();
    }

    /* JADX WARN: Multi-variable type inference failed */
    protected void focusDismissBarForAccessibility() {
        AccessibilityUtil.getInstance(this).sendPostDelayForFocus(this.pullDownBar, 1000);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void announceScreenName(final String screenName) {
        if (TextUtils.isEmpty(screenName)) {
            return;
        }
        AccessibilityUtil.setTitleAndAnnounceScreen(this, screenName);
    }

    @Override // com.sothree.slidinguppanel.SlidingUpPanelLayout.PanelSlideListener
    public void onPanelStateChanged(View panel, SlidingUpPanelLayout.PanelState previousState, SlidingUpPanelLayout.PanelState newState) {
        if (SlidingUpPanelLayout.PanelState.COLLAPSED == newState) {
            onDismiss();
        }
    }

    protected void enableSwipe() {
        this.pullDownBar.setClickable(true);
        this.slidingUpPanelLayout.setTouchEnabled(true ^ getIntent().getBooleanExtra(DISABLE_DRAGGING, false));
        this.pullDownBar.setAlpha(1.0f);
    }

    protected void disableSwipe(float opacity) {
        this.pullDownBar.setClickable(false);
        this.pullDownBar.setAlpha(opacity);
        this.slidingUpPanelLayout.setTouchEnabled(false);
    }

    /* JADX WARN: Multi-variable type inference failed */
    protected void onDismiss() {
        trackDismiss();
        KeyboardUtil.hideKeyboard((Activity) this);
        if (this.thirdLevelNavigationEnabled) {
            dismissWithParentActivity();
        } else {
            supportFinishAfterTransition();
        }
    }

    protected void supportThirdLevelNavigation(Class<?> parentActivityClass) {
        this.parentClass = parentActivityClass;
        this.thirdLevelNavigationEnabled = true;
    }

    protected void trackDismiss() {
        this.analyticsHelper.trackAction(AnalyticsConstants.DISMISS, new Map.Entry[0]);
    }

    protected void useThirdLevelAnimationsOnExit() {
        setThirdLevelEntryExitAnimations();
    }

    public void finish() {
        if (this.shouldAnimateOnDismiss) {
            super.finish();
            overridePendingTransition(this.finishEnterAnimation, this.finishExitAnimation);
        } else {
            if (isSlidingUpPanelExpanded() && !this.thirdLevelNavigationEnabled) {
                this.slidingUpPanelLayout.setPanelState(SlidingUpPanelLayout.PanelState.COLLAPSED);
                return;
            }
            super.finish();
            if (this.thirdLevelNavigationEnabled) {
                overridePendingTransition(R.anim.do_nothing, R.anim.pull_down_to_bottom);
            } else {
                overridePendingTransition(R.anim.do_nothing, R.anim.do_nothing);
            }
        }
    }

    protected void onPullDownBarClick() {
        this.slidingUpPanelLayout.setPanelState(SlidingUpPanelLayout.PanelState.COLLAPSED);
    }

    protected int getLayoutResourceId() {
        return R.layout.activity_swipe_to_dismiss_base;
    }

    protected boolean isSlidingUpPanelExpanded() {
        return this.slidingUpPanelLayout.getPanelState() == SlidingUpPanelLayout.PanelState.EXPANDED;
    }

    private void checkActivityTheme() {
        TypedValue typedValue = new TypedValue();
        getTheme().resolveAttribute(android.R.attr.windowBackground, typedValue, true);
        if (typedValue.resourceId != R.color.transparent) {
            DLog.w("Activity Theme needs to include a transparent windowBackground", new Object[0]);
        }
        getTheme().resolveAttribute(android.R.attr.colorBackgroundCacheHint, typedValue, true);
        if (typedValue.string != null) {
            DLog.w("Activity Theme needs to include a null colorBackgroundCacheHint", new Object[0]);
        }
        getTheme().resolveAttribute(android.R.attr.windowIsTranslucent, typedValue, true);
        if (typedValue.data != 1) {
            DLog.w("Activity Theme needs to include windowIsTranslucent set to true", new Object[0]);
        }
        getTheme().resolveAttribute(android.R.attr.windowContentOverlay, typedValue, true);
        if (typedValue.string != null) {
            DLog.w("Activity Theme needs to include windowContentOverlay set to null", new Object[0]);
        }
    }

    private void setThirdLevelEntryExitAnimations() {
        this.finishExitAnimation = R.anim.slide_out_to_right;
        this.finishEnterAnimation = R.anim.slide_in_from_left;
        this.shouldAnimateOnDismiss = true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private void dismissWithParentActivity() {
        Intent intent = new Intent((Context) this, this.parentClass);
        intent.setFlags(603979776);
        startActivity(intent);
        finish();
    }

    public boolean dispatchTouchEvent(MotionEvent ev) {
        if (this.disableSlidingPanel) {
            return true;
        }
        return super.dispatchTouchEvent(ev);
    }

    @Override // com.disney.wdpro.support.activities.TouchSlidingPanelConfig
    public void disableTouchSlidingUpPanel(boolean disableSlidingPanel) {
        this.disableSlidingPanel = disableSlidingPanel;
    }
}
