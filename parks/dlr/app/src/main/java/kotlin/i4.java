package kotlin;

import a0.a1;
import a0.h0;
import a0.i2;
import a0.l;
import a0.o;
import a0.q3;
import a0.t2;
import a0.v2;
import androidx.compose.foundation.l2;
import androidx.compose.foundation.layout.c0;
import androidx.compose.foundation.layout.c3;
import androidx.compose.foundation.layout.f0;
import androidx.compose.foundation.layout.f3;
import androidx.compose.foundation.layout.g0;
import androidx.compose.foundation.layout.g3;
import androidx.compose.foundation.layout.i3;
import androidx.compose.foundation.layout.j;
import androidx.compose.foundation.layout.p2;
import androidx.compose.foundation.layout.s2;
import androidx.compose.foundation.layout.u1;
import androidx.compose.foundation.layout.w1;
import androidx.compose.foundation.w2;
import androidx.compose.foundation.z;
import androidx.compose.ui.e;
import androidx.compose.ui.graphics.f2;
import androidx.compose.ui.graphics.g2;
import androidx.compose.ui.graphics.w0;
import androidx.compose.ui.graphics.x0;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.FloatCompanionObject;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p008n1.b2;
import p008n1.b3;
import p008n1.i0;
import p008n1.m;
import p008n1.v4;
import p008n1.w;
import p008n1.w3;
import p008n1.x2;
import p008n1.z4;
import v1.v;
import x2.d0;
import x3.h;
import x3.p;
import z2.g;

