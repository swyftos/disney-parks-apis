package yp;

import android.view.View;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
public final class k implements s9.a {
    public final TextView noteLabel;
    public final TextView noteText;
    private final ConstraintLayout rootView;
    public final ConstraintLayout waitTimeContainer;
    public final Button waitTimeCta;
    public final LinearLayout waitTimeCtaViewGroup;

    private k(ConstraintLayout constraintLayout, TextView textView, TextView textView2, ConstraintLayout constraintLayout2, Button button, LinearLayout linearLayout) {
        this.rootView = constraintLayout;
        this.noteLabel = textView;
        this.noteText = textView2;
        this.waitTimeContainer = constraintLayout2;
        this.waitTimeCta = button;
        this.waitTimeCtaViewGroup = linearLayout;
    }

    public static k a(View view) {
        int i = op.d.noteLabel;
        TextView textView = (TextView) s9.b.a(view, i);
        if (textView != null) {
            i = op.d.noteText;
            TextView textView2 = (TextView) s9.b.a(view, i);
            if (textView2 != null) {
                ConstraintLayout constraintLayout = (ConstraintLayout) view;
                i = op.d.waitTimeCta;
                Button button = (Button) s9.b.a(view, i);
                if (button != null) {
                    i = op.d.waitTimeCtaViewGroup;
                    LinearLayout linearLayout = (LinearLayout) s9.b.a(view, i);
                    if (linearLayout != null) {
                        return new k(constraintLayout, textView, textView2, constraintLayout, button, linearLayout);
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
