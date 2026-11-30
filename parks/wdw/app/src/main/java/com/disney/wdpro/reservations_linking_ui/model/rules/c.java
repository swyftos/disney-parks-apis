package com.disney.wdpro.reservations_linking_ui.model.rules;

import android.widget.TextView;

/* JADX INFO: loaded from: classes26.dex */
public class c extends e {
    private String mRegex;

    public c(String str, String str2) {
        super(str2);
        this.mRegex = str;
    }

    @Override // com.disney.wdpro.reservations_linking_ui.model.rules.e
    public boolean f(TextView textView) {
        if (textView.getText().toString().matches(this.mRegex)) {
            return true;
        }
        textView.setError(a());
        return false;
    }
}
