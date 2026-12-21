package com.disney.wdpro.support.calendar.internal;

import android.content.Context;
import android.view.View;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.disney.wdpro.support.R$id;
import com.disney.wdpro.support.R$layout;
import dagger.internal.Preconditions;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
public class MonthCellView extends ConstraintLayout {
    private TextView monthCellTextView;
    private int monthCellViewLayoutResId;

    public MonthCellView(Context context) {
        super(context);
        this.monthCellViewLayoutResId = R$layout.month_cell_view;
        initialize();
    }

    /* JADX WARN: Multi-variable type inference failed */
    private void initialize() {
        View.inflate(getContext(), this.monthCellViewLayoutResId, this);
        TextView textView = (TextView) findViewById(R$id.month_cell_text_view);
        this.monthCellTextView = textView;
        Preconditions.checkNotNull(textView, "In the monthCellViewLayoutResId you need to include a TextView with id = month_cell_text_view");
    }
}
