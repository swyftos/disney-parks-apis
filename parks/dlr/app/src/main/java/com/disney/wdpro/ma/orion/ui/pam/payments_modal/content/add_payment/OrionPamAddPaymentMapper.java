package com.disney.wdpro.ma.orion.ui.pam.payments_modal.content.add_payment;

import com.disney.wdpro.ma.orion.cms.dynamicdata.PamAddPaymentRaw;
import com.disney.wdpro.ma.orion.pam.payments.data.content.OrionPamAddPaymentContent;
import com.disney.wdpro.ma.support.core.common.TextWithAccessibility;
import com.disney.wdpro.ma.support.core.mappers.ModelMapper;
import java.util.List;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0001\u0018\u00002\u0010\u0012\u0004\u0012\u00020\u0002\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u0001B\t\b\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u0012\u0010\u0006\u001a\u0004\u0018\u00010\u00032\u0006\u0010\u0007\u001a\u00020\u0002H\u0016¨\u0006\b"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/pam/payments_modal/content/add_payment/OrionPamAddPaymentMapper;", "Lcom/disney/wdpro/ma/support/core/mappers/ModelMapper;", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/PamAddPaymentRaw;", "Lcom/disney/wdpro/ma/orion/pam/payments/data/content/OrionPamAddPaymentContent;", "<init>", "()V", "map", "input", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class OrionPamAddPaymentMapper implements ModelMapper<PamAddPaymentRaw, OrionPamAddPaymentContent> {
    public static final int $stable = 0;

    @Inject
    public OrionPamAddPaymentMapper() {
    }

    @Nullable
    public OrionPamAddPaymentContent map(@NotNull PamAddPaymentRaw input) {
        Intrinsics.checkNotNullParameter(input, "input");
        List cardIcons = input.getCardIcons();
        if (cardIcons != null) {
            return new OrionPamAddPaymentContent(TextWithAccessibility.Companion.toAccessibilityText(input.getForwardAccessibility(), input.getForwardAccessibility()), cardIcons);
        }
        return null;
    }
}
