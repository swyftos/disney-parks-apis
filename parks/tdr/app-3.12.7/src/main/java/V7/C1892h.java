package V7;

import android.content.Context;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import jp.tokyodisneyresort.portalapp.domain.apis.exceptions.ServerErrorException;
import p144kotlin.Metadata;
import p144kotlin.collections.C4423q;
import p144kotlin.jvm.internal.C4440k;
import p144kotlin.jvm.internal.C4448t;

/* JADX INFO: renamed from: V7.h, reason: case insensitive filesystem */
/* JADX INFO: compiled from: BasicInformationLogic.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\u0018\u0000 \u000f2\u00020\u0001:\u0002\u0016\u0018B!\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u001f\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\fH\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\"\u0010\u0014\u001a\u00020\u00132\u0006\u0010\r\u001a\u00020\f2\b\b\u0002\u0010\u0012\u001a\u00020\u0011H\u0086@¢\u0006\u0004\b\u0014\u0010\u0015R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0018\u0010\u0019R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001a\u0010\u001b¨\u0006\u001c"}, d2 = {"LV7/h;", "", "LV7/k;", "loggedInAccountBasicInformationLogic", "LV7/y;", "reservationTicketPreparationLogic", "LW7/d;", "parallelTaskRunner", "<init>", "(LV7/k;LV7/y;LW7/d;)V", "LV7/C;", "apiCall", "Landroid/content/Context;", "context", "LV7/h$b;", "d", "(LV7/C;Landroid/content/Context;)LV7/h$b;", "", "caller", "LV7/G;", "f", "(Landroid/content/Context;Ljava/lang/String;LCa/e;)Ljava/lang/Object;", "a", "LV7/k;", "b", "LV7/y;", "c", "LW7/d;", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class C1892h {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final a f12100d = new a(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final C1895k loggedInAccountBasicInformationLogic;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final y reservationTicketPreparationLogic;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final W7.d parallelTaskRunner;

    /* JADX INFO: renamed from: V7.h$a */
    /* JADX INFO: compiled from: BasicInformationLogic.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0082\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0014\u0010\u0005\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"LV7/h$a;", "", "<init>", "()V", "", "TAG", "Ljava/lang/String;", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    private static final class a {
        public /* synthetic */ a(C4440k c4440k) {
            this();
        }

        private a() {
        }
    }

    /* JADX INFO: renamed from: V7.h$b, reason: from toString */
    /* JADX INFO: compiled from: BasicInformationLogic.kt */
    @Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\n\b\u0082\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u000e\u0010\u0006\u001a\n\u0018\u00010\u0004j\u0004\u0018\u0001`\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0012\u001a\u00020\u00112\b\u0010\u0010\u001a\u0004\u0018\u00010\u000fHÖ\u0003¢\u0006\u0004\b\u0012\u0010\u0013R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017R\u001f\u0010\u0006\u001a\n\u0018\u00010\u0004j\u0004\u0018\u0001`\u00058\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u0014\u0010\u001a¨\u0006\u001b"}, d2 = {"LV7/h$b;", "LW7/c;", "LV7/C;", "apiCall", "Ljava/lang/Exception;", "Lkotlin/Exception;", "exception", "<init>", "(LV7/C;Ljava/lang/Exception;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "b", "LV7/C;", "a", "()LV7/C;", "c", "Ljava/lang/Exception;", "()Ljava/lang/Exception;", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    private static final /* data */ class DirectInformationTaskResult extends W7.c {

        /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata and from toString */
        private final C apiCall;

        /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata and from toString */
        private final Exception exception;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public DirectInformationTaskResult(C apiCall, Exception exc) {
            super(C4423q.e(exc));
            C4448t.f(apiCall, "apiCall");
            this.apiCall = apiCall;
            this.exception = exc;
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        public final C getApiCall() {
            return this.apiCall;
        }

        /* JADX INFO: renamed from: b, reason: from getter */
        public final Exception getException() {
            return this.exception;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof DirectInformationTaskResult)) {
                return false;
            }
            DirectInformationTaskResult directInformationTaskResult = (DirectInformationTaskResult) other;
            return this.apiCall == directInformationTaskResult.apiCall && C4448t.a(this.exception, directInformationTaskResult.exception);
        }

        public int hashCode() {
            int iHashCode = this.apiCall.hashCode() * 31;
            Exception exc = this.exception;
            return iHashCode + (exc == null ? 0 : exc.hashCode());
        }

        public String toString() {
            return "DirectInformationTaskResult(apiCall=" + this.apiCall + ", exception=" + this.exception + ")";
        }
    }

    /* JADX INFO: renamed from: V7.h$c */
    /* JADX INFO: compiled from: BasicInformationLogic.kt */
    @p144kotlin.coroutines.jvm.internal.f(c = "jp.tokyodisneyresort.portalapp.domain.loading.BasicInformationLogic", f = "BasicInformationLogic.kt", l = {51}, m = "sync")
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    static final class c extends p144kotlin.coroutines.jvm.internal.d {

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        Object f12106j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        Object f12107k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        /* synthetic */ Object f12108l;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        int f12110n;

        c(Ca.e<? super c> eVar) {
            super(eVar);
        }

        @Override // p144kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            this.f12108l = obj;
            this.f12110n |= Integer.MIN_VALUE;
            return C1892h.this.f(null, null, this);
        }
    }

    /* JADX INFO: renamed from: V7.h$d */
    /* JADX INFO: compiled from: BasicInformationLogic.kt */
    @p144kotlin.coroutines.jvm.internal.f(c = "jp.tokyodisneyresort.portalapp.domain.loading.BasicInformationLogic$sync$tasks$1$1$1", f = "BasicInformationLogic.kt", l = {}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"LW7/c;", "<anonymous>", "()LW7/c;"}, k = 3, mv = {2, 1, 0})
    static final class d extends p144kotlin.coroutines.jvm.internal.l implements Ka.l<Ca.e<? super W7.c>, Object> {

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        int f12111j;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        final /* synthetic */ C f12113l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        final /* synthetic */ Context f12114m;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        d(C c10, Context context, Ca.e<? super d> eVar) {
            super(1, eVar);
            this.f12113l = c10;
            this.f12114m = context;
        }

        @Override // p144kotlin.coroutines.jvm.internal.a
        public final Ca.e<p337za.G> create(Ca.e<?> eVar) {
            return C1892h.this.new d(this.f12113l, this.f12114m, eVar);
        }

        @Override // Ka.l
        public final Object invoke(Ca.e<? super W7.c> eVar) {
            return ((d) create(eVar)).invokeSuspend(p337za.G.f62060a);
        }

        @Override // p144kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            Da.b.f();
            if (this.f12111j != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            p337za.s.b(obj);
            return C1892h.this.d(this.f12113l, this.f12114m);
        }
    }

    /* JADX INFO: renamed from: V7.h$e */
    /* JADX INFO: compiled from: BasicInformationLogic.kt */
    @p144kotlin.coroutines.jvm.internal.f(c = "jp.tokyodisneyresort.portalapp.domain.loading.BasicInformationLogic$sync$tasks$1$2", f = "BasicInformationLogic.kt", l = {}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"LW7/c;", "<anonymous>", "()LW7/c;"}, k = 3, mv = {2, 1, 0})
    static final class e extends p144kotlin.coroutines.jvm.internal.l implements Ka.l<Ca.e<? super W7.c>, Object> {

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        int f12115j;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        final /* synthetic */ String f12117l;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        e(String str, Ca.e<? super e> eVar) {
            super(1, eVar);
            this.f12117l = str;
        }

        @Override // p144kotlin.coroutines.jvm.internal.a
        public final Ca.e<p337za.G> create(Ca.e<?> eVar) {
            return C1892h.this.new e(this.f12117l, eVar);
        }

        @Override // Ka.l
        public final Object invoke(Ca.e<? super W7.c> eVar) {
            return ((e) create(eVar)).invokeSuspend(p337za.G.f62060a);
        }

        @Override // p144kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            Da.b.f();
            if (this.f12115j != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            p337za.s.b(obj);
            return C1892h.this.reservationTicketPreparationLogic.g(this.f12117l);
        }
    }

    /* JADX INFO: renamed from: V7.h$f */
    /* JADX INFO: compiled from: BasicInformationLogic.kt */
    @p144kotlin.coroutines.jvm.internal.f(c = "jp.tokyodisneyresort.portalapp.domain.loading.BasicInformationLogic$sync$tasks$1$3", f = "BasicInformationLogic.kt", l = {}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"LW7/c;", "<anonymous>", "()LW7/c;"}, k = 3, mv = {2, 1, 0})
    static final class f extends p144kotlin.coroutines.jvm.internal.l implements Ka.l<Ca.e<? super W7.c>, Object> {

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        int f12118j;

        f(Ca.e<? super f> eVar) {
            super(1, eVar);
        }

        @Override // p144kotlin.coroutines.jvm.internal.a
        public final Ca.e<p337za.G> create(Ca.e<?> eVar) {
            return C1892h.this.new f(eVar);
        }

        @Override // Ka.l
        public final Object invoke(Ca.e<? super W7.c> eVar) {
            return ((f) create(eVar)).invokeSuspend(p337za.G.f62060a);
        }

        @Override // p144kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            Da.b.f();
            if (this.f12118j != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            p337za.s.b(obj);
            return C1892h.this.reservationTicketPreparationLogic.i();
        }
    }

    /* JADX INFO: renamed from: V7.h$g */
    /* JADX INFO: compiled from: BasicInformationLogic.kt */
    @p144kotlin.coroutines.jvm.internal.f(c = "jp.tokyodisneyresort.portalapp.domain.loading.BasicInformationLogic$sync$tasks$1$4", f = "BasicInformationLogic.kt", l = {}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"LW7/c;", "<anonymous>", "()LW7/c;"}, k = 3, mv = {2, 1, 0})
    static final class g extends p144kotlin.coroutines.jvm.internal.l implements Ka.l<Ca.e<? super W7.c>, Object> {

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        int f12120j;

        g(Ca.e<? super g> eVar) {
            super(1, eVar);
        }

        @Override // p144kotlin.coroutines.jvm.internal.a
        public final Ca.e<p337za.G> create(Ca.e<?> eVar) {
            return C1892h.this.new g(eVar);
        }

        @Override // Ka.l
        public final Object invoke(Ca.e<? super W7.c> eVar) {
            return ((g) create(eVar)).invokeSuspend(p337za.G.f62060a);
        }

        @Override // p144kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            Da.b.f();
            if (this.f12120j != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            p337za.s.b(obj);
            return C1892h.this.reservationTicketPreparationLogic.e();
        }
    }

    @p139k7.a
    public C1892h(C1895k loggedInAccountBasicInformationLogic, y reservationTicketPreparationLogic, W7.d parallelTaskRunner) {
        C4448t.f(loggedInAccountBasicInformationLogic, "loggedInAccountBasicInformationLogic");
        C4448t.f(reservationTicketPreparationLogic, "reservationTicketPreparationLogic");
        C4448t.f(parallelTaskRunner, "parallelTaskRunner");
        this.loggedInAccountBasicInformationLogic = loggedInAccountBasicInformationLogic;
        this.reservationTicketPreparationLogic = reservationTicketPreparationLogic;
        this.parallelTaskRunner = parallelTaskRunner;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final DirectInformationTaskResult d(final C apiCall, final Context context) {
        jp.tokyodisneyresort.portalapp.utils.Q.f("BasicInformationLogic", new Ka.a() { // from class: V7.g
            @Override // Ka.a
            public final Object invoke() {
                return C1892h.e(this.f12097a, apiCall, context);
            }
        });
        return new DirectInformationTaskResult(apiCall, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final p337za.G e(C1892h c1892h, C c10, Context context) throws ServerErrorException, IOException {
        c1892h.loggedInAccountBasicInformationLogic.a(c10, context);
        return p337za.G.f62060a;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object f(Context context, String str, Ca.e<? super StartupBasicInformationPreparationResult> eVar) {
        c cVar;
        C1892h c1892h;
        List<C> list;
        if (eVar instanceof c) {
            cVar = (c) eVar;
            int i10 = cVar.f12110n;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                cVar.f12110n = i10 - Integer.MIN_VALUE;
            } else {
                cVar = new c(eVar);
            }
        } else {
            cVar = new c(eVar);
        }
        Object obj = cVar.f12108l;
        Object objF = Da.b.f();
        int i11 = cVar.f12110n;
        if (i11 == 0) {
            p337za.s.b(obj);
            List<C> listA = D.f12004a.a();
            List listC = C4423q.c();
            Iterator<T> it = listA.iterator();
            while (it.hasNext()) {
                listC.add(new d((C) it.next(), context, null));
            }
            listC.add(new e(str, null));
            listC.add(new f(null));
            listC.add(new g(null));
            List listA2 = C4423q.a(listC);
            W7.d dVar = this.parallelTaskRunner;
            cVar.f12106j = this;
            cVar.f12107k = listA;
            cVar.f12110n = 1;
            Object objB = dVar.b(listA2, cVar);
            if (objB == objF) {
                return objF;
            }
            c1892h = this;
            list = listA;
            obj = objB;
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            list = (List) cVar.f12107k;
            c1892h = (C1892h) cVar.f12106j;
            p337za.s.b(obj);
        }
        List list2 = (List) obj;
        ArrayList arrayList = new ArrayList();
        for (Object obj2 : list2) {
            if (obj2 instanceof DirectInformationTaskResult) {
                arrayList.add(obj2);
            }
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap(Pa.f.c(p144kotlin.collections.M.d(C4423q.v(arrayList, 10)), 16));
        for (Object obj3 : arrayList) {
            linkedHashMap.put(((DirectInformationTaskResult) obj3).getApiCall(), obj3);
        }
        ArrayList arrayList2 = new ArrayList();
        for (Object obj4 : list2) {
            if (obj4 instanceof ReservationTicketPreparationTaskResult) {
                arrayList2.add(obj4);
            }
        }
        ArrayList arrayList3 = new ArrayList(C4423q.v(list, 10));
        Iterator<T> it2 = list.iterator();
        while (it2.hasNext()) {
            arrayList3.add(((DirectInformationTaskResult) p144kotlin.collections.M.i(linkedHashMap, (C) it2.next())).getException());
        }
        return new StartupBasicInformationPreparationResult(arrayList3, c1892h.reservationTicketPreparationLogic.d(arrayList2));
    }
}
