package com.disney.wdpro.dinecheckin.common.config;

import com.disney.wdpro.commons.utils.a;
import com.disney.wdpro.dinecheckin.DineCheckInConfiguration;
import com.disney.wdpro.dinecheckin.common.copy.DineCheckInCopyRepository;
import java.util.List;
import javax.inject.Singleton;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes33.dex */
@Singleton
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\r\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\u000b\u0010\fJ\u0013\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u000e0\r¢\u0006\u0004\b\u000f\u0010\u0010R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0011R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\u0012R\u0018\u0010\u0014\u001a\u0004\u0018\u00010\u00138\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015¨\u0006\u0016"}, d2 = {"Lcom/disney/wdpro/dinecheckin/common/config/DineCheckInLiveConfigurations;", "", "Lcom/disney/wdpro/dinecheckin/common/copy/DineCheckInCopyRepository;", "repository", "Lcom/disney/wdpro/commons/utils/a;", "appVersionUtils", "Lcom/disney/wdpro/dinecheckin/DineCheckInConfiguration;", "dineCheckInConfiguration", "<init>", "(Lcom/disney/wdpro/dinecheckin/common/copy/DineCheckInCopyRepository;Lcom/disney/wdpro/commons/utils/a;Lcom/disney/wdpro/dinecheckin/DineCheckInConfiguration;)V", "", "isNewRelicLogEnabled", "()Z", "", "", "getNewRelicLoggingBlockList", "()Ljava/util/List;", "Lcom/disney/wdpro/commons/utils/a;", "Lcom/disney/wdpro/dinecheckin/DineCheckInConfiguration;", "Lcom/disney/wdpro/dinecheckin/common/config/DineCheckInInfo$Config;", "info", "Lcom/disney/wdpro/dinecheckin/common/config/DineCheckInInfo$Config;", "dinecheckin_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class DineCheckInLiveConfigurations {
    public static final int $stable = 8;

    @NotNull
    private final a appVersionUtils;

    @NotNull
    private final DineCheckInConfiguration dineCheckInConfiguration;

    @Nullable
    private DineCheckInInfo.Config info;

    public DineCheckInLiveConfigurations(@NotNull DineCheckInCopyRepository dineCheckInCopyRepository, @NotNull a aVar, @NotNull DineCheckInConfiguration dineCheckInConfiguration) {
        Intrinsics.checkNotNullParameter(dineCheckInCopyRepository, "repository");
        Intrinsics.checkNotNullParameter(aVar, "appVersionUtils");
        Intrinsics.checkNotNullParameter(dineCheckInConfiguration, "dineCheckInConfiguration");
        this.appVersionUtils = aVar;
        this.dineCheckInConfiguration = dineCheckInConfiguration;
        this.info = dineCheckInCopyRepository.getDineCheckInConfiguration();
    }

    @NotNull
    public final List<String> getNewRelicLoggingBlockList() {
        DineCheckInInfo.Config.NewRelicLoggingConfig newRelicLogging;
        List<String> blockList;
        DineCheckInInfo.Config config = this.info;
        return (config == null || (newRelicLogging = config.getNewRelicLogging()) == null || (blockList = newRelicLogging.getBlockList()) == null) ? CollectionsKt.emptyList() : blockList;
    }

    public final boolean isNewRelicLogEnabled() {
        DineCheckInInfo.Config.NewRelicLoggingConfig newRelicLogging;
        DineCheckInInfo.Config config = this.info;
        return this.appVersionUtils.b((config == null || (newRelicLogging = config.getNewRelicLogging()) == null) ? null : newRelicLogging.getMinAppVersionEnabled(), false) || this.dineCheckInConfiguration.getEnableNewRelicLogs();
    }
}
