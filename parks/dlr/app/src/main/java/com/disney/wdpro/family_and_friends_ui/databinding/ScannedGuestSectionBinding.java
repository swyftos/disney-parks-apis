package com.disney.wdpro.family_and_friends_ui.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import com.disney.wdpro.family_and_friends_ui.R;
import com.disney.wdpro.family_and_friends_ui.ui.view.GlueTextView;
import z9.a;
import z9.b;

/* JADX INFO: loaded from: dlr-dex\classes35.dex */
public final class ScannedGuestSectionBinding implements a {
    public final RelativeLayout avatarContainer;
    private final RelativeLayout rootView;
    public final GlueTextView scannedGuestHeader;
    public final ImageView scannedGuestImage;
    public final GlueTextView scannedGuestName;
    public final RelativeLayout scannedGuestSection;
    public final GlueTextView textviewDescription;

    private ScannedGuestSectionBinding(RelativeLayout relativeLayout, RelativeLayout relativeLayout2, GlueTextView glueTextView, ImageView imageView, GlueTextView glueTextView2, RelativeLayout relativeLayout3, GlueTextView glueTextView3) {
        this.rootView = relativeLayout;
        this.avatarContainer = relativeLayout2;
        this.scannedGuestHeader = glueTextView;
        this.scannedGuestImage = imageView;
        this.scannedGuestName = glueTextView2;
        this.scannedGuestSection = relativeLayout3;
        this.textviewDescription = glueTextView3;
    }

    public static ScannedGuestSectionBinding bind(View view) {
        int i = R.id.avatar_container;
        RelativeLayout relativeLayout = (RelativeLayout) b.a(view, i);
        if (relativeLayout != null) {
            i = R.id.scanned_guest_header;
            GlueTextView glueTextView = (GlueTextView) b.a(view, i);
            if (glueTextView != null) {
                i = R.id.scanned_guest_image;
                ImageView imageView = (ImageView) b.a(view, i);
                if (imageView != null) {
                    i = R.id.scanned_guest_name;
                    GlueTextView glueTextView2 = (GlueTextView) b.a(view, i);
                    if (glueTextView2 != null) {
                        RelativeLayout relativeLayout2 = (RelativeLayout) view;
                        i = R.id.textview_description;
                        GlueTextView glueTextView3 = (GlueTextView) b.a(view, i);
                        if (glueTextView3 != null) {
                            return new ScannedGuestSectionBinding(relativeLayout2, relativeLayout, glueTextView, imageView, glueTextView2, relativeLayout2, glueTextView3);
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static ScannedGuestSectionBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static ScannedGuestSectionBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.scanned_guest_section, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public RelativeLayout getRoot() {
        return this.rootView;
    }
}
