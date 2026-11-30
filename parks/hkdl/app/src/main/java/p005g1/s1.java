package p005g1;

import androidx.compose.foundation.layout.g3;
import androidx.compose.foundation.layout.o2;
import androidx.compose.foundation.w;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.d;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.graphics.i0;
import androidx.compose.ui.graphics.z1;
import androidx.compose.ui.platform.g1;
import com.baidu.location.LocationConst;
import e0.m;
import e2.k;
import g2.Stroke;
import g2.f;
import j1.a0;
import j1.j;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.FloatCompanionObject;
import kotlin.jvm.internal.SourceDebugExtension;
import p008k1.d3;
import p008k1.k2;
import p008k1.n3;
import u3.h;
import y1.e;
import z.h0;
import z.h2;
import z.l;
import z.o;
import z.p3;
import z.s2;
import z.v2;

/* JADX INFO: loaded from: hkdl-dex\classes.dex */
@Metadata(d1 = {"\u0000^\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\u001aW\u0010\f\u001a\u00020\u00032\u0006\u0010\u0001\u001a\u00020\u00002\u0014\u0010\u0004\u001a\u0010\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00022\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\u0007\u001a\u00020\u00002\b\b\u0002\u0010\t\u001a\u00020\b2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0007¢\u0006\u0004\b\f\u0010\r\u001aa\u0010\u0015\u001a\u00020\u00032\u0006\u0010\u000f\u001a\u00020\u000e2\u000e\u0010\u0011\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00102\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0014\u001a\u00020\u00122\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\u0007\u001a\u00020\u00002\b\b\u0002\u0010\t\u001a\u00020\b2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0007¢\u0006\u0004\b\u0015\u0010\u0016\u001a?\u0010\u0018\u001a\u00020\u00032\u0006\u0010\u0007\u001a\u00020\u00002\u0006\u0010\u0017\u001a\u00020\u000e2\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0014\u001a\u00020\u0012H\u0003¢\u0006\u0004\b\u0018\u0010\u0019\u001a3\u0010!\u001a\u00020\u0003*\u00020\u001a2\u0006\u0010\u001c\u001a\u00020\u001b2\u0006\u0010\u001d\u001a\u00020\u001b2\u0006\u0010\u001f\u001a\u00020\u001e2\u0006\u0010 \u001a\u00020\u0012H\u0002¢\u0006\u0004\b!\u0010\"\u001a;\u0010(\u001a\u00020\u0003*\u00020\u001a2\u0006\u0010#\u001a\u00020\u001b2\u0006\u0010$\u001a\u00020\u001e2\u0006\u0010%\u001a\u00020\u001e2\u0006\u0010 \u001a\u00020\u00122\u0006\u0010'\u001a\u00020&H\u0002¢\u0006\u0004\b(\u0010)\"\u0014\u0010-\u001a\u00020*8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b+\u0010,\"\u0014\u0010/\u001a\u00020*8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b.\u0010,\"\u0014\u00101\u001a\u00020*8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b0\u0010,¨\u00062"}, d2 = {"", "checked", "Lkotlin/Function1;", "", "onCheckedChange", "Landroidx/compose/ui/Modifier;", "modifier", "enabled", "Lg1/l1;", "colors", "Le0/m;", "interactionSource", "f", "(ZLkotlin/jvm/functions/Function1;Landroidx/compose/ui/Modifier;ZLg1/l1;Le0/m;Landroidx/compose/runtime/Composer;II)V", "Lf3/a;", LocationConst.HDYawConst.KEY_HD_YAW_STATE, "Lkotlin/Function0;", "onClick", "Lg2/k;", "checkmarkStroke", "outlineStroke", "l", "(Lf3/a;Lkotlin/jvm/functions/Function0;Lg2/k;Lg2/k;Landroidx/compose/ui/Modifier;ZLg1/l1;Le0/m;Landroidx/compose/runtime/Composer;II)V", "value", "i", "(ZLf3/a;Landroidx/compose/ui/Modifier;Lg1/l1;Lg2/k;Lg2/k;Landroidx/compose/runtime/Composer;I)V", "Lg2/f;", "Landroidx/compose/ui/graphics/i0;", "boxColor", "borderColor", "", "radius", "stroke", "n", "(Lg2/f;JJFLg2/k;)V", "checkColor", "checkFraction", "crossCenterGravitation", "Lg1/k1;", "drawingCache", "o", "(Lg2/f;JFFLg2/k;Lg1/k1;)V", "Lu3/h;", "a", "F", "CheckboxDefaultPadding", "b", "CheckboxSize", "c", "RadiusSize", "material3"}, k = 2, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nCheckbox.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Checkbox.kt\nandroidx/compose/material3/CheckboxKt\n+ 2 CompositionLocal.kt\nandroidx/compose/runtime/CompositionLocal\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 4 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 5 Dp.kt\nandroidx/compose/ui/unit/Dp\n+ 6 Transition.kt\nandroidx/compose/animation/core/TransitionKt\n+ 7 Size.kt\nandroidx/compose/ui/geometry/Size\n+ 8 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n+ 9 InlineClassHelper.jvm.kt\nandroidx/compose/ui/util/InlineClassHelper_jvmKt\n+ 10 Size.kt\nandroidx/compose/ui/geometry/SizeKt\n+ 11 CornerRadius.kt\nandroidx/compose/ui/geometry/CornerRadiusKt\n+ 12 Offset.kt\nandroidx/compose/ui/geometry/OffsetKt\n+ 13 Dp.kt\nandroidx/compose/ui/unit/DpKt\n*L\n1#1,739:1\n75#2:740\n75#2:754\n1#3:741\n1282#4,6:742\n1282#4,6:748\n1282#4,6:774\n1282#4,6:780\n60#5:755\n1925#6:756\n1923#6:757\n1832#6,7:758\n1925#6:765\n1923#6:766\n1832#6,7:767\n57#7:786\n57#7:821\n60#8:787\n53#8,3:790\n53#8,3:794\n53#8,3:798\n53#8,3:802\n53#8,3:806\n53#8,3:810\n53#8,3:814\n53#8,3:818\n60#8:822\n22#9:788\n22#9:823\n33#10:789\n33#10:801\n33#10:813\n33#11:793\n33#11:805\n33#11:817\n30#12:797\n30#12:809\n113#13:824\n113#13:825\n113#13:826\n*S KotlinDebug\n*F\n+ 1 Checkbox.kt\nandroidx/compose/material3/CheckboxKt\n*L\n99#1:740\n216#1:754\n104#1:742,6\n167#1:748,6\n440#1:774,6\n444#1:780,6\n285#1:755\n406#1:756\n406#1:757\n406#1:758,7\n424#1:765\n424#1:766\n424#1:767,7\n463#1:786\n496#1:821\n463#1:787\n467#1:790,3\n468#1:794,3\n474#1:798,3\n475#1:802,3\n476#1:806,3\n481#1:810,3\n482#1:814,3\n483#1:818,3\n496#1:822\n463#1:788\n496#1:823\n467#1:789\n475#1:801\n482#1:813\n468#1:793\n476#1:805\n483#1:817\n474#1:797\n481#1:809\n736#1:824\n737#1:825\n738#1:826\n*E\n"})
public final class s1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final float f14757a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final float f14758b = h.h(20);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final float f14759c;

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    static final class a implements Function3<h2.b<f3.a>, Composer, Integer, h0<Float>> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ h0<Float> f14760a;

        a(h0<Float> h0Var) {
            this.f14760a = h0Var;
        }

        public final h0<Float> a(h2.b<f3.a> bVar, Composer composer, int i6) {
            h0<Float> h0VarG;
            composer.v(630790831);
            if (d.P()) {
                d.Y(630790831, i6, -1, "androidx.compose.material3.CheckboxImpl.<anonymous> (Checkbox.kt:425)");
            }
            f3.a aVarD = bVar.d();
            f3.a aVar = f3.a.Off;
            if (aVarD == aVar) {
                h0VarG = l.h(0, 1, null);
            } else {
                h0VarG = bVar.c() == aVar ? l.g(100) : this.f14760a;
            }
            if (d.P()) {
                d.X();
            }
            composer.t();
            return h0VarG;
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
            return a((h2.b) obj, (Composer) obj2, ((Number) obj3).intValue());
        }
    }

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    static final class b implements Function3<h2.b<f3.a>, Composer, Integer, h0<Float>> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ h0<Float> f14761a;

        b(h0<Float> h0Var) {
            this.f14761a = h0Var;
        }

        public final h0<Float> a(h2.b<f3.a> bVar, Composer composer, int i6) {
            composer.v(1780794470);
            if (d.P()) {
                d.Y(1780794470, i6, -1, "androidx.compose.material3.CheckboxImpl.<anonymous> (Checkbox.kt:407)");
            }
            f3.a aVarD = bVar.d();
            f3.a aVar = f3.a.Off;
            h0<Float> h0VarG = (aVarD != aVar && bVar.c() == aVar) ? l.g(100) : this.f14761a;
            if (d.P()) {
                d.X();
            }
            composer.t();
            return h0VarG;
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
            return a((h2.b) obj, (Composer) obj2, ((Number) obj3).intValue());
        }
    }

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    public /* synthetic */ class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f14762a;

        static {
            int[] iArr = new int[f3.a.values().length];
            try {
                iArr[f3.a.On.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[f3.a.Off.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[f3.a.Indeterminate.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            f14762a = iArr;
        }
    }

    static {
        float f6 = 2;
        f14757a = h.h(f6);
        f14759c = h.h(f6);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    /* JADX WARN: Code duplicated, block: B:100:0x013e  */
    /* JADX WARN: Code duplicated, block: B:103:0x0145  */
    /* JADX WARN: Code duplicated, block: B:106:0x014f  */
    /* JADX WARN: Code duplicated, block: B:108:0x0157  */
    /* JADX WARN: Code duplicated, block: B:110:0x0167  */
    /* JADX WARN: Code duplicated, block: B:113:0x01aa  */
    /* JADX WARN: Code duplicated, block: B:115:0x01b2  */
    /* JADX WARN: Code duplicated, block: B:118:0x01c1  */
    /* JADX WARN: Code duplicated, block: B:120:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:36:0x005d  */
    /* JADX WARN: Code duplicated, block: B:38:0x0062  */
    /* JADX WARN: Code duplicated, block: B:40:0x0066  */
    /* JADX WARN: Code duplicated, block: B:42:0x006e  */
    /* JADX WARN: Code duplicated, block: B:43:0x0071  */
    /* JADX WARN: Code duplicated, block: B:47:0x0078  */
    /* JADX WARN: Code duplicated, block: B:49:0x007c  */
    /* JADX WARN: Code duplicated, block: B:51:0x0084  */
    /* JADX WARN: Code duplicated, block: B:52:0x0087  */
    /* JADX WARN: Code duplicated, block: B:55:0x008d  */
    /* JADX WARN: Code duplicated, block: B:58:0x0095  */
    /* JADX WARN: Code duplicated, block: B:60:0x0099  */
    /* JADX WARN: Code duplicated, block: B:62:0x009c  */
    /* JADX WARN: Code duplicated, block: B:64:0x00a4  */
    /* JADX WARN: Code duplicated, block: B:65:0x00a7  */
    /* JADX WARN: Code duplicated, block: B:69:0x00b7  */
    /* JADX WARN: Code duplicated, block: B:70:0x00ba  */
    /* JADX WARN: Code duplicated, block: B:73:0x00c4  */
    /* JADX WARN: Code duplicated, block: B:75:0x00cf  */
    /* JADX WARN: Code duplicated, block: B:81:0x00df A[PHI: r4 r9 r11 r12
  0x00df: PHI (r4v25 int) = (r4v20 int), (r4v17 int), (r4v26 int) binds: [B:90:0x00fb, B:79:0x00db, B:80:0x00dd] A[DONT_GENERATE, DONT_INLINE]
  0x00df: PHI (r9v19 androidx.compose.ui.Modifier) = (r9v4 androidx.compose.ui.Modifier), (r9v2 androidx.compose.ui.Modifier), (r9v2 androidx.compose.ui.Modifier) binds: [B:90:0x00fb, B:79:0x00db, B:80:0x00dd] A[DONT_GENERATE, DONT_INLINE]
  0x00df: PHI (r11v6 boolean) = (r11v3 boolean), (r11v2 boolean), (r11v2 boolean) binds: [B:90:0x00fb, B:79:0x00db, B:80:0x00dd] A[DONT_GENERATE, DONT_INLINE]
  0x00df: PHI (r12v10 g1.l1) = (r12v7 g1.l1), (r12v6 g1.l1), (r12v6 g1.l1) binds: [B:90:0x00fb, B:79:0x00db, B:80:0x00dd] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:83:0x00e5 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:84:0x00e7  */
    /* JADX WARN: Code duplicated, block: B:86:0x00ec  */
    /* JADX WARN: Code duplicated, block: B:89:0x00f2  */
    /* JADX WARN: Code duplicated, block: B:91:0x00fd  */
    /* JADX WARN: Code duplicated, block: B:94:0x010b  */
    /* JADX WARN: Code duplicated, block: B:97:0x0131  */
    /* JADX WARN: Code duplicated, block: B:99:0x013b  */
    public static final void f(final boolean z6, final Function1<? super Boolean, Unit> function1, Modifier modifier, boolean z7, l1 l1Var, m mVar, Composer composer, final int i6, final int i7) throws NoWhenBranchMatchedException {
        int i8;
        Modifier modifier2;
        int i9;
        boolean z8;
        int i10;
        l1 l1VarA;
        int i11;
        m mVar2;
        int i12;
        boolean z9;
        Composer composer2;
        final Modifier modifier3;
        final boolean z10;
        final l1 l1Var2;
        final m mVar3;
        d3 d3VarF;
        boolean z11;
        l1 l1Var3;
        m mVar4;
        Function0 function0;
        boolean z12;
        boolean z13;
        Object objO;
        Composer composerD = composer.D(-1406741137);
        if ((i7 & 1) != 0) {
            i8 = i6 | 6;
        } else if ((i6 & 6) == 0) {
            i8 = (composerD.w(z6) ? 4 : 2) | i6;
        } else {
            i8 = i6;
        }
        if ((i7 & 2) != 0) {
            i8 |= 48;
        } else if ((i6 & 48) == 0) {
            i8 |= composerD.R(function1) ? 32 : 16;
        }
        int i13 = i7 & 4;
        if (i13 == 0) {
            if ((i6 & 384) == 0) {
                modifier2 = modifier;
                i8 |= composerD.changed(modifier2) ? 256 : 128;
            }
            i9 = i7 & 8;
            if (i9 != 0) {
                if ((i6 & 3072) == 0) {
                    z8 = z7;
                    if (composerD.w(z8)) {
                        i10 = 2048;
                    } else {
                        i10 = 1024;
                    }
                    i8 |= i10;
                }
                if ((i6 & 24576) == 0) {
                    if ((i7 & 16) == 0) {
                        l1VarA = l1Var;
                        int i14 = composerD.changed(l1VarA) ? 16384 : 8192;
                        i8 |= i14;
                    } else {
                        l1VarA = l1Var;
                    }
                    i8 |= i14;
                } else {
                    l1VarA = l1Var;
                }
                i11 = i7 & 32;
                if (i11 != 0) {
                    if ((196608 & i6) == 0) {
                        mVar2 = mVar;
                        if (composerD.changed(mVar2)) {
                            i12 = 131072;
                        } else {
                            i12 = 65536;
                        }
                        i8 |= i12;
                    }
                    if ((74899 & i8) != 74898) {
                        z9 = true;
                    } else {
                        z9 = false;
                    }
                    if (composerD.g(z9, i8 & 1)) {
                        composerD.S();
                        if ((i6 & 1) != 0 || composerD.s()) {
                            if (i13 != 0) {
                                modifier2 = Modifier.INSTANCE;
                            }
                            if (i9 != 0) {
                                z8 = true;
                            }
                            if ((i7 & 16) != 0) {
                                i8 &= -57345;
                                l1VarA = m1.f14012a.a(composerD, 6);
                            }
                            if (i11 != 0) {
                                z11 = z8;
                                l1Var3 = l1VarA;
                                mVar4 = null;
                            }
                            Modifier modifier4 = modifier2;
                            composerD.J();
                            if (d.P()) {
                                d.Y(-1406741137, i8, -1, "androidx.compose.material3.Checkbox (Checkbox.kt:97)");
                            }
                            float fFloor = (float) Math.floor(((u3.d) composerD.p(g1.f())).V1(m1.f14012a.d()));
                            f3.a aVarA = f3.b.a(z6);
                            if (function1 != null) {
                                composerD.v(2066152950);
                                if ((i8 & LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA) == 32) {
                                    z12 = true;
                                } else {
                                    z12 = false;
                                }
                                z13 = z12 | ((i8 & 14) == 4);
                                objO = composerD.O();
                                if (z13 || objO == Composer.INSTANCE.a()) {
                                    objO = new Function0() { // from class: g1.n1
                                        public final Object invoke() {
                                            return s1.g(function1, z6);
                                        }
                                    };
                                    composerD.I(objO);
                                }
                                composerD.t();
                                function0 = (Function0) objO;
                            } else {
                                composerD.v(2066218639);
                                composerD.t();
                                function0 = null;
                            }
                            composer2 = composerD;
                            l(aVarA, function0, new Stroke(fFloor, 0.0f, z1.INSTANCE.c(), 0, null, 26, null), new Stroke(fFloor, 0.0f, 0, 0, null, 30, null), modifier4, z11, l1Var3, mVar4, composer2, (i8 << 6) & 33546240, 0);
                            if (d.P()) {
                                d.X();
                            }
                            modifier3 = modifier4;
                            z10 = z11;
                            l1Var2 = l1Var3;
                            mVar3 = mVar4;
                        } else {
                            composerD.r();
                            if ((i7 & 16) != 0) {
                                i8 &= -57345;
                            }
                        }
                        z11 = z8;
                        mVar4 = mVar2;
                        l1Var3 = l1VarA;
                        Modifier modifier5 = modifier2;
                        composerD.J();
                        if (d.P()) {
                            d.Y(-1406741137, i8, -1, "androidx.compose.material3.Checkbox (Checkbox.kt:97)");
                        }
                        float fFloor2 = (float) Math.floor(((u3.d) composerD.p(g1.f())).V1(m1.f14012a.d()));
                        f3.a aVarA2 = f3.b.a(z6);
                        if (function1 != null) {
                            composerD.v(2066152950);
                            if ((i8 & LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA) == 32) {
                                z12 = true;
                            } else {
                                z12 = false;
                            }
                            z13 = z12 | ((i8 & 14) == 4);
                            objO = composerD.O();
                            if (z13) {
                                objO = new Function0() { // from class: g1.n1
                                    public final Object invoke() {
                                        return s1.g(function1, z6);
                                    }
                                };
                                composerD.I(objO);
                            } else {
                                objO = new Function0() { // from class: g1.n1
                                    public final Object invoke() {
                                        return s1.g(function1, z6);
                                    }
                                };
                                composerD.I(objO);
                            }
                            composerD.t();
                            function0 = (Function0) objO;
                        } else {
                            composerD.v(2066218639);
                            composerD.t();
                            function0 = null;
                        }
                        composer2 = composerD;
                        l(aVarA2, function0, new Stroke(fFloor2, 0.0f, z1.INSTANCE.c(), 0, null, 26, null), new Stroke(fFloor2, 0.0f, 0, 0, null, 30, null), modifier5, z11, l1Var3, mVar4, composer2, (i8 << 6) & 33546240, 0);
                        if (d.P()) {
                            d.X();
                        }
                        modifier3 = modifier5;
                        z10 = z11;
                        l1Var2 = l1Var3;
                        mVar3 = mVar4;
                    } else {
                        composer2 = composerD;
                        composer2.r();
                        modifier3 = modifier2;
                        z10 = z8;
                        l1Var2 = l1VarA;
                        mVar3 = mVar2;
                    }
                    d3VarF = composer2.F();
                    if (d3VarF != null) {
                        d3VarF.a(new Function2() { // from class: g1.o1
                            public final Object invoke(Object obj, Object obj2) {
                                return s1.h(z6, function1, modifier3, z10, l1Var2, mVar3, i6, i7, (Composer) obj, ((Integer) obj2).intValue());
                            }
                        });
                    }
                }
                i8 |= 196608;
                mVar2 = mVar;
                if ((74899 & i8) != 74898) {
                    z9 = true;
                } else {
                    z9 = false;
                }
                if (composerD.g(z9, i8 & 1)) {
                    composerD.S();
                    if ((i6 & 1) != 0) {
                        if (i13 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        }
                        if (i9 != 0) {
                            z8 = true;
                        }
                        if ((i7 & 16) != 0) {
                            i8 &= -57345;
                            l1VarA = m1.f14012a.a(composerD, 6);
                        }
                        if (i11 != 0) {
                            z11 = z8;
                            l1Var3 = l1VarA;
                            mVar4 = null;
                        } else {
                            z11 = z8;
                            mVar4 = mVar2;
                            l1Var3 = l1VarA;
                        }
                    } else {
                        if (i13 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        }
                        if (i9 != 0) {
                            z8 = true;
                        }
                        if ((i7 & 16) != 0) {
                            i8 &= -57345;
                            l1VarA = m1.f14012a.a(composerD, 6);
                        }
                        if (i11 != 0) {
                            z11 = z8;
                            l1Var3 = l1VarA;
                            mVar4 = null;
                        } else {
                            z11 = z8;
                            mVar4 = mVar2;
                            l1Var3 = l1VarA;
                        }
                    }
                    Modifier modifier6 = modifier2;
                    composerD.J();
                    if (d.P()) {
                        d.Y(-1406741137, i8, -1, "androidx.compose.material3.Checkbox (Checkbox.kt:97)");
                    }
                    float fFloor3 = (float) Math.floor(((u3.d) composerD.p(g1.f())).V1(m1.f14012a.d()));
                    f3.a aVarA3 = f3.b.a(z6);
                    if (function1 != null) {
                        composerD.v(2066152950);
                        if ((i8 & LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA) == 32) {
                            z12 = true;
                        } else {
                            z12 = false;
                        }
                        z13 = z12 | ((i8 & 14) == 4);
                        objO = composerD.O();
                        if (z13) {
                            objO = new Function0() { // from class: g1.n1
                                public final Object invoke() {
                                    return s1.g(function1, z6);
                                }
                            };
                            composerD.I(objO);
                        } else {
                            objO = new Function0() { // from class: g1.n1
                                public final Object invoke() {
                                    return s1.g(function1, z6);
                                }
                            };
                            composerD.I(objO);
                        }
                        composerD.t();
                        function0 = (Function0) objO;
                    } else {
                        composerD.v(2066218639);
                        composerD.t();
                        function0 = null;
                    }
                    composer2 = composerD;
                    l(aVarA3, function0, new Stroke(fFloor3, 0.0f, z1.INSTANCE.c(), 0, null, 26, null), new Stroke(fFloor3, 0.0f, 0, 0, null, 30, null), modifier6, z11, l1Var3, mVar4, composer2, (i8 << 6) & 33546240, 0);
                    if (d.P()) {
                        d.X();
                    }
                    modifier3 = modifier6;
                    z10 = z11;
                    l1Var2 = l1Var3;
                    mVar3 = mVar4;
                } else {
                    composer2 = composerD;
                    composer2.r();
                    modifier3 = modifier2;
                    z10 = z8;
                    l1Var2 = l1VarA;
                    mVar3 = mVar2;
                }
                d3VarF = composer2.F();
                if (d3VarF != null) {
                    d3VarF.a(new Function2() { // from class: g1.o1
                        public final Object invoke(Object obj, Object obj2) {
                            return s1.h(z6, function1, modifier3, z10, l1Var2, mVar3, i6, i7, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i8 |= 3072;
            z8 = z7;
            if ((i6 & 24576) == 0) {
                if ((i7 & 16) == 0) {
                    l1VarA = l1Var;
                    if (composerD.changed(l1VarA)) {
                    }
                    i8 |= i14;
                } else {
                    l1VarA = l1Var;
                }
                i8 |= i14;
            } else {
                l1VarA = l1Var;
            }
            i11 = i7 & 32;
            if (i11 != 0) {
                if ((196608 & i6) == 0) {
                    mVar2 = mVar;
                    if (composerD.changed(mVar2)) {
                        i12 = 131072;
                    } else {
                        i12 = 65536;
                    }
                    i8 |= i12;
                }
                if ((74899 & i8) != 74898) {
                    z9 = true;
                } else {
                    z9 = false;
                }
                if (composerD.g(z9, i8 & 1)) {
                    composerD.S();
                    if ((i6 & 1) != 0) {
                        if (i13 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        }
                        if (i9 != 0) {
                            z8 = true;
                        }
                        if ((i7 & 16) != 0) {
                            i8 &= -57345;
                            l1VarA = m1.f14012a.a(composerD, 6);
                        }
                        if (i11 != 0) {
                            z11 = z8;
                            l1Var3 = l1VarA;
                            mVar4 = null;
                        } else {
                            z11 = z8;
                            mVar4 = mVar2;
                            l1Var3 = l1VarA;
                        }
                    } else {
                        if (i13 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        }
                        if (i9 != 0) {
                            z8 = true;
                        }
                        if ((i7 & 16) != 0) {
                            i8 &= -57345;
                            l1VarA = m1.f14012a.a(composerD, 6);
                        }
                        if (i11 != 0) {
                            z11 = z8;
                            l1Var3 = l1VarA;
                            mVar4 = null;
                        } else {
                            z11 = z8;
                            mVar4 = mVar2;
                            l1Var3 = l1VarA;
                        }
                    }
                    Modifier modifier7 = modifier2;
                    composerD.J();
                    if (d.P()) {
                        d.Y(-1406741137, i8, -1, "androidx.compose.material3.Checkbox (Checkbox.kt:97)");
                    }
                    float fFloor4 = (float) Math.floor(((u3.d) composerD.p(g1.f())).V1(m1.f14012a.d()));
                    f3.a aVarA4 = f3.b.a(z6);
                    if (function1 != null) {
                        composerD.v(2066152950);
                        if ((i8 & LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA) == 32) {
                            z12 = true;
                        } else {
                            z12 = false;
                        }
                        z13 = z12 | ((i8 & 14) == 4);
                        objO = composerD.O();
                        if (z13) {
                            objO = new Function0() { // from class: g1.n1
                                public final Object invoke() {
                                    return s1.g(function1, z6);
                                }
                            };
                            composerD.I(objO);
                        } else {
                            objO = new Function0() { // from class: g1.n1
                                public final Object invoke() {
                                    return s1.g(function1, z6);
                                }
                            };
                            composerD.I(objO);
                        }
                        composerD.t();
                        function0 = (Function0) objO;
                    } else {
                        composerD.v(2066218639);
                        composerD.t();
                        function0 = null;
                    }
                    composer2 = composerD;
                    l(aVarA4, function0, new Stroke(fFloor4, 0.0f, z1.INSTANCE.c(), 0, null, 26, null), new Stroke(fFloor4, 0.0f, 0, 0, null, 30, null), modifier7, z11, l1Var3, mVar4, composer2, (i8 << 6) & 33546240, 0);
                    if (d.P()) {
                        d.X();
                    }
                    modifier3 = modifier7;
                    z10 = z11;
                    l1Var2 = l1Var3;
                    mVar3 = mVar4;
                } else {
                    composer2 = composerD;
                    composer2.r();
                    modifier3 = modifier2;
                    z10 = z8;
                    l1Var2 = l1VarA;
                    mVar3 = mVar2;
                }
                d3VarF = composer2.F();
                if (d3VarF != null) {
                    d3VarF.a(new Function2() { // from class: g1.o1
                        public final Object invoke(Object obj, Object obj2) {
                            return s1.h(z6, function1, modifier3, z10, l1Var2, mVar3, i6, i7, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i8 |= 196608;
            mVar2 = mVar;
            if ((74899 & i8) != 74898) {
                z9 = true;
            } else {
                z9 = false;
            }
            if (composerD.g(z9, i8 & 1)) {
                composerD.S();
                if ((i6 & 1) != 0) {
                    if (i13 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    }
                    if (i9 != 0) {
                        z8 = true;
                    }
                    if ((i7 & 16) != 0) {
                        i8 &= -57345;
                        l1VarA = m1.f14012a.a(composerD, 6);
                    }
                    if (i11 != 0) {
                        z11 = z8;
                        l1Var3 = l1VarA;
                        mVar4 = null;
                    } else {
                        z11 = z8;
                        mVar4 = mVar2;
                        l1Var3 = l1VarA;
                    }
                } else {
                    if (i13 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    }
                    if (i9 != 0) {
                        z8 = true;
                    }
                    if ((i7 & 16) != 0) {
                        i8 &= -57345;
                        l1VarA = m1.f14012a.a(composerD, 6);
                    }
                    if (i11 != 0) {
                        z11 = z8;
                        l1Var3 = l1VarA;
                        mVar4 = null;
                    } else {
                        z11 = z8;
                        mVar4 = mVar2;
                        l1Var3 = l1VarA;
                    }
                }
                Modifier modifier8 = modifier2;
                composerD.J();
                if (d.P()) {
                    d.Y(-1406741137, i8, -1, "androidx.compose.material3.Checkbox (Checkbox.kt:97)");
                }
                float fFloor5 = (float) Math.floor(((u3.d) composerD.p(g1.f())).V1(m1.f14012a.d()));
                f3.a aVarA5 = f3.b.a(z6);
                if (function1 != null) {
                    composerD.v(2066152950);
                    if ((i8 & LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA) == 32) {
                        z12 = true;
                    } else {
                        z12 = false;
                    }
                    z13 = z12 | ((i8 & 14) == 4);
                    objO = composerD.O();
                    if (z13) {
                        objO = new Function0() { // from class: g1.n1
                            public final Object invoke() {
                                return s1.g(function1, z6);
                            }
                        };
                        composerD.I(objO);
                    } else {
                        objO = new Function0() { // from class: g1.n1
                            public final Object invoke() {
                                return s1.g(function1, z6);
                            }
                        };
                        composerD.I(objO);
                    }
                    composerD.t();
                    function0 = (Function0) objO;
                } else {
                    composerD.v(2066218639);
                    composerD.t();
                    function0 = null;
                }
                composer2 = composerD;
                l(aVarA5, function0, new Stroke(fFloor5, 0.0f, z1.INSTANCE.c(), 0, null, 26, null), new Stroke(fFloor5, 0.0f, 0, 0, null, 30, null), modifier8, z11, l1Var3, mVar4, composer2, (i8 << 6) & 33546240, 0);
                if (d.P()) {
                    d.X();
                }
                modifier3 = modifier8;
                z10 = z11;
                l1Var2 = l1Var3;
                mVar3 = mVar4;
            } else {
                composer2 = composerD;
                composer2.r();
                modifier3 = modifier2;
                z10 = z8;
                l1Var2 = l1VarA;
                mVar3 = mVar2;
            }
            d3VarF = composer2.F();
            if (d3VarF != null) {
                d3VarF.a(new Function2() { // from class: g1.o1
                    public final Object invoke(Object obj, Object obj2) {
                        return s1.h(z6, function1, modifier3, z10, l1Var2, mVar3, i6, i7, (Composer) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i8 |= 384;
        modifier2 = modifier;
        i9 = i7 & 8;
        if (i9 != 0) {
            if ((i6 & 3072) == 0) {
                z8 = z7;
                if (composerD.w(z8)) {
                    i10 = 2048;
                } else {
                    i10 = 1024;
                }
                i8 |= i10;
            }
            if ((i6 & 24576) == 0) {
                if ((i7 & 16) == 0) {
                    l1VarA = l1Var;
                    if (composerD.changed(l1VarA)) {
                    }
                    i8 |= i14;
                } else {
                    l1VarA = l1Var;
                }
                i8 |= i14;
            } else {
                l1VarA = l1Var;
            }
            i11 = i7 & 32;
            if (i11 != 0) {
                if ((196608 & i6) == 0) {
                    mVar2 = mVar;
                    if (composerD.changed(mVar2)) {
                        i12 = 131072;
                    } else {
                        i12 = 65536;
                    }
                    i8 |= i12;
                }
                if ((74899 & i8) != 74898) {
                    z9 = true;
                } else {
                    z9 = false;
                }
                if (composerD.g(z9, i8 & 1)) {
                    composerD.S();
                    if ((i6 & 1) != 0) {
                        if (i13 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        }
                        if (i9 != 0) {
                            z8 = true;
                        }
                        if ((i7 & 16) != 0) {
                            i8 &= -57345;
                            l1VarA = m1.f14012a.a(composerD, 6);
                        }
                        if (i11 != 0) {
                            z11 = z8;
                            l1Var3 = l1VarA;
                            mVar4 = null;
                        } else {
                            z11 = z8;
                            mVar4 = mVar2;
                            l1Var3 = l1VarA;
                        }
                    } else {
                        if (i13 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        }
                        if (i9 != 0) {
                            z8 = true;
                        }
                        if ((i7 & 16) != 0) {
                            i8 &= -57345;
                            l1VarA = m1.f14012a.a(composerD, 6);
                        }
                        if (i11 != 0) {
                            z11 = z8;
                            l1Var3 = l1VarA;
                            mVar4 = null;
                        } else {
                            z11 = z8;
                            mVar4 = mVar2;
                            l1Var3 = l1VarA;
                        }
                    }
                    Modifier modifier9 = modifier2;
                    composerD.J();
                    if (d.P()) {
                        d.Y(-1406741137, i8, -1, "androidx.compose.material3.Checkbox (Checkbox.kt:97)");
                    }
                    float fFloor6 = (float) Math.floor(((u3.d) composerD.p(g1.f())).V1(m1.f14012a.d()));
                    f3.a aVarA6 = f3.b.a(z6);
                    if (function1 != null) {
                        composerD.v(2066152950);
                        if ((i8 & LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA) == 32) {
                            z12 = true;
                        } else {
                            z12 = false;
                        }
                        z13 = z12 | ((i8 & 14) == 4);
                        objO = composerD.O();
                        if (z13) {
                            objO = new Function0() { // from class: g1.n1
                                public final Object invoke() {
                                    return s1.g(function1, z6);
                                }
                            };
                            composerD.I(objO);
                        } else {
                            objO = new Function0() { // from class: g1.n1
                                public final Object invoke() {
                                    return s1.g(function1, z6);
                                }
                            };
                            composerD.I(objO);
                        }
                        composerD.t();
                        function0 = (Function0) objO;
                    } else {
                        composerD.v(2066218639);
                        composerD.t();
                        function0 = null;
                    }
                    composer2 = composerD;
                    l(aVarA6, function0, new Stroke(fFloor6, 0.0f, z1.INSTANCE.c(), 0, null, 26, null), new Stroke(fFloor6, 0.0f, 0, 0, null, 30, null), modifier9, z11, l1Var3, mVar4, composer2, (i8 << 6) & 33546240, 0);
                    if (d.P()) {
                        d.X();
                    }
                    modifier3 = modifier9;
                    z10 = z11;
                    l1Var2 = l1Var3;
                    mVar3 = mVar4;
                } else {
                    composer2 = composerD;
                    composer2.r();
                    modifier3 = modifier2;
                    z10 = z8;
                    l1Var2 = l1VarA;
                    mVar3 = mVar2;
                }
                d3VarF = composer2.F();
                if (d3VarF != null) {
                    d3VarF.a(new Function2() { // from class: g1.o1
                        public final Object invoke(Object obj, Object obj2) {
                            return s1.h(z6, function1, modifier3, z10, l1Var2, mVar3, i6, i7, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i8 |= 196608;
            mVar2 = mVar;
            if ((74899 & i8) != 74898) {
                z9 = true;
            } else {
                z9 = false;
            }
            if (composerD.g(z9, i8 & 1)) {
                composerD.S();
                if ((i6 & 1) != 0) {
                    if (i13 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    }
                    if (i9 != 0) {
                        z8 = true;
                    }
                    if ((i7 & 16) != 0) {
                        i8 &= -57345;
                        l1VarA = m1.f14012a.a(composerD, 6);
                    }
                    if (i11 != 0) {
                        z11 = z8;
                        l1Var3 = l1VarA;
                        mVar4 = null;
                    } else {
                        z11 = z8;
                        mVar4 = mVar2;
                        l1Var3 = l1VarA;
                    }
                } else {
                    if (i13 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    }
                    if (i9 != 0) {
                        z8 = true;
                    }
                    if ((i7 & 16) != 0) {
                        i8 &= -57345;
                        l1VarA = m1.f14012a.a(composerD, 6);
                    }
                    if (i11 != 0) {
                        z11 = z8;
                        l1Var3 = l1VarA;
                        mVar4 = null;
                    } else {
                        z11 = z8;
                        mVar4 = mVar2;
                        l1Var3 = l1VarA;
                    }
                }
                Modifier modifier10 = modifier2;
                composerD.J();
                if (d.P()) {
                    d.Y(-1406741137, i8, -1, "androidx.compose.material3.Checkbox (Checkbox.kt:97)");
                }
                float fFloor7 = (float) Math.floor(((u3.d) composerD.p(g1.f())).V1(m1.f14012a.d()));
                f3.a aVarA7 = f3.b.a(z6);
                if (function1 != null) {
                    composerD.v(2066152950);
                    if ((i8 & LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA) == 32) {
                        z12 = true;
                    } else {
                        z12 = false;
                    }
                    z13 = z12 | ((i8 & 14) == 4);
                    objO = composerD.O();
                    if (z13) {
                        objO = new Function0() { // from class: g1.n1
                            public final Object invoke() {
                                return s1.g(function1, z6);
                            }
                        };
                        composerD.I(objO);
                    } else {
                        objO = new Function0() { // from class: g1.n1
                            public final Object invoke() {
                                return s1.g(function1, z6);
                            }
                        };
                        composerD.I(objO);
                    }
                    composerD.t();
                    function0 = (Function0) objO;
                } else {
                    composerD.v(2066218639);
                    composerD.t();
                    function0 = null;
                }
                composer2 = composerD;
                l(aVarA7, function0, new Stroke(fFloor7, 0.0f, z1.INSTANCE.c(), 0, null, 26, null), new Stroke(fFloor7, 0.0f, 0, 0, null, 30, null), modifier10, z11, l1Var3, mVar4, composer2, (i8 << 6) & 33546240, 0);
                if (d.P()) {
                    d.X();
                }
                modifier3 = modifier10;
                z10 = z11;
                l1Var2 = l1Var3;
                mVar3 = mVar4;
            } else {
                composer2 = composerD;
                composer2.r();
                modifier3 = modifier2;
                z10 = z8;
                l1Var2 = l1VarA;
                mVar3 = mVar2;
            }
            d3VarF = composer2.F();
            if (d3VarF != null) {
                d3VarF.a(new Function2() { // from class: g1.o1
                    public final Object invoke(Object obj, Object obj2) {
                        return s1.h(z6, function1, modifier3, z10, l1Var2, mVar3, i6, i7, (Composer) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i8 |= 3072;
        z8 = z7;
        if ((i6 & 24576) == 0) {
            if ((i7 & 16) == 0) {
                l1VarA = l1Var;
                if (composerD.changed(l1VarA)) {
                }
                i8 |= i14;
            } else {
                l1VarA = l1Var;
            }
            i8 |= i14;
        } else {
            l1VarA = l1Var;
        }
        i11 = i7 & 32;
        if (i11 != 0) {
            if ((196608 & i6) == 0) {
                mVar2 = mVar;
                if (composerD.changed(mVar2)) {
                    i12 = 131072;
                } else {
                    i12 = 65536;
                }
                i8 |= i12;
            }
            if ((74899 & i8) != 74898) {
                z9 = true;
            } else {
                z9 = false;
            }
            if (composerD.g(z9, i8 & 1)) {
                composerD.S();
                if ((i6 & 1) != 0) {
                    if (i13 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    }
                    if (i9 != 0) {
                        z8 = true;
                    }
                    if ((i7 & 16) != 0) {
                        i8 &= -57345;
                        l1VarA = m1.f14012a.a(composerD, 6);
                    }
                    if (i11 != 0) {
                        z11 = z8;
                        l1Var3 = l1VarA;
                        mVar4 = null;
                    } else {
                        z11 = z8;
                        mVar4 = mVar2;
                        l1Var3 = l1VarA;
                    }
                } else {
                    if (i13 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    }
                    if (i9 != 0) {
                        z8 = true;
                    }
                    if ((i7 & 16) != 0) {
                        i8 &= -57345;
                        l1VarA = m1.f14012a.a(composerD, 6);
                    }
                    if (i11 != 0) {
                        z11 = z8;
                        l1Var3 = l1VarA;
                        mVar4 = null;
                    } else {
                        z11 = z8;
                        mVar4 = mVar2;
                        l1Var3 = l1VarA;
                    }
                }
                Modifier modifier11 = modifier2;
                composerD.J();
                if (d.P()) {
                    d.Y(-1406741137, i8, -1, "androidx.compose.material3.Checkbox (Checkbox.kt:97)");
                }
                float fFloor8 = (float) Math.floor(((u3.d) composerD.p(g1.f())).V1(m1.f14012a.d()));
                f3.a aVarA8 = f3.b.a(z6);
                if (function1 != null) {
                    composerD.v(2066152950);
                    if ((i8 & LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA) == 32) {
                        z12 = true;
                    } else {
                        z12 = false;
                    }
                    z13 = z12 | ((i8 & 14) == 4);
                    objO = composerD.O();
                    if (z13) {
                        objO = new Function0() { // from class: g1.n1
                            public final Object invoke() {
                                return s1.g(function1, z6);
                            }
                        };
                        composerD.I(objO);
                    } else {
                        objO = new Function0() { // from class: g1.n1
                            public final Object invoke() {
                                return s1.g(function1, z6);
                            }
                        };
                        composerD.I(objO);
                    }
                    composerD.t();
                    function0 = (Function0) objO;
                } else {
                    composerD.v(2066218639);
                    composerD.t();
                    function0 = null;
                }
                composer2 = composerD;
                l(aVarA8, function0, new Stroke(fFloor8, 0.0f, z1.INSTANCE.c(), 0, null, 26, null), new Stroke(fFloor8, 0.0f, 0, 0, null, 30, null), modifier11, z11, l1Var3, mVar4, composer2, (i8 << 6) & 33546240, 0);
                if (d.P()) {
                    d.X();
                }
                modifier3 = modifier11;
                z10 = z11;
                l1Var2 = l1Var3;
                mVar3 = mVar4;
            } else {
                composer2 = composerD;
                composer2.r();
                modifier3 = modifier2;
                z10 = z8;
                l1Var2 = l1VarA;
                mVar3 = mVar2;
            }
            d3VarF = composer2.F();
            if (d3VarF != null) {
                d3VarF.a(new Function2() { // from class: g1.o1
                    public final Object invoke(Object obj, Object obj2) {
                        return s1.h(z6, function1, modifier3, z10, l1Var2, mVar3, i6, i7, (Composer) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i8 |= 196608;
        mVar2 = mVar;
        if ((74899 & i8) != 74898) {
            z9 = true;
        } else {
            z9 = false;
        }
        if (composerD.g(z9, i8 & 1)) {
            composerD.S();
            if ((i6 & 1) != 0) {
                if (i13 != 0) {
                    modifier2 = Modifier.INSTANCE;
                }
                if (i9 != 0) {
                    z8 = true;
                }
                if ((i7 & 16) != 0) {
                    i8 &= -57345;
                    l1VarA = m1.f14012a.a(composerD, 6);
                }
                if (i11 != 0) {
                    z11 = z8;
                    l1Var3 = l1VarA;
                    mVar4 = null;
                } else {
                    z11 = z8;
                    mVar4 = mVar2;
                    l1Var3 = l1VarA;
                }
            } else {
                if (i13 != 0) {
                    modifier2 = Modifier.INSTANCE;
                }
                if (i9 != 0) {
                    z8 = true;
                }
                if ((i7 & 16) != 0) {
                    i8 &= -57345;
                    l1VarA = m1.f14012a.a(composerD, 6);
                }
                if (i11 != 0) {
                    z11 = z8;
                    l1Var3 = l1VarA;
                    mVar4 = null;
                } else {
                    z11 = z8;
                    mVar4 = mVar2;
                    l1Var3 = l1VarA;
                }
            }
            Modifier modifier12 = modifier2;
            composerD.J();
            if (d.P()) {
                d.Y(-1406741137, i8, -1, "androidx.compose.material3.Checkbox (Checkbox.kt:97)");
            }
            float fFloor9 = (float) Math.floor(((u3.d) composerD.p(g1.f())).V1(m1.f14012a.d()));
            f3.a aVarA9 = f3.b.a(z6);
            if (function1 != null) {
                composerD.v(2066152950);
                if ((i8 & LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA) == 32) {
                    z12 = true;
                } else {
                    z12 = false;
                }
                z13 = z12 | ((i8 & 14) == 4);
                objO = composerD.O();
                if (z13) {
                    objO = new Function0() { // from class: g1.n1
                        public final Object invoke() {
                            return s1.g(function1, z6);
                        }
                    };
                    composerD.I(objO);
                } else {
                    objO = new Function0() { // from class: g1.n1
                        public final Object invoke() {
                            return s1.g(function1, z6);
                        }
                    };
                    composerD.I(objO);
                }
                composerD.t();
                function0 = (Function0) objO;
            } else {
                composerD.v(2066218639);
                composerD.t();
                function0 = null;
            }
            composer2 = composerD;
            l(aVarA9, function0, new Stroke(fFloor9, 0.0f, z1.INSTANCE.c(), 0, null, 26, null), new Stroke(fFloor9, 0.0f, 0, 0, null, 30, null), modifier12, z11, l1Var3, mVar4, composer2, (i8 << 6) & 33546240, 0);
            if (d.P()) {
                d.X();
            }
            modifier3 = modifier12;
            z10 = z11;
            l1Var2 = l1Var3;
            mVar3 = mVar4;
        } else {
            composer2 = composerD;
            composer2.r();
            modifier3 = modifier2;
            z10 = z8;
            l1Var2 = l1VarA;
            mVar3 = mVar2;
        }
        d3VarF = composer2.F();
        if (d3VarF != null) {
            d3VarF.a(new Function2() { // from class: g1.o1
                public final Object invoke(Object obj, Object obj2) {
                    return s1.h(z6, function1, modifier3, z10, l1Var2, mVar3, i6, i7, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit g(Function1 function1, boolean z6) {
        function1.invoke(Boolean.valueOf(!z6));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final Unit h(boolean z6, Function1 function1, Modifier modifier, boolean z7, l1 l1Var, m mVar, int i6, int i7, Composer composer, int i8) throws NoWhenBranchMatchedException {
        f(z6, function1, modifier, z7, l1Var, mVar, composer, k2.a(i6 | 1), i7);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    private static final void i(final boolean z6, final f3.a aVar, final Modifier modifier, final l1 l1Var, final Stroke stroke, final Stroke stroke2, Composer composer, final int i6) throws NoWhenBranchMatchedException {
        int i7;
        Composer composer2;
        float f6;
        float f7;
        float f8;
        Composer composerD = composer.D(-891330208);
        if ((i6 & 6) == 0) {
            i7 = (composerD.w(z6) ? 4 : 2) | i6;
        } else {
            i7 = i6;
        }
        if ((i6 & 48) == 0) {
            i7 |= composerD.z(aVar.ordinal()) ? 32 : 16;
        }
        if ((i6 & 384) == 0) {
            i7 |= composerD.changed(modifier) ? 256 : 128;
        }
        if ((i6 & 3072) == 0) {
            i7 |= composerD.changed(l1Var) ? 2048 : 1024;
        }
        if ((i6 & 24576) == 0) {
            i7 |= composerD.R(stroke) ? 16384 : 8192;
        }
        if ((196608 & i6) == 0) {
            i7 |= composerD.R(stroke2) ? 131072 : 65536;
        }
        if (composerD.g((74899 & i7) != 74898, i7 & 1)) {
            if (d.P()) {
                d.Y(-891330208, i7, -1, "androidx.compose.material3.CheckboxImpl (Checkbox.kt:401)");
            }
            int i8 = i7 >> 3;
            int i9 = i8 & 14;
            h2 h2VarY = s2.y(aVar, null, composerD, i9, 2);
            h0 h0VarB = n9.b(a0.DefaultSpatial, composerD, 6);
            b bVar = new b(h0VarB);
            FloatCompanionObject floatCompanionObject = FloatCompanionObject.INSTANCE;
            v2<Float, o> v2VarO = p3.O(floatCompanionObject);
            f3.a aVar2 = (f3.a) h2VarY.p();
            composerD.v(-768316570);
            int i10 = i7;
            if (d.P()) {
                d.Y(-768316570, 0, -1, "androidx.compose.material3.CheckboxImpl.<anonymous> (Checkbox.kt:415)");
            }
            int[] iArr = c.f14762a;
            int i11 = iArr[aVar2.ordinal()];
            float f9 = 0.0f;
            if (i11 == 1) {
                f6 = 1.0f;
            } else if (i11 != 2) {
                if (i11 != 3) {
                    throw new NoWhenBranchMatchedException();
                }
                f6 = 1.0f;
            } else {
                f6 = 0.0f;
            }
            if (d.P()) {
                d.X();
            }
            composerD.t();
            Float fValueOf = Float.valueOf(f6);
            f3.a aVar3 = (f3.a) h2VarY.w();
            composerD.v(-768316570);
            if (d.P()) {
                d.Y(-768316570, 0, -1, "androidx.compose.material3.CheckboxImpl.<anonymous> (Checkbox.kt:415)");
            }
            int i12 = iArr[aVar3.ordinal()];
            if (i12 == 1) {
                f7 = 1.0f;
            } else if (i12 != 2) {
                if (i12 != 3) {
                    throw new NoWhenBranchMatchedException();
                }
                f7 = 1.0f;
            } else {
                f7 = 0.0f;
            }
            if (d.P()) {
                d.X();
            }
            composerD.t();
            final n3 n3VarT = s2.t(h2VarY, fValueOf, Float.valueOf(f7), (h0) bVar.invoke(h2VarY.u(), composerD, 0), v2VarO, "FloatAnimation", composerD, 0);
            a aVar4 = new a(h0VarB);
            v2<Float, o> v2VarO2 = p3.O(floatCompanionObject);
            f3.a aVar5 = (f3.a) h2VarY.p();
            composerD.v(1840054703);
            if (d.P()) {
                d.Y(1840054703, 0, -1, "androidx.compose.material3.CheckboxImpl.<anonymous> (Checkbox.kt:433)");
            }
            int i13 = iArr[aVar5.ordinal()];
            if (i13 == 1 || i13 == 2) {
                f8 = 0.0f;
            } else {
                if (i13 != 3) {
                    throw new NoWhenBranchMatchedException();
                }
                f8 = 1.0f;
            }
            if (d.P()) {
                d.X();
            }
            composerD.t();
            Float fValueOf2 = Float.valueOf(f8);
            f3.a aVar6 = (f3.a) h2VarY.w();
            composerD.v(1840054703);
            if (d.P()) {
                d.Y(1840054703, 0, -1, "androidx.compose.material3.CheckboxImpl.<anonymous> (Checkbox.kt:433)");
            }
            int i14 = iArr[aVar6.ordinal()];
            if (i14 != 1 && i14 != 2) {
                if (i14 != 3) {
                    throw new NoWhenBranchMatchedException();
                }
                f9 = 1.0f;
            }
            if (d.P()) {
                d.X();
            }
            composerD.t();
            final n3 n3VarT2 = s2.t(h2VarY, fValueOf2, Float.valueOf(f9), (h0) aVar4.invoke(h2VarY.u(), composerD, 0), v2VarO2, "FloatAnimation", composerD, 0);
            composer2 = composerD;
            Object objO = composer2.O();
            Composer.Companion companion = Composer.INSTANCE;
            if (objO == companion.a()) {
                Object k1Var = new k1(null, null, null, 7, null);
                composer2.I(k1Var);
                objO = k1Var;
            }
            final k1 k1Var2 = (k1) objO;
            final n3<i0> n3VarC = l1Var.c(aVar, composer2, i9 | ((i10 >> 6) & LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA));
            int i15 = (i10 & 126) | (i8 & 896);
            final n3<i0> n3VarB = l1Var.b(z6, aVar, composer2, i15);
            final n3<i0> n3VarA = l1Var.a(z6, aVar, composer2, i15);
            Modifier modifierM = g3.m(g3.C(modifier, e.INSTANCE.e(), false, 2, null), f14758b);
            boolean zChanged = composer2.changed(n3VarB) | composer2.changed(n3VarA) | composer2.R(stroke2) | composer2.changed(n3VarC) | composer2.changed(n3VarT) | composer2.changed(n3VarT2) | composer2.R(stroke);
            Object objO2 = composer2.O();
            if (zChanged || objO2 == companion.a()) {
                Object obj = new Function1() { // from class: g1.q1
                    public final Object invoke(Object obj2) {
                        return s1.j(n3VarB, n3VarA, stroke2, n3VarC, n3VarT, n3VarT2, stroke, k1Var2, (f) obj2);
                    }
                };
                composer2.I(obj);
                objO2 = obj;
            }
            w.b(modifierM, (Function1) objO2, composer2, 0);
            if (d.P()) {
                d.X();
            }
        } else {
            composer2 = composerD;
            composer2.r();
        }
        d3 d3VarF = composer2.F();
        if (d3VarF != null) {
            d3VarF.a(new Function2() { // from class: g1.r1
                public final Object invoke(Object obj2, Object obj3) {
                    return s1.k(z6, aVar, modifier, l1Var, stroke, stroke2, i6, (Composer) obj2, ((Integer) obj3).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit j(n3 n3Var, n3 n3Var2, Stroke stroke, n3 n3Var3, n3 n3Var4, n3 n3Var5, Stroke stroke2, k1 k1Var, f fVar) {
        n(fVar, ((i0) n3Var.getValue()).getValue(), ((i0) n3Var2.getValue()).getValue(), fVar.V1(f14759c), stroke);
        o(fVar, ((i0) n3Var3.getValue()).getValue(), ((Number) n3Var4.getValue()).floatValue(), ((Number) n3Var5.getValue()).floatValue(), stroke2, k1Var);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final Unit k(boolean z6, f3.a aVar, Modifier modifier, l1 l1Var, Stroke stroke, Stroke stroke2, int i6, Composer composer, int i7) throws NoWhenBranchMatchedException {
        i(z6, aVar, modifier, l1Var, stroke, stroke2, composer, k2.a(i6 | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    /* JADX WARN: Code duplicated, block: B:102:0x011c A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:103:0x011e  */
    /* JADX WARN: Code duplicated, block: B:104:0x0121  */
    /* JADX WARN: Code duplicated, block: B:106:0x0124  */
    /* JADX WARN: Code duplicated, block: B:109:0x012a  */
    /* JADX WARN: Code duplicated, block: B:111:0x0134  */
    /* JADX WARN: Code duplicated, block: B:113:0x0139  */
    /* JADX WARN: Code duplicated, block: B:116:0x0146  */
    /* JADX WARN: Code duplicated, block: B:118:0x0151  */
    /* JADX WARN: Code duplicated, block: B:119:0x0180  */
    /* JADX WARN: Code duplicated, block: B:121:0x0185  */
    /* JADX WARN: Code duplicated, block: B:122:0x018c  */
    /* JADX WARN: Code duplicated, block: B:125:0x01c5  */
    /* JADX WARN: Code duplicated, block: B:128:0x01ce  */
    /* JADX WARN: Code duplicated, block: B:131:0x01dc  */
    /* JADX WARN: Code duplicated, block: B:133:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:56:0x0098  */
    /* JADX WARN: Code duplicated, block: B:58:0x009c  */
    /* JADX WARN: Code duplicated, block: B:60:0x009f  */
    /* JADX WARN: Code duplicated, block: B:62:0x00a7  */
    /* JADX WARN: Code duplicated, block: B:63:0x00aa  */
    /* JADX WARN: Code duplicated, block: B:67:0x00b2  */
    /* JADX WARN: Code duplicated, block: B:69:0x00b6  */
    /* JADX WARN: Code duplicated, block: B:71:0x00be  */
    /* JADX WARN: Code duplicated, block: B:72:0x00c1  */
    /* JADX WARN: Code duplicated, block: B:75:0x00c7  */
    /* JADX WARN: Code duplicated, block: B:78:0x00cf  */
    /* JADX WARN: Code duplicated, block: B:80:0x00d3  */
    /* JADX WARN: Code duplicated, block: B:82:0x00d6  */
    /* JADX WARN: Code duplicated, block: B:84:0x00de  */
    /* JADX WARN: Code duplicated, block: B:85:0x00e1  */
    /* JADX WARN: Code duplicated, block: B:89:0x00f1  */
    /* JADX WARN: Code duplicated, block: B:90:0x00f4  */
    /* JADX WARN: Code duplicated, block: B:93:0x00fd  */
    /* JADX WARN: Code duplicated, block: B:95:0x0108  */
    public static final void l(final f3.a aVar, final Function0<Unit> function0, final Stroke stroke, final Stroke stroke2, Modifier modifier, boolean z6, l1 l1Var, m mVar, Composer composer, final int i6, final int i7) throws NoWhenBranchMatchedException {
        int i8;
        Stroke stroke3;
        Modifier modifier2;
        int i9;
        boolean z7;
        int i10;
        l1 l1VarA;
        int i11;
        m mVar2;
        int i12;
        boolean z8;
        final Modifier modifier3;
        final boolean z9;
        final l1 l1Var2;
        final m mVar3;
        d3 d3VarF;
        Modifier modifier4;
        Modifier modifier5;
        Modifier modifierB;
        Modifier modifierH;
        Composer composerD = composer.D(-406243761);
        if ((i7 & 1) != 0) {
            i8 = i6 | 6;
        } else if ((i6 & 6) == 0) {
            i8 = (composerD.z(aVar.ordinal()) ? 4 : 2) | i6;
        } else {
            i8 = i6;
        }
        if ((i7 & 2) != 0) {
            i8 |= 48;
        } else if ((i6 & 48) == 0) {
            i8 |= composerD.R(function0) ? 32 : 16;
        }
        if ((i7 & 4) != 0) {
            i8 |= 384;
        } else if ((i6 & 384) == 0) {
            i8 |= composerD.R(stroke) ? 256 : 128;
        }
        if ((i7 & 8) != 0) {
            i8 |= 3072;
            stroke3 = stroke2;
        } else {
            stroke3 = stroke2;
            if ((i6 & 3072) == 0) {
                i8 |= composerD.R(stroke3) ? 2048 : 1024;
            }
        }
        int i13 = i7 & 16;
        if (i13 == 0) {
            if ((i6 & 24576) == 0) {
                modifier2 = modifier;
                i8 |= composerD.changed(modifier2) ? 16384 : 8192;
            }
            i9 = i7 & 32;
            if (i9 != 0) {
                if ((196608 & i6) == 0) {
                    z7 = z6;
                    if (composerD.w(z7)) {
                        i10 = 131072;
                    } else {
                        i10 = 65536;
                    }
                    i8 |= i10;
                }
                if ((1572864 & i6) == 0) {
                    if ((i7 & 64) == 0) {
                        l1VarA = l1Var;
                        int i14 = composerD.changed(l1VarA) ? 1048576 : 524288;
                        i8 |= i14;
                    } else {
                        l1VarA = l1Var;
                    }
                    i8 |= i14;
                } else {
                    l1VarA = l1Var;
                }
                i11 = i7 & 128;
                if (i11 != 0) {
                    if ((12582912 & i6) == 0) {
                        mVar2 = mVar;
                        if (composerD.changed(mVar2)) {
                            i12 = 8388608;
                        } else {
                            i12 = 4194304;
                        }
                        i8 |= i12;
                    }
                    if ((i8 & 4793491) != 4793490) {
                        z8 = true;
                    } else {
                        z8 = false;
                    }
                    if (composerD.g(z8, i8 & 1)) {
                        composerD.S();
                        if ((i6 & 1) != 0 || composerD.s()) {
                            if (i13 != 0) {
                                modifier4 = Modifier.INSTANCE;
                            } else {
                                modifier4 = modifier2;
                            }
                            if (i9 != 0) {
                                z7 = true;
                            }
                            if ((i7 & 64) != 0) {
                                i8 &= -3670017;
                                l1VarA = m1.f14012a.a(composerD, 6);
                            }
                            if (i11 != 0) {
                                mVar2 = null;
                            } else {
                                mVar2 = mVar2;
                            }
                            modifier5 = modifier4;
                        } else {
                            composerD.r();
                            if ((i7 & 64) != 0) {
                                i8 &= -3670017;
                            }
                            i8 = i8;
                            z7 = z7;
                            mVar2 = mVar2;
                            modifier5 = modifier2;
                        }
                        composerD.J();
                        if (d.P()) {
                            d.Y(-406243761, i8, -1, "androidx.compose.material3.TriStateCheckbox (Checkbox.kt:275)");
                        }
                        if (function0 != null) {
                            boolean z10 = z7;
                            modifierB = androidx.compose.foundation.selection.c.b(Modifier.INSTANCE, aVar, mVar2, wa.e(false, h.h(j.f17833a.d() / 2), 0L, 4, null), z10, p004d3.j.j(p004d3.j.INSTANCE.c()), function0);
                            z7 = z10;
                        } else {
                            modifierB = Modifier.INSTANCE;
                        }
                        if (function0 != null) {
                            modifierH = r7.h(Modifier.INSTANCE);
                        } else {
                            modifierH = Modifier.INSTANCE;
                        }
                        Modifier modifierN = o2.n(modifier5.then(modifierH).then(modifierB), f14757a);
                        int i15 = i8 << 6;
                        l1 l1Var3 = l1VarA;
                        i(z7, aVar, modifierN, l1Var3, stroke, stroke3, composerD, ((i8 >> 15) & 14) | ((i8 << 3) & LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA) | ((i8 >> 9) & 7168) | (57344 & i15) | (i15 & 458752));
                        if (d.P()) {
                            d.X();
                        }
                        z9 = z7;
                        modifier3 = modifier5;
                        l1Var2 = l1Var3;
                    } else {
                        composerD.r();
                        modifier3 = modifier2;
                        z9 = z7;
                        l1Var2 = l1VarA;
                    }
                    mVar3 = mVar2;
                    d3VarF = composerD.F();
                    if (d3VarF != null) {
                        d3VarF.a(new Function2() { // from class: g1.p1
                            public final Object invoke(Object obj, Object obj2) {
                                return s1.m(aVar, function0, stroke, stroke2, modifier3, z9, l1Var2, mVar3, i6, i7, (Composer) obj, ((Integer) obj2).intValue());
                            }
                        });
                    }
                }
                i8 |= 12582912;
                mVar2 = mVar;
                if ((i8 & 4793491) != 4793490) {
                    z8 = true;
                } else {
                    z8 = false;
                }
                if (composerD.g(z8, i8 & 1)) {
                    composerD.S();
                    if ((i6 & 1) != 0) {
                        if (i13 != 0) {
                            modifier4 = Modifier.INSTANCE;
                        } else {
                            modifier4 = modifier2;
                        }
                        if (i9 != 0) {
                            z7 = true;
                        }
                        if ((i7 & 64) != 0) {
                            i8 &= -3670017;
                            l1VarA = m1.f14012a.a(composerD, 6);
                        }
                        if (i11 != 0) {
                            mVar2 = null;
                        } else {
                            mVar2 = mVar2;
                        }
                        modifier5 = modifier4;
                    } else {
                        if (i13 != 0) {
                            modifier4 = Modifier.INSTANCE;
                        } else {
                            modifier4 = modifier2;
                        }
                        if (i9 != 0) {
                            z7 = true;
                        }
                        if ((i7 & 64) != 0) {
                            i8 &= -3670017;
                            l1VarA = m1.f14012a.a(composerD, 6);
                        }
                        if (i11 != 0) {
                            mVar2 = null;
                        } else {
                            mVar2 = mVar2;
                        }
                        modifier5 = modifier4;
                    }
                    composerD.J();
                    if (d.P()) {
                        d.Y(-406243761, i8, -1, "androidx.compose.material3.TriStateCheckbox (Checkbox.kt:275)");
                    }
                    if (function0 != null) {
                        boolean z11 = z7;
                        modifierB = androidx.compose.foundation.selection.c.b(Modifier.INSTANCE, aVar, mVar2, wa.e(false, h.h(j.f17833a.d() / 2), 0L, 4, null), z11, p004d3.j.j(p004d3.j.INSTANCE.c()), function0);
                        z7 = z11;
                    } else {
                        modifierB = Modifier.INSTANCE;
                    }
                    if (function0 != null) {
                        modifierH = r7.h(Modifier.INSTANCE);
                    } else {
                        modifierH = Modifier.INSTANCE;
                    }
                    Modifier modifierN2 = o2.n(modifier5.then(modifierH).then(modifierB), f14757a);
                    int i16 = i8 << 6;
                    l1 l1Var4 = l1VarA;
                    i(z7, aVar, modifierN2, l1Var4, stroke, stroke3, composerD, ((i8 >> 15) & 14) | ((i8 << 3) & LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA) | ((i8 >> 9) & 7168) | (57344 & i16) | (i16 & 458752));
                    if (d.P()) {
                        d.X();
                    }
                    z9 = z7;
                    modifier3 = modifier5;
                    l1Var2 = l1Var4;
                } else {
                    composerD.r();
                    modifier3 = modifier2;
                    z9 = z7;
                    l1Var2 = l1VarA;
                }
                mVar3 = mVar2;
                d3VarF = composerD.F();
                if (d3VarF != null) {
                    d3VarF.a(new Function2() { // from class: g1.p1
                        public final Object invoke(Object obj, Object obj2) {
                            return s1.m(aVar, function0, stroke, stroke2, modifier3, z9, l1Var2, mVar3, i6, i7, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i8 |= 196608;
            z7 = z6;
            if ((1572864 & i6) == 0) {
                if ((i7 & 64) == 0) {
                    l1VarA = l1Var;
                    if (composerD.changed(l1VarA)) {
                    }
                    i8 |= i14;
                } else {
                    l1VarA = l1Var;
                }
                i8 |= i14;
            } else {
                l1VarA = l1Var;
            }
            i11 = i7 & 128;
            if (i11 != 0) {
                if ((12582912 & i6) == 0) {
                    mVar2 = mVar;
                    if (composerD.changed(mVar2)) {
                        i12 = 8388608;
                    } else {
                        i12 = 4194304;
                    }
                    i8 |= i12;
                }
                if ((i8 & 4793491) != 4793490) {
                    z8 = true;
                } else {
                    z8 = false;
                }
                if (composerD.g(z8, i8 & 1)) {
                    composerD.S();
                    if ((i6 & 1) != 0) {
                        if (i13 != 0) {
                            modifier4 = Modifier.INSTANCE;
                        } else {
                            modifier4 = modifier2;
                        }
                        if (i9 != 0) {
                            z7 = true;
                        }
                        if ((i7 & 64) != 0) {
                            i8 &= -3670017;
                            l1VarA = m1.f14012a.a(composerD, 6);
                        }
                        if (i11 != 0) {
                            mVar2 = null;
                        } else {
                            mVar2 = mVar2;
                        }
                        modifier5 = modifier4;
                    } else {
                        if (i13 != 0) {
                            modifier4 = Modifier.INSTANCE;
                        } else {
                            modifier4 = modifier2;
                        }
                        if (i9 != 0) {
                            z7 = true;
                        }
                        if ((i7 & 64) != 0) {
                            i8 &= -3670017;
                            l1VarA = m1.f14012a.a(composerD, 6);
                        }
                        if (i11 != 0) {
                            mVar2 = null;
                        } else {
                            mVar2 = mVar2;
                        }
                        modifier5 = modifier4;
                    }
                    composerD.J();
                    if (d.P()) {
                        d.Y(-406243761, i8, -1, "androidx.compose.material3.TriStateCheckbox (Checkbox.kt:275)");
                    }
                    if (function0 != null) {
                        boolean z12 = z7;
                        modifierB = androidx.compose.foundation.selection.c.b(Modifier.INSTANCE, aVar, mVar2, wa.e(false, h.h(j.f17833a.d() / 2), 0L, 4, null), z12, p004d3.j.j(p004d3.j.INSTANCE.c()), function0);
                        z7 = z12;
                    } else {
                        modifierB = Modifier.INSTANCE;
                    }
                    if (function0 != null) {
                        modifierH = r7.h(Modifier.INSTANCE);
                    } else {
                        modifierH = Modifier.INSTANCE;
                    }
                    Modifier modifierN3 = o2.n(modifier5.then(modifierH).then(modifierB), f14757a);
                    int i17 = i8 << 6;
                    l1 l1Var5 = l1VarA;
                    i(z7, aVar, modifierN3, l1Var5, stroke, stroke3, composerD, ((i8 >> 15) & 14) | ((i8 << 3) & LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA) | ((i8 >> 9) & 7168) | (57344 & i17) | (i17 & 458752));
                    if (d.P()) {
                        d.X();
                    }
                    z9 = z7;
                    modifier3 = modifier5;
                    l1Var2 = l1Var5;
                } else {
                    composerD.r();
                    modifier3 = modifier2;
                    z9 = z7;
                    l1Var2 = l1VarA;
                }
                mVar3 = mVar2;
                d3VarF = composerD.F();
                if (d3VarF != null) {
                    d3VarF.a(new Function2() { // from class: g1.p1
                        public final Object invoke(Object obj, Object obj2) {
                            return s1.m(aVar, function0, stroke, stroke2, modifier3, z9, l1Var2, mVar3, i6, i7, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i8 |= 12582912;
            mVar2 = mVar;
            if ((i8 & 4793491) != 4793490) {
                z8 = true;
            } else {
                z8 = false;
            }
            if (composerD.g(z8, i8 & 1)) {
                composerD.S();
                if ((i6 & 1) != 0) {
                    if (i13 != 0) {
                        modifier4 = Modifier.INSTANCE;
                    } else {
                        modifier4 = modifier2;
                    }
                    if (i9 != 0) {
                        z7 = true;
                    }
                    if ((i7 & 64) != 0) {
                        i8 &= -3670017;
                        l1VarA = m1.f14012a.a(composerD, 6);
                    }
                    if (i11 != 0) {
                        mVar2 = null;
                    } else {
                        mVar2 = mVar2;
                    }
                    modifier5 = modifier4;
                } else {
                    if (i13 != 0) {
                        modifier4 = Modifier.INSTANCE;
                    } else {
                        modifier4 = modifier2;
                    }
                    if (i9 != 0) {
                        z7 = true;
                    }
                    if ((i7 & 64) != 0) {
                        i8 &= -3670017;
                        l1VarA = m1.f14012a.a(composerD, 6);
                    }
                    if (i11 != 0) {
                        mVar2 = null;
                    } else {
                        mVar2 = mVar2;
                    }
                    modifier5 = modifier4;
                }
                composerD.J();
                if (d.P()) {
                    d.Y(-406243761, i8, -1, "androidx.compose.material3.TriStateCheckbox (Checkbox.kt:275)");
                }
                if (function0 != null) {
                    boolean z13 = z7;
                    modifierB = androidx.compose.foundation.selection.c.b(Modifier.INSTANCE, aVar, mVar2, wa.e(false, h.h(j.f17833a.d() / 2), 0L, 4, null), z13, p004d3.j.j(p004d3.j.INSTANCE.c()), function0);
                    z7 = z13;
                } else {
                    modifierB = Modifier.INSTANCE;
                }
                if (function0 != null) {
                    modifierH = r7.h(Modifier.INSTANCE);
                } else {
                    modifierH = Modifier.INSTANCE;
                }
                Modifier modifierN4 = o2.n(modifier5.then(modifierH).then(modifierB), f14757a);
                int i18 = i8 << 6;
                l1 l1Var6 = l1VarA;
                i(z7, aVar, modifierN4, l1Var6, stroke, stroke3, composerD, ((i8 >> 15) & 14) | ((i8 << 3) & LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA) | ((i8 >> 9) & 7168) | (57344 & i18) | (i18 & 458752));
                if (d.P()) {
                    d.X();
                }
                z9 = z7;
                modifier3 = modifier5;
                l1Var2 = l1Var6;
            } else {
                composerD.r();
                modifier3 = modifier2;
                z9 = z7;
                l1Var2 = l1VarA;
            }
            mVar3 = mVar2;
            d3VarF = composerD.F();
            if (d3VarF != null) {
                d3VarF.a(new Function2() { // from class: g1.p1
                    public final Object invoke(Object obj, Object obj2) {
                        return s1.m(aVar, function0, stroke, stroke2, modifier3, z9, l1Var2, mVar3, i6, i7, (Composer) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i8 |= 24576;
        modifier2 = modifier;
        i9 = i7 & 32;
        if (i9 != 0) {
            if ((196608 & i6) == 0) {
                z7 = z6;
                if (composerD.w(z7)) {
                    i10 = 131072;
                } else {
                    i10 = 65536;
                }
                i8 |= i10;
            }
            if ((1572864 & i6) == 0) {
                if ((i7 & 64) == 0) {
                    l1VarA = l1Var;
                    if (composerD.changed(l1VarA)) {
                    }
                    i8 |= i14;
                } else {
                    l1VarA = l1Var;
                }
                i8 |= i14;
            } else {
                l1VarA = l1Var;
            }
            i11 = i7 & 128;
            if (i11 != 0) {
                if ((12582912 & i6) == 0) {
                    mVar2 = mVar;
                    if (composerD.changed(mVar2)) {
                        i12 = 8388608;
                    } else {
                        i12 = 4194304;
                    }
                    i8 |= i12;
                }
                if ((i8 & 4793491) != 4793490) {
                    z8 = true;
                } else {
                    z8 = false;
                }
                if (composerD.g(z8, i8 & 1)) {
                    composerD.S();
                    if ((i6 & 1) != 0) {
                        if (i13 != 0) {
                            modifier4 = Modifier.INSTANCE;
                        } else {
                            modifier4 = modifier2;
                        }
                        if (i9 != 0) {
                            z7 = true;
                        }
                        if ((i7 & 64) != 0) {
                            i8 &= -3670017;
                            l1VarA = m1.f14012a.a(composerD, 6);
                        }
                        if (i11 != 0) {
                            mVar2 = null;
                        } else {
                            mVar2 = mVar2;
                        }
                        modifier5 = modifier4;
                    } else {
                        if (i13 != 0) {
                            modifier4 = Modifier.INSTANCE;
                        } else {
                            modifier4 = modifier2;
                        }
                        if (i9 != 0) {
                            z7 = true;
                        }
                        if ((i7 & 64) != 0) {
                            i8 &= -3670017;
                            l1VarA = m1.f14012a.a(composerD, 6);
                        }
                        if (i11 != 0) {
                            mVar2 = null;
                        } else {
                            mVar2 = mVar2;
                        }
                        modifier5 = modifier4;
                    }
                    composerD.J();
                    if (d.P()) {
                        d.Y(-406243761, i8, -1, "androidx.compose.material3.TriStateCheckbox (Checkbox.kt:275)");
                    }
                    if (function0 != null) {
                        boolean z14 = z7;
                        modifierB = androidx.compose.foundation.selection.c.b(Modifier.INSTANCE, aVar, mVar2, wa.e(false, h.h(j.f17833a.d() / 2), 0L, 4, null), z14, p004d3.j.j(p004d3.j.INSTANCE.c()), function0);
                        z7 = z14;
                    } else {
                        modifierB = Modifier.INSTANCE;
                    }
                    if (function0 != null) {
                        modifierH = r7.h(Modifier.INSTANCE);
                    } else {
                        modifierH = Modifier.INSTANCE;
                    }
                    Modifier modifierN5 = o2.n(modifier5.then(modifierH).then(modifierB), f14757a);
                    int i19 = i8 << 6;
                    l1 l1Var7 = l1VarA;
                    i(z7, aVar, modifierN5, l1Var7, stroke, stroke3, composerD, ((i8 >> 15) & 14) | ((i8 << 3) & LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA) | ((i8 >> 9) & 7168) | (57344 & i19) | (i19 & 458752));
                    if (d.P()) {
                        d.X();
                    }
                    z9 = z7;
                    modifier3 = modifier5;
                    l1Var2 = l1Var7;
                } else {
                    composerD.r();
                    modifier3 = modifier2;
                    z9 = z7;
                    l1Var2 = l1VarA;
                }
                mVar3 = mVar2;
                d3VarF = composerD.F();
                if (d3VarF != null) {
                    d3VarF.a(new Function2() { // from class: g1.p1
                        public final Object invoke(Object obj, Object obj2) {
                            return s1.m(aVar, function0, stroke, stroke2, modifier3, z9, l1Var2, mVar3, i6, i7, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i8 |= 12582912;
            mVar2 = mVar;
            if ((i8 & 4793491) != 4793490) {
                z8 = true;
            } else {
                z8 = false;
            }
            if (composerD.g(z8, i8 & 1)) {
                composerD.S();
                if ((i6 & 1) != 0) {
                    if (i13 != 0) {
                        modifier4 = Modifier.INSTANCE;
                    } else {
                        modifier4 = modifier2;
                    }
                    if (i9 != 0) {
                        z7 = true;
                    }
                    if ((i7 & 64) != 0) {
                        i8 &= -3670017;
                        l1VarA = m1.f14012a.a(composerD, 6);
                    }
                    if (i11 != 0) {
                        mVar2 = null;
                    } else {
                        mVar2 = mVar2;
                    }
                    modifier5 = modifier4;
                } else {
                    if (i13 != 0) {
                        modifier4 = Modifier.INSTANCE;
                    } else {
                        modifier4 = modifier2;
                    }
                    if (i9 != 0) {
                        z7 = true;
                    }
                    if ((i7 & 64) != 0) {
                        i8 &= -3670017;
                        l1VarA = m1.f14012a.a(composerD, 6);
                    }
                    if (i11 != 0) {
                        mVar2 = null;
                    } else {
                        mVar2 = mVar2;
                    }
                    modifier5 = modifier4;
                }
                composerD.J();
                if (d.P()) {
                    d.Y(-406243761, i8, -1, "androidx.compose.material3.TriStateCheckbox (Checkbox.kt:275)");
                }
                if (function0 != null) {
                    boolean z15 = z7;
                    modifierB = androidx.compose.foundation.selection.c.b(Modifier.INSTANCE, aVar, mVar2, wa.e(false, h.h(j.f17833a.d() / 2), 0L, 4, null), z15, p004d3.j.j(p004d3.j.INSTANCE.c()), function0);
                    z7 = z15;
                } else {
                    modifierB = Modifier.INSTANCE;
                }
                if (function0 != null) {
                    modifierH = r7.h(Modifier.INSTANCE);
                } else {
                    modifierH = Modifier.INSTANCE;
                }
                Modifier modifierN6 = o2.n(modifier5.then(modifierH).then(modifierB), f14757a);
                int i110 = i8 << 6;
                l1 l1Var8 = l1VarA;
                i(z7, aVar, modifierN6, l1Var8, stroke, stroke3, composerD, ((i8 >> 15) & 14) | ((i8 << 3) & LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA) | ((i8 >> 9) & 7168) | (57344 & i110) | (i110 & 458752));
                if (d.P()) {
                    d.X();
                }
                z9 = z7;
                modifier3 = modifier5;
                l1Var2 = l1Var8;
            } else {
                composerD.r();
                modifier3 = modifier2;
                z9 = z7;
                l1Var2 = l1VarA;
            }
            mVar3 = mVar2;
            d3VarF = composerD.F();
            if (d3VarF != null) {
                d3VarF.a(new Function2() { // from class: g1.p1
                    public final Object invoke(Object obj, Object obj2) {
                        return s1.m(aVar, function0, stroke, stroke2, modifier3, z9, l1Var2, mVar3, i6, i7, (Composer) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i8 |= 196608;
        z7 = z6;
        if ((1572864 & i6) == 0) {
            if ((i7 & 64) == 0) {
                l1VarA = l1Var;
                if (composerD.changed(l1VarA)) {
                }
                i8 |= i14;
            } else {
                l1VarA = l1Var;
            }
            i8 |= i14;
        } else {
            l1VarA = l1Var;
        }
        i11 = i7 & 128;
        if (i11 != 0) {
            if ((12582912 & i6) == 0) {
                mVar2 = mVar;
                if (composerD.changed(mVar2)) {
                    i12 = 8388608;
                } else {
                    i12 = 4194304;
                }
                i8 |= i12;
            }
            if ((i8 & 4793491) != 4793490) {
                z8 = true;
            } else {
                z8 = false;
            }
            if (composerD.g(z8, i8 & 1)) {
                composerD.S();
                if ((i6 & 1) != 0) {
                    if (i13 != 0) {
                        modifier4 = Modifier.INSTANCE;
                    } else {
                        modifier4 = modifier2;
                    }
                    if (i9 != 0) {
                        z7 = true;
                    }
                    if ((i7 & 64) != 0) {
                        i8 &= -3670017;
                        l1VarA = m1.f14012a.a(composerD, 6);
                    }
                    if (i11 != 0) {
                        mVar2 = null;
                    } else {
                        mVar2 = mVar2;
                    }
                    modifier5 = modifier4;
                } else {
                    if (i13 != 0) {
                        modifier4 = Modifier.INSTANCE;
                    } else {
                        modifier4 = modifier2;
                    }
                    if (i9 != 0) {
                        z7 = true;
                    }
                    if ((i7 & 64) != 0) {
                        i8 &= -3670017;
                        l1VarA = m1.f14012a.a(composerD, 6);
                    }
                    if (i11 != 0) {
                        mVar2 = null;
                    } else {
                        mVar2 = mVar2;
                    }
                    modifier5 = modifier4;
                }
                composerD.J();
                if (d.P()) {
                    d.Y(-406243761, i8, -1, "androidx.compose.material3.TriStateCheckbox (Checkbox.kt:275)");
                }
                if (function0 != null) {
                    boolean z16 = z7;
                    modifierB = androidx.compose.foundation.selection.c.b(Modifier.INSTANCE, aVar, mVar2, wa.e(false, h.h(j.f17833a.d() / 2), 0L, 4, null), z16, p004d3.j.j(p004d3.j.INSTANCE.c()), function0);
                    z7 = z16;
                } else {
                    modifierB = Modifier.INSTANCE;
                }
                if (function0 != null) {
                    modifierH = r7.h(Modifier.INSTANCE);
                } else {
                    modifierH = Modifier.INSTANCE;
                }
                Modifier modifierN7 = o2.n(modifier5.then(modifierH).then(modifierB), f14757a);
                int i111 = i8 << 6;
                l1 l1Var9 = l1VarA;
                i(z7, aVar, modifierN7, l1Var9, stroke, stroke3, composerD, ((i8 >> 15) & 14) | ((i8 << 3) & LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA) | ((i8 >> 9) & 7168) | (57344 & i111) | (i111 & 458752));
                if (d.P()) {
                    d.X();
                }
                z9 = z7;
                modifier3 = modifier5;
                l1Var2 = l1Var9;
            } else {
                composerD.r();
                modifier3 = modifier2;
                z9 = z7;
                l1Var2 = l1VarA;
            }
            mVar3 = mVar2;
            d3VarF = composerD.F();
            if (d3VarF != null) {
                d3VarF.a(new Function2() { // from class: g1.p1
                    public final Object invoke(Object obj, Object obj2) {
                        return s1.m(aVar, function0, stroke, stroke2, modifier3, z9, l1Var2, mVar3, i6, i7, (Composer) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i8 |= 12582912;
        mVar2 = mVar;
        if ((i8 & 4793491) != 4793490) {
            z8 = true;
        } else {
            z8 = false;
        }
        if (composerD.g(z8, i8 & 1)) {
            composerD.S();
            if ((i6 & 1) != 0) {
                if (i13 != 0) {
                    modifier4 = Modifier.INSTANCE;
                } else {
                    modifier4 = modifier2;
                }
                if (i9 != 0) {
                    z7 = true;
                }
                if ((i7 & 64) != 0) {
                    i8 &= -3670017;
                    l1VarA = m1.f14012a.a(composerD, 6);
                }
                if (i11 != 0) {
                    mVar2 = null;
                } else {
                    mVar2 = mVar2;
                }
                modifier5 = modifier4;
            } else {
                if (i13 != 0) {
                    modifier4 = Modifier.INSTANCE;
                } else {
                    modifier4 = modifier2;
                }
                if (i9 != 0) {
                    z7 = true;
                }
                if ((i7 & 64) != 0) {
                    i8 &= -3670017;
                    l1VarA = m1.f14012a.a(composerD, 6);
                }
                if (i11 != 0) {
                    mVar2 = null;
                } else {
                    mVar2 = mVar2;
                }
                modifier5 = modifier4;
            }
            composerD.J();
            if (d.P()) {
                d.Y(-406243761, i8, -1, "androidx.compose.material3.TriStateCheckbox (Checkbox.kt:275)");
            }
            if (function0 != null) {
                boolean z17 = z7;
                modifierB = androidx.compose.foundation.selection.c.b(Modifier.INSTANCE, aVar, mVar2, wa.e(false, h.h(j.f17833a.d() / 2), 0L, 4, null), z17, p004d3.j.j(p004d3.j.INSTANCE.c()), function0);
                z7 = z17;
            } else {
                modifierB = Modifier.INSTANCE;
            }
            if (function0 != null) {
                modifierH = r7.h(Modifier.INSTANCE);
            } else {
                modifierH = Modifier.INSTANCE;
            }
            Modifier modifierN8 = o2.n(modifier5.then(modifierH).then(modifierB), f14757a);
            int i112 = i8 << 6;
            l1 l1Var10 = l1VarA;
            i(z7, aVar, modifierN8, l1Var10, stroke, stroke3, composerD, ((i8 >> 15) & 14) | ((i8 << 3) & LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA) | ((i8 >> 9) & 7168) | (57344 & i112) | (i112 & 458752));
            if (d.P()) {
                d.X();
            }
            z9 = z7;
            modifier3 = modifier5;
            l1Var2 = l1Var10;
        } else {
            composerD.r();
            modifier3 = modifier2;
            z9 = z7;
            l1Var2 = l1VarA;
        }
        mVar3 = mVar2;
        d3VarF = composerD.F();
        if (d3VarF != null) {
            d3VarF.a(new Function2() { // from class: g1.p1
                public final Object invoke(Object obj, Object obj2) {
                    return s1.m(aVar, function0, stroke, stroke2, modifier3, z9, l1Var2, mVar3, i6, i7, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final Unit m(f3.a aVar, Function0 function0, Stroke stroke, Stroke stroke2, Modifier modifier, boolean z6, l1 l1Var, m mVar, int i6, int i7, Composer composer, int i8) throws NoWhenBranchMatchedException {
        l(aVar, function0, stroke, stroke2, modifier, z6, l1Var, mVar, composer, k2.a(i6 | 1), i7);
        return Unit.INSTANCE;
    }

    private static final void n(f fVar, long j6, long j7, float f6, Stroke stroke) {
        float width = stroke.getWidth() / 2.0f;
        float fIntBitsToFloat = Float.intBitsToFloat((int) (fVar.b() >> 32));
        if (i0.r(j6, j7)) {
            f.T1(fVar, j6, 0L, k.d((((long) Float.floatToRawIntBits(fIntBitsToFloat)) & 4294967295L) | (Float.floatToRawIntBits(fIntBitsToFloat) << 32)), e2.a.b((((long) Float.floatToRawIntBits(f6)) << 32) | (((long) Float.floatToRawIntBits(f6)) & 4294967295L)), g2.j.f15662a, 0.0f, null, 0, 226, null);
            return;
        }
        long jE = e2.e.e((((long) Float.floatToRawIntBits(stroke.getWidth())) << 32) | (((long) Float.floatToRawIntBits(stroke.getWidth())) & 4294967295L));
        float f7 = 2;
        long jD = k.d((((long) Float.floatToRawIntBits(fIntBitsToFloat - (stroke.getWidth() * f7))) << 32) | (((long) Float.floatToRawIntBits(fIntBitsToFloat - (stroke.getWidth() * f7))) & 4294967295L));
        float fMax = Math.max(0.0f, f6 - stroke.getWidth());
        f.T1(fVar, j6, jE, jD, e2.a.b((((long) Float.floatToRawIntBits(fMax)) << 32) | (((long) Float.floatToRawIntBits(fMax)) & 4294967295L)), g2.j.f15662a, 0.0f, null, 0, 224, null);
        long jE2 = e2.e.e((((long) Float.floatToRawIntBits(width)) << 32) | (((long) Float.floatToRawIntBits(width)) & 4294967295L));
        float width2 = fIntBitsToFloat - stroke.getWidth();
        float f8 = f6 - width;
        f.T1(fVar, j7, jE2, k.d((((long) Float.floatToRawIntBits(fIntBitsToFloat - stroke.getWidth())) & 4294967295L) | (Float.floatToRawIntBits(width2) << 32)), e2.a.b((((long) Float.floatToRawIntBits(f8)) << 32) | (((long) Float.floatToRawIntBits(f8)) & 4294967295L)), stroke, 0.0f, null, 0, 224, null);
    }

    private static final void o(f fVar, long j6, float f6, float f7, Stroke stroke, k1 k1Var) {
        float fIntBitsToFloat = Float.intBitsToFloat((int) (fVar.b() >> 32));
        float fB = w3.c.b(0.4f, 0.5f, f7);
        float fB2 = w3.c.b(0.7f, 0.5f, f7);
        float fB3 = w3.c.b(0.5f, 0.5f, f7);
        float fB4 = w3.c.b(0.3f, 0.5f, f7);
        k1Var.getCheckPath().f();
        k1Var.getCheckPath().l(0.2f * fIntBitsToFloat, fB3 * fIntBitsToFloat);
        k1Var.getCheckPath().n(fB * fIntBitsToFloat, fB2 * fIntBitsToFloat);
        k1Var.getCheckPath().n(0.8f * fIntBitsToFloat, fIntBitsToFloat * fB4);
        k1Var.getPathMeasure().b(k1Var.getCheckPath(), false);
        k1Var.getPathToDraw().f();
        k1Var.getPathMeasure().a(0.0f, k1Var.getPathMeasure().getLength() * f6, k1Var.getPathToDraw(), true);
        f.J1(fVar, k1Var.getPathToDraw(), j6, 0.0f, stroke, null, 0, 52, null);
    }
}
