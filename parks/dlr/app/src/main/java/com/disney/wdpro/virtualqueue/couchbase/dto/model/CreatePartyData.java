package com.disney.wdpro.virtualqueue.couchbase.dto.model;

import com.fasterxml.jackson.annotation.JsonAutoDetect;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes28.dex */
@JsonIgnoreProperties(ignoreUnknown = true)
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\bA\n\u0002\u0018\u0002\n\u0002\bV\b\u0007\u0018\u0000 \u009b\u00012\u00020\u0001:\u0004\u009b\u0001\u009c\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\tR\u001c\u0010\n\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\u0007\"\u0004\b\f\u0010\tR\u001c\u0010\r\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\u0007\"\u0004\b\u000f\u0010\tR\u001c\u0010\u0010\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\u0007\"\u0004\b\u0012\u0010\tR\u001c\u0010\u0013\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0014\u0010\u0007\"\u0004\b\u0015\u0010\tR\u001c\u0010\u0016\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0017\u0010\u0007\"\u0004\b\u0018\u0010\tR\u001c\u0010\u0019\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001a\u0010\u0007\"\u0004\b\u001b\u0010\tR\u001c\u0010\u001c\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001d\u0010\u0007\"\u0004\b\u001e\u0010\tR\u001c\u0010\u001f\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b \u0010\u0007\"\u0004\b!\u0010\tR\u001c\u0010\"\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b#\u0010\u0007\"\u0004\b$\u0010\tR\u001c\u0010%\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b&\u0010\u0007\"\u0004\b'\u0010\tR\u001c\u0010(\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b)\u0010\u0007\"\u0004\b*\u0010\tR\u001c\u0010+\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b,\u0010\u0007\"\u0004\b-\u0010\tR\u001c\u0010.\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b/\u0010\u0007\"\u0004\b0\u0010\tR\u001c\u00101\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b2\u0010\u0007\"\u0004\b3\u0010\tR\u001c\u00104\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b5\u0010\u0007\"\u0004\b6\u0010\tR\u001c\u00107\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b8\u0010\u0007\"\u0004\b9\u0010\tR\u001c\u0010:\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b;\u0010\u0007\"\u0004\b<\u0010\tR\u001c\u0010=\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b>\u0010\u0007\"\u0004\b?\u0010\tR\u001c\u0010@\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bA\u0010\u0007\"\u0004\bB\u0010\tR\u001c\u0010C\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bD\u0010\u0007\"\u0004\bE\u0010\tR\u001a\u0010F\u001a\u00020GX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bH\u0010I\"\u0004\bJ\u0010KR\u001c\u0010L\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bM\u0010\u0007\"\u0004\bN\u0010\tR\u001c\u0010O\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bP\u0010\u0007\"\u0004\bQ\u0010\tR\u001c\u0010R\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bS\u0010\u0007\"\u0004\bT\u0010\tR\u001c\u0010U\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bV\u0010\u0007\"\u0004\bW\u0010\tR\u001c\u0010X\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bY\u0010\u0007\"\u0004\bZ\u0010\tR\u001c\u0010[\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\\\u0010\u0007\"\u0004\b]\u0010\tR\u001c\u0010^\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b_\u0010\u0007\"\u0004\b`\u0010\tR\u001c\u0010a\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bb\u0010\u0007\"\u0004\bc\u0010\tR\u0013\u0010d\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\be\u0010\u0007R\u0013\u0010f\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\bg\u0010\u0007R\u001c\u0010h\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bi\u0010\u0007\"\u0004\bj\u0010\tR\u001c\u0010k\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bl\u0010\u0007\"\u0004\bm\u0010\tR\u0013\u0010n\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\bo\u0010\u0007R\u001c\u0010p\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bq\u0010\u0007\"\u0004\br\u0010\tR\u001c\u0010s\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bt\u0010\u0007\"\u0004\bu\u0010\tR\u0013\u0010v\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\bw\u0010\u0007R\u001c\u0010x\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\by\u0010\u0007\"\u0004\bz\u0010\tR\u001c\u0010{\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b|\u0010\u0007\"\u0004\b}\u0010\tR\u0013\u0010~\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u007f\u0010\u0007R\u001f\u0010\u0080\u0001\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u0010\n\u0000\u001a\u0005\b\u0081\u0001\u0010\u0007\"\u0005\b\u0082\u0001\u0010\tR\u001f\u0010\u0083\u0001\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u0010\n\u0000\u001a\u0005\b\u0084\u0001\u0010\u0007\"\u0005\b\u0085\u0001\u0010\tR\u001f\u0010\u0086\u0001\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u0010\n\u0000\u001a\u0005\b\u0087\u0001\u0010\u0007\"\u0005\b\u0088\u0001\u0010\tR\u001f\u0010\u0089\u0001\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u0010\n\u0000\u001a\u0005\b\u008a\u0001\u0010\u0007\"\u0005\b\u008b\u0001\u0010\tR\u001f\u0010\u008c\u0001\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u0010\n\u0000\u001a\u0005\b\u008d\u0001\u0010\u0007\"\u0005\b\u008e\u0001\u0010\tR\u001f\u0010\u008f\u0001\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u0010\n\u0000\u001a\u0005\b\u0090\u0001\u0010\u0007\"\u0005\b\u0091\u0001\u0010\tR\u001f\u0010\u0092\u0001\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u0010\n\u0000\u001a\u0005\b\u0093\u0001\u0010\u0007\"\u0005\b\u0094\u0001\u0010\tR\u001f\u0010\u0095\u0001\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u0010\n\u0000\u001a\u0005\b\u0096\u0001\u0010\u0007\"\u0005\b\u0097\u0001\u0010\tR\u001f\u0010\u0098\u0001\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u0010\n\u0000\u001a\u0005\b\u0099\u0001\u0010\u0007\"\u0005\b\u009a\u0001\u0010\t¨\u0006\u009d\u0001"}, d2 = {"Lcom/disney/wdpro/virtualqueue/couchbase/dto/model/CreatePartyData;", "", "<init>", "()V", "alternateCta", "", "getAlternateCta", "()Ljava/lang/String;", "setAlternateCta", "(Ljava/lang/String;)V", "emptyListDetail", "getEmptyListDetail", "setEmptyListDetail", "guestMustBeAccessibility", "getGuestMustBeAccessibility", "setGuestMustBeAccessibility", "guestIneligibleAccessibility", "getGuestIneligibleAccessibility", "setGuestIneligibleAccessibility", "header", "getHeader", "setHeader", "headerWithDeepLink", "getHeaderWithDeepLink", "setHeaderWithDeepLink", "importantAccessibility", "getImportantAccessibility", "setImportantAccessibility", "joinLoading", "getJoinLoading", "setJoinLoading", "linkTicketCta", "getLinkTicketCta", "setLinkTicketCta", "loading", "getLoading", "setLoading", "mainCta", "getMainCta", "setMainCta", "maxPartySizeExceededMessage", "getMaxPartySizeExceededMessage", "setMaxPartySizeExceededMessage", "notEligibleHeader", "getNotEligibleHeader", "setNotEligibleHeader", "notInPartyHeader", "getNotInPartyHeader", "setNotInPartyHeader", "selectAll", "getSelectAll", "setSelectAll", "yourPartyHeader", "getYourPartyHeader", "setYourPartyHeader", "yourPartyHeaderAccessibility", "getYourPartyHeaderAccessibility", "setYourPartyHeaderAccessibility", "yourPartySizeHeader", "getYourPartySizeHeader", "setYourPartySizeHeader", "guestCountInstructionalDetail", "getGuestCountInstructionalDetail", "setGuestCountInstructionalDetail", "totalGuestsHeader", "getTotalGuestsHeader", "setTotalGuestsHeader", "guestCountWarningDetail", "getGuestCountWarningDetail", "setGuestCountWarningDetail", "icons", "Lcom/disney/wdpro/virtualqueue/couchbase/dto/model/CreatePartyData$CreatePartyIcons;", "getIcons", "()Lcom/disney/wdpro/virtualqueue/couchbase/dto/model/CreatePartyData$CreatePartyIcons;", "setIcons", "(Lcom/disney/wdpro/virtualqueue/couchbase/dto/model/CreatePartyData$CreatePartyIcons;)V", "guestAddedAccessibility", "getGuestAddedAccessibility", "setGuestAddedAccessibility", "anonymousDecreaseGuestsButtonAccessibility", "getAnonymousDecreaseGuestsButtonAccessibility", "setAnonymousDecreaseGuestsButtonAccessibility", "anonymousIncreaseGuestsButtonAccessibility", "getAnonymousIncreaseGuestsButtonAccessibility", "setAnonymousIncreaseGuestsButtonAccessibility", "guestCheckedAccessibility", "getGuestCheckedAccessibility", "setGuestCheckedAccessibility", "guestRemovedAccessibility", "getGuestRemovedAccessibility", "setGuestRemovedAccessibility", "guestUncheckedAccessibilityAndroid", "getGuestUncheckedAccessibilityAndroid", "setGuestUncheckedAccessibilityAndroid", "ticketAlternateNameAccessibility", "getTicketAlternateNameAccessibility", "setTicketAlternateNameAccessibility", "alternateNotInPartyHeader", "getAlternateNotInPartyHeader", "setAlternateNotInPartyHeader", "passFor", "getPassFor", "ticketFor", "getTicketFor", "tripPartyTitle", "getTripPartyTitle", "setTripPartyTitle", "tripPartyTitleAccessibility", "getTripPartyTitleAccessibility", "setTripPartyTitleAccessibility", "tripPartyAndOthersTitle", "getTripPartyAndOthersTitle", "tripPartyAndOthersTitleAccessibility", "getTripPartyAndOthersTitleAccessibility", "setTripPartyAndOthersTitleAccessibility", "tripFnfTitle", "getTripFnfTitle", "setTripFnfTitle", "tripFnfTitleAccessibility", "getTripFnfTitleAccessibility", "errorTitle", "getErrorTitle", "setErrorTitle", "errorBody", "getErrorBody", "setErrorBody", "errorRefresh", "getErrorRefresh", "guestTripVQRowAccessibilityFormat", "getGuestTripVQRowAccessibilityFormat", "setGuestTripVQRowAccessibilityFormat", "disabledAccessibility", "getDisabledAccessibility", "setDisabledAccessibility", "selectedAccessibility", "getSelectedAccessibility", "setSelectedAccessibility", "unselectedAccessibility", "getUnselectedAccessibility", "setUnselectedAccessibility", "openAccessibility", "getOpenAccessibility", "setOpenAccessibility", "closeAccessibility", "getCloseAccessibility", "setCloseAccessibility", "closeAccessibilityAndroid", "getCloseAccessibilityAndroid", "setCloseAccessibilityAndroid", "tripFnfCollapsibleDoubleTapCloseHintAccessibility", "getTripFnfCollapsibleDoubleTapCloseHintAccessibility", "setTripFnfCollapsibleDoubleTapCloseHintAccessibility", "tripFnfCollapsibleDoubleTapOpenHintAccessibility", "getTripFnfCollapsibleDoubleTapOpenHintAccessibility", "setTripFnfCollapsibleDoubleTapOpenHintAccessibility", "Companion", "CreatePartyIcons", "virtual-queue-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@JsonAutoDetect(fieldVisibility = JsonAutoDetect.Visibility.ANY)
public final class CreatePartyData {

    @NotNull
    public static final String KEY = "createParty";

    @Nullable
    private String alternateCta;

    @Nullable
    private String alternateNotInPartyHeader;

    @Nullable
    private String anonymousDecreaseGuestsButtonAccessibility;

    @Nullable
    private String anonymousIncreaseGuestsButtonAccessibility;

    @Nullable
    private String closeAccessibility;

    @Nullable
    private String closeAccessibilityAndroid;

    @Nullable
    private String disabledAccessibility;

    @Nullable
    private String emptyListDetail;

    @Nullable
    private String errorBody;

    @Nullable
    private final String errorRefresh;

    @Nullable
    private String errorTitle;

    @Nullable
    private String guestAddedAccessibility;

    @Nullable
    private String guestCheckedAccessibility;

    @Nullable
    private String guestCountInstructionalDetail;

    @Nullable
    private String guestCountWarningDetail;

    @Nullable
    private String guestIneligibleAccessibility;

    @Nullable
    private String guestMustBeAccessibility;

    @Nullable
    private String guestRemovedAccessibility;

    @Nullable
    private String guestTripVQRowAccessibilityFormat;

    @Nullable
    private String guestUncheckedAccessibilityAndroid;

    @Nullable
    private String header;

    @Nullable
    private String headerWithDeepLink;

    @NotNull
    private CreatePartyIcons icons = new CreatePartyIcons();

    @Nullable
    private String importantAccessibility;

    @Nullable
    private String joinLoading;

    @Nullable
    private String linkTicketCta;

    @Nullable
    private String loading;

    @Nullable
    private String mainCta;

    @Nullable
    private String maxPartySizeExceededMessage;

    @Nullable
    private String notEligibleHeader;

    @Nullable
    private String notInPartyHeader;

    @Nullable
    private String openAccessibility;

    @Nullable
    private final String passFor;

    @Nullable
    private String selectAll;

    @Nullable
    private String selectedAccessibility;

    @Nullable
    private String ticketAlternateNameAccessibility;

    @Nullable
    private final String ticketFor;

    @Nullable
    private String totalGuestsHeader;

    @Nullable
    private String tripFnfCollapsibleDoubleTapCloseHintAccessibility;

    @Nullable
    private String tripFnfCollapsibleDoubleTapOpenHintAccessibility;

    @Nullable
    private String tripFnfTitle;

    @Nullable
    private final String tripFnfTitleAccessibility;

    @Nullable
    private final String tripPartyAndOthersTitle;

    @Nullable
    private String tripPartyAndOthersTitleAccessibility;

    @Nullable
    private String tripPartyTitle;

    @Nullable
    private String tripPartyTitleAccessibility;

    @Nullable
    private String unselectedAccessibility;

    @Nullable
    private String yourPartyHeader;

    @Nullable
    private String yourPartyHeaderAccessibility;

    @Nullable
    private String yourPartySizeHeader;
    public static final int $stable = 8;

    @JsonIgnoreProperties(ignoreUnknown = true)
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u001a\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\tR\u001c\u0010\n\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\u0007\"\u0004\b\f\u0010\tR\u001c\u0010\r\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\u0007\"\u0004\b\u000f\u0010\tR\u001c\u0010\u0010\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\u0007\"\u0004\b\u0012\u0010\tR\u001c\u0010\u0013\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0014\u0010\u0007\"\u0004\b\u0015\u0010\tR\u001c\u0010\u0016\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0017\u0010\u0007\"\u0004\b\u0018\u0010\tR\u001c\u0010\u0019\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001a\u0010\u0007\"\u0004\b\u001b\u0010\tR\u001c\u0010\u001c\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001d\u0010\u0007\"\u0004\b\u001e\u0010\t¨\u0006\u001f"}, d2 = {"Lcom/disney/wdpro/virtualqueue/couchbase/dto/model/CreatePartyData$CreatePartyIcons;", "", "<init>", "()V", "guestPassIcon", "", "getGuestPassIcon", "()Ljava/lang/String;", "setGuestPassIcon", "(Ljava/lang/String;)V", "maxPartyIcon", "getMaxPartyIcon", "setMaxPartyIcon", "parkingIcon", "getParkingIcon", "setParkingIcon", "passIcon", "getPassIcon", "setPassIcon", "specialEventIcon", "getSpecialEventIcon", "setSpecialEventIcon", "ticketIcon", "getTicketIcon", "setTicketIcon", "norgieDownArrow", "getNorgieDownArrow", "setNorgieDownArrow", "norgieRightArrow", "getNorgieRightArrow", "setNorgieRightArrow", "virtual-queue-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    @JsonAutoDetect(fieldVisibility = JsonAutoDetect.Visibility.ANY)
    public static final class CreatePartyIcons {
        public static final int $stable = 8;

        @Nullable
        private String guestPassIcon;

        @Nullable
        private String maxPartyIcon;

        @Nullable
        private String norgieDownArrow;

        @Nullable
        private String norgieRightArrow;

        @Nullable
        private String parkingIcon;

        @Nullable
        private String passIcon;

        @Nullable
        private String specialEventIcon;

        @Nullable
        private String ticketIcon;

        @Nullable
        public final String getGuestPassIcon() {
            return this.guestPassIcon;
        }

        @Nullable
        public final String getMaxPartyIcon() {
            return this.maxPartyIcon;
        }

        @Nullable
        public final String getNorgieDownArrow() {
            return this.norgieDownArrow;
        }

        @Nullable
        public final String getNorgieRightArrow() {
            return this.norgieRightArrow;
        }

        @Nullable
        public final String getParkingIcon() {
            return this.parkingIcon;
        }

        @Nullable
        public final String getPassIcon() {
            return this.passIcon;
        }

        @Nullable
        public final String getSpecialEventIcon() {
            return this.specialEventIcon;
        }

        @Nullable
        public final String getTicketIcon() {
            return this.ticketIcon;
        }

        public final void setGuestPassIcon(@Nullable String str) {
            this.guestPassIcon = str;
        }

        public final void setMaxPartyIcon(@Nullable String str) {
            this.maxPartyIcon = str;
        }

        public final void setNorgieDownArrow(@Nullable String str) {
            this.norgieDownArrow = str;
        }

        public final void setNorgieRightArrow(@Nullable String str) {
            this.norgieRightArrow = str;
        }

        public final void setParkingIcon(@Nullable String str) {
            this.parkingIcon = str;
        }

        public final void setPassIcon(@Nullable String str) {
            this.passIcon = str;
        }

        public final void setSpecialEventIcon(@Nullable String str) {
            this.specialEventIcon = str;
        }

        public final void setTicketIcon(@Nullable String str) {
            this.ticketIcon = str;
        }
    }

    @Nullable
    public final String getAlternateCta() {
        return this.alternateCta;
    }

    @Nullable
    public final String getAlternateNotInPartyHeader() {
        return this.alternateNotInPartyHeader;
    }

    @Nullable
    public final String getAnonymousDecreaseGuestsButtonAccessibility() {
        return this.anonymousDecreaseGuestsButtonAccessibility;
    }

    @Nullable
    public final String getAnonymousIncreaseGuestsButtonAccessibility() {
        return this.anonymousIncreaseGuestsButtonAccessibility;
    }

    @Nullable
    public final String getCloseAccessibility() {
        return this.closeAccessibility;
    }

    @Nullable
    public final String getCloseAccessibilityAndroid() {
        return this.closeAccessibilityAndroid;
    }

    @Nullable
    public final String getDisabledAccessibility() {
        return this.disabledAccessibility;
    }

    @Nullable
    public final String getEmptyListDetail() {
        return this.emptyListDetail;
    }

    @Nullable
    public final String getErrorBody() {
        return this.errorBody;
    }

    @Nullable
    public final String getErrorRefresh() {
        return this.errorRefresh;
    }

    @Nullable
    public final String getErrorTitle() {
        return this.errorTitle;
    }

    @Nullable
    public final String getGuestAddedAccessibility() {
        return this.guestAddedAccessibility;
    }

    @Nullable
    public final String getGuestCheckedAccessibility() {
        return this.guestCheckedAccessibility;
    }

    @Nullable
    public final String getGuestCountInstructionalDetail() {
        return this.guestCountInstructionalDetail;
    }

    @Nullable
    public final String getGuestCountWarningDetail() {
        return this.guestCountWarningDetail;
    }

    @Nullable
    public final String getGuestIneligibleAccessibility() {
        return this.guestIneligibleAccessibility;
    }

    @Nullable
    public final String getGuestMustBeAccessibility() {
        return this.guestMustBeAccessibility;
    }

    @Nullable
    public final String getGuestRemovedAccessibility() {
        return this.guestRemovedAccessibility;
    }

    @Nullable
    public final String getGuestTripVQRowAccessibilityFormat() {
        return this.guestTripVQRowAccessibilityFormat;
    }

    @Nullable
    public final String getGuestUncheckedAccessibilityAndroid() {
        return this.guestUncheckedAccessibilityAndroid;
    }

    @Nullable
    public final String getHeader() {
        return this.header;
    }

    @Nullable
    public final String getHeaderWithDeepLink() {
        return this.headerWithDeepLink;
    }

    @NotNull
    public final CreatePartyIcons getIcons() {
        return this.icons;
    }

    @Nullable
    public final String getImportantAccessibility() {
        return this.importantAccessibility;
    }

    @Nullable
    public final String getJoinLoading() {
        return this.joinLoading;
    }

    @Nullable
    public final String getLinkTicketCta() {
        return this.linkTicketCta;
    }

    @Nullable
    public final String getLoading() {
        return this.loading;
    }

    @Nullable
    public final String getMainCta() {
        return this.mainCta;
    }

    @Nullable
    public final String getMaxPartySizeExceededMessage() {
        return this.maxPartySizeExceededMessage;
    }

    @Nullable
    public final String getNotEligibleHeader() {
        return this.notEligibleHeader;
    }

    @Nullable
    public final String getNotInPartyHeader() {
        return this.notInPartyHeader;
    }

    @Nullable
    public final String getOpenAccessibility() {
        return this.openAccessibility;
    }

    @Nullable
    public final String getPassFor() {
        return this.passFor;
    }

    @Nullable
    public final String getSelectAll() {
        return this.selectAll;
    }

    @Nullable
    public final String getSelectedAccessibility() {
        return this.selectedAccessibility;
    }

    @Nullable
    public final String getTicketAlternateNameAccessibility() {
        return this.ticketAlternateNameAccessibility;
    }

    @Nullable
    public final String getTicketFor() {
        return this.ticketFor;
    }

    @Nullable
    public final String getTotalGuestsHeader() {
        return this.totalGuestsHeader;
    }

    @Nullable
    public final String getTripFnfCollapsibleDoubleTapCloseHintAccessibility() {
        return this.tripFnfCollapsibleDoubleTapCloseHintAccessibility;
    }

    @Nullable
    public final String getTripFnfCollapsibleDoubleTapOpenHintAccessibility() {
        return this.tripFnfCollapsibleDoubleTapOpenHintAccessibility;
    }

    @Nullable
    public final String getTripFnfTitle() {
        return this.tripFnfTitle;
    }

    @Nullable
    public final String getTripFnfTitleAccessibility() {
        return this.tripFnfTitleAccessibility;
    }

    @Nullable
    public final String getTripPartyAndOthersTitle() {
        return this.tripPartyAndOthersTitle;
    }

    @Nullable
    public final String getTripPartyAndOthersTitleAccessibility() {
        return this.tripPartyAndOthersTitleAccessibility;
    }

    @Nullable
    public final String getTripPartyTitle() {
        return this.tripPartyTitle;
    }

    @Nullable
    public final String getTripPartyTitleAccessibility() {
        return this.tripPartyTitleAccessibility;
    }

    @Nullable
    public final String getUnselectedAccessibility() {
        return this.unselectedAccessibility;
    }

    @Nullable
    public final String getYourPartyHeader() {
        return this.yourPartyHeader;
    }

    @Nullable
    public final String getYourPartyHeaderAccessibility() {
        return this.yourPartyHeaderAccessibility;
    }

    @Nullable
    public final String getYourPartySizeHeader() {
        return this.yourPartySizeHeader;
    }

    public final void setAlternateCta(@Nullable String str) {
        this.alternateCta = str;
    }

    public final void setAlternateNotInPartyHeader(@Nullable String str) {
        this.alternateNotInPartyHeader = str;
    }

    public final void setAnonymousDecreaseGuestsButtonAccessibility(@Nullable String str) {
        this.anonymousDecreaseGuestsButtonAccessibility = str;
    }

    public final void setAnonymousIncreaseGuestsButtonAccessibility(@Nullable String str) {
        this.anonymousIncreaseGuestsButtonAccessibility = str;
    }

    public final void setCloseAccessibility(@Nullable String str) {
        this.closeAccessibility = str;
    }

    public final void setCloseAccessibilityAndroid(@Nullable String str) {
        this.closeAccessibilityAndroid = str;
    }

    public final void setDisabledAccessibility(@Nullable String str) {
        this.disabledAccessibility = str;
    }

    public final void setEmptyListDetail(@Nullable String str) {
        this.emptyListDetail = str;
    }

    public final void setErrorBody(@Nullable String str) {
        this.errorBody = str;
    }

    public final void setErrorTitle(@Nullable String str) {
        this.errorTitle = str;
    }

    public final void setGuestAddedAccessibility(@Nullable String str) {
        this.guestAddedAccessibility = str;
    }

    public final void setGuestCheckedAccessibility(@Nullable String str) {
        this.guestCheckedAccessibility = str;
    }

    public final void setGuestCountInstructionalDetail(@Nullable String str) {
        this.guestCountInstructionalDetail = str;
    }

    public final void setGuestCountWarningDetail(@Nullable String str) {
        this.guestCountWarningDetail = str;
    }

    public final void setGuestIneligibleAccessibility(@Nullable String str) {
        this.guestIneligibleAccessibility = str;
    }

    public final void setGuestMustBeAccessibility(@Nullable String str) {
        this.guestMustBeAccessibility = str;
    }

    public final void setGuestRemovedAccessibility(@Nullable String str) {
        this.guestRemovedAccessibility = str;
    }

    public final void setGuestTripVQRowAccessibilityFormat(@Nullable String str) {
        this.guestTripVQRowAccessibilityFormat = str;
    }

    public final void setGuestUncheckedAccessibilityAndroid(@Nullable String str) {
        this.guestUncheckedAccessibilityAndroid = str;
    }

    public final void setHeader(@Nullable String str) {
        this.header = str;
    }

    public final void setHeaderWithDeepLink(@Nullable String str) {
        this.headerWithDeepLink = str;
    }

    public final void setIcons(@NotNull CreatePartyIcons createPartyIcons) {
        Intrinsics.checkNotNullParameter(createPartyIcons, "<set-?>");
        this.icons = createPartyIcons;
    }

    public final void setImportantAccessibility(@Nullable String str) {
        this.importantAccessibility = str;
    }

    public final void setJoinLoading(@Nullable String str) {
        this.joinLoading = str;
    }

    public final void setLinkTicketCta(@Nullable String str) {
        this.linkTicketCta = str;
    }

    public final void setLoading(@Nullable String str) {
        this.loading = str;
    }

    public final void setMainCta(@Nullable String str) {
        this.mainCta = str;
    }

    public final void setMaxPartySizeExceededMessage(@Nullable String str) {
        this.maxPartySizeExceededMessage = str;
    }

    public final void setNotEligibleHeader(@Nullable String str) {
        this.notEligibleHeader = str;
    }

    public final void setNotInPartyHeader(@Nullable String str) {
        this.notInPartyHeader = str;
    }

    public final void setOpenAccessibility(@Nullable String str) {
        this.openAccessibility = str;
    }

    public final void setSelectAll(@Nullable String str) {
        this.selectAll = str;
    }

    public final void setSelectedAccessibility(@Nullable String str) {
        this.selectedAccessibility = str;
    }

    public final void setTicketAlternateNameAccessibility(@Nullable String str) {
        this.ticketAlternateNameAccessibility = str;
    }

    public final void setTotalGuestsHeader(@Nullable String str) {
        this.totalGuestsHeader = str;
    }

    public final void setTripFnfCollapsibleDoubleTapCloseHintAccessibility(@Nullable String str) {
        this.tripFnfCollapsibleDoubleTapCloseHintAccessibility = str;
    }

    public final void setTripFnfCollapsibleDoubleTapOpenHintAccessibility(@Nullable String str) {
        this.tripFnfCollapsibleDoubleTapOpenHintAccessibility = str;
    }

    public final void setTripFnfTitle(@Nullable String str) {
        this.tripFnfTitle = str;
    }

    public final void setTripPartyAndOthersTitleAccessibility(@Nullable String str) {
        this.tripPartyAndOthersTitleAccessibility = str;
    }

    public final void setTripPartyTitle(@Nullable String str) {
        this.tripPartyTitle = str;
    }

    public final void setTripPartyTitleAccessibility(@Nullable String str) {
        this.tripPartyTitleAccessibility = str;
    }

    public final void setUnselectedAccessibility(@Nullable String str) {
        this.unselectedAccessibility = str;
    }

    public final void setYourPartyHeader(@Nullable String str) {
        this.yourPartyHeader = str;
    }

    public final void setYourPartyHeaderAccessibility(@Nullable String str) {
        this.yourPartyHeaderAccessibility = str;
    }

    public final void setYourPartySizeHeader(@Nullable String str) {
        this.yourPartySizeHeader = str;
    }
}
