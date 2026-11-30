package com.disney.wdpro.support.font;

import android.text.TextPaint;
import android.text.style.URLSpan;
import android.view.View;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.sensorsdata.analytics.android.autotrack.aop.SensorsDataAutoTrackHelper;
import com.sensorsdata.analytics.android.sdk.SensorsDataInstrumented;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes4.dex */
@NBSInstrumented
public class URLSpanNoUnderline extends URLSpan {
    private OnCustomUrlClickListener urlClickListener;

    public interface OnCustomUrlClickListener {
        void onUrlClickListener(View view, String str);
    }

    public URLSpanNoUnderline(String str) {
        super(str);
    }

    public URLSpanNoUnderline(String str, OnCustomUrlClickListener onCustomUrlClickListener) {
        super(str);
        this.urlClickListener = onCustomUrlClickListener;
    }

    @Override // android.text.style.URLSpan, android.text.style.ClickableSpan
    @SensorsDataInstrumented
    public void onClick(View view) {
        NBSActionInstrumentation.onClickEventEnter(view);
        OnCustomUrlClickListener onCustomUrlClickListener = this.urlClickListener;
        if (onCustomUrlClickListener != null) {
            onCustomUrlClickListener.onUrlClickListener(view, getURL());
        } else {
            super.onClick(view);
        }
        SensorsDataAutoTrackHelper.trackViewOnClick(view);
        NBSActionInstrumentation.onClickEventExit();
    }

    @Override // android.text.style.ClickableSpan, android.text.style.CharacterStyle
    public void updateDrawState(TextPaint textPaint) {
        super.updateDrawState(textPaint);
        textPaint.setUnderlineText(false);
    }
}
