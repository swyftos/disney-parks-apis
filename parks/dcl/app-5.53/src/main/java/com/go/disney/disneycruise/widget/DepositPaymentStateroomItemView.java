package com.go.disney.disneycruise.widget;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import com.go.disney.disneycruise.R$id;
import com.go.disney.disneycruise.R$layout;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
public class DepositPaymentStateroomItemView extends FrameLayout {
    private Context context;
    private TextView priceTextView;
    private TextView titleTextView;

    public DepositPaymentStateroomItemView(Context context) {
        this(context, null);
    }

    public DepositPaymentStateroomItemView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public DepositPaymentStateroomItemView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.context = context;
        initView(attributeSet, i);
    }

    private void initView(AttributeSet attributeSet, int i) {
        View.inflate(this.context, R$layout.view_deposit_payment_stateroom_item, this);
        this.titleTextView = (TextView) findViewById(R$id.stateroom_title);
        this.priceTextView = (TextView) findViewById(R$id.stateroom_value);
    }

    public void setPrice(String str) {
        this.priceTextView.setText(str);
    }

    public void setTitle(String str) {
        this.titleTextView.setText(str);
    }
}
