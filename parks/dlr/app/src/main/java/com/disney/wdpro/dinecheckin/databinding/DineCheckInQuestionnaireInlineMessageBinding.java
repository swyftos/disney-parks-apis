package com.disney.wdpro.dinecheckin.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import com.disney.wdpro.dinecheckin.R;
import z9.a;
import z9.b;

/* JADX INFO: loaded from: dlr-dex\classes33.dex */
public final class DineCheckInQuestionnaireInlineMessageBinding implements a {
    public final View bottomDivider;
    public final ImageView disclaimerIcon;
    public final TextView disclaimerText;
    private final View rootView;
    public final View upperDivider;

    private DineCheckInQuestionnaireInlineMessageBinding(View view, View view2, ImageView imageView, TextView textView, View view3) {
        this.rootView = view;
        this.bottomDivider = view2;
        this.disclaimerIcon = imageView;
        this.disclaimerText = textView;
        this.upperDivider = view3;
    }

    public static DineCheckInQuestionnaireInlineMessageBinding bind(View view) {
        View viewA;
        int i = R.id.bottomDivider;
        View viewA2 = b.a(view, i);
        if (viewA2 != null) {
            i = R.id.disclaimerIcon;
            ImageView imageView = (ImageView) b.a(view, i);
            if (imageView != null) {
                i = R.id.disclaimerText;
                TextView textView = (TextView) b.a(view, i);
                if (textView != null && (viewA = b.a(view, (i = R.id.upperDivider))) != null) {
                    return new DineCheckInQuestionnaireInlineMessageBinding(view, viewA2, imageView, textView, viewA);
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static DineCheckInQuestionnaireInlineMessageBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        if (viewGroup == null) {
            throw new NullPointerException("parent");
        }
        layoutInflater.inflate(R.layout.dine_check_in_questionnaire_inline_message, viewGroup);
        return bind(viewGroup);
    }

    public View getRoot() {
        return this.rootView;
    }
}
