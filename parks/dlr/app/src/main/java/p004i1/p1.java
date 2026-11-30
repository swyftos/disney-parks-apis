package p004i1;

import a0.h0;
import a0.i2;
import a0.l;
import a0.o;
import a0.q3;
import a0.t2;
import a0.w2;
import androidx.compose.foundation.layout.i3;
import androidx.compose.foundation.layout.p2;
import androidx.compose.ui.e;
import androidx.compose.ui.graphics.i0;
import androidx.compose.ui.graphics.z1;
import androidx.compose.ui.platform.g1;
import h2.k;
import j2.Stroke;
import j2.f;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.FloatCompanionObject;
import kotlin.jvm.internal.SourceDebugExtension;
import m1.b0;
import m1.j;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p008n1.b3;
import p008n1.m;
import p008n1.v4;
import p008n1.w;
import p008n1.w3;
import x3.d;
import x3.h;

/* JADX INFO: loaded from: dlr-dex\classes.dex */
@Metadata(d1 = {"\u0000^\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\u001aW\u0010\f\u001a\u00020\u00032\u0006\u0010\u0001\u001a\u00020\u00002\u0014\u0010\u0004\u001a\u0010\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00022\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\u0007\u001a\u00020\u00002\b\b\u0002\u0010\t\u001a\u00020\b2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0007¢\u0006\u0004\b\f\u0010\r\u001aa\u0010\u0015\u001a\u00020\u00032\u0006\u0010\u000f\u001a\u00020\u000e2\u000e\u0010\u0011\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00102\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0014\u001a\u00020\u00122\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\u0007\u001a\u00020\u00002\b\b\u0002\u0010\t\u001a\u00020\b2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0007¢\u0006\u0004\b\u0015\u0010\u0016\u001a?\u0010\u0018\u001a\u00020\u00032\u0006\u0010\u0007\u001a\u00020\u00002\u0006\u0010\u0017\u001a\u00020\u000e2\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0014\u001a\u00020\u0012H\u0003¢\u0006\u0004\b\u0018\u0010\u0019\u001a3\u0010!\u001a\u00020\u0003*\u00020\u001a2\u0006\u0010\u001c\u001a\u00020\u001b2\u0006\u0010\u001d\u001a\u00020\u001b2\u0006\u0010\u001f\u001a\u00020\u001e2\u0006\u0010 \u001a\u00020\u0012H\u0002¢\u0006\u0004\b!\u0010\"\u001a;\u0010(\u001a\u00020\u0003*\u00020\u001a2\u0006\u0010#\u001a\u00020\u001b2\u0006\u0010$\u001a\u00020\u001e2\u0006\u0010%\u001a\u00020\u001e2\u0006\u0010 \u001a\u00020\u00122\u0006\u0010'\u001a\u00020&H\u0002¢\u0006\u0004\b(\u0010)\"\u0014\u0010-\u001a\u00020*8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b+\u0010,\"\u0014\u0010/\u001a\u00020*8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b.\u0010,\"\u0014\u00101\u001a\u00020*8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b0\u0010,¨\u00062"}, d2 = {"", "checked", "Lkotlin/Function1;", "", "onCheckedChange", "Landroidx/compose/ui/e;", "modifier", "enabled", "Li1/i1;", "colors", "Lf0/m;", "interactionSource", "f", "(ZLkotlin/jvm/functions/Function1;Landroidx/compose/ui/e;ZLi1/i1;Lf0/m;Ln1/m;II)V", "Li3/a;", "state", "Lkotlin/Function0;", "onClick", "Lj2/k;", "checkmarkStroke", "outlineStroke", "l", "(Li3/a;Lkotlin/jvm/functions/Function0;Lj2/k;Lj2/k;Landroidx/compose/ui/e;ZLi1/i1;Lf0/m;Ln1/m;II)V", "value", "i", "(ZLi3/a;Landroidx/compose/ui/e;Li1/i1;Lj2/k;Lj2/k;Ln1/m;I)V", "Lj2/f;", "Landroidx/compose/ui/graphics/i0;", "boxColor", "borderColor", "", "radius", "stroke", "n", "(Lj2/f;JJFLj2/k;)V", "checkColor", "checkFraction", "crossCenterGravitation", "Li1/h1;", "drawingCache", "o", "(Lj2/f;JFFLj2/k;Li1/h1;)V", "Lx3/h;", "a", "F", "CheckboxDefaultPadding", "b", "CheckboxSize", "c", "RadiusSize", "material3"}, k = 2, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nCheckbox.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Checkbox.kt\nandroidx/compose/material3/CheckboxKt\n+ 2 CompositionLocal.kt\nandroidx/compose/runtime/CompositionLocal\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 4 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 5 Dp.kt\nandroidx/compose/ui/unit/Dp\n+ 6 Transition.kt\nandroidx/compose/animation/core/TransitionKt\n+ 7 Size.kt\nandroidx/compose/ui/geometry/Size\n+ 8 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n+ 9 InlineClassHelper.jvm.kt\nandroidx/compose/ui/util/InlineClassHelper_jvmKt\n+ 10 Size.kt\nandroidx/compose/ui/geometry/SizeKt\n+ 11 CornerRadius.kt\nandroidx/compose/ui/geometry/CornerRadiusKt\n+ 12 Offset.kt\nandroidx/compose/ui/geometry/OffsetKt\n+ 13 Dp.kt\nandroidx/compose/ui/unit/DpKt\n*L\n1#1,739:1\n75#2:740\n75#2:754\n1#3:741\n1282#4,6:742\n1282#4,6:748\n1282#4,6:774\n1282#4,6:780\n60#5:755\n1925#6:756\n1923#6:757\n1832#6,7:758\n1925#6:765\n1923#6:766\n1832#6,7:767\n57#7:786\n57#7:821\n60#8:787\n53#8,3:790\n53#8,3:794\n53#8,3:798\n53#8,3:802\n53#8,3:806\n53#8,3:810\n53#8,3:814\n53#8,3:818\n60#8:822\n22#9:788\n22#9:823\n33#10:789\n33#10:801\n33#10:813\n33#11:793\n33#11:805\n33#11:817\n30#12:797\n30#12:809\n113#13:824\n113#13:825\n113#13:826\n*S KotlinDebug\n*F\n+ 1 Checkbox.kt\nandroidx/compose/material3/CheckboxKt\n*L\n99#1:740\n216#1:754\n104#1:742,6\n167#1:748,6\n440#1:774,6\n444#1:780,6\n285#1:755\n406#1:756\n406#1:757\n406#1:758,7\n424#1:765\n424#1:766\n424#1:767,7\n463#1:786\n496#1:821\n463#1:787\n467#1:790,3\n468#1:794,3\n474#1:798,3\n475#1:802,3\n476#1:806,3\n481#1:810,3\n482#1:814,3\n483#1:818,3\n496#1:822\n463#1:788\n496#1:823\n467#1:789\n475#1:801\n482#1:813\n468#1:793\n476#1:805\n483#1:817\n474#1:797\n481#1:809\n736#1:824\n737#1:825\n738#1:826\n*E\n"})
public final class p1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final float f14495a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final float f14496b = h.h(20);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final float f14497c;

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    static final class a implements Function3<i2.b<i3.a>, m, Integer, h0<Float>> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ h0<Float> f14498a;

        a(h0<Float> h0Var) {
            this.f14498a = h0Var;
        }

        public final h0<Float> a(i2.b<i3.a> bVar, m mVar, int i6) {
            h0<Float> h0VarG;
            mVar.s(630790831);
            if (w.P()) {
                w.Y(630790831, i6, -1, "androidx.compose.material3.CheckboxImpl.<anonymous> (Checkbox.kt:425)");
            }
            i3.a aVarD = bVar.d();
            i3.a aVar = i3.a.Off;
            if (aVarD == aVar) {
                h0VarG = l.h(0, 1, null);
            } else {
                h0VarG = bVar.c() == aVar ? l.g(100) : this.f14498a;
            }
            if (w.P()) {
                w.X();
            }
            mVar.q();
            return h0VarG;
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
            return a((i2.b) obj, (m) obj2, ((Number) obj3).intValue());
        }
    }

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    static final class b implements Function3<i2.b<i3.a>, m, Integer, h0<Float>> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ h0<Float> f14499a;

        b(h0<Float> h0Var) {
            this.f14499a = h0Var;
        }

        public final h0<Float> a(i2.b<i3.a> bVar, m mVar, int i6) {
            mVar.s(1780794470);
            if (w.P()) {
                w.Y(1780794470, i6, -1, "androidx.compose.material3.CheckboxImpl.<anonymous> (Checkbox.kt:407)");
            }
            i3.a aVarD = bVar.d();
            i3.a aVar = i3.a.Off;
            h0<Float> h0VarG = (aVarD != aVar && bVar.c() == aVar) ? l.g(100) : this.f14499a;
            if (w.P()) {
                w.X();
            }
            mVar.q();
            return h0VarG;
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
            return a((i2.b) obj, (m) obj2, ((Number) obj3).intValue());
        }
    }

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    public /* synthetic */ class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f14500a;

        static {
            int[] iArr = new int[i3.a.values().length];
            try {
                iArr[i3.a.On.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[i3.a.Off.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[i3.a.Indeterminate.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            f14500a = iArr;
        }
    }

    static {
        float f6 = 2;
        f14495a = h.h(f6);
        f14497c = h.h(f6);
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
  0x00df: PHI (r9v19 androidx.compose.ui.e) = (r9v4 androidx.compose.ui.e), (r9v2 androidx.compose.ui.e), (r9v2 androidx.compose.ui.e) binds: [B:90:0x00fb, B:79:0x00db, B:80:0x00dd] A[DONT_GENERATE, DONT_INLINE]
  0x00df: PHI (r11v6 boolean) = (r11v3 boolean), (r11v2 boolean), (r11v2 boolean) binds: [B:90:0x00fb, B:79:0x00db, B:80:0x00dd] A[DONT_GENERATE, DONT_INLINE]
  0x00df: PHI (r12v10 i1.i1) = (r12v7 i1.i1), (r12v6 i1.i1), (r12v6 i1.i1) binds: [B:90:0x00fb, B:79:0x00db, B:80:0x00dd] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:83:0x00e5 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:84:0x00e7  */
    /* JADX WARN: Code duplicated, block: B:86:0x00ec  */
    /* JADX WARN: Code duplicated, block: B:89:0x00f2  */
    /* JADX WARN: Code duplicated, block: B:91:0x00fd  */
    /* JADX WARN: Code duplicated, block: B:94:0x010b  */
    /* JADX WARN: Code duplicated, block: B:97:0x0131  */
    /* JADX WARN: Code duplicated, block: B:99:0x013b  */
    public static final void f(final boolean z5, @Nullable final Function1<? super Boolean, Unit> function1, @Nullable e eVar, boolean z6, @Nullable i1 i1Var, @Nullable f0.m mVar, @Nullable m mVar2, final int i6, final int i7) throws NoWhenBranchMatchedException {
        int i8;
        e eVar2;
        int i9;
        boolean z7;
        int i10;
        i1 i1VarA;
        int i11;
        f0.m mVar3;
        int i12;
        boolean z8;
        m mVar4;
        final e eVar3;
        final boolean z9;
        final i1 i1Var2;
        final f0.m mVar5;
        w3 w3VarC;
        boolean z10;
        i1 i1Var3;
        f0.m mVar6;
        Function0 function0;
        boolean z11;
        boolean z12;
        Object objN;
        m mVarA = mVar2.A(-1406741137);
        if ((i7 & 1) != 0) {
            i8 = i6 | 6;
        } else if ((i6 & 6) == 0) {
            i8 = (mVarA.t(z5) ? 4 : 2) | i6;
        } else {
            i8 = i6;
        }
        if ((i7 & 2) != 0) {
            i8 |= 48;
        } else if ((i6 & 48) == 0) {
            i8 |= mVarA.P(function1) ? 32 : 16;
        }
        int i13 = i7 & 4;
        if (i13 == 0) {
            if ((i6 & 384) == 0) {
                eVar2 = eVar;
                i8 |= mVarA.changed(eVar2) ? 256 : 128;
            }
            i9 = i7 & 8;
            if (i9 != 0) {
                if ((i6 & 3072) == 0) {
                    z7 = z6;
                    if (mVarA.t(z7)) {
                        i10 = 2048;
                    } else {
                        i10 = 1024;
                    }
                    i8 |= i10;
                }
                if ((i6 & 24576) == 0) {
                    if ((i7 & 16) == 0) {
                        i1VarA = i1Var;
                        int i14 = mVarA.changed(i1VarA) ? 16384 : 8192;
                        i8 |= i14;
                    } else {
                        i1VarA = i1Var;
                    }
                    i8 |= i14;
                } else {
                    i1VarA = i1Var;
                }
                i11 = i7 & 32;
                if (i11 != 0) {
                    if ((196608 & i6) == 0) {
                        mVar3 = mVar;
                        if (mVarA.changed(mVar3)) {
                            i12 = 131072;
                        } else {
                            i12 = 65536;
                        }
                        i8 |= i12;
                    }
                    if ((74899 & i8) != 74898) {
                        z8 = true;
                    } else {
                        z8 = false;
                    }
                    if (mVarA.e(z8, i8 & 1)) {
                        mVarA.Q();
                        if ((i6 & 1) != 0 || mVarA.p()) {
                            if (i13 != 0) {
                                eVar2 = e.INSTANCE;
                            }
                            if (i9 != 0) {
                                z7 = true;
                            }
                            if ((i7 & 16) != 0) {
                                i8 &= -57345;
                                i1VarA = j1.f13859a.a(mVarA, 6);
                            }
                            if (i11 != 0) {
                                z10 = z7;
                                i1Var3 = i1VarA;
                                mVar6 = null;
                            }
                            e eVar4 = eVar2;
                            mVarA.H();
                            if (w.P()) {
                                w.Y(-1406741137, i8, -1, "androidx.compose.material3.Checkbox (Checkbox.kt:97)");
                            }
                            float fFloor = (float) Math.floor(((d) mVarA.l(g1.f())).T1(j1.f13859a.d()));
                            i3.a aVarA = i3.b.a(z5);
                            if (function1 != null) {
                                mVarA.s(2066152950);
                                if ((i8 & 112) == 32) {
                                    z11 = true;
                                } else {
                                    z11 = false;
                                }
                                z12 = z11 | ((i8 & 14) == 4);
                                objN = mVarA.N();
                                if (z12 || objN == m.INSTANCE.a()) {
                                    objN = new Function0() { // from class: i1.k1
                                        public final Object invoke() {
                                            return p1.g(function1, z5);
                                        }
                                    };
                                    mVarA.G(objN);
                                }
                                mVarA.q();
                                function0 = (Function0) objN;
                            } else {
                                mVarA.s(2066218639);
                                mVarA.q();
                                function0 = null;
                            }
                            mVar4 = mVarA;
                            l(aVarA, function0, new Stroke(fFloor, 0.0f, z1.INSTANCE.c(), 0, null, 26, null), new Stroke(fFloor, 0.0f, 0, 0, null, 30, null), eVar4, z10, i1Var3, mVar6, mVar4, (i8 << 6) & 33546240, 0);
                            if (w.P()) {
                                w.X();
                            }
                            eVar3 = eVar4;
                            z9 = z10;
                            i1Var2 = i1Var3;
                            mVar5 = mVar6;
                        } else {
                            mVarA.n();
                            if ((i7 & 16) != 0) {
                                i8 &= -57345;
                            }
                        }
                        z10 = z7;
                        mVar6 = mVar3;
                        i1Var3 = i1VarA;
                        e eVar5 = eVar2;
                        mVarA.H();
                        if (w.P()) {
                            w.Y(-1406741137, i8, -1, "androidx.compose.material3.Checkbox (Checkbox.kt:97)");
                        }
                        float fFloor2 = (float) Math.floor(((d) mVarA.l(g1.f())).T1(j1.f13859a.d()));
                        i3.a aVarA2 = i3.b.a(z5);
                        if (function1 != null) {
                            mVarA.s(2066152950);
                            if ((i8 & 112) == 32) {
                                z11 = true;
                            } else {
                                z11 = false;
                            }
                            z12 = z11 | ((i8 & 14) == 4);
                            objN = mVarA.N();
                            if (z12) {
                                objN = new Function0() { // from class: i1.k1
                                    public final Object invoke() {
                                        return p1.g(function1, z5);
                                    }
                                };
                                mVarA.G(objN);
                            } else {
                                objN = new Function0() { // from class: i1.k1
                                    public final Object invoke() {
                                        return p1.g(function1, z5);
                                    }
                                };
                                mVarA.G(objN);
                            }
                            mVarA.q();
                            function0 = (Function0) objN;
                        } else {
                            mVarA.s(2066218639);
                            mVarA.q();
                            function0 = null;
                        }
                        mVar4 = mVarA;
                        l(aVarA2, function0, new Stroke(fFloor2, 0.0f, z1.INSTANCE.c(), 0, null, 26, null), new Stroke(fFloor2, 0.0f, 0, 0, null, 30, null), eVar5, z10, i1Var3, mVar6, mVar4, (i8 << 6) & 33546240, 0);
                        if (w.P()) {
                            w.X();
                        }
                        eVar3 = eVar5;
                        z9 = z10;
                        i1Var2 = i1Var3;
                        mVar5 = mVar6;
                    } else {
                        mVar4 = mVarA;
                        mVar4.n();
                        eVar3 = eVar2;
                        z9 = z7;
                        i1Var2 = i1VarA;
                        mVar5 = mVar3;
                    }
                    w3VarC = mVar4.C();
                    if (w3VarC != null) {
                        w3VarC.a(new Function2() { // from class: i1.l1
                            public final Object invoke(Object obj, Object obj2) {
                                return p1.h(z5, function1, eVar3, z9, i1Var2, mVar5, i6, i7, (m) obj, ((Integer) obj2).intValue());
                            }
                        });
                    }
                }
                i8 |= 196608;
                mVar3 = mVar;
                if ((74899 & i8) != 74898) {
                    z8 = true;
                } else {
                    z8 = false;
                }
                if (mVarA.e(z8, i8 & 1)) {
                    mVarA.Q();
                    if ((i6 & 1) != 0) {
                        if (i13 != 0) {
                            eVar2 = e.INSTANCE;
                        }
                        if (i9 != 0) {
                            z7 = true;
                        }
                        if ((i7 & 16) != 0) {
                            i8 &= -57345;
                            i1VarA = j1.f13859a.a(mVarA, 6);
                        }
                        if (i11 != 0) {
                            z10 = z7;
                            i1Var3 = i1VarA;
                            mVar6 = null;
                        } else {
                            z10 = z7;
                            mVar6 = mVar3;
                            i1Var3 = i1VarA;
                        }
                    } else {
                        if (i13 != 0) {
                            eVar2 = e.INSTANCE;
                        }
                        if (i9 != 0) {
                            z7 = true;
                        }
                        if ((i7 & 16) != 0) {
                            i8 &= -57345;
                            i1VarA = j1.f13859a.a(mVarA, 6);
                        }
                        if (i11 != 0) {
                            z10 = z7;
                            i1Var3 = i1VarA;
                            mVar6 = null;
                        } else {
                            z10 = z7;
                            mVar6 = mVar3;
                            i1Var3 = i1VarA;
                        }
                    }
                    e eVar6 = eVar2;
                    mVarA.H();
                    if (w.P()) {
                        w.Y(-1406741137, i8, -1, "androidx.compose.material3.Checkbox (Checkbox.kt:97)");
                    }
                    float fFloor3 = (float) Math.floor(((d) mVarA.l(g1.f())).T1(j1.f13859a.d()));
                    i3.a aVarA3 = i3.b.a(z5);
                    if (function1 != null) {
                        mVarA.s(2066152950);
                        if ((i8 & 112) == 32) {
                            z11 = true;
                        } else {
                            z11 = false;
                        }
                        z12 = z11 | ((i8 & 14) == 4);
                        objN = mVarA.N();
                        if (z12) {
                            objN = new Function0() { // from class: i1.k1
                                public final Object invoke() {
                                    return p1.g(function1, z5);
                                }
                            };
                            mVarA.G(objN);
                        } else {
                            objN = new Function0() { // from class: i1.k1
                                public final Object invoke() {
                                    return p1.g(function1, z5);
                                }
                            };
                            mVarA.G(objN);
                        }
                        mVarA.q();
                        function0 = (Function0) objN;
                    } else {
                        mVarA.s(2066218639);
                        mVarA.q();
                        function0 = null;
                    }
                    mVar4 = mVarA;
                    l(aVarA3, function0, new Stroke(fFloor3, 0.0f, z1.INSTANCE.c(), 0, null, 26, null), new Stroke(fFloor3, 0.0f, 0, 0, null, 30, null), eVar6, z10, i1Var3, mVar6, mVar4, (i8 << 6) & 33546240, 0);
                    if (w.P()) {
                        w.X();
                    }
                    eVar3 = eVar6;
                    z9 = z10;
                    i1Var2 = i1Var3;
                    mVar5 = mVar6;
                } else {
                    mVar4 = mVarA;
                    mVar4.n();
                    eVar3 = eVar2;
                    z9 = z7;
                    i1Var2 = i1VarA;
                    mVar5 = mVar3;
                }
                w3VarC = mVar4.C();
                if (w3VarC != null) {
                    w3VarC.a(new Function2() { // from class: i1.l1
                        public final Object invoke(Object obj, Object obj2) {
                            return p1.h(z5, function1, eVar3, z9, i1Var2, mVar5, i6, i7, (m) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i8 |= 3072;
            z7 = z6;
            if ((i6 & 24576) == 0) {
                if ((i7 & 16) == 0) {
                    i1VarA = i1Var;
                    if (mVarA.changed(i1VarA)) {
                    }
                    i8 |= i14;
                } else {
                    i1VarA = i1Var;
                }
                i8 |= i14;
            } else {
                i1VarA = i1Var;
            }
            i11 = i7 & 32;
            if (i11 != 0) {
                if ((196608 & i6) == 0) {
                    mVar3 = mVar;
                    if (mVarA.changed(mVar3)) {
                        i12 = 131072;
                    } else {
                        i12 = 65536;
                    }
                    i8 |= i12;
                }
                if ((74899 & i8) != 74898) {
                    z8 = true;
                } else {
                    z8 = false;
                }
                if (mVarA.e(z8, i8 & 1)) {
                    mVarA.Q();
                    if ((i6 & 1) != 0) {
                        if (i13 != 0) {
                            eVar2 = e.INSTANCE;
                        }
                        if (i9 != 0) {
                            z7 = true;
                        }
                        if ((i7 & 16) != 0) {
                            i8 &= -57345;
                            i1VarA = j1.f13859a.a(mVarA, 6);
                        }
                        if (i11 != 0) {
                            z10 = z7;
                            i1Var3 = i1VarA;
                            mVar6 = null;
                        } else {
                            z10 = z7;
                            mVar6 = mVar3;
                            i1Var3 = i1VarA;
                        }
                    } else {
                        if (i13 != 0) {
                            eVar2 = e.INSTANCE;
                        }
                        if (i9 != 0) {
                            z7 = true;
                        }
                        if ((i7 & 16) != 0) {
                            i8 &= -57345;
                            i1VarA = j1.f13859a.a(mVarA, 6);
                        }
                        if (i11 != 0) {
                            z10 = z7;
                            i1Var3 = i1VarA;
                            mVar6 = null;
                        } else {
                            z10 = z7;
                            mVar6 = mVar3;
                            i1Var3 = i1VarA;
                        }
                    }
                    e eVar7 = eVar2;
                    mVarA.H();
                    if (w.P()) {
                        w.Y(-1406741137, i8, -1, "androidx.compose.material3.Checkbox (Checkbox.kt:97)");
                    }
                    float fFloor4 = (float) Math.floor(((d) mVarA.l(g1.f())).T1(j1.f13859a.d()));
                    i3.a aVarA4 = i3.b.a(z5);
                    if (function1 != null) {
                        mVarA.s(2066152950);
                        if ((i8 & 112) == 32) {
                            z11 = true;
                        } else {
                            z11 = false;
                        }
                        z12 = z11 | ((i8 & 14) == 4);
                        objN = mVarA.N();
                        if (z12) {
                            objN = new Function0() { // from class: i1.k1
                                public final Object invoke() {
                                    return p1.g(function1, z5);
                                }
                            };
                            mVarA.G(objN);
                        } else {
                            objN = new Function0() { // from class: i1.k1
                                public final Object invoke() {
                                    return p1.g(function1, z5);
                                }
                            };
                            mVarA.G(objN);
                        }
                        mVarA.q();
                        function0 = (Function0) objN;
                    } else {
                        mVarA.s(2066218639);
                        mVarA.q();
                        function0 = null;
                    }
                    mVar4 = mVarA;
                    l(aVarA4, function0, new Stroke(fFloor4, 0.0f, z1.INSTANCE.c(), 0, null, 26, null), new Stroke(fFloor4, 0.0f, 0, 0, null, 30, null), eVar7, z10, i1Var3, mVar6, mVar4, (i8 << 6) & 33546240, 0);
                    if (w.P()) {
                        w.X();
                    }
                    eVar3 = eVar7;
                    z9 = z10;
                    i1Var2 = i1Var3;
                    mVar5 = mVar6;
                } else {
                    mVar4 = mVarA;
                    mVar4.n();
                    eVar3 = eVar2;
                    z9 = z7;
                    i1Var2 = i1VarA;
                    mVar5 = mVar3;
                }
                w3VarC = mVar4.C();
                if (w3VarC != null) {
                    w3VarC.a(new Function2() { // from class: i1.l1
                        public final Object invoke(Object obj, Object obj2) {
                            return p1.h(z5, function1, eVar3, z9, i1Var2, mVar5, i6, i7, (m) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i8 |= 196608;
            mVar3 = mVar;
            if ((74899 & i8) != 74898) {
                z8 = true;
            } else {
                z8 = false;
            }
            if (mVarA.e(z8, i8 & 1)) {
                mVarA.Q();
                if ((i6 & 1) != 0) {
                    if (i13 != 0) {
                        eVar2 = e.INSTANCE;
                    }
                    if (i9 != 0) {
                        z7 = true;
                    }
                    if ((i7 & 16) != 0) {
                        i8 &= -57345;
                        i1VarA = j1.f13859a.a(mVarA, 6);
                    }
                    if (i11 != 0) {
                        z10 = z7;
                        i1Var3 = i1VarA;
                        mVar6 = null;
                    } else {
                        z10 = z7;
                        mVar6 = mVar3;
                        i1Var3 = i1VarA;
                    }
                } else {
                    if (i13 != 0) {
                        eVar2 = e.INSTANCE;
                    }
                    if (i9 != 0) {
                        z7 = true;
                    }
                    if ((i7 & 16) != 0) {
                        i8 &= -57345;
                        i1VarA = j1.f13859a.a(mVarA, 6);
                    }
                    if (i11 != 0) {
                        z10 = z7;
                        i1Var3 = i1VarA;
                        mVar6 = null;
                    } else {
                        z10 = z7;
                        mVar6 = mVar3;
                        i1Var3 = i1VarA;
                    }
                }
                e eVar8 = eVar2;
                mVarA.H();
                if (w.P()) {
                    w.Y(-1406741137, i8, -1, "androidx.compose.material3.Checkbox (Checkbox.kt:97)");
                }
                float fFloor5 = (float) Math.floor(((d) mVarA.l(g1.f())).T1(j1.f13859a.d()));
                i3.a aVarA5 = i3.b.a(z5);
                if (function1 != null) {
                    mVarA.s(2066152950);
                    if ((i8 & 112) == 32) {
                        z11 = true;
                    } else {
                        z11 = false;
                    }
                    z12 = z11 | ((i8 & 14) == 4);
                    objN = mVarA.N();
                    if (z12) {
                        objN = new Function0() { // from class: i1.k1
                            public final Object invoke() {
                                return p1.g(function1, z5);
                            }
                        };
                        mVarA.G(objN);
                    } else {
                        objN = new Function0() { // from class: i1.k1
                            public final Object invoke() {
                                return p1.g(function1, z5);
                            }
                        };
                        mVarA.G(objN);
                    }
                    mVarA.q();
                    function0 = (Function0) objN;
                } else {
                    mVarA.s(2066218639);
                    mVarA.q();
                    function0 = null;
                }
                mVar4 = mVarA;
                l(aVarA5, function0, new Stroke(fFloor5, 0.0f, z1.INSTANCE.c(), 0, null, 26, null), new Stroke(fFloor5, 0.0f, 0, 0, null, 30, null), eVar8, z10, i1Var3, mVar6, mVar4, (i8 << 6) & 33546240, 0);
                if (w.P()) {
                    w.X();
                }
                eVar3 = eVar8;
                z9 = z10;
                i1Var2 = i1Var3;
                mVar5 = mVar6;
            } else {
                mVar4 = mVarA;
                mVar4.n();
                eVar3 = eVar2;
                z9 = z7;
                i1Var2 = i1VarA;
                mVar5 = mVar3;
            }
            w3VarC = mVar4.C();
            if (w3VarC != null) {
                w3VarC.a(new Function2() { // from class: i1.l1
                    public final Object invoke(Object obj, Object obj2) {
                        return p1.h(z5, function1, eVar3, z9, i1Var2, mVar5, i6, i7, (m) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i8 |= 384;
        eVar2 = eVar;
        i9 = i7 & 8;
        if (i9 != 0) {
            if ((i6 & 3072) == 0) {
                z7 = z6;
                if (mVarA.t(z7)) {
                    i10 = 2048;
                } else {
                    i10 = 1024;
                }
                i8 |= i10;
            }
            if ((i6 & 24576) == 0) {
                if ((i7 & 16) == 0) {
                    i1VarA = i1Var;
                    if (mVarA.changed(i1VarA)) {
                    }
                    i8 |= i14;
                } else {
                    i1VarA = i1Var;
                }
                i8 |= i14;
            } else {
                i1VarA = i1Var;
            }
            i11 = i7 & 32;
            if (i11 != 0) {
                if ((196608 & i6) == 0) {
                    mVar3 = mVar;
                    if (mVarA.changed(mVar3)) {
                        i12 = 131072;
                    } else {
                        i12 = 65536;
                    }
                    i8 |= i12;
                }
                if ((74899 & i8) != 74898) {
                    z8 = true;
                } else {
                    z8 = false;
                }
                if (mVarA.e(z8, i8 & 1)) {
                    mVarA.Q();
                    if ((i6 & 1) != 0) {
                        if (i13 != 0) {
                            eVar2 = e.INSTANCE;
                        }
                        if (i9 != 0) {
                            z7 = true;
                        }
                        if ((i7 & 16) != 0) {
                            i8 &= -57345;
                            i1VarA = j1.f13859a.a(mVarA, 6);
                        }
                        if (i11 != 0) {
                            z10 = z7;
                            i1Var3 = i1VarA;
                            mVar6 = null;
                        } else {
                            z10 = z7;
                            mVar6 = mVar3;
                            i1Var3 = i1VarA;
                        }
                    } else {
                        if (i13 != 0) {
                            eVar2 = e.INSTANCE;
                        }
                        if (i9 != 0) {
                            z7 = true;
                        }
                        if ((i7 & 16) != 0) {
                            i8 &= -57345;
                            i1VarA = j1.f13859a.a(mVarA, 6);
                        }
                        if (i11 != 0) {
                            z10 = z7;
                            i1Var3 = i1VarA;
                            mVar6 = null;
                        } else {
                            z10 = z7;
                            mVar6 = mVar3;
                            i1Var3 = i1VarA;
                        }
                    }
                    e eVar9 = eVar2;
                    mVarA.H();
                    if (w.P()) {
                        w.Y(-1406741137, i8, -1, "androidx.compose.material3.Checkbox (Checkbox.kt:97)");
                    }
                    float fFloor6 = (float) Math.floor(((d) mVarA.l(g1.f())).T1(j1.f13859a.d()));
                    i3.a aVarA6 = i3.b.a(z5);
                    if (function1 != null) {
                        mVarA.s(2066152950);
                        if ((i8 & 112) == 32) {
                            z11 = true;
                        } else {
                            z11 = false;
                        }
                        z12 = z11 | ((i8 & 14) == 4);
                        objN = mVarA.N();
                        if (z12) {
                            objN = new Function0() { // from class: i1.k1
                                public final Object invoke() {
                                    return p1.g(function1, z5);
                                }
                            };
                            mVarA.G(objN);
                        } else {
                            objN = new Function0() { // from class: i1.k1
                                public final Object invoke() {
                                    return p1.g(function1, z5);
                                }
                            };
                            mVarA.G(objN);
                        }
                        mVarA.q();
                        function0 = (Function0) objN;
                    } else {
                        mVarA.s(2066218639);
                        mVarA.q();
                        function0 = null;
                    }
                    mVar4 = mVarA;
                    l(aVarA6, function0, new Stroke(fFloor6, 0.0f, z1.INSTANCE.c(), 0, null, 26, null), new Stroke(fFloor6, 0.0f, 0, 0, null, 30, null), eVar9, z10, i1Var3, mVar6, mVar4, (i8 << 6) & 33546240, 0);
                    if (w.P()) {
                        w.X();
                    }
                    eVar3 = eVar9;
                    z9 = z10;
                    i1Var2 = i1Var3;
                    mVar5 = mVar6;
                } else {
                    mVar4 = mVarA;
                    mVar4.n();
                    eVar3 = eVar2;
                    z9 = z7;
                    i1Var2 = i1VarA;
                    mVar5 = mVar3;
                }
                w3VarC = mVar4.C();
                if (w3VarC != null) {
                    w3VarC.a(new Function2() { // from class: i1.l1
                        public final Object invoke(Object obj, Object obj2) {
                            return p1.h(z5, function1, eVar3, z9, i1Var2, mVar5, i6, i7, (m) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i8 |= 196608;
            mVar3 = mVar;
            if ((74899 & i8) != 74898) {
                z8 = true;
            } else {
                z8 = false;
            }
            if (mVarA.e(z8, i8 & 1)) {
                mVarA.Q();
                if ((i6 & 1) != 0) {
                    if (i13 != 0) {
                        eVar2 = e.INSTANCE;
                    }
                    if (i9 != 0) {
                        z7 = true;
                    }
                    if ((i7 & 16) != 0) {
                        i8 &= -57345;
                        i1VarA = j1.f13859a.a(mVarA, 6);
                    }
                    if (i11 != 0) {
                        z10 = z7;
                        i1Var3 = i1VarA;
                        mVar6 = null;
                    } else {
                        z10 = z7;
                        mVar6 = mVar3;
                        i1Var3 = i1VarA;
                    }
                } else {
                    if (i13 != 0) {
                        eVar2 = e.INSTANCE;
                    }
                    if (i9 != 0) {
                        z7 = true;
                    }
                    if ((i7 & 16) != 0) {
                        i8 &= -57345;
                        i1VarA = j1.f13859a.a(mVarA, 6);
                    }
                    if (i11 != 0) {
                        z10 = z7;
                        i1Var3 = i1VarA;
                        mVar6 = null;
                    } else {
                        z10 = z7;
                        mVar6 = mVar3;
                        i1Var3 = i1VarA;
                    }
                }
                e eVar10 = eVar2;
                mVarA.H();
                if (w.P()) {
                    w.Y(-1406741137, i8, -1, "androidx.compose.material3.Checkbox (Checkbox.kt:97)");
                }
                float fFloor7 = (float) Math.floor(((d) mVarA.l(g1.f())).T1(j1.f13859a.d()));
                i3.a aVarA7 = i3.b.a(z5);
                if (function1 != null) {
                    mVarA.s(2066152950);
                    if ((i8 & 112) == 32) {
                        z11 = true;
                    } else {
                        z11 = false;
                    }
                    z12 = z11 | ((i8 & 14) == 4);
                    objN = mVarA.N();
                    if (z12) {
                        objN = new Function0() { // from class: i1.k1
                            public final Object invoke() {
                                return p1.g(function1, z5);
                            }
                        };
                        mVarA.G(objN);
                    } else {
                        objN = new Function0() { // from class: i1.k1
                            public final Object invoke() {
                                return p1.g(function1, z5);
                            }
                        };
                        mVarA.G(objN);
                    }
                    mVarA.q();
                    function0 = (Function0) objN;
                } else {
                    mVarA.s(2066218639);
                    mVarA.q();
                    function0 = null;
                }
                mVar4 = mVarA;
                l(aVarA7, function0, new Stroke(fFloor7, 0.0f, z1.INSTANCE.c(), 0, null, 26, null), new Stroke(fFloor7, 0.0f, 0, 0, null, 30, null), eVar10, z10, i1Var3, mVar6, mVar4, (i8 << 6) & 33546240, 0);
                if (w.P()) {
                    w.X();
                }
                eVar3 = eVar10;
                z9 = z10;
                i1Var2 = i1Var3;
                mVar5 = mVar6;
            } else {
                mVar4 = mVarA;
                mVar4.n();
                eVar3 = eVar2;
                z9 = z7;
                i1Var2 = i1VarA;
                mVar5 = mVar3;
            }
            w3VarC = mVar4.C();
            if (w3VarC != null) {
                w3VarC.a(new Function2() { // from class: i1.l1
                    public final Object invoke(Object obj, Object obj2) {
                        return p1.h(z5, function1, eVar3, z9, i1Var2, mVar5, i6, i7, (m) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i8 |= 3072;
        z7 = z6;
        if ((i6 & 24576) == 0) {
            if ((i7 & 16) == 0) {
                i1VarA = i1Var;
                if (mVarA.changed(i1VarA)) {
                }
                i8 |= i14;
            } else {
                i1VarA = i1Var;
            }
            i8 |= i14;
        } else {
            i1VarA = i1Var;
        }
        i11 = i7 & 32;
        if (i11 != 0) {
            if ((196608 & i6) == 0) {
                mVar3 = mVar;
                if (mVarA.changed(mVar3)) {
                    i12 = 131072;
                } else {
                    i12 = 65536;
                }
                i8 |= i12;
            }
            if ((74899 & i8) != 74898) {
                z8 = true;
            } else {
                z8 = false;
            }
            if (mVarA.e(z8, i8 & 1)) {
                mVarA.Q();
                if ((i6 & 1) != 0) {
                    if (i13 != 0) {
                        eVar2 = e.INSTANCE;
                    }
                    if (i9 != 0) {
                        z7 = true;
                    }
                    if ((i7 & 16) != 0) {
                        i8 &= -57345;
                        i1VarA = j1.f13859a.a(mVarA, 6);
                    }
                    if (i11 != 0) {
                        z10 = z7;
                        i1Var3 = i1VarA;
                        mVar6 = null;
                    } else {
                        z10 = z7;
                        mVar6 = mVar3;
                        i1Var3 = i1VarA;
                    }
                } else {
                    if (i13 != 0) {
                        eVar2 = e.INSTANCE;
                    }
                    if (i9 != 0) {
                        z7 = true;
                    }
                    if ((i7 & 16) != 0) {
                        i8 &= -57345;
                        i1VarA = j1.f13859a.a(mVarA, 6);
                    }
                    if (i11 != 0) {
                        z10 = z7;
                        i1Var3 = i1VarA;
                        mVar6 = null;
                    } else {
                        z10 = z7;
                        mVar6 = mVar3;
                        i1Var3 = i1VarA;
                    }
                }
                e eVar11 = eVar2;
                mVarA.H();
                if (w.P()) {
                    w.Y(-1406741137, i8, -1, "androidx.compose.material3.Checkbox (Checkbox.kt:97)");
                }
                float fFloor8 = (float) Math.floor(((d) mVarA.l(g1.f())).T1(j1.f13859a.d()));
                i3.a aVarA8 = i3.b.a(z5);
                if (function1 != null) {
                    mVarA.s(2066152950);
                    if ((i8 & 112) == 32) {
                        z11 = true;
                    } else {
                        z11 = false;
                    }
                    z12 = z11 | ((i8 & 14) == 4);
                    objN = mVarA.N();
                    if (z12) {
                        objN = new Function0() { // from class: i1.k1
                            public final Object invoke() {
                                return p1.g(function1, z5);
                            }
                        };
                        mVarA.G(objN);
                    } else {
                        objN = new Function0() { // from class: i1.k1
                            public final Object invoke() {
                                return p1.g(function1, z5);
                            }
                        };
                        mVarA.G(objN);
                    }
                    mVarA.q();
                    function0 = (Function0) objN;
                } else {
                    mVarA.s(2066218639);
                    mVarA.q();
                    function0 = null;
                }
                mVar4 = mVarA;
                l(aVarA8, function0, new Stroke(fFloor8, 0.0f, z1.INSTANCE.c(), 0, null, 26, null), new Stroke(fFloor8, 0.0f, 0, 0, null, 30, null), eVar11, z10, i1Var3, mVar6, mVar4, (i8 << 6) & 33546240, 0);
                if (w.P()) {
                    w.X();
                }
                eVar3 = eVar11;
                z9 = z10;
                i1Var2 = i1Var3;
                mVar5 = mVar6;
            } else {
                mVar4 = mVarA;
                mVar4.n();
                eVar3 = eVar2;
                z9 = z7;
                i1Var2 = i1VarA;
                mVar5 = mVar3;
            }
            w3VarC = mVar4.C();
            if (w3VarC != null) {
                w3VarC.a(new Function2() { // from class: i1.l1
                    public final Object invoke(Object obj, Object obj2) {
                        return p1.h(z5, function1, eVar3, z9, i1Var2, mVar5, i6, i7, (m) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i8 |= 196608;
        mVar3 = mVar;
        if ((74899 & i8) != 74898) {
            z8 = true;
        } else {
            z8 = false;
        }
        if (mVarA.e(z8, i8 & 1)) {
            mVarA.Q();
            if ((i6 & 1) != 0) {
                if (i13 != 0) {
                    eVar2 = e.INSTANCE;
                }
                if (i9 != 0) {
                    z7 = true;
                }
                if ((i7 & 16) != 0) {
                    i8 &= -57345;
                    i1VarA = j1.f13859a.a(mVarA, 6);
                }
                if (i11 != 0) {
                    z10 = z7;
                    i1Var3 = i1VarA;
                    mVar6 = null;
                } else {
                    z10 = z7;
                    mVar6 = mVar3;
                    i1Var3 = i1VarA;
                }
            } else {
                if (i13 != 0) {
                    eVar2 = e.INSTANCE;
                }
                if (i9 != 0) {
                    z7 = true;
                }
                if ((i7 & 16) != 0) {
                    i8 &= -57345;
                    i1VarA = j1.f13859a.a(mVarA, 6);
                }
                if (i11 != 0) {
                    z10 = z7;
                    i1Var3 = i1VarA;
                    mVar6 = null;
                } else {
                    z10 = z7;
                    mVar6 = mVar3;
                    i1Var3 = i1VarA;
                }
            }
            e eVar12 = eVar2;
            mVarA.H();
            if (w.P()) {
                w.Y(-1406741137, i8, -1, "androidx.compose.material3.Checkbox (Checkbox.kt:97)");
            }
            float fFloor9 = (float) Math.floor(((d) mVarA.l(g1.f())).T1(j1.f13859a.d()));
            i3.a aVarA9 = i3.b.a(z5);
            if (function1 != null) {
                mVarA.s(2066152950);
                if ((i8 & 112) == 32) {
                    z11 = true;
                } else {
                    z11 = false;
                }
                z12 = z11 | ((i8 & 14) == 4);
                objN = mVarA.N();
                if (z12) {
                    objN = new Function0() { // from class: i1.k1
                        public final Object invoke() {
                            return p1.g(function1, z5);
                        }
                    };
                    mVarA.G(objN);
                } else {
                    objN = new Function0() { // from class: i1.k1
                        public final Object invoke() {
                            return p1.g(function1, z5);
                        }
                    };
                    mVarA.G(objN);
                }
                mVarA.q();
                function0 = (Function0) objN;
            } else {
                mVarA.s(2066218639);
                mVarA.q();
                function0 = null;
            }
            mVar4 = mVarA;
            l(aVarA9, function0, new Stroke(fFloor9, 0.0f, z1.INSTANCE.c(), 0, null, 26, null), new Stroke(fFloor9, 0.0f, 0, 0, null, 30, null), eVar12, z10, i1Var3, mVar6, mVar4, (i8 << 6) & 33546240, 0);
            if (w.P()) {
                w.X();
            }
            eVar3 = eVar12;
            z9 = z10;
            i1Var2 = i1Var3;
            mVar5 = mVar6;
        } else {
            mVar4 = mVarA;
            mVar4.n();
            eVar3 = eVar2;
            z9 = z7;
            i1Var2 = i1VarA;
            mVar5 = mVar3;
        }
        w3VarC = mVar4.C();
        if (w3VarC != null) {
            w3VarC.a(new Function2() { // from class: i1.l1
                public final Object invoke(Object obj, Object obj2) {
                    return p1.h(z5, function1, eVar3, z9, i1Var2, mVar5, i6, i7, (m) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit g(Function1 function1, boolean z5) {
        function1.invoke(Boolean.valueOf(!z5));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final Unit h(boolean z5, Function1 function1, e eVar, boolean z6, i1 i1Var, f0.m mVar, int i6, int i7, m mVar2, int i8) throws NoWhenBranchMatchedException {
        f(z5, function1, eVar, z6, i1Var, mVar, mVar2, b3.a(i6 | 1), i7);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    private static final void i(final boolean z5, final i3.a aVar, final e eVar, final i1 i1Var, final Stroke stroke, final Stroke stroke2, m mVar, final int i6) throws NoWhenBranchMatchedException {
        int i7;
        m mVar2;
        float f6;
        float f7;
        float f8;
        m mVarA = mVar.A(-891330208);
        if ((i6 & 6) == 0) {
            i7 = (mVarA.t(z5) ? 4 : 2) | i6;
        } else {
            i7 = i6;
        }
        if ((i6 & 48) == 0) {
            i7 |= mVarA.w(aVar.ordinal()) ? 32 : 16;
        }
        if ((i6 & 384) == 0) {
            i7 |= mVarA.changed(eVar) ? 256 : 128;
        }
        if ((i6 & 3072) == 0) {
            i7 |= mVarA.changed(i1Var) ? 2048 : 1024;
        }
        if ((i6 & 24576) == 0) {
            i7 |= mVarA.P(stroke) ? 16384 : 8192;
        }
        if ((196608 & i6) == 0) {
            i7 |= mVarA.P(stroke2) ? 131072 : 65536;
        }
        if (mVarA.e((74899 & i7) != 74898, i7 & 1)) {
            if (w.P()) {
                w.Y(-891330208, i7, -1, "androidx.compose.material3.CheckboxImpl (Checkbox.kt:401)");
            }
            int i8 = i7 >> 3;
            int i9 = i8 & 14;
            i2 i2VarZ = t2.z(aVar, null, mVarA, i9, 2);
            h0 h0VarB = s9.b(b0.DefaultSpatial, mVarA, 6);
            b bVar = new b(h0VarB);
            FloatCompanionObject floatCompanionObject = FloatCompanionObject.INSTANCE;
            w2<Float, o> w2VarO = q3.O(floatCompanionObject);
            i3.a aVar2 = (i3.a) i2VarZ.p();
            mVarA.s(-768316570);
            int i10 = i7;
            if (w.P()) {
                w.Y(-768316570, 0, -1, "androidx.compose.material3.CheckboxImpl.<anonymous> (Checkbox.kt:415)");
            }
            int[] iArr = c.f14500a;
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
            if (w.P()) {
                w.X();
            }
            mVarA.q();
            Float fValueOf = Float.valueOf(f6);
            i3.a aVar3 = (i3.a) i2VarZ.w();
            mVarA.s(-768316570);
            if (w.P()) {
                w.Y(-768316570, 0, -1, "androidx.compose.material3.CheckboxImpl.<anonymous> (Checkbox.kt:415)");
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
            if (w.P()) {
                w.X();
            }
            mVarA.q();
            final v4 v4VarT = t2.t(i2VarZ, fValueOf, Float.valueOf(f7), (h0) bVar.invoke(i2VarZ.u(), mVarA, 0), w2VarO, "FloatAnimation", mVarA, 0);
            a aVar4 = new a(h0VarB);
            w2<Float, o> w2VarO2 = q3.O(floatCompanionObject);
            i3.a aVar5 = (i3.a) i2VarZ.p();
            mVarA.s(1840054703);
            if (w.P()) {
                w.Y(1840054703, 0, -1, "androidx.compose.material3.CheckboxImpl.<anonymous> (Checkbox.kt:433)");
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
            if (w.P()) {
                w.X();
            }
            mVarA.q();
            Float fValueOf2 = Float.valueOf(f8);
            i3.a aVar6 = (i3.a) i2VarZ.w();
            mVarA.s(1840054703);
            if (w.P()) {
                w.Y(1840054703, 0, -1, "androidx.compose.material3.CheckboxImpl.<anonymous> (Checkbox.kt:433)");
            }
            int i14 = iArr[aVar6.ordinal()];
            if (i14 != 1 && i14 != 2) {
                if (i14 != 3) {
                    throw new NoWhenBranchMatchedException();
                }
                f9 = 1.0f;
            }
            if (w.P()) {
                w.X();
            }
            mVarA.q();
            final v4 v4VarT2 = t2.t(i2VarZ, fValueOf2, Float.valueOf(f9), (h0) aVar4.invoke(i2VarZ.u(), mVarA, 0), w2VarO2, "FloatAnimation", mVarA, 0);
            mVar2 = mVarA;
            Object objN = mVar2.N();
            m.Companion companion = m.INSTANCE;
            if (objN == companion.a()) {
                Object h1Var = new h1(null, null, null, 7, null);
                mVar2.G(h1Var);
                objN = h1Var;
            }
            final h1 h1Var2 = (h1) objN;
            final v4<i0> v4VarC = i1Var.c(aVar, mVar2, i9 | ((i10 >> 6) & 112));
            int i15 = (i10 & 126) | (i8 & 896);
            final v4<i0> v4VarB = i1Var.b(z5, aVar, mVar2, i15);
            final v4<i0> v4VarA = i1Var.a(z5, aVar, mVar2, i15);
            e eVarM = i3.m(i3.C(eVar, b2.e.INSTANCE.e(), false, 2, null), f14496b);
            boolean zChanged = mVar2.changed(v4VarB) | mVar2.changed(v4VarA) | mVar2.P(stroke2) | mVar2.changed(v4VarC) | mVar2.changed(v4VarT) | mVar2.changed(v4VarT2) | mVar2.P(stroke);
            Object objN2 = mVar2.N();
            if (zChanged || objN2 == companion.a()) {
                Object obj = new Function1() { // from class: i1.n1
                    public final Object invoke(Object obj2) {
                        return p1.j(v4VarB, v4VarA, stroke2, v4VarC, v4VarT, v4VarT2, stroke, h1Var2, (f) obj2);
                    }
                };
                mVar2.G(obj);
                objN2 = obj;
            }
            androidx.compose.foundation.w.b(eVarM, (Function1) objN2, mVar2, 0);
            if (w.P()) {
                w.X();
            }
        } else {
            mVar2 = mVarA;
            mVar2.n();
        }
        w3 w3VarC = mVar2.C();
        if (w3VarC != null) {
            w3VarC.a(new Function2() { // from class: i1.o1
                public final Object invoke(Object obj2, Object obj3) {
                    return p1.k(z5, aVar, eVar, i1Var, stroke, stroke2, i6, (m) obj2, ((Integer) obj3).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit j(v4 v4Var, v4 v4Var2, Stroke stroke, v4 v4Var3, v4 v4Var4, v4 v4Var5, Stroke stroke2, h1 h1Var, f fVar) {
        n(fVar, ((i0) v4Var.getValue()).getValue(), ((i0) v4Var2.getValue()).getValue(), fVar.T1(f14497c), stroke);
        o(fVar, ((i0) v4Var3.getValue()).getValue(), ((Number) v4Var4.getValue()).floatValue(), ((Number) v4Var5.getValue()).floatValue(), stroke2, h1Var);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final Unit k(boolean z5, i3.a aVar, e eVar, i1 i1Var, Stroke stroke, Stroke stroke2, int i6, m mVar, int i7) throws NoWhenBranchMatchedException {
        i(z5, aVar, eVar, i1Var, stroke, stroke2, mVar, b3.a(i6 | 1));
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
    public static final void l(@NotNull final i3.a aVar, @Nullable final Function0<Unit> function0, @NotNull final Stroke stroke, @NotNull final Stroke stroke2, @Nullable e eVar, boolean z5, @Nullable i1 i1Var, @Nullable f0.m mVar, @Nullable m mVar2, final int i6, final int i7) throws NoWhenBranchMatchedException {
        int i8;
        Stroke stroke3;
        e eVar2;
        int i9;
        boolean z6;
        int i10;
        i1 i1VarA;
        int i11;
        f0.m mVar3;
        int i12;
        boolean z7;
        final e eVar3;
        final boolean z8;
        final i1 i1Var2;
        final f0.m mVar4;
        w3 w3VarC;
        e eVar4;
        e eVar5;
        e eVarD;
        e eVarH;
        m mVarA = mVar2.A(-406243761);
        if ((i7 & 1) != 0) {
            i8 = i6 | 6;
        } else if ((i6 & 6) == 0) {
            i8 = (mVarA.w(aVar.ordinal()) ? 4 : 2) | i6;
        } else {
            i8 = i6;
        }
        if ((i7 & 2) != 0) {
            i8 |= 48;
        } else if ((i6 & 48) == 0) {
            i8 |= mVarA.P(function0) ? 32 : 16;
        }
        if ((i7 & 4) != 0) {
            i8 |= 384;
        } else if ((i6 & 384) == 0) {
            i8 |= mVarA.P(stroke) ? 256 : 128;
        }
        if ((i7 & 8) != 0) {
            i8 |= 3072;
            stroke3 = stroke2;
        } else {
            stroke3 = stroke2;
            if ((i6 & 3072) == 0) {
                i8 |= mVarA.P(stroke3) ? 2048 : 1024;
            }
        }
        int i13 = i7 & 16;
        if (i13 == 0) {
            if ((i6 & 24576) == 0) {
                eVar2 = eVar;
                i8 |= mVarA.changed(eVar2) ? 16384 : 8192;
            }
            i9 = i7 & 32;
            if (i9 != 0) {
                if ((196608 & i6) == 0) {
                    z6 = z5;
                    if (mVarA.t(z6)) {
                        i10 = 131072;
                    } else {
                        i10 = 65536;
                    }
                    i8 |= i10;
                }
                if ((1572864 & i6) == 0) {
                    if ((i7 & 64) == 0) {
                        i1VarA = i1Var;
                        int i14 = mVarA.changed(i1VarA) ? 1048576 : 524288;
                        i8 |= i14;
                    } else {
                        i1VarA = i1Var;
                    }
                    i8 |= i14;
                } else {
                    i1VarA = i1Var;
                }
                i11 = i7 & 128;
                if (i11 != 0) {
                    if ((12582912 & i6) == 0) {
                        mVar3 = mVar;
                        if (mVarA.changed(mVar3)) {
                            i12 = 8388608;
                        } else {
                            i12 = 4194304;
                        }
                        i8 |= i12;
                    }
                    if ((i8 & 4793491) != 4793490) {
                        z7 = true;
                    } else {
                        z7 = false;
                    }
                    if (mVarA.e(z7, i8 & 1)) {
                        mVarA.Q();
                        if ((i6 & 1) != 0 || mVarA.p()) {
                            if (i13 != 0) {
                                eVar4 = e.INSTANCE;
                            } else {
                                eVar4 = eVar2;
                            }
                            if (i9 != 0) {
                                z6 = true;
                            }
                            if ((i7 & 64) != 0) {
                                i8 &= -3670017;
                                i1VarA = j1.f13859a.a(mVarA, 6);
                            }
                            if (i11 != 0) {
                                mVar3 = null;
                            } else {
                                mVar3 = mVar3;
                            }
                            eVar5 = eVar4;
                        } else {
                            mVarA.n();
                            if ((i7 & 64) != 0) {
                                i8 &= -3670017;
                            }
                            i8 = i8;
                            z6 = z6;
                            mVar3 = mVar3;
                            eVar5 = eVar2;
                        }
                        mVarA.H();
                        if (w.P()) {
                            w.Y(-406243761, i8, -1, "androidx.compose.material3.TriStateCheckbox (Checkbox.kt:275)");
                        }
                        if (function0 != null) {
                            boolean z9 = z6;
                            eVarD = androidx.compose.foundation.selection.c.d(e.INSTANCE, aVar, mVar3, bb.e(false, h.h(j.f18439a.d() / 2), 0L, 4, null), z9, p002g3.j.j(p002g3.j.INSTANCE.c()), function0);
                            z6 = z9;
                        } else {
                            eVarD = e.INSTANCE;
                        }
                        if (function0 != null) {
                            eVarH = w7.h(e.INSTANCE);
                        } else {
                            eVarH = e.INSTANCE;
                        }
                        e eVarN = p2.n(eVar5.then(eVarH).then(eVarD), f14495a);
                        int i15 = i8 << 6;
                        i1 i1Var3 = i1VarA;
                        i(z6, aVar, eVarN, i1Var3, stroke, stroke3, mVarA, ((i8 >> 15) & 14) | ((i8 << 3) & 112) | ((i8 >> 9) & 7168) | (57344 & i15) | (i15 & 458752));
                        if (w.P()) {
                            w.X();
                        }
                        z8 = z6;
                        eVar3 = eVar5;
                        i1Var2 = i1Var3;
                    } else {
                        mVarA.n();
                        eVar3 = eVar2;
                        z8 = z6;
                        i1Var2 = i1VarA;
                    }
                    mVar4 = mVar3;
                    w3VarC = mVarA.C();
                    if (w3VarC != null) {
                        w3VarC.a(new Function2() { // from class: i1.m1
                            public final Object invoke(Object obj, Object obj2) {
                                return p1.m(aVar, function0, stroke, stroke2, eVar3, z8, i1Var2, mVar4, i6, i7, (m) obj, ((Integer) obj2).intValue());
                            }
                        });
                    }
                }
                i8 |= 12582912;
                mVar3 = mVar;
                if ((i8 & 4793491) != 4793490) {
                    z7 = true;
                } else {
                    z7 = false;
                }
                if (mVarA.e(z7, i8 & 1)) {
                    mVarA.Q();
                    if ((i6 & 1) != 0) {
                        if (i13 != 0) {
                            eVar4 = e.INSTANCE;
                        } else {
                            eVar4 = eVar2;
                        }
                        if (i9 != 0) {
                            z6 = true;
                        }
                        if ((i7 & 64) != 0) {
                            i8 &= -3670017;
                            i1VarA = j1.f13859a.a(mVarA, 6);
                        }
                        if (i11 != 0) {
                            mVar3 = null;
                        } else {
                            mVar3 = mVar3;
                        }
                        eVar5 = eVar4;
                    } else {
                        if (i13 != 0) {
                            eVar4 = e.INSTANCE;
                        } else {
                            eVar4 = eVar2;
                        }
                        if (i9 != 0) {
                            z6 = true;
                        }
                        if ((i7 & 64) != 0) {
                            i8 &= -3670017;
                            i1VarA = j1.f13859a.a(mVarA, 6);
                        }
                        if (i11 != 0) {
                            mVar3 = null;
                        } else {
                            mVar3 = mVar3;
                        }
                        eVar5 = eVar4;
                    }
                    mVarA.H();
                    if (w.P()) {
                        w.Y(-406243761, i8, -1, "androidx.compose.material3.TriStateCheckbox (Checkbox.kt:275)");
                    }
                    if (function0 != null) {
                        boolean z10 = z6;
                        eVarD = androidx.compose.foundation.selection.c.d(e.INSTANCE, aVar, mVar3, bb.e(false, h.h(j.f18439a.d() / 2), 0L, 4, null), z10, p002g3.j.j(p002g3.j.INSTANCE.c()), function0);
                        z6 = z10;
                    } else {
                        eVarD = e.INSTANCE;
                    }
                    if (function0 != null) {
                        eVarH = w7.h(e.INSTANCE);
                    } else {
                        eVarH = e.INSTANCE;
                    }
                    e eVarN2 = p2.n(eVar5.then(eVarH).then(eVarD), f14495a);
                    int i16 = i8 << 6;
                    i1 i1Var4 = i1VarA;
                    i(z6, aVar, eVarN2, i1Var4, stroke, stroke3, mVarA, ((i8 >> 15) & 14) | ((i8 << 3) & 112) | ((i8 >> 9) & 7168) | (57344 & i16) | (i16 & 458752));
                    if (w.P()) {
                        w.X();
                    }
                    z8 = z6;
                    eVar3 = eVar5;
                    i1Var2 = i1Var4;
                } else {
                    mVarA.n();
                    eVar3 = eVar2;
                    z8 = z6;
                    i1Var2 = i1VarA;
                }
                mVar4 = mVar3;
                w3VarC = mVarA.C();
                if (w3VarC != null) {
                    w3VarC.a(new Function2() { // from class: i1.m1
                        public final Object invoke(Object obj, Object obj2) {
                            return p1.m(aVar, function0, stroke, stroke2, eVar3, z8, i1Var2, mVar4, i6, i7, (m) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i8 |= 196608;
            z6 = z5;
            if ((1572864 & i6) == 0) {
                if ((i7 & 64) == 0) {
                    i1VarA = i1Var;
                    if (mVarA.changed(i1VarA)) {
                    }
                    i8 |= i14;
                } else {
                    i1VarA = i1Var;
                }
                i8 |= i14;
            } else {
                i1VarA = i1Var;
            }
            i11 = i7 & 128;
            if (i11 != 0) {
                if ((12582912 & i6) == 0) {
                    mVar3 = mVar;
                    if (mVarA.changed(mVar3)) {
                        i12 = 8388608;
                    } else {
                        i12 = 4194304;
                    }
                    i8 |= i12;
                }
                if ((i8 & 4793491) != 4793490) {
                    z7 = true;
                } else {
                    z7 = false;
                }
                if (mVarA.e(z7, i8 & 1)) {
                    mVarA.Q();
                    if ((i6 & 1) != 0) {
                        if (i13 != 0) {
                            eVar4 = e.INSTANCE;
                        } else {
                            eVar4 = eVar2;
                        }
                        if (i9 != 0) {
                            z6 = true;
                        }
                        if ((i7 & 64) != 0) {
                            i8 &= -3670017;
                            i1VarA = j1.f13859a.a(mVarA, 6);
                        }
                        if (i11 != 0) {
                            mVar3 = null;
                        } else {
                            mVar3 = mVar3;
                        }
                        eVar5 = eVar4;
                    } else {
                        if (i13 != 0) {
                            eVar4 = e.INSTANCE;
                        } else {
                            eVar4 = eVar2;
                        }
                        if (i9 != 0) {
                            z6 = true;
                        }
                        if ((i7 & 64) != 0) {
                            i8 &= -3670017;
                            i1VarA = j1.f13859a.a(mVarA, 6);
                        }
                        if (i11 != 0) {
                            mVar3 = null;
                        } else {
                            mVar3 = mVar3;
                        }
                        eVar5 = eVar4;
                    }
                    mVarA.H();
                    if (w.P()) {
                        w.Y(-406243761, i8, -1, "androidx.compose.material3.TriStateCheckbox (Checkbox.kt:275)");
                    }
                    if (function0 != null) {
                        boolean z11 = z6;
                        eVarD = androidx.compose.foundation.selection.c.d(e.INSTANCE, aVar, mVar3, bb.e(false, h.h(j.f18439a.d() / 2), 0L, 4, null), z11, p002g3.j.j(p002g3.j.INSTANCE.c()), function0);
                        z6 = z11;
                    } else {
                        eVarD = e.INSTANCE;
                    }
                    if (function0 != null) {
                        eVarH = w7.h(e.INSTANCE);
                    } else {
                        eVarH = e.INSTANCE;
                    }
                    e eVarN3 = p2.n(eVar5.then(eVarH).then(eVarD), f14495a);
                    int i17 = i8 << 6;
                    i1 i1Var5 = i1VarA;
                    i(z6, aVar, eVarN3, i1Var5, stroke, stroke3, mVarA, ((i8 >> 15) & 14) | ((i8 << 3) & 112) | ((i8 >> 9) & 7168) | (57344 & i17) | (i17 & 458752));
                    if (w.P()) {
                        w.X();
                    }
                    z8 = z6;
                    eVar3 = eVar5;
                    i1Var2 = i1Var5;
                } else {
                    mVarA.n();
                    eVar3 = eVar2;
                    z8 = z6;
                    i1Var2 = i1VarA;
                }
                mVar4 = mVar3;
                w3VarC = mVarA.C();
                if (w3VarC != null) {
                    w3VarC.a(new Function2() { // from class: i1.m1
                        public final Object invoke(Object obj, Object obj2) {
                            return p1.m(aVar, function0, stroke, stroke2, eVar3, z8, i1Var2, mVar4, i6, i7, (m) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i8 |= 12582912;
            mVar3 = mVar;
            if ((i8 & 4793491) != 4793490) {
                z7 = true;
            } else {
                z7 = false;
            }
            if (mVarA.e(z7, i8 & 1)) {
                mVarA.Q();
                if ((i6 & 1) != 0) {
                    if (i13 != 0) {
                        eVar4 = e.INSTANCE;
                    } else {
                        eVar4 = eVar2;
                    }
                    if (i9 != 0) {
                        z6 = true;
                    }
                    if ((i7 & 64) != 0) {
                        i8 &= -3670017;
                        i1VarA = j1.f13859a.a(mVarA, 6);
                    }
                    if (i11 != 0) {
                        mVar3 = null;
                    } else {
                        mVar3 = mVar3;
                    }
                    eVar5 = eVar4;
                } else {
                    if (i13 != 0) {
                        eVar4 = e.INSTANCE;
                    } else {
                        eVar4 = eVar2;
                    }
                    if (i9 != 0) {
                        z6 = true;
                    }
                    if ((i7 & 64) != 0) {
                        i8 &= -3670017;
                        i1VarA = j1.f13859a.a(mVarA, 6);
                    }
                    if (i11 != 0) {
                        mVar3 = null;
                    } else {
                        mVar3 = mVar3;
                    }
                    eVar5 = eVar4;
                }
                mVarA.H();
                if (w.P()) {
                    w.Y(-406243761, i8, -1, "androidx.compose.material3.TriStateCheckbox (Checkbox.kt:275)");
                }
                if (function0 != null) {
                    boolean z12 = z6;
                    eVarD = androidx.compose.foundation.selection.c.d(e.INSTANCE, aVar, mVar3, bb.e(false, h.h(j.f18439a.d() / 2), 0L, 4, null), z12, p002g3.j.j(p002g3.j.INSTANCE.c()), function0);
                    z6 = z12;
                } else {
                    eVarD = e.INSTANCE;
                }
                if (function0 != null) {
                    eVarH = w7.h(e.INSTANCE);
                } else {
                    eVarH = e.INSTANCE;
                }
                e eVarN4 = p2.n(eVar5.then(eVarH).then(eVarD), f14495a);
                int i18 = i8 << 6;
                i1 i1Var6 = i1VarA;
                i(z6, aVar, eVarN4, i1Var6, stroke, stroke3, mVarA, ((i8 >> 15) & 14) | ((i8 << 3) & 112) | ((i8 >> 9) & 7168) | (57344 & i18) | (i18 & 458752));
                if (w.P()) {
                    w.X();
                }
                z8 = z6;
                eVar3 = eVar5;
                i1Var2 = i1Var6;
            } else {
                mVarA.n();
                eVar3 = eVar2;
                z8 = z6;
                i1Var2 = i1VarA;
            }
            mVar4 = mVar3;
            w3VarC = mVarA.C();
            if (w3VarC != null) {
                w3VarC.a(new Function2() { // from class: i1.m1
                    public final Object invoke(Object obj, Object obj2) {
                        return p1.m(aVar, function0, stroke, stroke2, eVar3, z8, i1Var2, mVar4, i6, i7, (m) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i8 |= 24576;
        eVar2 = eVar;
        i9 = i7 & 32;
        if (i9 != 0) {
            if ((196608 & i6) == 0) {
                z6 = z5;
                if (mVarA.t(z6)) {
                    i10 = 131072;
                } else {
                    i10 = 65536;
                }
                i8 |= i10;
            }
            if ((1572864 & i6) == 0) {
                if ((i7 & 64) == 0) {
                    i1VarA = i1Var;
                    if (mVarA.changed(i1VarA)) {
                    }
                    i8 |= i14;
                } else {
                    i1VarA = i1Var;
                }
                i8 |= i14;
            } else {
                i1VarA = i1Var;
            }
            i11 = i7 & 128;
            if (i11 != 0) {
                if ((12582912 & i6) == 0) {
                    mVar3 = mVar;
                    if (mVarA.changed(mVar3)) {
                        i12 = 8388608;
                    } else {
                        i12 = 4194304;
                    }
                    i8 |= i12;
                }
                if ((i8 & 4793491) != 4793490) {
                    z7 = true;
                } else {
                    z7 = false;
                }
                if (mVarA.e(z7, i8 & 1)) {
                    mVarA.Q();
                    if ((i6 & 1) != 0) {
                        if (i13 != 0) {
                            eVar4 = e.INSTANCE;
                        } else {
                            eVar4 = eVar2;
                        }
                        if (i9 != 0) {
                            z6 = true;
                        }
                        if ((i7 & 64) != 0) {
                            i8 &= -3670017;
                            i1VarA = j1.f13859a.a(mVarA, 6);
                        }
                        if (i11 != 0) {
                            mVar3 = null;
                        } else {
                            mVar3 = mVar3;
                        }
                        eVar5 = eVar4;
                    } else {
                        if (i13 != 0) {
                            eVar4 = e.INSTANCE;
                        } else {
                            eVar4 = eVar2;
                        }
                        if (i9 != 0) {
                            z6 = true;
                        }
                        if ((i7 & 64) != 0) {
                            i8 &= -3670017;
                            i1VarA = j1.f13859a.a(mVarA, 6);
                        }
                        if (i11 != 0) {
                            mVar3 = null;
                        } else {
                            mVar3 = mVar3;
                        }
                        eVar5 = eVar4;
                    }
                    mVarA.H();
                    if (w.P()) {
                        w.Y(-406243761, i8, -1, "androidx.compose.material3.TriStateCheckbox (Checkbox.kt:275)");
                    }
                    if (function0 != null) {
                        boolean z13 = z6;
                        eVarD = androidx.compose.foundation.selection.c.d(e.INSTANCE, aVar, mVar3, bb.e(false, h.h(j.f18439a.d() / 2), 0L, 4, null), z13, p002g3.j.j(p002g3.j.INSTANCE.c()), function0);
                        z6 = z13;
                    } else {
                        eVarD = e.INSTANCE;
                    }
                    if (function0 != null) {
                        eVarH = w7.h(e.INSTANCE);
                    } else {
                        eVarH = e.INSTANCE;
                    }
                    e eVarN5 = p2.n(eVar5.then(eVarH).then(eVarD), f14495a);
                    int i19 = i8 << 6;
                    i1 i1Var7 = i1VarA;
                    i(z6, aVar, eVarN5, i1Var7, stroke, stroke3, mVarA, ((i8 >> 15) & 14) | ((i8 << 3) & 112) | ((i8 >> 9) & 7168) | (57344 & i19) | (i19 & 458752));
                    if (w.P()) {
                        w.X();
                    }
                    z8 = z6;
                    eVar3 = eVar5;
                    i1Var2 = i1Var7;
                } else {
                    mVarA.n();
                    eVar3 = eVar2;
                    z8 = z6;
                    i1Var2 = i1VarA;
                }
                mVar4 = mVar3;
                w3VarC = mVarA.C();
                if (w3VarC != null) {
                    w3VarC.a(new Function2() { // from class: i1.m1
                        public final Object invoke(Object obj, Object obj2) {
                            return p1.m(aVar, function0, stroke, stroke2, eVar3, z8, i1Var2, mVar4, i6, i7, (m) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i8 |= 12582912;
            mVar3 = mVar;
            if ((i8 & 4793491) != 4793490) {
                z7 = true;
            } else {
                z7 = false;
            }
            if (mVarA.e(z7, i8 & 1)) {
                mVarA.Q();
                if ((i6 & 1) != 0) {
                    if (i13 != 0) {
                        eVar4 = e.INSTANCE;
                    } else {
                        eVar4 = eVar2;
                    }
                    if (i9 != 0) {
                        z6 = true;
                    }
                    if ((i7 & 64) != 0) {
                        i8 &= -3670017;
                        i1VarA = j1.f13859a.a(mVarA, 6);
                    }
                    if (i11 != 0) {
                        mVar3 = null;
                    } else {
                        mVar3 = mVar3;
                    }
                    eVar5 = eVar4;
                } else {
                    if (i13 != 0) {
                        eVar4 = e.INSTANCE;
                    } else {
                        eVar4 = eVar2;
                    }
                    if (i9 != 0) {
                        z6 = true;
                    }
                    if ((i7 & 64) != 0) {
                        i8 &= -3670017;
                        i1VarA = j1.f13859a.a(mVarA, 6);
                    }
                    if (i11 != 0) {
                        mVar3 = null;
                    } else {
                        mVar3 = mVar3;
                    }
                    eVar5 = eVar4;
                }
                mVarA.H();
                if (w.P()) {
                    w.Y(-406243761, i8, -1, "androidx.compose.material3.TriStateCheckbox (Checkbox.kt:275)");
                }
                if (function0 != null) {
                    boolean z14 = z6;
                    eVarD = androidx.compose.foundation.selection.c.d(e.INSTANCE, aVar, mVar3, bb.e(false, h.h(j.f18439a.d() / 2), 0L, 4, null), z14, p002g3.j.j(p002g3.j.INSTANCE.c()), function0);
                    z6 = z14;
                } else {
                    eVarD = e.INSTANCE;
                }
                if (function0 != null) {
                    eVarH = w7.h(e.INSTANCE);
                } else {
                    eVarH = e.INSTANCE;
                }
                e eVarN6 = p2.n(eVar5.then(eVarH).then(eVarD), f14495a);
                int i110 = i8 << 6;
                i1 i1Var8 = i1VarA;
                i(z6, aVar, eVarN6, i1Var8, stroke, stroke3, mVarA, ((i8 >> 15) & 14) | ((i8 << 3) & 112) | ((i8 >> 9) & 7168) | (57344 & i110) | (i110 & 458752));
                if (w.P()) {
                    w.X();
                }
                z8 = z6;
                eVar3 = eVar5;
                i1Var2 = i1Var8;
            } else {
                mVarA.n();
                eVar3 = eVar2;
                z8 = z6;
                i1Var2 = i1VarA;
            }
            mVar4 = mVar3;
            w3VarC = mVarA.C();
            if (w3VarC != null) {
                w3VarC.a(new Function2() { // from class: i1.m1
                    public final Object invoke(Object obj, Object obj2) {
                        return p1.m(aVar, function0, stroke, stroke2, eVar3, z8, i1Var2, mVar4, i6, i7, (m) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i8 |= 196608;
        z6 = z5;
        if ((1572864 & i6) == 0) {
            if ((i7 & 64) == 0) {
                i1VarA = i1Var;
                if (mVarA.changed(i1VarA)) {
                }
                i8 |= i14;
            } else {
                i1VarA = i1Var;
            }
            i8 |= i14;
        } else {
            i1VarA = i1Var;
        }
        i11 = i7 & 128;
        if (i11 != 0) {
            if ((12582912 & i6) == 0) {
                mVar3 = mVar;
                if (mVarA.changed(mVar3)) {
                    i12 = 8388608;
                } else {
                    i12 = 4194304;
                }
                i8 |= i12;
            }
            if ((i8 & 4793491) != 4793490) {
                z7 = true;
            } else {
                z7 = false;
            }
            if (mVarA.e(z7, i8 & 1)) {
                mVarA.Q();
                if ((i6 & 1) != 0) {
                    if (i13 != 0) {
                        eVar4 = e.INSTANCE;
                    } else {
                        eVar4 = eVar2;
                    }
                    if (i9 != 0) {
                        z6 = true;
                    }
                    if ((i7 & 64) != 0) {
                        i8 &= -3670017;
                        i1VarA = j1.f13859a.a(mVarA, 6);
                    }
                    if (i11 != 0) {
                        mVar3 = null;
                    } else {
                        mVar3 = mVar3;
                    }
                    eVar5 = eVar4;
                } else {
                    if (i13 != 0) {
                        eVar4 = e.INSTANCE;
                    } else {
                        eVar4 = eVar2;
                    }
                    if (i9 != 0) {
                        z6 = true;
                    }
                    if ((i7 & 64) != 0) {
                        i8 &= -3670017;
                        i1VarA = j1.f13859a.a(mVarA, 6);
                    }
                    if (i11 != 0) {
                        mVar3 = null;
                    } else {
                        mVar3 = mVar3;
                    }
                    eVar5 = eVar4;
                }
                mVarA.H();
                if (w.P()) {
                    w.Y(-406243761, i8, -1, "androidx.compose.material3.TriStateCheckbox (Checkbox.kt:275)");
                }
                if (function0 != null) {
                    boolean z15 = z6;
                    eVarD = androidx.compose.foundation.selection.c.d(e.INSTANCE, aVar, mVar3, bb.e(false, h.h(j.f18439a.d() / 2), 0L, 4, null), z15, p002g3.j.j(p002g3.j.INSTANCE.c()), function0);
                    z6 = z15;
                } else {
                    eVarD = e.INSTANCE;
                }
                if (function0 != null) {
                    eVarH = w7.h(e.INSTANCE);
                } else {
                    eVarH = e.INSTANCE;
                }
                e eVarN7 = p2.n(eVar5.then(eVarH).then(eVarD), f14495a);
                int i111 = i8 << 6;
                i1 i1Var9 = i1VarA;
                i(z6, aVar, eVarN7, i1Var9, stroke, stroke3, mVarA, ((i8 >> 15) & 14) | ((i8 << 3) & 112) | ((i8 >> 9) & 7168) | (57344 & i111) | (i111 & 458752));
                if (w.P()) {
                    w.X();
                }
                z8 = z6;
                eVar3 = eVar5;
                i1Var2 = i1Var9;
            } else {
                mVarA.n();
                eVar3 = eVar2;
                z8 = z6;
                i1Var2 = i1VarA;
            }
            mVar4 = mVar3;
            w3VarC = mVarA.C();
            if (w3VarC != null) {
                w3VarC.a(new Function2() { // from class: i1.m1
                    public final Object invoke(Object obj, Object obj2) {
                        return p1.m(aVar, function0, stroke, stroke2, eVar3, z8, i1Var2, mVar4, i6, i7, (m) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i8 |= 12582912;
        mVar3 = mVar;
        if ((i8 & 4793491) != 4793490) {
            z7 = true;
        } else {
            z7 = false;
        }
        if (mVarA.e(z7, i8 & 1)) {
            mVarA.Q();
            if ((i6 & 1) != 0) {
                if (i13 != 0) {
                    eVar4 = e.INSTANCE;
                } else {
                    eVar4 = eVar2;
                }
                if (i9 != 0) {
                    z6 = true;
                }
                if ((i7 & 64) != 0) {
                    i8 &= -3670017;
                    i1VarA = j1.f13859a.a(mVarA, 6);
                }
                if (i11 != 0) {
                    mVar3 = null;
                } else {
                    mVar3 = mVar3;
                }
                eVar5 = eVar4;
            } else {
                if (i13 != 0) {
                    eVar4 = e.INSTANCE;
                } else {
                    eVar4 = eVar2;
                }
                if (i9 != 0) {
                    z6 = true;
                }
                if ((i7 & 64) != 0) {
                    i8 &= -3670017;
                    i1VarA = j1.f13859a.a(mVarA, 6);
                }
                if (i11 != 0) {
                    mVar3 = null;
                } else {
                    mVar3 = mVar3;
                }
                eVar5 = eVar4;
            }
            mVarA.H();
            if (w.P()) {
                w.Y(-406243761, i8, -1, "androidx.compose.material3.TriStateCheckbox (Checkbox.kt:275)");
            }
            if (function0 != null) {
                boolean z16 = z6;
                eVarD = androidx.compose.foundation.selection.c.d(e.INSTANCE, aVar, mVar3, bb.e(false, h.h(j.f18439a.d() / 2), 0L, 4, null), z16, p002g3.j.j(p002g3.j.INSTANCE.c()), function0);
                z6 = z16;
            } else {
                eVarD = e.INSTANCE;
            }
            if (function0 != null) {
                eVarH = w7.h(e.INSTANCE);
            } else {
                eVarH = e.INSTANCE;
            }
            e eVarN8 = p2.n(eVar5.then(eVarH).then(eVarD), f14495a);
            int i112 = i8 << 6;
            i1 i1Var10 = i1VarA;
            i(z6, aVar, eVarN8, i1Var10, stroke, stroke3, mVarA, ((i8 >> 15) & 14) | ((i8 << 3) & 112) | ((i8 >> 9) & 7168) | (57344 & i112) | (i112 & 458752));
            if (w.P()) {
                w.X();
            }
            z8 = z6;
            eVar3 = eVar5;
            i1Var2 = i1Var10;
        } else {
            mVarA.n();
            eVar3 = eVar2;
            z8 = z6;
            i1Var2 = i1VarA;
        }
        mVar4 = mVar3;
        w3VarC = mVarA.C();
        if (w3VarC != null) {
            w3VarC.a(new Function2() { // from class: i1.m1
                public final Object invoke(Object obj, Object obj2) {
                    return p1.m(aVar, function0, stroke, stroke2, eVar3, z8, i1Var2, mVar4, i6, i7, (m) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final Unit m(i3.a aVar, Function0 function0, Stroke stroke, Stroke stroke2, e eVar, boolean z5, i1 i1Var, f0.m mVar, int i6, int i7, m mVar2, int i8) throws NoWhenBranchMatchedException {
        l(aVar, function0, stroke, stroke2, eVar, z5, i1Var, mVar, mVar2, b3.a(i6 | 1), i7);
        return Unit.INSTANCE;
    }

    private static final void n(f fVar, long j6, long j7, float f6, Stroke stroke) {
        float width = stroke.getWidth() / 2.0f;
        float fIntBitsToFloat = Float.intBitsToFloat((int) (fVar.b() >> 32));
        if (i0.s(j6, j7)) {
            f.T(fVar, j6, 0L, k.d((((long) Float.floatToRawIntBits(fIntBitsToFloat)) & 4294967295L) | (Float.floatToRawIntBits(fIntBitsToFloat) << 32)), h2.a.b((((long) Float.floatToRawIntBits(f6)) << 32) | (((long) Float.floatToRawIntBits(f6)) & 4294967295L)), j2.j.f16865a, 0.0f, null, 0, 226, null);
            return;
        }
        long jE = h2.e.e((((long) Float.floatToRawIntBits(stroke.getWidth())) << 32) | (((long) Float.floatToRawIntBits(stroke.getWidth())) & 4294967295L));
        float f7 = 2;
        long jD = k.d((((long) Float.floatToRawIntBits(fIntBitsToFloat - (stroke.getWidth() * f7))) << 32) | (((long) Float.floatToRawIntBits(fIntBitsToFloat - (stroke.getWidth() * f7))) & 4294967295L));
        float fMax = Math.max(0.0f, f6 - stroke.getWidth());
        f.T(fVar, j6, jE, jD, h2.a.b((((long) Float.floatToRawIntBits(fMax)) << 32) | (((long) Float.floatToRawIntBits(fMax)) & 4294967295L)), j2.j.f16865a, 0.0f, null, 0, 224, null);
        long jE2 = h2.e.e((((long) Float.floatToRawIntBits(width)) << 32) | (((long) Float.floatToRawIntBits(width)) & 4294967295L));
        float width2 = fIntBitsToFloat - stroke.getWidth();
        float f8 = f6 - width;
        f.T(fVar, j7, jE2, k.d((((long) Float.floatToRawIntBits(fIntBitsToFloat - stroke.getWidth())) & 4294967295L) | (Float.floatToRawIntBits(width2) << 32)), h2.a.b((((long) Float.floatToRawIntBits(f8)) << 32) | (((long) Float.floatToRawIntBits(f8)) & 4294967295L)), stroke, 0.0f, null, 0, 224, null);
    }

    private static final void o(f fVar, long j6, float f6, float f7, Stroke stroke, h1 h1Var) {
        float fIntBitsToFloat = Float.intBitsToFloat((int) (fVar.b() >> 32));
        float fB = z3.c.b(0.4f, 0.5f, f7);
        float fB2 = z3.c.b(0.7f, 0.5f, f7);
        float fB3 = z3.c.b(0.5f, 0.5f, f7);
        float fB4 = z3.c.b(0.3f, 0.5f, f7);
        h1Var.getCheckPath().f();
        h1Var.getCheckPath().m(0.2f * fIntBitsToFloat, fB3 * fIntBitsToFloat);
        h1Var.getCheckPath().o(fB * fIntBitsToFloat, fB2 * fIntBitsToFloat);
        h1Var.getCheckPath().o(0.8f * fIntBitsToFloat, fIntBitsToFloat * fB4);
        h1Var.getPathMeasure().b(h1Var.getCheckPath(), false);
        h1Var.getPathToDraw().f();
        h1Var.getPathMeasure().a(0.0f, h1Var.getPathMeasure().getLength() * f6, h1Var.getPathToDraw(), true);
        f.f1(fVar, h1Var.getPathToDraw(), j6, 0.0f, stroke, null, 0, 52, null);
    }
}
