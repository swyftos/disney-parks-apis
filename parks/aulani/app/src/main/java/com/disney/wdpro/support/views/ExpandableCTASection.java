package com.disney.wdpro.support.views;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.content.Context;
import android.content.res.TypedArray;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.disney.wdpro.support.R;
import com.disney.wdpro.support.util.AnimUtils;
import com.disney.wdpro.support.widget.SnowballHeader;

/* JADX INFO: loaded from: aulani-dex\classes5.dex */
public class ExpandableCTASection extends CTASection {
    private static final int DELAY_MILLIS_TO_LET_A11Y_READ_COMPLETE_TEXT = 500;
    private Animator.AnimatorListener animationListener;
    public RotatingView ctaCollapseButton;
    private boolean ctaCollapsed;
    private ExpandableCTASectionListener listener;
    private View[] viewsToAnimate;

    public interface ExpandableCTASectionListener {
        void onCollapsed();

        void onExpand();
    }

    public ExpandableCTASection(Context context) {
        this(context, null, 0);
    }

    public ExpandableCTASection(Context context, AttributeSet attrs) {
        this(context, attrs, 0);
    }

    public ExpandableCTASection(Context context, AttributeSet attrs, int defStyleAttr) {
        super(context, attrs, defStyleAttr);
        this.viewsToAnimate = new View[0];
        init(context, attrs, defStyleAttr);
    }

    public void setRotatingButtonParent(SnowballHeader snowballHeader) {
        snowballHeader.addRightView(this.ctaCollapseButton);
    }

    public void setRotatingButtonParent(FrameLayout frameLayout) {
        this.ctaCollapseButton.setLayoutParams(new FrameLayout.LayoutParams(-2, -2, 21));
        int dimensionPixelSize = getResources().getDimensionPixelSize(R.dimen.margin_normal);
        frameLayout.setPadding(frameLayout.getPaddingLeft(), frameLayout.getPaddingTop() - dimensionPixelSize, frameLayout.getPaddingRight() - dimensionPixelSize, frameLayout.getPaddingBottom() - dimensionPixelSize);
        this.ctaCollapseButton.setPadding(dimensionPixelSize, dimensionPixelSize, dimensionPixelSize, dimensionPixelSize);
        frameLayout.addView(this.ctaCollapseButton);
    }

    public void setListener(ExpandableCTASectionListener listener) {
        this.listener = listener;
    }

    public void addViewsToAnimateWith(View... viewsToAnimate) {
        this.viewsToAnimate = viewsToAnimate;
    }

    public void setAnimationListener(Animator.AnimatorListener listener) {
        this.animationListener = listener;
    }

    public boolean isCTACollapsed() {
        return this.ctaCollapsed;
    }

    public void expand(boolean focusFirstItem) {
        animateCTAs(true, focusFirstItem);
    }

    public void collapse(boolean focusFirstItem) {
        animateCTAs(false, focusFirstItem);
    }

    private void init(Context context, AttributeSet attrs, int defStyleAttr) {
        if (isInEditMode()) {
            return;
        }
        initViews(context);
        setAttributes(context, attrs, defStyleAttr);
        setAccessibility(context, attrs, defStyleAttr);
        setCtaCollapseButtonListener();
        setInitialState();
    }

    private void initViews(Context context) {
        this.ctaCollapseButton = (RotatingView) LayoutInflater.from(context).inflate(R.layout.rotating_button, (ViewGroup) null, false);
    }

