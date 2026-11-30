package com.disney.wdpro.ticketcommerce.ui.delegates;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.ticketcommerce.R;
import com.disney.wdpro.ticketcommerce.ui.viewitems.DayItem;
import java.util.List;

/* JADX INFO: loaded from: classes28.dex */
public class ChangeNumOfDaysDelegateAdapter implements com.disney.wdpro.commons.adapter.c<ModsDayViewHolder, DayItem> {
    private ModsDayDelegateListener listener;

    public interface ModsDayDelegateListener {
        void onDaySelected(int i);
    }

    public class ModsDayViewHolder extends RecyclerView.g0 {
        private FrameLayout dayLayout;
        private TextView daySelectedTextView;
        private TextView dayTextView;
        private TextView priceTextView;

        public ModsDayViewHolder(ViewGroup viewGroup) {
            super(LayoutInflater.from(viewGroup.getContext()).inflate(R.layout.item_mods_day, viewGroup, false));
            this.dayLayout = (FrameLayout) ((RecyclerView.g0) this).itemView.findViewById(R.id.day_layout);
            this.dayTextView = (TextView) ((RecyclerView.g0) this).itemView.findViewById(R.id.textView_day);
            this.priceTextView = (TextView) ((RecyclerView.g0) this).itemView.findViewById(R.id.textView_mods_price);
            this.daySelectedTextView = (TextView) ((RecyclerView.g0) this).itemView.findViewById(R.id.textView_day_selected);
            ((RecyclerView.g0) this).itemView.setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.ticketcommerce.ui.delegates.ChangeNumOfDaysDelegateAdapter.ModsDayViewHolder.1
                @Override // android.view.View.OnClickListener
                public void onClick(View view) {
                    int adapterPosition = ModsDayViewHolder.this.getAdapterPosition();
                    if (ChangeNumOfDaysDelegateAdapter.this.listener == null || adapterPosition == -1) {
                        return;
                    }
                    ChangeNumOfDaysDelegateAdapter.this.listener.onDaySelected(adapterPosition);
                    ModsDayViewHolder.this.dayLayout.announceForAccessibility(((RecyclerView.g0) ModsDayViewHolder.this).itemView.getResources().getQuantityString(R.plurals.accessibility_after_selection, Integer.parseInt(ModsDayViewHolder.this.dayTextView.getText().toString()), Integer.valueOf(Integer.parseInt(ModsDayViewHolder.this.dayTextView.getText().toString())), ModsDayViewHolder.this.priceTextView.getText().toString()));
                }
            });
        }
    }

    public ChangeNumOfDaysDelegateAdapter(ModsDayDelegateListener modsDayDelegateListener) {
        this.listener = modsDayDelegateListener;
    }

    public /* bridge */ /* synthetic */ void onBindViewHolder(RecyclerView.g0 g0Var, com.disney.wdpro.commons.adapter.g gVar, List list) {
        super.onBindViewHolder(g0Var, gVar, list);
    }

    public ModsDayViewHolder onCreateViewHolder(ViewGroup viewGroup) {
        return new ModsDayViewHolder(viewGroup);
    }

    public void onBindViewHolder(ModsDayViewHolder modsDayViewHolder, DayItem dayItem) {
        String strValueOf = String.valueOf(dayItem.getNumberOfDays());
        modsDayViewHolder.daySelectedTextView.setText(strValueOf);
        modsDayViewHolder.dayTextView.setText(strValueOf);
        modsDayViewHolder.priceTextView.setText(dayItem.getFormattedPrice());
        modsDayViewHolder.daySelectedTextView.setVisibility(dayItem.isSelected() ? 0 : 4);
        modsDayViewHolder.dayTextView.setVisibility(dayItem.isSelected() ? 4 : 0);
        if (dayItem.isStopSale()) {
            Context context = ((RecyclerView.g0) modsDayViewHolder).itemView.getContext();
            ((RecyclerView.g0) modsDayViewHolder).itemView.setOnClickListener(null);
            modsDayViewHolder.dayTextView.setBackgroundResource(R.drawable.unavailable_day_background);
            modsDayViewHolder.dayTextView.setTextColor(context.getColor(R.color.change_day_stop_sale_unavailable_item_color));
            modsDayViewHolder.priceTextView.setText(dayItem.getStopSaleItemCaption());
            modsDayViewHolder.priceTextView.setTextColor(context.getColor(R.color.stop_sale_unavailable_text_color));
        } else {
            Context context2 = ((RecyclerView.g0) modsDayViewHolder).itemView.getContext();
            ((RecyclerView.g0) modsDayViewHolder).itemView.setClickable(true);
            modsDayViewHolder.dayTextView.setBackgroundResource(R.drawable.unselected_day_background);
            modsDayViewHolder.dayTextView.setTextColor(context2.getColor(R.color.text_blue));
            modsDayViewHolder.priceTextView.setTextColor(context2.getColor(R.color.text_dark_blue));
        }
        com.disney.wdpro.support.accessibility.d dVar = new com.disney.wdpro.support.accessibility.d(((RecyclerView.g0) modsDayViewHolder).itemView.getContext());
        if (dayItem.isStopSale()) {
            dVar.f(((RecyclerView.g0) modsDayViewHolder).itemView.getResources().getQuantityString(R.plurals.accessibility_unavailable_day, dayItem.getNumberOfDays(), Integer.valueOf(dayItem.getNumberOfDays())));
        } else if (dayItem.isSelected()) {
            dVar.f(((RecyclerView.g0) modsDayViewHolder).itemView.getResources().getQuantityString(R.plurals.accessibility_selected_day, dayItem.getNumberOfDays(), Integer.valueOf(dayItem.getNumberOfDays()), dayItem.getFormattedPrice()));
        } else {
            dVar.f(((RecyclerView.g0) modsDayViewHolder).itemView.getResources().getQuantityString(R.plurals.accessibility_focus_day, dayItem.getNumberOfDays(), Integer.valueOf(dayItem.getNumberOfDays()), dayItem.getFormattedPrice()));
        }
        modsDayViewHolder.dayLayout.setContentDescription(dVar.toString());
    }
}
