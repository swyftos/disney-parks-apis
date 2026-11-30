package com.disney.wdpro.ticketsandpasses.service.model.cms;

import com.google.common.base.p;
import com.google.gson.annotations.SerializedName;

/* JADX INFO: loaded from: dlr-dex\classes27.dex */
public class CMSResponse {
    private static final String CMS_KEY_ADMISSION_CALENDAR_PATH = ".ticketsandpasses.admissionCalendarPath";
    private static final String CMS_KEY_ADMISSION_CALENDAR_PATH_BELIEVE_KEY_PASS = ".ticketsandpasses.admissionCalendarPath_believe-key-pass";
    private static final String CMS_KEY_ADMISSION_CALENDAR_PATH_DREAM_KEY_PASS = ".ticketsandpasses.admissionCalendarPath_dream-key-pass";
    private static final String CMS_KEY_ADMISSION_CALENDAR_PATH_ENCHANT_KEY_PASS = ".ticketsandpasses.admissionCalendarPath_enchant-key-pass";
    private static final String CMS_KEY_ADMISSION_CALENDAR_PATH_IMAGINE_KEY_PASS = ".ticketsandpasses.admissionCalendarPath_imagine-key-pass";
    private static final String CMS_KEY_BAR_CODE_PASSES = ".dm.bar.code.info.passes";
    private static final String CMS_KEY_BAR_CODE_TIKCETS = ".dm.bar.code.info.park.tickets";
    private static final String CMS_KEY_BLOCK_OUT_INFO_TEXT = ".ticketsandpasses.blockoutcalendar.legendinfotext";
    private static final String CMS_KEY_CONTENT_EMPTY_STATE = ".ticketsandpasses.content.not.found";
    private static final String CMS_KEY_CONTENT_FORGET = ".ticketsandpasses.viewingPass.contentForget";
    private static final String CMS_KEY_CONTENT_FORGET_TITLE = ".ticketsandpasses.viewingPass.contentForget.title";
    private static final String CMS_KEY_CONTENT_LEGAL = ".ticketsandpasses.viewingPass.legalCopyDescription";
    private static final String CMS_KEY_CONTENT_RENEW = ".ticketsandpasses.viewingPass.renewingYourPassportDescription";
    private static final String CMS_KEY_CONTENT_RENEW_TITLE = ".ticketsandpasses.viewingPass.renewingPassport.title";
    private static final String CMS_KEY_CTA_REASSIGN_TICKET = ".ticketsandpasses.reservation.reassign.ticket.cta";
    private static final String CMS_KEY_DISCLAIMER = ".ticketsandpasses.viewingPass.disclaimer.title";
    private static final String CMS_KEY_ELIGIBLE_RESTRICTED_BUTTON = ".ticketsandpasses.eligible.restricted.button";
    private static final String CMS_KEY_ELIGIBLE_RESTRICTED_PLACEHOLDER = ".ticketsandpasses.eligible.restricted.placeholder";
    private static final String CMS_KEY_EPCOT_AFTER_FOUR_NO_BLOCK_OUT_DATES = ".ticketsandpasses.reservation.EpcotAfter4.noBlockoutDatesOrReservations";
    private static final String CMS_KEY_ERROR_MESSAGE = ".ticketsandpasses.delete.error.message";
    private static final String CMS_KEY_ERROR_MESSAGE_NUMBER = ".ticketsandpasses.delete.error.message.number";
    private static final String CMS_KEY_GENERAL_FINE_PRINT = ".ticketsandpasses.general.fine.print";
    private static final String CMS_KEY_INFO_HEADER_TITLE = ".ticketsandpasses.viewingPass.infoHeader.title";
    private static final String CMS_KEY_NO_RESERVATION_MESSAGE = ".ticketsandpasses.reservation.noreservation.message.content";
    private static final String CMS_KEY_PARK_TYPE_20 = ".ticketsandpasses.shared.passes.parkType.20";
    private static final String CMS_KEY_PARK_TYPE_21 = ".ticketsandpasses.shared.passes.parkType.21";
    private static final String CMS_KEY_PARK_TYPE_22 = ".ticketsandpasses.shared.passes.parkType.22";
    private static final String CMS_KEY_PARK_TYPE_LONG_20 = ".ticketsandpasses.shared.passes.parkType.long.20";
    private static final String CMS_KEY_PARK_TYPE_LONG_21 = ".ticketsandpasses.shared.passes.parkType.long.21";
    private static final String CMS_KEY_PARK_TYPE_LONG_22 = ".ticketsandpasses.shared.passes.parkType.long.22";
    private static final String CMS_KEY_PASS_INFO_FORMATTED = ".dm.whereIsIdNumber.passInfoTextFormated";
    private static final String CMS_KEY_PASS_INFO_LETTERS_AND_PASSHOLDER = ".dm.parkTicketsLettersAndNumbers";
    private static final String CMS_KEY_PASS_INFO_PHONE_NUMBER = ".dm.whereIsIdNumber.phoneNumber";
    private static final String CMS_KEY_PASS_REMINDER_KEY = ".ticketsandpasses.pass.reminder.text";
    private static final String CMS_KEY_PLATINUM_NO_BLOCK_OUT_DATES = ".ticketsandpasses.reservation.Platinum.noBlockoutDatesOrReservations";
    private static final String CMS_KEY_PLATINUM_PLUS_NO_BLOCK_OUT_DATES = ".ticketsandpasses.reservation.PlatinumPlus.noBlockoutDatesOrReservations";
    private static final String CMS_KEY_RENEWED_CONGRATULATION_DETAIL = ".ticketsandpasses.renewed_congratulation_detail";
    private static final String CMS_KEY_RENEWED_CONGRATULATION_TITLE = ".ticketsandpasses.renewed_congratulation_title";
    private static final String CMS_KEY_RENEW_AP_DESCRIPTION = ".ticketsandpasses.renew.ap.title";
    private static final String CMS_KEY_RENEW_BUTTON = ".ticketsandpasses.renew.button";
    private static final String CMS_KEY_RESERVATION_ASSISTANCE_NUMBER = ".ticketsandpasses.reservation.contactNumber";
    private static final String CMS_KEY_RESERVATION_CTA_ADMISSION_CALENDAR = ".ticketsandpasses.reservation.admission.calendar.cta";
    private static final String CMS_KEY_RESERVATION_CTA_DELETE_PASSPORT = ".ticketsandpasses.reservation.delete.passport.cta";
    private static final String CMS_KEY_RESERVATION_CTA_RESERVE_DAYS = ".ticketsandpasses.reservation.reservedays.cta";
    private static final String CMS_KEY_RESERVATION_CTA_VIEW_AND_CANCEL = ".ticketsandpasses.reservation.viewandcancel.cta";
    private static final String CMS_KEY_RESERVATION_DISCLAMER_MESSAGE = ".ticketsandpasses.reservation.disclaimer.content";
    private static final String CMS_KEY_RESERVATION_HEADER = ".ticketsandpasses.reservation.header";
    private static final String CMS_KEY_RESERVATION_IN_PENALTY_STATUS_MESSAGE = ".ticketsandpasses.reservation.inpenaltystatus.content";
    private static final String CMS_KEY_RESERVATION_NO_BLOCK_OUT_DATES_OR_RESERVATION = ".ticketsandpasses.reservation.noBlockoutDatesOrReservations";
    private static final String CMS_KEY_RESERVATION_SUBHEADER = ".ticketsandpasses.reservation.subheader";
    private static final String CMS_KEY_RESERVATION_UNAVAILABLE = ".ticketsandpasses.reservation.passDetails.reservationUnavailable";
    private static final String CMS_KEY_UPGRADE_AP_DESCRIPTION = ".ticketsandpasses.ap.upgrade.description";
    private static final String CMS_KEY_UPGRADE_AP_TITLE = ".ticketsandpasses.ap.upgrade.ap.title";
    private static final String CMS_KEY_UPGRADE_BUTTON = ".ticketsandpasses.ap.upgrade.button";
    private static final String CMS_KEY_UPGRADE_RESTRICTION_DESCRIPTION = ".ticketsandpasses.eligible.restriction.description";
    private static final String CMS_KEY_UPGRADE_RESTRICTION_TITLE = ".ticketsandpasses.upgrade.eligible.restriction.title";
    private static final String CMS_KEY_WATER_AFTER_TWO_NO_BLOCK_OUT_DATES = ".ticketsandpasses.reservation.WaterParksAfter2.noBlockoutDatesOrReservations";
    private static final String CMS_KEY_WATER_NO_BLOCK_OUT_DATES = ".ticketsandpasses.reservation.WaterParks.noBlockoutDatesOrReservations";
    private static final String DLR_CMS_RESOURCES_PREFIX = "dlr.site.cmsResourceBundle";
    private static final String WDW_CMS_RESOURCES_PREFIX = "wdw.site.cmsResourceBundle";

