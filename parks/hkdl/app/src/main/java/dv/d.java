package dv;

import android.view.View;
import android.widget.Button;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
public final class d implements s9.a {
    public final View preciseLocationContentA11yView;
    public final ConstraintLayout preciseLocationDisableContainer;
    public final Button preciseLocationDisabledButton;
    public final TextView preciseLocationDisabledErrorIcon;
    public final TextView preciseLocationDisabledHeader;
    public final TextView preciseLocationDisabledSubHeader;
    private final ConstraintLayout rootView;

    private d(ConstraintLayout constraintLayout, View view, ConstraintLayout constraintLayout2, Button button, TextView textView, TextView textView2, TextView textView3) {
        this.rootView = constraintLayout;
        this.preciseLocationContentA11yView = view;
        this.preciseLocationDisableContainer = constraintLayout2;
        this.preciseLocationDisabledButton = button;
        this.preciseLocationDisabledErrorIcon = textView;
        this.preciseLocationDisabledHeader = textView2;
        this.preciseLocationDisabledSubHeader = textView3;
    }

    public static d a(View view) {
        int i = pu.d.preciseLocationContentA11yView;
        View viewA = s9.b.a(view, i);
        if (viewA != null) {
            ConstraintLayout constraintLayout = (ConstraintLayout) view;
            i = pu.d.preciseLocationDisabledButton;
            Button button = (Button) s9.b.a(view, i);
            if (button != null) {
                i = pu.d.preciseLocationDisabledErrorIcon;
                TextView textView = (TextView) s9.b.a(view, i);
                if (textView != null) {
                    i = pu.d.preciseLocationDisabledHeader;
                    TextView textView2 = (TextView) s9.b.a(view, i);
                    if (textView2 != null) {
                        i = pu.d.preciseLocationDisabledSubHeader;
                        TextView textView3 = (TextView) s9.b.a(view, i);
                        if (textView3 != null) {
                            return new d(constraintLayout, viewA, constraintLayout, button, textView, textView2, textView3);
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
