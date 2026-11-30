package com.disney.wdpro.ma.das.ui.detail.compose;

import com.disney.wdpro.ma.jetpack.compose.ui.theme.hyperion.MAHyperionColors;
import com.disney.wdpro.ma.jetpack.compose.ui.theme.hyperion.MAHyperionTypography;
import g3.z2;
import k3.l;
import kotlin.Metadata;

/* JADX INFO: loaded from: hkdl-dex\classes16.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b!\bÁ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\bR\u0017\u0010\t\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\t\u0010\u0006\u001a\u0004\b\n\u0010\bR\u0017\u0010\u000b\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u000b\u0010\u0006\u001a\u0004\b\f\u0010\bR\u0017\u0010\r\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\r\u0010\u0006\u001a\u0004\b\u000e\u0010\bR\u0017\u0010\u000f\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0006\u001a\u0004\b\u0010\u0010\bR\u0017\u0010\u0011\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0006\u001a\u0004\b\u0012\u0010\bR\u0017\u0010\u0013\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0006\u001a\u0004\b\u0014\u0010\bR\u0017\u0010\u0015\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0006\u001a\u0004\b\u0016\u0010\bR\u0017\u0010\u0017\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0006\u001a\u0004\b\u0018\u0010\bR\u0017\u0010\u0019\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u0006\u001a\u0004\b\u001a\u0010\bR\u0017\u0010\u001b\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u0006\u001a\u0004\b\u001c\u0010\bR\u0017\u0010\u001d\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u001d\u0010\u0006\u001a\u0004\b\u001e\u0010\bR\u0017\u0010\u001f\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u001f\u0010\u0006\u001a\u0004\b \u0010\bR\u0017\u0010!\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b!\u0010\u0006\u001a\u0004\b\"\u0010\bR\u0017\u0010#\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b#\u0010\u0006\u001a\u0004\b$\u0010\b¨\u0006%"}, d2 = {"Lcom/disney/wdpro/ma/das/ui/detail/compose/DasDetailTextStyles;", "", "<init>", "()V", "Lg3/z2;", "attractionName", "Lg3/z2;", "getAttractionName", "()Lg3/z2;", "experienceType", "getExperienceType", "parkName", "getParkName", "facetLabel", "getFacetLabel", "facetValue", "getFacetValue", "facetValueCompact", "getFacetValueCompact", "ticketRedemptionInfo", "getTicketRedemptionInfo", "sectionTitle", "getSectionTitle", "guestName", "getGuestName", "actionLabel", "getActionLabel", "facilityInfoTitle", "getFacilityInfoTitle", "facilityInfoBody", "getFacilityInfoBody", "summaryText", "getSummaryText", "accordionTitle", "getAccordionTitle", "accordionDescription", "getAccordionDescription", "ma-das-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class DasDetailTextStyles {
    public static final int $stable = 0;
    public static final DasDetailTextStyles INSTANCE = new DasDetailTextStyles();
    private static final z2 accordionDescription;
    private static final z2 accordionTitle;
    private static final z2 actionLabel;
    private static final z2 attractionName;
    private static final z2 experienceType;
    private static final z2 facetLabel;
    private static final z2 facetValue;
    private static final z2 facetValueCompact;
    private static final z2 facilityInfoBody;
    private static final z2 facilityInfoTitle;
    private static final z2 guestName;
    private static final z2 parkName;
    private static final z2 sectionTitle;
    private static final z2 summaryText;
    private static final z2 ticketRedemptionInfo;

    static {
        MAHyperionTypography.Companion companion = MAHyperionTypography.Companion;
        MAHyperionTypography.HyperionFontWeight hyperionFontWeight = MAHyperionTypography.HyperionFontWeight.HEAVY_700;
        MAHyperionColors mAHyperionColors = MAHyperionColors.INSTANCE;
        attractionName = MAHyperionTypography.Companion.getTextStyle-XO-JAsU$default(companion, hyperionFontWeight, 20, mAHyperionColors.getBlue().getColor900-0d7_KjU(), (l) null, 30, 8, (Object) null);
        MAHyperionTypography.HyperionFontWeight hyperionFontWeight2 = MAHyperionTypography.HyperionFontWeight.ROMAN_400;
        experienceType = MAHyperionTypography.Companion.getTextStyle-XO-JAsU$default(companion, hyperionFontWeight2, 14, mAHyperionColors.getCoolGrey().getColor700-0d7_KjU(), (l) null, (Integer) null, 24, (Object) null);
        parkName = MAHyperionTypography.Companion.getTextStyle-XO-JAsU$default(companion, hyperionFontWeight2, 16, mAHyperionColors.getBlue().getColor700-0d7_KjU(), (l) null, 24, 8, (Object) null);
        facetLabel = MAHyperionTypography.Companion.getTextStyle-XO-JAsU$default(companion, hyperionFontWeight2, 12, mAHyperionColors.getCoolGrey().getColor600-0d7_KjU(), (l) null, 18, 8, (Object) null);
        facetValue = MAHyperionTypography.Companion.getTextStyle-XO-JAsU$default(companion, hyperionFontWeight, 18, mAHyperionColors.getBlue().getColor900-0d7_KjU(), (l) null, 27, 8, (Object) null);
        facetValueCompact = MAHyperionTypography.Companion.getTextStyle-XO-JAsU$default(companion, hyperionFontWeight, 16, mAHyperionColors.getSlate().getColor900-0d7_KjU(), (l) null, 24, 8, (Object) null);
        ticketRedemptionInfo = MAHyperionTypography.Companion.getTextStyle-XO-JAsU$default(companion, hyperionFontWeight2, 14, mAHyperionColors.getSlate().getColor900-0d7_KjU(), (l) null, 21, 8, (Object) null);
        sectionTitle = MAHyperionTypography.Companion.getTextStyle-XO-JAsU$default(companion, hyperionFontWeight, 18, mAHyperionColors.getSlate().getColor900-0d7_KjU(), (l) null, 27, 8, (Object) null);
        guestName = MAHyperionTypography.Companion.getTextStyle-XO-JAsU$default(companion, hyperionFontWeight2, 12, mAHyperionColors.getSlate().getColor900-0d7_KjU(), (l) null, 18, 8, (Object) null);
        actionLabel = MAHyperionTypography.Companion.getTextStyle-XO-JAsU$default(companion, hyperionFontWeight2, 12, mAHyperionColors.getBlue().getColor900-0d7_KjU(), (l) null, 18, 8, (Object) null);
        facilityInfoTitle = MAHyperionTypography.Companion.getTextStyle-XO-JAsU$default(companion, hyperionFontWeight, 16, mAHyperionColors.getSlate().getColor900-0d7_KjU(), (l) null, (Integer) null, 24, (Object) null);
        facilityInfoBody = MAHyperionTypography.Companion.getTextStyle-XO-JAsU$default(companion, hyperionFontWeight2, 14, mAHyperionColors.getCoolGrey().getColor700-0d7_KjU(), (l) null, (Integer) null, 24, (Object) null);
        summaryText = MAHyperionTypography.Companion.getTextStyle-XO-JAsU$default(companion, hyperionFontWeight2, 14, mAHyperionColors.getCoolGrey().getColor700-0d7_KjU(), (l) null, (Integer) null, 24, (Object) null);
        accordionTitle = MAHyperionTypography.Companion.getTextStyle-XO-JAsU$default(companion, hyperionFontWeight, 16, mAHyperionColors.getBlue().getColor700-0d7_KjU(), (l) null, 24, 8, (Object) null);
        accordionDescription = MAHyperionTypography.Companion.getTextStyle-XO-JAsU$default(companion, hyperionFontWeight2, 14, mAHyperionColors.getBlue().getColor700-0d7_KjU(), (l) null, 21, 8, (Object) null);
    }

    private DasDetailTextStyles() {
    }

    public final z2 getAccordionDescription() {
        return accordionDescription;
    }

    public final z2 getAccordionTitle() {
        return accordionTitle;
    }

    public final z2 getActionLabel() {
        return actionLabel;
    }

    public final z2 getAttractionName() {
        return attractionName;
    }

    public final z2 getExperienceType() {
        return experienceType;
    }

    public final z2 getFacetLabel() {
        return facetLabel;
    }

    public final z2 getFacetValue() {
        return facetValue;
    }

    public final z2 getFacetValueCompact() {
        return facetValueCompact;
    }

    public final z2 getFacilityInfoBody() {
        return facilityInfoBody;
    }

    public final z2 getFacilityInfoTitle() {
        return facilityInfoTitle;
    }

    public final z2 getGuestName() {
        return guestName;
    }

    public final z2 getParkName() {
        return parkName;
    }

    public final z2 getSectionTitle() {
        return sectionTitle;
    }

    public final z2 getSummaryText() {
        return summaryText;
    }

    public final z2 getTicketRedemptionInfo() {
        return ticketRedemptionInfo;
    }
}
