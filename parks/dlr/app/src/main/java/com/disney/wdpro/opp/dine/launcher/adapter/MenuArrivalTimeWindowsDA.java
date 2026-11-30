package com.disney.wdpro.opp.dine.launcher.adapter;

import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.commons.adapter.c;
import com.disney.wdpro.commons.adapter.g;
import com.disney.wdpro.opp.dine.ui.adapter.ArrivalWindowsViewHolder;
import com.disney.wdpro.opp.dine.ui.adapter.time_slots.ArrivalWindowTimeBrickViewHolder;
import com.disney.wdpro.opp.dine.ui.model.ArrivalWindowsViewRecyclerModel;
import java.util.List;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
public class MenuArrivalTimeWindowsDA implements c<ArrivalWindowsViewHolder, ArrivalWindowsViewRecyclerModel> {
    public static final int VIEW_TYPE = 10001;
    private final ArrivalWindowTimeBrickViewHolder.ArrivalWindowViewHolderActions timeBricksActions;

    public MenuArrivalTimeWindowsDA(ArrivalWindowTimeBrickViewHolder.ArrivalWindowViewHolderActions arrivalWindowViewHolderActions) {
        this.timeBricksActions = arrivalWindowViewHolderActions;
    }

    public /* bridge */ /* synthetic */ void onBindViewHolder(RecyclerView.g0 g0Var, g gVar, List list) {
        super.onBindViewHolder(g0Var, gVar, list);
    }

    public ArrivalWindowsViewHolder onCreateViewHolder(ViewGroup viewGroup) {
        return new ArrivalWindowsViewHolder(viewGroup, this.timeBricksActions);
    }

    public void onBindViewHolder(ArrivalWindowsViewHolder arrivalWindowsViewHolder, ArrivalWindowsViewRecyclerModel arrivalWindowsViewRecyclerModel) {
        arrivalWindowsViewHolder.bind(arrivalWindowsViewRecyclerModel);
    }
}