    @SerializedName("dlr.site.cmsResourceBundle.ticketsandpasses.reservation.header")
    private p<String> reservationHeader = p.a();

    @SerializedName("dlr.site.cmsResourceBundle.ticketsandpasses.reservation.subheader")
    private p<String> reservationSubHeader = p.a();

    @SerializedName("dlr.site.cmsResourceBundle.ticketsandpasses.reservation.noreservation.message.content")
    private p<String> noReservationMessage = p.a();

    @SerializedName("dlr.site.cmsResourceBundle.ticketsandpasses.reservation.inpenaltystatus.content")
    private p<String> reservationInPenaltyStatusContent = p.a();

    @SerializedName("dlr.site.cmsResourceBundle.ticketsandpasses.reservation.viewandcancel.cta")
    private p<String> reservationViewCancelCTA = p.a();

    @SerializedName("dlr.site.cmsResourceBundle.ticketsandpasses.reservation.reservedays.cta")
    private p<String> reservationReserveDaysCTA = p.a();

    @SerializedName("dlr.site.cmsResourceBundle.ticketsandpasses.reservation.admission.calendar.cta")
    private p<String> reservationAdmissionCalendarCTA = p.a();

    @SerializedName("wdw.site.cmsResourceBundle.ticketsandpasses.reservation.admission.calendar.cta")
    private p<String> wdwAdmissionCalendarCTA = p.a();

