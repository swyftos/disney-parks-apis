package com.disney.wdpro.ticketsandpasses.linking.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.disney.wdpro.ticketsandpasses.linking.R;
import z9.a;
import z9.b;

/* JADX INFO: loaded from: dlr-dex\classes27.dex */
public final class IncludeDismissConfirmationPanelBinding implements a {
    public final RelativeLayout cancelButton;
    public final TextView cancelButtonImage;
    public final TextView cancelButtonText;
    public final RelativeLayout confirmButton;
    public final ImageView confirmButtonImage;
    public final TextView confirmButtonText;
    public final RelativeLayout confirmationButtonDrawer;
    public final LinearLayout dismissConfirmationButtons;
    public final TextView dismissConfirmationPanelText;
    private final RelativeLayout rootView;

    private IncludeDismissConfirmationPanelBinding(RelativeLayout relativeLayout, RelativeLayout relativeLayout2, TextView textView, TextView textView2, RelativeLayout relativeLayout3, ImageView imageView, TextView textView3, RelativeLayout relativeLayout4, LinearLayout linearLayout, TextView textView4) {
        this.rootView = relativeLayout;
        this.cancelButton = relativeLayout2;
        this.cancelButtonImage = textView;
        this.cancelButtonText = textView2;
        this.confirmButton = relativeLayout3;
        this.confirmButtonImage = imageView;
        this.confirmButtonText = textView3;
        this.confirmationButtonDrawer = relativeLayout4;
        this.dismissConfirmationButtons = linearLayout;
        this.dismissConfirmationPanelText = textView4;
    }

    public static IncludeDismissConfirmationPanelBinding bind(View view) {
        int i = R.id.cancel_button;
        RelativeLayout relativeLayout = (RelativeLayout) b.a(view, i);
        if (relativeLayout != null) {
            i = R.id.cancel_button_image;
            TextView textView = (TextView) b.a(view, i);
            if (textView != null) {
                i = R.id.cancel_button_text;
                TextView textView2 = (TextView) b.a(view, i);
                if (textView2 != null) {
                    i = R.id.confirm_button;
                    RelativeLayout relativeLayout2 = (RelativeLayout) b.a(view, i);
                    if (relativeLayout2 != null) {
                        i = R.id.confirm_button_image;
                        ImageView imageView = (ImageView) b.a(view, i);
                        if (imageView != null) {
                            i = R.id.confirm_button_text;
                            TextView textView3 = (TextView) b.a(view, i);
                            if (textView3 != null) {
                                RelativeLayout relativeLayout3 = (RelativeLayout) view;
                                i = R.id.dismiss_confirmation_buttons;
                                LinearLayout linearLayout = (LinearLayout) b.a(view, i);
                                if (linearLayout != null) {
                                    i = R.id.dismiss_confirmation_panel_text;
                                    TextView textView4 = (TextView) b.a(view, i);
                                    if (textView4 != null) {
                                        return new IncludeDismissConfirmationPanelBinding(relativeLayout3, relativeLayout, textView, textView2, relativeLayout2, imageView, textView3, relativeLayout3, linearLayout, textView4);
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

    public static IncludeDismissConfirmationPanelBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static IncludeDismissConfirmationPanelBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.include_dismiss_confirmation_panel, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public RelativeLayout getRoot() {
        return this.rootView;
    }
}
