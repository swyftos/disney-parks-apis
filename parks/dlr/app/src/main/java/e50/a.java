package e50;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import c50.j;
import c50.k;

/* JADX INFO: loaded from: classes22.dex */
public final class a implements z9.a {
    public final Button qrDialogButton;
    public final TextView qrDialogMessage;
    public final TextView qrDialogTitle;
    private final ConstraintLayout rootView;

    private a(ConstraintLayout constraintLayout, Button button, TextView textView, TextView textView2) {
        this.rootView = constraintLayout;
        this.qrDialogButton = button;
        this.qrDialogMessage = textView;
        this.qrDialogTitle = textView2;
    }

    public static a a(View view) {
        int i = j.qr_dialog_button;
        Button button = (Button) z9.b.a(view, i);
        if (button != null) {
            i = j.qr_dialog_message;
            TextView textView = (TextView) z9.b.a(view, i);
            if (textView != null) {
                i = j.qr_dialog_title;
                TextView textView2 = (TextView) z9.b.a(view, i);
                if (textView2 != null) {
                    return new a((ConstraintLayout) view, button, textView, textView2);
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static a c(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(k.dialog_bottom_error_message, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return a(viewInflate);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public ConstraintLayout getRoot() {
        return this.rootView;
    }
}