    @SerializedName("dlr.site.cmsResourceBundle.ticketsandpasses.reservation.delete.passport.cta")
    private p<String> reservationDeletePassportCTA = p.a();

    @SerializedName("dlr.site.cmsResourceBundle.ticketsandpasses.reservation.disclaimer.content")
    private p<String> reservationDisclaimerContent = p.a();

    @SerializedName("dlr.site.cmsResourceBundle.ticketsandpasses.reservation.contactNumber")
    private p<String> reservationAssistanceNumber = p.a();

    @SerializedName("wdw.site.cmsResourceBundle.ticketsandpasses.reservation.reassign.ticket.cta")
    private p<String> reassignTicketCTA = p.a();

    @SerializedName("dlr.site.cmsResourceBundle.ticketsandpasses.shared.passes.parkType.20")
    private p<String> parkType20 = p.a();

    @SerializedName("dlr.site.cmsResourceBundle.ticketsandpasses.shared.passes.parkType.21")
    private p<String> parkType21 = p.a();

    @SerializedName("dlr.site.cmsResourceBundle.ticketsandpasses.shared.passes.parkType.22")
    private p<String> parkType22 = p.a();

    @SerializedName("dlr.site.cmsResourceBundle.ticketsandpasses.shared.passes.parkType.long.20")
    private p<String> parkTypeLong20 = p.a();

    @SerializedName("dlr.site.cmsResourceBundle.ticketsandpasses.shared.passes.parkType.long.21")
    private p<String> parkTypeLong21 = p.a();

    @SerializedName("dlr.site.cmsResourceBundle.ticketsandpasses.shared.passes.parkType.long.22")
    private p<String> parkTypeLong22 = p.a();

    @SerializedName("dlr.site.cmsResourceBundle.ticketsandpasses.reservation.noBlockoutDatesOrReservations")
    private p<String> noBlockoutDatesOrReservations = p.a();

    @SerializedName("wdw.site.cmsResourceBundle.ticketsandpasses.reservation.Platinum.noBlockoutDatesOrReservations")
    private p<String> platinumNoBlockoutDates = p.a();

