package cj;

import com.contentsquare.android.core.features.config.model.JsonConfig;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
@Metadata(d1 = {"\u0000z\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\f\b\u0000\u0018\u0000 $2\u00020\u00012\u00020\u0002:\u00016BQ\u0012\b\b\u0001\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\n\u001a\u00020\t\u0012\u0006\u0010\f\u001a\u00020\u000b\u0012\u0006\u0010\u000e\u001a\u00020\r\u0012\u0006\u0010\u0010\u001a\u00020\u000f\u0012\u0006\u0010\u0012\u001a\u00020\u0011\u0012\u0006\u0010\u0014\u001a\u00020\u0013¢\u0006\u0004\b\u0015\u0010\u0016J\u001b\u0010\u001a\u001a\u00020\u00192\n\u0010\u0018\u001a\u0006\u0012\u0002\b\u00030\u0017H\u0002¢\u0006\u0004\b\u001a\u0010\u001bJ\u000f\u0010\u001c\u001a\u00020\u0019H\u0002¢\u0006\u0004\b\u001c\u0010\u001dJ\u000f\u0010\u001e\u001a\u00020\u0019H\u0002¢\u0006\u0004\b\u001e\u0010\u001dJ\u001b\u0010 \u001a\u00020\u001f2\n\u0010\u0018\u001a\u0006\u0012\u0002\b\u00030\u0017H\u0002¢\u0006\u0004\b \u0010!J\u000f\u0010\"\u001a\u00020\u001fH\u0002¢\u0006\u0004\b\"\u0010#J\u001b\u0010$\u001a\u00020\u001f2\n\u0010\u0018\u001a\u0006\u0012\u0002\b\u00030\u0017H\u0002¢\u0006\u0004\b$\u0010!J\u000f\u0010%\u001a\u00020\u0019H\u0002¢\u0006\u0004\b%\u0010\u001dJ\u001b\u0010&\u001a\u00020\u001f2\n\u0010\u0018\u001a\u0006\u0012\u0002\b\u00030\u0017H\u0002¢\u0006\u0004\b&\u0010!J\u001b\u0010'\u001a\u00020\u001f2\n\u0010\u0018\u001a\u0006\u0012\u0002\b\u00030\u0017H\u0002¢\u0006\u0004\b'\u0010!J\u000f\u0010(\u001a\u00020\u001fH\u0002¢\u0006\u0004\b(\u0010#J\u001f\u0010*\u001a\u0006\u0012\u0002\b\u00030\u00172\n\u0010)\u001a\u0006\u0012\u0002\b\u00030\u0017H\u0002¢\u0006\u0004\b*\u0010+J\u001f\u0010,\u001a\u0006\u0012\u0002\b\u00030\u00172\n\u0010)\u001a\u0006\u0012\u0002\b\u00030\u0017H\u0002¢\u0006\u0004\b,\u0010+J!\u0010-\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u00172\n\u0010)\u001a\u0006\u0012\u0002\b\u00030\u0017H\u0002¢\u0006\u0004\b-\u0010+J\u001f\u0010.\u001a\u0006\u0012\u0002\b\u00030\u00172\n\u0010\u0018\u001a\u0006\u0012\u0002\b\u00030\u0017H\u0007¢\u0006\u0004\b.\u0010+J\u0017\u00101\u001a\u00020\u00192\u0006\u00100\u001a\u00020/H\u0016¢\u0006\u0004\b1\u00102J!\u00103\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u00172\n\u0010)\u001a\u0006\u0012\u0002\b\u00030\u0017H\u0016¢\u0006\u0004\b3\u0010+J\u001b\u00106\u001a\u0002042\u0006\u00105\u001a\u000204H\u0096@ø\u0001\u0000¢\u0006\u0004\b6\u00107R\"\u0010\u0004\u001a\u00020\u00038\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b6\u00108\u001a\u0004\b9\u0010:\"\u0004\b;\u0010<R\u0014\u0010\b\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b3\u0010=R\u0014\u0010\n\u001a\u00020\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b1\u0010>R\u0014\u0010\f\u001a\u00020\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b%\u0010?R\u0014\u0010\u000e\u001a\u00020\r8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\"\u0010@R\u0014\u0010\u0010\u001a\u00020\u000f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b.\u0010AR\u0014\u0010\u0012\u001a\u00020\u00118\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bB\u0010CR\u0014\u0010\u0014\u001a\u00020\u00138\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bD\u0010ER\u0014\u0010H\u001a\u00020F8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001c\u0010GR\u001c\u0010J\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u00178\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b(\u0010IR$\u0010O\u001a\u00020K2\u0006\u0010L\u001a\u00020K8\u0006@BX\u0086\u000e¢\u0006\f\n\u0004\b&\u0010M\u001a\u0004\bB\u0010NR$\u0010P\u001a\u00020K2\u0006\u0010L\u001a\u00020K8\u0006@BX\u0086\u000e¢\u0006\f\n\u0004\b'\u0010M\u001a\u0004\bD\u0010NR\u0016\u0010R\u001a\u00020\u001f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b,\u0010QR(\u0010S\u001a\u00020\u001f8\u0006@\u0006X\u0087\u000e¢\u0006\u0018\n\u0004\b*\u0010Q\u0012\u0004\bV\u0010\u001d\u001a\u0004\bS\u0010#\"\u0004\bT\u0010U\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006W"}, d2 = {"Lcj/a;", "Lpi/d;", "Lbj/d$b;", "Lcj/d;", "sessionStorage", "Lcj/e;", "userIdHelper", "Lpi/b;", "analyticsPipeline", "Lpi/c;", "eventProvider", "Lxi/b;", "configuration", "Lej/d;", "buildInformation", "Lbj/a;", "eventsStatusPrefsHelper", "Lbj/d;", "preferencesStore", "Lvi/a;", "heapBridge", "<init>", "(Lcj/d;Lcj/e;Lpi/b;Lpi/c;Lxi/b;Lej/d;Lbj/a;Lbj/d;Lvi/a;)V", "Lri/a$a;", "builder", "", "r", "(Lri/a$a;)V", "i", "()V", "q", "", "p", "(Lri/a$a;)Z", "e", "()Z", "o", com.baidu.mapsdkplatform.comapi.d.a, "k", "l", "j", "actionEventBuilder", "n", "(Lri/a$a;)Lri/a$a;", "m", "s", "f", "Lbj/c;", "key", "c", "(Lbj/c;)V", "b", "Lri/a;", "actionEvent", "a", "(Lri/a;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcj/d;", "getSessionStorage", "()Lcj/d;", "setSessionStorage", "(Lcj/d;)V", "Lpi/b;", "Lpi/c;", "Lxi/b;", "Lej/d;", "Lbj/a;", "g", "Lbj/d;", "h", "Lvi/a;", "Laj/c;", "Laj/c;", "logger", "Lri/a$a;", "lastScreenViewBuilder", "", "<set-?>", "I", "()I", "screenNumber", "sessionId", "Z", "isFirstEventConsumed", "isAppHidden", "setAppHidden", "(Z)V", "isAppHidden$annotations", "core_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class a implements pi.d, bj.d.b {

    /* JADX INFO: renamed from: o, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private d sessionStorage;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final pi.b analyticsPipeline;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private final pi.c eventProvider;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private final xi.b configuration;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    private final ej.d buildInformation;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    private final bj.a eventsStatusPrefsHelper;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    private final bj.d preferencesStore;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    private final vi.a heapBridge;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    private final aj.c logger;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    private ri.a.AbstractC0243a<?> lastScreenViewBuilder;

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    private int screenNumber;

    /* JADX INFO: renamed from: l, reason: from kotlin metadata */
    private int sessionId;

    /* JADX INFO: renamed from: m, reason: from kotlin metadata */
    private boolean isFirstEventConsumed;

    /* JADX INFO: renamed from: n, reason: from kotlin metadata */
    private boolean isAppHidden;

    /* JADX INFO: renamed from: cj.a$a, reason: collision with other inner class name and from kotlin metadata */
    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0010\b\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001b\u0010\u0007\u001a\u00020\u00062\n\u0010\u0005\u001a\u0006\u0012\u0002\b\u00030\u0004H\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u001b\u0010\t\u001a\u00020\u00062\n\u0010\u0005\u001a\u0006\u0012\u0002\b\u00030\u0004H\u0002¢\u0006\u0004\b\t\u0010\bJ\u001b\u0010\n\u001a\u00020\u00062\n\u0010\u0005\u001a\u0006\u0012\u0002\b\u00030\u0004H\u0002¢\u0006\u0004\b\n\u0010\bJ\u001b\u0010\u000b\u001a\u00020\u00062\n\u0010\u0005\u001a\u0006\u0012\u0002\b\u00030\u0004H\u0002¢\u0006\u0004\b\u000b\u0010\bJ\u001b\u0010\f\u001a\u00020\u00062\n\u0010\u0005\u001a\u0006\u0012\u0002\b\u00030\u0004H\u0002¢\u0006\u0004\b\f\u0010\bJ\u000f\u0010\r\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\r\u0010\u000eR\u0014\u0010\u0010\u001a\u00020\u000f8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0010\u0010\u0011¨\u0006\u0012"}, d2 = {"Lcj/a$a;", "", "<init>", "()V", "Lri/a$a;", "builder", "", "k", "(Lri/a$a;)Z", "g", "h", "i", "j", "l", "()Z", "", "DEVELOPER_SESSION_TIMEOUT_NEAR_0", "I", "core_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final boolean g(ri.a.AbstractC0243a<?> builder) {
            return builder.getEventAction() == 2;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final boolean h(ri.a.AbstractC0243a<?> builder) {
            return builder.getEventAction() == 1;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final boolean i(ri.a.AbstractC0243a<?> builder) {
            return builder.getEventAction() == 0;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final boolean j(ri.a.AbstractC0243a<?> builder) {
            return builder.getEventAction() == -2;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final boolean k(ri.a.AbstractC0243a<?> builder) {
            return builder.getEventAction() == 4;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final boolean l() {
            return xi.c.a(ni.a.INSTANCE.a(), "unified_session_definition");
        }

        private Companion() {
        }
    }

    public a(d dVar, e eVar, pi.b bVar, pi.c cVar, xi.b bVar2, ej.d dVar2, bj.a aVar, bj.d dVar3, vi.a aVar2) {
        Intrinsics.checkNotNullParameter(dVar, "sessionStorage");
        Intrinsics.checkNotNullParameter(eVar, "userIdHelper");
        Intrinsics.checkNotNullParameter(bVar, "analyticsPipeline");
        Intrinsics.checkNotNullParameter(cVar, "eventProvider");
        Intrinsics.checkNotNullParameter(bVar2, "configuration");
        Intrinsics.checkNotNullParameter(dVar2, "buildInformation");
        Intrinsics.checkNotNullParameter(aVar, "eventsStatusPrefsHelper");
        Intrinsics.checkNotNullParameter(dVar3, "preferencesStore");
        Intrinsics.checkNotNullParameter(aVar2, "heapBridge");
        this.sessionStorage = dVar;
        this.analyticsPipeline = bVar;
        this.eventProvider = cVar;
        this.configuration = bVar2;
        this.buildInformation = dVar2;
        this.eventsStatusPrefsHelper = aVar;
        this.preferencesStore = dVar3;
        this.heapBridge = aVar2;
        aj.c cVar2 = new aj.c("Session");
        this.logger = cVar2;
        this.screenNumber = this.sessionStorage.a();
        this.sessionId = this.sessionStorage.b();
        this.isAppHidden = true;
        bVar.a(this);
        dVar3.n(this);
        bj.c cVar3 = bj.c.LAST_APP_VERSION_NUMBER;
        if (!dVar3.a(cVar3)) {
            dVar3.k(cVar3, dVar2.e());
        }
        cVar2.j("Starting with user id: " + eVar.b() + ", session number: " + this.sessionId);
    }

    private final void d() {
        ri.a.AbstractC0243a<?> abstractC0243aD = this.eventProvider.d(false);
        if (abstractC0243aD != null) {
            this.logger.f("addNewHeapSessionStartEventToThePipeline setShouldStartNewSession(false)");
            this.analyticsPipeline.b(abstractC0243aD);
        }
    }

    private final boolean e() {
        bj.d dVar = this.preferencesStore;
        bj.c cVar = bj.c.LAST_APP_VERSION_NUMBER;
        long jE = dVar.e(cVar, -1L);
        long jE2 = this.buildInformation.e();
        if (jE != jE2) {
            this.preferencesStore.k(cVar, jE2);
        }
        return jE != jE2;
    }

    private final void i() {
        this.logger.f("incrementScreenNumber");
        d dVar = this.sessionStorage;
        int i = this.screenNumber + 1;
        this.screenNumber = i;
        dVar.c(i);
    }

    private final boolean j() {
        return this.heapBridge.e() || !INSTANCE.l();
    }

    private final boolean k(ri.a.AbstractC0243a<?> builder) {
        boolean z = this.isFirstEventConsumed || !INSTANCE.g(builder);
        this.isFirstEventConsumed = true;
        return z;
    }

    private final boolean l(ri.a.AbstractC0243a<?> builder) {
        return (INSTANCE.j(builder) || this.eventProvider.b(builder)) ? false : true;
    }

    private final ri.a.AbstractC0243a<?> m(ri.a.AbstractC0243a<?> actionEventBuilder) {
        if (INSTANCE.k(actionEventBuilder)) {
            i();
        }
        return actionEventBuilder;
    }

    private final ri.a.AbstractC0243a<?> n(ri.a.AbstractC0243a<?> actionEventBuilder) {
        r(actionEventBuilder);
        if (!k(actionEventBuilder) || !o(actionEventBuilder)) {
            return actionEventBuilder;
        }
        ri.a.AbstractC0243a<?> abstractC0243aF = f(actionEventBuilder);
        q();
        return abstractC0243aF;
    }

    private final boolean o(ri.a.AbstractC0243a<?> builder) {
        this.logger.f("shouldStartNewSession: ".concat(builder.getClass().getSimpleName()));
        if (!this.heapBridge.e() || !this.heapBridge.d() || !l(builder)) {
            return p(builder);
        }
        vi.b.C0257b c0257bB = this.heapBridge.b();
        vi.b.C0257b c0257bC = this.heapBridge.c();
        if (c0257bC == null) {
            this.logger.f("shouldStartNewSession: metadata null, doing legacy");
            return p(builder);
        }
        boolean z = false;
        boolean z2 = this.sessionId == 1 && c0257bB == null && this.eventsStatusPrefsHelper.b() == 0;
        if (!z2 && !Intrinsics.areEqual(c0257bB, c0257bC)) {
            z = true;
        }
        this.logger.f("shouldStartNewSession: new session: " + z + ", isFirstAppStart: " + z2);
        if (z) {
            Companion companion = INSTANCE;
            if (!companion.k(builder) && !companion.h(builder)) {
                d();
            }
        }
        if (z) {
            this.logger.f("shouldStartNewSession: new Heap session detected");
        }
        return z;
    }

    /* JADX WARN: Code duplicated, block: B:14:0x0039  */
    /* JADX WARN: Code duplicated, block: B:16:0x0041  */
    /* JADX WARN: Code duplicated, block: B:18:0x005b  */
    /* JADX WARN: Code duplicated, block: B:26:0x007f  */
    /* JADX WARN: Code duplicated, block: B:27:0x0082  */
    /* JADX WARN: Code duplicated, block: B:30:0x008b  */
    /* JADX WARN: Code duplicated, block: B:32:0x008e  */
    /* JADX WARN: Instruction removed from duplicated block: B:16:0x0041, please report this as an issue */
    private final boolean p(ri.a.AbstractC0243a<?> builder) {
        Companion companion;
        int sessionTimeout;
        long jB = this.eventsStatusPrefsHelper.b();
        this.eventsStatusPrefsHelper.i(builder.getTimestamp());
        JsonConfig.ProjectConfiguration projectConfigurationB = this.configuration.b();
        boolean z = false;
        if (jB != 0 && projectConfigurationB != null) {
            if (j()) {
                Companion companion2 = INSTANCE;
                if (companion2.h(builder) || companion2.i(builder) || companion2.j(builder)) {
                    companion = INSTANCE;
                    if (companion.j(builder)) {
                        boolean zC = this.eventProvider.c(builder);
                        this.logger.f("shouldStartNewSessionLegacy: HeapSessionStart: " + zC);
                        return zC;
                    }
                    if (!companion.i(builder) && e()) {
                        this.logger.f("shouldStartNewSessionLegacy: new version detected");
                        return true;
                    }
                    long timestamp = builder.getTimestamp() - jB;
                    if (this.preferencesStore.b(bj.c.DEVELOPER_SESSION_TIMEOUT_TO_0, false)) {
                        sessionTimeout = 500;
                    } else {
                        sessionTimeout = projectConfigurationB.getSessionTimeout();
                    }
                    z = timestamp >= ((long) sessionTimeout);
                    if (z) {
                        this.logger.f("shouldStartNewSessionLegacy: timeout, new session needed");
                    }
                }
            } else {
                companion = INSTANCE;
                if (companion.j(builder)) {
                    boolean zC2 = this.eventProvider.c(builder);
                    this.logger.f("shouldStartNewSessionLegacy: HeapSessionStart: " + zC2);
                    return zC2;
                }
                if (!companion.i(builder)) {
                }
                long timestamp2 = builder.getTimestamp() - jB;
                if (this.preferencesStore.b(bj.c.DEVELOPER_SESSION_TIMEOUT_TO_0, false)) {
                    sessionTimeout = 500;
                } else {
                    sessionTimeout = projectConfigurationB.getSessionTimeout();
                }
                if (timestamp2 >= ((long) sessionTimeout)) {
                }
                if (z) {
                    this.logger.f("shouldStartNewSessionLegacy: timeout, new session needed");
                }
            }
        }
        return z;
    }

    private final void q() {
        d dVar = this.sessionStorage;
        int i = this.sessionId + 1;
        this.sessionId = i;
        dVar.d(i);
        this.screenNumber = 0;
        this.sessionStorage.c(0);
        this.preferencesStore.h(bj.c.FORGET_ME, false);
        this.logger.j("Starting session number: " + this.sessionId);
    }

    private final void r(ri.a.AbstractC0243a<?> builder) {
        Companion companion = INSTANCE;
        if (companion.h(builder) || companion.k(builder)) {
            this.isAppHidden = false;
        } else if (companion.g(builder)) {
            this.isAppHidden = true;
        }
    }

    private final ri.a.AbstractC0243a<?> s(ri.a.AbstractC0243a<?> actionEventBuilder) {
        Companion companion = INSTANCE;
        if (!companion.j(actionEventBuilder)) {
            if (companion.k(actionEventBuilder)) {
                this.lastScreenViewBuilder = actionEventBuilder;
            }
            actionEventBuilder.q(this.sessionId);
            actionEventBuilder.p(this.screenNumber);
            return actionEventBuilder;
        }
        ri.a.AbstractC0243a<?> abstractC0243a = this.lastScreenViewBuilder;
        if (abstractC0243a == null || this.eventProvider.b(abstractC0243a)) {
            return null;
        }
        i();
        abstractC0243a.q(this.sessionId);
        abstractC0243a.p(this.screenNumber);
        this.preferencesStore.k(bj.c.SCREEN_TIMESTAMP, actionEventBuilder.getTimestamp());
        return abstractC0243a;
    }

    @Override // pi.d
    public Object a(ri.a aVar, Continuation<? super ri.a> continuation) {
        return this.eventProvider.a(this.heapBridge, aVar, continuation);
    }

    @Override // pi.d
    public ri.a.AbstractC0243a<?> b(ri.a.AbstractC0243a<?> actionEventBuilder) {
        Intrinsics.checkNotNullParameter(actionEventBuilder, "actionEventBuilder");
        return s(m(n(actionEventBuilder)));
    }

    @Override // bj.d.b
    public void c(bj.c key) {
        Intrinsics.checkNotNullParameter(key, "key");
        bj.c cVar = bj.c.SESSION_ID;
        if (key != cVar || this.preferencesStore.a(cVar)) {
            return;
        }
        this.sessionId = this.sessionStorage.b();
        this.screenNumber = this.sessionStorage.a();
        this.logger.j("Starting session number: " + this.sessionId);
    }

    public final ri.a.AbstractC0243a<?> f(ri.a.AbstractC0243a<?> builder) {
        ri.a.AbstractC0243a<?> abstractC0243a;
        Intrinsics.checkNotNullParameter(builder, "builder");
        if (!j()) {
            Companion companion = INSTANCE;
            if (!companion.k(builder) && !companion.h(builder) && !companion.j(builder) && !this.isAppHidden && (abstractC0243a = this.lastScreenViewBuilder) != null) {
                this.analyticsPipeline.b(builder);
                abstractC0243a.r(builder.getTimestamp() - 1);
                this.preferencesStore.k(bj.c.SCREEN_TIMESTAMP, abstractC0243a.getTimestamp());
                return abstractC0243a;
            }
        }
        return builder;
    }

    /* JADX INFO: renamed from: g, reason: from getter */
    public final int getScreenNumber() {
        return this.screenNumber;
    }

    /* JADX INFO: renamed from: h, reason: from getter */
    public final int getSessionId() {
        return this.sessionId;
    }
}
