package p066w8;

import B8.b;
import Ka.p;
import U7.C;
import androidx.lifecycle.I;
import androidx.lifecycle.LiveData;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import org.chromium.support_lib_boundary.WebSettingsBoundaryInterface;
import p002ab.d;
import p002ab.e;
import p032kotlin.Metadata;
import p032kotlin.coroutines.jvm.internal.f;
import p032kotlin.jvm.internal.C1346t;
import p079za.G;
import p079za.s;

/* JADX INFO: compiled from: CoroutineStore.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010!\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0016\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001b\u0010\t\u001a\u00020\u00072\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\u000b\u001a\u00020\u0007H\u0014¢\u0006\u0004\b\u000b\u0010\fR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\r\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010R \u0010\u0014\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00070\u00060\u00118\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\u0013R\u001d\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00160\u00158\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0017\u0010\u0019R\u001d\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u001b0\u00158\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u0018\u001a\u0004\b\u001d\u0010\u0019¨\u0006\u001f"}, d2 = {"Lw8/g;", "Landroidx/lifecycle/I;", "Lw8/d;", "dispatcher", "<init>", "(Lw8/d;)V", "Lkotlin/Function0;", "Lza/G;", "hook", "z", "(LKa/a;)V", "u", "()V", "d", "Lw8/d;", "getDispatcher", "()Lw8/d;", "", "e", "Ljava/util/List;", "onClearHooks", "Landroidx/lifecycle/LiveData;", "Lw8/t;", "f", "Landroidx/lifecycle/LiveData;", "()Landroidx/lifecycle/LiveData;", "requestStatus", "LB8/b;", "g", "a", "actionsError", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
public class g extends I {

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private final d dispatcher;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    private final List<Ka.a<G>> onClearHooks;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    private final LiveData<RequestStatus> requestStatus;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    private final LiveData<B8.b> actionsError;

    /* JADX INFO: compiled from: SafeCollector.common.kt */
    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00028\u00000\u0001J\u001e\u0010\u0005\u001a\u00020\u00042\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002H\u0096@¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"kotlinx/coroutines/flow/internal/SafeCollector_commonKt$unsafeFlow$1", "Lab/d;", "Lab/e;", "collector", "Lza/G;", "collect", "(Lab/e;LCa/e;)Ljava/lang/Object;", "kotlinx-coroutines-core"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public static final class a implements d<Object> {
        final /* synthetic */ d a;

        /* JADX INFO: renamed from: w8.g$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: Emitters.kt */
        @Metadata(k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
        public static final class C0192a<T> implements e {
            final /* synthetic */ e a;

            /* JADX INFO: renamed from: w8.g$a$a$a, reason: collision with other inner class name */
            @f(c = "jp.tokyodisneyresort.portalapp.flux.CoroutineStore$special$$inlined$subscribe$1$2", f = "CoroutineStore.kt", l = {50}, m = "emit")
            @Metadata(k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
            public static final class C0193a extends p032kotlin.coroutines.jvm.internal.d {
                /* synthetic */ Object j;
                int k;

                public C0193a(Ca.e eVar) {
                    super(eVar);
                }

                @Override // p032kotlin.coroutines.jvm.internal.a
                public final Object invokeSuspend(Object obj) {
                    this.j = obj;
                    this.k |= Integer.MIN_VALUE;
                    return C0192a.this.emit(null, this);
                }
            }

            public C0192a(e eVar) {
                this.a = eVar;
            }

            /* JADX WARN: Code duplicated, block: B:7:0x0013  */
            @Override // p002ab.e
            public final Object emit(Object obj, Ca.e eVar) {
                C0193a c0193a;
                if (eVar instanceof C0193a) {
                    c0193a = (C0193a) eVar;
                    int i = c0193a.k;
                    if ((i & Integer.MIN_VALUE) != 0) {
                        c0193a.k = i - Integer.MIN_VALUE;
                    } else {
                        c0193a = new C0193a(eVar);
                    }
                } else {
                    c0193a = new C0193a(eVar);
                }
                Object obj2 = c0193a.j;
                Object objF = Da.b.f();
                int i2 = c0193a.k;
                if (i2 == 0) {
                    s.b(obj2);
                    e eVar2 = this.a;
                    if (obj instanceof c.RequestStatusChanged) {
                        c0193a.k = 1;
                        if (eVar2.emit(obj, c0193a) == objF) {
                            return objF;
                        }
                    }
                } else {
                    if (i2 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    s.b(obj2);
                }
                return G.a;
            }
        }

        public a(d dVar) {
            this.a = dVar;
        }

        @Override // p002ab.d
        public Object collect(e<? super Object> eVar, Ca.e eVar2) {
            Object objCollect = this.a.collect(new C0192a(eVar), eVar2);
            return objCollect == Da.b.f() ? objCollect : G.a;
        }
    }

    /* JADX INFO: compiled from: SafeCollector.common.kt */
    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00028\u00000\u0001J\u001e\u0010\u0005\u001a\u00020\u00042\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002H\u0096@¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"kotlinx/coroutines/flow/internal/SafeCollector_commonKt$unsafeFlow$1", "Lab/d;", "Lab/e;", "collector", "Lza/G;", "collect", "(Lab/e;LCa/e;)Ljava/lang/Object;", "kotlinx-coroutines-core"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public static final class b implements d<Object> {
        final /* synthetic */ d a;

        /* JADX INFO: compiled from: Emitters.kt */
        @Metadata(k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
        public static final class a<T> implements e {
            final /* synthetic */ e a;

            /* JADX INFO: renamed from: w8.g$b$a$a, reason: collision with other inner class name */
            @f(c = "jp.tokyodisneyresort.portalapp.flux.CoroutineStore$special$$inlined$subscribe$2$2", f = "CoroutineStore.kt", l = {50}, m = "emit")
            @Metadata(k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
            public static final class C0194a extends p032kotlin.coroutines.jvm.internal.d {
                /* synthetic */ Object j;
                int k;

                public C0194a(Ca.e eVar) {
                    super(eVar);
                }

                @Override // p032kotlin.coroutines.jvm.internal.a
                public final Object invokeSuspend(Object obj) {
                    this.j = obj;
                    this.k |= Integer.MIN_VALUE;
                    return a.this.emit(null, this);
                }
            }

            public a(e eVar) {
                this.a = eVar;
            }

            /* JADX WARN: Code duplicated, block: B:7:0x0013  */
            @Override // p002ab.e
            public final Object emit(Object obj, Ca.e eVar) {
                C0194a c0194a;
                if (eVar instanceof C0194a) {
                    c0194a = (C0194a) eVar;
                    int i = c0194a.k;
                    if ((i & Integer.MIN_VALUE) != 0) {
                        c0194a.k = i - Integer.MIN_VALUE;
                    } else {
                        c0194a = new C0194a(eVar);
                    }
                } else {
                    c0194a = new C0194a(eVar);
                }
                Object obj2 = c0194a.j;
                Object objF = Da.b.f();
                int i2 = c0194a.k;
                if (i2 == 0) {
                    s.b(obj2);
                    e eVar2 = this.a;
                    if (obj instanceof c.ErrorThrown) {
                        c0194a.k = 1;
                        if (eVar2.emit(obj, c0194a) == objF) {
                            return objF;
                        }
                    }
                } else {
                    if (i2 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    s.b(obj2);
                }
                return G.a;
            }
        }

        public b(d dVar) {
            this.a = dVar;
        }

        @Override // p002ab.d
        public Object collect(e<? super Object> eVar, Ca.e eVar2) {
            Object objCollect = this.a.collect(new a(eVar), eVar2);
            return objCollect == Da.b.f() ? objCollect : G.a;
        }
    }

    public g(d dispatcher) {
        C1346t.f(dispatcher, "dispatcher");
        this.dispatcher = dispatcher;
        this.onClearHooks = new ArrayList();
        this.requestStatus = C.a(new a(dispatcher.d()), this, new RequestStatus(s.STILL, u.NONE), new p() { // from class: w8.e
            @Override // Ka.p
            public final Object invoke(Object obj, Object obj2) {
                return g.A((RequestStatus) obj, (c.RequestStatusChanged) obj2);
            }
        });
        this.actionsError = C.d(new b(dispatcher.d()), this, null, new p() { // from class: w8.f
            @Override // Ka.p
            public final Object invoke(Object obj, Object obj2) {
                return g.y((b) obj, (c.ErrorThrown) obj2);
            }
        }, 2, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final RequestStatus A(RequestStatus requestStatus, c.RequestStatusChanged action) {
        C1346t.f(action, "action");
        return action.getRequestStatus();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final B8.b y(B8.b bVar, c.ErrorThrown action) {
        C1346t.f(action, "action");
        return action.getActionsError();
    }

    public final LiveData<B8.b> a() {
        return this.actionsError;
    }

    public final LiveData<RequestStatus> f() {
        return this.requestStatus;
    }

    protected void u() {
        super.u();
        Iterator<T> it = this.onClearHooks.iterator();
        while (it.hasNext()) {
            ((Ka.a) it.next()).invoke();
        }
        this.onClearHooks.clear();
    }

    public final void z(Ka.a<G> hook) {
        C1346t.f(hook, "hook");
        this.onClearHooks.add(hook);
    }
}
