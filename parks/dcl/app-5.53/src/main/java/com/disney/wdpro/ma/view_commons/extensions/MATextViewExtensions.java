package com.disney.wdpro.ma.view_commons.extensions;

import android.widget.TextView;
import com.disney.wdpro.ma.support.core.common.TextWithAccessibility;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: MATextViewExtensions.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes4.dex */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\bf\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lcom/disney/wdpro/ma/view_commons/extensions/MATextViewExtensions;", "", "ma-view-commons_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public interface MATextViewExtensions {

    /* JADX INFO: compiled from: MATextViewExtensions.kt */
    @Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
    public static final class DefaultImpls {
        public static void setTextAndContentDescription(MATextViewExtensions mATextViewExtensions, TextView receiver, TextWithAccessibility textWithAccessibility) {
            Intrinsics.checkNotNullParameter(receiver, "$receiver");
            Intrinsics.checkNotNullParameter(textWithAccessibility, "textWithAccessibility");
            receiver.setText(textWithAccessibility.getText());
            receiver.setContentDescription(textWithAccessibility.getAccessibilityText());
        }
    }
}
