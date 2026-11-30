package com.disney.wdpro.facilityui.fragments.detail;

import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.commons.adapter.DelegateAdapter;
import com.disney.wdpro.facilityui.R;
import com.disney.wdpro.facilityui.util.PropertyUtil;
import javax.inject.Inject;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
public class FacilityDisneyFastPassServiceDelegateAdapter implements DelegateAdapter<FastPassServiceViewHolder, FinderDetailViewModel> {

    public class FastPassServiceViewHolder extends RecyclerView.ViewHolder {
        TextView detailText;

        public FastPassServiceViewHolder(ViewGroup viewGroup) {
            super(LayoutInflater.from(viewGroup.getContext()).inflate(R.layout.finder_detail_module_fastpass_service, viewGroup, false));
            this.detailText = (TextView) this.itemView.findViewById(R.id.finder_detail_fastpass);
        }
    }

    @Inject
    public FacilityDisneyFastPassServiceDelegateAdapter() {
    }

    @Override // com.disney.wdpro.commons.adapter.DelegateAdapter
    public void onBindViewHolder(FastPassServiceViewHolder fastPassServiceViewHolder, FinderDetailViewModel finderDetailViewModel) {
        if (PropertyUtil.isStandbyPassFacility(finderDetailViewModel.getFinderItem().getId(), fastPassServiceViewHolder.itemView.getContext())) {
            fastPassServiceViewHolder.detailText.setText(R.string.finder_detail_disney_fastpass_for_standby_pass);
        }
    }

    @Override // com.disney.wdpro.commons.adapter.DelegateAdapter
    public FastPassServiceViewHolder onCreateViewHolder(ViewGroup viewGroup) {
        return new FastPassServiceViewHolder(viewGroup);
    }
}
