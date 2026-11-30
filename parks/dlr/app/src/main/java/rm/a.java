package rm;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import com.disney.wdpro.support.widget.Loader;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
public final class a implements z9.a {
    public final FrameLayout addCreditCardFragmentContainer;
    public final LinearLayout overall;
    private final LinearLayout rootView;
    public final Loader walletUpdateLoader;

    private a(LinearLayout linearLayout, FrameLayout frameLayout, LinearLayout linearLayout2, Loader loader) {
        this.rootView = linearLayout;
        this.addCreditCardFragmentContainer = frameLayout;
        this.overall = linearLayout2;
        this.walletUpdateLoader = loader;
    }

    public static a a(View view) {
        int i = com.disney.wdpro.f.addCreditCardFragmentContainer;
        FrameLayout frameLayout = (FrameLayout) z9.b.a(view, i);
        if (frameLayout != null) {
            LinearLayout linearLayout = (LinearLayout) view;
            int i2 = com.disney.wdpro.f.walletUpdateLoader;
            Loader loaderA = z9.b.a(view, i2);
            if (loaderA != null) {
                return new a(linearLayout, frameLayout, linearLayout, loaderA);
            }
            i = i2;
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static a c(LayoutInflater layoutInflater) {
        return d(layoutInflater, null, false);
    }

    public static a d(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(com.disney.wdpro.h.activity_add_credit_card, viewGroup, false);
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
