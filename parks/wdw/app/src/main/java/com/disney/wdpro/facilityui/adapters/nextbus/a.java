package com.disney.wdpro.facilityui.adapters.nextbus;

import android.content.res.Resources;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.commons.utils.l;
import com.disney.wdpro.facilityui.k2;
import com.disney.wdpro.facilityui.o2;

/* JADX INFO: loaded from: classes3.dex */
public class a implements com.disney.wdpro.commons.adapter.c {
    l glueTextUtil;
    private final int layoutRes;

    /* JADX INFO: renamed from: com.disney.wdpro.facilityui.adapters.nextbus.a$a, reason: collision with other inner class name */
    public static class C0006a extends RecyclerView.g0 {
        public C0006a(ViewGroup viewGroup, int i) {
            super(LayoutInflater.from(viewGroup.getContext()).inflate(i, viewGroup, false));
        }

        public void c(g.b bVar, l lVar) {
            TextView textView = (TextView) ((RecyclerView.g0) this).itemView.findViewById(k2.error_message);
            Resources resources = ((RecyclerView.g0) this).itemView.getContext().getResources();
            if (bVar.a()) {
                textView.setText(lVar.c(resources.getString(o2.cb_next_bus_connection_error_message)));
            } else {
                textView.setText(lVar.c(resources.getString(o2.cb_next_bus_error_display_message)));
            }
        }
    }

    public a(int i, l lVar) {
        this.layoutRes = i;
        this.glueTextUtil = lVar;
    }

    public void onBindViewHolder(RecyclerView.g0 g0Var, com.disney.wdpro.commons.adapter.g gVar) {
        if ((g0Var instanceof C0006a) && (gVar instanceof g.b)) {
            ((C0006a) g0Var).c((g.b) gVar, this.glueTextUtil);
        }
    }

    public RecyclerView.g0 onCreateViewHolder(ViewGroup viewGroup) {
        return new C0006a(viewGroup, this.layoutRes);
    }
}