/* JADX INFO: loaded from: dlr-dex\classes.dex */
@Metadata(d1 = {"\u0000h\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0010\u0007\n\u0002\b\u0003\u001aV\u0010\u000f\u001a\u00020\f2\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u00002\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\u0006\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\t\u001a\u00020\b2\u0017\u0010\u000e\u001a\u0013\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\f0\n¢\u0006\u0002\b\rH\u0001¢\u0006\u0004\b\u000f\u0010\u0010\u001a`\u0010\u0019\u001a\u00020\f2\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\f0\u00112\b\b\u0002\u0010\t\u001a\u00020\b2\b\b\u0002\u0010\u0013\u001a\u00020\u00012\b\b\u0002\u0010\u0015\u001a\u00020\u00142\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\u00162\u0017\u0010\u000e\u001a\u0013\u0012\u0004\u0012\u00020\u0018\u0012\u0004\u0012\u00020\f0\n¢\u0006\u0002\b\rH\u0001¢\u0006\u0004\b\u0019\u0010\u001a\u001a\u001f\u0010\u001e\u001a\u00020\u00042\u0006\u0010\u001c\u001a\u00020\u001b2\u0006\u0010\u001d\u001a\u00020\u001bH\u0000¢\u0006\u0004\b\u001e\u0010\u001f\"\u0014\u0010#\u001a\u00020 8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b!\u0010\"\"\u001a\u0010'\u001a\u00020 8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b$\u0010\"\u001a\u0004\b%\u0010&\"\u0014\u0010)\u001a\u00020 8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b(\u0010\"\"\u001a\u0010+\u001a\u00020 8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u000f\u0010\"\u001a\u0004\b*\u0010&\"\u0014\u0010-\u001a\u00020 8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b,\u0010\"\"\u0014\u0010/\u001a\u00020 8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b.\u0010\"\"\u0014\u00101\u001a\u00020 8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b0\u0010\"¨\u00065²\u0006\f\u00103\u001a\u0002028\nX\u008a\u0084\u0002²\u0006\f\u00104\u001a\u0002028\nX\u008a\u0084\u0002"}, d2 = {"La0/a1;", "", "expandedStates", "Ln1/b2;", "Landroidx/compose/ui/graphics/f2;", "transformOriginState", "Landroidx/compose/foundation/w2;", "scrollState", "Landroidx/compose/ui/e;", "modifier", "Lkotlin/Function1;", "Landroidx/compose/foundation/layout/f0;", "", "Lkotlin/ExtensionFunctionType;", "content", "d", "(La0/a1;Ln1/b2;Landroidx/compose/foundation/w2;Landroidx/compose/ui/e;Lkotlin/jvm/functions/Function3;Ln1/m;II)V", "Lkotlin/Function0;", "onClick", "enabled", "Landroidx/compose/foundation/layout/s2;", "contentPadding", "Lf0/m;", "interactionSource", "Landroidx/compose/foundation/layout/f3;", "i", "(Lkotlin/jvm/functions/Function0;Landroidx/compose/ui/e;ZLandroidx/compose/foundation/layout/s2;Lf0/m;Lkotlin/jvm/functions/Function3;Ln1/m;II)V", "Lx3/p;", "parentBounds", "menuBounds", "l", "(Lx3/p;Lx3/p;)J", "Lx3/h;", "a", "F", "MenuElevation", "b", "n", "()F", "MenuVerticalMargin", "c", "DropdownMenuItemHorizontalPadding", "m", "DropdownMenuVerticalPadding", "e", "DropdownMenuItemDefaultMinWidth", "f", "DropdownMenuItemDefaultMaxWidth", "g", "DropdownMenuItemDefaultMinHeight", "", "scale", "alpha", "material"}, k = 2, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nMenu.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Menu.kt\nandroidx/compose/material/MenuKt\n+ 2 Transition.kt\nandroidx/compose/animation/core/TransitionKt\n+ 3 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 4 Row.kt\nandroidx/compose/foundation/layout/RowKt\n+ 5 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 6 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 7 Composer.kt\nandroidx/compose/runtime/Updater\n+ 8 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n+ 9 Dp.kt\nandroidx/compose/ui/unit/DpKt\n*L\n1#1,386:1\n1925#2:387\n1923#2:388\n1832#2,7:389\n1925#2:396\n1923#2:397\n1832#2,7:398\n1282#3,6:405\n99#4:411\n96#4,9:412\n106#4:451\n79#5,6:421\n86#5,3:436\n89#5,2:445\n93#5:450\n347#6,9:427\n356#6,3:447\n4206#7,6:439\n85#8:452\n85#8:453\n113#9:454\n113#9:455\n113#9:456\n113#9:457\n113#9:458\n113#9:459\n113#9:460\n*S KotlinDebug\n*F\n+ 1 Menu.kt\nandroidx/compose/material/MenuKt\n*L\n160#1:387\n160#1:388\n160#1:389,7\n181#1:396\n181#1:397\n181#1:398,7\n202#1:405,6\n231#1:411\n231#1:412,9\n231#1:451\n231#1:421,6\n231#1:436,3\n231#1:445,2\n231#1:450\n231#1:427,9\n231#1:447,3\n231#1:439,6\n160#1:452\n181#1:453\n269#1:454\n270#1:455\n271#1:456\n272#1:457\n273#1:458\n274#1:459\n275#1:460\n*E\n"})
public final class i4 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final float f9143a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final float f9144b;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final float f9146d;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final float f9149g;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final float f9145c = h.h(16);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final float f9147e = h.h(112);

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final float f9148f = h.h(280);

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nMenu.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Menu.kt\nandroidx/compose/material/MenuKt$DropdownMenuContent$2\n+ 2 Column.kt\nandroidx/compose/foundation/layout/ColumnKt\n+ 3 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 4 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 5 Composer.kt\nandroidx/compose/runtime/Updater\n*L\n1#1,386:1\n87#2:387\n84#2,9:388\n94#2:427\n79#3,6:397\n86#3,3:412\n89#3,2:421\n93#3:426\n347#4,9:403\n356#4,3:423\n4206#5,6:415\n*S KotlinDebug\n*F\n+ 1 Menu.kt\nandroidx/compose/material/MenuKt$DropdownMenuContent$2\n*L\n210#1:387\n210#1:388,9\n210#1:427\n210#1:397,6\n210#1:412,3\n210#1:421,2\n210#1:426\n210#1:403,9\n210#1:423,3\n210#1:415,6\n*E\n"})
    static final class a implements Function2<m, Integer, Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ e f9150a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ w2 f9151b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ Function3<f0, m, Integer, Unit> f9152c;

        /* JADX WARN: Multi-variable type inference failed */
        a(e eVar, w2 w2Var, Function3<? super f0, ? super m, ? super Integer, Unit> function3) {
            this.f9150a = eVar;
            this.f9151b = w2Var;
            this.f9152c = function3;
        }

        public final void a(m mVar, int i6) {
            if (!mVar.e((i6 & 3) != 2, i6 & 1)) {
                mVar.n();
                return;
            }
            if (w.P()) {
                w.Y(-707086267, i6, -1, "androidx.compose.material.DropdownMenuContent.<anonymous> (Menu.kt:209)");
            }
            e eVarI = l2.i(u1.b(p2.p(this.f9150a, 0.0f, i4.m(), 1, null), w1.Max), this.f9151b, false, null, false, 14, null);
            Function3<f0, m, Integer, Unit> function3 = this.f9152c;
            d0 d0VarA = c0.a(j.f3637a.k(), b2.e.INSTANCE.k(), mVar, 0);
            int iA = p008n1.h.a(mVar, 0);
            i0 i0VarF = mVar.f();
            e eVarE = androidx.compose.ui.c.e(mVar, eVarI);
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
            z4.b(mVarA, d0VarA, companion.e());
            z4.b(mVarA, i0VarF, companion.g());
            Function2<g, Integer, Unit> function2B = companion.b();
            if (mVarA.getInserting() || !Intrinsics.areEqual(mVarA.N(), Integer.valueOf(iA))) {
                mVarA.G(Integer.valueOf(iA));
                mVarA.c(Integer.valueOf(iA), function2B);
            }
            z4.b(mVarA, eVarE, companion.f());
            function3.invoke(g0.f3571a, mVar, 6);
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

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    static final class b implements Function3<i2.b<Boolean>, m, Integer, h0<Float>> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final b f9153a = new b();

        b() {
        }

        public final h0<Float> a(i2.b<Boolean> bVar, m mVar, int i6) {
            mVar.s(701003475);
            if (w.P()) {
                w.Y(701003475, i6, -1, "androidx.compose.material.DropdownMenuContent.<anonymous> (Menu.kt:182)");
            }
            v2 v2VarL = bVar.b(Boolean.FALSE, Boolean.TRUE) ? l.l(30, 0, null, 6, null) : l.l(75, 0, null, 6, null);
            if (w.P()) {
                w.X();
            }
            mVar.q();
            return v2VarL;
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
            return a((i2.b) obj, (m) obj2, ((Number) obj3).intValue());
        }
    }

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    static final class c implements Function3<i2.b<Boolean>, m, Integer, h0<Float>> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final c f9154a = new c();

        c() {
        }

        public final h0<Float> a(i2.b<Boolean> bVar, m mVar, int i6) {
            mVar.s(445475263);
            if (w.P()) {
                w.Y(445475263, i6, -1, "androidx.compose.material.DropdownMenuContent.<anonymous> (Menu.kt:161)");
            }
            v2 v2VarL = bVar.b(Boolean.FALSE, Boolean.TRUE) ? l.l(120, 0, a0.g0.f(), 2, null) : l.l(1, 74, null, 4, null);
            if (w.P()) {
                w.X();
            }
            mVar.q();
            return v2VarL;
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
            return a((i2.b) obj, (m) obj2, ((Number) obj3).intValue());
        }
    }

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    static final class d implements Function2<m, Integer, Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ boolean f9155a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ Function3<f3, m, Integer, Unit> f9156b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ f3 f9157c;

        @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
        static final class a implements Function2<m, Integer, Unit> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ Function3<f3, m, Integer, Unit> f9158a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ f3 f9159b;

            /* JADX WARN: Multi-variable type inference failed */
            a(Function3<? super f3, ? super m, ? super Integer, Unit> function3, f3 f3Var) {
                this.f9158a = function3;
                this.f9159b = f3Var;
            }

            public final void a(m mVar, int i6) {
                if (!mVar.e((i6 & 3) != 2, i6 & 1)) {
                    mVar.n();
                    return;
                }
                if (w.P()) {
                    w.Y(-308149173, i6, -1, "androidx.compose.material.DropdownMenuItemContent.<anonymous>.<anonymous>.<anonymous> (Menu.kt:252)");
                }
                this.f9158a.invoke(this.f9159b, mVar, 0);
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
        d(boolean z5, Function3<? super f3, ? super m, ? super Integer, Unit> function3, f3 f3Var) {
            this.f9155a = z5;
            this.f9156b = function3;
            this.f9157c = f3Var;
        }

        public final void a(m mVar, int i6) {
            float fB;
            if (!mVar.e((i6 & 3) != 2, i6 & 1)) {
                mVar.n();
                return;
            }
            if (w.P()) {
                w.Y(-77738101, i6, -1, "androidx.compose.material.DropdownMenuItemContent.<anonymous>.<anonymous> (Menu.kt:251)");
            }
            if (this.f9155a) {
                mVar.s(-1691869137);
                fB = s0.f9796a.c(mVar, 6);
            } else {
                mVar.s(-1691868397);
                fB = s0.f9796a.b(mVar, 6);
            }
            mVar.q();
            p008n1.h0.c(u0.c().d(Float.valueOf(fB)), v.e(-308149173, true, new a(this.f9156b, this.f9157c), mVar, 54), mVar, x2.f19849i | 48);
            if (w.P()) {
                w.X();
            }
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            a((m) obj, ((Number) obj2).intValue());
            return Unit.INSTANCE;
        }
    }

    static {
        float f6 = 8;
        f9143a = h.h(f6);
        float f7 = 48;
        f9144b = h.h(f7);
        f9146d = h.h(f6);
        f9149g = h.h(f7);
    }

    /* JADX WARN: Code duplicated, block: B:102:0x01a2  */
    /* JADX WARN: Code duplicated, block: B:105:0x01aa  */
    /* JADX WARN: Code duplicated, block: B:108:0x01da  */
    /* JADX WARN: Code duplicated, block: B:113:0x01ea  */
    /* JADX WARN: Code duplicated, block: B:116:0x0222  */
    /* JADX WARN: Code duplicated, block: B:118:0x0227  */
    /* JADX WARN: Code duplicated, block: B:121:0x0231  */
    /* JADX WARN: Code duplicated, block: B:123:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:49:0x0085  */
    /* JADX WARN: Code duplicated, block: B:50:0x0088  */
    /* JADX WARN: Code duplicated, block: B:52:0x008c  */
    /* JADX WARN: Code duplicated, block: B:54:0x0092  */
    /* JADX WARN: Code duplicated, block: B:55:0x0095  */
    /* JADX WARN: Code duplicated, block: B:59:0x009e  */
    /* JADX WARN: Code duplicated, block: B:60:0x00a0  */
    /* JADX WARN: Code duplicated, block: B:63:0x00a9 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:64:0x00ab  */
    /* JADX WARN: Code duplicated, block: B:65:0x00ae  */
    /* JADX WARN: Code duplicated, block: B:68:0x00b6  */
    /* JADX WARN: Code duplicated, block: B:71:0x00e8  */
    /* JADX WARN: Code duplicated, block: B:74:0x00f2  */
    /* JADX WARN: Code duplicated, block: B:75:0x00f5  */
    /* JADX WARN: Code duplicated, block: B:78:0x00fd  */
    /* JADX WARN: Code duplicated, block: B:81:0x011a  */
    /* JADX WARN: Code duplicated, block: B:83:0x011f  */
    /* JADX WARN: Code duplicated, block: B:86:0x0127  */
    /* JADX WARN: Code duplicated, block: B:89:0x016d  */
    /* JADX WARN: Code duplicated, block: B:92:0x0174  */
    /* JADX WARN: Code duplicated, block: B:93:0x0177  */
    /* JADX WARN: Code duplicated, block: B:96:0x017f  */
    /* JADX WARN: Code duplicated, block: B:99:0x019c  */
    public static final void d(@NotNull final a1<Boolean> a1Var, @NotNull final b2<f2> b2Var, @NotNull final w2 w2Var, @Nullable e eVar, @NotNull final Function3<? super f0, ? super m, ? super Integer, Unit> function3, @Nullable m mVar, final int i6, final int i7) {
        int i8;
        e eVar2;
        int i9;
        boolean z5;
        final e eVar3;
        w3 w3VarC;
        e eVar4;
        boolean zBooleanValue;
        float f6;
        final v4 v4VarT;
        boolean zBooleanValue2;
        float f7;
        final v4 v4VarT2;
        boolean zChanged;
        Object objN;
        m mVarA = mVar.A(1077393800);
        if ((i7 & 1) != 0) {
            i8 = i6 | 6;
        } else if ((i6 & 6) == 0) {
            i8 = ((i6 & 8) == 0 ? mVarA.changed(a1Var) : mVarA.P(a1Var) ? 4 : 2) | i6;
        } else {
            i8 = i6;
        }
        if ((i7 & 2) != 0) {
            i8 |= 48;
        } else if ((i6 & 48) == 0) {
            i8 |= mVarA.changed(b2Var) ? 32 : 16;
        }
        if ((i7 & 4) != 0) {
            i8 |= 384;
        } else if ((i6 & 384) == 0) {
            i8 |= mVarA.changed(w2Var) ? 256 : 128;
        }
        int i10 = i7 & 8;
        if (i10 == 0) {
            if ((i6 & 3072) == 0) {
                eVar2 = eVar;
                i8 |= mVarA.changed(eVar2) ? 2048 : 1024;
            }
            if ((i7 & 16) != 0) {
                i8 |= 24576;
            } else if ((i6 & 24576) == 0) {
                if (mVarA.P(function3)) {
                    i9 = 16384;
                } else {
                    i9 = 8192;
                }
                i8 |= i9;
            }
            if ((i8 & 9363) != 9362) {
                z5 = true;
            } else {
                z5 = false;
            }
            if (mVarA.e(z5, i8 & 1)) {
                if (i10 != 0) {
                    eVar4 = e.INSTANCE;
                } else {
                    eVar4 = eVar2;
                }
                if (w.P()) {
                    w.Y(1077393800, i8, -1, "androidx.compose.material.DropdownMenuContent (Menu.kt:154)");
                }
                i2 i2VarW = t2.w(a1Var, "DropDownMenu", mVarA, a1.f10d | 48 | (i8 & 14), 0);
                c cVar = c.f9154a;
                FloatCompanionObject floatCompanionObject = FloatCompanionObject.INSTANCE;
                a0.w2<Float, o> w2VarO = q3.O(floatCompanionObject);
                zBooleanValue = ((Boolean) i2VarW.p()).booleanValue();
                mVarA.s(-1833869404);
                if (w.P()) {
                    w.Y(-1833869404, 0, -1, "androidx.compose.material.DropdownMenuContent.<anonymous> (Menu.kt:170)");
                }
                if (zBooleanValue) {
                    f6 = 1.0f;
                } else {
                    f6 = 0.8f;
                }
                if (w.P()) {
                    w.X();
                }
                mVarA.q();
                Float fValueOf = Float.valueOf(f6);
                boolean zBooleanValue3 = ((Boolean) i2VarW.w()).booleanValue();
                mVarA.s(-1833869404);
                if (w.P()) {
                    w.Y(-1833869404, 0, -1, "androidx.compose.material.DropdownMenuContent.<anonymous> (Menu.kt:170)");
                }
                float f8 = zBooleanValue3 ? 1.0f : 0.8f;
                if (w.P()) {
                    w.X();
                }
                mVarA.q();
                int i11 = i8;
                e eVar5 = eVar4;
                v4VarT = t2.t(i2VarW, fValueOf, Float.valueOf(f8), (h0) cVar.invoke(i2VarW.u(), mVarA, 0), w2VarO, "FloatAnimation", mVarA, 0);
                b bVar = b.f9153a;
                a0.w2<Float, o> w2VarO2 = q3.O(floatCompanionObject);
                zBooleanValue2 = ((Boolean) i2VarW.p()).booleanValue();
                mVarA.s(-1578341192);
                if (w.P()) {
                    w.Y(-1578341192, 0, -1, "androidx.compose.material.DropdownMenuContent.<anonymous> (Menu.kt:191)");
                }
                if (zBooleanValue2) {
                    f7 = 1.0f;
                } else {
                    f7 = 0.0f;
                }
                if (w.P()) {
                    w.X();
                }
                mVarA.q();
                Float fValueOf2 = Float.valueOf(f7);
                boolean zBooleanValue4 = ((Boolean) i2VarW.w()).booleanValue();
                mVarA.s(-1578341192);
                if (w.P()) {
                    w.Y(-1578341192, 0, -1, "androidx.compose.material.DropdownMenuContent.<anonymous> (Menu.kt:191)");
                }
                float f9 = zBooleanValue4 ? 1.0f : 0.0f;
                if (w.P()) {
                    w.X();
                }
                mVarA.q();
                v4VarT2 = t2.t(i2VarW, fValueOf2, Float.valueOf(f9), (h0) bVar.invoke(i2VarW.u(), mVarA, 0), w2VarO2, "FloatAnimation", mVarA, 0);
                e.Companion companion = e.INSTANCE;
                zChanged = ((i11 & 112) == 32) | mVarA.changed(v4VarT) | mVarA.changed(v4VarT2);
                objN = mVarA.N();
                if (zChanged || objN == m.INSTANCE.a()) {
                    objN = new Function1() { // from class: c1.g4
                        public final Object invoke(Object obj) {
                            return i4.g(b2Var, v4VarT, v4VarT2, (x0) obj);
                        }
                    };
                    mVarA.G(objN);
                }
                k0.a(w0.a(companion, (Function1) objN), null, 0L, 0L, null, f9143a, v.e(-707086267, true, new a(eVar5, w2Var, function3), mVarA, 54), mVarA, 1769472, 30);
                mVarA = mVarA;
                if (w.P()) {
                    w.X();
                }
                eVar3 = eVar5;
            } else {
                mVarA.n();
                eVar3 = eVar2;
            }
            w3VarC = mVarA.C();
            if (w3VarC != null) {
                w3VarC.a(new Function2() { // from class: c1.h4
                    public final Object invoke(Object obj, Object obj2) {
                        return i4.h(a1Var, b2Var, w2Var, eVar3, function3, i6, i7, (m) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i8 |= 3072;
        eVar2 = eVar;
        if ((i7 & 16) != 0) {
            i8 |= 24576;
        } else if ((i6 & 24576) == 0) {
            if (mVarA.P(function3)) {
                i9 = 16384;
            } else {
                i9 = 8192;
            }
            i8 |= i9;
        }
        if ((i8 & 9363) != 9362) {
            z5 = true;
        } else {
            z5 = false;
        }
        if (mVarA.e(z5, i8 & 1)) {
            if (i10 != 0) {
                eVar4 = e.INSTANCE;
            } else {
                eVar4 = eVar2;
            }
            if (w.P()) {
                w.Y(1077393800, i8, -1, "androidx.compose.material.DropdownMenuContent (Menu.kt:154)");
            }
            i2 i2VarW2 = t2.w(a1Var, "DropDownMenu", mVarA, a1.f10d | 48 | (i8 & 14), 0);
            c cVar2 = c.f9154a;
            FloatCompanionObject floatCompanionObject2 = FloatCompanionObject.INSTANCE;
            a0.w2<Float, o> w2VarO3 = q3.O(floatCompanionObject2);
            zBooleanValue = ((Boolean) i2VarW2.p()).booleanValue();
            mVarA.s(-1833869404);
            if (w.P()) {
                w.Y(-1833869404, 0, -1, "androidx.compose.material.DropdownMenuContent.<anonymous> (Menu.kt:170)");
            }
            if (zBooleanValue) {
                f6 = 1.0f;
            } else {
                f6 = 0.8f;
            }
            if (w.P()) {
                w.X();
            }
            mVarA.q();
            Float fValueOf3 = Float.valueOf(f6);
            boolean zBooleanValue5 = ((Boolean) i2VarW2.w()).booleanValue();
            mVarA.s(-1833869404);
            if (w.P()) {
                w.Y(-1833869404, 0, -1, "androidx.compose.material.DropdownMenuContent.<anonymous> (Menu.kt:170)");
            }
            if (zBooleanValue5) {
            }
            if (w.P()) {
                w.X();
            }
            mVarA.q();
            int i12 = i8;
            e eVar6 = eVar4;
            v4VarT = t2.t(i2VarW2, fValueOf3, Float.valueOf(f8), (h0) cVar2.invoke(i2VarW2.u(), mVarA, 0), w2VarO3, "FloatAnimation", mVarA, 0);
            b bVar2 = b.f9153a;
            a0.w2<Float, o> w2VarO4 = q3.O(floatCompanionObject2);
            zBooleanValue2 = ((Boolean) i2VarW2.p()).booleanValue();
            mVarA.s(-1578341192);
            if (w.P()) {
                w.Y(-1578341192, 0, -1, "androidx.compose.material.DropdownMenuContent.<anonymous> (Menu.kt:191)");
            }
            if (zBooleanValue2) {
                f7 = 1.0f;
            } else {
                f7 = 0.0f;
            }
            if (w.P()) {
                w.X();
            }
            mVarA.q();
            Float fValueOf4 = Float.valueOf(f7);
            boolean zBooleanValue6 = ((Boolean) i2VarW2.w()).booleanValue();
            mVarA.s(-1578341192);
            if (w.P()) {
                w.Y(-1578341192, 0, -1, "androidx.compose.material.DropdownMenuContent.<anonymous> (Menu.kt:191)");
            }
            if (zBooleanValue6) {
            }
            if (w.P()) {
                w.X();
            }
            mVarA.q();
            v4VarT2 = t2.t(i2VarW2, fValueOf4, Float.valueOf(f9), (h0) bVar2.invoke(i2VarW2.u(), mVarA, 0), w2VarO4, "FloatAnimation", mVarA, 0);
            e.Companion companion2 = e.INSTANCE;
            zChanged = ((i12 & 112) == 32) | mVarA.changed(v4VarT) | mVarA.changed(v4VarT2);
            objN = mVarA.N();
            if (zChanged) {
                objN = new Function1() { // from class: c1.g4
                    public final Object invoke(Object obj) {
                        return i4.g(b2Var, v4VarT, v4VarT2, (x0) obj);
                    }
                };
                mVarA.G(objN);
            } else {
                objN = new Function1() { // from class: c1.g4
                    public final Object invoke(Object obj) {
                        return i4.g(b2Var, v4VarT, v4VarT2, (x0) obj);
                    }
                };
                mVarA.G(objN);
            }
            k0.a(w0.a(companion2, (Function1) objN), null, 0L, 0L, null, f9143a, v.e(-707086267, true, new a(eVar6, w2Var, function3), mVarA, 54), mVarA, 1769472, 30);
            mVarA = mVarA;
            if (w.P()) {
                w.X();
            }
            eVar3 = eVar6;
        } else {
            mVarA.n();
            eVar3 = eVar2;
        }
        w3VarC = mVarA.C();
        if (w3VarC != null) {
            w3VarC.a(new Function2() { // from class: c1.h4
                public final Object invoke(Object obj, Object obj2) {
                    return i4.h(a1Var, b2Var, w2Var, eVar3, function3, i6, i7, (m) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    private static final float e(v4<Float> v4Var) {
        return v4Var.getValue().floatValue();
    }

    private static final float f(v4<Float> v4Var) {
        return v4Var.getValue().floatValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit g(b2 b2Var, v4 v4Var, v4 v4Var2, x0 x0Var) {
        x0Var.z(e(v4Var));
        x0Var.D(e(v4Var));
        x0Var.c(f(v4Var2));
        x0Var.e0(((f2) b2Var.getValue()).getPackedValue());
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit h(a1 a1Var, b2 b2Var, w2 w2Var, e eVar, Function3 function3, int i6, int i7, m mVar, int i8) {
        d(a1Var, b2Var, w2Var, eVar, function3, mVar, b3.a(i6 | 1), i7);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Code duplicated, block: B:101:0x0186  */
    /* JADX WARN: Code duplicated, block: B:104:0x01c2  */
    /* JADX WARN: Code duplicated, block: B:106:0x01c9  */
    /* JADX WARN: Code duplicated, block: B:109:0x01d8  */
    /* JADX WARN: Code duplicated, block: B:111:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:26:0x0047  */
    /* JADX WARN: Code duplicated, block: B:28:0x004c  */
    /* JADX WARN: Code duplicated, block: B:30:0x0050  */
    /* JADX WARN: Code duplicated, block: B:32:0x0058  */
    /* JADX WARN: Code duplicated, block: B:33:0x005b  */
    /* JADX WARN: Code duplicated, block: B:37:0x0062  */
    /* JADX WARN: Code duplicated, block: B:39:0x0067  */
    /* JADX WARN: Code duplicated, block: B:41:0x006b  */
    /* JADX WARN: Code duplicated, block: B:43:0x0073  */
    /* JADX WARN: Code duplicated, block: B:44:0x0076  */
    /* JADX WARN: Code duplicated, block: B:48:0x007d  */
    /* JADX WARN: Code duplicated, block: B:50:0x0082  */
    /* JADX WARN: Code duplicated, block: B:52:0x0086  */
    /* JADX WARN: Code duplicated, block: B:54:0x008e  */
    /* JADX WARN: Code duplicated, block: B:55:0x0091  */
    /* JADX WARN: Code duplicated, block: B:59:0x009a  */
    /* JADX WARN: Code duplicated, block: B:60:0x009c  */
    /* JADX WARN: Code duplicated, block: B:62:0x00a0  */
    /* JADX WARN: Code duplicated, block: B:64:0x00a6  */
    /* JADX WARN: Code duplicated, block: B:65:0x00a9  */
    /* JADX WARN: Code duplicated, block: B:69:0x00b6  */
    /* JADX WARN: Code duplicated, block: B:70:0x00b8  */
    /* JADX WARN: Code duplicated, block: B:73:0x00c1 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:74:0x00c3  */
    /* JADX WARN: Code duplicated, block: B:75:0x00c7  */
    /* JADX WARN: Code duplicated, block: B:78:0x00cb  */
    /* JADX WARN: Code duplicated, block: B:79:0x00cd  */
    /* JADX WARN: Code duplicated, block: B:81:0x00d1  */
    /* JADX WARN: Code duplicated, block: B:82:0x00d8  */
    /* JADX WARN: Code duplicated, block: B:85:0x00dc  */
    /* JADX WARN: Code duplicated, block: B:86:0x00de  */
    /* JADX WARN: Code duplicated, block: B:89:0x00e6  */
    /* JADX WARN: Code duplicated, block: B:92:0x0149  */
    /* JADX WARN: Code duplicated, block: B:95:0x0155  */
    /* JADX WARN: Code duplicated, block: B:96:0x0159  */
    /* JADX WARN: Code duplicated, block: B:99:0x0178  */
    public static final void i(@NotNull final Function0<Unit> function0, @Nullable e eVar, boolean z5, @Nullable s2 s2Var, @Nullable f0.m mVar, @NotNull final Function3<? super f3, ? super m, ? super Integer, Unit> function3, @Nullable m mVar2, final int i6, final int i7) {
        Function0<Unit> function1;
        int i8;
        e eVar2;
        int i9;
        int i10;
        int i11;
        s2 s2Var2;
        int i12;
        int i13;
        int i14;
        int i15;
        boolean z6;
        final boolean z7;
        final f0.m mVar3;
        final e eVar3;
        final s2 s2VarA;
        w3 w3VarC;
        e eVar4;
        boolean z8;
        f0.m mVar4;
        int iA;
        Function0<g> function0A;
        m mVarA;
        Function2<g, Integer, Unit> function2B;
        m mVarA2 = mVar2.A(-674391690);
        if ((i7 & 1) != 0) {
            i8 = i6 | 6;
            function1 = function0;
        } else {
            function1 = function0;
            if ((i6 & 6) == 0) {
                i8 = (mVarA2.P(function1) ? 4 : 2) | i6;
            } else {
                i8 = i6;
            }
        }
        int i16 = i7 & 2;
        if (i16 == 0) {
            if ((i6 & 48) == 0) {
                eVar2 = eVar;
                i8 |= mVarA2.changed(eVar2) ? 32 : 16;
            }
            i9 = i7 & 4;
            if (i9 != 0) {
                if ((i6 & 384) == 0) {
                    if (mVarA2.t(z5)) {
                        i10 = 256;
                    } else {
                        i10 = 128;
                    }
                    i8 |= i10;
                }
                i11 = i7 & 8;
                if (i11 != 0) {
                    if ((i6 & 3072) == 0) {
                        s2Var2 = s2Var;
                        if (mVarA2.changed(s2Var2)) {
                            i12 = 2048;
                        } else {
                            i12 = 1024;
                        }
                        i8 |= i12;
                    }
                    i13 = i7 & 16;
                    if (i13 != 0) {
                        if ((i6 & 24576) == 0) {
                            if (mVarA2.changed(mVar)) {
                                i14 = 16384;
                            } else {
                                i14 = 8192;
                            }
                            i8 |= i14;
                        }
                        if ((i7 & 32) != 0) {
                            i8 |= 196608;
                        } else if ((i6 & 196608) == 0) {
                            if (mVarA2.P(function3)) {
                                i15 = 131072;
                            } else {
                                i15 = 65536;
                            }
                            i8 |= i15;
                        }
                        if ((74899 & i8) != 74898) {
                            z6 = true;
                        } else {
                            z6 = false;
                        }
                        if (mVarA2.e(z6, i8 & 1)) {
                            if (i16 != 0) {
                                eVar4 = e.INSTANCE;
                            } else {
                                eVar4 = eVar2;
                            }
                            if (i9 != 0) {
                                z8 = true;
                            } else {
                                z8 = z5;
                            }
                            if (i11 != 0) {
                                s2VarA = e4.f8925a.a();
                            } else {
                                s2VarA = s2Var2;
                            }
                            if (i13 != 0) {
                                mVar4 = null;
                            } else {
                                mVar4 = mVar;
                            }
                            if (w.P()) {
                                w.Y(-674391690, i8, -1, "androidx.compose.material.DropdownMenuItemContent (Menu.kt:228)");
                            }
                            e eVarL = p2.l(i3.v(i3.h(z.f(eVar4, mVar4, g6.h(true, 0.0f, 0L, 6, null), z8, null, null, function1, 24, null), 0.0f, 1, null), f9147e, f9149g, f9148f, 0.0f, 8, null), s2VarA);
                            d0 d0VarB = c3.b(j.f3637a.j(), b2.e.INSTANCE.i(), mVarA2, 48);
                            iA = p008n1.h.a(mVarA2, 0);
                            i0 i0VarF = mVarA2.f();
                            e eVarE = androidx.compose.ui.c.e(mVarA2, eVarL);
                            g.Companion companion = g.INSTANCE;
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
                            oa.j(z3.f10204a.c(mVarA2, 6).getSubtitle1(), v.e(-77738101, true, new d(z8, function3, g3.f3574a), mVarA2, 54), mVarA2, 48);
                            mVarA2.i();
                            if (w.P()) {
                                w.X();
                            }
                            eVar3 = eVar4;
                            mVar3 = mVar4;
                            z7 = z8;
                        } else {
                            mVarA2.n();
                            z7 = z5;
                            mVar3 = mVar;
                            eVar3 = eVar2;
                            s2VarA = s2Var2;
                        }
                        w3VarC = mVarA2.C();
                        if (w3VarC != null) {
                            w3VarC.a(new Function2() { // from class: c1.f4
                                public final Object invoke(Object obj, Object obj2) {
                                    return i4.j(function0, eVar3, z7, s2VarA, mVar3, function3, i6, i7, (m) obj, ((Integer) obj2).intValue());
                                }
                            });
                        }
                    }
                    i8 |= 24576;
                    if ((i7 & 32) != 0) {
                        i8 |= 196608;
                    } else if ((i6 & 196608) == 0) {
                        if (mVarA2.P(function3)) {
                            i15 = 131072;
                        } else {
                            i15 = 65536;
                        }
                        i8 |= i15;
                    }
                    if ((74899 & i8) != 74898) {
                        z6 = true;
                    } else {
                        z6 = false;
                    }
                    if (mVarA2.e(z6, i8 & 1)) {
                        if (i16 != 0) {
                            eVar4 = e.INSTANCE;
                        } else {
                            eVar4 = eVar2;
                        }
                        if (i9 != 0) {
                            z8 = true;
                        } else {
                            z8 = z5;
                        }
                        if (i11 != 0) {
                            s2VarA = e4.f8925a.a();
                        } else {
                            s2VarA = s2Var2;
                        }
                        if (i13 != 0) {
                            mVar4 = null;
                        } else {
                            mVar4 = mVar;
                        }
                        if (w.P()) {
                            w.Y(-674391690, i8, -1, "androidx.compose.material.DropdownMenuItemContent (Menu.kt:228)");
                        }
                        e eVarL2 = p2.l(i3.v(i3.h(z.f(eVar4, mVar4, g6.h(true, 0.0f, 0L, 6, null), z8, null, null, function1, 24, null), 0.0f, 1, null), f9147e, f9149g, f9148f, 0.0f, 8, null), s2VarA);
                        d0 d0VarB2 = c3.b(j.f3637a.j(), b2.e.INSTANCE.i(), mVarA2, 48);
                        iA = p008n1.h.a(mVarA2, 0);
                        i0 i0VarF2 = mVarA2.f();
                        e eVarE2 = androidx.compose.ui.c.e(mVarA2, eVarL2);
                        g.Companion companion2 = g.INSTANCE;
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
                        oa.j(z3.f10204a.c(mVarA2, 6).getSubtitle1(), v.e(-77738101, true, new d(z8, function3, g3.f3574a), mVarA2, 54), mVarA2, 48);
                        mVarA2.i();
                        if (w.P()) {
                            w.X();
                        }
                        eVar3 = eVar4;
                        mVar3 = mVar4;
                        z7 = z8;
                    } else {
                        mVarA2.n();
                        z7 = z5;
                        mVar3 = mVar;
                        eVar3 = eVar2;
                        s2VarA = s2Var2;
                    }
                    w3VarC = mVarA2.C();
                    if (w3VarC != null) {
                        w3VarC.a(new Function2() { // from class: c1.f4
                            public final Object invoke(Object obj, Object obj2) {
                                return i4.j(function0, eVar3, z7, s2VarA, mVar3, function3, i6, i7, (m) obj, ((Integer) obj2).intValue());
                            }
                        });
                    }
                }
                i8 |= 3072;
                s2Var2 = s2Var;
                i13 = i7 & 16;
                if (i13 != 0) {
                    if ((i6 & 24576) == 0) {
                        if (mVarA2.changed(mVar)) {
                            i14 = 16384;
                        } else {
                            i14 = 8192;
                        }
                        i8 |= i14;
                    }
                    if ((i7 & 32) != 0) {
                        i8 |= 196608;
                    } else if ((i6 & 196608) == 0) {
                        if (mVarA2.P(function3)) {
                            i15 = 131072;
                        } else {
                            i15 = 65536;
                        }
                        i8 |= i15;
                    }
                    if ((74899 & i8) != 74898) {
                        z6 = true;
                    } else {
                        z6 = false;
                    }
                    if (mVarA2.e(z6, i8 & 1)) {
                        if (i16 != 0) {
                            eVar4 = e.INSTANCE;
                        } else {
                            eVar4 = eVar2;
                        }
                        if (i9 != 0) {
                            z8 = true;
                        } else {
                            z8 = z5;
                        }
                        if (i11 != 0) {
                            s2VarA = e4.f8925a.a();
                        } else {
                            s2VarA = s2Var2;
                        }
                        if (i13 != 0) {
                            mVar4 = null;
                        } else {
                            mVar4 = mVar;
                        }
                        if (w.P()) {
                            w.Y(-674391690, i8, -1, "androidx.compose.material.DropdownMenuItemContent (Menu.kt:228)");
                        }
                        e eVarL3 = p2.l(i3.v(i3.h(z.f(eVar4, mVar4, g6.h(true, 0.0f, 0L, 6, null), z8, null, null, function1, 24, null), 0.0f, 1, null), f9147e, f9149g, f9148f, 0.0f, 8, null), s2VarA);
                        d0 d0VarB3 = c3.b(j.f3637a.j(), b2.e.INSTANCE.i(), mVarA2, 48);
                        iA = p008n1.h.a(mVarA2, 0);
                        i0 i0VarF3 = mVarA2.f();
                        e eVarE3 = androidx.compose.ui.c.e(mVarA2, eVarL3);
                        g.Companion companion3 = g.INSTANCE;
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
                        z4.b(mVarA, d0VarB3, companion3.e());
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
                        oa.j(z3.f10204a.c(mVarA2, 6).getSubtitle1(), v.e(-77738101, true, new d(z8, function3, g3.f3574a), mVarA2, 54), mVarA2, 48);
                        mVarA2.i();
                        if (w.P()) {
                            w.X();
                        }
                        eVar3 = eVar4;
                        mVar3 = mVar4;
                        z7 = z8;
                    } else {
                        mVarA2.n();
                        z7 = z5;
                        mVar3 = mVar;
                        eVar3 = eVar2;
                        s2VarA = s2Var2;
                    }
                    w3VarC = mVarA2.C();
                    if (w3VarC != null) {
                        w3VarC.a(new Function2() { // from class: c1.f4
                            public final Object invoke(Object obj, Object obj2) {
                                return i4.j(function0, eVar3, z7, s2VarA, mVar3, function3, i6, i7, (m) obj, ((Integer) obj2).intValue());
                            }
                        });
                    }
                }
                i8 |= 24576;
                if ((i7 & 32) != 0) {
                    i8 |= 196608;
                } else if ((i6 & 196608) == 0) {
                    if (mVarA2.P(function3)) {
                        i15 = 131072;
                    } else {
                        i15 = 65536;
                    }
                    i8 |= i15;
                }
                if ((74899 & i8) != 74898) {
                    z6 = true;
                } else {
                    z6 = false;
                }
                if (mVarA2.e(z6, i8 & 1)) {
                    if (i16 != 0) {
                        eVar4 = e.INSTANCE;
                    } else {
                        eVar4 = eVar2;
                    }
                    if (i9 != 0) {
                        z8 = true;
                    } else {
                        z8 = z5;
                    }
                    if (i11 != 0) {
                        s2VarA = e4.f8925a.a();
                    } else {
                        s2VarA = s2Var2;
                    }
                    if (i13 != 0) {
                        mVar4 = null;
                    } else {
                        mVar4 = mVar;
                    }
                    if (w.P()) {
                        w.Y(-674391690, i8, -1, "androidx.compose.material.DropdownMenuItemContent (Menu.kt:228)");
                    }
                    e eVarL4 = p2.l(i3.v(i3.h(z.f(eVar4, mVar4, g6.h(true, 0.0f, 0L, 6, null), z8, null, null, function1, 24, null), 0.0f, 1, null), f9147e, f9149g, f9148f, 0.0f, 8, null), s2VarA);
                    d0 d0VarB4 = c3.b(j.f3637a.j(), b2.e.INSTANCE.i(), mVarA2, 48);
                    iA = p008n1.h.a(mVarA2, 0);
                    i0 i0VarF4 = mVarA2.f();
                    e eVarE4 = androidx.compose.ui.c.e(mVarA2, eVarL4);
                    g.Companion companion4 = g.INSTANCE;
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
                    z4.b(mVarA, d0VarB4, companion4.e());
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
                    oa.j(z3.f10204a.c(mVarA2, 6).getSubtitle1(), v.e(-77738101, true, new d(z8, function3, g3.f3574a), mVarA2, 54), mVarA2, 48);
                    mVarA2.i();
                    if (w.P()) {
                        w.X();
                    }
                    eVar3 = eVar4;
                    mVar3 = mVar4;
                    z7 = z8;
                } else {
                    mVarA2.n();
                    z7 = z5;
                    mVar3 = mVar;
                    eVar3 = eVar2;
                    s2VarA = s2Var2;
                }
                w3VarC = mVarA2.C();
                if (w3VarC != null) {
                    w3VarC.a(new Function2() { // from class: c1.f4
                        public final Object invoke(Object obj, Object obj2) {
                            return i4.j(function0, eVar3, z7, s2VarA, mVar3, function3, i6, i7, (m) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i8 |= 384;
            i11 = i7 & 8;
            if (i11 != 0) {
                if ((i6 & 3072) == 0) {
                    s2Var2 = s2Var;
                    if (mVarA2.changed(s2Var2)) {
                        i12 = 2048;
                    } else {
                        i12 = 1024;
                    }
                    i8 |= i12;
                }
                i13 = i7 & 16;
                if (i13 != 0) {
                    if ((i6 & 24576) == 0) {
                        if (mVarA2.changed(mVar)) {
                            i14 = 16384;
                        } else {
                            i14 = 8192;
                        }
                        i8 |= i14;
                    }
                    if ((i7 & 32) != 0) {
                        i8 |= 196608;
                    } else if ((i6 & 196608) == 0) {
                        if (mVarA2.P(function3)) {
                            i15 = 131072;
                        } else {
                            i15 = 65536;
                        }
                        i8 |= i15;
                    }
                    if ((74899 & i8) != 74898) {
                        z6 = true;
                    } else {
                        z6 = false;
                    }
                    if (mVarA2.e(z6, i8 & 1)) {
                        if (i16 != 0) {
                            eVar4 = e.INSTANCE;
                        } else {
                            eVar4 = eVar2;
                        }
                        if (i9 != 0) {
                            z8 = true;
                        } else {
                            z8 = z5;
                        }
                        if (i11 != 0) {
                            s2VarA = e4.f8925a.a();
                        } else {
                            s2VarA = s2Var2;
                        }
                        if (i13 != 0) {
                            mVar4 = null;
                        } else {
                            mVar4 = mVar;
                        }
                        if (w.P()) {
                            w.Y(-674391690, i8, -1, "androidx.compose.material.DropdownMenuItemContent (Menu.kt:228)");
                        }
                        e eVarL5 = p2.l(i3.v(i3.h(z.f(eVar4, mVar4, g6.h(true, 0.0f, 0L, 6, null), z8, null, null, function1, 24, null), 0.0f, 1, null), f9147e, f9149g, f9148f, 0.0f, 8, null), s2VarA);
                        d0 d0VarB5 = c3.b(j.f3637a.j(), b2.e.INSTANCE.i(), mVarA2, 48);
                        iA = p008n1.h.a(mVarA2, 0);
                        i0 i0VarF5 = mVarA2.f();
                        e eVarE5 = androidx.compose.ui.c.e(mVarA2, eVarL5);
                        g.Companion companion5 = g.INSTANCE;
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
                        z4.b(mVarA, d0VarB5, companion5.e());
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
                        oa.j(z3.f10204a.c(mVarA2, 6).getSubtitle1(), v.e(-77738101, true, new d(z8, function3, g3.f3574a), mVarA2, 54), mVarA2, 48);
                        mVarA2.i();
                        if (w.P()) {
                            w.X();
                        }
                        eVar3 = eVar4;
                        mVar3 = mVar4;
                        z7 = z8;
                    } else {
                        mVarA2.n();
                        z7 = z5;
                        mVar3 = mVar;
                        eVar3 = eVar2;
                        s2VarA = s2Var2;
                    }
                    w3VarC = mVarA2.C();
                    if (w3VarC != null) {
                        w3VarC.a(new Function2() { // from class: c1.f4
                            public final Object invoke(Object obj, Object obj2) {
                                return i4.j(function0, eVar3, z7, s2VarA, mVar3, function3, i6, i7, (m) obj, ((Integer) obj2).intValue());
                            }
                        });
                    }
                }
                i8 |= 24576;
                if ((i7 & 32) != 0) {
                    i8 |= 196608;
                } else if ((i6 & 196608) == 0) {
                    if (mVarA2.P(function3)) {
                        i15 = 131072;
                    } else {
                        i15 = 65536;
                    }
                    i8 |= i15;
                }
                if ((74899 & i8) != 74898) {
                    z6 = true;
                } else {
                    z6 = false;
                }
                if (mVarA2.e(z6, i8 & 1)) {
                    if (i16 != 0) {
                        eVar4 = e.INSTANCE;
                    } else {
                        eVar4 = eVar2;
                    }
                    if (i9 != 0) {
                        z8 = true;
                    } else {
                        z8 = z5;
                    }
                    if (i11 != 0) {
                        s2VarA = e4.f8925a.a();
                    } else {
                        s2VarA = s2Var2;
                    }
                    if (i13 != 0) {
                        mVar4 = null;
                    } else {
                        mVar4 = mVar;
                    }
                    if (w.P()) {
                        w.Y(-674391690, i8, -1, "androidx.compose.material.DropdownMenuItemContent (Menu.kt:228)");
                    }
                    e eVarL6 = p2.l(i3.v(i3.h(z.f(eVar4, mVar4, g6.h(true, 0.0f, 0L, 6, null), z8, null, null, function1, 24, null), 0.0f, 1, null), f9147e, f9149g, f9148f, 0.0f, 8, null), s2VarA);
                    d0 d0VarB6 = c3.b(j.f3637a.j(), b2.e.INSTANCE.i(), mVarA2, 48);
                    iA = p008n1.h.a(mVarA2, 0);
                    i0 i0VarF6 = mVarA2.f();
                    e eVarE6 = androidx.compose.ui.c.e(mVarA2, eVarL6);
                    g.Companion companion6 = g.INSTANCE;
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
                    z4.b(mVarA, d0VarB6, companion6.e());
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
                    oa.j(z3.f10204a.c(mVarA2, 6).getSubtitle1(), v.e(-77738101, true, new d(z8, function3, g3.f3574a), mVarA2, 54), mVarA2, 48);
                    mVarA2.i();
                    if (w.P()) {
                        w.X();
                    }
                    eVar3 = eVar4;
                    mVar3 = mVar4;
                    z7 = z8;
                } else {
                    mVarA2.n();
                    z7 = z5;
                    mVar3 = mVar;
                    eVar3 = eVar2;
                    s2VarA = s2Var2;
                }
                w3VarC = mVarA2.C();
                if (w3VarC != null) {
                    w3VarC.a(new Function2() { // from class: c1.f4
                        public final Object invoke(Object obj, Object obj2) {
                            return i4.j(function0, eVar3, z7, s2VarA, mVar3, function3, i6, i7, (m) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i8 |= 3072;
            s2Var2 = s2Var;
            i13 = i7 & 16;
            if (i13 != 0) {
                if ((i6 & 24576) == 0) {
                    if (mVarA2.changed(mVar)) {
                        i14 = 16384;
                    } else {
                        i14 = 8192;
                    }
                    i8 |= i14;
                }
                if ((i7 & 32) != 0) {
                    i8 |= 196608;
                } else if ((i6 & 196608) == 0) {
                    if (mVarA2.P(function3)) {
                        i15 = 131072;
                    } else {
                        i15 = 65536;
                    }
                    i8 |= i15;
                }
                if ((74899 & i8) != 74898) {
                    z6 = true;
                } else {
                    z6 = false;
                }
                if (mVarA2.e(z6, i8 & 1)) {
                    if (i16 != 0) {
                        eVar4 = e.INSTANCE;
                    } else {
                        eVar4 = eVar2;
                    }
                    if (i9 != 0) {
                        z8 = true;
                    } else {
                        z8 = z5;
                    }
                    if (i11 != 0) {
                        s2VarA = e4.f8925a.a();
                    } else {
                        s2VarA = s2Var2;
                    }
                    if (i13 != 0) {
                        mVar4 = null;
                    } else {
                        mVar4 = mVar;
                    }
                    if (w.P()) {
                        w.Y(-674391690, i8, -1, "androidx.compose.material.DropdownMenuItemContent (Menu.kt:228)");
                    }
                    e eVarL7 = p2.l(i3.v(i3.h(z.f(eVar4, mVar4, g6.h(true, 0.0f, 0L, 6, null), z8, null, null, function1, 24, null), 0.0f, 1, null), f9147e, f9149g, f9148f, 0.0f, 8, null), s2VarA);
                    d0 d0VarB7 = c3.b(j.f3637a.j(), b2.e.INSTANCE.i(), mVarA2, 48);
                    iA = p008n1.h.a(mVarA2, 0);
                    i0 i0VarF7 = mVarA2.f();
                    e eVarE7 = androidx.compose.ui.c.e(mVarA2, eVarL7);
                    g.Companion companion7 = g.INSTANCE;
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
                    z4.b(mVarA, d0VarB7, companion7.e());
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
                    oa.j(z3.f10204a.c(mVarA2, 6).getSubtitle1(), v.e(-77738101, true, new d(z8, function3, g3.f3574a), mVarA2, 54), mVarA2, 48);
                    mVarA2.i();
                    if (w.P()) {
                        w.X();
                    }
                    eVar3 = eVar4;
                    mVar3 = mVar4;
                    z7 = z8;
                } else {
                    mVarA2.n();
                    z7 = z5;
                    mVar3 = mVar;
                    eVar3 = eVar2;
                    s2VarA = s2Var2;
                }
                w3VarC = mVarA2.C();
                if (w3VarC != null) {
                    w3VarC.a(new Function2() { // from class: c1.f4
                        public final Object invoke(Object obj, Object obj2) {
                            return i4.j(function0, eVar3, z7, s2VarA, mVar3, function3, i6, i7, (m) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i8 |= 24576;
            if ((i7 & 32) != 0) {
                i8 |= 196608;
            } else if ((i6 & 196608) == 0) {
                if (mVarA2.P(function3)) {
                    i15 = 131072;
                } else {
                    i15 = 65536;
                }
                i8 |= i15;
            }
            if ((74899 & i8) != 74898) {
                z6 = true;
            } else {
                z6 = false;
            }
            if (mVarA2.e(z6, i8 & 1)) {
                if (i16 != 0) {
                    eVar4 = e.INSTANCE;
                } else {
                    eVar4 = eVar2;
                }
                if (i9 != 0) {
                    z8 = true;
                } else {
                    z8 = z5;
                }
                if (i11 != 0) {
                    s2VarA = e4.f8925a.a();
                } else {
                    s2VarA = s2Var2;
                }
                if (i13 != 0) {
                    mVar4 = null;
                } else {
                    mVar4 = mVar;
                }
                if (w.P()) {
                    w.Y(-674391690, i8, -1, "androidx.compose.material.DropdownMenuItemContent (Menu.kt:228)");
                }
                e eVarL8 = p2.l(i3.v(i3.h(z.f(eVar4, mVar4, g6.h(true, 0.0f, 0L, 6, null), z8, null, null, function1, 24, null), 0.0f, 1, null), f9147e, f9149g, f9148f, 0.0f, 8, null), s2VarA);
                d0 d0VarB8 = c3.b(j.f3637a.j(), b2.e.INSTANCE.i(), mVarA2, 48);
                iA = p008n1.h.a(mVarA2, 0);
                i0 i0VarF8 = mVarA2.f();
                e eVarE8 = androidx.compose.ui.c.e(mVarA2, eVarL8);
                g.Companion companion8 = g.INSTANCE;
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
                z4.b(mVarA, d0VarB8, companion8.e());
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
                oa.j(z3.f10204a.c(mVarA2, 6).getSubtitle1(), v.e(-77738101, true, new d(z8, function3, g3.f3574a), mVarA2, 54), mVarA2, 48);
                mVarA2.i();
                if (w.P()) {
                    w.X();
                }
                eVar3 = eVar4;
                mVar3 = mVar4;
                z7 = z8;
            } else {
                mVarA2.n();
                z7 = z5;
                mVar3 = mVar;
                eVar3 = eVar2;
                s2VarA = s2Var2;
            }
            w3VarC = mVarA2.C();
            if (w3VarC != null) {
                w3VarC.a(new Function2() { // from class: c1.f4
                    public final Object invoke(Object obj, Object obj2) {
                        return i4.j(function0, eVar3, z7, s2VarA, mVar3, function3, i6, i7, (m) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i8 |= 48;
        eVar2 = eVar;
        i9 = i7 & 4;
        if (i9 != 0) {
            if ((i6 & 384) == 0) {
                if (mVarA2.t(z5)) {
                    i10 = 256;
                } else {
                    i10 = 128;
                }
                i8 |= i10;
            }
            i11 = i7 & 8;
            if (i11 != 0) {
                if ((i6 & 3072) == 0) {
                    s2Var2 = s2Var;
                    if (mVarA2.changed(s2Var2)) {
                        i12 = 2048;
                    } else {
                        i12 = 1024;
                    }
                    i8 |= i12;
                }
                i13 = i7 & 16;
                if (i13 != 0) {
                    if ((i6 & 24576) == 0) {
                        if (mVarA2.changed(mVar)) {
                            i14 = 16384;
                        } else {
                            i14 = 8192;
                        }
                        i8 |= i14;
                    }
                    if ((i7 & 32) != 0) {
                        i8 |= 196608;
                    } else if ((i6 & 196608) == 0) {
                        if (mVarA2.P(function3)) {
                            i15 = 131072;
                        } else {
                            i15 = 65536;
                        }
                        i8 |= i15;
                    }
                    if ((74899 & i8) != 74898) {
                        z6 = true;
                    } else {
                        z6 = false;
                    }
                    if (mVarA2.e(z6, i8 & 1)) {
                        if (i16 != 0) {
                            eVar4 = e.INSTANCE;
                        } else {
                            eVar4 = eVar2;
                        }
                        if (i9 != 0) {
                            z8 = true;
                        } else {
                            z8 = z5;
                        }
                        if (i11 != 0) {
                            s2VarA = e4.f8925a.a();
                        } else {
                            s2VarA = s2Var2;
                        }
                        if (i13 != 0) {
                            mVar4 = null;
                        } else {
                            mVar4 = mVar;
                        }
                        if (w.P()) {
                            w.Y(-674391690, i8, -1, "androidx.compose.material.DropdownMenuItemContent (Menu.kt:228)");
                        }
                        e eVarL9 = p2.l(i3.v(i3.h(z.f(eVar4, mVar4, g6.h(true, 0.0f, 0L, 6, null), z8, null, null, function1, 24, null), 0.0f, 1, null), f9147e, f9149g, f9148f, 0.0f, 8, null), s2VarA);
                        d0 d0VarB9 = c3.b(j.f3637a.j(), b2.e.INSTANCE.i(), mVarA2, 48);
                        iA = p008n1.h.a(mVarA2, 0);
                        i0 i0VarF9 = mVarA2.f();
                        e eVarE9 = androidx.compose.ui.c.e(mVarA2, eVarL9);
                        g.Companion companion9 = g.INSTANCE;
                        function0A = companion9.a();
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
                        z4.b(mVarA, d0VarB9, companion9.e());
                        z4.b(mVarA, i0VarF9, companion9.g());
                        function2B = companion9.b();
                        if (mVarA.getInserting()) {
                            mVarA.G(Integer.valueOf(iA));
                            mVarA.c(Integer.valueOf(iA), function2B);
                        } else {
                            mVarA.G(Integer.valueOf(iA));
                            mVarA.c(Integer.valueOf(iA), function2B);
                        }
                        z4.b(mVarA, eVarE9, companion9.f());
                        oa.j(z3.f10204a.c(mVarA2, 6).getSubtitle1(), v.e(-77738101, true, new d(z8, function3, g3.f3574a), mVarA2, 54), mVarA2, 48);
                        mVarA2.i();
                        if (w.P()) {
                            w.X();
                        }
                        eVar3 = eVar4;
                        mVar3 = mVar4;
                        z7 = z8;
                    } else {
                        mVarA2.n();
                        z7 = z5;
                        mVar3 = mVar;
                        eVar3 = eVar2;
                        s2VarA = s2Var2;
                    }
                    w3VarC = mVarA2.C();
                    if (w3VarC != null) {
                        w3VarC.a(new Function2() { // from class: c1.f4
                            public final Object invoke(Object obj, Object obj2) {
                                return i4.j(function0, eVar3, z7, s2VarA, mVar3, function3, i6, i7, (m) obj, ((Integer) obj2).intValue());
                            }
                        });
                    }
                }
                i8 |= 24576;
                if ((i7 & 32) != 0) {
                    i8 |= 196608;
                } else if ((i6 & 196608) == 0) {
                    if (mVarA2.P(function3)) {
                        i15 = 131072;
                    } else {
                        i15 = 65536;
                    }
                    i8 |= i15;
                }
                if ((74899 & i8) != 74898) {
                    z6 = true;
                } else {
                    z6 = false;
                }
                if (mVarA2.e(z6, i8 & 1)) {
                    if (i16 != 0) {
                        eVar4 = e.INSTANCE;
                    } else {
                        eVar4 = eVar2;
                    }
                    if (i9 != 0) {
                        z8 = true;
                    } else {
                        z8 = z5;
                    }
                    if (i11 != 0) {
                        s2VarA = e4.f8925a.a();
                    } else {
                        s2VarA = s2Var2;
                    }
                    if (i13 != 0) {
                        mVar4 = null;
                    } else {
                        mVar4 = mVar;
                    }
                    if (w.P()) {
                        w.Y(-674391690, i8, -1, "androidx.compose.material.DropdownMenuItemContent (Menu.kt:228)");
                    }
                    e eVarL10 = p2.l(i3.v(i3.h(z.f(eVar4, mVar4, g6.h(true, 0.0f, 0L, 6, null), z8, null, null, function1, 24, null), 0.0f, 1, null), f9147e, f9149g, f9148f, 0.0f, 8, null), s2VarA);
                    d0 d0VarB10 = c3.b(j.f3637a.j(), b2.e.INSTANCE.i(), mVarA2, 48);
                    iA = p008n1.h.a(mVarA2, 0);
                    i0 i0VarF10 = mVarA2.f();
                    e eVarE10 = androidx.compose.ui.c.e(mVarA2, eVarL10);
                    g.Companion companion10 = g.INSTANCE;
                    function0A = companion10.a();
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
                    z4.b(mVarA, d0VarB10, companion10.e());
                    z4.b(mVarA, i0VarF10, companion10.g());
                    function2B = companion10.b();
                    if (mVarA.getInserting()) {
                        mVarA.G(Integer.valueOf(iA));
                        mVarA.c(Integer.valueOf(iA), function2B);
                    } else {
                        mVarA.G(Integer.valueOf(iA));
                        mVarA.c(Integer.valueOf(iA), function2B);
                    }
                    z4.b(mVarA, eVarE10, companion10.f());
                    oa.j(z3.f10204a.c(mVarA2, 6).getSubtitle1(), v.e(-77738101, true, new d(z8, function3, g3.f3574a), mVarA2, 54), mVarA2, 48);
                    mVarA2.i();
                    if (w.P()) {
                        w.X();
                    }
                    eVar3 = eVar4;
                    mVar3 = mVar4;
                    z7 = z8;
                } else {
                    mVarA2.n();
                    z7 = z5;
                    mVar3 = mVar;
                    eVar3 = eVar2;
                    s2VarA = s2Var2;
                }
                w3VarC = mVarA2.C();
                if (w3VarC != null) {
                    w3VarC.a(new Function2() { // from class: c1.f4
                        public final Object invoke(Object obj, Object obj2) {
                            return i4.j(function0, eVar3, z7, s2VarA, mVar3, function3, i6, i7, (m) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i8 |= 3072;
            s2Var2 = s2Var;
            i13 = i7 & 16;
            if (i13 != 0) {
                if ((i6 & 24576) == 0) {
                    if (mVarA2.changed(mVar)) {
                        i14 = 16384;
                    } else {
                        i14 = 8192;
                    }
                    i8 |= i14;
                }
                if ((i7 & 32) != 0) {
                    i8 |= 196608;
                } else if ((i6 & 196608) == 0) {
                    if (mVarA2.P(function3)) {
                        i15 = 131072;
                    } else {
                        i15 = 65536;
                    }
                    i8 |= i15;
                }
                if ((74899 & i8) != 74898) {
                    z6 = true;
                } else {
                    z6 = false;
                }
                if (mVarA2.e(z6, i8 & 1)) {
                    if (i16 != 0) {
                        eVar4 = e.INSTANCE;
                    } else {
                        eVar4 = eVar2;
                    }
                    if (i9 != 0) {
                        z8 = true;
                    } else {
                        z8 = z5;
                    }
                    if (i11 != 0) {
                        s2VarA = e4.f8925a.a();
                    } else {
                        s2VarA = s2Var2;
                    }
                    if (i13 != 0) {
                        mVar4 = null;
                    } else {
                        mVar4 = mVar;
                    }
                    if (w.P()) {
                        w.Y(-674391690, i8, -1, "androidx.compose.material.DropdownMenuItemContent (Menu.kt:228)");
                    }
                    e eVarL11 = p2.l(i3.v(i3.h(z.f(eVar4, mVar4, g6.h(true, 0.0f, 0L, 6, null), z8, null, null, function1, 24, null), 0.0f, 1, null), f9147e, f9149g, f9148f, 0.0f, 8, null), s2VarA);
                    d0 d0VarB11 = c3.b(j.f3637a.j(), b2.e.INSTANCE.i(), mVarA2, 48);
                    iA = p008n1.h.a(mVarA2, 0);
                    i0 i0VarF11 = mVarA2.f();
                    e eVarE11 = androidx.compose.ui.c.e(mVarA2, eVarL11);
                    g.Companion companion11 = g.INSTANCE;
                    function0A = companion11.a();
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
                    z4.b(mVarA, d0VarB11, companion11.e());
                    z4.b(mVarA, i0VarF11, companion11.g());
                    function2B = companion11.b();
                    if (mVarA.getInserting()) {
                        mVarA.G(Integer.valueOf(iA));
                        mVarA.c(Integer.valueOf(iA), function2B);
                    } else {
                        mVarA.G(Integer.valueOf(iA));
                        mVarA.c(Integer.valueOf(iA), function2B);
                    }
                    z4.b(mVarA, eVarE11, companion11.f());
                    oa.j(z3.f10204a.c(mVarA2, 6).getSubtitle1(), v.e(-77738101, true, new d(z8, function3, g3.f3574a), mVarA2, 54), mVarA2, 48);
                    mVarA2.i();
                    if (w.P()) {
                        w.X();
                    }
                    eVar3 = eVar4;
                    mVar3 = mVar4;
                    z7 = z8;
                } else {
                    mVarA2.n();
                    z7 = z5;
                    mVar3 = mVar;
                    eVar3 = eVar2;
                    s2VarA = s2Var2;
                }
                w3VarC = mVarA2.C();
                if (w3VarC != null) {
                    w3VarC.a(new Function2() { // from class: c1.f4
                        public final Object invoke(Object obj, Object obj2) {
                            return i4.j(function0, eVar3, z7, s2VarA, mVar3, function3, i6, i7, (m) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i8 |= 24576;
            if ((i7 & 32) != 0) {
                i8 |= 196608;
            } else if ((i6 & 196608) == 0) {
                if (mVarA2.P(function3)) {
                    i15 = 131072;
                } else {
                    i15 = 65536;
                }
                i8 |= i15;
            }
            if ((74899 & i8) != 74898) {
                z6 = true;
            } else {
                z6 = false;
            }
            if (mVarA2.e(z6, i8 & 1)) {
                if (i16 != 0) {
                    eVar4 = e.INSTANCE;
                } else {
                    eVar4 = eVar2;
                }
                if (i9 != 0) {
                    z8 = true;
                } else {
                    z8 = z5;
                }
                if (i11 != 0) {
                    s2VarA = e4.f8925a.a();
                } else {
                    s2VarA = s2Var2;
                }
                if (i13 != 0) {
                    mVar4 = null;
                } else {
                    mVar4 = mVar;
                }
                if (w.P()) {
                    w.Y(-674391690, i8, -1, "androidx.compose.material.DropdownMenuItemContent (Menu.kt:228)");
                }
                e eVarL12 = p2.l(i3.v(i3.h(z.f(eVar4, mVar4, g6.h(true, 0.0f, 0L, 6, null), z8, null, null, function1, 24, null), 0.0f, 1, null), f9147e, f9149g, f9148f, 0.0f, 8, null), s2VarA);
                d0 d0VarB12 = c3.b(j.f3637a.j(), b2.e.INSTANCE.i(), mVarA2, 48);
                iA = p008n1.h.a(mVarA2, 0);
                i0 i0VarF12 = mVarA2.f();
                e eVarE12 = androidx.compose.ui.c.e(mVarA2, eVarL12);
                g.Companion companion12 = g.INSTANCE;
                function0A = companion12.a();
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
                z4.b(mVarA, d0VarB12, companion12.e());
                z4.b(mVarA, i0VarF12, companion12.g());
                function2B = companion12.b();
                if (mVarA.getInserting()) {
                    mVarA.G(Integer.valueOf(iA));
                    mVarA.c(Integer.valueOf(iA), function2B);
                } else {
                    mVarA.G(Integer.valueOf(iA));
                    mVarA.c(Integer.valueOf(iA), function2B);
                }
                z4.b(mVarA, eVarE12, companion12.f());
                oa.j(z3.f10204a.c(mVarA2, 6).getSubtitle1(), v.e(-77738101, true, new d(z8, function3, g3.f3574a), mVarA2, 54), mVarA2, 48);
                mVarA2.i();
                if (w.P()) {
                    w.X();
                }
                eVar3 = eVar4;
                mVar3 = mVar4;
                z7 = z8;
            } else {
                mVarA2.n();
                z7 = z5;
                mVar3 = mVar;
                eVar3 = eVar2;
                s2VarA = s2Var2;
            }
            w3VarC = mVarA2.C();
            if (w3VarC != null) {
                w3VarC.a(new Function2() { // from class: c1.f4
                    public final Object invoke(Object obj, Object obj2) {
                        return i4.j(function0, eVar3, z7, s2VarA, mVar3, function3, i6, i7, (m) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i8 |= 384;
        i11 = i7 & 8;
        if (i11 != 0) {
            if ((i6 & 3072) == 0) {
                s2Var2 = s2Var;
                if (mVarA2.changed(s2Var2)) {
                    i12 = 2048;
                } else {
                    i12 = 1024;
                }
                i8 |= i12;
            }
            i13 = i7 & 16;
            if (i13 != 0) {
                if ((i6 & 24576) == 0) {
                    if (mVarA2.changed(mVar)) {
                        i14 = 16384;
                    } else {
                        i14 = 8192;
                    }
                    i8 |= i14;
                }
                if ((i7 & 32) != 0) {
                    i8 |= 196608;
                } else if ((i6 & 196608) == 0) {
                    if (mVarA2.P(function3)) {
                        i15 = 131072;
                    } else {
                        i15 = 65536;
                    }
                    i8 |= i15;
                }
                if ((74899 & i8) != 74898) {
                    z6 = true;
                } else {
                    z6 = false;
                }
                if (mVarA2.e(z6, i8 & 1)) {
                    if (i16 != 0) {
                        eVar4 = e.INSTANCE;
                    } else {
                        eVar4 = eVar2;
                    }
                    if (i9 != 0) {
                        z8 = true;
                    } else {
                        z8 = z5;
                    }
                    if (i11 != 0) {
                        s2VarA = e4.f8925a.a();
                    } else {
                        s2VarA = s2Var2;
                    }
                    if (i13 != 0) {
                        mVar4 = null;
                    } else {
                        mVar4 = mVar;
                    }
                    if (w.P()) {
                        w.Y(-674391690, i8, -1, "androidx.compose.material.DropdownMenuItemContent (Menu.kt:228)");
                    }
                    e eVarL13 = p2.l(i3.v(i3.h(z.f(eVar4, mVar4, g6.h(true, 0.0f, 0L, 6, null), z8, null, null, function1, 24, null), 0.0f, 1, null), f9147e, f9149g, f9148f, 0.0f, 8, null), s2VarA);
                    d0 d0VarB13 = c3.b(j.f3637a.j(), b2.e.INSTANCE.i(), mVarA2, 48);
                    iA = p008n1.h.a(mVarA2, 0);
                    i0 i0VarF13 = mVarA2.f();
                    e eVarE13 = androidx.compose.ui.c.e(mVarA2, eVarL13);
                    g.Companion companion13 = g.INSTANCE;
                    function0A = companion13.a();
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
                    z4.b(mVarA, d0VarB13, companion13.e());
                    z4.b(mVarA, i0VarF13, companion13.g());
                    function2B = companion13.b();
                    if (mVarA.getInserting()) {
                        mVarA.G(Integer.valueOf(iA));
                        mVarA.c(Integer.valueOf(iA), function2B);
                    } else {
                        mVarA.G(Integer.valueOf(iA));
                        mVarA.c(Integer.valueOf(iA), function2B);
                    }
                    z4.b(mVarA, eVarE13, companion13.f());
                    oa.j(z3.f10204a.c(mVarA2, 6).getSubtitle1(), v.e(-77738101, true, new d(z8, function3, g3.f3574a), mVarA2, 54), mVarA2, 48);
                    mVarA2.i();
                    if (w.P()) {
                        w.X();
                    }
                    eVar3 = eVar4;
                    mVar3 = mVar4;
                    z7 = z8;
                } else {
                    mVarA2.n();
                    z7 = z5;
                    mVar3 = mVar;
                    eVar3 = eVar2;
                    s2VarA = s2Var2;
                }
                w3VarC = mVarA2.C();
                if (w3VarC != null) {
                    w3VarC.a(new Function2() { // from class: c1.f4
                        public final Object invoke(Object obj, Object obj2) {
                            return i4.j(function0, eVar3, z7, s2VarA, mVar3, function3, i6, i7, (m) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i8 |= 24576;
            if ((i7 & 32) != 0) {
                i8 |= 196608;
            } else if ((i6 & 196608) == 0) {
                if (mVarA2.P(function3)) {
                    i15 = 131072;
                } else {
                    i15 = 65536;
                }
                i8 |= i15;
            }
            if ((74899 & i8) != 74898) {
                z6 = true;
            } else {
                z6 = false;
            }
            if (mVarA2.e(z6, i8 & 1)) {
                if (i16 != 0) {
                    eVar4 = e.INSTANCE;
                } else {
                    eVar4 = eVar2;
                }
                if (i9 != 0) {
                    z8 = true;
                } else {
                    z8 = z5;
                }
                if (i11 != 0) {
                    s2VarA = e4.f8925a.a();
                } else {
                    s2VarA = s2Var2;
                }
                if (i13 != 0) {
                    mVar4 = null;
                } else {
                    mVar4 = mVar;
                }
                if (w.P()) {
                    w.Y(-674391690, i8, -1, "androidx.compose.material.DropdownMenuItemContent (Menu.kt:228)");
                }
                e eVarL14 = p2.l(i3.v(i3.h(z.f(eVar4, mVar4, g6.h(true, 0.0f, 0L, 6, null), z8, null, null, function1, 24, null), 0.0f, 1, null), f9147e, f9149g, f9148f, 0.0f, 8, null), s2VarA);
                d0 d0VarB14 = c3.b(j.f3637a.j(), b2.e.INSTANCE.i(), mVarA2, 48);
                iA = p008n1.h.a(mVarA2, 0);
                i0 i0VarF14 = mVarA2.f();
                e eVarE14 = androidx.compose.ui.c.e(mVarA2, eVarL14);
                g.Companion companion14 = g.INSTANCE;
                function0A = companion14.a();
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
                z4.b(mVarA, d0VarB14, companion14.e());
                z4.b(mVarA, i0VarF14, companion14.g());
                function2B = companion14.b();
                if (mVarA.getInserting()) {
                    mVarA.G(Integer.valueOf(iA));
                    mVarA.c(Integer.valueOf(iA), function2B);
                } else {
                    mVarA.G(Integer.valueOf(iA));
                    mVarA.c(Integer.valueOf(iA), function2B);
                }
                z4.b(mVarA, eVarE14, companion14.f());
                oa.j(z3.f10204a.c(mVarA2, 6).getSubtitle1(), v.e(-77738101, true, new d(z8, function3, g3.f3574a), mVarA2, 54), mVarA2, 48);
                mVarA2.i();
                if (w.P()) {
                    w.X();
                }
                eVar3 = eVar4;
                mVar3 = mVar4;
                z7 = z8;
            } else {
                mVarA2.n();
                z7 = z5;
                mVar3 = mVar;
                eVar3 = eVar2;
                s2VarA = s2Var2;
            }
            w3VarC = mVarA2.C();
            if (w3VarC != null) {
                w3VarC.a(new Function2() { // from class: c1.f4
                    public final Object invoke(Object obj, Object obj2) {
                        return i4.j(function0, eVar3, z7, s2VarA, mVar3, function3, i6, i7, (m) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i8 |= 3072;
        s2Var2 = s2Var;
        i13 = i7 & 16;
        if (i13 != 0) {
            if ((i6 & 24576) == 0) {
                if (mVarA2.changed(mVar)) {
                    i14 = 16384;
                } else {
                    i14 = 8192;
                }
                i8 |= i14;
            }
            if ((i7 & 32) != 0) {
                i8 |= 196608;
            } else if ((i6 & 196608) == 0) {
                if (mVarA2.P(function3)) {
                    i15 = 131072;
                } else {
                    i15 = 65536;
                }
                i8 |= i15;
            }
            if ((74899 & i8) != 74898) {
                z6 = true;
            } else {
                z6 = false;
            }
            if (mVarA2.e(z6, i8 & 1)) {
                if (i16 != 0) {
                    eVar4 = e.INSTANCE;
                } else {
                    eVar4 = eVar2;
                }
                if (i9 != 0) {
                    z8 = true;
                } else {
                    z8 = z5;
                }
                if (i11 != 0) {
                    s2VarA = e4.f8925a.a();
                } else {
                    s2VarA = s2Var2;
                }
                if (i13 != 0) {
                    mVar4 = null;
                } else {
                    mVar4 = mVar;
                }
                if (w.P()) {
                    w.Y(-674391690, i8, -1, "androidx.compose.material.DropdownMenuItemContent (Menu.kt:228)");
                }
                e eVarL15 = p2.l(i3.v(i3.h(z.f(eVar4, mVar4, g6.h(true, 0.0f, 0L, 6, null), z8, null, null, function1, 24, null), 0.0f, 1, null), f9147e, f9149g, f9148f, 0.0f, 8, null), s2VarA);
                d0 d0VarB15 = c3.b(j.f3637a.j(), b2.e.INSTANCE.i(), mVarA2, 48);
                iA = p008n1.h.a(mVarA2, 0);
                i0 i0VarF15 = mVarA2.f();
                e eVarE15 = androidx.compose.ui.c.e(mVarA2, eVarL15);
                g.Companion companion15 = g.INSTANCE;
                function0A = companion15.a();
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
                z4.b(mVarA, d0VarB15, companion15.e());
                z4.b(mVarA, i0VarF15, companion15.g());
                function2B = companion15.b();
                if (mVarA.getInserting()) {
                    mVarA.G(Integer.valueOf(iA));
                    mVarA.c(Integer.valueOf(iA), function2B);
                } else {
                    mVarA.G(Integer.valueOf(iA));
                    mVarA.c(Integer.valueOf(iA), function2B);
                }
                z4.b(mVarA, eVarE15, companion15.f());
                oa.j(z3.f10204a.c(mVarA2, 6).getSubtitle1(), v.e(-77738101, true, new d(z8, function3, g3.f3574a), mVarA2, 54), mVarA2, 48);
                mVarA2.i();
                if (w.P()) {
                    w.X();
                }
                eVar3 = eVar4;
                mVar3 = mVar4;
                z7 = z8;
            } else {
                mVarA2.n();
                z7 = z5;
                mVar3 = mVar;
                eVar3 = eVar2;
                s2VarA = s2Var2;
            }
            w3VarC = mVarA2.C();
            if (w3VarC != null) {
                w3VarC.a(new Function2() { // from class: c1.f4
                    public final Object invoke(Object obj, Object obj2) {
                        return i4.j(function0, eVar3, z7, s2VarA, mVar3, function3, i6, i7, (m) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i8 |= 24576;
        if ((i7 & 32) != 0) {
            i8 |= 196608;
        } else if ((i6 & 196608) == 0) {
            if (mVarA2.P(function3)) {
                i15 = 131072;
            } else {
                i15 = 65536;
            }
            i8 |= i15;
        }
        if ((74899 & i8) != 74898) {
            z6 = true;
        } else {
            z6 = false;
        }
        if (mVarA2.e(z6, i8 & 1)) {
            if (i16 != 0) {
                eVar4 = e.INSTANCE;
            } else {
                eVar4 = eVar2;
            }
            if (i9 != 0) {
                z8 = true;
            } else {
                z8 = z5;
            }
            if (i11 != 0) {
                s2VarA = e4.f8925a.a();
            } else {
                s2VarA = s2Var2;
            }
            if (i13 != 0) {
                mVar4 = null;
            } else {
                mVar4 = mVar;
            }
            if (w.P()) {
                w.Y(-674391690, i8, -1, "androidx.compose.material.DropdownMenuItemContent (Menu.kt:228)");
            }
            e eVarL16 = p2.l(i3.v(i3.h(z.f(eVar4, mVar4, g6.h(true, 0.0f, 0L, 6, null), z8, null, null, function1, 24, null), 0.0f, 1, null), f9147e, f9149g, f9148f, 0.0f, 8, null), s2VarA);
            d0 d0VarB16 = c3.b(j.f3637a.j(), b2.e.INSTANCE.i(), mVarA2, 48);
            iA = p008n1.h.a(mVarA2, 0);
            i0 i0VarF16 = mVarA2.f();
            e eVarE16 = androidx.compose.ui.c.e(mVarA2, eVarL16);
            g.Companion companion16 = g.INSTANCE;
            function0A = companion16.a();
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
            z4.b(mVarA, d0VarB16, companion16.e());
            z4.b(mVarA, i0VarF16, companion16.g());
            function2B = companion16.b();
            if (mVarA.getInserting()) {
                mVarA.G(Integer.valueOf(iA));
                mVarA.c(Integer.valueOf(iA), function2B);
            } else {
                mVarA.G(Integer.valueOf(iA));
                mVarA.c(Integer.valueOf(iA), function2B);
            }
            z4.b(mVarA, eVarE16, companion16.f());
            oa.j(z3.f10204a.c(mVarA2, 6).getSubtitle1(), v.e(-77738101, true, new d(z8, function3, g3.f3574a), mVarA2, 54), mVarA2, 48);
            mVarA2.i();
            if (w.P()) {
                w.X();
            }
            eVar3 = eVar4;
            mVar3 = mVar4;
            z7 = z8;
        } else {
            mVarA2.n();
            z7 = z5;
            mVar3 = mVar;
            eVar3 = eVar2;
            s2VarA = s2Var2;
        }
        w3VarC = mVarA2.C();
        if (w3VarC != null) {
            w3VarC.a(new Function2() { // from class: c1.f4
                public final Object invoke(Object obj, Object obj2) {
                    return i4.j(function0, eVar3, z7, s2VarA, mVar3, function3, i6, i7, (m) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit j(Function0 function0, e eVar, boolean z5, s2 s2Var, f0.m mVar, Function3 function3, int i6, int i7, m mVar2, int i8) {
        i(function0, eVar, z5, s2Var, mVar, function3, mVar2, b3.a(i6 | 1), i7);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Code duplicated, block: B:14:0x0053  */
    /* JADX WARN: Code duplicated, block: B:4:0x000d  */
    public static final long l(@NotNull p pVar, @NotNull p pVar2) {
        float fMax;
        float fMax2 = 1.0f;
        if (pVar2.getLeft() >= pVar.getRight()) {
            fMax = 0.0f;
        } else if (pVar2.getRight() <= pVar.getLeft()) {
            fMax = 1.0f;
        } else if (pVar2.k() == 0) {
            fMax = 0.0f;
        } else {
            fMax = (((Math.max(pVar.getLeft(), pVar2.getLeft()) + Math.min(pVar.getRight(), pVar2.getRight())) / 2) - pVar2.getLeft()) / pVar2.k();
        }
        if (pVar2.getTop() >= pVar.getBottom()) {
            fMax2 = 0.0f;
        } else if (pVar2.getBottom() > pVar.getTop()) {
            if (pVar2.f() == 0) {
                fMax2 = 0.0f;
            } else {
                fMax2 = (((Math.max(pVar.getTop(), pVar2.getTop()) + Math.min(pVar.getBottom(), pVar2.getBottom())) / 2) - pVar2.getTop()) / pVar2.f();
            }
        }
        return g2.a(fMax, fMax2);
    }

    public static final float m() {
        return f9146d;
    }

    public static final float n() {
        return f9144b;
    }
}
