package l1;

import androidx.compose.foundation.layout.i3;
import androidx.compose.foundation.layout.v;
import androidx.compose.material3.pulltorefresh.PullToRefreshElement;
import androidx.compose.ui.graphics.m1;
import androidx.compose.ui.graphics.z1;
import androidx.core.app.NotificationCompat;
import j1.k1;
import j2.Stroke;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;
import m1.b0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p002g3.ProgressBarRangeInfo;
import p002g3.d0;
import p002g3.g0;
import p004i1.s9;
import p008n1.b3;
import p008n1.i0;
import p008n1.j4;
import p008n1.v4;
import p008n1.w;
import p008n1.w3;
import p008n1.z4;
import x1.z;

/* JADX INFO: loaded from: dlr-dex\classes.dex */
@Metadata(d1 = {"\u0000h\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0016\u001aw\u0010\u0010\u001a\u00020\u00032\u0006\u0010\u0001\u001a\u00020\u00002\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\b\u001a\u00020\u00072\b\b\u0002\u0010\n\u001a\u00020\t2\u0019\b\u0002\u0010\u000e\u001a\u0013\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\u00030\u000b¢\u0006\u0002\b\r2\u0017\u0010\u000f\u001a\u0013\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\u00030\u000b¢\u0006\u0002\b\rH\u0007¢\u0006\u0004\b\u0010\u0010\u0011\u001aC\u0010\u0015\u001a\u00020\u0005*\u00020\u00052\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\b\u001a\u00020\u00072\b\b\u0002\u0010\u0012\u001a\u00020\u00002\b\b\u0002\u0010\u0014\u001a\u00020\u00132\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002¢\u0006\u0004\b\u0015\u0010\u0016\u001a\u000f\u0010\u0017\u001a\u00020\u0007H\u0007¢\u0006\u0004\b\u0017\u0010\u0018\u001a\u001f\u0010\u001d\u001a\u00020\u00032\u0006\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u001c\u001a\u00020\u001bH\u0003¢\u0006\u0004\b\u001d\u0010\u001e\u001a;\u0010'\u001a\u00020\u0003*\u00020\u001f2\u0006\u0010\u001c\u001a\u00020\u001b2\u0006\u0010!\u001a\u00020 2\u0006\u0010#\u001a\u00020\"2\u0006\u0010%\u001a\u00020$2\u0006\u0010&\u001a\u00020\u0013H\u0002¢\u0006\u0004\b'\u0010(\u001a\u0017\u0010)\u001a\u00020\"2\u0006\u0010\u001a\u001a\u00020 H\u0002¢\u0006\u0004\b)\u0010*\u001aC\u0010.\u001a\u00020\u0003*\u00020\u001f2\u0006\u0010,\u001a\u00020+2\u0006\u0010-\u001a\u00020$2\u0006\u0010\u001c\u001a\u00020\u001b2\u0006\u0010!\u001a\u00020 2\u0006\u0010#\u001a\u00020\"2\u0006\u0010&\u001a\u00020\u0013H\u0002¢\u0006\u0004\b.\u0010/\"\u0014\u00102\u001a\u00020\u00138\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b0\u00101\"\u0014\u00104\u001a\u00020\u00138\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b3\u00101\"\u001a\u00108\u001a\u00020\u00138\u0000X\u0080\u0004¢\u0006\f\n\u0004\b5\u00101\u001a\u0004\b6\u00107\"\u001a\u0010;\u001a\u00020\u00138\u0000X\u0080\u0004¢\u0006\f\n\u0004\b9\u00101\u001a\u0004\b:\u00107\"\u0014\u0010=\u001a\u00020\u00138\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b<\u00101\"\u0014\u0010?\u001a\u00020\u00138\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b>\u00101¨\u0006A²\u0006\f\u0010@\u001a\u00020 8\nX\u008a\u0084\u0002"}, d2 = {"", "isRefreshing", "Lkotlin/Function0;", "", "onRefresh", "Landroidx/compose/ui/e;", "modifier", "Ll1/r;", "state", "Lb2/e;", "contentAlignment", "Lkotlin/Function1;", "Landroidx/compose/foundation/layout/v;", "Lkotlin/ExtensionFunctionType;", "indicator", "content", "n", "(ZLkotlin/jvm/functions/Function0;Landroidx/compose/ui/e;Ll1/r;Lb2/e;Lkotlin/jvm/functions/Function3;Lkotlin/jvm/functions/Function3;Ln1/m;II)V", "enabled", "Lx3/h;", "threshold", "v", "(Landroidx/compose/ui/e;ZLl1/r;ZFLkotlin/jvm/functions/Function0;)Landroidx/compose/ui/e;", "x", "(Ln1/m;I)Ll1/r;", "Lj1/k1;", NotificationCompat.CATEGORY_PROGRESS, "Landroidx/compose/ui/graphics/i0;", "color", "h", "(Lj1/k1;JLn1/m;I)V", "Lj2/f;", "", "alpha", "Ll1/a;", "values", "Lh2/g;", "arcBounds", "strokeWidth", "s", "(Lj2/f;JFLl1/a;Lh2/g;F)V", "g", "(F)Ll1/a;", "Landroidx/compose/ui/graphics/k1;", "arrow", "bounds", "r", "(Lj2/f;Landroidx/compose/ui/graphics/k1;Lh2/g;JFLl1/a;F)V", "a", "F", "StrokeWidth", "b", "ArcRadius", "c", "u", "()F", "SpinnerSize", "d", "t", "SpinnerContainerSize", "e", "ArrowWidth", "f", "ArrowHeight", "targetAlpha", "material3"}, k = 2, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nPullToRefresh.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PullToRefresh.kt\nandroidx/compose/material3/pulltorefresh/PullToRefreshKt\n+ 2 Box.kt\nandroidx/compose/foundation/layout/BoxKt\n+ 3 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 4 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 5 Composer.kt\nandroidx/compose/runtime/Updater\n+ 6 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 7 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 8 Rect.kt\nandroidx/compose/ui/geometry/Rect\n+ 9 Offset.kt\nandroidx/compose/ui/geometry/Offset\n+ 10 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n+ 11 InlineClassHelper.jvm.kt\nandroidx/compose/ui/util/InlineClassHelper_jvmKt\n+ 12 Offset.kt\nandroidx/compose/ui/geometry/OffsetKt\n+ 13 DrawScope.kt\nandroidx/compose/ui/graphics/drawscope/DrawScopeKt\n+ 14 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n+ 15 Dp.kt\nandroidx/compose/ui/unit/DpKt\n*L\n1#1,755:1\n70#2:756\n68#2,8:757\n77#2:795\n79#3,6:765\n86#3,3:780\n89#3,2:789\n93#3:794\n347#4,9:771\n356#4,3:791\n4206#5,6:783\n1282#6,6:796\n1282#6,3:802\n1285#6,3:806\n1282#6,6:809\n1282#6,6:815\n1282#6,6:821\n1#7:805\n56#8,6:827\n65#9:833\n69#9:836\n60#10:834\n70#10:837\n53#10,3:839\n22#11:835\n30#12:838\n137#13,2:842\n249#13,14:844\n137#13,2:859\n249#13,14:861\n85#14:858\n118#15:875\n118#15:876\n113#15:877\n113#15:878\n113#15:879\n113#15:880\n*S KotlinDebug\n*F\n+ 1 PullToRefresh.kt\nandroidx/compose/material3/pulltorefresh/PullToRefreshKt\n*L\n135#1:756\n135#1:757,8\n135#1:795\n135#1:765,6\n135#1:780,3\n135#1:789,2\n135#1:794\n135#1:771,9\n135#1:791,3\n135#1:783,6\n587#1:796,6\n633#1:802,3\n633#1:806,3\n635#1:809,6\n645#1:815,6\n651#1:821,6\n724#1:827,6\n727#1:833\n727#1:836\n727#1:834\n727#1:837\n727#1:839,3\n727#1:835\n727#1:838\n729#1:842,2\n729#1:844,14\n654#1:859,2\n654#1:861,14\n635#1:858\n737#1:875\n738#1:876\n739#1:877\n740#1:878\n741#1:879\n742#1:880\n*E\n"})
public final class p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final float f18012a = x3.h.h((float) 2.5d);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final float f18013b = x3.h.h((float) 5.5d);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final float f18014c = x3.h.h(16);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final float f18015d = x3.h.h(40);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final float f18016e = x3.h.h(10);

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final float f18017f = x3.h.h(5);

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    static final class a implements Function3<v, p008n1.m, Integer, Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ r f18018a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ boolean f18019b;

        a(r rVar, boolean z5) {
            this.f18018a = rVar;
            this.f18019b = z5;
        }

        public final void a(v vVar, p008n1.m mVar, int i6) {
            int i7;
            if ((i6 & 6) == 0) {
                i7 = (mVar.changed(vVar) ? 4 : 2) | i6;
            } else {
                i7 = i6;
            }
            if (!mVar.e((i7 & 19) != 18, i7 & 1)) {
                mVar.n();
                return;
            }
            if (w.P()) {
                w.Y(1028036671, i7, -1, "androidx.compose.material3.pulltorefresh.PullToRefreshBox.<anonymous> (PullToRefresh.kt:126)");
            }
            i.f17982a.g(this.f18018a, this.f18019b, vVar.h(androidx.compose.ui.e.INSTANCE, b2.e.INSTANCE.m()), 0L, 0L, 0.0f, mVar, 1572864, 56);
            if (w.P()) {
                w.X();
            }
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
            a((v) obj, (p008n1.m) obj2, ((Number) obj3).intValue());
            return Unit.INSTANCE;
        }
    }

    private static final l1.a g(float f6) {
        float fMax = (Math.max(Math.min(1.0f, f6) - 0.4f, 0.0f) * 5) / 3;
        float fCoerceIn = RangesKt.coerceIn(Math.abs(f6) - 1.0f, 0.0f, 2.0f);
        float fPow = (((0.4f * fMax) - 0.25f) + (fCoerceIn - (((float) Math.pow(fCoerceIn, 2)) / 4))) * 0.5f;
        float f7 = 360;
        return new l1.a(fPow, fPow * f7, ((0.8f * fMax) + fPow) * f7, Math.min(1.0f, fMax));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void h(final k1 k1Var, final long j6, p008n1.m mVar, final int i6) {
        int i7;
        p008n1.m mVarA = mVar.A(-1353562852);
        if ((i6 & 6) == 0) {
            i7 = ((i6 & 8) == 0 ? mVarA.changed(k1Var) : mVarA.P(k1Var) ? 4 : 2) | i6;
        } else {
            i7 = i6;
        }
        if ((i6 & 48) == 0) {
            i7 |= mVarA.x(j6) ? 32 : 16;
        }
        if (mVarA.e((i7 & 19) != 18, i7 & 1)) {
            if (w.P()) {
                w.Y(-1353562852, i7, -1, "androidx.compose.material3.pulltorefresh.CircularArrowProgressIndicator (PullToRefresh.kt:631)");
            }
            Object objN = mVarA.N();
            p008n1.m.Companion companion = p008n1.m.INSTANCE;
            Object obj = objN;
            if (objN == companion.a()) {
                androidx.compose.ui.graphics.k1 k1VarA = androidx.compose.ui.graphics.s.a();
                k1VarA.q(m1.INSTANCE.a());
                mVarA.G(k1VarA);
                obj = k1VarA;
            }
            final androidx.compose.ui.graphics.k1 k1Var2 = (androidx.compose.ui.graphics.k1) obj;
            Object objN2 = mVarA.N();
            if (objN2 == companion.a()) {
                objN2 = j4.d(new Function0() { // from class: l1.l
                    public final Object invoke() {
                        return Float.valueOf(p.l(k1Var));
                    }
                });
                mVarA.G(objN2);
            }
            final v4<Float> v4VarE = a0.e.e(m((v4) objN2), s9.b(b0.DefaultEffects, mVarA, 6), 0.0f, null, null, mVarA, 0, 28);
            androidx.compose.ui.e.Companion companion2 = androidx.compose.ui.e.INSTANCE;
            int i8 = i7 & 14;
            boolean z5 = i8 == 4 || ((i7 & 8) != 0 && mVarA.P(k1Var));
            Object objN3 = mVarA.N();
            if (z5 || objN3 == companion.a()) {
                objN3 = new Function1() { // from class: l1.m
                    public final Object invoke(Object obj2) {
                        return p.i(k1Var, (g0) obj2);
                    }
                };
                mVarA.G(objN3);
            }
            androidx.compose.ui.e eVarR = i3.r(p002g3.u.c(companion2, (Function1) objN3), f18014c);
            boolean zChanged = mVarA.changed(v4VarE) | (i8 == 4 || ((i7 & 8) != 0 && mVarA.P(k1Var))) | ((i7 & 112) == 32) | mVarA.P(k1Var2);
            Object objN4 = mVarA.N();
            if (zChanged || objN4 == companion.a()) {
                Function1 function1 = new Function1() { // from class: l1.n
                    public final Object invoke(Object obj2) {
                        return p.j(k1Var, v4VarE, j6, k1Var2, (j2.f) obj2);
                    }
                };
                mVarA.G(function1);
                objN4 = function1;
            }
            androidx.compose.foundation.w.b(eVarR, (Function1) objN4, mVarA, 0);
            if (w.P()) {
                w.X();
            }
        } else {
            mVarA.n();
        }
        w3 w3VarC = mVarA.C();
        if (w3VarC != null) {
            w3VarC.a(new Function2() { // from class: l1.o
                public final Object invoke(Object obj2, Object obj3) {
                    return p.k(k1Var, j6, i6, (p008n1.m) obj2, ((Integer) obj3).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit i(k1 k1Var, g0 g0Var) {
        if (k1Var.invoke() > 0.0f) {
            d0.p0(g0Var, new ProgressBarRangeInfo(k1Var.invoke(), RangesKt.rangeTo(0.0f, 1.0f), 0));
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit j(k1 k1Var, v4 v4Var, long j6, androidx.compose.ui.graphics.k1 k1Var2, j2.f fVar) {
        l1.a aVarG = g(k1Var.invoke());
        float fFloatValue = ((Number) v4Var.getValue()).floatValue();
        float rotation = aVarG.getRotation();
        long jI0 = fVar.I0();
        j2.d drawContext = fVar.getDrawContext();
        long jB = drawContext.b();
        drawContext.d().u();
        try {
            drawContext.getTransform().h(rotation, jI0);
            float fT1 = fVar.T1(f18013b);
            float f6 = f18012a;
            h2.g gVarB = h2.h.b(h2.l.b(fVar.b()), fT1 + (fVar.T1(f6) / 2.0f));
            s(fVar, j6, fFloatValue, aVarG, gVarB, f6);
            r(fVar, k1Var2, gVarB, j6, fFloatValue, aVarG, f6);
            return Unit.INSTANCE;
        } finally {
            drawContext.d().o();
            drawContext.e(jB);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit k(k1 k1Var, long j6, int i6, p008n1.m mVar, int i7) {
        h(k1Var, j6, mVar, b3.a(i6 | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final float l(k1 k1Var) {
        return k1Var.invoke() >= 1.0f ? 1.0f : 0.3f;
    }

    private static final float m(v4<Float> v4Var) {
        return v4Var.getValue().floatValue();
    }

    /* JADX WARN: Code duplicated, block: B:101:0x0112  */
    /* JADX WARN: Code duplicated, block: B:105:0x012e  */
    /* JADX WARN: Code duplicated, block: B:108:0x015e  */
    /* JADX WARN: Code duplicated, block: B:111:0x016a  */
    /* JADX WARN: Code duplicated, block: B:112:0x016e  */
    /* JADX WARN: Code duplicated, block: B:115:0x018d  */
    /* JADX WARN: Code duplicated, block: B:117:0x019b  */
    /* JADX WARN: Code duplicated, block: B:120:0x01d4  */
    /* JADX WARN: Code duplicated, block: B:123:0x01dc  */
    /* JADX WARN: Code duplicated, block: B:126:0x01e8  */
    /* JADX WARN: Code duplicated, block: B:128:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:36:0x0060  */
    /* JADX WARN: Code duplicated, block: B:38:0x0064  */
    /* JADX WARN: Code duplicated, block: B:40:0x006c  */
    /* JADX WARN: Code duplicated, block: B:41:0x006f  */
    /* JADX WARN: Code duplicated, block: B:44:0x0075  */
    /* JADX WARN: Code duplicated, block: B:47:0x007b  */
    /* JADX WARN: Code duplicated, block: B:49:0x0080  */
    /* JADX WARN: Code duplicated, block: B:51:0x0084  */
    /* JADX WARN: Code duplicated, block: B:53:0x008c  */
    /* JADX WARN: Code duplicated, block: B:54:0x008f  */
    /* JADX WARN: Code duplicated, block: B:58:0x0098  */
    /* JADX WARN: Code duplicated, block: B:60:0x009c  */
    /* JADX WARN: Code duplicated, block: B:62:0x009f  */
    /* JADX WARN: Code duplicated, block: B:64:0x00a7  */
    /* JADX WARN: Code duplicated, block: B:65:0x00aa  */
    /* JADX WARN: Code duplicated, block: B:69:0x00b3  */
    /* JADX WARN: Code duplicated, block: B:70:0x00b5  */
    /* JADX WARN: Code duplicated, block: B:72:0x00b9  */
    /* JADX WARN: Code duplicated, block: B:74:0x00bf  */
    /* JADX WARN: Code duplicated, block: B:75:0x00c2  */
    /* JADX WARN: Code duplicated, block: B:79:0x00d2  */
    /* JADX WARN: Code duplicated, block: B:80:0x00d4  */
    /* JADX WARN: Code duplicated, block: B:83:0x00dd  */
    /* JADX WARN: Code duplicated, block: B:85:0x00e4  */
    /* JADX WARN: Code duplicated, block: B:92:0x00f8 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:93:0x00fa  */
    /* JADX WARN: Code duplicated, block: B:96:0x0100  */
    /* JADX WARN: Code duplicated, block: B:98:0x0108  */
    /* JADX WARN: Code duplicated, block: B:99:0x010f  */
    public static final void n(final boolean z5, @NotNull final Function0<Unit> function0, @Nullable androidx.compose.ui.e eVar, @Nullable r rVar, @Nullable b2.e eVar2, @Nullable Function3<? super v, ? super p008n1.m, ? super Integer, Unit> function3, @NotNull final Function3<? super v, ? super p008n1.m, ? super Integer, Unit> function4, @Nullable p008n1.m mVar, final int i6, final int i7) {
        int i8;
        Function0<Unit> function1;
        androidx.compose.ui.e eVar3;
        r rVarX;
        int i9;
        b2.e eVar4;
        int i10;
        int i11;
        Function3<? super v, ? super p008n1.m, ? super Integer, Unit> function3E;
        int i12;
        int i13;
        boolean z6;
        final androidx.compose.ui.e eVar5;
        final r rVar2;
        final b2.e eVar6;
        final Function3<? super v, ? super p008n1.m, ? super Integer, Unit> function5;
        w3 w3VarC;
        b2.e eVarO;
        int i14;
        androidx.compose.ui.e eVar7;
        r rVar3;
        int iA;
        Function0<z2.g> function0A;
        p008n1.m mVarA;
        Function2<z2.g, Integer, Unit> function2B;
        p008n1.m mVarA2 = mVar.A(-532332839);
        if ((i7 & 1) != 0) {
            i8 = i6 | 6;
        } else if ((i6 & 6) == 0) {
            i8 = (mVarA2.t(z5) ? 4 : 2) | i6;
        } else {
            i8 = i6;
        }
        if ((i7 & 2) != 0) {
            i8 |= 48;
            function1 = function0;
        } else {
            function1 = function0;
            if ((i6 & 48) == 0) {
                i8 |= mVarA2.P(function1) ? 32 : 16;
            }
        }
        int i15 = i7 & 4;
        if (i15 == 0) {
            if ((i6 & 384) == 0) {
                eVar3 = eVar;
                i8 |= mVarA2.changed(eVar3) ? 256 : 128;
            }
            if ((i6 & 3072) == 0) {
                if ((i7 & 8) == 0) {
                    rVarX = rVar;
                    int i16 = mVarA2.changed(rVarX) ? 2048 : 1024;
                    i8 |= i16;
                } else {
                    rVarX = rVar;
                }
                i8 |= i16;
            } else {
                rVarX = rVar;
            }
            i9 = i7 & 16;
            if (i9 != 0) {
                if ((i6 & 24576) == 0) {
                    eVar4 = eVar2;
                    if (mVarA2.changed(eVar4)) {
                        i10 = 16384;
                    } else {
                        i10 = 8192;
                    }
                    i8 |= i10;
                }
                i11 = i7 & 32;
                if (i11 != 0) {
                    if ((196608 & i6) == 0) {
                        function3E = function3;
                        if (mVarA2.P(function3E)) {
                            i12 = 131072;
                        } else {
                            i12 = 65536;
                        }
                        i8 |= i12;
                    }
                    if ((i7 & 64) != 0) {
                        i8 |= 1572864;
                    } else if ((i6 & 1572864) == 0) {
                        if (mVarA2.P(function4)) {
                            i13 = 1048576;
                        } else {
                            i13 = 524288;
                        }
                        i8 |= i13;
                    }
                    if ((599187 & i8) != 599186) {
                        z6 = true;
                    } else {
                        z6 = false;
                    }
                    if (mVarA2.e(z6, i8 & 1)) {
                        mVarA2.Q();
                        if ((i6 & 1) != 0 || mVarA2.p()) {
                            if (i15 != 0) {
                                eVar3 = androidx.compose.ui.e.INSTANCE;
                            }
                            if ((i7 & 8) != 0) {
                                rVarX = x(mVarA2, 0);
                                i8 &= -7169;
                            }
                            if (i9 != 0) {
                                eVarO = b2.e.INSTANCE.o();
                            } else {
                                eVarO = eVar4;
                            }
                            if (i11 != 0) {
                                function3E = v1.v.e(1028036671, true, new a(rVarX, z5), mVarA2, 54);
                            }
                            i14 = i8;
                            eVar7 = eVar3;
                            rVar3 = rVarX;
                            eVar4 = eVarO;
                        } else {
                            mVarA2.n();
                            if ((i7 & 8) != 0) {
                                i8 &= -7169;
                            }
                            i14 = i8;
                            eVar7 = eVar3;
                            rVar3 = rVarX;
                        }
                        mVarA2.H();
                        if (w.P()) {
                            w.Y(-532332839, i14, -1, "androidx.compose.material3.pulltorefresh.PullToRefreshBox (PullToRefresh.kt:133)");
                        }
                        androidx.compose.ui.e eVarW = w(eVar7, z5, rVar3, false, 0.0f, function1, 12, null);
                        x2.d0 d0VarI = androidx.compose.foundation.layout.q.i(eVar4, false);
                        iA = p008n1.h.a(mVarA2, 0);
                        i0 i0VarF = mVarA2.f();
                        androidx.compose.ui.e eVarE = androidx.compose.ui.c.e(mVarA2, eVarW);
                        z2.g.Companion companion = z2.g.INSTANCE;
                        function0A = companion.a();
                        if (mVarA2.B() == null) {
                            p008n1.h.d();
                        }
                        mVarA2.k();
                        if (mVarA2.getInserting()) {
                            mVarA2.T(function0A);
                        } else {
                            mVarA2.g();
                        }
                        mVarA = z4.a(mVarA2);
                        z4.b(mVarA, d0VarI, companion.e());
                        z4.b(mVarA, i0VarF, companion.g());
                        function2B = companion.b();
                        if (mVarA.getInserting() || !Intrinsics.areEqual(mVarA.N(), Integer.valueOf(iA))) {
                            mVarA.G(Integer.valueOf(iA));
                            mVarA.c(Integer.valueOf(iA), function2B);
                        }
                        z4.b(mVarA, eVarE, companion.f());
                        androidx.compose.foundation.layout.w wVar = androidx.compose.foundation.layout.w.f3820a;
                        function4.invoke(wVar, mVarA2, Integer.valueOf(((i14 >> 15) & 112) | 6));
                        function3E.invoke(wVar, mVarA2, Integer.valueOf(((i14 >> 12) & 112) | 6));
                        mVarA2.i();
                        if (w.P()) {
                            w.X();
                        }
                        eVar5 = eVar7;
                        rVar2 = rVar3;
                    } else {
                        mVarA2.n();
                        eVar5 = eVar3;
                        rVar2 = rVarX;
                    }
                    eVar6 = eVar4;
                    function5 = function3E;
                    w3VarC = mVarA2.C();
                    if (w3VarC != null) {
                        w3VarC.a(new Function2() { // from class: l1.k
                            public final Object invoke(Object obj, Object obj2) {
                                return p.o(z5, function0, eVar5, rVar2, eVar6, function5, function4, i6, i7, (p008n1.m) obj, ((Integer) obj2).intValue());
                            }
                        });
                    }
                }
                i8 |= 196608;
                function3E = function3;
                if ((i7 & 64) != 0) {
                    i8 |= 1572864;
                } else if ((i6 & 1572864) == 0) {
                    if (mVarA2.P(function4)) {
                        i13 = 1048576;
                    } else {
                        i13 = 524288;
                    }
                    i8 |= i13;
                }
                if ((599187 & i8) != 599186) {
                    z6 = true;
                } else {
                    z6 = false;
                }
                if (mVarA2.e(z6, i8 & 1)) {
                    mVarA2.Q();
                    if ((i6 & 1) != 0) {
                        if (i15 != 0) {
                            eVar3 = androidx.compose.ui.e.INSTANCE;
                        }
                        if ((i7 & 8) != 0) {
                            rVarX = x(mVarA2, 0);
                            i8 &= -7169;
                        }
                        if (i9 != 0) {
                            eVarO = b2.e.INSTANCE.o();
                        } else {
                            eVarO = eVar4;
                        }
                        if (i11 != 0) {
                            function3E = v1.v.e(1028036671, true, new a(rVarX, z5), mVarA2, 54);
                        }
                        i14 = i8;
                        eVar7 = eVar3;
                        rVar3 = rVarX;
                        eVar4 = eVarO;
                    } else {
                        if (i15 != 0) {
                            eVar3 = androidx.compose.ui.e.INSTANCE;
                        }
                        if ((i7 & 8) != 0) {
                            rVarX = x(mVarA2, 0);
                            i8 &= -7169;
                        }
                        if (i9 != 0) {
                            eVarO = b2.e.INSTANCE.o();
                        } else {
                            eVarO = eVar4;
                        }
                        if (i11 != 0) {
                            function3E = v1.v.e(1028036671, true, new a(rVarX, z5), mVarA2, 54);
                        }
                        i14 = i8;
                        eVar7 = eVar3;
                        rVar3 = rVarX;
                        eVar4 = eVarO;
                    }
                    mVarA2.H();
                    if (w.P()) {
                        w.Y(-532332839, i14, -1, "androidx.compose.material3.pulltorefresh.PullToRefreshBox (PullToRefresh.kt:133)");
                    }
                    androidx.compose.ui.e eVarW2 = w(eVar7, z5, rVar3, false, 0.0f, function1, 12, null);
                    x2.d0 d0VarI2 = androidx.compose.foundation.layout.q.i(eVar4, false);
                    iA = p008n1.h.a(mVarA2, 0);
                    i0 i0VarF2 = mVarA2.f();
                    androidx.compose.ui.e eVarE2 = androidx.compose.ui.c.e(mVarA2, eVarW2);
                    z2.g.Companion companion2 = z2.g.INSTANCE;
                    function0A = companion2.a();
                    if (mVarA2.B() == null) {
                        p008n1.h.d();
                    }
                    mVarA2.k();
                    if (mVarA2.getInserting()) {
                        mVarA2.T(function0A);
                    } else {
                        mVarA2.g();
                    }
                    mVarA = z4.a(mVarA2);
                    z4.b(mVarA, d0VarI2, companion2.e());
                    z4.b(mVarA, i0VarF2, companion2.g());
                    function2B = companion2.b();
                    if (mVarA.getInserting()) {
                        mVarA.G(Integer.valueOf(iA));
                        mVarA.c(Integer.valueOf(iA), function2B);
                    } else {
                        mVarA.G(Integer.valueOf(iA));
                        mVarA.c(Integer.valueOf(iA), function2B);
                    }
                    z4.b(mVarA, eVarE2, companion2.f());
                    androidx.compose.foundation.layout.w wVar2 = androidx.compose.foundation.layout.w.f3820a;
                    function4.invoke(wVar2, mVarA2, Integer.valueOf(((i14 >> 15) & 112) | 6));
                    function3E.invoke(wVar2, mVarA2, Integer.valueOf(((i14 >> 12) & 112) | 6));
                    mVarA2.i();
                    if (w.P()) {
                        w.X();
                    }
                    eVar5 = eVar7;
                    rVar2 = rVar3;
                } else {
                    mVarA2.n();
                    eVar5 = eVar3;
                    rVar2 = rVarX;
                }
                eVar6 = eVar4;
                function5 = function3E;
                w3VarC = mVarA2.C();
                if (w3VarC != null) {
                    w3VarC.a(new Function2() { // from class: l1.k
                        public final Object invoke(Object obj, Object obj2) {
                            return p.o(z5, function0, eVar5, rVar2, eVar6, function5, function4, i6, i7, (p008n1.m) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i8 |= 24576;
            eVar4 = eVar2;
            i11 = i7 & 32;
            if (i11 != 0) {
                if ((196608 & i6) == 0) {
                    function3E = function3;
                    if (mVarA2.P(function3E)) {
                        i12 = 131072;
                    } else {
                        i12 = 65536;
                    }
                    i8 |= i12;
                }
                if ((i7 & 64) != 0) {
                    i8 |= 1572864;
                } else if ((i6 & 1572864) == 0) {
                    if (mVarA2.P(function4)) {
                        i13 = 1048576;
                    } else {
                        i13 = 524288;
                    }
                    i8 |= i13;
                }
                if ((599187 & i8) != 599186) {
                    z6 = true;
                } else {
                    z6 = false;
                }
                if (mVarA2.e(z6, i8 & 1)) {
                    mVarA2.Q();
                    if ((i6 & 1) != 0) {
                        if (i15 != 0) {
                            eVar3 = androidx.compose.ui.e.INSTANCE;
                        }
                        if ((i7 & 8) != 0) {
                            rVarX = x(mVarA2, 0);
                            i8 &= -7169;
                        }
                        if (i9 != 0) {
                            eVarO = b2.e.INSTANCE.o();
                        } else {
                            eVarO = eVar4;
                        }
                        if (i11 != 0) {
                            function3E = v1.v.e(1028036671, true, new a(rVarX, z5), mVarA2, 54);
                        }
                        i14 = i8;
                        eVar7 = eVar3;
                        rVar3 = rVarX;
                        eVar4 = eVarO;
                    } else {
                        if (i15 != 0) {
                            eVar3 = androidx.compose.ui.e.INSTANCE;
                        }
                        if ((i7 & 8) != 0) {
                            rVarX = x(mVarA2, 0);
                            i8 &= -7169;
                        }
                        if (i9 != 0) {
                            eVarO = b2.e.INSTANCE.o();
                        } else {
                            eVarO = eVar4;
                        }
                        if (i11 != 0) {
                            function3E = v1.v.e(1028036671, true, new a(rVarX, z5), mVarA2, 54);
                        }
                        i14 = i8;
                        eVar7 = eVar3;
                        rVar3 = rVarX;
                        eVar4 = eVarO;
                    }
                    mVarA2.H();
                    if (w.P()) {
                        w.Y(-532332839, i14, -1, "androidx.compose.material3.pulltorefresh.PullToRefreshBox (PullToRefresh.kt:133)");
                    }
                    androidx.compose.ui.e eVarW3 = w(eVar7, z5, rVar3, false, 0.0f, function1, 12, null);
                    x2.d0 d0VarI3 = androidx.compose.foundation.layout.q.i(eVar4, false);
                    iA = p008n1.h.a(mVarA2, 0);
                    i0 i0VarF3 = mVarA2.f();
                    androidx.compose.ui.e eVarE3 = androidx.compose.ui.c.e(mVarA2, eVarW3);
                    z2.g.Companion companion3 = z2.g.INSTANCE;
                    function0A = companion3.a();
                    if (mVarA2.B() == null) {
                        p008n1.h.d();
                    }
                    mVarA2.k();
                    if (mVarA2.getInserting()) {
                        mVarA2.T(function0A);
                    } else {
                        mVarA2.g();
                    }
                    mVarA = z4.a(mVarA2);
                    z4.b(mVarA, d0VarI3, companion3.e());
                    z4.b(mVarA, i0VarF3, companion3.g());
                    function2B = companion3.b();
                    if (mVarA.getInserting()) {
                        mVarA.G(Integer.valueOf(iA));
                        mVarA.c(Integer.valueOf(iA), function2B);
                    } else {
                        mVarA.G(Integer.valueOf(iA));
                        mVarA.c(Integer.valueOf(iA), function2B);
                    }
                    z4.b(mVarA, eVarE3, companion3.f());
                    androidx.compose.foundation.layout.w wVar3 = androidx.compose.foundation.layout.w.f3820a;
                    function4.invoke(wVar3, mVarA2, Integer.valueOf(((i14 >> 15) & 112) | 6));
                    function3E.invoke(wVar3, mVarA2, Integer.valueOf(((i14 >> 12) & 112) | 6));
                    mVarA2.i();
                    if (w.P()) {
                        w.X();
                    }
                    eVar5 = eVar7;
                    rVar2 = rVar3;
                } else {
                    mVarA2.n();
                    eVar5 = eVar3;
                    rVar2 = rVarX;
                }
                eVar6 = eVar4;
                function5 = function3E;
                w3VarC = mVarA2.C();
                if (w3VarC != null) {
                    w3VarC.a(new Function2() { // from class: l1.k
                        public final Object invoke(Object obj, Object obj2) {
                            return p.o(z5, function0, eVar5, rVar2, eVar6, function5, function4, i6, i7, (p008n1.m) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i8 |= 196608;
            function3E = function3;
            if ((i7 & 64) != 0) {
                i8 |= 1572864;
            } else if ((i6 & 1572864) == 0) {
                if (mVarA2.P(function4)) {
                    i13 = 1048576;
                } else {
                    i13 = 524288;
                }
                i8 |= i13;
            }
            if ((599187 & i8) != 599186) {
                z6 = true;
            } else {
                z6 = false;
            }
            if (mVarA2.e(z6, i8 & 1)) {
                mVarA2.Q();
                if ((i6 & 1) != 0) {
                    if (i15 != 0) {
                        eVar3 = androidx.compose.ui.e.INSTANCE;
                    }
                    if ((i7 & 8) != 0) {
                        rVarX = x(mVarA2, 0);
                        i8 &= -7169;
                    }
                    if (i9 != 0) {
                        eVarO = b2.e.INSTANCE.o();
                    } else {
                        eVarO = eVar4;
                    }
                    if (i11 != 0) {
                        function3E = v1.v.e(1028036671, true, new a(rVarX, z5), mVarA2, 54);
                    }
                    i14 = i8;
                    eVar7 = eVar3;
                    rVar3 = rVarX;
                    eVar4 = eVarO;
                } else {
                    if (i15 != 0) {
                        eVar3 = androidx.compose.ui.e.INSTANCE;
                    }
                    if ((i7 & 8) != 0) {
                        rVarX = x(mVarA2, 0);
                        i8 &= -7169;
                    }
                    if (i9 != 0) {
                        eVarO = b2.e.INSTANCE.o();
                    } else {
                        eVarO = eVar4;
                    }
                    if (i11 != 0) {
                        function3E = v1.v.e(1028036671, true, new a(rVarX, z5), mVarA2, 54);
                    }
                    i14 = i8;
                    eVar7 = eVar3;
                    rVar3 = rVarX;
                    eVar4 = eVarO;
                }
                mVarA2.H();
                if (w.P()) {
                    w.Y(-532332839, i14, -1, "androidx.compose.material3.pulltorefresh.PullToRefreshBox (PullToRefresh.kt:133)");
                }
                androidx.compose.ui.e eVarW4 = w(eVar7, z5, rVar3, false, 0.0f, function1, 12, null);
                x2.d0 d0VarI4 = androidx.compose.foundation.layout.q.i(eVar4, false);
                iA = p008n1.h.a(mVarA2, 0);
                i0 i0VarF4 = mVarA2.f();
                androidx.compose.ui.e eVarE4 = androidx.compose.ui.c.e(mVarA2, eVarW4);
                z2.g.Companion companion4 = z2.g.INSTANCE;
                function0A = companion4.a();
                if (mVarA2.B() == null) {
                    p008n1.h.d();
                }
                mVarA2.k();
                if (mVarA2.getInserting()) {
                    mVarA2.T(function0A);
                } else {
                    mVarA2.g();
                }
                mVarA = z4.a(mVarA2);
                z4.b(mVarA, d0VarI4, companion4.e());
                z4.b(mVarA, i0VarF4, companion4.g());
                function2B = companion4.b();
                if (mVarA.getInserting()) {
                    mVarA.G(Integer.valueOf(iA));
                    mVarA.c(Integer.valueOf(iA), function2B);
                } else {
                    mVarA.G(Integer.valueOf(iA));
                    mVarA.c(Integer.valueOf(iA), function2B);
                }
                z4.b(mVarA, eVarE4, companion4.f());
                androidx.compose.foundation.layout.w wVar4 = androidx.compose.foundation.layout.w.f3820a;
                function4.invoke(wVar4, mVarA2, Integer.valueOf(((i14 >> 15) & 112) | 6));
                function3E.invoke(wVar4, mVarA2, Integer.valueOf(((i14 >> 12) & 112) | 6));
                mVarA2.i();
                if (w.P()) {
                    w.X();
                }
                eVar5 = eVar7;
                rVar2 = rVar3;
            } else {
                mVarA2.n();
                eVar5 = eVar3;
                rVar2 = rVarX;
            }
            eVar6 = eVar4;
            function5 = function3E;
            w3VarC = mVarA2.C();
            if (w3VarC != null) {
                w3VarC.a(new Function2() { // from class: l1.k
                    public final Object invoke(Object obj, Object obj2) {
                        return p.o(z5, function0, eVar5, rVar2, eVar6, function5, function4, i6, i7, (p008n1.m) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i8 |= 384;
        eVar3 = eVar;
        if ((i6 & 3072) == 0) {
            if ((i7 & 8) == 0) {
                rVarX = rVar;
                if (mVarA2.changed(rVarX)) {
                }
                i8 |= i16;
            } else {
                rVarX = rVar;
            }
            i8 |= i16;
        } else {
            rVarX = rVar;
        }
        i9 = i7 & 16;
        if (i9 != 0) {
            if ((i6 & 24576) == 0) {
                eVar4 = eVar2;
                if (mVarA2.changed(eVar4)) {
                    i10 = 16384;
                } else {
                    i10 = 8192;
                }
                i8 |= i10;
            }
            i11 = i7 & 32;
            if (i11 != 0) {
                if ((196608 & i6) == 0) {
                    function3E = function3;
                    if (mVarA2.P(function3E)) {
                        i12 = 131072;
                    } else {
                        i12 = 65536;
                    }
                    i8 |= i12;
                }
                if ((i7 & 64) != 0) {
                    i8 |= 1572864;
                } else if ((i6 & 1572864) == 0) {
                    if (mVarA2.P(function4)) {
                        i13 = 1048576;
                    } else {
                        i13 = 524288;
                    }
                    i8 |= i13;
                }
                if ((599187 & i8) != 599186) {
                    z6 = true;
                } else {
                    z6 = false;
                }
                if (mVarA2.e(z6, i8 & 1)) {
                    mVarA2.Q();
                    if ((i6 & 1) != 0) {
                        if (i15 != 0) {
                            eVar3 = androidx.compose.ui.e.INSTANCE;
                        }
                        if ((i7 & 8) != 0) {
                            rVarX = x(mVarA2, 0);
                            i8 &= -7169;
                        }
                        if (i9 != 0) {
                            eVarO = b2.e.INSTANCE.o();
                        } else {
                            eVarO = eVar4;
                        }
                        if (i11 != 0) {
                            function3E = v1.v.e(1028036671, true, new a(rVarX, z5), mVarA2, 54);
                        }
                        i14 = i8;
                        eVar7 = eVar3;
                        rVar3 = rVarX;
                        eVar4 = eVarO;
                    } else {
                        if (i15 != 0) {
                            eVar3 = androidx.compose.ui.e.INSTANCE;
                        }
                        if ((i7 & 8) != 0) {
                            rVarX = x(mVarA2, 0);
                            i8 &= -7169;
                        }
                        if (i9 != 0) {
                            eVarO = b2.e.INSTANCE.o();
                        } else {
                            eVarO = eVar4;
                        }
                        if (i11 != 0) {
                            function3E = v1.v.e(1028036671, true, new a(rVarX, z5), mVarA2, 54);
                        }
                        i14 = i8;
                        eVar7 = eVar3;
                        rVar3 = rVarX;
                        eVar4 = eVarO;
                    }
                    mVarA2.H();
                    if (w.P()) {
                        w.Y(-532332839, i14, -1, "androidx.compose.material3.pulltorefresh.PullToRefreshBox (PullToRefresh.kt:133)");
                    }
                    androidx.compose.ui.e eVarW5 = w(eVar7, z5, rVar3, false, 0.0f, function1, 12, null);
                    x2.d0 d0VarI5 = androidx.compose.foundation.layout.q.i(eVar4, false);
                    iA = p008n1.h.a(mVarA2, 0);
                    i0 i0VarF5 = mVarA2.f();
                    androidx.compose.ui.e eVarE5 = androidx.compose.ui.c.e(mVarA2, eVarW5);
                    z2.g.Companion companion5 = z2.g.INSTANCE;
                    function0A = companion5.a();
                    if (mVarA2.B() == null) {
                        p008n1.h.d();
                    }
                    mVarA2.k();
                    if (mVarA2.getInserting()) {
                        mVarA2.T(function0A);
                    } else {
                        mVarA2.g();
                    }
                    mVarA = z4.a(mVarA2);
                    z4.b(mVarA, d0VarI5, companion5.e());
                    z4.b(mVarA, i0VarF5, companion5.g());
                    function2B = companion5.b();
                    if (mVarA.getInserting()) {
                        mVarA.G(Integer.valueOf(iA));
                        mVarA.c(Integer.valueOf(iA), function2B);
                    } else {
                        mVarA.G(Integer.valueOf(iA));
                        mVarA.c(Integer.valueOf(iA), function2B);
                    }
                    z4.b(mVarA, eVarE5, companion5.f());
                    androidx.compose.foundation.layout.w wVar5 = androidx.compose.foundation.layout.w.f3820a;
                    function4.invoke(wVar5, mVarA2, Integer.valueOf(((i14 >> 15) & 112) | 6));
                    function3E.invoke(wVar5, mVarA2, Integer.valueOf(((i14 >> 12) & 112) | 6));
                    mVarA2.i();
                    if (w.P()) {
                        w.X();
                    }
                    eVar5 = eVar7;
                    rVar2 = rVar3;
                } else {
                    mVarA2.n();
                    eVar5 = eVar3;
                    rVar2 = rVarX;
                }
                eVar6 = eVar4;
                function5 = function3E;
                w3VarC = mVarA2.C();
                if (w3VarC != null) {
                    w3VarC.a(new Function2() { // from class: l1.k
                        public final Object invoke(Object obj, Object obj2) {
                            return p.o(z5, function0, eVar5, rVar2, eVar6, function5, function4, i6, i7, (p008n1.m) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i8 |= 196608;
            function3E = function3;
            if ((i7 & 64) != 0) {
                i8 |= 1572864;
            } else if ((i6 & 1572864) == 0) {
                if (mVarA2.P(function4)) {
                    i13 = 1048576;
                } else {
                    i13 = 524288;
                }
                i8 |= i13;
            }
            if ((599187 & i8) != 599186) {
                z6 = true;
            } else {
                z6 = false;
            }
            if (mVarA2.e(z6, i8 & 1)) {
                mVarA2.Q();
                if ((i6 & 1) != 0) {
                    if (i15 != 0) {
                        eVar3 = androidx.compose.ui.e.INSTANCE;
                    }
                    if ((i7 & 8) != 0) {
                        rVarX = x(mVarA2, 0);
                        i8 &= -7169;
                    }
                    if (i9 != 0) {
                        eVarO = b2.e.INSTANCE.o();
                    } else {
                        eVarO = eVar4;
                    }
                    if (i11 != 0) {
                        function3E = v1.v.e(1028036671, true, new a(rVarX, z5), mVarA2, 54);
                    }
                    i14 = i8;
                    eVar7 = eVar3;
                    rVar3 = rVarX;
                    eVar4 = eVarO;
                } else {
                    if (i15 != 0) {
                        eVar3 = androidx.compose.ui.e.INSTANCE;
                    }
                    if ((i7 & 8) != 0) {
                        rVarX = x(mVarA2, 0);
                        i8 &= -7169;
                    }
                    if (i9 != 0) {
                        eVarO = b2.e.INSTANCE.o();
                    } else {
                        eVarO = eVar4;
                    }
                    if (i11 != 0) {
                        function3E = v1.v.e(1028036671, true, new a(rVarX, z5), mVarA2, 54);
                    }
                    i14 = i8;
                    eVar7 = eVar3;
                    rVar3 = rVarX;
                    eVar4 = eVarO;
                }
                mVarA2.H();
                if (w.P()) {
                    w.Y(-532332839, i14, -1, "androidx.compose.material3.pulltorefresh.PullToRefreshBox (PullToRefresh.kt:133)");
                }
                androidx.compose.ui.e eVarW6 = w(eVar7, z5, rVar3, false, 0.0f, function1, 12, null);
                x2.d0 d0VarI6 = androidx.compose.foundation.layout.q.i(eVar4, false);
                iA = p008n1.h.a(mVarA2, 0);
                i0 i0VarF6 = mVarA2.f();
                androidx.compose.ui.e eVarE6 = androidx.compose.ui.c.e(mVarA2, eVarW6);
                z2.g.Companion companion6 = z2.g.INSTANCE;
                function0A = companion6.a();
                if (mVarA2.B() == null) {
                    p008n1.h.d();
                }
                mVarA2.k();
                if (mVarA2.getInserting()) {
                    mVarA2.T(function0A);
                } else {
                    mVarA2.g();
                }
                mVarA = z4.a(mVarA2);
                z4.b(mVarA, d0VarI6, companion6.e());
                z4.b(mVarA, i0VarF6, companion6.g());
                function2B = companion6.b();
                if (mVarA.getInserting()) {
                    mVarA.G(Integer.valueOf(iA));
                    mVarA.c(Integer.valueOf(iA), function2B);
                } else {
                    mVarA.G(Integer.valueOf(iA));
                    mVarA.c(Integer.valueOf(iA), function2B);
                }
                z4.b(mVarA, eVarE6, companion6.f());
                androidx.compose.foundation.layout.w wVar6 = androidx.compose.foundation.layout.w.f3820a;
                function4.invoke(wVar6, mVarA2, Integer.valueOf(((i14 >> 15) & 112) | 6));
                function3E.invoke(wVar6, mVarA2, Integer.valueOf(((i14 >> 12) & 112) | 6));
                mVarA2.i();
                if (w.P()) {
                    w.X();
                }
                eVar5 = eVar7;
                rVar2 = rVar3;
            } else {
                mVarA2.n();
                eVar5 = eVar3;
                rVar2 = rVarX;
            }
            eVar6 = eVar4;
            function5 = function3E;
            w3VarC = mVarA2.C();
            if (w3VarC != null) {
                w3VarC.a(new Function2() { // from class: l1.k
                    public final Object invoke(Object obj, Object obj2) {
                        return p.o(z5, function0, eVar5, rVar2, eVar6, function5, function4, i6, i7, (p008n1.m) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i8 |= 24576;
        eVar4 = eVar2;
        i11 = i7 & 32;
        if (i11 != 0) {
            if ((196608 & i6) == 0) {
                function3E = function3;
                if (mVarA2.P(function3E)) {
                    i12 = 131072;
                } else {
                    i12 = 65536;
                }
                i8 |= i12;
            }
            if ((i7 & 64) != 0) {
                i8 |= 1572864;
            } else if ((i6 & 1572864) == 0) {
                if (mVarA2.P(function4)) {
                    i13 = 1048576;
                } else {
                    i13 = 524288;
                }
                i8 |= i13;
            }
            if ((599187 & i8) != 599186) {
                z6 = true;
            } else {
                z6 = false;
            }
            if (mVarA2.e(z6, i8 & 1)) {
                mVarA2.Q();
                if ((i6 & 1) != 0) {
                    if (i15 != 0) {
                        eVar3 = androidx.compose.ui.e.INSTANCE;
                    }
                    if ((i7 & 8) != 0) {
                        rVarX = x(mVarA2, 0);
                        i8 &= -7169;
                    }
                    if (i9 != 0) {
                        eVarO = b2.e.INSTANCE.o();
                    } else {
                        eVarO = eVar4;
                    }
                    if (i11 != 0) {
                        function3E = v1.v.e(1028036671, true, new a(rVarX, z5), mVarA2, 54);
                    }
                    i14 = i8;
                    eVar7 = eVar3;
                    rVar3 = rVarX;
                    eVar4 = eVarO;
                } else {
                    if (i15 != 0) {
                        eVar3 = androidx.compose.ui.e.INSTANCE;
                    }
                    if ((i7 & 8) != 0) {
                        rVarX = x(mVarA2, 0);
                        i8 &= -7169;
                    }
                    if (i9 != 0) {
                        eVarO = b2.e.INSTANCE.o();
                    } else {
                        eVarO = eVar4;
                    }
                    if (i11 != 0) {
                        function3E = v1.v.e(1028036671, true, new a(rVarX, z5), mVarA2, 54);
                    }
                    i14 = i8;
                    eVar7 = eVar3;
                    rVar3 = rVarX;
                    eVar4 = eVarO;
                }
                mVarA2.H();
                if (w.P()) {
                    w.Y(-532332839, i14, -1, "androidx.compose.material3.pulltorefresh.PullToRefreshBox (PullToRefresh.kt:133)");
                }
                androidx.compose.ui.e eVarW7 = w(eVar7, z5, rVar3, false, 0.0f, function1, 12, null);
                x2.d0 d0VarI7 = androidx.compose.foundation.layout.q.i(eVar4, false);
                iA = p008n1.h.a(mVarA2, 0);
                i0 i0VarF7 = mVarA2.f();
                androidx.compose.ui.e eVarE7 = androidx.compose.ui.c.e(mVarA2, eVarW7);
                z2.g.Companion companion7 = z2.g.INSTANCE;
                function0A = companion7.a();
                if (mVarA2.B() == null) {
                    p008n1.h.d();
                }
                mVarA2.k();
                if (mVarA2.getInserting()) {
                    mVarA2.T(function0A);
                } else {
                    mVarA2.g();
                }
                mVarA = z4.a(mVarA2);
                z4.b(mVarA, d0VarI7, companion7.e());
                z4.b(mVarA, i0VarF7, companion7.g());
                function2B = companion7.b();
                if (mVarA.getInserting()) {
                    mVarA.G(Integer.valueOf(iA));
                    mVarA.c(Integer.valueOf(iA), function2B);
                } else {
                    mVarA.G(Integer.valueOf(iA));
                    mVarA.c(Integer.valueOf(iA), function2B);
                }
                z4.b(mVarA, eVarE7, companion7.f());
                androidx.compose.foundation.layout.w wVar7 = androidx.compose.foundation.layout.w.f3820a;
                function4.invoke(wVar7, mVarA2, Integer.valueOf(((i14 >> 15) & 112) | 6));
                function3E.invoke(wVar7, mVarA2, Integer.valueOf(((i14 >> 12) & 112) | 6));
                mVarA2.i();
                if (w.P()) {
                    w.X();
                }
                eVar5 = eVar7;
                rVar2 = rVar3;
            } else {
                mVarA2.n();
                eVar5 = eVar3;
                rVar2 = rVarX;
            }
            eVar6 = eVar4;
            function5 = function3E;
            w3VarC = mVarA2.C();
            if (w3VarC != null) {
                w3VarC.a(new Function2() { // from class: l1.k
                    public final Object invoke(Object obj, Object obj2) {
                        return p.o(z5, function0, eVar5, rVar2, eVar6, function5, function4, i6, i7, (p008n1.m) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i8 |= 196608;
        function3E = function3;
        if ((i7 & 64) != 0) {
            i8 |= 1572864;
        } else if ((i6 & 1572864) == 0) {
            if (mVarA2.P(function4)) {
                i13 = 1048576;
            } else {
                i13 = 524288;
            }
            i8 |= i13;
        }
        if ((599187 & i8) != 599186) {
            z6 = true;
        } else {
            z6 = false;
        }
        if (mVarA2.e(z6, i8 & 1)) {
            mVarA2.Q();
            if ((i6 & 1) != 0) {
                if (i15 != 0) {
                    eVar3 = androidx.compose.ui.e.INSTANCE;
                }
                if ((i7 & 8) != 0) {
                    rVarX = x(mVarA2, 0);
                    i8 &= -7169;
                }
                if (i9 != 0) {
                    eVarO = b2.e.INSTANCE.o();
                } else {
                    eVarO = eVar4;
                }
                if (i11 != 0) {
                    function3E = v1.v.e(1028036671, true, new a(rVarX, z5), mVarA2, 54);
                }
                i14 = i8;
                eVar7 = eVar3;
                rVar3 = rVarX;
                eVar4 = eVarO;
            } else {
                if (i15 != 0) {
                    eVar3 = androidx.compose.ui.e.INSTANCE;
                }
                if ((i7 & 8) != 0) {
                    rVarX = x(mVarA2, 0);
                    i8 &= -7169;
                }
                if (i9 != 0) {
                    eVarO = b2.e.INSTANCE.o();
                } else {
                    eVarO = eVar4;
                }
                if (i11 != 0) {
                    function3E = v1.v.e(1028036671, true, new a(rVarX, z5), mVarA2, 54);
                }
                i14 = i8;
                eVar7 = eVar3;
                rVar3 = rVarX;
                eVar4 = eVarO;
            }
            mVarA2.H();
            if (w.P()) {
                w.Y(-532332839, i14, -1, "androidx.compose.material3.pulltorefresh.PullToRefreshBox (PullToRefresh.kt:133)");
            }
            androidx.compose.ui.e eVarW8 = w(eVar7, z5, rVar3, false, 0.0f, function1, 12, null);
            x2.d0 d0VarI8 = androidx.compose.foundation.layout.q.i(eVar4, false);
            iA = p008n1.h.a(mVarA2, 0);
            i0 i0VarF8 = mVarA2.f();
            androidx.compose.ui.e eVarE8 = androidx.compose.ui.c.e(mVarA2, eVarW8);
            z2.g.Companion companion8 = z2.g.INSTANCE;
            function0A = companion8.a();
            if (mVarA2.B() == null) {
                p008n1.h.d();
            }
            mVarA2.k();
            if (mVarA2.getInserting()) {
                mVarA2.T(function0A);
            } else {
                mVarA2.g();
            }
            mVarA = z4.a(mVarA2);
            z4.b(mVarA, d0VarI8, companion8.e());
            z4.b(mVarA, i0VarF8, companion8.g());
            function2B = companion8.b();
            if (mVarA.getInserting()) {
                mVarA.G(Integer.valueOf(iA));
                mVarA.c(Integer.valueOf(iA), function2B);
            } else {
                mVarA.G(Integer.valueOf(iA));
                mVarA.c(Integer.valueOf(iA), function2B);
            }
            z4.b(mVarA, eVarE8, companion8.f());
            androidx.compose.foundation.layout.w wVar8 = androidx.compose.foundation.layout.w.f3820a;
            function4.invoke(wVar8, mVarA2, Integer.valueOf(((i14 >> 15) & 112) | 6));
            function3E.invoke(wVar8, mVarA2, Integer.valueOf(((i14 >> 12) & 112) | 6));
            mVarA2.i();
            if (w.P()) {
                w.X();
            }
            eVar5 = eVar7;
            rVar2 = rVar3;
        } else {
            mVarA2.n();
            eVar5 = eVar3;
            rVar2 = rVarX;
        }
        eVar6 = eVar4;
        function5 = function3E;
        w3VarC = mVarA2.C();
        if (w3VarC != null) {
            w3VarC.a(new Function2() { // from class: l1.k
                public final Object invoke(Object obj, Object obj2) {
                    return p.o(z5, function0, eVar5, rVar2, eVar6, function5, function4, i6, i7, (p008n1.m) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit o(boolean z5, Function0 function0, androidx.compose.ui.e eVar, r rVar, b2.e eVar2, Function3 function3, Function3 function4, int i6, int i7, p008n1.m mVar, int i8) {
        n(z5, function0, eVar, rVar, eVar2, function3, function4, mVar, b3.a(i6 | 1), i7);
        return Unit.INSTANCE;
    }

    private static final void r(j2.f fVar, androidx.compose.ui.graphics.k1 k1Var, h2.g gVar, long j6, float f6, l1.a aVar, float f7) {
        k1Var.reset();
        k1Var.m(0.0f, 0.0f);
        float f8 = f18016e;
        k1Var.o((fVar.T1(f8) * aVar.getScale()) / 2, fVar.T1(f18017f) * aVar.getScale());
        k1Var.o(fVar.T1(f8) * aVar.getScale(), 0.0f);
        float fMin = ((Math.min(gVar.getRight() - gVar.getLeft(), gVar.getBottom() - gVar.getTop()) / 2.0f) + Float.intBitsToFloat((int) (gVar.g() >> 32))) - ((fVar.T1(f8) * aVar.getScale()) / 2.0f);
        k1Var.g(h2.e.e((((long) Float.floatToRawIntBits(Float.intBitsToFloat((int) (gVar.g() & 4294967295L)) - fVar.T1(f7))) & 4294967295L) | (Float.floatToRawIntBits(fMin) << 32)));
        float endAngle = aVar.getEndAngle() - fVar.T1(f7);
        long jI0 = fVar.I0();
        j2.d drawContext = fVar.getDrawContext();
        long jB = drawContext.b();
        drawContext.d().u();
        try {
            drawContext.getTransform().h(endAngle, jI0);
            j2.f.f1(fVar, k1Var, j6, f6, new Stroke(fVar.T1(f7), 0.0f, 0, 0, null, 30, null), null, 0, 48, null);
        } finally {
            drawContext.d().o();
            drawContext.e(jB);
        }
    }

    private static final void s(j2.f fVar, long j6, float f6, l1.a aVar, h2.g gVar, float f7) {
        j2.f.B0(fVar, j6, aVar.getStartAngle(), aVar.getEndAngle() - aVar.getStartAngle(), false, gVar.m(), gVar.k(), f6, new Stroke(fVar.T1(f7), 0.0f, z1.INSTANCE.a(), 0, null, 26, null), null, 0, 768, null);
    }

    public static final float t() {
        return f18015d;
    }

    public static final float u() {
        return f18014c;
    }

    @NotNull
    public static final androidx.compose.ui.e v(@NotNull androidx.compose.ui.e eVar, boolean z5, @NotNull r rVar, boolean z6, float f6, @NotNull Function0<Unit> function0) {
        return eVar.then(new PullToRefreshElement(z5, function0, z6, rVar, f6, null));
    }

    public static /* synthetic */ androidx.compose.ui.e w(androidx.compose.ui.e eVar, boolean z5, r rVar, boolean z6, float f6, Function0 function0, int i6, Object obj) {
        if ((i6 & 4) != 0) {
            z6 = true;
        }
        boolean z7 = z6;
        if ((i6 & 8) != 0) {
            f6 = i.f17982a.q();
        }
        return v(eVar, z5, rVar, z7, f6, function0);
    }

    @NotNull
    public static final r x(@Nullable p008n1.m mVar, int i6) {
        if (w.P()) {
            w.Y(318623070, i6, -1, "androidx.compose.material3.pulltorefresh.rememberPullToRefreshState (PullToRefresh.kt:585)");
        }
        Object[] objArr = new Object[0];
        z<u, Float> zVarA = u.INSTANCE.a();
        Object objN = mVar.N();
        if (objN == p008n1.m.INSTANCE.a()) {
            objN = new Function0() { // from class: l1.j
                public final Object invoke() {
                    return p.y();
                }
            };
            mVar.G(objN);
        }
        u uVar = (u) x1.h.i(objArr, zVarA, (Function0) objN, mVar, 384);
        if (w.P()) {
            w.X();
        }
        return uVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final u y() {
        return new u();
    }
}
