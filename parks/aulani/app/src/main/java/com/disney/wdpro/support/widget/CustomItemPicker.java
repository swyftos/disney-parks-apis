package com.disney.wdpro.support.widget;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.util.AttributeSet;
import android.util.Property;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityEvent;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.TextSwitcher;
import android.widget.TextView;
import android.widget.ViewSwitcher;
import com.disney.wdpro.support.R;
import com.disney.wdpro.support.util.AnimUtils;
import com.fasterxml.jackson.core.util.MinimalPrettyPrinter;
import com.google.common.base.Strings;

/* JADX INFO: loaded from: aulani-dex\classes5.dex */
public class CustomItemPicker extends LinearLayout {
    private static final float COMPLETE_ALPHA = 1.0f;
    private static final int CONTENT_TEXT_VIEW_EMS = 1;
    private static final int FADE_ANIMATION_DURATION = 200;
    public static final int MIN_NUMBER_OF_ITEMS = 0;
    private static final float NORMAL_SCALE = 1.0f;
    private static final int SLIDE_ANIMATION_DURATION = 150;
    private static final float ZERO_ALPHA = 0.0f;
    private static final float ZERO_SCALE = 0.0f;
    private static final int ZOOM_ANIMATION_DURATION = 300;
    private final int contentTextStyle;
    private final TextSwitcher contentTextView;
    private View.OnClickListener delegateClickListener;
    private String itemContentDescription;
    private final TextView itemDescription;
    private final LinearLayout itemLayout;
    private final TextView itemName;
    private int maxItemNumber;
    private int minItemNumber;
    private final Button minusButton;
    private Animation minusIn;
    private Animation minusOut;
    private int numberOfItems;
    private int pluralsRes;
    private final Button plusButton;
    private Animation plusIn;
    private Animation plusOut;

    public CustomItemPicker(final Context context, AttributeSet attrs) {
        super(context, attrs);
        this.minItemNumber = 0;
        this.maxItemNumber = Integer.MAX_VALUE;
        this.pluralsRes = R.plurals.items;
        View viewInflate = LayoutInflater.from(context).inflate(R.layout.custom_items_picker, (ViewGroup) this, true);
        this.contentTextStyle = context.obtainStyledAttributes(attrs, R.styleable.CustomItemPickerView, 0, 0).getResourceId(R.styleable.CustomItemPickerView_contentTextAppearance, R.style.Avenir_Roman_LargeNumberPicker);
        this.minusButton = (Button) viewInflate.findViewById(R.id.minus_button);
        this.plusButton = (Button) viewInflate.findViewById(R.id.plus_button);
        TextSwitcher textSwitcher = (TextSwitcher) viewInflate.findViewById(R.id.content_text_view);
        this.contentTextView = textSwitcher;
        this.itemLayout = (LinearLayout) viewInflate.findViewById(R.id.item_layout);
        this.itemName = (TextView) viewInflate.findViewById(R.id.item_name);
        this.itemDescription = (TextView) viewInflate.findViewById(R.id.item_description);
        textSwitcher.setFactory(new ViewSwitcher.ViewFactory() { // from class: com.disney.wdpro.support.widget.CustomItemPicker$$ExternalSyntheticLambda2
            @Override // android.widget.ViewSwitcher.ViewFactory
            public final View makeView() {
                return this.f$0.m167lambda$new$0$comdisneywdprosupportwidgetCustomItemPicker(context);
            }
        });
        initAnimations();
        initListeners();
        validateItemRange();
    }

    /* JADX INFO: renamed from: lambda$new$0$com-disney-wdpro-support-widget-CustomItemPicker, reason: not valid java name */
    /* synthetic */ View m167lambda$new$0$comdisneywdprosupportwidgetCustomItemPicker(Context context) {
        TextView textView = new TextView(context);
        textView.setGravity(49);
        textView.setTextAppearance(this.contentTextStyle);
        textView.setMinEms(1);
        return textView;
    }

    private void initAnimations() {
        Context context = getContext();
        this.plusIn = AnimationUtils.loadAnimation(context, R.anim.slide_in_right);
        this.plusOut = AnimationUtils.loadAnimation(context, R.anim.slide_out_left);
        this.minusIn = AnimationUtils.loadAnimation(context, android.R.anim.slide_in_left);
        this.minusOut = AnimationUtils.loadAnimation(context, android.R.anim.slide_out_right);
        this.minusIn.setDuration(150L);
        this.minusOut.setDuration(150L);
        this.plusIn.setDuration(150L);
        this.plusOut.setDuration(150L);
    }