    @SerializedName("wdw.site.cmsResourceBundle.ticketsandpasses.reservation.PlatinumPlus.noBlockoutDatesOrReservations")
    private p<String> platinumPlusNoBlockoutDates = p.a();

    @SerializedName("wdw.site.cmsResourceBundle.ticketsandpasses.reservation.EpcotAfter4.noBlockoutDatesOrReservations")
    private p<String> epcotAfterFourNoBlockoutDates = p.a();

    @SerializedName("wdw.site.cmsResourceBundle.ticketsandpasses.reservation.WaterParksAfter2.noBlockoutDatesOrReservations")
    private p<String> waterAfterTwoNoBlockoutDates = p.a();

    @SerializedName("wdw.site.cmsResourceBundle.ticketsandpasses.reservation.WaterParks.noBlockoutDatesOrReservations")
    private p<String> waterNoBlockoutDates = p.a();

    @SerializedName("dlr.site.cmsResourceBundle.ticketsandpasses.reservation.passDetails.reservationUnavailable")
    private p<String> reservationUnavailable = p.a();

    @SerializedName("dlr.site.cmsResourceBundle.ticketsandpasses.general.fine.print")
    private p<String> generalFinePrint = p.a();

    @SerializedName("dlr.site.cmsResourceBundle.dm.bar.code.info.park.tickets")
    private p<String> barCodeTickets = p.a();

    @SerializedName("dlr.site.cmsResourceBundle.dm.bar.code.info.passes")
    private p<String> barCodePasses = p.a();

    @SerializedName("wdw.site.cmsResourceBundle.dm.parkTicketsLettersAndNumbers")
    private p<String> passInfoLettersAndPassholder = p.a();

    @SerializedName("wdw.site.cmsResourceBundle.dm.whereIsIdNumber.passInfoTextFormated")
    private p<String> passInfoDescriptionFormatted = p.a();

    @SerializedName("wdw.site.cmsResourceBundle.dm.whereIsIdNumber.phoneNumber")
    private p<String> passInfoPhoneNumber = p.a();

    @SerializedName("dlr.site.cmsResourceBundle.ticketsandpasses.delete.error.message")
    private p<String> errorMessage = p.a();

    @SerializedName("dlr.site.cmsResourceBundle.ticketsandpasses.delete.error.message.number")
    private p<String> errorMessageNumber = p.a();

    @SerializedName("dlr.site.cmsResourceBundle.ticketsandpasses.viewingPass.contentForget")
    private p<String> contentForget = p.a();

    @SerializedName("dlr.site.cmsResourceBundle.ticketsandpasses.viewingPass.legalCopyDescription")
    private p<String> contentLegal = p.a();

    @SerializedName("dlr.site.cmsResourceBundle.ticketsandpasses.viewingPass.renewingYourPassportDescription")
    private p<String> contentRenew = p.a();

    @SerializedName("dlr.site.cmsResourceBundle.ticketsandpasses.viewingPass.contentForget.title")
    private p<String> contentForgetTitle = p.a();

    @SerializedName("dlr.site.cmsResourceBundle.ticketsandpasses.viewingPass.disclaimer.title")
    private p<String> contentDisclaimer = p.a();

    @SerializedName("dlr.site.cmsResourceBundle.ticketsandpasses.viewingPass.renewingPassport.title")
    private p<String> contentRenewTitle = p.a();

    @SerializedName("dlr.site.cmsResourceBundle.ticketsandpasses.eligible.restriction.description")
    private p<String> upgradeRestrictionDesc = p.a();

    @SerializedName("dlr.site.cmsResourceBundle.ticketsandpasses.renew.ap.title")
    private p<String> renewAPDesc = p.a();

    @SerializedName("dlr.site.cmsResourceBundle.ticketsandpasses.upgrade.eligible.restriction.title")
    private p<String> upgradeRestrictionTitle = p.a();

    @SerializedName("dlr.site.cmsResourceBundle.ticketsandpasses.viewingPass.infoHeader.title")
    private p<String> infoHeaderTitle = p.a();

    @SerializedName("dlr.site.cmsResourceBundle.ticketsandpasses.blockoutcalendar.legendinfotext")
    private p<String> dlrBlockOutInfoText = p.a();

