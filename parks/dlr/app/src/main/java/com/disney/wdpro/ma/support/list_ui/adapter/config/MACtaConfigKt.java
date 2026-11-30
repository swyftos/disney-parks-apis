package com.disney.wdpro.ma.support.list_ui.adapter.config;

import android.view.ViewGroup;
import android.widget.TextView;
import com.disney.wdpro.ma.support.core.common.TextWithAccessibility;
import com.disney.wdpro.ma.support.core.extensions.ViewExtensionsKt;
import com.disney.wdpro.ma.support.list_ui.adapter.config.MACtaConfigKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes18.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u001a\u001c\u0010\u0000\u001a\u00020\u0001*\u00020\u00022\b\u0010\u0003\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0005\u001a\u00020\u0006¨\u0006\u0007"}, d2 = {"applyCTAConfig", "", "Landroid/widget/TextView;", "ctaConfig", "Lcom/disney/wdpro/ma/support/list_ui/adapter/config/MACtaConfig;", "container", "Landroid/view/ViewGroup;", "ma-list-ui_release"}, k = 2, mv = {2, 2, 0}, xi = 48)
public final class MACtaConfigKt {
    public static final void applyCTAConfig(@NotNull TextView textView, @Nullable final MACtaConfig mACtaConfig, @NotNull ViewGroup viewGroup) {
        Intrinsics.checkNotNullParameter(textView, "<this>");
        Intrinsics.checkNotNullParameter(viewGroup, "container");
        if (mACtaConfig == null) {
            viewGroup.setOnClickListener(null);
            viewGroup.setClickable(false);
            return;
        }
        TextWithAccessibility ctaText = mACtaConfig.getCtaText();
        textView.setText(ctaText != null ? ctaText.getText() : null);
        TextWithAccessibility ctaText2 = mACtaConfig.getCtaText();
        textView.setContentDescription(ctaText2 != null ? ctaText2.getAccessibilityText() : null);
        CharSequence text = textView.getText();
        Intrinsics.checkNotNullExpressionValue(text, "getText(...)");
        if (text.length() > 0) {
            textView.setTextAppearance(mACtaConfig.getCtaTextStyle());
        }
        viewGroup.setClickable(mACtaConfig.isClickable());
        ViewExtensionsKt.setOnDebouncedClickListener$default(viewGroup, 0, new Function0() { // from class: i20.a
            public final Object invoke() {
                return MACtaConfigKt.applyCTAConfig$lambda$0(mACtaConfig);
            }
        }, 1, (Object) null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit applyCTAConfig$lambda$0(MACtaConfig mACtaConfig) {
        mACtaConfig.getPerformTask().invoke();
        return Unit.INSTANCE;
    }
}
