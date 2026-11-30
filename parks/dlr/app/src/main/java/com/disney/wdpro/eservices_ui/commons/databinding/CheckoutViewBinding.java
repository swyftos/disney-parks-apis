package com.disney.wdpro.eservices_ui.commons.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.LinearLayout;
import androidx.appcompat.widget.AppCompatTextView;
import com.disney.wdpro.eservices_ui.commons.R;
import com.disney.wdpro.support.radial_spinner.VistaRadialLoader;
import z9.a;
import z9.b;

/* JADX INFO: loaded from: dlr-dex\classes34.dex */
public final class CheckoutViewBinding implements a {
    public final Button checkOutBtnStart;
    public final Button checkOutConfirmationBtnNo;
    public final Button checkOutConfirmationBtnYes;
    public final LinearLayout checkOutConfirmationButtons;
    public final View checkOutConfirmationDivider;
    public final LinearLayout checkOutConfirmationGroup;
    public final AppCompatTextView checkOutConfirmationSubtitle;
    public final AppCompatTextView checkOutConfirmationTitle;
    public final AppCompatTextView checkOutDescription;
    public final AppCompatTextView checkOutErrorDescription;
    public final VistaRadialLoader checkOutLoader;
    public final LinearLayout checkOutRetryGroup;
    public final AppCompatTextView checkOutRetryIcon;
    public final AppCompatTextView checkOutRetryText;
    public final AppCompatTextView checkOutTitle;
    public final LinearLayout checkOutTitleGroup;
    public final AppCompatTextView checkOutTitleIcon;
    private final View rootView;

    private CheckoutViewBinding(View view, Button button, Button button2, Button button3, LinearLayout linearLayout, View view2, LinearLayout linearLayout2, AppCompatTextView appCompatTextView, AppCompatTextView appCompatTextView2, AppCompatTextView appCompatTextView3, AppCompatTextView appCompatTextView4, VistaRadialLoader vistaRadialLoader, LinearLayout linearLayout3, AppCompatTextView appCompatTextView5, AppCompatTextView appCompatTextView6, AppCompatTextView appCompatTextView7, LinearLayout linearLayout4, AppCompatTextView appCompatTextView8) {
        this.rootView = view;
        this.checkOutBtnStart = button;
        this.checkOutConfirmationBtnNo = button2;
        this.checkOutConfirmationBtnYes = button3;
        this.checkOutConfirmationButtons = linearLayout;
        this.checkOutConfirmationDivider = view2;
        this.checkOutConfirmationGroup = linearLayout2;
        this.checkOutConfirmationSubtitle = appCompatTextView;
        this.checkOutConfirmationTitle = appCompatTextView2;
        this.checkOutDescription = appCompatTextView3;
        this.checkOutErrorDescription = appCompatTextView4;
        this.checkOutLoader = vistaRadialLoader;
        this.checkOutRetryGroup = linearLayout3;
        this.checkOutRetryIcon = appCompatTextView5;
        this.checkOutRetryText = appCompatTextView6;
        this.checkOutTitle = appCompatTextView7;
        this.checkOutTitleGroup = linearLayout4;
        this.checkOutTitleIcon = appCompatTextView8;
    }

    public static CheckoutViewBinding bind(View view) {
        View viewA;
        AppCompatTextView appCompatTextViewA;
        AppCompatTextView appCompatTextViewA2;
        AppCompatTextView appCompatTextViewA3;
        AppCompatTextView appCompatTextViewA4;
        VistaRadialLoader vistaRadialLoaderA;
        AppCompatTextView appCompatTextViewA5;
        AppCompatTextView appCompatTextViewA6;
        AppCompatTextView appCompatTextViewA7;
        AppCompatTextView appCompatTextViewA8;
        int i = R.id.check_out_btn_start;
        Button button = (Button) b.a(view, i);
        if (button != null) {
            i = R.id.check_out_confirmation_btn_no;
            Button button2 = (Button) b.a(view, i);
            if (button2 != null) {
                i = R.id.check_out_confirmation_btn_yes;
                Button button3 = (Button) b.a(view, i);
                if (button3 != null) {
                    i = R.id.check_out_confirmation_buttons;
                    LinearLayout linearLayout = (LinearLayout) b.a(view, i);
                    if (linearLayout != null && (viewA = b.a(view, (i = R.id.check_out_confirmation_divider))) != null) {
                        i = R.id.check_out_confirmation_group;
                        LinearLayout linearLayout2 = (LinearLayout) b.a(view, i);
                        if (linearLayout2 != null && (appCompatTextViewA = b.a(view, (i = R.id.check_out_confirmation_subtitle))) != null && (appCompatTextViewA2 = b.a(view, (i = R.id.check_out_confirmation_title))) != null && (appCompatTextViewA3 = b.a(view, (i = R.id.check_out_description))) != null && (appCompatTextViewA4 = b.a(view, (i = R.id.check_out_error_description))) != null && (vistaRadialLoaderA = b.a(view, (i = R.id.check_out_loader))) != null) {
                            i = R.id.check_out_retry_group;
                            LinearLayout linearLayout3 = (LinearLayout) b.a(view, i);
                            if (linearLayout3 != null && (appCompatTextViewA5 = b.a(view, (i = R.id.check_out_retry_icon))) != null && (appCompatTextViewA6 = b.a(view, (i = R.id.check_out_retry_text))) != null && (appCompatTextViewA7 = b.a(view, (i = R.id.check_out_title))) != null) {
                                i = R.id.check_out_title_group;
                                LinearLayout linearLayout4 = (LinearLayout) b.a(view, i);
                                if (linearLayout4 != null && (appCompatTextViewA8 = b.a(view, (i = R.id.check_out_title_icon))) != null) {
                                    return new CheckoutViewBinding(view, button, button2, button3, linearLayout, viewA, linearLayout2, appCompatTextViewA, appCompatTextViewA2, appCompatTextViewA3, appCompatTextViewA4, vistaRadialLoaderA, linearLayout3, appCompatTextViewA5, appCompatTextViewA6, appCompatTextViewA7, linearLayout4, appCompatTextViewA8);
                                }
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static CheckoutViewBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        if (viewGroup == null) {
            throw new NullPointerException("parent");
        }
        layoutInflater.inflate(R.layout.checkout_view, viewGroup);
        return bind(viewGroup);
    }

    public View getRoot() {
        return this.rootView;
    }
}
