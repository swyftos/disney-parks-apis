package com.disney.wdpro.support.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.RelativeLayout;
import android.widget.TextSwitcher;
import android.widget.TextView;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.disney.wdpro.support.R;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes4.dex */
public final class StepperNumberPickerBinding implements ViewBinding {
    public final TextSwitcher contentTextView;
    public final TextView displayText;
    public final Button minusButton;
    public final Button plusButton;
    private final RelativeLayout rootView;

    private StepperNumberPickerBinding(RelativeLayout relativeLayout, TextSwitcher textSwitcher, TextView textView, Button button, Button button2) {
        this.rootView = relativeLayout;
        this.contentTextView = textSwitcher;
        this.displayText = textView;
        this.minusButton = button;
        this.plusButton = button2;
    }

    public static StepperNumberPickerBinding bind(View view) {
        int i = R.id.content_text_view;
        TextSwitcher textSwitcher = (TextSwitcher) ViewBindings.findChildViewById(view, i);
        if (textSwitcher != null) {
            i = R.id.display_text;
            TextView textView = (TextView) ViewBindings.findChildViewById(view, i);
            if (textView != null) {
                i = R.id.minus_button;
                Button button = (Button) ViewBindings.findChildViewById(view, i);
                if (button != null) {
                    i = R.id.plus_button;
                    Button button2 = (Button) ViewBindings.findChildViewById(view, i);
                    if (button2 != null) {
                        return new StepperNumberPickerBinding((RelativeLayout) view, textSwitcher, textView, button, button2);
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static StepperNumberPickerBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static StepperNumberPickerBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.stepper_number_picker, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    @Override // androidx.viewbinding.ViewBinding
    public RelativeLayout getRoot() {
        return this.rootView;
    }
}
