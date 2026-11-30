package zp;

import android.view.View;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.disney.wdpro.support.widget.Loader;

/* JADX INFO: loaded from: dlr-dex\classes3.dex */
public final class b implements z9.a {
    public final Loader disneyLoader;
    public final ConstraintLayout loaderContainer;
    private final ConstraintLayout rootView;

    private b(ConstraintLayout constraintLayout, Loader loader, ConstraintLayout constraintLayout2) {
        this.rootView = constraintLayout;
        this.disneyLoader = loader;
        this.loaderContainer = constraintLayout2;
    }

    public static b a(View view) {
        int i = com.disney.wdpro.fnb.commons.f.disneyLoader;
        Loader loaderA = z9.b.a(view, i);
        if (loaderA == null) {
            throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
        }
        ConstraintLayout constraintLayout = (ConstraintLayout) view;
        return new b(constraintLayout, loaderA, constraintLayout);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public ConstraintLayout getRoot() {
        return this.rootView;
    }
}
