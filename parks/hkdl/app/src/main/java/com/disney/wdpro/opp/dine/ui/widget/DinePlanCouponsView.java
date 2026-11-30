package com.disney.wdpro.opp.dine.ui.widget;

import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import java.util.List;
import rx.j;
import rx.l;

/* JADX INFO: loaded from: hkdl-dex\classes8.dex */
public class DinePlanCouponsView extends FrameLayout {
    private int couponFontColor;
    private ViewGroup couponsContainer;
    private int couponsFontSize;
    private String negativeTextFormat;

    public DinePlanCouponsView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        a(context, attributeSet);
    }

    private void b(TextView textView, int i) {
        textView.setTextSize(0, getResources().getDimension(i));
    }

    private void c(TextView textView, int i) {
        textView.setTextColor(androidx.core.content.a.getColor(getContext(), i));
    }

    private void setAttrs(AttributeSet attributeSet) {
        if (attributeSet == null) {
            return;
        }
        TypedArray typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, l.DinePlanCouponsView, 0, 0);
        try {
            int resourceId = typedArrayObtainStyledAttributes.getResourceId(l.DinePlanCouponsView_labelTextSize, rx.c.font_size_16);
            this.couponFontColor = typedArrayObtainStyledAttributes.getResourceId(l.DinePlanCouponsView_couponsTextColor, rx.b.text_dark_blue);
            this.couponsFontSize = typedArrayObtainStyledAttributes.getResourceId(l.DinePlanCouponsView_couponsTextSize, rx.c.font_size_20);
            TextView textView = (TextView) findViewById(rx.f.opp_dine_plan_coupon_title);
            b(textView, resourceId);
            c(textView, this.couponFontColor);
        } finally {
            typedArrayObtainStyledAttributes.recycle();
        }
    }

    public void a(Context context, AttributeSet attributeSet) {
        LayoutInflater.from(context).inflate(rx.h.opp_dine_plan_coupon_view, (ViewGroup) this, true);
        this.couponsContainer = (ViewGroup) findViewById(rx.f.opp_dine_coupon_container);
        this.negativeTextFormat = context.getString(j.opp_dine_cart_item_footer_negative_primary_text);
        setAttrs(attributeSet);
    }

    public void setCouponTitle(String str) {
        ((TextView) findViewById(rx.f.opp_dine_plan_coupon_title)).setText(str);
    }

    public void setCoupons(List<t00.j> list) {
        this.couponsContainer.removeAllViews();
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(getContext());
        Resources resources = getResources();
        for (t00.j jVar : list) {
            TextView textView = (TextView) layoutInflaterFrom.inflate(rx.h.opp_dine_plan_coupon_text_view, (ViewGroup) this, false);
            String strB = u00.b.b(resources, jVar);
            if (jVar.e()) {
                strB = String.format(this.negativeTextFormat, strB);
            }
            b(textView, this.couponsFontSize);
            c(textView, this.couponFontColor);
            textView.setText(strB);
            this.couponsContainer.addView(textView);
        }
    }
}
