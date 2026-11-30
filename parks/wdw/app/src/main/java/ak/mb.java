package ak;

import android.graphics.Point;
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
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object c(ak.zd r14, java.lang.String r15, android.graphics.Point r16, int r17, int r18, kotlin.coroutines.jvm.internal.ContinuationImpl r19) {
        /*
            r13 = this;
            r0 = r16
            r1 = r19
            boolean r2 = r1 instanceof ak.e9
            if (r2 == 0) goto L17
            r2 = r1
            ak.e9 r2 = (ak.e9) r2
            int r3 = r2.w
            r4 = -2147483648(0xffffffff80000000, float:-0.0)
            r5 = r3 & r4
            if (r5 == 0) goto L17
            int r3 = r3 - r4
            r2.w = r3
            goto L1c
        L17:
            ak.e9 r2 = new ak.e9
            r2.<init>(r13, r1)
        L1c:
            java.lang.Object r1 = r2.u
            java.lang.Object r3 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r4 = r2.w
            r5 = 2
            r6 = 1
            if (r4 == 0) goto L4f
            if (r4 == r6) goto L39
            if (r4 != r5) goto L31
            kotlin.ResultKt.throwOnFailure(r1)
            goto Lac
        L31:
            java.lang.IllegalStateException r13 = new java.lang.IllegalStateException
            java.lang.String r14 = "call to 'resume' before 'invoke' with coroutine"
            r13.<init>(r14)
            throw r13
        L39:
            int r13 = r2.t
            int r14 = r2.s
            android.graphics.Point r0 = r2.r
            java.lang.String r4 = r2.q
            ak.zd r6 = r2.p
            ak.mb r7 = r2.o
            kotlin.ResultKt.throwOnFailure(r1)
            r11 = r13
            r10 = r14
            r12 = r6
            r13 = r7
            r7 = r4
        L4d:
            r8 = r0
            goto L87
        L4f:
            kotlin.ResultKt.throwOnFailure(r1)
            ak.m1 r1 = r13.b
            android.view.View r4 = r14.a()
            int r7 = r0.x
            int r8 = r0.y
            r2.o = r13
            r2.p = r14
            r2.q = r15
            r2.r = r0
            r10 = r17
            r2.s = r10
            r11 = r18
            r2.t = r11
            r2.w = r6
            r1.getClass()
            r4.scrollTo(r7, r8)
            java.lang.Object r1 = ak.cm.a(r4, r2)
            java.lang.Object r4 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            if (r1 != r4) goto L7f
            goto L81
        L7f:
            kotlin.Unit r1 = kotlin.Unit.INSTANCE
        L81:
            if (r1 != r3) goto L84
            goto Lab
        L84:
            r12 = r14
            r7 = r15
            goto L4d
        L87:
            android.graphics.Rect r9 = new android.graphics.Rect
            r9.<init>()
            android.view.View r14 = r12.a()
            r14.getGlobalVisibleRect(r9)
            ak.k7$e r6 = new ak.k7$e
            r6.<init>(r7, r8, r9, r10, r11, r12)
            ak.sf r13 = r13.a
            r14 = 0
            r2.o = r14
            r2.p = r14
            r2.q = r14
            r2.r = r14
            r2.w = r5
            java.lang.Object r13 = r13.b(r6, r2)
            if (r13 != r3) goto Lac
        Lab:
            return r3
        Lac:
            kotlin.Unit r13 = kotlin.Unit.INSTANCE
            return r13
        */
        throw new UnsupportedOperationException("Method not decompiled: ak.mb.c(ak.zd, java.lang.String, android.graphics.Point, int, int, kotlin.coroutines.jvm.internal.ContinuationImpl):java.lang.Object");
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
