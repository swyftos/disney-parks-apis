package kotlin;

import androidx.compose.foundation.BorderStroke;
import androidx.compose.foundation.layout.p;
import androidx.compose.foundation.layout.v;
import androidx.compose.foundation.z;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.d;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.c;
import androidx.compose.ui.graphics.i0;
import androidx.compose.ui.graphics.q1;
import androidx.compose.ui.graphics.x1;
import androidx.compose.ui.input.pointer.PointerInputEventHandler;
import c2.l;
import com.baidu.location.LocationConst;
import e0.m;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import p004d3.d0;
import p004d3.f0;
import p004d3.u;
import p008k1.b0;
import p008k1.c0;
import p008k1.d3;
import p008k1.g;
import p008k1.h2;
import p008k1.k2;
import p008k1.q3;
import q2.j0;
import q2.t0;
import u3.h;
import y1.e;

/* JADX INFO: loaded from: hkdl-dex\classes.dex */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\u001a[\u0010\u000e\u001a\u00020\f2\b\b\u0002\u0010\u0001\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0006\u001a\u00020\u00042\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00072\b\b\u0002\u0010\n\u001a\u00020\t2\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\f0\u000bH\u0007¢\u0006\u0004\b\u000e\u0010\u000f\u001a\u007f\u0010\u0015\u001a\u00020\f2\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\f0\u000b2\b\b\u0002\u0010\u0001\u001a\u00020\u00002\b\b\u0002\u0010\u0012\u001a\u00020\u00112\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0006\u001a\u00020\u00042\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00072\b\b\u0002\u0010\n\u001a\u00020\t2\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u00132\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\f0\u000bH\u0007¢\u0006\u0004\b\u0015\u0010\u0016\u001a5\u0010\u0018\u001a\u00020\u0000*\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0017\u001a\u00020\u00042\b\u0010\b\u001a\u0004\u0018\u00010\u00072\u0006\u0010\n\u001a\u00020\tH\u0002¢\u0006\u0004\b\u0018\u0010\u0019\u001a)\u0010\u001d\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u001b\u001a\u0004\u0018\u00010\u001a2\u0006\u0010\u001c\u001a\u00020\tH\u0003¢\u0006\u0004\b\u001d\u0010\u001e¨\u0006\u001f"}, d2 = {"Landroidx/compose/ui/Modifier;", "modifier", "Landroidx/compose/ui/graphics/x1;", "shape", "Landroidx/compose/ui/graphics/i0;", "color", "contentColor", "Landroidx/compose/foundation/t;", "border", "Lu3/h;", "elevation", "Lkotlin/Function0;", "", "content", "c", "(Landroidx/compose/ui/Modifier;Landroidx/compose/ui/graphics/x1;JJLandroidx/compose/foundation/t;FLkotlin/jvm/functions/Function2;Landroidx/compose/runtime/Composer;II)V", "onClick", "", "enabled", "Le0/m;", "interactionSource", "d", "(Lkotlin/jvm/functions/Function0;Landroidx/compose/ui/Modifier;ZLandroidx/compose/ui/graphics/x1;JJLandroidx/compose/foundation/t;FLe0/m;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/Composer;II)V", "backgroundColor", "i", "(Landroidx/compose/ui/Modifier;Landroidx/compose/ui/graphics/x1;JLandroidx/compose/foundation/t;F)Landroidx/compose/ui/Modifier;", "Lb1/y1;", "elevationOverlay", "absoluteElevation", "j", "(JLb1/y1;FLandroidx/compose/runtime/Composer;I)J", "material"}, k = 2, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nSurface.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Surface.kt\nandroidx/compose/material/SurfaceKt\n+ 2 Dp.kt\nandroidx/compose/ui/unit/DpKt\n+ 3 CompositionLocal.kt\nandroidx/compose/runtime/CompositionLocal\n+ 4 Dp.kt\nandroidx/compose/ui/unit/Dp\n*L\n1#1,487:1\n113#2:488\n113#2:491\n113#2:494\n113#2:497\n75#3:489\n75#3:492\n75#3:495\n75#3:498\n49#4:490\n49#4:493\n49#4:496\n49#4:499\n*S KotlinDebug\n*F\n+ 1 Surface.kt\nandroidx/compose/material/SurfaceKt\n*L\n100#1:488\n205#1:491\n315#1:494\n426#1:497\n103#1:489\n209#1:492\n319#1:495\n430#1:498\n103#1:490\n209#1:493\n319#1:496\n430#1:499\n*E\n"})
public final class z4 {

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nSurface.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Surface.kt\nandroidx/compose/material/SurfaceKt$Surface$1\n+ 2 CompositionLocal.kt\nandroidx/compose/runtime/CompositionLocal\n+ 3 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 4 Box.kt\nandroidx/compose/foundation/layout/BoxKt\n+ 5 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 6 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 7 Composer.kt\nandroidx/compose/runtime/Updater\n*L\n1#1,487:1\n75#2:488\n1282#3,6:489\n1282#3,6:495\n70#4:501\n67#4,9:502\n77#4:541\n79#5,6:511\n86#5,3:526\n89#5,2:535\n93#5:540\n347#6,9:517\n356#6,3:537\n4206#7,6:529\n*S KotlinDebug\n*F\n+ 1 Surface.kt\nandroidx/compose/material/SurfaceKt$Surface$1\n*L\n116#1:488\n122#1:489,6\n126#1:495,6\n108#1:501\n108#1:502,9\n108#1:541\n108#1:511,6\n108#1:526,3\n108#1:535,2\n108#1:540\n108#1:517,9\n108#1:537,3\n108#1:529,6\n*E\n"})
    static final class a implements Function2<Composer, Integer, Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Modifier f9889a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ x1 f9890b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ long f9891c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ float f9892d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ BorderStroke f9893e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final /* synthetic */ float f9894f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        final /* synthetic */ Function2<Composer, Integer, Unit> f9895g;

        /* JADX INFO: renamed from: b1.z4$a$a, reason: collision with other inner class name */
        @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
        static final class C0140a implements PointerInputEventHandler {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public static final C0140a f9896a = new C0140a();

            C0140a() {
            }

            @Override // androidx.compose.ui.input.pointer.PointerInputEventHandler
            public final Object invoke(j0 j0Var, Continuation<? super Unit> continuation) {
                return Unit.INSTANCE;
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        a(Modifier modifier, x1 x1Var, long j6, float f6, BorderStroke borderStroke, float f7, Function2<? super Composer, ? super Integer, Unit> function2) {
            this.f9889a = modifier;
            this.f9890b = x1Var;
            this.f9891c = j6;
            this.f9892d = f6;
            this.f9893e = borderStroke;
            this.f9894f = f7;
            this.f9895g = function2;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit c(f0 f0Var) {
            d0.b0(f0Var, true);
            return Unit.INSTANCE;
        }

        public final void b(Composer composer, int i6) {
            if (!composer.g((i6 & 3) != 2, i6 & 1)) {
                composer.r();
                return;
            }
            if (d.P()) {
                d.Y(-2004281689, i6, -1, "androidx.compose.material.Surface.<anonymous> (Surface.kt:107)");
            }
            Modifier modifierI = z4.i(this.f9889a, this.f9890b, z4.j(this.f9891c, (y1) composer.p(b2.h()), this.f9892d, composer, 0), this.f9893e, this.f9894f);
            Object objO = composer.O();
            Composer.Companion companion = Composer.INSTANCE;
            if (objO == companion.a()) {
                objO = new Function1() { // from class: b1.y4
                    public final Object invoke(Object obj) {
                        return z4.a.c((f0) obj);
                    }
                };
                composer.I(objO);
            }
            Modifier modifierE = u.e(modifierI, false, (Function1) objO);
            Unit unit = Unit.INSTANCE;
            Object objO2 = composer.O();
            if (objO2 == companion.a()) {
                objO2 = C0140a.f9896a;
                composer.I(objO2);
            }
            Modifier modifierC = t0.c(modifierE, unit, (PointerInputEventHandler) objO2);
            Function2<Composer, Integer, Unit> function2 = this.f9895g;
            u2.d0 d0VarI = p.i(e.INSTANCE.o(), true);
            int iA = g.a(composer, 0);
            c0 c0VarI = composer.i();
            Modifier modifierE2 = c.e(composer, modifierC);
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
            q3.b(composerA, d0VarI, companion2.e());
            q3.b(composerA, c0VarI, companion2.g());
            Function2<w2.g, Integer, Unit> function2B = companion2.b();
            if (composerA.getInserting() || !Intrinsics.areEqual(composerA.O(), Integer.valueOf(iA))) {
                composerA.I(Integer.valueOf(iA));
                composerA.e(Integer.valueOf(iA), function2B);
            }
            q3.b(composerA, modifierE2, companion2.f());
            v vVar = v.f3649a;
            function2.invoke(composer, 0);
            composer.l();
            if (d.P()) {
                d.X();
            }
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            b((Composer) obj, ((Number) obj2).intValue());
            return Unit.INSTANCE;
        }
    }

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nSurface.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Surface.kt\nandroidx/compose/material/SurfaceKt$Surface$3\n+ 2 CompositionLocal.kt\nandroidx/compose/runtime/CompositionLocal\n+ 3 Box.kt\nandroidx/compose/foundation/layout/BoxKt\n+ 4 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 5 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 6 Composer.kt\nandroidx/compose/runtime/Updater\n*L\n1#1,487:1\n75#2:488\n70#3:489\n67#3,9:490\n77#3:529\n79#4,6:499\n86#4,3:514\n89#4,2:523\n93#4:528\n347#5,9:505\n356#5,3:525\n4206#6,6:517\n*S KotlinDebug\n*F\n+ 1 Surface.kt\nandroidx/compose/material/SurfaceKt$Surface$3\n*L\n223#1:488\n214#1:489\n214#1:490,9\n214#1:529\n214#1:499,6\n214#1:514,3\n214#1:523,2\n214#1:528\n214#1:505,9\n214#1:525,3\n214#1:517,6\n*E\n"})
    static final class b implements Function2<Composer, Integer, Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Modifier f9897a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ x1 f9898b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ long f9899c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ float f9900d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ BorderStroke f9901e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final /* synthetic */ float f9902f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        final /* synthetic */ m f9903g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        final /* synthetic */ boolean f9904h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        final /* synthetic */ Function0<Unit> f9905i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        final /* synthetic */ Function2<Composer, Integer, Unit> f9906j;

        /* JADX WARN: Multi-variable type inference failed */
        b(Modifier modifier, x1 x1Var, long j6, float f6, BorderStroke borderStroke, float f7, m mVar, boolean z6, Function0<Unit> function0, Function2<? super Composer, ? super Integer, Unit> function2) {
            this.f9897a = modifier;
            this.f9898b = x1Var;
            this.f9899c = j6;
            this.f9900d = f6;
            this.f9901e = borderStroke;
            this.f9902f = f7;
            this.f9903g = mVar;
            this.f9904h = z6;
            this.f9905i = function0;
            this.f9906j = function2;
        }

        public final void a(Composer composer, int i6) {
            if (!composer.g((i6 & 3) != 2, i6 & 1)) {
                composer.r();
                return;
            }
            if (d.P()) {
                d.Y(-1766606150, i6, -1, "androidx.compose.material.Surface.<anonymous> (Surface.kt:213)");
            }
            Modifier modifierF = z.f(z4.i(o2.e(this.f9897a), this.f9898b, z4.j(this.f9899c, (y1) composer.p(b2.h()), this.f9900d, composer, 0), this.f9901e, this.f9902f), this.f9903g, k3.h(false, 0.0f, 0L, 7, null), this.f9904h, null, null, this.f9905i, 24, null);
            Function2<Composer, Integer, Unit> function2 = this.f9906j;
            u2.d0 d0VarI = p.i(e.INSTANCE.o(), true);
            int iA = g.a(composer, 0);
            c0 c0VarI = composer.i();
            Modifier modifierE = c.e(composer, modifierF);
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

    /* JADX WARN: Code duplicated, block: B:100:0x0116  */
    /* JADX WARN: Code duplicated, block: B:103:0x011f  */
    /* JADX WARN: Code duplicated, block: B:106:0x0130  */
    /* JADX WARN: Code duplicated, block: B:108:0x013d  */
    /* JADX WARN: Code duplicated, block: B:110:0x0141  */
    /* JADX WARN: Code duplicated, block: B:111:0x0152  */
    /* JADX WARN: Code duplicated, block: B:114:0x015e  */
    /* JADX WARN: Code duplicated, block: B:117:0x01b6  */
    /* JADX WARN: Code duplicated, block: B:120:0x01c3  */
    /* JADX WARN: Code duplicated, block: B:123:0x01d3  */
    /* JADX WARN: Code duplicated, block: B:125:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:26:0x0048  */
    /* JADX WARN: Code duplicated, block: B:28:0x004c  */
    /* JADX WARN: Code duplicated, block: B:30:0x0054  */
    /* JADX WARN: Code duplicated, block: B:31:0x0057  */
    /* JADX WARN: Code duplicated, block: B:34:0x005d  */
    /* JADX WARN: Code duplicated, block: B:37:0x0063  */
    /* JADX WARN: Code duplicated, block: B:42:0x0072  */
    /* JADX WARN: Code duplicated, block: B:44:0x0076  */
    /* JADX WARN: Code duplicated, block: B:47:0x007c  */
    /* JADX WARN: Code duplicated, block: B:49:0x0081  */
    /* JADX WARN: Code duplicated, block: B:51:0x0085  */
    /* JADX WARN: Code duplicated, block: B:53:0x008d  */
    /* JADX WARN: Code duplicated, block: B:54:0x0090  */
    /* JADX WARN: Code duplicated, block: B:58:0x0099  */
    /* JADX WARN: Code duplicated, block: B:60:0x009d  */
    /* JADX WARN: Code duplicated, block: B:62:0x00a0  */
    /* JADX WARN: Code duplicated, block: B:64:0x00a8  */
    /* JADX WARN: Code duplicated, block: B:65:0x00ab  */
    /* JADX WARN: Code duplicated, block: B:69:0x00b5  */
    /* JADX WARN: Code duplicated, block: B:70:0x00ba  */
    /* JADX WARN: Code duplicated, block: B:72:0x00c0  */
    /* JADX WARN: Code duplicated, block: B:74:0x00c6  */
    /* JADX WARN: Code duplicated, block: B:75:0x00c9  */
    /* JADX WARN: Code duplicated, block: B:79:0x00da  */
    /* JADX WARN: Code duplicated, block: B:80:0x00dc  */
    /* JADX WARN: Code duplicated, block: B:83:0x00e5  */
    /* JADX WARN: Code duplicated, block: B:85:0x00ec  */
    /* JADX WARN: Code duplicated, block: B:96:0x010d A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:97:0x010f  */
    /* JADX WARN: Code duplicated, block: B:98:0x0112  */
    public static final void c(Modifier modifier, x1 x1Var, long j6, long j7, BorderStroke borderStroke, float f6, final Function2<? super Composer, ? super Integer, Unit> function2, Composer composer, final int i6, final int i7) {
        int i8;
        x1 x1VarA;
        long jN;
        long jD;
        int i9;
        BorderStroke borderStroke2;
        int i10;
        int i11;
        float f7;
        int i12;
        int i13;
        boolean z6;
        Modifier modifier2;
        final x1 x1Var2;
        final long j8;
        final BorderStroke borderStroke3;
        final float f8;
        final long j9;
        d3 d3VarF;
        Modifier modifier3;
        float fH;
        x1 x1Var3;
        long j10;
        BorderStroke borderStroke4;
        int i14;
        Composer composerD = composer.D(174096871);
        int i15 = i7 & 1;
        if (i15 != 0) {
            i8 = i6 | 6;
        } else if ((i6 & 6) == 0) {
            i8 = (composerD.changed(modifier) ? 4 : 2) | i6;
        } else {
            i8 = i6;
        }
        int i16 = i7 & 2;
        if (i16 == 0) {
            if ((i6 & 48) == 0) {
                x1VarA = x1Var;
                i8 |= composerD.changed(x1VarA) ? 32 : 16;
            }
            if ((i6 & 384) == 0) {
                if ((i7 & 4) == 0) {
                    jN = j6;
                    int i17 = composerD.A(jN) ? 256 : 128;
                    i8 |= i17;
                } else {
                    jN = j6;
                }
                i8 |= i17;
            } else {
                jN = j6;
            }
            if ((i6 & 3072) == 0) {
                jD = j7;
                if ((i7 & 8) == 0 || !composerD.A(jD)) {
                    i14 = 1024;
                } else {
                    i14 = 2048;
                }
                i8 |= i14;
            } else {
                jD = j7;
            }
            i9 = i7 & 16;
            if (i9 != 0) {
                if ((i6 & 24576) == 0) {
                    borderStroke2 = borderStroke;
                    if (composerD.changed(borderStroke2)) {
                        i10 = 16384;
                    } else {
                        i10 = 8192;
                    }
                    i8 |= i10;
                }
                i11 = i7 & 32;
                if (i11 != 0) {
                    if ((196608 & i6) == 0) {
                        f7 = f6;
                        if (composerD.x(f7)) {
                            i12 = 131072;
                        } else {
                            i12 = 65536;
                        }
                        i8 |= i12;
                    }
                    if ((i7 & 64) != 0) {
                        i8 |= 1572864;
                    } else if ((i6 & 1572864) == 0) {
                        if (composerD.R(function2)) {
                            i13 = 1048576;
                        } else {
                            i13 = 524288;
                        }
                        i8 |= i13;
                    }
                    if ((i8 & 599187) != 599186) {
                        z6 = true;
                    } else {
                        z6 = false;
                    }
                    if (composerD.g(z6, i8 & 1)) {
                        composerD.S();
                        if ((i6 & 1) != 0 || composerD.s()) {
                            if (i15 != 0) {
                                modifier3 = Modifier.INSTANCE;
                            } else {
                                modifier3 = modifier;
                            }
                            if (i16 != 0) {
                                x1VarA = q1.a();
                            }
                            if ((i7 & 4) != 0) {
                                jN = s2.f9692a.a(composerD, 6).n();
                                i8 &= -897;
                            }
                            if ((i7 & 8) != 0) {
                                jD = f0.d(jN, composerD, (i8 >> 6) & 14);
                                i8 &= -7169;
                            }
                            if (i9 != 0) {
                                borderStroke2 = null;
                            }
                            if (i11 != 0) {
                                modifier2 = modifier3;
                                fH = h.h(0);
                                x1Var3 = x1VarA;
                                j10 = jN;
                                borderStroke4 = borderStroke2;
                            } else {
                                modifier2 = modifier3;
                            }
                            composerD.J();
                            if (d.P()) {
                                d.Y(174096871, i8, -1, "androidx.compose.material.Surface (Surface.kt:101)");
                            }
                            float fH2 = h.h(((h) composerD.p(b2.g())).getValue() + fH);
                            b0.d(new h2[]{m0.a().d(i0.l(jD)), b2.g().d(h.e(fH2))}, s1.v.e(-2004281689, true, new a(modifier2, x1Var3, j10, fH2, borderStroke4, fH, function2), composerD, 54), composerD, h2.f19058i | 48);
                            if (d.P()) {
                                d.X();
                            }
                            x1Var2 = x1Var3;
                            j8 = j10;
                            borderStroke3 = borderStroke4;
                            f8 = fH;
                        } else {
                            composerD.r();
                            if ((i7 & 4) != 0) {
                                i8 &= -897;
                            }
                            if ((i7 & 8) != 0) {
                                i8 &= -7169;
                            }
                            modifier2 = modifier;
                        }
                        x1Var3 = x1VarA;
                        j10 = jN;
                        borderStroke4 = borderStroke2;
                        fH = f7;
                        composerD.J();
                        if (d.P()) {
                            d.Y(174096871, i8, -1, "androidx.compose.material.Surface (Surface.kt:101)");
                        }
                        float fH3 = h.h(((h) composerD.p(b2.g())).getValue() + fH);
                        b0.d(new h2[]{m0.a().d(i0.l(jD)), b2.g().d(h.e(fH3))}, s1.v.e(-2004281689, true, new a(modifier2, x1Var3, j10, fH3, borderStroke4, fH, function2), composerD, 54), composerD, h2.f19058i | 48);
                        if (d.P()) {
                            d.X();
                        }
                        x1Var2 = x1Var3;
                        j8 = j10;
                        borderStroke3 = borderStroke4;
                        f8 = fH;
                    } else {
                        composerD.r();
                        modifier2 = modifier;
                        x1Var2 = x1VarA;
                        j8 = jN;
                        borderStroke3 = borderStroke2;
                        f8 = f7;
                    }
                    j9 = jD;
                    d3VarF = composerD.F();
                    if (d3VarF != null) {
                        final Modifier modifier4 = modifier2;
                        d3VarF.a(new Function2() { // from class: b1.w4
                            public final Object invoke(Object obj, Object obj2) {
                                return z4.e(modifier4, x1Var2, j8, j9, borderStroke3, f8, function2, i6, i7, (Composer) obj, ((Integer) obj2).intValue());
                            }
                        });
                    }
                }
                i8 |= 196608;
                f7 = f6;
                if ((i7 & 64) != 0) {
                    i8 |= 1572864;
                } else if ((i6 & 1572864) == 0) {
                    if (composerD.R(function2)) {
                        i13 = 1048576;
                    } else {
                        i13 = 524288;
                    }
                    i8 |= i13;
                }
                if ((i8 & 599187) != 599186) {
                    z6 = true;
                } else {
                    z6 = false;
                }
                if (composerD.g(z6, i8 & 1)) {
                    composerD.S();
                    if ((i6 & 1) != 0) {
                        if (i15 != 0) {
                            modifier3 = Modifier.INSTANCE;
                        } else {
                            modifier3 = modifier;
                        }
                        if (i16 != 0) {
                            x1VarA = q1.a();
                        }
                        if ((i7 & 4) != 0) {
                            jN = s2.f9692a.a(composerD, 6).n();
                            i8 &= -897;
                        }
                        if ((i7 & 8) != 0) {
                            jD = f0.d(jN, composerD, (i8 >> 6) & 14);
                            i8 &= -7169;
                        }
                        if (i9 != 0) {
                            borderStroke2 = null;
                        }
                        if (i11 != 0) {
                            modifier2 = modifier3;
                            fH = h.h(0);
                            x1Var3 = x1VarA;
                            j10 = jN;
                            borderStroke4 = borderStroke2;
                        } else {
                            modifier2 = modifier3;
                            x1Var3 = x1VarA;
                            j10 = jN;
                            borderStroke4 = borderStroke2;
                            fH = f7;
                        }
                    } else {
                        if (i15 != 0) {
                            modifier3 = Modifier.INSTANCE;
                        } else {
                            modifier3 = modifier;
                        }
                        if (i16 != 0) {
                            x1VarA = q1.a();
                        }
                        if ((i7 & 4) != 0) {
                            jN = s2.f9692a.a(composerD, 6).n();
                            i8 &= -897;
                        }
                        if ((i7 & 8) != 0) {
                            jD = f0.d(jN, composerD, (i8 >> 6) & 14);
                            i8 &= -7169;
                        }
                        if (i9 != 0) {
                            borderStroke2 = null;
                        }
                        if (i11 != 0) {
                            modifier2 = modifier3;
                            fH = h.h(0);
                            x1Var3 = x1VarA;
                            j10 = jN;
                            borderStroke4 = borderStroke2;
                        } else {
                            modifier2 = modifier3;
                            x1Var3 = x1VarA;
                            j10 = jN;
                            borderStroke4 = borderStroke2;
                            fH = f7;
                        }
                    }
                    composerD.J();
                    if (d.P()) {
                        d.Y(174096871, i8, -1, "androidx.compose.material.Surface (Surface.kt:101)");
                    }
                    float fH4 = h.h(((h) composerD.p(b2.g())).getValue() + fH);
                    b0.d(new h2[]{m0.a().d(i0.l(jD)), b2.g().d(h.e(fH4))}, s1.v.e(-2004281689, true, new a(modifier2, x1Var3, j10, fH4, borderStroke4, fH, function2), composerD, 54), composerD, h2.f19058i | 48);
                    if (d.P()) {
                        d.X();
                    }
                    x1Var2 = x1Var3;
                    j8 = j10;
                    borderStroke3 = borderStroke4;
                    f8 = fH;
                } else {
                    composerD.r();
                    modifier2 = modifier;
                    x1Var2 = x1VarA;
                    j8 = jN;
                    borderStroke3 = borderStroke2;
                    f8 = f7;
                }
                j9 = jD;
                d3VarF = composerD.F();
                if (d3VarF != null) {
                    final Modifier modifier5 = modifier2;
                    d3VarF.a(new Function2() { // from class: b1.w4
                        public final Object invoke(Object obj, Object obj2) {
                            return z4.e(modifier5, x1Var2, j8, j9, borderStroke3, f8, function2, i6, i7, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i8 |= 24576;
            borderStroke2 = borderStroke;
            i11 = i7 & 32;
            if (i11 != 0) {
                if ((196608 & i6) == 0) {
                    f7 = f6;
                    if (composerD.x(f7)) {
                        i12 = 131072;
                    } else {
                        i12 = 65536;
                    }
                    i8 |= i12;
                }
                if ((i7 & 64) != 0) {
                    i8 |= 1572864;
                } else if ((i6 & 1572864) == 0) {
                    if (composerD.R(function2)) {
                        i13 = 1048576;
                    } else {
                        i13 = 524288;
                    }
                    i8 |= i13;
                }
                if ((i8 & 599187) != 599186) {
                    z6 = true;
                } else {
                    z6 = false;
                }
                if (composerD.g(z6, i8 & 1)) {
                    composerD.S();
                    if ((i6 & 1) != 0) {
                        if (i15 != 0) {
                            modifier3 = Modifier.INSTANCE;
                        } else {
                            modifier3 = modifier;
                        }
                        if (i16 != 0) {
                            x1VarA = q1.a();
                        }
                        if ((i7 & 4) != 0) {
                            jN = s2.f9692a.a(composerD, 6).n();
                            i8 &= -897;
                        }
                        if ((i7 & 8) != 0) {
                            jD = f0.d(jN, composerD, (i8 >> 6) & 14);
                            i8 &= -7169;
                        }
                        if (i9 != 0) {
                            borderStroke2 = null;
                        }
                        if (i11 != 0) {
                            modifier2 = modifier3;
                            fH = h.h(0);
                            x1Var3 = x1VarA;
                            j10 = jN;
                            borderStroke4 = borderStroke2;
                        } else {
                            modifier2 = modifier3;
                            x1Var3 = x1VarA;
                            j10 = jN;
                            borderStroke4 = borderStroke2;
                            fH = f7;
                        }
                    } else {
                        if (i15 != 0) {
                            modifier3 = Modifier.INSTANCE;
                        } else {
                            modifier3 = modifier;
                        }
                        if (i16 != 0) {
                            x1VarA = q1.a();
                        }
                        if ((i7 & 4) != 0) {
                            jN = s2.f9692a.a(composerD, 6).n();
                            i8 &= -897;
                        }
                        if ((i7 & 8) != 0) {
                            jD = f0.d(jN, composerD, (i8 >> 6) & 14);
                            i8 &= -7169;
                        }
                        if (i9 != 0) {
                            borderStroke2 = null;
                        }
                        if (i11 != 0) {
                            modifier2 = modifier3;
                            fH = h.h(0);
                            x1Var3 = x1VarA;
                            j10 = jN;
                            borderStroke4 = borderStroke2;
                        } else {
                            modifier2 = modifier3;
                            x1Var3 = x1VarA;
                            j10 = jN;
                            borderStroke4 = borderStroke2;
                            fH = f7;
                        }
                    }
                    composerD.J();
                    if (d.P()) {
                        d.Y(174096871, i8, -1, "androidx.compose.material.Surface (Surface.kt:101)");
                    }
                    float fH5 = h.h(((h) composerD.p(b2.g())).getValue() + fH);
                    b0.d(new h2[]{m0.a().d(i0.l(jD)), b2.g().d(h.e(fH5))}, s1.v.e(-2004281689, true, new a(modifier2, x1Var3, j10, fH5, borderStroke4, fH, function2), composerD, 54), composerD, h2.f19058i | 48);
                    if (d.P()) {
                        d.X();
                    }
                    x1Var2 = x1Var3;
                    j8 = j10;
                    borderStroke3 = borderStroke4;
                    f8 = fH;
                } else {
                    composerD.r();
                    modifier2 = modifier;
                    x1Var2 = x1VarA;
                    j8 = jN;
                    borderStroke3 = borderStroke2;
                    f8 = f7;
                }
                j9 = jD;
                d3VarF = composerD.F();
                if (d3VarF != null) {
                    final Modifier modifier6 = modifier2;
                    d3VarF.a(new Function2() { // from class: b1.w4
                        public final Object invoke(Object obj, Object obj2) {
                            return z4.e(modifier6, x1Var2, j8, j9, borderStroke3, f8, function2, i6, i7, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i8 |= 196608;
            f7 = f6;
            if ((i7 & 64) != 0) {
                i8 |= 1572864;
            } else if ((i6 & 1572864) == 0) {
                if (composerD.R(function2)) {
                    i13 = 1048576;
                } else {
                    i13 = 524288;
                }
                i8 |= i13;
            }
            if ((i8 & 599187) != 599186) {
                z6 = true;
            } else {
                z6 = false;
            }
            if (composerD.g(z6, i8 & 1)) {
                composerD.S();
                if ((i6 & 1) != 0) {
                    if (i15 != 0) {
                        modifier3 = Modifier.INSTANCE;
                    } else {
                        modifier3 = modifier;
                    }
                    if (i16 != 0) {
                        x1VarA = q1.a();
                    }
                    if ((i7 & 4) != 0) {
                        jN = s2.f9692a.a(composerD, 6).n();
                        i8 &= -897;
                    }
                    if ((i7 & 8) != 0) {
                        jD = f0.d(jN, composerD, (i8 >> 6) & 14);
                        i8 &= -7169;
                    }
                    if (i9 != 0) {
                        borderStroke2 = null;
                    }
                    if (i11 != 0) {
                        modifier2 = modifier3;
                        fH = h.h(0);
                        x1Var3 = x1VarA;
                        j10 = jN;
                        borderStroke4 = borderStroke2;
                    } else {
                        modifier2 = modifier3;
                        x1Var3 = x1VarA;
                        j10 = jN;
                        borderStroke4 = borderStroke2;
                        fH = f7;
                    }
                } else {
                    if (i15 != 0) {
                        modifier3 = Modifier.INSTANCE;
                    } else {
                        modifier3 = modifier;
                    }
                    if (i16 != 0) {
                        x1VarA = q1.a();
                    }
                    if ((i7 & 4) != 0) {
                        jN = s2.f9692a.a(composerD, 6).n();
                        i8 &= -897;
                    }
                    if ((i7 & 8) != 0) {
                        jD = f0.d(jN, composerD, (i8 >> 6) & 14);
                        i8 &= -7169;
                    }
                    if (i9 != 0) {
                        borderStroke2 = null;
                    }
                    if (i11 != 0) {
                        modifier2 = modifier3;
                        fH = h.h(0);
                        x1Var3 = x1VarA;
                        j10 = jN;
                        borderStroke4 = borderStroke2;
                    } else {
                        modifier2 = modifier3;
                        x1Var3 = x1VarA;
                        j10 = jN;
                        borderStroke4 = borderStroke2;
                        fH = f7;
                    }
                }
                composerD.J();
                if (d.P()) {
                    d.Y(174096871, i8, -1, "androidx.compose.material.Surface (Surface.kt:101)");
                }
                float fH6 = h.h(((h) composerD.p(b2.g())).getValue() + fH);
                b0.d(new h2[]{m0.a().d(i0.l(jD)), b2.g().d(h.e(fH6))}, s1.v.e(-2004281689, true, new a(modifier2, x1Var3, j10, fH6, borderStroke4, fH, function2), composerD, 54), composerD, h2.f19058i | 48);
                if (d.P()) {
                    d.X();
                }
                x1Var2 = x1Var3;
                j8 = j10;
                borderStroke3 = borderStroke4;
                f8 = fH;
            } else {
                composerD.r();
                modifier2 = modifier;
                x1Var2 = x1VarA;
                j8 = jN;
                borderStroke3 = borderStroke2;
                f8 = f7;
            }
            j9 = jD;
            d3VarF = composerD.F();
            if (d3VarF != null) {
                final Modifier modifier7 = modifier2;
                d3VarF.a(new Function2() { // from class: b1.w4
                    public final Object invoke(Object obj, Object obj2) {
                        return z4.e(modifier7, x1Var2, j8, j9, borderStroke3, f8, function2, i6, i7, (Composer) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i8 |= 48;
        x1VarA = x1Var;
        if ((i6 & 384) == 0) {
            if ((i7 & 4) == 0) {
                jN = j6;
                if (composerD.A(jN)) {
                }
                i8 |= i17;
            } else {
                jN = j6;
            }
            i8 |= i17;
        } else {
            jN = j6;
        }
        if ((i6 & 3072) == 0) {
            jD = j7;
            if ((i7 & 8) == 0) {
                i14 = 1024;
            } else {
                i14 = 1024;
            }
            i8 |= i14;
        } else {
            jD = j7;
        }
        i9 = i7 & 16;
        if (i9 != 0) {
            if ((i6 & 24576) == 0) {
                borderStroke2 = borderStroke;
                if (composerD.changed(borderStroke2)) {
                    i10 = 16384;
                } else {
                    i10 = 8192;
                }
                i8 |= i10;
            }
            i11 = i7 & 32;
            if (i11 != 0) {
                if ((196608 & i6) == 0) {
                    f7 = f6;
                    if (composerD.x(f7)) {
                        i12 = 131072;
                    } else {
                        i12 = 65536;
                    }
                    i8 |= i12;
                }
                if ((i7 & 64) != 0) {
                    i8 |= 1572864;
                } else if ((i6 & 1572864) == 0) {
                    if (composerD.R(function2)) {
                        i13 = 1048576;
                    } else {
                        i13 = 524288;
                    }
                    i8 |= i13;
                }
                if ((i8 & 599187) != 599186) {
                    z6 = true;
                } else {
                    z6 = false;
                }
                if (composerD.g(z6, i8 & 1)) {
                    composerD.S();
                    if ((i6 & 1) != 0) {
                        if (i15 != 0) {
                            modifier3 = Modifier.INSTANCE;
                        } else {
                            modifier3 = modifier;
                        }
                        if (i16 != 0) {
                            x1VarA = q1.a();
                        }
                        if ((i7 & 4) != 0) {
                            jN = s2.f9692a.a(composerD, 6).n();
                            i8 &= -897;
                        }
                        if ((i7 & 8) != 0) {
                            jD = f0.d(jN, composerD, (i8 >> 6) & 14);
                            i8 &= -7169;
                        }
                        if (i9 != 0) {
                            borderStroke2 = null;
                        }
                        if (i11 != 0) {
                            modifier2 = modifier3;
                            fH = h.h(0);
                            x1Var3 = x1VarA;
                            j10 = jN;
                            borderStroke4 = borderStroke2;
                        } else {
                            modifier2 = modifier3;
                            x1Var3 = x1VarA;
                            j10 = jN;
                            borderStroke4 = borderStroke2;
                            fH = f7;
                        }
                    } else {
                        if (i15 != 0) {
                            modifier3 = Modifier.INSTANCE;
                        } else {
                            modifier3 = modifier;
                        }
                        if (i16 != 0) {
                            x1VarA = q1.a();
                        }
                        if ((i7 & 4) != 0) {
                            jN = s2.f9692a.a(composerD, 6).n();
                            i8 &= -897;
                        }
                        if ((i7 & 8) != 0) {
                            jD = f0.d(jN, composerD, (i8 >> 6) & 14);
                            i8 &= -7169;
                        }
                        if (i9 != 0) {
                            borderStroke2 = null;
                        }
                        if (i11 != 0) {
                            modifier2 = modifier3;
                            fH = h.h(0);
                            x1Var3 = x1VarA;
                            j10 = jN;
                            borderStroke4 = borderStroke2;
                        } else {
                            modifier2 = modifier3;
                            x1Var3 = x1VarA;
                            j10 = jN;
                            borderStroke4 = borderStroke2;
                            fH = f7;
                        }
                    }
                    composerD.J();
                    if (d.P()) {
                        d.Y(174096871, i8, -1, "androidx.compose.material.Surface (Surface.kt:101)");
                    }
                    float fH7 = h.h(((h) composerD.p(b2.g())).getValue() + fH);
                    b0.d(new h2[]{m0.a().d(i0.l(jD)), b2.g().d(h.e(fH7))}, s1.v.e(-2004281689, true, new a(modifier2, x1Var3, j10, fH7, borderStroke4, fH, function2), composerD, 54), composerD, h2.f19058i | 48);
                    if (d.P()) {
                        d.X();
                    }
                    x1Var2 = x1Var3;
                    j8 = j10;
                    borderStroke3 = borderStroke4;
                    f8 = fH;
                } else {
                    composerD.r();
                    modifier2 = modifier;
                    x1Var2 = x1VarA;
                    j8 = jN;
                    borderStroke3 = borderStroke2;
                    f8 = f7;
                }
                j9 = jD;
                d3VarF = composerD.F();
                if (d3VarF != null) {
                    final Modifier modifier8 = modifier2;
                    d3VarF.a(new Function2() { // from class: b1.w4
                        public final Object invoke(Object obj, Object obj2) {
                            return z4.e(modifier8, x1Var2, j8, j9, borderStroke3, f8, function2, i6, i7, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i8 |= 196608;
            f7 = f6;
            if ((i7 & 64) != 0) {
                i8 |= 1572864;
            } else if ((i6 & 1572864) == 0) {
                if (composerD.R(function2)) {
                    i13 = 1048576;
                } else {
                    i13 = 524288;
                }
                i8 |= i13;
            }
            if ((i8 & 599187) != 599186) {
                z6 = true;
            } else {
                z6 = false;
            }
            if (composerD.g(z6, i8 & 1)) {
                composerD.S();
                if ((i6 & 1) != 0) {
                    if (i15 != 0) {
                        modifier3 = Modifier.INSTANCE;
                    } else {
                        modifier3 = modifier;
                    }
                    if (i16 != 0) {
                        x1VarA = q1.a();
                    }
                    if ((i7 & 4) != 0) {
                        jN = s2.f9692a.a(composerD, 6).n();
                        i8 &= -897;
                    }
                    if ((i7 & 8) != 0) {
                        jD = f0.d(jN, composerD, (i8 >> 6) & 14);
                        i8 &= -7169;
                    }
                    if (i9 != 0) {
                        borderStroke2 = null;
                    }
                    if (i11 != 0) {
                        modifier2 = modifier3;
                        fH = h.h(0);
                        x1Var3 = x1VarA;
                        j10 = jN;
                        borderStroke4 = borderStroke2;
                    } else {
                        modifier2 = modifier3;
                        x1Var3 = x1VarA;
                        j10 = jN;
                        borderStroke4 = borderStroke2;
                        fH = f7;
                    }
                } else {
                    if (i15 != 0) {
                        modifier3 = Modifier.INSTANCE;
                    } else {
                        modifier3 = modifier;
                    }
                    if (i16 != 0) {
                        x1VarA = q1.a();
                    }
                    if ((i7 & 4) != 0) {
                        jN = s2.f9692a.a(composerD, 6).n();
                        i8 &= -897;
                    }
                    if ((i7 & 8) != 0) {
                        jD = f0.d(jN, composerD, (i8 >> 6) & 14);
                        i8 &= -7169;
                    }
                    if (i9 != 0) {
                        borderStroke2 = null;
                    }
                    if (i11 != 0) {
                        modifier2 = modifier3;
                        fH = h.h(0);
                        x1Var3 = x1VarA;
                        j10 = jN;
                        borderStroke4 = borderStroke2;
                    } else {
                        modifier2 = modifier3;
                        x1Var3 = x1VarA;
                        j10 = jN;
                        borderStroke4 = borderStroke2;
                        fH = f7;
                    }
                }
                composerD.J();
                if (d.P()) {
                    d.Y(174096871, i8, -1, "androidx.compose.material.Surface (Surface.kt:101)");
                }
                float fH8 = h.h(((h) composerD.p(b2.g())).getValue() + fH);
                b0.d(new h2[]{m0.a().d(i0.l(jD)), b2.g().d(h.e(fH8))}, s1.v.e(-2004281689, true, new a(modifier2, x1Var3, j10, fH8, borderStroke4, fH, function2), composerD, 54), composerD, h2.f19058i | 48);
                if (d.P()) {
                    d.X();
                }
                x1Var2 = x1Var3;
                j8 = j10;
                borderStroke3 = borderStroke4;
                f8 = fH;
            } else {
                composerD.r();
                modifier2 = modifier;
                x1Var2 = x1VarA;
                j8 = jN;
                borderStroke3 = borderStroke2;
                f8 = f7;
            }
            j9 = jD;
            d3VarF = composerD.F();
            if (d3VarF != null) {
                final Modifier modifier9 = modifier2;
                d3VarF.a(new Function2() { // from class: b1.w4
                    public final Object invoke(Object obj, Object obj2) {
                        return z4.e(modifier9, x1Var2, j8, j9, borderStroke3, f8, function2, i6, i7, (Composer) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i8 |= 24576;
        borderStroke2 = borderStroke;
        i11 = i7 & 32;
        if (i11 != 0) {
            if ((196608 & i6) == 0) {
                f7 = f6;
                if (composerD.x(f7)) {
                    i12 = 131072;
                } else {
                    i12 = 65536;
                }
                i8 |= i12;
            }
            if ((i7 & 64) != 0) {
                i8 |= 1572864;
            } else if ((i6 & 1572864) == 0) {
                if (composerD.R(function2)) {
                    i13 = 1048576;
                } else {
                    i13 = 524288;
                }
                i8 |= i13;
            }
            if ((i8 & 599187) != 599186) {
                z6 = true;
            } else {
                z6 = false;
            }
            if (composerD.g(z6, i8 & 1)) {
                composerD.S();
                if ((i6 & 1) != 0) {
                    if (i15 != 0) {
                        modifier3 = Modifier.INSTANCE;
                    } else {
                        modifier3 = modifier;
                    }
                    if (i16 != 0) {
                        x1VarA = q1.a();
                    }
                    if ((i7 & 4) != 0) {
                        jN = s2.f9692a.a(composerD, 6).n();
                        i8 &= -897;
                    }
                    if ((i7 & 8) != 0) {
                        jD = f0.d(jN, composerD, (i8 >> 6) & 14);
                        i8 &= -7169;
                    }
                    if (i9 != 0) {
                        borderStroke2 = null;
                    }
                    if (i11 != 0) {
                        modifier2 = modifier3;
                        fH = h.h(0);
                        x1Var3 = x1VarA;
                        j10 = jN;
                        borderStroke4 = borderStroke2;
                    } else {
                        modifier2 = modifier3;
                        x1Var3 = x1VarA;
                        j10 = jN;
                        borderStroke4 = borderStroke2;
                        fH = f7;
                    }
                } else {
                    if (i15 != 0) {
                        modifier3 = Modifier.INSTANCE;
                    } else {
                        modifier3 = modifier;
                    }
                    if (i16 != 0) {
                        x1VarA = q1.a();
                    }
                    if ((i7 & 4) != 0) {
                        jN = s2.f9692a.a(composerD, 6).n();
                        i8 &= -897;
                    }
                    if ((i7 & 8) != 0) {
                        jD = f0.d(jN, composerD, (i8 >> 6) & 14);
                        i8 &= -7169;
                    }
                    if (i9 != 0) {
                        borderStroke2 = null;
                    }
                    if (i11 != 0) {
                        modifier2 = modifier3;
                        fH = h.h(0);
                        x1Var3 = x1VarA;
                        j10 = jN;
                        borderStroke4 = borderStroke2;
                    } else {
                        modifier2 = modifier3;
                        x1Var3 = x1VarA;
                        j10 = jN;
                        borderStroke4 = borderStroke2;
                        fH = f7;
                    }
                }
                composerD.J();
                if (d.P()) {
                    d.Y(174096871, i8, -1, "androidx.compose.material.Surface (Surface.kt:101)");
                }
                float fH9 = h.h(((h) composerD.p(b2.g())).getValue() + fH);
                b0.d(new h2[]{m0.a().d(i0.l(jD)), b2.g().d(h.e(fH9))}, s1.v.e(-2004281689, true, new a(modifier2, x1Var3, j10, fH9, borderStroke4, fH, function2), composerD, 54), composerD, h2.f19058i | 48);
                if (d.P()) {
                    d.X();
                }
                x1Var2 = x1Var3;
                j8 = j10;
                borderStroke3 = borderStroke4;
                f8 = fH;
            } else {
                composerD.r();
                modifier2 = modifier;
                x1Var2 = x1VarA;
                j8 = jN;
                borderStroke3 = borderStroke2;
                f8 = f7;
            }
            j9 = jD;
            d3VarF = composerD.F();
            if (d3VarF != null) {
                final Modifier modifier10 = modifier2;
                d3VarF.a(new Function2() { // from class: b1.w4
                    public final Object invoke(Object obj, Object obj2) {
                        return z4.e(modifier10, x1Var2, j8, j9, borderStroke3, f8, function2, i6, i7, (Composer) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i8 |= 196608;
        f7 = f6;
        if ((i7 & 64) != 0) {
            i8 |= 1572864;
        } else if ((i6 & 1572864) == 0) {
            if (composerD.R(function2)) {
                i13 = 1048576;
            } else {
                i13 = 524288;
            }
            i8 |= i13;
        }
        if ((i8 & 599187) != 599186) {
            z6 = true;
        } else {
            z6 = false;
        }
        if (composerD.g(z6, i8 & 1)) {
            composerD.S();
            if ((i6 & 1) != 0) {
                if (i15 != 0) {
                    modifier3 = Modifier.INSTANCE;
                } else {
                    modifier3 = modifier;
                }
                if (i16 != 0) {
                    x1VarA = q1.a();
                }
                if ((i7 & 4) != 0) {
                    jN = s2.f9692a.a(composerD, 6).n();
                    i8 &= -897;
                }
                if ((i7 & 8) != 0) {
                    jD = f0.d(jN, composerD, (i8 >> 6) & 14);
                    i8 &= -7169;
                }
                if (i9 != 0) {
                    borderStroke2 = null;
                }
                if (i11 != 0) {
                    modifier2 = modifier3;
                    fH = h.h(0);
                    x1Var3 = x1VarA;
                    j10 = jN;
                    borderStroke4 = borderStroke2;
                } else {
                    modifier2 = modifier3;
                    x1Var3 = x1VarA;
                    j10 = jN;
                    borderStroke4 = borderStroke2;
                    fH = f7;
                }
            } else {
                if (i15 != 0) {
                    modifier3 = Modifier.INSTANCE;
                } else {
                    modifier3 = modifier;
                }
                if (i16 != 0) {
                    x1VarA = q1.a();
                }
                if ((i7 & 4) != 0) {
                    jN = s2.f9692a.a(composerD, 6).n();
                    i8 &= -897;
                }
                if ((i7 & 8) != 0) {
                    jD = f0.d(jN, composerD, (i8 >> 6) & 14);
                    i8 &= -7169;
                }
                if (i9 != 0) {
                    borderStroke2 = null;
                }
                if (i11 != 0) {
                    modifier2 = modifier3;
                    fH = h.h(0);
                    x1Var3 = x1VarA;
                    j10 = jN;
                    borderStroke4 = borderStroke2;
                } else {
                    modifier2 = modifier3;
                    x1Var3 = x1VarA;
                    j10 = jN;
                    borderStroke4 = borderStroke2;
                    fH = f7;
                }
            }
            composerD.J();
            if (d.P()) {
                d.Y(174096871, i8, -1, "androidx.compose.material.Surface (Surface.kt:101)");
            }
            float fH10 = h.h(((h) composerD.p(b2.g())).getValue() + fH);
            b0.d(new h2[]{m0.a().d(i0.l(jD)), b2.g().d(h.e(fH10))}, s1.v.e(-2004281689, true, new a(modifier2, x1Var3, j10, fH10, borderStroke4, fH, function2), composerD, 54), composerD, h2.f19058i | 48);
            if (d.P()) {
                d.X();
            }
            x1Var2 = x1Var3;
            j8 = j10;
            borderStroke3 = borderStroke4;
            f8 = fH;
        } else {
            composerD.r();
            modifier2 = modifier;
            x1Var2 = x1VarA;
            j8 = jN;
            borderStroke3 = borderStroke2;
            f8 = f7;
        }
        j9 = jD;
        d3VarF = composerD.F();
        if (d3VarF != null) {
            final Modifier modifier11 = modifier2;
            d3VarF.a(new Function2() { // from class: b1.w4
                public final Object invoke(Object obj, Object obj2) {
                    return z4.e(modifier11, x1Var2, j8, j9, borderStroke3, f8, function2, i6, i7, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX WARN: Code duplicated, block: B:101:0x0120  */
    /* JADX WARN: Code duplicated, block: B:103:0x0125  */
    /* JADX WARN: Code duplicated, block: B:105:0x0129  */
    /* JADX WARN: Code duplicated, block: B:107:0x0131  */
    /* JADX WARN: Code duplicated, block: B:108:0x0134  */
    /* JADX WARN: Code duplicated, block: B:112:0x0143  */
    /* JADX WARN: Code duplicated, block: B:113:0x0145  */
    /* JADX WARN: Code duplicated, block: B:116:0x014e  */
    /* JADX WARN: Code duplicated, block: B:118:0x015b  */
    /* JADX WARN: Code duplicated, block: B:128:0x0180 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:129:0x0182  */
    /* JADX WARN: Code duplicated, block: B:131:0x0187  */
    /* JADX WARN: Code duplicated, block: B:133:0x018a  */
    /* JADX WARN: Code duplicated, block: B:136:0x0193  */
    /* JADX WARN: Code duplicated, block: B:139:0x01a4  */
    /* JADX WARN: Code duplicated, block: B:140:0x01b0  */
    /* JADX WARN: Code duplicated, block: B:143:0x01b5  */
    /* JADX WARN: Code duplicated, block: B:144:0x01b7  */
    /* JADX WARN: Code duplicated, block: B:146:0x01bb  */
    /* JADX WARN: Code duplicated, block: B:147:0x01c2  */
    /* JADX WARN: Code duplicated, block: B:149:0x01c6  */
    /* JADX WARN: Code duplicated, block: B:151:0x01d5  */
    /* JADX WARN: Code duplicated, block: B:154:0x01e1  */
    /* JADX WARN: Code duplicated, block: B:157:0x023b  */
    /* JADX WARN: Code duplicated, block: B:159:0x024e  */
    /* JADX WARN: Code duplicated, block: B:162:0x0263  */
    /* JADX WARN: Code duplicated, block: B:164:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:26:0x004a  */
    /* JADX WARN: Code duplicated, block: B:28:0x004f  */
    /* JADX WARN: Code duplicated, block: B:30:0x0053  */
    /* JADX WARN: Code duplicated, block: B:32:0x005b  */
    /* JADX WARN: Code duplicated, block: B:33:0x005e  */
    /* JADX WARN: Code duplicated, block: B:37:0x0065  */
    /* JADX WARN: Code duplicated, block: B:39:0x006a  */
    /* JADX WARN: Code duplicated, block: B:41:0x006e  */
    /* JADX WARN: Code duplicated, block: B:43:0x0076  */
    /* JADX WARN: Code duplicated, block: B:44:0x0079  */
    /* JADX WARN: Code duplicated, block: B:48:0x0080  */
    /* JADX WARN: Code duplicated, block: B:50:0x0084  */
    /* JADX WARN: Code duplicated, block: B:52:0x008c  */
    /* JADX WARN: Code duplicated, block: B:53:0x008f  */
    /* JADX WARN: Code duplicated, block: B:56:0x0095  */
    /* JADX WARN: Code duplicated, block: B:59:0x009c  */
    /* JADX WARN: Code duplicated, block: B:61:0x00a4  */
    /* JADX WARN: Code duplicated, block: B:64:0x00ad  */
    /* JADX WARN: Code duplicated, block: B:66:0x00b2  */
    /* JADX WARN: Code duplicated, block: B:69:0x00be  */
    /* JADX WARN: Code duplicated, block: B:70:0x00c3  */
    /* JADX WARN: Code duplicated, block: B:72:0x00c9  */
    /* JADX WARN: Code duplicated, block: B:74:0x00cf  */
    /* JADX WARN: Code duplicated, block: B:75:0x00d2  */
    /* JADX WARN: Code duplicated, block: B:79:0x00dc  */
    /* JADX WARN: Code duplicated, block: B:81:0x00e3  */
    /* JADX WARN: Code duplicated, block: B:83:0x00e7  */
    /* JADX WARN: Code duplicated, block: B:85:0x00f1  */
    /* JADX WARN: Code duplicated, block: B:86:0x00f4  */
    /* JADX WARN: Code duplicated, block: B:90:0x00fe  */
    /* JADX WARN: Code duplicated, block: B:92:0x0105  */
    /* JADX WARN: Code duplicated, block: B:94:0x0109  */
    /* JADX WARN: Code duplicated, block: B:96:0x0113  */
    /* JADX WARN: Code duplicated, block: B:97:0x0116  */
    public static final void d(final Function0<Unit> function0, Modifier modifier, boolean z6, x1 x1Var, long j6, long j7, BorderStroke borderStroke, float f6, m mVar, final Function2<? super Composer, ? super Integer, Unit> function2, Composer composer, final int i6, final int i7) {
        int i8;
        Modifier modifier2;
        int i9;
        boolean z7;
        int i10;
        int i11;
        x1 x1VarA;
        int i12;
        long jN;
        int i13;
        int i14;
        int i15;
        int i16;
        int i17;
        int i18;
        int i19;
        int i20;
        boolean z8;
        final Modifier modifier3;
        final boolean z9;
        final x1 x1Var2;
        final long j8;
        final long j9;
        final BorderStroke borderStroke2;
        final float f7;
        final m mVar2;
        d3 d3VarF;
        long jD;
        BorderStroke borderStroke3;
        float fH;
        m mVar3;
        BorderStroke borderStroke4;
        float f8;
        boolean z10;
        x1 x1Var3;
        long j10;
        long j11;
        int i21;
        Composer composerD = composer.D(2141308794);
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
                        x1VarA = x1Var;
                        if (composerD.changed(x1VarA)) {
                            i12 = 2048;
                        } else {
                            i12 = 1024;
                        }
                        i8 |= i12;
                    }
                    if ((i6 & 24576) == 0) {
                        if ((i7 & 16) == 0) {
                            jN = j6;
                            int i23 = composerD.A(jN) ? 16384 : 8192;
                            i8 |= i23;
                        } else {
                            jN = j6;
                        }
                        i8 |= i23;
                    } else {
                        jN = j6;
                    }
                    if ((196608 & i6) == 0) {
                        int i24 = i8;
                        if ((i7 & 32) == 0 || !composerD.A(j7)) {
                            i21 = 65536;
                        } else {
                            i21 = 131072;
                        }
                        i13 = i24 | i21;
                    } else {
                        i13 = i8;
                    }
                    i14 = i7 & 64;
                    if (i14 != 0) {
                        i13 |= 1572864;
                    } else if ((i6 & 1572864) == 0) {
                        if (composerD.changed(borderStroke)) {
                            i15 = 1048576;
                        } else {
                            i15 = 524288;
                        }
                        i13 |= i15;
                    }
                    i16 = i7 & 128;
                    if (i16 != 0) {
                        if ((i6 & 12582912) == 0) {
                            if (composerD.x(f6)) {
                                i17 = 8388608;
                            } else {
                                i17 = 4194304;
                            }
                            i13 |= i17;
                        }
                        i18 = i7 & 256;
                        if (i18 != 0) {
                            if ((i6 & 100663296) == 0) {
                                if (composerD.changed(mVar)) {
                                    i19 = 67108864;
                                } else {
                                    i19 = 33554432;
                                }
                                i13 |= i19;
                            }
                            if ((i7 & 512) != 0) {
                                if ((i6 & 805306368) == 0) {
                                    if (composerD.R(function2)) {
                                        i20 = 536870912;
                                    } else {
                                        i20 = 268435456;
                                    }
                                    i13 |= i20;
                                }
                                if ((i13 & 306783379) != 306783378) {
                                    z8 = true;
                                } else {
                                    z8 = false;
                                }
                                if (composerD.g(z8, i13 & 1)) {
                                    composerD.S();
                                    if ((i6 & 1) != 0 || composerD.s()) {
                                        if (i22 != 0) {
                                            modifier2 = Modifier.INSTANCE;
                                        }
                                        if (i9 != 0) {
                                            z7 = true;
                                        }
                                        if (i11 != 0) {
                                            x1VarA = q1.a();
                                        }
                                        if ((i7 & 16) != 0) {
                                            jN = s2.f9692a.a(composerD, 6).n();
                                            i13 &= -57345;
                                        }
                                        if ((i7 & 32) != 0) {
                                            jD = f0.d(jN, composerD, (i13 >> 12) & 14);
                                            i13 &= -458753;
                                        } else {
                                            jD = j7;
                                        }
                                        if (i14 != 0) {
                                            borderStroke3 = null;
                                        } else {
                                            borderStroke3 = borderStroke;
                                        }
                                        if (i16 != 0) {
                                            fH = h.h(0);
                                        } else {
                                            fH = f6;
                                        }
                                        if (i18 != 0) {
                                            mVar3 = null;
                                        } else {
                                            mVar3 = mVar;
                                        }
                                        borderStroke4 = borderStroke3;
                                        f8 = fH;
                                        z10 = z7;
                                        x1Var3 = x1VarA;
                                        j10 = jD;
                                        j11 = jN;
                                    } else {
                                        composerD.r();
                                        if ((i7 & 16) != 0) {
                                            i13 &= -57345;
                                        }
                                        if ((i7 & 32) != 0) {
                                            i13 &= -458753;
                                        }
                                        borderStroke4 = borderStroke;
                                        f8 = f6;
                                        mVar3 = mVar;
                                        z10 = z7;
                                        x1Var3 = x1VarA;
                                        j11 = jN;
                                        j10 = j7;
                                    }
                                    composerD.J();
                                    if (d.P()) {
                                        d.Y(2141308794, i13, -1, "androidx.compose.material.Surface (Surface.kt:207)");
                                    }
                                    float fH2 = h.h(((h) composerD.p(b2.g())).getValue() + f8);
                                    Modifier modifier4 = modifier2;
                                    b0.d(new h2[]{m0.a().d(i0.l(j10)), b2.g().d(h.e(fH2))}, s1.v.e(-1766606150, true, new b(modifier4, x1Var3, j11, fH2, borderStroke4, f8, mVar3, z10, function0, function2), composerD, 54), composerD, h2.f19058i | 48);
                                    if (d.P()) {
                                        d.X();
                                    }
                                    j9 = j10;
                                    modifier3 = modifier4;
                                    x1Var2 = x1Var3;
                                    j8 = j11;
                                    borderStroke2 = borderStroke4;
                                    f7 = f8;
                                    mVar2 = mVar3;
                                    z9 = z10;
                                } else {
                                    composerD.r();
                                    modifier3 = modifier2;
                                    z9 = z7;
                                    x1Var2 = x1VarA;
                                    j8 = jN;
                                    j9 = j7;
                                    borderStroke2 = borderStroke;
                                    f7 = f6;
                                    mVar2 = mVar;
                                }
                                d3VarF = composerD.F();
                                if (d3VarF != null) {
                                    d3VarF.a(new Function2() { // from class: b1.x4
                                        public final Object invoke(Object obj, Object obj2) {
                                            return z4.f(function0, modifier3, z9, x1Var2, j8, j9, borderStroke2, f7, mVar2, function2, i6, i7, (Composer) obj, ((Integer) obj2).intValue());
                                        }
                                    });
                                }
                            }
                            i13 |= 805306368;
                            if ((i13 & 306783379) != 306783378) {
                                z8 = true;
                            } else {
                                z8 = false;
                            }
                            if (composerD.g(z8, i13 & 1)) {
                                composerD.S();
                                if ((i6 & 1) != 0) {
                                    if (i22 != 0) {
                                        modifier2 = Modifier.INSTANCE;
                                    }
                                    if (i9 != 0) {
                                        z7 = true;
                                    }
                                    if (i11 != 0) {
                                        x1VarA = q1.a();
                                    }
                                    if ((i7 & 16) != 0) {
                                        jN = s2.f9692a.a(composerD, 6).n();
                                        i13 &= -57345;
                                    }
                                    if ((i7 & 32) != 0) {
                                        jD = f0.d(jN, composerD, (i13 >> 12) & 14);
                                        i13 &= -458753;
                                    } else {
                                        jD = j7;
                                    }
                                    if (i14 != 0) {
                                        borderStroke3 = null;
                                    } else {
                                        borderStroke3 = borderStroke;
                                    }
                                    if (i16 != 0) {
                                        fH = h.h(0);
                                    } else {
                                        fH = f6;
                                    }
                                    if (i18 != 0) {
                                        mVar3 = null;
                                    } else {
                                        mVar3 = mVar;
                                    }
                                    borderStroke4 = borderStroke3;
                                    f8 = fH;
                                    z10 = z7;
                                    x1Var3 = x1VarA;
                                    j10 = jD;
                                    j11 = jN;
                                } else {
                                    if (i22 != 0) {
                                        modifier2 = Modifier.INSTANCE;
                                    }
                                    if (i9 != 0) {
                                        z7 = true;
                                    }
                                    if (i11 != 0) {
                                        x1VarA = q1.a();
                                    }
                                    if ((i7 & 16) != 0) {
                                        jN = s2.f9692a.a(composerD, 6).n();
                                        i13 &= -57345;
                                    }
                                    if ((i7 & 32) != 0) {
                                        jD = f0.d(jN, composerD, (i13 >> 12) & 14);
                                        i13 &= -458753;
                                    } else {
                                        jD = j7;
                                    }
                                    if (i14 != 0) {
                                        borderStroke3 = null;
                                    } else {
                                        borderStroke3 = borderStroke;
                                    }
                                    if (i16 != 0) {
                                        fH = h.h(0);
                                    } else {
                                        fH = f6;
                                    }
                                    if (i18 != 0) {
                                        mVar3 = null;
                                    } else {
                                        mVar3 = mVar;
                                    }
                                    borderStroke4 = borderStroke3;
                                    f8 = fH;
                                    z10 = z7;
                                    x1Var3 = x1VarA;
                                    j10 = jD;
                                    j11 = jN;
                                }
                                composerD.J();
                                if (d.P()) {
                                    d.Y(2141308794, i13, -1, "androidx.compose.material.Surface (Surface.kt:207)");
                                }
                                float fH3 = h.h(((h) composerD.p(b2.g())).getValue() + f8);
                                Modifier modifier5 = modifier2;
                                b0.d(new h2[]{m0.a().d(i0.l(j10)), b2.g().d(h.e(fH3))}, s1.v.e(-1766606150, true, new b(modifier5, x1Var3, j11, fH3, borderStroke4, f8, mVar3, z10, function0, function2), composerD, 54), composerD, h2.f19058i | 48);
                                if (d.P()) {
                                    d.X();
                                }
                                j9 = j10;
                                modifier3 = modifier5;
                                x1Var2 = x1Var3;
                                j8 = j11;
                                borderStroke2 = borderStroke4;
                                f7 = f8;
                                mVar2 = mVar3;
                                z9 = z10;
                            } else {
                                composerD.r();
                                modifier3 = modifier2;
                                z9 = z7;
                                x1Var2 = x1VarA;
                                j8 = jN;
                                j9 = j7;
                                borderStroke2 = borderStroke;
                                f7 = f6;
                                mVar2 = mVar;
                            }
                            d3VarF = composerD.F();
                            if (d3VarF != null) {
                                d3VarF.a(new Function2() { // from class: b1.x4
                                    public final Object invoke(Object obj, Object obj2) {
                                        return z4.f(function0, modifier3, z9, x1Var2, j8, j9, borderStroke2, f7, mVar2, function2, i6, i7, (Composer) obj, ((Integer) obj2).intValue());
                                    }
                                });
                            }
                        }
                        i13 |= 100663296;
                        if ((i7 & 512) != 0) {
                            if ((i6 & 805306368) == 0) {
                                if (composerD.R(function2)) {
                                    i20 = 536870912;
                                } else {
                                    i20 = 268435456;
                                }
                                i13 |= i20;
                            }
                            if ((i13 & 306783379) != 306783378) {
                                z8 = true;
                            } else {
                                z8 = false;
                            }
                            if (composerD.g(z8, i13 & 1)) {
                                composerD.S();
                                if ((i6 & 1) != 0) {
                                    if (i22 != 0) {
                                        modifier2 = Modifier.INSTANCE;
                                    }
                                    if (i9 != 0) {
                                        z7 = true;
                                    }
                                    if (i11 != 0) {
                                        x1VarA = q1.a();
                                    }
                                    if ((i7 & 16) != 0) {
                                        jN = s2.f9692a.a(composerD, 6).n();
                                        i13 &= -57345;
                                    }
                                    if ((i7 & 32) != 0) {
                                        jD = f0.d(jN, composerD, (i13 >> 12) & 14);
                                        i13 &= -458753;
                                    } else {
                                        jD = j7;
                                    }
                                    if (i14 != 0) {
                                        borderStroke3 = null;
                                    } else {
                                        borderStroke3 = borderStroke;
                                    }
                                    if (i16 != 0) {
                                        fH = h.h(0);
                                    } else {
                                        fH = f6;
                                    }
                                    if (i18 != 0) {
                                        mVar3 = null;
                                    } else {
                                        mVar3 = mVar;
                                    }
                                    borderStroke4 = borderStroke3;
                                    f8 = fH;
                                    z10 = z7;
                                    x1Var3 = x1VarA;
                                    j10 = jD;
                                    j11 = jN;
                                } else {
                                    if (i22 != 0) {
                                        modifier2 = Modifier.INSTANCE;
                                    }
                                    if (i9 != 0) {
                                        z7 = true;
                                    }
                                    if (i11 != 0) {
                                        x1VarA = q1.a();
                                    }
                                    if ((i7 & 16) != 0) {
                                        jN = s2.f9692a.a(composerD, 6).n();
                                        i13 &= -57345;
                                    }
                                    if ((i7 & 32) != 0) {
                                        jD = f0.d(jN, composerD, (i13 >> 12) & 14);
                                        i13 &= -458753;
                                    } else {
                                        jD = j7;
                                    }
                                    if (i14 != 0) {
                                        borderStroke3 = null;
                                    } else {
                                        borderStroke3 = borderStroke;
                                    }
                                    if (i16 != 0) {
                                        fH = h.h(0);
                                    } else {
                                        fH = f6;
                                    }
                                    if (i18 != 0) {
                                        mVar3 = null;
                                    } else {
                                        mVar3 = mVar;
                                    }
                                    borderStroke4 = borderStroke3;
                                    f8 = fH;
                                    z10 = z7;
                                    x1Var3 = x1VarA;
                                    j10 = jD;
                                    j11 = jN;
                                }
                                composerD.J();
                                if (d.P()) {
                                    d.Y(2141308794, i13, -1, "androidx.compose.material.Surface (Surface.kt:207)");
                                }
                                float fH4 = h.h(((h) composerD.p(b2.g())).getValue() + f8);
                                Modifier modifier6 = modifier2;
                                b0.d(new h2[]{m0.a().d(i0.l(j10)), b2.g().d(h.e(fH4))}, s1.v.e(-1766606150, true, new b(modifier6, x1Var3, j11, fH4, borderStroke4, f8, mVar3, z10, function0, function2), composerD, 54), composerD, h2.f19058i | 48);
                                if (d.P()) {
                                    d.X();
                                }
                                j9 = j10;
                                modifier3 = modifier6;
                                x1Var2 = x1Var3;
                                j8 = j11;
                                borderStroke2 = borderStroke4;
                                f7 = f8;
                                mVar2 = mVar3;
                                z9 = z10;
                            } else {
                                composerD.r();
                                modifier3 = modifier2;
                                z9 = z7;
                                x1Var2 = x1VarA;
                                j8 = jN;
                                j9 = j7;
                                borderStroke2 = borderStroke;
                                f7 = f6;
                                mVar2 = mVar;
                            }
                            d3VarF = composerD.F();
                            if (d3VarF != null) {
                                d3VarF.a(new Function2() { // from class: b1.x4
                                    public final Object invoke(Object obj, Object obj2) {
                                        return z4.f(function0, modifier3, z9, x1Var2, j8, j9, borderStroke2, f7, mVar2, function2, i6, i7, (Composer) obj, ((Integer) obj2).intValue());
                                    }
                                });
                            }
                        }
                        i13 |= 805306368;
                        if ((i13 & 306783379) != 306783378) {
                            z8 = true;
                        } else {
                            z8 = false;
                        }
                        if (composerD.g(z8, i13 & 1)) {
                            composerD.S();
                            if ((i6 & 1) != 0) {
                                if (i22 != 0) {
                                    modifier2 = Modifier.INSTANCE;
                                }
                                if (i9 != 0) {
                                    z7 = true;
                                }
                                if (i11 != 0) {
                                    x1VarA = q1.a();
                                }
                                if ((i7 & 16) != 0) {
                                    jN = s2.f9692a.a(composerD, 6).n();
                                    i13 &= -57345;
                                }
                                if ((i7 & 32) != 0) {
                                    jD = f0.d(jN, composerD, (i13 >> 12) & 14);
                                    i13 &= -458753;
                                } else {
                                    jD = j7;
                                }
                                if (i14 != 0) {
                                    borderStroke3 = null;
                                } else {
                                    borderStroke3 = borderStroke;
                                }
                                if (i16 != 0) {
                                    fH = h.h(0);
                                } else {
                                    fH = f6;
                                }
                                if (i18 != 0) {
                                    mVar3 = null;
                                } else {
                                    mVar3 = mVar;
                                }
                                borderStroke4 = borderStroke3;
                                f8 = fH;
                                z10 = z7;
                                x1Var3 = x1VarA;
                                j10 = jD;
                                j11 = jN;
                            } else {
                                if (i22 != 0) {
                                    modifier2 = Modifier.INSTANCE;
                                }
                                if (i9 != 0) {
                                    z7 = true;
                                }
                                if (i11 != 0) {
                                    x1VarA = q1.a();
                                }
                                if ((i7 & 16) != 0) {
                                    jN = s2.f9692a.a(composerD, 6).n();
                                    i13 &= -57345;
                                }
                                if ((i7 & 32) != 0) {
                                    jD = f0.d(jN, composerD, (i13 >> 12) & 14);
                                    i13 &= -458753;
                                } else {
                                    jD = j7;
                                }
                                if (i14 != 0) {
                                    borderStroke3 = null;
                                } else {
                                    borderStroke3 = borderStroke;
                                }
                                if (i16 != 0) {
                                    fH = h.h(0);
                                } else {
                                    fH = f6;
                                }
                                if (i18 != 0) {
                                    mVar3 = null;
                                } else {
                                    mVar3 = mVar;
                                }
                                borderStroke4 = borderStroke3;
                                f8 = fH;
                                z10 = z7;
                                x1Var3 = x1VarA;
                                j10 = jD;
                                j11 = jN;
                            }
                            composerD.J();
                            if (d.P()) {
                                d.Y(2141308794, i13, -1, "androidx.compose.material.Surface (Surface.kt:207)");
                            }
                            float fH5 = h.h(((h) composerD.p(b2.g())).getValue() + f8);
                            Modifier modifier7 = modifier2;
                            b0.d(new h2[]{m0.a().d(i0.l(j10)), b2.g().d(h.e(fH5))}, s1.v.e(-1766606150, true, new b(modifier7, x1Var3, j11, fH5, borderStroke4, f8, mVar3, z10, function0, function2), composerD, 54), composerD, h2.f19058i | 48);
                            if (d.P()) {
                                d.X();
                            }
                            j9 = j10;
                            modifier3 = modifier7;
                            x1Var2 = x1Var3;
                            j8 = j11;
                            borderStroke2 = borderStroke4;
                            f7 = f8;
                            mVar2 = mVar3;
                            z9 = z10;
                        } else {
                            composerD.r();
                            modifier3 = modifier2;
                            z9 = z7;
                            x1Var2 = x1VarA;
                            j8 = jN;
                            j9 = j7;
                            borderStroke2 = borderStroke;
                            f7 = f6;
                            mVar2 = mVar;
                        }
                        d3VarF = composerD.F();
                        if (d3VarF != null) {
                            d3VarF.a(new Function2() { // from class: b1.x4
                                public final Object invoke(Object obj, Object obj2) {
                                    return z4.f(function0, modifier3, z9, x1Var2, j8, j9, borderStroke2, f7, mVar2, function2, i6, i7, (Composer) obj, ((Integer) obj2).intValue());
                                }
                            });
                        }
                    }
                    i13 |= 12582912;
                    i18 = i7 & 256;
                    if (i18 != 0) {
                        if ((i6 & 100663296) == 0) {
                            if (composerD.changed(mVar)) {
                                i19 = 67108864;
                            } else {
                                i19 = 33554432;
                            }
                            i13 |= i19;
                        }
                        if ((i7 & 512) != 0) {
                            if ((i6 & 805306368) == 0) {
                                if (composerD.R(function2)) {
                                    i20 = 536870912;
                                } else {
                                    i20 = 268435456;
                                }
                                i13 |= i20;
                            }
                            if ((i13 & 306783379) != 306783378) {
                                z8 = true;
                            } else {
                                z8 = false;
                            }
                            if (composerD.g(z8, i13 & 1)) {
                                composerD.S();
                                if ((i6 & 1) != 0) {
                                    if (i22 != 0) {
                                        modifier2 = Modifier.INSTANCE;
                                    }
                                    if (i9 != 0) {
                                        z7 = true;
                                    }
                                    if (i11 != 0) {
                                        x1VarA = q1.a();
                                    }
                                    if ((i7 & 16) != 0) {
                                        jN = s2.f9692a.a(composerD, 6).n();
                                        i13 &= -57345;
                                    }
                                    if ((i7 & 32) != 0) {
                                        jD = f0.d(jN, composerD, (i13 >> 12) & 14);
                                        i13 &= -458753;
                                    } else {
                                        jD = j7;
                                    }
                                    if (i14 != 0) {
                                        borderStroke3 = null;
                                    } else {
                                        borderStroke3 = borderStroke;
                                    }
                                    if (i16 != 0) {
                                        fH = h.h(0);
                                    } else {
                                        fH = f6;
                                    }
                                    if (i18 != 0) {
                                        mVar3 = null;
                                    } else {
                                        mVar3 = mVar;
                                    }
                                    borderStroke4 = borderStroke3;
                                    f8 = fH;
                                    z10 = z7;
                                    x1Var3 = x1VarA;
                                    j10 = jD;
                                    j11 = jN;
                                } else {
                                    if (i22 != 0) {
                                        modifier2 = Modifier.INSTANCE;
                                    }
                                    if (i9 != 0) {
                                        z7 = true;
                                    }
                                    if (i11 != 0) {
                                        x1VarA = q1.a();
                                    }
                                    if ((i7 & 16) != 0) {
                                        jN = s2.f9692a.a(composerD, 6).n();
                                        i13 &= -57345;
                                    }
                                    if ((i7 & 32) != 0) {
                                        jD = f0.d(jN, composerD, (i13 >> 12) & 14);
                                        i13 &= -458753;
                                    } else {
                                        jD = j7;
                                    }
                                    if (i14 != 0) {
                                        borderStroke3 = null;
                                    } else {
                                        borderStroke3 = borderStroke;
                                    }
                                    if (i16 != 0) {
                                        fH = h.h(0);
                                    } else {
                                        fH = f6;
                                    }
                                    if (i18 != 0) {
                                        mVar3 = null;
                                    } else {
                                        mVar3 = mVar;
                                    }
                                    borderStroke4 = borderStroke3;
                                    f8 = fH;
                                    z10 = z7;
                                    x1Var3 = x1VarA;
                                    j10 = jD;
                                    j11 = jN;
                                }
                                composerD.J();
                                if (d.P()) {
                                    d.Y(2141308794, i13, -1, "androidx.compose.material.Surface (Surface.kt:207)");
                                }
                                float fH6 = h.h(((h) composerD.p(b2.g())).getValue() + f8);
                                Modifier modifier8 = modifier2;
                                b0.d(new h2[]{m0.a().d(i0.l(j10)), b2.g().d(h.e(fH6))}, s1.v.e(-1766606150, true, new b(modifier8, x1Var3, j11, fH6, borderStroke4, f8, mVar3, z10, function0, function2), composerD, 54), composerD, h2.f19058i | 48);
                                if (d.P()) {
                                    d.X();
                                }
                                j9 = j10;
                                modifier3 = modifier8;
                                x1Var2 = x1Var3;
                                j8 = j11;
                                borderStroke2 = borderStroke4;
                                f7 = f8;
                                mVar2 = mVar3;
                                z9 = z10;
                            } else {
                                composerD.r();
                                modifier3 = modifier2;
                                z9 = z7;
                                x1Var2 = x1VarA;
                                j8 = jN;
                                j9 = j7;
                                borderStroke2 = borderStroke;
                                f7 = f6;
                                mVar2 = mVar;
                            }
                            d3VarF = composerD.F();
                            if (d3VarF != null) {
                                d3VarF.a(new Function2() { // from class: b1.x4
                                    public final Object invoke(Object obj, Object obj2) {
                                        return z4.f(function0, modifier3, z9, x1Var2, j8, j9, borderStroke2, f7, mVar2, function2, i6, i7, (Composer) obj, ((Integer) obj2).intValue());
                                    }
                                });
                            }
                        }
                        i13 |= 805306368;
                        if ((i13 & 306783379) != 306783378) {
                            z8 = true;
                        } else {
                            z8 = false;
                        }
                        if (composerD.g(z8, i13 & 1)) {
                            composerD.S();
                            if ((i6 & 1) != 0) {
                                if (i22 != 0) {
                                    modifier2 = Modifier.INSTANCE;
                                }
                                if (i9 != 0) {
                                    z7 = true;
                                }
                                if (i11 != 0) {
                                    x1VarA = q1.a();
                                }
                                if ((i7 & 16) != 0) {
                                    jN = s2.f9692a.a(composerD, 6).n();
                                    i13 &= -57345;
                                }
                                if ((i7 & 32) != 0) {
                                    jD = f0.d(jN, composerD, (i13 >> 12) & 14);
                                    i13 &= -458753;
                                } else {
                                    jD = j7;
                                }
                                if (i14 != 0) {
                                    borderStroke3 = null;
                                } else {
                                    borderStroke3 = borderStroke;
                                }
                                if (i16 != 0) {
                                    fH = h.h(0);
                                } else {
                                    fH = f6;
                                }
                                if (i18 != 0) {
                                    mVar3 = null;
                                } else {
                                    mVar3 = mVar;
                                }
                                borderStroke4 = borderStroke3;
                                f8 = fH;
                                z10 = z7;
                                x1Var3 = x1VarA;
                                j10 = jD;
                                j11 = jN;
                            } else {
                                if (i22 != 0) {
                                    modifier2 = Modifier.INSTANCE;
                                }
                                if (i9 != 0) {
                                    z7 = true;
                                }
                                if (i11 != 0) {
                                    x1VarA = q1.a();
                                }
                                if ((i7 & 16) != 0) {
                                    jN = s2.f9692a.a(composerD, 6).n();
                                    i13 &= -57345;
                                }
                                if ((i7 & 32) != 0) {
                                    jD = f0.d(jN, composerD, (i13 >> 12) & 14);
                                    i13 &= -458753;
                                } else {
                                    jD = j7;
                                }
                                if (i14 != 0) {
                                    borderStroke3 = null;
                                } else {
                                    borderStroke3 = borderStroke;
                                }
                                if (i16 != 0) {
                                    fH = h.h(0);
                                } else {
                                    fH = f6;
                                }
                                if (i18 != 0) {
                                    mVar3 = null;
                                } else {
                                    mVar3 = mVar;
                                }
                                borderStroke4 = borderStroke3;
                                f8 = fH;
                                z10 = z7;
                                x1Var3 = x1VarA;
                                j10 = jD;
                                j11 = jN;
                            }
                            composerD.J();
                            if (d.P()) {
                                d.Y(2141308794, i13, -1, "androidx.compose.material.Surface (Surface.kt:207)");
                            }
                            float fH7 = h.h(((h) composerD.p(b2.g())).getValue() + f8);
                            Modifier modifier9 = modifier2;
                            b0.d(new h2[]{m0.a().d(i0.l(j10)), b2.g().d(h.e(fH7))}, s1.v.e(-1766606150, true, new b(modifier9, x1Var3, j11, fH7, borderStroke4, f8, mVar3, z10, function0, function2), composerD, 54), composerD, h2.f19058i | 48);
                            if (d.P()) {
                                d.X();
                            }
                            j9 = j10;
                            modifier3 = modifier9;
                            x1Var2 = x1Var3;
                            j8 = j11;
                            borderStroke2 = borderStroke4;
                            f7 = f8;
                            mVar2 = mVar3;
                            z9 = z10;
                        } else {
                            composerD.r();
                            modifier3 = modifier2;
                            z9 = z7;
                            x1Var2 = x1VarA;
                            j8 = jN;
                            j9 = j7;
                            borderStroke2 = borderStroke;
                            f7 = f6;
                            mVar2 = mVar;
                        }
                        d3VarF = composerD.F();
                        if (d3VarF != null) {
                            d3VarF.a(new Function2() { // from class: b1.x4
                                public final Object invoke(Object obj, Object obj2) {
                                    return z4.f(function0, modifier3, z9, x1Var2, j8, j9, borderStroke2, f7, mVar2, function2, i6, i7, (Composer) obj, ((Integer) obj2).intValue());
                                }
                            });
                        }
                    }
                    i13 |= 100663296;
                    if ((i7 & 512) != 0) {
                        if ((i6 & 805306368) == 0) {
                            if (composerD.R(function2)) {
                                i20 = 536870912;
                            } else {
                                i20 = 268435456;
                            }
                            i13 |= i20;
                        }
                        if ((i13 & 306783379) != 306783378) {
                            z8 = true;
                        } else {
                            z8 = false;
                        }
                        if (composerD.g(z8, i13 & 1)) {
                            composerD.S();
                            if ((i6 & 1) != 0) {
                                if (i22 != 0) {
                                    modifier2 = Modifier.INSTANCE;
                                }
                                if (i9 != 0) {
                                    z7 = true;
                                }
                                if (i11 != 0) {
                                    x1VarA = q1.a();
                                }
                                if ((i7 & 16) != 0) {
                                    jN = s2.f9692a.a(composerD, 6).n();
                                    i13 &= -57345;
                                }
                                if ((i7 & 32) != 0) {
                                    jD = f0.d(jN, composerD, (i13 >> 12) & 14);
                                    i13 &= -458753;
                                } else {
                                    jD = j7;
                                }
                                if (i14 != 0) {
                                    borderStroke3 = null;
                                } else {
                                    borderStroke3 = borderStroke;
                                }
                                if (i16 != 0) {
                                    fH = h.h(0);
                                } else {
                                    fH = f6;
                                }
                                if (i18 != 0) {
                                    mVar3 = null;
                                } else {
                                    mVar3 = mVar;
                                }
                                borderStroke4 = borderStroke3;
                                f8 = fH;
                                z10 = z7;
                                x1Var3 = x1VarA;
                                j10 = jD;
                                j11 = jN;
                            } else {
                                if (i22 != 0) {
                                    modifier2 = Modifier.INSTANCE;
                                }
                                if (i9 != 0) {
                                    z7 = true;
                                }
                                if (i11 != 0) {
                                    x1VarA = q1.a();
                                }
                                if ((i7 & 16) != 0) {
                                    jN = s2.f9692a.a(composerD, 6).n();
                                    i13 &= -57345;
                                }
                                if ((i7 & 32) != 0) {
                                    jD = f0.d(jN, composerD, (i13 >> 12) & 14);
                                    i13 &= -458753;
                                } else {
                                    jD = j7;
                                }
                                if (i14 != 0) {
                                    borderStroke3 = null;
                                } else {
                                    borderStroke3 = borderStroke;
                                }
                                if (i16 != 0) {
                                    fH = h.h(0);
                                } else {
                                    fH = f6;
                                }
                                if (i18 != 0) {
                                    mVar3 = null;
                                } else {
                                    mVar3 = mVar;
                                }
                                borderStroke4 = borderStroke3;
                                f8 = fH;
                                z10 = z7;
                                x1Var3 = x1VarA;
                                j10 = jD;
                                j11 = jN;
                            }
                            composerD.J();
                            if (d.P()) {
                                d.Y(2141308794, i13, -1, "androidx.compose.material.Surface (Surface.kt:207)");
                            }
                            float fH8 = h.h(((h) composerD.p(b2.g())).getValue() + f8);
                            Modifier modifier10 = modifier2;
                            b0.d(new h2[]{m0.a().d(i0.l(j10)), b2.g().d(h.e(fH8))}, s1.v.e(-1766606150, true, new b(modifier10, x1Var3, j11, fH8, borderStroke4, f8, mVar3, z10, function0, function2), composerD, 54), composerD, h2.f19058i | 48);
                            if (d.P()) {
                                d.X();
                            }
                            j9 = j10;
                            modifier3 = modifier10;
                            x1Var2 = x1Var3;
                            j8 = j11;
                            borderStroke2 = borderStroke4;
                            f7 = f8;
                            mVar2 = mVar3;
                            z9 = z10;
                        } else {
                            composerD.r();
                            modifier3 = modifier2;
                            z9 = z7;
                            x1Var2 = x1VarA;
                            j8 = jN;
                            j9 = j7;
                            borderStroke2 = borderStroke;
                            f7 = f6;
                            mVar2 = mVar;
                        }
                        d3VarF = composerD.F();
                        if (d3VarF != null) {
                            d3VarF.a(new Function2() { // from class: b1.x4
                                public final Object invoke(Object obj, Object obj2) {
                                    return z4.f(function0, modifier3, z9, x1Var2, j8, j9, borderStroke2, f7, mVar2, function2, i6, i7, (Composer) obj, ((Integer) obj2).intValue());
                                }
                            });
                        }
                    }
                    i13 |= 805306368;
                    if ((i13 & 306783379) != 306783378) {
                        z8 = true;
                    } else {
                        z8 = false;
                    }
                    if (composerD.g(z8, i13 & 1)) {
                        composerD.S();
                        if ((i6 & 1) != 0) {
                            if (i22 != 0) {
                                modifier2 = Modifier.INSTANCE;
                            }
                            if (i9 != 0) {
                                z7 = true;
                            }
                            if (i11 != 0) {
                                x1VarA = q1.a();
                            }
                            if ((i7 & 16) != 0) {
                                jN = s2.f9692a.a(composerD, 6).n();
                                i13 &= -57345;
                            }
                            if ((i7 & 32) != 0) {
                                jD = f0.d(jN, composerD, (i13 >> 12) & 14);
                                i13 &= -458753;
                            } else {
                                jD = j7;
                            }
                            if (i14 != 0) {
                                borderStroke3 = null;
                            } else {
                                borderStroke3 = borderStroke;
                            }
                            if (i16 != 0) {
                                fH = h.h(0);
                            } else {
                                fH = f6;
                            }
                            if (i18 != 0) {
                                mVar3 = null;
                            } else {
                                mVar3 = mVar;
                            }
                            borderStroke4 = borderStroke3;
                            f8 = fH;
                            z10 = z7;
                            x1Var3 = x1VarA;
                            j10 = jD;
                            j11 = jN;
                        } else {
                            if (i22 != 0) {
                                modifier2 = Modifier.INSTANCE;
                            }
                            if (i9 != 0) {
                                z7 = true;
                            }
                            if (i11 != 0) {
                                x1VarA = q1.a();
                            }
                            if ((i7 & 16) != 0) {
                                jN = s2.f9692a.a(composerD, 6).n();
                                i13 &= -57345;
                            }
                            if ((i7 & 32) != 0) {
                                jD = f0.d(jN, composerD, (i13 >> 12) & 14);
                                i13 &= -458753;
                            } else {
                                jD = j7;
                            }
                            if (i14 != 0) {
                                borderStroke3 = null;
                            } else {
                                borderStroke3 = borderStroke;
                            }
                            if (i16 != 0) {
                                fH = h.h(0);
                            } else {
                                fH = f6;
                            }
                            if (i18 != 0) {
                                mVar3 = null;
                            } else {
                                mVar3 = mVar;
                            }
                            borderStroke4 = borderStroke3;
                            f8 = fH;
                            z10 = z7;
                            x1Var3 = x1VarA;
                            j10 = jD;
                            j11 = jN;
                        }
                        composerD.J();
                        if (d.P()) {
                            d.Y(2141308794, i13, -1, "androidx.compose.material.Surface (Surface.kt:207)");
                        }
                        float fH9 = h.h(((h) composerD.p(b2.g())).getValue() + f8);
                        Modifier modifier11 = modifier2;
                        b0.d(new h2[]{m0.a().d(i0.l(j10)), b2.g().d(h.e(fH9))}, s1.v.e(-1766606150, true, new b(modifier11, x1Var3, j11, fH9, borderStroke4, f8, mVar3, z10, function0, function2), composerD, 54), composerD, h2.f19058i | 48);
                        if (d.P()) {
                            d.X();
                        }
                        j9 = j10;
                        modifier3 = modifier11;
                        x1Var2 = x1Var3;
                        j8 = j11;
                        borderStroke2 = borderStroke4;
                        f7 = f8;
                        mVar2 = mVar3;
                        z9 = z10;
                    } else {
                        composerD.r();
                        modifier3 = modifier2;
                        z9 = z7;
                        x1Var2 = x1VarA;
                        j8 = jN;
                        j9 = j7;
                        borderStroke2 = borderStroke;
                        f7 = f6;
                        mVar2 = mVar;
                    }
                    d3VarF = composerD.F();
                    if (d3VarF != null) {
                        d3VarF.a(new Function2() { // from class: b1.x4
                            public final Object invoke(Object obj, Object obj2) {
                                return z4.f(function0, modifier3, z9, x1Var2, j8, j9, borderStroke2, f7, mVar2, function2, i6, i7, (Composer) obj, ((Integer) obj2).intValue());
                            }
                        });
                    }
                }
                i8 |= 3072;
                x1VarA = x1Var;
                if ((i6 & 24576) == 0) {
                    if ((i7 & 16) == 0) {
                        jN = j6;
                        if (composerD.A(jN)) {
                        }
                        i8 |= i23;
                    } else {
                        jN = j6;
                    }
                    i8 |= i23;
                } else {
                    jN = j6;
                }
                if ((196608 & i6) == 0) {
                    int i25 = i8;
                    if ((i7 & 32) == 0) {
                        i21 = 65536;
                    } else {
                        i21 = 65536;
                    }
                    i13 = i25 | i21;
                } else {
                    i13 = i8;
                }
                i14 = i7 & 64;
                if (i14 != 0) {
                    i13 |= 1572864;
                } else if ((i6 & 1572864) == 0) {
                    if (composerD.changed(borderStroke)) {
                        i15 = 1048576;
                    } else {
                        i15 = 524288;
                    }
                    i13 |= i15;
                }
                i16 = i7 & 128;
                if (i16 != 0) {
                    if ((i6 & 12582912) == 0) {
                        if (composerD.x(f6)) {
                            i17 = 8388608;
                        } else {
                            i17 = 4194304;
                        }
                        i13 |= i17;
                    }
                    i18 = i7 & 256;
                    if (i18 != 0) {
                        if ((i6 & 100663296) == 0) {
                            if (composerD.changed(mVar)) {
                                i19 = 67108864;
                            } else {
                                i19 = 33554432;
                            }
                            i13 |= i19;
                        }
                        if ((i7 & 512) != 0) {
                            if ((i6 & 805306368) == 0) {
                                if (composerD.R(function2)) {
                                    i20 = 536870912;
                                } else {
                                    i20 = 268435456;
                                }
                                i13 |= i20;
                            }
                            if ((i13 & 306783379) != 306783378) {
                                z8 = true;
                            } else {
                                z8 = false;
                            }
                            if (composerD.g(z8, i13 & 1)) {
                                composerD.S();
                                if ((i6 & 1) != 0) {
                                    if (i22 != 0) {
                                        modifier2 = Modifier.INSTANCE;
                                    }
                                    if (i9 != 0) {
                                        z7 = true;
                                    }
                                    if (i11 != 0) {
                                        x1VarA = q1.a();
                                    }
                                    if ((i7 & 16) != 0) {
                                        jN = s2.f9692a.a(composerD, 6).n();
                                        i13 &= -57345;
                                    }
                                    if ((i7 & 32) != 0) {
                                        jD = f0.d(jN, composerD, (i13 >> 12) & 14);
                                        i13 &= -458753;
                                    } else {
                                        jD = j7;
                                    }
                                    if (i14 != 0) {
                                        borderStroke3 = null;
                                    } else {
                                        borderStroke3 = borderStroke;
                                    }
                                    if (i16 != 0) {
                                        fH = h.h(0);
                                    } else {
                                        fH = f6;
                                    }
                                    if (i18 != 0) {
                                        mVar3 = null;
                                    } else {
                                        mVar3 = mVar;
                                    }
                                    borderStroke4 = borderStroke3;
                                    f8 = fH;
                                    z10 = z7;
                                    x1Var3 = x1VarA;
                                    j10 = jD;
                                    j11 = jN;
                                } else {
                                    if (i22 != 0) {
                                        modifier2 = Modifier.INSTANCE;
                                    }
                                    if (i9 != 0) {
                                        z7 = true;
                                    }
                                    if (i11 != 0) {
                                        x1VarA = q1.a();
                                    }
                                    if ((i7 & 16) != 0) {
                                        jN = s2.f9692a.a(composerD, 6).n();
                                        i13 &= -57345;
                                    }
                                    if ((i7 & 32) != 0) {
                                        jD = f0.d(jN, composerD, (i13 >> 12) & 14);
                                        i13 &= -458753;
                                    } else {
                                        jD = j7;
                                    }
                                    if (i14 != 0) {
                                        borderStroke3 = null;
                                    } else {
                                        borderStroke3 = borderStroke;
                                    }
                                    if (i16 != 0) {
                                        fH = h.h(0);
                                    } else {
                                        fH = f6;
                                    }
                                    if (i18 != 0) {
                                        mVar3 = null;
                                    } else {
                                        mVar3 = mVar;
                                    }
                                    borderStroke4 = borderStroke3;
                                    f8 = fH;
                                    z10 = z7;
                                    x1Var3 = x1VarA;
                                    j10 = jD;
                                    j11 = jN;
                                }
                                composerD.J();
                                if (d.P()) {
                                    d.Y(2141308794, i13, -1, "androidx.compose.material.Surface (Surface.kt:207)");
                                }
                                float fH10 = h.h(((h) composerD.p(b2.g())).getValue() + f8);
                                Modifier modifier12 = modifier2;
                                b0.d(new h2[]{m0.a().d(i0.l(j10)), b2.g().d(h.e(fH10))}, s1.v.e(-1766606150, true, new b(modifier12, x1Var3, j11, fH10, borderStroke4, f8, mVar3, z10, function0, function2), composerD, 54), composerD, h2.f19058i | 48);
                                if (d.P()) {
                                    d.X();
                                }
                                j9 = j10;
                                modifier3 = modifier12;
                                x1Var2 = x1Var3;
                                j8 = j11;
                                borderStroke2 = borderStroke4;
                                f7 = f8;
                                mVar2 = mVar3;
                                z9 = z10;
                            } else {
                                composerD.r();
                                modifier3 = modifier2;
                                z9 = z7;
                                x1Var2 = x1VarA;
                                j8 = jN;
                                j9 = j7;
                                borderStroke2 = borderStroke;
                                f7 = f6;
                                mVar2 = mVar;
                            }
                            d3VarF = composerD.F();
                            if (d3VarF != null) {
                                d3VarF.a(new Function2() { // from class: b1.x4
                                    public final Object invoke(Object obj, Object obj2) {
                                        return z4.f(function0, modifier3, z9, x1Var2, j8, j9, borderStroke2, f7, mVar2, function2, i6, i7, (Composer) obj, ((Integer) obj2).intValue());
                                    }
                                });
                            }
                        }
                        i13 |= 805306368;
                        if ((i13 & 306783379) != 306783378) {
                            z8 = true;
                        } else {
                            z8 = false;
                        }
                        if (composerD.g(z8, i13 & 1)) {
                            composerD.S();
                            if ((i6 & 1) != 0) {
                                if (i22 != 0) {
                                    modifier2 = Modifier.INSTANCE;
                                }
                                if (i9 != 0) {
                                    z7 = true;
                                }
                                if (i11 != 0) {
                                    x1VarA = q1.a();
                                }
                                if ((i7 & 16) != 0) {
                                    jN = s2.f9692a.a(composerD, 6).n();
                                    i13 &= -57345;
                                }
                                if ((i7 & 32) != 0) {
                                    jD = f0.d(jN, composerD, (i13 >> 12) & 14);
                                    i13 &= -458753;
                                } else {
                                    jD = j7;
                                }
                                if (i14 != 0) {
                                    borderStroke3 = null;
                                } else {
                                    borderStroke3 = borderStroke;
                                }
                                if (i16 != 0) {
                                    fH = h.h(0);
                                } else {
                                    fH = f6;
                                }
                                if (i18 != 0) {
                                    mVar3 = null;
                                } else {
                                    mVar3 = mVar;
                                }
                                borderStroke4 = borderStroke3;
                                f8 = fH;
                                z10 = z7;
                                x1Var3 = x1VarA;
                                j10 = jD;
                                j11 = jN;
                            } else {
                                if (i22 != 0) {
                                    modifier2 = Modifier.INSTANCE;
                                }
                                if (i9 != 0) {
                                    z7 = true;
                                }
                                if (i11 != 0) {
                                    x1VarA = q1.a();
                                }
                                if ((i7 & 16) != 0) {
                                    jN = s2.f9692a.a(composerD, 6).n();
                                    i13 &= -57345;
                                }
                                if ((i7 & 32) != 0) {
                                    jD = f0.d(jN, composerD, (i13 >> 12) & 14);
                                    i13 &= -458753;
                                } else {
                                    jD = j7;
                                }
                                if (i14 != 0) {
                                    borderStroke3 = null;
                                } else {
                                    borderStroke3 = borderStroke;
                                }
                                if (i16 != 0) {
                                    fH = h.h(0);
                                } else {
                                    fH = f6;
                                }
                                if (i18 != 0) {
                                    mVar3 = null;
                                } else {
                                    mVar3 = mVar;
                                }
                                borderStroke4 = borderStroke3;
                                f8 = fH;
                                z10 = z7;
                                x1Var3 = x1VarA;
                                j10 = jD;
                                j11 = jN;
                            }
                            composerD.J();
                            if (d.P()) {
                                d.Y(2141308794, i13, -1, "androidx.compose.material.Surface (Surface.kt:207)");
                            }
                            float fH11 = h.h(((h) composerD.p(b2.g())).getValue() + f8);
                            Modifier modifier13 = modifier2;
                            b0.d(new h2[]{m0.a().d(i0.l(j10)), b2.g().d(h.e(fH11))}, s1.v.e(-1766606150, true, new b(modifier13, x1Var3, j11, fH11, borderStroke4, f8, mVar3, z10, function0, function2), composerD, 54), composerD, h2.f19058i | 48);
                            if (d.P()) {
                                d.X();
                            }
                            j9 = j10;
                            modifier3 = modifier13;
                            x1Var2 = x1Var3;
                            j8 = j11;
                            borderStroke2 = borderStroke4;
                            f7 = f8;
                            mVar2 = mVar3;
                            z9 = z10;
                        } else {
                            composerD.r();
                            modifier3 = modifier2;
                            z9 = z7;
                            x1Var2 = x1VarA;
                            j8 = jN;
                            j9 = j7;
                            borderStroke2 = borderStroke;
                            f7 = f6;
                            mVar2 = mVar;
                        }
                        d3VarF = composerD.F();
                        if (d3VarF != null) {
                            d3VarF.a(new Function2() { // from class: b1.x4
                                public final Object invoke(Object obj, Object obj2) {
                                    return z4.f(function0, modifier3, z9, x1Var2, j8, j9, borderStroke2, f7, mVar2, function2, i6, i7, (Composer) obj, ((Integer) obj2).intValue());
                                }
                            });
                        }
                    }
                    i13 |= 100663296;
                    if ((i7 & 512) != 0) {
                        if ((i6 & 805306368) == 0) {
                            if (composerD.R(function2)) {
                                i20 = 536870912;
                            } else {
                                i20 = 268435456;
                            }
                            i13 |= i20;
                        }
                        if ((i13 & 306783379) != 306783378) {
                            z8 = true;
                        } else {
                            z8 = false;
                        }
                        if (composerD.g(z8, i13 & 1)) {
                            composerD.S();
                            if ((i6 & 1) != 0) {
                                if (i22 != 0) {
                                    modifier2 = Modifier.INSTANCE;
                                }
                                if (i9 != 0) {
                                    z7 = true;
                                }
                                if (i11 != 0) {
                                    x1VarA = q1.a();
                                }
                                if ((i7 & 16) != 0) {
                                    jN = s2.f9692a.a(composerD, 6).n();
                                    i13 &= -57345;
                                }
                                if ((i7 & 32) != 0) {
                                    jD = f0.d(jN, composerD, (i13 >> 12) & 14);
                                    i13 &= -458753;
                                } else {
                                    jD = j7;
                                }
                                if (i14 != 0) {
                                    borderStroke3 = null;
                                } else {
                                    borderStroke3 = borderStroke;
                                }
                                if (i16 != 0) {
                                    fH = h.h(0);
                                } else {
                                    fH = f6;
                                }
                                if (i18 != 0) {
                                    mVar3 = null;
                                } else {
                                    mVar3 = mVar;
                                }
                                borderStroke4 = borderStroke3;
                                f8 = fH;
                                z10 = z7;
                                x1Var3 = x1VarA;
                                j10 = jD;
                                j11 = jN;
                            } else {
                                if (i22 != 0) {
                                    modifier2 = Modifier.INSTANCE;
                                }
                                if (i9 != 0) {
                                    z7 = true;
                                }
                                if (i11 != 0) {
                                    x1VarA = q1.a();
                                }
                                if ((i7 & 16) != 0) {
                                    jN = s2.f9692a.a(composerD, 6).n();
                                    i13 &= -57345;
                                }
                                if ((i7 & 32) != 0) {
                                    jD = f0.d(jN, composerD, (i13 >> 12) & 14);
                                    i13 &= -458753;
                                } else {
                                    jD = j7;
                                }
                                if (i14 != 0) {
                                    borderStroke3 = null;
                                } else {
                                    borderStroke3 = borderStroke;
                                }
                                if (i16 != 0) {
                                    fH = h.h(0);
                                } else {
                                    fH = f6;
                                }
                                if (i18 != 0) {
                                    mVar3 = null;
                                } else {
                                    mVar3 = mVar;
                                }
                                borderStroke4 = borderStroke3;
                                f8 = fH;
                                z10 = z7;
                                x1Var3 = x1VarA;
                                j10 = jD;
                                j11 = jN;
                            }
                            composerD.J();
                            if (d.P()) {
                                d.Y(2141308794, i13, -1, "androidx.compose.material.Surface (Surface.kt:207)");
                            }
                            float fH12 = h.h(((h) composerD.p(b2.g())).getValue() + f8);
                            Modifier modifier14 = modifier2;
                            b0.d(new h2[]{m0.a().d(i0.l(j10)), b2.g().d(h.e(fH12))}, s1.v.e(-1766606150, true, new b(modifier14, x1Var3, j11, fH12, borderStroke4, f8, mVar3, z10, function0, function2), composerD, 54), composerD, h2.f19058i | 48);
                            if (d.P()) {
                                d.X();
                            }
                            j9 = j10;
                            modifier3 = modifier14;
                            x1Var2 = x1Var3;
                            j8 = j11;
                            borderStroke2 = borderStroke4;
                            f7 = f8;
                            mVar2 = mVar3;
                            z9 = z10;
                        } else {
                            composerD.r();
                            modifier3 = modifier2;
                            z9 = z7;
                            x1Var2 = x1VarA;
                            j8 = jN;
                            j9 = j7;
                            borderStroke2 = borderStroke;
                            f7 = f6;
                            mVar2 = mVar;
                        }
                        d3VarF = composerD.F();
                        if (d3VarF != null) {
                            d3VarF.a(new Function2() { // from class: b1.x4
                                public final Object invoke(Object obj, Object obj2) {
                                    return z4.f(function0, modifier3, z9, x1Var2, j8, j9, borderStroke2, f7, mVar2, function2, i6, i7, (Composer) obj, ((Integer) obj2).intValue());
                                }
                            });
                        }
                    }
                    i13 |= 805306368;
                    if ((i13 & 306783379) != 306783378) {
                        z8 = true;
                    } else {
                        z8 = false;
                    }
                    if (composerD.g(z8, i13 & 1)) {
                        composerD.S();
                        if ((i6 & 1) != 0) {
                            if (i22 != 0) {
                                modifier2 = Modifier.INSTANCE;
                            }
                            if (i9 != 0) {
                                z7 = true;
                            }
                            if (i11 != 0) {
                                x1VarA = q1.a();
                            }
                            if ((i7 & 16) != 0) {
                                jN = s2.f9692a.a(composerD, 6).n();
                                i13 &= -57345;
                            }
                            if ((i7 & 32) != 0) {
                                jD = f0.d(jN, composerD, (i13 >> 12) & 14);
                                i13 &= -458753;
                            } else {
                                jD = j7;
                            }
                            if (i14 != 0) {
                                borderStroke3 = null;
                            } else {
                                borderStroke3 = borderStroke;
                            }
                            if (i16 != 0) {
                                fH = h.h(0);
                            } else {
                                fH = f6;
                            }
                            if (i18 != 0) {
                                mVar3 = null;
                            } else {
                                mVar3 = mVar;
                            }
                            borderStroke4 = borderStroke3;
                            f8 = fH;
                            z10 = z7;
                            x1Var3 = x1VarA;
                            j10 = jD;
                            j11 = jN;
                        } else {
                            if (i22 != 0) {
                                modifier2 = Modifier.INSTANCE;
                            }
                            if (i9 != 0) {
                                z7 = true;
                            }
                            if (i11 != 0) {
                                x1VarA = q1.a();
                            }
                            if ((i7 & 16) != 0) {
                                jN = s2.f9692a.a(composerD, 6).n();
                                i13 &= -57345;
                            }
                            if ((i7 & 32) != 0) {
                                jD = f0.d(jN, composerD, (i13 >> 12) & 14);
                                i13 &= -458753;
                            } else {
                                jD = j7;
                            }
                            if (i14 != 0) {
                                borderStroke3 = null;
                            } else {
                                borderStroke3 = borderStroke;
                            }
                            if (i16 != 0) {
                                fH = h.h(0);
                            } else {
                                fH = f6;
                            }
                            if (i18 != 0) {
                                mVar3 = null;
                            } else {
                                mVar3 = mVar;
                            }
                            borderStroke4 = borderStroke3;
                            f8 = fH;
                            z10 = z7;
                            x1Var3 = x1VarA;
                            j10 = jD;
                            j11 = jN;
                        }
                        composerD.J();
                        if (d.P()) {
                            d.Y(2141308794, i13, -1, "androidx.compose.material.Surface (Surface.kt:207)");
                        }
                        float fH13 = h.h(((h) composerD.p(b2.g())).getValue() + f8);
                        Modifier modifier15 = modifier2;
                        b0.d(new h2[]{m0.a().d(i0.l(j10)), b2.g().d(h.e(fH13))}, s1.v.e(-1766606150, true, new b(modifier15, x1Var3, j11, fH13, borderStroke4, f8, mVar3, z10, function0, function2), composerD, 54), composerD, h2.f19058i | 48);
                        if (d.P()) {
                            d.X();
                        }
                        j9 = j10;
                        modifier3 = modifier15;
                        x1Var2 = x1Var3;
                        j8 = j11;
                        borderStroke2 = borderStroke4;
                        f7 = f8;
                        mVar2 = mVar3;
                        z9 = z10;
                    } else {
                        composerD.r();
                        modifier3 = modifier2;
                        z9 = z7;
                        x1Var2 = x1VarA;
                        j8 = jN;
                        j9 = j7;
                        borderStroke2 = borderStroke;
                        f7 = f6;
                        mVar2 = mVar;
                    }
                    d3VarF = composerD.F();
                    if (d3VarF != null) {
                        d3VarF.a(new Function2() { // from class: b1.x4
                            public final Object invoke(Object obj, Object obj2) {
                                return z4.f(function0, modifier3, z9, x1Var2, j8, j9, borderStroke2, f7, mVar2, function2, i6, i7, (Composer) obj, ((Integer) obj2).intValue());
                            }
                        });
                    }
                }
                i13 |= 12582912;
                i18 = i7 & 256;
                if (i18 != 0) {
                    if ((i6 & 100663296) == 0) {
                        if (composerD.changed(mVar)) {
                            i19 = 67108864;
                        } else {
                            i19 = 33554432;
                        }
                        i13 |= i19;
                    }
                    if ((i7 & 512) != 0) {
                        if ((i6 & 805306368) == 0) {
                            if (composerD.R(function2)) {
                                i20 = 536870912;
                            } else {
                                i20 = 268435456;
                            }
                            i13 |= i20;
                        }
                        if ((i13 & 306783379) != 306783378) {
                            z8 = true;
                        } else {
                            z8 = false;
                        }
                        if (composerD.g(z8, i13 & 1)) {
                            composerD.S();
                            if ((i6 & 1) != 0) {
                                if (i22 != 0) {
                                    modifier2 = Modifier.INSTANCE;
                                }
                                if (i9 != 0) {
                                    z7 = true;
                                }
                                if (i11 != 0) {
                                    x1VarA = q1.a();
                                }
                                if ((i7 & 16) != 0) {
                                    jN = s2.f9692a.a(composerD, 6).n();
                                    i13 &= -57345;
                                }
                                if ((i7 & 32) != 0) {
                                    jD = f0.d(jN, composerD, (i13 >> 12) & 14);
                                    i13 &= -458753;
                                } else {
                                    jD = j7;
                                }
                                if (i14 != 0) {
                                    borderStroke3 = null;
                                } else {
                                    borderStroke3 = borderStroke;
                                }
                                if (i16 != 0) {
                                    fH = h.h(0);
                                } else {
                                    fH = f6;
                                }
                                if (i18 != 0) {
                                    mVar3 = null;
                                } else {
                                    mVar3 = mVar;
                                }
                                borderStroke4 = borderStroke3;
                                f8 = fH;
                                z10 = z7;
                                x1Var3 = x1VarA;
                                j10 = jD;
                                j11 = jN;
                            } else {
                                if (i22 != 0) {
                                    modifier2 = Modifier.INSTANCE;
                                }
                                if (i9 != 0) {
                                    z7 = true;
                                }
                                if (i11 != 0) {
                                    x1VarA = q1.a();
                                }
                                if ((i7 & 16) != 0) {
                                    jN = s2.f9692a.a(composerD, 6).n();
                                    i13 &= -57345;
                                }
                                if ((i7 & 32) != 0) {
                                    jD = f0.d(jN, composerD, (i13 >> 12) & 14);
                                    i13 &= -458753;
                                } else {
                                    jD = j7;
                                }
                                if (i14 != 0) {
                                    borderStroke3 = null;
                                } else {
                                    borderStroke3 = borderStroke;
                                }
                                if (i16 != 0) {
                                    fH = h.h(0);
                                } else {
                                    fH = f6;
                                }
                                if (i18 != 0) {
                                    mVar3 = null;
                                } else {
                                    mVar3 = mVar;
                                }
                                borderStroke4 = borderStroke3;
                                f8 = fH;
                                z10 = z7;
                                x1Var3 = x1VarA;
                                j10 = jD;
                                j11 = jN;
                            }
                            composerD.J();
                            if (d.P()) {
                                d.Y(2141308794, i13, -1, "androidx.compose.material.Surface (Surface.kt:207)");
                            }
                            float fH14 = h.h(((h) composerD.p(b2.g())).getValue() + f8);
                            Modifier modifier16 = modifier2;
                            b0.d(new h2[]{m0.a().d(i0.l(j10)), b2.g().d(h.e(fH14))}, s1.v.e(-1766606150, true, new b(modifier16, x1Var3, j11, fH14, borderStroke4, f8, mVar3, z10, function0, function2), composerD, 54), composerD, h2.f19058i | 48);
                            if (d.P()) {
                                d.X();
                            }
                            j9 = j10;
                            modifier3 = modifier16;
                            x1Var2 = x1Var3;
                            j8 = j11;
                            borderStroke2 = borderStroke4;
                            f7 = f8;
                            mVar2 = mVar3;
                            z9 = z10;
                        } else {
                            composerD.r();
                            modifier3 = modifier2;
                            z9 = z7;
                            x1Var2 = x1VarA;
                            j8 = jN;
                            j9 = j7;
                            borderStroke2 = borderStroke;
                            f7 = f6;
                            mVar2 = mVar;
                        }
                        d3VarF = composerD.F();
                        if (d3VarF != null) {
                            d3VarF.a(new Function2() { // from class: b1.x4
                                public final Object invoke(Object obj, Object obj2) {
                                    return z4.f(function0, modifier3, z9, x1Var2, j8, j9, borderStroke2, f7, mVar2, function2, i6, i7, (Composer) obj, ((Integer) obj2).intValue());
                                }
                            });
                        }
                    }
                    i13 |= 805306368;
                    if ((i13 & 306783379) != 306783378) {
                        z8 = true;
                    } else {
                        z8 = false;
                    }
                    if (composerD.g(z8, i13 & 1)) {
                        composerD.S();
                        if ((i6 & 1) != 0) {
                            if (i22 != 0) {
                                modifier2 = Modifier.INSTANCE;
                            }
                            if (i9 != 0) {
                                z7 = true;
                            }
                            if (i11 != 0) {
                                x1VarA = q1.a();
                            }
                            if ((i7 & 16) != 0) {
                                jN = s2.f9692a.a(composerD, 6).n();
                                i13 &= -57345;
                            }
                            if ((i7 & 32) != 0) {
                                jD = f0.d(jN, composerD, (i13 >> 12) & 14);
                                i13 &= -458753;
                            } else {
                                jD = j7;
                            }
                            if (i14 != 0) {
                                borderStroke3 = null;
                            } else {
                                borderStroke3 = borderStroke;
                            }
                            if (i16 != 0) {
                                fH = h.h(0);
                            } else {
                                fH = f6;
                            }
                            if (i18 != 0) {
                                mVar3 = null;
                            } else {
                                mVar3 = mVar;
                            }
                            borderStroke4 = borderStroke3;
                            f8 = fH;
                            z10 = z7;
                            x1Var3 = x1VarA;
                            j10 = jD;
                            j11 = jN;
                        } else {
                            if (i22 != 0) {
                                modifier2 = Modifier.INSTANCE;
                            }
                            if (i9 != 0) {
                                z7 = true;
                            }
                            if (i11 != 0) {
                                x1VarA = q1.a();
                            }
                            if ((i7 & 16) != 0) {
                                jN = s2.f9692a.a(composerD, 6).n();
                                i13 &= -57345;
                            }
                            if ((i7 & 32) != 0) {
                                jD = f0.d(jN, composerD, (i13 >> 12) & 14);
                                i13 &= -458753;
                            } else {
                                jD = j7;
                            }
                            if (i14 != 0) {
                                borderStroke3 = null;
                            } else {
                                borderStroke3 = borderStroke;
                            }
                            if (i16 != 0) {
                                fH = h.h(0);
                            } else {
                                fH = f6;
                            }
                            if (i18 != 0) {
                                mVar3 = null;
                            } else {
                                mVar3 = mVar;
                            }
                            borderStroke4 = borderStroke3;
                            f8 = fH;
                            z10 = z7;
                            x1Var3 = x1VarA;
                            j10 = jD;
                            j11 = jN;
                        }
                        composerD.J();
                        if (d.P()) {
                            d.Y(2141308794, i13, -1, "androidx.compose.material.Surface (Surface.kt:207)");
                        }
                        float fH15 = h.h(((h) composerD.p(b2.g())).getValue() + f8);
                        Modifier modifier17 = modifier2;
                        b0.d(new h2[]{m0.a().d(i0.l(j10)), b2.g().d(h.e(fH15))}, s1.v.e(-1766606150, true, new b(modifier17, x1Var3, j11, fH15, borderStroke4, f8, mVar3, z10, function0, function2), composerD, 54), composerD, h2.f19058i | 48);
                        if (d.P()) {
                            d.X();
                        }
                        j9 = j10;
                        modifier3 = modifier17;
                        x1Var2 = x1Var3;
                        j8 = j11;
                        borderStroke2 = borderStroke4;
                        f7 = f8;
                        mVar2 = mVar3;
                        z9 = z10;
                    } else {
                        composerD.r();
                        modifier3 = modifier2;
                        z9 = z7;
                        x1Var2 = x1VarA;
                        j8 = jN;
                        j9 = j7;
                        borderStroke2 = borderStroke;
                        f7 = f6;
                        mVar2 = mVar;
                    }
                    d3VarF = composerD.F();
                    if (d3VarF != null) {
                        d3VarF.a(new Function2() { // from class: b1.x4
                            public final Object invoke(Object obj, Object obj2) {
                                return z4.f(function0, modifier3, z9, x1Var2, j8, j9, borderStroke2, f7, mVar2, function2, i6, i7, (Composer) obj, ((Integer) obj2).intValue());
                            }
                        });
                    }
                }
                i13 |= 100663296;
                if ((i7 & 512) != 0) {
                    if ((i6 & 805306368) == 0) {
                        if (composerD.R(function2)) {
                            i20 = 536870912;
                        } else {
                            i20 = 268435456;
                        }
                        i13 |= i20;
                    }
                    if ((i13 & 306783379) != 306783378) {
                        z8 = true;
                    } else {
                        z8 = false;
                    }
                    if (composerD.g(z8, i13 & 1)) {
                        composerD.S();
                        if ((i6 & 1) != 0) {
                            if (i22 != 0) {
                                modifier2 = Modifier.INSTANCE;
                            }
                            if (i9 != 0) {
                                z7 = true;
                            }
                            if (i11 != 0) {
                                x1VarA = q1.a();
                            }
                            if ((i7 & 16) != 0) {
                                jN = s2.f9692a.a(composerD, 6).n();
                                i13 &= -57345;
                            }
                            if ((i7 & 32) != 0) {
                                jD = f0.d(jN, composerD, (i13 >> 12) & 14);
                                i13 &= -458753;
                            } else {
                                jD = j7;
                            }
                            if (i14 != 0) {
                                borderStroke3 = null;
                            } else {
                                borderStroke3 = borderStroke;
                            }
                            if (i16 != 0) {
                                fH = h.h(0);
                            } else {
                                fH = f6;
                            }
                            if (i18 != 0) {
                                mVar3 = null;
                            } else {
                                mVar3 = mVar;
                            }
                            borderStroke4 = borderStroke3;
                            f8 = fH;
                            z10 = z7;
                            x1Var3 = x1VarA;
                            j10 = jD;
                            j11 = jN;
                        } else {
                            if (i22 != 0) {
                                modifier2 = Modifier.INSTANCE;
                            }
                            if (i9 != 0) {
                                z7 = true;
                            }
                            if (i11 != 0) {
                                x1VarA = q1.a();
                            }
                            if ((i7 & 16) != 0) {
                                jN = s2.f9692a.a(composerD, 6).n();
                                i13 &= -57345;
                            }
                            if ((i7 & 32) != 0) {
                                jD = f0.d(jN, composerD, (i13 >> 12) & 14);
                                i13 &= -458753;
                            } else {
                                jD = j7;
                            }
                            if (i14 != 0) {
                                borderStroke3 = null;
                            } else {
                                borderStroke3 = borderStroke;
                            }
                            if (i16 != 0) {
                                fH = h.h(0);
                            } else {
                                fH = f6;
                            }
                            if (i18 != 0) {
                                mVar3 = null;
                            } else {
                                mVar3 = mVar;
                            }
                            borderStroke4 = borderStroke3;
                            f8 = fH;
                            z10 = z7;
                            x1Var3 = x1VarA;
                            j10 = jD;
                            j11 = jN;
                        }
                        composerD.J();
                        if (d.P()) {
                            d.Y(2141308794, i13, -1, "androidx.compose.material.Surface (Surface.kt:207)");
                        }
                        float fH16 = h.h(((h) composerD.p(b2.g())).getValue() + f8);
                        Modifier modifier18 = modifier2;
                        b0.d(new h2[]{m0.a().d(i0.l(j10)), b2.g().d(h.e(fH16))}, s1.v.e(-1766606150, true, new b(modifier18, x1Var3, j11, fH16, borderStroke4, f8, mVar3, z10, function0, function2), composerD, 54), composerD, h2.f19058i | 48);
                        if (d.P()) {
                            d.X();
                        }
                        j9 = j10;
                        modifier3 = modifier18;
                        x1Var2 = x1Var3;
                        j8 = j11;
                        borderStroke2 = borderStroke4;
                        f7 = f8;
                        mVar2 = mVar3;
                        z9 = z10;
                    } else {
                        composerD.r();
                        modifier3 = modifier2;
                        z9 = z7;
                        x1Var2 = x1VarA;
                        j8 = jN;
                        j9 = j7;
                        borderStroke2 = borderStroke;
                        f7 = f6;
                        mVar2 = mVar;
                    }
                    d3VarF = composerD.F();
                    if (d3VarF != null) {
                        d3VarF.a(new Function2() { // from class: b1.x4
                            public final Object invoke(Object obj, Object obj2) {
                                return z4.f(function0, modifier3, z9, x1Var2, j8, j9, borderStroke2, f7, mVar2, function2, i6, i7, (Composer) obj, ((Integer) obj2).intValue());
                            }
                        });
                    }
                }
                i13 |= 805306368;
                if ((i13 & 306783379) != 306783378) {
                    z8 = true;
                } else {
                    z8 = false;
                }
                if (composerD.g(z8, i13 & 1)) {
                    composerD.S();
                    if ((i6 & 1) != 0) {
                        if (i22 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        }
                        if (i9 != 0) {
                            z7 = true;
                        }
                        if (i11 != 0) {
                            x1VarA = q1.a();
                        }
                        if ((i7 & 16) != 0) {
                            jN = s2.f9692a.a(composerD, 6).n();
                            i13 &= -57345;
                        }
                        if ((i7 & 32) != 0) {
                            jD = f0.d(jN, composerD, (i13 >> 12) & 14);
                            i13 &= -458753;
                        } else {
                            jD = j7;
                        }
                        if (i14 != 0) {
                            borderStroke3 = null;
                        } else {
                            borderStroke3 = borderStroke;
                        }
                        if (i16 != 0) {
                            fH = h.h(0);
                        } else {
                            fH = f6;
                        }
                        if (i18 != 0) {
                            mVar3 = null;
                        } else {
                            mVar3 = mVar;
                        }
                        borderStroke4 = borderStroke3;
                        f8 = fH;
                        z10 = z7;
                        x1Var3 = x1VarA;
                        j10 = jD;
                        j11 = jN;
                    } else {
                        if (i22 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        }
                        if (i9 != 0) {
                            z7 = true;
                        }
                        if (i11 != 0) {
                            x1VarA = q1.a();
                        }
                        if ((i7 & 16) != 0) {
                            jN = s2.f9692a.a(composerD, 6).n();
                            i13 &= -57345;
                        }
                        if ((i7 & 32) != 0) {
                            jD = f0.d(jN, composerD, (i13 >> 12) & 14);
                            i13 &= -458753;
                        } else {
                            jD = j7;
                        }
                        if (i14 != 0) {
                            borderStroke3 = null;
                        } else {
                            borderStroke3 = borderStroke;
                        }
                        if (i16 != 0) {
                            fH = h.h(0);
                        } else {
                            fH = f6;
                        }
                        if (i18 != 0) {
                            mVar3 = null;
                        } else {
                            mVar3 = mVar;
                        }
                        borderStroke4 = borderStroke3;
                        f8 = fH;
                        z10 = z7;
                        x1Var3 = x1VarA;
                        j10 = jD;
                        j11 = jN;
                    }
                    composerD.J();
                    if (d.P()) {
                        d.Y(2141308794, i13, -1, "androidx.compose.material.Surface (Surface.kt:207)");
                    }
                    float fH17 = h.h(((h) composerD.p(b2.g())).getValue() + f8);
                    Modifier modifier19 = modifier2;
                    b0.d(new h2[]{m0.a().d(i0.l(j10)), b2.g().d(h.e(fH17))}, s1.v.e(-1766606150, true, new b(modifier19, x1Var3, j11, fH17, borderStroke4, f8, mVar3, z10, function0, function2), composerD, 54), composerD, h2.f19058i | 48);
                    if (d.P()) {
                        d.X();
                    }
                    j9 = j10;
                    modifier3 = modifier19;
                    x1Var2 = x1Var3;
                    j8 = j11;
                    borderStroke2 = borderStroke4;
                    f7 = f8;
                    mVar2 = mVar3;
                    z9 = z10;
                } else {
                    composerD.r();
                    modifier3 = modifier2;
                    z9 = z7;
                    x1Var2 = x1VarA;
                    j8 = jN;
                    j9 = j7;
                    borderStroke2 = borderStroke;
                    f7 = f6;
                    mVar2 = mVar;
                }
                d3VarF = composerD.F();
                if (d3VarF != null) {
                    d3VarF.a(new Function2() { // from class: b1.x4
                        public final Object invoke(Object obj, Object obj2) {
                            return z4.f(function0, modifier3, z9, x1Var2, j8, j9, borderStroke2, f7, mVar2, function2, i6, i7, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i8 |= 384;
            z7 = z6;
            i11 = i7 & 8;
            if (i11 != 0) {
                if ((i6 & 3072) == 0) {
                    x1VarA = x1Var;
                    if (composerD.changed(x1VarA)) {
                        i12 = 2048;
                    } else {
                        i12 = 1024;
                    }
                    i8 |= i12;
                }
                if ((i6 & 24576) == 0) {
                    if ((i7 & 16) == 0) {
                        jN = j6;
                        if (composerD.A(jN)) {
                        }
                        i8 |= i23;
                    } else {
                        jN = j6;
                    }
                    i8 |= i23;
                } else {
                    jN = j6;
                }
                if ((196608 & i6) == 0) {
                    int i26 = i8;
                    if ((i7 & 32) == 0) {
                        i21 = 65536;
                    } else {
                        i21 = 65536;
                    }
                    i13 = i26 | i21;
                } else {
                    i13 = i8;
                }
                i14 = i7 & 64;
                if (i14 != 0) {
                    i13 |= 1572864;
                } else if ((i6 & 1572864) == 0) {
                    if (composerD.changed(borderStroke)) {
                        i15 = 1048576;
                    } else {
                        i15 = 524288;
                    }
                    i13 |= i15;
                }
                i16 = i7 & 128;
                if (i16 != 0) {
                    if ((i6 & 12582912) == 0) {
                        if (composerD.x(f6)) {
                            i17 = 8388608;
                        } else {
                            i17 = 4194304;
                        }
                        i13 |= i17;
                    }
                    i18 = i7 & 256;
                    if (i18 != 0) {
                        if ((i6 & 100663296) == 0) {
                            if (composerD.changed(mVar)) {
                                i19 = 67108864;
                            } else {
                                i19 = 33554432;
                            }
                            i13 |= i19;
                        }
                        if ((i7 & 512) != 0) {
                            if ((i6 & 805306368) == 0) {
                                if (composerD.R(function2)) {
                                    i20 = 536870912;
                                } else {
                                    i20 = 268435456;
                                }
                                i13 |= i20;
                            }
                            if ((i13 & 306783379) != 306783378) {
                                z8 = true;
                            } else {
                                z8 = false;
                            }
                            if (composerD.g(z8, i13 & 1)) {
                                composerD.S();
                                if ((i6 & 1) != 0) {
                                    if (i22 != 0) {
                                        modifier2 = Modifier.INSTANCE;
                                    }
                                    if (i9 != 0) {
                                        z7 = true;
                                    }
                                    if (i11 != 0) {
                                        x1VarA = q1.a();
                                    }
                                    if ((i7 & 16) != 0) {
                                        jN = s2.f9692a.a(composerD, 6).n();
                                        i13 &= -57345;
                                    }
                                    if ((i7 & 32) != 0) {
                                        jD = f0.d(jN, composerD, (i13 >> 12) & 14);
                                        i13 &= -458753;
                                    } else {
                                        jD = j7;
                                    }
                                    if (i14 != 0) {
                                        borderStroke3 = null;
                                    } else {
                                        borderStroke3 = borderStroke;
                                    }
                                    if (i16 != 0) {
                                        fH = h.h(0);
                                    } else {
                                        fH = f6;
                                    }
                                    if (i18 != 0) {
                                        mVar3 = null;
                                    } else {
                                        mVar3 = mVar;
                                    }
                                    borderStroke4 = borderStroke3;
                                    f8 = fH;
                                    z10 = z7;
                                    x1Var3 = x1VarA;
                                    j10 = jD;
                                    j11 = jN;
                                } else {
                                    if (i22 != 0) {
                                        modifier2 = Modifier.INSTANCE;
                                    }
                                    if (i9 != 0) {
                                        z7 = true;
                                    }
                                    if (i11 != 0) {
                                        x1VarA = q1.a();
                                    }
                                    if ((i7 & 16) != 0) {
                                        jN = s2.f9692a.a(composerD, 6).n();
                                        i13 &= -57345;
                                    }
                                    if ((i7 & 32) != 0) {
                                        jD = f0.d(jN, composerD, (i13 >> 12) & 14);
                                        i13 &= -458753;
                                    } else {
                                        jD = j7;
                                    }
                                    if (i14 != 0) {
                                        borderStroke3 = null;
                                    } else {
                                        borderStroke3 = borderStroke;
                                    }
                                    if (i16 != 0) {
                                        fH = h.h(0);
                                    } else {
                                        fH = f6;
                                    }
                                    if (i18 != 0) {
                                        mVar3 = null;
                                    } else {
                                        mVar3 = mVar;
                                    }
                                    borderStroke4 = borderStroke3;
                                    f8 = fH;
                                    z10 = z7;
                                    x1Var3 = x1VarA;
                                    j10 = jD;
                                    j11 = jN;
                                }
                                composerD.J();
                                if (d.P()) {
                                    d.Y(2141308794, i13, -1, "androidx.compose.material.Surface (Surface.kt:207)");
                                }
                                float fH18 = h.h(((h) composerD.p(b2.g())).getValue() + f8);
                                Modifier modifier110 = modifier2;
                                b0.d(new h2[]{m0.a().d(i0.l(j10)), b2.g().d(h.e(fH18))}, s1.v.e(-1766606150, true, new b(modifier110, x1Var3, j11, fH18, borderStroke4, f8, mVar3, z10, function0, function2), composerD, 54), composerD, h2.f19058i | 48);
                                if (d.P()) {
                                    d.X();
                                }
                                j9 = j10;
                                modifier3 = modifier110;
                                x1Var2 = x1Var3;
                                j8 = j11;
                                borderStroke2 = borderStroke4;
                                f7 = f8;
                                mVar2 = mVar3;
                                z9 = z10;
                            } else {
                                composerD.r();
                                modifier3 = modifier2;
                                z9 = z7;
                                x1Var2 = x1VarA;
                                j8 = jN;
                                j9 = j7;
                                borderStroke2 = borderStroke;
                                f7 = f6;
                                mVar2 = mVar;
                            }
                            d3VarF = composerD.F();
                            if (d3VarF != null) {
                                d3VarF.a(new Function2() { // from class: b1.x4
                                    public final Object invoke(Object obj, Object obj2) {
                                        return z4.f(function0, modifier3, z9, x1Var2, j8, j9, borderStroke2, f7, mVar2, function2, i6, i7, (Composer) obj, ((Integer) obj2).intValue());
                                    }
                                });
                            }
                        }
                        i13 |= 805306368;
                        if ((i13 & 306783379) != 306783378) {
                            z8 = true;
                        } else {
                            z8 = false;
                        }
                        if (composerD.g(z8, i13 & 1)) {
                            composerD.S();
                            if ((i6 & 1) != 0) {
                                if (i22 != 0) {
                                    modifier2 = Modifier.INSTANCE;
                                }
                                if (i9 != 0) {
                                    z7 = true;
                                }
                                if (i11 != 0) {
                                    x1VarA = q1.a();
                                }
                                if ((i7 & 16) != 0) {
                                    jN = s2.f9692a.a(composerD, 6).n();
                                    i13 &= -57345;
                                }
                                if ((i7 & 32) != 0) {
                                    jD = f0.d(jN, composerD, (i13 >> 12) & 14);
                                    i13 &= -458753;
                                } else {
                                    jD = j7;
                                }
                                if (i14 != 0) {
                                    borderStroke3 = null;
                                } else {
                                    borderStroke3 = borderStroke;
                                }
                                if (i16 != 0) {
                                    fH = h.h(0);
                                } else {
                                    fH = f6;
                                }
                                if (i18 != 0) {
                                    mVar3 = null;
                                } else {
                                    mVar3 = mVar;
                                }
                                borderStroke4 = borderStroke3;
                                f8 = fH;
                                z10 = z7;
                                x1Var3 = x1VarA;
                                j10 = jD;
                                j11 = jN;
                            } else {
                                if (i22 != 0) {
                                    modifier2 = Modifier.INSTANCE;
                                }
                                if (i9 != 0) {
                                    z7 = true;
                                }
                                if (i11 != 0) {
                                    x1VarA = q1.a();
                                }
                                if ((i7 & 16) != 0) {
                                    jN = s2.f9692a.a(composerD, 6).n();
                                    i13 &= -57345;
                                }
                                if ((i7 & 32) != 0) {
                                    jD = f0.d(jN, composerD, (i13 >> 12) & 14);
                                    i13 &= -458753;
                                } else {
                                    jD = j7;
                                }
                                if (i14 != 0) {
                                    borderStroke3 = null;
                                } else {
                                    borderStroke3 = borderStroke;
                                }
                                if (i16 != 0) {
                                    fH = h.h(0);
                                } else {
                                    fH = f6;
                                }
                                if (i18 != 0) {
                                    mVar3 = null;
                                } else {
                                    mVar3 = mVar;
                                }
                                borderStroke4 = borderStroke3;
                                f8 = fH;
                                z10 = z7;
                                x1Var3 = x1VarA;
                                j10 = jD;
                                j11 = jN;
                            }
                            composerD.J();
                            if (d.P()) {
                                d.Y(2141308794, i13, -1, "androidx.compose.material.Surface (Surface.kt:207)");
                            }
                            float fH19 = h.h(((h) composerD.p(b2.g())).getValue() + f8);
                            Modifier modifier111 = modifier2;
                            b0.d(new h2[]{m0.a().d(i0.l(j10)), b2.g().d(h.e(fH19))}, s1.v.e(-1766606150, true, new b(modifier111, x1Var3, j11, fH19, borderStroke4, f8, mVar3, z10, function0, function2), composerD, 54), composerD, h2.f19058i | 48);
                            if (d.P()) {
                                d.X();
                            }
                            j9 = j10;
                            modifier3 = modifier111;
                            x1Var2 = x1Var3;
                            j8 = j11;
                            borderStroke2 = borderStroke4;
                            f7 = f8;
                            mVar2 = mVar3;
                            z9 = z10;
                        } else {
                            composerD.r();
                            modifier3 = modifier2;
                            z9 = z7;
                            x1Var2 = x1VarA;
                            j8 = jN;
                            j9 = j7;
                            borderStroke2 = borderStroke;
                            f7 = f6;
                            mVar2 = mVar;
                        }
                        d3VarF = composerD.F();
                        if (d3VarF != null) {
                            d3VarF.a(new Function2() { // from class: b1.x4
                                public final Object invoke(Object obj, Object obj2) {
                                    return z4.f(function0, modifier3, z9, x1Var2, j8, j9, borderStroke2, f7, mVar2, function2, i6, i7, (Composer) obj, ((Integer) obj2).intValue());
                                }
                            });
                        }
                    }
                    i13 |= 100663296;
                    if ((i7 & 512) != 0) {
                        if ((i6 & 805306368) == 0) {
                            if (composerD.R(function2)) {
                                i20 = 536870912;
                            } else {
                                i20 = 268435456;
                            }
                            i13 |= i20;
                        }
                        if ((i13 & 306783379) != 306783378) {
                            z8 = true;
                        } else {
                            z8 = false;
                        }
                        if (composerD.g(z8, i13 & 1)) {
                            composerD.S();
                            if ((i6 & 1) != 0) {
                                if (i22 != 0) {
                                    modifier2 = Modifier.INSTANCE;
                                }
                                if (i9 != 0) {
                                    z7 = true;
                                }
                                if (i11 != 0) {
                                    x1VarA = q1.a();
                                }
                                if ((i7 & 16) != 0) {
                                    jN = s2.f9692a.a(composerD, 6).n();
                                    i13 &= -57345;
                                }
                                if ((i7 & 32) != 0) {
                                    jD = f0.d(jN, composerD, (i13 >> 12) & 14);
                                    i13 &= -458753;
                                } else {
                                    jD = j7;
                                }
                                if (i14 != 0) {
                                    borderStroke3 = null;
                                } else {
                                    borderStroke3 = borderStroke;
                                }
                                if (i16 != 0) {
                                    fH = h.h(0);
                                } else {
                                    fH = f6;
                                }
                                if (i18 != 0) {
                                    mVar3 = null;
                                } else {
                                    mVar3 = mVar;
                                }
                                borderStroke4 = borderStroke3;
                                f8 = fH;
                                z10 = z7;
                                x1Var3 = x1VarA;
                                j10 = jD;
                                j11 = jN;
                            } else {
                                if (i22 != 0) {
                                    modifier2 = Modifier.INSTANCE;
                                }
                                if (i9 != 0) {
                                    z7 = true;
                                }
                                if (i11 != 0) {
                                    x1VarA = q1.a();
                                }
                                if ((i7 & 16) != 0) {
                                    jN = s2.f9692a.a(composerD, 6).n();
                                    i13 &= -57345;
                                }
                                if ((i7 & 32) != 0) {
                                    jD = f0.d(jN, composerD, (i13 >> 12) & 14);
                                    i13 &= -458753;
                                } else {
                                    jD = j7;
                                }
                                if (i14 != 0) {
                                    borderStroke3 = null;
                                } else {
                                    borderStroke3 = borderStroke;
                                }
                                if (i16 != 0) {
                                    fH = h.h(0);
                                } else {
                                    fH = f6;
                                }
                                if (i18 != 0) {
                                    mVar3 = null;
                                } else {
                                    mVar3 = mVar;
                                }
                                borderStroke4 = borderStroke3;
                                f8 = fH;
                                z10 = z7;
                                x1Var3 = x1VarA;
                                j10 = jD;
                                j11 = jN;
                            }
                            composerD.J();
                            if (d.P()) {
                                d.Y(2141308794, i13, -1, "androidx.compose.material.Surface (Surface.kt:207)");
                            }
                            float fH110 = h.h(((h) composerD.p(b2.g())).getValue() + f8);
                            Modifier modifier112 = modifier2;
                            b0.d(new h2[]{m0.a().d(i0.l(j10)), b2.g().d(h.e(fH110))}, s1.v.e(-1766606150, true, new b(modifier112, x1Var3, j11, fH110, borderStroke4, f8, mVar3, z10, function0, function2), composerD, 54), composerD, h2.f19058i | 48);
                            if (d.P()) {
                                d.X();
                            }
                            j9 = j10;
                            modifier3 = modifier112;
                            x1Var2 = x1Var3;
                            j8 = j11;
                            borderStroke2 = borderStroke4;
                            f7 = f8;
                            mVar2 = mVar3;
                            z9 = z10;
                        } else {
                            composerD.r();
                            modifier3 = modifier2;
                            z9 = z7;
                            x1Var2 = x1VarA;
                            j8 = jN;
                            j9 = j7;
                            borderStroke2 = borderStroke;
                            f7 = f6;
                            mVar2 = mVar;
                        }
                        d3VarF = composerD.F();
                        if (d3VarF != null) {
                            d3VarF.a(new Function2() { // from class: b1.x4
                                public final Object invoke(Object obj, Object obj2) {
                                    return z4.f(function0, modifier3, z9, x1Var2, j8, j9, borderStroke2, f7, mVar2, function2, i6, i7, (Composer) obj, ((Integer) obj2).intValue());
                                }
                            });
                        }
                    }
                    i13 |= 805306368;
                    if ((i13 & 306783379) != 306783378) {
                        z8 = true;
                    } else {
                        z8 = false;
                    }
                    if (composerD.g(z8, i13 & 1)) {
                        composerD.S();
                        if ((i6 & 1) != 0) {
                            if (i22 != 0) {
                                modifier2 = Modifier.INSTANCE;
                            }
                            if (i9 != 0) {
                                z7 = true;
                            }
                            if (i11 != 0) {
                                x1VarA = q1.a();
                            }
                            if ((i7 & 16) != 0) {
                                jN = s2.f9692a.a(composerD, 6).n();
                                i13 &= -57345;
                            }
                            if ((i7 & 32) != 0) {
                                jD = f0.d(jN, composerD, (i13 >> 12) & 14);
                                i13 &= -458753;
                            } else {
                                jD = j7;
                            }
                            if (i14 != 0) {
                                borderStroke3 = null;
                            } else {
                                borderStroke3 = borderStroke;
                            }
                            if (i16 != 0) {
                                fH = h.h(0);
                            } else {
                                fH = f6;
                            }
                            if (i18 != 0) {
                                mVar3 = null;
                            } else {
                                mVar3 = mVar;
                            }
                            borderStroke4 = borderStroke3;
                            f8 = fH;
                            z10 = z7;
                            x1Var3 = x1VarA;
                            j10 = jD;
                            j11 = jN;
                        } else {
                            if (i22 != 0) {
                                modifier2 = Modifier.INSTANCE;
                            }
                            if (i9 != 0) {
                                z7 = true;
                            }
                            if (i11 != 0) {
                                x1VarA = q1.a();
                            }
                            if ((i7 & 16) != 0) {
                                jN = s2.f9692a.a(composerD, 6).n();
                                i13 &= -57345;
                            }
                            if ((i7 & 32) != 0) {
                                jD = f0.d(jN, composerD, (i13 >> 12) & 14);
                                i13 &= -458753;
                            } else {
                                jD = j7;
                            }
                            if (i14 != 0) {
                                borderStroke3 = null;
                            } else {
                                borderStroke3 = borderStroke;
                            }
                            if (i16 != 0) {
                                fH = h.h(0);
                            } else {
                                fH = f6;
                            }
                            if (i18 != 0) {
                                mVar3 = null;
                            } else {
                                mVar3 = mVar;
                            }
                            borderStroke4 = borderStroke3;
                            f8 = fH;
                            z10 = z7;
                            x1Var3 = x1VarA;
                            j10 = jD;
                            j11 = jN;
                        }
                        composerD.J();
                        if (d.P()) {
                            d.Y(2141308794, i13, -1, "androidx.compose.material.Surface (Surface.kt:207)");
                        }
                        float fH111 = h.h(((h) composerD.p(b2.g())).getValue() + f8);
                        Modifier modifier113 = modifier2;
                        b0.d(new h2[]{m0.a().d(i0.l(j10)), b2.g().d(h.e(fH111))}, s1.v.e(-1766606150, true, new b(modifier113, x1Var3, j11, fH111, borderStroke4, f8, mVar3, z10, function0, function2), composerD, 54), composerD, h2.f19058i | 48);
                        if (d.P()) {
                            d.X();
                        }
                        j9 = j10;
                        modifier3 = modifier113;
                        x1Var2 = x1Var3;
                        j8 = j11;
                        borderStroke2 = borderStroke4;
                        f7 = f8;
                        mVar2 = mVar3;
                        z9 = z10;
                    } else {
                        composerD.r();
                        modifier3 = modifier2;
                        z9 = z7;
                        x1Var2 = x1VarA;
                        j8 = jN;
                        j9 = j7;
                        borderStroke2 = borderStroke;
                        f7 = f6;
                        mVar2 = mVar;
                    }
                    d3VarF = composerD.F();
                    if (d3VarF != null) {
                        d3VarF.a(new Function2() { // from class: b1.x4
                            public final Object invoke(Object obj, Object obj2) {
                                return z4.f(function0, modifier3, z9, x1Var2, j8, j9, borderStroke2, f7, mVar2, function2, i6, i7, (Composer) obj, ((Integer) obj2).intValue());
                            }
                        });
                    }
                }
                i13 |= 12582912;
                i18 = i7 & 256;
                if (i18 != 0) {
                    if ((i6 & 100663296) == 0) {
                        if (composerD.changed(mVar)) {
                            i19 = 67108864;
                        } else {
                            i19 = 33554432;
                        }
                        i13 |= i19;
                    }
                    if ((i7 & 512) != 0) {
                        if ((i6 & 805306368) == 0) {
                            if (composerD.R(function2)) {
                                i20 = 536870912;
                            } else {
                                i20 = 268435456;
                            }
                            i13 |= i20;
                        }
                        if ((i13 & 306783379) != 306783378) {
                            z8 = true;
                        } else {
                            z8 = false;
                        }
                        if (composerD.g(z8, i13 & 1)) {
                            composerD.S();
                            if ((i6 & 1) != 0) {
                                if (i22 != 0) {
                                    modifier2 = Modifier.INSTANCE;
                                }
                                if (i9 != 0) {
                                    z7 = true;
                                }
                                if (i11 != 0) {
                                    x1VarA = q1.a();
                                }
                                if ((i7 & 16) != 0) {
                                    jN = s2.f9692a.a(composerD, 6).n();
                                    i13 &= -57345;
                                }
                                if ((i7 & 32) != 0) {
                                    jD = f0.d(jN, composerD, (i13 >> 12) & 14);
                                    i13 &= -458753;
                                } else {
                                    jD = j7;
                                }
                                if (i14 != 0) {
                                    borderStroke3 = null;
                                } else {
                                    borderStroke3 = borderStroke;
                                }
                                if (i16 != 0) {
                                    fH = h.h(0);
                                } else {
                                    fH = f6;
                                }
                                if (i18 != 0) {
                                    mVar3 = null;
                                } else {
                                    mVar3 = mVar;
                                }
                                borderStroke4 = borderStroke3;
                                f8 = fH;
                                z10 = z7;
                                x1Var3 = x1VarA;
                                j10 = jD;
                                j11 = jN;
                            } else {
                                if (i22 != 0) {
                                    modifier2 = Modifier.INSTANCE;
                                }
                                if (i9 != 0) {
                                    z7 = true;
                                }
                                if (i11 != 0) {
                                    x1VarA = q1.a();
                                }
                                if ((i7 & 16) != 0) {
                                    jN = s2.f9692a.a(composerD, 6).n();
                                    i13 &= -57345;
                                }
                                if ((i7 & 32) != 0) {
                                    jD = f0.d(jN, composerD, (i13 >> 12) & 14);
                                    i13 &= -458753;
                                } else {
                                    jD = j7;
                                }
                                if (i14 != 0) {
                                    borderStroke3 = null;
                                } else {
                                    borderStroke3 = borderStroke;
                                }
                                if (i16 != 0) {
                                    fH = h.h(0);
                                } else {
                                    fH = f6;
                                }
                                if (i18 != 0) {
                                    mVar3 = null;
                                } else {
                                    mVar3 = mVar;
                                }
                                borderStroke4 = borderStroke3;
                                f8 = fH;
                                z10 = z7;
                                x1Var3 = x1VarA;
                                j10 = jD;
                                j11 = jN;
                            }
                            composerD.J();
                            if (d.P()) {
                                d.Y(2141308794, i13, -1, "androidx.compose.material.Surface (Surface.kt:207)");
                            }
                            float fH112 = h.h(((h) composerD.p(b2.g())).getValue() + f8);
                            Modifier modifier114 = modifier2;
                            b0.d(new h2[]{m0.a().d(i0.l(j10)), b2.g().d(h.e(fH112))}, s1.v.e(-1766606150, true, new b(modifier114, x1Var3, j11, fH112, borderStroke4, f8, mVar3, z10, function0, function2), composerD, 54), composerD, h2.f19058i | 48);
                            if (d.P()) {
                                d.X();
                            }
                            j9 = j10;
                            modifier3 = modifier114;
                            x1Var2 = x1Var3;
                            j8 = j11;
                            borderStroke2 = borderStroke4;
                            f7 = f8;
                            mVar2 = mVar3;
                            z9 = z10;
                        } else {
                            composerD.r();
                            modifier3 = modifier2;
                            z9 = z7;
                            x1Var2 = x1VarA;
                            j8 = jN;
                            j9 = j7;
                            borderStroke2 = borderStroke;
                            f7 = f6;
                            mVar2 = mVar;
                        }
                        d3VarF = composerD.F();
                        if (d3VarF != null) {
                            d3VarF.a(new Function2() { // from class: b1.x4
                                public final Object invoke(Object obj, Object obj2) {
                                    return z4.f(function0, modifier3, z9, x1Var2, j8, j9, borderStroke2, f7, mVar2, function2, i6, i7, (Composer) obj, ((Integer) obj2).intValue());
                                }
                            });
                        }
                    }
                    i13 |= 805306368;
                    if ((i13 & 306783379) != 306783378) {
                        z8 = true;
                    } else {
                        z8 = false;
                    }
                    if (composerD.g(z8, i13 & 1)) {
                        composerD.S();
                        if ((i6 & 1) != 0) {
                            if (i22 != 0) {
                                modifier2 = Modifier.INSTANCE;
                            }
                            if (i9 != 0) {
                                z7 = true;
                            }
                            if (i11 != 0) {
                                x1VarA = q1.a();
                            }
                            if ((i7 & 16) != 0) {
                                jN = s2.f9692a.a(composerD, 6).n();
                                i13 &= -57345;
                            }
                            if ((i7 & 32) != 0) {
                                jD = f0.d(jN, composerD, (i13 >> 12) & 14);
                                i13 &= -458753;
                            } else {
                                jD = j7;
                            }
                            if (i14 != 0) {
                                borderStroke3 = null;
                            } else {
                                borderStroke3 = borderStroke;
                            }
                            if (i16 != 0) {
                                fH = h.h(0);
                            } else {
                                fH = f6;
                            }
                            if (i18 != 0) {
                                mVar3 = null;
                            } else {
                                mVar3 = mVar;
                            }
                            borderStroke4 = borderStroke3;
                            f8 = fH;
                            z10 = z7;
                            x1Var3 = x1VarA;
                            j10 = jD;
                            j11 = jN;
                        } else {
                            if (i22 != 0) {
                                modifier2 = Modifier.INSTANCE;
                            }
                            if (i9 != 0) {
                                z7 = true;
                            }
                            if (i11 != 0) {
                                x1VarA = q1.a();
                            }
                            if ((i7 & 16) != 0) {
                                jN = s2.f9692a.a(composerD, 6).n();
                                i13 &= -57345;
                            }
                            if ((i7 & 32) != 0) {
                                jD = f0.d(jN, composerD, (i13 >> 12) & 14);
                                i13 &= -458753;
                            } else {
                                jD = j7;
                            }
                            if (i14 != 0) {
                                borderStroke3 = null;
                            } else {
                                borderStroke3 = borderStroke;
                            }
                            if (i16 != 0) {
                                fH = h.h(0);
                            } else {
                                fH = f6;
                            }
                            if (i18 != 0) {
                                mVar3 = null;
                            } else {
                                mVar3 = mVar;
                            }
                            borderStroke4 = borderStroke3;
                            f8 = fH;
                            z10 = z7;
                            x1Var3 = x1VarA;
                            j10 = jD;
                            j11 = jN;
                        }
                        composerD.J();
                        if (d.P()) {
                            d.Y(2141308794, i13, -1, "androidx.compose.material.Surface (Surface.kt:207)");
                        }
                        float fH113 = h.h(((h) composerD.p(b2.g())).getValue() + f8);
                        Modifier modifier115 = modifier2;
                        b0.d(new h2[]{m0.a().d(i0.l(j10)), b2.g().d(h.e(fH113))}, s1.v.e(-1766606150, true, new b(modifier115, x1Var3, j11, fH113, borderStroke4, f8, mVar3, z10, function0, function2), composerD, 54), composerD, h2.f19058i | 48);
                        if (d.P()) {
                            d.X();
                        }
                        j9 = j10;
                        modifier3 = modifier115;
                        x1Var2 = x1Var3;
                        j8 = j11;
                        borderStroke2 = borderStroke4;
                        f7 = f8;
                        mVar2 = mVar3;
                        z9 = z10;
                    } else {
                        composerD.r();
                        modifier3 = modifier2;
                        z9 = z7;
                        x1Var2 = x1VarA;
                        j8 = jN;
                        j9 = j7;
                        borderStroke2 = borderStroke;
                        f7 = f6;
                        mVar2 = mVar;
                    }
                    d3VarF = composerD.F();
                    if (d3VarF != null) {
                        d3VarF.a(new Function2() { // from class: b1.x4
                            public final Object invoke(Object obj, Object obj2) {
                                return z4.f(function0, modifier3, z9, x1Var2, j8, j9, borderStroke2, f7, mVar2, function2, i6, i7, (Composer) obj, ((Integer) obj2).intValue());
                            }
                        });
                    }
                }
                i13 |= 100663296;
                if ((i7 & 512) != 0) {
                    if ((i6 & 805306368) == 0) {
                        if (composerD.R(function2)) {
                            i20 = 536870912;
                        } else {
                            i20 = 268435456;
                        }
                        i13 |= i20;
                    }
                    if ((i13 & 306783379) != 306783378) {
                        z8 = true;
                    } else {
                        z8 = false;
                    }
                    if (composerD.g(z8, i13 & 1)) {
                        composerD.S();
                        if ((i6 & 1) != 0) {
                            if (i22 != 0) {
                                modifier2 = Modifier.INSTANCE;
                            }
                            if (i9 != 0) {
                                z7 = true;
                            }
                            if (i11 != 0) {
                                x1VarA = q1.a();
                            }
                            if ((i7 & 16) != 0) {
                                jN = s2.f9692a.a(composerD, 6).n();
                                i13 &= -57345;
                            }
                            if ((i7 & 32) != 0) {
                                jD = f0.d(jN, composerD, (i13 >> 12) & 14);
                                i13 &= -458753;
                            } else {
                                jD = j7;
                            }
                            if (i14 != 0) {
                                borderStroke3 = null;
                            } else {
                                borderStroke3 = borderStroke;
                            }
                            if (i16 != 0) {
                                fH = h.h(0);
                            } else {
                                fH = f6;
                            }
                            if (i18 != 0) {
                                mVar3 = null;
                            } else {
                                mVar3 = mVar;
                            }
                            borderStroke4 = borderStroke3;
                            f8 = fH;
                            z10 = z7;
                            x1Var3 = x1VarA;
                            j10 = jD;
                            j11 = jN;
                        } else {
                            if (i22 != 0) {
                                modifier2 = Modifier.INSTANCE;
                            }
                            if (i9 != 0) {
                                z7 = true;
                            }
                            if (i11 != 0) {
                                x1VarA = q1.a();
                            }
                            if ((i7 & 16) != 0) {
                                jN = s2.f9692a.a(composerD, 6).n();
                                i13 &= -57345;
                            }
                            if ((i7 & 32) != 0) {
                                jD = f0.d(jN, composerD, (i13 >> 12) & 14);
                                i13 &= -458753;
                            } else {
                                jD = j7;
                            }
                            if (i14 != 0) {
                                borderStroke3 = null;
                            } else {
                                borderStroke3 = borderStroke;
                            }
                            if (i16 != 0) {
                                fH = h.h(0);
                            } else {
                                fH = f6;
                            }
                            if (i18 != 0) {
                                mVar3 = null;
                            } else {
                                mVar3 = mVar;
                            }
                            borderStroke4 = borderStroke3;
                            f8 = fH;
                            z10 = z7;
                            x1Var3 = x1VarA;
                            j10 = jD;
                            j11 = jN;
                        }
                        composerD.J();
                        if (d.P()) {
                            d.Y(2141308794, i13, -1, "androidx.compose.material.Surface (Surface.kt:207)");
                        }
                        float fH114 = h.h(((h) composerD.p(b2.g())).getValue() + f8);
                        Modifier modifier116 = modifier2;
                        b0.d(new h2[]{m0.a().d(i0.l(j10)), b2.g().d(h.e(fH114))}, s1.v.e(-1766606150, true, new b(modifier116, x1Var3, j11, fH114, borderStroke4, f8, mVar3, z10, function0, function2), composerD, 54), composerD, h2.f19058i | 48);
                        if (d.P()) {
                            d.X();
                        }
                        j9 = j10;
                        modifier3 = modifier116;
                        x1Var2 = x1Var3;
                        j8 = j11;
                        borderStroke2 = borderStroke4;
                        f7 = f8;
                        mVar2 = mVar3;
                        z9 = z10;
                    } else {
                        composerD.r();
                        modifier3 = modifier2;
                        z9 = z7;
                        x1Var2 = x1VarA;
                        j8 = jN;
                        j9 = j7;
                        borderStroke2 = borderStroke;
                        f7 = f6;
                        mVar2 = mVar;
                    }
                    d3VarF = composerD.F();
                    if (d3VarF != null) {
                        d3VarF.a(new Function2() { // from class: b1.x4
                            public final Object invoke(Object obj, Object obj2) {
                                return z4.f(function0, modifier3, z9, x1Var2, j8, j9, borderStroke2, f7, mVar2, function2, i6, i7, (Composer) obj, ((Integer) obj2).intValue());
                            }
                        });
                    }
                }
                i13 |= 805306368;
                if ((i13 & 306783379) != 306783378) {
                    z8 = true;
                } else {
                    z8 = false;
                }
                if (composerD.g(z8, i13 & 1)) {
                    composerD.S();
                    if ((i6 & 1) != 0) {
                        if (i22 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        }
                        if (i9 != 0) {
                            z7 = true;
                        }
                        if (i11 != 0) {
                            x1VarA = q1.a();
                        }
                        if ((i7 & 16) != 0) {
                            jN = s2.f9692a.a(composerD, 6).n();
                            i13 &= -57345;
                        }
                        if ((i7 & 32) != 0) {
                            jD = f0.d(jN, composerD, (i13 >> 12) & 14);
                            i13 &= -458753;
                        } else {
                            jD = j7;
                        }
                        if (i14 != 0) {
                            borderStroke3 = null;
                        } else {
                            borderStroke3 = borderStroke;
                        }
                        if (i16 != 0) {
                            fH = h.h(0);
                        } else {
                            fH = f6;
                        }
                        if (i18 != 0) {
                            mVar3 = null;
                        } else {
                            mVar3 = mVar;
                        }
                        borderStroke4 = borderStroke3;
                        f8 = fH;
                        z10 = z7;
                        x1Var3 = x1VarA;
                        j10 = jD;
                        j11 = jN;
                    } else {
                        if (i22 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        }
                        if (i9 != 0) {
                            z7 = true;
                        }
                        if (i11 != 0) {
                            x1VarA = q1.a();
                        }
                        if ((i7 & 16) != 0) {
                            jN = s2.f9692a.a(composerD, 6).n();
                            i13 &= -57345;
                        }
                        if ((i7 & 32) != 0) {
                            jD = f0.d(jN, composerD, (i13 >> 12) & 14);
                            i13 &= -458753;
                        } else {
                            jD = j7;
                        }
                        if (i14 != 0) {
                            borderStroke3 = null;
                        } else {
                            borderStroke3 = borderStroke;
                        }
                        if (i16 != 0) {
                            fH = h.h(0);
                        } else {
                            fH = f6;
                        }
                        if (i18 != 0) {
                            mVar3 = null;
                        } else {
                            mVar3 = mVar;
                        }
                        borderStroke4 = borderStroke3;
                        f8 = fH;
                        z10 = z7;
                        x1Var3 = x1VarA;
                        j10 = jD;
                        j11 = jN;
                    }
                    composerD.J();
                    if (d.P()) {
                        d.Y(2141308794, i13, -1, "androidx.compose.material.Surface (Surface.kt:207)");
                    }
                    float fH115 = h.h(((h) composerD.p(b2.g())).getValue() + f8);
                    Modifier modifier117 = modifier2;
                    b0.d(new h2[]{m0.a().d(i0.l(j10)), b2.g().d(h.e(fH115))}, s1.v.e(-1766606150, true, new b(modifier117, x1Var3, j11, fH115, borderStroke4, f8, mVar3, z10, function0, function2), composerD, 54), composerD, h2.f19058i | 48);
                    if (d.P()) {
                        d.X();
                    }
                    j9 = j10;
                    modifier3 = modifier117;
                    x1Var2 = x1Var3;
                    j8 = j11;
                    borderStroke2 = borderStroke4;
                    f7 = f8;
                    mVar2 = mVar3;
                    z9 = z10;
                } else {
                    composerD.r();
                    modifier3 = modifier2;
                    z9 = z7;
                    x1Var2 = x1VarA;
                    j8 = jN;
                    j9 = j7;
                    borderStroke2 = borderStroke;
                    f7 = f6;
                    mVar2 = mVar;
                }
                d3VarF = composerD.F();
                if (d3VarF != null) {
                    d3VarF.a(new Function2() { // from class: b1.x4
                        public final Object invoke(Object obj, Object obj2) {
                            return z4.f(function0, modifier3, z9, x1Var2, j8, j9, borderStroke2, f7, mVar2, function2, i6, i7, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i8 |= 3072;
            x1VarA = x1Var;
            if ((i6 & 24576) == 0) {
                if ((i7 & 16) == 0) {
                    jN = j6;
                    if (composerD.A(jN)) {
                    }
                    i8 |= i23;
                } else {
                    jN = j6;
                }
                i8 |= i23;
            } else {
                jN = j6;
            }
            if ((196608 & i6) == 0) {
                int i27 = i8;
                if ((i7 & 32) == 0) {
                    i21 = 65536;
                } else {
                    i21 = 65536;
                }
                i13 = i27 | i21;
            } else {
                i13 = i8;
            }
            i14 = i7 & 64;
            if (i14 != 0) {
                i13 |= 1572864;
            } else if ((i6 & 1572864) == 0) {
                if (composerD.changed(borderStroke)) {
                    i15 = 1048576;
                } else {
                    i15 = 524288;
                }
                i13 |= i15;
            }
            i16 = i7 & 128;
            if (i16 != 0) {
                if ((i6 & 12582912) == 0) {
                    if (composerD.x(f6)) {
                        i17 = 8388608;
                    } else {
                        i17 = 4194304;
                    }
                    i13 |= i17;
                }
                i18 = i7 & 256;
                if (i18 != 0) {
                    if ((i6 & 100663296) == 0) {
                        if (composerD.changed(mVar)) {
                            i19 = 67108864;
                        } else {
                            i19 = 33554432;
                        }
                        i13 |= i19;
                    }
                    if ((i7 & 512) != 0) {
                        if ((i6 & 805306368) == 0) {
                            if (composerD.R(function2)) {
                                i20 = 536870912;
                            } else {
                                i20 = 268435456;
                            }
                            i13 |= i20;
                        }
                        if ((i13 & 306783379) != 306783378) {
                            z8 = true;
                        } else {
                            z8 = false;
                        }
                        if (composerD.g(z8, i13 & 1)) {
                            composerD.S();
                            if ((i6 & 1) != 0) {
                                if (i22 != 0) {
                                    modifier2 = Modifier.INSTANCE;
                                }
                                if (i9 != 0) {
                                    z7 = true;
                                }
                                if (i11 != 0) {
                                    x1VarA = q1.a();
                                }
                                if ((i7 & 16) != 0) {
                                    jN = s2.f9692a.a(composerD, 6).n();
                                    i13 &= -57345;
                                }
                                if ((i7 & 32) != 0) {
                                    jD = f0.d(jN, composerD, (i13 >> 12) & 14);
                                    i13 &= -458753;
                                } else {
                                    jD = j7;
                                }
                                if (i14 != 0) {
                                    borderStroke3 = null;
                                } else {
                                    borderStroke3 = borderStroke;
                                }
                                if (i16 != 0) {
                                    fH = h.h(0);
                                } else {
                                    fH = f6;
                                }
                                if (i18 != 0) {
                                    mVar3 = null;
                                } else {
                                    mVar3 = mVar;
                                }
                                borderStroke4 = borderStroke3;
                                f8 = fH;
                                z10 = z7;
                                x1Var3 = x1VarA;
                                j10 = jD;
                                j11 = jN;
                            } else {
                                if (i22 != 0) {
                                    modifier2 = Modifier.INSTANCE;
                                }
                                if (i9 != 0) {
                                    z7 = true;
                                }
                                if (i11 != 0) {
                                    x1VarA = q1.a();
                                }
                                if ((i7 & 16) != 0) {
                                    jN = s2.f9692a.a(composerD, 6).n();
                                    i13 &= -57345;
                                }
                                if ((i7 & 32) != 0) {
                                    jD = f0.d(jN, composerD, (i13 >> 12) & 14);
                                    i13 &= -458753;
                                } else {
                                    jD = j7;
                                }
                                if (i14 != 0) {
                                    borderStroke3 = null;
                                } else {
                                    borderStroke3 = borderStroke;
                                }
                                if (i16 != 0) {
                                    fH = h.h(0);
                                } else {
                                    fH = f6;
                                }
                                if (i18 != 0) {
                                    mVar3 = null;
                                } else {
                                    mVar3 = mVar;
                                }
                                borderStroke4 = borderStroke3;
                                f8 = fH;
                                z10 = z7;
                                x1Var3 = x1VarA;
                                j10 = jD;
                                j11 = jN;
                            }
                            composerD.J();
                            if (d.P()) {
                                d.Y(2141308794, i13, -1, "androidx.compose.material.Surface (Surface.kt:207)");
                            }
                            float fH116 = h.h(((h) composerD.p(b2.g())).getValue() + f8);
                            Modifier modifier118 = modifier2;
                            b0.d(new h2[]{m0.a().d(i0.l(j10)), b2.g().d(h.e(fH116))}, s1.v.e(-1766606150, true, new b(modifier118, x1Var3, j11, fH116, borderStroke4, f8, mVar3, z10, function0, function2), composerD, 54), composerD, h2.f19058i | 48);
                            if (d.P()) {
                                d.X();
                            }
                            j9 = j10;
                            modifier3 = modifier118;
                            x1Var2 = x1Var3;
                            j8 = j11;
                            borderStroke2 = borderStroke4;
                            f7 = f8;
                            mVar2 = mVar3;
                            z9 = z10;
                        } else {
                            composerD.r();
                            modifier3 = modifier2;
                            z9 = z7;
                            x1Var2 = x1VarA;
                            j8 = jN;
                            j9 = j7;
                            borderStroke2 = borderStroke;
                            f7 = f6;
                            mVar2 = mVar;
                        }
                        d3VarF = composerD.F();
                        if (d3VarF != null) {
                            d3VarF.a(new Function2() { // from class: b1.x4
                                public final Object invoke(Object obj, Object obj2) {
                                    return z4.f(function0, modifier3, z9, x1Var2, j8, j9, borderStroke2, f7, mVar2, function2, i6, i7, (Composer) obj, ((Integer) obj2).intValue());
                                }
                            });
                        }
                    }
                    i13 |= 805306368;
                    if ((i13 & 306783379) != 306783378) {
                        z8 = true;
                    } else {
                        z8 = false;
                    }
                    if (composerD.g(z8, i13 & 1)) {
                        composerD.S();
                        if ((i6 & 1) != 0) {
                            if (i22 != 0) {
                                modifier2 = Modifier.INSTANCE;
                            }
                            if (i9 != 0) {
                                z7 = true;
                            }
                            if (i11 != 0) {
                                x1VarA = q1.a();
                            }
                            if ((i7 & 16) != 0) {
                                jN = s2.f9692a.a(composerD, 6).n();
                                i13 &= -57345;
                            }
                            if ((i7 & 32) != 0) {
                                jD = f0.d(jN, composerD, (i13 >> 12) & 14);
                                i13 &= -458753;
                            } else {
                                jD = j7;
                            }
                            if (i14 != 0) {
                                borderStroke3 = null;
                            } else {
                                borderStroke3 = borderStroke;
                            }
                            if (i16 != 0) {
                                fH = h.h(0);
                            } else {
                                fH = f6;
                            }
                            if (i18 != 0) {
                                mVar3 = null;
                            } else {
                                mVar3 = mVar;
                            }
                            borderStroke4 = borderStroke3;
                            f8 = fH;
                            z10 = z7;
                            x1Var3 = x1VarA;
                            j10 = jD;
                            j11 = jN;
                        } else {
                            if (i22 != 0) {
                                modifier2 = Modifier.INSTANCE;
                            }
                            if (i9 != 0) {
                                z7 = true;
                            }
                            if (i11 != 0) {
                                x1VarA = q1.a();
                            }
                            if ((i7 & 16) != 0) {
                                jN = s2.f9692a.a(composerD, 6).n();
                                i13 &= -57345;
                            }
                            if ((i7 & 32) != 0) {
                                jD = f0.d(jN, composerD, (i13 >> 12) & 14);
                                i13 &= -458753;
                            } else {
                                jD = j7;
                            }
                            if (i14 != 0) {
                                borderStroke3 = null;
                            } else {
                                borderStroke3 = borderStroke;
                            }
                            if (i16 != 0) {
                                fH = h.h(0);
                            } else {
                                fH = f6;
                            }
                            if (i18 != 0) {
                                mVar3 = null;
                            } else {
                                mVar3 = mVar;
                            }
                            borderStroke4 = borderStroke3;
                            f8 = fH;
                            z10 = z7;
                            x1Var3 = x1VarA;
                            j10 = jD;
                            j11 = jN;
                        }
                        composerD.J();
                        if (d.P()) {
                            d.Y(2141308794, i13, -1, "androidx.compose.material.Surface (Surface.kt:207)");
                        }
                        float fH117 = h.h(((h) composerD.p(b2.g())).getValue() + f8);
                        Modifier modifier119 = modifier2;
                        b0.d(new h2[]{m0.a().d(i0.l(j10)), b2.g().d(h.e(fH117))}, s1.v.e(-1766606150, true, new b(modifier119, x1Var3, j11, fH117, borderStroke4, f8, mVar3, z10, function0, function2), composerD, 54), composerD, h2.f19058i | 48);
                        if (d.P()) {
                            d.X();
                        }
                        j9 = j10;
                        modifier3 = modifier119;
                        x1Var2 = x1Var3;
                        j8 = j11;
                        borderStroke2 = borderStroke4;
                        f7 = f8;
                        mVar2 = mVar3;
                        z9 = z10;
                    } else {
                        composerD.r();
                        modifier3 = modifier2;
                        z9 = z7;
                        x1Var2 = x1VarA;
                        j8 = jN;
                        j9 = j7;
                        borderStroke2 = borderStroke;
                        f7 = f6;
                        mVar2 = mVar;
                    }
                    d3VarF = composerD.F();
                    if (d3VarF != null) {
                        d3VarF.a(new Function2() { // from class: b1.x4
                            public final Object invoke(Object obj, Object obj2) {
                                return z4.f(function0, modifier3, z9, x1Var2, j8, j9, borderStroke2, f7, mVar2, function2, i6, i7, (Composer) obj, ((Integer) obj2).intValue());
                            }
                        });
                    }
                }
                i13 |= 100663296;
                if ((i7 & 512) != 0) {
                    if ((i6 & 805306368) == 0) {
                        if (composerD.R(function2)) {
                            i20 = 536870912;
                        } else {
                            i20 = 268435456;
                        }
                        i13 |= i20;
                    }
                    if ((i13 & 306783379) != 306783378) {
                        z8 = true;
                    } else {
                        z8 = false;
                    }
                    if (composerD.g(z8, i13 & 1)) {
                        composerD.S();
                        if ((i6 & 1) != 0) {
                            if (i22 != 0) {
                                modifier2 = Modifier.INSTANCE;
                            }
                            if (i9 != 0) {
                                z7 = true;
                            }
                            if (i11 != 0) {
                                x1VarA = q1.a();
                            }
                            if ((i7 & 16) != 0) {
                                jN = s2.f9692a.a(composerD, 6).n();
                                i13 &= -57345;
                            }
                            if ((i7 & 32) != 0) {
                                jD = f0.d(jN, composerD, (i13 >> 12) & 14);
                                i13 &= -458753;
                            } else {
                                jD = j7;
                            }
                            if (i14 != 0) {
                                borderStroke3 = null;
                            } else {
                                borderStroke3 = borderStroke;
                            }
                            if (i16 != 0) {
                                fH = h.h(0);
                            } else {
                                fH = f6;
                            }
                            if (i18 != 0) {
                                mVar3 = null;
                            } else {
                                mVar3 = mVar;
                            }
                            borderStroke4 = borderStroke3;
                            f8 = fH;
                            z10 = z7;
                            x1Var3 = x1VarA;
                            j10 = jD;
                            j11 = jN;
                        } else {
                            if (i22 != 0) {
                                modifier2 = Modifier.INSTANCE;
                            }
                            if (i9 != 0) {
                                z7 = true;
                            }
                            if (i11 != 0) {
                                x1VarA = q1.a();
                            }
                            if ((i7 & 16) != 0) {
                                jN = s2.f9692a.a(composerD, 6).n();
                                i13 &= -57345;
                            }
                            if ((i7 & 32) != 0) {
                                jD = f0.d(jN, composerD, (i13 >> 12) & 14);
                                i13 &= -458753;
                            } else {
                                jD = j7;
                            }
                            if (i14 != 0) {
                                borderStroke3 = null;
                            } else {
                                borderStroke3 = borderStroke;
                            }
                            if (i16 != 0) {
                                fH = h.h(0);
                            } else {
                                fH = f6;
                            }
                            if (i18 != 0) {
                                mVar3 = null;
                            } else {
                                mVar3 = mVar;
                            }
                            borderStroke4 = borderStroke3;
                            f8 = fH;
                            z10 = z7;
                            x1Var3 = x1VarA;
                            j10 = jD;
                            j11 = jN;
                        }
                        composerD.J();
                        if (d.P()) {
                            d.Y(2141308794, i13, -1, "androidx.compose.material.Surface (Surface.kt:207)");
                        }
                        float fH118 = h.h(((h) composerD.p(b2.g())).getValue() + f8);
                        Modifier modifier1110 = modifier2;
                        b0.d(new h2[]{m0.a().d(i0.l(j10)), b2.g().d(h.e(fH118))}, s1.v.e(-1766606150, true, new b(modifier1110, x1Var3, j11, fH118, borderStroke4, f8, mVar3, z10, function0, function2), composerD, 54), composerD, h2.f19058i | 48);
                        if (d.P()) {
                            d.X();
                        }
                        j9 = j10;
                        modifier3 = modifier1110;
                        x1Var2 = x1Var3;
                        j8 = j11;
                        borderStroke2 = borderStroke4;
                        f7 = f8;
                        mVar2 = mVar3;
                        z9 = z10;
                    } else {
                        composerD.r();
                        modifier3 = modifier2;
                        z9 = z7;
                        x1Var2 = x1VarA;
                        j8 = jN;
                        j9 = j7;
                        borderStroke2 = borderStroke;
                        f7 = f6;
                        mVar2 = mVar;
                    }
                    d3VarF = composerD.F();
                    if (d3VarF != null) {
                        d3VarF.a(new Function2() { // from class: b1.x4
                            public final Object invoke(Object obj, Object obj2) {
                                return z4.f(function0, modifier3, z9, x1Var2, j8, j9, borderStroke2, f7, mVar2, function2, i6, i7, (Composer) obj, ((Integer) obj2).intValue());
                            }
                        });
                    }
                }
                i13 |= 805306368;
                if ((i13 & 306783379) != 306783378) {
                    z8 = true;
                } else {
                    z8 = false;
                }
                if (composerD.g(z8, i13 & 1)) {
                    composerD.S();
                    if ((i6 & 1) != 0) {
                        if (i22 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        }
                        if (i9 != 0) {
                            z7 = true;
                        }
                        if (i11 != 0) {
                            x1VarA = q1.a();
                        }
                        if ((i7 & 16) != 0) {
                            jN = s2.f9692a.a(composerD, 6).n();
                            i13 &= -57345;
                        }
                        if ((i7 & 32) != 0) {
                            jD = f0.d(jN, composerD, (i13 >> 12) & 14);
                            i13 &= -458753;
                        } else {
                            jD = j7;
                        }
                        if (i14 != 0) {
                            borderStroke3 = null;
                        } else {
                            borderStroke3 = borderStroke;
                        }
                        if (i16 != 0) {
                            fH = h.h(0);
                        } else {
                            fH = f6;
                        }
                        if (i18 != 0) {
                            mVar3 = null;
                        } else {
                            mVar3 = mVar;
                        }
                        borderStroke4 = borderStroke3;
                        f8 = fH;
                        z10 = z7;
                        x1Var3 = x1VarA;
                        j10 = jD;
                        j11 = jN;
                    } else {
                        if (i22 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        }
                        if (i9 != 0) {
                            z7 = true;
                        }
                        if (i11 != 0) {
                            x1VarA = q1.a();
                        }
                        if ((i7 & 16) != 0) {
                            jN = s2.f9692a.a(composerD, 6).n();
                            i13 &= -57345;
                        }
                        if ((i7 & 32) != 0) {
                            jD = f0.d(jN, composerD, (i13 >> 12) & 14);
                            i13 &= -458753;
                        } else {
                            jD = j7;
                        }
                        if (i14 != 0) {
                            borderStroke3 = null;
                        } else {
                            borderStroke3 = borderStroke;
                        }
                        if (i16 != 0) {
                            fH = h.h(0);
                        } else {
                            fH = f6;
                        }
                        if (i18 != 0) {
                            mVar3 = null;
                        } else {
                            mVar3 = mVar;
                        }
                        borderStroke4 = borderStroke3;
                        f8 = fH;
                        z10 = z7;
                        x1Var3 = x1VarA;
                        j10 = jD;
                        j11 = jN;
                    }
                    composerD.J();
                    if (d.P()) {
                        d.Y(2141308794, i13, -1, "androidx.compose.material.Surface (Surface.kt:207)");
                    }
                    float fH119 = h.h(((h) composerD.p(b2.g())).getValue() + f8);
                    Modifier modifier1111 = modifier2;
                    b0.d(new h2[]{m0.a().d(i0.l(j10)), b2.g().d(h.e(fH119))}, s1.v.e(-1766606150, true, new b(modifier1111, x1Var3, j11, fH119, borderStroke4, f8, mVar3, z10, function0, function2), composerD, 54), composerD, h2.f19058i | 48);
                    if (d.P()) {
                        d.X();
                    }
                    j9 = j10;
                    modifier3 = modifier1111;
                    x1Var2 = x1Var3;
                    j8 = j11;
                    borderStroke2 = borderStroke4;
                    f7 = f8;
                    mVar2 = mVar3;
                    z9 = z10;
                } else {
                    composerD.r();
                    modifier3 = modifier2;
                    z9 = z7;
                    x1Var2 = x1VarA;
                    j8 = jN;
                    j9 = j7;
                    borderStroke2 = borderStroke;
                    f7 = f6;
                    mVar2 = mVar;
                }
                d3VarF = composerD.F();
                if (d3VarF != null) {
                    d3VarF.a(new Function2() { // from class: b1.x4
                        public final Object invoke(Object obj, Object obj2) {
                            return z4.f(function0, modifier3, z9, x1Var2, j8, j9, borderStroke2, f7, mVar2, function2, i6, i7, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i13 |= 12582912;
            i18 = i7 & 256;
            if (i18 != 0) {
                if ((i6 & 100663296) == 0) {
                    if (composerD.changed(mVar)) {
                        i19 = 67108864;
                    } else {
                        i19 = 33554432;
                    }
                    i13 |= i19;
                }
                if ((i7 & 512) != 0) {
                    if ((i6 & 805306368) == 0) {
                        if (composerD.R(function2)) {
                            i20 = 536870912;
                        } else {
                            i20 = 268435456;
                        }
                        i13 |= i20;
                    }
                    if ((i13 & 306783379) != 306783378) {
                        z8 = true;
                    } else {
                        z8 = false;
                    }
                    if (composerD.g(z8, i13 & 1)) {
                        composerD.S();
                        if ((i6 & 1) != 0) {
                            if (i22 != 0) {
                                modifier2 = Modifier.INSTANCE;
                            }
                            if (i9 != 0) {
                                z7 = true;
                            }
                            if (i11 != 0) {
                                x1VarA = q1.a();
                            }
                            if ((i7 & 16) != 0) {
                                jN = s2.f9692a.a(composerD, 6).n();
                                i13 &= -57345;
                            }
                            if ((i7 & 32) != 0) {
                                jD = f0.d(jN, composerD, (i13 >> 12) & 14);
                                i13 &= -458753;
                            } else {
                                jD = j7;
                            }
                            if (i14 != 0) {
                                borderStroke3 = null;
                            } else {
                                borderStroke3 = borderStroke;
                            }
                            if (i16 != 0) {
                                fH = h.h(0);
                            } else {
                                fH = f6;
                            }
                            if (i18 != 0) {
                                mVar3 = null;
                            } else {
                                mVar3 = mVar;
                            }
                            borderStroke4 = borderStroke3;
                            f8 = fH;
                            z10 = z7;
                            x1Var3 = x1VarA;
                            j10 = jD;
                            j11 = jN;
                        } else {
                            if (i22 != 0) {
                                modifier2 = Modifier.INSTANCE;
                            }
                            if (i9 != 0) {
                                z7 = true;
                            }
                            if (i11 != 0) {
                                x1VarA = q1.a();
                            }
                            if ((i7 & 16) != 0) {
                                jN = s2.f9692a.a(composerD, 6).n();
                                i13 &= -57345;
                            }
                            if ((i7 & 32) != 0) {
                                jD = f0.d(jN, composerD, (i13 >> 12) & 14);
                                i13 &= -458753;
                            } else {
                                jD = j7;
                            }
                            if (i14 != 0) {
                                borderStroke3 = null;
                            } else {
                                borderStroke3 = borderStroke;
                            }
                            if (i16 != 0) {
                                fH = h.h(0);
                            } else {
                                fH = f6;
                            }
                            if (i18 != 0) {
                                mVar3 = null;
                            } else {
                                mVar3 = mVar;
                            }
                            borderStroke4 = borderStroke3;
                            f8 = fH;
                            z10 = z7;
                            x1Var3 = x1VarA;
                            j10 = jD;
                            j11 = jN;
                        }
                        composerD.J();
                        if (d.P()) {
                            d.Y(2141308794, i13, -1, "androidx.compose.material.Surface (Surface.kt:207)");
                        }
                        float fH1110 = h.h(((h) composerD.p(b2.g())).getValue() + f8);
                        Modifier modifier1112 = modifier2;
                        b0.d(new h2[]{m0.a().d(i0.l(j10)), b2.g().d(h.e(fH1110))}, s1.v.e(-1766606150, true, new b(modifier1112, x1Var3, j11, fH1110, borderStroke4, f8, mVar3, z10, function0, function2), composerD, 54), composerD, h2.f19058i | 48);
                        if (d.P()) {
                            d.X();
                        }
                        j9 = j10;
                        modifier3 = modifier1112;
                        x1Var2 = x1Var3;
                        j8 = j11;
                        borderStroke2 = borderStroke4;
                        f7 = f8;
                        mVar2 = mVar3;
                        z9 = z10;
                    } else {
                        composerD.r();
                        modifier3 = modifier2;
                        z9 = z7;
                        x1Var2 = x1VarA;
                        j8 = jN;
                        j9 = j7;
                        borderStroke2 = borderStroke;
                        f7 = f6;
                        mVar2 = mVar;
                    }
                    d3VarF = composerD.F();
                    if (d3VarF != null) {
                        d3VarF.a(new Function2() { // from class: b1.x4
                            public final Object invoke(Object obj, Object obj2) {
                                return z4.f(function0, modifier3, z9, x1Var2, j8, j9, borderStroke2, f7, mVar2, function2, i6, i7, (Composer) obj, ((Integer) obj2).intValue());
                            }
                        });
                    }
                }
                i13 |= 805306368;
                if ((i13 & 306783379) != 306783378) {
                    z8 = true;
                } else {
                    z8 = false;
                }
                if (composerD.g(z8, i13 & 1)) {
                    composerD.S();
                    if ((i6 & 1) != 0) {
                        if (i22 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        }
                        if (i9 != 0) {
                            z7 = true;
                        }
                        if (i11 != 0) {
                            x1VarA = q1.a();
                        }
                        if ((i7 & 16) != 0) {
                            jN = s2.f9692a.a(composerD, 6).n();
                            i13 &= -57345;
                        }
                        if ((i7 & 32) != 0) {
                            jD = f0.d(jN, composerD, (i13 >> 12) & 14);
                            i13 &= -458753;
                        } else {
                            jD = j7;
                        }
                        if (i14 != 0) {
                            borderStroke3 = null;
                        } else {
                            borderStroke3 = borderStroke;
                        }
                        if (i16 != 0) {
                            fH = h.h(0);
                        } else {
                            fH = f6;
                        }
                        if (i18 != 0) {
                            mVar3 = null;
                        } else {
                            mVar3 = mVar;
                        }
                        borderStroke4 = borderStroke3;
                        f8 = fH;
                        z10 = z7;
                        x1Var3 = x1VarA;
                        j10 = jD;
                        j11 = jN;
                    } else {
                        if (i22 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        }
                        if (i9 != 0) {
                            z7 = true;
                        }
                        if (i11 != 0) {
                            x1VarA = q1.a();
                        }
                        if ((i7 & 16) != 0) {
                            jN = s2.f9692a.a(composerD, 6).n();
                            i13 &= -57345;
                        }
                        if ((i7 & 32) != 0) {
                            jD = f0.d(jN, composerD, (i13 >> 12) & 14);
                            i13 &= -458753;
                        } else {
                            jD = j7;
                        }
                        if (i14 != 0) {
                            borderStroke3 = null;
                        } else {
                            borderStroke3 = borderStroke;
                        }
                        if (i16 != 0) {
                            fH = h.h(0);
                        } else {
                            fH = f6;
                        }
                        if (i18 != 0) {
                            mVar3 = null;
                        } else {
                            mVar3 = mVar;
                        }
                        borderStroke4 = borderStroke3;
                        f8 = fH;
                        z10 = z7;
                        x1Var3 = x1VarA;
                        j10 = jD;
                        j11 = jN;
                    }
                    composerD.J();
                    if (d.P()) {
                        d.Y(2141308794, i13, -1, "androidx.compose.material.Surface (Surface.kt:207)");
                    }
                    float fH1111 = h.h(((h) composerD.p(b2.g())).getValue() + f8);
                    Modifier modifier1113 = modifier2;
                    b0.d(new h2[]{m0.a().d(i0.l(j10)), b2.g().d(h.e(fH1111))}, s1.v.e(-1766606150, true, new b(modifier1113, x1Var3, j11, fH1111, borderStroke4, f8, mVar3, z10, function0, function2), composerD, 54), composerD, h2.f19058i | 48);
                    if (d.P()) {
                        d.X();
                    }
                    j9 = j10;
                    modifier3 = modifier1113;
                    x1Var2 = x1Var3;
                    j8 = j11;
                    borderStroke2 = borderStroke4;
                    f7 = f8;
                    mVar2 = mVar3;
                    z9 = z10;
                } else {
                    composerD.r();
                    modifier3 = modifier2;
                    z9 = z7;
                    x1Var2 = x1VarA;
                    j8 = jN;
                    j9 = j7;
                    borderStroke2 = borderStroke;
                    f7 = f6;
                    mVar2 = mVar;
                }
                d3VarF = composerD.F();
                if (d3VarF != null) {
                    d3VarF.a(new Function2() { // from class: b1.x4
                        public final Object invoke(Object obj, Object obj2) {
                            return z4.f(function0, modifier3, z9, x1Var2, j8, j9, borderStroke2, f7, mVar2, function2, i6, i7, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i13 |= 100663296;
            if ((i7 & 512) != 0) {
                if ((i6 & 805306368) == 0) {
                    if (composerD.R(function2)) {
                        i20 = 536870912;
                    } else {
                        i20 = 268435456;
                    }
                    i13 |= i20;
                }
                if ((i13 & 306783379) != 306783378) {
                    z8 = true;
                } else {
                    z8 = false;
                }
                if (composerD.g(z8, i13 & 1)) {
                    composerD.S();
                    if ((i6 & 1) != 0) {
                        if (i22 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        }
                        if (i9 != 0) {
                            z7 = true;
                        }
                        if (i11 != 0) {
                            x1VarA = q1.a();
                        }
                        if ((i7 & 16) != 0) {
                            jN = s2.f9692a.a(composerD, 6).n();
                            i13 &= -57345;
                        }
                        if ((i7 & 32) != 0) {
                            jD = f0.d(jN, composerD, (i13 >> 12) & 14);
                            i13 &= -458753;
                        } else {
                            jD = j7;
                        }
                        if (i14 != 0) {
                            borderStroke3 = null;
                        } else {
                            borderStroke3 = borderStroke;
                        }
                        if (i16 != 0) {
                            fH = h.h(0);
                        } else {
                            fH = f6;
                        }
                        if (i18 != 0) {
                            mVar3 = null;
                        } else {
                            mVar3 = mVar;
                        }
                        borderStroke4 = borderStroke3;
                        f8 = fH;
                        z10 = z7;
                        x1Var3 = x1VarA;
                        j10 = jD;
                        j11 = jN;
                    } else {
                        if (i22 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        }
                        if (i9 != 0) {
                            z7 = true;
                        }
                        if (i11 != 0) {
                            x1VarA = q1.a();
                        }
                        if ((i7 & 16) != 0) {
                            jN = s2.f9692a.a(composerD, 6).n();
                            i13 &= -57345;
                        }
                        if ((i7 & 32) != 0) {
                            jD = f0.d(jN, composerD, (i13 >> 12) & 14);
                            i13 &= -458753;
                        } else {
                            jD = j7;
                        }
                        if (i14 != 0) {
                            borderStroke3 = null;
                        } else {
                            borderStroke3 = borderStroke;
                        }
                        if (i16 != 0) {
                            fH = h.h(0);
                        } else {
                            fH = f6;
                        }
                        if (i18 != 0) {
                            mVar3 = null;
                        } else {
                            mVar3 = mVar;
                        }
                        borderStroke4 = borderStroke3;
                        f8 = fH;
                        z10 = z7;
                        x1Var3 = x1VarA;
                        j10 = jD;
                        j11 = jN;
                    }
                    composerD.J();
                    if (d.P()) {
                        d.Y(2141308794, i13, -1, "androidx.compose.material.Surface (Surface.kt:207)");
                    }
                    float fH1112 = h.h(((h) composerD.p(b2.g())).getValue() + f8);
                    Modifier modifier1114 = modifier2;
                    b0.d(new h2[]{m0.a().d(i0.l(j10)), b2.g().d(h.e(fH1112))}, s1.v.e(-1766606150, true, new b(modifier1114, x1Var3, j11, fH1112, borderStroke4, f8, mVar3, z10, function0, function2), composerD, 54), composerD, h2.f19058i | 48);
                    if (d.P()) {
                        d.X();
                    }
                    j9 = j10;
                    modifier3 = modifier1114;
                    x1Var2 = x1Var3;
                    j8 = j11;
                    borderStroke2 = borderStroke4;
                    f7 = f8;
                    mVar2 = mVar3;
                    z9 = z10;
                } else {
                    composerD.r();
                    modifier3 = modifier2;
                    z9 = z7;
                    x1Var2 = x1VarA;
                    j8 = jN;
                    j9 = j7;
                    borderStroke2 = borderStroke;
                    f7 = f6;
                    mVar2 = mVar;
                }
                d3VarF = composerD.F();
                if (d3VarF != null) {
                    d3VarF.a(new Function2() { // from class: b1.x4
                        public final Object invoke(Object obj, Object obj2) {
                            return z4.f(function0, modifier3, z9, x1Var2, j8, j9, borderStroke2, f7, mVar2, function2, i6, i7, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i13 |= 805306368;
            if ((i13 & 306783379) != 306783378) {
                z8 = true;
            } else {
                z8 = false;
            }
            if (composerD.g(z8, i13 & 1)) {
                composerD.S();
                if ((i6 & 1) != 0) {
                    if (i22 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    }
                    if (i9 != 0) {
                        z7 = true;
                    }
                    if (i11 != 0) {
                        x1VarA = q1.a();
                    }
                    if ((i7 & 16) != 0) {
                        jN = s2.f9692a.a(composerD, 6).n();
                        i13 &= -57345;
                    }
                    if ((i7 & 32) != 0) {
                        jD = f0.d(jN, composerD, (i13 >> 12) & 14);
                        i13 &= -458753;
                    } else {
                        jD = j7;
                    }
                    if (i14 != 0) {
                        borderStroke3 = null;
                    } else {
                        borderStroke3 = borderStroke;
                    }
                    if (i16 != 0) {
                        fH = h.h(0);
                    } else {
                        fH = f6;
                    }
                    if (i18 != 0) {
                        mVar3 = null;
                    } else {
                        mVar3 = mVar;
                    }
                    borderStroke4 = borderStroke3;
                    f8 = fH;
                    z10 = z7;
                    x1Var3 = x1VarA;
                    j10 = jD;
                    j11 = jN;
                } else {
                    if (i22 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    }
                    if (i9 != 0) {
                        z7 = true;
                    }
                    if (i11 != 0) {
                        x1VarA = q1.a();
                    }
                    if ((i7 & 16) != 0) {
                        jN = s2.f9692a.a(composerD, 6).n();
                        i13 &= -57345;
                    }
                    if ((i7 & 32) != 0) {
                        jD = f0.d(jN, composerD, (i13 >> 12) & 14);
                        i13 &= -458753;
                    } else {
                        jD = j7;
                    }
                    if (i14 != 0) {
                        borderStroke3 = null;
                    } else {
                        borderStroke3 = borderStroke;
                    }
                    if (i16 != 0) {
                        fH = h.h(0);
                    } else {
                        fH = f6;
                    }
                    if (i18 != 0) {
                        mVar3 = null;
                    } else {
                        mVar3 = mVar;
                    }
                    borderStroke4 = borderStroke3;
                    f8 = fH;
                    z10 = z7;
                    x1Var3 = x1VarA;
                    j10 = jD;
                    j11 = jN;
                }
                composerD.J();
                if (d.P()) {
                    d.Y(2141308794, i13, -1, "androidx.compose.material.Surface (Surface.kt:207)");
                }
                float fH1113 = h.h(((h) composerD.p(b2.g())).getValue() + f8);
                Modifier modifier1115 = modifier2;
                b0.d(new h2[]{m0.a().d(i0.l(j10)), b2.g().d(h.e(fH1113))}, s1.v.e(-1766606150, true, new b(modifier1115, x1Var3, j11, fH1113, borderStroke4, f8, mVar3, z10, function0, function2), composerD, 54), composerD, h2.f19058i | 48);
                if (d.P()) {
                    d.X();
                }
                j9 = j10;
                modifier3 = modifier1115;
                x1Var2 = x1Var3;
                j8 = j11;
                borderStroke2 = borderStroke4;
                f7 = f8;
                mVar2 = mVar3;
                z9 = z10;
            } else {
                composerD.r();
                modifier3 = modifier2;
                z9 = z7;
                x1Var2 = x1VarA;
                j8 = jN;
                j9 = j7;
                borderStroke2 = borderStroke;
                f7 = f6;
                mVar2 = mVar;
            }
            d3VarF = composerD.F();
            if (d3VarF != null) {
                d3VarF.a(new Function2() { // from class: b1.x4
                    public final Object invoke(Object obj, Object obj2) {
                        return z4.f(function0, modifier3, z9, x1Var2, j8, j9, borderStroke2, f7, mVar2, function2, i6, i7, (Composer) obj, ((Integer) obj2).intValue());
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
                    x1VarA = x1Var;
                    if (composerD.changed(x1VarA)) {
                        i12 = 2048;
                    } else {
                        i12 = 1024;
                    }
                    i8 |= i12;
                }
                if ((i6 & 24576) == 0) {
                    if ((i7 & 16) == 0) {
                        jN = j6;
                        if (composerD.A(jN)) {
                        }
                        i8 |= i23;
                    } else {
                        jN = j6;
                    }
                    i8 |= i23;
                } else {
                    jN = j6;
                }
                if ((196608 & i6) == 0) {
                    int i28 = i8;
                    if ((i7 & 32) == 0) {
                        i21 = 65536;
                    } else {
                        i21 = 65536;
                    }
                    i13 = i28 | i21;
                } else {
                    i13 = i8;
                }
                i14 = i7 & 64;
                if (i14 != 0) {
                    i13 |= 1572864;
                } else if ((i6 & 1572864) == 0) {
                    if (composerD.changed(borderStroke)) {
                        i15 = 1048576;
                    } else {
                        i15 = 524288;
                    }
                    i13 |= i15;
                }
                i16 = i7 & 128;
                if (i16 != 0) {
                    if ((i6 & 12582912) == 0) {
                        if (composerD.x(f6)) {
                            i17 = 8388608;
                        } else {
                            i17 = 4194304;
                        }
                        i13 |= i17;
                    }
                    i18 = i7 & 256;
                    if (i18 != 0) {
                        if ((i6 & 100663296) == 0) {
                            if (composerD.changed(mVar)) {
                                i19 = 67108864;
                            } else {
                                i19 = 33554432;
                            }
                            i13 |= i19;
                        }
                        if ((i7 & 512) != 0) {
                            if ((i6 & 805306368) == 0) {
                                if (composerD.R(function2)) {
                                    i20 = 536870912;
                                } else {
                                    i20 = 268435456;
                                }
                                i13 |= i20;
                            }
                            if ((i13 & 306783379) != 306783378) {
                                z8 = true;
                            } else {
                                z8 = false;
                            }
                            if (composerD.g(z8, i13 & 1)) {
                                composerD.S();
                                if ((i6 & 1) != 0) {
                                    if (i22 != 0) {
                                        modifier2 = Modifier.INSTANCE;
                                    }
                                    if (i9 != 0) {
                                        z7 = true;
                                    }
                                    if (i11 != 0) {
                                        x1VarA = q1.a();
                                    }
                                    if ((i7 & 16) != 0) {
                                        jN = s2.f9692a.a(composerD, 6).n();
                                        i13 &= -57345;
                                    }
                                    if ((i7 & 32) != 0) {
                                        jD = f0.d(jN, composerD, (i13 >> 12) & 14);
                                        i13 &= -458753;
                                    } else {
                                        jD = j7;
                                    }
                                    if (i14 != 0) {
                                        borderStroke3 = null;
                                    } else {
                                        borderStroke3 = borderStroke;
                                    }
                                    if (i16 != 0) {
                                        fH = h.h(0);
                                    } else {
                                        fH = f6;
                                    }
                                    if (i18 != 0) {
                                        mVar3 = null;
                                    } else {
                                        mVar3 = mVar;
                                    }
                                    borderStroke4 = borderStroke3;
                                    f8 = fH;
                                    z10 = z7;
                                    x1Var3 = x1VarA;
                                    j10 = jD;
                                    j11 = jN;
                                } else {
                                    if (i22 != 0) {
                                        modifier2 = Modifier.INSTANCE;
                                    }
                                    if (i9 != 0) {
                                        z7 = true;
                                    }
                                    if (i11 != 0) {
                                        x1VarA = q1.a();
                                    }
                                    if ((i7 & 16) != 0) {
                                        jN = s2.f9692a.a(composerD, 6).n();
                                        i13 &= -57345;
                                    }
                                    if ((i7 & 32) != 0) {
                                        jD = f0.d(jN, composerD, (i13 >> 12) & 14);
                                        i13 &= -458753;
                                    } else {
                                        jD = j7;
                                    }
                                    if (i14 != 0) {
                                        borderStroke3 = null;
                                    } else {
                                        borderStroke3 = borderStroke;
                                    }
                                    if (i16 != 0) {
                                        fH = h.h(0);
                                    } else {
                                        fH = f6;
                                    }
                                    if (i18 != 0) {
                                        mVar3 = null;
                                    } else {
                                        mVar3 = mVar;
                                    }
                                    borderStroke4 = borderStroke3;
                                    f8 = fH;
                                    z10 = z7;
                                    x1Var3 = x1VarA;
                                    j10 = jD;
                                    j11 = jN;
                                }
                                composerD.J();
                                if (d.P()) {
                                    d.Y(2141308794, i13, -1, "androidx.compose.material.Surface (Surface.kt:207)");
                                }
                                float fH1114 = h.h(((h) composerD.p(b2.g())).getValue() + f8);
                                Modifier modifier1116 = modifier2;
                                b0.d(new h2[]{m0.a().d(i0.l(j10)), b2.g().d(h.e(fH1114))}, s1.v.e(-1766606150, true, new b(modifier1116, x1Var3, j11, fH1114, borderStroke4, f8, mVar3, z10, function0, function2), composerD, 54), composerD, h2.f19058i | 48);
                                if (d.P()) {
                                    d.X();
                                }
                                j9 = j10;
                                modifier3 = modifier1116;
                                x1Var2 = x1Var3;
                                j8 = j11;
                                borderStroke2 = borderStroke4;
                                f7 = f8;
                                mVar2 = mVar3;
                                z9 = z10;
                            } else {
                                composerD.r();
                                modifier3 = modifier2;
                                z9 = z7;
                                x1Var2 = x1VarA;
                                j8 = jN;
                                j9 = j7;
                                borderStroke2 = borderStroke;
                                f7 = f6;
                                mVar2 = mVar;
                            }
                            d3VarF = composerD.F();
                            if (d3VarF != null) {
                                d3VarF.a(new Function2() { // from class: b1.x4
                                    public final Object invoke(Object obj, Object obj2) {
                                        return z4.f(function0, modifier3, z9, x1Var2, j8, j9, borderStroke2, f7, mVar2, function2, i6, i7, (Composer) obj, ((Integer) obj2).intValue());
                                    }
                                });
                            }
                        }
                        i13 |= 805306368;
                        if ((i13 & 306783379) != 306783378) {
                            z8 = true;
                        } else {
                            z8 = false;
                        }
                        if (composerD.g(z8, i13 & 1)) {
                            composerD.S();
                            if ((i6 & 1) != 0) {
                                if (i22 != 0) {
                                    modifier2 = Modifier.INSTANCE;
                                }
                                if (i9 != 0) {
                                    z7 = true;
                                }
                                if (i11 != 0) {
                                    x1VarA = q1.a();
                                }
                                if ((i7 & 16) != 0) {
                                    jN = s2.f9692a.a(composerD, 6).n();
                                    i13 &= -57345;
                                }
                                if ((i7 & 32) != 0) {
                                    jD = f0.d(jN, composerD, (i13 >> 12) & 14);
                                    i13 &= -458753;
                                } else {
                                    jD = j7;
                                }
                                if (i14 != 0) {
                                    borderStroke3 = null;
                                } else {
                                    borderStroke3 = borderStroke;
                                }
                                if (i16 != 0) {
                                    fH = h.h(0);
                                } else {
                                    fH = f6;
                                }
                                if (i18 != 0) {
                                    mVar3 = null;
                                } else {
                                    mVar3 = mVar;
                                }
                                borderStroke4 = borderStroke3;
                                f8 = fH;
                                z10 = z7;
                                x1Var3 = x1VarA;
                                j10 = jD;
                                j11 = jN;
                            } else {
                                if (i22 != 0) {
                                    modifier2 = Modifier.INSTANCE;
                                }
                                if (i9 != 0) {
                                    z7 = true;
                                }
                                if (i11 != 0) {
                                    x1VarA = q1.a();
                                }
                                if ((i7 & 16) != 0) {
                                    jN = s2.f9692a.a(composerD, 6).n();
                                    i13 &= -57345;
                                }
                                if ((i7 & 32) != 0) {
                                    jD = f0.d(jN, composerD, (i13 >> 12) & 14);
                                    i13 &= -458753;
                                } else {
                                    jD = j7;
                                }
                                if (i14 != 0) {
                                    borderStroke3 = null;
                                } else {
                                    borderStroke3 = borderStroke;
                                }
                                if (i16 != 0) {
                                    fH = h.h(0);
                                } else {
                                    fH = f6;
                                }
                                if (i18 != 0) {
                                    mVar3 = null;
                                } else {
                                    mVar3 = mVar;
                                }
                                borderStroke4 = borderStroke3;
                                f8 = fH;
                                z10 = z7;
                                x1Var3 = x1VarA;
                                j10 = jD;
                                j11 = jN;
                            }
                            composerD.J();
                            if (d.P()) {
                                d.Y(2141308794, i13, -1, "androidx.compose.material.Surface (Surface.kt:207)");
                            }
                            float fH1115 = h.h(((h) composerD.p(b2.g())).getValue() + f8);
                            Modifier modifier1117 = modifier2;
                            b0.d(new h2[]{m0.a().d(i0.l(j10)), b2.g().d(h.e(fH1115))}, s1.v.e(-1766606150, true, new b(modifier1117, x1Var3, j11, fH1115, borderStroke4, f8, mVar3, z10, function0, function2), composerD, 54), composerD, h2.f19058i | 48);
                            if (d.P()) {
                                d.X();
                            }
                            j9 = j10;
                            modifier3 = modifier1117;
                            x1Var2 = x1Var3;
                            j8 = j11;
                            borderStroke2 = borderStroke4;
                            f7 = f8;
                            mVar2 = mVar3;
                            z9 = z10;
                        } else {
                            composerD.r();
                            modifier3 = modifier2;
                            z9 = z7;
                            x1Var2 = x1VarA;
                            j8 = jN;
                            j9 = j7;
                            borderStroke2 = borderStroke;
                            f7 = f6;
                            mVar2 = mVar;
                        }
                        d3VarF = composerD.F();
                        if (d3VarF != null) {
                            d3VarF.a(new Function2() { // from class: b1.x4
                                public final Object invoke(Object obj, Object obj2) {
                                    return z4.f(function0, modifier3, z9, x1Var2, j8, j9, borderStroke2, f7, mVar2, function2, i6, i7, (Composer) obj, ((Integer) obj2).intValue());
                                }
                            });
                        }
                    }
                    i13 |= 100663296;
                    if ((i7 & 512) != 0) {
                        if ((i6 & 805306368) == 0) {
                            if (composerD.R(function2)) {
                                i20 = 536870912;
                            } else {
                                i20 = 268435456;
                            }
                            i13 |= i20;
                        }
                        if ((i13 & 306783379) != 306783378) {
                            z8 = true;
                        } else {
                            z8 = false;
                        }
                        if (composerD.g(z8, i13 & 1)) {
                            composerD.S();
                            if ((i6 & 1) != 0) {
                                if (i22 != 0) {
                                    modifier2 = Modifier.INSTANCE;
                                }
                                if (i9 != 0) {
                                    z7 = true;
                                }
                                if (i11 != 0) {
                                    x1VarA = q1.a();
                                }
                                if ((i7 & 16) != 0) {
                                    jN = s2.f9692a.a(composerD, 6).n();
                                    i13 &= -57345;
                                }
                                if ((i7 & 32) != 0) {
                                    jD = f0.d(jN, composerD, (i13 >> 12) & 14);
                                    i13 &= -458753;
                                } else {
                                    jD = j7;
                                }
                                if (i14 != 0) {
                                    borderStroke3 = null;
                                } else {
                                    borderStroke3 = borderStroke;
                                }
                                if (i16 != 0) {
                                    fH = h.h(0);
                                } else {
                                    fH = f6;
                                }
                                if (i18 != 0) {
                                    mVar3 = null;
                                } else {
                                    mVar3 = mVar;
                                }
                                borderStroke4 = borderStroke3;
                                f8 = fH;
                                z10 = z7;
                                x1Var3 = x1VarA;
                                j10 = jD;
                                j11 = jN;
                            } else {
                                if (i22 != 0) {
                                    modifier2 = Modifier.INSTANCE;
                                }
                                if (i9 != 0) {
                                    z7 = true;
                                }
                                if (i11 != 0) {
                                    x1VarA = q1.a();
                                }
                                if ((i7 & 16) != 0) {
                                    jN = s2.f9692a.a(composerD, 6).n();
                                    i13 &= -57345;
                                }
                                if ((i7 & 32) != 0) {
                                    jD = f0.d(jN, composerD, (i13 >> 12) & 14);
                                    i13 &= -458753;
                                } else {
                                    jD = j7;
                                }
                                if (i14 != 0) {
                                    borderStroke3 = null;
                                } else {
                                    borderStroke3 = borderStroke;
                                }
                                if (i16 != 0) {
                                    fH = h.h(0);
                                } else {
                                    fH = f6;
                                }
                                if (i18 != 0) {
                                    mVar3 = null;
                                } else {
                                    mVar3 = mVar;
                                }
                                borderStroke4 = borderStroke3;
                                f8 = fH;
                                z10 = z7;
                                x1Var3 = x1VarA;
                                j10 = jD;
                                j11 = jN;
                            }
                            composerD.J();
                            if (d.P()) {
                                d.Y(2141308794, i13, -1, "androidx.compose.material.Surface (Surface.kt:207)");
                            }
                            float fH1116 = h.h(((h) composerD.p(b2.g())).getValue() + f8);
                            Modifier modifier1118 = modifier2;
                            b0.d(new h2[]{m0.a().d(i0.l(j10)), b2.g().d(h.e(fH1116))}, s1.v.e(-1766606150, true, new b(modifier1118, x1Var3, j11, fH1116, borderStroke4, f8, mVar3, z10, function0, function2), composerD, 54), composerD, h2.f19058i | 48);
                            if (d.P()) {
                                d.X();
                            }
                            j9 = j10;
                            modifier3 = modifier1118;
                            x1Var2 = x1Var3;
                            j8 = j11;
                            borderStroke2 = borderStroke4;
                            f7 = f8;
                            mVar2 = mVar3;
                            z9 = z10;
                        } else {
                            composerD.r();
                            modifier3 = modifier2;
                            z9 = z7;
                            x1Var2 = x1VarA;
                            j8 = jN;
                            j9 = j7;
                            borderStroke2 = borderStroke;
                            f7 = f6;
                            mVar2 = mVar;
                        }
                        d3VarF = composerD.F();
                        if (d3VarF != null) {
                            d3VarF.a(new Function2() { // from class: b1.x4
                                public final Object invoke(Object obj, Object obj2) {
                                    return z4.f(function0, modifier3, z9, x1Var2, j8, j9, borderStroke2, f7, mVar2, function2, i6, i7, (Composer) obj, ((Integer) obj2).intValue());
                                }
                            });
                        }
                    }
                    i13 |= 805306368;
                    if ((i13 & 306783379) != 306783378) {
                        z8 = true;
                    } else {
                        z8 = false;
                    }
                    if (composerD.g(z8, i13 & 1)) {
                        composerD.S();
                        if ((i6 & 1) != 0) {
                            if (i22 != 0) {
                                modifier2 = Modifier.INSTANCE;
                            }
                            if (i9 != 0) {
                                z7 = true;
                            }
                            if (i11 != 0) {
                                x1VarA = q1.a();
                            }
                            if ((i7 & 16) != 0) {
                                jN = s2.f9692a.a(composerD, 6).n();
                                i13 &= -57345;
                            }
                            if ((i7 & 32) != 0) {
                                jD = f0.d(jN, composerD, (i13 >> 12) & 14);
                                i13 &= -458753;
                            } else {
                                jD = j7;
                            }
                            if (i14 != 0) {
                                borderStroke3 = null;
                            } else {
                                borderStroke3 = borderStroke;
                            }
                            if (i16 != 0) {
                                fH = h.h(0);
                            } else {
                                fH = f6;
                            }
                            if (i18 != 0) {
                                mVar3 = null;
                            } else {
                                mVar3 = mVar;
                            }
                            borderStroke4 = borderStroke3;
                            f8 = fH;
                            z10 = z7;
                            x1Var3 = x1VarA;
                            j10 = jD;
                            j11 = jN;
                        } else {
                            if (i22 != 0) {
                                modifier2 = Modifier.INSTANCE;
                            }
                            if (i9 != 0) {
                                z7 = true;
                            }
                            if (i11 != 0) {
                                x1VarA = q1.a();
                            }
                            if ((i7 & 16) != 0) {
                                jN = s2.f9692a.a(composerD, 6).n();
                                i13 &= -57345;
                            }
                            if ((i7 & 32) != 0) {
                                jD = f0.d(jN, composerD, (i13 >> 12) & 14);
                                i13 &= -458753;
                            } else {
                                jD = j7;
                            }
                            if (i14 != 0) {
                                borderStroke3 = null;
                            } else {
                                borderStroke3 = borderStroke;
                            }
                            if (i16 != 0) {
                                fH = h.h(0);
                            } else {
                                fH = f6;
                            }
                            if (i18 != 0) {
                                mVar3 = null;
                            } else {
                                mVar3 = mVar;
                            }
                            borderStroke4 = borderStroke3;
                            f8 = fH;
                            z10 = z7;
                            x1Var3 = x1VarA;
                            j10 = jD;
                            j11 = jN;
                        }
                        composerD.J();
                        if (d.P()) {
                            d.Y(2141308794, i13, -1, "androidx.compose.material.Surface (Surface.kt:207)");
                        }
                        float fH1117 = h.h(((h) composerD.p(b2.g())).getValue() + f8);
                        Modifier modifier1119 = modifier2;
                        b0.d(new h2[]{m0.a().d(i0.l(j10)), b2.g().d(h.e(fH1117))}, s1.v.e(-1766606150, true, new b(modifier1119, x1Var3, j11, fH1117, borderStroke4, f8, mVar3, z10, function0, function2), composerD, 54), composerD, h2.f19058i | 48);
                        if (d.P()) {
                            d.X();
                        }
                        j9 = j10;
                        modifier3 = modifier1119;
                        x1Var2 = x1Var3;
                        j8 = j11;
                        borderStroke2 = borderStroke4;
                        f7 = f8;
                        mVar2 = mVar3;
                        z9 = z10;
                    } else {
                        composerD.r();
                        modifier3 = modifier2;
                        z9 = z7;
                        x1Var2 = x1VarA;
                        j8 = jN;
                        j9 = j7;
                        borderStroke2 = borderStroke;
                        f7 = f6;
                        mVar2 = mVar;
                    }
                    d3VarF = composerD.F();
                    if (d3VarF != null) {
                        d3VarF.a(new Function2() { // from class: b1.x4
                            public final Object invoke(Object obj, Object obj2) {
                                return z4.f(function0, modifier3, z9, x1Var2, j8, j9, borderStroke2, f7, mVar2, function2, i6, i7, (Composer) obj, ((Integer) obj2).intValue());
                            }
                        });
                    }
                }
                i13 |= 12582912;
                i18 = i7 & 256;
                if (i18 != 0) {
                    if ((i6 & 100663296) == 0) {
                        if (composerD.changed(mVar)) {
                            i19 = 67108864;
                        } else {
                            i19 = 33554432;
                        }
                        i13 |= i19;
                    }
                    if ((i7 & 512) != 0) {
                        if ((i6 & 805306368) == 0) {
                            if (composerD.R(function2)) {
                                i20 = 536870912;
                            } else {
                                i20 = 268435456;
                            }
                            i13 |= i20;
                        }
                        if ((i13 & 306783379) != 306783378) {
                            z8 = true;
                        } else {
                            z8 = false;
                        }
                        if (composerD.g(z8, i13 & 1)) {
                            composerD.S();
                            if ((i6 & 1) != 0) {
                                if (i22 != 0) {
                                    modifier2 = Modifier.INSTANCE;
                                }
                                if (i9 != 0) {
                                    z7 = true;
                                }
                                if (i11 != 0) {
                                    x1VarA = q1.a();
                                }
                                if ((i7 & 16) != 0) {
                                    jN = s2.f9692a.a(composerD, 6).n();
                                    i13 &= -57345;
                                }
                                if ((i7 & 32) != 0) {
                                    jD = f0.d(jN, composerD, (i13 >> 12) & 14);
                                    i13 &= -458753;
                                } else {
                                    jD = j7;
                                }
                                if (i14 != 0) {
                                    borderStroke3 = null;
                                } else {
                                    borderStroke3 = borderStroke;
                                }
                                if (i16 != 0) {
                                    fH = h.h(0);
                                } else {
                                    fH = f6;
                                }
                                if (i18 != 0) {
                                    mVar3 = null;
                                } else {
                                    mVar3 = mVar;
                                }
                                borderStroke4 = borderStroke3;
                                f8 = fH;
                                z10 = z7;
                                x1Var3 = x1VarA;
                                j10 = jD;
                                j11 = jN;
                            } else {
                                if (i22 != 0) {
                                    modifier2 = Modifier.INSTANCE;
                                }
                                if (i9 != 0) {
                                    z7 = true;
                                }
                                if (i11 != 0) {
                                    x1VarA = q1.a();
                                }
                                if ((i7 & 16) != 0) {
                                    jN = s2.f9692a.a(composerD, 6).n();
                                    i13 &= -57345;
                                }
                                if ((i7 & 32) != 0) {
                                    jD = f0.d(jN, composerD, (i13 >> 12) & 14);
                                    i13 &= -458753;
                                } else {
                                    jD = j7;
                                }
                                if (i14 != 0) {
                                    borderStroke3 = null;
                                } else {
                                    borderStroke3 = borderStroke;
                                }
                                if (i16 != 0) {
                                    fH = h.h(0);
                                } else {
                                    fH = f6;
                                }
                                if (i18 != 0) {
                                    mVar3 = null;
                                } else {
                                    mVar3 = mVar;
                                }
                                borderStroke4 = borderStroke3;
                                f8 = fH;
                                z10 = z7;
                                x1Var3 = x1VarA;
                                j10 = jD;
                                j11 = jN;
                            }
                            composerD.J();
                            if (d.P()) {
                                d.Y(2141308794, i13, -1, "androidx.compose.material.Surface (Surface.kt:207)");
                            }
                            float fH1118 = h.h(((h) composerD.p(b2.g())).getValue() + f8);
                            Modifier modifier11110 = modifier2;
                            b0.d(new h2[]{m0.a().d(i0.l(j10)), b2.g().d(h.e(fH1118))}, s1.v.e(-1766606150, true, new b(modifier11110, x1Var3, j11, fH1118, borderStroke4, f8, mVar3, z10, function0, function2), composerD, 54), composerD, h2.f19058i | 48);
                            if (d.P()) {
                                d.X();
                            }
                            j9 = j10;
                            modifier3 = modifier11110;
                            x1Var2 = x1Var3;
                            j8 = j11;
                            borderStroke2 = borderStroke4;
                            f7 = f8;
                            mVar2 = mVar3;
                            z9 = z10;
                        } else {
                            composerD.r();
                            modifier3 = modifier2;
                            z9 = z7;
                            x1Var2 = x1VarA;
                            j8 = jN;
                            j9 = j7;
                            borderStroke2 = borderStroke;
                            f7 = f6;
                            mVar2 = mVar;
                        }
                        d3VarF = composerD.F();
                        if (d3VarF != null) {
                            d3VarF.a(new Function2() { // from class: b1.x4
                                public final Object invoke(Object obj, Object obj2) {
                                    return z4.f(function0, modifier3, z9, x1Var2, j8, j9, borderStroke2, f7, mVar2, function2, i6, i7, (Composer) obj, ((Integer) obj2).intValue());
                                }
                            });
                        }
                    }
                    i13 |= 805306368;
                    if ((i13 & 306783379) != 306783378) {
                        z8 = true;
                    } else {
                        z8 = false;
                    }
                    if (composerD.g(z8, i13 & 1)) {
                        composerD.S();
                        if ((i6 & 1) != 0) {
                            if (i22 != 0) {
                                modifier2 = Modifier.INSTANCE;
                            }
                            if (i9 != 0) {
                                z7 = true;
                            }
                            if (i11 != 0) {
                                x1VarA = q1.a();
                            }
                            if ((i7 & 16) != 0) {
                                jN = s2.f9692a.a(composerD, 6).n();
                                i13 &= -57345;
                            }
                            if ((i7 & 32) != 0) {
                                jD = f0.d(jN, composerD, (i13 >> 12) & 14);
                                i13 &= -458753;
                            } else {
                                jD = j7;
                            }
                            if (i14 != 0) {
                                borderStroke3 = null;
                            } else {
                                borderStroke3 = borderStroke;
                            }
                            if (i16 != 0) {
                                fH = h.h(0);
                            } else {
                                fH = f6;
                            }
                            if (i18 != 0) {
                                mVar3 = null;
                            } else {
                                mVar3 = mVar;
                            }
                            borderStroke4 = borderStroke3;
                            f8 = fH;
                            z10 = z7;
                            x1Var3 = x1VarA;
                            j10 = jD;
                            j11 = jN;
                        } else {
                            if (i22 != 0) {
                                modifier2 = Modifier.INSTANCE;
                            }
                            if (i9 != 0) {
                                z7 = true;
                            }
                            if (i11 != 0) {
                                x1VarA = q1.a();
                            }
                            if ((i7 & 16) != 0) {
                                jN = s2.f9692a.a(composerD, 6).n();
                                i13 &= -57345;
                            }
                            if ((i7 & 32) != 0) {
                                jD = f0.d(jN, composerD, (i13 >> 12) & 14);
                                i13 &= -458753;
                            } else {
                                jD = j7;
                            }
                            if (i14 != 0) {
                                borderStroke3 = null;
                            } else {
                                borderStroke3 = borderStroke;
                            }
                            if (i16 != 0) {
                                fH = h.h(0);
                            } else {
                                fH = f6;
                            }
                            if (i18 != 0) {
                                mVar3 = null;
                            } else {
                                mVar3 = mVar;
                            }
                            borderStroke4 = borderStroke3;
                            f8 = fH;
                            z10 = z7;
                            x1Var3 = x1VarA;
                            j10 = jD;
                            j11 = jN;
                        }
                        composerD.J();
                        if (d.P()) {
                            d.Y(2141308794, i13, -1, "androidx.compose.material.Surface (Surface.kt:207)");
                        }
                        float fH1119 = h.h(((h) composerD.p(b2.g())).getValue() + f8);
                        Modifier modifier11111 = modifier2;
                        b0.d(new h2[]{m0.a().d(i0.l(j10)), b2.g().d(h.e(fH1119))}, s1.v.e(-1766606150, true, new b(modifier11111, x1Var3, j11, fH1119, borderStroke4, f8, mVar3, z10, function0, function2), composerD, 54), composerD, h2.f19058i | 48);
                        if (d.P()) {
                            d.X();
                        }
                        j9 = j10;
                        modifier3 = modifier11111;
                        x1Var2 = x1Var3;
                        j8 = j11;
                        borderStroke2 = borderStroke4;
                        f7 = f8;
                        mVar2 = mVar3;
                        z9 = z10;
                    } else {
                        composerD.r();
                        modifier3 = modifier2;
                        z9 = z7;
                        x1Var2 = x1VarA;
                        j8 = jN;
                        j9 = j7;
                        borderStroke2 = borderStroke;
                        f7 = f6;
                        mVar2 = mVar;
                    }
                    d3VarF = composerD.F();
                    if (d3VarF != null) {
                        d3VarF.a(new Function2() { // from class: b1.x4
                            public final Object invoke(Object obj, Object obj2) {
                                return z4.f(function0, modifier3, z9, x1Var2, j8, j9, borderStroke2, f7, mVar2, function2, i6, i7, (Composer) obj, ((Integer) obj2).intValue());
                            }
                        });
                    }
                }
                i13 |= 100663296;
                if ((i7 & 512) != 0) {
                    if ((i6 & 805306368) == 0) {
                        if (composerD.R(function2)) {
                            i20 = 536870912;
                        } else {
                            i20 = 268435456;
                        }
                        i13 |= i20;
                    }
                    if ((i13 & 306783379) != 306783378) {
                        z8 = true;
                    } else {
                        z8 = false;
                    }
                    if (composerD.g(z8, i13 & 1)) {
                        composerD.S();
                        if ((i6 & 1) != 0) {
                            if (i22 != 0) {
                                modifier2 = Modifier.INSTANCE;
                            }
                            if (i9 != 0) {
                                z7 = true;
                            }
                            if (i11 != 0) {
                                x1VarA = q1.a();
                            }
                            if ((i7 & 16) != 0) {
                                jN = s2.f9692a.a(composerD, 6).n();
                                i13 &= -57345;
                            }
                            if ((i7 & 32) != 0) {
                                jD = f0.d(jN, composerD, (i13 >> 12) & 14);
                                i13 &= -458753;
                            } else {
                                jD = j7;
                            }
                            if (i14 != 0) {
                                borderStroke3 = null;
                            } else {
                                borderStroke3 = borderStroke;
                            }
                            if (i16 != 0) {
                                fH = h.h(0);
                            } else {
                                fH = f6;
                            }
                            if (i18 != 0) {
                                mVar3 = null;
                            } else {
                                mVar3 = mVar;
                            }
                            borderStroke4 = borderStroke3;
                            f8 = fH;
                            z10 = z7;
                            x1Var3 = x1VarA;
                            j10 = jD;
                            j11 = jN;
                        } else {
                            if (i22 != 0) {
                                modifier2 = Modifier.INSTANCE;
                            }
                            if (i9 != 0) {
                                z7 = true;
                            }
                            if (i11 != 0) {
                                x1VarA = q1.a();
                            }
                            if ((i7 & 16) != 0) {
                                jN = s2.f9692a.a(composerD, 6).n();
                                i13 &= -57345;
                            }
                            if ((i7 & 32) != 0) {
                                jD = f0.d(jN, composerD, (i13 >> 12) & 14);
                                i13 &= -458753;
                            } else {
                                jD = j7;
                            }
                            if (i14 != 0) {
                                borderStroke3 = null;
                            } else {
                                borderStroke3 = borderStroke;
                            }
                            if (i16 != 0) {
                                fH = h.h(0);
                            } else {
                                fH = f6;
                            }
                            if (i18 != 0) {
                                mVar3 = null;
                            } else {
                                mVar3 = mVar;
                            }
                            borderStroke4 = borderStroke3;
                            f8 = fH;
                            z10 = z7;
                            x1Var3 = x1VarA;
                            j10 = jD;
                            j11 = jN;
                        }
                        composerD.J();
                        if (d.P()) {
                            d.Y(2141308794, i13, -1, "androidx.compose.material.Surface (Surface.kt:207)");
                        }
                        float fH11110 = h.h(((h) composerD.p(b2.g())).getValue() + f8);
                        Modifier modifier11112 = modifier2;
                        b0.d(new h2[]{m0.a().d(i0.l(j10)), b2.g().d(h.e(fH11110))}, s1.v.e(-1766606150, true, new b(modifier11112, x1Var3, j11, fH11110, borderStroke4, f8, mVar3, z10, function0, function2), composerD, 54), composerD, h2.f19058i | 48);
                        if (d.P()) {
                            d.X();
                        }
                        j9 = j10;
                        modifier3 = modifier11112;
                        x1Var2 = x1Var3;
                        j8 = j11;
                        borderStroke2 = borderStroke4;
                        f7 = f8;
                        mVar2 = mVar3;
                        z9 = z10;
                    } else {
                        composerD.r();
                        modifier3 = modifier2;
                        z9 = z7;
                        x1Var2 = x1VarA;
                        j8 = jN;
                        j9 = j7;
                        borderStroke2 = borderStroke;
                        f7 = f6;
                        mVar2 = mVar;
                    }
                    d3VarF = composerD.F();
                    if (d3VarF != null) {
                        d3VarF.a(new Function2() { // from class: b1.x4
                            public final Object invoke(Object obj, Object obj2) {
                                return z4.f(function0, modifier3, z9, x1Var2, j8, j9, borderStroke2, f7, mVar2, function2, i6, i7, (Composer) obj, ((Integer) obj2).intValue());
                            }
                        });
                    }
                }
                i13 |= 805306368;
                if ((i13 & 306783379) != 306783378) {
                    z8 = true;
                } else {
                    z8 = false;
                }
                if (composerD.g(z8, i13 & 1)) {
                    composerD.S();
                    if ((i6 & 1) != 0) {
                        if (i22 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        }
                        if (i9 != 0) {
                            z7 = true;
                        }
                        if (i11 != 0) {
                            x1VarA = q1.a();
                        }
                        if ((i7 & 16) != 0) {
                            jN = s2.f9692a.a(composerD, 6).n();
                            i13 &= -57345;
                        }
                        if ((i7 & 32) != 0) {
                            jD = f0.d(jN, composerD, (i13 >> 12) & 14);
                            i13 &= -458753;
                        } else {
                            jD = j7;
                        }
                        if (i14 != 0) {
                            borderStroke3 = null;
                        } else {
                            borderStroke3 = borderStroke;
                        }
                        if (i16 != 0) {
                            fH = h.h(0);
                        } else {
                            fH = f6;
                        }
                        if (i18 != 0) {
                            mVar3 = null;
                        } else {
                            mVar3 = mVar;
                        }
                        borderStroke4 = borderStroke3;
                        f8 = fH;
                        z10 = z7;
                        x1Var3 = x1VarA;
                        j10 = jD;
                        j11 = jN;
                    } else {
                        if (i22 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        }
                        if (i9 != 0) {
                            z7 = true;
                        }
                        if (i11 != 0) {
                            x1VarA = q1.a();
                        }
                        if ((i7 & 16) != 0) {
                            jN = s2.f9692a.a(composerD, 6).n();
                            i13 &= -57345;
                        }
                        if ((i7 & 32) != 0) {
                            jD = f0.d(jN, composerD, (i13 >> 12) & 14);
                            i13 &= -458753;
                        } else {
                            jD = j7;
                        }
                        if (i14 != 0) {
                            borderStroke3 = null;
                        } else {
                            borderStroke3 = borderStroke;
                        }
                        if (i16 != 0) {
                            fH = h.h(0);
                        } else {
                            fH = f6;
                        }
                        if (i18 != 0) {
                            mVar3 = null;
                        } else {
                            mVar3 = mVar;
                        }
                        borderStroke4 = borderStroke3;
                        f8 = fH;
                        z10 = z7;
                        x1Var3 = x1VarA;
                        j10 = jD;
                        j11 = jN;
                    }
                    composerD.J();
                    if (d.P()) {
                        d.Y(2141308794, i13, -1, "androidx.compose.material.Surface (Surface.kt:207)");
                    }
                    float fH11111 = h.h(((h) composerD.p(b2.g())).getValue() + f8);
                    Modifier modifier11113 = modifier2;
                    b0.d(new h2[]{m0.a().d(i0.l(j10)), b2.g().d(h.e(fH11111))}, s1.v.e(-1766606150, true, new b(modifier11113, x1Var3, j11, fH11111, borderStroke4, f8, mVar3, z10, function0, function2), composerD, 54), composerD, h2.f19058i | 48);
                    if (d.P()) {
                        d.X();
                    }
                    j9 = j10;
                    modifier3 = modifier11113;
                    x1Var2 = x1Var3;
                    j8 = j11;
                    borderStroke2 = borderStroke4;
                    f7 = f8;
                    mVar2 = mVar3;
                    z9 = z10;
                } else {
                    composerD.r();
                    modifier3 = modifier2;
                    z9 = z7;
                    x1Var2 = x1VarA;
                    j8 = jN;
                    j9 = j7;
                    borderStroke2 = borderStroke;
                    f7 = f6;
                    mVar2 = mVar;
                }
                d3VarF = composerD.F();
                if (d3VarF != null) {
                    d3VarF.a(new Function2() { // from class: b1.x4
                        public final Object invoke(Object obj, Object obj2) {
                            return z4.f(function0, modifier3, z9, x1Var2, j8, j9, borderStroke2, f7, mVar2, function2, i6, i7, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i8 |= 3072;
            x1VarA = x1Var;
            if ((i6 & 24576) == 0) {
                if ((i7 & 16) == 0) {
                    jN = j6;
                    if (composerD.A(jN)) {
                    }
                    i8 |= i23;
                } else {
                    jN = j6;
                }
                i8 |= i23;
            } else {
                jN = j6;
            }
            if ((196608 & i6) == 0) {
                int i29 = i8;
                if ((i7 & 32) == 0) {
                    i21 = 65536;
                } else {
                    i21 = 65536;
                }
                i13 = i29 | i21;
            } else {
                i13 = i8;
            }
            i14 = i7 & 64;
            if (i14 != 0) {
                i13 |= 1572864;
            } else if ((i6 & 1572864) == 0) {
                if (composerD.changed(borderStroke)) {
                    i15 = 1048576;
                } else {
                    i15 = 524288;
                }
                i13 |= i15;
            }
            i16 = i7 & 128;
            if (i16 != 0) {
                if ((i6 & 12582912) == 0) {
                    if (composerD.x(f6)) {
                        i17 = 8388608;
                    } else {
                        i17 = 4194304;
                    }
                    i13 |= i17;
                }
                i18 = i7 & 256;
                if (i18 != 0) {
                    if ((i6 & 100663296) == 0) {
                        if (composerD.changed(mVar)) {
                            i19 = 67108864;
                        } else {
                            i19 = 33554432;
                        }
                        i13 |= i19;
                    }
                    if ((i7 & 512) != 0) {
                        if ((i6 & 805306368) == 0) {
                            if (composerD.R(function2)) {
                                i20 = 536870912;
                            } else {
                                i20 = 268435456;
                            }
                            i13 |= i20;
                        }
                        if ((i13 & 306783379) != 306783378) {
                            z8 = true;
                        } else {
                            z8 = false;
                        }
                        if (composerD.g(z8, i13 & 1)) {
                            composerD.S();
                            if ((i6 & 1) != 0) {
                                if (i22 != 0) {
                                    modifier2 = Modifier.INSTANCE;
                                }
                                if (i9 != 0) {
                                    z7 = true;
                                }
                                if (i11 != 0) {
                                    x1VarA = q1.a();
                                }
                                if ((i7 & 16) != 0) {
                                    jN = s2.f9692a.a(composerD, 6).n();
                                    i13 &= -57345;
                                }
                                if ((i7 & 32) != 0) {
                                    jD = f0.d(jN, composerD, (i13 >> 12) & 14);
                                    i13 &= -458753;
                                } else {
                                    jD = j7;
                                }
                                if (i14 != 0) {
                                    borderStroke3 = null;
                                } else {
                                    borderStroke3 = borderStroke;
                                }
                                if (i16 != 0) {
                                    fH = h.h(0);
                                } else {
                                    fH = f6;
                                }
                                if (i18 != 0) {
                                    mVar3 = null;
                                } else {
                                    mVar3 = mVar;
                                }
                                borderStroke4 = borderStroke3;
                                f8 = fH;
                                z10 = z7;
                                x1Var3 = x1VarA;
                                j10 = jD;
                                j11 = jN;
                            } else {
                                if (i22 != 0) {
                                    modifier2 = Modifier.INSTANCE;
                                }
                                if (i9 != 0) {
                                    z7 = true;
                                }
                                if (i11 != 0) {
                                    x1VarA = q1.a();
                                }
                                if ((i7 & 16) != 0) {
                                    jN = s2.f9692a.a(composerD, 6).n();
                                    i13 &= -57345;
                                }
                                if ((i7 & 32) != 0) {
                                    jD = f0.d(jN, composerD, (i13 >> 12) & 14);
                                    i13 &= -458753;
                                } else {
                                    jD = j7;
                                }
                                if (i14 != 0) {
                                    borderStroke3 = null;
                                } else {
                                    borderStroke3 = borderStroke;
                                }
                                if (i16 != 0) {
                                    fH = h.h(0);
                                } else {
                                    fH = f6;
                                }
                                if (i18 != 0) {
                                    mVar3 = null;
                                } else {
                                    mVar3 = mVar;
                                }
                                borderStroke4 = borderStroke3;
                                f8 = fH;
                                z10 = z7;
                                x1Var3 = x1VarA;
                                j10 = jD;
                                j11 = jN;
                            }
                            composerD.J();
                            if (d.P()) {
                                d.Y(2141308794, i13, -1, "androidx.compose.material.Surface (Surface.kt:207)");
                            }
                            float fH11112 = h.h(((h) composerD.p(b2.g())).getValue() + f8);
                            Modifier modifier11114 = modifier2;
                            b0.d(new h2[]{m0.a().d(i0.l(j10)), b2.g().d(h.e(fH11112))}, s1.v.e(-1766606150, true, new b(modifier11114, x1Var3, j11, fH11112, borderStroke4, f8, mVar3, z10, function0, function2), composerD, 54), composerD, h2.f19058i | 48);
                            if (d.P()) {
                                d.X();
                            }
                            j9 = j10;
                            modifier3 = modifier11114;
                            x1Var2 = x1Var3;
                            j8 = j11;
                            borderStroke2 = borderStroke4;
                            f7 = f8;
                            mVar2 = mVar3;
                            z9 = z10;
                        } else {
                            composerD.r();
                            modifier3 = modifier2;
                            z9 = z7;
                            x1Var2 = x1VarA;
                            j8 = jN;
                            j9 = j7;
                            borderStroke2 = borderStroke;
                            f7 = f6;
                            mVar2 = mVar;
                        }
                        d3VarF = composerD.F();
                        if (d3VarF != null) {
                            d3VarF.a(new Function2() { // from class: b1.x4
                                public final Object invoke(Object obj, Object obj2) {
                                    return z4.f(function0, modifier3, z9, x1Var2, j8, j9, borderStroke2, f7, mVar2, function2, i6, i7, (Composer) obj, ((Integer) obj2).intValue());
                                }
                            });
                        }
                    }
                    i13 |= 805306368;
                    if ((i13 & 306783379) != 306783378) {
                        z8 = true;
                    } else {
                        z8 = false;
                    }
                    if (composerD.g(z8, i13 & 1)) {
                        composerD.S();
                        if ((i6 & 1) != 0) {
                            if (i22 != 0) {
                                modifier2 = Modifier.INSTANCE;
                            }
                            if (i9 != 0) {
                                z7 = true;
                            }
                            if (i11 != 0) {
                                x1VarA = q1.a();
                            }
                            if ((i7 & 16) != 0) {
                                jN = s2.f9692a.a(composerD, 6).n();
                                i13 &= -57345;
                            }
                            if ((i7 & 32) != 0) {
                                jD = f0.d(jN, composerD, (i13 >> 12) & 14);
                                i13 &= -458753;
                            } else {
                                jD = j7;
                            }
                            if (i14 != 0) {
                                borderStroke3 = null;
                            } else {
                                borderStroke3 = borderStroke;
                            }
                            if (i16 != 0) {
                                fH = h.h(0);
                            } else {
                                fH = f6;
                            }
                            if (i18 != 0) {
                                mVar3 = null;
                            } else {
                                mVar3 = mVar;
                            }
                            borderStroke4 = borderStroke3;
                            f8 = fH;
                            z10 = z7;
                            x1Var3 = x1VarA;
                            j10 = jD;
                            j11 = jN;
                        } else {
                            if (i22 != 0) {
                                modifier2 = Modifier.INSTANCE;
                            }
                            if (i9 != 0) {
                                z7 = true;
                            }
                            if (i11 != 0) {
                                x1VarA = q1.a();
                            }
                            if ((i7 & 16) != 0) {
                                jN = s2.f9692a.a(composerD, 6).n();
                                i13 &= -57345;
                            }
                            if ((i7 & 32) != 0) {
                                jD = f0.d(jN, composerD, (i13 >> 12) & 14);
                                i13 &= -458753;
                            } else {
                                jD = j7;
                            }
                            if (i14 != 0) {
                                borderStroke3 = null;
                            } else {
                                borderStroke3 = borderStroke;
                            }
                            if (i16 != 0) {
                                fH = h.h(0);
                            } else {
                                fH = f6;
                            }
                            if (i18 != 0) {
                                mVar3 = null;
                            } else {
                                mVar3 = mVar;
                            }
                            borderStroke4 = borderStroke3;
                            f8 = fH;
                            z10 = z7;
                            x1Var3 = x1VarA;
                            j10 = jD;
                            j11 = jN;
                        }
                        composerD.J();
                        if (d.P()) {
                            d.Y(2141308794, i13, -1, "androidx.compose.material.Surface (Surface.kt:207)");
                        }
                        float fH11113 = h.h(((h) composerD.p(b2.g())).getValue() + f8);
                        Modifier modifier11115 = modifier2;
                        b0.d(new h2[]{m0.a().d(i0.l(j10)), b2.g().d(h.e(fH11113))}, s1.v.e(-1766606150, true, new b(modifier11115, x1Var3, j11, fH11113, borderStroke4, f8, mVar3, z10, function0, function2), composerD, 54), composerD, h2.f19058i | 48);
                        if (d.P()) {
                            d.X();
                        }
                        j9 = j10;
                        modifier3 = modifier11115;
                        x1Var2 = x1Var3;
                        j8 = j11;
                        borderStroke2 = borderStroke4;
                        f7 = f8;
                        mVar2 = mVar3;
                        z9 = z10;
                    } else {
                        composerD.r();
                        modifier3 = modifier2;
                        z9 = z7;
                        x1Var2 = x1VarA;
                        j8 = jN;
                        j9 = j7;
                        borderStroke2 = borderStroke;
                        f7 = f6;
                        mVar2 = mVar;
                    }
                    d3VarF = composerD.F();
                    if (d3VarF != null) {
                        d3VarF.a(new Function2() { // from class: b1.x4
                            public final Object invoke(Object obj, Object obj2) {
                                return z4.f(function0, modifier3, z9, x1Var2, j8, j9, borderStroke2, f7, mVar2, function2, i6, i7, (Composer) obj, ((Integer) obj2).intValue());
                            }
                        });
                    }
                }
                i13 |= 100663296;
                if ((i7 & 512) != 0) {
                    if ((i6 & 805306368) == 0) {
                        if (composerD.R(function2)) {
                            i20 = 536870912;
                        } else {
                            i20 = 268435456;
                        }
                        i13 |= i20;
                    }
                    if ((i13 & 306783379) != 306783378) {
                        z8 = true;
                    } else {
                        z8 = false;
                    }
                    if (composerD.g(z8, i13 & 1)) {
                        composerD.S();
                        if ((i6 & 1) != 0) {
                            if (i22 != 0) {
                                modifier2 = Modifier.INSTANCE;
                            }
                            if (i9 != 0) {
                                z7 = true;
                            }
                            if (i11 != 0) {
                                x1VarA = q1.a();
                            }
                            if ((i7 & 16) != 0) {
                                jN = s2.f9692a.a(composerD, 6).n();
                                i13 &= -57345;
                            }
                            if ((i7 & 32) != 0) {
                                jD = f0.d(jN, composerD, (i13 >> 12) & 14);
                                i13 &= -458753;
                            } else {
                                jD = j7;
                            }
                            if (i14 != 0) {
                                borderStroke3 = null;
                            } else {
                                borderStroke3 = borderStroke;
                            }
                            if (i16 != 0) {
                                fH = h.h(0);
                            } else {
                                fH = f6;
                            }
                            if (i18 != 0) {
                                mVar3 = null;
                            } else {
                                mVar3 = mVar;
                            }
                            borderStroke4 = borderStroke3;
                            f8 = fH;
                            z10 = z7;
                            x1Var3 = x1VarA;
                            j10 = jD;
                            j11 = jN;
                        } else {
                            if (i22 != 0) {
                                modifier2 = Modifier.INSTANCE;
                            }
                            if (i9 != 0) {
                                z7 = true;
                            }
                            if (i11 != 0) {
                                x1VarA = q1.a();
                            }
                            if ((i7 & 16) != 0) {
                                jN = s2.f9692a.a(composerD, 6).n();
                                i13 &= -57345;
                            }
                            if ((i7 & 32) != 0) {
                                jD = f0.d(jN, composerD, (i13 >> 12) & 14);
                                i13 &= -458753;
                            } else {
                                jD = j7;
                            }
                            if (i14 != 0) {
                                borderStroke3 = null;
                            } else {
                                borderStroke3 = borderStroke;
                            }
                            if (i16 != 0) {
                                fH = h.h(0);
                            } else {
                                fH = f6;
                            }
                            if (i18 != 0) {
                                mVar3 = null;
                            } else {
                                mVar3 = mVar;
                            }
                            borderStroke4 = borderStroke3;
                            f8 = fH;
                            z10 = z7;
                            x1Var3 = x1VarA;
                            j10 = jD;
                            j11 = jN;
                        }
                        composerD.J();
                        if (d.P()) {
                            d.Y(2141308794, i13, -1, "androidx.compose.material.Surface (Surface.kt:207)");
                        }
                        float fH11114 = h.h(((h) composerD.p(b2.g())).getValue() + f8);
                        Modifier modifier11116 = modifier2;
                        b0.d(new h2[]{m0.a().d(i0.l(j10)), b2.g().d(h.e(fH11114))}, s1.v.e(-1766606150, true, new b(modifier11116, x1Var3, j11, fH11114, borderStroke4, f8, mVar3, z10, function0, function2), composerD, 54), composerD, h2.f19058i | 48);
                        if (d.P()) {
                            d.X();
                        }
                        j9 = j10;
                        modifier3 = modifier11116;
                        x1Var2 = x1Var3;
                        j8 = j11;
                        borderStroke2 = borderStroke4;
                        f7 = f8;
                        mVar2 = mVar3;
                        z9 = z10;
                    } else {
                        composerD.r();
                        modifier3 = modifier2;
                        z9 = z7;
                        x1Var2 = x1VarA;
                        j8 = jN;
                        j9 = j7;
                        borderStroke2 = borderStroke;
                        f7 = f6;
                        mVar2 = mVar;
                    }
                    d3VarF = composerD.F();
                    if (d3VarF != null) {
                        d3VarF.a(new Function2() { // from class: b1.x4
                            public final Object invoke(Object obj, Object obj2) {
                                return z4.f(function0, modifier3, z9, x1Var2, j8, j9, borderStroke2, f7, mVar2, function2, i6, i7, (Composer) obj, ((Integer) obj2).intValue());
                            }
                        });
                    }
                }
                i13 |= 805306368;
                if ((i13 & 306783379) != 306783378) {
                    z8 = true;
                } else {
                    z8 = false;
                }
                if (composerD.g(z8, i13 & 1)) {
                    composerD.S();
                    if ((i6 & 1) != 0) {
                        if (i22 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        }
                        if (i9 != 0) {
                            z7 = true;
                        }
                        if (i11 != 0) {
                            x1VarA = q1.a();
                        }
                        if ((i7 & 16) != 0) {
                            jN = s2.f9692a.a(composerD, 6).n();
                            i13 &= -57345;
                        }
                        if ((i7 & 32) != 0) {
                            jD = f0.d(jN, composerD, (i13 >> 12) & 14);
                            i13 &= -458753;
                        } else {
                            jD = j7;
                        }
                        if (i14 != 0) {
                            borderStroke3 = null;
                        } else {
                            borderStroke3 = borderStroke;
                        }
                        if (i16 != 0) {
                            fH = h.h(0);
                        } else {
                            fH = f6;
                        }
                        if (i18 != 0) {
                            mVar3 = null;
                        } else {
                            mVar3 = mVar;
                        }
                        borderStroke4 = borderStroke3;
                        f8 = fH;
                        z10 = z7;
                        x1Var3 = x1VarA;
                        j10 = jD;
                        j11 = jN;
                    } else {
                        if (i22 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        }
                        if (i9 != 0) {
                            z7 = true;
                        }
                        if (i11 != 0) {
                            x1VarA = q1.a();
                        }
                        if ((i7 & 16) != 0) {
                            jN = s2.f9692a.a(composerD, 6).n();
                            i13 &= -57345;
                        }
                        if ((i7 & 32) != 0) {
                            jD = f0.d(jN, composerD, (i13 >> 12) & 14);
                            i13 &= -458753;
                        } else {
                            jD = j7;
                        }
                        if (i14 != 0) {
                            borderStroke3 = null;
                        } else {
                            borderStroke3 = borderStroke;
                        }
                        if (i16 != 0) {
                            fH = h.h(0);
                        } else {
                            fH = f6;
                        }
                        if (i18 != 0) {
                            mVar3 = null;
                        } else {
                            mVar3 = mVar;
                        }
                        borderStroke4 = borderStroke3;
                        f8 = fH;
                        z10 = z7;
                        x1Var3 = x1VarA;
                        j10 = jD;
                        j11 = jN;
                    }
                    composerD.J();
                    if (d.P()) {
                        d.Y(2141308794, i13, -1, "androidx.compose.material.Surface (Surface.kt:207)");
                    }
                    float fH11115 = h.h(((h) composerD.p(b2.g())).getValue() + f8);
                    Modifier modifier11117 = modifier2;
                    b0.d(new h2[]{m0.a().d(i0.l(j10)), b2.g().d(h.e(fH11115))}, s1.v.e(-1766606150, true, new b(modifier11117, x1Var3, j11, fH11115, borderStroke4, f8, mVar3, z10, function0, function2), composerD, 54), composerD, h2.f19058i | 48);
                    if (d.P()) {
                        d.X();
                    }
                    j9 = j10;
                    modifier3 = modifier11117;
                    x1Var2 = x1Var3;
                    j8 = j11;
                    borderStroke2 = borderStroke4;
                    f7 = f8;
                    mVar2 = mVar3;
                    z9 = z10;
                } else {
                    composerD.r();
                    modifier3 = modifier2;
                    z9 = z7;
                    x1Var2 = x1VarA;
                    j8 = jN;
                    j9 = j7;
                    borderStroke2 = borderStroke;
                    f7 = f6;
                    mVar2 = mVar;
                }
                d3VarF = composerD.F();
                if (d3VarF != null) {
                    d3VarF.a(new Function2() { // from class: b1.x4
                        public final Object invoke(Object obj, Object obj2) {
                            return z4.f(function0, modifier3, z9, x1Var2, j8, j9, borderStroke2, f7, mVar2, function2, i6, i7, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i13 |= 12582912;
            i18 = i7 & 256;
            if (i18 != 0) {
                if ((i6 & 100663296) == 0) {
                    if (composerD.changed(mVar)) {
                        i19 = 67108864;
                    } else {
                        i19 = 33554432;
                    }
                    i13 |= i19;
                }
                if ((i7 & 512) != 0) {
                    if ((i6 & 805306368) == 0) {
                        if (composerD.R(function2)) {
                            i20 = 536870912;
                        } else {
                            i20 = 268435456;
                        }
                        i13 |= i20;
                    }
                    if ((i13 & 306783379) != 306783378) {
                        z8 = true;
                    } else {
                        z8 = false;
                    }
                    if (composerD.g(z8, i13 & 1)) {
                        composerD.S();
                        if ((i6 & 1) != 0) {
                            if (i22 != 0) {
                                modifier2 = Modifier.INSTANCE;
                            }
                            if (i9 != 0) {
                                z7 = true;
                            }
                            if (i11 != 0) {
                                x1VarA = q1.a();
                            }
                            if ((i7 & 16) != 0) {
                                jN = s2.f9692a.a(composerD, 6).n();
                                i13 &= -57345;
                            }
                            if ((i7 & 32) != 0) {
                                jD = f0.d(jN, composerD, (i13 >> 12) & 14);
                                i13 &= -458753;
                            } else {
                                jD = j7;
                            }
                            if (i14 != 0) {
                                borderStroke3 = null;
                            } else {
                                borderStroke3 = borderStroke;
                            }
                            if (i16 != 0) {
                                fH = h.h(0);
                            } else {
                                fH = f6;
                            }
                            if (i18 != 0) {
                                mVar3 = null;
                            } else {
                                mVar3 = mVar;
                            }
                            borderStroke4 = borderStroke3;
                            f8 = fH;
                            z10 = z7;
                            x1Var3 = x1VarA;
                            j10 = jD;
                            j11 = jN;
                        } else {
                            if (i22 != 0) {
                                modifier2 = Modifier.INSTANCE;
                            }
                            if (i9 != 0) {
                                z7 = true;
                            }
                            if (i11 != 0) {
                                x1VarA = q1.a();
                            }
                            if ((i7 & 16) != 0) {
                                jN = s2.f9692a.a(composerD, 6).n();
                                i13 &= -57345;
                            }
                            if ((i7 & 32) != 0) {
                                jD = f0.d(jN, composerD, (i13 >> 12) & 14);
                                i13 &= -458753;
                            } else {
                                jD = j7;
                            }
                            if (i14 != 0) {
                                borderStroke3 = null;
                            } else {
                                borderStroke3 = borderStroke;
                            }
                            if (i16 != 0) {
                                fH = h.h(0);
                            } else {
                                fH = f6;
                            }
                            if (i18 != 0) {
                                mVar3 = null;
                            } else {
                                mVar3 = mVar;
                            }
                            borderStroke4 = borderStroke3;
                            f8 = fH;
                            z10 = z7;
                            x1Var3 = x1VarA;
                            j10 = jD;
                            j11 = jN;
                        }
                        composerD.J();
                        if (d.P()) {
                            d.Y(2141308794, i13, -1, "androidx.compose.material.Surface (Surface.kt:207)");
                        }
                        float fH11116 = h.h(((h) composerD.p(b2.g())).getValue() + f8);
                        Modifier modifier11118 = modifier2;
                        b0.d(new h2[]{m0.a().d(i0.l(j10)), b2.g().d(h.e(fH11116))}, s1.v.e(-1766606150, true, new b(modifier11118, x1Var3, j11, fH11116, borderStroke4, f8, mVar3, z10, function0, function2), composerD, 54), composerD, h2.f19058i | 48);
                        if (d.P()) {
                            d.X();
                        }
                        j9 = j10;
                        modifier3 = modifier11118;
                        x1Var2 = x1Var3;
                        j8 = j11;
                        borderStroke2 = borderStroke4;
                        f7 = f8;
                        mVar2 = mVar3;
                        z9 = z10;
                    } else {
                        composerD.r();
                        modifier3 = modifier2;
                        z9 = z7;
                        x1Var2 = x1VarA;
                        j8 = jN;
                        j9 = j7;
                        borderStroke2 = borderStroke;
                        f7 = f6;
                        mVar2 = mVar;
                    }
                    d3VarF = composerD.F();
                    if (d3VarF != null) {
                        d3VarF.a(new Function2() { // from class: b1.x4
                            public final Object invoke(Object obj, Object obj2) {
                                return z4.f(function0, modifier3, z9, x1Var2, j8, j9, borderStroke2, f7, mVar2, function2, i6, i7, (Composer) obj, ((Integer) obj2).intValue());
                            }
                        });
                    }
                }
                i13 |= 805306368;
                if ((i13 & 306783379) != 306783378) {
                    z8 = true;
                } else {
                    z8 = false;
                }
                if (composerD.g(z8, i13 & 1)) {
                    composerD.S();
                    if ((i6 & 1) != 0) {
                        if (i22 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        }
                        if (i9 != 0) {
                            z7 = true;
                        }
                        if (i11 != 0) {
                            x1VarA = q1.a();
                        }
                        if ((i7 & 16) != 0) {
                            jN = s2.f9692a.a(composerD, 6).n();
                            i13 &= -57345;
                        }
                        if ((i7 & 32) != 0) {
                            jD = f0.d(jN, composerD, (i13 >> 12) & 14);
                            i13 &= -458753;
                        } else {
                            jD = j7;
                        }
                        if (i14 != 0) {
                            borderStroke3 = null;
                        } else {
                            borderStroke3 = borderStroke;
                        }
                        if (i16 != 0) {
                            fH = h.h(0);
                        } else {
                            fH = f6;
                        }
                        if (i18 != 0) {
                            mVar3 = null;
                        } else {
                            mVar3 = mVar;
                        }
                        borderStroke4 = borderStroke3;
                        f8 = fH;
                        z10 = z7;
                        x1Var3 = x1VarA;
                        j10 = jD;
                        j11 = jN;
                    } else {
                        if (i22 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        }
                        if (i9 != 0) {
                            z7 = true;
                        }
                        if (i11 != 0) {
                            x1VarA = q1.a();
                        }
                        if ((i7 & 16) != 0) {
                            jN = s2.f9692a.a(composerD, 6).n();
                            i13 &= -57345;
                        }
                        if ((i7 & 32) != 0) {
                            jD = f0.d(jN, composerD, (i13 >> 12) & 14);
                            i13 &= -458753;
                        } else {
                            jD = j7;
                        }
                        if (i14 != 0) {
                            borderStroke3 = null;
                        } else {
                            borderStroke3 = borderStroke;
                        }
                        if (i16 != 0) {
                            fH = h.h(0);
                        } else {
                            fH = f6;
                        }
                        if (i18 != 0) {
                            mVar3 = null;
                        } else {
                            mVar3 = mVar;
                        }
                        borderStroke4 = borderStroke3;
                        f8 = fH;
                        z10 = z7;
                        x1Var3 = x1VarA;
                        j10 = jD;
                        j11 = jN;
                    }
                    composerD.J();
                    if (d.P()) {
                        d.Y(2141308794, i13, -1, "androidx.compose.material.Surface (Surface.kt:207)");
                    }
                    float fH11117 = h.h(((h) composerD.p(b2.g())).getValue() + f8);
                    Modifier modifier11119 = modifier2;
                    b0.d(new h2[]{m0.a().d(i0.l(j10)), b2.g().d(h.e(fH11117))}, s1.v.e(-1766606150, true, new b(modifier11119, x1Var3, j11, fH11117, borderStroke4, f8, mVar3, z10, function0, function2), composerD, 54), composerD, h2.f19058i | 48);
                    if (d.P()) {
                        d.X();
                    }
                    j9 = j10;
                    modifier3 = modifier11119;
                    x1Var2 = x1Var3;
                    j8 = j11;
                    borderStroke2 = borderStroke4;
                    f7 = f8;
                    mVar2 = mVar3;
                    z9 = z10;
                } else {
                    composerD.r();
                    modifier3 = modifier2;
                    z9 = z7;
                    x1Var2 = x1VarA;
                    j8 = jN;
                    j9 = j7;
                    borderStroke2 = borderStroke;
                    f7 = f6;
                    mVar2 = mVar;
                }
                d3VarF = composerD.F();
                if (d3VarF != null) {
                    d3VarF.a(new Function2() { // from class: b1.x4
                        public final Object invoke(Object obj, Object obj2) {
                            return z4.f(function0, modifier3, z9, x1Var2, j8, j9, borderStroke2, f7, mVar2, function2, i6, i7, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i13 |= 100663296;
            if ((i7 & 512) != 0) {
                if ((i6 & 805306368) == 0) {
                    if (composerD.R(function2)) {
                        i20 = 536870912;
                    } else {
                        i20 = 268435456;
                    }
                    i13 |= i20;
                }
                if ((i13 & 306783379) != 306783378) {
                    z8 = true;
                } else {
                    z8 = false;
                }
                if (composerD.g(z8, i13 & 1)) {
                    composerD.S();
                    if ((i6 & 1) != 0) {
                        if (i22 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        }
                        if (i9 != 0) {
                            z7 = true;
                        }
                        if (i11 != 0) {
                            x1VarA = q1.a();
                        }
                        if ((i7 & 16) != 0) {
                            jN = s2.f9692a.a(composerD, 6).n();
                            i13 &= -57345;
                        }
                        if ((i7 & 32) != 0) {
                            jD = f0.d(jN, composerD, (i13 >> 12) & 14);
                            i13 &= -458753;
                        } else {
                            jD = j7;
                        }
                        if (i14 != 0) {
                            borderStroke3 = null;
                        } else {
                            borderStroke3 = borderStroke;
                        }
                        if (i16 != 0) {
                            fH = h.h(0);
                        } else {
                            fH = f6;
                        }
                        if (i18 != 0) {
                            mVar3 = null;
                        } else {
                            mVar3 = mVar;
                        }
                        borderStroke4 = borderStroke3;
                        f8 = fH;
                        z10 = z7;
                        x1Var3 = x1VarA;
                        j10 = jD;
                        j11 = jN;
                    } else {
                        if (i22 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        }
                        if (i9 != 0) {
                            z7 = true;
                        }
                        if (i11 != 0) {
                            x1VarA = q1.a();
                        }
                        if ((i7 & 16) != 0) {
                            jN = s2.f9692a.a(composerD, 6).n();
                            i13 &= -57345;
                        }
                        if ((i7 & 32) != 0) {
                            jD = f0.d(jN, composerD, (i13 >> 12) & 14);
                            i13 &= -458753;
                        } else {
                            jD = j7;
                        }
                        if (i14 != 0) {
                            borderStroke3 = null;
                        } else {
                            borderStroke3 = borderStroke;
                        }
                        if (i16 != 0) {
                            fH = h.h(0);
                        } else {
                            fH = f6;
                        }
                        if (i18 != 0) {
                            mVar3 = null;
                        } else {
                            mVar3 = mVar;
                        }
                        borderStroke4 = borderStroke3;
                        f8 = fH;
                        z10 = z7;
                        x1Var3 = x1VarA;
                        j10 = jD;
                        j11 = jN;
                    }
                    composerD.J();
                    if (d.P()) {
                        d.Y(2141308794, i13, -1, "androidx.compose.material.Surface (Surface.kt:207)");
                    }
                    float fH11118 = h.h(((h) composerD.p(b2.g())).getValue() + f8);
                    Modifier modifier111110 = modifier2;
                    b0.d(new h2[]{m0.a().d(i0.l(j10)), b2.g().d(h.e(fH11118))}, s1.v.e(-1766606150, true, new b(modifier111110, x1Var3, j11, fH11118, borderStroke4, f8, mVar3, z10, function0, function2), composerD, 54), composerD, h2.f19058i | 48);
                    if (d.P()) {
                        d.X();
                    }
                    j9 = j10;
                    modifier3 = modifier111110;
                    x1Var2 = x1Var3;
                    j8 = j11;
                    borderStroke2 = borderStroke4;
                    f7 = f8;
                    mVar2 = mVar3;
                    z9 = z10;
                } else {
                    composerD.r();
                    modifier3 = modifier2;
                    z9 = z7;
                    x1Var2 = x1VarA;
                    j8 = jN;
                    j9 = j7;
                    borderStroke2 = borderStroke;
                    f7 = f6;
                    mVar2 = mVar;
                }
                d3VarF = composerD.F();
                if (d3VarF != null) {
                    d3VarF.a(new Function2() { // from class: b1.x4
                        public final Object invoke(Object obj, Object obj2) {
                            return z4.f(function0, modifier3, z9, x1Var2, j8, j9, borderStroke2, f7, mVar2, function2, i6, i7, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i13 |= 805306368;
            if ((i13 & 306783379) != 306783378) {
                z8 = true;
            } else {
                z8 = false;
            }
            if (composerD.g(z8, i13 & 1)) {
                composerD.S();
                if ((i6 & 1) != 0) {
                    if (i22 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    }
                    if (i9 != 0) {
                        z7 = true;
                    }
                    if (i11 != 0) {
                        x1VarA = q1.a();
                    }
                    if ((i7 & 16) != 0) {
                        jN = s2.f9692a.a(composerD, 6).n();
                        i13 &= -57345;
                    }
                    if ((i7 & 32) != 0) {
                        jD = f0.d(jN, composerD, (i13 >> 12) & 14);
                        i13 &= -458753;
                    } else {
                        jD = j7;
                    }
                    if (i14 != 0) {
                        borderStroke3 = null;
                    } else {
                        borderStroke3 = borderStroke;
                    }
                    if (i16 != 0) {
                        fH = h.h(0);
                    } else {
                        fH = f6;
                    }
                    if (i18 != 0) {
                        mVar3 = null;
                    } else {
                        mVar3 = mVar;
                    }
                    borderStroke4 = borderStroke3;
                    f8 = fH;
                    z10 = z7;
                    x1Var3 = x1VarA;
                    j10 = jD;
                    j11 = jN;
                } else {
                    if (i22 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    }
                    if (i9 != 0) {
                        z7 = true;
                    }
                    if (i11 != 0) {
                        x1VarA = q1.a();
                    }
                    if ((i7 & 16) != 0) {
                        jN = s2.f9692a.a(composerD, 6).n();
                        i13 &= -57345;
                    }
                    if ((i7 & 32) != 0) {
                        jD = f0.d(jN, composerD, (i13 >> 12) & 14);
                        i13 &= -458753;
                    } else {
                        jD = j7;
                    }
                    if (i14 != 0) {
                        borderStroke3 = null;
                    } else {
                        borderStroke3 = borderStroke;
                    }
                    if (i16 != 0) {
                        fH = h.h(0);
                    } else {
                        fH = f6;
                    }
                    if (i18 != 0) {
                        mVar3 = null;
                    } else {
                        mVar3 = mVar;
                    }
                    borderStroke4 = borderStroke3;
                    f8 = fH;
                    z10 = z7;
                    x1Var3 = x1VarA;
                    j10 = jD;
                    j11 = jN;
                }
                composerD.J();
                if (d.P()) {
                    d.Y(2141308794, i13, -1, "androidx.compose.material.Surface (Surface.kt:207)");
                }
                float fH11119 = h.h(((h) composerD.p(b2.g())).getValue() + f8);
                Modifier modifier111111 = modifier2;
                b0.d(new h2[]{m0.a().d(i0.l(j10)), b2.g().d(h.e(fH11119))}, s1.v.e(-1766606150, true, new b(modifier111111, x1Var3, j11, fH11119, borderStroke4, f8, mVar3, z10, function0, function2), composerD, 54), composerD, h2.f19058i | 48);
                if (d.P()) {
                    d.X();
                }
                j9 = j10;
                modifier3 = modifier111111;
                x1Var2 = x1Var3;
                j8 = j11;
                borderStroke2 = borderStroke4;
                f7 = f8;
                mVar2 = mVar3;
                z9 = z10;
            } else {
                composerD.r();
                modifier3 = modifier2;
                z9 = z7;
                x1Var2 = x1VarA;
                j8 = jN;
                j9 = j7;
                borderStroke2 = borderStroke;
                f7 = f6;
                mVar2 = mVar;
            }
            d3VarF = composerD.F();
            if (d3VarF != null) {
                d3VarF.a(new Function2() { // from class: b1.x4
                    public final Object invoke(Object obj, Object obj2) {
                        return z4.f(function0, modifier3, z9, x1Var2, j8, j9, borderStroke2, f7, mVar2, function2, i6, i7, (Composer) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i8 |= 384;
        z7 = z6;
        i11 = i7 & 8;
        if (i11 != 0) {
            if ((i6 & 3072) == 0) {
                x1VarA = x1Var;
                if (composerD.changed(x1VarA)) {
                    i12 = 2048;
                } else {
                    i12 = 1024;
                }
                i8 |= i12;
            }
            if ((i6 & 24576) == 0) {
                if ((i7 & 16) == 0) {
                    jN = j6;
                    if (composerD.A(jN)) {
                    }
                    i8 |= i23;
                } else {
                    jN = j6;
                }
                i8 |= i23;
            } else {
                jN = j6;
            }
            if ((196608 & i6) == 0) {
                int i210 = i8;
                if ((i7 & 32) == 0) {
                    i21 = 65536;
                } else {
                    i21 = 65536;
                }
                i13 = i210 | i21;
            } else {
                i13 = i8;
            }
            i14 = i7 & 64;
            if (i14 != 0) {
                i13 |= 1572864;
            } else if ((i6 & 1572864) == 0) {
                if (composerD.changed(borderStroke)) {
                    i15 = 1048576;
                } else {
                    i15 = 524288;
                }
                i13 |= i15;
            }
            i16 = i7 & 128;
            if (i16 != 0) {
                if ((i6 & 12582912) == 0) {
                    if (composerD.x(f6)) {
                        i17 = 8388608;
                    } else {
                        i17 = 4194304;
                    }
                    i13 |= i17;
                }
                i18 = i7 & 256;
                if (i18 != 0) {
                    if ((i6 & 100663296) == 0) {
                        if (composerD.changed(mVar)) {
                            i19 = 67108864;
                        } else {
                            i19 = 33554432;
                        }
                        i13 |= i19;
                    }
                    if ((i7 & 512) != 0) {
                        if ((i6 & 805306368) == 0) {
                            if (composerD.R(function2)) {
                                i20 = 536870912;
                            } else {
                                i20 = 268435456;
                            }
                            i13 |= i20;
                        }
                        if ((i13 & 306783379) != 306783378) {
                            z8 = true;
                        } else {
                            z8 = false;
                        }
                        if (composerD.g(z8, i13 & 1)) {
                            composerD.S();
                            if ((i6 & 1) != 0) {
                                if (i22 != 0) {
                                    modifier2 = Modifier.INSTANCE;
                                }
                                if (i9 != 0) {
                                    z7 = true;
                                }
                                if (i11 != 0) {
                                    x1VarA = q1.a();
                                }
                                if ((i7 & 16) != 0) {
                                    jN = s2.f9692a.a(composerD, 6).n();
                                    i13 &= -57345;
                                }
                                if ((i7 & 32) != 0) {
                                    jD = f0.d(jN, composerD, (i13 >> 12) & 14);
                                    i13 &= -458753;
                                } else {
                                    jD = j7;
                                }
                                if (i14 != 0) {
                                    borderStroke3 = null;
                                } else {
                                    borderStroke3 = borderStroke;
                                }
                                if (i16 != 0) {
                                    fH = h.h(0);
                                } else {
                                    fH = f6;
                                }
                                if (i18 != 0) {
                                    mVar3 = null;
                                } else {
                                    mVar3 = mVar;
                                }
                                borderStroke4 = borderStroke3;
                                f8 = fH;
                                z10 = z7;
                                x1Var3 = x1VarA;
                                j10 = jD;
                                j11 = jN;
                            } else {
                                if (i22 != 0) {
                                    modifier2 = Modifier.INSTANCE;
                                }
                                if (i9 != 0) {
                                    z7 = true;
                                }
                                if (i11 != 0) {
                                    x1VarA = q1.a();
                                }
                                if ((i7 & 16) != 0) {
                                    jN = s2.f9692a.a(composerD, 6).n();
                                    i13 &= -57345;
                                }
                                if ((i7 & 32) != 0) {
                                    jD = f0.d(jN, composerD, (i13 >> 12) & 14);
                                    i13 &= -458753;
                                } else {
                                    jD = j7;
                                }
                                if (i14 != 0) {
                                    borderStroke3 = null;
                                } else {
                                    borderStroke3 = borderStroke;
                                }
                                if (i16 != 0) {
                                    fH = h.h(0);
                                } else {
                                    fH = f6;
                                }
                                if (i18 != 0) {
                                    mVar3 = null;
                                } else {
                                    mVar3 = mVar;
                                }
                                borderStroke4 = borderStroke3;
                                f8 = fH;
                                z10 = z7;
                                x1Var3 = x1VarA;
                                j10 = jD;
                                j11 = jN;
                            }
                            composerD.J();
                            if (d.P()) {
                                d.Y(2141308794, i13, -1, "androidx.compose.material.Surface (Surface.kt:207)");
                            }
                            float fH111110 = h.h(((h) composerD.p(b2.g())).getValue() + f8);
                            Modifier modifier111112 = modifier2;
                            b0.d(new h2[]{m0.a().d(i0.l(j10)), b2.g().d(h.e(fH111110))}, s1.v.e(-1766606150, true, new b(modifier111112, x1Var3, j11, fH111110, borderStroke4, f8, mVar3, z10, function0, function2), composerD, 54), composerD, h2.f19058i | 48);
                            if (d.P()) {
                                d.X();
                            }
                            j9 = j10;
                            modifier3 = modifier111112;
                            x1Var2 = x1Var3;
                            j8 = j11;
                            borderStroke2 = borderStroke4;
                            f7 = f8;
                            mVar2 = mVar3;
                            z9 = z10;
                        } else {
                            composerD.r();
                            modifier3 = modifier2;
                            z9 = z7;
                            x1Var2 = x1VarA;
                            j8 = jN;
                            j9 = j7;
                            borderStroke2 = borderStroke;
                            f7 = f6;
                            mVar2 = mVar;
                        }
                        d3VarF = composerD.F();
                        if (d3VarF != null) {
                            d3VarF.a(new Function2() { // from class: b1.x4
                                public final Object invoke(Object obj, Object obj2) {
                                    return z4.f(function0, modifier3, z9, x1Var2, j8, j9, borderStroke2, f7, mVar2, function2, i6, i7, (Composer) obj, ((Integer) obj2).intValue());
                                }
                            });
                        }
                    }
                    i13 |= 805306368;
                    if ((i13 & 306783379) != 306783378) {
                        z8 = true;
                    } else {
                        z8 = false;
                    }
                    if (composerD.g(z8, i13 & 1)) {
                        composerD.S();
                        if ((i6 & 1) != 0) {
                            if (i22 != 0) {
                                modifier2 = Modifier.INSTANCE;
                            }
                            if (i9 != 0) {
                                z7 = true;
                            }
                            if (i11 != 0) {
                                x1VarA = q1.a();
                            }
                            if ((i7 & 16) != 0) {
                                jN = s2.f9692a.a(composerD, 6).n();
                                i13 &= -57345;
                            }
                            if ((i7 & 32) != 0) {
                                jD = f0.d(jN, composerD, (i13 >> 12) & 14);
                                i13 &= -458753;
                            } else {
                                jD = j7;
                            }
                            if (i14 != 0) {
                                borderStroke3 = null;
                            } else {
                                borderStroke3 = borderStroke;
                            }
                            if (i16 != 0) {
                                fH = h.h(0);
                            } else {
                                fH = f6;
                            }
                            if (i18 != 0) {
                                mVar3 = null;
                            } else {
                                mVar3 = mVar;
                            }
                            borderStroke4 = borderStroke3;
                            f8 = fH;
                            z10 = z7;
                            x1Var3 = x1VarA;
                            j10 = jD;
                            j11 = jN;
                        } else {
                            if (i22 != 0) {
                                modifier2 = Modifier.INSTANCE;
                            }
                            if (i9 != 0) {
                                z7 = true;
                            }
                            if (i11 != 0) {
                                x1VarA = q1.a();
                            }
                            if ((i7 & 16) != 0) {
                                jN = s2.f9692a.a(composerD, 6).n();
                                i13 &= -57345;
                            }
                            if ((i7 & 32) != 0) {
                                jD = f0.d(jN, composerD, (i13 >> 12) & 14);
                                i13 &= -458753;
                            } else {
                                jD = j7;
                            }
                            if (i14 != 0) {
                                borderStroke3 = null;
                            } else {
                                borderStroke3 = borderStroke;
                            }
                            if (i16 != 0) {
                                fH = h.h(0);
                            } else {
                                fH = f6;
                            }
                            if (i18 != 0) {
                                mVar3 = null;
                            } else {
                                mVar3 = mVar;
                            }
                            borderStroke4 = borderStroke3;
                            f8 = fH;
                            z10 = z7;
                            x1Var3 = x1VarA;
                            j10 = jD;
                            j11 = jN;
                        }
                        composerD.J();
                        if (d.P()) {
                            d.Y(2141308794, i13, -1, "androidx.compose.material.Surface (Surface.kt:207)");
                        }
                        float fH111111 = h.h(((h) composerD.p(b2.g())).getValue() + f8);
                        Modifier modifier111113 = modifier2;
                        b0.d(new h2[]{m0.a().d(i0.l(j10)), b2.g().d(h.e(fH111111))}, s1.v.e(-1766606150, true, new b(modifier111113, x1Var3, j11, fH111111, borderStroke4, f8, mVar3, z10, function0, function2), composerD, 54), composerD, h2.f19058i | 48);
                        if (d.P()) {
                            d.X();
                        }
                        j9 = j10;
                        modifier3 = modifier111113;
                        x1Var2 = x1Var3;
                        j8 = j11;
                        borderStroke2 = borderStroke4;
                        f7 = f8;
                        mVar2 = mVar3;
                        z9 = z10;
                    } else {
                        composerD.r();
                        modifier3 = modifier2;
                        z9 = z7;
                        x1Var2 = x1VarA;
                        j8 = jN;
                        j9 = j7;
                        borderStroke2 = borderStroke;
                        f7 = f6;
                        mVar2 = mVar;
                    }
                    d3VarF = composerD.F();
                    if (d3VarF != null) {
                        d3VarF.a(new Function2() { // from class: b1.x4
                            public final Object invoke(Object obj, Object obj2) {
                                return z4.f(function0, modifier3, z9, x1Var2, j8, j9, borderStroke2, f7, mVar2, function2, i6, i7, (Composer) obj, ((Integer) obj2).intValue());
                            }
                        });
                    }
                }
                i13 |= 100663296;
                if ((i7 & 512) != 0) {
                    if ((i6 & 805306368) == 0) {
                        if (composerD.R(function2)) {
                            i20 = 536870912;
                        } else {
                            i20 = 268435456;
                        }
                        i13 |= i20;
                    }
                    if ((i13 & 306783379) != 306783378) {
                        z8 = true;
                    } else {
                        z8 = false;
                    }
                    if (composerD.g(z8, i13 & 1)) {
                        composerD.S();
                        if ((i6 & 1) != 0) {
                            if (i22 != 0) {
                                modifier2 = Modifier.INSTANCE;
                            }
                            if (i9 != 0) {
                                z7 = true;
                            }
                            if (i11 != 0) {
                                x1VarA = q1.a();
                            }
                            if ((i7 & 16) != 0) {
                                jN = s2.f9692a.a(composerD, 6).n();
                                i13 &= -57345;
                            }
                            if ((i7 & 32) != 0) {
                                jD = f0.d(jN, composerD, (i13 >> 12) & 14);
                                i13 &= -458753;
                            } else {
                                jD = j7;
                            }
                            if (i14 != 0) {
                                borderStroke3 = null;
                            } else {
                                borderStroke3 = borderStroke;
                            }
                            if (i16 != 0) {
                                fH = h.h(0);
                            } else {
                                fH = f6;
                            }
                            if (i18 != 0) {
                                mVar3 = null;
                            } else {
                                mVar3 = mVar;
                            }
                            borderStroke4 = borderStroke3;
                            f8 = fH;
                            z10 = z7;
                            x1Var3 = x1VarA;
                            j10 = jD;
                            j11 = jN;
                        } else {
                            if (i22 != 0) {
                                modifier2 = Modifier.INSTANCE;
                            }
                            if (i9 != 0) {
                                z7 = true;
                            }
                            if (i11 != 0) {
                                x1VarA = q1.a();
                            }
                            if ((i7 & 16) != 0) {
                                jN = s2.f9692a.a(composerD, 6).n();
                                i13 &= -57345;
                            }
                            if ((i7 & 32) != 0) {
                                jD = f0.d(jN, composerD, (i13 >> 12) & 14);
                                i13 &= -458753;
                            } else {
                                jD = j7;
                            }
                            if (i14 != 0) {
                                borderStroke3 = null;
                            } else {
                                borderStroke3 = borderStroke;
                            }
                            if (i16 != 0) {
                                fH = h.h(0);
                            } else {
                                fH = f6;
                            }
                            if (i18 != 0) {
                                mVar3 = null;
                            } else {
                                mVar3 = mVar;
                            }
                            borderStroke4 = borderStroke3;
                            f8 = fH;
                            z10 = z7;
                            x1Var3 = x1VarA;
                            j10 = jD;
                            j11 = jN;
                        }
                        composerD.J();
                        if (d.P()) {
                            d.Y(2141308794, i13, -1, "androidx.compose.material.Surface (Surface.kt:207)");
                        }
                        float fH111112 = h.h(((h) composerD.p(b2.g())).getValue() + f8);
                        Modifier modifier111114 = modifier2;
                        b0.d(new h2[]{m0.a().d(i0.l(j10)), b2.g().d(h.e(fH111112))}, s1.v.e(-1766606150, true, new b(modifier111114, x1Var3, j11, fH111112, borderStroke4, f8, mVar3, z10, function0, function2), composerD, 54), composerD, h2.f19058i | 48);
                        if (d.P()) {
                            d.X();
                        }
                        j9 = j10;
                        modifier3 = modifier111114;
                        x1Var2 = x1Var3;
                        j8 = j11;
                        borderStroke2 = borderStroke4;
                        f7 = f8;
                        mVar2 = mVar3;
                        z9 = z10;
                    } else {
                        composerD.r();
                        modifier3 = modifier2;
                        z9 = z7;
                        x1Var2 = x1VarA;
                        j8 = jN;
                        j9 = j7;
                        borderStroke2 = borderStroke;
                        f7 = f6;
                        mVar2 = mVar;
                    }
                    d3VarF = composerD.F();
                    if (d3VarF != null) {
                        d3VarF.a(new Function2() { // from class: b1.x4
                            public final Object invoke(Object obj, Object obj2) {
                                return z4.f(function0, modifier3, z9, x1Var2, j8, j9, borderStroke2, f7, mVar2, function2, i6, i7, (Composer) obj, ((Integer) obj2).intValue());
                            }
                        });
                    }
                }
                i13 |= 805306368;
                if ((i13 & 306783379) != 306783378) {
                    z8 = true;
                } else {
                    z8 = false;
                }
                if (composerD.g(z8, i13 & 1)) {
                    composerD.S();
                    if ((i6 & 1) != 0) {
                        if (i22 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        }
                        if (i9 != 0) {
                            z7 = true;
                        }
                        if (i11 != 0) {
                            x1VarA = q1.a();
                        }
                        if ((i7 & 16) != 0) {
                            jN = s2.f9692a.a(composerD, 6).n();
                            i13 &= -57345;
                        }
                        if ((i7 & 32) != 0) {
                            jD = f0.d(jN, composerD, (i13 >> 12) & 14);
                            i13 &= -458753;
                        } else {
                            jD = j7;
                        }
                        if (i14 != 0) {
                            borderStroke3 = null;
                        } else {
                            borderStroke3 = borderStroke;
                        }
                        if (i16 != 0) {
                            fH = h.h(0);
                        } else {
                            fH = f6;
                        }
                        if (i18 != 0) {
                            mVar3 = null;
                        } else {
                            mVar3 = mVar;
                        }
                        borderStroke4 = borderStroke3;
                        f8 = fH;
                        z10 = z7;
                        x1Var3 = x1VarA;
                        j10 = jD;
                        j11 = jN;
                    } else {
                        if (i22 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        }
                        if (i9 != 0) {
                            z7 = true;
                        }
                        if (i11 != 0) {
                            x1VarA = q1.a();
                        }
                        if ((i7 & 16) != 0) {
                            jN = s2.f9692a.a(composerD, 6).n();
                            i13 &= -57345;
                        }
                        if ((i7 & 32) != 0) {
                            jD = f0.d(jN, composerD, (i13 >> 12) & 14);
                            i13 &= -458753;
                        } else {
                            jD = j7;
                        }
                        if (i14 != 0) {
                            borderStroke3 = null;
                        } else {
                            borderStroke3 = borderStroke;
                        }
                        if (i16 != 0) {
                            fH = h.h(0);
                        } else {
                            fH = f6;
                        }
                        if (i18 != 0) {
                            mVar3 = null;
                        } else {
                            mVar3 = mVar;
                        }
                        borderStroke4 = borderStroke3;
                        f8 = fH;
                        z10 = z7;
                        x1Var3 = x1VarA;
                        j10 = jD;
                        j11 = jN;
                    }
                    composerD.J();
                    if (d.P()) {
                        d.Y(2141308794, i13, -1, "androidx.compose.material.Surface (Surface.kt:207)");
                    }
                    float fH111113 = h.h(((h) composerD.p(b2.g())).getValue() + f8);
                    Modifier modifier111115 = modifier2;
                    b0.d(new h2[]{m0.a().d(i0.l(j10)), b2.g().d(h.e(fH111113))}, s1.v.e(-1766606150, true, new b(modifier111115, x1Var3, j11, fH111113, borderStroke4, f8, mVar3, z10, function0, function2), composerD, 54), composerD, h2.f19058i | 48);
                    if (d.P()) {
                        d.X();
                    }
                    j9 = j10;
                    modifier3 = modifier111115;
                    x1Var2 = x1Var3;
                    j8 = j11;
                    borderStroke2 = borderStroke4;
                    f7 = f8;
                    mVar2 = mVar3;
                    z9 = z10;
                } else {
                    composerD.r();
                    modifier3 = modifier2;
                    z9 = z7;
                    x1Var2 = x1VarA;
                    j8 = jN;
                    j9 = j7;
                    borderStroke2 = borderStroke;
                    f7 = f6;
                    mVar2 = mVar;
                }
                d3VarF = composerD.F();
                if (d3VarF != null) {
                    d3VarF.a(new Function2() { // from class: b1.x4
                        public final Object invoke(Object obj, Object obj2) {
                            return z4.f(function0, modifier3, z9, x1Var2, j8, j9, borderStroke2, f7, mVar2, function2, i6, i7, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i13 |= 12582912;
            i18 = i7 & 256;
            if (i18 != 0) {
                if ((i6 & 100663296) == 0) {
                    if (composerD.changed(mVar)) {
                        i19 = 67108864;
                    } else {
                        i19 = 33554432;
                    }
                    i13 |= i19;
                }
                if ((i7 & 512) != 0) {
                    if ((i6 & 805306368) == 0) {
                        if (composerD.R(function2)) {
                            i20 = 536870912;
                        } else {
                            i20 = 268435456;
                        }
                        i13 |= i20;
                    }
                    if ((i13 & 306783379) != 306783378) {
                        z8 = true;
                    } else {
                        z8 = false;
                    }
                    if (composerD.g(z8, i13 & 1)) {
                        composerD.S();
                        if ((i6 & 1) != 0) {
                            if (i22 != 0) {
                                modifier2 = Modifier.INSTANCE;
                            }
                            if (i9 != 0) {
                                z7 = true;
                            }
                            if (i11 != 0) {
                                x1VarA = q1.a();
                            }
                            if ((i7 & 16) != 0) {
                                jN = s2.f9692a.a(composerD, 6).n();
                                i13 &= -57345;
                            }
                            if ((i7 & 32) != 0) {
                                jD = f0.d(jN, composerD, (i13 >> 12) & 14);
                                i13 &= -458753;
                            } else {
                                jD = j7;
                            }
                            if (i14 != 0) {
                                borderStroke3 = null;
                            } else {
                                borderStroke3 = borderStroke;
                            }
                            if (i16 != 0) {
                                fH = h.h(0);
                            } else {
                                fH = f6;
                            }
                            if (i18 != 0) {
                                mVar3 = null;
                            } else {
                                mVar3 = mVar;
                            }
                            borderStroke4 = borderStroke3;
                            f8 = fH;
                            z10 = z7;
                            x1Var3 = x1VarA;
                            j10 = jD;
                            j11 = jN;
                        } else {
                            if (i22 != 0) {
                                modifier2 = Modifier.INSTANCE;
                            }
                            if (i9 != 0) {
                                z7 = true;
                            }
                            if (i11 != 0) {
                                x1VarA = q1.a();
                            }
                            if ((i7 & 16) != 0) {
                                jN = s2.f9692a.a(composerD, 6).n();
                                i13 &= -57345;
                            }
                            if ((i7 & 32) != 0) {
                                jD = f0.d(jN, composerD, (i13 >> 12) & 14);
                                i13 &= -458753;
                            } else {
                                jD = j7;
                            }
                            if (i14 != 0) {
                                borderStroke3 = null;
                            } else {
                                borderStroke3 = borderStroke;
                            }
                            if (i16 != 0) {
                                fH = h.h(0);
                            } else {
                                fH = f6;
                            }
                            if (i18 != 0) {
                                mVar3 = null;
                            } else {
                                mVar3 = mVar;
                            }
                            borderStroke4 = borderStroke3;
                            f8 = fH;
                            z10 = z7;
                            x1Var3 = x1VarA;
                            j10 = jD;
                            j11 = jN;
                        }
                        composerD.J();
                        if (d.P()) {
                            d.Y(2141308794, i13, -1, "androidx.compose.material.Surface (Surface.kt:207)");
                        }
                        float fH111114 = h.h(((h) composerD.p(b2.g())).getValue() + f8);
                        Modifier modifier111116 = modifier2;
                        b0.d(new h2[]{m0.a().d(i0.l(j10)), b2.g().d(h.e(fH111114))}, s1.v.e(-1766606150, true, new b(modifier111116, x1Var3, j11, fH111114, borderStroke4, f8, mVar3, z10, function0, function2), composerD, 54), composerD, h2.f19058i | 48);
                        if (d.P()) {
                            d.X();
                        }
                        j9 = j10;
                        modifier3 = modifier111116;
                        x1Var2 = x1Var3;
                        j8 = j11;
                        borderStroke2 = borderStroke4;
                        f7 = f8;
                        mVar2 = mVar3;
                        z9 = z10;
                    } else {
                        composerD.r();
                        modifier3 = modifier2;
                        z9 = z7;
                        x1Var2 = x1VarA;
                        j8 = jN;
                        j9 = j7;
                        borderStroke2 = borderStroke;
                        f7 = f6;
                        mVar2 = mVar;
                    }
                    d3VarF = composerD.F();
                    if (d3VarF != null) {
                        d3VarF.a(new Function2() { // from class: b1.x4
                            public final Object invoke(Object obj, Object obj2) {
                                return z4.f(function0, modifier3, z9, x1Var2, j8, j9, borderStroke2, f7, mVar2, function2, i6, i7, (Composer) obj, ((Integer) obj2).intValue());
                            }
                        });
                    }
                }
                i13 |= 805306368;
                if ((i13 & 306783379) != 306783378) {
                    z8 = true;
                } else {
                    z8 = false;
                }
                if (composerD.g(z8, i13 & 1)) {
                    composerD.S();
                    if ((i6 & 1) != 0) {
                        if (i22 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        }
                        if (i9 != 0) {
                            z7 = true;
                        }
                        if (i11 != 0) {
                            x1VarA = q1.a();
                        }
                        if ((i7 & 16) != 0) {
                            jN = s2.f9692a.a(composerD, 6).n();
                            i13 &= -57345;
                        }
                        if ((i7 & 32) != 0) {
                            jD = f0.d(jN, composerD, (i13 >> 12) & 14);
                            i13 &= -458753;
                        } else {
                            jD = j7;
                        }
                        if (i14 != 0) {
                            borderStroke3 = null;
                        } else {
                            borderStroke3 = borderStroke;
                        }
                        if (i16 != 0) {
                            fH = h.h(0);
                        } else {
                            fH = f6;
                        }
                        if (i18 != 0) {
                            mVar3 = null;
                        } else {
                            mVar3 = mVar;
                        }
                        borderStroke4 = borderStroke3;
                        f8 = fH;
                        z10 = z7;
                        x1Var3 = x1VarA;
                        j10 = jD;
                        j11 = jN;
                    } else {
                        if (i22 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        }
                        if (i9 != 0) {
                            z7 = true;
                        }
                        if (i11 != 0) {
                            x1VarA = q1.a();
                        }
                        if ((i7 & 16) != 0) {
                            jN = s2.f9692a.a(composerD, 6).n();
                            i13 &= -57345;
                        }
                        if ((i7 & 32) != 0) {
                            jD = f0.d(jN, composerD, (i13 >> 12) & 14);
                            i13 &= -458753;
                        } else {
                            jD = j7;
                        }
                        if (i14 != 0) {
                            borderStroke3 = null;
                        } else {
                            borderStroke3 = borderStroke;
                        }
                        if (i16 != 0) {
                            fH = h.h(0);
                        } else {
                            fH = f6;
                        }
                        if (i18 != 0) {
                            mVar3 = null;
                        } else {
                            mVar3 = mVar;
                        }
                        borderStroke4 = borderStroke3;
                        f8 = fH;
                        z10 = z7;
                        x1Var3 = x1VarA;
                        j10 = jD;
                        j11 = jN;
                    }
                    composerD.J();
                    if (d.P()) {
                        d.Y(2141308794, i13, -1, "androidx.compose.material.Surface (Surface.kt:207)");
                    }
                    float fH111115 = h.h(((h) composerD.p(b2.g())).getValue() + f8);
                    Modifier modifier111117 = modifier2;
                    b0.d(new h2[]{m0.a().d(i0.l(j10)), b2.g().d(h.e(fH111115))}, s1.v.e(-1766606150, true, new b(modifier111117, x1Var3, j11, fH111115, borderStroke4, f8, mVar3, z10, function0, function2), composerD, 54), composerD, h2.f19058i | 48);
                    if (d.P()) {
                        d.X();
                    }
                    j9 = j10;
                    modifier3 = modifier111117;
                    x1Var2 = x1Var3;
                    j8 = j11;
                    borderStroke2 = borderStroke4;
                    f7 = f8;
                    mVar2 = mVar3;
                    z9 = z10;
                } else {
                    composerD.r();
                    modifier3 = modifier2;
                    z9 = z7;
                    x1Var2 = x1VarA;
                    j8 = jN;
                    j9 = j7;
                    borderStroke2 = borderStroke;
                    f7 = f6;
                    mVar2 = mVar;
                }
                d3VarF = composerD.F();
                if (d3VarF != null) {
                    d3VarF.a(new Function2() { // from class: b1.x4
                        public final Object invoke(Object obj, Object obj2) {
                            return z4.f(function0, modifier3, z9, x1Var2, j8, j9, borderStroke2, f7, mVar2, function2, i6, i7, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i13 |= 100663296;
            if ((i7 & 512) != 0) {
                if ((i6 & 805306368) == 0) {
                    if (composerD.R(function2)) {
                        i20 = 536870912;
                    } else {
                        i20 = 268435456;
                    }
                    i13 |= i20;
                }
                if ((i13 & 306783379) != 306783378) {
                    z8 = true;
                } else {
                    z8 = false;
                }
                if (composerD.g(z8, i13 & 1)) {
                    composerD.S();
                    if ((i6 & 1) != 0) {
                        if (i22 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        }
                        if (i9 != 0) {
                            z7 = true;
                        }
                        if (i11 != 0) {
                            x1VarA = q1.a();
                        }
                        if ((i7 & 16) != 0) {
                            jN = s2.f9692a.a(composerD, 6).n();
                            i13 &= -57345;
                        }
                        if ((i7 & 32) != 0) {
                            jD = f0.d(jN, composerD, (i13 >> 12) & 14);
                            i13 &= -458753;
                        } else {
                            jD = j7;
                        }
                        if (i14 != 0) {
                            borderStroke3 = null;
                        } else {
                            borderStroke3 = borderStroke;
                        }
                        if (i16 != 0) {
                            fH = h.h(0);
                        } else {
                            fH = f6;
                        }
                        if (i18 != 0) {
                            mVar3 = null;
                        } else {
                            mVar3 = mVar;
                        }
                        borderStroke4 = borderStroke3;
                        f8 = fH;
                        z10 = z7;
                        x1Var3 = x1VarA;
                        j10 = jD;
                        j11 = jN;
                    } else {
                        if (i22 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        }
                        if (i9 != 0) {
                            z7 = true;
                        }
                        if (i11 != 0) {
                            x1VarA = q1.a();
                        }
                        if ((i7 & 16) != 0) {
                            jN = s2.f9692a.a(composerD, 6).n();
                            i13 &= -57345;
                        }
                        if ((i7 & 32) != 0) {
                            jD = f0.d(jN, composerD, (i13 >> 12) & 14);
                            i13 &= -458753;
                        } else {
                            jD = j7;
                        }
                        if (i14 != 0) {
                            borderStroke3 = null;
                        } else {
                            borderStroke3 = borderStroke;
                        }
                        if (i16 != 0) {
                            fH = h.h(0);
                        } else {
                            fH = f6;
                        }
                        if (i18 != 0) {
                            mVar3 = null;
                        } else {
                            mVar3 = mVar;
                        }
                        borderStroke4 = borderStroke3;
                        f8 = fH;
                        z10 = z7;
                        x1Var3 = x1VarA;
                        j10 = jD;
                        j11 = jN;
                    }
                    composerD.J();
                    if (d.P()) {
                        d.Y(2141308794, i13, -1, "androidx.compose.material.Surface (Surface.kt:207)");
                    }
                    float fH111116 = h.h(((h) composerD.p(b2.g())).getValue() + f8);
                    Modifier modifier111118 = modifier2;
                    b0.d(new h2[]{m0.a().d(i0.l(j10)), b2.g().d(h.e(fH111116))}, s1.v.e(-1766606150, true, new b(modifier111118, x1Var3, j11, fH111116, borderStroke4, f8, mVar3, z10, function0, function2), composerD, 54), composerD, h2.f19058i | 48);
                    if (d.P()) {
                        d.X();
                    }
                    j9 = j10;
                    modifier3 = modifier111118;
                    x1Var2 = x1Var3;
                    j8 = j11;
                    borderStroke2 = borderStroke4;
                    f7 = f8;
                    mVar2 = mVar3;
                    z9 = z10;
                } else {
                    composerD.r();
                    modifier3 = modifier2;
                    z9 = z7;
                    x1Var2 = x1VarA;
                    j8 = jN;
                    j9 = j7;
                    borderStroke2 = borderStroke;
                    f7 = f6;
                    mVar2 = mVar;
                }
                d3VarF = composerD.F();
                if (d3VarF != null) {
                    d3VarF.a(new Function2() { // from class: b1.x4
                        public final Object invoke(Object obj, Object obj2) {
                            return z4.f(function0, modifier3, z9, x1Var2, j8, j9, borderStroke2, f7, mVar2, function2, i6, i7, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i13 |= 805306368;
            if ((i13 & 306783379) != 306783378) {
                z8 = true;
            } else {
                z8 = false;
            }
            if (composerD.g(z8, i13 & 1)) {
                composerD.S();
                if ((i6 & 1) != 0) {
                    if (i22 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    }
                    if (i9 != 0) {
                        z7 = true;
                    }
                    if (i11 != 0) {
                        x1VarA = q1.a();
                    }
                    if ((i7 & 16) != 0) {
                        jN = s2.f9692a.a(composerD, 6).n();
                        i13 &= -57345;
                    }
                    if ((i7 & 32) != 0) {
                        jD = f0.d(jN, composerD, (i13 >> 12) & 14);
                        i13 &= -458753;
                    } else {
                        jD = j7;
                    }
                    if (i14 != 0) {
                        borderStroke3 = null;
                    } else {
                        borderStroke3 = borderStroke;
                    }
                    if (i16 != 0) {
                        fH = h.h(0);
                    } else {
                        fH = f6;
                    }
                    if (i18 != 0) {
                        mVar3 = null;
                    } else {
                        mVar3 = mVar;
                    }
                    borderStroke4 = borderStroke3;
                    f8 = fH;
                    z10 = z7;
                    x1Var3 = x1VarA;
                    j10 = jD;
                    j11 = jN;
                } else {
                    if (i22 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    }
                    if (i9 != 0) {
                        z7 = true;
                    }
                    if (i11 != 0) {
                        x1VarA = q1.a();
                    }
                    if ((i7 & 16) != 0) {
                        jN = s2.f9692a.a(composerD, 6).n();
                        i13 &= -57345;
                    }
                    if ((i7 & 32) != 0) {
                        jD = f0.d(jN, composerD, (i13 >> 12) & 14);
                        i13 &= -458753;
                    } else {
                        jD = j7;
                    }
                    if (i14 != 0) {
                        borderStroke3 = null;
                    } else {
                        borderStroke3 = borderStroke;
                    }
                    if (i16 != 0) {
                        fH = h.h(0);
                    } else {
                        fH = f6;
                    }
                    if (i18 != 0) {
                        mVar3 = null;
                    } else {
                        mVar3 = mVar;
                    }
                    borderStroke4 = borderStroke3;
                    f8 = fH;
                    z10 = z7;
                    x1Var3 = x1VarA;
                    j10 = jD;
                    j11 = jN;
                }
                composerD.J();
                if (d.P()) {
                    d.Y(2141308794, i13, -1, "androidx.compose.material.Surface (Surface.kt:207)");
                }
                float fH111117 = h.h(((h) composerD.p(b2.g())).getValue() + f8);
                Modifier modifier111119 = modifier2;
                b0.d(new h2[]{m0.a().d(i0.l(j10)), b2.g().d(h.e(fH111117))}, s1.v.e(-1766606150, true, new b(modifier111119, x1Var3, j11, fH111117, borderStroke4, f8, mVar3, z10, function0, function2), composerD, 54), composerD, h2.f19058i | 48);
                if (d.P()) {
                    d.X();
                }
                j9 = j10;
                modifier3 = modifier111119;
                x1Var2 = x1Var3;
                j8 = j11;
                borderStroke2 = borderStroke4;
                f7 = f8;
                mVar2 = mVar3;
                z9 = z10;
            } else {
                composerD.r();
                modifier3 = modifier2;
                z9 = z7;
                x1Var2 = x1VarA;
                j8 = jN;
                j9 = j7;
                borderStroke2 = borderStroke;
                f7 = f6;
                mVar2 = mVar;
            }
            d3VarF = composerD.F();
            if (d3VarF != null) {
                d3VarF.a(new Function2() { // from class: b1.x4
                    public final Object invoke(Object obj, Object obj2) {
                        return z4.f(function0, modifier3, z9, x1Var2, j8, j9, borderStroke2, f7, mVar2, function2, i6, i7, (Composer) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i8 |= 3072;
        x1VarA = x1Var;
        if ((i6 & 24576) == 0) {
            if ((i7 & 16) == 0) {
                jN = j6;
                if (composerD.A(jN)) {
                }
                i8 |= i23;
            } else {
                jN = j6;
            }
            i8 |= i23;
        } else {
            jN = j6;
        }
        if ((196608 & i6) == 0) {
            int i211 = i8;
            if ((i7 & 32) == 0) {
                i21 = 65536;
            } else {
                i21 = 65536;
            }
            i13 = i211 | i21;
        } else {
            i13 = i8;
        }
        i14 = i7 & 64;
        if (i14 != 0) {
            i13 |= 1572864;
        } else if ((i6 & 1572864) == 0) {
            if (composerD.changed(borderStroke)) {
                i15 = 1048576;
            } else {
                i15 = 524288;
            }
            i13 |= i15;
        }
        i16 = i7 & 128;
        if (i16 != 0) {
            if ((i6 & 12582912) == 0) {
                if (composerD.x(f6)) {
                    i17 = 8388608;
                } else {
                    i17 = 4194304;
                }
                i13 |= i17;
            }
            i18 = i7 & 256;
            if (i18 != 0) {
                if ((i6 & 100663296) == 0) {
                    if (composerD.changed(mVar)) {
                        i19 = 67108864;
                    } else {
                        i19 = 33554432;
                    }
                    i13 |= i19;
                }
                if ((i7 & 512) != 0) {
                    if ((i6 & 805306368) == 0) {
                        if (composerD.R(function2)) {
                            i20 = 536870912;
                        } else {
                            i20 = 268435456;
                        }
                        i13 |= i20;
                    }
                    if ((i13 & 306783379) != 306783378) {
                        z8 = true;
                    } else {
                        z8 = false;
                    }
                    if (composerD.g(z8, i13 & 1)) {
                        composerD.S();
                        if ((i6 & 1) != 0) {
                            if (i22 != 0) {
                                modifier2 = Modifier.INSTANCE;
                            }
                            if (i9 != 0) {
                                z7 = true;
                            }
                            if (i11 != 0) {
                                x1VarA = q1.a();
                            }
                            if ((i7 & 16) != 0) {
                                jN = s2.f9692a.a(composerD, 6).n();
                                i13 &= -57345;
                            }
                            if ((i7 & 32) != 0) {
                                jD = f0.d(jN, composerD, (i13 >> 12) & 14);
                                i13 &= -458753;
                            } else {
                                jD = j7;
                            }
                            if (i14 != 0) {
                                borderStroke3 = null;
                            } else {
                                borderStroke3 = borderStroke;
                            }
                            if (i16 != 0) {
                                fH = h.h(0);
                            } else {
                                fH = f6;
                            }
                            if (i18 != 0) {
                                mVar3 = null;
                            } else {
                                mVar3 = mVar;
                            }
                            borderStroke4 = borderStroke3;
                            f8 = fH;
                            z10 = z7;
                            x1Var3 = x1VarA;
                            j10 = jD;
                            j11 = jN;
                        } else {
                            if (i22 != 0) {
                                modifier2 = Modifier.INSTANCE;
                            }
                            if (i9 != 0) {
                                z7 = true;
                            }
                            if (i11 != 0) {
                                x1VarA = q1.a();
                            }
                            if ((i7 & 16) != 0) {
                                jN = s2.f9692a.a(composerD, 6).n();
                                i13 &= -57345;
                            }
                            if ((i7 & 32) != 0) {
                                jD = f0.d(jN, composerD, (i13 >> 12) & 14);
                                i13 &= -458753;
                            } else {
                                jD = j7;
                            }
                            if (i14 != 0) {
                                borderStroke3 = null;
                            } else {
                                borderStroke3 = borderStroke;
                            }
                            if (i16 != 0) {
                                fH = h.h(0);
                            } else {
                                fH = f6;
                            }
                            if (i18 != 0) {
                                mVar3 = null;
                            } else {
                                mVar3 = mVar;
                            }
                            borderStroke4 = borderStroke3;
                            f8 = fH;
                            z10 = z7;
                            x1Var3 = x1VarA;
                            j10 = jD;
                            j11 = jN;
                        }
                        composerD.J();
                        if (d.P()) {
                            d.Y(2141308794, i13, -1, "androidx.compose.material.Surface (Surface.kt:207)");
                        }
                        float fH111118 = h.h(((h) composerD.p(b2.g())).getValue() + f8);
                        Modifier modifier1111110 = modifier2;
                        b0.d(new h2[]{m0.a().d(i0.l(j10)), b2.g().d(h.e(fH111118))}, s1.v.e(-1766606150, true, new b(modifier1111110, x1Var3, j11, fH111118, borderStroke4, f8, mVar3, z10, function0, function2), composerD, 54), composerD, h2.f19058i | 48);
                        if (d.P()) {
                            d.X();
                        }
                        j9 = j10;
                        modifier3 = modifier1111110;
                        x1Var2 = x1Var3;
                        j8 = j11;
                        borderStroke2 = borderStroke4;
                        f7 = f8;
                        mVar2 = mVar3;
                        z9 = z10;
                    } else {
                        composerD.r();
                        modifier3 = modifier2;
                        z9 = z7;
                        x1Var2 = x1VarA;
                        j8 = jN;
                        j9 = j7;
                        borderStroke2 = borderStroke;
                        f7 = f6;
                        mVar2 = mVar;
                    }
                    d3VarF = composerD.F();
                    if (d3VarF != null) {
                        d3VarF.a(new Function2() { // from class: b1.x4
                            public final Object invoke(Object obj, Object obj2) {
                                return z4.f(function0, modifier3, z9, x1Var2, j8, j9, borderStroke2, f7, mVar2, function2, i6, i7, (Composer) obj, ((Integer) obj2).intValue());
                            }
                        });
                    }
                }
                i13 |= 805306368;
                if ((i13 & 306783379) != 306783378) {
                    z8 = true;
                } else {
                    z8 = false;
                }
                if (composerD.g(z8, i13 & 1)) {
                    composerD.S();
                    if ((i6 & 1) != 0) {
                        if (i22 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        }
                        if (i9 != 0) {
                            z7 = true;
                        }
                        if (i11 != 0) {
                            x1VarA = q1.a();
                        }
                        if ((i7 & 16) != 0) {
                            jN = s2.f9692a.a(composerD, 6).n();
                            i13 &= -57345;
                        }
                        if ((i7 & 32) != 0) {
                            jD = f0.d(jN, composerD, (i13 >> 12) & 14);
                            i13 &= -458753;
                        } else {
                            jD = j7;
                        }
                        if (i14 != 0) {
                            borderStroke3 = null;
                        } else {
                            borderStroke3 = borderStroke;
                        }
                        if (i16 != 0) {
                            fH = h.h(0);
                        } else {
                            fH = f6;
                        }
                        if (i18 != 0) {
                            mVar3 = null;
                        } else {
                            mVar3 = mVar;
                        }
                        borderStroke4 = borderStroke3;
                        f8 = fH;
                        z10 = z7;
                        x1Var3 = x1VarA;
                        j10 = jD;
                        j11 = jN;
                    } else {
                        if (i22 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        }
                        if (i9 != 0) {
                            z7 = true;
                        }
                        if (i11 != 0) {
                            x1VarA = q1.a();
                        }
                        if ((i7 & 16) != 0) {
                            jN = s2.f9692a.a(composerD, 6).n();
                            i13 &= -57345;
                        }
                        if ((i7 & 32) != 0) {
                            jD = f0.d(jN, composerD, (i13 >> 12) & 14);
                            i13 &= -458753;
                        } else {
                            jD = j7;
                        }
                        if (i14 != 0) {
                            borderStroke3 = null;
                        } else {
                            borderStroke3 = borderStroke;
                        }
                        if (i16 != 0) {
                            fH = h.h(0);
                        } else {
                            fH = f6;
                        }
                        if (i18 != 0) {
                            mVar3 = null;
                        } else {
                            mVar3 = mVar;
                        }
                        borderStroke4 = borderStroke3;
                        f8 = fH;
                        z10 = z7;
                        x1Var3 = x1VarA;
                        j10 = jD;
                        j11 = jN;
                    }
                    composerD.J();
                    if (d.P()) {
                        d.Y(2141308794, i13, -1, "androidx.compose.material.Surface (Surface.kt:207)");
                    }
                    float fH111119 = h.h(((h) composerD.p(b2.g())).getValue() + f8);
                    Modifier modifier1111111 = modifier2;
                    b0.d(new h2[]{m0.a().d(i0.l(j10)), b2.g().d(h.e(fH111119))}, s1.v.e(-1766606150, true, new b(modifier1111111, x1Var3, j11, fH111119, borderStroke4, f8, mVar3, z10, function0, function2), composerD, 54), composerD, h2.f19058i | 48);
                    if (d.P()) {
                        d.X();
                    }
                    j9 = j10;
                    modifier3 = modifier1111111;
                    x1Var2 = x1Var3;
                    j8 = j11;
                    borderStroke2 = borderStroke4;
                    f7 = f8;
                    mVar2 = mVar3;
                    z9 = z10;
                } else {
                    composerD.r();
                    modifier3 = modifier2;
                    z9 = z7;
                    x1Var2 = x1VarA;
                    j8 = jN;
                    j9 = j7;
                    borderStroke2 = borderStroke;
                    f7 = f6;
                    mVar2 = mVar;
                }
                d3VarF = composerD.F();
                if (d3VarF != null) {
                    d3VarF.a(new Function2() { // from class: b1.x4
                        public final Object invoke(Object obj, Object obj2) {
                            return z4.f(function0, modifier3, z9, x1Var2, j8, j9, borderStroke2, f7, mVar2, function2, i6, i7, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i13 |= 100663296;
            if ((i7 & 512) != 0) {
                if ((i6 & 805306368) == 0) {
                    if (composerD.R(function2)) {
                        i20 = 536870912;
                    } else {
                        i20 = 268435456;
                    }
                    i13 |= i20;
                }
                if ((i13 & 306783379) != 306783378) {
                    z8 = true;
                } else {
                    z8 = false;
                }
                if (composerD.g(z8, i13 & 1)) {
                    composerD.S();
                    if ((i6 & 1) != 0) {
                        if (i22 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        }
                        if (i9 != 0) {
                            z7 = true;
                        }
                        if (i11 != 0) {
                            x1VarA = q1.a();
                        }
                        if ((i7 & 16) != 0) {
                            jN = s2.f9692a.a(composerD, 6).n();
                            i13 &= -57345;
                        }
                        if ((i7 & 32) != 0) {
                            jD = f0.d(jN, composerD, (i13 >> 12) & 14);
                            i13 &= -458753;
                        } else {
                            jD = j7;
                        }
                        if (i14 != 0) {
                            borderStroke3 = null;
                        } else {
                            borderStroke3 = borderStroke;
                        }
                        if (i16 != 0) {
                            fH = h.h(0);
                        } else {
                            fH = f6;
                        }
                        if (i18 != 0) {
                            mVar3 = null;
                        } else {
                            mVar3 = mVar;
                        }
                        borderStroke4 = borderStroke3;
                        f8 = fH;
                        z10 = z7;
                        x1Var3 = x1VarA;
                        j10 = jD;
                        j11 = jN;
                    } else {
                        if (i22 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        }
                        if (i9 != 0) {
                            z7 = true;
                        }
                        if (i11 != 0) {
                            x1VarA = q1.a();
                        }
                        if ((i7 & 16) != 0) {
                            jN = s2.f9692a.a(composerD, 6).n();
                            i13 &= -57345;
                        }
                        if ((i7 & 32) != 0) {
                            jD = f0.d(jN, composerD, (i13 >> 12) & 14);
                            i13 &= -458753;
                        } else {
                            jD = j7;
                        }
                        if (i14 != 0) {
                            borderStroke3 = null;
                        } else {
                            borderStroke3 = borderStroke;
                        }
                        if (i16 != 0) {
                            fH = h.h(0);
                        } else {
                            fH = f6;
                        }
                        if (i18 != 0) {
                            mVar3 = null;
                        } else {
                            mVar3 = mVar;
                        }
                        borderStroke4 = borderStroke3;
                        f8 = fH;
                        z10 = z7;
                        x1Var3 = x1VarA;
                        j10 = jD;
                        j11 = jN;
                    }
                    composerD.J();
                    if (d.P()) {
                        d.Y(2141308794, i13, -1, "androidx.compose.material.Surface (Surface.kt:207)");
                    }
                    float fH1111110 = h.h(((h) composerD.p(b2.g())).getValue() + f8);
                    Modifier modifier1111112 = modifier2;
                    b0.d(new h2[]{m0.a().d(i0.l(j10)), b2.g().d(h.e(fH1111110))}, s1.v.e(-1766606150, true, new b(modifier1111112, x1Var3, j11, fH1111110, borderStroke4, f8, mVar3, z10, function0, function2), composerD, 54), composerD, h2.f19058i | 48);
                    if (d.P()) {
                        d.X();
                    }
                    j9 = j10;
                    modifier3 = modifier1111112;
                    x1Var2 = x1Var3;
                    j8 = j11;
                    borderStroke2 = borderStroke4;
                    f7 = f8;
                    mVar2 = mVar3;
                    z9 = z10;
                } else {
                    composerD.r();
                    modifier3 = modifier2;
                    z9 = z7;
                    x1Var2 = x1VarA;
                    j8 = jN;
                    j9 = j7;
                    borderStroke2 = borderStroke;
                    f7 = f6;
                    mVar2 = mVar;
                }
                d3VarF = composerD.F();
                if (d3VarF != null) {
                    d3VarF.a(new Function2() { // from class: b1.x4
                        public final Object invoke(Object obj, Object obj2) {
                            return z4.f(function0, modifier3, z9, x1Var2, j8, j9, borderStroke2, f7, mVar2, function2, i6, i7, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i13 |= 805306368;
            if ((i13 & 306783379) != 306783378) {
                z8 = true;
            } else {
                z8 = false;
            }
            if (composerD.g(z8, i13 & 1)) {
                composerD.S();
                if ((i6 & 1) != 0) {
                    if (i22 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    }
                    if (i9 != 0) {
                        z7 = true;
                    }
                    if (i11 != 0) {
                        x1VarA = q1.a();
                    }
                    if ((i7 & 16) != 0) {
                        jN = s2.f9692a.a(composerD, 6).n();
                        i13 &= -57345;
                    }
                    if ((i7 & 32) != 0) {
                        jD = f0.d(jN, composerD, (i13 >> 12) & 14);
                        i13 &= -458753;
                    } else {
                        jD = j7;
                    }
                    if (i14 != 0) {
                        borderStroke3 = null;
                    } else {
                        borderStroke3 = borderStroke;
                    }
                    if (i16 != 0) {
                        fH = h.h(0);
                    } else {
                        fH = f6;
                    }
                    if (i18 != 0) {
                        mVar3 = null;
                    } else {
                        mVar3 = mVar;
                    }
                    borderStroke4 = borderStroke3;
                    f8 = fH;
                    z10 = z7;
                    x1Var3 = x1VarA;
                    j10 = jD;
                    j11 = jN;
                } else {
                    if (i22 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    }
                    if (i9 != 0) {
                        z7 = true;
                    }
                    if (i11 != 0) {
                        x1VarA = q1.a();
                    }
                    if ((i7 & 16) != 0) {
                        jN = s2.f9692a.a(composerD, 6).n();
                        i13 &= -57345;
                    }
                    if ((i7 & 32) != 0) {
                        jD = f0.d(jN, composerD, (i13 >> 12) & 14);
                        i13 &= -458753;
                    } else {
                        jD = j7;
                    }
                    if (i14 != 0) {
                        borderStroke3 = null;
                    } else {
                        borderStroke3 = borderStroke;
                    }
                    if (i16 != 0) {
                        fH = h.h(0);
                    } else {
                        fH = f6;
                    }
                    if (i18 != 0) {
                        mVar3 = null;
                    } else {
                        mVar3 = mVar;
                    }
                    borderStroke4 = borderStroke3;
                    f8 = fH;
                    z10 = z7;
                    x1Var3 = x1VarA;
                    j10 = jD;
                    j11 = jN;
                }
                composerD.J();
                if (d.P()) {
                    d.Y(2141308794, i13, -1, "androidx.compose.material.Surface (Surface.kt:207)");
                }
                float fH1111111 = h.h(((h) composerD.p(b2.g())).getValue() + f8);
                Modifier modifier1111113 = modifier2;
                b0.d(new h2[]{m0.a().d(i0.l(j10)), b2.g().d(h.e(fH1111111))}, s1.v.e(-1766606150, true, new b(modifier1111113, x1Var3, j11, fH1111111, borderStroke4, f8, mVar3, z10, function0, function2), composerD, 54), composerD, h2.f19058i | 48);
                if (d.P()) {
                    d.X();
                }
                j9 = j10;
                modifier3 = modifier1111113;
                x1Var2 = x1Var3;
                j8 = j11;
                borderStroke2 = borderStroke4;
                f7 = f8;
                mVar2 = mVar3;
                z9 = z10;
            } else {
                composerD.r();
                modifier3 = modifier2;
                z9 = z7;
                x1Var2 = x1VarA;
                j8 = jN;
                j9 = j7;
                borderStroke2 = borderStroke;
                f7 = f6;
                mVar2 = mVar;
            }
            d3VarF = composerD.F();
            if (d3VarF != null) {
                d3VarF.a(new Function2() { // from class: b1.x4
                    public final Object invoke(Object obj, Object obj2) {
                        return z4.f(function0, modifier3, z9, x1Var2, j8, j9, borderStroke2, f7, mVar2, function2, i6, i7, (Composer) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i13 |= 12582912;
        i18 = i7 & 256;
        if (i18 != 0) {
            if ((i6 & 100663296) == 0) {
                if (composerD.changed(mVar)) {
                    i19 = 67108864;
                } else {
                    i19 = 33554432;
                }
                i13 |= i19;
            }
            if ((i7 & 512) != 0) {
                if ((i6 & 805306368) == 0) {
                    if (composerD.R(function2)) {
                        i20 = 536870912;
                    } else {
                        i20 = 268435456;
                    }
                    i13 |= i20;
                }
                if ((i13 & 306783379) != 306783378) {
                    z8 = true;
                } else {
                    z8 = false;
                }
                if (composerD.g(z8, i13 & 1)) {
                    composerD.S();
                    if ((i6 & 1) != 0) {
                        if (i22 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        }
                        if (i9 != 0) {
                            z7 = true;
                        }
                        if (i11 != 0) {
                            x1VarA = q1.a();
                        }
                        if ((i7 & 16) != 0) {
                            jN = s2.f9692a.a(composerD, 6).n();
                            i13 &= -57345;
                        }
                        if ((i7 & 32) != 0) {
                            jD = f0.d(jN, composerD, (i13 >> 12) & 14);
                            i13 &= -458753;
                        } else {
                            jD = j7;
                        }
                        if (i14 != 0) {
                            borderStroke3 = null;
                        } else {
                            borderStroke3 = borderStroke;
                        }
                        if (i16 != 0) {
                            fH = h.h(0);
                        } else {
                            fH = f6;
                        }
                        if (i18 != 0) {
                            mVar3 = null;
                        } else {
                            mVar3 = mVar;
                        }
                        borderStroke4 = borderStroke3;
                        f8 = fH;
                        z10 = z7;
                        x1Var3 = x1VarA;
                        j10 = jD;
                        j11 = jN;
                    } else {
                        if (i22 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        }
                        if (i9 != 0) {
                            z7 = true;
                        }
                        if (i11 != 0) {
                            x1VarA = q1.a();
                        }
                        if ((i7 & 16) != 0) {
                            jN = s2.f9692a.a(composerD, 6).n();
                            i13 &= -57345;
                        }
                        if ((i7 & 32) != 0) {
                            jD = f0.d(jN, composerD, (i13 >> 12) & 14);
                            i13 &= -458753;
                        } else {
                            jD = j7;
                        }
                        if (i14 != 0) {
                            borderStroke3 = null;
                        } else {
                            borderStroke3 = borderStroke;
                        }
                        if (i16 != 0) {
                            fH = h.h(0);
                        } else {
                            fH = f6;
                        }
                        if (i18 != 0) {
                            mVar3 = null;
                        } else {
                            mVar3 = mVar;
                        }
                        borderStroke4 = borderStroke3;
                        f8 = fH;
                        z10 = z7;
                        x1Var3 = x1VarA;
                        j10 = jD;
                        j11 = jN;
                    }
                    composerD.J();
                    if (d.P()) {
                        d.Y(2141308794, i13, -1, "androidx.compose.material.Surface (Surface.kt:207)");
                    }
                    float fH1111112 = h.h(((h) composerD.p(b2.g())).getValue() + f8);
                    Modifier modifier1111114 = modifier2;
                    b0.d(new h2[]{m0.a().d(i0.l(j10)), b2.g().d(h.e(fH1111112))}, s1.v.e(-1766606150, true, new b(modifier1111114, x1Var3, j11, fH1111112, borderStroke4, f8, mVar3, z10, function0, function2), composerD, 54), composerD, h2.f19058i | 48);
                    if (d.P()) {
                        d.X();
                    }
                    j9 = j10;
                    modifier3 = modifier1111114;
                    x1Var2 = x1Var3;
                    j8 = j11;
                    borderStroke2 = borderStroke4;
                    f7 = f8;
                    mVar2 = mVar3;
                    z9 = z10;
                } else {
                    composerD.r();
                    modifier3 = modifier2;
                    z9 = z7;
                    x1Var2 = x1VarA;
                    j8 = jN;
                    j9 = j7;
                    borderStroke2 = borderStroke;
                    f7 = f6;
                    mVar2 = mVar;
                }
                d3VarF = composerD.F();
                if (d3VarF != null) {
                    d3VarF.a(new Function2() { // from class: b1.x4
                        public final Object invoke(Object obj, Object obj2) {
                            return z4.f(function0, modifier3, z9, x1Var2, j8, j9, borderStroke2, f7, mVar2, function2, i6, i7, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i13 |= 805306368;
            if ((i13 & 306783379) != 306783378) {
                z8 = true;
            } else {
                z8 = false;
            }
            if (composerD.g(z8, i13 & 1)) {
                composerD.S();
                if ((i6 & 1) != 0) {
                    if (i22 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    }
                    if (i9 != 0) {
                        z7 = true;
                    }
                    if (i11 != 0) {
                        x1VarA = q1.a();
                    }
                    if ((i7 & 16) != 0) {
                        jN = s2.f9692a.a(composerD, 6).n();
                        i13 &= -57345;
                    }
                    if ((i7 & 32) != 0) {
                        jD = f0.d(jN, composerD, (i13 >> 12) & 14);
                        i13 &= -458753;
                    } else {
                        jD = j7;
                    }
                    if (i14 != 0) {
                        borderStroke3 = null;
                    } else {
                        borderStroke3 = borderStroke;
                    }
                    if (i16 != 0) {
                        fH = h.h(0);
                    } else {
                        fH = f6;
                    }
                    if (i18 != 0) {
                        mVar3 = null;
                    } else {
                        mVar3 = mVar;
                    }
                    borderStroke4 = borderStroke3;
                    f8 = fH;
                    z10 = z7;
                    x1Var3 = x1VarA;
                    j10 = jD;
                    j11 = jN;
                } else {
                    if (i22 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    }
                    if (i9 != 0) {
                        z7 = true;
                    }
                    if (i11 != 0) {
                        x1VarA = q1.a();
                    }
                    if ((i7 & 16) != 0) {
                        jN = s2.f9692a.a(composerD, 6).n();
                        i13 &= -57345;
                    }
                    if ((i7 & 32) != 0) {
                        jD = f0.d(jN, composerD, (i13 >> 12) & 14);
                        i13 &= -458753;
                    } else {
                        jD = j7;
                    }
                    if (i14 != 0) {
                        borderStroke3 = null;
                    } else {
                        borderStroke3 = borderStroke;
                    }
                    if (i16 != 0) {
                        fH = h.h(0);
                    } else {
                        fH = f6;
                    }
                    if (i18 != 0) {
                        mVar3 = null;
                    } else {
                        mVar3 = mVar;
                    }
                    borderStroke4 = borderStroke3;
                    f8 = fH;
                    z10 = z7;
                    x1Var3 = x1VarA;
                    j10 = jD;
                    j11 = jN;
                }
                composerD.J();
                if (d.P()) {
                    d.Y(2141308794, i13, -1, "androidx.compose.material.Surface (Surface.kt:207)");
                }
                float fH1111113 = h.h(((h) composerD.p(b2.g())).getValue() + f8);
                Modifier modifier1111115 = modifier2;
                b0.d(new h2[]{m0.a().d(i0.l(j10)), b2.g().d(h.e(fH1111113))}, s1.v.e(-1766606150, true, new b(modifier1111115, x1Var3, j11, fH1111113, borderStroke4, f8, mVar3, z10, function0, function2), composerD, 54), composerD, h2.f19058i | 48);
                if (d.P()) {
                    d.X();
                }
                j9 = j10;
                modifier3 = modifier1111115;
                x1Var2 = x1Var3;
                j8 = j11;
                borderStroke2 = borderStroke4;
                f7 = f8;
                mVar2 = mVar3;
                z9 = z10;
            } else {
                composerD.r();
                modifier3 = modifier2;
                z9 = z7;
                x1Var2 = x1VarA;
                j8 = jN;
                j9 = j7;
                borderStroke2 = borderStroke;
                f7 = f6;
                mVar2 = mVar;
            }
            d3VarF = composerD.F();
            if (d3VarF != null) {
                d3VarF.a(new Function2() { // from class: b1.x4
                    public final Object invoke(Object obj, Object obj2) {
                        return z4.f(function0, modifier3, z9, x1Var2, j8, j9, borderStroke2, f7, mVar2, function2, i6, i7, (Composer) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i13 |= 100663296;
        if ((i7 & 512) != 0) {
            if ((i6 & 805306368) == 0) {
                if (composerD.R(function2)) {
                    i20 = 536870912;
                } else {
                    i20 = 268435456;
                }
                i13 |= i20;
            }
            if ((i13 & 306783379) != 306783378) {
                z8 = true;
            } else {
                z8 = false;
            }
            if (composerD.g(z8, i13 & 1)) {
                composerD.S();
                if ((i6 & 1) != 0) {
                    if (i22 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    }
                    if (i9 != 0) {
                        z7 = true;
                    }
                    if (i11 != 0) {
                        x1VarA = q1.a();
                    }
                    if ((i7 & 16) != 0) {
                        jN = s2.f9692a.a(composerD, 6).n();
                        i13 &= -57345;
                    }
                    if ((i7 & 32) != 0) {
                        jD = f0.d(jN, composerD, (i13 >> 12) & 14);
                        i13 &= -458753;
                    } else {
                        jD = j7;
                    }
                    if (i14 != 0) {
                        borderStroke3 = null;
                    } else {
                        borderStroke3 = borderStroke;
                    }
                    if (i16 != 0) {
                        fH = h.h(0);
                    } else {
                        fH = f6;
                    }
                    if (i18 != 0) {
                        mVar3 = null;
                    } else {
                        mVar3 = mVar;
                    }
                    borderStroke4 = borderStroke3;
                    f8 = fH;
                    z10 = z7;
                    x1Var3 = x1VarA;
                    j10 = jD;
                    j11 = jN;
                } else {
                    if (i22 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    }
                    if (i9 != 0) {
                        z7 = true;
                    }
                    if (i11 != 0) {
                        x1VarA = q1.a();
                    }
                    if ((i7 & 16) != 0) {
                        jN = s2.f9692a.a(composerD, 6).n();
                        i13 &= -57345;
                    }
                    if ((i7 & 32) != 0) {
                        jD = f0.d(jN, composerD, (i13 >> 12) & 14);
                        i13 &= -458753;
                    } else {
                        jD = j7;
                    }
                    if (i14 != 0) {
                        borderStroke3 = null;
                    } else {
                        borderStroke3 = borderStroke;
                    }
                    if (i16 != 0) {
                        fH = h.h(0);
                    } else {
                        fH = f6;
                    }
                    if (i18 != 0) {
                        mVar3 = null;
                    } else {
                        mVar3 = mVar;
                    }
                    borderStroke4 = borderStroke3;
                    f8 = fH;
                    z10 = z7;
                    x1Var3 = x1VarA;
                    j10 = jD;
                    j11 = jN;
                }
                composerD.J();
                if (d.P()) {
                    d.Y(2141308794, i13, -1, "androidx.compose.material.Surface (Surface.kt:207)");
                }
                float fH1111114 = h.h(((h) composerD.p(b2.g())).getValue() + f8);
                Modifier modifier1111116 = modifier2;
                b0.d(new h2[]{m0.a().d(i0.l(j10)), b2.g().d(h.e(fH1111114))}, s1.v.e(-1766606150, true, new b(modifier1111116, x1Var3, j11, fH1111114, borderStroke4, f8, mVar3, z10, function0, function2), composerD, 54), composerD, h2.f19058i | 48);
                if (d.P()) {
                    d.X();
                }
                j9 = j10;
                modifier3 = modifier1111116;
                x1Var2 = x1Var3;
                j8 = j11;
                borderStroke2 = borderStroke4;
                f7 = f8;
                mVar2 = mVar3;
                z9 = z10;
            } else {
                composerD.r();
                modifier3 = modifier2;
                z9 = z7;
                x1Var2 = x1VarA;
                j8 = jN;
                j9 = j7;
                borderStroke2 = borderStroke;
                f7 = f6;
                mVar2 = mVar;
            }
            d3VarF = composerD.F();
            if (d3VarF != null) {
                d3VarF.a(new Function2() { // from class: b1.x4
                    public final Object invoke(Object obj, Object obj2) {
                        return z4.f(function0, modifier3, z9, x1Var2, j8, j9, borderStroke2, f7, mVar2, function2, i6, i7, (Composer) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i13 |= 805306368;
        if ((i13 & 306783379) != 306783378) {
            z8 = true;
        } else {
            z8 = false;
        }
        if (composerD.g(z8, i13 & 1)) {
            composerD.S();
            if ((i6 & 1) != 0) {
                if (i22 != 0) {
                    modifier2 = Modifier.INSTANCE;
                }
                if (i9 != 0) {
                    z7 = true;
                }
                if (i11 != 0) {
                    x1VarA = q1.a();
                }
                if ((i7 & 16) != 0) {
                    jN = s2.f9692a.a(composerD, 6).n();
                    i13 &= -57345;
                }
                if ((i7 & 32) != 0) {
                    jD = f0.d(jN, composerD, (i13 >> 12) & 14);
                    i13 &= -458753;
                } else {
                    jD = j7;
                }
                if (i14 != 0) {
                    borderStroke3 = null;
                } else {
                    borderStroke3 = borderStroke;
                }
                if (i16 != 0) {
                    fH = h.h(0);
                } else {
                    fH = f6;
                }
                if (i18 != 0) {
                    mVar3 = null;
                } else {
                    mVar3 = mVar;
                }
                borderStroke4 = borderStroke3;
                f8 = fH;
                z10 = z7;
                x1Var3 = x1VarA;
                j10 = jD;
                j11 = jN;
            } else {
                if (i22 != 0) {
                    modifier2 = Modifier.INSTANCE;
                }
                if (i9 != 0) {
                    z7 = true;
                }
                if (i11 != 0) {
                    x1VarA = q1.a();
                }
                if ((i7 & 16) != 0) {
                    jN = s2.f9692a.a(composerD, 6).n();
                    i13 &= -57345;
                }
                if ((i7 & 32) != 0) {
                    jD = f0.d(jN, composerD, (i13 >> 12) & 14);
                    i13 &= -458753;
                } else {
                    jD = j7;
                }
                if (i14 != 0) {
                    borderStroke3 = null;
                } else {
                    borderStroke3 = borderStroke;
                }
                if (i16 != 0) {
                    fH = h.h(0);
                } else {
                    fH = f6;
                }
                if (i18 != 0) {
                    mVar3 = null;
                } else {
                    mVar3 = mVar;
                }
                borderStroke4 = borderStroke3;
                f8 = fH;
                z10 = z7;
                x1Var3 = x1VarA;
                j10 = jD;
                j11 = jN;
            }
            composerD.J();
            if (d.P()) {
                d.Y(2141308794, i13, -1, "androidx.compose.material.Surface (Surface.kt:207)");
            }
            float fH1111115 = h.h(((h) composerD.p(b2.g())).getValue() + f8);
            Modifier modifier1111117 = modifier2;
            b0.d(new h2[]{m0.a().d(i0.l(j10)), b2.g().d(h.e(fH1111115))}, s1.v.e(-1766606150, true, new b(modifier1111117, x1Var3, j11, fH1111115, borderStroke4, f8, mVar3, z10, function0, function2), composerD, 54), composerD, h2.f19058i | 48);
            if (d.P()) {
                d.X();
            }
            j9 = j10;
            modifier3 = modifier1111117;
            x1Var2 = x1Var3;
            j8 = j11;
            borderStroke2 = borderStroke4;
            f7 = f8;
            mVar2 = mVar3;
            z9 = z10;
        } else {
            composerD.r();
            modifier3 = modifier2;
            z9 = z7;
            x1Var2 = x1VarA;
            j8 = jN;
            j9 = j7;
            borderStroke2 = borderStroke;
            f7 = f6;
            mVar2 = mVar;
        }
        d3VarF = composerD.F();
        if (d3VarF != null) {
            d3VarF.a(new Function2() { // from class: b1.x4
                public final Object invoke(Object obj, Object obj2) {
                    return z4.f(function0, modifier3, z9, x1Var2, j8, j9, borderStroke2, f7, mVar2, function2, i6, i7, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit e(Modifier modifier, x1 x1Var, long j6, long j7, BorderStroke borderStroke, float f6, Function2 function2, int i6, int i7, Composer composer, int i8) {
        c(modifier, x1Var, j6, j7, borderStroke, f6, function2, composer, k2.a(i6 | 1), i7);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit f(Function0 function0, Modifier modifier, boolean z6, x1 x1Var, long j6, long j7, BorderStroke borderStroke, float f6, m mVar, Function2 function2, int i6, int i7, Composer composer, int i8) {
        d(function0, modifier, z6, x1Var, j6, j7, borderStroke, f6, mVar, function2, composer, k2.a(i6 | 1), i7);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Modifier i(Modifier modifier, x1 x1Var, long j6, BorderStroke borderStroke, float f6) {
        Modifier modifierB = l.b(modifier, f6, x1Var, false, 0L, 0L, 24, null);
        Modifier modifierG = Modifier.INSTANCE;
        if (borderStroke != null) {
            modifierG = androidx.compose.foundation.m.g(modifierG, borderStroke, x1Var);
        }
        return c2.e.a(androidx.compose.foundation.h.c(modifierB.then(modifierG), j6, x1Var), x1Var);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final long j(long j6, y1 y1Var, float f6, Composer composer, int i6) {
        long jA;
        if (d.P()) {
            d.Y(1561611256, i6, -1, "androidx.compose.material.surfaceColorAtElevation (Surface.kt:479)");
        }
        if (!i0.r(j6, s2.f9692a.a(composer, 6).n()) || y1Var == null) {
            composer.v(-1124526507);
            composer.t();
            jA = j6;
        } else {
            composer.v(-1124594614);
            jA = y1Var.a(j6, f6, composer, (i6 & 14) | ((i6 >> 3) & LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA) | ((i6 << 3) & 896));
            composer.t();
        }
        if (d.P()) {
            d.X();
        }
        return jA;
    }
}
