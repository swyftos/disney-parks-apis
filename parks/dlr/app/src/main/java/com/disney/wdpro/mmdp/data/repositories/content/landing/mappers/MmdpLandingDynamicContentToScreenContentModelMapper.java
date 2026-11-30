package com.disney.wdpro.mmdp.data.repositories.content.landing.mappers;

import com.disney.wdpro.ma.support.core.mappers.ModelMapper;
import com.disney.wdpro.mmdp.common.analytics.product.MmdpAnalyticsProductStringFunctionsKt;
import com.disney.wdpro.mmdp.data.dynamic_data.cms.MmdpDocumentLandingScreen;
import com.disney.wdpro.mmdp.data.dynamic_data.cms.MmdpDocumentListItem;
import com.disney.wdpro.mmdp.data.model.content.MmdpAccessibilityText;
import com.disney.wdpro.mmdp.data.repositories.content.landing.MmdpLandingScreenContent;
import java.util.ArrayList;
import java.util.List;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes20.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\t\b\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001a\u00020\u00032\u0006\u0010\u0007\u001a\u00020\u0002H\u0016¨\u0006\b"}, d2 = {"Lcom/disney/wdpro/mmdp/data/repositories/content/landing/mappers/MmdpLandingDynamicContentToScreenContentModelMapper;", "Lcom/disney/wdpro/ma/support/core/mappers/ModelMapper;", "Lcom/disney/wdpro/mmdp/data/dynamic_data/cms/MmdpDocumentLandingScreen;", "Lcom/disney/wdpro/mmdp/data/repositories/content/landing/MmdpLandingScreenContent;", "<init>", "()V", "map", "input", "mmdp-data_release"}, k = MmdpAnalyticsProductStringFunctionsKt.PASS_PROVISION_PER_GUEST_SIZE, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nMmdpLandingDynamicContentToScreenContentModelMapper.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MmdpLandingDynamicContentToScreenContentModelMapper.kt\ncom/disney/wdpro/mmdp/data/repositories/content/landing/mappers/MmdpLandingDynamicContentToScreenContentModelMapper\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,51:1\n1563#2:52\n1634#2,3:53\n*S KotlinDebug\n*F\n+ 1 MmdpLandingDynamicContentToScreenContentModelMapper.kt\ncom/disney/wdpro/mmdp/data/repositories/content/landing/mappers/MmdpLandingDynamicContentToScreenContentModelMapper\n*L\n24#1:52\n24#1:53,3\n*E\n"})
public final class MmdpLandingDynamicContentToScreenContentModelMapper implements ModelMapper<MmdpDocumentLandingScreen, MmdpLandingScreenContent> {
    @Inject
    public MmdpLandingDynamicContentToScreenContentModelMapper() {
    }

    @NotNull
    public MmdpLandingScreenContent map(@NotNull MmdpDocumentLandingScreen input) {
        List listEmptyList;
        String noNfcDialogMessage;
        String noNfcDialogCta;
        List<MmdpDocumentListItem> listItems;
        Intrinsics.checkNotNullParameter(input, "input");
        MmdpAccessibilityText.Companion companion = MmdpAccessibilityText.INSTANCE;
        MmdpDocumentLandingScreen.MmdpCopy mmdpCopy = input.getMmdpCopy();
        String title = mmdpCopy != null ? mmdpCopy.getTitle() : null;
        MmdpDocumentLandingScreen.MmdpCopy mmdpCopy2 = input.getMmdpCopy();
        MmdpAccessibilityText accessibilityText = companion.toAccessibilityText(title, mmdpCopy2 != null ? mmdpCopy2.getTitleAccessibility() : null);
        MmdpDocumentLandingScreen.MmdpCopy mmdpCopy3 = input.getMmdpCopy();
        String subtitle = mmdpCopy3 != null ? mmdpCopy3.getSubtitle() : null;
        MmdpDocumentLandingScreen.MmdpCopy mmdpCopy4 = input.getMmdpCopy();
        MmdpAccessibilityText accessibilityText2 = companion.toAccessibilityText(subtitle, mmdpCopy4 != null ? mmdpCopy4.getSubtitleAccessibility() : null);
        MmdpDocumentLandingScreen.MmdpCopy mmdpCopy5 = input.getMmdpCopy();
        if (mmdpCopy5 == null || (listItems = mmdpCopy5.getListItems()) == null) {
            listEmptyList = CollectionsKt.emptyList();
        } else {
            List<MmdpDocumentListItem> list = listItems;
            listEmptyList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
            for (MmdpDocumentListItem mmdpDocumentListItem : list) {
                listEmptyList.add(MmdpAccessibilityText.INSTANCE.toAccessibilityText(mmdpDocumentListItem.getText(), mmdpDocumentListItem.getTextAccessibility()));
            }
        }
        List list2 = listEmptyList;
        MmdpAccessibilityText.Companion companion2 = MmdpAccessibilityText.INSTANCE;
        MmdpDocumentLandingScreen.MmdpCopy mmdpCopy6 = input.getMmdpCopy();
        String disclaimer = mmdpCopy6 != null ? mmdpCopy6.getDisclaimer() : null;
        MmdpDocumentLandingScreen.MmdpCopy mmdpCopy7 = input.getMmdpCopy();
        MmdpAccessibilityText accessibilityText3 = companion2.toAccessibilityText(disclaimer, mmdpCopy7 != null ? mmdpCopy7.getDisclaimerAccessibility() : null);
        MmdpDocumentLandingScreen.MmdpCopy mmdpCopy8 = input.getMmdpCopy();
        String ctaButton = mmdpCopy8 != null ? mmdpCopy8.getCtaButton() : null;
        MmdpDocumentLandingScreen.MmdpCopy mmdpCopy9 = input.getMmdpCopy();
        MmdpAccessibilityText accessibilityText4 = companion2.toAccessibilityText(ctaButton, mmdpCopy9 != null ? mmdpCopy9.getCtaButtonAccessibility() : null);
        MmdpDocumentLandingScreen.MmdpCopy mmdpCopy10 = input.getMmdpCopy();
        String str = "";
        if (mmdpCopy10 == null || (noNfcDialogMessage = mmdpCopy10.getNoNfcDialogMessage()) == null) {
            noNfcDialogMessage = "";
        }
        MmdpDocumentLandingScreen.MmdpCopy mmdpCopy11 = input.getMmdpCopy();
        if (mmdpCopy11 != null && (noNfcDialogCta = mmdpCopy11.getNoNfcDialogCta()) != null) {
            str = noNfcDialogCta;
        }
        return new MmdpLandingScreenContent(accessibilityText, accessibilityText2, list2, accessibilityText3, accessibilityText4, new MmdpLandingScreenContent.MmdpNoNfcDialogContent(noNfcDialogMessage, str));
    }
}
