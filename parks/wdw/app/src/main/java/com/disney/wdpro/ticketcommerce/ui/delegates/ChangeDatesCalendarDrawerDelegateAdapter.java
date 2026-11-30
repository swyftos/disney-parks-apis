package com.disney.wdpro.ticketcommerce.ui.delegates;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.commons.x;
import com.disney.wdpro.ticketcommerce.R;
import com.disney.wdpro.ticketcommerce.mvp.interactors.DescriptionInteractorImpl;
import com.disney.wdpro.ticketcommerce.ui.model.ChangeDatesCalendarDrawerItem;
import com.disney.wdpro.ticketcommerce.util.prices.PriceUtils;
import com.google.common.base.y;
import java.util.List;

/* JADX INFO: loaded from: classes28.dex */
public class ChangeDatesCalendarDrawerDelegateAdapter implements com.disney.wdpro.commons.adapter.c<ChangeDatesCalendarDrawerViewHolder, ChangeDatesCalendarDrawerItem>, com.disney.wdpro.commons.adapter.a<ChangeDatesCalendarDrawerViewHolder, ChangeDatesCalendarDrawerItem> {
    private final x time;
    private final TrayLinkListener trayLinkListener;

    public class ChangeDatesCalendarDrawerViewHolder extends RecyclerView.g0 {
        private TextView costToChangeDescription;
        private TextView fromPriceCost;
        private TextView selectedTicket;
        private TextView trayDisclaimer;
        private TextView trayLink;
        private TextView validDates;

        ChangeDatesCalendarDrawerViewHolder(ViewGroup viewGroup) {
            super(LayoutInflater.from(viewGroup.getContext()).inflate(R.layout.item_change_dates_calendar_drawer, viewGroup, false));
            this.selectedTicket = (TextView) ((RecyclerView.g0) this).itemView.findViewById(R.id.selected_ticket);
            this.validDates = (TextView) ((RecyclerView.g0) this).itemView.findViewById(R.id.ticket_valid_dates);
            this.trayDisclaimer = (TextView) ((RecyclerView.g0) this).itemView.findViewById(R.id.tray_disclaimer);
            this.trayLink = (TextView) ((RecyclerView.g0) this).itemView.findViewById(R.id.tray_link);
            this.costToChangeDescription = (TextView) ((RecyclerView.g0) this).itemView.findViewById(R.id.cost_to_change_description);
            this.fromPriceCost = (TextView) ((RecyclerView.g0) this).itemView.findViewById(R.id.from_price_cost);
            this.trayLink.setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.ticketcommerce.ui.delegates.a
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    this.a.lambda$new$0(view);
                }
            });
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void lambda$new$0(View view) {
            ChangeDatesCalendarDrawerDelegateAdapter.this.trayLinkListener.onTrayLinkClicked();
        }
    }

    public interface TrayLinkListener {
        void onTrayLinkClicked();
    }

    public ChangeDatesCalendarDrawerDelegateAdapter(TrayLinkListener trayLinkListener, x xVar) {
        this.trayLinkListener = trayLinkListener;
        this.time = xVar;
    }

    public /* bridge */ /* synthetic */ void onBindViewHolder(RecyclerView.g0 g0Var, com.disney.wdpro.commons.adapter.g gVar, List list) {
        super.onBindViewHolder(g0Var, gVar, list);
    }

    public void onBindViewHolderAccessibility(ChangeDatesCalendarDrawerViewHolder changeDatesCalendarDrawerViewHolder, ChangeDatesCalendarDrawerItem changeDatesCalendarDrawerItem) {
        if (changeDatesCalendarDrawerItem.isRequestAccessibilityFocus()) {
            com.disney.wdpro.support.util.b.u(((RecyclerView.g0) changeDatesCalendarDrawerViewHolder).itemView.getContext()).B(((RecyclerView.g0) changeDatesCalendarDrawerViewHolder).itemView);
            changeDatesCalendarDrawerItem.setRequestAccessibilityFocus(false);
        }
    }

    public ChangeDatesCalendarDrawerViewHolder onCreateViewHolder(ViewGroup viewGroup) {
        return new ChangeDatesCalendarDrawerViewHolder(viewGroup);
    }

    public void onBindViewHolder(ChangeDatesCalendarDrawerViewHolder changeDatesCalendarDrawerViewHolder, ChangeDatesCalendarDrawerItem changeDatesCalendarDrawerItem) {
        changeDatesCalendarDrawerViewHolder.selectedTicket.setText(changeDatesCalendarDrawerItem.getSelectedTicket());
        String ticketValidDateDescription = changeDatesCalendarDrawerItem.getTicketValidDateDescription();
        String str = String.format("%1$s - %2$s", com.disney.wdpro.facilityui.util.g.c(((RecyclerView.g0) changeDatesCalendarDrawerViewHolder).itemView.getContext(), this.time, changeDatesCalendarDrawerItem.getStartDate()), com.disney.wdpro.facilityui.util.g.c(((RecyclerView.g0) changeDatesCalendarDrawerViewHolder).itemView.getContext(), this.time, changeDatesCalendarDrawerItem.getEndDate()));
        if (changeDatesCalendarDrawerItem.isTicketParkHoursEnabled() && changeDatesCalendarDrawerItem.getStartDate() != 0 && changeDatesCalendarDrawerItem.getEndDate() != 0) {
            changeDatesCalendarDrawerViewHolder.validDates.setText(ticketValidDateDescription + DescriptionInteractorImpl.LINE_SEPARATOR + str);
        } else {
            changeDatesCalendarDrawerViewHolder.validDates.setText(ticketValidDateDescription);
        }
        if (!y.b(changeDatesCalendarDrawerItem.getCostToChangeDescription()) && !y.b(changeDatesCalendarDrawerItem.getFromPriceCost())) {
            changeDatesCalendarDrawerViewHolder.fromPriceCost.setText(PriceUtils.formatPriceAddComma(changeDatesCalendarDrawerItem.getFromPriceCost()));
            changeDatesCalendarDrawerViewHolder.costToChangeDescription.setText(changeDatesCalendarDrawerItem.getCostToChangeDescription());
            changeDatesCalendarDrawerViewHolder.fromPriceCost.setVisibility(0);
            changeDatesCalendarDrawerViewHolder.costToChangeDescription.setVisibility(0);
        }
        if (!y.b(changeDatesCalendarDrawerItem.getTrayDisclaimer())) {
            changeDatesCalendarDrawerViewHolder.trayDisclaimer.setText(changeDatesCalendarDrawerItem.getTrayDisclaimer());
            changeDatesCalendarDrawerViewHolder.trayDisclaimer.setVisibility(0);
        } else {
            changeDatesCalendarDrawerViewHolder.trayDisclaimer.setVisibility(8);
        }
        if (y.b(changeDatesCalendarDrawerItem.getTrayLinkText())) {
            return;
        }
        if (!y.b(changeDatesCalendarDrawerItem.getTrayLink())) {
            changeDatesCalendarDrawerViewHolder.trayLink.setPaintFlags(8);
        }
        changeDatesCalendarDrawerViewHolder.trayLink.setText(changeDatesCalendarDrawerItem.getTrayLinkText());
        changeDatesCalendarDrawerViewHolder.trayLink.setVisibility(0);
    }
}
