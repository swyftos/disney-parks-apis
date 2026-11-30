package com.disney.wdpro.opp.dine.ui.widget;

import android.R;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.util.AttributeSet;
import android.util.Property;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.widget.ImageButton;
import android.widget.RelativeLayout;
import android.widget.TextSwitcher;
import android.widget.TextView;
import android.widget.ViewSwitcher;
import com.disney.wdpro.fnb.commons.views.ViewExtKt;
import rx.k;
import rx.l;

/* JADX INFO: loaded from: hkdl-dex\classes8.dex */
public class StepperNumberPicker extends RelativeLayout {
    private static final Property<View, Float> PROPERTY_NAME = View.ALPHA;
    private int currentValue;
    private TextView displayText;
    private int maxValue;
    private int minValue;
    private ImageButton minusButton;
    private Animation minusIn;
    private Animation minusOut;
    private TextSwitcher numberTextView;
    private ImageButton plusButton;
    private Animation plusIn;
    private Animation plusOut;
    private boolean showInitialAnimation;
    private View stepperContainerView;

    class a implements ViewSwitcher.ViewFactory {
        final /* synthetic */ Context val$context;

        a(Context context) {
            this.val$context = context;
        }

        @Override // android.widget.ViewSwitcher.ViewFactory
        public View makeView() {
            TextView textView = new TextView(this.val$context);
            textView.setGravity(17);
            textView.setTextAppearance(this.val$context, k.TWDCFont_Light_LargeNumberPicker);
            return textView;
        }
    }

