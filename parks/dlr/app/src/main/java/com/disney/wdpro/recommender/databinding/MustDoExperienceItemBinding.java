package com.disney.wdpro.recommender.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CheckBox;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.disney.wdpro.recommender.R;
import z9.a;
import z9.b;

/* JADX INFO: loaded from: dlr-dex\classes23.dex */
public final class MustDoExperienceItemBinding implements a {
    public final CheckBox experienceCheckBox;
    public final View experienceDivider;
    public final TextView experienceHeight;
    public final ImageView experienceImage;
    public final LinearLayout experienceInfo;
    public final TextView experienceName;
    public final LinearLayout experienceStatusContent;
    public final TextView experienceStatusIcon;
    public final TextView experienceStatusText;
    public final LinearLayout facetsContainer;
    private final LinearLayout rootView;

    private MustDoExperienceItemBinding(LinearLayout linearLayout, CheckBox checkBox, View view, TextView textView, ImageView imageView, LinearLayout linearLayout2, TextView textView2, LinearLayout linearLayout3, TextView textView3, TextView textView4, LinearLayout linearLayout4) {
        this.rootView = linearLayout;
        this.experienceCheckBox = checkBox;
        this.experienceDivider = view;
        this.experienceHeight = textView;
        this.experienceImage = imageView;
        this.experienceInfo = linearLayout2;
        this.experienceName = textView2;
        this.experienceStatusContent = linearLayout3;
        this.experienceStatusIcon = textView3;
        this.experienceStatusText = textView4;
        this.facetsContainer = linearLayout4;
    }

    public static MustDoExperienceItemBinding bind(View view) {
        View viewA;
        int i = R.id.experienceCheckBox;
        CheckBox checkBox = (CheckBox) b.a(view, i);
        if (checkBox != null && (viewA = b.a(view, (i = R.id.experienceDivider))) != null) {
            i = R.id.experience_height;
            TextView textView = (TextView) b.a(view, i);
            if (textView != null) {
                i = R.id.experienceImage;
                ImageView imageView = (ImageView) b.a(view, i);
                if (imageView != null) {
                    i = R.id.experienceInfo;
                    LinearLayout linearLayout = (LinearLayout) b.a(view, i);
                    if (linearLayout != null) {
                        i = R.id.experience_name;
                        TextView textView2 = (TextView) b.a(view, i);
                        if (textView2 != null) {
                            i = R.id.experience_status_content;
                            LinearLayout linearLayout2 = (LinearLayout) b.a(view, i);
                            if (linearLayout2 != null) {
                                i = R.id.experience_status_icon;
                                TextView textView3 = (TextView) b.a(view, i);
                                if (textView3 != null) {
                                    i = R.id.experience_status_text;
                                    TextView textView4 = (TextView) b.a(view, i);
                                    if (textView4 != null) {
                                        i = R.id.facets_container;
                                        LinearLayout linearLayout3 = (LinearLayout) b.a(view, i);
                                        if (linearLayout3 != null) {
                                            return new MustDoExperienceItemBinding((LinearLayout) view, checkBox, viewA, textView, imageView, linearLayout, textView2, linearLayout2, textView3, textView4, linearLayout3);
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

    public static MustDoExperienceItemBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static MustDoExperienceItemBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.must_do_experience_item, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public LinearLayout getRoot() {
        return this.rootView;
    }
}
