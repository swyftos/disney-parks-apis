package yp;

import android.view.View;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
public final class d implements s9.a {
    public final TextView errorIconTextView;
    public final TextView headerTextView;
    private final ConstraintLayout rootView;
    public final TextView subHeaderTextView;

    private d(ConstraintLayout constraintLayout, TextView textView, TextView textView2, TextView textView3) {
        this.rootView = constraintLayout;
        this.errorIconTextView = textView;
        this.headerTextView = textView2;
        this.subHeaderTextView = textView3;
    }

    public static d a(View view) {
        int i = op.d.errorIconTextView;
        TextView textView = (TextView) s9.b.a(view, i);
        if (textView != null) {
            i = op.d.headerTextView;
            TextView textView2 = (TextView) s9.b.a(view, i);
            if (textView2 != null) {
                i = op.d.subHeaderTextView;
                TextView textView3 = (TextView) s9.b.a(view, i);
                if (textView3 != null) {
                    return new d((ConstraintLayout) view, textView, textView2, textView3);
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
