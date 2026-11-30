package com.disney.wdpro.support.activities;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.view.ViewTreeObserver;
import android.view.accessibility.AccessibilityManager;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.core.view.ViewCompat;
import com.disney.wdpro.aligator.FragmentNavigationEntry;
import com.disney.wdpro.hybrid_framework.bridge.HybridConstant;
import com.disney.wdpro.support.R;
import com.disney.wdpro.support.accessibility.ConfirmPanelAccessibilityActions;
import com.disney.wdpro.support.accessibility.ConfirmPanelAccessibilityDelegate;
import com.disney.wdpro.support.activities.confirm_panel.ConfirmPanelConfiguration;
import com.disney.wdpro.support.activities.confirm_panel.ConfirmPanelListener;
import com.disney.wdpro.support.util.AndroidVersionUtil;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.sensorsdata.analytics.android.autotrack.aop.SensorsDataAutoTrackHelper;
import com.sensorsdata.analytics.android.sdk.SensorsDataInstrumented;
import com.sothree.slidinguppanel.SlidingUpPanelLayout;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes4.dex */
public class SwipeToDismissWithConfirmPanelActivity extends SwipeToDismissActivity implements ConfirmPanelConfiguration, ConfirmPanelAccessibilityActions {
    protected static final String CONFIRM_PANEL_ENABLED = "SwipeToDismissActivity.PendingNavigation";
    protected static final float DEGREE_180 = 180.0f;
    protected static final String PREVENT_BACK_PRESS = "SwipeToDismissActivity.PendingNavigation";
    private View closeButton;
    private LinearLayout confirmPanel;
    private ConfirmPanelListener confirmPanelListener;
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

