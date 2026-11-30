package com.disney.wdpro.support.font;

import android.text.TextPaint;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes4.dex */
public class URLSpanNoUnderlineWithBoldText extends URLSpanNoUnderline {
    public URLSpanNoUnderlineWithBoldText(String str) {
        super(str);
    }

    public URLSpanNoUnderlineWithBoldText(String str, URLSpanNoUnderline.OnCustomUrlClickListener onCustomUrlClickListener) {
        super(str, onCustomUrlClickListener);
    }

    @Override // com.disney.wdpro.support.font.URLSpanNoUnderline, android.text.style.ClickableSpan, android.text.style.CharacterStyle
    public void updateDrawState(TextPaint textPaint) {
        super.updateDrawState(textPaint);
        textPaint.setFakeBoldText(true);
    }
}
