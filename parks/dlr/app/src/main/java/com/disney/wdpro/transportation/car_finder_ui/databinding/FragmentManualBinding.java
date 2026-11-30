package com.disney.wdpro.transportation.car_finder_ui.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.NumberPicker;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.constraintlayout.widget.Barrier;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.widget.NestedScrollView;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.transportation.car_finder_ui.R;
import z9.a;
import z9.b;

/* JADX INFO: loaded from: dlr-dex\classes28.dex */
public final class FragmentManualBinding implements a {
    public final Barrier barrier;
    public final Button cancelButton;
    public final Button confirmButton;
    public final TextView manualTitle;
    public final NumberPicker primaryNumberPicker;
    public final ConstraintLayout primaryPickerLayout;
    public final TextView primarySubtitle;
    public final TextView primaryTitle;
    public final RecyclerView recyclerViewGrid;
    private final NestedScrollView rootView;
    public final NumberPicker secondaryNumberPicker;
    public final ConstraintLayout secondaryPickerLayout;
    public final TextView secondaryTitle;
    public final ConstraintLayout sectionPicker;
    public final TextView sectionPickerSubtitle;
    public final LinearLayout selectedLayout;
    public final AppCompatTextView tooFarDesc;

    private FragmentManualBinding(NestedScrollView nestedScrollView, Barrier barrier, Button button, Button button2, TextView textView, NumberPicker numberPicker, ConstraintLayout constraintLayout, TextView textView2, TextView textView3, RecyclerView recyclerView, NumberPicker numberPicker2, ConstraintLayout constraintLayout2, TextView textView4, ConstraintLayout constraintLayout3, TextView textView5, LinearLayout linearLayout, AppCompatTextView appCompatTextView) {
        this.rootView = nestedScrollView;
        this.barrier = barrier;
        this.cancelButton = button;
        this.confirmButton = button2;
        this.manualTitle = textView;
        this.primaryNumberPicker = numberPicker;
        this.primaryPickerLayout = constraintLayout;
        this.primarySubtitle = textView2;
        this.primaryTitle = textView3;
        this.recyclerViewGrid = recyclerView;
        this.secondaryNumberPicker = numberPicker2;
        this.secondaryPickerLayout = constraintLayout2;
        this.secondaryTitle = textView4;
        this.sectionPicker = constraintLayout3;
        this.sectionPickerSubtitle = textView5;
        this.selectedLayout = linearLayout;
        this.tooFarDesc = appCompatTextView;
    }

    public static FragmentManualBinding bind(View view) {
        ConstraintLayout constraintLayoutA;
        RecyclerView recyclerViewA;
        ConstraintLayout constraintLayoutA2;
        ConstraintLayout constraintLayoutA3;
        AppCompatTextView appCompatTextViewA;
        int i = R.id.barrier;
        Barrier barrierA = b.a(view, i);
        if (barrierA != null) {
            i = R.id.cancel_button;
            Button button = (Button) b.a(view, i);
            if (button != null) {
                i = R.id.confirm_button;
                Button button2 = (Button) b.a(view, i);
                if (button2 != null) {
                    i = R.id.manual_title;
                    TextView textView = (TextView) b.a(view, i);
                    if (textView != null) {
                        i = R.id.primary_number_picker;
                        NumberPicker numberPicker = (NumberPicker) b.a(view, i);
                        if (numberPicker != null && (constraintLayoutA = b.a(view, (i = R.id.primary_picker_layout))) != null) {
                            i = R.id.primary_subtitle;
                            TextView textView2 = (TextView) b.a(view, i);
                            if (textView2 != null) {
                                i = R.id.primary_title;
                                TextView textView3 = (TextView) b.a(view, i);
                                if (textView3 != null && (recyclerViewA = b.a(view, (i = R.id.recycler_view_grid))) != null) {
                                    i = R.id.secondary_number_picker;
                                    NumberPicker numberPicker2 = (NumberPicker) b.a(view, i);
                                    if (numberPicker2 != null && (constraintLayoutA2 = b.a(view, (i = R.id.secondary_picker_layout))) != null) {
                                        i = R.id.secondary_title;
                                        TextView textView4 = (TextView) b.a(view, i);
                                        if (textView4 != null && (constraintLayoutA3 = b.a(view, (i = R.id.section_picker))) != null) {
                                            i = R.id.section_picker_subtitle;
                                            TextView textView5 = (TextView) b.a(view, i);
                                            if (textView5 != null) {
                                                i = R.id.selected_layout;
                                                LinearLayout linearLayout = (LinearLayout) b.a(view, i);
                                                if (linearLayout != null && (appCompatTextViewA = b.a(view, (i = R.id.too_far_desc))) != null) {
                                                    return new FragmentManualBinding((NestedScrollView) view, barrierA, button, button2, textView, numberPicker, constraintLayoutA, textView2, textView3, recyclerViewA, numberPicker2, constraintLayoutA2, textView4, constraintLayoutA3, textView5, linearLayout, appCompatTextViewA);
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static FragmentManualBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static FragmentManualBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.fragment_manual, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public NestedScrollView getRoot() {
        return this.rootView;
    }
}
