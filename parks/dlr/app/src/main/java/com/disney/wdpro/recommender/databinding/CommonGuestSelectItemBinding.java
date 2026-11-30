package com.disney.wdpro.recommender.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CheckBox;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.cardview.widget.CardView;
import com.disney.wdpro.recommender.R;
import z9.a;
import z9.b;

/* JADX INFO: loaded from: dlr-dex\classes23.dex */
public final class CommonGuestSelectItemBinding implements a {
    public final CardView guestCard;
    public final CheckBox guestCheckBox;
    public final ImageView guestIcon;
    public final TextView guestIconPeptasia;
    public final TextView guestName;
    public final LinearLayout guestText;
    private final FrameLayout rootView;
    public final TextView secondLine;
    public final TextView thirdLine;

    private CommonGuestSelectItemBinding(FrameLayout frameLayout, CardView cardView, CheckBox checkBox, ImageView imageView, TextView textView, TextView textView2, LinearLayout linearLayout, TextView textView3, TextView textView4) {
        this.rootView = frameLayout;
        this.guestCard = cardView;
        this.guestCheckBox = checkBox;
        this.guestIcon = imageView;
        this.guestIconPeptasia = textView;
        this.guestName = textView2;
        this.guestText = linearLayout;
        this.secondLine = textView3;
        this.thirdLine = textView4;
    }

    public static CommonGuestSelectItemBinding bind(View view) {
        int i = R.id.guest_card;
        CardView cardViewA = b.a(view, i);
        if (cardViewA != null) {
            i = R.id.guestCheckBox;
            CheckBox checkBox = (CheckBox) b.a(view, i);
            if (checkBox != null) {
                i = R.id.guestIcon;
                ImageView imageView = (ImageView) b.a(view, i);
                if (imageView != null) {
                    i = R.id.guestIconPeptasia;
                    TextView textView = (TextView) b.a(view, i);
                    if (textView != null) {
                        i = R.id.guestName;
                        TextView textView2 = (TextView) b.a(view, i);
                        if (textView2 != null) {
                            i = R.id.guestText;
                            LinearLayout linearLayout = (LinearLayout) b.a(view, i);
                            if (linearLayout != null) {
                                i = R.id.secondLine;
                                TextView textView3 = (TextView) b.a(view, i);
                                if (textView3 != null) {
                                    i = R.id.thirdLine;
                                    TextView textView4 = (TextView) b.a(view, i);
                                    if (textView4 != null) {
                                        return new CommonGuestSelectItemBinding((FrameLayout) view, cardViewA, checkBox, imageView, textView, textView2, linearLayout, textView3, textView4);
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

    public static CommonGuestSelectItemBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static CommonGuestSelectItemBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.common_guest_select_item, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public FrameLayout getRoot() {
        return this.rootView;
    }
}
