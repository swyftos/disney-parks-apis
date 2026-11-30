package com.disney.wdpro.recommender.cms.database.dto.model;

import com.fasterxml.jackson.annotation.JsonAutoDetect;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes23.dex */
@JsonIgnoreProperties(ignoreUnknown = true)
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\bV\n\u0002\u0010\b\n\u0002\bo\b\u0007\u0018\u0000 Ê\u00012\u00020\u0001:\u0002Ê\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\u0004\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\tR\u001a\u0010\n\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\u0007\"\u0004\b\f\u0010\tR\u001a\u0010\r\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\u0007\"\u0004\b\u000f\u0010\tR\u001a\u0010\u0010\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\u0007\"\u0004\b\u0012\u0010\tR\u001a\u0010\u0013\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0014\u0010\u0007\"\u0004\b\u0015\u0010\tR\u001a\u0010\u0016\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0017\u0010\u0007\"\u0004\b\u0018\u0010\tR\u001a\u0010\u0019\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001a\u0010\u0007\"\u0004\b\u001b\u0010\tR\u001a\u0010\u001c\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001d\u0010\u0007\"\u0004\b\u001e\u0010\tR\u001a\u0010\u001f\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b \u0010\u0007\"\u0004\b!\u0010\tR\u001a\u0010\"\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b#\u0010\u0007\"\u0004\b$\u0010\tR\u001a\u0010%\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b&\u0010\u0007\"\u0004\b'\u0010\tR\u001a\u0010(\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b)\u0010\u0007\"\u0004\b*\u0010\tR\u001a\u0010+\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b,\u0010\u0007\"\u0004\b-\u0010\tR\u001a\u0010.\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b/\u0010\u0007\"\u0004\b0\u0010\tR\u001a\u00101\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b2\u0010\u0007\"\u0004\b3\u0010\tR\u001a\u00104\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b5\u0010\u0007\"\u0004\b6\u0010\tR\u001a\u00107\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b8\u0010\u0007\"\u0004\b9\u0010\tR\u001a\u0010:\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b;\u0010\u0007\"\u0004\b<\u0010\tR\u001a\u0010=\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b>\u0010\u0007\"\u0004\b?\u0010\tR\u001a\u0010@\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bA\u0010\u0007\"\u0004\bB\u0010\tR\u001a\u0010C\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bD\u0010\u0007\"\u0004\bE\u0010\tR\u001a\u0010F\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bG\u0010\u0007\"\u0004\bH\u0010\tR\u001a\u0010I\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bJ\u0010\u0007\"\u0004\bK\u0010\tR\u001a\u0010L\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bM\u0010\u0007\"\u0004\bN\u0010\tR\u001a\u0010O\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bP\u0010\u0007\"\u0004\bQ\u0010\tR\u001a\u0010R\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bS\u0010\u0007\"\u0004\bT\u0010\tR\u001a\u0010U\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bV\u0010\u0007\"\u0004\bW\u0010\tR\u001a\u0010X\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bY\u0010\u0007\"\u0004\bZ\u0010\tR\u001a\u0010[\u001a\u00020\\X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b]\u0010^\"\u0004\b_\u0010`R\u001a\u0010a\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bb\u0010\u0007\"\u0004\bc\u0010\tR\u001a\u0010d\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\be\u0010\u0007\"\u0004\bf\u0010\tR\u001a\u0010g\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bh\u0010\u0007\"\u0004\bi\u0010\tR\u001a\u0010j\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bk\u0010\u0007\"\u0004\bl\u0010\tR\u001a\u0010m\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bn\u0010\u0007\"\u0004\bo\u0010\tR\u001a\u0010p\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bq\u0010\u0007\"\u0004\br\u0010\tR\u001a\u0010s\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bt\u0010\u0007\"\u0004\bu\u0010\tR\u001a\u0010v\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bw\u0010\u0007\"\u0004\bx\u0010\tR\u001a\u0010y\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bz\u0010\u0007\"\u0004\b{\u0010\tR\u001a\u0010|\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b}\u0010\u0007\"\u0004\b~\u0010\tR\u001c\u0010\u007f\u001a\u00020\u0005X\u0086\u000e¢\u0006\u0010\n\u0000\u001a\u0005\b\u0080\u0001\u0010\u0007\"\u0005\b\u0081\u0001\u0010\tR\u001d\u0010\u0082\u0001\u001a\u00020\u0005X\u0086\u000e¢\u0006\u0010\n\u0000\u001a\u0005\b\u0083\u0001\u0010\u0007\"\u0005\b\u0084\u0001\u0010\tR\u001d\u0010\u0085\u0001\u001a\u00020\u0005X\u0086\u000e¢\u0006\u0010\n\u0000\u001a\u0005\b\u0086\u0001\u0010\u0007\"\u0005\b\u0087\u0001\u0010\tR\u001d\u0010\u0088\u0001\u001a\u00020\u0005X\u0086\u000e¢\u0006\u0010\n\u0000\u001a\u0005\b\u0089\u0001\u0010\u0007\"\u0005\b\u008a\u0001\u0010\tR\u001d\u0010\u008b\u0001\u001a\u00020\u0005X\u0086\u000e¢\u0006\u0010\n\u0000\u001a\u0005\b\u008c\u0001\u0010\u0007\"\u0005\b\u008d\u0001\u0010\tR\u001d\u0010\u008e\u0001\u001a\u00020\u0005X\u0086\u000e¢\u0006\u0010\n\u0000\u001a\u0005\b\u008f\u0001\u0010\u0007\"\u0005\b\u0090\u0001\u0010\tR\u001d\u0010\u0091\u0001\u001a\u00020\u0005X\u0086\u000e¢\u0006\u0010\n\u0000\u001a\u0005\b\u0092\u0001\u0010\u0007\"\u0005\b\u0093\u0001\u0010\tR\u001d\u0010\u0094\u0001\u001a\u00020\u0005X\u0086\u000e¢\u0006\u0010\n\u0000\u001a\u0005\b\u0095\u0001\u0010\u0007\"\u0005\b\u0096\u0001\u0010\tR\u001d\u0010\u0097\u0001\u001a\u00020\u0005X\u0086\u000e¢\u0006\u0010\n\u0000\u001a\u0005\b\u0098\u0001\u0010\u0007\"\u0005\b\u0099\u0001\u0010\tR\u001d\u0010\u009a\u0001\u001a\u00020\u0005X\u0086\u000e¢\u0006\u0010\n\u0000\u001a\u0005\b\u009b\u0001\u0010\u0007\"\u0005\b\u009c\u0001\u0010\tR\u001d\u0010\u009d\u0001\u001a\u00020\u0005X\u0086\u000e¢\u0006\u0010\n\u0000\u001a\u0005\b\u009e\u0001\u0010\u0007\"\u0005\b\u009f\u0001\u0010\tR\u001d\u0010 \u0001\u001a\u00020\u0005X\u0086\u000e¢\u0006\u0010\n\u0000\u001a\u0005\b¡\u0001\u0010\u0007\"\u0005\b¢\u0001\u0010\tR\u001d\u0010£\u0001\u001a\u00020\u0005X\u0086\u000e¢\u0006\u0010\n\u0000\u001a\u0005\b¤\u0001\u0010\u0007\"\u0005\b¥\u0001\u0010\tR\u001d\u0010¦\u0001\u001a\u00020\u0005X\u0086\u000e¢\u0006\u0010\n\u0000\u001a\u0005\b§\u0001\u0010\u0007\"\u0005\b¨\u0001\u0010\tR\u001d\u0010©\u0001\u001a\u00020\u0005X\u0086\u000e¢\u0006\u0010\n\u0000\u001a\u0005\bª\u0001\u0010\u0007\"\u0005\b«\u0001\u0010\tR\u001d\u0010¬\u0001\u001a\u00020\u0005X\u0086\u000e¢\u0006\u0010\n\u0000\u001a\u0005\b\u00ad\u0001\u0010\u0007\"\u0005\b®\u0001\u0010\tR\u001d\u0010¯\u0001\u001a\u00020\u0005X\u0086\u000e¢\u0006\u0010\n\u0000\u001a\u0005\b°\u0001\u0010\u0007\"\u0005\b±\u0001\u0010\tR\u001d\u0010²\u0001\u001a\u00020\u0005X\u0086\u000e¢\u0006\u0010\n\u0000\u001a\u0005\b³\u0001\u0010\u0007\"\u0005\b´\u0001\u0010\tR\u001d\u0010µ\u0001\u001a\u00020\u0005X\u0086\u000e¢\u0006\u0010\n\u0000\u001a\u0005\b¶\u0001\u0010\u0007\"\u0005\b·\u0001\u0010\tR\u001d\u0010¸\u0001\u001a\u00020\u0005X\u0086\u000e¢\u0006\u0010\n\u0000\u001a\u0005\b¹\u0001\u0010\u0007\"\u0005\bº\u0001\u0010\tR\u001d\u0010»\u0001\u001a\u00020\u0005X\u0086\u000e¢\u0006\u0010\n\u0000\u001a\u0005\b¼\u0001\u0010\u0007\"\u0005\b½\u0001\u0010\tR\u001d\u0010¾\u0001\u001a\u00020\u0005X\u0086\u000e¢\u0006\u0010\n\u0000\u001a\u0005\b¿\u0001\u0010\u0007\"\u0005\bÀ\u0001\u0010\tR\u001d\u0010Á\u0001\u001a\u00020\u0005X\u0086\u000e¢\u0006\u0010\n\u0000\u001a\u0005\bÂ\u0001\u0010\u0007\"\u0005\bÃ\u0001\u0010\tR\u001d\u0010Ä\u0001\u001a\u00020\u0005X\u0086\u000e¢\u0006\u0010\n\u0000\u001a\u0005\bÅ\u0001\u0010\u0007\"\u0005\bÆ\u0001\u0010\tR\u001d\u0010Ç\u0001\u001a\u00020\u0005X\u0086\u000e¢\u0006\u0010\n\u0000\u001a\u0005\bÈ\u0001\u0010\u0007\"\u0005\bÉ\u0001\u0010\t¨\u0006Ë\u0001"}, d2 = {"Lcom/disney/wdpro/recommender/cms/database/dto/model/CreatePartyData;", "", "<init>", "()V", "anyoneElseHeader", "", "getAnyoneElseHeader", "()Ljava/lang/String;", "setAnyoneElseHeader", "(Ljava/lang/String;)V", "guestPassIcon", "getGuestPassIcon", "setGuestPassIcon", "createPartyHeader", "getCreatePartyHeader", "setCreatePartyHeader", "createPartyDescription", "getCreatePartyDescription", "setCreatePartyDescription", "joinLoading", "getJoinLoading", "setJoinLoading", "loadingDescription", "getLoadingDescription", "setLoadingDescription", "continueCta", "getContinueCta", "setContinueCta", "accessibilityAddGuest", "getAccessibilityAddGuest", "setAccessibilityAddGuest", "accessibilityRemoveGuest", "getAccessibilityRemoveGuest", "setAccessibilityRemoveGuest", "notInPartyHeader", "getNotInPartyHeader", "setNotInPartyHeader", "selectAllDescription", "getSelectAllDescription", "setSelectAllDescription", "screenTitle", "getScreenTitle", "setScreenTitle", "transitionDescription", "getTransitionDescription", "setTransitionDescription", "yourPartyHeader", "getYourPartyHeader", "setYourPartyHeader", "yourPartyHeaderAccessibility", "getYourPartyHeaderAccessibility", "setYourPartyHeaderAccessibility", "yourPartyHeaderNoCountAccessibility", "getYourPartyHeaderNoCountAccessibility", "setYourPartyHeaderNoCountAccessibility", "yourPartySizeHeader", "getYourPartySizeHeader", "setYourPartySizeHeader", "yourPartySizeSubtitle", "getYourPartySizeSubtitle", "setYourPartySizeSubtitle", "accessibilityAllGuestsAdded", "getAccessibilityAllGuestsAdded", "setAccessibilityAllGuestsAdded", "accessibilityAllGuestsRemoved", "getAccessibilityAllGuestsRemoved", "setAccessibilityAllGuestsRemoved", "yourPartySingularHeaderAccessibility", "getYourPartySingularHeaderAccessibility", "setYourPartySingularHeaderAccessibility", "guestFirstLastName", "getGuestFirstLastName", "setGuestFirstLastName", "guestFirstLastSuffixName", "getGuestFirstLastSuffixName", "setGuestFirstLastSuffixName", "primaryGuestFullName", "getPrimaryGuestFullName", "setPrimaryGuestFullName", "guestAge", "getGuestAge", "setGuestAge", "guestPass", "getGuestPass", "setGuestPass", "getLinkedGuestsErrorMessage", "getGetLinkedGuestsErrorMessage", "setGetLinkedGuestsErrorMessage", "getLinkedGuestsErrorTitle", "getGetLinkedGuestsErrorTitle", "setGetLinkedGuestsErrorTitle", "partySizeLimit", "", "getPartySizeLimit", "()I", "setPartySizeLimit", "(I)V", "partySizeLimitErrorMessage", "getPartySizeLimitErrorMessage", "setPartySizeLimitErrorMessage", "partySizeLimitErrorTitle", "getPartySizeLimitErrorTitle", "setPartySizeLimitErrorTitle", "validatePartyErrorMessage", "getValidatePartyErrorMessage", "setValidatePartyErrorMessage", "validatePartyErrorTitle", "getValidatePartyErrorTitle", "setValidatePartyErrorTitle", "noTicketsDescription", "getNoTicketsDescription", "setNoTicketsDescription", "noTicketsHeader", "getNoTicketsHeader", "setNoTicketsHeader", "noValidGuestSelectedErrorMessage", "getNoValidGuestSelectedErrorMessage", "setNoValidGuestSelectedErrorMessage", "noValidGuestSelectedErrorTitle", "getNoValidGuestSelectedErrorTitle", "setNoValidGuestSelectedErrorTitle", "linkTicketsCta", "getLinkTicketsCta", "setLinkTicketsCta", "linkTicketsIcon", "getLinkTicketsIcon", "setLinkTicketsIcon", "linkTicketsDeepLinkUrl", "getLinkTicketsDeepLinkUrl", "setLinkTicketsDeepLinkUrl", "ticketIcon", "getTicketIcon", "setTicketIcon", "ticketDescription", "getTicketDescription", "setTicketDescription", "packageIcon", "getPackageIcon", "setPackageIcon", "packageDescription", "getPackageDescription", "setPackageDescription", "packageTicketDescription", "getPackageTicketDescription", "setPackageTicketDescription", "passIcon", "getPassIcon", "setPassIcon", "specialEventIcon", "getSpecialEventIcon", "setSpecialEventIcon", "specialEventDescription", "getSpecialEventDescription", "setSpecialEventDescription", "mixedParksErrorMessage", "getMixedParksErrorMessage", "setMixedParksErrorMessage", "mixedParksErrorTitle", "getMixedParksErrorTitle", "setMixedParksErrorTitle", "notEligibleHeader", "getNotEligibleHeader", "setNotEligibleHeader", "notEligibleSubtitle", "getNotEligibleSubtitle", "setNotEligibleSubtitle", "notEligibleGuestNoTicketDescription", "getNotEligibleGuestNoTicketDescription", "setNotEligibleGuestNoTicketDescription", "notEligibleGuestNoPassDescription", "getNotEligibleGuestNoPassDescription", "setNotEligibleGuestNoPassDescription", "notEligibleGuestNoTicketParkDescription", "getNotEligibleGuestNoTicketParkDescription", "setNotEligibleGuestNoTicketParkDescription", "notEligibleGuestNoPassTimeDescription", "getNotEligibleGuestNoPassTimeDescription", "setNotEligibleGuestNoPassTimeDescription", "notEligibleGuestNoParkHopperDescription", "getNotEligibleGuestNoParkHopperDescription", "setNotEligibleGuestNoParkHopperDescription", "notEligibleGuestUnknownDescription", "getNotEligibleGuestUnknownDescription", "setNotEligibleGuestUnknownDescription", "unavailableClose", "getUnavailableClose", "setUnavailableClose", "unavailableDescription", "getUnavailableDescription", "setUnavailableDescription", "unavailableHeader", "getUnavailableHeader", "setUnavailableHeader", "unavailableTryAgain", "getUnavailableTryAgain", "setUnavailableTryAgain", "dasVoucherIcon", "getDasVoucherIcon", "setDasVoucherIcon", "resortIcon", "getResortIcon", "setResortIcon", "Companion", "recommender-cms_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@JsonAutoDetect(fieldVisibility = JsonAutoDetect.Visibility.ANY)
public final class CreatePartyData {

    @NotNull
    public static final String KEY = "createPartyScreen";
    private int partySizeLimit;

    @NotNull
    private String anyoneElseHeader = "";

    @NotNull
    private String guestPassIcon = "";

    @NotNull
    private String createPartyHeader = "";

    @NotNull
    private String createPartyDescription = "";

    @NotNull
    private String joinLoading = "";

    @NotNull
    private String loadingDescription = "";

    @NotNull
    private String continueCta = "";

    @NotNull
    private String accessibilityAddGuest = "";

    @NotNull
    private String accessibilityRemoveGuest = "";

    @NotNull
    private String notInPartyHeader = "";

    @NotNull
    private String selectAllDescription = "";

    @NotNull
    private String screenTitle = "";

    @NotNull
    private String transitionDescription = "";

    @NotNull
    private String yourPartyHeader = "";

    @NotNull
    private String yourPartyHeaderAccessibility = "";

    @NotNull
    private String yourPartyHeaderNoCountAccessibility = "";

    @NotNull
    private String yourPartySizeHeader = "";

    @NotNull
    private String yourPartySizeSubtitle = "";

    @NotNull
    private String accessibilityAllGuestsAdded = "";

    @NotNull
    private String accessibilityAllGuestsRemoved = "";

    @NotNull
    private String yourPartySingularHeaderAccessibility = "";

    @NotNull
    private String guestFirstLastName = "";

    @NotNull
    private String guestFirstLastSuffixName = "";

    @NotNull
    private String primaryGuestFullName = "";

    @NotNull
    private String guestAge = "";

    @NotNull
    private String guestPass = "";

    @NotNull
    private String getLinkedGuestsErrorMessage = "";

    @NotNull
    private String getLinkedGuestsErrorTitle = "";

    @NotNull
    private String partySizeLimitErrorMessage = "";

    @NotNull
    private String partySizeLimitErrorTitle = "";

    @NotNull
    private String validatePartyErrorMessage = "";

    @NotNull
    private String validatePartyErrorTitle = "";

    @NotNull
    private String noTicketsDescription = "";

    @NotNull
    private String noTicketsHeader = "";

    @NotNull
    private String noValidGuestSelectedErrorMessage = "";

    @NotNull
    private String noValidGuestSelectedErrorTitle = "";

    @NotNull
    private String linkTicketsCta = "";

    @NotNull
    private String linkTicketsIcon = "";

    @NotNull
    private String linkTicketsDeepLinkUrl = "";

    @NotNull
    private String ticketIcon = "";

    @NotNull
    private String ticketDescription = "";

    @NotNull
    private String packageIcon = "";

    @NotNull
    private String packageDescription = "";

    @NotNull
    private String packageTicketDescription = "";

    @NotNull
    private String passIcon = "";

    @NotNull
    private String specialEventIcon = "";

    @NotNull
    private String specialEventDescription = "";

    @NotNull
    private String mixedParksErrorMessage = "";

    @NotNull
    private String mixedParksErrorTitle = "";

    @NotNull
    private String notEligibleHeader = "";

    @NotNull
    private String notEligibleSubtitle = "";

    @NotNull
    private String notEligibleGuestNoTicketDescription = "";

    @NotNull
    private String notEligibleGuestNoPassDescription = "";

    @NotNull
    private String notEligibleGuestNoTicketParkDescription = "";

    @NotNull
    private String notEligibleGuestNoPassTimeDescription = "";

    @NotNull
    private String notEligibleGuestNoParkHopperDescription = "";

    @NotNull
    private String notEligibleGuestUnknownDescription = "";

    @NotNull
    private String unavailableClose = "";

    @NotNull
    private String unavailableDescription = "";

    @NotNull
    private String unavailableHeader = "";

    @NotNull
    private String unavailableTryAgain = "";

    @NotNull
    private String dasVoucherIcon = "";

    @NotNull
    private String resortIcon = "\ue049";

    @NotNull
    public final String getAccessibilityAddGuest() {
        return this.accessibilityAddGuest;
    }

    @NotNull
    public final String getAccessibilityAllGuestsAdded() {
        return this.accessibilityAllGuestsAdded;
    }

    @NotNull
    public final String getAccessibilityAllGuestsRemoved() {
        return this.accessibilityAllGuestsRemoved;
    }

    @NotNull
    public final String getAccessibilityRemoveGuest() {
        return this.accessibilityRemoveGuest;
    }

    @NotNull
    public final String getAnyoneElseHeader() {
        return this.anyoneElseHeader;
    }

    @NotNull
    public final String getContinueCta() {
        return this.continueCta;
    }

    @NotNull
    public final String getCreatePartyDescription() {
        return this.createPartyDescription;
    }

    @NotNull
    public final String getCreatePartyHeader() {
        return this.createPartyHeader;
    }

    @NotNull
    public final String getDasVoucherIcon() {
        return this.dasVoucherIcon;
    }

    @NotNull
    public final String getGetLinkedGuestsErrorMessage() {
        return this.getLinkedGuestsErrorMessage;
    }

    @NotNull
    public final String getGetLinkedGuestsErrorTitle() {
        return this.getLinkedGuestsErrorTitle;
    }

    @NotNull
    public final String getGuestAge() {
        return this.guestAge;
    }

    @NotNull
    public final String getGuestFirstLastName() {
        return this.guestFirstLastName;
    }

    @NotNull
    public final String getGuestFirstLastSuffixName() {
        return this.guestFirstLastSuffixName;
    }

    @NotNull
    public final String getGuestPass() {
        return this.guestPass;
    }

    @NotNull
    public final String getGuestPassIcon() {
        return this.guestPassIcon;
    }

    @NotNull
    public final String getJoinLoading() {
        return this.joinLoading;
    }

    @NotNull
    public final String getLinkTicketsCta() {
        return this.linkTicketsCta;
    }

    @NotNull
    public final String getLinkTicketsDeepLinkUrl() {
        return this.linkTicketsDeepLinkUrl;
    }

    @NotNull
    public final String getLinkTicketsIcon() {
        return this.linkTicketsIcon;
    }

    @NotNull
    public final String getLoadingDescription() {
        return this.loadingDescription;
    }

    @NotNull
    public final String getMixedParksErrorMessage() {
        return this.mixedParksErrorMessage;
    }

    @NotNull
    public final String getMixedParksErrorTitle() {
        return this.mixedParksErrorTitle;
    }

    @NotNull
    public final String getNoTicketsDescription() {
        return this.noTicketsDescription;
    }

    @NotNull
    public final String getNoTicketsHeader() {
        return this.noTicketsHeader;
    }

    @NotNull
    public final String getNoValidGuestSelectedErrorMessage() {
        return this.noValidGuestSelectedErrorMessage;
    }

    @NotNull
    public final String getNoValidGuestSelectedErrorTitle() {
        return this.noValidGuestSelectedErrorTitle;
    }

    @NotNull
    public final String getNotEligibleGuestNoParkHopperDescription() {
        return this.notEligibleGuestNoParkHopperDescription;
    }

    @NotNull
    public final String getNotEligibleGuestNoPassDescription() {
        return this.notEligibleGuestNoPassDescription;
    }

    @NotNull
    public final String getNotEligibleGuestNoPassTimeDescription() {
        return this.notEligibleGuestNoPassTimeDescription;
    }

    @NotNull
    public final String getNotEligibleGuestNoTicketDescription() {
        return this.notEligibleGuestNoTicketDescription;
    }

    @NotNull
    public final String getNotEligibleGuestNoTicketParkDescription() {
        return this.notEligibleGuestNoTicketParkDescription;
    }

    @NotNull
    public final String getNotEligibleGuestUnknownDescription() {
        return this.notEligibleGuestUnknownDescription;
    }

    @NotNull
    public final String getNotEligibleHeader() {
        return this.notEligibleHeader;
    }

    @NotNull
    public final String getNotEligibleSubtitle() {
        return this.notEligibleSubtitle;
    }

    @NotNull
    public final String getNotInPartyHeader() {
        return this.notInPartyHeader;
    }

    @NotNull
    public final String getPackageDescription() {
        return this.packageDescription;
    }

    @NotNull
    public final String getPackageIcon() {
        return this.packageIcon;
    }

    @NotNull
    public final String getPackageTicketDescription() {
        return this.packageTicketDescription;
    }

    public final int getPartySizeLimit() {
        return this.partySizeLimit;
    }

    @NotNull
    public final String getPartySizeLimitErrorMessage() {
        return this.partySizeLimitErrorMessage;
    }

    @NotNull
    public final String getPartySizeLimitErrorTitle() {
        return this.partySizeLimitErrorTitle;
    }

    @NotNull
    public final String getPassIcon() {
        return this.passIcon;
    }

    @NotNull
    public final String getPrimaryGuestFullName() {
        return this.primaryGuestFullName;
    }

    @NotNull
    public final String getResortIcon() {
        return this.resortIcon;
    }

    @NotNull
    public final String getScreenTitle() {
        return this.screenTitle;
    }

    @NotNull
    public final String getSelectAllDescription() {
        return this.selectAllDescription;
    }

    @NotNull
    public final String getSpecialEventDescription() {
        return this.specialEventDescription;
    }

    @NotNull
    public final String getSpecialEventIcon() {
        return this.specialEventIcon;
    }

    @NotNull
    public final String getTicketDescription() {
        return this.ticketDescription;
    }

    @NotNull
    public final String getTicketIcon() {
        return this.ticketIcon;
    }

    @NotNull
    public final String getTransitionDescription() {
        return this.transitionDescription;
    }

    @NotNull
    public final String getUnavailableClose() {
        return this.unavailableClose;
    }

    @NotNull
    public final String getUnavailableDescription() {
        return this.unavailableDescription;
    }

    @NotNull
    public final String getUnavailableHeader() {
        return this.unavailableHeader;
    }

    @NotNull
    public final String getUnavailableTryAgain() {
        return this.unavailableTryAgain;
    }

    @NotNull
    public final String getValidatePartyErrorMessage() {
        return this.validatePartyErrorMessage;
    }

    @NotNull
    public final String getValidatePartyErrorTitle() {
        return this.validatePartyErrorTitle;
    }

    @NotNull
    public final String getYourPartyHeader() {
        return this.yourPartyHeader;
    }

    @NotNull
    public final String getYourPartyHeaderAccessibility() {
        return this.yourPartyHeaderAccessibility;
    }

    @NotNull
    public final String getYourPartyHeaderNoCountAccessibility() {
        return this.yourPartyHeaderNoCountAccessibility;
    }

    @NotNull
    public final String getYourPartySingularHeaderAccessibility() {
        return this.yourPartySingularHeaderAccessibility;
    }

    @NotNull
    public final String getYourPartySizeHeader() {
        return this.yourPartySizeHeader;
    }

    @NotNull
    public final String getYourPartySizeSubtitle() {
        return this.yourPartySizeSubtitle;
    }

    public final void setAccessibilityAddGuest(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.accessibilityAddGuest = str;
    }

    public final void setAccessibilityAllGuestsAdded(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.accessibilityAllGuestsAdded = str;
    }

    public final void setAccessibilityAllGuestsRemoved(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.accessibilityAllGuestsRemoved = str;
    }

    public final void setAccessibilityRemoveGuest(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.accessibilityRemoveGuest = str;
    }

    public final void setAnyoneElseHeader(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.anyoneElseHeader = str;
    }

    public final void setContinueCta(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.continueCta = str;
    }

    public final void setCreatePartyDescription(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.createPartyDescription = str;
    }

    public final void setCreatePartyHeader(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.createPartyHeader = str;
    }

    public final void setDasVoucherIcon(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.dasVoucherIcon = str;
    }

    public final void setGetLinkedGuestsErrorMessage(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.getLinkedGuestsErrorMessage = str;
    }

    public final void setGetLinkedGuestsErrorTitle(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.getLinkedGuestsErrorTitle = str;
    }

    public final void setGuestAge(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.guestAge = str;
    }

    public final void setGuestFirstLastName(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.guestFirstLastName = str;
    }

    public final void setGuestFirstLastSuffixName(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.guestFirstLastSuffixName = str;
    }

    public final void setGuestPass(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.guestPass = str;
    }

    public final void setGuestPassIcon(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.guestPassIcon = str;
    }

    public final void setJoinLoading(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.joinLoading = str;
    }

    public final void setLinkTicketsCta(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.linkTicketsCta = str;
    }

    public final void setLinkTicketsDeepLinkUrl(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.linkTicketsDeepLinkUrl = str;
    }

    public final void setLinkTicketsIcon(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.linkTicketsIcon = str;
    }

    public final void setLoadingDescription(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.loadingDescription = str;
    }

    public final void setMixedParksErrorMessage(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.mixedParksErrorMessage = str;
    }

    public final void setMixedParksErrorTitle(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.mixedParksErrorTitle = str;
    }

    public final void setNoTicketsDescription(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.noTicketsDescription = str;
    }

    public final void setNoTicketsHeader(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.noTicketsHeader = str;
    }

    public final void setNoValidGuestSelectedErrorMessage(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.noValidGuestSelectedErrorMessage = str;
    }

    public final void setNoValidGuestSelectedErrorTitle(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.noValidGuestSelectedErrorTitle = str;
    }

    public final void setNotEligibleGuestNoParkHopperDescription(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.notEligibleGuestNoParkHopperDescription = str;
    }

    public final void setNotEligibleGuestNoPassDescription(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.notEligibleGuestNoPassDescription = str;
    }

    public final void setNotEligibleGuestNoPassTimeDescription(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.notEligibleGuestNoPassTimeDescription = str;
    }

    public final void setNotEligibleGuestNoTicketDescription(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.notEligibleGuestNoTicketDescription = str;
    }

    public final void setNotEligibleGuestNoTicketParkDescription(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.notEligibleGuestNoTicketParkDescription = str;
    }

    public final void setNotEligibleGuestUnknownDescription(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.notEligibleGuestUnknownDescription = str;
    }

    public final void setNotEligibleHeader(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.notEligibleHeader = str;
    }

    public final void setNotEligibleSubtitle(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.notEligibleSubtitle = str;
    }

    public final void setNotInPartyHeader(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.notInPartyHeader = str;
    }

    public final void setPackageDescription(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.packageDescription = str;
    }

    public final void setPackageIcon(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.packageIcon = str;
    }

    public final void setPackageTicketDescription(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.packageTicketDescription = str;
    }

    public final void setPartySizeLimit(int i) {
        this.partySizeLimit = i;
    }

    public final void setPartySizeLimitErrorMessage(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.partySizeLimitErrorMessage = str;
    }

    public final void setPartySizeLimitErrorTitle(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.partySizeLimitErrorTitle = str;
    }

    public final void setPassIcon(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.passIcon = str;
    }

    public final void setPrimaryGuestFullName(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.primaryGuestFullName = str;
    }

    public final void setResortIcon(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.resortIcon = str;
    }

    public final void setScreenTitle(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.screenTitle = str;
    }

    public final void setSelectAllDescription(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.selectAllDescription = str;
    }

    public final void setSpecialEventDescription(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.specialEventDescription = str;
    }

    public final void setSpecialEventIcon(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.specialEventIcon = str;
    }

    public final void setTicketDescription(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.ticketDescription = str;
    }

    public final void setTicketIcon(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.ticketIcon = str;
    }

    public final void setTransitionDescription(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.transitionDescription = str;
    }

    public final void setUnavailableClose(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.unavailableClose = str;
    }

    public final void setUnavailableDescription(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.unavailableDescription = str;
    }

    public final void setUnavailableHeader(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.unavailableHeader = str;
    }

    public final void setUnavailableTryAgain(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.unavailableTryAgain = str;
    }

    public final void setValidatePartyErrorMessage(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.validatePartyErrorMessage = str;
    }

    public final void setValidatePartyErrorTitle(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.validatePartyErrorTitle = str;
    }

    public final void setYourPartyHeader(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.yourPartyHeader = str;
    }

    public final void setYourPartyHeaderAccessibility(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.yourPartyHeaderAccessibility = str;
    }

    public final void setYourPartyHeaderNoCountAccessibility(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.yourPartyHeaderNoCountAccessibility = str;
    }

    public final void setYourPartySingularHeaderAccessibility(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.yourPartySingularHeaderAccessibility = str;
    }

    public final void setYourPartySizeHeader(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.yourPartySizeHeader = str;
    }

    public final void setYourPartySizeSubtitle(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.yourPartySizeSubtitle = str;
    }
}
