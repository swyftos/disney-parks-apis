package r50;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.appcompat.widget.Toolbar;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.airbnb.lottie.LottieAnimationView;
import com.disney.wdpro.qr_core.ui.ExpandableTextView;
import com.disney.wdpro.support.radial_spinner.VistaRadialLoader;
import p50.k;
import p50.l;

/* JADX INFO: loaded from: classes23.dex */
public final class g implements z9.a {
    public final FrameLayout frameLayout;
    public final TextView qrAreYouAPlanner;
    public final FrameLayout qrButtons;
    public final TextView qrCodeExpiry;
    public final ImageView qrCodeImage;
    public final ConstraintLayout qrCodeScreen;
    public final ConstraintLayout qrCodeView;
    public final LottieAnimationView qrConfirmationIcon;
    public final TextView qrConfirmationText;
    public final Button qrContinueButton;
    public final Toolbar qrHeader;
    public final TextView qrLinkingReservationLink;
    public final LinearLayout qrLinkingReservationView;
    public final VistaRadialLoader qrLoader;
    public final FrameLayout qrLoaderContainer;
    public final TextView qrManualCode;
    public final ExpandableTextView qrManualCodeHowto;
    public final TextView qrManualCodeLabel;
    public final LinearLayout qrManualCodeSection;
    public final Button qrStatusButton;
    public final TextView qrTitle;
    private final ConstraintLayout rootView;

    private g(ConstraintLayout constraintLayout, FrameLayout frameLayout, TextView textView, FrameLayout frameLayout2, TextView textView2, ImageView imageView, ConstraintLayout constraintLayout2, ConstraintLayout constraintLayout3, LottieAnimationView lottieAnimationView, TextView textView3, Button button, Toolbar toolbar, TextView textView4, LinearLayout linearLayout, VistaRadialLoader vistaRadialLoader, FrameLayout frameLayout3, TextView textView5, ExpandableTextView expandableTextView, TextView textView6, LinearLayout linearLayout2, Button button2, TextView textView7) {
        this.rootView = constraintLayout;
        this.frameLayout = frameLayout;
        this.qrAreYouAPlanner = textView;
        this.qrButtons = frameLayout2;
        this.qrCodeExpiry = textView2;
        this.qrCodeImage = imageView;
        this.qrCodeScreen = constraintLayout2;
        this.qrCodeView = constraintLayout3;
        this.qrConfirmationIcon = lottieAnimationView;
        this.qrConfirmationText = textView3;
        this.qrContinueButton = button;
        this.qrHeader = toolbar;
        this.qrLinkingReservationLink = textView4;
        this.qrLinkingReservationView = linearLayout;
        this.qrLoader = vistaRadialLoader;
        this.qrLoaderContainer = frameLayout3;
        this.qrManualCode = textView5;
        this.qrManualCodeHowto = expandableTextView;
        this.qrManualCodeLabel = textView6;
        this.qrManualCodeSection = linearLayout2;
        this.qrStatusButton = button2;
        this.qrTitle = textView7;
    }

    public static g a(View view) {
        LottieAnimationView lottieAnimationViewA;
        Toolbar toolbarA;
        VistaRadialLoader vistaRadialLoaderA;
        int i = k.frameLayout;
        FrameLayout frameLayout = (FrameLayout) z9.b.a(view, i);
        if (frameLayout != null) {
            i = k.qr_are_you_a_planner;
            TextView textView = (TextView) z9.b.a(view, i);
            if (textView != null) {
                i = k.qr_buttons;
                FrameLayout frameLayout2 = (FrameLayout) z9.b.a(view, i);
                if (frameLayout2 != null) {
                    i = k.qr_code_expiry;
                    TextView textView2 = (TextView) z9.b.a(view, i);
                    if (textView2 != null) {
                        i = k.qr_code_image;
                        ImageView imageView = (ImageView) z9.b.a(view, i);
                        if (imageView != null) {
                            ConstraintLayout constraintLayout = (ConstraintLayout) view;
                            i = k.qr_code_view;
                            ConstraintLayout constraintLayoutA = z9.b.a(view, i);
                            if (constraintLayoutA != null && (lottieAnimationViewA = z9.b.a(view, (i = k.qr_confirmation_icon))) != null) {
                                i = k.qr_confirmation_text;
                                TextView textView3 = (TextView) z9.b.a(view, i);
                                if (textView3 != null) {
                                    i = k.qr_continue_button;
                                    Button button = (Button) z9.b.a(view, i);
                                    if (button != null && (toolbarA = z9.b.a(view, (i = k.qr_header))) != null) {
                                        i = k.qr_linking_reservation_link;
                                        TextView textView4 = (TextView) z9.b.a(view, i);
                                        if (textView4 != null) {
                                            i = k.qr_linking_reservation_view;
                                            LinearLayout linearLayout = (LinearLayout) z9.b.a(view, i);
                                            if (linearLayout != null && (vistaRadialLoaderA = z9.b.a(view, (i = k.qr_loader))) != null) {
                                                i = k.qr_loader_container;
                                                FrameLayout frameLayout3 = (FrameLayout) z9.b.a(view, i);
                                                if (frameLayout3 != null) {
                                                    i = k.qr_manual_code;
                                                    TextView textView5 = (TextView) z9.b.a(view, i);
                                                    if (textView5 != null) {
                                                        i = k.qr_manual_code_howto;
                                                        ExpandableTextView expandableTextView = (ExpandableTextView) z9.b.a(view, i);
                                                        if (expandableTextView != null) {
                                                            i = k.qr_manual_code_label;
                                                            TextView textView6 = (TextView) z9.b.a(view, i);
                                                            if (textView6 != null) {
                                                                i = k.qr_manual_code_section;
                                                                LinearLayout linearLayout2 = (LinearLayout) z9.b.a(view, i);
                                                                if (linearLayout2 != null) {
                                                                    i = k.qr_status_button;
                                                                    Button button2 = (Button) z9.b.a(view, i);
                                                                    if (button2 != null) {
                                                                        i = k.qr_title;
                                                                        TextView textView7 = (TextView) z9.b.a(view, i);
                                                                        if (textView7 != null) {
                                                                            return new g(constraintLayout, frameLayout, textView, frameLayout2, textView2, imageView, constraintLayout, constraintLayoutA, lottieAnimationViewA, textView3, button, toolbarA, textView4, linearLayout, vistaRadialLoaderA, frameLayout3, textView5, expandableTextView, textView6, linearLayout2, button2, textView7);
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

    public static g c(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(l.fragment_qr_show_starwars, viewGroup, false);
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
