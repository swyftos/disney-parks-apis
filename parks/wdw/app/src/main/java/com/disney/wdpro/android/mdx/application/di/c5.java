package com.disney.wdpro.android.mdx.application.di;

import android.content.Context;
import com.couchbase.lite.internal.core.C4Constants;
import com.disney.id.android.tracker.OneIDTrackerEvent;
import com.disney.wdpro.commerce_hybrid_ui.common.config.CommerceHybridSecretConfig;
import com.disney.wdpro.commerce_hybrid_ui.common.models.CommerceHybridCustomHeader;
import com.disney.wdpro.commerce_hybrid_ui.universal_checkout.config.UnifiedCheckoutSecretConfig;
import com.disney.wdpro.magicble.settings.LocationRegionsSecretConfig;
import com.disney.wdpro.magicble.settings.MbleSecretConfig;
import com.disney.wdpro.mmdp.data.common.MmdpSecretConfig;
import com.disney.wdpro.opp.dine.settings.MooSecretConfig;
import com.disney.wdpro.opp.dine.settings.OppVenueNextSecretConfig;
import com.disney.wdpro.photopasslib.config.PhotoPassSecretConfig;
import com.disney.wdpro.recommender.services.settings.RecommenderSecretConfig;
import com.disney.wdpro.virtualqueue.core.settings.VQSecretConfig;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes32.dex */
@Metadata(d1 = {"\u0000z\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u001f\n\u0002\u0010\b\n\u0002\b\f\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b(\n\u0002\u0018\u0002\n\u0002\b'\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\t\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u00022\u00020\u00022\u00020\u00022\u00020\u00032\u00020\u00042\u00020\u00052\u00020\u00062\u00020\u00072\u00020\b2\u00020\t2\u00020\n2\u00020\u000b2\u00020\f2\u00020\rB\u0017\u0012\u0006\u0010\u000f\u001a\u00020\u000e\u0012\u0006\u0010\u0011\u001a\u00020\u0010¢\u0006\u0004\b\u0012\u0010\u0013R*\u0010\u0016\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u00148\u0016@VX\u0096\u000e¢\u0006\u0012\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019\"\u0004\b\u001a\u0010\u001bR*\u0010\u001c\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u00148\u0016@VX\u0096\u000e¢\u0006\u0012\n\u0004\b\u001c\u0010\u0017\u001a\u0004\b\u001d\u0010\u0019\"\u0004\b\u001e\u0010\u001bR*\u0010\u001f\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u00148\u0016@VX\u0096\u000e¢\u0006\u0012\n\u0004\b\u001f\u0010\u0017\u001a\u0004\b \u0010\u0019\"\u0004\b!\u0010\u001bR*\u0010\"\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u00148\u0016@VX\u0096\u000e¢\u0006\u0012\n\u0004\b\"\u0010\u0017\u001a\u0004\b#\u0010\u0019\"\u0004\b$\u0010\u001bR*\u0010%\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u00148\u0016@VX\u0096\u000e¢\u0006\u0012\n\u0004\b%\u0010\u0017\u001a\u0004\b&\u0010\u0019\"\u0004\b'\u0010\u001bR*\u0010(\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u00148\u0016@VX\u0096\u000e¢\u0006\u0012\n\u0004\b(\u0010\u0017\u001a\u0004\b)\u0010\u0019\"\u0004\b*\u0010\u001bR*\u0010+\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u00148\u0016@VX\u0096\u000e¢\u0006\u0012\n\u0004\b+\u0010\u0017\u001a\u0004\b,\u0010\u0019\"\u0004\b-\u0010\u001bR*\u0010.\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u00148\u0016@VX\u0096\u000e¢\u0006\u0012\n\u0004\b.\u0010\u0017\u001a\u0004\b/\u0010\u0019\"\u0004\b0\u0010\u001bR*\u00101\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u00148\u0016@VX\u0096\u000e¢\u0006\u0012\n\u0004\b1\u0010\u0017\u001a\u0004\b2\u0010\u0019\"\u0004\b3\u0010\u001bR*\u00105\u001a\u0002042\u0006\u0010\u0015\u001a\u0002048\u0016@VX\u0096\u000e¢\u0006\u0012\n\u0004\b5\u00106\u001a\u0004\b7\u00108\"\u0004\b9\u0010:R*\u0010;\u001a\u0002042\u0006\u0010\u0015\u001a\u0002048\u0016@VX\u0096\u000e¢\u0006\u0012\n\u0004\b;\u00106\u001a\u0004\b<\u00108\"\u0004\b=\u0010:R*\u0010>\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u00148\u0016@VX\u0096\u000e¢\u0006\u0012\n\u0004\b>\u0010\u0017\u001a\u0004\b?\u0010\u0019\"\u0004\b@\u0010\u001bR*\u0010B\u001a\u00020A2\u0006\u0010\u0015\u001a\u00020A8\u0016@VX\u0096\u000e¢\u0006\u0012\n\u0004\bB\u0010C\u001a\u0004\bD\u0010E\"\u0004\bF\u0010GR*\u0010I\u001a\u00020H2\u0006\u0010\u0015\u001a\u00020H8\u0016@VX\u0096\u000e¢\u0006\u0012\n\u0004\bI\u0010J\u001a\u0004\bK\u0010L\"\u0004\bM\u0010NR*\u0010O\u001a\u00020H2\u0006\u0010\u0015\u001a\u00020H8\u0016@VX\u0096\u000e¢\u0006\u0012\n\u0004\bO\u0010J\u001a\u0004\bP\u0010L\"\u0004\bQ\u0010NR*\u0010R\u001a\u00020H2\u0006\u0010\u0015\u001a\u00020H8\u0016@VX\u0096\u000e¢\u0006\u0012\n\u0004\bR\u0010J\u001a\u0004\bS\u0010L\"\u0004\bT\u0010NR*\u0010U\u001a\u00020H2\u0006\u0010\u0015\u001a\u00020H8\u0016@VX\u0096\u000e¢\u0006\u0012\n\u0004\bU\u0010J\u001a\u0004\bV\u0010L\"\u0004\bW\u0010NR*\u0010X\u001a\u00020H2\u0006\u0010\u0015\u001a\u00020H8\u0016@VX\u0096\u000e¢\u0006\u0012\n\u0004\bX\u0010J\u001a\u0004\bY\u0010L\"\u0004\bZ\u0010NR*\u0010[\u001a\u00020H2\u0006\u0010\u0015\u001a\u00020H8\u0016@VX\u0096\u000e¢\u0006\u0012\n\u0004\b[\u0010J\u001a\u0004\b\\\u0010L\"\u0004\b]\u0010NR*\u0010^\u001a\u00020H2\u0006\u0010\u0015\u001a\u00020H8\u0016@VX\u0096\u000e¢\u0006\u0012\n\u0004\b^\u0010J\u001a\u0004\b_\u0010L\"\u0004\b`\u0010NR*\u0010a\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u00148\u0016@VX\u0096\u000e¢\u0006\u0012\n\u0004\ba\u0010\u0017\u001a\u0004\ba\u0010\u0019\"\u0004\bb\u0010\u001bR*\u0010c\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u00148\u0016@VX\u0096\u000e¢\u0006\u0012\n\u0004\bc\u0010\u0017\u001a\u0004\bc\u0010\u0019\"\u0004\bd\u0010\u001bR*\u0010e\u001a\u00020H2\u0006\u0010\u0015\u001a\u00020H8\u0016@VX\u0096\u000e¢\u0006\u0012\n\u0004\be\u0010J\u001a\u0004\bf\u0010L\"\u0004\bg\u0010NR*\u0010h\u001a\u00020A2\u0006\u0010\u0015\u001a\u00020A8\u0016@VX\u0096\u000e¢\u0006\u0012\n\u0004\bh\u0010C\u001a\u0004\bi\u0010E\"\u0004\bj\u0010GR*\u0010k\u001a\u00020H2\u0006\u0010\u0015\u001a\u00020H8\u0016@VX\u0096\u000e¢\u0006\u0012\n\u0004\bk\u0010J\u001a\u0004\bl\u0010L\"\u0004\bm\u0010NR*\u0010n\u001a\u00020H2\u0006\u0010\u0015\u001a\u00020H8\u0016@VX\u0096\u000e¢\u0006\u0012\n\u0004\bn\u0010J\u001a\u0004\bo\u0010L\"\u0004\bp\u0010NR*\u0010r\u001a\u00020q2\u0006\u0010\u0015\u001a\u00020q8\u0016@VX\u0096\u000e¢\u0006\u0012\n\u0004\br\u0010s\u001a\u0004\bt\u0010u\"\u0004\bv\u0010wR*\u0010x\u001a\u00020A2\u0006\u0010\u0015\u001a\u00020A8\u0016@VX\u0096\u000e¢\u0006\u0012\n\u0004\bx\u0010C\u001a\u0004\by\u0010E\"\u0004\bz\u0010GR*\u0010{\u001a\u00020H2\u0006\u0010\u0015\u001a\u00020H8\u0016@VX\u0096\u000e¢\u0006\u0012\n\u0004\b{\u0010J\u001a\u0004\b|\u0010L\"\u0004\b}\u0010NR+\u0010~\u001a\u00020H2\u0006\u0010\u0015\u001a\u00020H8\u0016@VX\u0096\u000e¢\u0006\u0013\n\u0004\b~\u0010J\u001a\u0004\b\u007f\u0010L\"\u0005\b\u0080\u0001\u0010NR.\u0010\u0081\u0001\u001a\u00020H2\u0006\u0010\u0015\u001a\u00020H8\u0016@VX\u0096\u000e¢\u0006\u0015\n\u0005\b\u0081\u0001\u0010J\u001a\u0005\b\u0082\u0001\u0010L\"\u0005\b\u0083\u0001\u0010NR.\u0010\u0084\u0001\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u00148\u0016@VX\u0096\u000e¢\u0006\u0015\n\u0005\b\u0084\u0001\u0010\u0017\u001a\u0005\b\u0085\u0001\u0010\u0019\"\u0005\b\u0086\u0001\u0010\u001bR.\u0010\u0087\u0001\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u00148\u0016@VX\u0096\u000e¢\u0006\u0015\n\u0005\b\u0087\u0001\u0010\u0017\u001a\u0005\b\u0088\u0001\u0010\u0019\"\u0005\b\u0089\u0001\u0010\u001bR.\u0010\u008a\u0001\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u00148\u0016@VX\u0096\u000e¢\u0006\u0015\n\u0005\b\u008a\u0001\u0010\u0017\u001a\u0005\b\u008b\u0001\u0010\u0019\"\u0005\b\u008c\u0001\u0010\u001bR.\u0010\u008d\u0001\u001a\u00020H2\u0006\u0010\u0015\u001a\u00020H8\u0016@VX\u0096\u000e¢\u0006\u0015\n\u0005\b\u008d\u0001\u0010J\u001a\u0005\b\u008e\u0001\u0010L\"\u0005\b\u008f\u0001\u0010NR.\u0010\u0090\u0001\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u00148\u0016@VX\u0096\u000e¢\u0006\u0015\n\u0005\b\u0090\u0001\u0010\u0017\u001a\u0005\b\u0091\u0001\u0010\u0019\"\u0005\b\u0092\u0001\u0010\u001bR.\u0010\u0093\u0001\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u00148\u0016@VX\u0096\u000e¢\u0006\u0015\n\u0005\b\u0093\u0001\u0010\u0017\u001a\u0005\b\u0094\u0001\u0010\u0019\"\u0005\b\u0095\u0001\u0010\u001bR2\u0010\u0096\u0001\u001a\u0004\u0018\u00010A2\b\u0010\u0015\u001a\u0004\u0018\u00010A8\u0016@VX\u0096\u000e¢\u0006\u0015\n\u0005\b\u0096\u0001\u0010C\u001a\u0005\b\u0097\u0001\u0010E\"\u0005\b\u0098\u0001\u0010GRA\u0010\u009b\u0001\u001a\n\u0012\u0005\u0012\u00030\u009a\u00010\u0099\u00012\u000e\u0010\u0015\u001a\n\u0012\u0005\u0012\u00030\u009a\u00010\u0099\u00018\u0016@VX\u0096\u000e¢\u0006\u0018\n\u0006\b\u009b\u0001\u0010\u009c\u0001\u001a\u0006\b\u009d\u0001\u0010\u009e\u0001\"\u0006\b\u009f\u0001\u0010 \u0001R\u0016\u0010¢\u0001\u001a\u00020\u00148VX\u0096\u0004¢\u0006\u0007\u001a\u0005\b¡\u0001\u0010\u0019¨\u0006£\u0001"}, d2 = {"Lcom/disney/wdpro/android/mdx/application/di/c5;", "Lcom/disney/wdpro/park/settings/u;", C4Constants.LogDomain.DEFAULT, "Lcom/disney/wdpro/opp/dine/settings/MooSecretConfig;", "Lcom/disney/wdpro/opp/dine/settings/OppVenueNextSecretConfig;", "Lcom/disney/wdpro/magicble/settings/MbleSecretConfig;", "Lcom/disney/wdpro/magicble/settings/LocationRegionsSecretConfig;", "Lcom/disney/wdpro/commerce_hybrid_ui/universal_checkout/config/UnifiedCheckoutSecretConfig;", "Lcom/disney/wdpro/photopasslib/config/PhotoPassSecretConfig;", "Lcom/disney/wdpro/recommender/services/settings/RecommenderSecretConfig;", "Lcom/disney/wdpro/virtualqueue/core/settings/VQSecretConfig;", "Lcom/disney/wdpro/mmdp/data/common/MmdpSecretConfig;", "Ldt/a;", "Lcom/disney/wdpro/commerce_hybrid_ui/common/config/CommerceHybridSecretConfig;", "Landroid/content/Context;", OneIDTrackerEvent.EVENT_PARAM_REPORTING_CONTEXT, "Lcom/disney/wdpro/commons/n;", "parkAppConfiguration", "<init>", "(Landroid/content/Context;Lcom/disney/wdpro/commons/n;)V", C4Constants.LogDomain.DEFAULT, "value", "mooPreviewMenuEnabled", "Z", "getMooPreviewMenuEnabled", "()Z", "setMooPreviewMenuEnabled", "(Z)V", "useSoftLaunchEnabledForItineraryWebApi", "q0", "A0", "useSoftLaunchEnabledForRoomCheckInWebApi", "r0", "B0", "useSoftLaunchEnabledForDineWebApi", "o0", "y0", "useSoftLaunchEnabledForFolioWebApi", "p0", "z0", "env2Enabled", "l0", "u0", "photoPassAbTesting", "n0", "x0", "debugPicasso", "k0", "t0", "debugFragments", "j0", "s0", C4Constants.LogDomain.DEFAULT, "friendsTtl", "I", "m0", "()I", "v0", "(I)V", "oppVnSelectedEnvironmentIndex", "getOppVnSelectedEnvironmentIndex", "setOppVnSelectedEnvironmentIndex", "mooAutomaticEnvironmentSelected", "getMooAutomaticEnvironmentSelected", "setMooAutomaticEnvironmentSelected", C4Constants.LogDomain.DEFAULT, "mooArrivalWindowTimeRange", "Ljava/lang/String;", "getMooArrivalWindowTimeRange", "()Ljava/lang/String;", "setMooArrivalWindowTimeRange", "(Ljava/lang/String;)V", "Lcom/disney/wdpro/commons/settings/f$b;", "magicBleFeatureState", "Lcom/disney/wdpro/commons/settings/f$b;", "getMagicBleFeatureState", "()Lcom/disney/wdpro/commons/settings/f$b;", "setMagicBleFeatureState", "(Lcom/disney/wdpro/commons/settings/f$b;)V", "magicBleAdvertiseOutsideGeofenceState", "getMagicBleAdvertiseOutsideGeofenceState", "setMagicBleAdvertiseOutsideGeofenceState", "unifiedCheckoutTicketSalesState", "getUnifiedCheckoutTicketSalesState", "setUnifiedCheckoutTicketSalesState", "unifiedCheckoutTicketModsState", "getUnifiedCheckoutTicketModsState", "setUnifiedCheckoutTicketModsState", "unifiedCheckoutTicketUpgradesState", "getUnifiedCheckoutTicketUpgradesState", "setUnifiedCheckoutTicketUpgradesState", "unifiedCheckoutSpecialEventsState", "getUnifiedCheckoutSpecialEventsState", "setUnifiedCheckoutSpecialEventsState", "unifiedCheckoutMemoryMakerState", "getUnifiedCheckoutMemoryMakerState", "setUnifiedCheckoutMemoryMakerState", "isUnifiedCheckoutUseMockEnabled", "setUnifiedCheckoutUseMockEnabled", "isUnifiedCheckoutBypassPaymentEnabled", "setUnifiedCheckoutBypassPaymentEnabled", "locationRegionsFeatureState", "getLocationRegionsFeatureState", "setLocationRegionsFeatureState", "locationRegionParentId", "getLocationRegionParentId", "setLocationRegionParentId", "vpwFeatureState", "getVpwFeatureState", "setVpwFeatureState", "detailViewSecureState", "getDetailViewSecureState", "setDetailViewSecureState", "Lyk/a;", "lensesGroupId", "Lyk/a;", "getLensesGroupId", "()Lyk/a;", "setLensesGroupId", "(Lyk/a;)V", "photopassDscribeDoc", "getPhotopassDscribeDoc", "setPhotopassDscribeDoc", "arPlusState", "getArPlusState", "setArPlusState", "arPlusExploreState", "getArPlusExploreState", "setArPlusExploreState", "arPlusUnlockState", "getArPlusUnlockState", "setArPlusUnlockState", "overrideEligibility", "getOverrideEligibility", "setOverrideEligibility", "overrideMagicMobileIsActive", "getOverrideMagicMobileIsActive", "setOverrideMagicMobileIsActive", "overrideThemeVisibility", "getOverrideThemeVisibility", "setOverrideThemeVisibility", "recommenderGenieVASMockDataState", "getRecommenderGenieVASMockDataState", "setRecommenderGenieVASMockDataState", "vqPartyRacEnabled", "getVqPartyRacEnabled", "C0", "overrideHawkeyeEnabled", "d", "w0", "hybridMenuMinAppVersionOverride", "getHybridMenuMinAppVersionOverride", "setHybridMenuMinAppVersionOverride", C4Constants.LogDomain.DEFAULT, "Lcom/disney/wdpro/commerce_hybrid_ui/common/models/CommerceHybridCustomHeader;", "commerceHybridCustomHeaders", "Ljava/util/List;", "getCommerceHybridCustomHeaders", "()Ljava/util/List;", "setCommerceHybridCustomHeaders", "(Ljava/util/List;)V", "D", "tripExploreDefaultEnabled", "wdw-bundle-8.26.1-unsigned_20261022.2_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public final class c5 extends com.disney.wdpro.park.settings.u implements MooSecretConfig, OppVenueNextSecretConfig, MbleSecretConfig, LocationRegionsSecretConfig, UnifiedCheckoutSecretConfig, PhotoPassSecretConfig, RecommenderSecretConfig, VQSecretConfig, MmdpSecretConfig, dt.a, CommerceHybridSecretConfig {

    @NotNull
    private com.disney.wdpro.commons.settings.f.b arPlusExploreState;

    @NotNull
    private com.disney.wdpro.commons.settings.f.b arPlusState;

    @NotNull
    private com.disney.wdpro.commons.settings.f.b arPlusUnlockState;

    @NotNull
    private List<CommerceHybridCustomHeader> commerceHybridCustomHeaders;
    private boolean debugFragments;
    private boolean debugPicasso;

    @NotNull
    private com.disney.wdpro.commons.settings.f.b detailViewSecureState;
    private boolean env2Enabled;
    private int friendsTtl;

    @Nullable
    private String hybridMenuMinAppVersionOverride;
    private boolean isUnifiedCheckoutBypassPaymentEnabled;
    private boolean isUnifiedCheckoutUseMockEnabled;

    @NotNull
    private yk.a lensesGroupId;

    @NotNull
    private String locationRegionParentId;

    @NotNull
    private com.disney.wdpro.commons.settings.f.b locationRegionsFeatureState;

    @NotNull
    private com.disney.wdpro.commons.settings.f.b magicBleAdvertiseOutsideGeofenceState;

    @NotNull
    private com.disney.wdpro.commons.settings.f.b magicBleFeatureState;

    @NotNull
    private String mooArrivalWindowTimeRange;
    private boolean mooAutomaticEnvironmentSelected;
    private boolean mooPreviewMenuEnabled;
    private int oppVnSelectedEnvironmentIndex;
    private boolean overrideEligibility;
    private boolean overrideHawkeyeEnabled;
    private boolean overrideMagicMobileIsActive;
    private boolean overrideThemeVisibility;
    private boolean photoPassAbTesting;

    @NotNull
    private String photopassDscribeDoc;

    @NotNull
    private com.disney.wdpro.commons.settings.f.b recommenderGenieVASMockDataState;

    @NotNull
    private com.disney.wdpro.commons.settings.f.b unifiedCheckoutMemoryMakerState;

    @NotNull
    private com.disney.wdpro.commons.settings.f.b unifiedCheckoutSpecialEventsState;

    @NotNull
    private com.disney.wdpro.commons.settings.f.b unifiedCheckoutTicketModsState;

    @NotNull
    private com.disney.wdpro.commons.settings.f.b unifiedCheckoutTicketSalesState;

    @NotNull
    private com.disney.wdpro.commons.settings.f.b unifiedCheckoutTicketUpgradesState;
    private boolean useSoftLaunchEnabledForDineWebApi;
    private boolean useSoftLaunchEnabledForFolioWebApi;
    private boolean useSoftLaunchEnabledForItineraryWebApi;
    private boolean useSoftLaunchEnabledForRoomCheckInWebApi;

    @NotNull
    private com.disney.wdpro.commons.settings.f.b vpwFeatureState;
    private boolean vqPartyRacEnabled;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c5(@NotNull Context context, @NotNull com.disney.wdpro.commons.n nVar) {
        super(context, nVar);
        Intrinsics.checkNotNullParameter(context, OneIDTrackerEvent.EVENT_PARAM_REPORTING_CONTEXT);
        Intrinsics.checkNotNullParameter(nVar, "parkAppConfiguration");
        this.friendsTtl = (int) com.disney.wdpro.commons.x.N(5);
        this.mooAutomaticEnvironmentSelected = true;
        this.mooArrivalWindowTimeRange = C4Constants.LogDomain.DEFAULT;
        com.disney.wdpro.commons.settings.f.b bVar = com.disney.wdpro.commons.settings.f.b.REMOTE_CONFIG;
        this.magicBleFeatureState = bVar;
        this.magicBleAdvertiseOutsideGeofenceState = bVar;
        this.unifiedCheckoutTicketSalesState = bVar;
        this.unifiedCheckoutTicketModsState = bVar;
        this.unifiedCheckoutTicketUpgradesState = bVar;
        this.unifiedCheckoutSpecialEventsState = bVar;
        this.unifiedCheckoutMemoryMakerState = bVar;
        this.locationRegionsFeatureState = bVar;
        this.locationRegionParentId = "walt-disney-world";
        this.vpwFeatureState = bVar;
        this.detailViewSecureState = bVar;
        this.lensesGroupId = !nVar.j() ? yk.a.PRE_PROD_LENS_GROUP : yk.a.PROD_LENS_GROUP;
        this.photopassDscribeDoc = "FORMAL_DSCRIBE";
        this.arPlusState = bVar;
        this.arPlusExploreState = bVar;
        this.arPlusUnlockState = bVar;
        this.recommenderGenieVASMockDataState = bVar;
        this.hybridMenuMinAppVersionOverride = C4Constants.LogDomain.DEFAULT;
        this.commerceHybridCustomHeaders = CollectionsKt.emptyList();
    }

    public void A0(boolean z) {
        this.useSoftLaunchEnabledForItineraryWebApi = z;
        com.disney.wdpro.commons.settings.f.save$default(this, false, 1, (Object) null);
    }

    public void B0(boolean z) {
        this.useSoftLaunchEnabledForRoomCheckInWebApi = z;
        com.disney.wdpro.commons.settings.f.save$default(this, false, 1, (Object) null);
    }

    public void C0(boolean z) {
        this.vqPartyRacEnabled = z;
        com.disney.wdpro.commons.settings.f.save$default(this, false, 1, (Object) null);
    }

    public boolean D() {
        return false;
    }

    /* JADX INFO: renamed from: d, reason: from getter */
    public boolean getOverrideHawkeyeEnabled() {
        return this.overrideHawkeyeEnabled;
    }

    @NotNull
    public com.disney.wdpro.commons.settings.f.b getArPlusExploreState() {
        return this.arPlusExploreState;
    }

    @NotNull
    public com.disney.wdpro.commons.settings.f.b getArPlusState() {
        return this.arPlusState;
    }

    @NotNull
    public com.disney.wdpro.commons.settings.f.b getArPlusUnlockState() {
        return this.arPlusUnlockState;
    }

    @NotNull
    public List<CommerceHybridCustomHeader> getCommerceHybridCustomHeaders() {
        return this.commerceHybridCustomHeaders;
    }

    @NotNull
    public com.disney.wdpro.commons.settings.f.b getDetailViewSecureState() {
        return this.detailViewSecureState;
    }

    @Nullable
    public String getHybridMenuMinAppVersionOverride() {
        return this.hybridMenuMinAppVersionOverride;
    }

    @NotNull
    public yk.a getLensesGroupId() {
        return this.lensesGroupId;
    }

    @NotNull
    public String getLocationRegionParentId() {
        return this.locationRegionParentId;
    }

    @NotNull
    public com.disney.wdpro.commons.settings.f.b getLocationRegionsFeatureState() {
        return this.locationRegionsFeatureState;
    }

    @NotNull
    public com.disney.wdpro.commons.settings.f.b getMagicBleAdvertiseOutsideGeofenceState() {
        return this.magicBleAdvertiseOutsideGeofenceState;
    }

    @NotNull
    public com.disney.wdpro.commons.settings.f.b getMagicBleFeatureState() {
        return this.magicBleFeatureState;
    }

    @NotNull
    public String getMooArrivalWindowTimeRange() {
        return this.mooArrivalWindowTimeRange;
    }

    public boolean getMooAutomaticEnvironmentSelected() {
        return this.mooAutomaticEnvironmentSelected;
    }

    public boolean getMooPreviewMenuEnabled() {
        return this.mooPreviewMenuEnabled;
    }

    public int getOppVnSelectedEnvironmentIndex() {
        return this.oppVnSelectedEnvironmentIndex;
    }

    public boolean getOverrideEligibility() {
        return this.overrideEligibility;
    }

    public boolean getOverrideMagicMobileIsActive() {
        return this.overrideMagicMobileIsActive;
    }

    public boolean getOverrideThemeVisibility() {
        return this.overrideThemeVisibility;
    }

    @NotNull
    public String getPhotopassDscribeDoc() {
        return this.photopassDscribeDoc;
    }

    @NotNull
    public com.disney.wdpro.commons.settings.f.b getRecommenderGenieVASMockDataState() {
        return this.recommenderGenieVASMockDataState;
    }

    @NotNull
    public com.disney.wdpro.commons.settings.f.b getUnifiedCheckoutMemoryMakerState() {
        return this.unifiedCheckoutMemoryMakerState;
    }

    @NotNull
    public com.disney.wdpro.commons.settings.f.b getUnifiedCheckoutSpecialEventsState() {
        return this.unifiedCheckoutSpecialEventsState;
    }

    @NotNull
    public com.disney.wdpro.commons.settings.f.b getUnifiedCheckoutTicketModsState() {
        return this.unifiedCheckoutTicketModsState;
    }

    @NotNull
    public com.disney.wdpro.commons.settings.f.b getUnifiedCheckoutTicketSalesState() {
        return this.unifiedCheckoutTicketSalesState;
    }

    @NotNull
    public com.disney.wdpro.commons.settings.f.b getUnifiedCheckoutTicketUpgradesState() {
        return this.unifiedCheckoutTicketUpgradesState;
    }

    @NotNull
    public com.disney.wdpro.commons.settings.f.b getVpwFeatureState() {
        return this.vpwFeatureState;
    }

    public boolean getVqPartyRacEnabled() {
        return this.vqPartyRacEnabled;
    }

    /* JADX INFO: renamed from: isUnifiedCheckoutBypassPaymentEnabled, reason: from getter */
    public boolean getIsUnifiedCheckoutBypassPaymentEnabled() {
        return this.isUnifiedCheckoutBypassPaymentEnabled;
    }

    /* JADX INFO: renamed from: isUnifiedCheckoutUseMockEnabled, reason: from getter */
    public boolean getIsUnifiedCheckoutUseMockEnabled() {
        return this.isUnifiedCheckoutUseMockEnabled;
    }

    /* JADX INFO: renamed from: j0, reason: from getter */
    public boolean getDebugFragments() {
        return this.debugFragments;
    }

    /* JADX INFO: renamed from: k0, reason: from getter */
    public boolean getDebugPicasso() {
        return this.debugPicasso;
    }

    /* JADX INFO: renamed from: l0, reason: from getter */
    public boolean getEnv2Enabled() {
        return this.env2Enabled;
    }

    /* JADX INFO: renamed from: m0, reason: from getter */
    public int getFriendsTtl() {
        return this.friendsTtl;
    }

    /* JADX INFO: renamed from: n0, reason: from getter */
    public boolean getPhotoPassAbTesting() {
        return this.photoPassAbTesting;
    }

    /* JADX INFO: renamed from: o0, reason: from getter */
    public boolean getUseSoftLaunchEnabledForDineWebApi() {
        return this.useSoftLaunchEnabledForDineWebApi;
    }

    /* JADX INFO: renamed from: p0, reason: from getter */
    public boolean getUseSoftLaunchEnabledForFolioWebApi() {
        return this.useSoftLaunchEnabledForFolioWebApi;
    }

    /* JADX INFO: renamed from: q0, reason: from getter */
    public boolean getUseSoftLaunchEnabledForItineraryWebApi() {
        return this.useSoftLaunchEnabledForItineraryWebApi;
    }

    /* JADX INFO: renamed from: r0, reason: from getter */
    public boolean getUseSoftLaunchEnabledForRoomCheckInWebApi() {
        return this.useSoftLaunchEnabledForRoomCheckInWebApi;
    }

    public void s0(boolean z) {
        this.debugFragments = z;
        com.disney.wdpro.commons.settings.f.save$default(this, false, 1, (Object) null);
    }

    public void setArPlusExploreState(@NotNull com.disney.wdpro.commons.settings.f.b bVar) {
        Intrinsics.checkNotNullParameter(bVar, "value");
        this.arPlusExploreState = bVar;
        com.disney.wdpro.commons.settings.f.save$default(this, false, 1, (Object) null);
    }

    public void setArPlusState(@NotNull com.disney.wdpro.commons.settings.f.b bVar) {
        Intrinsics.checkNotNullParameter(bVar, "value");
        this.arPlusState = bVar;
        com.disney.wdpro.commons.settings.f.save$default(this, false, 1, (Object) null);
    }

    public void setArPlusUnlockState(@NotNull com.disney.wdpro.commons.settings.f.b bVar) {
        Intrinsics.checkNotNullParameter(bVar, "value");
        this.arPlusUnlockState = bVar;
        com.disney.wdpro.commons.settings.f.save$default(this, false, 1, (Object) null);
    }

    public void setCommerceHybridCustomHeaders(@NotNull List<CommerceHybridCustomHeader> list) {
        Intrinsics.checkNotNullParameter(list, "value");
        this.commerceHybridCustomHeaders = list;
        com.disney.wdpro.commons.settings.f.save$default(this, false, 1, (Object) null);
    }

    public void setDetailViewSecureState(@NotNull com.disney.wdpro.commons.settings.f.b bVar) {
        Intrinsics.checkNotNullParameter(bVar, "value");
        this.detailViewSecureState = bVar;
        com.disney.wdpro.commons.settings.f.save$default(this, false, 1, (Object) null);
    }

    public void setHybridMenuMinAppVersionOverride(@Nullable String str) {
        this.hybridMenuMinAppVersionOverride = str;
        com.disney.wdpro.commons.settings.f.save$default(this, false, 1, (Object) null);
    }

    public void setLensesGroupId(@NotNull yk.a aVar) {
        Intrinsics.checkNotNullParameter(aVar, "value");
        this.lensesGroupId = aVar;
        com.disney.wdpro.commons.settings.f.save$default(this, false, 1, (Object) null);
    }

    public void setLocationRegionParentId(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "value");
        this.locationRegionParentId = str;
        com.disney.wdpro.commons.settings.f.save$default(this, false, 1, (Object) null);
    }

    public void setLocationRegionsFeatureState(@NotNull com.disney.wdpro.commons.settings.f.b bVar) {
        Intrinsics.checkNotNullParameter(bVar, "value");
        this.locationRegionsFeatureState = bVar;
        com.disney.wdpro.commons.settings.f.save$default(this, false, 1, (Object) null);
    }

    public void setMagicBleAdvertiseOutsideGeofenceState(@NotNull com.disney.wdpro.commons.settings.f.b bVar) {
        Intrinsics.checkNotNullParameter(bVar, "value");
        this.magicBleAdvertiseOutsideGeofenceState = bVar;
        com.disney.wdpro.commons.settings.f.save$default(this, false, 1, (Object) null);
    }

    public void setMagicBleFeatureState(@NotNull com.disney.wdpro.commons.settings.f.b bVar) {
        Intrinsics.checkNotNullParameter(bVar, "value");
        this.magicBleFeatureState = bVar;
        com.disney.wdpro.commons.settings.f.save$default(this, false, 1, (Object) null);
    }

    public void setMooArrivalWindowTimeRange(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "value");
        this.mooArrivalWindowTimeRange = str;
        com.disney.wdpro.commons.settings.f.save$default(this, false, 1, (Object) null);
    }

    public void setMooAutomaticEnvironmentSelected(boolean z) {
        this.mooAutomaticEnvironmentSelected = z;
        com.disney.wdpro.commons.settings.f.save$default(this, false, 1, (Object) null);
    }

    public void setMooPreviewMenuEnabled(boolean z) {
        this.mooPreviewMenuEnabled = z;
        com.disney.wdpro.commons.settings.f.save$default(this, false, 1, (Object) null);
    }

    public void setOppVnSelectedEnvironmentIndex(int i) {
        this.oppVnSelectedEnvironmentIndex = i;
        com.disney.wdpro.commons.settings.f.save$default(this, false, 1, (Object) null);
    }

    public void setOverrideEligibility(boolean z) {
        this.overrideEligibility = z;
        com.disney.wdpro.commons.settings.f.save$default(this, false, 1, (Object) null);
    }

    public void setOverrideMagicMobileIsActive(boolean z) {
        this.overrideMagicMobileIsActive = z;
        com.disney.wdpro.commons.settings.f.save$default(this, false, 1, (Object) null);
    }

    public void setOverrideThemeVisibility(boolean z) {
        this.overrideThemeVisibility = z;
        com.disney.wdpro.commons.settings.f.save$default(this, false, 1, (Object) null);
    }

    public void setPhotopassDscribeDoc(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "value");
        this.photopassDscribeDoc = str;
        com.disney.wdpro.commons.settings.f.save$default(this, false, 1, (Object) null);
    }

    public void setRecommenderGenieVASMockDataState(@NotNull com.disney.wdpro.commons.settings.f.b bVar) {
        Intrinsics.checkNotNullParameter(bVar, "value");
        this.recommenderGenieVASMockDataState = bVar;
        com.disney.wdpro.commons.settings.f.save$default(this, false, 1, (Object) null);
    }

    public void setUnifiedCheckoutBypassPaymentEnabled(boolean z) {
        this.isUnifiedCheckoutBypassPaymentEnabled = z;
        com.disney.wdpro.commons.settings.f.save$default(this, false, 1, (Object) null);
    }

    public void setUnifiedCheckoutMemoryMakerState(@NotNull com.disney.wdpro.commons.settings.f.b bVar) {
        Intrinsics.checkNotNullParameter(bVar, "value");
        this.unifiedCheckoutMemoryMakerState = bVar;
        com.disney.wdpro.commons.settings.f.save$default(this, false, 1, (Object) null);
    }

    public void setUnifiedCheckoutSpecialEventsState(@NotNull com.disney.wdpro.commons.settings.f.b bVar) {
        Intrinsics.checkNotNullParameter(bVar, "value");
        this.unifiedCheckoutSpecialEventsState = bVar;
        com.disney.wdpro.commons.settings.f.save$default(this, false, 1, (Object) null);
    }

    public void setUnifiedCheckoutTicketModsState(@NotNull com.disney.wdpro.commons.settings.f.b bVar) {
        Intrinsics.checkNotNullParameter(bVar, "value");
        this.unifiedCheckoutTicketModsState = bVar;
        com.disney.wdpro.commons.settings.f.save$default(this, false, 1, (Object) null);
    }

    public void setUnifiedCheckoutTicketSalesState(@NotNull com.disney.wdpro.commons.settings.f.b bVar) {
        Intrinsics.checkNotNullParameter(bVar, "value");
        this.unifiedCheckoutTicketSalesState = bVar;
        com.disney.wdpro.commons.settings.f.save$default(this, false, 1, (Object) null);
    }

    public void setUnifiedCheckoutTicketUpgradesState(@NotNull com.disney.wdpro.commons.settings.f.b bVar) {
        Intrinsics.checkNotNullParameter(bVar, "value");
        this.unifiedCheckoutTicketUpgradesState = bVar;
        com.disney.wdpro.commons.settings.f.save$default(this, false, 1, (Object) null);
    }

    public void setUnifiedCheckoutUseMockEnabled(boolean z) {
        this.isUnifiedCheckoutUseMockEnabled = z;
        com.disney.wdpro.commons.settings.f.save$default(this, false, 1, (Object) null);
    }

    public void setVpwFeatureState(@NotNull com.disney.wdpro.commons.settings.f.b bVar) {
        Intrinsics.checkNotNullParameter(bVar, "value");
        this.vpwFeatureState = bVar;
        com.disney.wdpro.commons.settings.f.save$default(this, false, 1, (Object) null);
    }

    public void t0(boolean z) {
        this.debugPicasso = z;
        com.disney.wdpro.commons.settings.f.save$default(this, false, 1, (Object) null);
    }

    public void u0(boolean z) {
        this.env2Enabled = z;
        com.disney.wdpro.commons.settings.f.save$default(this, false, 1, (Object) null);
    }

    public void v0(int i) {
        this.friendsTtl = (int) com.disney.wdpro.commons.x.N(i);
        com.disney.wdpro.commons.settings.f.save$default(this, false, 1, (Object) null);
    }

    public void w0(boolean z) {
        this.overrideHawkeyeEnabled = z;
        com.disney.wdpro.commons.settings.f.save$default(this, false, 1, (Object) null);
    }

    public void x0(boolean z) {
        this.photoPassAbTesting = z;
        com.disney.wdpro.commons.settings.f.save$default(this, false, 1, (Object) null);
    }

    public void y0(boolean z) {
        this.useSoftLaunchEnabledForDineWebApi = z;
        com.disney.wdpro.commons.settings.f.save$default(this, false, 1, (Object) null);
    }

    public void z0(boolean z) {
        this.useSoftLaunchEnabledForFolioWebApi = z;
        com.disney.wdpro.commons.settings.f.save$default(this, false, 1, (Object) null);
    }
}
