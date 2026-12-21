package com.go.disney.disneycruise.athome.adapter.delegate;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.commons.adapter.DelegateAdapter;
import com.disney.wdpro.commons.adapter.RecyclerViewType;
import com.go.disney.disneycruise.actionsheet.model.ActionItem;
import com.go.disney.disneycruise.athome.R;
import com.go.disney.disneycruise.athome.data.AnalyticsModel;
import com.go.disney.disneycruise.athome.data.ItineraryDetailsModel;
import com.go.disney.disneycruise.athome.manager.MyPlanItemCallbacks;
import com.go.disney.disneycruise.athome.model.myplans.BookingCapabilities;
import com.go.disney.disneycruise.athome.model.myplans.Port;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
public class MyPlansDayHeaderItemDelegate implements DelegateAdapter<ViewHolder, Port> {
    private MyPlanItemCallbacks listener;

    public /* bridge */ /* synthetic */ void onBindViewHolder(RecyclerView.ViewHolder viewHolder, RecyclerViewType recyclerViewType, List list) {
        super.onBindViewHolder(viewHolder, recyclerViewType, list);
    }

    public MyPlansDayHeaderItemDelegate(MyPlanItemCallbacks listener) {
        this.listener = listener;
    }

    public ViewHolder onCreateViewHolder(ViewGroup parent) {
        return new ViewHolder(parent);
    }

    public void onBindViewHolder(ViewHolder holder, Port item) {
        holder.bind(item);
    }

    public class ViewHolder extends RecyclerView.ViewHolder {
        private TextView dayText;
        private LinearLayout myPlanBtnLayout;
        private TextView myPlanLabel;

        public ViewHolder(ViewGroup parent) {
            super(LayoutInflater.from(parent.getContext()).inflate(R.layout.my_plans_day_header_item, parent, false));
            this.myPlanLabel = (TextView) ((RecyclerView.ViewHolder) this).itemView.findViewById(R.id.plan_label);
            this.dayText = (TextView) ((RecyclerView.ViewHolder) this).itemView.findViewById(R.id.day);
            this.myPlanBtnLayout = (LinearLayout) ((RecyclerView.ViewHolder) this).itemView.findViewById(R.id.my_plan_btn_layout);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void bind(final Port port) {
            if (port != null) {
                this.dayText.setText(String.valueOf(port.getName()));
                final ArrayList<ActionItem> actionSheetItems = getActionSheetItems(this.dayText.getContext(), port.getBookingCapabilities(), port.getMyPlansLabel());
                this.myPlanBtnLayout.setVisibility(ItineraryDetailsModel.activitiesBtnVisibility(port.getGetAddPlanVisibility(), actionSheetItems.size()));
                if (this.myPlanBtnLayout.getVisibility() == 0) {
                    this.myPlanLabel.setText(port.getMyPlansLabel());
                    this.myPlanBtnLayout.setContentDescription(String.format("%s %s", this.myPlanLabel.getText().toString(), ((RecyclerView.ViewHolder) this).itemView.getContext().getString(R.string.btn_double_tap_to_activate)));
                    this.myPlanBtnLayout.setOnClickListener(new View.OnClickListener() { // from class: com.go.disney.disneycruise.athome.adapter.delegate.MyPlansDayHeaderItemDelegate.ViewHolder.1
                        @Override // android.view.View.OnClickListener
                        public void onClick(View v) {
                            if (MyPlansDayHeaderItemDelegate.this.listener != null) {
                                MyPlansDayHeaderItemDelegate.this.listener.onAddOrExploreActivitiesClicked(actionSheetItems, port.getDate(), port.getShipCode(), port.getPortCode(), port.getMyPlansLabel(), AnalyticsModel.filterAlphaNumericLowercase(port.getName()), port.getMyPlansLabel() == R.string.add_activities);
                            }
                        }
                    });
                }
            }
        }

        private ArrayList<ActionItem> getActionSheetItems(Context context, BookingCapabilities capabilities, int label) {
            ArrayList<ActionItem> arrayList = new ArrayList<>();
            if (capabilities != null) {
                if (ItineraryDetailsModel.checkConditions(capabilities.getOnshore(), label)) {
                    arrayList.add(new ActionItem(context.getString(R.string.act_port_adventures), R.string.ic_port_adventures, context.getString(R.string.act_port_adventures)));
                }
                if (ItineraryDetailsModel.checkConditions(capabilities.getSPA(), label)) {
                    arrayList.add(new ActionItem(context.getString(R.string.act_spa_fitness), R.string.ic_spa, context.getString(R.string.act_spa_fitness)));
                }
                if (ItineraryDetailsModel.checkConditions(capabilities.getOnboard(), label)) {
                    arrayList.add(new ActionItem(context.getString(R.string.act_onboard_fun), R.string.ic_onboard_fun, context.getString(R.string.act_onboard_fun)));
                }
                if (ItineraryDetailsModel.checkConditions(capabilities.getDine(), label)) {
                    arrayList.add(new ActionItem(context.getString(R.string.act_premium_dining), R.string.ic_adult_dining, context.getString(R.string.act_premium_dining)));
                }
                if (ItineraryDetailsModel.checkConditions(capabilities.getNursery(), label)) {
                    arrayList.add(new ActionItem(context.getString(R.string.act_nursery), R.string.ic_nursery, context.getString(R.string.act_nursery)));
                }
            }
            return arrayList;
        }
    }
}
