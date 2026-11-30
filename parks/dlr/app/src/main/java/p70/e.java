package p70;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.constraintlayout.widget.Barrier;
import androidx.constraintlayout.widget.ConstraintLayout;
import h70.i;

/* JADX INFO: loaded from: dlr-dex\classes26.dex */
public final class e implements z9.a {
    public final TextView checkboxBackgroundIcon;
    public final Barrier checkboxBarrier;
    public final ConstraintLayout checkboxContainer;
    public final TextView checkboxIcon;
    public final TextView checkboxTitle;
    private final ConstraintLayout rootView;

    private e(ConstraintLayout constraintLayout, TextView textView, Barrier barrier, ConstraintLayout constraintLayout2, TextView textView2, TextView textView3) {
        this.rootView = constraintLayout;
        this.checkboxBackgroundIcon = textView;
        this.checkboxBarrier = barrier;
        this.checkboxContainer = constraintLayout2;
        this.checkboxIcon = textView2;
        this.checkboxTitle = textView3;
    }

    public static e a(View view) {
        Barrier barrierA;
        int i = h70.g.checkboxBackgroundIcon;
        TextView textView = (TextView) z9.b.a(view, i);
        if (textView != null && (barrierA = z9.b.a(view, (i = h70.g.checkboxBarrier))) != null) {
            ConstraintLayout constraintLayout = (ConstraintLayout) view;
            i = h70.g.checkboxIcon;
            TextView textView2 = (TextView) z9.b.a(view, i);
            if (textView2 != null) {
                i = h70.g.checkboxTitle;
                TextView textView3 = (TextView) z9.b.a(view, i);
                if (textView3 != null) {
                    return new e(constraintLayout, textView, barrierA, constraintLayout, textView2, textView3);
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static e c(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(i.hyperion_checkbox, viewGroup, false);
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
