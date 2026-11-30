package p005g1;

import androidx.compose.foundation.g2;
import androidx.compose.foundation.layout.g3;
import androidx.compose.foundation.w;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.d;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.graphics.z1;
import androidx.compose.ui.platform.g1;
import com.baidu.location.LocationConst;
import e2.e;
import g2.Stroke;
import g2.f;
import h1.o;
import j1.b0;
import j1.k;
import j1.x;
import kotlin.Deprecated;
import kotlin.DeprecationLevel;
import kotlin.Metadata;
import kotlin.ReplaceWith;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;
import p004d3.ProgressBarRangeInfo;
import p004d3.d0;
import p004d3.f0;
import p004d3.u;
import p008k1.d3;
import p008k1.k2;
import p008k1.n3;
import u3.h;
import u3.t;
import z.CubicBezierEasing;
import z.g0;
import z.l;
import z.o0;
import z.q0;
import z.v0;
import z.x0;

/* JADX INFO: renamed from: g1.qa, reason: from Kotlin metadata and case insensitive filesystem */
/* JADX INFO: loaded from: hkdl-dex\classes.dex */
@Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0012\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\b\u001aj\u0010\u0011\u001a\u00020\u000e2\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u00002\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\u0007\u001a\u00020\u00052\b\b\u0002\u0010\t\u001a\u00020\b2\b\b\u0002\u0010\u000b\u001a\u00020\n2\u0019\b\u0002\u0010\u0010\u001a\u0013\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u000e0\f¢\u0006\u0002\b\u000fH\u0007¢\u0006\u0004\b\u0011\u0010\u0012\u001a;\u0010\u0016\u001a\u00020\u000e*\u00020\r2\u0006\u0010\u0013\u001a\u00020\u00012\u0006\u0010\u0014\u001a\u00020\u00012\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0015\u001a\u00020\u00012\u0006\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\u0016\u0010\u0017\u001aA\u0010\u0018\u001a\u00020\u000e2\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\u0015\u001a\u00020\n2\b\b\u0002\u0010\u0007\u001a\u00020\u00052\b\b\u0002\u0010\t\u001a\u00020\bH\u0007¢\u0006\u0004\b\u0018\u0010\u0019\u001aK\u0010\u001a\u001a\u00020\u000e2\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\u0015\u001a\u00020\n2\b\b\u0002\u0010\u0007\u001a\u00020\u00052\b\b\u0002\u0010\t\u001a\u00020\b2\b\b\u0002\u0010\u000b\u001a\u00020\nH\u0007¢\u0006\u0004\b\u001a\u0010\u001b\u001a3\u0010 \u001a\u00020\u000e*\u00020\r2\u0006\u0010\u001c\u001a\u00020\u00012\u0006\u0010\u001d\u001a\u00020\u00012\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u001f\u001a\u00020\u001eH\u0002¢\u0006\u0004\b \u0010!\u001a3\u0010\"\u001a\u00020\u000e*\u00020\r2\u0006\u0010\u001c\u001a\u00020\u00012\u0006\u0010\u001d\u001a\u00020\u00012\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u001f\u001a\u00020\u001eH\u0002¢\u0006\u0004\b\"\u0010!\"\u001a\u0010'\u001a\u00020\n8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b#\u0010$\u001a\u0004\b%\u0010&\"\u001a\u0010*\u001a\u00020\n8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b(\u0010$\u001a\u0004\b)\u0010&\"\u001a\u0010-\u001a\u00020\n8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b+\u0010$\u001a\u0004\b,\u0010&\"\u001a\u00100\u001a\u00020\n8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b.\u0010$\u001a\u0004\b/\u0010&\"\u001a\u00106\u001a\u0002018\u0000X\u0080\u0004¢\u0006\f\n\u0004\b2\u00103\u001a\u0004\b4\u00105\"\u001a\u00109\u001a\u0002018\u0000X\u0080\u0004¢\u0006\f\n\u0004\b7\u00103\u001a\u0004\b8\u00105\"\u001a\u0010=\u001a\b\u0012\u0004\u0012\u00020\u00010:8@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b;\u0010<\"\u001a\u0010?\u001a\b\u0012\u0004\u0012\u00020\u00010:8@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b>\u0010<\"\u001a\u0010A\u001a\b\u0012\u0004\u0012\u00020\u00010:8@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b@\u0010<¨\u0006B"}, d2 = {"Lkotlin/Function0;", "", "progress", "Landroidx/compose/ui/Modifier;", "modifier", "Landroidx/compose/ui/graphics/i0;", "color", "trackColor", "Landroidx/compose/ui/graphics/z1;", "strokeCap", "Lu3/h;", "gapSize", "Lkotlin/Function1;", "Lg2/f;", "", "Lkotlin/ExtensionFunctionType;", "drawStopIndicator", "p", "(Lkotlin/jvm/functions/Function0;Landroidx/compose/ui/Modifier;JJIFLkotlin/jvm/functions/Function1;Landroidx/compose/runtime/Composer;II)V", "startFraction", "endFraction", "strokeWidth", "z", "(Lg2/f;FFJFI)V", "l", "(Landroidx/compose/ui/Modifier;JFJILandroidx/compose/runtime/Composer;II)V", "k", "(Landroidx/compose/ui/Modifier;JFJIFLandroidx/compose/runtime/Composer;II)V", "startAngle", "sweep", "Lg2/k;", "stroke", "x", "(Lg2/f;FFJLg2/k;)V", "y", "a", "F", "getLinearIndicatorWidth", "()F", "LinearIndicatorWidth", "b", "getLinearIndicatorHeight", "LinearIndicatorHeight", "c", "D", "StopIndicatorTrailingSpace", "d", "getCircularIndicatorDiameter", "CircularIndicatorDiameter", "Lz/y;", "e", "Lz/y;", "getLinearIndeterminateProgressEasing", "()Lz/y;", "LinearIndeterminateProgressEasing", "f", "getCircularProgressEasing", "CircularProgressEasing", "Lz/o0;", "A", "()Lz/o0;", "circularIndeterminateGlobalRotationAnimationSpec", "C", "circularIndeterminateRotationAnimationSpec", "B", "circularIndeterminateProgressAnimationSpec", "material3"}, k = 2, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nProgressIndicator.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ProgressIndicator.kt\nandroidx/compose/material3/ProgressIndicatorKt\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 3 Size.kt\nandroidx/compose/ui/geometry/Size\n+ 4 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n+ 5 InlineClassHelper.jvm.kt\nandroidx/compose/ui/util/InlineClassHelper_jvmKt\n+ 6 Offset.kt\nandroidx/compose/ui/geometry/OffsetKt\n+ 7 MathHelpers.kt\nandroidx/compose/ui/util/MathHelpersKt\n+ 8 CompositionLocal.kt\nandroidx/compose/runtime/CompositionLocal\n+ 9 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 10 Size.kt\nandroidx/compose/ui/geometry/SizeKt\n+ 11 Dp.kt\nandroidx/compose/ui/unit/Dp\n+ 12 DrawScope.kt\nandroidx/compose/ui/graphics/drawscope/DrawScopeKt\n+ 13 Dp.kt\nandroidx/compose/ui/unit/DpKt\n*L\n1#1,1075:1\n1282#2,6:1076\n1282#2,6:1082\n1282#2,6:1088\n1282#2,6:1094\n1282#2,6:1100\n1282#2,6:1106\n1282#2,6:1150\n1282#2,6:1158\n1282#2,6:1164\n1282#2,6:1171\n1282#2,6:1177\n57#3:1112\n61#3:1115\n57#3:1183\n61#3:1208\n61#3:1211\n57#3:1214\n57#3:1217\n61#3:1221\n61#3:1224\n57#3:1227\n57#3:1230\n61#3:1244\n57#3:1247\n57#3:1250\n61#3:1253\n57#3:1256\n57#3:1259\n60#4:1113\n70#4:1116\n53#4,3:1119\n53#4,3:1143\n53#4,3:1147\n60#4:1184\n53#4,3:1187\n53#4,3:1191\n70#4:1209\n70#4:1212\n60#4:1215\n60#4:1218\n70#4:1222\n70#4:1225\n60#4:1228\n60#4:1231\n70#4:1245\n60#4:1248\n60#4:1251\n70#4:1254\n60#4:1257\n60#4:1260\n22#5:1114\n22#5:1117\n22#5:1185\n22#5:1210\n22#5:1213\n22#5:1219\n22#5:1223\n22#5:1226\n22#5:1232\n22#5:1246\n22#5:1252\n22#5:1255\n22#5:1261\n30#6:1118\n30#6:1142\n30#6:1146\n30#6:1186\n65#7,10:1122\n65#7,10:1132\n65#7,10:1198\n65#7,10:1234\n75#8:1156\n75#8:1170\n1#9:1157\n33#10:1190\n60#11,4:1194\n49#11:1216\n63#11:1220\n49#11:1229\n63#11:1233\n49#11:1249\n49#11:1258\n137#12,2:1262\n249#12,14:1264\n113#13:1278\n113#13:1279\n*S KotlinDebug\n*F\n+ 1 ProgressIndicator.kt\nandroidx/compose/material3/ProgressIndicatorKt\n*L\n146#1:1076,6\n155#1:1082,6\n159#1:1088,6\n165#1:1094,6\n286#1:1100,6\n361#1:1106,6\n528#1:1150,6\n532#1:1158,6\n538#1:1164,6\n660#1:1171,6\n707#1:1177,6\n406#1:1112\n407#1:1115\n758#1:1183\n166#1:1208\n168#1:1211\n168#1:1214\n173#1:1217\n287#1:1221\n289#1:1224\n289#1:1227\n294#1:1230\n543#1:1244\n543#1:1247\n548#1:1250\n663#1:1253\n663#1:1256\n668#1:1259\n406#1:1113\n407#1:1116\n418#1:1119,3\n429#1:1143,3\n430#1:1147,3\n758#1:1184\n764#1:1187,3\n765#1:1191,3\n166#1:1209\n168#1:1212\n168#1:1215\n173#1:1218\n287#1:1222\n289#1:1225\n289#1:1228\n294#1:1231\n543#1:1245\n543#1:1248\n548#1:1251\n663#1:1254\n663#1:1257\n668#1:1260\n406#1:1114\n407#1:1117\n758#1:1185\n166#1:1210\n168#1:1213\n173#1:1219\n287#1:1223\n289#1:1226\n294#1:1232\n543#1:1246\n548#1:1252\n663#1:1255\n668#1:1261\n418#1:1118\n429#1:1142\n430#1:1146\n764#1:1186\n422#1:1122,10\n423#1:1132,10\n155#1:1198,10\n528#1:1234,10\n529#1:1156\n632#1:1170\n765#1:1190\n794#1:1194,4\n171#1:1216\n173#1:1220\n292#1:1229\n294#1:1233\n546#1:1249\n666#1:1258\n670#1:1262,2\n670#1:1264,14\n1032#1:1278\n1037#1:1279\n*E\n"})
public final class C0338qa {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final float f14551a = h.h(240);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final float f14552b = x.f18366a.a();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final float f14553c = h.h(6);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final float f14554d = k.f17861a.a();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final CubicBezierEasing f14555e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final CubicBezierEasing f14556f;

    static {
        b0 b0Var = b0.f17581a;
        f14555e = b0Var.a();
        f14556f = b0Var.c();
    }

    public static final o0<Float> A() {
        return l.e(l.l(6000, 0, g0.e(), 2, null), null, 0L, 6, null);
    }

    public static final o0<Float> B() {
        return l.e(l.f(new Function1() { // from class: g1.oa
            public final Object invoke(Object obj) {
                return C0338qa.v((x0.b) obj);
            }
        }), null, 0L, 6, null);
    }

    public static final o0<Float> C() {
        return l.e(l.f(new Function1() { // from class: g1.pa
            public final Object invoke(Object obj) {
                return C0338qa.w((x0.b) obj);
            }
        }), null, 0L, 6, null);
    }

    public static final float D() {
        return f14553c;
    }

