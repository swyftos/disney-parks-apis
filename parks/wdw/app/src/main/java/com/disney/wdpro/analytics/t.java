package com.disney.wdpro.analytics;

import com.disney.wdpro.ticket_sales_managers.ResidentOffersDataFactory;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.ConcurrentHashMap;
import javax.inject.Inject;
import javax.inject.Named;
import javax.inject.Singleton;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.b3;
import kotlinx.coroutines.f2;
import kotlinx.coroutines.l0;
import kotlinx.coroutines.p0;
import kotlinx.coroutines.q0;
import kotlinx.coroutines.r0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes13.dex */
@Singleton
@Metadata(d1 = {"\u0000v\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\b\u0007\u0018\u0000 <2\u00020\u0001:\u0004=>?@B#\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0001\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u001c\u0010\u000f\u001a\u00020\r*\u00020\r2\u0006\u0010\u000e\u001a\u00020\rH\u0082\u0004¢\u0006\u0004\b\u000f\u0010\u0010JQ\u0010\u0019\u001a\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u00010\u00172\u0006\u0010\u0011\u001a\u00020\r2\u0006\u0010\u0012\u001a\u00020\r2\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0016\u001a\u00020\u00152\u0014\b\u0002\u0010\u0018\u001a\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u00010\u0017H\u0002¢\u0006\u0004\b\u0019\u0010\u001aJ\u0015\u0010\u001d\u001a\u00020\n2\u0006\u0010\u001c\u001a\u00020\u001b¢\u0006\u0004\b\u001d\u0010\u001eJ]\u0010#\u001a\u00020\n2\u0006\u0010\u0011\u001a\u00020\r2\u0006\u0010\u0012\u001a\u00020\r2\u0006\u0010\u0014\u001a\u00020\u00132\b\b\u0002\u0010\u0016\u001a\u00020\u00152\u0014\b\u0002\u0010\u0018\u001a\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u00010\u00172\b\b\u0002\u0010 \u001a\u00020\u001f2\n\b\u0002\u0010\"\u001a\u0004\u0018\u00010!H\u0007¢\u0006\u0004\b#\u0010$J)\u0010%\u001a\u00020\n2\u0006\u0010\u0011\u001a\u00020\r2\u0012\u0010\u0018\u001a\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u00010\u0017¢\u0006\u0004\b%\u0010&J-\u0010'\u001a\u00020\n2\u0006\u0010\u0011\u001a\u00020\r2\b\b\u0002\u0010 \u001a\u00020\u001f2\n\b\u0002\u0010\"\u001a\u0004\u0018\u00010!H\u0007¢\u0006\u0004\b'\u0010(J\r\u0010)\u001a\u00020\n¢\u0006\u0004\b)\u0010\fR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010*R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010+R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010,R\u0016\u0010-\u001a\u00020\u001f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b-\u0010.R\u0016\u0010/\u001a\u00020!8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b/\u00100R \u00103\u001a\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u000202018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b3\u00104R\u001c\u00107\u001a\b\u0012\u0004\u0012\u000206058\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b7\u00108R\u0014\u0010:\u001a\u0002098\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b:\u0010;¨\u0006A"}, d2 = {"Lcom/disney/wdpro/analytics/t;", ResidentOffersDataFactory.EMPTY_STRING, "Lcom/disney/wdpro/analytics/v;", "pendingStore", "Lcom/disney/wdpro/analytics/o;", "crashHelper", "Lkotlinx/coroutines/l0;", "ioDispatcher", "<init>", "(Lcom/disney/wdpro/analytics/v;Lcom/disney/wdpro/analytics/o;Lkotlinx/coroutines/l0;)V", ResidentOffersDataFactory.EMPTY_STRING, "i", "()V", ResidentOffersDataFactory.EMPTY_STRING, "id", "t", "(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;", "tag", "className", "Lcom/disney/wdpro/analytics/t$c;", "teamName", "Lcom/disney/wdpro/analytics/t$b;", "spinnerType", ResidentOffersDataFactory.EMPTY_STRING, "additionalAttributes", "h", "(Ljava/lang/String;Ljava/lang/String;Lcom/disney/wdpro/analytics/t$c;Lcom/disney/wdpro/analytics/t$b;Ljava/util/Map;)Ljava/util/Map;", "Lcom/disney/wdpro/analytics/u;", "config", "l", "(Lcom/disney/wdpro/analytics/u;)V", ResidentOffersDataFactory.EMPTY_STRING, "forceTracking", ResidentOffersDataFactory.EMPTY_STRING, "customThreshold", "n", "(Ljava/lang/String;Ljava/lang/String;Lcom/disney/wdpro/analytics/t$c;Lcom/disney/wdpro/analytics/t$b;Ljava/util/Map;ZLjava/lang/Integer;)V", "s", "(Ljava/lang/String;Ljava/util/Map;)V", "q", "(Ljava/lang/String;ZLjava/lang/Integer;)V", "k", "Lcom/disney/wdpro/analytics/v;", "Lcom/disney/wdpro/analytics/o;", "Lkotlinx/coroutines/l0;", "isTimeTrackingEnabled", "Z", "defaultThreshold", "I", "Ljava/util/concurrent/ConcurrentHashMap;", "Lcom/disney/wdpro/analytics/t$d;", "trackingData", "Ljava/util/concurrent/ConcurrentHashMap;", ResidentOffersDataFactory.EMPTY_STRING, "Lcom/disney/wdpro/analytics/r;", "pendingSpinnersSnapshot", "Ljava/util/List;", "Lkotlinx/coroutines/p0;", "scope", "Lkotlinx/coroutines/p0;", "Companion", "d", "a", "c", "b", "analytics_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class t {

    @NotNull
    private static final String ABNORMAL_SPINNER_TERMINATION = "abnormalSpinnerTermination";

    @NotNull
    private static final String ABNORMAL_SPINNER_TERMINATION_VALUE = "1";

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @NotNull
    private static final String LOAD_TIME_EVENT_TYPE = "LoadTimeTracking";

    @NotNull
    private static final String TIME_EVENT_PREFIX = "TimeEvent_";

    @Nullable
    private static volatile t _instance;

    @NotNull
    private final o crashHelper;
    private volatile int defaultThreshold;

    @NotNull
    private final l0 ioDispatcher;
    private volatile boolean isTimeTrackingEnabled;

    @NotNull
    private volatile List<PendingSpinnerEntry> pendingSpinnersSnapshot;

    @NotNull
    private final v pendingStore;

    @NotNull
    private final p0 scope;

    @NotNull
    private final ConcurrentHashMap<String, TrackingInfo> trackingData;

    /* JADX INFO: renamed from: com.disney.wdpro.analytics.t$a, reason: from kotlin metadata */
    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\b\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bR\u0013\u0010\u000b\u001a\u0004\u0018\u00010\u00048F¢\u0006\u0006\u001a\u0004\b\t\u0010\nR\u0014\u0010\r\u001a\u00020\f8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\r\u0010\u000eR\u0014\u0010\u000f\u001a\u00020\f8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u000f\u0010\u000eR\u0014\u0010\u0010\u001a\u00020\f8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0010\u0010\u000eR\u0014\u0010\u0011\u001a\u00020\f8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0011\u0010\u000eR\u0018\u0010\u0012\u001a\u0004\u0018\u00010\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0012\u0010\u0013¨\u0006\u0014"}, d2 = {"Lcom/disney/wdpro/analytics/t$a;", ResidentOffersDataFactory.EMPTY_STRING, "<init>", "()V", "Lcom/disney/wdpro/analytics/t;", "timeTracker", ResidentOffersDataFactory.EMPTY_STRING, "b", "(Lcom/disney/wdpro/analytics/t;)V", "a", "()Lcom/disney/wdpro/analytics/t;", "instance", ResidentOffersDataFactory.EMPTY_STRING, "TIME_EVENT_PREFIX", "Ljava/lang/String;", "LOAD_TIME_EVENT_TYPE", "ABNORMAL_SPINNER_TERMINATION", "ABNORMAL_SPINNER_TERMINATION_VALUE", "_instance", "Lcom/disney/wdpro/analytics/t;", "analytics_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @Nullable
        public final t a() {
            return t._instance;
        }

        public final void b(@NotNull t timeTracker) {
            Intrinsics.checkNotNullParameter(timeTracker, "timeTracker");
            if (t._instance == null) {
                synchronized (this) {
                    try {
                        if (t._instance == null) {
                            t._instance = timeTracker;
                        }
                        Unit unit = Unit.INSTANCE;
                    } catch (Throwable th2) {
                        throw th2;
                    }
                }
            }
        }

        private Companion() {
        }
    }

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\u000e\n\u0002\b\t\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0006\u001a\u0004\b\u0007\u0010\bj\u0002\b\tj\u0002\b\n¨\u0006\u000b"}, d2 = {"Lcom/disney/wdpro/analytics/t$b;", ResidentOffersDataFactory.EMPTY_STRING, ResidentOffersDataFactory.EMPTY_STRING, "value", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "Ljava/lang/String;", "getValue", "()Ljava/lang/String;", "FULL", "PARTIAL", "analytics_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public enum b {
        FULL("full"),
        PARTIAL("partial");

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

        @NotNull
        private final String value;

        b(String str) {
            this.value = str;
        }

        @NotNull
        public static EnumEntries<b> getEntries() {
            return $ENTRIES;
        }

        @NotNull
        public final String getValue() {
            return this.value;
        }
    }

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\u000e\n\u0002\b\u0014\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0006\u001a\u0004\b\u0007\u0010\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010j\u0002\b\u0011j\u0002\b\u0012j\u0002\b\u0013j\u0002\b\u0014j\u0002\b\u0015¨\u0006\u0016"}, d2 = {"Lcom/disney/wdpro/analytics/t$c;", ResidentOffersDataFactory.EMPTY_STRING, ResidentOffersDataFactory.EMPTY_STRING, "value", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "Ljava/lang/String;", "getValue", "()Ljava/lang/String;", "ESERVICES", "COMMERCE", "MA", "PROFILE", "EXPERIENCES", "CONNECTED_PRODUCTS", "DINE", "MOBILE_ORDER", "PHOTOPASS", "PAYMENTS", "RAHYBRID", "SHIELD", "OTHER", "analytics_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public enum c {
        ESERVICES("EServices"),
        COMMERCE("Commerce"),
        MA("MagicAccess"),
        PROFILE("Profile"),
        EXPERIENCES("Experiences"),
        CONNECTED_PRODUCTS("ConnectedProducts"),
        DINE("Dine"),
        MOBILE_ORDER("MobileOrder"),
        PHOTOPASS("PhotoPass"),
        PAYMENTS("Payments"),
        RAHYBRID("RAHybird"),
        SHIELD("Shield"),
        OTHER("Other");

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

        @NotNull
        private final String value;

        c(String str) {
            this.value = str;
        }

        @NotNull
        public static EnumEntries<c> getEntries() {
            return $ENTRIES;
        }

        @NotNull
        public final String getValue() {
            return this.value;
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.analytics.t$d, reason: from toString */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0011\b\u0082\b\u0018\u00002\u00020\u0001B!\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\r\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0010\u001a\u00020\u00042\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017R\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u0007\u0010\u0018\u001a\u0004\b\u0019\u0010\u001a¨\u0006\u001b"}, d2 = {"Lcom/disney/wdpro/analytics/t$d;", ResidentOffersDataFactory.EMPTY_STRING, ResidentOffersDataFactory.EMPTY_STRING, "startTime", ResidentOffersDataFactory.EMPTY_STRING, "forceTracking", ResidentOffersDataFactory.EMPTY_STRING, "customThreshold", "<init>", "(JZLjava/lang/Integer;)V", ResidentOffersDataFactory.EMPTY_STRING, "toString", "()Ljava/lang/String;", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", "J", "c", "()J", "Z", "b", "()Z", "Ljava/lang/Integer;", "a", "()Ljava/lang/Integer;", "analytics_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    private static final /* data */ class TrackingInfo {

        @Nullable
        private final Integer customThreshold;
        private final boolean forceTracking;
        private final long startTime;

        public TrackingInfo(long j, boolean z, @Nullable Integer num) {
            this.startTime = j;
            this.forceTracking = z;
            this.customThreshold = num;
        }

        @Nullable
        /* JADX INFO: renamed from: a, reason: from getter */
        public final Integer getCustomThreshold() {
            return this.customThreshold;
        }

        /* JADX INFO: renamed from: b, reason: from getter */
        public final boolean getForceTracking() {
            return this.forceTracking;
        }

        /* JADX INFO: renamed from: c, reason: from getter */
        public final long getStartTime() {
            return this.startTime;
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof TrackingInfo)) {
                return false;
            }
            TrackingInfo trackingInfo = (TrackingInfo) other;
            return this.startTime == trackingInfo.startTime && this.forceTracking == trackingInfo.forceTracking && Intrinsics.areEqual(this.customThreshold, trackingInfo.customThreshold);
        }

        public int hashCode() {
            int iHashCode = ((Long.hashCode(this.startTime) * 31) + Boolean.hashCode(this.forceTracking)) * 31;
            Integer num = this.customThreshold;
            return iHashCode + (num == null ? 0 : num.hashCode());
        }

        @NotNull
        public String toString() {
            return "TrackingInfo(startTime=" + this.startTime + ", forceTracking=" + this.forceTracking + ", customThreshold=" + this.customThreshold + ")";
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", ResidentOffersDataFactory.EMPTY_STRING, "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.wdpro.analytics.TimeTracker$setConfig$1", f = "TimeTracker.kt", i = {}, l = {156, 157}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class e extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
        final /* synthetic */ u $config;
        Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        e(u uVar, Continuation<? super e> continuation) {
            super(2, continuation);
            this.$config = uVar;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return t.this.new e(this.$config, continuation);
        }

        public final Object invokeSuspend(Object obj) {
            t tVar;
            t tVar2;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                tVar = t.this;
                u uVar = this.$config;
                this.L$0 = tVar;
                this.label = 1;
                obj = uVar.isTimeTrackingEnabled(this);
                if (obj != coroutine_suspended) {
                }
                return coroutine_suspended;
            }
            if (i == 1) {
                tVar = (t) this.L$0;
                ResultKt.throwOnFailure(obj);
            } else {
                if (i != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                tVar2 = (t) this.L$0;
                ResultKt.throwOnFailure(obj);
            }
            tVar2.defaultThreshold = ((Number) obj).intValue();
            boolean unused = t.this.isTimeTrackingEnabled;
            int unused2 = t.this.defaultThreshold;
            return Unit.INSTANCE;
            tVar.isTimeTrackingEnabled = ((Boolean) obj).booleanValue();
            t tVar3 = t.this;
            u uVar2 = this.$config;
            this.L$0 = tVar3;
            this.label = 2;
            Object thresholdMillis = uVar2.getThresholdMillis(this);
            if (thresholdMillis != coroutine_suspended) {
                tVar2 = tVar3;
                obj = thresholdMillis;
                tVar2.defaultThreshold = ((Number) obj).intValue();
                boolean unused3 = t.this.isTimeTrackingEnabled;
                int unused4 = t.this.defaultThreshold;
                return Unit.INSTANCE;
            }
            return coroutine_suspended;
        }

        public final Object invoke(p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    @Inject
    public t(@NotNull v vVar, @NotNull o oVar, @Named("ioDispatcher") @NotNull l0 l0Var) {
        Intrinsics.checkNotNullParameter(vVar, "pendingStore");
        Intrinsics.checkNotNullParameter(oVar, "crashHelper");
        Intrinsics.checkNotNullParameter(l0Var, "ioDispatcher");
        this.pendingStore = vVar;
        this.crashHelper = oVar;
        this.ioDispatcher = l0Var;
        this.isTimeTrackingEnabled = true;
        this.trackingData = new ConcurrentHashMap<>();
        this.pendingSpinnersSnapshot = CollectionsKt.emptyList();
        this.scope = q0.a(l0Var.plus(b3.b((f2) null, 1, (Object) null)));
        INSTANCE.b(this);
    }

    private final Map<String, Object> h(String tag, String className, c teamName, b spinnerType, Map<String, ? extends Object> additionalAttributes) {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("tag", tag);
        linkedHashMap.put("className", className);
        linkedHashMap.put("teamName", teamName.getValue());
        linkedHashMap.put("spinnerType", spinnerType.getValue());
        linkedHashMap.putAll(additionalAttributes);
        return linkedHashMap;
    }

    private final void i() {
        this.pendingSpinnersSnapshot = this.pendingStore.readAll();
        if (this.pendingSpinnersSnapshot.isEmpty()) {
            return;
        }
        this.pendingSpinnersSnapshot.size();
        CollectionsKt.joinToString$default(this.pendingSpinnersSnapshot, (CharSequence) null, (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, new Function1() { // from class: com.disney.wdpro.analytics.s
            public final Object invoke(Object obj) {
                return t.j((PendingSpinnerEntry) obj);
            }
        }, 31, (Object) null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CharSequence j(PendingSpinnerEntry pendingSpinnerEntry) {
        Intrinsics.checkNotNullParameter(pendingSpinnerEntry, "it");
        return pendingSpinnerEntry.getTag();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void o(t tVar, String str, String str2, c cVar, b bVar, Map map, boolean z, Integer num, int i, Object obj) {
        if ((i & 8) != 0) {
            bVar = b.PARTIAL;
        }
        b bVar2 = bVar;
        if ((i & 16) != 0) {
            map = MapsKt.emptyMap();
        }
        Map map2 = map;
        if ((i & 32) != 0) {
            z = false;
        }
        tVar.n(str, str2, cVar, bVar2, map2, z, (i & 64) != 0 ? null : num);
    }

    public static /* synthetic */ void r(t tVar, String str, boolean z, Integer num, int i, Object obj) {
        if ((i & 2) != 0) {
            z = false;
        }
        if ((i & 4) != 0) {
            num = null;
        }
        tVar.q(str, z, num);
    }

    private final String t(String str, String str2) {
        return str + str2;
    }

    public final void k() {
        i();
        List<PendingSpinnerEntry> list = this.pendingSpinnersSnapshot;
        if (list.isEmpty()) {
            return;
        }
        for (PendingSpinnerEntry pendingSpinnerEntry : list) {
            String strT = t(TIME_EVENT_PREFIX, pendingSpinnerEntry.getTag());
            Map<String, Object> mapMutableMapOf = MapsKt.mutableMapOf(new Pair[]{TuplesKt.to("tag", pendingSpinnerEntry.getTag()), TuplesKt.to("className", pendingSpinnerEntry.getClassName()), TuplesKt.to("teamName", pendingSpinnerEntry.getTeamName()), TuplesKt.to("spinnerType", pendingSpinnerEntry.getSpinnerType()), TuplesKt.to(ABNORMAL_SPINNER_TERMINATION, ABNORMAL_SPINNER_TERMINATION_VALUE)});
            mapMutableMapOf.putAll(pendingSpinnerEntry.c());
            if (this.crashHelper.recordCustomEvent(LOAD_TIME_EVENT_TYPE, strT, mapMutableMapOf)) {
                this.pendingStore.remove(pendingSpinnerEntry.getTag());
                pendingSpinnerEntry.getTag();
            } else {
                pendingSpinnerEntry.getTag();
            }
        }
        this.pendingSpinnersSnapshot = CollectionsKt.emptyList();
    }

    public final void l(@NotNull u config) {
        Intrinsics.checkNotNullParameter(config, "config");
        kotlinx.coroutines.i.d(this.scope, (CoroutineContext) null, (r0) null, new e(config, null), 3, (Object) null);
    }

    @JvmOverloads
    public final void m(@NotNull String str, @NotNull String str2, @NotNull c cVar, @NotNull b bVar, @NotNull Map<String, ? extends Object> map) {
        Intrinsics.checkNotNullParameter(str, "tag");
        Intrinsics.checkNotNullParameter(str2, "className");
        Intrinsics.checkNotNullParameter(cVar, "teamName");
        Intrinsics.checkNotNullParameter(bVar, "spinnerType");
        Intrinsics.checkNotNullParameter(map, "additionalAttributes");
        o(this, str, str2, cVar, bVar, map, false, null, 96, null);
    }

    @JvmOverloads
    public final void n(@NotNull String tag, @NotNull String className, @NotNull c teamName, @NotNull b spinnerType, @NotNull Map<String, ? extends Object> additionalAttributes, boolean forceTracking, @Nullable Integer customThreshold) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(className, "className");
        Intrinsics.checkNotNullParameter(teamName, "teamName");
        Intrinsics.checkNotNullParameter(spinnerType, "spinnerType");
        Intrinsics.checkNotNullParameter(additionalAttributes, "additionalAttributes");
        String strT = t(TIME_EVENT_PREFIX, tag);
        Map<String, Object> mapH = h(tag, className, teamName, spinnerType, additionalAttributes);
        this.trackingData.put(tag, new TrackingInfo(System.nanoTime(), forceTracking, customThreshold));
        this.pendingStore.a(new PendingSpinnerEntry(tag, className, teamName.getValue(), spinnerType.getValue(), System.currentTimeMillis(), additionalAttributes, forceTracking, customThreshold));
        this.crashHelper.trackTimedActionStart(strT, mapH);
        Objects.toString(mapH);
    }

    @JvmOverloads
    public final void p(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "tag");
        r(this, str, false, null, 6, null);
    }

    @JvmOverloads
    public final void q(@NotNull String tag, boolean forceTracking, @Nullable Integer customThreshold) {
        int iIntValue;
        Intrinsics.checkNotNullParameter(tag, "tag");
        String strT = t(TIME_EVENT_PREFIX, tag);
        TrackingInfo trackingInfoRemove = this.trackingData.remove(tag);
        this.pendingStore.remove(tag);
        if (trackingInfoRemove == null) {
            return;
        }
        long jNanoTime = (System.nanoTime() - trackingInfoRemove.getStartTime()) / ((long) 1000000);
        boolean z = trackingInfoRemove.getForceTracking() || forceTracking;
        if (customThreshold != null) {
            iIntValue = customThreshold.intValue();
        } else {
            Integer customThreshold2 = trackingInfoRemove.getCustomThreshold();
            iIntValue = customThreshold2 != null ? customThreshold2.intValue() : this.defaultThreshold;
        }
        if (z || (this.isTimeTrackingEnabled && jNanoTime >= iIntValue)) {
            this.crashHelper.trackTimedActionEnd(strT);
        }
    }

    public final void s(@NotNull String tag, @NotNull Map<String, ? extends Object> additionalAttributes) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(additionalAttributes, "additionalAttributes");
        String strT = t(TIME_EVENT_PREFIX, tag);
        this.pendingStore.b(tag, additionalAttributes);
        this.crashHelper.trackTimedActionUpdate(strT, additionalAttributes);
    }
}
