package p001d0;

import android.view.ViewConfiguration;
import androidx.core.app.NotificationCompat;
import h2.e;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import t2.PointerInputChange;
import x3.d;

/* JADX INFO: loaded from: dlr-dex\classes.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0001\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0013\u0010\b\u001a\u00020\u0007*\u00020\u0006H\u0001¢\u0006\u0004\b\b\u0010\tJ\u0013\u0010\n\u001a\u00020\u0007*\u00020\u0006H\u0001¢\u0006\u0004\b\n\u0010\tJ#\u0010\u0010\u001a\u00020\u000f*\u00020\u00062\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\rH\u0016¢\u0006\u0004\b\u0010\u0010\u0011R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0016"}, d2 = {"Ld0/o;", "Ld0/m1;", "Landroid/view/ViewConfiguration;", "viewConfiguration", "<init>", "(Landroid/view/ViewConfiguration;)V", "Lx3/d;", "", "e", "(Lx3/d;)F", "d", "Lt2/o;", NotificationCompat.CATEGORY_EVENT, "Lx3/r;", "bounds", "Lh2/e;", "b", "(Lx3/d;Lt2/o;J)J", "a", "Landroid/view/ViewConfiguration;", "getViewConfiguration", "()Landroid/view/ViewConfiguration;", "foundation_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nAndroidScrollable.android.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AndroidScrollable.android.kt\nandroidx/compose/foundation/gestures/AndroidConfig\n+ 2 Dp.kt\nandroidx/compose/ui/unit/DpKt\n+ 3 ListUtils.kt\nandroidx/compose/ui/util/ListUtilsKt\n+ 4 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 5 Offset.kt\nandroidx/compose/ui/geometry/Offset\n+ 6 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n+ 7 InlineClassHelper.jvm.kt\nandroidx/compose/ui/util/InlineClassHelper_jvmKt\n+ 8 Offset.kt\nandroidx/compose/ui/geometry/OffsetKt\n*L\n1#1,72:1\n113#2:73\n113#2:74\n270#3,2:75\n35#3,5:77\n272#3:82\n1#4:83\n65#5:84\n69#5:87\n60#6:85\n70#6:88\n53#6,3:90\n22#7:86\n30#8:89\n*S KotlinDebug\n*F\n+ 1 AndroidScrollable.android.kt\nandroidx/compose/foundation/gestures/AndroidConfig\n*L\n42#1:73\n50#1:74\n57#1:75,2\n57#1:77,5\n57#1:82\n58#1:84\n58#1:87\n58#1:85\n58#1:88\n58#1:90,3\n58#1:86\n58#1:89\n*E\n"})
public final class o implements m1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private final ViewConfiguration viewConfiguration;

    public o(@NotNull ViewConfiguration viewConfiguration) {
        this.viewConfiguration = viewConfiguration;
    }

    @Override // p001d0.m1
    public long b(@NotNull d dVar, @NotNull t2.o oVar, long j6) {
        float f6 = -e(dVar);
        float f7 = -d(dVar);
        List<PointerInputChange> listC = oVar.c();
        e eVarD = e.d(e.INSTANCE.c());
        int size = listC.size();
        for (int i6 = 0; i6 < size; i6++) {
            eVarD = e.d(e.q(eVarD.getPackedValue(), listC.get(i6).getScrollDelta()));
        }
        long packedValue = eVarD.getPackedValue();
        float fIntBitsToFloat = Float.intBitsToFloat((int) (packedValue >> 32)) * f7;
        float fIntBitsToFloat2 = Float.intBitsToFloat((int) (packedValue & 4294967295L)) * f6;
        return e.e((((long) Float.floatToRawIntBits(fIntBitsToFloat)) << 32) | (((long) Float.floatToRawIntBits(fIntBitsToFloat2)) & 4294967295L));
    }

    public final float d(@NotNull d dVar) {
        return o2.f10918a.a(this.viewConfiguration);
    }

    public final float e(@NotNull d dVar) {
        return o2.f10918a.b(this.viewConfiguration);
    }
}
