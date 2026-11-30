package com.disney.wdpro.dlr.settings;

import android.content.Context;
import com.disney.wdpro.commerce_hybrid_ui.common.config.CommerceHybridSecretConfig;
import com.disney.wdpro.commerce_hybrid_ui.common.models.CommerceHybridCustomHeader;
import com.disney.wdpro.commerce_hybrid_ui.universal_checkout.config.UnifiedCheckoutSecretConfig;
import com.disney.wdpro.magicble.settings.LocationRegionsSecretConfig;
import com.disney.wdpro.magicble.settings.MbleSecretConfig;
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

/* JADX INFO: loaded from: dlr-dex\classes33.dex */
@Metadata(d1 = {"\u0000r\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b%\n\u0002\u0018\u0002\n\u0002\b\u001e\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u00032\u00020\u00042\u00020\u00052\u00020\u00062\u00020\u00072\u00020\b2\u00020\t2\u00020\n2\u00020\u000bB\u0017\u0012\u0006\u0010\r\u001a\u00020\f\u0012\u0006\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b\u0010\u0010\u0011R*\u0010\u0014\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u00128\u0016@VX\u0096\u000e¢\u0006\u0012\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017\"\u0004\b\u0018\u0010\u0019R*\u0010\u001b\u001a\u00020\u001a2\u0006\u0010\u0013\u001a\u00020\u001a8\u0016@VX\u0096\u000e¢\u0006\u0012\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001d\u0010\u001e\"\u0004\b\u001f\u0010 R*\u0010\"\u001a\u00020!2\u0006\u0010\u0013\u001a\u00020!8\u0016@VX\u0096\u000e¢\u0006\u0012\n\u0004\b\"\u0010#\u001a\u0004\b$\u0010%\"\u0004\b&\u0010'R*\u0010(\u001a\u00020\u001a2\u0006\u0010\u0013\u001a\u00020\u001a8\u0016@VX\u0096\u000e¢\u0006\u0012\n\u0004\b(\u0010\u001c\u001a\u0004\b)\u0010\u001e\"\u0004\b*\u0010 R.\u0010+\u001a\u0004\u0018\u00010\u00122\b\u0010\u0013\u001a\u0004\u0018\u00010\u00128\u0016@VX\u0096\u000e¢\u0006\u0012\n\u0004\b+\u0010\u0015\u001a\u0004\b,\u0010\u0017\"\u0004\b-\u0010\u0019R*\u0010/\u001a\u00020.2\u0006\u0010\u0013\u001a\u00020.8\u0016@VX\u0096\u000e¢\u0006\u0012\n\u0004\b/\u00100\u001a\u0004\b1\u00102\"\u0004\b3\u00104R*\u00105\u001a\u00020.2\u0006\u0010\u0013\u001a\u00020.8\u0016@VX\u0096\u000e¢\u0006\u0012\n\u0004\b5\u00100\u001a\u0004\b6\u00102\"\u0004\b7\u00104R*\u00108\u001a\u00020.2\u0006\u0010\u0013\u001a\u00020.8\u0016@VX\u0096\u000e¢\u0006\u0012\n\u0004\b8\u00100\u001a\u0004\b9\u00102\"\u0004\b:\u00104R*\u0010;\u001a\u00020.2\u0006\u0010\u0013\u001a\u00020.8\u0016@VX\u0096\u000e¢\u0006\u0012\n\u0004\b;\u00100\u001a\u0004\b<\u00102\"\u0004\b=\u00104R*\u0010>\u001a\u00020.2\u0006\u0010\u0013\u001a\u00020.8\u0016@VX\u0096\u000e¢\u0006\u0012\n\u0004\b>\u00100\u001a\u0004\b?\u00102\"\u0004\b@\u00104R*\u0010A\u001a\u00020.2\u0006\u0010\u0013\u001a\u00020.8\u0016@VX\u0096\u000e¢\u0006\u0012\n\u0004\bA\u00100\u001a\u0004\bB\u00102\"\u0004\bC\u00104R*\u0010D\u001a\u00020.2\u0006\u0010\u0013\u001a\u00020.8\u0016@VX\u0096\u000e¢\u0006\u0012\n\u0004\bD\u00100\u001a\u0004\bE\u00102\"\u0004\bF\u00104R*\u0010G\u001a\u00020\u001a2\u0006\u0010\u0013\u001a\u00020\u001a8\u0016@VX\u0096\u000e¢\u0006\u0012\n\u0004\bG\u0010\u001c\u001a\u0004\bG\u0010\u001e\"\u0004\bH\u0010 R*\u0010I\u001a\u00020\u001a2\u0006\u0010\u0013\u001a\u00020\u001a8\u0016@VX\u0096\u000e¢\u0006\u0012\n\u0004\bI\u0010\u001c\u001a\u0004\bI\u0010\u001e\"\u0004\bJ\u0010 R*\u0010K\u001a\u00020.2\u0006\u0010\u0013\u001a\u00020.8\u0016@VX\u0096\u000e¢\u0006\u0012\n\u0004\bK\u00100\u001a\u0004\bL\u00102\"\u0004\bM\u00104R*\u0010N\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u00128\u0016@VX\u0096\u000e¢\u0006\u0012\n\u0004\bN\u0010\u0015\u001a\u0004\bO\u0010\u0017\"\u0004\bP\u0010\u0019R*\u0010Q\u001a\u00020.2\u0006\u0010\u0013\u001a\u00020.8\u0016@VX\u0096\u000e¢\u0006\u0012\n\u0004\bQ\u00100\u001a\u0004\bR\u00102\"\u0004\bS\u00104R*\u0010U\u001a\u00020T2\u0006\u0010\u0013\u001a\u00020T8\u0016@VX\u0096\u000e¢\u0006\u0012\n\u0004\bU\u0010V\u001a\u0004\bW\u0010X\"\u0004\bY\u0010ZR*\u0010[\u001a\u00020.2\u0006\u0010\u0013\u001a\u00020.8\u0016@VX\u0096\u000e¢\u0006\u0012\n\u0004\b[\u00100\u001a\u0004\b\\\u00102\"\u0004\b]\u00104R*\u0010^\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u00128\u0016@VX\u0096\u000e¢\u0006\u0012\n\u0004\b^\u0010\u0015\u001a\u0004\b_\u0010\u0017\"\u0004\b`\u0010\u0019R*\u0010a\u001a\u00020.2\u0006\u0010\u0013\u001a\u00020.8\u0016@VX\u0096\u000e¢\u0006\u0012\n\u0004\ba\u00100\u001a\u0004\bb\u00102\"\u0004\bc\u00104R*\u0010d\u001a\u00020.2\u0006\u0010\u0013\u001a\u00020.8\u0016@VX\u0096\u000e¢\u0006\u0012\n\u0004\bd\u00100\u001a\u0004\be\u00102\"\u0004\bf\u00104R*\u0010g\u001a\u00020.2\u0006\u0010\u0013\u001a\u00020.8\u0016@VX\u0096\u000e¢\u0006\u0012\n\u0004\bg\u00100\u001a\u0004\bh\u00102\"\u0004\bi\u00104R*\u0010j\u001a\u00020.2\u0006\u0010\u0013\u001a\u00020.8\u0016@VX\u0096\u000e¢\u0006\u0012\n\u0004\bj\u00100\u001a\u0004\bk\u00102\"\u0004\bl\u00104R*\u0010m\u001a\u00020\u001a2\u0006\u0010\u0013\u001a\u00020\u001a8\u0016@VX\u0096\u000e¢\u0006\u0012\n\u0004\bm\u0010\u001c\u001a\u0004\bn\u0010\u001e\"\u0004\bo\u0010 R*\u0010p\u001a\u00020\u001a2\u0006\u0010\u0013\u001a\u00020\u001a8\u0016@VX\u0096\u000e¢\u0006\u0012\n\u0004\bp\u0010\u001c\u001a\u0004\bq\u0010\u001e\"\u0004\br\u0010 R6\u0010u\u001a\b\u0012\u0004\u0012\u00020t0s2\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020t0s8\u0016@VX\u0096\u000e¢\u0006\u0012\n\u0004\bu\u0010v\u001a\u0004\bw\u0010x\"\u0004\by\u0010z¨\u0006{"}, d2 = {"Lcom/disney/wdpro/dlr/settings/DLRSecretConfig;", "Lcom/disney/wdpro/park/settings/u;", "Lcom/disney/wdpro/opp/dine/settings/MooSecretConfig;", "Lcom/disney/wdpro/opp/dine/settings/OppVenueNextSecretConfig;", "Lcom/disney/wdpro/magicble/settings/MbleSecretConfig;", "Lcom/disney/wdpro/magicble/settings/LocationRegionsSecretConfig;", "Lcom/disney/wdpro/commerce_hybrid_ui/universal_checkout/config/UnifiedCheckoutSecretConfig;", "Lcom/disney/wdpro/recommender/services/settings/RecommenderSecretConfig;", "Lcom/disney/wdpro/virtualqueue/core/settings/VQSecretConfig;", "Lcom/disney/wdpro/photopasslib/config/PhotoPassSecretConfig;", "Lqs/a;", "Lcom/disney/wdpro/commerce_hybrid_ui/common/config/CommerceHybridSecretConfig;", "Landroid/content/Context;", "context", "Lcom/disney/wdpro/commons/n;", "parkAppConfiguration", "<init>", "(Landroid/content/Context;Lcom/disney/wdpro/commons/n;)V", "", "value", "mooArrivalWindowTimeRange", "Ljava/lang/String;", "getMooArrivalWindowTimeRange", "()Ljava/lang/String;", "setMooArrivalWindowTimeRange", "(Ljava/lang/String;)V", "", "mooPreviewMenuEnabled", "Z", "getMooPreviewMenuEnabled", "()Z", "setMooPreviewMenuEnabled", "(Z)V", "", "oppVnSelectedEnvironmentIndex", "I", "getOppVnSelectedEnvironmentIndex", "()I", "setOppVnSelectedEnvironmentIndex", "(I)V", "mooAutomaticEnvironmentSelected", "getMooAutomaticEnvironmentSelected", "setMooAutomaticEnvironmentSelected", "hybridMenuMinAppVersionOverride", "getHybridMenuMinAppVersionOverride", "setHybridMenuMinAppVersionOverride", "Lcom/disney/wdpro/commons/settings/f$b;", "magicBleFeatureState", "Lcom/disney/wdpro/commons/settings/f$b;", "getMagicBleFeatureState", "()Lcom/disney/wdpro/commons/settings/f$b;", "setMagicBleFeatureState", "(Lcom/disney/wdpro/commons/settings/f$b;)V", "magicBleAdvertiseOutsideGeofenceState", "getMagicBleAdvertiseOutsideGeofenceState", "setMagicBleAdvertiseOutsideGeofenceState", "unifiedCheckoutTicketSalesState", "getUnifiedCheckoutTicketSalesState", "setUnifiedCheckoutTicketSalesState", "unifiedCheckoutTicketModsState", "getUnifiedCheckoutTicketModsState", "setUnifiedCheckoutTicketModsState", "unifiedCheckoutTicketUpgradesState", "getUnifiedCheckoutTicketUpgradesState", "setUnifiedCheckoutTicketUpgradesState", "unifiedCheckoutSpecialEventsState", "getUnifiedCheckoutSpecialEventsState", "setUnifiedCheckoutSpecialEventsState", "unifiedCheckoutMemoryMakerState", "getUnifiedCheckoutMemoryMakerState", "setUnifiedCheckoutMemoryMakerState", "isUnifiedCheckoutUseMockEnabled", "setUnifiedCheckoutUseMockEnabled", "isUnifiedCheckoutBypassPaymentEnabled", "setUnifiedCheckoutBypassPaymentEnabled", "locationRegionsFeatureState", "getLocationRegionsFeatureState", "setLocationRegionsFeatureState", "locationRegionParentId", "getLocationRegionParentId", "setLocationRegionParentId", "vpwFeatureState", "getVpwFeatureState", "setVpwFeatureState", "Lxk/a;", "lensesGroupId", "Lxk/a;", "getLensesGroupId", "()Lxk/a;", "setLensesGroupId", "(Lxk/a;)V", "arPlusState", "getArPlusState", "setArPlusState", "photopassDscribeDoc", "getPhotopassDscribeDoc", "setPhotopassDscribeDoc", "arPlusExploreState", "getArPlusExploreState", "setArPlusExploreState", "arPlusUnlockState", "getArPlusUnlockState", "setArPlusUnlockState", "detailViewSecureState", "getDetailViewSecureState", "setDetailViewSecureState", "recommenderGenieVASMockDataState", "getRecommenderGenieVASMockDataState", "setRecommenderGenieVASMockDataState", "vqPartyRacEnabled", "getVqPartyRacEnabled", "setVqPartyRacEnabled", "overrideHawkeyeEnabled", "getOverrideHawkeyeEnabled", "setOverrideHawkeyeEnabled", "", "Lcom/disney/wdpro/commerce_hybrid_ui/common/models/CommerceHybridCustomHeader;", "commerceHybridCustomHeaders", "Ljava/util/List;", "getCommerceHybridCustomHeaders", "()Ljava/util/List;", "setCommerceHybridCustomHeaders", "(Ljava/util/List;)V", "dlr-bundle-8.26.1-unsigned_20261022.1_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class DLRSecretConfig extends com.disney.wdpro.park.settings.u implements MooSecretConfig, OppVenueNextSecretConfig, MbleSecretConfig, LocationRegionsSecretConfig, UnifiedCheckoutSecretConfig, RecommenderSecretConfig, VQSecretConfig, PhotoPassSecretConfig, qs.a, CommerceHybridSecretConfig {

    @NotNull
    private com.disney.wdpro.commons.settings.f.b arPlusExploreState;

    @NotNull
    private com.disney.wdpro.commons.settings.f.b arPlusState;

    @NotNull
    private com.disney.wdpro.commons.settings.f.b arPlusUnlockState;

    @NotNull
    private List<CommerceHybridCustomHeader> commerceHybridCustomHeaders;

    @NotNull
    private com.disney.wdpro.commons.settings.f.b detailViewSecureState;

    @Nullable
    private String hybridMenuMinAppVersionOverride;
    private boolean isUnifiedCheckoutBypassPaymentEnabled;
    private boolean isUnifiedCheckoutUseMockEnabled;

    @NotNull
    private xk.a lensesGroupId;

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
    private boolean overrideHawkeyeEnabled;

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

    @NotNull
    private com.disney.wdpro.commons.settings.f.b vpwFeatureState;
    private boolean vqPartyRacEnabled;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DLRSecretConfig(@NotNull Context context, @NotNull com.disney.wdpro.commons.n nVar) {
        super(context, nVar);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(nVar, "parkAppConfiguration");
        this.mooArrivalWindowTimeRange = "";
        this.mooAutomaticEnvironmentSelected = true;
        this.hybridMenuMinAppVersionOverride = "";
        com.disney.wdpro.commons.settings.f.b bVar = com.disney.wdpro.commons.settings.f.b.REMOTE_CONFIG;
        this.magicBleFeatureState = bVar;
        this.magicBleAdvertiseOutsideGeofenceState = bVar;
        this.unifiedCheckoutTicketSalesState = bVar;
        this.unifiedCheckoutTicketModsState = bVar;
        this.unifiedCheckoutTicketUpgradesState = bVar;
        this.unifiedCheckoutSpecialEventsState = bVar;
        this.unifiedCheckoutMemoryMakerState = bVar;
        this.locationRegionsFeatureState = bVar;
        this.locationRegionParentId = "disneyland";
        this.vpwFeatureState = bVar;
        this.lensesGroupId = !nVar.j() ? xk.a.PRE_PROD_LENS_GROUP : xk.a.PROD_LENS_GROUP;
        this.arPlusState = bVar;
        this.photopassDscribeDoc = "FORMAL_DSCRIBE";
        this.arPlusExploreState = bVar;
        this.arPlusUnlockState = bVar;
        this.detailViewSecureState = bVar;
        this.recommenderGenieVASMockDataState = bVar;
        this.commerceHybridCustomHeaders = CollectionsKt.emptyList();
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
    public xk.a getLensesGroupId() {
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

    public boolean getOverrideHawkeyeEnabled() {
        return this.overrideHawkeyeEnabled;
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

    public void setLensesGroupId(@NotNull xk.a aVar) {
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

    public void setOverrideHawkeyeEnabled(boolean z) {
        this.overrideHawkeyeEnabled = z;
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

    public void setVqPartyRacEnabled(boolean z) {
        this.vqPartyRacEnabled = z;
        com.disney.wdpro.commons.settings.f.save$default(this, false, 1, (Object) null);
    }
}
