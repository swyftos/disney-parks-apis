package com.disney.wdpro.facilityui.views;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.disney.wdpro.facilityui.R;
import com.disney.wdpro.facilityui.model.PriceModel;
import com.disney.wdpro.support.views.AvenirTextView;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
public class PriceView extends LinearLayout {
    private TextView priceDecimalTextView;
    private AvenirTextView priceIntegerTextView;
    private TextView priceStartFromTextView;
    private TextView priceUnitTextView;

    public PriceView(Context context) {
        super(context);
    }

    public PriceView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        init();
    }

    public PriceView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        init();
    }

    public PriceView(Context context, AttributeSet attributeSet, int i, int i2) {
        super(context, attributeSet, i, i2);
        init();
    }

    private void init() {
        ((LayoutInflater) getContext().getSystemService("layout_inflater")).inflate(R.layout.price_layout, (ViewGroup) this, true);
        this.priceIntegerTextView = (AvenirTextView) findViewById(R.id.price_integer_textview);
        this.priceDecimalTextView = (TextView) findViewById(R.id.price_decimal_textview);
        this.priceUnitTextView = (TextView) findViewById(R.id.price_unit_textview);
        this.priceStartFromTextView = (TextView) findViewById(R.id.price_start_from);
    }

    public void setPriceModel(PriceModel priceModel) {
        if (priceModel == null) {
            return;
        }
        this.priceIntegerTextView.setText(priceModel.getPriceSymbol() + priceModel.getPriceInteger());
        this.priceDecimalTextView.setText(priceModel.getPriceDecimal());
        this.priceUnitTextView.setText(priceModel.getPriceUnit());
        this.priceStartFromTextView.setVisibility(priceModel.isShowStartFrom() ? 0 : 8);
    }
}
