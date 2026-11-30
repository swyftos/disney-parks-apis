package z0;

import android.graphics.PointF;
import androidx.compose.ui.platform.j3;
import j3.TextLayoutResult;
import j3.e3;
import j3.f3;
import j3.v2;
import j3.z2;
import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;
import p009p0.s2;
import p009p0.z4;

/* JADX INFO: loaded from: dlr-dex\classes.dex */
@Metadata(d1 = {"\u0000d\n\u0002\u0018\u0002\n\u0002\u0010\r\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\b\u001a\u001b\u0010\u0003\u001a\u00020\u0000*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\u0002¢\u0006\u0004\b\u0003\u0010\u0004\u001a\u0013\u0010\u0007\u001a\u00020\u0006*\u00020\u0005H\u0002¢\u0006\u0004\b\u0007\u0010\b\u001a\u0013\u0010\t\u001a\u00020\u0006*\u00020\u0005H\u0002¢\u0006\u0004\b\t\u0010\b\u001a\u0013\u0010\n\u001a\u00020\u0006*\u00020\u0005H\u0002¢\u0006\u0004\b\n\u0010\b\u001a\u0013\u0010\u000b\u001a\u00020\u0006*\u00020\u0005H\u0002¢\u0006\u0004\b\u000b\u0010\b\u001a\u0013\u0010\u000e\u001a\u00020\r*\u00020\fH\u0002¢\u0006\u0004\b\u000e\u0010\u000f\u001a+\u0010\u0017\u001a\u00020\u0000*\u00020\u00102\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0016\u001a\u00020\u0015H\u0002¢\u0006\u0004\b\u0017\u0010\u0018\u001a3\u0010\u001b\u001a\u00020\u0000*\u00020\u00102\u0006\u0010\u0019\u001a\u00020\u00112\u0006\u0010\u001a\u001a\u00020\u00112\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0016\u001a\u00020\u0015H\u0002¢\u0006\u0004\b\u001b\u0010\u001c\u001a\u001b\u0010\u001e\u001a\u00020\u0000*\u00020\u00012\u0006\u0010\u001d\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u001e\u0010\u001f\u001a#\u0010#\u001a\u00020\u0005*\u00020\u00102\u0006\u0010 \u001a\u00020\r2\u0006\u0010\"\u001a\u00020!H\u0002¢\u0006\u0004\b#\u0010$\u001a\u001b\u0010&\u001a\u00020\u0006*\u00020%2\u0006\u0010\u001d\u001a\u00020\u0005H\u0002¢\u0006\u0004\b&\u0010'\u001a7\u0010+\u001a\u00020\u0000*\u0004\u0018\u00010(2\u0006\u0010\u0012\u001a\u00020\u00112\b\u0010*\u001a\u0004\u0018\u00010)2\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0016\u001a\u00020\u0015H\u0002¢\u0006\u0004\b+\u0010,\u001a/\u0010-\u001a\u00020\u0005*\u00020(2\u0006\u0010 \u001a\u00020\r2\b\u0010*\u001a\u0004\u0018\u00010)2\b\u0010\"\u001a\u0004\u0018\u00010!H\u0002¢\u0006\u0004\b-\u0010.\u001a9\u00101\u001a\u00020\u0000*\u0004\u0018\u00010%2\u0006\u0010/\u001a\u00020\r2\u0006\u00100\u001a\u00020\r2\b\u0010*\u001a\u0004\u0018\u00010)2\b\u0010\"\u001a\u0004\u0018\u00010!H\u0002¢\u0006\u0004\b1\u00102\u001a%\u00104\u001a\u00020\u0005*\u00020(2\u0006\u00103\u001a\u00020\r2\b\u0010\"\u001a\u0004\u0018\u00010!H\u0002¢\u0006\u0004\b4\u00105\u001a#\u00109\u001a\u0002072\u0012\u00108\u001a\n\u0012\u0006\b\u0001\u0012\u00020706\"\u000207H\u0002¢\u0006\u0004\b9\u0010:\u001a\u001f\u0010=\u001a\u00020\u00002\u0006\u0010;\u001a\u00020\u00002\u0006\u0010<\u001a\u00020\u0000H\u0002¢\u0006\u0004\b=\u0010>¨\u0006?"}, d2 = {"Lj3/e3;", "", "text", "j", "(JLjava/lang/CharSequence;)J", "", "", "u", "(I)Z", "w", "x", "v", "Landroid/graphics/PointF;", "Lh2/e;", "z", "(Landroid/graphics/PointF;)J", "Lp0/s2;", "Lh2/g;", "rectInScreen", "Lj3/v2;", "granularity", "Lj3/z2;", "inclusionStrategy", "r", "(Lp0/s2;Lh2/g;ILj3/z2;)J", "startRectInScreen", "endRectInScreen", "s", "(Lp0/s2;Lh2/g;Lh2/g;ILj3/z2;)J", "offset", "y", "(Ljava/lang/CharSequence;I)J", "pointInScreen", "Landroidx/compose/ui/platform/j3;", "viewConfiguration", "n", "(Lp0/s2;JLandroidx/compose/ui/platform/j3;)I", "Lj3/b3;", "t", "(Lj3/b3;I)Z", "Lj3/t;", "Lx2/r;", "layoutCoordinates", "q", "(Lj3/t;Lh2/g;Lx2/r;ILj3/z2;)J", "o", "(Lj3/t;JLx2/r;Landroidx/compose/ui/platform/j3;)I", "startPointInScreen", "endPointerInScreen", "p", "(Lj3/b3;JJLx2/r;Landroidx/compose/ui/platform/j3;)J", "localPoint", "m", "(Lj3/t;JLandroidx/compose/ui/platform/j3;)I", "", "Lo3/j;", "editCommands", "k", "([Lo3/j;)Lo3/j;", "a", "b", "l", "(JJ)J", "foundation_release"}, k = 2, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nHandwritingGesture.android.kt\nKotlin\n*S Kotlin\n*F\n+ 1 HandwritingGesture.android.kt\nandroidx/compose/foundation/text/input/internal/HandwritingGesture_androidKt\n+ 2 Offset.kt\nandroidx/compose/ui/geometry/OffsetKt\n+ 3 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n+ 4 Offset.kt\nandroidx/compose/ui/geometry/Offset\n+ 5 InlineClassHelper.jvm.kt\nandroidx/compose/ui/util/InlineClassHelper_jvmKt\n*L\n1#1,1099:1\n30#2:1100\n53#3,3:1101\n60#3:1105\n60#3:1108\n70#3:1111\n70#3:1114\n70#3:1117\n60#3:1120\n65#4:1104\n65#4:1107\n69#4:1110\n69#4:1113\n69#4:1116\n65#4:1119\n22#5:1106\n22#5:1109\n22#5:1112\n22#5:1115\n22#5:1118\n22#5:1121\n*S KotlinDebug\n*F\n+ 1 HandwritingGesture.android.kt\nandroidx/compose/foundation/text/input/internal/HandwritingGesture_androidKt\n*L\n865#1:1100\n865#1:1101,3\n1051#1:1105\n1053#1:1108\n1069#1:1111\n1072#1:1114\n1073#1:1117\n1078#1:1120\n1051#1:1104\n1053#1:1107\n1069#1:1110\n1072#1:1113\n1073#1:1116\n1078#1:1119\n1051#1:1106\n1053#1:1109\n1069#1:1112\n1072#1:1115\n1073#1:1118\n1078#1:1121\n*E\n"})
public final class z0 {

    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"z0/z0$a", "Lo3/j;", "Lo3/n;", "buffer", "", "a", "(Lo3/n;)V", "foundation_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class a implements o3.j {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ o3.j[] f23226a;

        a(o3.j[] jVarArr) {
            this.f23226a = jVarArr;
        }

        @Override // o3.j
        public void a(o3.n buffer) {
            for (o3.j jVar : this.f23226a) {
                jVar.a(buffer);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final long j(long j6, CharSequence charSequence) {
        int iN = e3.n(j6);
        int i6 = e3.i(j6);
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
            return f3.b(iN, i6);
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
        return f3.b(iN, i6);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final o3.j k(o3.j... jVarArr) {
        return new a(jVarArr);
    }

    private static final long l(long j6, long j7) {
        return f3.b(Math.min(e3.n(j6), e3.n(j6)), Math.max(e3.i(j7), e3.i(j7)));
    }

    private static final int m(j3.t tVar, long j6, j3 j3Var) {
        float fD = j3Var != null ? j3Var.d() : 0.0f;
        int i6 = (int) (4294967295L & j6);
        int iT = tVar.t(Float.intBitsToFloat(i6));
        if (Float.intBitsToFloat(i6) >= tVar.y(iT) - fD && Float.intBitsToFloat(i6) <= tVar.o(iT) + fD) {
            int i7 = (int) (j6 >> 32);
            if (Float.intBitsToFloat(i7) >= (-fD) && Float.intBitsToFloat(i7) <= tVar.getWidth() + fD) {
                return iT;
            }
        }
        return -1;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int n(s2 s2Var, long j6, j3 j3Var) {
        TextLayoutResult value;
        j3.t multiParagraph;
        z4 z4VarN = s2Var.n();
        if (z4VarN == null || (value = z4VarN.getValue()) == null || (multiParagraph = value.getMultiParagraph()) == null) {
            return -1;
        }
        return o(multiParagraph, j6, s2Var.m(), j3Var);
    }

    private static final int o(j3.t tVar, long j6, x2.r rVar, j3 j3Var) {
        long j7;
        int iM;
        if (rVar == null || (iM = m(tVar, (j7 = rVar.j(j6)), j3Var)) == -1) {
            return -1;
        }
        return tVar.A(h2.e.g(j7, 0.0f, (tVar.y(iM) + tVar.o(iM)) / 2.0f, 1, null));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final long p(TextLayoutResult textLayoutResult, long j6, long j7, x2.r rVar, j3 j3Var) {
        if (textLayoutResult == null || rVar == null) {
            return e3.INSTANCE.a();
        }
        long j8 = rVar.j(j6);
        long j9 = rVar.j(j7);
        int iM = m(textLayoutResult.getMultiParagraph(), j8, j3Var);
        int iM2 = m(textLayoutResult.getMultiParagraph(), j9, j3Var);
        if (iM != -1) {
            if (iM2 != -1) {
                iM = Math.min(iM, iM2);
            }
            iM2 = iM;
        } else if (iM2 == -1) {
            return e3.INSTANCE.a();
        }
        float fV = (textLayoutResult.v(iM2) + textLayoutResult.m(iM2)) / 2;
        int i6 = (int) (j8 >> 32);
        int i7 = (int) (j9 >> 32);
        return textLayoutResult.getMultiParagraph().G(new h2.g(Math.min(Float.intBitsToFloat(i6), Float.intBitsToFloat(i7)), fV - 0.1f, Math.max(Float.intBitsToFloat(i6), Float.intBitsToFloat(i7)), fV + 0.1f), v2.INSTANCE.a(), z2.INSTANCE.g());
    }

    private static final long q(j3.t tVar, h2.g gVar, x2.r rVar, int i6, z2 z2Var) {
        return (tVar == null || rVar == null) ? e3.INSTANCE.a() : tVar.G(gVar.t(rVar.j(h2.e.INSTANCE.c())), i6, z2Var);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final long r(s2 s2Var, h2.g gVar, int i6, z2 z2Var) {
        TextLayoutResult value;
        z4 z4VarN = s2Var.n();
        return q((z4VarN == null || (value = z4VarN.getValue()) == null) ? null : value.getMultiParagraph(), gVar, s2Var.m(), i6, z2Var);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final long s(s2 s2Var, h2.g gVar, h2.g gVar2, int i6, z2 z2Var) {
        long jR = r(s2Var, gVar, i6, z2Var);
        if (e3.h(jR)) {
            return e3.INSTANCE.a();
        }
        long jR2 = r(s2Var, gVar2, i6, z2Var);
        return e3.h(jR2) ? e3.INSTANCE.a() : l(jR, jR2);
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
        return f3.b(iCharCount, i6);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final long z(PointF pointF) {
        float f6 = pointF.x;
        float f7 = pointF.y;
        return h2.e.e((((long) Float.floatToRawIntBits(f6)) << 32) | (((long) Float.floatToRawIntBits(f7)) & 4294967295L));
    }
}
