package com.disney.wdpro.guestphotolib.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.disney.wdpro.guestphotolib.R;
import com.disney.wdpro.support.input.FloatLabelTextField;
import com.disney.wdpro.support.views.AvenirTextView;
import com.disney.wdpro.support.views.EllipsizeContactTextView;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
public final class GuestPhotoViewPhotoMemberBinding implements ViewBinding {
    public final AvenirTextView descriptionWithoutPhoto;
    private final RelativeLayout rootView;
    public final AvenirTextView viewPhotoEntitlementName;
    public final LinearLayout viewPhotoLayout;
    public final TextView viewPhotoMemberAvatar;
    public final EllipsizeContactTextView viewPhotoMemberName;
    public final FloatLabelTextField viewPhotoMemberNickName;

    private GuestPhotoViewPhotoMemberBinding(RelativeLayout relativeLayout, AvenirTextView avenirTextView, AvenirTextView avenirTextView2, LinearLayout linearLayout, TextView textView, EllipsizeContactTextView ellipsizeContactTextView, FloatLabelTextField floatLabelTextField) {
        this.rootView = relativeLayout;
        this.descriptionWithoutPhoto = avenirTextView;
        this.viewPhotoEntitlementName = avenirTextView2;
        this.viewPhotoLayout = linearLayout;
        this.viewPhotoMemberAvatar = textView;
        this.viewPhotoMemberName = ellipsizeContactTextView;
        this.viewPhotoMemberNickName = floatLabelTextField;
    }

    public static GuestPhotoViewPhotoMemberBinding bind(View view) {
        int i = R.id.descriptionWithoutPhoto;
        AvenirTextView avenirTextView = (AvenirTextView) ViewBindings.findChildViewById(view, i);
        if (avenirTextView != null) {
            i = R.id.view_photo_entitlement_name;
            AvenirTextView avenirTextView2 = (AvenirTextView) ViewBindings.findChildViewById(view, i);
            if (avenirTextView2 != null) {
                i = R.id.view_photo_layout;
                LinearLayout linearLayout = (LinearLayout) ViewBindings.findChildViewById(view, i);
                if (linearLayout != null) {
                    i = R.id.view_photo_member_avatar;
                    TextView textView = (TextView) ViewBindings.findChildViewById(view, i);
                    if (textView != null) {
                        i = R.id.view_photo_member_name;
                        EllipsizeContactTextView ellipsizeContactTextView = (EllipsizeContactTextView) ViewBindings.findChildViewById(view, i);
                        if (ellipsizeContactTextView != null) {
                            i = R.id.view_photo_member_nick_name;
                            FloatLabelTextField floatLabelTextField = (FloatLabelTextField) ViewBindings.findChildViewById(view, i);
                            if (floatLabelTextField != null) {
                                return new GuestPhotoViewPhotoMemberBinding((RelativeLayout) view, avenirTextView, avenirTextView2, linearLayout, textView, ellipsizeContactTextView, floatLabelTextField);
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static GuestPhotoViewPhotoMemberBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static GuestPhotoViewPhotoMemberBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.guest_photo_view_photo_member, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    @Override // androidx.viewbinding.ViewBinding
    public RelativeLayout getRoot() {
        return this.rootView;
    }
}
