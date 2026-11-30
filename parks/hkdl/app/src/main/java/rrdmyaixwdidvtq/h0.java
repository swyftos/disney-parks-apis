package rrdmyaixwdidvtq;

import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.os.Build;
import gq0.i1;
import java.lang.reflect.InvocationTargetException;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.internal.IntCompanionObject;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: hkdl-dex\classes10.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\b\u0000\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0017\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u0013\u0010\t\u001a\u00020\u0002H\u0096@ø\u0001\u0000¢\u0006\u0004\b\t\u0010\nR\u0014\u0010\u0004\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0004\u0010\u000bR\u0014\u0010\u0006\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\f\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\r"}, d2 = {"Lcom/inmobile/sse/core/ids/AnomalyIdProvider;", "Lcom/inmobile/sse/datacollection/providers/SingleDatumProvider;", "", "Landroid/content/Context;", "appContext", "Lcom/inmobile/sse/datacollection/providers/DataManager;", "dataManager", "<init>", "(Landroid/content/Context;Lcom/inmobile/sse/datacollection/providers/DataManager;)V", "provide", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Landroid/content/Context;", "Lcom/inmobile/sse/datacollection/providers/DataManager;", "sse_stNormalRelease"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class h0 extends gq0.d<String> {
    public static int j = 18;
    public static int k = 0;
    public static int l = 1;
    public static int m = 2;
    private final Context h;
    private final j i;

    @Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
    @DebugMetadata(c = "com.inmobile.sse.core.ids.AnomalyIdProvider", f = "AnomalyIdProvider.kt", i = {0}, l = {17}, m = "provide", n = {"this"}, s = {"L$0"})
    public static final class a extends ContinuationImpl {
        public Object j;
        public /* synthetic */ Object k;
        public int m;

        public a(Continuation<? super a> continuation) {
            super(continuation);
        }

        public static int k() {
            return 1;
        }

        public static int l() {
            return 81;
        }

        public static int m() {
            return 0;
        }

        public static int n() {
            return 2;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) throws Throwable {
            this.k = obj;
            this.m |= IntCompanionObject.MIN_VALUE;
            h0 h0Var = h0.this;
            if (((l() + k()) * l()) % n() != m()) {
                int iL = ((l() + k()) * l()) % n();
                m();
            }
            Object objF = h0Var.f(this);
            int iL2 = ((l() + k()) * l()) % n();
            m();
            return objF;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h0(Context appContext, j dataManager) {
        super(rrdmyaixwdidvtq.a.b.a.f(), null, 2, null);
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        Intrinsics.checkNotNullParameter(dataManager, "dataManager");
        this.h = appContext;
        this.i = dataManager;
    }

    public static int i() {
        return 61;
    }

    /* JADX WARN: Code duplicated, block: B:12:0x0037  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code duplicated, block: B:9:0x0029  */
    @Override // gq0.d
    public Object f(Continuation<? super String> continuation) throws Throwable {
        a aVar;
        int i;
        int i2;
        int i3;
        int i4;
        ApplicationInfo applicationInfo;
        if (continuation instanceof a) {
            aVar = (a) continuation;
            int i5 = aVar.m;
            if ((i5 & IntCompanionObject.MIN_VALUE) != 0) {
                aVar.m = i5 - IntCompanionObject.MIN_VALUE;
            } else {
                aVar = new a(continuation);
                i = j;
                i2 = l;
                i3 = m;
                i4 = ((i + i2) * i) % i3;
                if (((i2 + i) * i) % i3 != k) {
                    j = 92;
                    k = i();
                }
                if (i4 != k) {
                    j = 4;
                    k = 14;
                }
            }
        } else {
            aVar = new a(continuation);
            i = j;
            i2 = l;
            i3 = m;
            i4 = ((i + i2) * i) % i3;
            if (((i2 + i) * i) % i3 != k) {
                j = 92;
                k = i();
            }
            if (i4 != k) {
                j = 4;
                k = 14;
            }
        }
        Object objA = aVar.k;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i6 = aVar.m;
        if (i6 == 0) {
            ResultKt.throwOnFailure(objA);
            j jVar = this.i;
            rrdmyaixwdidvtq.a.b bVar = rrdmyaixwdidvtq.a.b.a;
            List<? extends gq0.o<?>> listListOf = CollectionsKt.listOf((Object[]) new gq0.o[]{bVar.j(), bVar.h()});
            aVar.j = this;
            aVar.m = 1;
            objA = jVar.a(listListOf, aVar);
            if (objA == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i6 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            this = (h0) aVar.j;
            ResultKt.throwOnFailure(objA);
        }
        f fVar = (f) objA;
        if (Build.VERSION.SDK_INT >= 33) {
            try {
                applicationInfo = ((PackageManager) Class.forName(C0119.m17740472047204720472(")7.=;62|3@@G9CJ\u0005\u001bHHOAUR", (char) (C0154.m18300415041504150415() ^ 326587094), (char) (C0152.m1827041504150415() ^ 1675860219), (char) (C0151.m1823041504150415() ^ (-1960808927)))).getMethod(C0119.m17740472047204720472("~\u0011pL2D\rW],(|Z](6\u0004", (char) (C0152.m1827041504150415() ^ 1675860148), (char) (C0151.m1823041504150415() ^ (-1960808814)), (char) (C0152.m1827041504150415() ^ 1675860055)), null).invoke(this.h, null)).getApplicationInfo(this.h.getPackageName(), PackageManager.ApplicationInfoFlags.of(0L));
            } catch (InvocationTargetException e) {
                throw e.getCause();
            }
        } else {
            try {
                applicationInfo = ((PackageManager) Class.forName(C0119.m177004720472047204720472("0l\u0005:g\u0017e/\bWLx\u0019$:\u0019c*A?rb4", (char) (C0151.m1823041504150415() ^ (-1960808714)), (char) (C0152.m1827041504150415() ^ 1675860049))).getMethod(C0119.m17740472047204720472("\b_\b}(\u0004&5U-.\\\u0003Oo\u0007.", (char) (C0153.m182904150415() ^ (-125442680)), (char) (C0153.m182904150415() ^ (-125442704)), (char) (C0152.m1827041504150415() ^ 1675860052)), null).invoke(this.h, null)).getApplicationInfo(this.h.getPackageName(), 0);
            } catch (InvocationTargetException e2) {
                throw e2.getCause();
            }
        }
        int i7 = applicationInfo.uid;
        rrdmyaixwdidvtq.a.b bVar2 = rrdmyaixwdidvtq.a.b.a;
        return i1.j(((String) fVar.f(bVar2.j())) + ((String) fVar.f(bVar2.h())) + i7);
    }
}
