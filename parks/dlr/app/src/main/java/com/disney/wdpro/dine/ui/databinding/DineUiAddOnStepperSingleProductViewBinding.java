package com.disney.wdpro.dine.ui.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.TextSwitcher;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.Group;
import com.disney.wdpro.dine.ui.R;
import z9.a;
import z9.b;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
public final class DineUiAddOnStepperSingleProductViewBinding implements a {
    public final TextView addOnSelectionDescription;
    public final Group addOnSelectionMaxQuantityGroup;
    public final TextView addOnSelectionMaxQuantityMessage;
    public final TextView addOnSelectionMaxQuantitySymbol;
    public final Button addOnSelectionMinusButton;
    public final TextSwitcher addOnSelectionNumber;
    public final Button addOnSelectionPlusButton;
    private final ConstraintLayout rootView;

    private DineUiAddOnStepperSingleProductViewBinding(ConstraintLayout constraintLayout, TextView textView, Group group, TextView textView2, TextView textView3, Button button, TextSwitcher textSwitcher, Button button2) {
        this.rootView = constraintLayout;
        this.addOnSelectionDescription = textView;
        this.addOnSelectionMaxQuantityGroup = group;
        this.addOnSelectionMaxQuantityMessage = textView2;
        this.addOnSelectionMaxQuantitySymbol = textView3;
        this.addOnSelectionMinusButton = button;
        this.addOnSelectionNumber = textSwitcher;
        this.addOnSelectionPlusButton = button2;
    }

    public static DineUiAddOnStepperSingleProductViewBinding bind(View view) {
        Group groupA;
        int i = R.id.addOnSelectionDescription;
        TextView textView = (TextView) b.a(view, i);
        if (textView != null && (groupA = b.a(view, (i = R.id.addOnSelectionMaxQuantityGroup))) != null) {
            i = R.id.addOnSelectionMaxQuantityMessage;
            TextView textView2 = (TextView) b.a(view, i);
            if (textView2 != null) {
                i = R.id.addOnSelectionMaxQuantitySymbol;
                TextView textView3 = (TextView) b.a(view, i);
                if (textView3 != null) {
                    i = R.id.addOnSelectionMinusButton;
                    Button button = (Button) b.a(view, i);
                    if (button != null) {
                        i = R.id.addOnSelectionNumber;
                        TextSwitcher textSwitcher = (TextSwitcher) b.a(view, i);
                        if (textSwitcher != null) {
                            i = R.id.addOnSelectionPlusButton;
                            Button button2 = (Button) b.a(view, i);
                            if (button2 != null) {
                                return new DineUiAddOnStepperSingleProductViewBinding((ConstraintLayout) view, textView, groupA, textView2, textView3, button, textSwitcher, button2);
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static DineUiAddOnStepperSingleProductViewBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static DineUiAddOnStepperSingleProductViewBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.dine_ui_add_on_stepper_single_product_view, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public ConstraintLayout getRoot() {
        return this.rootView;
    }
}
