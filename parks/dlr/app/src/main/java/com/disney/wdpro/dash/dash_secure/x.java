package com.disney.wdpro.dash.dash_secure;

import java.util.Objects;
import java.util.Optional;
import java.util.function.Consumer;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
@Metadata(d1 = {"\u0000k\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\b\u0004*\u0001G\b&\u0018\u0000*\u0004\b\u0000\u0010\u00012\u00020\u0002B?\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\u0003\u0012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\u000e\u0010\t\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\b\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\n¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000f\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0011\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u0011\u0010\u0010J\u000f\u0010\u0012\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u0012\u0010\u0010J\u000f\u0010\u0013\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u0013\u0010\u0010J\u000f\u0010\u0014\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u0014\u0010\u0010J\u000f\u0010\u0015\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u0015\u0010\u0010J\u000f\u0010\u0016\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u0016\u0010\u0010J\u000f\u0010\u0017\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u0017\u0010\u0010JQ\u0010\u001e\u001a\u00020\u000e2\u001c\u0010\u0019\u001a\u0018\u0012\u0006\u0012\u0004\u0018\u00018\u0000\u0012\u0006\u0012\u0004\u0018\u00010\n\u0012\u0004\u0012\u00020\u000e0\u00182\u0014\u0010\u001b\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00018\u0000\u0012\u0004\u0012\u00020\u000e0\u001a2\u000e\b\u0002\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u000e0\u001c¢\u0006\u0004\b\u001e\u0010\u001fJ\r\u0010 \u001a\u00020\u000e¢\u0006\u0004\b \u0010\u0010J\u0019\u0010#\u001a\u00020\"2\b\u0010!\u001a\u0004\u0018\u00018\u0000H$¢\u0006\u0004\b#\u0010$J\u0019\u0010%\u001a\u00020\"2\b\u0010!\u001a\u0004\u0018\u00018\u0000H$¢\u0006\u0004\b%\u0010$R\u001a\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0004\u0010&R\u001a\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010'R\u001c\u0010\t\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010(R\u0016\u0010\u000b\u001a\u0004\u0018\u00010\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010)RI\u0010,\u001a)\u0012\u0006\u0012\u0004\u0018\u00018\u0000\u0012\u0015\u0012\u0013\u0018\u00010\n¢\u0006\f\b*\u0012\b\b+\u0012\u0004\b\b(\u000b\u0012\u0004\u0012\u00020\u000e\u0018\u00010\u00188\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b,\u0010-\u001a\u0004\b.\u0010/\"\u0004\b0\u00101R&\u00102\u001a\u0012\u0012\u0006\u0012\u0004\u0018\u00018\u0000\u0012\u0004\u0012\u00020\u000e\u0018\u00010\u001a8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b2\u00103R$\u00105\u001a\u00020\"2\u0006\u00104\u001a\u00020\"8\u0006@BX\u0086\u000e¢\u0006\f\n\u0004\b5\u00106\u001a\u0004\b7\u00108R$\u0010:\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u0001098B@\u0002X\u0082\u000e¢\u0006\f\n\u0004\b:\u0010;\u001a\u0004\b<\u0010=R$\u0010>\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u0001098B@\u0002X\u0082\u000e¢\u0006\f\n\u0004\b>\u0010;\u001a\u0004\b?\u0010=R$\u0010@\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u0001098B@\u0002X\u0082\u000e¢\u0006\f\n\u0004\b@\u0010;\u001a\u0004\bA\u0010=R \u0010C\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u0000090B8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bC\u0010DR \u0010E\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u0000090B8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bE\u0010DR \u0010F\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u0000090B8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bF\u0010DR\u0016\u0010H\u001a\u00020G8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bH\u0010I¨\u0006J"}, d2 = {"Lcom/disney/wdpro/dash/dash_secure/x;", "T", "", "Lyn/e;", "repository", "Ljava/util/Optional;", "Lcom/disney/wdpro/dash/dash_secure/k;", "dashSecureManager", "Lcom/disney/wdpro/dash/dash_secure/d0;", "channelHelper", "", "id", "<init>", "(Lyn/e;Ljava/util/Optional;Lcom/disney/wdpro/dash/dash_secure/d0;Ljava/lang/String;)V", "", "enablePublicListener", "()V", "enableSemiPrivateListener", "enablePrivateListener", "disablePublicListener", "disableSemiPrivateListener", "disablePrivateListener", "initListeners", "setDefaultListeners", "Lkotlin/Function2;", "listener", "Lkotlin/Function1;", "removeListener", "Lkotlin/Function0;", "onEnable", "onInit", "(Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;)V", "clearListeners", "data", "", "shouldShowModule", "(Ljava/lang/Object;)Z", "isDocumentExpired", "Lyn/e;", "Ljava/util/Optional;", "Lcom/disney/wdpro/dash/dash_secure/d0;", "Ljava/lang/String;", "Lkotlin/ParameterName;", com.disney.wdpro.dash.dao.f0.NAME_PROPERTY, "orchestratorListener", "Lkotlin/jvm/functions/Function2;", "getOrchestratorListener", "()Lkotlin/jvm/functions/Function2;", "setOrchestratorListener", "(Lkotlin/jvm/functions/Function2;)V", "orchestratorRemoveListener", "Lkotlin/jvm/functions/Function1;", "value", "enabled", "Z", "getEnabled", "()Z", "Lcom/disney/wdpro/dash/g;", "publicResult", "Lcom/disney/wdpro/dash/g;", "getPublicResult", "()Lcom/disney/wdpro/dash/g;", "semiPrivateResult", "getSemiPrivateResult", "privateResult", "getPrivateResult", "Lcom/disney/wdpro/dash/a;", "publicListener", "Lcom/disney/wdpro/dash/a;", "semiPrivateListener", "privateListener", "com/disney/wdpro/dash/dash_secure/x$a", "dashSecureListener", "Lcom/disney/wdpro/dash/dash_secure/x$a;", "dash-android_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nDashSecureOrchestrator.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DashSecureOrchestrator.kt\ncom/disney/wdpro/dash/dash_secure/DashSecureOrchestrator\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,243:1\n1#2:244\n*E\n"})
public abstract class x<T> {

