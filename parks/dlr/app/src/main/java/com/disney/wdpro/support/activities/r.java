package com.disney.wdpro.support.activities;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.os.Parcelable;
import android.util.DisplayMetrics;
import android.view.View;
import android.view.ViewTreeObserver;
import android.view.accessibility.AccessibilityManager;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.core.view.r0;
import com.disney.wdpro.aligator.FragmentNavigationEntry;
import com.disney.wdpro.support.views.DisneySlidingUpPanelLayout;

/* JADX INFO: loaded from: dlr-dex\classes26.dex */
@Deprecated
public class r extends p implements j70.a, com.disney.wdpro.support.accessibility.b {
    protected static final String CONFIRM_PANEL_ENABLED = "SwipeToDismissActivity.ConfirmPanelEnabled";
    protected static final float DEGREE_180 = 180.0f;
    protected static final String PREVENT_BACK_PRESS = "SwipeToDismissActivity.PreventBackPress";
    private c arrowAngleFunction;
    private View closeButton;
    private LinearLayout confirmPanel;
    private j70.b confirmPanelListener;
    private TextView confirmPanelNoButton;
    private TextView confirmPanelTitle;
    private TextView confirmPanelYesButton;
    private int defaultFadeColorRes;
    private boolean fromDismissPress;
    private View panelGoBackTouch;
    private ImageView pullDownImage;
    private boolean shouldDismissOnConfirm;
    private boolean confirmPanelEnabled = false;
    private boolean fromBackPress = false;
    private boolean preventBackPressWithConfirmPanel = false;
    private float anchorPoint = 0.0f;

    class a implements ViewTreeObserver.OnGlobalLayoutListener {
        a() {
        }

        @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
        public void onGlobalLayout() {
            DisplayMetrics displayMetrics = r.this.getResources().getDisplayMetrics();
            r rVar = r.this;
            rVar.anchorPoint = (displayMetrics.heightPixels - rVar.confirmPanel.getMeasuredHeight()) / displayMetrics.heightPixels;
            r rVar2 = r.this;
            rVar2.arrowAngleFunction = new c(rVar2.anchorPoint);
            r.this.confirmPanel.getViewTreeObserver().removeOnGlobalLayoutListener(this);
            r rVar3 = r.this;
            rVar3.slidingUpPanelLayout.setAnchorPoint(rVar3.anchorPoint);
        }
    }

    class b implements View.OnClickListener {

        class a implements DisneySlidingUpPanelLayout.d {
            a() {
            }

            @Override // com.disney.wdpro.support.views.DisneySlidingUpPanelLayout.d
            public void onPanelSlide(View view, float f) {
            }

            @Override // com.disney.wdpro.support.views.DisneySlidingUpPanelLayout.d
            public void onPanelStateChanged(View view, DisneySlidingUpPanelLayout.e eVar, DisneySlidingUpPanelLayout.e eVar2) {
                if (DisneySlidingUpPanelLayout.e.EXPANDED == eVar2) {
                    r.this.getSupportFragmentManager().l1();
                    r.this.slidingUpPanelLayout.M(this);
                }
            }
        }

