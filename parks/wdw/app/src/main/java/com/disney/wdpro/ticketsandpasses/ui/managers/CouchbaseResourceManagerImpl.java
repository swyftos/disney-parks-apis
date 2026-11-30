package com.disney.wdpro.ticketsandpasses.ui.managers;

import com.disney.wdpro.ticketsandpasses.couchbase.CommerceGlobal;
import com.disney.wdpro.ticketsandpasses.couchbase.CommerceGlobalRepository;
import com.disney.wdpro.ticketsandpasses.couchbase.CommerceTnP;
import com.disney.wdpro.ticketsandpasses.couchbase.CommerceTnPRepository;
import com.disney.wdpro.transportation.car_finder_ui.domain.model.LocationModel;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes29.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b8\n\u0002\u0010\u000b\n\u0002\b,\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u0000 {2\u00020\u0001:\u0001{B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\f\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\f\u0010\rJ\u0017\u0010\u000e\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\u000e\u0010\rJ\u0017\u0010\u000f\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\u000f\u0010\rJ\u0017\u0010\u0010\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\u0010\u0010\rJ\u0017\u0010\u0011\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\u0011\u0010\rJ\u0017\u0010\u0012\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\u0012\u0010\rJ\u0017\u0010\u0013\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\u0013\u0010\rJ\u0017\u0010\u0014\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\u0014\u0010\rJ\u0017\u0010\u0015\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\u0015\u0010\rJ\u0017\u0010\u0016\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\u0016\u0010\rJ\u0017\u0010\u0017\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\u0017\u0010\rJ\u0017\u0010\u0018\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\u0018\u0010\rJ\u0017\u0010\u0019\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\u0019\u0010\rJ\u0017\u0010\u001a\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\u001a\u0010\rJ\u0017\u0010\u001b\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\u001b\u0010\rJ\u0017\u0010\u001c\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\u001c\u0010\rJ\u0017\u0010\u001d\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\u001d\u0010\rJ\u0017\u0010\u001e\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\u001e\u0010\rJ\u000f\u0010\u001f\u001a\u00020\nH\u0016¢\u0006\u0004\b\u001f\u0010 J\u000f\u0010!\u001a\u00020\nH\u0016¢\u0006\u0004\b!\u0010 J\u000f\u0010\"\u001a\u00020\nH\u0016¢\u0006\u0004\b\"\u0010 J\u000f\u0010#\u001a\u00020\nH\u0016¢\u0006\u0004\b#\u0010 J\u000f\u0010$\u001a\u00020\nH\u0016¢\u0006\u0004\b$\u0010 J\u000f\u0010%\u001a\u00020\nH\u0016¢\u0006\u0004\b%\u0010 J\u0017\u0010&\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b&\u0010\rJ\u0017\u0010'\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b'\u0010\rJ\u0017\u0010(\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b(\u0010\rJ\u0017\u0010)\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b)\u0010\rJ\u000f\u0010*\u001a\u00020\nH\u0016¢\u0006\u0004\b*\u0010 J\u000f\u0010+\u001a\u00020\nH\u0016¢\u0006\u0004\b+\u0010 J\u000f\u0010,\u001a\u00020\nH\u0016¢\u0006\u0004\b,\u0010 J\u000f\u0010-\u001a\u00020\nH\u0016¢\u0006\u0004\b-\u0010 J\u000f\u0010.\u001a\u00020\nH\u0016¢\u0006\u0004\b.\u0010 J\u000f\u0010/\u001a\u00020\nH\u0016¢\u0006\u0004\b/\u0010 J\u0017\u00100\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b0\u0010\rJ\u0017\u00101\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b1\u0010\rJ\u0017\u00102\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b2\u0010\rJ\u0017\u00103\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b3\u0010\rJ\u000f\u00104\u001a\u00020\nH\u0016¢\u0006\u0004\b4\u0010 J\u000f\u00105\u001a\u00020\nH\u0016¢\u0006\u0004\b5\u0010 J\u0017\u00106\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b6\u0010\rJ\u0017\u00107\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b7\u0010\rJ\u0017\u00108\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b8\u0010\rJ\u0017\u00109\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b9\u0010\rJ\u000f\u0010:\u001a\u00020\nH\u0016¢\u0006\u0004\b:\u0010 J\u000f\u0010;\u001a\u00020\nH\u0016¢\u0006\u0004\b;\u0010 J\u0017\u0010<\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b<\u0010\rJ\u0017\u0010=\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b=\u0010\rJ\u0017\u0010>\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b>\u0010\rJ\u0017\u0010?\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b?\u0010\rJ\u0017\u0010@\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b@\u0010\rJ\u0017\u0010A\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\bA\u0010\rJ\u0017\u0010B\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\bB\u0010\rJ\u0017\u0010D\u001a\u00020C2\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\bD\u0010EJ\u000f\u0010F\u001a\u00020CH\u0016¢\u0006\u0004\bF\u0010GJ\u000f\u0010H\u001a\u00020CH\u0016¢\u0006\u0004\bH\u0010GJ\u0017\u0010I\u001a\u00020C2\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\bI\u0010EJ\u0017\u0010J\u001a\u00020C2\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\bJ\u0010EJ\u0017\u0010K\u001a\u00020C2\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\bK\u0010EJ\u0017\u0010L\u001a\u00020C2\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\bL\u0010EJ\u0017\u0010M\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\bM\u0010\rJ\u0017\u0010N\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\bN\u0010\rJ\u000f\u0010O\u001a\u00020\nH\u0016¢\u0006\u0004\bO\u0010 J\u0017\u0010P\u001a\u00020C2\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\bP\u0010EJ\u000f\u0010Q\u001a\u00020CH\u0016¢\u0006\u0004\bQ\u0010GJ\u000f\u0010R\u001a\u00020CH\u0016¢\u0006\u0004\bR\u0010GJ\u0017\u0010S\u001a\u00020C2\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\bS\u0010EJ\u0017\u0010T\u001a\u00020C2\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\bT\u0010EJ\u0017\u0010U\u001a\u00020C2\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\bU\u0010EJ\u0017\u0010V\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\bV\u0010\rJ\u0017\u0010W\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\bW\u0010\rJ\u0017\u0010X\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\bX\u0010\rJ\u000f\u0010Y\u001a\u00020CH\u0016¢\u0006\u0004\bY\u0010GJ\u000f\u0010Z\u001a\u00020CH\u0016¢\u0006\u0004\bZ\u0010GJ\u000f\u0010[\u001a\u00020CH\u0016¢\u0006\u0004\b[\u0010GJ\u000f\u0010\\\u001a\u00020CH\u0016¢\u0006\u0004\b\\\u0010GJ\u000f\u0010]\u001a\u00020CH\u0016¢\u0006\u0004\b]\u0010GJ\u000f\u0010^\u001a\u00020CH\u0016¢\u0006\u0004\b^\u0010GJ\u000f\u0010_\u001a\u00020CH\u0016¢\u0006\u0004\b_\u0010GJ\u000f\u0010`\u001a\u00020CH\u0016¢\u0006\u0004\b`\u0010GJ\u000f\u0010a\u001a\u00020CH\u0016¢\u0006\u0004\ba\u0010GJ\u0017\u0010b\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\bb\u0010\rJ\u001f\u0010d\u001a\u00020\n2\u0006\u0010c\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\bd\u0010eJ\u0017\u0010f\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\bf\u0010\rJ\u0017\u0010g\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\bg\u0010\rJ\u001f\u0010h\u001a\u00020\n2\u0006\u0010c\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\bh\u0010eJ\u001f\u0010i\u001a\u00020\n2\u0006\u0010c\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\bi\u0010eJ\u0017\u0010j\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\bj\u0010\rJ\u0017\u0010k\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\bk\u0010\rJ\u001f\u0010l\u001a\u00020\n2\u0006\u0010c\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\bl\u0010eR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010mR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010nR\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010oR\u001d\u0010u\u001a\u0004\u0018\u00010p8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bq\u0010r\u001a\u0004\bs\u0010tR\u001d\u0010z\u001a\u0004\u0018\u00010v8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bw\u0010r\u001a\u0004\bx\u0010y¨\u0006|"}, d2 = {"Lcom/disney/wdpro/ticketsandpasses/ui/managers/CouchbaseResourceManagerImpl;", "Lcom/disney/wdpro/ticketsandpasses/ui/managers/CouchbaseResourceManager;", "Lcom/disney/wdpro/ticketsandpasses/couchbase/CommerceGlobalRepository;", "commerceGlobalRepository", "Lcom/disney/wdpro/ticketsandpasses/couchbase/CommerceTnPRepository;", "commerceTnPRepository", "Lcom/disney/wdpro/commons/utils/a;", "appVersionUtils", "<init>", "(Lcom/disney/wdpro/ticketsandpasses/couchbase/CommerceGlobalRepository;Lcom/disney/wdpro/ticketsandpasses/couchbase/CommerceTnPRepository;Lcom/disney/wdpro/commons/utils/a;)V", "", "key", "getCalendarPath", "(Ljava/lang/String;)Ljava/lang/String;", "getConfig", "getActionCtaTrayString", "getApRenewCTAString", "getApUpgradeCTAString", "getBottomDisclaimerString", "getEmptyStateString", "getEntitlementCarouselString", "getErrorMessageString", "getGeneralLabelsString", "getTopNavigationString", "getTopNavigationTrayString", "getAccessibilityLabelsString", "getReservationsString", "getReservationsNoBlockoutDatesString", "getPassportdetailString", "getBlockoutCalendarString", "getReassignEntitlementString", "getBlockedPassColor", "()Ljava/lang/String;", "getExpiredTicketColor", "getWithinValidityWindowColor", "getFutureValidStartDateColor", "getExchangeCertificateColor", "getMainEntrancePassColor", "getSkuColor", "getProductInstanceColor", "getProductTypeColor", "getCategoryColor", "getBlockedPassTextColor", "getExpiredTicketTextColor", "getWithinValidityWindowTextColor", "getFutureValidStartDateTextColor", "getExchangeCertificateTextColor", "getMainEntrancePassTextColor", "getSkuTextColor", "getProductInstanceTextColor", "getProductTypeTextColor", "getCategoryTextColor", "getExchangeCertificateTopImage", "getMainEntrancePassTopImage", "getSkuTopImage", "getProductInstanceTopImage", "getProductTypeTopImage", "getCategoryTopImage", "getExchangeCertificateBottomImage", "getMainEntrancePassBottomImage", "getSkuBottomImage", "getProductInstanceBottomImage", "getProductTypeBottomImage", "getCategoryBottomImage", "getMobileBannerString", "getCombinedApAndTicketUpgradeBanner", "getCombinedApAndTicketUpgradeRestrictedBanner", "", "getHideBarcodeListCategories", "(Ljava/lang/String;)Z", "getHideBarcodeListMainEntrancePass", "()Z", "getHideBarcodeListExchangeCertificate", "getHideBarcodeListProductInstances", "getHideBarcodeListProductTypes", "getHideBarcodeListSkus", "getHideBarcodeListToggle", "getOgaUsageSkuLabel", "getOgaUsageProductInstanceLabel", "getOgaUsageOgaLabel", "getHideTicketUsageCategories", "getHideTicketUsageMainEntrancePass", "getHideTicketUsageExchangeCertificate", "getHideTicketUsageProductInstances", "getHideTicketUsageProductTypes", "getHideTicketUsageSkus", "getBlockedPassString", "getEventCodeString", "getMinAppVersion", "isUseCountEnabled", "isApRenewalsConnectedGuestsEnabled", "isUpgradePassDuringRenewalWindowEnabled", "isStandardizedPolicyFormatEnabled", "isCertWalletCtaOrModuleEnabled", "isBarcodeBelowPoliciesEnabled", "isHideParkReservationsForSharedEntitlementsEnabled", "isMediaReadinessModuleEnabled", "isHideMrmForSharedEntitlementsEnabled", "getModifiableExpiredTicketBannerString", "category", "getParkReservationsString", "(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;", "getParkReservationsParkName", "getParkReservationsImageUrl", "getParkReservationsCtaString", "getAdmissionString", "getAdmissionParkName", "getAdmissionImageUrl", "getAdmissionCtaContent", "Lcom/disney/wdpro/ticketsandpasses/couchbase/CommerceGlobalRepository;", "Lcom/disney/wdpro/ticketsandpasses/couchbase/CommerceTnPRepository;", "Lcom/disney/wdpro/commons/utils/a;", "Lcom/disney/wdpro/ticketsandpasses/couchbase/CommerceGlobal;", "commerceGlobal$delegate", "Lkotlin/Lazy;", "getCommerceGlobal", "()Lcom/disney/wdpro/ticketsandpasses/couchbase/CommerceGlobal;", "commerceGlobal", "Lcom/disney/wdpro/ticketsandpasses/couchbase/CommerceTnP;", "commerceTnP$delegate", "getCommerceTnP", "()Lcom/disney/wdpro/ticketsandpasses/couchbase/CommerceTnP;", "commerceTnP", "Companion", "tickets-and-passes-ui_release"}, k = 1, mv = {2, 2, LocationModel.PARK_INDEX}, xi = 48)
@SourceDebugExtension({"SMAP\nCouchbaseResourceManagerImpl.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CouchbaseResourceManagerImpl.kt\ncom/disney/wdpro/ticketsandpasses/ui/managers/CouchbaseResourceManagerImpl\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,463:1\n1#2:464\n*E\n"})
public final class CouchbaseResourceManagerImpl implements CouchbaseResourceManager {
    private static final boolean DEFAULT_BOOLEAN = false;

