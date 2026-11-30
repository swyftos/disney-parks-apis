package com.disney.wdpro.support.font;

import android.text.TextPaint;
import android.text.style.URLSpan;
import android.view.View;

/* JADX INFO: loaded from: dlr-dex\classes26.dex */
public class URLSpanNoUnderline extends URLSpan {
    private a urlClickListener;

    public interface a {
        void a(View view, String str);
    }

    public URLSpanNoUnderline(String str) {
        super(str);
    }

    @Override // android.text.style.URLSpan, android.text.style.ClickableSpan
    public void onClick(View view) {
        a aVar = this.urlClickListener;
        if (aVar != null) {
            aVar.a(view, getURL());
        } else {
            super.onClick(view);
        }
    }

    @Override // android.text.style.ClickableSpan, android.text.style.CharacterStyle
    public void updateDrawState(TextPaint textPaint) {
        super.updateDrawState(textPaint);
        textPaint.setUnderlineText(false);
    }

    public URLSpanNoUnderline(String str, a aVar) {
        super(str);
        this.urlClickListener = aVar;
    }
}
