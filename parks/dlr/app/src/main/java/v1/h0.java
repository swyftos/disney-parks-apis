package v1;

import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0016\n\u0000\n\u0002\u0010\u0011\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\b\b\u0001\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u000e\u0010\u0007\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0006¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\f\u001a\u00020\u00022\u0006\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\f\u0010\rJ\u0017\u0010\u000e\u001a\u0004\u0018\u00010\u00012\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\u000e\u0010\u000fJ\u001f\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u000b\u001a\u00020\n2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u001f\u0010\u0014\u001a\u00020\u00002\u0006\u0010\u000b\u001a\u00020\n2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001¢\u0006\u0004\b\u0014\u0010\u0015R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010\u0016R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\u0017R\u001c\u0010\u0007\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010\u0018¨\u0006\u0019"}, d2 = {"Lv1/h0;", "", "", "size", "", "keys", "", "values", "<init>", "(I[J[Ljava/lang/Object;)V", "", "key", "a", "(J)I", "b", "(J)Ljava/lang/Object;", "value", "", "d", "(JLjava/lang/Object;)Z", "c", "(JLjava/lang/Object;)Lv1/h0;", "I", "[J", "[Ljava/lang/Object;", "runtime"}, k = 1, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nSnapshotThreadLocal.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SnapshotThreadLocal.kt\nandroidx/compose/runtime/internal/ThreadMap\n+ 2 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n*L\n1#1,154:1\n12734#2,3:155\n*S KotlinDebug\n*F\n+ 1 SnapshotThreadLocal.kt\nandroidx/compose/runtime/internal/ThreadMap\n*L\n84#1:155,3\n*E\n"})
public final class h0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final int size;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private final long[] keys;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private final Object[] values;

    public h0(int i6, @NotNull long[] jArr, @NotNull Object[] objArr) {
        this.size = i6;
        this.keys = jArr;
        this.values = objArr;
    }

    private final int a(long key) {
        int i6 = this.size - 1;
        if (i6 != -1) {
            int i7 = 0;
            if (i6 != 0) {
                while (i7 <= i6) {
                    int i8 = (i7 + i6) >>> 1;
                    long j6 = this.keys[i8] - key;
                    if (j6 < 0) {
                        i7 = i8 + 1;
                    } else {
                        if (j6 <= 0) {
                            return i8;
                        }
                        i6 = i8 - 1;
                    }
                }
                return -(i7 + 1);
            }
            long j7 = this.keys[0];
            if (j7 == key) {
                return 0;
            }
            if (j7 > key) {
                return -2;
            }
        }
        return -1;
    }

    @Nullable
    public final Object b(long key) {
        int iA = a(key);
        if (iA >= 0) {
            return this.values[iA];
        }
        return null;
    }

    @NotNull
    public final h0 c(long key, @Nullable Object value) {
        int i6 = this.size;
        int i7 = 0;
        int i8 = 0;
        for (Object obj : this.values) {
            if (obj != null) {
                i8++;
            }
        }
        int i9 = i8 + 1;
        long[] jArr = new long[i9];
        Object[] objArr = new Object[i9];
        if (i9 > 1) {
            int i10 = 0;
            while (i7 < i9 && i10 < i6) {
                long j6 = this.keys[i10];
                Object obj2 = this.values[i10];
                if (j6 > key) {
                    jArr[i7] = key;
                    objArr[i7] = value;
                    i7++;
                    break;
                }
                if (obj2 != null) {
                    jArr[i7] = j6;
                    objArr[i7] = obj2;
                    i7++;
                }
                i10++;
            }
            if (i10 == i6) {
                jArr[i8] = key;
                objArr[i8] = value;
            } else {
                while (i7 < i9) {
                    long j7 = this.keys[i10];
                    Object obj3 = this.values[i10];
                    if (obj3 != null) {
                        jArr[i7] = j7;
                        objArr[i7] = obj3;
                        i7++;
                    }
                    i10++;
                }
            }
        } else {
            jArr[0] = key;
            objArr[0] = value;
        }
        return new h0(i9, jArr, objArr);
    }

    public final boolean d(long key, @Nullable Object value) {
        int iA = a(key);
        if (iA < 0) {
            return false;
        }
        this.values[iA] = value;
        return true;
    }
}
