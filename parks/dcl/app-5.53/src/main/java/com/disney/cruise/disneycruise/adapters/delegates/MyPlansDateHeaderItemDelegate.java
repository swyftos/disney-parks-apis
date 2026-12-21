package com.disney.cruise.disneycruise.adapters.delegates;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.cruise.disneycruise.R$id;
import com.disney.cruise.disneycruise.R$layout;
import com.disney.cruise.disneycruise.R$string;
import com.disney.cruise.disneycruise.model.VoyageDay;
import com.disney.cruise.disneycruise.views.MyPlansDateView;
import com.disney.wdpro.commons.adapter.DelegateAdapter;
import com.go.disney.disneycruise.util.DateUtils;
import com.go.disney.disneycruise.widget.IconLink;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
public class MyPlansDateHeaderItemDelegate implements DelegateAdapter<ViewHolder, VoyageDay> {
    private BookableAddActivitiesListener bookableAddActivitiesListener;
    private OnDestinationButtonClickListener onDestinationButtonClickListener;
    private boolean showBookableAddActivity;

    public interface BookableAddActivitiesListener {
        void onBookableAddActivitiesClicked(String voyageDay);
    }

    public interface OnDestinationButtonClickListener {
        void onDestinationButtonClicked(String voyageDate, String voyageLocation);
    }

    public void setShowBookableAddActivity(boolean showBookableAddActivity) {
        this.showBookableAddActivity = showBookableAddActivity;
    }

    public void setOnDestinationButtonClickListener(OnDestinationButtonClickListener listener) {
        this.onDestinationButtonClickListener = listener;
    }

    public void setBookableAddActivitiesListener(BookableAddActivitiesListener listener) {
        this.bookableAddActivitiesListener = listener;
    }

    @Override // com.disney.wdpro.commons.adapter.DelegateAdapter
    public ViewHolder onCreateViewHolder(ViewGroup parent) {
        return new ViewHolder(parent);
    }

    @Override // com.disney.wdpro.commons.adapter.DelegateAdapter
    public void onBindViewHolder(ViewHolder holder, VoyageDay voyageDay) {
        holder.bind(voyageDay);
    }

    public class ViewHolder extends RecyclerView.ViewHolder {
        private TextView aboardTime;
        private View aboardTimeLabel;
        private View ashoreAboardTimeContainer;
        private TextView ashoreTime;
        private View ashoreTimeLabel;
        private IconLink bookableAddActivityIconLink;
        private MyPlansDateView date;
        private Button destination;

        public ViewHolder(ViewGroup parent) {
            super(LayoutInflater.from(parent.getContext()).inflate(R$layout.my_plans_date_header_item, parent, false));
            this.destination = (Button) ((RecyclerView.ViewHolder) this).itemView.findViewById(R$id.destination);
            this.date = (MyPlansDateView) ((RecyclerView.ViewHolder) this).itemView.findViewById(R$id.date);
            this.ashoreAboardTimeContainer = ((RecyclerView.ViewHolder) this).itemView.findViewById(R$id.ashore_aboard_time_container);
            this.ashoreTimeLabel = ((RecyclerView.ViewHolder) this).itemView.findViewById(R$id.ashore_time_label);
            this.aboardTimeLabel = ((RecyclerView.ViewHolder) this).itemView.findViewById(R$id.aboard_time_label);
            this.ashoreTime = (TextView) ((RecyclerView.ViewHolder) this).itemView.findViewById(R$id.ashore_time);
            this.aboardTime = (TextView) ((RecyclerView.ViewHolder) this).itemView.findViewById(R$id.aboard_time);
            this.bookableAddActivityIconLink = ((RecyclerView.ViewHolder) this).itemView.findViewById(R$id.bookable_add_activity_iconLink);
        }

        public void bind(final VoyageDay voyageDay) {
            Context context = ((RecyclerView.ViewHolder) this).itemView.getContext();
            this.destination.setText(voyageDay.getPortName());
            this.destination.setContentDescription(String.format("%s %s", context.getString(R$string.destination_label), voyageDay.getPortName()));
            this.date.setDateInfo(voyageDay.getDateStr(), voyageDay.getDay());
            bindAshoreAboardTimes(voyageDay);
            this.destination.setOnClickListener(new View.OnClickListener() { // from class: com.disney.cruise.disneycruise.adapters.delegates.MyPlansDateHeaderItemDelegate$ViewHolder$$ExternalSyntheticLambda0
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    this.f$0.lambda$bind$0(voyageDay, view);
                }
            });
            this.bookableAddActivityIconLink.setVisibility(MyPlansDateHeaderItemDelegate.this.showBookableAddActivity ? 0 : 8);
            this.bookableAddActivityIconLink.setOnClickListener(new View.OnClickListener() { // from class: com.disney.cruise.disneycruise.adapters.delegates.MyPlansDateHeaderItemDelegate$ViewHolder$$ExternalSyntheticLambda1
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    this.f$0.lambda$bind$1(voyageDay, view);
                }
            });
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void lambda$bind$0(VoyageDay voyageDay, View view) {
            if (MyPlansDateHeaderItemDelegate.this.onDestinationButtonClickListener != null) {
                MyPlansDateHeaderItemDelegate.this.onDestinationButtonClickListener.onDestinationButtonClicked(voyageDay.getDateStr(), voyageDay.getPortName());
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void lambda$bind$1(VoyageDay voyageDay, View view) {
            if (MyPlansDateHeaderItemDelegate.this.bookableAddActivitiesListener != null) {
                MyPlansDateHeaderItemDelegate.this.bookableAddActivitiesListener.onBookableAddActivitiesClicked(voyageDay.getDay());
            }
        }

        private void bindAshoreAboardTimes(VoyageDay voyageDay) {
            this.ashoreTimeLabel.setVisibility(8);
            this.ashoreTime.setVisibility(8);
            this.aboardTimeLabel.setVisibility(8);
            this.aboardTime.setVisibility(8);
            this.ashoreAboardTimeContainer.setVisibility(8);
            if (voyageDay.getAllAshoreTime() == null && voyageDay.getAllAboardTime() == null) {
                return;
            }
            if (voyageDay.getAllAshoreTime() != null) {
                this.ashoreTime.setText(DateUtils.format12HourTime(voyageDay.getAllAshoreTime()));
                this.ashoreTime.setVisibility(0);
                this.ashoreTimeLabel.setVisibility(0);
            }
            if (voyageDay.getAllAboardTime() != null) {
                this.aboardTime.setText(DateUtils.format12HourTime(voyageDay.getAllAboardTime()));
                this.aboardTime.setVisibility(0);
                this.aboardTimeLabel.setVisibility(0);
            }
            this.ashoreAboardTimeContainer.setVisibility(0);
        }
    }
}
