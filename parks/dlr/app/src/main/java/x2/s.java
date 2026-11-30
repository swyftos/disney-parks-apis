package x2;

import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import z2.f1;

/* JADX INFO: loaded from: dlr-dex\classes.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\u001a\u0011\u0010\u0002\u001a\u00020\u0001*\u00020\u0000¢\u0006\u0004\b\u0002\u0010\u0003\u001a\u0011\u0010\u0004\u001a\u00020\u0001*\u00020\u0000¢\u0006\u0004\b\u0004\u0010\u0003\u001a\u0011\u0010\u0005\u001a\u00020\u0001*\u00020\u0000¢\u0006\u0004\b\u0005\u0010\u0003\u001a\u0011\u0010\u0007\u001a\u00020\u0006*\u00020\u0000¢\u0006\u0004\b\u0007\u0010\b\u001a\u0011\u0010\t\u001a\u00020\u0006*\u00020\u0000¢\u0006\u0004\b\t\u0010\b\u001a\u0011\u0010\n\u001a\u00020\u0006*\u00020\u0000¢\u0006\u0004\b\n\u0010\b\u001a\u0011\u0010\u000b\u001a\u00020\u0000*\u00020\u0000¢\u0006\u0004\b\u000b\u0010\f¨\u0006\r"}, d2 = {"Lx2/r;", "Lh2/e;", "e", "(Lx2/r;)J", "f", "g", "Lh2/g;", "b", "(Lx2/r;)Lh2/g;", "c", "a", "d", "(Lx2/r;)Lx2/r;", "ui_release"}, k = 2, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nLayoutCoordinates.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LayoutCoordinates.kt\nandroidx/compose/ui/layout/LayoutCoordinatesKt\n+ 2 IntSize.kt\nandroidx/compose/ui/unit/IntSize\n+ 3 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n+ 4 MathHelpers.kt\nandroidx/compose/ui/util/MathHelpersKt\n+ 5 Offset.kt\nandroidx/compose/ui/geometry/OffsetKt\n+ 6 Offset.kt\nandroidx/compose/ui/geometry/Offset\n+ 7 InlineClassHelper.jvm.kt\nandroidx/compose/ui/util/InlineClassHelper_jvmKt\n*L\n1#1,266:1\n54#2:267\n59#2:269\n54#2:355\n59#2:357\n85#3:268\n90#3:270\n53#3,3:312\n53#3,3:316\n53#3,3:320\n53#3,3:324\n60#3:328\n60#3:331\n60#3:334\n60#3:337\n70#3:342\n70#3:345\n70#3:348\n70#3:351\n85#3:356\n90#3:358\n65#4,10:271\n65#4,10:281\n65#4,10:291\n65#4,10:301\n46#4:339\n56#4:340\n46#4:353\n56#4:354\n30#5:311\n30#5:315\n30#5:319\n30#5:323\n65#6:327\n65#6:330\n65#6:333\n65#6:336\n69#6:341\n69#6:344\n69#6:347\n69#6:350\n22#7:329\n22#7:332\n22#7:335\n22#7:338\n22#7:343\n22#7:346\n22#7:349\n22#7:352\n*S KotlinDebug\n*F\n+ 1 LayoutCoordinates.kt\nandroidx/compose/ui/layout/LayoutCoordinatesKt\n*L\n195#1:267\n196#1:269\n243#1:355\n243#1:357\n195#1:268\n196#1:270\n208#1:312,3\n209#1:316,3\n210#1:320,3\n211#1:324,3\n213#1:328\n214#1:331\n215#1:334\n216#1:337\n221#1:342\n222#1:345\n223#1:348\n224#1:351\n243#1:356\n243#1:358\n199#1:271,10\n200#1:281,10\n201#1:291,10\n202#1:301,10\n218#1:339\n219#1:340\n226#1:353\n227#1:354\n208#1:311\n209#1:315\n210#1:319\n211#1:323\n213#1:327\n214#1:330\n215#1:333\n216#1:336\n221#1:341\n222#1:344\n223#1:347\n224#1:350\n213#1:329\n214#1:332\n215#1:335\n216#1:338\n221#1:343\n222#1:346\n223#1:349\n224#1:352\n*E\n"})
public final class s {
    @NotNull
    public static final h2.g a(@NotNull r rVar) {
        h2.g gVarL;
        r rVarQ = rVar.Q();
        return (rVarQ == null || (gVarL = r.L(rVarQ, rVar, false, 2, null)) == null) ? new h2.g(0.0f, 0.0f, (int) (rVar.a() >> 32), (int) (rVar.a() & 4294967295L)) : gVarL;
    }

    @NotNull
    public static final h2.g b(@NotNull r rVar) {
        return r.L(d(rVar), rVar, false, 2, null);
    }

    @NotNull
    public static final h2.g c(@NotNull r rVar) {
        r rVarD = d(rVar);
        float fA = (int) (rVarD.a() >> 32);
        float fA2 = (int) (rVarD.a() & 4294967295L);
        h2.g gVarL = r.L(rVarD, rVar, false, 2, null);
        float left = gVarL.getLeft();
        if (left < 0.0f) {
            left = 0.0f;
        }
        if (left > fA) {
            left = fA;
        }
        float top = gVarL.getTop();
        if (top < 0.0f) {
            top = 0.0f;
        }
        if (top > fA2) {
            top = fA2;
        }
        float right = gVarL.getRight();
        if (right < 0.0f) {
            right = 0.0f;
        }
        if (right <= fA) {
            fA = right;
        }
        float bottom = gVarL.getBottom();
        float f6 = bottom >= 0.0f ? bottom : 0.0f;
        if (f6 <= fA2) {
            fA2 = f6;
        }
        if (left == fA || top == fA2) {
            return h2.g.INSTANCE.a();
        }
        long jN = rVarD.N(h2.e.e((((long) Float.floatToRawIntBits(left)) << 32) | (((long) Float.floatToRawIntBits(top)) & 4294967295L)));
        long jN2 = rVarD.N(h2.e.e((((long) Float.floatToRawIntBits(top)) & 4294967295L) | (((long) Float.floatToRawIntBits(fA)) << 32)));
        long jN3 = rVarD.N(h2.e.e((((long) Float.floatToRawIntBits(fA)) << 32) | (((long) Float.floatToRawIntBits(fA2)) & 4294967295L)));
        long jN4 = rVarD.N(h2.e.e((((long) Float.floatToRawIntBits(fA2)) & 4294967295L) | (((long) Float.floatToRawIntBits(left)) << 32)));
        float fIntBitsToFloat = Float.intBitsToFloat((int) (jN >> 32));
        float fIntBitsToFloat2 = Float.intBitsToFloat((int) (jN2 >> 32));
        float fIntBitsToFloat3 = Float.intBitsToFloat((int) (jN4 >> 32));
        float fIntBitsToFloat4 = Float.intBitsToFloat((int) (jN3 >> 32));
        float fMin = Math.min(fIntBitsToFloat, Math.min(fIntBitsToFloat2, Math.min(fIntBitsToFloat3, fIntBitsToFloat4)));
        float fMax = Math.max(fIntBitsToFloat, Math.max(fIntBitsToFloat2, Math.max(fIntBitsToFloat3, fIntBitsToFloat4)));
        float fIntBitsToFloat5 = Float.intBitsToFloat((int) (jN & 4294967295L));
        float fIntBitsToFloat6 = Float.intBitsToFloat((int) (jN2 & 4294967295L));
        float fIntBitsToFloat7 = Float.intBitsToFloat((int) (jN4 & 4294967295L));
        float fIntBitsToFloat8 = Float.intBitsToFloat((int) (jN3 & 4294967295L));
        return new h2.g(fMin, Math.min(fIntBitsToFloat5, Math.min(fIntBitsToFloat6, Math.min(fIntBitsToFloat7, fIntBitsToFloat8))), fMax, Math.max(fIntBitsToFloat5, Math.max(fIntBitsToFloat6, Math.max(fIntBitsToFloat7, fIntBitsToFloat8))));
    }

    @NotNull
    public static final r d(@NotNull r rVar) {
        r rVar2;
        r rVarQ = rVar.Q();
        while (true) {
            r rVar3 = rVarQ;
            rVar2 = rVar;
            rVar = rVar3;
            if (rVar == null) {
                break;
            }
            rVarQ = rVar.Q();
        }
        f1 f1Var = rVar2 instanceof f1 ? (f1) rVar2 : null;
        if (f1Var == null) {
            return rVar2;
        }
        f1 wrappedBy = f1Var.getWrappedBy();
        while (true) {
            f1 f1Var2 = wrappedBy;
            f1 f1Var3 = f1Var;
            f1Var = f1Var2;
            if (f1Var == null) {
                return f1Var3;
            }
            wrappedBy = f1Var.getWrappedBy();
        }
    }

    public static final long e(@NotNull r rVar) {
        return rVar.R(h2.e.INSTANCE.c());
    }

    public static final long f(@NotNull r rVar) {
        return rVar.N(h2.e.INSTANCE.c());
    }

    public static final long g(@NotNull r rVar) {
        return rVar.x(h2.e.INSTANCE.c());
    }
}
