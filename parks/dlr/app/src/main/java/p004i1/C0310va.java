package p004i1;

import a0.CubicBezierEasing;
import a0.g0;
import a0.l;
import a0.o0;
import a0.q0;
import a0.v0;
import a0.x0;
import androidx.compose.foundation.h2;
import androidx.compose.foundation.layout.i3;
import androidx.compose.ui.e;
import androidx.compose.ui.graphics.z1;
import androidx.compose.ui.platform.g1;
import androidx.core.app.NotificationCompat;
import j1.o;
import j2.Stroke;
import j2.f;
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
import m1.c0;
import m1.k;
import m1.y;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p002g3.ProgressBarRangeInfo;
import p002g3.d0;
import p002g3.u;
import p008n1.b3;
import p008n1.m;
import p008n1.v4;
import p008n1.w;
import p008n1.w3;
import x3.d;
import x3.h;
import x3.t;

/* JADX INFO: renamed from: i1.va, reason: from Kotlin metadata and case insensitive filesystem */
/* JADX INFO: loaded from: dlr-dex\classes.dex */
@Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0012\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\b\u001aj\u0010\u0011\u001a\u00020\u000e2\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u00002\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\u0007\u001a\u00020\u00052\b\b\u0002\u0010\t\u001a\u00020\b2\b\b\u0002\u0010\u000b\u001a\u00020\n2\u0019\b\u0002\u0010\u0010\u001a\u0013\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u000e0\f¢\u0006\u0002\b\u000fH\u0007¢\u0006\u0004\b\u0011\u0010\u0012\u001a;\u0010\u0016\u001a\u00020\u000e*\u00020\r2\u0006\u0010\u0013\u001a\u00020\u00012\u0006\u0010\u0014\u001a\u00020\u00012\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0015\u001a\u00020\u00012\u0006\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\u0016\u0010\u0017\u001aA\u0010\u0018\u001a\u00020\u000e2\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\u0015\u001a\u00020\n2\b\b\u0002\u0010\u0007\u001a\u00020\u00052\b\b\u0002\u0010\t\u001a\u00020\bH\u0007¢\u0006\u0004\b\u0018\u0010\u0019\u001aK\u0010\u001a\u001a\u00020\u000e2\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\u0015\u001a\u00020\n2\b\b\u0002\u0010\u0007\u001a\u00020\u00052\b\b\u0002\u0010\t\u001a\u00020\b2\b\b\u0002\u0010\u000b\u001a\u00020\nH\u0007¢\u0006\u0004\b\u001a\u0010\u001b\u001a3\u0010 \u001a\u00020\u000e*\u00020\r2\u0006\u0010\u001c\u001a\u00020\u00012\u0006\u0010\u001d\u001a\u00020\u00012\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u001f\u001a\u00020\u001eH\u0002¢\u0006\u0004\b \u0010!\u001a3\u0010\"\u001a\u00020\u000e*\u00020\r2\u0006\u0010\u001c\u001a\u00020\u00012\u0006\u0010\u001d\u001a\u00020\u00012\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u001f\u001a\u00020\u001eH\u0002¢\u0006\u0004\b\"\u0010!\"\u001a\u0010'\u001a\u00020\n8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b#\u0010$\u001a\u0004\b%\u0010&\"\u001a\u0010*\u001a\u00020\n8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b(\u0010$\u001a\u0004\b)\u0010&\"\u001a\u0010-\u001a\u00020\n8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b+\u0010$\u001a\u0004\b,\u0010&\"\u001a\u00100\u001a\u00020\n8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b.\u0010$\u001a\u0004\b/\u0010&\"\u001a\u00106\u001a\u0002018\u0000X\u0080\u0004¢\u0006\f\n\u0004\b2\u00103\u001a\u0004\b4\u00105\"\u001a\u00109\u001a\u0002018\u0000X\u0080\u0004¢\u0006\f\n\u0004\b7\u00103\u001a\u0004\b8\u00105\"\u001a\u0010=\u001a\b\u0012\u0004\u0012\u00020\u00010:8@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b;\u0010<\"\u001a\u0010?\u001a\b\u0012\u0004\u0012\u00020\u00010:8@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b>\u0010<\"\u001a\u0010A\u001a\b\u0012\u0004\u0012\u00020\u00010:8@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b@\u0010<¨\u0006B"}, d2 = {"Lkotlin/Function0;", "", NotificationCompat.CATEGORY_PROGRESS, "Landroidx/compose/ui/e;", "modifier", "Landroidx/compose/ui/graphics/i0;", "color", "trackColor", "Landroidx/compose/ui/graphics/z1;", "strokeCap", "Lx3/h;", "gapSize", "Lkotlin/Function1;", "Lj2/f;", "", "Lkotlin/ExtensionFunctionType;", "drawStopIndicator", "p", "(Lkotlin/jvm/functions/Function0;Landroidx/compose/ui/e;JJIFLkotlin/jvm/functions/Function1;Ln1/m;II)V", "startFraction", "endFraction", "strokeWidth", "z", "(Lj2/f;FFJFI)V", "l", "(Landroidx/compose/ui/e;JFJILn1/m;II)V", "k", "(Landroidx/compose/ui/e;JFJIFLn1/m;II)V", "startAngle", "sweep", "Lj2/k;", "stroke", "x", "(Lj2/f;FFJLj2/k;)V", "y", "a", "F", "getLinearIndicatorWidth", "()F", "LinearIndicatorWidth", "b", "getLinearIndicatorHeight", "LinearIndicatorHeight", "c", "D", "StopIndicatorTrailingSpace", "d", "getCircularIndicatorDiameter", "CircularIndicatorDiameter", "La0/y;", "e", "La0/y;", "getLinearIndeterminateProgressEasing", "()La0/y;", "LinearIndeterminateProgressEasing", "f", "getCircularProgressEasing", "CircularProgressEasing", "La0/o0;", "A", "()La0/o0;", "circularIndeterminateGlobalRotationAnimationSpec", "C", "circularIndeterminateRotationAnimationSpec", "B", "circularIndeterminateProgressAnimationSpec", "material3"}, k = 2, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nProgressIndicator.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ProgressIndicator.kt\nandroidx/compose/material3/ProgressIndicatorKt\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 3 Size.kt\nandroidx/compose/ui/geometry/Size\n+ 4 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n+ 5 InlineClassHelper.jvm.kt\nandroidx/compose/ui/util/InlineClassHelper_jvmKt\n+ 6 Offset.kt\nandroidx/compose/ui/geometry/OffsetKt\n+ 7 MathHelpers.kt\nandroidx/compose/ui/util/MathHelpersKt\n+ 8 CompositionLocal.kt\nandroidx/compose/runtime/CompositionLocal\n+ 9 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 10 Size.kt\nandroidx/compose/ui/geometry/SizeKt\n+ 11 Dp.kt\nandroidx/compose/ui/unit/Dp\n+ 12 DrawScope.kt\nandroidx/compose/ui/graphics/drawscope/DrawScopeKt\n+ 13 Dp.kt\nandroidx/compose/ui/unit/DpKt\n*L\n1#1,1075:1\n1282#2,6:1076\n1282#2,6:1082\n1282#2,6:1088\n1282#2,6:1094\n1282#2,6:1100\n1282#2,6:1106\n1282#2,6:1150\n1282#2,6:1158\n1282#2,6:1164\n1282#2,6:1171\n1282#2,6:1177\n57#3:1112\n61#3:1115\n57#3:1183\n61#3:1208\n61#3:1211\n57#3:1214\n57#3:1217\n61#3:1221\n61#3:1224\n57#3:1227\n57#3:1230\n61#3:1244\n57#3:1247\n57#3:1250\n61#3:1253\n57#3:1256\n57#3:1259\n60#4:1113\n70#4:1116\n53#4,3:1119\n53#4,3:1143\n53#4,3:1147\n60#4:1184\n53#4,3:1187\n53#4,3:1191\n70#4:1209\n70#4:1212\n60#4:1215\n60#4:1218\n70#4:1222\n70#4:1225\n60#4:1228\n60#4:1231\n70#4:1245\n60#4:1248\n60#4:1251\n70#4:1254\n60#4:1257\n60#4:1260\n22#5:1114\n22#5:1117\n22#5:1185\n22#5:1210\n22#5:1213\n22#5:1219\n22#5:1223\n22#5:1226\n22#5:1232\n22#5:1246\n22#5:1252\n22#5:1255\n22#5:1261\n30#6:1118\n30#6:1142\n30#6:1146\n30#6:1186\n65#7,10:1122\n65#7,10:1132\n65#7,10:1198\n65#7,10:1234\n75#8:1156\n75#8:1170\n1#9:1157\n33#10:1190\n60#11,4:1194\n49#11:1216\n63#11:1220\n49#11:1229\n63#11:1233\n49#11:1249\n49#11:1258\n137#12,2:1262\n249#12,14:1264\n113#13:1278\n113#13:1279\n*S KotlinDebug\n*F\n+ 1 ProgressIndicator.kt\nandroidx/compose/material3/ProgressIndicatorKt\n*L\n146#1:1076,6\n155#1:1082,6\n159#1:1088,6\n165#1:1094,6\n286#1:1100,6\n361#1:1106,6\n528#1:1150,6\n532#1:1158,6\n538#1:1164,6\n660#1:1171,6\n707#1:1177,6\n406#1:1112\n407#1:1115\n758#1:1183\n166#1:1208\n168#1:1211\n168#1:1214\n173#1:1217\n287#1:1221\n289#1:1224\n289#1:1227\n294#1:1230\n543#1:1244\n543#1:1247\n548#1:1250\n663#1:1253\n663#1:1256\n668#1:1259\n406#1:1113\n407#1:1116\n418#1:1119,3\n429#1:1143,3\n430#1:1147,3\n758#1:1184\n764#1:1187,3\n765#1:1191,3\n166#1:1209\n168#1:1212\n168#1:1215\n173#1:1218\n287#1:1222\n289#1:1225\n289#1:1228\n294#1:1231\n543#1:1245\n543#1:1248\n548#1:1251\n663#1:1254\n663#1:1257\n668#1:1260\n406#1:1114\n407#1:1117\n758#1:1185\n166#1:1210\n168#1:1213\n173#1:1219\n287#1:1223\n289#1:1226\n294#1:1232\n543#1:1246\n548#1:1252\n663#1:1255\n668#1:1261\n418#1:1118\n429#1:1142\n430#1:1146\n764#1:1186\n422#1:1122,10\n423#1:1132,10\n155#1:1198,10\n528#1:1234,10\n529#1:1156\n632#1:1170\n765#1:1190\n794#1:1194,4\n171#1:1216\n173#1:1220\n292#1:1229\n294#1:1233\n546#1:1249\n666#1:1258\n670#1:1262,2\n670#1:1264,14\n1032#1:1278\n1037#1:1279\n*E\n"})
public final class C0310va {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final float f15459a = h.h(240);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final float f15460b = y.f18995a.a();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final float f15461c = h.h(6);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final float f15462d = k.f18467a.a();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NotNull
    private static final CubicBezierEasing f15463e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @NotNull
    private static final CubicBezierEasing f15464f;

