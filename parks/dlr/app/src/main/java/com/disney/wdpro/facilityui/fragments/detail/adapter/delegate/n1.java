package com.disney.wdpro.facilityui.fragments.detail.adapter.delegate;

import android.content.Context;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.facility.model.FacilityPrice;
import com.disney.wdpro.facilityui.j2;
import com.disney.wdpro.facilityui.l2;
import com.disney.wdpro.facilityui.n2;
import java.util.Iterator;
import java.util.List;
import javax.inject.Inject;
import jo.PricesItem;

/* JADX INFO: loaded from: dlr-dex\classes35.dex */
public class n1 implements com.disney.wdpro.commons.adapter.c<a, PricesItem> {
    private static final String FACET_ID_ADULT = "adult";
    private static final String FACET_ID_GROUP = "group";
    private final Context context;
    private final com.disney.wdpro.commons.utils.l glueTextUtil;

    public class a extends RecyclerView.g0 {
        TextView header;
        TextView subHeader;
        TextView value;

        public a(ViewGroup viewGroup) {
            super(LayoutInflater.from(viewGroup.getContext()).inflate(l2.finder_detail_module_three_line_facet, viewGroup, false));
            this.header = (TextView) ((RecyclerView.g0) this).itemView.findViewById(j2.finder_detail_three_line_heading);
            this.value = (TextView) ((RecyclerView.g0) this).itemView.findViewById(j2.finder_detail_three_line_middle);
            this.subHeader = (TextView) ((RecyclerView.g0) this).itemView.findViewById(j2.finder_detail_three_line_sub_heading);
        }
    }

    @Inject
    public n1(Context context, com.disney.wdpro.commons.utils.l lVar) {
        this.context = context;
        this.glueTextUtil = lVar;
    }

    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public void onBindViewHolder(a aVar, PricesItem pricesItem) {
        String priceValue;
        List<FacilityPrice> listU = pricesItem.getFinderDetailViewModel().u();
        String strC = this.glueTextUtil.c(this.context.getString(n2.cb_finder_detail_per_adult));
        Iterator<FacilityPrice> it = listU.iterator();
        while (true) {
            if (!it.hasNext()) {
                priceValue = "";
                break;
            }
            FacilityPrice next = it.next();
            if (!TextUtils.isEmpty(next.getPriceDisclaimer())) {
                strC = next.getPriceDisclaimer();
            }
            if (!com.google.common.base.y.b(next.getMaxAmount()) && !com.google.common.base.y.b(next.getMinAmount())) {
                String string = this.context.getString(n2.range_separator);
                priceValue = this.glueTextUtil.g(this.context.getString(n2.finder_detail_price_range), new Object[]{next.getMinAmount(), !com.google.common.base.y.b(this.glueTextUtil.c(string)) ? this.glueTextUtil.c(string) : this.context.getString(n2.default_range_separator), next.getMaxAmount()});
                break;
            } else if ("adult".equals(next.getType()) || FACET_ID_GROUP.equals(next.getType())) {
                if (!com.google.common.base.y.b(next.getPriceValue())) {
                    priceValue = next.getPriceValue();
                    break;
                }
            }
        }
        if (priceValue.isEmpty()) {
            return;
        }
        aVar.header.setText(this.glueTextUtil.c(this.context.getResources().getString(n2.cb_finder_detail_price)));
        aVar.value.setText(priceValue);
        aVar.subHeader.setText(strC);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public a onCreateViewHolder(ViewGroup viewGroup) {
        return new a(viewGroup);
    }
}
