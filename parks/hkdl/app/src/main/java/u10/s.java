package u10;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import w00.m6;

/* JADX INFO: loaded from: hkdl-dex\classes8.dex */
public final class s implements s9.a {
    private final TextView rootView;
    public final TextView txtElement;

    private s(TextView textView, TextView textView2) {
        this.rootView = textView;
        this.txtElement = textView2;
    }

    public static s a(View view) {
        if (view == null) {
            throw new NullPointerException("rootView");
        }
        TextView textView = (TextView) view;
        return new s(textView, textView);
    }

    public static s c(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(m6.privacy_and_legal_element, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return a(viewInflate);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public TextView getRoot() {
        return this.rootView;
    }
}
