package com.disney.hkdluilib.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.disney.hkdluilib.R;
import s9.a;
import s9.b;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
public final class ViewNoticeBarBinding implements a {
    public final ConstraintLayout container;
    public final TextView description;
    public final ImageView icon;
    public final ConstraintLayout iconContainer;
    private final ConstraintLayout rootView;
    public final TextView show;
    public final TextView title;

    private ViewNoticeBarBinding(ConstraintLayout constraintLayout, ConstraintLayout constraintLayout2, TextView textView, ImageView imageView, ConstraintLayout constraintLayout3, TextView textView2, TextView textView3) {
        this.rootView = constraintLayout;
        this.container = constraintLayout2;
        this.description = textView;
        this.icon = imageView;
        this.iconContainer = constraintLayout3;
        this.show = textView2;
        this.title = textView3;
    }

    public static ViewNoticeBarBinding bind(View view) {
        ConstraintLayout constraintLayoutA;
        ConstraintLayout constraintLayout = (ConstraintLayout) view;
        int i = R.id.description;
        TextView textView = (TextView) b.a(view, i);
        if (textView != null) {
            i = R.id.icon;
            ImageView imageView = (ImageView) b.a(view, i);
            if (imageView != null && (constraintLayoutA = b.a(view, (i = R.id.iconContainer))) != null) {
                i = R.id.show;
                TextView textView2 = (TextView) b.a(view, i);
                if (textView2 != null) {
                    i = R.id.title;
                    TextView textView3 = (TextView) b.a(view, i);
                    if (textView3 != null) {
                        return new ViewNoticeBarBinding(constraintLayout, constraintLayout, textView, imageView, constraintLayoutA, textView2, textView3);
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static ViewNoticeBarBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static ViewNoticeBarBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.view_notice_bar, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public ConstraintLayout getRoot() {
        return this.rootView;
    }
}
