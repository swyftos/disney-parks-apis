package com.disney.wdpro.transportation.car_finder_ui.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.disney.wdpro.transportation.car_finder_ui.R;
import z9.a;
import z9.b;

/* JADX INFO: loaded from: dlr-dex\classes28.dex */
public final class RowLevelContainerBinding implements a {
    private final ConstraintLayout rootView;
    public final AppCompatTextView rowLevelName;
    public final AppCompatTextView rowLevelNumber;

    private RowLevelContainerBinding(ConstraintLayout constraintLayout, AppCompatTextView appCompatTextView, AppCompatTextView appCompatTextView2) {
        this.rootView = constraintLayout;
        this.rowLevelName = appCompatTextView;
        this.rowLevelNumber = appCompatTextView2;
    }

    public static RowLevelContainerBinding bind(View view) {
        AppCompatTextView appCompatTextViewA;
        int i = R.id.row_level_name;
        AppCompatTextView appCompatTextViewA2 = b.a(view, i);
        if (appCompatTextViewA2 == null || (appCompatTextViewA = b.a(view, (i = R.id.row_level_number))) == null) {
            throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
        }
        return new RowLevelContainerBinding((ConstraintLayout) view, appCompatTextViewA2, appCompatTextViewA);
    }

    public static RowLevelContainerBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static RowLevelContainerBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.row_level_container, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public ConstraintLayout getRoot() {
        return this.rootView;
    }
}
