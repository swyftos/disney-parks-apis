package com.disney.wdpro.message_center.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.disney.wdpro.message_center.R;
import com.disney.wdpro.support.widget.ProgressWheel;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
public final class MessageListFooterBinding implements ViewBinding {
    public final TextView loadingTextView;
    public final LinearLayout messageFooterDisplayDurationLayout;
    public final LinearLayout messageListFooterLayout;
    public final ProgressWheel messagesFooterLoader;
    private final LinearLayout rootView;

    private MessageListFooterBinding(LinearLayout linearLayout, TextView textView, LinearLayout linearLayout2, LinearLayout linearLayout3, ProgressWheel progressWheel) {
        this.rootView = linearLayout;
        this.loadingTextView = textView;
        this.messageFooterDisplayDurationLayout = linearLayout2;
        this.messageListFooterLayout = linearLayout3;
        this.messagesFooterLoader = progressWheel;
    }

    public static MessageListFooterBinding bind(View view) {
        int i = R.id.loading_text_view;
        TextView textView = (TextView) ViewBindings.findChildViewById(view, i);
        if (textView != null) {
            i = R.id.message_footer_display_duration_layout;
            LinearLayout linearLayout = (LinearLayout) ViewBindings.findChildViewById(view, i);
            if (linearLayout != null) {
                LinearLayout linearLayout2 = (LinearLayout) view;
                i = R.id.messages_footer_loader;
                ProgressWheel progressWheel = (ProgressWheel) ViewBindings.findChildViewById(view, i);
                if (progressWheel != null) {
                    return new MessageListFooterBinding(linearLayout2, textView, linearLayout, linearLayout2, progressWheel);
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static MessageListFooterBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static MessageListFooterBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.message_list_footer, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    @Override // androidx.viewbinding.ViewBinding
    public LinearLayout getRoot() {
        return this.rootView;
    }
}
