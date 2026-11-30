package qm;

import com.disney.hkdlprofile.constants.HKDLProfileConstants;
import com.disney.id.android.Guest;
import com.disney.wdpro.flutter.park.activities.NotificationCenterActivity;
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

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
@Singleton
@Metadata(d1 = {"\u0000v\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\b\u0007\u0018\u0000 <2\u00020\u0001:\u0004=>?@B#\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0001\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u001c\u0010\u000f\u001a\u00020\r*\u00020\r2\u0006\u0010\u000e\u001a\u00020\rH\u0082\u0004¢\u0006\u0004\b\u000f\u0010\u0010JQ\u0010\u0019\u001a\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u00010\u00172\u0006\u0010\u0011\u001a\u00020\r2\u0006\u0010\u0012\u001a\u00020\r2\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0016\u001a\u00020\u00152\u0014\b\u0002\u0010\u0018\u001a\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u00010\u0017H\u0002¢\u0006\u0004\b\u0019\u0010\u001aJ\u0015\u0010\u001d\u001a\u00020\n2\u0006\u0010\u001c\u001a\u00020\u001b¢\u0006\u0004\b\u001d\u0010\u001eJ]\u0010#\u001a\u00020\n2\u0006\u0010\u0011\u001a\u00020\r2\u0006\u0010\u0012\u001a\u00020\r2\u0006\u0010\u0014\u001a\u00020\u00132\b\b\u0002\u0010\u0016\u001a\u00020\u00152\u0014\b\u0002\u0010\u0018\u001a\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u00010\u00172\b\b\u0002\u0010 \u001a\u00020\u001f2\n\b\u0002\u0010\"\u001a\u0004\u0018\u00010!H\u0007¢\u0006\u0004\b#\u0010$J)\u0010%\u001a\u00020\n2\u0006\u0010\u0011\u001a\u00020\r2\u0012\u0010\u0018\u001a\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u00010\u0017¢\u0006\u0004\b%\u0010&J-\u0010'\u001a\u00020\n2\u0006\u0010\u0011\u001a\u00020\r2\b\b\u0002\u0010 \u001a\u00020\u001f2\n\b\u0002\u0010\"\u001a\u0004\u0018\u00010!H\u0007¢\u0006\u0004\b'\u0010(J\r\u0010)\u001a\u00020\n¢\u0006\u0004\b)\u0010\fR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010*R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010+R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010,R\u0016\u0010-\u001a\u00020\u001f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b-\u0010.R\u0016\u0010/\u001a\u00020!8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b/\u00100R \u00103\u001a\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u000202018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b3\u00104R\u001c\u00107\u001a\b\u0012\u0004\u0012\u000206058\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b7\u00108R\u0014\u0010:\u001a\u0002098\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b:\u0010;¨\u0006A"}, d2 = {"Lqm/r;", "", "Lqm/t;", "pendingStore", "Lqm/n;", "crashHelper", "Lkotlinx/coroutines/l0;", "ioDispatcher", "<init>", "(Lqm/t;Lqm/n;Lkotlinx/coroutines/l0;)V", "", "i", "()V", "", NotificationCenterActivity.NOTIFICATION_ID, "r", "(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;", "tag", "className", "Lqm/r$c;", "teamName", "Lqm/r$b;", "spinnerType", "", "additionalAttributes", "h", "(Ljava/lang/String;Ljava/lang/String;Lqm/r$c;Lqm/r$b;Ljava/util/Map;)Ljava/util/Map;", "Lqm/s;", "config", "l", "(Lqm/s;)V", "", "forceTracking", "", "customThreshold", "m", "(Ljava/lang/String;Ljava/lang/String;Lqm/r$c;Lqm/r$b;Ljava/util/Map;ZLjava/lang/Integer;)V", "q", "(Ljava/lang/String;Ljava/util/Map;)V", "o", "(Ljava/lang/String;ZLjava/lang/Integer;)V", "k", "Lqm/t;", "Lqm/n;", "Lkotlinx/coroutines/l0;", "isTimeTrackingEnabled", "Z", "defaultThreshold", "I", "Ljava/util/concurrent/ConcurrentHashMap;", "Lqm/r$d;", "trackingData", "Ljava/util/concurrent/ConcurrentHashMap;", "", "Lqm/p;", "pendingSpinnersSnapshot", "Ljava/util/List;", "Lkotlinx/coroutines/p0;", "scope", "Lkotlinx/coroutines/p0;", "Companion", "d", "a", "c", "b", "analytics_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class r {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static volatile r _instance;
    private final n crashHelper;
    private volatile int defaultThreshold;
    private final l0 ioDispatcher;
    private volatile boolean isTimeTrackingEnabled;
    private volatile List<PendingSpinnerEntry> pendingSpinnersSnapshot;
    private final t pendingStore;
    private final p0 scope;
    private final ConcurrentHashMap<String, TrackingInfo> trackingData;

    /* JADX INFO: renamed from: qm.r$a, reason: from kotlin metadata */
    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\b\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bR\u0013\u0010\u000b\u001a\u0004\u0018\u00010\u00048F¢\u0006\u0006\u001a\u0004\b\t\u0010\nR\u0014\u0010\r\u001a\u00020\f8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\r\u0010\u000eR\u0014\u0010\u000f\u001a\u00020\f8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u000f\u0010\u000eR\u0014\u0010\u0010\u001a\u00020\f8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0010\u0010\u000eR\u0014\u0010\u0011\u001a\u00020\f8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0011\u0010\u000eR\u0018\u0010\u0012\u001a\u0004\u0018\u00010\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0012\u0010\u0013¨\u0006\u0014"}, d2 = {"Lqm/r$a;", "", "<init>", "()V", "Lqm/r;", "timeTracker", "", "b", "(Lqm/r;)V", "a", "()Lqm/r;", "instance", "", "TIME_EVENT_PREFIX", "Ljava/lang/String;", "LOAD_TIME_EVENT_TYPE", "ABNORMAL_SPINNER_TERMINATION", "ABNORMAL_SPINNER_TERMINATION_VALUE", "_instance", "Lqm/r;", "analytics_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final r a() {
            return r._instance;
        }

        public final void b(r timeTracker) {
            Intrinsics.checkNotNullParameter(timeTracker, "timeTracker");
            if (r._instance == null) {
                synchronized (this) {
                    try {
                        if (r._instance == null) {
                            r._instance = timeTracker;
                        }
                        Unit unit = Unit.INSTANCE;
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            }
        }

        private Companion() {
        }
    }

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\u000e\n\u0002\b\t\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0006\u001a\u0004\b\u0007\u0010\bj\u0002\b\tj\u0002\b\n¨\u0006\u000b"}, d2 = {"Lqm/r$b;", "", "", "value", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "Ljava/lang/String;", "getValue", "()Ljava/lang/String;", "FULL", "PARTIAL", "analytics_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public enum b {
        FULL(Guest.PAYLOAD_FULL),
        PARTIAL("partial");

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());
        private final String value;

        b(String str) {
            this.value = str;
        }

        public static EnumEntries<b> getEntries() {
            return $ENTRIES;
        }

        public final String getValue() {
            return this.value;
        }
    }

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\u000e\n\u0002\b\u0014\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0006\u001a\u0004\b\u0007\u0010\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010j\u0002\b\u0011j\u0002\b\u0012j\u0002\b\u0013j\u0002\b\u0014j\u0002\b\u0015¨\u0006\u0016"}, d2 = {"Lqm/r$c;", "", "", "value", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "Ljava/lang/String;", "getValue", "()Ljava/lang/String;", "ESERVICES", "COMMERCE", "MA", "PROFILE", "EXPERIENCES", "CONNECTED_PRODUCTS", "DINE", "MOBILE_ORDER", "PHOTOPASS", "PAYMENTS", "RAHYBRID", "SHIELD", "OTHER", "analytics_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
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
        private final String value;

        c(String str) {
            this.value = str;
        }

        public static EnumEntries<c> getEntries() {
            return $ENTRIES;
        }

        public final String getValue() {
            return this.value;
        }
    }

    /* JADX INFO: renamed from: qm.r$d, reason: from toString */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0011\b\u0082\b\u0018\u00002\u00020\u0001B!\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\r\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0010\u001a\u00020\u00042\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017R\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u0007\u0010\u0018\u001a\u0004\b\u0019\u0010\u001a¨\u0006\u001b"}, d2 = {"Lqm/r$d;", "", "", "startTime", "", "forceTracking", "", "customThreshold", "<init>", "(JZLjava/lang/Integer;)V", "", "toString", "()Ljava/lang/String;", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", "J", "c", "()J", "Z", "b", "()Z", "Ljava/lang/Integer;", "a", "()Ljava/lang/Integer;", "analytics_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    private static final /* data */ class TrackingInfo {
        private final Integer customThreshold;
        private final boolean forceTracking;
        private final long startTime;

        public TrackingInfo(long j, boolean z, Integer num) {
            this.startTime = j;
            this.forceTracking = z;
            this.customThreshold = num;
        }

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

        public boolean equals(Object other) {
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

        public String toString() {
            return "TrackingInfo(startTime=" + this.startTime + ", forceTracking=" + this.forceTracking + ", customThreshold=" + this.customThreshold + ")";
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.wdpro.analytics.TimeTracker$setConfig$1", f = "TimeTracker.kt", i = {}, l = {156, 157}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class e extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
        final /* synthetic */ s $config;
        Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        e(s sVar, Continuation<? super e> continuation) {
            super(2, continuation);
            this.$config = sVar;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return r.this.new e(this.$config, continuation);
        }

        public final Object invokeSuspend(Object obj) {
            r rVar;
            r rVar2;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                rVar = r.this;
                s sVar = this.$config;
                this.L$0 = rVar;
                this.label = 1;
                obj = sVar.isTimeTrackingEnabled(this);
                if (obj != coroutine_suspended) {
                }
                return coroutine_suspended;
            }
            if (i == 1) {
                rVar = (r) this.L$0;
                ResultKt.throwOnFailure(obj);
            } else {
                if (i != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                rVar2 = (r) this.L$0;
                ResultKt.throwOnFailure(obj);
            }
            rVar2.defaultThreshold = ((Number) obj).intValue();
            boolean unused = r.this.isTimeTrackingEnabled;
            int unused2 = r.this.defaultThreshold;
            return Unit.INSTANCE;
            rVar.isTimeTrackingEnabled = ((Boolean) obj).booleanValue();
            r rVar3 = r.this;
            s sVar2 = this.$config;
            this.L$0 = rVar3;
            this.label = 2;
            Object thresholdMillis = sVar2.getThresholdMillis(this);
            if (thresholdMillis != coroutine_suspended) {
                rVar2 = rVar3;
                obj = thresholdMillis;
                rVar2.defaultThreshold = ((Number) obj).intValue();
                boolean unused3 = r.this.isTimeTrackingEnabled;
                int unused4 = r.this.defaultThreshold;
                return Unit.INSTANCE;
            }
            return coroutine_suspended;
        }

        public final Object invoke(p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    @Inject
    public r(t tVar, n nVar, @Named("ioDispatcher") l0 l0Var) {
        Intrinsics.checkNotNullParameter(tVar, "pendingStore");
        Intrinsics.checkNotNullParameter(nVar, "crashHelper");
        Intrinsics.checkNotNullParameter(l0Var, "ioDispatcher");
        this.pendingStore = tVar;
        this.crashHelper = nVar;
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
        this.pendingSpinnersSnapshot = this.pendingStore.b();
        if (this.pendingSpinnersSnapshot.isEmpty()) {
            return;
        }
        this.pendingSpinnersSnapshot.size();
        CollectionsKt.joinToString$default(this.pendingSpinnersSnapshot, (CharSequence) null, (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, new Function1() { // from class: qm.q
            public final Object invoke(Object obj) {
                return r.j((PendingSpinnerEntry) obj);
            }
        }, 31, (Object) null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CharSequence j(PendingSpinnerEntry pendingSpinnerEntry) {
        Intrinsics.checkNotNullParameter(pendingSpinnerEntry, "it");
        return pendingSpinnerEntry.getTag();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void n(r rVar, String str, String str2, c cVar, b bVar, Map map, boolean z, Integer num, int i, Object obj) {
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
        rVar.m(str, str2, cVar, bVar2, map2, z, (i & 64) != 0 ? null : num);
    }

    public static /* synthetic */ void p(r rVar, String str, boolean z, Integer num, int i, Object obj) {
        if ((i & 2) != 0) {
            z = false;
        }
        if ((i & 4) != 0) {
            num = null;
        }
        rVar.o(str, z, num);
    }

    private final String r(String str, String str2) {
        return str + str2;
    }

    public final void k() {
        i();
        List<PendingSpinnerEntry> list = this.pendingSpinnersSnapshot;
        if (list.isEmpty()) {
            return;
        }
        for (PendingSpinnerEntry pendingSpinnerEntry : list) {
            String strR = r("TimeEvent_", pendingSpinnerEntry.getTag());
            Map<String, Object> mapMutableMapOf = MapsKt.mutableMapOf(new Pair[]{TuplesKt.to("tag", pendingSpinnerEntry.getTag()), TuplesKt.to("className", pendingSpinnerEntry.getClassName()), TuplesKt.to("teamName", pendingSpinnerEntry.getTeamName()), TuplesKt.to("spinnerType", pendingSpinnerEntry.getSpinnerType()), TuplesKt.to("abnormalSpinnerTermination", HKDLProfileConstants.APIConstants.Cookie.SHOW_HYBRID_NAV_BAR)});
            mapMutableMapOf.putAll(pendingSpinnerEntry.c());
            if (this.crashHelper.recordCustomEvent("LoadTimeTracking", strR, mapMutableMapOf)) {
                this.pendingStore.remove(pendingSpinnerEntry.getTag());
                pendingSpinnerEntry.getTag();
            } else {
                pendingSpinnerEntry.getTag();
            }
        }
        this.pendingSpinnersSnapshot = CollectionsKt.emptyList();
    }

    public final void l(s config) {
        Intrinsics.checkNotNullParameter(config, "config");
        kotlinx.coroutines.i.d(this.scope, (CoroutineContext) null, (r0) null, new e(config, null), 3, (Object) null);
    }

    @JvmOverloads
    public final void m(String tag, String className, c teamName, b spinnerType, Map<String, ? extends Object> additionalAttributes, boolean forceTracking, Integer customThreshold) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(className, "className");
        Intrinsics.checkNotNullParameter(teamName, "teamName");
        Intrinsics.checkNotNullParameter(spinnerType, "spinnerType");
        Intrinsics.checkNotNullParameter(additionalAttributes, "additionalAttributes");
        String strR = r("TimeEvent_", tag);
        Map<String, Object> mapH = h(tag, className, teamName, spinnerType, additionalAttributes);
        this.trackingData.put(tag, new TrackingInfo(System.nanoTime(), forceTracking, customThreshold));
        this.pendingStore.c(new PendingSpinnerEntry(tag, className, teamName.getValue(), spinnerType.getValue(), System.currentTimeMillis(), additionalAttributes, forceTracking, customThreshold));
        this.crashHelper.trackTimedActionStart(strR, mapH);
        Objects.toString(mapH);
    }

    @JvmOverloads
    public final void o(String tag, boolean forceTracking, Integer customThreshold) {
        int iIntValue;
        Intrinsics.checkNotNullParameter(tag, "tag");
        String strR = r("TimeEvent_", tag);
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
            this.crashHelper.trackTimedActionEnd(strR);
        }
    }

    public final void q(String tag, Map<String, ? extends Object> additionalAttributes) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(additionalAttributes, "additionalAttributes");
        String strR = r("TimeEvent_", tag);
        this.pendingStore.a(tag, additionalAttributes);
        this.crashHelper.trackTimedActionUpdate(strR, additionalAttributes);
    }
}
