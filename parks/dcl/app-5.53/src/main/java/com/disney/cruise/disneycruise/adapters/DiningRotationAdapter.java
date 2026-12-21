package com.disney.cruise.disneycruise.adapters;

import androidx.recyclerview.widget.LinearLayoutManager;
import com.disney.cruise.disneycruise.R$layout;
import com.disney.cruise.disneycruise.adapters.delegates.DinningDateDelegate;
import com.disney.cruise.disneycruise.adapters.delegates.EmptyStateDelegate;
import com.disney.cruise.disneycruise.adapters.delegates.PlanDelegate;
import com.disney.cruise.disneycruise.model.DiningRotationDateHeader;
import com.disney.cruise.disneycruise.model.Plan;
import com.disney.wdpro.commons.adapter.RecyclerViewType;
import com.go.disney.disneycruise.onboard.remote.RemoteConfig;
import com.go.disney.disneycruise.onboard.util.OnBoardDateUtils;
import java.util.List;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
public class DiningRotationAdapter extends BaseDelegateAdapter {
    private RecyclerViewType noDataViewType = new RecyclerViewType() { // from class: com.disney.cruise.disneycruise.adapters.DiningRotationAdapter.1
        @Override // com.disney.wdpro.commons.adapter.RecyclerViewType
        public int getViewType() {
            return ViewType.NO_DATA_ITEM.ordinal();
        }
    };
    private PlanDelegate planDelegate;

    public DiningRotationAdapter(RemoteConfig remoteConfig) {
        this.planDelegate = new PlanDelegate(PlanDelegate.Type.DINING_ROTATION, remoteConfig);
        this.delegateAdapters.put(ViewType.DINING_DATE_HEADER.ordinal(), new DinningDateDelegate());
        this.delegateAdapters.put(ViewType.MY_PLANS_ITEM.ordinal(), this.planDelegate);
        this.delegateAdapters.put(ViewType.NO_DATA_ITEM.ordinal(), new EmptyStateDelegate(R$layout.my_plans_no_data_item));
    }

    /* JADX WARN: Type inference incomplete: some casts might be missing */
    public void setDiningRotation(List<Plan> list) {
        if (list.isEmpty()) {
            this.items.add((T) this.noDataViewType);
        } else {
            int size = list.size();
            int i = 0;
            for (Plan plan : list) {
                if (plan.getVoyageDay() != null) {
                    plan.setDayActivityCount(size);
                    i++;
                    plan.setDayActivityPosition(i);
                    DiningRotationDateHeader diningRotationDateHeader = new DiningRotationDateHeader();
                    diningRotationDateHeader.setDate(plan.getDate());
                    diningRotationDateHeader.setDay(plan.getVoyageDay().getDay());
                    diningRotationDateHeader.setDateContentDescription(plan.getVoyageDay().getDateContentDescription());
                    if (!this.items.contains(diningRotationDateHeader)) {
                        this.items.add(diningRotationDateHeader);
                    }
                    this.items.add(plan);
                }
            }
        }
        notifyItemRangeChanged(0, list.size());
    }

    public void setOnViewMenuButtonClickListener(PlanDelegate.OnViewMenuButtonClickListener listener) {
        this.planDelegate.setOnViewMenuButtonClickListener(listener);
    }

    public void setOnLearnMoreButtonClickListener(PlanDelegate.OnLearnMoreButtonClickListener listener) {
        this.planDelegate.setOnLearnMoreButtonClickListener(listener);
    }

    public void scrollToUpcomingMealCard(LinearLayoutManager linearLayoutManager) {
        int position = getPosition();
        if (position > 0) {
            linearLayoutManager.scrollToPositionWithOffset(position, 0);
        }
    }

    private int getPosition() {
        int i = 0;
        for (RecyclerViewType recyclerViewType : getItems()) {
            if ((recyclerViewType instanceof Plan) && !((Plan) recyclerViewType).getEndDateTime().before(OnBoardDateUtils.getCurrentDate())) {
                return i;
            }
            i++;
        }
        return 0;
    }
}
