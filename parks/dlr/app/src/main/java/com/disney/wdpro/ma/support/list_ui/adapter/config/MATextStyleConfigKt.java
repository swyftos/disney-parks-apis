package com.disney.wdpro.ma.support.list_ui.adapter.config;

import android.widget.TextView;
import androidx.core.widget.i;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes18.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u001a\u0012\u0010\u0000\u001a\u00020\u0001*\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u0004¨\u0006\u0005"}, d2 = {"applyTextConfig", "", "Landroid/widget/TextView;", "textConfig", "Lcom/disney/wdpro/ma/support/list_ui/adapter/config/MATextStyleConfig;", "ma-list-ui_release"}, k = 2, mv = {2, 2, 0}, xi = 48)
public final class MATextStyleConfigKt {
    public static final void applyTextConfig(@NotNull TextView textView, @NotNull MATextStyleConfig mATextStyleConfig) {
        Intrinsics.checkNotNullParameter(textView, "<this>");
        Intrinsics.checkNotNullParameter(mATextStyleConfig, "textConfig");
        textView.setText(mATextStyleConfig.getTextMessage().getText());
        textView.setContentDescription(mATextStyleConfig.getTextMessage().getAccessibilityText());
        Integer textAlignment = mATextStyleConfig.getTextAlignment();
        if (textAlignment != null) {
            textView.setTextAlignment(textAlignment.intValue());
        }
        i.n(textView, mATextStyleConfig.getTextStyle());
    }
}
