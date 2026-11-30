package com.disney.commerce.hkdlcommercelib.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.disney.commerce.hkdlcommercelib.R;
import s9.a;
import s9.b;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
public final class CommerceMessageBarBinding implements a {
    public final ImageView imgMessageBar;
    private final LinearLayout rootView;
    public final TextView tvAbstract;
    public final TextView tvFull;
    public final TextView tvShowMore;

    private CommerceMessageBarBinding(LinearLayout linearLayout, ImageView imageView, TextView textView, TextView textView2, TextView textView3) {
        this.rootView = linearLayout;
        this.imgMessageBar = imageView;
        this.tvAbstract = textView;
        this.tvFull = textView2;
        this.tvShowMore = textView3;
    }

    public static CommerceMessageBarBinding bind(View view) {
        int i = R.id.imgMessageBar;
        ImageView imageView = (ImageView) b.a(view, i);
        if (imageView != null) {
            i = R.id.tvAbstract;
            TextView textView = (TextView) b.a(view, i);
            if (textView != null) {
                i = R.id.tvFull;
                TextView textView2 = (TextView) b.a(view, i);
                if (textView2 != null) {
                    i = R.id.tvShowMore;
                    TextView textView3 = (TextView) b.a(view, i);
                    if (textView3 != null) {
                        return new CommerceMessageBarBinding((LinearLayout) view, imageView, textView, textView2, textView3);
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static CommerceMessageBarBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static CommerceMessageBarBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.commerce_message_bar, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public LinearLayout getRoot() {
        return this.rootView;
    }
}
