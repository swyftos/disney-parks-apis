package com.disney.wdpro.support.accessibility;

import android.content.Context;
import android.text.Spannable;
import android.text.SpannableStringBuilder;
import android.text.Spanned;
import com.disney.wdpro.support.R;
import com.google.common.base.Joiner;

/* JADX INFO: loaded from: aulani-dex\classes5.dex */
public class ContentDescriptionBuilder {
    private SpannableStringBuilder builder = new SpannableStringBuilder();
    private final Context context;

    public ContentDescriptionBuilder(Context context) {
        this.context = context;
    }

    public ContentDescriptionBuilder append(CharSequence text, String separator) {
        if (text != null && text.length() != 0) {
            if (this.builder.length() > 0) {
                this.builder.append((CharSequence) separator);
            }
            this.builder.append(text);
        }
        return this;
    }

    public ContentDescriptionBuilder append(CharSequence text, int separatorResource) {
        return append(text, this.context.getString(separatorResource));
    }

    public ContentDescriptionBuilder append(int stringResource, int separatorResource) {
        return append(this.context.getString(stringResource), separatorResource);
    }

    public ContentDescriptionBuilder append(String text) {
        return append(text, R.string.word_plus_white_space);
    }

    public ContentDescriptionBuilder append(Spanned text) {
        return append(text, R.string.word_plus_white_space);
    }

    public ContentDescriptionBuilder append(int stringResource) {
        return append(stringResource, R.string.word_plus_white_space);
    }

    public ContentDescriptionBuilder appendWithSeparator(String text) {
        return append(text, R.string.accessibility_label_separator);
    }

    public ContentDescriptionBuilder appendWithSeparator(Spannable text) {
        return append(text, R.string.accessibility_label_separator);
    }

    public ContentDescriptionBuilder appendWithSeparator(int stringResource) {
        return append(stringResource, R.string.accessibility_label_separator);
    }

    public ContentDescriptionBuilder appendPosition(int position, int total) {
        return append(String.valueOf(position)).append(R.string.accessibility_of_suffix).append(String.valueOf(total));
    }

    public ContentDescriptionBuilder splitAndAppend(String text) {
        return append(Joiner.on(this.context.getString(R.string.word_plus_white_space)).join(text.split(this.context.getString(R.string.letter_split))));
    }

    @Deprecated
    public String build() {
        return this.builder.toString();
    }

    public CharSequence toCharSequence() {
        return this.builder;
    }

    public String toString() {
        return this.builder.toString();
    }
}
