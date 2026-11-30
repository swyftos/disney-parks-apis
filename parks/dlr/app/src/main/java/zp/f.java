package zp;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.Barrier;
import androidx.constraintlayout.widget.ConstraintLayout;

/* JADX INFO: loaded from: dlr-dex\classes3.dex */
public final class f implements z9.a {
    public final View bannerDivider;
    public final Barrier barrier;
    public final ConstraintLayout containerView;
    public final ImageView disclaimerImageView;
    public final TextView disclaimerTextView;
    private final FrameLayout rootView;

    private f(FrameLayout frameLayout, View view, Barrier barrier, ConstraintLayout constraintLayout, ImageView imageView, TextView textView) {
        this.rootView = frameLayout;
        this.bannerDivider = view;
        this.barrier = barrier;
        this.containerView = constraintLayout;
        this.disclaimerImageView = imageView;
        this.disclaimerTextView = textView;
    }

    public static f a(View view) {
        Barrier barrierA;
        ConstraintLayout constraintLayoutA;
        int i = com.disney.wdpro.fnb.commons.f.banner_divider;
        View viewA = z9.b.a(view, i);
        if (viewA != null && (barrierA = z9.b.a(view, (i = com.disney.wdpro.fnb.commons.f.barrier))) != null && (constraintLayoutA = z9.b.a(view, (i = com.disney.wdpro.fnb.commons.f.containerView))) != null) {
            i = com.disney.wdpro.fnb.commons.f.disclaimerImageView;
            ImageView imageView = (ImageView) z9.b.a(view, i);
            if (imageView != null) {
                i = com.disney.wdpro.fnb.commons.f.disclaimerTextView;
                TextView textView = (TextView) z9.b.a(view, i);
                if (textView != null) {
                    return new f((FrameLayout) view, viewA, barrierA, constraintLayoutA, imageView, textView);
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static f c(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(com.disney.wdpro.fnb.commons.g.disney_visa_discount_disclaimer_view, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return a(viewInflate);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public FrameLayout getRoot() {
        return this.rootView;
    }
}
