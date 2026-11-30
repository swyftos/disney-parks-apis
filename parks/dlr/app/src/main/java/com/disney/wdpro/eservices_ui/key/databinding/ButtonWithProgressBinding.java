package com.disney.wdpro.eservices_ui.key.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.disney.wdpro.eservices_ui.key.R;
import com.disney.wdpro.support.widget.ProgressWheel;
import z9.a;
import z9.b;

/* JADX INFO: loaded from: dlr-dex\classes34.dex */
public final class ButtonWithProgressBinding implements a {
    public final TextView button;
    public final ProgressWheel loaderInfo;
    private final View rootView;

    private ButtonWithProgressBinding(View view, TextView textView, ProgressWheel progressWheel) {
        this.rootView = view;
        this.button = textView;
        this.loaderInfo = progressWheel;
    }

    public static ButtonWithProgressBinding bind(View view) {
        ProgressWheel progressWheelA;
        int i = R.id.button;
        TextView textView = (TextView) b.a(view, i);
        if (textView == null || (progressWheelA = b.a(view, (i = R.id.loader_info))) == null) {
            throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
        }
        return new ButtonWithProgressBinding(view, textView, progressWheelA);
    }

    public static ButtonWithProgressBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        if (viewGroup == null) {
            throw new NullPointerException("parent");
        }
        layoutInflater.inflate(R.layout.button_with_progress, viewGroup);
        return bind(viewGroup);
    }

    public View getRoot() {
        return this.rootView;
    }
}
