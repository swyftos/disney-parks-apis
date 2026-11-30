package h3;

import android.os.Trace;
import androidx.collection.q0;
import androidx.collection.r;
import androidx.compose.ui.graphics.e1;
import b2.h;
import h2.MutableRect;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import x3.n;
import x3.o;
import z2.f1;
import z2.h1;
import z2.j0;
import z2.q1;
import z2.w0;

/* JADX INFO: loaded from: dlr-dex\classes.dex */
@Metadata(d1 = {"\u0000l\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\t\n\u0002\b\u0007\b\u0001\u0018\u00002\u00020\u0001B\u0017\u0012\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0003H\u0002¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\u000b\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0003H\u0002¢\u0006\u0004\b\u000b\u0010\nJ\u001f\u0010\u000e\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u00032\u0006\u0010\r\u001a\u00020\fH\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ?\u0010\u0015\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u00032\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0012\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u00102\u0006\u0010\u0014\u001a\u00020\u0010H\u0002¢\u0006\u0004\b\u0015\u0010\u0016J\u001b\u0010\u001a\u001a\u00020\b*\u00020\u00172\u0006\u0010\u0019\u001a\u00020\u0018H\u0002¢\u0006\u0004\b\u001a\u0010\u001bJ\u001b\u0010\u001e\u001a\u00020\u001c*\u00020\u00172\u0006\u0010\u001d\u001a\u00020\u001cH\u0002¢\u0006\u0004\b\u001e\u0010\u001fJ\u0013\u0010 \u001a\u00020\u001c*\u00020\u0003H\u0002¢\u0006\u0004\b \u0010!J\r\u0010\"\u001a\u00020\b¢\u0006\u0004\b\"\u0010#J5\u0010*\u001a\u00020\b2\u0006\u0010$\u001a\u00020\u001c2\u0006\u0010%\u001a\u00020\u001c2\u0006\u0010'\u001a\u00020&2\u0006\u0010(\u001a\u00020\u00102\u0006\u0010)\u001a\u00020\u0010¢\u0006\u0004\b*\u0010+J\r\u0010,\u001a\u00020\b¢\u0006\u0004\b,\u0010#J\u0015\u0010.\u001a\u00020\b2\u0006\u0010-\u001a\u00020\f¢\u0006\u0004\b.\u0010/J\u0015\u00100\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0003¢\u0006\u0004\b0\u0010\nJ%\u0010\u0013\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u00032\u0006\u00101\u001a\u00020\f2\u0006\u00102\u001a\u00020\f¢\u0006\u0004\b\u0013\u00103J\u0015\u0010\u0011\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0003¢\u0006\u0004\b\u0011\u0010\nJ\u001d\u00104\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u00032\u0006\u0010\r\u001a\u00020\f¢\u0006\u0004\b4\u0010\u000fJ\u0015\u00105\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0003¢\u0006\u0004\b5\u0010\nR\u001a\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b6\u00107R\u0017\u0010<\u001a\u0002088\u0006¢\u0006\f\n\u0004\b\u0014\u00109\u001a\u0004\b:\u0010;R\u0014\u0010?\u001a\u00020=8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001e\u0010>R \u0010C\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\b0A0@8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001a\u0010BR\u0016\u0010E\u001a\u00020\f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b,\u0010DR\u0016\u0010F\u001a\u00020\f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b:\u0010DR\u0016\u0010G\u001a\u00020\f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0015\u0010DR\u0018\u0010I\u001a\u0004\u0018\u00010\u00018\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000e\u0010HR\u0016\u0010L\u001a\u00020J8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000b\u0010KR\u001a\u0010N\u001a\b\u0012\u0004\u0012\u00020\b0A8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\"\u0010MR\u0014\u0010P\u001a\u00020\u00188\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b0\u0010O¨\u0006Q"}, d2 = {"Lh3/b;", "", "Landroidx/collection/r;", "Lz2/j0;", "layoutNodes", "<init>", "(Landroidx/collection/r;)V", "layoutNode", "", "o", "(Lz2/j0;)V", "i", "", "firstPlacement", "h", "(Lz2/j0;Z)V", "", "l", "t", "r", "b", "g", "(Lz2/j0;ZIIII)V", "Lz2/f1;", "Lh2/c;", "rect", "d", "(Lz2/f1;Lh2/c;)V", "Lx3/n;", "position", "c", "(Lz2/f1;J)J", "n", "(Lz2/j0;)J", "j", "()V", "screenOffset", "windowOffset", "Landroidx/compose/ui/graphics/e1;", "viewToWindowMatrix", "windowWidth", "windowHeight", "s", "(JJ[FII)V", "e", "ensureSomethingScheduled", "q", "(Z)V", "k", "focusable", "gesturable", "(Lz2/j0;ZZ)V", "m", "p", "a", "Landroidx/collection/r;", "Lh3/a;", "Lh3/a;", "f", "()Lh3/a;", "rects", "Lh3/e;", "Lh3/e;", "throttledCallbacks", "Landroidx/collection/q0;", "Lkotlin/Function0;", "Landroidx/collection/q0;", "callbacks", "Z", "isDirty", "isScreenOrWindowDirty", "isFragmented", "Ljava/lang/Object;", "dispatchToken", "", "J", "scheduledDispatchDeadline", "Lkotlin/jvm/functions/Function0;", "dispatchLambda", "Lh2/c;", "cachedRect", "ui_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nRectManager.kt\nKotlin\n*S Kotlin\n*F\n+ 1 RectManager.kt\nandroidx/compose/ui/spatial/RectManager\n+ 2 ObjectList.kt\nandroidx/collection/ObjectListKt\n+ 3 RectManager.kt\nandroidx/compose/ui/spatial/RectManagerKt\n+ 4 ObjectList.kt\nandroidx/collection/ObjectList\n+ 5 RectList.kt\nandroidx/compose/ui/spatial/RectList\n+ 6 RectList.kt\nandroidx/compose/ui/spatial/RectListKt\n+ 7 ThrottledCallbacks.kt\nandroidx/compose/ui/spatial/ThrottledCallbacks\n+ 8 IntObjectMap.kt\nandroidx/collection/IntObjectMap\n+ 9 ScatterMap.kt\nandroidx/collection/ScatterMapKt\n+ 10 LayoutNode.kt\nandroidx/compose/ui/node/LayoutNode\n+ 11 MutableVector.kt\nandroidx/compose/runtime/collection/MutableVector\n+ 12 IntSize.kt\nandroidx/compose/ui/unit/IntSize\n+ 13 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n+ 14 IntSize.kt\nandroidx/compose/ui/unit/IntSizeKt\n+ 15 NodeKind.kt\nandroidx/compose/ui/node/Nodes\n+ 16 IntOffset.kt\nandroidx/compose/ui/unit/IntOffsetKt\n+ 17 Offset.kt\nandroidx/compose/ui/geometry/OffsetKt\n*L\n1#1,546:1\n1516#2:547\n543#3:548\n539#3:636\n543#3:637\n287#4,6:549\n779#5,7:555\n786#5,3:563\n790#5,3:567\n900#6:562\n861#6:566\n191#7:570\n192#7,8:587\n200#7:602\n397#8,3:571\n354#8,6:574\n364#8,3:581\n367#8,2:585\n370#8,6:595\n400#8:601\n1399#9:580\n1270#9:584\n207#10:603\n207#10:618\n424#11,8:604\n424#11,8:619\n54#12:612\n59#12:614\n85#13:613\n90#13:615\n80#13:617\n53#13,3:633\n53#13,3:640\n30#14:616\n118#15:627\n94#15:628\n118#15:629\n94#15:630\n159#16:631\n159#16:638\n30#17:632\n30#17:639\n*S KotlinDebug\n*F\n+ 1 RectManager.kt\nandroidx/compose/ui/spatial/RectManager\n*L\n50#1:547\n77#1:548\n403#1:636\n404#1:637\n94#1:549,6\n95#1:555,7\n95#1:563,3\n95#1:567,3\n95#1:562\n95#1:566\n98#1:570\n98#1:587,8\n98#1:602\n98#1:571,3\n98#1:574,6\n98#1:581,3\n98#1:585,2\n98#1:595,6\n98#1:601\n98#1:580\n98#1:584\n215#1:603\n315#1:618\n215#1:604,8\n315#1:619,8\n244#1:612\n245#1:614\n244#1:613\n245#1:615\n257#1:617\n393#1:633,3\n407#1:640,3\n257#1:616\n350#1:627\n351#1:628\n375#1:629\n376#1:630\n393#1:631\n407#1:638\n393#1:632\n407#1:639\n*E\n"})
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private final r<j0> layoutNodes;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private boolean isDirty;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private boolean isScreenOrWindowDirty;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    private boolean isFragmented;

    /* JADX INFO: renamed from: h, reason: collision with root package name and from kotlin metadata */
    @Nullable
    private Object dispatchToken;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private final h3.a rects = new h3.a();

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private final e throttledCallbacks = new e();

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private final q0<Function0<Unit>> callbacks = new q0<>(0, 1, null);

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    private long scheduledDispatchDeadline = -1;

    /* JADX INFO: renamed from: j, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private final Function0<Unit> dispatchLambda = new C0170b();

    /* JADX INFO: renamed from: k, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private final MutableRect cachedRect = new MutableRect(0.0f, 0.0f, 0.0f, 0.0f);

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"", "topLeft", "bottomRight", "", "b", "(JJ)V"}, k = 3, mv = {2, 0, 0})
    static final class a extends Lambda implements Function2<Long, Long, Unit> {

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        final /* synthetic */ e.a f12101p;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        final /* synthetic */ long f12102q;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(e.a aVar, long j6) {
            super(2);
            this.f12101p = aVar;
            this.f12102q = j6;
        }

        public final void b(long j6, long j7) {
            b.this.throttledCallbacks.f(this.f12101p, j6, j7, this.f12102q);
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            b(((Number) obj).longValue(), ((Number) obj2).longValue());
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: h3.b$b, reason: collision with other inner class name */
    @Metadata(d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "", "invoke"}, k = 3, mv = {2, 0, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nRectManager.kt\nKotlin\n*S Kotlin\n*F\n+ 1 RectManager.kt\nandroidx/compose/ui/spatial/RectManager$dispatchLambda$1\n+ 2 AndroidTrace.android.kt\nandroidx/compose/ui/util/AndroidTrace_androidKt\n*L\n1#1,546:1\n27#2,5:547\n*S KotlinDebug\n*F\n+ 1 RectManager.kt\nandroidx/compose/ui/spatial/RectManager$dispatchLambda$1\n*L\n58#1:547,5\n*E\n"})
    static final class C0170b extends Lambda implements Function0<Unit> {
        C0170b() {
            super(0);
        }

        public /* bridge */ /* synthetic */ Object invoke() {
            m63invoke();
            return Unit.INSTANCE;
        }

        /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
        public final void m63invoke() {
            b.this.dispatchToken = null;
            b bVar = b.this;
            Trace.beginSection("OnPositionedDispatch");
            try {
                bVar.e();
                Unit unit = Unit.INSTANCE;
            } finally {
                Trace.endSection();
            }
        }
    }

    public b(@NotNull r<j0> rVar) {
        this.layoutNodes = rVar;
    }

    private final long c(f1 f1Var, long j6) {
        q1 layer = f1Var.getLayer();
        if (layer == null) {
            return j6;
        }
        float[] fArrMo26getUnderlyingMatrixsQKQjiQ = layer.mo26getUnderlyingMatrixsQKQjiQ();
        int iC = c.c(fArrMo26getUnderlyingMatrixsQKQjiQ);
        if (iC == 3) {
            return j6;
        }
        if ((iC & 2) == 0) {
            return n.INSTANCE.a();
        }
        float fI = n.i(j6);
        return o.d(e1.g(fArrMo26getUnderlyingMatrixsQKQjiQ, h2.e.e((((long) Float.floatToRawIntBits(n.j(j6))) & 4294967295L) | (Float.floatToRawIntBits(fI) << 32))));
    }

    private final void d(f1 f1Var, MutableRect mutableRect) {
        while (f1Var != null) {
            q1 layer = f1Var.getLayer();
            if (layer != null) {
                float[] fArrMo26getUnderlyingMatrixsQKQjiQ = layer.mo26getUnderlyingMatrixsQKQjiQ();
                if (!androidx.compose.ui.graphics.f1.a(fArrMo26getUnderlyingMatrixsQKQjiQ)) {
                    e1.h(fArrMo26getUnderlyingMatrixsQKQjiQ, mutableRect);
                }
            }
            long position = f1Var.getPosition();
            mutableRect.m(h2.e.e((((long) Float.floatToRawIntBits(n.i(position))) << 32) | (((long) Float.floatToRawIntBits(n.j(position))) & 4294967295L)));
            f1Var = f1Var.getWrappedBy();
        }
    }

    private final void g(j0 layoutNode, boolean firstPlacement, int l6, int t5, int r6, int b6) {
        int i6;
        int i7;
        int i8;
        int i9;
        int semanticsId = layoutNode.getSemanticsId();
        if (!firstPlacement) {
            i6 = l6;
            i7 = t5;
            i8 = r6;
            i9 = b6;
            if (!this.rects.f(semanticsId, i6, i7, i8, i9)) {
            }
            j();
        }
        i6 = l6;
        i7 = t5;
        i8 = r6;
        i9 = b6;
        j0 j0VarA0 = layoutNode.A0();
        this.rects.d(semanticsId, i6, i7, i8, i9, j0VarA0 != null ? j0VarA0.getSemanticsId() : -1, layoutNode.getNodes().q(h1.a(1024)), layoutNode.getNodes().q(h1.a(16)));
        j();
    }

    private final void h(j0 layoutNode, boolean firstPlacement) {
        f1 f1VarW0 = layoutNode.w0();
        w0 w0VarL0 = layoutNode.l0();
        int iP0 = w0VarL0.P0();
        int iM0 = w0VarL0.M0();
        MutableRect mutableRect = this.cachedRect;
        mutableRect.g(0.0f, 0.0f, iP0, iM0);
        d(f1VarW0, mutableRect);
        int left = (int) mutableRect.getLeft();
        int top = (int) mutableRect.getTop();
        int right = (int) mutableRect.getRight();
        int bottom = (int) mutableRect.getBottom();
        int semanticsId = layoutNode.getSemanticsId();
        if (firstPlacement || !this.rects.i(semanticsId, left, top, right, bottom)) {
            j0 j0VarA0 = layoutNode.A0();
            this.rects.d(semanticsId, left, top, right, bottom, j0VarA0 != null ? j0VarA0.getSemanticsId() : -1, layoutNode.getNodes().q(h1.a(1024)), layoutNode.getNodes().q(h1.a(16)));
        }
        j();
    }

    private final void i(j0 layoutNode) {
        p1.c<j0> cVarI0 = layoutNode.I0();
        j0[] j0VarArr = cVarI0.content;
        int size = cVarI0.getSize();
        for (int i6 = 0; i6 < size; i6++) {
            j0 j0Var = j0VarArr[i6];
            h(j0Var, false);
            i(j0Var);
        }
    }

    private final long n(j0 j0Var) {
        f1 f1VarW0 = j0Var.w0();
        long jB = n.INSTANCE.b();
        for (f1 f1VarX = j0Var.X(); f1VarX != null && f1VarX != f1VarW0; f1VarX = f1VarX.getWrappedBy()) {
            long jC = c(f1VarX, jB);
            n.Companion companion = n.INSTANCE;
            if (n.h(jC, companion.a())) {
                return companion.a();
            }
            jB = n.m(jC, f1VarX.getPosition());
        }
        return jB;
    }

    private final void o(j0 layoutNode) {
        long outerToInnerOffset;
        f1 f1VarW0 = layoutNode.w0();
        n.Companion companion = n.INSTANCE;
        long jC = c(f1VarW0, companion.b());
        if (!c.d(jC)) {
            layoutNode.V1(companion.a());
            return;
        }
        long jM = n.m(jC, f1VarW0.getPosition());
        j0 j0VarA0 = layoutNode.A0();
        if (j0VarA0 != null) {
            if (!c.d(j0VarA0.getOffsetFromRoot())) {
                o(j0VarA0);
            }
            long offsetFromRoot = j0VarA0.getOffsetFromRoot();
            if (c.d(offsetFromRoot)) {
                if (j0VarA0.getOuterToInnerOffsetDirty()) {
                    outerToInnerOffset = n(j0VarA0);
                    j0VarA0.Y1(outerToInnerOffset);
                    j0VarA0.Z1(false);
                } else {
                    outerToInnerOffset = j0VarA0.getOuterToInnerOffset();
                }
                jM = !c.d(outerToInnerOffset) ? companion.a() : n.m(n.m(offsetFromRoot, outerToInnerOffset), jM);
            } else {
                jM = companion.a();
            }
        }
        layoutNode.V1(jM);
    }

    public final void e() {
        long[] jArr;
        long jB = b2.c.b();
        boolean z5 = this.isDirty;
        int i6 = 0;
        boolean z6 = z5 || this.isScreenOrWindowDirty;
        if (z5) {
            this.isDirty = false;
            q0<Function0<Unit>> q0Var = this.callbacks;
            Object[] objArr = q0Var.content;
            int i7 = q0Var._size;
            for (int i8 = 0; i8 < i7; i8++) {
                ((Function0) objArr[i8]).invoke();
            }
            h3.a aVar = this.rects;
            long[] jArr2 = aVar.items;
            int i9 = aVar.itemsSize;
            for (int i10 = 0; i10 < jArr2.length - 2 && i10 < i9; i10 += 3) {
                long j6 = jArr2[i10 + 2];
                if ((((int) (j6 >> 61)) & 1) != 0) {
                    this.throttledCallbacks.e(67108863 & ((int) j6), jArr2[i10], jArr2[i10 + 1], jB);
                }
            }
            androidx.collection.j0<e.a> j0VarH = this.throttledCallbacks.h();
            Object[] objArr2 = j0VarH.values;
            long[] jArr3 = j0VarH.metadata;
            int length = jArr3.length - 2;
            if (length >= 0) {
                int i11 = 0;
                while (true) {
                    long j7 = jArr3[i11];
                    if ((((~j7) << 7) & j7 & (-9187201950435737472L)) != -9187201950435737472L) {
                        int i12 = 8;
                        int i13 = 8 - ((~(i11 - length)) >>> 31);
                        int i14 = i6;
                        while (i14 < i13) {
                            if ((255 & j7) < 128) {
                                e.a aVar2 = (e.a) objArr2[(i11 << 3) + i14];
                                e.a aVarG = aVar2;
                                while (aVarG != null) {
                                    if (aVar2.getLastInvokeMillis() == Long.MIN_VALUE) {
                                        this.rects.m(aVar2.getId(), new a(aVar2, jB));
                                    }
                                    aVarG = aVarG.getNext();
                                    i12 = i12;
                                    jArr3 = jArr3;
                                }
                            }
                            int i15 = i12;
                            j7 >>= i15;
                            i14++;
                            i12 = i15;
                            jArr3 = jArr3;
                        }
                        jArr = jArr3;
                        if (i13 != i12) {
                            break;
                        }
                    } else {
                        jArr = jArr3;
                    }
                    if (i11 == length) {
                        break;
                    }
                    i11++;
                    jArr3 = jArr;
                    i6 = 0;
                }
            }
            this.rects.a();
        }
        if (this.isScreenOrWindowDirty) {
            this.isScreenOrWindowDirty = false;
            this.throttledCallbacks.d(jB);
        }
        if (z6) {
            this.throttledCallbacks.c(jB);
        }
        if (this.isFragmented) {
            this.isFragmented = false;
            this.rects.b();
        }
        this.throttledCallbacks.j(jB);
    }

    @NotNull
    /* JADX INFO: renamed from: f, reason: from getter */
    public final h3.a getRects() {
        return this.rects;
    }

    public final void j() {
        this.isDirty = true;
    }

    public final void k(@NotNull j0 layoutNode) {
        this.isDirty = true;
        this.rects.e(layoutNode.getSemanticsId());
        q(true);
    }

    public final void l(@NotNull j0 layoutNode) {
        if (h.isRectTrackingEnabled) {
            long jN = n(layoutNode);
            if (!c.d(jN)) {
                i(layoutNode);
                return;
            }
            layoutNode.Y1(jN);
            layoutNode.Z1(false);
            p1.c<j0> cVarI0 = layoutNode.I0();
            j0[] j0VarArr = cVarI0.content;
            int size = cVarI0.getSize();
            for (int i6 = 0; i6 < size; i6++) {
                m(j0VarArr[i6], false);
            }
            k(layoutNode);
        }
    }

    public final void m(@NotNull j0 layoutNode, boolean firstPlacement) {
        if (h.isRectTrackingEnabled) {
            w0 w0VarL0 = layoutNode.l0();
            int iP0 = w0VarL0.P0();
            int iM0 = w0VarL0.M0();
            long offsetFromRoot = layoutNode.getOffsetFromRoot();
            long lastSize = layoutNode.getLastSize();
            int i6 = (int) (lastSize >> 32);
            int i7 = (int) (lastSize & 4294967295L);
            o(layoutNode);
            long offsetFromRoot2 = layoutNode.getOffsetFromRoot();
            if (!c.d(offsetFromRoot2)) {
                h(layoutNode, firstPlacement);
                return;
            }
            layoutNode.S1(x3.r.c((((long) iP0) << 32) | (4294967295L & ((long) iM0))));
            int i8 = n.i(offsetFromRoot2);
            int iJ = n.j(offsetFromRoot2);
            int i9 = i8 + iP0;
            int i10 = iJ + iM0;
            if (!firstPlacement && n.h(offsetFromRoot2, offsetFromRoot) && i6 == iP0 && i7 == iM0) {
                return;
            }
            g(layoutNode, firstPlacement, i8, iJ, i9, i10);
        }
    }

    public final void p(@NotNull j0 layoutNode) {
        this.rects.g(layoutNode.getSemanticsId());
        j();
        this.isFragmented = true;
    }

    public final void q(boolean ensureSomethingScheduled) {
        boolean z5 = (ensureSomethingScheduled && this.dispatchToken == null) ? false : true;
        long jG = this.throttledCallbacks.getMinDebounceDeadline();
        if (jG >= 0 || !z5) {
            if (this.scheduledDispatchDeadline == jG && z5) {
                return;
            }
            Object obj = this.dispatchToken;
            if (obj != null) {
                b2.c.e(obj);
            }
            long jB = b2.c.b();
            long jMax = Math.max(jG, ((long) 16) + jB);
            this.scheduledDispatchDeadline = jMax;
            this.dispatchToken = b2.c.c(jMax - jB, this.dispatchLambda);
        }
    }

    public final void r(@NotNull j0 layoutNode, boolean focusable, boolean gesturable) {
        if (layoutNode.t()) {
            this.rects.j(layoutNode.getSemanticsId(), focusable, gesturable);
        }
    }

    public final void s(long screenOffset, long windowOffset, @NotNull float[] viewToWindowMatrix, int windowWidth, int windowHeight) {
        int iC = c.c(viewToWindowMatrix);
        e eVar = this.throttledCallbacks;
        if ((iC & 2) != 0) {
            viewToWindowMatrix = null;
        }
        this.isScreenOrWindowDirty = eVar.k(screenOffset, windowOffset, viewToWindowMatrix, windowWidth, windowHeight) || this.isScreenOrWindowDirty;
    }
}
