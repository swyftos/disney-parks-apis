package com.disney.wdpro.support.calendar.internal;

import android.view.View;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.support.R;

/* JADX INFO: loaded from: aulani-dex\classes5.dex */
public class DayViewHolder extends RecyclerView.ViewHolder {
    public final TextView dayTextView;
    public final MonthCellView monthCellView;

    /* JADX WARN: Multi-variable type inference failed */
    public DayViewHolder(final View itemView) {
        super(itemView);
        this.monthCellView = (MonthCellView) itemView;
        this.dayTextView = (TextView) itemView.findViewById(R.id.month_cell_text_view);
    }

    void bind(String label, MonthCellViewStyle style) {
        bind(label, null, null, true, style, false);
    }

    void bind(String label, String accessibilityLabel, String accessibilitySuffix, boolean accessibilityCategoryNameEnabled, MonthCellViewStyle style, boolean isSelectedDate) {
        this.monthCellView.bind(label, accessibilityLabel, accessibilitySuffix, accessibilityCategoryNameEnabled, style, isSelectedDate);
    }
}
