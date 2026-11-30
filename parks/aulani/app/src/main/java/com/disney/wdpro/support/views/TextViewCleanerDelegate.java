package com.disney.wdpro.support.views;

import android.widget.TextView;
import com.disney.wdpro.support.util.ViewCleanerUtil;

/* JADX INFO: loaded from: aulani-dex\classes5.dex */
public abstract class TextViewCleanerDelegate implements ViewCleanerUtil.ViewCleanerDelegate<TextView> {
    @Override // com.disney.wdpro.support.util.ViewCleanerUtil.ViewCleanerDelegate
    public void cleanView(TextView viewToClean) {
        viewToClean.setText((CharSequence) null);
    }
}
