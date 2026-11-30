package y0;

import android.graphics.PointF;
import androidx.compose.ui.platform.h3;
import g3.TextLayoutResult;
import g3.o2;
import g3.x2;
import g3.y2;
import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;
import p009o0.s2;
import p009o0.z4;

/* JADX INFO: loaded from: hkdl-dex\classes.dex */
@Metadata(d1 = {"\u0000d\n\u0002\u0018\u0002\n\u0002\u0010\r\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\b\u001a\u001b\u0010\u0003\u001a\u00020\u0000*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\u0002¢\u0006\u0004\b\u0003\u0010\u0004\u001a\u0013\u0010\u0007\u001a\u00020\u0006*\u00020\u0005H\u0002¢\u0006\u0004\b\u0007\u0010\b\u001a\u0013\u0010\t\u001a\u00020\u0006*\u00020\u0005H\u0002¢\u0006\u0004\b\t\u0010\b\u001a\u0013\u0010\n\u001a\u00020\u0006*\u00020\u0005H\u0002¢\u0006\u0004\b\n\u0010\b\u001a\u0013\u0010\u000b\u001a\u00020\u0006*\u00020\u0005H\u0002¢\u0006\u0004\b\u000b\u0010\b\u001a\u0013\u0010\u000e\u001a\u00020\r*\u00020\fH\u0002¢\u0006\u0004\b\u000e\u0010\u000f\u001a+\u0010\u0017\u001a\u00020\u0000*\u00020\u00102\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0016\u001a\u00020\u0015H\u0002¢\u0006\u0004\b\u0017\u0010\u0018\u001a3\u0010\u001b\u001a\u00020\u0000*\u00020\u00102\u0006\u0010\u0019\u001a\u00020\u00112\u0006\u0010\u001a\u001a\u00020\u00112\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0016\u001a\u00020\u0015H\u0002¢\u0006\u0004\b\u001b\u0010\u001c\u001a\u001b\u0010\u001e\u001a\u00020\u0000*\u00020\u00012\u0006\u0010\u001d\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u001e\u0010\u001f\u001a#\u0010#\u001a\u00020\u0005*\u00020\u00102\u0006\u0010 \u001a\u00020\r2\u0006\u0010\"\u001a\u00020!H\u0002¢\u0006\u0004\b#\u0010$\u001a\u001b\u0010&\u001a\u00020\u0006*\u00020%2\u0006\u0010\u001d\u001a\u00020\u0005H\u0002¢\u0006\u0004\b&\u0010'\u001a7\u0010+\u001a\u00020\u0000*\u0004\u0018\u00010(2\u0006\u0010\u0012\u001a\u00020\u00112\b\u0010*\u001a\u0004\u0018\u00010)2\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0016\u001a\u00020\u0015H\u0002¢\u0006\u0004\b+\u0010,\u001a/\u0010-\u001a\u00020\u0005*\u00020(2\u0006\u0010 \u001a\u00020\r2\b\u0010*\u001a\u0004\u0018\u00010)2\b\u0010\"\u001a\u0004\u0018\u00010!H\u0002¢\u0006\u0004\b-\u0010.\u001a9\u00101\u001a\u00020\u0000*\u0004\u0018\u00010%2\u0006\u0010/\u001a\u00020\r2\u0006\u00100\u001a\u00020\r2\b\u0010*\u001a\u0004\u0018\u00010)2\b\u0010\"\u001a\u0004\u0018\u00010!H\u0002¢\u0006\u0004\b1\u00102\u001a%\u00104\u001a\u00020\u0005*\u00020(2\u0006\u00103\u001a\u00020\r2\b\u0010\"\u001a\u0004\u0018\u00010!H\u0002¢\u0006\u0004\b4\u00105\u001a#\u00109\u001a\u0002072\u0012\u00108\u001a\n\u0012\u0006\b\u0001\u0012\u00020706\"\u000207H\u0002¢\u0006\u0004\b9\u0010:\u001a\u001f\u0010=\u001a\u00020\u00002\u0006\u0010;\u001a\u00020\u00002\u0006\u0010<\u001a\u00020\u0000H\u0002¢\u0006\u0004\b=\u0010>¨\u0006?"}, d2 = {"Lg3/x2;", "", "text", "j", "(JLjava/lang/CharSequence;)J", "", "", "u", "(I)Z", "w", "x", "v", "Landroid/graphics/PointF;", "Le2/e;", "z", "(Landroid/graphics/PointF;)J", "Lo0/s2;", "Le2/g;", "rectInScreen", "Lg3/o2;", "granularity", "Lg3/s2;", "inclusionStrategy", "r", "(Lo0/s2;Le2/g;ILg3/s2;)J", "startRectInScreen", "endRectInScreen", "s", "(Lo0/s2;Le2/g;Le2/g;ILg3/s2;)J", "offset", "y", "(Ljava/lang/CharSequence;I)J", "pointInScreen", "Landroidx/compose/ui/platform/h3;", "viewConfiguration", "n", "(Lo0/s2;JLandroidx/compose/ui/platform/h3;)I", "Lg3/u2;", "t", "(Lg3/u2;I)Z", "Lg3/o;", "Lu2/r;", "layoutCoordinates", "q", "(Lg3/o;Le2/g;Lu2/r;ILg3/s2;)J", "o", "(Lg3/o;JLu2/r;Landroidx/compose/ui/platform/h3;)I", "startPointInScreen", "endPointerInScreen", "p", "(Lg3/u2;JJLu2/r;Landroidx/compose/ui/platform/h3;)J", "localPoint", "m", "(Lg3/o;JLandroidx/compose/ui/platform/h3;)I", "", "Ll3/j;", "editCommands", "k", "([Ll3/j;)Ll3/j;", "a", "b", "l", "(JJ)J", "foundation_release"}, k = 2, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nHandwritingGesture.android.kt\nKotlin\n*S Kotlin\n*F\n+ 1 HandwritingGesture.android.kt\nandroidx/compose/foundation/text/input/internal/HandwritingGesture_androidKt\n+ 2 Offset.kt\nandroidx/compose/ui/geometry/OffsetKt\n+ 3 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n+ 4 Offset.kt\nandroidx/compose/ui/geometry/Offset\n+ 5 InlineClassHelper.jvm.kt\nandroidx/compose/ui/util/InlineClassHelper_jvmKt\n*L\n1#1,1099:1\n30#2:1100\n53#3,3:1101\n60#3:1105\n60#3:1108\n70#3:1111\n70#3:1114\n70#3:1117\n60#3:1120\n65#4:1104\n65#4:1107\n69#4:1110\n69#4:1113\n69#4:1116\n65#4:1119\n22#5:1106\n22#5:1109\n22#5:1112\n22#5:1115\n22#5:1118\n22#5:1121\n*S KotlinDebug\n*F\n+ 1 HandwritingGesture.android.kt\nandroidx/compose/foundation/text/input/internal/HandwritingGesture_androidKt\n*L\n865#1:1100\n865#1:1101,3\n1051#1:1105\n1053#1:1108\n1069#1:1111\n1072#1:1114\n1073#1:1117\n1078#1:1120\n1051#1:1104\n1053#1:1107\n1069#1:1110\n1072#1:1113\n1073#1:1116\n1078#1:1119\n1051#1:1106\n1053#1:1109\n1069#1:1112\n1072#1:1115\n1073#1:1118\n1078#1:1121\n*E\n"})
public final class z0 {

    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"y0/z0$a", "Ll3/j;", "Ll3/n;", "buffer", "", "a", "(Ll3/n;)V", "foundation_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class a implements l3.j {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ l3.j[] f23717a;

        a(l3.j[] jVarArr) {
            this.f23717a = jVarArr;
        }

        @Override // l3.j
        public void a(l3.n buffer) {
            for (l3.j jVar : this.f23717a) {
                jVar.a(buffer);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final long j(long j6, CharSequence charSequence) {
        int iN = x2.n(j6);
        int i6 = x2.i(j6);
        int iCodePointBefore = iN > 0 ? Character.codePointBefore(charSequence, iN) : 10;
        int iCodePointAt = i6 < charSequence.length() ? Character.codePointAt(charSequence, i6) : 10;
        if (x(iCodePointBefore) && (w(iCodePointAt) || v(iCodePointAt))) {
            do {
                iN -= Character.charCount(iCodePointBefore);
                if (iN == 0) {
                    break;
                }
                iCodePointBefore = Character.codePointBefore(charSequence, iN);
            } while (x(iCodePointBefore));
            return y2.b(iN, i6);
        }
        if (!x(iCodePointAt)) {
            return j6;
        }
        if (!w(iCodePointBefore) && !v(iCodePointBefore)) {
            return j6;
        }
        do {
            i6 += Character.charCount(iCodePointAt);
            if (i6 == charSequence.length()) {
                break;
            }
            iCodePointAt = Character.codePointAt(charSequence, i6);
        } while (x(iCodePointAt));
        return y2.b(iN, i6);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l3.j k(l3.j... jVarArr) {
        return new a(jVarArr);
    }

    private static final long l(long j6, long j7) {
        return y2.b(Math.min(x2.n(j6), x2.n(j6)), Math.max(x2.i(j7), x2.i(j7)));
    }

    private static final int m(g3.o oVar, long j6, h3 h3Var) {
        float fD = h3Var != null ? h3Var.d() : 0.0f;
        int i6 = (int) (4294967295L & j6);
        int iT = oVar.t(Float.intBitsToFloat(i6));
        if (Float.intBitsToFloat(i6) >= oVar.y(iT) - fD && Float.intBitsToFloat(i6) <= oVar.o(iT) + fD) {
            int i7 = (int) (j6 >> 32);
            if (Float.intBitsToFloat(i7) >= (-fD) && Float.intBitsToFloat(i7) <= oVar.getWidth() + fD) {
                return iT;
            }
        }
        return -1;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int n(s2 s2Var, long j6, h3 h3Var) {
        TextLayoutResult value;
        g3.o multiParagraph;
        z4 z4VarN = s2Var.n();
        if (z4VarN == null || (value = z4VarN.getValue()) == null || (multiParagraph = value.getMultiParagraph()) == null) {
            return -1;
        }
        return o(multiParagraph, j6, s2Var.m(), h3Var);
    }

    private static final int o(g3.o oVar, long j6, u2.r rVar, h3 h3Var) {
        long j7;
        int iM;
        if (rVar == null || (iM = m(oVar, (j7 = rVar.j(j6)), h3Var)) == -1) {
            return -1;
        }
        return oVar.A(e2.e.g(j7, 0.0f, (oVar.y(iM) + oVar.o(iM)) / 2.0f, 1, null));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final long p(TextLayoutResult textLayoutResult, long j6, long j7, u2.r rVar, h3 h3Var) {
        if (textLayoutResult == null || rVar == null) {
            return x2.INSTANCE.a();
        }
        long j8 = rVar.j(j6);
        long j9 = rVar.j(j7);
        int iM = m(textLayoutResult.getMultiParagraph(), j8, h3Var);
        int iM2 = m(textLayoutResult.getMultiParagraph(), j9, h3Var);
        if (iM != -1) {
            if (iM2 != -1) {
                iM = Math.min(iM, iM2);
            }
            iM2 = iM;
        } else if (iM2 == -1) {
            return x2.INSTANCE.a();
        }
        float fV = (textLayoutResult.v(iM2) + textLayoutResult.m(iM2)) / 2;
        int i6 = (int) (j8 >> 32);
        int i7 = (int) (j9 >> 32);
        return textLayoutResult.getMultiParagraph().G(new e2.g(Math.min(Float.intBitsToFloat(i6), Float.intBitsToFloat(i7)), fV - 0.1f, Math.max(Float.intBitsToFloat(i6), Float.intBitsToFloat(i7)), fV + 0.1f), o2.INSTANCE.a(), g3.s2.INSTANCE.g());
    }

    private static final long q(g3.o oVar, e2.g gVar, u2.r rVar, int i6, g3.s2 s2Var) {
        return (oVar == null || rVar == null) ? x2.INSTANCE.a() : oVar.G(gVar.t(rVar.j(e2.e.INSTANCE.c())), i6, s2Var);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final long r(s2 s2Var, e2.g gVar, int i6, g3.s2 s2Var2) {
        TextLayoutResult value;
        z4 z4VarN = s2Var.n();
        return q((z4VarN == null || (value = z4VarN.getValue()) == null) ? null : value.getMultiParagraph(), gVar, s2Var.m(), i6, s2Var2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final long s(s2 s2Var, e2.g gVar, e2.g gVar2, int i6, g3.s2 s2Var2) {
        long jR = r(s2Var, gVar, i6, s2Var2);
        if (x2.h(jR)) {
            return x2.INSTANCE.a();
        }
        long jR2 = r(s2Var, gVar2, i6, s2Var2);
        return x2.h(jR2) ? x2.INSTANCE.a() : l(jR, jR2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean t(TextLayoutResult textLayoutResult, int i6) {
        int iQ = textLayoutResult.q(i6);
        if (i6 == textLayoutResult.u(iQ) || i6 == TextLayoutResult.p(textLayoutResult, iQ, false, 2, null)) {
            return textLayoutResult.y(i6) != textLayoutResult.c(i6);
        }
        return textLayoutResult.c(i6) != textLayoutResult.c(i6 - 1);
    }

    private static final boolean u(int i6) {
        int type = Character.getType(i6);
        return type == 14 || type == 13 || i6 == 10;
    }

    private static final boolean v(int i6) {
        int type = Character.getType(i6);
        return type == 23 || type == 20 || type == 22 || type == 30 || type == 29 || type == 24 || type == 21;
    }

    private static final boolean w(int i6) {
        return Character.isWhitespace(i6) || i6 == 160;
    }

    private static final boolean x(int i6) {
        return w(i6) && !u(i6);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final long y(CharSequence charSequence, int i6) {
        int iCharCount = i6;
        while (iCharCount > 0) {
            int iC = g.c(charSequence, iCharCount);
            if (!w(iC)) {
                break;
            }
            iCharCount -= Character.charCount(iC);
        }
        while (i6 < charSequence.length()) {
            int iB = g.b(charSequence, i6);
            if (!w(iB)) {
                break;
            }
            i6 += g.a(iB);
        }
        return y2.b(iCharCount, i6);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final long z(PointF pointF) {
        float f6 = pointF.x;
        float f7 = pointF.y;
        return e2.e.e((((long) Float.floatToRawIntBits(f6)) << 32) | (((long) Float.floatToRawIntBits(f7)) & 4294967295L));
    }
}