    class b extends AnimatorListenerAdapter {
        b() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            super.onAnimationEnd(animator);
            StepperNumberPicker.this.u();
        }
    }

    class c implements View.OnClickListener {
        c() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (StepperNumberPicker.this.currentValue > 0) {
                StepperNumberPicker.this.numberTextView.setInAnimation(StepperNumberPicker.this.minusIn);
                StepperNumberPicker.this.numberTextView.setOutAnimation(StepperNumberPicker.this.minusOut);
                StepperNumberPicker.this.currentValue--;
                StepperNumberPicker.this.numberTextView.setText(String.valueOf(StepperNumberPicker.this.currentValue));
                StepperNumberPicker.this.s();
                StepperNumberPicker.this.r();
            }
            StepperNumberPicker.c(StepperNumberPicker.this);
        }
    }

    class d implements View.OnClickListener {
        d() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (StepperNumberPicker.this.currentValue < StepperNumberPicker.this.maxValue) {
                StepperNumberPicker.this.numberTextView.setInAnimation(StepperNumberPicker.this.plusIn);
                StepperNumberPicker.this.numberTextView.setOutAnimation(StepperNumberPicker.this.plusOut);
                StepperNumberPicker.this.currentValue++;
                StepperNumberPicker.this.numberTextView.setText(String.valueOf(StepperNumberPicker.this.currentValue));
                StepperNumberPicker.this.s();
                StepperNumberPicker.this.r();
            }
            StepperNumberPicker.g(StepperNumberPicker.this);
        }
    }

    public interface e {
    }

    public interface f {
    }

    public StepperNumberPicker(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.minValue = 0;
        this.maxValue = Integer.MAX_VALUE;
        this.showInitialAnimation = true;
        q(context, attributeSet);
        o(context);
    }

    static /* bridge */ /* synthetic */ e c(StepperNumberPicker stepperNumberPicker) {
        stepperNumberPicker.getClass();
        return null;
    }

    static /* bridge */ /* synthetic */ f g(StepperNumberPicker stepperNumberPicker) {
        stepperNumberPicker.getClass();
        return null;
    }

    private void n() {
        this.minusButton.setOnClickListener(new c());
        this.plusButton.setOnClickListener(new d());
    }

    private void o(Context context) {
        View viewInflate = LayoutInflater.from(context).inflate(rx.h.opp_dine_stepper_number_picker, (ViewGroup) this, true);
        ImageButton imageButton = (ImageButton) viewInflate.findViewById(rx.f.minus_button);
        this.minusButton = imageButton;
        ViewExtKt.l(imageButton, "button", "button");
        ImageButton imageButton2 = (ImageButton) viewInflate.findViewById(rx.f.plus_button);
        this.plusButton = imageButton2;
        ViewExtKt.l(imageButton2, "button", "button");
        this.numberTextView = (TextSwitcher) viewInflate.findViewById(rx.f.content_text_view);
        this.displayText = (TextView) viewInflate.findViewById(rx.f.display_text);
        this.stepperContainerView = viewInflate.findViewById(rx.f.stepper_container);
        this.numberTextView.setFactory(new a(context));
        this.plusIn = AnimationUtils.loadAnimation(context, rx.a.slide_in_right);
        this.plusOut = AnimationUtils.loadAnimation(context, rx.a.slide_out_left);
        this.minusIn = AnimationUtils.loadAnimation(context, R.anim.slide_in_left);
        this.minusOut = AnimationUtils.loadAnimation(context, R.anim.slide_out_right);
        this.minusIn.setDuration(150L);
        this.minusOut.setDuration(150L);
        this.plusIn.setDuration(150L);
        this.plusOut.setDuration(150L);
        n();
        if (!this.showInitialAnimation) {
            t();
            return;
        }
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(this, (Property<StepperNumberPicker, Float>) PROPERTY_NAME, 0.0f, 1.0f);
        objectAnimatorOfFloat.setDuration(800L);
        objectAnimatorOfFloat.addListener(new b());
        objectAnimatorOfFloat.start();
    }

    private void q(Context context, AttributeSet attributeSet) {
        this.showInitialAnimation = context.obtainStyledAttributes(attributeSet, l.StepperNumberPicker).getBoolean(l.StepperNumberPicker_showInitialAnim, true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void r() {
        this.minusButton.setEnabled(this.currentValue > this.minValue);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void s() {
        this.plusButton.setEnabled(this.currentValue < this.maxValue);
    }

    private void t() {
        this.minusButton.setScaleX(1.0f);
        this.minusButton.setScaleY(1.0f);
        this.plusButton.setScaleX(1.0f);
        this.plusButton.setScaleY(1.0f);
        this.numberTextView.setScaleX(1.0f);
        this.numberTextView.setScaleY(1.0f);
        setValue(this.currentValue);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void u() {
        this.minusButton.animate().scaleX(1.0f).scaleY(1.0f).setDuration(300L);
        this.plusButton.animate().scaleX(1.0f).scaleY(1.0f).setDuration(300L);
        this.numberTextView.animate().scaleX(1.0f).scaleY(1.0f).setDuration(300L);
        int i = this.currentValue;
        if (i == 0) {
            i = 0;
        }
        setValue(i);
    }

    public TextView getDisplayText() {
        return this.displayText;
    }

    public TextSwitcher getNumberTextView() {
        return this.numberTextView;
    }

    public int getValue() {
        return this.currentValue;
    }

    public void p() {
        this.displayText.setVisibility(8);
        RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams) this.stepperContainerView.getLayoutParams();
        layoutParams.addRule(21, 0);
        this.stepperContainerView.setLayoutParams(layoutParams);
        requestLayout();
    }

    public void setDefaultValue(int i) {
        this.currentValue = i;
    }

    public void setDisplayText(String str) {
        this.displayText.setText(str);
    }

    public void setMaxValueSupported(int i) {
        this.maxValue = i;
    }

    public void setMinValueSupported(int i) {
        this.minValue = i;
    }

    public void setMinusButtonClickListener(e eVar) {
    }

    public void setPlusButtonClickListener(f fVar) {
    }

    public void setValue(int i) {
        if (i <= this.maxValue) {
            this.numberTextView.setText(String.valueOf(i));
            this.currentValue = i;
            r();
            s();
        }
    }

    public void setValueWithoutAnimation(int i) {
        if (i <= this.maxValue) {
            this.numberTextView.setCurrentText(String.valueOf(i));
            this.currentValue = i;
            r();
            s();
        }
    }
}
