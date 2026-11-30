package com.disney.wdpro.ticketsandpasses.ui.views.cta;

import android.content.Context;
import h70.l;

/* JADX INFO: loaded from: dlr-dex\classes28.dex */
public abstract class CallToAction {
    public static final int DRAWABLE_NOT_SET_VALUE = -1;
    protected String subtitle;
    protected boolean subtitleBold;
    protected String text;
    protected boolean textBold;

    public String contentDescription(Context context) {
        return text(context);
    }

    public int contentDescriptionResource() {
        return textResource();
    }

    public String getIdentifier() {
        return getClass().getName();
    }

    public int iconResource() {
        return -1;
    }

    public String iconString(Context context) {
        if (iconStringResource() != l.empty_string) {
            return context.getString(iconStringResource());
        }
        return null;
    }

    public int iconStringResource() {
        return l.empty_string;
    }

    public abstract boolean isEnabled();

    public boolean isSubtitleBold() {
        return this.subtitleBold;
    }

    public boolean isTextBold() {
        return this.textBold;
    }

    public abstract boolean isVisible();

    public abstract void onClicked();

    public String subtitle(Context context) {
        String str = this.subtitle;
        return str != null ? str : context.getString(subtitleResource());
    }

    public int subtitleResource() {
        return l.empty_string;
    }

    public String text(Context context) {
        String str = this.text;
        return str != null ? str : context.getString(textResource());
    }

    public abstract int textResource();
}
