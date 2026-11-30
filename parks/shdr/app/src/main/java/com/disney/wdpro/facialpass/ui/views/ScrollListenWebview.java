package com.disney.wdpro.facialpass.ui.views;

import android.content.Context;
import android.util.AttributeSet;
import android.webkit.WebView;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
public class ScrollListenWebview extends WebView {
    public ScrollInterface scrollInterface;

    public interface ScrollInterface {
        void onScrollChanged(int i, int i2, int i3, int i4);
    }

    public ScrollListenWebview(Context context) {
        super(context);
    }

    public ScrollListenWebview(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    public ScrollListenWebview(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
    }

    @Override // android.webkit.WebView, android.view.View
    protected void onScrollChanged(int i, int i2, int i3, int i4) {
        super.onScrollChanged(i, i2, i3, i4);
        this.scrollInterface.onScrollChanged(i, i2, i3, i4);
    }

    public void setOnCustomScroolChangeListener(ScrollInterface scrollInterface) {
        this.scrollInterface = scrollInterface;
    }
}
