package b50;

import android.view.View;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.TextView;

/* JADX INFO: loaded from: hkdl-dex\classes9.dex */
public final class e implements s9.a {
    public final LinearLayout calendarErrorBlock;
    public final Button closeButton;
    public final TextView errorDescription;
    public final TextView errorTitle;
    private final LinearLayout rootView;
    public final Button tryAgainButton;

    private e(LinearLayout linearLayout, LinearLayout linearLayout2, Button button, TextView textView, TextView textView2, Button button2) {
        this.rootView = linearLayout;
        this.calendarErrorBlock = linearLayout2;
        this.closeButton = button;
        this.errorDescription = textView;
        this.errorTitle = textView2;
        this.tryAgainButton = button2;
    }

    public static e a(View view) {
        LinearLayout linearLayout = (LinearLayout) view;
        int i = b40.f.close_button;
        Button button = (Button) s9.b.a(view, i);
        if (button != null) {
            i = b40.f.error_description;
            TextView textView = (TextView) s9.b.a(view, i);
            if (textView != null) {
                i = b40.f.error_title;
                TextView textView2 = (TextView) s9.b.a(view, i);
                if (textView2 != null) {
                    i = b40.f.try_again_button;
                    Button button2 = (Button) s9.b.a(view, i);
                    if (button2 != null) {
                        return new e(linearLayout, linearLayout, button, textView, textView2, button2);
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public LinearLayout getRoot() {
        return this.rootView;
    }
}
