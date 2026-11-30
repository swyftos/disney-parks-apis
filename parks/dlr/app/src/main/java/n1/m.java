package n1;

import apptentive.com.android.feedback.Apptentive;
import h2.e;
import h2.k;
import hb.n;
import j2.f;
import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;
import l2.d;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes24.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0013\u0010\b\u001a\u00020\u0007*\u00020\u0006H\u0014¢\u0006\u0004\b\b\u0010\tR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\n\u0010\u000b\u001a\u0004\b\f\u0010\rR\u0014\u0010\u0011\u001a\u00020\u000e8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u0012"}, d2 = {"Lib/m;", "Ll2/d;", "Lhb/n;", "image", "<init>", "(Lhb/n;)V", "Lj2/f;", "", "m", "(Lj2/f;)V", "g", "Lhb/n;", "getImage", "()Lhb/n;", "Lh2/k;", "k", "()J", "intrinsicSize", "coil-compose-core_release"}, k = 1, mv = {2, 2, Apptentive.PUSH_PROVIDER_APPTENTIVE}, xi = 48)
@SourceDebugExtension({"SMAP\nImagePainter.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ImagePainter.kt\ncoil3/compose/ImagePainter\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 Size.kt\nandroidx/compose/ui/geometry/SizeKt\n+ 4 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n+ 5 Size.kt\nandroidx/compose/ui/geometry/Size\n+ 6 InlineClassHelper.jvm.kt\nandroidx/compose/ui/util/InlineClassHelper_jvmKt\n+ 7 DrawScope.kt\nandroidx/compose/ui/graphics/drawscope/DrawScopeKt\n*L\n1#1,46:1\n1#2:47\n33#3:48\n53#4,3:49\n60#4:53\n70#4:56\n57#5:52\n61#5:55\n22#6:54\n22#6:57\n172#7:58\n249#7,14:59\n*S KotlinDebug\n*F\n+ 1 ImagePainter.kt\ncoil3/compose/ImagePainter\n*L\n23#1:48\n23#1:49,3\n30#1:53\n31#1:56\n30#1:52\n31#1:55\n30#1:54\n31#1:57\n29#1:58\n29#1:59,14\n*E\n"})
public final class m extends d {

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    @NotNull
    private final n image;

    public m(@NotNull n nVar) {
        this.image = nVar;
    }

    public long k() {
        int width = this.image.getWidth();
        float f = width > 0 ? width : Float.NaN;
        int height = this.image.getHeight();
        return k.d((((long) Float.floatToRawIntBits(height > 0 ? height : Float.NaN)) & 4294967295L) | (((long) Float.floatToRawIntBits(f)) << 32));
    }

    protected void m(@NotNull f fVar) {
        int width = this.image.getWidth();
        float fIntBitsToFloat = width > 0 ? Float.intBitsToFloat((int) (fVar.b() >> 32)) / width : 1.0f;
        int height = this.image.getHeight();
        float fIntBitsToFloat2 = height > 0 ? Float.intBitsToFloat((int) (fVar.b() & 4294967295L)) / height : 1.0f;
        long jC = e.b.c();
        j2.d dVarD0 = fVar.D0();
        long jB = dVarD0.b();
        dVarD0.d().u();
        try {
            dVarD0.h().f(fIntBitsToFloat, fIntBitsToFloat2, jC);
            this.image.b(n.c(fVar.D0().d()));
        } finally {
            dVarD0.d().o();
            dVarD0.e(jB);
        }
    }
}
