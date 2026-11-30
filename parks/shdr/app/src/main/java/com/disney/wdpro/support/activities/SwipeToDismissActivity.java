package com.disney.wdpro.support.activities;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.TypedValue;
import android.view.View;
import com.disney.wdpro.aligator.FragmentNavigationEntry;
import com.disney.wdpro.aligator.NavigationEntry;
import com.disney.wdpro.commons.BaseActivity;
import com.disney.wdpro.support.R;
import com.disney.wdpro.support.util.AccessibilityUtil;
import com.disney.wdpro.support.util.AndroidVersionUtil;
import com.disney.wdpro.support.util.KeyboardUtil;
import com.disney.wdpro.support.views.DisneySlidingUpPanelLayout;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.sensorsdata.analytics.android.autotrack.aop.SensorsDataAutoTrackHelper;
import com.sensorsdata.analytics.android.sdk.SensorsDataInstrumented;
import com.sothree.slidinguppanel.SlidingUpPanelLayout;
import java.util.Map;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes4.dex */
public class SwipeToDismissActivity extends BaseActivity implements SlidingUpPanelLayout.PanelSlideListener {
    protected static final String ACTIVITY_TITLE = "SwipeToDismissActivity.ActivityTitle";
    protected static final String DISABLE_DRAGGING = "SwipeToDismissActivity.DisableDragging";
    protected static final String PENDING_NAVIGATION_KEY = "SwipeToDismissActivity.PendingNavigation";
    private Class parentClass;
    protected View pullDownBar;
    protected boolean shouldAnimateOnDismiss;
    protected DisneySlidingUpPanelLayout slidingUpPanelLayout;
    protected boolean thirdLevelNavigationEnabled;
    private int finishExitAnimation = R.anim.pull_down_to_bottom;
    private int finishEnterAnimation = R.anim.do_nothing;

