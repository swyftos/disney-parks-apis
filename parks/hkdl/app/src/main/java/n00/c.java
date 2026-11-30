package n00;

import android.view.LayoutInflater;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.opp.dine.ui.widget.DinePlanCouponsView;

/* JADX INFO: loaded from: hkdl-dex\classes8.dex */
public abstract class c implements com.disney.wdpro.commons.adapter.c<a, t00.k> {

    class a extends RecyclerView.f0 {
        private final DinePlanCouponsView dinePlanCouponsView;

        a(ViewGroup viewGroup) {
            super(LayoutInflater.from(viewGroup.getContext()).inflate(c.this.c().intValue(), viewGroup, false));
            this.dinePlanCouponsView = (DinePlanCouponsView) ((RecyclerView.f0) this).itemView.findViewById(rx.f.opp_dine_review_summary_coupons);
        }

        public void f(t00.k kVar) {
            if (kVar.e()) {
                this.dinePlanCouponsView.setCoupons(kVar.d());
                this.dinePlanCouponsView.setVisibility(0);
            } else {
                this.dinePlanCouponsView.setVisibility(8);
            }
            String strC = kVar.c();
            if (strC == null || strC.isEmpty()) {
                return;
            }
            this.dinePlanCouponsView.setCouponTitle(strC);
        }
    }

    abstract Integer c();

    /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
    public void onBindViewHolder(a aVar, t00.k kVar) {
        aVar.f(kVar);
    }

    /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
    public a onCreateViewHolder(ViewGroup viewGroup) {
        return new a(viewGroup);
    }
}
