package b50;

import android.view.View;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.disney.wdpro.support.radial_spinner.VistaRadialLoader;

/* JADX INFO: loaded from: hkdl-dex\classes9.dex */
public final class a0 implements s9.a {
    public final VistaRadialLoader loader;
    public final TextView loaderText;
    private final ConstraintLayout rootView;

    private a0(ConstraintLayout constraintLayout, VistaRadialLoader vistaRadialLoader, TextView textView) {
        this.rootView = constraintLayout;
        this.loader = vistaRadialLoader;
        this.loaderText = textView;
    }

    public static a0 a(View view) {
        int i = b40.f.loader;
        VistaRadialLoader vistaRadialLoader = (VistaRadialLoader) s9.b.a(view, i);
        if (vistaRadialLoader != null) {
            i = b40.f.loader_text;
            TextView textView = (TextView) s9.b.a(view, i);
            if (textView != null) {
                return new a0((ConstraintLayout) view, vistaRadialLoader, textView);
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public ConstraintLayout getRoot() {
        return this.rootView;
    }
}
