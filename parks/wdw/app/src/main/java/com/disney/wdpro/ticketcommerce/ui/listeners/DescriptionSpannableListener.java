package com.disney.wdpro.ticketcommerce.ui.listeners;

import android.content.Context;
import android.text.TextPaint;
import android.text.style.ClickableSpan;
import android.view.View;
import com.disney.wdpro.commercecheckout.ui.mvp.model.GeneralDynamicDescription;
import com.disney.wdpro.ticketcommerce.R;

/* JADX INFO: loaded from: classes28.dex */
public abstract class DescriptionSpannableListener extends ClickableSpan {
    private Context context;
    private GeneralDynamicDescription generalDynamicDescription;

    public DescriptionSpannableListener(Context context) {
        this.context = context;
    }

    public GeneralDynamicDescription getGeneralDynamicDescription() {
        return this.generalDynamicDescription;
    }

    @Override // android.text.style.ClickableSpan
    public void onClick(View view) {
        onClickDescriptionLink();
    }

    protected abstract void onClickDescriptionLink();

    public void setGeneralDynamicDescription(GeneralDynamicDescription generalDynamicDescription) {
        this.generalDynamicDescription = generalDynamicDescription;
    }

    @Override // android.text.style.ClickableSpan, android.text.style.CharacterStyle
    public void updateDrawState(TextPaint textPaint) {
        super.updateDrawState(textPaint);
        textPaint.setUnderlineText(false);
        textPaint.setColor(this.context.getResources().getColor(R.color.disney_blue));
    }
}
