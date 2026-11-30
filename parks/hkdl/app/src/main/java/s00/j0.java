package s00;

import android.content.Context;
import android.content.res.Resources;
import androidx.recyclerview.widget.RecyclerView;

/* JADX INFO: loaded from: hkdl-dex\classes8.dex */
public class j0 implements com.disney.wdpro.commons.adapter.a<g.b, t00.s> {
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public void a(g.b bVar, t00.s sVar) {
        Context context = ((RecyclerView.f0) bVar).itemView.getContext();
        Resources resources = context.getResources();
        int iE = sVar.e();
        k70.d dVar = new k70.d(context);
        dVar.i(sVar.d() + 1, iE).e(resources.getQuantityString(rx.i.opp_dine_accessibility_item_promo_and_discount, iE)).e(sVar.getDescription());
        if (bVar.h().getVisibility() == 0) {
            boolean zF = sVar.f();
            int iC = sVar.c();
            if (zF) {
                iC = Math.abs(iC);
            }
            v00.b.b(context, dVar, iC);
        }
        dVar.l(resources.getString(rx.j.opp_dine_accessibility_button_suffix));
        bVar.i(dVar.o());
    }
}
