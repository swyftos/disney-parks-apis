package com.go.disney.disneycruise.athome.adapter.delegate;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.go.disney.disneycruise.athome.R;
import com.go.disney.disneycruise.athome.data.DashboardActivityModel;
import com.go.disney.disneycruise.athome.model.reservation.ActivityBook;
import com.go.disney.disneycruise.athome.utils.AnalyticsConstants;
import com.go.disney.disneycruise.athome.utils.AtHomeAnalytics;
import com.go.disney.disneycruise.athome.utils.ShipCode;
import com.go.disney.disneycruise.athome.vendomatic.AtHomeConfigPreference;
import com.go.disney.disneycruise.athome.views.DashboardActivityItem;
import com.go.disney.disneycruise.widget.adapter.Delegate;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
public class DashboardActivitiesDelegate implements Delegate<ViewHolder, Void> {
    private ActivityBook activityBook;
    private AtHomeAnalytics atHomeAnalytics;
    private AtHomeConfigPreference atHomeConfigPreference;
    private DashboardActivitiesListener dashboardActivitiesListener;
    private String date;
    private int description;
    private boolean isOlciUKEnabled;
    private ShipCode shipCode;

    public interface DashboardActivitiesListener {
        void onDashboardActivitiesClicked(String title, String entityType, String selfServiceType);
    }

    public DashboardActivitiesDelegate(ActivityBook activityBook, AtHomeAnalytics atHomeAnalytics, DashboardActivitiesListener dashboardActivitiesListener, boolean isOlciUKEnabled, String shipCode, AtHomeConfigPreference atHomeConfigPreference) {
        this.activityBook = activityBook;
        this.atHomeAnalytics = atHomeAnalytics;
        this.dashboardActivitiesListener = dashboardActivitiesListener;
        this.isOlciUKEnabled = isOlciUKEnabled;
        this.shipCode = ShipCode.INSTANCE.getShip(shipCode);
        this.atHomeConfigPreference = atHomeConfigPreference;
    }

    @Override // com.go.disney.disneycruise.widget.adapter.Delegate
    public ViewHolder onCreateViewHolder(ViewGroup parent) {
        View viewInflate = LayoutInflater.from(parent.getContext()).inflate(this.atHomeConfigPreference.featureHidePortAdventures(this.shipCode) ? R.layout.dash_activities_no_port_adventures : R.layout.dashboard_activities, parent, false);
        DashboardActivityModel dashboardActivityModel = new DashboardActivityModel(this.atHomeAnalytics);
        this.date = dashboardActivityModel.getBookingDate(this.activityBook);
        this.description = dashboardActivityModel.getBookingDescription(this.activityBook.getReason(), this.isOlciUKEnabled);
        return new ViewHolder(viewInflate);
    }

    @Override // com.go.disney.disneycruise.widget.adapter.Delegate
    public void onBindViewHolder(ViewHolder holder, Void aVoid) {
        TextView textView = holder.desc;
        textView.setText(textView.getContext().getString(this.description, this.date));
        holder.portAdventures.setContentDescription(((RecyclerView.ViewHolder) holder).itemView.getContext().getString(R.string.accessibility_dashboard_activity, holder.portAdventures.getActivityTitle(), 1, 5));
        holder.adultDining.setContentDescription(((RecyclerView.ViewHolder) holder).itemView.getContext().getString(R.string.accessibility_dashboard_activity, holder.adultDining.getActivityTitle(), 2, 5));
        holder.onBoardFun.setContentDescription(((RecyclerView.ViewHolder) holder).itemView.getContext().getString(R.string.accessibility_dashboard_activity, holder.onBoardFun.getActivityTitle(), 3, 5));
        holder.spaFitness.setContentDescription(((RecyclerView.ViewHolder) holder).itemView.getContext().getString(R.string.accessibility_dashboard_activity, holder.spaFitness.getActivityTitle(), 4, 5));
        holder.nursery.setContentDescription(((RecyclerView.ViewHolder) holder).itemView.getContext().getString(R.string.accessibility_dashboard_activity, holder.nursery.getActivityTitle(), 5, 5));
    }

    public class ViewHolder extends RecyclerView.ViewHolder implements View.OnClickListener {
        private DashboardActivityItem adultDining;
        TextView desc;
        private DashboardActivityItem nursery;
        private DashboardActivityItem onBoardFun;
        private DashboardActivityItem portAdventures;
        private DashboardActivityItem spaFitness;

        public ViewHolder(View itemView) {
            super(itemView);
            this.desc = (TextView) itemView.findViewById(R.id.cruise_message);
            this.portAdventures = (DashboardActivityItem) itemView.findViewById(R.id.port_adventures);
            this.adultDining = (DashboardActivityItem) itemView.findViewById(R.id.adult_dining);
            this.onBoardFun = (DashboardActivityItem) itemView.findViewById(R.id.onboard_fun);
            this.spaFitness = (DashboardActivityItem) itemView.findViewById(R.id.spa_fitness);
            this.nursery = (DashboardActivityItem) itemView.findViewById(R.id.nursery);
            this.portAdventures.setOnClickListener(this);
            this.adultDining.setOnClickListener(this);
            this.onBoardFun.setOnClickListener(this);
            this.spaFitness.setOnClickListener(this);
            this.nursery.setOnClickListener(this);
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v) {
            String activityTitle;
            String str;
            String str2;
            if (DashboardActivitiesDelegate.this.dashboardActivitiesListener != null) {
                int id = v.getId();
                if (id == R.id.port_adventures) {
                    activityTitle = this.portAdventures.getActivityTitle();
                    str = AnalyticsConstants.PORT_ADVENTYRE_ENTITY_TYPE;
                    str2 = AnalyticsConstants.PORT_ADVENTYRE_SELFSERVICE_TYPE;
                } else if (id == R.id.adult_dining) {
                    activityTitle = this.adultDining.getActivityTitle();
                    str = AnalyticsConstants.ADULT_DINING_ENTITY_TYPE;
                    str2 = AnalyticsConstants.ADULT_DINING_SELFSERVICE_TYPE;
                } else if (id == R.id.onboard_fun) {
                    activityTitle = this.onBoardFun.getActivityTitle();
                    str = AnalyticsConstants.ONBOARD_FUN_ENTITY_TYPE;
                    str2 = AnalyticsConstants.ONBOARD_FUN_SELFSERVICE_TYPE;
                } else if (id == R.id.spa_fitness) {
                    activityTitle = this.spaFitness.getActivityTitle();
                    str = AnalyticsConstants.SPA_AND_FITNESS_ENTITY_TYPE;
                    str2 = AnalyticsConstants.SPA_AND_FITNESS_SELFSERVICE_TYPE;
                } else if (id == R.id.nursery) {
                    activityTitle = this.nursery.getActivityTitle();
                    str = AnalyticsConstants.NURSERY_ENTITY_TYPE;
                    str2 = AnalyticsConstants.NURSERY_SELFSERVICE_TYPE;
                } else {
                    activityTitle = "";
                    str = "";
                    str2 = str;
                }
                DashboardActivitiesDelegate.this.dashboardActivitiesListener.onDashboardActivitiesClicked(activityTitle, str, str2);
            }
        }
    }
}
