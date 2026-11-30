package com.disney.wdpro.virtualqueue.couchbase.dto.model;

import com.fasterxml.jackson.annotation.JsonAutoDetect;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: hkdl-dex\classes9.dex */
@JsonIgnoreProperties(ignoreUnknown = true)
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\bA\n\u0002\u0018\u0002\n\u0002\bV\b\u0007\u0018\u0000 \u009b\u00012\u00020\u0001:\u0004\u009b\u0001\u009c\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\tR\u001c\u0010\n\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\u0007\"\u0004\b\f\u0010\tR\u001c\u0010\r\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\u0007\"\u0004\b\u000f\u0010\tR\u001c\u0010\u0010\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\u0007\"\u0004\b\u0012\u0010\tR\u001c\u0010\u0013\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0014\u0010\u0007\"\u0004\b\u0015\u0010\tR\u001c\u0010\u0016\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0017\u0010\u0007\"\u0004\b\u0018\u0010\tR\u001c\u0010\u0019\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001a\u0010\u0007\"\u0004\b\u001b\u0010\tR\u001c\u0010\u001c\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001d\u0010\u0007\"\u0004\b\u001e\u0010\tR\u001c\u0010\u001f\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b \u0010\u0007\"\u0004\b!\u0010\tR\u001c\u0010\"\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b#\u0010\u0007\"\u0004\b$\u0010\tR\u001c\u0010%\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b&\u0010\u0007\"\u0004\b'\u0010\tR\u001c\u0010(\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b)\u0010\u0007\"\u0004\b*\u0010\tR\u001c\u0010+\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b,\u0010\u0007\"\u0004\b-\u0010\tR\u001c\u0010.\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b/\u0010\u0007\"\u0004\b0\u0010\tR\u001c\u00101\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b2\u0010\u0007\"\u0004\b3\u0010\tR\u001c\u00104\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b5\u0010\u0007\"\u0004\b6\u0010\tR\u001c\u00107\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b8\u0010\u0007\"\u0004\b9\u0010\tR\u001c\u0010:\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b;\u0010\u0007\"\u0004\b<\u0010\tR\u001c\u0010=\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b>\u0010\u0007\"\u0004\b?\u0010\tR\u001c\u0010@\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bA\u0010\u0007\"\u0004\bB\u0010\tR\u001c\u0010C\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bD\u0010\u0007\"\u0004\bE\u0010\tR\u001a\u0010F\u001a\u00020GX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bH\u0010I\"\u0004\bJ\u0010KR\u001c\u0010L\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bM\u0010\u0007\"\u0004\bN\u0010\tR\u001c\u0010O\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bP\u0010\u0007\"\u0004\bQ\u0010\tR\u001c\u0010R\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bS\u0010\u0007\"\u0004\bT\u0010\tR\u001c\u0010U\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bV\u0010\u0007\"\u0004\bW\u0010\tR\u001c\u0010X\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bY\u0010\u0007\"\u0004\bZ\u0010\tR\u001c\u0010[\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\\\u0010\u0007\"\u0004\b]\u0010\tR\u001c\u0010^\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b_\u0010\u0007\"\u0004\b`\u0010\tR\u001c\u0010a\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bb\u0010\u0007\"\u0004\bc\u0010\tR\u0013\u0010d\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\be\u0010\u0007R\u0013\u0010f\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\bg\u0010\u0007R\u001c\u0010h\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bi\u0010\u0007\"\u0004\bj\u0010\tR\u001c\u0010k\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bl\u0010\u0007\"\u0004\bm\u0010\tR\u0013\u0010n\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\bo\u0010\u0007R\u001c\u0010p\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bq\u0010\u0007\"\u0004\br\u0010\tR\u001c\u0010s\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bt\u0010\u0007\"\u0004\bu\u0010\tR\u0013\u0010v\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\bw\u0010\u0007R\u001c\u0010x\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\by\u0010\u0007\"\u0004\bz\u0010\tR\u001c\u0010{\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b|\u0010\u0007\"\u0004\b}\u0010\tR\u0013\u0010~\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u007f\u0010\u0007R\u001f\u0010\u0080\u0001\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u0010\n\u0000\u001a\u0005\b\u0081\u0001\u0010\u0007\"\u0005\b\u0082\u0001\u0010\tR\u001f\u0010\u0083\u0001\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u0010\n\u0000\u001a\u0005\b\u0084\u0001\u0010\u0007\"\u0005\b\u0085\u0001\u0010\tR\u001f\u0010\u0086\u0001\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u0010\n\u0000\u001a\u0005\b\u0087\u0001\u0010\u0007\"\u0005\b\u0088\u0001\u0010\tR\u001f\u0010\u0089\u0001\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u0010\n\u0000\u001a\u0005\b\u008a\u0001\u0010\u0007\"\u0005\b\u008b\u0001\u0010\tR\u001f\u0010\u008c\u0001\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u0010\n\u0000\u001a\u0005\b\u008d\u0001\u0010\u0007\"\u0005\b\u008e\u0001\u0010\tR\u001f\u0010\u008f\u0001\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u0010\n\u0000\u001a\u0005\b\u0090\u0001\u0010\u0007\"\u0005\b\u0091\u0001\u0010\tR\u001f\u0010\u0092\u0001\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u0010\n\u0000\u001a\u0005\b\u0093\u0001\u0010\u0007\"\u0005\b\u0094\u0001\u0010\tR\u001f\u0010\u0095\u0001\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u0010\n\u0000\u001a\u0005\b\u0096\u0001\u0010\u0007\"\u0005\b\u0097\u0001\u0010\tR\u001f\u0010\u0098\u0001\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u0010\n\u0000\u001a\u0005\b\u0099\u0001\u0010\u0007\"\u0005\b\u009a\u0001\u0010\t¨\u0006\u009d\u0001"}, d2 = {"Lcom/disney/wdpro/virtualqueue/couchbase/dto/model/CreatePartyData;", "", "<init>", "()V", "alternateCta", "", "getAlternateCta", "()Ljava/lang/String;", "setAlternateCta", "(Ljava/lang/String;)V", "emptyListDetail", "getEmptyListDetail", "setEmptyListDetail", "guestMustBeAccessibility", "getGuestMustBeAccessibility", "setGuestMustBeAccessibility", "guestIneligibleAccessibility", "getGuestIneligibleAccessibility", "setGuestIneligibleAccessibility", "header", "getHeader", "setHeader", "headerWithDeepLink", "getHeaderWithDeepLink", "setHeaderWithDeepLink", "importantAccessibility", "getImportantAccessibility", "setImportantAccessibility", "joinLoading", "getJoinLoading", "setJoinLoading", "linkTicketCta", "getLinkTicketCta", "setLinkTicketCta", "loading", "getLoading", "setLoading", "mainCta", "getMainCta", "setMainCta", "maxPartySizeExceededMessage", "getMaxPartySizeExceededMessage", "setMaxPartySizeExceededMessage", "notEligibleHeader", "getNotEligibleHeader", "setNotEligibleHeader", "notInPartyHeader", "getNotInPartyHeader", "setNotInPartyHeader", "selectAll", "getSelectAll", "setSelectAll", "yourPartyHeader", "getYourPartyHeader", "setYourPartyHeader", "yourPartyHeaderAccessibility", "getYourPartyHeaderAccessibility", "setYourPartyHeaderAccessibility", "yourPartySizeHeader", "getYourPartySizeHeader", "setYourPartySizeHeader", "guestCountInstructionalDetail", "getGuestCountInstructionalDetail", "setGuestCountInstructionalDetail", "totalGuestsHeader", "getTotalGuestsHeader", "setTotalGuestsHeader", "guestCountWarningDetail", "getGuestCountWarningDetail", "setGuestCountWarningDetail", "icons", "Lcom/disney/wdpro/virtualqueue/couchbase/dto/model/CreatePartyData$CreatePartyIcons;", "getIcons", "()Lcom/disney/wdpro/virtualqueue/couchbase/dto/model/CreatePartyData$CreatePartyIcons;", "setIcons", "(Lcom/disney/wdpro/virtualqueue/couchbase/dto/model/CreatePartyData$CreatePartyIcons;)V", "guestAddedAccessibility", "getGuestAddedAccessibility", "setGuestAddedAccessibility", "anonymousDecreaseGuestsButtonAccessibility", "getAnonymousDecreaseGuestsButtonAccessibility", "setAnonymousDecreaseGuestsButtonAccessibility", "anonymousIncreaseGuestsButtonAccessibility", "getAnonymousIncreaseGuestsButtonAccessibility", "setAnonymousIncreaseGuestsButtonAccessibility", "guestCheckedAccessibility", "getGuestCheckedAccessibility", "setGuestCheckedAccessibility", "guestRemovedAccessibility", "getGuestRemovedAccessibility", "setGuestRemovedAccessibility", "guestUncheckedAccessibilityAndroid", "getGuestUncheckedAccessibilityAndroid", "setGuestUncheckedAccessibilityAndroid", "ticketAlternateNameAccessibility", "getTicketAlternateNameAccessibility", "setTicketAlternateNameAccessibility", "alternateNotInPartyHeader", "getAlternateNotInPartyHeader", "setAlternateNotInPartyHeader", "passFor", "getPassFor", "ticketFor", "getTicketFor", "tripPartyTitle", "getTripPartyTitle", "setTripPartyTitle", "tripPartyTitleAccessibility", "getTripPartyTitleAccessibility", "setTripPartyTitleAccessibility", "tripPartyAndOthersTitle", "getTripPartyAndOthersTitle", "tripPartyAndOthersTitleAccessibility", "getTripPartyAndOthersTitleAccessibility", "setTripPartyAndOthersTitleAccessibility", "tripFnfTitle", "getTripFnfTitle", "setTripFnfTitle", "tripFnfTitleAccessibility", "getTripFnfTitleAccessibility", "errorTitle", "getErrorTitle", "setErrorTitle", "errorBody", "getErrorBody", "setErrorBody", "errorRefresh", "getErrorRefresh", "guestTripVQRowAccessibilityFormat", "getGuestTripVQRowAccessibilityFormat", "setGuestTripVQRowAccessibilityFormat", "disabledAccessibility", "getDisabledAccessibility", "setDisabledAccessibility", "selectedAccessibility", "getSelectedAccessibility", "setSelectedAccessibility", "unselectedAccessibility", "getUnselectedAccessibility", "setUnselectedAccessibility", "openAccessibility", "getOpenAccessibility", "setOpenAccessibility", "closeAccessibility", "getCloseAccessibility", "setCloseAccessibility", "closeAccessibilityAndroid", "getCloseAccessibilityAndroid", "setCloseAccessibilityAndroid", "tripFnfCollapsibleDoubleTapCloseHintAccessibility", "getTripFnfCollapsibleDoubleTapCloseHintAccessibility", "setTripFnfCollapsibleDoubleTapCloseHintAccessibility", "tripFnfCollapsibleDoubleTapOpenHintAccessibility", "getTripFnfCollapsibleDoubleTapOpenHintAccessibility", "setTripFnfCollapsibleDoubleTapOpenHintAccessibility", "Companion", "CreatePartyIcons", "virtual-queue-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@JsonAutoDetect(fieldVisibility = JsonAutoDetect.Visibility.ANY)
public final class CreatePartyData {
    public static final String KEY = "createParty";
    private String alternateCta;
    private String alternateNotInPartyHeader;
    private String anonymousDecreaseGuestsButtonAccessibility;
    private String anonymousIncreaseGuestsButtonAccessibility;
    private String closeAccessibility;
    private String closeAccessibilityAndroid;
    private String disabledAccessibility;
    private String emptyListDetail;
    private String errorBody;
    private final String errorRefresh;
    private String errorTitle;
    private String guestAddedAccessibility;
    private String guestCheckedAccessibility;
    private String guestCountInstructionalDetail;
    private String guestCountWarningDetail;
    private String guestIneligibleAccessibility;
    private String guestMustBeAccessibility;
    private String guestRemovedAccessibility;
    private String guestTripVQRowAccessibilityFormat;
    private String guestUncheckedAccessibilityAndroid;
    private String header;
    private String headerWithDeepLink;
    private CreatePartyIcons icons = new CreatePartyIcons();
    private String importantAccessibility;
    private String joinLoading;
    private String linkTicketCta;
    private String loading;
    private String mainCta;
    private String maxPartySizeExceededMessage;
    private String notEligibleHeader;
    private String notInPartyHeader;
    private String openAccessibility;
    private final String passFor;
    private String selectAll;
    private String selectedAccessibility;
    private String ticketAlternateNameAccessibility;
    private final String ticketFor;
    private String totalGuestsHeader;
    private String tripFnfCollapsibleDoubleTapCloseHintAccessibility;
    private String tripFnfCollapsibleDoubleTapOpenHintAccessibility;
    private String tripFnfTitle;
    private final String tripFnfTitleAccessibility;
    private final String tripPartyAndOthersTitle;
    private String tripPartyAndOthersTitleAccessibility;
    private String tripPartyTitle;
    private String tripPartyTitleAccessibility;
    private String unselectedAccessibility;
    private String yourPartyHeader;
    private String yourPartyHeaderAccessibility;
    private String yourPartySizeHeader;
    public static final int $stable = 8;

    @JsonIgnoreProperties(ignoreUnknown = true)
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u001a\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\tR\u001c\u0010\n\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\u0007\"\u0004\b\f\u0010\tR\u001c\u0010\r\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\u0007\"\u0004\b\u000f\u0010\tR\u001c\u0010\u0010\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\u0007\"\u0004\b\u0012\u0010\tR\u001c\u0010\u0013\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0014\u0010\u0007\"\u0004\b\u0015\u0010\tR\u001c\u0010\u0016\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0017\u0010\u0007\"\u0004\b\u0018\u0010\tR\u001c\u0010\u0019\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001a\u0010\u0007\"\u0004\b\u001b\u0010\tR\u001c\u0010\u001c\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001d\u0010\u0007\"\u0004\b\u001e\u0010\t¨\u0006\u001f"}, d2 = {"Lcom/disney/wdpro/virtualqueue/couchbase/dto/model/CreatePartyData$CreatePartyIcons;", "", "<init>", "()V", "guestPassIcon", "", "getGuestPassIcon", "()Ljava/lang/String;", "setGuestPassIcon", "(Ljava/lang/String;)V", "maxPartyIcon", "getMaxPartyIcon", "setMaxPartyIcon", "parkingIcon", "getParkingIcon", "setParkingIcon", "passIcon", "getPassIcon", "setPassIcon", "specialEventIcon", "getSpecialEventIcon", "setSpecialEventIcon", "ticketIcon", "getTicketIcon", "setTicketIcon", "norgieDownArrow", "getNorgieDownArrow", "setNorgieDownArrow", "norgieRightArrow", "getNorgieRightArrow", "setNorgieRightArrow", "virtual-queue-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    @JsonAutoDetect(fieldVisibility = JsonAutoDetect.Visibility.ANY)
    public static final class CreatePartyIcons {
        public static final int $stable = 8;
        private String guestPassIcon;
        private String maxPartyIcon;
        private String norgieDownArrow;
        private String norgieRightArrow;
        private String parkingIcon;
        private String passIcon;
        private String specialEventIcon;
        private String ticketIcon;

        public final String getGuestPassIcon() {
            return this.guestPassIcon;
        }

        public final String getMaxPartyIcon() {
            return this.maxPartyIcon;
        }

        public final String getNorgieDownArrow() {
            return this.norgieDownArrow;
        }

        public final String getNorgieRightArrow() {
            return this.norgieRightArrow;
        }

        public final String getParkingIcon() {
            return this.parkingIcon;
        }

        public final String getPassIcon() {
            return this.passIcon;
        }

        public final String getSpecialEventIcon() {
            return this.specialEventIcon;
        }

        public final String getTicketIcon() {
            return this.ticketIcon;
        }

        public final void setGuestPassIcon(String str) {
            this.guestPassIcon = str;
        }

        public final void setMaxPartyIcon(String str) {
            this.maxPartyIcon = str;
        }

        public final void setNorgieDownArrow(String str) {
            this.norgieDownArrow = str;
        }

        public final void setNorgieRightArrow(String str) {
            this.norgieRightArrow = str;
        }

        public final void setParkingIcon(String str) {
            this.parkingIcon = str;
        }

        public final void setPassIcon(String str) {
            this.passIcon = str;
        }

        public final void setSpecialEventIcon(String str) {
            this.specialEventIcon = str;
        }

        public final void setTicketIcon(String str) {
            this.ticketIcon = str;
        }
    }

    public final String getAlternateCta() {
        return this.alternateCta;
    }

    public final String getAlternateNotInPartyHeader() {
        return this.alternateNotInPartyHeader;
    }

    public final String getAnonymousDecreaseGuestsButtonAccessibility() {
        return this.anonymousDecreaseGuestsButtonAccessibility;
    }

    public final String getAnonymousIncreaseGuestsButtonAccessibility() {
        return this.anonymousIncreaseGuestsButtonAccessibility;
    }

    public final String getCloseAccessibility() {
        return this.closeAccessibility;
    }

    public final String getCloseAccessibilityAndroid() {
        return this.closeAccessibilityAndroid;
    }

    public final String getDisabledAccessibility() {
        return this.disabledAccessibility;
    }

    public final String getEmptyListDetail() {
        return this.emptyListDetail;
    }

    public final String getErrorBody() {
        return this.errorBody;
    }

    public final String getErrorRefresh() {
        return this.errorRefresh;
    }

    public final String getErrorTitle() {
        return this.errorTitle;
    }

    public final String getGuestAddedAccessibility() {
        return this.guestAddedAccessibility;
    }

    public final String getGuestCheckedAccessibility() {
        return this.guestCheckedAccessibility;
    }

    public final String getGuestCountInstructionalDetail() {
        return this.guestCountInstructionalDetail;
    }

    public final String getGuestCountWarningDetail() {
        return this.guestCountWarningDetail;
    }

    public final String getGuestIneligibleAccessibility() {
        return this.guestIneligibleAccessibility;
    }

    public final String getGuestMustBeAccessibility() {
        return this.guestMustBeAccessibility;
    }

    public final String getGuestRemovedAccessibility() {
        return this.guestRemovedAccessibility;
    }

    public final String getGuestTripVQRowAccessibilityFormat() {
        return this.guestTripVQRowAccessibilityFormat;
    }

    public final String getGuestUncheckedAccessibilityAndroid() {
        return this.guestUncheckedAccessibilityAndroid;
    }

    public final String getHeader() {
        return this.header;
    }

    public final String getHeaderWithDeepLink() {
        return this.headerWithDeepLink;
    }

    public final CreatePartyIcons getIcons() {
        return this.icons;
    }

    public final String getImportantAccessibility() {
        return this.importantAccessibility;
    }

    public final String getJoinLoading() {
        return this.joinLoading;
    }

    public final String getLinkTicketCta() {
        return this.linkTicketCta;
    }

    public final String getLoading() {
        return this.loading;
    }

    public final String getMainCta() {
        return this.mainCta;
    }

    public final String getMaxPartySizeExceededMessage() {
        return this.maxPartySizeExceededMessage;
    }

    public final String getNotEligibleHeader() {
        return this.notEligibleHeader;
    }

    public final String getNotInPartyHeader() {
        return this.notInPartyHeader;
    }

    public final String getOpenAccessibility() {
        return this.openAccessibility;
    }

    public final String getPassFor() {
        return this.passFor;
    }

    public final String getSelectAll() {
        return this.selectAll;
    }

    public final String getSelectedAccessibility() {
        return this.selectedAccessibility;
    }

    public final String getTicketAlternateNameAccessibility() {
        return this.ticketAlternateNameAccessibility;
    }

    public final String getTicketFor() {
        return this.ticketFor;
    }

    public final String getTotalGuestsHeader() {
        return this.totalGuestsHeader;
    }

    public final String getTripFnfCollapsibleDoubleTapCloseHintAccessibility() {
        return this.tripFnfCollapsibleDoubleTapCloseHintAccessibility;
    }

    public final String getTripFnfCollapsibleDoubleTapOpenHintAccessibility() {
        return this.tripFnfCollapsibleDoubleTapOpenHintAccessibility;
    }

    public final String getTripFnfTitle() {
        return this.tripFnfTitle;
    }

    public final String getTripFnfTitleAccessibility() {
        return this.tripFnfTitleAccessibility;
    }

    public final String getTripPartyAndOthersTitle() {
        return this.tripPartyAndOthersTitle;
    }

    public final String getTripPartyAndOthersTitleAccessibility() {
        return this.tripPartyAndOthersTitleAccessibility;
    }

    public final String getTripPartyTitle() {
        return this.tripPartyTitle;
    }

    public final String getTripPartyTitleAccessibility() {
        return this.tripPartyTitleAccessibility;
    }

    public final String getUnselectedAccessibility() {
        return this.unselectedAccessibility;
    }

    public final String getYourPartyHeader() {
        return this.yourPartyHeader;
    }

    public final String getYourPartyHeaderAccessibility() {
        return this.yourPartyHeaderAccessibility;
    }

    public final String getYourPartySizeHeader() {
        return this.yourPartySizeHeader;
    }

    public final void setAlternateCta(String str) {
        this.alternateCta = str;
    }

    public final void setAlternateNotInPartyHeader(String str) {
        this.alternateNotInPartyHeader = str;
    }

    public final void setAnonymousDecreaseGuestsButtonAccessibility(String str) {
        this.anonymousDecreaseGuestsButtonAccessibility = str;
    }

    public final void setAnonymousIncreaseGuestsButtonAccessibility(String str) {
        this.anonymousIncreaseGuestsButtonAccessibility = str;
    }

    public final void setCloseAccessibility(String str) {
        this.closeAccessibility = str;
    }

    public final void setCloseAccessibilityAndroid(String str) {
        this.closeAccessibilityAndroid = str;
    }

    public final void setDisabledAccessibility(String str) {
        this.disabledAccessibility = str;
    }

    public final void setEmptyListDetail(String str) {
        this.emptyListDetail = str;
    }

    public final void setErrorBody(String str) {
        this.errorBody = str;
    }

    public final void setErrorTitle(String str) {
        this.errorTitle = str;
    }

    public final void setGuestAddedAccessibility(String str) {
        this.guestAddedAccessibility = str;
    }

    public final void setGuestCheckedAccessibility(String str) {
        this.guestCheckedAccessibility = str;
    }

    public final void setGuestCountInstructionalDetail(String str) {
        this.guestCountInstructionalDetail = str;
    }

    public final void setGuestCountWarningDetail(String str) {
        this.guestCountWarningDetail = str;
    }

    public final void setGuestIneligibleAccessibility(String str) {
        this.guestIneligibleAccessibility = str;
    }

    public final void setGuestMustBeAccessibility(String str) {
        this.guestMustBeAccessibility = str;
    }

    public final void setGuestRemovedAccessibility(String str) {
        this.guestRemovedAccessibility = str;
    }

    public final void setGuestTripVQRowAccessibilityFormat(String str) {
        this.guestTripVQRowAccessibilityFormat = str;
    }

    public final void setGuestUncheckedAccessibilityAndroid(String str) {
        this.guestUncheckedAccessibilityAndroid = str;
    }

    public final void setHeader(String str) {
        this.header = str;
    }

    public final void setHeaderWithDeepLink(String str) {
        this.headerWithDeepLink = str;
    }

    public final void setIcons(CreatePartyIcons createPartyIcons) {
        Intrinsics.checkNotNullParameter(createPartyIcons, "<set-?>");
        this.icons = createPartyIcons;
    }

    public final void setImportantAccessibility(String str) {
        this.importantAccessibility = str;
    }

    public final void setJoinLoading(String str) {
        this.joinLoading = str;
    }

    public final void setLinkTicketCta(String str) {
        this.linkTicketCta = str;
    }

    public final void setLoading(String str) {
        this.loading = str;
    }

    public final void setMainCta(String str) {
        this.mainCta = str;
    }

    public final void setMaxPartySizeExceededMessage(String str) {
        this.maxPartySizeExceededMessage = str;
    }

    public final void setNotEligibleHeader(String str) {
        this.notEligibleHeader = str;
    }

    public final void setNotInPartyHeader(String str) {
        this.notInPartyHeader = str;
    }

    public final void setOpenAccessibility(String str) {
        this.openAccessibility = str;
    }

    public final void setSelectAll(String str) {
        this.selectAll = str;
    }

    public final void setSelectedAccessibility(String str) {
        this.selectedAccessibility = str;
    }

    public final void setTicketAlternateNameAccessibility(String str) {
        this.ticketAlternateNameAccessibility = str;
    }

    public final void setTotalGuestsHeader(String str) {
        this.totalGuestsHeader = str;
    }

    public final void setTripFnfCollapsibleDoubleTapCloseHintAccessibility(String str) {
        this.tripFnfCollapsibleDoubleTapCloseHintAccessibility = str;
    }

    public final void setTripFnfCollapsibleDoubleTapOpenHintAccessibility(String str) {
        this.tripFnfCollapsibleDoubleTapOpenHintAccessibility = str;
    }

    public final void setTripFnfTitle(String str) {
        this.tripFnfTitle = str;
    }

    public final void setTripPartyAndOthersTitleAccessibility(String str) {
        this.tripPartyAndOthersTitleAccessibility = str;
    }

    public final void setTripPartyTitle(String str) {
        this.tripPartyTitle = str;
    }

    public final void setTripPartyTitleAccessibility(String str) {
        this.tripPartyTitleAccessibility = str;
    }

    public final void setUnselectedAccessibility(String str) {
        this.unselectedAccessibility = str;
    }

    public final void setYourPartyHeader(String str) {
        this.yourPartyHeader = str;
    }

    public final void setYourPartyHeaderAccessibility(String str) {
        this.yourPartyHeaderAccessibility = str;
    }

    public final void setYourPartySizeHeader(String str) {
        this.yourPartySizeHeader = str;
    }
}