    static {
        c0 c0Var = c0.f18208a;
        f15463e = c0Var.a();
        f15464f = c0Var.c();
    }

    @NotNull
    public static final o0<Float> A() {
        return l.e(l.l(6000, 0, g0.e(), 2, null), null, 0L, 6, null);
    }

    @NotNull
    public static final o0<Float> B() {
        return l.e(l.f(new Function1() { // from class: i1.ta
            public final Object invoke(Object obj) {
                return C0310va.v((x0.b) obj);
            }
        }), null, 0L, 6, null);
    }

    @NotNull
    public static final o0<Float> C() {
        return l.e(l.f(new Function1() { // from class: i1.ua
            public final Object invoke(Object obj) {
                return C0310va.w((x0.b) obj);
            }
        }), null, 0L, 6, null);
    }

    public static final float D() {
        return f15461c;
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
    public static final void k(@Nullable e eVar, long j6, float f6, long j7, int i6, float f7, @Nullable m mVar, final int i7, final int i8) {
        e eVar2;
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
        boolean z5;
        m mVar2;
        final e eVar3;
        final long j9;
        final float f9;
        final float f10;
        final int i14;
        final long j10;
        w3 w3VarC;
        e eVar4;
        long jE;
        final float f11;
        final int i15;
        final Stroke stroke;
        final v4<Float> v4VarC;
        final v4<Float> v4VarC2;
        final v4<Float> v4VarC3;
        boolean z6;
        boolean z7;
        boolean z8;
        boolean zChanged;
        Object objN;
        final long j11;
        final long j12;
        final float f12;
        int i16;
        m mVarA = mVar.A(333154241);
        int i17 = i8 & 1;
        if (i17 != 0) {
            i9 = i7 | 6;
            eVar2 = eVar;
        } else if ((i7 & 6) == 0) {
            eVar2 = eVar;
            i9 = (mVarA.changed(eVar2) ? 4 : 2) | i7;
        } else {
            eVar2 = eVar;
            i9 = i7;
        }
        if ((i7 & 48) == 0) {
            jC = j6;
            i9 |= ((i8 & 2) == 0 && mVarA.x(jC)) ? 32 : 16;
        } else {
            jC = j6;
        }
        int i18 = i8 & 4;
        if (i18 == 0) {
            if ((i7 & 384) == 0) {
                fG = f6;
                i9 |= mVarA.u(fG) ? 256 : 128;
            }
            if ((i7 & 3072) == 0) {
                j8 = j7;
                if ((i8 & 8) == 0 || !mVarA.x(j8)) {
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
                    if (mVarA.w(iD)) {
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
                        if (mVarA.u(f8)) {
                            i13 = 131072;
                        } else {
                            i13 = 65536;
                        }
                        i9 |= i13;
                    }
                }
                if ((i9 & 74899) != 74898) {
                    z5 = true;
                } else {
                    z5 = false;
                }
                if (mVarA.e(z5, i9 & 1)) {
                    mVarA.Q();
                    if ((i7 & 1) != 0 || mVarA.p()) {
                        if (i17 != 0) {
                            eVar4 = e.INSTANCE;
                        } else {
                            eVar4 = eVar2;
                        }
                        if ((i8 & 2) != 0) {
                            jC = ka.f14044a.c(mVarA, 6);
                            i9 &= -113;
                        }
                        if (i18 != 0) {
                            fG = ka.f14044a.g();
                        }
                        if ((i8 & 8) != 0) {
                            jE = ka.f14044a.e(mVarA, 6);
                            i9 &= -7169;
                        } else {
                            jE = j8;
                        }
                        if (i10 != 0) {
                            iD = ka.f14044a.d();
                        }
                        if (i12 != 0) {
                            f11 = ka.f14044a.f();
                        } else {
                            f11 = f8;
                        }
                        i15 = iD;
                    } else {
                        mVarA.n();
                        if ((i8 & 2) != 0) {
                            i9 &= -113;
                        }
                        if ((i8 & 8) != 0) {
                            i9 &= -7169;
                        }
                        eVar4 = eVar2;
                        f11 = f8;
                        i15 = iD;
                        jE = j8;
                    }
                    mVarA.H();
                    if (w.P()) {
                        w.Y(333154241, i9, -1, "androidx.compose.material3.CircularProgressIndicator (ProgressIndicator.kt:630)");
                    }
                    stroke = new Stroke(((d) mVarA.l(g1.f())).T1(fG), 0.0f, i15, 0, null, 26, null);
                    q0 q0VarG = v0.g(null, mVarA, 0, 1);
                    o0<Float> o0VarA = A();
                    int i19 = q0.f315f;
                    int i20 = o0.f297d;
                    v4VarC = v0.c(q0VarG, 0.0f, 1080.0f, o0VarA, null, mVarA, i19 | 432 | (i20 << 9), 8);
                    v4VarC2 = v0.c(q0VarG, 0.0f, 360.0f, C(), null, mVarA, i19 | 432 | (i20 << 9), 8);
                    v4VarC3 = v0.c(q0VarG, 0.1f, 0.87f, B(), null, mVarA, i19 | 432 | (i20 << 9), 8);
                    mVar2 = mVarA;
                    e eVarR = i3.r(h2.c(eVar4), f15462d);
                    boolean zChanged2 = mVar2.changed(v4VarC3);
                    e eVar5 = eVar4;
                    if ((57344 & i9) == 16384) {
                        z6 = true;
                    } else {
                        z6 = false;
                    }
                    boolean z9 = z6 | zChanged2;
                    if ((458752 & i9) == 131072) {
                        z7 = true;
                    } else {
                        z7 = false;
                    }
                    boolean z10 = z9 | z7;
                    if ((i9 & 896) == 256) {
                        z8 = true;
                    } else {
                        z8 = false;
                    }
                    zChanged = z10 | z8 | mVar2.changed(v4VarC) | mVar2.changed(v4VarC2) | ((((i9 & 7168) ^ 3072) <= 2048 && mVar2.x(jE)) || (i9 & 3072) == 2048) | mVar2.P(stroke) | ((((i9 & 112) ^ 48) <= 32 && mVar2.x(jC)) || (i9 & 48) == 32);
                    objN = mVar2.N();
                    if (!zChanged || objN == m.INSTANCE.a()) {
                        j11 = jE;
                        j12 = jC;
                        f12 = fG;
                        objN = new Function1() { // from class: i1.la
                            public final Object invoke(Object obj) {
                                return C0310va.m(v4VarC3, i15, f11, f12, v4VarC, v4VarC2, j11, stroke, j12, (f) obj);
                            }
                        };
                        mVar2.G(objN);
                    } else {
                        j11 = jE;
                        j12 = jC;
                        f12 = fG;
                    }
                    androidx.compose.foundation.w.b(eVarR, (Function1) objN, mVar2, 0);
                    if (w.P()) {
                        w.X();
                    }
                    eVar3 = eVar5;
                    i14 = i15;
                    f9 = f11;
                    f10 = f12;
                    j10 = j11;
                    j9 = j12;
                } else {
                    mVar2 = mVarA;
                    mVar2.n();
                    eVar3 = eVar2;
                    j9 = jC;
                    f9 = f8;
                    f10 = fG;
                    i14 = iD;
                    j10 = j8;
                }
                w3VarC = mVar2.C();
                if (w3VarC != null) {
                    w3VarC.a(new Function2() { // from class: i1.ma
                        public final Object invoke(Object obj, Object obj2) {
                            return C0310va.n(eVar3, j9, f10, j10, i14, f9, i7, i8, (m) obj, ((Integer) obj2).intValue());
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
                    if (mVarA.u(f8)) {
                        i13 = 131072;
                    } else {
                        i13 = 65536;
                    }
                    i9 |= i13;
                }
            }
            if ((i9 & 74899) != 74898) {
                z5 = true;
            } else {
                z5 = false;
            }
            if (mVarA.e(z5, i9 & 1)) {
                mVarA.Q();
                if ((i7 & 1) != 0) {
                    if (i17 != 0) {
                        eVar4 = e.INSTANCE;
                    } else {
                        eVar4 = eVar2;
                    }
                    if ((i8 & 2) != 0) {
                        jC = ka.f14044a.c(mVarA, 6);
                        i9 &= -113;
                    }
                    if (i18 != 0) {
                        fG = ka.f14044a.g();
                    }
                    if ((i8 & 8) != 0) {
                        jE = ka.f14044a.e(mVarA, 6);
                        i9 &= -7169;
                    } else {
                        jE = j8;
                    }
                    if (i10 != 0) {
                        iD = ka.f14044a.d();
                    }
                    if (i12 != 0) {
                        f11 = ka.f14044a.f();
                    } else {
                        f11 = f8;
                    }
                    i15 = iD;
                } else {
                    if (i17 != 0) {
                        eVar4 = e.INSTANCE;
                    } else {
                        eVar4 = eVar2;
                    }
                    if ((i8 & 2) != 0) {
                        jC = ka.f14044a.c(mVarA, 6);
                        i9 &= -113;
                    }
                    if (i18 != 0) {
                        fG = ka.f14044a.g();
                    }
                    if ((i8 & 8) != 0) {
                        jE = ka.f14044a.e(mVarA, 6);
                        i9 &= -7169;
                    } else {
                        jE = j8;
                    }
                    if (i10 != 0) {
                        iD = ka.f14044a.d();
                    }
                    if (i12 != 0) {
                        f11 = ka.f14044a.f();
                    } else {
                        f11 = f8;
                    }
                    i15 = iD;
                }
                mVarA.H();
                if (w.P()) {
                    w.Y(333154241, i9, -1, "androidx.compose.material3.CircularProgressIndicator (ProgressIndicator.kt:630)");
                }
                stroke = new Stroke(((d) mVarA.l(g1.f())).T1(fG), 0.0f, i15, 0, null, 26, null);
                q0 q0VarG2 = v0.g(null, mVarA, 0, 1);
                o0<Float> o0VarA2 = A();
                int i110 = q0.f315f;
                int i21 = o0.f297d;
                v4VarC = v0.c(q0VarG2, 0.0f, 1080.0f, o0VarA2, null, mVarA, i110 | 432 | (i21 << 9), 8);
                v4VarC2 = v0.c(q0VarG2, 0.0f, 360.0f, C(), null, mVarA, i110 | 432 | (i21 << 9), 8);
                v4VarC3 = v0.c(q0VarG2, 0.1f, 0.87f, B(), null, mVarA, i110 | 432 | (i21 << 9), 8);
                mVar2 = mVarA;
                e eVarR2 = i3.r(h2.c(eVar4), f15462d);
                boolean zChanged3 = mVar2.changed(v4VarC3);
                e eVar6 = eVar4;
                if ((57344 & i9) == 16384) {
                    z6 = true;
                } else {
                    z6 = false;
                }
                boolean z11 = z6 | zChanged3;
                if ((458752 & i9) == 131072) {
                    z7 = true;
                } else {
                    z7 = false;
                }
                boolean z12 = z11 | z7;
                if ((i9 & 896) == 256) {
                    z8 = true;
                } else {
                    z8 = false;
                }
                zChanged = z12 | z8 | mVar2.changed(v4VarC) | mVar2.changed(v4VarC2) | ((((i9 & 7168) ^ 3072) <= 2048 && mVar2.x(jE)) || (i9 & 3072) == 2048) | mVar2.P(stroke) | ((((i9 & 112) ^ 48) <= 32 && mVar2.x(jC)) || (i9 & 48) == 32);
                objN = mVar2.N();
                if (zChanged) {
                    j11 = jE;
                    j12 = jC;
                    f12 = fG;
                    objN = new Function1() { // from class: i1.la
                        public final Object invoke(Object obj) {
                            return C0310va.m(v4VarC3, i15, f11, f12, v4VarC, v4VarC2, j11, stroke, j12, (f) obj);
                        }
                    };
                    mVar2.G(objN);
                } else {
                    j11 = jE;
                    j12 = jC;
                    f12 = fG;
                    objN = new Function1() { // from class: i1.la
                        public final Object invoke(Object obj) {
                            return C0310va.m(v4VarC3, i15, f11, f12, v4VarC, v4VarC2, j11, stroke, j12, (f) obj);
                        }
                    };
                    mVar2.G(objN);
                }
                androidx.compose.foundation.w.b(eVarR2, (Function1) objN, mVar2, 0);
                if (w.P()) {
                    w.X();
                }
                eVar3 = eVar6;
                i14 = i15;
                f9 = f11;
                f10 = f12;
                j10 = j11;
                j9 = j12;
            } else {
                mVar2 = mVarA;
                mVar2.n();
                eVar3 = eVar2;
                j9 = jC;
                f9 = f8;
                f10 = fG;
                i14 = iD;
                j10 = j8;
            }
            w3VarC = mVar2.C();
            if (w3VarC != null) {
                w3VarC.a(new Function2() { // from class: i1.ma
                    public final Object invoke(Object obj, Object obj2) {
                        return C0310va.n(eVar3, j9, f10, j10, i14, f9, i7, i8, (m) obj, ((Integer) obj2).intValue());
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
                if (mVarA.w(iD)) {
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
                    if (mVarA.u(f8)) {
                        i13 = 131072;
                    } else {
                        i13 = 65536;
                    }
                    i9 |= i13;
                }
            }
            if ((i9 & 74899) != 74898) {
                z5 = true;
            } else {
                z5 = false;
            }
            if (mVarA.e(z5, i9 & 1)) {
                mVarA.Q();
                if ((i7 & 1) != 0) {
                    if (i17 != 0) {
                        eVar4 = e.INSTANCE;
                    } else {
                        eVar4 = eVar2;
                    }
                    if ((i8 & 2) != 0) {
                        jC = ka.f14044a.c(mVarA, 6);
                        i9 &= -113;
                    }
                    if (i18 != 0) {
                        fG = ka.f14044a.g();
                    }
                    if ((i8 & 8) != 0) {
                        jE = ka.f14044a.e(mVarA, 6);
                        i9 &= -7169;
                    } else {
                        jE = j8;
                    }
                    if (i10 != 0) {
                        iD = ka.f14044a.d();
                    }
                    if (i12 != 0) {
                        f11 = ka.f14044a.f();
                    } else {
                        f11 = f8;
                    }
                    i15 = iD;
                } else {
                    if (i17 != 0) {
                        eVar4 = e.INSTANCE;
                    } else {
                        eVar4 = eVar2;
                    }
                    if ((i8 & 2) != 0) {
                        jC = ka.f14044a.c(mVarA, 6);
                        i9 &= -113;
                    }
                    if (i18 != 0) {
                        fG = ka.f14044a.g();
                    }
                    if ((i8 & 8) != 0) {
                        jE = ka.f14044a.e(mVarA, 6);
                        i9 &= -7169;
                    } else {
                        jE = j8;
                    }
                    if (i10 != 0) {
                        iD = ka.f14044a.d();
                    }
                    if (i12 != 0) {
                        f11 = ka.f14044a.f();
                    } else {
                        f11 = f8;
                    }
                    i15 = iD;
                }
                mVarA.H();
                if (w.P()) {
                    w.Y(333154241, i9, -1, "androidx.compose.material3.CircularProgressIndicator (ProgressIndicator.kt:630)");
                }
                stroke = new Stroke(((d) mVarA.l(g1.f())).T1(fG), 0.0f, i15, 0, null, 26, null);
                q0 q0VarG3 = v0.g(null, mVarA, 0, 1);
                o0<Float> o0VarA3 = A();
                int i111 = q0.f315f;
                int i22 = o0.f297d;
                v4VarC = v0.c(q0VarG3, 0.0f, 1080.0f, o0VarA3, null, mVarA, i111 | 432 | (i22 << 9), 8);
                v4VarC2 = v0.c(q0VarG3, 0.0f, 360.0f, C(), null, mVarA, i111 | 432 | (i22 << 9), 8);
                v4VarC3 = v0.c(q0VarG3, 0.1f, 0.87f, B(), null, mVarA, i111 | 432 | (i22 << 9), 8);
                mVar2 = mVarA;
                e eVarR3 = i3.r(h2.c(eVar4), f15462d);
                boolean zChanged4 = mVar2.changed(v4VarC3);
                e eVar7 = eVar4;
                if ((57344 & i9) == 16384) {
                    z6 = true;
                } else {
                    z6 = false;
                }
                boolean z13 = z6 | zChanged4;
                if ((458752 & i9) == 131072) {
                    z7 = true;
                } else {
                    z7 = false;
                }
                boolean z14 = z13 | z7;
                if ((i9 & 896) == 256) {
                    z8 = true;
                } else {
                    z8 = false;
                }
                zChanged = z14 | z8 | mVar2.changed(v4VarC) | mVar2.changed(v4VarC2) | ((((i9 & 7168) ^ 3072) <= 2048 && mVar2.x(jE)) || (i9 & 3072) == 2048) | mVar2.P(stroke) | ((((i9 & 112) ^ 48) <= 32 && mVar2.x(jC)) || (i9 & 48) == 32);
                objN = mVar2.N();
                if (zChanged) {
                    j11 = jE;
                    j12 = jC;
                    f12 = fG;
                    objN = new Function1() { // from class: i1.la
                        public final Object invoke(Object obj) {
                            return C0310va.m(v4VarC3, i15, f11, f12, v4VarC, v4VarC2, j11, stroke, j12, (f) obj);
                        }
                    };
                    mVar2.G(objN);
                } else {
                    j11 = jE;
                    j12 = jC;
                    f12 = fG;
                    objN = new Function1() { // from class: i1.la
                        public final Object invoke(Object obj) {
                            return C0310va.m(v4VarC3, i15, f11, f12, v4VarC, v4VarC2, j11, stroke, j12, (f) obj);
                        }
                    };
                    mVar2.G(objN);
                }
                androidx.compose.foundation.w.b(eVarR3, (Function1) objN, mVar2, 0);
                if (w.P()) {
                    w.X();
                }
                eVar3 = eVar7;
                i14 = i15;
                f9 = f11;
                f10 = f12;
                j10 = j11;
                j9 = j12;
            } else {
                mVar2 = mVarA;
                mVar2.n();
                eVar3 = eVar2;
                j9 = jC;
                f9 = f8;
                f10 = fG;
                i14 = iD;
                j10 = j8;
            }
            w3VarC = mVar2.C();
            if (w3VarC != null) {
                w3VarC.a(new Function2() { // from class: i1.ma
                    public final Object invoke(Object obj, Object obj2) {
                        return C0310va.n(eVar3, j9, f10, j10, i14, f9, i7, i8, (m) obj, ((Integer) obj2).intValue());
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
                if (mVarA.u(f8)) {
                    i13 = 131072;
                } else {
                    i13 = 65536;
                }
                i9 |= i13;
            }
        }
        if ((i9 & 74899) != 74898) {
            z5 = true;
        } else {
            z5 = false;
        }
        if (mVarA.e(z5, i9 & 1)) {
            mVarA.Q();
            if ((i7 & 1) != 0) {
                if (i17 != 0) {
                    eVar4 = e.INSTANCE;
                } else {
                    eVar4 = eVar2;
                }
                if ((i8 & 2) != 0) {
                    jC = ka.f14044a.c(mVarA, 6);
                    i9 &= -113;
                }
                if (i18 != 0) {
                    fG = ka.f14044a.g();
                }
                if ((i8 & 8) != 0) {
                    jE = ka.f14044a.e(mVarA, 6);
                    i9 &= -7169;
                } else {
                    jE = j8;
                }
                if (i10 != 0) {
                    iD = ka.f14044a.d();
                }
                if (i12 != 0) {
                    f11 = ka.f14044a.f();
                } else {
                    f11 = f8;
                }
                i15 = iD;
            } else {
                if (i17 != 0) {
                    eVar4 = e.INSTANCE;
                } else {
                    eVar4 = eVar2;
                }
                if ((i8 & 2) != 0) {
                    jC = ka.f14044a.c(mVarA, 6);
                    i9 &= -113;
                }
                if (i18 != 0) {
                    fG = ka.f14044a.g();
                }
                if ((i8 & 8) != 0) {
                    jE = ka.f14044a.e(mVarA, 6);
                    i9 &= -7169;
                } else {
                    jE = j8;
                }
                if (i10 != 0) {
                    iD = ka.f14044a.d();
                }
                if (i12 != 0) {
                    f11 = ka.f14044a.f();
                } else {
                    f11 = f8;
                }
                i15 = iD;
            }
            mVarA.H();
            if (w.P()) {
                w.Y(333154241, i9, -1, "androidx.compose.material3.CircularProgressIndicator (ProgressIndicator.kt:630)");
            }
            stroke = new Stroke(((d) mVarA.l(g1.f())).T1(fG), 0.0f, i15, 0, null, 26, null);
            q0 q0VarG4 = v0.g(null, mVarA, 0, 1);
            o0<Float> o0VarA4 = A();
            int i112 = q0.f315f;
            int i23 = o0.f297d;
            v4VarC = v0.c(q0VarG4, 0.0f, 1080.0f, o0VarA4, null, mVarA, i112 | 432 | (i23 << 9), 8);
            v4VarC2 = v0.c(q0VarG4, 0.0f, 360.0f, C(), null, mVarA, i112 | 432 | (i23 << 9), 8);
            v4VarC3 = v0.c(q0VarG4, 0.1f, 0.87f, B(), null, mVarA, i112 | 432 | (i23 << 9), 8);
            mVar2 = mVarA;
            e eVarR4 = i3.r(h2.c(eVar4), f15462d);
            boolean zChanged5 = mVar2.changed(v4VarC3);
            e eVar8 = eVar4;
            if ((57344 & i9) == 16384) {
                z6 = true;
            } else {
                z6 = false;
            }
            boolean z15 = z6 | zChanged5;
            if ((458752 & i9) == 131072) {
                z7 = true;
            } else {
                z7 = false;
            }
            boolean z16 = z15 | z7;
            if ((i9 & 896) == 256) {
                z8 = true;
            } else {
                z8 = false;
            }
            zChanged = z16 | z8 | mVar2.changed(v4VarC) | mVar2.changed(v4VarC2) | ((((i9 & 7168) ^ 3072) <= 2048 && mVar2.x(jE)) || (i9 & 3072) == 2048) | mVar2.P(stroke) | ((((i9 & 112) ^ 48) <= 32 && mVar2.x(jC)) || (i9 & 48) == 32);
            objN = mVar2.N();
            if (zChanged) {
                j11 = jE;
                j12 = jC;
                f12 = fG;
                objN = new Function1() { // from class: i1.la
                    public final Object invoke(Object obj) {
                        return C0310va.m(v4VarC3, i15, f11, f12, v4VarC, v4VarC2, j11, stroke, j12, (f) obj);
                    }
                };
                mVar2.G(objN);
            } else {
                j11 = jE;
                j12 = jC;
                f12 = fG;
                objN = new Function1() { // from class: i1.la
                    public final Object invoke(Object obj) {
                        return C0310va.m(v4VarC3, i15, f11, f12, v4VarC, v4VarC2, j11, stroke, j12, (f) obj);
                    }
                };
                mVar2.G(objN);
            }
            androidx.compose.foundation.w.b(eVarR4, (Function1) objN, mVar2, 0);
            if (w.P()) {
                w.X();
            }
            eVar3 = eVar8;
            i14 = i15;
            f9 = f11;
            f10 = f12;
            j10 = j11;
            j9 = j12;
        } else {
            mVar2 = mVarA;
            mVar2.n();
            eVar3 = eVar2;
            j9 = jC;
            f9 = f8;
            f10 = fG;
            i14 = iD;
            j10 = j8;
        }
        w3VarC = mVar2.C();
        if (w3VarC != null) {
            w3VarC.a(new Function2() { // from class: i1.ma
                public final Object invoke(Object obj, Object obj2) {
                    return C0310va.n(eVar3, j9, f10, j10, i14, f9, i7, i8, (m) obj, ((Integer) obj2).intValue());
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
    public static final /* synthetic */ void l(e eVar, long j6, float f6, long j7, int i6, m mVar, final int i7, final int i8) {
        e eVar2;
        int i9;
        long jC;
        float fG;
        long jE;
        int i10;
        int iD;
        int i11;
        boolean z5;
        m mVar2;
        final e eVar3;
        final long j8;
        final float f7;
        final long j9;
        final int i12;
        w3 w3VarC;
        e eVar4;
        float f8;
        e eVar5;
        long j10;
        m mVarA = mVar.A(-115871647);
        int i13 = i8 & 1;
        if (i13 != 0) {
            i9 = i7 | 6;
            eVar2 = eVar;
        } else if ((i7 & 6) == 0) {
            eVar2 = eVar;
            i9 = (mVarA.changed(eVar2) ? 4 : 2) | i7;
        } else {
            eVar2 = eVar;
            i9 = i7;
        }
        if ((i7 & 48) == 0) {
            if ((i8 & 2) == 0) {
                jC = j6;
                int i14 = mVarA.x(jC) ? 32 : 16;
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
                i9 |= mVarA.u(fG) ? 256 : 128;
            }
            if ((i7 & 3072) == 0) {
                if ((i8 & 8) == 0) {
                    jE = j7;
                    int i16 = mVarA.x(jE) ? 2048 : 1024;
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
                    if (mVarA.w(iD)) {
                        i11 = 16384;
                    } else {
                        i11 = 8192;
                    }
                    i9 |= i11;
                }
                if ((i9 & 9363) != 9362) {
                    z5 = true;
                } else {
                    z5 = false;
                }
                if (mVarA.e(z5, i9 & 1)) {
                    mVarA.Q();
                    if ((i7 & 1) != 0 || mVarA.p()) {
                        if (i13 != 0) {
                            eVar4 = e.INSTANCE;
                        } else {
                            eVar4 = eVar2;
                        }
                        if ((i8 & 2) != 0) {
                            jC = ka.f14044a.c(mVarA, 6);
                            i9 &= -113;
                        }
                        if (i15 != 0) {
                            fG = ka.f14044a.g();
                        }
                        if ((i8 & 8) != 0) {
                            jE = ka.f14044a.e(mVarA, 6);
                            i9 &= -7169;
                        }
                        if (i10 != 0) {
                            iD = ka.f14044a.d();
                            f8 = fG;
                            j10 = jE;
                            eVar5 = eVar4;
                        } else {
                            f8 = fG;
                            eVar5 = eVar4;
                        }
                        long j11 = jC;
                        mVarA.H();
                        if (w.P()) {
                            w.Y(-115871647, i9, -1, "androidx.compose.material3.CircularProgressIndicator (ProgressIndicator.kt:594)");
                        }
                        mVar2 = mVarA;
                        k(eVar5, j11, f8, j10, iD, ka.f14044a.f(), mVar2, (i9 & 14) | 196608 | (i9 & 112) | (i9 & 896) | (i9 & 7168) | (57344 & i9), 0);
                        if (w.P()) {
                            w.X();
                        }
                        eVar3 = eVar5;
                        j8 = j11;
                        f7 = f8;
                        j9 = j10;
                        i12 = iD;
                    } else {
                        mVarA.n();
                        if ((i8 & 2) != 0) {
                            i9 &= -113;
                        }
                        if ((i8 & 8) != 0) {
                            i9 &= -7169;
                        }
                        f8 = fG;
                        eVar5 = eVar2;
                    }
                    j10 = jE;
                    long j12 = jC;
                    mVarA.H();
                    if (w.P()) {
                        w.Y(-115871647, i9, -1, "androidx.compose.material3.CircularProgressIndicator (ProgressIndicator.kt:594)");
                    }
                    mVar2 = mVarA;
                    k(eVar5, j12, f8, j10, iD, ka.f14044a.f(), mVar2, (i9 & 14) | 196608 | (i9 & 112) | (i9 & 896) | (i9 & 7168) | (57344 & i9), 0);
                    if (w.P()) {
                        w.X();
                    }
                    eVar3 = eVar5;
                    j8 = j12;
                    f7 = f8;
                    j9 = j10;
                    i12 = iD;
                } else {
                    mVar2 = mVarA;
                    mVar2.n();
                    eVar3 = eVar2;
                    j8 = jC;
                    f7 = fG;
                    j9 = jE;
                    i12 = iD;
                }
                w3VarC = mVar2.C();
                if (w3VarC != null) {
                    w3VarC.a(new Function2() { // from class: i1.na
                        public final Object invoke(Object obj, Object obj2) {
                            return C0310va.o(eVar3, j8, f7, j9, i12, i7, i8, (m) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i9 |= 24576;
            iD = i6;
            if ((i9 & 9363) != 9362) {
                z5 = true;
            } else {
                z5 = false;
            }
            if (mVarA.e(z5, i9 & 1)) {
                mVarA.Q();
                if ((i7 & 1) != 0) {
                    if (i13 != 0) {
                        eVar4 = e.INSTANCE;
                    } else {
                        eVar4 = eVar2;
                    }
                    if ((i8 & 2) != 0) {
                        jC = ka.f14044a.c(mVarA, 6);
                        i9 &= -113;
                    }
                    if (i15 != 0) {
                        fG = ka.f14044a.g();
                    }
                    if ((i8 & 8) != 0) {
                        jE = ka.f14044a.e(mVarA, 6);
                        i9 &= -7169;
                    }
                    if (i10 != 0) {
                        iD = ka.f14044a.d();
                        f8 = fG;
                        j10 = jE;
                        eVar5 = eVar4;
                    } else {
                        f8 = fG;
                        eVar5 = eVar4;
                        j10 = jE;
                    }
                } else {
                    if (i13 != 0) {
                        eVar4 = e.INSTANCE;
                    } else {
                        eVar4 = eVar2;
                    }
                    if ((i8 & 2) != 0) {
                        jC = ka.f14044a.c(mVarA, 6);
                        i9 &= -113;
                    }
                    if (i15 != 0) {
                        fG = ka.f14044a.g();
                    }
                    if ((i8 & 8) != 0) {
                        jE = ka.f14044a.e(mVarA, 6);
                        i9 &= -7169;
                    }
                    if (i10 != 0) {
                        iD = ka.f14044a.d();
                        f8 = fG;
                        j10 = jE;
                        eVar5 = eVar4;
                    } else {
                        f8 = fG;
                        eVar5 = eVar4;
                        j10 = jE;
                    }
                }
                long j13 = jC;
                mVarA.H();
                if (w.P()) {
                    w.Y(-115871647, i9, -1, "androidx.compose.material3.CircularProgressIndicator (ProgressIndicator.kt:594)");
                }
                mVar2 = mVarA;
                k(eVar5, j13, f8, j10, iD, ka.f14044a.f(), mVar2, (i9 & 14) | 196608 | (i9 & 112) | (i9 & 896) | (i9 & 7168) | (57344 & i9), 0);
                if (w.P()) {
                    w.X();
                }
                eVar3 = eVar5;
                j8 = j13;
                f7 = f8;
                j9 = j10;
                i12 = iD;
            } else {
                mVar2 = mVarA;
                mVar2.n();
                eVar3 = eVar2;
                j8 = jC;
                f7 = fG;
                j9 = jE;
                i12 = iD;
            }
            w3VarC = mVar2.C();
            if (w3VarC != null) {
                w3VarC.a(new Function2() { // from class: i1.na
                    public final Object invoke(Object obj, Object obj2) {
                        return C0310va.o(eVar3, j8, f7, j9, i12, i7, i8, (m) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i9 |= 384;
        fG = f6;
        if ((i7 & 3072) == 0) {
            if ((i8 & 8) == 0) {
                jE = j7;
                if (mVarA.x(jE)) {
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
                if (mVarA.w(iD)) {
                    i11 = 16384;
                } else {
                    i11 = 8192;
                }
                i9 |= i11;
            }
            if ((i9 & 9363) != 9362) {
                z5 = true;
            } else {
                z5 = false;
            }
            if (mVarA.e(z5, i9 & 1)) {
                mVarA.Q();
                if ((i7 & 1) != 0) {
                    if (i13 != 0) {
                        eVar4 = e.INSTANCE;
                    } else {
                        eVar4 = eVar2;
                    }
                    if ((i8 & 2) != 0) {
                        jC = ka.f14044a.c(mVarA, 6);
                        i9 &= -113;
                    }
                    if (i15 != 0) {
                        fG = ka.f14044a.g();
                    }
                    if ((i8 & 8) != 0) {
                        jE = ka.f14044a.e(mVarA, 6);
                        i9 &= -7169;
                    }
                    if (i10 != 0) {
                        iD = ka.f14044a.d();
                        f8 = fG;
                        j10 = jE;
                        eVar5 = eVar4;
                    } else {
                        f8 = fG;
                        eVar5 = eVar4;
                        j10 = jE;
                    }
                } else {
                    if (i13 != 0) {
                        eVar4 = e.INSTANCE;
                    } else {
                        eVar4 = eVar2;
                    }
                    if ((i8 & 2) != 0) {
                        jC = ka.f14044a.c(mVarA, 6);
                        i9 &= -113;
                    }
                    if (i15 != 0) {
                        fG = ka.f14044a.g();
                    }
                    if ((i8 & 8) != 0) {
                        jE = ka.f14044a.e(mVarA, 6);
                        i9 &= -7169;
                    }
                    if (i10 != 0) {
                        iD = ka.f14044a.d();
                        f8 = fG;
                        j10 = jE;
                        eVar5 = eVar4;
                    } else {
                        f8 = fG;
                        eVar5 = eVar4;
                        j10 = jE;
                    }
                }
                long j14 = jC;
                mVarA.H();
                if (w.P()) {
                    w.Y(-115871647, i9, -1, "androidx.compose.material3.CircularProgressIndicator (ProgressIndicator.kt:594)");
                }
                mVar2 = mVarA;
                k(eVar5, j14, f8, j10, iD, ka.f14044a.f(), mVar2, (i9 & 14) | 196608 | (i9 & 112) | (i9 & 896) | (i9 & 7168) | (57344 & i9), 0);
                if (w.P()) {
                    w.X();
                }
                eVar3 = eVar5;
                j8 = j14;
                f7 = f8;
                j9 = j10;
                i12 = iD;
            } else {
                mVar2 = mVarA;
                mVar2.n();
                eVar3 = eVar2;
                j8 = jC;
                f7 = fG;
                j9 = jE;
                i12 = iD;
            }
            w3VarC = mVar2.C();
            if (w3VarC != null) {
                w3VarC.a(new Function2() { // from class: i1.na
                    public final Object invoke(Object obj, Object obj2) {
                        return C0310va.o(eVar3, j8, f7, j9, i12, i7, i8, (m) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i9 |= 24576;
        iD = i6;
        if ((i9 & 9363) != 9362) {
            z5 = true;
        } else {
            z5 = false;
        }
        if (mVarA.e(z5, i9 & 1)) {
            mVarA.Q();
            if ((i7 & 1) != 0) {
                if (i13 != 0) {
                    eVar4 = e.INSTANCE;
                } else {
                    eVar4 = eVar2;
                }
                if ((i8 & 2) != 0) {
                    jC = ka.f14044a.c(mVarA, 6);
                    i9 &= -113;
                }
                if (i15 != 0) {
                    fG = ka.f14044a.g();
                }
                if ((i8 & 8) != 0) {
                    jE = ka.f14044a.e(mVarA, 6);
                    i9 &= -7169;
                }
                if (i10 != 0) {
                    iD = ka.f14044a.d();
                    f8 = fG;
                    j10 = jE;
                    eVar5 = eVar4;
                } else {
                    f8 = fG;
                    eVar5 = eVar4;
                    j10 = jE;
                }
            } else {
                if (i13 != 0) {
                    eVar4 = e.INSTANCE;
                } else {
                    eVar4 = eVar2;
                }
                if ((i8 & 2) != 0) {
                    jC = ka.f14044a.c(mVarA, 6);
                    i9 &= -113;
                }
                if (i15 != 0) {
                    fG = ka.f14044a.g();
                }
                if ((i8 & 8) != 0) {
                    jE = ka.f14044a.e(mVarA, 6);
                    i9 &= -7169;
                }
                if (i10 != 0) {
                    iD = ka.f14044a.d();
                    f8 = fG;
                    j10 = jE;
                    eVar5 = eVar4;
                } else {
                    f8 = fG;
                    eVar5 = eVar4;
                    j10 = jE;
                }
            }
            long j15 = jC;
            mVarA.H();
            if (w.P()) {
                w.Y(-115871647, i9, -1, "androidx.compose.material3.CircularProgressIndicator (ProgressIndicator.kt:594)");
            }
            mVar2 = mVarA;
            k(eVar5, j15, f8, j10, iD, ka.f14044a.f(), mVar2, (i9 & 14) | 196608 | (i9 & 112) | (i9 & 896) | (i9 & 7168) | (57344 & i9), 0);
            if (w.P()) {
                w.X();
            }
            eVar3 = eVar5;
            j8 = j15;
            f7 = f8;
            j9 = j10;
            i12 = iD;
        } else {
            mVar2 = mVarA;
            mVar2.n();
            eVar3 = eVar2;
            j8 = jC;
            f7 = fG;
            j9 = jE;
            i12 = iD;
        }
        w3VarC = mVar2.C();
        if (w3VarC != null) {
            w3VarC.a(new Function2() { // from class: i1.na
                public final Object invoke(Object obj, Object obj2) {
                    return C0310va.o(eVar3, j8, f7, j9, i12, i7, i8, (m) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit m(v4 v4Var, int i6, float f6, float f7, v4 v4Var2, v4 v4Var3, long j6, Stroke stroke, long j7, f fVar) {
        float fFloatValue = ((Number) v4Var.getValue()).floatValue() * 360.0f;
        if (!z1.e(i6, z1.INSTANCE.a()) && Float.intBitsToFloat((int) (fVar.b() & 4294967295L)) <= Float.intBitsToFloat((int) (fVar.b() >> 32))) {
            f6 = h.h(f6 + f7);
        }
        float fW0 = (f6 / ((float) (((double) fVar.w0(Float.intBitsToFloat((int) (fVar.b() >> 32)))) * 3.141592653589793d))) * 360.0f;
        float fFloatValue2 = ((Number) v4Var2.getValue()).floatValue() + ((Number) v4Var3.getValue()).floatValue();
        long jI0 = fVar.I0();
        j2.d drawContext = fVar.getDrawContext();
        long jB = drawContext.b();
        drawContext.d().u();
        try {
            drawContext.getTransform().h(fFloatValue2, jI0);
            x(fVar, fFloatValue + Math.min(fFloatValue, fW0), (360.0f - fFloatValue) - (Math.min(fFloatValue, fW0) * 2), j6, stroke);
            y(fVar, 0.0f, fFloatValue, j7, stroke);
            return Unit.INSTANCE;
        } finally {
            drawContext.d().o();
            drawContext.e(jB);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit n(e eVar, long j6, float f6, long j7, int i6, float f7, int i7, int i8, m mVar, int i9) {
        k(eVar, j6, f6, j7, i6, f7, mVar, b3.a(i7 | 1), i8);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit o(e eVar, long j6, float f6, long j7, int i6, int i7, int i8, m mVar, int i9) {
        l(eVar, j6, f6, j7, i6, mVar, b3.a(i7 | 1), i8);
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
    public static final void p(@NotNull final Function0<Float> function0, @Nullable e eVar, long j6, long j7, int i6, float f6, @Nullable Function1<? super f, Unit> function1, @Nullable m mVar, final int i7, final int i8) {
        int i9;
        e eVar2;
        final long jH;
        long jK;
        int i10;
        int i11;
        int i12;
        int i13;
        float fI;
        int i14;
        boolean z5;
        boolean z6;
        final float f7;
        e eVar3;
        final int i15;
        final long j8;
        final long j9;
        final Function1<? super f, Unit> function2;
        w3 w3VarC;
        final int iJ;
        Function1<? super f, Unit> function3;
        final float f8;
        final int i16;
        boolean z7;
        boolean z8;
        Object objN;
        boolean z9;
        Object objN2;
        final Function0 function4;
        boolean zChanged;
        Object objN3;
        boolean z10;
        boolean z11;
        boolean z12;
        Object objN4;
        final Function1<? super f, Unit> function5;
        final long j10;
        int i17;
        int i18;
        int i19;
        m mVarA = mVar.A(-339970038);
        if ((i8 & 1) != 0) {
            i9 = i7 | 6;
        } else if ((i7 & 6) == 0) {
            i9 = (mVarA.P(function0) ? 4 : 2) | i7;
        } else {
            i9 = i7;
        }
        int i20 = i8 & 2;
        if (i20 == 0) {
            if ((i7 & 48) == 0) {
                eVar2 = eVar;
                i9 |= mVarA.changed(eVar2) ? 32 : 16;
            }
            if ((i7 & 384) == 0) {
                jH = j6;
                if ((i8 & 4) == 0 || !mVarA.x(jH)) {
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
                if ((i8 & 8) == 0 || !mVarA.x(jK)) {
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
                    if (mVarA.w(i11)) {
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
                        if (mVarA.u(fI)) {
                            i14 = 131072;
                        } else {
                            i14 = 65536;
                        }
                        i9 |= i14;
                    }
                }
                if ((i7 & 1572864) != 0) {
                    if ((i8 & 64) == 0 || !mVarA.P(function1)) {
                        i17 = 524288;
                    } else {
                        i17 = 1048576;
                    }
                    i9 |= i17;
                }
                z5 = true;
                if ((i9 & 599187) != 599186) {
                    z6 = true;
                } else {
                    z6 = false;
                }
                if (mVarA.e(z6, i9 & 1)) {
                    mVarA.Q();
                    if ((i7 & 1) != 0 || mVarA.p()) {
                        if (i20 != 0) {
                            eVar3 = e.INSTANCE;
                        } else {
                            eVar3 = eVar2;
                        }
                        if ((i8 & 4) != 0) {
                            jH = ka.f14044a.h(mVarA, 6);
                            i9 &= -897;
                        }
                        if ((i8 & 8) != 0) {
                            jK = ka.f14044a.k(mVarA, 6);
                            i9 &= -7169;
                        }
                        if (i10 != 0) {
                            iJ = ka.f14044a.j();
                        } else {
                            iJ = i11;
                        }
                        if (i13 != 0) {
                            fI = ka.f14044a.i();
                        }
                        if ((i8 & 64) != 0) {
                            boolean z13 = (((i9 & 896) ^ 384) <= 256 && mVarA.x(jH)) || (i9 & 384) == 256;
                            if ((57344 & i9) == 16384) {
                                z7 = true;
                            } else {
                                z7 = false;
                            }
                            z8 = z13 | z7;
                            objN = mVarA.N();
                            if (z8 || objN == m.INSTANCE.a()) {
                                objN = new Function1() { // from class: i1.oa
                                    public final Object invoke(Object obj) {
                                        return C0310va.r(jH, iJ, (f) obj);
                                    }
                                };
                                mVarA.G(objN);
                            }
                            function3 = (Function1) objN;
                            i9 &= -3670017;
                        } else {
                            function3 = function1;
                        }
                        f8 = fI;
                        i16 = iJ;
                    } else {
                        mVarA.n();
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
                        eVar3 = eVar2;
                        i16 = i11;
                    }
                    mVarA.H();
                    if (w.P()) {
                        w.Y(-339970038, i9, -1, "androidx.compose.material3.LinearProgressIndicator (ProgressIndicator.kt:153)");
                    }
                    if ((i9 & 14) == 4) {
                        z9 = true;
                    } else {
                        z9 = false;
                    }
                    objN2 = mVarA.N();
                    if (z9 || objN2 == m.INSTANCE.a()) {
                        objN2 = new Function0() { // from class: i1.pa
                            public final Object invoke() {
                                return Float.valueOf(C0310va.s(function0));
                            }
                        };
                        mVarA.G(objN2);
                    }
                    function4 = (Function0) objN2;
                    e eVarThen = eVar3.then(o.n());
                    zChanged = mVarA.changed(function4);
                    objN3 = mVarA.N();
                    if (zChanged || objN3 == m.INSTANCE.a()) {
                        objN3 = new Function1() { // from class: i1.qa
                            public final Object invoke(Object obj) {
                                return C0310va.t(function4, (p002g3.g0) obj);
                            }
                        };
                        mVarA.G(objN3);
                    }
                    e eVarT = i3.t(u.e(eVarThen, true, (Function1) objN3), f15459a, f15460b);
                    if ((57344 & i9) == 16384) {
                        z10 = true;
                    } else {
                        z10 = false;
                    }
                    if ((458752 & i9) == 131072) {
                        z11 = true;
                    } else {
                        z11 = false;
                    }
                    boolean zChanged2 = z10 | z11 | mVarA.changed(function4) | ((((i9 & 7168) ^ 3072) <= 2048 && mVarA.x(jK)) || (i9 & 3072) == 2048) | ((((i9 & 896) ^ 384) <= 256 && mVarA.x(jH)) || (i9 & 384) == 256);
                    if ((((3670016 & i9) ^ 1572864) > 1048576 || !mVarA.changed(function3)) && (i9 & 1572864) != 1048576) {
                    }
                    z12 = z5 | zChanged2;
                    objN4 = mVarA.N();
                    if (!z12 || objN4 == m.INSTANCE.a()) {
                        function5 = function3;
                        j10 = jH;
                        j9 = jK;
                        objN4 = new Function1() { // from class: i1.ra
                            public final Object invoke(Object obj) {
                                return C0310va.u(i16, f8, function4, j9, j10, function5, (f) obj);
                            }
                        };
                        mVarA.G(objN4);
                    } else {
                        function5 = function3;
                        j10 = jH;
                        j9 = jK;
                    }
                    androidx.compose.foundation.w.b(eVarT, (Function1) objN4, mVarA, 0);
                    if (w.P()) {
                        w.X();
                    }
                    i15 = i16;
                    f7 = f8;
                    j8 = j10;
                    function2 = function5;
                } else {
                    mVarA.n();
                    f7 = fI;
                    eVar3 = eVar2;
                    i15 = i11;
                    j8 = jH;
                    j9 = jK;
                    function2 = function1;
                }
                w3VarC = mVarA.C();
                if (w3VarC != null) {
                    final e eVar4 = eVar3;
                    final long j11 = j9;
                    w3VarC.a(new Function2() { // from class: i1.sa
                        public final Object invoke(Object obj, Object obj2) {
                            return C0310va.q(function0, eVar4, j8, j11, i15, f7, function2, i7, i8, (m) obj, ((Integer) obj2).intValue());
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
                    if (mVarA.u(fI)) {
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
            z5 = true;
            if ((i9 & 599187) != 599186) {
                z6 = true;
            } else {
                z6 = false;
            }
            if (mVarA.e(z6, i9 & 1)) {
                mVarA.Q();
                if ((i7 & 1) != 0) {
                    if (i20 != 0) {
                        eVar3 = e.INSTANCE;
                    } else {
                        eVar3 = eVar2;
                    }
                    if ((i8 & 4) != 0) {
                        jH = ka.f14044a.h(mVarA, 6);
                        i9 &= -897;
                    }
                    if ((i8 & 8) != 0) {
                        jK = ka.f14044a.k(mVarA, 6);
                        i9 &= -7169;
                    }
                    if (i10 != 0) {
                        iJ = ka.f14044a.j();
                    } else {
                        iJ = i11;
                    }
                    if (i13 != 0) {
                        fI = ka.f14044a.i();
                    }
                    if ((i8 & 64) != 0) {
                        if (((i9 & 896) ^ 384) <= 256) {
                        }
                        if ((57344 & i9) == 16384) {
                            z7 = true;
                        } else {
                            z7 = false;
                        }
                        z8 = z13 | z7;
                        objN = mVarA.N();
                        if (z8) {
                            objN = new Function1() { // from class: i1.oa
                                public final Object invoke(Object obj) {
                                    return C0310va.r(jH, iJ, (f) obj);
                                }
                            };
                            mVarA.G(objN);
                        } else {
                            objN = new Function1() { // from class: i1.oa
                                public final Object invoke(Object obj) {
                                    return C0310va.r(jH, iJ, (f) obj);
                                }
                            };
                            mVarA.G(objN);
                        }
                        function3 = (Function1) objN;
                        i9 &= -3670017;
                    } else {
                        function3 = function1;
                    }
                    f8 = fI;
                    i16 = iJ;
                } else {
                    if (i20 != 0) {
                        eVar3 = e.INSTANCE;
                    } else {
                        eVar3 = eVar2;
                    }
                    if ((i8 & 4) != 0) {
                        jH = ka.f14044a.h(mVarA, 6);
                        i9 &= -897;
                    }
                    if ((i8 & 8) != 0) {
                        jK = ka.f14044a.k(mVarA, 6);
                        i9 &= -7169;
                    }
                    if (i10 != 0) {
                        iJ = ka.f14044a.j();
                    } else {
                        iJ = i11;
                    }
                    if (i13 != 0) {
                        fI = ka.f14044a.i();
                    }
                    if ((i8 & 64) != 0) {
                        if (((i9 & 896) ^ 384) <= 256) {
                        }
                        if ((57344 & i9) == 16384) {
                            z7 = true;
                        } else {
                            z7 = false;
                        }
                        z8 = z13 | z7;
                        objN = mVarA.N();
                        if (z8) {
                            objN = new Function1() { // from class: i1.oa
                                public final Object invoke(Object obj) {
                                    return C0310va.r(jH, iJ, (f) obj);
                                }
                            };
                            mVarA.G(objN);
                        } else {
                            objN = new Function1() { // from class: i1.oa
                                public final Object invoke(Object obj) {
                                    return C0310va.r(jH, iJ, (f) obj);
                                }
                            };
                            mVarA.G(objN);
                        }
                        function3 = (Function1) objN;
                        i9 &= -3670017;
                    } else {
                        function3 = function1;
                    }
                    f8 = fI;
                    i16 = iJ;
                }
                mVarA.H();
                if (w.P()) {
                    w.Y(-339970038, i9, -1, "androidx.compose.material3.LinearProgressIndicator (ProgressIndicator.kt:153)");
                }
                if ((i9 & 14) == 4) {
                    z9 = true;
                } else {
                    z9 = false;
                }
                objN2 = mVarA.N();
                if (z9) {
                    objN2 = new Function0() { // from class: i1.pa
                        public final Object invoke() {
                            return Float.valueOf(C0310va.s(function0));
                        }
                    };
                    mVarA.G(objN2);
                } else {
                    objN2 = new Function0() { // from class: i1.pa
                        public final Object invoke() {
                            return Float.valueOf(C0310va.s(function0));
                        }
                    };
                    mVarA.G(objN2);
                }
                function4 = (Function0) objN2;
                e eVarThen2 = eVar3.then(o.n());
                zChanged = mVarA.changed(function4);
                objN3 = mVarA.N();
                if (zChanged) {
                    objN3 = new Function1() { // from class: i1.qa
                        public final Object invoke(Object obj) {
                            return C0310va.t(function4, (p002g3.g0) obj);
                        }
                    };
                    mVarA.G(objN3);
                } else {
                    objN3 = new Function1() { // from class: i1.qa
                        public final Object invoke(Object obj) {
                            return C0310va.t(function4, (p002g3.g0) obj);
                        }
                    };
                    mVarA.G(objN3);
                }
                e eVarT2 = i3.t(u.e(eVarThen2, true, (Function1) objN3), f15459a, f15460b);
                if ((57344 & i9) == 16384) {
                    z10 = true;
                } else {
                    z10 = false;
                }
                if ((458752 & i9) == 131072) {
                    z11 = true;
                } else {
                    z11 = false;
                }
                boolean zChanged3 = z10 | z11 | mVarA.changed(function4) | ((((i9 & 7168) ^ 3072) <= 2048 && mVarA.x(jK)) || (i9 & 3072) == 2048) | ((((i9 & 896) ^ 384) <= 256 && mVarA.x(jH)) || (i9 & 384) == 256);
                z5 = ((3670016 & i9) ^ 1572864) > 1048576 ? false : false;
                z12 = z5 | zChanged3;
                objN4 = mVarA.N();
                if (z12) {
                    function5 = function3;
                    j10 = jH;
                    j9 = jK;
                    objN4 = new Function1() { // from class: i1.ra
                        public final Object invoke(Object obj) {
                            return C0310va.u(i16, f8, function4, j9, j10, function5, (f) obj);
                        }
                    };
                    mVarA.G(objN4);
                } else {
                    function5 = function3;
                    j10 = jH;
                    j9 = jK;
                    objN4 = new Function1() { // from class: i1.ra
                        public final Object invoke(Object obj) {
                            return C0310va.u(i16, f8, function4, j9, j10, function5, (f) obj);
                        }
                    };
                    mVarA.G(objN4);
                }
                androidx.compose.foundation.w.b(eVarT2, (Function1) objN4, mVarA, 0);
                if (w.P()) {
                    w.X();
                }
                i15 = i16;
                f7 = f8;
                j8 = j10;
                function2 = function5;
            } else {
                mVarA.n();
                f7 = fI;
                eVar3 = eVar2;
                i15 = i11;
                j8 = jH;
                j9 = jK;
                function2 = function1;
            }
            w3VarC = mVarA.C();
            if (w3VarC != null) {
                final e eVar5 = eVar3;
                final long j12 = j9;
                w3VarC.a(new Function2() { // from class: i1.sa
                    public final Object invoke(Object obj, Object obj2) {
                        return C0310va.q(function0, eVar5, j8, j12, i15, f7, function2, i7, i8, (m) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i9 |= 48;
        eVar2 = eVar;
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
                if (mVarA.w(i11)) {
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
                    if (mVarA.u(fI)) {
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
            z5 = true;
            if ((i9 & 599187) != 599186) {
                z6 = true;
            } else {
                z6 = false;
            }
            if (mVarA.e(z6, i9 & 1)) {
                mVarA.Q();
                if ((i7 & 1) != 0) {
                    if (i20 != 0) {
                        eVar3 = e.INSTANCE;
                    } else {
                        eVar3 = eVar2;
                    }
                    if ((i8 & 4) != 0) {
                        jH = ka.f14044a.h(mVarA, 6);
                        i9 &= -897;
                    }
                    if ((i8 & 8) != 0) {
                        jK = ka.f14044a.k(mVarA, 6);
                        i9 &= -7169;
                    }
                    if (i10 != 0) {
                        iJ = ka.f14044a.j();
                    } else {
                        iJ = i11;
                    }
                    if (i13 != 0) {
                        fI = ka.f14044a.i();
                    }
                    if ((i8 & 64) != 0) {
                        if (((i9 & 896) ^ 384) <= 256) {
                        }
                        if ((57344 & i9) == 16384) {
                            z7 = true;
                        } else {
                            z7 = false;
                        }
                        z8 = z13 | z7;
                        objN = mVarA.N();
                        if (z8) {
                            objN = new Function1() { // from class: i1.oa
                                public final Object invoke(Object obj) {
                                    return C0310va.r(jH, iJ, (f) obj);
                                }
                            };
                            mVarA.G(objN);
                        } else {
                            objN = new Function1() { // from class: i1.oa
                                public final Object invoke(Object obj) {
                                    return C0310va.r(jH, iJ, (f) obj);
                                }
                            };
                            mVarA.G(objN);
                        }
                        function3 = (Function1) objN;
                        i9 &= -3670017;
                    } else {
                        function3 = function1;
                    }
                    f8 = fI;
                    i16 = iJ;
                } else {
                    if (i20 != 0) {
                        eVar3 = e.INSTANCE;
                    } else {
                        eVar3 = eVar2;
                    }
                    if ((i8 & 4) != 0) {
                        jH = ka.f14044a.h(mVarA, 6);
                        i9 &= -897;
                    }
                    if ((i8 & 8) != 0) {
                        jK = ka.f14044a.k(mVarA, 6);
                        i9 &= -7169;
                    }
                    if (i10 != 0) {
                        iJ = ka.f14044a.j();
                    } else {
                        iJ = i11;
                    }
                    if (i13 != 0) {
                        fI = ka.f14044a.i();
                    }
                    if ((i8 & 64) != 0) {
                        if (((i9 & 896) ^ 384) <= 256) {
                        }
                        if ((57344 & i9) == 16384) {
                            z7 = true;
                        } else {
                            z7 = false;
                        }
                        z8 = z13 | z7;
                        objN = mVarA.N();
                        if (z8) {
                            objN = new Function1() { // from class: i1.oa
                                public final Object invoke(Object obj) {
                                    return C0310va.r(jH, iJ, (f) obj);
                                }
                            };
                            mVarA.G(objN);
                        } else {
                            objN = new Function1() { // from class: i1.oa
                                public final Object invoke(Object obj) {
                                    return C0310va.r(jH, iJ, (f) obj);
                                }
                            };
                            mVarA.G(objN);
                        }
                        function3 = (Function1) objN;
                        i9 &= -3670017;
                    } else {
                        function3 = function1;
                    }
                    f8 = fI;
                    i16 = iJ;
                }
                mVarA.H();
                if (w.P()) {
                    w.Y(-339970038, i9, -1, "androidx.compose.material3.LinearProgressIndicator (ProgressIndicator.kt:153)");
                }
                if ((i9 & 14) == 4) {
                    z9 = true;
                } else {
                    z9 = false;
                }
                objN2 = mVarA.N();
                if (z9) {
                    objN2 = new Function0() { // from class: i1.pa
                        public final Object invoke() {
                            return Float.valueOf(C0310va.s(function0));
                        }
                    };
                    mVarA.G(objN2);
                } else {
                    objN2 = new Function0() { // from class: i1.pa
                        public final Object invoke() {
                            return Float.valueOf(C0310va.s(function0));
                        }
                    };
                    mVarA.G(objN2);
                }
                function4 = (Function0) objN2;
                e eVarThen3 = eVar3.then(o.n());
                zChanged = mVarA.changed(function4);
                objN3 = mVarA.N();
                if (zChanged) {
                    objN3 = new Function1() { // from class: i1.qa
                        public final Object invoke(Object obj) {
                            return C0310va.t(function4, (p002g3.g0) obj);
                        }
                    };
                    mVarA.G(objN3);
                } else {
                    objN3 = new Function1() { // from class: i1.qa
                        public final Object invoke(Object obj) {
                            return C0310va.t(function4, (p002g3.g0) obj);
                        }
                    };
                    mVarA.G(objN3);
                }
                e eVarT3 = i3.t(u.e(eVarThen3, true, (Function1) objN3), f15459a, f15460b);
                if ((57344 & i9) == 16384) {
                    z10 = true;
                } else {
                    z10 = false;
                }
                if ((458752 & i9) == 131072) {
                    z11 = true;
                } else {
                    z11 = false;
                }
                boolean zChanged4 = z10 | z11 | mVarA.changed(function4) | ((((i9 & 7168) ^ 3072) <= 2048 && mVarA.x(jK)) || (i9 & 3072) == 2048) | ((((i9 & 896) ^ 384) <= 256 && mVarA.x(jH)) || (i9 & 384) == 256);
                if (((3670016 & i9) ^ 1572864) > 1048576) {
                }
                z12 = z5 | zChanged4;
                objN4 = mVarA.N();
                if (z12) {
                    function5 = function3;
                    j10 = jH;
                    j9 = jK;
                    objN4 = new Function1() { // from class: i1.ra
                        public final Object invoke(Object obj) {
                            return C0310va.u(i16, f8, function4, j9, j10, function5, (f) obj);
                        }
                    };
                    mVarA.G(objN4);
                } else {
                    function5 = function3;
                    j10 = jH;
                    j9 = jK;
                    objN4 = new Function1() { // from class: i1.ra
                        public final Object invoke(Object obj) {
                            return C0310va.u(i16, f8, function4, j9, j10, function5, (f) obj);
                        }
                    };
                    mVarA.G(objN4);
                }
                androidx.compose.foundation.w.b(eVarT3, (Function1) objN4, mVarA, 0);
                if (w.P()) {
                    w.X();
                }
                i15 = i16;
                f7 = f8;
                j8 = j10;
                function2 = function5;
            } else {
                mVarA.n();
                f7 = fI;
                eVar3 = eVar2;
                i15 = i11;
                j8 = jH;
                j9 = jK;
                function2 = function1;
            }
            w3VarC = mVarA.C();
            if (w3VarC != null) {
                final e eVar6 = eVar3;
                final long j13 = j9;
                w3VarC.a(new Function2() { // from class: i1.sa
                    public final Object invoke(Object obj, Object obj2) {
                        return C0310va.q(function0, eVar6, j8, j13, i15, f7, function2, i7, i8, (m) obj, ((Integer) obj2).intValue());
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
                if (mVarA.u(fI)) {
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
        z5 = true;
        if ((i9 & 599187) != 599186) {
            z6 = true;
        } else {
            z6 = false;
        }
        if (mVarA.e(z6, i9 & 1)) {
            mVarA.Q();
            if ((i7 & 1) != 0) {
                if (i20 != 0) {
                    eVar3 = e.INSTANCE;
                } else {
                    eVar3 = eVar2;
                }
                if ((i8 & 4) != 0) {
                    jH = ka.f14044a.h(mVarA, 6);
                    i9 &= -897;
                }
                if ((i8 & 8) != 0) {
                    jK = ka.f14044a.k(mVarA, 6);
                    i9 &= -7169;
                }
                if (i10 != 0) {
                    iJ = ka.f14044a.j();
                } else {
                    iJ = i11;
                }
                if (i13 != 0) {
                    fI = ka.f14044a.i();
                }
                if ((i8 & 64) != 0) {
                    if (((i9 & 896) ^ 384) <= 256) {
                    }
                    if ((57344 & i9) == 16384) {
                        z7 = true;
                    } else {
                        z7 = false;
                    }
                    z8 = z13 | z7;
                    objN = mVarA.N();
                    if (z8) {
                        objN = new Function1() { // from class: i1.oa
                            public final Object invoke(Object obj) {
                                return C0310va.r(jH, iJ, (f) obj);
                            }
                        };
                        mVarA.G(objN);
                    } else {
                        objN = new Function1() { // from class: i1.oa
                            public final Object invoke(Object obj) {
                                return C0310va.r(jH, iJ, (f) obj);
                            }
                        };
                        mVarA.G(objN);
                    }
                    function3 = (Function1) objN;
                    i9 &= -3670017;
                } else {
                    function3 = function1;
                }
                f8 = fI;
                i16 = iJ;
            } else {
                if (i20 != 0) {
                    eVar3 = e.INSTANCE;
                } else {
                    eVar3 = eVar2;
                }
                if ((i8 & 4) != 0) {
                    jH = ka.f14044a.h(mVarA, 6);
                    i9 &= -897;
                }
                if ((i8 & 8) != 0) {
                    jK = ka.f14044a.k(mVarA, 6);
                    i9 &= -7169;
                }
                if (i10 != 0) {
                    iJ = ka.f14044a.j();
                } else {
                    iJ = i11;
                }
                if (i13 != 0) {
                    fI = ka.f14044a.i();
                }
                if ((i8 & 64) != 0) {
                    if (((i9 & 896) ^ 384) <= 256) {
                    }
                    if ((57344 & i9) == 16384) {
                        z7 = true;
                    } else {
                        z7 = false;
                    }
                    z8 = z13 | z7;
                    objN = mVarA.N();
                    if (z8) {
                        objN = new Function1() { // from class: i1.oa
                            public final Object invoke(Object obj) {
                                return C0310va.r(jH, iJ, (f) obj);
                            }
                        };
                        mVarA.G(objN);
                    } else {
                        objN = new Function1() { // from class: i1.oa
                            public final Object invoke(Object obj) {
                                return C0310va.r(jH, iJ, (f) obj);
                            }
                        };
                        mVarA.G(objN);
                    }
                    function3 = (Function1) objN;
                    i9 &= -3670017;
                } else {
                    function3 = function1;
                }
                f8 = fI;
                i16 = iJ;
            }
            mVarA.H();
            if (w.P()) {
                w.Y(-339970038, i9, -1, "androidx.compose.material3.LinearProgressIndicator (ProgressIndicator.kt:153)");
            }
            if ((i9 & 14) == 4) {
                z9 = true;
            } else {
                z9 = false;
            }
            objN2 = mVarA.N();
            if (z9) {
                objN2 = new Function0() { // from class: i1.pa
                    public final Object invoke() {
                        return Float.valueOf(C0310va.s(function0));
                    }
                };
                mVarA.G(objN2);
            } else {
                objN2 = new Function0() { // from class: i1.pa
                    public final Object invoke() {
                        return Float.valueOf(C0310va.s(function0));
                    }
                };
                mVarA.G(objN2);
            }
            function4 = (Function0) objN2;
            e eVarThen4 = eVar3.then(o.n());
            zChanged = mVarA.changed(function4);
            objN3 = mVarA.N();
            if (zChanged) {
                objN3 = new Function1() { // from class: i1.qa
                    public final Object invoke(Object obj) {
                        return C0310va.t(function4, (p002g3.g0) obj);
                    }
                };
                mVarA.G(objN3);
            } else {
                objN3 = new Function1() { // from class: i1.qa
                    public final Object invoke(Object obj) {
                        return C0310va.t(function4, (p002g3.g0) obj);
                    }
                };
                mVarA.G(objN3);
            }
            e eVarT4 = i3.t(u.e(eVarThen4, true, (Function1) objN3), f15459a, f15460b);
            if ((57344 & i9) == 16384) {
                z10 = true;
            } else {
                z10 = false;
            }
            if ((458752 & i9) == 131072) {
                z11 = true;
            } else {
                z11 = false;
            }
            boolean zChanged5 = z10 | z11 | mVarA.changed(function4) | ((((i9 & 7168) ^ 3072) <= 2048 && mVarA.x(jK)) || (i9 & 3072) == 2048) | ((((i9 & 896) ^ 384) <= 256 && mVarA.x(jH)) || (i9 & 384) == 256);
            if (((3670016 & i9) ^ 1572864) > 1048576) {
            }
            z12 = z5 | zChanged5;
            objN4 = mVarA.N();
            if (z12) {
                function5 = function3;
                j10 = jH;
                j9 = jK;
                objN4 = new Function1() { // from class: i1.ra
                    public final Object invoke(Object obj) {
                        return C0310va.u(i16, f8, function4, j9, j10, function5, (f) obj);
                    }
                };
                mVarA.G(objN4);
            } else {
                function5 = function3;
                j10 = jH;
                j9 = jK;
                objN4 = new Function1() { // from class: i1.ra
                    public final Object invoke(Object obj) {
                        return C0310va.u(i16, f8, function4, j9, j10, function5, (f) obj);
                    }
                };
                mVarA.G(objN4);
            }
            androidx.compose.foundation.w.b(eVarT4, (Function1) objN4, mVarA, 0);
            if (w.P()) {
                w.X();
            }
            i15 = i16;
            f7 = f8;
            j8 = j10;
            function2 = function5;
        } else {
            mVarA.n();
            f7 = fI;
            eVar3 = eVar2;
            i15 = i11;
            j8 = jH;
            j9 = jK;
            function2 = function1;
        }
        w3VarC = mVarA.C();
        if (w3VarC != null) {
            final e eVar7 = eVar3;
            final long j14 = j9;
            w3VarC.a(new Function2() { // from class: i1.sa
                public final Object invoke(Object obj, Object obj2) {
                    return C0310va.q(function0, eVar7, j8, j14, i15, f7, function2, i7, i8, (m) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit q(Function0 function0, e eVar, long j6, long j7, int i6, float f6, Function1 function1, int i7, int i8, m mVar, int i9) {
        p(function0, eVar, j6, j7, i6, f6, function1, mVar, b3.a(i7 | 1), i8);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit r(long j6, int i6, f fVar) {
        ka kaVar = ka.f14044a;
        kaVar.a(fVar, kaVar.l(), j6, i6);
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
    public static final Unit t(Function0 function0, p002g3.g0 g0Var) {
        Object objInvoke = function0.invoke();
        if (Float.isNaN(((Number) objInvoke).floatValue())) {
            objInvoke = null;
        }
        Float f6 = (Float) objInvoke;
        d0.p0(g0Var, new ProgressBarRangeInfo(f6 != null ? f6.floatValue() : 0.0f, RangesKt.rangeTo(0.0f, 1.0f), 0, 4, null));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit u(int i6, float f6, Function0 function0, long j6, long j7, Function1 function1, f fVar) {
        float fIntBitsToFloat = Float.intBitsToFloat((int) (fVar.b() & 4294967295L));
        if (!z1.e(i6, z1.INSTANCE.a()) && Float.intBitsToFloat((int) (4294967295L & fVar.b())) <= Float.intBitsToFloat((int) (fVar.b() >> 32))) {
            f6 = h.h(f6 + fVar.w0(fIntBitsToFloat));
        }
        float fW0 = f6 / fVar.w0(Float.intBitsToFloat((int) (fVar.b() >> 32)));
        float fFloatValue = ((Number) function0.invoke()).floatValue();
        float fMin = fFloatValue + Math.min(fFloatValue, fW0);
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
        bVar.e(bVar.f(Float.valueOf(0.87f), 3000), f15464f);
        bVar.f(Float.valueOf(0.1f), 6000);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit w(x0.b bVar) {
        bVar.d(6000);
        Float fValueOf = Float.valueOf(90.0f);
        bVar.e(bVar.f(fValueOf, 300), c0.f18208a.b());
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
        f.B0(fVar, j6, f6, f7, false, h2.e.e((((long) Float.floatToRawIntBits(width)) & 4294967295L) | (Float.floatToRawIntBits(width) << 32)), h2.k.d((((long) Float.floatToRawIntBits(fIntBitsToFloat)) << 32) | (((long) Float.floatToRawIntBits(fIntBitsToFloat)) & 4294967295L)), 0.0f, stroke, null, 0, 832, null);
    }

    private static final void y(f fVar, float f6, float f7, long j6, Stroke stroke) {
        x(fVar, f6, f7, j6, stroke);
    }

    private static final void z(f fVar, float f6, float f7, long j6, float f8, int i6) {
        float fIntBitsToFloat = Float.intBitsToFloat((int) (fVar.b() >> 32));
        float fIntBitsToFloat2 = Float.intBitsToFloat((int) (fVar.b() & 4294967295L));
        float f9 = 2;
        float f10 = fIntBitsToFloat2 / f9;
        boolean z5 = fVar.getLayoutDirection() == t.Ltr;
        float f11 = (z5 ? f6 : 1.0f - f7) * fIntBitsToFloat;
        float f12 = (z5 ? f7 : 1.0f - f6) * fIntBitsToFloat;
        if (z1.e(i6, z1.INSTANCE.a()) || fIntBitsToFloat2 > fIntBitsToFloat) {
            f.g2(fVar, j6, h2.e.e((((long) Float.floatToRawIntBits(f11)) << 32) | (((long) Float.floatToRawIntBits(f10)) & 4294967295L)), h2.e.e((((long) Float.floatToRawIntBits(f12)) << 32) | (((long) Float.floatToRawIntBits(f10)) & 4294967295L)), f8, 0, null, 0.0f, null, 0, 496, null);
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
            f.g2(fVar, j6, h2.e.e((((long) Float.floatToRawIntBits(f11)) << 32) | (((long) Float.floatToRawIntBits(f10)) & 4294967295L)), h2.e.e((((long) Float.floatToRawIntBits(f14)) << 32) | (((long) Float.floatToRawIntBits(f10)) & 4294967295L)), f8, i6, null, 0.0f, null, 0, 480, null);
        }
    }
}
