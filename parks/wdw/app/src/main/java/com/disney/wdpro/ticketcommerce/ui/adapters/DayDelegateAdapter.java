package com.disney.wdpro.ticketcommerce.ui.adapters;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.ticketcommerce.R;
import com.disney.wdpro.ticketcommerce.couchbase.CouchbaseResourceConstants;
import com.disney.wdpro.ticketcommerce.mvp.models.AgeGroup;
import com.disney.wdpro.ticketcommerce.ui.delegates.KNoClickableItemAccessibilityDelegate;
import com.disney.wdpro.ticketcommerce.ui.managers.CouchbaseResourceManager;
import com.disney.wdpro.ticketcommerce.ui.util.provider.TicketCommerceResourceProvider;
import com.disney.wdpro.ticketcommerce.ui.viewitems.DayItem;
import com.google.common.base.y;
import java.util.List;

/* JADX INFO: loaded from: classes28.dex */
public class DayDelegateAdapter implements com.disney.wdpro.commons.adapter.c<DayViewHolder, DayItem>, com.disney.wdpro.commons.adapter.a<DayViewHolder, DayItem> {
    private static final String STANDARD_TICKET_PREFIX = "0_RF_AF_SOF";
    private AgeGroup ageGroup = AgeGroup.ADULT;
    private CouchbaseResourceManager couchbaseResourceManager;
    private DayDelegateListener listener;
    private TicketCommerceResourceProvider ticketCommerceResourceProvider;

    public interface DayDelegateListener {
        void onDaySelected(int i);
    }

    public class DayViewHolder extends RecyclerView.g0 {
        private TextView daySelectedTextView;
        private TextView dayTextView;
        private TextView fromTextView;
        private TextView perDayTextView;
        private LinearLayout priceLayout;
        private TextView priceTextView;

