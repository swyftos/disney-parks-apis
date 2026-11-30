package com.disney.wdpro.base_sales_ui_lib.views;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.text.Spanned;
import android.util.AttributeSet;
import android.util.Property;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.disney.wdpro.base_sales_ui_lib.R;

/* JADX INFO: loaded from: dlr-dex\classes30.dex */
public class CustomRadioButtonNumberOfDaysSelection extends LinearLayout {
    private static final float NORMAL_SCALE = 1.0f;
    private static final int PRICE_ANIMATION_DURATION = 250;
    private static final float PRICE_ANIMATION_TRANSLATION = 75.0f;
    private static final int SCALE_ANIMATION_DURATION = 150;
    private static final float ZERO_SCALE = 0.0f;
    private static final float ZOOM_SCALE = 1.02f;
    private TextView daysNumberTextView;
    private TextView minimumTextPricePerDay;
    private View numberOfDaysBackground;
    private LinearLayout priceLayout;
    private TextView startingFromText;

    public CustomRadioButtonNumberOfDaysSelection(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        View viewInflate = LayoutInflater.from(context).inflate(R.layout.ticket_sales_custom_radio_button_ticket_sales, (ViewGroup) this, true);
        this.daysNumberTextView = (TextView) viewInflate.findViewById(R.id.number_of_days_text_view);
        this.minimumTextPricePerDay = (TextView) viewInflate.findViewById(R.id.minimum_price_per_day_text_view);
        this.startingFromText = (TextView) viewInflate.findViewById(R.id.starting_from_text_view);
        this.priceLayout = (LinearLayout) viewInflate.findViewById(R.id.price_layout);
        this.numberOfDaysBackground = viewInflate.findViewById(R.id.number_of_days_background);
    }

    public void hidePriceTextViews() {
        this.priceLayout.setVisibility(8);
        this.startingFromText.setVisibility(8);
    }

    public void setMinimumTextPricePerDay(Spanned spanned) {
        this.minimumTextPricePerDay.setText(spanned);
        this.startingFromText.setVisibility(0);
    }

    public void setNumberOfDays(String str) {
        this.daysNumberTextView.setText(str);
    }

    public void setPolicyText(String str) {
        this.startingFromText.setText(str);
        this.priceLayout.setVisibility(8);
    }

    @Override // android.view.View
    public void setSelected(boolean z) {
        super.setSelected(z);
        if (z) {
            this.startingFromText.setTextAppearance(getContext(), R.style.TWDCFont_Light_C2_D);
            this.minimumTextPricePerDay.setTextAppearance(getContext(), R.style.TWDCFont_Light_H4_D_Bold);
            this.priceLayout.animate().scaleX(ZOOM_SCALE).scaleY(ZOOM_SCALE).setDuration(150L);
            this.numberOfDaysBackground.animate().scaleX(NORMAL_SCALE).scaleY(NORMAL_SCALE).setDuration(150L);
            return;
        }
        this.startingFromText.setTextAppearance(getContext(), R.style.TWDCFont_Light_C3_G);
        this.minimumTextPricePerDay.setTextAppearance(getContext(), R.style.TWDCFont_Light_B2_G);
        this.priceLayout.animate().scaleX(NORMAL_SCALE).scaleY(NORMAL_SCALE).setDuration(150L);
        this.numberOfDaysBackground.animate().scaleX(ZERO_SCALE).scaleY(ZERO_SCALE).setDuration(150L);
    }

    public void startPriceAnimation(long j) {
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(this.priceLayout, (Property<LinearLayout, Float>) View.TRANSLATION_Y, PRICE_ANIMATION_TRANSLATION, ZERO_SCALE);
        objectAnimatorOfFloat.setDuration(250L);
        ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(this.priceLayout, (Property<LinearLayout, Float>) View.ALPHA, ZERO_SCALE, NORMAL_SCALE);
        objectAnimatorOfFloat2.setStartDelay(j);
        objectAnimatorOfFloat2.setDuration(250L);
        objectAnimatorOfFloat2.addListener(new AnimatorListenerAdapter() { // from class: com.disney.wdpro.base_sales_ui_lib.views.CustomRadioButtonNumberOfDaysSelection.1
            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationStart(Animator animator) {
                super.onAnimationStart(animator);
                CustomRadioButtonNumberOfDaysSelection.this.priceLayout.setVisibility(0);
            }
        });
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.playTogether(objectAnimatorOfFloat2, objectAnimatorOfFloat);
        animatorSet.start();
    }
}
