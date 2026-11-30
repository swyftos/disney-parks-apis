package com.disney.wdpro.secommerce.ui.delegates;

import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.commons.adapter.g;
import com.disney.wdpro.secommerce.R;
import com.disney.wdpro.secommerce.ui.model.SingleDateItem;
import com.disney.wdpro.secommerce.util.DateTimeUtil;
import java.util.List;
import java.util.Locale;

/* JADX INFO: loaded from: dlr-dex\classes26.dex */
public class SingleDateDelegateAdapter implements com.disney.wdpro.commons.adapter.c<SingleDateViewHolder, SingleDateItem> {
    private Locale locale;

    public class SingleDateViewHolder extends RecyclerView.g0 {
        private TextView dateDetails;
        private TextView priceDetails;
        private TextView title;

        public SingleDateViewHolder(ViewGroup viewGroup) {
            super(LayoutInflater.from(viewGroup.getContext()).inflate(R.layout.se_item_single_date, viewGroup, false));
            this.title = (TextView) ((RecyclerView.g0) this).itemView.findViewById(R.id.single_date_title);
            this.dateDetails = (TextView) ((RecyclerView.g0) this).itemView.findViewById(R.id.single_date_date_details);
            this.priceDetails = (TextView) ((RecyclerView.g0) this).itemView.findViewById(R.id.single_date_price_details);
        }
    }

    public SingleDateDelegateAdapter(Locale locale) {
        this.locale = locale;
    }

    public /* bridge */ /* synthetic */ void onBindViewHolder(RecyclerView.g0 g0Var, g gVar, List list) {
        super.onBindViewHolder(g0Var, gVar, list);
    }

    public SingleDateViewHolder onCreateViewHolder(ViewGroup viewGroup) {
        return new SingleDateViewHolder(viewGroup);
    }

    public void onBindViewHolder(SingleDateViewHolder singleDateViewHolder, SingleDateItem singleDateItem) {
        singleDateViewHolder.priceDetails.setText(singleDateItem.getPriceDetails());
        singleDateViewHolder.dateDetails.setText(DateTimeUtil.getFormattedStringDate(singleDateItem.getDate(), DateTimeUtil.DATE_TIME_FORMAT, DateTimeUtil.DAY_MONTH_DAY_YEAR_FORMAT, this.locale));
        singleDateViewHolder.title.setText(singleDateItem.getTitle());
    }
}
