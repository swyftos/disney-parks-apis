package s00;

import android.content.Context;
import androidx.recyclerview.widget.RecyclerView;

/* JADX INFO: loaded from: hkdl-dex\classes8.dex */
public class l implements com.disney.wdpro.commons.adapter.a<d.b, t00.g> {
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public void a(d.b bVar, t00.g gVar) {
        String strG;
        Context context = ((RecyclerView.f0) bVar).itemView.getContext();
        k70.d dVar = new k70.d(context);
        int iE = gVar.e();
        if (gVar.g()) {
            strG = bVar.h(iE);
        } else {
            int iF = gVar.f();
            if (iF > 1 && iE == 1) {
                dVar.e(bVar.i(iF));
            }
            strG = bVar.g(iE, iF);
        }
        dVar.l(strG).l(gVar.d()).l(context.getString(rx.j.opp_dine_accessibility_cart_item_header_base_price));
        bVar.j(v00.b.b(context, dVar, gVar.c()).o());
    }
}
