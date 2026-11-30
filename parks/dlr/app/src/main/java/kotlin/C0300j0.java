package kotlin;

import androidx.compose.foundation.BorderStroke;
import androidx.compose.foundation.layout.c3;
import androidx.compose.foundation.layout.f3;
import androidx.compose.foundation.layout.g3;
import androidx.compose.foundation.layout.i3;
import androidx.compose.foundation.layout.j;
import androidx.compose.foundation.layout.p2;
import androidx.compose.foundation.layout.s2;
import androidx.compose.ui.c;
import androidx.compose.ui.e;
import androidx.compose.ui.graphics.i0;
import androidx.compose.ui.graphics.x1;
import f0.l;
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
import p008n1.h0;
import p008n1.m;
import p008n1.v4;
import p008n1.w;
import p008n1.w3;
import p008n1.x2;
import p008n1.z4;
import v1.v;
import x2.d0;
import z2.g;

/* JADX INFO: renamed from: c1.j0, reason: from Kotlin metadata and case insensitive filesystem */
/* JADX INFO: loaded from: dlr-dex\classes.dex */
@Metadata(d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a\u008c\u0001\u0010\u0017\u001a\u00020\u00012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u00002\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00052\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\t2\b\b\u0002\u0010\f\u001a\u00020\u000b2\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\r2\b\b\u0002\u0010\u0010\u001a\u00020\u000f2\b\b\u0002\u0010\u0012\u001a\u00020\u00112\u0017\u0010\u0016\u001a\u0013\u0012\u0004\u0012\u00020\u0014\u0012\u0004\u0012\u00020\u00010\u0013¢\u0006\u0002\b\u0015H\u0007¢\u0006\u0004\b\u0017\u0010\u0018\u001a\u008c\u0001\u0010\u0019\u001a\u00020\u00012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u00002\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00052\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\t2\b\b\u0002\u0010\f\u001a\u00020\u000b2\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\r2\b\b\u0002\u0010\u0010\u001a\u00020\u000f2\b\b\u0002\u0010\u0012\u001a\u00020\u00112\u0017\u0010\u0016\u001a\u0013\u0012\u0004\u0012\u00020\u0014\u0012\u0004\u0012\u00020\u00010\u0013¢\u0006\u0002\b\u0015H\u0007¢\u0006\u0004\b\u0019\u0010\u0018\u001a\u008c\u0001\u0010\u001a\u001a\u00020\u00012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u00002\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00052\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\t2\b\b\u0002\u0010\f\u001a\u00020\u000b2\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\r2\b\b\u0002\u0010\u0010\u001a\u00020\u000f2\b\b\u0002\u0010\u0012\u001a\u00020\u00112\u0017\u0010\u0016\u001a\u0013\u0012\u0004\u0012\u00020\u0014\u0012\u0004\u0012\u00020\u00010\u0013¢\u0006\u0002\b\u0015H\u0007¢\u0006\u0004\b\u001a\u0010\u0018¨\u0006\u001d²\u0006\f\u0010\u001c\u001a\u00020\u001b8\nX\u008a\u0084\u0002"}, d2 = {"Lkotlin/Function0;", "", "onClick", "Landroidx/compose/ui/e;", "modifier", "", "enabled", "Lf0/m;", "interactionSource", "Lc1/g0;", "elevation", "Landroidx/compose/ui/graphics/x1;", "shape", "Landroidx/compose/foundation/t;", "border", "Lc1/e0;", "colors", "Landroidx/compose/foundation/layout/s2;", "contentPadding", "Lkotlin/Function1;", "Landroidx/compose/foundation/layout/f3;", "Lkotlin/ExtensionFunctionType;", "content", "c", "(Lkotlin/jvm/functions/Function0;Landroidx/compose/ui/e;ZLf0/m;Lc1/g0;Landroidx/compose/ui/graphics/x1;Landroidx/compose/foundation/t;Lc1/e0;Landroidx/compose/foundation/layout/s2;Lkotlin/jvm/functions/Function3;Ln1/m;II)V", "g", "h", "Landroidx/compose/ui/graphics/i0;", "contentColor", "material"}, k = 2, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nButton.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Button.kt\nandroidx/compose/material/ButtonKt\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 3 Dp.kt\nandroidx/compose/ui/unit/DpKt\n+ 4 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n*L\n1#1,613:1\n1282#2,6:614\n1282#2,6:620\n113#3:626\n85#4:627\n*S KotlinDebug\n*F\n+ 1 Button.kt\nandroidx/compose/material/ButtonKt\n*L\n108#1:614,6\n112#1:620,6\n118#1:626\n109#1:627\n*E\n"})
public final class C0300j0 {

    /* JADX INFO: renamed from: c1.j0$a */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    static final class a implements Function2<m, Integer, Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ v4<i0> f9197a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ s2 f9198b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ Function3<f3, m, Integer, Unit> f9199c;

        /* JADX INFO: renamed from: c1.j0$a$a, reason: collision with other inner class name */
        @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
        static final class C0122a implements Function2<m, Integer, Unit> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ s2 f9200a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ Function3<f3, m, Integer, Unit> f9201b;

            /* JADX INFO: renamed from: c1.j0$a$a$a, reason: collision with other inner class name */
            @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
            @SourceDebugExtension({"SMAP\nButton.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Button.kt\nandroidx/compose/material/ButtonKt$Button$2$1$1\n+ 2 Row.kt\nandroidx/compose/foundation/layout/RowKt\n+ 3 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 4 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 5 Composer.kt\nandroidx/compose/runtime/Updater\n*L\n1#1,613:1\n99#2,6:614\n106#2:650\n79#3,6:620\n86#3,3:635\n89#3,2:644\n93#3:649\n347#4,9:626\n356#4,3:646\n4206#5,6:638\n*S KotlinDebug\n*F\n+ 1 Button.kt\nandroidx/compose/material/ButtonKt$Button$2$1$1\n*L\n123#1:614,6\n123#1:650\n123#1:620,6\n123#1:635,3\n123#1:644,2\n123#1:649\n123#1:626,9\n123#1:646,3\n123#1:638,6\n*E\n"})
            static final class C0123a implements Function2<m, Integer, Unit> {

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                final /* synthetic */ s2 f9202a;

                /* JADX INFO: renamed from: b, reason: collision with root package name */
                final /* synthetic */ Function3<f3, m, Integer, Unit> f9203b;

                /* JADX WARN: Multi-variable type inference failed */
                C0123a(s2 s2Var, Function3<? super f3, ? super m, ? super Integer, Unit> function3) {
                    this.f9202a = s2Var;
                    this.f9203b = function3;
                }

