package com.disney.wdpro.photopasslib.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import com.disney.wdpro.photopasslib.R;
import com.disney.wdpro.support.radial_spinner.VistaRadialLoader;
import com.disney.wdpro.support.views.GlueTextView;
import z9.a;
import z9.b;

/* JADX INFO: loaded from: dlr-dex\classes22.dex */
public final class AddingPhotoPassCardAutoViewBinding implements a {
    public final LinearLayout addPhotoCardScanMessageContainer;
    public final VistaRadialLoader photoCardScanLoader;
    public final GlueTextView photoCardScanMessageTextView;
    private final LinearLayout rootView;

    private AddingPhotoPassCardAutoViewBinding(LinearLayout linearLayout, LinearLayout linearLayout2, VistaRadialLoader vistaRadialLoader, GlueTextView glueTextView) {
        this.rootView = linearLayout;
        this.addPhotoCardScanMessageContainer = linearLayout2;
        this.photoCardScanLoader = vistaRadialLoader;
        this.photoCardScanMessageTextView = glueTextView;
    }

    public static AddingPhotoPassCardAutoViewBinding bind(View view) {
        GlueTextView glueTextViewA;
        LinearLayout linearLayout = (LinearLayout) view;
        int i = R.id.photoCardScanLoader;
        VistaRadialLoader vistaRadialLoaderA = b.a(view, i);
        if (vistaRadialLoaderA == null || (glueTextViewA = b.a(view, (i = R.id.photoCardScanMessageTextView))) == null) {
            throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
        }
        return new AddingPhotoPassCardAutoViewBinding(linearLayout, linearLayout, vistaRadialLoaderA, glueTextViewA);
    }

    public static AddingPhotoPassCardAutoViewBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static AddingPhotoPassCardAutoViewBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.adding_photo_pass_card_auto_view, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public LinearLayout getRoot() {
        return this.rootView;
    }
}