    /* JADX WARN: Multi-variable type inference failed */
    private void checkActivityTheme() {
        TypedValue typedValue = new TypedValue();
        getTheme().resolveAttribute(android.R.attr.windowBackground, typedValue, true);
        getTheme().resolveAttribute(android.R.attr.colorBackgroundCacheHint, typedValue, true);
        getTheme().resolveAttribute(android.R.attr.windowIsTranslucent, typedValue, true);
        getTheme().resolveAttribute(android.R.attr.windowContentOverlay, typedValue, true);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private void dismissWithParentActivity() {
        Intent intent = new Intent((Context) this, (Class<?>) this.parentClass);
        intent.setFlags(67108864);
        startActivity(intent);
        finish();
    }

    public static Intent newIntent(Context context, FragmentNavigationEntry fragmentNavigationEntry) {
        Intent intent = new Intent(context, (Class<?>) SwipeToDismissActivity.class);
        if (fragmentNavigationEntry != null) {
            intent.putExtra("SwipeToDismissActivity.PendingNavigation", fragmentNavigationEntry);
        }
        return intent;
    }

    public static Intent newIntent(Context context, FragmentNavigationEntry fragmentNavigationEntry, String str) {
        Intent intentNewIntent = newIntent(context, fragmentNavigationEntry);
        intentNewIntent.putExtra(ACTIVITY_TITLE, str);
        return intentNewIntent;
    }

    public static Intent newIntent(Context context, FragmentNavigationEntry fragmentNavigationEntry, String str, boolean z) {
        Intent intentNewIntent = newIntent(context, fragmentNavigationEntry, z);
        intentNewIntent.putExtra(ACTIVITY_TITLE, str);
        return intentNewIntent;
    }

    public static Intent newIntent(Context context, FragmentNavigationEntry fragmentNavigationEntry, boolean z) {
        Intent intentNewIntent = newIntent(context, fragmentNavigationEntry);
        intentNewIntent.putExtra(DISABLE_DRAGGING, z);
        return intentNewIntent;
    }

    private void setThirdLevelEntryExitAnimations() {
        this.finishExitAnimation = R.anim.slide_out_to_right;
        this.finishEnterAnimation = R.anim.slide_in_from_left;
        this.shouldAnimateOnDismiss = true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void announceScreenName(String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        AccessibilityUtil.setTitleAndAnnounceScreen(this, str);
    }

    protected void disableSwipe(float f) {
        this.pullDownBar.setClickable(false);
        this.pullDownBar.setAlpha(f);
        this.slidingUpPanelLayout.setTouchEnabled(false);
    }

    /* JADX WARN: Multi-variable type inference failed */
    protected void enableSwipe() {
        this.pullDownBar.setClickable(true);
        this.slidingUpPanelLayout.setTouchEnabled(true ^ getIntent().getBooleanExtra(DISABLE_DRAGGING, false));
        this.pullDownBar.setAlpha(1.0f);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void finish() {
        if (this.shouldAnimateOnDismiss) {
            super/*android.app.Activity*/.finish();
            if (AndroidVersionUtil.isLollipopOrAbove()) {
                overridePendingTransition(this.finishEnterAnimation, this.finishExitAnimation);
                return;
            }
            return;
        }
        if (isSlidingUpPanelExpanded() && !this.thirdLevelNavigationEnabled) {
            this.slidingUpPanelLayout.setPanelState(SlidingUpPanelLayout.PanelState.COLLAPSED);
            return;
        }
        super/*android.app.Activity*/.finish();
        if (AndroidVersionUtil.isLollipopOrAbove()) {
            if (this.thirdLevelNavigationEnabled) {
                overridePendingTransition(R.anim.do_nothing, R.anim.pull_down_to_bottom);
            } else {
                int i = R.anim.do_nothing;
                overridePendingTransition(i, i);
            }
        }
    }

    protected int getLayoutResourceId() {
        return R.layout.activity_swipe_to_dismiss_base;
    }

    protected boolean isSlidingUpPanelExpanded() {
        return this.slidingUpPanelLayout.getPanelState() == SlidingUpPanelLayout.PanelState.EXPANDED;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.disney.wdpro.commons.BaseActivity, androidx.fragment.app.FragmentActivity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(getLayoutResourceId());
        KeyboardUtil.setSoftInputStateHidden(getWindow());
        checkActivityTheme();
        if (bundle == null && getIntent().hasExtra("SwipeToDismissActivity.PendingNavigation")) {
            this.navigator.navigateTo((NavigationEntry) getIntent().getParcelableExtra("SwipeToDismissActivity.PendingNavigation"));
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
        this.pullDownBar.setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.support.activities.SwipeToDismissActivity.1
            @Override // android.view.View.OnClickListener
            @SensorsDataInstrumented
            public void onClick(View view) {
                NBSActionInstrumentation.onClickEventEnter(view);
                SwipeToDismissActivity.this.onPullDownBarClick();
                SensorsDataAutoTrackHelper.trackViewOnClick(view);
                NBSActionInstrumentation.onClickEventExit();
            }
        });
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

    @Override // com.sothree.slidinguppanel.SlidingUpPanelLayout.PanelSlideListener
    public void onPanelSlide(View view, float f) {
    }

    @Override // com.sothree.slidinguppanel.SlidingUpPanelLayout.PanelSlideListener
    public void onPanelStateChanged(View view, SlidingUpPanelLayout.PanelState panelState, SlidingUpPanelLayout.PanelState panelState2) {
        if (SlidingUpPanelLayout.PanelState.COLLAPSED == panelState2) {
            onDismiss();
        }
    }

    protected void onPullDownBarClick() {
        this.slidingUpPanelLayout.setPanelState(SlidingUpPanelLayout.PanelState.COLLAPSED);
    }

    protected void supportThirdLevelNavigation(Class cls) {
        this.parentClass = cls;
        this.thirdLevelNavigationEnabled = true;
    }

    protected void trackDismiss() {
        this.analyticsHelper.trackAction("Dismiss", new Map.Entry[0]);
    }

    protected void useThirdLevelAnimationsOnExit() {
        setThirdLevelEntryExitAnimations();
    }
}
