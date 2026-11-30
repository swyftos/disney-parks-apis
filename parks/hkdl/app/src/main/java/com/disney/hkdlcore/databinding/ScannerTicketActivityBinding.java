package com.disney.hkdlcore.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.compose.ui.platform.ComposeView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.disney.hkdlcore.R;
import s9.a;
import s9.b;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
public final class ScannerTicketActivityBinding implements a {
    public final ConstraintLayout container;
    private final ConstraintLayout rootView;
    public final ComposeView scannerComposable;

    private ScannerTicketActivityBinding(ConstraintLayout constraintLayout, ConstraintLayout constraintLayout2, ComposeView composeView) {
        this.rootView = constraintLayout;
        this.container = constraintLayout2;
        this.scannerComposable = composeView;
    }

    public static ScannerTicketActivityBinding bind(View view) {
        ConstraintLayout constraintLayout = (ConstraintLayout) view;
        int i = R.id.scanner_composable;
        ComposeView composeViewA = b.a(view, i);
        if (composeViewA != null) {
            return new ScannerTicketActivityBinding(constraintLayout, constraintLayout, composeViewA);
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static ScannerTicketActivityBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static ScannerTicketActivityBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.scanner_ticket_activity, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public ConstraintLayout getRoot() {
        return this.rootView;
    }
}
