package yp;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import androidx.constraintlayout.widget.ConstraintLayout;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
public final class m implements s9.a {
    public final View dividerView;
    public final Button doneButton;
    public final d errorLayout;
    private final ConstraintLayout rootView;

    private m(ConstraintLayout constraintLayout, View view, Button button, d dVar) {
        this.rootView = constraintLayout;
        this.dividerView = view;
        this.doneButton = button;
        this.errorLayout = dVar;
    }

    public static m a(View view) {
        View viewA;
        int i = op.d.dividerView;
        View viewA2 = s9.b.a(view, i);
        if (viewA2 != null) {
            i = op.d.doneButton;
            Button button = (Button) s9.b.a(view, i);
            if (button != null && (viewA = s9.b.a(view, (i = op.d.errorLayout))) != null) {
                return new m((ConstraintLayout) view, viewA2, button, d.a(viewA));
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static m c(LayoutInflater layoutInflater) {
        return d(layoutInflater, null, false);
    }

    public static m d(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(op.e.pre_check_in_error_fragment, viewGroup, false);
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
