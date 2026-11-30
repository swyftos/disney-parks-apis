package iy;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;

/* JADX INFO: loaded from: hkdl-dex\classes8.dex */
public final class f implements s9.a {
    public final LinearLayout oppDineErrorMessageView;
    public final TextView oppErrorViewDinningIcon;
    public final TextView oppErrorViewHeaderText;
    public final TextView oppErrorViewMessage;
    public final TextView oppErrorViewRetryButton;
    public final TextView oppErrorViewWarningIcon;
    private final LinearLayout rootView;

    private f(LinearLayout linearLayout, LinearLayout linearLayout2, TextView textView, TextView textView2, TextView textView3, TextView textView4, TextView textView5) {
        this.rootView = linearLayout;
        this.oppDineErrorMessageView = linearLayout2;
        this.oppErrorViewDinningIcon = textView;
        this.oppErrorViewHeaderText = textView2;
        this.oppErrorViewMessage = textView3;
        this.oppErrorViewRetryButton = textView4;
        this.oppErrorViewWarningIcon = textView5;
    }

    public static f a(View view) {
        LinearLayout linearLayout = (LinearLayout) view;
        int i = rx.f.opp_error_view_dinning_icon;
        TextView textView = (TextView) s9.b.a(view, i);
        if (textView != null) {
            i = rx.f.opp_error_view_header_text;
            TextView textView2 = (TextView) s9.b.a(view, i);
            if (textView2 != null) {
                i = rx.f.opp_error_view_message;
                TextView textView3 = (TextView) s9.b.a(view, i);
                if (textView3 != null) {
                    i = rx.f.opp_error_view_retry_button;
                    TextView textView4 = (TextView) s9.b.a(view, i);
                    if (textView4 != null) {
                        i = rx.f.opp_error_view_warning_icon;
                        TextView textView5 = (TextView) s9.b.a(view, i);
                        if (textView5 != null) {
                            return new f(linearLayout, linearLayout, textView, textView2, textView3, textView4, textView5);
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static f c(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(rx.h.opp_dine_error_message_view, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return a(viewInflate);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public LinearLayout getRoot() {
        return this.rootView;
    }
}
