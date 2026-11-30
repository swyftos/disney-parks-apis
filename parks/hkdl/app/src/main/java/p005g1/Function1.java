package p005g1;

import androidx.compose.foundation.layout.b3;
import androidx.compose.foundation.layout.e3;
import androidx.compose.foundation.layout.f3;
import androidx.compose.foundation.layout.g3;
import androidx.compose.foundation.layout.o2;
import androidx.compose.foundation.layout.p;
import androidx.compose.foundation.layout.u;
import androidx.compose.runtime.Composer;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.c;
import androidx.compose.ui.graphics.x1;
import androidx.compose.ui.layout.d;
import androidx.compose.ui.layout.i;
import androidx.compose.ui.layout.i0;
import androidx.compose.ui.layout.j;
import androidx.compose.ui.layout.m;
import androidx.compose.ui.layout.v;
import com.baidu.location.LocationConst;
import h1.z1;
import j1.g;
import java.util.List;
import kotlin.KotlinNothingValueException;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import p008k1.d3;
import p008k1.k2;
import p008k1.q3;
import u2.c0;
import u2.d0;
import u2.e0;
import u2.t0;
import u3.b;
import u3.h;
import y1.e;

/* JADX INFO: renamed from: g1.g0, reason: from Kotlin metadata */
/* JADX INFO: loaded from: hkdl-dex\classes.dex */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\u001aK\u0010\b\u001a\u00020\u00022\u0017\u0010\u0004\u001a\u0013\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00020\u0000¢\u0006\u0002\b\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00052\u0017\u0010\u0007\u001a\u0013\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00020\u0000¢\u0006\u0002\b\u0003H\u0007¢\u0006\u0004\b\b\u0010\t\u001aJ\u0010\u000e\u001a\u00020\u00022\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\u000b\u001a\u00020\n2\b\b\u0002\u0010\f\u001a\u00020\n2\u001b\b\u0002\u0010\u0007\u001a\u0015\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u0000¢\u0006\u0002\b\u0003H\u0007¢\u0006\u0004\b\u000e\u0010\u000f\u001a\u0013\u0010\u0010\u001a\u00020\u0005*\u00020\u0005H\u0000¢\u0006\u0004\b\u0010\u0010\u0011\"\u001a\u0010\u0017\u001a\u00020\u00128\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016\"\u001a\u0010\u001a\u001a\u00020\u00128\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0018\u0010\u0014\u001a\u0004\b\u0019\u0010\u0016\"\u001a\u0010\u001d\u001a\u00020\u00128\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u001b\u0010\u0014\u001a\u0004\b\u001c\u0010\u0016\"\u001a\u0010 \u001a\u00020\u00128\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u001e\u0010\u0014\u001a\u0004\b\u001f\u0010\u0016\"\u001a\u0010&\u001a\u00020!8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\"\u0010#\u001a\u0004\b$\u0010%\"\u001a\u0010+\u001a\u00020'8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u000e\u0010(\u001a\u0004\b)\u0010*¨\u0006,"}, d2 = {"Lkotlin/Function1;", "Landroidx/compose/foundation/layout/u;", "", "Lkotlin/ExtensionFunctionType;", "badge", "Landroidx/compose/ui/Modifier;", "modifier", "content", "h", "(Lkotlin/jvm/functions/Function3;Landroidx/compose/ui/Modifier;Lkotlin/jvm/functions/Function3;Landroidx/compose/runtime/Composer;II)V", "Landroidx/compose/ui/graphics/i0;", "containerColor", "contentColor", "Landroidx/compose/foundation/layout/e3;", "f", "(Landroidx/compose/ui/Modifier;JJLkotlin/jvm/functions/Function3;Landroidx/compose/runtime/Composer;II)V", "j", "(Landroidx/compose/ui/Modifier;)Landroidx/compose/ui/Modifier;", "Lu3/h;", "a", "F", "getBadgeWithContentHorizontalPadding", "()F", "BadgeWithContentHorizontalPadding", "b", "q", "BadgeWithContentHorizontalOffset", "c", "r", "BadgeWithContentVerticalOffset", "d", "o", "BadgeOffset", "Landroidx/compose/ui/layout/d;", "e", "Landroidx/compose/ui/layout/d;", "p", "()Landroidx/compose/ui/layout/d;", "BadgeTopRuler", "Landroidx/compose/ui/layout/i0;", "Landroidx/compose/ui/layout/i0;", "n", "()Landroidx/compose/ui/layout/i0;", "BadgeEndRuler", "material3"}, k = 2, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nBadge.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Badge.kt\nandroidx/compose/material3/BadgeKt\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 3 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 4 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 5 Composer.kt\nandroidx/compose/runtime/Updater\n+ 6 Box.kt\nandroidx/compose/foundation/layout/BoxKt\n+ 7 Row.kt\nandroidx/compose/foundation/layout/RowKt\n+ 8 IntSize.kt\nandroidx/compose/ui/unit/IntSize\n+ 9 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n+ 10 Dp.kt\nandroidx/compose/ui/unit/DpKt\n*L\n1#1,235:1\n1282#2,6:236\n79#3,6:242\n86#3,3:257\n89#3,2:266\n79#3,6:278\n86#3,3:293\n89#3,2:302\n93#3:307\n79#3,6:319\n86#3,3:334\n89#3,2:343\n93#3:348\n93#3:352\n79#3,6:359\n86#3,3:374\n89#3,2:383\n93#3:388\n347#4,9:248\n356#4:268\n347#4,9:284\n356#4,3:304\n347#4,9:325\n356#4,3:345\n357#4,2:350\n347#4,9:365\n356#4,3:385\n4206#5,6:260\n4206#5,6:296\n4206#5,6:337\n4206#5,6:377\n70#6:269\n68#6,8:270\n77#6:308\n70#6:309\n67#6,9:310\n77#6:349\n99#7,6:353\n106#7:389\n54#8:390\n85#9:391\n113#10:392\n113#10:393\n113#10:394\n113#10:395\n*S KotlinDebug\n*F\n+ 1 Badge.kt\nandroidx/compose/material3/BadgeKt\n*L\n79#1:236,6\n69#1:242,6\n69#1:257,3\n69#1:266,2\n72#1:278,6\n72#1:293,3\n72#1:302,2\n72#1:307\n77#1:319,6\n77#1:334,3\n77#1:343,2\n77#1:348\n69#1:352\n166#1:359,6\n166#1:374,3\n166#1:383,2\n166#1:388\n69#1:248,9\n69#1:268\n72#1:284,9\n72#1:304,3\n77#1:325,9\n77#1:345,3\n69#1:350,2\n166#1:365,9\n166#1:385,3\n69#1:260,6\n72#1:296,6\n77#1:337,6\n166#1:377,6\n72#1:269\n72#1:270,8\n72#1:308\n77#1:309\n77#1:310,9\n77#1:349\n166#1:353,6\n166#1:389\n228#1:390\n228#1:391\n201#1:392\n207#1:393\n208#1:394\n214#1:395\n*E\n"})
public final class Function1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final float f13342a = h.h(4);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final float f13343b = h.h(12);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final float f13344c = h.h(14);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final float f13345d = h.h(6);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final d f13346e = new d();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final i0 f13347f = new i0();

    /* JADX INFO: renamed from: g1.g0$a */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    static final class a implements Function2<Composer, Integer, Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Function3<e3, Composer, Integer, Unit> f13348a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ e3 f13349b;

        /* JADX WARN: Multi-variable type inference failed */
        a(Function3<? super e3, ? super Composer, ? super Integer, Unit> function3, e3 e3Var) {
            this.f13348a = function3;
            this.f13349b = e3Var;
        }

        public final void a(Composer composer, int i6) {
            if (!composer.g((i6 & 3) != 2, i6 & 1)) {
                composer.r();
                return;
            }
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.Y(541712501, i6, -1, "androidx.compose.material3.Badge.<anonymous>.<anonymous> (Badge.kt:184)");
            }
            this.f13348a.invoke(this.f13349b, composer, 0);
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.X();
            }
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            a((Composer) obj, ((Number) obj2).intValue());
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: g1.g0$b */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nBadge.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Badge.kt\nandroidx/compose/material3/BadgeKt$BadgedBox$1$1\n+ 2 ListUtils.kt\nandroidx/compose/ui/util/ListUtilsKt\n*L\n1#1,235:1\n563#2,2:236\n34#2,6:238\n565#2:244\n563#2,2:245\n34#2,6:247\n565#2:253\n*S KotlinDebug\n*F\n+ 1 Badge.kt\nandroidx/compose/material3/BadgeKt$BadgedBox$1$1\n*L\n82#1:236,2\n82#1:238,6\n82#1:244\n90#1:245,2\n90#1:247,6\n90#1:253\n*E\n"})
    static final class b implements d0 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final b f13350a = new b();

        b() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit d(v vVar, m mVar, v vVar2, v.a aVar) {
            boolean z6 = vVar.getWidth() > mVar.o1(g.f17748a.f());
            float fQ = z6 ? Function1.q() : Function1.o();
            float fR = z6 ? Function1.r() : Function1.o();
            v.a.R(aVar, vVar2, 0, 0, 0.0f, 4, null);
            v.a.R(aVar, vVar, Math.min(vVar2.getWidth() - mVar.o1(fQ), ((int) aVar.t(Function1.n(), Float.POSITIVE_INFINITY)) - vVar.getWidth()), Math.max((-vVar.getHeight()) + mVar.o1(fR), (int) aVar.t(Function1.p(), Float.NEGATIVE_INFINITY)), 0.0f, 4, null);
            return Unit.INSTANCE;
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.KotlinNothingValueException */
        @Override // u2.d0
        public final e0 e(final m mVar, List<? extends c0> list, long j6) throws KotlinNothingValueException {
            int size = list.size();
            for (int i6 = 0; i6 < size; i6++) {
                c0 c0Var = list.get(i6);
                if (Intrinsics.areEqual(i.a(c0Var), "badge")) {
                    final v vVarN0 = c0Var.n0(u3.b.d(j6, 0, 0, 0, 0, 11, null));
                    int size2 = list.size();
                    for (int i7 = 0; i7 < size2; i7++) {
                        c0 c0Var2 = list.get(i7);
                        if (Intrinsics.areEqual(i.a(c0Var2), "anchor")) {
                            final v vVarN1 = c0Var2.n0(j6);
                            return mVar.E1(vVarN1.getWidth(), vVarN1.getHeight(), MapsKt.mapOf(new Pair[]{TuplesKt.to(u2.b.a(), Integer.valueOf(vVarN1.o0(u2.b.a()))), TuplesKt.to(u2.b.b(), Integer.valueOf(vVarN1.o0(u2.b.b())))}), new kotlin.jvm.functions.Function1() { // from class: g1.h0
                                public final Object invoke(Object obj) {
                                    return Function1.b.d(vVarN0, mVar, vVarN1, (v.a) obj);
                                }
                            });
                        }
                    }
                    w3.b.f("Collection contains no element matching the predicate.");
                    throw new KotlinNothingValueException();
                }
            }
            w3.b.f("Collection contains no element matching the predicate.");
            throw new KotlinNothingValueException();
        }
    }

    /* JADX WARN: Code duplicated, block: B:101:0x01ad  */
    /* JADX WARN: Code duplicated, block: B:102:0x01e6  */
    /* JADX WARN: Code duplicated, block: B:105:0x01f9  */
    /* JADX WARN: Code duplicated, block: B:108:0x0201  */
    /* JADX WARN: Code duplicated, block: B:111:0x020d  */
    /* JADX WARN: Code duplicated, block: B:113:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:46:0x007d  */
    /* JADX WARN: Code duplicated, block: B:47:0x007f  */
    /* JADX WARN: Code duplicated, block: B:50:0x0088  */
    /* JADX WARN: Code duplicated, block: B:62:0x00a9 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:63:0x00ab  */
    /* JADX WARN: Code duplicated, block: B:64:0x00ae  */
    /* JADX WARN: Code duplicated, block: B:67:0x00b3  */
    /* JADX WARN: Code duplicated, block: B:70:0x00bf  */
    /* JADX WARN: Code duplicated, block: B:72:0x00cc  */
    /* JADX WARN: Code duplicated, block: B:75:0x00d6  */
    /* JADX WARN: Code duplicated, block: B:78:0x00e0  */
    /* JADX WARN: Code duplicated, block: B:79:0x00e5  */
    /* JADX WARN: Code duplicated, block: B:81:0x00eb  */
    /* JADX WARN: Code duplicated, block: B:82:0x00ff  */
    /* JADX WARN: Code duplicated, block: B:85:0x011c  */
    /* JADX WARN: Code duplicated, block: B:86:0x0126  */
    /* JADX WARN: Code duplicated, block: B:89:0x0157  */
    /* JADX WARN: Code duplicated, block: B:92:0x0163  */
    /* JADX WARN: Code duplicated, block: B:93:0x0167  */
    /* JADX WARN: Code duplicated, block: B:98:0x0194  */
    public static final void f(Modifier modifier, long j6, long j7, Function3<? super e3, ? super Composer, ? super Integer, Unit> function3, Composer composer, final int i6, final int i7) {
        Modifier modifier2;
        int i8;
        long jA;
        long jG;
        Function3<? super e3, ? super Composer, ? super Integer, Unit> function4;
        boolean z6;
        Composer composer2;
        final Modifier modifier3;
        final long j8;
        final long j9;
        final Function3<? super e3, ? super Composer, ? super Integer, Unit> function5;
        d3 d3VarF;
        Modifier modifier4;
        g gVar;
        float f6;
        x1 x1VarI;
        Modifier modifierP;
        int iA;
        Function0<w2.g> function0A;
        Composer composerA;
        Function2<w2.g, Integer, Unit> function2B;
        f3 f3Var;
        Composer composerD = composer.D(1428256508);
        int i9 = i7 & 1;
        if (i9 != 0) {
            i8 = i6 | 6;
            modifier2 = modifier;
        } else if ((i6 & 6) == 0) {
            modifier2 = modifier;
            i8 = (composerD.changed(modifier2) ? 4 : 2) | i6;
        } else {
            modifier2 = modifier;
            i8 = i6;
        }
        if ((i6 & 48) == 0) {
            jA = j6;
            i8 |= ((i7 & 2) == 0 && composerD.A(jA)) ? 32 : 16;
        } else {
            jA = j6;
        }
        if ((i6 & 384) == 0) {
            jG = j7;
            i8 |= ((i7 & 4) == 0 && composerD.A(jG)) ? 256 : 128;
        } else {
            jG = j7;
        }
        int i10 = i7 & 8;
        if (i10 == 0) {
            if ((i6 & 3072) == 0) {
                function4 = function3;
                i8 |= composerD.R(function4) ? 2048 : 1024;
            }
            if ((i8 & 1171) != 1170) {
                z6 = true;
            } else {
                z6 = false;
            }
            if (composerD.g(z6, i8 & 1)) {
                composerD.S();
                if ((i6 & 1) != 0 || composerD.s()) {
                    if (i9 != 0) {
                        modifier4 = Modifier.INSTANCE;
                    } else {
                        modifier4 = modifier2;
                    }
                    if ((i7 & 2) != 0) {
                        jA = a0.f12577a.a(composerD, 6);
                        i8 &= -113;
                    }
                    if ((i7 & 4) != 0) {
                        jG = d2.g(jA, composerD, (i8 >> 3) & 14);
                        i8 &= -897;
                    }
                    if (i10 != 0) {
                        function4 = null;
                    }
                } else {
                    composerD.r();
                    if ((i7 & 2) != 0) {
                        i8 &= -113;
                    }
                    if ((i7 & 4) != 0) {
                        i8 &= -897;
                    }
                    modifier4 = modifier2;
                }
                composerD.J();
                if (androidx.compose.runtime.d.P()) {
                    androidx.compose.runtime.d.Y(1428256508, i8, -1, "androidx.compose.material3.Badge (Badge.kt:155)");
                }
                gVar = g.f17748a;
                if (function4 != null) {
                    f6 = gVar.d();
                } else {
                    f6 = gVar.f();
                }
                if (function4 != null) {
                    composerD.v(-1051012910);
                    x1VarI = bc.i(g.f17748a.c(), composerD, 6);
                    composerD.t();
                } else {
                    composerD.v(-1050955529);
                    x1VarI = bc.i(g.f17748a.e(), composerD, 6);
                    composerD.t();
                }
                Modifier modifierC = androidx.compose.foundation.h.c(g3.a(modifier4, f6, f6), jA, x1VarI);
                if (function4 != null) {
                    modifierP = o2.p(Modifier.INSTANCE, f13342a, 0.0f, 2, null);
                } else {
                    modifierP = Modifier.INSTANCE;
                }
                Modifier modifierThen = modifierC.then(modifierP);
                d0 d0VarB = b3.b(androidx.compose.foundation.layout.i.f3440a.e(), e.INSTANCE.i(), composerD, 54);
                iA = p008k1.g.a(composerD, 0);
                p008k1.c0 c0VarI = composerD.i();
                Modifier modifierE = c.e(composerD, modifierThen);
                w2.g.Companion companion = w2.g.INSTANCE;
                function0A = companion.a();
                if (composerD.E() == null) {
                    p008k1.g.d();
                }
                composerD.n();
                if (composerD.getInserting()) {
                    composerD.V(function0A);
                } else {
                    composerD.j();
                }
                composerA = q3.a(composerD);
                q3.b(composerA, d0VarB, companion.e());
                q3.b(composerA, c0VarI, companion.g());
                function2B = companion.b();
                if (composerA.getInserting() || !Intrinsics.areEqual(composerA.O(), Integer.valueOf(iA))) {
                    composerA.I(Integer.valueOf(iA));
                    composerA.e(Integer.valueOf(iA), function2B);
                }
                q3.b(composerA, modifierE, companion.f());
                f3Var = f3.f3382a;
                if (function4 != null) {
                    composerD.v(1345815094);
                    z1.b(jG, zh.e(g.f17748a.b(), composerD, 6), s1.v.e(541712501, true, new a(function4, f3Var), composerD, 54), composerD, ((i8 >> 6) & 14) | 384);
                    composer2 = composerD;
                    composer2.t();
                } else {
                    composer2 = composerD;
                    composer2.v(1346141834);
                    composer2.t();
                }
                composer2.l();
                if (androidx.compose.runtime.d.P()) {
                    androidx.compose.runtime.d.X();
                }
                modifier3 = modifier4;
            } else {
                composer2 = composerD;
                composer2.r();
                modifier3 = modifier2;
            }
            j8 = jA;
            j9 = jG;
            function5 = function4;
            d3VarF = composer2.F();
            if (d3VarF != null) {
                d3VarF.a(new Function2() { // from class: g1.c0
                    public final Object invoke(Object obj, Object obj2) {
                        return Function1.g(modifier3, j8, j9, function5, i6, i7, (Composer) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i8 |= 3072;
        function4 = function3;
        if ((i8 & 1171) != 1170) {
            z6 = true;
        } else {
            z6 = false;
        }
        if (composerD.g(z6, i8 & 1)) {
            composerD.S();
            if ((i6 & 1) != 0) {
                if (i9 != 0) {
                    modifier4 = Modifier.INSTANCE;
                } else {
                    modifier4 = modifier2;
                }
                if ((i7 & 2) != 0) {
                    jA = a0.f12577a.a(composerD, 6);
                    i8 &= -113;
                }
                if ((i7 & 4) != 0) {
                    jG = d2.g(jA, composerD, (i8 >> 3) & 14);
                    i8 &= -897;
                }
                if (i10 != 0) {
                    function4 = null;
                }
            } else {
                if (i9 != 0) {
                    modifier4 = Modifier.INSTANCE;
                } else {
                    modifier4 = modifier2;
                }
                if ((i7 & 2) != 0) {
                    jA = a0.f12577a.a(composerD, 6);
                    i8 &= -113;
                }
                if ((i7 & 4) != 0) {
                    jG = d2.g(jA, composerD, (i8 >> 3) & 14);
                    i8 &= -897;
                }
                if (i10 != 0) {
                    function4 = null;
                }
            }
            composerD.J();
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.Y(1428256508, i8, -1, "androidx.compose.material3.Badge (Badge.kt:155)");
            }
            gVar = g.f17748a;
            if (function4 != null) {
                f6 = gVar.d();
            } else {
                f6 = gVar.f();
            }
            if (function4 != null) {
                composerD.v(-1051012910);
                x1VarI = bc.i(g.f17748a.c(), composerD, 6);
                composerD.t();
            } else {
                composerD.v(-1050955529);
                x1VarI = bc.i(g.f17748a.e(), composerD, 6);
                composerD.t();
            }
            Modifier modifierC2 = androidx.compose.foundation.h.c(g3.a(modifier4, f6, f6), jA, x1VarI);
            if (function4 != null) {
                modifierP = o2.p(Modifier.INSTANCE, f13342a, 0.0f, 2, null);
            } else {
                modifierP = Modifier.INSTANCE;
            }
            Modifier modifierThen2 = modifierC2.then(modifierP);
            d0 d0VarB2 = b3.b(androidx.compose.foundation.layout.i.f3440a.e(), e.INSTANCE.i(), composerD, 54);
            iA = p008k1.g.a(composerD, 0);
            p008k1.c0 c0VarI2 = composerD.i();
            Modifier modifierE2 = c.e(composerD, modifierThen2);
            w2.g.Companion companion2 = w2.g.INSTANCE;
            function0A = companion2.a();
            if (composerD.E() == null) {
                p008k1.g.d();
            }
            composerD.n();
            if (composerD.getInserting()) {
                composerD.V(function0A);
            } else {
                composerD.j();
            }
            composerA = q3.a(composerD);
            q3.b(composerA, d0VarB2, companion2.e());
            q3.b(composerA, c0VarI2, companion2.g());
            function2B = companion2.b();
            if (composerA.getInserting()) {
                composerA.I(Integer.valueOf(iA));
                composerA.e(Integer.valueOf(iA), function2B);
            } else {
                composerA.I(Integer.valueOf(iA));
                composerA.e(Integer.valueOf(iA), function2B);
            }
            q3.b(composerA, modifierE2, companion2.f());
            f3Var = f3.f3382a;
            if (function4 != null) {
                composerD.v(1345815094);
                z1.b(jG, zh.e(g.f17748a.b(), composerD, 6), s1.v.e(541712501, true, new a(function4, f3Var), composerD, 54), composerD, ((i8 >> 6) & 14) | 384);
                composer2 = composerD;
                composer2.t();
            } else {
                composer2 = composerD;
                composer2.v(1346141834);
                composer2.t();
            }
            composer2.l();
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.X();
            }
            modifier3 = modifier4;
        } else {
            composer2 = composerD;
            composer2.r();
            modifier3 = modifier2;
        }
        j8 = jA;
        j9 = jG;
        function5 = function4;
        d3VarF = composer2.F();
        if (d3VarF != null) {
            d3VarF.a(new Function2() { // from class: g1.c0
                public final Object invoke(Object obj, Object obj2) {
                    return Function1.g(modifier3, j8, j9, function5, i6, i7, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit g(Modifier modifier, long j6, long j7, Function3 function3, int i6, int i7, Composer composer, int i8) {
        f(modifier, j6, j7, function3, composer, k2.a(i6 | 1), i7);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Code duplicated, block: B:26:0x0045  */
    /* JADX WARN: Code duplicated, block: B:27:0x0048  */
    /* JADX WARN: Code duplicated, block: B:29:0x004c  */
    /* JADX WARN: Code duplicated, block: B:31:0x0052  */
    /* JADX WARN: Code duplicated, block: B:32:0x0055  */
    /* JADX WARN: Code duplicated, block: B:36:0x005f  */
    /* JADX WARN: Code duplicated, block: B:37:0x0061  */
    /* JADX WARN: Code duplicated, block: B:40:0x006a A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:41:0x006c  */
    /* JADX WARN: Code duplicated, block: B:42:0x006f  */
    /* JADX WARN: Code duplicated, block: B:45:0x0076  */
    /* JADX WARN: Code duplicated, block: B:48:0x0088  */
    /* JADX WARN: Code duplicated, block: B:51:0x00a7  */
    /* JADX WARN: Code duplicated, block: B:54:0x00b3  */
    /* JADX WARN: Code duplicated, block: B:55:0x00b7  */
    /* JADX WARN: Code duplicated, block: B:60:0x00e4  */
    /* JADX WARN: Code duplicated, block: B:63:0x0127  */
    /* JADX WARN: Code duplicated, block: B:66:0x0133  */
    /* JADX WARN: Code duplicated, block: B:67:0x0137  */
    /* JADX WARN: Code duplicated, block: B:72:0x0164  */
    /* JADX WARN: Code duplicated, block: B:75:0x01b6  */
    /* JADX WARN: Code duplicated, block: B:78:0x01c2  */
    /* JADX WARN: Code duplicated, block: B:79:0x01c6  */
    /* JADX WARN: Code duplicated, block: B:84:0x01f3  */
    /* JADX WARN: Code duplicated, block: B:87:0x0221  */
    /* JADX WARN: Code duplicated, block: B:88:0x0225  */
    /* JADX WARN: Code duplicated, block: B:91:0x022f  */
    /* JADX WARN: Code duplicated, block: B:93:? A[RETURN, SYNTHETIC] */
    public static final void h(final Function3<? super u, ? super Composer, ? super Integer, Unit> function3, Modifier modifier, final Function3<? super u, ? super Composer, ? super Integer, Unit> function4, Composer composer, final int i6, final int i7) {
        int i8;
        Modifier modifier2;
        int i9;
        boolean z6;
        Modifier modifier3;
        d3 d3VarF;
        Object objO;
        int iA;
        Function0<w2.g> function0A;
        Composer composerA;
        Function2<w2.g, Integer, Unit> function2B;
        int iA2;
        Function0<w2.g> function0A2;
        Composer composerA2;
        Function2<w2.g, Integer, Unit> function2B2;
        int iA3;
        Function0<w2.g> function0A3;
        Composer composerA3;
        Function2<w2.g, Integer, Unit> function2B3;
        Composer composerD = composer.D(-1693825945);
        if ((i7 & 1) != 0) {
            i8 = i6 | 6;
        } else if ((i6 & 6) == 0) {
            i8 = (composerD.R(function3) ? 4 : 2) | i6;
        } else {
            i8 = i6;
        }
        int i10 = i7 & 2;
        if (i10 == 0) {
            if ((i6 & 48) == 0) {
                modifier2 = modifier;
                i8 |= composerD.changed(modifier2) ? 32 : 16;
            }
            if ((i7 & 4) != 0) {
                i8 |= 384;
            } else if ((i6 & 384) == 0) {
                if (composerD.R(function4)) {
                    i9 = 256;
                } else {
                    i9 = 128;
                }
                i8 |= i9;
            }
            if ((i8 & 147) != 146) {
                z6 = true;
            } else {
                z6 = false;
            }
            if (composerD.g(z6, i8 & 1)) {
                if (i10 != 0) {
                    modifier3 = Modifier.INSTANCE;
                } else {
                    modifier3 = modifier2;
                }
                if (androidx.compose.runtime.d.P()) {
                    androidx.compose.runtime.d.Y(-1693825945, i8, -1, "androidx.compose.material3.BadgedBox (Badge.kt:67)");
                }
                objO = composerD.O();
                if (objO == Composer.INSTANCE.a()) {
                    objO = b.f13350a;
                    composerD.I(objO);
                }
                d0 d0Var = (d0) objO;
                iA = p008k1.g.a(composerD, 0);
                p008k1.c0 c0VarI = composerD.i();
                Modifier modifierE = c.e(composerD, modifier3);
                w2.g.Companion companion = w2.g.INSTANCE;
                function0A = companion.a();
                if (composerD.E() == null) {
                    p008k1.g.d();
                }
                composerD.n();
                if (composerD.getInserting()) {
                    composerD.V(function0A);
                } else {
                    composerD.j();
                }
                composerA = q3.a(composerD);
                q3.b(composerA, d0Var, companion.e());
                q3.b(composerA, c0VarI, companion.g());
                function2B = companion.b();
                if (composerA.getInserting() || !Intrinsics.areEqual(composerA.O(), Integer.valueOf(iA))) {
                    composerA.I(Integer.valueOf(iA));
                    composerA.e(Integer.valueOf(iA), function2B);
                }
                q3.b(composerA, modifierE, companion.f());
                Modifier.Companion companion2 = Modifier.INSTANCE;
                Modifier modifierB = i.b(companion2, "anchor");
                e.Companion companion3 = e.INSTANCE;
                int i11 = ((i8 << 3) & 7168) | 54;
                d0 d0VarI = p.i(companion3.e(), false);
                iA2 = p008k1.g.a(composerD, 0);
                p008k1.c0 c0VarI2 = composerD.i();
                Modifier modifierE2 = c.e(composerD, modifierB);
                function0A2 = companion.a();
                if (composerD.E() == null) {
                    p008k1.g.d();
                }
                composerD.n();
                if (composerD.getInserting()) {
                    composerD.V(function0A2);
                } else {
                    composerD.j();
                }
                composerA2 = q3.a(composerD);
                q3.b(composerA2, d0VarI, companion.e());
                q3.b(composerA2, c0VarI2, companion.g());
                function2B2 = companion.b();
                if (composerA2.getInserting() || !Intrinsics.areEqual(composerA2.O(), Integer.valueOf(iA2))) {
                    composerA2.I(Integer.valueOf(iA2));
                    composerA2.e(Integer.valueOf(iA2), function2B2);
                }
                q3.b(composerA2, modifierE2, companion.f());
                androidx.compose.foundation.layout.v vVar = androidx.compose.foundation.layout.v.f3649a;
                function4.invoke(vVar, composerD, Integer.valueOf(((i11 >> 6) & LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA) | 6));
                composerD.l();
                Modifier modifierB2 = i.b(companion2, "badge");
                int i12 = ((i8 << 9) & 7168) | 6;
                d0 d0VarI2 = p.i(companion3.o(), false);
                iA3 = p008k1.g.a(composerD, 0);
                p008k1.c0 c0VarI3 = composerD.i();
                Modifier modifierE3 = c.e(composerD, modifierB2);
                function0A3 = companion.a();
                if (composerD.E() == null) {
                    p008k1.g.d();
                }
                composerD.n();
                if (composerD.getInserting()) {
                    composerD.V(function0A3);
                } else {
                    composerD.j();
                }
                composerA3 = q3.a(composerD);
                q3.b(composerA3, d0VarI2, companion.e());
                q3.b(composerA3, c0VarI3, companion.g());
                function2B3 = companion.b();
                if (composerA3.getInserting() || !Intrinsics.areEqual(composerA3.O(), Integer.valueOf(iA3))) {
                    composerA3.I(Integer.valueOf(iA3));
                    composerA3.e(Integer.valueOf(iA3), function2B3);
                }
                q3.b(composerA3, modifierE3, companion.f());
                function3.invoke(vVar, composerD, Integer.valueOf(((i12 >> 6) & LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA) | 6));
                composerD.l();
                composerD.l();
                if (androidx.compose.runtime.d.P()) {
                    androidx.compose.runtime.d.X();
                }
            } else {
                composerD.r();
                modifier3 = modifier2;
            }
            d3VarF = composerD.F();
            if (d3VarF != null) {
                final Modifier modifier4 = modifier3;
                d3VarF.a(new Function2() { // from class: g1.b0
                    public final Object invoke(Object obj, Object obj2) {
                        return Function1.i(function3, modifier4, function4, i6, i7, (Composer) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i8 |= 48;
        modifier2 = modifier;
        if ((i7 & 4) != 0) {
            i8 |= 384;
        } else if ((i6 & 384) == 0) {
            if (composerD.R(function4)) {
                i9 = 256;
            } else {
                i9 = 128;
            }
            i8 |= i9;
        }
        if ((i8 & 147) != 146) {
            z6 = true;
        } else {
            z6 = false;
        }
        if (composerD.g(z6, i8 & 1)) {
            if (i10 != 0) {
                modifier3 = Modifier.INSTANCE;
            } else {
                modifier3 = modifier2;
            }
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.Y(-1693825945, i8, -1, "androidx.compose.material3.BadgedBox (Badge.kt:67)");
            }
            objO = composerD.O();
            if (objO == Composer.INSTANCE.a()) {
                objO = b.f13350a;
                composerD.I(objO);
            }
            d0 d0Var2 = (d0) objO;
            iA = p008k1.g.a(composerD, 0);
            p008k1.c0 c0VarI4 = composerD.i();
            Modifier modifierE4 = c.e(composerD, modifier3);
            w2.g.Companion companion4 = w2.g.INSTANCE;
            function0A = companion4.a();
            if (composerD.E() == null) {
                p008k1.g.d();
            }
            composerD.n();
            if (composerD.getInserting()) {
                composerD.V(function0A);
            } else {
                composerD.j();
            }
            composerA = q3.a(composerD);
            q3.b(composerA, d0Var2, companion4.e());
            q3.b(composerA, c0VarI4, companion4.g());
            function2B = companion4.b();
            if (composerA.getInserting()) {
                composerA.I(Integer.valueOf(iA));
                composerA.e(Integer.valueOf(iA), function2B);
            } else {
                composerA.I(Integer.valueOf(iA));
                composerA.e(Integer.valueOf(iA), function2B);
            }
            q3.b(composerA, modifierE4, companion4.f());
            Modifier.Companion companion5 = Modifier.INSTANCE;
            Modifier modifierB3 = i.b(companion5, "anchor");
            e.Companion companion6 = e.INSTANCE;
            int i13 = ((i8 << 3) & 7168) | 54;
            d0 d0VarI3 = p.i(companion6.e(), false);
            iA2 = p008k1.g.a(composerD, 0);
            p008k1.c0 c0VarI5 = composerD.i();
            Modifier modifierE5 = c.e(composerD, modifierB3);
            function0A2 = companion4.a();
            if (composerD.E() == null) {
                p008k1.g.d();
            }
            composerD.n();
            if (composerD.getInserting()) {
                composerD.V(function0A2);
            } else {
                composerD.j();
            }
            composerA2 = q3.a(composerD);
            q3.b(composerA2, d0VarI3, companion4.e());
            q3.b(composerA2, c0VarI5, companion4.g());
            function2B2 = companion4.b();
            if (composerA2.getInserting()) {
                composerA2.I(Integer.valueOf(iA2));
                composerA2.e(Integer.valueOf(iA2), function2B2);
            } else {
                composerA2.I(Integer.valueOf(iA2));
                composerA2.e(Integer.valueOf(iA2), function2B2);
            }
            q3.b(composerA2, modifierE5, companion4.f());
            androidx.compose.foundation.layout.v vVar2 = androidx.compose.foundation.layout.v.f3649a;
            function4.invoke(vVar2, composerD, Integer.valueOf(((i13 >> 6) & LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA) | 6));
            composerD.l();
            Modifier modifierB4 = i.b(companion5, "badge");
            int i14 = ((i8 << 9) & 7168) | 6;
            d0 d0VarI4 = p.i(companion6.o(), false);
            iA3 = p008k1.g.a(composerD, 0);
            p008k1.c0 c0VarI6 = composerD.i();
            Modifier modifierE6 = c.e(composerD, modifierB4);
            function0A3 = companion4.a();
            if (composerD.E() == null) {
                p008k1.g.d();
            }
            composerD.n();
            if (composerD.getInserting()) {
                composerD.V(function0A3);
            } else {
                composerD.j();
            }
            composerA3 = q3.a(composerD);
            q3.b(composerA3, d0VarI4, companion4.e());
            q3.b(composerA3, c0VarI6, companion4.g());
            function2B3 = companion4.b();
            if (composerA3.getInserting()) {
                composerA3.I(Integer.valueOf(iA3));
                composerA3.e(Integer.valueOf(iA3), function2B3);
            } else {
                composerA3.I(Integer.valueOf(iA3));
                composerA3.e(Integer.valueOf(iA3), function2B3);
            }
            q3.b(composerA3, modifierE6, companion4.f());
            function3.invoke(vVar2, composerD, Integer.valueOf(((i14 >> 6) & LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA) | 6));
            composerD.l();
            composerD.l();
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.X();
            }
        } else {
            composerD.r();
            modifier3 = modifier2;
        }
        d3VarF = composerD.F();
        if (d3VarF != null) {
            final Modifier modifier5 = modifier3;
            d3VarF.a(new Function2() { // from class: g1.b0
                public final Object invoke(Object obj, Object obj2) {
                    return Function1.i(function3, modifier5, function4, i6, i7, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit i(Function3 function3, Modifier modifier, Function3 function4, int i6, int i7, Composer composer, int i8) {
        h(function3, modifier, function4, composer, k2.a(i6 | 1), i7);
        return Unit.INSTANCE;
    }

    public static final Modifier j(Modifier modifier) {
        return j.a(modifier, new Function3() { // from class: g1.d0
            public final Object invoke(Object obj, Object obj2, Object obj3) {
                return Function1.k((m) obj, (c0) obj2, (b) obj3);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final e0 k(m mVar, c0 c0Var, u3.b bVar) {
        final v vVarN0 = c0Var.n0(bVar.getValue());
        return m.Q0(mVar, vVarN0.getWidth(), vVarN0.getHeight(), null, new kotlin.jvm.functions.Function1() { // from class: g1.e0
            public final Object invoke(Object obj) {
                return Function1.l((t0) obj);
            }
        }, new kotlin.jvm.functions.Function1() { // from class: g1.f0
            public final Object invoke(Object obj) {
                return Function1.m(vVarN0, (v.a) obj);
            }
        }, 4, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit l(t0 t0Var) {
        t0Var.h0(f13347f, (int) (t0Var.p().a() >> 32));
        t0Var.h0(f13346e, 0.0f);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit m(v vVar, v.a aVar) {
        v.a.J(aVar, vVar, 0, 0, 0.0f, 4, null);
        return Unit.INSTANCE;
    }

    public static final i0 n() {
        return f13347f;
    }

    public static final float o() {
        return f13345d;
    }

    public static final d p() {
        return f13346e;
    }

    public static final float q() {
        return f13343b;
    }

    public static final float r() {
        return f13344c;
    }
}
