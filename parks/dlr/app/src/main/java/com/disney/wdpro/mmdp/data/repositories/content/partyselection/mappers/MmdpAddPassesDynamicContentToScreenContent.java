package com.disney.wdpro.mmdp.data.repositories.content.partyselection.mappers;

import com.disney.wdpro.ma.support.core.mappers.ModelMapper;
import com.disney.wdpro.mmdp.common.analytics.product.MmdpAnalyticsProductStringFunctionsKt;
import com.disney.wdpro.mmdp.data.dynamic_data.cms.MmdpDocumentAddPassesScreen;
import com.disney.wdpro.mmdp.data.dynamic_data.cms.MmdpDocumentCommon;
import com.disney.wdpro.mmdp.data.model.content.MmdpAccessibilityText;
import com.disney.wdpro.mmdp.data.model.content.MmdpPartySelectionCommonContent;
import com.disney.wdpro.mmdp.data.repositories.content.partyselection.MmdpPartySelectionContentRepository;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes20.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0000\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\t\b\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001a\u00020\u00032\u0006\u0010\u0007\u001a\u00020\u0002H\u0016¨\u0006\b"}, d2 = {"Lcom/disney/wdpro/mmdp/data/repositories/content/partyselection/mappers/MmdpAddPassesDynamicContentToScreenContent;", "Lcom/disney/wdpro/ma/support/core/mappers/ModelMapper;", "Lcom/disney/wdpro/mmdp/data/repositories/content/partyselection/mappers/AddPassesDynamicContent;", "Lcom/disney/wdpro/mmdp/data/repositories/content/partyselection/MmdpPartySelectionContentRepository$MmdpPartySelectionScreenVariationContent$MmdpAddPassesScreenVariationContent;", "<init>", "()V", "map", "input", "mmdp-data_release"}, k = MmdpAnalyticsProductStringFunctionsKt.PASS_PROVISION_PER_GUEST_SIZE, mv = {2, 2, 0}, xi = 48)
public final class MmdpAddPassesDynamicContentToScreenContent implements ModelMapper<AddPassesDynamicContent, MmdpPartySelectionContentRepository.MmdpPartySelectionScreenVariationContent.MmdpAddPassesScreenVariationContent> {
    @Inject
    public MmdpAddPassesDynamicContentToScreenContent() {
    }

    @NotNull
    public MmdpPartySelectionContentRepository.MmdpPartySelectionScreenVariationContent.MmdpAddPassesScreenVariationContent map(@NotNull AddPassesDynamicContent input) {
        Intrinsics.checkNotNullParameter(input, "input");
        MmdpDocumentAddPassesScreen.MmdpCopy mmdpCopy = input.getAddPassesContent().getMmdpCopy();
        String title = mmdpCopy != null ? mmdpCopy.getTitle() : null;
        if (title == null) {
            title = "";
        }
        MmdpDocumentAddPassesScreen.MmdpCopy mmdpCopy2 = input.getAddPassesContent().getMmdpCopy();
        String titleAccessibility = mmdpCopy2 != null ? mmdpCopy2.getTitleAccessibility() : null;
        if (titleAccessibility == null) {
            titleAccessibility = "";
        }
        MmdpAccessibilityText mmdpAccessibilityText = new MmdpAccessibilityText(title, titleAccessibility);
        MmdpDocumentCommon.MmdpCopy mmdpCopy3 = input.getCommonDocument().getMmdpCopy();
        String changeDesignButton = mmdpCopy3 != null ? mmdpCopy3.getChangeDesignButton() : null;
        if (changeDesignButton == null) {
            changeDesignButton = "";
        }
        MmdpDocumentCommon.MmdpCopy mmdpCopy4 = input.getCommonDocument().getMmdpCopy();
        String changeDesignButtonTitleAccessibility = mmdpCopy4 != null ? mmdpCopy4.getChangeDesignButtonTitleAccessibility() : null;
        if (changeDesignButtonTitleAccessibility == null) {
            changeDesignButtonTitleAccessibility = "";
        }
        MmdpAccessibilityText mmdpAccessibilityText2 = new MmdpAccessibilityText(changeDesignButton, changeDesignButtonTitleAccessibility);
        MmdpDocumentAddPassesScreen.MmdpCopy mmdpCopy5 = input.getAddPassesContent().getMmdpCopy();
        String disclaimer = mmdpCopy5 != null ? mmdpCopy5.getDisclaimer() : null;
        if (disclaimer == null) {
            disclaimer = "";
        }
        MmdpDocumentAddPassesScreen.MmdpCopy mmdpCopy6 = input.getAddPassesContent().getMmdpCopy();
        String disclaimerAccessibility = mmdpCopy6 != null ? mmdpCopy6.getDisclaimerAccessibility() : null;
        if (disclaimerAccessibility == null) {
            disclaimerAccessibility = "";
        }
        MmdpAccessibilityText mmdpAccessibilityText3 = new MmdpAccessibilityText(disclaimer, disclaimerAccessibility);
        MmdpDocumentAddPassesScreen.MmdpCopy mmdpCopy7 = input.getAddPassesContent().getMmdpCopy();
        String maxPartySelectedGuestMessage = mmdpCopy7 != null ? mmdpCopy7.getMaxPartySelectedGuestMessage() : null;
        if (maxPartySelectedGuestMessage == null) {
            maxPartySelectedGuestMessage = "";
        }
        MmdpDocumentAddPassesScreen.MmdpCopy mmdpCopy8 = input.getAddPassesContent().getMmdpCopy();
        String maxPartySelectedGuestMessageAccessibility = mmdpCopy8 != null ? mmdpCopy8.getMaxPartySelectedGuestMessageAccessibility() : null;
        if (maxPartySelectedGuestMessageAccessibility == null) {
            maxPartySelectedGuestMessageAccessibility = "";
        }
        MmdpAccessibilityText mmdpAccessibilityText4 = new MmdpAccessibilityText(maxPartySelectedGuestMessage, maxPartySelectedGuestMessageAccessibility);
        MmdpDocumentAddPassesScreen.MmdpCopy mmdpCopy9 = input.getAddPassesContent().getMmdpCopy();
        String header = mmdpCopy9 != null ? mmdpCopy9.getHeader() : null;
        if (header == null) {
            header = "";
        }
        MmdpDocumentAddPassesScreen.MmdpCopy mmdpCopy10 = input.getAddPassesContent().getMmdpCopy();
        String headerAccessibility = mmdpCopy10 != null ? mmdpCopy10.getHeaderAccessibility() : null;
        return new MmdpPartySelectionContentRepository.MmdpPartySelectionScreenVariationContent.MmdpAddPassesScreenVariationContent(new MmdpPartySelectionCommonContent(mmdpAccessibilityText, mmdpAccessibilityText2, mmdpAccessibilityText3, mmdpAccessibilityText4), new MmdpAccessibilityText(header, headerAccessibility != null ? headerAccessibility : ""));
    }
}
