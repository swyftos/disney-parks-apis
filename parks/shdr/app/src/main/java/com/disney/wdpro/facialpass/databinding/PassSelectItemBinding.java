package com.disney.wdpro.facialpass.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CheckBox;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.disney.wdpro.facialpass.R;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
public final class PassSelectItemBinding implements ViewBinding {
    public final TextView passCategoryTextView;
    public final TextView passDescriptionTextView;
    private final LinearLayout rootView;
    public final TextView splitActivatedTextView;
    public final View splitLineView;
    public final CheckBox ticketSelectCheckBox;

    private PassSelectItemBinding(LinearLayout linearLayout, TextView textView, TextView textView2, TextView textView3, View view, CheckBox checkBox) {
        this.rootView = linearLayout;
        this.passCategoryTextView = textView;
        this.passDescriptionTextView = textView2;
        this.splitActivatedTextView = textView3;
        this.splitLineView = view;
        this.ticketSelectCheckBox = checkBox;
    }

    public static PassSelectItemBinding bind(View view) {
        View viewFindChildViewById;
        int i = R.id.pass_category_text_view;
        TextView textView = (TextView) ViewBindings.findChildViewById(view, i);
        if (textView != null) {
            i = R.id.pass_description_text_view;
            TextView textView2 = (TextView) ViewBindings.findChildViewById(view, i);
            if (textView2 != null) {
                i = R.id.split_activated_text_view;
                TextView textView3 = (TextView) ViewBindings.findChildViewById(view, i);
                if (textView3 != null && (viewFindChildViewById = ViewBindings.findChildViewById(view, (i = R.id.split_line_view))) != null) {
                    i = R.id.ticket_select_check_box;
                    CheckBox checkBox = (CheckBox) ViewBindings.findChildViewById(view, i);
                    if (checkBox != null) {
                        return new PassSelectItemBinding((LinearLayout) view, textView, textView2, textView3, viewFindChildViewById, checkBox);
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static PassSelectItemBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static PassSelectItemBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.pass_select_item, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    @Override // androidx.viewbinding.ViewBinding
    public LinearLayout getRoot() {
        return this.rootView;
    }
}
