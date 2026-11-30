package com.disney.wdpro.hawkeye.headless.agt.log;

import com.adobe.marketing.mobile.assurance.internal.AssuranceConstants;
import com.adobe.marketing.mobile.internal.configuration.ConfigurationDownloader;
import java.util.Set;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: HawkeyeAgtLogger.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\"\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u0000 \f2\u00020\u0001:\u0002\f\rB\u001d\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\u0002\u0010\u0007J\u0010\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000bH\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u000e"}, d2 = {"Lcom/disney/wdpro/hawkeye/headless/agt/log/HawkeyeAGTLoggerImpl;", "Lcom/disney/wdpro/hawkeye/headless/agt/log/HawkeyeAGTLogger;", ConfigurationDownloader.CONFIG_CACHE_NAME, "Lcom/disney/wdpro/hawkeye/headless/agt/log/HawkeyeAGTLoggerImpl$Config;", "eventHandlers", "", "Lcom/disney/wdpro/hawkeye/headless/agt/log/HawkeyeAGTEventLogger;", "(Lcom/disney/wdpro/hawkeye/headless/agt/log/HawkeyeAGTLoggerImpl$Config;Ljava/util/Set;)V", AssuranceConstants.AssuranceEventType.LOG, "", "agtLogEvent", "Lcom/disney/wdpro/hawkeye/headless/agt/log/HawkeyeAGTLogEvent;", "Companion", "Config", "hawkeye-headless-agt_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class HawkeyeAGTLoggerImpl implements HawkeyeAGTLogger {
    private final Config config;
    private final Set<HawkeyeAGTEventLogger> eventHandlers;

    /* JADX WARN: Multi-variable type inference failed */
    public HawkeyeAGTLoggerImpl(Config config, Set<? extends HawkeyeAGTEventLogger> eventHandlers) {
        Intrinsics.checkNotNullParameter(config, "config");
        Intrinsics.checkNotNullParameter(eventHandlers, "eventHandlers");
        this.config = config;
        this.eventHandlers = eventHandlers;
    }

    public /* synthetic */ HawkeyeAGTLoggerImpl(Config config, Set set, int i, DefaultConstructorMarker defaultConstructorMarker) {
        if ((i & 1) != 0) {
            boolean z = false;
            config = new Config(z, z, 3, null);
        }
        this(config, set);
    }

    /* JADX INFO: compiled from: HawkeyeAgtLogger.kt */
    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\n\b\u0086\b\u0018\u00002\u00020\u0001B\u001b\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\b\u001a\u00020\u0007HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000e\u001a\u00020\u00022\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0004\u0010\u0010\u001a\u0004\b\u0013\u0010\u0012¨\u0006\u0014"}, d2 = {"Lcom/disney/wdpro/hawkeye/headless/agt/log/HawkeyeAGTLoggerImpl$Config;", "", "", "logErrorStackTrace", "logAdvertisements", "<init>", "(ZZ)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", "Z", "getLogErrorStackTrace", "()Z", "getLogAdvertisements", "hawkeye-headless-agt_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
    public static final /* data */ class Config {
        private final boolean logAdvertisements;
        private final boolean logErrorStackTrace;

        /* JADX WARN: Illegal instructions before constructor call */
        public Config() {
            boolean z = false;
            this(z, z, 3, null);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Config)) {
                return false;
            }
            Config config = (Config) other;
            return this.logErrorStackTrace == config.logErrorStackTrace && this.logAdvertisements == config.logAdvertisements;
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r0v1, types: [int] */
        /* JADX WARN: Type inference failed for: r0v3, types: [int] */
        /* JADX WARN: Type inference failed for: r0v4 */
        /* JADX WARN: Type inference failed for: r0v5 */
        /* JADX WARN: Type inference failed for: r1v0 */
        /* JADX WARN: Type inference failed for: r1v1, types: [int] */
        /* JADX WARN: Type inference failed for: r1v2 */
        public int hashCode() {
            boolean z = this.logErrorStackTrace;
            ?? r0 = z;
            if (z) {
                r0 = 1;
            }
            int i = r0 * 31;
            boolean z2 = this.logAdvertisements;
            return i + (z2 ? 1 : z2);
        }

        public String toString() {
            return "Config(logErrorStackTrace=" + this.logErrorStackTrace + ", logAdvertisements=" + this.logAdvertisements + ')';
        }

        public Config(boolean z, boolean z2) {
            this.logErrorStackTrace = z;
            this.logAdvertisements = z2;
        }

        public /* synthetic */ Config(boolean z, boolean z2, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this((i & 1) != 0 ? true : z, (i & 2) != 0 ? false : z2);
        }
    }

    @Override // com.disney.wdpro.hawkeye.headless.agt.log.HawkeyeAGTLogger
    public void log(HawkeyeAGTLogEvent agtLogEvent) {
        Intrinsics.checkNotNullParameter(agtLogEvent, "agtLogEvent");
        for (HawkeyeAGTEventLogger hawkeyeAGTEventLogger : this.eventHandlers) {
            try {
                Result.Companion companion = Result.INSTANCE;
                hawkeyeAGTEventLogger.log(agtLogEvent);
                Result.m7411constructorimpl(Unit.INSTANCE);
            } catch (Throwable th) {
                Result.Companion companion2 = Result.INSTANCE;
                Result.m7411constructorimpl(ResultKt.createFailure(th));
            }
        }
    }
}
