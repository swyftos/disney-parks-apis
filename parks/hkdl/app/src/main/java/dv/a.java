package dv;

import android.view.View;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.disney.wdpro.support.widget.Loader;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
public final class a implements s9.a {
    public final Loader disneyLoader;
    public final ConstraintLayout loaderContainer;
    private final ConstraintLayout rootView;

    private a(ConstraintLayout constraintLayout, Loader loader, ConstraintLayout constraintLayout2) {
        this.rootView = constraintLayout;
        this.disneyLoader = loader;
        this.loaderContainer = constraintLayout2;
    }

    public static a a(View view) {
        int i = pu.d.disneyLoader;
        Loader loaderA = s9.b.a(view, i);
        if (loaderA == null) {
            throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
        }
        ConstraintLayout constraintLayout = (ConstraintLayout) view;
        return new a(constraintLayout, loaderA, constraintLayout);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public ConstraintLayout getRoot() {
        return this.rootView;
    }
}
