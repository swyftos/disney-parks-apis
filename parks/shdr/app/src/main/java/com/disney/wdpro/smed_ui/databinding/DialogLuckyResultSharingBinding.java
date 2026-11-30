package com.disney.wdpro.smed_ui.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.core.widget.NestedScrollView;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.disney.wdpro.smed_ui.R;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes4.dex */
public final class DialogLuckyResultSharingBinding implements ViewBinding {
    public final LinearLayout downloadLinearLayout;
    public final LinearLayout friendsLinearLayout;
    private final NestedScrollView rootView;
    public final ImageView sharingCloseImage;
    public final LinearLayout sharingIconsLinearLayout;
    public final ImageView sharingPictureImage;
    public final TextView sharingTitleText;
    public final View verticalLine;
    public final LinearLayout weChatLinearLayout;

    private DialogLuckyResultSharingBinding(NestedScrollView nestedScrollView, LinearLayout linearLayout, LinearLayout linearLayout2, ImageView imageView, LinearLayout linearLayout3, ImageView imageView2, TextView textView, View view, LinearLayout linearLayout4) {
        this.rootView = nestedScrollView;
        this.downloadLinearLayout = linearLayout;
        this.friendsLinearLayout = linearLayout2;
        this.sharingCloseImage = imageView;
        this.sharingIconsLinearLayout = linearLayout3;
        this.sharingPictureImage = imageView2;
        this.sharingTitleText = textView;
        this.verticalLine = view;
        this.weChatLinearLayout = linearLayout4;
    }

    public static DialogLuckyResultSharingBinding bind(View view) {
        View viewFindChildViewById;
        int i = R.id.downloadLinearLayout;
        LinearLayout linearLayout = (LinearLayout) ViewBindings.findChildViewById(view, i);
        if (linearLayout != null) {
            i = R.id.friendsLinearLayout;
            LinearLayout linearLayout2 = (LinearLayout) ViewBindings.findChildViewById(view, i);
            if (linearLayout2 != null) {
                i = R.id.sharingCloseImage;
                ImageView imageView = (ImageView) ViewBindings.findChildViewById(view, i);
                if (imageView != null) {
                    i = R.id.sharingIconsLinearLayout;
                    LinearLayout linearLayout3 = (LinearLayout) ViewBindings.findChildViewById(view, i);
                    if (linearLayout3 != null) {
                        i = R.id.sharingPictureImage;
                        ImageView imageView2 = (ImageView) ViewBindings.findChildViewById(view, i);
                        if (imageView2 != null) {
                            i = R.id.sharingTitleText;
                            TextView textView = (TextView) ViewBindings.findChildViewById(view, i);
                            if (textView != null && (viewFindChildViewById = ViewBindings.findChildViewById(view, (i = R.id.verticalLine))) != null) {
                                i = R.id.weChatLinearLayout;
                                LinearLayout linearLayout4 = (LinearLayout) ViewBindings.findChildViewById(view, i);
                                if (linearLayout4 != null) {
                                    return new DialogLuckyResultSharingBinding((NestedScrollView) view, linearLayout, linearLayout2, imageView, linearLayout3, imageView2, textView, viewFindChildViewById, linearLayout4);
                                }
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static DialogLuckyResultSharingBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static DialogLuckyResultSharingBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.dialog_lucky_result_sharing, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    @Override // androidx.viewbinding.ViewBinding
    public NestedScrollView getRoot() {
        return this.rootView;
    }
}
