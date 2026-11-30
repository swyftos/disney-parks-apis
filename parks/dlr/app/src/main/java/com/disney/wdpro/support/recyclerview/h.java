package com.disney.wdpro.support.recyclerview;

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.aligator.NavigationEntry;
import com.disney.wdpro.analytics.m;
import com.disney.wdpro.facility.flex.e0;
import com.google.common.base.s;

/* JADX INFO: loaded from: dlr-dex\classes26.dex */
public final class h {
    public static /* synthetic */ void a(e eVar, NavigationEntry navigationEntry, com.disney.wdpro.commons.adapter.g gVar, m mVar, View.OnClickListener onClickListener, View view) {
        eVar.onItemClicked(navigationEntry, gVar);
        if (mVar != null) {
            eVar.onAnalyticsModelFired(mVar);
        }
        if (onClickListener != null) {
            onClickListener.onClick(view);
        }
    }

    public static void b(View view, final com.disney.wdpro.commons.adapter.g gVar, final NavigationEntry navigationEntry, final m mVar, final View.OnClickListener onClickListener) {
        final e eVarC = c(view);
        view.setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.support.recyclerview.g
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                h.a(eVarC, navigationEntry, gVar, mVar, onClickListener, view2);
            }
        });
    }

    public static e c(View view) {
        e eVarG = e0.g(view.getContext());
        s.e(eVarG instanceof e, "The Activity should implement RecyclerViewClickListener.");
        return eVarG;
    }

    public static e d(RecyclerView.g0 g0Var) {
        return c(g0Var.itemView);
    }
}
