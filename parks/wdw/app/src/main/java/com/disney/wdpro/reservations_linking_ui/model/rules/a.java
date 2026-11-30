package com.disney.wdpro.reservations_linking_ui.model.rules;

import android.widget.TextView;

/* JADX INFO: loaded from: classes26.dex */
public class a extends e {
    private int mLen;

    public a(int i, String str) {
        super(str);
        this.mLen = i;
    }

    @Override // com.disney.wdpro.reservations_linking_ui.model.rules.e
    public boolean f(TextView textView) {
        if (textView.getText().length() <= this.mLen) {
            return true;
        }
        textView.setError(a());
        return false;
    }
}
