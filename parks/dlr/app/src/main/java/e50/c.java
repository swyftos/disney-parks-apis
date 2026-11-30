package e50;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import c50.j;
import c50.k;

/* JADX INFO: loaded from: classes22.dex */
public final class c implements z9.a {
    public final TextView expandIconLeft;
    public final TextView expandIconRight;
    public final TextView expandText;
    public final TextView expandableText;
    private final ConstraintLayout rootView;

    private c(ConstraintLayout constraintLayout, TextView textView, TextView textView2, TextView textView3, TextView textView4) {
        this.rootView = constraintLayout;
        this.expandIconLeft = textView;
        this.expandIconRight = textView2;
        this.expandText = textView3;
        this.expandableText = textView4;
    }

    public static c a(View view) {
        int i = j.expand_icon_left;
        TextView textView = (TextView) z9.b.a(view, i);
        if (textView != null) {
            i = j.expand_icon_right;
            TextView textView2 = (TextView) z9.b.a(view, i);
            if (textView2 != null) {
                i = j.expand_text;
                TextView textView3 = (TextView) z9.b.a(view, i);
                if (textView3 != null) {
                    i = j.expandable_text;
                    TextView textView4 = (TextView) z9.b.a(view, i);
                    if (textView4 != null) {
                        return new c((ConstraintLayout) view, textView, textView2, textView3, textView4);
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static c c(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(k.expandable_text_view, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return a(viewInflate);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public ConstraintLayout getRoot() {
        return this.rootView;
    }
}
