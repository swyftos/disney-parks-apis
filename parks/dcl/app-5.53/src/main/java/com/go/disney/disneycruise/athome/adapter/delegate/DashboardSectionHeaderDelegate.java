package com.go.disney.disneycruise.athome.adapter.delegate;

import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.go.disney.disneycruise.athome.R;
import com.go.disney.disneycruise.athome.data.DashboardActivityModel;
import com.go.disney.disneycruise.athome.model.reservation.Item;
import com.go.disney.disneycruise.athome.model.reservation.ResProfile;
import com.go.disney.disneycruise.athome.model.secondarycard.CustomCardData;
import com.go.disney.disneycruise.widget.adapter.Delegate;
import java.util.List;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
public class DashboardSectionHeaderDelegate implements Delegate<ViewHolder, String> {
    private CustomCardData customCardData;
    private ViewAllListener dashboardViewAllListener;
    private Item item;
    private List<ResProfile> profiles;

    public interface ViewAllListener {
        void onViewAllCards(CustomCardData customCardData, Item item, List<ResProfile> profiles);
    }

    public DashboardSectionHeaderDelegate(CustomCardData customCardData, Item itemData, List<ResProfile> profiles, ViewAllListener dashboardViewAllListener) {
        this.customCardData = customCardData;
        this.item = itemData;
        this.profiles = profiles;
        this.dashboardViewAllListener = dashboardViewAllListener;
    }

    @Override // com.go.disney.disneycruise.widget.adapter.Delegate
    public ViewHolder onCreateViewHolder(ViewGroup parent) {
        return new ViewHolder(LayoutInflater.from(parent.getContext()).inflate(R.layout.stateroom_next_steps, parent, false));
    }

    @Override // com.go.disney.disneycruise.widget.adapter.Delegate
    public void onBindViewHolder(ViewHolder holder, String stepsTitle) {
        holder.stepsTitle.setText(stepsTitle);
        holder.stepsTitle.setContentDescription(holder.stepsTitle.getResources().getString(R.string.accessibility_comma_separate_heading, stepsTitle));
        holder.viewAll.setContentDescription(String.format("%s %s", holder.viewAll.getText().toString(), holder.viewAll.getContext().getString(R.string.button)));
        holder.viewAll.setVisibility(!stepsTitle.equalsIgnoreCase(((RecyclerView.ViewHolder) holder).itemView.getContext().getString(R.string.header_next_steps)) ? 8 : 0);
        String castawayLevel = DashboardActivityModel.getCastawayLevel();
        if (!stepsTitle.equalsIgnoreCase(((RecyclerView.ViewHolder) holder).itemView.getContext().getString(R.string.header_my_disney_cruise)) || TextUtils.isEmpty(castawayLevel)) {
            return;
        }
        holder.castawayId.setText(holder.castawayId.getContext().getString(R.string.castaway_club, castawayLevel.toUpperCase()));
        holder.myPlansCastaway.setVisibility(0);
    }

    public class ViewHolder extends RecyclerView.ViewHolder {
        private TextView castawayId;
        private RelativeLayout myPlansCastaway;
        private TextView stepsTitle;
        private TextView viewAll;

        public ViewHolder(View itemView) {
            super(itemView);
            this.viewAll = (TextView) itemView.findViewById(R.id.view_all);
            this.stepsTitle = (TextView) itemView.findViewById(R.id.title_steps);
            this.myPlansCastaway = (RelativeLayout) itemView.findViewById(R.id.myplans_castaway);
            this.castawayId = (TextView) itemView.findViewById(R.id.castaway_id);
            this.myPlansCastaway.setVisibility(8);
            this.viewAll.setOnClickListener(new View.OnClickListener() { // from class: com.go.disney.disneycruise.athome.adapter.delegate.DashboardSectionHeaderDelegate$ViewHolder$$ExternalSyntheticLambda0
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    this.f$0.lambda$new$0(view);
                }
            });
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void lambda$new$0(View view) {
            if (DashboardSectionHeaderDelegate.this.dashboardViewAllListener != null) {
                DashboardSectionHeaderDelegate.this.dashboardViewAllListener.onViewAllCards(DashboardSectionHeaderDelegate.this.customCardData, DashboardSectionHeaderDelegate.this.item, DashboardSectionHeaderDelegate.this.profiles);
            }
        }
    }
}
