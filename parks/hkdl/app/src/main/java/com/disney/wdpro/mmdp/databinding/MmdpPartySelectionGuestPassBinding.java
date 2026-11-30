package com.disney.wdpro.mmdp.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.cardview.widget.CardView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.disney.wdpro.mmdp.R;
import s9.a;
import s9.b;

/* JADX INFO: loaded from: hkdl-dex\classes8.dex */
public final class MmdpPartySelectionGuestPassBinding implements a {
    public final TextView changeThemeBtn;
    public final FrameLayout changeThemeContainer;
    public final ConstraintLayout guestActionsContainer;
    public final CardView mmdpGuestPassLayout;
    public final TextView passGuestName;
    public final ImageView passImage;
    private final CardView rootView;

    private MmdpPartySelectionGuestPassBinding(CardView cardView, TextView textView, FrameLayout frameLayout, ConstraintLayout constraintLayout, CardView cardView2, TextView textView2, ImageView imageView) {
        this.rootView = cardView;
        this.changeThemeBtn = textView;
        this.changeThemeContainer = frameLayout;
        this.guestActionsContainer = constraintLayout;
        this.mmdpGuestPassLayout = cardView2;
        this.passGuestName = textView2;
        this.passImage = imageView;
    }

    public static MmdpPartySelectionGuestPassBinding bind(View view) {
        ConstraintLayout constraintLayoutA;
        int i = R.id.changeThemeBtn;
        TextView textView = (TextView) b.a(view, i);
        if (textView != null) {
            i = R.id.changeThemeContainer;
            FrameLayout frameLayout = (FrameLayout) b.a(view, i);
            if (frameLayout != null && (constraintLayoutA = b.a(view, (i = R.id.guestActionsContainer))) != null) {
                CardView cardView = (CardView) view;
                i = R.id.passGuestName;
                TextView textView2 = (TextView) b.a(view, i);
                if (textView2 != null) {
                    i = R.id.passImage;
                    ImageView imageView = (ImageView) b.a(view, i);
                    if (imageView != null) {
                        return new MmdpPartySelectionGuestPassBinding(cardView, textView, frameLayout, constraintLayoutA, cardView, textView2, imageView);
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static MmdpPartySelectionGuestPassBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static MmdpPartySelectionGuestPassBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.mmdp_party_selection_guest_pass, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public CardView getRoot() {
        return this.rootView;
    }
}
