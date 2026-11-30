package s00;

import android.content.Context;
import androidx.recyclerview.widget.RecyclerView;

/* JADX INFO: loaded from: hkdl-dex\classes8.dex */
public class j implements com.disney.wdpro.commons.adapter.a<c.a, t00.f> {
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public void a(c.a aVar, t00.f fVar) {
        Context context = ((RecyclerView.f0) aVar).itemView.getContext();
        String strA = u00.b.a(context.getResources(), fVar.e(), fVar.f());
        if (fVar.l()) {
            strA = context.getString(rx.j.opp_dine_cart_item_footer_negative_primary_text, strA);
        }
        k70.d dVarL = new k70.d(context).j(rx.j.opp_dine_accessibility_item_total_prefix).l(strA);
        if (fVar.n()) {
            dVarL.j(rx.j.opp_dine_accessibility_cart_item_footer_dine_plan_extra_modifier_price_prefix);
            dVarL = v00.b.b(context, dVarL, fVar.g());
        }
        if (fVar.h()) {
            dVarL.j(rx.j.opp_dine_cart_item_footer_included_with_meals_per_entree);
        }
        aVar.i(dVarL.o());
    }
}
