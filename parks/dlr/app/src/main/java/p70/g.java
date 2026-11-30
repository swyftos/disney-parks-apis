package p70;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import h70.i;

/* JADX INFO: loaded from: dlr-dex\classes26.dex */
public final class g implements z9.a {
    public final View progressIndicatorHorizontal1;
    public final View progressIndicatorHorizontal2;
    public final ImageView progressIndicatorLevel1;
    public final ImageView progressIndicatorLevel2;
    public final ImageView progressIndicatorLevel3;
    private final ConstraintLayout rootView;

    private g(ConstraintLayout constraintLayout, View view, View view2, ImageView imageView, ImageView imageView2, ImageView imageView3) {
        this.rootView = constraintLayout;
        this.progressIndicatorHorizontal1 = view;
        this.progressIndicatorHorizontal2 = view2;
        this.progressIndicatorLevel1 = imageView;
        this.progressIndicatorLevel2 = imageView2;
        this.progressIndicatorLevel3 = imageView3;
    }

    public static g a(View view) {
        View viewA;
        int i = h70.g.progress_indicator_horizontal_1;
        View viewA2 = z9.b.a(view, i);
        if (viewA2 != null && (viewA = z9.b.a(view, (i = h70.g.progress_indicator_horizontal_2))) != null) {
            i = h70.g.progress_indicator_level_1;
            ImageView imageView = (ImageView) z9.b.a(view, i);
            if (imageView != null) {
                i = h70.g.progress_indicator_level_2;
                ImageView imageView2 = (ImageView) z9.b.a(view, i);
                if (imageView2 != null) {
                    i = h70.g.progress_indicator_level_3;
                    ImageView imageView3 = (ImageView) z9.b.a(view, i);
                    if (imageView3 != null) {
                        return new g((ConstraintLayout) view, viewA2, viewA, imageView, imageView2, imageView3);
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static g c(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(i.progress_indicator, viewGroup, false);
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
