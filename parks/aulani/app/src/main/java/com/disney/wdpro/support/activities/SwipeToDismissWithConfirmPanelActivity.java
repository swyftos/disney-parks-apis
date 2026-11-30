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
import androidx.core.content.ContextCompat;
import androidx.core.view.ViewCompat;
import com.disney.wdpro.aligator.FragmentNavigationEntry;
import com.disney.wdpro.support.R;
import com.disney.wdpro.support.accessibility.ConfirmPanelAccessibilityActions;
import com.disney.wdpro.support.accessibility.ConfirmPanelAccessibilityDelegate;
import com.disney.wdpro.support.activities.confirm_panel.ConfirmPanelConfiguration;
import com.disney.wdpro.support.activities.confirm_panel.ConfirmPanelListener;
import com.disney.wdpro.support.views.DisneySlidingUpPanelLayout;
import com.sothree.slidinguppanel.SlidingUpPanelLayout;

/* JADX INFO: loaded from: aulani-dex\classes5.dex */
@Deprecated
public class SwipeToDismissWithConfirmPanelActivity extends SwipeToDismissActivity implements ConfirmPanelConfiguration, ConfirmPanelAccessibilityActions {
    protected static final String CONFIRM_PANEL_ENABLED = "SwipeToDismissActivity.ConfirmPanelEnabled";
    protected static final float DEGREE_180 = 180.0f;
    protected static final String PREVENT_BACK_PRESS = "SwipeToDismissActivity.PreventBackPress";
    private ArrowAngleFunction arrowAngleFunction;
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
    private float anchorPoint = 0.0f;

    public static Intent newIntent(Context context, FragmentNavigationEntry navigationEntry) {
        Intent intent = new Intent(context, (Class<?>) SwipeToDismissWithConfirmPanelActivity.class);
        if (navigationEntry != null) {
            intent.putExtra("SwipeToDismissActivity.PendingNavigation", (Parcelable) navigationEntry);
        }
        return intent;
    }

    public static Intent newIntent(Context context, FragmentNavigationEntry navigationEntry, boolean disableDragging) {
        Intent intentNewIntent = newIntent(context, navigationEntry);
        intentNewIntent.putExtra("SwipeToDismissActivity.DisableDragging", disableDragging);
        return intentNewIntent;
    }

    public static Intent newIntent(Context context, FragmentNavigationEntry navigationEntry, String activityTitle) {
        Intent intentNewIntent = newIntent(context, navigationEntry);
        intentNewIntent.putExtra("SwipeToDismissActivity.ActivityTitle", activityTitle);
        return intentNewIntent;
    }

    public static Intent newIntent(Context context, FragmentNavigationEntry navigationEntry, String activityTitle, boolean disableDragging) {
        Intent intentNewIntent = newIntent(context, navigationEntry, disableDragging);
        intentNewIntent.putExtra("SwipeToDismissActivity.ActivityTitle", activityTitle);
        return intentNewIntent;
    }

