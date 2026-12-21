package com.disney.cruise.disneycruise.adapters.delegates;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.cruise.disneycruise.R$id;
import com.disney.cruise.disneycruise.R$layout;
import com.go.disney.disneycruise.R;
import com.go.disney.disneycruise.widget.IconLink;
import com.go.disney.disneycruise.widget.PositionInLineTicker;
import com.go.disney.disneycruise.widget.adapter.Delegate;
import com.go.disney.disneycruise.widget.adapter.delegate.model.VacationPlanningDesk;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
public class PositionInLinePlanningDeskDelegate implements Delegate<ViewHolder, VacationPlanningDesk> {
    private PositionInLineClickListener listener;

    public interface PositionInLineClickListener {
        void onPositionInLineRemoveButtonClicked();
    }

    public PositionInLinePlanningDeskDelegate(PositionInLineClickListener listener) {
        this.listener = listener;
    }

    public ViewHolder onCreateViewHolder(ViewGroup parent) {
        return new ViewHolder(parent);
    }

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
            this.positionTitleTextView = (TextView) ((RecyclerView.ViewHolder) this).itemView.findViewById(R$id.position_in_line_title);
            this.positionSubtitleTextView = (TextView) ((RecyclerView.ViewHolder) this).itemView.findViewById(R$id.position_in_line_subtitle);
            this.removeFromLineButton = ((RecyclerView.ViewHolder) this).itemView.findViewById(R$id.remove_from_line_button);
            this.positionInLineTicker = ((RecyclerView.ViewHolder) this).itemView.findViewById(R$id.position_in_line_ticker);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void bind(VacationPlanningDesk desk) {
            this.removeFromLineButton.setText(((RecyclerView.ViewHolder) this).itemView.getContext().getString(R.string.future_cruise_position_remove_cta));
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
                ((RecyclerView.ViewHolder) this).itemView.postDelayed(new Runnable() { // from class: com.disney.cruise.disneycruise.adapters.delegates.PositionInLinePlanningDeskDelegate$ViewHolder$$ExternalSyntheticLambda1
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
            ((RecyclerView.ViewHolder) this).itemView.sendAccessibilityEvent(8);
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
                string = ((RecyclerView.ViewHolder) this).itemView.getContext().getString(R.string.future_cruise_position_more_than_three_title);
                string2 = ((RecyclerView.ViewHolder) this).itemView.getContext().getString(R.string.future_cruise_position_more_than_three_subtitle);
            } else if (position > 0) {
                string = ((RecyclerView.ViewHolder) this).itemView.getContext().getString(R.string.future_cruise_position_getting_close_title);
                string2 = ((RecyclerView.ViewHolder) this).itemView.getContext().getString(R.string.future_cruise_position_getting_close_subtitle);
            } else {
                string = ((RecyclerView.ViewHolder) this).itemView.getContext().getString(R.string.future_cruise_position_your_turn_title);
                string2 = ((RecyclerView.ViewHolder) this).itemView.getContext().getString(R.string.future_cruise_position_your_turn_subtitle);
            }
            this.positionTitleTextView.setText(string);
            this.positionSubtitleTextView.setText(string2);
            this.positionInLineTicker.setAnimatedPosition(position);
        }

        private void initAccessibility(VacationPlanningDesk desk) {
            String string;
            ((RecyclerView.ViewHolder) this).itemView.setFocusable(true);
            if (desk.getGuestPositionInQueue() > 3) {
                string = ((RecyclerView.ViewHolder) this).itemView.getContext().getString(R.string.future_cruise_position_in_line_section_more_than_three_accessibility, Integer.valueOf(desk.getGuestPositionInQueue()), this.positionSubtitleTextView.getText().toString());
            } else if (desk.getGuestPositionInQueue() > 0) {
                string = ((RecyclerView.ViewHolder) this).itemView.getContext().getResources().getQuantityString(R.plurals.future_cruise_position_in_line_section_getting_close_accessibility, desk.getGuestPositionInQueue(), ((RecyclerView.ViewHolder) this).itemView.getContext().getString(R.string.future_cruise_position_getting_close_title), Integer.valueOf(desk.getGuestPositionInQueue()), this.positionSubtitleTextView.getText().toString());
            } else {
                string = ((RecyclerView.ViewHolder) this).itemView.getContext().getString(R.string.future_cruise_position_in_line_section_your_turn_accessibility, ((RecyclerView.ViewHolder) this).itemView.getContext().getString(R.string.future_cruise_position_your_turn_title), this.positionSubtitleTextView.getText().toString());
            }
            ((RecyclerView.ViewHolder) this).itemView.setContentDescription(string);
        }
    }
}
