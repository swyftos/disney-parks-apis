package com.disney.wdpro.support.views;

import android.widget.TextView;
import com.disney.wdpro.support.util.ViewCleanerUtil;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes4.dex */
public abstract class TextViewCleanerDelegate implements ViewCleanerUtil.ViewCleanerDelegate<TextView> {
    @Override // com.disney.wdpro.support.util.ViewCleanerUtil.ViewCleanerDelegate
    public void cleanView(TextView textView) {
        textView.setText((CharSequence) null);
    }
}
