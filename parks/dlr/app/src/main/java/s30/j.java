package s30;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.webkit.WebView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.airbnb.lottie.LottieAnimationView;
import com.disney.wdpro.park.w6;
import com.disney.wdpro.park.y6;
import com.disney.wdpro.support.views.HyperionButton;

/* JADX INFO: loaded from: dlr-dex\classes21.dex */
public final class j implements z9.a {
    public final HyperionButton confirmButton;
    public final View headerSeparator;
    public final TextView headerTitle;
    private final ConstraintLayout rootView;
    public final LottieAnimationView tmpshowcaseImgvwRight;
    public final WebView webView;

    private j(ConstraintLayout constraintLayout, HyperionButton hyperionButton, View view, TextView textView, LottieAnimationView lottieAnimationView, WebView webView) {
        this.rootView = constraintLayout;
        this.confirmButton = hyperionButton;
        this.headerSeparator = view;
        this.headerTitle = textView;
        this.tmpshowcaseImgvwRight = lottieAnimationView;
        this.webView = webView;
    }

    public static j a(View view) {
        View viewA;
        LottieAnimationView lottieAnimationViewA;
        int i = w6.confirm_button;
        HyperionButton hyperionButtonA = z9.b.a(view, i);
        if (hyperionButtonA != null && (viewA = z9.b.a(view, (i = w6.header_separator))) != null) {
            i = w6.header_title;
            TextView textView = (TextView) z9.b.a(view, i);
            if (textView != null && (lottieAnimationViewA = z9.b.a(view, (i = w6.tmpshowcase_imgvw_right))) != null) {
                i = w6.webView;
                WebView webView = (WebView) z9.b.a(view, i);
                if (webView != null) {
                    return new j((ConstraintLayout) view, hyperionButtonA, viewA, textView, lottieAnimationViewA, webView);
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static j c(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(y6.fragment_health_thank_you, viewGroup, false);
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
