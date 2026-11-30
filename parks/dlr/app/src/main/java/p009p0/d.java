package p009p0;

import androidx.compose.foundation.layout.i3;
import androidx.compose.foundation.layout.l3;
import androidx.compose.foundation.layout.q;
import androidx.compose.ui.c;
import androidx.compose.ui.e;
import androidx.compose.ui.graphics.j0;
import androidx.compose.ui.graphics.z0;
import b1.SelectionColors;
import b1.SelectionHandleInfo;
import b1.o0;
import b1.q0;
import b1.q2;
import b1.r;
import f2.d;
import f2.i;
import j2.f;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p002g3.g0;
import p002g3.u;
import p008n1.b3;
import p008n1.h;
import p008n1.i0;
import p008n1.m;
import p008n1.w;
import p008n1.w3;
import p008n1.z4;
import v1.v;
import x2.d0;
import x3.k;
import z2.g;

/* JADX INFO: loaded from: dlr-dex\classes.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\t\u001a)\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u0004H\u0001¢\u0006\u0004\b\u0007\u0010\b\u001a\u0019\u0010\t\u001a\u00020\u00062\b\b\u0002\u0010\u0003\u001a\u00020\u0002H\u0003¢\u0006\u0004\b\t\u0010\n\u001a\u0013\u0010\u000b\u001a\u00020\u0002*\u00020\u0002H\u0002¢\u0006\u0004\b\u000b\u0010\f\"\u001a\u0010\u0012\u001a\u00020\r8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011\"\u001a\u0010\u0015\u001a\u00020\r8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0013\u0010\u000f\u001a\u0004\b\u0014\u0010\u0011¨\u0006\u0016"}, d2 = {"Lb1/r;", "offsetProvider", "Landroidx/compose/ui/e;", "modifier", "Lx3/k;", "minTouchTargetSize", "", "d", "(Lb1/r;Landroidx/compose/ui/e;JLn1/m;II)V", "g", "(Landroidx/compose/ui/e;Ln1/m;II)V", "j", "(Landroidx/compose/ui/e;)Landroidx/compose/ui/e;", "Lx3/h;", "a", "F", "getCursorHandleHeight", "()F", "CursorHandleHeight", "b", "getCursorHandleWidth", "CursorHandleWidth", "foundation_release"}, k = 2, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nAndroidCursorHandle.android.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AndroidCursorHandle.android.kt\nandroidx/compose/foundation/text/AndroidCursorHandle_androidKt\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 3 Dp.kt\nandroidx/compose/ui/unit/DpKt\n+ 4 Dp.kt\nandroidx/compose/ui/unit/Dp\n*L\n1#1,107:1\n1282#2,6:108\n113#3:114\n66#4:115\n58#4:116\n*S KotlinDebug\n*F\n+ 1 AndroidCursorHandle.android.kt\nandroidx/compose/foundation/text/AndroidCursorHandle_androidKt\n*L\n54#1:108,6\n44#1:114\n45#1:115\n45#1:116\n*E\n"})
public final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final float f20498a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final float f20499b;

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nAndroidCursorHandle.android.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AndroidCursorHandle.android.kt\nandroidx/compose/foundation/text/AndroidCursorHandle_androidKt$CursorHandle$1\n+ 2 Dp.kt\nandroidx/compose/ui/unit/DpKt\n+ 3 Box.kt\nandroidx/compose/foundation/layout/BoxKt\n+ 4 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 5 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 6 Composer.kt\nandroidx/compose/runtime/Updater\n*L\n1#1,107:1\n363#2:108\n70#3:109\n68#3,8:110\n77#3:148\n80#4,6:118\n87#4,3:133\n90#4,2:142\n94#4:147\n391#5,9:124\n400#5,3:144\n4360#6,6:136\n*S KotlinDebug\n*F\n+ 1 AndroidCursorHandle.android.kt\nandroidx/compose/foundation/text/AndroidCursorHandle_androidKt$CursorHandle$1\n*L\n64#1:108\n65#1:109\n65#1:110,8\n65#1:148\n65#1:118,6\n65#1:133,3\n65#1:142,2\n65#1:147\n65#1:124,9\n65#1:144,3\n65#1:136,6\n*E\n"})
    static final class a implements Function2<m, Integer, Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ long f20500a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ e f20501b;

        a(long j6, e eVar) {
            this.f20500a = j6;
            this.f20501b = eVar;
        }

        public final void a(m mVar, int i6) {
            if (!mVar.e((i6 & 3) != 2, i6 & 1)) {
                mVar.n();
                return;
            }
            if (w.P()) {
                w.Y(-1653527038, i6, -1, "androidx.compose.foundation.text.CursorHandle.<anonymous> (AndroidCursorHandle.android.kt:63)");
            }
            if (this.f20500a != 9205357640488583168L) {
                mVar.s(-1244013944);
                e eVarP = i3.p(this.f20501b, k.j(this.f20500a), k.i(this.f20500a), 0.0f, 0.0f, 12, null);
                d0 d0VarI = q.i(b2.e.INSTANCE.m(), false);
                int iHashCode = Long.hashCode(h.b(mVar, 0));
                i0 i0VarF = mVar.f();
                e eVarE = c.e(mVar, eVarP);
                g.Companion companion = g.INSTANCE;
                Function0<g> function0A = companion.a();
                if (mVar.B() == null) {
                    h.d();
                }
                mVar.k();
                if (mVar.getInserting()) {
                    mVar.T(function0A);
                } else {
                    mVar.g();
                }
                m mVarA = z4.a(mVar);
                z4.b(mVarA, d0VarI, companion.e());
                z4.b(mVarA, i0VarF, companion.g());
                Function2<g, Integer, Unit> function2B = companion.b();
                if (mVarA.getInserting() || !Intrinsics.areEqual(mVarA.N(), Integer.valueOf(iHashCode))) {
                    mVarA.G(Integer.valueOf(iHashCode));
                    mVarA.c(Integer.valueOf(iHashCode), function2B);
                }
                z4.b(mVarA, eVarE, companion.f());
                androidx.compose.foundation.layout.w wVar = androidx.compose.foundation.layout.w.f3820a;
                d.g(null, mVar, 0, 1);
                mVar.i();
                mVar.q();
            } else {
                mVar.s(-1243644858);
                d.g(this.f20501b, mVar, 0, 0);
                mVar.q();
            }
            if (w.P()) {
                w.X();
            }
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            a((m) obj, ((Number) obj2).intValue());
            return Unit.INSTANCE;
        }
    }

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nAndroidCursorHandle.android.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AndroidCursorHandle.android.kt\nandroidx/compose/foundation/text/AndroidCursorHandle_androidKt$drawCursorHandle$1\n+ 2 CompositionLocal.kt\nandroidx/compose/runtime/CompositionLocal\n+ 3 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 4 DrawScope.kt\nandroidx/compose/ui/graphics/drawscope/DrawScopeKt\n+ 5 Size.kt\nandroidx/compose/ui/geometry/Size\n+ 6 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n+ 7 InlineClassHelper.jvm.kt\nandroidx/compose/ui/util/InlineClassHelper_jvmKt\n*L\n1#1,107:1\n75#2:108\n1282#3,6:109\n249#4,14:115\n57#5:129\n60#6:130\n22#7:131\n*S KotlinDebug\n*F\n+ 1 AndroidCursorHandle.android.kt\nandroidx/compose/foundation/text/AndroidCursorHandle_androidKt$drawCursorHandle$1\n*L\n88#1:108\n90#1:109,6\n97#1:115,14\n92#1:129\n92#1:130\n92#1:131\n*E\n"})
    static final class b implements Function3<e, m, Integer, e> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final b f20502a = new b();

        b() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final i d(long j6, f2.d dVar) {
            final float fIntBitsToFloat = Float.intBitsToFloat((int) (dVar.b() >> 32)) / 2.0f;
            final z0 z0VarL = b1.g.l(dVar, fIntBitsToFloat);
            final j0 j0VarB = j0.Companion.b(j0.INSTANCE, j6, 0, 2, null);
            return dVar.q(new Function1() { // from class: p0.f
                public final Object invoke(Object obj) {
                    return d.b.e(fIntBitsToFloat, z0VarL, j0VarB, (j2.c) obj);
                }
            });
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit e(float f6, z0 z0Var, j0 j0Var, j2.c cVar) {
            cVar.O0();
            j2.d drawContext = cVar.getDrawContext();
            long jB = drawContext.b();
            drawContext.d().u();
            try {
                j2.h transform = drawContext.getTransform();
                j2.h.i(transform, f6, 0.0f, 2, null);
                transform.h(45.0f, h2.e.INSTANCE.c());
                f.J(cVar, z0Var, 0L, 0.0f, null, j0Var, 0, 46, null);
                return Unit.INSTANCE;
            } finally {
                drawContext.d().o();
                drawContext.e(jB);
            }
        }

        public final e c(e eVar, m mVar, int i6) {
            mVar.s(-2126899193);
            if (w.P()) {
                w.Y(-2126899193, i6, -1, "androidx.compose.foundation.text.drawCursorHandle.<anonymous> (AndroidCursorHandle.android.kt:87)");
            }
            final long selectionHandleColor = ((SelectionColors) mVar.l(q2.c())).getSelectionHandleColor();
            e.Companion companion = e.INSTANCE;
            boolean zX = mVar.x(selectionHandleColor);
            Object objN = mVar.N();
            if (zX || objN == m.INSTANCE.a()) {
                objN = new Function1() { // from class: p0.e
                    public final Object invoke(Object obj) {
                        return d.b.d(selectionHandleColor, (d) obj);
                    }
                };
                mVar.G(objN);
            }
            e eVarThen = eVar.then(androidx.compose.ui.draw.b.c(companion, (Function1) objN));
            if (w.P()) {
                w.X();
            }
            mVar.q();
            return eVarThen;
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
            return c((e) obj, (m) obj2, ((Number) obj3).intValue());
        }
    }

    static {
        float fH = x3.h.h(25);
        f20498a = fH;
        f20499b = x3.h.h(x3.h.h(fH * 2.0f) / 2.4142137f);
    }

    public static final void d(@NotNull final r rVar, @NotNull final e eVar, long j6, @Nullable m mVar, final int i6, final int i7) {
        int i8;
        m mVarA = mVar.A(1776202187);
        if ((i7 & 1) != 0) {
            i8 = i6 | 6;
        } else if ((i6 & 6) == 0) {
            i8 = ((i6 & 8) == 0 ? mVarA.changed(rVar) : mVarA.P(rVar) ? 4 : 2) | i6;
        } else {
            i8 = i6;
        }
        if ((i7 & 2) != 0) {
            i8 |= 48;
        } else if ((i6 & 48) == 0) {
            i8 |= mVarA.changed(eVar) ? 32 : 16;
        }
        if ((i6 & 384) == 0) {
            i8 |= ((i7 & 4) == 0 && mVarA.x(j6)) ? 256 : 128;
        }
        if (mVarA.e((i8 & 147) != 146, i8 & 1)) {
            mVarA.Q();
            if ((i6 & 1) != 0 && !mVarA.p()) {
                mVarA.n();
                if ((i7 & 4) != 0) {
                    i8 &= -897;
                }
            } else if ((i7 & 4) != 0) {
                j6 = k.INSTANCE.a();
                i8 &= -897;
            }
            mVarA.H();
            if (w.P()) {
                w.Y(1776202187, i8, -1, "androidx.compose.foundation.text.CursorHandle (AndroidCursorHandle.android.kt:51)");
            }
            int i9 = i8 & 14;
            boolean z5 = i9 == 4 || ((i8 & 8) != 0 && mVarA.P(rVar));
            Object objN = mVarA.N();
            if (z5 || objN == m.INSTANCE.a()) {
                objN = new Function1() { // from class: p0.a
                    public final Object invoke(Object obj) {
                        return d.e(rVar, (g0) obj);
                    }
                };
                mVarA.G(objN);
            }
            b1.g.e(rVar, b2.e.INSTANCE.m(), v.e(-1653527038, true, new a(j6, u.f(eVar, false, (Function1) objN, 1, null)), mVarA, 54), mVarA, i9 | 432);
            if (w.P()) {
                w.X();
            }
        } else {
            mVarA.n();
        }
        final long j7 = j6;
        w3 w3VarC = mVarA.C();
        if (w3VarC != null) {
            w3VarC.a(new Function2() { // from class: p0.b
                public final Object invoke(Object obj, Object obj2) {
                    return d.f(rVar, eVar, j7, i6, i7, (m) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit e(r rVar, g0 g0Var) {
        g0Var.d(q0.d(), new SelectionHandleInfo(y1.Cursor, rVar.a(), o0.Middle, true, null));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit f(r rVar, e eVar, long j6, int i6, int i7, m mVar, int i8) {
        d(rVar, eVar, j6, mVar, b3.a(i6 | 1), i7);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void g(final e eVar, m mVar, final int i6, final int i7) {
        int i8;
        m mVarA = mVar.A(694251107);
        int i9 = i7 & 1;
        if (i9 != 0) {
            i8 = i6 | 6;
        } else if ((i6 & 6) == 0) {
            i8 = (mVarA.changed(eVar) ? 4 : 2) | i6;
        } else {
            i8 = i6;
        }
        if (mVarA.e((i8 & 3) != 2, i8 & 1)) {
            if (i9 != 0) {
                eVar = e.INSTANCE;
            }
            if (w.P()) {
                w.Y(694251107, i8, -1, "androidx.compose.foundation.text.DefaultCursorHandle (AndroidCursorHandle.android.kt:82)");
            }
            l3.a(j(i3.t(eVar, f20499b, f20498a)), mVarA, 0);
            if (w.P()) {
                w.X();
            }
        } else {
            mVarA.n();
        }
        w3 w3VarC = mVarA.C();
        if (w3VarC != null) {
            w3VarC.a(new Function2() { // from class: p0.c
                public final Object invoke(Object obj, Object obj2) {
                    return d.h(eVar, i6, i7, (m) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit h(e eVar, int i6, int i7, m mVar, int i8) {
        g(eVar, mVar, b3.a(i6 | 1), i7);
        return Unit.INSTANCE;
    }

    private static final e j(e eVar) {
        return c.c(eVar, null, b.f20502a, 1, null);
    }
}
