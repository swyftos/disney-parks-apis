package com.disney.wdpro.opp.dine.ui.widget;

import android.content.Context;
import android.graphics.Typeface;
import android.util.AttributeSet;
import android.view.View;
import android.widget.TextSwitcher;
import android.widget.TextView;
import android.widget.ViewSwitcher;
import com.disney.wdpro.opp.dine.R;

/* JADX INFO: loaded from: dlr-dex\classes15.dex */
public class OppDineStepperNumberPicker extends StepperNumberPicker {
    public OppDineStepperNumberPicker(Context context) {
        super(context);
        setupLayout(context);
    }

    private void setupLayout(final Context context) {
        hideDisplayText();
        final Typeface typefaceE = com.disney.wdpro.support.font.a.e(context);
        TextSwitcher numberTextView = getNumberTextView();
        numberTextView.setMinimumWidth(context.getResources().getDimensionPixelSize(R.dimen.opp_dine_cart_item_qty_text_switcher_min_width));
        numberTextView.removeAllViews();
        numberTextView.setFactory(new ViewSwitcher.ViewFactory() { // from class: com.disney.wdpro.opp.dine.ui.widget.OppDineStepperNumberPicker.1
            @Override // android.widget.ViewSwitcher.ViewFactory
            public View makeView() {
                TextView textView = new TextView(OppDineStepperNumberPicker.this.getContext());
                textView.setGravity(17);
                textView.setTypeface(typefaceE);
                textView.setTextSize(0, context.getResources().getDimensionPixelSize(R.dimen.opp_dine_product_stepper_text_size));
                textView.setTextColor(context.getResources().getColor(R.color.sb_NB));
                return textView;
            }
        });
        requestLayout();
    }

    public OppDineStepperNumberPicker(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        setupLayout(context);
    }

    public OppDineStepperNumberPicker(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        setupLayout(context);
    }
}
