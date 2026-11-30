package pt;

import java.util.Set;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.apache.tika.utils.StringUtils;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes3.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\"\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0007\u0018\u0000 \u00102\u00020\u0001:\u0002\u0011\fB\u001f\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\f\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\f\u0010\rR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u000eR\u001a\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u000f¨\u0006\u0012"}, d2 = {"Lpt/d;", "Lpt/c;", "Lpt/d$b;", "config", StringUtils.EMPTY, "Lpt/a;", "eventHandlers", "<init>", "(Lpt/d$b;Ljava/util/Set;)V", "Lpt/b;", "bleLogEvent", StringUtils.EMPTY, "a", "(Lpt/b;)V", "Lpt/d$b;", "Ljava/util/Set;", "Companion", "b", "hawkeye-headless-ble_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nHawkeyeBleLogger.kt\nKotlin\n*S Kotlin\n*F\n+ 1 HawkeyeBleLogger.kt\ncom/disney/wdpro/hawkeye/headless/ble/log/HawkeyeBleLoggerImpl\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,38:1\n1869#2,2:39\n*S KotlinDebug\n*F\n+ 1 HawkeyeBleLogger.kt\ncom/disney/wdpro/hawkeye/headless/ble/log/HawkeyeBleLoggerImpl\n*L\n27#1:39,2\n*E\n"})
public final class d implements c {

    @NotNull
    public static final String LOG_TAG = "HawkeyeBle";

    @NotNull
    private final Config config;

    @NotNull
    private final Set<a> eventHandlers;

    /* JADX WARN: Multi-variable type inference failed */
    public d(@NotNull Config config, @NotNull Set<? extends a> set) {
        Intrinsics.checkNotNullParameter(config, "config");
        Intrinsics.checkNotNullParameter(set, "eventHandlers");
        this.config = config;
        this.eventHandlers = set;
    }

    @Override // pt.c
    public void a(@NotNull b bleLogEvent) {
        Intrinsics.checkNotNullParameter(bleLogEvent, "bleLogEvent");
        for (a aVar : this.eventHandlers) {
            try {
                Result.Companion companion = Result.Companion;
                aVar.a(bleLogEvent);
                Result.constructor-impl(Unit.INSTANCE);
            } catch (Throwable th) {
                Result.Companion companion2 = Result.Companion;
                Result.constructor-impl(ResultKt.createFailure(th));
            }
        }
    }

    /* JADX INFO: renamed from: pt.d$b, reason: from toString */
    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\n\b\u0086\b\u0018\u00002\u00020\u0001B\u001b\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\b\u001a\u00020\u0007HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000e\u001a\u00020\u00022\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0004\u0010\u0010\u001a\u0004\b\u0013\u0010\u0012¨\u0006\u0014"}, d2 = {"Lpt/d$b;", StringUtils.EMPTY, StringUtils.EMPTY, "logErrorStackTrace", "logAdvertisements", "<init>", "(ZZ)V", StringUtils.EMPTY, "toString", "()Ljava/lang/String;", StringUtils.EMPTY, "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", "Z", "getLogErrorStackTrace", "()Z", "getLogAdvertisements", "hawkeye-headless-ble_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class Config {
        private final boolean logAdvertisements;
        private final boolean logErrorStackTrace;

        public Config(boolean z, boolean z2) {
            this.logErrorStackTrace = z;
            this.logAdvertisements = z2;
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Config)) {
                return false;
            }
            Config config = (Config) other;
            return this.logErrorStackTrace == config.logErrorStackTrace && this.logAdvertisements == config.logAdvertisements;
        }

        public int hashCode() {
            return (Boolean.hashCode(this.logErrorStackTrace) * 31) + Boolean.hashCode(this.logAdvertisements);
        }

        @NotNull
        public String toString() {
            return "Config(logErrorStackTrace=" + this.logErrorStackTrace + ", logAdvertisements=" + this.logAdvertisements + ")";
        }

        public /* synthetic */ Config(boolean z, boolean z2, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this((i & 1) != 0 ? true : z, (i & 2) != 0 ? false : z2);
        }
    }

    public /* synthetic */ d(Config config, Set set, int i, DefaultConstructorMarker defaultConstructorMarker) {
        if ((i & 1) != 0) {
            boolean z = false;
            config = new Config(z, z, 3, null);
        }
        this(config, set);
    }
}
