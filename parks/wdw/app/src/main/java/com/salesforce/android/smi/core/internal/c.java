package com.salesforce.android.smi.core.internal;

import android.content.Context;
import com.salesforce.android.smi.multimedia.common.api.MultimediaClient;
import com.salesforce.android.smi.multimedia.common.api.extension.MultimediaCoreExtension;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import oo0.h;
import org.jetbrains.annotations.NotNull;
import p001xi0.g;
import p001xi0.i;
import p001xi0.j;
import zi0.d;
import zi0.e;
import zi0.f;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000¸\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0000\u0018\u0000 t2\u00020\u0001:\u0001\tB\u001d\b\u0002\u0012\u0012\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u0002¢\u0006\u0004\b\u0006\u0010\u0007R\u001c\u0010\u000b\u001a\n \b*\u0004\u0018\u00010\u00030\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\nR\u0014\u0010\u000e\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010\rR\u001b\u0010\u0014\u001a\u00020\u000f8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013R\u001b\u0010\u0019\u001a\u00020\u00158FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\u0016\u0010\u0011\u001a\u0004\b\u0017\u0010\u0018R\u001b\u0010\u001e\u001a\u00020\u001a8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\u001b\u0010\u0011\u001a\u0004\b\u001c\u0010\u001dR\u001b\u0010#\u001a\u00020\u001f8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b \u0010\u0011\u001a\u0004\b!\u0010\"R\u001b\u0010(\u001a\u00020$8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b%\u0010\u0011\u001a\u0004\b&\u0010'R\u001b\u0010-\u001a\u00020)8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b*\u0010\u0011\u001a\u0004\b+\u0010,R\u001b\u00102\u001a\u00020.8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b/\u0010\u0011\u001a\u0004\b0\u00101R\u001b\u00107\u001a\u0002038FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b4\u0010\u0011\u001a\u0004\b5\u00106R\u001b\u0010<\u001a\u0002088FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b9\u0010\u0011\u001a\u0004\b:\u0010;R\u001b\u0010A\u001a\u00020=8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b>\u0010\u0011\u001a\u0004\b?\u0010@R\u001b\u0010F\u001a\u00020B8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bC\u0010\u0011\u001a\u0004\bD\u0010ER\u001b\u0010K\u001a\u00020G8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bH\u0010\u0011\u001a\u0004\bI\u0010JR\u001b\u0010P\u001a\u00020L8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bM\u0010\u0011\u001a\u0004\bN\u0010OR\u001b\u0010U\u001a\u00020Q8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bR\u0010\u0011\u001a\u0004\bS\u0010TR\u001b\u0010Z\u001a\u00020V8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bW\u0010\u0011\u001a\u0004\bX\u0010YR\u001b\u0010_\u001a\u00020[8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\\\u0010\u0011\u001a\u0004\b]\u0010^R\u001b\u0010d\u001a\u00020`8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\ba\u0010\u0011\u001a\u0004\bb\u0010cR\u001b\u0010i\u001a\u00020e8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\bf\u0010\u0011\u001a\u0004\bg\u0010hR\u001b\u0010n\u001a\u00020j8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bk\u0010\u0011\u001a\u0004\bl\u0010mR\u001b\u0010s\u001a\u00020o8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bp\u0010\u0011\u001a\u0004\bq\u0010r¨\u0006u"}, d2 = {"Lcom/salesforce/android/smi/core/internal/c;", "", "Lkotlin/Pair;", "Landroid/content/Context;", "Lti0/c;", "pair", "<init>", "(Lkotlin/Pair;)V", "kotlin.jvm.PlatformType", "a", "Landroid/content/Context;", "appContext", "b", "Lti0/c;", "coreConfig", "Ldk0/f;", "c", "Lkotlin/Lazy;", "R", "()Ldk0/f;", "install", "Lcom/salesforce/android/smi/core/internal/a;", "d", "O", "()Lcom/salesforce/android/smi/core/internal/a;", "coreEventFlow", "Lyi0/b;", "e", "I", "()Lyi0/b;", "conversationEntryFactory", "Lwi0/a;", "f", "U", "()Lwi0/a;", "readAcknowledger", "Lsi0/e;", "g", "T", "()Lsi0/e;", "networkStateManager", "Lik0/b;", "h", "V", "()Lik0/b;", "remoteConfigService", "Lwi0/b;", "i", "X", "()Lwi0/b;", "serverSentEventsManager", "Ljk0/e;", "j", "W", "()Ljk0/e;", "restService", "Lhk0/c;", "k", "G", "()Lhk0/c;", "authorizationService", "Lzi0/f;", "l", "Z", "()Lzi0/f;", "storage", "Lzi0/c;", "m", "M", "()Lzi0/c;", "conversationStorage", "Lzi0/a;", "n", "H", "()Lzi0/a;", "authorizationStore", "Lzi0/e;", "o", "P", "()Lzi0/e;", "deviceRegistrationStore", "Lzi0/b;", "p", "K", "()Lzi0/b;", "conversationEntryStore", "Lzi0/d;", "q", "N", "()Lzi0/d;", "conversationStore", "Lxi0/j;", "r", "Y", "()Lxi0/j;", "sessionContextRepository", "Lxi0/g;", "s", "L", "()Lxi0/g;", "conversationRepository", "Lxi0/d;", "t", "J", "()Lxi0/d;", "conversationEntryRepository", "Lxi0/h;", "u", "Q", "()Lxi0/h;", "fileRepository", "Lxi0/i;", "v", "S", "()Lxi0/i;", "modalityConnectionRepository", "w", "core_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class c {

    /* JADX INFO: renamed from: w, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final Context appContext;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @NotNull
    private final ti0.c coreConfig;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    @NotNull
    private final Lazy install;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    @NotNull
    private final Lazy coreEventFlow;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    @NotNull
    private final Lazy conversationEntryFactory;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    @NotNull
    private final Lazy readAcknowledger;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    @NotNull
    private final Lazy networkStateManager;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    @NotNull
    private final Lazy remoteConfigService;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    @NotNull
    private final Lazy serverSentEventsManager;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    @NotNull
    private final Lazy restService;

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    @NotNull
    private final Lazy authorizationService;

    /* JADX INFO: renamed from: l, reason: from kotlin metadata */
    @NotNull
    private final Lazy storage;

    /* JADX INFO: renamed from: m, reason: from kotlin metadata */
    @NotNull
    private final Lazy conversationStorage;

    /* JADX INFO: renamed from: n, reason: from kotlin metadata */
    @NotNull
    private final Lazy authorizationStore;

    /* JADX INFO: renamed from: o, reason: from kotlin metadata */
    @NotNull
    private final Lazy deviceRegistrationStore;

    /* JADX INFO: renamed from: p, reason: from kotlin metadata */
    @NotNull
    private final Lazy conversationEntryStore;

    /* JADX INFO: renamed from: q, reason: from kotlin metadata */
    @NotNull
    private final Lazy conversationStore;

    /* JADX INFO: renamed from: r, reason: from kotlin metadata */
    @NotNull
    private final Lazy sessionContextRepository;

    /* JADX INFO: renamed from: s, reason: from kotlin metadata */
    @NotNull
    private final Lazy conversationRepository;

    /* JADX INFO: renamed from: t, reason: from kotlin metadata */
    @NotNull
    private final Lazy conversationEntryRepository;

    /* JADX INFO: renamed from: u, reason: from kotlin metadata */
    @NotNull
    private final Lazy fileRepository;

    /* JADX INFO: renamed from: v, reason: from kotlin metadata */
    @NotNull
    private final Lazy modalityConnectionRepository;

    /* JADX INFO: renamed from: com.salesforce.android.smi.core.internal.c$a, reason: from kotlin metadata */
    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u001a\u0012\u0004\u0012\u00020\u0002\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u00030\u0001B\t\b\u0002¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/salesforce/android/smi/core/internal/c$a;", "Lsi0/h;", "Lcom/salesforce/android/smi/core/internal/c;", "Lkotlin/Pair;", "Landroid/content/Context;", "Lti0/c;", "<init>", "()V", "core_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion extends h<c, Pair<? extends Context, ? extends ti0.c>> {

        /* JADX INFO: renamed from: com.salesforce.android.smi.core.internal.c$a$a, reason: collision with other inner class name */
        @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
        static final /* synthetic */ class C0024a extends FunctionReferenceImpl implements Function1<Pair<? extends Context, ? extends ti0.c>, c> {
            public static final C0024a l = new C0024a();

            C0024a() {
                super(1, c.class, "<init>", "<init>(Lkotlin/Pair;)V", 0);
            }

            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final c invoke(Pair<? extends Context, ? extends ti0.c> pair) {
                Intrinsics.checkNotNullParameter(pair, "p0");
                return new c(pair, null);
            }
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit l(c cVar) {
            Intrinsics.checkNotNullParameter(cVar, "it");
            e.INSTANCE.a();
            return Unit.INSTANCE;
        }

        private Companion() {
            super(C0024a.l, new Function1() { // from class: vi0.a0
                public final Object invoke(Object obj) {
                    return com.salesforce.android.smi.core.internal.c.Companion.l((com.salesforce.android.smi.core.internal.c) obj);
                }
            }, null, 4, null);
        }
    }

    public /* synthetic */ c(Pair pair, DefaultConstructorMarker defaultConstructorMarker) {
        this(pair);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final g A(c cVar) {
        return g.Companion.b(g.INSTANCE, cVar.W(), cVar.N(), null, 4, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final zi0.c B(c cVar) {
        return cVar.Z().e(cVar.coreConfig.getOrganizationId(), cVar.coreConfig.getDeveloperName());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final d C(c cVar) {
        return cVar.M().getConversationStore();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final a D() {
        return a.INSTANCE.j(Unit.INSTANCE);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final e E(c cVar) {
        return cVar.Z().getDeviceRegistrationStore();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final p001xi0.h F(c cVar) {
        p001xi0.h.Companion companion = p001xi0.h.INSTANCE;
        Context context = cVar.appContext;
        Intrinsics.checkNotNullExpressionValue(context, "appContext");
        return p001xi0.h.Companion.b(companion, context, cVar.W(), null, null, 12, null);
    }

    private final zi0.a H() {
        return (zi0.a) this.authorizationStore.getValue();
    }

    private final zi0.b K() {
        return (zi0.b) this.conversationEntryStore.getValue();
    }

    private final zi0.c M() {
        return (zi0.c) this.conversationStorage.getValue();
    }

    private final d N() {
        return (d) this.conversationStore.getValue();
    }

    private final e P() {
        return (e) this.deviceRegistrationStore.getValue();
    }

    private final p001xi0.h Q() {
        return (p001xi0.h) this.fileRepository.getValue();
    }

    private final i S() {
        return (i) this.modalityConnectionRepository.getValue();
    }

    private final f Z() {
        return (f) this.storage.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final dk0.f a0(c cVar) {
        dk0.f.Companion companion = dk0.f.INSTANCE;
        Context context = cVar.appContext;
        Intrinsics.checkNotNullExpressionValue(context, "appContext");
        return companion.j(context);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final i b0(c cVar) {
        MultimediaClient multimediaClient;
        Context context = cVar.appContext;
        Intrinsics.checkNotNullExpressionValue(context, "appContext");
        MultimediaCoreExtension multimediaExtension = cVar.coreConfig.getMultimediaExtension();
        if (multimediaExtension != null) {
            Context context2 = cVar.appContext;
            Intrinsics.checkNotNullExpressionValue(context2, "appContext");
            multimediaClient = multimediaExtension.multimediaClient(context2);
        } else {
            multimediaClient = null;
        }
        return new i(context, multimediaClient, cVar.N());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final oo0.e c0(c cVar) {
        oo0.e.Companion companion = oo0.e.INSTANCE;
        Context context = cVar.appContext;
        Intrinsics.checkNotNullExpressionValue(context, "appContext");
        return companion.j(context);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final wi0.a d0(c cVar) {
        return wi0.a.Companion.b(wi0.a.INSTANCE, cVar.N(), cVar.W(), null, 4, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ik0.b e0(c cVar) {
        return ik0.b.INSTANCE.a(cVar.coreConfig.getServiceAPI(), cVar.coreConfig.getOrganizationId(), cVar.coreConfig.getDeveloperName(), cVar.coreConfig.getRemoteLocaleMap());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final jk0.e f0(c cVar) {
        return jk0.e.Companion.b(jk0.e.INSTANCE, cVar.coreConfig.getServiceAPI(), null, cVar.coreConfig.getDeveloperName(), cVar.P(), cVar.N(), cVar.G(), cVar.coreConfig.getRemoteLocaleMap(), null, 128, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final wi0.b g0(c cVar) {
        return wi0.b.Companion.b(wi0.b.INSTANCE, cVar.coreConfig, cVar.G(), cVar.W(), cVar.L(), cVar.J(), cVar.Y(), cVar.S(), cVar.O(), null, null, 768, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j h0() {
        return new j();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final f i0(final c cVar) {
        f.Companion companion = f.INSTANCE;
        Context context = cVar.appContext;
        Intrinsics.checkNotNullExpressionValue(context, "appContext");
        f fVarA = companion.a(context);
        fVarA.a(new Function2() { // from class: vi0.r
            public final Object invoke(Object obj, Object obj2) {
                return com.salesforce.android.smi.core.internal.c.j0(this.a, (String) obj, (Exception) obj2);
            }
        });
        return fVarA;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit j0(c cVar, String str, Exception exc) {
        Intrinsics.checkNotNullParameter(str, "message");
        Intrinsics.checkNotNullParameter(exc, "exception");
        cVar.O().b(new ui0.a.Error(str, exc));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final hk0.c v(c cVar) {
        return hk0.c.INSTANCE.a(cVar.coreConfig.getServiceAPI(), cVar.coreConfig.getOrganizationId(), cVar.coreConfig.getDeveloperName(), cVar.coreConfig.isUserVerificationRequired(), cVar.R(), cVar.H(), cVar.coreConfig.getClientType().name(), cVar.coreConfig.getClientName().getValue());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final zi0.a w(c cVar) {
        return cVar.Z().getAuthorizationStore();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final yi0.b x() {
        String str = null;
        return new yi0.b(str, 1, str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final p001xi0.d y(c cVar) {
        return p001xi0.d.Companion.b(p001xi0.d.INSTANCE, cVar.W(), cVar.Y(), cVar.Q(), cVar.K(), null, 16, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final zi0.b z(c cVar) {
        return cVar.M().getConversationEntryStore();
    }

    @NotNull
    public final hk0.c G() {
        return (hk0.c) this.authorizationService.getValue();
    }

    @NotNull
    public final yi0.b I() {
        return (yi0.b) this.conversationEntryFactory.getValue();
    }

    @NotNull
    public final p001xi0.d J() {
        return (p001xi0.d) this.conversationEntryRepository.getValue();
    }

    @NotNull
    public final g L() {
        return (g) this.conversationRepository.getValue();
    }

    @NotNull
    public final a O() {
        return (a) this.coreEventFlow.getValue();
    }

    @NotNull
    public final dk0.f R() {
        return (dk0.f) this.install.getValue();
    }

    @NotNull
    public final oo0.e T() {
        return (oo0.e) this.networkStateManager.getValue();
    }

    @NotNull
    public final wi0.a U() {
        return (wi0.a) this.readAcknowledger.getValue();
    }

    @NotNull
    public final ik0.b V() {
        return (ik0.b) this.remoteConfigService.getValue();
    }

    @NotNull
    public final jk0.e W() {
        return (jk0.e) this.restService.getValue();
    }

    @NotNull
    public final wi0.b X() {
        return (wi0.b) this.serverSentEventsManager.getValue();
    }

    @NotNull
    public final j Y() {
        return (j) this.sessionContextRepository.getValue();
    }

    private c(Pair<? extends Context, ? extends ti0.c> pair) {
        this.appContext = ((Context) pair.getFirst()).getApplicationContext();
        this.coreConfig = (ti0.c) pair.getSecond();
        this.install = LazyKt.lazy(new Function0() { // from class: vi0.f
            public final Object invoke() {
                return com.salesforce.android.smi.core.internal.c.a0(this.a);
            }
        });
        this.coreEventFlow = LazyKt.lazy(new Function0() { // from class: vi0.h
            public final Object invoke() {
                return com.salesforce.android.smi.core.internal.c.D();
            }
        });
        this.conversationEntryFactory = LazyKt.lazy(new Function0() { // from class: vi0.i
            public final Object invoke() {
                return com.salesforce.android.smi.core.internal.c.x();
            }
        });
        this.readAcknowledger = LazyKt.lazy(new Function0() { // from class: vi0.j
            public final Object invoke() {
                return com.salesforce.android.smi.core.internal.c.d0(this.a);
            }
        });
        this.networkStateManager = LazyKt.lazy(new Function0() { // from class: vi0.k
            public final Object invoke() {
                return com.salesforce.android.smi.core.internal.c.c0(this.a);
            }
        });
        this.remoteConfigService = LazyKt.lazy(new Function0() { // from class: vi0.l
            public final Object invoke() {
                return com.salesforce.android.smi.core.internal.c.e0(this.a);
            }
        });
        this.serverSentEventsManager = LazyKt.lazy(new Function0() { // from class: vi0.m
            public final Object invoke() {
                return com.salesforce.android.smi.core.internal.c.g0(this.a);
            }
        });
        this.restService = LazyKt.lazy(new Function0() { // from class: vi0.n
            public final Object invoke() {
                return com.salesforce.android.smi.core.internal.c.f0(this.a);
            }
        });
        this.authorizationService = LazyKt.lazy(new Function0() { // from class: vi0.o
            public final Object invoke() {
                return com.salesforce.android.smi.core.internal.c.v(this.a);
            }
        });
        this.storage = LazyKt.lazy(new Function0() { // from class: vi0.p
            public final Object invoke() {
                return com.salesforce.android.smi.core.internal.c.i0(this.a);
            }
        });
        this.conversationStorage = LazyKt.lazy(new Function0() { // from class: vi0.q
            public final Object invoke() {
                return com.salesforce.android.smi.core.internal.c.B(this.a);
            }
        });
        this.authorizationStore = LazyKt.lazy(new Function0() { // from class: vi0.s
            public final Object invoke() {
                return com.salesforce.android.smi.core.internal.c.w(this.a);
            }
        });
        this.deviceRegistrationStore = LazyKt.lazy(new Function0() { // from class: vi0.t
            public final Object invoke() {
                return com.salesforce.android.smi.core.internal.c.E(this.a);
            }
        });
        this.conversationEntryStore = LazyKt.lazy(new Function0() { // from class: vi0.u
            public final Object invoke() {
                return com.salesforce.android.smi.core.internal.c.z(this.a);
            }
        });
        this.conversationStore = LazyKt.lazy(new Function0() { // from class: vi0.v
            public final Object invoke() {
                return com.salesforce.android.smi.core.internal.c.C(this.a);
            }
        });
        this.sessionContextRepository = LazyKt.lazy(new Function0() { // from class: vi0.w
            public final Object invoke() {
                return com.salesforce.android.smi.core.internal.c.h0();
            }
        });
        this.conversationRepository = LazyKt.lazy(new Function0() { // from class: vi0.x
            public final Object invoke() {
                return com.salesforce.android.smi.core.internal.c.A(this.a);
            }
        });
        this.conversationEntryRepository = LazyKt.lazy(new Function0() { // from class: vi0.y
            public final Object invoke() {
                return com.salesforce.android.smi.core.internal.c.y(this.a);
            }
        });
        this.fileRepository = LazyKt.lazy(new Function0() { // from class: vi0.z
            public final Object invoke() {
                return com.salesforce.android.smi.core.internal.c.F(this.a);
            }
        });
        this.modalityConnectionRepository = LazyKt.lazy(new Function0() { // from class: vi0.g
            public final Object invoke() {
                return com.salesforce.android.smi.core.internal.c.b0(this.a);
            }
        });
    }
}
