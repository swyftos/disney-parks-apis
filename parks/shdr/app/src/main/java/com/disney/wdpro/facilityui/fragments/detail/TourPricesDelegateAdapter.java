package com.disney.wdpro.facilityui.fragments.detail;

import android.content.Context;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.commons.adapter.DelegateAdapter;
import com.disney.wdpro.facility.model.FacilityFacet;
import com.disney.wdpro.facilityui.R;
import com.disney.wdpro.facilityui.model.FacetCategory;
import java.text.DecimalFormat;
import java.util.Iterator;
import java.util.List;
import javax.inject.Inject;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
public class TourPricesDelegateAdapter implements DelegateAdapter<ViewHolder, FinderDetailViewModel> {
    private static final String FACET_ID_ADULT = "adult";
    private static final String FACET_ID_GROUP = "group";
    private final Context context;

    public class ViewHolder extends RecyclerView.ViewHolder {
        TextView header;
        TextView subHeader;
        TextView value;

        public ViewHolder(ViewGroup viewGroup) {
            super(LayoutInflater.from(viewGroup.getContext()).inflate(R.layout.finder_detail_module_three_line_facet, viewGroup, false));
            this.header = (TextView) this.itemView.findViewById(R.id.finder_detail_three_line_heading);
            this.value = (TextView) this.itemView.findViewById(R.id.finder_detail_three_line_middle);
            this.subHeader = (TextView) this.itemView.findViewById(R.id.finder_detail_three_line_sub_heading);
        }
    }

    @Inject
    public TourPricesDelegateAdapter(Context context) {
        this.context = context;
    }

    @Override // com.disney.wdpro.commons.adapter.DelegateAdapter
    public void onBindViewHolder(ViewHolder viewHolder, FinderDetailViewModel finderDetailViewModel) {
        String str;
        List<FacilityFacet> facetByCategory = finderDetailViewModel.getFacetByCategory(FacetCategory.FacetCategoryTypes.PRICE);
        String string = this.context.getString(R.string.finder_detail_per_adult);
        Iterator<FacilityFacet> it = facetByCategory.iterator();
        while (true) {
            str = "";
            if (!it.hasNext()) {
                break;
            }
            FacilityFacet next = it.next();
            if (!TextUtils.isEmpty(next.getSubCategory())) {
                string = next.getSubCategory();
            }
            if ("adult".equals(next.getFacetId()) || FACET_ID_GROUP.equals(next.getFacetId())) {
                if (!TextUtils.isEmpty(next.getValue())) {
                    try {
                        str = new DecimalFormat(this.context.getString(R.string.price_display_format)).format(Float.parseFloat(next.getValue().replaceAll("[A-Z]{0,3}\\s", "")));
                        break;
                    } catch (NumberFormatException unused) {
                    }
                }
            }
        }
        if (str.isEmpty()) {
            return;
        }
        TextView textView = viewHolder.header;
        Context context = this.context;
        textView.setText(context.getString(R.string.finder_detail_info_title_colon, context.getString(R.string.finder_detail_price)));
        viewHolder.value.setText(str);
        viewHolder.subHeader.setText(string);
    }

    @Override // com.disney.wdpro.commons.adapter.DelegateAdapter
    public ViewHolder onCreateViewHolder(ViewGroup viewGroup) {
        return new ViewHolder(viewGroup);
    }
}
