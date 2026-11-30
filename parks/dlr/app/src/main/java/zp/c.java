package zp;

import android.view.View;
import android.widget.Button;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;

/* JADX INFO: loaded from: dlr-dex\classes3.dex */
public final class c implements z9.a {
    public final Button locationDisabledButton;
    public final View locationDisabledContentA11yView;
    public final TextView locationDisabledErrorIcon;
    public final TextView locationDisabledHeader;
    public final TextView locationDisabledSubHeader;
    public final ConstraintLayout locationServicesDisableContainer;
    private final ConstraintLayout rootView;

    private c(ConstraintLayout constraintLayout, Button button, View view, TextView textView, TextView textView2, TextView textView3, ConstraintLayout constraintLayout2) {
        this.rootView = constraintLayout;
        this.locationDisabledButton = button;
        this.locationDisabledContentA11yView = view;
        this.locationDisabledErrorIcon = textView;
        this.locationDisabledHeader = textView2;
        this.locationDisabledSubHeader = textView3;
        this.locationServicesDisableContainer = constraintLayout2;
    }

    public static c a(View view) {
        View viewA;
        int i = com.disney.wdpro.fnb.commons.f.locationDisabledButton;
        Button button = (Button) z9.b.a(view, i);
        if (button != null && (viewA = z9.b.a(view, (i = com.disney.wdpro.fnb.commons.f.locationDisabledContentA11yView))) != null) {
            i = com.disney.wdpro.fnb.commons.f.locationDisabledErrorIcon;
            TextView textView = (TextView) z9.b.a(view, i);
            if (textView != null) {
                i = com.disney.wdpro.fnb.commons.f.locationDisabledHeader;
                TextView textView2 = (TextView) z9.b.a(view, i);
                if (textView2 != null) {
                    i = com.disney.wdpro.fnb.commons.f.locationDisabledSubHeader;
                    TextView textView3 = (TextView) z9.b.a(view, i);
                    if (textView3 != null) {
                        ConstraintLayout constraintLayout = (ConstraintLayout) view;
                        return new c(constraintLayout, button, viewA, textView, textView2, textView3, constraintLayout);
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