    private void initListeners() {
        this.minusButton.setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.support.widget.CustomItemPicker$$ExternalSyntheticLambda0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f$0.m165xf526868(view);
            }
        });
        this.plusButton.setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.support.widget.CustomItemPicker$$ExternalSyntheticLambda1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f$0.m166xfc0e87(view);
            }
        });
        this.minusButton.setAccessibilityDelegate(new View.AccessibilityDelegate() { // from class: com.disney.wdpro.support.widget.CustomItemPicker.1
            @Override // android.view.View.AccessibilityDelegate
            public void onPopulateAccessibilityEvent(View host, AccessibilityEvent event) {
                if (event.getEventType() == 1) {
                    String str = CustomItemPicker.this.getValue() + MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR + CustomItemPicker.this.getResources().getQuantityString(CustomItemPicker.this.pluralsRes, CustomItemPicker.this.getValue()) + MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR + CustomItemPicker.this.getResources().getString(R.string.for_string) + MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR + CustomItemPicker.this.itemContentDescription;
                    CustomItemPicker.this.minusButton.setContentDescription(str);
                    CustomItemPicker.this.contentTextView.setContentDescription(str);
                } else {
                    CustomItemPicker.this.updateContentDescription();
                }
                super.onPopulateAccessibilityEvent(host, event);
            }
        });
        this.plusButton.setAccessibilityDelegate(new View.AccessibilityDelegate() { // from class: com.disney.wdpro.support.widget.CustomItemPicker.2
            @Override // android.view.View.AccessibilityDelegate
            public void onPopulateAccessibilityEvent(View host, AccessibilityEvent event) {
                if (event.getEventType() == 1) {
                    String str = CustomItemPicker.this.getValue() + MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR + CustomItemPicker.this.getResources().getQuantityString(CustomItemPicker.this.pluralsRes, CustomItemPicker.this.getValue()) + MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR + CustomItemPicker.this.getResources().getString(R.string.for_string) + MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR + CustomItemPicker.this.itemContentDescription;
                    CustomItemPicker.this.plusButton.setContentDescription(str);
                    CustomItemPicker.this.contentTextView.setContentDescription(str);
                } else {
                    CustomItemPicker.this.updateContentDescription();
                }
                super.onPopulateAccessibilityEvent(host, event);
            }
        });
    }

    /* JADX INFO: renamed from: lambda$initListeners$1$com-disney-wdpro-support-widget-CustomItemPicker, reason: not valid java name */
    /* synthetic */ void m165xf526868(View view) {
        if (view.isEnabled()) {
            this.contentTextView.setInAnimation(this.minusIn);
            this.contentTextView.setOutAnimation(this.minusOut);
            this.numberOfItems--;
            validateItemRange();
            this.contentTextView.setText(String.valueOf(this.numberOfItems));
            View.OnClickListener onClickListener = this.delegateClickListener;
            if (onClickListener != null) {
                onClickListener.onClick(view);
            }
        }
        this.plusButton.setAccessibilityLiveRegion(0);
        this.minusButton.setAccessibilityLiveRegion(1);
    }

    /* JADX INFO: renamed from: lambda$initListeners$2$com-disney-wdpro-support-widget-CustomItemPicker, reason: not valid java name */
    /* synthetic */ void m166xfc0e87(View view) {
        if (view.isEnabled()) {
            this.contentTextView.setInAnimation(this.plusIn);
            this.contentTextView.setOutAnimation(this.plusOut);
            this.numberOfItems++;
            validateItemRange();
            this.contentTextView.setText(String.valueOf(this.numberOfItems));
            View.OnClickListener onClickListener = this.delegateClickListener;
            if (onClickListener != null) {
                onClickListener.onClick(view);
            }
        }
        this.minusButton.setAccessibilityLiveRegion(0);
        this.plusButton.setAccessibilityLiveRegion(1);
    }

    public void startFadeInAnimation() {
        if (Boolean.TRUE.equals(AnimUtils.isSystemAnimationDurationEnabled(getContext()))) {
            this.minusButton.setScaleX(0.0f);
            this.minusButton.setScaleY(0.0f);
            this.plusButton.setScaleX(0.0f);
            this.plusButton.setScaleY(0.0f);
            ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(this, (Property<CustomItemPicker, Float>) View.ALPHA, 0.0f, 1.0f);
            objectAnimatorOfFloat.setDuration(200L);
            objectAnimatorOfFloat.addListener(new AnimatorListenerAdapter() { // from class: com.disney.wdpro.support.widget.CustomItemPicker.3
                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public void onAnimationEnd(Animator animation) {
                    super.onAnimationEnd(animation);
                    CustomItemPicker.this.startButtonsAnimation();
                }
            });
            objectAnimatorOfFloat.start();
            return;
        }
        setButtonsNormalScale();
    }

    public int getValue() {
        return this.numberOfItems;
    }

    public void initializeValue(int value) {
        this.numberOfItems = value;
        this.contentTextView.setText(String.valueOf(value));
        validateItemRange();
    }

    public void setItemName(int name) {
        setItemName(getContext().getString(name));
    }

    public void showItemDescription(int description) {
        showItemDescription(getContext().getString(description));
    }

    public void setItemDescription(int description) {
        setItemDescription(getContext().getString(description));
    }

    public void setItemName(CharSequence name) {
        this.itemName.setText(name);
        updateContentDescription();
    }

    public void showItemDescription(CharSequence description) {
        if (this.itemDescription.getVisibility() != 0) {
            this.itemDescription.setVisibility(0);
        }
        setItemDescription(description);
    }

    public void setItemDescription(CharSequence description) {
        this.itemDescription.setText(description);
        updateContentDescription();
    }

    public void addButtonListeners(final View.OnClickListener delegateClickListener) {
        this.delegateClickListener = delegateClickListener;
    }

    private void validateItemRange() {
        int i = this.numberOfItems;
        int i2 = this.minItemNumber;
        if (i <= i2) {
            this.numberOfItems = i2;
            setMinusButtonEnabled(false);
        } else {
            setMinusButtonEnabled(true);
        }
        int i3 = this.numberOfItems;
        int i4 = this.maxItemNumber;
        if (i3 >= i4) {
            this.numberOfItems = i4;
            setPlusButtonEnabled(false);
        } else {
            setPlusButtonEnabled(true);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void startButtonsAnimation() {
        this.minusButton.animate().scaleX(1.0f).scaleY(1.0f).setDuration(300L);
        this.plusButton.animate().scaleX(1.0f).scaleY(1.0f).setDuration(300L);
    }

    private void setButtonsNormalScale() {
        this.minusButton.setScaleY(1.0f);
        this.minusButton.setScaleX(1.0f);
        this.plusButton.setScaleY(1.0f);
        this.plusButton.setScaleX(1.0f);
    }

    public void setPlusButtonEnabled(boolean enabled) {
        this.plusButton.setEnabled(enabled);
    }

    public void setMinusButtonEnabled(boolean enabled) {
        this.minusButton.setEnabled(enabled);
    }

    public void updateContentDescription() {
        this.itemLayout.setContentDescription(this.itemContentDescription);
        this.contentTextView.setContentDescription(getValue() + MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR + getResources().getQuantityString(this.pluralsRes, getValue()) + MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR + getResources().getString(R.string.for_string) + MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR + this.itemContentDescription);
        setPlusButtonContentDescription();
        setMinusButtonContentDescription();
    }

    public void setPlusButtonContentDescription() {
        String itemsQuantity = getItemsQuantity();
        String itemName = getItemName();
        this.plusButton.setContentDescription(getResources().getString(R.string.item_picker_cd_button, getContext().getString(R.string.item_cd_increase), itemName, Integer.toString(getValue()), itemsQuantity));
    }

    public void setMinusButtonContentDescription() {
        String itemsQuantity = getItemsQuantity();
        String itemName = getItemName();
        this.minusButton.setContentDescription(getResources().getString(R.string.item_picker_cd_button, getContext().getString(R.string.item_cd_decrease), itemName, Integer.toString(getValue()), itemsQuantity));
    }

    private String getItemName() {
        if (Strings.isNullOrEmpty(this.itemContentDescription)) {
            return this.itemName.getText().toString();
        }
        return this.itemContentDescription;
    }

    private String getItemsQuantity() {
        return getResources().getQuantityString(this.pluralsRes, getValue(), Integer.valueOf(getValue()));
    }

    public void setMinItemNumber(int minItemNumber) {
        this.minItemNumber = minItemNumber;
    }

    public void setMaxItemNumber(int maxItemNumber) {
        this.maxItemNumber = maxItemNumber;
    }

    public int getMinItemNumber() {
        return this.minItemNumber;
    }

    public int getMaxItemNumber() {
        return this.maxItemNumber;
    }

    public String getItemContentDescription() {
        return this.itemContentDescription;
    }

    public void setItemContentDescription(String itemContentDescription) {
        this.itemContentDescription = itemContentDescription;
    }

    public int getPluralsRes() {
        return this.pluralsRes;
    }

    public void setPluralsRes(int pluralsRes) {
        this.pluralsRes = pluralsRes;
    }
}
