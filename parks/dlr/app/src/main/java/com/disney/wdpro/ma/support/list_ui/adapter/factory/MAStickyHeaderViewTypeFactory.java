package com.disney.wdpro.ma.support.list_ui.adapter.factory;

import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import com.disney.wdpro.ma.accessibility.model.MAAccessibleViewType;
import com.disney.wdpro.ma.support.core.common.TextWithAccessibility;
import com.disney.wdpro.ma.support.list_ui.adapter.config.MACtaConfig;
import com.disney.wdpro.ma.support.list_ui.adapter.delegates.MAStickyHeaderDelegateAdapter;
import com.disney.wdpro.ma.view_commons.MATextStyleConfig;
import com.disney.wdpro.ma.view_commons.configs.MAContainerConfig;
import com.disney.wdpro.ma.view_commons.configs.MAContainerConfigFactory;
import com.disney.wdpro.ma.view_commons.dimension.MAPadding;
import com.disney.wdpro.ma.view_commons.dimension.MAPaddingFactory;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes18.dex */
@Metadata(d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u0019\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007Jl\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000b2\b\b\u0003\u0010\f\u001a\u00020\r2\b\b\u0002\u0010\u000e\u001a\u00020\u000f2\b\b\u0002\u0010\u0010\u001a\u00020\u000f2\b\b\u0002\u0010\u0011\u001a\u00020\r2\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u00132\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u00152\b\b\u0002\u0010\u0016\u001a\u00020\r2\b\b\u0002\u0010\u0017\u001a\u00020\u00182\b\b\u0002\u0010\u0019\u001a\u00020\u001aJl\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u001b2\b\b\u0003\u0010\f\u001a\u00020\r2\b\b\u0002\u0010\u000e\u001a\u00020\u000f2\b\b\u0002\u0010\u0010\u001a\u00020\u000f2\b\b\u0002\u0010\u0011\u001a\u00020\r2\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u00132\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u00152\b\b\u0002\u0010\u0016\u001a\u00020\r2\b\b\u0002\u0010\u0017\u001a\u00020\u00182\b\b\u0002\u0010\u0019\u001a\u00020\u001aJ*\u0010\u001c\u001a\u00020\u001d2\u0006\u0010\u001e\u001a\u00020\u001b2\u0006\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u0011\u001a\u00020\r2\b\u0010\u0012\u001a\u0004\u0018\u00010\u0013H\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u001f"}, d2 = {"Lcom/disney/wdpro/ma/support/list_ui/adapter/factory/MAStickyHeaderViewTypeFactory;", "", "containerConfigFactory", "Lcom/disney/wdpro/ma/view_commons/configs/MAContainerConfigFactory;", "paddingFactory", "Lcom/disney/wdpro/ma/view_commons/dimension/MAPaddingFactory;", "<init>", "(Lcom/disney/wdpro/ma/view_commons/configs/MAContainerConfigFactory;Lcom/disney/wdpro/ma/view_commons/dimension/MAPaddingFactory;)V", "getStickyHeader", "Lcom/disney/wdpro/ma/support/list_ui/adapter/delegates/MAStickyHeaderDelegateAdapter$MAStickyHeaderViewType;", "titleText", "", "style", "", "isSticky", "", "shouldPush", "importantForAccessibility", "background", "Landroid/graphics/drawable/Drawable;", "ctaConfig", "Lcom/disney/wdpro/ma/support/list_ui/adapter/config/MACtaConfig;", "accessibilityFocusId", "padding", "Lcom/disney/wdpro/ma/view_commons/dimension/MAPadding;", "accessibilityRole", "Lcom/disney/wdpro/ma/accessibility/model/MAAccessibleViewType;", "Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "getContainerConfig", "Lcom/disney/wdpro/ma/view_commons/configs/MAContainerConfig;", "textWithAccessibility", "ma-list-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class MAStickyHeaderViewTypeFactory {

    @NotNull
    private final MAContainerConfigFactory containerConfigFactory;

    @NotNull
    private final MAPaddingFactory paddingFactory;

    @Inject
    public MAStickyHeaderViewTypeFactory(@NotNull MAContainerConfigFactory mAContainerConfigFactory, @NotNull MAPaddingFactory mAPaddingFactory) {
        Intrinsics.checkNotNullParameter(mAContainerConfigFactory, "containerConfigFactory");
        Intrinsics.checkNotNullParameter(mAPaddingFactory, "paddingFactory");
        this.containerConfigFactory = mAContainerConfigFactory;
        this.paddingFactory = mAPaddingFactory;
    }

    private final MAContainerConfig getContainerConfig(TextWithAccessibility textWithAccessibility, MAPadding padding, int importantForAccessibility, Drawable background) {
        MAContainerConfigFactory mAContainerConfigFactory = this.containerConfigFactory;
        if (background == null) {
            background = new ColorDrawable(-1);
        }
        return MAContainerConfigFactory.create$default(mAContainerConfigFactory, textWithAccessibility, padding, importantForAccessibility, false, background, 8, (Object) null);
    }

    @NotNull
    public final MAStickyHeaderDelegateAdapter.MAStickyHeaderViewType getStickyHeader(@NotNull String titleText, int style, boolean isSticky, boolean shouldPush, int importantForAccessibility, @Nullable Drawable background, @Nullable MACtaConfig ctaConfig, int accessibilityFocusId, @NotNull MAPadding padding, @NotNull MAAccessibleViewType accessibilityRole) {
        Intrinsics.checkNotNullParameter(titleText, "titleText");
        Intrinsics.checkNotNullParameter(padding, "padding");
        Intrinsics.checkNotNullParameter(accessibilityRole, "accessibilityRole");
        return new MAStickyHeaderDelegateAdapter.MAStickyHeaderViewType(getContainerConfig(new TextWithAccessibility(titleText, (String) null, 2, (DefaultConstructorMarker) null), padding, importantForAccessibility, background), new MATextStyleConfig(new TextWithAccessibility(titleText, (String) null, 2, (DefaultConstructorMarker) null), Integer.valueOf(style), (MATextStyleConfig.PaddingConfig) null, 4, (DefaultConstructorMarker) null), isSticky, shouldPush, ctaConfig, accessibilityFocusId, accessibilityRole);
    }

    @NotNull
    public final MAStickyHeaderDelegateAdapter.MAStickyHeaderViewType getStickyHeader(@NotNull TextWithAccessibility titleText, int style, boolean isSticky, boolean shouldPush, int importantForAccessibility, @Nullable Drawable background, @Nullable MACtaConfig ctaConfig, int accessibilityFocusId, @NotNull MAPadding padding, @NotNull MAAccessibleViewType accessibilityRole) {
        Intrinsics.checkNotNullParameter(titleText, "titleText");
        Intrinsics.checkNotNullParameter(padding, "padding");
        Intrinsics.checkNotNullParameter(accessibilityRole, "accessibilityRole");
        return new MAStickyHeaderDelegateAdapter.MAStickyHeaderViewType(getContainerConfig(titleText, padding, importantForAccessibility, background), new MATextStyleConfig(titleText, Integer.valueOf(style), (MATextStyleConfig.PaddingConfig) null, 4, (DefaultConstructorMarker) null), isSticky, shouldPush, ctaConfig, accessibilityFocusId, accessibilityRole);
    }
}
