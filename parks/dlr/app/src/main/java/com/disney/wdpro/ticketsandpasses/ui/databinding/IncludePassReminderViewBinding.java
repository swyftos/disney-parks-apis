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
public final class IncludePassReminderViewBinding implements a {
    public final TextView closePassReminder;
    public final RelativeLayout layoutCloseButton;
    public final LinearLayout layoutTxtPassRemainder;
    private final LinearLayout rootView;
    public final RelativeLayout ticketsAndPassesPassReminder;
    public final TextView txtPassRemainderDetail;
    public final TextView txtPassRemainderTitle;

    private IncludePassReminderViewBinding(LinearLayout linearLayout, TextView textView, RelativeLayout relativeLayout, LinearLayout linearLayout2, RelativeLayout relativeLayout2, TextView textView2, TextView textView3) {
        this.rootView = linearLayout;
        this.closePassReminder = textView;
        this.layoutCloseButton = relativeLayout;
        this.layoutTxtPassRemainder = linearLayout2;
        this.ticketsAndPassesPassReminder = relativeLayout2;
        this.txtPassRemainderDetail = textView2;
        this.txtPassRemainderTitle = textView3;
    }

    public static IncludePassReminderViewBinding bind(View view) {
        int i = R.id.close_pass_reminder;
        TextView textView = (TextView) b.a(view, i);
        if (textView != null) {
            i = R.id.layout_close_button;
            RelativeLayout relativeLayout = (RelativeLayout) b.a(view, i);
            if (relativeLayout != null) {
                i = R.id.layout_txt_pass_remainder;
                LinearLayout linearLayout = (LinearLayout) b.a(view, i);
                if (linearLayout != null) {
                    i = R.id.tickets_and_passes_pass_reminder;
                    RelativeLayout relativeLayout2 = (RelativeLayout) b.a(view, i);
                    if (relativeLayout2 != null) {
                        i = R.id.txt_pass_remainder_detail;
                        TextView textView2 = (TextView) b.a(view, i);
                        if (textView2 != null) {
                            i = R.id.txt_pass_remainder_title;
                            TextView textView3 = (TextView) b.a(view, i);
                            if (textView3 != null) {
                                return new IncludePassReminderViewBinding((LinearLayout) view, textView, relativeLayout, linearLayout, relativeLayout2, textView2, textView3);
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static IncludePassReminderViewBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static IncludePassReminderViewBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.include_pass_reminder_view, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public LinearLayout getRoot() {
        return this.rootView;
    }
}
