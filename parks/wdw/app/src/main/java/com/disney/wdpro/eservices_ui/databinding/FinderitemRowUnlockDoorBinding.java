package com.disney.wdpro.eservices_ui.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.disney.wdpro.eservices_ui.R;
import z9.a;
import z9.b;

/* JADX INFO: loaded from: classes36.dex */
public final class FinderitemRowUnlockDoorBinding implements a {
    public final Button eservicesUnlockDoorButton;
    public final ConstraintLayout finderDetailOlciActiveView;
    private final ConstraintLayout rootView;

    private FinderitemRowUnlockDoorBinding(ConstraintLayout constraintLayout, Button button, ConstraintLayout constraintLayout2) {
        this.rootView = constraintLayout;
        this.eservicesUnlockDoorButton = button;
        this.finderDetailOlciActiveView = constraintLayout2;
    }

    public static FinderitemRowUnlockDoorBinding bind(View view) {
        int i = R.id.eservices_unlock_door_button;
        Button button = (Button) b.a(view, i);
        if (button == null) {
            throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
        }
        ConstraintLayout constraintLayout = (ConstraintLayout) view;
        return new FinderitemRowUnlockDoorBinding(constraintLayout, button, constraintLayout);
    }

    public static FinderitemRowUnlockDoorBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static FinderitemRowUnlockDoorBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.finderitem_row_unlock_door, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public ConstraintLayout getRoot() {
        return this.rootView;
    }
}
