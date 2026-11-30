package com.disney.wdpro.reservations_linking_ui.model.rules;

import android.text.TextUtils;
import android.widget.TextView;

/* JADX INFO: loaded from: classes26.dex */
public class d extends e {
    public d(String str) {
        super(str);
    }

    @Override // com.disney.wdpro.reservations_linking_ui.model.rules.e
    public boolean f(TextView textView) {
        if (!TextUtils.isEmpty(textView.getText())) {
            return true;
        }
        textView.setError(a());
        return false;
    }
}
