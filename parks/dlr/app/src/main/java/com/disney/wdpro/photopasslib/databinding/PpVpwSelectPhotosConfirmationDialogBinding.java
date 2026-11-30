package com.disney.wdpro.photopasslib.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import androidx.cardview.widget.CardView;
import com.airbnb.lottie.LottieAnimationView;
import com.disney.wdpro.photopasslib.R;
import com.disney.wdpro.support.views.GlueTextView;
import z9.a;
import z9.b;

/* JADX INFO: loaded from: dlr-dex\classes22.dex */
public final class PpVpwSelectPhotosConfirmationDialogBinding implements a {
    public final Button btnDismiss;
    public final Button btnSelectPhotos;
    public final LottieAnimationView lottieAnimationCastleAlert;
    private final CardView rootView;
    public final GlueTextView tvDescription;
    public final GlueTextView tvTitle;

    private PpVpwSelectPhotosConfirmationDialogBinding(CardView cardView, Button button, Button button2, LottieAnimationView lottieAnimationView, GlueTextView glueTextView, GlueTextView glueTextView2) {
        this.rootView = cardView;
        this.btnDismiss = button;
        this.btnSelectPhotos = button2;
        this.lottieAnimationCastleAlert = lottieAnimationView;
        this.tvDescription = glueTextView;
        this.tvTitle = glueTextView2;
    }

    public static PpVpwSelectPhotosConfirmationDialogBinding bind(View view) {
        LottieAnimationView lottieAnimationViewA;
        GlueTextView glueTextViewA;
        GlueTextView glueTextViewA2;
        int i = R.id.btn_dismiss;
        Button button = (Button) b.a(view, i);
        if (button != null) {
            i = R.id.btn_select_photos;
            Button button2 = (Button) b.a(view, i);
            if (button2 != null && (lottieAnimationViewA = b.a(view, (i = R.id.lottie_animation_castle_alert))) != null && (glueTextViewA = b.a(view, (i = R.id.tv_description))) != null && (glueTextViewA2 = b.a(view, (i = R.id.tv_title))) != null) {
                return new PpVpwSelectPhotosConfirmationDialogBinding((CardView) view, button, button2, lottieAnimationViewA, glueTextViewA, glueTextViewA2);
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static PpVpwSelectPhotosConfirmationDialogBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static PpVpwSelectPhotosConfirmationDialogBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.pp_vpw_select_photos_confirmation_dialog, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public CardView getRoot() {
        return this.rootView;
    }
}
