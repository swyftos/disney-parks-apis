package dv;

import android.view.View;
import android.widget.Button;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
public final class b implements s9.a {
    public final Button locationDisabledButton;
    public final View locationDisabledContentA11yView;
    public final TextView locationDisabledErrorIcon;
    public final TextView locationDisabledHeader;
    public final TextView locationDisabledSubHeader;
    public final ConstraintLayout locationServicesDisableContainer;
    private final ConstraintLayout rootView;

    private b(ConstraintLayout constraintLayout, Button button, View view, TextView textView, TextView textView2, TextView textView3, ConstraintLayout constraintLayout2) {
        this.rootView = constraintLayout;
        this.locationDisabledButton = button;
        this.locationDisabledContentA11yView = view;
        this.locationDisabledErrorIcon = textView;
        this.locationDisabledHeader = textView2;
        this.locationDisabledSubHeader = textView3;
        this.locationServicesDisableContainer = constraintLayout2;
    }

    public static b a(View view) {
        View viewA;
        int i = pu.d.locationDisabledButton;
        Button button = (Button) s9.b.a(view, i);
        if (button != null && (viewA = s9.b.a(view, (i = pu.d.locationDisabledContentA11yView))) != null) {
            i = pu.d.locationDisabledErrorIcon;
            TextView textView = (TextView) s9.b.a(view, i);
            if (textView != null) {
                i = pu.d.locationDisabledHeader;
                TextView textView2 = (TextView) s9.b.a(view, i);
                if (textView2 != null) {
                    i = pu.d.locationDisabledSubHeader;
                    TextView textView3 = (TextView) s9.b.a(view, i);
                    if (textView3 != null) {
                        ConstraintLayout constraintLayout = (ConstraintLayout) view;
                        return new b(constraintLayout, button, viewA, textView, textView2, textView3, constraintLayout);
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
