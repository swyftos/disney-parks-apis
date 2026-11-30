package com.disney.wdpro.photopasslib.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.disney.wdpro.photopasslib.R;
import com.disney.wdpro.support.views.GlueTextView;
import z9.a;
import z9.b;

/* JADX INFO: loaded from: dlr-dex\classes22.dex */
public final class ActivateMultipleMmListItemBinding implements a {
    public final GlueTextView activationCaption;
    public final View activationLineBreak;
    public final FrameLayout activationMultipleMmEntitlementItemContent;
    public final GlueTextView activationSubtitle;
    public final GlueTextView activationTitle;
    private final FrameLayout rootView;

    private ActivateMultipleMmListItemBinding(FrameLayout frameLayout, GlueTextView glueTextView, View view, FrameLayout frameLayout2, GlueTextView glueTextView2, GlueTextView glueTextView3) {
        this.rootView = frameLayout;
        this.activationCaption = glueTextView;
        this.activationLineBreak = view;
        this.activationMultipleMmEntitlementItemContent = frameLayout2;
        this.activationSubtitle = glueTextView2;
        this.activationTitle = glueTextView3;
    }

    public static ActivateMultipleMmListItemBinding bind(View view) {
        View viewA;
        GlueTextView glueTextViewA;
        int i = R.id.activation_caption;
        GlueTextView glueTextViewA2 = b.a(view, i);
        if (glueTextViewA2 != null && (viewA = b.a(view, (i = R.id.activation_line_break))) != null) {
            FrameLayout frameLayout = (FrameLayout) view;
            i = R.id.activation_subtitle;
            GlueTextView glueTextViewA3 = b.a(view, i);
            if (glueTextViewA3 != null && (glueTextViewA = b.a(view, (i = R.id.activation_title))) != null) {
                return new ActivateMultipleMmListItemBinding(frameLayout, glueTextViewA2, viewA, frameLayout, glueTextViewA3, glueTextViewA);
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static ActivateMultipleMmListItemBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static ActivateMultipleMmListItemBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.activate_multiple_mm_list_item, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public FrameLayout getRoot() {
        return this.rootView;
    }
}
