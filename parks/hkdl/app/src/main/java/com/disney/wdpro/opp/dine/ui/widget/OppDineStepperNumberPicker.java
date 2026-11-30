package com.disney.wdpro.opp.dine.ui.widget;

import android.content.Context;
import android.graphics.Typeface;
import android.util.AttributeSet;
import android.view.View;
import android.widget.TextSwitcher;
import android.widget.TextView;
import android.widget.ViewSwitcher;

/* JADX INFO: loaded from: hkdl-dex\classes8.dex */
public class OppDineStepperNumberPicker extends StepperNumberPicker {

    class a implements ViewSwitcher.ViewFactory {
        final /* synthetic */ Context val$context;
        final /* synthetic */ Typeface val$typeface;

        a(Typeface typeface, Context context) {
            this.val$typeface = typeface;
            this.val$context = context;
        }

        @Override // android.widget.ViewSwitcher.ViewFactory
        public View makeView() {
            TextView textView = new TextView(OppDineStepperNumberPicker.this.getContext());
            textView.setGravity(17);
            textView.setTypeface(this.val$typeface);
            textView.setTextSize(0, this.val$context.getResources().getDimensionPixelSize(rx.c.opp_dine_product_stepper_text_size));
            textView.setTextColor(this.val$context.getResources().getColor(rx.b.sb_NB));
            return textView;
        }
    }

    public OppDineStepperNumberPicker(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        setupLayout(context);
    }

    private void setupLayout(Context context) {
        p();
        Typeface typefaceD = com.disney.wdpro.support.font.a.d(context);
        TextSwitcher numberTextView = getNumberTextView();
        numberTextView.setMinimumWidth(context.getResources().getDimensionPixelSize(rx.c.opp_dine_cart_item_qty_text_switcher_min_width));
        numberTextView.removeAllViews();
        numberTextView.setFactory(new a(typefaceD, context));
        requestLayout();
    }
}
