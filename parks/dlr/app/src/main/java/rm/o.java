package rm;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.LinearLayout;
import com.disney.wdpro.support.widget.Loader;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
public final class o implements z9.a {
    public final Loader loadingCardSpinner;
    public final Button paymentOneClickBtn;
    private final LinearLayout rootView;

    private o(LinearLayout linearLayout, Loader loader, Button button) {
        this.rootView = linearLayout;
        this.loadingCardSpinner = loader;
        this.paymentOneClickBtn = button;
    }

    public static o a(View view) {
        int i = com.disney.wdpro.f.loadingCardSpinner;
        Loader loaderA = z9.b.a(view, i);
        if (loaderA != null) {
            i = com.disney.wdpro.f.paymentOneClickBtn;
            Button button = (Button) z9.b.a(view, i);
            if (button != null) {
                return new o((LinearLayout) view, loaderA, button);
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static o c(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(com.disney.wdpro.h.fragment_payment_one_click, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return a(viewInflate);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public LinearLayout getRoot() {
        return this.rootView;
    }
}
