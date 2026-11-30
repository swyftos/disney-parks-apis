package com.disney.wdpro.commercecheckout.ui.fragments.modules;

import android.content.Context;
import android.text.Spannable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.commercecheckout.R;
import com.disney.wdpro.commercecheckout.ui.managers.CheckoutResourceManager;
import com.disney.wdpro.commercecheckout.ui.mvp.model.ApSummaryItem;
import com.disney.wdpro.commercecheckout.ui.mvp.presenters.APSummaryModulePresenter;
import com.disney.wdpro.commercecheckout.ui.mvp.views.AnnualPassSummaryHandlerView;
import com.disney.wdpro.commercecheckout.ui.mvp.views.ReviewAndPurchaseBaseView;
import com.disney.wdpro.commercecheckout.ui.views.ApSummaryViewAdapter;
import com.disney.wdpro.commercecheckout.util.PriceUtils;
import java.util.List;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
public class APSummaryModuleView implements ReviewAndPurchaseBaseView<APSummaryModulePresenter>, AnnualPassSummaryHandlerView {
    private RecyclerView apSummaryRecyclerView;
    private Context context;
    private TextView downPayment;
    private View importantDetailsButton;
    private TextView monthlyPaymentApr;
    private APSummaryModulePresenter summaryModulePresenter;
    private View summaryView;

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$inflate$0(View view) {
        this.summaryModulePresenter.importantDetailsClick();
    }

    @Override // com.disney.wdpro.commercecheckout.ui.mvp.views.ReviewAndPurchaseBaseView
    public void hide() {
        this.summaryView.setVisibility(8);
    }

    @Override // com.disney.wdpro.commercecheckout.ui.mvp.views.AnnualPassSummaryHandlerView
    public void hideDownPaymentContent() {
        this.downPayment.setVisibility(8);
    }

    @Override // com.disney.wdpro.commercecheckout.ui.mvp.views.AnnualPassSummaryHandlerView
    public void hideMonthlyPaymentApr() {
        this.monthlyPaymentApr.setVisibility(8);
    }

    @Override // com.disney.wdpro.commercecheckout.ui.mvp.views.ReviewAndPurchaseBaseView
    public void inflate(ViewGroup viewGroup) {
        Context context = viewGroup.getContext();
        this.context = context;
        View viewFindViewById = LayoutInflater.from(context).inflate(R.layout.ap_summary_module_view, viewGroup, true).findViewById(R.id.ap_summary_module_view_container);
        this.summaryView = viewFindViewById;
        RecyclerView recyclerViewFindViewById = viewFindViewById.findViewById(R.id.ap_summary_recycler_view);
        this.apSummaryRecyclerView = recyclerViewFindViewById;
        recyclerViewFindViewById.setLayoutManager(new LinearLayoutManager(this.context));
        this.importantDetailsButton = this.summaryView.findViewById(R.id.btn_important_details);
        this.monthlyPaymentApr = (TextView) this.summaryView.findViewById(R.id.monthly_payment_apr_content);
        this.downPayment = (TextView) this.summaryView.findViewById(R.id.down_payment_content);
        this.importantDetailsButton.setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.commercecheckout.ui.fragments.modules.g
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.a.lambda$inflate$0(view);
            }
        });
        this.summaryView.setVisibility(8);
        this.summaryModulePresenter.onViewInflated();
    }

    @Override // com.disney.wdpro.commercecheckout.ui.mvp.views.AnnualPassSummaryHandlerView
    public void setApSummary(List<ApSummaryItem> list) {
        this.apSummaryRecyclerView.setAdapter(new ApSummaryViewAdapter(list));
    }

    @Override // com.disney.wdpro.commercecheckout.ui.mvp.views.AnnualPassSummaryHandlerView
    public void setDownPaymentContent(Spannable spannable) {
        this.downPayment.setVisibility(0);
        this.downPayment.setText(spannable);
    }

    @Override // com.disney.wdpro.commercecheckout.ui.mvp.views.AnnualPassSummaryHandlerView
    public void setMonthlyPaymentApr(String str) {
        this.monthlyPaymentApr.setVisibility(0);
        this.monthlyPaymentApr.setText(str);
    }

    public void setSeeImportantDetailsButtonText(String str) {
        ((TextView) this.importantDetailsButton.findViewById(R.id.important_details_text)).setText(str);
    }

    public void setTitle(String str) {
        ((TextView) this.summaryView.findViewById(R.id.ap_summary_header)).setText(str);
    }

    @Override // com.disney.wdpro.commercecheckout.ui.mvp.views.AnnualPassSummaryHandlerView
    public void setTotalContent(String str) {
        ((TextView) this.summaryView.findViewById(R.id.total_before_tax_content)).setText(PriceUtils.buildPriceSpannableForAnnualPasses(str));
    }

    public void setTotalHeader(String str) {
        ((TextView) this.summaryView.findViewById(R.id.total_before_tax_header)).setText(str);
    }

    @Override // com.disney.wdpro.commercecheckout.ui.mvp.views.ReviewAndPurchaseBaseView
    public void show() {
        this.summaryView.setVisibility(0);
    }

    @Override // com.disney.wdpro.commercecheckout.ui.mvp.views.ReviewAndPurchaseBaseView
    public void init(APSummaryModulePresenter aPSummaryModulePresenter, CheckoutResourceManager checkoutResourceManager) {
        this.summaryModulePresenter = aPSummaryModulePresenter;
    }
}
