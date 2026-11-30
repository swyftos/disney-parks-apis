package com.disney.wdpro.support.widget;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.View;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.disney.wdpro.support.R;
import com.disney.wdpro.support.font.DisneyFonts;
import com.disney.wdpro.support.util.AnimUtils;
import com.disney.wdpro.support.util.ViewUtil;

/* JADX INFO: loaded from: aulani-dex\classes5.dex */
public class Loader extends RelativeLayout {
    private static final int UNDEFINE_COLOR = -1;
    private boolean customLayoutParams;
    private final int distanceToBottom;
    private final int loaderImageMarginTopText;
    private final int loaderMessageFont;
    private final int loaderMessageStyle;
    private final int loaderSize;
    private String message;
    private final ProgressWheel spinnerImageView;
    private TextView textView;
    private ImageView warningImageView;

    public Loader(Context context, AttributeSet attrs) {
        super(context, attrs);
        this.customLayoutParams = false;
        TypedArray typedArrayObtainStyledAttributes = context.getTheme().obtainStyledAttributes(attrs, R.styleable.Loader, 0, 0);
        this.message = typedArrayObtainStyledAttributes.getString(R.styleable.Loader_loader_message);
        this.loaderMessageStyle = typedArrayObtainStyledAttributes.getResourceId(R.styleable.Loader_loader_message_style, R.style.Avenir_Roman_B2_D);
        this.loaderMessageFont = typedArrayObtainStyledAttributes.getResourceId(R.styleable.Loader_loader_message_font, R.font.avenir_roman);
        this.distanceToBottom = typedArrayObtainStyledAttributes.getDimensionPixelSize(R.styleable.Loader_distance_to_bottom, 0);
        int color = typedArrayObtainStyledAttributes.getColor(R.styleable.Loader_progress_wheel_background, -1);
        this.loaderImageMarginTopText = typedArrayObtainStyledAttributes.getDimensionPixelSize(R.styleable.Loader_loader_image_margin_top, getResources().getDimensionPixelSize(R.dimen.loader_image_margin_top));
        this.loaderSize = typedArrayObtainStyledAttributes.getDimensionPixelSize(R.styleable.Loader_progress_wheel_size, getResources().getDimensionPixelSize(R.dimen.loader_width));
        ProgressWheel progressWheel = new ProgressWheel(context, attrs);
        this.spinnerImageView = progressWheel;
        if (color != -1) {
            progressWheel.setBackgroundColor(color);
        }
        if (!isInEditMode()) {
            initializeCustomPadding(typedArrayObtainStyledAttributes);
            initialize();
        }
        typedArrayObtainStyledAttributes.recycle();
    }

    public Loader(Context context, int distanceToBottomDp, int[] paddingValues) {
        super(context);
        this.customLayoutParams = false;
        this.distanceToBottom = (int) TypedValue.applyDimension(1, distanceToBottomDp, context.getResources().getDisplayMetrics());
        this.loaderImageMarginTopText = context.getResources().getDimensionPixelSize(R.dimen.loader_image_margin_top);
        this.loaderSize = context.getResources().getDimensionPixelSize(R.dimen.loader_width);
        this.spinnerImageView = new ProgressWheel(getContext());
        this.loaderMessageStyle = R.style.Avenir_Roman_B2_D;
        this.loaderMessageFont = R.font.avenir_roman;
        if (isInEditMode()) {
            return;
        }
        initializeCustomPadding(paddingValues);
        initialize();
    }

    private void initializeCustomPadding(TypedArray attributes) {
        if (attributes == null) {
            return;
        }
        if (attributes.hasValue(R.styleable.Loader_padding)) {
            int[] iArr = new int[4];
            int dimensionPixelSize = attributes.getDimensionPixelSize(R.styleable.Loader_padding, 0);
            for (int i = 0; i < 4; i++) {
                iArr[i] = dimensionPixelSize;
            }
            initializeCustomPadding(iArr);
            return;
        }
        boolean zHasValue = attributes.hasValue(R.styleable.Loader_padding_left);
        boolean zHasValue2 = attributes.hasValue(R.styleable.Loader_padding_top);
        boolean zHasValue3 = attributes.hasValue(R.styleable.Loader_padding_right);
        boolean zHasValue4 = attributes.hasValue(R.styleable.Loader_padding_bottom);
        if (zHasValue || zHasValue2 || zHasValue3 || zHasValue4) {
            initializeCustomPadding(new int[]{attributes.getDimensionPixelSize(R.styleable.Loader_padding_left, 0), attributes.getDimensionPixelSize(R.styleable.Loader_padding_top, 0), attributes.getDimensionPixelSize(R.styleable.Loader_padding_right, 0), attributes.getDimensionPixelSize(R.styleable.Loader_padding_bottom, 0)});
        }
    }

    private void initializeCustomPadding(int[] paddingValues) {
        setPadding(paddingValues[0], paddingValues[1], paddingValues[2], paddingValues[3]);
        this.customLayoutParams = true;
    }

