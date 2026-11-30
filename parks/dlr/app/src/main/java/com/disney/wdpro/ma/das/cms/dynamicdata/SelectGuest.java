package com.disney.wdpro.ma.das.cms.dynamicdata;

import com.disney.wdpro.itinerary_cache.analytics.ItineraryCacheAnalyticsUtils;
import com.disney.wdpro.ma.support.couchbase.MagicAccessDocumentValidation;
import com.google.android.gms.vision.barcode.Barcode;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes4.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b#\n\u0002\u0018\u0002\n\u0002\b\u001f\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\b\u0086\b\u0018\u00002\u00020\u0001:\u0001kB«\u0002\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\r\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0010\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0011\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0012\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0013\u001a\u0004\u0018\u00010\u0014\u0012\b\u0010\u0015\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0016\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0017\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0018\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0019\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u001a\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u001b\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u001c\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u001d\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u001e\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u001f\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010 \u001a\u0004\u0018\u00010!¢\u0006\u0004\b\"\u0010#J\b\u0010D\u001a\u00020EH\u0016J\u000b\u0010F\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010G\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010H\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010I\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010J\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010K\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010L\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010M\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010N\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010O\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010P\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010Q\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010R\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010S\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010T\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010U\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010V\u001a\u0004\u0018\u00010\u0014HÆ\u0003J\u000b\u0010W\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010X\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010Y\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010Z\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010[\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\\\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010]\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010^\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010_\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010`\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010a\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010b\u001a\u0004\u0018\u00010!HÆ\u0003Jå\u0002\u0010c\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u00142\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0018\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0019\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u001a\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u001b\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u001c\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u001d\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u001e\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u001f\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010 \u001a\u0004\u0018\u00010!HÆ\u0001J\u0013\u0010d\u001a\u00020e2\b\u0010f\u001a\u0004\u0018\u00010gHÖ\u0003J\t\u0010h\u001a\u00020iHÖ\u0001J\t\u0010j\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b$\u0010%R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b&\u0010%R\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b'\u0010%R\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b(\u0010%R\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b)\u0010%R\u0013\u0010\b\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b*\u0010%R\u0013\u0010\t\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b+\u0010%R\u0013\u0010\n\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b,\u0010%R\u0013\u0010\u000b\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b-\u0010%R\u0013\u0010\f\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b.\u0010%R\u0013\u0010\r\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b/\u0010%R\u0013\u0010\u000e\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b0\u0010%R\u0013\u0010\u000f\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b1\u0010%R\u0013\u0010\u0010\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b2\u0010%R\u0013\u0010\u0011\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b3\u0010%R\u0013\u0010\u0012\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b4\u0010%R\u0013\u0010\u0013\u001a\u0004\u0018\u00010\u0014¢\u0006\b\n\u0000\u001a\u0004\b5\u00106R\u0013\u0010\u0015\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b7\u0010%R\u0013\u0010\u0016\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b8\u0010%R\u0013\u0010\u0017\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b9\u0010%R\u0013\u0010\u0018\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b:\u0010%R\u0013\u0010\u0019\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b;\u0010%R\u0013\u0010\u001a\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b<\u0010%R\u0013\u0010\u001b\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b=\u0010%R\u0013\u0010\u001c\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b>\u0010%R\u0013\u0010\u001d\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b?\u0010%R\u0013\u0010\u001e\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b@\u0010%R\u0013\u0010\u001f\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\bA\u0010%R\u0013\u0010 \u001a\u0004\u0018\u00010!¢\u0006\b\n\u0000\u001a\u0004\bB\u0010C¨\u0006l"}, d2 = {"Lcom/disney/wdpro/ma/das/cms/dynamicdata/SelectGuest;", "Lcom/disney/wdpro/ma/support/couchbase/MagicAccessDocumentValidation;", "pageTitle", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "pageTitleAccessibility", "loaderText", "loaderTextAccessibility", "selectAllMessage", "selectAllMessageAccessibility", "requiredGuestHeader", "requiredGuestHeaderAccessibility", "changeRequiredGuestCTA", "changeRequiredGuestCTAAccessibility", "selectedPartyTitle", "selectedPartyTitleAccessibility", "nonSelectedPartyTitle", "nonSelectedPartyTitleAccessibility", "continueCTA", "continueCTAAccessibility", "unableToDisplayImg", "Lcom/disney/wdpro/ma/das/cms/dynamicdata/DasUnableToDisplayAsset;", "unableToDisplayMessage", "unableToDisplayMessageAccessibility", "selectGuestAccessibility", "disabledSelectGuestAccessibility", "guestAddedAccessibilityAnnouncement", "guestRemovedAccessibilityAnnouncement", "selectAllAccessibility", "infoFooterAssetId", "infoFooterMessage", "dasWebLinkWDW", "infoFooterMessageAccessibility", "errorBanners", "Lcom/disney/wdpro/ma/das/cms/dynamicdata/SelectGuest$ErrorBanners;", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/disney/wdpro/ma/das/cms/dynamicdata/DasUnableToDisplayAsset;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/disney/wdpro/ma/das/cms/dynamicdata/SelectGuest$ErrorBanners;)V", "getPageTitle", "()Ljava/lang/String;", "getPageTitleAccessibility", "getLoaderText", "getLoaderTextAccessibility", "getSelectAllMessage", "getSelectAllMessageAccessibility", "getRequiredGuestHeader", "getRequiredGuestHeaderAccessibility", "getChangeRequiredGuestCTA", "getChangeRequiredGuestCTAAccessibility", "getSelectedPartyTitle", "getSelectedPartyTitleAccessibility", "getNonSelectedPartyTitle", "getNonSelectedPartyTitleAccessibility", "getContinueCTA", "getContinueCTAAccessibility", "getUnableToDisplayImg", "()Lcom/disney/wdpro/ma/das/cms/dynamicdata/DasUnableToDisplayAsset;", "getUnableToDisplayMessage", "getUnableToDisplayMessageAccessibility", "getSelectGuestAccessibility", "getDisabledSelectGuestAccessibility", "getGuestAddedAccessibilityAnnouncement", "getGuestRemovedAccessibilityAnnouncement", "getSelectAllAccessibility", "getInfoFooterAssetId", "getInfoFooterMessage", "getDasWebLinkWDW", "getInfoFooterMessageAccessibility", "getErrorBanners", "()Lcom/disney/wdpro/ma/das/cms/dynamicdata/SelectGuest$ErrorBanners;", "isValid", "Lcom/disney/wdpro/ma/support/couchbase/MagicAccessDocumentValidation$ValidationResult;", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "component13", "component14", "component15", "component16", "component17", "component18", "component19", "component20", "component21", "component22", "component23", "component24", "component25", "component26", "component27", "component28", "component29", "copy", "equals", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "other", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "hashCode", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "toString", "ErrorBanners", "ma-das-cms_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class SelectGuest implements MagicAccessDocumentValidation {

    @Nullable
    private final String changeRequiredGuestCTA;

    @Nullable
    private final String changeRequiredGuestCTAAccessibility;

    @Nullable
    private final String continueCTA;

    @Nullable
    private final String continueCTAAccessibility;

    @Nullable
    private final String dasWebLinkWDW;

    @Nullable
    private final String disabledSelectGuestAccessibility;

    @Nullable
    private final ErrorBanners errorBanners;

    @Nullable
    private final String guestAddedAccessibilityAnnouncement;

    @Nullable
    private final String guestRemovedAccessibilityAnnouncement;

    @Nullable
    private final String infoFooterAssetId;

    @Nullable
    private final String infoFooterMessage;

    @Nullable
    private final String infoFooterMessageAccessibility;

    @Nullable
    private final String loaderText;

    @Nullable
    private final String loaderTextAccessibility;

    @Nullable
    private final String nonSelectedPartyTitle;

    @Nullable
    private final String nonSelectedPartyTitleAccessibility;

    @Nullable
    private final String pageTitle;

    @Nullable
    private final String pageTitleAccessibility;

    @Nullable
    private final String requiredGuestHeader;

    @Nullable
    private final String requiredGuestHeaderAccessibility;

    @Nullable
    private final String selectAllAccessibility;

    @Nullable
    private final String selectAllMessage;

    @Nullable
    private final String selectAllMessageAccessibility;

    @Nullable
    private final String selectGuestAccessibility;

    @Nullable
    private final String selectedPartyTitle;

    @Nullable
    private final String selectedPartyTitleAccessibility;

    @Nullable
    private final DasUnableToDisplayAsset unableToDisplayImg;

    @Nullable
    private final String unableToDisplayMessage;

    @Nullable
    private final String unableToDisplayMessageAccessibility;

    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B%\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\u000b\u0010\f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\r\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u000e\u001a\u0004\u0018\u00010\u0003HÆ\u0003J-\u0010\u000f\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001J\t\u0010\u0015\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\tR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\t¨\u0006\u0016"}, d2 = {"Lcom/disney/wdpro/ma/das/cms/dynamicdata/SelectGuest$ErrorBanners;", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "maxPartySelectedMessage", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "eligibilityFailureTitle", "eligibilityFailureMessage", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getMaxPartySelectedMessage", "()Ljava/lang/String;", "getEligibilityFailureTitle", "getEligibilityFailureMessage", "component1", "component2", "component3", "copy", "equals", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "other", "hashCode", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "toString", "ma-das-cms_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class ErrorBanners {

        @Nullable
        private final String eligibilityFailureMessage;

        @Nullable
        private final String eligibilityFailureTitle;

        @Nullable
        private final String maxPartySelectedMessage;

        public ErrorBanners(@Nullable String str, @Nullable String str2, @Nullable String str3) {
            this.maxPartySelectedMessage = str;
            this.eligibilityFailureTitle = str2;
            this.eligibilityFailureMessage = str3;
        }

        public static /* synthetic */ ErrorBanners copy$default(ErrorBanners errorBanners, String str, String str2, String str3, int i, Object obj) {
            if ((i & 1) != 0) {
                str = errorBanners.maxPartySelectedMessage;
            }
            if ((i & 2) != 0) {
                str2 = errorBanners.eligibilityFailureTitle;
            }
            if ((i & 4) != 0) {
                str3 = errorBanners.eligibilityFailureMessage;
            }
            return errorBanners.copy(str, str2, str3);
        }

        @Nullable
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getMaxPartySelectedMessage() {
            return this.maxPartySelectedMessage;
        }

        @Nullable
        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getEligibilityFailureTitle() {
            return this.eligibilityFailureTitle;
        }

        @Nullable
        /* JADX INFO: renamed from: component3, reason: from getter */
        public final String getEligibilityFailureMessage() {
            return this.eligibilityFailureMessage;
        }

        @NotNull
        public final ErrorBanners copy(@Nullable String maxPartySelectedMessage, @Nullable String eligibilityFailureTitle, @Nullable String eligibilityFailureMessage) {
            return new ErrorBanners(maxPartySelectedMessage, eligibilityFailureTitle, eligibilityFailureMessage);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof ErrorBanners)) {
                return false;
            }
            ErrorBanners errorBanners = (ErrorBanners) other;
            return Intrinsics.areEqual(this.maxPartySelectedMessage, errorBanners.maxPartySelectedMessage) && Intrinsics.areEqual(this.eligibilityFailureTitle, errorBanners.eligibilityFailureTitle) && Intrinsics.areEqual(this.eligibilityFailureMessage, errorBanners.eligibilityFailureMessage);
        }

        @Nullable
        public final String getEligibilityFailureMessage() {
            return this.eligibilityFailureMessage;
        }

        @Nullable
        public final String getEligibilityFailureTitle() {
            return this.eligibilityFailureTitle;
        }

        @Nullable
        public final String getMaxPartySelectedMessage() {
            return this.maxPartySelectedMessage;
        }

        public int hashCode() {
            String str = this.maxPartySelectedMessage;
            int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
            String str2 = this.eligibilityFailureTitle;
            int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
            String str3 = this.eligibilityFailureMessage;
            return iHashCode2 + (str3 != null ? str3.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "ErrorBanners(maxPartySelectedMessage=" + this.maxPartySelectedMessage + ", eligibilityFailureTitle=" + this.eligibilityFailureTitle + ", eligibilityFailureMessage=" + this.eligibilityFailureMessage + ")";
        }
    }

    public SelectGuest(@Nullable String str, @Nullable String str2, @Nullable String str3, @Nullable String str4, @Nullable String str5, @Nullable String str6, @Nullable String str7, @Nullable String str8, @Nullable String str9, @Nullable String str10, @Nullable String str11, @Nullable String str12, @Nullable String str13, @Nullable String str14, @Nullable String str15, @Nullable String str16, @Nullable DasUnableToDisplayAsset dasUnableToDisplayAsset, @Nullable String str17, @Nullable String str18, @Nullable String str19, @Nullable String str20, @Nullable String str21, @Nullable String str22, @Nullable String str23, @Nullable String str24, @Nullable String str25, @Nullable String str26, @Nullable String str27, @Nullable ErrorBanners errorBanners) {
        this.pageTitle = str;
        this.pageTitleAccessibility = str2;
        this.loaderText = str3;
        this.loaderTextAccessibility = str4;
        this.selectAllMessage = str5;
        this.selectAllMessageAccessibility = str6;
        this.requiredGuestHeader = str7;
        this.requiredGuestHeaderAccessibility = str8;
        this.changeRequiredGuestCTA = str9;
        this.changeRequiredGuestCTAAccessibility = str10;
        this.selectedPartyTitle = str11;
        this.selectedPartyTitleAccessibility = str12;
        this.nonSelectedPartyTitle = str13;
        this.nonSelectedPartyTitleAccessibility = str14;
        this.continueCTA = str15;
        this.continueCTAAccessibility = str16;
        this.unableToDisplayImg = dasUnableToDisplayAsset;
        this.unableToDisplayMessage = str17;
        this.unableToDisplayMessageAccessibility = str18;
        this.selectGuestAccessibility = str19;
        this.disabledSelectGuestAccessibility = str20;
        this.guestAddedAccessibilityAnnouncement = str21;
        this.guestRemovedAccessibilityAnnouncement = str22;
        this.selectAllAccessibility = str23;
        this.infoFooterAssetId = str24;
        this.infoFooterMessage = str25;
        this.dasWebLinkWDW = str26;
        this.infoFooterMessageAccessibility = str27;
        this.errorBanners = errorBanners;
    }

    public static /* synthetic */ SelectGuest copy$default(SelectGuest selectGuest, String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10, String str11, String str12, String str13, String str14, String str15, String str16, DasUnableToDisplayAsset dasUnableToDisplayAsset, String str17, String str18, String str19, String str20, String str21, String str22, String str23, String str24, String str25, String str26, String str27, ErrorBanners errorBanners, int i, Object obj) {
        ErrorBanners errorBanners2;
        String str28;
        String str29 = (i & 1) != 0 ? selectGuest.pageTitle : str;
        String str30 = (i & 2) != 0 ? selectGuest.pageTitleAccessibility : str2;
        String str31 = (i & 4) != 0 ? selectGuest.loaderText : str3;
        String str32 = (i & 8) != 0 ? selectGuest.loaderTextAccessibility : str4;
        String str33 = (i & 16) != 0 ? selectGuest.selectAllMessage : str5;
        String str34 = (i & 32) != 0 ? selectGuest.selectAllMessageAccessibility : str6;
        String str35 = (i & 64) != 0 ? selectGuest.requiredGuestHeader : str7;
        String str36 = (i & Barcode.ITF) != 0 ? selectGuest.requiredGuestHeaderAccessibility : str8;
        String str37 = (i & Barcode.QR_CODE) != 0 ? selectGuest.changeRequiredGuestCTA : str9;
        String str38 = (i & Barcode.UPC_A) != 0 ? selectGuest.changeRequiredGuestCTAAccessibility : str10;
        String str39 = (i & Barcode.UPC_E) != 0 ? selectGuest.selectedPartyTitle : str11;
        String str40 = (i & Barcode.PDF417) != 0 ? selectGuest.selectedPartyTitleAccessibility : str12;
        String str41 = (i & Barcode.AZTEC) != 0 ? selectGuest.nonSelectedPartyTitle : str13;
        String str42 = (i & 8192) != 0 ? selectGuest.nonSelectedPartyTitleAccessibility : str14;
        String str43 = str29;
        String str44 = (i & 16384) != 0 ? selectGuest.continueCTA : str15;
        String str45 = (i & 32768) != 0 ? selectGuest.continueCTAAccessibility : str16;
        DasUnableToDisplayAsset dasUnableToDisplayAsset2 = (i & 65536) != 0 ? selectGuest.unableToDisplayImg : dasUnableToDisplayAsset;
        String str46 = (i & 131072) != 0 ? selectGuest.unableToDisplayMessage : str17;
        String str47 = (i & 262144) != 0 ? selectGuest.unableToDisplayMessageAccessibility : str18;
        String str48 = (i & 524288) != 0 ? selectGuest.selectGuestAccessibility : str19;
        String str49 = (i & 1048576) != 0 ? selectGuest.disabledSelectGuestAccessibility : str20;
        String str50 = (i & 2097152) != 0 ? selectGuest.guestAddedAccessibilityAnnouncement : str21;
        String str51 = (i & 4194304) != 0 ? selectGuest.guestRemovedAccessibilityAnnouncement : str22;
        String str52 = (i & 8388608) != 0 ? selectGuest.selectAllAccessibility : str23;
        String str53 = (i & 16777216) != 0 ? selectGuest.infoFooterAssetId : str24;
        String str54 = (i & 33554432) != 0 ? selectGuest.infoFooterMessage : str25;
        String str55 = (i & 67108864) != 0 ? selectGuest.dasWebLinkWDW : str26;
        String str56 = (i & 134217728) != 0 ? selectGuest.infoFooterMessageAccessibility : str27;
        if ((i & 268435456) != 0) {
            str28 = str56;
            errorBanners2 = selectGuest.errorBanners;
        } else {
            errorBanners2 = errorBanners;
            str28 = str56;
        }
        return selectGuest.copy(str43, str30, str31, str32, str33, str34, str35, str36, str37, str38, str39, str40, str41, str42, str44, str45, dasUnableToDisplayAsset2, str46, str47, str48, str49, str50, str51, str52, str53, str54, str55, str28, errorBanners2);
    }

    @Nullable
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getPageTitle() {
        return this.pageTitle;
    }

    @Nullable
    /* JADX INFO: renamed from: component10, reason: from getter */
    public final String getChangeRequiredGuestCTAAccessibility() {
        return this.changeRequiredGuestCTAAccessibility;
    }

    @Nullable
    /* JADX INFO: renamed from: component11, reason: from getter */
    public final String getSelectedPartyTitle() {
        return this.selectedPartyTitle;
    }

    @Nullable
    /* JADX INFO: renamed from: component12, reason: from getter */
    public final String getSelectedPartyTitleAccessibility() {
        return this.selectedPartyTitleAccessibility;
    }

    @Nullable
    /* JADX INFO: renamed from: component13, reason: from getter */
    public final String getNonSelectedPartyTitle() {
        return this.nonSelectedPartyTitle;
    }

    @Nullable
    /* JADX INFO: renamed from: component14, reason: from getter */
    public final String getNonSelectedPartyTitleAccessibility() {
        return this.nonSelectedPartyTitleAccessibility;
    }

    @Nullable
    /* JADX INFO: renamed from: component15, reason: from getter */
    public final String getContinueCTA() {
        return this.continueCTA;
    }

    @Nullable
    /* JADX INFO: renamed from: component16, reason: from getter */
    public final String getContinueCTAAccessibility() {
        return this.continueCTAAccessibility;
    }

    @Nullable
    /* JADX INFO: renamed from: component17, reason: from getter */
    public final DasUnableToDisplayAsset getUnableToDisplayImg() {
        return this.unableToDisplayImg;
    }

    @Nullable
    /* JADX INFO: renamed from: component18, reason: from getter */
    public final String getUnableToDisplayMessage() {
        return this.unableToDisplayMessage;
    }

    @Nullable
    /* JADX INFO: renamed from: component19, reason: from getter */
    public final String getUnableToDisplayMessageAccessibility() {
        return this.unableToDisplayMessageAccessibility;
    }

    @Nullable
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getPageTitleAccessibility() {
        return this.pageTitleAccessibility;
    }

    @Nullable
    /* JADX INFO: renamed from: component20, reason: from getter */
    public final String getSelectGuestAccessibility() {
        return this.selectGuestAccessibility;
    }

    @Nullable
    /* JADX INFO: renamed from: component21, reason: from getter */
    public final String getDisabledSelectGuestAccessibility() {
        return this.disabledSelectGuestAccessibility;
    }

    @Nullable
    /* JADX INFO: renamed from: component22, reason: from getter */
    public final String getGuestAddedAccessibilityAnnouncement() {
        return this.guestAddedAccessibilityAnnouncement;
    }

    @Nullable
    /* JADX INFO: renamed from: component23, reason: from getter */
    public final String getGuestRemovedAccessibilityAnnouncement() {
        return this.guestRemovedAccessibilityAnnouncement;
    }

    @Nullable
    /* JADX INFO: renamed from: component24, reason: from getter */
    public final String getSelectAllAccessibility() {
        return this.selectAllAccessibility;
    }

    @Nullable
    /* JADX INFO: renamed from: component25, reason: from getter */
    public final String getInfoFooterAssetId() {
        return this.infoFooterAssetId;
    }

    @Nullable
    /* JADX INFO: renamed from: component26, reason: from getter */
    public final String getInfoFooterMessage() {
        return this.infoFooterMessage;
    }

    @Nullable
    /* JADX INFO: renamed from: component27, reason: from getter */
    public final String getDasWebLinkWDW() {
        return this.dasWebLinkWDW;
    }

    @Nullable
    /* JADX INFO: renamed from: component28, reason: from getter */
    public final String getInfoFooterMessageAccessibility() {
        return this.infoFooterMessageAccessibility;
    }

    @Nullable
    /* JADX INFO: renamed from: component29, reason: from getter */
    public final ErrorBanners getErrorBanners() {
        return this.errorBanners;
    }

    @Nullable
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getLoaderText() {
        return this.loaderText;
    }

    @Nullable
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getLoaderTextAccessibility() {
        return this.loaderTextAccessibility;
    }

    @Nullable
    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getSelectAllMessage() {
        return this.selectAllMessage;
    }

    @Nullable
    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getSelectAllMessageAccessibility() {
        return this.selectAllMessageAccessibility;
    }

    @Nullable
    /* JADX INFO: renamed from: component7, reason: from getter */
    public final String getRequiredGuestHeader() {
        return this.requiredGuestHeader;
    }

    @Nullable
    /* JADX INFO: renamed from: component8, reason: from getter */
    public final String getRequiredGuestHeaderAccessibility() {
        return this.requiredGuestHeaderAccessibility;
    }

    @Nullable
    /* JADX INFO: renamed from: component9, reason: from getter */
    public final String getChangeRequiredGuestCTA() {
        return this.changeRequiredGuestCTA;
    }

    @NotNull
    public final SelectGuest copy(@Nullable String pageTitle, @Nullable String pageTitleAccessibility, @Nullable String loaderText, @Nullable String loaderTextAccessibility, @Nullable String selectAllMessage, @Nullable String selectAllMessageAccessibility, @Nullable String requiredGuestHeader, @Nullable String requiredGuestHeaderAccessibility, @Nullable String changeRequiredGuestCTA, @Nullable String changeRequiredGuestCTAAccessibility, @Nullable String selectedPartyTitle, @Nullable String selectedPartyTitleAccessibility, @Nullable String nonSelectedPartyTitle, @Nullable String nonSelectedPartyTitleAccessibility, @Nullable String continueCTA, @Nullable String continueCTAAccessibility, @Nullable DasUnableToDisplayAsset unableToDisplayImg, @Nullable String unableToDisplayMessage, @Nullable String unableToDisplayMessageAccessibility, @Nullable String selectGuestAccessibility, @Nullable String disabledSelectGuestAccessibility, @Nullable String guestAddedAccessibilityAnnouncement, @Nullable String guestRemovedAccessibilityAnnouncement, @Nullable String selectAllAccessibility, @Nullable String infoFooterAssetId, @Nullable String infoFooterMessage, @Nullable String dasWebLinkWDW, @Nullable String infoFooterMessageAccessibility, @Nullable ErrorBanners errorBanners) {
        return new SelectGuest(pageTitle, pageTitleAccessibility, loaderText, loaderTextAccessibility, selectAllMessage, selectAllMessageAccessibility, requiredGuestHeader, requiredGuestHeaderAccessibility, changeRequiredGuestCTA, changeRequiredGuestCTAAccessibility, selectedPartyTitle, selectedPartyTitleAccessibility, nonSelectedPartyTitle, nonSelectedPartyTitleAccessibility, continueCTA, continueCTAAccessibility, unableToDisplayImg, unableToDisplayMessage, unableToDisplayMessageAccessibility, selectGuestAccessibility, disabledSelectGuestAccessibility, guestAddedAccessibilityAnnouncement, guestRemovedAccessibilityAnnouncement, selectAllAccessibility, infoFooterAssetId, infoFooterMessage, dasWebLinkWDW, infoFooterMessageAccessibility, errorBanners);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SelectGuest)) {
            return false;
        }
        SelectGuest selectGuest = (SelectGuest) other;
        return Intrinsics.areEqual(this.pageTitle, selectGuest.pageTitle) && Intrinsics.areEqual(this.pageTitleAccessibility, selectGuest.pageTitleAccessibility) && Intrinsics.areEqual(this.loaderText, selectGuest.loaderText) && Intrinsics.areEqual(this.loaderTextAccessibility, selectGuest.loaderTextAccessibility) && Intrinsics.areEqual(this.selectAllMessage, selectGuest.selectAllMessage) && Intrinsics.areEqual(this.selectAllMessageAccessibility, selectGuest.selectAllMessageAccessibility) && Intrinsics.areEqual(this.requiredGuestHeader, selectGuest.requiredGuestHeader) && Intrinsics.areEqual(this.requiredGuestHeaderAccessibility, selectGuest.requiredGuestHeaderAccessibility) && Intrinsics.areEqual(this.changeRequiredGuestCTA, selectGuest.changeRequiredGuestCTA) && Intrinsics.areEqual(this.changeRequiredGuestCTAAccessibility, selectGuest.changeRequiredGuestCTAAccessibility) && Intrinsics.areEqual(this.selectedPartyTitle, selectGuest.selectedPartyTitle) && Intrinsics.areEqual(this.selectedPartyTitleAccessibility, selectGuest.selectedPartyTitleAccessibility) && Intrinsics.areEqual(this.nonSelectedPartyTitle, selectGuest.nonSelectedPartyTitle) && Intrinsics.areEqual(this.nonSelectedPartyTitleAccessibility, selectGuest.nonSelectedPartyTitleAccessibility) && Intrinsics.areEqual(this.continueCTA, selectGuest.continueCTA) && Intrinsics.areEqual(this.continueCTAAccessibility, selectGuest.continueCTAAccessibility) && Intrinsics.areEqual(this.unableToDisplayImg, selectGuest.unableToDisplayImg) && Intrinsics.areEqual(this.unableToDisplayMessage, selectGuest.unableToDisplayMessage) && Intrinsics.areEqual(this.unableToDisplayMessageAccessibility, selectGuest.unableToDisplayMessageAccessibility) && Intrinsics.areEqual(this.selectGuestAccessibility, selectGuest.selectGuestAccessibility) && Intrinsics.areEqual(this.disabledSelectGuestAccessibility, selectGuest.disabledSelectGuestAccessibility) && Intrinsics.areEqual(this.guestAddedAccessibilityAnnouncement, selectGuest.guestAddedAccessibilityAnnouncement) && Intrinsics.areEqual(this.guestRemovedAccessibilityAnnouncement, selectGuest.guestRemovedAccessibilityAnnouncement) && Intrinsics.areEqual(this.selectAllAccessibility, selectGuest.selectAllAccessibility) && Intrinsics.areEqual(this.infoFooterAssetId, selectGuest.infoFooterAssetId) && Intrinsics.areEqual(this.infoFooterMessage, selectGuest.infoFooterMessage) && Intrinsics.areEqual(this.dasWebLinkWDW, selectGuest.dasWebLinkWDW) && Intrinsics.areEqual(this.infoFooterMessageAccessibility, selectGuest.infoFooterMessageAccessibility) && Intrinsics.areEqual(this.errorBanners, selectGuest.errorBanners);
    }

    @Nullable
    public final String getChangeRequiredGuestCTA() {
        return this.changeRequiredGuestCTA;
    }

    @Nullable
    public final String getChangeRequiredGuestCTAAccessibility() {
        return this.changeRequiredGuestCTAAccessibility;
    }

    @Nullable
    public final String getContinueCTA() {
        return this.continueCTA;
    }

    @Nullable
    public final String getContinueCTAAccessibility() {
        return this.continueCTAAccessibility;
    }

    @Nullable
    public final String getDasWebLinkWDW() {
        return this.dasWebLinkWDW;
    }

    @Nullable
    public final String getDisabledSelectGuestAccessibility() {
        return this.disabledSelectGuestAccessibility;
    }

    @Nullable
    public final ErrorBanners getErrorBanners() {
        return this.errorBanners;
    }

    @Nullable
    public final String getGuestAddedAccessibilityAnnouncement() {
        return this.guestAddedAccessibilityAnnouncement;
    }

    @Nullable
    public final String getGuestRemovedAccessibilityAnnouncement() {
        return this.guestRemovedAccessibilityAnnouncement;
    }

    @Nullable
    public final String getInfoFooterAssetId() {
        return this.infoFooterAssetId;
    }

    @Nullable
    public final String getInfoFooterMessage() {
        return this.infoFooterMessage;
    }

    @Nullable
    public final String getInfoFooterMessageAccessibility() {
        return this.infoFooterMessageAccessibility;
    }

    @Nullable
    public final String getLoaderText() {
        return this.loaderText;
    }

    @Nullable
    public final String getLoaderTextAccessibility() {
        return this.loaderTextAccessibility;
    }

    @Nullable
    public final String getNonSelectedPartyTitle() {
        return this.nonSelectedPartyTitle;
    }

    @Nullable
    public final String getNonSelectedPartyTitleAccessibility() {
        return this.nonSelectedPartyTitleAccessibility;
    }

    @Nullable
    public final String getPageTitle() {
        return this.pageTitle;
    }

    @Nullable
    public final String getPageTitleAccessibility() {
        return this.pageTitleAccessibility;
    }

    @Nullable
    public final String getRequiredGuestHeader() {
        return this.requiredGuestHeader;
    }

    @Nullable
    public final String getRequiredGuestHeaderAccessibility() {
        return this.requiredGuestHeaderAccessibility;
    }

    @Nullable
    public final String getSelectAllAccessibility() {
        return this.selectAllAccessibility;
    }

    @Nullable
    public final String getSelectAllMessage() {
        return this.selectAllMessage;
    }

    @Nullable
    public final String getSelectAllMessageAccessibility() {
        return this.selectAllMessageAccessibility;
    }

    @Nullable
    public final String getSelectGuestAccessibility() {
        return this.selectGuestAccessibility;
    }

    @Nullable
    public final String getSelectedPartyTitle() {
        return this.selectedPartyTitle;
    }

    @Nullable
    public final String getSelectedPartyTitleAccessibility() {
        return this.selectedPartyTitleAccessibility;
    }

    @Nullable
    public final DasUnableToDisplayAsset getUnableToDisplayImg() {
        return this.unableToDisplayImg;
    }

    @Nullable
    public final String getUnableToDisplayMessage() {
        return this.unableToDisplayMessage;
    }

    @Nullable
    public final String getUnableToDisplayMessageAccessibility() {
        return this.unableToDisplayMessageAccessibility;
    }

    public int hashCode() {
        String str = this.pageTitle;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.pageTitleAccessibility;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.loaderText;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.loaderTextAccessibility;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.selectAllMessage;
        int iHashCode5 = (iHashCode4 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.selectAllMessageAccessibility;
        int iHashCode6 = (iHashCode5 + (str6 == null ? 0 : str6.hashCode())) * 31;
        String str7 = this.requiredGuestHeader;
        int iHashCode7 = (iHashCode6 + (str7 == null ? 0 : str7.hashCode())) * 31;
        String str8 = this.requiredGuestHeaderAccessibility;
        int iHashCode8 = (iHashCode7 + (str8 == null ? 0 : str8.hashCode())) * 31;
        String str9 = this.changeRequiredGuestCTA;
        int iHashCode9 = (iHashCode8 + (str9 == null ? 0 : str9.hashCode())) * 31;
        String str10 = this.changeRequiredGuestCTAAccessibility;
        int iHashCode10 = (iHashCode9 + (str10 == null ? 0 : str10.hashCode())) * 31;
        String str11 = this.selectedPartyTitle;
        int iHashCode11 = (iHashCode10 + (str11 == null ? 0 : str11.hashCode())) * 31;
        String str12 = this.selectedPartyTitleAccessibility;
        int iHashCode12 = (iHashCode11 + (str12 == null ? 0 : str12.hashCode())) * 31;
        String str13 = this.nonSelectedPartyTitle;
        int iHashCode13 = (iHashCode12 + (str13 == null ? 0 : str13.hashCode())) * 31;
        String str14 = this.nonSelectedPartyTitleAccessibility;
        int iHashCode14 = (iHashCode13 + (str14 == null ? 0 : str14.hashCode())) * 31;
        String str15 = this.continueCTA;
        int iHashCode15 = (iHashCode14 + (str15 == null ? 0 : str15.hashCode())) * 31;
        String str16 = this.continueCTAAccessibility;
        int iHashCode16 = (iHashCode15 + (str16 == null ? 0 : str16.hashCode())) * 31;
        DasUnableToDisplayAsset dasUnableToDisplayAsset = this.unableToDisplayImg;
        int iHashCode17 = (iHashCode16 + (dasUnableToDisplayAsset == null ? 0 : dasUnableToDisplayAsset.hashCode())) * 31;
        String str17 = this.unableToDisplayMessage;
        int iHashCode18 = (iHashCode17 + (str17 == null ? 0 : str17.hashCode())) * 31;
        String str18 = this.unableToDisplayMessageAccessibility;
        int iHashCode19 = (iHashCode18 + (str18 == null ? 0 : str18.hashCode())) * 31;
        String str19 = this.selectGuestAccessibility;
        int iHashCode20 = (iHashCode19 + (str19 == null ? 0 : str19.hashCode())) * 31;
        String str20 = this.disabledSelectGuestAccessibility;
        int iHashCode21 = (iHashCode20 + (str20 == null ? 0 : str20.hashCode())) * 31;
        String str21 = this.guestAddedAccessibilityAnnouncement;
        int iHashCode22 = (iHashCode21 + (str21 == null ? 0 : str21.hashCode())) * 31;
        String str22 = this.guestRemovedAccessibilityAnnouncement;
        int iHashCode23 = (iHashCode22 + (str22 == null ? 0 : str22.hashCode())) * 31;
        String str23 = this.selectAllAccessibility;
        int iHashCode24 = (iHashCode23 + (str23 == null ? 0 : str23.hashCode())) * 31;
        String str24 = this.infoFooterAssetId;
        int iHashCode25 = (iHashCode24 + (str24 == null ? 0 : str24.hashCode())) * 31;
        String str25 = this.infoFooterMessage;
        int iHashCode26 = (iHashCode25 + (str25 == null ? 0 : str25.hashCode())) * 31;
        String str26 = this.dasWebLinkWDW;
        int iHashCode27 = (iHashCode26 + (str26 == null ? 0 : str26.hashCode())) * 31;
        String str27 = this.infoFooterMessageAccessibility;
        int iHashCode28 = (iHashCode27 + (str27 == null ? 0 : str27.hashCode())) * 31;
        ErrorBanners errorBanners = this.errorBanners;
        return iHashCode28 + (errorBanners != null ? errorBanners.hashCode() : 0);
    }

    @NotNull
    public MagicAccessDocumentValidation.ValidationResult isValid() {
        String str = this.continueCTA;
        return (str == null || str.length() == 0) ? new MagicAccessDocumentValidation.ValidationResult.Failed("continueCTA") : MagicAccessDocumentValidation.ValidationResult.Successful.INSTANCE;
    }

    @NotNull
    public String toString() {
        return "SelectGuest(pageTitle=" + this.pageTitle + ", pageTitleAccessibility=" + this.pageTitleAccessibility + ", loaderText=" + this.loaderText + ", loaderTextAccessibility=" + this.loaderTextAccessibility + ", selectAllMessage=" + this.selectAllMessage + ", selectAllMessageAccessibility=" + this.selectAllMessageAccessibility + ", requiredGuestHeader=" + this.requiredGuestHeader + ", requiredGuestHeaderAccessibility=" + this.requiredGuestHeaderAccessibility + ", changeRequiredGuestCTA=" + this.changeRequiredGuestCTA + ", changeRequiredGuestCTAAccessibility=" + this.changeRequiredGuestCTAAccessibility + ", selectedPartyTitle=" + this.selectedPartyTitle + ", selectedPartyTitleAccessibility=" + this.selectedPartyTitleAccessibility + ", nonSelectedPartyTitle=" + this.nonSelectedPartyTitle + ", nonSelectedPartyTitleAccessibility=" + this.nonSelectedPartyTitleAccessibility + ", continueCTA=" + this.continueCTA + ", continueCTAAccessibility=" + this.continueCTAAccessibility + ", unableToDisplayImg=" + this.unableToDisplayImg + ", unableToDisplayMessage=" + this.unableToDisplayMessage + ", unableToDisplayMessageAccessibility=" + this.unableToDisplayMessageAccessibility + ", selectGuestAccessibility=" + this.selectGuestAccessibility + ", disabledSelectGuestAccessibility=" + this.disabledSelectGuestAccessibility + ", guestAddedAccessibilityAnnouncement=" + this.guestAddedAccessibilityAnnouncement + ", guestRemovedAccessibilityAnnouncement=" + this.guestRemovedAccessibilityAnnouncement + ", selectAllAccessibility=" + this.selectAllAccessibility + ", infoFooterAssetId=" + this.infoFooterAssetId + ", infoFooterMessage=" + this.infoFooterMessage + ", dasWebLinkWDW=" + this.dasWebLinkWDW + ", infoFooterMessageAccessibility=" + this.infoFooterMessageAccessibility + ", errorBanners=" + this.errorBanners + ")";
    }

    public /* synthetic */ SelectGuest(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10, String str11, String str12, String str13, String str14, String str15, String str16, DasUnableToDisplayAsset dasUnableToDisplayAsset, String str17, String str18, String str19, String str20, String str21, String str22, String str23, String str24, String str25, String str26, String str27, ErrorBanners errorBanners, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, str3, str4, str5, str6, str7, str8, str9, str10, str11, str12, str13, str14, str15, str16, dasUnableToDisplayAsset, str17, str18, str19, (i & 1048576) != 0 ? null : str20, str21, str22, str23, str24, str25, str26, str27, errorBanners);
    }
}
