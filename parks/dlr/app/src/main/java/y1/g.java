package y1;

import kotlin.Metadata;
import kotlin.collections.ArraysKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\f\n\u0002\u0010\t\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u0016\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0015\n\u0002\b\u0004\b\u0001\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\t\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\t\u0010\bJ\u001f\u0010\f\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\u00042\u0006\u0010\u000b\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\f\u0010\rJ\u0017\u0010\u000f\u001a\u00020\u00062\u0006\u0010\u000e\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u000f\u0010\bJ\u000f\u0010\u000b\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u000b\u0010\u0010J\u0017\u0010\u0012\u001a\u00020\u00062\u0006\u0010\u0011\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0012\u0010\bJ\u001f\u0010\u0016\u001a\u00060\u0013j\u0002`\u00142\f\b\u0002\u0010\u0015\u001a\u00060\u0013j\u0002`\u0014¢\u0006\u0004\b\u0016\u0010\u0017J\u0019\u0010\n\u001a\u00020\u00042\n\u0010\u0018\u001a\u00060\u0013j\u0002`\u0014¢\u0006\u0004\b\n\u0010\u0019J\u0015\u0010\u001a\u001a\u00020\u00062\u0006\u0010\u0011\u001a\u00020\u0004¢\u0006\u0004\b\u001a\u0010\bR$\u0010\u001d\u001a\u00020\u00042\u0006\u0010\u0018\u001a\u00020\u00048\u0006@BX\u0086\u000e¢\u0006\f\n\u0004\b\n\u0010\u001b\u001a\u0004\b\u001c\u0010\u0010R\u001a\u0010!\u001a\u00060\u001ej\u0002`\u001f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000b\u0010 R\u0016\u0010\u0005\u001a\u00020\"8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000f\u0010#R\u0016\u0010$\u001a\u00020\"8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0012\u0010#R\u0016\u0010%\u001a\u00020\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0016\u0010\u001b¨\u0006&"}, d2 = {"Ly1/g;", "", "<init>", "()V", "", "index", "", "h", "(I)V", "g", "a", "b", "i", "(II)V", "atLeast", "c", "()I", "handle", "d", "", "Landroidx/compose/runtime/snapshots/SnapshotId;", "default", "e", "(J)J", "value", "(J)I", "f", "I", "getSize", "size", "", "Landroidx/compose/runtime/snapshots/SnapshotIdArray;", "[J", "values", "", "[I", "handles", "firstFreeHandle", "runtime"}, k = 1, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nSnapshotDoubleIndexHeap.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SnapshotDoubleIndexHeap.kt\nandroidx/compose/runtime/snapshots/SnapshotDoubleIndexHeap\n+ 2 SnapshotId.jvm.kt\nandroidx/compose/runtime/snapshots/SnapshotId_jvmKt\n*L\n1#1,201:1\n55#2:202\n58#2,2:203\n55#2:205\n31#2:206\n55#2:207\n55#2:208\n55#2:209\n55#2:210\n31#2:211\n55#2:212\n31#2:213\n55#2:214\n31#2:215\n55#2:216\n31#2:217\n55#2:218\n55#2,5:219\n58#2,2:224\n62#2:226\n65#2,2:227\n*S KotlinDebug\n*F\n+ 1 SnapshotDoubleIndexHeap.kt\nandroidx/compose/runtime/snapshots/SnapshotDoubleIndexHeap\n*L\n56#1:202\n66#1:203,2\n92#1:205\n92#1:206\n101#1:207\n102#1:208\n108#1:209\n112#1:210\n112#1:211\n132#1:212\n132#1:213\n133#1:214\n133#1:215\n137#1:216\n137#1:217\n153#1:218\n154#1:219,5\n155#1:224,2\n166#1:226\n171#1:227,2\n*E\n"})
public final class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private int size;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private long[] values = i.b(16);

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private int[] index = new int[16];

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private int[] handles;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private int firstFreeHandle;

    public g() {
        int[] iArr = new int[16];
        int i6 = 0;
        while (i6 < 16) {
            int i7 = i6 + 1;
            iArr[i6] = i7;
            i6 = i7;
        }
        this.handles = iArr;
    }

    private final int b() {
        int length = this.handles.length;
        if (this.firstFreeHandle >= length) {
            int i6 = length * 2;
            int[] iArr = new int[i6];
            int i7 = 0;
            while (i7 < i6) {
                int i8 = i7 + 1;
                iArr[i7] = i8;
                i7 = i8;
            }
            ArraysKt.copyInto$default(this.handles, iArr, 0, 0, 0, 14, (Object) null);
            this.handles = iArr;
        }
        int i9 = this.firstFreeHandle;
        this.firstFreeHandle = this.handles[i9];
        return i9;
    }

    private final void c(int atLeast) {
        int length = this.values.length;
        if (atLeast <= length) {
            return;
        }
        int i6 = length * 2;
        long[] jArrB = i.b(i6);
        int[] iArr = new int[i6];
        ArraysKt.copyInto$default(this.values, jArrB, 0, 0, 0, 12, (Object) null);
        ArraysKt.copyInto$default(this.index, iArr, 0, 0, 0, 14, (Object) null);
        this.values = jArrB;
        this.index = iArr;
    }

    private final void d(int handle) {
        this.handles[handle] = this.firstFreeHandle;
        this.firstFreeHandle = handle;
    }

    private final void g(int index) {
        long[] jArr = this.values;
        int i6 = this.size >> 1;
        while (index < i6) {
            int i7 = (index + 1) << 1;
            int i8 = i7 - 1;
            if (i7 >= this.size || Intrinsics.compare(jArr[i7], jArr[i8]) >= 0) {
                if (Intrinsics.compare(jArr[i8], jArr[index]) >= 0) {
                    return;
                }
                i(i8, index);
                index = i8;
            } else {
                if (Intrinsics.compare(jArr[i7], jArr[index]) >= 0) {
                    return;
                }
                i(i7, index);
                index = i7;
            }
        }
    }

    private final void h(int index) {
        long[] jArr = this.values;
        long j6 = jArr[index];
        while (index > 0) {
            int i6 = ((index + 1) >> 1) - 1;
            if (Intrinsics.compare(jArr[i6], j6) <= 0) {
                return;
            }
            i(i6, index);
            index = i6;
        }
    }

    private final void i(int a6, int b6) {
        long[] jArr = this.values;
        int[] iArr = this.index;
        int[] iArr2 = this.handles;
        long j6 = jArr[a6];
        jArr[a6] = jArr[b6];
        jArr[b6] = j6;
        int i6 = iArr[a6];
        int i7 = iArr[b6];
        iArr[a6] = i7;
        iArr[b6] = i6;
        iArr2[i7] = a6;
        iArr2[i6] = b6;
    }

    public final int a(long value) {
        c(this.size + 1);
        int i6 = this.size;
        this.size = i6 + 1;
        int iB = b();
        this.values[i6] = value;
        this.index[i6] = iB;
        this.handles[iB] = i6;
        h(i6);
        return iB;
    }

    public final long e(long j6) {
        return this.size > 0 ? this.values[0] : j6;
    }

    public final void f(int handle) {
        int i6 = this.handles[handle];
        i(i6, this.size - 1);
        this.size--;
        h(i6);
        g(i6);
        d(handle);
    }
}
