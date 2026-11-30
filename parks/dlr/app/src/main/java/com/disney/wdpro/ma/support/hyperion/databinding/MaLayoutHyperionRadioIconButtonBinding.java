package com.disney.wdpro.ma.support.hyperion.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.constraintlayout.helper.widget.Flow;
import com.disney.wdpro.ma.support.assets.view.MAAssetView;
import com.disney.wdpro.ma.support.hyperion.R;
import com.disney.wdpro.ma.support.hyperion.button.MAHyperionRadioButton;
import z9.a;
import z9.b;

/* JADX INFO: loaded from: dlr-dex\classes16.dex */
public final class MaLayoutHyperionRadioIconButtonBinding implements a {
    public final Flow flowHelper;
    public final MAAssetView maIcon;
    public final TextView maMessageText;
    public final MAHyperionRadioButton maRadioBtn;
    public final TextView maText;
    private final View rootView;

    private MaLayoutHyperionRadioIconButtonBinding(View view, Flow flow, MAAssetView mAAssetView, TextView textView, MAHyperionRadioButton mAHyperionRadioButton, TextView textView2) {
        this.rootView = view;
        this.flowHelper = flow;
        this.maIcon = mAAssetView;
        this.maMessageText = textView;
        this.maRadioBtn = mAHyperionRadioButton;
        this.maText = textView2;
    }

    public static MaLayoutHyperionRadioIconButtonBinding bind(View view) {
        MAAssetView mAAssetViewA;
        int i = R.id.flowHelper;
        Flow flowA = b.a(view, i);
        if (flowA != null && (mAAssetViewA = b.a(view, (i = R.id.ma_icon))) != null) {
            i = R.id.ma_message_text;
            TextView textView = (TextView) b.a(view, i);
            if (textView != null) {
                i = R.id.ma_radio_btn;
                MAHyperionRadioButton mAHyperionRadioButton = (MAHyperionRadioButton) b.a(view, i);
                if (mAHyperionRadioButton != null) {
                    i = R.id.ma_text;
                    TextView textView2 = (TextView) b.a(view, i);
                    if (textView2 != null) {
                        return new MaLayoutHyperionRadioIconButtonBinding(view, flowA, mAAssetViewA, textView, mAHyperionRadioButton, textView2);
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static MaLayoutHyperionRadioIconButtonBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        if (viewGroup == null) {
            throw new NullPointerException("parent");
        }
        layoutInflater.inflate(R.layout.ma_layout_hyperion_radio_icon_button, viewGroup);
        return bind(viewGroup);
    }

    public View getRoot() {
        return this.rootView;
    }
}
