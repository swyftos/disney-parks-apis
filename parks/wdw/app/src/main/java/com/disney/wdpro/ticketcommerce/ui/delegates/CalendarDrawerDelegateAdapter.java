package com.disney.wdpro.ticketcommerce.ui.delegates;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.AlphaAnimation;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.ticketcommerce.R;
import com.disney.wdpro.ticketcommerce.ui.model.CalendarDrawerItem;
import com.disney.wdpro.ticketcommerce.ui.util.provider.TicketCommerceResourceProvider;
import com.google.common.base.y;
import java.util.List;

/* JADX INFO: loaded from: classes28.dex */
public class CalendarDrawerDelegateAdapter implements com.disney.wdpro.commons.adapter.c<CalendarDrawerViewHolder, CalendarDrawerItem>, com.disney.wdpro.commons.adapter.a<CalendarDrawerViewHolder, CalendarDrawerItem> {
    private static final int FADE_DURATION = 1000;
    private static final int ONE_DAY = 1;
    private boolean animationShown;
    private TicketCommerceResourceProvider ticketCommerceResourceProvider;

    public class CalendarDrawerViewHolder extends RecyclerView.g0 {
        private LinearLayout linearLayoutItemCalendarDrawer;
        private TextView textViewDescription;
        private TextView textViewOneDayTicketDescription;
        private TextView textViewPricePerDay;
        private TextView textViewPricePerTicket;
        private TextView textViewTicketDates;

        public CalendarDrawerViewHolder(ViewGroup viewGroup) {
            super(LayoutInflater.from(viewGroup.getContext()).inflate(R.layout.item_calendar_drawer, viewGroup, false));
            this.textViewPricePerDay = (TextView) ((RecyclerView.g0) this).itemView.findViewById(R.id.tv_calendars_price_per_day);
            this.textViewPricePerTicket = (TextView) ((RecyclerView.g0) this).itemView.findViewById(R.id.tv_calendars_price_per_ticket);
            this.textViewTicketDates = (TextView) ((RecyclerView.g0) this).itemView.findViewById(R.id.tv_calendars_ticket_dates);
            this.textViewDescription = (TextView) ((RecyclerView.g0) this).itemView.findViewById(R.id.tv_calendars_description);
            this.textViewOneDayTicketDescription = (TextView) ((RecyclerView.g0) this).itemView.findViewById(R.id.tv_calendars_one_day_ticket_description);
            this.linearLayoutItemCalendarDrawer = (LinearLayout) ((RecyclerView.g0) this).itemView.findViewById(R.id.item_calendar_drawer_layout);
        }
    }

    public CalendarDrawerDelegateAdapter(TicketCommerceResourceProvider ticketCommerceResourceProvider) {
        this.ticketCommerceResourceProvider = ticketCommerceResourceProvider;
    }

    private void setFadeAnimation(View view) {
        AlphaAnimation alphaAnimation = new AlphaAnimation(0.0f, 1.0f);
        alphaAnimation.setDuration(1000L);
        view.startAnimation(alphaAnimation);
    }

    public /* bridge */ /* synthetic */ void onBindViewHolder(RecyclerView.g0 g0Var, com.disney.wdpro.commons.adapter.g gVar, List list) {
        super.onBindViewHolder(g0Var, gVar, list);
    }

    public void onBindViewHolderAccessibility(CalendarDrawerViewHolder calendarDrawerViewHolder, CalendarDrawerItem calendarDrawerItem) {
        Context context = ((RecyclerView.g0) calendarDrawerViewHolder).itemView.getContext();
        String quantityString = context.getResources().getQuantityString(R.plurals.ticket_configure_calendar_drawer_price_per_day_accessibility, calendarDrawerItem.getNumberOfDays(), calendarDrawerItem.getBdPricePerDay().toString(), Integer.valueOf(calendarDrawerItem.getNumberOfDays()));
        String string = context.getString(R.string.ticket_configure_calendar_drawer_price_per_ticket_accessibility, calendarDrawerItem.getBdPricePerTicket().toString(), this.ticketCommerceResourceProvider.provideAgeGroupText(calendarDrawerItem.getAgeGroup()));
        String quantityString2 = y.b(calendarDrawerItem.getEndDate()) ? context.getResources().getQuantityString(R.plurals.ticket_configure_selected_ticket_valid_days_for_accessibility, 1, calendarDrawerItem.getStartDate()) : context.getResources().getQuantityString(R.plurals.ticket_configure_selected_ticket_valid_days_for_accessibility, 2, calendarDrawerItem.getStartDate(), calendarDrawerItem.getEndDate());
        com.disney.wdpro.support.accessibility.d dVar = new com.disney.wdpro.support.accessibility.d(context);
        dVar.f(calendarDrawerItem.getDateSelectedText());
        dVar.m(quantityString);
        dVar.m(string);
        dVar.m(quantityString2);
        if (calendarDrawerItem.getNumberOfDays() > 1) {
            if (y.b(calendarDrawerItem.getValidityDatesDisclaimer())) {
                dVar.k(R.string.ticket_configure_calendar_drawer_description);
            } else {
                dVar.m(calendarDrawerItem.getValidityDatesDisclaimer());
            }
        }
        calendarDrawerViewHolder.linearLayoutItemCalendarDrawer.setContentDescription(dVar.toString());
        if (calendarDrawerItem.isRequestAccessibilityFocus()) {
            com.disney.wdpro.support.util.b.u(((RecyclerView.g0) calendarDrawerViewHolder).itemView.getContext()).B(((RecyclerView.g0) calendarDrawerViewHolder).itemView);
            calendarDrawerItem.setRequestAccessibilityFocus(false);
        }
    }

    public CalendarDrawerViewHolder onCreateViewHolder(ViewGroup viewGroup) {
        return new CalendarDrawerViewHolder(viewGroup);
    }

    public void onBindViewHolder(CalendarDrawerViewHolder calendarDrawerViewHolder, CalendarDrawerItem calendarDrawerItem) {
        calendarDrawerViewHolder.textViewPricePerDay.setText(calendarDrawerItem.getPricePerDay());
        calendarDrawerViewHolder.textViewPricePerTicket.setText(calendarDrawerItem.getPricePerTicket());
        calendarDrawerViewHolder.textViewTicketDates.setText(calendarDrawerItem.getTicketDates());
        calendarDrawerViewHolder.textViewDescription.setVisibility(calendarDrawerItem.getNumberOfDays() > 1 ? 0 : 8);
        if (!y.b(calendarDrawerItem.getValidityDatesDisclaimer())) {
            calendarDrawerViewHolder.textViewDescription.setText(calendarDrawerItem.getValidityDatesDisclaimer());
        } else {
            calendarDrawerViewHolder.textViewDescription.setText(calendarDrawerViewHolder.textViewDescription.getContext().getString(R.string.ticket_configure_calendar_drawer_description));
        }
        if (!this.animationShown) {
            setFadeAnimation(((RecyclerView.g0) calendarDrawerViewHolder).itemView);
            this.animationShown = true;
        }
        calendarDrawerViewHolder.textViewOneDayTicketDescription.setVisibility(calendarDrawerItem.getTrayOneDayFromPricing() != null ? 0 : 8);
        calendarDrawerViewHolder.textViewOneDayTicketDescription.setText(calendarDrawerItem.getTrayOneDayFromPricing());
        if (y.b(calendarDrawerItem.getTrayOneDayFromPricing())) {
            return;
        }
        calendarDrawerViewHolder.textViewOneDayTicketDescription.setText(calendarDrawerItem.getTrayOneDayFromPricing());
    }
}
