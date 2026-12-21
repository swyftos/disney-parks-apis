package com.go.disney.disneycruise.widget.adapter.delegate;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.cardview.widget.CardView;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.R;
import com.go.disney.disneycruise.R$id;
import com.go.disney.disneycruise.R$layout;
import com.go.disney.disneycruise.R$plurals;
import com.go.disney.disneycruise.R$string;
import com.go.disney.disneycruise.widget.IconLink;
import com.go.disney.disneycruise.widget.PositionInLineTicker;
import com.go.disney.disneycruise.widget.adapter.Delegate;
import com.go.disney.disneycruise.widget.adapter.delegate.model.VacationPlanningDesk;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
public class PositionInLineNewPlanningDeskDelegate implements Delegate<ViewHolder, VacationPlanningDesk> {
    private PositionInLineClickListener listener;
    private boolean showSpacing;

    public interface PositionInLineClickListener {
        void onPositionInLineRemoveButtonClicked();
    }

    public PositionInLineNewPlanningDeskDelegate(PositionInLineClickListener positionInLineClickListener, boolean z) {
        this.listener = positionInLineClickListener;
        this.showSpacing = z;
    }

    @Override // com.go.disney.disneycruise.widget.adapter.Delegate
    public ViewHolder onCreateViewHolder(ViewGroup viewGroup) {
        return new ViewHolder(viewGroup);
    }

    @Override // com.go.disney.disneycruise.widget.adapter.Delegate
    public void onBindViewHolder(ViewHolder viewHolder, VacationPlanningDesk vacationPlanningDesk) {
        viewHolder.bind(vacationPlanningDesk);
    }

    public class ViewHolder extends RecyclerView.ViewHolder {
        private final CardView positionCardView;
        private final PositionInLineTicker positionInLineTicker;
        private final TextView positionSubtitleTextView;
        private final TextView positionTitleTextView;
        private final IconLink removeFromLineButton;