                public final void a(m mVar, int i6) {
                    if (!mVar.e((i6 & 3) != 2, i6 & 1)) {
                        mVar.n();
                        return;
                    }
                    if (w.P()) {
                        w.Y(165539859, i6, -1, "androidx.compose.material.Button.<anonymous>.<anonymous>.<anonymous> (Button.kt:122)");
                    }
                    e.Companion companion = e.INSTANCE;
                    f0 f0Var = f0.f8947a;
                    e eVarL = p2.l(i3.a(companion, f0Var.e(), f0Var.d()), this.f9202a);
                    j.f fVarE = j.f3637a.e();
                    b2.e.c cVarI = b2.e.INSTANCE.i();
                    Function3<f3, m, Integer, Unit> function3 = this.f9203b;
                    d0 d0VarB = c3.b(fVarE, cVarI, mVar, 54);
                    int iA = h.a(mVar, 0);
                    p008n1.i0 i0VarF = mVar.f();
                    e eVarE = c.e(mVar, eVarL);
                    g.Companion companion2 = g.INSTANCE;
                    Function0<g> function0A = companion2.a();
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
                    z4.b(mVarA, d0VarB, companion2.e());
                    z4.b(mVarA, i0VarF, companion2.g());
                    Function2<g, Integer, Unit> function2B = companion2.b();
                    if (mVarA.getInserting() || !Intrinsics.areEqual(mVarA.N(), Integer.valueOf(iA))) {
                        mVarA.G(Integer.valueOf(iA));
                        mVarA.c(Integer.valueOf(iA), function2B);
                    }
                    z4.b(mVarA, eVarE, companion2.f());
                    function3.invoke(g3.f3574a, mVar, 6);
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
            C0122a(s2 s2Var, Function3<? super f3, ? super m, ? super Integer, Unit> function3) {
                this.f9200a = s2Var;
                this.f9201b = function3;
            }

            public final void a(m mVar, int i6) {
                if (!mVar.e((i6 & 3) != 2, i6 & 1)) {
                    mVar.n();
                    return;
                }
                if (w.P()) {
                    w.Y(-869936862, i6, -1, "androidx.compose.material.Button.<anonymous>.<anonymous> (Button.kt:121)");
                }
                oa.j(z3.f10204a.c(mVar, 6).getButton(), v.e(165539859, true, new C0123a(this.f9200a, this.f9201b), mVar, 54), mVar, 48);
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
        a(v4<i0> v4Var, s2 s2Var, Function3<? super f3, ? super m, ? super Integer, Unit> function3) {
            this.f9197a = v4Var;
            this.f9198b = s2Var;
            this.f9199c = function3;
        }

        public final void a(m mVar, int i6) {
            if (!mVar.e((i6 & 3) != 2, i6 & 1)) {
                mVar.n();
                return;
            }
            if (w.P()) {
                w.Y(-20345758, i6, -1, "androidx.compose.material.Button.<anonymous> (Button.kt:120)");
            }
            h0.c(u0.c().d(Float.valueOf(i0.t(C0300j0.d(this.f9197a)))), v.e(-869936862, true, new C0122a(this.f9198b, this.f9199c), mVar, 54), mVar, x2.f19849i | 48);
            if (w.P()) {
                w.X();
            }
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            a((m) obj, ((Number) obj2).intValue());
            return Unit.INSTANCE;
        }
    }

    /* JADX WARN: Code duplicated, block: B:102:0x0116  */
    /* JADX WARN: Code duplicated, block: B:104:0x011a  */
    /* JADX WARN: Code duplicated, block: B:106:0x011e  */
    /* JADX WARN: Code duplicated, block: B:108:0x0124  */
    /* JADX WARN: Code duplicated, block: B:109:0x0127  */
    /* JADX WARN: Code duplicated, block: B:113:0x0137  */
    /* JADX WARN: Code duplicated, block: B:114:0x0139  */
    /* JADX WARN: Code duplicated, block: B:117:0x0142  */
    /* JADX WARN: Code duplicated, block: B:119:0x0153  */
    /* JADX WARN: Code duplicated, block: B:133:0x0182 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:134:0x0184  */
    /* JADX WARN: Code duplicated, block: B:135:0x0187  */
    /* JADX WARN: Code duplicated, block: B:137:0x018a  */
    /* JADX WARN: Code duplicated, block: B:138:0x018d  */
    /* JADX WARN: Code duplicated, block: B:140:0x0191  */
    /* JADX WARN: Code duplicated, block: B:141:0x0194  */
    /* JADX WARN: Code duplicated, block: B:144:0x019a  */
    /* JADX WARN: Code duplicated, block: B:145:0x01b4  */
    /* JADX WARN: Code duplicated, block: B:148:0x01ba  */
    /* JADX WARN: Code duplicated, block: B:149:0x01c8  */
    /* JADX WARN: Code duplicated, block: B:151:0x01cc  */
    /* JADX WARN: Code duplicated, block: B:152:0x01ce  */
    /* JADX WARN: Code duplicated, block: B:155:0x01d4  */
    /* JADX WARN: Code duplicated, block: B:156:0x01f1  */
    /* JADX WARN: Code duplicated, block: B:158:0x01fa  */
    /* JADX WARN: Code duplicated, block: B:160:0x0209  */
    /* JADX WARN: Code duplicated, block: B:163:0x0215  */
    /* JADX WARN: Code duplicated, block: B:165:0x0220  */
    /* JADX WARN: Code duplicated, block: B:167:0x0232  */
    /* JADX WARN: Code duplicated, block: B:169:0x023f  */
    /* JADX WARN: Code duplicated, block: B:172:0x0263  */
    /* JADX WARN: Code duplicated, block: B:175:0x02a6  */
    /* JADX WARN: Code duplicated, block: B:176:0x02b1  */
    /* JADX WARN: Code duplicated, block: B:178:0x02c2  */
    /* JADX WARN: Code duplicated, block: B:179:0x02cd  */
    /* JADX WARN: Code duplicated, block: B:182:0x030f  */
    /* JADX WARN: Code duplicated, block: B:184:0x0320  */
    /* JADX WARN: Code duplicated, block: B:187:0x0337  */
    /* JADX WARN: Code duplicated, block: B:189:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:26:0x0049  */
    /* JADX WARN: Code duplicated, block: B:28:0x004e  */
    /* JADX WARN: Code duplicated, block: B:30:0x0052  */
    /* JADX WARN: Code duplicated, block: B:32:0x005a  */
    /* JADX WARN: Code duplicated, block: B:33:0x005d  */
    /* JADX WARN: Code duplicated, block: B:37:0x0064  */
    /* JADX WARN: Code duplicated, block: B:39:0x0069  */
    /* JADX WARN: Code duplicated, block: B:41:0x006d  */
    /* JADX WARN: Code duplicated, block: B:43:0x0075  */
    /* JADX WARN: Code duplicated, block: B:44:0x0078  */
    /* JADX WARN: Code duplicated, block: B:48:0x007f  */
    /* JADX WARN: Code duplicated, block: B:50:0x0083  */
    /* JADX WARN: Code duplicated, block: B:52:0x008b  */
    /* JADX WARN: Code duplicated, block: B:53:0x008e  */
    /* JADX WARN: Code duplicated, block: B:56:0x0094  */
    /* JADX WARN: Code duplicated, block: B:59:0x009b  */
    /* JADX WARN: Code duplicated, block: B:61:0x009f  */
    /* JADX WARN: Code duplicated, block: B:64:0x00aa A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:67:0x00b0  */
    /* JADX WARN: Code duplicated, block: B:70:0x00b8  */
    /* JADX WARN: Code duplicated, block: B:71:0x00bd  */
    /* JADX WARN: Code duplicated, block: B:73:0x00c3  */
    /* JADX WARN: Code duplicated, block: B:75:0x00c9  */
    /* JADX WARN: Code duplicated, block: B:76:0x00cc  */
    /* JADX WARN: Code duplicated, block: B:80:0x00d6  */
    /* JADX WARN: Code duplicated, block: B:82:0x00da  */
    /* JADX WARN: Code duplicated, block: B:85:0x00e5 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:88:0x00ec  */
    /* JADX WARN: Code duplicated, block: B:91:0x00f4  */
    /* JADX WARN: Code duplicated, block: B:93:0x00fb  */
    /* JADX WARN: Code duplicated, block: B:95:0x00ff  */
    /* JADX WARN: Code duplicated, block: B:97:0x0109  */
    /* JADX WARN: Code duplicated, block: B:98:0x010c  */
    public static final void c(@NotNull final Function0<Unit> function0, @Nullable e eVar, boolean z5, @Nullable f0.m mVar, @Nullable g0 g0Var, @Nullable x1 x1Var, @Nullable BorderStroke borderStroke, @Nullable e0 e0Var, @Nullable s2 s2Var, @NotNull final Function3<? super f3, ? super m, ? super Integer, Unit> function3, @Nullable m mVar2, final int i6, final int i7) {
        int i8;
        e eVar2;
        int i9;
        boolean z6;
        int i10;
        int i11;
        f0.m mVar3;
        int i12;
        g0 g0VarB;
        int i13;
        int i14;
        int i15;
        int i16;
        int i17;
        int i18;
        boolean z7;
        m mVar4;
        final x1 x1Var2;
        final BorderStroke borderStroke2;
        final e eVar3;
        final boolean z8;
        final f0.m mVar5;
        final g0 g0Var2;
        final e0 e0Var2;
        final s2 s2Var2;
        w3 w3VarC;
        e eVar4;
        boolean z9;
        f0.m mVar6;
        int i19;
        x1 small;
        BorderStroke borderStroke3;
        m mVar7;
        e0 e0VarA;
        s2 s2VarC;
        x1 x1Var3;
        BorderStroke borderStroke4;
        boolean z10;
        int i20;
        f0.m mVar8;
        int i21;
        Object objN;
        v4<x3.h> v4VarA;
        float fH;
        Object objN2;
        m mVarA = mVar2.A(-1084573925);
        if ((i7 & 1) != 0) {
            i8 = i6 | 6;
        } else if ((i6 & 6) == 0) {
            i8 = (mVarA.P(function0) ? 4 : 2) | i6;
        } else {
            i8 = i6;
        }
        int i22 = i7 & 2;
        if (i22 == 0) {
            if ((i6 & 48) == 0) {
                eVar2 = eVar;
                i8 |= mVarA.changed(eVar2) ? 32 : 16;
            }
            i9 = i7 & 4;
            if (i9 != 0) {
                if ((i6 & 384) == 0) {
                    z6 = z5;
                    if (mVarA.t(z6)) {
                        i10 = 256;
                    } else {
                        i10 = 128;
                    }
                    i8 |= i10;
                }
                i11 = i7 & 8;
                if (i11 != 0) {
                    if ((i6 & 3072) == 0) {
                        mVar3 = mVar;
                        if (mVarA.changed(mVar3)) {
                            i12 = 2048;
                        } else {
                            i12 = 1024;
                        }
                        i8 |= i12;
                    }
                    if ((i6 & 24576) == 0) {
                        if ((i7 & 16) == 0) {
                            g0VarB = g0Var;
                            int i23 = mVarA.changed(g0VarB) ? 16384 : 8192;
                            i8 |= i23;
                        } else {
                            g0VarB = g0Var;
                        }
                        i8 |= i23;
                    } else {
                        g0VarB = g0Var;
                    }
                    if ((196608 & i6) != 0) {
                        i8 |= ((i7 & 32) == 0 || !mVarA.changed(x1Var)) ? 65536 : 131072;
                    }
                    i13 = i7 & 64;
                    if (i13 != 0) {
                        i8 |= 1572864;
                    } else if ((i6 & 1572864) == 0) {
                        if (mVarA.changed(borderStroke)) {
                            i14 = 1048576;
                        } else {
                            i14 = 524288;
                        }
                        i8 |= i14;
                    }
                    if ((i6 & 12582912) != 0) {
                        i8 |= ((i7 & 128) == 0 || !mVarA.changed(e0Var)) ? 4194304 : 8388608;
                    }
                    i15 = i7 & 256;
                    if (i15 != 0) {
                        if ((i6 & 100663296) == 0) {
                            if (mVarA.changed(s2Var)) {
                                i16 = 67108864;
                            } else {
                                i16 = 33554432;
                            }
                            i8 |= i16;
                        }
                        if ((i7 & 512) != 0) {
                            i8 |= 805306368;
                        } else if ((i6 & 805306368) == 0) {
                            if (mVarA.P(function3)) {
                                i17 = 536870912;
                            } else {
                                i17 = 268435456;
                            }
                            i8 |= i17;
                        }
                        i18 = i8;
                        if ((306783379 & i18) != 306783378) {
                            z7 = true;
                        } else {
                            z7 = false;
                        }
                        if (mVarA.e(z7, i18 & 1)) {
                            mVarA.Q();
                            if ((i6 & 1) != 0 || mVarA.p()) {
                                if (i22 != 0) {
                                    eVar4 = e.INSTANCE;
                                } else {
                                    eVar4 = eVar2;
                                }
                                if (i9 != 0) {
                                    z9 = true;
                                } else {
                                    z9 = z6;
                                }
                                if (i11 != 0) {
                                    mVar6 = null;
                                } else {
                                    mVar6 = mVar3;
                                }
                                if ((i7 & 16) != 0) {
                                    i19 = i18 & (-57345);
                                    g0VarB = f0.f8947a.b(0.0f, 0.0f, 0.0f, 0.0f, 0.0f, mVarA, 196608, 31);
                                } else {
                                    i19 = i18;
                                }
                                if ((i7 & 32) != 0) {
                                    small = z3.f10204a.b(mVarA, 6).getSmall();
                                    i19 &= -458753;
                                } else {
                                    small = x1Var;
                                }
                                if (i13 != 0) {
                                    borderStroke3 = null;
                                } else {
                                    borderStroke3 = borderStroke;
                                }
                                if ((i7 & 128) != 0) {
                                    e0VarA = f0.f8947a.a(0L, 0L, 0L, 0L, mVarA, 24576, 15);
                                    mVar7 = mVarA;
                                    i19 &= -29360129;
                                } else {
                                    mVar7 = mVarA;
                                    e0VarA = e0Var;
                                }
                                if (i15 != 0) {
                                    s2VarC = f0.f8947a.c();
                                } else {
                                    s2VarC = s2Var;
                                }
                                x1Var3 = small;
                                borderStroke4 = borderStroke3;
                                z10 = z9;
                                eVar2 = eVar4;
                                i20 = i19;
                            } else {
                                mVarA.n();
                                i20 = (i7 & 16) != 0 ? i18 & (-57345) : i18;
                                if ((i7 & 32) != 0) {
                                    i20 &= -458753;
                                }
                                if ((i7 & 128) != 0) {
                                    i20 &= -29360129;
                                }
                                x1Var3 = x1Var;
                                borderStroke4 = borderStroke;
                                z10 = z6;
                                mVar6 = mVar3;
                                s2VarC = s2Var;
                                mVar7 = mVarA;
                                e0VarA = e0Var;
                            }
                            mVar7.H();
                            if (w.P()) {
                                w.Y(-1084573925, i20, -1, "androidx.compose.material.Button (Button.kt:105)");
                            }
                            if (mVar6 == null) {
                                mVar7.s(497772480);
                                objN2 = mVar7.N();
                                if (objN2 == m.INSTANCE.a()) {
                                    objN2 = l.a();
                                    mVar7.G(objN2);
                                }
                                mVar8 = (f0.m) objN2;
                                mVar7.q();
                            } else {
                                mVar7.s(1401529847);
                                mVar7.q();
                                mVar8 = mVar6;
                            }
                            i21 = i20 >> 6;
                            int i24 = (i21 & 14) | ((i20 >> 18) & 112);
                            v4<i0> v4VarContentColor = e0VarA.contentColor(z10, mVar7, i24);
                            objN = mVar7.N();
                            if (objN == m.INSTANCE.a()) {
                                objN = new Function1() { // from class: c1.h0
                                    public final Object invoke(Object obj) {
                                        return C0300j0.e((g0) obj);
                                    }
                                };
                                mVar7.G(objN);
                            }
                            e eVarF = u.f(eVar2, false, (Function1) objN, 1, null);
                            long value = e0VarA.backgroundColor(z10, mVar7, i24).getValue().getValue();
                            long jQ = i0.q(d(v4VarContentColor), 1.0f, 0.0f, 0.0f, 0.0f, 14, null);
                            if (g0VarB == null) {
                                mVar7.s(498179137);
                                mVar7.q();
                                v4VarA = null;
                            } else {
                                mVar7.s(1401543616);
                                v4VarA = g0VarB.a(z10, mVar8, mVar7, i21 & 910);
                                mVar7.q();
                            }
                            if (v4VarA != null) {
                                fH = v4VarA.getValue().getValue();
                            } else {
                                fH = x3.h.h(0);
                            }
                            e eVar5 = eVar2;
                            m mVar9 = mVar7;
                            v7.d(function0, eVarF, z10, x1Var3, value, jQ, borderStroke4, fH, mVar8, v.e(-20345758, true, new a(v4VarContentColor, s2VarC, function3), mVar7, 54), mVar9, (i20 & 14) | 805306368 | (i20 & 896) | (i21 & 7168) | (i20 & 3670016), 0);
                            mVar4 = mVar9;
                            if (w.P()) {
                                w.X();
                            }
                            g0 g0Var3 = g0VarB;
                            s2Var2 = s2VarC;
                            g0Var2 = g0Var3;
                            e0Var2 = e0VarA;
                            z8 = z10;
                            x1Var2 = x1Var3;
                            borderStroke2 = borderStroke4;
                            eVar3 = eVar5;
                            mVar5 = mVar6;
                        } else {
                            mVar4 = mVarA;
                            mVar4.n();
                            x1Var2 = x1Var;
                            borderStroke2 = borderStroke;
                            eVar3 = eVar2;
                            z8 = z6;
                            mVar5 = mVar3;
                            g0Var2 = g0VarB;
                            e0Var2 = e0Var;
                            s2Var2 = s2Var;
                        }
                        w3VarC = mVar4.C();
                        if (w3VarC != null) {
                            w3VarC.a(new Function2() { // from class: c1.i0
                                public final Object invoke(Object obj, Object obj2) {
                                    return C0300j0.f(function0, eVar3, z8, mVar5, g0Var2, x1Var2, borderStroke2, e0Var2, s2Var2, function3, i6, i7, (m) obj, ((Integer) obj2).intValue());
                                }
                            });
                        }
                    }
                    i8 |= 100663296;
                    if ((i7 & 512) != 0) {
                        i8 |= 805306368;
                    } else if ((i6 & 805306368) == 0) {
                        if (mVarA.P(function3)) {
                            i17 = 536870912;
                        } else {
                            i17 = 268435456;
                        }
                        i8 |= i17;
                    }
                    i18 = i8;
                    if ((306783379 & i18) != 306783378) {
                        z7 = true;
                    } else {
                        z7 = false;
                    }
                    if (mVarA.e(z7, i18 & 1)) {
                        mVarA.Q();
                        if ((i6 & 1) != 0) {
                            if (i22 != 0) {
                                eVar4 = e.INSTANCE;
                            } else {
                                eVar4 = eVar2;
                            }
                            if (i9 != 0) {
                                z9 = true;
                            } else {
                                z9 = z6;
                            }
                            if (i11 != 0) {
                                mVar6 = null;
                            } else {
                                mVar6 = mVar3;
                            }
                            if ((i7 & 16) != 0) {
                                i19 = i18 & (-57345);
                                g0VarB = f0.f8947a.b(0.0f, 0.0f, 0.0f, 0.0f, 0.0f, mVarA, 196608, 31);
                            } else {
                                i19 = i18;
                            }
                            if ((i7 & 32) != 0) {
                                small = z3.f10204a.b(mVarA, 6).getSmall();
                                i19 &= -458753;
                            } else {
                                small = x1Var;
                            }
                            if (i13 != 0) {
                                borderStroke3 = null;
                            } else {
                                borderStroke3 = borderStroke;
                            }
                            if ((i7 & 128) != 0) {
                                e0VarA = f0.f8947a.a(0L, 0L, 0L, 0L, mVarA, 24576, 15);
                                mVar7 = mVarA;
                                i19 &= -29360129;
                            } else {
                                mVar7 = mVarA;
                                e0VarA = e0Var;
                            }
                            if (i15 != 0) {
                                s2VarC = f0.f8947a.c();
                            } else {
                                s2VarC = s2Var;
                            }
                            x1Var3 = small;
                            borderStroke4 = borderStroke3;
                            z10 = z9;
                            eVar2 = eVar4;
                            i20 = i19;
                        } else {
                            if (i22 != 0) {
                                eVar4 = e.INSTANCE;
                            } else {
                                eVar4 = eVar2;
                            }
                            if (i9 != 0) {
                                z9 = true;
                            } else {
                                z9 = z6;
                            }
                            if (i11 != 0) {
                                mVar6 = null;
                            } else {
                                mVar6 = mVar3;
                            }
                            if ((i7 & 16) != 0) {
                                i19 = i18 & (-57345);
                                g0VarB = f0.f8947a.b(0.0f, 0.0f, 0.0f, 0.0f, 0.0f, mVarA, 196608, 31);
                            } else {
                                i19 = i18;
                            }
                            if ((i7 & 32) != 0) {
                                small = z3.f10204a.b(mVarA, 6).getSmall();
                                i19 &= -458753;
                            } else {
                                small = x1Var;
                            }
                            if (i13 != 0) {
                                borderStroke3 = null;
                            } else {
                                borderStroke3 = borderStroke;
                            }
                            if ((i7 & 128) != 0) {
                                e0VarA = f0.f8947a.a(0L, 0L, 0L, 0L, mVarA, 24576, 15);
                                mVar7 = mVarA;
                                i19 &= -29360129;
                            } else {
                                mVar7 = mVarA;
                                e0VarA = e0Var;
                            }
                            if (i15 != 0) {
                                s2VarC = f0.f8947a.c();
                            } else {
                                s2VarC = s2Var;
                            }
                            x1Var3 = small;
                            borderStroke4 = borderStroke3;
                            z10 = z9;
                            eVar2 = eVar4;
                            i20 = i19;
                        }
                        mVar7.H();
                        if (w.P()) {
                            w.Y(-1084573925, i20, -1, "androidx.compose.material.Button (Button.kt:105)");
                        }
                        if (mVar6 == null) {
                            mVar7.s(497772480);
                            objN2 = mVar7.N();
                            if (objN2 == m.INSTANCE.a()) {
                                objN2 = l.a();
                                mVar7.G(objN2);
                            }
                            mVar8 = (f0.m) objN2;
                            mVar7.q();
                        } else {
                            mVar7.s(1401529847);
                            mVar7.q();
                            mVar8 = mVar6;
                        }
                        i21 = i20 >> 6;
                        int i25 = (i21 & 14) | ((i20 >> 18) & 112);
                        v4<i0> v4VarContentColor2 = e0VarA.contentColor(z10, mVar7, i25);
                        objN = mVar7.N();
                        if (objN == m.INSTANCE.a()) {
                            objN = new Function1() { // from class: c1.h0
                                public final Object invoke(Object obj) {
                                    return C0300j0.e((g0) obj);
                                }
                            };
                            mVar7.G(objN);
                        }
                        e eVarF2 = u.f(eVar2, false, (Function1) objN, 1, null);
                        long value2 = e0VarA.backgroundColor(z10, mVar7, i25).getValue().getValue();
                        long jQ2 = i0.q(d(v4VarContentColor2), 1.0f, 0.0f, 0.0f, 0.0f, 14, null);
                        if (g0VarB == null) {
                            mVar7.s(498179137);
                            mVar7.q();
                            v4VarA = null;
                        } else {
                            mVar7.s(1401543616);
                            v4VarA = g0VarB.a(z10, mVar8, mVar7, i21 & 910);
                            mVar7.q();
                        }
                        if (v4VarA != null) {
                            fH = v4VarA.getValue().getValue();
                        } else {
                            fH = x3.h.h(0);
                        }
                        e eVar6 = eVar2;
                        m mVar10 = mVar7;
                        v7.d(function0, eVarF2, z10, x1Var3, value2, jQ2, borderStroke4, fH, mVar8, v.e(-20345758, true, new a(v4VarContentColor2, s2VarC, function3), mVar7, 54), mVar10, (i20 & 14) | 805306368 | (i20 & 896) | (i21 & 7168) | (i20 & 3670016), 0);
                        mVar4 = mVar10;
                        if (w.P()) {
                            w.X();
                        }
                        g0 g0Var4 = g0VarB;
                        s2Var2 = s2VarC;
                        g0Var2 = g0Var4;
                        e0Var2 = e0VarA;
                        z8 = z10;
                        x1Var2 = x1Var3;
                        borderStroke2 = borderStroke4;
                        eVar3 = eVar6;
                        mVar5 = mVar6;
                    } else {
                        mVar4 = mVarA;
                        mVar4.n();
                        x1Var2 = x1Var;
                        borderStroke2 = borderStroke;
                        eVar3 = eVar2;
                        z8 = z6;
                        mVar5 = mVar3;
                        g0Var2 = g0VarB;
                        e0Var2 = e0Var;
                        s2Var2 = s2Var;
                    }
                    w3VarC = mVar4.C();
                    if (w3VarC != null) {
                        w3VarC.a(new Function2() { // from class: c1.i0
                            public final Object invoke(Object obj, Object obj2) {
                                return C0300j0.f(function0, eVar3, z8, mVar5, g0Var2, x1Var2, borderStroke2, e0Var2, s2Var2, function3, i6, i7, (m) obj, ((Integer) obj2).intValue());
                            }
                        });
                    }
                }
                i8 |= 3072;
                mVar3 = mVar;
                if ((i6 & 24576) == 0) {
                    if ((i7 & 16) == 0) {
                        g0VarB = g0Var;
                        if (mVarA.changed(g0VarB)) {
                        }
                        i8 |= i23;
                    } else {
                        g0VarB = g0Var;
                    }
                    i8 |= i23;
                } else {
                    g0VarB = g0Var;
                }
                if ((196608 & i6) != 0) {
                    i8 |= ((i7 & 32) == 0 || !mVarA.changed(x1Var)) ? 65536 : 131072;
                }
                i13 = i7 & 64;
                if (i13 != 0) {
                    i8 |= 1572864;
                } else if ((i6 & 1572864) == 0) {
                    if (mVarA.changed(borderStroke)) {
                        i14 = 1048576;
                    } else {
                        i14 = 524288;
                    }
                    i8 |= i14;
                }
                if ((i6 & 12582912) != 0) {
                    i8 |= ((i7 & 128) == 0 || !mVarA.changed(e0Var)) ? 4194304 : 8388608;
                }
                i15 = i7 & 256;
                if (i15 != 0) {
                    if ((i6 & 100663296) == 0) {
                        if (mVarA.changed(s2Var)) {
                            i16 = 67108864;
                        } else {
                            i16 = 33554432;
                        }
                        i8 |= i16;
                    }
                    if ((i7 & 512) != 0) {
                        i8 |= 805306368;
                    } else if ((i6 & 805306368) == 0) {
                        if (mVarA.P(function3)) {
                            i17 = 536870912;
                        } else {
                            i17 = 268435456;
                        }
                        i8 |= i17;
                    }
                    i18 = i8;
                    if ((306783379 & i18) != 306783378) {
                        z7 = true;
                    } else {
                        z7 = false;
                    }
                    if (mVarA.e(z7, i18 & 1)) {
                        mVarA.Q();
                        if ((i6 & 1) != 0) {
                            if (i22 != 0) {
                                eVar4 = e.INSTANCE;
                            } else {
                                eVar4 = eVar2;
                            }
                            if (i9 != 0) {
                                z9 = true;
                            } else {
                                z9 = z6;
                            }
                            if (i11 != 0) {
                                mVar6 = null;
                            } else {
                                mVar6 = mVar3;
                            }
                            if ((i7 & 16) != 0) {
                                i19 = i18 & (-57345);
                                g0VarB = f0.f8947a.b(0.0f, 0.0f, 0.0f, 0.0f, 0.0f, mVarA, 196608, 31);
                            } else {
                                i19 = i18;
                            }
                            if ((i7 & 32) != 0) {
                                small = z3.f10204a.b(mVarA, 6).getSmall();
                                i19 &= -458753;
                            } else {
                                small = x1Var;
                            }
                            if (i13 != 0) {
                                borderStroke3 = null;
                            } else {
                                borderStroke3 = borderStroke;
                            }
                            if ((i7 & 128) != 0) {
                                e0VarA = f0.f8947a.a(0L, 0L, 0L, 0L, mVarA, 24576, 15);
                                mVar7 = mVarA;
                                i19 &= -29360129;
                            } else {
                                mVar7 = mVarA;
                                e0VarA = e0Var;
                            }
                            if (i15 != 0) {
                                s2VarC = f0.f8947a.c();
                            } else {
                                s2VarC = s2Var;
                            }
                            x1Var3 = small;
                            borderStroke4 = borderStroke3;
                            z10 = z9;
                            eVar2 = eVar4;
                            i20 = i19;
                        } else {
                            if (i22 != 0) {
                                eVar4 = e.INSTANCE;
                            } else {
                                eVar4 = eVar2;
                            }
                            if (i9 != 0) {
                                z9 = true;
                            } else {
                                z9 = z6;
                            }
                            if (i11 != 0) {
                                mVar6 = null;
                            } else {
                                mVar6 = mVar3;
                            }
                            if ((i7 & 16) != 0) {
                                i19 = i18 & (-57345);
                                g0VarB = f0.f8947a.b(0.0f, 0.0f, 0.0f, 0.0f, 0.0f, mVarA, 196608, 31);
                            } else {
                                i19 = i18;
                            }
                            if ((i7 & 32) != 0) {
                                small = z3.f10204a.b(mVarA, 6).getSmall();
                                i19 &= -458753;
                            } else {
                                small = x1Var;
                            }
                            if (i13 != 0) {
                                borderStroke3 = null;
                            } else {
                                borderStroke3 = borderStroke;
                            }
                            if ((i7 & 128) != 0) {
                                e0VarA = f0.f8947a.a(0L, 0L, 0L, 0L, mVarA, 24576, 15);
                                mVar7 = mVarA;
                                i19 &= -29360129;
                            } else {
                                mVar7 = mVarA;
                                e0VarA = e0Var;
                            }
                            if (i15 != 0) {
                                s2VarC = f0.f8947a.c();
                            } else {
                                s2VarC = s2Var;
                            }
                            x1Var3 = small;
                            borderStroke4 = borderStroke3;
                            z10 = z9;
                            eVar2 = eVar4;
                            i20 = i19;
                        }
                        mVar7.H();
                        if (w.P()) {
                            w.Y(-1084573925, i20, -1, "androidx.compose.material.Button (Button.kt:105)");
                        }
                        if (mVar6 == null) {
                            mVar7.s(497772480);
                            objN2 = mVar7.N();
                            if (objN2 == m.INSTANCE.a()) {
                                objN2 = l.a();
                                mVar7.G(objN2);
                            }
                            mVar8 = (f0.m) objN2;
                            mVar7.q();
                        } else {
                            mVar7.s(1401529847);
                            mVar7.q();
                            mVar8 = mVar6;
                        }
                        i21 = i20 >> 6;
                        int i26 = (i21 & 14) | ((i20 >> 18) & 112);
                        v4<i0> v4VarContentColor3 = e0VarA.contentColor(z10, mVar7, i26);
                        objN = mVar7.N();
                        if (objN == m.INSTANCE.a()) {
                            objN = new Function1() { // from class: c1.h0
                                public final Object invoke(Object obj) {
                                    return C0300j0.e((g0) obj);
                                }
                            };
                            mVar7.G(objN);
                        }
                        e eVarF3 = u.f(eVar2, false, (Function1) objN, 1, null);
                        long value3 = e0VarA.backgroundColor(z10, mVar7, i26).getValue().getValue();
                        long jQ3 = i0.q(d(v4VarContentColor3), 1.0f, 0.0f, 0.0f, 0.0f, 14, null);
                        if (g0VarB == null) {
                            mVar7.s(498179137);
                            mVar7.q();
                            v4VarA = null;
                        } else {
                            mVar7.s(1401543616);
                            v4VarA = g0VarB.a(z10, mVar8, mVar7, i21 & 910);
                            mVar7.q();
                        }
                        if (v4VarA != null) {
                            fH = v4VarA.getValue().getValue();
                        } else {
                            fH = x3.h.h(0);
                        }
                        e eVar7 = eVar2;
                        m mVar11 = mVar7;
                        v7.d(function0, eVarF3, z10, x1Var3, value3, jQ3, borderStroke4, fH, mVar8, v.e(-20345758, true, new a(v4VarContentColor3, s2VarC, function3), mVar7, 54), mVar11, (i20 & 14) | 805306368 | (i20 & 896) | (i21 & 7168) | (i20 & 3670016), 0);
                        mVar4 = mVar11;
                        if (w.P()) {
                            w.X();
                        }
                        g0 g0Var5 = g0VarB;
                        s2Var2 = s2VarC;
                        g0Var2 = g0Var5;
                        e0Var2 = e0VarA;
                        z8 = z10;
                        x1Var2 = x1Var3;
                        borderStroke2 = borderStroke4;
                        eVar3 = eVar7;
                        mVar5 = mVar6;
                    } else {
                        mVar4 = mVarA;
                        mVar4.n();
                        x1Var2 = x1Var;
                        borderStroke2 = borderStroke;
                        eVar3 = eVar2;
                        z8 = z6;
                        mVar5 = mVar3;
                        g0Var2 = g0VarB;
                        e0Var2 = e0Var;
                        s2Var2 = s2Var;
                    }
                    w3VarC = mVar4.C();
                    if (w3VarC != null) {
                        w3VarC.a(new Function2() { // from class: c1.i0
                            public final Object invoke(Object obj, Object obj2) {
                                return C0300j0.f(function0, eVar3, z8, mVar5, g0Var2, x1Var2, borderStroke2, e0Var2, s2Var2, function3, i6, i7, (m) obj, ((Integer) obj2).intValue());
                            }
                        });
                    }
                }
                i8 |= 100663296;
                if ((i7 & 512) != 0) {
                    i8 |= 805306368;
                } else if ((i6 & 805306368) == 0) {
                    if (mVarA.P(function3)) {
                        i17 = 536870912;
                    } else {
                        i17 = 268435456;
                    }
                    i8 |= i17;
                }
                i18 = i8;
                if ((306783379 & i18) != 306783378) {
                    z7 = true;
                } else {
                    z7 = false;
                }
                if (mVarA.e(z7, i18 & 1)) {
                    mVarA.Q();
                    if ((i6 & 1) != 0) {
                        if (i22 != 0) {
                            eVar4 = e.INSTANCE;
                        } else {
                            eVar4 = eVar2;
                        }
                        if (i9 != 0) {
                            z9 = true;
                        } else {
                            z9 = z6;
                        }
                        if (i11 != 0) {
                            mVar6 = null;
                        } else {
                            mVar6 = mVar3;
                        }
                        if ((i7 & 16) != 0) {
                            i19 = i18 & (-57345);
                            g0VarB = f0.f8947a.b(0.0f, 0.0f, 0.0f, 0.0f, 0.0f, mVarA, 196608, 31);
                        } else {
                            i19 = i18;
                        }
                        if ((i7 & 32) != 0) {
                            small = z3.f10204a.b(mVarA, 6).getSmall();
                            i19 &= -458753;
                        } else {
                            small = x1Var;
                        }
                        if (i13 != 0) {
                            borderStroke3 = null;
                        } else {
                            borderStroke3 = borderStroke;
                        }
                        if ((i7 & 128) != 0) {
                            e0VarA = f0.f8947a.a(0L, 0L, 0L, 0L, mVarA, 24576, 15);
                            mVar7 = mVarA;
                            i19 &= -29360129;
                        } else {
                            mVar7 = mVarA;
                            e0VarA = e0Var;
                        }
                        if (i15 != 0) {
                            s2VarC = f0.f8947a.c();
                        } else {
                            s2VarC = s2Var;
                        }
                        x1Var3 = small;
                        borderStroke4 = borderStroke3;
                        z10 = z9;
                        eVar2 = eVar4;
                        i20 = i19;
                    } else {
                        if (i22 != 0) {
                            eVar4 = e.INSTANCE;
                        } else {
                            eVar4 = eVar2;
                        }
                        if (i9 != 0) {
                            z9 = true;
                        } else {
                            z9 = z6;
                        }
                        if (i11 != 0) {
                            mVar6 = null;
                        } else {
                            mVar6 = mVar3;
                        }
                        if ((i7 & 16) != 0) {
                            i19 = i18 & (-57345);
                            g0VarB = f0.f8947a.b(0.0f, 0.0f, 0.0f, 0.0f, 0.0f, mVarA, 196608, 31);
                        } else {
                            i19 = i18;
                        }
                        if ((i7 & 32) != 0) {
                            small = z3.f10204a.b(mVarA, 6).getSmall();
                            i19 &= -458753;
                        } else {
                            small = x1Var;
                        }
                        if (i13 != 0) {
                            borderStroke3 = null;
                        } else {
                            borderStroke3 = borderStroke;
                        }
                        if ((i7 & 128) != 0) {
                            e0VarA = f0.f8947a.a(0L, 0L, 0L, 0L, mVarA, 24576, 15);
                            mVar7 = mVarA;
                            i19 &= -29360129;
                        } else {
                            mVar7 = mVarA;
                            e0VarA = e0Var;
                        }
                        if (i15 != 0) {
                            s2VarC = f0.f8947a.c();
                        } else {
                            s2VarC = s2Var;
                        }
                        x1Var3 = small;
                        borderStroke4 = borderStroke3;
                        z10 = z9;
                        eVar2 = eVar4;
                        i20 = i19;
                    }
                    mVar7.H();
                    if (w.P()) {
                        w.Y(-1084573925, i20, -1, "androidx.compose.material.Button (Button.kt:105)");
                    }
                    if (mVar6 == null) {
                        mVar7.s(497772480);
                        objN2 = mVar7.N();
                        if (objN2 == m.INSTANCE.a()) {
                            objN2 = l.a();
                            mVar7.G(objN2);
                        }
                        mVar8 = (f0.m) objN2;
                        mVar7.q();
                    } else {
                        mVar7.s(1401529847);
                        mVar7.q();
                        mVar8 = mVar6;
                    }
                    i21 = i20 >> 6;
                    int i27 = (i21 & 14) | ((i20 >> 18) & 112);
                    v4<i0> v4VarContentColor4 = e0VarA.contentColor(z10, mVar7, i27);
                    objN = mVar7.N();
                    if (objN == m.INSTANCE.a()) {
                        objN = new Function1() { // from class: c1.h0
                            public final Object invoke(Object obj) {
                                return C0300j0.e((g0) obj);
                            }
                        };
                        mVar7.G(objN);
                    }
                    e eVarF4 = u.f(eVar2, false, (Function1) objN, 1, null);
                    long value4 = e0VarA.backgroundColor(z10, mVar7, i27).getValue().getValue();
                    long jQ4 = i0.q(d(v4VarContentColor4), 1.0f, 0.0f, 0.0f, 0.0f, 14, null);
                    if (g0VarB == null) {
                        mVar7.s(498179137);
                        mVar7.q();
                        v4VarA = null;
                    } else {
                        mVar7.s(1401543616);
                        v4VarA = g0VarB.a(z10, mVar8, mVar7, i21 & 910);
                        mVar7.q();
                    }
                    if (v4VarA != null) {
                        fH = v4VarA.getValue().getValue();
                    } else {
                        fH = x3.h.h(0);
                    }
                    e eVar8 = eVar2;
                    m mVar12 = mVar7;
                    v7.d(function0, eVarF4, z10, x1Var3, value4, jQ4, borderStroke4, fH, mVar8, v.e(-20345758, true, new a(v4VarContentColor4, s2VarC, function3), mVar7, 54), mVar12, (i20 & 14) | 805306368 | (i20 & 896) | (i21 & 7168) | (i20 & 3670016), 0);
                    mVar4 = mVar12;
                    if (w.P()) {
                        w.X();
                    }
                    g0 g0Var6 = g0VarB;
                    s2Var2 = s2VarC;
                    g0Var2 = g0Var6;
                    e0Var2 = e0VarA;
                    z8 = z10;
                    x1Var2 = x1Var3;
                    borderStroke2 = borderStroke4;
                    eVar3 = eVar8;
                    mVar5 = mVar6;
                } else {
                    mVar4 = mVarA;
                    mVar4.n();
                    x1Var2 = x1Var;
                    borderStroke2 = borderStroke;
                    eVar3 = eVar2;
                    z8 = z6;
                    mVar5 = mVar3;
                    g0Var2 = g0VarB;
                    e0Var2 = e0Var;
                    s2Var2 = s2Var;
                }
                w3VarC = mVar4.C();
                if (w3VarC != null) {
                    w3VarC.a(new Function2() { // from class: c1.i0
                        public final Object invoke(Object obj, Object obj2) {
                            return C0300j0.f(function0, eVar3, z8, mVar5, g0Var2, x1Var2, borderStroke2, e0Var2, s2Var2, function3, i6, i7, (m) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i8 |= 384;
            z6 = z5;
            i11 = i7 & 8;
            if (i11 != 0) {
                if ((i6 & 3072) == 0) {
                    mVar3 = mVar;
                    if (mVarA.changed(mVar3)) {
                        i12 = 2048;
                    } else {
                        i12 = 1024;
                    }
                    i8 |= i12;
                }
                if ((i6 & 24576) == 0) {
                    if ((i7 & 16) == 0) {
                        g0VarB = g0Var;
                        if (mVarA.changed(g0VarB)) {
                        }
                        i8 |= i23;
                    } else {
                        g0VarB = g0Var;
                    }
                    i8 |= i23;
                } else {
                    g0VarB = g0Var;
                }
                if ((196608 & i6) != 0) {
                    i8 |= ((i7 & 32) == 0 || !mVarA.changed(x1Var)) ? 65536 : 131072;
                }
                i13 = i7 & 64;
                if (i13 != 0) {
                    i8 |= 1572864;
                } else if ((i6 & 1572864) == 0) {
                    if (mVarA.changed(borderStroke)) {
                        i14 = 1048576;
                    } else {
                        i14 = 524288;
                    }
                    i8 |= i14;
                }
                if ((i6 & 12582912) != 0) {
                    i8 |= ((i7 & 128) == 0 || !mVarA.changed(e0Var)) ? 4194304 : 8388608;
                }
                i15 = i7 & 256;
                if (i15 != 0) {
                    if ((i6 & 100663296) == 0) {
                        if (mVarA.changed(s2Var)) {
                            i16 = 67108864;
                        } else {
                            i16 = 33554432;
                        }
                        i8 |= i16;
                    }
                    if ((i7 & 512) != 0) {
                        i8 |= 805306368;
                    } else if ((i6 & 805306368) == 0) {
                        if (mVarA.P(function3)) {
                            i17 = 536870912;
                        } else {
                            i17 = 268435456;
                        }
                        i8 |= i17;
                    }
                    i18 = i8;
                    if ((306783379 & i18) != 306783378) {
                        z7 = true;
                    } else {
                        z7 = false;
                    }
                    if (mVarA.e(z7, i18 & 1)) {
                        mVarA.Q();
                        if ((i6 & 1) != 0) {
                            if (i22 != 0) {
                                eVar4 = e.INSTANCE;
                            } else {
                                eVar4 = eVar2;
                            }
                            if (i9 != 0) {
                                z9 = true;
                            } else {
                                z9 = z6;
                            }
                            if (i11 != 0) {
                                mVar6 = null;
                            } else {
                                mVar6 = mVar3;
                            }
                            if ((i7 & 16) != 0) {
                                i19 = i18 & (-57345);
                                g0VarB = f0.f8947a.b(0.0f, 0.0f, 0.0f, 0.0f, 0.0f, mVarA, 196608, 31);
                            } else {
                                i19 = i18;
                            }
                            if ((i7 & 32) != 0) {
                                small = z3.f10204a.b(mVarA, 6).getSmall();
                                i19 &= -458753;
                            } else {
                                small = x1Var;
                            }
                            if (i13 != 0) {
                                borderStroke3 = null;
                            } else {
                                borderStroke3 = borderStroke;
                            }
                            if ((i7 & 128) != 0) {
                                e0VarA = f0.f8947a.a(0L, 0L, 0L, 0L, mVarA, 24576, 15);
                                mVar7 = mVarA;
                                i19 &= -29360129;
                            } else {
                                mVar7 = mVarA;
                                e0VarA = e0Var;
                            }
                            if (i15 != 0) {
                                s2VarC = f0.f8947a.c();
                            } else {
                                s2VarC = s2Var;
                            }
                            x1Var3 = small;
                            borderStroke4 = borderStroke3;
                            z10 = z9;
                            eVar2 = eVar4;
                            i20 = i19;
                        } else {
                            if (i22 != 0) {
                                eVar4 = e.INSTANCE;
                            } else {
                                eVar4 = eVar2;
                            }
                            if (i9 != 0) {
                                z9 = true;
                            } else {
                                z9 = z6;
                            }
                            if (i11 != 0) {
                                mVar6 = null;
                            } else {
                                mVar6 = mVar3;
                            }
                            if ((i7 & 16) != 0) {
                                i19 = i18 & (-57345);
                                g0VarB = f0.f8947a.b(0.0f, 0.0f, 0.0f, 0.0f, 0.0f, mVarA, 196608, 31);
                            } else {
                                i19 = i18;
                            }
                            if ((i7 & 32) != 0) {
                                small = z3.f10204a.b(mVarA, 6).getSmall();
                                i19 &= -458753;
                            } else {
                                small = x1Var;
                            }
                            if (i13 != 0) {
                                borderStroke3 = null;
                            } else {
                                borderStroke3 = borderStroke;
                            }
                            if ((i7 & 128) != 0) {
                                e0VarA = f0.f8947a.a(0L, 0L, 0L, 0L, mVarA, 24576, 15);
                                mVar7 = mVarA;
                                i19 &= -29360129;
                            } else {
                                mVar7 = mVarA;
                                e0VarA = e0Var;
                            }
                            if (i15 != 0) {
                                s2VarC = f0.f8947a.c();
                            } else {
                                s2VarC = s2Var;
                            }
                            x1Var3 = small;
                            borderStroke4 = borderStroke3;
                            z10 = z9;
                            eVar2 = eVar4;
                            i20 = i19;
                        }
                        mVar7.H();
                        if (w.P()) {
                            w.Y(-1084573925, i20, -1, "androidx.compose.material.Button (Button.kt:105)");
                        }
                        if (mVar6 == null) {
                            mVar7.s(497772480);
                            objN2 = mVar7.N();
                            if (objN2 == m.INSTANCE.a()) {
                                objN2 = l.a();
                                mVar7.G(objN2);
                            }
                            mVar8 = (f0.m) objN2;
                            mVar7.q();
                        } else {
                            mVar7.s(1401529847);
                            mVar7.q();
                            mVar8 = mVar6;
                        }
                        i21 = i20 >> 6;
                        int i28 = (i21 & 14) | ((i20 >> 18) & 112);
                        v4<i0> v4VarContentColor5 = e0VarA.contentColor(z10, mVar7, i28);
                        objN = mVar7.N();
                        if (objN == m.INSTANCE.a()) {
                            objN = new Function1() { // from class: c1.h0
                                public final Object invoke(Object obj) {
                                    return C0300j0.e((g0) obj);
                                }
                            };
                            mVar7.G(objN);
                        }
                        e eVarF5 = u.f(eVar2, false, (Function1) objN, 1, null);
                        long value5 = e0VarA.backgroundColor(z10, mVar7, i28).getValue().getValue();
                        long jQ5 = i0.q(d(v4VarContentColor5), 1.0f, 0.0f, 0.0f, 0.0f, 14, null);
                        if (g0VarB == null) {
                            mVar7.s(498179137);
                            mVar7.q();
                            v4VarA = null;
                        } else {
                            mVar7.s(1401543616);
                            v4VarA = g0VarB.a(z10, mVar8, mVar7, i21 & 910);
                            mVar7.q();
                        }
                        if (v4VarA != null) {
                            fH = v4VarA.getValue().getValue();
                        } else {
                            fH = x3.h.h(0);
                        }
                        e eVar9 = eVar2;
                        m mVar13 = mVar7;
                        v7.d(function0, eVarF5, z10, x1Var3, value5, jQ5, borderStroke4, fH, mVar8, v.e(-20345758, true, new a(v4VarContentColor5, s2VarC, function3), mVar7, 54), mVar13, (i20 & 14) | 805306368 | (i20 & 896) | (i21 & 7168) | (i20 & 3670016), 0);
                        mVar4 = mVar13;
                        if (w.P()) {
                            w.X();
                        }
                        g0 g0Var7 = g0VarB;
                        s2Var2 = s2VarC;
                        g0Var2 = g0Var7;
                        e0Var2 = e0VarA;
                        z8 = z10;
                        x1Var2 = x1Var3;
                        borderStroke2 = borderStroke4;
                        eVar3 = eVar9;
                        mVar5 = mVar6;
                    } else {
                        mVar4 = mVarA;
                        mVar4.n();
                        x1Var2 = x1Var;
                        borderStroke2 = borderStroke;
                        eVar3 = eVar2;
                        z8 = z6;
                        mVar5 = mVar3;
                        g0Var2 = g0VarB;
                        e0Var2 = e0Var;
                        s2Var2 = s2Var;
                    }
                    w3VarC = mVar4.C();
                    if (w3VarC != null) {
                        w3VarC.a(new Function2() { // from class: c1.i0
                            public final Object invoke(Object obj, Object obj2) {
                                return C0300j0.f(function0, eVar3, z8, mVar5, g0Var2, x1Var2, borderStroke2, e0Var2, s2Var2, function3, i6, i7, (m) obj, ((Integer) obj2).intValue());
                            }
                        });
                    }
                }
                i8 |= 100663296;
                if ((i7 & 512) != 0) {
                    i8 |= 805306368;
                } else if ((i6 & 805306368) == 0) {
                    if (mVarA.P(function3)) {
                        i17 = 536870912;
                    } else {
                        i17 = 268435456;
                    }
                    i8 |= i17;
                }
                i18 = i8;
                if ((306783379 & i18) != 306783378) {
                    z7 = true;
                } else {
                    z7 = false;
                }
                if (mVarA.e(z7, i18 & 1)) {
                    mVarA.Q();
                    if ((i6 & 1) != 0) {
                        if (i22 != 0) {
                            eVar4 = e.INSTANCE;
                        } else {
                            eVar4 = eVar2;
                        }
                        if (i9 != 0) {
                            z9 = true;
                        } else {
                            z9 = z6;
                        }
                        if (i11 != 0) {
                            mVar6 = null;
                        } else {
                            mVar6 = mVar3;
                        }
                        if ((i7 & 16) != 0) {
                            i19 = i18 & (-57345);
                            g0VarB = f0.f8947a.b(0.0f, 0.0f, 0.0f, 0.0f, 0.0f, mVarA, 196608, 31);
                        } else {
                            i19 = i18;
                        }
                        if ((i7 & 32) != 0) {
                            small = z3.f10204a.b(mVarA, 6).getSmall();
                            i19 &= -458753;
                        } else {
                            small = x1Var;
                        }
                        if (i13 != 0) {
                            borderStroke3 = null;
                        } else {
                            borderStroke3 = borderStroke;
                        }
                        if ((i7 & 128) != 0) {
                            e0VarA = f0.f8947a.a(0L, 0L, 0L, 0L, mVarA, 24576, 15);
                            mVar7 = mVarA;
                            i19 &= -29360129;
                        } else {
                            mVar7 = mVarA;
                            e0VarA = e0Var;
                        }
                        if (i15 != 0) {
                            s2VarC = f0.f8947a.c();
                        } else {
                            s2VarC = s2Var;
                        }
                        x1Var3 = small;
                        borderStroke4 = borderStroke3;
                        z10 = z9;
                        eVar2 = eVar4;
                        i20 = i19;
                    } else {
                        if (i22 != 0) {
                            eVar4 = e.INSTANCE;
                        } else {
                            eVar4 = eVar2;
                        }
                        if (i9 != 0) {
                            z9 = true;
                        } else {
                            z9 = z6;
                        }
                        if (i11 != 0) {
                            mVar6 = null;
                        } else {
                            mVar6 = mVar3;
                        }
                        if ((i7 & 16) != 0) {
                            i19 = i18 & (-57345);
                            g0VarB = f0.f8947a.b(0.0f, 0.0f, 0.0f, 0.0f, 0.0f, mVarA, 196608, 31);
                        } else {
                            i19 = i18;
                        }
                        if ((i7 & 32) != 0) {
                            small = z3.f10204a.b(mVarA, 6).getSmall();
                            i19 &= -458753;
                        } else {
                            small = x1Var;
                        }
                        if (i13 != 0) {
                            borderStroke3 = null;
                        } else {
                            borderStroke3 = borderStroke;
                        }
                        if ((i7 & 128) != 0) {
                            e0VarA = f0.f8947a.a(0L, 0L, 0L, 0L, mVarA, 24576, 15);
                            mVar7 = mVarA;
                            i19 &= -29360129;
                        } else {
                            mVar7 = mVarA;
                            e0VarA = e0Var;
                        }
                        if (i15 != 0) {
                            s2VarC = f0.f8947a.c();
                        } else {
                            s2VarC = s2Var;
                        }
                        x1Var3 = small;
                        borderStroke4 = borderStroke3;
                        z10 = z9;
                        eVar2 = eVar4;
                        i20 = i19;
                    }
                    mVar7.H();
                    if (w.P()) {
                        w.Y(-1084573925, i20, -1, "androidx.compose.material.Button (Button.kt:105)");
                    }
                    if (mVar6 == null) {
                        mVar7.s(497772480);
                        objN2 = mVar7.N();
                        if (objN2 == m.INSTANCE.a()) {
                            objN2 = l.a();
                            mVar7.G(objN2);
                        }
                        mVar8 = (f0.m) objN2;
                        mVar7.q();
                    } else {
                        mVar7.s(1401529847);
                        mVar7.q();
                        mVar8 = mVar6;
                    }
                    i21 = i20 >> 6;
                    int i29 = (i21 & 14) | ((i20 >> 18) & 112);
                    v4<i0> v4VarContentColor6 = e0VarA.contentColor(z10, mVar7, i29);
                    objN = mVar7.N();
                    if (objN == m.INSTANCE.a()) {
                        objN = new Function1() { // from class: c1.h0
                            public final Object invoke(Object obj) {
                                return C0300j0.e((g0) obj);
                            }
                        };
                        mVar7.G(objN);
                    }
                    e eVarF6 = u.f(eVar2, false, (Function1) objN, 1, null);
                    long value6 = e0VarA.backgroundColor(z10, mVar7, i29).getValue().getValue();
                    long jQ6 = i0.q(d(v4VarContentColor6), 1.0f, 0.0f, 0.0f, 0.0f, 14, null);
                    if (g0VarB == null) {
                        mVar7.s(498179137);
                        mVar7.q();
                        v4VarA = null;
                    } else {
                        mVar7.s(1401543616);
                        v4VarA = g0VarB.a(z10, mVar8, mVar7, i21 & 910);
                        mVar7.q();
                    }
                    if (v4VarA != null) {
                        fH = v4VarA.getValue().getValue();
                    } else {
                        fH = x3.h.h(0);
                    }
                    e eVar10 = eVar2;
                    m mVar14 = mVar7;
                    v7.d(function0, eVarF6, z10, x1Var3, value6, jQ6, borderStroke4, fH, mVar8, v.e(-20345758, true, new a(v4VarContentColor6, s2VarC, function3), mVar7, 54), mVar14, (i20 & 14) | 805306368 | (i20 & 896) | (i21 & 7168) | (i20 & 3670016), 0);
                    mVar4 = mVar14;
                    if (w.P()) {
                        w.X();
                    }
                    g0 g0Var8 = g0VarB;
                    s2Var2 = s2VarC;
                    g0Var2 = g0Var8;
                    e0Var2 = e0VarA;
                    z8 = z10;
                    x1Var2 = x1Var3;
                    borderStroke2 = borderStroke4;
                    eVar3 = eVar10;
                    mVar5 = mVar6;
                } else {
                    mVar4 = mVarA;
                    mVar4.n();
                    x1Var2 = x1Var;
                    borderStroke2 = borderStroke;
                    eVar3 = eVar2;
                    z8 = z6;
                    mVar5 = mVar3;
                    g0Var2 = g0VarB;
                    e0Var2 = e0Var;
                    s2Var2 = s2Var;
                }
                w3VarC = mVar4.C();
                if (w3VarC != null) {
                    w3VarC.a(new Function2() { // from class: c1.i0
                        public final Object invoke(Object obj, Object obj2) {
                            return C0300j0.f(function0, eVar3, z8, mVar5, g0Var2, x1Var2, borderStroke2, e0Var2, s2Var2, function3, i6, i7, (m) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i8 |= 3072;
            mVar3 = mVar;
            if ((i6 & 24576) == 0) {
                if ((i7 & 16) == 0) {
                    g0VarB = g0Var;
                    if (mVarA.changed(g0VarB)) {
                    }
                    i8 |= i23;
                } else {
                    g0VarB = g0Var;
                }
                i8 |= i23;
            } else {
                g0VarB = g0Var;
            }
            if ((196608 & i6) != 0) {
                i8 |= ((i7 & 32) == 0 || !mVarA.changed(x1Var)) ? 65536 : 131072;
            }
            i13 = i7 & 64;
            if (i13 != 0) {
                i8 |= 1572864;
            } else if ((i6 & 1572864) == 0) {
                if (mVarA.changed(borderStroke)) {
                    i14 = 1048576;
                } else {
                    i14 = 524288;
                }
                i8 |= i14;
            }
            if ((i6 & 12582912) != 0) {
                i8 |= ((i7 & 128) == 0 || !mVarA.changed(e0Var)) ? 4194304 : 8388608;
            }
            i15 = i7 & 256;
            if (i15 != 0) {
                if ((i6 & 100663296) == 0) {
                    if (mVarA.changed(s2Var)) {
                        i16 = 67108864;
                    } else {
                        i16 = 33554432;
                    }
                    i8 |= i16;
                }
                if ((i7 & 512) != 0) {
                    i8 |= 805306368;
                } else if ((i6 & 805306368) == 0) {
                    if (mVarA.P(function3)) {
                        i17 = 536870912;
                    } else {
                        i17 = 268435456;
                    }
                    i8 |= i17;
                }
                i18 = i8;
                if ((306783379 & i18) != 306783378) {
                    z7 = true;
                } else {
                    z7 = false;
                }
                if (mVarA.e(z7, i18 & 1)) {
                    mVarA.Q();
                    if ((i6 & 1) != 0) {
                        if (i22 != 0) {
                            eVar4 = e.INSTANCE;
                        } else {
                            eVar4 = eVar2;
                        }
                        if (i9 != 0) {
                            z9 = true;
                        } else {
                            z9 = z6;
                        }
                        if (i11 != 0) {
                            mVar6 = null;
                        } else {
                            mVar6 = mVar3;
                        }
                        if ((i7 & 16) != 0) {
                            i19 = i18 & (-57345);
                            g0VarB = f0.f8947a.b(0.0f, 0.0f, 0.0f, 0.0f, 0.0f, mVarA, 196608, 31);
                        } else {
                            i19 = i18;
                        }
                        if ((i7 & 32) != 0) {
                            small = z3.f10204a.b(mVarA, 6).getSmall();
                            i19 &= -458753;
                        } else {
                            small = x1Var;
                        }
                        if (i13 != 0) {
                            borderStroke3 = null;
                        } else {
                            borderStroke3 = borderStroke;
                        }
                        if ((i7 & 128) != 0) {
                            e0VarA = f0.f8947a.a(0L, 0L, 0L, 0L, mVarA, 24576, 15);
                            mVar7 = mVarA;
                            i19 &= -29360129;
                        } else {
                            mVar7 = mVarA;
                            e0VarA = e0Var;
                        }
                        if (i15 != 0) {
                            s2VarC = f0.f8947a.c();
                        } else {
                            s2VarC = s2Var;
                        }
                        x1Var3 = small;
                        borderStroke4 = borderStroke3;
                        z10 = z9;
                        eVar2 = eVar4;
                        i20 = i19;
                    } else {
                        if (i22 != 0) {
                            eVar4 = e.INSTANCE;
                        } else {
                            eVar4 = eVar2;
                        }
                        if (i9 != 0) {
                            z9 = true;
                        } else {
                            z9 = z6;
                        }
                        if (i11 != 0) {
                            mVar6 = null;
                        } else {
                            mVar6 = mVar3;
                        }
                        if ((i7 & 16) != 0) {
                            i19 = i18 & (-57345);
                            g0VarB = f0.f8947a.b(0.0f, 0.0f, 0.0f, 0.0f, 0.0f, mVarA, 196608, 31);
                        } else {
                            i19 = i18;
                        }
                        if ((i7 & 32) != 0) {
                            small = z3.f10204a.b(mVarA, 6).getSmall();
                            i19 &= -458753;
                        } else {
                            small = x1Var;
                        }
                        if (i13 != 0) {
                            borderStroke3 = null;
                        } else {
                            borderStroke3 = borderStroke;
                        }
                        if ((i7 & 128) != 0) {
                            e0VarA = f0.f8947a.a(0L, 0L, 0L, 0L, mVarA, 24576, 15);
                            mVar7 = mVarA;
                            i19 &= -29360129;
                        } else {
                            mVar7 = mVarA;
                            e0VarA = e0Var;
                        }
                        if (i15 != 0) {
                            s2VarC = f0.f8947a.c();
                        } else {
                            s2VarC = s2Var;
                        }
                        x1Var3 = small;
                        borderStroke4 = borderStroke3;
                        z10 = z9;
                        eVar2 = eVar4;
                        i20 = i19;
                    }
                    mVar7.H();
                    if (w.P()) {
                        w.Y(-1084573925, i20, -1, "androidx.compose.material.Button (Button.kt:105)");
                    }
                    if (mVar6 == null) {
                        mVar7.s(497772480);
                        objN2 = mVar7.N();
                        if (objN2 == m.INSTANCE.a()) {
                            objN2 = l.a();
                            mVar7.G(objN2);
                        }
                        mVar8 = (f0.m) objN2;
                        mVar7.q();
                    } else {
                        mVar7.s(1401529847);
                        mVar7.q();
                        mVar8 = mVar6;
                    }
                    i21 = i20 >> 6;
                    int i210 = (i21 & 14) | ((i20 >> 18) & 112);
                    v4<i0> v4VarContentColor7 = e0VarA.contentColor(z10, mVar7, i210);
                    objN = mVar7.N();
                    if (objN == m.INSTANCE.a()) {
                        objN = new Function1() { // from class: c1.h0
                            public final Object invoke(Object obj) {
                                return C0300j0.e((g0) obj);
                            }
                        };
                        mVar7.G(objN);
                    }
                    e eVarF7 = u.f(eVar2, false, (Function1) objN, 1, null);
                    long value7 = e0VarA.backgroundColor(z10, mVar7, i210).getValue().getValue();
                    long jQ7 = i0.q(d(v4VarContentColor7), 1.0f, 0.0f, 0.0f, 0.0f, 14, null);
                    if (g0VarB == null) {
                        mVar7.s(498179137);
                        mVar7.q();
                        v4VarA = null;
                    } else {
                        mVar7.s(1401543616);
                        v4VarA = g0VarB.a(z10, mVar8, mVar7, i21 & 910);
                        mVar7.q();
                    }
                    if (v4VarA != null) {
                        fH = v4VarA.getValue().getValue();
                    } else {
                        fH = x3.h.h(0);
                    }
                    e eVar11 = eVar2;
                    m mVar15 = mVar7;
                    v7.d(function0, eVarF7, z10, x1Var3, value7, jQ7, borderStroke4, fH, mVar8, v.e(-20345758, true, new a(v4VarContentColor7, s2VarC, function3), mVar7, 54), mVar15, (i20 & 14) | 805306368 | (i20 & 896) | (i21 & 7168) | (i20 & 3670016), 0);
                    mVar4 = mVar15;
                    if (w.P()) {
                        w.X();
                    }
                    g0 g0Var9 = g0VarB;
                    s2Var2 = s2VarC;
                    g0Var2 = g0Var9;
                    e0Var2 = e0VarA;
                    z8 = z10;
                    x1Var2 = x1Var3;
                    borderStroke2 = borderStroke4;
                    eVar3 = eVar11;
                    mVar5 = mVar6;
                } else {
                    mVar4 = mVarA;
                    mVar4.n();
                    x1Var2 = x1Var;
                    borderStroke2 = borderStroke;
                    eVar3 = eVar2;
                    z8 = z6;
                    mVar5 = mVar3;
                    g0Var2 = g0VarB;
                    e0Var2 = e0Var;
                    s2Var2 = s2Var;
                }
                w3VarC = mVar4.C();
                if (w3VarC != null) {
                    w3VarC.a(new Function2() { // from class: c1.i0
                        public final Object invoke(Object obj, Object obj2) {
                            return C0300j0.f(function0, eVar3, z8, mVar5, g0Var2, x1Var2, borderStroke2, e0Var2, s2Var2, function3, i6, i7, (m) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i8 |= 100663296;
            if ((i7 & 512) != 0) {
                i8 |= 805306368;
            } else if ((i6 & 805306368) == 0) {
                if (mVarA.P(function3)) {
                    i17 = 536870912;
                } else {
                    i17 = 268435456;
                }
                i8 |= i17;
            }
            i18 = i8;
            if ((306783379 & i18) != 306783378) {
                z7 = true;
            } else {
                z7 = false;
            }
            if (mVarA.e(z7, i18 & 1)) {
                mVarA.Q();
                if ((i6 & 1) != 0) {
                    if (i22 != 0) {
                        eVar4 = e.INSTANCE;
                    } else {
                        eVar4 = eVar2;
                    }
                    if (i9 != 0) {
                        z9 = true;
                    } else {
                        z9 = z6;
                    }
                    if (i11 != 0) {
                        mVar6 = null;
                    } else {
                        mVar6 = mVar3;
                    }
                    if ((i7 & 16) != 0) {
                        i19 = i18 & (-57345);
                        g0VarB = f0.f8947a.b(0.0f, 0.0f, 0.0f, 0.0f, 0.0f, mVarA, 196608, 31);
                    } else {
                        i19 = i18;
                    }
                    if ((i7 & 32) != 0) {
                        small = z3.f10204a.b(mVarA, 6).getSmall();
                        i19 &= -458753;
                    } else {
                        small = x1Var;
                    }
                    if (i13 != 0) {
                        borderStroke3 = null;
                    } else {
                        borderStroke3 = borderStroke;
                    }
                    if ((i7 & 128) != 0) {
                        e0VarA = f0.f8947a.a(0L, 0L, 0L, 0L, mVarA, 24576, 15);
                        mVar7 = mVarA;
                        i19 &= -29360129;
                    } else {
                        mVar7 = mVarA;
                        e0VarA = e0Var;
                    }
                    if (i15 != 0) {
                        s2VarC = f0.f8947a.c();
                    } else {
                        s2VarC = s2Var;
                    }
                    x1Var3 = small;
                    borderStroke4 = borderStroke3;
                    z10 = z9;
                    eVar2 = eVar4;
                    i20 = i19;
                } else {
                    if (i22 != 0) {
                        eVar4 = e.INSTANCE;
                    } else {
                        eVar4 = eVar2;
                    }
                    if (i9 != 0) {
                        z9 = true;
                    } else {
                        z9 = z6;
                    }
                    if (i11 != 0) {
                        mVar6 = null;
                    } else {
                        mVar6 = mVar3;
                    }
                    if ((i7 & 16) != 0) {
                        i19 = i18 & (-57345);
                        g0VarB = f0.f8947a.b(0.0f, 0.0f, 0.0f, 0.0f, 0.0f, mVarA, 196608, 31);
                    } else {
                        i19 = i18;
                    }
                    if ((i7 & 32) != 0) {
                        small = z3.f10204a.b(mVarA, 6).getSmall();
                        i19 &= -458753;
                    } else {
                        small = x1Var;
                    }
                    if (i13 != 0) {
                        borderStroke3 = null;
                    } else {
                        borderStroke3 = borderStroke;
                    }
                    if ((i7 & 128) != 0) {
                        e0VarA = f0.f8947a.a(0L, 0L, 0L, 0L, mVarA, 24576, 15);
                        mVar7 = mVarA;
                        i19 &= -29360129;
                    } else {
                        mVar7 = mVarA;
                        e0VarA = e0Var;
                    }
                    if (i15 != 0) {
                        s2VarC = f0.f8947a.c();
                    } else {
                        s2VarC = s2Var;
                    }
                    x1Var3 = small;
                    borderStroke4 = borderStroke3;
                    z10 = z9;
                    eVar2 = eVar4;
                    i20 = i19;
                }
                mVar7.H();
                if (w.P()) {
                    w.Y(-1084573925, i20, -1, "androidx.compose.material.Button (Button.kt:105)");
                }
                if (mVar6 == null) {
                    mVar7.s(497772480);
                    objN2 = mVar7.N();
                    if (objN2 == m.INSTANCE.a()) {
                        objN2 = l.a();
                        mVar7.G(objN2);
                    }
                    mVar8 = (f0.m) objN2;
                    mVar7.q();
                } else {
                    mVar7.s(1401529847);
                    mVar7.q();
                    mVar8 = mVar6;
                }
                i21 = i20 >> 6;
                int i211 = (i21 & 14) | ((i20 >> 18) & 112);
                v4<i0> v4VarContentColor8 = e0VarA.contentColor(z10, mVar7, i211);
                objN = mVar7.N();
                if (objN == m.INSTANCE.a()) {
                    objN = new Function1() { // from class: c1.h0
                        public final Object invoke(Object obj) {
                            return C0300j0.e((g0) obj);
                        }
                    };
                    mVar7.G(objN);
                }
                e eVarF8 = u.f(eVar2, false, (Function1) objN, 1, null);
                long value8 = e0VarA.backgroundColor(z10, mVar7, i211).getValue().getValue();
                long jQ8 = i0.q(d(v4VarContentColor8), 1.0f, 0.0f, 0.0f, 0.0f, 14, null);
                if (g0VarB == null) {
                    mVar7.s(498179137);
                    mVar7.q();
                    v4VarA = null;
                } else {
                    mVar7.s(1401543616);
                    v4VarA = g0VarB.a(z10, mVar8, mVar7, i21 & 910);
                    mVar7.q();
                }
                if (v4VarA != null) {
                    fH = v4VarA.getValue().getValue();
                } else {
                    fH = x3.h.h(0);
                }
                e eVar12 = eVar2;
                m mVar16 = mVar7;
                v7.d(function0, eVarF8, z10, x1Var3, value8, jQ8, borderStroke4, fH, mVar8, v.e(-20345758, true, new a(v4VarContentColor8, s2VarC, function3), mVar7, 54), mVar16, (i20 & 14) | 805306368 | (i20 & 896) | (i21 & 7168) | (i20 & 3670016), 0);
                mVar4 = mVar16;
                if (w.P()) {
                    w.X();
                }
                g0 g0Var10 = g0VarB;
                s2Var2 = s2VarC;
                g0Var2 = g0Var10;
                e0Var2 = e0VarA;
                z8 = z10;
                x1Var2 = x1Var3;
                borderStroke2 = borderStroke4;
                eVar3 = eVar12;
                mVar5 = mVar6;
            } else {
                mVar4 = mVarA;
                mVar4.n();
                x1Var2 = x1Var;
                borderStroke2 = borderStroke;
                eVar3 = eVar2;
                z8 = z6;
                mVar5 = mVar3;
                g0Var2 = g0VarB;
                e0Var2 = e0Var;
                s2Var2 = s2Var;
            }
            w3VarC = mVar4.C();
            if (w3VarC != null) {
                w3VarC.a(new Function2() { // from class: c1.i0
                    public final Object invoke(Object obj, Object obj2) {
                        return C0300j0.f(function0, eVar3, z8, mVar5, g0Var2, x1Var2, borderStroke2, e0Var2, s2Var2, function3, i6, i7, (m) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i8 |= 48;
        eVar2 = eVar;
        i9 = i7 & 4;
        if (i9 != 0) {
            if ((i6 & 384) == 0) {
                z6 = z5;
                if (mVarA.t(z6)) {
                    i10 = 256;
                } else {
                    i10 = 128;
                }
                i8 |= i10;
            }
            i11 = i7 & 8;
            if (i11 != 0) {
                if ((i6 & 3072) == 0) {
                    mVar3 = mVar;
                    if (mVarA.changed(mVar3)) {
                        i12 = 2048;
                    } else {
                        i12 = 1024;
                    }
                    i8 |= i12;
                }
                if ((i6 & 24576) == 0) {
                    if ((i7 & 16) == 0) {
                        g0VarB = g0Var;
                        if (mVarA.changed(g0VarB)) {
                        }
                        i8 |= i23;
                    } else {
                        g0VarB = g0Var;
                    }
                    i8 |= i23;
                } else {
                    g0VarB = g0Var;
                }
                if ((196608 & i6) != 0) {
                    i8 |= ((i7 & 32) == 0 || !mVarA.changed(x1Var)) ? 65536 : 131072;
                }
                i13 = i7 & 64;
                if (i13 != 0) {
                    i8 |= 1572864;
                } else if ((i6 & 1572864) == 0) {
                    if (mVarA.changed(borderStroke)) {
                        i14 = 1048576;
                    } else {
                        i14 = 524288;
                    }
                    i8 |= i14;
                }
                if ((i6 & 12582912) != 0) {
                    i8 |= ((i7 & 128) == 0 || !mVarA.changed(e0Var)) ? 4194304 : 8388608;
                }
                i15 = i7 & 256;
                if (i15 != 0) {
                    if ((i6 & 100663296) == 0) {
                        if (mVarA.changed(s2Var)) {
                            i16 = 67108864;
                        } else {
                            i16 = 33554432;
                        }
                        i8 |= i16;
                    }
                    if ((i7 & 512) != 0) {
                        i8 |= 805306368;
                    } else if ((i6 & 805306368) == 0) {
                        if (mVarA.P(function3)) {
                            i17 = 536870912;
                        } else {
                            i17 = 268435456;
                        }
                        i8 |= i17;
                    }
                    i18 = i8;
                    if ((306783379 & i18) != 306783378) {
                        z7 = true;
                    } else {
                        z7 = false;
                    }
                    if (mVarA.e(z7, i18 & 1)) {
                        mVarA.Q();
                        if ((i6 & 1) != 0) {
                            if (i22 != 0) {
                                eVar4 = e.INSTANCE;
                            } else {
                                eVar4 = eVar2;
                            }
                            if (i9 != 0) {
                                z9 = true;
                            } else {
                                z9 = z6;
                            }
                            if (i11 != 0) {
                                mVar6 = null;
                            } else {
                                mVar6 = mVar3;
                            }
                            if ((i7 & 16) != 0) {
                                i19 = i18 & (-57345);
                                g0VarB = f0.f8947a.b(0.0f, 0.0f, 0.0f, 0.0f, 0.0f, mVarA, 196608, 31);
                            } else {
                                i19 = i18;
                            }
                            if ((i7 & 32) != 0) {
                                small = z3.f10204a.b(mVarA, 6).getSmall();
                                i19 &= -458753;
                            } else {
                                small = x1Var;
                            }
                            if (i13 != 0) {
                                borderStroke3 = null;
                            } else {
                                borderStroke3 = borderStroke;
                            }
                            if ((i7 & 128) != 0) {
                                e0VarA = f0.f8947a.a(0L, 0L, 0L, 0L, mVarA, 24576, 15);
                                mVar7 = mVarA;
                                i19 &= -29360129;
                            } else {
                                mVar7 = mVarA;
                                e0VarA = e0Var;
                            }
                            if (i15 != 0) {
                                s2VarC = f0.f8947a.c();
                            } else {
                                s2VarC = s2Var;
                            }
                            x1Var3 = small;
                            borderStroke4 = borderStroke3;
                            z10 = z9;
                            eVar2 = eVar4;
                            i20 = i19;
                        } else {
                            if (i22 != 0) {
                                eVar4 = e.INSTANCE;
                            } else {
                                eVar4 = eVar2;
                            }
                            if (i9 != 0) {
                                z9 = true;
                            } else {
                                z9 = z6;
                            }
                            if (i11 != 0) {
                                mVar6 = null;
                            } else {
                                mVar6 = mVar3;
                            }
                            if ((i7 & 16) != 0) {
                                i19 = i18 & (-57345);
                                g0VarB = f0.f8947a.b(0.0f, 0.0f, 0.0f, 0.0f, 0.0f, mVarA, 196608, 31);
                            } else {
                                i19 = i18;
                            }
                            if ((i7 & 32) != 0) {
                                small = z3.f10204a.b(mVarA, 6).getSmall();
                                i19 &= -458753;
                            } else {
                                small = x1Var;
                            }
                            if (i13 != 0) {
                                borderStroke3 = null;
                            } else {
                                borderStroke3 = borderStroke;
                            }
                            if ((i7 & 128) != 0) {
                                e0VarA = f0.f8947a.a(0L, 0L, 0L, 0L, mVarA, 24576, 15);
                                mVar7 = mVarA;
                                i19 &= -29360129;
                            } else {
                                mVar7 = mVarA;
                                e0VarA = e0Var;
                            }
                            if (i15 != 0) {
                                s2VarC = f0.f8947a.c();
                            } else {
                                s2VarC = s2Var;
                            }
                            x1Var3 = small;
                            borderStroke4 = borderStroke3;
                            z10 = z9;
                            eVar2 = eVar4;
                            i20 = i19;
                        }
                        mVar7.H();
                        if (w.P()) {
                            w.Y(-1084573925, i20, -1, "androidx.compose.material.Button (Button.kt:105)");
                        }
                        if (mVar6 == null) {
                            mVar7.s(497772480);
                            objN2 = mVar7.N();
                            if (objN2 == m.INSTANCE.a()) {
                                objN2 = l.a();
                                mVar7.G(objN2);
                            }
                            mVar8 = (f0.m) objN2;
                            mVar7.q();
                        } else {
                            mVar7.s(1401529847);
                            mVar7.q();
                            mVar8 = mVar6;
                        }
                        i21 = i20 >> 6;
                        int i212 = (i21 & 14) | ((i20 >> 18) & 112);
                        v4<i0> v4VarContentColor9 = e0VarA.contentColor(z10, mVar7, i212);
                        objN = mVar7.N();
                        if (objN == m.INSTANCE.a()) {
                            objN = new Function1() { // from class: c1.h0
                                public final Object invoke(Object obj) {
                                    return C0300j0.e((g0) obj);
                                }
                            };
                            mVar7.G(objN);
                        }
                        e eVarF9 = u.f(eVar2, false, (Function1) objN, 1, null);
                        long value9 = e0VarA.backgroundColor(z10, mVar7, i212).getValue().getValue();
                        long jQ9 = i0.q(d(v4VarContentColor9), 1.0f, 0.0f, 0.0f, 0.0f, 14, null);
                        if (g0VarB == null) {
                            mVar7.s(498179137);
                            mVar7.q();
                            v4VarA = null;
                        } else {
                            mVar7.s(1401543616);
                            v4VarA = g0VarB.a(z10, mVar8, mVar7, i21 & 910);
                            mVar7.q();
                        }
                        if (v4VarA != null) {
                            fH = v4VarA.getValue().getValue();
                        } else {
                            fH = x3.h.h(0);
                        }
                        e eVar13 = eVar2;
                        m mVar17 = mVar7;
                        v7.d(function0, eVarF9, z10, x1Var3, value9, jQ9, borderStroke4, fH, mVar8, v.e(-20345758, true, new a(v4VarContentColor9, s2VarC, function3), mVar7, 54), mVar17, (i20 & 14) | 805306368 | (i20 & 896) | (i21 & 7168) | (i20 & 3670016), 0);
                        mVar4 = mVar17;
                        if (w.P()) {
                            w.X();
                        }
                        g0 g0Var11 = g0VarB;
                        s2Var2 = s2VarC;
                        g0Var2 = g0Var11;
                        e0Var2 = e0VarA;
                        z8 = z10;
                        x1Var2 = x1Var3;
                        borderStroke2 = borderStroke4;
                        eVar3 = eVar13;
                        mVar5 = mVar6;
                    } else {
                        mVar4 = mVarA;
                        mVar4.n();
                        x1Var2 = x1Var;
                        borderStroke2 = borderStroke;
                        eVar3 = eVar2;
                        z8 = z6;
                        mVar5 = mVar3;
                        g0Var2 = g0VarB;
                        e0Var2 = e0Var;
                        s2Var2 = s2Var;
                    }
                    w3VarC = mVar4.C();
                    if (w3VarC != null) {
                        w3VarC.a(new Function2() { // from class: c1.i0
                            public final Object invoke(Object obj, Object obj2) {
                                return C0300j0.f(function0, eVar3, z8, mVar5, g0Var2, x1Var2, borderStroke2, e0Var2, s2Var2, function3, i6, i7, (m) obj, ((Integer) obj2).intValue());
                            }
                        });
                    }
                }
                i8 |= 100663296;
                if ((i7 & 512) != 0) {
                    i8 |= 805306368;
                } else if ((i6 & 805306368) == 0) {
                    if (mVarA.P(function3)) {
                        i17 = 536870912;
                    } else {
                        i17 = 268435456;
                    }
                    i8 |= i17;
                }
                i18 = i8;
                if ((306783379 & i18) != 306783378) {
                    z7 = true;
                } else {
                    z7 = false;
                }
                if (mVarA.e(z7, i18 & 1)) {
                    mVarA.Q();
                    if ((i6 & 1) != 0) {
                        if (i22 != 0) {
                            eVar4 = e.INSTANCE;
                        } else {
                            eVar4 = eVar2;
                        }
                        if (i9 != 0) {
                            z9 = true;
                        } else {
                            z9 = z6;
                        }
                        if (i11 != 0) {
                            mVar6 = null;
                        } else {
                            mVar6 = mVar3;
                        }
                        if ((i7 & 16) != 0) {
                            i19 = i18 & (-57345);
                            g0VarB = f0.f8947a.b(0.0f, 0.0f, 0.0f, 0.0f, 0.0f, mVarA, 196608, 31);
                        } else {
                            i19 = i18;
                        }
                        if ((i7 & 32) != 0) {
                            small = z3.f10204a.b(mVarA, 6).getSmall();
                            i19 &= -458753;
                        } else {
                            small = x1Var;
                        }
                        if (i13 != 0) {
                            borderStroke3 = null;
                        } else {
                            borderStroke3 = borderStroke;
                        }
                        if ((i7 & 128) != 0) {
                            e0VarA = f0.f8947a.a(0L, 0L, 0L, 0L, mVarA, 24576, 15);
                            mVar7 = mVarA;
                            i19 &= -29360129;
                        } else {
                            mVar7 = mVarA;
                            e0VarA = e0Var;
                        }
                        if (i15 != 0) {
                            s2VarC = f0.f8947a.c();
                        } else {
                            s2VarC = s2Var;
                        }
                        x1Var3 = small;
                        borderStroke4 = borderStroke3;
                        z10 = z9;
                        eVar2 = eVar4;
                        i20 = i19;
                    } else {
                        if (i22 != 0) {
                            eVar4 = e.INSTANCE;
                        } else {
                            eVar4 = eVar2;
                        }
                        if (i9 != 0) {
                            z9 = true;
                        } else {
                            z9 = z6;
                        }
                        if (i11 != 0) {
                            mVar6 = null;
                        } else {
                            mVar6 = mVar3;
                        }
                        if ((i7 & 16) != 0) {
                            i19 = i18 & (-57345);
                            g0VarB = f0.f8947a.b(0.0f, 0.0f, 0.0f, 0.0f, 0.0f, mVarA, 196608, 31);
                        } else {
                            i19 = i18;
                        }
                        if ((i7 & 32) != 0) {
                            small = z3.f10204a.b(mVarA, 6).getSmall();
                            i19 &= -458753;
                        } else {
                            small = x1Var;
                        }
                        if (i13 != 0) {
                            borderStroke3 = null;
                        } else {
                            borderStroke3 = borderStroke;
                        }
                        if ((i7 & 128) != 0) {
                            e0VarA = f0.f8947a.a(0L, 0L, 0L, 0L, mVarA, 24576, 15);
                            mVar7 = mVarA;
                            i19 &= -29360129;
                        } else {
                            mVar7 = mVarA;
                            e0VarA = e0Var;
                        }
                        if (i15 != 0) {
                            s2VarC = f0.f8947a.c();
                        } else {
                            s2VarC = s2Var;
                        }
                        x1Var3 = small;
                        borderStroke4 = borderStroke3;
                        z10 = z9;
                        eVar2 = eVar4;
                        i20 = i19;
                    }
                    mVar7.H();
                    if (w.P()) {
                        w.Y(-1084573925, i20, -1, "androidx.compose.material.Button (Button.kt:105)");
                    }
                    if (mVar6 == null) {
                        mVar7.s(497772480);
                        objN2 = mVar7.N();
                        if (objN2 == m.INSTANCE.a()) {
                            objN2 = l.a();
                            mVar7.G(objN2);
                        }
                        mVar8 = (f0.m) objN2;
                        mVar7.q();
                    } else {
                        mVar7.s(1401529847);
                        mVar7.q();
                        mVar8 = mVar6;
                    }
                    i21 = i20 >> 6;
                    int i213 = (i21 & 14) | ((i20 >> 18) & 112);
                    v4<i0> v4VarContentColor10 = e0VarA.contentColor(z10, mVar7, i213);
                    objN = mVar7.N();
                    if (objN == m.INSTANCE.a()) {
                        objN = new Function1() { // from class: c1.h0
                            public final Object invoke(Object obj) {
                                return C0300j0.e((g0) obj);
                            }
                        };
                        mVar7.G(objN);
                    }
                    e eVarF10 = u.f(eVar2, false, (Function1) objN, 1, null);
                    long value10 = e0VarA.backgroundColor(z10, mVar7, i213).getValue().getValue();
                    long jQ10 = i0.q(d(v4VarContentColor10), 1.0f, 0.0f, 0.0f, 0.0f, 14, null);
                    if (g0VarB == null) {
                        mVar7.s(498179137);
                        mVar7.q();
                        v4VarA = null;
                    } else {
                        mVar7.s(1401543616);
                        v4VarA = g0VarB.a(z10, mVar8, mVar7, i21 & 910);
                        mVar7.q();
                    }
                    if (v4VarA != null) {
                        fH = v4VarA.getValue().getValue();
                    } else {
                        fH = x3.h.h(0);
                    }
                    e eVar14 = eVar2;
                    m mVar18 = mVar7;
                    v7.d(function0, eVarF10, z10, x1Var3, value10, jQ10, borderStroke4, fH, mVar8, v.e(-20345758, true, new a(v4VarContentColor10, s2VarC, function3), mVar7, 54), mVar18, (i20 & 14) | 805306368 | (i20 & 896) | (i21 & 7168) | (i20 & 3670016), 0);
                    mVar4 = mVar18;
                    if (w.P()) {
                        w.X();
                    }
                    g0 g0Var12 = g0VarB;
                    s2Var2 = s2VarC;
                    g0Var2 = g0Var12;
                    e0Var2 = e0VarA;
                    z8 = z10;
                    x1Var2 = x1Var3;
                    borderStroke2 = borderStroke4;
                    eVar3 = eVar14;
                    mVar5 = mVar6;
                } else {
                    mVar4 = mVarA;
                    mVar4.n();
                    x1Var2 = x1Var;
                    borderStroke2 = borderStroke;
                    eVar3 = eVar2;
                    z8 = z6;
                    mVar5 = mVar3;
                    g0Var2 = g0VarB;
                    e0Var2 = e0Var;
                    s2Var2 = s2Var;
                }
                w3VarC = mVar4.C();
                if (w3VarC != null) {
                    w3VarC.a(new Function2() { // from class: c1.i0
                        public final Object invoke(Object obj, Object obj2) {
                            return C0300j0.f(function0, eVar3, z8, mVar5, g0Var2, x1Var2, borderStroke2, e0Var2, s2Var2, function3, i6, i7, (m) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i8 |= 3072;
            mVar3 = mVar;
            if ((i6 & 24576) == 0) {
                if ((i7 & 16) == 0) {
                    g0VarB = g0Var;
                    if (mVarA.changed(g0VarB)) {
                    }
                    i8 |= i23;
                } else {
                    g0VarB = g0Var;
                }
                i8 |= i23;
            } else {
                g0VarB = g0Var;
            }
            if ((196608 & i6) != 0) {
                i8 |= ((i7 & 32) == 0 || !mVarA.changed(x1Var)) ? 65536 : 131072;
            }
            i13 = i7 & 64;
            if (i13 != 0) {
                i8 |= 1572864;
            } else if ((i6 & 1572864) == 0) {
                if (mVarA.changed(borderStroke)) {
                    i14 = 1048576;
                } else {
                    i14 = 524288;
                }
                i8 |= i14;
            }
            if ((i6 & 12582912) != 0) {
                i8 |= ((i7 & 128) == 0 || !mVarA.changed(e0Var)) ? 4194304 : 8388608;
            }
            i15 = i7 & 256;
            if (i15 != 0) {
                if ((i6 & 100663296) == 0) {
                    if (mVarA.changed(s2Var)) {
                        i16 = 67108864;
                    } else {
                        i16 = 33554432;
                    }
                    i8 |= i16;
                }
                if ((i7 & 512) != 0) {
                    i8 |= 805306368;
                } else if ((i6 & 805306368) == 0) {
                    if (mVarA.P(function3)) {
                        i17 = 536870912;
                    } else {
                        i17 = 268435456;
                    }
                    i8 |= i17;
                }
                i18 = i8;
                if ((306783379 & i18) != 306783378) {
                    z7 = true;
                } else {
                    z7 = false;
                }
                if (mVarA.e(z7, i18 & 1)) {
                    mVarA.Q();
                    if ((i6 & 1) != 0) {
                        if (i22 != 0) {
                            eVar4 = e.INSTANCE;
                        } else {
                            eVar4 = eVar2;
                        }
                        if (i9 != 0) {
                            z9 = true;
                        } else {
                            z9 = z6;
                        }
                        if (i11 != 0) {
                            mVar6 = null;
                        } else {
                            mVar6 = mVar3;
                        }
                        if ((i7 & 16) != 0) {
                            i19 = i18 & (-57345);
                            g0VarB = f0.f8947a.b(0.0f, 0.0f, 0.0f, 0.0f, 0.0f, mVarA, 196608, 31);
                        } else {
                            i19 = i18;
                        }
                        if ((i7 & 32) != 0) {
                            small = z3.f10204a.b(mVarA, 6).getSmall();
                            i19 &= -458753;
                        } else {
                            small = x1Var;
                        }
                        if (i13 != 0) {
                            borderStroke3 = null;
                        } else {
                            borderStroke3 = borderStroke;
                        }
                        if ((i7 & 128) != 0) {
                            e0VarA = f0.f8947a.a(0L, 0L, 0L, 0L, mVarA, 24576, 15);
                            mVar7 = mVarA;
                            i19 &= -29360129;
                        } else {
                            mVar7 = mVarA;
                            e0VarA = e0Var;
                        }
                        if (i15 != 0) {
                            s2VarC = f0.f8947a.c();
                        } else {
                            s2VarC = s2Var;
                        }
                        x1Var3 = small;
                        borderStroke4 = borderStroke3;
                        z10 = z9;
                        eVar2 = eVar4;
                        i20 = i19;
                    } else {
                        if (i22 != 0) {
                            eVar4 = e.INSTANCE;
                        } else {
                            eVar4 = eVar2;
                        }
                        if (i9 != 0) {
                            z9 = true;
                        } else {
                            z9 = z6;
                        }
                        if (i11 != 0) {
                            mVar6 = null;
                        } else {
                            mVar6 = mVar3;
                        }
                        if ((i7 & 16) != 0) {
                            i19 = i18 & (-57345);
                            g0VarB = f0.f8947a.b(0.0f, 0.0f, 0.0f, 0.0f, 0.0f, mVarA, 196608, 31);
                        } else {
                            i19 = i18;
                        }
                        if ((i7 & 32) != 0) {
                            small = z3.f10204a.b(mVarA, 6).getSmall();
                            i19 &= -458753;
                        } else {
                            small = x1Var;
                        }
                        if (i13 != 0) {
                            borderStroke3 = null;
                        } else {
                            borderStroke3 = borderStroke;
                        }
                        if ((i7 & 128) != 0) {
                            e0VarA = f0.f8947a.a(0L, 0L, 0L, 0L, mVarA, 24576, 15);
                            mVar7 = mVarA;
                            i19 &= -29360129;
                        } else {
                            mVar7 = mVarA;
                            e0VarA = e0Var;
                        }
                        if (i15 != 0) {
                            s2VarC = f0.f8947a.c();
                        } else {
                            s2VarC = s2Var;
                        }
                        x1Var3 = small;
                        borderStroke4 = borderStroke3;
                        z10 = z9;
                        eVar2 = eVar4;
                        i20 = i19;
                    }
                    mVar7.H();
                    if (w.P()) {
                        w.Y(-1084573925, i20, -1, "androidx.compose.material.Button (Button.kt:105)");
                    }
                    if (mVar6 == null) {
                        mVar7.s(497772480);
                        objN2 = mVar7.N();
                        if (objN2 == m.INSTANCE.a()) {
                            objN2 = l.a();
                            mVar7.G(objN2);
                        }
                        mVar8 = (f0.m) objN2;
                        mVar7.q();
                    } else {
                        mVar7.s(1401529847);
                        mVar7.q();
                        mVar8 = mVar6;
                    }
                    i21 = i20 >> 6;
                    int i214 = (i21 & 14) | ((i20 >> 18) & 112);
                    v4<i0> v4VarContentColor11 = e0VarA.contentColor(z10, mVar7, i214);
                    objN = mVar7.N();
                    if (objN == m.INSTANCE.a()) {
                        objN = new Function1() { // from class: c1.h0
                            public final Object invoke(Object obj) {
                                return C0300j0.e((g0) obj);
                            }
                        };
                        mVar7.G(objN);
                    }
                    e eVarF11 = u.f(eVar2, false, (Function1) objN, 1, null);
                    long value11 = e0VarA.backgroundColor(z10, mVar7, i214).getValue().getValue();
                    long jQ11 = i0.q(d(v4VarContentColor11), 1.0f, 0.0f, 0.0f, 0.0f, 14, null);
                    if (g0VarB == null) {
                        mVar7.s(498179137);
                        mVar7.q();
                        v4VarA = null;
                    } else {
                        mVar7.s(1401543616);
                        v4VarA = g0VarB.a(z10, mVar8, mVar7, i21 & 910);
                        mVar7.q();
                    }
                    if (v4VarA != null) {
                        fH = v4VarA.getValue().getValue();
                    } else {
                        fH = x3.h.h(0);
                    }
                    e eVar15 = eVar2;
                    m mVar19 = mVar7;
                    v7.d(function0, eVarF11, z10, x1Var3, value11, jQ11, borderStroke4, fH, mVar8, v.e(-20345758, true, new a(v4VarContentColor11, s2VarC, function3), mVar7, 54), mVar19, (i20 & 14) | 805306368 | (i20 & 896) | (i21 & 7168) | (i20 & 3670016), 0);
                    mVar4 = mVar19;
                    if (w.P()) {
                        w.X();
                    }
                    g0 g0Var13 = g0VarB;
                    s2Var2 = s2VarC;
                    g0Var2 = g0Var13;
                    e0Var2 = e0VarA;
                    z8 = z10;
                    x1Var2 = x1Var3;
                    borderStroke2 = borderStroke4;
                    eVar3 = eVar15;
                    mVar5 = mVar6;
                } else {
                    mVar4 = mVarA;
                    mVar4.n();
                    x1Var2 = x1Var;
                    borderStroke2 = borderStroke;
                    eVar3 = eVar2;
                    z8 = z6;
                    mVar5 = mVar3;
                    g0Var2 = g0VarB;
                    e0Var2 = e0Var;
                    s2Var2 = s2Var;
                }
                w3VarC = mVar4.C();
                if (w3VarC != null) {
                    w3VarC.a(new Function2() { // from class: c1.i0
                        public final Object invoke(Object obj, Object obj2) {
                            return C0300j0.f(function0, eVar3, z8, mVar5, g0Var2, x1Var2, borderStroke2, e0Var2, s2Var2, function3, i6, i7, (m) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i8 |= 100663296;
            if ((i7 & 512) != 0) {
                i8 |= 805306368;
            } else if ((i6 & 805306368) == 0) {
                if (mVarA.P(function3)) {
                    i17 = 536870912;
                } else {
                    i17 = 268435456;
                }
                i8 |= i17;
            }
            i18 = i8;
            if ((306783379 & i18) != 306783378) {
                z7 = true;
            } else {
                z7 = false;
            }
            if (mVarA.e(z7, i18 & 1)) {
                mVarA.Q();
                if ((i6 & 1) != 0) {
                    if (i22 != 0) {
                        eVar4 = e.INSTANCE;
                    } else {
                        eVar4 = eVar2;
                    }
                    if (i9 != 0) {
                        z9 = true;
                    } else {
                        z9 = z6;
                    }
                    if (i11 != 0) {
                        mVar6 = null;
                    } else {
                        mVar6 = mVar3;
                    }
                    if ((i7 & 16) != 0) {
                        i19 = i18 & (-57345);
                        g0VarB = f0.f8947a.b(0.0f, 0.0f, 0.0f, 0.0f, 0.0f, mVarA, 196608, 31);
                    } else {
                        i19 = i18;
                    }
                    if ((i7 & 32) != 0) {
                        small = z3.f10204a.b(mVarA, 6).getSmall();
                        i19 &= -458753;
                    } else {
                        small = x1Var;
                    }
                    if (i13 != 0) {
                        borderStroke3 = null;
                    } else {
                        borderStroke3 = borderStroke;
                    }
                    if ((i7 & 128) != 0) {
                        e0VarA = f0.f8947a.a(0L, 0L, 0L, 0L, mVarA, 24576, 15);
                        mVar7 = mVarA;
                        i19 &= -29360129;
                    } else {
                        mVar7 = mVarA;
                        e0VarA = e0Var;
                    }
                    if (i15 != 0) {
                        s2VarC = f0.f8947a.c();
                    } else {
                        s2VarC = s2Var;
                    }
                    x1Var3 = small;
                    borderStroke4 = borderStroke3;
                    z10 = z9;
                    eVar2 = eVar4;
                    i20 = i19;
                } else {
                    if (i22 != 0) {
                        eVar4 = e.INSTANCE;
                    } else {
                        eVar4 = eVar2;
                    }
                    if (i9 != 0) {
                        z9 = true;
                    } else {
                        z9 = z6;
                    }
                    if (i11 != 0) {
                        mVar6 = null;
                    } else {
                        mVar6 = mVar3;
                    }
                    if ((i7 & 16) != 0) {
                        i19 = i18 & (-57345);
                        g0VarB = f0.f8947a.b(0.0f, 0.0f, 0.0f, 0.0f, 0.0f, mVarA, 196608, 31);
                    } else {
                        i19 = i18;
                    }
                    if ((i7 & 32) != 0) {
                        small = z3.f10204a.b(mVarA, 6).getSmall();
                        i19 &= -458753;
                    } else {
                        small = x1Var;
                    }
                    if (i13 != 0) {
                        borderStroke3 = null;
                    } else {
                        borderStroke3 = borderStroke;
                    }
                    if ((i7 & 128) != 0) {
                        e0VarA = f0.f8947a.a(0L, 0L, 0L, 0L, mVarA, 24576, 15);
                        mVar7 = mVarA;
                        i19 &= -29360129;
                    } else {
                        mVar7 = mVarA;
                        e0VarA = e0Var;
                    }
                    if (i15 != 0) {
                        s2VarC = f0.f8947a.c();
                    } else {
                        s2VarC = s2Var;
                    }
                    x1Var3 = small;
                    borderStroke4 = borderStroke3;
                    z10 = z9;
                    eVar2 = eVar4;
                    i20 = i19;
                }
                mVar7.H();
                if (w.P()) {
                    w.Y(-1084573925, i20, -1, "androidx.compose.material.Button (Button.kt:105)");
                }
                if (mVar6 == null) {
                    mVar7.s(497772480);
                    objN2 = mVar7.N();
                    if (objN2 == m.INSTANCE.a()) {
                        objN2 = l.a();
                        mVar7.G(objN2);
                    }
                    mVar8 = (f0.m) objN2;
                    mVar7.q();
                } else {
                    mVar7.s(1401529847);
                    mVar7.q();
                    mVar8 = mVar6;
                }
                i21 = i20 >> 6;
                int i215 = (i21 & 14) | ((i20 >> 18) & 112);
                v4<i0> v4VarContentColor12 = e0VarA.contentColor(z10, mVar7, i215);
                objN = mVar7.N();
                if (objN == m.INSTANCE.a()) {
                    objN = new Function1() { // from class: c1.h0
                        public final Object invoke(Object obj) {
                            return C0300j0.e((g0) obj);
                        }
                    };
                    mVar7.G(objN);
                }
                e eVarF12 = u.f(eVar2, false, (Function1) objN, 1, null);
                long value12 = e0VarA.backgroundColor(z10, mVar7, i215).getValue().getValue();
                long jQ12 = i0.q(d(v4VarContentColor12), 1.0f, 0.0f, 0.0f, 0.0f, 14, null);
                if (g0VarB == null) {
                    mVar7.s(498179137);
                    mVar7.q();
                    v4VarA = null;
                } else {
                    mVar7.s(1401543616);
                    v4VarA = g0VarB.a(z10, mVar8, mVar7, i21 & 910);
                    mVar7.q();
                }
                if (v4VarA != null) {
                    fH = v4VarA.getValue().getValue();
                } else {
                    fH = x3.h.h(0);
                }
                e eVar16 = eVar2;
                m mVar110 = mVar7;
                v7.d(function0, eVarF12, z10, x1Var3, value12, jQ12, borderStroke4, fH, mVar8, v.e(-20345758, true, new a(v4VarContentColor12, s2VarC, function3), mVar7, 54), mVar110, (i20 & 14) | 805306368 | (i20 & 896) | (i21 & 7168) | (i20 & 3670016), 0);
                mVar4 = mVar110;
                if (w.P()) {
                    w.X();
                }
                g0 g0Var14 = g0VarB;
                s2Var2 = s2VarC;
                g0Var2 = g0Var14;
                e0Var2 = e0VarA;
                z8 = z10;
                x1Var2 = x1Var3;
                borderStroke2 = borderStroke4;
                eVar3 = eVar16;
                mVar5 = mVar6;
            } else {
                mVar4 = mVarA;
                mVar4.n();
                x1Var2 = x1Var;
                borderStroke2 = borderStroke;
                eVar3 = eVar2;
                z8 = z6;
                mVar5 = mVar3;
                g0Var2 = g0VarB;
                e0Var2 = e0Var;
                s2Var2 = s2Var;
            }
            w3VarC = mVar4.C();
            if (w3VarC != null) {
                w3VarC.a(new Function2() { // from class: c1.i0
                    public final Object invoke(Object obj, Object obj2) {
                        return C0300j0.f(function0, eVar3, z8, mVar5, g0Var2, x1Var2, borderStroke2, e0Var2, s2Var2, function3, i6, i7, (m) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i8 |= 384;
        z6 = z5;
        i11 = i7 & 8;
        if (i11 != 0) {
            if ((i6 & 3072) == 0) {
                mVar3 = mVar;
                if (mVarA.changed(mVar3)) {
                    i12 = 2048;
                } else {
                    i12 = 1024;
                }
                i8 |= i12;
            }
            if ((i6 & 24576) == 0) {
                if ((i7 & 16) == 0) {
                    g0VarB = g0Var;
                    if (mVarA.changed(g0VarB)) {
                    }
                    i8 |= i23;
                } else {
                    g0VarB = g0Var;
                }
                i8 |= i23;
            } else {
                g0VarB = g0Var;
            }
            if ((196608 & i6) != 0) {
                i8 |= ((i7 & 32) == 0 || !mVarA.changed(x1Var)) ? 65536 : 131072;
            }
            i13 = i7 & 64;
            if (i13 != 0) {
                i8 |= 1572864;
            } else if ((i6 & 1572864) == 0) {
                if (mVarA.changed(borderStroke)) {
                    i14 = 1048576;
                } else {
                    i14 = 524288;
                }
                i8 |= i14;
            }
            if ((i6 & 12582912) != 0) {
                i8 |= ((i7 & 128) == 0 || !mVarA.changed(e0Var)) ? 4194304 : 8388608;
            }
            i15 = i7 & 256;
            if (i15 != 0) {
                if ((i6 & 100663296) == 0) {
                    if (mVarA.changed(s2Var)) {
                        i16 = 67108864;
                    } else {
                        i16 = 33554432;
                    }
                    i8 |= i16;
                }
                if ((i7 & 512) != 0) {
                    i8 |= 805306368;
                } else if ((i6 & 805306368) == 0) {
                    if (mVarA.P(function3)) {
                        i17 = 536870912;
                    } else {
                        i17 = 268435456;
                    }
                    i8 |= i17;
                }
                i18 = i8;
                if ((306783379 & i18) != 306783378) {
                    z7 = true;
                } else {
                    z7 = false;
                }
                if (mVarA.e(z7, i18 & 1)) {
                    mVarA.Q();
                    if ((i6 & 1) != 0) {
                        if (i22 != 0) {
                            eVar4 = e.INSTANCE;
                        } else {
                            eVar4 = eVar2;
                        }
                        if (i9 != 0) {
                            z9 = true;
                        } else {
                            z9 = z6;
                        }
                        if (i11 != 0) {
                            mVar6 = null;
                        } else {
                            mVar6 = mVar3;
                        }
                        if ((i7 & 16) != 0) {
                            i19 = i18 & (-57345);
                            g0VarB = f0.f8947a.b(0.0f, 0.0f, 0.0f, 0.0f, 0.0f, mVarA, 196608, 31);
                        } else {
                            i19 = i18;
                        }
                        if ((i7 & 32) != 0) {
                            small = z3.f10204a.b(mVarA, 6).getSmall();
                            i19 &= -458753;
                        } else {
                            small = x1Var;
                        }
                        if (i13 != 0) {
                            borderStroke3 = null;
                        } else {
                            borderStroke3 = borderStroke;
                        }
                        if ((i7 & 128) != 0) {
                            e0VarA = f0.f8947a.a(0L, 0L, 0L, 0L, mVarA, 24576, 15);
                            mVar7 = mVarA;
                            i19 &= -29360129;
                        } else {
                            mVar7 = mVarA;
                            e0VarA = e0Var;
                        }
                        if (i15 != 0) {
                            s2VarC = f0.f8947a.c();
                        } else {
                            s2VarC = s2Var;
                        }
                        x1Var3 = small;
                        borderStroke4 = borderStroke3;
                        z10 = z9;
                        eVar2 = eVar4;
                        i20 = i19;
                    } else {
                        if (i22 != 0) {
                            eVar4 = e.INSTANCE;
                        } else {
                            eVar4 = eVar2;
                        }
                        if (i9 != 0) {
                            z9 = true;
                        } else {
                            z9 = z6;
                        }
                        if (i11 != 0) {
                            mVar6 = null;
                        } else {
                            mVar6 = mVar3;
                        }
                        if ((i7 & 16) != 0) {
                            i19 = i18 & (-57345);
                            g0VarB = f0.f8947a.b(0.0f, 0.0f, 0.0f, 0.0f, 0.0f, mVarA, 196608, 31);
                        } else {
                            i19 = i18;
                        }
                        if ((i7 & 32) != 0) {
                            small = z3.f10204a.b(mVarA, 6).getSmall();
                            i19 &= -458753;
                        } else {
                            small = x1Var;
                        }
                        if (i13 != 0) {
                            borderStroke3 = null;
                        } else {
                            borderStroke3 = borderStroke;
                        }
                        if ((i7 & 128) != 0) {
                            e0VarA = f0.f8947a.a(0L, 0L, 0L, 0L, mVarA, 24576, 15);
                            mVar7 = mVarA;
                            i19 &= -29360129;
                        } else {
                            mVar7 = mVarA;
                            e0VarA = e0Var;
                        }
                        if (i15 != 0) {
                            s2VarC = f0.f8947a.c();
                        } else {
                            s2VarC = s2Var;
                        }
                        x1Var3 = small;
                        borderStroke4 = borderStroke3;
                        z10 = z9;
                        eVar2 = eVar4;
                        i20 = i19;
                    }
                    mVar7.H();
                    if (w.P()) {
                        w.Y(-1084573925, i20, -1, "androidx.compose.material.Button (Button.kt:105)");
                    }
                    if (mVar6 == null) {
                        mVar7.s(497772480);
                        objN2 = mVar7.N();
                        if (objN2 == m.INSTANCE.a()) {
                            objN2 = l.a();
                            mVar7.G(objN2);
                        }
                        mVar8 = (f0.m) objN2;
                        mVar7.q();
                    } else {
                        mVar7.s(1401529847);
                        mVar7.q();
                        mVar8 = mVar6;
                    }
                    i21 = i20 >> 6;
                    int i216 = (i21 & 14) | ((i20 >> 18) & 112);
                    v4<i0> v4VarContentColor13 = e0VarA.contentColor(z10, mVar7, i216);
                    objN = mVar7.N();
                    if (objN == m.INSTANCE.a()) {
                        objN = new Function1() { // from class: c1.h0
                            public final Object invoke(Object obj) {
                                return C0300j0.e((g0) obj);
                            }
                        };
                        mVar7.G(objN);
                    }
                    e eVarF13 = u.f(eVar2, false, (Function1) objN, 1, null);
                    long value13 = e0VarA.backgroundColor(z10, mVar7, i216).getValue().getValue();
                    long jQ13 = i0.q(d(v4VarContentColor13), 1.0f, 0.0f, 0.0f, 0.0f, 14, null);
                    if (g0VarB == null) {
                        mVar7.s(498179137);
                        mVar7.q();
                        v4VarA = null;
                    } else {
                        mVar7.s(1401543616);
                        v4VarA = g0VarB.a(z10, mVar8, mVar7, i21 & 910);
                        mVar7.q();
                    }
                    if (v4VarA != null) {
                        fH = v4VarA.getValue().getValue();
                    } else {
                        fH = x3.h.h(0);
                    }
                    e eVar17 = eVar2;
                    m mVar111 = mVar7;
                    v7.d(function0, eVarF13, z10, x1Var3, value13, jQ13, borderStroke4, fH, mVar8, v.e(-20345758, true, new a(v4VarContentColor13, s2VarC, function3), mVar7, 54), mVar111, (i20 & 14) | 805306368 | (i20 & 896) | (i21 & 7168) | (i20 & 3670016), 0);
                    mVar4 = mVar111;
                    if (w.P()) {
                        w.X();
                    }
                    g0 g0Var15 = g0VarB;
                    s2Var2 = s2VarC;
                    g0Var2 = g0Var15;
                    e0Var2 = e0VarA;
                    z8 = z10;
                    x1Var2 = x1Var3;
                    borderStroke2 = borderStroke4;
                    eVar3 = eVar17;
                    mVar5 = mVar6;
                } else {
                    mVar4 = mVarA;
                    mVar4.n();
                    x1Var2 = x1Var;
                    borderStroke2 = borderStroke;
                    eVar3 = eVar2;
                    z8 = z6;
                    mVar5 = mVar3;
                    g0Var2 = g0VarB;
                    e0Var2 = e0Var;
                    s2Var2 = s2Var;
                }
                w3VarC = mVar4.C();
                if (w3VarC != null) {
                    w3VarC.a(new Function2() { // from class: c1.i0
                        public final Object invoke(Object obj, Object obj2) {
                            return C0300j0.f(function0, eVar3, z8, mVar5, g0Var2, x1Var2, borderStroke2, e0Var2, s2Var2, function3, i6, i7, (m) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i8 |= 100663296;
            if ((i7 & 512) != 0) {
                i8 |= 805306368;
            } else if ((i6 & 805306368) == 0) {
                if (mVarA.P(function3)) {
                    i17 = 536870912;
                } else {
                    i17 = 268435456;
                }
                i8 |= i17;
            }
            i18 = i8;
            if ((306783379 & i18) != 306783378) {
                z7 = true;
            } else {
                z7 = false;
            }
            if (mVarA.e(z7, i18 & 1)) {
                mVarA.Q();
                if ((i6 & 1) != 0) {
                    if (i22 != 0) {
                        eVar4 = e.INSTANCE;
                    } else {
                        eVar4 = eVar2;
                    }
                    if (i9 != 0) {
                        z9 = true;
                    } else {
                        z9 = z6;
                    }
                    if (i11 != 0) {
                        mVar6 = null;
                    } else {
                        mVar6 = mVar3;
                    }
                    if ((i7 & 16) != 0) {
                        i19 = i18 & (-57345);
                        g0VarB = f0.f8947a.b(0.0f, 0.0f, 0.0f, 0.0f, 0.0f, mVarA, 196608, 31);
                    } else {
                        i19 = i18;
                    }
                    if ((i7 & 32) != 0) {
                        small = z3.f10204a.b(mVarA, 6).getSmall();
                        i19 &= -458753;
                    } else {
                        small = x1Var;
                    }
                    if (i13 != 0) {
                        borderStroke3 = null;
                    } else {
                        borderStroke3 = borderStroke;
                    }
                    if ((i7 & 128) != 0) {
                        e0VarA = f0.f8947a.a(0L, 0L, 0L, 0L, mVarA, 24576, 15);
                        mVar7 = mVarA;
                        i19 &= -29360129;
                    } else {
                        mVar7 = mVarA;
                        e0VarA = e0Var;
                    }
                    if (i15 != 0) {
                        s2VarC = f0.f8947a.c();
                    } else {
                        s2VarC = s2Var;
                    }
                    x1Var3 = small;
                    borderStroke4 = borderStroke3;
                    z10 = z9;
                    eVar2 = eVar4;
                    i20 = i19;
                } else {
                    if (i22 != 0) {
                        eVar4 = e.INSTANCE;
                    } else {
                        eVar4 = eVar2;
                    }
                    if (i9 != 0) {
                        z9 = true;
                    } else {
                        z9 = z6;
                    }
                    if (i11 != 0) {
                        mVar6 = null;
                    } else {
                        mVar6 = mVar3;
                    }
                    if ((i7 & 16) != 0) {
                        i19 = i18 & (-57345);
                        g0VarB = f0.f8947a.b(0.0f, 0.0f, 0.0f, 0.0f, 0.0f, mVarA, 196608, 31);
                    } else {
                        i19 = i18;
                    }
                    if ((i7 & 32) != 0) {
                        small = z3.f10204a.b(mVarA, 6).getSmall();
                        i19 &= -458753;
                    } else {
                        small = x1Var;
                    }
                    if (i13 != 0) {
                        borderStroke3 = null;
                    } else {
                        borderStroke3 = borderStroke;
                    }
                    if ((i7 & 128) != 0) {
                        e0VarA = f0.f8947a.a(0L, 0L, 0L, 0L, mVarA, 24576, 15);
                        mVar7 = mVarA;
                        i19 &= -29360129;
                    } else {
                        mVar7 = mVarA;
                        e0VarA = e0Var;
                    }
                    if (i15 != 0) {
                        s2VarC = f0.f8947a.c();
                    } else {
                        s2VarC = s2Var;
                    }
                    x1Var3 = small;
                    borderStroke4 = borderStroke3;
                    z10 = z9;
                    eVar2 = eVar4;
                    i20 = i19;
                }
                mVar7.H();
                if (w.P()) {
                    w.Y(-1084573925, i20, -1, "androidx.compose.material.Button (Button.kt:105)");
                }
                if (mVar6 == null) {
                    mVar7.s(497772480);
                    objN2 = mVar7.N();
                    if (objN2 == m.INSTANCE.a()) {
                        objN2 = l.a();
                        mVar7.G(objN2);
                    }
                    mVar8 = (f0.m) objN2;
                    mVar7.q();
                } else {
                    mVar7.s(1401529847);
                    mVar7.q();
                    mVar8 = mVar6;
                }
                i21 = i20 >> 6;
                int i217 = (i21 & 14) | ((i20 >> 18) & 112);
                v4<i0> v4VarContentColor14 = e0VarA.contentColor(z10, mVar7, i217);
                objN = mVar7.N();
                if (objN == m.INSTANCE.a()) {
                    objN = new Function1() { // from class: c1.h0
                        public final Object invoke(Object obj) {
                            return C0300j0.e((g0) obj);
                        }
                    };
                    mVar7.G(objN);
                }
                e eVarF14 = u.f(eVar2, false, (Function1) objN, 1, null);
                long value14 = e0VarA.backgroundColor(z10, mVar7, i217).getValue().getValue();
                long jQ14 = i0.q(d(v4VarContentColor14), 1.0f, 0.0f, 0.0f, 0.0f, 14, null);
                if (g0VarB == null) {
                    mVar7.s(498179137);
                    mVar7.q();
                    v4VarA = null;
                } else {
                    mVar7.s(1401543616);
                    v4VarA = g0VarB.a(z10, mVar8, mVar7, i21 & 910);
                    mVar7.q();
                }
                if (v4VarA != null) {
                    fH = v4VarA.getValue().getValue();
                } else {
                    fH = x3.h.h(0);
                }
                e eVar18 = eVar2;
                m mVar112 = mVar7;
                v7.d(function0, eVarF14, z10, x1Var3, value14, jQ14, borderStroke4, fH, mVar8, v.e(-20345758, true, new a(v4VarContentColor14, s2VarC, function3), mVar7, 54), mVar112, (i20 & 14) | 805306368 | (i20 & 896) | (i21 & 7168) | (i20 & 3670016), 0);
                mVar4 = mVar112;
                if (w.P()) {
                    w.X();
                }
                g0 g0Var16 = g0VarB;
                s2Var2 = s2VarC;
                g0Var2 = g0Var16;
                e0Var2 = e0VarA;
                z8 = z10;
                x1Var2 = x1Var3;
                borderStroke2 = borderStroke4;
                eVar3 = eVar18;
                mVar5 = mVar6;
            } else {
                mVar4 = mVarA;
                mVar4.n();
                x1Var2 = x1Var;
                borderStroke2 = borderStroke;
                eVar3 = eVar2;
                z8 = z6;
                mVar5 = mVar3;
                g0Var2 = g0VarB;
                e0Var2 = e0Var;
                s2Var2 = s2Var;
            }
            w3VarC = mVar4.C();
            if (w3VarC != null) {
                w3VarC.a(new Function2() { // from class: c1.i0
                    public final Object invoke(Object obj, Object obj2) {
                        return C0300j0.f(function0, eVar3, z8, mVar5, g0Var2, x1Var2, borderStroke2, e0Var2, s2Var2, function3, i6, i7, (m) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i8 |= 3072;
        mVar3 = mVar;
        if ((i6 & 24576) == 0) {
            if ((i7 & 16) == 0) {
                g0VarB = g0Var;
                if (mVarA.changed(g0VarB)) {
                }
                i8 |= i23;
            } else {
                g0VarB = g0Var;
            }
            i8 |= i23;
        } else {
            g0VarB = g0Var;
        }
        if ((196608 & i6) != 0) {
            i8 |= ((i7 & 32) == 0 || !mVarA.changed(x1Var)) ? 65536 : 131072;
        }
        i13 = i7 & 64;
        if (i13 != 0) {
            i8 |= 1572864;
        } else if ((i6 & 1572864) == 0) {
            if (mVarA.changed(borderStroke)) {
                i14 = 1048576;
            } else {
                i14 = 524288;
            }
            i8 |= i14;
        }
        if ((i6 & 12582912) != 0) {
            i8 |= ((i7 & 128) == 0 || !mVarA.changed(e0Var)) ? 4194304 : 8388608;
        }
        i15 = i7 & 256;
        if (i15 != 0) {
            if ((i6 & 100663296) == 0) {
                if (mVarA.changed(s2Var)) {
                    i16 = 67108864;
                } else {
                    i16 = 33554432;
                }
                i8 |= i16;
            }
            if ((i7 & 512) != 0) {
                i8 |= 805306368;
            } else if ((i6 & 805306368) == 0) {
                if (mVarA.P(function3)) {
                    i17 = 536870912;
                } else {
                    i17 = 268435456;
                }
                i8 |= i17;
            }
            i18 = i8;
            if ((306783379 & i18) != 306783378) {
                z7 = true;
            } else {
                z7 = false;
            }
            if (mVarA.e(z7, i18 & 1)) {
                mVarA.Q();
                if ((i6 & 1) != 0) {
                    if (i22 != 0) {
                        eVar4 = e.INSTANCE;
                    } else {
                        eVar4 = eVar2;
                    }
                    if (i9 != 0) {
                        z9 = true;
                    } else {
                        z9 = z6;
                    }
                    if (i11 != 0) {
                        mVar6 = null;
                    } else {
                        mVar6 = mVar3;
                    }
                    if ((i7 & 16) != 0) {
                        i19 = i18 & (-57345);
                        g0VarB = f0.f8947a.b(0.0f, 0.0f, 0.0f, 0.0f, 0.0f, mVarA, 196608, 31);
                    } else {
                        i19 = i18;
                    }
                    if ((i7 & 32) != 0) {
                        small = z3.f10204a.b(mVarA, 6).getSmall();
                        i19 &= -458753;
                    } else {
                        small = x1Var;
                    }
                    if (i13 != 0) {
                        borderStroke3 = null;
                    } else {
                        borderStroke3 = borderStroke;
                    }
                    if ((i7 & 128) != 0) {
                        e0VarA = f0.f8947a.a(0L, 0L, 0L, 0L, mVarA, 24576, 15);
                        mVar7 = mVarA;
                        i19 &= -29360129;
                    } else {
                        mVar7 = mVarA;
                        e0VarA = e0Var;
                    }
                    if (i15 != 0) {
                        s2VarC = f0.f8947a.c();
                    } else {
                        s2VarC = s2Var;
                    }
                    x1Var3 = small;
                    borderStroke4 = borderStroke3;
                    z10 = z9;
                    eVar2 = eVar4;
                    i20 = i19;
                } else {
                    if (i22 != 0) {
                        eVar4 = e.INSTANCE;
                    } else {
                        eVar4 = eVar2;
                    }
                    if (i9 != 0) {
                        z9 = true;
                    } else {
                        z9 = z6;
                    }
                    if (i11 != 0) {
                        mVar6 = null;
                    } else {
                        mVar6 = mVar3;
                    }
                    if ((i7 & 16) != 0) {
                        i19 = i18 & (-57345);
                        g0VarB = f0.f8947a.b(0.0f, 0.0f, 0.0f, 0.0f, 0.0f, mVarA, 196608, 31);
                    } else {
                        i19 = i18;
                    }
                    if ((i7 & 32) != 0) {
                        small = z3.f10204a.b(mVarA, 6).getSmall();
                        i19 &= -458753;
                    } else {
                        small = x1Var;
                    }
                    if (i13 != 0) {
                        borderStroke3 = null;
                    } else {
                        borderStroke3 = borderStroke;
                    }
                    if ((i7 & 128) != 0) {
                        e0VarA = f0.f8947a.a(0L, 0L, 0L, 0L, mVarA, 24576, 15);
                        mVar7 = mVarA;
                        i19 &= -29360129;
                    } else {
                        mVar7 = mVarA;
                        e0VarA = e0Var;
                    }
                    if (i15 != 0) {
                        s2VarC = f0.f8947a.c();
                    } else {
                        s2VarC = s2Var;
                    }
                    x1Var3 = small;
                    borderStroke4 = borderStroke3;
                    z10 = z9;
                    eVar2 = eVar4;
                    i20 = i19;
                }
                mVar7.H();
                if (w.P()) {
                    w.Y(-1084573925, i20, -1, "androidx.compose.material.Button (Button.kt:105)");
                }
                if (mVar6 == null) {
                    mVar7.s(497772480);
                    objN2 = mVar7.N();
                    if (objN2 == m.INSTANCE.a()) {
                        objN2 = l.a();
                        mVar7.G(objN2);
                    }
                    mVar8 = (f0.m) objN2;
                    mVar7.q();
                } else {
                    mVar7.s(1401529847);
                    mVar7.q();
                    mVar8 = mVar6;
                }
                i21 = i20 >> 6;
                int i218 = (i21 & 14) | ((i20 >> 18) & 112);
                v4<i0> v4VarContentColor15 = e0VarA.contentColor(z10, mVar7, i218);
                objN = mVar7.N();
                if (objN == m.INSTANCE.a()) {
                    objN = new Function1() { // from class: c1.h0
                        public final Object invoke(Object obj) {
                            return C0300j0.e((g0) obj);
                        }
                    };
                    mVar7.G(objN);
                }
                e eVarF15 = u.f(eVar2, false, (Function1) objN, 1, null);
                long value15 = e0VarA.backgroundColor(z10, mVar7, i218).getValue().getValue();
                long jQ15 = i0.q(d(v4VarContentColor15), 1.0f, 0.0f, 0.0f, 0.0f, 14, null);
                if (g0VarB == null) {
                    mVar7.s(498179137);
                    mVar7.q();
                    v4VarA = null;
                } else {
                    mVar7.s(1401543616);
                    v4VarA = g0VarB.a(z10, mVar8, mVar7, i21 & 910);
                    mVar7.q();
                }
                if (v4VarA != null) {
                    fH = v4VarA.getValue().getValue();
                } else {
                    fH = x3.h.h(0);
                }
                e eVar19 = eVar2;
                m mVar113 = mVar7;
                v7.d(function0, eVarF15, z10, x1Var3, value15, jQ15, borderStroke4, fH, mVar8, v.e(-20345758, true, new a(v4VarContentColor15, s2VarC, function3), mVar7, 54), mVar113, (i20 & 14) | 805306368 | (i20 & 896) | (i21 & 7168) | (i20 & 3670016), 0);
                mVar4 = mVar113;
                if (w.P()) {
                    w.X();
                }
                g0 g0Var17 = g0VarB;
                s2Var2 = s2VarC;
                g0Var2 = g0Var17;
                e0Var2 = e0VarA;
                z8 = z10;
                x1Var2 = x1Var3;
                borderStroke2 = borderStroke4;
                eVar3 = eVar19;
                mVar5 = mVar6;
            } else {
                mVar4 = mVarA;
                mVar4.n();
                x1Var2 = x1Var;
                borderStroke2 = borderStroke;
                eVar3 = eVar2;
                z8 = z6;
                mVar5 = mVar3;
                g0Var2 = g0VarB;
                e0Var2 = e0Var;
                s2Var2 = s2Var;
            }
            w3VarC = mVar4.C();
            if (w3VarC != null) {
                w3VarC.a(new Function2() { // from class: c1.i0
                    public final Object invoke(Object obj, Object obj2) {
                        return C0300j0.f(function0, eVar3, z8, mVar5, g0Var2, x1Var2, borderStroke2, e0Var2, s2Var2, function3, i6, i7, (m) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i8 |= 100663296;
        if ((i7 & 512) != 0) {
            i8 |= 805306368;
        } else if ((i6 & 805306368) == 0) {
            if (mVarA.P(function3)) {
                i17 = 536870912;
            } else {
                i17 = 268435456;
            }
            i8 |= i17;
        }
        i18 = i8;
        if ((306783379 & i18) != 306783378) {
            z7 = true;
        } else {
            z7 = false;
        }
        if (mVarA.e(z7, i18 & 1)) {
            mVarA.Q();
            if ((i6 & 1) != 0) {
                if (i22 != 0) {
                    eVar4 = e.INSTANCE;
                } else {
                    eVar4 = eVar2;
                }
                if (i9 != 0) {
                    z9 = true;
                } else {
                    z9 = z6;
                }
                if (i11 != 0) {
                    mVar6 = null;
                } else {
                    mVar6 = mVar3;
                }
                if ((i7 & 16) != 0) {
                    i19 = i18 & (-57345);
                    g0VarB = f0.f8947a.b(0.0f, 0.0f, 0.0f, 0.0f, 0.0f, mVarA, 196608, 31);
                } else {
                    i19 = i18;
                }
                if ((i7 & 32) != 0) {
                    small = z3.f10204a.b(mVarA, 6).getSmall();
                    i19 &= -458753;
                } else {
                    small = x1Var;
                }
                if (i13 != 0) {
                    borderStroke3 = null;
                } else {
                    borderStroke3 = borderStroke;
                }
                if ((i7 & 128) != 0) {
                    e0VarA = f0.f8947a.a(0L, 0L, 0L, 0L, mVarA, 24576, 15);
                    mVar7 = mVarA;
                    i19 &= -29360129;
                } else {
                    mVar7 = mVarA;
                    e0VarA = e0Var;
                }
                if (i15 != 0) {
                    s2VarC = f0.f8947a.c();
                } else {
                    s2VarC = s2Var;
                }
                x1Var3 = small;
                borderStroke4 = borderStroke3;
                z10 = z9;
                eVar2 = eVar4;
                i20 = i19;
            } else {
                if (i22 != 0) {
                    eVar4 = e.INSTANCE;
                } else {
                    eVar4 = eVar2;
                }
                if (i9 != 0) {
                    z9 = true;
                } else {
                    z9 = z6;
                }
                if (i11 != 0) {
                    mVar6 = null;
                } else {
                    mVar6 = mVar3;
                }
                if ((i7 & 16) != 0) {
                    i19 = i18 & (-57345);
                    g0VarB = f0.f8947a.b(0.0f, 0.0f, 0.0f, 0.0f, 0.0f, mVarA, 196608, 31);
                } else {
                    i19 = i18;
                }
                if ((i7 & 32) != 0) {
                    small = z3.f10204a.b(mVarA, 6).getSmall();
                    i19 &= -458753;
                } else {
                    small = x1Var;
                }
                if (i13 != 0) {
                    borderStroke3 = null;
                } else {
                    borderStroke3 = borderStroke;
                }
                if ((i7 & 128) != 0) {
                    e0VarA = f0.f8947a.a(0L, 0L, 0L, 0L, mVarA, 24576, 15);
                    mVar7 = mVarA;
                    i19 &= -29360129;
                } else {
                    mVar7 = mVarA;
                    e0VarA = e0Var;
                }
                if (i15 != 0) {
                    s2VarC = f0.f8947a.c();
                } else {
                    s2VarC = s2Var;
                }
                x1Var3 = small;
                borderStroke4 = borderStroke3;
                z10 = z9;
                eVar2 = eVar4;
                i20 = i19;
            }
            mVar7.H();
            if (w.P()) {
                w.Y(-1084573925, i20, -1, "androidx.compose.material.Button (Button.kt:105)");
            }
            if (mVar6 == null) {
                mVar7.s(497772480);
                objN2 = mVar7.N();
                if (objN2 == m.INSTANCE.a()) {
                    objN2 = l.a();
                    mVar7.G(objN2);
                }
                mVar8 = (f0.m) objN2;
                mVar7.q();
            } else {
                mVar7.s(1401529847);
                mVar7.q();
                mVar8 = mVar6;
            }
            i21 = i20 >> 6;
            int i219 = (i21 & 14) | ((i20 >> 18) & 112);
            v4<i0> v4VarContentColor16 = e0VarA.contentColor(z10, mVar7, i219);
            objN = mVar7.N();
            if (objN == m.INSTANCE.a()) {
                objN = new Function1() { // from class: c1.h0
                    public final Object invoke(Object obj) {
                        return C0300j0.e((g0) obj);
                    }
                };
                mVar7.G(objN);
            }
            e eVarF16 = u.f(eVar2, false, (Function1) objN, 1, null);
            long value16 = e0VarA.backgroundColor(z10, mVar7, i219).getValue().getValue();
            long jQ16 = i0.q(d(v4VarContentColor16), 1.0f, 0.0f, 0.0f, 0.0f, 14, null);
            if (g0VarB == null) {
                mVar7.s(498179137);
                mVar7.q();
                v4VarA = null;
            } else {
                mVar7.s(1401543616);
                v4VarA = g0VarB.a(z10, mVar8, mVar7, i21 & 910);
                mVar7.q();
            }
            if (v4VarA != null) {
                fH = v4VarA.getValue().getValue();
            } else {
                fH = x3.h.h(0);
            }
            e eVar110 = eVar2;
            m mVar114 = mVar7;
            v7.d(function0, eVarF16, z10, x1Var3, value16, jQ16, borderStroke4, fH, mVar8, v.e(-20345758, true, new a(v4VarContentColor16, s2VarC, function3), mVar7, 54), mVar114, (i20 & 14) | 805306368 | (i20 & 896) | (i21 & 7168) | (i20 & 3670016), 0);
            mVar4 = mVar114;
            if (w.P()) {
                w.X();
            }
            g0 g0Var18 = g0VarB;
            s2Var2 = s2VarC;
            g0Var2 = g0Var18;
            e0Var2 = e0VarA;
            z8 = z10;
            x1Var2 = x1Var3;
            borderStroke2 = borderStroke4;
            eVar3 = eVar110;
            mVar5 = mVar6;
        } else {
            mVar4 = mVarA;
            mVar4.n();
            x1Var2 = x1Var;
            borderStroke2 = borderStroke;
            eVar3 = eVar2;
            z8 = z6;
            mVar5 = mVar3;
            g0Var2 = g0VarB;
            e0Var2 = e0Var;
            s2Var2 = s2Var;
        }
        w3VarC = mVar4.C();
        if (w3VarC != null) {
            w3VarC.a(new Function2() { // from class: c1.i0
                public final Object invoke(Object obj, Object obj2) {
                    return C0300j0.f(function0, eVar3, z8, mVar5, g0Var2, x1Var2, borderStroke2, e0Var2, s2Var2, function3, i6, i7, (m) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final long d(v4<i0> v4Var) {
        return v4Var.getValue().getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit e(g0 g0Var) {
        p002g3.d0.q0(g0Var, p002g3.j.INSTANCE.a());
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit f(Function0 function0, e eVar, boolean z5, f0.m mVar, g0 g0Var, x1 x1Var, BorderStroke borderStroke, e0 e0Var, s2 s2Var, Function3 function3, int i6, int i7, m mVar2, int i8) {
        c(function0, eVar, z5, mVar, g0Var, x1Var, borderStroke, e0Var, s2Var, function3, mVar2, b3.a(i6 | 1), i7);
        return Unit.INSTANCE;
    }

    public static final void g(@NotNull Function0<Unit> function0, @Nullable e eVar, boolean z5, @Nullable f0.m mVar, @Nullable g0 g0Var, @Nullable x1 x1Var, @Nullable BorderStroke borderStroke, @Nullable e0 e0Var, @Nullable s2 s2Var, @NotNull Function3<? super f3, ? super m, ? super Integer, Unit> function3, @Nullable m mVar2, int i6, int i7) {
        e eVar2 = (i7 & 2) != 0 ? e.INSTANCE : eVar;
        boolean z6 = (i7 & 4) != 0 ? true : z5;
        f0.m mVar3 = (i7 & 8) != 0 ? null : mVar;
        g0 g0Var2 = (i7 & 16) != 0 ? null : g0Var;
        x1 small = (i7 & 32) != 0 ? z3.f10204a.b(mVar2, 6).getSmall() : x1Var;
        BorderStroke borderStrokeF = (i7 & 64) != 0 ? f0.f8947a.f(mVar2, 6) : borderStroke;
        e0 e0VarH = (i7 & 128) != 0 ? f0.f8947a.h(0L, 0L, 0L, mVar2, 3072, 7) : e0Var;
        s2 s2VarC = (i7 & 256) != 0 ? f0.f8947a.c() : s2Var;
        if (w.P()) {
            w.Y(-1445054947, i6, -1, "androidx.compose.material.OutlinedButton (Button.kt:181)");
        }
        c(function0, eVar2, z6, mVar3, g0Var2, small, borderStrokeF, e0VarH, s2VarC, function3, mVar2, i6 & 2147483646, 0);
        if (w.P()) {
            w.X();
        }
    }

    public static final void h(@NotNull Function0<Unit> function0, @Nullable e eVar, boolean z5, @Nullable f0.m mVar, @Nullable g0 g0Var, @Nullable x1 x1Var, @Nullable BorderStroke borderStroke, @Nullable e0 e0Var, @Nullable s2 s2Var, @NotNull Function3<? super f3, ? super m, ? super Integer, Unit> function3, @Nullable m mVar2, int i6, int i7) {
        e eVar2 = (i7 & 2) != 0 ? e.INSTANCE : eVar;
        boolean z6 = (i7 & 4) != 0 ? true : z5;
        f0.m mVar3 = (i7 & 8) != 0 ? null : mVar;
        g0 g0Var2 = (i7 & 16) != 0 ? null : g0Var;
        x1 small = (i7 & 32) != 0 ? z3.f10204a.b(mVar2, 6).getSmall() : x1Var;
        BorderStroke borderStroke2 = (i7 & 64) == 0 ? borderStroke : null;
        e0 e0VarI = (i7 & 128) != 0 ? f0.f8947a.i(0L, 0L, 0L, mVar2, 3072, 7) : e0Var;
        s2 s2VarG = (i7 & 256) != 0 ? f0.f8947a.g() : s2Var;
        if (w.P()) {
            w.Y(724562088, i6, -1, "androidx.compose.material.TextButton (Button.kt:238)");
        }
        c(function0, eVar2, z6, mVar3, g0Var2, small, borderStroke2, e0VarI, s2VarG, function3, mVar2, i6 & 2147483646, 0);
        if (w.P()) {
            w.X();
        }
    }
}
