package u10;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import w00.k6;
import w00.m6;

/* JADX INFO: loaded from: hkdl-dex\classes8.dex */
public final class q implements s9.a {
    public final TextView keyTextView;
    private final LinearLayout rootView;
    public final TextView valueTextView;

    private q(LinearLayout linearLayout, TextView textView, TextView textView2) {
        this.rootView = linearLayout;
        this.keyTextView = textView;
        this.valueTextView = textView2;
    }

    public static q a(View view) {
        int i = k6.keyTextView;
        TextView textView = (TextView) s9.b.a(view, i);
        if (textView != null) {
            i = k6.valueTextView;
            TextView textView2 = (TextView) s9.b.a(view, i);
            if (textView2 != null) {
                return new q((LinearLayout) view, textView, textView2);
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static q c(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(m6.item_debug_remote_configuration, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return a(viewInflate);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public LinearLayout getRoot() {
        return this.rootView;
    }
}
