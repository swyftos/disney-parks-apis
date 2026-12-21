package V7;

import java.io.IOException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import jp.tokyodisneyresort.portalapp.domain.apis.exceptions.ServerErrorException;
import jp.tokyodisneyresort.portalapp.domain.apis.responses.FacilityConditionResponseV7;
import jp.tokyodisneyresort.portalapp.domain.apis.responses.FacilityScheduleResponse;
import jp.tokyodisneyresort.portalapp.domain.apis.responses.SpotlightResponse;
import p144kotlin.Metadata;
import p144kotlin.collections.C4423q;
import p144kotlin.jvm.internal.C4440k;
import p144kotlin.jvm.internal.C4448t;
import retrofit2.Response;

/* JADX INFO: renamed from: V7.n, reason: case insensitive filesystem */
/* JADX INFO: compiled from: OptionalInformationLogic.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0002\b\f\u0018\u0000 \u001b2\u00020\u0001:\u0001\u001dB)\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\fH\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u0017\u0010\u0012\u001a\u00020\u00112\u0006\u0010\r\u001a\u00020\fH\u0002¢\u0006\u0004\b\u0012\u0010\u0013J.\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00170\u00152\u0006\u0010\u0014\u001a\u00020\u00112\u000e\b\u0002\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\f0\u0015H\u0086@¢\u0006\u0004\b\u0018\u0010\u0019J#\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\f0\u00152\u000e\b\u0002\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\f0\u0015¢\u0006\u0004\b\u001b\u0010\u001cR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001d\u0010\u001eR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001f\u0010 R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010!R\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\"¨\u0006#"}, d2 = {"LV7/n;", "", "LQ7/f;", "facilityLogic", "Lf8/f;", "parkLogic", "Lo8/b;", "spotlightLogic", "LW7/d;", "parallelTaskRunner", "<init>", "(LQ7/f;Lf8/f;Lo8/b;LW7/d;)V", "LV7/C;", "apiCall", "Lza/G;", "c", "(LV7/C;)V", "", "d", "(LV7/C;)Z", "isRetry", "", "failedOptionalInformationApiCalls", "LV7/E;", "f", "(ZLjava/util/List;LCa/e;)Ljava/lang/Object;", "explicitlyFailedApiCalls", "e", "(Ljava/util/List;)Ljava/util/List;", "a", "LQ7/f;", "b", "Lf8/f;", "Lo8/b;", "LW7/d;", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class C1898n {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final a f12138e = new a(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final Q7.f facilityLogic;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final p075f8.f parkLogic;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final p192o8.b spotlightLogic;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private final W7.d parallelTaskRunner;

    /* JADX INFO: renamed from: V7.n$a */
    /* JADX INFO: compiled from: OptionalInformationLogic.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0082\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0014\u0010\u0005\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"LV7/n$a;", "", "<init>", "()V", "", "TAG", "Ljava/lang/String;", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    private static final class a {
        public /* synthetic */ a(C4440k c4440k) {
            this();
        }

        private a() {
        }
    }

    /* JADX INFO: renamed from: V7.n$b */
    /* JADX INFO: compiled from: OptionalInformationLogic.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public /* synthetic */ class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f12143a;

        static {
            int[] iArr = new int[C.values().length];
            try {
                iArr[C.PARK_CONDITION.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[C.FACILITY_SCHEDULES.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[C.FACILITY_CONDITIONS.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[C.SPOTLIGHT.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            f12143a = iArr;
        }
    }

    /* JADX INFO: renamed from: V7.n$c */
    /* JADX INFO: compiled from: OptionalInformationLogic.kt */
    @p144kotlin.coroutines.jvm.internal.f(c = "jp.tokyodisneyresort.portalapp.domain.loading.OptionalInformationLogic", f = "OptionalInformationLogic.kt", l = {50}, m = "sync")
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    static final class c extends p144kotlin.coroutines.jvm.internal.d {

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        Object f12144j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        /* synthetic */ Object f12145k;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        int f12147m;

        c(Ca.e<? super c> eVar) {
            super(eVar);
        }

        @Override // p144kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            this.f12145k = obj;
            this.f12147m |= Integer.MIN_VALUE;
            return C1898n.this.f(false, null, this);
        }
    }

    /* JADX INFO: renamed from: V7.n$d */
    /* JADX INFO: compiled from: OptionalInformationLogic.kt */
    @p144kotlin.coroutines.jvm.internal.f(c = "jp.tokyodisneyresort.portalapp.domain.loading.OptionalInformationLogic$sync$exceptions$1$1", f = "OptionalInformationLogic.kt", l = {}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Lza/G;", "<anonymous>", "()V"}, k = 3, mv = {2, 1, 0})
    static final class d extends p144kotlin.coroutines.jvm.internal.l implements Ka.l<Ca.e<? super p337za.G>, Object> {

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        int f12148j;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        final /* synthetic */ C f12150l;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        d(C c10, Ca.e<? super d> eVar) {
            super(1, eVar);
            this.f12150l = c10;
        }

        @Override // p144kotlin.coroutines.jvm.internal.a
        public final Ca.e<p337za.G> create(Ca.e<?> eVar) {
            return C1898n.this.new d(this.f12150l, eVar);
        }

        @Override // Ka.l
        public final Object invoke(Ca.e<? super p337za.G> eVar) {
            return ((d) create(eVar)).invokeSuspend(p337za.G.f62060a);
        }

        @Override // p144kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) throws ServerErrorException, IOException {
            Da.b.f();
            if (this.f12148j != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            p337za.s.b(obj);
            C1898n.this.c(this.f12150l);
            return p337za.G.f62060a;
        }
    }

    @p139k7.a
    public C1898n(Q7.f facilityLogic, p075f8.f parkLogic, p192o8.b spotlightLogic, W7.d parallelTaskRunner) {
        C4448t.f(facilityLogic, "facilityLogic");
        C4448t.f(parkLogic, "parkLogic");
        C4448t.f(spotlightLogic, "spotlightLogic");
        C4448t.f(parallelTaskRunner, "parallelTaskRunner");
        this.facilityLogic = facilityLogic;
        this.parkLogic = parkLogic;
        this.spotlightLogic = spotlightLogic;
        this.parallelTaskRunner = parallelTaskRunner;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void c(C apiCall) throws ServerErrorException, IOException {
        int i10 = b.f12143a[apiCall.ordinal()];
        if (i10 == 1) {
            p075f8.f fVar = this.parkLogic;
            fVar.p(fVar.k());
            return;
        }
        if (i10 == 2) {
            Response<FacilityScheduleResponse> responseExecute = this.facilityLogic.getFacilityService().requestFacilitySchedules().execute();
            Q7.f fVar2 = this.facilityLogic;
            C4448t.c(responseExecute);
            Object objA = P.a(responseExecute);
            C4448t.e(objA, "requireStartupResponseBody(...)");
            fVar2.e0((FacilityScheduleResponse) objA);
            return;
        }
        if (i10 == 3) {
            Response<FacilityConditionResponseV7> responseExecute2 = this.facilityLogic.getEtagFacilityService().requestFacilityConditions().execute();
            if (responseExecute2.code() == 304) {
                return;
            }
            Q7.f fVar3 = this.facilityLogic;
            C4448t.c(responseExecute2);
            Object objA2 = P.a(responseExecute2);
            C4448t.e(objA2, "requireStartupResponseBody(...)");
            fVar3.c0((FacilityConditionResponseV7) objA2);
            return;
        }
        if (i10 != 4) {
            throw new IllegalStateException((apiCall + " is not an optional information API call.").toString());
        }
        Response<SpotlightResponse> responseD = this.spotlightLogic.d();
        if (responseD.code() == 304) {
            return;
        }
        this.spotlightLogic.e((SpotlightResponse) P.a(responseD));
    }

    private final boolean d(C apiCall) {
        int i10 = b.f12143a[apiCall.ordinal()];
        if (i10 == 1) {
            return this.parkLogic.h() != null;
        }
        if (i10 == 2) {
            return this.facilityLogic.Y();
        }
        if (i10 != 3) {
            return i10 == 4 && this.spotlightLogic.b() != null;
        }
        return this.facilityLogic.W();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final p337za.G g(Exception exception) {
        C4448t.f(exception, "exception");
        jp.tokyodisneyresort.portalapp.utils.Q.b("OptionalInformationLogic", exception);
        return p337za.G.f62060a;
    }

    public final List<C> e(List<? extends C> explicitlyFailedApiCalls) {
        C4448t.f(explicitlyFailedApiCalls, "explicitlyFailedApiCalls");
        Set setG1 = C4423q.g1(explicitlyFailedApiCalls);
        List<C> listB = D.f12004a.b();
        ArrayList arrayList = new ArrayList();
        for (Object obj : listB) {
            C c10 = (C) obj;
            if (setG1.contains(c10) || !d(c10)) {
                arrayList.add(obj);
            }
        }
        return arrayList;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object f(boolean z10, List<? extends C> list, Ca.e<? super List<StartupApiCallResult>> eVar) {
        c cVar;
        List<C> list2;
        if (eVar instanceof c) {
            cVar = (c) eVar;
            int i10 = cVar.f12147m;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                cVar.f12147m = i10 - Integer.MIN_VALUE;
            } else {
                cVar = new c(eVar);
            }
        } else {
            cVar = new c(eVar);
        }
        Object objA = cVar.f12145k;
        Object objF = Da.b.f();
        int i11 = cVar.f12147m;
        if (i11 == 0) {
            p337za.s.b(objA);
            List<C> listE = z10 ? e(list) : D.f12004a.b();
            W7.d dVar = this.parallelTaskRunner;
            ArrayList arrayList = new ArrayList(C4423q.v(listE, 10));
            Iterator<T> it = listE.iterator();
            while (it.hasNext()) {
                arrayList.add(new d((C) it.next(), null));
            }
            Ka.l<? super Exception, p337za.G> lVar = new Ka.l() { // from class: V7.m
                @Override // Ka.l
                public final Object invoke(Object obj) {
                    return C1898n.g((Exception) obj);
                }
            };
            cVar.f12144j = listE;
            cVar.f12147m = 1;
            objA = dVar.a(arrayList, lVar, cVar);
            if (objA == objF) {
                return objF;
            }
            list2 = listE;
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            list2 = (List) cVar.f12144j;
            p337za.s.b(objA);
        }
        List list3 = (List) objA;
        ArrayList arrayList2 = new ArrayList(C4423q.v(list2, 10));
        int i12 = 0;
        for (Object obj : list2) {
            int i13 = i12 + 1;
            if (i12 < 0) {
                C4423q.u();
            }
            arrayList2.add(new StartupApiCallResult((C) obj, (Exception) list3.get(i12)));
            i12 = i13;
        }
        return arrayList2;
    }
}