    private void initialize() {
        if (!this.customLayoutParams) {
            setPadding(0, getResources().getDimensionPixelSize(R.dimen.loader_padding_top), 0, 0);
        }
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-2, -2);
        this.textView = new TextView(getContext());
        layoutParams.addRule(14);
        ViewUtil.setIdToView(this.textView);
        this.textView.setTextAppearance(this.loaderMessageStyle);
        this.textView.setTypeface(DisneyFonts.getTypeface(getContext(), this.loaderMessageFont));
        this.textView.setGravity(17);
        this.textView.setLayoutParams(layoutParams);
        String str = this.message;
        if (str != null) {
            this.textView.setText(str);
        }
        int i = this.loaderSize;
        RelativeLayout.LayoutParams layoutParams2 = new RelativeLayout.LayoutParams(i, i);
        if (this.message != null) {
            layoutParams2.setMargins(0, this.loaderImageMarginTopText, 0, 0);
        }
        layoutParams2.addRule(13);
        layoutParams2.addRule(3, this.textView.getId());
        this.spinnerImageView.setLayoutParams(layoutParams2);
        ViewUtil.setIdToView(this.spinnerImageView);
        ImageView imageView = new ImageView(getContext());
        this.warningImageView = imageView;
        imageView.setLayoutParams(layoutParams2);
        this.warningImageView.setVisibility(8);
        this.warningImageView.setImageResource(R.drawable.ic_alert_gray_big);
        RelativeLayout.LayoutParams layoutParams3 = new RelativeLayout.LayoutParams(0, this.distanceToBottom);
        layoutParams3.addRule(14);
        layoutParams3.addRule(3, this.spinnerImageView.getId());
        View view = new View(getContext());
        view.setLayoutParams(layoutParams3);
        addView(this.textView);
        addView(this.spinnerImageView);
        addView(this.warningImageView);
        addView(view);
    }

    @Override // android.view.View
    public float getPivotX() {
        return this.spinnerImageView.getPivotX();
    }

    @Override // android.view.View
    public float getPivotY() {
        return this.spinnerImageView.getPivotY();
    }

    public void showFailure(String message) {
        int dimensionPixelOffset;
        if (message != null) {
            this.textView.setText(message);
            dimensionPixelOffset = getResources().getDimensionPixelOffset(R.dimen.loader_warning_margin_bottom);
        } else {
            dimensionPixelOffset = 0;
        }
        final RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams) this.spinnerImageView.getLayoutParams();
        layoutParams.setMargins(0, dimensionPixelOffset, 0, 0);
        layoutParams.addRule(14);
        AnimatorSet scalingAnimatorSet = getScalingAnimatorSet(this.spinnerImageView, 1.0f, 1.05f, 200);
        AnimatorSet scalingAnimatorSet2 = getScalingAnimatorSet(this.spinnerImageView, 1.05f, 0.0f, 400);
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.playSequentially(scalingAnimatorSet, scalingAnimatorSet2);
        AnimatorSet scalingAnimatorSet3 = getScalingAnimatorSet(this.warningImageView, 1.05f, 1.0f, 200);
        AnimatorSet scalingAnimatorSet4 = getScalingAnimatorSet(this.warningImageView, 0.0f, 1.05f, 400);
        final AnimatorSet animatorSet2 = new AnimatorSet();
        animatorSet2.playSequentially(scalingAnimatorSet4, scalingAnimatorSet3);
        animatorSet.addListener(new AnimatorListenerAdapter() { // from class: com.disney.wdpro.support.widget.Loader.1
            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animation) {
                super.onAnimationEnd(animation);
                Loader.this.spinnerImageView.setLayoutParams(layoutParams);
                Loader.this.warningImageView.setLayoutParams(layoutParams);
                Loader.this.spinnerImageView.setVisibility(8);
                Loader.this.warningImageView.setVisibility(0);
                animatorSet2.start();
            }
        });
        animatorSet.start();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public AnimatorSet getScalingAnimatorSet(View view, float fromValue, float toValue, int duration) {
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.playTogether(ObjectAnimator.ofFloat(view, "scaleX", fromValue, toValue), ObjectAnimator.ofFloat(view, "scaleY", fromValue, toValue));
        animatorSet.setDuration(duration);
        return animatorSet;
    }

    public void retry() {
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(this.textView, AnimUtils.ALPHA_PROPERTY_NAME, 1.0f, 0.0f);
        ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(this.warningImageView, AnimUtils.ALPHA_PROPERTY_NAME, 1.0f, 0.0f);
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.playTogether(objectAnimatorOfFloat, objectAnimatorOfFloat2);
        animatorSet.setDuration(300L);
        animatorSet.addListener(new AnimatorListenerAdapter() { // from class: com.disney.wdpro.support.widget.Loader.2
            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animation) {
                Loader.this.warningImageView.setVisibility(8);
                Loader.this.warningImageView.setAlpha(1.0f);
                Loader loader = Loader.this;
                loader.getScalingAnimatorSet(loader.spinnerImageView, 0.0f, 1.0f, 100).start();
                Loader.this.spinnerImageView.reset();
                Loader.this.spinnerImageView.setVisibility(0);
                Loader.this.textView.setText(Loader.this.message);
                Loader.this.textView.setAlpha(1.0f);
                super.onAnimationEnd(animation);
            }
        });
        animatorSet.start();
    }

    public void setMessage(String title) {
        if (title != null) {
            this.textView.setText(title);
            ((RelativeLayout.LayoutParams) this.spinnerImageView.getLayoutParams()).setMargins(0, this.loaderImageMarginTopText, 0, 0);
            this.spinnerImageView.invalidate();
            this.textView.invalidate();
        }
    }

    public void close(AnimatorListenerAdapter listener) {
        AnimatorSet scalingAnimatorSet = getScalingAnimatorSet(this, 1.0f, 1.05f, 200);
        AnimatorSet scalingAnimatorSet2 = getScalingAnimatorSet(this, 1.05f, 0.0f, 400);
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.playSequentially(scalingAnimatorSet, scalingAnimatorSet2);
        animatorSet.addListener(listener);
        animatorSet.start();
    }

    public void changeProgressWheelSizeFactor(float sizeFactor) {
        this.spinnerImageView.changeSizeFactor(sizeFactor);
    }

    @Override // android.view.View
    public void setVisibility(int visibility) {
        super.setVisibility(visibility);
        this.spinnerImageView.setVisibility(visibility);
        this.textView.setVisibility(visibility);
    }
}
