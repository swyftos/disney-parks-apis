package p004i1;

import androidx.compose.foundation.layout.c3;
import androidx.compose.foundation.layout.f3;
import androidx.compose.foundation.layout.g3;
import androidx.compose.foundation.layout.i3;
import androidx.compose.foundation.layout.j;
import androidx.compose.foundation.layout.p2;
import androidx.compose.foundation.layout.q;
import androidx.compose.ui.c;
import androidx.compose.ui.e;
import androidx.compose.ui.graphics.x1;
import androidx.compose.ui.layout.d;
import androidx.compose.ui.layout.i;
import androidx.compose.ui.layout.i0;
import androidx.compose.ui.layout.v;
import j1.z1;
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
import m1.g;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p008n1.b3;
import p008n1.m;
import p008n1.w;
import p008n1.w3;
import p008n1.z4;
import x2.c0;
import x2.d0;
import x2.e0;
import x3.h;

/* JADX INFO: renamed from: i1.e0, reason: from Kotlin metadata */
/* JADX INFO: loaded from: dlr-dex\classes.dex */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\u001aK\u0010\b\u001a\u00020\u00022\u0017\u0010\u0004\u001a\u0013\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00020\u0000¢\u0006\u0002\b\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00052\u0017\u0010\u0007\u001a\u0013\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00020\u0000¢\u0006\u0002\b\u0003H\u0007¢\u0006\u0004\b\b\u0010\t\u001aJ\u0010\u000e\u001a\u00020\u00022\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\u000b\u001a\u00020\n2\b\b\u0002\u0010\f\u001a\u00020\n2\u001b\b\u0002\u0010\u0007\u001a\u0015\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u0000¢\u0006\u0002\b\u0003H\u0007¢\u0006\u0004\b\u000e\u0010\u000f\"\u001a\u0010\u0015\u001a\u00020\u00108\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014\"\u001a\u0010\u0018\u001a\u00020\u00108\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0016\u0010\u0012\u001a\u0004\b\u0017\u0010\u0014\"\u001a\u0010\u001a\u001a\u00020\u00108\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u000e\u0010\u0012\u001a\u0004\b\u0019\u0010\u0014\"\u001a\u0010\u001d\u001a\u00020\u00108\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u001b\u0010\u0012\u001a\u0004\b\u001c\u0010\u0014\"\u001a\u0010\"\u001a\u00020\u001e8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\b\u0010\u001f\u001a\u0004\b \u0010!\"\u001a\u0010(\u001a\u00020#8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b$\u0010%\u001a\u0004\b&\u0010'¨\u0006)"}, d2 = {"Lkotlin/Function1;", "Landroidx/compose/foundation/layout/v;", "", "Lkotlin/ExtensionFunctionType;", "badge", "Landroidx/compose/ui/e;", "modifier", "content", "e", "(Lkotlin/jvm/functions/Function3;Landroidx/compose/ui/e;Lkotlin/jvm/functions/Function3;Ln1/m;II)V", "Landroidx/compose/ui/graphics/i0;", "containerColor", "contentColor", "Landroidx/compose/foundation/layout/f3;", "c", "(Landroidx/compose/ui/e;JJLkotlin/jvm/functions/Function3;Ln1/m;II)V", "Lx3/h;", "a", "F", "getBadgeWithContentHorizontalPadding", "()F", "BadgeWithContentHorizontalPadding", "b", "j", "BadgeWithContentHorizontalOffset", "k", "BadgeWithContentVerticalOffset", "d", "h", "BadgeOffset", "Landroidx/compose/ui/layout/d;", "Landroidx/compose/ui/layout/d;", "i", "()Landroidx/compose/ui/layout/d;", "BadgeTopRuler", "Landroidx/compose/ui/layout/i0;", "f", "Landroidx/compose/ui/layout/i0;", "g", "()Landroidx/compose/ui/layout/i0;", "BadgeEndRuler", "material3"}, k = 2, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nBadge.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Badge.kt\nandroidx/compose/material3/BadgeKt\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 3 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 4 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 5 Composer.kt\nandroidx/compose/runtime/Updater\n+ 6 Box.kt\nandroidx/compose/foundation/layout/BoxKt\n+ 7 Row.kt\nandroidx/compose/foundation/layout/RowKt\n+ 8 IntSize.kt\nandroidx/compose/ui/unit/IntSize\n+ 9 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n+ 10 Dp.kt\nandroidx/compose/ui/unit/DpKt\n*L\n1#1,235:1\n1282#2,6:236\n79#3,6:242\n86#3,3:257\n89#3,2:266\n79#3,6:278\n86#3,3:293\n89#3,2:302\n93#3:307\n79#3,6:319\n86#3,3:334\n89#3,2:343\n93#3:348\n93#3:352\n79#3,6:359\n86#3,3:374\n89#3,2:383\n93#3:388\n347#4,9:248\n356#4:268\n347#4,9:284\n356#4,3:304\n347#4,9:325\n356#4,3:345\n357#4,2:350\n347#4,9:365\n356#4,3:385\n4206#5,6:260\n4206#5,6:296\n4206#5,6:337\n4206#5,6:377\n70#6:269\n68#6,8:270\n77#6:308\n70#6:309\n67#6,9:310\n77#6:349\n99#7,6:353\n106#7:389\n54#8:390\n85#9:391\n113#10:392\n113#10:393\n113#10:394\n113#10:395\n*S KotlinDebug\n*F\n+ 1 Badge.kt\nandroidx/compose/material3/BadgeKt\n*L\n79#1:236,6\n69#1:242,6\n69#1:257,3\n69#1:266,2\n72#1:278,6\n72#1:293,3\n72#1:302,2\n72#1:307\n77#1:319,6\n77#1:334,3\n77#1:343,2\n77#1:348\n69#1:352\n166#1:359,6\n166#1:374,3\n166#1:383,2\n166#1:388\n69#1:248,9\n69#1:268\n72#1:284,9\n72#1:304,3\n77#1:325,9\n77#1:345,3\n69#1:350,2\n166#1:365,9\n166#1:385,3\n69#1:260,6\n72#1:296,6\n77#1:337,6\n166#1:377,6\n72#1:269\n72#1:270,8\n72#1:308\n77#1:309\n77#1:310,9\n77#1:349\n166#1:353,6\n166#1:389\n228#1:390\n228#1:391\n201#1:392\n207#1:393\n208#1:394\n214#1:395\n*E\n"})
public final class Function1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final float f13103a = h.h(4);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final float f13104b = h.h(12);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final float f13105c = h.h(14);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final float f13106d = h.h(6);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NotNull
    private static final d f13107e = new d();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @NotNull
    private static final i0 f13108f = new i0();

    /* JADX INFO: renamed from: i1.e0$a */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    static final class a implements Function2<m, Integer, Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Function3<f3, m, Integer, Unit> f13109a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ f3 f13110b;

        /* JADX WARN: Multi-variable type inference failed */
        a(Function3<? super f3, ? super m, ? super Integer, Unit> function3, f3 f3Var) {
            this.f13109a = function3;
            this.f13110b = f3Var;
        }

        public final void a(m mVar, int i6) {
            if (!mVar.e((i6 & 3) != 2, i6 & 1)) {
                mVar.n();
                return;
            }
            if (w.P()) {
                w.Y(541712501, i6, -1, "androidx.compose.material3.Badge.<anonymous>.<anonymous> (Badge.kt:184)");
            }
            this.f13109a.invoke(this.f13110b, mVar, 0);
            if (w.P()) {
                w.X();
            }
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            a((m) obj, ((Number) obj2).intValue());
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: i1.e0$b */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nBadge.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Badge.kt\nandroidx/compose/material3/BadgeKt$BadgedBox$1$1\n+ 2 ListUtils.kt\nandroidx/compose/ui/util/ListUtilsKt\n*L\n1#1,235:1\n563#2,2:236\n34#2,6:238\n565#2:244\n563#2,2:245\n34#2,6:247\n565#2:253\n*S KotlinDebug\n*F\n+ 1 Badge.kt\nandroidx/compose/material3/BadgeKt$BadgedBox$1$1\n*L\n82#1:236,2\n82#1:238,6\n82#1:244\n90#1:245,2\n90#1:247,6\n90#1:253\n*E\n"})
    static final class b implements d0 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final b f13111a = new b();

        b() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit b(v vVar, androidx.compose.ui.layout.m mVar, v vVar2, v.a aVar) {
            boolean z5 = vVar.getWidth() > mVar.r1(g.f18328a.f());
            float fJ = z5 ? Function1.j() : Function1.h();
            float fK = z5 ? Function1.k() : Function1.h();
            v.a.Q(aVar, vVar2, 0, 0, 0.0f, 4, null);
            v.a.Q(aVar, vVar, Math.min(vVar2.getWidth() - mVar.r1(fJ), ((int) aVar.t(Function1.g(), Float.POSITIVE_INFINITY)) - vVar.getWidth()), Math.max((-vVar.getHeight()) + mVar.r1(fK), (int) aVar.t(Function1.i(), Float.NEGATIVE_INFINITY)), 0.0f, 4, null);
            return Unit.INSTANCE;
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.KotlinNothingValueException */
        @Override // x2.d0
        public final e0 c(final androidx.compose.ui.layout.m mVar, List<? extends c0> list, long j6) throws KotlinNothingValueException {
            int size = list.size();
            for (int i6 = 0; i6 < size; i6++) {
                c0 c0Var = list.get(i6);
                if (Intrinsics.areEqual(i.a(c0Var), "badge")) {
                    final v vVarU0 = c0Var.u0(x3.b.d(j6, 0, 0, 0, 0, 11, null));
                    int size2 = list.size();
                    for (int i7 = 0; i7 < size2; i7++) {
                        c0 c0Var2 = list.get(i7);
                        if (Intrinsics.areEqual(i.a(c0Var2), "anchor")) {
                            final v vVarU1 = c0Var2.u0(j6);
                            return mVar.E1(vVarU1.getWidth(), vVarU1.getHeight(), MapsKt.mapOf(new Pair[]{TuplesKt.to(x2.b.a(), Integer.valueOf(vVarU1.H(x2.b.a()))), TuplesKt.to(x2.b.b(), Integer.valueOf(vVarU1.H(x2.b.b())))}), new kotlin.jvm.functions.Function1() { // from class: i1.f0
                                public final Object invoke(Object obj) {
                                    return Function1.b.b(vVarU0, mVar, vVarU1, (v.a) obj);
                                }
                            });
                        }
                    }
                    z3.b.f("Collection contains no element matching the predicate.");
                    throw new KotlinNothingValueException();
                }
            }
            z3.b.f("Collection contains no element matching the predicate.");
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
    public static final void c(@Nullable e eVar, long j6, long j7, @Nullable Function3<? super f3, ? super m, ? super Integer, Unit> function3, @Nullable m mVar, final int i6, final int i7) {
        e eVar2;
        int i8;
        long jA;
        long jG;
        Function3<? super f3, ? super m, ? super Integer, Unit> function4;
        boolean z5;
        m mVar2;
        final e eVar3;
        final long j8;
        final long j9;
        final Function3<? super f3, ? super m, ? super Integer, Unit> function5;
        w3 w3VarC;
        e eVar4;
        g gVar;
        float f6;
        x1 x1VarI;
        e eVarP;
        int iA;
        Function0<z2.g> function0A;
        m mVarA;
        Function2<z2.g, Integer, Unit> function2B;
        g3 g3Var;
        m mVarA2 = mVar.A(1428256508);
        int i9 = i7 & 1;
        if (i9 != 0) {
            i8 = i6 | 6;
            eVar2 = eVar;
        } else if ((i6 & 6) == 0) {
            eVar2 = eVar;
            i8 = (mVarA2.changed(eVar2) ? 4 : 2) | i6;
        } else {
            eVar2 = eVar;
            i8 = i6;
        }
        if ((i6 & 48) == 0) {
            jA = j6;
            i8 |= ((i7 & 2) == 0 && mVarA2.x(jA)) ? 32 : 16;
        } else {
            jA = j6;
        }
        if ((i6 & 384) == 0) {
            jG = j7;
            i8 |= ((i7 & 4) == 0 && mVarA2.x(jG)) ? 256 : 128;
        } else {
            jG = j7;
        }
        int i10 = i7 & 8;
        if (i10 == 0) {
            if ((i6 & 3072) == 0) {
                function4 = function3;
                i8 |= mVarA2.P(function4) ? 2048 : 1024;
            }
            if ((i8 & 1171) != 1170) {
                z5 = true;
            } else {
                z5 = false;
            }
            if (mVarA2.e(z5, i8 & 1)) {
                mVarA2.Q();
                if ((i6 & 1) != 0 || mVarA2.p()) {
                    if (i9 != 0) {
                        eVar4 = e.INSTANCE;
                    } else {
                        eVar4 = eVar2;
                    }
                    if ((i7 & 2) != 0) {
                        jA = b0.f12765a.a(mVarA2, 6);
                        i8 &= -113;
                    }
                    if ((i7 & 4) != 0) {
                        jG = h2.g(jA, mVarA2, (i8 >> 3) & 14);
                        i8 &= -897;
                    }
                    if (i10 != 0) {
                        function4 = null;
                    }
                } else {
                    mVarA2.n();
                    if ((i7 & 2) != 0) {
                        i8 &= -113;
                    }
                    if ((i7 & 4) != 0) {
                        i8 &= -897;
                    }
                    eVar4 = eVar2;
                }
                mVarA2.H();
                if (w.P()) {
                    w.Y(1428256508, i8, -1, "androidx.compose.material3.Badge (Badge.kt:155)");
                }
                gVar = g.f18328a;
                if (function4 != null) {
                    f6 = gVar.d();
                } else {
                    f6 = gVar.f();
                }
                if (function4 != null) {
                    mVarA2.s(-1051012910);
                    x1VarI = vc.i(g.f18328a.c(), mVarA2, 6);
                    mVarA2.q();
                } else {
                    mVarA2.s(-1050955529);
                    x1VarI = vc.i(g.f18328a.e(), mVarA2, 6);
                    mVarA2.q();
                }
                e eVarC = androidx.compose.foundation.h.c(i3.a(eVar4, f6, f6), jA, x1VarI);
                if (function4 != null) {
                    eVarP = p2.p(e.INSTANCE, f13103a, 0.0f, 2, null);
                } else {
                    eVarP = e.INSTANCE;
                }
                e eVarThen = eVarC.then(eVarP);
                d0 d0VarB = c3.b(j.f3637a.e(), b2.e.INSTANCE.i(), mVarA2, 54);
                iA = p008n1.h.a(mVarA2, 0);
                p008n1.i0 i0VarF = mVarA2.f();
                e eVarE = c.e(mVarA2, eVarThen);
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
                z4.b(mVarA, d0VarB, companion.e());
                z4.b(mVarA, i0VarF, companion.g());
                function2B = companion.b();
                if (mVarA.getInserting() || !Intrinsics.areEqual(mVarA.N(), Integer.valueOf(iA))) {
                    mVarA.G(Integer.valueOf(iA));
                    mVarA.c(Integer.valueOf(iA), function2B);
                }
                z4.b(mVarA, eVarE, companion.f());
                g3Var = g3.f3574a;
                if (function4 != null) {
                    mVarA2.s(1345815094);
                    z1.b(jG, hj.e(g.f18328a.b(), mVarA2, 6), v1.v.e(541712501, true, new a(function4, g3Var), mVarA2, 54), mVarA2, ((i8 >> 6) & 14) | 384);
                    mVar2 = mVarA2;
                    mVar2.q();
                } else {
                    mVar2 = mVarA2;
                    mVar2.s(1346141834);
                    mVar2.q();
                }
                mVar2.i();
                if (w.P()) {
                    w.X();
                }
                eVar3 = eVar4;
            } else {
                mVar2 = mVarA2;
                mVar2.n();
                eVar3 = eVar2;
            }
            j8 = jA;
            j9 = jG;
            function5 = function4;
            w3VarC = mVar2.C();
            if (w3VarC != null) {
                w3VarC.a(new Function2() { // from class: i1.d0
                    public final Object invoke(Object obj, Object obj2) {
                        return Function1.d(eVar3, j8, j9, function5, i6, i7, (m) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i8 |= 3072;
        function4 = function3;
        if ((i8 & 1171) != 1170) {
            z5 = true;
        } else {
            z5 = false;
        }
        if (mVarA2.e(z5, i8 & 1)) {
            mVarA2.Q();
            if ((i6 & 1) != 0) {
                if (i9 != 0) {
                    eVar4 = e.INSTANCE;
                } else {
                    eVar4 = eVar2;
                }
                if ((i7 & 2) != 0) {
                    jA = b0.f12765a.a(mVarA2, 6);
                    i8 &= -113;
                }
                if ((i7 & 4) != 0) {
                    jG = h2.g(jA, mVarA2, (i8 >> 3) & 14);
                    i8 &= -897;
                }
                if (i10 != 0) {
                    function4 = null;
                }
            } else {
                if (i9 != 0) {
                    eVar4 = e.INSTANCE;
                } else {
                    eVar4 = eVar2;
                }
                if ((i7 & 2) != 0) {
                    jA = b0.f12765a.a(mVarA2, 6);
                    i8 &= -113;
                }
                if ((i7 & 4) != 0) {
                    jG = h2.g(jA, mVarA2, (i8 >> 3) & 14);
                    i8 &= -897;
                }
                if (i10 != 0) {
                    function4 = null;
                }
            }
            mVarA2.H();
            if (w.P()) {
                w.Y(1428256508, i8, -1, "androidx.compose.material3.Badge (Badge.kt:155)");
            }
            gVar = g.f18328a;
            if (function4 != null) {
                f6 = gVar.d();
            } else {
                f6 = gVar.f();
            }
            if (function4 != null) {
                mVarA2.s(-1051012910);
                x1VarI = vc.i(g.f18328a.c(), mVarA2, 6);
                mVarA2.q();
            } else {
                mVarA2.s(-1050955529);
                x1VarI = vc.i(g.f18328a.e(), mVarA2, 6);
                mVarA2.q();
            }
            e eVarC2 = androidx.compose.foundation.h.c(i3.a(eVar4, f6, f6), jA, x1VarI);
            if (function4 != null) {
                eVarP = p2.p(e.INSTANCE, f13103a, 0.0f, 2, null);
            } else {
                eVarP = e.INSTANCE;
            }
            e eVarThen2 = eVarC2.then(eVarP);
            d0 d0VarB2 = c3.b(j.f3637a.e(), b2.e.INSTANCE.i(), mVarA2, 54);
            iA = p008n1.h.a(mVarA2, 0);
            p008n1.i0 i0VarF2 = mVarA2.f();
            e eVarE2 = c.e(mVarA2, eVarThen2);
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
            z4.b(mVarA, d0VarB2, companion2.e());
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
            g3Var = g3.f3574a;
            if (function4 != null) {
                mVarA2.s(1345815094);
                z1.b(jG, hj.e(g.f18328a.b(), mVarA2, 6), v1.v.e(541712501, true, new a(function4, g3Var), mVarA2, 54), mVarA2, ((i8 >> 6) & 14) | 384);
                mVar2 = mVarA2;
                mVar2.q();
            } else {
                mVar2 = mVarA2;
                mVar2.s(1346141834);
                mVar2.q();
            }
            mVar2.i();
            if (w.P()) {
                w.X();
            }
            eVar3 = eVar4;
        } else {
            mVar2 = mVarA2;
            mVar2.n();
            eVar3 = eVar2;
        }
        j8 = jA;
        j9 = jG;
        function5 = function4;
        w3VarC = mVar2.C();
        if (w3VarC != null) {
            w3VarC.a(new Function2() { // from class: i1.d0
                public final Object invoke(Object obj, Object obj2) {
                    return Function1.d(eVar3, j8, j9, function5, i6, i7, (m) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit d(e eVar, long j6, long j7, Function3 function3, int i6, int i7, m mVar, int i8) {
        c(eVar, j6, j7, function3, mVar, b3.a(i6 | 1), i7);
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
    public static final void e(@NotNull final Function3<? super androidx.compose.foundation.layout.v, ? super m, ? super Integer, Unit> function3, @Nullable e eVar, @NotNull final Function3<? super androidx.compose.foundation.layout.v, ? super m, ? super Integer, Unit> function4, @Nullable m mVar, final int i6, final int i7) {
        int i8;
        e eVar2;
        int i9;
        boolean z5;
        e eVar3;
        w3 w3VarC;
        Object objN;
        int iA;
        Function0<z2.g> function0A;
        m mVarA;
        Function2<z2.g, Integer, Unit> function2B;
        int iA2;
        Function0<z2.g> function0A2;
        m mVarA2;
        Function2<z2.g, Integer, Unit> function2B2;
        int iA3;
        Function0<z2.g> function0A3;
        m mVarA3;
        Function2<z2.g, Integer, Unit> function2B3;
        m mVarA4 = mVar.A(-1693825945);
        if ((i7 & 1) != 0) {
            i8 = i6 | 6;
        } else if ((i6 & 6) == 0) {
            i8 = (mVarA4.P(function3) ? 4 : 2) | i6;
        } else {
            i8 = i6;
        }
        int i10 = i7 & 2;
        if (i10 == 0) {
            if ((i6 & 48) == 0) {
                eVar2 = eVar;
                i8 |= mVarA4.changed(eVar2) ? 32 : 16;
            }
            if ((i7 & 4) != 0) {
                i8 |= 384;
            } else if ((i6 & 384) == 0) {
                if (mVarA4.P(function4)) {
                    i9 = 256;
                } else {
                    i9 = 128;
                }
                i8 |= i9;
            }
            if ((i8 & 147) != 146) {
                z5 = true;
            } else {
                z5 = false;
            }
            if (mVarA4.e(z5, i8 & 1)) {
                if (i10 != 0) {
                    eVar3 = e.INSTANCE;
                } else {
                    eVar3 = eVar2;
                }
                if (w.P()) {
                    w.Y(-1693825945, i8, -1, "androidx.compose.material3.BadgedBox (Badge.kt:67)");
                }
                objN = mVarA4.N();
                if (objN == m.INSTANCE.a()) {
                    objN = b.f13111a;
                    mVarA4.G(objN);
                }
                d0 d0Var = (d0) objN;
                iA = p008n1.h.a(mVarA4, 0);
                p008n1.i0 i0VarF = mVarA4.f();
                e eVarE = c.e(mVarA4, eVar3);
                z2.g.Companion companion = z2.g.INSTANCE;
                function0A = companion.a();
                if (mVarA4.B() == null) {
                    p008n1.h.d();
                }
                mVarA4.k();
                if (mVarA4.getInserting()) {
                    mVarA4.T(function0A);
                } else {
                    mVarA4.g();
                }
                mVarA = z4.a(mVarA4);
                z4.b(mVarA, d0Var, companion.e());
                z4.b(mVarA, i0VarF, companion.g());
                function2B = companion.b();
                if (mVarA.getInserting() || !Intrinsics.areEqual(mVarA.N(), Integer.valueOf(iA))) {
                    mVarA.G(Integer.valueOf(iA));
                    mVarA.c(Integer.valueOf(iA), function2B);
                }
                z4.b(mVarA, eVarE, companion.f());
                e.Companion companion2 = e.INSTANCE;
                e eVarB = i.b(companion2, "anchor");
                b2.e.Companion companion3 = b2.e.INSTANCE;
                int i11 = ((i8 << 3) & 7168) | 54;
                d0 d0VarI = q.i(companion3.e(), false);
                iA2 = p008n1.h.a(mVarA4, 0);
                p008n1.i0 i0VarF2 = mVarA4.f();
                e eVarE2 = c.e(mVarA4, eVarB);
                function0A2 = companion.a();
                if (mVarA4.B() == null) {
                    p008n1.h.d();
                }
                mVarA4.k();
                if (mVarA4.getInserting()) {
                    mVarA4.T(function0A2);
                } else {
                    mVarA4.g();
                }
                mVarA2 = z4.a(mVarA4);
                z4.b(mVarA2, d0VarI, companion.e());
                z4.b(mVarA2, i0VarF2, companion.g());
                function2B2 = companion.b();
                if (mVarA2.getInserting() || !Intrinsics.areEqual(mVarA2.N(), Integer.valueOf(iA2))) {
                    mVarA2.G(Integer.valueOf(iA2));
                    mVarA2.c(Integer.valueOf(iA2), function2B2);
                }
                z4.b(mVarA2, eVarE2, companion.f());
                androidx.compose.foundation.layout.w wVar = androidx.compose.foundation.layout.w.f3820a;
                function4.invoke(wVar, mVarA4, Integer.valueOf(((i11 >> 6) & 112) | 6));
                mVarA4.i();
                e eVarB2 = i.b(companion2, "badge");
                int i12 = ((i8 << 9) & 7168) | 6;
                d0 d0VarI2 = q.i(companion3.o(), false);
                iA3 = p008n1.h.a(mVarA4, 0);
                p008n1.i0 i0VarF3 = mVarA4.f();
                e eVarE3 = c.e(mVarA4, eVarB2);
                function0A3 = companion.a();
                if (mVarA4.B() == null) {
                    p008n1.h.d();
                }
                mVarA4.k();
                if (mVarA4.getInserting()) {
                    mVarA4.T(function0A3);
                } else {
                    mVarA4.g();
                }
                mVarA3 = z4.a(mVarA4);
                z4.b(mVarA3, d0VarI2, companion.e());
                z4.b(mVarA3, i0VarF3, companion.g());
                function2B3 = companion.b();
                if (mVarA3.getInserting() || !Intrinsics.areEqual(mVarA3.N(), Integer.valueOf(iA3))) {
                    mVarA3.G(Integer.valueOf(iA3));
                    mVarA3.c(Integer.valueOf(iA3), function2B3);
                }
                z4.b(mVarA3, eVarE3, companion.f());
                function3.invoke(wVar, mVarA4, Integer.valueOf(((i12 >> 6) & 112) | 6));
                mVarA4.i();
                mVarA4.i();
                if (w.P()) {
                    w.X();
                }
            } else {
                mVarA4.n();
                eVar3 = eVar2;
            }
            w3VarC = mVarA4.C();
            if (w3VarC != null) {
                final e eVar4 = eVar3;
                w3VarC.a(new Function2() { // from class: i1.c0
                    public final Object invoke(Object obj, Object obj2) {
                        return Function1.f(function3, eVar4, function4, i6, i7, (m) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i8 |= 48;
        eVar2 = eVar;
        if ((i7 & 4) != 0) {
            i8 |= 384;
        } else if ((i6 & 384) == 0) {
            if (mVarA4.P(function4)) {
                i9 = 256;
            } else {
                i9 = 128;
            }
            i8 |= i9;
        }
        if ((i8 & 147) != 146) {
            z5 = true;
        } else {
            z5 = false;
        }
        if (mVarA4.e(z5, i8 & 1)) {
            if (i10 != 0) {
                eVar3 = e.INSTANCE;
            } else {
                eVar3 = eVar2;
            }
            if (w.P()) {
                w.Y(-1693825945, i8, -1, "androidx.compose.material3.BadgedBox (Badge.kt:67)");
            }
            objN = mVarA4.N();
            if (objN == m.INSTANCE.a()) {
                objN = b.f13111a;
                mVarA4.G(objN);
            }
            d0 d0Var2 = (d0) objN;
            iA = p008n1.h.a(mVarA4, 0);
            p008n1.i0 i0VarF4 = mVarA4.f();
            e eVarE4 = c.e(mVarA4, eVar3);
            z2.g.Companion companion4 = z2.g.INSTANCE;
            function0A = companion4.a();
            if (mVarA4.B() == null) {
                p008n1.h.d();
            }
            mVarA4.k();
            if (mVarA4.getInserting()) {
                mVarA4.T(function0A);
            } else {
                mVarA4.g();
            }
            mVarA = z4.a(mVarA4);
            z4.b(mVarA, d0Var2, companion4.e());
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
            e.Companion companion5 = e.INSTANCE;
            e eVarB3 = i.b(companion5, "anchor");
            b2.e.Companion companion6 = b2.e.INSTANCE;
            int i13 = ((i8 << 3) & 7168) | 54;
            d0 d0VarI3 = q.i(companion6.e(), false);
            iA2 = p008n1.h.a(mVarA4, 0);
            p008n1.i0 i0VarF5 = mVarA4.f();
            e eVarE5 = c.e(mVarA4, eVarB3);
            function0A2 = companion4.a();
            if (mVarA4.B() == null) {
                p008n1.h.d();
            }
            mVarA4.k();
            if (mVarA4.getInserting()) {
                mVarA4.T(function0A2);
            } else {
                mVarA4.g();
            }
            mVarA2 = z4.a(mVarA4);
            z4.b(mVarA2, d0VarI3, companion4.e());
            z4.b(mVarA2, i0VarF5, companion4.g());
            function2B2 = companion4.b();
            if (mVarA2.getInserting()) {
                mVarA2.G(Integer.valueOf(iA2));
                mVarA2.c(Integer.valueOf(iA2), function2B2);
            } else {
                mVarA2.G(Integer.valueOf(iA2));
                mVarA2.c(Integer.valueOf(iA2), function2B2);
            }
            z4.b(mVarA2, eVarE5, companion4.f());
            androidx.compose.foundation.layout.w wVar2 = androidx.compose.foundation.layout.w.f3820a;
            function4.invoke(wVar2, mVarA4, Integer.valueOf(((i13 >> 6) & 112) | 6));
            mVarA4.i();
            e eVarB4 = i.b(companion5, "badge");
            int i14 = ((i8 << 9) & 7168) | 6;
            d0 d0VarI4 = q.i(companion6.o(), false);
            iA3 = p008n1.h.a(mVarA4, 0);
            p008n1.i0 i0VarF6 = mVarA4.f();
            e eVarE6 = c.e(mVarA4, eVarB4);
            function0A3 = companion4.a();
            if (mVarA4.B() == null) {
                p008n1.h.d();
            }
            mVarA4.k();
            if (mVarA4.getInserting()) {
                mVarA4.T(function0A3);
            } else {
                mVarA4.g();
            }
            mVarA3 = z4.a(mVarA4);
            z4.b(mVarA3, d0VarI4, companion4.e());
            z4.b(mVarA3, i0VarF6, companion4.g());
            function2B3 = companion4.b();
            if (mVarA3.getInserting()) {
                mVarA3.G(Integer.valueOf(iA3));
                mVarA3.c(Integer.valueOf(iA3), function2B3);
            } else {
                mVarA3.G(Integer.valueOf(iA3));
                mVarA3.c(Integer.valueOf(iA3), function2B3);
            }
            z4.b(mVarA3, eVarE6, companion4.f());
            function3.invoke(wVar2, mVarA4, Integer.valueOf(((i14 >> 6) & 112) | 6));
            mVarA4.i();
            mVarA4.i();
            if (w.P()) {
                w.X();
            }
        } else {
            mVarA4.n();
            eVar3 = eVar2;
        }
        w3VarC = mVarA4.C();
        if (w3VarC != null) {
            final e eVar5 = eVar3;
            w3VarC.a(new Function2() { // from class: i1.c0
                public final Object invoke(Object obj, Object obj2) {
                    return Function1.f(function3, eVar5, function4, i6, i7, (m) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit f(Function3 function3, e eVar, Function3 function4, int i6, int i7, m mVar, int i8) {
        e(function3, eVar, function4, mVar, b3.a(i6 | 1), i7);
        return Unit.INSTANCE;
    }

    @NotNull
    public static final i0 g() {
        return f13108f;
    }

    public static final float h() {
        return f13106d;
    }

    @NotNull
    public static final d i() {
        return f13107e;
    }

    public static final float j() {
        return f13104b;
    }

    public static final float k() {
        return f13105c;
    }
}
