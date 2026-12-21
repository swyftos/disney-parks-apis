package p256t7;

import Z1.a;
import Z1.b;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import jp.tokyodisneyresort.portalapp.R$id;

/* JADX INFO: compiled from: LayoutPassBottomBinding.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public final class F6 implements a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final LinearLayout f52089a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ImageView f52090b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final TextView f52091c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final TextView f52092d;

    private F6(LinearLayout linearLayout, ImageView imageView, TextView textView, TextView textView2) {
        this.f52089a = linearLayout;
        this.f52090b = imageView;
        this.f52091c = textView;
        this.f52092d = textView2;
    }

    public static F6 a(View view) {
        int i10 = R$id.animation_icon;
        ImageView imageView = (ImageView) b.a(view, i10);
        if (imageView != null) {
            i10 = R$id.notes_text;
            TextView textView = (TextView) b.a(view, i10);
            if (textView != null) {
                i10 = R$id.page_count;
                TextView textView2 = (TextView) b.a(view, i10);
                if (textView2 != null) {
                    return new F6((LinearLayout) view, imageView, textView, textView2);
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i10)));
    }
}
