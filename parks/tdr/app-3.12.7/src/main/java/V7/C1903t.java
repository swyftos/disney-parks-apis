package V7;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import p144kotlin.Metadata;
import p144kotlin.collections.C4423q;
import p144kotlin.jvm.internal.C4440k;
import p144kotlin.jvm.internal.C4448t;

/* JADX INFO: renamed from: V7.t, reason: case insensitive filesystem */
/* JADX INFO: compiled from: RequiredInformationLogic.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u000f\u0018\u0000 \"2\u00020\u0001:\u0001\u001cB)\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\fH\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u0017\u0010\u0012\u001a\u00020\u00112\u0006\u0010\r\u001a\u00020\fH\u0002¢\u0006\u0004\b\u0012\u0010\u0013J\u001e\u0010\u0016\u001a\u00020\u000e2\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\f0\u0014H\u0086@¢\u0006\u0004\b\u0016\u0010\u0017J\u0013\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\f0\u0014¢\u0006\u0004\b\u0018\u0010\u0019J\r\u0010\u001a\u001a\u00020\u0011¢\u0006\u0004\b\u001a\u0010\u001bR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001c\u0010\u001dR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001e\u0010\u001fR\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010 R\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010!¨\u0006#"}, d2 = {"LV7/t;", "", "LG7/d;", "applicationLogic", "LQ7/f;", "facilityLogic", "Lf8/f;", "parkLogic", "LW7/d;", "parallelTaskRunner", "<init>", "(LG7/d;LQ7/f;Lf8/f;LW7/d;)V", "LV7/C;", "apiCall", "Lza/G;", "c", "(LV7/C;)V", "", "f", "(LV7/C;)Z", "", "apiCalls", "d", "(Ljava/util/List;LCa/e;)Ljava/lang/Object;", "h", "()Ljava/util/List;", "g", "()Z", "a", "LG7/d;", "b", "LQ7/f;", "Lf8/f;", "LW7/d;", "e", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class C1903t {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final a f12170e = new a(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final G7.d applicationLogic;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final Q7.f facilityLogic;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final p075f8.f parkLogic;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private final W7.d parallelTaskRunner;

    /* JADX INFO: renamed from: V7.t$a */
    /* JADX INFO: compiled from: RequiredInformationLogic.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0082\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0014\u0010\u0005\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"LV7/t$a;", "", "<init>", "()V", "", "TAG", "Ljava/lang/String;", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    private static final class a {
        public /* synthetic */ a(C4440k c4440k) {
            this();
        }

        private a() {
        }
    }

    /* JADX INFO: renamed from: V7.t$b */
    /* JADX INFO: compiled from: RequiredInformationLogic.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public /* synthetic */ class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f12175a;

        static {
            int[] iArr = new int[C.values().length];
            try {
                iArr[C.FACILITY_INFORMATION.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[C.FACILITY_FILTERS.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[C.APPLICATION_MASTER.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[C.PARK_AREAS.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            f12175a = iArr;
        }
    }

    /* JADX INFO: renamed from: V7.t$c */
    /* JADX INFO: compiled from: RequiredInformationLogic.kt */
    @p144kotlin.coroutines.jvm.internal.f(c = "jp.tokyodisneyresort.portalapp.domain.loading.RequiredInformationLogic", f = "RequiredInformationLogic.kt", l = {43}, m = "fetchRequiredInformation")
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    static final class c extends p144kotlin.coroutines.jvm.internal.d {

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        Object f12176j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        /* synthetic */ Object f12177k;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        int f12179m;

        c(Ca.e<? super c> eVar) {
            super(eVar);
        }

        @Override // p144kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            this.f12177k = obj;
            this.f12179m |= Integer.MIN_VALUE;
            return C1903t.this.d(null, this);
        }
    }

    /* JADX INFO: renamed from: V7.t$d */
    /* JADX INFO: compiled from: RequiredInformationLogic.kt */
    @p144kotlin.coroutines.jvm.internal.f(c = "jp.tokyodisneyresort.portalapp.domain.loading.RequiredInformationLogic$fetchRequiredInformation$exceptions$1$1", f = "RequiredInformationLogic.kt", l = {}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Lza/G;", "<anonymous>", "()V"}, k = 3, mv = {2, 1, 0})
    static final class d extends p144kotlin.coroutines.jvm.internal.l implements Ka.l<Ca.e<? super p337za.G>, Object> {

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        int f12180j;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        final /* synthetic */ C f12182l;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        d(C c10, Ca.e<? super d> eVar) {
            super(1, eVar);
            this.f12182l = c10;
        }

        @Override // p144kotlin.coroutines.jvm.internal.a
        public final Ca.e<p337za.G> create(Ca.e<?> eVar) {
            return C1903t.this.new d(this.f12182l, eVar);
        }

        @Override // Ka.l
        public final Object invoke(Ca.e<? super p337za.G> eVar) {
            return ((d) create(eVar)).invokeSuspend(p337za.G.f62060a);
        }

        @Override // p144kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) throws Exception {
            Da.b.f();
            if (this.f12180j != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            p337za.s.b(obj);
            C1903t.this.c(this.f12182l);
            return p337za.G.f62060a;
        }
    }

    @p139k7.a
    public C1903t(G7.d applicationLogic, Q7.f facilityLogic, p075f8.f parkLogic, W7.d parallelTaskRunner) {
        C4448t.f(applicationLogic, "applicationLogic");
        C4448t.f(facilityLogic, "facilityLogic");
        C4448t.f(parkLogic, "parkLogic");
        C4448t.f(parallelTaskRunner, "parallelTaskRunner");
        this.applicationLogic = applicationLogic;
        this.facilityLogic = facilityLogic;
        this.parkLogic = parkLogic;
        this.parallelTaskRunner = parallelTaskRunner;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void c(C apiCall) throws Exception {
        int i10 = b.f12175a[apiCall.ordinal()];
        if (i10 == 1) {
            this.facilityLogic.h();
            return;
        }
        if (i10 == 2) {
            this.facilityLogic.i();
            return;
        }
        if (i10 == 3) {
            this.applicationLogic.h();
        } else {
            if (i10 == 4) {
                this.parkLogic.e();
                return;
            }
            throw new IllegalStateException((apiCall + " is not a required information API call.").toString());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final p337za.G e(Exception exception) {
        C4448t.f(exception, "exception");
        jp.tokyodisneyresort.portalapp.utils.Q.b("RequiredInformationLogic", exception);
        return p337za.G.f62060a;
    }

    private final boolean f(C apiCall) {
        int i10 = b.f12175a[apiCall.ordinal()];
        if (i10 == 1) {
            return this.facilityLogic.V();
        }
        if (i10 == 2) {
            return this.facilityLogic.X();
        }
        if (i10 == 3) {
            return this.applicationLogic.m();
        }
        if (i10 != 4) {
            return false;
        }
        return this.parkLogic.i();
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object d(List<? extends C> list, Ca.e<? super p337za.G> eVar) throws Exception {
        c cVar;
        if (eVar instanceof c) {
            cVar = (c) eVar;
            int i10 = cVar.f12179m;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                cVar.f12179m = i10 - Integer.MIN_VALUE;
            } else {
                cVar = new c(eVar);
            }
        } else {
            cVar = new c(eVar);
        }
        Object objA = cVar.f12177k;
        Object objF = Da.b.f();
        int i11 = cVar.f12179m;
        if (i11 == 0) {
            p337za.s.b(objA);
            W7.d dVar = this.parallelTaskRunner;
            ArrayList arrayList = new ArrayList(C4423q.v(list, 10));
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                arrayList.add(new d((C) it.next(), null));
            }
            Ka.l<? super Exception, p337za.G> lVar = new Ka.l() { // from class: V7.s
                @Override // Ka.l
                public final Object invoke(Object obj) {
                    return C1903t.e((Exception) obj);
                }
            };
            cVar.f12176j = this;
            cVar.f12179m = 1;
            objA = dVar.a(arrayList, lVar, cVar);
            if (objA == objF) {
                return objF;
            }
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            this = (C1903t) cVar.f12176j;
            p337za.s.b(objA);
        }
        Exception exc = (Exception) C4423q.n0(C4423q.i0((List) objA));
        if (exc == null) {
            return p337za.G.f62060a;
        }
        if (this.applicationLogic.n()) {
            return p337za.G.f62060a;
        }
        throw exc;
    }

    public final boolean g() {
        return !f(C.APPLICATION_MASTER);
    }

    public final List<C> h() {
        List<C> listC = D.f12004a.c();
        ArrayList arrayList = new ArrayList();
        for (Object obj : listC) {
            if (!f((C) obj)) {
                arrayList.add(obj);
            }
        }
        return arrayList;
    }
}
