package com.disney.wdpro.support.font;

import android.text.TextPaint;

/* JADX INFO: loaded from: aulani-dex\classes5.dex */
public class URLSpanNoUnderlineWithBoldText extends URLSpanNoUnderline {
    public URLSpanNoUnderlineWithBoldText(String url) {
        super(url);
    }

    public URLSpanNoUnderlineWithBoldText(String url, URLSpanNoUnderline.OnCustomUrlClickListener urlClickListener) {
        super(url, urlClickListener);
    }

    @Override // com.disney.wdpro.support.font.URLSpanNoUnderline, android.text.style.ClickableSpan, android.text.style.CharacterStyle
    public void updateDrawState(TextPaint drawState) {
        super.updateDrawState(drawState);
        drawState.setFakeBoldText(true);
    }
}
