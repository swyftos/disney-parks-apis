package com.disney.wdpro.commercecheckout.ui.fragments.modules;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.commercecheckout.R;
import com.disney.wdpro.commercecheckout.ui.managers.CheckoutResourceManager;
import com.disney.wdpro.commercecheckout.ui.mvp.model.CrossSellSummaryItem;
import com.disney.wdpro.commercecheckout.ui.mvp.model.TicketSummaryItem;
import com.disney.wdpro.commercecheckout.ui.mvp.presenters.SummaryModulePresenter;
import com.disney.wdpro.commercecheckout.ui.mvp.views.ReviewAndPurchaseBaseView;
import com.disney.wdpro.commercecheckout.ui.mvp.views.TicketsSummaryHandlerView;
import com.disney.wdpro.commercecheckout.ui.views.QuantityPerAgeGroupAdapter;
import java.util.List;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
public class SummaryModuleView implements ReviewAndPurchaseBaseView<SummaryModulePresenter>, QuantityPerAgeGroupAdapter.QuantityPerAgeGroupAccessibilityListener, TicketsSummaryHandlerView {
    private Context context;
    private RecyclerView crossSellRecyclerView;
    private View importantDetailsButton;
    private RecyclerView quantityPerAgeGroupRecyclerView;
    private SummaryModulePresenter summaryModulePresenter;
    private View summaryView;

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$inflate$0(View view) {
        this.summaryModulePresenter.importantDetailsClick();
    }

    private void setSubTotalAccessibility(String str, String str2) {
        this.summaryView.findViewById(R.id.ticket_subtotal).setContentDescription(str);
        this.summaryView.findViewById(R.id.ticket_title).setContentDescription(str2);
    }

    @Override // com.disney.wdpro.commercecheckout.ui.views.QuantityPerAgeGroupAdapter.QuantityPerAgeGroupAccessibilityListener
    public String getAccessibilityAgeGroup(String str) {
        return this.summaryModulePresenter.getAccessibilityAgeGroup(str);
    }

    @Override // com.disney.wdpro.commercecheckout.ui.views.QuantityPerAgeGroupAdapter.QuantityPerAgeGroupAccessibilityListener
    public String getAccessibilityQuantity(String str) {
        return this.summaryModulePresenter.getAccessibilityQuantity(str);
    }

    @Override // com.disney.wdpro.commercecheckout.ui.mvp.views.TicketsSummaryHandlerView
    public String getTicketValidOnDate(String str) {
        return this.context.getResources().getString(R.string.summary_module_ticket_valid_on_day, str);
    }

    @Override // com.disney.wdpro.commercecheckout.ui.mvp.views.TicketsSummaryHandlerView
    public String getTicketValidityDate(int i, String str, String str2) {
        return this.context.getResources().getQuantityString(R.plurals.summary_module_ticket_valid_days, i, Integer.valueOf(i), str, str2);
    }

    @Override // com.disney.wdpro.commercecheckout.ui.mvp.views.ReviewAndPurchaseBaseView
    public void hide() {
        this.summaryView.setVisibility(8);
    }

    @Override // com.disney.wdpro.commercecheckout.ui.mvp.views.ReviewAndPurchaseBaseView
    public void inflate(ViewGroup viewGroup) {
        Context context = viewGroup.getContext();
        this.context = context;
        View viewFindViewById = LayoutInflater.from(context).inflate(R.layout.summary_module_view, viewGroup, true).findViewById(R.id.summary_module_view_container);
        this.summaryView = viewFindViewById;
        RecyclerView recyclerViewFindViewById = viewFindViewById.findViewById(R.id.cross_sell_recycler_view);
        this.crossSellRecyclerView = recyclerViewFindViewById;
        recyclerViewFindViewById.setLayoutManager(new LinearLayoutManager(this.context));
        RecyclerView recyclerViewFindViewById2 = this.summaryView.findViewById(R.id.quantity_by_age_group_recycler_view);
        this.quantityPerAgeGroupRecyclerView = recyclerViewFindViewById2;
        recyclerViewFindViewById2.setLayoutManager(new LinearLayoutManager(this.context));
        View viewFindViewById2 = this.summaryView.findViewById(R.id.btn_important_details);
        this.importantDetailsButton = viewFindViewById2;
        viewFindViewById2.setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.commercecheckout.ui.fragments.modules.n0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.a.lambda$inflate$0(view);
            }
        });
        this.summaryModulePresenter.onViewInflated();
    }

    @Override // com.disney.wdpro.commercecheckout.ui.mvp.views.TicketsSummaryHandlerView
    public void setCrossSellSummaries(List<CrossSellSummaryItem> list) {
        this.crossSellRecyclerView.setAdapter(new QuantityPerAgeGroupAdapter.CrossSellSummaryAdapter(list));
    }

    public void setSeeImportantDetailsButtonText(String str) {
        ((TextView) this.importantDetailsButton.findViewById(R.id.important_details_text)).setText(str);
    }

    @Override // com.disney.wdpro.commercecheckout.ui.mvp.views.TicketsSummaryHandlerView
    public void setTicketSummary(TicketSummaryItem ticketSummaryItem, String str, String str2, String str3) {
        ((TextView) this.summaryView.findViewById(R.id.ticket_title)).setText(ticketSummaryItem.getTicketTitle());
        ((TextView) this.summaryView.findViewById(R.id.ticket_subtotal)).setText(ticketSummaryItem.getSubtotal());
        TextView textView = (TextView) this.summaryView.findViewById(R.id.ticket_validity_dates);
        if (ticketSummaryItem.getTicketValidityDates() == null || !this.summaryModulePresenter.shouldShowValidityDates()) {
            textView.setVisibility(8);
        } else {
            textView.setText(ticketSummaryItem.getTicketValidityDates());
            textView.setContentDescription(str3);
        }
        this.quantityPerAgeGroupRecyclerView.setAdapter(new QuantityPerAgeGroupAdapter(ticketSummaryItem.getTicketCountsByAgeGroup(), this.importantDetailsButton, this));
        setSubTotalAccessibility(str2, str);
    }

    @Override // com.disney.wdpro.commercecheckout.ui.mvp.views.ReviewAndPurchaseBaseView
    public void show() {
        this.summaryView.setVisibility(0);
    }

    @Override // com.disney.wdpro.commercecheckout.ui.mvp.views.ReviewAndPurchaseBaseView
    public void init(SummaryModulePresenter summaryModulePresenter, CheckoutResourceManager checkoutResourceManager) {
        this.summaryModulePresenter = summaryModulePresenter;
    }
}
