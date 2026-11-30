package com.disney.wdpro.support.views;

import android.content.Context;
import com.disney.wdpro.aligator.NavigationEntry;

/* JADX INFO: loaded from: hkdl-dex\classes9.dex */
public abstract class j {
    protected String subtitle;
    protected boolean subtitleBold;
    protected String text;
    protected boolean textBold;

    public String e(Context context) {
        return o(context);
    }

    public String f() {
        return getClass().getName();
    }

    public abstract NavigationEntry g();

    @Deprecated
    public int h() {
        return -1;
    }

    public String i(Context context) {
        if (j() != j70.l.empty_string) {
            return context.getString(j());
        }
        return null;
    }

    public int j() {
        return j70.l.empty_string;
    }

    public boolean k() {
        return this.subtitleBold;
    }

    public boolean l() {
        return this.textBold;
    }

    public String m(Context context) {
        String str = this.subtitle;
        return str != null ? str : context.getString(n());
    }

    public int n() {
        return j70.l.empty_string;
    }

    public String o(Context context) {
        String str = this.text;
        if (str != null) {
            return str;
        }
        String string = context.getString(p());
        return bp.m.c(string, string);
    }

    public abstract int p();
}
