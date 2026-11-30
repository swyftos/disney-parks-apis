package com.disney.wdpro.ma.das.cms.dynamicdata.primary_selection;

import com.disney.wdpro.ma.das.cms.dynamicdata.PrimaryGuest;
import com.disney.wdpro.ma.support.core.common.TextWithAccessibility;
import com.disney.wdpro.ma.support.core.mappers.ModelMapper;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes4.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\t\b\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001a\u00020\u00032\u0006\u0010\u0007\u001a\u00020\u0002H\u0016¨\u0006\b"}, d2 = {"Lcom/disney/wdpro/ma/das/cms/dynamicdata/primary_selection/DasPrimarySelectionCmsToSpecficContentMapper;", "Lcom/disney/wdpro/ma/support/core/mappers/ModelMapper;", "Lcom/disney/wdpro/ma/das/cms/dynamicdata/PrimaryGuest;", "Lcom/disney/wdpro/ma/das/cms/dynamicdata/primary_selection/DasPrimarySelectionSpecificContent;", "<init>", "()V", "map", "input", "ma-das-cms_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nDasPrimarySelectionCmsToSpecficContentMapper.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DasPrimarySelectionCmsToSpecficContentMapper.kt\ncom/disney/wdpro/ma/das/cms/dynamicdata/primary_selection/DasPrimarySelectionCmsToSpecficContentMapper\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,19:1\n1#2:20\n*E\n"})
public final class DasPrimarySelectionCmsToSpecficContentMapper implements ModelMapper<PrimaryGuest, DasPrimarySelectionSpecificContent> {
    @Inject
    public DasPrimarySelectionCmsToSpecficContentMapper() {
    }

    @NotNull
    public DasPrimarySelectionSpecificContent map(@NotNull PrimaryGuest input) {
        Intrinsics.checkNotNullParameter(input, "input");
        TextWithAccessibility.Companion companion = TextWithAccessibility.Companion;
        String pageTitle = input.getPageTitle();
        String pageTitleAccessibility = input.getPageTitleAccessibility();
        String str = null;
        if (pageTitleAccessibility == null || pageTitleAccessibility.length() <= 0) {
            pageTitleAccessibility = null;
        }
        TextWithAccessibility accessibilityText = companion.toAccessibilityText(pageTitle, pageTitleAccessibility);
        String loaderText = input.getLoaderText();
        String loaderTextAccessibility = input.getLoaderTextAccessibility();
        if (loaderTextAccessibility == null || loaderTextAccessibility.length() <= 0) {
            loaderTextAccessibility = null;
        }
        TextWithAccessibility accessibilityText2 = companion.toAccessibilityText(loaderText, loaderTextAccessibility);
        String headingTitle = input.getHeadingTitle();
        String headingTitleAccessibility = input.getHeadingTitleAccessibility();
        if (headingTitleAccessibility == null || headingTitleAccessibility.length() <= 0) {
            headingTitleAccessibility = null;
        }
        TextWithAccessibility accessibilityText3 = companion.toAccessibilityText(headingTitle, headingTitleAccessibility);
        String headingBody = input.getHeadingBody();
        String headingBodyAccessibility = input.getHeadingBodyAccessibility();
        if (headingBodyAccessibility == null || headingBodyAccessibility.length() <= 0) {
            headingBodyAccessibility = null;
        }
        TextWithAccessibility accessibilityText4 = companion.toAccessibilityText(headingBody, headingBodyAccessibility);
        String continueCTA = input.getContinueCTA();
        String continueCTAAccessibility = input.getContinueCTAAccessibility();
        if (continueCTAAccessibility != null && continueCTAAccessibility.length() > 0) {
            str = continueCTAAccessibility;
        }
        return new DasPrimarySelectionSpecificContent(accessibilityText, accessibilityText2, accessibilityText3, accessibilityText4, companion.toAccessibilityText(continueCTA, str));
    }
}
