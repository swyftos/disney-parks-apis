package com.disney.wdpro.ma.das.ui.detail.compose;

import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;
import org.bouncycastle.asn1.BERTags;
import org.jetbrains.annotations.NotNull;
import x3.h;

/* JADX INFO: loaded from: dlr-dex\classes6.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b1\bÁ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\bR\u0017\u0010\t\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\t\u0010\u0006\u001a\u0004\b\n\u0010\bR\u0017\u0010\u000b\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u000b\u0010\u0006\u001a\u0004\b\f\u0010\bR\u0017\u0010\r\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\r\u0010\u0006\u001a\u0004\b\u000e\u0010\bR\u0017\u0010\u000f\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0006\u001a\u0004\b\u0010\u0010\bR\u0017\u0010\u0011\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0006\u001a\u0004\b\u0012\u0010\bR\u0017\u0010\u0013\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0006\u001a\u0004\b\u0014\u0010\bR\u0017\u0010\u0015\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0006\u001a\u0004\b\u0016\u0010\bR\u0017\u0010\u0017\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0006\u001a\u0004\b\u0018\u0010\bR\u0017\u0010\u0019\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u0006\u001a\u0004\b\u001a\u0010\bR\u0017\u0010\u001b\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u0006\u001a\u0004\b\u001c\u0010\bR\u0017\u0010\u001d\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u001d\u0010\u0006\u001a\u0004\b\u001e\u0010\bR\u0017\u0010\u001f\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u001f\u0010\u0006\u001a\u0004\b \u0010\bR\u0017\u0010!\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b!\u0010\u0006\u001a\u0004\b\"\u0010\bR\u0017\u0010#\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b#\u0010\u0006\u001a\u0004\b$\u0010\bR\u0017\u0010%\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b%\u0010\u0006\u001a\u0004\b&\u0010\bR\u0017\u0010'\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b'\u0010\u0006\u001a\u0004\b(\u0010\bR\u0017\u0010)\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b)\u0010\u0006\u001a\u0004\b*\u0010\bR\u0017\u0010+\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b+\u0010\u0006\u001a\u0004\b,\u0010\bR\u0017\u0010-\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b-\u0010\u0006\u001a\u0004\b.\u0010\bR\u0017\u0010/\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b/\u0010\u0006\u001a\u0004\b0\u0010\bR\u0017\u00101\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b1\u0010\u0006\u001a\u0004\b2\u0010\bR\u0017\u00103\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b3\u0010\u0006\u001a\u0004\b4\u0010\b¨\u00065"}, d2 = {"Lcom/disney/wdpro/ma/das/ui/detail/compose/DasDetailDimens;", "", "<init>", "()V", "Lx3/h;", "screenGutter", "F", "getScreenGutter-D9Ej5fM", "()F", "sectionGap", "getSectionGap-D9Ej5fM", "contentTopPadding", "getContentTopPadding-D9Ej5fM", "dividerThickness", "getDividerThickness-D9Ej5fM", "headerRowGap", "getHeaderRowGap-D9Ej5fM", "thumbnailSize", "getThumbnailSize-D9Ej5fM", "parkNameTopPadding", "getParkNameTopPadding-D9Ej5fM", "labelValueGap", "getLabelValueGap-D9Ej5fM", "ticketRedemptionIconSize", "getTicketRedemptionIconSize-D9Ej5fM", "ticketRedemptionIconGap", "getTicketRedemptionIconGap-D9Ej5fM", "actionIconSize", "getActionIconSize-D9Ej5fM", "actionColumnGap", "getActionColumnGap-D9Ej5fM", "actionColumnHorizontalPadding", "getActionColumnHorizontalPadding-D9Ej5fM", "actionDividerWidth", "getActionDividerWidth-D9Ej5fM", "actionDividerHeight", "getActionDividerHeight-D9Ej5fM", "actionDividerHorizontalPadding", "getActionDividerHorizontalPadding-D9Ej5fM", "partyGuestRowTopPadding", "getPartyGuestRowTopPadding-D9Ej5fM", "partyGuestGap", "getPartyGuestGap-D9Ej5fM", "partyGuestAvatarSize", "getPartyGuestAvatarSize-D9Ej5fM", "partyGuestNameGap", "getPartyGuestNameGap-D9Ej5fM", "accordionChevronSize", "getAccordionChevronSize-D9Ej5fM", "accordionDescriptionGap", "getAccordionDescriptionGap-D9Ej5fM", "facilityInfoBodyGap", "getFacilityInfoBodyGap-D9Ej5fM", "ma-das-ui_release"}, k = BERTags.BOOLEAN, mv = {BERTags.INTEGER, BERTags.INTEGER, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nDasDetailDimens.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DasDetailDimens.kt\ncom/disney/wdpro/ma/das/ui/detail/compose/DasDetailDimens\n+ 2 Dp.kt\nandroidx/compose/ui/unit/DpKt\n*L\n1#1,52:1\n113#2:53\n113#2:54\n113#2:55\n113#2:56\n113#2:57\n113#2:58\n113#2:59\n113#2:60\n113#2:61\n113#2:62\n113#2:63\n113#2:64\n113#2:65\n113#2:66\n113#2:67\n113#2:68\n113#2:69\n113#2:70\n113#2:71\n113#2:72\n113#2:73\n113#2:74\n113#2:75\n*S KotlinDebug\n*F\n+ 1 DasDetailDimens.kt\ncom/disney/wdpro/ma/das/ui/detail/compose/DasDetailDimens\n*L\n14#1:53\n15#1:54\n16#1:55\n17#1:56\n20#1:57\n21#1:58\n22#1:59\n25#1:60\n28#1:61\n29#1:62\n32#1:63\n33#1:64\n34#1:65\n35#1:66\n36#1:67\n37#1:68\n40#1:69\n41#1:70\n42#1:71\n43#1:72\n46#1:73\n47#1:74\n50#1:75\n*E\n"})
public final class DasDetailDimens {
    public static final int $stable = 0;
    private static final float accordionChevronSize;
    private static final float accordionDescriptionGap;
    private static final float actionColumnGap;
    private static final float actionColumnHorizontalPadding;
    private static final float actionDividerWidth;
    private static final float contentTopPadding;
    private static final float dividerThickness;
    private static final float facilityInfoBodyGap;
    private static final float headerRowGap;
    private static final float labelValueGap;
    private static final float partyGuestGap;
    private static final float partyGuestNameGap;
    private static final float partyGuestRowTopPadding;
    private static final float screenGutter;
    private static final float sectionGap;
    private static final float ticketRedemptionIconGap;
    private static final float ticketRedemptionIconSize;

    @NotNull
    public static final DasDetailDimens INSTANCE = new DasDetailDimens();
    private static final float thumbnailSize = h.h(80);
    private static final float parkNameTopPadding = h.h(2);
    private static final float actionIconSize = h.h(32);
    private static final float actionDividerHeight = h.h(60);
    private static final float actionDividerHorizontalPadding = h.h(12);
    private static final float partyGuestAvatarSize = h.h(40);

    static {
        float f = 16;
        screenGutter = h.h(f);
        sectionGap = h.h(f);
        contentTopPadding = h.h(f);
        float f2 = 1;
        dividerThickness = h.h(f2);
        headerRowGap = h.h(f);
        float f3 = 4;
        labelValueGap = h.h(f3);
        float f4 = 20;
        ticketRedemptionIconSize = h.h(f4);
        float f5 = 8;
        ticketRedemptionIconGap = h.h(f5);
        actionColumnGap = h.h(f5);
        actionColumnHorizontalPadding = h.h(f5);
        actionDividerWidth = h.h(f2);
        partyGuestRowTopPadding = h.h(f5);
        partyGuestGap = h.h(f5);
        partyGuestNameGap = h.h(f5);
        accordionChevronSize = h.h(f4);
        accordionDescriptionGap = h.h(f5);
        facilityInfoBodyGap = h.h(f3);
    }

    private DasDetailDimens() {
    }

    /* JADX INFO: renamed from: getAccordionChevronSize-D9Ej5fM, reason: not valid java name */
    public final float m127getAccordionChevronSizeD9Ej5fM() {
        return accordionChevronSize;
    }

    /* JADX INFO: renamed from: getAccordionDescriptionGap-D9Ej5fM, reason: not valid java name */
    public final float m128getAccordionDescriptionGapD9Ej5fM() {
        return accordionDescriptionGap;
    }

    /* JADX INFO: renamed from: getActionColumnGap-D9Ej5fM, reason: not valid java name */
    public final float m129getActionColumnGapD9Ej5fM() {
        return actionColumnGap;
    }

    /* JADX INFO: renamed from: getActionColumnHorizontalPadding-D9Ej5fM, reason: not valid java name */
    public final float m130getActionColumnHorizontalPaddingD9Ej5fM() {
        return actionColumnHorizontalPadding;
    }

    /* JADX INFO: renamed from: getActionDividerHeight-D9Ej5fM, reason: not valid java name */
    public final float m131getActionDividerHeightD9Ej5fM() {
        return actionDividerHeight;
    }

    /* JADX INFO: renamed from: getActionDividerHorizontalPadding-D9Ej5fM, reason: not valid java name */
    public final float m132getActionDividerHorizontalPaddingD9Ej5fM() {
        return actionDividerHorizontalPadding;
    }

    /* JADX INFO: renamed from: getActionDividerWidth-D9Ej5fM, reason: not valid java name */
    public final float m133getActionDividerWidthD9Ej5fM() {
        return actionDividerWidth;
    }

    /* JADX INFO: renamed from: getActionIconSize-D9Ej5fM, reason: not valid java name */
    public final float m134getActionIconSizeD9Ej5fM() {
        return actionIconSize;
    }

    /* JADX INFO: renamed from: getContentTopPadding-D9Ej5fM, reason: not valid java name */
    public final float m135getContentTopPaddingD9Ej5fM() {
        return contentTopPadding;
    }

    /* JADX INFO: renamed from: getDividerThickness-D9Ej5fM, reason: not valid java name */
    public final float m136getDividerThicknessD9Ej5fM() {
        return dividerThickness;
    }

    /* JADX INFO: renamed from: getFacilityInfoBodyGap-D9Ej5fM, reason: not valid java name */
    public final float m137getFacilityInfoBodyGapD9Ej5fM() {
        return facilityInfoBodyGap;
    }

    /* JADX INFO: renamed from: getHeaderRowGap-D9Ej5fM, reason: not valid java name */
    public final float m138getHeaderRowGapD9Ej5fM() {
        return headerRowGap;
    }

    /* JADX INFO: renamed from: getLabelValueGap-D9Ej5fM, reason: not valid java name */
    public final float m139getLabelValueGapD9Ej5fM() {
        return labelValueGap;
    }

    /* JADX INFO: renamed from: getParkNameTopPadding-D9Ej5fM, reason: not valid java name */
    public final float m140getParkNameTopPaddingD9Ej5fM() {
        return parkNameTopPadding;
    }

    /* JADX INFO: renamed from: getPartyGuestAvatarSize-D9Ej5fM, reason: not valid java name */
    public final float m141getPartyGuestAvatarSizeD9Ej5fM() {
        return partyGuestAvatarSize;
    }

    /* JADX INFO: renamed from: getPartyGuestGap-D9Ej5fM, reason: not valid java name */
    public final float m142getPartyGuestGapD9Ej5fM() {
        return partyGuestGap;
    }

    /* JADX INFO: renamed from: getPartyGuestNameGap-D9Ej5fM, reason: not valid java name */
    public final float m143getPartyGuestNameGapD9Ej5fM() {
        return partyGuestNameGap;
    }

    /* JADX INFO: renamed from: getPartyGuestRowTopPadding-D9Ej5fM, reason: not valid java name */
    public final float m144getPartyGuestRowTopPaddingD9Ej5fM() {
        return partyGuestRowTopPadding;
    }

    /* JADX INFO: renamed from: getScreenGutter-D9Ej5fM, reason: not valid java name */
    public final float m145getScreenGutterD9Ej5fM() {
        return screenGutter;
    }

    /* JADX INFO: renamed from: getSectionGap-D9Ej5fM, reason: not valid java name */
    public final float m146getSectionGapD9Ej5fM() {
        return sectionGap;
    }

    /* JADX INFO: renamed from: getThumbnailSize-D9Ej5fM, reason: not valid java name */
    public final float m147getThumbnailSizeD9Ej5fM() {
        return thumbnailSize;
    }

    /* JADX INFO: renamed from: getTicketRedemptionIconGap-D9Ej5fM, reason: not valid java name */
    public final float m148getTicketRedemptionIconGapD9Ej5fM() {
        return ticketRedemptionIconGap;
    }

    /* JADX INFO: renamed from: getTicketRedemptionIconSize-D9Ej5fM, reason: not valid java name */
    public final float m149getTicketRedemptionIconSizeD9Ej5fM() {
        return ticketRedemptionIconSize;
    }
}
