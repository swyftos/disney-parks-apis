package com.disney.wdpro.mmdp.data.repositories.content.selectdesign.mappers;

import com.disney.wdpro.ma.support.core.mappers.ModelMapper;
import com.disney.wdpro.mmdp.common.analytics.product.MmdpAnalyticsProductStringFunctionsKt;
import com.disney.wdpro.mmdp.data.dynamic_data.cms.MmdpDocumentModalCardSelectionScreen;
import com.disney.wdpro.mmdp.data.model.content.MmdpAccessibilityText;
import com.disney.wdpro.mmdp.data.repositories.content.selectdesign.MmdpSelectYourDesignScreenContent;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes20.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0000\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\t\b\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001a\u00020\u00032\u0006\u0010\u0007\u001a\u00020\u0002H\u0016¨\u0006\b"}, d2 = {"Lcom/disney/wdpro/mmdp/data/repositories/content/selectdesign/mappers/MmdpSelectYourDesignDynamicContentToScreenContentModelMapper;", "Lcom/disney/wdpro/ma/support/core/mappers/ModelMapper;", "Lcom/disney/wdpro/mmdp/data/dynamic_data/cms/MmdpDocumentModalCardSelectionScreen;", "Lcom/disney/wdpro/mmdp/data/repositories/content/selectdesign/MmdpSelectYourDesignScreenContent;", "<init>", "()V", "map", "input", "mmdp-data_release"}, k = MmdpAnalyticsProductStringFunctionsKt.PASS_PROVISION_PER_GUEST_SIZE, mv = {2, 2, 0}, xi = 48)
public final class MmdpSelectYourDesignDynamicContentToScreenContentModelMapper implements ModelMapper<MmdpDocumentModalCardSelectionScreen, MmdpSelectYourDesignScreenContent> {
    @Inject
    public MmdpSelectYourDesignDynamicContentToScreenContentModelMapper() {
    }

    @NotNull
    public MmdpSelectYourDesignScreenContent map(@NotNull MmdpDocumentModalCardSelectionScreen input) {
        Intrinsics.checkNotNullParameter(input, "input");
        MmdpAccessibilityText.Companion companion = MmdpAccessibilityText.INSTANCE;
        MmdpDocumentModalCardSelectionScreen.MmdpCopy mmdpCopy = input.getMmdpCopy();
        String title = mmdpCopy != null ? mmdpCopy.getTitle() : null;
        MmdpDocumentModalCardSelectionScreen.MmdpCopy mmdpCopy2 = input.getMmdpCopy();
        MmdpAccessibilityText accessibilityText = companion.toAccessibilityText(title, mmdpCopy2 != null ? mmdpCopy2.getTitleAccessibility() : null);
        MmdpDocumentModalCardSelectionScreen.MmdpCopy mmdpCopy3 = input.getMmdpCopy();
        String ctaButton = mmdpCopy3 != null ? mmdpCopy3.getCtaButton() : null;
        MmdpDocumentModalCardSelectionScreen.MmdpCopy mmdpCopy4 = input.getMmdpCopy();
        return new MmdpSelectYourDesignScreenContent(accessibilityText, companion.toAccessibilityText(ctaButton, mmdpCopy4 != null ? mmdpCopy4.getCtaButtonAccessibility() : null));
    }
}
