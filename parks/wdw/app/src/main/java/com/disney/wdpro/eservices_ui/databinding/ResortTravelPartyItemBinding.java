package com.disney.wdpro.eservices_ui.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.disney.wdpro.eservices_ui.R;
import com.disney.wdpro.support.widget.CircleImageView;
import z9.a;
import z9.b;

/* JADX INFO: loaded from: classes36.dex */
public final class ResortTravelPartyItemBinding implements a {
    private final ConstraintLayout rootView;
    public final CircleImageView travelPartyMemberAvatar;
    public final ConstraintLayout travelPartyMemberItem;
    public final AppCompatTextView travelPartyMemberName;
    public final ImageView travelPartyMemberPassAvatar;

    private ResortTravelPartyItemBinding(ConstraintLayout constraintLayout, CircleImageView circleImageView, ConstraintLayout constraintLayout2, AppCompatTextView appCompatTextView, ImageView imageView) {
        this.rootView = constraintLayout;
        this.travelPartyMemberAvatar = circleImageView;
        this.travelPartyMemberItem = constraintLayout2;
        this.travelPartyMemberName = appCompatTextView;
        this.travelPartyMemberPassAvatar = imageView;
    }

    public static ResortTravelPartyItemBinding bind(View view) {
        int i = R.id.travel_party_member_avatar;
        CircleImageView circleImageViewA = b.a(view, i);
        if (circleImageViewA != null) {
            ConstraintLayout constraintLayout = (ConstraintLayout) view;
            i = R.id.travel_party_member_name;
            AppCompatTextView appCompatTextViewA = b.a(view, i);
            if (appCompatTextViewA != null) {
                i = R.id.travel_party_member_pass_avatar;
                ImageView imageView = (ImageView) b.a(view, i);
                if (imageView != null) {
                    return new ResortTravelPartyItemBinding(constraintLayout, circleImageViewA, constraintLayout, appCompatTextViewA, imageView);
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static ResortTravelPartyItemBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static ResortTravelPartyItemBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.resort_travel_party_item, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public ConstraintLayout getRoot() {
        return this.rootView;
    }
}
