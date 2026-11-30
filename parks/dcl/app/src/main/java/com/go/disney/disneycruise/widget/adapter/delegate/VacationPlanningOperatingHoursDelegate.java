package com.go.disney.disneycruise.widget.adapter.delegate;

import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.go.disney.disneycruise.R$id;
import com.go.disney.disneycruise.R$layout;
import com.go.disney.disneycruise.widget.adapter.Delegate;
import com.go.disney.disneycruise.widget.adapter.delegate.model.VacationPlanningOperationHoursItem;

/* JADX INFO: loaded from: classes5.dex */
public class VacationPlanningOperatingHoursDelegate implements Delegate<ViewHolder, VacationPlanningOperationHoursItem> {
    @Override // com.go.disney.disneycruise.widget.adapter.Delegate
    public ViewHolder onCreateViewHolder(ViewGroup viewGroup) {
        return new ViewHolder(viewGroup);
    }

    @Override // com.go.disney.disneycruise.widget.adapter.Delegate
    public void onBindViewHolder(ViewHolder viewHolder, VacationPlanningOperationHoursItem vacationPlanningOperationHoursItem) {
        viewHolder.bind(vacationPlanningOperationHoursItem);
    }

    public class ViewHolder extends RecyclerView.ViewHolder {
        private final TextView displayHour;
        private final TextView periodName;

        public ViewHolder(ViewGroup viewGroup) {
            super(LayoutInflater.from(viewGroup.getContext()).inflate(R$layout.view_vacation_planning_operating_hours, viewGroup, false));
            this.periodName = (TextView) this.itemView.findViewById(R$id.period_name);
            this.displayHour = (TextView) this.itemView.findViewById(R$id.display_hour);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void bind(VacationPlanningOperationHoursItem vacationPlanningOperationHoursItem) {
            this.periodName.setText(vacationPlanningOperationHoursItem.getPeriodName());
            this.displayHour.setText(vacationPlanningOperationHoursItem.getDisplayHour());
        }
    }
}
