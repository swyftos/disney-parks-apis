package gl;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.disney.wdpro.support.views.HyperionButton;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
public final class g implements s9.a {
    private final ConstraintLayout a;
    public final TextView b;
    public final HyperionButton c;
    public final TextView d;
    public final ImageView e;
    public final TextView f;
    public final ConstraintLayout g;

    private g(ConstraintLayout constraintLayout, TextView textView, HyperionButton hyperionButton, TextView textView2, ImageView imageView, TextView textView3, ConstraintLayout constraintLayout2) {
        this.a = constraintLayout;
        this.b = textView;
        this.c = hyperionButton;
        this.d = textView2;
        this.e = imageView;
        this.f = textView3;
        this.g = constraintLayout2;
    }

    public static g a(View view) {
        HyperionButton hyperionButtonA;
        ConstraintLayout constraintLayoutA;
        int i = zk.c.e;
        TextView textView = (TextView) s9.b.a(view, i);
        if (textView != null && (hyperionButtonA = s9.b.a(view, (i = zk.c.j))) != null) {
            i = zk.c.l;
            TextView textView2 = (TextView) s9.b.a(view, i);
            if (textView2 != null) {
                i = zk.c.r;
                ImageView imageView = (ImageView) s9.b.a(view, i);
                if (imageView != null) {
                    i = zk.c.I;
                    TextView textView3 = (TextView) s9.b.a(view, i);
                    if (textView3 != null && (constraintLayoutA = s9.b.a(view, (i = zk.c.e0))) != null) {
                        return new g((ConstraintLayout) view, textView, hyperionButtonA, textView2, imageView, textView3, constraintLayoutA);
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static g c(LayoutInflater layoutInflater) {
        return d(layoutInflater, null, false);
    }

    public static g d(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(zk.d.f, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return a(viewInflate);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public ConstraintLayout getRoot() {
        return this.a;
    }
}
