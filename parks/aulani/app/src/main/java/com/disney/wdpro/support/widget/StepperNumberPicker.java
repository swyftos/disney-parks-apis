package com.disney.wdpro.support.widget;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.content.res.TypedArray;
import android.text.TextWatcher;
import android.util.AttributeSet;
import android.util.Property;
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

/* JADX INFO: loaded from: aulani-dex\classes5.dex */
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
        createNumberPickerView(context, null);
    }

    public StepperNumberPicker(Context context, AttributeSet attrs) {
        super(context, attrs);
        this.minValue = 0;
        this.maxValue = Integer.MAX_VALUE;
        createNumberPickerView(context, attrs);
    }

    public StepperNumberPicker(Context context, AttributeSet attrs, int defStyleAttr) {
        super(context, attrs, defStyleAttr);
        this.minValue = 0;
        this.maxValue = Integer.MAX_VALUE;
        createNumberPickerView(context, attrs);
    }

    private void createNumberPickerView(final Context context, AttributeSet attrs) {
        boolean z = true;
        View viewInflate = LayoutInflater.from(context).inflate(R.layout.stepper_number_picker, (ViewGroup) this, true);
        this.minusButton = (Button) viewInflate.findViewById(R.id.minus_button);
        this.plusButton = (Button) viewInflate.findViewById(R.id.plus_button);
        this.numberTextView = (TextSwitcher) viewInflate.findViewById(R.id.content_text_view);
        this.displayText = (TextView) viewInflate.findViewById(R.id.display_text);
        this.numberTextView.setFactory(new ViewSwitcher.ViewFactory() { // from class: com.disney.wdpro.support.widget.StepperNumberPicker$$ExternalSyntheticLambda0
            @Override // android.widget.ViewSwitcher.ViewFactory
            public final View makeView() {
                return StepperNumberPicker.lambda$createNumberPickerView$0(context);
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
        if (attrs != null) {
            TypedArray typedArrayObtainStyledAttributes = context.getTheme().obtainStyledAttributes(attrs, R.styleable.StepperNumberPicker, 0, 0);
            try {
                z = typedArrayObtainStyledAttributes.getBoolean(R.styleable.StepperNumberPicker_fade_in_animation, true);
                typedArrayObtainStyledAttributes.recycle();
            } catch (Throwable th) {
                typedArrayObtainStyledAttributes.recycle();
                throw th;
            }
        }
        if (z) {
            showComponentsWithAnimation();
        } else {
            showComponents();
        }
    }

    static /* synthetic */ View lambda$createNumberPickerView$0(Context context) {
        TextView textView = new TextView(context);
        textView.setGravity(17);
        textView.setTextAppearance(R.style.Avenir_Roman_LargeNumberPicker);
        return textView;
    }

    private void showComponentsWithAnimation() {
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(this, (Property<StepperNumberPicker, Float>) PROPERTY_NAME, 0.0f, 1.0f);
        objectAnimatorOfFloat.setDuration(800L);
        objectAnimatorOfFloat.addListener(new AnimatorListenerAdapter() { // from class: com.disney.wdpro.support.widget.StepperNumberPicker.1
            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animation) {
                super.onAnimationEnd(animation);
                StepperNumberPicker.this.minusButton.animate().scaleX(1.0f).scaleY(1.0f).setDuration(300L);
                StepperNumberPicker.this.plusButton.animate().scaleX(1.0f).scaleY(1.0f).setDuration(300L);
                StepperNumberPicker.this.numberTextView.animate().scaleX(1.0f).scaleY(1.0f).setDuration(300L);
                StepperNumberPicker stepperNumberPicker = StepperNumberPicker.this;
                stepperNumberPicker.setValue(stepperNumberPicker.currentValue);
            }
        });
        objectAnimatorOfFloat.start();
    }

    private void showComponents() {
        this.minusButton.setScaleX(1.0f);
        this.minusButton.setScaleY(1.0f);
        this.plusButton.setScaleX(1.0f);
        this.plusButton.setScaleY(1.0f);
        this.numberTextView.setScaleX(1.0f);
        this.numberTextView.setScaleY(1.0f);
        setValue(this.currentValue);
    }

    private void addButtonListeners() {
        this.minusButton.setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.support.widget.StepperNumberPicker$$ExternalSyntheticLambda1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f$0.m174xc6f5a69(view);
            }
        });
        this.plusButton.setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.support.widget.StepperNumberPicker$$ExternalSyntheticLambda2
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f$0.m175x99aa0bea(view);
            }
        });
    }

    /* JADX INFO: renamed from: lambda$addButtonListeners$1$com-disney-wdpro-support-widget-StepperNumberPicker, reason: not valid java name */
    /* synthetic */ void m174xc6f5a69(View view) {
        if (this.currentValue > 0) {
            this.numberTextView.setInAnimation(this.minusIn);
            this.numberTextView.setOutAnimation(this.minusOut);
            int i = this.currentValue - 1;
            this.currentValue = i;
            this.numberTextView.setText(String.valueOf(i));
            setPlusButtonState();
            setMinusButtonState();
        }
        MinusButtonClickListener minusButtonClickListener = this.minusButtonClickListener;
        if (minusButtonClickListener != null) {
            minusButtonClickListener.onMinusButtonClicked();
        }
    }

    /* JADX INFO: renamed from: lambda$addButtonListeners$2$com-disney-wdpro-support-widget-StepperNumberPicker, reason: not valid java name */
    /* synthetic */ void m175x99aa0bea(View view) {
        if (this.currentValue < this.maxValue) {
            this.numberTextView.setInAnimation(this.plusIn);
            this.numberTextView.setOutAnimation(this.plusOut);
            int i = this.currentValue + 1;
            this.currentValue = i;
            this.numberTextView.setText(String.valueOf(i));
            setPlusButtonState();
            setMinusButtonState();
        }
        PlusButtonClickListener plusButtonClickListener = this.plusButtonClickListener;
        if (plusButtonClickListener != null) {
            plusButtonClickListener.onPlusButtonClicked();
        }
    }

    public void updateButtonsState() {
        setPlusButtonState();
        setMinusButtonState();
    }

    private void setPlusButtonState() {
        this.plusButton.setEnabled(this.currentValue < this.maxValue);
    }

    private void setMinusButtonState() {
        this.minusButton.setEnabled(this.currentValue > this.minValue);
    }

    public int getValue() {
        return this.currentValue;
    }

    public void setValue(int value) {
        if (value <= this.maxValue) {
            this.numberTextView.setText(String.valueOf(value));
            this.currentValue = value;
            setMinusButtonState();
            setPlusButtonState();
        }
    }

    public void setDefaultValue(int defaultValue) {
        this.currentValue = defaultValue;
    }

    public void setMaxValueSupported(int maxValueSupported) {
        this.maxValue = maxValueSupported;
    }

    public void setMinValueSupported(int minValueSupported) {
        this.minValue = minValueSupported;
    }

    public void setDisplayText(String text) {
        this.displayText.setText(text);
    }

    public void addTextChangedListener(TextWatcher textWatcher) {
        for (int i = 0; i < this.numberTextView.getChildCount(); i++) {
            ((TextView) this.numberTextView.getChildAt(i)).addTextChangedListener(textWatcher);
        }
    }

    public TextView getDisplayText() {
        return this.displayText;
    }

    public TextSwitcher getNumberTextView() {
        return this.numberTextView;
    }

    public void changeMinusButtonBackground(int resDrawableId) {
        setViewBackground(this.minusButton, resDrawableId);
    }

    public void changePlusButtonBackground(int resDrawableId) {
        setViewBackground(this.plusButton, resDrawableId);
    }

    public void setPlusButtonClickListener(PlusButtonClickListener plusButtonClickListener) {
        this.plusButtonClickListener = plusButtonClickListener;
    }

    public void setMinusButtonClickListener(MinusButtonClickListener minusButtonClickListener) {
        this.minusButtonClickListener = minusButtonClickListener;
    }

    public void setViewBackground(View view, int resDrawableId) {
        view.setBackground(ViewUtil.getDrawable(getContext(), resDrawableId));
    }
}
