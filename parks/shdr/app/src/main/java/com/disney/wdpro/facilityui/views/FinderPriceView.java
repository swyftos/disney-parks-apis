package com.disney.wdpro.facilityui.views;

import android.content.Context;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.disney.wdpro.facilityui.R;
import com.disney.wdpro.facilityui.model.PriceModel;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
public class FinderPriceView extends LinearLayout {
    private TextView priceDecimalTextView;
    private TextView priceIntegerTextView;
    private TextView priceStartFromTextView;
    private TextView priceSymbol;
    private TextView priceUnitTextView;

    public FinderPriceView(Context context) {
        super(context);
    }

    public FinderPriceView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        init();
    }

    public FinderPriceView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        init();
    }

    public FinderPriceView(Context context, AttributeSet attributeSet, int i, int i2) {
        super(context, attributeSet, i, i2);
        init();
    }

    private void init() {
        ((LayoutInflater) getContext().getSystemService("layout_inflater")).inflate(R.layout.finder_price_layout, (ViewGroup) this, true);
        this.priceIntegerTextView = (TextView) findViewById(R.id.price_integer_textview);
        this.priceDecimalTextView = (TextView) findViewById(R.id.price_decimal_textview);
        this.priceStartFromTextView = (TextView) findViewById(R.id.price_start_from);
        this.priceUnitTextView = (TextView) findViewById(R.id.price_unit_textview);
        this.priceSymbol = (TextView) findViewById(R.id.priceSymbol);
    }

    public TextView getPriceStartFromTextView() {
        return this.priceStartFromTextView;
    }

    public void setPriceModel(PriceModel priceModel) {
        if (priceModel == null) {
            return;
        }
        this.priceSymbol.setText(priceModel.getPriceSymbol());
        this.priceIntegerTextView.setText(priceModel.getPriceInteger());
        this.priceDecimalTextView.setText(priceModel.getPriceDecimal());
        this.priceDecimalTextView.setVisibility(8);
        if (TextUtils.isEmpty(priceModel.getPriceUnit())) {
            this.priceUnitTextView.setVisibility(8);
        } else {
            this.priceUnitTextView.setText(priceModel.getPriceUnit());
            this.priceUnitTextView.setVisibility(0);
        }
        this.priceStartFromTextView.setVisibility(priceModel.isShowStartFrom() ? 0 : 8);
    }

    public void setSoldOutStatus(String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        this.priceStartFromTextView.setText(str);
        this.priceSymbol.setVisibility(8);
        this.priceIntegerTextView.setVisibility(8);
        this.priceDecimalTextView.setVisibility(8);
        this.priceUnitTextView.setVisibility(8);
        this.priceStartFromTextView.setVisibility(0);
    }
}
