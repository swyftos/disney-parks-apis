package p256t7;

import Z1.a;
import Z1.b;
import android.view.View;
import android.widget.Button;
import android.widget.RelativeLayout;
import android.widget.TextView;
import jp.tokyodisneyresort.portalapp.R$id;

/* JADX INFO: compiled from: LayoutWebViewErrorBinding.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public final class G6 implements a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final RelativeLayout f52117a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final RelativeLayout f52118b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final TextView f52119c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Button f52120d;

    private G6(RelativeLayout relativeLayout, RelativeLayout relativeLayout2, TextView textView, Button button) {
        this.f52117a = relativeLayout;
        this.f52118b = relativeLayout2;
        this.f52119c = textView;
        this.f52120d = button;
    }

    public static G6 a(View view) {
        RelativeLayout relativeLayout = (RelativeLayout) view;
        int i10 = R$id.message;
        TextView textView = (TextView) b.a(view, i10);
        if (textView != null) {
            i10 = R$id.retry;
            Button button = (Button) b.a(view, i10);
            if (button != null) {
                return new G6(relativeLayout, relativeLayout, textView, button);
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i10)));
    }

    public RelativeLayout b() {
        return this.f52117a;
    }
}
