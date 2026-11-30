package com.disney.wdpro.ma.ui.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.Group;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.disney.wdpro.ma.support.hyperion.button.MAHyperionButton;
import com.disney.wdpro.ma.ui.R$id;
import com.disney.wdpro.ma.ui.R$layout;
import com.disney.wdpro.ma.ui.views.party.MAPartyMembersHorizontalListView;
import com.disney.wdpro.ma.view_commons.views.MAWarningView;

/* JADX INFO: loaded from: classes4.dex */
public final class MaYourPartyViewBinding implements ViewBinding {
    public final MAHyperionButton changePartyButton;
    public final TextView eligiblePartyHeaderTextView;
    public final MAPartyMembersHorizontalListView eligiblePartyListView;
    public final MAWarningView eligiblePartyWarningView;
    public final LinearLayout eligiblePartyWarningViewContainer;
    public final View horizontalSeparatorView;
    public final Group ineligiblePartyGroup;
    public final TextView ineligiblePartyHeaderTextView;
    public final MAPartyMembersHorizontalListView ineligiblePartyListView;
    public final MAWarningView ineligiblePartyWarningView;
    public final LinearLayout ineligiblePartyWarningViewContainer;
    private final ConstraintLayout rootView;

    private MaYourPartyViewBinding(ConstraintLayout constraintLayout, MAHyperionButton mAHyperionButton, TextView textView, MAPartyMembersHorizontalListView mAPartyMembersHorizontalListView, MAWarningView mAWarningView, LinearLayout linearLayout, View view, Group group, TextView textView2, MAPartyMembersHorizontalListView mAPartyMembersHorizontalListView2, MAWarningView mAWarningView2, LinearLayout linearLayout2) {
        this.rootView = constraintLayout;
        this.changePartyButton = mAHyperionButton;
        this.eligiblePartyHeaderTextView = textView;
        this.eligiblePartyListView = mAPartyMembersHorizontalListView;
        this.eligiblePartyWarningView = mAWarningView;
        this.eligiblePartyWarningViewContainer = linearLayout;
        this.horizontalSeparatorView = view;
        this.ineligiblePartyGroup = group;
        this.ineligiblePartyHeaderTextView = textView2;
        this.ineligiblePartyListView = mAPartyMembersHorizontalListView2;
        this.ineligiblePartyWarningView = mAWarningView2;
        this.ineligiblePartyWarningViewContainer = linearLayout2;
    }

    public static MaYourPartyViewBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R$layout.ma_your_party_view, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public static MaYourPartyViewBinding bind(View view) {
        View viewFindChildViewById;
        int i = R$id.changePartyButton;
        MAHyperionButton mAHyperionButton = (MAHyperionButton) ViewBindings.findChildViewById(view, i);
        if (mAHyperionButton != null) {
            i = R$id.eligiblePartyHeaderTextView;
            TextView textView = (TextView) ViewBindings.findChildViewById(view, i);
            if (textView != null) {
                i = R$id.eligiblePartyListView;
                MAPartyMembersHorizontalListView mAPartyMembersHorizontalListView = (MAPartyMembersHorizontalListView) ViewBindings.findChildViewById(view, i);
                if (mAPartyMembersHorizontalListView != null) {
                    i = R$id.eligiblePartyWarningView;
                    MAWarningView mAWarningView = (MAWarningView) ViewBindings.findChildViewById(view, i);
                    if (mAWarningView != null) {
                        i = R$id.eligiblePartyWarningViewContainer;
                        LinearLayout linearLayout = (LinearLayout) ViewBindings.findChildViewById(view, i);
                        if (linearLayout != null && (viewFindChildViewById = ViewBindings.findChildViewById(view, (i = R$id.horizontalSeparatorView))) != null) {
                            i = R$id.ineligiblePartyGroup;
                            Group group = (Group) ViewBindings.findChildViewById(view, i);
                            if (group != null) {
                                i = R$id.ineligiblePartyHeaderTextView;
                                TextView textView2 = (TextView) ViewBindings.findChildViewById(view, i);
                                if (textView2 != null) {
                                    i = R$id.ineligiblePartyListView;
                                    MAPartyMembersHorizontalListView mAPartyMembersHorizontalListView2 = (MAPartyMembersHorizontalListView) ViewBindings.findChildViewById(view, i);
                                    if (mAPartyMembersHorizontalListView2 != null) {
                                        i = R$id.ineligiblePartyWarningView;
                                        MAWarningView mAWarningView2 = (MAWarningView) ViewBindings.findChildViewById(view, i);
                                        if (mAWarningView2 != null) {
                                            i = R$id.ineligiblePartyWarningViewContainer;
                                            LinearLayout linearLayout2 = (LinearLayout) ViewBindings.findChildViewById(view, i);
                                            if (linearLayout2 != null) {
                                                return new MaYourPartyViewBinding((ConstraintLayout) view, mAHyperionButton, textView, mAPartyMembersHorizontalListView, mAWarningView, linearLayout, viewFindChildViewById, group, textView2, mAPartyMembersHorizontalListView2, mAWarningView2, linearLayout2);
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }
}
