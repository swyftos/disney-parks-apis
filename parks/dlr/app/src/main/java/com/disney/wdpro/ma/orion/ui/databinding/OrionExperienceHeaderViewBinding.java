package com.disney.wdpro.ma.orion.ui.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.cardview.widget.CardView;
import com.disney.wdpro.ma.orion.ui.R;
import z9.a;
import z9.b;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
public final class OrionExperienceHeaderViewBinding implements a {
    public final TextView closedStatusTextView;
    public final CardView iconWarning;
    public final ImageView ivMainImage;
    private final View rootView;
    public final TextView tvExperienceName;
    public final TextView tvSecondaryHeader;

    private OrionExperienceHeaderViewBinding(View view, TextView textView, CardView cardView, ImageView imageView, TextView textView2, TextView textView3) {
        this.rootView = view;
        this.closedStatusTextView = textView;
        this.iconWarning = cardView;
        this.ivMainImage = imageView;
        this.tvExperienceName = textView2;
        this.tvSecondaryHeader = textView3;
    }

    public static OrionExperienceHeaderViewBinding bind(View view) {
        CardView cardViewA;
        int i = R.id.closedStatusTextView;
        TextView textView = (TextView) b.a(view, i);
        if (textView != null && (cardViewA = b.a(view, (i = R.id.iconWarning))) != null) {
            i = R.id.ivMainImage;
            ImageView imageView = (ImageView) b.a(view, i);
            if (imageView != null) {
                i = R.id.tvExperienceName;
                TextView textView2 = (TextView) b.a(view, i);
                if (textView2 != null) {
                    i = R.id.tvSecondaryHeader;
                    TextView textView3 = (TextView) b.a(view, i);
                    if (textView3 != null) {
                        return new OrionExperienceHeaderViewBinding(view, textView, cardViewA, imageView, textView2, textView3);
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static OrionExperienceHeaderViewBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        if (viewGroup == null) {
            throw new NullPointerException("parent");
        }
        layoutInflater.inflate(R.layout.orion_experience_header_view, viewGroup);
        return bind(viewGroup);
    }

    public View getRoot() {
        return this.rootView;
    }
}
