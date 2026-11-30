package yp;

import android.view.View;
import android.widget.Button;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
public final class h implements s9.a {
    public final TextView errorIconTextView;
    public final TextView headerTextView;
    public final Button locationServicesButton;
    private final ConstraintLayout rootView;
    public final TextView subHeaderTextView;

    private h(ConstraintLayout constraintLayout, TextView textView, TextView textView2, Button button, TextView textView3) {
        this.rootView = constraintLayout;
        this.errorIconTextView = textView;
        this.headerTextView = textView2;
        this.locationServicesButton = button;
        this.subHeaderTextView = textView3;
    }

    public static h a(View view) {
        int i = op.d.errorIconTextView;
        TextView textView = (TextView) s9.b.a(view, i);
        if (textView != null) {
            i = op.d.headerTextView;
            TextView textView2 = (TextView) s9.b.a(view, i);
            if (textView2 != null) {
                i = op.d.locationServicesButton;
                Button button = (Button) s9.b.a(view, i);
                if (button != null) {
                    i = op.d.subHeaderTextView;
                    TextView textView3 = (TextView) s9.b.a(view, i);
                    if (textView3 != null) {
                        return new h((ConstraintLayout) view, textView, textView2, button, textView3);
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
