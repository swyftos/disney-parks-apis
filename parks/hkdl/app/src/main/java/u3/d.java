package u3;

import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: hkdl-dex\classes.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\t\bg\u0018\u00002\u00020\u0001J\u0013\u0010\u0004\u001a\u00020\u0003*\u00020\u0002H\u0017¢\u0006\u0004\b\u0004\u0010\u0005J\u0013\u0010\u0007\u001a\u00020\u0006*\u00020\u0002H\u0017¢\u0006\u0004\b\u0007\u0010\bJ\u0013\u0010\n\u001a\u00020\u0003*\u00020\tH\u0017¢\u0006\u0004\b\n\u0010\u000bJ\u0013\u0010\f\u001a\u00020\u0006*\u00020\tH\u0017¢\u0006\u0004\b\f\u0010\rJ\u0013\u0010\u000e\u001a\u00020\u0002*\u00020\u0006H\u0017¢\u0006\u0004\b\u000e\u0010\u000fJ\u0013\u0010\u0010\u001a\u00020\u0002*\u00020\u0003H\u0017¢\u0006\u0004\b\u0010\u0010\u0005J\u0013\u0010\u0011\u001a\u00020\t*\u00020\u0003H\u0017¢\u0006\u0004\b\u0011\u0010\u0012J\u0013\u0010\u0015\u001a\u00020\u0014*\u00020\u0013H\u0017¢\u0006\u0004\b\u0015\u0010\u0016J\u0013\u0010\u0017\u001a\u00020\u0013*\u00020\u0014H\u0017¢\u0006\u0004\b\u0017\u0010\u0016R\u001a\u0010\u001c\u001a\u00020\u00038&X§\u0004¢\u0006\f\u0012\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u0018\u0010\u0019ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u001dÀ\u0006\u0003"}, d2 = {"Lu3/d;", "Lu3/l;", "Lu3/h;", "", "V1", "(F)F", "", "o1", "(F)I", "Lu3/v;", "u1", "(J)F", "Z1", "(J)I", "z0", "(I)F", "A0", "Q", "(F)J", "Lu3/k;", "Le2/k;", "J0", "(J)J", "L", "getDensity", "()F", "getDensity$annotations", "()V", "density", "ui-unit"}, k = 1, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nDensity.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Density.kt\nandroidx/compose/ui/unit/Density\n+ 2 InlineClassHelper.jvm.kt\nandroidx/compose/ui/util/InlineClassHelper_jvmKt\n+ 3 InlineClassHelper.kt\nandroidx/compose/ui/unit/InlineClassHelperKt\n+ 4 Dp.kt\nandroidx/compose/ui/unit/DpKt\n+ 5 Size.kt\nandroidx/compose/ui/geometry/SizeKt\n+ 6 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n+ 7 Size.kt\nandroidx/compose/ui/geometry/Size\n*L\n1#1,111:1\n26#2:112\n26#2:117\n22#2:128\n53#3,4:113\n123#4:118\n123#4:119\n363#4:120\n33#5:121\n136#5:125\n53#6,3:122\n60#6:127\n70#6:130\n57#7:126\n61#7:129\n*S KotlinDebug\n*F\n+ 1 Density.kt\nandroidx/compose/ui/unit/Density\n*L\n58#1:112\n73#1:117\n106#1:128\n68#1:113,4\n76#1:118\n82#1:119\n96#1:120\n97#1:121\n105#1:125\n97#1:122,3\n106#1:127\n106#1:130\n106#1:126\n106#1:129\n*E\n"})
public interface d extends l {
    default float A0(float f6) {
        return h.h(f6 / getDensity());
    }

    default long J0(long j6) {
        if (j6 == 9205357640488583168L) {
            return e2.k.INSTANCE.a();
        }
        float fV1 = V1(k.h(j6));
        float fV2 = V1(k.g(j6));
        return e2.k.d((((long) Float.floatToRawIntBits(fV1)) << 32) | (((long) Float.floatToRawIntBits(fV2)) & 4294967295L));
    }

    default long L(long j6) {
        return j6 != 9205357640488583168L ? i.a(A0(Float.intBitsToFloat((int) (j6 >> 32))), A0(Float.intBitsToFloat((int) (j6 & 4294967295L)))) : k.INSTANCE.a();
    }

    default long Q(float f6) {
        return V0(A0(f6));
    }

    default float V1(float f6) {
        return f6 * getDensity();
    }

    default int Z1(long j6) {
        return Math.round(u1(j6));
    }

    float getDensity();

    default int o1(float f6) {
        float fV1 = V1(f6);
        if (Float.isInfinite(fV1)) {
            return Integer.MAX_VALUE;
        }
        return Math.round(fV1);
    }

    default float u1(long j6) {
        if (!x.g(v.g(j6), x.INSTANCE.b())) {
            m.b("Only Sp can convert to Px");
        }
        return V1(M(j6));
    }

    default float z0(int i6) {
        return h.h(i6 / getDensity());
    }
}
