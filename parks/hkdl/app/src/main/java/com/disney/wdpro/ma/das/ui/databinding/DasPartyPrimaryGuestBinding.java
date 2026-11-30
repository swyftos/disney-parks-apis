package com.disney.wdpro.ma.das.ui.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.disney.wdpro.ma.das.ui.R;
import com.disney.wdpro.ma.support.choose_party.view.MAPartyMember;
import com.disney.wdpro.ma.support.hyperion.checkbox.MACheckBox;
import s9.a;
import s9.b;

/* JADX INFO: loaded from: hkdl-dex\classes16.dex */
public final class DasPartyPrimaryGuestBinding implements a {
    public final MACheckBox dasCheckbox;
    public final MAPartyMember dasPartyMember;
    public final ConstraintLayout dasPrimaryGuestContainer;
    public final TextView dasTitleText;
    private final ConstraintLayout rootView;

    private DasPartyPrimaryGuestBinding(ConstraintLayout constraintLayout, MACheckBox mACheckBox, MAPartyMember mAPartyMember, ConstraintLayout constraintLayout2, TextView textView) {
        this.rootView = constraintLayout;
        this.dasCheckbox = mACheckBox;
        this.dasPartyMember = mAPartyMember;
        this.dasPrimaryGuestContainer = constraintLayout2;
        this.dasTitleText = textView;
    }

    public static DasPartyPrimaryGuestBinding bind(View view) {
        MAPartyMember mAPartyMemberA;
        int i = R.id.dasCheckbox;
        MACheckBox mACheckBoxA = b.a(view, i);
        if (mACheckBoxA != null && (mAPartyMemberA = b.a(view, (i = R.id.dasPartyMember))) != null) {
            ConstraintLayout constraintLayout = (ConstraintLayout) view;
            i = R.id.dasTitleText;
            TextView textView = (TextView) b.a(view, i);
            if (textView != null) {
                return new DasPartyPrimaryGuestBinding(constraintLayout, mACheckBoxA, mAPartyMemberA, constraintLayout, textView);
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static DasPartyPrimaryGuestBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static DasPartyPrimaryGuestBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.das_party_primary_guest, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public ConstraintLayout getRoot() {
        return this.rootView;
    }
}
