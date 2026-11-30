package com.disney.wdpro.ma.orion.payments.view;

import android.widget.TextSwitcher;
import com.disney.wdpro.ma.support.analytics.slist.MAAnalyticsSList;
import com.disney.wdpro.ma.support.core.common.TextWithAccessibility;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes10.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u001a\u0012\u0010\u0000\u001a\u00020\u0001*\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u0004¨\u0006\u0005"}, d2 = {"setTextAndContentDescription", MAAnalyticsSList.EMPTY, "Landroid/widget/TextSwitcher;", "textWithAccessibility", "Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "orion-payments_release"}, k = 2, mv = {2, 2, 0}, xi = 48)
public final class TextSwitcherExtKt {
    public static final void setTextAndContentDescription(@NotNull TextSwitcher textSwitcher, @NotNull TextWithAccessibility textWithAccessibility) {
        Intrinsics.checkNotNullParameter(textSwitcher, "<this>");
        Intrinsics.checkNotNullParameter(textWithAccessibility, "textWithAccessibility");
        textWithAccessibility.getText();
        textSwitcher.setText(textWithAccessibility.getText());
        textSwitcher.setContentDescription(textWithAccessibility.getAccessibilityText());
    }
}
