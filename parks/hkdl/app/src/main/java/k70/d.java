package k70;

import android.content.Context;
import android.text.Spannable;
import android.text.SpannableStringBuilder;
import bp.m;
import com.google.common.base.i;
import j70.l;

/* JADX INFO: loaded from: hkdl-dex\classes9.dex */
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
        return c(this.context.getString(i), i2);
    }

    public d c(CharSequence charSequence, int i) {
        return d(charSequence, this.context.getString(i));
    }

    public d d(CharSequence charSequence, String str) {
        if (charSequence != null && charSequence.length() != 0) {
            if (this.builder.length() > 0) {
                this.builder.append((CharSequence) str);
            }
            this.builder.append(charSequence);
        }
        return this;
    }

    public d e(String str) {
        return c(str, l.word_plus_white_space);
    }

    public d f(int i) {
        return g(i, l.word_plus_white_space);
    }

    public d g(int i, int i2) {
        return c(m.a(this.context.getString(i)), i2);
    }

    public d h(int i) {
        return g(i, l.accessibility_label_separator);
    }

    public d i(int i, int i2) {
        return e(String.valueOf(i)).f(l.cb_accessibility_of_suffix).e(String.valueOf(i2));
    }

    public d j(int i) {
        return b(i, l.accessibility_label_separator);
    }

    public d k(Spannable spannable) {
        return c(spannable, l.accessibility_label_separator);
    }

    public d l(String str) {
        return c(str, l.accessibility_label_separator);
    }

    @Deprecated
    public String m() {
        return this.builder.toString();
    }

    public d n(String str) {
        return e(i.i(this.context.getString(l.word_plus_white_space)).g(str.split(this.context.getString(l.letter_split))));
    }

    public CharSequence o() {
        return this.builder;
    }

    public String toString() {
        return this.builder.toString();
    }
}
