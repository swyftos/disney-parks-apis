package com.disney.wdpro.dinecheckin.common.config;

import java.util.List;
import kotlin.Metadata;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes33.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001:\u0001\bB\u0007¢\u0006\u0004\b\u0002\u0010\u0003R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\t"}, d2 = {"Lcom/disney/wdpro/dinecheckin/common/config/DineCheckInInfo;", "", "<init>", "()V", "config", "Lcom/disney/wdpro/dinecheckin/common/config/DineCheckInInfo$Config;", "getConfig", "()Lcom/disney/wdpro/dinecheckin/common/config/DineCheckInInfo$Config;", "Config", "dinecheckin_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class DineCheckInInfo {
    public static final int $stable = 8;

    @Nullable
    private final Config config;

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001:\u0001\bB\u0007¢\u0006\u0004\b\u0002\u0010\u0003R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\t"}, d2 = {"Lcom/disney/wdpro/dinecheckin/common/config/DineCheckInInfo$Config;", "", "<init>", "()V", "newRelicLogging", "Lcom/disney/wdpro/dinecheckin/common/config/DineCheckInInfo$Config$NewRelicLoggingConfig;", "getNewRelicLogging", "()Lcom/disney/wdpro/dinecheckin/common/config/DineCheckInInfo$Config$NewRelicLoggingConfig;", "NewRelicLoggingConfig", "dinecheckin_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Config {
        public static final int $stable = 8;

        @Nullable
        private final NewRelicLoggingConfig newRelicLogging;

        @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\b\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R\u0019\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0013\u0010\t\u001a\u0004\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0013\u0010\f\u001a\u0004\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000b¨\u0006\u000e"}, d2 = {"Lcom/disney/wdpro/dinecheckin/common/config/DineCheckInInfo$Config$NewRelicLoggingConfig;", "", "<init>", "()V", "blockList", "", "", "getBlockList", "()Ljava/util/List;", "maxAppVersionLegacyEnabled", "getMaxAppVersionLegacyEnabled", "()Ljava/lang/String;", "minAppVersionEnabled", "getMinAppVersionEnabled", "dinecheckin_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final class NewRelicLoggingConfig {
            public static final int $stable = 8;

            @Nullable
            private final List<String> blockList;

            @Nullable
            private final String maxAppVersionLegacyEnabled;

            @Nullable
            private final String minAppVersionEnabled;

            @Nullable
            public final List<String> getBlockList() {
                return this.blockList;
            }

            @Nullable
            public final String getMaxAppVersionLegacyEnabled() {
                return this.maxAppVersionLegacyEnabled;
            }

            @Nullable
            public final String getMinAppVersionEnabled() {
                return this.minAppVersionEnabled;
            }
        }

        @Nullable
        public final NewRelicLoggingConfig getNewRelicLogging() {
            return this.newRelicLogging;
        }
    }

    @Nullable
    public final Config getConfig() {
        return this.config;
    }
}
