package com.disney.wdpro.support.font;

import android.text.TextPaint;
import android.text.style.URLSpan;
import android.view.View;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
public class URLSpanNoUnderline extends URLSpan {

    public interface OnCustomUrlClickListener {
    }

    public URLSpanNoUnderline(String url) {
        super(url);
    }

    public URLSpanNoUnderline(String url, OnCustomUrlClickListener urlClickListener) {
        super(url);
    }

    @Override // android.text.style.ClickableSpan, android.text.style.CharacterStyle
    public void updateDrawState(TextPaint drawState) {
        super.updateDrawState(drawState);
        drawState.setUnderlineText(false);
    }

    @Override // android.text.style.URLSpan, android.text.style.ClickableSpan
    public void onClick(View widget) {
        super.onClick(widget);
    }
}
