package androidx.collection;

import com.baidu.location.LocationClient;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: hkdl-dex\classes.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\u001a)\u0010\u0004\u001a\u0004\u0018\u00018\u0000\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u00012\u0006\u0010\u0003\u001a\u00020\u0002H\u0000¢\u0006\u0004\b\u0004\u0010\u0005\u001a\u001f\u0010\u0007\u001a\u00020\u0006\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u0001H\u0002¢\u0006\u0004\b\u0007\u0010\b\"\u0014\u0010\f\u001a\u00020\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010\u000b¨\u0006\r"}, d2 = {"E", "Landroidx/collection/m1;", "", "key", "c", "(Landroidx/collection/m1;I)Ljava/lang/Object;", "", "d", "(Landroidx/collection/m1;)V", "", "a", "Ljava/lang/Object;", "DELETED", "collection"}, k = 2, mv = {1, LocationClient.LOC_DIAGNOSTIC_TYPE_FAIL_UNKNOWN, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nSparseArrayCompat.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SparseArrayCompat.kt\nandroidx/collection/SparseArrayCompatKt\n+ 2 CollectionPlatformUtils.jvm.kt\nandroidx/collection/CollectionPlatformUtils\n*L\n1#1,498:1\n217#1,6:499\n217#1,6:505\n327#1,30:511\n327#1,30:541\n422#1,9:572\n24#2:571\n*S KotlinDebug\n*F\n+ 1 SparseArrayCompat.kt\nandroidx/collection/SparseArrayCompatKt\n*L\n229#1:499,6\n235#1:505,6\n361#1:511,30\n369#1:541,30\n440#1:572,9\n399#1:571\n*E\n"})
public final class n1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final Object f2459a = new Object();

    public static final <E> E c(m1<E> m1Var, int i6) {
        E e7;
        Intrinsics.checkNotNullParameter(m1Var, "<this>");
        int iA = x.a.a(m1Var.f2454b, m1Var.f2456d, i6);
        if (iA < 0 || (e7 = (E) m1Var.f2455c[iA]) == f2459a) {
            return null;
        }
        return e7;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final <E> void d(m1<E> m1Var) {
        int i6 = m1Var.f2456d;
        int[] iArr = m1Var.f2454b;
        Object[] objArr = m1Var.f2455c;
        int i7 = 0;
        for (int i8 = 0; i8 < i6; i8++) {
            Object obj = objArr[i8];
            if (obj != f2459a) {
                if (i8 != i7) {
                    iArr[i7] = iArr[i8];
                    objArr[i7] = obj;
                    objArr[i8] = null;
                }
                i7++;
            }
        }
        m1Var.f2453a = false;
        m1Var.f2456d = i7;
    }
}
