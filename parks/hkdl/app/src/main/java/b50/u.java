package b50;

import android.view.View;
import android.widget.Button;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;

/* JADX INFO: loaded from: hkdl-dex\classes9.dex */
public final class u implements s9.a {
    public final Button ctaButton1;
    public final Button ctaButton2;
    private final ConstraintLayout rootView;
    public final TextView unavailableDescription;
    public final TextView unavailableTitle;

    private u(ConstraintLayout constraintLayout, Button button, Button button2, TextView textView, TextView textView2) {
        this.rootView = constraintLayout;
        this.ctaButton1 = button;
        this.ctaButton2 = button2;
        this.unavailableDescription = textView;
        this.unavailableTitle = textView2;
    }

    public static u a(View view) {
        int i = b40.f.cta_button_1;
        Button button = (Button) s9.b.a(view, i);
        if (button != null) {
            i = b40.f.cta_button_2;
            Button button2 = (Button) s9.b.a(view, i);
            if (button2 != null) {
                i = b40.f.unavailable_description;
                TextView textView = (TextView) s9.b.a(view, i);
                if (textView != null) {
                    i = b40.f.unavailable_title;
                    TextView textView2 = (TextView) s9.b.a(view, i);
                    if (textView2 != null) {
                        return new u((ConstraintLayout) view, button, button2, textView, textView2);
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
