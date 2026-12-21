package com.go.disney.disneycruise.athome.adapter.delegate;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.go.disney.disneycruise.athome.AtHomeComponentProvider;
import com.go.disney.disneycruise.athome.R;
import com.go.disney.disneycruise.athome.data.DashboardActivityModel;
import com.go.disney.disneycruise.athome.model.reservation.Item;
import com.go.disney.disneycruise.athome.utils.AnalyticsConstants;
import com.go.disney.disneycruise.athome.utils.AtHomeAnalytics;
import com.go.disney.disneycruise.athome.utils.AtHomeDateUtils;
import com.go.disney.disneycruise.widget.adapter.Delegate;
import java.text.ParseException;
import javax.inject.Inject;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
public class DashboardMyPlansDelegate implements Delegate<ViewHolder, Void> {

    @Inject
    public AtHomeAnalytics atHomeAnalytics;
    private Item item;
    private DashboardMyPlanListener myPlanListener;

    public interface DashboardMyPlanListener {
        void onDashboardMyPlanClicked();
    }

    public void setItem(Item item) {
        this.item = item;
    }

    @Override // com.go.disney.disneycruise.widget.adapter.Delegate
    public ViewHolder onCreateViewHolder(ViewGroup parent) {
        View viewInflate = LayoutInflater.from(parent.getContext()).inflate(R.layout.my_plans_section_dashboard, parent, false);
        ((AtHomeComponentProvider) parent.getContext().getApplicationContext()).getAtHomeComponent().inject(this);
        this.myPlanListener = (DashboardMyPlanListener) viewInflate.getContext();
        return new ViewHolder(viewInflate);
    }

    @Override // com.go.disney.disneycruise.widget.adapter.Delegate
    public void onBindViewHolder(ViewHolder holder, Void v) {
        holder.seeItineraryButton.setText(R.string.see_itinerary);
        holder.title.setText(R.string.my_plans);
        try {
            holder.description.setText(((RecyclerView.ViewHolder) holder).itemView.getContext().getString(DashboardActivityModel.getMyPlansDesc(this.item.getBookActivities().getReason(), this.item.isCanViewActivities()), AtHomeDateUtils.getFormattedDate(this.item.getBookActivities().getStartDate())));
        } catch (ParseException e) {
            this.atHomeAnalytics.recordHandledException(e);
            e.printStackTrace();
        }
        holder.seeItineraryButton.setContentDescription(((Object) holder.seeItineraryButton.getText()) + " , Button ,");
    }

    public class ViewHolder extends RecyclerView.ViewHolder {
        private TextView description;
        private TextView seeItineraryButton;
        private TextView title;

        public ViewHolder(View itemView) {
            super(itemView);
            this.title = (TextView) itemView.findViewById(R.id.tv_title);
            this.description = (TextView) itemView.findViewById(R.id.tv_desc);
            this.seeItineraryButton = (TextView) itemView.findViewById(R.id.tv_view_all);
            itemView.setOnClickListener(new View.OnClickListener() { // from class: com.go.disney.disneycruise.athome.adapter.delegate.DashboardMyPlansDelegate$ViewHolder$$ExternalSyntheticLambda0
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    this.f$0.lambda$new$0(view);
                }
            });
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void lambda$new$0(View view) {
            DashboardMyPlansDelegate.this.atHomeAnalytics.createSingleReservationAnalytics().addContextData(AnalyticsConstants.DASHBOARD_LINK_CATEGORY_CONTEXT).trackAction(AnalyticsConstants.MY_PLANS);
            DashboardMyPlansDelegate.this.myPlanListener.onDashboardMyPlanClicked();
        }
    }
}
