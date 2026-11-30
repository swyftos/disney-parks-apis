package kotlin;

import androidx.compose.foundation.BorderStroke;
import androidx.compose.foundation.layout.b3;
import androidx.compose.foundation.layout.e3;
import androidx.compose.foundation.layout.f3;
import androidx.compose.foundation.layout.g3;
import androidx.compose.foundation.layout.i;
import androidx.compose.foundation.layout.o2;
import androidx.compose.foundation.layout.r2;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.d;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.c;
import androidx.compose.ui.graphics.i0;
import androidx.compose.ui.graphics.x1;
import com.baidu.location.LocationConst;
import e0.l;
import e0.m;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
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
import p008k1.n3;
import p008k1.q3;
import s1.v;
import u2.d0;
import u3.h;
import y1.e;

/* JADX INFO: renamed from: b1.b0, reason: from Kotlin metadata */
/* JADX INFO: loaded from: hkdl-dex\classes.dex */
@Metadata(d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a\u008c\u0001\u0010\u0017\u001a\u00020\u00012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u00002\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00052\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\t2\b\b\u0002\u0010\f\u001a\u00020\u000b2\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\r2\b\b\u0002\u0010\u0010\u001a\u00020\u000f2\b\b\u0002\u0010\u0012\u001a\u00020\u00112\u0017\u0010\u0016\u001a\u0013\u0012\u0004\u0012\u00020\u0014\u0012\u0004\u0012\u00020\u00010\u0013¢\u0006\u0002\b\u0015H\u0007¢\u0006\u0004\b\u0017\u0010\u0018\u001a\u008c\u0001\u0010\u0019\u001a\u00020\u00012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u00002\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00052\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\t2\b\b\u0002\u0010\f\u001a\u00020\u000b2\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\r2\b\b\u0002\u0010\u0010\u001a\u00020\u000f2\b\b\u0002\u0010\u0012\u001a\u00020\u00112\u0017\u0010\u0016\u001a\u0013\u0012\u0004\u0012\u00020\u0014\u0012\u0004\u0012\u00020\u00010\u0013¢\u0006\u0002\b\u0015H\u0007¢\u0006\u0004\b\u0019\u0010\u0018\u001a\u008c\u0001\u0010\u001a\u001a\u00020\u00012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u00002\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00052\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\t2\b\b\u0002\u0010\f\u001a\u00020\u000b2\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\r2\b\b\u0002\u0010\u0010\u001a\u00020\u000f2\b\b\u0002\u0010\u0012\u001a\u00020\u00112\u0017\u0010\u0016\u001a\u0013\u0012\u0004\u0012\u00020\u0014\u0012\u0004\u0012\u00020\u00010\u0013¢\u0006\u0002\b\u0015H\u0007¢\u0006\u0004\b\u001a\u0010\u0018¨\u0006\u001d²\u0006\f\u0010\u001c\u001a\u00020\u001b8\nX\u008a\u0084\u0002"}, d2 = {"Lkotlin/Function0;", "", "onClick", "Landroidx/compose/ui/Modifier;", "modifier", "", "enabled", "Le0/m;", "interactionSource", "Lb1/y;", "elevation", "Landroidx/compose/ui/graphics/x1;", "shape", "Landroidx/compose/foundation/t;", "border", "Lb1/w;", "colors", "Landroidx/compose/foundation/layout/r2;", "contentPadding", "Lkotlin/Function1;", "Landroidx/compose/foundation/layout/e3;", "Lkotlin/ExtensionFunctionType;", "content", "c", "(Lkotlin/jvm/functions/Function0;Landroidx/compose/ui/Modifier;ZLe0/m;Lb1/y;Landroidx/compose/ui/graphics/x1;Landroidx/compose/foundation/t;Lb1/w;Landroidx/compose/foundation/layout/r2;Lkotlin/jvm/functions/Function3;Landroidx/compose/runtime/Composer;II)V", "g", "h", "Landroidx/compose/ui/graphics/i0;", "contentColor", "material"}, k = 2, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nButton.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Button.kt\nandroidx/compose/material/ButtonKt\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 3 Dp.kt\nandroidx/compose/ui/unit/DpKt\n+ 4 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n*L\n1#1,613:1\n1282#2,6:614\n1282#2,6:620\n113#3:626\n85#4:627\n*S KotlinDebug\n*F\n+ 1 Button.kt\nandroidx/compose/material/ButtonKt\n*L\n108#1:614,6\n112#1:620,6\n118#1:626\n109#1:627\n*E\n"})
public final class Function0 {

    /* JADX INFO: renamed from: b1.b0$a */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    static final class a implements Function2<Composer, Integer, Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ n3<i0> f9004a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ r2 f9005b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ Function3<e3, Composer, Integer, Unit> f9006c;

        /* JADX INFO: renamed from: b1.b0$a$a, reason: collision with other inner class name */
        @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
        static final class C0127a implements Function2<Composer, Integer, Unit> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ r2 f9007a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ Function3<e3, Composer, Integer, Unit> f9008b;

            /* JADX INFO: renamed from: b1.b0$a$a$a, reason: collision with other inner class name */
            @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
            @SourceDebugExtension({"SMAP\nButton.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Button.kt\nandroidx/compose/material/ButtonKt$Button$2$1$1\n+ 2 Row.kt\nandroidx/compose/foundation/layout/RowKt\n+ 3 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 4 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 5 Composer.kt\nandroidx/compose/runtime/Updater\n*L\n1#1,613:1\n99#2,6:614\n106#2:650\n79#3,6:620\n86#3,3:635\n89#3,2:644\n93#3:649\n347#4,9:626\n356#4,3:646\n4206#5,6:638\n*S KotlinDebug\n*F\n+ 1 Button.kt\nandroidx/compose/material/ButtonKt$Button$2$1$1\n*L\n123#1:614,6\n123#1:650\n123#1:620,6\n123#1:635,3\n123#1:644,2\n123#1:649\n123#1:626,9\n123#1:646,3\n123#1:638,6\n*E\n"})
            static final class C0128a implements Function2<Composer, Integer, Unit> {

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                final /* synthetic */ r2 f9009a;

                /* JADX INFO: renamed from: b, reason: collision with root package name */
                final /* synthetic */ Function3<e3, Composer, Integer, Unit> f9010b;

                /* JADX WARN: Multi-variable type inference failed */
                C0128a(r2 r2Var, Function3<? super e3, ? super Composer, ? super Integer, Unit> function3) {
                    this.f9009a = r2Var;
                    this.f9010b = function3;
                }

