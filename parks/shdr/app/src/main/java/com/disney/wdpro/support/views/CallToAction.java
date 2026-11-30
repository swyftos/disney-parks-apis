package com.disney.wdpro.support.views;

import android.content.Context;
import com.disney.wdpro.aligator.NavigationEntry;
import com.disney.wdpro.support.R;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes4.dex */
public abstract class CallToAction {
    public static int DRAWABLE_NOT_SET_VALUE = -1;
    protected String text;

    public String contentDescription(Context context) {
        return text(context);
    }

    public int contentDescriptionResource() {
        return textResource();
    }

    public abstract NavigationEntry getNavigationEntry();

    public int iconResource() {
        return DRAWABLE_NOT_SET_VALUE;
    }

    public int iconStringResource() {
        return R.string.empty_string;
    }

    public int iconTop(Context context) {
        return 0;
    }

    public boolean isSupportDefaultColor() {
        return true;
    }

    public boolean isSupportDefaultSize() {
        return true;
    }

    public String text(Context context) {
        String str = this.text;
        return str != null ? str : context.getString(textResource());
    }

    public abstract int textResource();
}
