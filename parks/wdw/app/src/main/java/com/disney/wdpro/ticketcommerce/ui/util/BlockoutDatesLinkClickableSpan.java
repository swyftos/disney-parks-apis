package com.disney.wdpro.ticketcommerce.ui.util;

import android.content.Context;
import android.text.TextPaint;
import android.text.style.ClickableSpan;
import android.view.View;
import com.disney.wdpro.ticketcommerce.R;

/* JADX INFO: loaded from: classes28.dex */
public class BlockoutDatesLinkClickableSpan extends ClickableSpan {
    private Context context;
    private String description;
    private LinkEvent linkEvent;
    private String offerName;

    @FunctionalInterface
    public interface LinkEvent {
        void onSpanClicked(String str, String str2);
    }

    public BlockoutDatesLinkClickableSpan(Context context, String str, String str2, LinkEvent linkEvent) {
        this.context = context;
        this.linkEvent = linkEvent;
        this.description = str2;
        this.offerName = str;
    }

    @Override // android.text.style.ClickableSpan
    public void onClick(View view) {
        this.linkEvent.onSpanClicked(this.offerName, this.description);
    }

    @Override // android.text.style.ClickableSpan, android.text.style.CharacterStyle
    public void updateDrawState(TextPaint textPaint) {
        super.updateDrawState(textPaint);
        textPaint.setUnderlineText(false);
        textPaint.setColor(this.context.getResources().getColor(R.color.disney_blue));
    }
}
