package com.disney.wdpro.commercecheckout.ui.fragments.modules;

import android.text.Html;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.disney.wdpro.commercecheckout.R;
import com.disney.wdpro.commercecheckout.ui.managers.CheckoutResourceManager;
import com.disney.wdpro.commercecheckout.ui.mvp.presenters.MaxPassSummaryCardViewPresenter;
import com.disney.wdpro.commercecheckout.ui.mvp.views.ReviewAndPurchaseBaseView;
import com.disney.wdpro.commercecheckout.ui.utils.MaxPassSummaryCardUtils;
import com.google.common.collect.n1;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
public class MaxPassSummaryCardView implements ReviewAndPurchaseBaseView<MaxPassSummaryCardViewPresenter> {
    private MaxPassSummaryCardViewPresenter presenter;
    private TextView textViewBottomDescriptionAnnualPass;
    private TextView textViewBottomDescriptionTickets;
    private TextView textViewSubTitle;
    private TextView textViewTitle;
    private TextView textViewTotal;
    private View view;

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$inflate$0(View view) {
        this.presenter.importantDetailsClick();
    }

    @Override // com.disney.wdpro.commercecheckout.ui.mvp.views.ReviewAndPurchaseBaseView
    public void hide() {
        this.view.setVisibility(8);
    }

    @Override // com.disney.wdpro.commercecheckout.ui.mvp.views.ReviewAndPurchaseBaseView
    public void inflate(ViewGroup viewGroup) {
        View viewFindViewById = LayoutInflater.from(viewGroup.getContext()).inflate(R.layout.max_pass_summary_card_module_view, viewGroup, true).findViewById(R.id.max_pass_summary_card_module_view);
        this.view = viewFindViewById;
        this.textViewTitle = (TextView) viewFindViewById.findViewById(R.id.ticket_title);
        this.textViewSubTitle = (TextView) this.view.findViewById(R.id.ticket_subtitle);
        this.textViewBottomDescriptionTickets = (TextView) this.view.findViewById(R.id.bottom_description);
        this.textViewBottomDescriptionAnnualPass = (TextView) this.view.findViewById(R.id.bottom_description_line_two);
        this.textViewTotal = (TextView) this.view.findViewById(R.id.textView_total_price);
        this.view.findViewById(R.id.btn_important_details).setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.commercecheckout.ui.fragments.modules.a0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.a.lambda$inflate$0(view);
            }
        });
        this.presenter.onViewInflated();
    }

    public void setCardTitle(String str) {
        this.textViewTitle.setText(Html.fromHtml(str));
    }

    public void setFrontBottomDescriptionAnnualPass(BigDecimal bigDecimal, int i, String str) {
        this.textViewBottomDescriptionAnnualPass.setVisibility(0);
        this.textViewBottomDescriptionAnnualPass.setText(MaxPassSummaryCardUtils.buildDescriptionSpannable(bigDecimal, i, str, R.string.ap_commerce_per_pass_per_day, this.view.getContext()));
    }

    public void setFrontBottomDescriptionTickets(BigDecimal bigDecimal, int i, String str) {
        this.textViewBottomDescriptionTickets.setVisibility(0);
        this.textViewBottomDescriptionTickets.setText(MaxPassSummaryCardUtils.buildDescriptionSpannable(bigDecimal, i, str, R.string.ap_commerce_per_ticket_per_day, this.view.getContext()));
    }

    public void setSubtitle(String str) {
        String string = this.view.getContext().getString(R.string.ap_commerce_bullet_separator);
        String string2 = this.view.getContext().getString(R.string.ap_commerce_bullet_format);
        String string3 = this.view.getContext().getString(R.string.empty_line);
        ArrayList arrayListJ = n1.j(com.google.common.base.w.g(string).h(str));
        StringBuilder sb = new StringBuilder();
        Iterator it = arrayListJ.iterator();
        while (it.hasNext()) {
            String str2 = (String) it.next();
            sb.append(string2);
            sb.append(" ");
            sb.append(str2);
            if (it.hasNext()) {
                sb.append(string3);
            }
        }
        String string4 = sb.toString();
        if (com.google.common.base.y.b(string4)) {
            this.textViewSubTitle.setVisibility(8);
        } else {
            this.textViewSubTitle.setText(string4);
        }
    }

    public void setTotalPrice(BigDecimal bigDecimal, String str) {
        this.textViewTotal.setText(MaxPassSummaryCardUtils.formatDisplayPrice(str, MaxPassSummaryCardUtils.getDisplayPrice(bigDecimal.doubleValue())));
    }

    @Override // com.disney.wdpro.commercecheckout.ui.mvp.views.ReviewAndPurchaseBaseView
    public void show() {
        this.view.setVisibility(0);
    }

    @Override // com.disney.wdpro.commercecheckout.ui.mvp.views.ReviewAndPurchaseBaseView
    public void init(MaxPassSummaryCardViewPresenter maxPassSummaryCardViewPresenter, CheckoutResourceManager checkoutResourceManager) {
        this.presenter = maxPassSummaryCardViewPresenter;
    }
}
