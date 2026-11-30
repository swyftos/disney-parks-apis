package com.disney.wdpro.dine.ui.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CheckBox;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.disney.wdpro.dine.ui.R;
import com.disney.wdpro.support.views.HyperionButton;
import z9.a;
import z9.b;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
public final class LayoutDinnerShowOptionsBinding implements a {
    public final CheckBox cbSignLanguage;
    public final CheckBox cbWheelChair;
    private final ConstraintLayout rootView;
    public final HyperionButton seeAvailabilityButton;
    public final TextView tvAccessibilityOptions;

    private LayoutDinnerShowOptionsBinding(ConstraintLayout constraintLayout, CheckBox checkBox, CheckBox checkBox2, HyperionButton hyperionButton, TextView textView) {
        this.rootView = constraintLayout;
        this.cbSignLanguage = checkBox;
        this.cbWheelChair = checkBox2;
        this.seeAvailabilityButton = hyperionButton;
        this.tvAccessibilityOptions = textView;
    }

    public static LayoutDinnerShowOptionsBinding bind(View view) {
        HyperionButton hyperionButtonA;
        int i = R.id.cbSignLanguage;
        CheckBox checkBox = (CheckBox) b.a(view, i);
        if (checkBox != null) {
            i = R.id.cbWheelChair;
            CheckBox checkBox2 = (CheckBox) b.a(view, i);
            if (checkBox2 != null && (hyperionButtonA = b.a(view, (i = R.id.seeAvailabilityButton))) != null) {
                i = R.id.tv_accessibility_options;
                TextView textView = (TextView) b.a(view, i);
                if (textView != null) {
                    return new LayoutDinnerShowOptionsBinding((ConstraintLayout) view, checkBox, checkBox2, hyperionButtonA, textView);
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static LayoutDinnerShowOptionsBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static LayoutDinnerShowOptionsBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.layout_dinner_show_options, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public ConstraintLayout getRoot() {
        return this.rootView;
    }
}
