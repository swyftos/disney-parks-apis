package p073x7;

import a2.a;
import a2.b;
import android.view.View;
import android.widget.TextView;
import jp.tokyodisneyresort.portalapp.R$id;

/* JADX INFO: renamed from: x7.y2, reason: case insensitive filesystem */
/* JADX INFO: compiled from: CustomPremierAccessPriceInfoBinding.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public final class C2171y2 implements a {
    private final View a;
    public final TextView b;
    public final TextView c;
    public final TextView d;

    private C2171y2(View view, TextView textView, TextView textView2, TextView textView3) {
        this.a = view;
        this.b = textView;
        this.c = textView2;
        this.d = textView3;
    }

    public static C2171y2 a(View view) {
        int i = R$id.price_description;
        TextView textView = (TextView) b.a(view, i);
        if (textView != null) {
            i = R$id.price_title;
            TextView textView2 = (TextView) b.a(view, i);
            if (textView2 != null) {
                i = R$id.price_value;
                TextView textView3 = (TextView) b.a(view, i);
                if (textView3 != null) {
                    return new C2171y2(view, textView, textView2, textView3);
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }
}
