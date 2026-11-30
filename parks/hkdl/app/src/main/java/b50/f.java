package b50;

import android.view.View;
import android.widget.ImageView;
import androidx.constraintlayout.widget.ConstraintLayout;

/* JADX INFO: loaded from: hkdl-dex\classes9.dex */
public final class f implements s9.a {
    public final ImageView backgroundImage;
    private final ConstraintLayout rootView;

    private f(ConstraintLayout constraintLayout, ImageView imageView) {
        this.rootView = constraintLayout;
        this.backgroundImage = imageView;
    }

    public static f a(View view) {
        int i = b40.f.background_image;
        ImageView imageView = (ImageView) s9.b.a(view, i);
        if (imageView != null) {
            return new f((ConstraintLayout) view, imageView);
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public ConstraintLayout getRoot() {
        return this.rootView;
    }
}
