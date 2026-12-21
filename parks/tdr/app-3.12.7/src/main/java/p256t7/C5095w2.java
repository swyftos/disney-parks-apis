package p256t7;

import Z1.a;
import Z1.b;
import android.view.View;
import android.widget.TextView;
import jp.tokyodisneyresort.portalapp.R$id;

/* JADX INFO: renamed from: t7.w2, reason: case insensitive filesystem */
/* JADX INFO: compiled from: CustomPremierAccessPriceInfoBinding.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public final class C5095w2 implements a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final View f54280a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final TextView f54281b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final TextView f54282c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final TextView f54283d;

    private C5095w2(View view, TextView textView, TextView textView2, TextView textView3) {
        this.f54280a = view;
        this.f54281b = textView;
        this.f54282c = textView2;
        this.f54283d = textView3;
    }

    public static C5095w2 a(View view) {
        int i10 = R$id.price_description;
        TextView textView = (TextView) b.a(view, i10);
        if (textView != null) {
            i10 = R$id.price_title;
            TextView textView2 = (TextView) b.a(view, i10);
            if (textView2 != null) {
                i10 = R$id.price_value;
                TextView textView3 = (TextView) b.a(view, i10);
                if (textView3 != null) {
                    return new C5095w2(view, textView, textView2, textView3);
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i10)));
    }
}
