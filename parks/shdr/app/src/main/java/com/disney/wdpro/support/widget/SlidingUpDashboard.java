package com.disney.wdpro.support.widget;

import android.animation.Animator;
import android.content.Context;
import android.content.res.TypedArray;
import android.os.Bundle;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewPropertyAnimator;
import android.view.animation.Animation;
import android.view.animation.LinearInterpolator;
import android.widget.FrameLayout;
import android.widget.ImageView;
import com.disney.wdpro.support.R;
import com.disney.wdpro.support.util.AccessibilityUtil;
import com.disney.wdpro.support.util.KeyboardUtil;
import com.disney.wdpro.support.views.DisneySlidingUpPanelLayout;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import com.sensorsdata.analytics.android.autotrack.aop.SensorsDataAutoTrackHelper;
import com.sensorsdata.analytics.android.sdk.SensorsDataInstrumented;
import com.sothree.slidinguppanel.SlidingUpPanelLayout;
import com.squareup.picasso.Picasso;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes4.dex */
public class SlidingUpDashboard extends DisneySlidingUpPanelLayout {
    private static final float HALF_ANCHOR = 0.5f;
    private static final float INITIAL_ANCHOR = 1.0f;
    public static final String INSTANCE_STATE = "instanceState";
    public static final String KEY_DASHBOARD_ANCHOR = "dashboardAnchor";
    private static final String KEY_FIRST_LAUNCH = "isLaunch";
    private static final String KEY_IS_IN_WELCOME_MODE = "isInWelcomeMode";
    private static final int MINIMUM_SCROLL = 5;
    private static final int SCROLL_FACTOR_EXPANDED = 1;
    private AccessibilityUtil accessibilityUtil;
    private int avatarDrawableResId;
    private View avatarMockImage;
    private com.pnikosis.materialishprogress.ProgressWheel avatarSpinner;
    private ImageView avatarView;
    private View avatarViewBackground;
    private View avatarViewContainer;
    private Float dashboardAnchor;
    private int dashboardBodyResId;
    private DashboardListener dashboardListener;
    private View dashboardScrollShadow;
    private CoordinatedScrollView dashboardScrollView;
    private final long fastAnimationDuration;
    private boolean forceToCollapse;
    private View headerContainerView;
    private boolean isAnchoring;
    private boolean isFirstLaunch;
    private boolean isInWelcomeMode;
    private View mainContent;
    private int mainContentResId;
    private OnPanelSlideListener onPanelSlideListener;
    private ViewGroup scrollViewContent;

