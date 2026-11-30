package e50;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.Guideline;
import androidx.core.widget.NestedScrollView;
import c50.j;
import c50.k;
import com.disney.wdpro.qr_core.ui.ExpandableTextViewIcons;

/* JADX INFO: loaded from: classes22.dex */
public final class b implements z9.a {
    public final Guideline guideline3;
    public final ImageView qrAvatar;
    public final ImageView qrAvatarBkg;
    public final TextView qrCodeWaitMessageExt;
    public final Button qrConsentBtnDisplay;
    public final Button qrConsentBtnGoBack;
    public final TextView qrFfDetails;
    public final ExpandableTextViewIcons qrFfInformationDetails;
    private final NestedScrollView rootView;
    public final View separator1;
    public final View separator2;
    public final TextView tvWait;
    public final View view;

    private b(NestedScrollView nestedScrollView, Guideline guideline, ImageView imageView, ImageView imageView2, TextView textView, Button button, Button button2, TextView textView2, ExpandableTextViewIcons expandableTextViewIcons, View view, View view2, TextView textView3, View view3) {
        this.rootView = nestedScrollView;
        this.guideline3 = guideline;
        this.qrAvatar = imageView;
        this.qrAvatarBkg = imageView2;
        this.qrCodeWaitMessageExt = textView;
        this.qrConsentBtnDisplay = button;
        this.qrConsentBtnGoBack = button2;
        this.qrFfDetails = textView2;
        this.qrFfInformationDetails = expandableTextViewIcons;
        this.separator1 = view;
        this.separator2 = view2;
        this.tvWait = textView3;
        this.view = view3;
    }

    public static b a(View view) {
        View viewA;
        View viewA2;
        View viewA3;
        int i = j.guideline3;
        Guideline guidelineA = z9.b.a(view, i);
        if (guidelineA != null) {
            i = j.qr_avatar;
            ImageView imageView = (ImageView) z9.b.a(view, i);
            if (imageView != null) {
                i = j.qr_avatar_bkg;
                ImageView imageView2 = (ImageView) z9.b.a(view, i);
                if (imageView2 != null) {
                    i = j.qr_code_wait_message_ext;
                    TextView textView = (TextView) z9.b.a(view, i);
                    if (textView != null) {
                        i = j.qr_consent_btn_display;
                        Button button = (Button) z9.b.a(view, i);
                        if (button != null) {
                            i = j.qr_consent_btn_go_back;
                            Button button2 = (Button) z9.b.a(view, i);
                            if (button2 != null) {
                                i = j.qr_ff_details;
                                TextView textView2 = (TextView) z9.b.a(view, i);
                                if (textView2 != null) {
                                    i = j.qr_ff_information_details;
                                    ExpandableTextViewIcons expandableTextViewIcons = (ExpandableTextViewIcons) z9.b.a(view, i);
                                    if (expandableTextViewIcons != null && (viewA = z9.b.a(view, (i = j.separator1))) != null && (viewA2 = z9.b.a(view, (i = j.separator2))) != null) {
                                        i = j.tv_wait;
                                        TextView textView3 = (TextView) z9.b.a(view, i);
                                        if (textView3 != null && (viewA3 = z9.b.a(view, (i = j.view))) != null) {
                                            return new b((NestedScrollView) view, guidelineA, imageView, imageView2, textView, button, button2, textView2, expandableTextViewIcons, viewA, viewA2, textView3, viewA3);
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

    public static b c(LayoutInflater layoutInflater) {
        return d(layoutInflater, null, false);
    }

    public static b d(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(k.dialog_qr_bottom_consent, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return a(viewInflate);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public NestedScrollView getRoot() {
        return this.rootView;
    }
}