    @SerializedName("wdw.site.cmsResourceBundle.ticketsandpasses.blockoutcalendar.legendinfotext")
    private p<String> wdwBlockOutInfoText = p.a();

    @SerializedName("wdw.site.cmsResourceBundle.ticketsandpasses.upgrade.eligible.restriction.title")
    private p<String> wdwUpgradeRestrictionTitle = p.a();

    @SerializedName("wdw.site.cmsResourceBundle.ticketsandpasses.ap.upgrade.ap.title")
    private p<String> wdwUpgradeAPTitle = p.a();

    @SerializedName("dlr.site.cmsResourceBundle.ticketsandpasses.ap.upgrade.ap.title")
    private p<String> dlrUpgradeAPTitle = p.a();

    @SerializedName("wdw.site.cmsResourceBundle.ticketsandpasses.ap.upgrade.description")
    private p<String> wdwUpgradeAPDescription = p.a();

    @SerializedName("dlr.site.cmsResourceBundle.ticketsandpasses.ap.upgrade.description")
    private p<String> dlrUpgradeAPDescription = p.a();

    @SerializedName("wdw.site.cmsResourceBundle.ticketsandpasses.ap.upgrade.button")
    private p<String> wdwUpgradeButton = p.a();

    @SerializedName("dlr.site.cmsResourceBundle.ticketsandpasses.ap.upgrade.button")
    private p<String> dlrUpgradeButton = p.a();

    @SerializedName("wdw.site.cmsResourceBundle.ticketsandpasses.eligible.restricted.button")
    private p<String> wdwEligibleRestrictedButton = p.a();

    @SerializedName("wdw.site.cmsResourceBundle.ticketsandpasses.renew.button")
    private p<String> wdwRenewButton = p.a();

    @SerializedName("wdw.site.cmsResourceBundle.ticketsandpasses.renewed_congratulation_detail")
    private p<String> wdwRenewedCongratulationDetail = p.a();

    @SerializedName("wdw.site.cmsResourceBundle.ticketsandpasses.renewed_congratulation_title")
    private p<String> wdwRenewedCongratulationTitle = p.a();

    @SerializedName("dlr.site.cmsResourceBundle.ticketsandpasses.content.not.found")
    private p<String> dlrContentEmptyState = p.a();

    @SerializedName("wdw.site.cmsResourceBundle.ticketsandpasses.content.not.found")
    private p<String> wdwContentEmptyState = p.a();

    @SerializedName("dlr.site.cmsResourceBundle.ticketsandpasses.eligible.restricted.placeholder")
    private p<String> dlrEligibleRestrictedPlaceholder = p.a();

    @SerializedName("wdw.site.cmsResourceBundle.ticketsandpasses.eligible.restricted.placeholder")
    private p<String> wdwEligibleRestrictedPlaceholder = p.a();

    @SerializedName("dlr.site.cmsResourceBundle.ticketsandpasses.admissionCalendarPath_enchant-key-pass")
    private p<String> dlrAdmissionCalendarPathEnchantKeyPass = p.a();

    @SerializedName("dlr.site.cmsResourceBundle.ticketsandpasses.admissionCalendarPath_believe-key-pass")
    private p<String> dlrAdmissionCalendarPathBelieveKeyPass = p.a();

    @SerializedName("dlr.site.cmsResourceBundle.ticketsandpasses.admissionCalendarPath_dream-key-pass")
    private p<String> dlrAdmissionCalendarPathDreamKeyPass = p.a();

    @SerializedName("dlr.site.cmsResourceBundle.ticketsandpasses.admissionCalendarPath_imagine-key-pass")
    private p<String> dlrAdmissionCalendarPathImagineKeyPass = p.a();

    @SerializedName("dlr.site.cmsResourceBundle.ticketsandpasses.admissionCalendarPath")
    private p<String> dlrAdmissionCalendarPath = p.a();

    @SerializedName("dlr.site.cmsResourceBundle.ticketsandpasses.pass.reminder.text")
    private p<String> dlrPassReminderKey = p.a();

    public String getBarCodePasses() {
        p<String> pVar = this.barCodePasses;
        if (pVar == null) {
            return null;
        }
        return (String) pVar.h();
    }

