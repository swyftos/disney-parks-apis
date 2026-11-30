package com.disney.wdpro.eservices_ui.folio.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.disney.wdpro.eservices_ui.folio.R;
import com.disney.wdpro.support.views.GlueTextView;
import z9.a;
import z9.b;

/* JADX INFO: loaded from: classes37.dex */
public final class FolioEmptyBinding implements a {
    public final GlueTextView emptyFolio;
    private final ConstraintLayout rootView;
    public final View view;

    private FolioEmptyBinding(ConstraintLayout constraintLayout, GlueTextView glueTextView, View view) {
        this.rootView = constraintLayout;
        this.emptyFolio = glueTextView;
        this.view = view;
    }

    public static FolioEmptyBinding bind(View view) {
        View viewA;
        int i = R.id.empty_folio;
        GlueTextView glueTextViewA = b.a(view, i);
        if (glueTextViewA == null || (viewA = b.a(view, (i = R.id.view))) == null) {
            throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
        }
        return new FolioEmptyBinding((ConstraintLayout) view, glueTextViewA, viewA);
    }

    public static FolioEmptyBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static FolioEmptyBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.folio_empty, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public ConstraintLayout getRoot() {
        return this.rootView;
    }
}
