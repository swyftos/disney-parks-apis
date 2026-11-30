package kotlin;

import androidx.compose.foundation.layout.c3;
import androidx.compose.foundation.layout.g3;
import androidx.compose.foundation.layout.i3;
import androidx.compose.foundation.layout.j;
import androidx.compose.foundation.layout.l3;
import androidx.compose.foundation.layout.p2;
import androidx.compose.foundation.layout.q;
import androidx.compose.ui.c;
import androidx.compose.ui.e;
import androidx.compose.ui.graphics.x1;
import f0.l;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p002g3.g0;
import p002g3.u;
import p008n1.b3;
import p008n1.h0;
import p008n1.i0;
import p008n1.m;
import p008n1.w;
import p008n1.w3;
import p008n1.x2;
import p008n1.z4;
import v1.v;
import x2.d0;
import x3.h;
import z2.g;

/* JADX INFO: renamed from: c1.n3, reason: from Kotlin metadata and case insensitive filesystem */
/* JADX INFO: loaded from: dlr-dex\classes.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\t\u001ai\u0010\u000f\u001a\u00020\u00012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u00002\b\b\u0002\u0010\u0004\u001a\u00020\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00052\b\b\u0002\u0010\b\u001a\u00020\u00072\b\b\u0002\u0010\n\u001a\u00020\t2\b\b\u0002\u0010\u000b\u001a\u00020\t2\b\b\u0002\u0010\r\u001a\u00020\f2\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00010\u0000H\u0007¢\u0006\u0004\b\u000f\u0010\u0010\u001a{\u0010\u0013\u001a\u00020\u00012\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00010\u00002\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u00002\b\b\u0002\u0010\u0004\u001a\u00020\u00032\u0010\b\u0002\u0010\u0012\u001a\n\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u00002\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00052\b\b\u0002\u0010\b\u001a\u00020\u00072\b\b\u0002\u0010\n\u001a\u00020\t2\b\b\u0002\u0010\u000b\u001a\u00020\t2\b\b\u0002\u0010\r\u001a\u00020\fH\u0007¢\u0006\u0004\b\u0013\u0010\u0014\"\u0014\u0010\u0018\u001a\u00020\u00158\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017\"\u0014\u0010\u001a\u001a\u00020\u00158\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010\u0017\"\u0014\u0010\u001c\u001a\u00020\u00158\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010\u0017\"\u0014\u0010\u001d\u001a\u00020\u00158\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u0017¨\u0006\u001e"}, d2 = {"Lkotlin/Function0;", "", "onClick", "Landroidx/compose/ui/e;", "modifier", "Lf0/m;", "interactionSource", "Landroidx/compose/ui/graphics/x1;", "shape", "Landroidx/compose/ui/graphics/i0;", "backgroundColor", "contentColor", "Lc1/i3;", "elevation", "content", "f", "(Lkotlin/jvm/functions/Function0;Landroidx/compose/ui/e;Lf0/m;Landroidx/compose/ui/graphics/x1;JJLc1/i3;Lkotlin/jvm/functions/Function2;Ln1/m;II)V", "text", "icon", "d", "(Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function0;Landroidx/compose/ui/e;Lkotlin/jvm/functions/Function2;Lf0/m;Landroidx/compose/ui/graphics/x1;JJLc1/i3;Ln1/m;II)V", "Lx3/h;", "a", "F", "FabSize", "b", "ExtendedFabSize", "c", "ExtendedFabIconPadding", "ExtendedFabTextPadding", "material"}, k = 2, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nFloatingActionButton.kt\nKotlin\n*S Kotlin\n*F\n+ 1 FloatingActionButton.kt\nandroidx/compose/material/FloatingActionButtonKt\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 3 Dp.kt\nandroidx/compose/ui/unit/DpKt\n*L\n1#1,398:1\n1282#2,6:399\n1282#2,6:405\n113#3:411\n113#3:412\n113#3:413\n113#3:414\n*S KotlinDebug\n*F\n+ 1 FloatingActionButton.kt\nandroidx/compose/material/FloatingActionButtonKt\n*L\n93#1:399,6\n96#1:405,6\n394#1:411\n395#1:412\n396#1:413\n397#1:414\n*E\n"})
public final class C0301n3 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final float f9445a = h.h(56);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final float f9446b = h.h(48);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final float f9447c = h.h(12);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final float f9448d = h.h(20);

    /* JADX INFO: renamed from: c1.n3$a */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nFloatingActionButton.kt\nKotlin\n*S Kotlin\n*F\n+ 1 FloatingActionButton.kt\nandroidx/compose/material/FloatingActionButtonKt$ExtendedFloatingActionButton$1\n+ 2 Row.kt\nandroidx/compose/foundation/layout/RowKt\n+ 3 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 4 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 5 Composer.kt\nandroidx/compose/runtime/Updater\n*L\n1#1,398:1\n99#2:399\n96#2,9:400\n106#2:439\n79#3,6:409\n86#3,3:424\n89#3,2:433\n93#3:438\n347#4,9:415\n356#4,3:435\n4206#5,6:427\n*S KotlinDebug\n*F\n+ 1 FloatingActionButton.kt\nandroidx/compose/material/FloatingActionButtonKt$ExtendedFloatingActionButton$1\n*L\n171#1:399\n171#1:400,9\n171#1:439\n171#1:409,6\n171#1:424,3\n171#1:433,2\n171#1:438\n171#1:415,9\n171#1:435,3\n171#1:427,6\n*E\n"})
    static final class a implements Function2<m, Integer, Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Function2<m, Integer, Unit> f9449a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ Function2<m, Integer, Unit> f9450b;

        /* JADX WARN: Multi-variable type inference failed */
        a(Function2<? super m, ? super Integer, Unit> function2, Function2<? super m, ? super Integer, Unit> function3) {
            this.f9449a = function2;
            this.f9450b = function3;
        }

        public final void a(m mVar, int i6) {
            if (!mVar.e((i6 & 3) != 2, i6 & 1)) {
                mVar.n();
                return;
            }
            if (w.P()) {
                w.Y(-555697957, i6, -1, "androidx.compose.material.ExtendedFloatingActionButton.<anonymous> (FloatingActionButton.kt:169)");
            }
            float f6 = this.f9449a == null ? C0301n3.f9448d : C0301n3.f9447c;
            e.Companion companion = e.INSTANCE;
            e eVarR = p2.r(companion, f6, 0.0f, C0301n3.f9448d, 0.0f, 10, null);
            b2.e.c cVarI = b2.e.INSTANCE.i();
            Function2<m, Integer, Unit> function2 = this.f9449a;
            Function2<m, Integer, Unit> function3 = this.f9450b;
            d0 d0VarB = c3.b(j.f3637a.j(), cVarI, mVar, 48);
            int iA = p008n1.h.a(mVar, 0);
            i0 i0VarF = mVar.f();
            e eVarE = c.e(mVar, eVarR);
            g.Companion companion2 = g.INSTANCE;
            Function0<g> function0A = companion2.a();
            if (mVar.B() == null) {
                p008n1.h.d();
            }
            mVar.k();
            if (mVar.getInserting()) {
                mVar.T(function0A);
            } else {
                mVar.g();
            }
            m mVarA = z4.a(mVar);
            z4.b(mVarA, d0VarB, companion2.e());
            z4.b(mVarA, i0VarF, companion2.g());
            Function2<g, Integer, Unit> function2B = companion2.b();
            if (mVarA.getInserting() || !Intrinsics.areEqual(mVarA.N(), Integer.valueOf(iA))) {
                mVarA.G(Integer.valueOf(iA));
                mVarA.c(Integer.valueOf(iA), function2B);
            }
            z4.b(mVarA, eVarE, companion2.f());
            g3 g3Var = g3.f3574a;
            if (function2 != null) {
                mVar.s(185611238);
                function2.invoke(mVar, 0);
                l3.a(i3.w(companion, C0301n3.f9447c), mVar, 6);
                mVar.q();
            } else {
                mVar.s(185708299);
                mVar.q();
            }
            function3.invoke(mVar, 0);
            mVar.i();
            if (w.P()) {
                w.X();
            }
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            a((m) obj, ((Number) obj2).intValue());
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: c1.n3$b */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    static final class b implements Function2<m, Integer, Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ long f9451a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ Function2<m, Integer, Unit> f9452b;

        /* JADX INFO: renamed from: c1.n3$b$a */
        @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
        static final class a implements Function2<m, Integer, Unit> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ Function2<m, Integer, Unit> f9453a;

            /* JADX INFO: renamed from: c1.n3$b$a$a, reason: collision with other inner class name */
            @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
            @SourceDebugExtension({"SMAP\nFloatingActionButton.kt\nKotlin\n*S Kotlin\n*F\n+ 1 FloatingActionButton.kt\nandroidx/compose/material/FloatingActionButtonKt$FloatingActionButton$2$1$1\n+ 2 Box.kt\nandroidx/compose/foundation/layout/BoxKt\n+ 3 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 4 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 5 Composer.kt\nandroidx/compose/runtime/Updater\n*L\n1#1,398:1\n70#2:399\n68#2,8:400\n77#2:438\n79#3,6:408\n86#3,3:423\n89#3,2:432\n93#3:437\n347#4,9:414\n356#4,3:434\n4206#5,6:426\n*S KotlinDebug\n*F\n+ 1 FloatingActionButton.kt\nandroidx/compose/material/FloatingActionButtonKt$FloatingActionButton$2$1$1\n*L\n105#1:399\n105#1:400,8\n105#1:438\n105#1:408,6\n105#1:423,3\n105#1:432,2\n105#1:437\n105#1:414,9\n105#1:434,3\n105#1:426,6\n*E\n"})
            static final class C0124a implements Function2<m, Integer, Unit> {

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                final /* synthetic */ Function2<m, Integer, Unit> f9454a;

                /* JADX WARN: Multi-variable type inference failed */
                C0124a(Function2<? super m, ? super Integer, Unit> function2) {
                    this.f9454a = function2;
                }

                public final void a(m mVar, int i6) {
                    if (!mVar.e((i6 & 3) != 2, i6 & 1)) {
                        mVar.n();
                        return;
                    }
                    if (w.P()) {
                        w.Y(-1686273317, i6, -1, "androidx.compose.material.FloatingActionButton.<anonymous>.<anonymous>.<anonymous> (FloatingActionButton.kt:104)");
                    }
                    e eVarA = i3.a(e.INSTANCE, C0301n3.f9445a, C0301n3.f9445a);
                    b2.e eVarE = b2.e.INSTANCE.e();
                    Function2<m, Integer, Unit> function2 = this.f9454a;
                    d0 d0VarI = q.i(eVarE, false);
                    int iA = p008n1.h.a(mVar, 0);
                    i0 i0VarF = mVar.f();
                    e eVarE2 = c.e(mVar, eVarA);
                    g.Companion companion = g.INSTANCE;
                    Function0<g> function0A = companion.a();
                    if (mVar.B() == null) {
                        p008n1.h.d();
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
                    if (mVarA.getInserting() || !Intrinsics.areEqual(mVarA.N(), Integer.valueOf(iA))) {
                        mVarA.G(Integer.valueOf(iA));
                        mVarA.c(Integer.valueOf(iA), function2B);
                    }
                    z4.b(mVarA, eVarE2, companion.f());
                    androidx.compose.foundation.layout.w wVar = androidx.compose.foundation.layout.w.f3820a;
                    function2.invoke(mVar, 0);
                    mVar.i();
                    if (w.P()) {
                        w.X();
                    }
                }

                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                    a((m) obj, ((Number) obj2).intValue());
                    return Unit.INSTANCE;
                }
            }

            /* JADX WARN: Multi-variable type inference failed */
            a(Function2<? super m, ? super Integer, Unit> function2) {
                this.f9453a = function2;
            }

            public final void a(m mVar, int i6) {
                if (!mVar.e((i6 & 3) != 2, i6 & 1)) {
                    mVar.n();
                    return;
                }
                if (w.P()) {
                    w.Y(-1072292694, i6, -1, "androidx.compose.material.FloatingActionButton.<anonymous>.<anonymous> (FloatingActionButton.kt:103)");
                }
                oa.j(z3.f10204a.c(mVar, 6).getButton(), v.e(-1686273317, true, new C0124a(this.f9453a), mVar, 54), mVar, 48);
                if (w.P()) {
                    w.X();
                }
            }

            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                a((m) obj, ((Number) obj2).intValue());
                return Unit.INSTANCE;
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        b(long j6, Function2<? super m, ? super Integer, Unit> function2) {
            this.f9451a = j6;
            this.f9452b = function2;
        }

        public final void a(m mVar, int i6) {
            if (!mVar.e((i6 & 3) != 2, i6 & 1)) {
                mVar.n();
                return;
            }
            if (w.P()) {
                w.Y(-1823447062, i6, -1, "androidx.compose.material.FloatingActionButton.<anonymous> (FloatingActionButton.kt:102)");
            }
            h0.c(u0.c().d(Float.valueOf(androidx.compose.ui.graphics.i0.t(this.f9451a))), v.e(-1072292694, true, new a(this.f9452b), mVar, 54), mVar, x2.f19849i | 48);
            if (w.P()) {
                w.X();
            }
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            a((m) obj, ((Number) obj2).intValue());
            return Unit.INSTANCE;
        }
    }

    /* JADX WARN: Code duplicated, block: B:100:0x010d  */
    /* JADX WARN: Code duplicated, block: B:101:0x010f  */
    /* JADX WARN: Code duplicated, block: B:104:0x0118  */
    /* JADX WARN: Code duplicated, block: B:106:0x012c  */
    /* JADX WARN: Code duplicated, block: B:123:0x015d A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:124:0x015f  */
    /* JADX WARN: Code duplicated, block: B:127:0x0165  */
    /* JADX WARN: Code duplicated, block: B:129:0x0168  */
    /* JADX WARN: Code duplicated, block: B:132:0x016d  */
    /* JADX WARN: Code duplicated, block: B:135:0x0188  */
    /* JADX WARN: Code duplicated, block: B:136:0x0198  */
    /* JADX WARN: Code duplicated, block: B:139:0x019f  */
    /* JADX WARN: Code duplicated, block: B:140:0x01aa  */
    /* JADX WARN: Code duplicated, block: B:143:0x01b0  */
    /* JADX WARN: Code duplicated, block: B:145:0x01e1  */
    /* JADX WARN: Code duplicated, block: B:148:0x01f0  */
    /* JADX WARN: Code duplicated, block: B:151:0x024c  */
    /* JADX WARN: Code duplicated, block: B:153:0x025e  */
    /* JADX WARN: Code duplicated, block: B:156:0x0274  */
    /* JADX WARN: Code duplicated, block: B:158:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:36:0x0060  */
    /* JADX WARN: Code duplicated, block: B:38:0x0065  */
    /* JADX WARN: Code duplicated, block: B:40:0x0069  */
    /* JADX WARN: Code duplicated, block: B:42:0x0071  */
    /* JADX WARN: Code duplicated, block: B:43:0x0074  */
    /* JADX WARN: Code duplicated, block: B:47:0x007b  */
    /* JADX WARN: Code duplicated, block: B:49:0x0080  */
    /* JADX WARN: Code duplicated, block: B:51:0x0084  */
    /* JADX WARN: Code duplicated, block: B:53:0x008c  */
    /* JADX WARN: Code duplicated, block: B:54:0x008f  */
    /* JADX WARN: Code duplicated, block: B:58:0x0097  */
    /* JADX WARN: Code duplicated, block: B:60:0x009b  */
    /* JADX WARN: Code duplicated, block: B:62:0x00a3  */
    /* JADX WARN: Code duplicated, block: B:63:0x00a6  */
    /* JADX WARN: Code duplicated, block: B:66:0x00ac  */
    /* JADX WARN: Code duplicated, block: B:69:0x00b3  */
    /* JADX WARN: Code duplicated, block: B:71:0x00b9  */
    /* JADX WARN: Code duplicated, block: B:74:0x00c2  */
    /* JADX WARN: Code duplicated, block: B:76:0x00c6  */
    /* JADX WARN: Code duplicated, block: B:79:0x00ce  */
    /* JADX WARN: Code duplicated, block: B:81:0x00d4  */
    /* JADX WARN: Code duplicated, block: B:84:0x00dd  */
    /* JADX WARN: Code duplicated, block: B:86:0x00e1  */
    /* JADX WARN: Code duplicated, block: B:89:0x00e8  */
    /* JADX WARN: Code duplicated, block: B:91:0x00ec  */
    /* JADX WARN: Code duplicated, block: B:93:0x00f4  */
    /* JADX WARN: Code duplicated, block: B:94:0x00f7  */
    /* JADX WARN: Code duplicated, block: B:97:0x00fe  */
    public static final void d(@NotNull final Function2<? super m, ? super Integer, Unit> function2, @NotNull final Function0<Unit> function0, @Nullable e eVar, @Nullable Function2<? super m, ? super Integer, Unit> function3, @Nullable f0.m mVar, @Nullable x1 x1Var, long j6, long j7, @Nullable i3 i3Var, @Nullable m mVar2, final int i6, final int i7) {
        int i8;
        Function0<Unit> function1;
        e eVar2;
        int i9;
        Function2<? super m, ? super Integer, Unit> function4;
        int i10;
        int i11;
        f0.m mVar3;
        int i12;
        x1 x1VarB;
        final i3 i3Var2;
        boolean z5;
        final e eVar3;
        m mVar4;
        final Function2<? super m, ? super Integer, Unit> function5;
        final f0.m mVar5;
        final x1 x1Var2;
        final long j8;
        final long j9;
        w3 w3VarC;
        int i13;
        long jL;
        long jD;
        m mVar6;
        i3 i3VarA;
        long j10;
        long j11;
        int i14;
        int i15;
        m mVarA = mVar2.A(-1506973027);
        if ((i7 & 1) != 0) {
            i8 = i6 | 6;
        } else if ((i6 & 6) == 0) {
            i8 = (mVarA.P(function2) ? 4 : 2) | i6;
        } else {
            i8 = i6;
        }
        if ((i7 & 2) != 0) {
            i8 |= 48;
            function1 = function0;
        } else {
            function1 = function0;
            if ((i6 & 48) == 0) {
                i8 |= mVarA.P(function1) ? 32 : 16;
            }
        }
        int i16 = i7 & 4;
        if (i16 == 0) {
            if ((i6 & 384) == 0) {
                eVar2 = eVar;
                i8 |= mVarA.changed(eVar2) ? 256 : 128;
            }
            i9 = i7 & 8;
            if (i9 != 0) {
                if ((i6 & 3072) == 0) {
                    function4 = function3;
                    if (mVarA.P(function4)) {
                        i10 = 2048;
                    } else {
                        i10 = 1024;
                    }
                    i8 |= i10;
                }
                i11 = i7 & 16;
                if (i11 != 0) {
                    if ((i6 & 24576) == 0) {
                        mVar3 = mVar;
                        if (mVarA.changed(mVar3)) {
                            i12 = 16384;
                        } else {
                            i12 = 8192;
                        }
                        i8 |= i12;
                    }
                    if ((196608 & i6) == 0) {
                        if ((i7 & 32) == 0) {
                            x1VarB = x1Var;
                            int i17 = mVarA.changed(x1VarB) ? 131072 : 65536;
                            i8 |= i17;
                        } else {
                            x1VarB = x1Var;
                        }
                        i8 |= i17;
                    } else {
                        x1VarB = x1Var;
                    }
                    if ((1572864 & i6) != 0) {
                        if ((i7 & 64) == 0 || !mVarA.x(j6)) {
                            i15 = 524288;
                        } else {
                            i15 = 1048576;
                        }
                        i8 |= i15;
                    }
                    if ((i6 & 12582912) != 0) {
                        if ((i7 & 128) == 0 || !mVarA.x(j7)) {
                            i14 = 4194304;
                        } else {
                            i14 = 8388608;
                        }
                        i8 |= i14;
                    }
                    if ((100663296 & i6) == 0) {
                        if ((i7 & 256) == 0) {
                            i3Var2 = i3Var;
                            int i18 = mVarA.changed(i3Var2) ? 67108864 : 33554432;
                            i8 |= i18;
                        } else {
                            i3Var2 = i3Var;
                        }
                        i8 |= i18;
                    } else {
                        i3Var2 = i3Var;
                    }
                    if ((i8 & 38347923) != 38347922) {
                        z5 = true;
                    } else {
                        z5 = false;
                    }
                    if (mVarA.e(z5, i8 & 1)) {
                        mVarA.Q();
                        if ((i6 & 1) != 0 || mVarA.p()) {
                            if (i16 != 0) {
                                eVar2 = e.INSTANCE;
                            }
                            if (i9 != 0) {
                                function4 = null;
                            }
                            if (i11 != 0) {
                                mVar3 = null;
                            }
                            if ((i7 & 32) != 0) {
                                i8 &= -458753;
                                x1VarB = z3.f10204a.b(mVarA, 6).getSmall().b(o0.c.a(50));
                            }
                            if ((i7 & 64) != 0) {
                                i13 = i8 & (-3670017);
                                jL = z3.f10204a.a(mVarA, 6).l();
                            } else {
                                i13 = i8;
                                jL = j6;
                            }
                            if ((i7 & 128) != 0) {
                                jD = n0.d(jL, mVarA, (i13 >> 18) & 14);
                                i13 &= -29360129;
                            } else {
                                jD = j7;
                            }
                            if ((i7 & 256) != 0) {
                                mVar6 = mVarA;
                                i13 &= -234881025;
                                i3VarA = h3.f9053a.a(0.0f, 0.0f, 0.0f, 0.0f, mVarA, 24576, 15);
                            } else {
                                mVar6 = mVarA;
                                i3VarA = i3Var2;
                            }
                            j10 = jD;
                            j11 = jL;
                            i8 = i13;
                        } else {
                            mVarA.n();
                            if ((i7 & 32) != 0) {
                                i8 &= -458753;
                            }
                            if ((i7 & 64) != 0) {
                                i8 &= -3670017;
                            }
                            if ((i7 & 128) != 0) {
                                i8 &= -29360129;
                            }
                            if ((i7 & 256) != 0) {
                                i8 &= -234881025;
                            }
                            j11 = j6;
                            j10 = j7;
                            mVar6 = mVarA;
                            mVar3 = mVar3;
                            i3VarA = i3Var2;
                        }
                        x1 x1Var3 = x1VarB;
                        mVar6.H();
                        if (w.P()) {
                            w.Y(-1506973027, i8, -1, "androidx.compose.material.ExtendedFloatingActionButton (FloatingActionButton.kt:159)");
                        }
                        float f6 = f9446b;
                        int i19 = i8 >> 6;
                        f(function1, i3.v(eVar2, f6, f6, 0.0f, 0.0f, 12, null), mVar3, x1Var3, j11, j10, i3VarA, v.e(-555697957, true, new a(function4, function2), mVar6, 54), mVar6, 12582912 | ((i8 >> 3) & 14) | (i19 & 896) | (i19 & 7168) | (57344 & i19) | (458752 & i19) | (i19 & 3670016), 0);
                        if (w.P()) {
                            w.X();
                        }
                        eVar3 = eVar2;
                        mVar4 = mVar6;
                        function5 = function4;
                        mVar5 = mVar3;
                        x1Var2 = x1Var3;
                        j8 = j11;
                        j9 = j10;
                        i3Var2 = i3VarA;
                    } else {
                        mVarA.n();
                        eVar3 = eVar2;
                        mVar4 = mVarA;
                        function5 = function4;
                        mVar5 = mVar3;
                        x1Var2 = x1VarB;
                        j8 = j6;
                        j9 = j7;
                    }
                    w3VarC = mVar4.C();
                    if (w3VarC != null) {
                        w3VarC.a(new Function2() { // from class: c1.m3
                            public final Object invoke(Object obj, Object obj2) {
                                return C0301n3.e(function2, function0, eVar3, function5, mVar5, x1Var2, j8, j9, i3Var2, i6, i7, (m) obj, ((Integer) obj2).intValue());
                            }
                        });
                    }
                }
                i8 |= 24576;
                mVar3 = mVar;
                if ((196608 & i6) == 0) {
                    if ((i7 & 32) == 0) {
                        x1VarB = x1Var;
                        if (mVarA.changed(x1VarB)) {
                        }
                        i8 |= i17;
                    } else {
                        x1VarB = x1Var;
                    }
                    i8 |= i17;
                } else {
                    x1VarB = x1Var;
                }
                if ((1572864 & i6) != 0) {
                    if ((i7 & 64) == 0) {
                        i15 = 524288;
                    } else {
                        i15 = 524288;
                    }
                    i8 |= i15;
                }
                if ((i6 & 12582912) != 0) {
                    if ((i7 & 128) == 0) {
                        i14 = 4194304;
                    } else {
                        i14 = 4194304;
                    }
                    i8 |= i14;
                }
                if ((100663296 & i6) == 0) {
                    if ((i7 & 256) == 0) {
                        i3Var2 = i3Var;
                        if (mVarA.changed(i3Var2)) {
                        }
                        i8 |= i18;
                    } else {
                        i3Var2 = i3Var;
                    }
                    i8 |= i18;
                } else {
                    i3Var2 = i3Var;
                }
                if ((i8 & 38347923) != 38347922) {
                    z5 = true;
                } else {
                    z5 = false;
                }
                if (mVarA.e(z5, i8 & 1)) {
                    mVarA.Q();
                    if ((i6 & 1) != 0) {
                        if (i16 != 0) {
                            eVar2 = e.INSTANCE;
                        }
                        if (i9 != 0) {
                            function4 = null;
                        }
                        if (i11 != 0) {
                            mVar3 = null;
                        }
                        if ((i7 & 32) != 0) {
                            i8 &= -458753;
                            x1VarB = z3.f10204a.b(mVarA, 6).getSmall().b(o0.c.a(50));
                        }
                        if ((i7 & 64) != 0) {
                            i13 = i8 & (-3670017);
                            jL = z3.f10204a.a(mVarA, 6).l();
                        } else {
                            i13 = i8;
                            jL = j6;
                        }
                        if ((i7 & 128) != 0) {
                            jD = n0.d(jL, mVarA, (i13 >> 18) & 14);
                            i13 &= -29360129;
                        } else {
                            jD = j7;
                        }
                        if ((i7 & 256) != 0) {
                            mVar6 = mVarA;
                            i13 &= -234881025;
                            i3VarA = h3.f9053a.a(0.0f, 0.0f, 0.0f, 0.0f, mVarA, 24576, 15);
                        } else {
                            mVar6 = mVarA;
                            i3VarA = i3Var2;
                        }
                        j10 = jD;
                        j11 = jL;
                        i8 = i13;
                    } else {
                        if (i16 != 0) {
                            eVar2 = e.INSTANCE;
                        }
                        if (i9 != 0) {
                            function4 = null;
                        }
                        if (i11 != 0) {
                            mVar3 = null;
                        }
                        if ((i7 & 32) != 0) {
                            i8 &= -458753;
                            x1VarB = z3.f10204a.b(mVarA, 6).getSmall().b(o0.c.a(50));
                        }
                        if ((i7 & 64) != 0) {
                            i13 = i8 & (-3670017);
                            jL = z3.f10204a.a(mVarA, 6).l();
                        } else {
                            i13 = i8;
                            jL = j6;
                        }
                        if ((i7 & 128) != 0) {
                            jD = n0.d(jL, mVarA, (i13 >> 18) & 14);
                            i13 &= -29360129;
                        } else {
                            jD = j7;
                        }
                        if ((i7 & 256) != 0) {
                            mVar6 = mVarA;
                            i13 &= -234881025;
                            i3VarA = h3.f9053a.a(0.0f, 0.0f, 0.0f, 0.0f, mVarA, 24576, 15);
                        } else {
                            mVar6 = mVarA;
                            i3VarA = i3Var2;
                        }
                        j10 = jD;
                        j11 = jL;
                        i8 = i13;
                    }
                    x1 x1Var4 = x1VarB;
                    mVar6.H();
                    if (w.P()) {
                        w.Y(-1506973027, i8, -1, "androidx.compose.material.ExtendedFloatingActionButton (FloatingActionButton.kt:159)");
                    }
                    float f7 = f9446b;
                    int i110 = i8 >> 6;
                    f(function1, i3.v(eVar2, f7, f7, 0.0f, 0.0f, 12, null), mVar3, x1Var4, j11, j10, i3VarA, v.e(-555697957, true, new a(function4, function2), mVar6, 54), mVar6, 12582912 | ((i8 >> 3) & 14) | (i110 & 896) | (i110 & 7168) | (57344 & i110) | (458752 & i110) | (i110 & 3670016), 0);
                    if (w.P()) {
                        w.X();
                    }
                    eVar3 = eVar2;
                    mVar4 = mVar6;
                    function5 = function4;
                    mVar5 = mVar3;
                    x1Var2 = x1Var4;
                    j8 = j11;
                    j9 = j10;
                    i3Var2 = i3VarA;
                } else {
                    mVarA.n();
                    eVar3 = eVar2;
                    mVar4 = mVarA;
                    function5 = function4;
                    mVar5 = mVar3;
                    x1Var2 = x1VarB;
                    j8 = j6;
                    j9 = j7;
                }
                w3VarC = mVar4.C();
                if (w3VarC != null) {
                    w3VarC.a(new Function2() { // from class: c1.m3
                        public final Object invoke(Object obj, Object obj2) {
                            return C0301n3.e(function2, function0, eVar3, function5, mVar5, x1Var2, j8, j9, i3Var2, i6, i7, (m) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i8 |= 3072;
            function4 = function3;
            i11 = i7 & 16;
            if (i11 != 0) {
                if ((i6 & 24576) == 0) {
                    mVar3 = mVar;
                    if (mVarA.changed(mVar3)) {
                        i12 = 16384;
                    } else {
                        i12 = 8192;
                    }
                    i8 |= i12;
                }
                if ((196608 & i6) == 0) {
                    if ((i7 & 32) == 0) {
                        x1VarB = x1Var;
                        if (mVarA.changed(x1VarB)) {
                        }
                        i8 |= i17;
                    } else {
                        x1VarB = x1Var;
                    }
                    i8 |= i17;
                } else {
                    x1VarB = x1Var;
                }
                if ((1572864 & i6) != 0) {
                    if ((i7 & 64) == 0) {
                        i15 = 524288;
                    } else {
                        i15 = 524288;
                    }
                    i8 |= i15;
                }
                if ((i6 & 12582912) != 0) {
                    if ((i7 & 128) == 0) {
                        i14 = 4194304;
                    } else {
                        i14 = 4194304;
                    }
                    i8 |= i14;
                }
                if ((100663296 & i6) == 0) {
                    if ((i7 & 256) == 0) {
                        i3Var2 = i3Var;
                        if (mVarA.changed(i3Var2)) {
                        }
                        i8 |= i18;
                    } else {
                        i3Var2 = i3Var;
                    }
                    i8 |= i18;
                } else {
                    i3Var2 = i3Var;
                }
                if ((i8 & 38347923) != 38347922) {
                    z5 = true;
                } else {
                    z5 = false;
                }
                if (mVarA.e(z5, i8 & 1)) {
                    mVarA.Q();
                    if ((i6 & 1) != 0) {
                        if (i16 != 0) {
                            eVar2 = e.INSTANCE;
                        }
                        if (i9 != 0) {
                            function4 = null;
                        }
                        if (i11 != 0) {
                            mVar3 = null;
                        }
                        if ((i7 & 32) != 0) {
                            i8 &= -458753;
                            x1VarB = z3.f10204a.b(mVarA, 6).getSmall().b(o0.c.a(50));
                        }
                        if ((i7 & 64) != 0) {
                            i13 = i8 & (-3670017);
                            jL = z3.f10204a.a(mVarA, 6).l();
                        } else {
                            i13 = i8;
                            jL = j6;
                        }
                        if ((i7 & 128) != 0) {
                            jD = n0.d(jL, mVarA, (i13 >> 18) & 14);
                            i13 &= -29360129;
                        } else {
                            jD = j7;
                        }
                        if ((i7 & 256) != 0) {
                            mVar6 = mVarA;
                            i13 &= -234881025;
                            i3VarA = h3.f9053a.a(0.0f, 0.0f, 0.0f, 0.0f, mVarA, 24576, 15);
                        } else {
                            mVar6 = mVarA;
                            i3VarA = i3Var2;
                        }
                        j10 = jD;
                        j11 = jL;
                        i8 = i13;
                    } else {
                        if (i16 != 0) {
                            eVar2 = e.INSTANCE;
                        }
                        if (i9 != 0) {
                            function4 = null;
                        }
                        if (i11 != 0) {
                            mVar3 = null;
                        }
                        if ((i7 & 32) != 0) {
                            i8 &= -458753;
                            x1VarB = z3.f10204a.b(mVarA, 6).getSmall().b(o0.c.a(50));
                        }
                        if ((i7 & 64) != 0) {
                            i13 = i8 & (-3670017);
                            jL = z3.f10204a.a(mVarA, 6).l();
                        } else {
                            i13 = i8;
                            jL = j6;
                        }
                        if ((i7 & 128) != 0) {
                            jD = n0.d(jL, mVarA, (i13 >> 18) & 14);
                            i13 &= -29360129;
                        } else {
                            jD = j7;
                        }
                        if ((i7 & 256) != 0) {
                            mVar6 = mVarA;
                            i13 &= -234881025;
                            i3VarA = h3.f9053a.a(0.0f, 0.0f, 0.0f, 0.0f, mVarA, 24576, 15);
                        } else {
                            mVar6 = mVarA;
                            i3VarA = i3Var2;
                        }
                        j10 = jD;
                        j11 = jL;
                        i8 = i13;
                    }
                    x1 x1Var5 = x1VarB;
                    mVar6.H();
                    if (w.P()) {
                        w.Y(-1506973027, i8, -1, "androidx.compose.material.ExtendedFloatingActionButton (FloatingActionButton.kt:159)");
                    }
                    float f8 = f9446b;
                    int i111 = i8 >> 6;
                    f(function1, i3.v(eVar2, f8, f8, 0.0f, 0.0f, 12, null), mVar3, x1Var5, j11, j10, i3VarA, v.e(-555697957, true, new a(function4, function2), mVar6, 54), mVar6, 12582912 | ((i8 >> 3) & 14) | (i111 & 896) | (i111 & 7168) | (57344 & i111) | (458752 & i111) | (i111 & 3670016), 0);
                    if (w.P()) {
                        w.X();
                    }
                    eVar3 = eVar2;
                    mVar4 = mVar6;
                    function5 = function4;
                    mVar5 = mVar3;
                    x1Var2 = x1Var5;
                    j8 = j11;
                    j9 = j10;
                    i3Var2 = i3VarA;
                } else {
                    mVarA.n();
                    eVar3 = eVar2;
                    mVar4 = mVarA;
                    function5 = function4;
                    mVar5 = mVar3;
                    x1Var2 = x1VarB;
                    j8 = j6;
                    j9 = j7;
                }
                w3VarC = mVar4.C();
                if (w3VarC != null) {
                    w3VarC.a(new Function2() { // from class: c1.m3
                        public final Object invoke(Object obj, Object obj2) {
                            return C0301n3.e(function2, function0, eVar3, function5, mVar5, x1Var2, j8, j9, i3Var2, i6, i7, (m) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i8 |= 24576;
            mVar3 = mVar;
            if ((196608 & i6) == 0) {
                if ((i7 & 32) == 0) {
                    x1VarB = x1Var;
                    if (mVarA.changed(x1VarB)) {
                    }
                    i8 |= i17;
                } else {
                    x1VarB = x1Var;
                }
                i8 |= i17;
            } else {
                x1VarB = x1Var;
            }
            if ((1572864 & i6) != 0) {
                if ((i7 & 64) == 0) {
                    i15 = 524288;
                } else {
                    i15 = 524288;
                }
                i8 |= i15;
            }
            if ((i6 & 12582912) != 0) {
                if ((i7 & 128) == 0) {
                    i14 = 4194304;
                } else {
                    i14 = 4194304;
                }
                i8 |= i14;
            }
            if ((100663296 & i6) == 0) {
                if ((i7 & 256) == 0) {
                    i3Var2 = i3Var;
                    if (mVarA.changed(i3Var2)) {
                    }
                    i8 |= i18;
                } else {
                    i3Var2 = i3Var;
                }
                i8 |= i18;
            } else {
                i3Var2 = i3Var;
            }
            if ((i8 & 38347923) != 38347922) {
                z5 = true;
            } else {
                z5 = false;
            }
            if (mVarA.e(z5, i8 & 1)) {
                mVarA.Q();
                if ((i6 & 1) != 0) {
                    if (i16 != 0) {
                        eVar2 = e.INSTANCE;
                    }
                    if (i9 != 0) {
                        function4 = null;
                    }
                    if (i11 != 0) {
                        mVar3 = null;
                    }
                    if ((i7 & 32) != 0) {
                        i8 &= -458753;
                        x1VarB = z3.f10204a.b(mVarA, 6).getSmall().b(o0.c.a(50));
                    }
                    if ((i7 & 64) != 0) {
                        i13 = i8 & (-3670017);
                        jL = z3.f10204a.a(mVarA, 6).l();
                    } else {
                        i13 = i8;
                        jL = j6;
                    }
                    if ((i7 & 128) != 0) {
                        jD = n0.d(jL, mVarA, (i13 >> 18) & 14);
                        i13 &= -29360129;
                    } else {
                        jD = j7;
                    }
                    if ((i7 & 256) != 0) {
                        mVar6 = mVarA;
                        i13 &= -234881025;
                        i3VarA = h3.f9053a.a(0.0f, 0.0f, 0.0f, 0.0f, mVarA, 24576, 15);
                    } else {
                        mVar6 = mVarA;
                        i3VarA = i3Var2;
                    }
                    j10 = jD;
                    j11 = jL;
                    i8 = i13;
                } else {
                    if (i16 != 0) {
                        eVar2 = e.INSTANCE;
                    }
                    if (i9 != 0) {
                        function4 = null;
                    }
                    if (i11 != 0) {
                        mVar3 = null;
                    }
                    if ((i7 & 32) != 0) {
                        i8 &= -458753;
                        x1VarB = z3.f10204a.b(mVarA, 6).getSmall().b(o0.c.a(50));
                    }
                    if ((i7 & 64) != 0) {
                        i13 = i8 & (-3670017);
                        jL = z3.f10204a.a(mVarA, 6).l();
                    } else {
                        i13 = i8;
                        jL = j6;
                    }
                    if ((i7 & 128) != 0) {
                        jD = n0.d(jL, mVarA, (i13 >> 18) & 14);
                        i13 &= -29360129;
                    } else {
                        jD = j7;
                    }
                    if ((i7 & 256) != 0) {
                        mVar6 = mVarA;
                        i13 &= -234881025;
                        i3VarA = h3.f9053a.a(0.0f, 0.0f, 0.0f, 0.0f, mVarA, 24576, 15);
                    } else {
                        mVar6 = mVarA;
                        i3VarA = i3Var2;
                    }
                    j10 = jD;
                    j11 = jL;
                    i8 = i13;
                }
                x1 x1Var6 = x1VarB;
                mVar6.H();
                if (w.P()) {
                    w.Y(-1506973027, i8, -1, "androidx.compose.material.ExtendedFloatingActionButton (FloatingActionButton.kt:159)");
                }
                float f9 = f9446b;
                int i112 = i8 >> 6;
                f(function1, i3.v(eVar2, f9, f9, 0.0f, 0.0f, 12, null), mVar3, x1Var6, j11, j10, i3VarA, v.e(-555697957, true, new a(function4, function2), mVar6, 54), mVar6, 12582912 | ((i8 >> 3) & 14) | (i112 & 896) | (i112 & 7168) | (57344 & i112) | (458752 & i112) | (i112 & 3670016), 0);
                if (w.P()) {
                    w.X();
                }
                eVar3 = eVar2;
                mVar4 = mVar6;
                function5 = function4;
                mVar5 = mVar3;
                x1Var2 = x1Var6;
                j8 = j11;
                j9 = j10;
                i3Var2 = i3VarA;
            } else {
                mVarA.n();
                eVar3 = eVar2;
                mVar4 = mVarA;
                function5 = function4;
                mVar5 = mVar3;
                x1Var2 = x1VarB;
                j8 = j6;
                j9 = j7;
            }
            w3VarC = mVar4.C();
            if (w3VarC != null) {
                w3VarC.a(new Function2() { // from class: c1.m3
                    public final Object invoke(Object obj, Object obj2) {
                        return C0301n3.e(function2, function0, eVar3, function5, mVar5, x1Var2, j8, j9, i3Var2, i6, i7, (m) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i8 |= 384;
        eVar2 = eVar;
        i9 = i7 & 8;
        if (i9 != 0) {
            if ((i6 & 3072) == 0) {
                function4 = function3;
                if (mVarA.P(function4)) {
                    i10 = 2048;
                } else {
                    i10 = 1024;
                }
                i8 |= i10;
            }
            i11 = i7 & 16;
            if (i11 != 0) {
                if ((i6 & 24576) == 0) {
                    mVar3 = mVar;
                    if (mVarA.changed(mVar3)) {
                        i12 = 16384;
                    } else {
                        i12 = 8192;
                    }
                    i8 |= i12;
                }
                if ((196608 & i6) == 0) {
                    if ((i7 & 32) == 0) {
                        x1VarB = x1Var;
                        if (mVarA.changed(x1VarB)) {
                        }
                        i8 |= i17;
                    } else {
                        x1VarB = x1Var;
                    }
                    i8 |= i17;
                } else {
                    x1VarB = x1Var;
                }
                if ((1572864 & i6) != 0) {
                    if ((i7 & 64) == 0) {
                        i15 = 524288;
                    } else {
                        i15 = 524288;
                    }
                    i8 |= i15;
                }
                if ((i6 & 12582912) != 0) {
                    if ((i7 & 128) == 0) {
                        i14 = 4194304;
                    } else {
                        i14 = 4194304;
                    }
                    i8 |= i14;
                }
                if ((100663296 & i6) == 0) {
                    if ((i7 & 256) == 0) {
                        i3Var2 = i3Var;
                        if (mVarA.changed(i3Var2)) {
                        }
                        i8 |= i18;
                    } else {
                        i3Var2 = i3Var;
                    }
                    i8 |= i18;
                } else {
                    i3Var2 = i3Var;
                }
                if ((i8 & 38347923) != 38347922) {
                    z5 = true;
                } else {
                    z5 = false;
                }
                if (mVarA.e(z5, i8 & 1)) {
                    mVarA.Q();
                    if ((i6 & 1) != 0) {
                        if (i16 != 0) {
                            eVar2 = e.INSTANCE;
                        }
                        if (i9 != 0) {
                            function4 = null;
                        }
                        if (i11 != 0) {
                            mVar3 = null;
                        }
                        if ((i7 & 32) != 0) {
                            i8 &= -458753;
                            x1VarB = z3.f10204a.b(mVarA, 6).getSmall().b(o0.c.a(50));
                        }
                        if ((i7 & 64) != 0) {
                            i13 = i8 & (-3670017);
                            jL = z3.f10204a.a(mVarA, 6).l();
                        } else {
                            i13 = i8;
                            jL = j6;
                        }
                        if ((i7 & 128) != 0) {
                            jD = n0.d(jL, mVarA, (i13 >> 18) & 14);
                            i13 &= -29360129;
                        } else {
                            jD = j7;
                        }
                        if ((i7 & 256) != 0) {
                            mVar6 = mVarA;
                            i13 &= -234881025;
                            i3VarA = h3.f9053a.a(0.0f, 0.0f, 0.0f, 0.0f, mVarA, 24576, 15);
                        } else {
                            mVar6 = mVarA;
                            i3VarA = i3Var2;
                        }
                        j10 = jD;
                        j11 = jL;
                        i8 = i13;
                    } else {
                        if (i16 != 0) {
                            eVar2 = e.INSTANCE;
                        }
                        if (i9 != 0) {
                            function4 = null;
                        }
                        if (i11 != 0) {
                            mVar3 = null;
                        }
                        if ((i7 & 32) != 0) {
                            i8 &= -458753;
                            x1VarB = z3.f10204a.b(mVarA, 6).getSmall().b(o0.c.a(50));
                        }
                        if ((i7 & 64) != 0) {
                            i13 = i8 & (-3670017);
                            jL = z3.f10204a.a(mVarA, 6).l();
                        } else {
                            i13 = i8;
                            jL = j6;
                        }
                        if ((i7 & 128) != 0) {
                            jD = n0.d(jL, mVarA, (i13 >> 18) & 14);
                            i13 &= -29360129;
                        } else {
                            jD = j7;
                        }
                        if ((i7 & 256) != 0) {
                            mVar6 = mVarA;
                            i13 &= -234881025;
                            i3VarA = h3.f9053a.a(0.0f, 0.0f, 0.0f, 0.0f, mVarA, 24576, 15);
                        } else {
                            mVar6 = mVarA;
                            i3VarA = i3Var2;
                        }
                        j10 = jD;
                        j11 = jL;
                        i8 = i13;
                    }
                    x1 x1Var7 = x1VarB;
                    mVar6.H();
                    if (w.P()) {
                        w.Y(-1506973027, i8, -1, "androidx.compose.material.ExtendedFloatingActionButton (FloatingActionButton.kt:159)");
                    }
                    float f10 = f9446b;
                    int i113 = i8 >> 6;
                    f(function1, i3.v(eVar2, f10, f10, 0.0f, 0.0f, 12, null), mVar3, x1Var7, j11, j10, i3VarA, v.e(-555697957, true, new a(function4, function2), mVar6, 54), mVar6, 12582912 | ((i8 >> 3) & 14) | (i113 & 896) | (i113 & 7168) | (57344 & i113) | (458752 & i113) | (i113 & 3670016), 0);
                    if (w.P()) {
                        w.X();
                    }
                    eVar3 = eVar2;
                    mVar4 = mVar6;
                    function5 = function4;
                    mVar5 = mVar3;
                    x1Var2 = x1Var7;
                    j8 = j11;
                    j9 = j10;
                    i3Var2 = i3VarA;
                } else {
                    mVarA.n();
                    eVar3 = eVar2;
                    mVar4 = mVarA;
                    function5 = function4;
                    mVar5 = mVar3;
                    x1Var2 = x1VarB;
                    j8 = j6;
                    j9 = j7;
                }
                w3VarC = mVar4.C();
                if (w3VarC != null) {
                    w3VarC.a(new Function2() { // from class: c1.m3
                        public final Object invoke(Object obj, Object obj2) {
                            return C0301n3.e(function2, function0, eVar3, function5, mVar5, x1Var2, j8, j9, i3Var2, i6, i7, (m) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i8 |= 24576;
            mVar3 = mVar;
            if ((196608 & i6) == 0) {
                if ((i7 & 32) == 0) {
                    x1VarB = x1Var;
                    if (mVarA.changed(x1VarB)) {
                    }
                    i8 |= i17;
                } else {
                    x1VarB = x1Var;
                }
                i8 |= i17;
            } else {
                x1VarB = x1Var;
            }
            if ((1572864 & i6) != 0) {
                if ((i7 & 64) == 0) {
                    i15 = 524288;
                } else {
                    i15 = 524288;
                }
                i8 |= i15;
            }
            if ((i6 & 12582912) != 0) {
                if ((i7 & 128) == 0) {
                    i14 = 4194304;
                } else {
                    i14 = 4194304;
                }
                i8 |= i14;
            }
            if ((100663296 & i6) == 0) {
                if ((i7 & 256) == 0) {
                    i3Var2 = i3Var;
                    if (mVarA.changed(i3Var2)) {
                    }
                    i8 |= i18;
                } else {
                    i3Var2 = i3Var;
                }
                i8 |= i18;
            } else {
                i3Var2 = i3Var;
            }
            if ((i8 & 38347923) != 38347922) {
                z5 = true;
            } else {
                z5 = false;
            }
            if (mVarA.e(z5, i8 & 1)) {
                mVarA.Q();
                if ((i6 & 1) != 0) {
                    if (i16 != 0) {
                        eVar2 = e.INSTANCE;
                    }
                    if (i9 != 0) {
                        function4 = null;
                    }
                    if (i11 != 0) {
                        mVar3 = null;
                    }
                    if ((i7 & 32) != 0) {
                        i8 &= -458753;
                        x1VarB = z3.f10204a.b(mVarA, 6).getSmall().b(o0.c.a(50));
                    }
                    if ((i7 & 64) != 0) {
                        i13 = i8 & (-3670017);
                        jL = z3.f10204a.a(mVarA, 6).l();
                    } else {
                        i13 = i8;
                        jL = j6;
                    }
                    if ((i7 & 128) != 0) {
                        jD = n0.d(jL, mVarA, (i13 >> 18) & 14);
                        i13 &= -29360129;
                    } else {
                        jD = j7;
                    }
                    if ((i7 & 256) != 0) {
                        mVar6 = mVarA;
                        i13 &= -234881025;
                        i3VarA = h3.f9053a.a(0.0f, 0.0f, 0.0f, 0.0f, mVarA, 24576, 15);
                    } else {
                        mVar6 = mVarA;
                        i3VarA = i3Var2;
                    }
                    j10 = jD;
                    j11 = jL;
                    i8 = i13;
                } else {
                    if (i16 != 0) {
                        eVar2 = e.INSTANCE;
                    }
                    if (i9 != 0) {
                        function4 = null;
                    }
                    if (i11 != 0) {
                        mVar3 = null;
                    }
                    if ((i7 & 32) != 0) {
                        i8 &= -458753;
                        x1VarB = z3.f10204a.b(mVarA, 6).getSmall().b(o0.c.a(50));
                    }
                    if ((i7 & 64) != 0) {
                        i13 = i8 & (-3670017);
                        jL = z3.f10204a.a(mVarA, 6).l();
                    } else {
                        i13 = i8;
                        jL = j6;
                    }
                    if ((i7 & 128) != 0) {
                        jD = n0.d(jL, mVarA, (i13 >> 18) & 14);
                        i13 &= -29360129;
                    } else {
                        jD = j7;
                    }
                    if ((i7 & 256) != 0) {
                        mVar6 = mVarA;
                        i13 &= -234881025;
                        i3VarA = h3.f9053a.a(0.0f, 0.0f, 0.0f, 0.0f, mVarA, 24576, 15);
                    } else {
                        mVar6 = mVarA;
                        i3VarA = i3Var2;
                    }
                    j10 = jD;
                    j11 = jL;
                    i8 = i13;
                }
                x1 x1Var8 = x1VarB;
                mVar6.H();
                if (w.P()) {
                    w.Y(-1506973027, i8, -1, "androidx.compose.material.ExtendedFloatingActionButton (FloatingActionButton.kt:159)");
                }
                float f11 = f9446b;
                int i114 = i8 >> 6;
                f(function1, i3.v(eVar2, f11, f11, 0.0f, 0.0f, 12, null), mVar3, x1Var8, j11, j10, i3VarA, v.e(-555697957, true, new a(function4, function2), mVar6, 54), mVar6, 12582912 | ((i8 >> 3) & 14) | (i114 & 896) | (i114 & 7168) | (57344 & i114) | (458752 & i114) | (i114 & 3670016), 0);
                if (w.P()) {
                    w.X();
                }
                eVar3 = eVar2;
                mVar4 = mVar6;
                function5 = function4;
                mVar5 = mVar3;
                x1Var2 = x1Var8;
                j8 = j11;
                j9 = j10;
                i3Var2 = i3VarA;
            } else {
                mVarA.n();
                eVar3 = eVar2;
                mVar4 = mVarA;
                function5 = function4;
                mVar5 = mVar3;
                x1Var2 = x1VarB;
                j8 = j6;
                j9 = j7;
            }
            w3VarC = mVar4.C();
            if (w3VarC != null) {
                w3VarC.a(new Function2() { // from class: c1.m3
                    public final Object invoke(Object obj, Object obj2) {
                        return C0301n3.e(function2, function0, eVar3, function5, mVar5, x1Var2, j8, j9, i3Var2, i6, i7, (m) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i8 |= 3072;
        function4 = function3;
        i11 = i7 & 16;
        if (i11 != 0) {
            if ((i6 & 24576) == 0) {
                mVar3 = mVar;
                if (mVarA.changed(mVar3)) {
                    i12 = 16384;
                } else {
                    i12 = 8192;
                }
                i8 |= i12;
            }
            if ((196608 & i6) == 0) {
                if ((i7 & 32) == 0) {
                    x1VarB = x1Var;
                    if (mVarA.changed(x1VarB)) {
                    }
                    i8 |= i17;
                } else {
                    x1VarB = x1Var;
                }
                i8 |= i17;
            } else {
                x1VarB = x1Var;
            }
            if ((1572864 & i6) != 0) {
                if ((i7 & 64) == 0) {
                    i15 = 524288;
                } else {
                    i15 = 524288;
                }
                i8 |= i15;
            }
            if ((i6 & 12582912) != 0) {
                if ((i7 & 128) == 0) {
                    i14 = 4194304;
                } else {
                    i14 = 4194304;
                }
                i8 |= i14;
            }
            if ((100663296 & i6) == 0) {
                if ((i7 & 256) == 0) {
                    i3Var2 = i3Var;
                    if (mVarA.changed(i3Var2)) {
                    }
                    i8 |= i18;
                } else {
                    i3Var2 = i3Var;
                }
                i8 |= i18;
            } else {
                i3Var2 = i3Var;
            }
            if ((i8 & 38347923) != 38347922) {
                z5 = true;
            } else {
                z5 = false;
            }
            if (mVarA.e(z5, i8 & 1)) {
                mVarA.Q();
                if ((i6 & 1) != 0) {
                    if (i16 != 0) {
                        eVar2 = e.INSTANCE;
                    }
                    if (i9 != 0) {
                        function4 = null;
                    }
                    if (i11 != 0) {
                        mVar3 = null;
                    }
                    if ((i7 & 32) != 0) {
                        i8 &= -458753;
                        x1VarB = z3.f10204a.b(mVarA, 6).getSmall().b(o0.c.a(50));
                    }
                    if ((i7 & 64) != 0) {
                        i13 = i8 & (-3670017);
                        jL = z3.f10204a.a(mVarA, 6).l();
                    } else {
                        i13 = i8;
                        jL = j6;
                    }
                    if ((i7 & 128) != 0) {
                        jD = n0.d(jL, mVarA, (i13 >> 18) & 14);
                        i13 &= -29360129;
                    } else {
                        jD = j7;
                    }
                    if ((i7 & 256) != 0) {
                        mVar6 = mVarA;
                        i13 &= -234881025;
                        i3VarA = h3.f9053a.a(0.0f, 0.0f, 0.0f, 0.0f, mVarA, 24576, 15);
                    } else {
                        mVar6 = mVarA;
                        i3VarA = i3Var2;
                    }
                    j10 = jD;
                    j11 = jL;
                    i8 = i13;
                } else {
                    if (i16 != 0) {
                        eVar2 = e.INSTANCE;
                    }
                    if (i9 != 0) {
                        function4 = null;
                    }
                    if (i11 != 0) {
                        mVar3 = null;
                    }
                    if ((i7 & 32) != 0) {
                        i8 &= -458753;
                        x1VarB = z3.f10204a.b(mVarA, 6).getSmall().b(o0.c.a(50));
                    }
                    if ((i7 & 64) != 0) {
                        i13 = i8 & (-3670017);
                        jL = z3.f10204a.a(mVarA, 6).l();
                    } else {
                        i13 = i8;
                        jL = j6;
                    }
                    if ((i7 & 128) != 0) {
                        jD = n0.d(jL, mVarA, (i13 >> 18) & 14);
                        i13 &= -29360129;
                    } else {
                        jD = j7;
                    }
                    if ((i7 & 256) != 0) {
                        mVar6 = mVarA;
                        i13 &= -234881025;
                        i3VarA = h3.f9053a.a(0.0f, 0.0f, 0.0f, 0.0f, mVarA, 24576, 15);
                    } else {
                        mVar6 = mVarA;
                        i3VarA = i3Var2;
                    }
                    j10 = jD;
                    j11 = jL;
                    i8 = i13;
                }
                x1 x1Var9 = x1VarB;
                mVar6.H();
                if (w.P()) {
                    w.Y(-1506973027, i8, -1, "androidx.compose.material.ExtendedFloatingActionButton (FloatingActionButton.kt:159)");
                }
                float f12 = f9446b;
                int i115 = i8 >> 6;
                f(function1, i3.v(eVar2, f12, f12, 0.0f, 0.0f, 12, null), mVar3, x1Var9, j11, j10, i3VarA, v.e(-555697957, true, new a(function4, function2), mVar6, 54), mVar6, 12582912 | ((i8 >> 3) & 14) | (i115 & 896) | (i115 & 7168) | (57344 & i115) | (458752 & i115) | (i115 & 3670016), 0);
                if (w.P()) {
                    w.X();
                }
                eVar3 = eVar2;
                mVar4 = mVar6;
                function5 = function4;
                mVar5 = mVar3;
                x1Var2 = x1Var9;
                j8 = j11;
                j9 = j10;
                i3Var2 = i3VarA;
            } else {
                mVarA.n();
                eVar3 = eVar2;
                mVar4 = mVarA;
                function5 = function4;
                mVar5 = mVar3;
                x1Var2 = x1VarB;
                j8 = j6;
                j9 = j7;
            }
            w3VarC = mVar4.C();
            if (w3VarC != null) {
                w3VarC.a(new Function2() { // from class: c1.m3
                    public final Object invoke(Object obj, Object obj2) {
                        return C0301n3.e(function2, function0, eVar3, function5, mVar5, x1Var2, j8, j9, i3Var2, i6, i7, (m) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i8 |= 24576;
        mVar3 = mVar;
        if ((196608 & i6) == 0) {
            if ((i7 & 32) == 0) {
                x1VarB = x1Var;
                if (mVarA.changed(x1VarB)) {
                }
                i8 |= i17;
            } else {
                x1VarB = x1Var;
            }
            i8 |= i17;
        } else {
            x1VarB = x1Var;
        }
        if ((1572864 & i6) != 0) {
            if ((i7 & 64) == 0) {
                i15 = 524288;
            } else {
                i15 = 524288;
            }
            i8 |= i15;
        }
        if ((i6 & 12582912) != 0) {
            if ((i7 & 128) == 0) {
                i14 = 4194304;
            } else {
                i14 = 4194304;
            }
            i8 |= i14;
        }
        if ((100663296 & i6) == 0) {
            if ((i7 & 256) == 0) {
                i3Var2 = i3Var;
                if (mVarA.changed(i3Var2)) {
                }
                i8 |= i18;
            } else {
                i3Var2 = i3Var;
            }
            i8 |= i18;
        } else {
            i3Var2 = i3Var;
        }
        if ((i8 & 38347923) != 38347922) {
            z5 = true;
        } else {
            z5 = false;
        }
        if (mVarA.e(z5, i8 & 1)) {
            mVarA.Q();
            if ((i6 & 1) != 0) {
                if (i16 != 0) {
                    eVar2 = e.INSTANCE;
                }
                if (i9 != 0) {
                    function4 = null;
                }
                if (i11 != 0) {
                    mVar3 = null;
                }
                if ((i7 & 32) != 0) {
                    i8 &= -458753;
                    x1VarB = z3.f10204a.b(mVarA, 6).getSmall().b(o0.c.a(50));
                }
                if ((i7 & 64) != 0) {
                    i13 = i8 & (-3670017);
                    jL = z3.f10204a.a(mVarA, 6).l();
                } else {
                    i13 = i8;
                    jL = j6;
                }
                if ((i7 & 128) != 0) {
                    jD = n0.d(jL, mVarA, (i13 >> 18) & 14);
                    i13 &= -29360129;
                } else {
                    jD = j7;
                }
                if ((i7 & 256) != 0) {
                    mVar6 = mVarA;
                    i13 &= -234881025;
                    i3VarA = h3.f9053a.a(0.0f, 0.0f, 0.0f, 0.0f, mVarA, 24576, 15);
                } else {
                    mVar6 = mVarA;
                    i3VarA = i3Var2;
                }
                j10 = jD;
                j11 = jL;
                i8 = i13;
            } else {
                if (i16 != 0) {
                    eVar2 = e.INSTANCE;
                }
                if (i9 != 0) {
                    function4 = null;
                }
                if (i11 != 0) {
                    mVar3 = null;
                }
                if ((i7 & 32) != 0) {
                    i8 &= -458753;
                    x1VarB = z3.f10204a.b(mVarA, 6).getSmall().b(o0.c.a(50));
                }
                if ((i7 & 64) != 0) {
                    i13 = i8 & (-3670017);
                    jL = z3.f10204a.a(mVarA, 6).l();
                } else {
                    i13 = i8;
                    jL = j6;
                }
                if ((i7 & 128) != 0) {
                    jD = n0.d(jL, mVarA, (i13 >> 18) & 14);
                    i13 &= -29360129;
                } else {
                    jD = j7;
                }
                if ((i7 & 256) != 0) {
                    mVar6 = mVarA;
                    i13 &= -234881025;
                    i3VarA = h3.f9053a.a(0.0f, 0.0f, 0.0f, 0.0f, mVarA, 24576, 15);
                } else {
                    mVar6 = mVarA;
                    i3VarA = i3Var2;
                }
                j10 = jD;
                j11 = jL;
                i8 = i13;
            }
            x1 x1Var10 = x1VarB;
            mVar6.H();
            if (w.P()) {
                w.Y(-1506973027, i8, -1, "androidx.compose.material.ExtendedFloatingActionButton (FloatingActionButton.kt:159)");
            }
            float f13 = f9446b;
            int i116 = i8 >> 6;
            f(function1, i3.v(eVar2, f13, f13, 0.0f, 0.0f, 12, null), mVar3, x1Var10, j11, j10, i3VarA, v.e(-555697957, true, new a(function4, function2), mVar6, 54), mVar6, 12582912 | ((i8 >> 3) & 14) | (i116 & 896) | (i116 & 7168) | (57344 & i116) | (458752 & i116) | (i116 & 3670016), 0);
            if (w.P()) {
                w.X();
            }
            eVar3 = eVar2;
            mVar4 = mVar6;
            function5 = function4;
            mVar5 = mVar3;
            x1Var2 = x1Var10;
            j8 = j11;
            j9 = j10;
            i3Var2 = i3VarA;
        } else {
            mVarA.n();
            eVar3 = eVar2;
            mVar4 = mVarA;
            function5 = function4;
            mVar5 = mVar3;
            x1Var2 = x1VarB;
            j8 = j6;
            j9 = j7;
        }
        w3VarC = mVar4.C();
        if (w3VarC != null) {
            w3VarC.a(new Function2() { // from class: c1.m3
                public final Object invoke(Object obj, Object obj2) {
                    return C0301n3.e(function2, function0, eVar3, function5, mVar5, x1Var2, j8, j9, i3Var2, i6, i7, (m) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit e(Function2 function2, Function0 function0, e eVar, Function2 function3, f0.m mVar, x1 x1Var, long j6, long j7, i3 i3Var, int i6, int i7, m mVar2, int i8) {
        d(function2, function0, eVar, function3, mVar, x1Var, j6, j7, i3Var, mVar2, b3.a(i6 | 1), i7);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Code duplicated, block: B:112:0x0140 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:113:0x0142  */
    /* JADX WARN: Code duplicated, block: B:114:0x0145  */
    /* JADX WARN: Code duplicated, block: B:116:0x0149  */
    /* JADX WARN: Code duplicated, block: B:119:0x014f  */
    /* JADX WARN: Code duplicated, block: B:120:0x0166  */
    /* JADX WARN: Code duplicated, block: B:123:0x016b  */
    /* JADX WARN: Code duplicated, block: B:124:0x0178  */
    /* JADX WARN: Code duplicated, block: B:127:0x017d  */
    /* JADX WARN: Code duplicated, block: B:130:0x018b  */
    /* JADX WARN: Code duplicated, block: B:132:0x01ba  */
    /* JADX WARN: Code duplicated, block: B:135:0x01c7  */
    /* JADX WARN: Code duplicated, block: B:137:0x01cf  */
    /* JADX WARN: Code duplicated, block: B:139:0x01e1  */
    /* JADX WARN: Code duplicated, block: B:141:0x01ee  */
    /* JADX WARN: Code duplicated, block: B:144:0x0204  */
    /* JADX WARN: Code duplicated, block: B:147:0x025d  */
    /* JADX WARN: Code duplicated, block: B:150:0x026d  */
    /* JADX WARN: Code duplicated, block: B:153:0x0280  */
    /* JADX WARN: Code duplicated, block: B:155:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:26:0x0049  */
    /* JADX WARN: Code duplicated, block: B:28:0x004e  */
    /* JADX WARN: Code duplicated, block: B:30:0x0052  */
    /* JADX WARN: Code duplicated, block: B:32:0x005a  */
    /* JADX WARN: Code duplicated, block: B:33:0x005d  */
    /* JADX WARN: Code duplicated, block: B:37:0x0064  */
    /* JADX WARN: Code duplicated, block: B:39:0x0068  */
    /* JADX WARN: Code duplicated, block: B:41:0x0070  */
    /* JADX WARN: Code duplicated, block: B:42:0x0073  */
    /* JADX WARN: Code duplicated, block: B:45:0x0079  */
    /* JADX WARN: Code duplicated, block: B:48:0x007f  */
    /* JADX WARN: Code duplicated, block: B:50:0x0083  */
    /* JADX WARN: Code duplicated, block: B:52:0x008b  */
    /* JADX WARN: Code duplicated, block: B:53:0x008e  */
    /* JADX WARN: Code duplicated, block: B:56:0x0094  */
    /* JADX WARN: Code duplicated, block: B:59:0x009b  */
    /* JADX WARN: Code duplicated, block: B:61:0x009f  */
    /* JADX WARN: Code duplicated, block: B:63:0x00a7  */
    /* JADX WARN: Code duplicated, block: B:64:0x00aa  */
    /* JADX WARN: Code duplicated, block: B:67:0x00b1  */
    /* JADX WARN: Code duplicated, block: B:70:0x00b9  */
    /* JADX WARN: Code duplicated, block: B:72:0x00bf  */
    /* JADX WARN: Code duplicated, block: B:75:0x00c8  */
    /* JADX WARN: Code duplicated, block: B:77:0x00cd  */
    /* JADX WARN: Code duplicated, block: B:80:0x00d5  */
    /* JADX WARN: Code duplicated, block: B:81:0x00d8  */
    /* JADX WARN: Code duplicated, block: B:83:0x00dc  */
    /* JADX WARN: Code duplicated, block: B:85:0x00e2  */
    /* JADX WARN: Code duplicated, block: B:86:0x00e5  */
    /* JADX WARN: Code duplicated, block: B:90:0x00f4  */
    /* JADX WARN: Code duplicated, block: B:91:0x00f6  */
    /* JADX WARN: Code duplicated, block: B:94:0x00ff  */
    /* JADX WARN: Code duplicated, block: B:96:0x010f  */
    public static final void f(@NotNull final Function0<Unit> function0, @Nullable e eVar, @Nullable f0.m mVar, @Nullable x1 x1Var, long j6, long j7, @Nullable i3 i3Var, @NotNull final Function2<? super m, ? super Integer, Unit> function2, @Nullable m mVar2, final int i6, final int i7) {
        Function0<Unit> function1;
        int i8;
        int i9;
        f0.m mVar3;
        int i10;
        x1 x1Var2;
        long j8;
        long jD;
        int i11;
        boolean z5;
        m mVar4;
        final f0.m mVar5;
        final x1 x1Var3;
        final long j9;
        final long j10;
        final i3 i3Var2;
        final e eVar2;
        w3 w3VarC;
        e eVar3;
        x1 x1VarB;
        long jL;
        m mVar6;
        i3 i3VarA;
        x1 x1Var4;
        long j11;
        boolean z6;
        int i12;
        f0.m mVar7;
        Object objN;
        Object objN2;
        int i13;
        m mVarA = mVar2.A(-482679837);
        if ((i7 & 1) != 0) {
            i8 = i6 | 6;
            function1 = function0;
        } else {
            function1 = function0;
            if ((i6 & 6) == 0) {
                i8 = (mVarA.P(function1) ? 4 : 2) | i6;
            } else {
                i8 = i6;
            }
        }
        int i14 = i7 & 2;
        if (i14 == 0) {
            if ((i6 & 48) == 0) {
                i8 |= mVarA.changed(eVar) ? 32 : 16;
            }
            i9 = i7 & 4;
            if (i9 != 0) {
                if ((i6 & 384) == 0) {
                    mVar3 = mVar;
                    if (mVarA.changed(mVar3)) {
                        i10 = 256;
                    } else {
                        i10 = 128;
                    }
                    i8 |= i10;
                }
                if ((i6 & 3072) == 0) {
                    if ((i7 & 8) == 0) {
                        x1Var2 = x1Var;
                        int i15 = mVarA.changed(x1Var2) ? 2048 : 1024;
                        i8 |= i15;
                    } else {
                        x1Var2 = x1Var;
                    }
                    i8 |= i15;
                } else {
                    x1Var2 = x1Var;
                }
                if ((i6 & 24576) == 0) {
                    if ((i7 & 16) == 0) {
                        j8 = j6;
                        int i16 = mVarA.x(j8) ? 16384 : 8192;
                        i8 |= i16;
                    } else {
                        j8 = j6;
                    }
                    i8 |= i16;
                } else {
                    j8 = j6;
                }
                if ((196608 & i6) == 0) {
                    if ((i7 & 32) == 0) {
                        jD = j7;
                        int i17 = mVarA.x(jD) ? 131072 : 65536;
                        i8 |= i17;
                    } else {
                        jD = j7;
                    }
                    i8 |= i17;
                } else {
                    jD = j7;
                }
                if ((i6 & 1572864) != 0) {
                    if ((i7 & 64) == 0 || !mVarA.changed(i3Var)) {
                        i13 = 524288;
                    } else {
                        i13 = 1048576;
                    }
                    i8 |= i13;
                }
                if ((i7 & 128) != 0) {
                    i8 |= 12582912;
                } else if ((i6 & 12582912) == 0) {
                    if (mVarA.P(function2)) {
                        i11 = 8388608;
                    } else {
                        i11 = 4194304;
                    }
                    i8 |= i11;
                }
                if ((4793491 & i8) != 4793490) {
                    z5 = true;
                } else {
                    z5 = false;
                }
                if (mVarA.e(z5, i8 & 1)) {
                    mVarA.Q();
                    if ((i6 & 1) != 0 || mVarA.p()) {
                        if (i14 != 0) {
                            eVar3 = e.INSTANCE;
                        } else {
                            eVar3 = eVar;
                        }
                        if (i9 != 0) {
                            mVar3 = null;
                        }
                        if ((i7 & 8) != 0) {
                            x1VarB = z3.f10204a.b(mVarA, 6).getSmall().b(o0.c.a(50));
                            i8 &= -7169;
                        } else {
                            x1VarB = x1Var2;
                        }
                        if ((i7 & 16) != 0) {
                            jL = z3.f10204a.a(mVarA, 6).l();
                            i8 &= -57345;
                        } else {
                            jL = j8;
                        }
                        if ((i7 & 32) != 0) {
                            jD = n0.d(jL, mVarA, (i8 >> 12) & 14);
                            i8 &= -458753;
                        }
                        if ((i7 & 64) != 0) {
                            i3VarA = h3.f9053a.a(0.0f, 0.0f, 0.0f, 0.0f, mVarA, 24576, 15);
                            mVar6 = mVarA;
                            i8 &= -3670017;
                        } else {
                            mVar6 = mVarA;
                            i3VarA = i3Var;
                        }
                        x1Var4 = x1VarB;
                        j11 = jL;
                        z6 = false;
                        i12 = -482679837;
                    } else {
                        mVarA.n();
                        if ((i7 & 8) != 0) {
                            i8 &= -7169;
                        }
                        if ((i7 & 16) != 0) {
                            i8 &= -57345;
                        }
                        if ((i7 & 32) != 0) {
                            i8 &= -458753;
                        }
                        if ((i7 & 64) != 0) {
                            i8 &= -3670017;
                        }
                        eVar3 = eVar;
                        mVar6 = mVarA;
                        x1Var4 = x1Var2;
                        j11 = j8;
                        z6 = false;
                        i12 = -482679837;
                        i3VarA = i3Var;
                    }
                    mVar6.H();
                    if (w.P()) {
                        w.Y(i12, i8, -1, "androidx.compose.material.FloatingActionButton (FloatingActionButton.kt:90)");
                    }
                    if (mVar3 == null) {
                        mVar6.s(36083320);
                        objN2 = mVar6.N();
                        if (objN2 == m.INSTANCE.a()) {
                            objN2 = l.a();
                            mVar6.G(objN2);
                        }
                        mVar7 = (f0.m) objN2;
                        mVar6.q();
                    } else {
                        mVar6.s(1163327);
                        mVar6.q();
                        mVar7 = mVar3;
                    }
                    objN = mVar6.N();
                    if (objN == m.INSTANCE.a()) {
                        objN = new Function1() { // from class: c1.k3
                            public final Object invoke(Object obj) {
                                return C0301n3.g((g0) obj);
                            }
                        };
                        mVar6.G(objN);
                    }
                    eVar = eVar3;
                    long j12 = jD;
                    v7.d(function1, u.f(eVar3, z6, (Function1) objN, 1, null), false, x1Var4, j11, j12, null, i3VarA.a(mVar7, mVar6, (i8 >> 15) & 112).getValue().getValue(), mVar7, v.e(-1823447062, true, new b(jD, function2), mVar6, 54), mVar6, (i8 & 14) | 805306368 | (i8 & 7168) | (57344 & i8) | (i8 & 458752), 68);
                    if (w.P()) {
                        w.X();
                    }
                    i3Var2 = i3VarA;
                    mVar4 = mVar6;
                    mVar5 = mVar3;
                    x1Var3 = x1Var4;
                    j9 = j11;
                    j10 = j12;
                } else {
                    mVarA.n();
                    mVar4 = mVarA;
                    mVar5 = mVar3;
                    x1Var3 = x1Var2;
                    j9 = j8;
                    j10 = jD;
                    i3Var2 = i3Var;
                }
                eVar2 = eVar;
                w3VarC = mVar4.C();
                if (w3VarC != null) {
                    w3VarC.a(new Function2() { // from class: c1.l3
                        public final Object invoke(Object obj, Object obj2) {
                            return C0301n3.h(function0, eVar2, mVar5, x1Var3, j9, j10, i3Var2, function2, i6, i7, (m) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i8 |= 384;
            mVar3 = mVar;
            if ((i6 & 3072) == 0) {
                if ((i7 & 8) == 0) {
                    x1Var2 = x1Var;
                    if (mVarA.changed(x1Var2)) {
                    }
                    i8 |= i15;
                } else {
                    x1Var2 = x1Var;
                }
                i8 |= i15;
            } else {
                x1Var2 = x1Var;
            }
            if ((i6 & 24576) == 0) {
                if ((i7 & 16) == 0) {
                    j8 = j6;
                    if (mVarA.x(j8)) {
                    }
                    i8 |= i16;
                } else {
                    j8 = j6;
                }
                i8 |= i16;
            } else {
                j8 = j6;
            }
            if ((196608 & i6) == 0) {
                if ((i7 & 32) == 0) {
                    jD = j7;
                    if (mVarA.x(jD)) {
                    }
                    i8 |= i17;
                } else {
                    jD = j7;
                }
                i8 |= i17;
            } else {
                jD = j7;
            }
            if ((i6 & 1572864) != 0) {
                if ((i7 & 64) == 0) {
                    i13 = 524288;
                } else {
                    i13 = 524288;
                }
                i8 |= i13;
            }
            if ((i7 & 128) != 0) {
                i8 |= 12582912;
            } else if ((i6 & 12582912) == 0) {
                if (mVarA.P(function2)) {
                    i11 = 8388608;
                } else {
                    i11 = 4194304;
                }
                i8 |= i11;
            }
            if ((4793491 & i8) != 4793490) {
                z5 = true;
            } else {
                z5 = false;
            }
            if (mVarA.e(z5, i8 & 1)) {
                mVarA.Q();
                if ((i6 & 1) != 0) {
                    if (i14 != 0) {
                        eVar3 = e.INSTANCE;
                    } else {
                        eVar3 = eVar;
                    }
                    if (i9 != 0) {
                        mVar3 = null;
                    }
                    if ((i7 & 8) != 0) {
                        x1VarB = z3.f10204a.b(mVarA, 6).getSmall().b(o0.c.a(50));
                        i8 &= -7169;
                    } else {
                        x1VarB = x1Var2;
                    }
                    if ((i7 & 16) != 0) {
                        jL = z3.f10204a.a(mVarA, 6).l();
                        i8 &= -57345;
                    } else {
                        jL = j8;
                    }
                    if ((i7 & 32) != 0) {
                        jD = n0.d(jL, mVarA, (i8 >> 12) & 14);
                        i8 &= -458753;
                    }
                    if ((i7 & 64) != 0) {
                        i3VarA = h3.f9053a.a(0.0f, 0.0f, 0.0f, 0.0f, mVarA, 24576, 15);
                        mVar6 = mVarA;
                        i8 &= -3670017;
                    } else {
                        mVar6 = mVarA;
                        i3VarA = i3Var;
                    }
                    x1Var4 = x1VarB;
                    j11 = jL;
                    z6 = false;
                    i12 = -482679837;
                } else {
                    if (i14 != 0) {
                        eVar3 = e.INSTANCE;
                    } else {
                        eVar3 = eVar;
                    }
                    if (i9 != 0) {
                        mVar3 = null;
                    }
                    if ((i7 & 8) != 0) {
                        x1VarB = z3.f10204a.b(mVarA, 6).getSmall().b(o0.c.a(50));
                        i8 &= -7169;
                    } else {
                        x1VarB = x1Var2;
                    }
                    if ((i7 & 16) != 0) {
                        jL = z3.f10204a.a(mVarA, 6).l();
                        i8 &= -57345;
                    } else {
                        jL = j8;
                    }
                    if ((i7 & 32) != 0) {
                        jD = n0.d(jL, mVarA, (i8 >> 12) & 14);
                        i8 &= -458753;
                    }
                    if ((i7 & 64) != 0) {
                        i3VarA = h3.f9053a.a(0.0f, 0.0f, 0.0f, 0.0f, mVarA, 24576, 15);
                        mVar6 = mVarA;
                        i8 &= -3670017;
                    } else {
                        mVar6 = mVarA;
                        i3VarA = i3Var;
                    }
                    x1Var4 = x1VarB;
                    j11 = jL;
                    z6 = false;
                    i12 = -482679837;
                }
                mVar6.H();
                if (w.P()) {
                    w.Y(i12, i8, -1, "androidx.compose.material.FloatingActionButton (FloatingActionButton.kt:90)");
                }
                if (mVar3 == null) {
                    mVar6.s(36083320);
                    objN2 = mVar6.N();
                    if (objN2 == m.INSTANCE.a()) {
                        objN2 = l.a();
                        mVar6.G(objN2);
                    }
                    mVar7 = (f0.m) objN2;
                    mVar6.q();
                } else {
                    mVar6.s(1163327);
                    mVar6.q();
                    mVar7 = mVar3;
                }
                objN = mVar6.N();
                if (objN == m.INSTANCE.a()) {
                    objN = new Function1() { // from class: c1.k3
                        public final Object invoke(Object obj) {
                            return C0301n3.g((g0) obj);
                        }
                    };
                    mVar6.G(objN);
                }
                eVar = eVar3;
                long j13 = jD;
                v7.d(function1, u.f(eVar3, z6, (Function1) objN, 1, null), false, x1Var4, j11, j13, null, i3VarA.a(mVar7, mVar6, (i8 >> 15) & 112).getValue().getValue(), mVar7, v.e(-1823447062, true, new b(jD, function2), mVar6, 54), mVar6, (i8 & 14) | 805306368 | (i8 & 7168) | (57344 & i8) | (i8 & 458752), 68);
                if (w.P()) {
                    w.X();
                }
                i3Var2 = i3VarA;
                mVar4 = mVar6;
                mVar5 = mVar3;
                x1Var3 = x1Var4;
                j9 = j11;
                j10 = j13;
            } else {
                mVarA.n();
                mVar4 = mVarA;
                mVar5 = mVar3;
                x1Var3 = x1Var2;
                j9 = j8;
                j10 = jD;
                i3Var2 = i3Var;
            }
            eVar2 = eVar;
            w3VarC = mVar4.C();
            if (w3VarC != null) {
                w3VarC.a(new Function2() { // from class: c1.l3
                    public final Object invoke(Object obj, Object obj2) {
                        return C0301n3.h(function0, eVar2, mVar5, x1Var3, j9, j10, i3Var2, function2, i6, i7, (m) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i8 |= 48;
        i9 = i7 & 4;
        if (i9 != 0) {
            if ((i6 & 384) == 0) {
                mVar3 = mVar;
                if (mVarA.changed(mVar3)) {
                    i10 = 256;
                } else {
                    i10 = 128;
                }
                i8 |= i10;
            }
            if ((i6 & 3072) == 0) {
                if ((i7 & 8) == 0) {
                    x1Var2 = x1Var;
                    if (mVarA.changed(x1Var2)) {
                    }
                    i8 |= i15;
                } else {
                    x1Var2 = x1Var;
                }
                i8 |= i15;
            } else {
                x1Var2 = x1Var;
            }
            if ((i6 & 24576) == 0) {
                if ((i7 & 16) == 0) {
                    j8 = j6;
                    if (mVarA.x(j8)) {
                    }
                    i8 |= i16;
                } else {
                    j8 = j6;
                }
                i8 |= i16;
            } else {
                j8 = j6;
            }
            if ((196608 & i6) == 0) {
                if ((i7 & 32) == 0) {
                    jD = j7;
                    if (mVarA.x(jD)) {
                    }
                    i8 |= i17;
                } else {
                    jD = j7;
                }
                i8 |= i17;
            } else {
                jD = j7;
            }
            if ((i6 & 1572864) != 0) {
                if ((i7 & 64) == 0) {
                    i13 = 524288;
                } else {
                    i13 = 524288;
                }
                i8 |= i13;
            }
            if ((i7 & 128) != 0) {
                i8 |= 12582912;
            } else if ((i6 & 12582912) == 0) {
                if (mVarA.P(function2)) {
                    i11 = 8388608;
                } else {
                    i11 = 4194304;
                }
                i8 |= i11;
            }
            if ((4793491 & i8) != 4793490) {
                z5 = true;
            } else {
                z5 = false;
            }
            if (mVarA.e(z5, i8 & 1)) {
                mVarA.Q();
                if ((i6 & 1) != 0) {
                    if (i14 != 0) {
                        eVar3 = e.INSTANCE;
                    } else {
                        eVar3 = eVar;
                    }
                    if (i9 != 0) {
                        mVar3 = null;
                    }
                    if ((i7 & 8) != 0) {
                        x1VarB = z3.f10204a.b(mVarA, 6).getSmall().b(o0.c.a(50));
                        i8 &= -7169;
                    } else {
                        x1VarB = x1Var2;
                    }
                    if ((i7 & 16) != 0) {
                        jL = z3.f10204a.a(mVarA, 6).l();
                        i8 &= -57345;
                    } else {
                        jL = j8;
                    }
                    if ((i7 & 32) != 0) {
                        jD = n0.d(jL, mVarA, (i8 >> 12) & 14);
                        i8 &= -458753;
                    }
                    if ((i7 & 64) != 0) {
                        i3VarA = h3.f9053a.a(0.0f, 0.0f, 0.0f, 0.0f, mVarA, 24576, 15);
                        mVar6 = mVarA;
                        i8 &= -3670017;
                    } else {
                        mVar6 = mVarA;
                        i3VarA = i3Var;
                    }
                    x1Var4 = x1VarB;
                    j11 = jL;
                    z6 = false;
                    i12 = -482679837;
                } else {
                    if (i14 != 0) {
                        eVar3 = e.INSTANCE;
                    } else {
                        eVar3 = eVar;
                    }
                    if (i9 != 0) {
                        mVar3 = null;
                    }
                    if ((i7 & 8) != 0) {
                        x1VarB = z3.f10204a.b(mVarA, 6).getSmall().b(o0.c.a(50));
                        i8 &= -7169;
                    } else {
                        x1VarB = x1Var2;
                    }
                    if ((i7 & 16) != 0) {
                        jL = z3.f10204a.a(mVarA, 6).l();
                        i8 &= -57345;
                    } else {
                        jL = j8;
                    }
                    if ((i7 & 32) != 0) {
                        jD = n0.d(jL, mVarA, (i8 >> 12) & 14);
                        i8 &= -458753;
                    }
                    if ((i7 & 64) != 0) {
                        i3VarA = h3.f9053a.a(0.0f, 0.0f, 0.0f, 0.0f, mVarA, 24576, 15);
                        mVar6 = mVarA;
                        i8 &= -3670017;
                    } else {
                        mVar6 = mVarA;
                        i3VarA = i3Var;
                    }
                    x1Var4 = x1VarB;
                    j11 = jL;
                    z6 = false;
                    i12 = -482679837;
                }
                mVar6.H();
                if (w.P()) {
                    w.Y(i12, i8, -1, "androidx.compose.material.FloatingActionButton (FloatingActionButton.kt:90)");
                }
                if (mVar3 == null) {
                    mVar6.s(36083320);
                    objN2 = mVar6.N();
                    if (objN2 == m.INSTANCE.a()) {
                        objN2 = l.a();
                        mVar6.G(objN2);
                    }
                    mVar7 = (f0.m) objN2;
                    mVar6.q();
                } else {
                    mVar6.s(1163327);
                    mVar6.q();
                    mVar7 = mVar3;
                }
                objN = mVar6.N();
                if (objN == m.INSTANCE.a()) {
                    objN = new Function1() { // from class: c1.k3
                        public final Object invoke(Object obj) {
                            return C0301n3.g((g0) obj);
                        }
                    };
                    mVar6.G(objN);
                }
                eVar = eVar3;
                long j14 = jD;
                v7.d(function1, u.f(eVar3, z6, (Function1) objN, 1, null), false, x1Var4, j11, j14, null, i3VarA.a(mVar7, mVar6, (i8 >> 15) & 112).getValue().getValue(), mVar7, v.e(-1823447062, true, new b(jD, function2), mVar6, 54), mVar6, (i8 & 14) | 805306368 | (i8 & 7168) | (57344 & i8) | (i8 & 458752), 68);
                if (w.P()) {
                    w.X();
                }
                i3Var2 = i3VarA;
                mVar4 = mVar6;
                mVar5 = mVar3;
                x1Var3 = x1Var4;
                j9 = j11;
                j10 = j14;
            } else {
                mVarA.n();
                mVar4 = mVarA;
                mVar5 = mVar3;
                x1Var3 = x1Var2;
                j9 = j8;
                j10 = jD;
                i3Var2 = i3Var;
            }
            eVar2 = eVar;
            w3VarC = mVar4.C();
            if (w3VarC != null) {
                w3VarC.a(new Function2() { // from class: c1.l3
                    public final Object invoke(Object obj, Object obj2) {
                        return C0301n3.h(function0, eVar2, mVar5, x1Var3, j9, j10, i3Var2, function2, i6, i7, (m) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i8 |= 384;
        mVar3 = mVar;
        if ((i6 & 3072) == 0) {
            if ((i7 & 8) == 0) {
                x1Var2 = x1Var;
                if (mVarA.changed(x1Var2)) {
                }
                i8 |= i15;
            } else {
                x1Var2 = x1Var;
            }
            i8 |= i15;
        } else {
            x1Var2 = x1Var;
        }
        if ((i6 & 24576) == 0) {
            if ((i7 & 16) == 0) {
                j8 = j6;
                if (mVarA.x(j8)) {
                }
                i8 |= i16;
            } else {
                j8 = j6;
            }
            i8 |= i16;
        } else {
            j8 = j6;
        }
        if ((196608 & i6) == 0) {
            if ((i7 & 32) == 0) {
                jD = j7;
                if (mVarA.x(jD)) {
                }
                i8 |= i17;
            } else {
                jD = j7;
            }
            i8 |= i17;
        } else {
            jD = j7;
        }
        if ((i6 & 1572864) != 0) {
            if ((i7 & 64) == 0) {
                i13 = 524288;
            } else {
                i13 = 524288;
            }
            i8 |= i13;
        }
        if ((i7 & 128) != 0) {
            i8 |= 12582912;
        } else if ((i6 & 12582912) == 0) {
            if (mVarA.P(function2)) {
                i11 = 8388608;
            } else {
                i11 = 4194304;
            }
            i8 |= i11;
        }
        if ((4793491 & i8) != 4793490) {
            z5 = true;
        } else {
            z5 = false;
        }
        if (mVarA.e(z5, i8 & 1)) {
            mVarA.Q();
            if ((i6 & 1) != 0) {
                if (i14 != 0) {
                    eVar3 = e.INSTANCE;
                } else {
                    eVar3 = eVar;
                }
                if (i9 != 0) {
                    mVar3 = null;
                }
                if ((i7 & 8) != 0) {
                    x1VarB = z3.f10204a.b(mVarA, 6).getSmall().b(o0.c.a(50));
                    i8 &= -7169;
                } else {
                    x1VarB = x1Var2;
                }
                if ((i7 & 16) != 0) {
                    jL = z3.f10204a.a(mVarA, 6).l();
                    i8 &= -57345;
                } else {
                    jL = j8;
                }
                if ((i7 & 32) != 0) {
                    jD = n0.d(jL, mVarA, (i8 >> 12) & 14);
                    i8 &= -458753;
                }
                if ((i7 & 64) != 0) {
                    i3VarA = h3.f9053a.a(0.0f, 0.0f, 0.0f, 0.0f, mVarA, 24576, 15);
                    mVar6 = mVarA;
                    i8 &= -3670017;
                } else {
                    mVar6 = mVarA;
                    i3VarA = i3Var;
                }
                x1Var4 = x1VarB;
                j11 = jL;
                z6 = false;
                i12 = -482679837;
            } else {
                if (i14 != 0) {
                    eVar3 = e.INSTANCE;
                } else {
                    eVar3 = eVar;
                }
                if (i9 != 0) {
                    mVar3 = null;
                }
                if ((i7 & 8) != 0) {
                    x1VarB = z3.f10204a.b(mVarA, 6).getSmall().b(o0.c.a(50));
                    i8 &= -7169;
                } else {
                    x1VarB = x1Var2;
                }
                if ((i7 & 16) != 0) {
                    jL = z3.f10204a.a(mVarA, 6).l();
                    i8 &= -57345;
                } else {
                    jL = j8;
                }
                if ((i7 & 32) != 0) {
                    jD = n0.d(jL, mVarA, (i8 >> 12) & 14);
                    i8 &= -458753;
                }
                if ((i7 & 64) != 0) {
                    i3VarA = h3.f9053a.a(0.0f, 0.0f, 0.0f, 0.0f, mVarA, 24576, 15);
                    mVar6 = mVarA;
                    i8 &= -3670017;
                } else {
                    mVar6 = mVarA;
                    i3VarA = i3Var;
                }
                x1Var4 = x1VarB;
                j11 = jL;
                z6 = false;
                i12 = -482679837;
            }
            mVar6.H();
            if (w.P()) {
                w.Y(i12, i8, -1, "androidx.compose.material.FloatingActionButton (FloatingActionButton.kt:90)");
            }
            if (mVar3 == null) {
                mVar6.s(36083320);
                objN2 = mVar6.N();
                if (objN2 == m.INSTANCE.a()) {
                    objN2 = l.a();
                    mVar6.G(objN2);
                }
                mVar7 = (f0.m) objN2;
                mVar6.q();
            } else {
                mVar6.s(1163327);
                mVar6.q();
                mVar7 = mVar3;
            }
            objN = mVar6.N();
            if (objN == m.INSTANCE.a()) {
                objN = new Function1() { // from class: c1.k3
                    public final Object invoke(Object obj) {
                        return C0301n3.g((g0) obj);
                    }
                };
                mVar6.G(objN);
            }
            eVar = eVar3;
            long j15 = jD;
            v7.d(function1, u.f(eVar3, z6, (Function1) objN, 1, null), false, x1Var4, j11, j15, null, i3VarA.a(mVar7, mVar6, (i8 >> 15) & 112).getValue().getValue(), mVar7, v.e(-1823447062, true, new b(jD, function2), mVar6, 54), mVar6, (i8 & 14) | 805306368 | (i8 & 7168) | (57344 & i8) | (i8 & 458752), 68);
            if (w.P()) {
                w.X();
            }
            i3Var2 = i3VarA;
            mVar4 = mVar6;
            mVar5 = mVar3;
            x1Var3 = x1Var4;
            j9 = j11;
            j10 = j15;
        } else {
            mVarA.n();
            mVar4 = mVarA;
            mVar5 = mVar3;
            x1Var3 = x1Var2;
            j9 = j8;
            j10 = jD;
            i3Var2 = i3Var;
        }
        eVar2 = eVar;
        w3VarC = mVar4.C();
        if (w3VarC != null) {
            w3VarC.a(new Function2() { // from class: c1.l3
                public final Object invoke(Object obj, Object obj2) {
                    return C0301n3.h(function0, eVar2, mVar5, x1Var3, j9, j10, i3Var2, function2, i6, i7, (m) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit g(g0 g0Var) {
        p002g3.d0.q0(g0Var, p002g3.j.INSTANCE.a());
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit h(Function0 function0, e eVar, f0.m mVar, x1 x1Var, long j6, long j7, i3 i3Var, Function2 function2, int i6, int i7, m mVar2, int i8) {
        f(function0, eVar, mVar, x1Var, j6, j7, i3Var, function2, mVar2, b3.a(i6 | 1), i7);
        return Unit.INSTANCE;
    }
}
