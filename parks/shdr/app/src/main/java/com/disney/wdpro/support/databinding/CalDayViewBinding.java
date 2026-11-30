package com.disney.wdpro.support.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.viewbinding.ViewBinding;
import com.disney.wdpro.support.R;
import com.disney.wdpro.support.monthview_calendar.custom_view.SquareTextView;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes4.dex */
public final class CalDayViewBinding implements ViewBinding {
    private final SquareTextView rootView;

    private CalDayViewBinding(SquareTextView squareTextView) {
        this.rootView = squareTextView;
    }

    public static CalDayViewBinding bind(View view) {
        if (view != null) {
            return new CalDayViewBinding((SquareTextView) view);
        }
        throw new NullPointerException("rootView");
    }

    public static CalDayViewBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static CalDayViewBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.cal_day_view, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    @Override // androidx.viewbinding.ViewBinding
    public SquareTextView getRoot() {
        return this.rootView;
    }
}
