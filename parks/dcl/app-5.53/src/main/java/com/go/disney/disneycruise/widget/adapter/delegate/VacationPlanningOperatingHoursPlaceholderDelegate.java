package com.go.disney.disneycruise.widget.adapter.delegate;

import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.go.disney.disneycruise.R$id;
import com.go.disney.disneycruise.R$layout;
import com.go.disney.disneycruise.widget.adapter.Delegate;
import com.go.disney.disneycruise.widget.adapter.delegate.model.VacationPlanningOperationHoursPlaceholderItem;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
public class VacationPlanningOperatingHoursPlaceholderDelegate implements Delegate<ViewHolder, VacationPlanningOperationHoursPlaceholderItem> {
    @Override // com.go.disney.disneycruise.widget.adapter.Delegate
    public ViewHolder onCreateViewHolder(ViewGroup viewGroup) {
        return new ViewHolder(viewGroup);
    }

    @Override // com.go.disney.disneycruise.widget.adapter.Delegate
    public void onBindViewHolder(ViewHolder viewHolder, VacationPlanningOperationHoursPlaceholderItem vacationPlanningOperationHoursPlaceholderItem) {
        viewHolder.bind(vacationPlanningOperationHoursPlaceholderItem);
    }

    public class ViewHolder extends RecyclerView.ViewHolder {
        private final TextView description;
        private final TextView title;

        public ViewHolder(ViewGroup viewGroup) {
            super(LayoutInflater.from(viewGroup.getContext()).inflate(R$layout.view_vacation_planning_operating_hours_placeholder, viewGroup, false));
            this.description = (TextView) ((RecyclerView.ViewHolder) this).itemView.findViewById(R$id.operation_hours_placeholder_description);
            this.title = (TextView) ((RecyclerView.ViewHolder) this).itemView.findViewById(R$id.operation_hours_placeholder_title);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void bind(VacationPlanningOperationHoursPlaceholderItem vacationPlanningOperationHoursPlaceholderItem) {
            this.description.setText(vacationPlanningOperationHoursPlaceholderItem.getDescription());
            this.title.setText(vacationPlanningOperationHoursPlaceholderItem.getTitle());
        }
    }
}
