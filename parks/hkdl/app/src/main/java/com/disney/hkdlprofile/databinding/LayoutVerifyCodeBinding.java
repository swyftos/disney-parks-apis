package com.disney.hkdlprofile.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.disney.hkdlprofile.R;
import s9.a;
import s9.b;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
public final class LayoutVerifyCodeBinding implements a {
    public final EditText etCode1;
    public final EditText etCode2;
    public final EditText etCode3;
    public final EditText etCode4;
    public final EditText etCode5;
    public final EditText etCode6;
    public final LinearLayout layoutAlert;
    private final View rootView;
    public final View stateIndicator1;
    public final View stateIndicator2;
    public final View stateIndicator3;
    public final View stateIndicator4;
    public final View stateIndicator5;
    public final View stateIndicator6;
    public final TextView tvCannotReceivePin;
    public final TextView tvDesc;
    public final TextView tvError;
    public final TextView tvResend;
    public final TextView tvTitle;

    private LayoutVerifyCodeBinding(View view, EditText editText, EditText editText2, EditText editText3, EditText editText4, EditText editText5, EditText editText6, LinearLayout linearLayout, View view2, View view3, View view4, View view5, View view6, View view7, TextView textView, TextView textView2, TextView textView3, TextView textView4, TextView textView5) {
        this.rootView = view;
        this.etCode1 = editText;
        this.etCode2 = editText2;
        this.etCode3 = editText3;
        this.etCode4 = editText4;
        this.etCode5 = editText5;
        this.etCode6 = editText6;
        this.layoutAlert = linearLayout;
        this.stateIndicator1 = view2;
        this.stateIndicator2 = view3;
        this.stateIndicator3 = view4;
        this.stateIndicator4 = view5;
        this.stateIndicator5 = view6;
        this.stateIndicator6 = view7;
        this.tvCannotReceivePin = textView;
        this.tvDesc = textView2;
        this.tvError = textView3;
        this.tvResend = textView4;
        this.tvTitle = textView5;
    }

    public static LayoutVerifyCodeBinding bind(View view) {
        View viewA;
        View viewA2;
        View viewA3;
        View viewA4;
        View viewA5;
        View viewA6;
        int i = R.id.et_code1;
        EditText editText = (EditText) b.a(view, i);
        if (editText != null) {
            i = R.id.et_code2;
            EditText editText2 = (EditText) b.a(view, i);
            if (editText2 != null) {
                i = R.id.et_code3;
                EditText editText3 = (EditText) b.a(view, i);
                if (editText3 != null) {
                    i = R.id.et_code4;
                    EditText editText4 = (EditText) b.a(view, i);
                    if (editText4 != null) {
                        i = R.id.et_code5;
                        EditText editText5 = (EditText) b.a(view, i);
                        if (editText5 != null) {
                            i = R.id.et_code6;
                            EditText editText6 = (EditText) b.a(view, i);
                            if (editText6 != null) {
                                i = R.id.layout_alert;
                                LinearLayout linearLayout = (LinearLayout) b.a(view, i);
                                if (linearLayout != null && (viewA = b.a(view, (i = R.id.state_indicator_1))) != null && (viewA2 = b.a(view, (i = R.id.state_indicator_2))) != null && (viewA3 = b.a(view, (i = R.id.state_indicator_3))) != null && (viewA4 = b.a(view, (i = R.id.state_indicator_4))) != null && (viewA5 = b.a(view, (i = R.id.state_indicator_5))) != null && (viewA6 = b.a(view, (i = R.id.state_indicator_6))) != null) {
                                    i = R.id.tv_cannot_receive_pin;
                                    TextView textView = (TextView) b.a(view, i);
                                    if (textView != null) {
                                        i = R.id.tv_desc;
                                        TextView textView2 = (TextView) b.a(view, i);
                                        if (textView2 != null) {
                                            i = R.id.tv_error;
                                            TextView textView3 = (TextView) b.a(view, i);
                                            if (textView3 != null) {
                                                i = R.id.tv_resend;
                                                TextView textView4 = (TextView) b.a(view, i);
                                                if (textView4 != null) {
                                                    i = R.id.tv_title;
                                                    TextView textView5 = (TextView) b.a(view, i);
                                                    if (textView5 != null) {
                                                        return new LayoutVerifyCodeBinding(view, editText, editText2, editText3, editText4, editText5, editText6, linearLayout, viewA, viewA2, viewA3, viewA4, viewA5, viewA6, textView, textView2, textView3, textView4, textView5);
                                                    }
                                                }
                                            }
                                        }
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

    public static LayoutVerifyCodeBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        if (viewGroup == null) {
            throw new NullPointerException("parent");
        }
        layoutInflater.inflate(R.layout.layout_verify_code, viewGroup);
        return bind(viewGroup);
    }

    public View getRoot() {
        return this.rootView;
    }
}
