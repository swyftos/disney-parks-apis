package p005k0;

import androidx.collection.p0;
import androidx.collection.y0;
import androidx.collection.z0;
import androidx.compose.foundation.lazy.layout.s;
import g0.e;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.IntRange;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\b\u0005\b\u0001\u0018\u00002\u00020\u0001B\u001b\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\u0010\u0005\u001a\u0006\u0012\u0002\b\u00030\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u0019\u0010\u000e\u001a\u0004\u0018\u00010\b2\u0006\u0010\r\u001a\u00020\nH\u0016¢\u0006\u0004\b\u000e\u0010\u000fR\u001a\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\b0\u00108\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u0012R\u001c\u0010\u0016\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\b0\u00148\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\u0015R\u0014\u0010\u0018\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\u0017¨\u0006\u0019"}, d2 = {"Lk0/l1;", "Lk0/a0;", "Lkotlin/ranges/IntRange;", "nearestRange", "Lk0/q;", "intervalContent", "<init>", "(Lkotlin/ranges/IntRange;Lk0/q;)V", "", "key", "", "b", "(Ljava/lang/Object;)I", "index", "c", "(I)Ljava/lang/Object;", "Landroidx/collection/y0;", "a", "Landroidx/collection/y0;", "map", "", "[Ljava/lang/Object;", "keys", "I", "keysStartIndex", "foundation_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nLazyLayoutKeyIndexMap.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LazyLayoutKeyIndexMap.kt\nandroidx/compose/foundation/lazy/layout/NearestRangeKeyIndexMap\n+ 2 InlineClassHelper.kt\nandroidx/compose/foundation/internal/InlineClassHelperKt\n+ 3 ObjectIntMap.kt\nandroidx/collection/ObjectIntMap\n+ 4 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,93:1\n51#2,4:94\n354#3,5:98\n1#4:103\n*S KotlinDebug\n*F\n+ 1 LazyLayoutKeyIndexMap.kt\nandroidx/compose/foundation/lazy/layout/NearestRangeKeyIndexMap\n*L\n62#1:94,4\n89#1:98,5\n*E\n"})
public final class l1 implements a0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private final y0<Object> map;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private final Object[] keys;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final int keysStartIndex;

    public l1(@NotNull IntRange intRange, @NotNull q<?> qVar) {
        g<Interval> gVarC = qVar.c();
        final int first = intRange.getFirst();
        if (!(first >= 0)) {
            e.c("negative nearestRange.first");
        }
        final int iMin = Math.min(intRange.getLast(), gVarC.getSize() - 1);
        if (iMin < first) {
            this.map = z0.a();
            this.keys = new Object[0];
            this.keysStartIndex = 0;
        } else {
            int i6 = (iMin - first) + 1;
            this.keys = new Object[i6];
            this.keysStartIndex = first;
            final p0 p0Var = new p0(i6);
            gVarC.a(first, iMin, new Function1() { // from class: k0.k1
                public final Object invoke(Object obj) {
                    return l1.a(first, iMin, p0Var, this, (g.a) obj);
                }
            });
            this.map = p0Var;
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0035  */
    public static Unit a(int i6, int i7, p0 p0Var, l1 l1Var, g.a aVar) {
        Object objA;
        Function1<Integer, Object> key = ((q.a) aVar.c()).getKey();
        int iMax = Math.max(i6, aVar.getStartIndex());
        int iMin = Math.min(i7, (aVar.getStartIndex() + aVar.getSize()) - 1);
        if (iMax <= iMin) {
            while (true) {
                if (key == null) {
                    objA = s.a(iMax);
                } else {
                    objA = key.invoke(Integer.valueOf(iMax - aVar.getStartIndex()));
                    if (objA == null) {
                        objA = s.a(iMax);
                    }
                }
                p0Var.u(objA, iMax);
                l1Var.keys[iMax - l1Var.keysStartIndex] = objA;
                if (iMax == iMin) {
                    break;
                }
                iMax++;
            }
        }
        return Unit.INSTANCE;
    }

    @Override // p005k0.a0
    public int b(@NotNull Object key) {
        y0<Object> y0Var = this.map;
        int iB = y0Var.b(key);
        if (iB >= 0) {
            return y0Var.values[iB];
        }
        return -1;
    }

    @Override // p005k0.a0
    @Nullable
    public Object c(int index) {
        Object[] objArr = this.keys;
        int i6 = index - this.keysStartIndex;
        if (i6 < 0 || i6 >= objArr.length) {
            return null;
        }
        return objArr[i6];
    }
}
