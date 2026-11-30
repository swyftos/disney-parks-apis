package p009o0;

import a1.SelectionColors;
import a1.SelectionHandleInfo;
import a1.o0;
import a1.q0;
import a1.q2;
import a1.r;
import androidx.compose.foundation.layout.g3;
import androidx.compose.foundation.layout.j3;
import androidx.compose.foundation.layout.p;
import androidx.compose.foundation.layout.v;
import androidx.compose.runtime.Composer;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.c;
import androidx.compose.ui.graphics.j0;
import androidx.compose.ui.graphics.z0;
import c2.d;
import c2.i;
import g2.f;
import g2.h;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import p004d3.f0;
import p004d3.u;
import p008k1.c0;
import p008k1.d3;
import p008k1.g;
import p008k1.k2;
import p008k1.q3;
import u2.d0;
import u3.k;
import y1.e;

/* JADX INFO: loaded from: hkdl-dex\classes.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\t\u001a)\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u0004H\u0001¢\u0006\u0004\b\u0007\u0010\b\u001a\u0019\u0010\t\u001a\u00020\u00062\b\b\u0002\u0010\u0003\u001a\u00020\u0002H\u0003¢\u0006\u0004\b\t\u0010\n\u001a\u0013\u0010\u000b\u001a\u00020\u0002*\u00020\u0002H\u0002¢\u0006\u0004\b\u000b\u0010\f\"\u001a\u0010\u0012\u001a\u00020\r8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011\"\u001a\u0010\u0015\u001a\u00020\r8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0013\u0010\u000f\u001a\u0004\b\u0014\u0010\u0011¨\u0006\u0016"}, d2 = {"La1/r;", "offsetProvider", "Landroidx/compose/ui/Modifier;", "modifier", "Lu3/k;", "minTouchTargetSize", "", "d", "(La1/r;Landroidx/compose/ui/Modifier;JLandroidx/compose/runtime/Composer;II)V", "g", "(Landroidx/compose/ui/Modifier;Landroidx/compose/runtime/Composer;II)V", "j", "(Landroidx/compose/ui/Modifier;)Landroidx/compose/ui/Modifier;", "Lu3/h;", "a", "F", "getCursorHandleHeight", "()F", "CursorHandleHeight", "b", "getCursorHandleWidth", "CursorHandleWidth", "foundation_release"}, k = 2, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nAndroidCursorHandle.android.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AndroidCursorHandle.android.kt\nandroidx/compose/foundation/text/AndroidCursorHandle_androidKt\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 3 Dp.kt\nandroidx/compose/ui/unit/DpKt\n+ 4 Dp.kt\nandroidx/compose/ui/unit/Dp\n*L\n1#1,107:1\n1282#2,6:108\n113#3:114\n66#4:115\n58#4:116\n*S KotlinDebug\n*F\n+ 1 AndroidCursorHandle.android.kt\nandroidx/compose/foundation/text/AndroidCursorHandle_androidKt\n*L\n54#1:108,6\n44#1:114\n45#1:115\n45#1:116\n*E\n"})
public final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final float f19989a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final float f19990b;

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nAndroidCursorHandle.android.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AndroidCursorHandle.android.kt\nandroidx/compose/foundation/text/AndroidCursorHandle_androidKt$CursorHandle$1\n+ 2 Dp.kt\nandroidx/compose/ui/unit/DpKt\n+ 3 Box.kt\nandroidx/compose/foundation/layout/BoxKt\n+ 4 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 5 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 6 Composer.kt\nandroidx/compose/runtime/Updater\n*L\n1#1,107:1\n363#2:108\n70#3:109\n68#3,8:110\n77#3:148\n80#4,6:118\n87#4,3:133\n90#4,2:142\n94#4:147\n391#5,9:124\n400#5,3:144\n4360#6,6:136\n*S KotlinDebug\n*F\n+ 1 AndroidCursorHandle.android.kt\nandroidx/compose/foundation/text/AndroidCursorHandle_androidKt$CursorHandle$1\n*L\n64#1:108\n65#1:109\n65#1:110,8\n65#1:148\n65#1:118,6\n65#1:133,3\n65#1:142,2\n65#1:147\n65#1:124,9\n65#1:144,3\n65#1:136,6\n*E\n"})
    static final class a implements Function2<Composer, Integer, Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ long f19991a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ Modifier f19992b;

        a(long j6, Modifier modifier) {
            this.f19991a = j6;
            this.f19992b = modifier;
        }

        public final void a(Composer composer, int i6) {
            if (!composer.g((i6 & 3) != 2, i6 & 1)) {
                composer.r();
                return;
            }
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.Y(-1653527038, i6, -1, "androidx.compose.foundation.text.CursorHandle.<anonymous> (AndroidCursorHandle.android.kt:63)");
            }
            if (this.f19991a != 9205357640488583168L) {
                composer.v(-1244013944);
                Modifier modifierP = g3.p(this.f19992b, k.h(this.f19991a), k.g(this.f19991a), 0.0f, 0.0f, 12, null);
                d0 d0VarI = p.i(e.INSTANCE.m(), false);
                int iHashCode = Long.hashCode(g.b(composer, 0));
                c0 c0VarI = composer.i();
                Modifier modifierE = c.e(composer, modifierP);
                w2.g.Companion companion = w2.g.INSTANCE;
                Function0<w2.g> function0A = companion.a();
                if (composer.E() == null) {
                    g.d();
                }
                composer.n();
                if (composer.getInserting()) {
                    composer.V(function0A);
                } else {
                    composer.j();
                }
                Composer composerA = q3.a(composer);
                q3.b(composerA, d0VarI, companion.e());
                q3.b(composerA, c0VarI, companion.g());
                Function2<w2.g, Integer, Unit> function2B = companion.b();
                if (composerA.getInserting() || !Intrinsics.areEqual(composerA.O(), Integer.valueOf(iHashCode))) {
                    composerA.I(Integer.valueOf(iHashCode));
                    composerA.e(Integer.valueOf(iHashCode), function2B);
                }
                q3.b(composerA, modifierE, companion.f());
                v vVar = v.f3649a;
                d.g(null, composer, 0, 1);
                composer.l();
                composer.t();
            } else {
                composer.v(-1243644858);
                d.g(this.f19992b, composer, 0, 0);
                composer.t();
            }
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.X();
            }
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            a((Composer) obj, ((Number) obj2).intValue());
            return Unit.INSTANCE;
        }
    }

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nAndroidCursorHandle.android.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AndroidCursorHandle.android.kt\nandroidx/compose/foundation/text/AndroidCursorHandle_androidKt$drawCursorHandle$1\n+ 2 CompositionLocal.kt\nandroidx/compose/runtime/CompositionLocal\n+ 3 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 4 DrawScope.kt\nandroidx/compose/ui/graphics/drawscope/DrawScopeKt\n+ 5 Size.kt\nandroidx/compose/ui/geometry/Size\n+ 6 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n+ 7 InlineClassHelper.jvm.kt\nandroidx/compose/ui/util/InlineClassHelper_jvmKt\n*L\n1#1,107:1\n75#2:108\n1282#3,6:109\n249#4,14:115\n57#5:129\n60#6:130\n22#7:131\n*S KotlinDebug\n*F\n+ 1 AndroidCursorHandle.android.kt\nandroidx/compose/foundation/text/AndroidCursorHandle_androidKt$drawCursorHandle$1\n*L\n88#1:108\n90#1:109,6\n97#1:115,14\n92#1:129\n92#1:130\n92#1:131\n*E\n"})
    static final class b implements Function3<Modifier, Composer, Integer, Modifier> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final b f19993a = new b();

        b() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final i d(long j6, c2.d dVar) {
            final float fIntBitsToFloat = Float.intBitsToFloat((int) (dVar.b() >> 32)) / 2.0f;
            final z0 z0VarL = a1.g.l(dVar, fIntBitsToFloat);
            final j0 j0VarB = j0.Companion.b(j0.INSTANCE, j6, 0, 2, null);
            return dVar.q(new Function1() { // from class: o0.f
                public final Object invoke(Object obj) {
                    return d.b.e(fIntBitsToFloat, z0VarL, j0VarB, (g2.c) obj);
                }
            });
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit e(float f6, z0 z0Var, j0 j0Var, g2.c cVar) {
            cVar.M0();
            g2.d drawContext = cVar.getDrawContext();
            long jB = drawContext.b();
            drawContext.e().u();
            try {
                h transform = drawContext.getTransform();
                h.k(transform, f6, 0.0f, 2, null);
                transform.g(45.0f, e2.e.INSTANCE.c());
                f.f2(cVar, z0Var, 0L, 0.0f, null, j0Var, 0, 46, null);
                return Unit.INSTANCE;
            } finally {
                drawContext.e().n();
                drawContext.f(jB);
            }
        }

        public final Modifier c(Modifier modifier, Composer composer, int i6) {
            composer.v(-2126899193);
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.Y(-2126899193, i6, -1, "androidx.compose.foundation.text.drawCursorHandle.<anonymous> (AndroidCursorHandle.android.kt:87)");
            }
            final long selectionHandleColor = ((SelectionColors) composer.p(q2.c())).getSelectionHandleColor();
            Modifier.Companion companion = Modifier.INSTANCE;
            boolean zA = composer.A(selectionHandleColor);
            Object objO = composer.O();
            if (zA || objO == Composer.INSTANCE.a()) {
                objO = new Function1() { // from class: o0.e
                    public final Object invoke(Object obj) {
                        return d.b.d(selectionHandleColor, (d) obj);
                    }
                };
                composer.I(objO);
            }
            Modifier modifierThen = modifier.then(androidx.compose.ui.draw.b.c(companion, (Function1) objO));
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.X();
            }
            composer.t();
            return modifierThen;
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
            return c((Modifier) obj, (Composer) obj2, ((Number) obj3).intValue());
        }
    }

    static {
        float fH = u3.h.h(25);
        f19989a = fH;
        f19990b = u3.h.h(u3.h.h(fH * 2.0f) / 2.4142137f);
    }

    public static final void d(final r rVar, final Modifier modifier, long j6, Composer composer, final int i6, final int i7) {
        int i8;
        Composer composerD = composer.D(1776202187);
        if ((i7 & 1) != 0) {
            i8 = i6 | 6;
        } else if ((i6 & 6) == 0) {
            i8 = ((i6 & 8) == 0 ? composerD.changed(rVar) : composerD.R(rVar) ? 4 : 2) | i6;
        } else {
            i8 = i6;
        }
        if ((i7 & 2) != 0) {
            i8 |= 48;
        } else if ((i6 & 48) == 0) {
            i8 |= composerD.changed(modifier) ? 32 : 16;
        }
        if ((i6 & 384) == 0) {
            i8 |= ((i7 & 4) == 0 && composerD.A(j6)) ? 256 : 128;
        }
        if (composerD.g((i8 & 147) != 146, i8 & 1)) {
            composerD.S();
            if ((i6 & 1) != 0 && !composerD.s()) {
                composerD.r();
                if ((i7 & 4) != 0) {
                    i8 &= -897;
                }
            } else if ((i7 & 4) != 0) {
                j6 = k.INSTANCE.a();
                i8 &= -897;
            }
            composerD.J();
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.Y(1776202187, i8, -1, "androidx.compose.foundation.text.CursorHandle (AndroidCursorHandle.android.kt:51)");
            }
            int i9 = i8 & 14;
            boolean z6 = i9 == 4 || ((i8 & 8) != 0 && composerD.R(rVar));
            Object objO = composerD.O();
            if (z6 || objO == Composer.INSTANCE.a()) {
                objO = new Function1() { // from class: o0.a
                    public final Object invoke(Object obj) {
                        return d.e(rVar, (f0) obj);
                    }
                };
                composerD.I(objO);
            }
            a1.g.e(rVar, e.INSTANCE.m(), s1.v.e(-1653527038, true, new a(j6, u.f(modifier, false, (Function1) objO, 1, null)), composerD, 54), composerD, i9 | 432);
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.X();
            }
        } else {
            composerD.r();
        }
        final long j7 = j6;
        d3 d3VarF = composerD.F();
        if (d3VarF != null) {
            d3VarF.a(new Function2() { // from class: o0.b
                public final Object invoke(Object obj, Object obj2) {
                    return d.f(rVar, modifier, j7, i6, i7, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit e(r rVar, f0 f0Var) {
        f0Var.c(q0.d(), new SelectionHandleInfo(y1.Cursor, rVar.a(), o0.Middle, true, null));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit f(r rVar, Modifier modifier, long j6, int i6, int i7, Composer composer, int i8) {
        d(rVar, modifier, j6, composer, k2.a(i6 | 1), i7);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void g(final Modifier modifier, Composer composer, final int i6, final int i7) {
        int i8;
        Composer composerD = composer.D(694251107);
        int i9 = i7 & 1;
        if (i9 != 0) {
            i8 = i6 | 6;
        } else if ((i6 & 6) == 0) {
            i8 = (composerD.changed(modifier) ? 4 : 2) | i6;
        } else {
            i8 = i6;
        }
        if (composerD.g((i8 & 3) != 2, i8 & 1)) {
            if (i9 != 0) {
                modifier = Modifier.INSTANCE;
            }
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.Y(694251107, i8, -1, "androidx.compose.foundation.text.DefaultCursorHandle (AndroidCursorHandle.android.kt:82)");
            }
            j3.a(j(g3.t(modifier, f19990b, f19989a)), composerD, 0);
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.X();
            }
        } else {
            composerD.r();
        }
        d3 d3VarF = composerD.F();
        if (d3VarF != null) {
            d3VarF.a(new Function2() { // from class: o0.c
                public final Object invoke(Object obj, Object obj2) {
                    return d.h(modifier, i6, i7, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit h(Modifier modifier, int i6, int i7, Composer composer, int i8) {
        g(modifier, composer, k2.a(i6 | 1), i7);
        return Unit.INSTANCE;
    }

    private static final Modifier j(Modifier modifier) {
        return c.c(modifier, null, b.f19993a, 1, null);
    }
}
