package gl;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
public final class d implements s9.a {
    private final ConstraintLayout a;
    public final TextView b;
    public final TextView c;
    public final TextView d;
    public final LinearLayout e;
    public final ImageView f;
    public final TextView g;
    public final TextView h;
    public final TextView i;

    private d(ConstraintLayout constraintLayout, TextView textView, TextView textView2, TextView textView3, LinearLayout linearLayout, ImageView imageView, TextView textView4, TextView textView5, TextView textView6) {
        this.a = constraintLayout;
        this.b = textView;
        this.c = textView2;
        this.d = textView3;
        this.e = linearLayout;
        this.f = imageView;
        this.g = textView4;
        this.h = textView5;
        this.i = textView6;
    }

    public static d a(View view) {
        int i = zk.c.i;
        TextView textView = (TextView) s9.b.a(view, i);
        if (textView != null) {
            i = zk.c.K;
            TextView textView2 = (TextView) s9.b.a(view, i);
            if (textView2 != null) {
                i = zk.c.L;
                TextView textView3 = (TextView) s9.b.a(view, i);
                if (textView3 != null) {
                    i = zk.c.M;
                    LinearLayout linearLayout = (LinearLayout) s9.b.a(view, i);
                    if (linearLayout != null) {
                        i = zk.c.N;
                        ImageView imageView = (ImageView) s9.b.a(view, i);
                        if (imageView != null) {
                            i = zk.c.O;
                            TextView textView4 = (TextView) s9.b.a(view, i);
                            if (textView4 != null) {
                                i = zk.c.P;
                                TextView textView5 = (TextView) s9.b.a(view, i);
                                if (textView5 != null) {
                                    i = zk.c.Z;
                                    TextView textView6 = (TextView) s9.b.a(view, i);
                                    if (textView6 != null) {
                                        return new d((ConstraintLayout) view, textView, textView2, textView3, linearLayout, imageView, textView4, textView5, textView6);
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static d c(LayoutInflater layoutInflater) {
        return d(layoutInflater, null, false);
    }

    public static d d(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(zk.d.c, viewGroup, false);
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
