package com.disney.wdpro.ticketcommerce.ui.delegates;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CheckBox;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.ticketcommerce.R;
import com.disney.wdpro.ticketcommerce.ui.model.CheckboxOptionItem;
import java.util.List;

/* JADX INFO: loaded from: classes28.dex */
public class FlexibleDateOptionDelegateAdapter implements com.disney.wdpro.commons.adapter.c<FlexibleDateOptionViewHolder, CheckboxOptionItem> {
    private FlexibleDatesOptionListener listener;

    public final class FlexibleDateOptionViewHolder extends RecyclerView.g0 {
        private CheckBox checkBox;
        private TextView description;

        private FlexibleDateOptionViewHolder(ViewGroup viewGroup, int i) {
            super(LayoutInflater.from(viewGroup.getContext()).inflate(i, viewGroup, false));
            this.checkBox = (CheckBox) ((RecyclerView.g0) this).itemView.findViewById(R.id.checkbox_option_item);
            this.description = (TextView) ((RecyclerView.g0) this).itemView.findViewById(R.id.option_item_description);
            this.checkBox.setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.ticketcommerce.ui.delegates.FlexibleDateOptionDelegateAdapter.FlexibleDateOptionViewHolder.1
                @Override // android.view.View.OnClickListener
                public void onClick(View view) {
                    if (view instanceof CheckBox) {
                        int adapterPosition = FlexibleDateOptionViewHolder.this.getAdapterPosition();
                        if (FlexibleDateOptionDelegateAdapter.this.listener == null || adapterPosition == -1) {
                            return;
                        }
                        FlexibleDateOptionDelegateAdapter.this.listener.onFlexibleDateSelected(adapterPosition, ((CheckBox) view).isChecked());
                    }
                }
            });
        }
    }

    public interface FlexibleDatesOptionListener {
        void onFlexibleDateSelected(int i, boolean z);
    }

    public FlexibleDateOptionDelegateAdapter(FlexibleDatesOptionListener flexibleDatesOptionListener) {
        this.listener = flexibleDatesOptionListener;
    }

    public /* bridge */ /* synthetic */ void onBindViewHolder(RecyclerView.g0 g0Var, com.disney.wdpro.commons.adapter.g gVar, List list) {
        super.onBindViewHolder(g0Var, gVar, list);
    }

    public FlexibleDateOptionViewHolder onCreateViewHolder(ViewGroup viewGroup) {
        return new FlexibleDateOptionViewHolder(viewGroup, R.layout.item_flexible_date_option);
    }

    public void onBindViewHolder(FlexibleDateOptionViewHolder flexibleDateOptionViewHolder, CheckboxOptionItem checkboxOptionItem) {
        flexibleDateOptionViewHolder.checkBox.setChecked(checkboxOptionItem.isChecked());
        flexibleDateOptionViewHolder.checkBox.setText(checkboxOptionItem.getCheckboxTitle());
        flexibleDateOptionViewHolder.description.setText(checkboxOptionItem.getDescription());
    }
}
