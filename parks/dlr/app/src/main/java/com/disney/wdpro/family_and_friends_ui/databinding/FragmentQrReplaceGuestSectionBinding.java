package com.disney.wdpro.family_and_friends_ui.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import com.disney.wdpro.family_and_friends_ui.R;
import com.disney.wdpro.family_and_friends_ui.ui.view.GlueTextView;
import z9.a;
import z9.b;

/* JADX INFO: loaded from: dlr-dex\classes35.dex */
public final class FragmentQrReplaceGuestSectionBinding implements a {
    public final RelativeLayout containerAvatarAndDescription;
    public final LinearLayout friendDataContainer;
    public final ImageView imageAvatar;
    public final GlueTextView replaceGuestHeader;
    private final RelativeLayout rootView;
    public final GlueTextView textviewAge;
    public final GlueTextView textviewDescription;
    public final GlueTextView textviewFullname;

    private FragmentQrReplaceGuestSectionBinding(RelativeLayout relativeLayout, RelativeLayout relativeLayout2, LinearLayout linearLayout, ImageView imageView, GlueTextView glueTextView, GlueTextView glueTextView2, GlueTextView glueTextView3, GlueTextView glueTextView4) {
        this.rootView = relativeLayout;
        this.containerAvatarAndDescription = relativeLayout2;
        this.friendDataContainer = linearLayout;
        this.imageAvatar = imageView;
        this.replaceGuestHeader = glueTextView;
        this.textviewAge = glueTextView2;
        this.textviewDescription = glueTextView3;
        this.textviewFullname = glueTextView4;
    }

    public static FragmentQrReplaceGuestSectionBinding bind(View view) {
        int i = R.id.container_avatar_and_description;
        RelativeLayout relativeLayout = (RelativeLayout) b.a(view, i);
        if (relativeLayout != null) {
            i = R.id.friend_data_container;
            LinearLayout linearLayout = (LinearLayout) b.a(view, i);
            if (linearLayout != null) {
                i = R.id.image_avatar;
                ImageView imageView = (ImageView) b.a(view, i);
                if (imageView != null) {
                    i = R.id.replace_guest_header;
                    GlueTextView glueTextView = (GlueTextView) b.a(view, i);
                    if (glueTextView != null) {
                        i = R.id.textview_age;
                        GlueTextView glueTextView2 = (GlueTextView) b.a(view, i);
                        if (glueTextView2 != null) {
                            i = R.id.textview_description;
                            GlueTextView glueTextView3 = (GlueTextView) b.a(view, i);
                            if (glueTextView3 != null) {
                                i = R.id.textview_fullname;
                                GlueTextView glueTextView4 = (GlueTextView) b.a(view, i);
                                if (glueTextView4 != null) {
                                    return new FragmentQrReplaceGuestSectionBinding((RelativeLayout) view, relativeLayout, linearLayout, imageView, glueTextView, glueTextView2, glueTextView3, glueTextView4);
                                }
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static FragmentQrReplaceGuestSectionBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static FragmentQrReplaceGuestSectionBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.fragment_qr_replace_guest_section, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public RelativeLayout getRoot() {
        return this.rootView;
    }
}
