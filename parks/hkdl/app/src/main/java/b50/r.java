package b50;

import android.view.View;
import android.widget.Button;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;

/* JADX INFO: loaded from: hkdl-dex\classes9.dex */
public final class r implements s9.a {
    public final Button continueButton;
    public final TextView placeholderTitle;
    private final ConstraintLayout rootView;

    private r(ConstraintLayout constraintLayout, Button button, TextView textView) {
        this.rootView = constraintLayout;
        this.continueButton = button;
        this.placeholderTitle = textView;
    }

    public static r a(View view) {
        int i = b40.f.continue_button;
        Button button = (Button) s9.b.a(view, i);
        if (button != null) {
            i = b40.f.placeholder_title;
            TextView textView = (TextView) s9.b.a(view, i);
            if (textView != null) {
                return new r((ConstraintLayout) view, button, textView);
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public ConstraintLayout getRoot() {
        return this.rootView;
    }
}