    public String getBarCodeTickets() {
        p<String> pVar = this.barCodeTickets;
        if (pVar == null) {
            return null;
        }
        return (String) pVar.h();
    }

    public String getContentDisclaimer() {
        p<String> pVar = this.contentDisclaimer;
        if (pVar == null) {
            return null;
        }
        return (String) pVar.h();
    }

    public String getContentEmptyState() {
        p<String> pVar = this.dlrContentEmptyState;
        if (pVar == null) {
            return null;
        }
        return (String) pVar.h();
    }

    public String getContentForget() {
        p<String> pVar = this.contentForget;
        if (pVar == null) {
            return null;
        }
        return (String) pVar.h();
    }

    public String getContentForgetTitle() {
        p<String> pVar = this.contentForgetTitle;
        if (pVar == null) {
            return null;
        }
        return (String) pVar.h();
    }

    public String getContentLegal() {
        p<String> pVar = this.contentLegal;
        if (pVar == null) {
            return null;
        }
        return (String) pVar.h();
    }

    public String getContentRenew() {
        p<String> pVar = this.contentRenew;
        if (pVar == null) {
            return null;
        }
        return (String) pVar.h();
    }

    public String getContentRenewTitle() {
        p<String> pVar = this.contentRenewTitle;
        if (pVar == null) {
            return null;
        }
        return (String) pVar.h();
    }

    public String getDLRBlockOutInfoText() {
        p<String> pVar = this.dlrBlockOutInfoText;
        if (pVar == null) {
            return null;
        }
        return (String) pVar.h();
    }

    public String getDLREligibleRestrictedPlaceholder() {
        p<String> pVar = this.dlrEligibleRestrictedPlaceholder;
        if (pVar == null) {
            return null;
        }
        return (String) pVar.h();
    }

    public String getDLRUpgradeAPDescription() {
        p<String> pVar = this.dlrUpgradeAPDescription;
        if (pVar == null) {
            return null;
        }
        return (String) pVar.h();
    }

    public String getDLRUpgradeAPTitle() {
        p<String> pVar = this.dlrUpgradeAPTitle;
        if (pVar == null) {
            return null;
        }
        return (String) pVar.h();
    }

    public String getDLRUpgradeButton() {
        p<String> pVar = this.dlrUpgradeButton;
        if (pVar == null) {
            return null;
        }
        return (String) pVar.h();
    }

    public String getDlrAdmissionCalendarPath() {
        p<String> pVar = this.dlrAdmissionCalendarPath;
        if (pVar == null) {
            return null;
        }
        return (String) pVar.h();
    }

    public String getDlrAdmissionCalendarPathBelieveKeyPass() {
        p<String> pVar = this.dlrAdmissionCalendarPathBelieveKeyPass;
        if (pVar == null) {
            return null;
        }
        return (String) pVar.h();
    }

    public String getDlrAdmissionCalendarPathDreamKeyPass() {
        p<String> pVar = this.dlrAdmissionCalendarPathDreamKeyPass;
        if (pVar == null) {
            return null;
        }
        return (String) pVar.h();
    }

    public String getDlrAdmissionCalendarPathEnchantKeyPass() {
        p<String> pVar = this.dlrAdmissionCalendarPathEnchantKeyPass;
        if (pVar == null) {
            return null;
        }
        return (String) pVar.h();
    }

    public String getDlrAdmissionCalendarPathImagineKeyPass() {
        p<String> pVar = this.dlrAdmissionCalendarPathImagineKeyPass;
        if (pVar == null) {
            return null;
        }
        return (String) pVar.h();
    }

    public String getDlrPassReminderKey() {
        p<String> pVar = this.dlrPassReminderKey;
        if (pVar == null) {
            return null;
        }
        return (String) pVar.h();
    }

    public String getEpcotAfterFourNoBlockoutDates() {
        p<String> pVar = this.epcotAfterFourNoBlockoutDates;
        if (pVar == null) {
            return null;
        }
        return (String) pVar.h();
    }

    public String getErrorMessage() {
        p<String> pVar = this.errorMessage;
        if (pVar == null) {
            return null;
        }
        return (String) pVar.h();
    }

