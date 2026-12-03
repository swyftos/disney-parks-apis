package p073x7;

import a2.a;
import a2.b;
import android.view.View;
import android.widget.Button;
import android.widget.RelativeLayout;
import android.widget.TextView;
import jp.tokyodisneyresort.portalapp.R$id;

/* JADX INFO: compiled from: LayoutWebViewErrorBinding.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public final class I6 implements a {
    private final RelativeLayout a;
    public final RelativeLayout b;
    public final TextView c;
    public final Button d;

    private I6(RelativeLayout relativeLayout, RelativeLayout relativeLayout2, TextView textView, Button button) {
        this.a = relativeLayout;
        this.b = relativeLayout2;
        this.c = textView;
        this.d = button;
    }

    public static I6 a(View view) {
        RelativeLayout relativeLayout = (RelativeLayout) view;
        int i = R$id.message;
        TextView textView = (TextView) b.a(view, i);
        if (textView != null) {
            i = R$id.retry;
            Button button = (Button) b.a(view, i);
            if (button != null) {
                return new I6(relativeLayout, relativeLayout, textView, button);
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public RelativeLayout b() {
        return this.a;
    }
}
