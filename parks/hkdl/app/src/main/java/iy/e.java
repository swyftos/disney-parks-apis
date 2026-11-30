package iy;

import android.view.View;
import com.disney.wdpro.support.widget.Loader;

/* JADX INFO: loaded from: hkdl-dex\classes8.dex */
public final class e implements s9.a {
    public final Loader oppDineArrivalWindowLoader;
    private final Loader rootView;

    private e(Loader loader, Loader loader2) {
        this.rootView = loader;
        this.oppDineArrivalWindowLoader = loader2;
    }

    public static e a(View view) {
        if (view == null) {
            throw new NullPointerException("rootView");
        }
        Loader loader = (Loader) view;
        return new e(loader, loader);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public Loader getRoot() {
        return this.rootView;
    }
}
