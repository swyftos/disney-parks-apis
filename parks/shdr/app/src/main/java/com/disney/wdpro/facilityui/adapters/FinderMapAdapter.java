package com.disney.wdpro.facilityui.adapters;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.commons.navigation.NavigationExecutor;
import com.disney.wdpro.facility.dao.FacilityDAO;
import com.disney.wdpro.facilityui.R;
import com.disney.wdpro.facilityui.business.FacilityLocationRule;
import com.disney.wdpro.facilityui.business.FacilityStatusRule;
import com.disney.wdpro.facilityui.fragments.FacilityConfig;
import com.disney.wdpro.facilityui.fragments.WayfindingFacilityConfig;
import com.disney.wdpro.facilityui.manager.FacilityUIManager;
import com.disney.wdpro.facilityui.model.FacilityType;
import com.disney.wdpro.httpclient.authentication.AuthenticationManager;
import com.disney.wdpro.support.acp.ACPUtils;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
@NBSInstrumented
public class FinderMapAdapter extends FinderListAdapter {
    private final NavigationExecutor navigator;
    private OnFinderMapAdapterListener onFinderMapAdapterListener;
    private final boolean showWayfindingEntryPoints;
    private final WayfindingFacilityConfig.WayfindingNavigationEntries wayfindingNavigationEntries;

    public interface OnFinderMapAdapterListener {
        void onGetDirectionsClicked(String str);
    }

    public static /* synthetic */ boolean $r8$lambda$HiddINk1MwNVvZderHDhVxmVACg(FinderMapAdapter finderMapAdapter, int i, View view, MotionEvent motionEvent) {
        finderMapAdapter.getClass();
        if (1 != motionEvent.getActionMasked()) {
            return false;
        }
        OnFinderMapAdapterListener onFinderMapAdapterListener = finderMapAdapter.onFinderMapAdapterListener;
        if (onFinderMapAdapterListener != null) {
            onFinderMapAdapterListener.onGetDirectionsClicked(finderMapAdapter.getFacilities().get(i).getId());
            return false;
        }
        finderMapAdapter.navigator.navigate("", finderMapAdapter.wayfindingNavigationEntries.getFacilityDirectionsNavigationEntry(finderMapAdapter.getFacilities().get(i).getId(), view.getContext()));
        return false;
    }

    public FinderMapAdapter(Context context, OnFinderMapAdapterListener onFinderMapAdapterListener, FacilityLocationRule facilityLocationRule, FacilityStatusRule facilityStatusRule, FacilityConfig facilityConfig, FacilityDAO facilityDAO, FacilityUIManager facilityUIManager, AuthenticationManager authenticationManager, ACPUtils aCPUtils) {
        this(context, facilityLocationRule, facilityStatusRule, facilityConfig, facilityDAO, facilityUIManager, authenticationManager, aCPUtils);
        this.onFinderMapAdapterListener = onFinderMapAdapterListener;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public FinderMapAdapter(Context context, FacilityLocationRule facilityLocationRule, FacilityStatusRule facilityStatusRule, FacilityConfig facilityConfig, FacilityDAO facilityDAO, FacilityUIManager facilityUIManager, AuthenticationManager authenticationManager, ACPUtils aCPUtils) {
        super(context, facilityLocationRule, facilityStatusRule, facilityDAO, facilityUIManager, authenticationManager, aCPUtils);
        this.showWayfindingEntryPoints = facilityConfig.getWayfindingFacilityConfig().isShowWayfindingEntryPoints();
        this.wayfindingNavigationEntries = facilityConfig.getWayfindingFacilityConfig().getNavigationEntries();
        if (context instanceof NavigationExecutor) {
            this.navigator = (NavigationExecutor) context;
            return;
        }
        throw new IllegalStateException("Activity must extends " + NavigationExecutor.class.getName());
    }

    @Override // com.disney.wdpro.facilityui.adapters.FinderListAdapter, androidx.recyclerview.widget.RecyclerView.Adapter
    public void onBindViewHolder(RecyclerView.ViewHolder viewHolder, final int i) {
        NBSActionInstrumentation.setRowTagForList(viewHolder, i);
        super.onBindViewHolder(viewHolder, i);
        FinderListViewHolder finderListViewHolder = (FinderListViewHolder) viewHolder;
        if (!this.showWayfindingEntryPoints) {
            finderListViewHolder.divider.setVisibility(8);
            finderListViewHolder.getDirectionsButton.setVisibility(8);
        } else {
            finderListViewHolder.divider.setVisibility(0);
            finderListViewHolder.getDirectionsButton.setVisibility(0);
            finderListViewHolder.getDirectionsButton.setOnTouchListener(new View.OnTouchListener() { // from class: com.disney.wdpro.facilityui.adapters.FinderMapAdapter$$ExternalSyntheticLambda0
                @Override // android.view.View.OnTouchListener
                public final boolean onTouch(View view, MotionEvent motionEvent) {
                    return FinderMapAdapter.$r8$lambda$HiddINk1MwNVvZderHDhVxmVACg(this.f$0, i, view, motionEvent);
                }
            });
        }
    }

    @Override // com.disney.wdpro.facilityui.adapters.FinderListAdapter, androidx.recyclerview.widget.RecyclerView.Adapter
    public RecyclerView.ViewHolder onCreateViewHolder(ViewGroup viewGroup, int i) {
        FinderListViewHolder finderListViewHolder = new FinderListViewHolder(LayoutInflater.from(viewGroup.getContext()).inflate(R.layout.cell_map_item, viewGroup, false));
        finderListViewHolder.setViewHolderType(FinderListViewHolder.ViewHolderType.MAP);
        return finderListViewHolder;
    }

    @Override // com.disney.wdpro.facilityui.adapters.FinderListAdapter
    protected boolean shouldShowLocation(FacilityType facilityType) {
        return true;
    }
}
