package dv;

import android.view.View;
import android.widget.Button;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
public final class c implements s9.a {
    public final Button locationTooFarButton;
    public final ConstraintLayout locationTooFarContainer;
    public final View locationTooFarContentA11yView;
    public final TextView locationTooFarErrorIcon;
    public final TextView locationTooFarHeader;
    public final TextView locationTooFarSubHeader;
    private final ConstraintLayout rootView;

    private c(ConstraintLayout constraintLayout, Button button, ConstraintLayout constraintLayout2, View view, TextView textView, TextView textView2, TextView textView3) {
        this.rootView = constraintLayout;
        this.locationTooFarButton = button;
        this.locationTooFarContainer = constraintLayout2;
        this.locationTooFarContentA11yView = view;
        this.locationTooFarErrorIcon = textView;
        this.locationTooFarHeader = textView2;
        this.locationTooFarSubHeader = textView3;
    }

    public static c a(View view) {
        int i = pu.d.locationTooFarButton;
        Button button = (Button) s9.b.a(view, i);
        if (button != null) {
            ConstraintLayout constraintLayout = (ConstraintLayout) view;
            i = pu.d.locationTooFarContentA11yView;
            View viewA = s9.b.a(view, i);
            if (viewA != null) {
                i = pu.d.locationTooFarErrorIcon;
                TextView textView = (TextView) s9.b.a(view, i);
                if (textView != null) {
                    i = pu.d.locationTooFarHeader;
                    TextView textView2 = (TextView) s9.b.a(view, i);
                    if (textView2 != null) {
                        i = pu.d.locationTooFarSubHeader;
                        TextView textView3 = (TextView) s9.b.a(view, i);
                        if (textView3 != null) {
                            return new c(constraintLayout, button, constraintLayout, viewA, textView, textView2, textView3);
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public ConstraintLayout getRoot() {
        return this.rootView;
    }
}
