package com.urbanairship.android.layout.util;

import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.text.TextPaint;
import android.text.style.ClickableSpan;
import android.view.View;
import androidx.core.content.ContextCompat;
import com.tagcommander.lib.p000serverside.schemas.TCEventPropertiesNames;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\dlp-dex\classes4.dex */
final class LinkSpan extends ClickableSpan {
    private final Integer color;
    private final Boolean underline;
    private final String url;

    public LinkSpan(String str, Boolean bool, Integer num) {
        Intrinsics.checkNotNullParameter(str, TCEventPropertiesNames.TCE_URL);
        this.url = str;
        this.underline = bool;
        this.color = num;
    }

    @Override // android.text.style.ClickableSpan
    public void onClick(View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        ContextCompat.startActivity(view.getContext(), new Intent("android.intent.action.VIEW", Uri.parse(this.url)), (Bundle) null);
    }

    @Override // android.text.style.ClickableSpan, android.text.style.CharacterStyle
    public void updateDrawState(TextPaint textPaint) {
        Intrinsics.checkNotNullParameter(textPaint, "ds");
        super.updateDrawState(textPaint);
        Boolean bool = this.underline;
        textPaint.setUnderlineText(bool != null ? bool.booleanValue() : false);
        Integer num = this.color;
        textPaint.setColor(num != null ? num.intValue() : textPaint.getColor());
    }
}
