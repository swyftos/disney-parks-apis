package com.disney.cruise.disneycruise.adapters.delegates;

import android.text.Html;
import android.text.SpannableStringBuilder;
import android.text.style.StyleSpan;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.cruise.disneycruise.R$id;
import com.disney.cruise.disneycruise.R$layout;
import com.disney.cruise.disneycruise.R$string;
import com.disney.wdpro.commons.adapter.DelegateAdapter;
import com.go.disney.disneycruise.R;
import com.go.disney.disneycruise.widget.IconLink;
import com.go.disney.disneycruise.widget.PositionInLineTicker;
import com.go.disney.disneycruise.widget.adapter.delegate.model.VacationPlanningDesk;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
public class PositionInLineDashboardDelegate implements DelegateAdapter<ViewHolder, VacationPlanningDesk> {
    private PositionInLineClickListener listener;

    public interface PositionInLineClickListener {
        void onPositionInLineRemoveButtonClicked();

        void onPositionInLineSubtitleClicked();

        void onStateButtonClicked();
    }

    public PositionInLineDashboardDelegate(PositionInLineClickListener listener) {
        this.listener = listener;
    }

    @Override // com.disney.wdpro.commons.adapter.DelegateAdapter
    public ViewHolder onCreateViewHolder(ViewGroup parent) {
        return new ViewHolder(parent);
    }

    @Override // com.disney.wdpro.commons.adapter.DelegateAdapter
    public void onBindViewHolder(ViewHolder holder, VacationPlanningDesk desk) {
        holder.bind(desk);
    }

    public class ViewHolder extends RecyclerView.ViewHolder {
        private TextView animationSubtitleTextView;
        private Button bookingStateButton;
        private TextView bookingStateDescription;
        private TextView bookingStateIcon;
        private TextView bookingStateLabel;
        private TextView dashboardSubtitleTextView;
        private TextView dashboardTitleTextView;
        private View loadingContainer;
        private View mainFutureContainer;
        private View positionContainer;
        private PositionInLineTicker positionInLineTicker;
        private TextView positionSubtitleTextView;
        private TextView positionTitleTextView;
        private IconLink removeFromLineButton;
        private View stateContainer;

        public ViewHolder(ViewGroup parent) {
            super(LayoutInflater.from(parent.getContext()).inflate(R$layout.view_dashboard_position_in_line, parent, false));
            this.positionContainer = ((RecyclerView.ViewHolder) this).itemView.findViewById(R$id.future_cruise_container);
            this.mainFutureContainer = ((RecyclerView.ViewHolder) this).itemView.findViewById(R$id.main_future_cruise_container);
            this.loadingContainer = ((RecyclerView.ViewHolder) this).itemView.findViewById(R$id.future_cruise_container_loading);
            this.stateContainer = ((RecyclerView.ViewHolder) this).itemView.findViewById(R$id.dashboard_state_container);
            this.dashboardTitleTextView = (TextView) ((RecyclerView.ViewHolder) this).itemView.findViewById(R$id.dashboard_title);
            this.dashboardSubtitleTextView = (TextView) ((RecyclerView.ViewHolder) this).itemView.findViewById(R$id.dashboard_subtitle);
            this.positionTitleTextView = (TextView) ((RecyclerView.ViewHolder) this).itemView.findViewById(R$id.position_in_line_title);
            this.positionSubtitleTextView = (TextView) ((RecyclerView.ViewHolder) this).itemView.findViewById(R$id.position_in_line_subtitle);
            this.removeFromLineButton = ((RecyclerView.ViewHolder) this).itemView.findViewById(R$id.remove_from_line_button);
            this.positionInLineTicker = ((RecyclerView.ViewHolder) this).itemView.findViewById(R$id.position_in_line_ticker);
            this.animationSubtitleTextView = (TextView) ((RecyclerView.ViewHolder) this).itemView.findViewById(R$id.ship_animation_subtitle);
            this.bookingStateIcon = (TextView) ((RecyclerView.ViewHolder) this).itemView.findViewById(R.id.booking_state_icon);
            this.bookingStateLabel = (TextView) ((RecyclerView.ViewHolder) this).itemView.findViewById(R.id.booking_state_label);
            this.bookingStateDescription = (TextView) ((RecyclerView.ViewHolder) this).itemView.findViewById(R.id.booking_state_description);
            this.bookingStateIcon = (TextView) ((RecyclerView.ViewHolder) this).itemView.findViewById(R.id.booking_state_icon);
            this.bookingStateButton = (Button) ((RecyclerView.ViewHolder) this).itemView.findViewById(R.id.booking_state_button);
        }

