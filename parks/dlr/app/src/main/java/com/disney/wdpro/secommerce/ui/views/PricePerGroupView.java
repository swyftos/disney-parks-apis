package com.disney.wdpro.secommerce.ui.views;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.disney.wdpro.facility.flex.b;
import com.disney.wdpro.secommerce.R;
import com.disney.wdpro.secommerce.util.price.PriceUtils;

/* JADX INFO: loaded from: dlr-dex\classes26.dex */
public class PricePerGroupView extends LinearLayout {
    private TextView ageGroupTextView;
    private Context context;
    private TextView priceTextView;

    public PricePerGroupView(Context context, int i) {
        this(context, null, i);
    }

    public void setAgeGroup(String str, String str2, String str3, String str4, String str5, boolean z) {
        if (z) {
            this.ageGroupTextView.setImportantForAccessibility(1);
            this.priceTextView.setImportantForAccessibility(1);
        }
        str.getClass();
        switch (str) {
            case "allAges":
                this.ageGroupTextView.setText(str5);
                break;
            case "adult":
                this.ageGroupTextView.setText(str2);
                break;
            case "child":
                this.ageGroupTextView.setText(str3);
                if (b.r(this.context).t()) {
                    this.ageGroupTextView.setContentDescription(str4);
                    break;
                }
                break;
        }
    }

    public void setPrice(String str) {
        PriceUtils.setPriceSpannable(String.format(getContext().getString(R.string.ticket_brick_price_prefix), str), this.priceTextView);
    }

    public PricePerGroupView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet);
        this.context = context;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R.styleable.PricePerGroup, 0, 0);
        try {
            String string = typedArrayObtainStyledAttributes.getString(R.styleable.PricePerGroup_titleAgeText);
            String string2 = typedArrayObtainStyledAttributes.getString(R.styleable.PricePerGroup_price);
            typedArrayObtainStyledAttributes.recycle();
            ((LayoutInflater) context.getSystemService("layout_inflater")).inflate(R.layout.se_item_price_per_age_group, (ViewGroup) this, true);
            this.ageGroupTextView = (TextView) findViewById(R.id.textAgeGroup);
            this.priceTextView = (TextView) findViewById(R.id.textPrice);
            LinearLayout linearLayout = (LinearLayout) findViewById(R.id.price_per_group_layout);
            if (i == 0) {
                linearLayout.setPadding(0, 0, 0, 0);
            }
            this.ageGroupTextView.setText(string);
            this.priceTextView.setText(string2);
        } catch (Throwable th) {
            typedArrayObtainStyledAttributes.recycle();
            throw th;
        }
    }
}
