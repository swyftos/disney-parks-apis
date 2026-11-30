package com.disney.wdpro.support.views;

import android.content.Context;
import com.disney.wdpro.aligator.NavigationEntry;
import com.disney.wdpro.support.R;

/* JADX INFO: loaded from: aulani-dex\classes5.dex */
public abstract class CallToAction {
    public static final int DRAWABLE_NOT_SET_VALUE = -1;
    protected String subtitle;
    protected boolean subtitleBold;
    protected String text;
    protected boolean textBold;

    public abstract NavigationEntry getNavigationEntry();

    @Deprecated
    public int iconResource() {
        return -1;
    }

    public abstract int textResource();

    public int iconStringResource() {
        return R.string.empty_string;
    }

    public int subtitleResource() {
        return R.string.empty_string;
    }

    public String text(Context context) {
        String str = this.text;
        return str != null ? str : context.getString(textResource());
    }

    public String subtitle(Context context) {
        String str = this.subtitle;
        return str != null ? str : context.getString(subtitleResource());
    }

    public String iconString(Context context) {
        if (iconStringResource() != R.string.empty_string) {
            return context.getString(iconStringResource());
        }
        return null;
    }

    public int contentDescriptionResource() {
        return textResource();
    }

    public String contentDescription(Context context) {
        return text(context);
    }

    public String getIdentifier() {
        return getClass().getName();
    }

    public boolean isTextBold() {
        return this.textBold;
    }

    public boolean isSubtitleBold() {
        return this.subtitleBold;
    }
}
