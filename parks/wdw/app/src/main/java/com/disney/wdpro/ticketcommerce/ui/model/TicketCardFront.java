package com.disney.wdpro.ticketcommerce.ui.model;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.disney.wdpro.ticketcommerce.R;
import com.disney.wdpro.ticketcommerce.ui.util.TextUtils;

/* JADX INFO: loaded from: classes28.dex */
public class TicketCardFront extends FrameLayout implements c90.a {
    private boolean isTicketConfigurationScreen;
    private LinearLayout.LayoutParams layoutParams;
    private LinearLayout pricePerGroup;
    private View rotationView;
    private TextView textTicketDaysText;
    private TextView textViewTitle;

    public TicketCardFront(Context context, boolean z) {
        this(context, null, z);
    }

    private void initView(Context context) {
        if (this.isTicketConfigurationScreen) {
            LayoutInflater.from(context).inflate(R.layout.card_view_item_configure_screen, (ViewGroup) this, true);
            this.rotationView = findViewById(R.id.more_information_icon_front_blue);
        } else {
            LayoutInflater.from(context).inflate(R.layout.card_view_item_ticket_front, (ViewGroup) this, true);
            this.rotationView = findViewById(R.id.more_information_icon_front);
        }
        this.textTicketDaysText = (TextView) findViewById(R.id.ticket_days_text);
        this.textViewTitle = (TextView) findViewById(R.id.ticket_title);
        this.pricePerGroup = (LinearLayout) findViewById(R.id.price_per_group_container);
        this.layoutParams = new LinearLayout.LayoutParams(-2, -2);
        int dimensionPixelOffset = context.getResources().getDimensionPixelOffset(R.dimen.margin_medium);
        this.layoutParams.setMarginEnd(dimensionPixelOffset);
        this.layoutParams.setMarginStart(dimensionPixelOffset);
    }

    public void addPricePerGroup(View view) {
        this.pricePerGroup.addView(view, this.layoutParams);
    }

    public View getRotationView() {
        return this.rotationView;
    }

    public String getTicketDaysText() {
        return this.textTicketDaysText.getText().toString();
    }

    public String getTitle() {
        return this.textViewTitle.getText().toString();
    }

    public View getView() {
        return this;
    }

    public void hideTicketDaysText() {
        TextView textView = this.textTicketDaysText;
        if (textView != null) {
            textView.setVisibility(8);
        }
    }

    public void removePricePerGroup() {
        LinearLayout linearLayout = this.pricePerGroup;
        if (linearLayout != null) {
            linearLayout.removeAllViews();
        }
    }

    public void setTicketDays(String str) {
        this.textTicketDaysText.setVisibility(0);
        this.textTicketDaysText.setText(str);
    }

    public void setTitle(String str) {
        this.textViewTitle.setText(TextUtils.createSpannedFromHtml(str));
    }

    public TicketCardFront(Context context, AttributeSet attributeSet, boolean z) {
        this(context, attributeSet, 0, z);
    }

    public TicketCardFront(Context context, AttributeSet attributeSet, int i, boolean z) {
        super(context, attributeSet, i);
        this.isTicketConfigurationScreen = z;
        initView(context);
    }
}
