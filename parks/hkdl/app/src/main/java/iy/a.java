package iy;

import android.view.View;
import android.widget.TextView;

/* JADX INFO: loaded from: hkdl-dex\classes8.dex */
public final class a implements s9.a {
    public final TextView oppDineCreateNewOrderCta;
    private final TextView rootView;

    private a(TextView textView, TextView textView2) {
        this.rootView = textView;
        this.oppDineCreateNewOrderCta = textView2;
    }

    public static a a(View view) {
        if (view == null) {
            throw new NullPointerException("rootView");
        }
        TextView textView = (TextView) view;
        return new a(textView, textView);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public TextView getRoot() {
        return this.rootView;
    }
}
