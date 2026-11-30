package com.disney.wdpro.secommerce.ui.views;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.disney.wdpro.secommerce.R;
import com.disney.wdpro.secommerce.SpecialEventCommerceConstants;
import com.disney.wdpro.secommerce.ui.model.PricePerCountItem;
import com.disney.wdpro.secommerce.util.price.PriceUtils;
import java.util.Locale;

/* JADX INFO: loaded from: dlr-dex\classes26.dex */
public class PricePerCountItemView extends LinearLayout {
    private final String CHAR_X;
    private Context context;
    private TextView pricePerCountTextView;
    private TextView subTotalTextView;

    public PricePerCountItemView(Context context) {
        this(context, null);
    }

    public void setPrice(String str) {
        this.pricePerCountTextView.setText(str);
    }

    public void setPricePerCountTextContentDescription(PricePerCountItem pricePerCountItem, String str, String str2, String str3, Locale locale) {
        if (!pricePerCountItem.isDisplayPrice()) {
            TextView textView = this.pricePerCountTextView;
            textView.setContentDescription(textView.getText().toString());
            return;
        }
        this.pricePerCountTextView.setContentDescription(str3.replace("[count]", pricePerCountItem.getCount() + SpecialEventCommerceConstants.WHITESPACE + this.context.getResources().getQuantityString(R.plurals.special_event_ticket, pricePerCountItem.getCount())).replace("[ageGroup]", pricePerCountItem.getAgeGroupText().replace(str, str2)).replace("[price]", PriceUtils.formatCurrency(pricePerCountItem.getPrice(), locale)).replace("x", ""));
    }

    public void setPriceVisibility(int i) {
        this.pricePerCountTextView.setVisibility(i);
    }

    public void setSubTotal(String str) {
        this.subTotalTextView.setText(str);
    }

    public void setSubTotalVisibility(int i) {
        this.subTotalTextView.setVisibility(i);
    }

    public PricePerCountItemView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public PricePerCountItemView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.CHAR_X = "x";
        this.context = context;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R.styleable.PricePerCountItemView, 0, 0);
        try {
            String string = typedArrayObtainStyledAttributes.getString(R.styleable.PricePerCountItemView_pricePerCount);
            String string2 = typedArrayObtainStyledAttributes.getString(R.styleable.PricePerCountItemView_subTotal);
            typedArrayObtainStyledAttributes.recycle();
            ((LayoutInflater) context.getSystemService("layout_inflater")).inflate(R.layout.se_item_ticket_price_per_item, (ViewGroup) this, true);
            this.pricePerCountTextView = (TextView) findViewById(R.id.ticket_price_per_count);
            this.subTotalTextView = (TextView) findViewById(R.id.subtotal_title);
            this.pricePerCountTextView.setText(string);
            this.subTotalTextView.setText(string2);
        } catch (Throwable th) {
            typedArrayObtainStyledAttributes.recycle();
            throw th;
        }
    }
}
