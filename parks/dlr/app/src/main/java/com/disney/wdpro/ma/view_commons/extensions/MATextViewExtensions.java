package com.disney.wdpro.ma.view_commons.extensions;

import android.widget.TextView;
import com.disney.wdpro.ma.support.core.common.TextWithAccessibility;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes19.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\u0014\u0010\u0002\u001a\u00020\u0003*\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006H\u0016¨\u0006\u0007À\u0006\u0003"}, d2 = {"Lcom/disney/wdpro/ma/view_commons/extensions/MATextViewExtensions;", "", "setTextAndContentDescription", "", "Landroid/widget/TextView;", "textWithAccessibility", "Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "ma-view-commons_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public interface MATextViewExtensions {

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final class DefaultImpls {
        @Deprecated
        public static void setTextAndContentDescription(@NotNull MATextViewExtensions mATextViewExtensions, @NotNull TextView textView, @NotNull TextWithAccessibility textWithAccessibility) {
            Intrinsics.checkNotNullParameter(textView, "$receiver");
            Intrinsics.checkNotNullParameter(textWithAccessibility, "textWithAccessibility");
            MATextViewExtensions.super.setTextAndContentDescription(textView, textWithAccessibility);
        }
    }

    default void setTextAndContentDescription(@NotNull TextView textView, @NotNull TextWithAccessibility textWithAccessibility) {
        Intrinsics.checkNotNullParameter(textView, "<this>");
        Intrinsics.checkNotNullParameter(textWithAccessibility, "textWithAccessibility");
        textView.setText(textWithAccessibility.getText());
        textView.setContentDescription(textWithAccessibility.getAccessibilityText());
    }
}
