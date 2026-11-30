package s70;

import com.disney.wdpro.commons.config.LiveConfigurations;
import com.disney.wdpro.mmdp.common.analytics.product.MmdpAnalyticsProductStringFunctionsKt;
import fp.k;
import i10.SessionSyncFiltersConfig;
import i10.c;
import i10.e;
import javax.inject.Named;
import javax.inject.Singleton;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: hkdl-dex\classes8.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u0000 \u00162\u00020\u0001:\u0002\u000e\u0012B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\u0006H\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u000e\u0010\u000fJ\u0017\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0010\u001a\u00020\nH\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u0017\u0010\u0014\u001a\u00020\u00112\u0006\u0010\u0010\u001a\u00020\nH\u0001¢\u0006\u0004\b\u0014\u0010\u0013J\u0017\u0010\u0015\u001a\u00020\u00112\u0006\u0010\u0010\u001a\u00020\nH\u0001¢\u0006\u0004\b\u0015\u0010\u0013¨\u0006\u0017"}, d2 = {"Lw10/e0;", "", "<init>", "()V", "Lcom/disney/wdpro/commons/config/LiveConfigurations;", "liveConfigurations", "Li10/f;", "e", "(Lcom/disney/wdpro/commons/config/LiveConfigurations;)Li10/f;", "config", "Lw10/e0$b;", "f", "(Li10/f;)Lw10/e0$b;", "", "b", "(Lcom/disney/wdpro/commons/config/LiveConfigurations;)Z", "holder", "Lfp/k;", "a", "(Lw10/e0$b;)Lfp/k;", "d", "c", "Companion", "park-lib_release"}, k = MmdpAnalyticsProductStringFunctionsKt.PASS_PROVISION_PER_GUEST_SIZE, mv = {2, 2, 0}, xi = 48)
public final class e0 {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: w10.e0$a, reason: from kotlin metadata */
    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0000¢\u0006\u0004\b\u0007\u0010\bR\u0014\u0010\n\u001a\u00020\t8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\n\u0010\u000bR\u0014\u0010\f\u001a\u00020\t8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\f\u0010\u000b¨\u0006\r"}, d2 = {"Lw10/e0$a;", "", "<init>", "()V", "Lcom/disney/wdpro/commons/config/LiveConfigurations;", "liveConfigurations", "Li10/f;", "a", "(Lcom/disney/wdpro/commons/config/LiveConfigurations;)Li10/f;", "", "NAMED_IS_SESSION_SYNC_ENABLED", "Ljava/lang/String;", "BUNDLED_JSON_FALLBACK", "park-lib_release"}, k = MmdpAnalyticsProductStringFunctionsKt.PASS_PROVISION_PER_GUEST_SIZE, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final SessionSyncFiltersConfig a(LiveConfigurations liveConfigurations) {
            Intrinsics.checkNotNullParameter(liveConfigurations, "liveConfigurations");
            try {
                String sessionSyncFilterJson = liveConfigurations.getSessionSyncFilterJson();
                if (sessionSyncFilterJson != null && !StringsKt.isBlank(sessionSyncFilterJson)) {
                    return e.d(sessionSyncFilterJson);
                }
                return e.d("{\"private\":{\"exclude\":[{\"docId\":\"*-status\"}]},\"public\":{\"include\":[{\"docId\":\"*facilitystatus*\"},{\"docId\":\"*entityType=Character*\"}]},\"semiprivate\":null}");
            } catch (Exception e) {
                e.getMessage();
                return e.d("{\"private\":{\"exclude\":[{\"docId\":\"*-status\"}]},\"public\":{\"include\":[{\"docId\":\"*facilitystatus*\"},{\"docId\":\"*entityType=Character*\"}]},\"semiprivate\":null}");
            }
        }

        private Companion() {
        }
    }

    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\f\b\u0001\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u001b\u0010\u000b\u001a\u00020\u00068FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\u0007\u0010\b\u001a\u0004\b\t\u0010\nR\u001b\u0010\u000e\u001a\u00020\u00068FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\f\u0010\b\u001a\u0004\b\r\u0010\nR\u001b\u0010\u0011\u001a\u00020\u00068FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\u000f\u0010\b\u001a\u0004\b\u0010\u0010\n¨\u0006\u0012"}, d2 = {"Lw10/e0$b;", "", "Li10/f;", "config", "<init>", "(Li10/f;)V", "Lfp/k;", "finder$delegate", "Lkotlin/Lazy;", "e", "()Lfp/k;", "finder", "semiPrivate$delegate", "g", "semiPrivate", "private$delegate", "f", "private", "park-lib_release"}, k = MmdpAnalyticsProductStringFunctionsKt.PASS_PROVISION_PER_GUEST_SIZE, mv = {2, 2, 0}, xi = 48)
    public static final class b {

        /* JADX INFO: renamed from: finder$delegate, reason: from kotlin metadata */
        private final Lazy finder;

        /* JADX INFO: renamed from: private$delegate, reason: from kotlin metadata */
        private final Lazy private;

        /* JADX INFO: renamed from: semiPrivate$delegate, reason: from kotlin metadata */
        private final Lazy semiPrivate;

        public b(final SessionSyncFiltersConfig sessionSyncFiltersConfig) {
            Intrinsics.checkNotNullParameter(sessionSyncFiltersConfig, "config");
            this.finder = LazyKt.lazy(new Function0() { // from class: w10.f0
                public final Object invoke() {
                    return e0.b.d(sessionSyncFiltersConfig);
                }
            });
            this.semiPrivate = LazyKt.lazy(new Function0() { // from class: w10.g0
                public final Object invoke() {
                    return e0.b.i(sessionSyncFiltersConfig);
                }
            });
            this.private = LazyKt.lazy(new Function0() { // from class: w10.h0
                public final Object invoke() {
                    return e0.b.h(sessionSyncFiltersConfig);
                }
            });
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final c d(SessionSyncFiltersConfig sessionSyncFiltersConfig) {
            return new c(sessionSyncFiltersConfig.a().get("public"));
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final c h(SessionSyncFiltersConfig sessionSyncFiltersConfig) {
            return new c(sessionSyncFiltersConfig.a().get("private"));
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final c i(SessionSyncFiltersConfig sessionSyncFiltersConfig) {
            return new c(sessionSyncFiltersConfig.a().get("semiprivate"));
        }

        public final k e() {
            return (k) this.finder.getValue();
        }

        public final k f() {
            return (k) this.private.getValue();
        }

        public final k g() {
            return (k) this.semiPrivate.getValue();
        }
    }

    @Singleton
    public final k a(b holder) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        return holder.e();
    }

    @Named("is_session_sync_enabled")
    public final boolean b(LiveConfigurations liveConfigurations) {
        Intrinsics.checkNotNullParameter(liveConfigurations, "liveConfigurations");
        return liveConfigurations.isSessionSyncCaptureEnabled();
    }

    @Singleton
    public final k c(b holder) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        return holder.f();
    }

    @Singleton
    public final k d(b holder) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        return holder.g();
    }

    @Singleton
    public final SessionSyncFiltersConfig e(LiveConfigurations liveConfigurations) {
        Intrinsics.checkNotNullParameter(liveConfigurations, "liveConfigurations");
        return INSTANCE.a(liveConfigurations);
    }

    @Singleton
    public final b f(SessionSyncFiltersConfig config) {
        Intrinsics.checkNotNullParameter(config, "config");
        return new b(config);
    }
}
