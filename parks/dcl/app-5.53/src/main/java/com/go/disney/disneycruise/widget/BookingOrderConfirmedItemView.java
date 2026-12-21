package com.go.disney.disneycruise.widget;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.go.disney.disneycruise.R$id;
import com.go.disney.disneycruise.R$layout;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
public class BookingOrderConfirmedItemView extends FrameLayout {
    private ConstraintLayout container;
    private Context context;
    private String description;
    private TextView descriptionTextView;
    private String price;
    private TextView priceTextView;
    private String title;
    private TextView titleTextView;

    public BookingOrderConfirmedItemView(Context context) {
        this(context, null);
    }

    public BookingOrderConfirmedItemView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public BookingOrderConfirmedItemView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.context = context;
        initView(attributeSet, i);
    }

    private void initView(AttributeSet attributeSet, int i) {
        View.inflate(this.context, R$layout.view_booking_stateroom, this);
        this.titleTextView = (TextView) findViewById(R$id.stateroom_title);
        this.descriptionTextView = (TextView) findViewById(R$id.stateroom_description);
        this.priceTextView = (TextView) findViewById(R$id.stateroom_value);
        this.container = findViewById(R$id.state_confirmed_item_container);
    }

    public void setPrice(String str) {
        this.price = str;
        this.priceTextView.setText(str);
    }

    public void setTitle(String str) {
        this.title = str;
        this.titleTextView.setText(str);
    }

    public void setDescription(String str) {
        this.description = str;
        this.descriptionTextView.setText(str);
    }

    public void setContentDescription(String str) {
        this.container.setContentDescription(str);
    }

    public void setContentDescription() {
        String str;
        String str2;
        String str3 = this.title;
        if (str3 == null || (str = this.price) == null || (str2 = this.description) == null) {
            return;
        }
        this.container.setContentDescription(String.format("%s, %s, %s", str3, str, addSpacingBetweenDigits(str2)));
    }

    private String addSpacingBetweenDigits(String str) {
        return str.replaceAll("(?<=\\d)(?=\\d)", " ");
    }
}
