package com.disney.wdpro.ticketsandpasses.ui.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.disney.wdpro.ticketsandpasses.ui.R;
import z9.a;
import z9.b;

/* JADX INFO: loaded from: dlr-dex\classes28.dex */
public final class IncludeDeleteConfirmationViewBinding implements a {
    public final TextView cancelDeleteText;
    public final RelativeLayout deleteCancel;
    public final RelativeLayout deleteConfirm;
    public final RelativeLayout deleteConfirmationButtonDrawer;
    public final LinearLayout deleteConfirmationButtons;
    public final TextView ivCancelBtn;
    public final TextView ivEditBtn;
    private final RelativeLayout rootView;
    public final TextView textCancel;
    public final TextView textEdit;

    private IncludeDeleteConfirmationViewBinding(RelativeLayout relativeLayout, TextView textView, RelativeLayout relativeLayout2, RelativeLayout relativeLayout3, RelativeLayout relativeLayout4, LinearLayout linearLayout, TextView textView2, TextView textView3, TextView textView4, TextView textView5) {
        this.rootView = relativeLayout;
        this.cancelDeleteText = textView;
        this.deleteCancel = relativeLayout2;
        this.deleteConfirm = relativeLayout3;
        this.deleteConfirmationButtonDrawer = relativeLayout4;
        this.deleteConfirmationButtons = linearLayout;
        this.ivCancelBtn = textView2;
        this.ivEditBtn = textView3;
        this.textCancel = textView4;
        this.textEdit = textView5;
    }

    public static IncludeDeleteConfirmationViewBinding bind(View view) {
        int i = R.id.cancel_delete_text;
        TextView textView = (TextView) b.a(view, i);
        if (textView != null) {
            i = R.id.delete_cancel;
            RelativeLayout relativeLayout = (RelativeLayout) b.a(view, i);
            if (relativeLayout != null) {
                i = R.id.delete_confirm;
                RelativeLayout relativeLayout2 = (RelativeLayout) b.a(view, i);
                if (relativeLayout2 != null) {
                    RelativeLayout relativeLayout3 = (RelativeLayout) view;
                    i = R.id.delete_confirmation_buttons;
                    LinearLayout linearLayout = (LinearLayout) b.a(view, i);
                    if (linearLayout != null) {
                        i = R.id.iv_cancel_btn;
                        TextView textView2 = (TextView) b.a(view, i);
                        if (textView2 != null) {
                            i = R.id.iv_edit_btn;
                            TextView textView3 = (TextView) b.a(view, i);
                            if (textView3 != null) {
                                i = R.id.text_cancel;
                                TextView textView4 = (TextView) b.a(view, i);
                                if (textView4 != null) {
                                    i = R.id.text_edit;
                                    TextView textView5 = (TextView) b.a(view, i);
                                    if (textView5 != null) {
                                        return new IncludeDeleteConfirmationViewBinding(relativeLayout3, textView, relativeLayout, relativeLayout2, relativeLayout3, linearLayout, textView2, textView3, textView4, textView5);
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static IncludeDeleteConfirmationViewBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static IncludeDeleteConfirmationViewBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.include_delete_confirmation_view, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public RelativeLayout getRoot() {
        return this.rootView;
    }
}