        public DayViewHolder(ViewGroup viewGroup) {
            super(LayoutInflater.from(viewGroup.getContext()).inflate(R.layout.item_day, viewGroup, false));
            this.dayTextView = (TextView) ((RecyclerView.g0) this).itemView.findViewById(R.id.textView_day);
            this.priceLayout = (LinearLayout) ((RecyclerView.g0) this).itemView.findViewById(R.id.layout_price);
            this.priceTextView = (TextView) ((RecyclerView.g0) this).itemView.findViewById(R.id.textView_price);
            this.fromTextView = (TextView) ((RecyclerView.g0) this).itemView.findViewById(R.id.textView_from);
            this.perDayTextView = (TextView) ((RecyclerView.g0) this).itemView.findViewById(R.id.textView_per_day);
            this.daySelectedTextView = (TextView) ((RecyclerView.g0) this).itemView.findViewById(R.id.textView_day_selected);
            ((RecyclerView.g0) this).itemView.setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.ticketcommerce.ui.adapters.DayDelegateAdapter.DayViewHolder.1
                @Override // android.view.View.OnClickListener
                public void onClick(View view) {
                    int adapterPosition = DayViewHolder.this.getAdapterPosition();
                    if (DayDelegateAdapter.this.listener == null || adapterPosition == -1) {
                        return;
                    }
                    DayDelegateAdapter.this.listener.onDaySelected(adapterPosition);
                }
            });
        }
    }

    public DayDelegateAdapter(DayDelegateListener dayDelegateListener, TicketCommerceResourceProvider ticketCommerceResourceProvider, CouchbaseResourceManager couchbaseResourceManager) {
        this.listener = dayDelegateListener;
        this.ticketCommerceResourceProvider = ticketCommerceResourceProvider;
        this.couchbaseResourceManager = couchbaseResourceManager;
    }

    public /* bridge */ /* synthetic */ void onBindViewHolder(RecyclerView.g0 g0Var, com.disney.wdpro.commons.adapter.g gVar, List list) {
        super.onBindViewHolder(g0Var, gVar, list);
    }

    public void setAgeGroup(AgeGroup ageGroup) {
        this.ageGroup = ageGroup;
    }

    public void onBindViewHolderAccessibility(DayViewHolder dayViewHolder, DayItem dayItem) {
        String quantityString;
        boolean zContains = dayItem.getProductInstanceId().contains(STANDARD_TICKET_PREFIX);
        String selectNumberOfDaysString = this.couchbaseResourceManager.getSelectNumberOfDaysString(CouchbaseResourceConstants.ONE_DAY_LABEL);
        if (dayItem.isSelected()) {
            if (dayItem.isShowFromPrices()) {
                quantityString = (dayItem.getNumberOfDays() == 1 && zContains && !y.b(selectNumberOfDaysString)) ? ((RecyclerView.g0) dayViewHolder).itemView.getContext().getResources().getString(R.string.accessibility_one_day_selected, selectNumberOfDaysString) : ((RecyclerView.g0) dayViewHolder).itemView.getContext().getResources().getQuantityString(R.plurals.accessibility_number_of_days_selected, dayItem.getNumberOfDays(), Integer.valueOf(dayItem.getNumberOfDays()), dayItem.getFormattedPrice(), this.ticketCommerceResourceProvider.provideAgeGroupText(this.ageGroup));
            } else {
                quantityString = ((RecyclerView.g0) dayViewHolder).itemView.getContext().getResources().getQuantityString(R.plurals.accessibility_number_of_days_selected_off, dayItem.getNumberOfDays(), Integer.valueOf(dayItem.getNumberOfDays()));
            }
            ((RecyclerView.g0) dayViewHolder).itemView.setAccessibilityDelegate(new KNoClickableItemAccessibilityDelegate());
        } else {
            if (dayItem.isShowFromPrices()) {
                quantityString = (dayItem.getNumberOfDays() == 1 && zContains && !y.b(selectNumberOfDaysString)) ? ((RecyclerView.g0) dayViewHolder).itemView.getContext().getResources().getString(R.string.accessibility_one_day, selectNumberOfDaysString) : ((RecyclerView.g0) dayViewHolder).itemView.getContext().getResources().getQuantityString(R.plurals.accessibility_number_of_days, dayItem.getNumberOfDays(), Integer.valueOf(dayItem.getNumberOfDays()), dayItem.getFormattedPrice(), this.ticketCommerceResourceProvider.provideAgeGroupText(this.ageGroup));
            } else {
                quantityString = ((RecyclerView.g0) dayViewHolder).itemView.getContext().getResources().getQuantityString(R.plurals.accessibility_number_of_days_off, dayItem.getNumberOfDays(), Integer.valueOf(dayItem.getNumberOfDays()));
            }
            ((RecyclerView.g0) dayViewHolder).itemView.setAccessibilityDelegate(null);
        }
        ((RecyclerView.g0) dayViewHolder).itemView.setImportantForAccessibility(1);
        ((RecyclerView.g0) dayViewHolder).itemView.setContentDescription(quantityString);
    }

    public DayViewHolder onCreateViewHolder(ViewGroup viewGroup) {
        return new DayViewHolder(viewGroup);
    }

    public void onBindViewHolder(DayViewHolder dayViewHolder, DayItem dayItem) {
        String selectNumberOfDaysString = this.couchbaseResourceManager.getSelectNumberOfDaysString(CouchbaseResourceConstants.FROM);
        String selectNumberOfDaysString2 = this.couchbaseResourceManager.getSelectNumberOfDaysString(CouchbaseResourceConstants.PER_DAY);
        dayViewHolder.fromTextView.setText(selectNumberOfDaysString);
        dayViewHolder.perDayTextView.setText(selectNumberOfDaysString2);
        dayViewHolder.priceTextView.setText(dayItem.getFormattedPrice());
        dayViewHolder.priceLayout.setVisibility(dayItem.isShowFromPrices() ? 0 : 8);
        if (dayItem.getProductInstanceId().contains(STANDARD_TICKET_PREFIX) && dayItem.getNumberOfDays() == 1) {
            String selectNumberOfDaysString3 = this.couchbaseResourceManager.getSelectNumberOfDaysString(CouchbaseResourceConstants.ONE_DAY_LABEL);
            TextView textView = dayViewHolder.fromTextView;
            if (!y.b(selectNumberOfDaysString3)) {
                selectNumberOfDaysString = selectNumberOfDaysString3;
            }
            textView.setText(selectNumberOfDaysString);
            if (y.b(selectNumberOfDaysString3)) {
                dayViewHolder.perDayTextView.setVisibility(0);
                dayViewHolder.priceTextView.setVisibility(0);
            } else {
                dayViewHolder.perDayTextView.setVisibility(8);
                dayViewHolder.priceTextView.setVisibility(8);
            }
        } else {
            dayViewHolder.perDayTextView.setVisibility(0);
            dayViewHolder.priceTextView.setVisibility(0);
        }
        String strValueOf = String.valueOf(dayItem.getNumberOfDays());
        dayViewHolder.daySelectedTextView.setText(strValueOf);
        dayViewHolder.dayTextView.setText(strValueOf);
        dayViewHolder.daySelectedTextView.setVisibility(dayItem.isSelected() ? 0 : 4);
        dayViewHolder.dayTextView.setVisibility(dayItem.isSelected() ? 4 : 0);
    }
}
