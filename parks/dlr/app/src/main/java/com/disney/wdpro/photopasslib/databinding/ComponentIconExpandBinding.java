package com.disney.wdpro.photopasslib.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.disney.wdpro.photopasslib.R;
import z9.a;
import z9.b;

/* JADX INFO: loaded from: dlr-dex\classes22.dex */
public final class ComponentIconExpandBinding implements a {
    public final ConstraintLayout expandComponentContainer;
    public final ConstraintLayout expandComponentContent;
    public final ImageView expandComponentIcon;
    public final TextView expandComponentText;
    private final ConstraintLayout rootView;

    private ComponentIconExpandBinding(ConstraintLayout constraintLayout, ConstraintLayout constraintLayout2, ConstraintLayout constraintLayout3, ImageView imageView, TextView textView) {
        this.rootView = constraintLayout;
        this.expandComponentContainer = constraintLayout2;
        this.expandComponentContent = constraintLayout3;
        this.expandComponentIcon = imageView;
        this.expandComponentText = textView;
    }

    public static ComponentIconExpandBinding bind(View view) {
        ConstraintLayout constraintLayout = (ConstraintLayout) view;
        int i = R.id.expand_component_content;
        ConstraintLayout constraintLayoutA = b.a(view, i);
        if (constraintLayoutA != null) {
            i = R.id.expand_component_icon;
            ImageView imageView = (ImageView) b.a(view, i);
            if (imageView != null) {
                i = R.id.expand_component_text;
                TextView textView = (TextView) b.a(view, i);
                if (textView != null) {
                    return new ComponentIconExpandBinding(constraintLayout, constraintLayout, constraintLayoutA, imageView, textView);
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static ComponentIconExpandBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static ComponentIconExpandBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.component_icon_expand, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public ConstraintLayout getRoot() {
        return this.rootView;
    }
}