    @Nullable
    private final d0<T> channelHelper;

    @NotNull
    private a dashSecureListener;

    @NotNull
    private final Optional<k> dashSecureManager;
    private boolean enabled;

    @Nullable
    private final String id;

    @Nullable
    private Function2<? super T, ? super String, Unit> orchestratorListener;

    @Nullable
    private Function1<? super T, Unit> orchestratorRemoveListener;

    @NotNull
    private final com.disney.wdpro.dash.a<com.disney.wdpro.dash.g<T>> privateListener;

    @Nullable
    private com.disney.wdpro.dash.g<T> privateResult;

    @NotNull
    private final com.disney.wdpro.dash.a<com.disney.wdpro.dash.g<T>> publicListener;

    @Nullable
    private com.disney.wdpro.dash.g<T> publicResult;

    @NotNull
    private final yn.e<T> repository;

    @NotNull
    private final com.disney.wdpro.dash.a<com.disney.wdpro.dash.g<T>> semiPrivateListener;

    @Nullable
    private com.disney.wdpro.dash.g<T> semiPrivateResult;

    @Metadata(d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0005\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0004J\u000f\u0010\u0006\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0006\u0010\u0004¨\u0006\u0007"}, d2 = {"com/disney/wdpro/dash/dash_secure/x$a", "Lcom/disney/wdpro/dash/dash_secure/j;", "", "onDatabaseAvailable", "()V", "onDatabaseRemoved", "onFailedDatabaseInitialization", "dash-android_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class a implements j {
        final /* synthetic */ x<T> this$0;

        a(x<T> xVar) {
            this.this$0 = xVar;
        }

        @Override // com.disney.wdpro.dash.dash_secure.j
        public void onDatabaseAvailable() {
            String unused = ((x) this.this$0).id;
            this.this$0.disableSemiPrivateListener();
            this.this$0.enablePrivateListener();
            d0 d0Var = ((x) this.this$0).channelHelper;
            if (d0Var != null) {
                d0Var.setReplicatorStatus(d0.b.SECURE, d0.a.OPEN.toString());
            }
        }

        @Override // com.disney.wdpro.dash.dash_secure.j
        public void onDatabaseRemoved() {
            String unused = ((x) this.this$0).id;
            this.this$0.setDefaultListeners();
            d0 d0Var = ((x) this.this$0).channelHelper;
            if (d0Var != null) {
                d0Var.setReplicatorStatus(d0.b.SECURE, d0.a.CLOSED.toString());
            }
        }

        @Override // com.disney.wdpro.dash.dash_secure.j
        public void onFailedDatabaseInitialization() {
            String unused = ((x) this.this$0).id;
            this.this$0.setDefaultListeners();
            d0 d0Var = ((x) this.this$0).channelHelper;
            if (d0Var != null) {
                d0Var.setReplicatorStatus(d0.b.SECURE, d0.a.FAILED.toString());
            }
        }
    }

    public x(@NotNull yn.e<T> eVar, @NotNull Optional<k> optional, @Nullable d0<T> d0Var, @Nullable String str) {
        Intrinsics.checkNotNullParameter(eVar, "repository");
        Intrinsics.checkNotNullParameter(optional, "dashSecureManager");
        this.repository = eVar;
        this.dashSecureManager = optional;
        this.channelHelper = d0Var;
        this.id = str;
        if (d0Var != null) {
            String strA = eVar.b().a();
            Intrinsics.checkNotNullExpressionValue(strA, "getDocumentMetaId(...)");
            d0Var.setChannel(strA);
        }
        this.publicListener = new com.disney.wdpro.dash.a() { // from class: com.disney.wdpro.dash.dash_secure.r
            @Override // com.disney.wdpro.dash.a
            public final void a(Object obj) {
                x.publicListener$lambda$0(this.a, (com.disney.wdpro.dash.g) obj);
            }
        };
        this.semiPrivateListener = new com.disney.wdpro.dash.a() { // from class: com.disney.wdpro.dash.dash_secure.s
            @Override // com.disney.wdpro.dash.a
            public final void a(Object obj) {
                x.semiPrivateListener$lambda$0(this.a, (com.disney.wdpro.dash.g) obj);
            }
        };
        this.privateListener = new com.disney.wdpro.dash.a() { // from class: com.disney.wdpro.dash.dash_secure.t
            @Override // com.disney.wdpro.dash.a
            public final void a(Object obj) {
                x.privateListener$lambda$0(this.a, (com.disney.wdpro.dash.g) obj);
            }
        };
        this.dashSecureListener = new a(this);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit clearListeners$lambda$0(x xVar, k kVar) {
        Intrinsics.checkNotNullParameter(kVar, "it");
        kVar.c(xVar.dashSecureListener);
        return Unit.INSTANCE;
    }

    private final void disablePrivateListener() {
        d0<T> d0Var = this.channelHelper;
        if (d0Var != null) {
            d0Var.setReplicatorStatus(d0.b.SECURE, d0.a.CLOSED.toString());
        }
        com.disney.wdpro.dash.g<T> privateResult = getPrivateResult();
        if (privateResult != null) {
            privateResult.j0(this.privateListener);
        }
        this.privateResult = null;
    }

    private final void disablePublicListener() {
        com.disney.wdpro.dash.g<T> publicResult = getPublicResult();
        if (publicResult != null) {
            publicResult.j0(this.publicListener);
        }
        this.publicResult = null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void disableSemiPrivateListener() {
        d0<T> d0Var = this.channelHelper;
        if (d0Var != null) {
            d0Var.setReplicatorStatus(d0.b.APP_INSTANCE_ID, d0.a.CLOSED.toString());
        }
        com.disney.wdpro.dash.g<T> semiPrivateResult = getSemiPrivateResult();
        if (semiPrivateResult != null) {
            semiPrivateResult.j0(this.semiPrivateListener);
        }
        this.semiPrivateResult = null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void enablePrivateListener() {
        com.disney.wdpro.dash.g<T> privateResult = getPrivateResult();
        if (privateResult != null) {
            privateResult.q1(this.privateListener);
        }
    }

    private final void enablePublicListener() {
        com.disney.wdpro.dash.g<T> publicResult = getPublicResult();
        if (publicResult != null) {
            publicResult.q1(this.publicListener);
        }
    }

    private final void enableSemiPrivateListener() {
        Unit unit;
        d0<T> d0Var;
        d0<T> d0Var2 = this.channelHelper;
        if (d0Var2 != null) {
            d0Var2.setReplicatorStatus(d0.b.APP_INSTANCE_ID, d0.a.CONNECTING.toString());
        }
        com.disney.wdpro.dash.g<T> semiPrivateResult = getSemiPrivateResult();
        if (semiPrivateResult != null) {
            semiPrivateResult.q1(this.semiPrivateListener);
            unit = Unit.INSTANCE;
        } else {
            unit = null;
        }
        d0<T> d0Var3 = this.channelHelper;
        if (d0Var3 != null) {
            d0Var3.setReplicatorStatus(d0.b.APP_INSTANCE_ID, d0.a.OPEN.toString());
        }
        if (unit != null || (d0Var = this.channelHelper) == null) {
            return;
        }
        d0Var.setReplicatorStatus(d0.b.APP_INSTANCE_ID, d0.a.FAILED.toString());
        d0Var.recordReplicatorFailed();
    }

    private final com.disney.wdpro.dash.g<T> getPrivateResult() {
        com.disney.wdpro.dash.g<T> gVar = this.privateResult;
        if (gVar != null) {
            return gVar;
        }
        com.disney.wdpro.dash.g<T> gVarD = this.repository.d();
        if (gVarD == null) {
            return null;
        }
        this.privateResult = gVarD;
        return gVarD;
    }

    private final com.disney.wdpro.dash.g<T> getPublicResult() {
        com.disney.wdpro.dash.g<T> gVar = this.publicResult;
        if (gVar != null) {
            return gVar;
        }
        com.disney.wdpro.dash.g<T> gVarA = this.repository.a();
        if (gVarA == null) {
            return null;
        }
        this.publicResult = gVarA;
        return gVarA;
    }

    private final com.disney.wdpro.dash.g<T> getSemiPrivateResult() {
        com.disney.wdpro.dash.g<T> gVar = this.semiPrivateResult;
        if (gVar != null) {
            return gVar;
        }
        com.disney.wdpro.dash.g<T> gVarC = this.repository.c();
        if (gVarC == null) {
            return null;
        }
        this.semiPrivateResult = gVarC;
        return gVarC;
    }

    private final void initListeners() {
        Optional<k> optional = this.dashSecureManager;
        final Function1 function1 = new Function1() { // from class: com.disney.wdpro.dash.dash_secure.u
            public final Object invoke(Object obj) {
                return x.initListeners$lambda$0(this.a, (k) obj);
            }
        };
        optional.ifPresent(new Consumer() { // from class: com.disney.wdpro.dash.dash_secure.v
            @Override // java.util.function.Consumer
            public final void accept(Object obj) {
                function1.invoke(obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit initListeners$lambda$0(x xVar, k kVar) {
        Intrinsics.checkNotNullParameter(kVar, "it");
        xVar.enableSemiPrivateListener();
        kVar.a(xVar.dashSecureListener);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void onInit$default(x xVar, Function2 function2, Function1 function1, Function0 function0, int i, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: onInit");
        }
        if ((i & 4) != 0) {
            function0 = new Function0() { // from class: com.disney.wdpro.dash.dash_secure.w
                public final Object invoke() {
                    return Unit.INSTANCE;
                }
            };
        }
        xVar.onInit(function2, function1, function0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onInit$lambda$1(x xVar, Function2 function2, Function1 function1, Function0 function0, k kVar) {
        Intrinsics.checkNotNullParameter(kVar, "it");
        xVar.orchestratorListener = function2;
        xVar.orchestratorRemoveListener = function1;
        xVar.enabled = true;
        d0<T> d0Var = xVar.channelHelper;
        if (d0Var != null) {
            d0Var.setEnabled(true);
        }
        xVar.initListeners();
        function0.invoke();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final void privateListener$lambda$0(x xVar, com.disney.wdpro.dash.g gVar) {
        Intrinsics.checkNotNull(gVar);
        Object objLastOrNull = CollectionsKt.lastOrNull(gVar);
        String str = xVar.id;
        Objects.toString(objLastOrNull);
        if (objLastOrNull == null || xVar.isDocumentExpired(objLastOrNull)) {
            xVar.enableSemiPrivateListener();
        } else {
            if (xVar.shouldShowModule(objLastOrNull)) {
                xVar.disableSemiPrivateListener();
                xVar.disablePublicListener();
                Function2<? super T, ? super String, Unit> function2 = xVar.orchestratorListener;
                if (function2 != null) {
                    function2.invoke(xVar.enabled ? objLastOrNull : null, xVar.id);
                }
            } else {
                Function1<? super T, Unit> function1 = xVar.orchestratorRemoveListener;
                if (function1 != null) {
                    function1.invoke(xVar.enabled ? objLastOrNull : null);
                }
            }
        }
        d0<T> d0Var = xVar.channelHelper;
        if (d0Var != null) {
            d0Var.logUpdate(d0.b.SECURE, (T) objLastOrNull);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final void publicListener$lambda$0(x xVar, com.disney.wdpro.dash.g gVar) {
        Intrinsics.checkNotNull(gVar);
        Object objLastOrNull = CollectionsKt.lastOrNull(gVar);
        String str = xVar.id;
        Objects.toString(objLastOrNull);
        if (objLastOrNull == null || !xVar.shouldShowModule(objLastOrNull)) {
            Function2<? super T, ? super String, Unit> function2 = xVar.orchestratorListener;
            if (function2 != null) {
                function2.invoke((Object) null, xVar.id);
            }
        } else {
            Function2<? super T, ? super String, Unit> function3 = xVar.orchestratorListener;
            if (function3 != null) {
                function3.invoke(xVar.enabled ? objLastOrNull : null, xVar.id);
            }
        }
        d0<T> d0Var = xVar.channelHelper;
        if (d0Var != null) {
            d0Var.logUpdate(d0.b.COMMONS, (T) objLastOrNull);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final void semiPrivateListener$lambda$0(x xVar, com.disney.wdpro.dash.g gVar) {
        Intrinsics.checkNotNull(gVar);
        Object objLastOrNull = CollectionsKt.lastOrNull(gVar);
        String str = xVar.id;
        Objects.toString(objLastOrNull);
        if (objLastOrNull == null || xVar.isDocumentExpired(objLastOrNull) || !xVar.shouldShowModule(objLastOrNull)) {
            xVar.enablePublicListener();
        } else {
            xVar.disablePublicListener();
            Function2<? super T, ? super String, Unit> function2 = xVar.orchestratorListener;
            if (function2 != null) {
                function2.invoke(xVar.enabled ? objLastOrNull : null, xVar.id);
            }
        }
        d0<T> d0Var = xVar.channelHelper;
        if (d0Var != null) {
            d0Var.logUpdate(d0.b.APP_INSTANCE_ID, (T) objLastOrNull);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void setDefaultListeners() {
        disablePrivateListener();
        disableSemiPrivateListener();
        enableSemiPrivateListener();
    }

    public final void clearListeners() {
        Optional<k> optional = this.dashSecureManager;
        final Function1 function1 = new Function1() { // from class: com.disney.wdpro.dash.dash_secure.n
            public final Object invoke(Object obj) {
                return x.clearListeners$lambda$0(this.a, (k) obj);
            }
        };
        optional.ifPresent(new Consumer() { // from class: com.disney.wdpro.dash.dash_secure.o
            @Override // java.util.function.Consumer
            public final void accept(Object obj) {
                function1.invoke(obj);
            }
        });
        this.orchestratorListener = null;
        this.orchestratorRemoveListener = null;
        this.enabled = false;
        disablePublicListener();
        disableSemiPrivateListener();
        disablePrivateListener();
    }

    public final boolean getEnabled() {
        return this.enabled;
    }

    @Nullable
    public final Function2<T, String, Unit> getOrchestratorListener() {
        return this.orchestratorListener;
    }

    protected abstract boolean isDocumentExpired(@Nullable T data);

    public final void onInit(@NotNull final Function2<? super T, ? super String, Unit> listener, @NotNull final Function1<? super T, Unit> removeListener, @NotNull final Function0<Unit> onEnable) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        Intrinsics.checkNotNullParameter(removeListener, "removeListener");
        Intrinsics.checkNotNullParameter(onEnable, "onEnable");
        Optional<k> optional = this.dashSecureManager;
        final Function1 function1 = new Function1() { // from class: com.disney.wdpro.dash.dash_secure.p
            public final Object invoke(Object obj) {
                return x.onInit$lambda$1(this.a, listener, removeListener, onEnable, (k) obj);
            }
        };
        optional.ifPresent(new Consumer() { // from class: com.disney.wdpro.dash.dash_secure.q
            @Override // java.util.function.Consumer
            public final void accept(Object obj) {
                function1.invoke(obj);
            }
        });
    }

    public final void setOrchestratorListener(@Nullable Function2<? super T, ? super String, Unit> function2) {
        this.orchestratorListener = function2;
    }

    protected abstract boolean shouldShowModule(@Nullable T data);

    public /* synthetic */ x(yn.e eVar, Optional optional, d0 d0Var, String str, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(eVar, optional, d0Var, (i & 8) != 0 ? "no id" : str);
    }
}
