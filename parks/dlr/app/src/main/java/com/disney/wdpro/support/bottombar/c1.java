package com.disney.wdpro.support.bottombar;

import com.disney.wdpro.commons.config.LiveConfigurations;
import com.disney.wdpro.dash.couchbase.session_sync.k;
import javax.inject.Named;
import javax.inject.Singleton;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import r30.SessionSyncFiltersConfig;
import r30.c;
import r30.e;

/* JADX INFO: loaded from: dlr-dex\classes21.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u0000 \u00162\u00020\u0001:\u0002\u000e\u0012B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\u0006H\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u000e\u0010\u000fJ\u0017\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0010\u001a\u00020\nH\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u0017\u0010\u0014\u001a\u00020\u00112\u0006\u0010\u0010\u001a\u00020\nH\u0001¢\u0006\u0004\b\u0014\u0010\u0013J\u0017\u0010\u0015\u001a\u00020\u00112\u0006\u0010\u0010\u001a\u00020\nH\u0001¢\u0006\u0004\b\u0015\u0010\u0013¨\u0006\u0017"}, d2 = {"Lcom/disney/wdpro/park/di/c1;", "", "<init>", "()V", "Lcom/disney/wdpro/commons/config/LiveConfigurations;", "liveConfigurations", "Lr30/f;", "e", "(Lcom/disney/wdpro/commons/config/LiveConfigurations;)Lr30/f;", "config", "Lcom/disney/wdpro/park/di/c1$b;", "f", "(Lr30/f;)Lcom/disney/wdpro/park/di/c1$b;", "", "b", "(Lcom/disney/wdpro/commons/config/LiveConfigurations;)Z", "holder", "Lcom/disney/wdpro/dash/couchbase/session_sync/k;", "a", "(Lcom/disney/wdpro/park/di/c1$b;)Lcom/disney/wdpro/dash/couchbase/session_sync/k;", "d", "c", "Companion", "park-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class c1 {
    public static final int $stable = 0;

    @NotNull
    private static final String BUNDLED_JSON_FALLBACK = "{\"private\":{\"exclude\":[{\"docId\":\"*-status\"}]},\"public\":{\"include\":[{\"docId\":\"*facilitystatus*\"},{\"docId\":\"*entityType=Character*\"}]},\"semiprivate\":null}";

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @NotNull
    public static final String NAMED_IS_SESSION_SYNC_ENABLED = "is_session_sync_enabled";

    /* JADX INFO: renamed from: com.disney.wdpro.park.di.c1$a, reason: from kotlin metadata */
    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0000¢\u0006\u0004\b\u0007\u0010\bR\u0014\u0010\n\u001a\u00020\t8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\n\u0010\u000bR\u0014\u0010\f\u001a\u00020\t8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\f\u0010\u000b¨\u0006\r"}, d2 = {"Lcom/disney/wdpro/park/di/c1$a;", "", "<init>", "()V", "Lcom/disney/wdpro/commons/config/LiveConfigurations;", "liveConfigurations", "Lr30/f;", "a", "(Lcom/disney/wdpro/commons/config/LiveConfigurations;)Lr30/f;", "", "NAMED_IS_SESSION_SYNC_ENABLED", "Ljava/lang/String;", "BUNDLED_JSON_FALLBACK", "park-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final SessionSyncFiltersConfig a(@NotNull LiveConfigurations liveConfigurations) {
            Intrinsics.checkNotNullParameter(liveConfigurations, "liveConfigurations");
            try {
                String sessionSyncFilterJson = liveConfigurations.getSessionSyncFilterJson();
                if (sessionSyncFilterJson != null && !StringsKt.isBlank(sessionSyncFilterJson)) {
                    return e.d(sessionSyncFilterJson);
                }
                return e.d(c1.BUNDLED_JSON_FALLBACK);
            } catch (Exception e) {
                e.getMessage();
                return e.d(c1.BUNDLED_JSON_FALLBACK);
            }
        }

        private Companion() {
        }
    }

    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\f\b\u0001\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u001b\u0010\u000b\u001a\u00020\u00068FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\u0007\u0010\b\u001a\u0004\b\t\u0010\nR\u001b\u0010\u000e\u001a\u00020\u00068FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\f\u0010\b\u001a\u0004\b\r\u0010\nR\u001b\u0010\u0011\u001a\u00020\u00068FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\u000f\u0010\b\u001a\u0004\b\u0010\u0010\n¨\u0006\u0012"}, d2 = {"Lcom/disney/wdpro/park/di/c1$b;", "", "Lr30/f;", "config", "<init>", "(Lr30/f;)V", "Lcom/disney/wdpro/dash/couchbase/session_sync/k;", "finder$delegate", "Lkotlin/Lazy;", "e", "()Lcom/disney/wdpro/dash/couchbase/session_sync/k;", q0.TAB_TYPE_FINDER, "semiPrivate$delegate", "g", "semiPrivate", "private$delegate", "f", "private", "park-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class b {
        public static final int $stable = 8;

        /* JADX INFO: renamed from: finder$delegate, reason: from kotlin metadata */
        @NotNull
        private final Lazy finder;

        /* JADX INFO: renamed from: private$delegate, reason: from kotlin metadata */
        @NotNull
        private final Lazy private;

        /* JADX INFO: renamed from: semiPrivate$delegate, reason: from kotlin metadata */
        @NotNull
        private final Lazy semiPrivate;

        public b(@NotNull final SessionSyncFiltersConfig sessionSyncFiltersConfig) {
            Intrinsics.checkNotNullParameter(sessionSyncFiltersConfig, "config");
            this.finder = LazyKt.lazy(new Function0() { // from class: com.disney.wdpro.park.di.d1
                public final Object invoke() {
                    return c1.b.d(sessionSyncFiltersConfig);
                }
            });
            this.semiPrivate = LazyKt.lazy(new Function0() { // from class: com.disney.wdpro.park.di.e1
                public final Object invoke() {
                    return c1.b.i(sessionSyncFiltersConfig);
                }
            });
            this.private = LazyKt.lazy(new Function0() { // from class: com.disney.wdpro.park.di.f1
                public final Object invoke() {
                    return c1.b.h(sessionSyncFiltersConfig);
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

        @NotNull
        public final k e() {
            return (k) this.finder.getValue();
        }

        @NotNull
        public final k f() {
            return (k) this.private.getValue();
        }

        @NotNull
        public final k g() {
            return (k) this.semiPrivate.getValue();
        }
    }

    @Singleton
    @NotNull
    public final k a(@NotNull b holder) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        return holder.e();
    }

    @Named(NAMED_IS_SESSION_SYNC_ENABLED)
    public final boolean b(@NotNull LiveConfigurations liveConfigurations) {
        Intrinsics.checkNotNullParameter(liveConfigurations, "liveConfigurations");
        return liveConfigurations.isSessionSyncCaptureEnabled();
    }

    @Singleton
    @NotNull
    public final k c(@NotNull b holder) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        return holder.f();
    }

    @Singleton
    @NotNull
    public final k d(@NotNull b holder) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        return holder.g();
    }

    @Singleton
    @NotNull
    public final SessionSyncFiltersConfig e(@NotNull LiveConfigurations liveConfigurations) {
        Intrinsics.checkNotNullParameter(liveConfigurations, "liveConfigurations");
        return INSTANCE.a(liveConfigurations);
    }

    @Singleton
    @NotNull
    public final b f(@NotNull SessionSyncFiltersConfig config) {
        Intrinsics.checkNotNullParameter(config, "config");
        return new b(config);
    }
}
