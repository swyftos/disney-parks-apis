package dv;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.Barrier;
import androidx.constraintlayout.widget.ConstraintLayout;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
public final class e implements s9.a {
    public final View bannerDivider;
    public final Barrier barrier;
    public final ConstraintLayout containerView;
    public final ImageView disclaimerImageView;
    public final TextView disclaimerTextView;
    private final FrameLayout rootView;

    private e(FrameLayout frameLayout, View view, Barrier barrier, ConstraintLayout constraintLayout, ImageView imageView, TextView textView) {
        this.rootView = frameLayout;
        this.bannerDivider = view;
        this.barrier = barrier;
        this.containerView = constraintLayout;
        this.disclaimerImageView = imageView;
        this.disclaimerTextView = textView;
    }

    public static e a(View view) {
        Barrier barrierA;
        ConstraintLayout constraintLayoutA;
        int i = pu.d.banner_divider;
        View viewA = s9.b.a(view, i);
        if (viewA != null && (barrierA = s9.b.a(view, (i = pu.d.barrier))) != null && (constraintLayoutA = s9.b.a(view, (i = pu.d.containerView))) != null) {
            i = pu.d.disclaimerImageView;
            ImageView imageView = (ImageView) s9.b.a(view, i);
            if (imageView != null) {
                i = pu.d.disclaimerTextView;
                TextView textView = (TextView) s9.b.a(view, i);
                if (textView != null) {
                    return new e((FrameLayout) view, viewA, barrierA, constraintLayoutA, imageView, textView);
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static e c(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(pu.e.disney_visa_discount_disclaimer_view, viewGroup, false);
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
