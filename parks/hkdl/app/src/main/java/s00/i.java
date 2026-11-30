package s00;

import android.content.Context;
import androidx.recyclerview.widget.RecyclerView;

/* JADX INFO: loaded from: hkdl-dex\classes8.dex */
public class i implements com.disney.wdpro.commons.adapter.a<a.C0070a, t00.b> {
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public void a(a.C0070a c0070a, t00.b bVar) {
        Context context = ((RecyclerView.f0) c0070a).itemView.getContext();
        k70.d dVarJ = new k70.d(context).j(rx.j.opp_dine_accessibility_item_total_prefix);
        c0070a.i((bVar.g() ? v00.b.d(context, dVarJ, bVar.e()) : v00.b.d(context, dVarJ, bVar.f())).o());
    }
}
