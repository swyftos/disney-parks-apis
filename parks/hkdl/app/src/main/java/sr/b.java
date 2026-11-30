package sr;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.LinearLayout;
import androidx.appcompat.widget.AppCompatTextView;
import com.disney.wdpro.support.radial_spinner.VistaRadialLoader;
import kr.d;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
public final class b implements s9.a {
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

    private b(View view, Button button, Button button2, Button button3, LinearLayout linearLayout, View view2, LinearLayout linearLayout2, AppCompatTextView appCompatTextView, AppCompatTextView appCompatTextView2, AppCompatTextView appCompatTextView3, AppCompatTextView appCompatTextView4, VistaRadialLoader vistaRadialLoader, LinearLayout linearLayout3, AppCompatTextView appCompatTextView5, AppCompatTextView appCompatTextView6, AppCompatTextView appCompatTextView7, LinearLayout linearLayout4, AppCompatTextView appCompatTextView8) {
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

    public static b a(View view) {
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
        int i = kr.b.check_out_btn_start;
        Button button = (Button) s9.b.a(view, i);
        if (button != null) {
            i = kr.b.check_out_confirmation_btn_no;
            Button button2 = (Button) s9.b.a(view, i);
            if (button2 != null) {
                i = kr.b.check_out_confirmation_btn_yes;
                Button button3 = (Button) s9.b.a(view, i);
                if (button3 != null) {
                    i = kr.b.check_out_confirmation_buttons;
                    LinearLayout linearLayout = (LinearLayout) s9.b.a(view, i);
                    if (linearLayout != null && (viewA = s9.b.a(view, (i = kr.b.check_out_confirmation_divider))) != null) {
                        i = kr.b.check_out_confirmation_group;
                        LinearLayout linearLayout2 = (LinearLayout) s9.b.a(view, i);
                        if (linearLayout2 != null && (appCompatTextViewA = s9.b.a(view, (i = kr.b.check_out_confirmation_subtitle))) != null && (appCompatTextViewA2 = s9.b.a(view, (i = kr.b.check_out_confirmation_title))) != null && (appCompatTextViewA3 = s9.b.a(view, (i = kr.b.check_out_description))) != null && (appCompatTextViewA4 = s9.b.a(view, (i = kr.b.check_out_error_description))) != null && (vistaRadialLoaderA = s9.b.a(view, (i = kr.b.check_out_loader))) != null) {
                            i = kr.b.check_out_retry_group;
                            LinearLayout linearLayout3 = (LinearLayout) s9.b.a(view, i);
                            if (linearLayout3 != null && (appCompatTextViewA5 = s9.b.a(view, (i = kr.b.check_out_retry_icon))) != null && (appCompatTextViewA6 = s9.b.a(view, (i = kr.b.check_out_retry_text))) != null && (appCompatTextViewA7 = s9.b.a(view, (i = kr.b.check_out_title))) != null) {
                                i = kr.b.check_out_title_group;
                                LinearLayout linearLayout4 = (LinearLayout) s9.b.a(view, i);
                                if (linearLayout4 != null && (appCompatTextViewA8 = s9.b.a(view, (i = kr.b.check_out_title_icon))) != null) {
                                    return new b(view, button, button2, button3, linearLayout, viewA, linearLayout2, appCompatTextViewA, appCompatTextViewA2, appCompatTextViewA3, appCompatTextViewA4, vistaRadialLoaderA, linearLayout3, appCompatTextViewA5, appCompatTextViewA6, appCompatTextViewA7, linearLayout4, appCompatTextViewA8);
                                }
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static b b(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        if (viewGroup == null) {
            throw new NullPointerException("parent");
        }
        layoutInflater.inflate(d.checkout_view, viewGroup);
        return a(viewGroup);
    }

    public View getRoot() {
        return this.rootView;
    }
}
