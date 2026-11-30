package com.disney.wdpro.support.font;

import android.text.TextPaint;
import android.text.style.URLSpan;
import android.view.View;

/* JADX INFO: loaded from: aulani-dex\classes5.dex */
public class URLSpanNoUnderline extends URLSpan {
    private OnCustomUrlClickListener urlClickListener;

    public interface OnCustomUrlClickListener {
        void onUrlClickListener(View view, String url);
    }

    public URLSpanNoUnderline(String url) {
        super(url);
    }

    public URLSpanNoUnderline(String url, OnCustomUrlClickListener urlClickListener) {
        super(url);
        this.urlClickListener = urlClickListener;
    }

    @Override // android.text.style.ClickableSpan, android.text.style.CharacterStyle
    public void updateDrawState(TextPaint drawState) {
        super.updateDrawState(drawState);
        drawState.setUnderlineText(false);
    }

    @Override // android.text.style.URLSpan, android.text.style.ClickableSpan
    public void onClick(View widget) {
        OnCustomUrlClickListener onCustomUrlClickListener = this.urlClickListener;
        if (onCustomUrlClickListener != null) {
            onCustomUrlClickListener.onUrlClickListener(widget, getURL());
        } else {
            super.onClick(widget);
        }
    }
}
