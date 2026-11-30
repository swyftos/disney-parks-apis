package com.disney.wdpro.photopasslib.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import com.disney.wdpro.photopasslib.R;
import com.disney.wdpro.support.radial_spinner.VistaRadialLoader;
import com.disney.wdpro.support.views.GlueTextView;
import z9.a;
import z9.b;

/* JADX INFO: loaded from: dlr-dex\classes22.dex */
public final class AddingPhotoPassCardManualViewBinding implements a {
    public final RelativeLayout addPhotoCardManualMessageContainer;
    public final VistaRadialLoader photoCardManualLoader;
    public final GlueTextView photoCardManualMessageTextView;
    private final RelativeLayout rootView;

    private AddingPhotoPassCardManualViewBinding(RelativeLayout relativeLayout, RelativeLayout relativeLayout2, VistaRadialLoader vistaRadialLoader, GlueTextView glueTextView) {
        this.rootView = relativeLayout;
        this.addPhotoCardManualMessageContainer = relativeLayout2;
        this.photoCardManualLoader = vistaRadialLoader;
        this.photoCardManualMessageTextView = glueTextView;
    }

    public static AddingPhotoPassCardManualViewBinding bind(View view) {
        GlueTextView glueTextViewA;
        RelativeLayout relativeLayout = (RelativeLayout) view;
        int i = R.id.photoCardManualLoader;
        VistaRadialLoader vistaRadialLoaderA = b.a(view, i);
        if (vistaRadialLoaderA == null || (glueTextViewA = b.a(view, (i = R.id.photoCardManualMessageTextView))) == null) {
            throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
        }
        return new AddingPhotoPassCardManualViewBinding(relativeLayout, relativeLayout, vistaRadialLoaderA, glueTextViewA);
    }

    public static AddingPhotoPassCardManualViewBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static AddingPhotoPassCardManualViewBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.adding_photo_pass_card_manual_view, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public RelativeLayout getRoot() {
        return this.rootView;
    }
}
