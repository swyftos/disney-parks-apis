package com.disney.wdpro.mstemplate.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.disney.wdpro.mstemplate.R;
import com.disney.wdpro.mstemplate.view.MultiThumbnailSequenceView2;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
public final class TailorViewBinding implements ViewBinding {
    private final ConstraintLayout rootView;
    public final View tailorViewCover;
    public final View tailorViewScroller;
    public final MultiThumbnailSequenceView2 tailorViewSequence;

    private TailorViewBinding(ConstraintLayout constraintLayout, View view, View view2, MultiThumbnailSequenceView2 multiThumbnailSequenceView2) {
        this.rootView = constraintLayout;
        this.tailorViewCover = view;
        this.tailorViewScroller = view2;
        this.tailorViewSequence = multiThumbnailSequenceView2;
    }

    public static TailorViewBinding bind(View view) {
        View viewFindChildViewById;
        int i = R.id.tailor_view_cover;
        View viewFindChildViewById2 = ViewBindings.findChildViewById(view, i);
        if (viewFindChildViewById2 != null && (viewFindChildViewById = ViewBindings.findChildViewById(view, (i = R.id.tailor_view_scroller))) != null) {
            i = R.id.tailor_view_sequence;
            MultiThumbnailSequenceView2 multiThumbnailSequenceView2 = (MultiThumbnailSequenceView2) ViewBindings.findChildViewById(view, i);
            if (multiThumbnailSequenceView2 != null) {
                return new TailorViewBinding((ConstraintLayout) view, viewFindChildViewById2, viewFindChildViewById, multiThumbnailSequenceView2);
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static TailorViewBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static TailorViewBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.tailor_view, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    @Override // androidx.viewbinding.ViewBinding
    public ConstraintLayout getRoot() {
        return this.rootView;
    }
}
