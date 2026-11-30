package gl;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import androidx.recyclerview.widget.RecyclerView;
import androidx.swiperefreshlayout.widget.SwipeRefreshLayout;
import com.disney.hkdlcore.views.components.HKDLToolbar;
import com.disney.hkdluilib.view.styletextview.StyleTextView;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
public final class a implements s9.a {
    private final LinearLayout a;
    public final View b;
    public final FrameLayout c;
    public final RecyclerView d;
    public final SwipeRefreshLayout e;
    public final StyleTextView f;
    public final HKDLToolbar g;

    private a(LinearLayout linearLayout, View view, FrameLayout frameLayout, RecyclerView recyclerView, SwipeRefreshLayout swipeRefreshLayout, StyleTextView styleTextView, HKDLToolbar hKDLToolbar) {
        this.a = linearLayout;
        this.b = view;
        this.c = frameLayout;
        this.d = recyclerView;
        this.e = swipeRefreshLayout;
        this.f = styleTextView;
        this.g = hKDLToolbar;
    }

    public static a a(View view) {
        RecyclerView recyclerViewA;
        SwipeRefreshLayout swipeRefreshLayoutA;
        StyleTextView styleTextViewA;
        int i = zk.c.m;
        View viewA = s9.b.a(view, i);
        if (viewA != null) {
            i = zk.c.z;
            FrameLayout frameLayout = (FrameLayout) s9.b.a(view, i);
            if (frameLayout != null && (recyclerViewA = s9.b.a(view, (i = zk.c.a0))) != null && (swipeRefreshLayoutA = s9.b.a(view, (i = zk.c.b0))) != null && (styleTextViewA = s9.b.a(view, (i = zk.c.g0))) != null) {
                i = zk.c.i0;
                HKDLToolbar hKDLToolbar = (HKDLToolbar) s9.b.a(view, i);
                if (hKDLToolbar != null) {
                    return new a((LinearLayout) view, viewA, frameLayout, recyclerViewA, swipeRefreshLayoutA, styleTextViewA, hKDLToolbar);
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static a c(LayoutInflater layoutInflater) {
        return d(layoutInflater, null, false);
    }

    public static a d(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(zk.d.a, viewGroup, false);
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
