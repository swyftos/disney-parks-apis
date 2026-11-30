package com.disney.wdpro.eservices_ui.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.appcompat.widget.AppCompatTextView;
import com.disney.wdpro.eservices_ui.R;
import z9.a;

/* JADX INFO: loaded from: classes36.dex */
public final class ResortContentTabItemBinding implements a {
    private final AppCompatTextView rootView;

    private ResortContentTabItemBinding(AppCompatTextView appCompatTextView) {
        this.rootView = appCompatTextView;
    }

    public static ResortContentTabItemBinding bind(View view) {
        if (view != null) {
            return new ResortContentTabItemBinding((AppCompatTextView) view);
        }
        throw new NullPointerException("rootView");
    }

    public static ResortContentTabItemBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static ResortContentTabItemBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.resort_content_tab_item, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public AppCompatTextView getRoot() {
        return this.rootView;
    }
}
