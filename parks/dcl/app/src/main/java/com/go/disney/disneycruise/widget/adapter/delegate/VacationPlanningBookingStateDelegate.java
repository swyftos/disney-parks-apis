package com.go.disney.disneycruise.widget.adapter.delegate;

import android.text.Html;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.go.disney.disneycruise.R$id;
import com.go.disney.disneycruise.R$layout;
import com.go.disney.disneycruise.widget.adapter.Delegate;
import com.go.disney.disneycruise.widget.adapter.delegate.model.VacationPlanningBookingStateItem;

/* JADX INFO: loaded from: classes5.dex */
public class VacationPlanningBookingStateDelegate implements Delegate<ViewHolder, VacationPlanningBookingStateItem> {
    @Override // com.go.disney.disneycruise.widget.adapter.Delegate
    public ViewHolder onCreateViewHolder(ViewGroup viewGroup) {
        return new ViewHolder(viewGroup);
    }

    @Override // com.go.disney.disneycruise.widget.adapter.Delegate
    public void onBindViewHolder(ViewHolder viewHolder, VacationPlanningBookingStateItem vacationPlanningBookingStateItem) {
        viewHolder.bind(vacationPlanningBookingStateItem);
    }

    public class ViewHolder extends RecyclerView.ViewHolder {
        private final TextView description;
        private final TextView icon;
        private final TextView title;

        public ViewHolder(ViewGroup viewGroup) {
            super(LayoutInflater.from(viewGroup.getContext()).inflate(R$layout.view_booking_state, viewGroup, false));
            this.title = (TextView) this.itemView.findViewById(R$id.booking_state_label);
            this.description = (TextView) this.itemView.findViewById(R$id.booking_state_description);
            this.icon = (TextView) this.itemView.findViewById(R$id.booking_state_icon);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void bind(VacationPlanningBookingStateItem vacationPlanningBookingStateItem) {
            this.title.setText(vacationPlanningBookingStateItem.getTitle());
            this.description.setText(vacationPlanningBookingStateItem.getDescription());
            this.icon.setText(Html.fromHtml(vacationPlanningBookingStateItem.getIcon()));
        }
    }
}
