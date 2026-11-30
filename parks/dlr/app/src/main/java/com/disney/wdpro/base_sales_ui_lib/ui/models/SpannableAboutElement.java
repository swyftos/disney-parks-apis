package com.disney.wdpro.base_sales_ui_lib.ui.models;

import android.text.SpannableString;
import com.google.common.base.p;
import java.io.Serializable;

/* JADX INFO: loaded from: dlr-dex\classes30.dex */
public class SpannableAboutElement implements Serializable {
    private static final long serialVersionUID = 1;
    private final SpannableString content;
    private final p<String> title;

    public SpannableAboutElement(String str, SpannableString spannableString) {
        this.title = p.b(str);
        this.content = spannableString;
    }

    public SpannableString getContent() {
        return this.content;
    }

    public p<String> getTitle() {
        return this.title;
    }
}
