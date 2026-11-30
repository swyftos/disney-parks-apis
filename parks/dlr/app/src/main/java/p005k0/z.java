package p005k0;

import androidx.collection.p0;
import androidx.collection.r0;
import androidx.collection.z0;
import androidx.compose.ui.layout.h0;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0002\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\t\u0010\nJ#\u0010\u000f\u001a\u00020\u000e2\b\u0010\f\u001a\u0004\u0018\u00010\u000b2\b\u0010\r\u001a\u0004\u0018\u00010\u000bH\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u0011R\u001c\u0010\u0014\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u000b0\u00128\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0013¨\u0006\u0015"}, d2 = {"Lk0/z;", "Landroidx/compose/ui/layout/h0;", "Lk0/u;", "factory", "<init>", "(Lk0/u;)V", "Landroidx/compose/ui/layout/h0$a;", "slotIds", "", "a", "(Landroidx/compose/ui/layout/h0$a;)V", "", "slotId", "reusableSlotId", "", "b", "(Ljava/lang/Object;Ljava/lang/Object;)Z", "Lk0/u;", "Landroidx/collection/p0;", "Landroidx/collection/p0;", "countPerType", "foundation_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nLazyLayout.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LazyLayout.kt\nandroidx/compose/foundation/lazy/layout/LazyLayoutItemReusePolicy\n+ 2 SubcomposeLayout.kt\nandroidx/compose/ui/layout/SubcomposeSlotReusePolicy$SlotIdsSet\n+ 3 OrderedScatterSet.kt\nandroidx/collection/OrderedScatterSet\n+ 4 SieveCache.kt\nandroidx/collection/SieveCacheKt\n*L\n1#1,174:1\n489#2:175\n301#3,7:176\n308#3,4:184\n1123#4:183\n*S KotlinDebug\n*F\n+ 1 LazyLayout.kt\nandroidx/compose/foundation/lazy/layout/LazyLayoutItemReusePolicy\n*L\n154#1:175\n154#1:176,7\n154#1:184,4\n154#1:183\n*E\n"})
final class z implements h0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private final u factory;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private final p0<Object> countPerType = z0.b();

    public z(@NotNull u uVar) {
        this.factory = uVar;
    }

    @Override // androidx.compose.ui.layout.h0
    public void a(@NotNull h0.a slotIds) {
        this.countPerType.j();
        r0<Object> r0VarE = slotIds.e();
        Object[] objArr = r0VarE.elements;
        long[] jArr = r0VarE.nodes;
        int i6 = r0VarE.tail;
        while (i6 != Integer.MAX_VALUE) {
            int i7 = (int) ((jArr[i6] >> 31) & 2147483647L);
            Object obj = objArr[i6];
            Object objC = this.factory.c(obj);
            int iE = this.countPerType.e(objC, 0);
            if (iE == 7) {
                slotIds.remove(obj);
            } else {
                this.countPerType.u(objC, iE + 1);
            }
            i6 = i7;
        }
    }

    @Override // androidx.compose.ui.layout.h0
    public boolean b(@Nullable Object slotId, @Nullable Object reusableSlotId) {
        return Intrinsics.areEqual(this.factory.c(slotId), this.factory.c(reusableSlotId));
    }
}
