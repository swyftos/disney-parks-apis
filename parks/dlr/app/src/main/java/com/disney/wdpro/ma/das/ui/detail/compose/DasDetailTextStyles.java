package com.disney.wdpro.ma.das.ui.detail.compose;

import com.disney.wdpro.ma.jetpack.compose.ui.theme.hyperion.MAHyperionColors;
import com.disney.wdpro.ma.jetpack.compose.ui.theme.hyperion.MAHyperionTypography;
import j3.g3;
import kotlin.Metadata;
import org.bouncycastle.asn1.BERTags;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes6.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b!\bÁ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\bR\u0017\u0010\t\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\t\u0010\u0006\u001a\u0004\b\n\u0010\bR\u0017\u0010\u000b\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u000b\u0010\u0006\u001a\u0004\b\f\u0010\bR\u0017\u0010\r\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\r\u0010\u0006\u001a\u0004\b\u000e\u0010\bR\u0017\u0010\u000f\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0006\u001a\u0004\b\u0010\u0010\bR\u0017\u0010\u0011\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0006\u001a\u0004\b\u0012\u0010\bR\u0017\u0010\u0013\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0006\u001a\u0004\b\u0014\u0010\bR\u0017\u0010\u0015\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0006\u001a\u0004\b\u0016\u0010\bR\u0017\u0010\u0017\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0006\u001a\u0004\b\u0018\u0010\bR\u0017\u0010\u0019\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u0006\u001a\u0004\b\u001a\u0010\bR\u0017\u0010\u001b\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u0006\u001a\u0004\b\u001c\u0010\bR\u0017\u0010\u001d\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u001d\u0010\u0006\u001a\u0004\b\u001e\u0010\bR\u0017\u0010\u001f\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u001f\u0010\u0006\u001a\u0004\b \u0010\bR\u0017\u0010!\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b!\u0010\u0006\u001a\u0004\b\"\u0010\bR\u0017\u0010#\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b#\u0010\u0006\u001a\u0004\b$\u0010\b¨\u0006%"}, d2 = {"Lcom/disney/wdpro/ma/das/ui/detail/compose/DasDetailTextStyles;", "", "<init>", "()V", "Lj3/g3;", "attractionName", "Lj3/g3;", "getAttractionName", "()Lj3/g3;", "experienceType", "getExperienceType", "parkName", "getParkName", "facetLabel", "getFacetLabel", "facetValue", "getFacetValue", "facetValueCompact", "getFacetValueCompact", "ticketRedemptionInfo", "getTicketRedemptionInfo", "sectionTitle", "getSectionTitle", "guestName", "getGuestName", "actionLabel", "getActionLabel", "facilityInfoTitle", "getFacilityInfoTitle", "facilityInfoBody", "getFacilityInfoBody", "summaryText", "getSummaryText", "accordionTitle", "getAccordionTitle", "accordionDescription", "getAccordionDescription", "ma-das-ui_release"}, k = BERTags.BOOLEAN, mv = {BERTags.INTEGER, BERTags.INTEGER, 0}, xi = 48)
public final class DasDetailTextStyles {
    public static final int $stable = 0;

    @NotNull
    public static final DasDetailTextStyles INSTANCE = new DasDetailTextStyles();

    @NotNull
    private static final g3 accordionDescription;

    @NotNull
    private static final g3 accordionTitle;

    @NotNull
    private static final g3 actionLabel;

    @NotNull
    private static final g3 attractionName;

    @NotNull
    private static final g3 experienceType;

    @NotNull
    private static final g3 facetLabel;

    @NotNull
    private static final g3 facetValue;

    @NotNull
    private static final g3 facetValueCompact;

    @NotNull
    private static final g3 facilityInfoBody;

    @NotNull
    private static final g3 facilityInfoTitle;

    @NotNull
    private static final g3 guestName;

    @NotNull
    private static final g3 parkName;

    @NotNull
    private static final g3 sectionTitle;

    @NotNull
    private static final g3 summaryText;

    @NotNull
    private static final g3 ticketRedemptionInfo;

