package com.disney.wdpro.support.calendar.internal;

import android.view.View;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;

/* JADX INFO: loaded from: hkdl-dex\classes9.dex */
public class d extends RecyclerView.f0 {
    public final TextView dayTextView;
    public final MonthCellView monthCellView;

    /* JADX WARN: Multi-variable type inference failed */
    public d(View view) {
        super(view);
        this.monthCellView = (MonthCellView) view;
        this.dayTextView = (TextView) view.findViewById(j70.g.month_cell_text_view);
    }

    void f(String str, h hVar) {
        g(str, null, null, true, hVar, false);
    }

    void g(String str, String str2, String str3, boolean z, h hVar, boolean z2) {
        this.monthCellView.e(str, str2, str3, z, hVar, z2);
    }
}