                public final void a(Composer composer, int i6) {
                    if (!composer.g((i6 & 3) != 2, i6 & 1)) {
                        composer.r();
                        return;
                    }
                    if (d.P()) {
                        d.Y(165539859, i6, -1, "androidx.compose.material.Button.<anonymous>.<anonymous>.<anonymous> (Button.kt:122)");
                    }
                    Modifier.Companion companion = Modifier.INSTANCE;
                    x xVar = x.f9848a;
                    Modifier modifierL = o2.l(g3.a(companion, xVar.e(), xVar.d()), this.f9009a);
                    i.f fVarE = i.f3440a.e();
                    e.c cVarI = e.INSTANCE.i();
                    Function3<e3, Composer, Integer, Unit> function3 = this.f9010b;
                    d0 d0VarB = b3.b(fVarE, cVarI, composer, 54);
                    int iA = g.a(composer, 0);
                    c0 c0VarI = composer.i();
                    Modifier modifierE = c.e(composer, modifierL);
                    w2.g.Companion companion2 = w2.g.INSTANCE;
                    kotlin.jvm.functions.Function0<w2.g> function0A = companion2.a();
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
                    function3.invoke(f3.f3382a, composer, 6);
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
            C0127a(r2 r2Var, Function3<? super e3, ? super Composer, ? super Integer, Unit> function3) {
                this.f9007a = r2Var;
                this.f9008b = function3;
            }

            public final void a(Composer composer, int i6) {
                if (!composer.g((i6 & 3) != 2, i6 & 1)) {
                    composer.r();
                    return;
                }
                if (d.P()) {
                    d.Y(-869936862, i6, -1, "androidx.compose.material.Button.<anonymous>.<anonymous> (Button.kt:121)");
                }
                y5.j(s2.f9692a.c(composer, 6).getButton(), v.e(165539859, true, new C0128a(this.f9007a, this.f9008b), composer, 54), composer, 48);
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
        a(n3<i0> n3Var, r2 r2Var, Function3<? super e3, ? super Composer, ? super Integer, Unit> function3) {
            this.f9004a = n3Var;
            this.f9005b = r2Var;
            this.f9006c = function3;
        }

        public final void a(Composer composer, int i6) {
            if (!composer.g((i6 & 3) != 2, i6 & 1)) {
                composer.r();
                return;
            }
            if (d.P()) {
                d.Y(-20345758, i6, -1, "androidx.compose.material.Button.<anonymous> (Button.kt:120)");
            }
            b0.c(l0.c().d(Float.valueOf(i0.s(Function0.d(this.f9004a)))), v.e(-869936862, true, new C0127a(this.f9005b, this.f9006c), composer, 54), composer, h2.f19058i | 48);
            if (d.P()) {
                d.X();
            }
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            a((Composer) obj, ((Number) obj2).intValue());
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
    public static final void c(final kotlin.jvm.functions.Function0<Unit> function0, Modifier modifier, boolean z6, m mVar, y yVar, x1 x1Var, BorderStroke borderStroke, w wVar, r2 r2Var, final Function3<? super e3, ? super Composer, ? super Integer, Unit> function3, Composer composer, final int i6, final int i7) {
        int i8;
        Modifier modifier2;
        int i9;
        boolean z7;
        int i10;
        int i11;
        m mVar2;
        int i12;
        y yVarB;
        int i13;
        int i14;
        int i15;
        int i16;
        int i17;
        int i18;
        boolean z8;
        Composer composer2;
        final x1 x1Var2;
        final BorderStroke borderStroke2;
        final Modifier modifier3;
        final boolean z9;
        final m mVar3;
        final y yVar2;
        final w wVar2;
        final r2 r2Var2;
        d3 d3VarF;
        Modifier modifier4;
        boolean z10;
        m mVar4;
        int i19;
        x1 small;
        BorderStroke borderStroke3;
        Composer composer3;
        w wVarA;
        r2 r2VarC;
        x1 x1Var3;
        BorderStroke borderStroke4;
        boolean z11;
        int i20;
        m mVar5;
        int i21;
        Object objO;
        n3<h> n3VarA;
        float fH;
        Object objO2;
        Composer composerD = composer.D(-1084573925);
        if ((i7 & 1) != 0) {
            i8 = i6 | 6;
        } else if ((i6 & 6) == 0) {
            i8 = (composerD.R(function0) ? 4 : 2) | i6;
        } else {
            i8 = i6;
        }
        int i22 = i7 & 2;
        if (i22 == 0) {
            if ((i6 & 48) == 0) {
                modifier2 = modifier;
                i8 |= composerD.changed(modifier2) ? 32 : 16;
            }
            i9 = i7 & 4;
            if (i9 != 0) {
                if ((i6 & 384) == 0) {
                    z7 = z6;
                    if (composerD.w(z7)) {
                        i10 = 256;
                    } else {
                        i10 = 128;
                    }
                    i8 |= i10;
                }
                i11 = i7 & 8;
                if (i11 != 0) {
                    if ((i6 & 3072) == 0) {
                        mVar2 = mVar;
                        if (composerD.changed(mVar2)) {
                            i12 = 2048;
                        } else {
                            i12 = 1024;
                        }
                        i8 |= i12;
                    }
                    if ((i6 & 24576) == 0) {
                        if ((i7 & 16) == 0) {
                            yVarB = yVar;
                            int i23 = composerD.changed(yVarB) ? 16384 : 8192;
                            i8 |= i23;
                        } else {
                            yVarB = yVar;
                        }
                        i8 |= i23;
                    } else {
                        yVarB = yVar;
                    }
                    if ((196608 & i6) != 0) {
                        i8 |= ((i7 & 32) == 0 || !composerD.changed(x1Var)) ? 65536 : 131072;
                    }
                    i13 = i7 & 64;
                    if (i13 != 0) {
                        i8 |= 1572864;
                    } else if ((i6 & 1572864) == 0) {
                        if (composerD.changed(borderStroke)) {
                            i14 = 1048576;
                        } else {
                            i14 = 524288;
                        }
                        i8 |= i14;
                    }
                    if ((i6 & 12582912) != 0) {
                        i8 |= ((i7 & 128) == 0 || !composerD.changed(wVar)) ? 4194304 : 8388608;
                    }
                    i15 = i7 & 256;
                    if (i15 != 0) {
                        if ((i6 & 100663296) == 0) {
                            if (composerD.changed(r2Var)) {
                                i16 = 67108864;
                            } else {
                                i16 = 33554432;
                            }
                            i8 |= i16;
                        }
                        if ((i7 & 512) != 0) {
                            i8 |= 805306368;
                        } else if ((i6 & 805306368) == 0) {
                            if (composerD.R(function3)) {
                                i17 = 536870912;
                            } else {
                                i17 = 268435456;
                            }
                            i8 |= i17;
                        }
                        i18 = i8;
                        if ((306783379 & i18) != 306783378) {
                            z8 = true;
                        } else {
                            z8 = false;
                        }
                        if (composerD.g(z8, i18 & 1)) {
                            composerD.S();
                            if ((i6 & 1) != 0 || composerD.s()) {
                                if (i22 != 0) {
                                    modifier4 = Modifier.INSTANCE;
                                } else {
                                    modifier4 = modifier2;
                                }
                                if (i9 != 0) {
                                    z10 = true;
                                } else {
                                    z10 = z7;
                                }
                                if (i11 != 0) {
                                    mVar4 = null;
                                } else {
                                    mVar4 = mVar2;
                                }
                                if ((i7 & 16) != 0) {
                                    i19 = i18 & (-57345);
                                    yVarB = x.f9848a.b(0.0f, 0.0f, 0.0f, 0.0f, 0.0f, composerD, 196608, 31);
                                } else {
                                    i19 = i18;
                                }
                                if ((i7 & 32) != 0) {
                                    small = s2.f9692a.b(composerD, 6).getSmall();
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
                                    wVarA = x.f9848a.a(0L, 0L, 0L, 0L, composerD, 24576, 15);
                                    composer3 = composerD;
                                    i19 &= -29360129;
                                } else {
                                    composer3 = composerD;
                                    wVarA = wVar;
                                }
                                if (i15 != 0) {
                                    r2VarC = x.f9848a.c();
                                } else {
                                    r2VarC = r2Var;
                                }
                                x1Var3 = small;
                                borderStroke4 = borderStroke3;
                                z11 = z10;
                                modifier2 = modifier4;
                                i20 = i19;
                            } else {
                                composerD.r();
                                i20 = (i7 & 16) != 0 ? i18 & (-57345) : i18;
                                if ((i7 & 32) != 0) {
                                    i20 &= -458753;
                                }
                                if ((i7 & 128) != 0) {
                                    i20 &= -29360129;
                                }
                                x1Var3 = x1Var;
                                borderStroke4 = borderStroke;
                                z11 = z7;
                                mVar4 = mVar2;
                                r2VarC = r2Var;
                                composer3 = composerD;
                                wVarA = wVar;
                            }
                            composer3.J();
                            if (d.P()) {
                                d.Y(-1084573925, i20, -1, "androidx.compose.material.Button (Button.kt:105)");
                            }
                            if (mVar4 == null) {
                                composer3.v(497772480);
                                objO2 = composer3.O();
                                if (objO2 == Composer.INSTANCE.a()) {
                                    objO2 = l.a();
                                    composer3.I(objO2);
                                }
                                mVar5 = (m) objO2;
                                composer3.t();
                            } else {
                                composer3.v(1401529847);
                                composer3.t();
                                mVar5 = mVar4;
                            }
                            i21 = i20 >> 6;
                            int i24 = (i21 & 14) | ((i20 >> 18) & LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA);
                            n3<i0> n3VarContentColor = wVarA.contentColor(z11, composer3, i24);
                            objO = composer3.O();
                            if (objO == Composer.INSTANCE.a()) {
                                objO = new Function1() { // from class: b1.z
                                    public final Object invoke(Object obj) {
                                        return Function0.e((f0) obj);
                                    }
                                };
                                composer3.I(objO);
                            }
                            Modifier modifierF = u.f(modifier2, false, (Function1) objO, 1, null);
                            long value = wVarA.backgroundColor(z11, composer3, i24).getValue().getValue();
                            long jP = i0.p(d(n3VarContentColor), 1.0f, 0.0f, 0.0f, 0.0f, 14, null);
                            if (yVarB == null) {
                                composer3.v(498179137);
                                composer3.t();
                                n3VarA = null;
                            } else {
                                composer3.v(1401543616);
                                n3VarA = yVarB.a(z11, mVar5, composer3, i21 & 910);
                                composer3.t();
                            }
                            if (n3VarA != null) {
                                fH = n3VarA.getValue().getValue();
                            } else {
                                fH = h.h(0);
                            }
                            Modifier modifier5 = modifier2;
                            Composer composer4 = composer3;
                            z4.d(function0, modifierF, z11, x1Var3, value, jP, borderStroke4, fH, mVar5, v.e(-20345758, true, new a(n3VarContentColor, r2VarC, function3), composer3, 54), composer4, (i20 & 14) | 805306368 | (i20 & 896) | (i21 & 7168) | (i20 & 3670016), 0);
                            composer2 = composer4;
                            if (d.P()) {
                                d.X();
                            }
                            y yVar3 = yVarB;
                            r2Var2 = r2VarC;
                            yVar2 = yVar3;
                            wVar2 = wVarA;
                            z9 = z11;
                            x1Var2 = x1Var3;
                            borderStroke2 = borderStroke4;
                            modifier3 = modifier5;
                            mVar3 = mVar4;
                        } else {
                            composer2 = composerD;
                            composer2.r();
                            x1Var2 = x1Var;
                            borderStroke2 = borderStroke;
                            modifier3 = modifier2;
                            z9 = z7;
                            mVar3 = mVar2;
                            yVar2 = yVarB;
                            wVar2 = wVar;
                            r2Var2 = r2Var;
                        }
                        d3VarF = composer2.F();
                        if (d3VarF != null) {
                            d3VarF.a(new Function2() { // from class: b1.a0
                                public final Object invoke(Object obj, Object obj2) {
                                    return Function0.f(function0, modifier3, z9, mVar3, yVar2, x1Var2, borderStroke2, wVar2, r2Var2, function3, i6, i7, (Composer) obj, ((Integer) obj2).intValue());
                                }
                            });
                        }
                    }
                    i8 |= 100663296;
                    if ((i7 & 512) != 0) {
                        i8 |= 805306368;
                    } else if ((i6 & 805306368) == 0) {
                        if (composerD.R(function3)) {
                            i17 = 536870912;
                        } else {
                            i17 = 268435456;
                        }
                        i8 |= i17;
                    }
                    i18 = i8;
                    if ((306783379 & i18) != 306783378) {
                        z8 = true;
                    } else {
                        z8 = false;
                    }
                    if (composerD.g(z8, i18 & 1)) {
                        composerD.S();
                        if ((i6 & 1) != 0) {
                            if (i22 != 0) {
                                modifier4 = Modifier.INSTANCE;
                            } else {
                                modifier4 = modifier2;
                            }
                            if (i9 != 0) {
                                z10 = true;
                            } else {
                                z10 = z7;
                            }
                            if (i11 != 0) {
                                mVar4 = null;
                            } else {
                                mVar4 = mVar2;
                            }
                            if ((i7 & 16) != 0) {
                                i19 = i18 & (-57345);
                                yVarB = x.f9848a.b(0.0f, 0.0f, 0.0f, 0.0f, 0.0f, composerD, 196608, 31);
                            } else {
                                i19 = i18;
                            }
                            if ((i7 & 32) != 0) {
                                small = s2.f9692a.b(composerD, 6).getSmall();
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
                                wVarA = x.f9848a.a(0L, 0L, 0L, 0L, composerD, 24576, 15);
                                composer3 = composerD;
                                i19 &= -29360129;
                            } else {
                                composer3 = composerD;
                                wVarA = wVar;
                            }
                            if (i15 != 0) {
                                r2VarC = x.f9848a.c();
                            } else {
                                r2VarC = r2Var;
                            }
                            x1Var3 = small;
                            borderStroke4 = borderStroke3;
                            z11 = z10;
                            modifier2 = modifier4;
                            i20 = i19;
                        } else {
                            if (i22 != 0) {
                                modifier4 = Modifier.INSTANCE;
                            } else {
                                modifier4 = modifier2;
                            }
                            if (i9 != 0) {
                                z10 = true;
                            } else {
                                z10 = z7;
                            }
                            if (i11 != 0) {
                                mVar4 = null;
                            } else {
                                mVar4 = mVar2;
                            }
                            if ((i7 & 16) != 0) {
                                i19 = i18 & (-57345);
                                yVarB = x.f9848a.b(0.0f, 0.0f, 0.0f, 0.0f, 0.0f, composerD, 196608, 31);
                            } else {
                                i19 = i18;
                            }
                            if ((i7 & 32) != 0) {
                                small = s2.f9692a.b(composerD, 6).getSmall();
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
                                wVarA = x.f9848a.a(0L, 0L, 0L, 0L, composerD, 24576, 15);
                                composer3 = composerD;
                                i19 &= -29360129;
                            } else {
                                composer3 = composerD;
                                wVarA = wVar;
                            }
                            if (i15 != 0) {
                                r2VarC = x.f9848a.c();
                            } else {
                                r2VarC = r2Var;
                            }
                            x1Var3 = small;
                            borderStroke4 = borderStroke3;
                            z11 = z10;
                            modifier2 = modifier4;
                            i20 = i19;
                        }
                        composer3.J();
                        if (d.P()) {
                            d.Y(-1084573925, i20, -1, "androidx.compose.material.Button (Button.kt:105)");
                        }
                        if (mVar4 == null) {
                            composer3.v(497772480);
                            objO2 = composer3.O();
                            if (objO2 == Composer.INSTANCE.a()) {
                                objO2 = l.a();
                                composer3.I(objO2);
                            }
                            mVar5 = (m) objO2;
                            composer3.t();
                        } else {
                            composer3.v(1401529847);
                            composer3.t();
                            mVar5 = mVar4;
                        }
                        i21 = i20 >> 6;
                        int i25 = (i21 & 14) | ((i20 >> 18) & LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA);
                        n3<i0> n3VarContentColor2 = wVarA.contentColor(z11, composer3, i25);
                        objO = composer3.O();
                        if (objO == Composer.INSTANCE.a()) {
                            objO = new Function1() { // from class: b1.z
                                public final Object invoke(Object obj) {
                                    return Function0.e((f0) obj);
                                }
                            };
                            composer3.I(objO);
                        }
                        Modifier modifierF2 = u.f(modifier2, false, (Function1) objO, 1, null);
                        long value2 = wVarA.backgroundColor(z11, composer3, i25).getValue().getValue();
                        long jP2 = i0.p(d(n3VarContentColor2), 1.0f, 0.0f, 0.0f, 0.0f, 14, null);
                        if (yVarB == null) {
                            composer3.v(498179137);
                            composer3.t();
                            n3VarA = null;
                        } else {
                            composer3.v(1401543616);
                            n3VarA = yVarB.a(z11, mVar5, composer3, i21 & 910);
                            composer3.t();
                        }
                        if (n3VarA != null) {
                            fH = n3VarA.getValue().getValue();
                        } else {
                            fH = h.h(0);
                        }
                        Modifier modifier6 = modifier2;
                        Composer composer5 = composer3;
                        z4.d(function0, modifierF2, z11, x1Var3, value2, jP2, borderStroke4, fH, mVar5, v.e(-20345758, true, new a(n3VarContentColor2, r2VarC, function3), composer3, 54), composer5, (i20 & 14) | 805306368 | (i20 & 896) | (i21 & 7168) | (i20 & 3670016), 0);
                        composer2 = composer5;
                        if (d.P()) {
                            d.X();
                        }
                        y yVar4 = yVarB;
                        r2Var2 = r2VarC;
                        yVar2 = yVar4;
                        wVar2 = wVarA;
                        z9 = z11;
                        x1Var2 = x1Var3;
                        borderStroke2 = borderStroke4;
                        modifier3 = modifier6;
                        mVar3 = mVar4;
                    } else {
                        composer2 = composerD;
                        composer2.r();
                        x1Var2 = x1Var;
                        borderStroke2 = borderStroke;
                        modifier3 = modifier2;
                        z9 = z7;
                        mVar3 = mVar2;
                        yVar2 = yVarB;
                        wVar2 = wVar;
                        r2Var2 = r2Var;
                    }
                    d3VarF = composer2.F();
                    if (d3VarF != null) {
                        d3VarF.a(new Function2() { // from class: b1.a0
                            public final Object invoke(Object obj, Object obj2) {
                                return Function0.f(function0, modifier3, z9, mVar3, yVar2, x1Var2, borderStroke2, wVar2, r2Var2, function3, i6, i7, (Composer) obj, ((Integer) obj2).intValue());
                            }
                        });
                    }
                }
                i8 |= 3072;
                mVar2 = mVar;
                if ((i6 & 24576) == 0) {
                    if ((i7 & 16) == 0) {
                        yVarB = yVar;
                        if (composerD.changed(yVarB)) {
                        }
                        i8 |= i23;
                    } else {
                        yVarB = yVar;
                    }
                    i8 |= i23;
                } else {
                    yVarB = yVar;
                }
                if ((196608 & i6) != 0) {
                    i8 |= ((i7 & 32) == 0 || !composerD.changed(x1Var)) ? 65536 : 131072;
                }
                i13 = i7 & 64;
                if (i13 != 0) {
                    i8 |= 1572864;
                } else if ((i6 & 1572864) == 0) {
                    if (composerD.changed(borderStroke)) {
                        i14 = 1048576;
                    } else {
                        i14 = 524288;
                    }
                    i8 |= i14;
                }
                if ((i6 & 12582912) != 0) {
                    i8 |= ((i7 & 128) == 0 || !composerD.changed(wVar)) ? 4194304 : 8388608;
                }
                i15 = i7 & 256;
                if (i15 != 0) {
                    if ((i6 & 100663296) == 0) {
                        if (composerD.changed(r2Var)) {
                            i16 = 67108864;
                        } else {
                            i16 = 33554432;
                        }
                        i8 |= i16;
                    }
                    if ((i7 & 512) != 0) {
                        i8 |= 805306368;
                    } else if ((i6 & 805306368) == 0) {
                        if (composerD.R(function3)) {
                            i17 = 536870912;
                        } else {
                            i17 = 268435456;
                        }
                        i8 |= i17;
                    }
                    i18 = i8;
                    if ((306783379 & i18) != 306783378) {
                        z8 = true;
                    } else {
                        z8 = false;
                    }
                    if (composerD.g(z8, i18 & 1)) {
                        composerD.S();
                        if ((i6 & 1) != 0) {
                            if (i22 != 0) {
                                modifier4 = Modifier.INSTANCE;
                            } else {
                                modifier4 = modifier2;
                            }
                            if (i9 != 0) {
                                z10 = true;
                            } else {
                                z10 = z7;
                            }
                            if (i11 != 0) {
                                mVar4 = null;
                            } else {
                                mVar4 = mVar2;
                            }
                            if ((i7 & 16) != 0) {
                                i19 = i18 & (-57345);
                                yVarB = x.f9848a.b(0.0f, 0.0f, 0.0f, 0.0f, 0.0f, composerD, 196608, 31);
                            } else {
                                i19 = i18;
                            }
                            if ((i7 & 32) != 0) {
                                small = s2.f9692a.b(composerD, 6).getSmall();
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
                                wVarA = x.f9848a.a(0L, 0L, 0L, 0L, composerD, 24576, 15);
                                composer3 = composerD;
                                i19 &= -29360129;
                            } else {
                                composer3 = composerD;
                                wVarA = wVar;
                            }
                            if (i15 != 0) {
                                r2VarC = x.f9848a.c();
                            } else {
                                r2VarC = r2Var;
                            }
                            x1Var3 = small;
                            borderStroke4 = borderStroke3;
                            z11 = z10;
                            modifier2 = modifier4;
                            i20 = i19;
                        } else {
                            if (i22 != 0) {
                                modifier4 = Modifier.INSTANCE;
                            } else {
                                modifier4 = modifier2;
                            }
                            if (i9 != 0) {
                                z10 = true;
                            } else {
                                z10 = z7;
                            }
                            if (i11 != 0) {
                                mVar4 = null;
                            } else {
                                mVar4 = mVar2;
                            }
                            if ((i7 & 16) != 0) {
                                i19 = i18 & (-57345);
                                yVarB = x.f9848a.b(0.0f, 0.0f, 0.0f, 0.0f, 0.0f, composerD, 196608, 31);
                            } else {
                                i19 = i18;
                            }
                            if ((i7 & 32) != 0) {
                                small = s2.f9692a.b(composerD, 6).getSmall();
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
                                wVarA = x.f9848a.a(0L, 0L, 0L, 0L, composerD, 24576, 15);
                                composer3 = composerD;
                                i19 &= -29360129;
                            } else {
                                composer3 = composerD;
                                wVarA = wVar;
                            }
                            if (i15 != 0) {
                                r2VarC = x.f9848a.c();
                            } else {
                                r2VarC = r2Var;
                            }
                            x1Var3 = small;
                            borderStroke4 = borderStroke3;
                            z11 = z10;
                            modifier2 = modifier4;
                            i20 = i19;
                        }
                        composer3.J();
                        if (d.P()) {
                            d.Y(-1084573925, i20, -1, "androidx.compose.material.Button (Button.kt:105)");
                        }
                        if (mVar4 == null) {
                            composer3.v(497772480);
                            objO2 = composer3.O();
                            if (objO2 == Composer.INSTANCE.a()) {
                                objO2 = l.a();
                                composer3.I(objO2);
                            }
                            mVar5 = (m) objO2;
                            composer3.t();
                        } else {
                            composer3.v(1401529847);
                            composer3.t();
                            mVar5 = mVar4;
                        }
                        i21 = i20 >> 6;
                        int i26 = (i21 & 14) | ((i20 >> 18) & LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA);
                        n3<i0> n3VarContentColor3 = wVarA.contentColor(z11, composer3, i26);
                        objO = composer3.O();
                        if (objO == Composer.INSTANCE.a()) {
                            objO = new Function1() { // from class: b1.z
                                public final Object invoke(Object obj) {
                                    return Function0.e((f0) obj);
                                }
                            };
                            composer3.I(objO);
                        }
                        Modifier modifierF3 = u.f(modifier2, false, (Function1) objO, 1, null);
                        long value3 = wVarA.backgroundColor(z11, composer3, i26).getValue().getValue();
                        long jP3 = i0.p(d(n3VarContentColor3), 1.0f, 0.0f, 0.0f, 0.0f, 14, null);
                        if (yVarB == null) {
                            composer3.v(498179137);
                            composer3.t();
                            n3VarA = null;
                        } else {
                            composer3.v(1401543616);
                            n3VarA = yVarB.a(z11, mVar5, composer3, i21 & 910);
                            composer3.t();
                        }
                        if (n3VarA != null) {
                            fH = n3VarA.getValue().getValue();
                        } else {
                            fH = h.h(0);
                        }
                        Modifier modifier7 = modifier2;
                        Composer composer6 = composer3;
                        z4.d(function0, modifierF3, z11, x1Var3, value3, jP3, borderStroke4, fH, mVar5, v.e(-20345758, true, new a(n3VarContentColor3, r2VarC, function3), composer3, 54), composer6, (i20 & 14) | 805306368 | (i20 & 896) | (i21 & 7168) | (i20 & 3670016), 0);
                        composer2 = composer6;
                        if (d.P()) {
                            d.X();
                        }
                        y yVar5 = yVarB;
                        r2Var2 = r2VarC;
                        yVar2 = yVar5;
                        wVar2 = wVarA;
                        z9 = z11;
                        x1Var2 = x1Var3;
                        borderStroke2 = borderStroke4;
                        modifier3 = modifier7;
                        mVar3 = mVar4;
                    } else {
                        composer2 = composerD;
                        composer2.r();
                        x1Var2 = x1Var;
                        borderStroke2 = borderStroke;
                        modifier3 = modifier2;
                        z9 = z7;
                        mVar3 = mVar2;
                        yVar2 = yVarB;
                        wVar2 = wVar;
                        r2Var2 = r2Var;
                    }
                    d3VarF = composer2.F();
                    if (d3VarF != null) {
                        d3VarF.a(new Function2() { // from class: b1.a0
                            public final Object invoke(Object obj, Object obj2) {
                                return Function0.f(function0, modifier3, z9, mVar3, yVar2, x1Var2, borderStroke2, wVar2, r2Var2, function3, i6, i7, (Composer) obj, ((Integer) obj2).intValue());
                            }
                        });
                    }
                }
                i8 |= 100663296;
                if ((i7 & 512) != 0) {
                    i8 |= 805306368;
                } else if ((i6 & 805306368) == 0) {
                    if (composerD.R(function3)) {
                        i17 = 536870912;
                    } else {
                        i17 = 268435456;
                    }
                    i8 |= i17;
                }
                i18 = i8;
                if ((306783379 & i18) != 306783378) {
                    z8 = true;
                } else {
                    z8 = false;
                }
                if (composerD.g(z8, i18 & 1)) {
                    composerD.S();
                    if ((i6 & 1) != 0) {
                        if (i22 != 0) {
                            modifier4 = Modifier.INSTANCE;
                        } else {
                            modifier4 = modifier2;
                        }
                        if (i9 != 0) {
                            z10 = true;
                        } else {
                            z10 = z7;
                        }
                        if (i11 != 0) {
                            mVar4 = null;
                        } else {
                            mVar4 = mVar2;
                        }
                        if ((i7 & 16) != 0) {
                            i19 = i18 & (-57345);
                            yVarB = x.f9848a.b(0.0f, 0.0f, 0.0f, 0.0f, 0.0f, composerD, 196608, 31);
                        } else {
                            i19 = i18;
                        }
                        if ((i7 & 32) != 0) {
                            small = s2.f9692a.b(composerD, 6).getSmall();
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
                            wVarA = x.f9848a.a(0L, 0L, 0L, 0L, composerD, 24576, 15);
                            composer3 = composerD;
                            i19 &= -29360129;
                        } else {
                            composer3 = composerD;
                            wVarA = wVar;
                        }
                        if (i15 != 0) {
                            r2VarC = x.f9848a.c();
                        } else {
                            r2VarC = r2Var;
                        }
                        x1Var3 = small;
                        borderStroke4 = borderStroke3;
                        z11 = z10;
                        modifier2 = modifier4;
                        i20 = i19;
                    } else {
                        if (i22 != 0) {
                            modifier4 = Modifier.INSTANCE;
                        } else {
                            modifier4 = modifier2;
                        }
                        if (i9 != 0) {
                            z10 = true;
                        } else {
                            z10 = z7;
                        }
                        if (i11 != 0) {
                            mVar4 = null;
                        } else {
                            mVar4 = mVar2;
                        }
                        if ((i7 & 16) != 0) {
                            i19 = i18 & (-57345);
                            yVarB = x.f9848a.b(0.0f, 0.0f, 0.0f, 0.0f, 0.0f, composerD, 196608, 31);
                        } else {
                            i19 = i18;
                        }
                        if ((i7 & 32) != 0) {
                            small = s2.f9692a.b(composerD, 6).getSmall();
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
                            wVarA = x.f9848a.a(0L, 0L, 0L, 0L, composerD, 24576, 15);
                            composer3 = composerD;
                            i19 &= -29360129;
                        } else {
                            composer3 = composerD;
                            wVarA = wVar;
                        }
                        if (i15 != 0) {
                            r2VarC = x.f9848a.c();
                        } else {
                            r2VarC = r2Var;
                        }
                        x1Var3 = small;
                        borderStroke4 = borderStroke3;
                        z11 = z10;
                        modifier2 = modifier4;
                        i20 = i19;
                    }
                    composer3.J();
                    if (d.P()) {
                        d.Y(-1084573925, i20, -1, "androidx.compose.material.Button (Button.kt:105)");
                    }
                    if (mVar4 == null) {
                        composer3.v(497772480);
                        objO2 = composer3.O();
                        if (objO2 == Composer.INSTANCE.a()) {
                            objO2 = l.a();
                            composer3.I(objO2);
                        }
                        mVar5 = (m) objO2;
                        composer3.t();
                    } else {
                        composer3.v(1401529847);
                        composer3.t();
                        mVar5 = mVar4;
                    }
                    i21 = i20 >> 6;
                    int i27 = (i21 & 14) | ((i20 >> 18) & LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA);
                    n3<i0> n3VarContentColor4 = wVarA.contentColor(z11, composer3, i27);
                    objO = composer3.O();
                    if (objO == Composer.INSTANCE.a()) {
                        objO = new Function1() { // from class: b1.z
                            public final Object invoke(Object obj) {
                                return Function0.e((f0) obj);
                            }
                        };
                        composer3.I(objO);
                    }
                    Modifier modifierF4 = u.f(modifier2, false, (Function1) objO, 1, null);
                    long value4 = wVarA.backgroundColor(z11, composer3, i27).getValue().getValue();
                    long jP4 = i0.p(d(n3VarContentColor4), 1.0f, 0.0f, 0.0f, 0.0f, 14, null);
                    if (yVarB == null) {
                        composer3.v(498179137);
                        composer3.t();
                        n3VarA = null;
                    } else {
                        composer3.v(1401543616);
                        n3VarA = yVarB.a(z11, mVar5, composer3, i21 & 910);
                        composer3.t();
                    }
                    if (n3VarA != null) {
                        fH = n3VarA.getValue().getValue();
                    } else {
                        fH = h.h(0);
                    }
                    Modifier modifier8 = modifier2;
                    Composer composer7 = composer3;
                    z4.d(function0, modifierF4, z11, x1Var3, value4, jP4, borderStroke4, fH, mVar5, v.e(-20345758, true, new a(n3VarContentColor4, r2VarC, function3), composer3, 54), composer7, (i20 & 14) | 805306368 | (i20 & 896) | (i21 & 7168) | (i20 & 3670016), 0);
                    composer2 = composer7;
                    if (d.P()) {
                        d.X();
                    }
                    y yVar6 = yVarB;
                    r2Var2 = r2VarC;
                    yVar2 = yVar6;
                    wVar2 = wVarA;
                    z9 = z11;
                    x1Var2 = x1Var3;
                    borderStroke2 = borderStroke4;
                    modifier3 = modifier8;
                    mVar3 = mVar4;
                } else {
                    composer2 = composerD;
                    composer2.r();
                    x1Var2 = x1Var;
                    borderStroke2 = borderStroke;
                    modifier3 = modifier2;
                    z9 = z7;
                    mVar3 = mVar2;
                    yVar2 = yVarB;
                    wVar2 = wVar;
                    r2Var2 = r2Var;
                }
                d3VarF = composer2.F();
                if (d3VarF != null) {
                    d3VarF.a(new Function2() { // from class: b1.a0
                        public final Object invoke(Object obj, Object obj2) {
                            return Function0.f(function0, modifier3, z9, mVar3, yVar2, x1Var2, borderStroke2, wVar2, r2Var2, function3, i6, i7, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i8 |= 384;
            z7 = z6;
            i11 = i7 & 8;
            if (i11 != 0) {
                if ((i6 & 3072) == 0) {
                    mVar2 = mVar;
                    if (composerD.changed(mVar2)) {
                        i12 = 2048;
                    } else {
                        i12 = 1024;
                    }
                    i8 |= i12;
                }
                if ((i6 & 24576) == 0) {
                    if ((i7 & 16) == 0) {
                        yVarB = yVar;
                        if (composerD.changed(yVarB)) {
                        }
                        i8 |= i23;
                    } else {
                        yVarB = yVar;
                    }
                    i8 |= i23;
                } else {
                    yVarB = yVar;
                }
                if ((196608 & i6) != 0) {
                    i8 |= ((i7 & 32) == 0 || !composerD.changed(x1Var)) ? 65536 : 131072;
                }
                i13 = i7 & 64;
                if (i13 != 0) {
                    i8 |= 1572864;
                } else if ((i6 & 1572864) == 0) {
                    if (composerD.changed(borderStroke)) {
                        i14 = 1048576;
                    } else {
                        i14 = 524288;
                    }
                    i8 |= i14;
                }
                if ((i6 & 12582912) != 0) {
                    i8 |= ((i7 & 128) == 0 || !composerD.changed(wVar)) ? 4194304 : 8388608;
                }
                i15 = i7 & 256;
                if (i15 != 0) {
                    if ((i6 & 100663296) == 0) {
                        if (composerD.changed(r2Var)) {
                            i16 = 67108864;
                        } else {
                            i16 = 33554432;
                        }
                        i8 |= i16;
                    }
                    if ((i7 & 512) != 0) {
                        i8 |= 805306368;
                    } else if ((i6 & 805306368) == 0) {
                        if (composerD.R(function3)) {
                            i17 = 536870912;
                        } else {
                            i17 = 268435456;
                        }
                        i8 |= i17;
                    }
                    i18 = i8;
                    if ((306783379 & i18) != 306783378) {
                        z8 = true;
                    } else {
                        z8 = false;
                    }
                    if (composerD.g(z8, i18 & 1)) {
                        composerD.S();
                        if ((i6 & 1) != 0) {
                            if (i22 != 0) {
                                modifier4 = Modifier.INSTANCE;
                            } else {
                                modifier4 = modifier2;
                            }
                            if (i9 != 0) {
                                z10 = true;
                            } else {
                                z10 = z7;
                            }
                            if (i11 != 0) {
                                mVar4 = null;
                            } else {
                                mVar4 = mVar2;
                            }
                            if ((i7 & 16) != 0) {
                                i19 = i18 & (-57345);
                                yVarB = x.f9848a.b(0.0f, 0.0f, 0.0f, 0.0f, 0.0f, composerD, 196608, 31);
                            } else {
                                i19 = i18;
                            }
                            if ((i7 & 32) != 0) {
                                small = s2.f9692a.b(composerD, 6).getSmall();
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
                                wVarA = x.f9848a.a(0L, 0L, 0L, 0L, composerD, 24576, 15);
                                composer3 = composerD;
                                i19 &= -29360129;
                            } else {
                                composer3 = composerD;
                                wVarA = wVar;
                            }
                            if (i15 != 0) {
                                r2VarC = x.f9848a.c();
                            } else {
                                r2VarC = r2Var;
                            }
                            x1Var3 = small;
                            borderStroke4 = borderStroke3;
                            z11 = z10;
                            modifier2 = modifier4;
                            i20 = i19;
                        } else {
                            if (i22 != 0) {
                                modifier4 = Modifier.INSTANCE;
                            } else {
                                modifier4 = modifier2;
                            }
                            if (i9 != 0) {
                                z10 = true;
                            } else {
                                z10 = z7;
                            }
                            if (i11 != 0) {
                                mVar4 = null;
                            } else {
                                mVar4 = mVar2;
                            }
                            if ((i7 & 16) != 0) {
                                i19 = i18 & (-57345);
                                yVarB = x.f9848a.b(0.0f, 0.0f, 0.0f, 0.0f, 0.0f, composerD, 196608, 31);
                            } else {
                                i19 = i18;
                            }
                            if ((i7 & 32) != 0) {
                                small = s2.f9692a.b(composerD, 6).getSmall();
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
                                wVarA = x.f9848a.a(0L, 0L, 0L, 0L, composerD, 24576, 15);
                                composer3 = composerD;
                                i19 &= -29360129;
                            } else {
                                composer3 = composerD;
                                wVarA = wVar;
                            }
                            if (i15 != 0) {
                                r2VarC = x.f9848a.c();
                            } else {
                                r2VarC = r2Var;
                            }
                            x1Var3 = small;
                            borderStroke4 = borderStroke3;
                            z11 = z10;
                            modifier2 = modifier4;
                            i20 = i19;
                        }
                        composer3.J();
                        if (d.P()) {
                            d.Y(-1084573925, i20, -1, "androidx.compose.material.Button (Button.kt:105)");
                        }
                        if (mVar4 == null) {
                            composer3.v(497772480);
                            objO2 = composer3.O();
                            if (objO2 == Composer.INSTANCE.a()) {
                                objO2 = l.a();
                                composer3.I(objO2);
                            }
                            mVar5 = (m) objO2;
                            composer3.t();
                        } else {
                            composer3.v(1401529847);
                            composer3.t();
                            mVar5 = mVar4;
                        }
                        i21 = i20 >> 6;
                        int i28 = (i21 & 14) | ((i20 >> 18) & LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA);
                        n3<i0> n3VarContentColor5 = wVarA.contentColor(z11, composer3, i28);
                        objO = composer3.O();
                        if (objO == Composer.INSTANCE.a()) {
                            objO = new Function1() { // from class: b1.z
                                public final Object invoke(Object obj) {
                                    return Function0.e((f0) obj);
                                }
                            };
                            composer3.I(objO);
                        }
                        Modifier modifierF5 = u.f(modifier2, false, (Function1) objO, 1, null);
                        long value5 = wVarA.backgroundColor(z11, composer3, i28).getValue().getValue();
                        long jP5 = i0.p(d(n3VarContentColor5), 1.0f, 0.0f, 0.0f, 0.0f, 14, null);
                        if (yVarB == null) {
                            composer3.v(498179137);
                            composer3.t();
                            n3VarA = null;
                        } else {
                            composer3.v(1401543616);
                            n3VarA = yVarB.a(z11, mVar5, composer3, i21 & 910);
                            composer3.t();
                        }
                        if (n3VarA != null) {
                            fH = n3VarA.getValue().getValue();
                        } else {
                            fH = h.h(0);
                        }
                        Modifier modifier9 = modifier2;
                        Composer composer8 = composer3;
                        z4.d(function0, modifierF5, z11, x1Var3, value5, jP5, borderStroke4, fH, mVar5, v.e(-20345758, true, new a(n3VarContentColor5, r2VarC, function3), composer3, 54), composer8, (i20 & 14) | 805306368 | (i20 & 896) | (i21 & 7168) | (i20 & 3670016), 0);
                        composer2 = composer8;
                        if (d.P()) {
                            d.X();
                        }
                        y yVar7 = yVarB;
                        r2Var2 = r2VarC;
                        yVar2 = yVar7;
                        wVar2 = wVarA;
                        z9 = z11;
                        x1Var2 = x1Var3;
                        borderStroke2 = borderStroke4;
                        modifier3 = modifier9;
                        mVar3 = mVar4;
                    } else {
                        composer2 = composerD;
                        composer2.r();
                        x1Var2 = x1Var;
                        borderStroke2 = borderStroke;
                        modifier3 = modifier2;
                        z9 = z7;
                        mVar3 = mVar2;
                        yVar2 = yVarB;
                        wVar2 = wVar;
                        r2Var2 = r2Var;
                    }
                    d3VarF = composer2.F();
                    if (d3VarF != null) {
                        d3VarF.a(new Function2() { // from class: b1.a0
                            public final Object invoke(Object obj, Object obj2) {
                                return Function0.f(function0, modifier3, z9, mVar3, yVar2, x1Var2, borderStroke2, wVar2, r2Var2, function3, i6, i7, (Composer) obj, ((Integer) obj2).intValue());
                            }
                        });
                    }
                }
                i8 |= 100663296;
                if ((i7 & 512) != 0) {
                    i8 |= 805306368;
                } else if ((i6 & 805306368) == 0) {
                    if (composerD.R(function3)) {
                        i17 = 536870912;
                    } else {
                        i17 = 268435456;
                    }
                    i8 |= i17;
                }
                i18 = i8;
                if ((306783379 & i18) != 306783378) {
                    z8 = true;
                } else {
                    z8 = false;
                }
                if (composerD.g(z8, i18 & 1)) {
                    composerD.S();
                    if ((i6 & 1) != 0) {
                        if (i22 != 0) {
                            modifier4 = Modifier.INSTANCE;
                        } else {
                            modifier4 = modifier2;
                        }
                        if (i9 != 0) {
                            z10 = true;
                        } else {
                            z10 = z7;
                        }
                        if (i11 != 0) {
                            mVar4 = null;
                        } else {
                            mVar4 = mVar2;
                        }
                        if ((i7 & 16) != 0) {
                            i19 = i18 & (-57345);
                            yVarB = x.f9848a.b(0.0f, 0.0f, 0.0f, 0.0f, 0.0f, composerD, 196608, 31);
                        } else {
                            i19 = i18;
                        }
                        if ((i7 & 32) != 0) {
                            small = s2.f9692a.b(composerD, 6).getSmall();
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
                            wVarA = x.f9848a.a(0L, 0L, 0L, 0L, composerD, 24576, 15);
                            composer3 = composerD;
                            i19 &= -29360129;
                        } else {
                            composer3 = composerD;
                            wVarA = wVar;
                        }
                        if (i15 != 0) {
                            r2VarC = x.f9848a.c();
                        } else {
                            r2VarC = r2Var;
                        }
                        x1Var3 = small;
                        borderStroke4 = borderStroke3;
                        z11 = z10;
                        modifier2 = modifier4;
                        i20 = i19;
                    } else {
                        if (i22 != 0) {
                            modifier4 = Modifier.INSTANCE;
                        } else {
                            modifier4 = modifier2;
                        }
                        if (i9 != 0) {
                            z10 = true;
                        } else {
                            z10 = z7;
                        }
                        if (i11 != 0) {
                            mVar4 = null;
                        } else {
                            mVar4 = mVar2;
                        }
                        if ((i7 & 16) != 0) {
                            i19 = i18 & (-57345);
                            yVarB = x.f9848a.b(0.0f, 0.0f, 0.0f, 0.0f, 0.0f, composerD, 196608, 31);
                        } else {
                            i19 = i18;
                        }
                        if ((i7 & 32) != 0) {
                            small = s2.f9692a.b(composerD, 6).getSmall();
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
                            wVarA = x.f9848a.a(0L, 0L, 0L, 0L, composerD, 24576, 15);
                            composer3 = composerD;
                            i19 &= -29360129;
                        } else {
                            composer3 = composerD;
                            wVarA = wVar;
                        }
                        if (i15 != 0) {
                            r2VarC = x.f9848a.c();
                        } else {
                            r2VarC = r2Var;
                        }
                        x1Var3 = small;
                        borderStroke4 = borderStroke3;
                        z11 = z10;
                        modifier2 = modifier4;
                        i20 = i19;
                    }
                    composer3.J();
                    if (d.P()) {
                        d.Y(-1084573925, i20, -1, "androidx.compose.material.Button (Button.kt:105)");
                    }
                    if (mVar4 == null) {
                        composer3.v(497772480);
                        objO2 = composer3.O();
                        if (objO2 == Composer.INSTANCE.a()) {
                            objO2 = l.a();
                            composer3.I(objO2);
                        }
                        mVar5 = (m) objO2;
                        composer3.t();
                    } else {
                        composer3.v(1401529847);
                        composer3.t();
                        mVar5 = mVar4;
                    }
                    i21 = i20 >> 6;
                    int i29 = (i21 & 14) | ((i20 >> 18) & LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA);
                    n3<i0> n3VarContentColor6 = wVarA.contentColor(z11, composer3, i29);
                    objO = composer3.O();
                    if (objO == Composer.INSTANCE.a()) {
                        objO = new Function1() { // from class: b1.z
                            public final Object invoke(Object obj) {
                                return Function0.e((f0) obj);
                            }
                        };
                        composer3.I(objO);
                    }
                    Modifier modifierF6 = u.f(modifier2, false, (Function1) objO, 1, null);
                    long value6 = wVarA.backgroundColor(z11, composer3, i29).getValue().getValue();
                    long jP6 = i0.p(d(n3VarContentColor6), 1.0f, 0.0f, 0.0f, 0.0f, 14, null);
                    if (yVarB == null) {
                        composer3.v(498179137);
                        composer3.t();
                        n3VarA = null;
                    } else {
                        composer3.v(1401543616);
                        n3VarA = yVarB.a(z11, mVar5, composer3, i21 & 910);
                        composer3.t();
                    }
                    if (n3VarA != null) {
                        fH = n3VarA.getValue().getValue();
                    } else {
                        fH = h.h(0);
                    }
                    Modifier modifier10 = modifier2;
                    Composer composer9 = composer3;
                    z4.d(function0, modifierF6, z11, x1Var3, value6, jP6, borderStroke4, fH, mVar5, v.e(-20345758, true, new a(n3VarContentColor6, r2VarC, function3), composer3, 54), composer9, (i20 & 14) | 805306368 | (i20 & 896) | (i21 & 7168) | (i20 & 3670016), 0);
                    composer2 = composer9;
                    if (d.P()) {
                        d.X();
                    }
                    y yVar8 = yVarB;
                    r2Var2 = r2VarC;
                    yVar2 = yVar8;
                    wVar2 = wVarA;
                    z9 = z11;
                    x1Var2 = x1Var3;
                    borderStroke2 = borderStroke4;
                    modifier3 = modifier10;
                    mVar3 = mVar4;
                } else {
                    composer2 = composerD;
                    composer2.r();
                    x1Var2 = x1Var;
                    borderStroke2 = borderStroke;
                    modifier3 = modifier2;
                    z9 = z7;
                    mVar3 = mVar2;
                    yVar2 = yVarB;
                    wVar2 = wVar;
                    r2Var2 = r2Var;
                }
                d3VarF = composer2.F();
                if (d3VarF != null) {
                    d3VarF.a(new Function2() { // from class: b1.a0
                        public final Object invoke(Object obj, Object obj2) {
                            return Function0.f(function0, modifier3, z9, mVar3, yVar2, x1Var2, borderStroke2, wVar2, r2Var2, function3, i6, i7, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i8 |= 3072;
            mVar2 = mVar;
            if ((i6 & 24576) == 0) {
                if ((i7 & 16) == 0) {
                    yVarB = yVar;
                    if (composerD.changed(yVarB)) {
                    }
                    i8 |= i23;
                } else {
                    yVarB = yVar;
                }
                i8 |= i23;
            } else {
                yVarB = yVar;
            }
            if ((196608 & i6) != 0) {
                i8 |= ((i7 & 32) == 0 || !composerD.changed(x1Var)) ? 65536 : 131072;
            }
            i13 = i7 & 64;
            if (i13 != 0) {
                i8 |= 1572864;
            } else if ((i6 & 1572864) == 0) {
                if (composerD.changed(borderStroke)) {
                    i14 = 1048576;
                } else {
                    i14 = 524288;
                }
                i8 |= i14;
            }
            if ((i6 & 12582912) != 0) {
                i8 |= ((i7 & 128) == 0 || !composerD.changed(wVar)) ? 4194304 : 8388608;
            }
            i15 = i7 & 256;
            if (i15 != 0) {
                if ((i6 & 100663296) == 0) {
                    if (composerD.changed(r2Var)) {
                        i16 = 67108864;
                    } else {
                        i16 = 33554432;
                    }
                    i8 |= i16;
                }
                if ((i7 & 512) != 0) {
                    i8 |= 805306368;
                } else if ((i6 & 805306368) == 0) {
                    if (composerD.R(function3)) {
                        i17 = 536870912;
                    } else {
                        i17 = 268435456;
                    }
                    i8 |= i17;
                }
                i18 = i8;
                if ((306783379 & i18) != 306783378) {
                    z8 = true;
                } else {
                    z8 = false;
                }
                if (composerD.g(z8, i18 & 1)) {
                    composerD.S();
                    if ((i6 & 1) != 0) {
                        if (i22 != 0) {
                            modifier4 = Modifier.INSTANCE;
                        } else {
                            modifier4 = modifier2;
                        }
                        if (i9 != 0) {
                            z10 = true;
                        } else {
                            z10 = z7;
                        }
                        if (i11 != 0) {
                            mVar4 = null;
                        } else {
                            mVar4 = mVar2;
                        }
                        if ((i7 & 16) != 0) {
                            i19 = i18 & (-57345);
                            yVarB = x.f9848a.b(0.0f, 0.0f, 0.0f, 0.0f, 0.0f, composerD, 196608, 31);
                        } else {
                            i19 = i18;
                        }
                        if ((i7 & 32) != 0) {
                            small = s2.f9692a.b(composerD, 6).getSmall();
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
                            wVarA = x.f9848a.a(0L, 0L, 0L, 0L, composerD, 24576, 15);
                            composer3 = composerD;
                            i19 &= -29360129;
                        } else {
                            composer3 = composerD;
                            wVarA = wVar;
                        }
                        if (i15 != 0) {
                            r2VarC = x.f9848a.c();
                        } else {
                            r2VarC = r2Var;
                        }
                        x1Var3 = small;
                        borderStroke4 = borderStroke3;
                        z11 = z10;
                        modifier2 = modifier4;
                        i20 = i19;
                    } else {
                        if (i22 != 0) {
                            modifier4 = Modifier.INSTANCE;
                        } else {
                            modifier4 = modifier2;
                        }
                        if (i9 != 0) {
                            z10 = true;
                        } else {
                            z10 = z7;
                        }
                        if (i11 != 0) {
                            mVar4 = null;
                        } else {
                            mVar4 = mVar2;
                        }
                        if ((i7 & 16) != 0) {
                            i19 = i18 & (-57345);
                            yVarB = x.f9848a.b(0.0f, 0.0f, 0.0f, 0.0f, 0.0f, composerD, 196608, 31);
                        } else {
                            i19 = i18;
                        }
                        if ((i7 & 32) != 0) {
                            small = s2.f9692a.b(composerD, 6).getSmall();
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
                            wVarA = x.f9848a.a(0L, 0L, 0L, 0L, composerD, 24576, 15);
                            composer3 = composerD;
                            i19 &= -29360129;
                        } else {
                            composer3 = composerD;
                            wVarA = wVar;
                        }
                        if (i15 != 0) {
                            r2VarC = x.f9848a.c();
                        } else {
                            r2VarC = r2Var;
                        }
                        x1Var3 = small;
                        borderStroke4 = borderStroke3;
                        z11 = z10;
                        modifier2 = modifier4;
                        i20 = i19;
                    }
                    composer3.J();
                    if (d.P()) {
                        d.Y(-1084573925, i20, -1, "androidx.compose.material.Button (Button.kt:105)");
                    }
                    if (mVar4 == null) {
                        composer3.v(497772480);
                        objO2 = composer3.O();
                        if (objO2 == Composer.INSTANCE.a()) {
                            objO2 = l.a();
                            composer3.I(objO2);
                        }
                        mVar5 = (m) objO2;
                        composer3.t();
                    } else {
                        composer3.v(1401529847);
                        composer3.t();
                        mVar5 = mVar4;
                    }
                    i21 = i20 >> 6;
                    int i210 = (i21 & 14) | ((i20 >> 18) & LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA);
                    n3<i0> n3VarContentColor7 = wVarA.contentColor(z11, composer3, i210);
                    objO = composer3.O();
                    if (objO == Composer.INSTANCE.a()) {
                        objO = new Function1() { // from class: b1.z
                            public final Object invoke(Object obj) {
                                return Function0.e((f0) obj);
                            }
                        };
                        composer3.I(objO);
                    }
                    Modifier modifierF7 = u.f(modifier2, false, (Function1) objO, 1, null);
                    long value7 = wVarA.backgroundColor(z11, composer3, i210).getValue().getValue();
                    long jP7 = i0.p(d(n3VarContentColor7), 1.0f, 0.0f, 0.0f, 0.0f, 14, null);
                    if (yVarB == null) {
                        composer3.v(498179137);
                        composer3.t();
                        n3VarA = null;
                    } else {
                        composer3.v(1401543616);
                        n3VarA = yVarB.a(z11, mVar5, composer3, i21 & 910);
                        composer3.t();
                    }
                    if (n3VarA != null) {
                        fH = n3VarA.getValue().getValue();
                    } else {
                        fH = h.h(0);
                    }
                    Modifier modifier11 = modifier2;
                    Composer composer10 = composer3;
                    z4.d(function0, modifierF7, z11, x1Var3, value7, jP7, borderStroke4, fH, mVar5, v.e(-20345758, true, new a(n3VarContentColor7, r2VarC, function3), composer3, 54), composer10, (i20 & 14) | 805306368 | (i20 & 896) | (i21 & 7168) | (i20 & 3670016), 0);
                    composer2 = composer10;
                    if (d.P()) {
                        d.X();
                    }
                    y yVar9 = yVarB;
                    r2Var2 = r2VarC;
                    yVar2 = yVar9;
                    wVar2 = wVarA;
                    z9 = z11;
                    x1Var2 = x1Var3;
                    borderStroke2 = borderStroke4;
                    modifier3 = modifier11;
                    mVar3 = mVar4;
                } else {
                    composer2 = composerD;
                    composer2.r();
                    x1Var2 = x1Var;
                    borderStroke2 = borderStroke;
                    modifier3 = modifier2;
                    z9 = z7;
                    mVar3 = mVar2;
                    yVar2 = yVarB;
                    wVar2 = wVar;
                    r2Var2 = r2Var;
                }
                d3VarF = composer2.F();
                if (d3VarF != null) {
                    d3VarF.a(new Function2() { // from class: b1.a0
                        public final Object invoke(Object obj, Object obj2) {
                            return Function0.f(function0, modifier3, z9, mVar3, yVar2, x1Var2, borderStroke2, wVar2, r2Var2, function3, i6, i7, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i8 |= 100663296;
            if ((i7 & 512) != 0) {
                i8 |= 805306368;
            } else if ((i6 & 805306368) == 0) {
                if (composerD.R(function3)) {
                    i17 = 536870912;
                } else {
                    i17 = 268435456;
                }
                i8 |= i17;
            }
            i18 = i8;
            if ((306783379 & i18) != 306783378) {
                z8 = true;
            } else {
                z8 = false;
            }
            if (composerD.g(z8, i18 & 1)) {
                composerD.S();
                if ((i6 & 1) != 0) {
                    if (i22 != 0) {
                        modifier4 = Modifier.INSTANCE;
                    } else {
                        modifier4 = modifier2;
                    }
                    if (i9 != 0) {
                        z10 = true;
                    } else {
                        z10 = z7;
                    }
                    if (i11 != 0) {
                        mVar4 = null;
                    } else {
                        mVar4 = mVar2;
                    }
                    if ((i7 & 16) != 0) {
                        i19 = i18 & (-57345);
                        yVarB = x.f9848a.b(0.0f, 0.0f, 0.0f, 0.0f, 0.0f, composerD, 196608, 31);
                    } else {
                        i19 = i18;
                    }
                    if ((i7 & 32) != 0) {
                        small = s2.f9692a.b(composerD, 6).getSmall();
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
                        wVarA = x.f9848a.a(0L, 0L, 0L, 0L, composerD, 24576, 15);
                        composer3 = composerD;
                        i19 &= -29360129;
                    } else {
                        composer3 = composerD;
                        wVarA = wVar;
                    }
                    if (i15 != 0) {
                        r2VarC = x.f9848a.c();
                    } else {
                        r2VarC = r2Var;
                    }
                    x1Var3 = small;
                    borderStroke4 = borderStroke3;
                    z11 = z10;
                    modifier2 = modifier4;
                    i20 = i19;
                } else {
                    if (i22 != 0) {
                        modifier4 = Modifier.INSTANCE;
                    } else {
                        modifier4 = modifier2;
                    }
                    if (i9 != 0) {
                        z10 = true;
                    } else {
                        z10 = z7;
                    }
                    if (i11 != 0) {
                        mVar4 = null;
                    } else {
                        mVar4 = mVar2;
                    }
                    if ((i7 & 16) != 0) {
                        i19 = i18 & (-57345);
                        yVarB = x.f9848a.b(0.0f, 0.0f, 0.0f, 0.0f, 0.0f, composerD, 196608, 31);
                    } else {
                        i19 = i18;
                    }
                    if ((i7 & 32) != 0) {
                        small = s2.f9692a.b(composerD, 6).getSmall();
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
                        wVarA = x.f9848a.a(0L, 0L, 0L, 0L, composerD, 24576, 15);
                        composer3 = composerD;
                        i19 &= -29360129;
                    } else {
                        composer3 = composerD;
                        wVarA = wVar;
                    }
                    if (i15 != 0) {
                        r2VarC = x.f9848a.c();
                    } else {
                        r2VarC = r2Var;
                    }
                    x1Var3 = small;
                    borderStroke4 = borderStroke3;
                    z11 = z10;
                    modifier2 = modifier4;
                    i20 = i19;
                }
                composer3.J();
                if (d.P()) {
                    d.Y(-1084573925, i20, -1, "androidx.compose.material.Button (Button.kt:105)");
                }
                if (mVar4 == null) {
                    composer3.v(497772480);
                    objO2 = composer3.O();
                    if (objO2 == Composer.INSTANCE.a()) {
                        objO2 = l.a();
                        composer3.I(objO2);
                    }
                    mVar5 = (m) objO2;
                    composer3.t();
                } else {
                    composer3.v(1401529847);
                    composer3.t();
                    mVar5 = mVar4;
                }
                i21 = i20 >> 6;
                int i211 = (i21 & 14) | ((i20 >> 18) & LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA);
                n3<i0> n3VarContentColor8 = wVarA.contentColor(z11, composer3, i211);
                objO = composer3.O();
                if (objO == Composer.INSTANCE.a()) {
                    objO = new Function1() { // from class: b1.z
                        public final Object invoke(Object obj) {
                            return Function0.e((f0) obj);
                        }
                    };
                    composer3.I(objO);
                }
                Modifier modifierF8 = u.f(modifier2, false, (Function1) objO, 1, null);
                long value8 = wVarA.backgroundColor(z11, composer3, i211).getValue().getValue();
                long jP8 = i0.p(d(n3VarContentColor8), 1.0f, 0.0f, 0.0f, 0.0f, 14, null);
                if (yVarB == null) {
                    composer3.v(498179137);
                    composer3.t();
                    n3VarA = null;
                } else {
                    composer3.v(1401543616);
                    n3VarA = yVarB.a(z11, mVar5, composer3, i21 & 910);
                    composer3.t();
                }
                if (n3VarA != null) {
                    fH = n3VarA.getValue().getValue();
                } else {
                    fH = h.h(0);
                }
                Modifier modifier12 = modifier2;
                Composer composer11 = composer3;
                z4.d(function0, modifierF8, z11, x1Var3, value8, jP8, borderStroke4, fH, mVar5, v.e(-20345758, true, new a(n3VarContentColor8, r2VarC, function3), composer3, 54), composer11, (i20 & 14) | 805306368 | (i20 & 896) | (i21 & 7168) | (i20 & 3670016), 0);
                composer2 = composer11;
                if (d.P()) {
                    d.X();
                }
                y yVar10 = yVarB;
                r2Var2 = r2VarC;
                yVar2 = yVar10;
                wVar2 = wVarA;
                z9 = z11;
                x1Var2 = x1Var3;
                borderStroke2 = borderStroke4;
                modifier3 = modifier12;
                mVar3 = mVar4;
            } else {
                composer2 = composerD;
                composer2.r();
                x1Var2 = x1Var;
                borderStroke2 = borderStroke;
                modifier3 = modifier2;
                z9 = z7;
                mVar3 = mVar2;
                yVar2 = yVarB;
                wVar2 = wVar;
                r2Var2 = r2Var;
            }
            d3VarF = composer2.F();
            if (d3VarF != null) {
                d3VarF.a(new Function2() { // from class: b1.a0
                    public final Object invoke(Object obj, Object obj2) {
                        return Function0.f(function0, modifier3, z9, mVar3, yVar2, x1Var2, borderStroke2, wVar2, r2Var2, function3, i6, i7, (Composer) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i8 |= 48;
        modifier2 = modifier;
        i9 = i7 & 4;
        if (i9 != 0) {
            if ((i6 & 384) == 0) {
                z7 = z6;
                if (composerD.w(z7)) {
                    i10 = 256;
                } else {
                    i10 = 128;
                }
                i8 |= i10;
            }
            i11 = i7 & 8;
            if (i11 != 0) {
                if ((i6 & 3072) == 0) {
                    mVar2 = mVar;
                    if (composerD.changed(mVar2)) {
                        i12 = 2048;
                    } else {
                        i12 = 1024;
                    }
                    i8 |= i12;
                }
                if ((i6 & 24576) == 0) {
                    if ((i7 & 16) == 0) {
                        yVarB = yVar;
                        if (composerD.changed(yVarB)) {
                        }
                        i8 |= i23;
                    } else {
                        yVarB = yVar;
                    }
                    i8 |= i23;
                } else {
                    yVarB = yVar;
                }
                if ((196608 & i6) != 0) {
                    i8 |= ((i7 & 32) == 0 || !composerD.changed(x1Var)) ? 65536 : 131072;
                }
                i13 = i7 & 64;
                if (i13 != 0) {
                    i8 |= 1572864;
                } else if ((i6 & 1572864) == 0) {
                    if (composerD.changed(borderStroke)) {
                        i14 = 1048576;
                    } else {
                        i14 = 524288;
                    }
                    i8 |= i14;
                }
                if ((i6 & 12582912) != 0) {
                    i8 |= ((i7 & 128) == 0 || !composerD.changed(wVar)) ? 4194304 : 8388608;
                }
                i15 = i7 & 256;
                if (i15 != 0) {
                    if ((i6 & 100663296) == 0) {
                        if (composerD.changed(r2Var)) {
                            i16 = 67108864;
                        } else {
                            i16 = 33554432;
                        }
                        i8 |= i16;
                    }
                    if ((i7 & 512) != 0) {
                        i8 |= 805306368;
                    } else if ((i6 & 805306368) == 0) {
                        if (composerD.R(function3)) {
                            i17 = 536870912;
                        } else {
                            i17 = 268435456;
                        }
                        i8 |= i17;
                    }
                    i18 = i8;
                    if ((306783379 & i18) != 306783378) {
                        z8 = true;
                    } else {
                        z8 = false;
                    }
                    if (composerD.g(z8, i18 & 1)) {
                        composerD.S();
                        if ((i6 & 1) != 0) {
                            if (i22 != 0) {
                                modifier4 = Modifier.INSTANCE;
                            } else {
                                modifier4 = modifier2;
                            }
                            if (i9 != 0) {
                                z10 = true;
                            } else {
                                z10 = z7;
                            }
                            if (i11 != 0) {
                                mVar4 = null;
                            } else {
                                mVar4 = mVar2;
                            }
                            if ((i7 & 16) != 0) {
                                i19 = i18 & (-57345);
                                yVarB = x.f9848a.b(0.0f, 0.0f, 0.0f, 0.0f, 0.0f, composerD, 196608, 31);
                            } else {
                                i19 = i18;
                            }
                            if ((i7 & 32) != 0) {
                                small = s2.f9692a.b(composerD, 6).getSmall();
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
                                wVarA = x.f9848a.a(0L, 0L, 0L, 0L, composerD, 24576, 15);
                                composer3 = composerD;
                                i19 &= -29360129;
                            } else {
                                composer3 = composerD;
                                wVarA = wVar;
                            }
                            if (i15 != 0) {
                                r2VarC = x.f9848a.c();
                            } else {
                                r2VarC = r2Var;
                            }
                            x1Var3 = small;
                            borderStroke4 = borderStroke3;
                            z11 = z10;
                            modifier2 = modifier4;
                            i20 = i19;
                        } else {
                            if (i22 != 0) {
                                modifier4 = Modifier.INSTANCE;
                            } else {
                                modifier4 = modifier2;
                            }
                            if (i9 != 0) {
                                z10 = true;
                            } else {
                                z10 = z7;
                            }
                            if (i11 != 0) {
                                mVar4 = null;
                            } else {
                                mVar4 = mVar2;
                            }
                            if ((i7 & 16) != 0) {
                                i19 = i18 & (-57345);
                                yVarB = x.f9848a.b(0.0f, 0.0f, 0.0f, 0.0f, 0.0f, composerD, 196608, 31);
                            } else {
                                i19 = i18;
                            }
                            if ((i7 & 32) != 0) {
                                small = s2.f9692a.b(composerD, 6).getSmall();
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
                                wVarA = x.f9848a.a(0L, 0L, 0L, 0L, composerD, 24576, 15);
                                composer3 = composerD;
                                i19 &= -29360129;
                            } else {
                                composer3 = composerD;
                                wVarA = wVar;
                            }
                            if (i15 != 0) {
                                r2VarC = x.f9848a.c();
                            } else {
                                r2VarC = r2Var;
                            }
                            x1Var3 = small;
                            borderStroke4 = borderStroke3;
                            z11 = z10;
                            modifier2 = modifier4;
                            i20 = i19;
                        }
                        composer3.J();
                        if (d.P()) {
                            d.Y(-1084573925, i20, -1, "androidx.compose.material.Button (Button.kt:105)");
                        }
                        if (mVar4 == null) {
                            composer3.v(497772480);
                            objO2 = composer3.O();
                            if (objO2 == Composer.INSTANCE.a()) {
                                objO2 = l.a();
                                composer3.I(objO2);
                            }
                            mVar5 = (m) objO2;
                            composer3.t();
                        } else {
                            composer3.v(1401529847);
                            composer3.t();
                            mVar5 = mVar4;
                        }
                        i21 = i20 >> 6;
                        int i212 = (i21 & 14) | ((i20 >> 18) & LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA);
                        n3<i0> n3VarContentColor9 = wVarA.contentColor(z11, composer3, i212);
                        objO = composer3.O();
                        if (objO == Composer.INSTANCE.a()) {
                            objO = new Function1() { // from class: b1.z
                                public final Object invoke(Object obj) {
                                    return Function0.e((f0) obj);
                                }
                            };
                            composer3.I(objO);
                        }
                        Modifier modifierF9 = u.f(modifier2, false, (Function1) objO, 1, null);
                        long value9 = wVarA.backgroundColor(z11, composer3, i212).getValue().getValue();
                        long jP9 = i0.p(d(n3VarContentColor9), 1.0f, 0.0f, 0.0f, 0.0f, 14, null);
                        if (yVarB == null) {
                            composer3.v(498179137);
                            composer3.t();
                            n3VarA = null;
                        } else {
                            composer3.v(1401543616);
                            n3VarA = yVarB.a(z11, mVar5, composer3, i21 & 910);
                            composer3.t();
                        }
                        if (n3VarA != null) {
                            fH = n3VarA.getValue().getValue();
                        } else {
                            fH = h.h(0);
                        }
                        Modifier modifier13 = modifier2;
                        Composer composer12 = composer3;
                        z4.d(function0, modifierF9, z11, x1Var3, value9, jP9, borderStroke4, fH, mVar5, v.e(-20345758, true, new a(n3VarContentColor9, r2VarC, function3), composer3, 54), composer12, (i20 & 14) | 805306368 | (i20 & 896) | (i21 & 7168) | (i20 & 3670016), 0);
                        composer2 = composer12;
                        if (d.P()) {
                            d.X();
                        }
                        y yVar11 = yVarB;
                        r2Var2 = r2VarC;
                        yVar2 = yVar11;
                        wVar2 = wVarA;
                        z9 = z11;
                        x1Var2 = x1Var3;
                        borderStroke2 = borderStroke4;
                        modifier3 = modifier13;
                        mVar3 = mVar4;
                    } else {
                        composer2 = composerD;
                        composer2.r();
                        x1Var2 = x1Var;
                        borderStroke2 = borderStroke;
                        modifier3 = modifier2;
                        z9 = z7;
                        mVar3 = mVar2;
                        yVar2 = yVarB;
                        wVar2 = wVar;
                        r2Var2 = r2Var;
                    }
                    d3VarF = composer2.F();
                    if (d3VarF != null) {
                        d3VarF.a(new Function2() { // from class: b1.a0
                            public final Object invoke(Object obj, Object obj2) {
                                return Function0.f(function0, modifier3, z9, mVar3, yVar2, x1Var2, borderStroke2, wVar2, r2Var2, function3, i6, i7, (Composer) obj, ((Integer) obj2).intValue());
                            }
                        });
                    }
                }
                i8 |= 100663296;
                if ((i7 & 512) != 0) {
                    i8 |= 805306368;
                } else if ((i6 & 805306368) == 0) {
                    if (composerD.R(function3)) {
                        i17 = 536870912;
                    } else {
                        i17 = 268435456;
                    }
                    i8 |= i17;
                }
                i18 = i8;
                if ((306783379 & i18) != 306783378) {
                    z8 = true;
                } else {
                    z8 = false;
                }
                if (composerD.g(z8, i18 & 1)) {
                    composerD.S();
                    if ((i6 & 1) != 0) {
                        if (i22 != 0) {
                            modifier4 = Modifier.INSTANCE;
                        } else {
                            modifier4 = modifier2;
                        }
                        if (i9 != 0) {
                            z10 = true;
                        } else {
                            z10 = z7;
                        }
                        if (i11 != 0) {
                            mVar4 = null;
                        } else {
                            mVar4 = mVar2;
                        }
                        if ((i7 & 16) != 0) {
                            i19 = i18 & (-57345);
                            yVarB = x.f9848a.b(0.0f, 0.0f, 0.0f, 0.0f, 0.0f, composerD, 196608, 31);
                        } else {
                            i19 = i18;
                        }
                        if ((i7 & 32) != 0) {
                            small = s2.f9692a.b(composerD, 6).getSmall();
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
                            wVarA = x.f9848a.a(0L, 0L, 0L, 0L, composerD, 24576, 15);
                            composer3 = composerD;
                            i19 &= -29360129;
                        } else {
                            composer3 = composerD;
                            wVarA = wVar;
                        }
                        if (i15 != 0) {
                            r2VarC = x.f9848a.c();
                        } else {
                            r2VarC = r2Var;
                        }
                        x1Var3 = small;
                        borderStroke4 = borderStroke3;
                        z11 = z10;
                        modifier2 = modifier4;
                        i20 = i19;
                    } else {
                        if (i22 != 0) {
                            modifier4 = Modifier.INSTANCE;
                        } else {
                            modifier4 = modifier2;
                        }
                        if (i9 != 0) {
                            z10 = true;
                        } else {
                            z10 = z7;
                        }
                        if (i11 != 0) {
                            mVar4 = null;
                        } else {
                            mVar4 = mVar2;
                        }
                        if ((i7 & 16) != 0) {
                            i19 = i18 & (-57345);
                            yVarB = x.f9848a.b(0.0f, 0.0f, 0.0f, 0.0f, 0.0f, composerD, 196608, 31);
                        } else {
                            i19 = i18;
                        }
                        if ((i7 & 32) != 0) {
                            small = s2.f9692a.b(composerD, 6).getSmall();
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
                            wVarA = x.f9848a.a(0L, 0L, 0L, 0L, composerD, 24576, 15);
                            composer3 = composerD;
                            i19 &= -29360129;
                        } else {
                            composer3 = composerD;
                            wVarA = wVar;
                        }
                        if (i15 != 0) {
                            r2VarC = x.f9848a.c();
                        } else {
                            r2VarC = r2Var;
                        }
                        x1Var3 = small;
                        borderStroke4 = borderStroke3;
                        z11 = z10;
                        modifier2 = modifier4;
                        i20 = i19;
                    }
                    composer3.J();
                    if (d.P()) {
                        d.Y(-1084573925, i20, -1, "androidx.compose.material.Button (Button.kt:105)");
                    }
                    if (mVar4 == null) {
                        composer3.v(497772480);
                        objO2 = composer3.O();
                        if (objO2 == Composer.INSTANCE.a()) {
                            objO2 = l.a();
                            composer3.I(objO2);
                        }
                        mVar5 = (m) objO2;
                        composer3.t();
                    } else {
                        composer3.v(1401529847);
                        composer3.t();
                        mVar5 = mVar4;
                    }
                    i21 = i20 >> 6;
                    int i213 = (i21 & 14) | ((i20 >> 18) & LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA);
                    n3<i0> n3VarContentColor10 = wVarA.contentColor(z11, composer3, i213);
                    objO = composer3.O();
                    if (objO == Composer.INSTANCE.a()) {
                        objO = new Function1() { // from class: b1.z
                            public final Object invoke(Object obj) {
                                return Function0.e((f0) obj);
                            }
                        };
                        composer3.I(objO);
                    }
                    Modifier modifierF10 = u.f(modifier2, false, (Function1) objO, 1, null);
                    long value10 = wVarA.backgroundColor(z11, composer3, i213).getValue().getValue();
                    long jP10 = i0.p(d(n3VarContentColor10), 1.0f, 0.0f, 0.0f, 0.0f, 14, null);
                    if (yVarB == null) {
                        composer3.v(498179137);
                        composer3.t();
                        n3VarA = null;
                    } else {
                        composer3.v(1401543616);
                        n3VarA = yVarB.a(z11, mVar5, composer3, i21 & 910);
                        composer3.t();
                    }
                    if (n3VarA != null) {
                        fH = n3VarA.getValue().getValue();
                    } else {
                        fH = h.h(0);
                    }
                    Modifier modifier14 = modifier2;
                    Composer composer13 = composer3;
                    z4.d(function0, modifierF10, z11, x1Var3, value10, jP10, borderStroke4, fH, mVar5, v.e(-20345758, true, new a(n3VarContentColor10, r2VarC, function3), composer3, 54), composer13, (i20 & 14) | 805306368 | (i20 & 896) | (i21 & 7168) | (i20 & 3670016), 0);
                    composer2 = composer13;
                    if (d.P()) {
                        d.X();
                    }
                    y yVar12 = yVarB;
                    r2Var2 = r2VarC;
                    yVar2 = yVar12;
                    wVar2 = wVarA;
                    z9 = z11;
                    x1Var2 = x1Var3;
                    borderStroke2 = borderStroke4;
                    modifier3 = modifier14;
                    mVar3 = mVar4;
                } else {
                    composer2 = composerD;
                    composer2.r();
                    x1Var2 = x1Var;
                    borderStroke2 = borderStroke;
                    modifier3 = modifier2;
                    z9 = z7;
                    mVar3 = mVar2;
                    yVar2 = yVarB;
                    wVar2 = wVar;
                    r2Var2 = r2Var;
                }
                d3VarF = composer2.F();
                if (d3VarF != null) {
                    d3VarF.a(new Function2() { // from class: b1.a0
                        public final Object invoke(Object obj, Object obj2) {
                            return Function0.f(function0, modifier3, z9, mVar3, yVar2, x1Var2, borderStroke2, wVar2, r2Var2, function3, i6, i7, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i8 |= 3072;
            mVar2 = mVar;
            if ((i6 & 24576) == 0) {
                if ((i7 & 16) == 0) {
                    yVarB = yVar;
                    if (composerD.changed(yVarB)) {
                    }
                    i8 |= i23;
                } else {
                    yVarB = yVar;
                }
                i8 |= i23;
            } else {
                yVarB = yVar;
            }
            if ((196608 & i6) != 0) {
                i8 |= ((i7 & 32) == 0 || !composerD.changed(x1Var)) ? 65536 : 131072;
            }
            i13 = i7 & 64;
            if (i13 != 0) {
                i8 |= 1572864;
            } else if ((i6 & 1572864) == 0) {
                if (composerD.changed(borderStroke)) {
                    i14 = 1048576;
                } else {
                    i14 = 524288;
                }
                i8 |= i14;
            }
            if ((i6 & 12582912) != 0) {
                i8 |= ((i7 & 128) == 0 || !composerD.changed(wVar)) ? 4194304 : 8388608;
            }
            i15 = i7 & 256;
            if (i15 != 0) {
                if ((i6 & 100663296) == 0) {
                    if (composerD.changed(r2Var)) {
                        i16 = 67108864;
                    } else {
                        i16 = 33554432;
                    }
                    i8 |= i16;
                }
                if ((i7 & 512) != 0) {
                    i8 |= 805306368;
                } else if ((i6 & 805306368) == 0) {
                    if (composerD.R(function3)) {
                        i17 = 536870912;
                    } else {
                        i17 = 268435456;
                    }
                    i8 |= i17;
                }
                i18 = i8;
                if ((306783379 & i18) != 306783378) {
                    z8 = true;
                } else {
                    z8 = false;
                }
                if (composerD.g(z8, i18 & 1)) {
                    composerD.S();
                    if ((i6 & 1) != 0) {
                        if (i22 != 0) {
                            modifier4 = Modifier.INSTANCE;
                        } else {
                            modifier4 = modifier2;
                        }
                        if (i9 != 0) {
                            z10 = true;
                        } else {
                            z10 = z7;
                        }
                        if (i11 != 0) {
                            mVar4 = null;
                        } else {
                            mVar4 = mVar2;
                        }
                        if ((i7 & 16) != 0) {
                            i19 = i18 & (-57345);
                            yVarB = x.f9848a.b(0.0f, 0.0f, 0.0f, 0.0f, 0.0f, composerD, 196608, 31);
                        } else {
                            i19 = i18;
                        }
                        if ((i7 & 32) != 0) {
                            small = s2.f9692a.b(composerD, 6).getSmall();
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
                            wVarA = x.f9848a.a(0L, 0L, 0L, 0L, composerD, 24576, 15);
                            composer3 = composerD;
                            i19 &= -29360129;
                        } else {
                            composer3 = composerD;
                            wVarA = wVar;
                        }
                        if (i15 != 0) {
                            r2VarC = x.f9848a.c();
                        } else {
                            r2VarC = r2Var;
                        }
                        x1Var3 = small;
                        borderStroke4 = borderStroke3;
                        z11 = z10;
                        modifier2 = modifier4;
                        i20 = i19;
                    } else {
                        if (i22 != 0) {
                            modifier4 = Modifier.INSTANCE;
                        } else {
                            modifier4 = modifier2;
                        }
                        if (i9 != 0) {
                            z10 = true;
                        } else {
                            z10 = z7;
                        }
                        if (i11 != 0) {
                            mVar4 = null;
                        } else {
                            mVar4 = mVar2;
                        }
                        if ((i7 & 16) != 0) {
                            i19 = i18 & (-57345);
                            yVarB = x.f9848a.b(0.0f, 0.0f, 0.0f, 0.0f, 0.0f, composerD, 196608, 31);
                        } else {
                            i19 = i18;
                        }
                        if ((i7 & 32) != 0) {
                            small = s2.f9692a.b(composerD, 6).getSmall();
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
                            wVarA = x.f9848a.a(0L, 0L, 0L, 0L, composerD, 24576, 15);
                            composer3 = composerD;
                            i19 &= -29360129;
                        } else {
                            composer3 = composerD;
                            wVarA = wVar;
                        }
                        if (i15 != 0) {
                            r2VarC = x.f9848a.c();
                        } else {
                            r2VarC = r2Var;
                        }
                        x1Var3 = small;
                        borderStroke4 = borderStroke3;
                        z11 = z10;
                        modifier2 = modifier4;
                        i20 = i19;
                    }
                    composer3.J();
                    if (d.P()) {
                        d.Y(-1084573925, i20, -1, "androidx.compose.material.Button (Button.kt:105)");
                    }
                    if (mVar4 == null) {
                        composer3.v(497772480);
                        objO2 = composer3.O();
                        if (objO2 == Composer.INSTANCE.a()) {
                            objO2 = l.a();
                            composer3.I(objO2);
                        }
                        mVar5 = (m) objO2;
                        composer3.t();
                    } else {
                        composer3.v(1401529847);
                        composer3.t();
                        mVar5 = mVar4;
                    }
                    i21 = i20 >> 6;
                    int i214 = (i21 & 14) | ((i20 >> 18) & LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA);
                    n3<i0> n3VarContentColor11 = wVarA.contentColor(z11, composer3, i214);
                    objO = composer3.O();
                    if (objO == Composer.INSTANCE.a()) {
                        objO = new Function1() { // from class: b1.z
                            public final Object invoke(Object obj) {
                                return Function0.e((f0) obj);
                            }
                        };
                        composer3.I(objO);
                    }
                    Modifier modifierF11 = u.f(modifier2, false, (Function1) objO, 1, null);
                    long value11 = wVarA.backgroundColor(z11, composer3, i214).getValue().getValue();
                    long jP11 = i0.p(d(n3VarContentColor11), 1.0f, 0.0f, 0.0f, 0.0f, 14, null);
                    if (yVarB == null) {
                        composer3.v(498179137);
                        composer3.t();
                        n3VarA = null;
                    } else {
                        composer3.v(1401543616);
                        n3VarA = yVarB.a(z11, mVar5, composer3, i21 & 910);
                        composer3.t();
                    }
                    if (n3VarA != null) {
                        fH = n3VarA.getValue().getValue();
                    } else {
                        fH = h.h(0);
                    }
                    Modifier modifier15 = modifier2;
                    Composer composer14 = composer3;
                    z4.d(function0, modifierF11, z11, x1Var3, value11, jP11, borderStroke4, fH, mVar5, v.e(-20345758, true, new a(n3VarContentColor11, r2VarC, function3), composer3, 54), composer14, (i20 & 14) | 805306368 | (i20 & 896) | (i21 & 7168) | (i20 & 3670016), 0);
                    composer2 = composer14;
                    if (d.P()) {
                        d.X();
                    }
                    y yVar13 = yVarB;
                    r2Var2 = r2VarC;
                    yVar2 = yVar13;
                    wVar2 = wVarA;
                    z9 = z11;
                    x1Var2 = x1Var3;
                    borderStroke2 = borderStroke4;
                    modifier3 = modifier15;
                    mVar3 = mVar4;
                } else {
                    composer2 = composerD;
                    composer2.r();
                    x1Var2 = x1Var;
                    borderStroke2 = borderStroke;
                    modifier3 = modifier2;
                    z9 = z7;
                    mVar3 = mVar2;
                    yVar2 = yVarB;
                    wVar2 = wVar;
                    r2Var2 = r2Var;
                }
                d3VarF = composer2.F();
                if (d3VarF != null) {
                    d3VarF.a(new Function2() { // from class: b1.a0
                        public final Object invoke(Object obj, Object obj2) {
                            return Function0.f(function0, modifier3, z9, mVar3, yVar2, x1Var2, borderStroke2, wVar2, r2Var2, function3, i6, i7, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i8 |= 100663296;
            if ((i7 & 512) != 0) {
                i8 |= 805306368;
            } else if ((i6 & 805306368) == 0) {
                if (composerD.R(function3)) {
                    i17 = 536870912;
                } else {
                    i17 = 268435456;
                }
                i8 |= i17;
            }
            i18 = i8;
            if ((306783379 & i18) != 306783378) {
                z8 = true;
            } else {
                z8 = false;
            }
            if (composerD.g(z8, i18 & 1)) {
                composerD.S();
                if ((i6 & 1) != 0) {
                    if (i22 != 0) {
                        modifier4 = Modifier.INSTANCE;
                    } else {
                        modifier4 = modifier2;
                    }
                    if (i9 != 0) {
                        z10 = true;
                    } else {
                        z10 = z7;
                    }
                    if (i11 != 0) {
                        mVar4 = null;
                    } else {
                        mVar4 = mVar2;
                    }
                    if ((i7 & 16) != 0) {
                        i19 = i18 & (-57345);
                        yVarB = x.f9848a.b(0.0f, 0.0f, 0.0f, 0.0f, 0.0f, composerD, 196608, 31);
                    } else {
                        i19 = i18;
                    }
                    if ((i7 & 32) != 0) {
                        small = s2.f9692a.b(composerD, 6).getSmall();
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
                        wVarA = x.f9848a.a(0L, 0L, 0L, 0L, composerD, 24576, 15);
                        composer3 = composerD;
                        i19 &= -29360129;
                    } else {
                        composer3 = composerD;
                        wVarA = wVar;
                    }
                    if (i15 != 0) {
                        r2VarC = x.f9848a.c();
                    } else {
                        r2VarC = r2Var;
                    }
                    x1Var3 = small;
                    borderStroke4 = borderStroke3;
                    z11 = z10;
                    modifier2 = modifier4;
                    i20 = i19;
                } else {
                    if (i22 != 0) {
                        modifier4 = Modifier.INSTANCE;
                    } else {
                        modifier4 = modifier2;
                    }
                    if (i9 != 0) {
                        z10 = true;
                    } else {
                        z10 = z7;
                    }
                    if (i11 != 0) {
                        mVar4 = null;
                    } else {
                        mVar4 = mVar2;
                    }
                    if ((i7 & 16) != 0) {
                        i19 = i18 & (-57345);
                        yVarB = x.f9848a.b(0.0f, 0.0f, 0.0f, 0.0f, 0.0f, composerD, 196608, 31);
                    } else {
                        i19 = i18;
                    }
                    if ((i7 & 32) != 0) {
                        small = s2.f9692a.b(composerD, 6).getSmall();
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
                        wVarA = x.f9848a.a(0L, 0L, 0L, 0L, composerD, 24576, 15);
                        composer3 = composerD;
                        i19 &= -29360129;
                    } else {
                        composer3 = composerD;
                        wVarA = wVar;
                    }
                    if (i15 != 0) {
                        r2VarC = x.f9848a.c();
                    } else {
                        r2VarC = r2Var;
                    }
                    x1Var3 = small;
                    borderStroke4 = borderStroke3;
                    z11 = z10;
                    modifier2 = modifier4;
                    i20 = i19;
                }
                composer3.J();
                if (d.P()) {
                    d.Y(-1084573925, i20, -1, "androidx.compose.material.Button (Button.kt:105)");
                }
                if (mVar4 == null) {
                    composer3.v(497772480);
                    objO2 = composer3.O();
                    if (objO2 == Composer.INSTANCE.a()) {
                        objO2 = l.a();
                        composer3.I(objO2);
                    }
                    mVar5 = (m) objO2;
                    composer3.t();
                } else {
                    composer3.v(1401529847);
                    composer3.t();
                    mVar5 = mVar4;
                }
                i21 = i20 >> 6;
                int i215 = (i21 & 14) | ((i20 >> 18) & LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA);
                n3<i0> n3VarContentColor12 = wVarA.contentColor(z11, composer3, i215);
                objO = composer3.O();
                if (objO == Composer.INSTANCE.a()) {
                    objO = new Function1() { // from class: b1.z
                        public final Object invoke(Object obj) {
                            return Function0.e((f0) obj);
                        }
                    };
                    composer3.I(objO);
                }
                Modifier modifierF12 = u.f(modifier2, false, (Function1) objO, 1, null);
                long value12 = wVarA.backgroundColor(z11, composer3, i215).getValue().getValue();
                long jP12 = i0.p(d(n3VarContentColor12), 1.0f, 0.0f, 0.0f, 0.0f, 14, null);
                if (yVarB == null) {
                    composer3.v(498179137);
                    composer3.t();
                    n3VarA = null;
                } else {
                    composer3.v(1401543616);
                    n3VarA = yVarB.a(z11, mVar5, composer3, i21 & 910);
                    composer3.t();
                }
                if (n3VarA != null) {
                    fH = n3VarA.getValue().getValue();
                } else {
                    fH = h.h(0);
                }
                Modifier modifier16 = modifier2;
                Composer composer15 = composer3;
                z4.d(function0, modifierF12, z11, x1Var3, value12, jP12, borderStroke4, fH, mVar5, v.e(-20345758, true, new a(n3VarContentColor12, r2VarC, function3), composer3, 54), composer15, (i20 & 14) | 805306368 | (i20 & 896) | (i21 & 7168) | (i20 & 3670016), 0);
                composer2 = composer15;
                if (d.P()) {
                    d.X();
                }
                y yVar14 = yVarB;
                r2Var2 = r2VarC;
                yVar2 = yVar14;
                wVar2 = wVarA;
                z9 = z11;
                x1Var2 = x1Var3;
                borderStroke2 = borderStroke4;
                modifier3 = modifier16;
                mVar3 = mVar4;
            } else {
                composer2 = composerD;
                composer2.r();
                x1Var2 = x1Var;
                borderStroke2 = borderStroke;
                modifier3 = modifier2;
                z9 = z7;
                mVar3 = mVar2;
                yVar2 = yVarB;
                wVar2 = wVar;
                r2Var2 = r2Var;
            }
            d3VarF = composer2.F();
            if (d3VarF != null) {
                d3VarF.a(new Function2() { // from class: b1.a0
                    public final Object invoke(Object obj, Object obj2) {
                        return Function0.f(function0, modifier3, z9, mVar3, yVar2, x1Var2, borderStroke2, wVar2, r2Var2, function3, i6, i7, (Composer) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i8 |= 384;
        z7 = z6;
        i11 = i7 & 8;
        if (i11 != 0) {
            if ((i6 & 3072) == 0) {
                mVar2 = mVar;
                if (composerD.changed(mVar2)) {
                    i12 = 2048;
                } else {
                    i12 = 1024;
                }
                i8 |= i12;
            }
            if ((i6 & 24576) == 0) {
                if ((i7 & 16) == 0) {
                    yVarB = yVar;
                    if (composerD.changed(yVarB)) {
                    }
                    i8 |= i23;
                } else {
                    yVarB = yVar;
                }
                i8 |= i23;
            } else {
                yVarB = yVar;
            }
            if ((196608 & i6) != 0) {
                i8 |= ((i7 & 32) == 0 || !composerD.changed(x1Var)) ? 65536 : 131072;
            }
            i13 = i7 & 64;
            if (i13 != 0) {
                i8 |= 1572864;
            } else if ((i6 & 1572864) == 0) {
                if (composerD.changed(borderStroke)) {
                    i14 = 1048576;
                } else {
                    i14 = 524288;
                }
                i8 |= i14;
            }
            if ((i6 & 12582912) != 0) {
                i8 |= ((i7 & 128) == 0 || !composerD.changed(wVar)) ? 4194304 : 8388608;
            }
            i15 = i7 & 256;
            if (i15 != 0) {
                if ((i6 & 100663296) == 0) {
                    if (composerD.changed(r2Var)) {
                        i16 = 67108864;
                    } else {
                        i16 = 33554432;
                    }
                    i8 |= i16;
                }
                if ((i7 & 512) != 0) {
                    i8 |= 805306368;
                } else if ((i6 & 805306368) == 0) {
                    if (composerD.R(function3)) {
                        i17 = 536870912;
                    } else {
                        i17 = 268435456;
                    }
                    i8 |= i17;
                }
                i18 = i8;
                if ((306783379 & i18) != 306783378) {
                    z8 = true;
                } else {
                    z8 = false;
                }
                if (composerD.g(z8, i18 & 1)) {
                    composerD.S();
                    if ((i6 & 1) != 0) {
                        if (i22 != 0) {
                            modifier4 = Modifier.INSTANCE;
                        } else {
                            modifier4 = modifier2;
                        }
                        if (i9 != 0) {
                            z10 = true;
                        } else {
                            z10 = z7;
                        }
                        if (i11 != 0) {
                            mVar4 = null;
                        } else {
                            mVar4 = mVar2;
                        }
                        if ((i7 & 16) != 0) {
                            i19 = i18 & (-57345);
                            yVarB = x.f9848a.b(0.0f, 0.0f, 0.0f, 0.0f, 0.0f, composerD, 196608, 31);
                        } else {
                            i19 = i18;
                        }
                        if ((i7 & 32) != 0) {
                            small = s2.f9692a.b(composerD, 6).getSmall();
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
                            wVarA = x.f9848a.a(0L, 0L, 0L, 0L, composerD, 24576, 15);
                            composer3 = composerD;
                            i19 &= -29360129;
                        } else {
                            composer3 = composerD;
                            wVarA = wVar;
                        }
                        if (i15 != 0) {
                            r2VarC = x.f9848a.c();
                        } else {
                            r2VarC = r2Var;
                        }
                        x1Var3 = small;
                        borderStroke4 = borderStroke3;
                        z11 = z10;
                        modifier2 = modifier4;
                        i20 = i19;
                    } else {
                        if (i22 != 0) {
                            modifier4 = Modifier.INSTANCE;
                        } else {
                            modifier4 = modifier2;
                        }
                        if (i9 != 0) {
                            z10 = true;
                        } else {
                            z10 = z7;
                        }
                        if (i11 != 0) {
                            mVar4 = null;
                        } else {
                            mVar4 = mVar2;
                        }
                        if ((i7 & 16) != 0) {
                            i19 = i18 & (-57345);
                            yVarB = x.f9848a.b(0.0f, 0.0f, 0.0f, 0.0f, 0.0f, composerD, 196608, 31);
                        } else {
                            i19 = i18;
                        }
                        if ((i7 & 32) != 0) {
                            small = s2.f9692a.b(composerD, 6).getSmall();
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
                            wVarA = x.f9848a.a(0L, 0L, 0L, 0L, composerD, 24576, 15);
                            composer3 = composerD;
                            i19 &= -29360129;
                        } else {
                            composer3 = composerD;
                            wVarA = wVar;
                        }
                        if (i15 != 0) {
                            r2VarC = x.f9848a.c();
                        } else {
                            r2VarC = r2Var;
                        }
                        x1Var3 = small;
                        borderStroke4 = borderStroke3;
                        z11 = z10;
                        modifier2 = modifier4;
                        i20 = i19;
                    }
                    composer3.J();
                    if (d.P()) {
                        d.Y(-1084573925, i20, -1, "androidx.compose.material.Button (Button.kt:105)");
                    }
                    if (mVar4 == null) {
                        composer3.v(497772480);
                        objO2 = composer3.O();
                        if (objO2 == Composer.INSTANCE.a()) {
                            objO2 = l.a();
                            composer3.I(objO2);
                        }
                        mVar5 = (m) objO2;
                        composer3.t();
                    } else {
                        composer3.v(1401529847);
                        composer3.t();
                        mVar5 = mVar4;
                    }
                    i21 = i20 >> 6;
                    int i216 = (i21 & 14) | ((i20 >> 18) & LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA);
                    n3<i0> n3VarContentColor13 = wVarA.contentColor(z11, composer3, i216);
                    objO = composer3.O();
                    if (objO == Composer.INSTANCE.a()) {
                        objO = new Function1() { // from class: b1.z
                            public final Object invoke(Object obj) {
                                return Function0.e((f0) obj);
                            }
                        };
                        composer3.I(objO);
                    }
                    Modifier modifierF13 = u.f(modifier2, false, (Function1) objO, 1, null);
                    long value13 = wVarA.backgroundColor(z11, composer3, i216).getValue().getValue();
                    long jP13 = i0.p(d(n3VarContentColor13), 1.0f, 0.0f, 0.0f, 0.0f, 14, null);
                    if (yVarB == null) {
                        composer3.v(498179137);
                        composer3.t();
                        n3VarA = null;
                    } else {
                        composer3.v(1401543616);
                        n3VarA = yVarB.a(z11, mVar5, composer3, i21 & 910);
                        composer3.t();
                    }
                    if (n3VarA != null) {
                        fH = n3VarA.getValue().getValue();
                    } else {
                        fH = h.h(0);
                    }
                    Modifier modifier17 = modifier2;
                    Composer composer16 = composer3;
                    z4.d(function0, modifierF13, z11, x1Var3, value13, jP13, borderStroke4, fH, mVar5, v.e(-20345758, true, new a(n3VarContentColor13, r2VarC, function3), composer3, 54), composer16, (i20 & 14) | 805306368 | (i20 & 896) | (i21 & 7168) | (i20 & 3670016), 0);
                    composer2 = composer16;
                    if (d.P()) {
                        d.X();
                    }
                    y yVar15 = yVarB;
                    r2Var2 = r2VarC;
                    yVar2 = yVar15;
                    wVar2 = wVarA;
                    z9 = z11;
                    x1Var2 = x1Var3;
                    borderStroke2 = borderStroke4;
                    modifier3 = modifier17;
                    mVar3 = mVar4;
                } else {
                    composer2 = composerD;
                    composer2.r();
                    x1Var2 = x1Var;
                    borderStroke2 = borderStroke;
                    modifier3 = modifier2;
                    z9 = z7;
                    mVar3 = mVar2;
                    yVar2 = yVarB;
                    wVar2 = wVar;
                    r2Var2 = r2Var;
                }
                d3VarF = composer2.F();
                if (d3VarF != null) {
                    d3VarF.a(new Function2() { // from class: b1.a0
                        public final Object invoke(Object obj, Object obj2) {
                            return Function0.f(function0, modifier3, z9, mVar3, yVar2, x1Var2, borderStroke2, wVar2, r2Var2, function3, i6, i7, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i8 |= 100663296;
            if ((i7 & 512) != 0) {
                i8 |= 805306368;
            } else if ((i6 & 805306368) == 0) {
                if (composerD.R(function3)) {
                    i17 = 536870912;
                } else {
                    i17 = 268435456;
                }
                i8 |= i17;
            }
            i18 = i8;
            if ((306783379 & i18) != 306783378) {
                z8 = true;
            } else {
                z8 = false;
            }
            if (composerD.g(z8, i18 & 1)) {
                composerD.S();
                if ((i6 & 1) != 0) {
                    if (i22 != 0) {
                        modifier4 = Modifier.INSTANCE;
                    } else {
                        modifier4 = modifier2;
                    }
                    if (i9 != 0) {
                        z10 = true;
                    } else {
                        z10 = z7;
                    }
                    if (i11 != 0) {
                        mVar4 = null;
                    } else {
                        mVar4 = mVar2;
                    }
                    if ((i7 & 16) != 0) {
                        i19 = i18 & (-57345);
                        yVarB = x.f9848a.b(0.0f, 0.0f, 0.0f, 0.0f, 0.0f, composerD, 196608, 31);
                    } else {
                        i19 = i18;
                    }
                    if ((i7 & 32) != 0) {
                        small = s2.f9692a.b(composerD, 6).getSmall();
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
                        wVarA = x.f9848a.a(0L, 0L, 0L, 0L, composerD, 24576, 15);
                        composer3 = composerD;
                        i19 &= -29360129;
                    } else {
                        composer3 = composerD;
                        wVarA = wVar;
                    }
                    if (i15 != 0) {
                        r2VarC = x.f9848a.c();
                    } else {
                        r2VarC = r2Var;
                    }
                    x1Var3 = small;
                    borderStroke4 = borderStroke3;
                    z11 = z10;
                    modifier2 = modifier4;
                    i20 = i19;
                } else {
                    if (i22 != 0) {
                        modifier4 = Modifier.INSTANCE;
                    } else {
                        modifier4 = modifier2;
                    }
                    if (i9 != 0) {
                        z10 = true;
                    } else {
                        z10 = z7;
                    }
                    if (i11 != 0) {
                        mVar4 = null;
                    } else {
                        mVar4 = mVar2;
                    }
                    if ((i7 & 16) != 0) {
                        i19 = i18 & (-57345);
                        yVarB = x.f9848a.b(0.0f, 0.0f, 0.0f, 0.0f, 0.0f, composerD, 196608, 31);
                    } else {
                        i19 = i18;
                    }
                    if ((i7 & 32) != 0) {
                        small = s2.f9692a.b(composerD, 6).getSmall();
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
                        wVarA = x.f9848a.a(0L, 0L, 0L, 0L, composerD, 24576, 15);
                        composer3 = composerD;
                        i19 &= -29360129;
                    } else {
                        composer3 = composerD;
                        wVarA = wVar;
                    }
                    if (i15 != 0) {
                        r2VarC = x.f9848a.c();
                    } else {
                        r2VarC = r2Var;
                    }
                    x1Var3 = small;
                    borderStroke4 = borderStroke3;
                    z11 = z10;
                    modifier2 = modifier4;
                    i20 = i19;
                }
                composer3.J();
                if (d.P()) {
                    d.Y(-1084573925, i20, -1, "androidx.compose.material.Button (Button.kt:105)");
                }
                if (mVar4 == null) {
                    composer3.v(497772480);
                    objO2 = composer3.O();
                    if (objO2 == Composer.INSTANCE.a()) {
                        objO2 = l.a();
                        composer3.I(objO2);
                    }
                    mVar5 = (m) objO2;
                    composer3.t();
                } else {
                    composer3.v(1401529847);
                    composer3.t();
                    mVar5 = mVar4;
                }
                i21 = i20 >> 6;
                int i217 = (i21 & 14) | ((i20 >> 18) & LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA);
                n3<i0> n3VarContentColor14 = wVarA.contentColor(z11, composer3, i217);
                objO = composer3.O();
                if (objO == Composer.INSTANCE.a()) {
                    objO = new Function1() { // from class: b1.z
                        public final Object invoke(Object obj) {
                            return Function0.e((f0) obj);
                        }
                    };
                    composer3.I(objO);
                }
                Modifier modifierF14 = u.f(modifier2, false, (Function1) objO, 1, null);
                long value14 = wVarA.backgroundColor(z11, composer3, i217).getValue().getValue();
                long jP14 = i0.p(d(n3VarContentColor14), 1.0f, 0.0f, 0.0f, 0.0f, 14, null);
                if (yVarB == null) {
                    composer3.v(498179137);
                    composer3.t();
                    n3VarA = null;
                } else {
                    composer3.v(1401543616);
                    n3VarA = yVarB.a(z11, mVar5, composer3, i21 & 910);
                    composer3.t();
                }
                if (n3VarA != null) {
                    fH = n3VarA.getValue().getValue();
                } else {
                    fH = h.h(0);
                }
                Modifier modifier18 = modifier2;
                Composer composer17 = composer3;
                z4.d(function0, modifierF14, z11, x1Var3, value14, jP14, borderStroke4, fH, mVar5, v.e(-20345758, true, new a(n3VarContentColor14, r2VarC, function3), composer3, 54), composer17, (i20 & 14) | 805306368 | (i20 & 896) | (i21 & 7168) | (i20 & 3670016), 0);
                composer2 = composer17;
                if (d.P()) {
                    d.X();
                }
                y yVar16 = yVarB;
                r2Var2 = r2VarC;
                yVar2 = yVar16;
                wVar2 = wVarA;
                z9 = z11;
                x1Var2 = x1Var3;
                borderStroke2 = borderStroke4;
                modifier3 = modifier18;
                mVar3 = mVar4;
            } else {
                composer2 = composerD;
                composer2.r();
                x1Var2 = x1Var;
                borderStroke2 = borderStroke;
                modifier3 = modifier2;
                z9 = z7;
                mVar3 = mVar2;
                yVar2 = yVarB;
                wVar2 = wVar;
                r2Var2 = r2Var;
            }
            d3VarF = composer2.F();
            if (d3VarF != null) {
                d3VarF.a(new Function2() { // from class: b1.a0
                    public final Object invoke(Object obj, Object obj2) {
                        return Function0.f(function0, modifier3, z9, mVar3, yVar2, x1Var2, borderStroke2, wVar2, r2Var2, function3, i6, i7, (Composer) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i8 |= 3072;
        mVar2 = mVar;
        if ((i6 & 24576) == 0) {
            if ((i7 & 16) == 0) {
                yVarB = yVar;
                if (composerD.changed(yVarB)) {
                }
                i8 |= i23;
            } else {
                yVarB = yVar;
            }
            i8 |= i23;
        } else {
            yVarB = yVar;
        }
        if ((196608 & i6) != 0) {
            i8 |= ((i7 & 32) == 0 || !composerD.changed(x1Var)) ? 65536 : 131072;
        }
        i13 = i7 & 64;
        if (i13 != 0) {
            i8 |= 1572864;
        } else if ((i6 & 1572864) == 0) {
            if (composerD.changed(borderStroke)) {
                i14 = 1048576;
            } else {
                i14 = 524288;
            }
            i8 |= i14;
        }
        if ((i6 & 12582912) != 0) {
            i8 |= ((i7 & 128) == 0 || !composerD.changed(wVar)) ? 4194304 : 8388608;
        }
        i15 = i7 & 256;
        if (i15 != 0) {
            if ((i6 & 100663296) == 0) {
                if (composerD.changed(r2Var)) {
                    i16 = 67108864;
                } else {
                    i16 = 33554432;
                }
                i8 |= i16;
            }
            if ((i7 & 512) != 0) {
                i8 |= 805306368;
            } else if ((i6 & 805306368) == 0) {
                if (composerD.R(function3)) {
                    i17 = 536870912;
                } else {
                    i17 = 268435456;
                }
                i8 |= i17;
            }
            i18 = i8;
            if ((306783379 & i18) != 306783378) {
                z8 = true;
            } else {
                z8 = false;
            }
            if (composerD.g(z8, i18 & 1)) {
                composerD.S();
                if ((i6 & 1) != 0) {
                    if (i22 != 0) {
                        modifier4 = Modifier.INSTANCE;
                    } else {
                        modifier4 = modifier2;
                    }
                    if (i9 != 0) {
                        z10 = true;
                    } else {
                        z10 = z7;
                    }
                    if (i11 != 0) {
                        mVar4 = null;
                    } else {
                        mVar4 = mVar2;
                    }
                    if ((i7 & 16) != 0) {
                        i19 = i18 & (-57345);
                        yVarB = x.f9848a.b(0.0f, 0.0f, 0.0f, 0.0f, 0.0f, composerD, 196608, 31);
                    } else {
                        i19 = i18;
                    }
                    if ((i7 & 32) != 0) {
                        small = s2.f9692a.b(composerD, 6).getSmall();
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
                        wVarA = x.f9848a.a(0L, 0L, 0L, 0L, composerD, 24576, 15);
                        composer3 = composerD;
                        i19 &= -29360129;
                    } else {
                        composer3 = composerD;
                        wVarA = wVar;
                    }
                    if (i15 != 0) {
                        r2VarC = x.f9848a.c();
                    } else {
                        r2VarC = r2Var;
                    }
                    x1Var3 = small;
                    borderStroke4 = borderStroke3;
                    z11 = z10;
                    modifier2 = modifier4;
                    i20 = i19;
                } else {
                    if (i22 != 0) {
                        modifier4 = Modifier.INSTANCE;
                    } else {
                        modifier4 = modifier2;
                    }
                    if (i9 != 0) {
                        z10 = true;
                    } else {
                        z10 = z7;
                    }
                    if (i11 != 0) {
                        mVar4 = null;
                    } else {
                        mVar4 = mVar2;
                    }
                    if ((i7 & 16) != 0) {
                        i19 = i18 & (-57345);
                        yVarB = x.f9848a.b(0.0f, 0.0f, 0.0f, 0.0f, 0.0f, composerD, 196608, 31);
                    } else {
                        i19 = i18;
                    }
                    if ((i7 & 32) != 0) {
                        small = s2.f9692a.b(composerD, 6).getSmall();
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
                        wVarA = x.f9848a.a(0L, 0L, 0L, 0L, composerD, 24576, 15);
                        composer3 = composerD;
                        i19 &= -29360129;
                    } else {
                        composer3 = composerD;
                        wVarA = wVar;
                    }
                    if (i15 != 0) {
                        r2VarC = x.f9848a.c();
                    } else {
                        r2VarC = r2Var;
                    }
                    x1Var3 = small;
                    borderStroke4 = borderStroke3;
                    z11 = z10;
                    modifier2 = modifier4;
                    i20 = i19;
                }
                composer3.J();
                if (d.P()) {
                    d.Y(-1084573925, i20, -1, "androidx.compose.material.Button (Button.kt:105)");
                }
                if (mVar4 == null) {
                    composer3.v(497772480);
                    objO2 = composer3.O();
                    if (objO2 == Composer.INSTANCE.a()) {
                        objO2 = l.a();
                        composer3.I(objO2);
                    }
                    mVar5 = (m) objO2;
                    composer3.t();
                } else {
                    composer3.v(1401529847);
                    composer3.t();
                    mVar5 = mVar4;
                }
                i21 = i20 >> 6;
                int i218 = (i21 & 14) | ((i20 >> 18) & LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA);
                n3<i0> n3VarContentColor15 = wVarA.contentColor(z11, composer3, i218);
                objO = composer3.O();
                if (objO == Composer.INSTANCE.a()) {
                    objO = new Function1() { // from class: b1.z
                        public final Object invoke(Object obj) {
                            return Function0.e((f0) obj);
                        }
                    };
                    composer3.I(objO);
                }
                Modifier modifierF15 = u.f(modifier2, false, (Function1) objO, 1, null);
                long value15 = wVarA.backgroundColor(z11, composer3, i218).getValue().getValue();
                long jP15 = i0.p(d(n3VarContentColor15), 1.0f, 0.0f, 0.0f, 0.0f, 14, null);
                if (yVarB == null) {
                    composer3.v(498179137);
                    composer3.t();
                    n3VarA = null;
                } else {
                    composer3.v(1401543616);
                    n3VarA = yVarB.a(z11, mVar5, composer3, i21 & 910);
                    composer3.t();
                }
                if (n3VarA != null) {
                    fH = n3VarA.getValue().getValue();
                } else {
                    fH = h.h(0);
                }
                Modifier modifier19 = modifier2;
                Composer composer18 = composer3;
                z4.d(function0, modifierF15, z11, x1Var3, value15, jP15, borderStroke4, fH, mVar5, v.e(-20345758, true, new a(n3VarContentColor15, r2VarC, function3), composer3, 54), composer18, (i20 & 14) | 805306368 | (i20 & 896) | (i21 & 7168) | (i20 & 3670016), 0);
                composer2 = composer18;
                if (d.P()) {
                    d.X();
                }
                y yVar17 = yVarB;
                r2Var2 = r2VarC;
                yVar2 = yVar17;
                wVar2 = wVarA;
                z9 = z11;
                x1Var2 = x1Var3;
                borderStroke2 = borderStroke4;
                modifier3 = modifier19;
                mVar3 = mVar4;
            } else {
                composer2 = composerD;
                composer2.r();
                x1Var2 = x1Var;
                borderStroke2 = borderStroke;
                modifier3 = modifier2;
                z9 = z7;
                mVar3 = mVar2;
                yVar2 = yVarB;
                wVar2 = wVar;
                r2Var2 = r2Var;
            }
            d3VarF = composer2.F();
            if (d3VarF != null) {
                d3VarF.a(new Function2() { // from class: b1.a0
                    public final Object invoke(Object obj, Object obj2) {
                        return Function0.f(function0, modifier3, z9, mVar3, yVar2, x1Var2, borderStroke2, wVar2, r2Var2, function3, i6, i7, (Composer) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i8 |= 100663296;
        if ((i7 & 512) != 0) {
            i8 |= 805306368;
        } else if ((i6 & 805306368) == 0) {
            if (composerD.R(function3)) {
                i17 = 536870912;
            } else {
                i17 = 268435456;
            }
            i8 |= i17;
        }
        i18 = i8;
        if ((306783379 & i18) != 306783378) {
            z8 = true;
        } else {
            z8 = false;
        }
        if (composerD.g(z8, i18 & 1)) {
            composerD.S();
            if ((i6 & 1) != 0) {
                if (i22 != 0) {
                    modifier4 = Modifier.INSTANCE;
                } else {
                    modifier4 = modifier2;
                }
                if (i9 != 0) {
                    z10 = true;
                } else {
                    z10 = z7;
                }
                if (i11 != 0) {
                    mVar4 = null;
                } else {
                    mVar4 = mVar2;
                }
                if ((i7 & 16) != 0) {
                    i19 = i18 & (-57345);
                    yVarB = x.f9848a.b(0.0f, 0.0f, 0.0f, 0.0f, 0.0f, composerD, 196608, 31);
                } else {
                    i19 = i18;
                }
                if ((i7 & 32) != 0) {
                    small = s2.f9692a.b(composerD, 6).getSmall();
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
                    wVarA = x.f9848a.a(0L, 0L, 0L, 0L, composerD, 24576, 15);
                    composer3 = composerD;
                    i19 &= -29360129;
                } else {
                    composer3 = composerD;
                    wVarA = wVar;
                }
                if (i15 != 0) {
                    r2VarC = x.f9848a.c();
                } else {
                    r2VarC = r2Var;
                }
                x1Var3 = small;
                borderStroke4 = borderStroke3;
                z11 = z10;
                modifier2 = modifier4;
                i20 = i19;
            } else {
                if (i22 != 0) {
                    modifier4 = Modifier.INSTANCE;
                } else {
                    modifier4 = modifier2;
                }
                if (i9 != 0) {
                    z10 = true;
                } else {
                    z10 = z7;
                }
                if (i11 != 0) {
                    mVar4 = null;
                } else {
                    mVar4 = mVar2;
                }
                if ((i7 & 16) != 0) {
                    i19 = i18 & (-57345);
                    yVarB = x.f9848a.b(0.0f, 0.0f, 0.0f, 0.0f, 0.0f, composerD, 196608, 31);
                } else {
                    i19 = i18;
                }
                if ((i7 & 32) != 0) {
                    small = s2.f9692a.b(composerD, 6).getSmall();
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
                    wVarA = x.f9848a.a(0L, 0L, 0L, 0L, composerD, 24576, 15);
                    composer3 = composerD;
                    i19 &= -29360129;
                } else {
                    composer3 = composerD;
                    wVarA = wVar;
                }
                if (i15 != 0) {
                    r2VarC = x.f9848a.c();
                } else {
                    r2VarC = r2Var;
                }
                x1Var3 = small;
                borderStroke4 = borderStroke3;
                z11 = z10;
                modifier2 = modifier4;
                i20 = i19;
            }
            composer3.J();
            if (d.P()) {
                d.Y(-1084573925, i20, -1, "androidx.compose.material.Button (Button.kt:105)");
            }
            if (mVar4 == null) {
                composer3.v(497772480);
                objO2 = composer3.O();
                if (objO2 == Composer.INSTANCE.a()) {
                    objO2 = l.a();
                    composer3.I(objO2);
                }
                mVar5 = (m) objO2;
                composer3.t();
            } else {
                composer3.v(1401529847);
                composer3.t();
                mVar5 = mVar4;
            }
            i21 = i20 >> 6;
            int i219 = (i21 & 14) | ((i20 >> 18) & LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA);
            n3<i0> n3VarContentColor16 = wVarA.contentColor(z11, composer3, i219);
            objO = composer3.O();
            if (objO == Composer.INSTANCE.a()) {
                objO = new Function1() { // from class: b1.z
                    public final Object invoke(Object obj) {
                        return Function0.e((f0) obj);
                    }
                };
                composer3.I(objO);
            }
            Modifier modifierF16 = u.f(modifier2, false, (Function1) objO, 1, null);
            long value16 = wVarA.backgroundColor(z11, composer3, i219).getValue().getValue();
            long jP16 = i0.p(d(n3VarContentColor16), 1.0f, 0.0f, 0.0f, 0.0f, 14, null);
            if (yVarB == null) {
                composer3.v(498179137);
                composer3.t();
                n3VarA = null;
            } else {
                composer3.v(1401543616);
                n3VarA = yVarB.a(z11, mVar5, composer3, i21 & 910);
                composer3.t();
            }
            if (n3VarA != null) {
                fH = n3VarA.getValue().getValue();
            } else {
                fH = h.h(0);
            }
            Modifier modifier110 = modifier2;
            Composer composer19 = composer3;
            z4.d(function0, modifierF16, z11, x1Var3, value16, jP16, borderStroke4, fH, mVar5, v.e(-20345758, true, new a(n3VarContentColor16, r2VarC, function3), composer3, 54), composer19, (i20 & 14) | 805306368 | (i20 & 896) | (i21 & 7168) | (i20 & 3670016), 0);
            composer2 = composer19;
            if (d.P()) {
                d.X();
            }
            y yVar18 = yVarB;
            r2Var2 = r2VarC;
            yVar2 = yVar18;
            wVar2 = wVarA;
            z9 = z11;
            x1Var2 = x1Var3;
            borderStroke2 = borderStroke4;
            modifier3 = modifier110;
            mVar3 = mVar4;
        } else {
            composer2 = composerD;
            composer2.r();
            x1Var2 = x1Var;
            borderStroke2 = borderStroke;
            modifier3 = modifier2;
            z9 = z7;
            mVar3 = mVar2;
            yVar2 = yVarB;
            wVar2 = wVar;
            r2Var2 = r2Var;
        }
        d3VarF = composer2.F();
        if (d3VarF != null) {
            d3VarF.a(new Function2() { // from class: b1.a0
                public final Object invoke(Object obj, Object obj2) {
                    return Function0.f(function0, modifier3, z9, mVar3, yVar2, x1Var2, borderStroke2, wVar2, r2Var2, function3, i6, i7, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final long d(n3<i0> n3Var) {
        return n3Var.getValue().getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit e(f0 f0Var) {
        p004d3.d0.m0(f0Var, j.INSTANCE.a());
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit f(kotlin.jvm.functions.Function0 function0, Modifier modifier, boolean z6, m mVar, y yVar, x1 x1Var, BorderStroke borderStroke, w wVar, r2 r2Var, Function3 function3, int i6, int i7, Composer composer, int i8) {
        c(function0, modifier, z6, mVar, yVar, x1Var, borderStroke, wVar, r2Var, function3, composer, k2.a(i6 | 1), i7);
        return Unit.INSTANCE;
    }

    public static final void g(kotlin.jvm.functions.Function0<Unit> function0, Modifier modifier, boolean z6, m mVar, y yVar, x1 x1Var, BorderStroke borderStroke, w wVar, r2 r2Var, Function3<? super e3, ? super Composer, ? super Integer, Unit> function3, Composer composer, int i6, int i7) {
        Modifier modifier2 = (i7 & 2) != 0 ? Modifier.INSTANCE : modifier;
        boolean z7 = (i7 & 4) != 0 ? true : z6;
        m mVar2 = (i7 & 8) != 0 ? null : mVar;
        y yVar2 = (i7 & 16) != 0 ? null : yVar;
        x1 small = (i7 & 32) != 0 ? s2.f9692a.b(composer, 6).getSmall() : x1Var;
        BorderStroke borderStrokeF = (i7 & 64) != 0 ? x.f9848a.f(composer, 6) : borderStroke;
        w wVarH = (i7 & 128) != 0 ? x.f9848a.h(0L, 0L, 0L, composer, 3072, 7) : wVar;
        r2 r2VarC = (i7 & 256) != 0 ? x.f9848a.c() : r2Var;
        if (d.P()) {
            d.Y(-1445054947, i6, -1, "androidx.compose.material.OutlinedButton (Button.kt:181)");
        }
        c(function0, modifier2, z7, mVar2, yVar2, small, borderStrokeF, wVarH, r2VarC, function3, composer, i6 & 2147483646, 0);
        if (d.P()) {
            d.X();
        }
    }

    public static final void h(kotlin.jvm.functions.Function0<Unit> function0, Modifier modifier, boolean z6, m mVar, y yVar, x1 x1Var, BorderStroke borderStroke, w wVar, r2 r2Var, Function3<? super e3, ? super Composer, ? super Integer, Unit> function3, Composer composer, int i6, int i7) {
        Modifier modifier2 = (i7 & 2) != 0 ? Modifier.INSTANCE : modifier;
        boolean z7 = (i7 & 4) != 0 ? true : z6;
        m mVar2 = (i7 & 8) != 0 ? null : mVar;
        y yVar2 = (i7 & 16) != 0 ? null : yVar;
        x1 small = (i7 & 32) != 0 ? s2.f9692a.b(composer, 6).getSmall() : x1Var;
        BorderStroke borderStroke2 = (i7 & 64) == 0 ? borderStroke : null;
        w wVarI = (i7 & 128) != 0 ? x.f9848a.i(0L, 0L, 0L, composer, 3072, 7) : wVar;
        r2 r2VarG = (i7 & 256) != 0 ? x.f9848a.g() : r2Var;
        if (d.P()) {
            d.Y(724562088, i6, -1, "androidx.compose.material.TextButton (Button.kt:238)");
        }
        c(function0, modifier2, z7, mVar2, yVar2, small, borderStroke2, wVarI, r2VarG, function3, composer, i6 & 2147483646, 0);
        if (d.P()) {
            d.X();
        }
    }
}