    /* JADX WARN: Code duplicated, block: B:100:0x012d  */
    /* JADX WARN: Code duplicated, block: B:103:0x0139  */
    /* JADX WARN: Code duplicated, block: B:106:0x0200  */
    /* JADX WARN: Code duplicated, block: B:107:0x0202  */
    /* JADX WARN: Code duplicated, block: B:110:0x020b  */
    /* JADX WARN: Code duplicated, block: B:111:0x020d  */
    /* JADX WARN: Code duplicated, block: B:114:0x0215  */
    /* JADX WARN: Code duplicated, block: B:115:0x0217  */
    /* JADX WARN: Code duplicated, block: B:118:0x022b  */
    /* JADX WARN: Code duplicated, block: B:120:0x0231  */
    /* JADX WARN: Code duplicated, block: B:126:0x0246  */
    /* JADX WARN: Code duplicated, block: B:128:0x024c  */
    /* JADX WARN: Code duplicated, block: B:134:0x025d  */
    /* JADX WARN: Code duplicated, block: B:138:0x026d  */
    /* JADX WARN: Code duplicated, block: B:141:0x0291  */
    /* JADX WARN: Code duplicated, block: B:143:0x02a1  */
    /* JADX WARN: Code duplicated, block: B:146:0x02b1  */
    /* JADX WARN: Code duplicated, block: B:148:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:36:0x0061  */
    /* JADX WARN: Code duplicated, block: B:41:0x0070  */
    /* JADX WARN: Code duplicated, block: B:43:0x0074  */
    /* JADX WARN: Code duplicated, block: B:46:0x007a  */
    /* JADX WARN: Code duplicated, block: B:48:0x007f  */
    /* JADX WARN: Code duplicated, block: B:50:0x0083  */
    /* JADX WARN: Code duplicated, block: B:52:0x008b  */
    /* JADX WARN: Code duplicated, block: B:53:0x008e  */
    /* JADX WARN: Code duplicated, block: B:57:0x0098  */
    /* JADX WARN: Code duplicated, block: B:58:0x009d  */
    /* JADX WARN: Code duplicated, block: B:60:0x00a3  */
    /* JADX WARN: Code duplicated, block: B:62:0x00a9  */
    /* JADX WARN: Code duplicated, block: B:63:0x00ac  */
    /* JADX WARN: Code duplicated, block: B:67:0x00bd  */
    /* JADX WARN: Code duplicated, block: B:68:0x00bf  */
    /* JADX WARN: Code duplicated, block: B:71:0x00c8  */
    /* JADX WARN: Code duplicated, block: B:73:0x00cf  */
    /* JADX WARN: Code duplicated, block: B:83:0x00ec A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:84:0x00ee  */
    /* JADX WARN: Code duplicated, block: B:85:0x00f1  */
    /* JADX WARN: Code duplicated, block: B:88:0x00f7  */
    /* JADX WARN: Code duplicated, block: B:90:0x0101  */
    /* JADX WARN: Code duplicated, block: B:93:0x010c  */
    /* JADX WARN: Code duplicated, block: B:94:0x0116  */
    /* JADX WARN: Code duplicated, block: B:96:0x0119  */
    /* JADX WARN: Code duplicated, block: B:98:0x0122  */
    public static final void k(Modifier modifier, long j6, float f6, long j7, int i6, float f7, Composer composer, final int i7, final int i8) {
        Modifier modifier2;
        int i9;
        long jC;
        float fG;
        long j8;
        int i10;
        int iD;
        int i11;
        int i12;
        float f8;
        int i13;
        boolean z6;
        Composer composer2;
        final Modifier modifier3;
        final long j9;
        final float f9;
        final float f10;
        final int i14;
        final long j10;
        d3 d3VarF;
        Modifier modifier4;
        long jE;
        final float f11;
        final int i15;
        final Stroke stroke;
        final n3<Float> n3VarC;
        final n3<Float> n3VarC2;
        final n3<Float> n3VarC3;
        boolean z7;
        boolean z8;
        boolean z9;
        boolean zChanged;
        Object objO;
        final long j11;
        final long j12;
        final float f12;
        int i16;
        Composer composerD = composer.D(333154241);
        int i17 = i8 & 1;
        if (i17 != 0) {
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
            jC = j6;
            i9 |= ((i8 & 2) == 0 && composerD.A(jC)) ? 32 : 16;
        } else {
            jC = j6;
        }
        int i18 = i8 & 4;
        if (i18 == 0) {
            if ((i7 & 384) == 0) {
                fG = f6;
                i9 |= composerD.x(fG) ? 256 : 128;
            }
            if ((i7 & 3072) == 0) {
                j8 = j7;
                if ((i8 & 8) == 0 || !composerD.A(j8)) {
                    i16 = 1024;
                } else {
                    i16 = 2048;
                }
                i9 |= i16;
            } else {
                j8 = j7;
            }
            i10 = i8 & 16;
            if (i10 != 0) {
                if ((i7 & 24576) == 0) {
                    iD = i6;
                    if (composerD.z(iD)) {
                        i11 = 16384;
                    } else {
                        i11 = 8192;
                    }
                    i9 |= i11;
                }
                i12 = i8 & 32;
                if (i12 != 0) {
                    i9 |= 196608;
                    f8 = f7;
                } else {
                    f8 = f7;
                    if ((i7 & 196608) == 0) {
                        if (composerD.x(f8)) {
                            i13 = 131072;
                        } else {
                            i13 = 65536;
                        }
                        i9 |= i13;
                    }
                }
                if ((i9 & 74899) != 74898) {
                    z6 = true;
                } else {
                    z6 = false;
                }
                if (composerD.g(z6, i9 & 1)) {
                    composerD.S();
                    if ((i7 & 1) != 0 || composerD.s()) {
                        if (i17 != 0) {
                            modifier4 = Modifier.INSTANCE;
                        } else {
                            modifier4 = modifier2;
                        }
                        if ((i8 & 2) != 0) {
                            jC = fa.f13268a.c(composerD, 6);
                            i9 &= -113;
                        }
                        if (i18 != 0) {
                            fG = fa.f13268a.g();
                        }
                        if ((i8 & 8) != 0) {
                            jE = fa.f13268a.e(composerD, 6);
                            i9 &= -7169;
                        } else {
                            jE = j8;
                        }
                        if (i10 != 0) {
                            iD = fa.f13268a.d();
                        }
                        if (i12 != 0) {
                            f11 = fa.f13268a.f();
                        } else {
                            f11 = f8;
                        }
                        i15 = iD;
                    } else {
                        composerD.r();
                        if ((i8 & 2) != 0) {
                            i9 &= -113;
                        }
                        if ((i8 & 8) != 0) {
                            i9 &= -7169;
                        }
                        modifier4 = modifier2;
                        f11 = f8;
                        i15 = iD;
                        jE = j8;
                    }
                    composerD.J();
                    if (d.P()) {
                        d.Y(333154241, i9, -1, "androidx.compose.material3.CircularProgressIndicator (ProgressIndicator.kt:630)");
                    }
                    stroke = new Stroke(((u3.d) composerD.p(g1.f())).V1(fG), 0.0f, i15, 0, null, 26, null);
                    q0 q0VarG = v0.g(null, composerD, 0, 1);
                    o0<Float> o0VarA = A();
                    int i19 = q0.f24344f;
                    int i20 = o0.f24317d;
                    n3VarC = v0.c(q0VarG, 0.0f, 1080.0f, o0VarA, null, composerD, i19 | 432 | (i20 << 9), 8);
                    n3VarC2 = v0.c(q0VarG, 0.0f, 360.0f, C(), null, composerD, i19 | 432 | (i20 << 9), 8);
                    n3VarC3 = v0.c(q0VarG, 0.1f, 0.87f, B(), null, composerD, i19 | 432 | (i20 << 9), 8);
                    composer2 = composerD;
                    Modifier modifierR = g3.r(g2.b(modifier4), f14554d);
                    boolean zChanged2 = composer2.changed(n3VarC3);
                    Modifier modifier5 = modifier4;
                    if ((57344 & i9) == 16384) {
                        z7 = true;
                    } else {
                        z7 = false;
                    }
                    boolean z10 = z7 | zChanged2;
                    if ((458752 & i9) == 131072) {
                        z8 = true;
                    } else {
                        z8 = false;
                    }
                    boolean z11 = z10 | z8;
                    if ((i9 & 896) == 256) {
                        z9 = true;
                    } else {
                        z9 = false;
                    }
                    zChanged = z11 | z9 | composer2.changed(n3VarC) | composer2.changed(n3VarC2) | ((((i9 & 7168) ^ 3072) <= 2048 && composer2.A(jE)) || (i9 & 3072) == 2048) | composer2.R(stroke) | ((((i9 & LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA) ^ 48) <= 32 && composer2.A(jC)) || (i9 & 48) == 32);
                    objO = composer2.O();
                    if (!zChanged || objO == Composer.INSTANCE.a()) {
                        j11 = jE;
                        j12 = jC;
                        f12 = fG;
                        objO = new Function1() { // from class: g1.ma
                            public final Object invoke(Object obj) {
                                return C0338qa.m(n3VarC3, i15, f11, f12, n3VarC, n3VarC2, j11, stroke, j12, (f) obj);
                            }
                        };
                        composer2.I(objO);
                    } else {
                        j11 = jE;
                        j12 = jC;
                        f12 = fG;
                    }
                    w.b(modifierR, (Function1) objO, composer2, 0);
                    if (d.P()) {
                        d.X();
                    }
                    modifier3 = modifier5;
                    i14 = i15;
                    f9 = f11;
                    f10 = f12;
                    j10 = j11;
                    j9 = j12;
                } else {
                    composer2 = composerD;
                    composer2.r();
                    modifier3 = modifier2;
                    j9 = jC;
                    f9 = f8;
                    f10 = fG;
                    i14 = iD;
                    j10 = j8;
                }
                d3VarF = composer2.F();
                if (d3VarF != null) {
                    d3VarF.a(new Function2() { // from class: g1.na
                        public final Object invoke(Object obj, Object obj2) {
                            return C0338qa.n(modifier3, j9, f10, j10, i14, f9, i7, i8, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i9 |= 24576;
            iD = i6;
            i12 = i8 & 32;
            if (i12 != 0) {
                i9 |= 196608;
                f8 = f7;
            } else {
                f8 = f7;
                if ((i7 & 196608) == 0) {
                    if (composerD.x(f8)) {
                        i13 = 131072;
                    } else {
                        i13 = 65536;
                    }
                    i9 |= i13;
                }
            }
            if ((i9 & 74899) != 74898) {
                z6 = true;
            } else {
                z6 = false;
            }
            if (composerD.g(z6, i9 & 1)) {
                composerD.S();
                if ((i7 & 1) != 0) {
                    if (i17 != 0) {
                        modifier4 = Modifier.INSTANCE;
                    } else {
                        modifier4 = modifier2;
                    }
                    if ((i8 & 2) != 0) {
                        jC = fa.f13268a.c(composerD, 6);
                        i9 &= -113;
                    }
                    if (i18 != 0) {
                        fG = fa.f13268a.g();
                    }
                    if ((i8 & 8) != 0) {
                        jE = fa.f13268a.e(composerD, 6);
                        i9 &= -7169;
                    } else {
                        jE = j8;
                    }
                    if (i10 != 0) {
                        iD = fa.f13268a.d();
                    }
                    if (i12 != 0) {
                        f11 = fa.f13268a.f();
                    } else {
                        f11 = f8;
                    }
                    i15 = iD;
                } else {
                    if (i17 != 0) {
                        modifier4 = Modifier.INSTANCE;
                    } else {
                        modifier4 = modifier2;
                    }
                    if ((i8 & 2) != 0) {
                        jC = fa.f13268a.c(composerD, 6);
                        i9 &= -113;
                    }
                    if (i18 != 0) {
                        fG = fa.f13268a.g();
                    }
                    if ((i8 & 8) != 0) {
                        jE = fa.f13268a.e(composerD, 6);
                        i9 &= -7169;
                    } else {
                        jE = j8;
                    }
                    if (i10 != 0) {
                        iD = fa.f13268a.d();
                    }
                    if (i12 != 0) {
                        f11 = fa.f13268a.f();
                    } else {
                        f11 = f8;
                    }
                    i15 = iD;
                }
                composerD.J();
                if (d.P()) {
                    d.Y(333154241, i9, -1, "androidx.compose.material3.CircularProgressIndicator (ProgressIndicator.kt:630)");
                }
                stroke = new Stroke(((u3.d) composerD.p(g1.f())).V1(fG), 0.0f, i15, 0, null, 26, null);
                q0 q0VarG2 = v0.g(null, composerD, 0, 1);
                o0<Float> o0VarA2 = A();
                int i110 = q0.f24344f;
                int i21 = o0.f24317d;
                n3VarC = v0.c(q0VarG2, 0.0f, 1080.0f, o0VarA2, null, composerD, i110 | 432 | (i21 << 9), 8);
                n3VarC2 = v0.c(q0VarG2, 0.0f, 360.0f, C(), null, composerD, i110 | 432 | (i21 << 9), 8);
                n3VarC3 = v0.c(q0VarG2, 0.1f, 0.87f, B(), null, composerD, i110 | 432 | (i21 << 9), 8);
                composer2 = composerD;
                Modifier modifierR2 = g3.r(g2.b(modifier4), f14554d);
                boolean zChanged3 = composer2.changed(n3VarC3);
                Modifier modifier6 = modifier4;
                if ((57344 & i9) == 16384) {
                    z7 = true;
                } else {
                    z7 = false;
                }
                boolean z12 = z7 | zChanged3;
                if ((458752 & i9) == 131072) {
                    z8 = true;
                } else {
                    z8 = false;
                }
                boolean z13 = z12 | z8;
                if ((i9 & 896) == 256) {
                    z9 = true;
                } else {
                    z9 = false;
                }
                zChanged = z13 | z9 | composer2.changed(n3VarC) | composer2.changed(n3VarC2) | ((((i9 & 7168) ^ 3072) <= 2048 && composer2.A(jE)) || (i9 & 3072) == 2048) | composer2.R(stroke) | ((((i9 & LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA) ^ 48) <= 32 && composer2.A(jC)) || (i9 & 48) == 32);
                objO = composer2.O();
                if (zChanged) {
                    j11 = jE;
                    j12 = jC;
                    f12 = fG;
                    objO = new Function1() { // from class: g1.ma
                        public final Object invoke(Object obj) {
                            return C0338qa.m(n3VarC3, i15, f11, f12, n3VarC, n3VarC2, j11, stroke, j12, (f) obj);
                        }
                    };
                    composer2.I(objO);
                } else {
                    j11 = jE;
                    j12 = jC;
                    f12 = fG;
                    objO = new Function1() { // from class: g1.ma
                        public final Object invoke(Object obj) {
                            return C0338qa.m(n3VarC3, i15, f11, f12, n3VarC, n3VarC2, j11, stroke, j12, (f) obj);
                        }
                    };
                    composer2.I(objO);
                }
                w.b(modifierR2, (Function1) objO, composer2, 0);
                if (d.P()) {
                    d.X();
                }
                modifier3 = modifier6;
                i14 = i15;
                f9 = f11;
                f10 = f12;
                j10 = j11;
                j9 = j12;
            } else {
                composer2 = composerD;
                composer2.r();
                modifier3 = modifier2;
                j9 = jC;
                f9 = f8;
                f10 = fG;
                i14 = iD;
                j10 = j8;
            }
            d3VarF = composer2.F();
            if (d3VarF != null) {
                d3VarF.a(new Function2() { // from class: g1.na
                    public final Object invoke(Object obj, Object obj2) {
                        return C0338qa.n(modifier3, j9, f10, j10, i14, f9, i7, i8, (Composer) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i9 |= 384;
        fG = f6;
        if ((i7 & 3072) == 0) {
            j8 = j7;
            if ((i8 & 8) == 0) {
                i16 = 1024;
            } else {
                i16 = 1024;
            }
            i9 |= i16;
        } else {
            j8 = j7;
        }
        i10 = i8 & 16;
        if (i10 != 0) {
            if ((i7 & 24576) == 0) {
                iD = i6;
                if (composerD.z(iD)) {
                    i11 = 16384;
                } else {
                    i11 = 8192;
                }
                i9 |= i11;
            }
            i12 = i8 & 32;
            if (i12 != 0) {
                i9 |= 196608;
                f8 = f7;
            } else {
                f8 = f7;
                if ((i7 & 196608) == 0) {
                    if (composerD.x(f8)) {
                        i13 = 131072;
                    } else {
                        i13 = 65536;
                    }
                    i9 |= i13;
                }
            }
            if ((i9 & 74899) != 74898) {
                z6 = true;
            } else {
                z6 = false;
            }
            if (composerD.g(z6, i9 & 1)) {
                composerD.S();
                if ((i7 & 1) != 0) {
                    if (i17 != 0) {
                        modifier4 = Modifier.INSTANCE;
                    } else {
                        modifier4 = modifier2;
                    }
                    if ((i8 & 2) != 0) {
                        jC = fa.f13268a.c(composerD, 6);
                        i9 &= -113;
                    }
                    if (i18 != 0) {
                        fG = fa.f13268a.g();
                    }
                    if ((i8 & 8) != 0) {
                        jE = fa.f13268a.e(composerD, 6);
                        i9 &= -7169;
                    } else {
                        jE = j8;
                    }
                    if (i10 != 0) {
                        iD = fa.f13268a.d();
                    }
                    if (i12 != 0) {
                        f11 = fa.f13268a.f();
                    } else {
                        f11 = f8;
                    }
                    i15 = iD;
                } else {
                    if (i17 != 0) {
                        modifier4 = Modifier.INSTANCE;
                    } else {
                        modifier4 = modifier2;
                    }
                    if ((i8 & 2) != 0) {
                        jC = fa.f13268a.c(composerD, 6);
                        i9 &= -113;
                    }
                    if (i18 != 0) {
                        fG = fa.f13268a.g();
                    }
                    if ((i8 & 8) != 0) {
                        jE = fa.f13268a.e(composerD, 6);
                        i9 &= -7169;
                    } else {
                        jE = j8;
                    }
                    if (i10 != 0) {
                        iD = fa.f13268a.d();
                    }
                    if (i12 != 0) {
                        f11 = fa.f13268a.f();
                    } else {
                        f11 = f8;
                    }
                    i15 = iD;
                }
                composerD.J();
                if (d.P()) {
                    d.Y(333154241, i9, -1, "androidx.compose.material3.CircularProgressIndicator (ProgressIndicator.kt:630)");
                }
                stroke = new Stroke(((u3.d) composerD.p(g1.f())).V1(fG), 0.0f, i15, 0, null, 26, null);
                q0 q0VarG3 = v0.g(null, composerD, 0, 1);
                o0<Float> o0VarA3 = A();
                int i111 = q0.f24344f;
                int i22 = o0.f24317d;
                n3VarC = v0.c(q0VarG3, 0.0f, 1080.0f, o0VarA3, null, composerD, i111 | 432 | (i22 << 9), 8);
                n3VarC2 = v0.c(q0VarG3, 0.0f, 360.0f, C(), null, composerD, i111 | 432 | (i22 << 9), 8);
                n3VarC3 = v0.c(q0VarG3, 0.1f, 0.87f, B(), null, composerD, i111 | 432 | (i22 << 9), 8);
                composer2 = composerD;
                Modifier modifierR3 = g3.r(g2.b(modifier4), f14554d);
                boolean zChanged4 = composer2.changed(n3VarC3);
                Modifier modifier7 = modifier4;
                if ((57344 & i9) == 16384) {
                    z7 = true;
                } else {
                    z7 = false;
                }
                boolean z14 = z7 | zChanged4;
                if ((458752 & i9) == 131072) {
                    z8 = true;
                } else {
                    z8 = false;
                }
                boolean z15 = z14 | z8;
                if ((i9 & 896) == 256) {
                    z9 = true;
                } else {
                    z9 = false;
                }
                zChanged = z15 | z9 | composer2.changed(n3VarC) | composer2.changed(n3VarC2) | ((((i9 & 7168) ^ 3072) <= 2048 && composer2.A(jE)) || (i9 & 3072) == 2048) | composer2.R(stroke) | ((((i9 & LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA) ^ 48) <= 32 && composer2.A(jC)) || (i9 & 48) == 32);
                objO = composer2.O();
                if (zChanged) {
                    j11 = jE;
                    j12 = jC;
                    f12 = fG;
                    objO = new Function1() { // from class: g1.ma
                        public final Object invoke(Object obj) {
                            return C0338qa.m(n3VarC3, i15, f11, f12, n3VarC, n3VarC2, j11, stroke, j12, (f) obj);
                        }
                    };
                    composer2.I(objO);
                } else {
                    j11 = jE;
                    j12 = jC;
                    f12 = fG;
                    objO = new Function1() { // from class: g1.ma
                        public final Object invoke(Object obj) {
                            return C0338qa.m(n3VarC3, i15, f11, f12, n3VarC, n3VarC2, j11, stroke, j12, (f) obj);
                        }
                    };
                    composer2.I(objO);
                }
                w.b(modifierR3, (Function1) objO, composer2, 0);
                if (d.P()) {
                    d.X();
                }
                modifier3 = modifier7;
                i14 = i15;
                f9 = f11;
                f10 = f12;
                j10 = j11;
                j9 = j12;
            } else {
                composer2 = composerD;
                composer2.r();
                modifier3 = modifier2;
                j9 = jC;
                f9 = f8;
                f10 = fG;
                i14 = iD;
                j10 = j8;
            }
            d3VarF = composer2.F();
            if (d3VarF != null) {
                d3VarF.a(new Function2() { // from class: g1.na
                    public final Object invoke(Object obj, Object obj2) {
                        return C0338qa.n(modifier3, j9, f10, j10, i14, f9, i7, i8, (Composer) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i9 |= 24576;
        iD = i6;
        i12 = i8 & 32;
        if (i12 != 0) {
            i9 |= 196608;
            f8 = f7;
        } else {
            f8 = f7;
            if ((i7 & 196608) == 0) {
                if (composerD.x(f8)) {
                    i13 = 131072;
                } else {
                    i13 = 65536;
                }
                i9 |= i13;
            }
        }
        if ((i9 & 74899) != 74898) {
            z6 = true;
        } else {
            z6 = false;
        }
        if (composerD.g(z6, i9 & 1)) {
            composerD.S();
            if ((i7 & 1) != 0) {
                if (i17 != 0) {
                    modifier4 = Modifier.INSTANCE;
                } else {
                    modifier4 = modifier2;
                }
                if ((i8 & 2) != 0) {
                    jC = fa.f13268a.c(composerD, 6);
                    i9 &= -113;
                }
                if (i18 != 0) {
                    fG = fa.f13268a.g();
                }
                if ((i8 & 8) != 0) {
                    jE = fa.f13268a.e(composerD, 6);
                    i9 &= -7169;
                } else {
                    jE = j8;
                }
                if (i10 != 0) {
                    iD = fa.f13268a.d();
                }
                if (i12 != 0) {
                    f11 = fa.f13268a.f();
                } else {
                    f11 = f8;
                }
                i15 = iD;
            } else {
                if (i17 != 0) {
                    modifier4 = Modifier.INSTANCE;
                } else {
                    modifier4 = modifier2;
                }
                if ((i8 & 2) != 0) {
                    jC = fa.f13268a.c(composerD, 6);
                    i9 &= -113;
                }
                if (i18 != 0) {
                    fG = fa.f13268a.g();
                }
                if ((i8 & 8) != 0) {
                    jE = fa.f13268a.e(composerD, 6);
                    i9 &= -7169;
                } else {
                    jE = j8;
                }
                if (i10 != 0) {
                    iD = fa.f13268a.d();
                }
                if (i12 != 0) {
                    f11 = fa.f13268a.f();
                } else {
                    f11 = f8;
                }
                i15 = iD;
            }
            composerD.J();
            if (d.P()) {
                d.Y(333154241, i9, -1, "androidx.compose.material3.CircularProgressIndicator (ProgressIndicator.kt:630)");
            }
            stroke = new Stroke(((u3.d) composerD.p(g1.f())).V1(fG), 0.0f, i15, 0, null, 26, null);
            q0 q0VarG4 = v0.g(null, composerD, 0, 1);
            o0<Float> o0VarA4 = A();
            int i112 = q0.f24344f;
            int i23 = o0.f24317d;
            n3VarC = v0.c(q0VarG4, 0.0f, 1080.0f, o0VarA4, null, composerD, i112 | 432 | (i23 << 9), 8);
            n3VarC2 = v0.c(q0VarG4, 0.0f, 360.0f, C(), null, composerD, i112 | 432 | (i23 << 9), 8);
            n3VarC3 = v0.c(q0VarG4, 0.1f, 0.87f, B(), null, composerD, i112 | 432 | (i23 << 9), 8);
            composer2 = composerD;
            Modifier modifierR4 = g3.r(g2.b(modifier4), f14554d);
            boolean zChanged5 = composer2.changed(n3VarC3);
            Modifier modifier8 = modifier4;
            if ((57344 & i9) == 16384) {
                z7 = true;
            } else {
                z7 = false;
            }
            boolean z16 = z7 | zChanged5;
            if ((458752 & i9) == 131072) {
                z8 = true;
            } else {
                z8 = false;
            }
            boolean z17 = z16 | z8;
            if ((i9 & 896) == 256) {
                z9 = true;
            } else {
                z9 = false;
            }
            zChanged = z17 | z9 | composer2.changed(n3VarC) | composer2.changed(n3VarC2) | ((((i9 & 7168) ^ 3072) <= 2048 && composer2.A(jE)) || (i9 & 3072) == 2048) | composer2.R(stroke) | ((((i9 & LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA) ^ 48) <= 32 && composer2.A(jC)) || (i9 & 48) == 32);
            objO = composer2.O();
            if (zChanged) {
                j11 = jE;
                j12 = jC;
                f12 = fG;
                objO = new Function1() { // from class: g1.ma
                    public final Object invoke(Object obj) {
                        return C0338qa.m(n3VarC3, i15, f11, f12, n3VarC, n3VarC2, j11, stroke, j12, (f) obj);
                    }
                };
                composer2.I(objO);
            } else {
                j11 = jE;
                j12 = jC;
                f12 = fG;
                objO = new Function1() { // from class: g1.ma
                    public final Object invoke(Object obj) {
                        return C0338qa.m(n3VarC3, i15, f11, f12, n3VarC, n3VarC2, j11, stroke, j12, (f) obj);
                    }
                };
                composer2.I(objO);
            }
            w.b(modifierR4, (Function1) objO, composer2, 0);
            if (d.P()) {
                d.X();
            }
            modifier3 = modifier8;
            i14 = i15;
            f9 = f11;
            f10 = f12;
            j10 = j11;
            j9 = j12;
        } else {
            composer2 = composerD;
            composer2.r();
            modifier3 = modifier2;
            j9 = jC;
            f9 = f8;
            f10 = fG;
            i14 = iD;
            j10 = j8;
        }
        d3VarF = composer2.F();
        if (d3VarF != null) {
            d3VarF.a(new Function2() { // from class: g1.na
                public final Object invoke(Object obj, Object obj2) {
                    return C0338qa.n(modifier3, j9, f10, j10, i14, f9, i7, i8, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX WARN: Code duplicated, block: B:101:0x0152  */
    /* JADX WARN: Code duplicated, block: B:103:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:37:0x0063  */
    /* JADX WARN: Code duplicated, block: B:39:0x0067  */
    /* JADX WARN: Code duplicated, block: B:41:0x006f  */
    /* JADX WARN: Code duplicated, block: B:42:0x0072  */
    /* JADX WARN: Code duplicated, block: B:45:0x0078  */
    /* JADX WARN: Code duplicated, block: B:48:0x007e  */
    /* JADX WARN: Code duplicated, block: B:50:0x0083  */
    /* JADX WARN: Code duplicated, block: B:52:0x0087  */
    /* JADX WARN: Code duplicated, block: B:54:0x008f  */
    /* JADX WARN: Code duplicated, block: B:55:0x0092  */
    /* JADX WARN: Code duplicated, block: B:59:0x009b  */
    /* JADX WARN: Code duplicated, block: B:60:0x009d  */
    /* JADX WARN: Code duplicated, block: B:63:0x00a6  */
    /* JADX WARN: Code duplicated, block: B:65:0x00ad  */
    /* JADX WARN: Code duplicated, block: B:77:0x00c9 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:78:0x00cb  */
    /* JADX WARN: Code duplicated, block: B:79:0x00ce  */
    /* JADX WARN: Code duplicated, block: B:82:0x00d4  */
    /* JADX WARN: Code duplicated, block: B:84:0x00de  */
    /* JADX WARN: Code duplicated, block: B:87:0x00e9  */
    /* JADX WARN: Code duplicated, block: B:89:0x00f4  */
    /* JADX WARN: Code duplicated, block: B:90:0x00ff  */
    /* JADX WARN: Code duplicated, block: B:93:0x010c  */
    /* JADX WARN: Code duplicated, block: B:96:0x0139  */
    /* JADX WARN: Code duplicated, block: B:98:0x0142  */
    @Deprecated(level = DeprecationLevel.HIDDEN, message = "Use the overload that takes `gapSize`", replaceWith = @ReplaceWith(expression = "CircularProgressIndicator(modifier, color, strokeWidth, trackColor, strokeCap, gapSize)", imports = {}))
    public static final /* synthetic */ void l(Modifier modifier, long j6, float f6, long j7, int i6, Composer composer, final int i7, final int i8) {
        Modifier modifier2;
        int i9;
        long jC;
        float fG;
        long jE;
        int i10;
        int iD;
        int i11;
        boolean z6;
        Composer composer2;
        final Modifier modifier3;
        final long j8;
        final float f7;
        final long j9;
        final int i12;
        d3 d3VarF;
        Modifier modifier4;
        float f8;
        Modifier modifier5;
        long j10;
        Composer composerD = composer.D(-115871647);
        int i13 = i8 & 1;
        if (i13 != 0) {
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
            if ((i8 & 2) == 0) {
                jC = j6;
                int i14 = composerD.A(jC) ? 32 : 16;
                i9 |= i14;
            } else {
                jC = j6;
            }
            i9 |= i14;
        } else {
            jC = j6;
        }
        int i15 = i8 & 4;
        if (i15 == 0) {
            if ((i7 & 384) == 0) {
                fG = f6;
                i9 |= composerD.x(fG) ? 256 : 128;
            }
            if ((i7 & 3072) == 0) {
                if ((i8 & 8) == 0) {
                    jE = j7;
                    int i16 = composerD.A(jE) ? 2048 : 1024;
                    i9 |= i16;
                } else {
                    jE = j7;
                }
                i9 |= i16;
            } else {
                jE = j7;
            }
            i10 = i8 & 16;
            if (i10 != 0) {
                if ((i7 & 24576) == 0) {
                    iD = i6;
                    if (composerD.z(iD)) {
                        i11 = 16384;
                    } else {
                        i11 = 8192;
                    }
                    i9 |= i11;
                }
                if ((i9 & 9363) != 9362) {
                    z6 = true;
                } else {
                    z6 = false;
                }
                if (composerD.g(z6, i9 & 1)) {
                    composerD.S();
                    if ((i7 & 1) != 0 || composerD.s()) {
                        if (i13 != 0) {
                            modifier4 = Modifier.INSTANCE;
                        } else {
                            modifier4 = modifier2;
                        }
                        if ((i8 & 2) != 0) {
                            jC = fa.f13268a.c(composerD, 6);
                            i9 &= -113;
                        }
                        if (i15 != 0) {
                            fG = fa.f13268a.g();
                        }
                        if ((i8 & 8) != 0) {
                            jE = fa.f13268a.e(composerD, 6);
                            i9 &= -7169;
                        }
                        if (i10 != 0) {
                            iD = fa.f13268a.d();
                            f8 = fG;
                            j10 = jE;
                            modifier5 = modifier4;
                        } else {
                            f8 = fG;
                            modifier5 = modifier4;
                        }
                        long j11 = jC;
                        composerD.J();
                        if (d.P()) {
                            d.Y(-115871647, i9, -1, "androidx.compose.material3.CircularProgressIndicator (ProgressIndicator.kt:594)");
                        }
                        composer2 = composerD;
                        k(modifier5, j11, f8, j10, iD, fa.f13268a.f(), composer2, (i9 & 14) | 196608 | (i9 & LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA) | (i9 & 896) | (i9 & 7168) | (57344 & i9), 0);
                        if (d.P()) {
                            d.X();
                        }
                        modifier3 = modifier5;
                        j8 = j11;
                        f7 = f8;
                        j9 = j10;
                        i12 = iD;
                    } else {
                        composerD.r();
                        if ((i8 & 2) != 0) {
                            i9 &= -113;
                        }
                        if ((i8 & 8) != 0) {
                            i9 &= -7169;
                        }
                        f8 = fG;
                        modifier5 = modifier2;
                    }
                    j10 = jE;
                    long j12 = jC;
                    composerD.J();
                    if (d.P()) {
                        d.Y(-115871647, i9, -1, "androidx.compose.material3.CircularProgressIndicator (ProgressIndicator.kt:594)");
                    }
                    composer2 = composerD;
                    k(modifier5, j12, f8, j10, iD, fa.f13268a.f(), composer2, (i9 & 14) | 196608 | (i9 & LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA) | (i9 & 896) | (i9 & 7168) | (57344 & i9), 0);
                    if (d.P()) {
                        d.X();
                    }
                    modifier3 = modifier5;
                    j8 = j12;
                    f7 = f8;
                    j9 = j10;
                    i12 = iD;
                } else {
                    composer2 = composerD;
                    composer2.r();
                    modifier3 = modifier2;
                    j8 = jC;
                    f7 = fG;
                    j9 = jE;
                    i12 = iD;
                }
                d3VarF = composer2.F();
                if (d3VarF != null) {
                    d3VarF.a(new Function2() { // from class: g1.la
                        public final Object invoke(Object obj, Object obj2) {
                            return C0338qa.o(modifier3, j8, f7, j9, i12, i7, i8, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i9 |= 24576;
            iD = i6;
            if ((i9 & 9363) != 9362) {
                z6 = true;
            } else {
                z6 = false;
            }
            if (composerD.g(z6, i9 & 1)) {
                composerD.S();
                if ((i7 & 1) != 0) {
                    if (i13 != 0) {
                        modifier4 = Modifier.INSTANCE;
                    } else {
                        modifier4 = modifier2;
                    }
                    if ((i8 & 2) != 0) {
                        jC = fa.f13268a.c(composerD, 6);
                        i9 &= -113;
                    }
                    if (i15 != 0) {
                        fG = fa.f13268a.g();
                    }
                    if ((i8 & 8) != 0) {
                        jE = fa.f13268a.e(composerD, 6);
                        i9 &= -7169;
                    }
                    if (i10 != 0) {
                        iD = fa.f13268a.d();
                        f8 = fG;
                        j10 = jE;
                        modifier5 = modifier4;
                    } else {
                        f8 = fG;
                        modifier5 = modifier4;
                        j10 = jE;
                    }
                } else {
                    if (i13 != 0) {
                        modifier4 = Modifier.INSTANCE;
                    } else {
                        modifier4 = modifier2;
                    }
                    if ((i8 & 2) != 0) {
                        jC = fa.f13268a.c(composerD, 6);
                        i9 &= -113;
                    }
                    if (i15 != 0) {
                        fG = fa.f13268a.g();
                    }
                    if ((i8 & 8) != 0) {
                        jE = fa.f13268a.e(composerD, 6);
                        i9 &= -7169;
                    }
                    if (i10 != 0) {
                        iD = fa.f13268a.d();
                        f8 = fG;
                        j10 = jE;
                        modifier5 = modifier4;
                    } else {
                        f8 = fG;
                        modifier5 = modifier4;
                        j10 = jE;
                    }
                }
                long j13 = jC;
                composerD.J();
                if (d.P()) {
                    d.Y(-115871647, i9, -1, "androidx.compose.material3.CircularProgressIndicator (ProgressIndicator.kt:594)");
                }
                composer2 = composerD;
                k(modifier5, j13, f8, j10, iD, fa.f13268a.f(), composer2, (i9 & 14) | 196608 | (i9 & LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA) | (i9 & 896) | (i9 & 7168) | (57344 & i9), 0);
                if (d.P()) {
                    d.X();
                }
                modifier3 = modifier5;
                j8 = j13;
                f7 = f8;
                j9 = j10;
                i12 = iD;
            } else {
                composer2 = composerD;
                composer2.r();
                modifier3 = modifier2;
                j8 = jC;
                f7 = fG;
                j9 = jE;
                i12 = iD;
            }
            d3VarF = composer2.F();
            if (d3VarF != null) {
                d3VarF.a(new Function2() { // from class: g1.la
                    public final Object invoke(Object obj, Object obj2) {
                        return C0338qa.o(modifier3, j8, f7, j9, i12, i7, i8, (Composer) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i9 |= 384;
        fG = f6;
        if ((i7 & 3072) == 0) {
            if ((i8 & 8) == 0) {
                jE = j7;
                if (composerD.A(jE)) {
                }
                i9 |= i16;
            } else {
                jE = j7;
            }
            i9 |= i16;
        } else {
            jE = j7;
        }
        i10 = i8 & 16;
        if (i10 != 0) {
            if ((i7 & 24576) == 0) {
                iD = i6;
                if (composerD.z(iD)) {
                    i11 = 16384;
                } else {
                    i11 = 8192;
                }
                i9 |= i11;
            }
            if ((i9 & 9363) != 9362) {
                z6 = true;
            } else {
                z6 = false;
            }
            if (composerD.g(z6, i9 & 1)) {
                composerD.S();
                if ((i7 & 1) != 0) {
                    if (i13 != 0) {
                        modifier4 = Modifier.INSTANCE;
                    } else {
                        modifier4 = modifier2;
                    }
                    if ((i8 & 2) != 0) {
                        jC = fa.f13268a.c(composerD, 6);
                        i9 &= -113;
                    }
                    if (i15 != 0) {
                        fG = fa.f13268a.g();
                    }
                    if ((i8 & 8) != 0) {
                        jE = fa.f13268a.e(composerD, 6);
                        i9 &= -7169;
                    }
                    if (i10 != 0) {
                        iD = fa.f13268a.d();
                        f8 = fG;
                        j10 = jE;
                        modifier5 = modifier4;
                    } else {
                        f8 = fG;
                        modifier5 = modifier4;
                        j10 = jE;
                    }
                } else {
                    if (i13 != 0) {
                        modifier4 = Modifier.INSTANCE;
                    } else {
                        modifier4 = modifier2;
                    }
                    if ((i8 & 2) != 0) {
                        jC = fa.f13268a.c(composerD, 6);
                        i9 &= -113;
                    }
                    if (i15 != 0) {
                        fG = fa.f13268a.g();
                    }
                    if ((i8 & 8) != 0) {
                        jE = fa.f13268a.e(composerD, 6);
                        i9 &= -7169;
                    }
                    if (i10 != 0) {
                        iD = fa.f13268a.d();
                        f8 = fG;
                        j10 = jE;
                        modifier5 = modifier4;
                    } else {
                        f8 = fG;
                        modifier5 = modifier4;
                        j10 = jE;
                    }
                }
                long j14 = jC;
                composerD.J();
                if (d.P()) {
                    d.Y(-115871647, i9, -1, "androidx.compose.material3.CircularProgressIndicator (ProgressIndicator.kt:594)");
                }
                composer2 = composerD;
                k(modifier5, j14, f8, j10, iD, fa.f13268a.f(), composer2, (i9 & 14) | 196608 | (i9 & LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA) | (i9 & 896) | (i9 & 7168) | (57344 & i9), 0);
                if (d.P()) {
                    d.X();
                }
                modifier3 = modifier5;
                j8 = j14;
                f7 = f8;
                j9 = j10;
                i12 = iD;
            } else {
                composer2 = composerD;
                composer2.r();
                modifier3 = modifier2;
                j8 = jC;
                f7 = fG;
                j9 = jE;
                i12 = iD;
            }
            d3VarF = composer2.F();
            if (d3VarF != null) {
                d3VarF.a(new Function2() { // from class: g1.la
                    public final Object invoke(Object obj, Object obj2) {
                        return C0338qa.o(modifier3, j8, f7, j9, i12, i7, i8, (Composer) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i9 |= 24576;
        iD = i6;
        if ((i9 & 9363) != 9362) {
            z6 = true;
        } else {
            z6 = false;
        }
        if (composerD.g(z6, i9 & 1)) {
            composerD.S();
            if ((i7 & 1) != 0) {
                if (i13 != 0) {
                    modifier4 = Modifier.INSTANCE;
                } else {
                    modifier4 = modifier2;
                }
                if ((i8 & 2) != 0) {
                    jC = fa.f13268a.c(composerD, 6);
                    i9 &= -113;
                }
                if (i15 != 0) {
                    fG = fa.f13268a.g();
                }
                if ((i8 & 8) != 0) {
                    jE = fa.f13268a.e(composerD, 6);
                    i9 &= -7169;
                }
                if (i10 != 0) {
                    iD = fa.f13268a.d();
                    f8 = fG;
                    j10 = jE;
                    modifier5 = modifier4;
                } else {
                    f8 = fG;
                    modifier5 = modifier4;
                    j10 = jE;
                }
            } else {
                if (i13 != 0) {
                    modifier4 = Modifier.INSTANCE;
                } else {
                    modifier4 = modifier2;
                }
                if ((i8 & 2) != 0) {
                    jC = fa.f13268a.c(composerD, 6);
                    i9 &= -113;
                }
                if (i15 != 0) {
                    fG = fa.f13268a.g();
                }
                if ((i8 & 8) != 0) {
                    jE = fa.f13268a.e(composerD, 6);
                    i9 &= -7169;
                }
                if (i10 != 0) {
                    iD = fa.f13268a.d();
                    f8 = fG;
                    j10 = jE;
                    modifier5 = modifier4;
                } else {
                    f8 = fG;
                    modifier5 = modifier4;
                    j10 = jE;
                }
            }
            long j15 = jC;
            composerD.J();
            if (d.P()) {
                d.Y(-115871647, i9, -1, "androidx.compose.material3.CircularProgressIndicator (ProgressIndicator.kt:594)");
            }
            composer2 = composerD;
            k(modifier5, j15, f8, j10, iD, fa.f13268a.f(), composer2, (i9 & 14) | 196608 | (i9 & LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA) | (i9 & 896) | (i9 & 7168) | (57344 & i9), 0);
            if (d.P()) {
                d.X();
            }
            modifier3 = modifier5;
            j8 = j15;
            f7 = f8;
            j9 = j10;
            i12 = iD;
        } else {
            composer2 = composerD;
            composer2.r();
            modifier3 = modifier2;
            j8 = jC;
            f7 = fG;
            j9 = jE;
            i12 = iD;
        }
        d3VarF = composer2.F();
        if (d3VarF != null) {
            d3VarF.a(new Function2() { // from class: g1.la
                public final Object invoke(Object obj, Object obj2) {
                    return C0338qa.o(modifier3, j8, f7, j9, i12, i7, i8, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit m(n3 n3Var, int i6, float f6, float f7, n3 n3Var2, n3 n3Var3, long j6, Stroke stroke, long j7, f fVar) {
        float fFloatValue = ((Number) n3Var.getValue()).floatValue() * 360.0f;
        if (!z1.e(i6, z1.INSTANCE.a()) && Float.intBitsToFloat((int) (fVar.b() & 4294967295L)) <= Float.intBitsToFloat((int) (fVar.b() >> 32))) {
            f6 = h.h(f6 + f7);
        }
        float fA0 = (f6 / ((float) (((double) fVar.A0(Float.intBitsToFloat((int) (fVar.b() >> 32)))) * 3.141592653589793d))) * 360.0f;
        float fFloatValue2 = ((Number) n3Var2.getValue()).floatValue() + ((Number) n3Var3.getValue()).floatValue();
        long jH0 = fVar.H0();
        g2.d drawContext = fVar.getDrawContext();
        long jB = drawContext.b();
        drawContext.e().u();
        try {
            drawContext.getTransform().g(fFloatValue2, jH0);
            x(fVar, fFloatValue + Math.min(fFloatValue, fA0), (360.0f - fFloatValue) - (Math.min(fFloatValue, fA0) * 2), j6, stroke);
            y(fVar, 0.0f, fFloatValue, j7, stroke);
            return Unit.INSTANCE;
        } finally {
            drawContext.e().n();
            drawContext.f(jB);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit n(Modifier modifier, long j6, float f6, long j7, int i6, float f7, int i7, int i8, Composer composer, int i9) {
        k(modifier, j6, f6, j7, i6, f7, composer, k2.a(i7 | 1), i8);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit o(Modifier modifier, long j6, float f6, long j7, int i6, int i7, int i8, Composer composer, int i9) {
        l(modifier, j6, f6, j7, i6, composer, k2.a(i7 | 1), i8);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Code duplicated, block: B:101:0x0116  */
    /* JADX WARN: Code duplicated, block: B:104:0x0122  */
    /* JADX WARN: Code duplicated, block: B:106:0x012c  */
    /* JADX WARN: Code duplicated, block: B:107:0x0133  */
    /* JADX WARN: Code duplicated, block: B:109:0x0136  */
    /* JADX WARN: Code duplicated, block: B:112:0x0140  */
    /* JADX WARN: Code duplicated, block: B:114:0x0148  */
    /* JADX WARN: Code duplicated, block: B:116:0x014e  */
    /* JADX WARN: Code duplicated, block: B:122:0x015d  */
    /* JADX WARN: Code duplicated, block: B:123:0x015f  */
    /* JADX WARN: Code duplicated, block: B:126:0x0167  */
    /* JADX WARN: Code duplicated, block: B:128:0x016f  */
    /* JADX WARN: Code duplicated, block: B:131:0x0183  */
    /* JADX WARN: Code duplicated, block: B:134:0x018f  */
    /* JADX WARN: Code duplicated, block: B:137:0x019d  */
    /* JADX WARN: Code duplicated, block: B:138:0x019f  */
    /* JADX WARN: Code duplicated, block: B:141:0x01a6  */
    /* JADX WARN: Code duplicated, block: B:143:0x01ae  */
    /* JADX WARN: Code duplicated, block: B:146:0x01ca  */
    /* JADX WARN: Code duplicated, block: B:148:0x01d2  */
    /* JADX WARN: Code duplicated, block: B:151:0x01f0  */
    /* JADX WARN: Code duplicated, block: B:152:0x01f2  */
    /* JADX WARN: Code duplicated, block: B:155:0x01fa  */
    /* JADX WARN: Code duplicated, block: B:156:0x01fc  */
    /* JADX WARN: Code duplicated, block: B:159:0x020b  */
    /* JADX WARN: Code duplicated, block: B:161:0x0211  */
    /* JADX WARN: Code duplicated, block: B:167:0x0221  */
    /* JADX WARN: Code duplicated, block: B:169:0x0227  */
    /* JADX WARN: Code duplicated, block: B:175:0x0238  */
    /* JADX WARN: Code duplicated, block: B:177:0x023e  */
    /* JADX WARN: Code duplicated, block: B:183:0x024b  */
    /* JADX WARN: Code duplicated, block: B:187:0x025b  */
    /* JADX WARN: Code duplicated, block: B:190:0x0279  */
    /* JADX WARN: Code duplicated, block: B:192:0x0285  */
    /* JADX WARN: Code duplicated, block: B:195:0x0296  */
    /* JADX WARN: Code duplicated, block: B:197:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:26:0x0043  */
    /* JADX WARN: Code duplicated, block: B:31:0x0052  */
    /* JADX WARN: Code duplicated, block: B:33:0x0056  */
    /* JADX WARN: Code duplicated, block: B:36:0x005c  */
    /* JADX WARN: Code duplicated, block: B:41:0x006b  */
    /* JADX WARN: Code duplicated, block: B:43:0x006f  */
    /* JADX WARN: Code duplicated, block: B:46:0x0075  */
    /* JADX WARN: Code duplicated, block: B:48:0x007a  */
    /* JADX WARN: Code duplicated, block: B:50:0x007e  */
    /* JADX WARN: Code duplicated, block: B:52:0x0086  */
    /* JADX WARN: Code duplicated, block: B:53:0x0089  */
    /* JADX WARN: Code duplicated, block: B:57:0x0093  */
    /* JADX WARN: Code duplicated, block: B:58:0x0098  */
    /* JADX WARN: Code duplicated, block: B:60:0x009e  */
    /* JADX WARN: Code duplicated, block: B:62:0x00a4  */
    /* JADX WARN: Code duplicated, block: B:63:0x00a7  */
    /* JADX WARN: Code duplicated, block: B:67:0x00b1  */
    /* JADX WARN: Code duplicated, block: B:69:0x00b7  */
    /* JADX WARN: Code duplicated, block: B:72:0x00c0  */
    /* JADX WARN: Code duplicated, block: B:74:0x00c5  */
    /* JADX WARN: Code duplicated, block: B:77:0x00d2  */
    /* JADX WARN: Code duplicated, block: B:78:0x00d4  */
    /* JADX WARN: Code duplicated, block: B:81:0x00dd  */
    /* JADX WARN: Code duplicated, block: B:83:0x00e4  */
    /* JADX WARN: Code duplicated, block: B:96:0x010b A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:97:0x010d  */
    /* JADX WARN: Code duplicated, block: B:98:0x0110  */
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
    public static final void p(final Function0<Float> function0, Modifier modifier, long j6, long j7, int i6, float f6, Function1<? super f, Unit> function1, Composer composer, final int i7, final int i8) {
        int i9;
        Modifier modifier2;
        final long jH;
        long jK;
        int i10;
        int i11;
        int i12;
        int i13;
        float fI;
        int i14;
        boolean z6;
        boolean z7;
        final float f7;
        Modifier modifier3;
        final int i15;
        final long j8;
        final long j9;
        final Function1<? super f, Unit> function2;
        d3 d3VarF;
        final int iJ;
        Function1<? super f, Unit> function3;
        final float f8;
        final int i16;
        boolean z8;
        boolean z9;
        Object objO;
        boolean z10;
        Object objO2;
        final Function0 function4;
        boolean zChanged;
        Object objO3;
        boolean z11;
        boolean z12;
        boolean z13;
        Object objO4;
        final Function1<? super f, Unit> function5;
        final long j10;
        int i17;
        int i18;
        int i19;
        Composer composerD = composer.D(-339970038);
        if ((i8 & 1) != 0) {
            i9 = i7 | 6;
        } else if ((i7 & 6) == 0) {
            i9 = (composerD.R(function0) ? 4 : 2) | i7;
        } else {
            i9 = i7;
        }
        int i20 = i8 & 2;
        if (i20 == 0) {
            if ((i7 & 48) == 0) {
                modifier2 = modifier;
                i9 |= composerD.changed(modifier2) ? 32 : 16;
            }
            if ((i7 & 384) == 0) {
                jH = j6;
                if ((i8 & 4) == 0 || !composerD.A(jH)) {
                    i19 = 128;
                } else {
                    i19 = 256;
                }
                i9 |= i19;
            } else {
                jH = j6;
            }
            if ((i7 & 3072) == 0) {
                jK = j7;
                if ((i8 & 8) == 0 || !composerD.A(jK)) {
                    i18 = 1024;
                } else {
                    i18 = 2048;
                }
                i9 |= i18;
            } else {
                jK = j7;
            }
            i10 = i8 & 16;
            if (i10 != 0) {
                if ((i7 & 24576) == 0) {
                    i11 = i6;
                    if (composerD.z(i11)) {
                        i12 = 16384;
                    } else {
                        i12 = 8192;
                    }
                    i9 |= i12;
                }
                i13 = i8 & 32;
                if (i13 != 0) {
                    i9 |= 196608;
                    fI = f6;
                } else {
                    fI = f6;
                    if ((i7 & 196608) == 0) {
                        if (composerD.x(fI)) {
                            i14 = 131072;
                        } else {
                            i14 = 65536;
                        }
                        i9 |= i14;
                    }
                }
                if ((i7 & 1572864) != 0) {
                    if ((i8 & 64) == 0 || !composerD.R(function1)) {
                        i17 = 524288;
                    } else {
                        i17 = 1048576;
                    }
                    i9 |= i17;
                }
                z6 = true;
                if ((i9 & 599187) != 599186) {
                    z7 = true;
                } else {
                    z7 = false;
                }
                if (composerD.g(z7, i9 & 1)) {
                    composerD.S();
                    if ((i7 & 1) != 0 || composerD.s()) {
                        if (i20 != 0) {
                            modifier3 = Modifier.INSTANCE;
                        } else {
                            modifier3 = modifier2;
                        }
                        if ((i8 & 4) != 0) {
                            jH = fa.f13268a.h(composerD, 6);
                            i9 &= -897;
                        }
                        if ((i8 & 8) != 0) {
                            jK = fa.f13268a.k(composerD, 6);
                            i9 &= -7169;
                        }
                        if (i10 != 0) {
                            iJ = fa.f13268a.j();
                        } else {
                            iJ = i11;
                        }
                        if (i13 != 0) {
                            fI = fa.f13268a.i();
                        }
                        if ((i8 & 64) != 0) {
                            boolean z14 = (((i9 & 896) ^ 384) <= 256 && composerD.A(jH)) || (i9 & 384) == 256;
                            if ((57344 & i9) == 16384) {
                                z8 = true;
                            } else {
                                z8 = false;
                            }
                            z9 = z14 | z8;
                            objO = composerD.O();
                            if (z9 || objO == Composer.INSTANCE.a()) {
                                objO = new Function1() { // from class: g1.ga
                                    public final Object invoke(Object obj) {
                                        return C0338qa.r(jH, iJ, (f) obj);
                                    }
                                };
                                composerD.I(objO);
                            }
                            function3 = (Function1) objO;
                            i9 &= -3670017;
                        } else {
                            function3 = function1;
                        }
                        f8 = fI;
                        i16 = iJ;
                    } else {
                        composerD.r();
                        if ((i8 & 4) != 0) {
                            i9 &= -897;
                        }
                        if ((i8 & 8) != 0) {
                            i9 &= -7169;
                        }
                        if ((i8 & 64) != 0) {
                            i9 &= -3670017;
                        }
                        function3 = function1;
                        f8 = fI;
                        modifier3 = modifier2;
                        i16 = i11;
                    }
                    composerD.J();
                    if (d.P()) {
                        d.Y(-339970038, i9, -1, "androidx.compose.material3.LinearProgressIndicator (ProgressIndicator.kt:153)");
                    }
                    if ((i9 & 14) == 4) {
                        z10 = true;
                    } else {
                        z10 = false;
                    }
                    objO2 = composerD.O();
                    if (z10 || objO2 == Composer.INSTANCE.a()) {
                        objO2 = new Function0() { // from class: g1.ha
                            public final Object invoke() {
                                return Float.valueOf(C0338qa.s(function0));
                            }
                        };
                        composerD.I(objO2);
                    }
                    function4 = (Function0) objO2;
                    Modifier modifierThen = modifier3.then(o.m());
                    zChanged = composerD.changed(function4);
                    objO3 = composerD.O();
                    if (zChanged || objO3 == Composer.INSTANCE.a()) {
                        objO3 = new Function1() { // from class: g1.ia
                            public final Object invoke(Object obj) {
                                return C0338qa.t(function4, (f0) obj);
                            }
                        };
                        composerD.I(objO3);
                    }
                    Modifier modifierT = g3.t(u.e(modifierThen, true, (Function1) objO3), f14551a, f14552b);
                    if ((57344 & i9) == 16384) {
                        z11 = true;
                    } else {
                        z11 = false;
                    }
                    if ((458752 & i9) == 131072) {
                        z12 = true;
                    } else {
                        z12 = false;
                    }
                    boolean zChanged2 = z11 | z12 | composerD.changed(function4) | ((((i9 & 7168) ^ 3072) <= 2048 && composerD.A(jK)) || (i9 & 3072) == 2048) | ((((i9 & 896) ^ 384) <= 256 && composerD.A(jH)) || (i9 & 384) == 256);
                    if ((((3670016 & i9) ^ 1572864) > 1048576 || !composerD.changed(function3)) && (i9 & 1572864) != 1048576) {
                    }
                    z13 = z6 | zChanged2;
                    objO4 = composerD.O();
                    if (!z13 || objO4 == Composer.INSTANCE.a()) {
                        function5 = function3;
                        j10 = jH;
                        j9 = jK;
                        objO4 = new Function1() { // from class: g1.ja
                            public final Object invoke(Object obj) {
                                return C0338qa.u(i16, f8, function4, j9, j10, function5, (f) obj);
                            }
                        };
                        composerD.I(objO4);
                    } else {
                        function5 = function3;
                        j10 = jH;
                        j9 = jK;
                    }
                    w.b(modifierT, (Function1) objO4, composerD, 0);
                    if (d.P()) {
                        d.X();
                    }
                    i15 = i16;
                    f7 = f8;
                    j8 = j10;
                    function2 = function5;
                } else {
                    composerD.r();
                    f7 = fI;
                    modifier3 = modifier2;
                    i15 = i11;
                    j8 = jH;
                    j9 = jK;
                    function2 = function1;
                }
                d3VarF = composerD.F();
                if (d3VarF != null) {
                    final Modifier modifier4 = modifier3;
                    final long j11 = j9;
                    d3VarF.a(new Function2() { // from class: g1.ka
                        public final Object invoke(Object obj, Object obj2) {
                            return C0338qa.q(function0, modifier4, j8, j11, i15, f7, function2, i7, i8, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i9 |= 24576;
            i11 = i6;
            i13 = i8 & 32;
            if (i13 != 0) {
                i9 |= 196608;
                fI = f6;
            } else {
                fI = f6;
                if ((i7 & 196608) == 0) {
                    if (composerD.x(fI)) {
                        i14 = 131072;
                    } else {
                        i14 = 65536;
                    }
                    i9 |= i14;
                }
            }
            if ((i7 & 1572864) != 0) {
                if ((i8 & 64) == 0) {
                    i17 = 524288;
                } else {
                    i17 = 524288;
                }
                i9 |= i17;
            }
            z6 = true;
            if ((i9 & 599187) != 599186) {
                z7 = true;
            } else {
                z7 = false;
            }
            if (composerD.g(z7, i9 & 1)) {
                composerD.S();
                if ((i7 & 1) != 0) {
                    if (i20 != 0) {
                        modifier3 = Modifier.INSTANCE;
                    } else {
                        modifier3 = modifier2;
                    }
                    if ((i8 & 4) != 0) {
                        jH = fa.f13268a.h(composerD, 6);
                        i9 &= -897;
                    }
                    if ((i8 & 8) != 0) {
                        jK = fa.f13268a.k(composerD, 6);
                        i9 &= -7169;
                    }
                    if (i10 != 0) {
                        iJ = fa.f13268a.j();
                    } else {
                        iJ = i11;
                    }
                    if (i13 != 0) {
                        fI = fa.f13268a.i();
                    }
                    if ((i8 & 64) != 0) {
                        if (((i9 & 896) ^ 384) <= 256) {
                        }
                        if ((57344 & i9) == 16384) {
                            z8 = true;
                        } else {
                            z8 = false;
                        }
                        z9 = z14 | z8;
                        objO = composerD.O();
                        if (z9) {
                            objO = new Function1() { // from class: g1.ga
                                public final Object invoke(Object obj) {
                                    return C0338qa.r(jH, iJ, (f) obj);
                                }
                            };
                            composerD.I(objO);
                        } else {
                            objO = new Function1() { // from class: g1.ga
                                public final Object invoke(Object obj) {
                                    return C0338qa.r(jH, iJ, (f) obj);
                                }
                            };
                            composerD.I(objO);
                        }
                        function3 = (Function1) objO;
                        i9 &= -3670017;
                    } else {
                        function3 = function1;
                    }
                    f8 = fI;
                    i16 = iJ;
                } else {
                    if (i20 != 0) {
                        modifier3 = Modifier.INSTANCE;
                    } else {
                        modifier3 = modifier2;
                    }
                    if ((i8 & 4) != 0) {
                        jH = fa.f13268a.h(composerD, 6);
                        i9 &= -897;
                    }
                    if ((i8 & 8) != 0) {
                        jK = fa.f13268a.k(composerD, 6);
                        i9 &= -7169;
                    }
                    if (i10 != 0) {
                        iJ = fa.f13268a.j();
                    } else {
                        iJ = i11;
                    }
                    if (i13 != 0) {
                        fI = fa.f13268a.i();
                    }
                    if ((i8 & 64) != 0) {
                        if (((i9 & 896) ^ 384) <= 256) {
                        }
                        if ((57344 & i9) == 16384) {
                            z8 = true;
                        } else {
                            z8 = false;
                        }
                        z9 = z14 | z8;
                        objO = composerD.O();
                        if (z9) {
                            objO = new Function1() { // from class: g1.ga
                                public final Object invoke(Object obj) {
                                    return C0338qa.r(jH, iJ, (f) obj);
                                }
                            };
                            composerD.I(objO);
                        } else {
                            objO = new Function1() { // from class: g1.ga
                                public final Object invoke(Object obj) {
                                    return C0338qa.r(jH, iJ, (f) obj);
                                }
                            };
                            composerD.I(objO);
                        }
                        function3 = (Function1) objO;
                        i9 &= -3670017;
                    } else {
                        function3 = function1;
                    }
                    f8 = fI;
                    i16 = iJ;
                }
                composerD.J();
                if (d.P()) {
                    d.Y(-339970038, i9, -1, "androidx.compose.material3.LinearProgressIndicator (ProgressIndicator.kt:153)");
                }
                if ((i9 & 14) == 4) {
                    z10 = true;
                } else {
                    z10 = false;
                }
                objO2 = composerD.O();
                if (z10) {
                    objO2 = new Function0() { // from class: g1.ha
                        public final Object invoke() {
                            return Float.valueOf(C0338qa.s(function0));
                        }
                    };
                    composerD.I(objO2);
                } else {
                    objO2 = new Function0() { // from class: g1.ha
                        public final Object invoke() {
                            return Float.valueOf(C0338qa.s(function0));
                        }
                    };
                    composerD.I(objO2);
                }
                function4 = (Function0) objO2;
                Modifier modifierThen2 = modifier3.then(o.m());
                zChanged = composerD.changed(function4);
                objO3 = composerD.O();
                if (zChanged) {
                    objO3 = new Function1() { // from class: g1.ia
                        public final Object invoke(Object obj) {
                            return C0338qa.t(function4, (f0) obj);
                        }
                    };
                    composerD.I(objO3);
                } else {
                    objO3 = new Function1() { // from class: g1.ia
                        public final Object invoke(Object obj) {
                            return C0338qa.t(function4, (f0) obj);
                        }
                    };
                    composerD.I(objO3);
                }
                Modifier modifierT2 = g3.t(u.e(modifierThen2, true, (Function1) objO3), f14551a, f14552b);
                if ((57344 & i9) == 16384) {
                    z11 = true;
                } else {
                    z11 = false;
                }
                if ((458752 & i9) == 131072) {
                    z12 = true;
                } else {
                    z12 = false;
                }
                boolean zChanged3 = z11 | z12 | composerD.changed(function4) | ((((i9 & 7168) ^ 3072) <= 2048 && composerD.A(jK)) || (i9 & 3072) == 2048) | ((((i9 & 896) ^ 384) <= 256 && composerD.A(jH)) || (i9 & 384) == 256);
                z6 = ((3670016 & i9) ^ 1572864) > 1048576 ? false : false;
                z13 = z6 | zChanged3;
                objO4 = composerD.O();
                if (z13) {
                    function5 = function3;
                    j10 = jH;
                    j9 = jK;
                    objO4 = new Function1() { // from class: g1.ja
                        public final Object invoke(Object obj) {
                            return C0338qa.u(i16, f8, function4, j9, j10, function5, (f) obj);
                        }
                    };
                    composerD.I(objO4);
                } else {
                    function5 = function3;
                    j10 = jH;
                    j9 = jK;
                    objO4 = new Function1() { // from class: g1.ja
                        public final Object invoke(Object obj) {
                            return C0338qa.u(i16, f8, function4, j9, j10, function5, (f) obj);
                        }
                    };
                    composerD.I(objO4);
                }
                w.b(modifierT2, (Function1) objO4, composerD, 0);
                if (d.P()) {
                    d.X();
                }
                i15 = i16;
                f7 = f8;
                j8 = j10;
                function2 = function5;
            } else {
                composerD.r();
                f7 = fI;
                modifier3 = modifier2;
                i15 = i11;
                j8 = jH;
                j9 = jK;
                function2 = function1;
            }
            d3VarF = composerD.F();
            if (d3VarF != null) {
                final Modifier modifier5 = modifier3;
                final long j12 = j9;
                d3VarF.a(new Function2() { // from class: g1.ka
                    public final Object invoke(Object obj, Object obj2) {
                        return C0338qa.q(function0, modifier5, j8, j12, i15, f7, function2, i7, i8, (Composer) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i9 |= 48;
        modifier2 = modifier;
        if ((i7 & 384) == 0) {
            jH = j6;
            if ((i8 & 4) == 0) {
                i19 = 128;
            } else {
                i19 = 128;
            }
            i9 |= i19;
        } else {
            jH = j6;
        }
        if ((i7 & 3072) == 0) {
            jK = j7;
            if ((i8 & 8) == 0) {
                i18 = 1024;
            } else {
                i18 = 1024;
            }
            i9 |= i18;
        } else {
            jK = j7;
        }
        i10 = i8 & 16;
        if (i10 != 0) {
            if ((i7 & 24576) == 0) {
                i11 = i6;
                if (composerD.z(i11)) {
                    i12 = 16384;
                } else {
                    i12 = 8192;
                }
                i9 |= i12;
            }
            i13 = i8 & 32;
            if (i13 != 0) {
                i9 |= 196608;
                fI = f6;
            } else {
                fI = f6;
                if ((i7 & 196608) == 0) {
                    if (composerD.x(fI)) {
                        i14 = 131072;
                    } else {
                        i14 = 65536;
                    }
                    i9 |= i14;
                }
            }
            if ((i7 & 1572864) != 0) {
                if ((i8 & 64) == 0) {
                    i17 = 524288;
                } else {
                    i17 = 524288;
                }
                i9 |= i17;
            }
            z6 = true;
            if ((i9 & 599187) != 599186) {
                z7 = true;
            } else {
                z7 = false;
            }
            if (composerD.g(z7, i9 & 1)) {
                composerD.S();
                if ((i7 & 1) != 0) {
                    if (i20 != 0) {
                        modifier3 = Modifier.INSTANCE;
                    } else {
                        modifier3 = modifier2;
                    }
                    if ((i8 & 4) != 0) {
                        jH = fa.f13268a.h(composerD, 6);
                        i9 &= -897;
                    }
                    if ((i8 & 8) != 0) {
                        jK = fa.f13268a.k(composerD, 6);
                        i9 &= -7169;
                    }
                    if (i10 != 0) {
                        iJ = fa.f13268a.j();
                    } else {
                        iJ = i11;
                    }
                    if (i13 != 0) {
                        fI = fa.f13268a.i();
                    }
                    if ((i8 & 64) != 0) {
                        if (((i9 & 896) ^ 384) <= 256) {
                        }
                        if ((57344 & i9) == 16384) {
                            z8 = true;
                        } else {
                            z8 = false;
                        }
                        z9 = z14 | z8;
                        objO = composerD.O();
                        if (z9) {
                            objO = new Function1() { // from class: g1.ga
                                public final Object invoke(Object obj) {
                                    return C0338qa.r(jH, iJ, (f) obj);
                                }
                            };
                            composerD.I(objO);
                        } else {
                            objO = new Function1() { // from class: g1.ga
                                public final Object invoke(Object obj) {
                                    return C0338qa.r(jH, iJ, (f) obj);
                                }
                            };
                            composerD.I(objO);
                        }
                        function3 = (Function1) objO;
                        i9 &= -3670017;
                    } else {
                        function3 = function1;
                    }
                    f8 = fI;
                    i16 = iJ;
                } else {
                    if (i20 != 0) {
                        modifier3 = Modifier.INSTANCE;
                    } else {
                        modifier3 = modifier2;
                    }
                    if ((i8 & 4) != 0) {
                        jH = fa.f13268a.h(composerD, 6);
                        i9 &= -897;
                    }
                    if ((i8 & 8) != 0) {
                        jK = fa.f13268a.k(composerD, 6);
                        i9 &= -7169;
                    }
                    if (i10 != 0) {
                        iJ = fa.f13268a.j();
                    } else {
                        iJ = i11;
                    }
                    if (i13 != 0) {
                        fI = fa.f13268a.i();
                    }
                    if ((i8 & 64) != 0) {
                        if (((i9 & 896) ^ 384) <= 256) {
                        }
                        if ((57344 & i9) == 16384) {
                            z8 = true;
                        } else {
                            z8 = false;
                        }
                        z9 = z14 | z8;
                        objO = composerD.O();
                        if (z9) {
                            objO = new Function1() { // from class: g1.ga
                                public final Object invoke(Object obj) {
                                    return C0338qa.r(jH, iJ, (f) obj);
                                }
                            };
                            composerD.I(objO);
                        } else {
                            objO = new Function1() { // from class: g1.ga
                                public final Object invoke(Object obj) {
                                    return C0338qa.r(jH, iJ, (f) obj);
                                }
                            };
                            composerD.I(objO);
                        }
                        function3 = (Function1) objO;
                        i9 &= -3670017;
                    } else {
                        function3 = function1;
                    }
                    f8 = fI;
                    i16 = iJ;
                }
                composerD.J();
                if (d.P()) {
                    d.Y(-339970038, i9, -1, "androidx.compose.material3.LinearProgressIndicator (ProgressIndicator.kt:153)");
                }
                if ((i9 & 14) == 4) {
                    z10 = true;
                } else {
                    z10 = false;
                }
                objO2 = composerD.O();
                if (z10) {
                    objO2 = new Function0() { // from class: g1.ha
                        public final Object invoke() {
                            return Float.valueOf(C0338qa.s(function0));
                        }
                    };
                    composerD.I(objO2);
                } else {
                    objO2 = new Function0() { // from class: g1.ha
                        public final Object invoke() {
                            return Float.valueOf(C0338qa.s(function0));
                        }
                    };
                    composerD.I(objO2);
                }
                function4 = (Function0) objO2;
                Modifier modifierThen3 = modifier3.then(o.m());
                zChanged = composerD.changed(function4);
                objO3 = composerD.O();
                if (zChanged) {
                    objO3 = new Function1() { // from class: g1.ia
                        public final Object invoke(Object obj) {
                            return C0338qa.t(function4, (f0) obj);
                        }
                    };
                    composerD.I(objO3);
                } else {
                    objO3 = new Function1() { // from class: g1.ia
                        public final Object invoke(Object obj) {
                            return C0338qa.t(function4, (f0) obj);
                        }
                    };
                    composerD.I(objO3);
                }
                Modifier modifierT3 = g3.t(u.e(modifierThen3, true, (Function1) objO3), f14551a, f14552b);
                if ((57344 & i9) == 16384) {
                    z11 = true;
                } else {
                    z11 = false;
                }
                if ((458752 & i9) == 131072) {
                    z12 = true;
                } else {
                    z12 = false;
                }
                boolean zChanged4 = z11 | z12 | composerD.changed(function4) | ((((i9 & 7168) ^ 3072) <= 2048 && composerD.A(jK)) || (i9 & 3072) == 2048) | ((((i9 & 896) ^ 384) <= 256 && composerD.A(jH)) || (i9 & 384) == 256);
                if (((3670016 & i9) ^ 1572864) > 1048576) {
                }
                z13 = z6 | zChanged4;
                objO4 = composerD.O();
                if (z13) {
                    function5 = function3;
                    j10 = jH;
                    j9 = jK;
                    objO4 = new Function1() { // from class: g1.ja
                        public final Object invoke(Object obj) {
                            return C0338qa.u(i16, f8, function4, j9, j10, function5, (f) obj);
                        }
                    };
                    composerD.I(objO4);
                } else {
                    function5 = function3;
                    j10 = jH;
                    j9 = jK;
                    objO4 = new Function1() { // from class: g1.ja
                        public final Object invoke(Object obj) {
                            return C0338qa.u(i16, f8, function4, j9, j10, function5, (f) obj);
                        }
                    };
                    composerD.I(objO4);
                }
                w.b(modifierT3, (Function1) objO4, composerD, 0);
                if (d.P()) {
                    d.X();
                }
                i15 = i16;
                f7 = f8;
                j8 = j10;
                function2 = function5;
            } else {
                composerD.r();
                f7 = fI;
                modifier3 = modifier2;
                i15 = i11;
                j8 = jH;
                j9 = jK;
                function2 = function1;
            }
            d3VarF = composerD.F();
            if (d3VarF != null) {
                final Modifier modifier6 = modifier3;
                final long j13 = j9;
                d3VarF.a(new Function2() { // from class: g1.ka
                    public final Object invoke(Object obj, Object obj2) {
                        return C0338qa.q(function0, modifier6, j8, j13, i15, f7, function2, i7, i8, (Composer) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i9 |= 24576;
        i11 = i6;
        i13 = i8 & 32;
        if (i13 != 0) {
            i9 |= 196608;
            fI = f6;
        } else {
            fI = f6;
            if ((i7 & 196608) == 0) {
                if (composerD.x(fI)) {
                    i14 = 131072;
                } else {
                    i14 = 65536;
                }
                i9 |= i14;
            }
        }
        if ((i7 & 1572864) != 0) {
            if ((i8 & 64) == 0) {
                i17 = 524288;
            } else {
                i17 = 524288;
            }
            i9 |= i17;
        }
        z6 = true;
        if ((i9 & 599187) != 599186) {
            z7 = true;
        } else {
            z7 = false;
        }
        if (composerD.g(z7, i9 & 1)) {
            composerD.S();
            if ((i7 & 1) != 0) {
                if (i20 != 0) {
                    modifier3 = Modifier.INSTANCE;
                } else {
                    modifier3 = modifier2;
                }
                if ((i8 & 4) != 0) {
                    jH = fa.f13268a.h(composerD, 6);
                    i9 &= -897;
                }
                if ((i8 & 8) != 0) {
                    jK = fa.f13268a.k(composerD, 6);
                    i9 &= -7169;
                }
                if (i10 != 0) {
                    iJ = fa.f13268a.j();
                } else {
                    iJ = i11;
                }
                if (i13 != 0) {
                    fI = fa.f13268a.i();
                }
                if ((i8 & 64) != 0) {
                    if (((i9 & 896) ^ 384) <= 256) {
                    }
                    if ((57344 & i9) == 16384) {
                        z8 = true;
                    } else {
                        z8 = false;
                    }
                    z9 = z14 | z8;
                    objO = composerD.O();
                    if (z9) {
                        objO = new Function1() { // from class: g1.ga
                            public final Object invoke(Object obj) {
                                return C0338qa.r(jH, iJ, (f) obj);
                            }
                        };
                        composerD.I(objO);
                    } else {
                        objO = new Function1() { // from class: g1.ga
                            public final Object invoke(Object obj) {
                                return C0338qa.r(jH, iJ, (f) obj);
                            }
                        };
                        composerD.I(objO);
                    }
                    function3 = (Function1) objO;
                    i9 &= -3670017;
                } else {
                    function3 = function1;
                }
                f8 = fI;
                i16 = iJ;
            } else {
                if (i20 != 0) {
                    modifier3 = Modifier.INSTANCE;
                } else {
                    modifier3 = modifier2;
                }
                if ((i8 & 4) != 0) {
                    jH = fa.f13268a.h(composerD, 6);
                    i9 &= -897;
                }
                if ((i8 & 8) != 0) {
                    jK = fa.f13268a.k(composerD, 6);
                    i9 &= -7169;
                }
                if (i10 != 0) {
                    iJ = fa.f13268a.j();
                } else {
                    iJ = i11;
                }
                if (i13 != 0) {
                    fI = fa.f13268a.i();
                }
                if ((i8 & 64) != 0) {
                    if (((i9 & 896) ^ 384) <= 256) {
                    }
                    if ((57344 & i9) == 16384) {
                        z8 = true;
                    } else {
                        z8 = false;
                    }
                    z9 = z14 | z8;
                    objO = composerD.O();
                    if (z9) {
                        objO = new Function1() { // from class: g1.ga
                            public final Object invoke(Object obj) {
                                return C0338qa.r(jH, iJ, (f) obj);
                            }
                        };
                        composerD.I(objO);
                    } else {
                        objO = new Function1() { // from class: g1.ga
                            public final Object invoke(Object obj) {
                                return C0338qa.r(jH, iJ, (f) obj);
                            }
                        };
                        composerD.I(objO);
                    }
                    function3 = (Function1) objO;
                    i9 &= -3670017;
                } else {
                    function3 = function1;
                }
                f8 = fI;
                i16 = iJ;
            }
            composerD.J();
            if (d.P()) {
                d.Y(-339970038, i9, -1, "androidx.compose.material3.LinearProgressIndicator (ProgressIndicator.kt:153)");
            }
            if ((i9 & 14) == 4) {
                z10 = true;
            } else {
                z10 = false;
            }
            objO2 = composerD.O();
            if (z10) {
                objO2 = new Function0() { // from class: g1.ha
                    public final Object invoke() {
                        return Float.valueOf(C0338qa.s(function0));
                    }
                };
                composerD.I(objO2);
            } else {
                objO2 = new Function0() { // from class: g1.ha
                    public final Object invoke() {
                        return Float.valueOf(C0338qa.s(function0));
                    }
                };
                composerD.I(objO2);
            }
            function4 = (Function0) objO2;
            Modifier modifierThen4 = modifier3.then(o.m());
            zChanged = composerD.changed(function4);
            objO3 = composerD.O();
            if (zChanged) {
                objO3 = new Function1() { // from class: g1.ia
                    public final Object invoke(Object obj) {
                        return C0338qa.t(function4, (f0) obj);
                    }
                };
                composerD.I(objO3);
            } else {
                objO3 = new Function1() { // from class: g1.ia
                    public final Object invoke(Object obj) {
                        return C0338qa.t(function4, (f0) obj);
                    }
                };
                composerD.I(objO3);
            }
            Modifier modifierT4 = g3.t(u.e(modifierThen4, true, (Function1) objO3), f14551a, f14552b);
            if ((57344 & i9) == 16384) {
                z11 = true;
            } else {
                z11 = false;
            }
            if ((458752 & i9) == 131072) {
                z12 = true;
            } else {
                z12 = false;
            }
            boolean zChanged5 = z11 | z12 | composerD.changed(function4) | ((((i9 & 7168) ^ 3072) <= 2048 && composerD.A(jK)) || (i9 & 3072) == 2048) | ((((i9 & 896) ^ 384) <= 256 && composerD.A(jH)) || (i9 & 384) == 256);
            if (((3670016 & i9) ^ 1572864) > 1048576) {
            }
            z13 = z6 | zChanged5;
            objO4 = composerD.O();
            if (z13) {
                function5 = function3;
                j10 = jH;
                j9 = jK;
                objO4 = new Function1() { // from class: g1.ja
                    public final Object invoke(Object obj) {
                        return C0338qa.u(i16, f8, function4, j9, j10, function5, (f) obj);
                    }
                };
                composerD.I(objO4);
            } else {
                function5 = function3;
                j10 = jH;
                j9 = jK;
                objO4 = new Function1() { // from class: g1.ja
                    public final Object invoke(Object obj) {
                        return C0338qa.u(i16, f8, function4, j9, j10, function5, (f) obj);
                    }
                };
                composerD.I(objO4);
            }
            w.b(modifierT4, (Function1) objO4, composerD, 0);
            if (d.P()) {
                d.X();
            }
            i15 = i16;
            f7 = f8;
            j8 = j10;
            function2 = function5;
        } else {
            composerD.r();
            f7 = fI;
            modifier3 = modifier2;
            i15 = i11;
            j8 = jH;
            j9 = jK;
            function2 = function1;
        }
        d3VarF = composerD.F();
        if (d3VarF != null) {
            final Modifier modifier7 = modifier3;
            final long j14 = j9;
            d3VarF.a(new Function2() { // from class: g1.ka
                public final Object invoke(Object obj, Object obj2) {
                    return C0338qa.q(function0, modifier7, j8, j14, i15, f7, function2, i7, i8, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit q(Function0 function0, Modifier modifier, long j6, long j7, int i6, float f6, Function1 function1, int i7, int i8, Composer composer, int i9) {
        p(function0, modifier, j6, j7, i6, f6, function1, composer, k2.a(i7 | 1), i8);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit r(long j6, int i6, f fVar) {
        fa faVar = fa.f13268a;
        faVar.a(fVar, faVar.l(), j6, i6);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final float s(Function0 function0) {
        float fFloatValue = ((Number) function0.invoke()).floatValue();
        if (fFloatValue < 0.0f) {
            fFloatValue = 0.0f;
        }
        if (fFloatValue > 1.0f) {
            return 1.0f;
        }
        return fFloatValue;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit t(Function0 function0, f0 f0Var) {
        Object objInvoke = function0.invoke();
        if (Float.isNaN(((Number) objInvoke).floatValue())) {
            objInvoke = null;
        }
        Float f6 = (Float) objInvoke;
        d0.l0(f0Var, new ProgressBarRangeInfo(f6 != null ? f6.floatValue() : 0.0f, RangesKt.rangeTo(0.0f, 1.0f), 0, 4, null));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit u(int i6, float f6, Function0 function0, long j6, long j7, Function1 function1, f fVar) {
        float fIntBitsToFloat = Float.intBitsToFloat((int) (fVar.b() & 4294967295L));
        if (!z1.e(i6, z1.INSTANCE.a()) && Float.intBitsToFloat((int) (4294967295L & fVar.b())) <= Float.intBitsToFloat((int) (fVar.b() >> 32))) {
            f6 = h.h(f6 + fVar.A0(fIntBitsToFloat));
        }
        float fA0 = f6 / fVar.A0(Float.intBitsToFloat((int) (fVar.b() >> 32)));
        float fFloatValue = ((Number) function0.invoke()).floatValue();
        float fMin = fFloatValue + Math.min(fFloatValue, fA0);
        if (fMin <= 1.0f) {
            z(fVar, fMin, 1.0f, j6, fIntBitsToFloat, i6);
        }
        z(fVar, 0.0f, fFloatValue, j7, fIntBitsToFloat, i6);
        function1.invoke(fVar);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit v(x0.b bVar) {
        bVar.d(6000);
        bVar.e(bVar.f(Float.valueOf(0.87f), 3000), f14556f);
        bVar.f(Float.valueOf(0.1f), 6000);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit w(x0.b bVar) {
        bVar.d(6000);
        Float fValueOf = Float.valueOf(90.0f);
        bVar.e(bVar.f(fValueOf, 300), b0.f17581a.b());
        bVar.f(fValueOf, 1500);
        Float fValueOf2 = Float.valueOf(180.0f);
        bVar.f(fValueOf2, 1800);
        bVar.f(fValueOf2, 3000);
        Float fValueOf3 = Float.valueOf(270.0f);
        bVar.f(fValueOf3, 3300);
        bVar.f(fValueOf3, 4500);
        Float fValueOf4 = Float.valueOf(360.0f);
        bVar.f(fValueOf4, 4800);
        bVar.f(fValueOf4, 6000);
        return Unit.INSTANCE;
    }

    private static final void x(f fVar, float f6, float f7, long j6, Stroke stroke) {
        float f8 = 2;
        float width = stroke.getWidth() / f8;
        float fIntBitsToFloat = Float.intBitsToFloat((int) (fVar.b() >> 32)) - (f8 * width);
        f.l0(fVar, j6, f6, f7, false, e.e((((long) Float.floatToRawIntBits(width)) & 4294967295L) | (Float.floatToRawIntBits(width) << 32)), e2.k.d((((long) Float.floatToRawIntBits(fIntBitsToFloat)) << 32) | (((long) Float.floatToRawIntBits(fIntBitsToFloat)) & 4294967295L)), 0.0f, stroke, null, 0, 832, null);
    }

    private static final void y(f fVar, float f6, float f7, long j6, Stroke stroke) {
        x(fVar, f6, f7, j6, stroke);
    }

    private static final void z(f fVar, float f6, float f7, long j6, float f8, int i6) {
        float fIntBitsToFloat = Float.intBitsToFloat((int) (fVar.b() >> 32));
        float fIntBitsToFloat2 = Float.intBitsToFloat((int) (fVar.b() & 4294967295L));
        float f9 = 2;
        float f10 = fIntBitsToFloat2 / f9;
        boolean z6 = fVar.getLayoutDirection() == t.Ltr;
        float f11 = (z6 ? f6 : 1.0f - f7) * fIntBitsToFloat;
        float f12 = (z6 ? f7 : 1.0f - f6) * fIntBitsToFloat;
        if (z1.e(i6, z1.INSTANCE.a()) || fIntBitsToFloat2 > fIntBitsToFloat) {
            f.Z0(fVar, j6, e.e((((long) Float.floatToRawIntBits(f11)) << 32) | (((long) Float.floatToRawIntBits(f10)) & 4294967295L)), e.e((((long) Float.floatToRawIntBits(f12)) << 32) | (((long) Float.floatToRawIntBits(f10)) & 4294967295L)), f8, 0, null, 0.0f, null, 0, 496, null);
            return;
        }
        float f13 = f8 / f9;
        float f14 = fIntBitsToFloat - f13;
        if (f11 < f13) {
            f11 = f13;
        }
        if (f11 > f14) {
            f11 = f14;
        }
        if (f12 < f13) {
            f12 = f13;
        }
        if (f12 <= f14) {
            f14 = f12;
        }
        if (Math.abs(f7 - f6) > 0.0f) {
            f.Z0(fVar, j6, e.e((((long) Float.floatToRawIntBits(f11)) << 32) | (((long) Float.floatToRawIntBits(f10)) & 4294967295L)), e.e((((long) Float.floatToRawIntBits(f14)) << 32) | (((long) Float.floatToRawIntBits(f10)) & 4294967295L)), f8, i6, null, 0.0f, null, 0, 480, null);
        }
    }
}
