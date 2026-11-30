package com.go.disney.disneycruise.widget.adapter.delegate;

import android.text.Html;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.cardview.widget.CardView;
import androidx.recyclerview.widget.RecyclerView;
import com.go.disney.disneycruise.R$id;
import com.go.disney.disneycruise.R$layout;
import com.go.disney.disneycruise.widget.adapter.Delegate;
import com.go.disney.disneycruise.widget.adapter.delegate.model.VacationPlanningTitleSectionItem;

/* JADX INFO: loaded from: classes5.dex */
public class VacationPlanningTitleSectionDelegate implements Delegate<ViewHolder, VacationPlanningTitleSectionItem> {
    private final boolean showBottomSpacing;

    public VacationPlanningTitleSectionDelegate(boolean z) {
        this.showBottomSpacing = z;
    }

    @Override // com.go.disney.disneycruise.widget.adapter.Delegate
    public ViewHolder onCreateViewHolder(ViewGroup viewGroup) {
        return new ViewHolder(viewGroup);
    }

    @Override // com.go.disney.disneycruise.widget.adapter.Delegate
    public void onBindViewHolder(ViewHolder viewHolder, VacationPlanningTitleSectionItem vacationPlanningTitleSectionItem) {
        viewHolder.bind(vacationPlanningTitleSectionItem);
    }

    public class ViewHolder extends RecyclerView.ViewHolder {
        private final View bottomDivider;
        private final CardView cardView;
        private final TextView description;
        private final TextView icon;
        private final TextView title;

        public ViewHolder(ViewGroup viewGroup) {
            super(LayoutInflater.from(viewGroup.getContext()).inflate(R$layout.view_vacation_planning_title_section, viewGroup, false));
            this.cardView = (CardView) this.itemView.findViewById(R$id.card_view);
            this.title = (TextView) this.itemView.findViewById(R$id.title_section_label);
            this.description = (TextView) this.itemView.findViewById(R$id.title_section_description);
            this.icon = (TextView) this.itemView.findViewById(R$id.title_section_icon);
            this.bottomDivider = this.itemView.findViewById(R$id.view_title_section_bottom_divider);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void bind(VacationPlanningTitleSectionItem vacationPlanningTitleSectionItem) {
            this.title.setText(vacationPlanningTitleSectionItem.getTitle());
            this.description.setText(vacationPlanningTitleSectionItem.getDescription());
            this.icon.setText(Html.fromHtml(vacationPlanningTitleSectionItem.getIcon()));
            this.bottomDivider.setVisibility(VacationPlanningTitleSectionDelegate.this.showBottomSpacing ? 4 : 0);
            defineCardViewMargins();
        }

        private void defineCardViewMargins() {
            if (VacationPlanningTitleSectionDelegate.this.showBottomSpacing) {
                return;
            }
            ((ViewGroup.MarginLayoutParams) this.cardView.getLayoutParams()).setMargins(0, 0, 0, 0);
            this.cardView.requestLayout();
        }
    }
}