        b() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (r.this.confirmPanelListener != null) {
                r.this.confirmPanelListener.onYesCancel();
            }
            if (r.this.fromDismissPress) {
                r.this.shouldDismissOnConfirm = true;
                r.this.confirmPanelEnabled = false;
                r.this.onDismiss();
                return;
            }
            if (r.this.fromBackPress && r.this.getSupportFragmentManager().x0() != 0) {
                r.this.slidingUpPanelLayout.u(new a());
                r.this.hideConfirmPanel();
                return;
            }
            if (r.this.fromBackPress) {
                r rVar = r.this;
                if (rVar.thirdLevelNavigationEnabled || rVar.shouldAnimateOnDismiss) {
                    rVar.useThirdLevelAnimationsOnExit();
                    r.this.confirmPanelEnabled = false;
                    r.this.finish();
                    return;
                }
            }
            r.this.shouldDismissOnConfirm = true;
            r.this.onDismiss();
        }
    }

    private static class c {
        private float slope;
        private float zeroIntersection;

        /* JADX INFO: Access modifiers changed from: private */
        public float b(float f) {
            float f2 = (1.0f - ((this.slope * f) - this.zeroIntersection)) * r.DEGREE_180;
            return f2 <= r.DEGREE_180 ? f2 : r.DEGREE_180;
        }

        private c(float f) {
            float f2 = 1.0f / (1.0f - f);
            this.slope = f2;
            this.zeroIntersection = f2 * f;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void hideConfirmPanel() {
        this.slidingUpPanelLayout.setPanelState(DisneySlidingUpPanelLayout.e.EXPANDED);
        j70.b bVar = this.confirmPanelListener;
        if (bVar != null) {
            bVar.onPanelClosed();
        }
        setAccessibilityFocusCloseButton();
    }

    private void initAccessibility() {
        AccessibilityManager accessibilityManager = (AccessibilityManager) this.confirmPanel.getContext().getSystemService("accessibility");
        if (accessibilityManager.isEnabled() && accessibilityManager.isTouchExplorationEnabled()) {
            com.disney.wdpro.support.accessibility.c cVar = new com.disney.wdpro.support.accessibility.c(this);
            r0.n0(this.confirmPanelTitle, cVar);
            r0.n0(this.confirmPanelYesButton, cVar);
            r0.n0(this.confirmPanelNoButton, cVar);
            r0.n0(this.panelGoBackTouch, cVar);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$setUpConfirmPanel$0(View view) {
        j70.b bVar = this.confirmPanelListener;
        if (bVar != null) {
            bVar.onNoReturn();
        }
        this.shouldDismissOnConfirm = false;
        this.fromDismissPress = false;
        hideConfirmPanel();
    }

    public static Intent newIntent(Context context, FragmentNavigationEntry fragmentNavigationEntry) {
        Intent intent = new Intent(context, (Class<?>) r.class);
        if (fragmentNavigationEntry != null) {
            intent.putExtra("SwipeToDismissActivity.PendingNavigation", (Parcelable) fragmentNavigationEntry);
        }
        return intent;
    }

    private void setAccessibilityFocusCloseButton() {
        this.closeButton.sendAccessibilityEvent(8);
    }

    private void setAccessibilityFocusReturnConfirm() {
        this.confirmPanel.findViewById(h70.g.confirm_panel_title).sendAccessibilityEvent(8);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private void setUpConfirmPanel() {
        LinearLayout linearLayout = (LinearLayout) findViewById(h70.g.confirm_panel);
        this.confirmPanel = linearLayout;
        this.confirmPanelTitle = (TextView) linearLayout.findViewById(h70.g.confirm_panel_title);
        this.confirmPanelYesButton = (TextView) this.confirmPanel.findViewById(h70.g.confirm_panel_yes);
        String string = getString(h70.l.confirm_panel_yes_button_text_content_description_format);
        TextView textView = this.confirmPanelYesButton;
        textView.setContentDescription(com.disney.wdpro.commons.utils.m.e(string, new Object[]{textView.getText()}));
        this.confirmPanelYesButton.setOnClickListener(new b());
        View.OnClickListener onClickListener = new View.OnClickListener() { // from class: com.disney.wdpro.support.activities.q
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.a.lambda$setUpConfirmPanel$0(view);
            }
        };
        this.confirmPanelNoButton = (TextView) this.confirmPanel.findViewById(h70.g.confirm_panel_no);
        String string2 = getString(h70.l.confirm_panel_no_button_text_content_description_format);
        TextView textView2 = this.confirmPanelNoButton;
        textView2.setContentDescription(com.disney.wdpro.commons.utils.m.e(string2, new Object[]{textView2.getText()}));
        this.confirmPanelNoButton.setOnClickListener(onClickListener);
        View viewFindViewById = findViewById(h70.g.panel_go_back_touch);
        this.panelGoBackTouch = viewFindViewById;
        viewFindViewById.setOnClickListener(onClickListener);
    }

    private void showConfirmPanel(boolean z) {
        this.fromBackPress = z;
        this.slidingUpPanelLayout.setPanelState(DisneySlidingUpPanelLayout.e.ANCHORED);
        j70.b bVar = this.confirmPanelListener;
        if (bVar != null) {
            bVar.onPanelOpened();
        }
    }

    @Override // j70.a
    public void attachActionListener(j70.b bVar) {
        this.confirmPanelListener = bVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // j70.a
    public void changeConfirmPanelTexts(int i, int i2, int i3) {
        String string = getString(i2);
        String string2 = getString(i3);
        this.confirmPanelTitle.setText(i);
        this.confirmPanelNoButton.setText(string2);
        this.confirmPanelYesButton.setText(string);
        this.confirmPanelTitle.setContentDescription(getString(i));
        this.confirmPanelYesButton.setContentDescription(com.disney.wdpro.commons.utils.m.e(getString(h70.l.confirm_panel_yes_button_text_content_description_format), new Object[]{string}));
        this.confirmPanelNoButton.setContentDescription(com.disney.wdpro.commons.utils.m.e(getString(h70.l.confirm_panel_no_button_text_content_description_format), new Object[]{string2}));
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // j70.a
    public void disableConfirmPanel() {
        this.confirmPanelListener = null;
        this.confirmPanel.setVisibility(8);
        this.slidingUpPanelLayout.setPanelHeight(0);
        this.slidingUpPanelLayout.setCoveredFadeColor(this.defaultFadeColorRes);
        this.slidingUpPanelLayout.setShadowHeight(getResources().getDimensionPixelSize(h70.d.sliding_panel_shadow_height_without_return_panel));
        this.slidingUpPanelLayout.setBackgroundColor(androidx.core.content.a.getColor(getApplicationContext(), h70.c.transparent));
        this.slidingUpPanelLayout.setReturnToAnchorEnabled(false);
        this.slidingUpPanelLayout.setParallaxOffset(getResources().getDimensionPixelSize(h70.d.sliding_panel_offset));
        this.confirmPanelEnabled = false;
        preventBackPress(false);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // j70.a
    public void enableConfirmPanel() {
        this.confirmPanelEnabled = true;
        preventBackPress(true);
        if (this.slidingUpPanelLayout.getCurrentParallaxOffset() != 0) {
            this.confirmPanel.setTranslationY(getResources().getDimensionPixelSize(h70.d.sliding_panel_offset));
        }
        this.slidingUpPanelLayout.setParallaxOffset(0);
        this.confirmPanel.setVisibility(0);
        this.confirmPanel.getViewTreeObserver().addOnGlobalLayoutListener(new a());
        this.slidingUpPanelLayout.setPanelHeight(0);
        this.slidingUpPanelLayout.setReturnToAnchorEnabled(true);
        this.slidingUpPanelLayout.setShadowHeight(0);
        this.slidingUpPanelLayout.setCoveredFadeColor(androidx.core.content.a.getColor(getApplicationContext(), h70.c.transparent));
        this.slidingUpPanelLayout.setBackgroundColor(androidx.core.content.a.getColor(getApplicationContext(), h70.c.panel_gray));
        initAccessibility();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.disney.wdpro.support.activities.p
    public void finish() {
        if (!this.confirmPanelEnabled) {
            super.finish();
        } else if (isSlidingUpPanelExpanded()) {
            showConfirmPanel(this.fromBackPress);
        } else {
            super.finish();
            overridePendingTransition(h70.a.do_nothing, h70.a.pull_down_to_bottom);
        }
    }

    @Override // com.disney.wdpro.support.accessibility.b
    public void focusView(View view) {
        view.sendAccessibilityEvent(8);
    }

    public DisneySlidingUpPanelLayout getDisneySlidingUpPanelLayout() {
        return this.slidingUpPanelLayout;
    }

    public void onBackPressed() {
        if (!isSlidingUpPanelExpanded()) {
            this.fromDismissPress = false;
            this.shouldDismissOnConfirm = false;
            hideConfirmPanel();
            return;
        }
        if (this.confirmPanelEnabled && this.preventBackPressWithConfirmPanel) {
            showConfirmPanel(true);
            return;
        }
        if (getSupportFragmentManager().l1()) {
            return;
        }
        if (!this.thirdLevelNavigationEnabled && !this.shouldAnimateOnDismiss) {
            disableConfirmPanel();
            this.slidingUpPanelLayout.setPanelState(DisneySlidingUpPanelLayout.e.COLLAPSED);
            onDismiss();
        } else {
            useThirdLevelAnimationsOnExit();
            disableConfirmPanel();
            this.fromBackPress = true;
            super/*androidx.activity.s*/.onBackPressed();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.disney.wdpro.support.activities.p
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setUpConfirmPanel();
        getResources();
        this.defaultFadeColorRes = androidx.core.content.a.getColor(getApplicationContext(), h70.c.default_color_fade_out);
        this.pullDownImage = (ImageView) findViewById(h70.g.pulldown_image);
        this.closeButton = findViewById(h70.g.img_pulldown_button);
        if (bundle != null) {
            this.confirmPanelEnabled = bundle.getBoolean(CONFIRM_PANEL_ENABLED, false);
            this.preventBackPressWithConfirmPanel = bundle.getBoolean(PREVENT_BACK_PRESS, false);
        }
        if (this.confirmPanelEnabled) {
            enableConfirmPanel();
            preventBackPress(this.preventBackPressWithConfirmPanel);
        }
    }

    @Override // com.disney.wdpro.support.activities.p
    protected void onDismiss() {
        this.fromDismissPress = true;
        if (!this.confirmPanelEnabled || this.shouldDismissOnConfirm) {
            super.onDismiss();
        } else {
            showConfirmPanel(true);
        }
    }

    @Override // com.disney.wdpro.support.activities.p, com.disney.wdpro.support.views.DisneySlidingUpPanelLayout.d
    public void onPanelSlide(View view, float f) {
        if (this.confirmPanelEnabled) {
            if (f > 0.0f) {
                this.confirmPanel.setVisibility(0);
            }
            c cVar = this.arrowAngleFunction;
            if (cVar != null) {
                this.pullDownImage.setRotation(cVar.b(f));
            }
        }
    }

    @Override // com.disney.wdpro.support.activities.p, com.disney.wdpro.support.views.DisneySlidingUpPanelLayout.d
    public void onPanelStateChanged(View view, DisneySlidingUpPanelLayout.e eVar, DisneySlidingUpPanelLayout.e eVar2) {
        if (DisneySlidingUpPanelLayout.e.EXPANDED == eVar2) {
            this.confirmPanel.setVisibility(8);
            this.panelGoBackTouch.setVisibility(8);
            this.fromBackPress = false;
        } else if (DisneySlidingUpPanelLayout.e.ANCHORED != eVar2) {
            super.onPanelStateChanged(view, eVar, eVar2);
        } else if (!this.confirmPanelEnabled) {
            super.onPanelStateChanged(view, eVar, eVar2);
        } else {
            setAccessibilityFocusReturnConfirm();
            this.panelGoBackTouch.setVisibility(0);
        }
    }

    @Override // com.disney.wdpro.support.activities.p
    protected void onPullDownBarClick() {
        if (!isSlidingUpPanelExpanded()) {
            hideConfirmPanel();
        } else if (this.confirmPanelEnabled) {
            showConfirmPanel(false);
        } else {
            super.onPullDownBarClick();
        }
    }

    protected void onSaveInstanceState(Bundle bundle) {
        super.onSaveInstanceState(bundle);
        bundle.putBoolean(CONFIRM_PANEL_ENABLED, this.confirmPanelEnabled);
        bundle.putBoolean(PREVENT_BACK_PRESS, this.preventBackPressWithConfirmPanel);
    }

    @Override // j70.a
    public void preventBackPress(boolean z) {
        this.preventBackPressWithConfirmPanel = z;
    }

    public static Intent newIntent(Context context, FragmentNavigationEntry fragmentNavigationEntry, boolean z) {
        Intent intentNewIntent = newIntent(context, fragmentNavigationEntry);
        intentNewIntent.putExtra("SwipeToDismissActivity.DisableDragging", z);
        return intentNewIntent;
    }

    public static Intent newIntent(Context context, FragmentNavigationEntry fragmentNavigationEntry, String str) {
        Intent intentNewIntent = newIntent(context, fragmentNavigationEntry);
        intentNewIntent.putExtra("SwipeToDismissActivity.ActivityTitle", str);
        return intentNewIntent;
    }

    public static Intent newIntent(Context context, FragmentNavigationEntry fragmentNavigationEntry, String str, boolean z) {
        Intent intentNewIntent = newIntent(context, fragmentNavigationEntry, z);
        intentNewIntent.putExtra("SwipeToDismissActivity.ActivityTitle", str);
        return intentNewIntent;
    }
}
