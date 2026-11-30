package y1;

import kotlin.Metadata;
import kotlin.collections.ArraysKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0016\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\u0018\u0002\n\u0002\b\r\u001a\u001b\u0010\u0004\u001a\u00060\u0002j\u0002`\u00032\u0006\u0010\u0001\u001a\u00020\u0000H\u0000¢\u0006\u0004\b\u0004\u0010\u0005\u001a#\u0010\t\u001a\u00020\u0000*\u00060\u0002j\u0002`\u00032\n\u0010\b\u001a\u00060\u0006j\u0002`\u0007H\u0000¢\u0006\u0004\b\t\u0010\n\u001a/\u0010\f\u001a\u00060\u0002j\u0002`\u0003*\u00060\u0002j\u0002`\u00032\u0006\u0010\u000b\u001a\u00020\u00002\n\u0010\b\u001a\u00060\u0006j\u0002`\u0007H\u0000¢\u0006\u0004\b\f\u0010\r\u001a'\u0010\u000e\u001a\n\u0018\u00010\u0002j\u0004\u0018\u0001`\u0003*\u00060\u0002j\u0002`\u00032\u0006\u0010\u000b\u001a\u00020\u0000H\u0000¢\u0006\u0004\b\u000e\u0010\u000f\u001a\u0017\u0010\u0010\u001a\u00060\u0006j\u0002`\u0007*\u00020\u0000H\u0000¢\u0006\u0004\b\u0010\u0010\u0011*\n\u0010\u0012\"\u00020\u00062\u00020\u0006*\n\u0010\u0013\"\u00020\u00022\u00020\u0002¨\u0006\u0014"}, d2 = {"", "capacity", "", "Landroidx/compose/runtime/snapshots/SnapshotIdArray;", "b", "(I)[J", "", "Landroidx/compose/runtime/snapshots/SnapshotId;", "id", "a", "([JJ)I", "index", "d", "([JIJ)[J", "e", "([JI)[J", "c", "(I)J", "SnapshotId", "SnapshotIdArray", "runtime"}, k = 2, mv = {2, 0, 0}, xi = 48)
public final class i {
    public static final int a(@NotNull long[] jArr, long j6) {
        int length = jArr.length - 1;
        int i6 = 0;
        while (i6 <= length) {
            int i7 = (i6 + length) >>> 1;
            long j7 = jArr[i7];
            if (j6 > j7) {
                i6 = i7 + 1;
            } else {
                if (j6 >= j7) {
                    return i7;
                }
                length = i7 - 1;
            }
        }
        return -(i6 + 1);
    }

    @NotNull
    public static final long[] b(int i6) {
        return new long[i6];
    }

    public static final long c(int i6) {
        return i6;
    }

    @NotNull
    public static final long[] d(@NotNull long[] jArr, int i6, long j6) {
        int length = jArr.length;
        long[] jArr2 = new long[length + 1];
        ArraysKt.copyInto(jArr, jArr2, 0, 0, i6);
        ArraysKt.copyInto(jArr, jArr2, i6 + 1, i6, length);
        jArr2[i6] = j6;
        return jArr2;
    }

    @Nullable
    public static final long[] e(@NotNull long[] jArr, int i6) {
        int length = jArr.length;
        int i7 = length - 1;
        if (i7 == 0) {
            return null;
        }
        long[] jArr2 = new long[i7];
        if (i6 > 0) {
            ArraysKt.copyInto(jArr, jArr2, 0, 0, i6);
        }
        if (i6 < i7) {
            ArraysKt.copyInto(jArr, jArr2, i6, i6 + 1, length);
        }
        return jArr2;
    }
}
