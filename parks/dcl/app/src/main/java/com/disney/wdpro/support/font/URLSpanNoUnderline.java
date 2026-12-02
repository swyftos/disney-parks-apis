package com.disney.wdpro.support.font;

import android.text.TextPaint;
import android.text.style.URLSpan;
import android.view.View;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\dcl-dex\classes3.dex */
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
