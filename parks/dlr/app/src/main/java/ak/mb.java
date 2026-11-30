package ak;

import android.graphics.Point;
import android.graphics.Rect;
import android.view.View;
import java.util.UUID;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes13.dex */
public final class mb {

    @NotNull
    public final sf a;

    @NotNull
    public final m1 b;

    @NotNull
    public final jh c;

    @NotNull
    public final al d;

    @Nullable
    public za e;

    @Nullable
    public al.a f;

    @Nullable
    public m1.a g;

    public mb(sf sfVar, m1 m1Var, jh jhVar) {
        al alVar = new al();
        Intrinsics.checkNotNullParameter(sfVar, "verticalScrollViewScreenRecorder");
        Intrinsics.checkNotNullParameter(m1Var, "viewScroller");
        Intrinsics.checkNotNullParameter(jhVar, "pauseStateSetter");
        Intrinsics.checkNotNullParameter(alVar, "appBarHandler");
        this.a = sfVar;
        this.b = m1Var;
        this.c = jhVar;
        this.d = alVar;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final Object b(mb mbVar, Point point, zd zdVar, t8 t8Var) throws NoWhenBranchMatchedException {
        int height;
        int i;
        boolean z = zdVar instanceof zd.a;
        if (z) {
            height = ((zd.a) zdVar).a.getWidth();
        } else {
            if (!(zdVar instanceof zd.b ? true : zdVar instanceof zd.c)) {
                throw new NoWhenBranchMatchedException();
            }
            height = zdVar.a().getHeight();
        }
        int i2 = height;
        if (z) {
            i = point.x;
        } else {
            if (!(zdVar instanceof zd.b ? true : zdVar instanceof zd.c)) {
                throw new NoWhenBranchMatchedException();
            }
            i = point.y;
        }
        int i3 = i;
        float f = i2;
        int iCeil = (int) Math.ceil((i3 + f) / f);
        String string = UUID.randomUUID().toString();
        Intrinsics.checkNotNullExpressionValue(string, "randomUUID().toString()");
        Object objA = mbVar.a(0, iCeil, i2, i3, string, zdVar, t8Var);
        return objA == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objA : Unit.INSTANCE;
    }

    /* JADX WARN: Code duplicated, block: B:27:0x008b  */
    /* JADX WARN: Code duplicated, block: B:29:0x0090  */
    /* JADX WARN: Code duplicated, block: B:30:0x0092  */
    /* JADX WARN: Code duplicated, block: B:34:0x009f A[Catch: all -> 0x00a5, TryCatch #2 {all -> 0x00a5, blocks: (B:50:0x00f6, B:52:0x0100, B:32:0x009b, B:34:0x009f, B:43:0x00b7, B:37:0x00a8, B:42:0x00b2, B:40:0x00ae, B:31:0x0097), top: B:79:0x00f6 }] */
    /* JADX WARN: Code duplicated, block: B:37:0x00a8 A[Catch: all -> 0x00a5, TryCatch #2 {all -> 0x00a5, blocks: (B:50:0x00f6, B:52:0x0100, B:32:0x009b, B:34:0x009f, B:43:0x00b7, B:37:0x00a8, B:42:0x00b2, B:40:0x00ae, B:31:0x0097), top: B:79:0x00f6 }] */
    /* JADX WARN: Code duplicated, block: B:39:0x00ac  */
    /* JADX WARN: Code duplicated, block: B:40:0x00ae A[Catch: all -> 0x00a5, TryCatch #2 {all -> 0x00a5, blocks: (B:50:0x00f6, B:52:0x0100, B:32:0x009b, B:34:0x009f, B:43:0x00b7, B:37:0x00a8, B:42:0x00b2, B:40:0x00ae, B:31:0x0097), top: B:79:0x00f6 }] */
    /* JADX WARN: Code duplicated, block: B:42:0x00b2 A[Catch: all -> 0x00a5, TryCatch #2 {all -> 0x00a5, blocks: (B:50:0x00f6, B:52:0x0100, B:32:0x009b, B:34:0x009f, B:43:0x00b7, B:37:0x00a8, B:42:0x00b2, B:40:0x00ae, B:31:0x0097), top: B:79:0x00f6 }] */
    /* JADX WARN: Code duplicated, block: B:49:0x00eb  */
    /* JADX WARN: Code duplicated, block: B:52:0x0100 A[Catch: all -> 0x00a5, TRY_LEAVE, TryCatch #2 {all -> 0x00a5, blocks: (B:50:0x00f6, B:52:0x0100, B:32:0x009b, B:34:0x009f, B:43:0x00b7, B:37:0x00a8, B:42:0x00b2, B:40:0x00ae, B:31:0x0097), top: B:79:0x00f6 }] */
    /* JADX WARN: Code duplicated, block: B:54:0x010c  */
    /* JADX WARN: Code duplicated, block: B:58:0x0122  */
    /* JADX WARN: Code duplicated, block: B:61:0x0129 A[Catch: all -> 0x0132, TRY_LEAVE, TryCatch #0 {all -> 0x0132, blocks: (B:59:0x0123, B:60:0x0128, B:61:0x0129, B:24:0x0079), top: B:76:0x0079 }] */
    /* JADX WARN: Code duplicated, block: B:67:0x0144  */
    /* JADX WARN: Code duplicated, block: B:71:0x015a A[PHI: r1 r4
  0x015a: PHI (r1v14 ak.na) = (r1v4 ak.na), (r1v15 ak.na) binds: [B:66:0x0142, B:70:0x0155] A[DONT_GENERATE, DONT_INLINE]
  0x015a: PHI (r4v7 ak.mb) = (r4v2 ak.mb), (r4v8 ak.mb) binds: [B:66:0x0142, B:70:0x0155] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:49:0x00eb -> B:20:0x006b). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public final java.lang.Object a(int r24, int r25, int r26, int r27, java.lang.String r28, ak.zd r29, kotlin.coroutines.jvm.internal.ContinuationImpl r30) {
        /*
            Method dump skipped, instruction units count: 367
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: ak.mb.a(int, int, int, int, java.lang.String, ak.zd, kotlin.coroutines.jvm.internal.ContinuationImpl):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x00a9, code lost:
    
        if (r13.b(r6, r2) == r3) goto L26;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object c(zd zdVar, String str, Point point, int i, int i2, ContinuationImpl continuationImpl) {
        e9 e9Var;
        int i3;
        int i4;
        zd zdVar2;
        String str2;
        Point point2 = point;
        if (continuationImpl instanceof e9) {
            e9Var = (e9) continuationImpl;
            int i5 = e9Var.w;
            if ((i5 & Integer.MIN_VALUE) != 0) {
                e9Var.w = i5 - Integer.MIN_VALUE;
            } else {
                e9Var = new e9(this, continuationImpl);
            }
        } else {
            e9Var = new e9(this, continuationImpl);
        }
        Object obj = e9Var.u;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i10 = e9Var.w;
        if (i10 != 0) {
            if (i10 == 1) {
                int i11 = e9Var.t;
                int i12 = e9Var.s;
                point2 = e9Var.r;
                String str3 = e9Var.q;
                zd zdVar3 = e9Var.p;
                mb mbVar = e9Var.o;
                ResultKt.throwOnFailure(obj);
                i4 = i11;
                i3 = i12;
                zdVar2 = zdVar3;
                this = mbVar;
                str2 = str3;
            } else {
                if (i10 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            return Unit.INSTANCE;
        }
        ResultKt.throwOnFailure(obj);
        m1 m1Var = this.b;
        View viewA = zdVar.a();
        int i13 = point2.x;
        int i14 = point2.y;
        e9Var.o = this;
        e9Var.p = zdVar;
        e9Var.q = str;
        e9Var.r = point2;
        i3 = i;
        e9Var.s = i3;
        i4 = i2;
        e9Var.t = i4;
        e9Var.w = 1;
        m1Var.getClass();
        viewA.scrollTo(i13, i14);
        Object objA = cm.a(viewA, e9Var);
        if (objA != IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            objA = Unit.INSTANCE;
        }
        if (objA != coroutine_suspended) {
            zdVar2 = zdVar;
            str2 = str;
        }
        return coroutine_suspended;
        Point point3 = point2;
        Rect rect = new Rect();
        zdVar2.a().getGlobalVisibleRect(rect);
        k7.e eVar = new k7.e(str2, point3, rect, i3, i4, zdVar2);
        sf sfVar = this.a;
        e9Var.o = null;
        e9Var.p = null;
        e9Var.q = null;
        e9Var.r = null;
        e9Var.w = 2;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object d(ContinuationImpl continuationImpl) {
        r9 r9Var;
        Object objG;
        View view;
        if (continuationImpl instanceof r9) {
            r9Var = (r9) continuationImpl;
            int i = r9Var.r;
            if ((i & Integer.MIN_VALUE) != 0) {
                r9Var.r = i - Integer.MIN_VALUE;
            } else {
                r9Var = new r9(this, continuationImpl);
            }
        } else {
            r9Var = new r9(this, continuationImpl);
        }
        Object obj = r9Var.p;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = r9Var.r;
        if (i2 == 0) {
            ResultKt.throwOnFailure(obj);
            al alVar = this.d;
            al.a aVar = this.f;
            r9Var.o = this;
            r9Var.r = 1;
            alVar.getClass();
            View view2 = aVar != null ? aVar.a.get() : null;
            View view3 = aVar != null ? aVar.b.get() : null;
            if (view2 == null || view3 == null || (objG = kotlinx.coroutines.i.g(alVar.a, new zm(view3, aVar, alVar, view2, null), r9Var)) != IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                objG = Unit.INSTANCE;
            }
            if (objG == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            this = r9Var.o;
            ResultKt.throwOnFailure(obj);
        }
        this.f = null;
        m1 m1Var = this.b;
        m1.a aVar2 = this.g;
        m1Var.getClass();
        if ((aVar2 != null ? aVar2.b : null) != null && (view = aVar2.a.get()) != null) {
            Point point = aVar2.b;
            view.scrollTo(point.x, point.y);
        }
        this.g = null;
        return Unit.INSTANCE;
    }
}
