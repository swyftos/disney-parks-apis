package com.disney.wdpro.ma.das.cms.dynamicdata.finder;

import com.disney.wdpro.itinerary_cache.analytics.ItineraryCacheAnalyticsUtils;
import com.disney.wdpro.ma.das.cms.dynamicdata.FdsFinder;
import com.disney.wdpro.ma.support.core.common.TextWithAccessibility;
import com.disney.wdpro.ma.support.core.mappers.ModelMapper;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes4.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\t\b\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001a\u00020\u00032\u0006\u0010\u0007\u001a\u00020\u0002H\u0016¨\u0006\b"}, d2 = {"Lcom/disney/wdpro/ma/das/cms/dynamicdata/finder/FdsFinderCmsToScreenContentMapper;", "Lcom/disney/wdpro/ma/support/core/mappers/ModelMapper;", "Lcom/disney/wdpro/ma/das/cms/dynamicdata/FdsFinder;", "Lcom/disney/wdpro/ma/das/cms/dynamicdata/finder/FdsFinderScreenContent;", "<init>", "()V", "map", "input", "ma-das-cms_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nFdsFinderCmsToScreenContentMapper.kt\nKotlin\n*S Kotlin\n*F\n+ 1 FdsFinderCmsToScreenContentMapper.kt\ncom/disney/wdpro/ma/das/cms/dynamicdata/finder/FdsFinderCmsToScreenContentMapper\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,35:1\n1#2:36\n*E\n"})
public final class FdsFinderCmsToScreenContentMapper implements ModelMapper<FdsFinder, FdsFinderScreenContent> {
    @Inject
    public FdsFinderCmsToScreenContentMapper() {
    }

    @NotNull
    public FdsFinderScreenContent map(@NotNull FdsFinder input) {
        Intrinsics.checkNotNullParameter(input, "input");
        String icon = input.getDetails().getIcon();
        if (icon == null) {
            icon = ItineraryCacheAnalyticsUtils.EMPTY_FIELD;
        }
        String str = icon;
        TextWithAccessibility.Companion companion = TextWithAccessibility.Companion;
        String title = input.getDetails().getTitle();
        String titleAccessibility = input.getDetails().getTitleAccessibility();
        String str2 = null;
        if (titleAccessibility == null || titleAccessibility.length() <= 0) {
            titleAccessibility = null;
        }
        TextWithAccessibility accessibilityText = companion.toAccessibilityText(title, titleAccessibility);
        boolean titleBold = input.getDetails().getTitleBold();
        String subtitle = input.getDetails().getSubtitle();
        String subtitleAccessibility = input.getDetails().getSubtitleAccessibility();
        if (subtitleAccessibility != null && subtitleAccessibility.length() > 0) {
            str2 = subtitleAccessibility;
        }
        TextWithAccessibility accessibilityText2 = companion.toAccessibilityText(subtitle, str2);
        boolean subtitleBold = input.getDetails().getSubtitleBold();
        String primaryMessage = input.getErrors().getPrimaryMessage();
        if (primaryMessage == null) {
            primaryMessage = FdsFinderErrorScreenContent.DEFAULT_PRIMARY_ERROR_MESSAGE;
        }
        String secondaryMessage = input.getErrors().getSecondaryMessage();
        if (secondaryMessage == null) {
            secondaryMessage = FdsFinderErrorScreenContent.DEFAULT_SECONDARY_ERROR_MESSAGE;
        }
        return new FdsFinderScreenContent(str, accessibilityText, titleBold, accessibilityText2, subtitleBold, new FdsFinderErrorScreenContent(primaryMessage, secondaryMessage));
    }
}
