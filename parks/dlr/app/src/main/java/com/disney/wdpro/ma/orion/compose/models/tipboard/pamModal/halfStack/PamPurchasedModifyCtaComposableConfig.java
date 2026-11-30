package com.disney.wdpro.ma.orion.compose.models.tipboard.pamModal.halfStack;

import com.disney.wdpro.ma.support.assets.MAAssetType;
import com.disney.wdpro.ma.support.core.common.TextWithAccessibility;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes8.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B)\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0010\b\u0002\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0007¢\u0006\u0004\b\t\u0010\nJ\t\u0010\u0011\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0005HÆ\u0003J\u0011\u0010\u0013\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0007HÆ\u0003J/\u0010\u0014\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\u0010\b\u0002\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0007HÆ\u0001J\u0013\u0010\u0015\u001a\u00020\u00162\b\u0010\u0017\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0018\u001a\u00020\u0019HÖ\u0001J\t\u0010\u001a\u001a\u00020\u001bHÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0019\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u001c"}, d2 = {"Lcom/disney/wdpro/ma/orion/compose/models/tipboard/pamModal/halfStack/PamPurchasedModifyCtaComposableConfig;", "", "guestName", "Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "imageAssetType", "Lcom/disney/wdpro/ma/support/assets/MAAssetType;", "clickAction", "Lkotlin/Function0;", "", "<init>", "(Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;Lcom/disney/wdpro/ma/support/assets/MAAssetType;Lkotlin/jvm/functions/Function0;)V", "getGuestName", "()Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "getImageAssetType", "()Lcom/disney/wdpro/ma/support/assets/MAAssetType;", "getClickAction", "()Lkotlin/jvm/functions/Function0;", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "", "orion-compose-models_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class PamPurchasedModifyCtaComposableConfig {
    public static final int $stable = 8;

    @Nullable
    private final Function0<Unit> clickAction;

    @NotNull
    private final TextWithAccessibility guestName;

    @NotNull
    private final MAAssetType imageAssetType;

    public PamPurchasedModifyCtaComposableConfig(@NotNull TextWithAccessibility textWithAccessibility, @NotNull MAAssetType mAAssetType, @Nullable Function0<Unit> function0) {
        Intrinsics.checkNotNullParameter(textWithAccessibility, "guestName");
        Intrinsics.checkNotNullParameter(mAAssetType, "imageAssetType");
        this.guestName = textWithAccessibility;
        this.imageAssetType = mAAssetType;
        this.clickAction = function0;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ PamPurchasedModifyCtaComposableConfig copy$default(PamPurchasedModifyCtaComposableConfig pamPurchasedModifyCtaComposableConfig, TextWithAccessibility textWithAccessibility, MAAssetType mAAssetType, Function0 function0, int i, Object obj) {
        if ((i & 1) != 0) {
            textWithAccessibility = pamPurchasedModifyCtaComposableConfig.guestName;
        }
        if ((i & 2) != 0) {
            mAAssetType = pamPurchasedModifyCtaComposableConfig.imageAssetType;
        }
        if ((i & 4) != 0) {
            function0 = pamPurchasedModifyCtaComposableConfig.clickAction;
        }
        return pamPurchasedModifyCtaComposableConfig.copy(textWithAccessibility, mAAssetType, function0);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final TextWithAccessibility getGuestName() {
        return this.guestName;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final MAAssetType getImageAssetType() {
        return this.imageAssetType;
    }

    @Nullable
    public final Function0<Unit> component3() {
        return this.clickAction;
    }

    @NotNull
    public final PamPurchasedModifyCtaComposableConfig copy(@NotNull TextWithAccessibility guestName, @NotNull MAAssetType imageAssetType, @Nullable Function0<Unit> clickAction) {
        Intrinsics.checkNotNullParameter(guestName, "guestName");
        Intrinsics.checkNotNullParameter(imageAssetType, "imageAssetType");
        return new PamPurchasedModifyCtaComposableConfig(guestName, imageAssetType, clickAction);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PamPurchasedModifyCtaComposableConfig)) {
            return false;
        }
        PamPurchasedModifyCtaComposableConfig pamPurchasedModifyCtaComposableConfig = (PamPurchasedModifyCtaComposableConfig) other;
        return Intrinsics.areEqual(this.guestName, pamPurchasedModifyCtaComposableConfig.guestName) && Intrinsics.areEqual(this.imageAssetType, pamPurchasedModifyCtaComposableConfig.imageAssetType) && Intrinsics.areEqual(this.clickAction, pamPurchasedModifyCtaComposableConfig.clickAction);
    }

    @Nullable
    public final Function0<Unit> getClickAction() {
        return this.clickAction;
    }

    @NotNull
    public final TextWithAccessibility getGuestName() {
        return this.guestName;
    }

    @NotNull
    public final MAAssetType getImageAssetType() {
        return this.imageAssetType;
    }

    public int hashCode() {
        int iHashCode = ((this.guestName.hashCode() * 31) + this.imageAssetType.hashCode()) * 31;
        Function0<Unit> function0 = this.clickAction;
        return iHashCode + (function0 == null ? 0 : function0.hashCode());
    }

    @NotNull
    public String toString() {
        return "PamPurchasedModifyCtaComposableConfig(guestName=" + this.guestName + ", imageAssetType=" + this.imageAssetType + ", clickAction=" + this.clickAction + ")";
    }

    public /* synthetic */ PamPurchasedModifyCtaComposableConfig(TextWithAccessibility textWithAccessibility, MAAssetType mAAssetType, Function0 function0, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(textWithAccessibility, mAAssetType, (i & 4) != 0 ? null : function0);
    }
}
