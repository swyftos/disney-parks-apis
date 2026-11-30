package com.disney.wdpro.support.calendar.internal;

import android.view.View;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.support.R$id;

/* JADX INFO: loaded from: classes3.dex */
public class DayViewHolder extends RecyclerView.ViewHolder {
    public final TextView dayTextView;
    public final MonthCellView monthCellView;

    public DayViewHolder(final View itemView) {
        super(itemView);
        this.monthCellView = (MonthCellView) itemView;
        this.dayTextView = (TextView) itemView.findViewById(R$id.month_cell_text_view);
    }
}
