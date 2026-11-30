package y1;

import kotlin.Metadata;
import kotlin.collections.ArraysKt;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import v1.g0;
import v1.m0;

/* JADX INFO: loaded from: dlr-dex\classes.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0010\u0015\n\u0002\b\u0006\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0001\u0018\u0000*\b\b\u0000\u0010\u0002*\u00020\u00012\u00020\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\b\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00028\u00002\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\b\u0010\tJ'\u0010\f\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00028\u00002\u0006\u0010\u000b\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\f\u0010\rJ\u0015\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0005\u001a\u00028\u0000¢\u0006\u0004\b\u000f\u0010\u0010R\"\u0010\u0016\u001a\u00020\u00068\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b\u000f\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013\"\u0004\b\u0014\u0010\u0015R\"\u0010\u001d\u001a\u00020\u00178\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b\b\u0010\u0018\u001a\u0004\b\u0019\u0010\u001a\"\u0004\b\u001b\u0010\u001cR0\u0010%\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\u001f0\u001e8\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b\f\u0010 \u001a\u0004\b!\u0010\"\"\u0004\b#\u0010$¨\u0006&"}, d2 = {"Ly1/w;", "", "T", "<init>", "()V", "value", "", "hash", "b", "(Ljava/lang/Object;I)I", "midIndex", "valueHash", "c", "(ILjava/lang/Object;I)I", "", "a", "(Ljava/lang/Object;)Z", "I", "e", "()I", "g", "(I)V", "size", "", "[I", "d", "()[I", "setHashes$runtime", "([I)V", "hashes", "", "Lv1/m0;", "[Lv1/m0;", "f", "()[Lv1/m0;", "setValues$runtime", "([Lv1/m0;)V", "values", "runtime"}, k = 1, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nSnapshotWeakSet.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SnapshotWeakSet.kt\nandroidx/compose/runtime/snapshots/SnapshotWeakSet\n+ 2 ArrayUtils.android.kt\nandroidx/compose/runtime/collection/ArrayUtils_androidKt\n*L\n1#1,243:1\n27#2,2:244\n27#2,2:246\n27#2,2:248\n*S KotlinDebug\n*F\n+ 1 SnapshotWeakSet.kt\nandroidx/compose/runtime/snapshots/SnapshotWeakSet\n*L\n74#1:244,2\n80#1:246,2\n96#1:248,2\n*E\n"})
public final class w<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private int size;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private int[] hashes = new int[16];

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private m0<T>[] values = new m0[16];

    private final int b(T value, int hash) {
        int i6 = this.size - 1;
        int i7 = 0;
        while (i7 <= i6) {
            int i8 = (i7 + i6) >>> 1;
            int i9 = this.hashes[i8];
            if (i9 < hash) {
                i7 = i8 + 1;
            } else {
                if (i9 <= hash) {
                    m0<T> m0Var = this.values[i8];
                    return value == (m0Var != null ? m0Var.get() : null) ? i8 : c(i8, value, hash);
                }
                i6 = i8 - 1;
            }
        }
        return -(i7 + 1);
    }

    private final int c(int midIndex, T value, int valueHash) {
        int i6 = midIndex - 1;
        while (true) {
            if (-1 >= i6 || this.hashes[i6] != valueHash) {
                break;
            }
            m0<T> m0Var = this.values[i6];
            if ((m0Var != null ? m0Var.get() : null) == value) {
                return i6;
            }
            i6--;
        }
        int i7 = this.size;
        for (int i8 = midIndex + 1; i8 < i7; i8++) {
            if (this.hashes[i8] != valueHash) {
                return -(i8 + 1);
            }
            m0<T> m0Var2 = this.values[i8];
            if ((m0Var2 != null ? m0Var2.get() : null) == value) {
                return i8;
            }
        }
        return -(this.size + 1);
    }

    public final boolean a(@NotNull T value) {
        int iB;
        int i6 = this.size;
        int iA = g0.a(value);
        if (i6 > 0) {
            iB = b(value, iA);
            if (iB >= 0) {
                return false;
            }
        } else {
            iB = -1;
        }
        int i7 = -(iB + 1);
        m0<T>[] m0VarArr = this.values;
        int length = m0VarArr.length;
        if (i6 == length) {
            int i8 = length * 2;
            m0<T>[] m0VarArr2 = new m0[i8];
            int[] iArr = new int[i8];
            int i9 = i7 + 1;
            System.arraycopy(m0VarArr, i7, m0VarArr2, i9, i6 - i7);
            System.arraycopy(this.values, 0, m0VarArr2, 0, i7);
            ArraysKt.copyInto(this.hashes, iArr, i9, i7, i6);
            ArraysKt.copyInto$default(this.hashes, iArr, 0, 0, i7, 6, (Object) null);
            this.values = m0VarArr2;
            this.hashes = iArr;
        } else {
            int i10 = i7 + 1;
            System.arraycopy(m0VarArr, i7, m0VarArr, i10, i6 - i7);
            int[] iArr2 = this.hashes;
            ArraysKt.copyInto(iArr2, iArr2, i10, i7, i6);
        }
        this.values[i7] = new m0<>(value);
        this.hashes[i7] = iA;
        this.size++;
        return true;
    }

    @NotNull
    /* JADX INFO: renamed from: d, reason: from getter */
    public final int[] getHashes() {
        return this.hashes;
    }

    /* JADX INFO: renamed from: e, reason: from getter */
    public final int getSize() {
        return this.size;
    }

    @NotNull
    public final m0<T>[] f() {
        return this.values;
    }

    public final void g(int i6) {
        this.size = i6;
    }
}
