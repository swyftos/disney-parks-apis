package yp;

import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.disney.wdpro.support.widget.ProgressWheel;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
public final class g implements s9.a {
    public final TextView loadingDescriptionTextView;
    public final LinearLayout loadingLinearLayout;
    public final ProgressWheel loadingProgressWheel;
    private final LinearLayout rootView;

    private g(LinearLayout linearLayout, TextView textView, LinearLayout linearLayout2, ProgressWheel progressWheel) {
        this.rootView = linearLayout;
        this.loadingDescriptionTextView = textView;
        this.loadingLinearLayout = linearLayout2;
        this.loadingProgressWheel = progressWheel;
    }

    public static g a(View view) {
        int i = op.d.loadingDescriptionTextView;
        TextView textView = (TextView) s9.b.a(view, i);
        if (textView != null) {
            LinearLayout linearLayout = (LinearLayout) view;
            int i2 = op.d.loadingProgressWheel;
            ProgressWheel progressWheelA = s9.b.a(view, i2);
            if (progressWheelA != null) {
                return new g(linearLayout, textView, linearLayout, progressWheelA);
            }
            i = i2;
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public LinearLayout getRoot() {
        return this.rootView;
    }
}
