package b50;

import android.view.View;
import android.widget.Button;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;

/* JADX INFO: loaded from: hkdl-dex\classes9.dex */
public final class o implements s9.a {
    public final Button maintenanceCtaButton;
    public final TextView maintenanceDescription;
    public final TextView maintenanceTitle;
    private final ConstraintLayout rootView;

    private o(ConstraintLayout constraintLayout, Button button, TextView textView, TextView textView2) {
        this.rootView = constraintLayout;
        this.maintenanceCtaButton = button;
        this.maintenanceDescription = textView;
        this.maintenanceTitle = textView2;
    }

    public static o a(View view) {
        int i = b40.f.maintenance_cta_button;
        Button button = (Button) s9.b.a(view, i);
        if (button != null) {
            i = b40.f.maintenance_description;
            TextView textView = (TextView) s9.b.a(view, i);
            if (textView != null) {
                i = b40.f.maintenance_title;
                TextView textView2 = (TextView) s9.b.a(view, i);
                if (textView2 != null) {
                    return new o((ConstraintLayout) view, button, textView, textView2);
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
