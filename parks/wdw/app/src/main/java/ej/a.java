package ej;

import com.contentsquare.android.core.features.config.model.JsonConfig;
import com.disney.wdpro.ticket_sales_managers.ResidentOffersDataFactory;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes13.dex */
@Metadata(d1 = {"\u0000z\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\f\b\u0000\u0018\u0000 $2\u00020\u00012\u00020\u0002:\u00013BQ\u0012\b\b\u0001\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\n\u001a\u00020\t\u0012\u0006\u0010\f\u001a\u00020\u000b\u0012\u0006\u0010\u000e\u001a\u00020\r\u0012\u0006\u0010\u0010\u001a\u00020\u000f\u0012\u0006\u0010\u0012\u001a\u00020\u0011\u0012\u0006\u0010\u0014\u001a\u00020\u0013¢\u0006\u0004\b\u0015\u0010\u0016J\u001b\u0010\u001a\u001a\u00020\u00192\n\u0010\u0018\u001a\u0006\u0012\u0002\b\u00030\u0017H\u0002¢\u0006\u0004\b\u001a\u0010\u001bJ\u000f\u0010\u001c\u001a\u00020\u0019H\u0002¢\u0006\u0004\b\u001c\u0010\u001dJ\u000f\u0010\u001e\u001a\u00020\u0019H\u0002¢\u0006\u0004\b\u001e\u0010\u001dJ\u001b\u0010 \u001a\u00020\u001f2\n\u0010\u0018\u001a\u0006\u0012\u0002\b\u00030\u0017H\u0002¢\u0006\u0004\b \u0010!J\u000f\u0010\"\u001a\u00020\u001fH\u0002¢\u0006\u0004\b\"\u0010#J\u001b\u0010$\u001a\u00020\u001f2\n\u0010\u0018\u001a\u0006\u0012\u0002\b\u00030\u0017H\u0002¢\u0006\u0004\b$\u0010!J\u000f\u0010%\u001a\u00020\u0019H\u0002¢\u0006\u0004\b%\u0010\u001dJ\u001b\u0010&\u001a\u00020\u001f2\n\u0010\u0018\u001a\u0006\u0012\u0002\b\u00030\u0017H\u0002¢\u0006\u0004\b&\u0010!J\u001b\u0010'\u001a\u00020\u001f2\n\u0010\u0018\u001a\u0006\u0012\u0002\b\u00030\u0017H\u0002¢\u0006\u0004\b'\u0010!J\u000f\u0010(\u001a\u00020\u001fH\u0002¢\u0006\u0004\b(\u0010#J\u001f\u0010*\u001a\u0006\u0012\u0002\b\u00030\u00172\n\u0010)\u001a\u0006\u0012\u0002\b\u00030\u0017H\u0002¢\u0006\u0004\b*\u0010+J\u001f\u0010,\u001a\u0006\u0012\u0002\b\u00030\u00172\n\u0010)\u001a\u0006\u0012\u0002\b\u00030\u0017H\u0002¢\u0006\u0004\b,\u0010+J!\u0010-\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u00172\n\u0010)\u001a\u0006\u0012\u0002\b\u00030\u0017H\u0002¢\u0006\u0004\b-\u0010+J\u001f\u0010.\u001a\u0006\u0012\u0002\b\u00030\u00172\n\u0010\u0018\u001a\u0006\u0012\u0002\b\u00030\u0017H\u0007¢\u0006\u0004\b.\u0010+J\u0017\u00101\u001a\u00020\u00192\u0006\u00100\u001a\u00020/H\u0016¢\u0006\u0004\b1\u00102J!\u00103\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u00172\n\u0010)\u001a\u0006\u0012\u0002\b\u00030\u0017H\u0016¢\u0006\u0004\b3\u0010+J\u001b\u00106\u001a\u0002042\u0006\u00105\u001a\u000204H\u0096@ø\u0001\u0000¢\u0006\u0004\b6\u00107R\"\u0010\u0004\u001a\u00020\u00038\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b3\u00108\u001a\u0004\b9\u0010:\"\u0004\b;\u0010<R\u0014\u0010\b\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b6\u0010=R\u0014\u0010\n\u001a\u00020\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b%\u0010>R\u0014\u0010\f\u001a\u00020\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\"\u0010?R\u0014\u0010\u000e\u001a\u00020\r8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b.\u0010@R\u0014\u0010\u0010\u001a\u00020\u000f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bA\u0010BR\u0014\u0010\u0012\u001a\u00020\u00118\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bC\u0010DR\u0014\u0010\u0014\u001a\u00020\u00138\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001c\u0010ER\u0014\u0010H\u001a\u00020F8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b(\u0010GR\u001c\u0010J\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u00178\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b&\u0010IR$\u0010O\u001a\u00020K2\u0006\u0010L\u001a\u00020K8\u0006@BX\u0086\u000e¢\u0006\f\n\u0004\b'\u0010M\u001a\u0004\bA\u0010NR$\u0010P\u001a\u00020K2\u0006\u0010L\u001a\u00020K8\u0006@BX\u0086\u000e¢\u0006\f\n\u0004\b1\u0010M\u001a\u0004\bC\u0010NR\u0016\u0010R\u001a\u00020\u001f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b,\u0010QR(\u0010S\u001a\u00020\u001f8\u0006@\u0006X\u0087\u000e¢\u0006\u0018\n\u0004\b*\u0010Q\u0012\u0004\bV\u0010\u001d\u001a\u0004\bS\u0010#\"\u0004\bT\u0010U\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006W"}, d2 = {"Lej/a;", "Lri/d;", "Ldj/d$b;", "Lej/d;", "sessionStorage", "Lej/e;", "userIdHelper", "Lri/b;", "analyticsPipeline", "Lri/c;", "eventProvider", "Lzi/b;", "configuration", "Lgj/d;", "buildInformation", "Ldj/a;", "eventsStatusPrefsHelper", "Ldj/d;", "preferencesStore", "Lxi/a;", "heapBridge", "<init>", "(Lej/d;Lej/e;Lri/b;Lri/c;Lzi/b;Lgj/d;Ldj/a;Ldj/d;Lxi/a;)V", "Lti/a$a;", "builder", ResidentOffersDataFactory.EMPTY_STRING, "r", "(Lti/a$a;)V", "h", "()V", "q", ResidentOffersDataFactory.EMPTY_STRING, "p", "(Lti/a$a;)Z", "d", "()Z", "o", "c", "j", "k", "i", "actionEventBuilder", "n", "(Lti/a$a;)Lti/a$a;", "m", "s", "e", "Ldj/c;", "key", "l", "(Ldj/c;)V", "a", "Lti/a;", "actionEvent", "b", "(Lti/a;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lej/d;", "getSessionStorage", "()Lej/d;", "setSessionStorage", "(Lej/d;)V", "Lri/b;", "Lri/c;", "Lzi/b;", "Lgj/d;", "f", "Ldj/a;", "g", "Ldj/d;", "Lxi/a;", "Lcj/c;", "Lcj/c;", "logger", "Lti/a$a;", "lastScreenViewBuilder", ResidentOffersDataFactory.EMPTY_STRING, "<set-?>", "I", "()I", "screenNumber", "sessionId", "Z", "isFirstEventConsumed", "isAppHidden", "setAppHidden", "(Z)V", "isAppHidden$annotations", "core_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class a implements ri.d, dj.d.b {

    /* JADX INFO: renamed from: o, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @NotNull
    private d sessionStorage;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @NotNull
    private final ri.b analyticsPipeline;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    @NotNull
    private final ri.c eventProvider;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    @NotNull
    private final zi.b configuration;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    @NotNull
    private final gj.d buildInformation;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    @NotNull
    private final dj.a eventsStatusPrefsHelper;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    @NotNull
    private final dj.d preferencesStore;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    @NotNull
    private final xi.a heapBridge;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    @NotNull
    private final cj.c logger;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    @Nullable
    private ti.a.AbstractC0313a<?> lastScreenViewBuilder;

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    private int screenNumber;

    /* JADX INFO: renamed from: l, reason: from kotlin metadata */
    private int sessionId;

    /* JADX INFO: renamed from: m, reason: from kotlin metadata */
    private boolean isFirstEventConsumed;

    /* JADX INFO: renamed from: n, reason: from kotlin metadata */
    private boolean isAppHidden;

    /* JADX INFO: renamed from: ej.a$a, reason: collision with other inner class name and from kotlin metadata */
    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0010\b\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001b\u0010\u0007\u001a\u00020\u00062\n\u0010\u0005\u001a\u0006\u0012\u0002\b\u00030\u0004H\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u001b\u0010\t\u001a\u00020\u00062\n\u0010\u0005\u001a\u0006\u0012\u0002\b\u00030\u0004H\u0002¢\u0006\u0004\b\t\u0010\bJ\u001b\u0010\n\u001a\u00020\u00062\n\u0010\u0005\u001a\u0006\u0012\u0002\b\u00030\u0004H\u0002¢\u0006\u0004\b\n\u0010\bJ\u001b\u0010\u000b\u001a\u00020\u00062\n\u0010\u0005\u001a\u0006\u0012\u0002\b\u00030\u0004H\u0002¢\u0006\u0004\b\u000b\u0010\bJ\u001b\u0010\f\u001a\u00020\u00062\n\u0010\u0005\u001a\u0006\u0012\u0002\b\u00030\u0004H\u0002¢\u0006\u0004\b\f\u0010\bJ\u000f\u0010\r\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\r\u0010\u000eR\u0014\u0010\u0010\u001a\u00020\u000f8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0010\u0010\u0011¨\u0006\u0012"}, d2 = {"Lej/a$a;", ResidentOffersDataFactory.EMPTY_STRING, "<init>", "()V", "Lti/a$a;", "builder", ResidentOffersDataFactory.EMPTY_STRING, "k", "(Lti/a$a;)Z", "g", "h", "i", "j", "l", "()Z", ResidentOffersDataFactory.EMPTY_STRING, "DEVELOPER_SESSION_TIMEOUT_NEAR_0", "I", "core_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final boolean g(ti.a.AbstractC0313a<?> builder) {
            return builder.getEventAction() == 2;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final boolean h(ti.a.AbstractC0313a<?> builder) {
            return builder.getEventAction() == 1;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final boolean i(ti.a.AbstractC0313a<?> builder) {
            return builder.getEventAction() == 0;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final boolean j(ti.a.AbstractC0313a<?> builder) {
            return builder.getEventAction() == -2;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final boolean k(ti.a.AbstractC0313a<?> builder) {
            return builder.getEventAction() == 4;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final boolean l() {
            return zi.c.a(pi.a.INSTANCE.a(), "unified_session_definition");
        }

        private Companion() {
        }
    }

    public a(d dVar, e eVar, ri.b bVar, ri.c cVar, zi.b bVar2, gj.d dVar2, dj.a aVar, dj.d dVar3, xi.a aVar2) {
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
        cj.c cVar2 = new cj.c("Session");
        this.logger = cVar2;
        this.screenNumber = this.sessionStorage.a();
        this.sessionId = this.sessionStorage.b();
        this.isAppHidden = true;
        bVar.b(this);
        dVar3.n(this);
        dj.c cVar3 = dj.c.LAST_APP_VERSION_NUMBER;
        if (!dVar3.a(cVar3)) {
            dVar3.k(cVar3, dVar2.e());
        }
        cVar2.j("Starting with user id: " + eVar.b() + ", session number: " + this.sessionId);
    }

    private final void c() {
        ti.a.AbstractC0313a<?> abstractC0313aD = this.eventProvider.d(false);
        if (abstractC0313aD != null) {
            this.logger.f("addNewHeapSessionStartEventToThePipeline setShouldStartNewSession(false)");
            this.analyticsPipeline.a(abstractC0313aD);
        }
    }

    private final boolean d() {
        dj.d dVar = this.preferencesStore;
        dj.c cVar = dj.c.LAST_APP_VERSION_NUMBER;
        long jE = dVar.e(cVar, -1L);
        long jE2 = this.buildInformation.e();
        if (jE != jE2) {
            this.preferencesStore.k(cVar, jE2);
        }
        return jE != jE2;
    }

    private final void h() {
        this.logger.f("incrementScreenNumber");
        d dVar = this.sessionStorage;
        int i = this.screenNumber + 1;
        this.screenNumber = i;
        dVar.c(i);
    }

    private final boolean i() {
        return this.heapBridge.e() || !INSTANCE.l();
    }

    private final boolean j(ti.a.AbstractC0313a<?> builder) {
        boolean z = this.isFirstEventConsumed || !INSTANCE.g(builder);
        this.isFirstEventConsumed = true;
        return z;
    }

    private final boolean k(ti.a.AbstractC0313a<?> builder) {
        return (INSTANCE.j(builder) || this.eventProvider.a(builder)) ? false : true;
    }

    private final ti.a.AbstractC0313a<?> m(ti.a.AbstractC0313a<?> actionEventBuilder) {
        if (INSTANCE.k(actionEventBuilder)) {
            h();
        }
        return actionEventBuilder;
    }

    private final ti.a.AbstractC0313a<?> n(ti.a.AbstractC0313a<?> actionEventBuilder) {
        r(actionEventBuilder);
        if (!j(actionEventBuilder) || !o(actionEventBuilder)) {
            return actionEventBuilder;
        }
        ti.a.AbstractC0313a<?> abstractC0313aE = e(actionEventBuilder);
        q();
        return abstractC0313aE;
    }

    private final boolean o(ti.a.AbstractC0313a<?> builder) {
        this.logger.f("shouldStartNewSession: ".concat(builder.getClass().getSimpleName()));
        if (!this.heapBridge.e() || !this.heapBridge.d() || !k(builder)) {
            return p(builder);
        }
        xi.b.C0333b c0333bB = this.heapBridge.b();
        xi.b.C0333b c0333bC = this.heapBridge.c();
        if (c0333bC == null) {
            this.logger.f("shouldStartNewSession: metadata null, doing legacy");
            return p(builder);
        }
        boolean z = false;
        boolean z2 = this.sessionId == 1 && c0333bB == null && this.eventsStatusPrefsHelper.b() == 0;
        if (!z2 && !Intrinsics.areEqual(c0333bB, c0333bC)) {
            z = true;
        }
        this.logger.f("shouldStartNewSession: new session: " + z + ", isFirstAppStart: " + z2);
        if (z) {
            Companion companion = INSTANCE;
            if (!companion.k(builder) && !companion.h(builder)) {
                c();
            }
        }
        if (z) {
            this.logger.f("shouldStartNewSession: new Heap session detected");
        }
        return z;
    }

    /* JADX WARN: Code duplicated, block: B:14:0x0039  */
    /* JADX WARN: Code duplicated, block: B:16:0x0041  */
    /* JADX WARN: Code duplicated, block: B:18:0x005c  */
    /* JADX WARN: Code duplicated, block: B:26:0x0081  */
    /* JADX WARN: Code duplicated, block: B:27:0x0084  */
    /* JADX WARN: Code duplicated, block: B:30:0x008d  */
    /* JADX WARN: Code duplicated, block: B:32:0x0090  */
    /* JADX WARN: Instruction removed from duplicated block: B:16:0x0041, please report this as an issue */
    private final boolean p(ti.a.AbstractC0313a<?> builder) {
        Companion companion;
        int sessionTimeout;
        long jB = this.eventsStatusPrefsHelper.b();
        this.eventsStatusPrefsHelper.i(builder.getTimestamp());
        JsonConfig.ProjectConfiguration projectConfigurationB = this.configuration.b();
        boolean z = false;
        if (jB != 0 && projectConfigurationB != null) {
            if (i()) {
                Companion companion2 = INSTANCE;
                if (companion2.h(builder) || companion2.i(builder) || companion2.j(builder)) {
                    companion = INSTANCE;
                    if (companion.j(builder)) {
                        boolean zC = this.eventProvider.c(builder);
                        this.logger.f("shouldStartNewSessionLegacy: HeapSessionStart: " + zC);
                        return zC;
                    }
                    if (!companion.i(builder) && d()) {
                        this.logger.f("shouldStartNewSessionLegacy: new version detected");
                        return true;
                    }
                    long timestamp = builder.getTimestamp() - jB;
                    if (this.preferencesStore.b(dj.c.DEVELOPER_SESSION_TIMEOUT_TO_0, false)) {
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
                if (this.preferencesStore.b(dj.c.DEVELOPER_SESSION_TIMEOUT_TO_0, false)) {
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
        this.preferencesStore.h(dj.c.FORGET_ME, false);
        this.logger.j("Starting session number: " + this.sessionId);
    }

    private final void r(ti.a.AbstractC0313a<?> builder) {
        Companion companion = INSTANCE;
        if (companion.h(builder) || companion.k(builder)) {
            this.isAppHidden = false;
        } else if (companion.g(builder)) {
            this.isAppHidden = true;
        }
    }

    private final ti.a.AbstractC0313a<?> s(ti.a.AbstractC0313a<?> actionEventBuilder) {
        Companion companion = INSTANCE;
        if (!companion.j(actionEventBuilder)) {
            if (companion.k(actionEventBuilder)) {
                this.lastScreenViewBuilder = actionEventBuilder;
            }
            actionEventBuilder.q(this.sessionId);
            actionEventBuilder.p(this.screenNumber);
            return actionEventBuilder;
        }
        ti.a.AbstractC0313a<?> abstractC0313a = this.lastScreenViewBuilder;
        if (abstractC0313a == null || this.eventProvider.a(abstractC0313a)) {
            return null;
        }
        h();
        abstractC0313a.q(this.sessionId);
        abstractC0313a.p(this.screenNumber);
        this.preferencesStore.k(dj.c.SCREEN_TIMESTAMP, actionEventBuilder.getTimestamp());
        return abstractC0313a;
    }

    @Override // ri.d
    @Nullable
    public ti.a.AbstractC0313a<?> a(ti.a.AbstractC0313a<?> actionEventBuilder) {
        Intrinsics.checkNotNullParameter(actionEventBuilder, "actionEventBuilder");
        return s(m(n(actionEventBuilder)));
    }

    @Override // ri.d
    @Nullable
    public Object b(ti.a aVar, Continuation<? super ti.a> continuation) {
        return this.eventProvider.b(this.heapBridge, aVar, continuation);
    }

    @NotNull
    public final ti.a.AbstractC0313a<?> e(ti.a.AbstractC0313a<?> builder) {
        ti.a.AbstractC0313a<?> abstractC0313a;
        Intrinsics.checkNotNullParameter(builder, "builder");
        if (!i()) {
            Companion companion = INSTANCE;
            if (!companion.k(builder) && !companion.h(builder) && !companion.j(builder) && !this.isAppHidden && (abstractC0313a = this.lastScreenViewBuilder) != null) {
                this.analyticsPipeline.a(builder);
                abstractC0313a.r(builder.getTimestamp() - 1);
                this.preferencesStore.k(dj.c.SCREEN_TIMESTAMP, abstractC0313a.getTimestamp());
                return abstractC0313a;
            }
        }
        return builder;
    }

    /* JADX INFO: renamed from: f, reason: from getter */
    public final int getScreenNumber() {
        return this.screenNumber;
    }

    /* JADX INFO: renamed from: g, reason: from getter */
    public final int getSessionId() {
        return this.sessionId;
    }

    @Override // dj.d.b
    public void l(dj.c key) {
        Intrinsics.checkNotNullParameter(key, "key");
        dj.c cVar = dj.c.SESSION_ID;
        if (key != cVar || this.preferencesStore.a(cVar)) {
            return;
        }
        this.sessionId = this.sessionStorage.b();
        this.screenNumber = this.sessionStorage.a();
        this.logger.j("Starting session number: " + this.sessionId);
    }
}
