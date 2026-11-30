package at;

import android.content.Context;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.facility.model.FacilityPrice;
import ft.PricesItem;
import java.util.Iterator;
import java.util.List;
import javax.inject.Inject;
import ls.j2;
import ls.l2;
import ls.n2;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
public class l1 implements com.disney.wdpro.commons.adapter.c<a, PricesItem> {
    private final Context context;
    private final bp.l glueTextUtil;

    public class a extends RecyclerView.f0 {
        TextView header;
        TextView subHeader;
        TextView value;

        public a(ViewGroup viewGroup) {
            super(LayoutInflater.from(viewGroup.getContext()).inflate(l2.finder_detail_module_three_line_facet, viewGroup, false));
            this.header = (TextView) ((RecyclerView.f0) this).itemView.findViewById(j2.finder_detail_three_line_heading);
            this.value = (TextView) ((RecyclerView.f0) this).itemView.findViewById(j2.finder_detail_three_line_middle);
            this.subHeader = (TextView) ((RecyclerView.f0) this).itemView.findViewById(j2.finder_detail_three_line_sub_heading);
        }
    }

    @Inject
    public l1(Context context, bp.l lVar) {
        this.context = context;
        this.glueTextUtil = lVar;
    }

    @Override // com.disney.wdpro.commons.adapter.c
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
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
            if (!com.google.common.base.v.b(next.getMaxAmount()) && !com.google.common.base.v.b(next.getMinAmount())) {
                String string = this.context.getString(n2.range_separator);
                priceValue = this.glueTextUtil.g(this.context.getString(n2.finder_detail_price_range), next.getMinAmount(), !com.google.common.base.v.b(this.glueTextUtil.c(string)) ? this.glueTextUtil.c(string) : this.context.getString(n2.default_range_separator), next.getMaxAmount());
                break;
            } else if ("adult".equals(next.getType()) || "group".equals(next.getType())) {
                if (!com.google.common.base.v.b(next.getPriceValue())) {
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

    @Override // com.disney.wdpro.commons.adapter.c
    /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
    public a onCreateViewHolder(ViewGroup viewGroup) {
        return new a(viewGroup);
    }
}
