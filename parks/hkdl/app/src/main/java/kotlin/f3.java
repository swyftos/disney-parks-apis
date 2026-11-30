package kotlin;

import androidx.compose.foundation.g2;
import androidx.compose.foundation.layout.g3;
import androidx.compose.foundation.w;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.d;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.graphics.i0;
import androidx.compose.ui.graphics.z1;
import androidx.compose.ui.platform.g1;
import com.baidu.location.LocationConst;
import e2.e;
import e2.k;
import g2.Stroke;
import g2.f;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.IntCompanionObject;
import kotlin.jvm.internal.SourceDebugExtension;
import p008k1.d3;
import p008k1.k2;
import p008k1.n3;
import u3.h;
import z.CubicBezierEasing;
import z.g0;
import z.l;
import z.o;
import z.o0;
import z.p3;
import z.q0;
import z.v0;
import z.v2;
import z.x0;

/* JADX INFO: loaded from: hkdl-dex\classes.dex */
@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0010\b\n\u0002\b\u0004\u001aA\u0010\n\u001a\u00020\t2\b\b\u0002\u0010\u0001\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0006\u001a\u00020\u00022\b\b\u0002\u0010\b\u001a\u00020\u0007H\u0007¢\u0006\u0004\b\n\u0010\u000b\u001a3\u0010\u0012\u001a\u00020\t*\u00020\f2\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u000f\u001a\u00020\r2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0011\u001a\u00020\u0010H\u0002¢\u0006\u0004\b\u0012\u0010\u0013\u001a#\u0010\u0014\u001a\u00020\t*\u00020\f2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0011\u001a\u00020\u0010H\u0002¢\u0006\u0004\b\u0014\u0010\u0015\u001a;\u0010\u0016\u001a\u00020\t*\u00020\f2\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u000f\u001a\u00020\r2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0011\u001a\u00020\u0010H\u0002¢\u0006\u0004\b\u0016\u0010\u0017\"\u0014\u0010\u001a\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0018\u0010\u0019\"\u0014\u0010\u001c\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010\u0019\"\u0014\u0010\u001e\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001d\u0010\u0019\"\u0014\u0010\"\u001a\u00020\u001f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b \u0010!\"\u0014\u0010#\u001a\u00020\u001f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010!\"\u0014\u0010%\u001a\u00020\u001f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b$\u0010!\"\u0014\u0010'\u001a\u00020\u001f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b&\u0010!\"\u0014\u0010)\u001a\u00020\u001f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b(\u0010!¨\u00062²\u0006\f\u0010*\u001a\u00020\r8\nX\u008a\u0084\u0002²\u0006\f\u0010+\u001a\u00020\r8\nX\u008a\u0084\u0002²\u0006\f\u0010,\u001a\u00020\r8\nX\u008a\u0084\u0002²\u0006\f\u0010-\u001a\u00020\r8\nX\u008a\u0084\u0002²\u0006\f\u0010/\u001a\u00020.8\nX\u008a\u0084\u0002²\u0006\f\u00100\u001a\u00020\r8\nX\u008a\u0084\u0002²\u0006\f\u00101\u001a\u00020\r8\nX\u008a\u0084\u0002²\u0006\f\u0010\u000e\u001a\u00020\r8\nX\u008a\u0084\u0002"}, d2 = {"Landroidx/compose/ui/Modifier;", "modifier", "Landroidx/compose/ui/graphics/i0;", "color", "Lu3/h;", "strokeWidth", "backgroundColor", "Landroidx/compose/ui/graphics/z1;", "strokeCap", "", "e", "(Landroidx/compose/ui/Modifier;JFJILandroidx/compose/runtime/Composer;II)V", "Lg2/f;", "", "startAngle", "sweep", "Lg2/k;", "stroke", "n", "(Lg2/f;FFJLg2/k;)V", "o", "(Lg2/f;JLg2/k;)V", "p", "(Lg2/f;FFFJLg2/k;)V", "a", "F", "LinearIndicatorHeight", "b", "LinearIndicatorWidth", "c", "CircularIndicatorDiameter", "Lz/y;", "d", "Lz/y;", "FirstLineHeadEasing", "FirstLineTailEasing", "f", "SecondLineHeadEasing", "g", "SecondLineTailEasing", "h", "CircularEasing", "firstLineHead", "firstLineTail", "secondLineHead", "secondLineTail", "", "currentRotation", "baseRotation", "endAngle", "material"}, k = 2, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nProgressIndicator.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ProgressIndicator.kt\nandroidx/compose/material/ProgressIndicatorKt\n+ 2 Dp.kt\nandroidx/compose/ui/unit/DpKt\n+ 3 MathHelpers.kt\nandroidx/compose/ui/util/MathHelpersKt\n+ 4 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 5 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 6 Size.kt\nandroidx/compose/ui/geometry/Size\n+ 7 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n+ 8 InlineClassHelper.jvm.kt\nandroidx/compose/ui/util/InlineClassHelper_jvmKt\n+ 9 Offset.kt\nandroidx/compose/ui/geometry/OffsetKt\n+ 10 CompositionLocal.kt\nandroidx/compose/runtime/CompositionLocal\n+ 11 Size.kt\nandroidx/compose/ui/geometry/SizeKt\n+ 12 Dp.kt\nandroidx/compose/ui/unit/Dp\n+ 13 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n*L\n1#1,608:1\n113#2:609\n113#2:740\n113#2:741\n65#3,10:610\n65#3,10:675\n1#4:620\n1282#5,6:621\n1282#5,6:627\n1282#5,6:633\n1282#5,6:639\n1282#5,6:645\n1282#5,6:651\n1282#5,6:686\n1282#5,6:693\n1282#5,6:699\n1282#5,6:705\n57#6:657\n61#6:660\n57#6:711\n61#6:726\n61#6:733\n60#7:658\n70#7:661\n53#7,3:664\n53#7,3:668\n53#7,3:672\n60#7:712\n53#7,3:715\n53#7,3:719\n70#7:727\n70#7:734\n22#8:659\n22#8:662\n22#8:713\n22#8:728\n22#8:735\n30#9:663\n30#9:667\n30#9:671\n30#9:714\n75#10:685\n75#10:692\n33#11:718\n60#12,4:722\n85#13:729\n85#13:730\n85#13:731\n85#13:732\n85#13:736\n85#13:737\n85#13:738\n85#13:739\n*S KotlinDebug\n*F\n+ 1 ProgressIndicator.kt\nandroidx/compose/material/ProgressIndicatorKt\n*L\n58#1:609\n551#1:740\n555#1:741\n110#1:610,10\n315#1:675,10\n116#1:621,6\n156#1:627,6\n169#1:633,6\n182#1:639,6\n195#1:645,6\n207#1:651,6\n321#1:686,6\n388#1:693,6\n402#1:699,6\n409#1:705,6\n243#1:657\n244#1:660\n464#1:711\n117#1:726\n208#1:733\n243#1:658\n244#1:661\n255#1:664,3\n267#1:668,3\n268#1:672,3\n464#1:712\n470#1:715,3\n471#1:719,3\n117#1:727\n208#1:734\n243#1:659\n244#1:662\n464#1:713\n117#1:728\n208#1:735\n255#1:663\n267#1:667\n268#1:671\n470#1:714\n316#1:685\n355#1:692\n471#1:718\n533#1:722,4\n151#1:729\n164#1:730\n177#1:731\n190#1:732\n360#1:736\n374#1:737\n383#1:738\n397#1:739\n*E\n"})
public final class f3 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final float f9163a = a3.f8986a.a();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final float f9164b = h.h(240);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final float f9165c = h.h(40);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final CubicBezierEasing f9166d = new CubicBezierEasing(0.2f, 0.0f, 0.8f, 1.0f);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final CubicBezierEasing f9167e = new CubicBezierEasing(0.4f, 0.0f, 1.0f, 1.0f);

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final CubicBezierEasing f9168f = new CubicBezierEasing(0.0f, 0.0f, 0.65f, 1.0f);

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final CubicBezierEasing f9169g = new CubicBezierEasing(0.1f, 0.0f, 0.45f, 1.0f);

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final CubicBezierEasing f9170h = new CubicBezierEasing(0.4f, 0.0f, 0.2f, 1.0f);

    /* JADX WARN: Code duplicated, block: B:102:0x027e  */
    /* JADX WARN: Code duplicated, block: B:103:0x0281  */
    /* JADX WARN: Code duplicated, block: B:106:0x02a1  */
    /* JADX WARN: Code duplicated, block: B:107:0x02a4  */
    /* JADX WARN: Code duplicated, block: B:110:0x02af  */
    /* JADX WARN: Code duplicated, block: B:112:0x02b5  */
    /* JADX WARN: Code duplicated, block: B:118:0x02c4  */
    /* JADX WARN: Code duplicated, block: B:122:0x02ce  */
    /* JADX WARN: Code duplicated, block: B:125:0x02f0  */
    /* JADX WARN: Code duplicated, block: B:127:0x02fd  */
    /* JADX WARN: Code duplicated, block: B:130:0x030c  */
    /* JADX WARN: Code duplicated, block: B:132:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:36:0x0061  */
    /* JADX WARN: Code duplicated, block: B:38:0x0066  */
    /* JADX WARN: Code duplicated, block: B:40:0x006a  */
    /* JADX WARN: Code duplicated, block: B:42:0x0072  */
    /* JADX WARN: Code duplicated, block: B:43:0x0075  */
    /* JADX WARN: Code duplicated, block: B:47:0x007d  */
    /* JADX WARN: Code duplicated, block: B:49:0x0081  */
    /* JADX WARN: Code duplicated, block: B:51:0x0089  */
    /* JADX WARN: Code duplicated, block: B:52:0x008c  */
    /* JADX WARN: Code duplicated, block: B:55:0x0093  */
    /* JADX WARN: Code duplicated, block: B:58:0x009d  */
    /* JADX WARN: Code duplicated, block: B:59:0x009f  */
    /* JADX WARN: Code duplicated, block: B:62:0x00a8  */
    /* JADX WARN: Code duplicated, block: B:64:0x00b2  */
    /* JADX WARN: Code duplicated, block: B:76:0x00d0 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:77:0x00d2  */
    /* JADX WARN: Code duplicated, block: B:78:0x00d5  */
    /* JADX WARN: Code duplicated, block: B:81:0x00da  */
    /* JADX WARN: Code duplicated, block: B:83:0x00ea  */
    /* JADX WARN: Code duplicated, block: B:85:0x00f3  */
    /* JADX WARN: Code duplicated, block: B:86:0x00fa  */
    /* JADX WARN: Code duplicated, block: B:89:0x0100  */
    /* JADX WARN: Code duplicated, block: B:90:0x010e  */
    /* JADX WARN: Code duplicated, block: B:93:0x011a  */
    /* JADX WARN: Code duplicated, block: B:96:0x01db  */
    /* JADX WARN: Code duplicated, block: B:99:0x022a  */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public static final void e(Modifier modifier, long j6, float f6, long j7, int i6, Composer composer, final int i7, final int i8) {
        Modifier modifier2;
        int i9;
        long j8;
        float fA;
        int i10;
        int i11;
        int i12;
        boolean z6;
        final Modifier modifier3;
        final int i13;
        final long j9;
        final float f7;
        final long j10;
        d3 d3VarF;
        Modifier modifier4;
        long jH;
        final long j11;
        int iC;
        long j12;
        int i14;
        final float f8;
        final Stroke stroke;
        final n3 n3VarD;
        final n3<Float> n3VarC;
        Object objO;
        Composer.Companion companion;
        final n3<Float> n3VarC2;
        Object objO2;
        final n3<Float> n3VarC3;
        boolean z7;
        boolean z8;
        boolean z9;
        Object objO3;
        final long j13;
        Composer composerD = composer.D(-1119119072);
        int i15 = i8 & 1;
        if (i15 != 0) {
            i9 = i7 | 6;
            modifier2 = modifier;
        } else if ((i7 & 6) == 0) {
            modifier2 = modifier;
            i9 = (composerD.changed(modifier2) ? 4 : 2) | i7;
        } else {
            modifier2 = modifier;
            i9 = i7;
        }
        if ((i7 & 48) == 0) {
            j8 = j6;
            i9 |= ((i8 & 2) == 0 && composerD.A(j8)) ? 32 : 16;
        } else {
            j8 = j6;
        }
        int i16 = i8 & 4;
        if (i16 == 0) {
            if ((i7 & 384) == 0) {
                fA = f6;
                i9 |= composerD.x(fA) ? 256 : 128;
            }
            i10 = i8 & 8;
            if (i10 != 0) {
                if ((i7 & 3072) == 0) {
                    if (composerD.A(j7)) {
                        i11 = 2048;
                    } else {
                        i11 = 1024;
                    }
                    i9 |= i11;
                }
                if ((i7 & 24576) == 0) {
                    if ((i8 & 16) == 0) {
                        i12 = i6;
                        int i17 = composerD.z(i12) ? 16384 : 8192;
                        i9 |= i17;
                    } else {
                        i12 = i6;
                    }
                    i9 |= i17;
                } else {
                    i12 = i6;
                }
                if ((i9 & 9363) != 9362) {
                    z6 = true;
                } else {
                    z6 = false;
                }
                if (composerD.g(z6, i9 & 1)) {
                    composerD.S();
                    if ((i7 & 1) != 0 || composerD.s()) {
                        if (i15 != 0) {
                            modifier4 = Modifier.INSTANCE;
                        } else {
                            modifier4 = modifier2;
                        }
                        if ((i8 & 2) != 0) {
                            i9 &= -113;
                            j8 = s2.f9692a.a(composerD, 6).j();
                        }
                        if (i16 != 0) {
                            fA = a3.f8986a.a();
                        }
                        if (i10 != 0) {
                            jH = i0.INSTANCE.h();
                        } else {
                            jH = j7;
                        }
                        if ((i8 & 16) != 0) {
                            j11 = jH;
                            iC = z1.INSTANCE.c();
                            j12 = j8;
                            i14 = i9 & (-57345);
                        } else {
                            j11 = jH;
                        }
                        f8 = fA;
                        composerD.J();
                        if (d.P()) {
                            d.Y(-1119119072, i14, -1, "androidx.compose.material.CircularProgressIndicator (ProgressIndicator.kt:353)");
                        }
                        stroke = new Stroke(((u3.d) composerD.p(g1.f())).V1(f8), 0.0f, iC, 0, null, 26, null);
                        int i18 = iC;
                        q0 q0VarG = v0.g(null, composerD, 0, 1);
                        v2<Integer, o> v2VarP = p3.P(IntCompanionObject.INSTANCE);
                        Modifier modifier5 = modifier4;
                        o0 o0VarE = l.e(l.l(6660, 0, g0.e(), 2, null), null, 0L, 6, null);
                        int i19 = q0.f24344f;
                        int i20 = o0.f24317d;
                        n3VarD = v0.d(q0VarG, 0, 5, v2VarP, o0VarE, null, composerD, i19 | 432 | (i20 << 12), 16);
                        n3VarC = v0.c(q0VarG, 0.0f, 286.0f, l.e(l.l(1332, 0, g0.e(), 2, null), null, 0L, 6, null), null, composerD, i19 | 432 | (i20 << 9), 8);
                        objO = composerD.O();
                        companion = Composer.INSTANCE;
                        if (objO == companion.a()) {
                            objO = new Function1() { // from class: b1.b3
                                public final Object invoke(Object obj) {
                                    return f3.h((x0.b) obj);
                                }
                            };
                            composerD.I(objO);
                        }
                        n3VarC2 = v0.c(q0VarG, 0.0f, 290.0f, l.e(l.f((Function1) objO), null, 0L, 6, null), null, composerD, i19 | 432 | (i20 << 9), 8);
                        objO2 = composerD.O();
                        if (objO2 == companion.a()) {
                            objO2 = new Function1() { // from class: b1.c3
                                public final Object invoke(Object obj) {
                                    return f3.j((x0.b) obj);
                                }
                            };
                            composerD.I(objO2);
                        }
                        n3VarC3 = v0.c(q0VarG, 0.0f, 290.0f, l.e(l.f((Function1) objO2), null, 0L, 6, null), null, composerD, i19 | 432 | (i20 << 9), 8);
                        Modifier modifierR = g3.r(g2.b(modifier5), f9165c);
                        if ((i14 & 7168) == 2048) {
                            z7 = true;
                        } else {
                            z7 = false;
                        }
                        boolean zR = composerD.R(stroke) | z7 | composerD.changed(n3VarD) | composerD.changed(n3VarC2) | composerD.changed(n3VarC3) | composerD.changed(n3VarC);
                        if ((i14 & 896) == 256) {
                            z8 = true;
                        } else {
                            z8 = false;
                        }
                        z9 = zR | z8 | ((((i14 & LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA) ^ 48) <= 32 && composerD.A(j12)) || (i14 & 48) == 32);
                        objO3 = composerD.O();
                        if (!z9 || objO3 == companion.a()) {
                            j13 = j12;
                            objO3 = new Function1() { // from class: b1.d3
                                public final Object invoke(Object obj) {
                                    return f3.l(j11, stroke, f8, j13, n3VarD, n3VarC2, n3VarC3, n3VarC, (f) obj);
                                }
                            };
                            composerD.I(objO3);
                        } else {
                            j13 = j12;
                        }
                        w.b(modifierR, (Function1) objO3, composerD, 0);
                        if (d.P()) {
                            d.X();
                        }
                        i13 = i18;
                        j10 = j11;
                        f7 = f8;
                        j9 = j13;
                        modifier3 = modifier5;
                    } else {
                        composerD.r();
                        if ((i8 & 2) != 0) {
                            i9 &= -113;
                        }
                        if ((i8 & 16) != 0) {
                            i9 &= -57345;
                        }
                        j11 = j7;
                        modifier4 = modifier2;
                    }
                    i14 = i9;
                    iC = i12;
                    j12 = j8;
                    f8 = fA;
                    composerD.J();
                    if (d.P()) {
                        d.Y(-1119119072, i14, -1, "androidx.compose.material.CircularProgressIndicator (ProgressIndicator.kt:353)");
                    }
                    stroke = new Stroke(((u3.d) composerD.p(g1.f())).V1(f8), 0.0f, iC, 0, null, 26, null);
                    int i110 = iC;
                    q0 q0VarG2 = v0.g(null, composerD, 0, 1);
                    v2<Integer, o> v2VarP2 = p3.P(IntCompanionObject.INSTANCE);
                    Modifier modifier6 = modifier4;
                    o0 o0VarE2 = l.e(l.l(6660, 0, g0.e(), 2, null), null, 0L, 6, null);
                    int i111 = q0.f24344f;
                    int i21 = o0.f24317d;
                    n3VarD = v0.d(q0VarG2, 0, 5, v2VarP2, o0VarE2, null, composerD, i111 | 432 | (i21 << 12), 16);
                    n3VarC = v0.c(q0VarG2, 0.0f, 286.0f, l.e(l.l(1332, 0, g0.e(), 2, null), null, 0L, 6, null), null, composerD, i111 | 432 | (i21 << 9), 8);
                    objO = composerD.O();
                    companion = Composer.INSTANCE;
                    if (objO == companion.a()) {
                        objO = new Function1() { // from class: b1.b3
                            public final Object invoke(Object obj) {
                                return f3.h((x0.b) obj);
                            }
                        };
                        composerD.I(objO);
                    }
                    n3VarC2 = v0.c(q0VarG2, 0.0f, 290.0f, l.e(l.f((Function1) objO), null, 0L, 6, null), null, composerD, i111 | 432 | (i21 << 9), 8);
                    objO2 = composerD.O();
                    if (objO2 == companion.a()) {
                        objO2 = new Function1() { // from class: b1.c3
                            public final Object invoke(Object obj) {
                                return f3.j((x0.b) obj);
                            }
                        };
                        composerD.I(objO2);
                    }
                    n3VarC3 = v0.c(q0VarG2, 0.0f, 290.0f, l.e(l.f((Function1) objO2), null, 0L, 6, null), null, composerD, i111 | 432 | (i21 << 9), 8);
                    Modifier modifierR2 = g3.r(g2.b(modifier6), f9165c);
                    if ((i14 & 7168) == 2048) {
                        z7 = true;
                    } else {
                        z7 = false;
                    }
                    boolean zR2 = composerD.R(stroke) | z7 | composerD.changed(n3VarD) | composerD.changed(n3VarC2) | composerD.changed(n3VarC3) | composerD.changed(n3VarC);
                    if ((i14 & 896) == 256) {
                        z8 = true;
                    } else {
                        z8 = false;
                    }
                    z9 = zR2 | z8 | ((((i14 & LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA) ^ 48) <= 32 && composerD.A(j12)) || (i14 & 48) == 32);
                    objO3 = composerD.O();
                    if (z9) {
                        j13 = j12;
                        objO3 = new Function1() { // from class: b1.d3
                            public final Object invoke(Object obj) {
                                return f3.l(j11, stroke, f8, j13, n3VarD, n3VarC2, n3VarC3, n3VarC, (f) obj);
                            }
                        };
                        composerD.I(objO3);
                    } else {
                        j13 = j12;
                        objO3 = new Function1() { // from class: b1.d3
                            public final Object invoke(Object obj) {
                                return f3.l(j11, stroke, f8, j13, n3VarD, n3VarC2, n3VarC3, n3VarC, (f) obj);
                            }
                        };
                        composerD.I(objO3);
                    }
                    w.b(modifierR2, (Function1) objO3, composerD, 0);
                    if (d.P()) {
                        d.X();
                    }
                    i13 = i110;
                    j10 = j11;
                    f7 = f8;
                    j9 = j13;
                    modifier3 = modifier6;
                } else {
                    composerD.r();
                    modifier3 = modifier2;
                    i13 = i12;
                    j9 = j8;
                    f7 = fA;
                    j10 = j7;
                }
                d3VarF = composerD.F();
                if (d3VarF != null) {
                    d3VarF.a(new Function2() { // from class: b1.e3
                        public final Object invoke(Object obj, Object obj2) {
                            return f3.m(modifier3, j9, f7, j10, i13, i7, i8, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i9 |= 3072;
            if ((i7 & 24576) == 0) {
                if ((i8 & 16) == 0) {
                    i12 = i6;
                    if (composerD.z(i12)) {
                    }
                    i9 |= i17;
                } else {
                    i12 = i6;
                }
                i9 |= i17;
            } else {
                i12 = i6;
            }
            if ((i9 & 9363) != 9362) {
                z6 = true;
            } else {
                z6 = false;
            }
            if (composerD.g(z6, i9 & 1)) {
                composerD.S();
                if ((i7 & 1) != 0) {
                    if (i15 != 0) {
                        modifier4 = Modifier.INSTANCE;
                    } else {
                        modifier4 = modifier2;
                    }
                    if ((i8 & 2) != 0) {
                        i9 &= -113;
                        j8 = s2.f9692a.a(composerD, 6).j();
                    }
                    if (i16 != 0) {
                        fA = a3.f8986a.a();
                    }
                    if (i10 != 0) {
                        jH = i0.INSTANCE.h();
                    } else {
                        jH = j7;
                    }
                    if ((i8 & 16) != 0) {
                        j11 = jH;
                        iC = z1.INSTANCE.c();
                        j12 = j8;
                        i14 = i9 & (-57345);
                    } else {
                        j11 = jH;
                        i14 = i9;
                        iC = i12;
                        j12 = j8;
                    }
                } else {
                    if (i15 != 0) {
                        modifier4 = Modifier.INSTANCE;
                    } else {
                        modifier4 = modifier2;
                    }
                    if ((i8 & 2) != 0) {
                        i9 &= -113;
                        j8 = s2.f9692a.a(composerD, 6).j();
                    }
                    if (i16 != 0) {
                        fA = a3.f8986a.a();
                    }
                    if (i10 != 0) {
                        jH = i0.INSTANCE.h();
                    } else {
                        jH = j7;
                    }
                    if ((i8 & 16) != 0) {
                        j11 = jH;
                        iC = z1.INSTANCE.c();
                        j12 = j8;
                        i14 = i9 & (-57345);
                    } else {
                        j11 = jH;
                        i14 = i9;
                        iC = i12;
                        j12 = j8;
                    }
                }
                f8 = fA;
                composerD.J();
                if (d.P()) {
                    d.Y(-1119119072, i14, -1, "androidx.compose.material.CircularProgressIndicator (ProgressIndicator.kt:353)");
                }
                stroke = new Stroke(((u3.d) composerD.p(g1.f())).V1(f8), 0.0f, iC, 0, null, 26, null);
                int i112 = iC;
                q0 q0VarG3 = v0.g(null, composerD, 0, 1);
                v2<Integer, o> v2VarP3 = p3.P(IntCompanionObject.INSTANCE);
                Modifier modifier7 = modifier4;
                o0 o0VarE3 = l.e(l.l(6660, 0, g0.e(), 2, null), null, 0L, 6, null);
                int i113 = q0.f24344f;
                int i22 = o0.f24317d;
                n3VarD = v0.d(q0VarG3, 0, 5, v2VarP3, o0VarE3, null, composerD, i113 | 432 | (i22 << 12), 16);
                n3VarC = v0.c(q0VarG3, 0.0f, 286.0f, l.e(l.l(1332, 0, g0.e(), 2, null), null, 0L, 6, null), null, composerD, i113 | 432 | (i22 << 9), 8);
                objO = composerD.O();
                companion = Composer.INSTANCE;
                if (objO == companion.a()) {
                    objO = new Function1() { // from class: b1.b3
                        public final Object invoke(Object obj) {
                            return f3.h((x0.b) obj);
                        }
                    };
                    composerD.I(objO);
                }
                n3VarC2 = v0.c(q0VarG3, 0.0f, 290.0f, l.e(l.f((Function1) objO), null, 0L, 6, null), null, composerD, i113 | 432 | (i22 << 9), 8);
                objO2 = composerD.O();
                if (objO2 == companion.a()) {
                    objO2 = new Function1() { // from class: b1.c3
                        public final Object invoke(Object obj) {
                            return f3.j((x0.b) obj);
                        }
                    };
                    composerD.I(objO2);
                }
                n3VarC3 = v0.c(q0VarG3, 0.0f, 290.0f, l.e(l.f((Function1) objO2), null, 0L, 6, null), null, composerD, i113 | 432 | (i22 << 9), 8);
                Modifier modifierR3 = g3.r(g2.b(modifier7), f9165c);
                if ((i14 & 7168) == 2048) {
                    z7 = true;
                } else {
                    z7 = false;
                }
                boolean zR3 = composerD.R(stroke) | z7 | composerD.changed(n3VarD) | composerD.changed(n3VarC2) | composerD.changed(n3VarC3) | composerD.changed(n3VarC);
                if ((i14 & 896) == 256) {
                    z8 = true;
                } else {
                    z8 = false;
                }
                z9 = zR3 | z8 | ((((i14 & LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA) ^ 48) <= 32 && composerD.A(j12)) || (i14 & 48) == 32);
                objO3 = composerD.O();
                if (z9) {
                    j13 = j12;
                    objO3 = new Function1() { // from class: b1.d3
                        public final Object invoke(Object obj) {
                            return f3.l(j11, stroke, f8, j13, n3VarD, n3VarC2, n3VarC3, n3VarC, (f) obj);
                        }
                    };
                    composerD.I(objO3);
                } else {
                    j13 = j12;
                    objO3 = new Function1() { // from class: b1.d3
                        public final Object invoke(Object obj) {
                            return f3.l(j11, stroke, f8, j13, n3VarD, n3VarC2, n3VarC3, n3VarC, (f) obj);
                        }
                    };
                    composerD.I(objO3);
                }
                w.b(modifierR3, (Function1) objO3, composerD, 0);
                if (d.P()) {
                    d.X();
                }
                i13 = i112;
                j10 = j11;
                f7 = f8;
                j9 = j13;
                modifier3 = modifier7;
            } else {
                composerD.r();
                modifier3 = modifier2;
                i13 = i12;
                j9 = j8;
                f7 = fA;
                j10 = j7;
            }
            d3VarF = composerD.F();
            if (d3VarF != null) {
                d3VarF.a(new Function2() { // from class: b1.e3
                    public final Object invoke(Object obj, Object obj2) {
                        return f3.m(modifier3, j9, f7, j10, i13, i7, i8, (Composer) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i9 |= 384;
        fA = f6;
        i10 = i8 & 8;
        if (i10 != 0) {
            if ((i7 & 3072) == 0) {
                if (composerD.A(j7)) {
                    i11 = 2048;
                } else {
                    i11 = 1024;
                }
                i9 |= i11;
            }
            if ((i7 & 24576) == 0) {
                if ((i8 & 16) == 0) {
                    i12 = i6;
                    if (composerD.z(i12)) {
                    }
                    i9 |= i17;
                } else {
                    i12 = i6;
                }
                i9 |= i17;
            } else {
                i12 = i6;
            }
            if ((i9 & 9363) != 9362) {
                z6 = true;
            } else {
                z6 = false;
            }
            if (composerD.g(z6, i9 & 1)) {
                composerD.S();
                if ((i7 & 1) != 0) {
                    if (i15 != 0) {
                        modifier4 = Modifier.INSTANCE;
                    } else {
                        modifier4 = modifier2;
                    }
                    if ((i8 & 2) != 0) {
                        i9 &= -113;
                        j8 = s2.f9692a.a(composerD, 6).j();
                    }
                    if (i16 != 0) {
                        fA = a3.f8986a.a();
                    }
                    if (i10 != 0) {
                        jH = i0.INSTANCE.h();
                    } else {
                        jH = j7;
                    }
                    if ((i8 & 16) != 0) {
                        j11 = jH;
                        iC = z1.INSTANCE.c();
                        j12 = j8;
                        i14 = i9 & (-57345);
                    } else {
                        j11 = jH;
                        i14 = i9;
                        iC = i12;
                        j12 = j8;
                    }
                } else {
                    if (i15 != 0) {
                        modifier4 = Modifier.INSTANCE;
                    } else {
                        modifier4 = modifier2;
                    }
                    if ((i8 & 2) != 0) {
                        i9 &= -113;
                        j8 = s2.f9692a.a(composerD, 6).j();
                    }
                    if (i16 != 0) {
                        fA = a3.f8986a.a();
                    }
                    if (i10 != 0) {
                        jH = i0.INSTANCE.h();
                    } else {
                        jH = j7;
                    }
                    if ((i8 & 16) != 0) {
                        j11 = jH;
                        iC = z1.INSTANCE.c();
                        j12 = j8;
                        i14 = i9 & (-57345);
                    } else {
                        j11 = jH;
                        i14 = i9;
                        iC = i12;
                        j12 = j8;
                    }
                }
                f8 = fA;
                composerD.J();
                if (d.P()) {
                    d.Y(-1119119072, i14, -1, "androidx.compose.material.CircularProgressIndicator (ProgressIndicator.kt:353)");
                }
                stroke = new Stroke(((u3.d) composerD.p(g1.f())).V1(f8), 0.0f, iC, 0, null, 26, null);
                int i114 = iC;
                q0 q0VarG4 = v0.g(null, composerD, 0, 1);
                v2<Integer, o> v2VarP4 = p3.P(IntCompanionObject.INSTANCE);
                Modifier modifier8 = modifier4;
                o0 o0VarE4 = l.e(l.l(6660, 0, g0.e(), 2, null), null, 0L, 6, null);
                int i115 = q0.f24344f;
                int i23 = o0.f24317d;
                n3VarD = v0.d(q0VarG4, 0, 5, v2VarP4, o0VarE4, null, composerD, i115 | 432 | (i23 << 12), 16);
                n3VarC = v0.c(q0VarG4, 0.0f, 286.0f, l.e(l.l(1332, 0, g0.e(), 2, null), null, 0L, 6, null), null, composerD, i115 | 432 | (i23 << 9), 8);
                objO = composerD.O();
                companion = Composer.INSTANCE;
                if (objO == companion.a()) {
                    objO = new Function1() { // from class: b1.b3
                        public final Object invoke(Object obj) {
                            return f3.h((x0.b) obj);
                        }
                    };
                    composerD.I(objO);
                }
                n3VarC2 = v0.c(q0VarG4, 0.0f, 290.0f, l.e(l.f((Function1) objO), null, 0L, 6, null), null, composerD, i115 | 432 | (i23 << 9), 8);
                objO2 = composerD.O();
                if (objO2 == companion.a()) {
                    objO2 = new Function1() { // from class: b1.c3
                        public final Object invoke(Object obj) {
                            return f3.j((x0.b) obj);
                        }
                    };
                    composerD.I(objO2);
                }
                n3VarC3 = v0.c(q0VarG4, 0.0f, 290.0f, l.e(l.f((Function1) objO2), null, 0L, 6, null), null, composerD, i115 | 432 | (i23 << 9), 8);
                Modifier modifierR4 = g3.r(g2.b(modifier8), f9165c);
                if ((i14 & 7168) == 2048) {
                    z7 = true;
                } else {
                    z7 = false;
                }
                boolean zR4 = composerD.R(stroke) | z7 | composerD.changed(n3VarD) | composerD.changed(n3VarC2) | composerD.changed(n3VarC3) | composerD.changed(n3VarC);
                if ((i14 & 896) == 256) {
                    z8 = true;
                } else {
                    z8 = false;
                }
                z9 = zR4 | z8 | ((((i14 & LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA) ^ 48) <= 32 && composerD.A(j12)) || (i14 & 48) == 32);
                objO3 = composerD.O();
                if (z9) {
                    j13 = j12;
                    objO3 = new Function1() { // from class: b1.d3
                        public final Object invoke(Object obj) {
                            return f3.l(j11, stroke, f8, j13, n3VarD, n3VarC2, n3VarC3, n3VarC, (f) obj);
                        }
                    };
                    composerD.I(objO3);
                } else {
                    j13 = j12;
                    objO3 = new Function1() { // from class: b1.d3
                        public final Object invoke(Object obj) {
                            return f3.l(j11, stroke, f8, j13, n3VarD, n3VarC2, n3VarC3, n3VarC, (f) obj);
                        }
                    };
                    composerD.I(objO3);
                }
                w.b(modifierR4, (Function1) objO3, composerD, 0);
                if (d.P()) {
                    d.X();
                }
                i13 = i114;
                j10 = j11;
                f7 = f8;
                j9 = j13;
                modifier3 = modifier8;
            } else {
                composerD.r();
                modifier3 = modifier2;
                i13 = i12;
                j9 = j8;
                f7 = fA;
                j10 = j7;
            }
            d3VarF = composerD.F();
            if (d3VarF != null) {
                d3VarF.a(new Function2() { // from class: b1.e3
                    public final Object invoke(Object obj, Object obj2) {
                        return f3.m(modifier3, j9, f7, j10, i13, i7, i8, (Composer) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i9 |= 3072;
        if ((i7 & 24576) == 0) {
            if ((i8 & 16) == 0) {
                i12 = i6;
                if (composerD.z(i12)) {
                }
                i9 |= i17;
            } else {
                i12 = i6;
            }
            i9 |= i17;
        } else {
            i12 = i6;
        }
        if ((i9 & 9363) != 9362) {
            z6 = true;
        } else {
            z6 = false;
        }
        if (composerD.g(z6, i9 & 1)) {
            composerD.S();
            if ((i7 & 1) != 0) {
                if (i15 != 0) {
                    modifier4 = Modifier.INSTANCE;
                } else {
                    modifier4 = modifier2;
                }
                if ((i8 & 2) != 0) {
                    i9 &= -113;
                    j8 = s2.f9692a.a(composerD, 6).j();
                }
                if (i16 != 0) {
                    fA = a3.f8986a.a();
                }
                if (i10 != 0) {
                    jH = i0.INSTANCE.h();
                } else {
                    jH = j7;
                }
                if ((i8 & 16) != 0) {
                    j11 = jH;
                    iC = z1.INSTANCE.c();
                    j12 = j8;
                    i14 = i9 & (-57345);
                } else {
                    j11 = jH;
                    i14 = i9;
                    iC = i12;
                    j12 = j8;
                }
            } else {
                if (i15 != 0) {
                    modifier4 = Modifier.INSTANCE;
                } else {
                    modifier4 = modifier2;
                }
                if ((i8 & 2) != 0) {
                    i9 &= -113;
                    j8 = s2.f9692a.a(composerD, 6).j();
                }
                if (i16 != 0) {
                    fA = a3.f8986a.a();
                }
                if (i10 != 0) {
                    jH = i0.INSTANCE.h();
                } else {
                    jH = j7;
                }
                if ((i8 & 16) != 0) {
                    j11 = jH;
                    iC = z1.INSTANCE.c();
                    j12 = j8;
                    i14 = i9 & (-57345);
                } else {
                    j11 = jH;
                    i14 = i9;
                    iC = i12;
                    j12 = j8;
                }
            }
            f8 = fA;
            composerD.J();
            if (d.P()) {
                d.Y(-1119119072, i14, -1, "androidx.compose.material.CircularProgressIndicator (ProgressIndicator.kt:353)");
            }
            stroke = new Stroke(((u3.d) composerD.p(g1.f())).V1(f8), 0.0f, iC, 0, null, 26, null);
            int i116 = iC;
            q0 q0VarG5 = v0.g(null, composerD, 0, 1);
            v2<Integer, o> v2VarP5 = p3.P(IntCompanionObject.INSTANCE);
            Modifier modifier9 = modifier4;
            o0 o0VarE5 = l.e(l.l(6660, 0, g0.e(), 2, null), null, 0L, 6, null);
            int i117 = q0.f24344f;
            int i24 = o0.f24317d;
            n3VarD = v0.d(q0VarG5, 0, 5, v2VarP5, o0VarE5, null, composerD, i117 | 432 | (i24 << 12), 16);
            n3VarC = v0.c(q0VarG5, 0.0f, 286.0f, l.e(l.l(1332, 0, g0.e(), 2, null), null, 0L, 6, null), null, composerD, i117 | 432 | (i24 << 9), 8);
            objO = composerD.O();
            companion = Composer.INSTANCE;
            if (objO == companion.a()) {
                objO = new Function1() { // from class: b1.b3
                    public final Object invoke(Object obj) {
                        return f3.h((x0.b) obj);
                    }
                };
                composerD.I(objO);
            }
            n3VarC2 = v0.c(q0VarG5, 0.0f, 290.0f, l.e(l.f((Function1) objO), null, 0L, 6, null), null, composerD, i117 | 432 | (i24 << 9), 8);
            objO2 = composerD.O();
            if (objO2 == companion.a()) {
                objO2 = new Function1() { // from class: b1.c3
                    public final Object invoke(Object obj) {
                        return f3.j((x0.b) obj);
                    }
                };
                composerD.I(objO2);
            }
            n3VarC3 = v0.c(q0VarG5, 0.0f, 290.0f, l.e(l.f((Function1) objO2), null, 0L, 6, null), null, composerD, i117 | 432 | (i24 << 9), 8);
            Modifier modifierR5 = g3.r(g2.b(modifier9), f9165c);
            if ((i14 & 7168) == 2048) {
                z7 = true;
            } else {
                z7 = false;
            }
            boolean zR5 = composerD.R(stroke) | z7 | composerD.changed(n3VarD) | composerD.changed(n3VarC2) | composerD.changed(n3VarC3) | composerD.changed(n3VarC);
            if ((i14 & 896) == 256) {
                z8 = true;
            } else {
                z8 = false;
            }
            z9 = zR5 | z8 | ((((i14 & LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA) ^ 48) <= 32 && composerD.A(j12)) || (i14 & 48) == 32);
            objO3 = composerD.O();
            if (z9) {
                j13 = j12;
                objO3 = new Function1() { // from class: b1.d3
                    public final Object invoke(Object obj) {
                        return f3.l(j11, stroke, f8, j13, n3VarD, n3VarC2, n3VarC3, n3VarC, (f) obj);
                    }
                };
                composerD.I(objO3);
            } else {
                j13 = j12;
                objO3 = new Function1() { // from class: b1.d3
                    public final Object invoke(Object obj) {
                        return f3.l(j11, stroke, f8, j13, n3VarD, n3VarC2, n3VarC3, n3VarC, (f) obj);
                    }
                };
                composerD.I(objO3);
            }
            w.b(modifierR5, (Function1) objO3, composerD, 0);
            if (d.P()) {
                d.X();
            }
            i13 = i116;
            j10 = j11;
            f7 = f8;
            j9 = j13;
            modifier3 = modifier9;
        } else {
            composerD.r();
            modifier3 = modifier2;
            i13 = i12;
            j9 = j8;
            f7 = fA;
            j10 = j7;
        }
        d3VarF = composerD.F();
        if (d3VarF != null) {
            d3VarF.a(new Function2() { // from class: b1.e3
                public final Object invoke(Object obj, Object obj2) {
                    return f3.m(modifier3, j9, f7, j10, i13, i7, i8, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    private static final int f(n3<Integer> n3Var) {
        return n3Var.getValue().intValue();
    }

    private static final float g(n3<Float> n3Var) {
        return n3Var.getValue().floatValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit h(x0.b bVar) {
        bVar.d(1332);
        bVar.e(bVar.f(Float.valueOf(0.0f), 0), f9170h);
        bVar.f(Float.valueOf(290.0f), 666);
        return Unit.INSTANCE;
    }

    private static final float i(n3<Float> n3Var) {
        return n3Var.getValue().floatValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit j(x0.b bVar) {
        bVar.d(1332);
        bVar.e(bVar.f(Float.valueOf(0.0f), 666), f9170h);
        bVar.f(Float.valueOf(290.0f), bVar.getDurationMillis());
        return Unit.INSTANCE;
    }

    private static final float k(n3<Float> n3Var) {
        return n3Var.getValue().floatValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit l(long j6, Stroke stroke, float f6, long j7, n3 n3Var, n3 n3Var2, n3 n3Var3, n3 n3Var4, f fVar) {
        o(fVar, j6, stroke);
        p(fVar, k(n3Var3) + (((f(n3Var) * 216.0f) % 360.0f) - 90.0f) + g(n3Var4), f6, Math.abs(i(n3Var2) - k(n3Var3)), j7, stroke);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit m(Modifier modifier, long j6, float f6, long j7, int i6, int i7, int i8, Composer composer, int i9) {
        e(modifier, j6, f6, j7, i6, composer, k2.a(i7 | 1), i8);
        return Unit.INSTANCE;
    }

    private static final void n(f fVar, float f6, float f7, long j6, Stroke stroke) {
        float f8 = 2;
        float width = stroke.getWidth() / f8;
        float fIntBitsToFloat = Float.intBitsToFloat((int) (fVar.b() >> 32)) - (f8 * width);
        f.l0(fVar, j6, f6, f7, false, e.e((((long) Float.floatToRawIntBits(width)) & 4294967295L) | (Float.floatToRawIntBits(width) << 32)), k.d((((long) Float.floatToRawIntBits(fIntBitsToFloat)) << 32) | (((long) Float.floatToRawIntBits(fIntBitsToFloat)) & 4294967295L)), 0.0f, stroke, null, 0, 832, null);
    }

    private static final void o(f fVar, long j6, Stroke stroke) {
        n(fVar, 0.0f, 360.0f, j6, stroke);
    }

    private static final void p(f fVar, float f6, float f7, float f8, long j6, Stroke stroke) {
        n(fVar, f6 + (z1.e(stroke.getCap(), z1.INSTANCE.a()) ? 0.0f : ((f7 / h.h(f9165c / 2)) * 57.29578f) / 2.0f), Math.max(f8, 0.1f), j6, stroke);
    }
}
