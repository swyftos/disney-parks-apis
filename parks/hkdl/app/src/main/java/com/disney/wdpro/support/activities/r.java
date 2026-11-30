package com.disney.wdpro.support.activities;

import android.os.Bundle;
import android.util.DisplayMetrics;
import android.view.View;
import android.view.ViewTreeObserver;
import android.view.accessibility.AccessibilityManager;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.core.view.q0;
import com.disney.wdpro.support.views.DisneySlidingUpPanelLayout;

/* JADX INFO: loaded from: hkdl-dex\classes9.dex */
@Deprecated
public class r extends p implements m70.a, k70.b {
    private c arrowAngleFunction;
    private View closeButton;
    private LinearLayout confirmPanel;
    private m70.b confirmPanelListener;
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
                r.this.q2();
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
            float f2 = (1.0f - ((this.slope * f) - this.zeroIntersection)) * 180.0f;
            if (f2 <= 180.0f) {
                return f2;
            }
            return 180.0f;
        }

        private c(float f) {
            float f2 = 1.0f / (1.0f - f);
            this.slope = f2;
            this.zeroIntersection = f2 * f;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void q2() {
        this.slidingUpPanelLayout.setPanelState(DisneySlidingUpPanelLayout.e.EXPANDED);
        m70.b bVar = this.confirmPanelListener;
        if (bVar != null) {
            bVar.onPanelClosed();
        }
        t2();
    }

    private void r2() {
        AccessibilityManager accessibilityManager = (AccessibilityManager) this.confirmPanel.getContext().getSystemService("accessibility");
        if (accessibilityManager.isEnabled() && accessibilityManager.isTouchExplorationEnabled()) {
            k70.c cVar = new k70.c(this);
            q0.l0(this.confirmPanelTitle, cVar);
            q0.l0(this.confirmPanelYesButton, cVar);
            q0.l0(this.confirmPanelNoButton, cVar);
            q0.l0(this.panelGoBackTouch, cVar);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void s2(View view) {
        m70.b bVar = this.confirmPanelListener;
        if (bVar != null) {
            bVar.onNoReturn();
        }
        this.shouldDismissOnConfirm = false;
        this.fromDismissPress = false;
        q2();
    }

    private void t2() {
        this.closeButton.sendAccessibilityEvent(8);
    }

    private void u2() {
        this.confirmPanel.findViewById(j70.g.confirm_panel_title).sendAccessibilityEvent(8);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private void v2() {
        LinearLayout linearLayout = (LinearLayout) findViewById(j70.g.confirm_panel);
        this.confirmPanel = linearLayout;
        this.confirmPanelTitle = (TextView) linearLayout.findViewById(j70.g.confirm_panel_title);
        this.confirmPanelYesButton = (TextView) this.confirmPanel.findViewById(j70.g.confirm_panel_yes);
        String string = getString(j70.l.confirm_panel_yes_button_text_content_description_format);
        TextView textView = this.confirmPanelYesButton;
        textView.setContentDescription(bp.m.e(string, new Object[]{textView.getText()}));
        this.confirmPanelYesButton.setOnClickListener(new b());
        View.OnClickListener onClickListener = new View.OnClickListener() { // from class: com.disney.wdpro.support.activities.q
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.a.s2(view);
            }
        };
        this.confirmPanelNoButton = (TextView) this.confirmPanel.findViewById(j70.g.confirm_panel_no);
        String string2 = getString(j70.l.confirm_panel_no_button_text_content_description_format);
        TextView textView2 = this.confirmPanelNoButton;
        textView2.setContentDescription(bp.m.e(string2, new Object[]{textView2.getText()}));
        this.confirmPanelNoButton.setOnClickListener(onClickListener);
        View viewFindViewById = findViewById(j70.g.panel_go_back_touch);
        this.panelGoBackTouch = viewFindViewById;
        viewFindViewById.setOnClickListener(onClickListener);
    }

    private void w2(boolean z) {
        this.fromBackPress = z;
        this.slidingUpPanelLayout.setPanelState(DisneySlidingUpPanelLayout.e.ANCHORED);
        m70.b bVar = this.confirmPanelListener;
        if (bVar != null) {
            bVar.onPanelOpened();
        }
    }

    @Override // com.disney.wdpro.support.activities.p
    protected void W1() {
        if (!isSlidingUpPanelExpanded()) {
            q2();
        } else if (this.confirmPanelEnabled) {
            w2(false);
        } else {
            super.W1();
        }
    }

    @Override // m70.a
    public void attachActionListener(m70.b bVar) {
        this.confirmPanelListener = bVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // m70.a
    public void changeConfirmPanelTexts(int i, int i2, int i3) {
        String string = getString(i2);
        String string2 = getString(i3);
        this.confirmPanelTitle.setText(i);
        this.confirmPanelNoButton.setText(string2);
        this.confirmPanelYesButton.setText(string);
        this.confirmPanelTitle.setContentDescription(getString(i));
        this.confirmPanelYesButton.setContentDescription(bp.m.e(getString(j70.l.confirm_panel_yes_button_text_content_description_format), new Object[]{string}));
        this.confirmPanelNoButton.setContentDescription(bp.m.e(getString(j70.l.confirm_panel_no_button_text_content_description_format), new Object[]{string2}));
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // m70.a
    public void disableConfirmPanel() {
        this.confirmPanelListener = null;
        this.confirmPanel.setVisibility(8);
        this.slidingUpPanelLayout.setPanelHeight(0);
        this.slidingUpPanelLayout.setCoveredFadeColor(this.defaultFadeColorRes);
        this.slidingUpPanelLayout.setShadowHeight(getResources().getDimensionPixelSize(j70.d.sliding_panel_shadow_height_without_return_panel));
        this.slidingUpPanelLayout.setBackgroundColor(androidx.core.content.a.getColor(getApplicationContext(), j70.c.transparent));
        this.slidingUpPanelLayout.setReturnToAnchorEnabled(false);
        this.slidingUpPanelLayout.setParallaxOffset(getResources().getDimensionPixelSize(j70.d.sliding_panel_offset));
        this.confirmPanelEnabled = false;
        preventBackPress(false);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // m70.a
    public void enableConfirmPanel() {
        this.confirmPanelEnabled = true;
        preventBackPress(true);
        if (this.slidingUpPanelLayout.getCurrentParallaxOffset() != 0) {
            this.confirmPanel.setTranslationY(getResources().getDimensionPixelSize(j70.d.sliding_panel_offset));
        }
        this.slidingUpPanelLayout.setParallaxOffset(0);
        this.confirmPanel.setVisibility(0);
        this.confirmPanel.getViewTreeObserver().addOnGlobalLayoutListener(new a());
        this.slidingUpPanelLayout.setPanelHeight(0);
        this.slidingUpPanelLayout.setReturnToAnchorEnabled(true);
        this.slidingUpPanelLayout.setShadowHeight(0);
        this.slidingUpPanelLayout.setCoveredFadeColor(androidx.core.content.a.getColor(getApplicationContext(), j70.c.transparent));
        this.slidingUpPanelLayout.setBackgroundColor(androidx.core.content.a.getColor(getApplicationContext(), j70.c.panel_gray));
        r2();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.disney.wdpro.support.activities.p
    public void finish() {
        if (!this.confirmPanelEnabled) {
            super.finish();
        } else if (isSlidingUpPanelExpanded()) {
            w2(this.fromBackPress);
        } else {
            super.finish();
            overridePendingTransition(j70.a.do_nothing, j70.a.pull_down_to_bottom);
        }
    }

    @Override // k70.b
    public void focusView(View view) {
        view.sendAccessibilityEvent(8);
    }

    public void onBackPressed() {
        if (!isSlidingUpPanelExpanded()) {
            this.fromDismissPress = false;
            this.shouldDismissOnConfirm = false;
            q2();
            return;
        }
        if (this.confirmPanelEnabled && this.preventBackPressWithConfirmPanel) {
            w2(true);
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
        v2();
        getResources();
        this.defaultFadeColorRes = androidx.core.content.a.getColor(getApplicationContext(), j70.c.default_color_fade_out);
        this.pullDownImage = (ImageView) findViewById(j70.g.pulldown_image);
        this.closeButton = findViewById(j70.g.img_pulldown_button);
        if (bundle != null) {
            this.confirmPanelEnabled = bundle.getBoolean("SwipeToDismissActivity.ConfirmPanelEnabled", false);
            this.preventBackPressWithConfirmPanel = bundle.getBoolean("SwipeToDismissActivity.PreventBackPress", false);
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
            w2(true);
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
            u2();
            this.panelGoBackTouch.setVisibility(0);
        }
    }

    protected void onSaveInstanceState(Bundle bundle) {
        super.onSaveInstanceState(bundle);
        bundle.putBoolean("SwipeToDismissActivity.ConfirmPanelEnabled", this.confirmPanelEnabled);
        bundle.putBoolean("SwipeToDismissActivity.PreventBackPress", this.preventBackPressWithConfirmPanel);
    }

    @Override // m70.a
    public void preventBackPress(boolean z) {
        this.preventBackPressWithConfirmPanel = z;
    }
}
