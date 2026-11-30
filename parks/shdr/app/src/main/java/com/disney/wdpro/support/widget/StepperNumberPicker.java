package com.disney.wdpro.support.widget;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.text.TextWatcher;
import android.util.AttributeSet;
import android.util.Property;
import android.util.TypedValue;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.widget.Button;
import android.widget.RelativeLayout;
import android.widget.TextSwitcher;
import android.widget.TextView;
import android.widget.ViewSwitcher;
import com.disney.wdpro.support.R;
import com.disney.wdpro.support.util.ViewUtil;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.sensorsdata.analytics.android.autotrack.aop.SensorsDataAutoTrackHelper;
import com.sensorsdata.analytics.android.sdk.SensorsDataInstrumented;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes4.dex */
public class StepperNumberPicker extends RelativeLayout {
    private static final int DEFAULT_VALUE = 0;
    private static final float ENDING_ANIMATION_VALUE = 1.0f;
    private static final int FADE_ANIMATION_DURATION = 800;
    private static final float NORMAL_SCALE = 1.0f;
    private static final Property<View, Float> PROPERTY_NAME = View.ALPHA;
    private static final int SLIDE_ANIMATION_DURATION = 150;
    private static final float STARTING_ANIMATION_VALUE = 0.0f;
    private static final int ZOOM_ANIMATION_DURATION = 300;
    private int currentValue;
    private TextView displayText;
    private int maxValue;
    private int minValue;
    private Button minusButton;
    private MinusButtonClickListener minusButtonClickListener;
    private Animation minusIn;
    private Animation minusOut;
    private TextSwitcher numberTextView;
    private Button plusButton;
    private PlusButtonClickListener plusButtonClickListener;
    private Animation plusIn;
    private Animation plusOut;

    public interface MinusButtonClickListener {
        void onMinusButtonClicked();
    }

    public interface PlusButtonClickListener {
        void onPlusButtonClicked();
    }

    public StepperNumberPicker(Context context) {
        super(context);
        this.minValue = 0;
        this.maxValue = Integer.MAX_VALUE;
        createNumberPickerView(context);
    }

    public StepperNumberPicker(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.minValue = 0;
        this.maxValue = Integer.MAX_VALUE;
        createNumberPickerView(context);
    }

    public StepperNumberPicker(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.minValue = 0;
        this.maxValue = Integer.MAX_VALUE;
        createNumberPickerView(context);
    }