    public String getErrorMessageNumber() {
        p<String> pVar = this.errorMessageNumber;
        if (pVar == null) {
            return null;
        }
        return (String) pVar.h();
    }

    public String getGeneralFinePrint() {
        p<String> pVar = this.generalFinePrint;
        if (pVar == null) {
            return null;
        }
        return (String) pVar.h();
    }

    public String getInfoHeaderTitle() {
        p<String> pVar = this.infoHeaderTitle;
        if (pVar == null) {
            return null;
        }
        return (String) pVar.h();
    }

    public String getNoBlockoutDatesOrReservations() {
        p<String> pVar = this.noBlockoutDatesOrReservations;
        if (pVar == null) {
            return null;
        }
        return (String) pVar.h();
    }

    public String getNoReservationMessage() {
        p<String> pVar = this.noReservationMessage;
        if (pVar == null) {
            return null;
        }
        return (String) pVar.h();
    }

    public String getParkType20() {
        p<String> pVar = this.parkType20;
        if (pVar == null) {
            return null;
        }
        return (String) pVar.h();
    }

    public String getParkType21() {
        p<String> pVar = this.parkType21;
        if (pVar == null) {
            return null;
        }
        return (String) pVar.h();
    }

    public String getParkType22() {
        p<String> pVar = this.parkType22;
        if (pVar == null) {
            return null;
        }
        return (String) pVar.h();
    }

    public String getParkTypeLong20() {
        p<String> pVar = this.parkTypeLong20;
        if (pVar == null) {
            return null;
        }
        return (String) pVar.h();
    }

    public String getParkTypeLong21() {
        p<String> pVar = this.parkTypeLong21;
        if (pVar == null) {
            return null;
        }
        return (String) pVar.h();
    }

    public String getParkTypeLong22() {
        p<String> pVar = this.parkTypeLong22;
        if (pVar == null) {
            return null;
        }
        return (String) pVar.h();
    }

    public String getPassInfoDescriptionFormatted() {
        p<String> pVar = this.passInfoDescriptionFormatted;
        if (pVar == null) {
            return null;
        }
        return (String) pVar.h();
    }

    public String getPassInfoLettersAndPassholder() {
        p<String> pVar = this.passInfoLettersAndPassholder;
        if (pVar == null) {
            return null;
        }
        return (String) pVar.h();
    }

    public String getPassInfoPhoneNumber() {
        p<String> pVar = this.passInfoPhoneNumber;
        if (pVar == null) {
            return null;
        }
        return (String) pVar.h();
    }

    public String getPlatinumNoBlockoutDates() {
        p<String> pVar = this.platinumNoBlockoutDates;
        if (pVar == null) {
            return null;
        }
        return (String) pVar.h();
    }

    public String getPlatinumPlusNoBlockoutDates() {
        p<String> pVar = this.platinumPlusNoBlockoutDates;
        if (pVar == null) {
            return null;
        }
        return (String) pVar.h();
    }

    public String getReassignTicketCTA() {
        p<String> pVar = this.reassignTicketCTA;
        if (pVar == null) {
            return null;
        }
        return (String) pVar.h();
    }

    public String getRenewAPDesc() {
        p<String> pVar = this.renewAPDesc;
        if (pVar == null) {
            return null;
        }
        return (String) pVar.h();
    }

    public String getReservationAdmissionCalendarCTA() {
        p<String> pVar = this.reservationAdmissionCalendarCTA;
        if (pVar == null) {
            return null;
        }
        return (String) pVar.h();
    }

    public String getReservationAssistanceNumber() {
        p<String> pVar = this.reservationAssistanceNumber;
        if (pVar == null) {
            return null;
        }
        return (String) pVar.h();
    }

    public String getReservationDeletePassportCTA() {
        p<String> pVar = this.reservationDeletePassportCTA;
        if (pVar == null) {
            return null;
        }
        return (String) pVar.h();
    }

    public String getReservationDisclaimerContent() {
        p<String> pVar = this.reservationDisclaimerContent;
        if (pVar == null) {
            return null;
        }
        return (String) pVar.h();
    }

    public String getReservationHeader() {
        p<String> pVar = this.reservationHeader;
        if (pVar == null) {
            return null;
        }
        return (String) pVar.h();
    }

