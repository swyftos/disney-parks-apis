package com.disney.hkdluilib.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.disney.hkdluilib.R;
import s9.a;
import s9.b;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
public final class FragmentOptionPickerDialogBinding implements a {
    public final ConstraintLayout container;
    public final TextView done;
    public final LinearLayout optionContainer;
    private final ConstraintLayout rootView;
    public final TextView title;

    private FragmentOptionPickerDialogBinding(ConstraintLayout constraintLayout, ConstraintLayout constraintLayout2, TextView textView, LinearLayout linearLayout, TextView textView2) {
        this.rootView = constraintLayout;
        this.container = constraintLayout2;
        this.done = textView;
        this.optionContainer = linearLayout;
        this.title = textView2;
    }

    public static FragmentOptionPickerDialogBinding bind(View view) {
        ConstraintLayout constraintLayout = (ConstraintLayout) view;
        int i = R.id.done;
        TextView textView = (TextView) b.a(view, i);
        if (textView != null) {
            i = R.id.optionContainer;
            LinearLayout linearLayout = (LinearLayout) b.a(view, i);
            if (linearLayout != null) {
                i = R.id.title;
                TextView textView2 = (TextView) b.a(view, i);
                if (textView2 != null) {
                    return new FragmentOptionPickerDialogBinding(constraintLayout, constraintLayout, textView, linearLayout, textView2);
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static FragmentOptionPickerDialogBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static FragmentOptionPickerDialogBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.fragment_option_picker_dialog, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public ConstraintLayout getRoot() {
        return this.rootView;
    }
}
