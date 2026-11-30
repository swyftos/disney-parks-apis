package com.disney.wdpro.itinerary_cache.couchbase;

import com.disney.wdpro.itinerary_cache.analytics.ItineraryCacheAnalyticsUtils;
import com.google.android.gms.vision.barcode.Barcode;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes4.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0016\n\u0002\u0010$\n\u0002\bA\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001Bï\u0002\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\n\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\n\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\n\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0018\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0019\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u001a\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u001b\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u001c\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u001d\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u001e\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u001f\u001a\u0004\u0018\u00010\u0003\u0012\u0016\b\u0002\u0010 \u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0003\u0018\u00010!¢\u0006\u0004\b\"\u0010#J\u000b\u0010D\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010E\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010F\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010G\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010H\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010I\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010J\u001a\u0004\u0018\u00010\nHÆ\u0003J\u000b\u0010K\u001a\u0004\u0018\u00010\nHÆ\u0003J\u000b\u0010L\u001a\u0004\u0018\u00010\nHÆ\u0003J\u000b\u0010M\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010N\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010O\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010P\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010Q\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010R\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010S\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010T\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010U\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010V\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010W\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010X\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010Y\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010Z\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010[\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\\\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010]\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010^\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010_\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0017\u0010`\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0003\u0018\u00010!HÆ\u0003Jñ\u0002\u0010a\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\n2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\n2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\n2\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0018\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0019\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u001a\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u001b\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u001c\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u001d\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u001e\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u001f\u001a\u0004\u0018\u00010\u00032\u0016\b\u0002\u0010 \u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0003\u0018\u00010!HÆ\u0001J\u0013\u0010b\u001a\u00020c2\b\u0010d\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010e\u001a\u00020fHÖ\u0001J\t\u0010g\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b$\u0010%R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b&\u0010%R\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b'\u0010%R\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b(\u0010%R\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b)\u0010%R\u0013\u0010\b\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b*\u0010%R\u0013\u0010\t\u001a\u0004\u0018\u00010\n¢\u0006\b\n\u0000\u001a\u0004\b+\u0010,R\u0013\u0010\u000b\u001a\u0004\u0018\u00010\n¢\u0006\b\n\u0000\u001a\u0004\b-\u0010,R\u0013\u0010\f\u001a\u0004\u0018\u00010\n¢\u0006\b\n\u0000\u001a\u0004\b.\u0010,R\u0013\u0010\r\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b/\u0010%R\u0013\u0010\u000e\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b0\u0010%R\u0013\u0010\u000f\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b1\u0010%R\u0013\u0010\u0010\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b2\u0010%R\u0013\u0010\u0011\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b3\u0010%R\u0013\u0010\u0012\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b4\u0010%R\u0013\u0010\u0013\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b5\u0010%R\u0013\u0010\u0014\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b6\u0010%R\u0013\u0010\u0015\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b7\u0010%R\u0013\u0010\u0016\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b8\u0010%R\u0013\u0010\u0017\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b9\u0010%R\u0013\u0010\u0018\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b:\u0010%R\u0013\u0010\u0019\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b;\u0010%R\u0013\u0010\u001a\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b<\u0010%R\u0013\u0010\u001b\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b=\u0010%R\u0013\u0010\u001c\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b>\u0010%R\u0013\u0010\u001d\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b?\u0010%R\u0013\u0010\u001e\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b@\u0010%R\u0013\u0010\u001f\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\bA\u0010%R\u001f\u0010 \u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0003\u0018\u00010!¢\u0006\b\n\u0000\u001a\u0004\bB\u0010C¨\u0006h"}, d2 = {"Lcom/disney/wdpro/itinerary_cache/couchbase/ExpeditedAccessDetails;", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "header", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "headerIcon", "bottomCTAIcon", "bottomCTATitle", "bottomCTAAccessibility", "bottomCTAAnalytics", "firstDescription", "Lcom/disney/wdpro/itinerary_cache/couchbase/ExpeditedAccessDescription;", "secondDescription", "partyTitle", "cancelCTATitle", "cancelCTAIcon", "cancelCTADeeplink", "cancelCTAAccessibility", "cancelCTAAnalytics", "modifyCTATitle", "modifyCTAIcon", "modifyCTADeeplink", "modifyCTAGatewayDeeplink", "modifyCTAAccessibility", "modifyCTAAnalytics", "modifyPlanMinAppVersion", "redeemCTATitle", "redeemCTADeeplink", "redeemCTAAccessibility", "redeemCTAAnalytics", "ticketIcon", "passIcon", "specialEventIcon", "lightningLaneBottomCTADeeplink", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/disney/wdpro/itinerary_cache/couchbase/ExpeditedAccessDescription;Lcom/disney/wdpro/itinerary_cache/couchbase/ExpeditedAccessDescription;Lcom/disney/wdpro/itinerary_cache/couchbase/ExpeditedAccessDescription;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/Map;)V", "getHeader", "()Ljava/lang/String;", "getHeaderIcon", "getBottomCTAIcon", "getBottomCTATitle", "getBottomCTAAccessibility", "getBottomCTAAnalytics", "getFirstDescription", "()Lcom/disney/wdpro/itinerary_cache/couchbase/ExpeditedAccessDescription;", "getSecondDescription", "getPartyTitle", "getCancelCTATitle", "getCancelCTAIcon", "getCancelCTADeeplink", "getCancelCTAAccessibility", "getCancelCTAAnalytics", "getModifyCTATitle", "getModifyCTAIcon", "getModifyCTADeeplink", "getModifyCTAGatewayDeeplink", "getModifyCTAAccessibility", "getModifyCTAAnalytics", "getModifyPlanMinAppVersion", "getRedeemCTATitle", "getRedeemCTADeeplink", "getRedeemCTAAccessibility", "getRedeemCTAAnalytics", "getTicketIcon", "getPassIcon", "getSpecialEventIcon", "getLightningLaneBottomCTADeeplink", "()Ljava/util/Map;", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "component13", "component14", "component15", "component16", "component17", "component18", "component19", "component20", "component21", "component22", "component23", "component24", "component25", "component26", "component27", "component28", "component29", "copy", "equals", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "other", "hashCode", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "toString", "itinerary-cache_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class ExpeditedAccessDetails {

    @Nullable
    private final String bottomCTAAccessibility;

    @Nullable
    private final String bottomCTAAnalytics;

    @Nullable
    private final String bottomCTAIcon;

    @Nullable
    private final String bottomCTATitle;

    @Nullable
    private final String cancelCTAAccessibility;

    @Nullable
    private final String cancelCTAAnalytics;

    @Nullable
    private final String cancelCTADeeplink;

    @Nullable
    private final String cancelCTAIcon;

    @Nullable
    private final String cancelCTATitle;

    @Nullable
    private final ExpeditedAccessDescription firstDescription;

    @Nullable
    private final String header;

    @Nullable
    private final String headerIcon;

    @Nullable
    private final Map<String, String> lightningLaneBottomCTADeeplink;

    @Nullable
    private final String modifyCTAAccessibility;

    @Nullable
    private final String modifyCTAAnalytics;

    @Nullable
    private final String modifyCTADeeplink;

    @Nullable
    private final String modifyCTAGatewayDeeplink;

    @Nullable
    private final String modifyCTAIcon;

    @Nullable
    private final String modifyCTATitle;

    @Nullable
    private final String modifyPlanMinAppVersion;

    @Nullable
    private final ExpeditedAccessDescription partyTitle;

    @Nullable
    private final String passIcon;

    @Nullable
    private final String redeemCTAAccessibility;

    @Nullable
    private final String redeemCTAAnalytics;

    @Nullable
    private final String redeemCTADeeplink;

    @Nullable
    private final String redeemCTATitle;

    @Nullable
    private final ExpeditedAccessDescription secondDescription;

    @Nullable
    private final String specialEventIcon;

    @Nullable
    private final String ticketIcon;

    public ExpeditedAccessDetails() {
        this(null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, 536870911, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ ExpeditedAccessDetails copy$default(ExpeditedAccessDetails expeditedAccessDetails, String str, String str2, String str3, String str4, String str5, String str6, ExpeditedAccessDescription expeditedAccessDescription, ExpeditedAccessDescription expeditedAccessDescription2, ExpeditedAccessDescription expeditedAccessDescription3, String str7, String str8, String str9, String str10, String str11, String str12, String str13, String str14, String str15, String str16, String str17, String str18, String str19, String str20, String str21, String str22, String str23, String str24, String str25, Map map, int i, Object obj) {
        Map map2;
        String str26;
        String str27 = (i & 1) != 0 ? expeditedAccessDetails.header : str;
        String str28 = (i & 2) != 0 ? expeditedAccessDetails.headerIcon : str2;
        String str29 = (i & 4) != 0 ? expeditedAccessDetails.bottomCTAIcon : str3;
        String str30 = (i & 8) != 0 ? expeditedAccessDetails.bottomCTATitle : str4;
        String str31 = (i & 16) != 0 ? expeditedAccessDetails.bottomCTAAccessibility : str5;
        String str32 = (i & 32) != 0 ? expeditedAccessDetails.bottomCTAAnalytics : str6;
        ExpeditedAccessDescription expeditedAccessDescription4 = (i & 64) != 0 ? expeditedAccessDetails.firstDescription : expeditedAccessDescription;
        ExpeditedAccessDescription expeditedAccessDescription5 = (i & Barcode.ITF) != 0 ? expeditedAccessDetails.secondDescription : expeditedAccessDescription2;
        ExpeditedAccessDescription expeditedAccessDescription6 = (i & Barcode.QR_CODE) != 0 ? expeditedAccessDetails.partyTitle : expeditedAccessDescription3;
        String str33 = (i & Barcode.UPC_A) != 0 ? expeditedAccessDetails.cancelCTATitle : str7;
        String str34 = (i & Barcode.UPC_E) != 0 ? expeditedAccessDetails.cancelCTAIcon : str8;
        String str35 = (i & Barcode.PDF417) != 0 ? expeditedAccessDetails.cancelCTADeeplink : str9;
        String str36 = (i & Barcode.AZTEC) != 0 ? expeditedAccessDetails.cancelCTAAccessibility : str10;
        String str37 = (i & 8192) != 0 ? expeditedAccessDetails.cancelCTAAnalytics : str11;
        String str38 = str27;
        String str39 = (i & 16384) != 0 ? expeditedAccessDetails.modifyCTATitle : str12;
        String str40 = (i & 32768) != 0 ? expeditedAccessDetails.modifyCTAIcon : str13;
        String str41 = (i & 65536) != 0 ? expeditedAccessDetails.modifyCTADeeplink : str14;
        String str42 = (i & 131072) != 0 ? expeditedAccessDetails.modifyCTAGatewayDeeplink : str15;
        String str43 = (i & 262144) != 0 ? expeditedAccessDetails.modifyCTAAccessibility : str16;
        String str44 = (i & 524288) != 0 ? expeditedAccessDetails.modifyCTAAnalytics : str17;
        String str45 = (i & 1048576) != 0 ? expeditedAccessDetails.modifyPlanMinAppVersion : str18;
        String str46 = (i & 2097152) != 0 ? expeditedAccessDetails.redeemCTATitle : str19;
        String str47 = (i & 4194304) != 0 ? expeditedAccessDetails.redeemCTADeeplink : str20;
        String str48 = (i & 8388608) != 0 ? expeditedAccessDetails.redeemCTAAccessibility : str21;
        String str49 = (i & 16777216) != 0 ? expeditedAccessDetails.redeemCTAAnalytics : str22;
        String str50 = (i & 33554432) != 0 ? expeditedAccessDetails.ticketIcon : str23;
        String str51 = (i & 67108864) != 0 ? expeditedAccessDetails.passIcon : str24;
        String str52 = (i & 134217728) != 0 ? expeditedAccessDetails.specialEventIcon : str25;
        if ((i & 268435456) != 0) {
            str26 = str52;
            map2 = expeditedAccessDetails.lightningLaneBottomCTADeeplink;
        } else {
            map2 = map;
            str26 = str52;
        }
        return expeditedAccessDetails.copy(str38, str28, str29, str30, str31, str32, expeditedAccessDescription4, expeditedAccessDescription5, expeditedAccessDescription6, str33, str34, str35, str36, str37, str39, str40, str41, str42, str43, str44, str45, str46, str47, str48, str49, str50, str51, str26, map2);
    }

    @Nullable
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getHeader() {
        return this.header;
    }

    @Nullable
    /* JADX INFO: renamed from: component10, reason: from getter */
    public final String getCancelCTATitle() {
        return this.cancelCTATitle;
    }

    @Nullable
    /* JADX INFO: renamed from: component11, reason: from getter */
    public final String getCancelCTAIcon() {
        return this.cancelCTAIcon;
    }

    @Nullable
    /* JADX INFO: renamed from: component12, reason: from getter */
    public final String getCancelCTADeeplink() {
        return this.cancelCTADeeplink;
    }

    @Nullable
    /* JADX INFO: renamed from: component13, reason: from getter */
    public final String getCancelCTAAccessibility() {
        return this.cancelCTAAccessibility;
    }

    @Nullable
    /* JADX INFO: renamed from: component14, reason: from getter */
    public final String getCancelCTAAnalytics() {
        return this.cancelCTAAnalytics;
    }

    @Nullable
    /* JADX INFO: renamed from: component15, reason: from getter */
    public final String getModifyCTATitle() {
        return this.modifyCTATitle;
    }

    @Nullable
    /* JADX INFO: renamed from: component16, reason: from getter */
    public final String getModifyCTAIcon() {
        return this.modifyCTAIcon;
    }

    @Nullable
    /* JADX INFO: renamed from: component17, reason: from getter */
    public final String getModifyCTADeeplink() {
        return this.modifyCTADeeplink;
    }

    @Nullable
    /* JADX INFO: renamed from: component18, reason: from getter */
    public final String getModifyCTAGatewayDeeplink() {
        return this.modifyCTAGatewayDeeplink;
    }

    @Nullable
    /* JADX INFO: renamed from: component19, reason: from getter */
    public final String getModifyCTAAccessibility() {
        return this.modifyCTAAccessibility;
    }

    @Nullable
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getHeaderIcon() {
        return this.headerIcon;
    }

    @Nullable
    /* JADX INFO: renamed from: component20, reason: from getter */
    public final String getModifyCTAAnalytics() {
        return this.modifyCTAAnalytics;
    }

    @Nullable
    /* JADX INFO: renamed from: component21, reason: from getter */
    public final String getModifyPlanMinAppVersion() {
        return this.modifyPlanMinAppVersion;
    }

    @Nullable
    /* JADX INFO: renamed from: component22, reason: from getter */
    public final String getRedeemCTATitle() {
        return this.redeemCTATitle;
    }

    @Nullable
    /* JADX INFO: renamed from: component23, reason: from getter */
    public final String getRedeemCTADeeplink() {
        return this.redeemCTADeeplink;
    }

    @Nullable
    /* JADX INFO: renamed from: component24, reason: from getter */
    public final String getRedeemCTAAccessibility() {
        return this.redeemCTAAccessibility;
    }

    @Nullable
    /* JADX INFO: renamed from: component25, reason: from getter */
    public final String getRedeemCTAAnalytics() {
        return this.redeemCTAAnalytics;
    }

    @Nullable
    /* JADX INFO: renamed from: component26, reason: from getter */
    public final String getTicketIcon() {
        return this.ticketIcon;
    }

    @Nullable
    /* JADX INFO: renamed from: component27, reason: from getter */
    public final String getPassIcon() {
        return this.passIcon;
    }

    @Nullable
    /* JADX INFO: renamed from: component28, reason: from getter */
    public final String getSpecialEventIcon() {
        return this.specialEventIcon;
    }

    @Nullable
    public final Map<String, String> component29() {
        return this.lightningLaneBottomCTADeeplink;
    }

    @Nullable
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getBottomCTAIcon() {
        return this.bottomCTAIcon;
    }

    @Nullable
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getBottomCTATitle() {
        return this.bottomCTATitle;
    }

    @Nullable
    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getBottomCTAAccessibility() {
        return this.bottomCTAAccessibility;
    }

    @Nullable
    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getBottomCTAAnalytics() {
        return this.bottomCTAAnalytics;
    }

    @Nullable
    /* JADX INFO: renamed from: component7, reason: from getter */
    public final ExpeditedAccessDescription getFirstDescription() {
        return this.firstDescription;
    }

    @Nullable
    /* JADX INFO: renamed from: component8, reason: from getter */
    public final ExpeditedAccessDescription getSecondDescription() {
        return this.secondDescription;
    }

    @Nullable
    /* JADX INFO: renamed from: component9, reason: from getter */
    public final ExpeditedAccessDescription getPartyTitle() {
        return this.partyTitle;
    }

    @NotNull
    public final ExpeditedAccessDetails copy(@Nullable String header, @Nullable String headerIcon, @Nullable String bottomCTAIcon, @Nullable String bottomCTATitle, @Nullable String bottomCTAAccessibility, @Nullable String bottomCTAAnalytics, @Nullable ExpeditedAccessDescription firstDescription, @Nullable ExpeditedAccessDescription secondDescription, @Nullable ExpeditedAccessDescription partyTitle, @Nullable String cancelCTATitle, @Nullable String cancelCTAIcon, @Nullable String cancelCTADeeplink, @Nullable String cancelCTAAccessibility, @Nullable String cancelCTAAnalytics, @Nullable String modifyCTATitle, @Nullable String modifyCTAIcon, @Nullable String modifyCTADeeplink, @Nullable String modifyCTAGatewayDeeplink, @Nullable String modifyCTAAccessibility, @Nullable String modifyCTAAnalytics, @Nullable String modifyPlanMinAppVersion, @Nullable String redeemCTATitle, @Nullable String redeemCTADeeplink, @Nullable String redeemCTAAccessibility, @Nullable String redeemCTAAnalytics, @Nullable String ticketIcon, @Nullable String passIcon, @Nullable String specialEventIcon, @Nullable Map<String, String> lightningLaneBottomCTADeeplink) {
        return new ExpeditedAccessDetails(header, headerIcon, bottomCTAIcon, bottomCTATitle, bottomCTAAccessibility, bottomCTAAnalytics, firstDescription, secondDescription, partyTitle, cancelCTATitle, cancelCTAIcon, cancelCTADeeplink, cancelCTAAccessibility, cancelCTAAnalytics, modifyCTATitle, modifyCTAIcon, modifyCTADeeplink, modifyCTAGatewayDeeplink, modifyCTAAccessibility, modifyCTAAnalytics, modifyPlanMinAppVersion, redeemCTATitle, redeemCTADeeplink, redeemCTAAccessibility, redeemCTAAnalytics, ticketIcon, passIcon, specialEventIcon, lightningLaneBottomCTADeeplink);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ExpeditedAccessDetails)) {
            return false;
        }
        ExpeditedAccessDetails expeditedAccessDetails = (ExpeditedAccessDetails) other;
        return Intrinsics.areEqual(this.header, expeditedAccessDetails.header) && Intrinsics.areEqual(this.headerIcon, expeditedAccessDetails.headerIcon) && Intrinsics.areEqual(this.bottomCTAIcon, expeditedAccessDetails.bottomCTAIcon) && Intrinsics.areEqual(this.bottomCTATitle, expeditedAccessDetails.bottomCTATitle) && Intrinsics.areEqual(this.bottomCTAAccessibility, expeditedAccessDetails.bottomCTAAccessibility) && Intrinsics.areEqual(this.bottomCTAAnalytics, expeditedAccessDetails.bottomCTAAnalytics) && Intrinsics.areEqual(this.firstDescription, expeditedAccessDetails.firstDescription) && Intrinsics.areEqual(this.secondDescription, expeditedAccessDetails.secondDescription) && Intrinsics.areEqual(this.partyTitle, expeditedAccessDetails.partyTitle) && Intrinsics.areEqual(this.cancelCTATitle, expeditedAccessDetails.cancelCTATitle) && Intrinsics.areEqual(this.cancelCTAIcon, expeditedAccessDetails.cancelCTAIcon) && Intrinsics.areEqual(this.cancelCTADeeplink, expeditedAccessDetails.cancelCTADeeplink) && Intrinsics.areEqual(this.cancelCTAAccessibility, expeditedAccessDetails.cancelCTAAccessibility) && Intrinsics.areEqual(this.cancelCTAAnalytics, expeditedAccessDetails.cancelCTAAnalytics) && Intrinsics.areEqual(this.modifyCTATitle, expeditedAccessDetails.modifyCTATitle) && Intrinsics.areEqual(this.modifyCTAIcon, expeditedAccessDetails.modifyCTAIcon) && Intrinsics.areEqual(this.modifyCTADeeplink, expeditedAccessDetails.modifyCTADeeplink) && Intrinsics.areEqual(this.modifyCTAGatewayDeeplink, expeditedAccessDetails.modifyCTAGatewayDeeplink) && Intrinsics.areEqual(this.modifyCTAAccessibility, expeditedAccessDetails.modifyCTAAccessibility) && Intrinsics.areEqual(this.modifyCTAAnalytics, expeditedAccessDetails.modifyCTAAnalytics) && Intrinsics.areEqual(this.modifyPlanMinAppVersion, expeditedAccessDetails.modifyPlanMinAppVersion) && Intrinsics.areEqual(this.redeemCTATitle, expeditedAccessDetails.redeemCTATitle) && Intrinsics.areEqual(this.redeemCTADeeplink, expeditedAccessDetails.redeemCTADeeplink) && Intrinsics.areEqual(this.redeemCTAAccessibility, expeditedAccessDetails.redeemCTAAccessibility) && Intrinsics.areEqual(this.redeemCTAAnalytics, expeditedAccessDetails.redeemCTAAnalytics) && Intrinsics.areEqual(this.ticketIcon, expeditedAccessDetails.ticketIcon) && Intrinsics.areEqual(this.passIcon, expeditedAccessDetails.passIcon) && Intrinsics.areEqual(this.specialEventIcon, expeditedAccessDetails.specialEventIcon) && Intrinsics.areEqual(this.lightningLaneBottomCTADeeplink, expeditedAccessDetails.lightningLaneBottomCTADeeplink);
    }

    @Nullable
    public final String getBottomCTAAccessibility() {
        return this.bottomCTAAccessibility;
    }

    @Nullable
    public final String getBottomCTAAnalytics() {
        return this.bottomCTAAnalytics;
    }

    @Nullable
    public final String getBottomCTAIcon() {
        return this.bottomCTAIcon;
    }

    @Nullable
    public final String getBottomCTATitle() {
        return this.bottomCTATitle;
    }

    @Nullable
    public final String getCancelCTAAccessibility() {
        return this.cancelCTAAccessibility;
    }

    @Nullable
    public final String getCancelCTAAnalytics() {
        return this.cancelCTAAnalytics;
    }

    @Nullable
    public final String getCancelCTADeeplink() {
        return this.cancelCTADeeplink;
    }

    @Nullable
    public final String getCancelCTAIcon() {
        return this.cancelCTAIcon;
    }

    @Nullable
    public final String getCancelCTATitle() {
        return this.cancelCTATitle;
    }

    @Nullable
    public final ExpeditedAccessDescription getFirstDescription() {
        return this.firstDescription;
    }

    @Nullable
    public final String getHeader() {
        return this.header;
    }

    @Nullable
    public final String getHeaderIcon() {
        return this.headerIcon;
    }

    @Nullable
    public final Map<String, String> getLightningLaneBottomCTADeeplink() {
        return this.lightningLaneBottomCTADeeplink;
    }

    @Nullable
    public final String getModifyCTAAccessibility() {
        return this.modifyCTAAccessibility;
    }

    @Nullable
    public final String getModifyCTAAnalytics() {
        return this.modifyCTAAnalytics;
    }

    @Nullable
    public final String getModifyCTADeeplink() {
        return this.modifyCTADeeplink;
    }

    @Nullable
    public final String getModifyCTAGatewayDeeplink() {
        return this.modifyCTAGatewayDeeplink;
    }

    @Nullable
    public final String getModifyCTAIcon() {
        return this.modifyCTAIcon;
    }

    @Nullable
    public final String getModifyCTATitle() {
        return this.modifyCTATitle;
    }

    @Nullable
    public final String getModifyPlanMinAppVersion() {
        return this.modifyPlanMinAppVersion;
    }

    @Nullable
    public final ExpeditedAccessDescription getPartyTitle() {
        return this.partyTitle;
    }

    @Nullable
    public final String getPassIcon() {
        return this.passIcon;
    }

    @Nullable
    public final String getRedeemCTAAccessibility() {
        return this.redeemCTAAccessibility;
    }

    @Nullable
    public final String getRedeemCTAAnalytics() {
        return this.redeemCTAAnalytics;
    }

    @Nullable
    public final String getRedeemCTADeeplink() {
        return this.redeemCTADeeplink;
    }

    @Nullable
    public final String getRedeemCTATitle() {
        return this.redeemCTATitle;
    }

    @Nullable
    public final ExpeditedAccessDescription getSecondDescription() {
        return this.secondDescription;
    }

    @Nullable
    public final String getSpecialEventIcon() {
        return this.specialEventIcon;
    }

    @Nullable
    public final String getTicketIcon() {
        return this.ticketIcon;
    }

    public int hashCode() {
        String str = this.header;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.headerIcon;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.bottomCTAIcon;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.bottomCTATitle;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.bottomCTAAccessibility;
        int iHashCode5 = (iHashCode4 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.bottomCTAAnalytics;
        int iHashCode6 = (iHashCode5 + (str6 == null ? 0 : str6.hashCode())) * 31;
        ExpeditedAccessDescription expeditedAccessDescription = this.firstDescription;
        int iHashCode7 = (iHashCode6 + (expeditedAccessDescription == null ? 0 : expeditedAccessDescription.hashCode())) * 31;
        ExpeditedAccessDescription expeditedAccessDescription2 = this.secondDescription;
        int iHashCode8 = (iHashCode7 + (expeditedAccessDescription2 == null ? 0 : expeditedAccessDescription2.hashCode())) * 31;
        ExpeditedAccessDescription expeditedAccessDescription3 = this.partyTitle;
        int iHashCode9 = (iHashCode8 + (expeditedAccessDescription3 == null ? 0 : expeditedAccessDescription3.hashCode())) * 31;
        String str7 = this.cancelCTATitle;
        int iHashCode10 = (iHashCode9 + (str7 == null ? 0 : str7.hashCode())) * 31;
        String str8 = this.cancelCTAIcon;
        int iHashCode11 = (iHashCode10 + (str8 == null ? 0 : str8.hashCode())) * 31;
        String str9 = this.cancelCTADeeplink;
        int iHashCode12 = (iHashCode11 + (str9 == null ? 0 : str9.hashCode())) * 31;
        String str10 = this.cancelCTAAccessibility;
        int iHashCode13 = (iHashCode12 + (str10 == null ? 0 : str10.hashCode())) * 31;
        String str11 = this.cancelCTAAnalytics;
        int iHashCode14 = (iHashCode13 + (str11 == null ? 0 : str11.hashCode())) * 31;
        String str12 = this.modifyCTATitle;
        int iHashCode15 = (iHashCode14 + (str12 == null ? 0 : str12.hashCode())) * 31;
        String str13 = this.modifyCTAIcon;
        int iHashCode16 = (iHashCode15 + (str13 == null ? 0 : str13.hashCode())) * 31;
        String str14 = this.modifyCTADeeplink;
        int iHashCode17 = (iHashCode16 + (str14 == null ? 0 : str14.hashCode())) * 31;
        String str15 = this.modifyCTAGatewayDeeplink;
        int iHashCode18 = (iHashCode17 + (str15 == null ? 0 : str15.hashCode())) * 31;
        String str16 = this.modifyCTAAccessibility;
        int iHashCode19 = (iHashCode18 + (str16 == null ? 0 : str16.hashCode())) * 31;
        String str17 = this.modifyCTAAnalytics;
        int iHashCode20 = (iHashCode19 + (str17 == null ? 0 : str17.hashCode())) * 31;
        String str18 = this.modifyPlanMinAppVersion;
        int iHashCode21 = (iHashCode20 + (str18 == null ? 0 : str18.hashCode())) * 31;
        String str19 = this.redeemCTATitle;
        int iHashCode22 = (iHashCode21 + (str19 == null ? 0 : str19.hashCode())) * 31;
        String str20 = this.redeemCTADeeplink;
        int iHashCode23 = (iHashCode22 + (str20 == null ? 0 : str20.hashCode())) * 31;
        String str21 = this.redeemCTAAccessibility;
        int iHashCode24 = (iHashCode23 + (str21 == null ? 0 : str21.hashCode())) * 31;
        String str22 = this.redeemCTAAnalytics;
        int iHashCode25 = (iHashCode24 + (str22 == null ? 0 : str22.hashCode())) * 31;
        String str23 = this.ticketIcon;
        int iHashCode26 = (iHashCode25 + (str23 == null ? 0 : str23.hashCode())) * 31;
        String str24 = this.passIcon;
        int iHashCode27 = (iHashCode26 + (str24 == null ? 0 : str24.hashCode())) * 31;
        String str25 = this.specialEventIcon;
        int iHashCode28 = (iHashCode27 + (str25 == null ? 0 : str25.hashCode())) * 31;
        Map<String, String> map = this.lightningLaneBottomCTADeeplink;
        return iHashCode28 + (map != null ? map.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "ExpeditedAccessDetails(header=" + this.header + ", headerIcon=" + this.headerIcon + ", bottomCTAIcon=" + this.bottomCTAIcon + ", bottomCTATitle=" + this.bottomCTATitle + ", bottomCTAAccessibility=" + this.bottomCTAAccessibility + ", bottomCTAAnalytics=" + this.bottomCTAAnalytics + ", firstDescription=" + this.firstDescription + ", secondDescription=" + this.secondDescription + ", partyTitle=" + this.partyTitle + ", cancelCTATitle=" + this.cancelCTATitle + ", cancelCTAIcon=" + this.cancelCTAIcon + ", cancelCTADeeplink=" + this.cancelCTADeeplink + ", cancelCTAAccessibility=" + this.cancelCTAAccessibility + ", cancelCTAAnalytics=" + this.cancelCTAAnalytics + ", modifyCTATitle=" + this.modifyCTATitle + ", modifyCTAIcon=" + this.modifyCTAIcon + ", modifyCTADeeplink=" + this.modifyCTADeeplink + ", modifyCTAGatewayDeeplink=" + this.modifyCTAGatewayDeeplink + ", modifyCTAAccessibility=" + this.modifyCTAAccessibility + ", modifyCTAAnalytics=" + this.modifyCTAAnalytics + ", modifyPlanMinAppVersion=" + this.modifyPlanMinAppVersion + ", redeemCTATitle=" + this.redeemCTATitle + ", redeemCTADeeplink=" + this.redeemCTADeeplink + ", redeemCTAAccessibility=" + this.redeemCTAAccessibility + ", redeemCTAAnalytics=" + this.redeemCTAAnalytics + ", ticketIcon=" + this.ticketIcon + ", passIcon=" + this.passIcon + ", specialEventIcon=" + this.specialEventIcon + ", lightningLaneBottomCTADeeplink=" + this.lightningLaneBottomCTADeeplink + ")";
    }

    public ExpeditedAccessDetails(@Nullable String str, @Nullable String str2, @Nullable String str3, @Nullable String str4, @Nullable String str5, @Nullable String str6, @Nullable ExpeditedAccessDescription expeditedAccessDescription, @Nullable ExpeditedAccessDescription expeditedAccessDescription2, @Nullable ExpeditedAccessDescription expeditedAccessDescription3, @Nullable String str7, @Nullable String str8, @Nullable String str9, @Nullable String str10, @Nullable String str11, @Nullable String str12, @Nullable String str13, @Nullable String str14, @Nullable String str15, @Nullable String str16, @Nullable String str17, @Nullable String str18, @Nullable String str19, @Nullable String str20, @Nullable String str21, @Nullable String str22, @Nullable String str23, @Nullable String str24, @Nullable String str25, @Nullable Map<String, String> map) {
        this.header = str;
        this.headerIcon = str2;
        this.bottomCTAIcon = str3;
        this.bottomCTATitle = str4;
        this.bottomCTAAccessibility = str5;
        this.bottomCTAAnalytics = str6;
        this.firstDescription = expeditedAccessDescription;
        this.secondDescription = expeditedAccessDescription2;
        this.partyTitle = expeditedAccessDescription3;
        this.cancelCTATitle = str7;
        this.cancelCTAIcon = str8;
        this.cancelCTADeeplink = str9;
        this.cancelCTAAccessibility = str10;
        this.cancelCTAAnalytics = str11;
        this.modifyCTATitle = str12;
        this.modifyCTAIcon = str13;
        this.modifyCTADeeplink = str14;
        this.modifyCTAGatewayDeeplink = str15;
        this.modifyCTAAccessibility = str16;
        this.modifyCTAAnalytics = str17;
        this.modifyPlanMinAppVersion = str18;
        this.redeemCTATitle = str19;
        this.redeemCTADeeplink = str20;
        this.redeemCTAAccessibility = str21;
        this.redeemCTAAnalytics = str22;
        this.ticketIcon = str23;
        this.passIcon = str24;
        this.specialEventIcon = str25;
        this.lightningLaneBottomCTADeeplink = map;
    }

    public /* synthetic */ ExpeditedAccessDetails(String str, String str2, String str3, String str4, String str5, String str6, ExpeditedAccessDescription expeditedAccessDescription, ExpeditedAccessDescription expeditedAccessDescription2, ExpeditedAccessDescription expeditedAccessDescription3, String str7, String str8, String str9, String str10, String str11, String str12, String str13, String str14, String str15, String str16, String str17, String str18, String str19, String str20, String str21, String str22, String str23, String str24, String str25, Map map, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : str, (i & 2) != 0 ? null : str2, (i & 4) != 0 ? null : str3, (i & 8) != 0 ? null : str4, (i & 16) != 0 ? null : str5, (i & 32) != 0 ? null : str6, (i & 64) != 0 ? null : expeditedAccessDescription, (i & Barcode.ITF) != 0 ? null : expeditedAccessDescription2, (i & Barcode.QR_CODE) != 0 ? null : expeditedAccessDescription3, (i & Barcode.UPC_A) != 0 ? null : str7, (i & Barcode.UPC_E) != 0 ? null : str8, (i & Barcode.PDF417) != 0 ? null : str9, (i & Barcode.AZTEC) != 0 ? null : str10, (i & 8192) != 0 ? null : str11, (i & 16384) != 0 ? null : str12, (i & 32768) != 0 ? null : str13, (i & 65536) != 0 ? null : str14, (i & 131072) != 0 ? null : str15, (i & 262144) != 0 ? null : str16, (i & 524288) != 0 ? null : str17, (i & 1048576) != 0 ? null : str18, (i & 2097152) != 0 ? null : str19, (i & 4194304) != 0 ? null : str20, (i & 8388608) != 0 ? null : str21, (i & 16777216) != 0 ? null : str22, (i & 33554432) != 0 ? null : str23, (i & 67108864) != 0 ? null : str24, (i & 134217728) != 0 ? null : str25, (i & 268435456) != 0 ? null : map);
    }
}
