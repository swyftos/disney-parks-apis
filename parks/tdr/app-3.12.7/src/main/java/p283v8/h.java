package p283v8;

import A8.b;
import Ka.p;
import androidx.p013lifecycle.I;
import androidx.p013lifecycle.LiveData;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import p012ab.d;
import p012ab.e;
import p144kotlin.Metadata;
import p144kotlin.coroutines.jvm.internal.f;
import p144kotlin.jvm.internal.C4448t;
import p311xa.D;
import p337za.G;
import p337za.s;

/* JADX INFO: compiled from: CoroutineStore.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes3.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010!\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0016\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001b\u0010\t\u001a\u00020\u00072\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\u000b\u001a\u00020\u0007H\u0014¢\u0006\u0004\b\u000b\u0010\fR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\r\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010R \u0010\u0014\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00070\u00060\u00118\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\u0013R\u001d\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00160\u00158\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0017\u0010\u0019R\u001d\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u001b0\u00158\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u0018\u001a\u0004\b\u001d\u0010\u0019¨\u0006\u001f"}, d2 = {"Lv8/h;", "Landroidx/lifecycle/I;", "Lv8/d;", "dispatcher", "<init>", "(Lv8/d;)V", "Lkotlin/Function0;", "Lza/G;", "hook", "z", "(LKa/a;)V", "u", "()V", "d", "Lv8/d;", "getDispatcher", "()Lv8/d;", "", "e", "Ljava/util/List;", "onClearHooks", "Landroidx/lifecycle/LiveData;", "Lv8/u;", "f", "Landroidx/lifecycle/LiveData;", "()Landroidx/lifecycle/LiveData;", "requestStatus", "LA8/b;", "g", "a", "actionsError", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public class h extends I {

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private final d dispatcher;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private final List<Ka.a<G>> onClearHooks;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private final LiveData<RequestStatus> requestStatus;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    private final LiveData<A8.b> actionsError;

    /* JADX INFO: compiled from: SafeCollector.common.kt */
    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00028\u00000\u0001J\u001e\u0010\u0005\u001a\u00020\u00042\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002H\u0096@¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"kotlinx/coroutines/flow/internal/SafeCollector_commonKt$unsafeFlow$1", "Lab/d;", "Lab/e;", "collector", "Lza/G;", "collect", "(Lab/e;LCa/e;)Ljava/lang/Object;", "kotlinx-coroutines-core"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class a implements d<Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ d f57407a;

        /* JADX INFO: renamed from: v8.h$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: Emitters.kt */
        @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
        public static final class C0543a<T> implements e {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ e f57408a;

            /* JADX INFO: renamed from: v8.h$a$a$a, reason: collision with other inner class name */
            @f(c = "jp.tokyodisneyresort.portalapp.flux.CoroutineStore$special$$inlined$subscribe$1$2", f = "CoroutineStore.kt", l = {50}, m = "emit")
            @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
            public static final class C0544a extends p144kotlin.coroutines.jvm.internal.d {

                /* JADX INFO: renamed from: j, reason: collision with root package name */
                /* synthetic */ Object f57409j;

                /* JADX INFO: renamed from: k, reason: collision with root package name */
                int f57410k;

                public C0544a(Ca.e eVar) {
                    super(eVar);
                }

                @Override // p144kotlin.coroutines.jvm.internal.a
                public final Object invokeSuspend(Object obj) {
                    this.f57409j = obj;
                    this.f57410k |= Integer.MIN_VALUE;
                    return C0543a.this.emit(null, this);
                }
            }

            public C0543a(e eVar) {
                this.f57408a = eVar;
            }

            /* JADX WARN: Code duplicated, block: B:7:0x0013  */
            @Override // p012ab.e
            public final Object emit(Object obj, Ca.e eVar) {
                C0544a c0544a;
                if (eVar instanceof C0544a) {
                    c0544a = (C0544a) eVar;
                    int i10 = c0544a.f57410k;
                    if ((i10 & Integer.MIN_VALUE) != 0) {
                        c0544a.f57410k = i10 - Integer.MIN_VALUE;
                    } else {
                        c0544a = new C0544a(eVar);
                    }
                } else {
                    c0544a = new C0544a(eVar);
                }
                Object obj2 = c0544a.f57409j;
                Object objF = Da.b.f();
                int i11 = c0544a.f57410k;
                if (i11 == 0) {
                    s.b(obj2);
                    e eVar2 = this.f57408a;
                    if (obj instanceof c.RequestStatusChanged) {
                        c0544a.f57410k = 1;
                        if (eVar2.emit(obj, c0544a) == objF) {
                            return objF;
                        }
                    }
                } else {
                    if (i11 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    s.b(obj2);
                }
                return G.f62060a;
            }
        }

        public a(d dVar) {
            this.f57407a = dVar;
        }

        @Override // p012ab.d
        public Object collect(e<? super Object> eVar, Ca.e eVar2) {
            Object objCollect = this.f57407a.collect(new C0543a(eVar), eVar2);
            return objCollect == Da.b.f() ? objCollect : G.f62060a;
        }
    }

    /* JADX INFO: compiled from: SafeCollector.common.kt */
    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00028\u00000\u0001J\u001e\u0010\u0005\u001a\u00020\u00042\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002H\u0096@¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"kotlinx/coroutines/flow/internal/SafeCollector_commonKt$unsafeFlow$1", "Lab/d;", "Lab/e;", "collector", "Lza/G;", "collect", "(Lab/e;LCa/e;)Ljava/lang/Object;", "kotlinx-coroutines-core"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class b implements d<Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ d f57412a;

        /* JADX INFO: compiled from: Emitters.kt */
        @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
        public static final class a<T> implements e {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ e f57413a;

            /* JADX INFO: renamed from: v8.h$b$a$a, reason: collision with other inner class name */
            @f(c = "jp.tokyodisneyresort.portalapp.flux.CoroutineStore$special$$inlined$subscribe$2$2", f = "CoroutineStore.kt", l = {50}, m = "emit")
            @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
            public static final class C0545a extends p144kotlin.coroutines.jvm.internal.d {

                /* JADX INFO: renamed from: j, reason: collision with root package name */
                /* synthetic */ Object f57414j;

                /* JADX INFO: renamed from: k, reason: collision with root package name */
                int f57415k;

                public C0545a(Ca.e eVar) {
                    super(eVar);
                }

                @Override // p144kotlin.coroutines.jvm.internal.a
                public final Object invokeSuspend(Object obj) {
                    this.f57414j = obj;
                    this.f57415k |= Integer.MIN_VALUE;
                    return a.this.emit(null, this);
                }
            }

            public a(e eVar) {
                this.f57413a = eVar;
            }

            /* JADX WARN: Code duplicated, block: B:7:0x0013  */
            @Override // p012ab.e
            public final Object emit(Object obj, Ca.e eVar) {
                C0545a c0545a;
                if (eVar instanceof C0545a) {
                    c0545a = (C0545a) eVar;
                    int i10 = c0545a.f57415k;
                    if ((i10 & Integer.MIN_VALUE) != 0) {
                        c0545a.f57415k = i10 - Integer.MIN_VALUE;
                    } else {
                        c0545a = new C0545a(eVar);
                    }
                } else {
                    c0545a = new C0545a(eVar);
                }
                Object obj2 = c0545a.f57414j;
                Object objF = Da.b.f();
                int i11 = c0545a.f57415k;
                if (i11 == 0) {
                    s.b(obj2);
                    e eVar2 = this.f57413a;
                    if (obj instanceof c.ErrorThrown) {
                        c0545a.f57415k = 1;
                        if (eVar2.emit(obj, c0545a) == objF) {
                            return objF;
                        }
                    }
                } else {
                    if (i11 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    s.b(obj2);
                }
                return G.f62060a;
            }
        }

        public b(d dVar) {
            this.f57412a = dVar;
        }

        @Override // p012ab.d
        public Object collect(e<? super Object> eVar, Ca.e eVar2) {
            Object objCollect = this.f57412a.collect(new a(eVar), eVar2);
            return objCollect == Da.b.f() ? objCollect : G.f62060a;
        }
    }

    public h(d dispatcher) {
        C4448t.f(dispatcher, "dispatcher");
        this.dispatcher = dispatcher;
        this.onClearHooks = new ArrayList();
        this.requestStatus = D.a(new a(dispatcher.d()), this, new RequestStatus(t.STILL, v.NONE), new p() { // from class: v8.f
            @Override // Ka.p
            public final Object invoke(Object obj, Object obj2) {
                return h.A((RequestStatus) obj, (c.RequestStatusChanged) obj2);
            }
        });
        this.actionsError = D.d(new b(dispatcher.d()), this, null, new p() { // from class: v8.g
            @Override // Ka.p
            public final Object invoke(Object obj, Object obj2) {
                return h.y((b) obj, (c.ErrorThrown) obj2);
            }
        }, 2, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final RequestStatus A(RequestStatus requestStatus, c.RequestStatusChanged action) {
        C4448t.f(action, "action");
        return action.getRequestStatus();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final A8.b y(A8.b bVar, c.ErrorThrown action) {
        C4448t.f(action, "action");
        return action.getActionsError();
    }

    public final LiveData<A8.b> a() {
        return this.actionsError;
    }

    public final LiveData<RequestStatus> f() {
        return this.requestStatus;
    }

    @Override // androidx.p013lifecycle.I
    protected void u() {
        super.u();
        Iterator<T> it = this.onClearHooks.iterator();
        while (it.hasNext()) {
            ((Ka.a) it.next()).invoke();
        }
        this.onClearHooks.clear();
    }

    public final void z(Ka.a<G> hook) {
        C4448t.f(hook, "hook");
        this.onClearHooks.add(hook);
    }
}
