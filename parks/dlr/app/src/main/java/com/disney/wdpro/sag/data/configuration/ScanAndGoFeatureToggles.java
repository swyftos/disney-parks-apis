package com.disney.wdpro.sag.data.configuration;

import com.disney.wdpro.commons.utils.a;
import com.disney.wdpro.sag.bag.adapter.MyBagItemDelegateAdapter;
import com.disney.wdpro.sag.data.datasource.database.ScanAndGoInfo;
import com.disney.wdpro.sag.data.datasource.database.ScanAndGoRepository;
import com.disney.wdpro.sag.util.ScanAndGoConstantsKt;
import java.util.List;
import javax.inject.Inject;
import javax.inject.Singleton;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes25.dex */
@Singleton
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B!\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\r\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\u000b\u0010\fJ\r\u0010\r\u001a\u00020\n¢\u0006\u0004\b\r\u0010\fJ\r\u0010\u000e\u001a\u00020\n¢\u0006\u0004\b\u000e\u0010\fJ\r\u0010\u000f\u001a\u00020\n¢\u0006\u0004\b\u000f\u0010\fJ\r\u0010\u0010\u001a\u00020\n¢\u0006\u0004\b\u0010\u0010\fJ\u0013\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00120\u0011¢\u0006\u0004\b\u0013\u0010\u0014J\r\u0010\u0015\u001a\u00020\n¢\u0006\u0004\b\u0015\u0010\fR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0016R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\u0017R\u0018\u0010\u0019\u001a\u0004\u0018\u00010\u00188\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0019\u0010\u001a¨\u0006\u001b"}, d2 = {"Lcom/disney/wdpro/sag/data/configuration/ScanAndGoFeatureToggles;", "", "Lcom/disney/wdpro/sag/data/datasource/database/ScanAndGoRepository;", "repository", "Lcom/disney/wdpro/commons/utils/a;", "appVersionUtils", "Lcom/disney/wdpro/sag/data/configuration/ScanAndGoConfiguration;", "configuration", "<init>", "(Lcom/disney/wdpro/sag/data/datasource/database/ScanAndGoRepository;Lcom/disney/wdpro/commons/utils/a;Lcom/disney/wdpro/sag/data/configuration/ScanAndGoConfiguration;)V", "", "isGlobalFeatureEnabled", "()Z", "isStoreListNearMeFeatureEnabled", "isThreatmetrixEnabled", "isLegacyNewRelicLogEnabled", "isNewRelicLogEnabled", "", "", "getNewRelicLoggingBlockList", "()Ljava/util/List;", "isStoreListUpliftEnabled", "Lcom/disney/wdpro/commons/utils/a;", "Lcom/disney/wdpro/sag/data/configuration/ScanAndGoConfiguration;", "Lcom/disney/wdpro/sag/data/datasource/database/ScanAndGoInfo$Config;", "info", "Lcom/disney/wdpro/sag/data/datasource/database/ScanAndGoInfo$Config;", "scan-and-go-lib_release"}, k = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
public final class ScanAndGoFeatureToggles {
    public static final int $stable = 8;

    @NotNull
    private final a appVersionUtils;

    @NotNull
    private final ScanAndGoConfiguration configuration;

    @Nullable
    private ScanAndGoInfo.Config info;

    @Inject
    public ScanAndGoFeatureToggles(@NotNull ScanAndGoRepository scanAndGoRepository, @NotNull a aVar, @NotNull ScanAndGoConfiguration scanAndGoConfiguration) {
        Intrinsics.checkNotNullParameter(scanAndGoRepository, "repository");
        Intrinsics.checkNotNullParameter(aVar, "appVersionUtils");
        Intrinsics.checkNotNullParameter(scanAndGoConfiguration, "configuration");
        this.appVersionUtils = aVar;
        this.configuration = scanAndGoConfiguration;
        this.info = scanAndGoRepository.getScanAndGoConfiguration();
    }

    @NotNull
    public final List<String> getNewRelicLoggingBlockList() {
        ScanAndGoInfo.Config.NewRelicLoggingConfig newRelicLogging;
        List<String> blockList;
        ScanAndGoInfo.Config config = this.info;
        return (config == null || (newRelicLogging = config.getNewRelicLogging()) == null || (blockList = newRelicLogging.getBlockList()) == null) ? CollectionsKt.emptyList() : blockList;
    }

    public final boolean isGlobalFeatureEnabled() {
        ScanAndGoInfo.Config config = this.info;
        return this.appVersionUtils.b(config != null ? config.getMinAppVersion() : null, false);
    }

    public final boolean isLegacyNewRelicLogEnabled() {
        ScanAndGoInfo.Config.NewRelicLoggingConfig newRelicLogging;
        ScanAndGoInfo.Config config = this.info;
        return this.appVersionUtils.a((config == null || (newRelicLogging = config.getNewRelicLogging()) == null) ? null : newRelicLogging.getMaxAppVersionLegacyEnabled(), true);
    }

    public final boolean isNewRelicLogEnabled() {
        ScanAndGoInfo.Config.NewRelicLoggingConfig newRelicLogging;
        ScanAndGoInfo.Config config = this.info;
        return this.appVersionUtils.b((config == null || (newRelicLogging = config.getNewRelicLogging()) == null) ? null : newRelicLogging.getMinAppVersionEnabled(), false);
    }

    public final boolean isStoreListNearMeFeatureEnabled() {
        ScanAndGoInfo.Config.LocationsNearMeConfig storesList;
        ScanAndGoInfo.Config.StoreListConfig locationsNearMe;
        ScanAndGoInfo.Config config = this.info;
        return this.appVersionUtils.b((config == null || (storesList = config.getStoresList()) == null || (locationsNearMe = storesList.getLocationsNearMe()) == null) ? null : locationsNearMe.getMinAppVersion(), false);
    }

    public final boolean isStoreListUpliftEnabled() {
        ScanAndGoInfo.Config.StoreListUplift storeListUplift;
        ScanAndGoInfo.Config config = this.info;
        return this.appVersionUtils.b((config == null || (storeListUplift = config.getStoreListUplift()) == null) ? null : storeListUplift.getMinAppVersion(), false);
    }

    public final boolean isThreatmetrixEnabled() {
        ScanAndGoInfo.Config.ThreatMetrixConfig threatMetrix;
        ScanAndGoInfo.Config config = this.info;
        return this.appVersionUtils.b((config == null || (threatMetrix = config.getThreatMetrix()) == null) ? null : threatMetrix.getMinAppVersion(), true);
    }
}
