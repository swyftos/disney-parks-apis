package com.disney.id.android.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.Space;
import android.widget.TextView;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.disney.id.android.R$id;
import com.disney.id.android.R$layout;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
public final class OneidBrowserPromptBinding implements ViewBinding {
    public final LinearLayout buttonPanel;
    public final Button cancelButton;
    public final Button okButton;
    private final LinearLayout rootView;
    public final Space spacer;
    public final TextView target;

    private OneidBrowserPromptBinding(LinearLayout linearLayout, LinearLayout linearLayout2, Button button, Button button2, Space space, TextView textView) {
        this.rootView = linearLayout;
        this.buttonPanel = linearLayout2;
        this.cancelButton = button;
        this.okButton = button2;
        this.spacer = space;
        this.target = textView;
    }

    public LinearLayout getRoot() {
        return this.rootView;
    }

    public static OneidBrowserPromptBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R$layout.oneid_browser_prompt, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public static OneidBrowserPromptBinding bind(View view) {
        int i = R$id.buttonPanel;
        LinearLayout linearLayout = (LinearLayout) ViewBindings.findChildViewById(view, i);
        if (linearLayout != null) {
            i = R$id.cancel_button;
            Button button = (Button) ViewBindings.findChildViewById(view, i);
            if (button != null) {
                i = R$id.ok_button;
                Button button2 = (Button) ViewBindings.findChildViewById(view, i);
                if (button2 != null) {
                    i = R$id.spacer;
                    Space space = (Space) ViewBindings.findChildViewById(view, i);
                    if (space != null) {
                        i = R$id.target;
                        TextView textView = (TextView) ViewBindings.findChildViewById(view, i);
                        if (textView != null) {
                            return new OneidBrowserPromptBinding((LinearLayout) view, linearLayout, button, button2, space, textView);
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }
}
