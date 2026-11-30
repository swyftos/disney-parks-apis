package com.disney.wdpro.ticketcommerce.ui.delegates;

import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.ticketcommerce.R;
import com.disney.wdpro.ticketcommerce.ui.model.CalendarErrorDrawerItem;
import com.disney.wdpro.ticketcommerce.ui.util.TextUtils;
import com.disney.wdpro.ticketcommerce.util.TicketCommerceConstants;
import com.disney.wdpro.ticketsandpasses.linking.utils.StringUtils;
import com.google.common.base.y;
import java.util.List;

/* JADX INFO: loaded from: classes28.dex */
public class CalendarErrorDrawerDelegateAdapter implements com.disney.wdpro.commons.adapter.c<CalendarErrorDrawerViewHolder, CalendarErrorDrawerItem> {

    public static class CalendarErrorDrawerViewHolder extends RecyclerView.g0 {
        private TextView description;
        private TextView title;

        public CalendarErrorDrawerViewHolder(ViewGroup viewGroup, int i) {
            super(LayoutInflater.from(viewGroup.getContext()).inflate(i, viewGroup, false));
            this.title = (TextView) ((RecyclerView.g0) this).itemView.findViewById(R.id.textview_title);
            this.description = (TextView) ((RecyclerView.g0) this).itemView.findViewById(R.id.textview_description);
        }
    }

    public /* bridge */ /* synthetic */ void onBindViewHolder(RecyclerView.g0 g0Var, com.disney.wdpro.commons.adapter.g gVar, List list) {
        super.onBindViewHolder(g0Var, gVar, list);
    }

    public CalendarErrorDrawerViewHolder onCreateViewHolder(ViewGroup viewGroup) {
        return new CalendarErrorDrawerViewHolder(viewGroup, R.layout.item_calendar_error_section);
    }

    public void onBindViewHolder(CalendarErrorDrawerViewHolder calendarErrorDrawerViewHolder, CalendarErrorDrawerItem calendarErrorDrawerItem) {
        if (y.b(calendarErrorDrawerItem.getTitle())) {
            calendarErrorDrawerViewHolder.title.setText(calendarErrorDrawerViewHolder.title.getContext().getString(R.string.calendar_error_title));
        } else {
            calendarErrorDrawerViewHolder.title.setText(TextUtils.createSpannedFromHtml(calendarErrorDrawerItem.getTitle()));
        }
        if (y.b(calendarErrorDrawerItem.getDescription())) {
            calendarErrorDrawerViewHolder.description.setText(calendarErrorDrawerViewHolder.description.getContext().getString(R.string.calendar_error_description).replace(TicketCommerceConstants.DATES_VARIABLE, android.text.TextUtils.join(StringUtils.LABEL_SEPARATOR, calendarErrorDrawerItem.getUnavailableDates())).replace("[numDays]", String.valueOf(calendarErrorDrawerItem.getNumDays())));
        } else {
            calendarErrorDrawerViewHolder.description.setText(TextUtils.createSpannedFromHtml(calendarErrorDrawerItem.getDescription().replace(TicketCommerceConstants.DATES_VARIABLE, android.text.TextUtils.join(StringUtils.LABEL_SEPARATOR, calendarErrorDrawerItem.getUnavailableDates())).replace("[numDays]", String.valueOf(calendarErrorDrawerItem.getNumDays()))));
        }
    }
}
