package com.disney.wdpro.ma.support.list_ui.adapter.factory;

import android.graphics.drawable.Drawable;
import com.disney.wdpro.ma.accessibility.model.MAAccessibleViewType;
import com.disney.wdpro.ma.support.core.common.TextWithAccessibility;
import com.disney.wdpro.ma.support.list_ui.adapter.config.MACtaConfig;
import com.disney.wdpro.ma.support.list_ui.adapter.delegates.MAStickySectionTitleDelegateAdapter;
import javax.inject.Inject;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.ReplaceWith;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes18.dex */
@Deprecated(message = "Replaced with MAStickyHeaderViewTypeFactory", replaceWith = @ReplaceWith(expression = "com.disney.wdpro.ma.support.list_ui.adapter.factory.MAStickyHeaderViewTypeFactory", imports = {}))
@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u0000 \u00182\u00020\u0001:\u0001\u0018B\t\b\u0007¢\u0006\u0004\b\u0002\u0010\u0003Jl\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\t2\b\b\u0003\u0010\n\u001a\u00020\u000b2\b\b\u0002\u0010\f\u001a\u00020\r2\b\b\u0002\u0010\u000e\u001a\u00020\r2\b\b\u0002\u0010\u000f\u001a\u00020\u000b2\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u00112\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u00132\b\b\u0002\u0010\u0014\u001a\u00020\u000b2\b\b\u0002\u0010\u0015\u001a\u00020\u0016Jl\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00172\b\b\u0002\u0010\b\u001a\u00020\t2\b\b\u0003\u0010\n\u001a\u00020\u000b2\b\b\u0002\u0010\f\u001a\u00020\r2\b\b\u0002\u0010\u000e\u001a\u00020\r2\b\b\u0002\u0010\u000f\u001a\u00020\u000b2\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u00112\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u00132\b\b\u0002\u0010\u0014\u001a\u00020\u000b2\b\b\u0002\u0010\u0015\u001a\u00020\u0016¨\u0006\u0019"}, d2 = {"Lcom/disney/wdpro/ma/support/list_ui/adapter/factory/MAStickySectionTitleViewTypeFactory;", "", "<init>", "()V", "getStickySectionTitle", "Lcom/disney/wdpro/ma/support/list_ui/adapter/delegates/MAStickySectionTitleDelegateAdapter$MAStickySectionTitleViewType;", "titleText", "", "textSize", "", "style", "", "isSticky", "", "shouldPush", "importantForAccessibility", "background", "Landroid/graphics/drawable/Drawable;", "ctaConfig", "Lcom/disney/wdpro/ma/support/list_ui/adapter/config/MACtaConfig;", "accessibilityFocusId", "accessibilityRole", "Lcom/disney/wdpro/ma/accessibility/model/MAAccessibleViewType;", "Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "Companion", "ma-list-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class MAStickySectionTitleViewTypeFactory {
    private static final float DEFAULT_TEXT_SIZE = 20.0f;

    @Inject
    public MAStickySectionTitleViewTypeFactory() {
    }

    @NotNull
    public final MAStickySectionTitleDelegateAdapter.MAStickySectionTitleViewType getStickySectionTitle(@NotNull String titleText, float textSize, int style, boolean isSticky, boolean shouldPush, int importantForAccessibility, @Nullable Drawable background, @Nullable MACtaConfig ctaConfig, int accessibilityFocusId, @NotNull MAAccessibleViewType accessibilityRole) {
        Intrinsics.checkNotNullParameter(titleText, "titleText");
        Intrinsics.checkNotNullParameter(accessibilityRole, "accessibilityRole");
        return new MAStickySectionTitleDelegateAdapter.MAStickySectionTitleViewType(titleText, textSize, style, isSticky, shouldPush, 0, null, importantForAccessibility, false, background, ctaConfig, accessibilityFocusId, accessibilityRole, 352, null);
    }

    @NotNull
    public final MAStickySectionTitleDelegateAdapter.MAStickySectionTitleViewType getStickySectionTitle(@NotNull TextWithAccessibility titleText, float textSize, int style, boolean isSticky, boolean shouldPush, int importantForAccessibility, @Nullable Drawable background, @Nullable MACtaConfig ctaConfig, int accessibilityFocusId, @NotNull MAAccessibleViewType accessibilityRole) {
        Intrinsics.checkNotNullParameter(titleText, "titleText");
        Intrinsics.checkNotNullParameter(accessibilityRole, "accessibilityRole");
        return new MAStickySectionTitleDelegateAdapter.MAStickySectionTitleViewType(titleText.getText(), textSize, style, isSticky, shouldPush, 0, titleText.getAccessibilityText(), importantForAccessibility, false, background, ctaConfig, accessibilityFocusId, accessibilityRole, 288, null);
    }
}
