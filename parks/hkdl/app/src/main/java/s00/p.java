package s00;

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;

/* JADX INFO: loaded from: hkdl-dex\classes8.dex */
public class p implements com.disney.wdpro.commons.adapter.a<com.disney.wdpro.commons.adapter.f.a, q.a> {
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public void a(com.disney.wdpro.commons.adapter.f.a aVar, q.a aVar2) {
        View view = ((RecyclerView.f0) aVar).itemView;
        view.setContentDescription(view.getContext().getString(rx.j.opp_dine_accessibility_cart_item_header_included_with_meals, Integer.valueOf(aVar2.c())));
    }
}
