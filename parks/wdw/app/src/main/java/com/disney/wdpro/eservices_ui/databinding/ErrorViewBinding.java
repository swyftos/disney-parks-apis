package com.disney.wdpro.eservices_ui.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.disney.wdpro.eservices_ui.R;
import com.disney.wdpro.support.views.GlueTextView;
import z9.a;
import z9.b;

/* JADX INFO: loaded from: classes36.dex */
public final class ErrorViewBinding implements a {
    public final RelativeLayout errorAction;
    public final TextView errorActionIcon;
    public final TextView errorActionMessage;
    public final GlueTextView errorMessage;
    public final RelativeLayout errorView;
    private final RelativeLayout rootView;

    private ErrorViewBinding(RelativeLayout relativeLayout, RelativeLayout relativeLayout2, TextView textView, TextView textView2, GlueTextView glueTextView, RelativeLayout relativeLayout3) {
        this.rootView = relativeLayout;
        this.errorAction = relativeLayout2;
        this.errorActionIcon = textView;
        this.errorActionMessage = textView2;
        this.errorMessage = glueTextView;
        this.errorView = relativeLayout3;
    }

    public static ErrorViewBinding bind(View view) {
        GlueTextView glueTextViewA;
        int i = R.id.error_action;
        RelativeLayout relativeLayout = (RelativeLayout) b.a(view, i);
        if (relativeLayout != null) {
            i = R.id.error_action_icon;
            TextView textView = (TextView) b.a(view, i);
            if (textView != null) {
                i = R.id.error_action_message;
                TextView textView2 = (TextView) b.a(view, i);
                if (textView2 != null && (glueTextViewA = b.a(view, (i = R.id.error_message))) != null) {
                    RelativeLayout relativeLayout2 = (RelativeLayout) view;
                    return new ErrorViewBinding(relativeLayout2, relativeLayout, textView, textView2, glueTextViewA, relativeLayout2);
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static ErrorViewBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static ErrorViewBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.error_view, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public RelativeLayout getRoot() {
        return this.rootView;
    }
}
