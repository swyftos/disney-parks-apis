package com.disney.wdpro.family_and_friends_ui.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import androidx.core.widget.NestedScrollView;
import com.disney.wdpro.family_and_friends_ui.R;
import com.disney.wdpro.family_and_friends_ui.ui.view.ExpandableGlueTextViewIcons;
import com.disney.wdpro.family_and_friends_ui.ui.view.GlueTextHyperionButton;
import z9.a;
import z9.b;

/* JADX INFO: loaded from: dlr-dex\classes35.dex */
public final class FragmentQrGuestConfirmationBinding implements a {
    public final LinearLayout btnContainer;
    public final GlueTextHyperionButton btnGoBack;
    public final GlueTextHyperionButton btnLinkAccount;
    public final FragmentQrReplaceGuestSectionBinding qrReplaceGuestSection;
    public final ScannedGuestSectionBinding qrScannedGuestSection;
    private final RelativeLayout rootView;
    public final NestedScrollView scrollView;
    public final View separator1;
    public final View separator2;
    public final ExpandableGlueTextViewIcons sharedInformation;

    private FragmentQrGuestConfirmationBinding(RelativeLayout relativeLayout, LinearLayout linearLayout, GlueTextHyperionButton glueTextHyperionButton, GlueTextHyperionButton glueTextHyperionButton2, FragmentQrReplaceGuestSectionBinding fragmentQrReplaceGuestSectionBinding, ScannedGuestSectionBinding scannedGuestSectionBinding, NestedScrollView nestedScrollView, View view, View view2, ExpandableGlueTextViewIcons expandableGlueTextViewIcons) {
        this.rootView = relativeLayout;
        this.btnContainer = linearLayout;
        this.btnGoBack = glueTextHyperionButton;
        this.btnLinkAccount = glueTextHyperionButton2;
        this.qrReplaceGuestSection = fragmentQrReplaceGuestSectionBinding;
        this.qrScannedGuestSection = scannedGuestSectionBinding;
        this.scrollView = nestedScrollView;
        this.separator1 = view;
        this.separator2 = view2;
        this.sharedInformation = expandableGlueTextViewIcons;
    }

    public static FragmentQrGuestConfirmationBinding bind(View view) {
        View viewA;
        View viewA2;
        View viewA3;
        int i = R.id.btn_container;
        LinearLayout linearLayout = (LinearLayout) b.a(view, i);
        if (linearLayout != null) {
            i = R.id.btn_go_back;
            GlueTextHyperionButton glueTextHyperionButton = (GlueTextHyperionButton) b.a(view, i);
            if (glueTextHyperionButton != null) {
                i = R.id.btn_link_account;
                GlueTextHyperionButton glueTextHyperionButton2 = (GlueTextHyperionButton) b.a(view, i);
                if (glueTextHyperionButton2 != null && (viewA = b.a(view, (i = R.id.qr_replace_guest_section))) != null) {
                    FragmentQrReplaceGuestSectionBinding fragmentQrReplaceGuestSectionBindingBind = FragmentQrReplaceGuestSectionBinding.bind(viewA);
                    i = R.id.qr_scanned_guest_section;
                    View viewA4 = b.a(view, i);
                    if (viewA4 != null) {
                        ScannedGuestSectionBinding scannedGuestSectionBindingBind = ScannedGuestSectionBinding.bind(viewA4);
                        i = R.id.scroll_view;
                        NestedScrollView nestedScrollViewA = b.a(view, i);
                        if (nestedScrollViewA != null && (viewA2 = b.a(view, (i = R.id.separator1))) != null && (viewA3 = b.a(view, (i = R.id.separator2))) != null) {
                            i = R.id.shared_information;
                            ExpandableGlueTextViewIcons expandableGlueTextViewIcons = (ExpandableGlueTextViewIcons) b.a(view, i);
                            if (expandableGlueTextViewIcons != null) {
                                return new FragmentQrGuestConfirmationBinding((RelativeLayout) view, linearLayout, glueTextHyperionButton, glueTextHyperionButton2, fragmentQrReplaceGuestSectionBindingBind, scannedGuestSectionBindingBind, nestedScrollViewA, viewA2, viewA3, expandableGlueTextViewIcons);
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static FragmentQrGuestConfirmationBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static FragmentQrGuestConfirmationBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.fragment_qr_guest_confirmation, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public RelativeLayout getRoot() {
        return this.rootView;
    }
}
