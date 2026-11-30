package androidx.collection;

import androidx.core.app.NotificationCompat;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\u0000\n\u0002\b\u0004\u001a)\u0010\u0004\u001a\u0004\u0018\u00018\u0000\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u00012\u0006\u0010\u0003\u001a\u00020\u0002H\u0000¢\u0006\u0004\b\u0004\u0010\u0005\u001a'\u0010\u0007\u001a\u00020\u0006\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u00012\u0006\u0010\u0003\u001a\u00020\u0002H\u0000¢\u0006\u0004\b\u0007\u0010\b\u001a\u001f\u0010\t\u001a\u00020\u0006\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u0001H\u0002¢\u0006\u0004\b\t\u0010\n\"\u0014\u0010\u000e\u001a\u00020\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010\r¨\u0006\u000f"}, d2 = {"E", "Landroidx/collection/m1;", "", "key", "c", "(Landroidx/collection/m1;I)Ljava/lang/Object;", "", "d", "(Landroidx/collection/m1;I)V", "e", "(Landroidx/collection/m1;)V", "", "a", "Ljava/lang/Object;", "DELETED", "collection"}, k = 2, mv = {1, NotificationCompat.Action.SEMANTIC_ACTION_THUMBS_DOWN, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nSparseArrayCompat.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SparseArrayCompat.kt\nandroidx/collection/SparseArrayCompatKt\n+ 2 CollectionPlatformUtils.jvm.kt\nandroidx/collection/CollectionPlatformUtils\n*L\n1#1,498:1\n217#1,6:499\n217#1,6:505\n327#1,30:511\n327#1,30:541\n422#1,9:572\n24#2:571\n*S KotlinDebug\n*F\n+ 1 SparseArrayCompat.kt\nandroidx/collection/SparseArrayCompatKt\n*L\n229#1:499,6\n235#1:505,6\n361#1:511,30\n369#1:541,30\n440#1:572,9\n399#1:571\n*E\n"})
public final class n1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    private static final Object f2632a = new Object();

    @Nullable
    public static final <E> E c(@NotNull m1<E> m1Var, int i6) {
        E e6;
        Intrinsics.checkNotNullParameter(m1Var, "<this>");
        int iA = y.a.a(m1Var.f2627b, m1Var.f2629d, i6);
        if (iA < 0 || (e6 = (E) m1Var.f2628c[iA]) == f2632a) {
            return null;
        }
        return e6;
    }

    public static final <E> void d(@NotNull m1<E> m1Var, int i6) {
        Intrinsics.checkNotNullParameter(m1Var, "<this>");
        int iA = y.a.a(m1Var.f2627b, m1Var.f2629d, i6);
        if (iA >= 0) {
            Object[] objArr = m1Var.f2628c;
            Object obj = objArr[iA];
            Object obj2 = f2632a;
            if (obj != obj2) {
                objArr[iA] = obj2;
                m1Var.f2626a = true;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final <E> void e(m1<E> m1Var) {
        int i6 = m1Var.f2629d;
        int[] iArr = m1Var.f2627b;
        Object[] objArr = m1Var.f2628c;
        int i7 = 0;
        for (int i8 = 0; i8 < i6; i8++) {
            Object obj = objArr[i8];
            if (obj != f2632a) {
                if (i8 != i7) {
                    iArr[i7] = iArr[i8];
                    objArr[i7] = obj;
                    objArr[i8] = null;
                }
                i7++;
            }
        }
        m1Var.f2626a = false;
        m1Var.f2629d = i7;
    }
}
