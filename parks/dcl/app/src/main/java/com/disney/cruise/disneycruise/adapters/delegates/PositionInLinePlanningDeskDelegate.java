package com.disney.cruise.disneycruise.adapters.delegates;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.cruise.disneycruise.R$id;
import com.disney.cruise.disneycruise.R$layout;
import com.go.disney.disneycruise.R$plurals;
import com.go.disney.disneycruise.R$string;
import com.go.disney.disneycruise.widget.IconLink;
import com.go.disney.disneycruise.widget.PositionInLineTicker;
import com.go.disney.disneycruise.widget.adapter.Delegate;
import com.go.disney.disneycruise.widget.adapter.delegate.model.VacationPlanningDesk;

/* JADX INFO: loaded from: classes3.dex */
public class PositionInLinePlanningDeskDelegate implements Delegate<ViewHolder, VacationPlanningDesk> {
    private PositionInLineClickListener listener;

    public interface PositionInLineClickListener {
        void onPositionInLineRemoveButtonClicked();
    }

    public PositionInLinePlanningDeskDelegate(PositionInLineClickListener listener) {
        this.listener = listener;
    }

    @Override // com.go.disney.disneycruise.widget.adapter.Delegate
    public ViewHolder onCreateViewHolder(ViewGroup parent) {
        return new ViewHolder(parent);
    }

    @Override // com.go.disney.disneycruise.widget.adapter.Delegate
    public void onBindViewHolder(ViewHolder holder, VacationPlanningDesk desk) {
        holder.bind(desk);
    }

    public class ViewHolder extends RecyclerView.ViewHolder {
        private final PositionInLineTicker positionInLineTicker;
        private final TextView positionSubtitleTextView;
        private final TextView positionTitleTextView;
        private final IconLink removeFromLineButton;

        public ViewHolder(ViewGroup parent) {
            super(LayoutInflater.from(parent.getContext()).inflate(R$layout.view_planning_desk_position_in_line, parent, false));
            this.positionTitleTextView = (TextView) this.itemView.findViewById(R$id.position_in_line_title);
            this.positionSubtitleTextView = (TextView) this.itemView.findViewById(R$id.position_in_line_subtitle);
            this.removeFromLineButton = (IconLink) this.itemView.findViewById(R$id.remove_from_line_button);
            this.positionInLineTicker = (PositionInLineTicker) this.itemView.findViewById(R$id.position_in_line_ticker);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void bind(VacationPlanningDesk desk) {
            this.removeFromLineButton.setText(this.itemView.getContext().getString(R$string.future_cruise_position_remove_cta));
            this.removeFromLineButton.setOnClickListener(new View.OnClickListener() { // from class: com.disney.cruise.disneycruise.adapters.delegates.PositionInLinePlanningDeskDelegate$ViewHolder$$ExternalSyntheticLambda0
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    this.f$0.lambda$bind$0(view);
                }
            });
            setPositionInLine(desk.getGuestPositionInQueue());
            setEnabled(desk);
            initAccessibility(desk);
            if (desk.isFocusedForAccessibility()) {
                this.itemView.postDelayed(new Runnable() { // from class: com.disney.cruise.disneycruise.adapters.delegates.PositionInLinePlanningDeskDelegate$ViewHolder$$ExternalSyntheticLambda1
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f$0.lambda$bind$1();
                    }
                }, 250L);
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void lambda$bind$0(View view) {
            if (PositionInLinePlanningDeskDelegate.this.listener != null) {
                PositionInLinePlanningDeskDelegate.this.listener.onPositionInLineRemoveButtonClicked();
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void lambda$bind$1() {
            this.itemView.sendAccessibilityEvent(8);
        }

        private void setEnabled(VacationPlanningDesk desk) {
            this.removeFromLineButton.setEnabled(desk.isAvailable());
            if (desk.isAvailable()) {
                return;
            }
            this.positionSubtitleTextView.setText(desk.getUnavailableMessageResId());
        }

        private void setPositionInLine(int position) {
            String string;
            String string2;
            if (position > 3) {
                string = this.itemView.getContext().getString(R$string.future_cruise_position_more_than_three_title);
                string2 = this.itemView.getContext().getString(R$string.future_cruise_position_more_than_three_subtitle);
            } else if (position > 0) {
                string = this.itemView.getContext().getString(R$string.future_cruise_position_getting_close_title);
                string2 = this.itemView.getContext().getString(R$string.future_cruise_position_getting_close_subtitle);
            } else {
                string = this.itemView.getContext().getString(R$string.future_cruise_position_your_turn_title);
                string2 = this.itemView.getContext().getString(R$string.future_cruise_position_your_turn_subtitle);
            }
            this.positionTitleTextView.setText(string);
            this.positionSubtitleTextView.setText(string2);
            this.positionInLineTicker.setAnimatedPosition(position);
        }

        private void initAccessibility(VacationPlanningDesk desk) {
            String string;
            this.itemView.setFocusable(true);
            if (desk.getGuestPositionInQueue() > 3) {
                string = this.itemView.getContext().getString(R$string.future_cruise_position_in_line_section_more_than_three_accessibility, Integer.valueOf(desk.getGuestPositionInQueue()), this.positionSubtitleTextView.getText().toString());
            } else if (desk.getGuestPositionInQueue() > 0) {
                string = this.itemView.getContext().getResources().getQuantityString(R$plurals.future_cruise_position_in_line_section_getting_close_accessibility, desk.getGuestPositionInQueue(), this.itemView.getContext().getString(R$string.future_cruise_position_getting_close_title), Integer.valueOf(desk.getGuestPositionInQueue()), this.positionSubtitleTextView.getText().toString());
            } else {
                string = this.itemView.getContext().getString(R$string.future_cruise_position_in_line_section_your_turn_accessibility, this.itemView.getContext().getString(R$string.future_cruise_position_your_turn_title), this.positionSubtitleTextView.getText().toString());
            }
            this.itemView.setContentDescription(string);
        }
    }
}
