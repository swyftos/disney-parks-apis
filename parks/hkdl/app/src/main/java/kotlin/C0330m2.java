package kotlin;

import androidx.compose.foundation.layout.b3;
import androidx.compose.foundation.layout.f3;
import androidx.compose.foundation.layout.g3;
import androidx.compose.foundation.layout.i;
import androidx.compose.foundation.layout.j3;
import androidx.compose.foundation.layout.o2;
import androidx.compose.foundation.layout.p;
import androidx.compose.foundation.layout.v;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.d;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.c;
import androidx.compose.ui.graphics.i0;
import androidx.compose.ui.graphics.x1;
import com.baidu.location.LocationConst;
import e0.l;
import e0.m;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import p004d3.f0;
import p004d3.j;
import p004d3.u;
import p008k1.b0;
import p008k1.c0;
import p008k1.d3;
import p008k1.g;
import p008k1.h2;
import p008k1.k2;
import p008k1.q3;
import u2.d0;
import u3.h;
import y1.e;

/* JADX INFO: renamed from: b1.m2, reason: from Kotlin metadata and case insensitive filesystem */
/* JADX INFO: loaded from: hkdl-dex\classes.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\t\u001ai\u0010\u000f\u001a\u00020\u00012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u00002\b\b\u0002\u0010\u0004\u001a\u00020\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00052\b\b\u0002\u0010\b\u001a\u00020\u00072\b\b\u0002\u0010\n\u001a\u00020\t2\b\b\u0002\u0010\u000b\u001a\u00020\t2\b\b\u0002\u0010\r\u001a\u00020\f2\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00010\u0000H\u0007¢\u0006\u0004\b\u000f\u0010\u0010\u001a{\u0010\u0013\u001a\u00020\u00012\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00010\u00002\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u00002\b\b\u0002\u0010\u0004\u001a\u00020\u00032\u0010\b\u0002\u0010\u0012\u001a\n\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u00002\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00052\b\b\u0002\u0010\b\u001a\u00020\u00072\b\b\u0002\u0010\n\u001a\u00020\t2\b\b\u0002\u0010\u000b\u001a\u00020\t2\b\b\u0002\u0010\r\u001a\u00020\fH\u0007¢\u0006\u0004\b\u0013\u0010\u0014\"\u0014\u0010\u0018\u001a\u00020\u00158\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017\"\u0014\u0010\u001a\u001a\u00020\u00158\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010\u0017\"\u0014\u0010\u001c\u001a\u00020\u00158\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010\u0017\"\u0014\u0010\u001d\u001a\u00020\u00158\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u0017¨\u0006\u001e"}, d2 = {"Lkotlin/Function0;", "", "onClick", "Landroidx/compose/ui/Modifier;", "modifier", "Le0/m;", "interactionSource", "Landroidx/compose/ui/graphics/x1;", "shape", "Landroidx/compose/ui/graphics/i0;", "backgroundColor", "contentColor", "Lb1/h2;", "elevation", "content", "f", "(Lkotlin/jvm/functions/Function0;Landroidx/compose/ui/Modifier;Le0/m;Landroidx/compose/ui/graphics/x1;JJLb1/h2;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/Composer;II)V", "text", "icon", "d", "(Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function0;Landroidx/compose/ui/Modifier;Lkotlin/jvm/functions/Function2;Le0/m;Landroidx/compose/ui/graphics/x1;JJLb1/h2;Landroidx/compose/runtime/Composer;II)V", "Lu3/h;", "a", "F", "FabSize", "b", "ExtendedFabSize", "c", "ExtendedFabIconPadding", "ExtendedFabTextPadding", "material"}, k = 2, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nFloatingActionButton.kt\nKotlin\n*S Kotlin\n*F\n+ 1 FloatingActionButton.kt\nandroidx/compose/material/FloatingActionButtonKt\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 3 Dp.kt\nandroidx/compose/ui/unit/DpKt\n*L\n1#1,398:1\n1282#2,6:399\n1282#2,6:405\n113#3:411\n113#3:412\n113#3:413\n113#3:414\n*S KotlinDebug\n*F\n+ 1 FloatingActionButton.kt\nandroidx/compose/material/FloatingActionButtonKt\n*L\n93#1:399,6\n96#1:405,6\n394#1:411\n395#1:412\n396#1:413\n397#1:414\n*E\n"})
public final class C0330m2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final float f9391a = h.h(56);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final float f9392b = h.h(48);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final float f9393c = h.h(12);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final float f9394d = h.h(20);

    /* JADX INFO: renamed from: b1.m2$a */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nFloatingActionButton.kt\nKotlin\n*S Kotlin\n*F\n+ 1 FloatingActionButton.kt\nandroidx/compose/material/FloatingActionButtonKt$ExtendedFloatingActionButton$1\n+ 2 Row.kt\nandroidx/compose/foundation/layout/RowKt\n+ 3 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 4 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 5 Composer.kt\nandroidx/compose/runtime/Updater\n*L\n1#1,398:1\n99#2:399\n96#2,9:400\n106#2:439\n79#3,6:409\n86#3,3:424\n89#3,2:433\n93#3:438\n347#4,9:415\n356#4,3:435\n4206#5,6:427\n*S KotlinDebug\n*F\n+ 1 FloatingActionButton.kt\nandroidx/compose/material/FloatingActionButtonKt$ExtendedFloatingActionButton$1\n*L\n171#1:399\n171#1:400,9\n171#1:439\n171#1:409,6\n171#1:424,3\n171#1:433,2\n171#1:438\n171#1:415,9\n171#1:435,3\n171#1:427,6\n*E\n"})
    static final class a implements Function2<Composer, Integer, Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Function2<Composer, Integer, Unit> f9395a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ Function2<Composer, Integer, Unit> f9396b;

        /* JADX WARN: Multi-variable type inference failed */
        a(Function2<? super Composer, ? super Integer, Unit> function2, Function2<? super Composer, ? super Integer, Unit> function3) {
            this.f9395a = function2;
            this.f9396b = function3;
        }

        public final void a(Composer composer, int i6) {
            if (!composer.g((i6 & 3) != 2, i6 & 1)) {
                composer.r();
                return;
            }
            if (d.P()) {
                d.Y(-555697957, i6, -1, "androidx.compose.material.ExtendedFloatingActionButton.<anonymous> (FloatingActionButton.kt:169)");
            }
            float f6 = this.f9395a == null ? C0330m2.f9394d : C0330m2.f9393c;
            Modifier.Companion companion = Modifier.INSTANCE;
            Modifier modifierR = o2.r(companion, f6, 0.0f, C0330m2.f9394d, 0.0f, 10, null);
            e.c cVarI = e.INSTANCE.i();
            Function2<Composer, Integer, Unit> function2 = this.f9395a;
            Function2<Composer, Integer, Unit> function3 = this.f9396b;
            d0 d0VarB = b3.b(i.f3440a.j(), cVarI, composer, 48);
            int iA = g.a(composer, 0);
            c0 c0VarI = composer.i();
            Modifier modifierE = c.e(composer, modifierR);
            w2.g.Companion companion2 = w2.g.INSTANCE;
            Function0<w2.g> function0A = companion2.a();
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
            q3.b(composerA, d0VarB, companion2.e());
            q3.b(composerA, c0VarI, companion2.g());
            Function2<w2.g, Integer, Unit> function2B = companion2.b();
            if (composerA.getInserting() || !Intrinsics.areEqual(composerA.O(), Integer.valueOf(iA))) {
                composerA.I(Integer.valueOf(iA));
                composerA.e(Integer.valueOf(iA), function2B);
            }
            q3.b(composerA, modifierE, companion2.f());
            f3 f3Var = f3.f3382a;
            if (function2 != null) {
                composer.v(185611238);
                function2.invoke(composer, 0);
                j3.a(g3.w(companion, C0330m2.f9393c), composer, 6);
                composer.t();
            } else {
                composer.v(185708299);
                composer.t();
            }
            function3.invoke(composer, 0);
            composer.l();
            if (d.P()) {
                d.X();
            }
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            a((Composer) obj, ((Number) obj2).intValue());
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: b1.m2$b */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    static final class b implements Function2<Composer, Integer, Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ long f9397a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ Function2<Composer, Integer, Unit> f9398b;

        /* JADX INFO: renamed from: b1.m2$b$a */
        @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
        static final class a implements Function2<Composer, Integer, Unit> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ Function2<Composer, Integer, Unit> f9399a;

            /* JADX INFO: renamed from: b1.m2$b$a$a, reason: collision with other inner class name */
            @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
            @SourceDebugExtension({"SMAP\nFloatingActionButton.kt\nKotlin\n*S Kotlin\n*F\n+ 1 FloatingActionButton.kt\nandroidx/compose/material/FloatingActionButtonKt$FloatingActionButton$2$1$1\n+ 2 Box.kt\nandroidx/compose/foundation/layout/BoxKt\n+ 3 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 4 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 5 Composer.kt\nandroidx/compose/runtime/Updater\n*L\n1#1,398:1\n70#2:399\n68#2,8:400\n77#2:438\n79#3,6:408\n86#3,3:423\n89#3,2:432\n93#3:437\n347#4,9:414\n356#4,3:434\n4206#5,6:426\n*S KotlinDebug\n*F\n+ 1 FloatingActionButton.kt\nandroidx/compose/material/FloatingActionButtonKt$FloatingActionButton$2$1$1\n*L\n105#1:399\n105#1:400,8\n105#1:438\n105#1:408,6\n105#1:423,3\n105#1:432,2\n105#1:437\n105#1:414,9\n105#1:434,3\n105#1:426,6\n*E\n"})
            static final class C0133a implements Function2<Composer, Integer, Unit> {

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                final /* synthetic */ Function2<Composer, Integer, Unit> f9400a;

                /* JADX WARN: Multi-variable type inference failed */
                C0133a(Function2<? super Composer, ? super Integer, Unit> function2) {
                    this.f9400a = function2;
                }

                public final void a(Composer composer, int i6) {
                    if (!composer.g((i6 & 3) != 2, i6 & 1)) {
                        composer.r();
                        return;
                    }
                    if (d.P()) {
                        d.Y(-1686273317, i6, -1, "androidx.compose.material.FloatingActionButton.<anonymous>.<anonymous>.<anonymous> (FloatingActionButton.kt:104)");
                    }
                    Modifier modifierA = g3.a(Modifier.INSTANCE, C0330m2.f9391a, C0330m2.f9391a);
                    e eVarE = e.INSTANCE.e();
                    Function2<Composer, Integer, Unit> function2 = this.f9400a;
                    d0 d0VarI = p.i(eVarE, false);
                    int iA = g.a(composer, 0);
                    c0 c0VarI = composer.i();
                    Modifier modifierE = c.e(composer, modifierA);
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
                    if (composerA.getInserting() || !Intrinsics.areEqual(composerA.O(), Integer.valueOf(iA))) {
                        composerA.I(Integer.valueOf(iA));
                        composerA.e(Integer.valueOf(iA), function2B);
                    }
                    q3.b(composerA, modifierE, companion.f());
                    v vVar = v.f3649a;
                    function2.invoke(composer, 0);
                    composer.l();
                    if (d.P()) {
                        d.X();
                    }
                }

                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                    a((Composer) obj, ((Number) obj2).intValue());
                    return Unit.INSTANCE;
                }
            }

            /* JADX WARN: Multi-variable type inference failed */
            a(Function2<? super Composer, ? super Integer, Unit> function2) {
                this.f9399a = function2;
            }

            public final void a(Composer composer, int i6) {
                if (!composer.g((i6 & 3) != 2, i6 & 1)) {
                    composer.r();
                    return;
                }
                if (d.P()) {
                    d.Y(-1072292694, i6, -1, "androidx.compose.material.FloatingActionButton.<anonymous>.<anonymous> (FloatingActionButton.kt:103)");
                }
                y5.j(s2.f9692a.c(composer, 6).getButton(), s1.v.e(-1686273317, true, new C0133a(this.f9399a), composer, 54), composer, 48);
                if (d.P()) {
                    d.X();
                }
            }

            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                a((Composer) obj, ((Number) obj2).intValue());
                return Unit.INSTANCE;
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        b(long j6, Function2<? super Composer, ? super Integer, Unit> function2) {
            this.f9397a = j6;
            this.f9398b = function2;
        }

        public final void a(Composer composer, int i6) {
            if (!composer.g((i6 & 3) != 2, i6 & 1)) {
                composer.r();
                return;
            }
            if (d.P()) {
                d.Y(-1823447062, i6, -1, "androidx.compose.material.FloatingActionButton.<anonymous> (FloatingActionButton.kt:102)");
            }
            b0.c(l0.c().d(Float.valueOf(i0.s(this.f9397a))), s1.v.e(-1072292694, true, new a(this.f9398b), composer, 54), composer, h2.f19058i | 48);
            if (d.P()) {
                d.X();
            }
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            a((Composer) obj, ((Number) obj2).intValue());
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
    public static final void d(final Function2<? super Composer, ? super Integer, Unit> function2, final Function0<Unit> function0, Modifier modifier, Function2<? super Composer, ? super Integer, Unit> function3, m mVar, x1 x1Var, long j6, long j7, h2 h2Var, Composer composer, final int i6, final int i7) {
        int i8;
        Function0<Unit> function1;
        Modifier modifier2;
        int i9;
        Function2<? super Composer, ? super Integer, Unit> function4;
        int i10;
        int i11;
        m mVar2;
        int i12;
        x1 x1VarB;
        final h2 h2Var2;
        boolean z6;
        final Modifier modifier3;
        Composer composer2;
        final Function2<? super Composer, ? super Integer, Unit> function5;
        final m mVar3;
        final x1 x1Var2;
        final long j8;
        final long j9;
        d3 d3VarF;
        int i13;
        long jL;
        long jD;
        Composer composer3;
        h2 h2VarA;
        long j10;
        long j11;
        int i14;
        int i15;
        Composer composerD = composer.D(-1506973027);
        if ((i7 & 1) != 0) {
            i8 = i6 | 6;
        } else if ((i6 & 6) == 0) {
            i8 = (composerD.R(function2) ? 4 : 2) | i6;
        } else {
            i8 = i6;
        }
        if ((i7 & 2) != 0) {
            i8 |= 48;
            function1 = function0;
        } else {
            function1 = function0;
            if ((i6 & 48) == 0) {
                i8 |= composerD.R(function1) ? 32 : 16;
            }
        }
        int i16 = i7 & 4;
        if (i16 == 0) {
            if ((i6 & 384) == 0) {
                modifier2 = modifier;
                i8 |= composerD.changed(modifier2) ? 256 : 128;
            }
            i9 = i7 & 8;
            if (i9 != 0) {
                if ((i6 & 3072) == 0) {
                    function4 = function3;
                    if (composerD.R(function4)) {
                        i10 = 2048;
                    } else {
                        i10 = 1024;
                    }
                    i8 |= i10;
                }
                i11 = i7 & 16;
                if (i11 != 0) {
                    if ((i6 & 24576) == 0) {
                        mVar2 = mVar;
                        if (composerD.changed(mVar2)) {
                            i12 = 16384;
                        } else {
                            i12 = 8192;
                        }
                        i8 |= i12;
                    }
                    if ((196608 & i6) == 0) {
                        if ((i7 & 32) == 0) {
                            x1VarB = x1Var;
                            int i17 = composerD.changed(x1VarB) ? 131072 : 65536;
                            i8 |= i17;
                        } else {
                            x1VarB = x1Var;
                        }
                        i8 |= i17;
                    } else {
                        x1VarB = x1Var;
                    }
                    if ((1572864 & i6) != 0) {
                        if ((i7 & 64) == 0 || !composerD.A(j6)) {
                            i15 = 524288;
                        } else {
                            i15 = 1048576;
                        }
                        i8 |= i15;
                    }
                    if ((i6 & 12582912) != 0) {
                        if ((i7 & 128) == 0 || !composerD.A(j7)) {
                            i14 = 4194304;
                        } else {
                            i14 = 8388608;
                        }
                        i8 |= i14;
                    }
                    if ((100663296 & i6) == 0) {
                        if ((i7 & 256) == 0) {
                            h2Var2 = h2Var;
                            int i18 = composerD.changed(h2Var2) ? 67108864 : 33554432;
                            i8 |= i18;
                        } else {
                            h2Var2 = h2Var;
                        }
                        i8 |= i18;
                    } else {
                        h2Var2 = h2Var;
                    }
                    if ((i8 & 38347923) != 38347922) {
                        z6 = true;
                    } else {
                        z6 = false;
                    }
                    if (composerD.g(z6, i8 & 1)) {
                        composerD.S();
                        if ((i6 & 1) != 0 || composerD.s()) {
                            if (i16 != 0) {
                                modifier2 = Modifier.INSTANCE;
                            }
                            if (i9 != 0) {
                                function4 = null;
                            }
                            if (i11 != 0) {
                                mVar2 = null;
                            }
                            if ((i7 & 32) != 0) {
                                i8 &= -458753;
                                x1VarB = s2.f9692a.b(composerD, 6).getSmall().b(n0.c.a(50));
                            }
                            if ((i7 & 64) != 0) {
                                i13 = i8 & (-3670017);
                                jL = s2.f9692a.a(composerD, 6).l();
                            } else {
                                i13 = i8;
                                jL = j6;
                            }
                            if ((i7 & 128) != 0) {
                                jD = f0.d(jL, composerD, (i13 >> 18) & 14);
                                i13 &= -29360129;
                            } else {
                                jD = j7;
                            }
                            if ((i7 & 256) != 0) {
                                composer3 = composerD;
                                i13 &= -234881025;
                                h2VarA = g2.f9202a.a(0.0f, 0.0f, 0.0f, 0.0f, composerD, 24576, 15);
                            } else {
                                composer3 = composerD;
                                h2VarA = h2Var2;
                            }
                            j10 = jD;
                            j11 = jL;
                            i8 = i13;
                        } else {
                            composerD.r();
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
                            composer3 = composerD;
                            mVar2 = mVar2;
                            h2VarA = h2Var2;
                        }
                        x1 x1Var3 = x1VarB;
                        composer3.J();
                        if (d.P()) {
                            d.Y(-1506973027, i8, -1, "androidx.compose.material.ExtendedFloatingActionButton (FloatingActionButton.kt:159)");
                        }
                        float f6 = f9392b;
                        int i19 = i8 >> 6;
                        f(function1, g3.v(modifier2, f6, f6, 0.0f, 0.0f, 12, null), mVar2, x1Var3, j11, j10, h2VarA, s1.v.e(-555697957, true, new a(function4, function2), composer3, 54), composer3, 12582912 | ((i8 >> 3) & 14) | (i19 & 896) | (i19 & 7168) | (57344 & i19) | (458752 & i19) | (i19 & 3670016), 0);
                        if (d.P()) {
                            d.X();
                        }
                        modifier3 = modifier2;
                        composer2 = composer3;
                        function5 = function4;
                        mVar3 = mVar2;
                        x1Var2 = x1Var3;
                        j8 = j11;
                        j9 = j10;
                        h2Var2 = h2VarA;
                    } else {
                        composerD.r();
                        modifier3 = modifier2;
                        composer2 = composerD;
                        function5 = function4;
                        mVar3 = mVar2;
                        x1Var2 = x1VarB;
                        j8 = j6;
                        j9 = j7;
                    }
                    d3VarF = composer2.F();
                    if (d3VarF != null) {
                        d3VarF.a(new Function2() { // from class: b1.l2
                            public final Object invoke(Object obj, Object obj2) {
                                return C0330m2.e(function2, function0, modifier3, function5, mVar3, x1Var2, j8, j9, h2Var2, i6, i7, (Composer) obj, ((Integer) obj2).intValue());
                            }
                        });
                    }
                }
                i8 |= 24576;
                mVar2 = mVar;
                if ((196608 & i6) == 0) {
                    if ((i7 & 32) == 0) {
                        x1VarB = x1Var;
                        if (composerD.changed(x1VarB)) {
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
                        h2Var2 = h2Var;
                        if (composerD.changed(h2Var2)) {
                        }
                        i8 |= i18;
                    } else {
                        h2Var2 = h2Var;
                    }
                    i8 |= i18;
                } else {
                    h2Var2 = h2Var;
                }
                if ((i8 & 38347923) != 38347922) {
                    z6 = true;
                } else {
                    z6 = false;
                }
                if (composerD.g(z6, i8 & 1)) {
                    composerD.S();
                    if ((i6 & 1) != 0) {
                        if (i16 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        }
                        if (i9 != 0) {
                            function4 = null;
                        }
                        if (i11 != 0) {
                            mVar2 = null;
                        }
                        if ((i7 & 32) != 0) {
                            i8 &= -458753;
                            x1VarB = s2.f9692a.b(composerD, 6).getSmall().b(n0.c.a(50));
                        }
                        if ((i7 & 64) != 0) {
                            i13 = i8 & (-3670017);
                            jL = s2.f9692a.a(composerD, 6).l();
                        } else {
                            i13 = i8;
                            jL = j6;
                        }
                        if ((i7 & 128) != 0) {
                            jD = f0.d(jL, composerD, (i13 >> 18) & 14);
                            i13 &= -29360129;
                        } else {
                            jD = j7;
                        }
                        if ((i7 & 256) != 0) {
                            composer3 = composerD;
                            i13 &= -234881025;
                            h2VarA = g2.f9202a.a(0.0f, 0.0f, 0.0f, 0.0f, composerD, 24576, 15);
                        } else {
                            composer3 = composerD;
                            h2VarA = h2Var2;
                        }
                        j10 = jD;
                        j11 = jL;
                        i8 = i13;
                    } else {
                        if (i16 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        }
                        if (i9 != 0) {
                            function4 = null;
                        }
                        if (i11 != 0) {
                            mVar2 = null;
                        }
                        if ((i7 & 32) != 0) {
                            i8 &= -458753;
                            x1VarB = s2.f9692a.b(composerD, 6).getSmall().b(n0.c.a(50));
                        }
                        if ((i7 & 64) != 0) {
                            i13 = i8 & (-3670017);
                            jL = s2.f9692a.a(composerD, 6).l();
                        } else {
                            i13 = i8;
                            jL = j6;
                        }
                        if ((i7 & 128) != 0) {
                            jD = f0.d(jL, composerD, (i13 >> 18) & 14);
                            i13 &= -29360129;
                        } else {
                            jD = j7;
                        }
                        if ((i7 & 256) != 0) {
                            composer3 = composerD;
                            i13 &= -234881025;
                            h2VarA = g2.f9202a.a(0.0f, 0.0f, 0.0f, 0.0f, composerD, 24576, 15);
                        } else {
                            composer3 = composerD;
                            h2VarA = h2Var2;
                        }
                        j10 = jD;
                        j11 = jL;
                        i8 = i13;
                    }
                    x1 x1Var4 = x1VarB;
                    composer3.J();
                    if (d.P()) {
                        d.Y(-1506973027, i8, -1, "androidx.compose.material.ExtendedFloatingActionButton (FloatingActionButton.kt:159)");
                    }
                    float f7 = f9392b;
                    int i110 = i8 >> 6;
                    f(function1, g3.v(modifier2, f7, f7, 0.0f, 0.0f, 12, null), mVar2, x1Var4, j11, j10, h2VarA, s1.v.e(-555697957, true, new a(function4, function2), composer3, 54), composer3, 12582912 | ((i8 >> 3) & 14) | (i110 & 896) | (i110 & 7168) | (57344 & i110) | (458752 & i110) | (i110 & 3670016), 0);
                    if (d.P()) {
                        d.X();
                    }
                    modifier3 = modifier2;
                    composer2 = composer3;
                    function5 = function4;
                    mVar3 = mVar2;
                    x1Var2 = x1Var4;
                    j8 = j11;
                    j9 = j10;
                    h2Var2 = h2VarA;
                } else {
                    composerD.r();
                    modifier3 = modifier2;
                    composer2 = composerD;
                    function5 = function4;
                    mVar3 = mVar2;
                    x1Var2 = x1VarB;
                    j8 = j6;
                    j9 = j7;
                }
                d3VarF = composer2.F();
                if (d3VarF != null) {
                    d3VarF.a(new Function2() { // from class: b1.l2
                        public final Object invoke(Object obj, Object obj2) {
                            return C0330m2.e(function2, function0, modifier3, function5, mVar3, x1Var2, j8, j9, h2Var2, i6, i7, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i8 |= 3072;
            function4 = function3;
            i11 = i7 & 16;
            if (i11 != 0) {
                if ((i6 & 24576) == 0) {
                    mVar2 = mVar;
                    if (composerD.changed(mVar2)) {
                        i12 = 16384;
                    } else {
                        i12 = 8192;
                    }
                    i8 |= i12;
                }
                if ((196608 & i6) == 0) {
                    if ((i7 & 32) == 0) {
                        x1VarB = x1Var;
                        if (composerD.changed(x1VarB)) {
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
                        h2Var2 = h2Var;
                        if (composerD.changed(h2Var2)) {
                        }
                        i8 |= i18;
                    } else {
                        h2Var2 = h2Var;
                    }
                    i8 |= i18;
                } else {
                    h2Var2 = h2Var;
                }
                if ((i8 & 38347923) != 38347922) {
                    z6 = true;
                } else {
                    z6 = false;
                }
                if (composerD.g(z6, i8 & 1)) {
                    composerD.S();
                    if ((i6 & 1) != 0) {
                        if (i16 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        }
                        if (i9 != 0) {
                            function4 = null;
                        }
                        if (i11 != 0) {
                            mVar2 = null;
                        }
                        if ((i7 & 32) != 0) {
                            i8 &= -458753;
                            x1VarB = s2.f9692a.b(composerD, 6).getSmall().b(n0.c.a(50));
                        }
                        if ((i7 & 64) != 0) {
                            i13 = i8 & (-3670017);
                            jL = s2.f9692a.a(composerD, 6).l();
                        } else {
                            i13 = i8;
                            jL = j6;
                        }
                        if ((i7 & 128) != 0) {
                            jD = f0.d(jL, composerD, (i13 >> 18) & 14);
                            i13 &= -29360129;
                        } else {
                            jD = j7;
                        }
                        if ((i7 & 256) != 0) {
                            composer3 = composerD;
                            i13 &= -234881025;
                            h2VarA = g2.f9202a.a(0.0f, 0.0f, 0.0f, 0.0f, composerD, 24576, 15);
                        } else {
                            composer3 = composerD;
                            h2VarA = h2Var2;
                        }
                        j10 = jD;
                        j11 = jL;
                        i8 = i13;
                    } else {
                        if (i16 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        }
                        if (i9 != 0) {
                            function4 = null;
                        }
                        if (i11 != 0) {
                            mVar2 = null;
                        }
                        if ((i7 & 32) != 0) {
                            i8 &= -458753;
                            x1VarB = s2.f9692a.b(composerD, 6).getSmall().b(n0.c.a(50));
                        }
                        if ((i7 & 64) != 0) {
                            i13 = i8 & (-3670017);
                            jL = s2.f9692a.a(composerD, 6).l();
                        } else {
                            i13 = i8;
                            jL = j6;
                        }
                        if ((i7 & 128) != 0) {
                            jD = f0.d(jL, composerD, (i13 >> 18) & 14);
                            i13 &= -29360129;
                        } else {
                            jD = j7;
                        }
                        if ((i7 & 256) != 0) {
                            composer3 = composerD;
                            i13 &= -234881025;
                            h2VarA = g2.f9202a.a(0.0f, 0.0f, 0.0f, 0.0f, composerD, 24576, 15);
                        } else {
                            composer3 = composerD;
                            h2VarA = h2Var2;
                        }
                        j10 = jD;
                        j11 = jL;
                        i8 = i13;
                    }
                    x1 x1Var5 = x1VarB;
                    composer3.J();
                    if (d.P()) {
                        d.Y(-1506973027, i8, -1, "androidx.compose.material.ExtendedFloatingActionButton (FloatingActionButton.kt:159)");
                    }
                    float f8 = f9392b;
                    int i111 = i8 >> 6;
                    f(function1, g3.v(modifier2, f8, f8, 0.0f, 0.0f, 12, null), mVar2, x1Var5, j11, j10, h2VarA, s1.v.e(-555697957, true, new a(function4, function2), composer3, 54), composer3, 12582912 | ((i8 >> 3) & 14) | (i111 & 896) | (i111 & 7168) | (57344 & i111) | (458752 & i111) | (i111 & 3670016), 0);
                    if (d.P()) {
                        d.X();
                    }
                    modifier3 = modifier2;
                    composer2 = composer3;
                    function5 = function4;
                    mVar3 = mVar2;
                    x1Var2 = x1Var5;
                    j8 = j11;
                    j9 = j10;
                    h2Var2 = h2VarA;
                } else {
                    composerD.r();
                    modifier3 = modifier2;
                    composer2 = composerD;
                    function5 = function4;
                    mVar3 = mVar2;
                    x1Var2 = x1VarB;
                    j8 = j6;
                    j9 = j7;
                }
                d3VarF = composer2.F();
                if (d3VarF != null) {
                    d3VarF.a(new Function2() { // from class: b1.l2
                        public final Object invoke(Object obj, Object obj2) {
                            return C0330m2.e(function2, function0, modifier3, function5, mVar3, x1Var2, j8, j9, h2Var2, i6, i7, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i8 |= 24576;
            mVar2 = mVar;
            if ((196608 & i6) == 0) {
                if ((i7 & 32) == 0) {
                    x1VarB = x1Var;
                    if (composerD.changed(x1VarB)) {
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
                    h2Var2 = h2Var;
                    if (composerD.changed(h2Var2)) {
                    }
                    i8 |= i18;
                } else {
                    h2Var2 = h2Var;
                }
                i8 |= i18;
            } else {
                h2Var2 = h2Var;
            }
            if ((i8 & 38347923) != 38347922) {
                z6 = true;
            } else {
                z6 = false;
            }
            if (composerD.g(z6, i8 & 1)) {
                composerD.S();
                if ((i6 & 1) != 0) {
                    if (i16 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    }
                    if (i9 != 0) {
                        function4 = null;
                    }
                    if (i11 != 0) {
                        mVar2 = null;
                    }
                    if ((i7 & 32) != 0) {
                        i8 &= -458753;
                        x1VarB = s2.f9692a.b(composerD, 6).getSmall().b(n0.c.a(50));
                    }
                    if ((i7 & 64) != 0) {
                        i13 = i8 & (-3670017);
                        jL = s2.f9692a.a(composerD, 6).l();
                    } else {
                        i13 = i8;
                        jL = j6;
                    }
                    if ((i7 & 128) != 0) {
                        jD = f0.d(jL, composerD, (i13 >> 18) & 14);
                        i13 &= -29360129;
                    } else {
                        jD = j7;
                    }
                    if ((i7 & 256) != 0) {
                        composer3 = composerD;
                        i13 &= -234881025;
                        h2VarA = g2.f9202a.a(0.0f, 0.0f, 0.0f, 0.0f, composerD, 24576, 15);
                    } else {
                        composer3 = composerD;
                        h2VarA = h2Var2;
                    }
                    j10 = jD;
                    j11 = jL;
                    i8 = i13;
                } else {
                    if (i16 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    }
                    if (i9 != 0) {
                        function4 = null;
                    }
                    if (i11 != 0) {
                        mVar2 = null;
                    }
                    if ((i7 & 32) != 0) {
                        i8 &= -458753;
                        x1VarB = s2.f9692a.b(composerD, 6).getSmall().b(n0.c.a(50));
                    }
                    if ((i7 & 64) != 0) {
                        i13 = i8 & (-3670017);
                        jL = s2.f9692a.a(composerD, 6).l();
                    } else {
                        i13 = i8;
                        jL = j6;
                    }
                    if ((i7 & 128) != 0) {
                        jD = f0.d(jL, composerD, (i13 >> 18) & 14);
                        i13 &= -29360129;
                    } else {
                        jD = j7;
                    }
                    if ((i7 & 256) != 0) {
                        composer3 = composerD;
                        i13 &= -234881025;
                        h2VarA = g2.f9202a.a(0.0f, 0.0f, 0.0f, 0.0f, composerD, 24576, 15);
                    } else {
                        composer3 = composerD;
                        h2VarA = h2Var2;
                    }
                    j10 = jD;
                    j11 = jL;
                    i8 = i13;
                }
                x1 x1Var6 = x1VarB;
                composer3.J();
                if (d.P()) {
                    d.Y(-1506973027, i8, -1, "androidx.compose.material.ExtendedFloatingActionButton (FloatingActionButton.kt:159)");
                }
                float f9 = f9392b;
                int i112 = i8 >> 6;
                f(function1, g3.v(modifier2, f9, f9, 0.0f, 0.0f, 12, null), mVar2, x1Var6, j11, j10, h2VarA, s1.v.e(-555697957, true, new a(function4, function2), composer3, 54), composer3, 12582912 | ((i8 >> 3) & 14) | (i112 & 896) | (i112 & 7168) | (57344 & i112) | (458752 & i112) | (i112 & 3670016), 0);
                if (d.P()) {
                    d.X();
                }
                modifier3 = modifier2;
                composer2 = composer3;
                function5 = function4;
                mVar3 = mVar2;
                x1Var2 = x1Var6;
                j8 = j11;
                j9 = j10;
                h2Var2 = h2VarA;
            } else {
                composerD.r();
                modifier3 = modifier2;
                composer2 = composerD;
                function5 = function4;
                mVar3 = mVar2;
                x1Var2 = x1VarB;
                j8 = j6;
                j9 = j7;
            }
            d3VarF = composer2.F();
            if (d3VarF != null) {
                d3VarF.a(new Function2() { // from class: b1.l2
                    public final Object invoke(Object obj, Object obj2) {
                        return C0330m2.e(function2, function0, modifier3, function5, mVar3, x1Var2, j8, j9, h2Var2, i6, i7, (Composer) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i8 |= 384;
        modifier2 = modifier;
        i9 = i7 & 8;
        if (i9 != 0) {
            if ((i6 & 3072) == 0) {
                function4 = function3;
                if (composerD.R(function4)) {
                    i10 = 2048;
                } else {
                    i10 = 1024;
                }
                i8 |= i10;
            }
            i11 = i7 & 16;
            if (i11 != 0) {
                if ((i6 & 24576) == 0) {
                    mVar2 = mVar;
                    if (composerD.changed(mVar2)) {
                        i12 = 16384;
                    } else {
                        i12 = 8192;
                    }
                    i8 |= i12;
                }
                if ((196608 & i6) == 0) {
                    if ((i7 & 32) == 0) {
                        x1VarB = x1Var;
                        if (composerD.changed(x1VarB)) {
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
                        h2Var2 = h2Var;
                        if (composerD.changed(h2Var2)) {
                        }
                        i8 |= i18;
                    } else {
                        h2Var2 = h2Var;
                    }
                    i8 |= i18;
                } else {
                    h2Var2 = h2Var;
                }
                if ((i8 & 38347923) != 38347922) {
                    z6 = true;
                } else {
                    z6 = false;
                }
                if (composerD.g(z6, i8 & 1)) {
                    composerD.S();
                    if ((i6 & 1) != 0) {
                        if (i16 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        }
                        if (i9 != 0) {
                            function4 = null;
                        }
                        if (i11 != 0) {
                            mVar2 = null;
                        }
                        if ((i7 & 32) != 0) {
                            i8 &= -458753;
                            x1VarB = s2.f9692a.b(composerD, 6).getSmall().b(n0.c.a(50));
                        }
                        if ((i7 & 64) != 0) {
                            i13 = i8 & (-3670017);
                            jL = s2.f9692a.a(composerD, 6).l();
                        } else {
                            i13 = i8;
                            jL = j6;
                        }
                        if ((i7 & 128) != 0) {
                            jD = f0.d(jL, composerD, (i13 >> 18) & 14);
                            i13 &= -29360129;
                        } else {
                            jD = j7;
                        }
                        if ((i7 & 256) != 0) {
                            composer3 = composerD;
                            i13 &= -234881025;
                            h2VarA = g2.f9202a.a(0.0f, 0.0f, 0.0f, 0.0f, composerD, 24576, 15);
                        } else {
                            composer3 = composerD;
                            h2VarA = h2Var2;
                        }
                        j10 = jD;
                        j11 = jL;
                        i8 = i13;
                    } else {
                        if (i16 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        }
                        if (i9 != 0) {
                            function4 = null;
                        }
                        if (i11 != 0) {
                            mVar2 = null;
                        }
                        if ((i7 & 32) != 0) {
                            i8 &= -458753;
                            x1VarB = s2.f9692a.b(composerD, 6).getSmall().b(n0.c.a(50));
                        }
                        if ((i7 & 64) != 0) {
                            i13 = i8 & (-3670017);
                            jL = s2.f9692a.a(composerD, 6).l();
                        } else {
                            i13 = i8;
                            jL = j6;
                        }
                        if ((i7 & 128) != 0) {
                            jD = f0.d(jL, composerD, (i13 >> 18) & 14);
                            i13 &= -29360129;
                        } else {
                            jD = j7;
                        }
                        if ((i7 & 256) != 0) {
                            composer3 = composerD;
                            i13 &= -234881025;
                            h2VarA = g2.f9202a.a(0.0f, 0.0f, 0.0f, 0.0f, composerD, 24576, 15);
                        } else {
                            composer3 = composerD;
                            h2VarA = h2Var2;
                        }
                        j10 = jD;
                        j11 = jL;
                        i8 = i13;
                    }
                    x1 x1Var7 = x1VarB;
                    composer3.J();
                    if (d.P()) {
                        d.Y(-1506973027, i8, -1, "androidx.compose.material.ExtendedFloatingActionButton (FloatingActionButton.kt:159)");
                    }
                    float f10 = f9392b;
                    int i113 = i8 >> 6;
                    f(function1, g3.v(modifier2, f10, f10, 0.0f, 0.0f, 12, null), mVar2, x1Var7, j11, j10, h2VarA, s1.v.e(-555697957, true, new a(function4, function2), composer3, 54), composer3, 12582912 | ((i8 >> 3) & 14) | (i113 & 896) | (i113 & 7168) | (57344 & i113) | (458752 & i113) | (i113 & 3670016), 0);
                    if (d.P()) {
                        d.X();
                    }
                    modifier3 = modifier2;
                    composer2 = composer3;
                    function5 = function4;
                    mVar3 = mVar2;
                    x1Var2 = x1Var7;
                    j8 = j11;
                    j9 = j10;
                    h2Var2 = h2VarA;
                } else {
                    composerD.r();
                    modifier3 = modifier2;
                    composer2 = composerD;
                    function5 = function4;
                    mVar3 = mVar2;
                    x1Var2 = x1VarB;
                    j8 = j6;
                    j9 = j7;
                }
                d3VarF = composer2.F();
                if (d3VarF != null) {
                    d3VarF.a(new Function2() { // from class: b1.l2
                        public final Object invoke(Object obj, Object obj2) {
                            return C0330m2.e(function2, function0, modifier3, function5, mVar3, x1Var2, j8, j9, h2Var2, i6, i7, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i8 |= 24576;
            mVar2 = mVar;
            if ((196608 & i6) == 0) {
                if ((i7 & 32) == 0) {
                    x1VarB = x1Var;
                    if (composerD.changed(x1VarB)) {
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
                    h2Var2 = h2Var;
                    if (composerD.changed(h2Var2)) {
                    }
                    i8 |= i18;
                } else {
                    h2Var2 = h2Var;
                }
                i8 |= i18;
            } else {
                h2Var2 = h2Var;
            }
            if ((i8 & 38347923) != 38347922) {
                z6 = true;
            } else {
                z6 = false;
            }
            if (composerD.g(z6, i8 & 1)) {
                composerD.S();
                if ((i6 & 1) != 0) {
                    if (i16 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    }
                    if (i9 != 0) {
                        function4 = null;
                    }
                    if (i11 != 0) {
                        mVar2 = null;
                    }
                    if ((i7 & 32) != 0) {
                        i8 &= -458753;
                        x1VarB = s2.f9692a.b(composerD, 6).getSmall().b(n0.c.a(50));
                    }
                    if ((i7 & 64) != 0) {
                        i13 = i8 & (-3670017);
                        jL = s2.f9692a.a(composerD, 6).l();
                    } else {
                        i13 = i8;
                        jL = j6;
                    }
                    if ((i7 & 128) != 0) {
                        jD = f0.d(jL, composerD, (i13 >> 18) & 14);
                        i13 &= -29360129;
                    } else {
                        jD = j7;
                    }
                    if ((i7 & 256) != 0) {
                        composer3 = composerD;
                        i13 &= -234881025;
                        h2VarA = g2.f9202a.a(0.0f, 0.0f, 0.0f, 0.0f, composerD, 24576, 15);
                    } else {
                        composer3 = composerD;
                        h2VarA = h2Var2;
                    }
                    j10 = jD;
                    j11 = jL;
                    i8 = i13;
                } else {
                    if (i16 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    }
                    if (i9 != 0) {
                        function4 = null;
                    }
                    if (i11 != 0) {
                        mVar2 = null;
                    }
                    if ((i7 & 32) != 0) {
                        i8 &= -458753;
                        x1VarB = s2.f9692a.b(composerD, 6).getSmall().b(n0.c.a(50));
                    }
                    if ((i7 & 64) != 0) {
                        i13 = i8 & (-3670017);
                        jL = s2.f9692a.a(composerD, 6).l();
                    } else {
                        i13 = i8;
                        jL = j6;
                    }
                    if ((i7 & 128) != 0) {
                        jD = f0.d(jL, composerD, (i13 >> 18) & 14);
                        i13 &= -29360129;
                    } else {
                        jD = j7;
                    }
                    if ((i7 & 256) != 0) {
                        composer3 = composerD;
                        i13 &= -234881025;
                        h2VarA = g2.f9202a.a(0.0f, 0.0f, 0.0f, 0.0f, composerD, 24576, 15);
                    } else {
                        composer3 = composerD;
                        h2VarA = h2Var2;
                    }
                    j10 = jD;
                    j11 = jL;
                    i8 = i13;
                }
                x1 x1Var8 = x1VarB;
                composer3.J();
                if (d.P()) {
                    d.Y(-1506973027, i8, -1, "androidx.compose.material.ExtendedFloatingActionButton (FloatingActionButton.kt:159)");
                }
                float f11 = f9392b;
                int i114 = i8 >> 6;
                f(function1, g3.v(modifier2, f11, f11, 0.0f, 0.0f, 12, null), mVar2, x1Var8, j11, j10, h2VarA, s1.v.e(-555697957, true, new a(function4, function2), composer3, 54), composer3, 12582912 | ((i8 >> 3) & 14) | (i114 & 896) | (i114 & 7168) | (57344 & i114) | (458752 & i114) | (i114 & 3670016), 0);
                if (d.P()) {
                    d.X();
                }
                modifier3 = modifier2;
                composer2 = composer3;
                function5 = function4;
                mVar3 = mVar2;
                x1Var2 = x1Var8;
                j8 = j11;
                j9 = j10;
                h2Var2 = h2VarA;
            } else {
                composerD.r();
                modifier3 = modifier2;
                composer2 = composerD;
                function5 = function4;
                mVar3 = mVar2;
                x1Var2 = x1VarB;
                j8 = j6;
                j9 = j7;
            }
            d3VarF = composer2.F();
            if (d3VarF != null) {
                d3VarF.a(new Function2() { // from class: b1.l2
                    public final Object invoke(Object obj, Object obj2) {
                        return C0330m2.e(function2, function0, modifier3, function5, mVar3, x1Var2, j8, j9, h2Var2, i6, i7, (Composer) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i8 |= 3072;
        function4 = function3;
        i11 = i7 & 16;
        if (i11 != 0) {
            if ((i6 & 24576) == 0) {
                mVar2 = mVar;
                if (composerD.changed(mVar2)) {
                    i12 = 16384;
                } else {
                    i12 = 8192;
                }
                i8 |= i12;
            }
            if ((196608 & i6) == 0) {
                if ((i7 & 32) == 0) {
                    x1VarB = x1Var;
                    if (composerD.changed(x1VarB)) {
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
                    h2Var2 = h2Var;
                    if (composerD.changed(h2Var2)) {
                    }
                    i8 |= i18;
                } else {
                    h2Var2 = h2Var;
                }
                i8 |= i18;
            } else {
                h2Var2 = h2Var;
            }
            if ((i8 & 38347923) != 38347922) {
                z6 = true;
            } else {
                z6 = false;
            }
            if (composerD.g(z6, i8 & 1)) {
                composerD.S();
                if ((i6 & 1) != 0) {
                    if (i16 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    }
                    if (i9 != 0) {
                        function4 = null;
                    }
                    if (i11 != 0) {
                        mVar2 = null;
                    }
                    if ((i7 & 32) != 0) {
                        i8 &= -458753;
                        x1VarB = s2.f9692a.b(composerD, 6).getSmall().b(n0.c.a(50));
                    }
                    if ((i7 & 64) != 0) {
                        i13 = i8 & (-3670017);
                        jL = s2.f9692a.a(composerD, 6).l();
                    } else {
                        i13 = i8;
                        jL = j6;
                    }
                    if ((i7 & 128) != 0) {
                        jD = f0.d(jL, composerD, (i13 >> 18) & 14);
                        i13 &= -29360129;
                    } else {
                        jD = j7;
                    }
                    if ((i7 & 256) != 0) {
                        composer3 = composerD;
                        i13 &= -234881025;
                        h2VarA = g2.f9202a.a(0.0f, 0.0f, 0.0f, 0.0f, composerD, 24576, 15);
                    } else {
                        composer3 = composerD;
                        h2VarA = h2Var2;
                    }
                    j10 = jD;
                    j11 = jL;
                    i8 = i13;
                } else {
                    if (i16 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    }
                    if (i9 != 0) {
                        function4 = null;
                    }
                    if (i11 != 0) {
                        mVar2 = null;
                    }
                    if ((i7 & 32) != 0) {
                        i8 &= -458753;
                        x1VarB = s2.f9692a.b(composerD, 6).getSmall().b(n0.c.a(50));
                    }
                    if ((i7 & 64) != 0) {
                        i13 = i8 & (-3670017);
                        jL = s2.f9692a.a(composerD, 6).l();
                    } else {
                        i13 = i8;
                        jL = j6;
                    }
                    if ((i7 & 128) != 0) {
                        jD = f0.d(jL, composerD, (i13 >> 18) & 14);
                        i13 &= -29360129;
                    } else {
                        jD = j7;
                    }
                    if ((i7 & 256) != 0) {
                        composer3 = composerD;
                        i13 &= -234881025;
                        h2VarA = g2.f9202a.a(0.0f, 0.0f, 0.0f, 0.0f, composerD, 24576, 15);
                    } else {
                        composer3 = composerD;
                        h2VarA = h2Var2;
                    }
                    j10 = jD;
                    j11 = jL;
                    i8 = i13;
                }
                x1 x1Var9 = x1VarB;
                composer3.J();
                if (d.P()) {
                    d.Y(-1506973027, i8, -1, "androidx.compose.material.ExtendedFloatingActionButton (FloatingActionButton.kt:159)");
                }
                float f12 = f9392b;
                int i115 = i8 >> 6;
                f(function1, g3.v(modifier2, f12, f12, 0.0f, 0.0f, 12, null), mVar2, x1Var9, j11, j10, h2VarA, s1.v.e(-555697957, true, new a(function4, function2), composer3, 54), composer3, 12582912 | ((i8 >> 3) & 14) | (i115 & 896) | (i115 & 7168) | (57344 & i115) | (458752 & i115) | (i115 & 3670016), 0);
                if (d.P()) {
                    d.X();
                }
                modifier3 = modifier2;
                composer2 = composer3;
                function5 = function4;
                mVar3 = mVar2;
                x1Var2 = x1Var9;
                j8 = j11;
                j9 = j10;
                h2Var2 = h2VarA;
            } else {
                composerD.r();
                modifier3 = modifier2;
                composer2 = composerD;
                function5 = function4;
                mVar3 = mVar2;
                x1Var2 = x1VarB;
                j8 = j6;
                j9 = j7;
            }
            d3VarF = composer2.F();
            if (d3VarF != null) {
                d3VarF.a(new Function2() { // from class: b1.l2
                    public final Object invoke(Object obj, Object obj2) {
                        return C0330m2.e(function2, function0, modifier3, function5, mVar3, x1Var2, j8, j9, h2Var2, i6, i7, (Composer) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i8 |= 24576;
        mVar2 = mVar;
        if ((196608 & i6) == 0) {
            if ((i7 & 32) == 0) {
                x1VarB = x1Var;
                if (composerD.changed(x1VarB)) {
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
                h2Var2 = h2Var;
                if (composerD.changed(h2Var2)) {
                }
                i8 |= i18;
            } else {
                h2Var2 = h2Var;
            }
            i8 |= i18;
        } else {
            h2Var2 = h2Var;
        }
        if ((i8 & 38347923) != 38347922) {
            z6 = true;
        } else {
            z6 = false;
        }
        if (composerD.g(z6, i8 & 1)) {
            composerD.S();
            if ((i6 & 1) != 0) {
                if (i16 != 0) {
                    modifier2 = Modifier.INSTANCE;
                }
                if (i9 != 0) {
                    function4 = null;
                }
                if (i11 != 0) {
                    mVar2 = null;
                }
                if ((i7 & 32) != 0) {
                    i8 &= -458753;
                    x1VarB = s2.f9692a.b(composerD, 6).getSmall().b(n0.c.a(50));
                }
                if ((i7 & 64) != 0) {
                    i13 = i8 & (-3670017);
                    jL = s2.f9692a.a(composerD, 6).l();
                } else {
                    i13 = i8;
                    jL = j6;
                }
                if ((i7 & 128) != 0) {
                    jD = f0.d(jL, composerD, (i13 >> 18) & 14);
                    i13 &= -29360129;
                } else {
                    jD = j7;
                }
                if ((i7 & 256) != 0) {
                    composer3 = composerD;
                    i13 &= -234881025;
                    h2VarA = g2.f9202a.a(0.0f, 0.0f, 0.0f, 0.0f, composerD, 24576, 15);
                } else {
                    composer3 = composerD;
                    h2VarA = h2Var2;
                }
                j10 = jD;
                j11 = jL;
                i8 = i13;
            } else {
                if (i16 != 0) {
                    modifier2 = Modifier.INSTANCE;
                }
                if (i9 != 0) {
                    function4 = null;
                }
                if (i11 != 0) {
                    mVar2 = null;
                }
                if ((i7 & 32) != 0) {
                    i8 &= -458753;
                    x1VarB = s2.f9692a.b(composerD, 6).getSmall().b(n0.c.a(50));
                }
                if ((i7 & 64) != 0) {
                    i13 = i8 & (-3670017);
                    jL = s2.f9692a.a(composerD, 6).l();
                } else {
                    i13 = i8;
                    jL = j6;
                }
                if ((i7 & 128) != 0) {
                    jD = f0.d(jL, composerD, (i13 >> 18) & 14);
                    i13 &= -29360129;
                } else {
                    jD = j7;
                }
                if ((i7 & 256) != 0) {
                    composer3 = composerD;
                    i13 &= -234881025;
                    h2VarA = g2.f9202a.a(0.0f, 0.0f, 0.0f, 0.0f, composerD, 24576, 15);
                } else {
                    composer3 = composerD;
                    h2VarA = h2Var2;
                }
                j10 = jD;
                j11 = jL;
                i8 = i13;
            }
            x1 x1Var10 = x1VarB;
            composer3.J();
            if (d.P()) {
                d.Y(-1506973027, i8, -1, "androidx.compose.material.ExtendedFloatingActionButton (FloatingActionButton.kt:159)");
            }
            float f13 = f9392b;
            int i116 = i8 >> 6;
            f(function1, g3.v(modifier2, f13, f13, 0.0f, 0.0f, 12, null), mVar2, x1Var10, j11, j10, h2VarA, s1.v.e(-555697957, true, new a(function4, function2), composer3, 54), composer3, 12582912 | ((i8 >> 3) & 14) | (i116 & 896) | (i116 & 7168) | (57344 & i116) | (458752 & i116) | (i116 & 3670016), 0);
            if (d.P()) {
                d.X();
            }
            modifier3 = modifier2;
            composer2 = composer3;
            function5 = function4;
            mVar3 = mVar2;
            x1Var2 = x1Var10;
            j8 = j11;
            j9 = j10;
            h2Var2 = h2VarA;
        } else {
            composerD.r();
            modifier3 = modifier2;
            composer2 = composerD;
            function5 = function4;
            mVar3 = mVar2;
            x1Var2 = x1VarB;
            j8 = j6;
            j9 = j7;
        }
        d3VarF = composer2.F();
        if (d3VarF != null) {
            d3VarF.a(new Function2() { // from class: b1.l2
                public final Object invoke(Object obj, Object obj2) {
                    return C0330m2.e(function2, function0, modifier3, function5, mVar3, x1Var2, j8, j9, h2Var2, i6, i7, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit e(Function2 function2, Function0 function0, Modifier modifier, Function2 function3, m mVar, x1 x1Var, long j6, long j7, h2 h2Var, int i6, int i7, Composer composer, int i8) {
        d(function2, function0, modifier, function3, mVar, x1Var, j6, j7, h2Var, composer, k2.a(i6 | 1), i7);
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
    public static final void f(final Function0<Unit> function0, Modifier modifier, m mVar, x1 x1Var, long j6, long j7, h2 h2Var, final Function2<? super Composer, ? super Integer, Unit> function2, Composer composer, final int i6, final int i7) {
        Function0<Unit> function1;
        int i8;
        int i9;
        m mVar2;
        int i10;
        x1 x1Var2;
        long j8;
        long jD;
        int i11;
        boolean z6;
        Composer composer2;
        final m mVar3;
        final x1 x1Var3;
        final long j9;
        final long j10;
        final h2 h2Var2;
        final Modifier modifier2;
        d3 d3VarF;
        Modifier modifier3;
        x1 x1VarB;
        long jL;
        Composer composer3;
        h2 h2VarA;
        x1 x1Var4;
        long j11;
        boolean z7;
        int i12;
        m mVar4;
        Object objO;
        Object objO2;
        int i13;
        Composer composerD = composer.D(-482679837);
        if ((i7 & 1) != 0) {
            i8 = i6 | 6;
            function1 = function0;
        } else {
            function1 = function0;
            if ((i6 & 6) == 0) {
                i8 = (composerD.R(function1) ? 4 : 2) | i6;
            } else {
                i8 = i6;
            }
        }
        int i14 = i7 & 2;
        if (i14 == 0) {
            if ((i6 & 48) == 0) {
                i8 |= composerD.changed(modifier) ? 32 : 16;
            }
            i9 = i7 & 4;
            if (i9 != 0) {
                if ((i6 & 384) == 0) {
                    mVar2 = mVar;
                    if (composerD.changed(mVar2)) {
                        i10 = 256;
                    } else {
                        i10 = 128;
                    }
                    i8 |= i10;
                }
                if ((i6 & 3072) == 0) {
                    if ((i7 & 8) == 0) {
                        x1Var2 = x1Var;
                        int i15 = composerD.changed(x1Var2) ? 2048 : 1024;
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
                        int i16 = composerD.A(j8) ? 16384 : 8192;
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
                        int i17 = composerD.A(jD) ? 131072 : 65536;
                        i8 |= i17;
                    } else {
                        jD = j7;
                    }
                    i8 |= i17;
                } else {
                    jD = j7;
                }
                if ((i6 & 1572864) != 0) {
                    if ((i7 & 64) == 0 || !composerD.changed(h2Var)) {
                        i13 = 524288;
                    } else {
                        i13 = 1048576;
                    }
                    i8 |= i13;
                }
                if ((i7 & 128) != 0) {
                    i8 |= 12582912;
                } else if ((i6 & 12582912) == 0) {
                    if (composerD.R(function2)) {
                        i11 = 8388608;
                    } else {
                        i11 = 4194304;
                    }
                    i8 |= i11;
                }
                if ((4793491 & i8) != 4793490) {
                    z6 = true;
                } else {
                    z6 = false;
                }
                if (composerD.g(z6, i8 & 1)) {
                    composerD.S();
                    if ((i6 & 1) != 0 || composerD.s()) {
                        if (i14 != 0) {
                            modifier3 = Modifier.INSTANCE;
                        } else {
                            modifier3 = modifier;
                        }
                        if (i9 != 0) {
                            mVar2 = null;
                        }
                        if ((i7 & 8) != 0) {
                            x1VarB = s2.f9692a.b(composerD, 6).getSmall().b(n0.c.a(50));
                            i8 &= -7169;
                        } else {
                            x1VarB = x1Var2;
                        }
                        if ((i7 & 16) != 0) {
                            jL = s2.f9692a.a(composerD, 6).l();
                            i8 &= -57345;
                        } else {
                            jL = j8;
                        }
                        if ((i7 & 32) != 0) {
                            jD = f0.d(jL, composerD, (i8 >> 12) & 14);
                            i8 &= -458753;
                        }
                        if ((i7 & 64) != 0) {
                            h2VarA = g2.f9202a.a(0.0f, 0.0f, 0.0f, 0.0f, composerD, 24576, 15);
                            composer3 = composerD;
                            i8 &= -3670017;
                        } else {
                            composer3 = composerD;
                            h2VarA = h2Var;
                        }
                        x1Var4 = x1VarB;
                        j11 = jL;
                        z7 = false;
                        i12 = -482679837;
                    } else {
                        composerD.r();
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
                        modifier3 = modifier;
                        composer3 = composerD;
                        x1Var4 = x1Var2;
                        j11 = j8;
                        z7 = false;
                        i12 = -482679837;
                        h2VarA = h2Var;
                    }
                    composer3.J();
                    if (d.P()) {
                        d.Y(i12, i8, -1, "androidx.compose.material.FloatingActionButton (FloatingActionButton.kt:90)");
                    }
                    if (mVar2 == null) {
                        composer3.v(36083320);
                        objO2 = composer3.O();
                        if (objO2 == Composer.INSTANCE.a()) {
                            objO2 = l.a();
                            composer3.I(objO2);
                        }
                        mVar4 = (m) objO2;
                        composer3.t();
                    } else {
                        composer3.v(1163327);
                        composer3.t();
                        mVar4 = mVar2;
                    }
                    objO = composer3.O();
                    if (objO == Composer.INSTANCE.a()) {
                        objO = new Function1() { // from class: b1.j2
                            public final Object invoke(Object obj) {
                                return C0330m2.g((f0) obj);
                            }
                        };
                        composer3.I(objO);
                    }
                    modifier = modifier3;
                    long j12 = jD;
                    z4.d(function1, u.f(modifier3, z7, (Function1) objO, 1, null), false, x1Var4, j11, j12, null, h2VarA.a(mVar4, composer3, (i8 >> 15) & LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA).getValue().getValue(), mVar4, s1.v.e(-1823447062, true, new b(jD, function2), composer3, 54), composer3, (i8 & 14) | 805306368 | (i8 & 7168) | (57344 & i8) | (i8 & 458752), 68);
                    if (d.P()) {
                        d.X();
                    }
                    h2Var2 = h2VarA;
                    composer2 = composer3;
                    mVar3 = mVar2;
                    x1Var3 = x1Var4;
                    j9 = j11;
                    j10 = j12;
                } else {
                    composerD.r();
                    composer2 = composerD;
                    mVar3 = mVar2;
                    x1Var3 = x1Var2;
                    j9 = j8;
                    j10 = jD;
                    h2Var2 = h2Var;
                }
                modifier2 = modifier;
                d3VarF = composer2.F();
                if (d3VarF != null) {
                    d3VarF.a(new Function2() { // from class: b1.k2
                        public final Object invoke(Object obj, Object obj2) {
                            return C0330m2.h(function0, modifier2, mVar3, x1Var3, j9, j10, h2Var2, function2, i6, i7, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i8 |= 384;
            mVar2 = mVar;
            if ((i6 & 3072) == 0) {
                if ((i7 & 8) == 0) {
                    x1Var2 = x1Var;
                    if (composerD.changed(x1Var2)) {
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
                    if (composerD.A(j8)) {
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
                    if (composerD.A(jD)) {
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
                if (composerD.R(function2)) {
                    i11 = 8388608;
                } else {
                    i11 = 4194304;
                }
                i8 |= i11;
            }
            if ((4793491 & i8) != 4793490) {
                z6 = true;
            } else {
                z6 = false;
            }
            if (composerD.g(z6, i8 & 1)) {
                composerD.S();
                if ((i6 & 1) != 0) {
                    if (i14 != 0) {
                        modifier3 = Modifier.INSTANCE;
                    } else {
                        modifier3 = modifier;
                    }
                    if (i9 != 0) {
                        mVar2 = null;
                    }
                    if ((i7 & 8) != 0) {
                        x1VarB = s2.f9692a.b(composerD, 6).getSmall().b(n0.c.a(50));
                        i8 &= -7169;
                    } else {
                        x1VarB = x1Var2;
                    }
                    if ((i7 & 16) != 0) {
                        jL = s2.f9692a.a(composerD, 6).l();
                        i8 &= -57345;
                    } else {
                        jL = j8;
                    }
                    if ((i7 & 32) != 0) {
                        jD = f0.d(jL, composerD, (i8 >> 12) & 14);
                        i8 &= -458753;
                    }
                    if ((i7 & 64) != 0) {
                        h2VarA = g2.f9202a.a(0.0f, 0.0f, 0.0f, 0.0f, composerD, 24576, 15);
                        composer3 = composerD;
                        i8 &= -3670017;
                    } else {
                        composer3 = composerD;
                        h2VarA = h2Var;
                    }
                    x1Var4 = x1VarB;
                    j11 = jL;
                    z7 = false;
                    i12 = -482679837;
                } else {
                    if (i14 != 0) {
                        modifier3 = Modifier.INSTANCE;
                    } else {
                        modifier3 = modifier;
                    }
                    if (i9 != 0) {
                        mVar2 = null;
                    }
                    if ((i7 & 8) != 0) {
                        x1VarB = s2.f9692a.b(composerD, 6).getSmall().b(n0.c.a(50));
                        i8 &= -7169;
                    } else {
                        x1VarB = x1Var2;
                    }
                    if ((i7 & 16) != 0) {
                        jL = s2.f9692a.a(composerD, 6).l();
                        i8 &= -57345;
                    } else {
                        jL = j8;
                    }
                    if ((i7 & 32) != 0) {
                        jD = f0.d(jL, composerD, (i8 >> 12) & 14);
                        i8 &= -458753;
                    }
                    if ((i7 & 64) != 0) {
                        h2VarA = g2.f9202a.a(0.0f, 0.0f, 0.0f, 0.0f, composerD, 24576, 15);
                        composer3 = composerD;
                        i8 &= -3670017;
                    } else {
                        composer3 = composerD;
                        h2VarA = h2Var;
                    }
                    x1Var4 = x1VarB;
                    j11 = jL;
                    z7 = false;
                    i12 = -482679837;
                }
                composer3.J();
                if (d.P()) {
                    d.Y(i12, i8, -1, "androidx.compose.material.FloatingActionButton (FloatingActionButton.kt:90)");
                }
                if (mVar2 == null) {
                    composer3.v(36083320);
                    objO2 = composer3.O();
                    if (objO2 == Composer.INSTANCE.a()) {
                        objO2 = l.a();
                        composer3.I(objO2);
                    }
                    mVar4 = (m) objO2;
                    composer3.t();
                } else {
                    composer3.v(1163327);
                    composer3.t();
                    mVar4 = mVar2;
                }
                objO = composer3.O();
                if (objO == Composer.INSTANCE.a()) {
                    objO = new Function1() { // from class: b1.j2
                        public final Object invoke(Object obj) {
                            return C0330m2.g((f0) obj);
                        }
                    };
                    composer3.I(objO);
                }
                modifier = modifier3;
                long j13 = jD;
                z4.d(function1, u.f(modifier3, z7, (Function1) objO, 1, null), false, x1Var4, j11, j13, null, h2VarA.a(mVar4, composer3, (i8 >> 15) & LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA).getValue().getValue(), mVar4, s1.v.e(-1823447062, true, new b(jD, function2), composer3, 54), composer3, (i8 & 14) | 805306368 | (i8 & 7168) | (57344 & i8) | (i8 & 458752), 68);
                if (d.P()) {
                    d.X();
                }
                h2Var2 = h2VarA;
                composer2 = composer3;
                mVar3 = mVar2;
                x1Var3 = x1Var4;
                j9 = j11;
                j10 = j13;
            } else {
                composerD.r();
                composer2 = composerD;
                mVar3 = mVar2;
                x1Var3 = x1Var2;
                j9 = j8;
                j10 = jD;
                h2Var2 = h2Var;
            }
            modifier2 = modifier;
            d3VarF = composer2.F();
            if (d3VarF != null) {
                d3VarF.a(new Function2() { // from class: b1.k2
                    public final Object invoke(Object obj, Object obj2) {
                        return C0330m2.h(function0, modifier2, mVar3, x1Var3, j9, j10, h2Var2, function2, i6, i7, (Composer) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i8 |= 48;
        i9 = i7 & 4;
        if (i9 != 0) {
            if ((i6 & 384) == 0) {
                mVar2 = mVar;
                if (composerD.changed(mVar2)) {
                    i10 = 256;
                } else {
                    i10 = 128;
                }
                i8 |= i10;
            }
            if ((i6 & 3072) == 0) {
                if ((i7 & 8) == 0) {
                    x1Var2 = x1Var;
                    if (composerD.changed(x1Var2)) {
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
                    if (composerD.A(j8)) {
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
                    if (composerD.A(jD)) {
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
                if (composerD.R(function2)) {
                    i11 = 8388608;
                } else {
                    i11 = 4194304;
                }
                i8 |= i11;
            }
            if ((4793491 & i8) != 4793490) {
                z6 = true;
            } else {
                z6 = false;
            }
            if (composerD.g(z6, i8 & 1)) {
                composerD.S();
                if ((i6 & 1) != 0) {
                    if (i14 != 0) {
                        modifier3 = Modifier.INSTANCE;
                    } else {
                        modifier3 = modifier;
                    }
                    if (i9 != 0) {
                        mVar2 = null;
                    }
                    if ((i7 & 8) != 0) {
                        x1VarB = s2.f9692a.b(composerD, 6).getSmall().b(n0.c.a(50));
                        i8 &= -7169;
                    } else {
                        x1VarB = x1Var2;
                    }
                    if ((i7 & 16) != 0) {
                        jL = s2.f9692a.a(composerD, 6).l();
                        i8 &= -57345;
                    } else {
                        jL = j8;
                    }
                    if ((i7 & 32) != 0) {
                        jD = f0.d(jL, composerD, (i8 >> 12) & 14);
                        i8 &= -458753;
                    }
                    if ((i7 & 64) != 0) {
                        h2VarA = g2.f9202a.a(0.0f, 0.0f, 0.0f, 0.0f, composerD, 24576, 15);
                        composer3 = composerD;
                        i8 &= -3670017;
                    } else {
                        composer3 = composerD;
                        h2VarA = h2Var;
                    }
                    x1Var4 = x1VarB;
                    j11 = jL;
                    z7 = false;
                    i12 = -482679837;
                } else {
                    if (i14 != 0) {
                        modifier3 = Modifier.INSTANCE;
                    } else {
                        modifier3 = modifier;
                    }
                    if (i9 != 0) {
                        mVar2 = null;
                    }
                    if ((i7 & 8) != 0) {
                        x1VarB = s2.f9692a.b(composerD, 6).getSmall().b(n0.c.a(50));
                        i8 &= -7169;
                    } else {
                        x1VarB = x1Var2;
                    }
                    if ((i7 & 16) != 0) {
                        jL = s2.f9692a.a(composerD, 6).l();
                        i8 &= -57345;
                    } else {
                        jL = j8;
                    }
                    if ((i7 & 32) != 0) {
                        jD = f0.d(jL, composerD, (i8 >> 12) & 14);
                        i8 &= -458753;
                    }
                    if ((i7 & 64) != 0) {
                        h2VarA = g2.f9202a.a(0.0f, 0.0f, 0.0f, 0.0f, composerD, 24576, 15);
                        composer3 = composerD;
                        i8 &= -3670017;
                    } else {
                        composer3 = composerD;
                        h2VarA = h2Var;
                    }
                    x1Var4 = x1VarB;
                    j11 = jL;
                    z7 = false;
                    i12 = -482679837;
                }
                composer3.J();
                if (d.P()) {
                    d.Y(i12, i8, -1, "androidx.compose.material.FloatingActionButton (FloatingActionButton.kt:90)");
                }
                if (mVar2 == null) {
                    composer3.v(36083320);
                    objO2 = composer3.O();
                    if (objO2 == Composer.INSTANCE.a()) {
                        objO2 = l.a();
                        composer3.I(objO2);
                    }
                    mVar4 = (m) objO2;
                    composer3.t();
                } else {
                    composer3.v(1163327);
                    composer3.t();
                    mVar4 = mVar2;
                }
                objO = composer3.O();
                if (objO == Composer.INSTANCE.a()) {
                    objO = new Function1() { // from class: b1.j2
                        public final Object invoke(Object obj) {
                            return C0330m2.g((f0) obj);
                        }
                    };
                    composer3.I(objO);
                }
                modifier = modifier3;
                long j14 = jD;
                z4.d(function1, u.f(modifier3, z7, (Function1) objO, 1, null), false, x1Var4, j11, j14, null, h2VarA.a(mVar4, composer3, (i8 >> 15) & LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA).getValue().getValue(), mVar4, s1.v.e(-1823447062, true, new b(jD, function2), composer3, 54), composer3, (i8 & 14) | 805306368 | (i8 & 7168) | (57344 & i8) | (i8 & 458752), 68);
                if (d.P()) {
                    d.X();
                }
                h2Var2 = h2VarA;
                composer2 = composer3;
                mVar3 = mVar2;
                x1Var3 = x1Var4;
                j9 = j11;
                j10 = j14;
            } else {
                composerD.r();
                composer2 = composerD;
                mVar3 = mVar2;
                x1Var3 = x1Var2;
                j9 = j8;
                j10 = jD;
                h2Var2 = h2Var;
            }
            modifier2 = modifier;
            d3VarF = composer2.F();
            if (d3VarF != null) {
                d3VarF.a(new Function2() { // from class: b1.k2
                    public final Object invoke(Object obj, Object obj2) {
                        return C0330m2.h(function0, modifier2, mVar3, x1Var3, j9, j10, h2Var2, function2, i6, i7, (Composer) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i8 |= 384;
        mVar2 = mVar;
        if ((i6 & 3072) == 0) {
            if ((i7 & 8) == 0) {
                x1Var2 = x1Var;
                if (composerD.changed(x1Var2)) {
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
                if (composerD.A(j8)) {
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
                if (composerD.A(jD)) {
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
            if (composerD.R(function2)) {
                i11 = 8388608;
            } else {
                i11 = 4194304;
            }
            i8 |= i11;
        }
        if ((4793491 & i8) != 4793490) {
            z6 = true;
        } else {
            z6 = false;
        }
        if (composerD.g(z6, i8 & 1)) {
            composerD.S();
            if ((i6 & 1) != 0) {
                if (i14 != 0) {
                    modifier3 = Modifier.INSTANCE;
                } else {
                    modifier3 = modifier;
                }
                if (i9 != 0) {
                    mVar2 = null;
                }
                if ((i7 & 8) != 0) {
                    x1VarB = s2.f9692a.b(composerD, 6).getSmall().b(n0.c.a(50));
                    i8 &= -7169;
                } else {
                    x1VarB = x1Var2;
                }
                if ((i7 & 16) != 0) {
                    jL = s2.f9692a.a(composerD, 6).l();
                    i8 &= -57345;
                } else {
                    jL = j8;
                }
                if ((i7 & 32) != 0) {
                    jD = f0.d(jL, composerD, (i8 >> 12) & 14);
                    i8 &= -458753;
                }
                if ((i7 & 64) != 0) {
                    h2VarA = g2.f9202a.a(0.0f, 0.0f, 0.0f, 0.0f, composerD, 24576, 15);
                    composer3 = composerD;
                    i8 &= -3670017;
                } else {
                    composer3 = composerD;
                    h2VarA = h2Var;
                }
                x1Var4 = x1VarB;
                j11 = jL;
                z7 = false;
                i12 = -482679837;
            } else {
                if (i14 != 0) {
                    modifier3 = Modifier.INSTANCE;
                } else {
                    modifier3 = modifier;
                }
                if (i9 != 0) {
                    mVar2 = null;
                }
                if ((i7 & 8) != 0) {
                    x1VarB = s2.f9692a.b(composerD, 6).getSmall().b(n0.c.a(50));
                    i8 &= -7169;
                } else {
                    x1VarB = x1Var2;
                }
                if ((i7 & 16) != 0) {
                    jL = s2.f9692a.a(composerD, 6).l();
                    i8 &= -57345;
                } else {
                    jL = j8;
                }
                if ((i7 & 32) != 0) {
                    jD = f0.d(jL, composerD, (i8 >> 12) & 14);
                    i8 &= -458753;
                }
                if ((i7 & 64) != 0) {
                    h2VarA = g2.f9202a.a(0.0f, 0.0f, 0.0f, 0.0f, composerD, 24576, 15);
                    composer3 = composerD;
                    i8 &= -3670017;
                } else {
                    composer3 = composerD;
                    h2VarA = h2Var;
                }
                x1Var4 = x1VarB;
                j11 = jL;
                z7 = false;
                i12 = -482679837;
            }
            composer3.J();
            if (d.P()) {
                d.Y(i12, i8, -1, "androidx.compose.material.FloatingActionButton (FloatingActionButton.kt:90)");
            }
            if (mVar2 == null) {
                composer3.v(36083320);
                objO2 = composer3.O();
                if (objO2 == Composer.INSTANCE.a()) {
                    objO2 = l.a();
                    composer3.I(objO2);
                }
                mVar4 = (m) objO2;
                composer3.t();
            } else {
                composer3.v(1163327);
                composer3.t();
                mVar4 = mVar2;
            }
            objO = composer3.O();
            if (objO == Composer.INSTANCE.a()) {
                objO = new Function1() { // from class: b1.j2
                    public final Object invoke(Object obj) {
                        return C0330m2.g((f0) obj);
                    }
                };
                composer3.I(objO);
            }
            modifier = modifier3;
            long j15 = jD;
            z4.d(function1, u.f(modifier3, z7, (Function1) objO, 1, null), false, x1Var4, j11, j15, null, h2VarA.a(mVar4, composer3, (i8 >> 15) & LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA).getValue().getValue(), mVar4, s1.v.e(-1823447062, true, new b(jD, function2), composer3, 54), composer3, (i8 & 14) | 805306368 | (i8 & 7168) | (57344 & i8) | (i8 & 458752), 68);
            if (d.P()) {
                d.X();
            }
            h2Var2 = h2VarA;
            composer2 = composer3;
            mVar3 = mVar2;
            x1Var3 = x1Var4;
            j9 = j11;
            j10 = j15;
        } else {
            composerD.r();
            composer2 = composerD;
            mVar3 = mVar2;
            x1Var3 = x1Var2;
            j9 = j8;
            j10 = jD;
            h2Var2 = h2Var;
        }
        modifier2 = modifier;
        d3VarF = composer2.F();
        if (d3VarF != null) {
            d3VarF.a(new Function2() { // from class: b1.k2
                public final Object invoke(Object obj, Object obj2) {
                    return C0330m2.h(function0, modifier2, mVar3, x1Var3, j9, j10, h2Var2, function2, i6, i7, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit g(f0 f0Var) {
        p004d3.d0.m0(f0Var, j.INSTANCE.a());
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit h(Function0 function0, Modifier modifier, m mVar, x1 x1Var, long j6, long j7, h2 h2Var, Function2 function2, int i6, int i7, Composer composer, int i8) {
        f(function0, modifier, mVar, x1Var, j6, j7, h2Var, function2, composer, k2.a(i6 | 1), i7);
        return Unit.INSTANCE;
    }
}
