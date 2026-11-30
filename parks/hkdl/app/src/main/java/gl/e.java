package gl;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.disney.hkdluilib.view.imagecard.ImageCardListView;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
public final class e implements s9.a {
    private final LinearLayout a;
    public final ImageCardListView b;
    public final ImageView c;
    public final TextView d;
    public final View e;
    public final TextView f;
    public final TextView g;
    public final TextView h;
    public final TextView i;

    private e(LinearLayout linearLayout, ImageCardListView imageCardListView, ImageView imageView, TextView textView, View view, TextView textView2, TextView textView3, TextView textView4, TextView textView5) {
        this.a = linearLayout;
        this.b = imageCardListView;
        this.c = imageView;
        this.d = textView;
        this.e = view;
        this.f = textView2;
        this.g = textView3;
        this.h = textView4;
        this.i = textView5;
    }

    public static e a(View view) {
        View viewA;
        int i = zk.c.p;
        ImageCardListView imageCardListViewA = s9.b.a(view, i);
        if (imageCardListViewA != null) {
            i = zk.c.q;
            ImageView imageView = (ImageView) s9.b.a(view, i);
            if (imageView != null) {
                i = zk.c.f0;
                TextView textView = (TextView) s9.b.a(view, i);
                if (textView != null && (viewA = s9.b.a(view, (i = zk.c.k0))) != null) {
                    i = zk.c.m0;
                    TextView textView2 = (TextView) s9.b.a(view, i);
                    if (textView2 != null) {
                        i = zk.c.n0;
                        TextView textView3 = (TextView) s9.b.a(view, i);
                        if (textView3 != null) {
                            i = zk.c.q0;
                            TextView textView4 = (TextView) s9.b.a(view, i);
                            if (textView4 != null) {
                                i = zk.c.r0;
                                TextView textView5 = (TextView) s9.b.a(view, i);
                                if (textView5 != null) {
                                    return new e((LinearLayout) view, imageCardListViewA, imageView, textView, viewA, textView2, textView3, textView4, textView5);
                                }
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static e c(LayoutInflater layoutInflater) {
        return d(layoutInflater, null, false);
    }

    public static e d(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(zk.d.d, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return a(viewInflate);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public LinearLayout getRoot() {
        return this.a;
    }
}