    @NotNull
    private static final String DEFAULT_STRING = "";

    @NotNull
    private final com.disney.wdpro.commons.utils.a appVersionUtils;

    /* JADX INFO: renamed from: commerceGlobal$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy commerceGlobal;

    @NotNull
    private final CommerceGlobalRepository commerceGlobalRepository;

    /* JADX INFO: renamed from: commerceTnP$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy commerceTnP;

    @NotNull
    private final CommerceTnPRepository commerceTnPRepository;

    public CouchbaseResourceManagerImpl(@NotNull CommerceGlobalRepository commerceGlobalRepository, @NotNull CommerceTnPRepository commerceTnPRepository, @NotNull com.disney.wdpro.commons.utils.a aVar) {
        Intrinsics.checkNotNullParameter(commerceGlobalRepository, "commerceGlobalRepository");
        Intrinsics.checkNotNullParameter(commerceTnPRepository, "commerceTnPRepository");
        Intrinsics.checkNotNullParameter(aVar, "appVersionUtils");
        this.commerceGlobalRepository = commerceGlobalRepository;
        this.commerceTnPRepository = commerceTnPRepository;
        this.appVersionUtils = aVar;
        LazyThreadSafetyMode lazyThreadSafetyMode = LazyThreadSafetyMode.NONE;
        this.commerceGlobal = LazyKt.lazy(lazyThreadSafetyMode, new Function0() { // from class: com.disney.wdpro.ticketsandpasses.ui.managers.c
            public final Object invoke() {
                return CouchbaseResourceManagerImpl.commerceGlobal_delegate$lambda$0(this.a);
            }
        });
        this.commerceTnP = LazyKt.lazy(lazyThreadSafetyMode, new Function0() { // from class: com.disney.wdpro.ticketsandpasses.ui.managers.d
            public final Object invoke() {
                return CouchbaseResourceManagerImpl.commerceTnP_delegate$lambda$0(this.a);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CommerceGlobal commerceGlobal_delegate$lambda$0(CouchbaseResourceManagerImpl couchbaseResourceManagerImpl) {
        com.disney.wdpro.dash.g commerceGlobal = couchbaseResourceManagerImpl.commerceGlobalRepository.getCommerceGlobal();
        Intrinsics.checkNotNullExpressionValue(commerceGlobal, "getCommerceGlobal(...)");
        return (CommerceGlobal) CollectionsKt.firstOrNull(commerceGlobal);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CommerceTnP commerceTnP_delegate$lambda$0(CouchbaseResourceManagerImpl couchbaseResourceManagerImpl) {
        com.disney.wdpro.dash.g commerceTnP = couchbaseResourceManagerImpl.commerceTnPRepository.getCommerceTnP();
        Intrinsics.checkNotNullExpressionValue(commerceTnP, "getCommerceTnP(...)");
        return (CommerceTnP) CollectionsKt.firstOrNull(commerceTnP);
    }

    private final CommerceGlobal getCommerceGlobal() {
        return (CommerceGlobal) this.commerceGlobal.getValue();
    }

    private final CommerceTnP getCommerceTnP() {
        return (CommerceTnP) this.commerceTnP.getValue();
    }

    @Override // com.disney.wdpro.ticketsandpasses.ui.managers.CouchbaseResourceManager
    @NotNull
    public String getAccessibilityLabelsString(@NotNull String key) {
        CommerceTnP.Strings strings;
        Map accessibilityLabels;
        String str;
        Intrinsics.checkNotNullParameter(key, "key");
        CommerceTnP commerceTnP = getCommerceTnP();
        return (commerceTnP == null || (strings = commerceTnP.getStrings()) == null || (accessibilityLabels = strings.getAccessibilityLabels()) == null || (str = (String) accessibilityLabels.getOrDefault(key, "")) == null) ? "" : str;
    }

    @Override // com.disney.wdpro.ticketsandpasses.ui.managers.CouchbaseResourceManager
    @NotNull
    public String getActionCtaTrayString(@NotNull String key) {
        CommerceTnP.Strings strings;
        Map actionCtaTray;
        String str;
        Intrinsics.checkNotNullParameter(key, "key");
        CommerceTnP commerceTnP = getCommerceTnP();
        return (commerceTnP == null || (strings = commerceTnP.getStrings()) == null || (actionCtaTray = strings.getActionCtaTray()) == null || (str = (String) actionCtaTray.getOrDefault(key, "")) == null) ? "" : str;
    }

    @Override // com.disney.wdpro.ticketsandpasses.ui.managers.CouchbaseResourceManager
    @NotNull
    public String getAdmissionCtaContent(@NotNull String category, @NotNull String key) {
        CommerceTnP.Strings strings;
        Map admissionDates;
        Intrinsics.checkNotNullParameter(category, "category");
        Intrinsics.checkNotNullParameter(key, "key");
        CommerceTnP commerceTnP = getCommerceTnP();
        Object obj = (commerceTnP == null || (strings = commerceTnP.getStrings()) == null || (admissionDates = strings.getAdmissionDates()) == null) ? null : admissionDates.get("categories");
        Map map = obj instanceof Map ? (Map) obj : null;
        if (map == null) {
            return "";
        }
        Object obj2 = map.get(category);
        Map map2 = obj2 instanceof Map ? (Map) obj2 : null;
        if (map2 == null) {
            return "";
        }
        Object obj3 = map2.get("rebook");
        Map map3 = obj3 instanceof Map ? (Map) obj3 : null;
        if (map3 == null) {
            return "";
        }
        Object orDefault = map3.getOrDefault(key, "");
        String str = orDefault instanceof String ? (String) orDefault : null;
        return str == null ? "" : str;
    }

    @Override // com.disney.wdpro.ticketsandpasses.ui.managers.CouchbaseResourceManager
    @NotNull
    public String getAdmissionImageUrl(@NotNull String key) {
        CommerceTnP.Strings strings;
        Map admissionDates;
        Intrinsics.checkNotNullParameter(key, "key");
        CommerceTnP commerceTnP = getCommerceTnP();
        Object obj = (commerceTnP == null || (strings = commerceTnP.getStrings()) == null || (admissionDates = strings.getAdmissionDates()) == null) ? null : admissionDates.get("parks");
        Map map = obj instanceof Map ? (Map) obj : null;
        Object orDefault = map != null ? map.getOrDefault(key, "") : null;
        Map map2 = orDefault instanceof Map ? (Map) orDefault : null;
        if (map2 != null) {
            Object obj2 = map2.get("imageUrl");
            Map map3 = obj2 instanceof Map ? (Map) obj2 : null;
            String str = (String) (map3 != null ? map3.getOrDefault("url", "") : null);
            if (str != null) {
                return str;
            }
        }
        return "";
    }

    @Override // com.disney.wdpro.ticketsandpasses.ui.managers.CouchbaseResourceManager
    @NotNull
    public String getAdmissionParkName(@NotNull String key) {
        String str;
        CommerceTnP.Strings strings;
        Map admissionDates;
        Intrinsics.checkNotNullParameter(key, "key");
        CommerceTnP commerceTnP = getCommerceTnP();
        Object obj = (commerceTnP == null || (strings = commerceTnP.getStrings()) == null || (admissionDates = strings.getAdmissionDates()) == null) ? null : admissionDates.get("parks");
        Map map = obj instanceof Map ? (Map) obj : null;
        Object orDefault = map != null ? map.getOrDefault(key, "") : null;
        Map map2 = orDefault instanceof Map ? (Map) orDefault : null;
        return (map2 == null || (str = (String) map2.getOrDefault("name", "")) == null) ? "" : str;
    }

    @Override // com.disney.wdpro.ticketsandpasses.ui.managers.CouchbaseResourceManager
    @NotNull
    public String getAdmissionString(@NotNull String category, @NotNull String key) {
        CommerceTnP.Strings strings;
        Map admissionDates;
        Intrinsics.checkNotNullParameter(category, "category");
        Intrinsics.checkNotNullParameter(key, "key");
        CommerceTnP commerceTnP = getCommerceTnP();
        Object obj = (commerceTnP == null || (strings = commerceTnP.getStrings()) == null || (admissionDates = strings.getAdmissionDates()) == null) ? null : admissionDates.get("categories");
        Map map = obj instanceof Map ? (Map) obj : null;
        Object obj2 = map != null ? map.get(category) : null;
        Map map2 = obj2 instanceof Map ? (Map) obj2 : null;
        Object orDefault = map2 != null ? map2.getOrDefault(key, "") : null;
        String str = orDefault instanceof String ? (String) orDefault : null;
        return str == null ? "" : str;
    }

    @Override // com.disney.wdpro.ticketsandpasses.ui.managers.CouchbaseResourceManager
    @NotNull
    public String getApRenewCTAString(@NotNull String key) {
        CommerceTnP.Strings strings;
        Map apRenewCTA;
        String str;
        Intrinsics.checkNotNullParameter(key, "key");
        CommerceTnP commerceTnP = getCommerceTnP();
        return (commerceTnP == null || (strings = commerceTnP.getStrings()) == null || (apRenewCTA = strings.getApRenewCTA()) == null || (str = (String) apRenewCTA.getOrDefault(key, "")) == null) ? "" : str;
    }

    @Override // com.disney.wdpro.ticketsandpasses.ui.managers.CouchbaseResourceManager
    @NotNull
    public String getApUpgradeCTAString(@NotNull String key) {
        CommerceTnP.Strings strings;
        Map apUpgradeCTA;
        String str;
        Intrinsics.checkNotNullParameter(key, "key");
        CommerceTnP commerceTnP = getCommerceTnP();
        return (commerceTnP == null || (strings = commerceTnP.getStrings()) == null || (apUpgradeCTA = strings.getApUpgradeCTA()) == null || (str = (String) apUpgradeCTA.getOrDefault(key, "")) == null) ? "" : str;
    }

    @Override // com.disney.wdpro.ticketsandpasses.ui.managers.CouchbaseResourceManager
    @NotNull
    public String getBlockedPassColor() {
        CommerceTnP.Colors colors;
        String blockedPass;
        CommerceTnP commerceTnP = getCommerceTnP();
        return (commerceTnP == null || (colors = commerceTnP.getColors()) == null || (blockedPass = colors.getBlockedPass()) == null) ? "" : blockedPass;
    }

    @Override // com.disney.wdpro.ticketsandpasses.ui.managers.CouchbaseResourceManager
    @NotNull
    public String getBlockedPassString(@NotNull String key) {
        CommerceTnP.Strings strings;
        Map blockedPass;
        String str;
        Intrinsics.checkNotNullParameter(key, "key");
        CommerceTnP commerceTnP = getCommerceTnP();
        return (commerceTnP == null || (strings = commerceTnP.getStrings()) == null || (blockedPass = strings.getBlockedPass()) == null || (str = (String) blockedPass.getOrDefault(key, "")) == null) ? "" : str;
    }

    @Override // com.disney.wdpro.ticketsandpasses.ui.managers.CouchbaseResourceManager
    @NotNull
    public String getBlockedPassTextColor() {
        CommerceTnP.Colors textColors;
        String blockedPass;
        CommerceTnP commerceTnP = getCommerceTnP();
        return (commerceTnP == null || (textColors = commerceTnP.getTextColors()) == null || (blockedPass = textColors.getBlockedPass()) == null) ? "" : blockedPass;
    }

    @Override // com.disney.wdpro.ticketsandpasses.ui.managers.CouchbaseResourceManager
    @NotNull
    public String getBlockoutCalendarString(@NotNull String key) {
        CommerceTnP.Strings strings;
        Map blockoutCalendar;
        String str;
        Intrinsics.checkNotNullParameter(key, "key");
        CommerceTnP commerceTnP = getCommerceTnP();
        return (commerceTnP == null || (strings = commerceTnP.getStrings()) == null || (blockoutCalendar = strings.getBlockoutCalendar()) == null || (str = (String) blockoutCalendar.getOrDefault(key, "")) == null) ? "" : str;
    }

    @Override // com.disney.wdpro.ticketsandpasses.ui.managers.CouchbaseResourceManager
    @NotNull
    public String getBottomDisclaimerString(@NotNull String key) {
        CommerceTnP.Strings strings;
        Map bottomDisclaimer;
        String str;
        Intrinsics.checkNotNullParameter(key, "key");
        CommerceTnP commerceTnP = getCommerceTnP();
        return (commerceTnP == null || (strings = commerceTnP.getStrings()) == null || (bottomDisclaimer = strings.getBottomDisclaimer()) == null || (str = (String) bottomDisclaimer.getOrDefault(key, "")) == null) ? "" : str;
    }

    @Override // com.disney.wdpro.ticketsandpasses.ui.managers.CouchbaseResourceManager
    @NotNull
    public String getCalendarPath(@NotNull String key) {
        String str;
        CommerceTnP.Strings strings;
        Map admissionCalendarPaths;
        String str2;
        CommerceGlobal.Strings strings2;
        Map admissionCalendarPaths2;
        Intrinsics.checkNotNullParameter(key, "key");
        CommerceGlobal commerceGlobal = getCommerceGlobal();
        String str3 = "";
        if (commerceGlobal == null || (strings2 = commerceGlobal.getStrings()) == null || (admissionCalendarPaths2 = strings2.getAdmissionCalendarPaths()) == null || (str = (String) admissionCalendarPaths2.getOrDefault(key, "")) == null) {
            str = "";
        }
        CommerceTnP commerceTnP = getCommerceTnP();
        if (commerceTnP != null && (strings = commerceTnP.getStrings()) != null && (admissionCalendarPaths = strings.getAdmissionCalendarPaths()) != null && (str2 = (String) admissionCalendarPaths.getOrDefault(key, "")) != null) {
            str3 = str2;
        }
        return str.length() == 0 ? str3 : str;
    }

    @Override // com.disney.wdpro.ticketsandpasses.ui.managers.CouchbaseResourceManager
    @NotNull
    public String getCategoryBottomImage(@NotNull String key) {
        CommerceTnP.Images images;
        CommerceTnP.ImageTypes bottom;
        Map categoryUrls;
        CommerceTnP.ImageDescription imageDescription;
        String src;
        Intrinsics.checkNotNullParameter(key, "key");
        CommerceTnP commerceTnP = getCommerceTnP();
        return (commerceTnP == null || (images = commerceTnP.getImages()) == null || (bottom = images.getBottom()) == null || (categoryUrls = bottom.getCategoryUrls()) == null || (imageDescription = (CommerceTnP.ImageDescription) categoryUrls.get(key)) == null || (src = imageDescription.getSrc()) == null) ? "" : src;
    }

    @Override // com.disney.wdpro.ticketsandpasses.ui.managers.CouchbaseResourceManager
    @NotNull
    public String getCategoryColor(@NotNull String key) {
        CommerceTnP.Colors colors;
        Map categories;
        String str;
        Intrinsics.checkNotNullParameter(key, "key");
        CommerceTnP commerceTnP = getCommerceTnP();
        return (commerceTnP == null || (colors = commerceTnP.getColors()) == null || (categories = colors.getCategories()) == null || (str = (String) categories.getOrDefault(key, "")) == null) ? "" : str;
    }

    @Override // com.disney.wdpro.ticketsandpasses.ui.managers.CouchbaseResourceManager
    @NotNull
    public String getCategoryTextColor(@NotNull String key) {
        CommerceTnP.Colors textColors;
        Map categories;
        String str;
        Intrinsics.checkNotNullParameter(key, "key");
        CommerceTnP commerceTnP = getCommerceTnP();
        return (commerceTnP == null || (textColors = commerceTnP.getTextColors()) == null || (categories = textColors.getCategories()) == null || (str = (String) categories.getOrDefault(key, "")) == null) ? "" : str;
    }

    @Override // com.disney.wdpro.ticketsandpasses.ui.managers.CouchbaseResourceManager
    @NotNull
    public String getCategoryTopImage(@NotNull String key) {
        CommerceTnP.Images images;
        CommerceTnP.ImageTypes top;
        Map categoryUrls;
        CommerceTnP.ImageDescription imageDescription;
        String src;
        Intrinsics.checkNotNullParameter(key, "key");
        CommerceTnP commerceTnP = getCommerceTnP();
        return (commerceTnP == null || (images = commerceTnP.getImages()) == null || (top = images.getTop()) == null || (categoryUrls = top.getCategoryUrls()) == null || (imageDescription = (CommerceTnP.ImageDescription) categoryUrls.get(key)) == null || (src = imageDescription.getSrc()) == null) ? "" : src;
    }

    @Override // com.disney.wdpro.ticketsandpasses.ui.managers.CouchbaseResourceManager
    @NotNull
    public String getCombinedApAndTicketUpgradeBanner(@NotNull String key) {
        CommerceTnP.Strings strings;
        Map combinedApAndTicketUpgradeBanner;
        String str;
        Intrinsics.checkNotNullParameter(key, "key");
        CommerceTnP commerceTnP = getCommerceTnP();
        return (commerceTnP == null || (strings = commerceTnP.getStrings()) == null || (combinedApAndTicketUpgradeBanner = strings.getCombinedApAndTicketUpgradeBanner()) == null || (str = (String) combinedApAndTicketUpgradeBanner.getOrDefault(key, "")) == null) ? "" : str;
    }

    @Override // com.disney.wdpro.ticketsandpasses.ui.managers.CouchbaseResourceManager
    @NotNull
    public String getCombinedApAndTicketUpgradeRestrictedBanner(@NotNull String key) {
        CommerceTnP.Strings strings;
        Map combinedApAndTicketUpgradeRestrictedBanner;
        String str;
        Intrinsics.checkNotNullParameter(key, "key");
        CommerceTnP commerceTnP = getCommerceTnP();
        return (commerceTnP == null || (strings = commerceTnP.getStrings()) == null || (combinedApAndTicketUpgradeRestrictedBanner = strings.getCombinedApAndTicketUpgradeRestrictedBanner()) == null || (str = (String) combinedApAndTicketUpgradeRestrictedBanner.getOrDefault(key, "")) == null) ? "" : str;
    }

    @Override // com.disney.wdpro.ticketsandpasses.ui.managers.CouchbaseResourceManager
    @NotNull
    public String getConfig(@NotNull String key) {
        CommerceTnP.Configurations configurations;
        Map product;
        String str;
        Intrinsics.checkNotNullParameter(key, "key");
        CommerceTnP commerceTnP = getCommerceTnP();
        return (commerceTnP == null || (configurations = commerceTnP.getConfigurations()) == null || (product = configurations.getProduct()) == null || (str = (String) product.getOrDefault(key, "")) == null) ? "" : str;
    }

    @Override // com.disney.wdpro.ticketsandpasses.ui.managers.CouchbaseResourceManager
    @NotNull
    public String getEmptyStateString(@NotNull String key) {
        CommerceTnP.Strings strings;
        Map emptyState;
        String str;
        Intrinsics.checkNotNullParameter(key, "key");
        CommerceTnP commerceTnP = getCommerceTnP();
        return (commerceTnP == null || (strings = commerceTnP.getStrings()) == null || (emptyState = strings.getEmptyState()) == null || (str = (String) emptyState.getOrDefault(key, "")) == null) ? "" : str;
    }

    @Override // com.disney.wdpro.ticketsandpasses.ui.managers.CouchbaseResourceManager
    @NotNull
    public String getEntitlementCarouselString(@NotNull String key) {
        CommerceTnP.Strings strings;
        Map entitlementCarousel;
        String str;
        Intrinsics.checkNotNullParameter(key, "key");
        CommerceTnP commerceTnP = getCommerceTnP();
        return (commerceTnP == null || (strings = commerceTnP.getStrings()) == null || (entitlementCarousel = strings.getEntitlementCarousel()) == null || (str = (String) entitlementCarousel.getOrDefault(key, "")) == null) ? "" : str;
    }

    @Override // com.disney.wdpro.ticketsandpasses.ui.managers.CouchbaseResourceManager
    @NotNull
    public String getErrorMessageString(@NotNull String key) {
        CommerceTnP.Strings strings;
        Map errorMessage;
        String str;
        CommerceGlobal.Strings strings2;
        CommerceGlobal.Strings.Hybrid hybrid;
        Intrinsics.checkNotNullParameter(key, "key");
        if (Intrinsics.areEqual(key, "noInternetErrorMessage")) {
            CommerceGlobal commerceGlobal = getCommerceGlobal();
            String noInternetErrorMessage = (commerceGlobal == null || (strings2 = commerceGlobal.getStrings()) == null || (hybrid = strings2.getHybrid()) == null) ? null : hybrid.getNoInternetErrorMessage();
            if (noInternetErrorMessage != null && !StringsKt.isBlank(noInternetErrorMessage)) {
                return noInternetErrorMessage;
            }
        }
        CommerceTnP commerceTnP = getCommerceTnP();
        return (commerceTnP == null || (strings = commerceTnP.getStrings()) == null || (errorMessage = strings.getErrorMessage()) == null || (str = (String) errorMessage.getOrDefault(key, "")) == null) ? "" : str;
    }

    @Override // com.disney.wdpro.ticketsandpasses.ui.managers.CouchbaseResourceManager
    @NotNull
    public String getEventCodeString(@NotNull String key) {
        CommerceTnP.Strings strings;
        Map eventCodes;
        String str;
        Intrinsics.checkNotNullParameter(key, "key");
        CommerceTnP commerceTnP = getCommerceTnP();
        return (commerceTnP == null || (strings = commerceTnP.getStrings()) == null || (eventCodes = strings.getEventCodes()) == null || (str = (String) eventCodes.getOrDefault(key, "")) == null) ? "" : str;
    }

    @Override // com.disney.wdpro.ticketsandpasses.ui.managers.CouchbaseResourceManager
    @NotNull
    public String getExchangeCertificateBottomImage() {
        CommerceTnP.Images images;
        CommerceTnP.ImageTypes bottom;
        CommerceTnP.ImageDescription exchangeCertificateUrl;
        String src;
        CommerceTnP commerceTnP = getCommerceTnP();
        return (commerceTnP == null || (images = commerceTnP.getImages()) == null || (bottom = images.getBottom()) == null || (exchangeCertificateUrl = bottom.getExchangeCertificateUrl()) == null || (src = exchangeCertificateUrl.getSrc()) == null) ? "" : src;
    }

    @Override // com.disney.wdpro.ticketsandpasses.ui.managers.CouchbaseResourceManager
    @NotNull
    public String getExchangeCertificateColor() {
        CommerceTnP.Colors colors;
        String exchangeCertificate;
        CommerceTnP commerceTnP = getCommerceTnP();
        return (commerceTnP == null || (colors = commerceTnP.getColors()) == null || (exchangeCertificate = colors.getExchangeCertificate()) == null) ? "" : exchangeCertificate;
    }

    @Override // com.disney.wdpro.ticketsandpasses.ui.managers.CouchbaseResourceManager
    @NotNull
    public String getExchangeCertificateTextColor() {
        CommerceTnP.Colors textColors;
        String exchangeCertificate;
        CommerceTnP commerceTnP = getCommerceTnP();
        return (commerceTnP == null || (textColors = commerceTnP.getTextColors()) == null || (exchangeCertificate = textColors.getExchangeCertificate()) == null) ? "" : exchangeCertificate;
    }

    @Override // com.disney.wdpro.ticketsandpasses.ui.managers.CouchbaseResourceManager
    @NotNull
    public String getExchangeCertificateTopImage() {
        CommerceTnP.Images images;
        CommerceTnP.ImageTypes top;
        CommerceTnP.ImageDescription exchangeCertificateUrl;
        String src;
        CommerceTnP commerceTnP = getCommerceTnP();
        return (commerceTnP == null || (images = commerceTnP.getImages()) == null || (top = images.getTop()) == null || (exchangeCertificateUrl = top.getExchangeCertificateUrl()) == null || (src = exchangeCertificateUrl.getSrc()) == null) ? "" : src;
    }

    @Override // com.disney.wdpro.ticketsandpasses.ui.managers.CouchbaseResourceManager
    @NotNull
    public String getExpiredTicketColor() {
        CommerceTnP.Colors colors;
        String expiredTicket;
        CommerceTnP commerceTnP = getCommerceTnP();
        return (commerceTnP == null || (colors = commerceTnP.getColors()) == null || (expiredTicket = colors.getExpiredTicket()) == null) ? "" : expiredTicket;
    }

    @Override // com.disney.wdpro.ticketsandpasses.ui.managers.CouchbaseResourceManager
    @NotNull
    public String getExpiredTicketTextColor() {
        CommerceTnP.Colors textColors;
        String expiredTicket;
        CommerceTnP commerceTnP = getCommerceTnP();
        return (commerceTnP == null || (textColors = commerceTnP.getTextColors()) == null || (expiredTicket = textColors.getExpiredTicket()) == null) ? "" : expiredTicket;
    }

    @Override // com.disney.wdpro.ticketsandpasses.ui.managers.CouchbaseResourceManager
    @NotNull
    public String getFutureValidStartDateColor() {
        CommerceTnP.Colors colors;
        String futureValidStartDate;
        com.disney.wdpro.dash.g commerceTnP = this.commerceTnPRepository.getCommerceTnP();
        Intrinsics.checkNotNullExpressionValue(commerceTnP, "getCommerceTnP(...)");
        CommerceTnP commerceTnP2 = (CommerceTnP) CollectionsKt.firstOrNull(commerceTnP);
        return (commerceTnP2 == null || (colors = commerceTnP2.getColors()) == null || (futureValidStartDate = colors.getFutureValidStartDate()) == null) ? "" : futureValidStartDate;
    }

    @Override // com.disney.wdpro.ticketsandpasses.ui.managers.CouchbaseResourceManager
    @NotNull
    public String getFutureValidStartDateTextColor() {
        CommerceTnP.Colors textColors;
        String futureValidStartDate;
        com.disney.wdpro.dash.g commerceTnP = this.commerceTnPRepository.getCommerceTnP();
        Intrinsics.checkNotNullExpressionValue(commerceTnP, "getCommerceTnP(...)");
        CommerceTnP commerceTnP2 = (CommerceTnP) CollectionsKt.firstOrNull(commerceTnP);
        return (commerceTnP2 == null || (textColors = commerceTnP2.getTextColors()) == null || (futureValidStartDate = textColors.getFutureValidStartDate()) == null) ? "" : futureValidStartDate;
    }

    @Override // com.disney.wdpro.ticketsandpasses.ui.managers.CouchbaseResourceManager
    @NotNull
    public String getGeneralLabelsString(@NotNull String key) {
        CommerceTnP.Strings strings;
        Map generalLabels;
        String str;
        Intrinsics.checkNotNullParameter(key, "key");
        CommerceTnP commerceTnP = getCommerceTnP();
        return (commerceTnP == null || (strings = commerceTnP.getStrings()) == null || (generalLabels = strings.getGeneralLabels()) == null || (str = (String) generalLabels.getOrDefault(key, "")) == null) ? "" : str;
    }

    @Override // com.disney.wdpro.ticketsandpasses.ui.managers.CouchbaseResourceManager
    public boolean getHideBarcodeListCategories(@NotNull String key) {
        CommerceTnP.Configurations configurations;
        CommerceTnP.HideBarcodeList hideBarcodeList;
        Map categories;
        Boolean bool;
        Intrinsics.checkNotNullParameter(key, "key");
        CommerceTnP commerceTnP = getCommerceTnP();
        if (commerceTnP == null || (configurations = commerceTnP.getConfigurations()) == null || (hideBarcodeList = configurations.getHideBarcodeList()) == null || (categories = hideBarcodeList.getCategories()) == null || (bool = (Boolean) categories.getOrDefault(key, Boolean.FALSE)) == null) {
            return false;
        }
        return bool.booleanValue();
    }

    @Override // com.disney.wdpro.ticketsandpasses.ui.managers.CouchbaseResourceManager
    public boolean getHideBarcodeListExchangeCertificate() {
        CommerceTnP.Configurations configurations;
        CommerceTnP.HideBarcodeList hideBarcodeList;
        CommerceTnP commerceTnP = getCommerceTnP();
        if (commerceTnP == null || (configurations = commerceTnP.getConfigurations()) == null || (hideBarcodeList = configurations.getHideBarcodeList()) == null) {
            return false;
        }
        return hideBarcodeList.getExchangeCertificate();
    }

    @Override // com.disney.wdpro.ticketsandpasses.ui.managers.CouchbaseResourceManager
    public boolean getHideBarcodeListMainEntrancePass() {
        CommerceTnP.Configurations configurations;
        CommerceTnP.HideBarcodeList hideBarcodeList;
        CommerceTnP commerceTnP = getCommerceTnP();
        if (commerceTnP == null || (configurations = commerceTnP.getConfigurations()) == null || (hideBarcodeList = configurations.getHideBarcodeList()) == null) {
            return false;
        }
        return hideBarcodeList.getMainEntrancePass();
    }

    @Override // com.disney.wdpro.ticketsandpasses.ui.managers.CouchbaseResourceManager
    public boolean getHideBarcodeListProductInstances(@NotNull String key) {
        CommerceTnP.Configurations configurations;
        CommerceTnP.HideBarcodeList hideBarcodeList;
        Map productInstances;
        Boolean bool;
        Intrinsics.checkNotNullParameter(key, "key");
        CommerceTnP commerceTnP = getCommerceTnP();
        if (commerceTnP == null || (configurations = commerceTnP.getConfigurations()) == null || (hideBarcodeList = configurations.getHideBarcodeList()) == null || (productInstances = hideBarcodeList.getProductInstances()) == null || (bool = (Boolean) productInstances.getOrDefault(key, Boolean.FALSE)) == null) {
            return false;
        }
        return bool.booleanValue();
    }

    @Override // com.disney.wdpro.ticketsandpasses.ui.managers.CouchbaseResourceManager
    public boolean getHideBarcodeListProductTypes(@NotNull String key) {
        CommerceTnP.Configurations configurations;
        CommerceTnP.HideBarcodeList hideBarcodeList;
        Map productTypes;
        Boolean bool;
        Intrinsics.checkNotNullParameter(key, "key");
        CommerceTnP commerceTnP = getCommerceTnP();
        if (commerceTnP == null || (configurations = commerceTnP.getConfigurations()) == null || (hideBarcodeList = configurations.getHideBarcodeList()) == null || (productTypes = hideBarcodeList.getProductTypes()) == null || (bool = (Boolean) productTypes.getOrDefault(key, Boolean.FALSE)) == null) {
            return false;
        }
        return bool.booleanValue();
    }

    @Override // com.disney.wdpro.ticketsandpasses.ui.managers.CouchbaseResourceManager
    public boolean getHideBarcodeListSkus(@NotNull String key) {
        CommerceTnP.Configurations configurations;
        CommerceTnP.HideBarcodeList hideBarcodeList;
        Map skus;
        Boolean bool;
        Intrinsics.checkNotNullParameter(key, "key");
        CommerceTnP commerceTnP = getCommerceTnP();
        if (commerceTnP == null || (configurations = commerceTnP.getConfigurations()) == null || (hideBarcodeList = configurations.getHideBarcodeList()) == null || (skus = hideBarcodeList.getSkus()) == null || (bool = (Boolean) skus.getOrDefault(key, Boolean.FALSE)) == null) {
            return false;
        }
        return bool.booleanValue();
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    @Override // com.disney.wdpro.ticketsandpasses.ui.managers.CouchbaseResourceManager
    public boolean getHideBarcodeListToggle(@NotNull String key) {
        CommerceTnP commerceTnP;
        CommerceTnP.Configurations configurations;
        CommerceTnP.HideBarcodeList hideBarcodeList;
        CommerceTnP commerceTnP2;
        CommerceTnP.Configurations configurations2;
        CommerceTnP.HideBarcodeList hideBarcodeList2;
        CommerceTnP commerceTnP3;
        CommerceTnP.Configurations configurations3;
        CommerceTnP.HideBarcodeList hideBarcodeList3;
        CommerceTnP commerceTnP4;
        CommerceTnP.Configurations configurations4;
        CommerceTnP.HideBarcodeList hideBarcodeList4;
        Intrinsics.checkNotNullParameter(key, "key");
        switch (key.hashCode()) {
            case -1729064162:
                if (!key.equals("noDaysRemaining") || (commerceTnP = getCommerceTnP()) == null || (configurations = commerceTnP.getConfigurations()) == null || (hideBarcodeList = configurations.getHideBarcodeList()) == null) {
                    return false;
                }
                return hideBarcodeList.isNoDaysRemaining();
            case 364084023:
                if (!key.equals("futureValidStartDate") || (commerceTnP2 = getCommerceTnP()) == null || (configurations2 = commerceTnP2.getConfigurations()) == null || (hideBarcodeList2 = configurations2.getHideBarcodeList()) == null) {
                    return false;
                }
                return hideBarcodeList2.isFutureValidStartDate();
            case 1286688401:
                if (!key.equals("expiredTicket") || (commerceTnP3 = getCommerceTnP()) == null || (configurations3 = commerceTnP3.getConfigurations()) == null || (hideBarcodeList3 = configurations3.getHideBarcodeList()) == null) {
                    return false;
                }
                return hideBarcodeList3.isExpiredTicket();
            case 2070004009:
                if (!key.equals("usedTicket") || (commerceTnP4 = getCommerceTnP()) == null || (configurations4 = commerceTnP4.getConfigurations()) == null || (hideBarcodeList4 = configurations4.getHideBarcodeList()) == null) {
                    return false;
                }
                return hideBarcodeList4.isUsedTicket();
            default:
                return false;
        }
    }

    @Override // com.disney.wdpro.ticketsandpasses.ui.managers.CouchbaseResourceManager
    public boolean getHideTicketUsageCategories(@NotNull String key) {
        CommerceTnP.Configurations configurations;
        CommerceTnP.HideTicketUsage hideTicketUsage;
        Map categories;
        Boolean bool;
        Intrinsics.checkNotNullParameter(key, "key");
        CommerceTnP commerceTnP = getCommerceTnP();
        if (commerceTnP == null || (configurations = commerceTnP.getConfigurations()) == null || (hideTicketUsage = configurations.getHideTicketUsage()) == null || (categories = hideTicketUsage.getCategories()) == null || (bool = (Boolean) categories.getOrDefault(key, Boolean.FALSE)) == null) {
            return false;
        }
        return bool.booleanValue();
    }

    @Override // com.disney.wdpro.ticketsandpasses.ui.managers.CouchbaseResourceManager
    public boolean getHideTicketUsageExchangeCertificate() {
        CommerceTnP.Configurations configurations;
        CommerceTnP.HideTicketUsage hideTicketUsage;
        CommerceTnP commerceTnP = getCommerceTnP();
        if (commerceTnP == null || (configurations = commerceTnP.getConfigurations()) == null || (hideTicketUsage = configurations.getHideTicketUsage()) == null) {
            return false;
        }
        return hideTicketUsage.getExchangeCertificate();
    }

    @Override // com.disney.wdpro.ticketsandpasses.ui.managers.CouchbaseResourceManager
    public boolean getHideTicketUsageMainEntrancePass() {
        CommerceTnP.Configurations configurations;
        CommerceTnP.HideTicketUsage hideTicketUsage;
        CommerceTnP commerceTnP = getCommerceTnP();
        if (commerceTnP == null || (configurations = commerceTnP.getConfigurations()) == null || (hideTicketUsage = configurations.getHideTicketUsage()) == null) {
            return false;
        }
        return hideTicketUsage.getMainEntrancePass();
    }

    @Override // com.disney.wdpro.ticketsandpasses.ui.managers.CouchbaseResourceManager
    public boolean getHideTicketUsageProductInstances(@NotNull String key) {
        CommerceTnP.Configurations configurations;
        CommerceTnP.HideTicketUsage hideTicketUsage;
        Map productInstances;
        Boolean bool;
        Intrinsics.checkNotNullParameter(key, "key");
        CommerceTnP commerceTnP = getCommerceTnP();
        if (commerceTnP == null || (configurations = commerceTnP.getConfigurations()) == null || (hideTicketUsage = configurations.getHideTicketUsage()) == null || (productInstances = hideTicketUsage.getProductInstances()) == null || (bool = (Boolean) productInstances.getOrDefault(key, Boolean.FALSE)) == null) {
            return false;
        }
        return bool.booleanValue();
    }

    @Override // com.disney.wdpro.ticketsandpasses.ui.managers.CouchbaseResourceManager
    public boolean getHideTicketUsageProductTypes(@NotNull String key) {
        CommerceTnP.Configurations configurations;
        CommerceTnP.HideTicketUsage hideTicketUsage;
        Map productTypes;
        Boolean bool;
        Intrinsics.checkNotNullParameter(key, "key");
        CommerceTnP commerceTnP = getCommerceTnP();
        if (commerceTnP == null || (configurations = commerceTnP.getConfigurations()) == null || (hideTicketUsage = configurations.getHideTicketUsage()) == null || (productTypes = hideTicketUsage.getProductTypes()) == null || (bool = (Boolean) productTypes.getOrDefault(key, Boolean.FALSE)) == null) {
            return false;
        }
        return bool.booleanValue();
    }

    @Override // com.disney.wdpro.ticketsandpasses.ui.managers.CouchbaseResourceManager
    public boolean getHideTicketUsageSkus(@NotNull String key) {
        CommerceTnP.Configurations configurations;
        CommerceTnP.HideTicketUsage hideTicketUsage;
        Map skus;
        Boolean bool;
        Intrinsics.checkNotNullParameter(key, "key");
        CommerceTnP commerceTnP = getCommerceTnP();
        if (commerceTnP == null || (configurations = commerceTnP.getConfigurations()) == null || (hideTicketUsage = configurations.getHideTicketUsage()) == null || (skus = hideTicketUsage.getSkus()) == null || (bool = (Boolean) skus.getOrDefault(key, Boolean.FALSE)) == null) {
            return false;
        }
        return bool.booleanValue();
    }

    @Override // com.disney.wdpro.ticketsandpasses.ui.managers.CouchbaseResourceManager
    @NotNull
    public String getMainEntrancePassBottomImage() {
        CommerceTnP.Images images;
        CommerceTnP.ImageTypes bottom;
        CommerceTnP.ImageDescription mainEntrancePassUrl;
        String src;
        CommerceTnP commerceTnP = getCommerceTnP();
        return (commerceTnP == null || (images = commerceTnP.getImages()) == null || (bottom = images.getBottom()) == null || (mainEntrancePassUrl = bottom.getMainEntrancePassUrl()) == null || (src = mainEntrancePassUrl.getSrc()) == null) ? "" : src;
    }

    @Override // com.disney.wdpro.ticketsandpasses.ui.managers.CouchbaseResourceManager
    @NotNull
    public String getMainEntrancePassColor() {
        CommerceTnP.Colors colors;
        String mainEntrancePass;
        CommerceTnP commerceTnP = getCommerceTnP();
        return (commerceTnP == null || (colors = commerceTnP.getColors()) == null || (mainEntrancePass = colors.getMainEntrancePass()) == null) ? "" : mainEntrancePass;
    }

    @Override // com.disney.wdpro.ticketsandpasses.ui.managers.CouchbaseResourceManager
    @NotNull
    public String getMainEntrancePassTextColor() {
        CommerceTnP.Colors textColors;
        String mainEntrancePass;
        CommerceTnP commerceTnP = getCommerceTnP();
        return (commerceTnP == null || (textColors = commerceTnP.getTextColors()) == null || (mainEntrancePass = textColors.getMainEntrancePass()) == null) ? "" : mainEntrancePass;
    }

    @Override // com.disney.wdpro.ticketsandpasses.ui.managers.CouchbaseResourceManager
    @NotNull
    public String getMainEntrancePassTopImage() {
        CommerceTnP.Images images;
        CommerceTnP.ImageTypes top;
        CommerceTnP.ImageDescription mainEntrancePassUrl;
        String src;
        CommerceTnP commerceTnP = getCommerceTnP();
        return (commerceTnP == null || (images = commerceTnP.getImages()) == null || (top = images.getTop()) == null || (mainEntrancePassUrl = top.getMainEntrancePassUrl()) == null || (src = mainEntrancePassUrl.getSrc()) == null) ? "" : src;
    }

    @Override // com.disney.wdpro.ticketsandpasses.ui.managers.CouchbaseResourceManager
    @NotNull
    public String getMinAppVersion(@NotNull String key) {
        CommerceGlobal.Config config;
        Map minAppVersions;
        String str;
        Intrinsics.checkNotNullParameter(key, "key");
        CommerceGlobal commerceGlobal = getCommerceGlobal();
        return (commerceGlobal == null || (config = commerceGlobal.getConfig()) == null || (minAppVersions = config.getMinAppVersions()) == null || (str = (String) minAppVersions.getOrDefault(key, "")) == null) ? "" : str;
    }

    @Override // com.disney.wdpro.ticketsandpasses.ui.managers.CouchbaseResourceManager
    @NotNull
    public String getMobileBannerString(@NotNull String key) {
        CommerceTnP.Strings strings;
        Map magicMobileBanner;
        String str;
        Intrinsics.checkNotNullParameter(key, "key");
        CommerceTnP commerceTnP = getCommerceTnP();
        return (commerceTnP == null || (strings = commerceTnP.getStrings()) == null || (magicMobileBanner = strings.getMagicMobileBanner()) == null || (str = (String) magicMobileBanner.getOrDefault(key, "")) == null) ? "" : str;
    }

    @Override // com.disney.wdpro.ticketsandpasses.ui.managers.CouchbaseResourceManager
    @NotNull
    public String getModifiableExpiredTicketBannerString(@NotNull String key) {
        CommerceTnP.Strings strings;
        Map modifiableExpiredTicketsBanner;
        String str;
        Intrinsics.checkNotNullParameter(key, "key");
        CommerceTnP commerceTnP = getCommerceTnP();
        return (commerceTnP == null || (strings = commerceTnP.getStrings()) == null || (modifiableExpiredTicketsBanner = strings.getModifiableExpiredTicketsBanner()) == null || (str = (String) modifiableExpiredTicketsBanner.getOrDefault(key, "")) == null) ? "" : str;
    }

    @Override // com.disney.wdpro.ticketsandpasses.ui.managers.CouchbaseResourceManager
    @NotNull
    public String getOgaUsageOgaLabel() {
        Object orDefault;
        CommerceTnP.Strings strings;
        Map ogaUsageLabels;
        CommerceTnP commerceTnP = getCommerceTnP();
        if (commerceTnP == null || (strings = commerceTnP.getStrings()) == null || (ogaUsageLabels = strings.getOgaUsageLabels()) == null || (orDefault = ogaUsageLabels.getOrDefault("ogaLabel", "")) == null) {
            orDefault = "";
        }
        String str = (String) orDefault;
        return Intrinsics.areEqual(str, "") ? getEntitlementCarouselString("ogaLabel") : str;
    }

    @Override // com.disney.wdpro.ticketsandpasses.ui.managers.CouchbaseResourceManager
    @NotNull
    public String getOgaUsageProductInstanceLabel(@NotNull String key) {
        CommerceTnP.Strings strings;
        Map ogaUsageLabels;
        Intrinsics.checkNotNullParameter(key, "key");
        CommerceTnP commerceTnP = getCommerceTnP();
        Object obj = (commerceTnP == null || (strings = commerceTnP.getStrings()) == null || (ogaUsageLabels = strings.getOgaUsageLabels()) == null) ? null : ogaUsageLabels.get("productInstances");
        if (obj == null || !(obj instanceof Map)) {
            return "";
        }
        Object obj2 = ((Map) obj).get(key);
        return (String) (obj2 != null ? obj2 : "");
    }

    @Override // com.disney.wdpro.ticketsandpasses.ui.managers.CouchbaseResourceManager
    @NotNull
    public String getOgaUsageSkuLabel(@NotNull String key) {
        CommerceTnP.Strings strings;
        Map ogaUsageLabels;
        Intrinsics.checkNotNullParameter(key, "key");
        CommerceTnP commerceTnP = getCommerceTnP();
        Object obj = (commerceTnP == null || (strings = commerceTnP.getStrings()) == null || (ogaUsageLabels = strings.getOgaUsageLabels()) == null) ? null : ogaUsageLabels.get("skus");
        if (obj == null || !(obj instanceof Map)) {
            return "";
        }
        Object obj2 = ((Map) obj).get(key);
        return (String) (obj2 != null ? obj2 : "");
    }

    @Override // com.disney.wdpro.ticketsandpasses.ui.managers.CouchbaseResourceManager
    @NotNull
    public String getParkReservationsCtaString(@NotNull String category, @NotNull String key) {
        CommerceTnP.Strings strings;
        Map parkReservations;
        Intrinsics.checkNotNullParameter(category, "category");
        Intrinsics.checkNotNullParameter(key, "key");
        CommerceTnP commerceTnP = getCommerceTnP();
        Object obj = (commerceTnP == null || (strings = commerceTnP.getStrings()) == null || (parkReservations = strings.getParkReservations()) == null) ? null : parkReservations.get("categories");
        Map map = obj instanceof Map ? (Map) obj : null;
        if (map == null) {
            return "";
        }
        Object obj2 = map.get(category);
        Map map2 = obj2 instanceof Map ? (Map) obj2 : null;
        if (map2 == null) {
            return "";
        }
        Object obj3 = map2.get("rebook");
        Map map3 = obj3 instanceof Map ? (Map) obj3 : null;
        if (map3 == null) {
            return "";
        }
        Object orDefault = map3.getOrDefault(key, "");
        String str = orDefault instanceof String ? (String) orDefault : null;
        return str == null ? "" : str;
    }

    @Override // com.disney.wdpro.ticketsandpasses.ui.managers.CouchbaseResourceManager
    @NotNull
    public String getParkReservationsImageUrl(@NotNull String key) {
        CommerceTnP.Strings strings;
        Map parkReservations;
        Intrinsics.checkNotNullParameter(key, "key");
        CommerceTnP commerceTnP = getCommerceTnP();
        Object obj = (commerceTnP == null || (strings = commerceTnP.getStrings()) == null || (parkReservations = strings.getParkReservations()) == null) ? null : parkReservations.get("parks");
        Map map = obj instanceof Map ? (Map) obj : null;
        Object orDefault = map != null ? map.getOrDefault(key, "") : null;
        Map map2 = orDefault instanceof Map ? (Map) orDefault : null;
        if (map2 != null) {
            Object obj2 = map2.get("imageUrl");
            Map map3 = obj2 instanceof Map ? (Map) obj2 : null;
            String str = (String) (map3 != null ? map3.getOrDefault("url", "") : null);
            if (str != null) {
                return str;
            }
        }
        return "";
    }

    @Override // com.disney.wdpro.ticketsandpasses.ui.managers.CouchbaseResourceManager
    @NotNull
    public String getParkReservationsParkName(@NotNull String key) {
        String str;
        CommerceTnP.Strings strings;
        Map parkReservations;
        Intrinsics.checkNotNullParameter(key, "key");
        CommerceTnP commerceTnP = getCommerceTnP();
        Object obj = (commerceTnP == null || (strings = commerceTnP.getStrings()) == null || (parkReservations = strings.getParkReservations()) == null) ? null : parkReservations.get("parks");
        Map map = obj instanceof Map ? (Map) obj : null;
        Object orDefault = map != null ? map.getOrDefault(key, "") : null;
        Map map2 = orDefault instanceof Map ? (Map) orDefault : null;
        return (map2 == null || (str = (String) map2.getOrDefault("name", "")) == null) ? "" : str;
    }

    @Override // com.disney.wdpro.ticketsandpasses.ui.managers.CouchbaseResourceManager
    @NotNull
    public String getParkReservationsString(@NotNull String category, @NotNull String key) {
        CommerceTnP.Strings strings;
        Map parkReservations;
        Intrinsics.checkNotNullParameter(category, "category");
        Intrinsics.checkNotNullParameter(key, "key");
        CommerceTnP commerceTnP = getCommerceTnP();
        Object obj = (commerceTnP == null || (strings = commerceTnP.getStrings()) == null || (parkReservations = strings.getParkReservations()) == null) ? null : parkReservations.get("categories");
        Map map = obj instanceof Map ? (Map) obj : null;
        Object obj2 = map != null ? map.get(category) : null;
        Map map2 = obj2 instanceof Map ? (Map) obj2 : null;
        Object orDefault = map2 != null ? map2.getOrDefault(key, "") : null;
        String str = orDefault instanceof String ? (String) orDefault : null;
        return str == null ? "" : str;
    }

    @Override // com.disney.wdpro.ticketsandpasses.ui.managers.CouchbaseResourceManager
    @NotNull
    public String getPassportdetailString(@NotNull String key) {
        CommerceTnP.Strings strings;
        Map passportdetail;
        String str;
        Intrinsics.checkNotNullParameter(key, "key");
        CommerceTnP commerceTnP = getCommerceTnP();
        return (commerceTnP == null || (strings = commerceTnP.getStrings()) == null || (passportdetail = strings.getPassportdetail()) == null || (str = (String) passportdetail.getOrDefault(key, "")) == null) ? "" : str;
    }

    @Override // com.disney.wdpro.ticketsandpasses.ui.managers.CouchbaseResourceManager
    @NotNull
    public String getProductInstanceBottomImage(@NotNull String key) {
        CommerceTnP.Images images;
        CommerceTnP.ImageTypes bottom;
        Map productInstanceUrls;
        CommerceTnP.ImageDescription imageDescription;
        String src;
        Intrinsics.checkNotNullParameter(key, "key");
        CommerceTnP commerceTnP = getCommerceTnP();
        return (commerceTnP == null || (images = commerceTnP.getImages()) == null || (bottom = images.getBottom()) == null || (productInstanceUrls = bottom.getProductInstanceUrls()) == null || (imageDescription = (CommerceTnP.ImageDescription) productInstanceUrls.get(key)) == null || (src = imageDescription.getSrc()) == null) ? "" : src;
    }

    @Override // com.disney.wdpro.ticketsandpasses.ui.managers.CouchbaseResourceManager
    @NotNull
    public String getProductInstanceColor(@NotNull String key) {
        CommerceTnP.Colors colors;
        Map productInstances;
        String str;
        Intrinsics.checkNotNullParameter(key, "key");
        CommerceTnP commerceTnP = getCommerceTnP();
        return (commerceTnP == null || (colors = commerceTnP.getColors()) == null || (productInstances = colors.getProductInstances()) == null || (str = (String) productInstances.getOrDefault(key, "")) == null) ? "" : str;
    }

    @Override // com.disney.wdpro.ticketsandpasses.ui.managers.CouchbaseResourceManager
    @NotNull
    public String getProductInstanceTextColor(@NotNull String key) {
        CommerceTnP.Colors textColors;
        Map productInstances;
        String str;
        Intrinsics.checkNotNullParameter(key, "key");
        CommerceTnP commerceTnP = getCommerceTnP();
        return (commerceTnP == null || (textColors = commerceTnP.getTextColors()) == null || (productInstances = textColors.getProductInstances()) == null || (str = (String) productInstances.getOrDefault(key, "")) == null) ? "" : str;
    }

    @Override // com.disney.wdpro.ticketsandpasses.ui.managers.CouchbaseResourceManager
    @NotNull
    public String getProductInstanceTopImage(@NotNull String key) {
        CommerceTnP.Images images;
        CommerceTnP.ImageTypes top;
        Map productInstanceUrls;
        CommerceTnP.ImageDescription imageDescription;
        String src;
        Intrinsics.checkNotNullParameter(key, "key");
        CommerceTnP commerceTnP = getCommerceTnP();
        return (commerceTnP == null || (images = commerceTnP.getImages()) == null || (top = images.getTop()) == null || (productInstanceUrls = top.getProductInstanceUrls()) == null || (imageDescription = (CommerceTnP.ImageDescription) productInstanceUrls.get(key)) == null || (src = imageDescription.getSrc()) == null) ? "" : src;
    }

    @Override // com.disney.wdpro.ticketsandpasses.ui.managers.CouchbaseResourceManager
    @NotNull
    public String getProductTypeBottomImage(@NotNull String key) {
        CommerceTnP.Images images;
        CommerceTnP.ImageTypes bottom;
        Map productTypeUrls;
        CommerceTnP.ImageDescription imageDescription;
        String src;
        Intrinsics.checkNotNullParameter(key, "key");
        CommerceTnP commerceTnP = getCommerceTnP();
        return (commerceTnP == null || (images = commerceTnP.getImages()) == null || (bottom = images.getBottom()) == null || (productTypeUrls = bottom.getProductTypeUrls()) == null || (imageDescription = (CommerceTnP.ImageDescription) productTypeUrls.get(key)) == null || (src = imageDescription.getSrc()) == null) ? "" : src;
    }

    @Override // com.disney.wdpro.ticketsandpasses.ui.managers.CouchbaseResourceManager
    @NotNull
    public String getProductTypeColor(@NotNull String key) {
        CommerceTnP.Colors colors;
        Map productTypes;
        String str;
        Intrinsics.checkNotNullParameter(key, "key");
        CommerceTnP commerceTnP = getCommerceTnP();
        return (commerceTnP == null || (colors = commerceTnP.getColors()) == null || (productTypes = colors.getProductTypes()) == null || (str = (String) productTypes.getOrDefault(key, "")) == null) ? "" : str;
    }

    @Override // com.disney.wdpro.ticketsandpasses.ui.managers.CouchbaseResourceManager
    @NotNull
    public String getProductTypeTextColor(@NotNull String key) {
        CommerceTnP.Colors textColors;
        Map productTypes;
        String str;
        Intrinsics.checkNotNullParameter(key, "key");
        CommerceTnP commerceTnP = getCommerceTnP();
        return (commerceTnP == null || (textColors = commerceTnP.getTextColors()) == null || (productTypes = textColors.getProductTypes()) == null || (str = (String) productTypes.getOrDefault(key, "")) == null) ? "" : str;
    }

    @Override // com.disney.wdpro.ticketsandpasses.ui.managers.CouchbaseResourceManager
    @NotNull
    public String getProductTypeTopImage(@NotNull String key) {
        CommerceTnP.Images images;
        CommerceTnP.ImageTypes top;
        Map productTypeUrls;
        CommerceTnP.ImageDescription imageDescription;
        String src;
        Intrinsics.checkNotNullParameter(key, "key");
        CommerceTnP commerceTnP = getCommerceTnP();
        return (commerceTnP == null || (images = commerceTnP.getImages()) == null || (top = images.getTop()) == null || (productTypeUrls = top.getProductTypeUrls()) == null || (imageDescription = (CommerceTnP.ImageDescription) productTypeUrls.get(key)) == null || (src = imageDescription.getSrc()) == null) ? "" : src;
    }

    @Override // com.disney.wdpro.ticketsandpasses.ui.managers.CouchbaseResourceManager
    @NotNull
    public String getReassignEntitlementString(@NotNull String key) {
        CommerceTnP.Strings strings;
        Map reassignEntitlement;
        String str;
        Intrinsics.checkNotNullParameter(key, "key");
        CommerceTnP commerceTnP = getCommerceTnP();
        return (commerceTnP == null || (strings = commerceTnP.getStrings()) == null || (reassignEntitlement = strings.getReassignEntitlement()) == null || (str = (String) reassignEntitlement.getOrDefault(key, "")) == null) ? "" : str;
    }

    @Override // com.disney.wdpro.ticketsandpasses.ui.managers.CouchbaseResourceManager
    @NotNull
    public String getReservationsNoBlockoutDatesString(@NotNull String key) {
        CommerceTnP.Strings strings;
        Map noBlockoutDatesOrReservations;
        String str;
        Intrinsics.checkNotNullParameter(key, "key");
        CommerceTnP commerceTnP = getCommerceTnP();
        return (commerceTnP == null || (strings = commerceTnP.getStrings()) == null || (noBlockoutDatesOrReservations = strings.getNoBlockoutDatesOrReservations()) == null || (str = (String) noBlockoutDatesOrReservations.getOrDefault(key, "")) == null) ? "" : str;
    }

    @Override // com.disney.wdpro.ticketsandpasses.ui.managers.CouchbaseResourceManager
    @NotNull
    public String getReservationsString(@NotNull String key) {
        CommerceTnP.Strings strings;
        Map reservations;
        Object orDefault;
        Intrinsics.checkNotNullParameter(key, "key");
        CommerceTnP commerceTnP = getCommerceTnP();
        Object obj = "";
        if (commerceTnP != null && (strings = commerceTnP.getStrings()) != null && (reservations = strings.getReservations()) != null && (orDefault = reservations.getOrDefault(key, "")) != null) {
            obj = orDefault;
        }
        return (String) obj;
    }

    @Override // com.disney.wdpro.ticketsandpasses.ui.managers.CouchbaseResourceManager
    @NotNull
    public String getSkuBottomImage(@NotNull String key) {
        CommerceTnP.Images images;
        CommerceTnP.ImageTypes bottom;
        Map skuUrls;
        CommerceTnP.ImageDescription imageDescription;
        String src;
        Intrinsics.checkNotNullParameter(key, "key");
        CommerceTnP commerceTnP = getCommerceTnP();
        return (commerceTnP == null || (images = commerceTnP.getImages()) == null || (bottom = images.getBottom()) == null || (skuUrls = bottom.getSkuUrls()) == null || (imageDescription = (CommerceTnP.ImageDescription) skuUrls.get(key)) == null || (src = imageDescription.getSrc()) == null) ? "" : src;
    }

    @Override // com.disney.wdpro.ticketsandpasses.ui.managers.CouchbaseResourceManager
    @NotNull
    public String getSkuColor(@NotNull String key) {
        CommerceTnP.Colors colors;
        Map skus;
        String str;
        Intrinsics.checkNotNullParameter(key, "key");
        CommerceTnP commerceTnP = getCommerceTnP();
        return (commerceTnP == null || (colors = commerceTnP.getColors()) == null || (skus = colors.getSkus()) == null || (str = (String) skus.getOrDefault(key, "")) == null) ? "" : str;
    }

    @Override // com.disney.wdpro.ticketsandpasses.ui.managers.CouchbaseResourceManager
    @NotNull
    public String getSkuTextColor(@NotNull String key) {
        CommerceTnP.Colors textColors;
        Map skus;
        String str;
        Intrinsics.checkNotNullParameter(key, "key");
        CommerceTnP commerceTnP = getCommerceTnP();
        return (commerceTnP == null || (textColors = commerceTnP.getTextColors()) == null || (skus = textColors.getSkus()) == null || (str = (String) skus.getOrDefault(key, "")) == null) ? "" : str;
    }

    @Override // com.disney.wdpro.ticketsandpasses.ui.managers.CouchbaseResourceManager
    @NotNull
    public String getSkuTopImage(@NotNull String key) {
        CommerceTnP.Images images;
        CommerceTnP.ImageTypes top;
        Map skuUrls;
        CommerceTnP.ImageDescription imageDescription;
        String src;
        Intrinsics.checkNotNullParameter(key, "key");
        CommerceTnP commerceTnP = getCommerceTnP();
        return (commerceTnP == null || (images = commerceTnP.getImages()) == null || (top = images.getTop()) == null || (skuUrls = top.getSkuUrls()) == null || (imageDescription = (CommerceTnP.ImageDescription) skuUrls.get(key)) == null || (src = imageDescription.getSrc()) == null) ? "" : src;
    }

    @Override // com.disney.wdpro.ticketsandpasses.ui.managers.CouchbaseResourceManager
    @NotNull
    public String getTopNavigationString(@NotNull String key) {
        CommerceTnP.Strings strings;
        Map topNavigation;
        String str;
        Intrinsics.checkNotNullParameter(key, "key");
        CommerceTnP commerceTnP = getCommerceTnP();
        return (commerceTnP == null || (strings = commerceTnP.getStrings()) == null || (topNavigation = strings.getTopNavigation()) == null || (str = (String) topNavigation.getOrDefault(key, "")) == null) ? "" : str;
    }

    @Override // com.disney.wdpro.ticketsandpasses.ui.managers.CouchbaseResourceManager
    @NotNull
    public String getTopNavigationTrayString(@NotNull String key) {
        CommerceTnP.Strings strings;
        Map topNavigationTray;
        String str;
        Intrinsics.checkNotNullParameter(key, "key");
        CommerceTnP commerceTnP = getCommerceTnP();
        return (commerceTnP == null || (strings = commerceTnP.getStrings()) == null || (topNavigationTray = strings.getTopNavigationTray()) == null || (str = (String) topNavigationTray.getOrDefault(key, "")) == null) ? "" : str;
    }

    @Override // com.disney.wdpro.ticketsandpasses.ui.managers.CouchbaseResourceManager
    @NotNull
    public String getWithinValidityWindowColor() {
        CommerceTnP.Colors colors;
        String withinValidityWindow;
        com.disney.wdpro.dash.g commerceTnP = this.commerceTnPRepository.getCommerceTnP();
        Intrinsics.checkNotNullExpressionValue(commerceTnP, "getCommerceTnP(...)");
        CommerceTnP commerceTnP2 = (CommerceTnP) CollectionsKt.firstOrNull(commerceTnP);
        return (commerceTnP2 == null || (colors = commerceTnP2.getColors()) == null || (withinValidityWindow = colors.getWithinValidityWindow()) == null) ? "" : withinValidityWindow;
    }

    @Override // com.disney.wdpro.ticketsandpasses.ui.managers.CouchbaseResourceManager
    @NotNull
    public String getWithinValidityWindowTextColor() {
        CommerceTnP.Colors textColors;
        String withinValidityWindow;
        com.disney.wdpro.dash.g commerceTnP = this.commerceTnPRepository.getCommerceTnP();
        Intrinsics.checkNotNullExpressionValue(commerceTnP, "getCommerceTnP(...)");
        CommerceTnP commerceTnP2 = (CommerceTnP) CollectionsKt.firstOrNull(commerceTnP);
        return (commerceTnP2 == null || (textColors = commerceTnP2.getTextColors()) == null || (withinValidityWindow = textColors.getWithinValidityWindow()) == null) ? "" : withinValidityWindow;
    }

    @Override // com.disney.wdpro.ticketsandpasses.ui.managers.CouchbaseResourceManager
    public boolean isApRenewalsConnectedGuestsEnabled() {
        return this.appVersionUtils.b(getMinAppVersion("apRenewalsConnectedGuests"), false);
    }

    @Override // com.disney.wdpro.ticketsandpasses.ui.managers.CouchbaseResourceManager
    public boolean isBarcodeBelowPoliciesEnabled() {
        return this.appVersionUtils.b(getMinAppVersion("barcodeBelowPolicies"), false);
    }

    @Override // com.disney.wdpro.ticketsandpasses.ui.managers.CouchbaseResourceManager
    public boolean isCertWalletCtaOrModuleEnabled() {
        return this.appVersionUtils.b(getMinAppVersion("certWalletCtaOrModule"), false);
    }

    @Override // com.disney.wdpro.ticketsandpasses.ui.managers.CouchbaseResourceManager
    public boolean isHideMrmForSharedEntitlementsEnabled() {
        return this.appVersionUtils.b(getMinAppVersion("hideMrmForSharedEntitlements"), false);
    }

    @Override // com.disney.wdpro.ticketsandpasses.ui.managers.CouchbaseResourceManager
    public boolean isHideParkReservationsForSharedEntitlementsEnabled() {
        return this.appVersionUtils.b(getMinAppVersion("hideParkReservationsForSharedEntitlements"), false);
    }

    @Override // com.disney.wdpro.ticketsandpasses.ui.managers.CouchbaseResourceManager
    public boolean isMediaReadinessModuleEnabled() {
        return this.appVersionUtils.b(getMinAppVersion("mediaReadinessModule"), false);
    }

    @Override // com.disney.wdpro.ticketsandpasses.ui.managers.CouchbaseResourceManager
    public boolean isStandardizedPolicyFormatEnabled() {
        return this.appVersionUtils.b(getMinAppVersion("standardizedPolicyFormat"), false);
    }

    @Override // com.disney.wdpro.ticketsandpasses.ui.managers.CouchbaseResourceManager
    public boolean isUpgradePassDuringRenewalWindowEnabled() {
        return this.appVersionUtils.b(getMinAppVersion("upgradePassDuringRenewalWindow"), false);
    }

    @Override // com.disney.wdpro.ticketsandpasses.ui.managers.CouchbaseResourceManager
    public boolean isUseCountEnabled() {
        return this.appVersionUtils.b(getMinAppVersion("usedTimesForTnP"), false);
    }
}