    private void setAccessibility(Context context, AttributeSet attributes, int defStyleAttr) {
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributes, R.styleable.expandableCTAView, defStyleAttr, 0);
        this.ctaCollapseButton.setAccessibilityDelegate(new View.AccessibilityDelegate() { // from class: com.disney.wdpro.support.views.ExpandableCTASection.1
            @Override // android.view.View.AccessibilityDelegate
            public void sendAccessibilityEvent(View host, int eventType) {
                if (eventType == 32768) {
                    ExpandableCTASection.this.scrollToPosition(0);
                }
                super.sendAccessibilityEvent(host, eventType);
            }
        });
        String string = typedArrayObtainStyledAttributes.getString(R.styleable.expandableCTAView_button_content_description);
        String string2 = typedArrayObtainStyledAttributes.getString(R.styleable.expandableCTAView_button_rotated_content_description);
        this.ctaCollapseButton.setDefaultContentDescription(TextUtils.isEmpty(string) ? context.getString(R.string.accessibility_open_cta_button) : string);
        RotatingView rotatingView = this.ctaCollapseButton;
        if (TextUtils.isEmpty(string)) {
            string2 = context.getString(R.string.accessibility_close_cta_button);
        }
        rotatingView.setRotatedContentDescription(string2);
    }

    private void setAttributes(Context context, AttributeSet attributes, int defStyleAttr) {
        this.ctaCollapsed = context.obtainStyledAttributes(attributes, R.styleable.expandableCTAView, defStyleAttr, 0).getBoolean(R.styleable.expandableCTAView_start_collapsed, true);
    }

    private void setInitialState() {
        if (this.ctaCollapsed) {
            setVisibility(8);
        } else {
            this.ctaCollapseButton.makeRotation();
            setVisibility(0);
        }
    }

    private void setCtaCollapseButtonListener() {
        this.ctaCollapseButton.setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.support.views.ExpandableCTASection$$ExternalSyntheticLambda0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f$0.m151x58281306(view);
            }
        });
    }

    /* JADX INFO: renamed from: lambda$setCtaCollapseButtonListener$0$com-disney-wdpro-support-views-ExpandableCTASection, reason: not valid java name */
    /* synthetic */ void m151x58281306(View view) {
        animateCTAs(this.ctaCollapsed, true);
    }

    private void animateCTAs(boolean expand, boolean focusFirstItem) {
        boolean z = this.ctaCollapsed;
        if (z && expand) {
            this.ctaCollapseButton.makeRotation();
            showCTASection(focusFirstItem);
            this.ctaCollapsed = false;
        } else {
            if (z || expand) {
                return;
            }
            this.ctaCollapseButton.makeReverseRotation();
            hideCTASection();
            this.ctaCollapsed = true;
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.support.views.ExpandableCTASection$2, reason: invalid class name */
    class AnonymousClass2 extends AnimatorListenerAdapter {
        final /* synthetic */ boolean val$focusFirstItem;

        AnonymousClass2(final boolean val$focusFirstItem) {
            this.val$focusFirstItem = val$focusFirstItem;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animation) {
            ExpandableCTASection.this.setVisibility(0);
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animation) {
            if (ExpandableCTASection.this.listener != null) {
                ExpandableCTASection.this.listener.onExpand();
            }
            Handler handler = new Handler(Looper.getMainLooper());
            final boolean z = this.val$focusFirstItem;
            handler.postDelayed(new Runnable() { // from class: com.disney.wdpro.support.views.ExpandableCTASection$2$$ExternalSyntheticLambda0
                @Override // java.lang.Runnable
                public final void run() {
                    this.f$0.m152x186f9909(z);
                }
            }, 500L);
        }

        /* JADX INFO: renamed from: lambda$onAnimationEnd$0$com-disney-wdpro-support-views-ExpandableCTASection$2, reason: not valid java name */
        /* synthetic */ void m152x186f9909(boolean z) {
            if (z) {
                ExpandableCTASection.this.focusFirstElement();
            }
        }
    }

    private void showCTASection(final boolean focusFirstItem) {
        AnimatorSet animatorSetAnimateRevealDownAnimationWithOthers = AnimUtils.animateRevealDownAnimationWithOthers(this, new AnonymousClass2(focusFirstItem), this.viewsToAnimate);
        Animator.AnimatorListener animatorListener = this.animationListener;
        if (animatorListener != null) {
            animatorSetAnimateRevealDownAnimationWithOthers.addListener(animatorListener);
        }
        animatorSetAnimateRevealDownAnimationWithOthers.start();
    }

    private void hideCTASection() {
        AnimatorSet animatorSetAnimateHideUpAnimationWithOthers = AnimUtils.animateHideUpAnimationWithOthers(this, new AnimatorListenerAdapter() { // from class: com.disney.wdpro.support.views.ExpandableCTASection.3
            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animation) {
                ExpandableCTASection.this.setVisibility(8);
                if (ExpandableCTASection.this.listener != null) {
                    ExpandableCTASection.this.listener.onCollapsed();
                }
            }
        }, this.viewsToAnimate);
        Animator.AnimatorListener animatorListener = this.animationListener;
        if (animatorListener != null) {
            animatorSetAnimateHideUpAnimationWithOthers.addListener(animatorListener);
        }
        animatorSetAnimateHideUpAnimationWithOthers.start();
    }
}
