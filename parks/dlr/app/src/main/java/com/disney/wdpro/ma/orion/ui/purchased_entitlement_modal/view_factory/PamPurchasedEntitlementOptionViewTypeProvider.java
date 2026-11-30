package com.disney.wdpro.ma.orion.ui.purchased_entitlement_modal.view_factory;

import com.disney.wdpro.ma.orion.ui.pam.half_stack.adapter.PamPurchasedModifyCtaComposableConfigDelegateAdapter;
import com.disney.wdpro.ma.support.assets.MAAssetType;
import com.disney.wdpro.ma.support.core.common.TextWithAccessibility;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\t\b\u0007¢\u0006\u0004\b\u0002\u0010\u0003J(\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0010\b\u0002\u0010\n\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u000b¨\u0006\r"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/purchased_entitlement_modal/view_factory/PamPurchasedEntitlementOptionViewTypeProvider;", "", "<init>", "()V", "getPamPurchasedEntitlementOptionViewType", "Lcom/disney/wdpro/ma/orion/ui/pam/half_stack/adapter/PamPurchasedModifyCtaComposableConfigDelegateAdapter$Model;", "optionText", "Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "iconAsset", "Lcom/disney/wdpro/ma/support/assets/MAAssetType;", "ctaHandler", "Lkotlin/Function0;", "", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class PamPurchasedEntitlementOptionViewTypeProvider {
    public static final int $stable = 0;

    @Inject
    public PamPurchasedEntitlementOptionViewTypeProvider() {
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ PamPurchasedModifyCtaComposableConfigDelegateAdapter.Model getPamPurchasedEntitlementOptionViewType$default(PamPurchasedEntitlementOptionViewTypeProvider pamPurchasedEntitlementOptionViewTypeProvider, TextWithAccessibility textWithAccessibility, MAAssetType mAAssetType, Function0 function0, int i, Object obj) {
        if ((i & 4) != 0) {
            function0 = null;
        }
        return pamPurchasedEntitlementOptionViewTypeProvider.getPamPurchasedEntitlementOptionViewType(textWithAccessibility, mAAssetType, function0);
    }

    @NotNull
    public final PamPurchasedModifyCtaComposableConfigDelegateAdapter.Model getPamPurchasedEntitlementOptionViewType(@NotNull TextWithAccessibility optionText, @NotNull MAAssetType iconAsset, @Nullable Function0<Unit> ctaHandler) {
        Intrinsics.checkNotNullParameter(optionText, "optionText");
        Intrinsics.checkNotNullParameter(iconAsset, "iconAsset");
        return new PamPurchasedModifyCtaComposableConfigDelegateAdapter.Model(optionText, iconAsset, ctaHandler);
    }
}