    private void addButtonListeners() {
        this.minusButton.setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.support.widget.StepperNumberPicker.3
            @Override // android.view.View.OnClickListener
            @SensorsDataInstrumented
            public void onClick(View view) {
                NBSActionInstrumentation.onClickEventEnter(view);
                if (StepperNumberPicker.this.currentValue > 0) {
                    StepperNumberPicker.this.numberTextView.setInAnimation(StepperNumberPicker.this.minusIn);
                    StepperNumberPicker.this.numberTextView.setOutAnimation(StepperNumberPicker.this.minusOut);
                    StepperNumberPicker.this.currentValue--;
                    StepperNumberPicker.this.numberTextView.setText(String.valueOf(StepperNumberPicker.this.currentValue));
                    StepperNumberPicker.this.setPlusButtonState();
                    StepperNumberPicker.this.setMinusButtonState();
                }
                if (StepperNumberPicker.this.minusButtonClickListener != null) {
                    StepperNumberPicker.this.minusButtonClickListener.onMinusButtonClicked();
                }
                SensorsDataAutoTrackHelper.trackViewOnClick(view);
                NBSActionInstrumentation.onClickEventExit();
            }
        });
        this.plusButton.setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.support.widget.StepperNumberPicker.4
            @Override // android.view.View.OnClickListener
            @SensorsDataInstrumented
            public void onClick(View view) {
                NBSActionInstrumentation.onClickEventEnter(view);
                if (StepperNumberPicker.this.currentValue < StepperNumberPicker.this.maxValue) {
                    StepperNumberPicker.this.numberTextView.setInAnimation(StepperNumberPicker.this.plusIn);
                    StepperNumberPicker.this.numberTextView.setOutAnimation(StepperNumberPicker.this.plusOut);
                    StepperNumberPicker.this.currentValue++;
                    StepperNumberPicker.this.numberTextView.setText(String.valueOf(StepperNumberPicker.this.currentValue));
                    StepperNumberPicker.this.setPlusButtonState();
                    StepperNumberPicker.this.setMinusButtonState();
                }
                if (StepperNumberPicker.this.plusButtonClickListener != null) {
                    StepperNumberPicker.this.plusButtonClickListener.onPlusButtonClicked();
                }
                SensorsDataAutoTrackHelper.trackViewOnClick(view);
                NBSActionInstrumentation.onClickEventExit();
            }
        });
    }

    private void createNumberPickerView(final Context context) {
        View viewInflate = LayoutInflater.from(context).inflate(R.layout.stepper_number_picker, (ViewGroup) this, true);
        this.minusButton = (Button) viewInflate.findViewById(R.id.minus_button);
        this.plusButton = (Button) viewInflate.findViewById(R.id.plus_button);
        this.numberTextView = (TextSwitcher) viewInflate.findViewById(R.id.content_text_view);
        this.displayText = (TextView) viewInflate.findViewById(R.id.display_text);
        this.numberTextView.setFactory(new ViewSwitcher.ViewFactory() { // from class: com.disney.wdpro.support.widget.StepperNumberPicker.1
            @Override // android.widget.ViewSwitcher.ViewFactory
            public View makeView() {
                TextView textView = new TextView(context);
                textView.setGravity(17);
                textView.setTextAppearance(context, R.style.Avenir_Roman_LargeNumberPicker);
                return textView;
            }
        });
        this.plusIn = AnimationUtils.loadAnimation(context, R.anim.slide_in_right);
        this.plusOut = AnimationUtils.loadAnimation(context, R.anim.slide_out_left);
        this.minusIn = AnimationUtils.loadAnimation(context, android.R.anim.slide_in_left);
        this.minusOut = AnimationUtils.loadAnimation(context, android.R.anim.slide_out_right);
        this.minusIn.setDuration(150L);
        this.minusOut.setDuration(150L);
        this.plusIn.setDuration(150L);
        this.plusOut.setDuration(150L);
        addButtonListeners();
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(this, (Property<StepperNumberPicker, Float>) PROPERTY_NAME, 0.0f, 1.0f);
        objectAnimatorOfFloat.setDuration(800L);
        objectAnimatorOfFloat.addListener(new AnimatorListenerAdapter() { // from class: com.disney.wdpro.support.widget.StepperNumberPicker.2
            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animator) {
                super.onAnimationEnd(animator);
                StepperNumberPicker.this.startComponentsAnimation();
            }
        });
        objectAnimatorOfFloat.start();
    }

    private int getDpiValue(int i) {
        return (int) TypedValue.applyDimension(1, i, getResources().getDisplayMetrics());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setMinusButtonState() {
        this.minusButton.setEnabled(this.currentValue > this.minValue);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setPlusButtonState() {
        this.plusButton.setEnabled(this.currentValue < this.maxValue);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void startComponentsAnimation() {
        this.minusButton.animate().scaleX(1.0f).scaleY(1.0f).setDuration(300L);
        this.plusButton.animate().scaleX(1.0f).scaleY(1.0f).setDuration(300L);
        this.numberTextView.animate().scaleX(1.0f).scaleY(1.0f).setDuration(300L);
        int i = this.currentValue;
        if (i == 0) {
            i = 0;
        }
        setValue(i);
    }

    public void addTextChangedListener(TextWatcher textWatcher) {
        for (int i = 0; i < this.numberTextView.getChildCount(); i++) {
            ((TextView) this.numberTextView.getChildAt(i)).addTextChangedListener(textWatcher);
        }
    }

    public void changeMinusButtonBackground(int i) {
        setViewBackground(this.minusButton, i);
    }

    public void changePlusButtonBackground(int i) {
        setViewBackground(this.plusButton, i);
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

    public void setMinusButtonClickListener(MinusButtonClickListener minusButtonClickListener) {
        this.minusButtonClickListener = minusButtonClickListener;
    }

    public void setPlusButtonClickListener(PlusButtonClickListener plusButtonClickListener) {
        this.plusButtonClickListener = plusButtonClickListener;
    }

    public void setValue(int i) {
        if (i <= this.maxValue) {
            this.numberTextView.setText(String.valueOf(i));
            this.currentValue = i;
            setMinusButtonState();
            setPlusButtonState();
        }
    }

    public void setViewBackground(View view, int i) {
        view.setBackground(ViewUtil.getDrawable(getContext(), i));
    }
}
