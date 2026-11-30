package com.disney.wdpro.support.accessibility;

import android.content.Context;
import android.text.Spannable;
import android.text.SpannableStringBuilder;
import android.text.Spanned;
import com.disney.wdpro.commons.utils.m;
import h70.l;

/* JADX INFO: loaded from: dlr-dex\classes26.dex */
public class d {
    private SpannableStringBuilder builder = new SpannableStringBuilder();
    private final Context context;

    public d(Context context) {
        this.context = context;
    }

    public d a(int i) {
        return b(i, l.word_plus_white_space);
    }

    public d b(int i, int i2) {
        return d(this.context.getString(i), i2);
    }

    public d c(Spanned spanned) {
        return d(spanned, l.word_plus_white_space);
    }

    public d d(CharSequence charSequence, int i) {
        return e(charSequence, this.context.getString(i));
    }

    public d e(CharSequence charSequence, String str) {
        if (charSequence != null && charSequence.length() != 0) {
            if (this.builder.length() > 0) {
                this.builder.append((CharSequence) str);
            }
            this.builder.append(charSequence);
        }
        return this;
    }

    public d f(String str) {
        return d(str, l.word_plus_white_space);
    }

    public d g(int i) {
        return h(i, l.word_plus_white_space);
    }

    public d h(int i, int i2) {
        return d(m.a(this.context.getString(i)), i2);
    }

    public d i(int i) {
        return h(i, l.accessibility_label_separator);
    }

    public d j(int i, int i2) {
        return f(String.valueOf(i)).g(l.cb_accessibility_of_suffix).f(String.valueOf(i2));
    }

    public d k(int i) {
        return b(i, l.accessibility_label_separator);
    }

    public d l(Spannable spannable) {
        return d(spannable, l.accessibility_label_separator);
    }

    public d m(String str) {
        return d(str, l.accessibility_label_separator);
    }

    @Deprecated
    public String n() {
        return this.builder.toString();
    }

    public d o(String str) {
        return f(com.google.common.base.l.k(this.context.getString(l.word_plus_white_space)).i(str.split(this.context.getString(l.letter_split))));
    }

    public CharSequence p() {
        return this.builder;
    }

    public String toString() {
        return this.builder.toString();
    }
}