    /* JADX INFO: renamed from: com.disney.wdpro.support.widget.SlidingUpDashboard$8, reason: invalid class name */
    static /* synthetic */ class AnonymousClass8 {
        static final /* synthetic */ int[] $SwitchMap$com$sothree$slidinguppanel$SlidingUpPanelLayout$PanelState;

        static {
            int[] iArr = new int[SlidingUpPanelLayout.PanelState.values().length];
            $SwitchMap$com$sothree$slidinguppanel$SlidingUpPanelLayout$PanelState = iArr;
            try {
                iArr[SlidingUpPanelLayout.PanelState.EXPANDED.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$com$sothree$slidinguppanel$SlidingUpPanelLayout$PanelState[SlidingUpPanelLayout.PanelState.COLLAPSED.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                $SwitchMap$com$sothree$slidinguppanel$SlidingUpPanelLayout$PanelState[SlidingUpPanelLayout.PanelState.HIDDEN.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                $SwitchMap$com$sothree$slidinguppanel$SlidingUpPanelLayout$PanelState[SlidingUpPanelLayout.PanelState.DRAGGING.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                $SwitchMap$com$sothree$slidinguppanel$SlidingUpPanelLayout$PanelState[SlidingUpPanelLayout.PanelState.ANCHORED.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
        }
    }

    public interface DashboardListener {
        void onAvatarClicked();

        void onDashboardClose();

        void onDashboardMovingAfterClick();

        void onDashboardOpen();
    }

    public interface OnPanelSlideListener {
        void OnPanelSlide(View view, float f);
    }

    public SlidingUpDashboard(Context context) {
        this(context, null);
    }

    public SlidingUpDashboard(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public SlidingUpDashboard(Context context, AttributeSet attributeSet, int i) {
        super(context, processAttributes(attributeSet), i);
        this.mainContentResId = -1;
        this.avatarDrawableResId = R.drawable.mickeydefault;
        this.dashboardBodyResId = -1;
        this.isFirstLaunch = true;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R.styleable.SlidingUpDashboard);
        if (typedArrayObtainStyledAttributes != null) {
            this.mainContentResId = typedArrayObtainStyledAttributes.getResourceId(R.styleable.SlidingUpDashboard_dashboardMainContent, -1);
            this.avatarDrawableResId = typedArrayObtainStyledAttributes.getResourceId(R.styleable.SlidingUpDashboard_dashboardAvatarDrawable, this.avatarDrawableResId);
            this.dashboardBodyResId = typedArrayObtainStyledAttributes.getResourceId(R.styleable.SlidingUpDashboard_dashboardBody, -1);
        }
        typedArrayObtainStyledAttributes.recycle();
        if (this.mainContentResId == -1) {
            throw new IllegalStateException("dashboardMainContent and dashboardSlidingBody must be provided");
        }
        this.fastAnimationDuration = context.getResources().getInteger(R.integer.fast_animation_duration);
    }

    private void inflateComponents() {
        LayoutInflater layoutInflater = (LayoutInflater) getContext().getSystemService("layout_inflater");
        View viewInflate = layoutInflater.inflate(this.mainContentResId, (ViewGroup) this, false);
        this.mainContent = viewInflate;
        addView(viewInflate);
        View viewInflate2 = layoutInflater.inflate(R.layout.dashboard_sliding_body, (ViewGroup) this, true);
        ViewGroup viewGroup = (ViewGroup) findViewById(R.id.scroll_view_content_container);
        this.scrollViewContent = viewGroup;
        this.scrollViewContent.addView(layoutInflater.inflate(R.layout.dashboard_sliding_header, viewGroup, false), 0);
        int i = this.dashboardBodyResId;
        if (i != -1) {
            layoutInflater.inflate(i, (ViewGroup) viewInflate2.findViewById(R.id.fragment_dashboard), true);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void onPanelCollapsed() {
        setDragView(this.avatarViewContainer);
        resetAnchorPoint();
        this.avatarMockImage.setVisibility(0);
        this.dashboardScrollView.enableTouchEvents(false);
        this.dashboardScrollView.setScrollEnabled(true);
        KeyboardUtil.hideKeyboard(this.dashboardScrollView);
        this.isFirstLaunch = false;
        this.avatarView.setContentDescription(getContext().getString(R.string.accessibility_open_dashboard_button));
        resetDashboardScroll();
        if (this.accessibilityUtil.isVoiceOverEnabled()) {
            fixAccessibilityFocus(true);
        }
        DashboardListener dashboardListener = this.dashboardListener;
        if (dashboardListener != null && !this.forceToCollapse) {
            dashboardListener.onDashboardClose();
            this.isInWelcomeMode = false;
        }
        this.forceToCollapse = false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void onPanelExpanded() {
        setDragView(this.scrollViewContent);
        resetAnchorPoint();
        this.dashboardScrollView.scrollTo(0, 1);
        this.isInWelcomeMode = false;
        this.dashboardScrollView.setVisibility(0);
        this.dashboardScrollView.enableTouchEvents(true);
        this.dashboardScrollView.setScrollEnabled(true);
        this.avatarMockImage.setVisibility(8);
        this.isFirstLaunch = false;
        this.avatarView.setContentDescription(getContext().getString(R.string.accessibility_close_dashboard_button));
        if (this.accessibilityUtil.isVoiceOverEnabled()) {
            this.dashboardScrollView.setEnabled(true);
            fixAccessibilityFocus(false);
        }
        toggleDashboardVisibility(0);
        DashboardListener dashboardListener = this.dashboardListener;
        if (dashboardListener != null) {
            dashboardListener.onDashboardOpen();
        }
    }

    private static AttributeSet processAttributes(AttributeSet attributeSet) {
        return attributeSet;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void refreshDashboardScrollShadow() {
        if (this.dashboardScrollView.getScrollY() > 5) {
            this.dashboardScrollShadow.setVisibility(0);
        } else {
            this.dashboardScrollShadow.setVisibility(8);
        }
    }

    private void resetAnchorPoint() {
        if (this.isAnchoring || getAnchorPoint() == 1.0f) {
            return;
        }
        setAnchorPoint(1.0f);
    }

    private void setListeners() {
        addPanelSlideListener(new SlidingUpPanelLayout.PanelSlideListener() { // from class: com.disney.wdpro.support.widget.SlidingUpDashboard.2
            @Override // com.sothree.slidinguppanel.SlidingUpPanelLayout.PanelSlideListener
            public void onPanelSlide(View view, float f) {
                if (!SlidingUpDashboard.this.isAnchoring) {
                    SlidingUpDashboard.this.updateDynamicAvatarBackground(f);
                }
                if (SlidingUpDashboard.this.onPanelSlideListener != null) {
                    SlidingUpDashboard.this.onPanelSlideListener.OnPanelSlide(view, f);
                }
            }

            @Override // com.sothree.slidinguppanel.SlidingUpPanelLayout.PanelSlideListener
            public void onPanelStateChanged(View view, SlidingUpPanelLayout.PanelState panelState, SlidingUpPanelLayout.PanelState panelState2) {
                int i = AnonymousClass8.$SwitchMap$com$sothree$slidinguppanel$SlidingUpPanelLayout$PanelState[panelState2.ordinal()];
                if (i == 1) {
                    SlidingUpDashboard.this.onPanelExpanded();
                    return;
                }
                if (i == 2) {
                    SlidingUpDashboard.this.onPanelCollapsed();
                    return;
                }
                if (i == 3) {
                    SlidingUpDashboard.this.resetDashboardScroll();
                    return;
                }
                if (i == 4) {
                    SlidingUpDashboard.this.avatarMockImage.setVisibility(8);
                    return;
                }
                if (i != 5) {
                    return;
                }
                SlidingUpDashboard.this.isAnchoring = false;
                if (!SlidingUpDashboard.this.isInWelcomeMode) {
                    SlidingUpDashboard.this.setPanelState(SlidingUpPanelLayout.PanelState.COLLAPSED);
                    SlidingUpDashboard.this.dashboardScrollView.smoothScrollTo(0, 0);
                } else {
                    SlidingUpDashboard.this.dashboardScrollView.enableTouchEvents(true);
                    SlidingUpDashboard.this.isInWelcomeMode = false;
                    SlidingUpDashboard.this.dashboardScrollView.scrollTo(0, 1);
                }
            }
        });
        this.dashboardScrollView.setOverScrollMode(2);
        this.dashboardScrollView.setOnTouchListener(new View.OnTouchListener() { // from class: com.disney.wdpro.support.widget.SlidingUpDashboard.3
            @Override // android.view.View.OnTouchListener
            public boolean onTouch(View view, MotionEvent motionEvent) {
                if (motionEvent.getActionMasked() != 2) {
                    return false;
                }
                KeyboardUtil.hideKeyboard(SlidingUpDashboard.this.dashboardScrollView);
                SlidingUpDashboard.this.dashboardListener.onDashboardMovingAfterClick();
                return false;
            }
        });
    }

    private void setViewHolder() {
        CoordinatedScrollView coordinatedScrollView = (CoordinatedScrollView) findViewById(R.id.dashboard_scroll_view);
        this.dashboardScrollView = coordinatedScrollView;
        coordinatedScrollView.setNestedScrollingEnabled(true);
        this.avatarViewContainer = findViewById(R.id.img_avatar_container);
        this.avatarMockImage = findViewById(R.id.img_avatar_mock);
        this.avatarViewBackground = findViewById(R.id.img_avatar_dynamic_background);
        this.avatarSpinner = (com.pnikosis.materialishprogress.ProgressWheel) findViewById(R.id.img_avatar_spinner);
        this.dashboardScrollShadow = findViewById(R.id.dashboard_scroll_shadow);
        this.avatarView = (ImageView) this.avatarViewContainer.findViewById(R.id.img_avatar);
        this.headerContainerView = findViewById(R.id.sliding_layout_header);
        AccessibilityUtil accessibilityUtil = AccessibilityUtil.getInstance(getContext());
        this.accessibilityUtil = accessibilityUtil;
        if (accessibilityUtil.isVoiceOverEnabled()) {
            this.dashboardScrollView.setEnabled(false);
        }
        setAvatarDrawable(this.avatarDrawableResId);
        setDragView(this.scrollViewContent);
        View.OnClickListener onClickListener = new View.OnClickListener() { // from class: com.disney.wdpro.support.widget.SlidingUpDashboard.1
            @Override // android.view.View.OnClickListener
            @SensorsDataInstrumented
            public void onClick(View view) {
                NBSActionInstrumentation.onClickEventEnter(view);
                SlidingUpPanelLayout.PanelState panelState = SlidingUpDashboard.this.getPanelState();
                SlidingUpPanelLayout.PanelState panelState2 = SlidingUpPanelLayout.PanelState.COLLAPSED;
                if (panelState == panelState2) {
                    SlidingUpDashboard.this.setPanelState(SlidingUpPanelLayout.PanelState.EXPANDED);
                } else if (SlidingUpDashboard.this.getPanelState() == SlidingUpPanelLayout.PanelState.EXPANDED || SlidingUpDashboard.this.getPanelState() == SlidingUpPanelLayout.PanelState.ANCHORED) {
                    SlidingUpDashboard.this.setPanelState(panelState2);
                }
                SensorsDataAutoTrackHelper.trackViewOnClick(view);
                NBSActionInstrumentation.onClickEventExit();
            }
        };
        this.avatarView.setOnClickListener(onClickListener);
        this.avatarMockImage.setOnClickListener(onClickListener);
        this.headerContainerView.setOnClickListener(onClickListener);
        this.avatarViewBackground.setOnClickListener(null);
    }

    private void toggleDashboardVisibility(int i) {
        View viewFindViewById = findViewById(getDashboardContainerId());
        if (viewFindViewById == null || viewFindViewById.getVisibility() == i) {
            return;
        }
        viewFindViewById.setVisibility(i);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void updateDynamicAvatarBackground(float f) {
        int height = (this.avatarViewContainer.getHeight() / 2) + getResources().getDimensionPixelSize(R.dimen.avatar_margin_bottom);
        Float fValueOf = this.dashboardAnchor;
        if (fValueOf == null) {
            fValueOf = Float.valueOf(0.5f);
        }
        this.avatarViewBackground.getLayoutParams().height = (int) (height * (f < fValueOf.floatValue() ? f / fValueOf.floatValue() : 1.0f));
        this.avatarViewBackground.requestLayout();
    }

    public void fixAccessibilityFocus(boolean z) {
        toggleDashboardVisibility(8);
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(z ? -2 : -1, -2);
        layoutParams.gravity = 1;
        this.scrollViewContent.setLayoutParams(layoutParams);
        this.scrollViewContent.requestLayout();
    }

    public void fullScroll() {
        if (this.dashboardScrollView.getScrollX() == this.dashboardScrollView.getMaxScrollAmount() || !isDashboardVisible()) {
            return;
        }
        CoordinatedScrollView coordinatedScrollView = this.dashboardScrollView;
        coordinatedScrollView.smoothScrollTo(0, coordinatedScrollView.getBottom());
    }

    public int getDashboardContainerId() {
        return R.id.fragment_dashboard;
    }

    public void hideDashboard() {
        setPanelState(SlidingUpPanelLayout.PanelState.COLLAPSED);
    }

    public void hideDashboard(boolean z) {
        this.forceToCollapse = z && getPanelState() != SlidingUpPanelLayout.PanelState.COLLAPSED;
        this.dashboardScrollView.scrollTo(0, 0);
        setPanelState(SlidingUpPanelLayout.PanelState.COLLAPSED);
    }

    public boolean isDashboardVisible() {
        return (getPanelState() == SlidingUpPanelLayout.PanelState.COLLAPSED || getPanelState() == SlidingUpPanelLayout.PanelState.HIDDEN) ? false : true;
    }

    public boolean isHalfDashboardVisible() {
        return getPanelState() == SlidingUpPanelLayout.PanelState.ANCHORED;
    }

    public void notifyAccessibilityStateChanged(boolean z) {
        if (isHalfDashboardVisible()) {
            this.dashboardScrollView.setEnabled(!z);
        }
    }

    @Override // com.sothree.slidinguppanel.SlidingUpPanelLayout, android.view.View
    protected void onFinishInflate() {
        inflateComponents();
        setViewHolder();
        setListeners();
        super.onFinishInflate();
    }

    @Override // com.sothree.slidinguppanel.SlidingUpPanelLayout, android.view.View
    public void onRestoreInstanceState(Parcelable parcelable) {
        if (parcelable instanceof Bundle) {
            Bundle bundle = (Bundle) parcelable;
            super.onRestoreInstanceState(bundle.getParcelable(INSTANCE_STATE));
            this.dashboardAnchor = Float.valueOf(bundle.getFloat(KEY_DASHBOARD_ANCHOR));
            this.isInWelcomeMode = bundle.getBoolean(KEY_IS_IN_WELCOME_MODE);
            if (this.dashboardAnchor.floatValue() == 0.0f) {
                this.dashboardAnchor = null;
            }
            boolean z = bundle.getBoolean(KEY_FIRST_LAUNCH);
            this.isFirstLaunch = z;
            if (z) {
                setFirstLaunchState(null, Float.valueOf(0.5f));
            }
            if (isDashboardVisible()) {
                refreshDashboardScrollShadow();
                post(new Runnable() { // from class: com.disney.wdpro.support.widget.SlidingUpDashboard.6
                    public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

                    @Override // java.lang.Runnable
                    public void run() {
                        NBSRunnableInstrumentation.preRunMethod(this);
                        SlidingUpDashboard.this.avatarViewBackground.getLayoutParams().height = SlidingUpDashboard.this.avatarViewContainer.getHeight() / 2;
                        SlidingUpDashboard.this.mainContent.setTranslationY(SlidingUpDashboard.this.getCurrentParallaxOffset());
                        SlidingUpDashboard.this.avatarViewBackground.requestLayout();
                        SlidingUpDashboard.this.mainContent.invalidate();
                        NBSRunnableInstrumentation.sufRunMethod(this);
                    }
                });
            }
        }
    }

    @Override // com.sothree.slidinguppanel.SlidingUpPanelLayout, android.view.View
    public Parcelable onSaveInstanceState() {
        Bundle bundle = new Bundle();
        Float f = this.dashboardAnchor;
        if (f != null) {
            bundle.putFloat(KEY_DASHBOARD_ANCHOR, f.floatValue());
        }
        bundle.putParcelable(INSTANCE_STATE, super.onSaveInstanceState());
        bundle.putBoolean(KEY_FIRST_LAUNCH, this.isFirstLaunch);
        bundle.putBoolean(KEY_IS_IN_WELCOME_MODE, this.isInWelcomeMode);
        return bundle;
    }

    public void resetDashboardScroll() {
        this.dashboardScrollView.scrollTo(0, 0);
        refreshDashboardScrollShadow();
    }

    public void setAvatarDrawable(int i) {
        this.avatarView.setImageResource(i);
    }

    public void setAvatarDrawable(String str) {
        Picasso.get().load(str).placeholder(this.avatarDrawableResId).fit().transform(new CropCircleTransformation()).into(this.avatarView);
    }

    public void setAvatarVisibility(boolean z) {
        this.avatarViewContainer.setVisibility(z ? 0 : 4);
    }

    public void setCoordinatedScrollViewScrollListener(CoordinatedScrollView.CoordinatedScrollViewScrollListener coordinatedScrollViewScrollListener) {
        CoordinatedScrollView coordinatedScrollView = this.dashboardScrollView;
        if (coordinatedScrollView != null) {
            coordinatedScrollView.setCoordinatedScrollViewScrollListener(coordinatedScrollViewScrollListener);
        }
    }

    public void setDashboard(int i) {
        ((LayoutInflater) getContext().getSystemService("layout_inflater")).inflate(i, (ViewGroup) findViewById(R.id.fragment_dashboard), true);
    }

    public void setDashboard(View view) {
        ((ViewGroup) findViewById(R.id.fragment_dashboard)).addView(view);
    }

    public void setDashboardListener(DashboardListener dashboardListener) {
        this.dashboardListener = dashboardListener;
    }

    @Override // com.sothree.slidinguppanel.SlidingUpPanelLayout
    public void setDragView(View view) {
        super.setDragView(view);
        view.setOnClickListener(null);
    }

    public void setFirstLaunchState(final Float f, final Float f2) {
        this.isInWelcomeMode = true;
        this.avatarView.setClickable(true);
        this.avatarView.setOnTouchListener(new View.OnTouchListener() { // from class: com.disney.wdpro.support.widget.SlidingUpDashboard.4
            @Override // android.view.View.OnTouchListener
            public boolean onTouch(View view, MotionEvent motionEvent) {
                KeyboardUtil.hideKeyboard(view);
                SlidingUpDashboard.this.dashboardListener.onAvatarClicked();
                if (SlidingUpDashboard.this.isFirstLaunch) {
                    SlidingUpDashboard.this.showDashboard();
                }
                return SlidingUpDashboard.this.isFirstLaunch;
            }
        });
        post(new Runnable() { // from class: com.disney.wdpro.support.widget.SlidingUpDashboard.5
            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

            @Override // java.lang.Runnable
            public void run() {
                NBSRunnableInstrumentation.preRunMethod(this);
                if (f2.floatValue() > 0.0f) {
                    SlidingUpDashboard.this.dashboardAnchor = f2;
                } else {
                    Float f3 = f;
                    if (f3 != null) {
                        float fFloatValue = f3.floatValue() + SlidingUpDashboard.this.headerContainerView.getHeight();
                        SlidingUpDashboard slidingUpDashboard = SlidingUpDashboard.this;
                        slidingUpDashboard.dashboardAnchor = Float.valueOf((fFloatValue - slidingUpDashboard.getPanelHeight()) / (SlidingUpDashboard.this.dashboardScrollView.getHeight() - SlidingUpDashboard.this.getPanelHeight()));
                    } else {
                        SlidingUpDashboard.this.dashboardAnchor = Float.valueOf(0.5f);
                    }
                }
                SlidingUpDashboard.this.isAnchoring = true;
                SlidingUpDashboard.this.updateDynamicAvatarBackground(1.0f);
                SlidingUpDashboard slidingUpDashboard2 = SlidingUpDashboard.this;
                slidingUpDashboard2.setAnchorPoint(slidingUpDashboard2.dashboardAnchor.floatValue());
                SlidingUpDashboard.this.post(new Runnable() { // from class: com.disney.wdpro.support.widget.SlidingUpDashboard.5.1
                    public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

                    @Override // java.lang.Runnable
                    public void run() {
                        NBSRunnableInstrumentation.preRunMethod(this);
                        SlidingUpDashboard.this.setPanelState(SlidingUpPanelLayout.PanelState.ANCHORED);
                        SlidingUpDashboard.this.dashboardScrollView.scrollTo(0, 1);
                        SlidingUpDashboard.this.dashboardScrollView.requestFocus();
                        SlidingUpDashboard.this.dashboardScrollView.setEnabled(true);
                        SlidingUpDashboard.this.dashboardScrollView.enableTouchEvents(true);
                        SlidingUpDashboard.this.dashboardScrollView.setScrollEnabled(false);
                        NBSRunnableInstrumentation.sufRunMethod(this);
                    }
                });
                SlidingUpDashboard.this.avatarView.setContentDescription(SlidingUpDashboard.this.getContext().getString(R.string.accessibility_open_dashboard_button));
                SlidingUpDashboard.this.mainContent.setTranslationY(SlidingUpDashboard.this.getCurrentParallaxOffset());
                SlidingUpDashboard.this.mainContent.invalidate();
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        });
    }

    public void setOnPanelSlideListener(OnPanelSlideListener onPanelSlideListener) {
        this.onPanelSlideListener = onPanelSlideListener;
    }

    public void showDashboard() {
        setPanelState(SlidingUpPanelLayout.PanelState.EXPANDED);
    }

    public void startAvatarAnimation(Animation animation) {
        this.avatarViewContainer.startAnimation(animation);
    }

    public void toggleAvatarProgressIndicator(boolean z) {
        if (z) {
            this.avatarSpinner.setVisibility(0);
            this.avatarSpinner.spin();
        } else {
            this.avatarSpinner.stopSpinning();
            this.avatarSpinner.setVisibility(8);
        }
    }

    public void toggleAvatarVisibility(final boolean z) {
        float dimension = getResources().getDimension(R.dimen.map_avatar_height);
        if (z) {
            this.dashboardScrollView.setVisibility(0);
        }
        ViewPropertyAnimator viewPropertyAnimatorAnimate = this.avatarViewContainer.animate();
        if (z) {
            dimension = 0.0f;
        }
        viewPropertyAnimatorAnimate.translationY(dimension).setInterpolator(new LinearInterpolator()).setListener(new Animator.AnimatorListener() { // from class: com.disney.wdpro.support.widget.SlidingUpDashboard.7
            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationCancel(Animator animator) {
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animator) {
                SlidingUpDashboard.this.avatarMockImage.setVisibility(z ? 0 : 8);
                if (z) {
                    SlidingUpDashboard.this.setPanelState(SlidingUpPanelLayout.PanelState.COLLAPSED);
                } else {
                    SlidingUpDashboard.this.dashboardScrollView.setVisibility(8);
                }
                SlidingUpDashboard.this.refreshDashboardScrollShadow();
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationRepeat(Animator animator) {
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationStart(Animator animator) {
            }
        }).setDuration(this.fastAnimationDuration);
        this.avatarViewContainer.setImportantForAccessibility(z ? 1 : 4);
    }
}
