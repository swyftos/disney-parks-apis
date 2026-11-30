package z70;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.disney.wdpro.support.radial_spinner.VistaRadialLoader;
import com.disney.wdpro.support.widget.SnowballHeader;
import j70.i;

/* JADX INFO: loaded from: hkdl-dex\classes9.dex */
public final class e implements s9.a {
    public final ConstraintLayout container;
    public final TextView errorIcon;
    public final SnowballHeader header;
    public final TextView message;
    private final ConstraintLayout rootView;
    public final VistaRadialLoader spinner;
    public final TextView tryAgainButton;

    private e(ConstraintLayout constraintLayout, ConstraintLayout constraintLayout2, TextView textView, SnowballHeader snowballHeader, TextView textView2, VistaRadialLoader vistaRadialLoader, TextView textView3) {
        this.rootView = constraintLayout;
        this.container = constraintLayout2;
        this.errorIcon = textView;
        this.header = snowballHeader;
        this.message = textView2;
        this.spinner = vistaRadialLoader;
        this.tryAgainButton = textView3;
    }

    public static e a(View view) {
        ConstraintLayout constraintLayout = (ConstraintLayout) view;
        int i = j70.g.error_icon;
        TextView textView = (TextView) s9.b.a(view, i);
        if (textView != null) {
            i = j70.g.header;
            SnowballHeader snowballHeader = (SnowballHeader) s9.b.a(view, i);
            if (snowballHeader != null) {
                i = j70.g.message;
                TextView textView2 = (TextView) s9.b.a(view, i);
                if (textView2 != null) {
                    i = j70.g.spinner;
                    VistaRadialLoader vistaRadialLoader = (VistaRadialLoader) s9.b.a(view, i);
                    if (vistaRadialLoader != null) {
                        i = j70.g.try_again_button;
                        TextView textView3 = (TextView) s9.b.a(view, i);
                        if (textView3 != null) {
                            return new e(constraintLayout, constraintLayout, textView, snowballHeader, textView2, vistaRadialLoader, textView3);
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static e c(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(i.loading_view, viewGroup, false);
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
