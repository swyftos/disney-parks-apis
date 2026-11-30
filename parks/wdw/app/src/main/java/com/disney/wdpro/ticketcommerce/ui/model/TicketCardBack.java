package com.disney.wdpro.ticketcommerce.ui.model;

import android.content.Context;
import android.text.Spanned;
import android.text.method.LinkMovementMethod;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.disney.wdpro.commercecheckout.ui.views.RichTextView;
import com.disney.wdpro.ticketcommerce.R;
import com.disney.wdpro.ticketcommerce.ui.util.BlockoutDatesLinkClickableSpan;
import com.disney.wdpro.ticketcommerce.ui.util.TextUtils;

/* JADX INFO: loaded from: classes28.dex */
public class TicketCardBack extends FrameLayout implements c90.a {
    private View continueButton;
    private View mainContainer;
    private LinearLayout pricePerGroup;
    private View rotationView;
    private TextView textTicketDays;
    private RichTextView textViewDisclaimerPolicies;
    private TextView textViewTitle;

    public TicketCardBack(Context context) {
        this(context, null);
    }

    private void initView(Context context) {
        LayoutInflater.from(context).inflate(R.layout.card_view_item_ticket_back, (ViewGroup) this, true);
        this.mainContainer = findViewById(R.id.pass_information_cardview_back);
        this.rotationView = findViewById(R.id.more_information_icon_back);
        this.continueButton = findViewById(R.id.continue_button);
        this.textTicketDays = (TextView) findViewById(R.id.ticket_days_text);
        this.textViewTitle = (TextView) findViewById(R.id.ticket_title);
        this.textViewDisclaimerPolicies = findViewById(R.id.ticket_disclaimers_policies);
        this.pricePerGroup = (LinearLayout) findViewById(R.id.price_per_group_container);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$setAccessibilityPolicies$0(BlockoutDatesLinkClickableSpan blockoutDatesLinkClickableSpan, View view) {
        blockoutDatesLinkClickableSpan.onClick(this);
    }

    public void addPricePerGroup(View view) {
        this.pricePerGroup.addView(view);
    }

    public View getContinueButton() {
        return this.continueButton;
    }

    public String getDisclaimerPolicies() {
        return this.textViewDisclaimerPolicies.getText().toString();
    }

    public View getRotationView() {
        return this.rotationView;
    }

    public String getTicketDayText() {
        return this.textTicketDays.getText().toString();
    }

    public String getTitle() {
        return this.textViewTitle.getText().toString();
    }

    public View getView() {
        return this;
    }

    public void removePricePerGroup() {
        LinearLayout linearLayout = this.pricePerGroup;
        if (linearLayout != null) {
            linearLayout.removeAllViews();
        }
    }

    public void setAccessibilityPolicies(final BlockoutDatesLinkClickableSpan blockoutDatesLinkClickableSpan) {
        String string = this.textViewDisclaimerPolicies.getContext().getString(R.string.ticket_accessibility_blockout_dates_link);
        this.textViewDisclaimerPolicies.setImportantForAccessibility(1);
        this.mainContainer.setImportantForAccessibility(1);
        this.textViewDisclaimerPolicies.setContentDescription(string);
        if (com.disney.wdpro.support.util.b.u(this.mainContainer.getContext()).x()) {
            this.textViewDisclaimerPolicies.setClickable(true);
            this.textViewDisclaimerPolicies.setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.ticketcommerce.ui.model.e
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    this.a.lambda$setAccessibilityPolicies$0(blockoutDatesLinkClickableSpan, view);
                }
            });
        }
    }

    public void setDisclaimerPolicies(Spanned spanned) {
        this.textViewDisclaimerPolicies.setText(spanned);
        this.textViewDisclaimerPolicies.setAutoLinkMask(1);
        this.textViewDisclaimerPolicies.setMovementMethod(LinkMovementMethod.getInstance());
    }

    public void setTicketDaysText(String str) {
        this.textTicketDays.setVisibility(0);
        this.textTicketDays.setText(str);
    }

    public void setTitle(String str) {
        this.textViewTitle.setText(TextUtils.createSpannedFromHtml(str));
    }

    public TicketCardBack(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public TicketCardBack(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        initView(context);
    }
}
