package com.disney.wdpro.ma.detail.domain.repositories.content;

import com.disney.wdpro.ma.detail.cms.dynamicdata.MADetailCMSCommon;
import com.disney.wdpro.ma.detail.cms.dynamicdata.MADetailCMSDetails;
import com.disney.wdpro.ma.detail.cms.dynamicdata.MADetailCMSDocument;
import com.disney.wdpro.ma.detail.cms.dynamicdata.MADetailCMSFacets;
import com.disney.wdpro.ma.detail.cms.dynamicdata.MADetailCMSLabelInfo;
import com.disney.wdpro.ma.detail.cms.dynamicdata.MADetailCMSLink;
import com.disney.wdpro.ma.detail.cms.dynamicdata.di.MADetailDynamicDataScope;
import com.disney.wdpro.ma.support.core.common.TextWithAccessibility;
import com.disney.wdpro.ma.support.core.result.Result;
import com.disney.wdpro.ma.support.couchbase.dynamicdata.MagicAccessDocumentFieldsNotFoundException;
import com.disney.wdpro.ma.support.couchbase.dynamicdata.MagicAccessDynamicData;
import java.util.Map;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import ya0.o0;

/* JADX INFO: loaded from: dlr-dex\classes7.dex */
@Metadata(d1 = {"\u0000\u0088\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u001d\b\u0007\u0012\u0012\b\u0001\u0010\u0002\u001a\f\u0012\u0004\u0012\u00020\u00040\u0003j\u0002`\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u0012\u0010\b\u001a\u00020\t2\b\u0010\n\u001a\u0004\u0018\u00010\u000bH\u0002J\u0012\u0010\f\u001a\u00020\t2\b\u0010\n\u001a\u0004\u0018\u00010\u000bH\u0002J\u0012\u0010\r\u001a\u00020\t2\b\u0010\n\u001a\u0004\u0018\u00010\u000bH\u0002J\u0012\u0010\u000e\u001a\u00020\t2\b\u0010\n\u001a\u0004\u0018\u00010\u000bH\u0002J\u0018\u0010\u000f\u001a\u0012\u0012\u0004\u0012\u00020\u00110\u0010j\b\u0012\u0004\u0012\u00020\u0011`\u0012H\u0016J\u001a\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u00162\b\u0010\n\u001a\u0004\u0018\u00010\u000bH\u0002J\u0012\u0010\u0017\u001a\u00020\u00142\b\u0010\u0018\u001a\u0004\u0018\u00010\u0016H\u0002J\u001c\u0010\u0019\u001a\u0004\u0018\u00010\u001a2\b\u0010\u0015\u001a\u0004\u0018\u00010\u00162\u0006\u0010\u001b\u001a\u00020\u001cH\u0002J\u0012\u0010\u001d\u001a\u00020\u001e2\b\u0010\n\u001a\u0004\u0018\u00010\u000bH\u0002J\u001c\u0010\u001f\u001a\u00020 2\b\u0010\n\u001a\u0004\u0018\u00010\u000b2\b\u0010!\u001a\u0004\u0018\u00010\"H\u0002J&\u0010#\u001a\u00020$2\b\u0010\n\u001a\u0004\u0018\u00010\u000b2\b\u0010!\u001a\u0004\u0018\u00010\"2\b\u0010%\u001a\u0004\u0018\u00010\"H\u0002J\u001c\u0010&\u001a\u00020'2\b\u0010\n\u001a\u0004\u0018\u00010\u000b2\b\u0010!\u001a\u0004\u0018\u00010\"H\u0002J\u001c\u0010(\u001a\u00020)2\b\u0010\n\u001a\u0004\u0018\u00010\u000b2\b\u0010!\u001a\u0004\u0018\u00010\"H\u0002J\u001c\u0010*\u001a\u00020+2\b\u0010!\u001a\u0004\u0018\u00010\"2\b\u0010%\u001a\u0004\u0018\u00010\"H\u0002J\u0012\u0010,\u001a\u00020-2\b\u0010!\u001a\u0004\u0018\u00010\"H\u0002J$\u0010.\u001a\u00020/2\u0006\u0010\u0015\u001a\u00020\u00162\b\u0010\n\u001a\u0004\u0018\u00010\u000b2\b\u0010%\u001a\u0004\u0018\u00010\"H\u0002R\u0018\u0010\u0002\u001a\f\u0012\u0004\u0012\u00020\u00040\u0003j\u0002`\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u00060"}, d2 = {"Lcom/disney/wdpro/ma/detail/domain/repositories/content/PassDetailsContentRepositoryImpl;", "Lcom/disney/wdpro/ma/detail/domain/repositories/content/PassDetailsContentRepository;", "dynamicData", "Lcom/disney/wdpro/ma/support/couchbase/dynamicdata/MagicAccessDynamicData;", "Lcom/disney/wdpro/ma/detail/cms/dynamicdata/MADetailCMSDocument;", "Lcom/disney/wdpro/ma/detail/cms/dynamicdata/MADetailCMSDynamicData;", "<init>", "(Lcom/disney/wdpro/ma/support/couchbase/dynamicdata/MagicAccessDynamicData;)V", "validOn", "Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "details", "Lcom/disney/wdpro/ma/detail/cms/dynamicdata/MADetailCMSDetails;", "validStarting", "validThrough", "experiencesRemainingTotal", "getScreenContent", "Lcom/disney/wdpro/ma/support/core/result/Result;", "Lcom/disney/wdpro/ma/detail/domain/repositories/content/PassDetailsScreenContent;", "Lcom/disney/wdpro/ma/support/core/result/MAResult;", "getWhatsThisSectionContent", "Lcom/disney/wdpro/ma/detail/domain/repositories/content/WhatsThisContent;", "common", "Lcom/disney/wdpro/ma/detail/cms/dynamicdata/MADetailCMSCommon;", "getWhatsThisRHBSectionContent", MADetailCMSLabelInfo.RHB, "extractLinkText", "Lcom/disney/wdpro/ma/detail/domain/repositories/content/LinkInfo;", "key", "", "getParkPassTypeContent", "Lcom/disney/wdpro/ma/detail/domain/repositories/content/ParkPassTypeContent;", "getDASTypeContent", "Lcom/disney/wdpro/ma/detail/domain/repositories/content/DASTypeContent;", "nonStandards", "Lcom/disney/wdpro/ma/detail/cms/dynamicdata/MADetailCMSLabelInfo;", "getFDSTypeContent", "Lcom/disney/wdpro/ma/detail/domain/repositories/content/FDSTypeContent;", "fallbackType", "getRDSContent", "Lcom/disney/wdpro/ma/detail/domain/repositories/content/RDSTypeContent;", "getLRTContent", "Lcom/disney/wdpro/ma/detail/domain/repositories/content/LRTTypeContent;", "getRHBTypeContent", "Lcom/disney/wdpro/ma/detail/domain/repositories/content/RHBTypeContent;", "getOTHERContent", "Lcom/disney/wdpro/ma/detail/domain/repositories/content/OTHERTypeContent;", "getPassDetailsCommonContent", "Lcom/disney/wdpro/ma/detail/domain/repositories/content/PassDetailsCommonContent;", "ma-detail-domain_release"}, k = 1, mv = {2, 2, o0.UNKNOWN_PREFIX_VALUE}, xi = 48)
@SourceDebugExtension({"SMAP\nPassDetailsContentRepository.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PassDetailsContentRepository.kt\ncom/disney/wdpro/ma/detail/domain/repositories/content/PassDetailsContentRepositoryImpl\n+ 2 Result.kt\ncom/disney/wdpro/ma/support/core/result/ResultKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,449:1\n138#2,4:450\n1#3:454\n*S KotlinDebug\n*F\n+ 1 PassDetailsContentRepository.kt\ncom/disney/wdpro/ma/detail/domain/repositories/content/PassDetailsContentRepositoryImpl\n*L\n172#1:450,4\n*E\n"})
public final class PassDetailsContentRepositoryImpl implements PassDetailsContentRepository {

    @NotNull
    private final MagicAccessDynamicData<MADetailCMSDocument> dynamicData;

    @Inject
    public PassDetailsContentRepositoryImpl(@MADetailDynamicDataScope @NotNull MagicAccessDynamicData<MADetailCMSDocument> magicAccessDynamicData) {
        Intrinsics.checkNotNullParameter(magicAccessDynamicData, "dynamicData");
        this.dynamicData = magicAccessDynamicData;
    }

    private final TextWithAccessibility experiencesRemainingTotal(MADetailCMSDetails details) {
        String partyTitleMultiple;
        if (details == null || (partyTitleMultiple = details.getPartyTitleMultiple()) == null) {
            partyTitleMultiple = "Experiences Remaining/Total";
        }
        return new TextWithAccessibility(partyTitleMultiple, (String) null, 2, (DefaultConstructorMarker) null);
    }

    private final LinkInfo extractLinkText(MADetailCMSCommon common, String key) {
        Map<String, MADetailCMSLink> links;
        MADetailCMSLink mADetailCMSLink;
        String text;
        String link;
        if (common == null || (links = common.getLinks()) == null || (mADetailCMSLink = links.get(key)) == null || (text = mADetailCMSLink.getText()) == null || text.length() == 0 || (link = mADetailCMSLink.getLink()) == null || link.length() == 0) {
            return null;
        }
        String text2 = mADetailCMSLink.getText();
        Intrinsics.checkNotNull(text2);
        String link2 = mADetailCMSLink.getLink();
        Intrinsics.checkNotNull(link2);
        return new LinkInfo(text2, link2);
    }

    private final DASTypeContent getDASTypeContent(MADetailCMSDetails details, MADetailCMSLabelInfo nonStandards) {
        String nonStandardDasTitle;
        String experienceTypeTitle;
        String returnAt;
        String partyTitleDas;
        if (details == null || (nonStandardDasTitle = details.getNonStandardDasTitle()) == null) {
            nonStandardDasTitle = "Location Details";
        }
        TextWithAccessibility textWithAccessibility = new TextWithAccessibility(nonStandardDasTitle, (String) null, 2, (DefaultConstructorMarker) null);
        if (nonStandards == null || (experienceTypeTitle = nonStandards.getExperienceTypeTitle()) == null) {
            experienceTypeTitle = "";
        }
        TextWithAccessibility textWithAccessibility2 = new TextWithAccessibility(experienceTypeTitle, (String) null, 2, (DefaultConstructorMarker) null);
        if (details == null || (returnAt = details.getReturnAt()) == null) {
            returnAt = "Arrive at:";
        }
        TextWithAccessibility textWithAccessibility3 = new TextWithAccessibility(returnAt, (String) null, 2, (DefaultConstructorMarker) null);
        TextWithAccessibility textWithAccessibilityValidOn = validOn(details);
        if (details == null || (partyTitleDas = details.getPartyTitleDas()) == null) {
            partyTitleDas = "Party";
        }
        return new DASTypeContent(textWithAccessibility, textWithAccessibility2, textWithAccessibility3, textWithAccessibilityValidOn, new TextWithAccessibility(partyTitleDas, (String) null, 2, (DefaultConstructorMarker) null));
    }

    private final FDSTypeContent getFDSTypeContent(MADetailCMSDetails details, MADetailCMSLabelInfo nonStandards, MADetailCMSLabelInfo fallbackType) {
        String nonStandardDasTitle;
        String experienceTypeTitle;
        String experienceTitle;
        String experienceSubtitle;
        String partyTitleDas;
        if (details == null || (nonStandardDasTitle = details.getNonStandardDasTitle()) == null) {
            nonStandardDasTitle = "Location Details";
        }
        TextWithAccessibility textWithAccessibility = new TextWithAccessibility(nonStandardDasTitle, (String) null, 2, (DefaultConstructorMarker) null);
        if (nonStandards == null || (experienceTypeTitle = nonStandards.getExperienceTypeTitle()) == null) {
            experienceTypeTitle = "";
        }
        TextWithAccessibility textWithAccessibility2 = new TextWithAccessibility(experienceTypeTitle, (String) null, 2, (DefaultConstructorMarker) null);
        if (nonStandards == null || (experienceTitle = nonStandards.getExperienceTitle()) == null) {
            experienceTitle = fallbackType != null ? fallbackType.getExperienceTitle() : null;
            if (experienceTitle == null) {
                experienceTitle = "Multiple Experiences";
            }
        }
        TextWithAccessibility textWithAccessibility3 = new TextWithAccessibility(experienceTitle, (String) null, 2, (DefaultConstructorMarker) null);
        if (nonStandards == null || (experienceSubtitle = nonStandards.getExperienceSubtitle()) == null) {
            experienceSubtitle = fallbackType != null ? fallbackType.getExperienceSubtitle() : null;
            if (experienceSubtitle == null) {
                experienceSubtitle = "Multiple Theme Parks";
            }
        }
        TextWithAccessibility textWithAccessibility4 = new TextWithAccessibility(experienceSubtitle, (String) null, 2, (DefaultConstructorMarker) null);
        TextWithAccessibility textWithAccessibilityValidStarting = validStarting(details);
        TextWithAccessibility textWithAccessibilityValidThrough = validThrough(details);
        if (details == null || (partyTitleDas = details.getPartyTitleDas()) == null) {
            partyTitleDas = "Party";
        }
        return new FDSTypeContent(textWithAccessibility, textWithAccessibility2, textWithAccessibility3, textWithAccessibility4, textWithAccessibilityValidStarting, textWithAccessibilityValidThrough, new TextWithAccessibility(partyTitleDas, (String) null, 2, (DefaultConstructorMarker) null));
    }

    private final LRTTypeContent getLRTContent(MADetailCMSDetails details, MADetailCMSLabelInfo nonStandards) {
        String experienceTypeTitle;
        String guestCount;
        if (nonStandards == null || (experienceTypeTitle = nonStandards.getExperienceTypeTitle()) == null) {
            experienceTypeTitle = "";
        }
        TextWithAccessibility textWithAccessibility = new TextWithAccessibility(experienceTypeTitle, (String) null, 2, (DefaultConstructorMarker) null);
        TextWithAccessibility textWithAccessibilityValidStarting = validStarting(details);
        TextWithAccessibility textWithAccessibilityValidThrough = validThrough(details);
        if (details == null || (guestCount = details.getGuestCount()) == null) {
            guestCount = "For:";
        }
        return new LRTTypeContent(textWithAccessibility, textWithAccessibilityValidStarting, textWithAccessibilityValidThrough, new TextWithAccessibility(guestCount, (String) null, 2, (DefaultConstructorMarker) null), experiencesRemainingTotal(details));
    }

    private final OTHERTypeContent getOTHERContent(MADetailCMSLabelInfo nonStandards) {
        String experienceTypeTitle;
        String experienceTitle;
        String experienceSubtitle;
        if (nonStandards == null || (experienceTypeTitle = nonStandards.getExperienceTypeTitle()) == null) {
            experienceTypeTitle = "";
        }
        TextWithAccessibility textWithAccessibility = new TextWithAccessibility(experienceTypeTitle, (String) null, 2, (DefaultConstructorMarker) null);
        if (nonStandards == null || (experienceTitle = nonStandards.getExperienceTitle()) == null) {
            experienceTitle = "Multiple Experiences";
        }
        TextWithAccessibility textWithAccessibility2 = new TextWithAccessibility(experienceTitle, (String) null, 2, (DefaultConstructorMarker) null);
        if (nonStandards == null || (experienceSubtitle = nonStandards.getExperienceSubtitle()) == null) {
            experienceSubtitle = "Multiple Theme Parks";
        }
        return new OTHERTypeContent(textWithAccessibility, textWithAccessibility2, new TextWithAccessibility(experienceSubtitle, (String) null, 2, (DefaultConstructorMarker) null));
    }

    private final ParkPassTypeContent getParkPassTypeContent(MADetailCMSDetails details) {
        String complimentaryParkresTitle;
        String parkPassHeading;
        String allDay;
        String partyTitleSingle;
        if (details == null || (complimentaryParkresTitle = details.getComplimentaryParkresTitle()) == null) {
            complimentaryParkresTitle = "Disney Park Pass Details";
        }
        TextWithAccessibility textWithAccessibility = new TextWithAccessibility(complimentaryParkresTitle, (String) null, 2, (DefaultConstructorMarker) null);
        if (details == null || (parkPassHeading = details.getParkPassHeading()) == null) {
            parkPassHeading = "Disney Park Pass";
        }
        TextWithAccessibility textWithAccessibility2 = new TextWithAccessibility(parkPassHeading, (String) null, 2, (DefaultConstructorMarker) null);
        if (details == null || (allDay = details.getAllDay()) == null) {
            allDay = "Park Open - Close";
        }
        TextWithAccessibility textWithAccessibility3 = new TextWithAccessibility(allDay, (String) null, 2, (DefaultConstructorMarker) null);
        TextWithAccessibility textWithAccessibilityValidOn = validOn(details);
        if (details == null || (partyTitleSingle = details.getPartyTitleSingle()) == null) {
            partyTitleSingle = "Your Party";
        }
        return new ParkPassTypeContent(textWithAccessibility, textWithAccessibility2, textWithAccessibility3, textWithAccessibilityValidOn, new TextWithAccessibility(partyTitleSingle, (String) null, 2, (DefaultConstructorMarker) null));
    }

    private final PassDetailsCommonContent getPassDetailsCommonContent(MADetailCMSCommon common, MADetailCMSDetails details, MADetailCMSLabelInfo fallbackType) {
        String experienceTitle;
        String experienceSubtitle;
        String nonStandardTitle;
        String guestCount;
        String cancelButtonLabel;
        String cancelButtonLabelAccessibility;
        String locationButtonLabel;
        String locationButtonLabelAccessibility;
        String thrillTypeTitle;
        String guestsMustBeTitle;
        String guestsCanBeTitle;
        String agesTitle;
        String mapButtonLabel;
        String arriveBetween;
        String arrivalWindow;
        String otherInformationTitle;
        String otherInformationGroupAccessibilityTitle;
        String healthAdvisoryTitle;
        String healthAdvisoryMessage;
        String redeemCtaTitle;
        String operatingHoursTitle;
        MADetailCMSFacets facets = details != null ? details.getFacets() : null;
        if (fallbackType == null || (experienceTitle = fallbackType.getExperienceTitle()) == null) {
            experienceTitle = "Multiple Experiences";
        }
        if (fallbackType == null || (experienceSubtitle = fallbackType.getExperienceSubtitle()) == null) {
            experienceSubtitle = "Multiple Theme Parks";
        }
        if (details == null || (nonStandardTitle = details.getNonStandardTitle()) == null) {
            nonStandardTitle = "Experience Detail";
        }
        TextWithAccessibility textWithAccessibility = new TextWithAccessibility(nonStandardTitle, (String) null, 2, (DefaultConstructorMarker) null);
        TextWithAccessibility textWithAccessibility2 = new TextWithAccessibility(experienceTitle, (String) null, 2, (DefaultConstructorMarker) null);
        TextWithAccessibility textWithAccessibility3 = new TextWithAccessibility(experienceSubtitle, (String) null, 2, (DefaultConstructorMarker) null);
        TextWithAccessibility textWithAccessibilityValidStarting = validStarting(details);
        TextWithAccessibility textWithAccessibilityValidThrough = validThrough(details);
        if (details == null || (guestCount = details.getGuestCount()) == null) {
            guestCount = "For:";
        }
        TextWithAccessibility textWithAccessibility4 = new TextWithAccessibility(guestCount, (String) null, 2, (DefaultConstructorMarker) null);
        TextWithAccessibility textWithAccessibilityExperiencesRemainingTotal = experiencesRemainingTotal(details);
        if (details == null || (cancelButtonLabel = details.getCancelButtonLabel()) == null) {
            cancelButtonLabel = "Cancel";
        }
        if (details == null || (cancelButtonLabelAccessibility = details.getCancelButtonLabelAccessibility()) == null) {
            cancelButtonLabelAccessibility = "Cancel this Experience";
        }
        TextWithAccessibility textWithAccessibility5 = new TextWithAccessibility(cancelButtonLabel, cancelButtonLabelAccessibility);
        if (details == null || (locationButtonLabel = details.getLocationButtonLabel()) == null) {
            locationButtonLabel = "Get Directions";
        }
        if (details == null || (locationButtonLabelAccessibility = details.getLocationButtonLabelAccessibility()) == null) {
            locationButtonLabelAccessibility = "Find this Experience's location on the map";
        }
        TextWithAccessibility textWithAccessibility6 = new TextWithAccessibility(locationButtonLabel, locationButtonLabelAccessibility);
        if (facets == null || (thrillTypeTitle = facets.getThrillTypeTitle()) == null) {
            thrillTypeTitle = "Thrill Type";
        }
        TextWithAccessibility textWithAccessibility7 = new TextWithAccessibility(thrillTypeTitle, (String) null, 2, (DefaultConstructorMarker) null);
        if (facets == null || (guestsMustBeTitle = facets.getGuestsMustBeTitle()) == null) {
            guestsMustBeTitle = "Guests Must Be";
        }
        MADetailCMSFacets mADetailCMSFacets = facets;
        TextWithAccessibility textWithAccessibility8 = new TextWithAccessibility(guestsMustBeTitle, (String) null, 2, (DefaultConstructorMarker) null);
        if (mADetailCMSFacets == null || (guestsCanBeTitle = mADetailCMSFacets.getGuestsCanBeTitle()) == null) {
            guestsCanBeTitle = "Guests Can Be";
        }
        TextWithAccessibility textWithAccessibility9 = new TextWithAccessibility(guestsCanBeTitle, (String) null, 2, (DefaultConstructorMarker) null);
        if (mADetailCMSFacets == null || (agesTitle = mADetailCMSFacets.getAgesTitle()) == null) {
            agesTitle = "Ages";
        }
        TextWithAccessibility textWithAccessibility10 = new TextWithAccessibility(agesTitle, (String) null, 2, (DefaultConstructorMarker) null);
        if (details == null || (mapButtonLabel = details.getMapButtonLabel()) == null) {
            mapButtonLabel = "Find on Map";
        }
        TextWithAccessibility textWithAccessibility11 = new TextWithAccessibility(mapButtonLabel, (String) null, 2, (DefaultConstructorMarker) null);
        if (details == null || (arriveBetween = details.getArriveBetween()) == null) {
            arriveBetween = "Arrive between:";
        }
        TextWithAccessibility textWithAccessibility12 = new TextWithAccessibility(arriveBetween, (String) null, 2, (DefaultConstructorMarker) null);
        if (details == null || (arrivalWindow = details.getArrivalWindow()) == null) {
            arrivalWindow = "Arrival Window:";
        }
        TextWithAccessibility textWithAccessibility13 = new TextWithAccessibility(arrivalWindow, (String) null, 2, (DefaultConstructorMarker) null);
        String showTimeLabel = common.getShowTimeLabel();
        TextWithAccessibility textWithAccessibility14 = new TextWithAccessibility(showTimeLabel == null ? "Showtime:" : showTimeLabel, (String) null, 2, (DefaultConstructorMarker) null);
        if (details == null || (otherInformationTitle = details.getOtherInformationTitle()) == null) {
            otherInformationTitle = "Accessibility & Other Information";
        }
        TextWithAccessibility textWithAccessibility15 = new TextWithAccessibility(otherInformationTitle, (String) null, 2, (DefaultConstructorMarker) null);
        if (details == null || (otherInformationGroupAccessibilityTitle = details.getOtherInformationGroupAccessibilityTitle()) == null) {
            otherInformationGroupAccessibilityTitle = "Accessibility";
        }
        TextWithAccessibility textWithAccessibility16 = new TextWithAccessibility(otherInformationGroupAccessibilityTitle, (String) null, 2, (DefaultConstructorMarker) null);
        if (details == null || (healthAdvisoryTitle = details.getHealthAdvisoryTitle()) == null) {
            healthAdvisoryTitle = "Warning!";
        }
        TextWithAccessibility textWithAccessibility17 = new TextWithAccessibility(healthAdvisoryTitle, (String) null, 2, (DefaultConstructorMarker) null);
        TextWithAccessibility textWithAccessibilityValidOn = validOn(details);
        if (details == null || (healthAdvisoryMessage = details.getHealthAdvisoryMessage()) == null) {
            healthAdvisoryMessage = "For safety, you should be in good health and free from high blood pressure, heart, back or neck problems, motion sickness, or other conditions that could be aggravated by this adventure. Expectant mothers should not ride.";
        }
        TextWithAccessibility textWithAccessibility18 = new TextWithAccessibility(healthAdvisoryMessage, (String) null, 2, (DefaultConstructorMarker) null);
        if (details == null || (redeemCtaTitle = details.getRedeemCtaTitle()) == null) {
            redeemCtaTitle = "Redeem";
        }
        TextWithAccessibility textWithAccessibility19 = new TextWithAccessibility(redeemCtaTitle, (String) null, 2, (DefaultConstructorMarker) null);
        if (mADetailCMSFacets == null || (operatingHoursTitle = mADetailCMSFacets.getOperatingHoursTitle()) == null) {
            operatingHoursTitle = "Operating Hours";
        }
        TextWithAccessibility textWithAccessibility20 = new TextWithAccessibility(operatingHoursTitle, (String) null, 2, (DefaultConstructorMarker) null);
        String nextShowtimeLabel = common.getNextShowtimeLabel();
        if (nextShowtimeLabel == null) {
            nextShowtimeLabel = "Next Showtime";
        }
        TextWithAccessibility textWithAccessibility21 = new TextWithAccessibility(nextShowtimeLabel, (String) null, 2, (DefaultConstructorMarker) null);
        String showtimesLabel = common.getShowtimesLabel();
        if (showtimesLabel == null) {
            showtimesLabel = "Showtimes";
        }
        TextWithAccessibility textWithAccessibility22 = new TextWithAccessibility(showtimesLabel, (String) null, 2, (DefaultConstructorMarker) null);
        String showTimeLabel2 = common.getShowTimeLabel();
        TextWithAccessibility textWithAccessibility23 = new TextWithAccessibility(showTimeLabel2 == null ? "Showtime:" : showTimeLabel2, (String) null, 2, (DefaultConstructorMarker) null);
        String offerTimeLabel = common.getOfferTimeLabel();
        if (offerTimeLabel == null) {
            offerTimeLabel = "Redeem After: ";
        }
        TextWithAccessibility textWithAccessibility24 = new TextWithAccessibility(offerTimeLabel, (String) null, 2, (DefaultConstructorMarker) null);
        String offerTimeShowTimeLabel = common.getOfferTimeShowTimeLabel();
        if (offerTimeShowTimeLabel == null) {
            offerTimeShowTimeLabel = "Redeem between: ";
        }
        TextWithAccessibility textWithAccessibility25 = new TextWithAccessibility(offerTimeShowTimeLabel, (String) null, 2, (DefaultConstructorMarker) null);
        String extendedShowtimesLabel = common.getExtendedShowtimesLabel();
        if (extendedShowtimesLabel == null) {
            extendedShowtimesLabel = "Extended Showtimes";
        }
        TextWithAccessibility textWithAccessibility26 = new TextWithAccessibility(extendedShowtimesLabel, (String) null, 2, (DefaultConstructorMarker) null);
        String extendedHoursLabel = common.getExtendedHoursLabel();
        if (extendedHoursLabel == null) {
            extendedHoursLabel = "Extended Hours";
        }
        TextWithAccessibility textWithAccessibility27 = new TextWithAccessibility(extendedHoursLabel, (String) null, 2, (DefaultConstructorMarker) null);
        String earlyEntryLabel = common.getEarlyEntryLabel();
        if (earlyEntryLabel == null) {
            earlyEntryLabel = "Early Entry";
        }
        TextWithAccessibility textWithAccessibility28 = new TextWithAccessibility(earlyEntryLabel, (String) null, 2, (DefaultConstructorMarker) null);
        String extendedEveningLabel = common.getExtendedEveningLabel();
        if (extendedEveningLabel == null) {
            extendedEveningLabel = "Extended Evening";
        }
        TextWithAccessibility textWithAccessibility29 = new TextWithAccessibility(extendedEveningLabel, (String) null, 2, (DefaultConstructorMarker) null);
        String specialTicketedEventLabel = common.getSpecialTicketedEventLabel();
        if (specialTicketedEventLabel == null) {
            specialTicketedEventLabel = "Special Ticketed Event";
        }
        TextWithAccessibility textWithAccessibility30 = new TextWithAccessibility(specialTicketedEventLabel, (String) null, 2, (DefaultConstructorMarker) null);
        String unknownResortGuest = common.getUnknownResortGuest();
        if (unknownResortGuest == null) {
            unknownResortGuest = "";
        }
        return new PassDetailsCommonContent(textWithAccessibility, textWithAccessibility2, textWithAccessibility3, textWithAccessibilityValidStarting, textWithAccessibilityValidThrough, textWithAccessibility4, textWithAccessibilityExperiencesRemainingTotal, textWithAccessibility5, textWithAccessibility6, textWithAccessibility7, textWithAccessibility8, textWithAccessibility9, textWithAccessibility10, textWithAccessibility11, textWithAccessibility12, textWithAccessibility13, textWithAccessibility14, textWithAccessibilityValidOn, textWithAccessibility15, textWithAccessibility16, textWithAccessibility17, textWithAccessibility18, textWithAccessibility20, textWithAccessibility21, textWithAccessibility22, textWithAccessibility19, textWithAccessibility24, textWithAccessibility25, textWithAccessibility23, textWithAccessibility26, textWithAccessibility27, textWithAccessibility28, textWithAccessibility29, textWithAccessibility30, new TextWithAccessibility(unknownResortGuest, (String) null, 2, (DefaultConstructorMarker) null));
    }

    private final RDSTypeContent getRDSContent(MADetailCMSDetails details, MADetailCMSLabelInfo nonStandards) {
        String experienceTypeTitle;
        String guestCount;
        if (nonStandards == null || (experienceTypeTitle = nonStandards.getExperienceTypeTitle()) == null) {
            experienceTypeTitle = "";
        }
        TextWithAccessibility textWithAccessibility = new TextWithAccessibility(experienceTypeTitle, (String) null, 2, (DefaultConstructorMarker) null);
        TextWithAccessibility textWithAccessibilityValidStarting = validStarting(details);
        TextWithAccessibility textWithAccessibilityValidThrough = validThrough(details);
        if (details == null || (guestCount = details.getGuestCount()) == null) {
            guestCount = "For:";
        }
        return new RDSTypeContent(textWithAccessibility, textWithAccessibilityValidStarting, textWithAccessibilityValidThrough, new TextWithAccessibility(guestCount, (String) null, 2, (DefaultConstructorMarker) null), experiencesRemainingTotal(details));
    }

    private final RHBTypeContent getRHBTypeContent(MADetailCMSLabelInfo nonStandards, MADetailCMSLabelInfo fallbackType) {
        String experienceTypeTitle;
        String experienceTitle;
        String experienceSubtitle;
        if (nonStandards == null || (experienceTypeTitle = nonStandards.getExperienceTypeTitle()) == null) {
            experienceTypeTitle = "";
        }
        TextWithAccessibility textWithAccessibility = new TextWithAccessibility(experienceTypeTitle, (String) null, 2, (DefaultConstructorMarker) null);
        if (nonStandards == null || (experienceTitle = nonStandards.getExperienceTitle()) == null) {
            experienceTitle = fallbackType != null ? fallbackType.getExperienceTitle() : null;
            if (experienceTitle == null) {
                experienceTitle = "Multiple Experiences";
            }
        }
        TextWithAccessibility textWithAccessibility2 = new TextWithAccessibility(experienceTitle, (String) null, 2, (DefaultConstructorMarker) null);
        if (nonStandards == null || (experienceSubtitle = nonStandards.getExperienceSubtitle()) == null) {
            experienceSubtitle = fallbackType != null ? fallbackType.getExperienceSubtitle() : null;
            if (experienceSubtitle == null) {
                experienceSubtitle = "Multiple Theme Parks";
            }
        }
        return new RHBTypeContent(textWithAccessibility, textWithAccessibility2, new TextWithAccessibility(experienceSubtitle, (String) null, 2, (DefaultConstructorMarker) null));
    }

    private final WhatsThisContent getWhatsThisRHBSectionContent(MADetailCMSCommon rhb) {
        String whatsThisHeading;
        String whatsThisHeadingAccessibility;
        String updateExperienceHeading;
        String updateExperienceHeadingAccessibility;
        String whatsThisSingleExperienceDescription;
        String whatsThisSingleExperienceDescriptionAccessibility;
        String whatsThisMultipleExperienceDescription;
        String whatsThisMultipleExperienceDescriptionAccessibility;
        String updateSingleExperienceDescription;
        String updateSingleExperienceDescriptionAccessibility;
        String updateMultipleExperienceDescriptionAccessibility;
        String findOutWhereYouCanGo;
        String updateMultipleExperienceDescription;
        TextWithAccessibility.Companion companion = TextWithAccessibility.Companion;
        String str = "";
        if (rhb == null || (whatsThisHeading = rhb.getWhatsThisHeading()) == null) {
            whatsThisHeading = "";
        }
        if (rhb == null || (whatsThisHeadingAccessibility = rhb.getWhatsThisHeadingAccessibility()) == null || whatsThisHeadingAccessibility.length() <= 0) {
            whatsThisHeadingAccessibility = null;
        }
        TextWithAccessibility accessibilityText = companion.toAccessibilityText(whatsThisHeading, whatsThisHeadingAccessibility);
        if (rhb == null || (updateExperienceHeading = rhb.getUpdateExperienceHeading()) == null) {
            updateExperienceHeading = "";
        }
        if (rhb == null || (updateExperienceHeadingAccessibility = rhb.getUpdateExperienceHeadingAccessibility()) == null || updateExperienceHeadingAccessibility.length() <= 0) {
            updateExperienceHeadingAccessibility = null;
        }
        TextWithAccessibility accessibilityText2 = companion.toAccessibilityText(updateExperienceHeading, updateExperienceHeadingAccessibility);
        if (rhb == null || (whatsThisSingleExperienceDescription = rhb.getWhatsThisSingleExperienceDescription()) == null) {
            whatsThisSingleExperienceDescription = "";
        }
        if (rhb == null || (whatsThisSingleExperienceDescriptionAccessibility = rhb.getWhatsThisSingleExperienceDescriptionAccessibility()) == null || whatsThisSingleExperienceDescriptionAccessibility.length() <= 0) {
            whatsThisSingleExperienceDescriptionAccessibility = null;
        }
        TextDescriptionWithLink textDescriptionWithLink = new TextDescriptionWithLink(companion.toAccessibilityText(whatsThisSingleExperienceDescription, whatsThisSingleExperienceDescriptionAccessibility), extractLinkText(rhb, "whatsThisSingleExperienceDescription"));
        if (rhb == null || (whatsThisMultipleExperienceDescription = rhb.getWhatsThisMultipleExperienceDescription()) == null) {
            whatsThisMultipleExperienceDescription = "";
        }
        if (rhb == null || (whatsThisMultipleExperienceDescriptionAccessibility = rhb.getWhatsThisMultipleExperienceDescriptionAccessibility()) == null || whatsThisMultipleExperienceDescriptionAccessibility.length() <= 0) {
            whatsThisMultipleExperienceDescriptionAccessibility = null;
        }
        TextDescriptionWithLink textDescriptionWithLink2 = new TextDescriptionWithLink(companion.toAccessibilityText(whatsThisMultipleExperienceDescription, whatsThisMultipleExperienceDescriptionAccessibility), extractLinkText(rhb, "whatsThisMultipleExperienceDescription"));
        if (rhb == null || (updateSingleExperienceDescription = rhb.getUpdateSingleExperienceDescription()) == null) {
            updateSingleExperienceDescription = "";
        }
        if (rhb == null || (updateSingleExperienceDescriptionAccessibility = rhb.getUpdateSingleExperienceDescriptionAccessibility()) == null || updateSingleExperienceDescriptionAccessibility.length() <= 0) {
            updateSingleExperienceDescriptionAccessibility = null;
        }
        TextDescriptionWithLink textDescriptionWithLink3 = new TextDescriptionWithLink(companion.toAccessibilityText(updateSingleExperienceDescription, updateSingleExperienceDescriptionAccessibility), extractLinkText(rhb, "updateSingleExperienceDescription"));
        if (rhb != null && (updateMultipleExperienceDescription = rhb.getUpdateMultipleExperienceDescription()) != null) {
            str = updateMultipleExperienceDescription;
        }
        if (rhb == null || (updateMultipleExperienceDescriptionAccessibility = rhb.getUpdateMultipleExperienceDescriptionAccessibility()) == null || updateMultipleExperienceDescriptionAccessibility.length() <= 0) {
            updateMultipleExperienceDescriptionAccessibility = null;
        }
        TextDescriptionWithLink textDescriptionWithLink4 = new TextDescriptionWithLink(companion.toAccessibilityText(str, updateMultipleExperienceDescriptionAccessibility), extractLinkText(rhb, "updateMultipleExperienceDescription"));
        if (rhb == null || (findOutWhereYouCanGo = rhb.getFindOutWhereYouCanGo()) == null) {
            findOutWhereYouCanGo = "Find out where you can go";
        }
        return new WhatsThisContent(accessibilityText, accessibilityText2, textDescriptionWithLink, textDescriptionWithLink2, textDescriptionWithLink3, textDescriptionWithLink4, new TextWithAccessibility(findOutWhereYouCanGo, (String) null, 2, (DefaultConstructorMarker) null));
    }

    private final WhatsThisContent getWhatsThisSectionContent(MADetailCMSCommon common, MADetailCMSDetails details) {
        String findOut;
        TextWithAccessibility.Companion companion = TextWithAccessibility.Companion;
        String whatsThisHeading = common.getWhatsThisHeading();
        if (whatsThisHeading == null) {
            whatsThisHeading = "";
        }
        String whatsThisHeadingAccessibility = common.getWhatsThisHeadingAccessibility();
        if (whatsThisHeadingAccessibility == null || whatsThisHeadingAccessibility.length() <= 0) {
            whatsThisHeadingAccessibility = null;
        }
        TextWithAccessibility accessibilityText = companion.toAccessibilityText(whatsThisHeading, whatsThisHeadingAccessibility);
        String updateExperienceHeading = common.getUpdateExperienceHeading();
        if (updateExperienceHeading == null) {
            updateExperienceHeading = "";
        }
        String updateExperienceHeadingAccessibility = common.getUpdateExperienceHeadingAccessibility();
        if (updateExperienceHeadingAccessibility == null || updateExperienceHeadingAccessibility.length() <= 0) {
            updateExperienceHeadingAccessibility = null;
        }
        TextWithAccessibility accessibilityText2 = companion.toAccessibilityText(updateExperienceHeading, updateExperienceHeadingAccessibility);
        String whatsThisSingleExperienceDescription = common.getWhatsThisSingleExperienceDescription();
        if (whatsThisSingleExperienceDescription == null) {
            whatsThisSingleExperienceDescription = "";
        }
        String whatsThisSingleExperienceDescriptionAccessibility = common.getWhatsThisSingleExperienceDescriptionAccessibility();
        if (whatsThisSingleExperienceDescriptionAccessibility == null || whatsThisSingleExperienceDescriptionAccessibility.length() <= 0) {
            whatsThisSingleExperienceDescriptionAccessibility = null;
        }
        TextDescriptionWithLink textDescriptionWithLink = new TextDescriptionWithLink(companion.toAccessibilityText(whatsThisSingleExperienceDescription, whatsThisSingleExperienceDescriptionAccessibility), extractLinkText(common, "whatsThisSingleExperienceDescription"));
        String whatsThisMultipleExperienceDescription = common.getWhatsThisMultipleExperienceDescription();
        if (whatsThisMultipleExperienceDescription == null) {
            whatsThisMultipleExperienceDescription = "";
        }
        String whatsThisMultipleExperienceDescriptionAccessibility = common.getWhatsThisMultipleExperienceDescriptionAccessibility();
        if (whatsThisMultipleExperienceDescriptionAccessibility == null || whatsThisMultipleExperienceDescriptionAccessibility.length() <= 0) {
            whatsThisMultipleExperienceDescriptionAccessibility = null;
        }
        TextDescriptionWithLink textDescriptionWithLink2 = new TextDescriptionWithLink(companion.toAccessibilityText(whatsThisMultipleExperienceDescription, whatsThisMultipleExperienceDescriptionAccessibility), extractLinkText(common, "whatsThisMultipleExperienceDescription"));
        String updateSingleExperienceDescription = common.getUpdateSingleExperienceDescription();
        if (updateSingleExperienceDescription == null) {
            updateSingleExperienceDescription = "";
        }
        String updateSingleExperienceDescriptionAccessibility = common.getUpdateSingleExperienceDescriptionAccessibility();
        if (updateSingleExperienceDescriptionAccessibility == null || updateSingleExperienceDescriptionAccessibility.length() <= 0) {
            updateSingleExperienceDescriptionAccessibility = null;
        }
        TextDescriptionWithLink textDescriptionWithLink3 = new TextDescriptionWithLink(companion.toAccessibilityText(updateSingleExperienceDescription, updateSingleExperienceDescriptionAccessibility), extractLinkText(common, "updateSingleExperienceDescription"));
        String updateMultipleExperienceDescription = common.getUpdateMultipleExperienceDescription();
        String str = updateMultipleExperienceDescription != null ? updateMultipleExperienceDescription : "";
        String updateMultipleExperienceDescriptionAccessibility = common.getUpdateMultipleExperienceDescriptionAccessibility();
        if (updateMultipleExperienceDescriptionAccessibility == null || updateMultipleExperienceDescriptionAccessibility.length() <= 0) {
            updateMultipleExperienceDescriptionAccessibility = null;
        }
        TextDescriptionWithLink textDescriptionWithLink4 = new TextDescriptionWithLink(companion.toAccessibilityText(str, updateMultipleExperienceDescriptionAccessibility), extractLinkText(common, "updateMultipleExperienceDescription"));
        if (details == null || (findOut = details.getFindOut()) == null) {
            findOut = "Find out where you can go";
        }
        return new WhatsThisContent(accessibilityText, accessibilityText2, textDescriptionWithLink, textDescriptionWithLink2, textDescriptionWithLink3, textDescriptionWithLink4, new TextWithAccessibility(findOut, (String) null, 2, (DefaultConstructorMarker) null));
    }

    private final TextWithAccessibility validOn(MADetailCMSDetails details) {
        String validOn;
        if (details == null || (validOn = details.getValidOn()) == null) {
            validOn = "Valid on:";
        }
        return new TextWithAccessibility(validOn, (String) null, 2, (DefaultConstructorMarker) null);
    }

    private final TextWithAccessibility validStarting(MADetailCMSDetails details) {
        String validStarting;
        if (details == null || (validStarting = details.getValidStarting()) == null) {
            validStarting = "Valid starting:";
        }
        return new TextWithAccessibility(validStarting, (String) null, 2, (DefaultConstructorMarker) null);
    }

    private final TextWithAccessibility validThrough(MADetailCMSDetails details) {
        String validThrough;
        if (details == null || (validThrough = details.getValidThrough()) == null) {
            validThrough = "Valid through:";
        }
        return new TextWithAccessibility(validThrough, (String) null, 2, (DefaultConstructorMarker) null);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: com.disney.wdpro.ma.support.couchbase.dynamicdata.MagicAccessDocumentFieldsNotFoundException */
    @Override // com.disney.wdpro.ma.detail.domain.repositories.content.PassDetailsContentRepository
    @NotNull
    public Result<PassDetailsScreenContent> getScreenContent() throws MagicAccessDocumentFieldsNotFoundException {
        Map<String, MADetailCMSLabelInfo> experienceTypes;
        MADetailCMSCommon common;
        try {
            MADetailCMSDocument mADetailCMSDocument = (MADetailCMSDocument) this.dynamicData.getDocument();
            if (mADetailCMSDocument == null || (experienceTypes = mADetailCMSDocument.getExperienceTypes()) == null) {
                throw new MagicAccessDocumentFieldsNotFoundException(this.dynamicData.getDocumentId(), "experienceTypes", (String) null, 4, (DefaultConstructorMarker) null);
            }
            MADetailCMSDocument mADetailCMSDocument2 = (MADetailCMSDocument) this.dynamicData.getDocument();
            if (mADetailCMSDocument2 == null || (common = mADetailCMSDocument2.getCommon()) == null) {
                throw new MagicAccessDocumentFieldsNotFoundException(this.dynamicData.getDocumentId(), "common", (String) null, 4, (DefaultConstructorMarker) null);
            }
            MADetailCMSDocument mADetailCMSDocument3 = (MADetailCMSDocument) this.dynamicData.getDocument();
            MADetailCMSDetails details = mADetailCMSDocument3 != null ? mADetailCMSDocument3.getDetails() : null;
            MADetailCMSDocument mADetailCMSDocument4 = (MADetailCMSDocument) this.dynamicData.getDocument();
            MADetailCMSCommon rhb = mADetailCMSDocument4 != null ? mADetailCMSDocument4.getRhb() : null;
            MADetailCMSLabelInfo mADetailCMSLabelInfo = experienceTypes.get(MADetailCMSLabelInfo.OTHER);
            return new Result.Success(new PassDetailsScreenContent(getParkPassTypeContent(details), getDASTypeContent(details, experienceTypes.get(MADetailCMSLabelInfo.DAS)), getFDSTypeContent(details, experienceTypes.get(MADetailCMSLabelInfo.FDS), mADetailCMSLabelInfo), getRDSContent(details, experienceTypes.get(MADetailCMSLabelInfo.RDS)), getLRTContent(details, experienceTypes.get(MADetailCMSLabelInfo.LRT)), getRHBTypeContent(experienceTypes.get(MADetailCMSLabelInfo.RHB), mADetailCMSLabelInfo), getOTHERContent(experienceTypes.get(MADetailCMSLabelInfo.OTHER)), getPassDetailsCommonContent(common, details, mADetailCMSLabelInfo), getWhatsThisSectionContent(common, details), getWhatsThisRHBSectionContent(rhb)));
        } catch (Exception e) {
            return new Result.Failure(e);
        }
    }
}
