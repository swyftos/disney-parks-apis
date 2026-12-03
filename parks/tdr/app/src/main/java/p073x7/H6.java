package p073x7;

import a2.a;
import a2.b;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import jp.tokyodisneyresort.portalapp.R$id;

/* JADX INFO: compiled from: LayoutPassBottomBinding.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public final class H6 implements a {
    private final LinearLayout a;
    public final ImageView b;
    public final TextView c;
    public final TextView d;

    private H6(LinearLayout linearLayout, ImageView imageView, TextView textView, TextView textView2) {
        this.a = linearLayout;
        this.b = imageView;
        this.c = textView;
        this.d = textView2;
    }

    public static H6 a(View view) {
        int i = R$id.animation_icon;
        ImageView imageView = (ImageView) b.a(view, i);
        if (imageView != null) {
            i = R$id.notes_text;
            TextView textView = (TextView) b.a(view, i);
            if (textView != null) {
                i = R$id.page_count;
                TextView textView2 = (TextView) b.a(view, i);
                if (textView2 != null) {
                    return new H6((LinearLayout) view, imageView, textView, textView2);
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }
}
