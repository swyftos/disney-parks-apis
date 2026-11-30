package s30;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.webkit.WebView;
import android.widget.LinearLayout;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.disney.wdpro.park.w6;
import com.disney.wdpro.park.y6;
import com.disney.wdpro.support.views.HyperionButton;

/* JADX INFO: loaded from: dlr-dex\classes21.dex */
public final class i implements z9.a {
    public final HyperionButton acknowledgeButton;
    public final LinearLayout advisoryButtons;
    public final HyperionButton negativeButton;
    public final HyperionButton positiveButton;
    private final ConstraintLayout rootView;
    public final WebView webView;

    private i(ConstraintLayout constraintLayout, HyperionButton hyperionButton, LinearLayout linearLayout, HyperionButton hyperionButton2, HyperionButton hyperionButton3, WebView webView) {
        this.rootView = constraintLayout;
        this.acknowledgeButton = hyperionButton;
        this.advisoryButtons = linearLayout;
        this.negativeButton = hyperionButton2;
        this.positiveButton = hyperionButton3;
        this.webView = webView;
    }

    public static i a(View view) {
        HyperionButton hyperionButtonA;
        HyperionButton hyperionButtonA2;
        int i = w6.acknowledge_button;
        HyperionButton hyperionButtonA3 = z9.b.a(view, i);
        if (hyperionButtonA3 != null) {
            i = w6.advisory_buttons;
            LinearLayout linearLayout = (LinearLayout) z9.b.a(view, i);
            if (linearLayout != null && (hyperionButtonA = z9.b.a(view, (i = w6.negative_button))) != null && (hyperionButtonA2 = z9.b.a(view, (i = w6.positive_button))) != null) {
                i = w6.web_view;
                WebView webView = (WebView) z9.b.a(view, i);
                if (webView != null) {
                    return new i((ConstraintLayout) view, hyperionButtonA3, linearLayout, hyperionButtonA, hyperionButtonA2, webView);
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static i c(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(y6.fragment_health_advisory, viewGroup, false);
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