    static {
        MAHyperionTypography.Companion companion = MAHyperionTypography.INSTANCE;
        MAHyperionTypography.HyperionFontWeight hyperionFontWeight = MAHyperionTypography.HyperionFontWeight.HEAVY_700;
        MAHyperionColors mAHyperionColors = MAHyperionColors.INSTANCE;
        attractionName = MAHyperionTypography.Companion.m276getTextStyleXOJAsU$default(companion, hyperionFontWeight, 20, mAHyperionColors.getBlue().getColor900(), null, 30, 8, null);
        MAHyperionTypography.HyperionFontWeight hyperionFontWeight2 = MAHyperionTypography.HyperionFontWeight.ROMAN_400;
        experienceType = MAHyperionTypography.Companion.m276getTextStyleXOJAsU$default(companion, hyperionFontWeight2, 14, mAHyperionColors.getCoolGrey().getColor700(), null, null, 24, null);
        parkName = MAHyperionTypography.Companion.m276getTextStyleXOJAsU$default(companion, hyperionFontWeight2, 16, mAHyperionColors.getBlue().getColor700(), null, 24, 8, null);
        facetLabel = MAHyperionTypography.Companion.m276getTextStyleXOJAsU$default(companion, hyperionFontWeight2, 12, mAHyperionColors.getCoolGrey().getColor600(), null, 18, 8, null);
        facetValue = MAHyperionTypography.Companion.m276getTextStyleXOJAsU$default(companion, hyperionFontWeight, 18, mAHyperionColors.getBlue().getColor900(), null, 27, 8, null);
        facetValueCompact = MAHyperionTypography.Companion.m276getTextStyleXOJAsU$default(companion, hyperionFontWeight, 16, mAHyperionColors.getSlate().getColor900(), null, 24, 8, null);
        ticketRedemptionInfo = MAHyperionTypography.Companion.m276getTextStyleXOJAsU$default(companion, hyperionFontWeight2, 14, mAHyperionColors.getSlate().getColor900(), null, 21, 8, null);
        sectionTitle = MAHyperionTypography.Companion.m276getTextStyleXOJAsU$default(companion, hyperionFontWeight, 18, mAHyperionColors.getSlate().getColor900(), null, 27, 8, null);
        guestName = MAHyperionTypography.Companion.m276getTextStyleXOJAsU$default(companion, hyperionFontWeight2, 12, mAHyperionColors.getSlate().getColor900(), null, 18, 8, null);
        actionLabel = MAHyperionTypography.Companion.m276getTextStyleXOJAsU$default(companion, hyperionFontWeight2, 12, mAHyperionColors.getBlue().getColor900(), null, 18, 8, null);
        facilityInfoTitle = MAHyperionTypography.Companion.m276getTextStyleXOJAsU$default(companion, hyperionFontWeight, 16, mAHyperionColors.getSlate().getColor900(), null, null, 24, null);
        facilityInfoBody = MAHyperionTypography.Companion.m276getTextStyleXOJAsU$default(companion, hyperionFontWeight2, 14, mAHyperionColors.getCoolGrey().getColor700(), null, null, 24, null);
        summaryText = MAHyperionTypography.Companion.m276getTextStyleXOJAsU$default(companion, hyperionFontWeight2, 14, mAHyperionColors.getCoolGrey().getColor700(), null, null, 24, null);
        accordionTitle = MAHyperionTypography.Companion.m276getTextStyleXOJAsU$default(companion, hyperionFontWeight, 16, mAHyperionColors.getBlue().getColor700(), null, 24, 8, null);
        accordionDescription = MAHyperionTypography.Companion.m276getTextStyleXOJAsU$default(companion, hyperionFontWeight2, 14, mAHyperionColors.getBlue().getColor700(), null, 21, 8, null);
    }

    private DasDetailTextStyles() {
    }

    @NotNull
    public final g3 getAccordionDescription() {
        return accordionDescription;
    }

    @NotNull
    public final g3 getAccordionTitle() {
        return accordionTitle;
    }

    @NotNull
    public final g3 getActionLabel() {
        return actionLabel;
    }

    @NotNull
    public final g3 getAttractionName() {
        return attractionName;
    }

    @NotNull
    public final g3 getExperienceType() {
        return experienceType;
    }

    @NotNull
    public final g3 getFacetLabel() {
        return facetLabel;
    }

    @NotNull
    public final g3 getFacetValue() {
        return facetValue;
    }

    @NotNull
    public final g3 getFacetValueCompact() {
        return facetValueCompact;
    }

    @NotNull
    public final g3 getFacilityInfoBody() {
        return facilityInfoBody;
    }

    @NotNull
    public final g3 getFacilityInfoTitle() {
        return facilityInfoTitle;
    }

    @NotNull
    public final g3 getGuestName() {
        return guestName;
    }

    @NotNull
    public final g3 getParkName() {
        return parkName;
    }

    @NotNull
    public final g3 getSectionTitle() {
        return sectionTitle;
    }

    @NotNull
    public final g3 getSummaryText() {
        return summaryText;
    }

    @NotNull
    public final g3 getTicketRedemptionInfo() {
        return ticketRedemptionInfo;
    }
}
