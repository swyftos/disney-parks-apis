package com.disney.wdpro.support.activities;

import android.R;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.os.Parcelable;
import android.text.TextUtils;
import android.util.TypedValue;
import android.view.MotionEvent;
import android.view.View;
import com.disney.wdpro.aligator.FragmentNavigationEntry;
import com.disney.wdpro.secommerce.analytics.TrackActions;
import com.disney.wdpro.support.views.DisneySlidingUpPanelLayout;
import java.util.Map;

/* JADX INFO: loaded from: dlr-dex\classes26.dex */
@Deprecated
public class p extends com.disney.wdpro.commons.d implements DisneySlidingUpPanelLayout.d, u {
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
    private int finishExitAnimation = h70.a.pull_down_to_bottom;
    private int finishEnterAnimation = h70.a.do_nothing;

    /* JADX WARN: Multi-variable type inference failed */
    private void checkActivityTheme() {
        TypedValue typedValue = new TypedValue();
        getTheme().resolveAttribute(R.attr.windowBackground, typedValue, true);
        getTheme().resolveAttribute(R.attr.colorBackgroundCacheHint, typedValue, true);
        getTheme().resolveAttribute(R.attr.windowIsTranslucent, typedValue, true);
        getTheme().resolveAttribute(R.attr.windowContentOverlay, typedValue, true);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private void dismissWithParentActivity() {
        Intent intent = new Intent((Context) this, this.parentClass);
        intent.setFlags(603979776);
        startActivity(intent);
        finish();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$onCreate$0(View view) {
        onPullDownBarClick();
    }

    public static Intent newIntent(Context context, FragmentNavigationEntry fragmentNavigationEntry) {
        Intent intent = new Intent(context, (Class<?>) p.class);
        if (fragmentNavigationEntry != null) {
            intent.putExtra(PENDING_NAVIGATION_KEY, (Parcelable) fragmentNavigationEntry);
        }
        return intent;
    }

    private void setThirdLevelEntryExitAnimations() {
        this.finishExitAnimation = h70.a.slide_out_to_right;
        this.finishEnterAnimation = h70.a.slide_in_from_left;
        this.shouldAnimateOnDismiss = true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void announceScreenName(String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        com.disney.wdpro.facility.flex.b.E(this, str);
    }

    protected void disableSwipe(float f) {
        this.pullDownBar.setClickable(false);
        this.pullDownBar.setAlpha(f);
        this.slidingUpPanelLayout.setTouchEnabled(false);
    }

    @Override // com.disney.wdpro.support.activities.u
    public void disableTouchSlidingUpPanel(boolean z) {
        this.disableSlidingPanel = z;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        if (this.disableSlidingPanel) {
            return true;
        }
        return super/*android.app.Activity*/.dispatchTouchEvent(motionEvent);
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
            overridePendingTransition(this.finishEnterAnimation, this.finishExitAnimation);
        } else {
            if (isSlidingUpPanelExpanded() && !this.thirdLevelNavigationEnabled) {
                this.slidingUpPanelLayout.setPanelState(DisneySlidingUpPanelLayout.e.COLLAPSED);
                return;
            }
            super/*android.app.Activity*/.finish();
            if (this.thirdLevelNavigationEnabled) {
                overridePendingTransition(h70.a.do_nothing, h70.a.pull_down_to_bottom);
            } else {
                int i = h70.a.do_nothing;
                overridePendingTransition(i, i);
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    protected void focusDismissBarForAccessibility() {
        com.disney.wdpro.facility.flex.b.r(this).x(this.pullDownBar, 1000);
    }

    protected int getLayoutResourceId() {
        return h70.i.activity_swipe_to_dismiss_base;
    }

    protected boolean isSlidingUpPanelExpanded() {
        return this.slidingUpPanelLayout.getPanelState() == DisneySlidingUpPanelLayout.e.EXPANDED;
    }

    /* JADX WARN: Multi-variable type inference failed */
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(getLayoutResourceId());
        com.disney.wdpro.facility.flex.u.h(getWindow());
        checkActivityTheme();
        if (bundle == null && getIntent().hasExtra(PENDING_NAVIGATION_KEY)) {
            ((com.disney.wdpro.commons.d) this).navigator.o(getIntent().getParcelableExtra(PENDING_NAVIGATION_KEY));
        }
        if (getIntent().hasExtra(ACTIVITY_TITLE)) {
            announceScreenName(getIntent().getStringExtra(ACTIVITY_TITLE));
        }
        this.slidingUpPanelLayout = (DisneySlidingUpPanelLayout) findViewById(h70.g.sliding_layout);
        this.pullDownBar = findViewById(h70.g.img_pulldown_button);
        this.slidingUpPanelLayout.setTouchEnabled(!getIntent().getBooleanExtra(DISABLE_DRAGGING, false));
        this.slidingUpPanelLayout.setDragView(this.pullDownBar);
        this.slidingUpPanelLayout.setPanelHeight(0);
        this.slidingUpPanelLayout.u(this);
        this.pullDownBar.setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.support.activities.o
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.a.lambda$onCreate$0(view);
            }
        });
    }

    /* JADX WARN: Multi-variable type inference failed */
    protected void onDismiss() {
        trackDismiss();
        com.disney.wdpro.facility.flex.u.b(this);
        if (this.thirdLevelNavigationEnabled) {
            dismissWithParentActivity();
        } else {
            supportFinishAfterTransition();
        }
    }

    @Override // com.disney.wdpro.support.views.DisneySlidingUpPanelLayout.d
    public void onPanelSlide(View view, float f) {
    }

    @Override // com.disney.wdpro.support.views.DisneySlidingUpPanelLayout.d
    public void onPanelStateChanged(View view, DisneySlidingUpPanelLayout.e eVar, DisneySlidingUpPanelLayout.e eVar2) {
        if (DisneySlidingUpPanelLayout.e.COLLAPSED == eVar2) {
            onDismiss();
        }
    }

    protected void onPullDownBarClick() {
        this.slidingUpPanelLayout.setPanelState(DisneySlidingUpPanelLayout.e.COLLAPSED);
    }

    protected void onResume() {
        super.onResume();
        focusDismissBarForAccessibility();
    }

    protected void supportThirdLevelNavigation(Class<?> cls) {
        this.parentClass = cls;
        this.thirdLevelNavigationEnabled = true;
    }

    protected void trackDismiss() {
        ((com.disney.wdpro.commons.d) this).analyticsHelper.e(TrackActions.DISMISS_ACTION, new Map.Entry[0]);
    }

    protected void useThirdLevelAnimationsOnExit() {
        setThirdLevelEntryExitAnimations();
    }

    public static Intent newIntent(Context context, FragmentNavigationEntry fragmentNavigationEntry, boolean z) {
        Intent intentNewIntent = newIntent(context, fragmentNavigationEntry);
        intentNewIntent.putExtra(DISABLE_DRAGGING, z);
        return intentNewIntent;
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
}
