package com.disney.wdpro.support.calendar.internal;

import android.view.View;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;

/* JADX INFO: loaded from: dlr-dex\classes26.dex */
public class e extends RecyclerView.g0 {
    public final TextView dayTextView;
    public final MonthCellView monthCellView;

    /* JADX WARN: Multi-variable type inference failed */
    public e(View view) {
        super(view);
        this.monthCellView = (MonthCellView) view;
        this.dayTextView = (TextView) view.findViewById(h70.g.month_cell_text_view);
    }

    void bind(String str, k kVar) {
        bind(str, null, null, true, kVar, false);
    }

    void bind(String str, String str2, String str3, boolean z, k kVar, boolean z2) {
        this.monthCellView.c(str, str2, str3, z, kVar, z2);
    }
}
