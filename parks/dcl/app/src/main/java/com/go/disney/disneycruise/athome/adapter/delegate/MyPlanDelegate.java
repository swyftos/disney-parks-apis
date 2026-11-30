package com.go.disney.disneycruise.athome.adapter.delegate;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.commons.adapter.DelegateAdapter;
import com.disney.wdpro.commons.adapter.RecyclerViewType;
import com.go.disney.disneycruise.athome.R;
import com.go.disney.disneycruise.athome.data.AnalyticsModel;
import com.go.disney.disneycruise.athome.data.ItineraryDetailsModel;
import com.go.disney.disneycruise.athome.manager.MyPlanItemCallbacks;
import com.go.disney.disneycruise.athome.utils.Utils;
import com.go.disney.disneycruise.athome.views.MyPlansRowView;
import java.util.List;

/* JADX INFO: loaded from: classes5.dex */
public class MyPlanDelegate implements DelegateAdapter<ViewHolder, ItineraryDetailsModel> {
    private MyPlanItemCallbacks listener;

    @Override // com.disney.wdpro.commons.adapter.DelegateAdapter
    public /* bridge */ /* synthetic */ void onBindViewHolder(RecyclerView.ViewHolder viewHolder, RecyclerViewType recyclerViewType, List list) {
        super.onBindViewHolder(viewHolder, recyclerViewType, list);
    }

    public MyPlanDelegate(MyPlanItemCallbacks listener) {
        this.listener = listener;
    }

    @Override // com.disney.wdpro.commons.adapter.DelegateAdapter
    public ViewHolder onCreateViewHolder(ViewGroup parent) {
        return new ViewHolder(LayoutInflater.from(parent.getContext()).inflate(R.layout.my_plans_athome_item, parent, false));
    }

    @Override // com.disney.wdpro.commons.adapter.DelegateAdapter
    public void onBindViewHolder(ViewHolder holder, ItineraryDetailsModel day) {
        holder.bind(day);
    }

    public class ViewHolder extends RecyclerView.ViewHolder {
        private final MyPlansRowView dateRow;
        private final Button detailsButton;
        private final MyPlansRowView durationRow;
        private final LinearLayout firstContainer;
        private View firstSeparator;
        private final MyPlansRowView guestsRow;
        private final TextView hour;
        private final TextView instructions;
        private final LinearLayout mainContainer;
        private final TextView name;
        private View secondSeparator;
        private final TextView timePeriod;
        private final TextView title;

        public ViewHolder(View itemView) {
            super(itemView);
            this.dateRow = (MyPlansRowView) itemView.findViewById(R.id.date);
            this.durationRow = (MyPlansRowView) itemView.findViewById(R.id.duration);
            this.guestsRow = (MyPlansRowView) itemView.findViewById(R.id.guests);
            this.title = (TextView) itemView.findViewById(R.id.title);
            this.name = (TextView) itemView.findViewById(R.id.name);
            this.hour = (TextView) itemView.findViewById(R.id.hour);
            this.timePeriod = (TextView) itemView.findViewById(R.id.time_period);
            this.instructions = (TextView) itemView.findViewById(R.id.instructions);
            this.detailsButton = (Button) itemView.findViewById(R.id.details_button);
            this.firstSeparator = itemView.findViewById(R.id.first_divider);
            this.secondSeparator = itemView.findViewById(R.id.second_divider);
            this.mainContainer = (LinearLayout) itemView.findViewById(R.id.main_container);
            this.firstContainer = (LinearLayout) itemView.findViewById(R.id.first_container);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void bind(final ItineraryDetailsModel eventData) {
            this.firstSeparator.setVisibility(eventData.isViewVisible());
            this.secondSeparator.setVisibility(eventData.isViewVisible());
            this.title.setVisibility(eventData.isViewVisible());
            this.instructions.setTextSize(eventData.getInstructionTextSize());
            this.mainContainer.setPadding(Utils.dpToPx(16), Utils.dpToPx(10), Utils.dpToPx(16), Utils.dpToPx(eventData.getMainContainerBottomPadding()));
            this.name.setPadding(0, 0, 0, Utils.dpToPx(eventData.getNameBottomPadding()));
            this.dateRow.setVisibility(eventData.isViewVisible());
            this.durationRow.setVisibility(eventData.isDurationVisible());
            this.guestsRow.setVisibility(eventData.isGuestVisible());
            this.detailsButton.setVisibility(eventData.isCancelButtonVisible());
            this.detailsButton.setEnabled(eventData.isCancelButtonEnabled());
            this.hour.setVisibility(eventData.isHourCellVisibility());
            this.timePeriod.setTextSize(eventData.timePeriodTextSize());
            this.title.setText(eventData.getType());
            this.name.setText(eventData.getName());
            this.instructions.setText(eventData.getLocation());
            this.hour.setText(eventData.getCellHour());
            this.timePeriod.setText(eventData.getCellAMPM());
            this.dateRow.bind(eventData.getLargeCellDateRow());
            this.durationRow.bind(eventData.durationTime());
            this.guestsRow.bind(eventData.getGuest());
            this.firstContainer.setContentDescription(this.itemView.getContext().getString(R.string.accessibility_itinerary_event, eventData.getAccessibilityContent(), Integer.valueOf(eventData.getEventIndex()), Integer.valueOf(eventData.getTotalNoOfEvents())));
            this.detailsButton.setOnClickListener(new View.OnClickListener() { // from class: com.go.disney.disneycruise.athome.adapter.delegate.MyPlanDelegate.ViewHolder.1
                @Override // android.view.View.OnClickListener
                public void onClick(View view) {
                    String eventId = eventData.getEventId();
                    int adapterPosition = ViewHolder.this.getAdapterPosition();
                    if (MyPlanDelegate.this.listener != null) {
                        MyPlanDelegate.this.listener.onCancelActivityClicked(eventId, adapterPosition, AnalyticsModel.filterAlphaNumericLowercase(eventData.getName()));
                    }
                }
            });
        }
    }
}
