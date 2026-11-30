package com.disney.wdpro.support.font;

import android.text.TextPaint;
import android.text.style.URLSpan;
import android.view.View;

/* JADX INFO: loaded from: hkdl-dex\classes9.dex */
public class URLSpanNoUnderline extends URLSpan {

    public interface a {
    }

    public URLSpanNoUnderline(String str) {
        super(str);
    }

    @Override // android.text.style.URLSpan, android.text.style.ClickableSpan
    public void onClick(View view) {
        super.onClick(view);
    }

    @Override // android.text.style.ClickableSpan, android.text.style.CharacterStyle
    public void updateDrawState(TextPaint textPaint) {
        super.updateDrawState(textPaint);
        textPaint.setUnderlineText(false);
    }

    public URLSpanNoUnderline(String str, a aVar) {
        super(str);
    }
}