    private float getAngle(float f) {
        float f2 = (1.0f - f) * DEGREE_180;
        return f2 <= DEGREE_180 ? f2 : DEGREE_180;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void hideConfirmPanel() {
        this.slidingUpPanelLayout.setPanelState(SlidingUpPanelLayout.PanelState.EXPANDED);
        ConfirmPanelListener confirmPanelListener = this.confirmPanelListener;
        if (confirmPanelListener != null) {
            confirmPanelListener.onPanelClosed();
        }
        setAccessibilityFocusCloseButton();
    }

    private void initAccessibility() {
        AccessibilityManager accessibilityManager = (AccessibilityManager) this.confirmPanel.getContext().getSystemService("accessibility");
        if (accessibilityManager.isEnabled() && accessibilityManager.isTouchExplorationEnabled()) {
            ConfirmPanelAccessibilityDelegate confirmPanelAccessibilityDelegate = new ConfirmPanelAccessibilityDelegate(this);
            ViewCompat.setAccessibilityDelegate(this.confirmPanelTitle, confirmPanelAccessibilityDelegate);
            ViewCompat.setAccessibilityDelegate(this.confirmPanelYesButton, confirmPanelAccessibilityDelegate);
            ViewCompat.setAccessibilityDelegate(this.confirmPanelNoButton, confirmPanelAccessibilityDelegate);
            ViewCompat.setAccessibilityDelegate(this.closeButton, confirmPanelAccessibilityDelegate);
            ViewCompat.setAccessibilityDelegate(this.panelGoBackTouch, confirmPanelAccessibilityDelegate);
        }
    }

    public static Intent newIntent(Context context, FragmentNavigationEntry fragmentNavigationEntry) {
        Intent intent = new Intent(context, (Class<?>) SwipeToDismissWithConfirmPanelActivity.class);
        if (fragmentNavigationEntry != null) {
            intent.putExtra(HybridConstant.HYBRID_PANEL_KEY, fragmentNavigationEntry);
        }
        return intent;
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

    public static Intent newIntent(Context context, FragmentNavigationEntry fragmentNavigationEntry, boolean z) {
        Intent intentNewIntent = newIntent(context, fragmentNavigationEntry);
        intentNewIntent.putExtra("SwipeToDismissActivity.DisableDragging", z);
        return intentNewIntent;
    }

    private void setAccessibilityFocusCloseButton() {
        this.closeButton.sendAccessibilityEvent(8);
    }

    private void setAccessibilityFocusReturnConfirm() {
        this.confirmPanel.findViewById(R.id.confirm_panel_title).sendAccessibilityEvent(8);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private void setUpConfirmPanel() {
        LinearLayout linearLayout = (LinearLayout) findViewById(R.id.confirm_panel);
        this.confirmPanel = linearLayout;
        this.confirmPanelTitle = (TextView) linearLayout.findViewById(R.id.confirm_panel_title);
        TextView textView = (TextView) this.confirmPanel.findViewById(R.id.confirm_panel_yes);
        this.confirmPanelYesButton = textView;
        textView.setContentDescription(getString(R.string.confirm_panel_yes_button_text_content_description_format, textView.getText()));
        this.confirmPanelYesButton.setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.support.activities.SwipeToDismissWithConfirmPanelActivity.2
            /* JADX WARN: Code duplicated, block: B:19:0x0071  */
            @Override // android.view.View.OnClickListener
            @SensorsDataInstrumented
            public void onClick(View view) {
                NBSActionInstrumentation.onClickEventEnter(view);
                if (SwipeToDismissWithConfirmPanelActivity.this.confirmPanelListener != null) {
                    SwipeToDismissWithConfirmPanelActivity.this.confirmPanelListener.onYesCancel();
                }
                if (SwipeToDismissWithConfirmPanelActivity.this.fromDismissPress) {
                    SwipeToDismissWithConfirmPanelActivity.this.shouldDismissOnConfirm = true;
                    SwipeToDismissWithConfirmPanelActivity.this.confirmPanelEnabled = false;
                    SwipeToDismissWithConfirmPanelActivity.this.onDismiss();
                } else if (SwipeToDismissWithConfirmPanelActivity.this.fromBackPress && SwipeToDismissWithConfirmPanelActivity.this.getSupportFragmentManager().getBackStackEntryCount() != 0) {
                    SwipeToDismissWithConfirmPanelActivity.this.slidingUpPanelLayout.addPanelSlideListener(new SlidingUpPanelLayout.PanelSlideListener() { // from class: com.disney.wdpro.support.activities.SwipeToDismissWithConfirmPanelActivity.2.1
                        @Override // com.sothree.slidinguppanel.SlidingUpPanelLayout.PanelSlideListener
                        public void onPanelSlide(View view2, float f) {
                        }

                        @Override // com.sothree.slidinguppanel.SlidingUpPanelLayout.PanelSlideListener
                        public void onPanelStateChanged(View view2, SlidingUpPanelLayout.PanelState panelState, SlidingUpPanelLayout.PanelState panelState2) {
                            if (SlidingUpPanelLayout.PanelState.EXPANDED == panelState2) {
                                SwipeToDismissWithConfirmPanelActivity.this.getSupportFragmentManager().popBackStackImmediate();
                                SwipeToDismissWithConfirmPanelActivity.this.slidingUpPanelLayout.removePanelSlideListener(this);
                            }
                        }
                    });
                    SwipeToDismissWithConfirmPanelActivity.this.hideConfirmPanel();
                } else if (SwipeToDismissWithConfirmPanelActivity.this.fromBackPress) {
                    SwipeToDismissWithConfirmPanelActivity swipeToDismissWithConfirmPanelActivity = SwipeToDismissWithConfirmPanelActivity.this;
                    if (swipeToDismissWithConfirmPanelActivity.thirdLevelNavigationEnabled) {
                        swipeToDismissWithConfirmPanelActivity.useThirdLevelAnimationsOnExit();
                        SwipeToDismissWithConfirmPanelActivity.this.confirmPanelEnabled = false;
                        SwipeToDismissWithConfirmPanelActivity.this.finish();
                    } else {
                        SwipeToDismissWithConfirmPanelActivity.this.shouldDismissOnConfirm = true;
                        SwipeToDismissWithConfirmPanelActivity.this.onDismiss();
                    }
                } else {
                    SwipeToDismissWithConfirmPanelActivity.this.shouldDismissOnConfirm = true;
                    SwipeToDismissWithConfirmPanelActivity.this.onDismiss();
                }
                SensorsDataAutoTrackHelper.trackViewOnClick(view);
                NBSActionInstrumentation.onClickEventExit();
            }
        });
        View.OnClickListener onClickListener = new View.OnClickListener() { // from class: com.disney.wdpro.support.activities.SwipeToDismissWithConfirmPanelActivity.3
            @Override // android.view.View.OnClickListener
            @SensorsDataInstrumented
            public void onClick(View view) {
                NBSActionInstrumentation.onClickEventEnter(view);
                if (SwipeToDismissWithConfirmPanelActivity.this.confirmPanelListener != null) {
                    SwipeToDismissWithConfirmPanelActivity.this.confirmPanelListener.onNoReturn();
                }
                SwipeToDismissWithConfirmPanelActivity.this.shouldDismissOnConfirm = false;
                SwipeToDismissWithConfirmPanelActivity.this.fromDismissPress = false;
                SwipeToDismissWithConfirmPanelActivity.this.hideConfirmPanel();
                SensorsDataAutoTrackHelper.trackViewOnClick(view);
                NBSActionInstrumentation.onClickEventExit();
            }
        };
        TextView textView2 = (TextView) this.confirmPanel.findViewById(R.id.confirm_panel_no);
        this.confirmPanelNoButton = textView2;
        textView2.setContentDescription(getString(R.string.confirm_panel_no_button_text_content_description_format, textView2.getText()));
        this.confirmPanelNoButton.setOnClickListener(onClickListener);
        View viewFindViewById = findViewById(R.id.panel_go_back_touch);
        this.panelGoBackTouch = viewFindViewById;
        viewFindViewById.setOnClickListener(onClickListener);
    }

    private void showConfirmPanel(boolean z) {
        this.fromBackPress = z;
        this.slidingUpPanelLayout.setPanelState(SlidingUpPanelLayout.PanelState.COLLAPSED);
        ConfirmPanelListener confirmPanelListener = this.confirmPanelListener;
        if (confirmPanelListener != null) {
            confirmPanelListener.onPanelOpened();
        }
    }

    @Override // com.disney.wdpro.support.activities.confirm_panel.ConfirmPanelConfiguration
    public void attachActionListener(ConfirmPanelListener confirmPanelListener) {
        this.confirmPanelListener = confirmPanelListener;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.disney.wdpro.support.activities.confirm_panel.ConfirmPanelConfiguration
    public void changeConfirmPanelTexts(int i, int i2, int i3) {
        String string = getString(i2);
        String string2 = getString(i3);
        this.confirmPanelTitle.setText(i);
        this.confirmPanelNoButton.setText(string2);
        this.confirmPanelYesButton.setText(string);
        this.confirmPanelTitle.setContentDescription(getString(i));
        this.confirmPanelYesButton.setContentDescription(getString(R.string.confirm_panel_yes_button_text_content_description_format, string));
        this.confirmPanelNoButton.setContentDescription(getString(R.string.confirm_panel_no_button_text_content_description_format, string2));
    }

    @Override // com.disney.wdpro.support.activities.confirm_panel.ConfirmPanelConfiguration
    public void disableConfirmPanel() {
        this.confirmPanelListener = null;
        this.confirmPanel.setVisibility(8);
        this.slidingUpPanelLayout.setPanelHeight(0);
        this.slidingUpPanelLayout.setCoveredFadeColor(this.defaultFadeColorRes);
        this.slidingUpPanelLayout.setShadowHeight(getResources().getDimensionPixelSize(R.dimen.sliding_panel_shadow_height_without_return_panel));
        this.slidingUpPanelLayout.setBackgroundColor(getResources().getColor(R.color.transparent));
        this.confirmPanelEnabled = false;
        preventBackPress(false);
    }

    @Override // com.disney.wdpro.support.activities.confirm_panel.ConfirmPanelConfiguration
    public void enableConfirmPanel() {
        this.confirmPanelEnabled = true;
        preventBackPress(true);
        this.confirmPanel.setVisibility(0);
        this.confirmPanel.getViewTreeObserver().addOnGlobalLayoutListener(new ViewTreeObserver.OnGlobalLayoutListener() { // from class: com.disney.wdpro.support.activities.SwipeToDismissWithConfirmPanelActivity.1
            @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
            public void onGlobalLayout() {
                int measuredHeight = SwipeToDismissWithConfirmPanelActivity.this.getResources().getDisplayMetrics().heightPixels - SwipeToDismissWithConfirmPanelActivity.this.confirmPanel.getMeasuredHeight();
                SwipeToDismissWithConfirmPanelActivity.this.confirmPanel.getViewTreeObserver().removeOnGlobalLayoutListener(this);
                SwipeToDismissWithConfirmPanelActivity.this.slidingUpPanelLayout.setPanelHeight(measuredHeight);
            }
        });
        this.slidingUpPanelLayout.setShadowHeight(0);
        this.slidingUpPanelLayout.setCoveredFadeColor(getResources().getColor(R.color.transparent));
        this.slidingUpPanelLayout.setBackgroundColor(getResources().getColor(R.color.panel_gray));
        initAccessibility();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.disney.wdpro.support.activities.SwipeToDismissActivity
    public void finish() {
        if (!this.confirmPanelEnabled) {
            super.finish();
            return;
        }
        if (isSlidingUpPanelExpanded()) {
            showConfirmPanel(this.fromBackPress);
            return;
        }
        super.finish();
        if (AndroidVersionUtil.isLollipopOrAbove()) {
            overridePendingTransition(R.anim.do_nothing, R.anim.pull_down_to_bottom);
        }
    }

    @Override // com.disney.wdpro.support.accessibility.ConfirmPanelAccessibilityActions
    public void focusView(View view) {
        view.sendAccessibilityEvent(8);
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
        if (getSupportFragmentManager().popBackStackImmediate()) {
            return;
        }
        if (!this.thirdLevelNavigationEnabled) {
            disableConfirmPanel();
            this.slidingUpPanelLayout.setPanelState(SlidingUpPanelLayout.PanelState.COLLAPSED);
            onDismiss();
        } else {
            useThirdLevelAnimationsOnExit();
            disableConfirmPanel();
            this.fromBackPress = true;
            super.onBackPressed();
        }
    }

    @Override // com.disney.wdpro.support.activities.SwipeToDismissActivity, com.disney.wdpro.commons.BaseActivity, androidx.fragment.app.FragmentActivity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setUpConfirmPanel();
        this.defaultFadeColorRes = getResources().getColor(R.color.default_color_fade_out);
        this.pullDownImage = (ImageView) findViewById(R.id.pulldown_image);
        this.closeButton = findViewById(R.id.img_pulldown_button);
        if (bundle != null) {
            this.confirmPanelEnabled = bundle.getBoolean(HybridConstant.HYBRID_PANEL_KEY, false);
            this.preventBackPressWithConfirmPanel = bundle.getBoolean(HybridConstant.HYBRID_PANEL_KEY, false);
        }
        if (this.confirmPanelEnabled) {
            enableConfirmPanel();
            preventBackPress(this.preventBackPressWithConfirmPanel);
        }
    }

    @Override // com.disney.wdpro.support.activities.SwipeToDismissActivity
    protected void onDismiss() {
        this.fromDismissPress = true;
        if (!this.confirmPanelEnabled || this.shouldDismissOnConfirm) {
            super.onDismiss();
        } else {
            showConfirmPanel(true);
        }
    }

    @Override // com.disney.wdpro.support.activities.SwipeToDismissActivity, com.sothree.slidinguppanel.SlidingUpPanelLayout.PanelSlideListener
    public void onPanelSlide(View view, float f) {
        if (this.confirmPanelEnabled) {
            if (f > 0.0f) {
                this.confirmPanel.setVisibility(0);
            }
            this.pullDownImage.setRotation(getAngle(f));
        }
    }

    @Override // com.disney.wdpro.support.activities.SwipeToDismissActivity, com.sothree.slidinguppanel.SlidingUpPanelLayout.PanelSlideListener
    public void onPanelStateChanged(View view, SlidingUpPanelLayout.PanelState panelState, SlidingUpPanelLayout.PanelState panelState2) {
        if (SlidingUpPanelLayout.PanelState.EXPANDED == panelState2) {
            this.confirmPanel.setVisibility(8);
            this.panelGoBackTouch.setVisibility(8);
            this.fromBackPress = false;
        } else if (SlidingUpPanelLayout.PanelState.COLLAPSED == panelState2) {
            if (!this.confirmPanelEnabled) {
                super.onPanelStateChanged(view, panelState, panelState2);
            } else {
                setAccessibilityFocusReturnConfirm();
                this.panelGoBackTouch.setVisibility(0);
            }
        }
    }

    @Override // com.disney.wdpro.support.activities.SwipeToDismissActivity
    protected void onPullDownBarClick() {
        if (isSlidingUpPanelExpanded()) {
            super.onPullDownBarClick();
        } else {
            hideConfirmPanel();
        }
    }

    @Override // com.disney.wdpro.commons.BaseActivity
    protected void onSaveInstanceState(Bundle bundle) {
        super.onSaveInstanceState(bundle);
        bundle.putBoolean(HybridConstant.HYBRID_PANEL_KEY, this.confirmPanelEnabled);
        bundle.putBoolean(HybridConstant.HYBRID_PANEL_KEY, this.preventBackPressWithConfirmPanel);
    }

    @Override // com.disney.wdpro.support.activities.confirm_panel.ConfirmPanelConfiguration
    public void preventBackPress(boolean z) {
        this.preventBackPressWithConfirmPanel = z;
    }
}
