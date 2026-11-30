package com.disney.wdpro.park.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.disney.wdpro.park.R;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
public final class FragmentAboutBinding implements ViewBinding {
    public final TextView aboutHotline;
    public final LinearLayout aboutLegalElements;
    public final ImageView aboutLogo;
    public final TextView aboutPolicy;
    public final Button btnEmailUs;
    public final View catapultHeaderView;
    public final View dashboardLicenseView;
    public final LinearLayout disneylandVersionLayout;
    private final RelativeLayout rootView;
    public final TextView txtCopyright;
    public final TextView txtDisneyland;
    public final TextView txtLoveHearing;
    public final TextView txtVersionBuildInfo;

    private FragmentAboutBinding(RelativeLayout relativeLayout, TextView textView, LinearLayout linearLayout, ImageView imageView, TextView textView2, Button button, View view, View view2, LinearLayout linearLayout2, TextView textView3, TextView textView4, TextView textView5, TextView textView6) {
        this.rootView = relativeLayout;
        this.aboutHotline = textView;
        this.aboutLegalElements = linearLayout;
        this.aboutLogo = imageView;
        this.aboutPolicy = textView2;
        this.btnEmailUs = button;
        this.catapultHeaderView = view;
        this.dashboardLicenseView = view2;
        this.disneylandVersionLayout = linearLayout2;
        this.txtCopyright = textView3;
        this.txtDisneyland = textView4;
        this.txtLoveHearing = textView5;
        this.txtVersionBuildInfo = textView6;
    }

    public static FragmentAboutBinding bind(View view) {
        View viewFindChildViewById;
        View viewFindChildViewById2;
        int i = R.id.about_hotline;
        TextView textView = (TextView) ViewBindings.findChildViewById(view, i);
        if (textView != null) {
            i = R.id.about_legal_elements;
            LinearLayout linearLayout = (LinearLayout) ViewBindings.findChildViewById(view, i);
            if (linearLayout != null) {
                i = R.id.about_logo;
                ImageView imageView = (ImageView) ViewBindings.findChildViewById(view, i);
                if (imageView != null) {
                    i = R.id.about_policy;
                    TextView textView2 = (TextView) ViewBindings.findChildViewById(view, i);
                    if (textView2 != null) {
                        i = R.id.btn_email_us;
                        Button button = (Button) ViewBindings.findChildViewById(view, i);
                        if (button != null && (viewFindChildViewById = ViewBindings.findChildViewById(view, (i = R.id.catapult_header_view))) != null && (viewFindChildViewById2 = ViewBindings.findChildViewById(view, (i = R.id.dashboard_license_view))) != null) {
                            i = R.id.disneyland_version_layout;
                            LinearLayout linearLayout2 = (LinearLayout) ViewBindings.findChildViewById(view, i);
                            if (linearLayout2 != null) {
                                i = R.id.txt_copyright;
                                TextView textView3 = (TextView) ViewBindings.findChildViewById(view, i);
                                if (textView3 != null) {
                                    i = R.id.txt_disneyland;
                                    TextView textView4 = (TextView) ViewBindings.findChildViewById(view, i);
                                    if (textView4 != null) {
                                        i = R.id.txt_love_hearing;
                                        TextView textView5 = (TextView) ViewBindings.findChildViewById(view, i);
                                        if (textView5 != null) {
                                            i = R.id.txt_version_build_info;
                                            TextView textView6 = (TextView) ViewBindings.findChildViewById(view, i);
                                            if (textView6 != null) {
                                                return new FragmentAboutBinding((RelativeLayout) view, textView, linearLayout, imageView, textView2, button, viewFindChildViewById, viewFindChildViewById2, linearLayout2, textView3, textView4, textView5, textView6);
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

    public static FragmentAboutBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static FragmentAboutBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.fragment_about, viewGroup, false);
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
