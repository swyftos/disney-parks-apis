package bs;

import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
public final class b implements s9.a {
    public final TextView olciMessageError;
    private final LinearLayout rootView;

    private b(LinearLayout linearLayout, TextView textView) {
        this.rootView = linearLayout;
        this.olciMessageError = textView;
    }

    public static b a(View view) {
        int i = xr.a.olci_message_error;
        TextView textView = (TextView) s9.b.a(view, i);
        if (textView != null) {
            return new b((LinearLayout) view, textView);
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public LinearLayout getRoot() {
        return this.rootView;
    }
}
