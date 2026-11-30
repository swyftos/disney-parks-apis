package com.disney.wdpro.photopasslib.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import com.disney.wdpro.photopasslib.R;
import com.disney.wdpro.support.views.GlueTextView;
import z9.a;
import z9.b;

/* JADX INFO: loaded from: dlr-dex\classes22.dex */
public final class PhotoPassIdAutoScanBinding implements a {
    public final AddingPhotoPassCardAutoViewBinding addingPhotoPassCardAutoView;
    private final ScrollView rootView;
    public final GlueTextView scanText;
    public final ImageView scannedSnapshot;
    public final GlueTextView scannerEnablePermissions;
    public final LinearLayout scannerFragmentContainer;
    public final GlueTextView scannerHintText;
    public final GlueTextView secondaryScanText;

    private PhotoPassIdAutoScanBinding(ScrollView scrollView, AddingPhotoPassCardAutoViewBinding addingPhotoPassCardAutoViewBinding, GlueTextView glueTextView, ImageView imageView, GlueTextView glueTextView2, LinearLayout linearLayout, GlueTextView glueTextView3, GlueTextView glueTextView4) {
        this.rootView = scrollView;
        this.addingPhotoPassCardAutoView = addingPhotoPassCardAutoViewBinding;
        this.scanText = glueTextView;
        this.scannedSnapshot = imageView;
        this.scannerEnablePermissions = glueTextView2;
        this.scannerFragmentContainer = linearLayout;
        this.scannerHintText = glueTextView3;
        this.secondaryScanText = glueTextView4;
    }

    public static PhotoPassIdAutoScanBinding bind(View view) {
        GlueTextView glueTextViewA;
        GlueTextView glueTextViewA2;
        GlueTextView glueTextViewA3;
        int i = R.id.adding_photo_pass_card_auto_view;
        View viewA = b.a(view, i);
        if (viewA != null) {
            AddingPhotoPassCardAutoViewBinding addingPhotoPassCardAutoViewBindingBind = AddingPhotoPassCardAutoViewBinding.bind(viewA);
            i = R.id.scanText;
            GlueTextView glueTextViewA4 = b.a(view, i);
            if (glueTextViewA4 != null) {
                i = R.id.scannedSnapshot;
                ImageView imageView = (ImageView) b.a(view, i);
                if (imageView != null && (glueTextViewA = b.a(view, (i = R.id.scannerEnablePermissions))) != null) {
                    i = R.id.scannerFragmentContainer;
                    LinearLayout linearLayout = (LinearLayout) b.a(view, i);
                    if (linearLayout != null && (glueTextViewA2 = b.a(view, (i = R.id.scannerHintText))) != null && (glueTextViewA3 = b.a(view, (i = R.id.secondaryScanText))) != null) {
                        return new PhotoPassIdAutoScanBinding((ScrollView) view, addingPhotoPassCardAutoViewBindingBind, glueTextViewA4, imageView, glueTextViewA, linearLayout, glueTextViewA2, glueTextViewA3);
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static PhotoPassIdAutoScanBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static PhotoPassIdAutoScanBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.photo_pass_id_auto_scan, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public ScrollView getRoot() {
        return this.rootView;
    }
}
