package com.disney.wdpro.eservices_ui.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.disney.wdpro.eservices_ui.R;
import z9.a;
import z9.b;

/* JADX INFO: loaded from: classes36.dex */
public final class DirectToRoomNextStepBinding implements a {
    public final TextView imgNextStep;
    public final Button nextStepButton;
    private final ConstraintLayout rootView;
    public final TextView txtNextStepDescription;
    public final TextView txtNextStepTitle;

    private DirectToRoomNextStepBinding(ConstraintLayout constraintLayout, TextView textView, Button button, TextView textView2, TextView textView3) {
        this.rootView = constraintLayout;
        this.imgNextStep = textView;
        this.nextStepButton = button;
        this.txtNextStepDescription = textView2;
        this.txtNextStepTitle = textView3;
    }

    public static DirectToRoomNextStepBinding bind(View view) {
        int i = R.id.img_next_step;
        TextView textView = (TextView) b.a(view, i);
        if (textView != null) {
            i = R.id.next_step_button;
            Button button = (Button) b.a(view, i);
            if (button != null) {
                i = R.id.txt_next_step_description;
                TextView textView2 = (TextView) b.a(view, i);
                if (textView2 != null) {
                    i = R.id.txt_next_step_title;
                    TextView textView3 = (TextView) b.a(view, i);
                    if (textView3 != null) {
                        return new DirectToRoomNextStepBinding((ConstraintLayout) view, textView, button, textView2, textView3);
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static DirectToRoomNextStepBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static DirectToRoomNextStepBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.direct_to_room_next_step, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public ConstraintLayout getRoot() {
        return this.rootView;
    }
}