    @Override // com.disney.wdpro.support.activities.SwipeToDismissActivity
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setUpConfirmPanel();
        getResources();
        this.defaultFadeColorRes = ContextCompat.getColor(getApplicationContext(), R.color.default_color_fade_out);
        this.pullDownImage = (ImageView) findViewById(R.id.pulldown_image);
        this.closeButton = findViewById(R.id.img_pulldown_button);
        if (savedInstanceState != null) {
            this.confirmPanelEnabled = savedInstanceState.getBoolean(CONFIRM_PANEL_ENABLED, false);
            this.preventBackPressWithConfirmPanel = savedInstanceState.getBoolean(PREVENT_BACK_PRESS, false);
        }
        if (this.confirmPanelEnabled) {
            enableConfirmPanel();
            preventBackPress(this.preventBackPressWithConfirmPanel);
        }
    }

    protected void onSaveInstanceState(Bundle outState) {
        super.onSaveInstanceState(outState);
        outState.putBoolean(CONFIRM_PANEL_ENABLED, this.confirmPanelEnabled);
        outState.putBoolean(PREVENT_BACK_PRESS, this.preventBackPressWithConfirmPanel);
    }

    @Override // com.disney.wdpro.support.activities.SwipeToDismissActivity, com.sothree.slidinguppanel.SlidingUpPanelLayout.PanelSlideListener
    public void onPanelSlide(View panel, float slideOffset) {
        if (this.confirmPanelEnabled) {
            if (slideOffset > 0.0f) {
                this.confirmPanel.setVisibility(0);
            }
            ArrowAngleFunction arrowAngleFunction = this.arrowAngleFunction;
            if (arrowAngleFunction != null) {
                this.pullDownImage.setRotation(arrowAngleFunction.getAngle(slideOffset));
            }
        }
    }

    @Override // com.disney.wdpro.support.activities.SwipeToDismissActivity, com.sothree.slidinguppanel.SlidingUpPanelLayout.PanelSlideListener
    public void onPanelStateChanged(View panel, SlidingUpPanelLayout.PanelState previousState, SlidingUpPanelLayout.PanelState newState) {
        if (SlidingUpPanelLayout.PanelState.EXPANDED == newState) {
            this.confirmPanel.setVisibility(8);
            this.panelGoBackTouch.setVisibility(8);
            this.fromBackPress = false;
        } else {
            if (SlidingUpPanelLayout.PanelState.ANCHORED == newState) {
                if (this.confirmPanelEnabled) {
                    setAccessibilityFocusReturnConfirm();
                    this.panelGoBackTouch.setVisibility(0);
                    return;
                } else {
                    super.onPanelStateChanged(panel, previousState, newState);
                    return;
                }
            }
            super.onPanelStateChanged(panel, previousState, newState);
        }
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
        if (this.thirdLevelNavigationEnabled || this.shouldAnimateOnDismiss) {
            useThirdLevelAnimationsOnExit();
            disableConfirmPanel();
            this.fromBackPress = true;
            super.onBackPressed();
            return;
        }
        disableConfirmPanel();
        this.slidingUpPanelLayout.setPanelState(SlidingUpPanelLayout.PanelState.COLLAPSED);
        onDismiss();
    }

    @Override // com.disney.wdpro.support.activities.SwipeToDismissActivity
    protected void onDismiss() {
        this.fromDismissPress = true;
        if (this.confirmPanelEnabled && !this.shouldDismissOnConfirm) {
            showConfirmPanel(true);
        } else {
            super.onDismiss();
        }
    }

    @Override // com.disney.wdpro.support.activities.SwipeToDismissActivity
    protected void onPullDownBarClick() {
        if (!isSlidingUpPanelExpanded()) {
            hideConfirmPanel();
        } else if (this.confirmPanelEnabled) {
            showConfirmPanel(false);
        } else {
            super.onPullDownBarClick();
        }
    }

    @Override // com.disney.wdpro.support.activities.SwipeToDismissActivity
    public void finish() {
        if (this.confirmPanelEnabled) {
            if (isSlidingUpPanelExpanded()) {
                showConfirmPanel(this.fromBackPress);
                return;
            } else {
                super.finish();
                overridePendingTransition(R.anim.do_nothing, R.anim.pull_down_to_bottom);
                return;
            }
        }
        super.finish();
    }

    @Override // com.disney.wdpro.support.activities.confirm_panel.ConfirmPanelConfiguration
    public void attachActionListener(ConfirmPanelListener panelActions) {
        this.confirmPanelListener = panelActions;
    }

    @Override // com.disney.wdpro.support.activities.confirm_panel.ConfirmPanelConfiguration
    public void enableConfirmPanel() {
        this.confirmPanelEnabled = true;
        preventBackPress(true);
        if (this.slidingUpPanelLayout.getCurrentParallaxOffset() != 0) {
            this.confirmPanel.setTranslationY(getResources().getDimensionPixelSize(R.dimen.sliding_panel_offset));
        }
        this.slidingUpPanelLayout.setParallaxOffset(0);
        this.confirmPanel.setVisibility(0);
        this.confirmPanel.getViewTreeObserver().addOnGlobalLayoutListener(new ViewTreeObserver.OnGlobalLayoutListener() { // from class: com.disney.wdpro.support.activities.SwipeToDismissWithConfirmPanelActivity.1
            @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
            public void onGlobalLayout() {
                DisplayMetrics displayMetrics = SwipeToDismissWithConfirmPanelActivity.this.getResources().getDisplayMetrics();
                SwipeToDismissWithConfirmPanelActivity.this.anchorPoint = (displayMetrics.heightPixels - SwipeToDismissWithConfirmPanelActivity.this.confirmPanel.getMeasuredHeight()) / displayMetrics.heightPixels;
                SwipeToDismissWithConfirmPanelActivity.this.arrowAngleFunction = new ArrowAngleFunction(SwipeToDismissWithConfirmPanelActivity.this.anchorPoint);
                SwipeToDismissWithConfirmPanelActivity.this.confirmPanel.getViewTreeObserver().removeOnGlobalLayoutListener(this);
                SwipeToDismissWithConfirmPanelActivity.this.slidingUpPanelLayout.setAnchorPoint(SwipeToDismissWithConfirmPanelActivity.this.anchorPoint);
            }
        });
        this.slidingUpPanelLayout.setPanelHeight(0);
        this.slidingUpPanelLayout.setReturnToAnchorEnabled(true);
        this.slidingUpPanelLayout.setShadowHeight(0);
        this.slidingUpPanelLayout.setCoveredFadeColor(ContextCompat.getColor(getApplicationContext(), R.color.transparent));
        this.slidingUpPanelLayout.setBackgroundColor(ContextCompat.getColor(getApplicationContext(), R.color.panel_gray));
        initAccessibility();
    }

    @Override // com.disney.wdpro.support.activities.confirm_panel.ConfirmPanelConfiguration
    public void disableConfirmPanel() {
        this.confirmPanelListener = null;
        this.confirmPanel.setVisibility(8);
        this.slidingUpPanelLayout.setPanelHeight(0);
        this.slidingUpPanelLayout.setCoveredFadeColor(this.defaultFadeColorRes);
        this.slidingUpPanelLayout.setShadowHeight(getResources().getDimensionPixelSize(R.dimen.sliding_panel_shadow_height_without_return_panel));
        this.slidingUpPanelLayout.setBackgroundColor(ContextCompat.getColor(getApplicationContext(), R.color.transparent));
        this.slidingUpPanelLayout.setReturnToAnchorEnabled(false);
        this.slidingUpPanelLayout.setParallaxOffset(getResources().getDimensionPixelSize(R.dimen.sliding_panel_offset));
        this.confirmPanelEnabled = false;
        preventBackPress(false);
    }

    @Override // com.disney.wdpro.support.activities.confirm_panel.ConfirmPanelConfiguration
    public void preventBackPress(boolean preventBackPress) {
        this.preventBackPressWithConfirmPanel = preventBackPress;
    }

    @Override // com.disney.wdpro.support.activities.confirm_panel.ConfirmPanelConfiguration
    public void changeConfirmPanelTexts(int title, int yesCancelButtonText, int noButtonText) {
        String string = getString(yesCancelButtonText);
        String string2 = getString(noButtonText);
        this.confirmPanelTitle.setText(title);
        this.confirmPanelNoButton.setText(string2);
        this.confirmPanelYesButton.setText(string);
        this.confirmPanelTitle.setContentDescription(getString(title));
        this.confirmPanelYesButton.setContentDescription(getString(R.string.confirm_panel_yes_button_text_content_description_format, new Object[]{string}));
        this.confirmPanelNoButton.setContentDescription(getString(R.string.confirm_panel_no_button_text_content_description_format, new Object[]{string2}));
    }

    private void setUpConfirmPanel() {
        LinearLayout linearLayout = (LinearLayout) findViewById(R.id.confirm_panel);
        this.confirmPanel = linearLayout;
        this.confirmPanelTitle = (TextView) linearLayout.findViewById(R.id.confirm_panel_title);
        TextView textView = (TextView) this.confirmPanel.findViewById(R.id.confirm_panel_yes);
        this.confirmPanelYesButton = textView;
        textView.setContentDescription(getString(R.string.confirm_panel_yes_button_text_content_description_format, new Object[]{this.confirmPanelYesButton.getText()}));
        this.confirmPanelYesButton.setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.support.activities.SwipeToDismissWithConfirmPanelActivity.2
            @Override // android.view.View.OnClickListener
            public void onClick(View v) {
                if (SwipeToDismissWithConfirmPanelActivity.this.confirmPanelListener != null) {
                    SwipeToDismissWithConfirmPanelActivity.this.confirmPanelListener.onYesCancel();
                }
                if (SwipeToDismissWithConfirmPanelActivity.this.fromDismissPress) {
                    SwipeToDismissWithConfirmPanelActivity.this.shouldDismissOnConfirm = true;
                    SwipeToDismissWithConfirmPanelActivity.this.confirmPanelEnabled = false;
                    SwipeToDismissWithConfirmPanelActivity.this.onDismiss();
                } else {
                    if (!SwipeToDismissWithConfirmPanelActivity.this.fromBackPress || SwipeToDismissWithConfirmPanelActivity.this.getSupportFragmentManager().getBackStackEntryCount() == 0) {
                        if (!SwipeToDismissWithConfirmPanelActivity.this.fromBackPress || (!SwipeToDismissWithConfirmPanelActivity.this.thirdLevelNavigationEnabled && !SwipeToDismissWithConfirmPanelActivity.this.shouldAnimateOnDismiss)) {
                            SwipeToDismissWithConfirmPanelActivity.this.shouldDismissOnConfirm = true;
                            SwipeToDismissWithConfirmPanelActivity.this.onDismiss();
                            return;
                        } else {
                            SwipeToDismissWithConfirmPanelActivity.this.useThirdLevelAnimationsOnExit();
                            SwipeToDismissWithConfirmPanelActivity.this.confirmPanelEnabled = false;
                            SwipeToDismissWithConfirmPanelActivity.this.finish();
                            return;
                        }
                    }
                    SwipeToDismissWithConfirmPanelActivity.this.slidingUpPanelLayout.addPanelSlideListener(new SlidingUpPanelLayout.PanelSlideListener() { // from class: com.disney.wdpro.support.activities.SwipeToDismissWithConfirmPanelActivity.2.1
                        @Override // com.sothree.slidinguppanel.SlidingUpPanelLayout.PanelSlideListener
                        public void onPanelSlide(View panel, float slideOffset) {
                        }

                        @Override // com.sothree.slidinguppanel.SlidingUpPanelLayout.PanelSlideListener
                        public void onPanelStateChanged(View panel, SlidingUpPanelLayout.PanelState previousState, SlidingUpPanelLayout.PanelState newState) {
                            if (SlidingUpPanelLayout.PanelState.EXPANDED == newState) {
                                SwipeToDismissWithConfirmPanelActivity.this.getSupportFragmentManager().popBackStackImmediate();
                                SwipeToDismissWithConfirmPanelActivity.this.slidingUpPanelLayout.removePanelSlideListener(this);
                            }
                        }
                    });
                    SwipeToDismissWithConfirmPanelActivity.this.hideConfirmPanel();
                }
            }
        });
        View.OnClickListener onClickListener = new View.OnClickListener() { // from class: com.disney.wdpro.support.activities.SwipeToDismissWithConfirmPanelActivity$$ExternalSyntheticLambda0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f$0.m22xe46d68aa(view);
            }
        };
        TextView textView2 = (TextView) this.confirmPanel.findViewById(R.id.confirm_panel_no);
        this.confirmPanelNoButton = textView2;
        textView2.setContentDescription(getString(R.string.confirm_panel_no_button_text_content_description_format, new Object[]{this.confirmPanelNoButton.getText()}));
        this.confirmPanelNoButton.setOnClickListener(onClickListener);
        View viewFindViewById = findViewById(R.id.panel_go_back_touch);
        this.panelGoBackTouch = viewFindViewById;
        viewFindViewById.setOnClickListener(onClickListener);
    }

    /* JADX INFO: renamed from: lambda$setUpConfirmPanel$0$com-disney-wdpro-support-activities-SwipeToDismissWithConfirmPanelActivity, reason: not valid java name */
    /* synthetic */ void m22xe46d68aa(View view) {
        ConfirmPanelListener confirmPanelListener = this.confirmPanelListener;
        if (confirmPanelListener != null) {
            confirmPanelListener.onNoReturn();
        }
        this.shouldDismissOnConfirm = false;
        this.fromDismissPress = false;
        hideConfirmPanel();
    }

    private void initAccessibility() {
        AccessibilityManager accessibilityManager = (AccessibilityManager) this.confirmPanel.getContext().getSystemService("accessibility");
        if (accessibilityManager.isEnabled() && accessibilityManager.isTouchExplorationEnabled()) {
            ConfirmPanelAccessibilityDelegate confirmPanelAccessibilityDelegate = new ConfirmPanelAccessibilityDelegate(this);
            ViewCompat.setAccessibilityDelegate(this.confirmPanelTitle, confirmPanelAccessibilityDelegate);
            ViewCompat.setAccessibilityDelegate(this.confirmPanelYesButton, confirmPanelAccessibilityDelegate);
            ViewCompat.setAccessibilityDelegate(this.confirmPanelNoButton, confirmPanelAccessibilityDelegate);
            ViewCompat.setAccessibilityDelegate(this.panelGoBackTouch, confirmPanelAccessibilityDelegate);
        }
    }

    private void showConfirmPanel(boolean fromBackPress) {
        this.fromBackPress = fromBackPress;
        this.slidingUpPanelLayout.setPanelState(SlidingUpPanelLayout.PanelState.ANCHORED);
        ConfirmPanelListener confirmPanelListener = this.confirmPanelListener;
        if (confirmPanelListener != null) {
            confirmPanelListener.onPanelOpened();
        }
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

    private static class ArrowAngleFunction {
        private float slope;
        private float zeroIntersection;

        private ArrowAngleFunction(float anchorPoint) {
            float f = 1.0f / (1.0f - anchorPoint);
            this.slope = f;
            this.zeroIntersection = f * anchorPoint;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public float getAngle(float slideOffset) {
            float f = (1.0f - ((this.slope * slideOffset) - this.zeroIntersection)) * 180.0f;
            if (f <= 180.0f) {
                return f;
            }
            return 180.0f;
        }
    }

    private void setAccessibilityFocusReturnConfirm() {
        this.confirmPanel.findViewById(R.id.confirm_panel_title).sendAccessibilityEvent(8);
    }

    private void setAccessibilityFocusCloseButton() {
        this.closeButton.sendAccessibilityEvent(8);
    }

    @Override // com.disney.wdpro.support.accessibility.ConfirmPanelAccessibilityActions
    public void focusView(View host) {
        host.sendAccessibilityEvent(8);
    }

    public DisneySlidingUpPanelLayout getDisneySlidingUpPanelLayout() {
        return this.slidingUpPanelLayout;
    }
}
