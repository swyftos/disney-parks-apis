package com.disney.wdpro.virtualqueue.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.disney.wdpro.virtualqueue.R;
import s9.a;
import s9.b;

/* JADX INFO: loaded from: hkdl-dex\classes9.dex */
public final class VqSelectQueueParkItemBinding implements a {
    public final ConstraintLayout parkButton;
    public final TextView parkIcon;
    public final ImageView parkImageActive;
    public final ImageView parkImageInactive;
    public final TextView parkName;
    public final View parkUnderline;
    private final ConstraintLayout rootView;

    private VqSelectQueueParkItemBinding(ConstraintLayout constraintLayout, ConstraintLayout constraintLayout2, TextView textView, ImageView imageView, ImageView imageView2, TextView textView2, View view) {
        this.rootView = constraintLayout;
        this.parkButton = constraintLayout2;
        this.parkIcon = textView;
        this.parkImageActive = imageView;
        this.parkImageInactive = imageView2;
        this.parkName = textView2;
        this.parkUnderline = view;
    }

    public static VqSelectQueueParkItemBinding bind(View view) {
        View viewA;
        ConstraintLayout constraintLayout = (ConstraintLayout) view;
        int i = R.id.parkIcon;
        TextView textView = (TextView) b.a(view, i);
        if (textView != null) {
            i = R.id.parkImageActive;
            ImageView imageView = (ImageView) b.a(view, i);
            if (imageView != null) {
                i = R.id.parkImageInactive;
                ImageView imageView2 = (ImageView) b.a(view, i);
                if (imageView2 != null) {
                    i = R.id.parkName;
                    TextView textView2 = (TextView) b.a(view, i);
                    if (textView2 != null && (viewA = b.a(view, (i = R.id.parkUnderline))) != null) {
                        return new VqSelectQueueParkItemBinding(constraintLayout, constraintLayout, textView, imageView, imageView2, textView2, viewA);
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static VqSelectQueueParkItemBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static VqSelectQueueParkItemBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.vq_select_queue_park_item, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public ConstraintLayout getRoot() {
        return this.rootView;
    }
}