        public void bind(VacationPlanningDesk desk) {
            this.dashboardTitleTextView.setText(R$string.dashboard_future_cruise_title);
            this.dashboardSubtitleTextView.setText(R$string.dashboard_future_cruise_action_text);
            this.dashboardSubtitleTextView.setOnClickListener(new View.OnClickListener() { // from class: com.disney.cruise.disneycruise.adapters.delegates.PositionInLineDashboardDelegate$ViewHolder$$ExternalSyntheticLambda0
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    this.f$0.lambda$bind$0(view);
                }
            });
            if (desk.getGuestPositionInQueue() > -1) {
                if (desk.isLoading()) {
                    this.positionContainer.setVisibility(8);
                    this.loadingContainer.setVisibility(0);
                    this.animationSubtitleTextView.setText(desk.getOperationInProgressMessageResId());
                    if (desk.isFocusedForAccessibility()) {
                        this.animationSubtitleTextView.postDelayed(new Runnable() { // from class: com.disney.cruise.disneycruise.adapters.delegates.PositionInLineDashboardDelegate$ViewHolder$$ExternalSyntheticLambda1
                            @Override // java.lang.Runnable
                            public final void run() {
                                this.f$0.lambda$bind$1();
                            }
                        }, 250L);
                    }
                } else {
                    this.loadingContainer.setVisibility(8);
                    this.positionContainer.setVisibility(0);
                    this.removeFromLineButton.setText(((RecyclerView.ViewHolder) this).itemView.getContext().getString(R.string.future_cruise_position_remove_cta));
                    this.removeFromLineButton.setOnClickListener(new View.OnClickListener() { // from class: com.disney.cruise.disneycruise.adapters.delegates.PositionInLineDashboardDelegate$ViewHolder$$ExternalSyntheticLambda2
                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view) {
                            this.f$0.lambda$bind$2(view);
                        }
                    });
                    setPositionInLine(desk.getGuestPositionInQueue());
                    setEnabled(desk);
                    initAccessibility(desk);
                    if (desk.isFocusedForAccessibility()) {
                        this.positionContainer.postDelayed(new Runnable() { // from class: com.disney.cruise.disneycruise.adapters.delegates.PositionInLineDashboardDelegate$ViewHolder$$ExternalSyntheticLambda3
                            @Override // java.lang.Runnable
                            public final void run() {
                                this.f$0.lambda$bind$3();
                            }
                        }, 250L);
                    }
                }
            } else {
                this.loadingContainer.setVisibility(8);
                this.positionContainer.setVisibility(8);
            }
            if (desk.getState() == null) {
                this.stateContainer.setVisibility(8);
                return;
            }
            this.stateContainer.setVisibility(0);
            this.bookingStateDescription.setText(desk.getState().getDescription());
            this.bookingStateButton.setText(desk.getState().getCtaText());
            this.bookingStateIcon.setText(Html.fromHtml(desk.getState().getIcon()));
            if (desk.getState().getIcon().equals("&#57921")) {
                this.bookingStateIcon.setTextColor(((RecyclerView.ViewHolder) this).itemView.getContext().getColor(R.color.polaris_green_active));
            }
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(desk.getState().getTitle() + " " + desk.getState().getStatus());
            spannableStringBuilder.setSpan(new StyleSpan(1), desk.getState().getTitle().length(), desk.getState().getTitle().length() + desk.getState().getStatus().length() + 1, 33);
            this.bookingStateLabel.setText(spannableStringBuilder);
            this.bookingStateButton.setOnClickListener(new View.OnClickListener() { // from class: com.disney.cruise.disneycruise.adapters.delegates.PositionInLineDashboardDelegate$ViewHolder$$ExternalSyntheticLambda4
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    this.f$0.lambda$bind$4(view);
                }
            });
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void lambda$bind$0(View view) {
            if (PositionInLineDashboardDelegate.this.listener != null) {
                PositionInLineDashboardDelegate.this.listener.onPositionInLineSubtitleClicked();
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void lambda$bind$1() {
            this.animationSubtitleTextView.sendAccessibilityEvent(8);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void lambda$bind$2(View view) {
            if (PositionInLineDashboardDelegate.this.listener != null) {
                PositionInLineDashboardDelegate.this.listener.onPositionInLineRemoveButtonClicked();
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void lambda$bind$3() {
            this.positionContainer.sendAccessibilityEvent(8);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void lambda$bind$4(View view) {
            PositionInLineDashboardDelegate.this.listener.onStateButtonClicked();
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
            if (desk.getGuestPositionInQueue() > 3) {
                string = ((RecyclerView.ViewHolder) this).itemView.getContext().getString(R.string.future_cruise_position_in_line_section_more_than_three_accessibility, Integer.valueOf(desk.getGuestPositionInQueue()), this.positionSubtitleTextView.getText().toString());
            } else if (desk.getGuestPositionInQueue() > 0) {
                string = ((RecyclerView.ViewHolder) this).itemView.getContext().getResources().getQuantityString(R.plurals.future_cruise_position_in_line_section_getting_close_accessibility, desk.getGuestPositionInQueue(), ((RecyclerView.ViewHolder) this).itemView.getContext().getString(R.string.future_cruise_position_getting_close_title), Integer.valueOf(desk.getGuestPositionInQueue()), this.positionSubtitleTextView.getText().toString());
            } else {
                string = ((RecyclerView.ViewHolder) this).itemView.getContext().getString(R.string.future_cruise_position_in_line_section_your_turn_accessibility, ((RecyclerView.ViewHolder) this).itemView.getContext().getString(R.string.future_cruise_position_your_turn_title), this.positionSubtitleTextView.getText().toString());
            }
            this.mainFutureContainer.setContentDescription(string);
        }
    }
}