        public ViewHolder(ViewGroup viewGroup) {
            super(LayoutInflater.from(viewGroup.getContext()).inflate(R$layout.view_new_planning_desk_position_in_line, viewGroup, false));
            this.positionTitleTextView = (TextView) ((RecyclerView.ViewHolder) this).itemView.findViewById(R$id.position_in_line_title);
            this.positionSubtitleTextView = (TextView) ((RecyclerView.ViewHolder) this).itemView.findViewById(R$id.position_in_line_subtitle);
            this.removeFromLineButton = (IconLink) ((RecyclerView.ViewHolder) this).itemView.findViewById(R$id.remove_from_line_button);
            this.positionInLineTicker = (PositionInLineTicker) ((RecyclerView.ViewHolder) this).itemView.findViewById(R$id.position_in_line_ticker);
            this.positionCardView = ((RecyclerView.ViewHolder) this).itemView.findViewById(R$id.position_in_line_card_view);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void bind(VacationPlanningDesk vacationPlanningDesk) {
            this.removeFromLineButton.setText(((RecyclerView.ViewHolder) this).itemView.getContext().getString(R$string.future_cruise_position_remove_cta));
            this.removeFromLineButton.setOnClickListener(new View.OnClickListener() { // from class: com.go.disney.disneycruise.widget.adapter.delegate.PositionInLineNewPlanningDeskDelegate$ViewHolder$$ExternalSyntheticLambda0
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    this.f$0.lambda$bind$0(view);
                }
            });
            setPositionInLine(vacationPlanningDesk.getGuestPositionInQueue());
            setEnabled(vacationPlanningDesk);
            initAccessibility(vacationPlanningDesk);
            if (vacationPlanningDesk.isFocusedForAccessibility()) {
                ((RecyclerView.ViewHolder) this).itemView.postDelayed(new Runnable() { // from class: com.go.disney.disneycruise.widget.adapter.delegate.PositionInLineNewPlanningDeskDelegate$ViewHolder$$ExternalSyntheticLambda1
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f$0.lambda$bind$1();
                    }
                }, 250L);
            }
            defineCardViewMargins();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void lambda$bind$0(View view) {
            if (PositionInLineNewPlanningDeskDelegate.this.listener != null) {
                PositionInLineNewPlanningDeskDelegate.this.listener.onPositionInLineRemoveButtonClicked();
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void lambda$bind$1() {
            ((RecyclerView.ViewHolder) this).itemView.sendAccessibilityEvent(8);
        }

        private void defineCardViewMargins() {
            if (PositionInLineNewPlanningDeskDelegate.this.showSpacing) {
                return;
            }
            ((ViewGroup.MarginLayoutParams) this.positionCardView.getLayoutParams()).setMargins(0, 0, 0, (int) ((RecyclerView.ViewHolder) this).itemView.getContext().getResources().getDimension(R.dimen.margin_small));
            this.positionCardView.requestLayout();
        }

        private void setEnabled(VacationPlanningDesk vacationPlanningDesk) {
            this.removeFromLineButton.setEnabled(vacationPlanningDesk.isAvailable());
            if (vacationPlanningDesk.isAvailable()) {
                return;
            }
            this.positionSubtitleTextView.setText(vacationPlanningDesk.getUnavailableMessageResId());
        }

        private void setPositionInLine(int i) {
            String string;
            String string2;
            if (i > 3) {
                string = ((RecyclerView.ViewHolder) this).itemView.getContext().getString(R$string.future_cruise_position_more_than_three_title);
                string2 = ((RecyclerView.ViewHolder) this).itemView.getContext().getString(R$string.future_cruise_position_more_than_three_subtitle);
            } else if (i > 0) {
                string = ((RecyclerView.ViewHolder) this).itemView.getContext().getString(R$string.future_cruise_position_getting_close_title);
                string2 = ((RecyclerView.ViewHolder) this).itemView.getContext().getString(R$string.future_cruise_position_getting_close_subtitle);
            } else {
                string = ((RecyclerView.ViewHolder) this).itemView.getContext().getString(R$string.future_cruise_position_your_turn_title);
                string2 = ((RecyclerView.ViewHolder) this).itemView.getContext().getString(R$string.future_cruise_position_your_turn_subtitle);
            }
            this.positionTitleTextView.setText(string);
            this.positionSubtitleTextView.setText(string2);
            this.positionInLineTicker.setAnimatedPosition(i);
        }

        private void initAccessibility(VacationPlanningDesk vacationPlanningDesk) {
            String string;
            ((RecyclerView.ViewHolder) this).itemView.setFocusable(true);
            if (vacationPlanningDesk.getGuestPositionInQueue() > 3) {
                string = ((RecyclerView.ViewHolder) this).itemView.getContext().getString(R$string.future_cruise_position_in_line_section_more_than_three_accessibility, Integer.valueOf(vacationPlanningDesk.getGuestPositionInQueue()), this.positionSubtitleTextView.getText().toString());
            } else if (vacationPlanningDesk.getGuestPositionInQueue() > 0) {
                string = ((RecyclerView.ViewHolder) this).itemView.getContext().getResources().getQuantityString(R$plurals.future_cruise_position_in_line_section_getting_close_accessibility, vacationPlanningDesk.getGuestPositionInQueue(), ((RecyclerView.ViewHolder) this).itemView.getContext().getString(R$string.future_cruise_position_getting_close_title), Integer.valueOf(vacationPlanningDesk.getGuestPositionInQueue()), this.positionSubtitleTextView.getText().toString());
            } else {
                string = ((RecyclerView.ViewHolder) this).itemView.getContext().getString(R$string.future_cruise_position_in_line_section_your_turn_accessibility, ((RecyclerView.ViewHolder) this).itemView.getContext().getString(R$string.future_cruise_position_your_turn_title), this.positionSubtitleTextView.getText().toString());
            }
            ((RecyclerView.ViewHolder) this).itemView.setContentDescription(string);
        }
    }
}
