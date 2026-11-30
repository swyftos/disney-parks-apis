package z70;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import j70.i;

/* JADX INFO: loaded from: hkdl-dex\classes9.dex */
public final class f implements s9.a {
    public final View progressIndicatorHorizontal1;
    public final View progressIndicatorHorizontal2;
    public final ImageView progressIndicatorLevel1;
    public final ImageView progressIndicatorLevel2;
    public final ImageView progressIndicatorLevel3;
    private final ConstraintLayout rootView;

    private f(ConstraintLayout constraintLayout, View view, View view2, ImageView imageView, ImageView imageView2, ImageView imageView3) {
        this.rootView = constraintLayout;
        this.progressIndicatorHorizontal1 = view;
        this.progressIndicatorHorizontal2 = view2;
        this.progressIndicatorLevel1 = imageView;
        this.progressIndicatorLevel2 = imageView2;
        this.progressIndicatorLevel3 = imageView3;
    }

    public static f a(View view) {
        View viewA;
        int i = j70.g.progress_indicator_horizontal_1;
        View viewA2 = s9.b.a(view, i);
        if (viewA2 != null && (viewA = s9.b.a(view, (i = j70.g.progress_indicator_horizontal_2))) != null) {
            i = j70.g.progress_indicator_level_1;
            ImageView imageView = (ImageView) s9.b.a(view, i);
            if (imageView != null) {
                i = j70.g.progress_indicator_level_2;
                ImageView imageView2 = (ImageView) s9.b.a(view, i);
                if (imageView2 != null) {
                    i = j70.g.progress_indicator_level_3;
                    ImageView imageView3 = (ImageView) s9.b.a(view, i);
                    if (imageView3 != null) {
                        return new f((ConstraintLayout) view, viewA2, viewA, imageView, imageView2, imageView3);
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static f c(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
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
