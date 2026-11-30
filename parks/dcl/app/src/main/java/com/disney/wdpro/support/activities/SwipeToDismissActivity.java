package com.disney.wdpro.support.activities;

import android.R;
import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.TypedValue;
import android.view.MotionEvent;
import android.view.View;
import com.disney.wdpro.aligator.NavigationEntry;
import com.disney.wdpro.commons.BaseActivity;
import com.disney.wdpro.dlog.DLog;
import com.disney.wdpro.support.R$anim;
import com.disney.wdpro.support.R$color;
import com.disney.wdpro.support.R$id;
import com.disney.wdpro.support.R$layout;
import com.disney.wdpro.support.util.AccessibilityUtil;
import com.disney.wdpro.support.util.KeyboardUtil;
import com.disney.wdpro.support.views.DisneySlidingUpPanelLayout;
import com.sothree.slidinguppanel.SlidingUpPanelLayout$PanelSlideListener;
import com.sothree.slidinguppanel.SlidingUpPanelLayout$PanelState;
import java.util.Map;

/* JADX INFO: loaded from: classes3.dex */
@Deprecated
public class SwipeToDismissActivity extends BaseActivity implements SlidingUpPanelLayout$PanelSlideListener, TouchSlidingPanelConfig {
    protected boolean disableSlidingPanel;
    private Class<?> parentClass;
    protected View pullDownBar;
    protected boolean shouldAnimateOnDismiss;
    protected DisneySlidingUpPanelLayout slidingUpPanelLayout;
    protected boolean thirdLevelNavigationEnabled;
    private int finishExitAnimation = R$anim.pull_down_to_bottom;
    private int finishEnterAnimation = R$anim.do_nothing;

    @Override // com.sothree.slidinguppanel.SlidingUpPanelLayout$PanelSlideListener
    public void onPanelSlide(View panel, float slideOffset) {
    }

    @Override // com.disney.wdpro.commons.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.p001activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(getLayoutResourceId());
        KeyboardUtil.setSoftInputStateHidden(getWindow());
        checkActivityTheme();
        if (savedInstanceState == null && getIntent().hasExtra("SwipeToDismissActivity.PendingNavigation")) {
            this.navigator.navigateTo((NavigationEntry<?>) getIntent().getParcelableExtra("SwipeToDismissActivity.PendingNavigation"));
        }
        if (getIntent().hasExtra("SwipeToDismissActivity.ActivityTitle")) {
            announceScreenName(getIntent().getStringExtra("SwipeToDismissActivity.ActivityTitle"));
        }
        this.slidingUpPanelLayout = (DisneySlidingUpPanelLayout) findViewById(R$id.sliding_layout);
        this.pullDownBar = findViewById(R$id.img_pulldown_button);
        this.slidingUpPanelLayout.setTouchEnabled(!getIntent().getBooleanExtra("SwipeToDismissActivity.DisableDragging", false));
        this.slidingUpPanelLayout.setDragView(this.pullDownBar);
        this.slidingUpPanelLayout.setPanelHeight(0);
        this.slidingUpPanelLayout.addPanelSlideListener(this);
        this.pullDownBar.setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.support.activities.SwipeToDismissActivity$$ExternalSyntheticLambda0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f$0.lambda$onCreate$0(view);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$onCreate$0(View view) {
        onPullDownBarClick();
    }

    @Override // com.disney.wdpro.commons.BaseActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onResume() {
        super.onResume();
        focusDismissBarForAccessibility();
    }

    protected void focusDismissBarForAccessibility() {
        AccessibilityUtil.getInstance(this).sendPostDelayForFocus(this.pullDownBar, 1000);
    }

    public void announceScreenName(final String screenName) {
        if (TextUtils.isEmpty(screenName)) {
            return;
        }
        AccessibilityUtil.setTitleAndAnnounceScreen(this, screenName);
    }

    @Override // com.sothree.slidinguppanel.SlidingUpPanelLayout$PanelSlideListener
    public void onPanelStateChanged(View panel, SlidingUpPanelLayout$PanelState previousState, SlidingUpPanelLayout$PanelState newState) {
        if (SlidingUpPanelLayout$PanelState.COLLAPSED == newState) {
            onDismiss();
        }
    }

    protected void disableSwipe(float opacity) {
        this.pullDownBar.setClickable(false);
        this.pullDownBar.setAlpha(opacity);
        this.slidingUpPanelLayout.setTouchEnabled(false);
    }

    protected void onDismiss() {
        trackDismiss();
        KeyboardUtil.hideKeyboard(this);
        if (this.thirdLevelNavigationEnabled) {
            dismissWithParentActivity();
        } else {
            supportFinishAfterTransition();
        }
    }

    protected void trackDismiss() {
        this.analyticsHelper.trackAction("Dismiss", new Map.Entry[0]);
    }

    protected void useThirdLevelAnimationsOnExit() {
        setThirdLevelEntryExitAnimations();
    }

    @Override // android.app.Activity
    public void finish() {
        if (this.shouldAnimateOnDismiss) {
            super.finish();
            overridePendingTransition(this.finishEnterAnimation, this.finishExitAnimation);
        } else {
            if (isSlidingUpPanelExpanded() && !this.thirdLevelNavigationEnabled) {
                this.slidingUpPanelLayout.setPanelState(SlidingUpPanelLayout$PanelState.COLLAPSED);
                return;
            }
            super.finish();
            if (this.thirdLevelNavigationEnabled) {
                overridePendingTransition(R$anim.do_nothing, R$anim.pull_down_to_bottom);
            } else {
                int i = R$anim.do_nothing;
                overridePendingTransition(i, i);
            }
        }
    }

    protected void onPullDownBarClick() {
        this.slidingUpPanelLayout.setPanelState(SlidingUpPanelLayout$PanelState.COLLAPSED);
    }

    protected int getLayoutResourceId() {
        return R$layout.activity_swipe_to_dismiss_base;
    }

    protected boolean isSlidingUpPanelExpanded() {
        return this.slidingUpPanelLayout.getPanelState() == SlidingUpPanelLayout$PanelState.EXPANDED;
    }

    private void checkActivityTheme() {
        TypedValue typedValue = new TypedValue();
        getTheme().resolveAttribute(R.attr.windowBackground, typedValue, true);
        if (typedValue.resourceId != R$color.transparent) {
            DLog.w("Activity Theme needs to include a transparent windowBackground", new Object[0]);
        }
        getTheme().resolveAttribute(R.attr.colorBackgroundCacheHint, typedValue, true);
        if (typedValue.string != null) {
            DLog.w("Activity Theme needs to include a null colorBackgroundCacheHint", new Object[0]);
        }
        getTheme().resolveAttribute(R.attr.windowIsTranslucent, typedValue, true);
        if (typedValue.data != 1) {
            DLog.w("Activity Theme needs to include windowIsTranslucent set to true", new Object[0]);
        }
        getTheme().resolveAttribute(R.attr.windowContentOverlay, typedValue, true);
        if (typedValue.string != null) {
            DLog.w("Activity Theme needs to include windowContentOverlay set to null", new Object[0]);
        }
    }

    private void setThirdLevelEntryExitAnimations() {
        this.finishExitAnimation = R$anim.slide_out_to_right;
        this.finishEnterAnimation = R$anim.slide_in_from_left;
        this.shouldAnimateOnDismiss = true;
    }

    private void dismissWithParentActivity() {
        Intent intent = new Intent(this, this.parentClass);
        intent.setFlags(603979776);
        startActivity(intent);
        finish();
    }

    @Override // android.app.Activity, android.view.Window.Callback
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
