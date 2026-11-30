package androidx.compose.ui.platform;

import android.os.Build;
import androidx.core.app.NotificationCompat;
import h2.MutableRect;
import kotlin.KotlinNothingValueException;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes.dex */
@Metadata(d1 = {"\u0000¸\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0018\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u0007\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0001\u0018\u00002\u00020\u00012\u00020\u0002Bi\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007\u00128\u0010\u0010\u001a4\u0012\u0013\u0012\u00110\n¢\u0006\f\b\u000b\u0012\b\b\f\u0012\u0004\b\b(\r\u0012\u0015\u0012\u0013\u0018\u00010\u0003¢\u0006\f\b\u000b\u0012\b\b\f\u0012\u0004\b\b(\u000e\u0012\u0004\u0012\u00020\u000f0\t\u0012\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u000f0\u0011¢\u0006\u0004\b\u0013\u0010\u0014J\u000f\u0010\u0015\u001a\u00020\u000fH\u0002¢\u0006\u0004\b\u0015\u0010\u0016J\u000f\u0010\u0017\u001a\u00020\u000fH\u0002¢\u0006\u0004\b\u0017\u0010\u0016J\u000f\u0010\u0019\u001a\u00020\u0018H\u0002¢\u0006\u0004\b\u0019\u0010\u001aJ\u0011\u0010\u001b\u001a\u0004\u0018\u00010\u0018H\u0002¢\u0006\u0004\b\u001b\u0010\u001aJ\u000f\u0010\u001c\u001a\u00020\u000fH\u0002¢\u0006\u0004\b\u001c\u0010\u0016J\u0017\u0010\u001f\u001a\u00020\u000f2\u0006\u0010\u001e\u001a\u00020\u001dH\u0016¢\u0006\u0004\b\u001f\u0010 J\u0017\u0010$\u001a\u00020#2\u0006\u0010\"\u001a\u00020!H\u0016¢\u0006\u0004\b$\u0010%J\u0017\u0010'\u001a\u00020\u000f2\u0006\u0010\"\u001a\u00020&H\u0016¢\u0006\u0004\b'\u0010(J\u0017\u0010+\u001a\u00020\u000f2\u0006\u0010*\u001a\u00020)H\u0016¢\u0006\u0004\b+\u0010(J!\u0010,\u001a\u00020\u000f2\u0006\u0010\r\u001a\u00020\n2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0003H\u0016¢\u0006\u0004\b,\u0010-J\u000f\u0010.\u001a\u00020\u000fH\u0016¢\u0006\u0004\b.\u0010\u0016J\u000f\u0010/\u001a\u00020\u000fH\u0016¢\u0006\u0004\b/\u0010\u0016J\u000f\u00100\u001a\u00020\u000fH\u0016¢\u0006\u0004\b0\u0010\u0016J\u001f\u00103\u001a\u00020!2\u0006\u00101\u001a\u00020!2\u0006\u00102\u001a\u00020#H\u0016¢\u0006\u0004\b3\u00104J\u001f\u00107\u001a\u00020\u000f2\u0006\u00106\u001a\u0002052\u0006\u00102\u001a\u00020#H\u0016¢\u0006\u0004\b7\u00108JW\u00109\u001a\u00020\u000f28\u0010\u0010\u001a4\u0012\u0013\u0012\u00110\n¢\u0006\f\b\u000b\u0012\b\b\f\u0012\u0004\b\b(\r\u0012\u0015\u0012\u0013\u0018\u00010\u0003¢\u0006\f\b\u000b\u0012\b\b\f\u0012\u0004\b\b(\u000e\u0012\u0004\u0012\u00020\u000f0\t2\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u000f0\u0011H\u0016¢\u0006\u0004\b9\u0010:J\u0017\u0010<\u001a\u00020\u000f2\u0006\u0010;\u001a\u00020\u0018H\u0016¢\u0006\u0004\b<\u0010=J\u0017\u0010>\u001a\u00020\u000f2\u0006\u0010;\u001a\u00020\u0018H\u0016¢\u0006\u0004\b>\u0010=R\u0016\u0010\u0004\u001a\u00020\u00038\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b<\u0010?R\u0016\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b,\u0010@R\u0014\u0010\b\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b9\u0010ARJ\u0010\u0010\u001a6\u0012\u0013\u0012\u00110\n¢\u0006\f\b\u000b\u0012\b\b\f\u0012\u0004\b\b(\r\u0012\u0015\u0012\u0013\u0018\u00010\u0003¢\u0006\f\b\u000b\u0012\b\b\f\u0012\u0004\b\b(\u000e\u0012\u0004\u0012\u00020\u000f\u0018\u00010\t8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b7\u0010BR\u001e\u0010\u0012\u001a\n\u0012\u0004\u0012\u00020\u000f\u0018\u00010\u00118\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b3\u0010CR\u0016\u0010*\u001a\u00020)8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b+\u0010DR\u0016\u0010F\u001a\u00020#8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b$\u0010ER\u0014\u0010H\u001a\u00020\u00188\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001f\u0010GR\u0018\u0010I\u001a\u0004\u0018\u00010\u00188\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b>\u0010GR$\u0010M\u001a\u00020#2\u0006\u0010J\u001a\u00020#8\u0002@BX\u0082\u000e¢\u0006\f\n\u0004\b'\u0010E\"\u0004\bK\u0010LR\u0016\u0010P\u001a\u00020N8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b.\u0010OR\u0016\u0010T\u001a\u00020Q8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bR\u0010SR\u0014\u0010\u001e\u001a\u00020U8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bV\u0010WR\u0016\u0010Z\u001a\u00020X8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001b\u0010YR\u0016\u0010\\\u001a\u00020[8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0019\u0010DR\u0018\u0010_\u001a\u0004\u0018\u00010]8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bK\u0010^R\u0016\u0010a\u001a\u00020#8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b`\u0010ER\u0016\u0010c\u001a\u00020#8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bb\u0010ER\u0016\u0010d\u001a\u00020#8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0015\u0010ER\"\u0010i\u001a\u00020e8\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\b\u001c\u0010f\u001a\u0004\bV\u0010g\"\u0004\b`\u0010hR\"\u0010j\u001a\u00020#8\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\b\u0017\u0010E\u001a\u0004\bj\u0010k\"\u0004\bb\u0010LR\u0016\u0010m\u001a\u00020#8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bl\u0010ER%\u0010s\u001a\u0013\u0012\u0004\u0012\u00020o\u0012\u0004\u0012\u00020\u000f0n¢\u0006\u0002\bp8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bq\u0010rR\u0014\u0010u\u001a\u00020\u00188VX\u0096\u0004¢\u0006\u0006\u001a\u0004\bt\u0010\u001a¨\u0006v"}, d2 = {"Landroidx/compose/ui/platform/q1;", "Lz2/q1;", "", "Lk2/c;", "graphicsLayer", "Landroidx/compose/ui/graphics/v0;", "context", "Landroidx/compose/ui/platform/AndroidComposeView;", "ownerView", "Lkotlin/Function2;", "Landroidx/compose/ui/graphics/c0;", "Lkotlin/ParameterName;", "name", "canvas", "parentLayer", "", "drawBlock", "Lkotlin/Function0;", "invalidateParentLayer", "<init>", "(Lk2/c;Landroidx/compose/ui/graphics/v0;Landroidx/compose/ui/platform/AndroidComposeView;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function0;)V", "s", "()V", "u", "Landroidx/compose/ui/graphics/e1;", "o", "()[F", "n", "t", "Landroidx/compose/ui/graphics/s1;", "scope", "h", "(Landroidx/compose/ui/graphics/s1;)V", "Lh2/e;", "position", "", "g", "(J)Z", "Lx3/n;", "j", "(J)V", "Lx3/r;", "size", "f", "b", "(Landroidx/compose/ui/graphics/c0;Lk2/c;)V", "k", "invalidate", "destroy", "point", "inverse", "e", "(JZ)J", "Lh2/c;", "rect", "d", "(Lh2/c;Z)V", "c", "(Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function0;)V", "matrix", "a", "([F)V", "i", "Lk2/c;", "Landroidx/compose/ui/graphics/v0;", "Landroidx/compose/ui/platform/AndroidComposeView;", "Lkotlin/jvm/functions/Function2;", "Lkotlin/jvm/functions/Function0;", "J", "Z", "isDestroyed", "[F", "matrixCache", "inverseMatrixCache", "value", "p", "(Z)V", "isDirty", "Lx3/d;", "Lx3/d;", "density", "Lx3/t;", "l", "Lx3/t;", "layoutDirection", "Lj2/a;", "m", "Lj2/a;", "", "I", "mutatedFields", "Landroidx/compose/ui/graphics/f2;", "transformOrigin", "Landroidx/compose/ui/graphics/g1;", "Landroidx/compose/ui/graphics/g1;", "outline", "q", "isMatrixDirty", "r", "isInverseMatrixDirty", "isIdentity", "", "F", "()F", "(F)V", "frameRate", "isFrameRateFromParent", "()Z", "v", "drawnWithEnabledZ", "Lkotlin/Function1;", "Lj2/f;", "Lkotlin/ExtensionFunctionType;", "w", "Lkotlin/jvm/functions/Function1;", "recordLambda", "getUnderlyingMatrix-sQKQjiQ", "underlyingMatrix", "ui_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nGraphicsLayerOwnerLayer.android.kt\nKotlin\n*S Kotlin\n*F\n+ 1 GraphicsLayerOwnerLayer.android.kt\nandroidx/compose/ui/platform/GraphicsLayerOwnerLayer\n+ 2 IntSize.kt\nandroidx/compose/ui/unit/IntSizeKt\n+ 3 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n+ 4 IntSize.kt\nandroidx/compose/ui/unit/IntSize\n+ 5 Offset.kt\nandroidx/compose/ui/geometry/OffsetKt\n+ 6 Offset.kt\nandroidx/compose/ui/geometry/Offset\n+ 7 InlineClassHelper.jvm.kt\nandroidx/compose/ui/util/InlineClassHelper_jvmKt\n+ 8 InlineClassHelper.kt\nandroidx/compose/ui/internal/InlineClassHelperKt\n+ 9 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 10 Matrix.kt\nandroidx/compose/ui/graphics/Matrix\n*L\n1#1,432:1\n30#2:433\n30#2:466\n80#3:434\n85#3:436\n90#3:438\n53#3,3:440\n60#3:444\n70#3:447\n85#3:450\n90#3:452\n53#3,3:454\n80#3:467\n60#3:475\n70#3:479\n54#4:435\n59#4:437\n54#4:449\n59#4:451\n30#5:439\n30#5:453\n278#5:472\n65#6:443\n69#6:446\n71#6:473\n65#6:474\n73#6:477\n69#6:478\n22#7:445\n22#7:448\n22#7:476\n78#8,5:457\n103#8,4:462\n1#9:468\n49#10:469\n52#10,2:470\n*S KotlinDebug\n*F\n+ 1 GraphicsLayerOwnerLayer.android.kt\nandroidx/compose/ui/platform/GraphicsLayerOwnerLayer\n*L\n62#1:433\n353#1:466\n62#1:434\n144#1:436\n145#1:438\n143#1:440,3\n217#1:444\n218#1:447\n265#1:450\n266#1:452\n264#1:454,3\n353#1:467\n406#1:475\n406#1:479\n144#1:435\n145#1:437\n265#1:449\n266#1:451\n143#1:439\n264#1:453\n407#1:472\n217#1:443\n218#1:446\n406#1:473\n406#1:474\n406#1:477\n406#1:478\n217#1:445\n218#1:448\n406#1:476\n330#1:457,5\n333#1:462,4\n386#1:469\n398#1:470,2\n*E\n"})
public final class q1 implements z2.q1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private k2.c graphicsLayer;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    @Nullable
    private final androidx.compose.ui.graphics.v0 context;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private final AndroidComposeView ownerView;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    @Nullable
    private Function2<? super androidx.compose.ui.graphics.c0, ? super k2.c, Unit> drawBlock;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    @Nullable
    private Function0<Unit> invalidateParentLayer;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private long size;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    private boolean isDestroyed;

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    @Nullable
    private float[] inverseMatrixCache;

    /* JADX INFO: renamed from: j, reason: collision with root package name and from kotlin metadata */
    private boolean isDirty;

    /* JADX INFO: renamed from: n, reason: collision with root package name and from kotlin metadata */
    private int mutatedFields;

    /* JADX INFO: renamed from: p, reason: collision with root package name and from kotlin metadata */
    @Nullable
    private androidx.compose.ui.graphics.g1 outline;

    /* JADX INFO: renamed from: q, reason: collision with root package name and from kotlin metadata */
    private boolean isMatrixDirty;

    /* JADX INFO: renamed from: r, reason: collision with root package name and from kotlin metadata */
    private boolean isInverseMatrixDirty;

    /* JADX INFO: renamed from: t, reason: collision with root package name and from kotlin metadata */
    private float frameRate;

    /* JADX INFO: renamed from: u, reason: collision with root package name and from kotlin metadata */
    private boolean isFrameRateFromParent;

    /* JADX INFO: renamed from: v, reason: collision with root package name and from kotlin metadata */
    private boolean drawnWithEnabledZ;

    /* JADX INFO: renamed from: h, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private final float[] matrixCache = androidx.compose.ui.graphics.e1.c(null, 1, null);

    /* JADX INFO: renamed from: k, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private x3.d density = x3.f.b(1.0f, 0.0f, 2, null);

    /* JADX INFO: renamed from: l, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private x3.t layoutDirection = x3.t.Ltr;

    /* JADX INFO: renamed from: m, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private final j2.a scope = new j2.a();

    /* JADX INFO: renamed from: o, reason: collision with root package name and from kotlin metadata */
    private long transformOrigin = androidx.compose.ui.graphics.f2.INSTANCE.a();

    /* JADX INFO: renamed from: s, reason: collision with root package name and from kotlin metadata */
    private boolean isIdentity = true;

    /* JADX INFO: renamed from: w, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private final Function1<j2.f, Unit> recordLambda = new a();

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lj2/f;", "", "a", "(Lj2/f;)V"}, k = 3, mv = {2, 0, 0})
    @SourceDebugExtension({"SMAP\nGraphicsLayerOwnerLayer.android.kt\nKotlin\n*S Kotlin\n*F\n+ 1 GraphicsLayerOwnerLayer.android.kt\nandroidx/compose/ui/platform/GraphicsLayerOwnerLayer$recordLambda$1\n+ 2 DrawScope.kt\nandroidx/compose/ui/graphics/drawscope/DrawScopeKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,432:1\n233#2:433\n1#3:434\n*S KotlinDebug\n*F\n+ 1 GraphicsLayerOwnerLayer.android.kt\nandroidx/compose/ui/platform/GraphicsLayerOwnerLayer$recordLambda$1\n*L\n275#1:433\n*E\n"})
    static final class a extends Lambda implements Function1<j2.f, Unit> {
        a() {
            super(1);
        }

        public final void a(j2.f fVar) {
            q1 q1Var = q1.this;
            androidx.compose.ui.graphics.c0 c0VarD = fVar.getDrawContext().d();
            Function2 function2 = q1Var.drawBlock;
            if (function2 != null) {
                function2.invoke(c0VarD, fVar.getDrawContext().getGraphicsLayer());
            }
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            a((j2.f) obj);
            return Unit.INSTANCE;
        }
    }

    public q1(@NotNull k2.c cVar, @Nullable androidx.compose.ui.graphics.v0 v0Var, @NotNull AndroidComposeView androidComposeView, @NotNull Function2<? super androidx.compose.ui.graphics.c0, ? super k2.c, Unit> function2, @NotNull Function0<Unit> function0) {
        this.graphicsLayer = cVar;
        this.context = v0Var;
        this.ownerView = androidComposeView;
        this.drawBlock = function2;
        this.invalidateParentLayer = function0;
        long j6 = Integer.MAX_VALUE;
        this.size = x3.r.c((j6 & 4294967295L) | (j6 << 32));
    }

    private final float[] n() {
        float[] fArrC = this.inverseMatrixCache;
        if (fArrC == null) {
            fArrC = androidx.compose.ui.graphics.e1.c(null, 1, null);
            this.inverseMatrixCache = fArrC;
        }
        if (!this.isInverseMatrixDirty) {
            if (Float.isNaN(fArrC[0])) {
                return null;
            }
            return fArrC;
        }
        this.isInverseMatrixDirty = false;
        float[] fArrO = o();
        if (this.isIdentity) {
            return fArrO;
        }
        if (a2.a(fArrO, fArrC)) {
            return fArrC;
        }
        fArrC[0] = Float.NaN;
        return null;
    }

    private final float[] o() {
        t();
        return this.matrixCache;
    }

    private final void p(boolean z5) {
        if (z5 != this.isDirty) {
            this.isDirty = z5;
            this.ownerView.O0(this, z5);
        }
    }

    private final void s() {
        w3.f6035a.a(this.ownerView);
    }

    private final void t() {
        if (this.isMatrixDirty) {
            k2.c cVar = this.graphicsLayer;
            long jB = (cVar.getPivotOffset() & 9223372034707292159L) == 9205357640488583168L ? h2.l.b(x3.s.d(this.size)) : cVar.getPivotOffset();
            androidx.compose.ui.graphics.e1.j(this.matrixCache, Float.intBitsToFloat((int) (jB >> 32)), Float.intBitsToFloat((int) (jB & 4294967295L)), cVar.y(), cVar.z(), 1.0f, cVar.q(), cVar.r(), cVar.s(), cVar.t(), cVar.u(), 1.0f);
            this.isMatrixDirty = false;
            this.isIdentity = androidx.compose.ui.graphics.f1.a(this.matrixCache);
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    private final void u() throws NoWhenBranchMatchedException {
        Function0<Unit> function0;
        androidx.compose.ui.graphics.g1 g1Var = this.outline;
        if (g1Var == null) {
            return;
        }
        k2.e.b(this.graphicsLayer, g1Var);
        if (!(g1Var instanceof androidx.compose.ui.graphics.g1.a) || Build.VERSION.SDK_INT >= 33 || (function0 = this.invalidateParentLayer) == null) {
            return;
        }
        function0.invoke();
    }

    @Override // z2.q1
    public void a(@NotNull float[] matrix) {
        androidx.compose.ui.graphics.e1.n(matrix, o());
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    @Override // z2.q1
    public void b(@NotNull androidx.compose.ui.graphics.c0 canvas, @Nullable k2.c parentLayer) throws NoWhenBranchMatchedException {
        k();
        this.drawnWithEnabledZ = this.graphicsLayer.v() > 0.0f;
        j2.d drawContext = this.scope.getDrawContext();
        drawContext.i(canvas);
        drawContext.g(parentLayer);
        k2.e.a(this.scope, this.graphicsLayer);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.KotlinNothingValueException */
    @Override // z2.q1
    public void c(@NotNull Function2<? super androidx.compose.ui.graphics.c0, ? super k2.c, Unit> drawBlock, @NotNull Function0<Unit> invalidateParentLayer) throws KotlinNothingValueException {
        androidx.compose.ui.graphics.v0 v0Var = this.context;
        if (v0Var == null) {
            w2.a.c("currently reuse is only supported when we manage the layer lifecycle");
            throw new KotlinNothingValueException();
        }
        if (!this.graphicsLayer.getIsReleased()) {
            w2.a.a("layer should have been released before reuse");
        }
        this.graphicsLayer = v0Var.b();
        this.isDestroyed = false;
        this.drawBlock = drawBlock;
        this.invalidateParentLayer = invalidateParentLayer;
        this.isMatrixDirty = false;
        this.isInverseMatrixDirty = false;
        this.isIdentity = true;
        androidx.compose.ui.graphics.e1.i(this.matrixCache);
        float[] fArr = this.inverseMatrixCache;
        if (fArr != null) {
            androidx.compose.ui.graphics.e1.i(fArr);
        }
        this.transformOrigin = androidx.compose.ui.graphics.f2.INSTANCE.a();
        this.drawnWithEnabledZ = false;
        long j6 = Integer.MAX_VALUE;
        this.size = x3.r.c((j6 & 4294967295L) | (j6 << 32));
        this.outline = null;
        this.mutatedFields = 0;
    }

    @Override // z2.q1
    public void d(@NotNull MutableRect rect, boolean inverse) {
        float[] fArrN = inverse ? n() : o();
        if (this.isIdentity) {
            return;
        }
        if (fArrN == null) {
            rect.g(0.0f, 0.0f, 0.0f, 0.0f);
        } else {
            androidx.compose.ui.graphics.e1.h(fArrN, rect);
        }
    }

    @Override // z2.q1
    public void destroy() {
        q(0.0f);
        r(false);
        this.drawBlock = null;
        this.invalidateParentLayer = null;
        this.isDestroyed = true;
        p(false);
        androidx.compose.ui.graphics.v0 v0Var = this.context;
        if (v0Var != null) {
            v0Var.a(this.graphicsLayer);
            this.ownerView.T0(this);
        }
    }

    @Override // z2.q1
    public long e(long point, boolean inverse) {
        float[] fArrO;
        if (inverse) {
            fArrO = n();
            if (fArrO == null) {
                return h2.e.INSTANCE.a();
            }
        } else {
            fArrO = o();
        }
        return this.isIdentity ? point : androidx.compose.ui.graphics.e1.g(fArrO, point);
    }

    @Override // z2.q1
    public void f(long size) {
        if (x3.r.e(size, this.size)) {
            return;
        }
        if (this.ownerView.getIsArrEnabled()) {
            this.ownerView.E(b2.i.INSTANCE.a());
        }
        this.size = size;
        invalidate();
    }

    @Override // z2.q1
    public boolean g(long position) {
        float fIntBitsToFloat = Float.intBitsToFloat((int) (position >> 32));
        float fIntBitsToFloat2 = Float.intBitsToFloat((int) (position & 4294967295L));
        if (this.graphicsLayer.getClip()) {
            return u2.c(this.graphicsLayer.o(), fIntBitsToFloat, fIntBitsToFloat2, null, null, 24, null);
        }
        return true;
    }

    @Override // z2.q1
    @NotNull
    /* JADX INFO: renamed from: getUnderlyingMatrix-sQKQjiQ */
    public float[] mo26getUnderlyingMatrixsQKQjiQ() {
        return o();
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    @Override // z2.q1
    public void h(@NotNull androidx.compose.ui.graphics.s1 scope) throws NoWhenBranchMatchedException {
        int iB;
        Function0<Unit> function0;
        int mutatedFields = scope.getMutatedFields() | this.mutatedFields;
        this.layoutDirection = scope.getLayoutDirection();
        this.density = scope.getGraphicsDensity();
        int i6 = mutatedFields & NotificationCompat.FLAG_BUBBLE;
        if (i6 != 0) {
            this.transformOrigin = scope.getTransformOrigin();
        }
        if ((mutatedFields & 1) != 0) {
            this.graphicsLayer.a0(scope.getScaleX());
        }
        if ((mutatedFields & 2) != 0) {
            this.graphicsLayer.b0(scope.getScaleY());
        }
        if ((mutatedFields & 4) != 0) {
            this.graphicsLayer.K(scope.getAlpha());
        }
        if ((mutatedFields & 8) != 0) {
            this.graphicsLayer.g0(scope.getTranslationX());
        }
        if ((mutatedFields & 16) != 0) {
            this.graphicsLayer.h0(scope.getTranslationY());
        }
        if ((mutatedFields & 32) != 0) {
            this.graphicsLayer.c0(scope.getShadowElevation());
            if (scope.getShadowElevation() > 0.0f && !this.drawnWithEnabledZ && (function0 = this.invalidateParentLayer) != null) {
                function0.invoke();
            }
        }
        if ((mutatedFields & 64) != 0) {
            this.graphicsLayer.L(scope.getAmbientShadowColor());
        }
        if ((mutatedFields & 128) != 0) {
            this.graphicsLayer.e0(scope.getSpotShadowColor());
        }
        if ((mutatedFields & 1024) != 0) {
            this.graphicsLayer.Y(scope.getRotationZ());
        }
        if ((mutatedFields & 256) != 0) {
            this.graphicsLayer.W(scope.getRotationX());
        }
        if ((mutatedFields & 512) != 0) {
            this.graphicsLayer.X(scope.getRotationY());
        }
        if ((mutatedFields & 2048) != 0) {
            this.graphicsLayer.N(scope.getCameraDistance());
        }
        if (i6 != 0) {
            if (androidx.compose.ui.graphics.f2.e(this.transformOrigin, androidx.compose.ui.graphics.f2.INSTANCE.a())) {
                this.graphicsLayer.S(h2.e.INSTANCE.b());
            } else {
                this.graphicsLayer.S(h2.e.e((((long) Float.floatToRawIntBits(androidx.compose.ui.graphics.f2.g(this.transformOrigin) * ((int) (this.size & 4294967295L)))) & 4294967295L) | (((long) Float.floatToRawIntBits(androidx.compose.ui.graphics.f2.f(this.transformOrigin) * ((int) (this.size >> 32)))) << 32)));
            }
        }
        if ((mutatedFields & 16384) != 0) {
            this.graphicsLayer.O(scope.getClip());
        }
        if ((131072 & mutatedFields) != 0) {
            k2.c cVar = this.graphicsLayer;
            scope.M();
            cVar.V(null);
        }
        if ((262144 & mutatedFields) != 0) {
            this.graphicsLayer.P(scope.getColorFilter());
        }
        if ((524288 & mutatedFields) != 0) {
            this.graphicsLayer.M(scope.getBlendMode());
        }
        if ((32768 & mutatedFields) != 0) {
            k2.c cVar2 = this.graphicsLayer;
            int compositingStrategy = scope.getCompositingStrategy();
            androidx.compose.ui.graphics.s0.Companion companion = androidx.compose.ui.graphics.s0.INSTANCE;
            if (androidx.compose.ui.graphics.s0.g(compositingStrategy, companion.a())) {
                iB = k2.b.INSTANCE.a();
            } else if (androidx.compose.ui.graphics.s0.g(compositingStrategy, companion.c())) {
                iB = k2.b.INSTANCE.c();
            } else {
                if (!androidx.compose.ui.graphics.s0.g(compositingStrategy, companion.b())) {
                    throw new IllegalStateException("Not supported composition strategy");
                }
                iB = k2.b.INSTANCE.b();
            }
            cVar2.Q(iB);
        }
        boolean z5 = true;
        if ((mutatedFields & 7963) != 0) {
            this.isMatrixDirty = true;
            this.isInverseMatrixDirty = true;
        }
        if (Intrinsics.areEqual(this.outline, scope.getOutline())) {
            z5 = false;
        } else {
            this.outline = scope.getOutline();
            u();
        }
        this.mutatedFields = scope.getMutatedFields();
        if (mutatedFields != 0 || z5) {
            s();
            if (this.ownerView.getIsArrEnabled()) {
                this.ownerView.E(getFrameRate());
            }
        }
    }

    @Override // z2.q1
    public void i(@NotNull float[] matrix) {
        float[] fArrN = n();
        if (fArrN != null) {
            androidx.compose.ui.graphics.e1.n(matrix, fArrN);
        }
    }

    @Override // z2.q1
    public void invalidate() {
        if (this.isDirty || this.isDestroyed) {
            return;
        }
        this.ownerView.invalidate();
        p(true);
    }

    @Override // z2.q1
    public void j(long position) {
        if (this.ownerView.getIsArrEnabled()) {
            this.ownerView.E(b2.i.INSTANCE.a());
        }
        this.graphicsLayer.f0(position);
        s();
    }

    @Override // z2.q1
    public void k() {
        if (this.ownerView.getIsArrEnabled() && getFrameRate() != 0.0f) {
            this.ownerView.E(getFrameRate());
        }
        if (this.isDirty) {
            if (!androidx.compose.ui.graphics.f2.e(this.transformOrigin, androidx.compose.ui.graphics.f2.INSTANCE.a()) && !x3.r.e(this.graphicsLayer.getSize(), this.size)) {
                k2.c cVar = this.graphicsLayer;
                float f6 = androidx.compose.ui.graphics.f2.f(this.transformOrigin) * ((int) (this.size >> 32));
                cVar.S(h2.e.e((((long) Float.floatToRawIntBits(androidx.compose.ui.graphics.f2.g(this.transformOrigin) * ((int) (this.size & 4294967295L)))) & 4294967295L) | (Float.floatToRawIntBits(f6) << 32)));
            }
            this.graphicsLayer.F(this.density, this.layoutDirection, this.size, this.recordLambda);
            p(false);
        }
    }

    /* JADX INFO: renamed from: m, reason: from getter */
    public float getFrameRate() {
        return this.frameRate;
    }

    public void q(float f6) {
        this.frameRate = f6;
    }

    public void r(boolean z5) {
        this.isFrameRateFromParent = z5;
    }
}
