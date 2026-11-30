package com.disney.wdpro.ticketcommerce.ui.views;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.disney.wdpro.ticketcommerce.R;
import com.disney.wdpro.ticketcommerce.util.prices.PriceUtils;
import l4.h;

/* JADX INFO: loaded from: classes28.dex */
public class PricePerGroupView extends LinearLayout {
    private TextView ageGroupTextView;
    private TextView priceTextView;
    private TextView stepperPriceTextView;

    public PricePerGroupView(Context context) {
        this(context, null);
    }

    public void setAgeGroup(String str) {
        this.ageGroupTextView.setText(str);
    }

    public void setPrice(String str) {
        PriceUtils.setPriceSpannable(h.h(getContext(), R.font.twdc_font_light), str, this.priceTextView);
    }

    public void setStepperPrice(String str) {
        this.stepperPriceTextView.setVisibility(0);
        this.stepperPriceTextView.setText(str);
    }

    public PricePerGroupView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R.styleable.PricePerGroup, 0, 0);
        try {
            String string = typedArrayObtainStyledAttributes.getString(R.styleable.PricePerGroup_titleAgeText);
            String string2 = typedArrayObtainStyledAttributes.getString(R.styleable.PricePerGroup_price);
            String string3 = typedArrayObtainStyledAttributes.getString(R.styleable.PricePerGroup_titleAgeText);
            typedArrayObtainStyledAttributes.recycle();
            ((LayoutInflater) context.getSystemService("layout_inflater")).inflate(R.layout.item_price_per_age_group, (ViewGroup) this, true);
            this.ageGroupTextView = (TextView) findViewById(R.id.textAgeGroup);
            this.priceTextView = (TextView) findViewById(R.id.textPrice);
            this.stepperPriceTextView = (TextView) findViewById(R.id.textStepperPrice);
            this.ageGroupTextView.setText(string);
            this.priceTextView.setText(string2);
            this.stepperPriceTextView.setText(string3);
        } catch (Throwable th) {
            typedArrayObtainStyledAttributes.recycle();
            throw th;
        }
    }
}
