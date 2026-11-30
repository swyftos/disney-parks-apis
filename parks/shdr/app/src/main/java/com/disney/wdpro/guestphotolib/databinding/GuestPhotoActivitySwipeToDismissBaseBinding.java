package com.disney.wdpro.guestphotolib.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.disney.wdpro.guestphotolib.R;
import com.disney.wdpro.support.views.DisneySlidingUpPanelLayout;
import com.disney.wdpro.support.widget.SnowballHeader;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
public final class GuestPhotoActivitySwipeToDismissBaseBinding implements ViewBinding {
    public final LinearLayout confirmPanel;
    public final TextView confirmPanelNo;
    public final TextView confirmPanelTitle;
    public final TextView confirmPanelYes;
    public final FrameLayout fragmentContainer;
    public final FrameLayout imgPulldownButton;
    public final LinearLayout panelContainer;
    public final View panelGoBackTouch;
    public final ImageView pullDownImage;
    private final DisneySlidingUpPanelLayout rootView;
    public final DisneySlidingUpPanelLayout slidingLayout;
    public final SnowballHeader snowballHeader;
    public final LinearLayout snowballHeaderContainer;

    private GuestPhotoActivitySwipeToDismissBaseBinding(DisneySlidingUpPanelLayout disneySlidingUpPanelLayout, LinearLayout linearLayout, TextView textView, TextView textView2, TextView textView3, FrameLayout frameLayout, FrameLayout frameLayout2, LinearLayout linearLayout2, View view, ImageView imageView, DisneySlidingUpPanelLayout disneySlidingUpPanelLayout2, SnowballHeader snowballHeader, LinearLayout linearLayout3) {
        this.rootView = disneySlidingUpPanelLayout;
        this.confirmPanel = linearLayout;
        this.confirmPanelNo = textView;
        this.confirmPanelTitle = textView2;
        this.confirmPanelYes = textView3;
        this.fragmentContainer = frameLayout;
        this.imgPulldownButton = frameLayout2;
        this.panelContainer = linearLayout2;
        this.panelGoBackTouch = view;
        this.pullDownImage = imageView;
        this.slidingLayout = disneySlidingUpPanelLayout2;
        this.snowballHeader = snowballHeader;
        this.snowballHeaderContainer = linearLayout3;
    }

    public static GuestPhotoActivitySwipeToDismissBaseBinding bind(View view) {
        View viewFindChildViewById;
        int i = R.id.confirm_panel;
        LinearLayout linearLayout = (LinearLayout) ViewBindings.findChildViewById(view, i);
        if (linearLayout != null) {
            i = R.id.confirm_panel_no;
            TextView textView = (TextView) ViewBindings.findChildViewById(view, i);
            if (textView != null) {
                i = R.id.confirm_panel_title;
                TextView textView2 = (TextView) ViewBindings.findChildViewById(view, i);
                if (textView2 != null) {
                    i = R.id.confirm_panel_yes;
                    TextView textView3 = (TextView) ViewBindings.findChildViewById(view, i);
                    if (textView3 != null) {
                        i = R.id.fragment_container;
                        FrameLayout frameLayout = (FrameLayout) ViewBindings.findChildViewById(view, i);
                        if (frameLayout != null) {
                            i = R.id.img_pulldown_button;
                            FrameLayout frameLayout2 = (FrameLayout) ViewBindings.findChildViewById(view, i);
                            if (frameLayout2 != null) {
                                i = R.id.panel_container;
                                LinearLayout linearLayout2 = (LinearLayout) ViewBindings.findChildViewById(view, i);
                                if (linearLayout2 != null && (viewFindChildViewById = ViewBindings.findChildViewById(view, (i = R.id.panel_go_back_touch))) != null) {
                                    i = R.id.pull_down_image;
                                    ImageView imageView = (ImageView) ViewBindings.findChildViewById(view, i);
                                    if (imageView != null) {
                                        DisneySlidingUpPanelLayout disneySlidingUpPanelLayout = (DisneySlidingUpPanelLayout) view;
                                        i = R.id.snowball_header;
                                        SnowballHeader snowballHeader = (SnowballHeader) ViewBindings.findChildViewById(view, i);
                                        if (snowballHeader != null) {
                                            i = R.id.snowball_header_container;
                                            LinearLayout linearLayout3 = (LinearLayout) ViewBindings.findChildViewById(view, i);
                                            if (linearLayout3 != null) {
                                                return new GuestPhotoActivitySwipeToDismissBaseBinding(disneySlidingUpPanelLayout, linearLayout, textView, textView2, textView3, frameLayout, frameLayout2, linearLayout2, viewFindChildViewById, imageView, disneySlidingUpPanelLayout, snowballHeader, linearLayout3);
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

    public static GuestPhotoActivitySwipeToDismissBaseBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static GuestPhotoActivitySwipeToDismissBaseBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.guest_photo_activity_swipe_to_dismiss_base, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    @Override // androidx.viewbinding.ViewBinding
    public DisneySlidingUpPanelLayout getRoot() {
        return this.rootView;
    }
}