    public String getReservationInPenaltyStatusContent() {
        p<String> pVar = this.reservationInPenaltyStatusContent;
        if (pVar == null) {
            return null;
        }
        return (String) pVar.h();
    }

    public String getReservationReserveDaysCTA() {
        p<String> pVar = this.reservationReserveDaysCTA;
        if (pVar == null) {
            return null;
        }
        return (String) pVar.h();
    }

    public String getReservationSubHeader() {
        p<String> pVar = this.reservationSubHeader;
        if (pVar == null) {
            return null;
        }
        return (String) pVar.h();
    }

    public String getReservationUnavailable() {
        p<String> pVar = this.reservationUnavailable;
        if (pVar == null) {
            return null;
        }
        return (String) pVar.h();
    }

    public String getReservationViewCancelCTA() {
        p<String> pVar = this.reservationViewCancelCTA;
        if (pVar == null) {
            return null;
        }
        return (String) pVar.h();
    }

    public String getUpgradeRestrictionDesc() {
        p<String> pVar = this.upgradeRestrictionDesc;
        if (pVar == null) {
            return null;
        }
        return (String) pVar.h();
    }

    public String getUpgradeRestrictionTitle() {
        p<String> pVar = this.upgradeRestrictionTitle;
        if (pVar != null && pVar.d()) {
            return (String) this.upgradeRestrictionTitle.h();
        }
        p<String> pVar2 = this.wdwUpgradeRestrictionTitle;
        if (pVar2 == null) {
            return null;
        }
        return (String) pVar2.h();
    }

    public String getWDWAdmissionCalendarCTA() {
        p<String> pVar = this.wdwAdmissionCalendarCTA;
        if (pVar == null) {
            return null;
        }
        return (String) pVar.h();
    }

    public String getWDWBlockOutInfoText() {
        p<String> pVar = this.wdwBlockOutInfoText;
        if (pVar == null) {
            return null;
        }
        return (String) pVar.h();
    }

    public String getWDWContentEmptyState() {
        p<String> pVar = this.wdwContentEmptyState;
        if (pVar == null) {
            return null;
        }
        return (String) pVar.h();
    }

    public String getWDWEligibleRestrictedButton() {
        p<String> pVar = this.wdwEligibleRestrictedButton;
        if (pVar == null) {
            return null;
        }
        return (String) pVar.h();
    }

    public String getWDWEligibleRestrictedPlaceholder() {
        p<String> pVar = this.wdwEligibleRestrictedPlaceholder;
        if (pVar == null) {
            return null;
        }
        return (String) pVar.h();
    }

    public String getWDWRenewButton() {
        p<String> pVar = this.wdwRenewButton;
        if (pVar == null) {
            return null;
        }
        return (String) pVar.h();
    }

    public String getWDWRenewedCongratulationDetail() {
        p<String> pVar = this.wdwRenewedCongratulationDetail;
        if (pVar == null) {
            return null;
        }
        return (String) pVar.h();
    }

    public String getWDWRenewedCongratulationTitle() {
        p<String> pVar = this.wdwRenewedCongratulationTitle;
        if (pVar == null) {
            return null;
        }
        return (String) pVar.h();
    }

    public String getWDWUpgradeAPDescription() {
        p<String> pVar = this.wdwUpgradeAPDescription;
        if (pVar == null) {
            return null;
        }
        return (String) pVar.h();
    }

    public String getWDWUpgradeAPTitle() {
        p<String> pVar = this.wdwUpgradeAPTitle;
        if (pVar == null) {
            return null;
        }
        return (String) pVar.h();
    }

    public String getWDWUpgradeButton() {
        p<String> pVar = this.wdwUpgradeButton;
        if (pVar == null) {
            return null;
        }
        return (String) pVar.h();
    }

    public String getWaterAfterTwoNoBlockoutDates() {
        p<String> pVar = this.waterAfterTwoNoBlockoutDates;
        if (pVar == null) {
            return null;
        }
        return (String) pVar.h();
    }

    public String getWaterNoBlockoutDates() {
        p<String> pVar = this.waterNoBlockoutDates;
        if (pVar == null) {
            return null;
        }
        return (String) pVar.h();
    }
}
