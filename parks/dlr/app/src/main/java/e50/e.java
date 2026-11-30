package e50;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import android.widget.TextView;
import androidx.appcompat.widget.Toolbar;
import androidx.constraintlayout.widget.ConstraintLayout;
import c50.j;
import c50.k;
import com.disney.wdpro.qr_core.ui.ExpandableTextView;
import com.disney.wdpro.support.radial_spinner.VistaRadialLoader;

/* JADX INFO: loaded from: classes22.dex */
public final class e implements z9.a {
    public final FrameLayout buttonContainer;
    public final FrameLayout frameLayout;
    public final TextView qrCodeExpiry;
    public final ImageView qrCodeImage;
    public final ConstraintLayout qrCodeScreen;
    public final ConstraintLayout qrCodeView;
    public final TextView qrConfirmationIcon;
    public final TextView qrConfirmationText;
    public final Button qrContinueButton;
    public final Toolbar qrHeader;
    public final VistaRadialLoader qrLoader;
    public final FrameLayout qrLoaderContainer;
    public final TextView qrManualCode;
    public final ExpandableTextView qrManualCodeHowto;
    public final TextView qrManualCodeLabel;
    public final LinearLayout qrManualCodeSection;
    public final TextView qrNameLabel;
    public final Button qrStatusButton;
    public final TextView qrTitle;
    private final ConstraintLayout rootView;
    public final ScrollView scrollView;

    private e(ConstraintLayout constraintLayout, FrameLayout frameLayout, FrameLayout frameLayout2, TextView textView, ImageView imageView, ConstraintLayout constraintLayout2, ConstraintLayout constraintLayout3, TextView textView2, TextView textView3, Button button, Toolbar toolbar, VistaRadialLoader vistaRadialLoader, FrameLayout frameLayout3, TextView textView4, ExpandableTextView expandableTextView, TextView textView5, LinearLayout linearLayout, TextView textView6, Button button2, TextView textView7, ScrollView scrollView) {
        this.rootView = constraintLayout;
        this.buttonContainer = frameLayout;
        this.frameLayout = frameLayout2;
        this.qrCodeExpiry = textView;
        this.qrCodeImage = imageView;
        this.qrCodeScreen = constraintLayout2;
        this.qrCodeView = constraintLayout3;
        this.qrConfirmationIcon = textView2;
        this.qrConfirmationText = textView3;
        this.qrContinueButton = button;
        this.qrHeader = toolbar;
        this.qrLoader = vistaRadialLoader;
        this.qrLoaderContainer = frameLayout3;
        this.qrManualCode = textView4;
        this.qrManualCodeHowto = expandableTextView;
        this.qrManualCodeLabel = textView5;
        this.qrManualCodeSection = linearLayout;
        this.qrNameLabel = textView6;
        this.qrStatusButton = button2;
        this.qrTitle = textView7;
        this.scrollView = scrollView;
    }

    public static e a(View view) {
        Toolbar toolbarA;
        VistaRadialLoader vistaRadialLoaderA;
        int i = j.button_container;
        FrameLayout frameLayout = (FrameLayout) z9.b.a(view, i);
        if (frameLayout != null) {
            i = j.frameLayout;
            FrameLayout frameLayout2 = (FrameLayout) z9.b.a(view, i);
            if (frameLayout2 != null) {
                i = j.qr_code_expiry;
                TextView textView = (TextView) z9.b.a(view, i);
                if (textView != null) {
                    i = j.qr_code_image;
                    ImageView imageView = (ImageView) z9.b.a(view, i);
                    if (imageView != null) {
                        ConstraintLayout constraintLayout = (ConstraintLayout) view;
                        i = j.qr_code_view;
                        ConstraintLayout constraintLayoutA = z9.b.a(view, i);
                        if (constraintLayoutA != null) {
                            i = j.qr_confirmation_icon;
                            TextView textView2 = (TextView) z9.b.a(view, i);
                            if (textView2 != null) {
                                i = j.qr_confirmation_text;
                                TextView textView3 = (TextView) z9.b.a(view, i);
                                if (textView3 != null) {
                                    i = j.qr_continue_button;
                                    Button button = (Button) z9.b.a(view, i);
                                    if (button != null && (toolbarA = z9.b.a(view, (i = j.qr_header))) != null && (vistaRadialLoaderA = z9.b.a(view, (i = j.qr_loader))) != null) {
                                        i = j.qr_loader_container;
                                        FrameLayout frameLayout3 = (FrameLayout) z9.b.a(view, i);
                                        if (frameLayout3 != null) {
                                            i = j.qr_manual_code;
                                            TextView textView4 = (TextView) z9.b.a(view, i);
                                            if (textView4 != null) {
                                                i = j.qr_manual_code_howto;
                                                ExpandableTextView expandableTextView = (ExpandableTextView) z9.b.a(view, i);
                                                if (expandableTextView != null) {
                                                    i = j.qr_manual_code_label;
                                                    TextView textView5 = (TextView) z9.b.a(view, i);
                                                    if (textView5 != null) {
                                                        i = j.qr_manual_code_section;
                                                        LinearLayout linearLayout = (LinearLayout) z9.b.a(view, i);
                                                        if (linearLayout != null) {
                                                            i = j.qr_name_label;
                                                            TextView textView6 = (TextView) z9.b.a(view, i);
                                                            if (textView6 != null) {
                                                                i = j.qr_status_button;
                                                                Button button2 = (Button) z9.b.a(view, i);
                                                                if (button2 != null) {
                                                                    i = j.qr_title;
                                                                    TextView textView7 = (TextView) z9.b.a(view, i);
                                                                    if (textView7 != null) {
                                                                        i = j.scrollView;
                                                                        ScrollView scrollView = (ScrollView) z9.b.a(view, i);
                                                                        if (scrollView != null) {
                                                                            return new e(constraintLayout, frameLayout, frameLayout2, textView, imageView, constraintLayout, constraintLayoutA, textView2, textView3, button, toolbarA, vistaRadialLoaderA, frameLayout3, textView4, expandableTextView, textView5, linearLayout, textView6, button2, textView7, scrollView);
                                                                        }
                                                                    }
                                                                }
                                                            }
                                                        }
                                                    }
                                                }
                                            }
                                        }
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

    public static e c(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(k.fragment_qr_show_default, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return a(viewInflate);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public ConstraintLayout getRoot() {
        return this.rootView;
    }
}
