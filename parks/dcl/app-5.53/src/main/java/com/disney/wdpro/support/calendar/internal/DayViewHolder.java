package com.disney.wdpro.support.calendar.internal;

import android.view.View;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.support.R$id;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
public class DayViewHolder extends RecyclerView.ViewHolder {
    public final TextView dayTextView;
    public final MonthCellView monthCellView;

    /* JADX WARN: Multi-variable type inference failed */
    public DayViewHolder(final View itemView) {
        super(itemView);
        this.monthCellView = (MonthCellView) itemView;
        this.dayTextView = (TextView) itemView.findViewById(R$id.month_cell_text_view);
    }
}
