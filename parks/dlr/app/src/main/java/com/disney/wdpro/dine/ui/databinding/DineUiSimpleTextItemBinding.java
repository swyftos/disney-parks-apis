package com.disney.wdpro.dine.ui.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.disney.wdpro.dine.ui.R;
import com.disney.wdpro.dine.view.linkhelper.RichTextView;
import z9.a;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
public final class DineUiSimpleTextItemBinding implements a {
    private final RichTextView rootView;
    public final RichTextView text;

    private DineUiSimpleTextItemBinding(RichTextView richTextView, RichTextView richTextView2) {
        this.rootView = richTextView;
        this.text = richTextView2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static DineUiSimpleTextItemBinding bind(View view) {
        if (view == 0) {
            throw new NullPointerException("rootView");
        }
        RichTextView richTextView = (RichTextView) view;
        return new DineUiSimpleTextItemBinding(richTextView, richTextView);
    }

    public static DineUiSimpleTextItemBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static DineUiSimpleTextItemBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.dine_ui_simple_text_item, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public RichTextView getRoot() {
        return this.rootView;
    }
}
