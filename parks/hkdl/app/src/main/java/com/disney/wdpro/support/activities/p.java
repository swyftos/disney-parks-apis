package com.disney.wdpro.support.activities;

import android.R;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.TypedValue;
import android.view.MotionEvent;
import android.view.View;
import com.disney.wdpro.profile_ui.AnalyticsConstants;
import com.disney.wdpro.support.views.DisneySlidingUpPanelLayout;
import java.util.Map;

/* JADX INFO: loaded from: hkdl-dex\classes9.dex */
@Deprecated
public class p extends com.disney.wdpro.commons.d implements DisneySlidingUpPanelLayout.d, u {
    protected boolean disableSlidingPanel;
    private Class<?> parentClass;
    protected View pullDownBar;
    protected boolean shouldAnimateOnDismiss;
    protected DisneySlidingUpPanelLayout slidingUpPanelLayout;
    protected boolean thirdLevelNavigationEnabled;
    private int finishExitAnimation = j70.a.pull_down_to_bottom;
    private int finishEnterAnimation = j70.a.do_nothing;

    /* JADX WARN: Multi-variable type inference failed */
    private void S1() {
        TypedValue typedValue = new TypedValue();
        getTheme().resolveAttribute(R.attr.windowBackground, typedValue, true);
        getTheme().resolveAttribute(R.attr.colorBackgroundCacheHint, typedValue, true);
        getTheme().resolveAttribute(R.attr.windowIsTranslucent, typedValue, true);
        getTheme().resolveAttribute(R.attr.windowContentOverlay, typedValue, true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void U1(View view) {
        W1();
    }

    /* JADX WARN: Multi-variable type inference failed */
    private void dismissWithParentActivity() {
        Intent intent = new Intent((Context) this, this.parentClass);
        intent.setFlags(603979776);
        startActivity(intent);
        finish();
    }

    private void setThirdLevelEntryExitAnimations() {
        this.finishExitAnimation = j70.a.slide_out_to_right;
        this.finishEnterAnimation = j70.a.slide_in_from_left;
        this.shouldAnimateOnDismiss = true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    protected void T1() {
        v80.b.k(this).p(this.pullDownBar, 1000);
    }

    protected void W1() {
        this.slidingUpPanelLayout.setPanelState(DisneySlidingUpPanelLayout.e.COLLAPSED);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void announceScreenName(String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        v80.b.w(this, str);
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
                overridePendingTransition(j70.a.do_nothing, j70.a.pull_down_to_bottom);
            } else {
                int i = j70.a.do_nothing;
                overridePendingTransition(i, i);
            }
        }
    }

    protected int getLayoutResourceId() {
        return j70.i.activity_swipe_to_dismiss_base;
    }

    protected boolean isSlidingUpPanelExpanded() {
        return this.slidingUpPanelLayout.getPanelState() == DisneySlidingUpPanelLayout.e.EXPANDED;
    }

    /* JADX WARN: Multi-variable type inference failed */
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(getLayoutResourceId());
        v80.s.h(getWindow());
        S1();
        if (bundle == null && getIntent().hasExtra("SwipeToDismissActivity.PendingNavigation")) {
            ((com.disney.wdpro.commons.d) this).navigator.o(getIntent().getParcelableExtra("SwipeToDismissActivity.PendingNavigation"));
        }
        if (getIntent().hasExtra("SwipeToDismissActivity.ActivityTitle")) {
            announceScreenName(getIntent().getStringExtra("SwipeToDismissActivity.ActivityTitle"));
        }
        this.slidingUpPanelLayout = (DisneySlidingUpPanelLayout) findViewById(j70.g.sliding_layout);
        this.pullDownBar = findViewById(j70.g.img_pulldown_button);
        this.slidingUpPanelLayout.setTouchEnabled(!getIntent().getBooleanExtra("SwipeToDismissActivity.DisableDragging", false));
        this.slidingUpPanelLayout.setDragView(this.pullDownBar);
        this.slidingUpPanelLayout.setPanelHeight(0);
        this.slidingUpPanelLayout.u(this);
        this.pullDownBar.setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.support.activities.o
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.a.U1(view);
            }
        });
    }

    /* JADX WARN: Multi-variable type inference failed */
    protected void onDismiss() {
        trackDismiss();
        v80.s.b(this);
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

    protected void onResume() {
        super.onResume();
        T1();
    }

    protected void trackDismiss() {
        ((com.disney.wdpro.commons.d) this).analyticsHelper.e(AnalyticsConstants.ACTION_DISMISS, new Map.Entry[0]);
    }

    protected void useThirdLevelAnimationsOnExit() {
        setThirdLevelEntryExitAnimations();
    }
}
